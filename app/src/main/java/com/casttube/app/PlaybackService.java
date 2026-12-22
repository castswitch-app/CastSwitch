package com.casttube.app;
import android.app.*;import android.content.*;import android.graphics.*;import android.media.*;import android.media.session.*;import android.net.Uri;import android.os.*;
import androidx.media3.common.*;import androidx.media3.datasource.*;import androidx.media3.exoplayer.*;
import org.json.*;
import java.io.*;import java.net.*;import java.util.*;import java.util.concurrent.*;
/** Foreground playback service (Media3 ExoPlayer): keeps audio playing with
 *  screen off / app backgrounded, with lock-screen + notification controls.
 *  v2.2: replaced MediaPlayer + custom range-request MediaDataSource, which
 *  could deadlock the main thread on close (synchronized network fetch) and
 *  silently fail on Megaphone/DAI streams. ExoPlayer handles redirects,
 *  signed URLs, buffering and seeking properly. Every entry point is
 *  guarded so a playback failure can never crash the app. */
public class PlaybackService extends Service{
 public static final String ACTION_PLAY_EPISODE="com.casttube.app.PLAY_EPISODE";
 public static final String ACTION_TOGGLE="com.casttube.app.TOGGLE";
 public static final String ACTION_PLAY="com.casttube.app.PLAY";
 public static final String ACTION_PAUSE="com.casttube.app.PAUSE";
 public static final String ACTION_REWIND="com.casttube.app.REWIND";
 public static final String ACTION_FORWARD="com.casttube.app.FORWARD";
 public static final String ACTION_SEEK="com.casttube.app.SEEK";
 public static final String ACTION_SPEED="com.casttube.app.SPEED";
 public static final String ACTION_STOP="com.casttube.app.STOP";
 public static final String ACTION_SLEEP="com.casttube.app.SLEEP";
 static final String CHANNEL="casttube_playback";static final int NOTIF_ID=1;
 static PlaybackService instance;static Runnable uiCallback;
 // Same-process handoff: episode/podcast JSON must NEVER go in Intent extras.
 // A podcast object holds every episode (300+ on Megaphone feeds = MBs),
 // which exceeds Android's ~1MB binder limit and crashed the app on Play
 // (TransactionTooLargeException) for Rest Is Entertainment / Alan Carr.
 static volatile JSONObject pendingEp,pendingSub;
 ExoPlayer exo;JSONObject curEp,curSub;String epKey="";float speed=1f;
 MediaSession session;Handler h=new Handler(Looper.getMainLooper());
 Bitmap art;String artUrl="";ExecutorService ex=Executors.newSingleThreadExecutor();
 boolean prepared=false;long stallSince=0;int stallPos=-1;int loadGen=0,retryCount=0,lastPosSec=0;String lastSrc="";
 static volatile String lastError="",status="";static volatile long sleepEndsAt=0;
 static volatile boolean sleepEndEpisode=false;Runnable sleepRun=null;
 /** Minimal facade so MainActivity keeps its old mp.* calls. */
 public static class Facade{
  public int getCurrentPosition(){try{return instance==null||instance.exo==null?0:(int)Math.max(0,instance.exo.getCurrentPosition());}catch(Exception e){return 0;}}
  public int getDuration(){try{long d=instance==null||instance.exo==null?0:instance.exo.getDuration();
   return d==C.TIME_UNSET||d<0?0:(int)d;}catch(Exception e){return 0;}}
  public boolean isPlaying(){return PlaybackService.isPlaying();}}
 static final Facade FACADE=new Facade();
 public static Facade player(){return instance==null||instance.curEp==null?null:FACADE;}
 public static JSONObject episode(){return instance==null?null:instance.curEp;}
 public static JSONObject podcast(){return instance==null?null:instance.curSub;}
 public static boolean isPlaying(){try{return instance!=null&&instance.exo!=null&&instance.exo.isPlaying();}catch(Exception e){return false;}}
 public static boolean isPrepared(){return instance!=null&&instance.prepared;}
 public static String sleepLabel(){if(sleepEndEpisode)return "⏰ End of episode";
  long left=sleepEndsAt-System.currentTimeMillis();if(left<=0)return "";
  return "⏰ "+((left+59999)/60000)+" min left";}
 public IBinder onBind(Intent i){return null;}
 public void onCreate(){super.onCreate();instance=this;
  try{NotificationManager nm=(NotificationManager)getSystemService(NOTIFICATION_SERVICE);
   if(Build.VERSION.SDK_INT>=26)nm.createNotificationChannel(
    new NotificationChannel(CHANNEL,"Playback",NotificationManager.IMPORTANCE_LOW));}catch(Exception e){}
  try{session=new MediaSession(this,"CastSwitch");
   session.setCallback(new MediaSession.Callback(){
    public void onPlay(){play();}
    public void onPause(){pause();}
    public void onStop(){stopPlayback();}
    public void onSeekTo(long pos){seekTo((int)pos);}
    public void onPlayFromMediaId(String mediaId,Bundle extras){
     // Android Auto / media-browser play request.
     try{AutoMediaService.playMediaId(PlaybackService.this,mediaId);}catch(Exception e){}}
    public void onRewind(){seekBy(-10000);}
    public void onFastForward(){seekBy(30000);}});
   session.setFlags(MediaSession.FLAG_HANDLES_MEDIA_BUTTONS|MediaSession.FLAG_HANDLES_TRANSPORT_CONTROLS);
   session.setActive(true);}catch(Exception e){}
  try{DefaultHttpDataSource.Factory http=new DefaultHttpDataSource.Factory()
    .setUserAgent("CastSwitch/2.2 Android")
    .setAllowCrossProtocolRedirects(true)
    .setConnectTimeoutMs(15000).setReadTimeoutMs(30000);
   DefaultDataSource.Factory ds=new DefaultDataSource.Factory(this,http);
   exo=new ExoPlayer.Builder(this)
    .setMediaSourceFactory(new androidx.media3.exoplayer.source.DefaultMediaSourceFactory(ds))
    .setAudioAttributes(new androidx.media3.common.AudioAttributes.Builder()
      .setUsage(C.USAGE_MEDIA).setContentType(C.AUDIO_CONTENT_TYPE_SPEECH).build(),true)
    .setHandleAudioBecomingNoisy(true)
    .setWakeMode(C.WAKE_MODE_NETWORK)
    .build();
   exo.addListener(new Player.Listener(){
    public void onPlaybackStateChanged(int state){
     if(state==Player.STATE_READY){prepared=true;status="";lastError="";fetchArt();}
     else if(state==Player.STATE_BUFFERING){status="Buffering…";}
     else if(state==Player.STATE_ENDED){setProgress(0);onCompleted();}
     updateAll();notifyUi();}
    public void onIsPlayingChanged(boolean playing){updateAll();notifyUi();}
    public void onPlayerError(PlaybackException err){onError(err);}});
  }catch(Throwable t){lastError="Player failed to start: "+t.getMessage();}
  h.postDelayed(new Runnable(){public void run(){
   try{if(prepared&&isPlaying()){lastPosSec=(int)(exo.getCurrentPosition()/1000);saveProgress();updateState();}
    // Stall watchdog: buffering with playWhenReady and position stuck >20s -> retry current
    if(exo!=null&&exo.getPlayWhenReady()&&exo.getPlaybackState()==Player.STATE_BUFFERING){
     long now=System.currentTimeMillis();int pos=(int)(exo.getCurrentPosition()/1000);
     if(stallSince==0||pos!=stallPos){stallSince=now;stallPos=pos;}
     else if(now-stallSince>20000&&retryCount<3){stallSince=0;retryCount++;status="Reconnecting…";
      Uri uri=lastSrc.startsWith("http")?Uri.parse(lastSrc):Uri.fromFile(new File(lastSrc));
      exo.setMediaItem(MediaItem.fromUri(uri),Math.max(0,pos)*1000L);exo.prepare();exo.play();}}
    else stallSince=0;}catch(Exception e){}
   h.postDelayed(this,15000);}},15000);}
 public int onStartCommand(Intent intent,int flags,int startId){
  try{startForeground(NOTIF_ID,buildNotification());}
  catch(Throwable t){/* FGS start not allowed (background): don't crash */ }
  try{String action=intent==null?null:intent.getAction();
   if(action==null)return START_STICKY;
   switch(action){
    case ACTION_PLAY_EPISODE:
     if(pendingEp!=null){curEp=pendingEp;curSub=pendingSub;pendingEp=null;pendingSub=null;}
     else try{String e=intent.getStringExtra("ep"),u=intent.getStringExtra("sub");
      if(e!=null)curEp=new JSONObject(e);if(u!=null)curSub=new JSONObject(u);}catch(Exception e){}
     epKey=intent.getStringExtra("epKey");if(epKey==null)epKey="";
     speed=intent.getFloatExtra("speed",1f);
     load(intent.getStringExtra("src"),intent.getIntExtra("pos",0));break;
    case ACTION_TOGGLE:if(isPlaying())pause();else play();break;
    case ACTION_PLAY:play();break;
    case ACTION_PAUSE:pause();break;
    case ACTION_REWIND:seekBy(-10000);break;
    case ACTION_FORWARD:seekBy(30000);break;
    case ACTION_SEEK:seekTo(intent.getIntExtra("posMs",0));break;
    case ACTION_SPEED:speed=intent.getFloatExtra("speed",1f);applySpeed();updateAll();break;
    case ACTION_STOP:stopPlayback();break;
    case ACTION_SLEEP:setSleep(intent.getLongExtra("sleepMs",0),
      intent.getBooleanExtra("endEpisode",false));break;
   }}catch(Throwable t){lastError="Playback error: "+t.getMessage();notifyUi();}
  return START_STICKY;}
 void load(String src,int posSec){
  saveProgress();prepared=false;lastError="";status="Loading…";
  lastSrc=src;lastPosSec=posSec;retryCount=0;loadGen++;
  if(src==null||src.isEmpty()){lastError="No audio file for this episode";status="";
   updateAll();notifyUi();return;}
  if(exo==null){lastError="Player unavailable — restart the app";status="";notifyUi();return;}
  try{Uri uri=src.startsWith("http")?Uri.parse(src):Uri.fromFile(new File(src));
   exo.setMediaItem(MediaItem.fromUri(uri),Math.max(0,posSec)*1000L);
   exo.setPlaybackSpeed(speed);
   exo.prepare();exo.play();
  }catch(Throwable t){onError(null);}
  updateAll();notifyUi();}
 void onError(PlaybackException err){
  // One automatic retry (fresh prepare — signed URLs expire), then a
  // download-then-play fallback, then a clear message. Never a crash.
  if(retryCount<1&&lastSrc!=null&&!lastSrc.isEmpty()){retryCount++;
   status="Retrying…";notifyUi();
   h.postDelayed(()->{try{int pos=lastPosSec;
     try{int cur=(int)(exo.getCurrentPosition()/1000);if(cur>2)pos=cur;}catch(Exception e){}
     Uri uri=lastSrc.startsWith("http")?Uri.parse(lastSrc):Uri.fromFile(new File(lastSrc));
     exo.setMediaItem(MediaItem.fromUri(uri),Math.max(0,pos)*1000L);
     exo.prepare();exo.play();}catch(Throwable t){onError(null);}},1200);
   return;}
  if(retryCount<2&&lastSrc!=null&&lastSrc.startsWith("http")){retryCount++;
   status="Streaming failed — downloading episode…";notifyUi();
   final int gen=loadGen;final String src=lastSrc;int pos0=lastPosSec;try{int cur=(int)(exo.getCurrentPosition()/1000);if(cur>2)pos0=cur;}catch(Exception e){}final int pos=pos0;
   ex.execute(()->{File f=downloadToCache(src);
    h.post(()->{if(gen!=loadGen)return;
     if(f!=null&&f.length()>10000){status="";try{
       exo.setMediaItem(MediaItem.fromUri(Uri.fromFile(f)),Math.max(0,pos)*1000L);
       exo.prepare();exo.play();}catch(Throwable t){fail(err);}}
     else fail(err);});});
   return;}
  fail(err);}
 void fail(PlaybackException err){prepared=false;status="";
  lastError="Couldn't play this episode"+(err==null?"":" ("+err.getErrorCodeName()+")")
   +". Try Download, or Watch video.";
  updateAll();notifyUi();}
 File downloadToCache(String src){
  HttpURLConnection c=null;
  try{File dir=new File(getCacheDir(),"stream");dir.mkdirs();
   File out=new File(dir,Math.abs(src.hashCode())+".mp3");
   if(out.exists()&&out.length()>10000)return out;
   File part=new File(dir,out.getName()+".part");
   String cur=src;
   for(int hop=0;hop<15;hop++){c=(HttpURLConnection)new URL(cur).openConnection();
    c.setInstanceFollowRedirects(false);c.setConnectTimeout(15000);c.setReadTimeout(30000);
    c.setRequestProperty("User-Agent","CastSwitch/2.2 Android");
    c.setRequestProperty("Accept-Encoding","identity");
    int code=c.getResponseCode();
    if(code>=300&&code<400){String loc=c.getHeaderField("Location");
     c.disconnect();if(loc==null)return null;
     cur=new URL(new URL(cur),loc).toString();continue;}
    if(code!=200)return null;break;}
   InputStream in=c.getInputStream();FileOutputStream fos=new FileOutputStream(part);
   byte[] buf=new byte[65536];int n;long total=0;
   while((n=in.read(buf))>0){fos.write(buf,0,n);total+=n;}
   fos.close();in.close();
   if(total<10000){part.delete();return null;}
   part.renameTo(out);return out;
  }catch(Exception e){return null;}
  finally{if(c!=null)c.disconnect();}}
 void setSleep(long ms,boolean endEpisode){
  if(sleepRun!=null)h.removeCallbacks(sleepRun);sleepRun=null;
  sleepEndEpisode=endEpisode;sleepEndsAt=ms>0?System.currentTimeMillis()+ms:0;
  if(ms>0){sleepRun=()->{sleepEndsAt=0;pause();
    try{android.widget.Toast.makeText(this,"⏰ Sleep timer: playback paused",
     android.widget.Toast.LENGTH_LONG).show();}catch(Exception e){}
    updateAll();notifyUi();};
   h.postDelayed(sleepRun,ms);}
  updateAll();notifyUi();}
 void play(){try{if(exo!=null){if(exo.getPlaybackState()==Player.STATE_IDLE
   &&lastSrc!=null&&!lastSrc.isEmpty()){load(lastSrc,lastPosSec);return;}
  exo.play();}}catch(Exception e){}updateAll();notifyUi();}
 void pause(){try{if(exo!=null)exo.pause();}catch(Exception e){}
  saveProgress();updateAll();notifyUi();}
 void seekTo(int posMs){try{if(exo!=null)exo.seekTo(Math.max(0,posMs));}catch(Exception e){}
  saveProgress();updateAll();notifyUi();}
 void seekBy(int d){try{if(exo!=null)exo.seekTo(Math.max(0,exo.getCurrentPosition()+d));}
  catch(Exception e){}saveProgress();updateAll();notifyUi();}
 void applySpeed(){try{if(exo!=null)exo.setPlaybackSpeed(speed);}catch(Exception e){}}
 void stopPlayback(){saveProgress();
  try{if(exo!=null){exo.stop();exo.clearMediaItems();}}catch(Exception e){}
  prepared=false;try{if(session!=null)session.setActive(false);}catch(Exception e){}
  try{stopForeground(true);}catch(Exception e){}
  stopSelf();notifyUi();}
 void onCompleted(){
  boolean sleepStop=sleepEndEpisode;
  if(sleepEndEpisode){sleepEndEpisode=false;
   try{android.widget.Toast.makeText(this,"⏰ Sleep timer: episode finished",
    android.widget.Toast.LENGTH_LONG).show();}catch(Exception e){}}
  if(epKey.isEmpty())return;
  try{SharedPreferences p=getSharedPreferences("casttube",MODE_PRIVATE);
   JSONObject played=new JSONObject(p.getString("played","{}"));
   played.put(epKey,true);
   SharedPreferences.Editor ed=p.edit().putString("played",played.toString());
   if(p.getBoolean("deleteAfterCompleted",false)){
    File f=AutoDownloads.file(this,epKey);if(f.exists())f.delete();
    JSONObject downloads=new JSONObject(p.getString("downloads","{}"));
    downloads.remove(epKey);ed.putString("downloads",downloads.toString());}
   ed.apply();}catch(Exception e){}
  if(!sleepStop)playNextQueued();}
 void playNextQueued(){
  try{SharedPreferences p=getSharedPreferences("casttube",MODE_PRIVATE);
   JSONArray q=new JSONArray(p.getString("queue","[]"));if(q.length()==0)return;
   JSONObject it=q.optJSONObject(0);JSONArray nq=new JSONArray();
   for(int i=1;i<q.length();i++)nq.put(q.optJSONObject(i));
   p.edit().putString("queue",nq.toString()).apply();
   curEp=it.optJSONObject("ep");curSub=it.optJSONObject("sub");epKey=it.optString("epKey");
   JSONObject progress=new JSONObject(p.getString("progress","{}"));
   int pos=progress.optInt(epKey,0);
   File dl=AutoDownloads.file(this,epKey);
   String src=dl.exists()&&dl.length()>10000?dl.getPath():curEp.optString("audio");
   status="⏭ Up next: "+curEp.optString("t");
   load(src,pos);notifyUi();
  }catch(Exception e){}}
 void setProgress(int sec){if(epKey.isEmpty())return;
  try{SharedPreferences p=getSharedPreferences("casttube",MODE_PRIVATE);
   JSONObject progress=new JSONObject(p.getString("progress","{}"));
   progress.put(epKey,sec);p.edit().putString("progress",progress.toString()).apply();
  }catch(Exception e){}}
 void saveProgress(){try{if(exo!=null&&prepared&&!epKey.isEmpty())
  setProgress((int)(exo.getCurrentPosition()/1000));}catch(Exception e){}}
 void fetchArt(){String url=curEp==null?"":curEp.optString("art",
   curSub==null?"":curSub.optString("art"));
  if(url==null||url.isEmpty()||url.equals(artUrl))return;artUrl=url;
  ex.execute(()->{try{BitmapFactory.Options o=new BitmapFactory.Options();
   o.inJustDecodeBounds=true;
   BitmapFactory.decodeStream(new URL(url).openStream(),null,o);
   int sample=1;while(Math.max(o.outWidth,o.outHeight)/sample>512)sample*=2;
   BitmapFactory.Options o2=new BitmapFactory.Options();o2.inSampleSize=sample;
   Bitmap bm=BitmapFactory.decodeStream(new URL(url).openStream(),null,o2);
   if(bm!=null){art=bm;h.post(this::updateAll);}}catch(Exception e){}});}
 void updateState(){if(session==null)return;try{
  long pos=exo==null?0:Math.max(0,exo.getCurrentPosition());
  session.setPlaybackState(new PlaybackState.Builder()
   .setActions(PlaybackState.ACTION_PLAY|PlaybackState.ACTION_PAUSE|PlaybackState.ACTION_PLAY_FROM_MEDIA_ID
    |PlaybackState.ACTION_PLAY_PAUSE|PlaybackState.ACTION_SEEK_TO
    |PlaybackState.ACTION_REWIND|PlaybackState.ACTION_FAST_FORWARD
    |PlaybackState.ACTION_STOP)
   .setState(isPlaying()?PlaybackState.STATE_PLAYING:PlaybackState.STATE_PAUSED,
    pos,isPlaying()?speed:0f).build());}catch(Exception e){}}
 void updateMetadata(){if(session==null||curEp==null)return;try{
  long dur=0;try{if(exo!=null&&exo.getDuration()!=C.TIME_UNSET)dur=exo.getDuration();}
   catch(Exception e){}
  android.media.MediaMetadata.Builder b=new android.media.MediaMetadata.Builder()
   .putString(android.media.MediaMetadata.METADATA_KEY_TITLE,curEp.optString("t","CastSwitch"))
   .putString(android.media.MediaMetadata.METADATA_KEY_ARTIST,curSub==null?"":curSub.optString("title"))
   .putString(android.media.MediaMetadata.METADATA_KEY_ALBUM,curSub==null?"":curSub.optString("title"))
   .putLong(android.media.MediaMetadata.METADATA_KEY_DURATION,dur);
  if(art!=null)b.putBitmap(android.media.MediaMetadata.METADATA_KEY_ALBUM_ART,art);
  session.setMetadata(b.build());}catch(Exception e){}}
 PendingIntent actionIntent(String action,int code){
  Intent i=new Intent(this,PlaybackService.class);i.setAction(action);
  int flags=PendingIntent.FLAG_UPDATE_CURRENT
   |(Build.VERSION.SDK_INT>=23?PendingIntent.FLAG_IMMUTABLE:0);
  return PendingIntent.getService(this,code,i,flags);}
 Notification buildNotification(){
  Intent open=new Intent(this,MainActivity.class);
  open.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP|Intent.FLAG_ACTIVITY_CLEAR_TOP);
  int flags=PendingIntent.FLAG_UPDATE_CURRENT
   |(Build.VERSION.SDK_INT>=23?PendingIntent.FLAG_IMMUTABLE:0);
  PendingIntent content=PendingIntent.getActivity(this,0,open,flags);
  boolean playing=isPlaying();
  Notification.Builder b=Build.VERSION.SDK_INT>=26
   ?new Notification.Builder(this,CHANNEL):new Notification.Builder(this);
  b.setContentTitle(curEp==null?"CastSwitch":curEp.optString("t","CastSwitch"))
   .setContentText((curSub==null?"":curSub.optString("title"))
    +(sleepLabel().isEmpty()?"":"  •  "+sleepLabel()))
   .setSmallIcon(android.R.drawable.ic_media_play)
   .setContentIntent(content).setVisibility(Notification.VISIBILITY_PUBLIC)
   .setOnlyAlertOnce(true).setShowWhen(false)
   .addAction(new Notification.Action.Builder(android.R.drawable.ic_media_rew,
     "Back 10s",actionIntent(ACTION_REWIND,1)).build())
   .addAction(new Notification.Action.Builder(
     playing?android.R.drawable.ic_media_pause:android.R.drawable.ic_media_play,
     playing?"Pause":"Play",actionIntent(ACTION_TOGGLE,2)).build())
   .addAction(new Notification.Action.Builder(android.R.drawable.ic_media_ff,
     "Forward 30s",actionIntent(ACTION_FORWARD,3)).build())
   .addAction(new Notification.Action.Builder(
     android.R.drawable.ic_menu_close_clear_cancel,"Stop",
     actionIntent(ACTION_STOP,4)).build())
   .setStyle(new Notification.MediaStyle()
     .setMediaSession(session==null?null:session.getSessionToken())
     .setShowActionsInCompactView(0,1,2));
  if(art!=null)b.setLargeIcon(art);
  return b.build();}
 void updateAll(){try{updateMetadata();updateState();
  NotificationManager nm=(NotificationManager)getSystemService(NOTIFICATION_SERVICE);
  if(nm!=null)nm.notify(NOTIF_ID,buildNotification());}catch(Exception e){}}
 void notifyUi(){if(uiCallback!=null)h.post(uiCallback);}
 public void onTaskRemoved(Intent rootIntent){saveProgress();}
 public void onDestroy(){saveProgress();h.removeCallbacksAndMessages(null);
  try{if(exo!=null){exo.release();exo=null;}}catch(Exception e){}
  try{if(session!=null)session.release();}catch(Exception e){}
  if(instance==this)instance=null;super.onDestroy();}
}
