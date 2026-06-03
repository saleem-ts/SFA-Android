package com.product.sfa.utils;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

import androidx.core.content.ContextCompat;

import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.karumi.dexter.listener.PermissionRequestErrorListener;

import java.util.ArrayList;
import java.util.List;

public class PermissionHelper {

    public static void requestCommonPermissions(Context context,
                                                MultiplePermissionsListener listener,
                                                PermissionRequestErrorListener errorListener) {

        List<String> permissions = new ArrayList<>();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            // ✅ Android 13 and above
            permissions.add(Manifest.permission.READ_MEDIA_IMAGES);
            permissions.add(Manifest.permission.READ_MEDIA_VIDEO);
            permissions.add(Manifest.permission.ACCESS_BACKGROUND_LOCATION);
        } else {
            // ✅ Pre-Android 13
            permissions.add(Manifest.permission.READ_EXTERNAL_STORAGE);
            permissions.add(Manifest.permission.WRITE_EXTERNAL_STORAGE);
        }

        permissions.add(Manifest.permission.ACCESS_FINE_LOCATION);

        Dexter.withContext(context)
                .withPermissions(permissions)
                .withListener(listener)
                .withErrorListener(errorListener)
                .onSameThread()
                .check();
    }
}
