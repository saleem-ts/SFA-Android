package com.product.sfa.utils.volley;

import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.product.sfa.R;
import com.product.sfa.utils.LogFile;


public class DatasyncingNew extends Dialog {

    Context mContext;
    TextView tv_title;
    TextView tv_description,tvSpeed,tvProgressPercentage;
    TextView tv_action;
    ImageView ivSyncGif;
    RelativeLayout rel_progressbar;
    android.widget.ProgressBar syncProgressBar;
    private String title,speed;
    private String description;
    private String action;
    private SpeedMonitor speedMonitor;
    private com.product.sfa.utils.ProgressBar.OnProgressBarActionClickListener listener;
    private LogFile logFile;
    private int totalSteps = 0;
    private int currentStep = 0;

    public DatasyncingNew(Context context) {
        super(context);
        this.mContext = context;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);

        setContentView(R.layout.datasyncing_loader_new);

        tv_description = findViewById(R.id.tvSyncType);
        tvProgressPercentage = findViewById(R.id.tvProgressPercentage);
        tvSpeed = findViewById(R.id.tvSpeed);
         ivSyncGif = findViewById(R.id.iv_sync_gif);

        syncProgressBar = findViewById(R.id.syncProgressBar);
        syncProgressBar.setMax(100);
        syncProgressBar.setProgress(0);//
         rel_progressbar = findViewById(R.id.rel_progressbar);
        if (logFile == null)
            logFile = new LogFile(mContext);
        speedMonitor = new SpeedMonitor(tvSpeed);
        speedMonitor.startMonitoring();
//        if (getTitle().isEmpty()) {
//            tv_title.setVisibility(View.GONE);
//        } else {
//            tv_title.setVisibility(View.VISIBLE);
//            tv_title.setText(getTitle());
//        }

        if(getSpeed().isEmpty()){

            tvSpeed.setVisibility(View.GONE);
        } else {
            tvSpeed.setVisibility(View.VISIBLE);
            tvSpeed.setText(getSpeed());
        }

        if (getDescription().isEmpty()) {
            tv_description.setVisibility(View.GONE);
        } else {
            tv_description.setVisibility(View.VISIBLE);
            tv_description.setText(getDescription());
        }

//        if (getAction().isEmpty()) {
//            tv_action.setVisibility(View.GONE);
//        } else {
//            tv_action.setText(getAction());
//            tv_action.setVisibility(View.VISIBLE);
//            tv_action.setOnClickListener(view -> {
//                if (listener != null) {
//                    listener.onActionClick();
//                }
//            });
//        }

        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

            // Get screen width
            WindowManager wm = (WindowManager) getContext().getSystemService(Context.WINDOW_SERVICE);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            if (wm != null) {
                wm.getDefaultDisplay().getMetrics(displayMetrics);
            }
            int screenWidth = displayMetrics.widthPixels;

            // Set dialog width to 95% of screen width
            int dialogWidth = (int) (screenWidth * 0.95f);
            window.setLayout(dialogWidth, ViewGroup.LayoutParams.WRAP_CONTENT);

            window.setGravity(Gravity.CENTER);
        }
        Glide.with(ivSyncGif.getContext())
                .asGif()
                .load(R.drawable.sync_data_gif)
                .into(ivSyncGif);
    }

//    private String getTitle() {
//        return title == null ? "" : title;
//    }

//    public void setTitle(String title) {
//        this.title = title;
//        if (isShowing()){
//            tv_title.setText(title);
//        }
//    }
    private String getSpeed() {
        return speed == null ? "0 KB/s" : speed;
    }

    public void setSpeed(String title) {
        this.speed = title;
        if (isShowing()){
            tvSpeed.setText(title);
        }
    }

    private String getDescription() {
        return description == null ? "" : description;
    }

    public void setDescription(String description) {
        this.description = description;
        if (isShowing()){
            tv_description.setText(description);
        }
    }

//    private boolean isCancelable() {
//        return isCancelable;
//    }

    private String getAction() {
        return action == null ? "" : action.toUpperCase();
    }

    public void setAction(String action, com.product.sfa.utils.ProgressBar.OnProgressBarActionClickListener listener) {
        this.action = action;
        this.listener = listener;
    }

    @Override
    public void setCancelable(boolean flag) {
        super.setCancelable(flag);
    }

    public interface OnProgressBarActionClickListener {
        void onActionClick();

    }
    @Override
    public void dismiss() {
        if (speedMonitor != null) {
            speedMonitor.stopMonitoring();

            // Optionally, show average speed in a toast or log
            String avgSpeed = speedMonitor.getAverageSpeed();
            logFile.generateHeadLineLog("Average Internet Download Speed");
            logFile.generateKeyValueLog("Average Speed", avgSpeed);

        }

        super.dismiss();
    }
    // Set total number of webservice calls
    public void setTotalSteps(int totalSteps) {
        this.totalSteps = totalSteps;
        this.currentStep = 0;
        if (syncProgressBar != null)
            syncProgressBar.setProgress(0);
    }

    // Call this method from ManualDownload after each WS finishes
    public void incrementStep(String description) {

        // Increase step
        currentStep++;

        // Do not allow more than totalSteps
        if (currentStep > totalSteps) currentStep = totalSteps;

        // Calculate progress (0–100)
        int progress = (int) ((currentStep / (float) totalSteps) * 100);

        // Extra safety: Never allow above 100%
        progress = Math.min(progress, 100);

        if (syncProgressBar != null) {
            // Animate progress smoothly
            ObjectAnimator.ofInt(syncProgressBar, "progress",
                    syncProgressBar.getProgress(), progress)
                    .setDuration(300)
                    .start();
        }

        if (tvProgressPercentage != null && syncProgressBar != null) {

            tvProgressPercentage.setText(progress + "%");

            int progressBarWidth = syncProgressBar.getWidth();
            int progressBarHeight = syncProgressBar.getHeight();
            float percent = progress / 100f;

            // X position moves with progress (inside the bar)
            float x = syncProgressBar.getX() + progressBarWidth * percent
                    - tvProgressPercentage.getWidth() / 2;

            // Keep inside left boundary
            if (x < syncProgressBar.getX()) x = syncProgressBar.getX();

            // Keep inside right boundary
            if (x + tvProgressPercentage.getWidth() >
                    syncProgressBar.getX() + progressBarWidth) {
                x = syncProgressBar.getX() + progressBarWidth
                        - tvProgressPercentage.getWidth();
            }

            tvProgressPercentage.setX(x);

            // Center vertically inside bar
            float y = syncProgressBar.getY() + progressBarHeight / 2f
                    - tvProgressPercentage.getHeight() / 2f;
            tvProgressPercentage.setY(y);

            tvProgressPercentage.setTextColor(Color.WHITE);
        }
    }




}

