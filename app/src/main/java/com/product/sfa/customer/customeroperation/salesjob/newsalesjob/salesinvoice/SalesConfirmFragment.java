package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.google.android.gms.location.FusedLocationProviderClient;

import org.checkerframework.checker.nullness.qual.NonNull;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.screenTextSize;

public class SalesConfirmFragment extends DialogFragmentChild implements CustomAlertDialogOld.OnAlertButtonClickListeners {

    Button btnCancel, btnConfirm;
    View view;
    TextView tv_confirm;
    EditText etComments;

    SalesListener listener;
    String isPage,remarks;
    private FusedLocationProviderClient client;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        //  this.mContext = context;
        listener = (SalesListener) context;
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
    public void onDestroy() {
        listener = null;
        //     mContext = null;
        client = null;
        super.onDestroy();

    }

    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.dialog_fragment_confirm, container, false);
        try {
            new DismissKeyboard(getActivity(), view.findViewById(R.id.rel_confm_parent));
            btnCancel = view.findViewById(R.id.btn_cancel_confirm_fragment);
            btnConfirm = view.findViewById(R.id.btn_confirm_confirm_fragment);
            tv_confirm = view.findViewById(R.id.tv_confirm);
            etComments = view.findViewById(R.id.et_comments);
            btnConfirm.setOnClickListener(view -> {
                //      checkLocationPermission();
                listener.SaveData(etComments.getText().toString(), isPage);
                dismiss();

            });
            btnCancel.setOnClickListener(view -> dismiss());
            fontSizeAssign(screenTextSize);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "");
        }
        return view;
    }
    private void fontSizeAssign(float i) {
        tv_confirm.setTextSize(i + 1);
        etComments.setTextSize(i + 2);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(getContext())
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
}