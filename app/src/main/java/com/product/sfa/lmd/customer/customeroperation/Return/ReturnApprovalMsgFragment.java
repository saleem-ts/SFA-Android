package com.product.sfa.lmd.customer.customeroperation.Return;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;

import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

public class ReturnApprovalMsgFragment extends DialogFragment {

    View view;
    TextView tvConfirm;
    Context mContext;
    ApprovalListener listener;

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (ApprovalListener) mContext;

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

    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.fragment_return_approval_msg, container, false);
//        if (getArguments() != null) {
//            // Use reqId as needed
//        }
        tvConfirm = view.findViewById(R.id.btn_confirm_delivery_confirm);
        tvConfirm.setOnClickListener(v -> {
            listener.deliveryApproval();
            dismiss();
        });

        return view;
    }


}