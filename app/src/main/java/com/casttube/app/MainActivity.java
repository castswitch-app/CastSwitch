package com.casttube.app;
import android.app.*;import android.content.*;import android.graphics.*;import android.graphics.drawable.*;import android.media.*;import android.media.session.*;import android.net.Uri;import android.os.*;import android.text.*;import android.util.*;import android.view.*;import android.widget.*;
import org.json.*;import org.xmlpull.v1.*;
import java.io.*;import java.net.*;import java.security.MessageDigest;import java.util.*;import java.util.concurrent.*;import java.util.regex.*;
public class MainActivity extends Activity{
 int BG=0xFF0A0A0A,CARD=0xFF1A1A1A,CARD2=0xFF242424,ACCENT=0xFFE50914,TXT=0xFFFFFFFF,MUT=0xFFB3B3B3;
 // name, accent, background, card, card2, text, muted
 static final String[] THEME_NAMES={"🔴 Red / black","🟣 Purple / black","🔵 Blue / black","🟢 Green / black","🟠 Amber / black","⚪ Light"};
 static final int[][] THEMES={
  {0xFFE50914,0xFF0A0A0A,0xFF1A1A1A,0xFF242424,0xFFFFFFFF,0xFFB3B3B3},
  {0xFF8B5CF6,0xFF0D0A14,0xFF1C1626,0xFF2A2138,0xFFFFFFFF,0xFFC4B5FD},
  {0xFF2196F3,0xFF071018,0xFF12202E,0xFF1B3042,0xFFFFFFFF,0xFFA9CCE3},
  {0xFF22C55E,0xFF07120B,0xFF12241A,0xFF1B3527,0xFFFFFFFF,0xFFA7D7B5},
  {0xFFF59E0B,0xFF140E04,0xFF261B0A,0xFF382812,0xFFFFFFFF,0xFFE8C98A},
  {0xFFD90429,0xFFF5F5F5,0xFFFFFFFF,0xFFE8E8E8,0xFF111111,0xFF555555}};
 static final String[] AESTHETIC_NAMES={"✨ Studio — clean modern, pill buttons","🫧 Glass — deep blue, soft & floaty","⬛ Brutalist — square, yellow, mono, LOUD","🌙 Midnight — navy gradient, elegant serif","◐ Mono — pure black & white, typewriter","📺 Retro Tube — cream, brown & burnt orange","🕹 Neon Arcade — purple glow, pink neon","📰 Paper — warm off-white, ink & green","🌅 Sunset — plum gradient, coral glow","👖 Pocket Smash — clean dark, red & rounded","📡 Aerial Pod — teal, tidy, open & airy","🟢 Spootiffy — black, green & pill-shaped","🍎 Cider Casts — purple-pink gradient","📺 Tube Tunes — black, red & white","📻 Beeb Sounds — dark plum, pink-orange","☁️ Overcastaway — bright orange on charcoal","🤡 Sound Clown — orange on near-black","🔍 Goggle Pods — white & primary colours","📺 Beeb Beeb Sea — iPlayer-style pink on black","☕ Supporter Gold — black & gold (supporters)","☕ Supporter Coffee — cream & espresso (supporters)","✨ CastSwitch Default — neutral plum & soft pink"};
 int AESTHETIC=0,CARD_RADIUS=18,BTN_RADIUS=24,BG2=0xFF0A0A0A,STROKE_W=0,STROKE_COL=0xFF333333,FONT=0,CARD_PAD=14,ELEV=0;
 float TRACKING=0f;boolean UPPER=false;
 void applyTheme(){int i=Math.max(0,Math.min(THEMES.length-1,prefs().getInt("theme",0)));
  ACCENT=THEMES[i][0];BG=THEMES[i][1];CARD=THEMES[i][2];CARD2=THEMES[i][3];TXT=THEMES[i][4];MUT=THEMES[i][5];
  AESTHETIC=Math.max(0,Math.min(AESTHETIC_NAMES.length-1,prefs().getInt("aesthetic",21)));
  // Defaults (Studio); each aesthetic below overrides palette, shape,
  // typography, borders and depth so they look genuinely different.
  BG2=BG;CARD_RADIUS=18;BTN_RADIUS=24;STROKE_W=0;STROKE_COL=CARD2;FONT=0;CARD_PAD=14;ELEV=0;TRACKING=0f;UPPER=false;
  if(AESTHETIC==1){BG=0xFF0B1220;BG2=0xFF1D2F52;CARD=0xFF22314F;CARD2=0xFF2E4066;TXT=0xFFF2F6FF;MUT=0xFFA9BEDD;
   CARD_RADIUS=32;BTN_RADIUS=30;STROKE_W=1;STROKE_COL=0xFF5B7BB4;CARD_PAD=18;ELEV=8;}
  else if(AESTHETIC==2){BG=0xFF000000;BG2=0xFF000000;CARD=0xFF000000;CARD2=0xFF141414;ACCENT=0xFFFFE600;
   TXT=0xFFFFFFFF;MUT=0xFFCCCCCC;CARD_RADIUS=0;BTN_RADIUS=0;STROKE_W=3;STROKE_COL=ACCENT;FONT=2;CARD_PAD=12;UPPER=true;TRACKING=0.08f;}
  else if(AESTHETIC==3){BG=0xFF05070D;BG2=0xFF101E3D;CARD=0xFF0E1626;CARD2=0xFF18263F;TXT=0xFFF2F5FF;MUT=0xFF9FB0CC;
   CARD_RADIUS=22;BTN_RADIUS=22;STROKE_W=1;STROKE_COL=0xFF2A3E63;FONT=1;CARD_PAD=16;ELEV=4;}
  else if(AESTHETIC==4){ACCENT=0xFFFFFFFF;BG=0xFF000000;BG2=0xFF0D0D0D;CARD=0xFF111111;CARD2=0xFF222222;
   TXT=0xFFFFFFFF;MUT=0xFFAAAAAA;CARD_RADIUS=4;BTN_RADIUS=4;STROKE_W=1;STROKE_COL=0xFF555555;FONT=2;}
  else if(AESTHETIC==5){BG=0xFFF3E5C3;BG2=0xFFE3C48F;CARD=0xFFFFF6E0;CARD2=0xFFF0D9A8;ACCENT=0xFFC1440E;
   TXT=0xFF2B1A08;MUT=0xFF7A5A33;CARD_RADIUS=10;BTN_RADIUS=8;STROKE_W=2;STROKE_COL=0xFF8A5A2B;FONT=1;CARD_PAD=16;ELEV=3;}
  else if(AESTHETIC==6){BG=0xFF070014;BG2=0xFF1E0538;CARD=0xFF150030;CARD2=0xFF26004F;ACCENT=0xFFFF2ECC;
   TXT=0xFFF5EFFF;MUT=0xFFB79CFF;CARD_RADIUS=8;BTN_RADIUS=6;STROKE_W=2;STROKE_COL=ACCENT;FONT=2;UPPER=true;TRACKING=0.06f;ELEV=6;}
  else if(AESTHETIC==7){BG=0xFFF7F3EA;BG2=0xFFEFE7D8;CARD=0xFFFFFFFF;CARD2=0xFFEDE6D6;ACCENT=0xFF1A5C3F;
   TXT=0xFF1C1A15;MUT=0xFF6B6455;CARD_RADIUS=3;BTN_RADIUS=3;STROKE_W=1;STROKE_COL=0xFFD8CDB8;FONT=1;CARD_PAD=16;}
  else if(AESTHETIC==8){BG=0xFF1A0B14;BG2=0xFF45122E;CARD=0xFF2C1220;CARD2=0xFF401B2E;ACCENT=0xFFFF7A45;
   TXT=0xFFFFF1E6;MUT=0xFFD8A48F;CARD_RADIUS=26;BTN_RADIUS=26;STROKE_W=1;STROKE_COL=0xFF7A3550;CARD_PAD=18;ELEV=6;}
  // Pun-named, inspired-by looks (original palettes, no copied branding):
  else if(AESTHETIC==9){BG=0xFF101418;BG2=0xFF171D24;CARD=0xFF1D242E;CARD2=0xFF28313D;ACCENT=0xFFF43E37;
   TXT=0xFFFFFFFF;MUT=0xFF9FB0C0;CARD_RADIUS=16;BTN_RADIUS=20;CARD_PAD=15;ELEV=3;}
  else if(AESTHETIC==10){BG=0xFF062A2E;BG2=0xFF0A3D42;CARD=0xFF0D454B;CARD2=0xFF12575F;ACCENT=0xFF00B8A9;
   TXT=0xFFF0FFFD;MUT=0xFF9FD8D2;CARD_RADIUS=12;BTN_RADIUS=10;STROKE_W=1;STROKE_COL=0xFF1E7A80;CARD_PAD=14;}
  else if(AESTHETIC==11){BG=0xFF000000;BG2=0xFF121212;CARD=0xFF181818;CARD2=0xFF282828;ACCENT=0xFF1DB954;
   TXT=0xFFFFFFFF;MUT=0xFFB3B3B3;CARD_RADIUS=10;BTN_RADIUS=30;CARD_PAD=15;TRACKING=0.01f;}
  else if(AESTHETIC==12){BG=0xFF2B1055;BG2=0xFF7597DE;CARD=0xFF3A1C71;CARD2=0xFF4A2A8A;ACCENT=0xFFFF5E9C;
   TXT=0xFFFFFFFF;MUT=0xFFD8CFFF;CARD_RADIUS=20;BTN_RADIUS=20;CARD_PAD=16;ELEV=5;}
  else if(AESTHETIC==13){BG=0xFF0F0F0F;BG2=0xFF1F1F1F;CARD=0xFF212121;CARD2=0xFF303030;ACCENT=0xFFFF0000;
   TXT=0xFFFFFFFF;MUT=0xFFAAAAAA;CARD_RADIUS=12;BTN_RADIUS=18;CARD_PAD=14;}
  else if(AESTHETIC==14){BG=0xFF000000;BG2=0xFF2B0A1E;CARD=0xFF1A1A1A;CARD2=0xFF2A2A2A;ACCENT=0xFFFF3B7A;
   TXT=0xFFFFFFFF;MUT=0xFFC7C7CC;CARD_RADIUS=8;BTN_RADIUS=24;CARD_PAD=15;ELEV=2;}
  else if(AESTHETIC==18){BG=0xFF0B0B0F;BG2=0xFF3D0A24;CARD=0xFF1C1C22;CARD2=0xFF2C2C34;ACCENT=0xFFE91E63;
   TXT=0xFFFFFFFF;MUT=0xFFB8B8C0;CARD_RADIUS=6;BTN_RADIUS=6;CARD_PAD=15;ELEV=3;}
  else if(AESTHETIC==15){BG=0xFF1C1C1E;BG2=0xFF2C2C2E;CARD=0xFF2C2C2E;CARD2=0xFF3A3A3C;ACCENT=0xFFFF9500;
   TXT=0xFFFFFFFF;MUT=0xFFAEAEB2;CARD_RADIUS=14;BTN_RADIUS=12;CARD_PAD=14;}
  else if(AESTHETIC==16){BG=0xFF111111;BG2=0xFF1A120B;CARD=0xFF1E1E1E;CARD2=0xFF2A2A2A;ACCENT=0xFFFF5500;
   TXT=0xFFFFFFFF;MUT=0xFF999999;CARD_RADIUS=6;BTN_RADIUS=4;CARD_PAD=13;UPPER=true;TRACKING=0.04f;}
  else if(AESTHETIC==17){BG=0xFFFFFFFF;BG2=0xFFF1F3F4;CARD=0xFFFFFFFF;CARD2=0xFFE8EAED;ACCENT=0xFF1A73E8;
   TXT=0xFF202124;MUT=0xFF5F6368;CARD_RADIUS=16;BTN_RADIUS=24;STROKE_W=1;STROKE_COL=0xFFDADCE0;CARD_PAD=15;ELEV=2;}
  else if(AESTHETIC==21){BG=0xFF0D0D10;BG2=0xFF21151D;CARD=0xFF1B1B20;CARD2=0xFF29242B;ACCENT=0xFFD96C8B;
   TXT=0xFFF4F1F3;MUT=0xFFB8ADB3;CARD_RADIUS=8;BTN_RADIUS=24;STROKE_W=1;STROKE_COL=0xFF3A3038;CARD_PAD=15;ELEV=3;}
  else if(AESTHETIC==19){BG=0xFF0A0800;BG2=0xFF2A1F00;CARD=0xFF1A1405;CARD2=0xFF2E2408;ACCENT=0xFFFFC400;
   TXT=0xFFFFF8E1;MUT=0xFFD8C58A;CARD_RADIUS=18;BTN_RADIUS=24;STROKE_W=1;STROKE_COL=0xFF8A6D00;CARD_PAD=15;ELEV=4;}
  else if(AESTHETIC==20){BG=0xFFFBF3E4;BG2=0xFFEAD9BE;CARD=0xFFFFFBF2;CARD2=0xFFF1E2C8;ACCENT=0xFF6F4E37;
   TXT=0xFF2B1D12;MUT=0xFF7A6650;CARD_RADIUS=20;BTN_RADIUS=24;STROKE_W=1;STROKE_COL=0xFFD8BE96;CARD_PAD=16;ELEV=3;}}
 int lighten(int c,int amt){int r=Math.min(255,Color.red(c)+amt),g=Math.min(255,Color.green(c)+amt),b=Math.min(255,Color.blue(c)+amt);
  return Color.rgb(r,g,b);}
 // Readable text colour for any button background. The Mono aesthetic sets
 // ACCENT=white, so hard-coding white text on accent buttons made labels
 // invisible (white-on-white pills). Pick black/white by WCAG luminance
 // contrast instead — also fixes amber/green/blue accents.
 int onColor(int bg){double r=Color.red(bg)/255.0,g=Color.green(bg)/255.0,b=Color.blue(bg)/255.0;
  r=r<=0.03928?r/12.92:Math.pow((r+0.055)/1.055,2.4);
  g=g<=0.03928?g/12.92:Math.pow((g+0.055)/1.055,2.4);
  b=b<=0.03928?b/12.92:Math.pow((b+0.055)/1.055,2.4);
  double lum=0.2126*r+0.7152*g+0.0722*b;
  return lum>0.179?0xFF111111:0xFFFFFFFF;}
 List<Button> tabBtns=new ArrayList<>();
 LinearLayout root,content,mini;TextView titleBar,miniTitle,miniSub;Button miniPlay,miniBack,miniFwd;ImageView miniArt,miniAppLogo;
 JSONArray subs=new JSONArray(); // {title,feed,art,eps:[{t,audio,video,link,date,desc,guid}]}
 JSONObject progress=new JSONObject(),downloads=new JSONObject(),videoCache=new JSONObject(),channelCache=new JSONObject(),playCounts=new JSONObject(),favourites=new JSONObject(),played=new JSONObject(),favPods=new JSONObject();
 JSONArray queue=new JSONArray();
 String sortMode="latest",searchQuery="";boolean favouritesOnly=false;Runnable sleepRunnable=null;
 ExecutorService scanEx=Executors.newFixedThreadPool(2);Set<String> scanning=Collections.synchronizedSet(new HashSet<>());String screen="home";JSONObject screenSub=null;
 PlaybackService.Facade mp;JSONObject curEp,curSub;Handler h=new Handler(Looper.getMainLooper());SeekBar seek;TextView timeLab,nowTitle,nowSub;Button playBtn,speedBtn;float speed=1f;boolean seeking=false;
 ExecutorService ex=Executors.newFixedThreadPool(4);
 // Bounded artwork cache (~12MB) — full-size podcast art was OOM-crashing the app.
 android.util.LruCache<String,Bitmap> artCache=new android.util.LruCache<String,Bitmap>(24*1024*1024){
  protected int sizeOf(String k,Bitmap v){return v.getByteCount();}};
 Set<String> artLoading=Collections.synchronizedSet(new HashSet<>());
 // Dedicated artwork pool: thumbnails used to queue behind matching,
 // downloads and feed refreshes on the shared pool, so rows scrolled
 // into view sat on placeholders. Waiters fix a second bug: a view
 // asking for art already loading returned and never got the bitmap.
 ExecutorService artEx=Executors.newFixedThreadPool(6);
 Map<String,List<ImageView>> artWaiters=Collections.synchronizedMap(new HashMap<>());
 Map<String,Long> dateCache=new HashMap<>();Map<String,String> md5Cache=new HashMap<>();
 Map<JSONObject,String> epKeyCache=Collections.synchronizedMap(new WeakHashMap<>());
 ExecutorService saveEx=Executors.newSingleThreadExecutor();volatile boolean saveQueued=false;
 boolean scanRefreshQueued=false;int podcastLimit=50;String lastMiniArt="",lastMiniTitle="";
 String lastErrShown="";Dialog splashDialog=null;int pendingResumeSec=-1;String pendingVideoId=null;
 int dp(int v){return (int)(v*getResources().getDisplayMetrics().density);}
 // ---------- Responsive layout (small phone / phone / foldable / tablet) ----------
 // Width breakpoints in dp, following Material window-size classes:
 //   compact  <600   phone (foldable folded, small phones <360 extra-compact)
 //   medium   600-839 foldable unfolded / small tablet -> 2-column cards
 //   expanded >=840  tablet / large foldable -> centred max-width, 2-3 columns
 int widthDp(){return getResources().getConfiguration().screenWidthDp;}
 int heightDp(){return getResources().getConfiguration().screenHeightDp;}
 boolean compact(){return widthDp()<600;}
 boolean tiny(){return widthDp()<360;}
 boolean medium(){return widthDp()>=600&&widthDp()<840;}
 boolean expanded(){return widthDp()>=840;}
 boolean landscape(){return widthDp()>heightDp();}
 int sidePad(){int w=widthDp();int max=1120;return dp(Math.max(tiny()?10:16,(w-Math.min(w,max))/2+(tiny()?10:16)));}
 int cols(){if(compact())return 1;
   if(screen.equals("library")||screen.equals("discover"))return expanded()&&widthDp()>=1000?3:2;
   return 2;} // episodes / add cards: 2 readable columns on foldable & tablet
 int cardWidthDp(){return (Math.min(widthDp(),1120)-32)/cols();}
 boolean narrowCard(){return cardWidthDp()<380;}
 LinearLayout gridRow=null;int gridCount=0;
 void flushGrid(){gridRow=null;gridCount=0;}
 // Content column that closes any open card grid when a non-card view is added,
 // so headings/buttons always break the grid in the right place.
 class RespLayout extends LinearLayout{RespLayout(){super(MainActivity.this);setOrientation(VERTICAL);}
  public void addView(View v){if(!"gridrow".equals(v.getTag()))flushGrid();super.addView(v);}
  public void addView(View v,ViewGroup.LayoutParams lp){if(!"gridrow".equals(v.getTag()))flushGrid();super.addView(v,lp);}
  public void removeAllViews(){flushGrid();super.removeAllViews();}}
 void addCardTo(LinearLayout parent,LinearLayout c){
   if(cols()==1){LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(0,dp(6),0,dp(6));parent.addView(c,p);return;}
   if(gridRow==null||gridCount>=cols()||gridRow.getParent()!=parent){gridRow=new LinearLayout(this);gridRow.setTag("gridrow");
     gridRow.setBaselineAligned(false);parent.addView(gridRow,new LinearLayout.LayoutParams(-1,-2));gridCount=0;}
   LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,-2,1);
   p.setMargins(gridCount==0?0:dp(6),dp(6),gridCount==cols()-1?0:dp(6),dp(6));
   gridRow.addView(c,p);gridCount++;}
 void addCardView(LinearLayout c,boolean full){
   if(full||cols()==1){flushGrid();LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(0,dp(6),0,dp(6));content.addView(c,p);return;}
   if(gridRow==null||gridCount>=cols()){gridRow=new LinearLayout(this);gridRow.setTag("gridrow");
     gridRow.setBaselineAligned(false);content.addView(gridRow,new LinearLayout.LayoutParams(-1,-2));gridCount=0;}
   LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,-2,1);
   p.setMargins(gridCount==0?0:dp(6),dp(6),gridCount==cols()-1?0:dp(6),dp(6));
   gridRow.addView(c,p);gridCount++;}
 public void onConfigurationChanged(android.content.res.Configuration nc){super.onConfigurationChanged(nc);
   // Fold/unfold, rotate, split-screen resize: relayout for the new width,
   // keeping the current screen (and playback, which lives in the service).
   String scr=screen;JSONObject sub=screenSub;buildUI();
   if(scr.equals("continue"))showContinue();else if(scr.equals("latest"))showLatest();
   else if(scr.equals("library"))showLibrary();else if(scr.equals("downloads"))showDownloads();
   else if(scr.equals("discover"))showDiscover();else if(scr.equals("add"))showAdd();else if(scr.equals("settings"))showSettings();else if(scr.equals("themes"))showThemes();else if(scr.equals("queue"))showQueue();
   else if(scr.equals("podcast")&&sub!=null)showPodcast(sub);
   else if(scr.equals("player")&&curEp!=null)showPlayer();else showHome();
   syncPlayer();}
 public void onMultiWindowModeChanged(boolean inMulti){super.onMultiWindowModeChanged(inMulti);
   onConfigurationChanged(getResources().getConfiguration());}
 GradientDrawable round(int c,int r){GradientDrawable g=new GradientDrawable();g.setColor(c);g.setCornerRadius(dp(r));
   // Professional finish: every surface gets a hairline edge so cards and
   // controls read as designed objects, not flat blocks, in every theme.
   if(c==CARD||c==CARD2)g.setStroke(dp(Math.max(1,STROKE_W)),STROKE_W>0?STROKE_COL:lighten(c,22));
   else if(c==ACCENT)g.setStroke(dp(1),lighten(c,28));
   return g;}
 void roundedArt(ImageView iv,int radiusDp){
   iv.setClipToOutline(true);
   iv.setOutlineProvider(new android.view.ViewOutlineProvider(){
     public void getOutline(View v,android.graphics.Outline o){
       o.setRoundRect(0,0,v.getWidth(),v.getHeight(),dp(radiusDp));}});}
 Typeface fontFace(boolean bold){Typeface base=FONT==1?Typeface.SERIF:FONT==2?Typeface.MONOSPACE:Typeface.DEFAULT;
   return bold?Typeface.create(base,Typeface.BOLD):base;}
 TextView tv(String s,float sz,int col,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(sz);t.setTextColor(col);
   t.setTypeface(fontFace(bold));if(TRACKING>0)t.setLetterSpacing(TRACKING);if(UPPER&&bold)t.setAllCaps(true);return t;}
 Button btn(String s,int bg){Button b=new Button(this);b.setText(s);b.setTextColor(onColor(bg));b.setAllCaps(UPPER);b.setTypeface(fontFace(true));b.setLetterSpacing(Math.max(TRACKING,0.01f));b.setSingleLine(true);b.setMaxLines(1);b.setEllipsize(TextUtils.TruncateAt.END);b.setBackground(round(bg,BTN_RADIUS));b.setPadding(dp(14),dp(8),dp(14),dp(8));b.setMinHeight(dp(44));b.setStateListAnimator(null);return b;}
 TextView oneLine(TextView t,int lines){t.setMaxLines(lines);t.setEllipsize(TextUtils.TruncateAt.END);if(lines==1)t.setSingleLine(true);return t;}
 TextView titleTv(String s,float sz,int col,boolean bold,int lines){return oneLine(tv(s,sz,col,bold),lines);}
 LinearLayout.LayoutParams lp(int w,int hh,int m){LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(w,hh);p.setMargins(m,m,m,m);return p;}
 void toast(String s){runOnUiThread(()->Toast.makeText(this,s,Toast.LENGTH_LONG).show());}
 SharedPreferences prefs(){return getSharedPreferences("casttube",MODE_PRIVATE);}
 void save(){if(saveQueued)return;saveQueued=true;
  // Debounce + serialise off the UI thread: save() is called constantly
  // (progress, scans, plays) and subs JSON can be megabytes.
  h.postDelayed(()->{saveQueued=false;saveEx.execute(()->{try{
   String a,b,c,d,e,f,g,i2,fp,qu;synchronized(this){a=subs.toString();b=progress.toString();c=downloads.toString();
    d=videoCache.toString();e=channelCache.toString();f=playCounts.toString();g=favourites.toString();i2=played.toString();fp=favPods.toString();qu=queue.toString();}
   prefs().edit().putString("subs",a).putString("progress",b).putString("downloads",c).putString("videoCache",d)
    .putString("channelCache",e).putString("playCounts",f).putString("favourites",g).putString("played",i2).putString("favPods",fp).putString("queue",qu)
    .putString("sortMode",sortMode).apply();}catch(Exception ex2){}});},600);}
 void saveNow(){try{String a,b,c,d,e,f,g,i2,fp,qu;synchronized(this){a=subs.toString();b=progress.toString();c=downloads.toString();
   d=videoCache.toString();e=channelCache.toString();f=playCounts.toString();g=favourites.toString();i2=played.toString();fp=favPods.toString();qu=queue.toString();}
  prefs().edit().putString("subs",a).putString("progress",b).putString("downloads",c).putString("videoCache",d)
   .putString("channelCache",e).putString("playCounts",f).putString("favourites",g).putString("played",i2).putString("favPods",fp).putString("queue",qu)
   .putString("sortMode",sortMode).commit();}catch(Exception e){}}
 void reloadDownloads(){try{downloads=new JSONObject(prefs().getString("downloads","{}"));
  played=new JSONObject(prefs().getString("played","{}"));}catch(Exception e){}}
 void load(){try{subs=new JSONArray(prefs().getString("subs","[]"));progress=new JSONObject(prefs().getString("progress","{}"));downloads=new JSONObject(prefs().getString("downloads","{}"));videoCache=new JSONObject(prefs().getString("videoCache","{}"));channelCache=new JSONObject(prefs().getString("channelCache","{}"));playCounts=new JSONObject(prefs().getString("playCounts","{}"));favourites=new JSONObject(prefs().getString("favourites","{}"));played=new JSONObject(prefs().getString("played","{}"));favPods=new JSONObject(prefs().getString("favPods","{}"));queue=new JSONArray(prefs().getString("queue","[]"));sortMode=prefs().getString("sortMode","latest");
  boolean trimmed=false;
  for(int i=0;i<subs.length();i++){JSONObject su=subs.optJSONObject(i);if(su==null)continue;
   JSONArray ea=su.optJSONArray("eps");if(ea!=null&&ea.length()>100){
    JSONArray keep=new JSONArray();for(int j=0;j<100;j++)keep.put(ea.optJSONObject(j));
    su.put("eps",keep);trimmed=true;}}
  applyCachedVideos();
  if(trimmed)save();}catch(Exception e){}}
 protected void onCreate(Bundle b){super.onCreate(b);
  // Record any crash so it can be diagnosed instead of silently dying.
  Thread.setDefaultUncaughtExceptionHandler((t,e)->{try{
   java.io.StringWriter sw=new java.io.StringWriter();
   e.printStackTrace(new java.io.PrintWriter(sw));
   prefs().edit().putString("lastCrash",sw.toString()).commit();}catch(Exception ignored){}
   android.os.Process.killProcess(android.os.Process.myPid());});
  load();
  // v2.5.1: themes were hard to find and a previously-chosen look could
  // hide the red/black default. Reset appearance once to red/black Studio;
  // choices made after this are kept as normal.
  // Fresh installs start on Spootiffy (applyTheme default); existing
  // explicit theme choices are never overridden.
  applyTheme();
  String crash=prefs().getString("lastCrash","");
  if(!crash.isEmpty()){prefs().edit().remove("lastCrash").apply();
   h.postDelayed(()->toast("Recovered from a crash"),800);}
  speed=prefs().getFloat("defaultSpeed",1f);buildUI();showSplash();
  PlaybackService.uiCallback=()->{reloadDownloads();syncPlayer();};
  if(PlaybackService.episode()!=null){curEp=PlaybackService.episode();curSub=PlaybackService.podcast();syncPlayer();tick();}
  NewEpisodeReceiver.schedule(this);showStartScreen();handleIntent(getIntent());checkForUpdate(false);
  h.postDelayed(this::maybeBatteryPrompt,1800);
  if(!prefs().getBoolean("welcomeSeen",false)){prefs().edit().putBoolean("welcomeSeen",true).apply();
   h.postDelayed(()->new AlertDialog.Builder(this).setTitle("Welcome to CastSwitch")
    .setMessage("Listen here. Watch there.\n\n• Subscribe to podcasts, tap Watch video to continue on YouTube at your exact place.\n• Back to CastSwitch notification: tap Type time and type e.g. 24 or 13:32 to resume audio exactly there.\n• Android Auto, downloads, favourites and Continue included.\n• Updates are checked from GitHub in the background.\n\nCastSwitch is free. If it helps, please consider donating via Buy Me a Coffee in Settings.")
    .setPositiveButton("Get started",null).show(),1200);}
  if(getIntent()!=null&&getIntent().getBooleanExtra("cleanupPrompt",false))
   h.postDelayed(this::cleanupDialog,600);
  if(feedRefreshDue()
   ||(getIntent()!=null&&getIntent().getBooleanExtra("refresh",false)))refreshAll();
  else{ensureAutoDownloads(false);prefetchLibraryArt();}}
 protected void onNewIntent(Intent i){super.onNewIntent(i);setIntent(i);handleIntent(i);
  if(i!=null&&i.getBooleanExtra("cleanupPrompt",false))h.postDelayed(this::cleanupDialog,400);
  if(i!=null&&i.getBooleanExtra("refresh",false))refreshAll();
  String open=i==null?null:i.getStringExtra("openScreen");
  if("downloads".equals(open))showDownloads();}
 void showStartScreen(){String s=prefs().getString("startScreen","home");
  if(s.equals("continue"))showContinue();else if(s.equals("latest"))showLatest();
  else if(s.equals("library"))showLibrary();else if(s.equals("downloads"))showDownloads();
  else if(s.equals("discover"))showDiscover();else if(s.equals("add"))showAdd();
  else if(s.equals("settings"))showSettings();else showHome();}
 void ensureAutoDownloads(boolean force){
  if(!AutoDownloads.enabled(this)&&!force)return;
  if(!force&&!"open".equals(prefs().getString("autoDlWhen","new")))return;
  saveNow();
  ex.execute(()->{int n=AutoDownloads.run(this,false,force);reloadDownloads();
   if(n>0)toast("⬇ "+n+" episode"+(n==1?"":"s")+" downloaded for offline");
   runOnUiThread(()->{if(screen.equals("downloads")||screen.equals("settings"))refreshScreen();});});}
 boolean feedRefreshDue(){
  String f=prefs().getString("feedRefreshFreq",
   prefs().getBoolean("refreshOnOpen",false)?"open":"6h");
  if(f.equals("manual"))return false;
  if(f.equals("open"))return true;
  long hrs=f.equals("1h")?1:f.equals("3h")?3:f.equals("12h")?12:f.equals("24h")?24:6;
  return System.currentTimeMillis()-prefs().getLong("lastFeedRefresh",0)>=hrs*3600000L;}
 void showSplash(){
  if(!prefs().getBoolean("splashEnabled",true))return;
  try{Dialog d=new Dialog(this,android.R.style.Theme_Black_NoTitleBar_Fullscreen);
   LinearLayout box=new LinearLayout(this);box.setOrientation(LinearLayout.VERTICAL);
   box.setGravity(Gravity.CENTER);box.setBackgroundColor(0xFF000000);
   ImageView logo=new ImageView(this);logo.setImageResource(R.drawable.logo);
   box.addView(logo,lp(dp(150),dp(150),0));
   TextView name=tv("CastSwitch",30,0xFFFFFFFF,true);name.setGravity(Gravity.CENTER);
   box.addView(name);
   TextView tag=tv("Listen here. Watch there. Never lose your place.",14,0xFF1DB954,true);
   tag.setGravity(Gravity.CENTER);tag.setPadding(dp(24),dp(8),dp(24),0);box.addView(tag);
   d.setContentView(box);d.setCancelable(true);splashDialog=d;d.show();
   box.setOnClickListener(v->{try{d.dismiss();}catch(Exception e){}});
   h.postDelayed(()->{try{if(d.isShowing())d.dismiss();}catch(Exception e){}},1200);
  }catch(Exception e){}}
 String artOf(JSONObject ep,JSONObject sub){
  String a=ep==null?"":ep.optString("art");
  if(a.isEmpty()&&sub!=null)a=sub.optString("art");
  return a;}
 void sharePod(JSONObject sub,JSONObject ep){
  StringBuilder t=new StringBuilder();
  if(ep!=null)t.append(sub.optString("title")).append(" — ").append(ep.optString("t"));
  else t.append(sub.optString("title"));
  String link=ep==null?"":!ep.optString("video").isEmpty()?ep.optString("video"):ep.optString("link");
  if(!link.isEmpty())t.append("\n").append(link);
  if(!sub.optString("feed").isEmpty())t.append("\nRSS: ").append(sub.optString("feed"));
  t.append("\n\n🎧 Listen in CastSwitch — switch between audio and video without losing your place:\nhttps://github.com/podtube-app/CastSwitch/releases/latest");
  Intent i=new Intent(Intent.ACTION_SEND);i.setType("text/plain");
  i.putExtra(Intent.EXTRA_SUBJECT,ep==null?sub.optString("title"):ep.optString("t"));
  i.putExtra(Intent.EXTRA_TEXT,t.toString());
  startActivity(Intent.createChooser(i,ep==null?"Share podcast":"Share episode"));}
 void buildUI(){
  root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);
  root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,new int[]{BG,BG2}));
  LinearLayout head=new LinearLayout(this);head.setOrientation(LinearLayout.HORIZONTAL);head.setGravity(Gravity.CENTER_VERTICAL);head.setPadding(sidePad(),dp(tiny()?8:14),sidePad(),dp(8));
  ImageView logo=new ImageView(this);logo.setImageResource(R.drawable.logo);roundedArt(logo,12);int logoSz=tiny()?34:compact()?40:48;head.addView(logo,lp(dp(logoSz),dp(logoSz),0));
  LinearLayout ht=new LinearLayout(this);ht.setOrientation(LinearLayout.VERTICAL);ht.setPadding(dp(12),0,0,0);
  TextView appName=titleTv("CastSwitch",tiny()?18:compact()?21:25,TXT,true,1);appName.setLetterSpacing(-0.01f);ht.addView(appName);if(!tiny())ht.addView(titleTv("Listen here. Watch there.",12,MUT,false,1));head.addView(ht,new LinearLayout.LayoutParams(0,-2,1));
  if(prefs().getBoolean("showThemeButton",true)){
   Button themesBtn=btn("🎨",CARD2);themesBtn.setTextSize(18);themesBtn.setContentDescription("Themes");
   themesBtn.setPadding(dp(2),dp(8),dp(2),dp(8));themesBtn.setEllipsize(null);
   themesBtn.setOnClickListener(v->showThemes());head.addView(themesBtn,lp(dp(52),dp(44),dp(4)));}
  Button addBtn=btn("+",ACCENT);addBtn.setTextSize(20);addBtn.setContentDescription("Add podcast");
  addBtn.setPadding(dp(2),dp(8),dp(2),dp(8));addBtn.setOnClickListener(v->showAdd());
  head.addView(addBtn,lp(dp(52),dp(44),dp(4)));
  Button gear=btn("⚙",CARD2);gear.setTextSize(18);gear.setContentDescription("Settings");
  gear.setPadding(dp(2),dp(8),dp(2),dp(8));gear.setEllipsize(null);
  gear.setOnClickListener(v->showSettings());head.addView(gear,lp(dp(52),dp(44),dp(4)));
  root.addView(head);
  tabBtns.clear();
  ScrollView sv=new ScrollView(this);content=new RespLayout();content.setPadding(sidePad(),dp(8),sidePad(),dp(16));sv.addView(content);
  root.addView(sv,new LinearLayout.LayoutParams(-1,0,1));
  mini=new LinearLayout(this);mini.setOrientation(LinearLayout.HORIZONTAL);mini.setGravity(Gravity.CENTER_VERTICAL);
  GradientDrawable miniBg=round(CARD,CARD_RADIUS);miniBg.setStroke(dp(2),ACCENT);mini.setBackground(miniBg);
  LinearLayout.LayoutParams miniLp=new LinearLayout.LayoutParams(-1,-2);miniLp.setMargins(sidePad()-dp(6),dp(6),sidePad()-dp(6),dp(10));mini.setLayoutParams(miniLp);
  mini.setPadding(dp(12),dp(10),dp(12),dp(10));mini.setVisibility(View.GONE);
  miniAppLogo=new ImageView(this);miniAppLogo.setScaleType(ImageView.ScaleType.CENTER_CROP);roundedArt(miniAppLogo,10);miniAppLogo.setImageResource(R.drawable.logo);int miniSz=tiny()?40:52;miniAppLogo.setVisibility(View.GONE);mini.addView(miniAppLogo,lp(dp(miniSz),dp(miniSz),0));
  miniArt=new ImageView(this);miniArt.setScaleType(ImageView.ScaleType.CENTER_CROP);roundedArt(miniArt,10);miniArt.setImageResource(R.drawable.logo);LinearLayout.LayoutParams maLp=lp(dp(miniSz),dp(miniSz),0);maLp.leftMargin=dp(6);mini.addView(miniArt,maLp);
  LinearLayout mt=new LinearLayout(this);mt.setOrientation(LinearLayout.VERTICAL);mt.setPadding(dp(10),0,dp(6),0);
  mt.addView(titleTv("▶ NOW PLAYING — tap to open",10,ACCENT,true,1));
  miniTitle=titleTv("",tiny()?13:15,TXT,true,1);miniSub=titleTv("",11,MUT,false,1);mt.addView(miniTitle);mt.addView(miniSub);
  mini.addView(mt,new LinearLayout.LayoutParams(0,-2,1));
  miniBack=btn("-10s",CARD2);if(tiny())miniBack.setVisibility(View.GONE);miniBack.setTextSize(12);miniBack.setPadding(dp(8),dp(6),dp(8),dp(6));miniBack.setOnClickListener(v->seekByMs(-10000));mini.addView(miniBack);
  miniPlay=btn("▶",ACCENT);miniPlay.setTextSize(20);miniPlay.setPadding(dp(14),dp(8),dp(14),dp(8));miniPlay.setOnClickListener(v->togglePlay());mini.addView(miniPlay,lp(-2,-2,dp(4)));
  miniFwd=btn("+30s",CARD2);if(tiny())miniFwd.setVisibility(View.GONE);miniFwd.setTextSize(12);miniFwd.setPadding(dp(8),dp(6),dp(8),dp(6));miniFwd.setOnClickListener(v->seekByMs(30000));mini.addView(miniFwd);
  Button miniYt=btn("📺",CARD2);miniYt.setTextSize(16);miniYt.setContentDescription("Watch on YouTube");
  miniYt.setOnClickListener(v->{if(curSub!=null&&curEp!=null)watchVideo(curSub,curEp);});
  mini.addView(miniYt,lp(-2,-2,dp(4)));
  mini.setOnClickListener(v->showPlayer());
  root.addView(mini);
  LinearLayout bottomNav=new LinearLayout(this);bottomNav.setPadding(dp(6),dp(4),dp(6),dp(8));
  String[] navNames={"Latest","Continue","Library","Discover"};
  for(int i=0;i<navNames.length;i++){final int idx=i;Button t=btn(navNames[i],CARD2);
   t.setTextSize(12);t.setPadding(dp(2),dp(9),dp(2),dp(9));
   t.setOnClickListener(v->{if(idx==0)showLatest();else if(idx==1)showContinue();
    else if(idx==2)showLibrary();else showDiscover();});
   LinearLayout.LayoutParams np=new LinearLayout.LayoutParams(0,-2,1);np.setMargins(dp(3),0,dp(3),0);
   bottomNav.addView(t,np);tabBtns.add(t);}
  root.addView(bottomNav);setContentView(root);
 }
 void clear(){content.removeAllViews();
  String[] order={"latest","continue","library","discover"};
  for(int i=0;i<tabBtns.size()&&i<order.length;i++){Button t=tabBtns.get(i);
   boolean sel=order[i].equals(screen);t.setBackground(round(sel?ACCENT:CARD2,BTN_RADIUS));
   t.setTextColor(onColor(sel?ACCENT:CARD2));}}
 void heading(String s,String sub){content.addView(titleTv(s,tiny()?19:compact()?22:27,TXT,true,1));if(sub!=null){TextView t=oneLine(tv(sub,13,MUT,false),2);t.setPadding(0,dp(4),0,dp(12));content.addView(t);}}
 LinearLayout card(){return card(false);}
 LinearLayout card(boolean full){LinearLayout c=new LinearLayout(this);c.setOrientation(LinearLayout.VERTICAL);c.setBackground(round(CARD,CARD_RADIUS));
  int pad=narrowCard()?10:CARD_PAD;c.setPadding(dp(pad),dp(14),dp(pad),dp(14));c.setElevation(dp(Math.max(2,ELEV)));addCardView(c,full);return c;}
 void artInto(ImageView iv,String url){artInto(iv,url,72);}
 // Size-aware artwork: decode at (at least) the size it will be shown at.
 // The old fixed <=256px downsample could land at ~130px (power-of-two
 // sampling) and was then stretched over 320dp of player art = blurry.
 void artInto(ImageView iv,String url,int targetDp){
  if(url==null||url.isEmpty()){iv.setTag("");iv.setImageResource(R.drawable.logo);return;}
  String u0=url.trim().replace("100x100","600x600");
  if(u0.startsWith("//"))u0="https:"+u0;
  final String u=u0;
  int targetPx=dp(targetDp);
  final int bucket=targetPx<=256?256:targetPx<=512?512:1024;
  final String key=u+"@"+bucket;iv.setTag(key);
  Bitmap hit=artCache.get(key);if(hit!=null){iv.setImageBitmap(hit);return;}
  Bitmap small=artCache.get(u+"@256");if(small!=null)iv.setImageBitmap(small);
  else iv.setImageResource(R.drawable.logo);
  synchronized(artWaiters){
   List<ImageView> w=artWaiters.get(key);
   if(w!=null){if(!w.contains(iv))w.add(iv);return;}
   List<ImageView> first=new ArrayList<>();first.add(iv);artWaiters.put(key,first);}
  loadArt(key,u,bucket);}
 // Memory -> disk -> network. Disk cache survives restarts, so artwork
 // is simply there when scrolling instead of re-downloading every
 // launch; sized buckets keep it sharp without full-size decodes.
 void loadArt(String key,String u,int bucket){
  artEx.execute(()->{Bitmap bm=readArtDisk(key);
   if(bm==null){bm=fetchArtBitmap(u,bucket);
    if(bm==null&&u.startsWith("http://"))bm=fetchArtBitmap("https://"+u.substring(7),bucket);
    if(bm==null){int q=u.indexOf('?');if(q>0)bm=fetchArtBitmap(u.substring(0,q),bucket);}
    if(bm!=null)writeArtDisk(key,bm);}
   List<ImageView> waiters;
   synchronized(artWaiters){waiters=artWaiters.remove(key);}
   if(bm!=null){artCache.put(key,bm);final Bitmap fb=bm;
    if(waiters!=null)runOnUiThread(()->{
     for(ImageView v:waiters)if(key.equals(v.getTag()))v.setImageBitmap(fb);});}});}
 java.io.File artDiskFile(String key){
  java.io.File dir=new java.io.File(getCacheDir(),"art");
  if(!dir.exists())dir.mkdirs();
  return new java.io.File(dir,md5Raw(key)+".jpg");}
 Bitmap readArtDisk(String key){
  try{java.io.File f=artDiskFile(key);
   if(f.exists()&&f.length()>100){f.setLastModified(System.currentTimeMillis());
    return BitmapFactory.decodeFile(f.getAbsolutePath());}}catch(Exception e){}
  return null;}
 void writeArtDisk(String key,Bitmap bm){
  try{java.io.File f=artDiskFile(key);
   try(java.io.FileOutputStream os=new java.io.FileOutputStream(f)){
    bm.compress(Bitmap.CompressFormat.JPEG,85,os);}
   // Cap disk cache ~60MB, oldest first.
   java.io.File[] files=f.getParentFile().listFiles();
   if(files!=null){long total=0;for(java.io.File x:files)total+=x.length();
    if(total>60L*1024*1024){Arrays.sort(files,(a,b)->Long.compare(a.lastModified(),b.lastModified()));
     for(java.io.File x:files){if(total<=48L*1024*1024)break;total-=x.length();x.delete();}}}}
  catch(Exception e){}}
 // Warm memory+disk for library/latest artwork before it scrolls
 // into view. Cheap: deduped, disk-first, dedicated pool.
 boolean artPrefetched=false;
 void prefetchLibraryArt(){
  if(artPrefetched)return;artPrefetched=true;
  for(int i=0;i<subs.length();i++){JSONObject s=subs.optJSONObject(i);if(s==null)continue;
   prefetchArt(s.optString("art"),72);
   JSONArray e=s.optJSONArray("eps");
   if(e!=null)for(int j=0;j<Math.min(2,e.length());j++){
    JSONObject ep=e.optJSONObject(j);if(ep!=null)prefetchArt(artOf(ep,s),72);}}}
 void prefetchArt(String url,int targetDp){
  if(url==null||url.isEmpty())return;
  String u=url.trim().replace("100x100","600x600");
  if(u.startsWith("//"))u="https:"+u;
  int bucket=dp(targetDp)<=256?256:512;
  String key=u+"@"+bucket;
  if(artCache.get(key)!=null)return;
  synchronized(artWaiters){if(artWaiters.containsKey(key))return;
   artWaiters.put(key,new ArrayList<>());}
  loadArt(key,u,bucket);}
 // One download, manual redirect following (incl. http->https, which
 // URL.openStream refuses), real browser UA — many podcast CDNs 403 or
 // redirect artwork, which left thumbnails blank.
 Bitmap fetchArtBitmap(String u,int bucket){
  String cur=u;
  for(int hop=0;hop<6;hop++){
   HttpURLConnection c=null;
   try{c=(HttpURLConnection)new URL(cur).openConnection();
    c.setInstanceFollowRedirects(false);
    c.setRequestProperty("User-Agent","Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 Chrome/126.0 Mobile Safari/537.36");
    c.setRequestProperty("Accept","image/avif,image/webp,image/png,image/jpeg,*/*");
    c.setConnectTimeout(12000);c.setReadTimeout(15000);
    int code=c.getResponseCode();
    if(code>=300&&code<400){String loc=c.getHeaderField("Location");
     if(loc==null)return null;cur=new URL(new URL(cur),loc).toString();continue;}
    if(code!=200)return null;
    ByteArrayOutputStream bos=new ByteArrayOutputStream();
    try(InputStream in=c.getInputStream()){byte[] buf=new byte[32768];int n;
     while((n=in.read(buf))>0){bos.write(buf,0,n);if(bos.size()>12000000)break;}}
    byte[] bytes=bos.toByteArray();if(bytes.length<100)return null;
    BitmapFactory.Options o=new BitmapFactory.Options();o.inJustDecodeBounds=true;
    BitmapFactory.decodeByteArray(bytes,0,bytes.length,o);
    int max=Math.max(o.outWidth,o.outHeight);if(max<=0)return null;
    int sample=1;while(max/(sample*2)>=bucket)sample*=2;
    BitmapFactory.Options o2=new BitmapFactory.Options();o2.inSampleSize=sample;
    Bitmap bm=BitmapFactory.decodeByteArray(bytes,0,bytes.length,o2);
    if(bm!=null){int bmMax=Math.max(bm.getWidth(),bm.getHeight());
     if(bmMax>bucket*3/2){float f=(float)bucket/bmMax;
      bm=Bitmap.createScaledBitmap(bm,Math.max(1,(int)(bm.getWidth()*f)),
       Math.max(1,(int)(bm.getHeight()*f)),true);}}
    return bm;
   }catch(Exception e){return null;}
   finally{if(c!=null)c.disconnect();}}
  return null;}

 // ---------- Sorting, search & extras ----------
 long parseDate(String d){if(d==null)return 0;Long cached=dateCache.get(d);if(cached!=null)return cached;
  long v=parseDateRaw(d);if(dateCache.size()>4000)dateCache.clear();dateCache.put(d,v);return v;}
 long parseDateRaw(String d){String t=d.trim();
  String[] fmts={"EEE, dd MMM yyyy HH:mm:ss Z","EEE, dd MMM yyyy HH:mm:ss zzz","EEE, dd MMM yyyy HH:mm:ss","dd MMM yyyy",
   "yyyy-MM-dd'T'HH:mm:ss.SSSXXX","yyyy-MM-dd'T'HH:mm:ssXXX","yyyy-MM-dd'T'HH:mm:ss.SSS'Z'","yyyy-MM-dd'T'HH:mm:ss'Z'",
   "yyyy-MM-dd'T'HH:mm:ss","yyyy-MM-dd"};
  for(String f:fmts)try{java.text.SimpleDateFormat df=new java.text.SimpleDateFormat(f,Locale.UK);
   if(f.endsWith("'Z'"))df.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
   return df.parse(t).getTime();}catch(Exception e){}return 0;}
 // Friendly episode dates: "6h ago" today, "3d ago" this month, then the
 // plain date once it is a month old (raw RSS dates are long and noisy).
 String relativeDate(String raw){
  long t=parseDate(raw);if(t<=0)return raw==null?"":raw.trim();
  long diff=System.currentTimeMillis()-t;
  long mins=Math.abs(diff)/60000L;
  if(Math.abs(diff)<30L*24*3600000L){
   if(mins<2)return diff>=0?"Just now":"Very soon";
   if(mins<60)return diff>=0?mins+"m ago":"in "+mins+"m";
   long hrs=mins/60;
   if(hrs<24)return diff>=0?hrs+"h ago":"in "+hrs+"h";
   long days=hrs/24;
   return diff>=0?days+"d ago":"in "+days+"d";}
  return new java.text.SimpleDateFormat("d MMM yyyy",Locale.UK).format(new Date(t));}
 long addedOf(JSONObject sub){long a=sub.optLong("added",0);if(a>0)return a;
  for(int i=0;i<subs.length();i++)if(subs.optJSONObject(i)==sub)return i+1;return 0;}
 int playsOfPod(JSONObject sub){return playCounts.optInt("pod:"+md5(sub.optString("feed")),0);}
 int playsOfEp(JSONObject ep){return playCounts.optInt(epKey(ep),0);}
 void sortPods(List<JSONObject> list){Collections.sort(list,(a,b)->{
  if(sortMode.equals("az"))return a.optString("title").compareToIgnoreCase(b.optString("title"));
  if(sortMode.equals("added"))return Long.compare(addedOf(b),addedOf(a));
  if(sortMode.equals("listened")){int c=Integer.compare(playsOfPod(b),playsOfPod(a));return c!=0?c:a.optString("title").compareToIgnoreCase(b.optString("title"));}
  // latest: newest episode date first
  return Long.compare(latestDate(b),latestDate(a));});}
 long latestDate(JSONObject sub){JSONArray e=sub.optJSONArray("eps");return e!=null&&e.length()>0?parseDate(e.optJSONObject(0).optString("date")):0;}
 void sortEps(List<JSONObject[]> list){Collections.sort(list,(a,b)->{
  if(sortMode.equals("az"))return a[1].optString("t").compareToIgnoreCase(b[1].optString("t"));
  if(sortMode.equals("added")){int c=Long.compare(addedOf(b[0]),addedOf(a[0]));return c!=0?c:Long.compare(parseDate(b[1].optString("date")),parseDate(a[1].optString("date")));}
  if(sortMode.equals("listened")){int c=Integer.compare(playsOfEp(b[1]),playsOfEp(a[1]));if(c!=0)return c;
   c=Integer.compare(playsOfPod(b[0]),playsOfPod(a[0]));return c!=0?c:Long.compare(parseDate(b[1].optString("date")),parseDate(a[1].optString("date")));}
  return Long.compare(parseDate(b[1].optString("date")),parseDate(a[1].optString("date")));});}
 boolean matches(String... fields){if(searchQuery.isEmpty())return true;String q=searchQuery.toLowerCase(Locale.UK);
  for(String f:fields)if(f!=null&&f.toLowerCase(Locale.UK).contains(q))return true;return false;}
 void sortRow(Runnable refresh){sortRow(refresh,true);}
 void sortRow(Runnable refresh,boolean withSearch){
  boolean shortLab=widthDp()<560;
  String[][] modes={{"latest",shortLab?"🆕 Latest":"🆕 Latest"},{"added",shortLab?"➕ Added":"➕ Recently added"},{"listened",shortLab?"🔥 Listened":"🔥 Most listened"},{"az","🔤 A–Z"}};
  LinearLayout row=new LinearLayout(this);row.setPadding(0,dp(4),0,dp(4));
  LinearLayout row2=null;int mi=0;
  for(String[] m:modes){Button b=btn(m[1],sortMode.equals(m[0])?ACCENT:CARD2);b.setTextSize(tiny()?11:12);b.setPadding(dp(4),dp(6),dp(4),dp(6));
   b.setOnClickListener(v->{sortMode=m[0];save();refresh.run();});
   LinearLayout.LayoutParams lp2=new LinearLayout.LayoutParams(0,-2,1);lp2.setMargins(dp(2),0,dp(2),0);
   if(tiny()&&mi>=2){if(row2==null){row2=new LinearLayout(this);}row2.addView(b,lp2);}else row.addView(b,lp2);mi++;}
  content.addView(row);if(row2!=null)content.addView(row2);
  if(withSearch)searchRow(refresh);}
 void searchRow(Runnable refresh){
  LinearLayout sr=new LinearLayout(this);
  EditText q=new EditText(this);q.setHint("🔍 Search titles…");q.setText(searchQuery);q.setTextColor(TXT);q.setHintTextColor(MUT);
  q.setBackground(round(CARD,14));q.setPadding(dp(12),dp(8),dp(12),dp(8));q.setSingleLine(true);
  sr.addView(q,new LinearLayout.LayoutParams(0,-2,1));
  Button go=btn("Search",ACCENT);go.setOnClickListener(v->{searchQuery=q.getText().toString().trim();refresh.run();});sr.addView(go,lp(-2,-2,dp(3)));
  if(!searchQuery.isEmpty()){Button cl=btn("✕ Clear",CARD2);cl.setOnClickListener(v->{searchQuery="";refresh.run();});sr.addView(cl,lp(-2,-2,dp(3)));}
  content.addView(sr);}
 void setSleepMs(long ms,boolean endEpisode){
  Intent i=new Intent(this,PlaybackService.class);i.setAction(PlaybackService.ACTION_SLEEP);
  i.putExtra("sleepMs",ms);i.putExtra("endEpisode",endEpisode);
  startSvc(i);
  toast(endEpisode?"⏰ Sleep timer: end of episode":ms<=0?"Sleep timer off"
   :"⏰ Pausing in "+Math.round(ms/60000.0)+" minutes");
  h.postDelayed(()->{syncPlayer();if(screen.equals("player"))showPlayer();},250);}
 void sleepTimerDialog(){
  String cur=PlaybackService.sleepLabel();
  String[] opts={"5 minutes","10 minutes","15 minutes","20 minutes","30 minutes","45 minutes",
   "60 minutes","90 minutes","✏️ Custom minutes…","🕐 At a set time…","⏭ End of episode","Off"};
  int[] mins={5,10,15,20,30,45,60,90};
  new AlertDialog.Builder(this).setTitle("⏰ Sleep timer"+(cur.isEmpty()?"":" — "+cur))
   .setItems(opts,(d,w)->{
    if(w<mins.length)setSleepMs(mins[w]*60000L,false);
    else if(w==8){EditText in=new EditText(this);in.setInputType(InputType.TYPE_CLASS_NUMBER);
     in.setHint("Minutes, e.g. 25");in.setTextColor(TXT);in.setHintTextColor(MUT);
     new AlertDialog.Builder(this).setTitle("✏️ Custom sleep timer").setView(in)
      .setPositiveButton("Set",(dd,ww)->{try{int m=Integer.parseInt(in.getText().toString().trim());
        if(m>0&&m<=720)setSleepMs(m*60000L,false);else toast("Enter 1–720 minutes");}
       catch(Exception e){toast("Enter a number of minutes");}})
      .setNegativeButton("Cancel",null).show();}
    else if(w==9){Calendar now=Calendar.getInstance();
     new TimePickerDialog(this,(v,hh,mm)->{Calendar t=Calendar.getInstance();
       t.set(Calendar.HOUR_OF_DAY,hh);t.set(Calendar.MINUTE,mm);t.set(Calendar.SECOND,0);
       if(t.getTimeInMillis()<=System.currentTimeMillis())t.add(Calendar.DAY_OF_YEAR,1);
       setSleepMs(t.getTimeInMillis()-System.currentTimeMillis(),false);
       toast("⏰ Pausing at "+timeLabel(hh,mm));},
      now.get(Calendar.HOUR_OF_DAY),now.get(Calendar.MINUTE),true).show();}
    else if(w==10)setSleepMs(0,true);
    else setSleepMs(0,false);}).show();}
 void statsDialog(){int eps=0,vid=0,dl=0,plays=0;long listenedSec=0;
  for(JSONObject[] pr:allEpisodes()){eps++;if(!pr[1].optString("video").isEmpty())vid++;if(isDownloaded(pr[1]))dl++;
   plays+=playsOfEp(pr[1]);listenedSec+=progress.optInt(epKey(pr[1]),0);}
  new AlertDialog.Builder(this).setTitle("📊 Your CastSwitch")
   .setMessage(subs.length()+" podcasts subscribed\n"+eps+" episodes in feeds\n▶ "+vid+" with a video version found\n⬇ "+dl+" downloaded offline\n★ "+favourites.length()+" favourites\n🎧 "+plays+" plays\n⏱ About "+fmt((int)Math.min(listenedSec,Integer.MAX_VALUE))+" of episode progress saved")
   .setPositiveButton("Nice",null).show();}
 String cleanDesc(String raw){
  if(raw==null)return "";
  String t=raw.replaceAll("(?i)<br\\s*/?>","\n")
   .replaceAll("(?i)</(p|li|div|h[1-6])>","\n\n")
   .replaceAll("(?i)<li[^>]*>","• ")
   .replaceAll("<[^>]+>"," ")
   .replace("&nbsp;"," ").replace("&amp;","&").replace("&quot;","\"")
   .replace("&#39;","'").replace("&apos;","'")
   .replace("&lt;","<").replace("&gt;",">");
  t=t.replaceAll("https?://\\S+","").replaceAll("(?i)\\b(Mon|Tue|Wed|Thu|Fri|Sat|Sun),?\\s+\\d{1,2}\\s+\\w{3,9}\\s+\\d{4}.*?(GMT|UTC|[+-]\\d{4})","").replaceAll("[ \\t]+"," ").replaceAll(" *\\n *","\n")
     .replaceAll("\\n{3,}","\n\n").trim();
  return t;}
 String fullDate(String raw){long t=parseDate(raw);if(t<=0)return raw==null?"":raw.trim();
  return new java.text.SimpleDateFormat("EEE d MMM yyyy, HH:mm",Locale.UK).format(new Date(t));}
 int episodeDuration(JSONObject s,JSONObject ep){
  int d=ep.optInt("dur");if(d>0)return d;
  if(isDownloaded(ep)){try{MediaMetadataRetriever r=new MediaMetadataRetriever();
   r.setDataSource(dlFile(ep).getPath());
   String ms=r.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION);
   r.release();if(ms!=null){d=Integer.parseInt(ms)/1000;
    if(d>0){ep.put("dur",d);save();}}}catch(Exception e){}}
  return d;}
 String matchingDetail(JSONObject s,JSONObject ep){
  StringBuilder b=new StringBuilder();
  int rss=episodeDuration(s,ep);
  b.append("🎧 Audio length: ").append(rss>0?fmt(rss):"not in feed");
  b.append("\n🕐 Released: ").append(fullDate(ep.optString("date")))
   .append(" (").append(relativeDate(ep.optString("date"))).append(")");
  hydrateEpisode(ep);
  JSONObject hit=videoCache.optJSONObject(epKey(ep));
  if(hit==null||hit.optString("vid").isEmpty())hit=videoCache.optJSONObject(altEpKey(ep));
  if(ep.optString("video").isEmpty()){
   b.append("\n▶ Video: not matched yet. Matching uses title, channel,")
    .append(" release date/time, length, episode description and, for close calls, the video transcript.");}
  else{
   b.append("\n▶ Video: matched");
   String chan=!ep.optString("videoChannel").isEmpty()?ep.optString("videoChannel")
    :hit==null?"":hit.optString("channel");
   if(!chan.isEmpty())b.append(" on ").append(chan);
   if(hit!=null&&!hit.optString("title").isEmpty())
    b.append("\n“").append(hit.optString("title")).append("”");
   int vid=hit==null?0:hit.optInt("videoDur");
   if(vid>0){b.append("\n📺 Video length: ").append(fmt(vid));
    if(rss>0){int diff=rss-vid;
     b.append(diff>20?"\n⏱ Audio is "+fmt(diff)+" longer — likely dynamically inserted adverts"
      :diff<-20?"\n⏱ Video is "+fmt(-diff)+" longer than the audio"
      :"\n⏱ Lengths match closely");}}
   if(hit!=null&&hit.optLong("publishedMs")>0)
    b.append("\n🕐 Video uploaded: ")
     .append(new java.text.SimpleDateFormat("EEE d MMM yyyy, HH:mm",Locale.UK)
      .format(new Date(hit.optLong("publishedMs"))));
   if(hit!=null&&hit.optDouble("txScore")>0)
    b.append("\n📝 Transcript check: ")
     .append(Math.round(hit.optDouble("txScore")*100))
     .append("% phrase match")
     .append(hit.optInt("txHits")>0?" ("+hit.optInt("txHits")+" distinctive phrases found)":"")
     .append(hit.optInt("txIntroSec")>0?"\n📝 Episode content in transcript from about "+fmt(hit.optInt("txIntroSec"))+" (diagnostic only, timestamp unchanged)":"");
   if(hit!=null&&hit.has("score"))
    b.append("\n🎯 Match confidence: ")
     .append(Math.round(hit.optDouble("score")*100)).append("%")
     .append(hit.optBoolean("manual")?" (chosen by you, remembered)":" (automatic)");}
  if(advAdDetect()){List<int[]> br=adBreaks(ep);
   if(!br.isEmpty())b.append("\n🧪 Advert breaks detected in feed: ").append(br.size())
     .append(" (timestamps adjusted around them)");
   else if(daiHost(ep))b.append("\n🧪 Dynamic-advert feed detected — sync adjusted accordingly");}
  JSONObject learned=channelCache.optJSONObject(md5(s.optString("feed")));
  if(learned!=null&&learned.optInt("offsetSamples")>0)
   b.append("\n📚 Learned advert offset for this podcast: about ")
    .append(fmt(Math.abs(learned.optInt("offsetSec"))))
    .append(" from ").append(learned.optInt("offsetSamples"))
    .append(learned.optInt("offsetSamples")==1?" match":" matches");
  return b.toString();}
 void episodeDetail(JSONObject s,JSONObject ep){hydrateEpisode(ep);
  ScrollView sv=new ScrollView(this);
  LinearLayout box=new LinearLayout(this);box.setOrientation(LinearLayout.VERTICAL);
  box.setPadding(dp(20),dp(16),dp(20),dp(16));sv.addView(box);
  LinearLayout row=new LinearLayout(this);
  ImageView iv=new ImageView(this);iv.setScaleType(ImageView.ScaleType.CENTER_CROP);roundedArt(iv,12);
  artInto(iv,artOf(ep,s),120);row.addView(iv,lp(dp(76),dp(76),0));
  LinearLayout tx=new LinearLayout(this);tx.setOrientation(LinearLayout.VERTICAL);
  tx.setPadding(dp(12),0,0,0);
  tx.addView(tv(s.optString("title"),12,ACCENT,true));
  tx.addView(tv(ep.optString("t"),18,TXT,true));
  int pos=progress.optInt(epKey(ep),0);
  tx.addView(tv(relativeDate(ep.optString("date"))+" • "+fullDate(ep.optString("date"))
   +(episodeDuration(s,ep)>0?" • "+fmt(episodeDuration(s,ep)):"")
   +(played.optBoolean(epKey(ep))?" • ✓ Played":pos>0?" • ⏸ "+fmt(pos):"")
   +(isDownloaded(ep)?" • ⬇ Downloaded":""),12,MUT,false));
  row.addView(tx,new LinearLayout.LayoutParams(0,-2,1));box.addView(row);
  TextView match=tv(matchingDetail(s,ep),13,TXT,false);
  match.setBackground(round(CARD2,CARD_RADIUS));match.setPadding(dp(12),dp(10),dp(12),dp(10));
  box.addView(match,lp(-1,-2,dp(8)));
  box.addView(tv("Episode description",16,TXT,true));
  String desc=cleanDesc(ep.optString("desc"));
  TextView body=tv(desc.isEmpty()?"No description in this episode's feed.":desc,14,MUT,false);
  body.setPadding(0,dp(6),0,dp(6));box.addView(body);
  AlertDialog d=new AlertDialog.Builder(this).setView(sv)
   .setPositiveButton("▶ Play audio",(dd,w)->playEpisode(s,ep))
   .setNeutralButton(ep.optString("video").isEmpty()?"▶ Find video":"▶ Watch video",
    (dd,w)->watchVideo(s,ep))
   .setNegativeButton("Close",null).show();
  LinearLayout acts=new LinearLayout(this);
  Button dl=btn(isDownloaded(ep)?"🗑 Remove download":"⬇ Download",CARD2);
  dl.setOnClickListener(v->{d.dismiss();
   if(isDownloaded(ep))deleteDownload(ep);else downloadEpisode(s,ep);});
  acts.addView(dl,new LinearLayout.LayoutParams(0,-2,1));
  Button share=btn("⬆ Share + app link",CARD2);
  share.setOnClickListener(v->sharePod(s,ep));
  LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(0,-2,1);sp.leftMargin=dp(6);
  acts.addView(share,sp);box.addView(acts);
  // Stored descriptions are capped to keep the library light; fetch the
  // full text on demand when this one looks truncated.
  if(ep.optString("desc").length()>=950&&!s.optString("feed").isEmpty())
   ex.execute(()->{try{JSONObject fresh=fetchFeed(s.optString("feed"),8000);
     JSONArray ea=fresh.optJSONArray("eps");if(ea==null)return;
     for(int i=0;i<ea.length();i++){JSONObject fe=ea.optJSONObject(i);
      if(fe!=null&&epKey(fe).equals(epKey(ep))){
       String full=cleanDesc(fe.optString("desc"));
       if(full.length()>desc.length()){ep.put("desc",fe.optString("desc"));save();
        runOnUiThread(()->{if(d.isShowing())body.setText(full);});}
       break;}}}catch(Exception e){}});}
 void discoverDetail(JSONObject it){
  ScrollView sv=new ScrollView(this);
  LinearLayout box=new LinearLayout(this);box.setOrientation(LinearLayout.VERTICAL);
  box.setPadding(dp(20),dp(16),dp(20),dp(16));sv.addView(box);
  LinearLayout row=new LinearLayout(this);
  ImageView iv=new ImageView(this);iv.setScaleType(ImageView.ScaleType.CENTER_CROP);roundedArt(iv,12);
  artInto(iv,it.optString("artworkUrl100"),160);row.addView(iv,lp(dp(92),dp(92),0));
  LinearLayout tx=new LinearLayout(this);tx.setOrientation(LinearLayout.VERTICAL);
  tx.setPadding(dp(12),0,0,0);
  tx.addView(tv(it.optString("collectionName"),19,TXT,true));
  tx.addView(tv(it.optString("artistName"),13,ACCENT,true));
  String meta=it.optString("primaryGenreName");
  if(it.optInt("trackCount")>0)meta+=" • "+it.optInt("trackCount")+" episodes";
  if(!it.optString("country").isEmpty())meta+=" • "+it.optString("country");
  if("explicit".equals(it.optString("collectionExplicitness")))meta+=" • Explicit";
  tx.addView(tv(meta,12,MUT,false));
  if(!it.optString("releaseDate").isEmpty())
   tx.addView(tv("Latest release "+relativeDate(it.optString("releaseDate"))
    +" • "+fullDate(it.optString("releaseDate")),12,MUT,false));
  if(!it.optString("_why").isEmpty())
   tx.addView(tv("✨ "+it.optString("_why"),12,ACCENT,true));
  row.addView(tx,new LinearLayout.LayoutParams(0,-2,1));box.addView(row);
  TextView preview=tv("Loading podcast details and latest episodes…",13,MUT,false);
  preview.setPadding(0,dp(12),0,dp(6));box.addView(preview);
  boolean already=alreadySubscribed(it.optString("feedUrl"),it.optString("collectionName"));
  AlertDialog d=new AlertDialog.Builder(this).setView(sv)
   .setPositiveButton(already?"✓ Subscribed":"➕ Subscribe",
    (dd,w)->{if(!already)subscribe(it.optString("feedUrl"));})
   .setNegativeButton("Close",null).show();
  String feed=it.optString("feedUrl");
  if(feed.isEmpty()){preview.setText("No RSS feed listed for this podcast.");return;}
  ex.execute(()->{try{JSONObject pod=fetchFeed(feed,2000);
    StringBuilder b=new StringBuilder();
    String pd=cleanDesc(pod.optString("desc"));
    if(!pd.isEmpty())b.append(pd.length()>900?pd.substring(0,900)+"…":pd).append("\n\n");
    b.append("Latest episodes\n");
    JSONArray ea=pod.optJSONArray("eps");
    if(ea!=null)for(int i=0;i<Math.min(5,ea.length());i++){JSONObject ep=ea.optJSONObject(i);
     if(ep==null)continue;
     b.append("\n• ").append(ep.optString("t"))
      .append("\n  ").append(relativeDate(ep.optString("date")))
      .append(ep.optInt("dur")>0?" • "+fmt(ep.optInt("dur")):"");
     String ed=cleanDesc(ep.optString("desc"));
     if(!ed.isEmpty())b.append("\n  ")
      .append(ed.length()>180?ed.substring(0,180)+"…":ed);}
    runOnUiThread(()->{if(!d.isShowing())return;preview.setText(b.toString());
     if(ea!=null&&ea.length()>0){JSONObject latest=ea.optJSONObject(0);
      Button play=btn("▶ Play latest episode",ACCENT);
      play.setOnClickListener(v->{d.dismiss();playEpisode(pod,latest);});
      box.addView(play,lp(-1,-2,dp(6)));}});
   }catch(Exception e){runOnUiThread(()->{if(d.isShowing())
    preview.setText("Couldn't load details — check connection and try again.");});}});}

 String podKey(JSONObject s){return md5(s.optString("feed")+s.optString("title"));}
 boolean isFavPod(JSONObject s){return favPods.optBoolean(podKey(s));}
 JSONObject slimEp(JSONObject ep){JSONObject o=new JSONObject();try{for(String k:new String[]{"t","audio","video","link","date","guid","art","dur","desc"})if(ep.has(k))o.put(k,ep.opt(k));}catch(Exception e){}return o;}
 JSONObject slimSub(JSONObject s){JSONObject o=new JSONObject();try{for(String k:new String[]{"title","feed","art","author"})if(s.has(k))o.put(k,s.opt(k));}catch(Exception e){}return o;}
 int queueIndex(String key){for(int i=0;i<queue.length();i++)if(key.equals(queue.optJSONObject(i).optString("epKey")))return i;return -1;}
 void addToQueue(JSONObject s,JSONObject ep,boolean next){try{String key=epKey(ep);int old=queueIndex(key);
   if(old>=0){JSONArray nq=new JSONArray();for(int i=0;i<queue.length();i++)if(i!=old)nq.put(queue.optJSONObject(i));queue=nq;}
   JSONObject it=new JSONObject();it.put("epKey",key);it.put("ep",slimEp(ep));it.put("sub",slimSub(s));
   if(next){JSONArray nq=new JSONArray();nq.put(it);for(int i=0;i<queue.length();i++)nq.put(queue.optJSONObject(i));queue=nq;}
   else queue.put(it);
   save();toast(next?"⏭ Playing next: "+ep.optString("t"):"➕ Added to queue ("+queue.length()+")");
  }catch(Exception e){toast("Couldn't add to queue");}}
 void removeFromQueue(int idx){try{JSONArray nq=new JSONArray();for(int i=0;i<queue.length();i++)if(i!=idx)nq.put(queue.optJSONObject(i));queue=nq;save();}catch(Exception e){}}
 void moveQueue(int idx,int dir){int j=idx+dir;if(j<0||j>=queue.length())return;try{JSONObject a=queue.optJSONObject(idx),b=queue.optJSONObject(j);queue.put(idx,b);queue.put(j,a);save();}catch(Exception e){}}
 JSONObject findSubByFeed(String feed){for(int i=0;i<subs.length();i++){JSONObject s=subs.optJSONObject(i);if(feed.equals(s.optString("feed")))return s;}return null;}
 void playQueueItem(int idx){if(idx<0||idx>=queue.length())return;JSONObject it=queue.optJSONObject(idx);
  JSONObject sub=findSubByFeed(it.optJSONObject("sub").optString("feed"));if(sub==null)sub=it.optJSONObject("sub");
  JSONObject ep=it.optJSONObject("ep");removeFromQueue(idx);playEpisode(sub,ep);}
 void showQueue(){screen="queue";screenSub=null;clear();heading("⏭ Up next queue",queue.length()==0?"Nothing queued yet":queue.length()+" episode"+(queue.length()==1?"":"s")+" queued — plays automatically after the current episode.");
  if(queue.length()==0){emptyCard("Add episodes with ⋯ More → Add to queue, or Play next.");return;}
  Button clear=btn("🗑 Clear queue",CARD2);clear.setOnClickListener(v->{queue=new JSONArray();save();showQueue();});content.addView(clear,lp(-1,-2,dp(4)));
  for(int i=0;i<queue.length();i++){final int idx=i;JSONObject it=queue.optJSONObject(i),ep=it.optJSONObject("ep"),sub=it.optJSONObject("sub");
   LinearLayout c=card(true);c.addView(tv((i+1)+". "+sub.optString("title"),12,ACCENT,true));
   c.addView(tv(ep.optString("t"),15,TXT,true));
   LinearLayout r=new LinearLayout(this);
   Button play=btn("▶ Play now",ACCENT);play.setTextSize(12);play.setOnClickListener(v->playQueueItem(idx));r.addView(play,new LinearLayout.LayoutParams(0,-2,1));
   Button up=btn("↑",CARD2);up.setOnClickListener(v->{moveQueue(idx,-1);showQueue();});r.addView(up,lp(dp(52),-2,dp(3)));
   Button down=btn("↓",CARD2);down.setOnClickListener(v->{moveQueue(idx,1);showQueue();});r.addView(down,lp(dp(52),-2,dp(3)));
   Button rem=btn("✕ Remove",CARD2);rem.setTextSize(12);rem.setOnClickListener(v->{removeFromQueue(idx);toast("Removed from queue");showQueue();});r.addView(rem,new LinearLayout.LayoutParams(0,-2,1));
   c.addView(r,lp(-1,-2,dp(6)));}}
 boolean batteryOptimised(){try{android.os.PowerManager pm=(android.os.PowerManager)getSystemService(POWER_SERVICE);
   return Build.VERSION.SDK_INT>=23&&!pm.isIgnoringBatteryOptimizations(getPackageName());}catch(Exception e){return false;}}
 void requestBatteryExemption(){try{Intent i=new Intent(android.provider.Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS);
   i.setData(Uri.parse("package:"+getPackageName()));startActivity(i);}
  catch(Exception e){try{startActivity(new Intent(android.provider.Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS));}catch(Exception e2){toast("Open Settings → Apps → CastSwitch → Battery");}}}
 // One-time first-run prompt (new installs, and existing users who have
 // never been asked): some phones kill background playback / episode and
 // update checks unless the app is exempt from battery optimisation.
 // Asked once only — the choice is remembered and never nagged about;
 // Settings -> About keeps the status and button either way.
 void maybeBatteryPrompt(){
  try{if(prefs().getBoolean("batteryPromptDone",false))return;
   if(!batteryOptimised()){prefs().edit().putBoolean("batteryPromptDone",true).apply();return;}
   new AlertDialog.Builder(this)
    .setTitle("🔋 Keep CastSwitch playing")
    .setMessage("Some phones stop background apps to save battery, which can kill playback, new-episode checks and update checks.\n\nAllow CastSwitch unrestricted battery use so episodes keep playing and checks keep running? You can change this any time in Settings → About.")
    .setPositiveButton("Allow unrestricted battery",(d,w)->{
      prefs().edit().putBoolean("batteryPromptDone",true).apply();
      requestBatteryExemption();})
    .setNegativeButton("Not now",(d,w)->
      prefs().edit().putBoolean("batteryPromptDone",true).apply())
    .setOnCancelListener(d->
      prefs().edit().putBoolean("batteryPromptDone",true).apply())
    .show();
  }catch(Exception e){}}
 String appVersion(){try{return getPackageManager().getPackageInfo(getPackageName(),0).versionName;}catch(Exception e){return "2.62.0";}}
 int cmpVersion(String a,String b){String[] x=a.replaceAll("[^0-9.]","").split("\\."),y=b.replaceAll("[^0-9.]","").split("\\.");
  for(int i=0;i<Math.max(x.length,y.length);i++){int xi=i<x.length&&!x[i].isEmpty()?Integer.parseInt(x[i]):0;
   int yi=i<y.length&&!y[i].isEmpty()?Integer.parseInt(y[i]):0;if(xi!=yi)return Integer.compare(xi,yi);}return 0;}
 void checkForUpdate(boolean manual){
  if(!manual){long last=prefs().getLong("lastUpdateCheck",0);
   if(System.currentTimeMillis()-last<20*3600*1000L)return;}
  prefs().edit().putLong("lastUpdateCheck",System.currentTimeMillis()).apply();
  if(manual)toast("Checking GitHub for updates…");
  ex.execute(()->{try{
   String json=httpGet("https://api.github.com/repos/podtube-app/CastSwitch/releases/latest");
   JSONObject rel=new JSONObject(json);String tag=rel.optString("tag_name").replaceFirst("^v","");
   String notes=rel.optString("body");if(notes.length()>700)notes=notes.substring(0,700)+"…";
   String apk="",apkName="",page=rel.optString("html_url","https://github.com/podtube-app/CastSwitch/releases/latest");
   long apkSize=0;
   JSONArray assets=rel.optJSONArray("assets");
   if(assets!=null)for(int i=0;i<assets.length();i++){JSONObject a=assets.optJSONObject(i);
    String nm=a.optString("name");
    if(nm.toLowerCase(Locale.UK).endsWith(".apk")
       &&(apk.isEmpty()||nm.equals("CastSwitch-v"+tag+".apk"))){
     apk=a.optString("browser_download_url");apkName=nm;apkSize=a.optLong("size");}}
   final String ftag=tag,fnotes=notes,fapk=apk,fname=apkName,fpage=page;
   final long fsize=apkSize;
   runOnUiThread(()->{
    if(cmpVersion(ftag,appVersion())>0){
     new AlertDialog.Builder(this).setTitle("⬆ CastSwitch v"+ftag+" available")
      .setMessage("You're on v"+appVersion()+". Tap Download & install and CastSwitch will download the update itself"
       +(fsize>0?" ("+String.format(Locale.UK,"%.1f",fsize/1048576.0)+" MB)":"")
       +", then Android will ask you to confirm the install — Android security doesn't allow sideloaded apps to install silently. It installs over the top and keeps all your data; no need to go into GitHub.\n\n"+fnotes)
      .setPositiveButton("⬇ Download & install",(d,w)->{
        if(fapk.isEmpty())openUrl(fpage);else downloadUpdate(fapk,fname,ftag,fsize);})
      .setNeutralButton("Release notes",(d,w)->openUrl(fpage))
      .setNegativeButton("Later",null).show();
    }else if(manual)toast("✓ CastSwitch v"+appVersion()+" is up to date");});
  }catch(Exception e){if(manual)toast("Couldn't check for updates — check connection");}});}
 volatile boolean updateCancelled=false;
 void downloadUpdate(String url,String name,String tag,long expectedSize){
  // Sanitised, space-free filename (a spaced APK name broke installs).
  String safe=name==null?"":name.replaceAll("[^A-Za-z0-9._-]","");
  if(!safe.toLowerCase(Locale.UK).endsWith(".apk")||safe.length()<5)
   safe="CastSwitch-v"+tag+".apk";
  final String fname=safe;
  updateCancelled=false;
  ProgressDialog prog=new ProgressDialog(this);
  prog.setTitle("⬇ Downloading CastSwitch v"+tag);
  prog.setMessage(fname);
  prog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
  prog.setMax(100);prog.setCancelable(true);
  prog.setButton(DialogInterface.BUTTON_NEGATIVE,"Cancel",(d,w)->updateCancelled=true);
  prog.setOnCancelListener(d->updateCancelled=true);
  prog.show();
  ex.execute(()->{try{
   File dir=new File(getCacheDir(),"updates");dir.mkdirs();
   File out=new File(dir,fname);File tmp=new File(dir,fname+".part");
   HttpURLConnection c=(HttpURLConnection)new URL(url).openConnection();
   c.setRequestProperty("User-Agent","CastSwitch/"+appVersion()+" Android");
   c.setConnectTimeout(20000);c.setReadTimeout(30000);
   c.setInstanceFollowRedirects(true);
   long total=expectedSize>0?expectedSize:c.getContentLengthLong();
   InputStream in=c.getInputStream();
   FileOutputStream fos=new FileOutputStream(tmp);
   byte[] buf=new byte[65536];int n;long done=0;int lastPct=-1;
   while((n=in.read(buf))>0){
    if(updateCancelled){fos.close();in.close();tmp.delete();
     runOnUiThread(()->{try{prog.dismiss();}catch(Exception e){}toast("Update download cancelled");});
     return;}
    fos.write(buf,0,n);done+=n;
    if(total>0){int pct=(int)Math.min(100,done*100/total);
     if(pct!=lastPct){lastPct=pct;final int fp=pct;
      runOnUiThread(()->prog.setProgress(fp));}}}
   fos.close();in.close();
   // Verify before offering install: size, APK (zip) magic, package and
   // that it really is a newer CastSwitch — never hand Android a dud file.
   String problem=null;
   if(expectedSize>0&&tmp.length()!=expectedSize)problem="download size didn't match GitHub";
   if(problem==null){FileInputStream fis=new FileInputStream(tmp);
    int m1=fis.read(),m2=fis.read();fis.close();
    if(m1!='P'||m2!='K')problem="downloaded file isn't an APK";}
   if(problem==null){
    android.content.pm.PackageInfo pi=getPackageManager()
     .getPackageArchiveInfo(tmp.getPath(),0);
    if(pi==null)problem="Android couldn't read the downloaded APK";
    else if(!getPackageName().equals(pi.packageName))
     problem="downloaded APK is a different app ("+pi.packageName+")";
    else if(cmpVersion(pi.versionName==null?"":pi.versionName,appVersion())<=0)
     problem="downloaded APK (v"+pi.versionName+") isn't newer than v"+appVersion();}
   if(problem!=null){tmp.delete();
    final String fp2=problem;
    runOnUiThread(()->{try{prog.dismiss();}catch(Exception e){}
     new AlertDialog.Builder(this).setTitle("Update problem")
      .setMessage("The update didn't verify: "+fp2+". Nothing was installed. Try again, or use the release page.")
      .setPositiveButton("Release page",(d,w)->openUrl("https://github.com/podtube-app/CastSwitch/releases/latest"))
      .setNegativeButton("Close",null).show();});
    return;}
   if(out.exists())out.delete();
   if(!tmp.renameTo(out))throw new Exception("couldn't save update");
   runOnUiThread(()->{try{prog.dismiss();}catch(Exception e){}
    installUpdate(out,tag);});
  }catch(Exception e){
   runOnUiThread(()->{try{prog.dismiss();}catch(Exception e2){}
    toast("Update download failed — check connection and try again");});}});}
 void installUpdate(File apk,String tag){
  // Android 8+: each app needs the user's "install unknown apps"
  // permission before it can hand an APK to the package installer.
  if(Build.VERSION.SDK_INT>=26&&!getPackageManager().canRequestPackageInstalls()){
   prefs().edit().putString("pendingUpdateApk",apk.getPath())
    .putString("pendingUpdateTag",tag).apply();
   new AlertDialog.Builder(this).setTitle("Allow CastSwitch to install updates")
    .setMessage("Android needs your permission for CastSwitch to install its own updates. Tap Open settings, allow \"Install unknown apps\" for CastSwitch, then come back — the downloaded v"+tag+" update will be ready to install, keeping all your data.")
    .setPositiveButton("Open settings",(d,w)->{try{
      Intent i=new Intent(android.provider.Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES);
      i.setData(Uri.parse("package:"+getPackageName()));startActivity(i);}
     catch(Exception e){toast("Settings → Apps → CastSwitch → Install unknown apps");}})
    .setNegativeButton("Later",null).show();
   return;}
  launchInstaller(apk,tag);}
 void launchInstaller(File apk,String tag){
  try{
   Uri uri=androidx.core.content.FileProvider.getUriForFile(
    this,getPackageName()+".fileprovider",apk);
   Intent i=new Intent(Intent.ACTION_VIEW);
   i.setDataAndType(uri,"application/vnd.android.package-archive");
   i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION|Intent.FLAG_ACTIVITY_NEW_TASK);
   prefs().edit().remove("pendingUpdateApk").remove("pendingUpdateTag").apply();
   startActivity(i);
   toast("Confirm install to update to CastSwitch v"+tag+" — your data is kept");
  }catch(Exception e){
   toast("Couldn't open the installer — the APK is in the app cache; try the release page");
   openUrl("https://github.com/podtube-app/CastSwitch/releases/latest");}}
 void resumePendingUpdate(){
  try{String path=prefs().getString("pendingUpdateApk","");
   if(path.isEmpty())return;
   File apk=new File(path);
   if(!apk.exists()){prefs().edit().remove("pendingUpdateApk").apply();return;}
   if(Build.VERSION.SDK_INT>=26&&!getPackageManager().canRequestPackageInstalls())return;
   String tag=prefs().getString("pendingUpdateTag","");
   new AlertDialog.Builder(this).setTitle("⬆ Update ready")
    .setMessage("CastSwitch v"+tag+" is downloaded. Install it now? Android will ask you to confirm; your data is kept.")
    .setPositiveButton("Install",(d,w)->launchInstaller(apk,tag))
    .setNegativeButton("Later",(d,w)->prefs().edit()
      .remove("pendingUpdateApk").remove("pendingUpdateTag").apply())
    .show();
  }catch(Exception e){}}
 void episodeMenu(JSONObject s,JSONObject ep){hydrateEpisode(ep);boolean fav=favourites.optBoolean(epKey(ep));
  boolean queued=queueIndex(epKey(ep))>=0;
  String[] opts={"ℹ️ Episode details & description",fav?"★ Remove favourite":"☆ Add to favourites",
   queued?"✕ Remove from queue":"➕ Add to queue","⏭ Play next",
   played.optBoolean(epKey(ep))?"Mark as unplayed":"✓ Mark as played",
   "↺ Reset progress","⬆ Share episode + app link",ep.optString("video").isEmpty()?"▶ Find video":"▶ Wrong video? Change match",
   isDownloaded(ep)?"🗑 Remove download":"⬇ Download for offline"};
  new AlertDialog.Builder(this).setTitle(ep.optString("t")).setItems(opts,(d,w)->{try{
   if(w==0)episodeDetail(s,ep);
   else if(w==1){if(fav)favourites.remove(epKey(ep));else favourites.put(epKey(ep),true);save();refreshScreen();}
   else if(w==2){if(queued){removeFromQueue(queueIndex(epKey(ep)));toast("Removed from queue");}else addToQueue(s,ep,false);refreshScreen();}
   else if(w==3)addToQueue(s,ep,true);
   else if(w==4){if(played.optBoolean(epKey(ep)))played.remove(epKey(ep));else played.put(epKey(ep),true);save();refreshScreen();}
   else if(w==5){progress.remove(epKey(ep));save();toast("Progress reset");refreshScreen();}
   else if(w==6)sharePod(s,ep);
   else if(w==7)changeMatch(s,ep);
   else if(isDownloaded(ep))deleteDownload(ep);else downloadEpisode(s,ep);
  }catch(Exception e){}}).show();}
 void refreshAll(){prefs().edit().putLong("lastFeedRefresh",System.currentTimeMillis()).apply();ex.execute(()->{for(int i=0;i<subs.length();i++){try{JSONObject s=subs.getJSONObject(i);
   JSONObject f=fetchFeed(s.getString("feed"));if(s.has("added"))f.put("added",s.optLong("added"));subs.put(i,f);}catch(Exception e){}}
  applyCachedVideos();saveNow();
  artPrefetched=false;
  runOnUiThread(()->{refreshScreen();scanLatest();prefetchLibraryArt();ensureAutoDownloads(false);});});}
 void refreshScreen(){if(screen.equals("home"))showHome();
  else if(screen.equals("continue"))showContinue();else if(screen.equals("latest"))showLatest();
  else if(screen.equals("library"))showLibrary();
  else if(screen.equals("downloads"))showDownloads();else if(screen.equals("discover"))showDiscover();
  else if(screen.equals("add"))showAdd();else if(screen.equals("settings"))showSettings();
  else if(screen.equals("themes"))showThemes();else if(screen.equals("queue"))showQueue();
  else if(screen.equals("player")&&curEp!=null)showPlayer();
  else if(screen.equals("podcast")&&screenSub!=null)showPodcast(screenSub);}

 // ---------- Recommendations & Surprise Me ----------
 List<String> tasteTerms(){Map<String,Integer> freq=new HashMap<>();
  for(int i=0;i<subs.length();i++){JSONObject s=subs.optJSONObject(i);
   int weight=1+(isFavPod(s)?6:0)+Math.min(5,playsOfPod(s));
   JSONArray ea=s.optJSONArray("eps");int favEps=0;
   if(ea!=null)for(int j=0;j<Math.min(ea.length(),50);j++)if(favourites.optBoolean(epKey(ea.optJSONObject(j))))favEps++;
   weight+=Math.min(4,favEps*2);
   for(String w:tokens(s.optString("title")+" "+s.optString("author")))
    freq.put(w,freq.getOrDefault(w,0)+weight);}
  List<String> terms=new ArrayList<>(freq.keySet());
  Collections.sort(terms,(a,b)->freq.get(b)-freq.get(a));
  return terms.size()>6?terms.subList(0,6):terms;}
 boolean alreadySubscribed(String feed,String title){
  for(int i=0;i<subs.length();i++){JSONObject s=subs.optJSONObject(i);
   if(s.optString("feed").equals(feed))return true;
   if(norm(s.optString("title")).equals(norm(title)))return true;}
  return false;}
 // Personalised picks: search the directory with the words that recur across
 // your subscriptions, drop anything you already have, rank by overlap.
 List<JSONObject> recommendations()throws Exception{
  List<String> queries=new ArrayList<>();
  if(subs.length()==0){queries.addAll(Arrays.asList("football podcast","comedy podcast","true crime podcast"));}
  else{List<String> t=tasteTerms();
   for(int i=0;i<Math.min(3,t.size());i++)queries.add(t.get(i)+" podcast");
   for(int i=0;i<subs.length()&&queries.size()<5;i++){
    String a=subs.optJSONObject(i).optString("author");
    if(!a.isEmpty())queries.add(a);}}
  Map<String,JSONObject> found=new LinkedHashMap<>();
  Set<String> taste=new HashSet<>(tasteTerms());
  for(String q:queries){try{
   String json=httpGet("https://itunes.apple.com/search?media=podcast&limit=15&term="+URLEncoder.encode(q,"UTF-8"));
   JSONArray r=new JSONObject(json).optJSONArray("results");if(r==null)continue;
   for(int i=0;i<r.length();i++){JSONObject it=r.optJSONObject(i);
    String feed=it.optString("feedUrl"),name=it.optString("collectionName");
    if(feed.isEmpty()||alreadySubscribed(feed,name)||found.containsKey(feed))continue;
    Set<String> words=tokens(name+" "+it.optString("artistName")+" "+it.optString("primaryGenreName"));
    int overlap=0;for(String w:words)if(taste.contains(w))overlap++;
    it.put("_score",overlap*10+(it.optInt("trackCount")>50?2:0));
    it.put("_why",subs.length()==0?"Popular right now":
     overlap>0?"Matches your taste in "+String.join(", ",tasteTerms().subList(0,Math.min(3,tasteTerms().size()))):
     "Listeners like you also try this");
    found.put(feed,it);}}catch(Exception e){}}
  List<JSONObject> out=new ArrayList<>(found.values());
  Collections.sort(out,(a,b)->Integer.compare(b.optInt("_score"),a.optInt("_score")));
  return out.size()>12?out.subList(0,12):out;}
 void recommendationCard(LinearLayout parent,JSONObject it){
  LinearLayout c=new LinearLayout(this);c.setOrientation(LinearLayout.VERTICAL);
  c.setBackground(round(CARD,CARD_RADIUS));int pad=narrowCard()?10:14;c.setPadding(dp(pad),dp(12),dp(pad),dp(12));
  addCardTo(parent,c);
  LinearLayout row=new LinearLayout(this);
  ImageView iv=new ImageView(this);iv.setScaleType(ImageView.ScaleType.CENTER_CROP);roundedArt(iv,12);
  artInto(iv,it.optString("artworkUrl100"));row.addView(iv,lp(dp(64),dp(64),0));
  LinearLayout tx=new LinearLayout(this);tx.setOrientation(LinearLayout.VERTICAL);tx.setPadding(dp(12),0,0,0);
  tx.addView(titleTv(it.optString("collectionName"),16,TXT,true,1));
  tx.addView(titleTv(it.optString("artistName")+"  •  "+it.optString("primaryGenreName"),12,MUT,false,1));
  if(!it.optString("_why").isEmpty())
   tx.addView(titleTv("✨ "+it.optString("_why"),11,ACCENT,true,1));
  String dmeta=(it.optInt("trackCount")>0?it.optInt("trackCount")+" episodes":"")
   +(!it.optString("releaseDate").isEmpty()
     ?(it.optInt("trackCount")>0?"  •  ":"")+"Latest "+relativeDate(it.optString("releaseDate")):"");
  if(!dmeta.isEmpty())tx.addView(titleTv(dmeta,11,MUT,false,1));
  row.addView(tx,new LinearLayout.LayoutParams(0,-2,1));c.addView(row);
  LinearLayout acts=new LinearLayout(this);
  Button det=btn("ℹ️ Details",CARD2);det.setOnClickListener(v->discoverDetail(it));
  acts.addView(det,new LinearLayout.LayoutParams(0,-2,1));
  Button sub=btn("➕ Subscribe",ACCENT);String feed=it.optString("feedUrl");
  sub.setOnClickListener(v->subscribe(feed));
  LinearLayout.LayoutParams subLp=new LinearLayout.LayoutParams(0,-2,1);subLp.leftMargin=dp(6);
  acts.addView(sub,subLp);c.addView(acts,lp(-1,-2,dp(6)));
  c.setOnClickListener(v->discoverDetail(it));}
 void surpriseMe(){
  // Latest episode of each podcast that hasn't been played yet.
  List<JSONObject[]> picks=new ArrayList<>(),fallback=new ArrayList<>();
  for(int i=0;i<subs.length();i++){JSONObject sub=subs.optJSONObject(i);
   JSONArray e=sub.optJSONArray("eps");if(e==null||e.length()==0)continue;
   JSONObject latest=e.optJSONObject(0);
   if(latest!=null&&!played.optBoolean(epKey(latest)))picks.add(new JSONObject[]{sub,latest});
   for(int j=0;j<e.length();j++){JSONObject ep=e.optJSONObject(j);
    if(ep!=null&&!played.optBoolean(epKey(ep)))fallback.add(new JSONObject[]{sub,ep});}}
  List<JSONObject[]> pool=!picks.isEmpty()?picks:fallback;
  if(pool.isEmpty()){toast("Nothing unplayed — try Discover ✨");showDiscover();return;}
  JSONObject[] pick=pool.get(new Random().nextInt(pool.size()));
  JSONObject s=pick[0],ep=pick[1];
  boolean vid=!ep.optString("video").isEmpty();
  new AlertDialog.Builder(this).setTitle("🎲 Surprise me — latest unplayed")
   .setMessage(s.optString("title")+"\n\n"+ep.optString("t")+
    (vid?"\n\n▶ Video version available too!":""))
   .setPositiveButton("▶ Play audio",(d,w)->playEpisode(s,ep))
   .setNeutralButton(vid?"▶ Watch video":"🎲 Another",(d,w)->{if(vid)watchVideo(s,ep);else surpriseMe();})
   .setNegativeButton("Not now",null).show();}
 void surpriseDiscover(){
  toast("🎲 Finding a popular pick for you…");
  ex.execute(()->{try{List<JSONObject> r=recommendations();
    if(r.isEmpty()){toast("No recommendation right now — search above");return;}
    // Weighted towards the best matches, but still a surprise.
    int idx=(int)(Math.pow(new Random().nextDouble(),1.6)*r.size());
    JSONObject it=r.get(Math.min(idx,r.size()-1));
    runOnUiThread(()->new AlertDialog.Builder(this)
     .setTitle("🎲 Surprise me — try this")
     .setMessage(it.optString("collectionName")+"\n"+it.optString("artistName")
      +"  •  "+it.optString("primaryGenreName")+"\n\n✨ "+it.optString("_why"))
     .setPositiveButton("➕ Subscribe",(d,w)->subscribe(it.optString("feedUrl")))
     .setNeutralButton("🎲 Another",(d,w)->surpriseDiscover())
     .setNegativeButton("Not now",null).show());
   }catch(Exception e){toast("Couldn't load a recommendation — check connection");}});}
 // ---------- Screens ----------
 // Episodes you have started but not finished, newest first.
 List<JSONObject[]> continueEpisodes(){List<JSONObject[]> out=new ArrayList<>();
  for(JSONObject[] pr:allEpisodes())
   if(progress.optInt(epKey(pr[1]),0)>30&&!played.optBoolean(epKey(pr[1])))out.add(pr);
  Collections.sort(out,(a,b)->Long.compare(parseDate(b[1].optString("date")),
   parseDate(a[1].optString("date"))));return out;}
 // Every subscribed episode in release order — the Latest feed.
 List<JSONObject[]> latestEpisodes(){List<JSONObject[]> out=allEpisodes();
  Collections.sort(out,(a,b)->Long.compare(parseDate(b[1].optString("date")),
   parseDate(a[1].optString("date"))));return out;}
 void sectionHeading(String title,String sub,String action,Runnable go){
  LinearLayout row=new LinearLayout(this);row.setGravity(Gravity.CENTER_VERTICAL);
  row.setPadding(0,dp(14),0,dp(2));
  LinearLayout tx=new LinearLayout(this);tx.setOrientation(LinearLayout.VERTICAL);
  tx.addView(titleTv(title,18,TXT,true,1));
  if(sub!=null)tx.addView(titleTv(sub,12,MUT,false,1));
  row.addView(tx,new LinearLayout.LayoutParams(0,-2,1));
  if(action!=null){Button b=btn(action,CARD2);b.setTextSize(12);
   b.setOnClickListener(v->go.run());row.addView(b,lp(-2,-2,dp(4)));}
  content.addView(row);}
 void emptyCard(String msg){LinearLayout e=card(true);
  e.addView(tv(msg,14,MUT,false));}
 void showContinue(){screen="continue";screenSub=null;clear();scanLatest();
  heading("⏯ Continue listening","Pick up exactly where you left off.");
  searchRow(this::showContinue);
  List<JSONObject[]> cont=continueEpisodes();int n=0;
  for(JSONObject[] pr:cont){
   if(!matches(pr[1].optString("t"),pr[0].optString("title")))continue;
   if(n++>=50)break;episodeRow(pr[0],pr[1]);}
  if(n==0){emptyCard(searchQuery.isEmpty()
    ?"Nothing in progress yet. Start an episode from Latest and it will wait for you here."
    :"No in-progress episodes match your search.");
   Button b=btn("🆕 Browse the Latest feed",ACCENT);
   b.setOnClickListener(v->showLatest());content.addView(b,lp(-1,-2,dp(4)));}}
 void showLatest(){screen="latest";screenSub=null;clear();scanLatest();
  heading("🆕 Latest feed","Newest episodes from everything you subscribe to.");
  searchRow(this::showLatest);
  List<JSONObject[]> eps=latestEpisodes();int n=0;
  for(JSONObject[] pr:eps){
   if(!matches(pr[1].optString("t"),pr[0].optString("title")))continue;
   if(n++>=50)break;episodeRow(pr[0],pr[1]);}
  if(n==0)emptyCard(subs.length()==0
   ?"No subscriptions yet — add podcasts and their newest episodes will land here."
   :"No episodes match your search.");}
 // Home is a blended landing page: a taste of Continue listening, the
 // Latest feed and Discover, each with its own full tab/screen behind it.
 // Which screen the app opens on is the user's choice in Settings.
 void showHome(){screen="home";screenSub=null;clear();scanLatest();
  heading("Your podcasts","Listen here. Watch there. Pick up exactly where you left off.");
  if(subs.length()==0){LinearLayout e=card(true);
   e.addView(tv("Bring your podcasts over",17,TXT,true));
   e.addView(tv("Import an OPML file from Pocket Casts / Apple Podcasts, paste any RSS feed, or search in Discover.",13,MUT,false));
   Button b=btn("➕ Add / Import podcasts",ACCENT);
   b.setOnClickListener(v->showAdd());e.addView(b,lp(-1,-2,dp(6)));
   homeDiscoverPreview();supportCard();return;}
  LinearLayout tools=new LinearLayout(this);
  Button favB=btn(favouritesOnly?"★ Favourites ✓":"☆ Favourites",favouritesOnly?ACCENT:CARD2);
  favB.setTextSize(12);
  favB.setOnClickListener(v->{favouritesOnly=!favouritesOnly;showHome();});
  tools.addView(favB,new LinearLayout.LayoutParams(0,-2,1));
  Button sleepB=btn(tiny()?"⏰ Sleep":"⏰ Sleep timer",CARD2);sleepB.setTextSize(12);
  sleepB.setOnClickListener(v->sleepTimerDialog());
  LinearLayout.LayoutParams tp=new LinearLayout.LayoutParams(0,-2,1);
  tp.setMargins(dp(4),0,dp(4),0);tools.addView(sleepB,tp);
  Button statsB=btn("📊 Stats",CARD2);statsB.setTextSize(12);
  statsB.setOnClickListener(v->statsDialog());
  tools.addView(statsB,new LinearLayout.LayoutParams(0,-2,1));
  content.addView(tools);
  Button queueB=btn("⏭ Up next queue"+(queue.length()>0?" ("+queue.length()+")":""),queue.length()>0?ACCENT:CARD2);
  queueB.setOnClickListener(v->showQueue());content.addView(queueB,lp(-1,-2,dp(4)));
  Button surprise=btn("🎲 Surprise me — latest unplayed episode",ACCENT);
  surprise.setOnClickListener(v->surpriseMe());
  content.addView(surprise,lp(-1,-2,dp(4)));
  searchRow(this::showHome);
  if(favouritesOnly||!searchQuery.isEmpty()){
   sectionHeading(favouritesOnly?"★ Favourite episodes":"🔍 Search results",
    favouritesOnly?"Your starred episodes":"Across all your subscriptions",null,null);
   sortRow(this::showHome,false);
   List<JSONObject[]> eps=allEpisodes();sortEps(eps);int n=0;
   for(JSONObject[] pair:eps){
    if(favouritesOnly&&!favourites.optBoolean(epKey(pair[1])))continue;
    if(!matches(pair[1].optString("t"),pair[0].optString("title")))continue;
    if(n++>=30)break;episodeRow(pair[0],pair[1]);}
   if(n==0)emptyCard(favouritesOnly
    ?"No favourites yet — tap ⋯ on an episode to add one."
    :"No episodes match your search.");
   supportCard();return;}
  // Continue listening preview
  List<JSONObject[]> cont=continueEpisodes();
  sectionHeading("⏯ Continue listening",
   cont.isEmpty()?"Nothing in progress yet":cont.size()+" episode"+(cont.size()==1?"":"s")+" waiting for you",
   "See all ›",this::showContinue);
  Set<String> shown=new HashSet<>();
  if(cont.isEmpty())emptyCard("Start an episode and it will wait for you here, ready to resume.");
  int cn=0,contMax=cols()>1?4:3;
  for(JSONObject[] pr:cont){if(cn++>=contMax)break;
   shown.add(epKey(pr[1]));episodeRow(pr[0],pr[1]);}
  // Latest feed preview (skipping anything already shown above)
  sectionHeading("🆕 Latest feed","Fresh from your subscriptions","See all ›",this::showLatest);
  int ln=0,latestMax=cols()>1?6:5;
  for(JSONObject[] pr:latestEpisodes()){
   if(shown.contains(epKey(pr[1])))continue;
   if(ln++>=latestMax)break;episodeRow(pr[0],pr[1]);}
  if(ln==0)emptyCard("No episodes yet — pull in feeds from Library.");
  homeDiscoverPreview();
  supportCard();
 }
 void homeDiscoverPreview(){
  sectionHeading("✨ Discover","Recommended from your subscriptions","Open ›",this::showDiscover);
  LinearLayout recs=new RespLayout();content.addView(recs);
  recs.addView(tv("Finding picks for you…",13,MUT,false));
  ex.execute(()->{try{List<JSONObject> r=recommendations();
    runOnUiThread(()->{if(!screen.equals("home")||recs.getParent()==null)return;
     recs.removeAllViews();
     if(r.isEmpty()){recs.addView(tv("No recommendations right now — open Discover to search.",13,MUT,false));return;}
     int n=0;for(JSONObject it:r){if(n++>=3)break;recommendationCard(recs,it);}});}
   catch(Exception e){runOnUiThread(()->{if(recs.getParent()==null)return;
    recs.removeAllViews();
    recs.addView(tv("Recommendations unavailable offline.",13,MUT,false));});}});}
 // Obvious but out of the way: a clear support card at the foot of Home/Add,
 // instead of a header button + top-of-feed bar on every screen.
 void supportCard(){LinearLayout c=card(true);
  boolean supporter=prefs().getBoolean("supporter",false);c.addView(tv(supporter?"☕ CastSwitch Supporter — thank you":"☕ Support CastSwitch",17,TXT,true));
  c.addView(tv("Free via GitHub and independent. Donations are very much appreciated — supporters unlock Supporter Gold/Coffee themes and a supporter badge here, can request their own named theme (colours/style, within reason) for a future update, and get early-build/roadmap posts on Buy Me a Coffee. Core matching and handoff stay free for everyone.",13,MUT,false));
  Button d=btn("☕ Donate — buymeacoffee.com/podtube",ACCENT);
  d.setOnClickListener(v->openUrl("https://buymeacoffee.com/podtube"));
  c.addView(d,lp(-1,-2,dp(6)));
  c.addView(tv("Found a problem or have an idea? Feedback forms are public on GitHub — please do not include personal details.",13,MUT,false));
  Button f1=btn("🐛 Report a problem",CARD2);f1.setOnClickListener(v->openUrl("https://github.com/podtube-app/CastSwitch/issues/new?template=bug_report.yml"));c.addView(f1,lp(-1,-2,dp(6)));
  Button f2=btn("▶ Matching problem",CARD2);f2.setOnClickListener(v->openUrl("https://github.com/podtube-app/CastSwitch/issues/new?template=matching_problem.yml"));c.addView(f2,lp(-1,-2,dp(6)));
  Button f3=btn("💡 Suggest an idea",CARD2);f3.setOnClickListener(v->openUrl("https://github.com/podtube-app/CastSwitch/issues/new?template=suggestion.yml"));c.addView(f3,lp(-1,-2,dp(6)));
  Button req=btn("🎨 Request your supporter theme",CARD2);req.setOnClickListener(v->openUrl("https://github.com/podtube-app/CastSwitch/issues/new?template=supporter_theme.yml"));c.addView(req,lp(-1,-2,dp(6)));
  Button sup=btn(supporter?"☕ Supporter themes unlocked":"☕ I donated — unlock supporter themes",supporter?ACCENT:CARD2);
  sup.setOnClickListener(v->{boolean now=!prefs().getBoolean("supporter",false);prefs().edit().putBoolean("supporter",now).apply();toast(now?"Thank you — supporter themes unlocked in Themes":"Supporter badge off");buildUI();syncPlayer();});
  c.addView(sup,lp(-1,-2,dp(6)));}
 List<JSONObject[]> allEpisodes(){List<JSONObject[]> out=new ArrayList<>();
  for(int i=0;i<subs.length();i++){JSONObject s=subs.optJSONObject(i);JSONArray e=s.optJSONArray("eps");if(e==null)continue;for(int j=0;j<e.length();j++)out.add(new JSONObject[]{s,e.optJSONObject(j)});}
  return out;}
 void showLibrary(){screen="library";screenSub=null;clear();heading("Library",subs.length()+" subscribed");
  Button ref=btn("↻ Refresh all feeds",CARD2);ref.setOnClickListener(v->{toast("Refreshing…");ex.execute(()->{for(int i=0;i<subs.length();i++){try{JSONObject s=subs.getJSONObject(i);JSONObject f=fetchFeed(s.getString("feed"));if(s.has("added"))f.put("added",s.optLong("added"));subs.put(i,f);}catch(Exception e){}}save();runOnUiThread(this::showLibrary);});});
  content.addView(ref,lp(-1,-2,dp(4)));
  sortRow(this::showLibrary);
  List<JSONObject> pods=new ArrayList<>();for(int i=0;i<subs.length();i++)pods.add(subs.optJSONObject(i));sortPods(pods);
  for(JSONObject pod:pods){final JSONObject s=pod;if(!matches(s.optString("title"),s.optString("author")))continue;LinearLayout c=card();LinearLayout row=new LinearLayout(this);
   ImageView iv=new ImageView(this);iv.setScaleType(ImageView.ScaleType.CENTER_CROP);roundedArt(iv,12);artInto(iv,s.optString("art"));int lArt=narrowCard()?48:64;row.addView(iv,lp(dp(lArt),dp(lArt),0));
   LinearLayout tx=new LinearLayout(this);tx.setOrientation(LinearLayout.VERTICAL);tx.setPadding(dp(12),0,0,0);tx.addView(titleTv((isFavPod(s)?"★ ":"")+s.optString("title"),16,TXT,true,1));
   int vc=0;JSONArray e=s.optJSONArray("eps");if(e!=null)for(int j=0;j<e.length();j++)if(!e.optJSONObject(j).optString("video").isEmpty())vc++;
   tx.addView(titleTv((playsOfPod(s)>0?"🔥 "+playsOfPod(s)+" plays  •  ":"")+(e==null?0:e.length())+" episodes"+(vc>0?"  •  ▶ "+vc+" with video":""),12,vc>0?ACCENT:MUT,vc>0,1));row.addView(tx,new LinearLayout.LayoutParams(0,-2,1));c.addView(row);
   c.setOnClickListener(v->showPodcast(s));}
 }
 void showPodcast(JSONObject s){screen="podcast";if(screenSub!=s)podcastLimit=50;screenSub=s;clear();scanPodcast(s,6);
  heading(s.optString("title"),s.optString("author").isEmpty()?null:s.optString("author"));
  String podDesc=cleanDesc(s.optString("desc"));
  if(!podDesc.isEmpty()){LinearLayout dc=card(true);
   TextView dt=tv(podDesc,13,MUT,false);dt.setMaxLines(4);
   dt.setEllipsize(TextUtils.TruncateAt.END);dc.addView(dt);
   if(podDesc.length()>280){Button moreD=btn("Read more",CARD2);moreD.setTextSize(12);
    moreD.setOnClickListener(v->{boolean expanded=dt.getMaxLines()==Integer.MAX_VALUE;
     dt.setMaxLines(expanded?4:Integer.MAX_VALUE);
     moreD.setText(expanded?"Read more":"Show less");});
    dc.addView(moreD,lp(-2,-2,dp(4)));}}
  boolean favPod=isFavPod(s);
  Button favP=btn(favPod?"★ Favourite podcast ✓":"☆ Favourite this podcast",favPod?ACCENT:CARD2);
  favP.setOnClickListener(v->{try{if(favPod)favPods.remove(podKey(s));else favPods.put(podKey(s),true);}catch(Exception e){}
   save();toast(favPod?"Removed from favourite podcasts":"★ Favourite podcast — suggestions will lean this way");showPodcast(s);});
  content.addView(favP,lp(-1,-2,dp(4)));
  Button shareP=btn("⬆ Share podcast + app link",CARD2);
  shareP.setOnClickListener(v->sharePod(s,null));content.addView(shareP,lp(-1,-2,dp(4)));
  Button linkCh=btn("▶ Link YouTube Channel / Playlist",CARD2);
  linkCh.setOnClickListener(v->{JSONArray ea=s.optJSONArray("eps");
   linkChannelDialog(s,ea!=null&&ea.length()>0?ea.optJSONObject(0):new JSONObject(),0);});
  content.addView(linkCh,lp(-1,-2,dp(4)));
  Button aoBtn=btn(audioOnly(s)?"🎧 Audio-only ✓ — tap to unmark":"Mark as Audio-Only",CARD2);
  aoBtn.setOnClickListener(v->{try{JSONObject l=channelCache.optJSONObject(md5(s.optString("feed")));
   if(l==null)l=new JSONObject();l.put("youtubeStatus",audioOnly(s)?"unknown":"audio_only");
   l.put("youtubeCheckedAt",System.currentTimeMillis());channelCache.put(md5(s.optString("feed")),l);save();}catch(Exception e){}
   showPodcast(s);});
  content.addView(aoBtn,lp(-1,-2,dp(4)));
  JSONArray e=s.optJSONArray("eps");if(e==null)return;
  // Cap rows: building a view per episode (feeds run to 1000s) froze the UI.
  int lim=Math.min(podcastLimit,e.length());
  for(int j=0;j<lim;j++)episodeRow(s,e.optJSONObject(j));
  if(e.length()>lim){Button more=btn("Show more episodes ("+(e.length()-lim)+" more)",CARD2);
   more.setOnClickListener(v->{podcastLimit+=50;showPodcast(s);});
   content.addView(more,lp(-1,-2,dp(6)));}}
 void hydrateEpisode(JSONObject ep){if(ep==null||!ep.optString("video").isEmpty())return;
  String pv=prefs().getString("match_"+altEpKey(ep),"");
  if(!pv.isEmpty()){try{ep.put("video","https://www.youtube.com/watch?v="+pv);}catch(Exception e){}return;}
  JSONObject hit=videoCache.optJSONObject(epKey(ep));
  if(hit==null||hit.optString("vid").isEmpty())hit=videoCache.optJSONObject(altEpKey(ep));
  if(hit!=null&&!hit.optString("vid").isEmpty())applyVideo(ep,hit);}
 boolean audioOnly(JSONObject s){String f=(s.optString("feed")+" "+s.optString("link")).toLowerCase(Locale.UK);
  if(f.contains("bbci.co.uk")||f.contains("bbc.co.uk/sounds"))return true;
  JSONObject l=channelCache.optJSONObject(md5(s.optString("feed")));
  return l!=null&&"audio_only".equals(l.optString("youtubeStatus"));}
 void episodeRow(JSONObject s,JSONObject ep){hydrateEpisode(ep);
  LinearLayout c=card();LinearLayout row=new LinearLayout(this);
  ImageView iv=new ImageView(this);iv.setScaleType(ImageView.ScaleType.CENTER_CROP);roundedArt(iv,12);artInto(iv,artOf(ep,s));int eArt=narrowCard()?44:56;row.addView(iv,lp(dp(eArt),dp(eArt),0));
  LinearLayout tx=new LinearLayout(this);tx.setOrientation(LinearLayout.VERTICAL);tx.setPadding(dp(12),0,0,0);
  tx.addView(titleTv(s.optString("title"),11,ACCENT,true,1));
  TextView t=tv(ep.optString("t"),narrowCard()?14:15,TXT,true);t.setMaxLines(2);t.setEllipsize(TextUtils.TruncateAt.END);tx.addView(t);
  int pos=progress.optInt(epKey(ep),0);boolean dl=isDownloaded(ep);
  String meta=relativeDate(ep.optString("date"))+(ep.optInt("dur")>0?"  •  "+fmt(ep.optInt("dur")):"")+(played.optBoolean(epKey(ep))?"  •  ✓ Played":pos>0?"  •  ⏸ "+fmt(pos):"")+(dl?"  •  ⬇ Downloaded "+fmtBytes(dlFile(ep).length()):"")+(playsOfEp(ep)>0?"  •  🔥 "+playsOfEp(ep):"")+(favourites.optBoolean(epKey(ep))?"  •  ★":"");
  tx.addView(titleTv(meta,11,MUT,false,1));
  String snippet=cleanDesc(ep.optString("desc"));
  if(!snippet.isEmpty()){TextView sn=tv(snippet,12,MUT,false);sn.setMaxLines(2);
   sn.setEllipsize(TextUtils.TruncateAt.END);tx.addView(sn);}
  if(!ep.optString("video").isEmpty())tx.addView(titleTv("▶ VIDEO AVAILABLE"+(ep.optString("videoChannel").isEmpty()?"":" — "+ep.optString("videoChannel"))+" — continue on YouTube",11,ACCENT,true,1));
  row.addView(tx,new LinearLayout.LayoutParams(0,-2,1));c.addView(row);
  // Always the same two equal-width rows, on every screen size. The old
  // single row on wider phones squeezed the labels ("Find vid…") and
  // clipped the ⋯ button to a blank circle.
  Button play=btn("▶ Play",ACCENT);play.setOnClickListener(v->playEpisode(s,ep));
  Button dlb=btn(dl?"🗑":"↓",CARD2);dlb.setOnClickListener(v->{if(dl)deleteDownload(ep);else downloadEpisode(s,ep);});
  boolean ao=audioOnly(s)&&ep.optString("video").isEmpty();
  Button vid=btn(ao?"🎧 Audio only":ep.optString("video").isEmpty()?"Find video":"📺 Watch video",ep.optString("video").isEmpty()?CARD2:ACCENT);
  vid.setOnClickListener(v->{if(ao)new AlertDialog.Builder(this).setTitle(s.optString("title"))
    .setMessage("Appears to be audio-only. Search anyway or link a YouTube channel?")
    .setPositiveButton("Search Anyway",(d,w)->watchVideo(s,ep))
    .setNeutralButton("Link Channel",(d,w)->linkChannelDialog(s,ep,0))
    .setNegativeButton("Close",null).show();else watchVideo(s,ep);});
  Button more=btn("⋮",CARD2);more.setOnClickListener(v->episodeMenu(s,ep));
  for(Button b:new Button[]{play,dlb,vid,more}){
   b.setTextSize(13);b.setPadding(dp(6),dp(8),dp(6),dp(8));b.setEllipsize(null);}
  LinearLayout r1=new LinearLayout(this);r1.setPadding(0,dp(8),0,0);
  r1.addView(play,new LinearLayout.LayoutParams(0,-2,1));
  LinearLayout.LayoutParams vp=new LinearLayout.LayoutParams(0,-2,1);vp.leftMargin=dp(6);r1.addView(vid,vp);c.addView(r1);
  LinearLayout.LayoutParams dp2=new LinearLayout.LayoutParams(dp(52),-2);dp2.leftMargin=dp(6);r1.addView(dlb,dp2);
  LinearLayout.LayoutParams mp=new LinearLayout.LayoutParams(dp(52),-2);mp.leftMargin=dp(6);r1.addView(more,mp);
  c.setOnClickListener(v->episodeDetail(s,ep));
 }
 void showDownloads(){screen="downloads";screenSub=null;clear();
  heading("Downloads","Saved on this device for offline listening. "+AutoDownloads.fileCount(this)
   +" episodes • "+fmtBytes(AutoDownloads.totalSize(this))+" used.");
  sortRow(this::showDownloads);List<JSONObject[]> eps=allEpisodes();sortEps(eps);int n=0;for(JSONObject[] p:eps)if(isDownloaded(p[1])&&matches(p[1].optString("t"),p[0].optString("title"))){episodeRow(p[0],p[1]);n++;}
  if(n==0){LinearLayout c=card();c.addView(tv("No downloads yet. Tap ⬇ Download on any episode.",14,MUT,false));}}
 void showDiscover(){screen="discover";screenSub=null;clear();heading("Discover","Search podcasts and subscribe in one tap.");
  EditText q=new EditText(this);q.setHint("Search podcasts… e.g. Football Ramble");q.setTextColor(TXT);q.setHintTextColor(MUT);q.setBackground(round(CARD,14));q.setPadding(dp(14),dp(12),dp(14),dp(12));content.addView(q,lp(-1,-2,dp(4)));
  Button go=btn("Search",ACCENT);content.addView(go,lp(-1,-2,dp(4)));
  Button surprise=btn("🎲 Surprise me — recommend a popular podcast",ACCENT);surprise.setOnClickListener(v->surpriseDiscover());
  content.addView(surprise,lp(-1,-2,dp(4)));
  LinearLayout results=new RespLayout();content.addView(results);
  content.addView(titleTv("✨ Recommended for you",18,TXT,true,1));
  content.addView(titleTv(subs.length()==0?"Popular picks to get you started":"Based on the "+subs.length()+" podcasts you subscribe to",12,MUT,false,1));
  LinearLayout recs=new RespLayout();content.addView(recs);
  recs.addView(tv("Finding picks for you…",13,MUT,false));
  ex.execute(()->{try{List<JSONObject> r=recommendations();
    runOnUiThread(()->{if(!screen.equals("discover"))return;recs.removeAllViews();
     if(r.isEmpty()){recs.addView(tv("No recommendations right now — search above.",13,MUT,false));return;}
     for(JSONObject it:r)recommendationCard(recs,it);});}
   catch(Exception e){runOnUiThread(()->{recs.removeAllViews();
    recs.addView(tv("Recommendations unavailable offline.",13,MUT,false));});}});
  go.setOnClickListener(v->{String term=q.getText().toString().trim();if(term.isEmpty())return;results.removeAllViews();results.addView(tv("Searching…",13,MUT,false));
   ex.execute(()->{try{String json=httpGet("https://itunes.apple.com/search?media=podcast&limit=25&term="+URLEncoder.encode(term,"UTF-8"));
    JSONArray r=new JSONObject(json).optJSONArray("results");runOnUiThread(()->{results.removeAllViews();
     if(r==null||r.length()==0){results.addView(tv("No results.",13,MUT,false));return;}
     for(int i=0;i<r.length();i++){JSONObject it=r.optJSONObject(i);
      try{if(it.optString("_why").isEmpty())it.put("_why","Search result");}catch(Exception e){}
      recommendationCard(results,it);}});}
    catch(Exception e){toast("Search failed: "+e.getMessage());}});});
 }
 void showAdd(){screen="add";screenSub=null;clear();heading("Add / Import","Search, bring your own podcasts over, or import OPML.");
  LinearLayout cs=card();cs.addView(tv("🔍 Search podcasts",16,TXT,true));
  cs.addView(tv("Find a podcast by name and subscribe in one tap — same search as Discover.",13,MUT,false));
  EditText q=new EditText(this);q.setHint("Search podcasts… e.g. Football Ramble");q.setTextColor(TXT);q.setHintTextColor(MUT);q.setBackground(round(CARD2,12));q.setPadding(dp(12),dp(10),dp(12),dp(10));cs.addView(q,lp(-1,-2,dp(4)));
  Button go=btn("Search",ACCENT);cs.addView(go,lp(-1,-2,dp(4)));
  LinearLayout results=new RespLayout();content.addView(results);
  go.setOnClickListener(v->{String term=q.getText().toString().trim();if(term.isEmpty())return;results.removeAllViews();results.addView(tv("Searching…",13,MUT,false));
   ex.execute(()->{try{String json=httpGet("https://itunes.apple.com/search?media=podcast&limit=25&term="+URLEncoder.encode(term,"UTF-8"));
    JSONArray r=new JSONObject(json).optJSONArray("results");runOnUiThread(()->{results.removeAllViews();
     if(r==null||r.length()==0){results.addView(tv("No results.",13,MUT,false));return;}
     for(int i=0;i<r.length();i++){JSONObject it=r.optJSONObject(i);
      try{if(it.optString("_why").isEmpty())it.put("_why","Search result");}catch(Exception e){}
      recommendationCard(results,it);}});}
    catch(Exception e){toast("Search failed: "+e.getMessage());}});});

  LinearLayout c=card();c.addView(tv("Import OPML",16,TXT,true));c.addView(tv("Export OPML from Pocket Casts (Settings → Import/Export), Apple Podcasts or AntennaPod, then pick the file here. All your subscriptions come over.",13,MUT,false));
  Button imp=btn("📂 Import OPML file",ACCENT);imp.setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.setType("*/*");startActivityForResult(i,42);});c.addView(imp,lp(-1,-2,dp(6)));
  LinearLayout c2=card();c2.addView(tv("Add by RSS feed",16,TXT,true));
  EditText url=new EditText(this);url.setHint("https://…/feed.xml");url.setTextColor(TXT);url.setHintTextColor(MUT);url.setBackground(round(CARD2,12));url.setPadding(dp(12),dp(10),dp(12),dp(10));c2.addView(url,lp(-1,-2,dp(4)));
  Button add=btn("Subscribe to feed",ACCENT);add.setOnClickListener(v->subscribe(url.getText().toString().trim()));c2.addView(add,lp(-1,-2,dp(4)));
  LinearLayout c3=card();c3.addView(tv("Coming from YouTube?",16,TXT,true));c3.addView(tv("Share any YouTube / YouTube Music video to CastSwitch (or open its link with CastSwitch) and we'll note the timestamp so you can resume the audio version at the same point.",13,MUT,false));
  LinearLayout c5=card();c5.addView(tv("Export OPML",16,TXT,true));c5.addView(tv("Save all your subscriptions as an OPML file — backup, or take them to another app.",13,MUT,false));
  Button exp=btn("📤 Export OPML file",CARD2);exp.setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT);i.setType("text/x-opml");i.putExtra(Intent.EXTRA_TITLE,"podtube.opml");startActivityForResult(i,43);});c5.addView(exp,lp(-1,-2,dp(6)));
  LinearLayout c6=card();c6.addView(tv("🔔 New episode notifications",16,TXT,true));
  boolean notifyOn=prefs().getBoolean("notifyNew",true);
  c6.addView(tv(notifyOn?"On — CastSwitch checks your feeds about every 6 hours and notifies you when a new episode lands.":"Off — turn on to be notified when new episodes land.",13,MUT,false));
  Button nb=btn(notifyOn?"Turn notifications off":"Turn notifications on",notifyOn?CARD2:ACCENT);
  nb.setOnClickListener(v->{prefs().edit().putBoolean("notifyNew",!notifyOn).apply();
   if(!notifyOn&&Build.VERSION.SDK_INT>=33)requestPermissions(new String[]{android.Manifest.permission.POST_NOTIFICATIONS},7);
   NewEpisodeReceiver.schedule(this);toast(!notifyOn?"🔔 Notifications on":"Notifications off");showAdd();});
  c6.addView(nb,lp(-1,-2,dp(6)));
  Button chk=btn("Check for new episodes now",CARD2);
  chk.setOnClickListener(v->{toast("Checking feeds…");refreshAll();
   ex.execute(()->{try{NewEpisodeReceiver.check(this);}catch(Exception e){}});});
  c6.addView(chk,lp(-1,-2,dp(4)));
  supportCard();
 }

 // ---------- Themes (obvious, dedicated screen) ----------
 void themeGrid(LinearLayout parent,String[] labels,int current,java.util.function.IntConsumer pick){
  LinearLayout row=null;
  for(int i=0;i<labels.length;i++){final int idx=i;
   if(i%2==0){row=new LinearLayout(this);parent.addView(row);}
   String label=labels[i].split(" — ")[0]+(i==current?" ✓":"");
   Button b=btn(label,i==current?ACCENT:CARD2);b.setTextSize(13);
   b.setPadding(dp(8),dp(12),dp(8),dp(12));b.setMinHeight(dp(52));
   b.setOnClickListener(v->pick.accept(idx));
   LinearLayout.LayoutParams lp2=new LinearLayout.LayoutParams(0,-2,1);
   lp2.setMargins(i%2==0?0:dp(4),dp(4),i%2==0?dp(4):0,dp(4));row.addView(b,lp2);}
  if(labels.length%2==1&&row!=null){View spacer=new View(this);
   row.addView(spacer,new LinearLayout.LayoutParams(0,-2,1));}}
 void showThemes(){screen="themes";screenSub=null;clear();
  heading("🎨 Themes","Default is Spootiffy. Tap any look to apply it straight away.");
  LinearLayout c=card(true);c.addView(tv("Colour themes",17,TXT,true));
  c.addView(tv("Choosing a colour returns to the clean Studio look so the colour shows properly.",12,MUT,false));
  int themeIdx=Math.max(0,Math.min(THEME_NAMES.length-1,prefs().getInt("theme",0)));
  int aesIdx=Math.max(0,Math.min(AESTHETIC_NAMES.length-1,prefs().getInt("aesthetic",21)));
  themeGrid(c,THEME_NAMES,aesIdx==0?themeIdx:-1,w->{
   prefs().edit().putInt("theme",w).putInt("aesthetic",0).apply();
   applyTheme();buildUI();showThemes();syncPlayer();});
  LinearLayout c2=card(true);c2.addView(tv("App themes — "+AESTHETIC_NAMES.length+" looks",17,TXT,true));
  c2.addView(tv("Including Pocket Smash, Aerial Pod, Spootiffy, Beeb Sounds and Beeb Beeb Sea.",12,MUT,false));
  themeGrid(c2,AESTHETIC_NAMES,aesIdx,w->{
   if(w>=19&&!prefs().getBoolean("supporter",false)){toast("Supporter theme — donate, then tap I donated in the support card");openUrl("https://buymeacoffee.com/podtube");return;}
   prefs().edit().putInt("aesthetic",w).apply();
   applyTheme();buildUI();showThemes();syncPlayer();});
  Button reset=btn("↺ Reset to Spootiffy (default)",ACCENT);
  reset.setPadding(dp(12),dp(12),dp(12),dp(12));
  reset.setOnClickListener(v->{prefs().edit().putInt("theme",0).putInt("aesthetic",11).apply();
   applyTheme();buildUI();showThemes();syncPlayer();toast("🟢 Spootiffy default");});
  Button rb=btn("🔴 Red & black",CARD2);
  rb.setOnClickListener(v->{prefs().edit().putInt("theme",0).putInt("aesthetic",0).apply();
   applyTheme();buildUI();showThemes();syncPlayer();});
  content.addView(rb,lp(-1,-2,dp(4)));
  content.addView(reset,lp(-1,-2,dp(8)));}

 // ---------- Settings ----------
 String timeLabel(int h,int m){return String.format(Locale.UK,"%02d:%02d",h,m);}
 void settingRow(LinearLayout c,String title,String desc,String value,Runnable onTap){
  LinearLayout row=new LinearLayout(this);row.setOrientation(LinearLayout.HORIZONTAL);
  row.setGravity(Gravity.CENTER_VERTICAL);row.setPadding(0,dp(8),0,dp(8));
  LinearLayout tx=new LinearLayout(this);tx.setOrientation(LinearLayout.VERTICAL);
  tx.addView(titleTv(title,15,TXT,true,1));
  if(desc!=null)tx.addView(tv(desc,12,MUT,false));
  row.addView(tx,new LinearLayout.LayoutParams(0,-2,1));
  Button b=btn(value,CARD2);b.setTextSize(12);b.setOnClickListener(v->onTap.run());
  row.addView(b,lp(-2,-2,dp(4)));c.addView(row);}
 void toggleRow(LinearLayout c,String title,String desc,String key,boolean def,Runnable after){
  boolean on=prefs().getBoolean(key,def);
  settingRow(c,title,desc,on?"On ✓":"Off",()->{
   prefs().edit().putBoolean(key,!on).apply();if(after!=null)after.run();showSettings();});}
 void choiceDialog(String title,String[] labels,int current,java.util.function.IntConsumer pick){
  new AlertDialog.Builder(this).setTitle(title).setSingleChoiceItems(labels,current,(d,w)->{
   d.dismiss();pick.accept(w);}).setNegativeButton("Cancel",null).show();}
 void timeDialog(String title,int h,int m,java.util.function.BiConsumer<Integer,Integer> pick){
  new TimePickerDialog(this,(v,hh,mm)->pick.accept(hh,mm),h,m,true).show();}
 int indexOf(String[] a,String v){for(int i=0;i<a.length;i++)if(a[i].equals(v))return i;return 0;}
 void showSettings(){screen="settings";screenSub=null;clear();
  heading("⚙ Settings","Make CastSwitch yours.");
  // Appearance & start
  LinearLayout c=card(true);c.addView(tv("Appearance & start",17,TXT,true));
  Button themesOpen=btn("🎨 Themes — "+AESTHETIC_NAMES.length+" looks, tap to choose",ACCENT);
  themesOpen.setTextSize(15);themesOpen.setPadding(dp(12),dp(12),dp(12),dp(12));
  themesOpen.setOnClickListener(v->showThemes());c.addView(themesOpen,lp(-1,-2,dp(6)));
  String[] startKeys={"home","continue","latest","library","downloads","discover","add","settings"};
  String[] startLabels={"🏠 Home (blended)","⏯ Continue listening","🆕 Latest feed","📚 Library","⬇ Downloads","✨ Discover","➕ Add / Import","⚙ Settings"};
  int startIdx=indexOf(startKeys,prefs().getString("startScreen","home"));
  settingRow(c,"Default opening screen","Screen shown when the app opens",startLabels[startIdx],()->
   choiceDialog("Default opening screen",startLabels,startIdx,w->{
    prefs().edit().putString("startScreen",startKeys[w]).apply();showSettings();}));
  int themeIdx=Math.max(0,Math.min(THEME_NAMES.length-1,prefs().getInt("theme",0)));
  settingRow(c,"Colour theme","Accent and background colours",THEME_NAMES[themeIdx],()->
   choiceDialog("Colour theme",THEME_NAMES,themeIdx,w->{
    prefs().edit().putInt("theme",w).putInt("aesthetic",0).apply();applyTheme();buildUI();showSettings();syncPlayer();}));
  int aesIdx=Math.max(0,Math.min(AESTHETIC_NAMES.length-1,prefs().getInt("aesthetic",21)));
  settingRow(c,"🎨 Theme","Palette, shape, type & borders — "+AESTHETIC_NAMES.length+" distinct looks",AESTHETIC_NAMES[aesIdx],()->
   choiceDialog("🎨 Themes",AESTHETIC_NAMES,aesIdx,w->{
    prefs().edit().putInt("aesthetic",w).apply();applyTheme();buildUI();showSettings();syncPlayer();}));
  String[] sleepKeys={"off","5","10","15","20","30","45","60","90","end"};
  String[] sleepLabels={"Off","5 minutes","10 minutes","15 minutes","20 minutes","30 minutes","45 minutes","60 minutes","90 minutes","End of episode"};
  int sleepIdx=indexOf(sleepKeys,prefs().getString("sleepDefault","off"));
  settingRow(c,"⏰ Default sleep timer","Starts automatically when you press play",sleepLabels[sleepIdx],()->
   choiceDialog("Default sleep timer",sleepLabels,sleepIdx,w->{
    prefs().edit().putString("sleepDefault",sleepKeys[w]).apply();showSettings();}));
  float[] speeds={0.75f,1f,1.25f,1.5f,1.75f,2f};
  String[] speedLabels={"0.75×","1×","1.25×","1.5×","1.75×","2×"};
  int speedIdx=1;for(int i=0;i<speeds.length;i++)if(Math.abs(speeds[i]-speed)<0.01)speedIdx=i;
  final int speedIdxF=speedIdx;
  settingRow(c,"Default playback speed","Used for every episode until you change it",speedLabels[speedIdxF],()->
   choiceDialog("Default playback speed",speedLabels,speedIdxF,w->{
    speed=speeds[w];prefs().edit().putFloat("defaultSpeed",speed).apply();applySpeed();showSettings();}));
  String[] sortKeys={"latest","added","listened","az"};
  String[] sortLabels={"🆕 Latest","➕ Recently added","🔥 Most listened","🔤 A–Z"};
  int sortIdx=indexOf(sortKeys,sortMode);
  settingRow(c,"Default sort","Home, Library and Downloads order",sortLabels[sortIdx],()->
   choiceDialog("Default sort",sortLabels,sortIdx,w->{sortMode=sortKeys[w];save();showSettings();}));
  // Playback & discovery
  LinearLayout c2=card(true);c2.addView(tv("Playback & discovery",17,TXT,true));
  toggleRow(c2,"🔔 New episode notifications","Check feeds about every 6 hours","notifyNew",true,
   ()->{if(prefs().getBoolean("notifyNew",true)&&Build.VERSION.SDK_INT>=33)
     requestPermissions(new String[]{android.Manifest.permission.POST_NOTIFICATIONS},7);
    NewEpisodeReceiver.schedule(this);});
  toggleRow(c2,"▶ Auto-detect video versions","Search YouTube for matching video episodes","autoVideo",true,null);
  toggleRow(c2,"↩ Back to CastSwitch notification","When you continue on YouTube, leave a one-tap notification to resume audio near where the video reached. On by default; turn off if you prefer Share → CastSwitch for an exact timestamp.","returnNotification",true,
   ()->{if(prefs().getBoolean("returnNotification",true)&&Build.VERSION.SDK_INT>=33)
     requestPermissions(new String[]{android.Manifest.permission.POST_NOTIFICATIONS},7);});
  toggleRow(c2,"🎯 Exact sync from YouTube (optional)",
   "Read YouTube/YouTube Music playback position so skips and pauses are accounted for when you return. Needs Android Notification Access; CastSwitch never reads notification contents. Entirely personal choice — the estimate works without it.",
   "exactSync",false,()->{if(prefs().getBoolean("exactSync",false))exactSyncPermissionDialog();});
  c2.addView(tv("Advanced",15,ACCENT,true));
  toggleRow(c2,"🧪 Advanced advert detection (experimental)",
   "Detect advert breaks from RSS chapters, episode notes and dynamic-advert feeds, then allow for them when jumping to the video timestamp. On by default — turn off if sync ever feels worse; the simpler learned-offset adjustment is used instead.",
   "advAdDetect",true,null);
  c2.addView(tv("▶ How video matching works: episodes are matched on title, channel, upload date and length, and for close calls the video transcript is checked for distinctive episode phrases — so it still works when the YouTube title is different. One caveat: RSS audio often has adverts dynamically inserted, making it longer than the video, so lengths won't match exactly and your timestamp may drift slightly after an ad break. Matching is very good, but can't be perfect for that reason.",12,MUT,false));
  toggleRow(c,"🎬 Splash screen","CastSwitch logo screen when the app opens","splashEnabled",true,null);
  toggleRow(c,"🎨 Theme button on home","Show the 🎨 button in the header (Themes stays in Settings)","showThemeButton",true,
   ()->{buildUI();showSettings();syncPlayer();});
  String[] refKeys={"manual","open","1h","3h","6h","12h","24h"};
  String[] refLabels={"Manual only","Every time I open the app","Every hour","Every 3 hours","Every 6 hours","Every 12 hours","Daily"};
  int refIdx=indexOf(refKeys,prefs().getString("feedRefreshFreq",
   prefs().getBoolean("refreshOnOpen",false)?"open":"6h"));
  settingRow(c2,"↻ Feed refresh","How often feeds check for new episodes",refLabels[refIdx],()->
   choiceDialog("Feed refresh",refLabels,refIdx,w->{
    prefs().edit().putString("feedRefreshFreq",refKeys[w])
     .putBoolean("refreshOnOpen",refKeys[w].equals("open")).apply();
    NewEpisodeReceiver.schedule(this);showSettings();}));
  toggleRow(c2,"🗑 Delete download after finishing","Remove the offline file once an episode completes","deleteAfterCompleted",false,null);
  // Automatic downloads
  LinearLayout c3=card(true);c3.addView(tv("⬇ Automatic downloads",17,TXT,true));
  c3.addView(tv("Keep recent episodes on this device, ready offline. Manual downloads are never auto-deleted.",12,MUT,false));
  toggleRow(c3,"Automatic downloads","Download recent episodes for chosen podcasts","autoDlEnabled",false,
   ()->NewEpisodeReceiver.schedule(this));
  String[] whenKeys={"new","open","daily"};
  String[] whenLabels={"When new episodes are checked (~6-hourly)","When I open / refresh the app","Daily at a set time"};
  int whenIdx=indexOf(whenKeys,prefs().getString("autoDlWhen","new"));
  settingRow(c3,"When to download",null,whenLabels[whenIdx],()->
   choiceDialog("When to download",whenLabels,whenIdx,w->{
    prefs().edit().putString("autoDlWhen",whenKeys[w]).apply();
    NewEpisodeReceiver.schedule(this);showSettings();}));
  if("daily".equals(prefs().getString("autoDlWhen","new"))){
   int ah=prefs().getInt("autoDlHour",6),am=prefs().getInt("autoDlMinute",0);
   settingRow(c3,"Daily download time",null,timeLabel(ah,am),()->
    timeDialog("Daily download time",ah,am,(hh,mm)->{
     prefs().edit().putInt("autoDlHour",hh).putInt("autoDlMinute",mm).apply();
     NewEpisodeReceiver.schedule(this);showSettings();}));}
  String[] condKeys={"wifi","any","charging","wifi_charging"};
  String[] condLabels={"Wi-Fi only","Any connection","Only while charging","Wi-Fi + charging only"};
  int condIdx=indexOf(condKeys,prefs().getString("autoDlCondition","wifi"));
  settingRow(c3,"Connection",null,condLabels[condIdx],()->
   choiceDialog("Connection",condLabels,condIdx,w->{
    prefs().edit().putString("autoDlCondition",condKeys[w]).apply();showSettings();}));
  int keep=AutoDownloads.count(this);
  settingRow(c3,"Recent episodes per podcast","Keep the newest 1–4; older auto-downloads are removed",String.valueOf(keep),()->
   choiceDialog("Recent episodes per podcast",new String[]{"1","2","3","4"},keep-1,w->{
    prefs().edit().putInt("autoDlCount",w+1).apply();showSettings();}));
  boolean allPods="all".equals(prefs().getString("autoDlWhich","selected"));
  int selCount=0;for(int i=0;i<subs.length();i++)if(AutoDownloads.podcastSelected(this,subs.optJSONObject(i)))selCount++;
  settingRow(c3,"Which podcasts",allPods?"Every subscribed podcast":selCount+" of "+subs.length()+" chosen",
   allPods?"All podcasts":"Selected only",()->
   choiceDialog("Which podcasts",new String[]{"All podcasts","Selected only"},allPods?0:1,w->{
    prefs().edit().putString("autoDlWhich",w==0?"all":"selected").apply();showSettings();}));
  Button choose=btn("🎙 Choose podcasts ("+selCount+" selected)",CARD2);
  choose.setOnClickListener(v->chooseAutoPods());c3.addView(choose,lp(-1,-2,dp(4)));
  boolean mobileAllow="allow".equals(prefs().getString("mobileDownloads","never"));
  settingRow(c3,"📶 Downloads over mobile data","Offline downloads on a mobile connection",
   mobileAllow?"Allow":"Never allow",()->
   choiceDialog("Downloads over mobile data",
    new String[]{"Never allow","Allow"},mobileAllow?1:0,w->{
     prefs().edit().putString("mobileDownloads",w==1?"allow":"never").apply();showSettings();}));
  toggleRow(c3,"Notify when auto-downloaded",null,"notifyDownloads",false,null);
  String last=prefs().getString("autoDlLast","");
  if(!last.isEmpty())c3.addView(tv("Last auto-download: "+last,12,MUT,false));
  Button now=btn("⬇ Download recent episodes now",ACCENT);
  now.setOnClickListener(v->{if(!AutoDownloads.enabled(this))
     prefs().edit().putBoolean("autoDlEnabled",true).apply();
    NewEpisodeReceiver.schedule(this);toast("Checking chosen podcasts…");saveNow();
    ex.execute(()->{int n=AutoDownloads.run(this,true,true);reloadDownloads();
     toast(n>0?"⬇ "+n+" episode"+(n==1?"":"s")+" downloaded":"Already up to date — nothing new to download");
     runOnUiThread(this::showSettings);});});
  c3.addView(now,lp(-1,-2,dp(4)));
  // Storage & clean-up
  LinearLayout c4=card(true);c4.addView(tv("🧹 Storage & clean-up",17,TXT,true));
  c4.addView(tv(AutoDownloads.fileCount(this)+" downloaded episodes • "
   +fmtBytes(AutoDownloads.totalSize(this))+" used on this device",13,MUT,false));
  Button review=btn("Review downloads & clear space",ACCENT);
  review.setOnClickListener(v->cleanupDialog());c4.addView(review,lp(-1,-2,dp(4)));
  Button verify=btn("✓ Verify offline downloads",CARD2);
  verify.setOnClickListener(v->{toast("Verifying downloaded files…");
   ex.execute(()->{int[] r=AutoDownloads.verifyAll(this);reloadDownloads();
    toast(r[0]+" offline download"+(r[0]==1?"":"s")+" verified playable"
     +(r[1]>0?" • "+r[1]+" broken removed":" ✓"));
    runOnUiThread(this::showSettings);});});
  c4.addView(verify,lp(-1,-2,dp(4)));
  toggleRow(c4,"Clean-up reminder","Prompt me to clear downloads to save space","cleanupPrompt",false,
   ()->{if(prefs().getBoolean("cleanupPrompt",false)&&Build.VERSION.SDK_INT>=33)
     requestPermissions(new String[]{android.Manifest.permission.POST_NOTIFICATIONS},7);
    NewEpisodeReceiver.schedule(this);});
  if(prefs().getBoolean("cleanupPrompt",false)){
   String[] freqKeys={"daily","weekly"};String[] freqLabels={"Daily","Weekly"};
   int freqIdx=indexOf(freqKeys,prefs().getString("cleanupFreq","weekly"));
   settingRow(c4,"Reminder frequency",null,freqLabels[freqIdx],()->
    choiceDialog("Reminder frequency",freqLabels,freqIdx,w->{
     prefs().edit().putString("cleanupFreq",freqKeys[w]).apply();
     NewEpisodeReceiver.schedule(this);showSettings();}));
   if("weekly".equals(prefs().getString("cleanupFreq","weekly"))){
    String[] days={"Sunday","Monday","Tuesday","Wednesday","Thursday","Friday","Saturday"};
    int dayIdx=Math.max(0,Math.min(6,prefs().getInt("cleanupDay",Calendar.SUNDAY)-1));
    settingRow(c4,"Reminder day",null,days[dayIdx],()->
     choiceDialog("Reminder day",days,dayIdx,w->{
      prefs().edit().putInt("cleanupDay",w+1).apply();
      NewEpisodeReceiver.schedule(this);showSettings();}));}
   int ch=prefs().getInt("cleanupHour",19),cm=prefs().getInt("cleanupMinute",0);
   settingRow(c4,"Reminder time",null,timeLabel(ch,cm),()->
    timeDialog("Clean-up reminder time",ch,cm,(hh,mm)->{
     prefs().edit().putInt("cleanupHour",hh).putInt("cleanupMinute",mm).apply();
     NewEpisodeReceiver.schedule(this);showSettings();}));}
  // Backup & restore
  LinearLayout c5=card(true);c5.addView(tv("💾 Backup & restore",17,TXT,true));
  c5.addView(tv("Back up your subscriptions (OPML), settings, progress, favourites and play counts to one file — then restore it on this or a new phone. Downloaded audio files themselves aren't included.",12,MUT,false));
  Button backup=btn("💾 Export backup (OPML + settings)",ACCENT);
  backup.setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT);
   i.setType("application/json");i.putExtra(Intent.EXTRA_TITLE,"podtube-backup.json");
   startActivityForResult(i,44);});
  c5.addView(backup,lp(-1,-2,dp(4)));
  Button restore=btn("↩ Restore backup",CARD2);
  restore.setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);
   i.setType("*/*");startActivityForResult(i,45);});
  c5.addView(restore,lp(-1,-2,dp(4)));
  Button opml=btn("📤 Export OPML only",CARD2);
  opml.setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT);
   i.setType("text/x-opml");i.putExtra(Intent.EXTRA_TITLE,"podtube.opml");
   startActivityForResult(i,43);});
  c5.addView(opml,lp(-1,-2,dp(4)));
  // About
  LinearLayout c6=card(true);c6.addView(tv("About",17,TXT,true));
  c6.addView(tv("CastSwitch v2.62.0 — listen here, watch there, pick up exactly where you left off.",13,MUT,false));
  String diag=prefs().getString("matchDiag","");
  if(!diag.isEmpty())c6.addView(tv("Last video match check: "+diag,11,MUT,false));
  Button stats=btn("📊 Your stats",CARD2);stats.setOnClickListener(v->statsDialog());
  c6.addView(stats,lp(-1,-2,dp(4)));
  Button upd=btn("⬆ Check for update (GitHub)",ACCENT);upd.setOnClickListener(v->checkForUpdate(true));
  c6.addView(upd,lp(-1,-2,dp(4)));
  c6.addView(tv("Updates are checked automatically about once a day. When one is available CastSwitch downloads it in-app and Android asks you to confirm the install — Android security doesn't allow silent installs for sideloaded apps. Your data is kept; no need to go into GitHub.",12,MUT,false));
  boolean battOpt=batteryOptimised();
  c6.addView(tv(battOpt?"🔋 Battery optimisation is ON for CastSwitch. Playback uses a foreground service and should keep playing, but some phones still kill background apps. If playback or new-episode checks stop, allow unrestricted battery use.":"🔋 Battery: CastSwitch is allowed unrestricted background use, so playback and episode checks should not be killed.",12,MUT,false));
  if(battOpt){Button batt=btn("🔋 Allow unrestricted battery use",CARD2);
   batt.setOnClickListener(v->requestBatteryExemption());c6.addView(batt,lp(-1,-2,dp(4)));}
  supportCard();
 }
 void chooseAutoPods(){
  if(subs.length()==0){toast("Subscribe to a podcast first");return;}
  String[] names=new String[subs.length()];boolean[] checked=new boolean[subs.length()];
  JSONObject sel;try{sel=new JSONObject(prefs().getString("autoDlPods","{}"));}
  catch(Exception e){sel=new JSONObject();}
  for(int i=0;i<subs.length();i++){JSONObject s=subs.optJSONObject(i);
   names[i]=s.optString("title");
   checked[i]=sel.optBoolean(md5(s.optString("feed")),false);}
  final JSONObject selF=sel;
  new AlertDialog.Builder(this).setTitle("🎙 Auto-download these podcasts")
   .setMultiChoiceItems(names,checked,(d,w,isChecked)->{
    try{selF.put(md5(subs.optJSONObject(w).optString("feed")),isChecked);}catch(Exception e){}})
   .setPositiveButton("Save",(d,w)->{
    prefs().edit().putString("autoDlPods",selF.toString())
     .putString("autoDlWhich","selected").apply();showSettings();})
   .setNeutralButton("Select all",(d,w)->{
    try{for(int i=0;i<subs.length();i++)
      selF.put(md5(subs.optJSONObject(i).optString("feed")),true);}catch(Exception e){}
    prefs().edit().putString("autoDlPods",selF.toString())
     .putString("autoDlWhich","selected").apply();showSettings();})
   .setNegativeButton("Cancel",null).show();}
 // Choose downloaded episodes to clear, played/oldest first.
 void cleanupDialog(){
  reloadDownloads();
  List<JSONObject[]> pairs=new ArrayList<>();
  for(JSONObject[] pr:allEpisodes())if(isDownloaded(pr[1]))pairs.add(pr);
  if(pairs.isEmpty()){new AlertDialog.Builder(this).setTitle("🧹 Downloads")
   .setMessage("No downloaded episodes to clear.").setPositiveButton("OK",null).show();return;}
  Collections.sort(pairs,(a,b)->{
   boolean pa=played.optBoolean(epKey(a[1])),pb=played.optBoolean(epKey(b[1]));
   if(pa!=pb)return pa?-1:1;
   return Long.compare(parseDate(a[1].optString("date")),parseDate(b[1].optString("date")));});
  String[] labels=new String[pairs.size()];boolean[] checked=new boolean[pairs.size()];
  long total=0;
  for(int i=0;i<pairs.size();i++){JSONObject s=pairs.get(i)[0],ep=pairs.get(i)[1];
   long size=dlFile(ep).length();total+=size;
   labels[i]=ep.optString("t")+"\n"+s.optString("title")+" • "+fmtBytes(size)
    +(played.optBoolean(epKey(ep))?" • ✓ Played":"");
   checked[i]=played.optBoolean(epKey(ep));}
  new AlertDialog.Builder(this).setTitle("🧹 Clear downloads ("+fmtBytes(total)+" total)")
   .setMultiChoiceItems(labels,checked,(d,w,isChecked)->checked[w]=isChecked)
   .setPositiveButton("Delete selected",(d,w)->{
    int n=0;long freed=0;
    for(int i=0;i<pairs.size();i++)if(checked[i]){
     freed+=dlFile(pairs.get(i)[1]).length();
     AutoDownloads.delete(this,epKey(pairs.get(i)[1]));n++;}
    reloadDownloads();toast(n==0?"Nothing selected":"Deleted "+n+" download"
     +(n==1?"":"s")+" • freed "+fmtBytes(freed));refreshScreen();})
   .setNeutralButton("Delete played only",(d,w)->{
    int n=0;long freed=0;
    for(JSONObject[] pr:pairs)if(played.optBoolean(epKey(pr[1]))){
     freed+=dlFile(pr[1]).length();AutoDownloads.delete(this,epKey(pr[1]));n++;}
    reloadDownloads();toast(n==0?"No played downloads":"Deleted "+n
     +" played download"+(n==1?"":"s")+" • freed "+fmtBytes(freed));refreshScreen();})
   .setNegativeButton("Keep all",null).show();}
 // ---------- Backup & restore ----------
 static final String[] SETTING_KEYS={"theme","aesthetic","sleepDefault","startScreen","defaultSpeed","sortMode",
  "notifyNew","notifyDownloads","autoVideo","refreshOnOpen","deleteAfterCompleted",
  "autoDlEnabled","autoDlWhen","autoDlCondition","autoDlCount","autoDlWhich","autoDlPods",
  "autoDlHour","autoDlMinute","cleanupPrompt","cleanupFreq","cleanupDay","cleanupHour","cleanupMinute",
  "splashEnabled","showThemeButton","feedRefreshFreq","mobileDownloads","advAdDetect"};
 String opmlString(){
  StringBuilder sb=new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<opml version=\"2.0\"><head><title>CastSwitch</title></head><body>\n");
  for(int i=0;i<subs.length();i++){JSONObject s=subs.optJSONObject(i);
   sb.append("<outline type=\"rss\" text=\"").append(TextUtils.htmlEncode(s.optString("title")))
    .append("\" xmlUrl=\"").append(TextUtils.htmlEncode(s.optString("feed"))).append("\"/>\n");}
  return sb.append("</body></opml>").toString();}
 String backupJson()throws Exception{
  JSONObject root=new JSONObject();
  root.put("app","CastSwitch");root.put("backupVersion",1);
  root.put("exportedAt",System.currentTimeMillis());
  JSONObject settings=new JSONObject();
  Map<String,?> all=prefs().getAll();
  for(String k:SETTING_KEYS)if(all.containsKey(k))settings.put(k,all.get(k));
  root.put("settings",settings);
  root.put("opml",opmlString());
  JSONArray pods=new JSONArray();
  for(int i=0;i<subs.length();i++){JSONObject s=subs.optJSONObject(i);JSONObject o=new JSONObject();
   o.put("title",s.optString("title"));o.put("feed",s.optString("feed"));
   o.put("art",s.optString("art"));o.put("author",s.optString("author"));
   o.put("added",s.optLong("added",0));pods.put(o);}
  root.put("podcasts",pods);
  root.put("progress",progress);root.put("played",played);
  root.put("favourites",favourites);root.put("favPods",favPods);root.put("queue",queue);root.put("playCounts",playCounts);
  return root.toString(2);}
 void restoreBackup(JSONObject root,boolean replace){
  // Settings first, typed to match what was exported.
  try{JSONObject settings=root.optJSONObject("settings");
   if(settings!=null){SharedPreferences.Editor ed=prefs().edit();
    Iterator<String> keys=settings.keys();
    while(keys.hasNext()){String k=keys.next();Object v=settings.opt(k);
     boolean known=false;for(String kk:SETTING_KEYS)if(kk.equals(k))known=true;
     if(!known)continue;
     if(v instanceof Boolean)ed.putBoolean(k,(Boolean)v);
     else if(v instanceof Integer)ed.putInt(k,(Integer)v);
     else if(v instanceof Long)ed.putLong(k,(Long)v);
     else if(v instanceof Double)ed.putFloat(k,((Double)v).floatValue());
     else if(v instanceof String)ed.putString(k,(String)v);}
    ed.apply();}
   // Listening history merges in.
   JSONObject rp=root.optJSONObject("progress");
   if(rp!=null){Iterator<String> k=rp.keys();while(k.hasNext()){String key=k.next();progress.put(key,rp.optInt(key));}}
   JSONObject rpl=root.optJSONObject("played");
   if(rpl!=null){Iterator<String> k=rpl.keys();while(k.hasNext()){String key=k.next();played.put(key,rpl.optBoolean(key));}}
   JSONObject rfp=root.optJSONObject("favPods");
   if(rfp!=null){Iterator<String> k=rfp.keys();while(k.hasNext()){String key=k.next();favPods.put(key,rfp.optBoolean(key));}}
   JSONArray rq=root.optJSONArray("queue");if(rq!=null)queue=rq;
   JSONObject rf=root.optJSONObject("favourites");
   if(rf!=null){Iterator<String> k=rf.keys();while(k.hasNext()){String key=k.next();favourites.put(key,rf.optBoolean(key));}}
   JSONObject rc=root.optJSONObject("playCounts");
   if(rc!=null){Iterator<String> k=rc.keys();while(k.hasNext()){String key=k.next();
    playCounts.put(key,Math.max(playCounts.optInt(key),rc.optInt(key)));}}
  }catch(Exception e){}
  JSONArray pods=root.optJSONArray("podcasts");
  List<JSONObject> wanted=new ArrayList<>();
  if(pods!=null)for(int i=0;i<pods.length();i++)wanted.add(pods.optJSONObject(i));
  if(wanted.isEmpty()&&root.optString("opml").length()>0){
   Matcher m=Pattern.compile("xmlUrl\\s*=\\s*\"([^\"]+)\"").matcher(root.optString("opml"));
   while(m.find()){try{JSONObject o=new JSONObject();
    o.put("feed",m.group(1).replace("&amp;","&"));wanted.add(o);}catch(Exception e){}}}
  toast("Restoring "+wanted.size()+" podcasts…");
  ex.execute(()->{
   if(replace)subs=new JSONArray();
   int added=0,skipped=0;
   for(JSONObject o:wanted){String feed=o.optString("feed");if(feed.isEmpty())continue;
    boolean dup=false;for(int i=0;i<subs.length();i++)
     if(subs.optJSONObject(i).optString("feed").equals(feed))dup=true;
    if(dup){skipped++;continue;}
    try{JSONObject nf=fetchFeed(feed);
     nf.put("added",o.optLong("added",System.currentTimeMillis()));
     subs.put(nf);added++;}catch(Exception e){skipped++;}}
   saveNow();final int addedF=added,skippedF=skipped;
   runOnUiThread(()->{applyTheme();speed=prefs().getFloat("defaultSpeed",1f);
    sortMode=prefs().getString("sortMode","latest");buildUI();
    NewEpisodeReceiver.schedule(this);showSettings();syncPlayer();
    toast("Restore complete ✓ "+addedF+" podcasts added"
     +(skippedF>0?", "+skippedF+" skipped":"")+" • settings restored");});});}
 // ---------- Data ----------
 String altEpKey(JSONObject ep){return md5(norm(ep.optString("t")));}
 String titleKey(JSONObject ep){return md5(norm(ep.optString("t")));}
 String epKey(JSONObject ep){String k=epKeyCache.get(ep);if(k!=null)return k;
  String g=ep.optString("guid");if(g.isEmpty())g=ep.optString("audio")+ep.optString("t");
  k=md5(g);epKeyCache.put(ep,k);return k;}
 String md5(String s){String hit=md5Cache.get(s);if(hit!=null)return hit;String r=md5Raw(s);
  if(md5Cache.size()>4000)md5Cache.clear();md5Cache.put(s,r);return r;}
 String md5Raw(String s){try{MessageDigest m=MessageDigest.getInstance("MD5");byte[] d=m.digest(s.getBytes("UTF-8"));StringBuilder sb=new StringBuilder();for(byte b:d)sb.append(String.format("%02x",b));return sb.toString();}catch(Exception e){return String.valueOf(s.hashCode());}}
 String httpGet(String u)throws Exception{HttpURLConnection c=(HttpURLConnection)new URL(u).openConnection();c.setRequestProperty("User-Agent","CastSwitch/1.0 Android");c.setConnectTimeout(4000);c.setReadTimeout(4000);
  BufferedReader r=new BufferedReader(new InputStreamReader(c.getInputStream(),"UTF-8"));StringBuilder sb=new StringBuilder();String l;while((l=r.readLine())!=null)sb.append(l);return sb.toString();}
 void subscribe(String feed){if(feed==null||feed.isEmpty()){toast("Paste a feed URL first");return;}toast("Subscribing…");
  ex.execute(()->{try{JSONObject s=fetchFeed(feed);for(int i=0;i<subs.length();i++)if(subs.optJSONObject(i).optString("feed").equals(feed)){toast("Already subscribed");return;}
   try{s.put("added",System.currentTimeMillis());}catch(Exception e){}subs.put(s);saveNow();toast("Subscribed: "+s.optString("title"));runOnUiThread(()->{showLibrary();ensureAutoDownloads(false);});}catch(Exception e){toast("Couldn't load feed: "+e.getMessage());}});}
 JSONObject fetchFeed(String feed)throws Exception{return fetchFeed(feed,1000);}
 JSONObject fetchFeed(String feed,int descLimit)throws Exception{
  HttpURLConnection c=(HttpURLConnection)new URL(feed).openConnection();c.setRequestProperty("User-Agent","CastSwitch/1.0 Android");c.setConnectTimeout(4000);c.setReadTimeout(4000);
  XmlPullParser x=Xml.newPullParser();x.setFeature(XmlPullParser.FEATURE_PROCESS_NAMESPACES,false);x.setInput(c.getInputStream(),"UTF-8");
  JSONObject s=new JSONObject();s.put("feed",feed);JSONArray eps=new JSONArray();JSONObject ep=null;boolean inItem=false,inImage=false;String altType="";String tag="";
  int ev=x.getEventType();while(ev!=XmlPullParser.END_DOCUMENT){
   if(ev==XmlPullParser.START_TAG){tag=x.getName();
    if(tag.equals("item")||tag.equals("entry")){inItem=true;ep=new JSONObject();altType="";}
    else if(tag.equals("image")&&!inItem)inImage=true;
    else if(tag.equals("enclosure")&&inItem){String u=x.getAttributeValue(null,"url"),ty=x.getAttributeValue(null,"type");
     if(u!=null){if(ty!=null&&ty.startsWith("video"))ep.put("nativeVideo",u);
      else if(ep.optString("audio").isEmpty()||(ty!=null&&ty.startsWith("audio")))ep.put("audio",u);}}
    else if(inItem&&(tag.equals("podcast:alternateEnclosure")||tag.endsWith(":alternateEnclosure"))){
     altType=x.getAttributeValue(null,"type");if(altType==null)altType="";}
    else if(inItem&&(tag.equals("podcast:source")||tag.endsWith(":source"))){
     String u=x.getAttributeValue(null,"uri");if(u==null)u=x.getAttributeValue(null,"url");
     if(u!=null){if(altType.startsWith("video")||altType.contains("mpegURL")||u.contains(".m3u8")||u.matches(".*\\.(mp4|m4v|webm|mov)(\\?.*)?")){String curNv=ep.optString("nativeVideo");if(curNv.isEmpty()||(curNv.contains(".m3u8")&&u.contains(".mp4")))ep.put("nativeVideo",u);}
      else if(altType.startsWith("audio")&&ep.optString("audio").isEmpty())ep.put("audio",u);}}
    else if((tag.equals("media:content")||tag.equals("media:player"))&&inItem){String u=x.getAttributeValue(null,"url"),ty=x.getAttributeValue(null,"type");
     if(u!=null&&(u.contains("youtube")||u.contains("youtu.be")))ep.put("video",u);
     else if(u!=null&&ty!=null&&ty.startsWith("video"))ep.put("nativeVideo",u);
     else if(u!=null&&ty!=null&&ty.startsWith("audio")&&ep.optString("audio").isEmpty())ep.put("audio",u);}
    else if(tag.equals("link")&&inItem&&"enclosure".equals(x.getAttributeValue(null,"rel"))){
     String u=x.getAttributeValue(null,"href"),ty=x.getAttributeValue(null,"type");
     if(u!=null&&ty!=null&&ty.startsWith("video"))ep.put("nativeVideo",u);
     else if(u!=null&&ep.optString("audio").isEmpty())ep.put("audio",u);}
    else if(tag.equals("itunes:image")){String u=x.getAttributeValue(null,"href");if(u!=null){if(inItem)ep.put("art",u);else if(s.optString("art").isEmpty())s.put("art",u);}}
    else if(inItem&&(tag.equals("psc:chapter")||tag.equals("chapter")||tag.endsWith(":chapter"))){
     // Podcasting 2.0 / Podlove chapter markers: advert-labelled chapters
     // give exact break positions for timestamp sync.
     String start=x.getAttributeValue(null,"start"),title=x.getAttributeValue(null,"title");
     if(start==null)start=x.getAttributeValue(null,"startTime");
     int at=parseClock(start);
     if(at>=0&&title!=null){try{
       JSONArray ch=ep.optJSONArray("chapters");if(ch==null)ch=new JSONArray();
       JSONArray one=new JSONArray();one.put(at);one.put(title);ch.put(one);
       ep.put("chapters",ch);}catch(Exception e){}}}
    else if(inItem&&(tag.equals("podcast:chapters")||tag.endsWith(":chapters"))){
     String u=x.getAttributeValue(null,"url");
     if(u!=null)try{ep.put("chaptersUrl",u);}catch(Exception e){}}
    else if(tag.equals("link")&&inItem){String u=x.getAttributeValue(null,"href");if(u!=null)ep.put("link",u);}
   }else if(ev==XmlPullParser.TEXT){String txt=x.getText();if(txt==null)txt="";txt=txt.trim();if(!txt.isEmpty()){
     if(inItem&&ep!=null){if(tag.equals("title")&&ep.optString("t").isEmpty())ep.put("t",txt);
      else if(tag.equals("link")&&ep.optString("link").isEmpty())ep.put("link",txt);
      else if(tag.equals("guid")||tag.equals("id"))ep.put("guid",txt);
      else if(tag.equals("pubDate")||tag.equals("published")||tag.equals("updated"))ep.put("date",txt.length()>64?txt.substring(0,64):txt);
      else if(tag.equals("itunes:duration"))ep.put("dur",parseDur(txt));
      else if(tag.equals("description")||tag.equals("summary")||tag.equals("content:encoded")){String cur=ep.optString("desc");if(txt.length()>cur.length())ep.put("desc",txt.length()>descLimit?txt.substring(0,descLimit):txt);}}
     else{if(tag.equals("title")&&s.optString("title").isEmpty())s.put("title",txt);
      else if(tag.equals("itunes:author")&&s.optString("author").isEmpty())s.put("author",txt);
      else if((tag.equals("description")||tag.equals("summary")||tag.equals("itunes:summary"))&&txt.length()>s.optString("desc").length())s.put("desc",txt.length()>2000?txt.substring(0,2000):txt);
      else if(tag.equals("url")&&inImage)s.put("art",txt);}}}
   else if(ev==XmlPullParser.END_TAG){if((x.getName().equals("item")||x.getName().equals("entry"))&&ep!=null){
     // video detection: link / description youtube
     if(ep.optString("audio").isEmpty()&&ep.optString("guid").matches("https?://.*\\.(mp3|m4a|aac|ogg)(\\?.*)?"))ep.put("audio",ep.optString("guid"));
     try{ep.put("audio",ep.optString("audio").trim());}catch(Exception e){}
     try{JSONArray ch=ep.optJSONArray("chapters");
      if(ch!=null&&ch.length()>0){JSONArray br=new JSONArray();
       for(int ci=0;ci<ch.length();ci++){JSONArray one=ch.optJSONArray(ci);
        if(one!=null&&isAdLabel(one.optString(1))){
         JSONArray b=new JSONArray();b.put(one.optInt(0));
         int end=ci+1<ch.length()?ch.optJSONArray(ci+1).optInt(0):-1;
         b.put(end>one.optInt(0)&&end-one.optInt(0)<=600?end:-1);br.put(b);}}
       if(br.length()>0)ep.put("adBreaks",br);
       ep.remove("chapters");}}catch(Exception e){}
     String vid=ytId(ep.optString("link"));if(vid==null)vid=ytId(ep.optString("desc"));
     if(vid!=null&&ep.optString("video").isEmpty())ep.put("video","https://www.youtube.com/watch?v="+vid);
     if(eps.length()<100&&!ep.optString("t").isEmpty()&&(!ep.optString("audio").isEmpty()||!ep.optString("video").isEmpty()))eps.put(ep);
     ep=null;inItem=false;}
    if(x.getName().equals("image"))inImage=false;tag="";}
   ev=x.next();}
  if(s.optString("title").isEmpty())s.put("title",feed);s.put("eps",eps);return s;}
 String ytId(String s){if(s==null)return null;
  Matcher m=Pattern.compile("(?:youtube(?:-nocookie)?\\.com/(?:watch\\?[^\\s]*?[?&]v=|shorts/|embed/|live/|v/)|youtu\\.be/|music\\.youtube\\.com/watch\\?[^\\s]*?[?&]v=)([A-Za-z0-9_-]{6,})").matcher(s);
  if(m.find())return m.group(1);
  m=Pattern.compile("[?&]v=([A-Za-z0-9_-]{11})").matcher(s);
  return m.find()?m.group(1):null;}
 protected void onActivityResult(int req,int res,Intent data){super.onActivityResult(req,res,data);
  if(req==44&&res==RESULT_OK&&data!=null&&data.getData()!=null){try{
   OutputStream out=getContentResolver().openOutputStream(data.getData());
   out.write(backupJson().getBytes("UTF-8"));out.close();
   toast("Backup saved ✓ "+subs.length()+" podcasts + settings");}
   catch(Exception e){toast("Backup failed: "+e.getMessage());}return;}
  if(req==45&&res==RESULT_OK&&data!=null&&data.getData()!=null){Uri u=data.getData();
   ex.execute(()->{try{BufferedReader r=new BufferedReader(new InputStreamReader(
     getContentResolver().openInputStream(u),"UTF-8"));
    StringBuilder sb=new StringBuilder();String l;while((l=r.readLine())!=null)sb.append(l).append("\n");
    String text=sb.toString().trim();
    if(text.startsWith("<")){ // plain OPML file: wrap it as a backup
     JSONObject wrap=new JSONObject();wrap.put("opml",text);
     runOnUiThread(()->confirmRestore(wrap));}
    else{JSONObject root=new JSONObject(text);
     runOnUiThread(()->confirmRestore(root));}}
    catch(Exception e){toast("Couldn't read that backup: "+e.getMessage());}});return;}
  if(req==43&&res==RESULT_OK&&data!=null&&data.getData()!=null){try{
   OutputStream out=getContentResolver().openOutputStream(data.getData());
   out.write(opmlString().getBytes("UTF-8"));out.close();
   toast("Exported "+subs.length()+" podcasts ✓");}catch(Exception e){toast("Export failed: "+e.getMessage());}return;}
  if(req==42&&res==RESULT_OK&&data!=null&&data.getData()!=null){Uri u=data.getData();toast("Importing OPML…");
   ex.execute(()->{try{BufferedReader r=new BufferedReader(new InputStreamReader(getContentResolver().openInputStream(u),"UTF-8"));StringBuilder sb=new StringBuilder();String l;while((l=r.readLine())!=null)sb.append(l);
    Matcher m=Pattern.compile("xmlUrl\\s*=\\s*\"([^\"]+)\"").matcher(sb.toString());List<String> feeds=new ArrayList<>();while(m.find())feeds.add(m.group(1).replace("&amp;","&"));
    int added=0;for(String f:feeds){boolean dup=false;for(int i=0;i<subs.length();i++)if(subs.optJSONObject(i).optString("feed").equals(f))dup=true;if(dup)continue;
     try{JSONObject nf=fetchFeed(f);nf.put("added",System.currentTimeMillis());subs.put(nf);added++;save();}catch(Exception e){}}
    toast("Imported "+added+" of "+feeds.size()+" podcasts");saveNow();runOnUiThread(()->{showLibrary();ensureAutoDownloads(false);});}
    catch(Exception e){toast("Import failed: "+e.getMessage());}});}}

 void confirmRestore(JSONObject root){
  JSONArray pods=root.optJSONArray("podcasts");
  int n=pods!=null?pods.length():0;
  boolean hasSettings=root.optJSONObject("settings")!=null;
  new AlertDialog.Builder(this).setTitle("↩ Restore backup?")
   .setMessage((n>0?n+" podcasts":"Podcasts from OPML")
    +(hasSettings?" plus your settings, progress and favourites":"")
    +" will be restored.\n\nMerge keeps podcasts you already have. Replace removes current subscriptions first.")
   .setPositiveButton("Merge",(d,w)->restoreBackup(root,false))
   .setNeutralButton("Replace all",(d,w)->restoreBackup(root,true))
   .setNegativeButton("Cancel",null).show();}
 // ---------- Downloads ----------
 File dlFile(JSONObject ep){return AutoDownloads.file(this,AutoDownloads.epKey(ep));}
 boolean isDownloaded(JSONObject ep){return AutoDownloads.isDownloaded(this,ep);}
 Set<String> downloading=Collections.synchronizedSet(new HashSet<>());
 String fmtBytes(long bytes){if(bytes<1024)return bytes+" B";
  if(bytes<1024*1024)return Math.round(bytes/1024.0)+" KB";
  if(bytes<1024L*1024*1024)return String.format(Locale.UK,"%.1f MB",bytes/1048576.0);
  return String.format(Locale.UK,"%.2f GB",bytes/1073741824.0);}
 void downloadEpisode(JSONObject s,JSONObject ep){
  if(ep.optString("audio").isEmpty()){toast("No audio file for this episode");return;}
  if(AutoDownloads.onMobile(this)&&!"allow".equals(prefs().getString("mobileDownloads","never"))){
   new AlertDialog.Builder(this).setTitle("📶 Mobile data")
    .setMessage("You're on mobile data and offline downloads over mobile data are set to Never allow. Download this episode anyway?")
    .setPositiveButton("Download once",(d,w)->{AutoDownloads.allowMobileOnce=true;downloadEpisode(s,ep);})
    .setNeutralButton("Always allow",(d,w)->{prefs().edit().putString("mobileDownloads","allow").apply();downloadEpisode(s,ep);})
    .setNegativeButton("Cancel",null).show();return;}
  if(isDownloaded(ep)){toast("⬇ Already downloaded — offline ready");return;}
  String key=epKey(ep);if(!downloading.add(key)){toast("Already downloading…");return;}
  toast("Downloading for offline…");
  ex.execute(()->{boolean ok=AutoDownloads.downloadOne(this,s,ep,false);
   downloading.remove(key);reloadDownloads();
   toast(ok?"Downloaded ✓ "+ep.optString("t"):"Download failed — check connection and try again");
   runOnUiThread(this::refreshScreen);});}
 void deleteDownload(JSONObject ep){AutoDownloads.delete(this,epKey(ep));reloadDownloads();
  toast("Download removed");refreshScreen();}
 // ---------- Player ----------
 void startSvc(Intent i){try{if(Build.VERSION.SDK_INT>=26)startForegroundService(i);
   else startService(i);}catch(Throwable t){try{startService(i);}catch(Throwable t2){
   toast("Couldn't start playback — try again");}}}
 void serviceAction(String action){Intent i=new Intent(this,PlaybackService.class);i.setAction(action);
  startSvc(i);}
 void playEpisode(JSONObject s,JSONObject ep){curSub=s;curEp=ep;
  try{playCounts.put(epKey(ep),playsOfEp(ep)+1);playCounts.put("pod:"+md5(s.optString("feed")),playsOfPod(s)+1);
   played.remove(epKey(ep));save();}catch(Exception e){}
  showPlayer();
  String src;
  if(isDownloaded(ep)&&AutoDownloads.verifyMedia(dlFile(ep)))src=dlFile(ep).getPath();
  else{if(downloads.has(epKey(ep))){AutoDownloads.delete(this,epKey(ep));reloadDownloads();}
   src=ep.optString("audio");}
  if(src.isEmpty()){toast("No audio — try Watch video");return;}
  if(Build.VERSION.SDK_INT>=33&&checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS)!=android.content.pm.PackageManager.PERMISSION_GRANTED)
   requestPermissions(new String[]{android.Manifest.permission.POST_NOTIFICATIONS},7);
  boolean sharedForThis=pendingResumeSec>=0&&pendingVideoId!=null
   &&(pendingVideoId.equals(ytId(ep.optString("video")))
    ||pendingVideoId.equals(videoCache.optJSONObject(epKey(ep))==null?""
      :videoCache.optJSONObject(epKey(ep)).optString("vid")));
  int pos=sharedForThis?pendingResumeSec:progress.optInt(epKey(ep),0);
  pendingResumeSec=-1;pendingVideoId=null;
  // Slim copies only (no episode list, no description) via same-process
  // static handoff — putting the full podcast JSON in Intent extras blew
  // Android's binder limit and crashed on big feeds (300+ episodes).
  try{JSONObject slimEp=new JSONObject(),slimSub=new JSONObject();
   for(String k:new String[]{"t","audio","video","link","date","guid","art","dur"})
    if(ep.has(k))slimEp.put(k,ep.opt(k));
   for(String k:new String[]{"title","feed","art","author"})
    if(s.has(k))slimSub.put(k,s.opt(k));
   PlaybackService.pendingEp=slimEp;PlaybackService.pendingSub=slimSub;
  }catch(Exception e){PlaybackService.pendingEp=ep;PlaybackService.pendingSub=null;}
  Intent i=new Intent(this,PlaybackService.class);i.setAction(PlaybackService.ACTION_PLAY_EPISODE);
  i.putExtra("src",src);
  i.putExtra("pos",pos);i.putExtra("epKey",epKey(ep));i.putExtra("speed",speed);
  startSvc(i);
  String sd=prefs().getString("sleepDefault","off");
  if(sd.equals("end"))setSleepMs(0,true);
  else if(!sd.equals("off")){try{setSleepMs(Integer.parseInt(sd)*60000L,false);}catch(Exception e){}}
  tick();}
 void applySpeed(){Intent i=new Intent(this,PlaybackService.class);i.setAction(PlaybackService.ACTION_SPEED);i.putExtra("speed",speed);
  startSvc(i);}
 void togglePlay(){if(PlaybackService.player()==null&&curEp==null)return;serviceAction(PlaybackService.ACTION_TOGGLE);h.postDelayed(this::syncPlayer,150);}
 void seekAbs(int sec){Intent si=new Intent(this,PlaybackService.class);si.setAction(PlaybackService.ACTION_SEEK);si.putExtra("posMs",sec*1000);startSvc(si);}
 void seekByMs(int d){serviceAction(d<0?PlaybackService.ACTION_REWIND:PlaybackService.ACTION_FORWARD);h.postDelayed(this::syncPlayer,150);}
 void saveProgress(){mp=PlaybackService.player();if(mp!=null&&curEp!=null)try{int sec=mp.getCurrentPosition()/1000;
   progress.put(epKey(curEp),sec);save();}catch(Exception e){}}
 String fmt(int sec){int hh=sec/3600,mm=(sec%3600)/60,ss=sec%60;return hh>0?String.format("%d:%02d:%02d",hh,mm,ss):String.format("%d:%02d",mm,ss);}
 void showPlayer(){screen="player";hydrateEpisode(curEp);if(curEp==null){toast("Pick an episode first");return;}clear();
  TextView np=titleTv("▶ NOW PLAYING",13,ACCENT,true,1);np.setGravity(Gravity.CENTER);np.setLetterSpacing(0.15f);content.addView(np);
  boolean sideBySide=medium()||expanded()||(landscape()&&heightDp()<500);
  LinearLayout playerBox=new LinearLayout(this);
  playerBox.setOrientation(sideBySide?LinearLayout.HORIZONTAL:LinearLayout.VERTICAL);
  playerBox.setGravity(sideBySide?Gravity.CENTER_VERTICAL:Gravity.CENTER_HORIZONTAL);
  content.addView(playerBox);
  // Large player shows the podcast artwork alone (the app logo + podcast
  // logo side-by-side pairing lives in the mini-player at the bottom).
  LinearLayout artRow=new LinearLayout(this);artRow.setOrientation(LinearLayout.HORIZONTAL);
  artRow.setGravity(Gravity.CENTER);
  int artSz=sideBySide?Math.min(320,Math.max(180,heightDp()-240))
    :tiny()?200:compact()?Math.min(240,widthDp()-72):280;
  ImageView iv=new ImageView(this);iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
  roundedArt(iv,20);iv.setElevation(dp(8));artInto(iv,artOf(curEp,curSub),420);
  LinearLayout.LayoutParams ip=new LinearLayout.LayoutParams(dp(artSz),dp(artSz));
  ip.setMargins(0,dp(14),0,dp(16));artRow.addView(iv,ip);
  playerBox.addView(artRow);
  LinearLayout pcol=new LinearLayout(this);pcol.setOrientation(LinearLayout.VERTICAL);
  playerBox.addView(pcol,sideBySide?new LinearLayout.LayoutParams(0,-2,1):new LinearLayout.LayoutParams(-1,-2));
  nowTitle=titleTv(curEp.optString("t"),tiny()?17:20,TXT,true,2);nowTitle.setGravity(sideBySide?Gravity.START:Gravity.CENTER);pcol.addView(nowTitle);
  nowSub=titleTv(curSub.optString("title")+(isDownloaded(curEp)?"  •  ⬇ Offline":""),13,ACCENT,true,1);nowSub.setGravity(sideBySide?Gravity.START:Gravity.CENTER);pcol.addView(nowSub);
  seek=new SeekBar(this);seek.setProgressTintList(android.content.res.ColorStateList.valueOf(ACCENT));seek.setThumbTintList(android.content.res.ColorStateList.valueOf(ACCENT));seek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){
   public void onProgressChanged(SeekBar sb,int p,boolean u){if(u&&mp!=null)timeLab.setText(fmt(p)+" / "+fmt(mp.getDuration()/1000));}
   public void onStartTrackingTouch(SeekBar sb){seeking=true;}
   public void onStopTrackingTouch(SeekBar sb){seeking=false;Intent si=new Intent(MainActivity.this,PlaybackService.class);si.setAction(PlaybackService.ACTION_SEEK);si.putExtra("posMs",sb.getProgress()*1000);startSvc(si);}});
  pcol.addView(seek,lp(-1,-2,dp(8)));
  timeLab=tv("0:00 / 0:00",12,MUT,false);timeLab.setGravity(Gravity.CENTER);pcol.addView(timeLab);
  LinearLayout ctr=new LinearLayout(this);ctr.setGravity(Gravity.CENTER);ctr.setPadding(0,dp(10),0,dp(10));
  Button back=btn("-10s",CARD2);back.setTextSize(16);back.setOnClickListener(v->seekByMs(-10000));ctr.addView(back,lp(dp(tiny()?62:76),dp(tiny()?54:64),dp(4)));
  playBtn=btn("▶",ACCENT);playBtn.setTextSize(28);playBtn.setOnClickListener(v->togglePlay());ctr.addView(playBtn,lp(dp(tiny()?80:96),dp(tiny()?60:72),dp(4)));
  Button fwd=btn("+30s",CARD2);fwd.setTextSize(16);fwd.setOnClickListener(v->seekByMs(30000));ctr.addView(fwd,lp(dp(tiny()?62:76),dp(tiny()?54:64),dp(4)));
  speedBtn=btn(speed+"×",CARD2);speedBtn.setOnClickListener(v->{speed=speed>=2?0.75f:speed+0.25f;speedBtn.setText(speed+"×");prefs().edit().putFloat("defaultSpeed",speed).apply();applySpeed();});ctr.addView(speedBtn,lp(-2,-2,dp(4)));
  pcol.addView(ctr);
  TextView statusLab=titleTv("",12,ACCENT,true,1);statusLab.setGravity(Gravity.CENTER);
  statusLab.setTag("playerStatus");pcol.addView(statusLab);
  LinearLayout tools=new LinearLayout(this);tools.setGravity(Gravity.CENTER);tools.setPadding(0,dp(4),0,dp(4));
  String sleepLab=PlaybackService.sleepLabel();
  Button sleepB=btn("⏰ Sleep",CARD2);sleepB.setTextSize(12);
  sleepB.setOnClickListener(v->sleepTimerDialog());tools.addView(sleepB,lp(-2,-2,dp(3)));
  boolean fav=favourites.optBoolean(epKey(curEp));
  Button favB=btn(fav?"★ Favourite":"☆ Favourite",fav?ACCENT:CARD2);favB.setTextSize(12);
  favB.setOnClickListener(v->{try{if(fav)favourites.remove(epKey(curEp));else favourites.put(epKey(curEp),true);}catch(Exception e){}save();showPlayer();});
  tools.addView(favB,lp(-2,-2,dp(3)));
  Button queueB=btn("⏭ Queue"+(queue.length()>0?" ("+queue.length()+")":""),CARD2);queueB.setTextSize(12);
  queueB.setOnClickListener(v->showQueue());tools.addView(queueB,lp(-2,-2,dp(3)));
  Button shareB=btn("⬆ Share",CARD2);shareB.setTextSize(12);
  shareB.setOnClickListener(v->sharePod(curSub,curEp));tools.addView(shareB,lp(-2,-2,dp(3)));
  pcol.addView(tools);
  // Core handoff must be visible without scrolling: prominent button
  // directly under playback controls/tools, before episode navigation.
  if(!curEp.optString("nativeVideo").isEmpty()){
   Button nativeB=btn("🎬 Watch native video (from RSS) →",ACCENT);
   nativeB.setTextSize(15);nativeB.setOnClickListener(v->playNativeVideo(curSub,curEp));
   pcol.addView(nativeB,lp(-1,dp(54),dp(6)));}
  if(!curEp.optString("video").isEmpty()){
   Button watchNow=btn("▶ Continue on YouTube / YouTube Music →",ACCENT);
   watchNow.setTextSize(15);watchNow.setOnClickListener(v->watchVideo(curSub,curEp));
   pcol.addView(watchNow,lp(-1,dp(54),dp(6)));}
  else{
   Button findNow=btn("▶ Find video version on YouTube",CARD2);
   findNow.setOnClickListener(v->watchVideo(curSub,curEp));
   pcol.addView(findNow,lp(-1,dp(50),dp(6)));}
  LinearLayout syncRow=new LinearLayout(this);syncRow.setGravity(Gravity.CENTER);
  syncRow.addView(tv("Sync offset ",12,MUT,false));
  Button minus=btn("-30s",CARD2);minus.setTextSize(12);
  Button plus=btn("+30s",CARD2);plus.setTextSize(12);
  View.OnClickListener nudge=v->{try{JSONObject l=channelCache.optJSONObject(md5(curSub.optString("feed")));
   if(l==null)l=new JSONObject();int cur=l.optInt("syncOffsetSec",0)+(v==plus?-30:30);
   l.put("syncOffsetSec",cur);channelCache.put(md5(curSub.optString("feed")),l);save();
   toast("Sync offset "+cur+"s saved for this podcast");showPlayer();}catch(Exception e){}};
  minus.setOnClickListener(nudge);plus.setOnClickListener(nudge);
  syncRow.addView(minus,lp(-2,-2,dp(3)));syncRow.addView(plus,lp(-2,-2,dp(3)));
  pcol.addView(syncRow,lp(-1,-2,dp(4)));
  // Previous / next episode in this podcast
  JSONArray epsArr=curSub==null?null:curSub.optJSONArray("eps");int curIdx=-1;
  if(epsArr!=null)for(int j=0;j<epsArr.length();j++)
   if(epKey(epsArr.optJSONObject(j)).equals(epKey(curEp)))curIdx=j;
  if(epsArr!=null&&curIdx>=0&&(curIdx>0||curIdx<epsArr.length()-1)){
   LinearLayout nav=new LinearLayout(this);nav.setGravity(Gravity.CENTER);
   if(curIdx<epsArr.length()-1){JSONObject older=epsArr.optJSONObject(curIdx+1);
    Button prev=btn("⏮ Older episode",CARD2);prev.setTextSize(12);
    prev.setOnClickListener(v->playEpisode(curSub,older));nav.addView(prev,lp(-2,-2,dp(3)));}
   if(curIdx>0){JSONObject newer=epsArr.optJSONObject(curIdx-1);
    Button next=btn("Newer episode ⏭",CARD2);next.setTextSize(12);
    next.setOnClickListener(v->playEpisode(curSub,newer));nav.addView(next,lp(-2,-2,dp(3)));}
   pcol.addView(nav);}
  if(!curEp.optString("video").isEmpty()){LinearLayout c=card(true);c.addView(tv("▶ Video version available",16,ACCENT,true));
   c.addView(tv("Continue watching at "+fmt(videoSecFor(curSub,curEp,currentSec()))+" — synced"+advertNote(curSub,curEp,currentSec())+".",13,MUT,false));
   c.addView(tv(matchingDetail(curSub,curEp),12,MUT,false));
   Button wrong=btn(curEp.optString("video").isEmpty()?"▶ Find video":"▶ Wrong video? Change match",CARD2);wrong.setTextSize(12);
   wrong.setOnClickListener(v->changeMatch(curSub,curEp));c.addView(wrong,lp(-1,-2,dp(4)));}
  Button dlb=btn(isDownloaded(curEp)?"⬇ Downloaded (offline ready)":"⬇ Download for offline",CARD2);dlb.setOnClickListener(v->downloadEpisode(curSub,curEp));content.addView(dlb,lp(-1,-2,dp(4)));
  String desc=cleanDesc(curEp.optString("desc"));
  if(!desc.isEmpty()){LinearLayout dc=card(true);
   dc.addView(tv("Episode description",16,TXT,true));
   TextView d=tv(desc,13,MUT,false);d.setMaxLines(6);
   d.setEllipsize(TextUtils.TruncateAt.END);d.setPadding(0,dp(6),0,0);dc.addView(d);
   if(desc.length()>420){Button moreD=btn("Read more",CARD2);moreD.setTextSize(12);
    moreD.setOnClickListener(v->{boolean expanded=d.getMaxLines()==Integer.MAX_VALUE;
     d.setMaxLines(expanded?6:Integer.MAX_VALUE);
     moreD.setText(expanded?"Read more":"Show less");});
    dc.addView(moreD,lp(-2,-2,dp(4)));}}
  Button detailsB=btn("ℹ️ Episode details & matching",CARD2);
  detailsB.setOnClickListener(v->episodeDetail(curSub,curEp));
  content.addView(detailsB,lp(-1,-2,dp(4)));
  syncPlayer();tick();}
 int currentSec(){mp=PlaybackService.player();try{return mp!=null?mp.getCurrentPosition()/1000:progress.optInt(epKey(curEp),0);}catch(Exception e){return 0;}}
 void syncPlayer(){mp=PlaybackService.player();
  if(PlaybackService.episode()!=null){JSONObject se=PlaybackService.episode();
   if(curEp==null||!epKey(se).equals(epKey(curEp)))curEp=se;
   if(curSub==null||curSub.optJSONArray("eps")==null)curSub=PlaybackService.podcast();}
  boolean playingNow=PlaybackService.isPlaying();
  if(playBtn!=null)playBtn.setText(playingNow?"❚❚":"▶");
  if(miniPlay!=null)miniPlay.setText(playingNow?"❚❚":"▶");
  if(curEp==null||"player".equals(screen)){if(mini!=null)mini.setVisibility(View.GONE);return;}mini.setVisibility(View.VISIBLE);
  String mt=curEp.optString("t");if(!mt.equals(lastMiniTitle)){lastMiniTitle=mt;miniTitle.setText(mt);
   miniSub.setText(curSub==null?"":curSub.optString("title"));}
  String ma=artOf(curEp,curSub);
  if(miniArt!=null&&!ma.equals(lastMiniArt)){lastMiniArt=ma;artInto(miniArt,ma);}
  boolean playing=false;try{playing=mp!=null&&mp.isPlaying();}catch(Exception e){}
  miniPlay.setText(playing?"❚❚":"▶");if(playBtn!=null)playBtn.setText(playing?"❚❚":"▶");}
 Runnable tickRunnable=null;
 void tick(){if(tickRunnable!=null)h.removeCallbacks(tickRunnable); // was removeCallbacksAndMessages: killed sleep timer
  tickRunnable=new Runnable(){public void run(){
   mp=PlaybackService.player();
   try{if(mp!=null&&seek!=null&&!seeking){int dur=mp.getDuration()/1000,pos=mp.getCurrentPosition()/1000;seek.setMax(Math.max(dur,1));seek.setProgress(pos);
    if(timeLab!=null)timeLab.setText(fmt(pos)+" / "+fmt(dur)+(dur>pos?"  •  "+fmt(dur-pos)+" left":""));
    if(mp.isPlaying()&&pos%5==0)saveProgress();}}catch(Exception e){}
   try{View rootV=getWindow().getDecorView();TextView st=rootV.findViewWithTag("playerStatus");
    if(st!=null){String lab=!PlaybackService.lastError.isEmpty()?PlaybackService.lastError
      :!PlaybackService.status.isEmpty()?PlaybackService.status:PlaybackService.sleepLabel();
     if(!lab.equals(st.getText().toString()))st.setText(lab);}
    if(!PlaybackService.lastError.isEmpty()&&!PlaybackService.lastError.equals(lastErrShown)){
     lastErrShown=PlaybackService.lastError;toast(PlaybackService.lastError);}}catch(Exception e){}
   syncPlayer();h.postDelayed(this,1000);}};h.postDelayed(tickRunnable,1000);}
 // ---------- Video handoff ----------
 void pauseIfPlaying(){try{mp=PlaybackService.player();if(mp!=null&&mp.isPlaying()){saveProgress();serviceAction(PlaybackService.ACTION_TOGGLE);}}catch(Exception e){}}
 // Picker ranking: what a human would weigh looking at the list — right
 // channel first, then upload timing, then a length that fits (allowing
 // for RSS adverts), then title/description similarity. Clips, trailers
 // and same-day shorts are pushed down even if search ranked them highly.
 double pickerScore(JSONObject s,JSONObject ep,JSONObject c){
  double chan=c.optDouble("chanScore",channelScore(s,c));
  double date=c.optDouble("dateScore",-1),dur=c.optDouble("durScore",-1);
  double title=c.optDouble("titleSim",0);
  double score=0.34*chan+0.26*Math.max(0,date)+0.22*Math.max(0,dur)+0.18*title+c.optDouble("txBoost");
  String ct=norm(c.optString("title"));
  int rss=episodeDuration(s,ep),vd=c.optInt("dur");
  if(rss>600&&vd>0&&vd<rss*0.35)score-=0.35;          // clip/short, not the episode
  if(ct.contains("trailer")||ct.contains(" clip")||ct.contains("highlights"))score-=0.25;
  if(chan<=0.1)score-=0.2;                            // different channel entirely
  if(date>=0&&date<0.25)score-=0.15;                  // weeks away from release
  return score;}
 String pickerReasons(JSONObject s,JSONObject ep,JSONObject c){
  List<String> r=new ArrayList<>();
  double chan=c.optDouble("chanScore",0),date=c.optDouble("dateScore",-1),
         dur=c.optDouble("durScore",-1),title=c.optDouble("titleSim",0);
  if(chan>=0.95)r.add("✓ right channel");
  else if(chan>=0.5)r.add("likely channel");
  if(date>=0.9)r.add("✓ uploaded at release time");
  else if(date>=0.7)r.add("uploaded close to release");
  int rss=episodeDuration(s,ep),vd=c.optInt("dur");
  if(dur>=0.7)r.add("✓ length fits");
  else if(rss>600&&vd>0&&vd<rss*0.35)r.add("⚠ much shorter — likely a clip");
  if(c.optBoolean("closestUpload"))r.add("closest upload on this channel");
  if(c.optDouble("txScore")>=0.55)r.add("✓ transcript matches episode");
  else if(c.optDouble("txScore")>=0.3)r.add("transcript partly matches");
  if(title>=0.6)r.add("✓ title matches");
  else if(title>=0.3)r.add("title partly matches");
  return String.join("  •  ",r);}
 void linkChannelDialog(JSONObject s,JSONObject ep,int sec){
  h.postDelayed(()->linkChannelDialogNow(s,ep,sec),350);}
 void linkChannelDialogNow(JSONObject s,JSONObject ep,int sec){
  EditText in=new EditText(this);in.setFocusable(true);in.setFocusableInTouchMode(true);in.setHint("Paste YouTube channel / @handle / video URL");
  new AlertDialog.Builder(this).setTitle("Link YouTube Channel / Paste URL").setView(in)
   .setPositiveButton("Link", (d,w)->{String u=in.getText().toString().trim();
    ex.execute(()->{try{String vid=ytId(u);
      if(vid!=null){JSONObject c=new JSONObject();c.put("vid",vid);ytVideoDetails(c);
       runOnUiThread(()->{rememberMatch(s,ep,c,true);openVideoDirect(s,ep,sec);});return;}
      Matcher plm=Pattern.compile("list=(PL[A-Za-z0-9_-]+)").matcher(u);
      if(plm.find()){String xml=httpGet("https://www.youtube.com/feeds/videos.xml?playlist_id="+plm.group(1));
       List<JSONObject> cands=new ArrayList<>();
       for(String entry:xml.split("<entry>")){Matcher vm=Pattern.compile("<yt:videoId>([A-Za-z0-9_-]{11})</yt:videoId>").matcher(entry);
        if(!vm.find())continue;JSONObject c=new JSONObject();c.put("vid",vm.group(1));
        Matcher tm=Pattern.compile("<title>(.*?)</title>",Pattern.DOTALL).matcher(entry);
        if(tm.find())c.put("title",tm.group(1));c.put("channel",s.optString("title"));cands.add(c);}
       runOnUiThread(()->fallbackSearch(s,ep,sec,cands));return;}
      Matcher cm=Pattern.compile("channel/(UC[A-Za-z0-9_-]{22})").matcher(u);
      String cid=cm.find()?cm.group(1):null;
      if(cid==null){Matcher hm=Pattern.compile("@([A-Za-z0-9_.-]+)").matcher(u);
       if(hm.find()){String page=ytFetch("https://www.youtube.com/@"+hm.group(1)+"?hl=en&gl=GB",null);
        Matcher bm=Pattern.compile("\"channelId\":\"(UC[A-Za-z0-9_-]{22})\"").matcher(page);
        if(bm.find())cid=bm.group(1);}}
      if(cid!=null){learnChannel(s,s.optString("title"),cid);
       List<JSONObject> cands=new ArrayList<>();findVideo(s,ep,true,true,cands);
       runOnUiThread(()->fallbackSearch(s,ep,sec,cands));}
      else runOnUiThread(()->toast("Could not resolve that YouTube link"));}
     catch(Exception e){runOnUiThread(()->toast("Link failed: "+e.getMessage()));}});})
   .setNegativeButton("Cancel",null).show();
  in.postDelayed(()->{in.requestFocus();try{android.view.inputmethod.InputMethodManager imm=(android.view.inputmethod.InputMethodManager)getSystemService(INPUT_METHOD_SERVICE);imm.showSoftInput(in,android.view.inputmethod.InputMethodManager.SHOW_IMPLICIT);}catch(Exception e){}},200);}
 void fallbackSearch(JSONObject s,JSONObject ep,int sec,List<JSONObject> found){
   // Candidates are per-request, never shared: background auto-scanning
   // used to overwrite one global list, so the picker showed another
   // podcast's videos (with that podcast's scores/reasons) no matter
   // which episode was tapped. Re-score against THIS episode as a
   // belt-and-braces guard so reasons can never be stale either.
   final List<JSONObject> cands=new ArrayList<>();
   if(found!=null){
    String epTitle=cleanEpTitle(s,ep);
    Set<String> epTok=tokens(epTitle);epTok.removeAll(tokens(s.optString("title")));
    if(epTok.size()<3)epTok=tokens(ep.optString("t"));
    for(JSONObject c:found)if(scoreCandidate(s,ep,epTitle,epTok,c)>=0)cands.add(c);
    // Never an empty box unless truly nothing was found.
    if(cands.isEmpty())cands.addAll(found);
    Collections.sort(cands,(a,b)->Integer.compare(b.optInt("matchPoints"),a.optInt("matchPoints")));while(cands.size()>5)cands.remove(cands.size()-1);}
   if(!cands.isEmpty()){
    ScrollView sv=new ScrollView(this);
    LinearLayout box=new LinearLayout(this);box.setOrientation(LinearLayout.VERTICAL);
    box.setPadding(dp(16),dp(10),dp(16),dp(48));sv.addView(box);sv.setLayoutParams(new LinearLayout.LayoutParams(-1,dp(520)));
    box.addView(titleTv(s.optString("title")+" — "+ep.optString("t"),13,ACCENT,true,2));
    box.addView(tv("Tap the right video — or \"None of these\" to search YouTube yourself. Your place ("+fmt(sec)
      +") is carried across, adjusted for adverts, and the match is remembered.",
      13,MUT,false));
    final AlertDialog[] dlg=new AlertDialog[1];
    for(int i=0;i<cands.size();i++){final JSONObject c=cands.get(i);final int idx=i;
     LinearLayout row=new LinearLayout(this);row.setOrientation(LinearLayout.HORIZONTAL);
     row.setBackground(round(idx==0?CARD2:CARD,16));
     row.setPadding(dp(10),dp(10),dp(10),dp(10));row.setGravity(Gravity.CENTER_VERTICAL);
     ImageView thumb=new ImageView(this);thumb.setScaleType(ImageView.ScaleType.CENTER_CROP);
     roundedArt(thumb,10);
     artInto(thumb,"https://i.ytimg.com/vi/"+c.optString("vid")+"/hqdefault.jpg",120);
     row.addView(thumb,lp(dp(96),dp(54),0));
     LinearLayout tx=new LinearLayout(this);tx.setOrientation(LinearLayout.VERTICAL);
     tx.setPadding(dp(12),0,0,0);
     if(idx==0&&c.optInt("matchPoints")>=60)tx.addView(titleTv("★ BEST GUESS",10,ACCENT,true,1));
     TextView t=tv(c.optString("title"),14,TXT,true);
     t.setMaxLines(2);t.setEllipsize(TextUtils.TruncateAt.END);tx.addView(t);
     int rss=episodeDuration(s,ep),vd=c.optInt("dur");
     String meta=c.optString("channel")
       +(c.optString("publishedText").isEmpty()?"":"  •  "+c.optString("publishedText"))
       +(vd>0?"  •  "+fmt(vd):"")
       +(rss>0&&vd>0?"  •  audio "+(rss>=vd?fmt(rss-vd)+" longer":fmt(vd-rss)+" shorter"):"");
     long epMsP=parseDate(ep.optString("date")),pubP=c.optLong("publishedMs");
     String diffs=(c.optInt("matchPoints")>0?c.optInt("matchPoints")+" pts":"")
       +(epMsP>0&&pubP>0?"  •  "+(pubP>=epMsP?"+":"-")+Math.round(Math.abs(pubP-epMsP)/86400000.0)+" day":"")
       +(rss>0&&vd>0?"  •  "+(vd>=rss?"+":"-")+fmt(Math.abs(vd-rss)):"");
     tx.addView(titleTv(meta,11,MUT,false,2));
     if(!diffs.isEmpty())tx.addView(titleTv(diffs,11,ACCENT,true,1));
     String why=pickerReasons(s,ep,c);
     if(!why.isEmpty())tx.addView(titleTv(why,11,ACCENT,true,2));
     Button useB=btn(idx==0&&c.optInt("matchPoints")>=60?"★ Watch & Link":"Watch & Link",idx==0?ACCENT:CARD2);
     useB.setTextSize(12);tx.addView(useB,lp(-1,dp(42),dp(4)));
     row.addView(tx,new LinearLayout.LayoutParams(0,-2,1));
     row.setClickable(true);row.setFocusable(true);
     thumb.setClickable(false);tx.setClickable(false);
     View.OnClickListener pick=v->{
       if(dlg[0]!=null)dlg[0].dismiss();
       if(c.optInt("dur")==0){toast("Matching…");
        ex.execute(()->{ytVideoDetails(c);runOnUiThread(()->{
          rememberMatch(s,ep,c,true);
          toast("✓ Remembered — opening at "+fmt(videoSecFor(s,ep,sec)));
          openVideoDirect(s,ep,sec,c.optString("vid"));});});}
       else{rememberMatch(s,ep,c,true);
        toast("✓ Remembered — opening at "+fmt(videoSecFor(s,ep,sec)));
        openVideoDirect(s,ep,sec,c.optString("vid"));}};
     useB.setOnClickListener(pick);
     row.setOnClickListener(v->{
       if(dlg[0]!=null)dlg[0].dismiss();
       // Guarantee the timestamp: enrich length first if unknown (so the
       // advert offset is learned), remember, then open at your place.
       if(c.optInt("dur")==0){toast("Matching…");
        ex.execute(()->{ytVideoDetails(c);runOnUiThread(()->{
          rememberMatch(s,ep,c,true);
          toast("✓ Remembered — opening at "+fmt(videoSecFor(s,ep,sec)));
          openVideoDirect(s,ep,sec,c.optString("vid"));});});}
       else{rememberMatch(s,ep,c,true);
        toast("✓ Remembered — opening at "+fmt(videoSecFor(s,ep,sec)));
        openVideoDirect(s,ep,sec,c.optString("vid"));}});
     LinearLayout.LayoutParams rp=new LinearLayout.LayoutParams(-1,-2);
     rp.setMargins(0,dp(6),0,0);box.addView(row,rp);}
    dlg[0]=new AlertDialog.Builder(this).setTitle("▶ Which is the video?")
     .setView(sv)
     .setPositiveButton("None of these — YouTube",(d,w)->fallbackSearch(s,ep,sec,null))
     .setNeutralButton("Link Channel",(d,w)->linkChannelDialog(s,ep,sec))
     .setNegativeButton("Cancel",null).create();
    dlg[0].show();
    for(int which:new int[]{AlertDialog.BUTTON_POSITIVE,AlertDialog.BUTTON_NEUTRAL,AlertDialog.BUTTON_NEGATIVE}){
     Button db=dlg[0].getButton(which);if(db!=null)db.setTextColor(ACCENT);}
    return;}
   String q=Uri.encode(s.optString("title")+" "+cleanEpTitle(s,ep));
   String enQ=episodeNumber(ep.optString("t"));
   String smartQ=Uri.encode(s.optString("title")+" "+(enQ.isEmpty()?guestPart(cleanEpTitle(s,ep)):enQ));
   new AlertDialog.Builder(this).setTitle("Find video version").setMessage("No suggestions yet. Link the show's YouTube channel once, or search YouTube. Your timestamp is "+fmt(sec)+" — scrub to it when the video opens.")
    .setPositiveButton("Search YouTube",(d,w)->openUrl("https://www.youtube.com/results?search_query="+smartQ))
    .setNeutralButton("Link Channel",(d,w)->linkChannelDialog(s,ep,sec))
    .setNegativeButton("Cancel",null).show();}
 int adOffsetSec(JSONObject s,JSONObject ep){
  JSONObject hit=videoCache.optJSONObject(epKey(ep));
  if(hit!=null&&hit.has("offsetSec"))return hit.optInt("offsetSec");
  JSONObject learned=channelCache.optJSONObject(md5(s.optString("feed")));
  return learned==null?0:learned.optInt("offsetSec",0);}
 // ---------- Advert detection (advanced, experimental, on by default) ----------
 // RSS audio often has adverts dynamically inserted that the YouTube video
 // does not, so the same moment sits later in the audio. Signals used, in
 // order of confidence: (1) RSS chapter markers labelled advert/sponsor,
 // (2) timestamped advert lines in the episode notes, (3) a known
 // dynamic-advert-insertion host in the audio URL, (4) the podcast's
 // learned audio-minus-video length. Explicit breaks are subtracted at
 // their real position; otherwise the learned offset is spread across the
 // episode (pre-roll, mid-rolls, post-roll) instead of assuming it all
 // lands evenly. Toggle in Settings → Advanced; off = simple proportional
 // learned-offset adjustment only.
 boolean advAdDetect(){return prefs().getBoolean("advAdDetect",true);}
 int parseClock(String t){if(t==null)return -1;t=t.trim();
  try{if(t.matches("\\d+(\\.\\d+)?"))return (int)Math.round(Double.parseDouble(t));
   String[] parts=t.split(":");if(parts.length<2||parts.length>3)return -1;
   int sec=0;for(String x:parts)sec=sec*60+(int)Math.round(Double.parseDouble(x.trim()));
   return sec;}catch(Exception e){return -1;}}
 boolean isAdLabel(String t){String n=norm(t);
  return n.contains("advert")||n.contains("sponsor")||n.contains("ad break")
   ||n.equals("ad")||n.startsWith("ad ")||n.contains("commercial break")
   ||n.contains("brought to you by")||n.contains("promo code");}
 boolean daiHost(JSONObject ep){String u=ep.optString("audio").toLowerCase(Locale.UK);
  String[] hosts={"megaphone","art19","podtrac","chtbl","chartable","omnycontent",
   "acast.com","simplecast","libsyn","buzzsprout","podbean","spreaker","audioboom",
   "dynamic","dai.","adswizz","tritondigital","soundcloud"};
  for(String hh:hosts)if(u.contains(hh))return true;return false;}
 // Advert breaks as [startSec,endSec] pairs (end -1 = unknown length).
 List<int[]> adBreaks(JSONObject ep){
  List<int[]> out=new ArrayList<>();
  JSONArray stored=ep.optJSONArray("adBreaks");
  if(stored!=null)for(int i=0;i<stored.length();i++){JSONArray b=stored.optJSONArray(i);
   if(b!=null&&b.length()>=1)out.add(new int[]{b.optInt(0),b.length()>1?b.optInt(1,-1):-1});}
  // Timestamped advert lines in the notes: "12:34 Ad break", "(1:02:10) Sponsor".
  String desc=cleanDesc(ep.optString("desc"));
  if(!desc.isEmpty()){
   List<int[]> stamps=new ArrayList<>();List<Boolean> adLine=new ArrayList<>();
   for(String line:desc.split("\n")){
    Matcher m=Pattern.compile("^\\s*[\\[(]?((?:\\d{1,2}:)?\\d{1,2}:\\d{2})[\\])]?\\s*[-–—:.)]*\\s*(.*)$").matcher(line);
    if(m.find()){int at=parseClock(m.group(1));
     if(at>=0){stamps.add(new int[]{at,-1});adLine.add(isAdLabel(m.group(2)));}}}
   for(int i=0;i<stamps.size();i++)if(adLine.get(i)){
    int start=stamps.get(i)[0];
    int end=i+1<stamps.size()?stamps.get(i+1)[0]:-1;
    if(end>start&&end-start>300)end=start+120; // notes gap != advert length
    out.add(new int[]{start,end});}}
  Collections.sort(out,(a,b)->Integer.compare(a[0],b[0]));
  // Dedupe near-identical starts (chapter + notes describing the same break).
  List<int[]> dedup=new ArrayList<>();
  for(int[] b:out){boolean dup=false;
   for(int[] d:dedup)if(Math.abs(d[0]-b[0])<=20){dup=true;
     if(d[1]<0&&b[1]>d[0])d[1]=b[1];break;}
   if(!dup)dedup.add(new int[]{b[0],b[1]});}
  return dedup;}
 int explicitAdSecBefore(List<int[]> breaks,int audioSec,int totalOffset){
  int sum=0;
  for(int[] b:breaks){int start=b[0];if(start>=audioSec)break;
   int len=b[1]>start?Math.min(b[1]-start,300):60; // unknown: typical 60s break
   if(audioSec<start+len)sum+=audioSec-start;      // inside the break itself
   else sum+=len;}
  if(totalOffset>0)sum=Math.min(sum,totalOffset+120);
  return Math.min(sum,900);}
 String advertNote(JSONObject s,JSONObject ep,int audioSec){
  int adj=audioSec-videoSecFor(s,ep,audioSec);
  if(adj<=5)return "";
  List<int[]> breaks=advAdDetect()?adBreaks(ep):new ArrayList<>();
  if(!breaks.isEmpty())
   return ", allowing for "+breaks.size()+" detected advert break"
     +(breaks.size()==1?"":"s")+" ("+fmt(adj)+" before this point)";
  return ", adjusted for about "+fmt(adj)+" of adverts in the audio version";}
 int videoSecFor(JSONObject s,JSONObject ep,int audioSec){
  JSONObject lo=channelCache.optJSONObject(md5(s.optString("feed")));
  int syncOff=lo==null?0:lo.optInt("syncOffsetSec",0);
  if(audioSec<=0)return Math.max(0,audioSec-syncOff);
  // Tier1 chapter alignment: RSS chapters vs YouTube description chapters
  try{JSONObject hitC=videoCache.optJSONObject(epKey(ep));
   String ytDesc=hitC==null?"":hitC.optString("desc");
   JSONArray chs=ep.optJSONArray("chapters");
   if(chs!=null&&!ytDesc.isEmpty()){
    java.util.Map<String,Integer> ytCh=new HashMap<>();
    Matcher cm=Pattern.compile("(?m)^\\s*(?:\\d+:)?(\\d{1,2}):(\\d{2})\\s+(.{3,60})$").matcher(ytDesc);
    while(cm.find())ytCh.put(norm(cm.group(3)),Integer.parseInt(cm.group(1))*60+Integer.parseInt(cm.group(2)));
    int bestRss=-1,bestYt=-1;
    for(int i=0;i<chs.length();i++){JSONArray one=chs.optJSONArray(i);if(one==null)continue;
     int start=one.optInt(0);String title=norm(one.optString(1));
     if(start<=audioSec&&start>=bestRss){for(java.util.Map.Entry<String,Integer> e:ytCh.entrySet()){
      if(containment(tokens(title),tokens(e.getKey()))>=0.5){bestRss=start;bestYt=e.getValue();}}}}
    if(bestRss>=0&&bestYt>=0)return Math.max(0,bestYt+(audioSec-bestRss)-syncOff);}}catch(Exception e){}
  int off=adOffsetSec(s,ep);
  if(!advAdDetect()){
   if(off==0)return audioSec;
   int dur0=ep.optInt("dur");
   double frac0=dur0>0?Math.min(1.0,(double)audioSec/dur0)
     :(audioSec>600?1.0:audioSec/600.0);
   return Math.max(0,audioSec-(int)Math.round(off*frac0));}
  List<int[]> breaks=adBreaks(ep);
  int explicit=explicitAdSecBefore(breaks,audioSec,off);
  if(explicit>0){
   // Real break positions beat any estimate; top up with a share of any
   // remaining learned offset the explicit breaks don't explain.
   int rest=Math.max(0,off-explicit);
   int dur=ep.optInt("dur");
   double frac=dur>0?Math.min(1.0,(double)audioSec/dur):0.5;
   return Math.max(0,audioSec-explicit-(int)Math.round(rest*frac*0.5));}
  if(off<=0)return audioSec;
  // No explicit markers: spread the learned offset where adverts actually
  // sit — a pre-roll in the first minutes, mid-rolls through the body,
  // the rest near the end — rather than evenly across every second.
  int dur=ep.optInt("dur");
  double frac=dur>0?Math.min(1.0,(double)audioSec/dur)
    :(audioSec>1800?1.0:audioSec/1800.0);
  double spread;
  if(frac<=0.05)spread=0.25*(frac/0.05);
  else if(frac<=0.65)spread=0.25+0.55*((frac-0.05)/0.60);
  else spread=0.80+0.20*((frac-0.65)/0.35);
  if(daiHost(ep))spread=Math.min(1.0,spread*1.05);
  return Math.max(0,audioSec-(int)Math.round(off*Math.min(1.0,spread)));}
 int audioSecFor(JSONObject s,JSONObject ep,int videoSec){
  if(videoSec<=0)return videoSec;
  // Invert videoSecFor by search — it is monotonic, so this stays exact
  // whatever advert model produced it.
  int lo=videoSec,hi=videoSec+1200;
  for(int i=0;i<24;i++){int mid=(lo+hi)/2;
   if(videoSecFor(s,ep,mid)<videoSec)lo=mid+1;else hi=mid;}
  return lo;}
 void rememberMatch(JSONObject s,JSONObject ep,JSONObject cand,boolean manual){
  try{if(!manual){java.util.Iterator<String> it=videoCache.keys();while(it.hasNext()){String k=it.next();
   if(!k.equals(epKey(ep))&&cand.optString("vid").equals(videoCache.optJSONObject(k).optString("vid")))return;}}
   JSONObject hit=new JSONObject();
   hit.put("vid",cand.optString("vid"));hit.put("channel",cand.optString("channel"));
   hit.put("channelId",cand.optString("channelId"));hit.put("title",cand.optString("title"));
   hit.put("score",cand.optDouble("score"));hit.put("manual",manual);
   hit.put("publishedMs",cand.optLong("publishedMs"));
   hit.put("titleSim",cand.optDouble("titleSim"));
   hit.put("dateScore",cand.optDouble("dateScore"));
   hit.put("durScore",cand.optDouble("durScore"));
   if(cand.optDouble("txScore")>0){hit.put("txScore",cand.optDouble("txScore"));
    hit.put("txHits",cand.optInt("txHits"));hit.put("txIntroSec",cand.optInt("txIntroSec"));}
   hit.put("ts",System.currentTimeMillis());
   int rss=episodeDuration(s,ep),vid=cand.optInt("dur");
   if(rss>0&&vid>0){int off=Math.max(-120,Math.min(900,rss-vid));
    hit.put("offsetSec",off);hit.put("rssDur",rss);hit.put("videoDur",vid);}
   videoCache.put(epKey(ep),hit);videoCache.put(altEpKey(ep),hit);saveNow();
   prefs().edit().putString("match_"+altEpKey(ep),cand.optString("vid")).commit();
   JSONObject learned=channelCache.optJSONObject(md5(s.optString("feed")));
   if(learned==null)learned=new JSONObject();
   learned.put("channel",cand.optString("channel"));
   learned.put("channelId",cand.optString("channelId"));
   if(hit.has("offsetSec")){int n=learned.optInt("offsetSamples",0);
    int prev=learned.optInt("offsetSec",hit.optInt("offsetSec"));
    // Rolling average of audio-minus-video length = typical advert load.
    learned.put("offsetSec",n==0?hit.optInt("offsetSec")
     :(int)Math.round((prev*(double)Math.min(n,8)+hit.optInt("offsetSec"))/(Math.min(n,8)+1)));
    learned.put("offsetSamples",n+1);}
   long epMsL=parseDate(ep.optString("date"));
   if(epMsL>0&&cand.optLong("publishedMs")>0){long d=cand.optLong("publishedMs")-epMsL;
    int n=learned.optInt("ytDelaySamples",0);long prev=learned.optLong("ytDelayMs",d);
    learned.put("ytDelayMs",n==0?d:(prev*Math.min(n,8)+d)/(Math.min(n,8)+1));
    learned.put("ytDelaySamples",n+1);}
   channelCache.put(md5(s.optString("feed")),learned);
   applyVideo(ep,hit);if(curEp!=null&&altEpKey(curEp).equals(altEpKey(ep)))applyVideo(curEp,hit);
   saveNow();}catch(Exception e){try{prefs().edit().putString("match_"+altEpKey(ep),cand.optString("vid")).commit();
   ep.put("video","https://www.youtube.com/watch?v="+cand.optString("vid"));}catch(Exception e2){}}}
 void changeMatch(JSONObject s,JSONObject ep){
  try{videoCache.remove(epKey(ep));ep.remove("video");ep.remove("videoChannel");save();}catch(Exception e){}
  AlertDialog prog=new AlertDialog.Builder(this).setTitle("▶ Finding the right video")
   .setMessage("Searching YouTube by release date, length and title…").setCancelable(false).show();
  ex.execute(()->{List<JSONObject> cands=new ArrayList<>();
   findVideo(s,ep,true,true,cands);
   runOnUiThread(()->{prog.dismiss();
    int sec=curEp!=null&&epKey(curEp).equals(epKey(ep))?currentSec():progress.optInt(epKey(ep),0);
    if(!cands.isEmpty())fallbackSearch(s,ep,sec,cands);
    else toast("No likely videos found — try Find video again later");});});}
 void playNativeVideo(JSONObject s,JSONObject ep){
  String url=ep.optString("nativeVideo");if(url.isEmpty())return;
  int startSec=currentSec();pauseIfPlaying();
  LinearLayout box=new LinearLayout(this);box.setOrientation(LinearLayout.VERTICAL);
  VideoView vv=new VideoView(this);vv.setVideoURI(Uri.parse(url));
  android.widget.MediaController mc=new android.widget.MediaController(this);mc.setAnchorView(vv);vv.setMediaController(mc);
  box.addView(vv,new LinearLayout.LayoutParams(-1,dp(360)));
  box.addView(tv("Native RSS video • starts at "+fmt(startSec)+" • closing resumes audio there",12,MUT,false));
  AlertDialog dlg=new AlertDialog.Builder(this).setTitle("🎬 "+ep.optString("t"))
   .setView(box).setNegativeButton("Back to audio",null).create();
  dlg.setOnDismissListener(d->{try{int pos=vv.getCurrentPosition()/1000;vv.stopPlayback();
    pendingResumeSec=pos;playEpisode(s,ep);}catch(Exception e){}});
  dlg.show();vv.setOnPreparedListener(mp->{vv.seekTo(startSec*1000);vv.start();});}
 void openVideoDirect(JSONObject s,JSONObject ep,int sec){openVideoDirect(s,ep,sec,ytId(ep.optString("video")));}
 void openVideoDirect(JSONObject s,JSONObject ep,int sec,String vid){
  if(vid==null||vid.isEmpty()){toast("No video linked yet");return;}
  int vsec=videoSecFor(s,ep,sec);
  prefs().edit().putBoolean("ytHandoff",true).putLong("handoffAt",System.currentTimeMillis()).putInt("handoffSec",vsec).apply();
  if(curEp!=null&&epKey(curEp).equals(epKey(ep)))pauseIfPlaying();
  showReturnNotification(s,ep,vid,vsec);
  try{Intent i=new Intent(Intent.ACTION_VIEW,Uri.parse("https://www.youtube.com/watch?v="+vid+"&t="+vsec+"s"));
   i.setPackage("com.google.android.youtube");i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);startActivity(i);}
  catch(Exception e){try{Intent i2=new Intent(Intent.ACTION_VIEW,Uri.parse("https://www.youtube.com/watch?v="+vid+"&t="+vsec+"s"));
    i2.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);startActivity(i2);}
   catch(Exception e2){toast("Could not open YouTube: "+e2.getMessage());}}}
 void watchVideo(JSONObject s,JSONObject ep){hydrateEpisode(ep);
  boolean sameEp=curEp!=null&&epKey(curEp).equals(epKey(ep));
  watchVideoAt(s,ep,sameEp?currentSec():progress.optInt(epKey(ep),0));}
 void watchVideoAt(JSONObject s,JSONObject ep,int secIn){
  // Exact resume: if this episode is the one playing (matched by key, not object
  // identity — the service holds its own parsed copy), read the live position.
  boolean sameEp=curEp!=null&&epKey(curEp).equals(epKey(ep));
  int sec=secIn>0?secIn:(sameEp?currentSec():progress.optInt(epKey(ep),0));
  if(sameEp)saveProgress();
  String vid=ytId(ep.optString("video"));
  if(vid==null){ // API-less YouTube search + title/channel matching (cached)
   AlertDialog prog=new AlertDialog.Builder(this).setTitle("▶ Finding video version").setMessage("Searching YouTube for this episode…").setCancelable(false).show();
   ex.execute(()->{List<JSONObject> cands=new ArrayList<>();
     String found=findVideo(s,ep,true,false,cands);runOnUiThread(()->{prog.dismiss();
     if(found!=null){toast("Video found ✓ "+ep.optString("videoChannel"));watchVideo(s,ep);}
     else fallbackSearch(s,ep,sec,cands);});});return;}
  if(false){ // search
   String q=Uri.encode(s.optString("title")+" "+ep.optString("t"));
   new AlertDialog.Builder(this).setTitle("Find video version").setMessage("No direct video link in this feed. Search YouTube for this episode? (Timestamp "+fmt(sec)+" — add it when the video opens.)")
    .setPositiveButton("Search YouTube",(d,w)->openUrl("https://www.youtube.com/results?search_query="+q))
    .setNeutralButton("YouTube Music",(d,w)->openUrl("https://music.youtube.com/search?q="+q))
    .setNegativeButton("Cancel",null).show();return;}
  int vsec=videoSecFor(s,ep,sec);
  prefs().edit().putBoolean("ytHandoff",true).putLong("handoffAt",System.currentTimeMillis()).putInt("handoffSec",vsec).apply();int off=adOffsetSec(s,ep);
  new AlertDialog.Builder(this).setTitle("▶ Continue with video")
   .setMessage("Pick up at "+fmt(vsec)+" on:"
    +(sec>vsec+5?"\n("+advertNote(s,ep,sec).replaceFirst("^, ","")+")":""))
   .setPositiveButton("YouTube",(d,w)->{if(sameEp)pauseIfPlaying();showReturnNotification(s,ep,vid,vsec);openUrl("https://www.youtube.com/watch?v="+vid+"&t="+vsec+"s");})
   .setNeutralButton("YouTube Music",(d,w)->{if(sameEp)pauseIfPlaying();showReturnNotification(s,ep,vid,vsec);openUrl("https://music.youtube.com/watch?v="+vid+"&t="+vsec+"s");})
   .setNegativeButton("Cancel",null).show();}

 // One-tap return from YouTube. YouTube does not expose its live position
 // to other apps, so estimate video position from handoff time + elapsed
 // wall-clock, then convert through advert model. Share remains exact.
 static final int RETURN_NOTIF_ID=90210;

 int exactVideoSec(){
  if(!prefs().getBoolean("exactSync",false))return -1;
  try{
   MediaSessionManager msm=(MediaSessionManager)getSystemService(MEDIA_SESSION_SERVICE);
   java.util.List<android.media.session.MediaController> sessions=msm.getActiveSessions(
    new ComponentName(this,ExactSyncService.class));
   for(android.media.session.MediaController mc:sessions){
    String pkg=mc.getPackageName();
    if(!"com.google.android.youtube".equals(pkg)
       &&!"com.google.android.apps.youtube.music".equals(pkg))continue;
    PlaybackState st=mc.getPlaybackState();if(st==null)continue;
    long pos=st.getPosition();if(pos<0)continue;
    if(st.getState()==PlaybackState.STATE_PLAYING){
     long elapsed=SystemClock.elapsedRealtime()-st.getLastPositionUpdateTime();
     pos+=(long)(elapsed*st.getPlaybackSpeed());}
    return (int)Math.max(0,pos/1000);}
  }catch(Exception e){}
  return -1;}
 boolean exactSyncGranted(){
  try{String flat=android.provider.Settings.Secure.getString(getContentResolver(),
    "enabled_notification_listeners");
   return flat!=null&&flat.contains(getPackageName());}catch(Exception e){return false;}}
 void exactSyncPermissionDialog(){
  new AlertDialog.Builder(this).setTitle("🎯 Exact sync (optional)")
   .setMessage("Exact sync lets CastSwitch read YouTube/YouTube Music's actual playback position, so skipping forward or pausing no longer confuses the return estimate.\n\nAndroid requires Notification Access for this. CastSwitch never reads your notification contents — it only checks the YouTube media position. It's entirely personal choice and by no means necessary; the normal estimate works without it.\n\nOpen Android settings to allow CastSwitch?")
   .setPositiveButton("Open settings",(d,w)->{
    try{startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));}
    catch(Exception e){toast("Open Settings → Notifications → Notification access");}})
   .setNegativeButton("Not now",null).show();}
 void maybeExactSyncPrompt(){
  if(prefs().getBoolean("exactSyncPromptDone",false))return;
  if(prefs().getBoolean("exactSync",false))return;
  prefs().edit().putBoolean("exactSyncPromptDone",true).apply();
  h.postDelayed(()->new AlertDialog.Builder(this)
   .setTitle("🎯 Want exact return sync?")
   .setMessage("That resume position was estimated, so skipping or pausing in YouTube can throw it off.\n\nOptional Exact sync can read YouTube's actual position instead. It needs Android Notification Access, CastSwitch never reads notification contents, and it's entirely personal choice — by no means necessary.")
   .setPositiveButton("Enable exact sync",(d,w)->{
     prefs().edit().putBoolean("exactSync",true).apply();exactSyncPermissionDialog();})
   .setNegativeButton("No thanks",null).show(),900);}
 void showReturnNotification(JSONObject s,JSONObject ep,String vid,int videoSec){
  if(!prefs().getBoolean("returnNotification",true))return;
  try{
   if(Build.VERSION.SDK_INT>=33&&checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS)!=android.content.pm.PackageManager.PERMISSION_GRANTED)
    requestPermissions(new String[]{android.Manifest.permission.POST_NOTIFICATIONS},7);
   NotificationManager nm=(NotificationManager)getSystemService(NOTIFICATION_SERVICE);
   if(Build.VERSION.SDK_INT>=26){
    NotificationChannel ch=new NotificationChannel("return_to_podtube","Back to CastSwitch",NotificationManager.IMPORTANCE_LOW);
    ch.setDescription("One-tap return from YouTube to resume podcast audio");
    nm.createNotificationChannel(ch);}
   long start=System.currentTimeMillis();
   java.util.function.IntFunction<PendingIntent> make=adjust->{
    Intent i=new Intent(this,MainActivity.class);
    i.setAction("com.casttube.app.RETURN_FROM_YOUTUBE");
    i.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP|Intent.FLAG_ACTIVITY_CLEAR_TOP);
    i.putExtra("returnFeed",s.optString("feed"));i.putExtra("returnEpKey",epKey(ep));
    i.putExtra("returnVideoId",vid);i.putExtra("returnVideoSec",videoSec);
    i.putExtra("returnStartMs",start);i.putExtra("returnAdjustSec",adjust);
    return PendingIntent.getActivity(this,RETURN_NOTIF_ID+adjust,i,
     PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);};
   Intent dismiss=new Intent(this,ReturnReceiver.class);
   dismiss.setAction("com.casttube.app.DISMISS_RETURN");
   PendingIntent dismissPi=PendingIntent.getBroadcast(this,RETURN_NOTIF_ID+999,dismiss,
    PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
   Notification.Builder b=Build.VERSION.SDK_INT>=26
    ?new Notification.Builder(this,"return_to_podtube"):new Notification.Builder(this);
   b.setSmallIcon(R.drawable.logo)
    .setContentTitle("↩ Back to CastSwitch")
    .setContentText(ep.optString("t"))
    .setSubText(s.optString("title"))
    .setStyle(new Notification.BigTextStyle().bigText(
      "Tap to resume audio near where the video reached. Estimate assumes continuous playback; use −30s/+30s if needed."))
    .setContentIntent(make.apply(0)).setAutoCancel(true).setOngoing(true)
    .setOnlyAlertOnce(true).setShowWhen(true).setWhen(start)
    .addAction(R.drawable.logo,"−30s",make.apply(-30))
    .addAction(new Notification.Action.Builder(R.drawable.logo,"Type time",PendingIntent.getActivity(this,RETURN_NOTIF_ID+777,new Intent(this,MainActivity.class).setAction("com.casttube.app.RETURN_FROM_YOUTUBE").setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP|Intent.FLAG_ACTIVITY_CLEAR_TOP).putExtra("returnFeed",s.optString("feed")).putExtra("returnEpKey",epKey(ep)).putExtra("returnVideoId",vid).putExtra("returnVideoSec",videoSec).putExtra("returnStartMs",start),PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_MUTABLE)).addRemoteInput(new android.app.RemoteInput.Builder("manual_timestamp").setLabel("Enter time (e.g. 24 or 13:32)").build()).build())
    .addAction(R.drawable.logo,"+30s",make.apply(30))
    .setDeleteIntent(dismissPi);
   nm.notify(RETURN_NOTIF_ID,b.build());
  }catch(Exception e){}}
 boolean handleReturnIntent(Intent i){
  if(i==null||!"com.casttube.app.RETURN_FROM_YOUTUBE".equals(i.getAction()))return false;
  String feed=i.getStringExtra("returnFeed"),key=i.getStringExtra("returnEpKey"),vid=i.getStringExtra("returnVideoId");
  int base=i.getIntExtra("returnVideoSec",0),adjust=i.getIntExtra("returnAdjustSec",0);
  long start=i.getLongExtra("returnStartMs",System.currentTimeMillis());
  int elapsed=(int)Math.max(0,(System.currentTimeMillis()-start)/1000);
  int exact=exactVideoSec();int videoSec=Math.max(0,(exact>=0?exact:base+elapsed)+adjust);
  try{Bundle ri=android.app.RemoteInput.getResultsFromIntent(i);
   if(ri!=null&&ri.getCharSequence("manual_timestamp")!=null){
    String[] parts=ri.getCharSequence("manual_timestamp").toString().trim().split(":");
    int sec=0;for(String part:parts)sec=sec*60+Integer.parseInt(part.replaceAll("[^0-9]",""));
    if(parts.length==1)sec*=60;if(sec>0)videoSec=sec;}}catch(Exception e){}
  try{((NotificationManager)getSystemService(NOTIFICATION_SERVICE)).cancel(RETURN_NOTIF_ID);}catch(Exception e){}
  for(JSONObject[] pair:allEpisodes()){
   if(feed!=null&&feed.equals(pair[0].optString("feed"))&&key!=null&&key.equals(epKey(pair[1]))){
    pendingVideoId=vid;pendingResumeSec=audioSecFor(pair[0],pair[1],videoSec);
    toast(exact>=0?"🎧 Resuming audio at "+fmt(pendingResumeSec)+" (exact sync)":"🎧 Resuming audio near "+fmt(pendingResumeSec));if(exact<0)maybeExactSyncPrompt();
    h.postDelayed(()->playEpisode(pair[0],pair[1]),250);return true;}}
  toast("Couldn't find that episode — it may have been removed");
  return true;}
 void openUrl(String u){try{startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(u)));}catch(Exception e){toast("No app to open link");}}
 int parseSharedSec(String txt){
  Matcher m=Pattern.compile("[?&#](?:t|start|time_continue)=([^&#\\s]+)").matcher(txt);
  if(!m.find())return 0;String v=m.group(1);
  try{if(v.matches("\\d+"))return Integer.parseInt(v);
   Matcher hm=Pattern.compile("(?:(\\d+)h)?(?:(\\d+)m)?(?:(\\d+)s?)?").matcher(v);
   if(hm.matches()){int sec=0;
    if(hm.group(1)!=null)sec+=Integer.parseInt(hm.group(1))*3600;
    if(hm.group(2)!=null)sec+=Integer.parseInt(hm.group(2))*60;
    if(hm.group(3)!=null)sec+=Integer.parseInt(hm.group(3));
    return sec;}}catch(Exception e){}
  return 0;}
 void handleIntent(Intent i){if(i==null)return;if(handleReturnIntent(i))return;
  StringBuilder sb=new StringBuilder();
  if(i.getData()!=null)sb.append(i.getData()).append(' ');
  String[] extras={Intent.EXTRA_TEXT,Intent.EXTRA_SUBJECT,
   "android.intent.extra.PROCESS_TEXT"};
  for(String k:extras){CharSequence cs=i.getCharSequenceExtra(k);
   if(cs!=null)sb.append(cs).append(' ');}
  try{ClipData cd=i.getClipData();
   if(cd!=null)for(int j=0;j<cd.getItemCount();j++){
    ClipData.Item item=cd.getItemAt(j);
    if(item.getText()!=null)sb.append(item.getText()).append(' ');
    if(item.getUri()!=null)sb.append(item.getUri()).append(' ');}}catch(Exception e){}
  String txt=sb.toString().trim();if(txt.isEmpty())return;
  String vid=ytId(txt);if(vid==null)return;
  int sec=parseSharedSec(txt);
  pendingVideoId=vid;pendingResumeSec=sec;
  if(splashDialog!=null)try{splashDialog.dismiss();}catch(Exception e){}
  // Let the start screen settle first so the player/dialog is on top.
  h.postDelayed(()->resolveSharedLink(vid,sec),350);}
 void playSharedMatch(JSONObject s,JSONObject ep,String vid,int videoSec,boolean remember){
  if(remember){JSONObject cand=new JSONObject();
   try{cand.put("vid",vid);cand.put("channel",ep.optString("videoChannel"));}catch(Exception e){}
   rememberMatch(s,ep,cand,true);}
  pendingVideoId=vid;pendingResumeSec=audioSecFor(s,ep,videoSec);
  toast("🎧 Resuming audio at "+fmt(pendingResumeSec));
  playEpisode(s,ep);}
 void resolveSharedLink(String vid,int sec){
  // Exact match: this video is already linked to a library episode.
  for(JSONObject[] p:allEpisodes()){
   JSONObject hit=videoCache.optJSONObject(epKey(p[1]));
   if(vid.equals(ytId(p[1].optString("video")))
      ||vid.equals(hit==null?"":hit.optString("vid"))){
    playSharedMatch(p[0],p[1],vid,sec,false);return;}}
  // Reverse match: fetch the video's title/channel/date/length/description
  // and score it against every subscribed episode. Previously an unmatched
  // shared link just toasted and played nothing.
  AlertDialog prog=new AlertDialog.Builder(this).setTitle("🎧 Finding that episode")
   .setMessage("Matching the shared video to your podcasts…")
   .setCancelable(false).show();
  ex.execute(()->{
   JSONObject cand=new JSONObject();
   try{cand.put("vid",vid);}catch(Exception e){}
   ytVideoDetails(cand);
   List<Object[]> ranked=new ArrayList<>();
   Set<String> candTok=tokens(cand.optString("title"));
   for(JSONObject[] p:allEpisodes()){
    JSONObject s=p[0],ep=p[1];
    double chan=channelScore(s,cand);
    double overlap=containment(candTok,tokens(ep.optString("t")));
    long epMs=parseDate(ep.optString("date")),candMs=cand.optLong("publishedMs");
    boolean dateNear=epMs>0&&candMs>0&&Math.abs(epMs-candMs)<=45L*86400000L;
    if(chan<0.5&&overlap<0.25&&!dateNear)continue;
    String epTitle=cleanEpTitle(s,ep);
    Set<String> epTok=tokens(epTitle);epTok.removeAll(tokens(s.optString("title")));
    if(epTok.size()<3)epTok=tokens(ep.optString("t"));
    double score=scoreCandidate(s,ep,epTitle,epTok,cand);
    if(score>0)ranked.add(new Object[]{s,ep,score});}
   Collections.sort(ranked,(a,b)->Double.compare((Double)b[2],(Double)a[2]));
   runOnUiThread(()->{prog.dismiss();
    if(!ranked.isEmpty()){
     double best=(Double)ranked.get(0)[2];
     double margin=ranked.size()>1?best-(Double)ranked.get(1)[2]:1;
     JSONObject bs=(JSONObject)ranked.get(0)[0],bep=(JSONObject)ranked.get(0)[1];
     if(best>=0.62&&margin>=0.04){playSharedMatch(bs,bep,vid,sec,true);return;}
     int n=Math.min(4,ranked.size());
     CharSequence[] labels=new CharSequence[n];
     for(int j=0;j<n;j++){JSONObject s=(JSONObject)ranked.get(j)[0];
      JSONObject ep=(JSONObject)ranked.get(j)[1];
      labels[j]=s.optString("title")+"\n"+ep.optString("t")
       +"\n"+relativeDate(ep.optString("date"))
       +(episodeDuration(s,ep)>0?" • "+fmt(episodeDuration(s,ep)):"")
       +" • "+Math.round((Double)ranked.get(j)[2]*100)+"% match";}
     new AlertDialog.Builder(this).setTitle("🎧 Which episode is this?")
      .setMessage(cand.optString("title").isEmpty()
       ?"Pick the matching episode and audio will resume at "+fmt(sec)+"."
       :"“"+cand.optString("title")+"”\nPick the matching episode and audio will resume at "+fmt(sec)+".")
      .setItems(labels,(d,w)->playSharedMatch((JSONObject)ranked.get(w)[0],
        (JSONObject)ranked.get(w)[1],vid,sec,true))
      .setNeutralButton("▶ Watch video",(d,w)->{
        pendingResumeSec=-1;pendingVideoId=null;
        openUrl("https://www.youtube.com/watch?v="+vid+"&t="+sec+"s");})
      .setNegativeButton("Cancel",(d,w)->{pendingResumeSec=-1;pendingVideoId=null;})
      .show();return;}
    pendingResumeSec=-1;pendingVideoId=null;
    new AlertDialog.Builder(this).setTitle("🎧 No matching episode found")
     .setMessage("That video doesn't match an episode in your subscriptions yet."
      +(cand.optString("title").isEmpty()?"":"\n\n“"+cand.optString("title")+"”"
       +(cand.optString("channel").isEmpty()?"":"\n"+cand.optString("channel"))))
     .setPositiveButton("▶ Watch video",(d,w)->
       openUrl("https://www.youtube.com/watch?v="+vid+"&t="+sec+"s"))
     .setNeutralButton("✨ Search Discover",(d,w)->showDiscover())
     .setNegativeButton("Cancel",null).show();});});}
 long lastResumeScan=0;
 public void onBackPressed(){if("player".equals(screen)){screen="latest";showLatest();return;}
  if(!"latest".equals(screen)&&!"continue".equals(screen)&&!"library".equals(screen)&&!"discover".equals(screen)){screen="latest";showLatest();return;}
  super.onBackPressed();}
 protected void onResume(){super.onResume();reloadDownloads();resumePendingUpdate();applyCachedVideos();refreshScreen();
  try{long ht=prefs().getLong("handoffAt",0);int hs=prefs().getInt("handoffSec",0);
   if(ht>0&&System.currentTimeMillis()-ht>30000&&System.currentTimeMillis()-ht<6*3600000L&&curEp!=null){
    prefs().edit().remove("handoffAt").apply();
    int est=hs+(int)((System.currentTimeMillis()-ht)/1000);
    new AlertDialog.Builder(this).setTitle("Welcome back from YouTube")
     .setMessage("Resume audio near "+fmt(est)+"? Adjust if you scrubbed in YouTube.")
     .setPositiveButton("Resume at "+fmt(est),(d,w)->seekAbs(est))
     .setNeutralButton("+5m",(d,w)->seekAbs(est+300))
     .setNegativeButton("Stay here",null).show();}}catch(Exception e){}
  // Coming back to the app is a natural recheck point for episodes whose
  // video had not posted yet (misses for fresh episodes expire in 45m).
  if(System.currentTimeMillis()-lastResumeScan>10*60000L){
   lastResumeScan=System.currentTimeMillis();scanLatest();}}
 protected void onPause(){super.onPause();saveProgress();/* playback continues in PlaybackService */}
 protected void onDestroy(){PlaybackService.uiCallback=null;super.onDestroy();}
 // ---------- API-less YouTube video detection ----------
 // No API key: fetch YouTube's public search-results page and parse the
 // ytInitialData videoRenderer entries, then score title + channel + duration.
 // Positive matches are cached permanently, misses for 3 days, and the matched
 // channel is learned per-podcast so later episodes match more reliably.
 int parseDur(String t){try{t=t.trim();if(t.matches("\\d+"))return Integer.parseInt(t);
  String[] p=t.split(":");int sec=0;for(String x:p)sec=sec*60+Integer.parseInt(x.trim());return sec;}catch(Exception e){return 0;}}
 String norm(String s){return s==null?"":s.toLowerCase(Locale.UK).replaceAll("[^a-z0-9 ]"," ").replaceAll("\\s+"," ").trim();}
 Set<String> tokens(String s){Set<String> out=new HashSet<>();Set<String> stop=new HashSet<>(Arrays.asList("the","a","an","and","or","of","to","in","on","for","with","at","by","is","it","podcast","episode","ep","full","video","official"));
  for(String w:norm(s).split(" "))if(w.length()>1&&!stop.contains(w))out.add(w);return out;}
 double containment(Set<String> a,Set<String> b){if(a.isEmpty()||b.isEmpty())return 0;int hit=0;for(String w:a)if(b.contains(w))hit++;return (double)hit/a.size();}
 String knownChannel(String pod){String n=norm(pod);
  String[][] map={
   {"guardian football weekly","Guardian Football"},{"football weekly","Guardian Football"},
   {"the rest is football","The Rest Is Football"},{"the rest is entertainment","The Rest Is Entertainment"},
   {"the rest is history","The Rest Is History"},{"the rest is politics","The Rest Is Politics"},
   {"the diary of a ceo","The Diary Of A CEO"},{"the joe rogan experience","PowerfulJRE"},
   {"bad friends","Bad Friends"},{"kermode and mayo","Kermode and Mayo's Take"},
   {"the stacey west","The Stacey West"},{"undr the cosh","Under The Cosh"},
   {"stick to football","The Overlap"},{"the gary neville podcast","The Overlap"},
   {"modern wisdom","Chris Williamson"},{"this past weekend","Theo Von"},
   {"the louis theroux podcast","Louis Theroux"},{"off menu","Off Menu"},
   {"startalk","StarTalk"},{"piers morgan uncensored","Piers Morgan Uncensored"},
   {"jaackmaate","Happy Hour Podcast"},{"lateral with tom scott","Tom Scott"},
   {"the romesh ranganathan show","Romesh Ranganathan"},{"football ramble","Football Ramble"},
   {"chatabix","Chatabix"},{"athletico mince","Athletico Mince"},
   {"great company with jamie laing","Great Company"},{"the athletic fc","The Athletic FC Podcast"},
   {"danny jones podcast","Danny Jones"},{"crime junkie","Crime Junkie"},
   {"bill burr","Bill Burr"},{"fin vs history","FinTaylor"},{"alan carr","Alan Carr's Life's A Beach Podcast"},{"the price of football","The Price of Football"},{"the luke and pete show","The Luke and Pete Show"},{"totally football show","The Totally Football Show"},{"two pints","The Two Pints Podcast"},{"business of sport","Business of Sport"},{"heretics with andrew gold","Andrew Gold"},{"the peter mccormack show","Peter McCormack"},{"nik nocturnal","Nik Nocturnal"},{"the metal roundup","The Metal Roundup"},{"true geordie","True Geordie"},{"elis james and john robins","Elis James and John Robins"},
   {"the rest is science","The Rest Is Science"},{"the rest is classified","The Rest Is Classified"},
   {"monday morning podcast","Bill Burr"},{"whiskey ginger","Andrew Santino"},
   {"chris demakes","Chris DeMakes A Podcast"},{"football daily","BBC Football"},
   {"adam buxton","Adam Buxton"},{"casefile","Casefile"},
   {"football cliches","Football Clichés"},{"journey through time","Journey Through Time"},
   {"finding freedom","Peter Crone"},{"podnews","Podnews podcasting news"}};
  for(String[] m:map)if(n.contains(m[0]))return m[1];return null;}
 String cleanEpTitle(JSONObject s,JSONObject ep){String t=ep.optString("t");
  // Strip series/episode prefixes ("S11 EP15: ") and "(Video Edition)" —
  // YouTube titles rarely carry either (Alan Carr etc.).
  t=t.replaceAll("(?i)^\\s*S\\d+\\s*E(P)?\\d+\\s*[:\\-–—]\\s*","");
  t=t.replaceAll("(?i)^\\s*(episode|ep)\\.?\\s*\\d+\\s*[:\\-–—]\\s*","");
  t=t.replaceAll("(?i)\\s*\\(video edition\\)\\s*$","");
  // Strip trailing show-name suffixes only ("... | Life's A Beach",
  // "... - Football Weekly"). Never strip ordinary title content after a
  // hyphen: Alan Carr / Rest Is Entertainment titles use it meaningfully.
  Matcher suf=Pattern.compile("\\s*[|\\u2013\\u2014-]\\s*([^|\\u2013\\u2014-]{2,50})$").matcher(t);
  if(suf.find()){String tail=norm(suf.group(1));
   String known=knownChannel(s.optString("title"));
   if(tail.length()>2&&(norm(s.optString("title")).contains(tail)||tail.contains(norm(s.optString("title")))
      ||(known!=null&&(norm(known).contains(tail)||tail.contains(norm(known))))
      ||tail.contains("life s a beach")||tail.contains("football weekly")))
    t=t.substring(0,suf.start()).trim();}
  return t.isEmpty()?ep.optString("t"):t;}
 String guestPart(String t){int c=t.indexOf(':');if(c>2)return t.substring(0,c).trim();
  // "The Life-Changing Philosophy ... - Jonny Thomson": guest after the dash.
  Matcher gm=Pattern.compile("\\s[-\\u2013\\u2014]\\s([A-Z][\\p{L}'-]+(?:\\s[A-Z][\\p{L}'-]+){1,3})$").matcher(t);
  if(gm.find())return gm.group(1).trim();
  return t;}
 String unesc(String s){try{return new JSONObject("{\"x\":\""+s.replace("\"","\\\"")+"\"}").getString("x");}
  catch(Exception e){return s.replace("\\u0026","&").replace("\\/","/");}}
 String ytApiKey=null;
 long lastYtCallMs=0;
 String ytFetch(String url,String postBody)throws Exception{
  if(url.contains("youtubei")){long w=lastYtCallMs+350-System.currentTimeMillis();
   if(w>0)Thread.sleep(w);lastYtCallMs=System.currentTimeMillis();}
  HttpURLConnection c=(HttpURLConnection)new URL(url).openConnection();
  c.setRequestProperty("User-Agent","Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0 Safari/537.36");
  c.setRequestProperty("Accept-Language","en-GB,en;q=0.9");
  c.setRequestProperty("Cookie","CONSENT=YES+1; SOCS=CAI");
  c.setConnectTimeout(4000);c.setReadTimeout(4000);
  if(postBody!=null){c.setRequestMethod("POST");c.setDoOutput(true);
   c.setRequestProperty("Content-Type","application/json");
   OutputStream os=c.getOutputStream();os.write(postBody.getBytes("UTF-8"));os.close();}
  BufferedReader r=new BufferedReader(new InputStreamReader(c.getInputStream(),"UTF-8"));
  StringBuilder sb=new StringBuilder();char[] buf=new char[16384];int n;while((n=r.read(buf))>0){sb.append(buf,0,n);if(sb.length()>4000000)break;}
  return sb.toString();}
 // YouTube search via the Innertube API (what the website itself calls).
 // The old results-page scrape silently returned ZERO videos for long
 // queries: YouTube answers those with an AI-chat page containing no
 // videoRenderer entries at all, so exact-title episodes (Stacey West
 // 520, Football Weekly) could never match or even populate the picker.
 // Innertube returns proper results for the same queries. HTML scrape
 // remains as fallback if the API key cannot be obtained.
 long lastYtSearchMs=0,ytSearchFailUntil=0;
 // Serialised + paced: background scanning used to fire up to ~10
 // searches (plus enrichment lookups) per episode for up to 30
 // episodes — hundreds of YouTube requests in minutes. YouTube
 // rate-limits/bot-checks that, after which EVERY search fails and
 // even manual Find video has no candidates to suggest. One search
 // at a time, at least ~1.2s apart, and a short backoff after a
 // hard failure instead of hammering through the remaining queries.
 synchronized String ytSearchHtml(String query)throws Exception{
  long now=System.currentTimeMillis();
  if(now<ytSearchFailUntil)throw new Exception("YouTube search backing off");
  long wait=lastYtSearchMs+1200-now;
  if(wait>0)Thread.sleep(wait);
  lastYtSearchMs=System.currentTimeMillis();
  String html=null;
  try{
   if(ytApiKey==null){String home=ytFetch("https://www.youtube.com/?hl=en&gl=GB",null);
    Matcher km=Pattern.compile("\"INNERTUBE_API_KEY\":\"([^\"]+)\"").matcher(home);
    if(km.find())ytApiKey=km.group(1);}
   { // Innertube search also answers without a key; try either way.
    JSONObject body=new JSONObject();
    body.put("context",new JSONObject().put("client",new JSONObject()
     .put("clientName","WEB").put("clientVersion","2.20241201.00.00")
     .put("hl","en").put("gl","GB")));
    body.put("query",query);
    String out=ytFetch("https://www.youtube.com/youtubei/v1/search?"
     +(ytApiKey!=null?"key="+ytApiKey+"&":"")+"prettyPrint=false",body.toString());
    if(out.contains("\"videoRenderer\":{"))html=out;}}
  catch(Exception e){/* keep the API key: refetching the 900KB home
    page after every failure only makes rate-limiting worse */}
  if(html==null){try{html=ytFetch("https://www.youtube.com/results?search_query="
   +URLEncoder.encode(query,"UTF-8")+"&hl=en&gl=GB&sp=EgIQAQ%3D%3D",null);}
   catch(Exception e){ytSearchFailUntil=System.currentTimeMillis()+60000;throw e;}}
  // A 200 response with no results at all is YouTube's bot/consent
  // wall, not "no such video": back off instead of firing the
  // remaining queries into the block.
  if(!html.contains("\"videoRenderer\":{")&&!html.contains("\"channelRenderer\":{")){
   ytSearchFailUntil=System.currentTimeMillis()+60000;
   throw new Exception("YouTube search returned no results (blocked?)");}
  return html;}
 List<JSONObject> ytSearch(String query)throws Exception{
  String html=ytSearchHtml(query);
  List<JSONObject> out=new ArrayList<>();Set<String> seen=new HashSet<>();
  String[] chunks=html.split("\"videoRenderer\":\\{");
  Pattern idP=Pattern.compile("\"videoId\":\"([A-Za-z0-9_-]{11})\"");
  Pattern titleP=Pattern.compile("\"title\":\\{(?:\"runs\":\\[\\{\"text\":\"|\"simpleText\":\")((?:[^\"\\]|\\.)*)\"");
  Pattern chanP=Pattern.compile("\"(?:ownerText|longBylineText)\":\\{\"runs\":\\[\\{\"text\":\"((?:[^\"\\\\]|\\\\.)*)\"(?:[^}]*\"browseId\":\"(UC[A-Za-z0-9_-]+)\")?");
  Pattern lenP=Pattern.compile("\"lengthText\":\\{.*?\"simpleText\":\"([0-9:]+)\"");
  for(int i=1;i<chunks.length&&out.size()<30;i++){String ch=chunks[i];if(ch.length()>16000)ch=ch.substring(0,16000);
   Matcher im=idP.matcher(ch);if(!im.find())continue;String vid=im.group(1);if(!seen.add(vid))continue;
   Matcher tm=titleP.matcher(ch);if(!tm.find())continue;
   JSONObject cand=new JSONObject();cand.put("vid",vid);cand.put("title",unesc(tm.group(1)));
   Matcher cm=chanP.matcher(ch);if(cm.find()){cand.put("channel",unesc(cm.group(1)));
    // browseId sits after nested navigationEndpoint objects, so search separately
    Matcher bm=Pattern.compile("\"browseId\":\"(UC[A-Za-z0-9_-]+)\"").matcher(ch);
    if(bm.find())cand.put("channelId",bm.group(1));}
   Matcher lm=lenP.matcher(ch);if(lm.find())cand.put("dur",parseDur(lm.group(1)));
   Matcher pm=Pattern.compile("\"publishedTimeText\":\\{(?:\"simpleText\":\"|\"runs\":\\[\\{\"text\":\")((?:[^\"\\\\]|\\\\.)*)\"").matcher(ch);
   if(pm.find()){String pt=unesc(pm.group(1));cand.put("publishedText",pt);
    long ms=relativeDateMs(pt);if(ms>0)cand.put("publishedMs",ms);}
   int ds=ch.indexOf("\"descriptionSnippet\"");
   if(ds>=0){String seg=ch.substring(ds,Math.min(ch.length(),ds+2500));
    Matcher dm=Pattern.compile("\"text\":\"((?:[^\"\\\\]|\\\\.)*)\"").matcher(seg);
    StringBuilder db=new StringBuilder();while(dm.find()&&db.length()<600)db.append(unesc(dm.group(1))).append(' ');
    if(db.length()>0)cand.put("desc",db.toString());}
   out.add(cand);}
  return out;}
 String knownChannelId(String pod){String n=norm(pod);
  if(n.contains("alan carr"))return "UC49Ssdr0MNg8Rock07OhUIg";
  if(n.contains("the rest is entertainment"))return "UCYJpsKWYfZU8kOHZf_tUzQw";
  if(n.contains("the athletic fc"))return "UC5lMsDXNh9jbafkCOnoGfZA";
  if(n.contains("football ramble"))return "UCDC5_m85KU8tM3b3cgH-NFQ";
  if(n.contains("the rest is football"))return "UCkgsrOXWQNZRS_Cj8-_7sPw";
  if(n.contains("overlap daily"))return "UCFxG3MxHC1ogUglvJeMHmVQ";
  if(n.contains("bad friends"))return "UCRBpynZV0b7ww2XMCfC17qg";
  if(n.contains("the stacey west"))return "UCPueMg_Ol3YmoKU6lHZBJiQ";
  if(n.contains("football weekly"))return "UCUnMSn34D2TxKnEJQ9VYWkQ";
  if(n.contains("fin vs history"))return "UCcQdXzWsosXv_e_wpfZHZlw";
  if(n.contains("the luke and pete show"))return "UCm1TUGgjKdv4YNwLtBhj1dw";
  if(n.contains("modern wisdom"))return "UCIaH-gZIVC432YRjNVvnyCA";
  // Channel IDs verified live 21 Dec 2026. With an ID the channel's own
  // upload feed is checked first — one cheap request with exact publish
  // times — instead of relying on YouTube search, which rate-limits /
  // bot-checks a phone that fires hundreds of searches from background
  // scanning (that is how an obvious episode ended up with no match
  // AND no suggestions: every search failed, so no candidates existed).
  if(n.contains("the rest is history"))return "UCUYK0BJZF3yNb2fw1EdAXUQ";
  if(n.contains("the rest is politics"))return "UCsufaClk5if2RGqABb-09Uw";
  if(n.contains("great company"))return "UCvbAs-6r0SPAlhOHp3QLgzw";
  if(n.contains("the diary of a ceo"))return "UCGq-a57w-aPwyi3pW7XLiHw";
  if(n.contains("joe rogan"))return "UCzQUP1qoWDoEbmsQxvdjxgQ";
  if(n.contains("kermode and mayo"))return "UCErmMCK1sHF-kCtyHpuSXtQ";
  if(n.contains("undr the cosh"))return "UCcCA2edOw1klhLHN4edDZWA";
  if(n.contains("stick to football")||n.contains("gary neville")
     ||n.contains("overlap"))return "UCjXIw1GlwaY1IzpW_jN9iCQ";
  if(n.contains("off menu"))return "UCgFAyHxA0MBioGICaiU6amA";
  if(n.contains("startalk"))return "UCqoAEDirJPjEUFcF2FklnBA";
  if(n.contains("jaackmaate"))return "UCrboPj-9ZOZvr3IVyyhXz6Q";
  if(n.contains("lateral with tom scott"))return "UCBa659QWEk1AI4Tg--mrJ2A";
  if(n.contains("romesh"))return "UClEwNmkntT7j4aNTBHBLNug";
  if(n.contains("chatabix"))return "UCAUEnjqG-lm0siHc_1ZJKxA";
  if(n.contains("athletico mince"))return "UCKmI3RrYBudh8os8nQnaONQ";
  if(n.contains("danny jones"))return "UCbtV5L8TVB0zQ9khThGApLw";
  if(n.contains("crime junkie"))return "UCpRiMGGX2hM9zqv6FgXXbKg";
  if(n.contains("bill burr"))return "UCAp990eMLzmei84WNR4ptgA";
  if(n.contains("the price of football"))return "UCqte86TalnolLWJLzl-ovqw";
  if(n.contains("totally football"))return "UCnvcvWswAWqvAg6zXcZnZMg";
  if(n.contains("two pints"))return "UCqL3hFF1wYndcfqK2IywROQ";
  if(n.contains("business of sport"))return "UC9jkoB5oKe1eAGZ5zOW6iZA";
  if(n.contains("heretics"))return "UChjKcA2LhCEiqHoyvchrBrw";
  if(n.contains("peter mccormack"))return "UCzrWKkFIRS0kjZf7x24GdGg";
  if(n.contains("nik nocturnal"))return "UCLhcQ0bBZTLipRJ7D42Riow";
  if(n.contains("metal roundup"))return "UC442R1_TcsS4TLNfbq7G7oA";
  if(n.contains("true geordie"))return "UCWaZLW7Bfa83J_h587dH1WQ";
  if(n.contains("elis james"))return "UCllKC3DdfuRaZR8OSFoB8yQ";
  if(n.contains("this past weekend"))return "UC5AQEUAwCh1sGDvkQtkDWUQ";
  if(n.contains("the rest is science"))return "UCThg2IH7bNbIQF0hmXA9ECw";
  if(n.contains("the rest is classified"))return "UCiP_U09vcptxT5S72jUmZgA";
  if(n.contains("monday morning podcast"))return "UCAp990eMLzmei84WNR4ptgA";
  if(n.contains("whiskey ginger"))return "UCNGbPFX8UOm7qk6kvnHKr0w";
  if(n.contains("chris demakes"))return "UCrDURREj4HiTCkAIC7AB71Q";
  if(n.contains("football daily"))return "UCli0KmmXMDjcgqvsheHfv-Q";
  if(n.contains("adam buxton"))return "UC8bvbjqjxdLfWbq8UT3zBaA";
  if(n.contains("casefile"))return "UCF73VZS_4MZcVleGJmykISA";
  if(n.contains("football cliches"))return "UCbBZSCn9IYOKdZxYydHsQ4A";
  if(n.contains("journey through time"))return "UCkUZfuOec_TS-TU-hmg-Pvg";
  if(n.contains("finding freedom"))return "UCcakm7T9YgnrWYL4g15Drgw";
  return null;}
 double channelScore(JSONObject s,JSONObject cand){
  String kid=knownChannelId(s.optString("title"));
  if(kid!=null&&kid.equals(cand.optString("channelId")))return 1;
  String chan=norm(cand.optString("channel"));if(chan.isEmpty())return 0.3;
  JSONObject learned=channelCache.optJSONObject(md5(s.optString("feed")));
  if(learned!=null){if(!learned.optString("channelId").isEmpty()&&learned.optString("channelId").equals(cand.optString("channelId")))return 1;
   if(norm(learned.optString("channel")).equals(chan))return 1;}
  String known=knownChannel(s.optString("title"));
  if(known!=null){String k=norm(known);
   // Collaborator bylines: "Guardian Football Weekly and 3 more",
   // "Guardian Football and Guardian Football Weekly".
   String chanCore=chan.replaceAll(" and \\d+ more$","");
   if(chanCore.equals(k)||chanCore.contains(k)||k.contains(chanCore)
      ||chan.contains(k))return 1;
   // A wrong/stale known-name mapping must not veto the real channel:
   // if the byline matches the podcast author, trust that instead.
   String auth0=norm(s.optString("author"));
   if(!auth0.isEmpty()&&(chanCore.equals(auth0)||chanCore.contains(auth0)
      ||auth0.contains(chanCore)))return 0.95;
   return 0.05;}
  String pod=norm(s.optString("title")),auth=norm(s.optString("author"));
  if(chan.equals(pod)||(!pod.isEmpty()&&(chan.contains(pod)||pod.contains(chan))))return 1;
  if(!auth.isEmpty()&&(chan.equals(auth)||chan.contains(auth)||auth.contains(chan)))return 0.9;
  double sim=Math.max(containment(tokens(s.optString("title")),tokens(cand.optString("channel"))),
                       containment(tokens(cand.optString("channel")),tokens(s.optString("title"))));
  return sim>=0.5?0.8:0.2;}
 // "3 days ago" / "Streamed 2 weeks ago" / "12 hours ago" -> approx epoch ms.
 long relativeDateMs(String t){if(t==null)return 0;String n=t.toLowerCase(Locale.UK);
  Matcher m=Pattern.compile("(\\d+)\\s*(minute|hour|day|week|month|year)").matcher(n);
  if(n.contains("just now"))return System.currentTimeMillis();
  if(!m.find())return 0;long v=Long.parseLong(m.group(1));String u=m.group(2);
  long mult=u.equals("minute")?60000L:u.equals("hour")?3600000L:u.equals("day")?86400000L
   :u.equals("week")?604800000L:u.equals("month")?2592000000L:31536000000L;
  return System.currentTimeMillis()-(v*mult+mult/2);}
 // Upload-date closeness. Same/next day is near-proof for a weekly show;
 // a week out is probably the neighbouring episode.
 double dateScore(long epMs,long candMs){if(epMs<=0||candMs<=0)return -1;
  double hrs=Math.abs(epMs-candMs)/3600000.0,days=hrs/24;
  return hrs<=6?1:hrs<=12?0.98:hrs<=24?0.95:days<=2?0.92:days<=3.5?0.86
   :days<=5?0.72:days<=8?0.45:days<=14?0.25:days<=30?0.1:0;}
 // Length closeness, deliberately ASYMMETRIC: RSS audio usually runs LONGER
 // than the video because adverts are dynamically inserted into the feed.
 // A video a few minutes (or up to ~15%) shorter is expected; a video much
 // longer than the RSS is suspicious.
 double durationScore(int rss,int vid){if(rss<=0||vid<=0)return -1;
  int diff=rss-vid;
  if(diff>=0){double allow=Math.max(240,rss*0.15);
   if(diff<=allow)return 1;
   double hard=Math.max(900,rss*0.32);
   return diff>=hard?0:1-0.85*(diff-allow)/(hard-allow);}
  int over=-diff;double allow=Math.max(120,rss*0.05);
  if(over<=allow)return 0.92;
  double hard=Math.max(600,rss*0.18);
  return over>=hard?0:0.92*(1-(over-allow)/(hard-allow));}
 // Once a podcast's typical advert load is learned, judge length against
 // the EXPECTED video length (audio minus learned offset), not raw audio.
 double durationScoreFor(JSONObject s,int rss,int vid){
  if(rss<=0||vid<=0)return -1;
  JSONObject learned=channelCache.optJSONObject(md5(s.optString("feed")));
  if(learned!=null&&learned.optInt("offsetSamples")>=2){
   int expected=rss-learned.optInt("offsetSec");
   if(expected>60){int dev=Math.abs(vid-expected);
    double tol=Math.max(180,rss*0.08),hard=Math.max(600,rss*0.25);
    return dev<=tol?1:dev>=hard?0:1-0.9*(dev-tol)/(hard-tol);}}
  return durationScore(rss,vid);}
 String episodeNumber(String t){Matcher m=Pattern.compile("(?i)^\\s*(\\d{1,4})\\s*[-:]|(?:S\\d+\\s*)?EP\\.?\\s*(\\d{1,4})\\b|#\\s*(\\d{1,4})\\b|episode\\s+(\\d{1,4})\\b").matcher(t==null?"":t);
  if(!m.find())return "";for(int i=1;i<=3;i++)if(m.group(i)!=null)return m.group(i);return "";}
 // ---- Generic channel discovery (any podcast, not a hard-coded list) ----
 // Order: channel link in the RSS feed itself -> @handle guessed from
 // the podcast/author name (verified against the channel's own feed
 // title) -> channel result from YouTube search. Whatever is found is
 // learned per-podcast, so later episodes go straight to the feed.
 final Set<String> resolveTried=new HashSet<>();
 String channelNameMatches(JSONObject s,String chan){
  // Strict on purpose: "Huberman Lab" must not resolve to "Huberman
  // Lab Clips", nor "The Daily" to "The Daily Show", nor "The
  // Vergecast" to "The Verge" (all verified live). Exact name, or
  // token overlap strong in BOTH directions.
  String c=norm(chan);if(c.isEmpty())return null;
  String pod=norm(s.optString("title")),auth=norm(s.optString("author"));
  String known=knownChannel(s.optString("title"));
  if(c.equals(pod))return chan;
  if(known!=null&&c.equals(norm(known)))return chan;
  if(!auth.isEmpty()&&c.equals(auth))return chan;
  double both=Math.min(containment(tokens(s.optString("title")),tokens(chan)),
                       containment(tokens(chan),tokens(s.optString("title"))));
  if(both>=0.8)return chan;
  // Distinctive brand token: "Podnews Daily" -> "Podnews podcasting news".
  String[] pt=pod.split(" ");if(pt.length>0&&pt[0].length()>=5&&(" "+c+" ").contains(" "+pt[0]+" "))return chan;
  if(!auth.isEmpty()){
   double ab=Math.min(containment(tokens(s.optString("author")),tokens(chan)),
                      containment(tokens(chan),tokens(s.optString("author"))));
   if(ab>=0.8)return chan;}
  return null;}
 String feedChannelTitle(String channelId){
  try{String xml=null;
   // UULF playlist = long-form uploads only (no Shorts), zero quota.
   if(channelId.startsWith("UC"))try{xml=httpGet("https://www.youtube.com/feeds/videos.xml?playlist_id=UULF"+channelId.substring(2));}catch(Exception e){}
   if(xml==null||!xml.contains("<entry>"))xml=httpGet("https://www.youtube.com/feeds/videos.xml?channel_id="+channelId);
   Matcher tm=Pattern.compile("<title>([^<]+)</title>").matcher(xml);
   if(tm.find())return tm.group(1).replace("&amp;","&").trim();}catch(Exception e){}
  return null;}
 String resolveChannelId(JSONObject s){
  String key=md5(s.optString("feed"));
  synchronized(resolveTried){if(resolveTried.contains(key))return null;resolveTried.add(key);}
  // 1) Channel link in the podcast/episode description or link.
  String hay=s.optString("desc");
  Matcher cm=Pattern.compile("youtube\\.com/channel/(UC[A-Za-z0-9_-]{22})").matcher(hay);
  if(cm.find()){String t=feedChannelTitle(cm.group(1));
   if(t!=null&&channelNameMatches(s,t)!=null)return learnChannel(s,t,cm.group(1));}
  Matcher hm=Pattern.compile("youtube\\.com/@([A-Za-z0-9_.-]{3,40})").matcher(hay);
  List<String> handles=new ArrayList<>();
  if(hm.find())handles.add(hm.group(1));
  // 2) Handles guessed from the podcast/author name.
  for(String base:new String[]{s.optString("title"),s.optString("author")}){
   String compact=base.replaceAll("[^A-Za-z0-9]","");
   if(compact.length()>=3)handles.add(compact);
   String noThe=base.replaceAll("(?i)^the\\s+","").replaceAll("[^A-Za-z0-9]","");
   if(noThe.length()>=3&&!handles.contains(noThe))handles.add(noThe);
   String first=base.trim().split("\\s+")[0].replaceAll("[^A-Za-z0-9]","");
   if(first.length()>=5&&!handles.contains(first))handles.add(first);}
  for(String h:new LinkedHashSet<>(handles)){
   try{String page=ytFetch("https://www.youtube.com/@"+h+"?hl=en&gl=GB",null);
    Matcher bm=Pattern.compile("\"channelId\":\"(UC[A-Za-z0-9_-]{22})\"").matcher(page);
    if(bm.find()){String t=feedChannelTitle(bm.group(1));
     if(t!=null&&channelNameMatches(s,t)!=null)return learnChannel(s,t,bm.group(1));}}
   catch(Exception e){/* handle does not exist / blocked: try next route */}}
  // 3) Channel result from search (paced/backed-off like all search).
  try{String html=ytSearchHtml(s.optString("title"));
   Matcher rm=Pattern.compile("\"channelRenderer\":\\{\"channelId\":\"(UC[A-Za-z0-9_-]{22})\".{0,400}?\"title\":\\{\"simpleText\":\"((?:[^\"\\\\]|\\\\.)*)\"",Pattern.DOTALL).matcher(html);
   String firstId=null,firstTitle=null;
   while(rm.find()){String t=unesc(rm.group(2));
    if(norm(t).equals(norm(s.optString("title"))))
     return learnChannel(s,t,rm.group(1));
    if(firstId==null&&channelNameMatches(s,t)!=null){firstId=rm.group(1);firstTitle=t;}}
   if(firstId!=null)return learnChannel(s,firstTitle,firstId);}
  catch(Exception e){/* search blocked: feed routes above already tried */}
  return null;}
 String learnChannel(JSONObject s,String channel,String channelId){
  try{JSONObject learned=channelCache.optJSONObject(md5(s.optString("feed")));
   if(learned==null)learned=new JSONObject();
   learned.put("channel",channel);learned.put("channelId",channelId);
   channelCache.put(md5(s.optString("feed")),learned);save();}catch(Exception e){}
  return channelId;}
 // Latest uploads from the channel's own YouTube RSS feed: exact channel +
 // exact publish timestamps, even when titles are reworded. Cached for
 // 10 minutes per channel: background scanning used to refetch the same
 // feed for every episode, which is exactly the traffic pattern that
 // gets search rate-limited.
 final Map<String,Object[]> feedCache=new HashMap<>();
 List<JSONObject> ytChannelFeed(String channelId,String channelName){
  List<JSONObject> out=new ArrayList<>();
  if(channelId==null||channelId.isEmpty())return out;
  synchronized(feedCache){Object[] hit=feedCache.get(channelId);
   if(hit!=null&&System.currentTimeMillis()-(Long)hit[0]<600000)
    return new ArrayList<>((List<JSONObject>)hit[1]);}
  try{String xml=null;
   // UULF playlist = long-form uploads only (no Shorts), zero quota.
   if(channelId.startsWith("UC"))try{xml=httpGet("https://www.youtube.com/feeds/videos.xml?playlist_id=UULF"+channelId.substring(2));}catch(Exception e){}
   if(xml==null||!xml.contains("<entry>"))xml=httpGet("https://www.youtube.com/feeds/videos.xml?channel_id="+channelId);
   for(String entry:xml.split("<entry>")){if(out.size()>=15)break;
    Matcher vm=Pattern.compile("<yt:videoId>([A-Za-z0-9_-]{11})</yt:videoId>").matcher(entry);
    if(!vm.find())continue;
    JSONObject cand=new JSONObject();cand.put("vid",vm.group(1));
    Matcher tm=Pattern.compile("<title>(.*?)</title>",Pattern.DOTALL).matcher(entry);
    if(tm.find())cand.put("title",tm.group(1).replace("&amp;","&").replace("&quot;","\"").replace("&#39;","'").trim());
    Matcher pm=Pattern.compile("<published>(.*?)</published>").matcher(entry);
    if(pm.find()){long ms=parseDate(pm.group(1).trim());if(ms>0){cand.put("publishedMs",ms);
     long days=Math.max(0,(System.currentTimeMillis()-ms)/86400000L);
     cand.put("publishedText",days==0?"today":days==1?"1 day ago":days+" days ago");}}
    Matcher dm=Pattern.compile("<media:description>(.*?)</media:description>",Pattern.DOTALL).matcher(entry);
    if(dm.find())cand.put("desc",dm.group(1).replace("&amp;","&"));
    cand.put("channel",channelName==null?"":channelName);cand.put("channelId",channelId);
    out.add(cand);}}
  catch(Exception e){/* feed unavailable: search still runs */}
  if(!out.isEmpty())synchronized(feedCache){
   feedCache.put(channelId,new Object[]{System.currentTimeMillis(),new ArrayList<>(out)});}
  return out;}
 void mergeCand(Map<String,JSONObject> map,JSONObject cand){
  JSONObject prev=map.get(cand.optString("vid"));
  if(prev==null){map.put(cand.optString("vid"),cand);return;}
  try{
   if(prev.optInt("dur")==0&&cand.optInt("dur")>0)prev.put("dur",cand.optInt("dur"));
   if(prev.optLong("publishedMs")==0&&cand.optLong("publishedMs")>0){
    prev.put("publishedMs",cand.optLong("publishedMs"));
    if(prev.optString("publishedText").isEmpty())prev.put("publishedText",cand.optString("publishedText"));}
   if(prev.optString("channelId").isEmpty()&&!cand.optString("channelId").isEmpty())
    prev.put("channelId",cand.optString("channelId"));
   if(prev.optString("channel").isEmpty())prev.put("channel",cand.optString("channel"));
   if(cand.optString("desc").length()>prev.optString("desc").length())
    prev.put("desc",cand.optString("desc"));
   if(cand.optString("title").length()>prev.optString("title").length())
    prev.put("title",cand.optString("title"));}catch(Exception e){}}
 // Score on title + channel + upload date + length. -1 = clip/trailer/Short.
 double scoreCandidate(JSONObject s,JSONObject ep,String epTitle,Set<String> epTok,JSONObject cand){
  String ct=norm(cand.optString("title"));
  if((ct.contains("trailer")||ct.contains(" clip")||ct.contains("highlights")||ct.contains("#shorts"))
     &&!norm(ep.optString("t")).contains("trailer"))return -1;
  int epDur=episodeDuration(s,ep),cDur=cand.optInt("dur");
  if(epDur>600&&cDur>0&&cDur<180)return -1;
  Set<String> candTok=tokens(cand.optString("title"));
  double titleSim=Math.max(containment(epTok,candTok),
    containment(tokens(guestPart(epTitle)),candTok)*0.95);
  titleSim=Math.max(titleSim,containment(candTok,epTok)*0.9);
  if(!cand.optString("desc").isEmpty())
   titleSim=Math.max(titleSim,containment(epTok,tokens(cand.optString("desc")))*0.85);
  // Description evidence: distinctive words from the RSS episode
  // description turning up in the video title/description. Boilerplate
  // (podcast/author/title words) is removed first so generic show notes
  // cannot manufacture a match.
  Set<String> descTok=tokens(cleanDesc(ep.optString("desc")));
  descTok.removeAll(tokens(s.optString("title")+" "+s.optString("author")+" "+ep.optString("t")));
  descTok.removeIf(w->w.length()<4);
  if(descTok.size()>=4){
   Set<String> candAll=tokens(cand.optString("title")+" "+cand.optString("desc"));
   int hits=0;for(String w:descTok)if(candAll.contains(w))hits++;
   double descSim=hits>=7?0.72:hits>=5?0.62:hits>=4?0.52:hits>=3?0.42:hits>=2?0.3:0;
   titleSim=Math.max(titleSim,descSim);}
  String guest=guestPart(epTitle);
  if(guest.length()>3&&(ct.contains(norm(guest))||norm(cand.optString("desc")).contains(norm(guest))))
   titleSim=Math.max(titleSim,0.75);
  String en=episodeNumber(ep.optString("t")),cn=episodeNumber(cand.optString("title"));
  if(!en.isEmpty()&&!cn.isEmpty())titleSim=en.equals(cn)?Math.min(1,titleSim+0.2):titleSim*0.3;
  double chan=channelScore(s,cand);
  double date=dateScore(parseDate(ep.optString("date")),cand.optLong("publishedMs"));
  double dur=durationScoreFor(s,epDur,cDur);
  double wT=0.38,wC=0.27,wD=date>=0?0.20:0,wL=dur>=0?0.15:0;
  double score=Math.min(0.99,(wT*titleSim+wC*chan+wD*Math.max(0,date)+wL*Math.max(0,dur))/(wT+wC+wD+wL)+Math.max(0,cand.optDouble("txBoost")));
  // Multi-signal points (spec): date 35, episode no 30/-25, duration 25, token/guest 20, desc 10; cap 100
  int pts=0;long epMs=parseDate(ep.optString("date")),pubMs=cand.optLong("publishedMs");
  JSONObject learnedD=channelCache.optJSONObject(md5(s.optString("feed")));
  long delayMs=learnedD==null?0:learnedD.optLong("ytDelayMs",0);
  if(epMs>0&&pubMs>0){double hrs=Math.abs(pubMs-(epMs+delayMs))/3600000.0;
   pts+=hrs<=24?35:hrs<=48?25:hrs<=96?15:hrs<=168?5:0;}
  if(!en.isEmpty()&&!cn.isEmpty())pts+=en.equals(cn)?30:-25;
  if(epDur>0&&cDur>=180){int dd=Math.abs(epDur-cDur);pts+=dd<=120?25:dd<=300?15:dd<=600?5:0;}
  pts+=Math.round(20*Math.min(1,titleSim));
  if(descTok.size()>=4){Set<String> ca=tokens(cand.optString("title")+" "+cand.optString("desc"));
   int hh=0;for(String w:descTok)if(ca.contains(w))hh++;
   pts+=Math.min(10,hh*2);}
  if(titleSim>=0.80&&epMs>0&&pubMs>0&&Math.abs(pubMs-epMs)<=48*3600000L)pts=Math.max(pts,85);
  if(chan>=0.95&&!en.isEmpty()&&en.equals(cn)&&epMs>0&&pubMs>0&&Math.abs(pubMs-epMs)<=7*86400000L)pts=Math.max(pts,85);
  if(titleSim>=0.85&&epMs>0&&pubMs>0&&Math.abs(pubMs-epMs)<=48*3600000L)pts=Math.max(pts,85);
  if(chan>=0.95&&epMs>0&&pubMs>0&&epDur>0&&cDur>0&&((titleSim>=0.15||(!en.isEmpty()&&en.equals(cn)))&&Math.abs(pubMs-epMs)<=36*3600000L&&Math.abs(epDur-cDur)<=180||Math.abs(pubMs-epMs)<=18*3600000L&&Math.abs(epDur-cDur)<=90))pts=Math.max(pts,80);
  pts=Math.max(0,Math.min(100,pts));
  score=Math.max(score,pts/100.0);
  try{cand.put("matchPoints",pts);cand.put("score",score);cand.put("titleSim",titleSim);cand.put("chanScore",chan);
   cand.put("dateScore",date);cand.put("durScore",dur);}catch(Exception e){}
  return score;}
 List<JSONObject> rankedCands(JSONObject s,JSONObject ep,String epTitle,Set<String> epTok,
                              Map<String,JSONObject> map){
  List<JSONObject> ranked=new ArrayList<>();
  for(JSONObject cand:map.values())if(scoreCandidate(s,ep,epTitle,epTok,cand)>=0)ranked.add(cand);
  Collections.sort(ranked,(a,b)->Double.compare(b.optDouble("score"),a.optDouble("score")));
  return ranked;}
 // Seamless acceptance: a clear winner on the right channel with the right
 // upload date and a length that fits (allowing for RSS adverts) is accepted
 // even if the YouTube title is completely reworded. Manual pick only when
 // genuinely ambiguous.
 boolean confidentMatch(List<JSONObject> ranked){
  if(ranked.isEmpty())return false;
  JSONObject b=ranked.get(0);
  if(b.optInt("matchPoints")>=70)return true;
  double margin=ranked.size()>1?b.optDouble("score")-ranked.get(1).optDouble("score"):1;
  double title=b.optDouble("titleSim"),chan=b.optDouble("chanScore"),
         date=b.optDouble("dateScore"),dur=b.optDouble("durScore"),score=b.optDouble("score");
  // A same-day clip/short on the right channel must never steal the match:
  // if we know its length and it is nowhere near the episode length, it is
  // not this episode however close the upload time is.
  if(dur>=0&&dur<0.2&&title<0.9)return false;
  // Known-channel podcast but candidate is on a different channel:
  // only a near-exact title can overcome that.
  if(chan<=0.1&&title<0.95)return false;
  if(title>=0.9&&chan>=0.95)return true; // exact title, right channel
  // Transcript confirmation: distinctive episode phrases actually spoken
  // in the video. Only ever adds confidence — a missing/weak transcript
  // changes nothing, and date/length guards still apply.
  double tx=b.optDouble("txScore");
  if(tx>=0.85&&chan>=0.95&&dur>=0.45)return true;
  if(tx>=0.7&&chan>=0.5&&(date>=0.6||dur>=0.6)&&margin>=0.01)return true;
  if(title>=0.65&&chan>=0.95&&date>=0.8)return true;
  if(chan>=0.95&&date>=0.9&&dur>=0.7&&margin>=0.01)return true;
  // Bold release-date matching: YouTube titles often differ completely
  // from RSS titles, but episodes publish at near-identical times.
  // Date alone is not enough when length is unknown: same-day clips
  // on the right channel would otherwise steal the match (Rest Is
  // Football clip vs the not-yet-posted episode video).
  if(chan>=0.95&&date>=0.88&&margin>=0.02&&dur>=0.45)return true;
  if(chan>=0.95&&date>=0.72&&dur>=0.45&&margin>=0.03)return true;
  if(chan>=0.5&&date>=0.97&&dur>=0.7&&margin>=0.03)return true;
  if(date>=0.97&&title>=0.3&&margin>=0.04)return true;
  if(title>=0.8&&chan>=0.2&&score>=0.65)return true;
  if(chan>=0.95&&date>=0.88&&dur>=0.7&&title>=0.12&&margin>=0.05)return true;
  if(chan>=0.95&&date>=0.97&&dur>=0.45&&title>=0.2&&margin>=0.08)return true;
  if(chan>=0.95&&title>=0.34&&(date>=0.6||dur>=0.7)&&score>=0.55)return true;
  if(score>=0.72&&title>=0.4&&margin>=0.04)return true;
  if(score>=0.62&&title>=0.25&&margin>=0.08)return true;
  if(title>=0.45&&score>=0.58)return true;
  return false;}
 // Exact length / upload time / description from the watch page, for
 // candidates search/channel-feed data left incomplete. This turns a
 // coarse "3 days ago, unknown length" into precise date+length evidence.
 void ytVideoDetails(JSONObject cand){
  if(cand.optInt("dur")>0&&cand.optLong("publishedMs")>0)return;
  // Innertube player endpoint: exact length/author/description, where
  // the watch page no longer reliably carries lengthSeconds. This is
  // what separates the episode from same-day Shorts/clips (unknown
  // length) on the right channel, for every podcast.
  try{
   if(ytApiKey==null){String home=ytFetch("https://www.youtube.com/?hl=en&gl=GB",null);
    Matcher km=Pattern.compile("\"INNERTUBE_API_KEY\":\"([^\"]+)\"").matcher(home);
    if(km.find())ytApiKey=km.group(1);}
   JSONObject body=new JSONObject();
   body.put("context",new JSONObject().put("client",new JSONObject()
    .put("clientName","WEB").put("clientVersion","2.20241201.00.00")
    .put("hl","en").put("gl","GB")));
   body.put("videoId",cand.optString("vid"));
   String out=ytFetch("https://www.youtube.com/youtubei/v1/player?"
    +(ytApiKey!=null?"key="+ytApiKey+"&":"")+"prettyPrint=false",body.toString());
   Matcher lm2=Pattern.compile("\"lengthSeconds\":\"(\\d+)\"").matcher(out);
   if(lm2.find())cand.put("dur",Integer.parseInt(lm2.group(1)));
   Matcher am=Pattern.compile("\"author\":\"((?:[^\"\\\\]|\\\\.)*)\"").matcher(out);
   if(am.find()&&cand.optString("channel").isEmpty())
    cand.put("channel",unesc(am.group(1)));
   Matcher dm2=Pattern.compile("\"shortDescription\":\"((?:[^\"\\\\]|\\\\.)*)\"").matcher(out);
   if(dm2.find()){String d=unesc(dm2.group(1));
    if(d.length()>cand.optString("desc").length())
     cand.put("desc",d.length()>1500?d.substring(0,1500):d);}
   // Length known is enough: fetching the multi-MB watch page just
   // for an exact publish time is exactly the kind of extra traffic
   // that gets search rate-limited.
   if(cand.optInt("dur")>0)return;
  }catch(Exception e){/* fall through to watch page */}
  try{String url="https://www.youtube.com/watch?v="+cand.optString("vid")+"&hl=en&gl=GB";
   HttpURLConnection c=(HttpURLConnection)new URL(url).openConnection();
   c.setRequestProperty("User-Agent","Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0 Safari/537.36");
   c.setRequestProperty("Accept-Language","en-GB,en;q=0.9");
   c.setRequestProperty("Cookie","CONSENT=YES+1; SOCS=CAI");
   c.setConnectTimeout(4000);c.setReadTimeout(4000);
   BufferedReader r=new BufferedReader(new InputStreamReader(c.getInputStream(),"UTF-8"));
   StringBuilder sb=new StringBuilder();char[] buf=new char[16384];int n;
   while((n=r.read(buf))>0){sb.append(buf,0,n);if(sb.length()>3000000)break;}
   String html=sb.toString();
   Matcher lm=Pattern.compile("\"lengthSeconds\":\"(\\d+)\"").matcher(html);
   if(lm.find()&&cand.optInt("dur")==0)cand.put("dur",Integer.parseInt(lm.group(1)));
   Matcher pm=Pattern.compile("\"(?:publishDate|uploadDate)\":\"([^\"]+)\"").matcher(html);
   if(pm.find()&&cand.optLong("publishedMs")==0){
    long ms=parseDate(pm.group(1));
    if(ms>0){cand.put("publishedMs",ms);
     long days=Math.max(0,(System.currentTimeMillis()-ms)/86400000L);
     cand.put("publishedText",days==0?"today":days==1?"1 day ago":days+" days ago");}}
   Matcher dm=Pattern.compile("\"shortDescription\":\"((?:[^\"\\\\]|\\\\.)*)\"").matcher(html);
   if(dm.find()){String d=unesc(dm.group(1));
    if(d.length()>cand.optString("desc").length())
     cand.put("desc",d.length()>1500?d.substring(0,1500):d);}
  }catch(Exception e){/* enrichment is best-effort */}
  // The watch page no longer reliably carries lengthSeconds, but search
  // results do carry lengthText: look the exact title up and copy the
  // duration across for the same video id.
  if(cand.optInt("dur")==0&&!cand.optString("title").isEmpty()){
   try{for(JSONObject hit:ytSearch(cand.optString("title")))
     if(hit.optString("vid").equals(cand.optString("vid"))){
      if(hit.optInt("dur")>0)cand.put("dur",hit.optInt("dur"));
      if(cand.optLong("publishedMs")==0&&hit.optLong("publishedMs")>0){
       cand.put("publishedMs",hit.optLong("publishedMs"));
       cand.put("publishedText",hit.optString("publishedText"));}
      break;}}catch(Exception e){}}}
 // How long a "no match yet" is trusted. Fresh episodes are rechecked
 // often because the video often posts hours after the RSS audio; older
 // episodes back off so scanning stays cheap. This is what lets a match
 // appear by itself once YouTube catches up.
 long missRetryMs(JSONObject ep){
  long epMs=parseDate(ep.optString("date"));
  long age=epMs>0?System.currentTimeMillis()-epMs:Long.MAX_VALUE;
  if(age<2*86400000L)return 45*60000L;
  if(age<7*86400000L)return 3*3600000L;
  if(age<30*86400000L)return 12*3600000L;
  return 86400000L;}
 boolean missDue(JSONObject ep){
  JSONObject c=videoCache.optJSONObject(epKey(ep));
  return c==null||!c.optBoolean("none")
   ||System.currentTimeMillis()-c.optLong("ts")>=missRetryMs(ep);}
 // ---- Transcript-assisted matching (v2.19, conservative) ----
 // For close calls only, the spoken transcript of the top few plausible
 // candidates is checked for distinctive episode phrases (guest, title
 // phrases, chapter labels, quoted/capitalised description phrases).
 // It can only BOOST a candidate: no captions, a blocked fetch or a weak
 // transcript leaves scores, suggestions and timestamps exactly as they
 // were. Fetches are paced, capped per episode, cached in memory, and
 // failures are negative-cached so a captionless video is not refetched
 // on every scan.
 final Map<String,JSONObject> txCache=new LinkedHashMap<>();
 long lastTxFetchMs=0;
 JSONObject txNegative(){try{return new JSONObject(prefs().getString("txNeg","{}"));}
  catch(Exception e){return new JSONObject();}}
 void txMarkNegative(String vid,long ttlMs){
  try{JSONObject neg=txNegative();
   neg.put(vid,System.currentTimeMillis()+ttlMs);
   // Keep the negative cache small.
   if(neg.length()>200){List<String> keys=new ArrayList<>();
    Iterator<String> it=neg.keys();while(it.hasNext())keys.add(it.next());
    for(int i=0;i<keys.size()-200;i++)neg.remove(keys.get(i));}
   prefs().edit().putString("txNeg",neg.toString()).apply();}catch(Exception e){}}
 // Returns {text: normalised transcript, segs: [[sec,"norm text"],...]}
 // or null. English captions only (manual preferred over auto-generated).
 JSONObject fetchTranscript(String vid){
  if(vid==null||vid.isEmpty())return null;
  synchronized(txCache){JSONObject hit=txCache.get(vid);if(hit!=null)return hit;}
  if(txNegative().optLong(vid)>System.currentTimeMillis())return null;
  try{
   long wait=lastTxFetchMs+1500-System.currentTimeMillis();
   if(wait>0)Thread.sleep(wait);
   lastTxFetchMs=System.currentTimeMillis();
   // The ANDROID Innertube client returns caption tracks whose timedtext
   // URLs actually serve content; the WEB client's are token-gated and
   // return empty (verified live 21 Dec 2026).
   JSONObject body=new JSONObject();
   body.put("context",new JSONObject().put("client",new JSONObject()
    .put("clientName","ANDROID").put("clientVersion","20.10.38")
    .put("hl","en").put("gl","GB").put("androidSdkVersion",30)
    .put("osName","Android").put("osVersion","11")));
   body.put("videoId",vid);
   String out=ytFetch("https://www.youtube.com/youtubei/v1/player?prettyPrint=false",
    body.toString());
   JSONObject player=new JSONObject(out);
   JSONArray tracks=player.optJSONObject("captions")==null?null
    :player.optJSONObject("captions")
      .optJSONObject("playerCaptionsTracklistRenderer")==null?null
    :player.optJSONObject("captions")
      .optJSONObject("playerCaptionsTracklistRenderer")
      .optJSONArray("captionTracks");
   String baseUrl=null;boolean baseAsr=true;
   if(tracks!=null)for(int i=0;i<tracks.length();i++){
    JSONObject t=tracks.optJSONObject(i);if(t==null)continue;
    String lang=t.optString("languageCode");
    if(!lang.equals("en")&&!lang.startsWith("en-"))continue;
    boolean asr="asr".equals(t.optString("kind"));
    if(baseUrl==null||(baseAsr&&!asr)){baseUrl=t.optString("baseUrl");baseAsr=asr;}
    if(!asr)break;}
   if(baseUrl==null||baseUrl.isEmpty()){txMarkNegative(vid,24*3600000L);return null;}
   wait=lastTxFetchMs+800-System.currentTimeMillis();
   if(wait>0)Thread.sleep(wait);
   lastTxFetchMs=System.currentTimeMillis();
   String cap=ytFetch(baseUrl+(baseUrl.contains("?")?"&":"?")+"fmt=json3",null);
   if(cap==null||cap.trim().isEmpty()){txMarkNegative(vid,3600000L);return null;}
   JSONArray segs=new JSONArray();StringBuilder text=new StringBuilder();
   if(cap.trim().startsWith("{")){
    JSONArray events=new JSONObject(cap).optJSONArray("events");
    if(events!=null)for(int i=0;i<events.length();i++){
     JSONObject e=events.optJSONObject(i);if(e==null)continue;
     JSONArray parts=e.optJSONArray("segs");if(parts==null)continue;
     StringBuilder seg=new StringBuilder();
     for(int j=0;j<parts.length();j++)
      seg.append(parts.optJSONObject(j)==null?"":parts.optJSONObject(j).optString("utf8"));
     String nt=norm(seg.toString());
     if(!nt.isEmpty()){segs.put(new JSONArray().put(e.optLong("tStartMs")/1000).put(nt));
      text.append(' ').append(nt);}}}
   else{ // srv3 XML: <p t="ms" d="ms">words</p>
    Matcher pm=Pattern.compile("<p t=\"(\\d+)\"[^>]*>(.*?)</p>",Pattern.DOTALL).matcher(cap);
    while(pm.find()){
     String raw=pm.group(2).replaceAll("<[^>]+>"," ")
      .replace("&#39;","'").replace("&quot;","\"").replace("&amp;","&")
      .replace("&lt;","<").replace("&gt;",">").replace("&nbsp;"," ");
     String nt=norm(raw);
     if(!nt.isEmpty()){segs.put(new JSONArray()
       .put(Long.parseLong(pm.group(1))/1000).put(nt));
      text.append(' ').append(nt);}
     if(text.length()>700000)break;}}
   if(segs.length()<20||text.length()<500){txMarkNegative(vid,24*3600000L);return null;}
   JSONObject tx=new JSONObject();
   tx.put("text"," "+text.toString().trim()+" ");tx.put("segs",segs);
   synchronized(txCache){txCache.put(vid,tx);
    while(txCache.size()>8){Iterator<String> it=txCache.keySet().iterator();
     it.next();it.remove();}}
   return tx;
  }catch(Exception e){txMarkNegative(vid,3600000L);return null;}}
 // Distinctive phrases from the RSS episode: [phrase, weight] pairs.
 // Podcast/author/channel boilerplate and generic calls-to-action are
 // excluded so they cannot manufacture a match.
 List<Object[]> episodePhrases(JSONObject s,JSONObject ep,String epTitle){
  Map<String,Double> phrases=new LinkedHashMap<>();
  Set<String> boiler=tokens(s.optString("title")+" "+s.optString("author"));
  String[] generic={"subscribe","follow us","social media","patreon","sponsor",
   "advert","promo code","link in the description","new episode","every week",
   "thank you for listening","thanks for listening","check out","find us on"};
  java.util.function.BiConsumer<String,Double> add=(raw,w)->{
   String n=norm(raw);
   if(n.length()<5||phrases.size()>=60)return;
   Set<String> t=tokens(n);
   if(t.size()<2)return;
   boolean allBoiler=true;for(String x:t)if(!boiler.contains(x)){allBoiler=false;break;}
   if(allBoiler)return;
   for(String g:generic)if(n.contains(g))return;
   Double prev=phrases.get(n);
   if(prev==null||w>prev)phrases.put(n,w);};
  String guest=guestPart(epTitle);
  if(guest!=null&&!guest.equals(epTitle))add.accept(guest,3.0);
  // Title bigrams/trigrams in order.
  List<String> tw=new ArrayList<>();
  for(String w:norm(epTitle).split(" "))if(w.length()>2)tw.add(w);
  for(int i=0;i+2<tw.size();i++)
   add.accept(tw.get(i)+" "+tw.get(i+1)+" "+tw.get(i+2),2.0);
  for(int i=0;i+1<tw.size();i++)
   if(tw.get(i).length()>=4&&tw.get(i+1).length()>=4)
    add.accept(tw.get(i)+" "+tw.get(i+1),1.5);
  String desc=cleanDesc(ep.optString("desc"));
  // Quoted phrases and chapter labels in the notes.
  Matcher qm=Pattern.compile("[\"“]([^\"”]{8,80})[\"”]").matcher(desc);
  while(qm.find())add.accept(qm.group(1),2.0);
  for(String line:desc.split("\n")){
   Matcher cm=Pattern.compile("^\\s*[\\[(]?(?:\\d{1,2}:)?\\d{1,2}:\\d{2}[\\])]?\\s*[-–—:.)]*\\s*(.+)$").matcher(line);
   if(cm.find()&&!isAdLabel(cm.group(1)))add.accept(cm.group(1),2.0);}
  // Capitalised sequences (names, places, titles) in the description.
  Matcher nm=Pattern.compile("\\b([A-Z][\\p{L}'-]+(?:\\s+(?:of|the|and|de)\\s+|\\s+)[A-Z][\\p{L}'-]+(?:\\s+[A-Z][\\p{L}'-]+){0,2})\\b").matcher(desc);
  while(nm.find())add.accept(nm.group(1),1.5);
  List<Object[]> out=new ArrayList<>();
  for(Map.Entry<String,Double> e:phrases.entrySet())
   out.add(new Object[]{e.getKey(),e.getValue()});
  return out;}
 // Rare long description words as weak supporting evidence.
 Set<String> episodeRareWords(JSONObject s,JSONObject ep){
  Set<String> words=tokens(cleanDesc(ep.optString("desc")));
  words.removeAll(tokens(s.optString("title")+" "+s.optString("author")
   +" "+ep.optString("t")));
  words.removeIf(w->w.length()<7);
  return words;}
 // Check top plausible candidates; returns how many got a boost.
 int transcriptEnrich(JSONObject s,JSONObject ep,String epTitle,
                      List<JSONObject> ranked,boolean manual){
  List<Object[]> phrases=episodePhrases(s,ep,epTitle);
  if(phrases.size()<2)return 0;
  Set<String> rare=episodeRareWords(s,ep);
  int checked=0,boosted=0;
  for(JSONObject cand:ranked){
   if(checked>=(manual?3:2))break;
   // Plausible candidates only: right/likely channel or decent score,
   // not a known clip, not weeks away from the release date.
   double chan=cand.optDouble("chanScore"),score=cand.optDouble("score"),
          date=cand.optDouble("dateScore",-1),dur=cand.optDouble("durScore",-1);
   if(chan<0.5&&score<0.4)continue;
   if(dur>=0&&dur<0.15)continue;
   if(date>=0&&date<0.1)continue;
   if(cand.optDouble("txScore")>0)continue;
   checked++;
   JSONObject tx=fetchTranscript(cand.optString("vid"));
   if(tx==null)continue;
   String text=tx.optString("text");
   double weighted=0;int hits=0;int introSec=0;
   JSONArray segs=tx.optJSONArray("segs");
   for(Object[] ph:phrases){
    String phrase=(String)ph[0];
    if(text.contains(" "+phrase+" ")||text.contains(" "+phrase)){
     weighted+=(Double)ph[1];hits++;
     // Diagnostic intro estimate: first time a strong phrase is spoken
     // in the opening minutes. Never applied to timestamps in v2.19 —
     // the audio may have its own intro, so this is shown, not used.
     if(introSec==0&&(Double)ph[1]>=2.0&&segs!=null)
      for(int i=0;i<segs.length();i++){JSONArray seg=segs.optJSONArray(i);
       if(seg==null)continue;long at=seg.optLong(0);
       if(at>180)break;
       if((" "+seg.optString(1)+" ").contains(" "+phrase+" ")
          ||seg.optString(1).contains(phrase)){if(at>=5)introSec=(int)at;break;}}}}
   int rareHits=0;
   for(String w:rare)if(text.contains(" "+w+" "))rareHits++;
   weighted+=Math.min(1.6,rareHits*0.4);
   double txScore=1-Math.exp(-weighted/6.0);
   // A transcript from a video uploaded far from the release is weaker
   // evidence (same guest/topic in a neighbouring episode).
   if(date>=0&&date<0.25)txScore*=0.6;
   double boost=txScore>=0.75?0.12:txScore>=0.55?0.09
    :txScore>=0.35?0.05:txScore>=0.2?0.02:0;
   try{cand.put("txScore",txScore);cand.put("txHits",hits);
    cand.put("txIntroSec",introSec);
    if(boost>0){cand.put("txBoost",boost);boosted++;}}catch(Exception e){}}
  return boosted;}
 void matchDiag(JSONObject s,JSONObject ep,boolean feedTried,int cands,
                List<JSONObject> ranked,String outcome){
  try{String top=ranked==null||ranked.isEmpty()?"none"
    :ranked.get(0).optString("title")+" (score "
     +String.format(Locale.UK,"%.2f",ranked.get(0).optDouble("score"))
     +(ranked.get(0).optDouble("txScore")>0?", transcript "
       +Math.round(ranked.get(0).optDouble("txScore")*100)+"%":"")+")";
   prefs().edit().putString("matchDiag",s.optString("title")+" — "
    +ep.optString("t")+"\nfeed:"+(feedTried?"yes":"no")+" candidates:"+cands
    +" searchBackoff:"+(System.currentTimeMillis()<ytSearchFailUntil?"yes":"no")
    +"\ntop: "+top+"\n"+outcome).apply();}catch(Exception e){}}
 // Returns videoId or null. force=true ignores a cached miss (manual Find).
 String findVideo(JSONObject s,JSONObject ep,boolean force){return findVideo(s,ep,force,false,null);}
 // pickerOut (manual Find only) receives THIS episode's candidates.
 // Background scans pass null and can never touch a manual picker.
 String findVideo(JSONObject s,JSONObject ep,boolean force,boolean forcePick,
                  List<JSONObject> pickerOut){
  if(pickerOut!=null){pickerOut.clear();ytSearchFailUntil=0;
   synchronized(resolveTried){resolveTried.remove(md5(s.optString("feed")));}}
  String key=epKey(ep);JSONObject cached=videoCache.optJSONObject(key);
  if(!forcePick&&cached!=null&&!cached.optString("vid").isEmpty()){applyVideo(ep,cached);return cached.optString("vid");}
  if(!force&&cached!=null&&cached.optBoolean("none")
     &&System.currentTimeMillis()-cached.optLong("ts")<missRetryMs(ep))return null;
  String directId=ytId(ep.optString("link"));if(directId==null)directId=ytId(ep.optString("desc"));
  if(directId!=null&&!forcePick){try{JSONObject dh=new JSONObject();dh.put("vid",directId);ytVideoDetails(dh);
    int rssD=episodeDuration(s,ep),vidD=dh.optInt("dur");
    String hay=(ep.optString("desc")+" "+ep.optString("link")).toLowerCase(Locale.UK);
    boolean explicit=hay.contains("watch the full episode")||hay.contains("youtube version")||hay.contains("video episode");
    boolean durOk=rssD<=0||vidD==0||vidD>=rssD*0.6;
    boolean clipBad=rssD>=1800&&vidD>0&&vidD<300;
    if((durOk&&!clipBad)||explicit){dh.put("matchPoints",100);videoCache.put(key,dh);applyVideo(ep,dh);save();return directId;}}
   catch(Exception e){}}
  Map<String,JSONObject> candById=new LinkedHashMap<>();
  try{
   String known=knownChannel(s.optString("title"));
   JSONObject learnedHint=channelCache.optJSONObject(md5(s.optString("feed")));
   String channelHint=known!=null?known:(learnedHint!=null&&!learnedHint.optString("channel").isEmpty()
     ?learnedHint.optString("channel"):s.optString("title"));
   String epTitle=cleanEpTitle(s,ep);
   Set<String> epTok=tokens(epTitle);epTok.removeAll(tokens(s.optString("title")));
   if(epTok.size()<3)epTok=tokens(ep.optString("t"));
   boolean searchedOk=false,feedTried=false;
   String kid=knownChannelId(s.optString("title"));
   JSONObject learned0=channelCache.optJSONObject(md5(s.optString("feed")));
   if(kid==null&&learned0!=null)kid=learned0.optString("channelId");
   if(kid==null||kid.isEmpty())kid=resolveChannelId(s);
   if(kid!=null&&!kid.isEmpty()){feedTried=true;
    for(JSONObject cand:ytChannelFeed(kid,channelHint))mergeCand(candById,cand);
    if(!candById.isEmpty())searchedOk=true;}
   List<JSONObject> ranked=rankedCands(s,ep,epTitle,epTok,candById);
   boolean channelKnown=kid!=null&&!kid.isEmpty()&&!candById.isEmpty();
   if(!confidentMatch(ranked)&&(pickerOut!=null||!channelKnown)){
    List<String> queries=new ArrayList<>();
    // Short query first: long full-title queries are what YouTube
    // answered with empty AI-chat pages. Channel + first distinctive
    // title words finds the episode; full title is a later fallback.
    // Title words IN ORDER (a HashSet scrambled them into nonsense
    // queries), skipping stretched-letter junk like "reeeeeeeall".
    List<String> tw=new ArrayList<>();
    for(String w:norm(epTitle).split(" "))
     if(w.length()>2&&!tokens(channelHint).contains(w)&&!tw.contains(w)
        &&!w.matches(".*(.)\\1{3,}.*"))tw.add(w);
    if(pickerOut!=null){ytSearchFailUntil=0;queries.add("\""+epTitle+"\"");queries.add(epTitle);}
    if(!tw.isEmpty())queries.add(channelHint+" "
     +String.join(" ",tw.subList(0,Math.min(6,tw.size()))));
    queries.add(channelHint+" "+epTitle);
    // Channel name alone surfaces the channel's latest uploads even when
    // the YouTube title shares no words with the RSS title (Football
    // Ramble "Flailure" vs its reworded YouTube title).
    if(known!=null)queries.add(channelHint);
    if(known!=null&&!norm(known).equals(norm(s.optString("title"))))
     queries.add(s.optString("title"));
    String author=s.optString("author");
    if(!author.isEmpty()&&!norm(author).equals(norm(channelHint))
       &&!norm(author).equals(norm(s.optString("title"))))
     queries.add(author+" "+epTitle);
    queries.add("\""+epTitle+"\"");
    String guest=guestPart(epTitle);
    if(!guest.equals(epTitle)&&guest.length()>2){queries.add(channelHint+" "+guest);
     queries.add("\""+guest+"\" "+channelHint);}
    Set<String> descTok=tokens(cleanDesc(ep.optString("desc")));
    descTok.removeAll(tokens(s.optString("title")+" "+ep.optString("t")));
    descTok.removeIf(w->w.length()<5);
    if(descTok.size()>=3){List<String> dt=new ArrayList<>(descTok);
     queries.add(channelHint+" "+String.join(" ",dt.subList(0,Math.min(4,dt.size()))));}
    String en=episodeNumber(ep.optString("t"));
    if(!en.isEmpty())queries.add(channelHint+" episode "+en);
    long epMsQ=parseDate(ep.optString("date"));
    if(epMsQ>0)queries.add(channelHint+" "
      +new java.text.SimpleDateFormat("MMMM yyyy",Locale.UK).format(new Date(epMsQ)));
    if(!epTitle.equals(ep.optString("t")))queries.add(s.optString("title")+" "+ep.optString("t"));
    queries=new ArrayList<>(new LinkedHashSet<>(queries));
    // Few searches, stopped early. Firing every query for every
    // episode is what got search rate-limited, after which no
    // episode could match or even produce suggestions. Background
    // scans get 3 queries, manual Find 6, and both stop as soon as
    // a right-channel candidate with a similar title is in hand —
    // enrichment + the picker do the rest.
    int maxQueries=pickerOut!=null?3:2,qn=0;
    for(String q:queries){if(qn>=maxQueries)break;qn++;
     try{List<JSONObject> hits=ytSearch(q);
      for(JSONObject cand:hits)mergeCand(candById,cand);
      if(!hits.isEmpty())searchedOk=true;}
     catch(Exception qe){
      if(System.currentTimeMillis()<ytSearchFailUntil)break;
      continue;} // one failed search != no results
     ranked=rankedCands(s,ep,epTitle,epTok,candById);
     if(confidentMatch(ranked))break;
     if(qn>=2&&!ranked.isEmpty()
        &&ranked.get(0).optDouble("chanScore")>=0.95
        &&ranked.get(0).optDouble("titleSim")>=0.5)break;
     if(!feedTried&&!ranked.isEmpty()&&ranked.get(0).optDouble("chanScore")>=0.95
        &&!ranked.get(0).optString("channelId").isEmpty()){
      feedTried=true;
      for(JSONObject cand:ytChannelFeed(ranked.get(0).optString("channelId"),
           ranked.get(0).optString("channel")))mergeCand(candById,cand);
      ranked=rankedCands(s,ep,epTitle,epTok,candById);
      if(confidentMatch(ranked))break;}}}
   // Enrich leading candidates with exact length/upload time before
   // deciding: channel-feed candidates carry no duration, and duration
   // is what separates the episode from same-day clips/shorts. Also
   // runs when a match looks confident but its length is still unknown.
   boolean needEnrich=!confidentMatch(ranked)
    ||(!ranked.isEmpty()&&ranked.get(0).optInt("dur")==0
       &&episodeDuration(s,ep)>600);
   if(needEnrich){
    int enriched=0;
    for(JSONObject cand:ranked){if(enriched>=(forcePick?6:4))break;
     if(cand.optDouble("chanScore")<0.5&&cand.optDouble("score")<0.3
        &&pickerScore(s,ep,cand)<0.3)continue;
     if(cand.optInt("dur")==0||cand.optLong("publishedMs")==0){
      ytVideoDetails(cand);enriched++;}}
    if(enriched>0)ranked=rankedCands(s,ep,epTitle,epTok,candById);}
   // Transcript tie-breaker for close calls only: if the match is not
   // already confident (or the top two are neck-and-neck, or this is a
   // manual picker), check the spoken transcript of the top few
   // plausible candidates against distinctive episode phrases. This can
   // only boost a candidate — never demote, remove or empty suggestions
   // — and any failure (no captions, blocked) leaves matching exactly
   // as it was.
   try{double margin=ranked.size()>1
      ?ranked.get(0).optDouble("score")-ranked.get(1).optDouble("score"):1;
    if(!ranked.isEmpty()&&(forcePick||!confidentMatch(ranked)||margin<0.08)){
     if(transcriptEnrich(s,ep,epTitle,ranked,forcePick)>0)
      ranked=rankedCands(s,ep,epTitle,epTok,candById);}}
   catch(Exception e){/* transcript is best-effort only */}
   // Learn the channel from any right-channel candidate, even without
   // a confident match: next episode then goes straight to the
   // channel's upload feed and may not need search at all.
   for(JSONObject cand:ranked){
    if(cand.optDouble("chanScore")>=0.9&&!cand.optString("channelId").isEmpty()){
     learnChannel(s,cand.optString("channel"),cand.optString("channelId"));break;}}
   matchDiag(s,ep,feedTried,candById.size(),ranked,
    !forcePick&&confidentMatch(ranked)?"auto-matched":"no confident match");
   if((!forcePick||(!ranked.isEmpty()&&ranked.get(0).optInt("matchPoints")>=85))&&confidentMatch(ranked)){
    JSONObject best=ranked.get(0);
    rememberMatch(s,ep,best,false);
    return best.optString("vid");}
   // Picker set: wider than before (up to 8) but junk-filtered and
   // picker-ranked, so the right video is there and near the top even
   // when search results were a bit off. Only a manual request gets a
   // picker list at all.
   if(pickerOut!=null){
    List<JSONObject> picker=new ArrayList<>(ranked);
    Collections.sort(picker,(a,b)->Double.compare(pickerScore(s,ep,b),pickerScore(s,ep,a)));
    for(JSONObject cand:picker){if(pickerOut.size()>=8)break;
     double ps=pickerScore(s,ep,cand);
     boolean plausible=ps>=0.28
       ||(cand.optDouble("chanScore")>=0.95&&cand.optDouble("dateScore")>=0.7)
       ||cand.optDouble("titleSim")>=0.45;
     if(forcePick?ps>=0.12:plausible)pickerOut.add(cand);}
    // Manual Find must never show an empty picker unless there are
    // truly no candidates at all: top up with the best-ranked
    // remaining videos, including ones scored as clips, rather than
    // falling through to the bare "couldn't match" box.
    // Weak hints still get suggested: top up with the remaining
    // candidates closest in upload date to the episode (same-channel
    // first), even if their titles look nothing alike. Auto-match
    // confidence is separate — these are for the user to judge.
    List<JSONObject> rest=new ArrayList<>(candById.values());
    rest.removeAll(pickerOut);
    final long epMsTop=parseDate(ep.optString("date"));
    Collections.sort(rest,(a,b)->{
     int ca=a.optDouble("chanScore")>=0.9?0:1,cb=b.optDouble("chanScore")>=0.9?0:1;
     if(ca!=cb)return ca-cb;
     long da=a.optLong("publishedMs")>0&&epMsTop>0?Math.abs(a.optLong("publishedMs")-epMsTop):Long.MAX_VALUE;
     long db=b.optLong("publishedMs")>0&&epMsTop>0?Math.abs(b.optLong("publishedMs")-epMsTop):Long.MAX_VALUE;
     return Long.compare(da,db);});
    for(JSONObject cand:rest){if(pickerOut.size()>=8)break;
     try{if(cand.optDouble("chanScore")>=0.9)cand.put("closestUpload",true);}catch(Exception e){}
     pickerOut.add(cand);}
    // Last resort: search produced nothing (rate-limited/blocked),
    // but the channel's own upload feed usually still answers.
    // Show its latest uploads as suggestions rather than an empty
    // box — the episode video is very often among them.
    if(pickerOut.isEmpty()){
     String feedId=kid;
     JSONObject learned1=channelCache.optJSONObject(md5(s.optString("feed")));
     if((feedId==null||feedId.isEmpty())&&learned1!=null)
      feedId=learned1.optString("channelId");
     if(feedId!=null&&!feedId.isEmpty()){
      List<JSONObject> feed=ytChannelFeed(feedId,channelHint);
      for(JSONObject cand:feed)scoreCandidate(s,ep,epTitle,epTok,cand);
      final long epMsFeed=parseDate(ep.optString("date"));
      Collections.sort(feed,(a,b)->{
       long da=a.optLong("publishedMs")>0&&epMsFeed>0?Math.abs(a.optLong("publishedMs")-epMsFeed):Long.MAX_VALUE;
       long db=b.optLong("publishedMs")>0&&epMsFeed>0?Math.abs(b.optLong("publishedMs")-epMsFeed):Long.MAX_VALUE;
       return Long.compare(da,db);});
      for(JSONObject cand:feed){if(pickerOut.size()>=8)break;
       try{cand.put("closestUpload",true);}catch(Exception e){}
       pickerOut.add(cand);}}}}
   if(!searchedOk)return null;
  }catch(Exception e){
   // Even on failure, show whatever candidates were gathered rather
   // than an empty box — unless there truly are none.
   if(pickerOut!=null&&pickerOut.isEmpty())
    for(JSONObject cand:candById.values()){
     if(pickerOut.size()>=8)break;pickerOut.add(cand);}
   return null;}
  // no miss cache: background retries next load
  return null;}
 void applyVideo(JSONObject ep,JSONObject hit){try{
  ep.put("video","https://www.youtube.com/watch?v="+hit.optString("vid"));
  if(!hit.optString("channel").isEmpty())ep.put("videoChannel",hit.optString("channel"));}catch(Exception e){}}
 void queueScanRefresh(){if(scanRefreshQueued)return;scanRefreshQueued=true;
  h.postDelayed(()->{scanRefreshQueued=false;refreshScreen();},2500);} // batch badge updates
 void scanEpisodes(List<JSONObject[]> pairs){
  if(!prefs().getBoolean("autoVideo",true))return;
  // Newest episodes first across ALL subscriptions. Previously the first
  // 10 subscriptions in list order filled the queue every time, so newer
  // episodes from every other podcast were never auto-checked at all.
  List<JSONObject[]> sorted=new ArrayList<>(pairs);
  Collections.sort(sorted,(a,b)->Long.compare(
   parseDate(b[1].optString("date")),parseDate(a[1].optString("date"))));
  int queued=0;
  for(JSONObject[] pair:sorted){if(queued>=30)break;JSONObject s=pair[0],ep=pair[1];
   if(audioOnly(s))continue;
   if(!ep.optString("video").isEmpty())continue;
   JSONObject hit=videoCache.optJSONObject(epKey(ep));
   if(hit!=null&&!hit.optString("vid").isEmpty()){applyVideo(ep,hit);continue;}
   if(!missDue(ep))continue; // recheck later; does not use a queue slot
   String key=epKey(ep);if(!scanning.add(key))continue;queued++;
   scanEx.execute(()->{try{String found=findVideo(s,ep,false);
     if(found!=null)runOnUiThread(this::queueScanRefresh);
     Thread.sleep(1500);}catch(Exception e){}finally{scanning.remove(key);}});}}
 void scanPodcast(JSONObject s,int limit){JSONArray e=s.optJSONArray("eps");if(e==null)return;
  List<JSONObject[]> pairs=new ArrayList<>();
  for(int j=0;j<Math.min(limit,e.length());j++)pairs.add(new JSONObject[]{s,e.optJSONObject(j)});
  scanEpisodes(pairs);}
 void scanLatest(){List<JSONObject[]> pairs=new ArrayList<>();
  for(int i=0;i<subs.length();i++){JSONObject s=subs.optJSONObject(i);JSONArray e=s.optJSONArray("eps");if(e==null)continue;
   for(int j=0;j<Math.min(2,e.length());j++)pairs.add(new JSONObject[]{s,e.optJSONObject(j)});}
  scanEpisodes(pairs);}
 // Reapply remembered matches after a feed refresh/load replaced the
 // episode objects (the match lives in videoCache, not in the RSS feed).
 void applyCachedVideos(){
  try{java.util.Iterator<String> it=videoCache.keys();while(it.hasNext()){String k=it.next();
   JSONObject hit=videoCache.optJSONObject(k);if(hit!=null&&hit.optInt("videoDur")>0&&hit.optInt("videoDur")<300&&hit.optInt("rssDur")>1200)it.remove();}}catch(Exception e){}
  for(int i=0;i<subs.length();i++){JSONObject su=subs.optJSONObject(i);
   if(su==null)continue;JSONArray ea=su.optJSONArray("eps");if(ea==null)continue;
   for(int j=0;j<ea.length();j++){JSONObject ep=ea.optJSONObject(j);
    if(ep==null||!ep.optString("video").isEmpty())continue;
    JSONObject hit=videoCache.optJSONObject(epKey(ep));
    if(hit==null||hit.optString("vid").isEmpty())hit=videoCache.optJSONObject(altEpKey(ep));
    if(hit!=null&&!hit.optString("vid").isEmpty())applyVideo(ep,hit);}}}
}
