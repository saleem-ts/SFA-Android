package com.product.sfa.customer.customeroperation.startexitprocess;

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
import android.widget.Button;
import android.widget.TextView;

import com.product.sfa.OverRideFragment;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.CreditapprovalListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.RestrictedPromotionListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import static com.product.sfa.utils.MyApplication.screenTextSize;

public class RestrictedPromtionCheckFragment extends DialogFragment  {
    private Button btnStart, btnCancel;
    TextView tvCustomerName, tvConfirm,tvValue,tvprmid,tventered_value;
    View view;
    String customer_id,prm_ID,Pageno,feature_name,orderType,enter_value,avail_value;
    Context mContext;
    RestrictedPromotionListener listener;
    String [] features;
    String Message;


    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mContext = context;
        listener = (RestrictedPromotionListener) mContext;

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
    public void onStop() {
        super.onStop();

    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle bundle = getArguments();
        if (bundle != null) {
            customer_id = bundle.getString("customer_id");
            prm_ID = bundle.getString("prm_ID");
            Pageno= bundle.getString("Pageno");
            enter_value= bundle.getString("enter_value");
            avail_value= bundle.getString("avail_value");
            //transaction_count = bundle.getString("transaction_count");
            //cusStartType = bundle.getString("cusStartType");
        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("prm_ID", prm_ID);
        outState.putString("Pageno", Pageno);
        outState.putString("enter_value", enter_value);
        outState.putString("avail_value", avail_value);

        //outState.putString("transaction_count", transaction_count);
        //outState.putString("cusStartType", cusStartType);
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        setCancelable(true);
        try {
            LocationTableAdapter.init(mContext);
            CustomerTableAdapter.init(mContext);
            PromotionTableAdapter.init(mContext);
            view = inflater.inflate(R.layout.restricted_promotion_check_fragment, container, false);
            btnCancel = view.findViewById(R.id.btn_cancel_start_dialog);
            btnStart = view.findViewById(R.id.btn_start);
            tvCustomerName = view.findViewById(R.id.tv_customer_name_start_dialog);
            tvprmid = view.findViewById(R.id.tv_promotion_id);
            tvConfirm = view.findViewById(R.id.tv_confirm);
            tvValue = view.findViewById(R.id.tv_value);
            tventered_value = view.findViewById(R.id.tv_entered_value);
//        tvValue.setText("Available value  : "+ avail_value );
//        tventered_value.setText("Entered Value  : "+ enter_value );
            tvValue.setText(avail_value);
            tventered_value.setText(enter_value);
            String prm_number = PromotionTableAdapter.GetPrm_number(prm_ID);
//        tvCustomerName.setText("Restricted_promotion - "+prm_number);
            tvprmid.setText(prm_number);

//        if(feature_name.equals("CreditLimit")) {
//            tvCustomerName.setText(getResources().getString(R.string.CreditLimit_Amount_Exceeded));
//        }else if(feature_name.equals("Invoice Count")) {
//            tvCustomerName.setText(getResources().getString(R.string.invoice_count_exceeded));
//        }else
//        {
//            tvCustomerName.setText(getResources().getString(R.string.CreditLimit_Days_Exceeded));
//        }

            btnStart.setOnClickListener(v -> {
                // listener.SendRestrictedPromotion(Pageno);
                dismiss();
            });
            btnCancel.setOnClickListener(v -> {
                dismiss();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }
//        fontSizeAssign(screenTextSize);
        return view;

    }

    private void fontSizeAssign(float i) {
//        btnCancel.setTextSize(i);
//        btnStart.setTextSize(i);
        tvCustomerName.setTextSize(i + 2);
        tvConfirm.setTextSize(i + 2);
    }

    private void StartDayFunction() {

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialogOld.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }



}