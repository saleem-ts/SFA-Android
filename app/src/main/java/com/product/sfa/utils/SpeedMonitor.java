package com.product.sfa.utils;

import android.net.TrafficStats;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;

public class SpeedMonitor {
    private final TextView textView;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private long previousRxBytes = TrafficStats.getTotalRxBytes();
    private final long updateInterval = 1000; // 1 second

    private final Runnable speedRunnable = new Runnable() {
        @Override
        public void run() {
            long currentRxBytes = TrafficStats.getTotalRxBytes();
            long speed = (currentRxBytes - previousRxBytes) / 1024; // Convert to KB/s
            previousRxBytes = currentRxBytes;
            textView.setText(speed + " KB/s");
            handler.postDelayed(this, updateInterval);
        }
    };

    public SpeedMonitor(TextView textView) {
        this.textView = textView;
    }

    public void startMonitoring() {
        handler.post(speedRunnable);
    }

    public void stopMonitoring() {
        handler.removeCallbacks(speedRunnable);
    }
}

