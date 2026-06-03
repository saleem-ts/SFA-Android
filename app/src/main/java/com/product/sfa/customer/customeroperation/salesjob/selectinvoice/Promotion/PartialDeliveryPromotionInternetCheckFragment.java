package com.product.sfa.customer.customeroperation.salesjob.selectinvoice.Promotion;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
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

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PDPromotionListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.DeliveryStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryDetailTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import static com.product.sfa.utils.MyApplication.screenTextSize;

public class PartialDeliveryPromotionInternetCheckFragment extends DialogFragment  implements  CustomAlertDialog.OnAlertButtonClickListeners{
    private Button btnStart, btnCancel;
    TextView tvCustomerName, tvConfirm;
    View view;
    String customer_id,prm_id,Pageno,feature_name,orderType;
    Context mContext;
    String [] features;
    String transaction_id,payment_type,isPage,salID,headIdRecent;
    Long headerkey;



    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mContext = context;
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
            transaction_id = bundle.getString("transaction_id");
            payment_type= bundle.getString("payment_type");
            isPage= bundle.getString("isPage");
            salID= bundle.getString("salID");
            headIdRecent= bundle.getString("headIdRecent");
            headerkey= bundle.getLong("headerkey");
            //transaction_count = bundle.getString("transaction_count");
            //cusStartType = bundle.getString("cusStartType");
        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("payment_type", payment_type);
        outState.putString("isPage", isPage);
        outState.putString("salID", salID);
        outState.putString("headIdRecent", headIdRecent);
        outState.putLong("headerkey", headerkey);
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
            view = inflater.inflate(R.layout.pd_promotion_internet_check_fragment, container, false);
            btnCancel = view.findViewById(R.id.btn_cancel_start_dialog);
            btnStart = view.findViewById(R.id.btn_start);
            tvCustomerName = view.findViewById(R.id.tv_customer_name_start_dialog);
            tvConfirm = view.findViewById(R.id.tv_confirm);
            String zeroOrFull = CustomerTableAdapter.getRCS_OFFLINE_FG_QTY(customer_id);
            if (zeroOrFull.contains("ZQ")){
                tvConfirm.setText(R.string.For_PD_Promotion_Internet_should_be_there);}
            else if (zeroOrFull.contains("FQ")){
                tvConfirm.setText(R.string.For_PD_Promotion_Internet_should_be_thereFD);}
                    tvCustomerName.setText(R.string.Partial_Delivery_Promotion);

            btnStart.setOnClickListener(v -> {
                //listener.SendRestrictedPromotion(Pageno);
                if (zeroOrFull.contains("ZQ")) {
                    DeliveryStatusTableAdapter.updateFgQtyZQ(salID, RecentOrderDeliveryDetailTableAdapter.DelFgQty(salID));
                    Intent intent = new Intent(mContext, InvoiceSummaryActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("salID", salID);
                    intent.putExtra("headIdRecent", headIdRecent);
                    startActivity(intent);
                    dismiss();
                } else {
                    DeliveryStatusTableAdapter.updateFgQtyFQ(salID);
                    Intent intent = new Intent(mContext, PromotionReviewFgDelActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("salID", salID);
                    intent.putExtra("headIdRecent", headIdRecent);
                    intent.putExtra("headerkey", headerkey);
                    intent.putExtra("PD", "Y");
                    startActivity(intent);
                    dismiss();
                }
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
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "");

        }
        return view;

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(getContext())
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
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


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}