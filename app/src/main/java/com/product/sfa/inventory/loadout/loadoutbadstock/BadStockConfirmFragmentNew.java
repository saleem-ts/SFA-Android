package com.product.sfa.inventory.loadout.loadoutbadstock;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.product.sfa.R;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.github.gcacace.signaturepad.views.SignaturePad;
import com.google.android.gms.location.FusedLocationProviderClient;

import static com.product.sfa.utils.MyApplication.screenTextSize;

public class BadStockConfirmFragmentNew extends DialogFragmentChild implements BadStockConfirmFragmentListenerNew {

    Button btnConfirm;
    View view;
    LinearLayout btnClear,btnCancel;
    SignaturePad signaturePad;
    TextView tvConfirm,tvsignature;
    EditText etComments;

    TextView tv_confirm;
    private FusedLocationProviderClient client;
    String amount;

    Context mContext;

    BadStockConfirmFragmentListenerNew listener;


    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (BadStockConfirmFragmentListenerNew) context;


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

    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.dialog_fragment_loadout_comment, container, false);
        new DismissKeyboard(getActivity(), view.findViewById(R.id.rel_deliverycomment_parent));
        btnCancel = view.findViewById(R.id.ll_top_cancel);
        btnConfirm = view.findViewById(R.id.btn_confirm);
        tvConfirm = view.findViewById(R.id.tv_confirm_delivery_confirm);
        signaturePad = view.findViewById(R.id.signaturePad);
        tvsignature = view.findViewById(R.id.tv_signature_delivery_confirm);
        etComments = view.findViewById(R.id.et_comments);
        btnClear = view.findViewById(R.id.btn_clear_signature);
        btnConfirm.setOnClickListener(view ->{
            if(signaturePad.isEmpty()){
                etComments.setError(getResources().getString(R.string.Signature_is_mandatory));
                etComments.clearFocus();
            }

            else{
                listener.GoodStockConfirm(etComments.getText().toString(),signaturePad.getSignatureBitmap());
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
        return view;
    }
    private void fontSizeAssign(float i) {
        tvConfirm.setTextSize(i + 2);
        etComments.setTextSize(i + 2);
        tvsignature.setTextSize(i + 2);
    }

    @Override
    public void GoodStockConfirm(String comment, Bitmap img) {

    }
}
