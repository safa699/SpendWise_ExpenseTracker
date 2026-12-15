package com.spendwise.app.notifications;
import com.google.firebase.messaging.FirebaseMessagingService;import com.google.firebase.messaging.RemoteMessage;
public class SpendWiseMessagingService extends FirebaseMessagingService {@Override public void onMessageReceived(RemoteMessage message){String title=message.getNotification()!=null?message.getNotification().getTitle():"SpendWise update";String body=message.getNotification()!=null?message.getNotification().getBody():"You have a new notification.";NotificationHelper.show(this,title==null?"SpendWise":title,body==null?"":body);}}
