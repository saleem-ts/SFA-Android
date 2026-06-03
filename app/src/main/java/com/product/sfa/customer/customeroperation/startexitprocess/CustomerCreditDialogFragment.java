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
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import static com.product.sfa.utils.MyApplication.screenTextSize;

public class CustomerCreditDialogFragment extends DialogFragment  {
    private Button btnStart, btnCancel;
    TextView tvCustomerName, tvConfirm;
    View view;
    String customer_id,feature_name,orderType;
    Context mContext;
    CreditapprovalListener listener;
    String [] features;
    String Message;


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
            orderType = bundle.getString("orderType");
            features = feature_name.split(",");
            //transaction_count = bundle.getString("transaction_count");
            //cusStartType = bundle.getString("cusStartType");
        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("feature_name", feature_name);
        outState.putString("orderType", orderType);
        features = feature_name.split(",");
        //outState.putString("transaction_count", transaction_count);
        //outState.putString("cusStartType", cusStartType);
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            setCancelable(true);
            LocationTableAdapter.init(mContext);
            CustomerTableAdapter.init(mContext);
            view = inflater.inflate(R.layout.customer_credit_dialog_fragment, container, false);
            btnCancel = view.findViewById(R.id.btn_cancel_start_dialog);
            btnStart = view.findViewById(R.id.btn_start);
            tvCustomerName = view.findViewById(R.id.tv_customer_name_start_dialog);
            tvConfirm = view.findViewById(R.id.tv_confirm);
            if (feature_name.equals("CreditLimit")) {
                tvCustomerName.setText(getResources().getString(R.string.CreditLimit_Amount_Exceeded));
            } else if (feature_name.equals("Invoice Count")) {
                tvCustomerName.setText(getResources().getString(R.string.invoice_count_exceeded));
            } else {
                tvCustomerName.setText(getResources().getString(R.string.CreditLimit_Days_Exceeded));
            }
            for (int i = 0; i < features.length; i++) {
                if (features[i].equalsIgnoreCase("CreditDays")) {
                    features[i] = getResources().getString(R.string.Credit_Days);
                } else if (features[i].equalsIgnoreCase("CreditLimit")) {
                    features[i] = getResources().getString(R.string.credit_limit);
                } else if (features[i].equalsIgnoreCase("Invoice Count")) {
                    features[i] = getResources().getString(R.string.Invoice_Count);
                }
            }

            if (features.length == 2) {
                Message = features[0] + " and " + features[1] + " " + getResources().getString(R.string.Exceeded);
            } else if (features.length == 3) {
                Message = features[0] + ", " + features[1] + " and " + features[2] + " " + getResources().getString(R.string.Exceeded);
            } else if (features.length == 1) {
                Message = features[0] + " " + getResources().getString(R.string.Exceeded);
            }
            tvCustomerName.setText(Message);

//        if(feature_name.equals("CreditLimit")) {
//            tvCustomerName.setText(getResources().getString(R.string.CreditLimit_Amount_Exceeded));
//        }else if(feature_name.equals("Invoice Count")) {
//            tvCustomerName.setText(getResources().getString(R.string.invoice_count_exceeded));
//        }else
//        {
//            tvCustomerName.setText(getResources().getString(R.string.CreditLimit_Days_Exceeded));
//        }

            btnStart.setOnClickListener(v -> {
                if (LoginSharedPref.getrot_OverrideOnline().equals("Y")) {
                    listener.SendCreditApproval(customer_id, feature_name);
                    dismiss();

                } else {
                    OverRideFragment override = new OverRideFragment();
                    Bundle bundle = new Bundle();
                    CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

                    bundle.putString("customer_id", customer_id);
                    bundle.putString("customer_code", cusData.getCus_Code());
                    bundle.putString("customer_name", cusData.getCus_Name());
                    bundle.putString("transaction_count", "0");
                    bundle.putString("start_type", feature_name);
                    bundle.putString("orderType", orderType);
                    bundle.putString("customer_arabic", cusData.getCusNameArabic());
                    override.setArguments(bundle);
                    override.show(getParentFragmentManager(), "ManualStart");
                    dismiss();
                }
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

    private void fontSizeAssign(float i) {
//        btnCancel.setTextSize(i);
//        btnStart.setTextSize(i);
        tvCustomerName.setTextSize(i + 2);
        tvConfirm.setTextSize(i + 2);
    }

    private void StartDayFunction() {

    }



}