package com.product.sfa.utils.volley;

import android.Manifest;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.location.Location;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;

import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;

import com.google.android.gms.location.*;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.*;

public class LocationForegroundService extends Service {

    private static final String TAG = "LocationFGService";
    private static final String CHANNEL_ID = "location_channel";
    private static final int NOTIFICATION_ID = 101;

    private static final long UPDATE_INTERVAL =
            Integer.parseInt(LoginSharedPref.getTrackDuration()) * 1000L;

    private static final long FASTEST_INTERVAL = UPDATE_INTERVAL / 2;

    private FusedLocationProviderClient fusedLocationClient;
    private LocationCallback locationCallback;

    @Override
    public void onCreate() {
        super.onCreate();
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        createNotificationChannel();
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {

        // ❗ Android 14: permission must already be granted
        if (!hasLocationPermission()) {
            Log.e(TAG, "Location permission not granted. Stopping service.");
            stopSelf();
            return START_NOT_STICKY;
        }

        // ❗ Stop if end day
        if (LoginSharedPref.getIsEndDay()) {
            stopForeground(true);
            stopSelf();
            return START_NOT_STICKY;
        }

        Notification notification = createNotification();

        // ✅ ANDROID 14 REQUIRED
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            startForeground(
                    NOTIFICATION_ID,
                    notification,
                    ServiceInfo.FOREGROUND_SERVICE_TYPE_LOCATION
            );
        } else {
            startForeground(NOTIFICATION_ID, notification);
        }

        startLocationUpdates();
        return START_STICKY;
    }

    private boolean hasLocationPermission() {
        return ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED;
    }

    private void startLocationUpdates() {

        LocationRequest locationRequest = LocationRequest.create()
                .setInterval(UPDATE_INTERVAL)
                .setFastestInterval(FASTEST_INTERVAL)
                .setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);

        locationCallback = new LocationCallback() {
            @Override
            public void onLocationResult(LocationResult result) {
                if (result == null) return;

                for (Location location : result.getLocations()) {
                    sendLocationToWebService(location);
                }
            }
        };

        fusedLocationClient.requestLocationUpdates(
                locationRequest,
                locationCallback,
                Looper.getMainLooper()
        );
    }

    private void sendLocationToWebService(Location location) {
        if (StartEndDayProcessSharedPref.getUdpId().length() > 0
                && !LoginSharedPref.getTrackDuration().equals("0")
                && !StartEndDayProcessSharedPref.getIsEndDay()) {

            String geoCode = location.getLatitude() + "," + location.getLongitude();
            String jsonArray = createLiveLocationJson(geoCode);

            new CustomVolleyRequest.Builder()
                    .with(getApplicationContext())
                    .setUrl(URL + InsertUserTrackingPHP)
                    .setKeys(InsertUserTrackingRequestKeys)
                    .setValues(new String[]{
                            jsonArray,
                            getString(R.string.datakey)
                    })
                    .setTag(InsertUserTrackingTag)
                    .start();
        }
    }

    private String createLiveLocationJson(String geoCode) {
        JSONArray array = new JSONArray();
        try {
            JSONObject obj = new JSONObject();
            SimpleDateFormat sdf =
                    new SimpleDateFormat("yyyyMMdd HH:mm:ss", Locale.US);

            obj.put("usrID", LoginSharedPref.getUsrId());
            obj.put("udpID", StartEndDayProcessSharedPref.getUdpId());
            obj.put("GeoCode", geoCode);
            obj.put("CreatedDate", sdf.format(Calendar.getInstance().getTime()));

            array.put(obj);
        } catch (Exception ignored) { }

        return array.toString();
    }

    private Notification createNotification() {
        return new NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle("Location tracking active")
                .setContentText("Tracking location in background")
                .setSmallIcon(R.drawable.sfa_notification_icon)
                .setOngoing(true)
                .setCategory(NotificationCompat.CATEGORY_SERVICE)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .build();
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "Location Tracking",
                    NotificationManager.IMPORTANCE_HIGH
            );
            NotificationManager manager = getSystemService(NotificationManager.class);
            manager.createNotificationChannel(channel);
        }
    }

    @Override
    public void onDestroy() {
        if (fusedLocationClient != null && locationCallback != null) {
            fusedLocationClient.removeLocationUpdates(locationCallback);
        }
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
