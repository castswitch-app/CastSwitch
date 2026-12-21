/*
 * Pod Tube — listen to the podcast, watch the video, never lose your place.
 * Copyright (C) 2026 Pod Tube contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 */
package com.casttube.app;
import android.content.*;import android.media.*;import android.net.*;import android.os.*;import android.util.Xml;
import org.json.*;import org.xmlpull.v1.*;
import java.io.*;import java.net.*;import java.security.MessageDigest;import java.util.*;

/** Shared offline-download engine used by the UI and background checks.
 *  Manual and automatic downloads use exactly the same validated path:
 *  download to a .part file, require a real audio-sized file, verify the
 *  media container/duration, then atomically rename into place. */
public class AutoDownloads{
 private static final Object LOCK=new Object();
 static SharedPreferences prefs(Context ctx){return ctx.getSharedPreferences("casttube",Context.MODE_PRIVATE);}
 static File dir(Context ctx){File base=ctx.getExternalFilesDir(null);if(base==null)base=ctx.getFilesDir();
  File d=new File(base,"downloads");d.mkdirs();return d;}
 static File file(Context ctx,String key){return new File(dir(ctx),key+".mp3");}
 static String md5(String s){try{MessageDigest m=MessageDigest.getInstance("MD5");
  byte[] d=m.digest(s.getBytes("UTF-8"));StringBuilder sb=new StringBuilder();
  for(byte b:d)sb.append(String.format("%02x",b));return sb.toString();}
  catch(Exception e){return String.valueOf(s.hashCode());}}
 static String epKey(JSONObject ep){String g=ep.optString("guid");
  if(g.isEmpty())g=ep.optString("audio")+ep.optString("t");return md5(g);}
 static boolean isValidFile(File f){return f!=null&&f.isFile()&&f.length()>10000;}
 static boolean isDownloaded(Context ctx,JSONObject ep){return isValidFile(file(ctx,epKey(ep)));}
 static int count(Context ctx){return Math.max(1,Math.min(4,prefs(ctx).getInt("autoDlCount",2)));}
 static boolean enabled(Context ctx){return prefs(ctx).getBoolean("autoDlEnabled",false);}
 static boolean podcastSelected(Context ctx,JSONObject sub){
  if("all".equals(prefs(ctx).getString("autoDlWhich","selected")))return true;
  try{JSONObject sel=new JSONObject(prefs(ctx).getString("autoDlPods","{}"));
   return sel.optBoolean(md5(sub.optString("feed")),false);}catch(Exception e){return false;}}
 static volatile boolean allowMobileOnce=false;
 static boolean onMobile(Context ctx){
  try{ConnectivityManager cm=(ConnectivityManager)ctx.getSystemService(Context.CONNECTIVITY_SERVICE);
   Network n=cm==null?null:cm.getActiveNetwork();
   NetworkCapabilities cap=n==null||cm==null?null:cm.getNetworkCapabilities(n);
   return cap!=null&&cap.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)
    &&!cap.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)
    &&!cap.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET);
  }catch(Exception e){return false;}}
 static boolean mobileBlocked(Context ctx){
  return onMobile(ctx)&&!"allow".equals(prefs(ctx).getString("mobileDownloads","never"))
   &&!allowMobileOnce;}
 static boolean conditionMet(Context ctx,boolean force){
  if(mobileBlocked(ctx))return false;
  if(force)return true;
  String c=prefs(ctx).getString("autoDlCondition","wifi");
  if("any".equals(c))return true;
  boolean wifi=false,charging=false;
  try{ConnectivityManager cm=(ConnectivityManager)ctx.getSystemService(Context.CONNECTIVITY_SERVICE);
   Network n=cm==null?null:cm.getActiveNetwork();
   NetworkCapabilities cap=n==null||cm==null?null:cm.getNetworkCapabilities(n);
   wifi=cap!=null&&(cap.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)
    ||cap.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET));}catch(Exception e){}
  try{BatteryManager bm=(BatteryManager)ctx.getSystemService(Context.BATTERY_SERVICE);
   charging=bm!=null&&bm.isCharging();}catch(Exception e){}
  if("wifi".equals(c))return wifi;
  if("charging".equals(c))return charging;
  if("wifi_charging".equals(c))return wifi&&charging;
  return true;}
 static String conditionLabel(String c){
  if("any".equals(c))return "Any connection";
  if("charging".equals(c))return "Only while charging";
  if("wifi_charging".equals(c))return "Wi-Fi + charging only";
  return "Wi-Fi only";}
 static JSONObject downloads(Context ctx){
  try{return new JSONObject(prefs(ctx).getString("downloads","{}"));}
  catch(Exception e){return new JSONObject();}}
 static void saveDownloads(Context ctx,JSONObject d){
  prefs(ctx).edit().putString("downloads",d.toString()).apply();}
 static JSONObject info(JSONObject downloads,String key){
  Object v=downloads.opt(key);
  if(v instanceof JSONObject)return (JSONObject)v;
  JSONObject o=new JSONObject();
  try{o.put("t",v==null?"":String.valueOf(v));o.put("auto",false);}catch(Exception e){}
  return o;}
 static boolean verifyMedia(File f){
  if(!isValidFile(f))return false;
  MediaMetadataRetriever r=new MediaMetadataRetriever();
  try{r.setDataSource(f.getPath());
   String d=r.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION);
   return d!=null&&Long.parseLong(d)>1000;
  }catch(Exception e){return false;}
  finally{try{r.release();}catch(Exception e){}}}
 /** Download one episode. Returns true only for a verified offline file. */
 static boolean downloadOne(Context ctx,JSONObject sub,JSONObject ep,boolean auto){
  if(mobileBlocked(ctx))return false;
  String url=ep.optString("audio");if(url.isEmpty())return false;
  String key=epKey(ep);File dest=file(ctx,key);
  synchronized(LOCK){
   JSONObject all=downloads(ctx);JSONObject old=info(all,key);
   if(verifyMedia(dest)){
    // Preserve a manual download from later auto-pruning.
    boolean keepAuto=auto&&old.optBoolean("auto",false);
    try{JSONObject o=new JSONObject();o.put("t",ep.optString("t"));
     o.put("feed",sub==null?"":sub.optString("feed"));o.put("auto",keepAuto);
     o.put("ts",old.optLong("ts",System.currentTimeMillis()));o.put("size",dest.length());
     all.put(key,o);saveDownloads(ctx,all);}catch(Exception e){}
    return true;}
   File part=new File(dest.getPath()+".part");
   try{
    HttpURLConnection c=(HttpURLConnection)new URL(url).openConnection();
    c.setRequestProperty("User-Agent","PodTube/2.15 Android");
    c.setInstanceFollowRedirects(true);c.setConnectTimeout(20000);c.setReadTimeout(60000);
    int code=c.getResponseCode();
    if(code<200||code>=300)throw new IOException("HTTP "+code);
    String type=c.getContentType();
    if(type!=null&&(type.contains("text/html")||type.contains("application/json")))
     throw new IOException("Server did not return audio");
    long total=0;
    try(InputStream in=c.getInputStream();FileOutputStream out=new FileOutputStream(part)){
     byte[] buf=new byte[65536];int n;
     while((n=in.read(buf))>0){out.write(buf,0,n);total+=n;}
     out.flush();}
    if(total<=10000)throw new IOException("Audio file was too small");
    if(dest.exists())dest.delete();
    if(!part.renameTo(dest))throw new IOException("Could not save download");
    if(!verifyMedia(dest)){dest.delete();throw new IOException("Downloaded file could not be played");}
    JSONObject o=new JSONObject();o.put("t",ep.optString("t"));
    o.put("feed",sub==null?"":sub.optString("feed"));o.put("auto",auto);
    o.put("ts",System.currentTimeMillis());o.put("size",dest.length());
    all=downloads(ctx);all.put(key,o);saveDownloads(ctx,all);
    return true;
   }catch(Exception e){try{part.delete();}catch(Exception ignored){}return false;}
  }}
 static void delete(Context ctx,String key){
  synchronized(LOCK){try{file(ctx,key).delete();}catch(Exception e){}
   JSONObject all=downloads(ctx);all.remove(key);saveDownloads(ctx,all);}}
 static JSONArray fetchEpisodes(String feed)throws Exception{
  HttpURLConnection c=(HttpURLConnection)new URL(feed).openConnection();
  c.setRequestProperty("User-Agent","PodTube/2.15 Android");
  c.setConnectTimeout(15000);c.setReadTimeout(30000);
  XmlPullParser x=Xml.newPullParser();
  x.setFeature(XmlPullParser.FEATURE_PROCESS_NAMESPACES,false);
  x.setInput(c.getInputStream(),"UTF-8");
  JSONArray eps=new JSONArray();JSONObject ep=null;boolean inItem=false;String tag="";
  int ev=x.getEventType();
  while(ev!=XmlPullParser.END_DOCUMENT&&eps.length()<30){
   if(ev==XmlPullParser.START_TAG){tag=x.getName();
    if(tag.equals("item")||tag.equals("entry")){inItem=true;ep=new JSONObject();}
    else if(tag.equals("enclosure")&&inItem){
     String u=x.getAttributeValue(null,"url"),ty=x.getAttributeValue(null,"type");
     if(u!=null&&!(ty!=null&&ty.startsWith("video")))ep.put("audio",u);}}
   else if(ev==XmlPullParser.TEXT&&inItem&&ep!=null){
    String t=x.getText();if(t!=null){t=t.trim();
     if(tag.equals("title")&&ep.optString("t").isEmpty())ep.put("t",t);
     else if(tag.equals("guid")||tag.equals("id"))ep.put("guid",t);
     else if(tag.equals("pubDate")||tag.equals("published")||tag.equals("updated"))
      ep.put("date",t.length()>16?t.substring(0,16):t);}}
   else if(ev==XmlPullParser.END_TAG&&(x.getName().equals("item")||x.getName().equals("entry"))){
    if(ep!=null&&!ep.optString("audio").isEmpty())eps.put(ep);
    ep=null;inItem=false;tag="";}
   ev=x.next();}
  return eps;}
 /** Keep the newest N (max 4) episodes for each chosen podcast.
  *  Older automatic downloads for that podcast are pruned; manual ones stay. */
 static int run(Context ctx,boolean fetchFresh,boolean forceCondition){
  if(!enabled(ctx)&&!forceCondition)return 0;
  if(!conditionMet(ctx,forceCondition)){
   prefs(ctx).edit().putString("autoDlLast",mobileBlocked(ctx)
    ?"Waiting for Wi-Fi (mobile data downloads off)":"Waiting for "+conditionLabel(
    prefs(ctx).getString("autoDlCondition","wifi")).toLowerCase(Locale.UK))
    .putLong("autoDlLastTs",System.currentTimeMillis()).apply();
   return 0;}
  int downloaded=0,pruned=0,failed=0;
  try{
   JSONArray subs=new JSONArray(prefs(ctx).getString("subs","[]"));
   int keep=count(ctx);
   for(int i=0;i<subs.length();i++){JSONObject sub=subs.optJSONObject(i);
    if(sub==null||!podcastSelected(ctx,sub))continue;
    JSONArray eps;
    try{eps=fetchFresh?fetchEpisodes(sub.optString("feed")):sub.optJSONArray("eps");}
    catch(Exception e){failed++;continue;}
    if(eps==null)continue;
    Set<String> keepKeys=new HashSet<>();int taken=0;
    for(int j=0;j<eps.length()&&taken<keep;j++){JSONObject ep=eps.optJSONObject(j);
     if(ep==null||ep.optString("audio").isEmpty())continue;
     keepKeys.add(epKey(ep));taken++;
     if(!isDownloaded(ctx,ep)){
      if(downloadOne(ctx,sub,ep,true))downloaded++;else failed++;}}
    // Prune only downloads this feature created, for this podcast.
    JSONObject all=downloads(ctx);List<String> remove=new ArrayList<>();
    Iterator<String> keys=all.keys();
    while(keys.hasNext()){String key=keys.next();JSONObject o=info(all,key);
     if(o.optBoolean("auto",false)&&sub.optString("feed").equals(o.optString("feed"))
      &&!keepKeys.contains(key))remove.add(key);}
    for(String key:remove){delete(ctx,key);pruned++;}}
  }catch(Exception e){failed++;}
  String msg=downloaded+" downloaded"+(pruned>0?", "+pruned+" older removed":"")
   +(failed>0?", "+failed+" failed":"")+" • "+new java.text.SimpleDateFormat(
    "d MMM HH:mm",Locale.UK).format(new Date());
  prefs(ctx).edit().putString("autoDlLast",msg)
   .putLong("autoDlLastTs",System.currentTimeMillis()).apply();
  return downloaded;}
 static long totalSize(Context ctx){long total=0;File[] fs=dir(ctx).listFiles();
  if(fs!=null)for(File f:fs)if(f.getName().endsWith(".mp3"))total+=f.length();return total;}
 static int fileCount(Context ctx){int n=0;File[] fs=dir(ctx).listFiles();
  if(fs!=null)for(File f:fs)if(f.getName().endsWith(".mp3")&&isValidFile(f))n++;return n;}
 /** Verify every recorded download is a playable media file.
  *  Returns {verified,broken}; broken records/files are removed. */
 static int[] verifyAll(Context ctx){int ok=0,broken=0;
  JSONObject all=downloads(ctx);List<String> keys=new ArrayList<>();
  Iterator<String> it=all.keys();while(it.hasNext())keys.add(it.next());
  for(String key:keys){File f=file(ctx,key);
   if(verifyMedia(f))ok++;else{broken++;delete(ctx,key);}}
  // Also clear abandoned partial files.
  File[] fs=dir(ctx).listFiles();
  if(fs!=null)for(File f:fs)if(f.getName().endsWith(".part"))f.delete();
  return new int[]{ok,broken};}
}
