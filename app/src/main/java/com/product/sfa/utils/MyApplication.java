package com.product.sfa.utils;

import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.res.Configuration;
import android.os.Build;


import com.product.sfa.BuildConfig;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.fontsettings.FontSharedPref;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class MyApplication extends Application {
    public static float screenTextSize, smallestScreenWidth;
    public static String
            URL,URLNEW,URLAPI;

    public static String UAT_URL;
    public static String PATH;
    public static String versionLabeling;
    public static boolean isLoggable;
    private LogFile logFile;

    @Override
    public void onCreate() {
        super.onCreate();
        System.setProperty("http.keepAlive", "false");
        isLoggable = BuildConfig.DEBUG_MODE;
//        URL = getString(R.string.sfa_dev);
//        URLNEW = getString(R.string.sfa_ws_dev);
        URLAPI = getString(R.string.sfa_api_dev);



//        URL = getString(R.string.sfa_demo);
//        URLNEW = getString(R.string.sfa_ws_demo);


//        URL = getString(R.string.sfa_demo1);
//        URLNEW = getString(R.string.sfa_ws_demo1);
////
//        URL = getString(R.string.sfa_uat);
//        URLNEW = getString(R.string.sfa_ws_uat);
////
        URL = getString(R.string.sfa_demo_new);
        URLNEW = getString(R.string.sfa_ws_demo_new);

      //  http://sfa-muom.dev-ts.online/WS/
        // https://customer5.ecosoftonline.com/PHP_DIG_DEV/
        versionLabeling = "UAT v" + BuildConfig.VERSION_NAME;
        Configuration config = getResources().getConfiguration();
        smallestScreenWidth = config.smallestScreenWidthDp;
        screenTextSize = smallestScreenWidth / 32;
        LoginSharedPref.init(getApplicationContext());
        FontSharedPref.init(getApplicationContext());
        StartEndDayProcessSharedPref.init(getApplicationContext());
        if (logFile == null)
            logFile = new LogFile(getApplicationContext());
        getCrash();
        //notification for foreground location service
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel("channel_id",
                    "Foreground Service Channel",
                    NotificationManager.IMPORTANCE_DEFAULT);
            NotificationManager notificationManager = getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(channel);
        }

    }

    public void getCrash() {
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            @Override
            public void uncaughtException(Thread thread, Throwable e) {
                handleUncaughtException(thread, e);
            }
        });


    }

    public void handleUncaughtException(Thread thread, Throwable e) {

        final Writer stringBuffSync = new StringWriter();

        final PrintWriter printWriter = new PrintWriter(stringBuffSync);
        e.printStackTrace(printWriter);
        String stacktrace = stringBuffSync.toString();
        printWriter.close();
        if (logFile != null) {
            DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
            String date = df.format(Calendar.getInstance().getTime());


            logFile.generateHeadLineLog("App Crash    Time: " + date);
            logFile.generateValueLog(stacktrace);
        }
        // System.exit(1);

    }

}
