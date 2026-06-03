package com.product.sfa;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

//import androidx.annotation.NonNull;
//import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;

import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailActivity;
import com.product.sfa.customer.customeroperation.collection.recentorders.RecentOrdersHomeActivity;
import com.product.sfa.customer.customeroperation.customercoupon.CouponIssuingActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.NewSalesJobActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.dynamic.NewSalesJobDynamicActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesActivity;
import com.product.sfa.customer.customeroperation.salesjob.selectinvoice.SelectInvoiceActivity;
import com.product.sfa.customer.customeroperation.salesjob.selectinvoice.SelectOrderDeliveryActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;


public class CashTypeCouponFragment extends DialogFragment implements CustomAlertDialog.OnAlertButtonClickListeners{

    Context mContext;
    RadioButton rBtnHardCash, rBtnPos,rBtnOnlinePay;
    Button btnConfirm;
    LinearLayout llHardCash,llPos,llOnlinePay;
    ProgressBar progressBar;
    String customer_id,orderNumber,transaction_id,payment_type = "HC",isPage,subTotal;
    View view;
    //ServiceJobSummaryListener listener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
      //  listener = (ServiceJobSummaryListener) mContext;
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
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        ARCollectionHeaderTableAdapter.init(mContext);
//        NewPreviousReturnHeaderTableAdapter.init(mContext);
        CustomerTableAdapter.init(mContext);

        CustomerVisitStatusTableAdapter.init(mContext);
        Bundle bundle = getArguments();
        if (bundle != null) {

            customer_id = bundle.getString("customer_id");
            transaction_id = bundle.getString("transaction_id");
            isPage = bundle.getString("isPage");


        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("isPage", isPage);
//        if(isPage.equals("serviceJob")){
//            outState.putString("tvSubTotal", subTotal);
//        }

    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_cash_type, container, false);

        rBtnHardCash = view.findViewById(R.id.rbtn_hard_cash);
        rBtnPos = view.findViewById(R.id.rbtn_pos);
        rBtnOnlinePay = view.findViewById(R.id.rbtn_online_pay);
        llHardCash = view.findViewById(R.id.ll_hard_cash);
        llPos = view.findViewById(R.id.ll_pos);
        llOnlinePay = view.findViewById(R.id.ll_online_pay);
        btnConfirm = view.findViewById(R.id.btn_confirm_cash_type_fragment);
        progressBar = new ProgressBar(getActivity());
        if(CustomerTableAdapter.getCouponPaymentSubTypes(customer_id).contains("OP") && LoginSharedPref.getRotSettlement().contains("OP")){
            rBtnOnlinePay.setVisibility(View.VISIBLE);
        }
        else {
            rBtnOnlinePay.setVisibility(View.GONE);
        }
        if(CustomerTableAdapter.getCouponPaymentSubTypes(customer_id).contains("POS") && LoginSharedPref.getRotSettlement().contains("POS")){
            rBtnPos.setVisibility(View.VISIBLE);
        }
        else {
            rBtnPos.setVisibility(View.GONE);
        }
        if(CustomerTableAdapter.getCouponPaymentSubTypes(customer_id).contains("HC") && LoginSharedPref.getRotSettlement().contains("HC")){
            rBtnHardCash.setVisibility(View.VISIBLE);
            rBtnHardCash.setChecked(true);
            payment_type = "HC";

        }
        else {
            rBtnHardCash.setVisibility(View.GONE);
            rBtnHardCash.setChecked(false);
            if(CustomerTableAdapter.getCouponPaymentSubTypes(customer_id).contains("POS") && LoginSharedPref.getRotSettlement().contains("POS")){
                rBtnPos.setChecked(true);
                rBtnOnlinePay.setChecked(false);
                payment_type = "POS";
            }
            else if(CustomerTableAdapter.getCouponPaymentSubTypes(customer_id).contains("OP") && LoginSharedPref.getRotSettlement().contains("OP")){
                rBtnOnlinePay.setChecked(true);
                rBtnPos.setChecked(false);
                payment_type = "OP";
            }
        }
        listeners();
        return view;
    }

    private void listeners() {



        rBtnHardCash.setOnClickListener(v -> {
            if (rBtnHardCash.isChecked()) {
                rBtnOnlinePay.setChecked(false);
                rBtnPos.setChecked(false);
                payment_type = "HC";
            }
        });

        rBtnOnlinePay.setOnClickListener(v -> {
            if (rBtnOnlinePay.isChecked()) {
                rBtnPos.setChecked(false);
                rBtnHardCash.setChecked(false);
                payment_type = "OP";

            }
        });
        rBtnPos.setOnClickListener(v -> {
            if (rBtnPos.isChecked()) {
                rBtnOnlinePay.setChecked(false);
                rBtnHardCash.setChecked(false);
                payment_type = "POS";

            }

        });
        btnConfirm.setOnClickListener(v -> {
            if(rBtnOnlinePay.isChecked() || rBtnPos.isChecked() || rBtnHardCash.isChecked()) {
                if(isPage.equals("addNew")) {
                    Intent intent = new Intent(getActivity(), CouponIssuingActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("payment_type", payment_type);
            startActivity(intent);

                    dismiss();
                }
            }
            else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.payment_type_needed), getResources().getString(R.string.ok),
                        "", "start",null);
            }
        });
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag,Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(getContext())
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
}