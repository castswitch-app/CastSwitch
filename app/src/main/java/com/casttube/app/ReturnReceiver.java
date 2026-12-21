package com.casttube.app;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class ReturnReceiver extends BroadcastReceiver{
 public void onReceive(Context c,Intent i){
  try{((NotificationManager)c.getSystemService(Context.NOTIFICATION_SERVICE)).cancel(MainActivity.RETURN_NOTIF_ID);}catch(Exception e){}
 }
}
