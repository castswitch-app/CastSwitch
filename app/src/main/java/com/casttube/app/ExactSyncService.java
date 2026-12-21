package com.casttube.app;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
// Optional exact-sync helper. Android only lets an app read other apps'
// media sessions if the user grants Notification Access. CastSwitch never
// reads notification contents; this service exists solely so
// MediaSessionManager.getActiveSessions() can return YouTube /
// YouTube Music playback position (including skips and pauses).
public class ExactSyncService extends NotificationListenerService{
 public void onNotificationPosted(StatusBarNotification sbn){}
 public void onNotificationRemoved(StatusBarNotification sbn){}
}
