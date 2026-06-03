package com.product.sfa.lmd.customer.customeroperation.Return;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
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

import com.product.sfa.R;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.github.gcacace.signaturepad.views.SignaturePad;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

public class ReturnCommentDialogFragment extends DialogFragmentChild {

    Context mContext;
    SignatureDialogFragment.SignatureCallBackListener mCallback;
    View view;
    Button btnCancel, btnConfirm,btnClear;
    SignaturePad signaturePad;
    EditText etComments;

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        try {
            mCallback = (SignatureDialogFragment.SignatureCallBackListener) context;
        } catch (ClassCastException e) {
//            throw new ClassCastException(context.toString()
//                    + " must implement OnHeadlineSelectedListener");
        }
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

        view = inflater.inflate(R.layout.dialog_fragment_signature, container, false);
        new DismissKeyboard(getActivity(), view.findViewById(R.id.rel_deliverycomment_parent));
        btnCancel = view.findViewById(R.id.btn_cancel_delivery_confirm);
        btnConfirm = view.findViewById(R.id.btn_confirm_delivery_confirm);
        signaturePad = view.findViewById(R.id.signaturePad);
        etComments = view.findViewById(R.id.et_comments_delivery_confirm);
        btnClear = view.findViewById(R.id.btn_clear_signature);
        btnConfirm.setOnClickListener(view ->{
            if(signaturePad.isEmpty()){
                etComments.setError(getResources().getString(R.string.Signature_is_mandatory));
                etComments.clearFocus();
            }
            else{
               // Intent intent = new Intent(mContext, ReturnHeaderActivity.class);
                //intent.putExtra("pkey", model.getTrd_prd_ID());
               // mContext.startActivity(intent);
                //mCallback.getSignatureData(etComments.getText().toString(),signaturePad.getSignatureBitmap());
                dismiss();
            }


        });
        btnCancel.setOnClickListener(view -> dismiss());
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
        return view;
    }

    public interface  SignatureCallBackListener{
        void getSignatureData(String remark, Bitmap signature);
    }



}
