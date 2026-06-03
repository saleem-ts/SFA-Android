package com.product.sfa.lmd.Inventory.loadin.loadinDetail;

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
        import com.product.sfa.inventory.loadin.loadindetails.LoadInChangesConfirmFragmentListener;
        import com.product.sfa.utils.DismissKeyboard;
        import com.product.sfa.utils.ProgressBar;
        import com.product.sfa.utils.multilanguage.DialogFragmentChild;
        import com.github.gcacace.signaturepad.views.SignaturePad;
        import com.google.android.gms.location.FusedLocationProviderClient;

        import org.checkerframework.checker.nullness.qual.NonNull;

        import javax.annotation.Nullable;

        import static com.product.sfa.utils.MyApplication.screenTextSize;

public class LoadInLmdChangesConfirmFragment extends DialogFragmentChild {

    Button btnCancel, btnConfirm;
    View view;
    Button btnClear;
    SignaturePad signaturePad;
    TextView tvConfirm,tvsignature;
    EditText etComments;
    ProgressBar progressBar;

    TextView tv_confirm;
    private FusedLocationProviderClient client;
    String amount;

    Context mContext;

    LoadInChangesConfirmFragmentListener listener;


    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        // listener = (LoadInChangesConfirmFragmentListener) context;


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
        btnCancel = view.findViewById(R.id.btn_cancel_delivery_confirm);
        btnConfirm = view.findViewById(R.id.btn_confirm_delivery_confirm);
        tvConfirm = view.findViewById(R.id.tv_confirm_delivery_confirm);
        signaturePad = view.findViewById(R.id.signaturePad);
        tvsignature = view.findViewById(R.id.tv_signature_delivery_confirm);
        etComments = view.findViewById(R.id.et_comments_delivery_confirm);
        btnClear = view.findViewById(R.id.btn_clear_signature);
        progressBar = new ProgressBar(mContext);
        btnConfirm.setOnClickListener(view ->{
            if(signaturePad.isEmpty()){
                etComments.setError(getResources().getString(R.string.Signature_is_mandatory));
                etComments.clearFocus();
            }
            else{
                if (!progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                //listener.LoadInConfirm(etComments.getText().toString(),signaturePad.getSignatureBitmap());
                ((LoadinDetailLmdActivity) mContext).insertLoadInCall(etComments.getText().toString(),signaturePad.getSignatureBitmap());
                //getActivity().finish();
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

}
