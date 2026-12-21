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
import android.app.*;import android.content.*;import android.os.*;import android.util.Xml;
import org.json.*;import org.xmlpull.v1.*;
import java.net.*;import java.security.MessageDigest;import java.util.*;
// Background jobs: new-episode checks (~6h), daily auto-downloads and the
// storage clean-up prompt. All rescheduled after reboot.
public class NewEpisodeReceiver extends BroadcastReceiver{
 static final String ACTION_CHECK="com.casttube.app.CHECK_NEW";
 static final String ACTION_AUTO_DAILY="com.casttube.app.AUTO_DAILY";
 static final String ACTION_CLEANUP="com.casttube.app.CLEANUP_PROMPT";
 public void onReceive(Context ctx,Intent intent){
  String action=intent==null?"":intent.getAction();
  if(Intent.ACTION_BOOT_COMPLETED.equals(action)){schedule(ctx);return;}
  schedule(ctx); // keep daily/weekly alarms rolling
  final PendingResult pr=goAsync();
  new Thread(()->{try{
   if(ACTION_AUTO_DAILY.equals(action)){
    int n=AutoDownloads.run(ctx,true,false);notifyDownloads(ctx,n);}
   else if(ACTION_CLEANUP.equals(action))notifyCleanup(ctx);
   else check(ctx);
  }catch(Exception e){}finally{pr.finish();}}).start();}
 static PendingIntent pending(Context ctx,int code,String action){
  Intent i=new Intent(ctx,NewEpisodeReceiver.class);i.setAction(action);
  return PendingIntent.getBroadcast(ctx,code,i,
   PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);}
 static long nextAt(int hour,int minute,int dayOfWeek){ // dayOfWeek 0=daily, else Calendar day
  Calendar c=Calendar.getInstance();c.set(Calendar.HOUR_OF_DAY,hour);
  c.set(Calendar.MINUTE,minute);c.set(Calendar.SECOND,0);c.set(Calendar.MILLISECOND,0);
  if(dayOfWeek>0){
   while(c.get(Calendar.DAY_OF_WEEK)!=dayOfWeek||c.getTimeInMillis()<=System.currentTimeMillis())
    c.add(Calendar.DAY_OF_YEAR,1);
  }else if(c.getTimeInMillis()<=System.currentTimeMillis())c.add(Calendar.DAY_OF_YEAR,1);
  return c.getTimeInMillis();}
 public static void schedule(Context ctx){
  SharedPreferences p=ctx.getSharedPreferences("casttube",Context.MODE_PRIVATE);
  AlarmManager am=(AlarmManager)ctx.getSystemService(Context.ALARM_SERVICE);
  if(am==null)return;
  String freq=p.getString("feedRefreshFreq",
   p.getBoolean("refreshOnOpen",false)?"open":"6h");
  boolean periodic=!freq.equals("manual")&&(p.getBoolean("notifyNew",true)
   ||(AutoDownloads.enabled(ctx)&&"new".equals(p.getString("autoDlWhen","new"))));
  long intervalH=freq.equals("1h")?1:freq.equals("3h")?3:freq.equals("12h")?12
   :freq.equals("24h")?24:6;
  PendingIntent check=pending(ctx,99,ACTION_CHECK);
  if(periodic)am.setInexactRepeating(AlarmManager.ELAPSED_REALTIME_WAKEUP,
   SystemClock.elapsedRealtime()+3600000L,intervalH*3600000L,check);
  else am.cancel(check);
  PendingIntent daily=pending(ctx,100,ACTION_AUTO_DAILY);
  if(AutoDownloads.enabled(ctx)&&"daily".equals(p.getString("autoDlWhen","new"))){
   long at=nextAt(p.getInt("autoDlHour",6),p.getInt("autoDlMinute",0),0);
   if(Build.VERSION.SDK_INT>=23)am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,at,daily);
   else am.set(AlarmManager.RTC_WAKEUP,at,daily);
  }else am.cancel(daily);
  PendingIntent cleanup=pending(ctx,101,ACTION_CLEANUP);
  if(p.getBoolean("cleanupPrompt",false)){
   int day="weekly".equals(p.getString("cleanupFreq","weekly"))
    ?p.getInt("cleanupDay",Calendar.SUNDAY):0;
   long at=nextAt(p.getInt("cleanupHour",19),p.getInt("cleanupMinute",0),day);
   if(Build.VERSION.SDK_INT>=23)am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,at,cleanup);
   else am.set(AlarmManager.RTC_WAKEUP,at,cleanup);
  }else am.cancel(cleanup);}
 static void notifyDownloads(Context ctx,int n){
  SharedPreferences p=ctx.getSharedPreferences("casttube",Context.MODE_PRIVATE);
  if(n<=0||!p.getBoolean("notifyDownloads",false))return;
  NotificationManager nm=(NotificationManager)ctx.getSystemService(Context.NOTIFICATION_SERVICE);
  if(Build.VERSION.SDK_INT>=26)nm.createNotificationChannel(new NotificationChannel(
   "downloads","Downloads",NotificationManager.IMPORTANCE_LOW));
  Intent open=new Intent(ctx,MainActivity.class);open.putExtra("openScreen","downloads");
  open.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TOP);
  PendingIntent pi=PendingIntent.getActivity(ctx,201,open,
   PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
  Notification.Builder b=Build.VERSION.SDK_INT>=26
   ?new Notification.Builder(ctx,"downloads"):new Notification.Builder(ctx);
  b.setSmallIcon(R.drawable.logo).setContentTitle("⬇ Pod Tube")
   .setContentText(n+" episode"+(n==1?"":"s")+" downloaded for offline listening")
   .setContentIntent(pi).setAutoCancel(true);
  nm.notify(201,b.build());}
 static void notifyCleanup(Context ctx){
  if(AutoDownloads.fileCount(ctx)==0)return;
  NotificationManager nm=(NotificationManager)ctx.getSystemService(Context.NOTIFICATION_SERVICE);
  if(Build.VERSION.SDK_INT>=26)nm.createNotificationChannel(new NotificationChannel(
   "storage","Storage",NotificationManager.IMPORTANCE_DEFAULT));
  Intent open=new Intent(ctx,MainActivity.class);open.putExtra("cleanupPrompt",true);
  open.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TOP);
  PendingIntent pi=PendingIntent.getActivity(ctx,202,open,
   PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
  long mb=AutoDownloads.totalSize(ctx)/(1024*1024);
  Notification.Builder b=Build.VERSION.SDK_INT>=26
   ?new Notification.Builder(ctx,"storage"):new Notification.Builder(ctx);
  b.setSmallIcon(R.drawable.logo).setContentTitle("🧹 Clear some downloads?")
   .setContentText(AutoDownloads.fileCount(ctx)+" downloaded episodes are using about "+mb+" MB. Tap to choose what to clear.")
   .setStyle(new Notification.BigTextStyle().bigText(
    AutoDownloads.fileCount(ctx)+" downloaded episodes are using about "+mb+" MB. Tap to choose what to clear and free up space."))
   .setContentIntent(pi).setAutoCancel(true);
  nm.notify(202,b.build());}
 static String md5(String s){try{MessageDigest m=MessageDigest.getInstance("MD5");
  byte[] d=m.digest(s.getBytes("UTF-8"));StringBuilder sb=new StringBuilder();
  for(byte b:d)sb.append(String.format("%02x",b));return sb.toString();}
  catch(Exception e){return String.valueOf(s.hashCode());}}
 static String[] newest(String feed)throws Exception{
  HttpURLConnection c=(HttpURLConnection)new URL(feed).openConnection();
  c.setRequestProperty("User-Agent","PodTube/2.15 Android");
  c.setConnectTimeout(15000);c.setReadTimeout(20000);
  XmlPullParser x=Xml.newPullParser();
  x.setFeature(XmlPullParser.FEATURE_PROCESS_NAMESPACES,false);
  x.setInput(c.getInputStream(),"UTF-8");
  boolean inItem=false;String tag="",guid="",title="";
  int ev=x.getEventType();
  while(ev!=XmlPullParser.END_DOCUMENT){
   if(ev==XmlPullParser.START_TAG){tag=x.getName();
    if(tag.equals("item")||tag.equals("entry"))inItem=true;}
   else if(ev==XmlPullParser.TEXT&&inItem){String t=x.getText();
    if(t!=null){t=t.trim();
     if(tag.equals("title")&&title.isEmpty())title=t;
     else if((tag.equals("guid")||tag.equals("id"))&&guid.isEmpty())guid=t;}}
   else if(ev==XmlPullParser.END_TAG&&(x.getName().equals("item")||x.getName().equals("entry"))){
    if(!title.isEmpty())return new String[]{guid.isEmpty()?title:guid,title};}
   ev=x.next();}
  return null;}
 static void check(Context ctx)throws Exception{
  SharedPreferences p=ctx.getSharedPreferences("casttube",Context.MODE_PRIVATE);
  boolean notify=p.getBoolean("notifyNew",true);
  JSONArray subs=new JSONArray(p.getString("subs","[]"));
  JSONObject known=new JSONObject(p.getString("knownLatest","{}"));
  boolean seeded=p.getBoolean("notifySeeded",false);
  NotificationManager nm=(NotificationManager)ctx.getSystemService(Context.NOTIFICATION_SERVICE);
  if(Build.VERSION.SDK_INT>=26)nm.createNotificationChannel(new NotificationChannel(
   "new_episodes","New episodes",NotificationManager.IMPORTANCE_DEFAULT));
  for(int i=0;i<subs.length();i++){JSONObject s=subs.optJSONObject(i);
   String feed=s.optString("feed");if(feed.isEmpty())continue;
   try{String[] n=newest(feed);if(n==null)continue;
    String key=md5(feed),prev=known.optString(key);
    known.put(key,n[0]);
    if(notify&&seeded&&!prev.isEmpty()&&!prev.equals(n[0])){
     Intent open=new Intent(ctx,MainActivity.class);
     open.putExtra("refresh",true);
     open.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TOP);
     PendingIntent pi=PendingIntent.getActivity(ctx,key.hashCode(),open,
      PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
     Notification.Builder b=Build.VERSION.SDK_INT>=26
      ?new Notification.Builder(ctx,"new_episodes"):new Notification.Builder(ctx);
     b.setSmallIcon(R.drawable.logo)
      .setContentTitle("🎙 New episode — "+s.optString("title"))
      .setContentText(n[1])
      .setStyle(new Notification.BigTextStyle().bigText(n[1]))
      .setContentIntent(pi).setAutoCancel(true);
     nm.notify(key.hashCode(),b.build());}
   }catch(Exception e){}}
  p.edit().putString("knownLatest",known.toString())
   .putBoolean("notifySeeded",true).apply();
  if(AutoDownloads.enabled(ctx)&&"new".equals(p.getString("autoDlWhen","new"))){
   int n=AutoDownloads.run(ctx,true,false);notifyDownloads(ctx,n);}}
}
