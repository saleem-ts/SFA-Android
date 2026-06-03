package com.product.sfa.customer.customeroperation.advancepayment;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;


import com.product.sfa.R;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.github.gcacace.signaturepad.views.SignaturePad;
import com.google.android.gms.location.FusedLocationProviderClient;

import org.checkerframework.checker.nullness.qual.NonNull;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.screenTextSize;

public class AdvancePaymentDialogFragment extends DialogFragmentChild implements  CustomAlertDialog.OnAlertButtonClickListeners{

    Button btnCancel, btnConfirm;
    View view;
    Button btnClear;
    SignaturePad signaturePad;
    TextView tvConfirm,tvsignature;
    EditText etComments;

    TextView tv_confirm;
    private FusedLocationProviderClient client;
    String amount;

    Context mContext;

    AdvancePaymentDialogFragmentListener listener;


    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (AdvancePaymentDialogFragmentListener) context;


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

        view = inflater.inflate(R.layout.dialog_fragment_delivery_comment, container, false);
        new DismissKeyboard(getActivity(), view.findViewById(R.id.rel_deliverycomment_parent));
        try {
            btnCancel = view.findViewById(R.id.btn_cancel_delivery_confirm);
            btnConfirm = view.findViewById(R.id.btn_confirm_delivery_confirm);
            tvConfirm = view.findViewById(R.id.tv_confirm_delivery_confirm);
            signaturePad = view.findViewById(R.id.signaturePad);
            tvsignature = view.findViewById(R.id.tv_signature_delivery_confirm);
            etComments = view.findViewById(R.id.et_comments_delivery_confirm);
            btnClear = view.findViewById(R.id.btn_clear_signature);
            btnConfirm.setOnClickListener(view -> {
                if (signaturePad.isEmpty()) {
                    etComments.setError(getResources().getString(R.string.Signature_is_mandatory));
                    etComments.clearFocus();
                } else {
                    listener.apConfirm(etComments.getText().toString(), signaturePad.getSignatureBitmap());
                    dismiss();
                }


            });
            btnCancel.setOnClickListener(view -> dismiss());
            fontSizeAssign(screenTextSize);
            btnClear.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    signaturePad.clear();
                }
            });

            signaturePad.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    etComments.clearFocus();
                    InputMethodManager imm = (InputMethodManager) mContext
                            .getSystemService(Context.INPUT_METHOD_SERVICE);
                    imm.hideSoftInputFromWindow(signaturePad.getWindowToken(), 0);
                    return false;
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
        return view;
    }
    private void fontSizeAssign(float i) {
        tvConfirm.setTextSize(i + 2);
        etComments.setTextSize(i + 2);
        tvsignature.setTextSize(i + 2);
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}
