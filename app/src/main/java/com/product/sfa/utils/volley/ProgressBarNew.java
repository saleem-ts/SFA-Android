package com.product.sfa.utils.volley;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;


import com.product.sfa.R;
import com.product.sfa.utils.LogFile;


public class ProgressBarNew extends Dialog {

    Context mContext;
    TextView tv_title;
    TextView tv_description,tvSpeed;
    TextView tv_action;
    RelativeLayout rel_progressbar;

    private String title,speed;
    private String description;
    private String action;
    private SpeedMonitor speedMonitor;
    private com.product.sfa.utils.ProgressBar.OnProgressBarActionClickListener listener;
    private LogFile logFile;

    public  ProgressBarNew(Context context) {
        super(context);
        this.mContext = context;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);

        setContentView(R.layout.progress_bar_new);

        tv_title = findViewById(R.id.tv_title);
        tv_description = findViewById(R.id.tv_description);
        tv_action = findViewById(R.id.tv_action);
        tvSpeed = findViewById(R.id.speedTextView);
        rel_progressbar = findViewById(R.id.rel_progressbar);
        if (logFile == null)
            logFile = new LogFile(mContext);
        speedMonitor = new SpeedMonitor(tvSpeed);
        speedMonitor.startMonitoring();
        if (getTitle().isEmpty()) {
            tv_title.setVisibility(View.GONE);
        } else {
            tv_title.setVisibility(View.VISIBLE);
            tv_title.setText(getTitle());
        }
        if(getSpeed().isEmpty()){

            tvSpeed.setVisibility(View.GONE);
        } else {
            tvSpeed.setVisibility(View.VISIBLE);
            tvSpeed.setText(mContext.getResources().getString(R.string.Internetspeed)+getSpeed());
        }

        if (getDescription().isEmpty()) {
            tv_description.setVisibility(View.GONE);
        } else {
            tv_description.setVisibility(View.VISIBLE);
            tv_description.setText(getDescription());
        }

        if (getAction().isEmpty()) {
            tv_action.setVisibility(View.GONE);
        } else {
            tv_action.setText(getAction());
            tv_action.setVisibility(View.VISIBLE);
            tv_action.setOnClickListener(view -> {
                if (listener != null) {
                    listener.onActionClick();
                }
            });
        }

        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
            window.setGravity(Gravity.CENTER);

            if (getTitle().isEmpty() && getAction().isEmpty() && getDescription().isEmpty()) {
                rel_progressbar.setBackgroundColor(Color.TRANSPARENT);
            } else {
                rel_progressbar.setBackgroundColor(Color.WHITE);

                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) rel_progressbar.getLayoutParams();
                layoutParams.width = ViewGroup.LayoutParams.WRAP_CONTENT;
                layoutParams.height = ViewGroup.LayoutParams.WRAP_CONTENT;
                rel_progressbar.setLayoutParams(layoutParams);
            }
            window.getDecorView().setPadding(0, 0, 0, 0);
        }

    }

    private String getTitle() {
        return title == null ? "" : title;
    }

    public void setTitle(String title) {
        this.title = title;
        if (isShowing()){
            tv_title.setText(title);
        }
    }
    private String getSpeed() {
        return speed == null ? "" : speed;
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


}

