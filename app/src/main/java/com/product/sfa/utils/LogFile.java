package com.product.sfa.utils;

import android.content.Context;
import android.util.Log;

import com.product.sfa.login.LoginSharedPref;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import android.os.Build;
import android.os.Environment;

public class LogFile {

    private Context mContext;
    private File logDir;

//    public LogFile(Context context) {
//        this.mContext = context;
//
//        // To make it visible in phone storage, we save to the public Documents folder.
//        // Path: /storage/emulated/0/Documents/SFA/LogFile
//        logDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), "SFA/LogFile");
//
//        if (!logDir.exists()) {
//            boolean created = logDir.mkdirs();
//            if (!created) {
//                // If creation fails (e.g. permission issues), fallback to private storage
//                if (mContext.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS) != null) {
//                    logDir = new File(mContext.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "SFA/LogFile");
//                } else {
//                    logDir = new File(mContext.getFilesDir(), "SFA/LogFile");
//                }
//                logDir.mkdirs();
//            }
//        }
    public LogFile(Context context) {
        this.mContext = context;

        // Try public Documents folder first (requires permissions)
        logDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), "SFA/LogFile");

        if (!logDir.exists()) {
            boolean created = logDir.mkdirs();
            if (!created) {
                // If creation fails (e.g. permission issues), fallback to private storage
                if (mContext.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS) != null) {
                    logDir = new File(mContext.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "SFA/LogFile");
                } else {
                    logDir = new File(mContext.getFilesDir(), "SFA/LogFile");
                }
                logDir.mkdirs();
            }
        }
    }

    private String getDate() {
        return new SimpleDateFormat("dd-MM-yyyy", Locale.US).format(new Date());
    }

    private String getTime() {
        return new SimpleDateFormat("HH:mm:ss", Locale.US).format(new Date());
    }

    private File getLogFile() {
        return new File(logDir, LoginSharedPref.getRouteCode() + ".txt");
    }

    public void generateLogFile() {
        try {
            File logfile = getLogFile();

            if (logfile.exists()) {
                logfile.delete();
            }

            FileWriter writer = new FileWriter(logfile, true);
            writer.append("\n\n\tSFA\n")
                    .append("\tDate: ").append(getDate())
                    .append("  Time: ").append(getTime())
                    .append("\n\t-----------------------------------------------------");
            writer.flush();
            writer.close();

        } catch (IOException e) {
            Log.e("LogFile", "generateLogFile error", e);
        }
    }

    public void generateKeyValueLog(String key, String value) {
        writeLine("\n\t" + key + " : " + value);
    }

    public void generateKeyValueLogShorting(String key, String value) {
        writeLine("|" + key + " : " + value + "|");
    }

    public void generateHeadLineLog(String headline) {
        writeLine("\n\n\t# " + headline +
                "\n\t----------------------------------------");
    }

    public void generateValueLog(String value) {
        writeLine("\n\t" + value);
    }

    private void writeLine(String text) {
        try {
            FileWriter writer = new FileWriter(getLogFile(), true);
            writer.append(text);
            writer.flush();
            writer.close();
        } catch (IOException e) {
            Log.e("LogFile", "writeLine error", e);
        }
    }

    public void deleteLogFile() {
        try {
            File file = getLogFile();
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e) {
            Log.e("LogFile", "deleteLogFile error", e);
        }
    }

    public void deleteAllLogs() {
        try {
            if (logDir.exists()) {
                File[] files = logDir.listFiles();
                if (files != null) {
                    for (File file : files) {
                        file.delete();
                    }
                }
            }
        } catch (Exception e) {
            Log.e("LogFile", "deleteAllLogs error", e);
        }
    }
}
