package com.product.sfa.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.StrictMode;
import android.telephony.TelephonyManager;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Objects;

/**
 * Created by Ecosoft Solutions on 06,February,2019
 **/
public class CheckNetworkStatus {

    private static int TIME_OUT = 10000;
    private Context context;
    private double timeInMilli, timeInSec, KBPS, downSpeed, fileSize;

    public CheckNetworkStatus(Context context) {
        this.context = context;
    }

    private static NetworkInfo getNetworkInfo(Context context) {
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        return Objects.requireNonNull(cm).getActiveNetworkInfo();
    }

    private static boolean isConnectedFast(Context context) {
        NetworkInfo info = CheckNetworkStatus.getNetworkInfo(context);
        return (info != null && info.isConnected() /*&& CheckNetworkStatus.isConnectionFast(info.getType(), info.getSubtype())*/);
    }

    private static boolean isConnectionFast(int type, int subType) {

        if (type == ConnectivityManager.TYPE_WIFI) {

            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);

            HttpURLConnection urlc = null;
            int networkcode2 = 0;
            try {
                urlc = (HttpURLConnection) (new URL("http://www.google.com").openConnection());
                urlc.setRequestProperty("User-Agent", "Test");
                urlc.setRequestProperty("Connection", "close");
                urlc.setConnectTimeout(500); //choose your own timeframe
                urlc.setReadTimeout(500); //choose your own timeframe
                urlc.connect();
                networkcode2 = urlc.getResponseCode();
            } catch (Exception ignored) {
            } finally {
                if (urlc != null) {
                    urlc.disconnect();
                }
            }
            return (networkcode2 == 200);
        } else if (type == ConnectivityManager.TYPE_MOBILE) {
//            Log.d("request", "subType:"+String.valueOf(subType));
            switch (subType) {
                case TelephonyManager.NETWORK_TYPE_1xRTT:
                    return false; // ~ 50-100 kbps
                case TelephonyManager.NETWORK_TYPE_CDMA:
                    return false; // ~ 14-64 kbps
                case TelephonyManager.NETWORK_TYPE_EDGE:
                    return true; // ~ 50-100 kbps
                case TelephonyManager.NETWORK_TYPE_EVDO_0:
                    return true; // ~ 400-1000 kbps
                case TelephonyManager.NETWORK_TYPE_EVDO_A:
                    return true; // ~ 600-1400 kbps
                case TelephonyManager.NETWORK_TYPE_GPRS:
                    return false; // ~ 100 kbps
                case TelephonyManager.NETWORK_TYPE_HSDPA:
                    return true; // ~ 2-14 Mbps
                case TelephonyManager.NETWORK_TYPE_HSPA:
                    return true; // ~ 700-1700 kbps
                case TelephonyManager.NETWORK_TYPE_HSUPA:
                    return true; // ~ 1-23 Mbps
                case TelephonyManager.NETWORK_TYPE_UMTS:
                    return true; // ~ 400-7000 kbps
                /*
                 * Above API level 7, make sure to set android:targetSdkVersion
                 * to appropriate level to use these
                 */
                case TelephonyManager.NETWORK_TYPE_EHRPD: // API level 11
                    return true; // ~ 1-2 Mbps
                case TelephonyManager.NETWORK_TYPE_EVDO_B: // API level 9
                    return true; // ~ 5 Mbps
                case TelephonyManager.NETWORK_TYPE_HSPAP: // API level 13
                    return true; // ~ 10-20 Mbps
                case TelephonyManager.NETWORK_TYPE_IDEN: // API level 8
                    return false; // ~25 kbps
                case TelephonyManager.NETWORK_TYPE_LTE: // API level 11
                    return true; // ~ 10+ Mbps
                // Unknown
                case TelephonyManager.NETWORK_TYPE_UNKNOWN:
                default:
                    return false;
            }
        } else {
            return false;
        }
    }

    public void setConnectionTimeOut(int timeOut) {
        TIME_OUT = timeOut;
    }

    public NetworkInfo isConnected() {
        if (isConnectedFast(this.context)) {
            ConnectivityManager conMgr = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
            if (conMgr != null) {
                return conMgr.getActiveNetworkInfo();
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    private void setConnectionDetails(double timeinmilli, double timeinsSec, double kbps,
                                      double downspeed, double filesize) {
        timeInMilli = timeinmilli;
        timeInSec = timeinsSec;
        KBPS = kbps;
        downSpeed = downspeed;
        fileSize = filesize;
    }

    public double[] getConnectionDetails() {
        double[] details = new double[5];
        details[0] = timeInMilli;
        details[1] = timeInSec;
        details[2] = KBPS;
        details[3] = downSpeed;
        details[4] = fileSize;
        return details;
    }

}
