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
import com.product.sfa.customer.customeroperation.collection.ourOfStock.OrderOutOfStockItemsActivity;
import com.product.sfa.customer.customeroperation.collection.recentorders.RecentOrdersHomeActivity;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerActiveCouponActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.NewSalesJobActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.dynamic.NewSalesJobDynamicActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesActivity;
import com.product.sfa.customer.customeroperation.salesjob.offtakesalesnew.OffTakeSalesDetailActivity;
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

public class CustomerTypeFragment extends DialogFragment implements CustomAlertDialog.OnAlertButtonClickListeners{
    Context mContext;
    RadioButton rBtnCash,rBtnCredit,rBtnHardCash, rBtnPos,rBtnOnlinePay;
    LinearLayout llCash,llcredit,llHardCash,llPos,llOnlinePay;
    ProgressBar progressBar;
    String payment_type="CR",customer_id,transaction_id,isPage,orderNumber;
    Button btnConfirm;
    View view;
   // ServiceJobSummaryListener listener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
       // listener = (ServiceJobSummaryListener) mContext;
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
        NewCollectionHeaderTableAdapter.init(mContext);
        CustomerTableAdapter.init(mContext);
        CustomerVisitStatusTableAdapter.init(mContext);
        Bundle bundle = getArguments();
        if (bundle != null) {

            customer_id = bundle.getString("customer_id");
            transaction_id = bundle.getString("transaction_id");
            orderNumber = bundle.getString("orderNumber");
            isPage = bundle.getString("isPage");

        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("isPage", isPage);

    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_customer_type, container, false);


        rBtnCash = view.findViewById(R.id.rbtn_cash);
        rBtnCredit = view.findViewById(R.id.rbtn_credit);
        rBtnHardCash = view.findViewById(R.id.rbtn_hard_cash);
        rBtnPos = view.findViewById(R.id.rbtn_pos);
        rBtnOnlinePay = view.findViewById(R.id.rbtn_online_pay);
        llCash = view.findViewById(R.id.ll_radio_cash);
        llcredit = view.findViewById(R.id.ll_radio_credit);
        llHardCash = view.findViewById(R.id.ll_hard_cash);
        llPos = view.findViewById(R.id.ll_pos);
        llOnlinePay = view.findViewById(R.id.ll_online_pay);
        btnConfirm = view.findViewById(R.id.btn_confirm_customer_type_fragment);
        progressBar = new ProgressBar(getActivity());
        rBtnHardCash.setChecked(false);
        rBtnHardCash.setTextColor(getResources().getColor(R.color.grey_one));
        rBtnPos.setChecked(false);
        rBtnPos.setTextColor(getResources().getColor(R.color.grey_one));
        rBtnOnlinePay.setChecked(false);
        rBtnOnlinePay.setTextColor(getResources().getColor(R.color.grey_one));
        rBtnHardCash.setEnabled(false);
        rBtnOnlinePay.setEnabled(false);
        rBtnPos.setEnabled(false);
        if(CustomerTableAdapter.getPaymentSubTypes(customer_id).contains("OP") && LoginSharedPref.getRotSettlement().contains("OP")){
            rBtnOnlinePay.setVisibility(View.VISIBLE);
        }
        else {
            rBtnOnlinePay.setVisibility(View.GONE);
        }
        if(CustomerTableAdapter.getPaymentSubTypes(customer_id).contains("POS") && LoginSharedPref.getRotSettlement().contains("POS")){
            rBtnPos.setVisibility(View.VISIBLE);
        }
        else {
            rBtnPos.setVisibility(View.GONE);
        }
        if(CustomerTableAdapter.getPaymentSubTypes(customer_id).contains("HC") && LoginSharedPref.getRotSettlement().contains("HC")){
            rBtnHardCash.setVisibility(View.VISIBLE);
        }
        else {
            rBtnHardCash.setVisibility(View.GONE);
        }
        listeners();
        return view;
    }

    private void listeners() {
        rBtnCash.setOnClickListener(v -> {
            if (rBtnCash.isChecked()) {
                rBtnCredit.setChecked(false);
                rBtnCredit.setTextColor(getResources().getColor(R.color.grey_one));
                rBtnHardCash.setTextColor(getResources().getColor(R.color.grey_four));
                rBtnPos.setTextColor(getResources().getColor(R.color.grey_four));
                rBtnOnlinePay.setTextColor(getResources().getColor(R.color.grey_four));
                rBtnHardCash.setEnabled(true);
                rBtnOnlinePay.setEnabled(true);
                rBtnPos.setEnabled(true);

//                rBtnHardCash.setChecked(true);
//                    rBtnOnlinePay.setChecked(false);
//                    rBtnPos.setChecked(false);
//                    payment_type = "HC";
                if(CustomerTableAdapter.getPaymentSubTypes(customer_id).contains("HC") && LoginSharedPref.getRotSettlement().contains("HC")){
                    rBtnHardCash.setChecked(true);
                    payment_type = "HC";
                }
                else {
                    rBtnHardCash.setChecked(false);
                    if(CustomerTableAdapter.getPaymentSubTypes(customer_id).contains("POS") && LoginSharedPref.getRotSettlement().contains("POS")){
                        rBtnPos.setChecked(true);
                        rBtnOnlinePay.setChecked(false);
                        payment_type ="POS";
                    }
                    else if(CustomerTableAdapter.getPaymentSubTypes(customer_id).contains("OP") && LoginSharedPref.getRotSettlement().contains("OP")){
                        rBtnOnlinePay.setChecked(true);
                        rBtnPos.setChecked(false);
                        payment_type ="OP";
                    }
                }

//                rBtnPos.setChecked(false);
//                payment_type = "CS";
            }
        });
        rBtnCredit.setOnClickListener(v -> {
            if (rBtnCredit.isChecked()) {
                rBtnCash.setChecked(false);
                rBtnCash.setTextColor(getResources().getColor(R.color.grey_one));
                rBtnHardCash.setChecked(false);
                rBtnHardCash.setEnabled(false);
                rBtnHardCash.setTextColor(getResources().getColor(R.color.grey_one));
                rBtnPos.setChecked(false);
                rBtnPos.setEnabled(false);
                rBtnPos.setTextColor(getResources().getColor(R.color.grey_one));
                rBtnOnlinePay.setChecked(false);
                rBtnOnlinePay.setEnabled(false);
                rBtnOnlinePay.setTextColor(getResources().getColor(R.color.grey_one));
//                rBtnPos.setChecked(false);
                payment_type = "CR";
            }
        });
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
            if(rBtnCash.isChecked()) {
                if (rBtnHardCash.isChecked() || rBtnOnlinePay.isChecked() || rBtnPos.isChecked()) {
                    if(isPage.equals("addNew")) {
                        Intent intent = new Intent(getActivity(), CollectionDetailActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("orderNumber", orderNumber);
                        startActivity(intent);
                        dismiss();
                    }
                    else if(isPage.equals("suggestedOrder")) {
                        Intent intent = new Intent(getActivity(), CollectionDetailActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("orderNumber", orderNumber);
                        startActivity(intent);
                        dismiss();
                    }
                    else if(isPage.equals("suggestedSales")) {
                        Intent intent = new Intent(getActivity(), SalesActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("orderNumber", orderNumber);
                        startActivity(intent);
                        dismiss();
                    }
                    else if(isPage.equals("recent")){
                        Intent intent = new Intent(getActivity(), RecentOrdersHomeActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("orderNumber", orderNumber);
                        startActivity(intent);
                        dismiss();
                    }
                    else if(isPage.equals("recentSales")){
                        Intent intent = new Intent(getActivity(), SelectInvoiceActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("orderNumber", orderNumber);
                        startActivity(intent);
                        dismiss();
                    }

                    else if(isPage.equals("orderDelivery")){
                        Intent intent = new Intent(getActivity(), SelectOrderDeliveryActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("orderNumber", orderNumber);
                        startActivity(intent);
                        dismiss();
                    }

                    else if(isPage.equals("AddNewRedeemCoupon")){
                        Intent intent = new Intent(getActivity(), CustomerActiveCouponActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("orderNumber", orderNumber);
                        startActivity(intent);
                        dismiss();
                    }
                    else if(isPage.equals("freeSample")) {
                        Intent intent = new Intent(getActivity(), CollectionDetailActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("orderNumber", orderNumber);
                        startActivity(intent);
                        dismiss();
                    }
                    else if(isPage.equals("OOS")) {
                        Intent intent = new Intent(getActivity(), OrderOutOfStockItemsActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("orderNumber", orderNumber);
                        startActivity(intent);
                        dismiss();
                    }
                    else if(isPage.equals("offTakeSales")){
                        Intent intent = new Intent(getActivity(), OffTakeSalesDetailActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("isPage", "addNew");
                        intent.putExtra("id","0");
                        intent.putExtra("HeaderId","");
                        startActivity(intent);
                        dismiss();
                    }
//                    else if(isPage.equals("serviceJob")){
//                        listener.SaveDataCash(payment_type,"");
//
//                        dismiss();
//                    }

                    else {
                       // Intent intent = new Intent(getActivity(), NewSalesJobActivity.class);
                        Intent intent = new Intent(getActivity(), NewSalesJobDynamicActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("orderNumber", orderNumber);
                        startActivity(intent);
                        dismiss();
                    }
                }
                else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.payment_type_needed), getResources().getString(R.string.ok),
                            "", "start",null);
                }
            }
            else {
                if (rBtnCredit.isChecked()) {
                    if(isPage.equals("addNew")) {
                        Intent intent = new Intent(getActivity(), CollectionDetailActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("orderNumber", orderNumber);
                        startActivity(intent);
                        dismiss();
                    }
                    else if(isPage.equals("suggestedOrder")) {
                        Intent intent = new Intent(getActivity(), CollectionDetailActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("payment_type", payment_type);
                        startActivity(intent);
                        dismiss();
                    }
                    else if(isPage.equals("suggestedSales")) {
                        Intent intent = new Intent(getActivity(), SalesActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("payment_type", payment_type);
                        startActivity(intent);
                        dismiss();
                    }
                    else if(isPage.equals("recent")){
                        Intent intent = new Intent(getActivity(), RecentOrdersHomeActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        startActivity(intent);
                        dismiss();
                    }
                    else if(isPage.equals("recentSales")){
                        Intent intent = new Intent(getActivity(), SelectInvoiceActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        startActivity(intent);
                        dismiss();
                    }
                    else if(isPage.equals("orderDelivery")){
                        Intent intent = new Intent(getActivity(), SelectOrderDeliveryActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        startActivity(intent);
                        dismiss();
                    }
                    else if(isPage.equals("offTakeSales")){
                        Intent intent = new Intent(getActivity(), OffTakeSalesDetailActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("isPage", "addNew");
                        intent.putExtra("id","0");
                        intent.putExtra("HeaderId","");
                        startActivity(intent);
                        dismiss();
                    }
                    else if(isPage.equals("AddNewRedeemCoupon")){
                        Intent intent = new Intent(getActivity(), CustomerActiveCouponActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("orderNumber", orderNumber);
                        startActivity(intent);
                        dismiss();
                    }
                    else if(isPage.equals("freeSample")) {
                        Intent intent = new Intent(getActivity(), CollectionDetailActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("orderNumber", orderNumber);
                        startActivity(intent);
                        dismiss();
                    }
                    else {
                      //  Intent intent = new Intent(getActivity(), NewSalesJobActivity.class);
                        Intent intent = new Intent(getActivity(), NewSalesJobDynamicActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("isPage", isPage);
                        startActivity(intent);
                        dismiss();
                    }
                }
                else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.payment_type_needed), getResources().getString(R.string.ok),
                            "", "start",null);
                }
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