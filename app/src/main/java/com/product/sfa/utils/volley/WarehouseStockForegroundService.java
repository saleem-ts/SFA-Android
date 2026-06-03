package com.product.sfa.utils.volley;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.WareHouseStockTableAdapter;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import android.app.Notification;
import androidx.core.app.NotificationCompat;
import org.json.JSONException;
import org.json.JSONObject;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;

public class WarehouseStockForegroundService extends Service
        implements CustomVolleyRequest.OnCustomVolleyRequestCallBack
, CustomAlertDialog.OnAlertButtonClickListeners {


        private static final int NOTIFICATION_ID = 201;
    private static final long INTERVAL_10_MIN = (Integer.parseInt(LoginSharedPref.getWareHouseStockUpdate())) * 60 * 1000;

    private static boolean isServiceRunning = false;

    private Handler handler;

    @Override
    public void onCreate() {
        super.onCreate();
        WareHouseStockTableAdapter.init(this);
        Log.d("WAREHOUSE_SERVICE", "Service created");
        createNotificationChannel();   // 🔴 REQUIRED
        handler = new Handler(Looper.getMainLooper());
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {

        if (isServiceRunning) {
            // Service already running → do nothing
            return START_STICKY;
        }

        isServiceRunning = true;

        startForeground(NOTIFICATION_ID, createNotification());

        // ✅ FIRST CALL IMMEDIATELY
        handler.post(stockRunnable);

        return START_STICKY;
    }

    private Runnable stockRunnable = new Runnable() {
        @Override
        public void run() {

            new CustomVolleyRequest.Builder()
                    .with(getApplicationContext())
                    .setUrl(MyApplication.URLNEW + ConstantsNew.SelWarehouseStockInPHP)
                    .setListener(WarehouseStockForegroundService.this)
                    .setKeys(ConstantsNew.SelWarehouseStockInKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getRouteId(),
                            LoginSharedPref.getUsrId()
                    })
                    .setTag(ConstantsNew.SelWarehouseStockInTag)
                    .setLogfile(true)
                    .start();

            handler.postDelayed(this, INTERVAL_10_MIN);
        }
    };

    private Notification createNotification() {
        return new NotificationCompat.Builder(this, "channel_id")
                .setContentTitle("Stock Sync Running")
                .setContentText("Updating warehouse stock periodically")
                .setSmallIcon(R.drawable.sfa_notification_icon)
                .setOngoing(true)
                .setCategory(NotificationCompat.CATEGORY_SERVICE)
                .build();

    }


    @Override
    public void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }



    // ✅ SAME RESPONSE HANDLING YOU ASKED FOR

    public void onVolleySuccessEventListener(
            String response,
            String[] keys,
            String[] values,
            Object tag,
            Object supplementary,
            String url) {

        if (String.valueOf(tag).equals(ConstantsNew.SelWarehouseStockInTag)) {

            try {
                if (response.contains(Constants.JSON_NO_DATA)) {

//                    PHPMasterDataTableAdapter
//                            .updateTagOfMasterTable((String) tag, "Y");

                } else {

                    JSONObject jsonObject = new JSONObject(response);
                    JSONArray resultArray = jsonObject.getJSONArray("result");

                    WareHouseStockTableAdapter
                            .insertDataFS(String.valueOf(resultArray));
                }

            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(
            String errorMessage,
            String[] keys,
            String[] values,
            Object tag,
            Object supplementary,
            String url) {
        // optional retry logic
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    "channel_id",
                    "Stock Sync",
                    NotificationManager.IMPORTANCE_LOW
            );
            channel.setDescription("Warehouse stock synchronization");

            NotificationManager manager =
                    (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }

}

