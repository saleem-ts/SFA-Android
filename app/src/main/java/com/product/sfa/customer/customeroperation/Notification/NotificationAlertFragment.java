package com.product.sfa.customer.customeroperation.Notification;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;


import com.product.sfa.R;
import com.product.sfa.notification.NotificationActivity;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;

import org.checkerframework.checker.nullness.qual.NonNull;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.screenTextSize;

public class NotificationAlertFragment extends DialogFragmentChild {
    private Button btnProceed;
    private TextView tvNotification;
    private Context mContext;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mContext = context;  // Initialize mContext here
    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Bundle bundle = getArguments();
        if (bundle != null) {
            // Handle any arguments if necessary
        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_notification_dialog, container, false);
        btnProceed = view.findViewById(R.id.btn_proceed_dialog);
        tvNotification = view.findViewById(R.id.tv_confirm);
        NotificationFunction();
        fontSizeAssign(screenTextSize);
        return view;
    }

    private void fontSizeAssign(float i) {
        tvNotification.setTextSize(i + 2);
    }

    private void NotificationFunction() {
        btnProceed.setOnClickListener(v -> {
            Intent intent = new Intent(mContext, NotificationActivity.class);
            startActivity(intent);
            dismiss();
        });
    }
}
