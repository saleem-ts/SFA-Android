package com.product.sfa.utils.volley;

import android.net.TrafficStats;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import android.widget.Toast;

public class SpeedMonitor {
    private final TextView textView;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private long previousRxBytes = TrafficStats.getTotalRxBytes();
    private final long updateInterval = 1000; // 1 second
    private long totalDownloadedBytes = 0;
    private long startTime = 0;
    private final Runnable speedRunnable = new Runnable() {
        @Override
        public void run() {
//            long currentRxBytes = TrafficStats.getTotalRxBytes();
//            long speed = (currentRxBytes - previousRxBytes) / 1024; // Convert to KB/s
//            previousRxBytes = currentRxBytes;
//            textView.setText(speed + " KB/s");
//            handler.postDelayed(this, updateInterval);
            long currentRxBytes = TrafficStats.getTotalRxBytes();
            long deltaBytes = currentRxBytes - previousRxBytes;
            previousRxBytes = currentRxBytes;

            long speed = deltaBytes / 1024; // Convert to KB/s
            totalDownloadedBytes += deltaBytes;

            textView.setText(speed + " KB/s");
            handler.postDelayed(this, updateInterval);
        }
    };

    public SpeedMonitor(TextView textView) {
        this.textView = textView;
    }

    public void startMonitoring() {
        totalDownloadedBytes = 0;
        previousRxBytes = TrafficStats.getTotalRxBytes();
        startTime = System.currentTimeMillis();
        handler.post(speedRunnable);

//        handler.post(speedRunnable);
    }

    public void stopMonitoring() {
        handler.removeCallbacks(speedRunnable);
    }
    public String getAverageSpeed() {
        long elapsedTime = System.currentTimeMillis() - startTime; // in ms
        double timeInSeconds = elapsedTime / 1000.0;

        double avgSpeedKBps = (totalDownloadedBytes / 1024.0) / timeInSeconds;
        return String.format("%.2f KB/s", avgSpeedKBps);
    }
}
