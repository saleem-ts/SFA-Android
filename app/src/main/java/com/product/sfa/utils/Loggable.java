package com.product.sfa.utils;

import android.content.Context;
import android.util.Log;


import static com.product.sfa.utils.MyApplication.isLoggable;


/**
 <p>Author : Created by Ecosoft Solutions on 21,September,2019<br /><br />Why <strong>Loggable</strong><strong> ?</strong><br />Logging should not be placed on the production version of the application. This class helps to automatically disable the log function if and only if you are logging using <br />the method in the same class<br /><br />How to <strong>USE</strong> ?<br />To differentiate between production and development we need to place build config field in the app gradle and call the same in the Application Class created. Application <br />class works whenever app is opened. So we maintain the status whether it is loggable or not in the Application class<br /><br />Loggable.d("your log message with default custom tag \"logValue\"");<br />Loggable.d("your own custom tag", "your log message with your own custom tag");<br />Loggable.d(this, "your log message using activity as context");</p>
 **/
@SuppressWarnings("unused")
public class Loggable {

    private static final String LOG_VALUE_TAG = "logValue";

    public static void d(String msg) {
        if (isLoggable)
            Log.d(LOG_VALUE_TAG, msg);
    }

    public static void e(String msg) {
        if (isLoggable)
            Log.e(LOG_VALUE_TAG, msg);
    }

    public static void d(String tag, String msg) {
        if (isLoggable)
            Log.d(tag, msg);
    }

    public static void d(Context mContext, String msg) {
        if (isLoggable)
            Log.d("" + mContext.getClass().getSimpleName(), msg);
    }

}
