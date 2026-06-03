package com.product.sfa.customer.customeroperation.startexitprocess;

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
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import com.product.sfa.OverRideFragment;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.CreditapprovalListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import static com.product.sfa.utils.MyApplication.screenTextSize;

public class CustomerCreditAlertFragment  extends DialogFragment {
    private Button btnStart, btnCancel;
    TextView tvCustomerName, tvConfirm,tvMessage;
    View view;
    String customer_id,feature_name,message,totalinvamtnew,cuscreditdays,creditlimitdays,totalinvamttopaid,usedcreditlimit, cuscreditlimit, creditlimit, orderamt;
    Context mContext;
    CreditapprovalListener listener;


    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mContext = context;
        listener = (CreditapprovalListener) mContext;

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
            feature_name = bundle.getString("feature_name");
            message = bundle.getString("message");
            totalinvamtnew = bundle.getString("totalinvamtnew");
            cuscreditdays = bundle.getString("cuscreditdays");
            creditlimitdays = bundle.getString("creditlimitdays");
            usedcreditlimit = bundle.getString("usedcreditlimit");
            cuscreditlimit = bundle.getString("cuscreditlimit");
            creditlimit = bundle.getString("creditlimit");
            orderamt = bundle.getString("orderamt");
            totalinvamttopaid = bundle.getString("totalinvamttopaid");
        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("feature_name", feature_name);
        outState.putString("message", message);
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            LocationTableAdapter.init(mContext);
            CustomerTableAdapter.init(mContext);
            view = inflater.inflate(R.layout.customer_credit_alert_fragment, container, false);
            btnCancel = view.findViewById(R.id.btn_cancel_start_dialog);
            btnStart = view.findViewById(R.id.btn_start);
            tvCustomerName = view.findViewById(R.id.tv_customer_name_start_dialog);
            tvMessage = view.findViewById(R.id.tv_message);
            if (feature_name.equals("CreditLimit")) {
                tvCustomerName.setText(getResources().getString(R.string.CreditLimit_Amount_Alert));
            } else if (feature_name.equals("CreditDays and CreditLimit")) {
                tvCustomerName.setText(getResources().getString(R.string.CreditLimit_days_Alert));
            } else {
                tvCustomerName.setText(getResources().getString(R.string.CreditLimit_Days_Alert));
            }
            tvMessage.setText(message);

            btnStart.setOnClickListener(v -> {
                listener.garceAlert(customer_id, "", "", feature_name, totalinvamtnew, cuscreditdays, creditlimitdays, usedcreditlimit, cuscreditlimit, creditlimit, orderamt, totalinvamttopaid);
                dismiss();
            });
            btnCancel.setOnClickListener(v -> {
                dismiss();
            });
            fontSizeAssign(screenTextSize);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }

        return view;

    }

    private void fontSizeAssign(float i) {
        tvCustomerName.setTextSize(i + 2);
        tvMessage.setTextSize(i + 2);
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }


}
