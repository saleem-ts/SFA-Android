package com.product.sfa.utils;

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

import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;


public class ProgressBar extends Dialog {

    Context mContext;
    TextView tv_title;
    TextView tv_description;
    TextView tv_action;
    RelativeLayout rel_progressbar;

    private String title;
    private String description;
    private String action;
    private OnProgressBarActionClickListener listener;

    public ProgressBar(@NonNull Context context) {
        super(context);
        this.mContext = context;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);

        setContentView(R.layout.progress_bar);

        tv_title = findViewById(R.id.tv_title);
        tv_description = findViewById(R.id.tv_description);
        tv_action = findViewById(R.id.tv_action);
        rel_progressbar = findViewById(R.id.rel_progressbar);

        if (getTitle().isEmpty()) {
            tv_title.setVisibility(View.GONE);
        } else {
            tv_title.setVisibility(View.VISIBLE);
            tv_title.setText(getTitle());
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
                
                // No need to set layoutParams on rel_progressbar here if XML is correct,
                // but let's ensure it's WRAP_CONTENT.
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) rel_progressbar.getLayoutParams();
                layoutParams.width = ViewGroup.LayoutParams.WRAP_CONTENT;
                layoutParams.height = ViewGroup.LayoutParams.WRAP_CONTENT;
                rel_progressbar.setLayoutParams(layoutParams);
            }
            // Ensure no default padding from the system/theme interferes with centering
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

    public void setAction(String action, OnProgressBarActionClickListener listener) {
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

}
