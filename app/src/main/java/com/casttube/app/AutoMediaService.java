package com.casttube.app;
import android.content.*;import android.media.*;import android.media.browse.*;import android.service.media.*;
import android.media.session.*;import android.net.Uri;import android.os.*;
import org.json.*;
import java.security.MessageDigest;import java.util.*;
/** Android Auto / media-browser support: browse subscribed podcasts and
 *  their latest episodes from the car, play/pause/seek via MediaSession.
 *  Playback itself stays in PlaybackService (ExoPlayer). */
public class AutoMediaService extends MediaBrowserService{
 MediaSession session;
 public void onCreate(){super.onCreate();
  try{session=new MediaSession(this,"CastTubeAuto");
   session.setCallback(new MediaSession.Callback(){
    public void onPlay(){send(PlaybackService.ACTION_PLAY);}
    public void onPause(){send(PlaybackService.ACTION_PAUSE);}
    public void onStop(){send(PlaybackService.ACTION_STOP);}
    public void onSeekTo(long pos){Intent i=new Intent(AutoMediaService.this,PlaybackService.class);
     i.setAction(PlaybackService.ACTION_SEEK);i.putExtra("posMs",(int)pos);startSvc(i);}
    public void onRewind(){send(PlaybackService.ACTION_REWIND);}
    public void onFastForward(){send(PlaybackService.ACTION_FORWARD);}
    public void onPlayFromMediaId(String mediaId,Bundle extras){
     playMediaId(AutoMediaService.this,mediaId);}});
   session.setFlags(MediaSession.FLAG_HANDLES_MEDIA_BUTTONS
    |MediaSession.FLAG_HANDLES_TRANSPORT_CONTROLS);
   session.setActive(true);
   setSessionToken(session.getSessionToken());}catch(Exception e){}}
 void send(String action){Intent i=new Intent(this,PlaybackService.class);
  i.setAction(action);startSvc(i);}
 void startSvc(Intent i){try{if(Build.VERSION.SDK_INT>=26)startForegroundService(i);
   else startService(i);}catch(Throwable t){try{startService(i);}catch(Throwable ignored){}}}
 public BrowserRoot onGetRoot(String pkg,int uid,Bundle hints){
  return new BrowserRoot("root",null);}
 static String md5(String s){try{MessageDigest m=MessageDigest.getInstance("MD5");
   byte[] d=m.digest(s.getBytes("UTF-8"));StringBuilder sb=new StringBuilder();
   for(byte b:d)sb.append(String.format("%02x",b));return sb.toString();}
  catch(Exception e){return String.valueOf(s.hashCode());}}
 static JSONArray subs(Context ctx){try{return new JSONArray(
   ctx.getSharedPreferences("casttube",MODE_PRIVATE).getString("subs","[]"));}
  catch(Exception e){return new JSONArray();}}
 public void onLoadChildren(String parentId,Result<List<MediaBrowser.MediaItem>> result){
  List<MediaBrowser.MediaItem> out=new ArrayList<>();
  try{JSONArray subs=subs(this);
   SharedPreferences prefs=getSharedPreferences("casttube",MODE_PRIVATE);
   JSONObject fav=new JSONObject(prefs.getString("favourites","{}"));
   JSONObject prog=new JSONObject(prefs.getString("progress","{}"));
   if("root".equals(parentId)){
    String[][] secs={{"latest","Latest episodes"},{"favourites","Favourites"},{"downloads","Downloads"},{"continue","Continue"},{"library","Library"}};
    for(String[] sec:secs){MediaDescription.Builder b=new MediaDescription.Builder()
      .setMediaId("sec:"+sec[0]).setTitle(sec[1]);
     out.add(new MediaBrowser.MediaItem(b.build(),MediaBrowser.MediaItem.FLAG_BROWSABLE));}
   }else if(parentId.equals("sec:library")){
    for(int i=0;i<subs.length();i++){JSONObject s=subs.optJSONObject(i);
     MediaDescription.Builder b=new MediaDescription.Builder()
      .setMediaId("pod:"+md5(s.optString("feed"))).setTitle(s.optString("title"))
      .setSubtitle(s.optString("author"));
     if(!s.optString("art").isEmpty())try{b.setIconUri(Uri.parse(s.optString("art")));}catch(Exception e){}
     out.add(new MediaBrowser.MediaItem(b.build(),MediaBrowser.MediaItem.FLAG_BROWSABLE));}
   }else if(parentId.startsWith("sec:")){
    String sec=parentId.substring(4);
    List<Object[]> eps=new ArrayList<>();
    for(int i=0;i<subs.length();i++){JSONObject s=subs.optJSONObject(i);
     JSONArray ea=s.optJSONArray("eps");if(ea==null)continue;
     for(int j=0;j<ea.length();j++){JSONObject ep=ea.optJSONObject(j);
      if(ep==null||ep.optString("audio").isEmpty())continue;
      String key=AutoDownloads.epKey(ep);
      boolean keep=sec.equals("latest")
       ||sec.equals("favourites")&&fav.optBoolean(key)
       ||sec.equals("downloads")&&AutoDownloads.isDownloaded(this,ep)
       ||sec.equals("continue")&&prog.optInt(key,0)>30;
      if(keep)eps.add(new Object[]{s,ep,j,ep.optString("date")});}}
    eps.sort((a,b)->String.valueOf(b[3]).compareTo(String.valueOf(a[3])));
    for(int n=0;n<Math.min(50,eps.size());n++){JSONObject s=(JSONObject)eps.get(n)[0];
     JSONObject ep=(JSONObject)eps.get(n)[1];int j=(Integer)eps.get(n)[2];
     MediaDescription.Builder b=new MediaDescription.Builder()
      .setMediaId("ep:"+md5(s.optString("feed"))+":"+j)
      .setTitle(ep.optString("t")).setSubtitle(s.optString("title"));
     String art=ep.optString("art");if(art.isEmpty())art=s.optString("art");
     if(!art.isEmpty())try{b.setIconUri(Uri.parse(art));}catch(Exception e){}
     out.add(new MediaBrowser.MediaItem(b.build(),MediaBrowser.MediaItem.FLAG_PLAYABLE));}
   }else if(parentId.startsWith("pod:")){
    String feedKey=parentId.substring(4);
    for(int i=0;i<subs.length();i++){JSONObject s=subs.optJSONObject(i);
     if(!md5(s.optString("feed")).equals(feedKey))continue;
     JSONArray eps=s.optJSONArray("eps");if(eps==null)break;
     for(int j=0;j<Math.min(30,eps.length());j++){JSONObject ep=eps.optJSONObject(j);
      if(ep==null||ep.optString("audio").isEmpty())continue;
      MediaDescription.Builder b=new MediaDescription.Builder()
       .setMediaId("ep:"+feedKey+":"+j).setTitle(ep.optString("t"))
       .setSubtitle(s.optString("title"));
      String art=ep.optString("art");if(art.isEmpty())art=s.optString("art");
      if(!art.isEmpty())try{b.setIconUri(Uri.parse(art));}catch(Exception e){}
      out.add(new MediaBrowser.MediaItem(b.build(),MediaBrowser.MediaItem.FLAG_PLAYABLE));}
     break;}}
  }catch(Exception e){}
  result.sendResult(out);}
 /** Resolve "ep:<feedMd5>:<index>" and start playback in PlaybackService
  *  with the same slim in-process handoff the UI uses (never JSON extras). */
 static void playMediaId(Context ctx,String mediaId){
  try{if(mediaId==null||!mediaId.startsWith("ep:"))return;
   String[] parts=mediaId.split(":");if(parts.length<3)return;
   JSONArray subs=subs(ctx);
   for(int i=0;i<subs.length();i++){JSONObject s=subs.optJSONObject(i);
    if(!md5(s.optString("feed")).equals(parts[1]))continue;
    JSONArray eps=s.optJSONArray("eps");int idx=Integer.parseInt(parts[2]);
    if(eps==null||idx<0||idx>=eps.length())return;
    JSONObject ep=eps.optJSONObject(idx);
    JSONObject slimEp=new JSONObject(),slimSub=new JSONObject();
    for(String k:new String[]{"t","audio","video","link","date","guid","art","dur"})
     if(ep.has(k))slimEp.put(k,ep.opt(k));
    for(String k:new String[]{"title","feed","art","author"})
     if(s.has(k))slimSub.put(k,s.opt(k));
    PlaybackService.pendingEp=slimEp;PlaybackService.pendingSub=slimSub;
    SharedPreferences p=ctx.getSharedPreferences("casttube",MODE_PRIVATE);
    String key=AutoDownloads.epKey(ep);int pos=0;
    try{pos=new JSONObject(p.getString("progress","{}")).optInt(key,0);}
    catch(Exception e){}
    String src=ep.optString("audio");
    if(AutoDownloads.isDownloaded(ctx,ep)
       &&AutoDownloads.verifyMedia(AutoDownloads.file(ctx,key)))
     src=AutoDownloads.file(ctx,key).getPath();
    Intent intent=new Intent(ctx,PlaybackService.class);
    intent.setAction(PlaybackService.ACTION_PLAY_EPISODE);
    intent.putExtra("src",src);intent.putExtra("pos",pos);
    intent.putExtra("epKey",key);
    intent.putExtra("speed",p.getFloat("defaultSpeed",1f));
    try{if(Build.VERSION.SDK_INT>=26)ctx.startForegroundService(intent);
     else ctx.startService(intent);}
    catch(Throwable t){try{ctx.startService(intent);}catch(Throwable ignored){}}
    return;}}
  catch(Exception e){}}
 public void onDestroy(){try{if(session!=null)session.release();}catch(Exception e){}
  super.onDestroy();}
}
