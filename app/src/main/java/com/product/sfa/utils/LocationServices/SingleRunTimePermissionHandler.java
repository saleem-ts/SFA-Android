package com.product.sfa.utils.LocationServices;

/**
 * Created by Ecosoft Solutions on 18,July,2019
 **/

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;

import androidx.annotation.RequiresApi;

import com.product.sfa.BuildConfig;

public class SingleRunTimePermissionHandler {

    @RequiresApi(api = Build.VERSION_CODES.M)
    public static boolean neverAskAgainSelected(final Activity activity, final String permission) {
        final boolean prevShouldShowStatus = getRatinaleDisplayStatus(activity,permission);
        if (BuildConfig.DEBUG_MODE)
            Log.d("dexter", "prevShouldShowStatus : "+prevShouldShowStatus);
        final boolean currShouldShowStatus = activity.shouldShowRequestPermissionRationale(permission);
        if (BuildConfig.DEBUG_MODE)
            Log.d("dexter", "currShouldShowStatus : "+currShouldShowStatus);
        return prevShouldShowStatus != currShouldShowStatus;
    }

    public static void setShouldShowStatus(final Context context, final String permission) {
        SharedPreferences genPrefs = context.getSharedPreferences("GENERIC_PREFERENCES", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = genPrefs.edit();
        editor.putBoolean(permission, true);
        editor.apply();
    }
    public static boolean getRatinaleDisplayStatus(final Context context, final String permission) {
        SharedPreferences genPrefs = context.getSharedPreferences("GENERIC_PREFERENCES", Context.MODE_PRIVATE);
        return genPrefs.getBoolean(permission, false);
    }
}
