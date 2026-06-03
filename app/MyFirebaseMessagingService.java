package com.product.sfa;

import android.annotation.TargetApi;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;

import androidx.core.app.NotificationCompat;

import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.notification.NotificationActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

public class MyFirebaseMessagingService extends FirebaseMessagingService {
    @Override
    public void onNewToken(String s) {

        super.onNewToken(s);
        Log.e("newToken", s);
        String userId = LoginSharedPref.getUsrId();


    }
    public static String getToken(Context context) {
        return context.getSharedPreferences("_", MODE_PRIVATE).getString("fb", "empty");
    }
    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {


        Log.d("rmsg", "From: " + remoteMessage.getFrom());
        Context context = getApplicationContext();

        String s = String.valueOf(remoteMessage.getNotification().getTitle());
        String subtitile=String.valueOf(remoteMessage.getNotification().getBody());

        Map<String, String> extras = remoteMessage.getData();
        showNotification(s,subtitile,context,extras);
        groupNotifications(s,subtitile,context,extras);

        if (remoteMessage.getNotification() != null) {
            Log.d("notibody", "Message Notification Body: " + remoteMessage.getNotification().getBody());
        }

    }



    //    @RequiresApi(api = Build.VERSION_CODES.M)
    @TargetApi(Build.VERSION_CODES.O)
    private static void showNotification(String titile, String body, Context context,Map<String,String>extras) {
        int id = generateUniqueId();
        String channelId = "SFA product";
        String groupId = "sfa_product_group";


        NotificationChannel channel = new NotificationChannel(
                channelId,
                "SFA product",
                NotificationManager.IMPORTANCE_HIGH
        );
        NotificationManager manager = context.getSystemService(NotificationManager.class);
        manager.createNotificationChannel(channel);

        Intent notificationIntent = new Intent(context, NotificationActivity.class);

        for (Map.Entry<String, String> entry : extras.entrySet()) {
            notificationIntent.putExtra(entry.getKey(), entry.getValue());
        }
        notificationIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        PendingIntent pendingIntent = PendingIntent.getActivity(
                context,
                0,
                notificationIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );
        Bundle bundle=notificationIntent.getExtras();
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, channelId)
                .setContentTitle(titile).setExtras(bundle)
                .setContentText(body)
                .setSmallIcon(R.mipmap.ic_launcher_round)
                .setPriority(NotificationCompat.PRIORITY_MAX)
                .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
                .setContentIntent(pendingIntent)
                .setGroup(groupId)
                .setAutoCancel(true);

        NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        notificationManager.notify(id, builder.build());

        // Create or update the summary notification
        NotificationCompat.Builder summaryBuilder = new NotificationCompat.Builder(context, channelId)
                .setContentTitle("SFA Summary")
                .setContentText("You have new notifications")
                .setSmallIcon(R.mipmap.ic_launcher_round)
                .setStyle(new NotificationCompat.InboxStyle()
                        .addLine(titile + ": " + body)  // Add lines for each notification if needed
                        .setSummaryText("You have multiple notifications"))  // Update the summary text with the count
                .setPriority(NotificationCompat.PRIORITY_MAX)
                .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
                .setGroup(groupId)
                .setGroupSummary(true)
                .setAutoCancel(true);

        notificationManager.notify(0, summaryBuilder.build());
    }
    void groupNotifications(String titile, String body, Context context,Map<String,String>extras){
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);

        String channelId = "SFA product";
        String groupId = "sfa_product_group";
        NotificationCompat.Builder summaryBuilder = new NotificationCompat.Builder(context, channelId)
                .setContentTitle("SFA Summary")
                .setContentText("You have new notifications")
                .setSmallIcon(R.mipmap.ic_launcher_round)
                .setStyle(new NotificationCompat.InboxStyle()
                        .addLine(titile + ": " + body)  // Add lines for each notification if needed
                        .setSummaryText("You have multiple notifications"))  // Update the summary text with the count
                .setPriority(NotificationCompat.PRIORITY_MAX)
                .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
                .setGroup(groupId)
                .setGroupSummary(true)
                .setAutoCancel(true);

        notificationManager.notify(0, summaryBuilder.build());
    }


    public static int generateUniqueId() {
        Date currentDate = new Date();

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyMMddHHmmssSSS", Locale.getDefault());

        String formattedDate = dateFormat.format(currentDate);

        long uniqueId = Long.parseLong(formattedDate);


        int intUniqueId = (int) (uniqueId % Integer.MAX_VALUE);

        return intUniqueId;
    }
}
