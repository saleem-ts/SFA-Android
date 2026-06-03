package com.product.sfa.customer.customeroperation.Notification;

import static com.product.sfa.utils.MyApplication.screenTextSize;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.notification.NotificationActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;

import org.checkerframework.checker.nullness.qual.NonNull;

import javax.annotation.Nullable;


public class NotificationAlertNewFragment extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Button btnProceed,btnCancel;
    private TextView tvNotification;
    private Context mContext;
    LinearLayout llCancel;
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mContext = context;  // Initialize mContext here
    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
            setCancelable(false);
            Window window = dialog.getWindow();
            if (window != null) {

                window.setLayout(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

                // 👇 bottom position
                window.setGravity(Gravity.BOTTOM);

                // 👇 slide animation
                window.setWindowAnimations(R.style.BottomDialogAnimation);

                // 👇 DULL EFFECT (Dimming)
                android.view.WindowManager.LayoutParams params = window.getAttributes();
                params.dimAmount = 0.7f;
                params.flags |= android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND;
                window.setAttributes(params);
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
        View view = inflater.inflate(R.layout.fragment_notification_alert_new, container, false);
        btnProceed = view.findViewById(R.id.btn_proceed_dialog);
        btnCancel = view.findViewById(R.id.btn_cancel_no_transaction_reason_fragment);
        tvNotification = view.findViewById(R.id.tv_confirm);
        llCancel = view.findViewById(R.id.ll_cancel);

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
        llCancel.setOnClickListener(v -> {
            dismiss();
        });
        btnCancel.setOnClickListener(v -> {
            dismiss();
        });

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}