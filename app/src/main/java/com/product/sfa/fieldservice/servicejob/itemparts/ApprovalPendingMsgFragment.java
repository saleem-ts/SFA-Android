package com.product.sfa.fieldservice.servicejob.itemparts;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;

import org.checkerframework.checker.nullness.qual.NonNull;

import javax.annotation.Nullable;

public class ApprovalPendingMsgFragment extends DialogFragmentChild {

    View view;
    TextView tvConfirm;
    Context mContext;
    ApprovalListener listener;
    RelativeLayout rlParent,rlConfirm;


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
        setCancelable(false);
        view = inflater.inflate(R.layout.fragment_approval_pending_msg, container, false);
        tvConfirm = view.findViewById(R.id.btn_confirm_delivery_confirm);
        rlConfirm = view.findViewById(R.id.rl_ok_delivery_confirm);
        rlParent = view.findViewById(R.id.rlParent);
        rlConfirm.setOnClickListener(v -> {
            listener.deliveryApproval();
            dismiss();
        });
        rlParent.setOnClickListener(v -> {
            listener.deliveryApproval();
            dismiss();
        });

        return view;
    }


}
