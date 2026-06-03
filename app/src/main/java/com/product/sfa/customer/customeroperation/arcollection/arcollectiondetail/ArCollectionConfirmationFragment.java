package com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.github.gcacace.signaturepad.views.SignaturePad;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.Gravity;
import android.view.Window;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;

import java.io.ByteArrayOutputStream;

import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

public class ArCollectionConfirmationFragment extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners {

    private String customer_id, amount, selectedCurrency, baseAmt, arNumber;
    private EditText etComment;
    private SignaturePad signaturePad;

    public ArCollectionConfirmationFragment() {
        // Required empty public constructor
    }

    public static ArCollectionConfirmationFragment newInstance(String customerId, String amount, String selectedCurrency, String baseAmt) {
        ArCollectionConfirmationFragment fragment = new ArCollectionConfirmationFragment();
        Bundle args = new Bundle();
        args.putString("customer_id", customerId);
        args.putString("amount", amount);
        args.putString("selectedCurrency", selectedCurrency);
        args.putString("baseAmt", baseAmt);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            customer_id = getArguments().getString("customer_id");
            amount = getArguments().getString("amount");
            selectedCurrency = getArguments().getString("selectedCurrency");
            baseAmt = getArguments().getString("baseAmt");
        }
    }

    @Override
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
                window.setGravity(Gravity.BOTTOM);
                window.setWindowAnimations(R.style.BottomDialogAnimation);
                android.view.WindowManager.LayoutParams params = window.getAttributes();
                params.dimAmount = 0.7f;
                params.flags |= android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND;
                window.setAttributes(params);
            }
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_ar_collection_confirmation, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        LinearLayout llTopCancel = view.findViewById(R.id.ll_top_cancel);
        etComment = view.findViewById(R.id.et_comments);
        signaturePad = view.findViewById(R.id.signaturePad);
        LinearLayout btnClearSignature = view.findViewById(R.id.btn_clear_signature);
        Button btnConfirm = view.findViewById(R.id.btn_confirm_employee);

        generateArNumber();

        llTopCancel.setOnClickListener(v -> dismiss());

        btnClearSignature.setOnClickListener(v -> signaturePad.clear());

        signaturePad.setOnTouchListener((v, event) -> {
            etComment.clearFocus();
            InputMethodManager imm = (InputMethodManager) requireContext().getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm != null) {
                imm.hideSoftInputFromWindow(signaturePad.getWindowToken(), 0);
            }
            return false;
        });

        btnConfirm.setOnClickListener(v -> {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
        });
    }

    private void generateArNumber() {
        try {
            if (ARCollectionHeaderTableAdapter.isdataexist().equals("1")) {
                String lastseq = ARCollectionHeaderTableAdapter.getlastsequencenumber();
                if (!lastseq.equals("0")) {
                    RouteTableAdapter.UpdateArSequencewithlatestdata(Integer.parseInt(lastseq));
                }
                String arseq = RouteTableAdapter.GetNextArSequence();
                arNumber = LoginSharedPref.getRotArPrefix() + LoginSharedPref.getRouteCode() + "_" + arseq;
            } else {
                String arseq = RouteTableAdapter.GetNextArSequence();
                arNumber = LoginSharedPref.getRotArPrefix() + LoginSharedPref.getRouteCode() + "_" + arseq;
            }
        } catch (Exception ex) {
            String arseq = RouteTableAdapter.GetNextArSequence();
            arNumber = LoginSharedPref.getRotArPrefix() + LoginSharedPref.getRouteCode() + "_" + arseq;
        }
    }

    private void sendConfirmationBroadcast() {
        Intent intent = new Intent("ar");
        intent.putExtra("Comment", etComment.getText().toString());
        intent.putExtra("customer_id", customer_id);
        intent.putExtra("arNumber", arNumber);
        intent.putExtra("amountNew", amount);
        
        if (signaturePad.isEmpty()) {
            byte[] byteArray = null;
            intent.putExtra("signature", byteArray);
        } else {
            Bitmap signatureBitmap = signaturePad.getSignatureBitmap();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            signatureBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            intent.putExtra("signature", byteArray);
        }
        
        intent.putExtra("selectedCurrency", selectedCurrency);
        intent.putExtra("baseAmt", baseAmt);
        intent.setPackage(requireContext().getPackageName());
        requireContext().sendBroadcast(intent);
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(requireActivity())
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("proceed")) {
            sendConfirmationBroadcast();
            dismiss();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        // Do nothing on cancel
    }
}
