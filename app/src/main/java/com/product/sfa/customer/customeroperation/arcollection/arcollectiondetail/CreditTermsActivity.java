package com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionListActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;

import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.ARCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;

import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class CreditTermsActivity extends AppCompatActivity {

    TextView tvQuotationAmt,tvActivityTitle,tvTotCreditLimitAmt,tvTotOutstandingAmt,tvTotChequeAmt,tvConsumedCrAmt,tvOrderAmt,tvAvailableCrAmount,tvCreditLimitAmt,tvGraceLimitAmt,tvHoldAmount;
    View albView;
    ImageView ivBack;
    RelativeLayout rlBack,rlViewDetail;
    String customer_id, transaction_id;
    CustomerDataModel customerDataModel = new CustomerDataModel();
    private final ArrayList<ArCollectionArrayList> item_list = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();

    private ArrayList<ArCollectionMasterModel> masterListWithAllStatus = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list_ARWithAllStatus = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            ARCollectionHeaderTableAdapter.init(this);
            ARCollectionDetailTableAdapter.init(this);
            CusOrderAmtTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            RecentOrderDeliveryHeaderTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            setContentView(R.layout.activity_credit_terms);

            getIntentValues();
            cast();
            getCustomerARDataFromDB(customer_id);

            initValuesToViews();
            listeners();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }

    private void getCustomerARDataFromDB(String cusID) {
        try {
            masterList.clear();
            masterList = ARCollectionTableMasterAdapter.getARMasterData(cusID);

            masterListWithAllStatus.clear();
            masterListWithAllStatus = ARCollectionTableMasterAdapter.getARMasterDataWithAllStatus(cusID);

            getCustomerData();
            if (masterList.isEmpty()) {
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void clearData() {
        item_list.clear();
    }


    private void getCustomerData() {
        try {
            clearData();
            for (int i = 0; i < masterList.size(); i++) {
                ArCollectionArrayList model = new ArCollectionArrayList();
                model.setInvoiceID(masterList.get(i).getInvId());
                model.setInvoiceNumber(masterList.get(i).getInvNumber());
                model.setInvoiceAmount(masterList.get(i).getInvTotalAmt());
                model.setBalanceAmount(masterList.get(i).getInvBalance());
                model.setPdcamount(masterList.get(i).getPdcAmount());
                model.setAllocatedAmount("0");
                model.setMode_status(masterList.get(i).getMode_status());
                model.setInvoiceDate(masterList.get(i).getDate());
                item_list.add(model);
            }
            item_list_ARWithAllStatus.clear();
            for (int i = 0; i < masterListWithAllStatus.size(); i++) {
                ArCollectionArrayList model = new ArCollectionArrayList();
                model.setInvoiceID(masterListWithAllStatus.get(i).getInvId());
                model.setInvoiceNo(masterListWithAllStatus.get(i).getInvNumber());
                model.setInvAmount(masterListWithAllStatus.get(i).getInvTotalAmt());
                model.setBalAmount(masterListWithAllStatus.get(i).getInvBalance());
                model.setPdcamount(masterListWithAllStatus.get(i).getPdcAmount());
                model.setAllocatedAmount("0");
                model.setDate(masterListWithAllStatus.get(i).getDate());
                item_list_ARWithAllStatus.add(model);
            }
            customerDataModel = CustomerTableAdapter.getSingleRouteCustomers(customer_id);
            String strGraceLimit = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(customerDataModel.getRcs_Grace_Amount()));
            tvGraceLimitAmt.setText(strGraceLimit);
            String strTotalCreditLimit = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(customerDataModel.getRcs_TotalCreditLimit()));
            tvTotCreditLimitAmt.setText(strTotalCreditLimit);
            double creditLimit = Double.parseDouble(strTotalCreditLimit.replace(",", ""));
            double graceLimit = Double.parseDouble(strGraceLimit.replace(",", ""));
            double total = creditLimit - graceLimit;
            String strCreditLimit = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total);
            tvCreditLimitAmt.setText(strCreditLimit);
            tvConsumedCrAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", getTotalBalance() + getTotalPDC()));
            //tvTotChequeAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", getTotalPDC()));
            //String count=String.valueOf(getTotalPDCcount());
            //String value=String.valueOf(getTotalPDC());
            String value = ARCollectionHeaderTableAdapter.getHoldAmountValueNew(customer_id);
            String count = ARCollectionHeaderTableAdapter.getHoldAmountCountNew(customer_id);
            tvTotChequeAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                    Double.parseDouble(value)) + "(" + count + ")");
            tvOrderAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", getTotalOrderAmt()));
            tvQuotationAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", getTotalQuotationAmt()));
            double tot = 0.00;
            tot = getTotalBalance() + getTotalQuotationAmt() + getTotalOrderAmt() + getTotalPDC();
            tvTotOutstandingAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", getTotalBalance()));
            double avail = 0.00;
            avail = Double.parseDouble(customerDataModel.getRcs_TotalCreditLimit()) - tot;
            tvAvailableCrAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", avail));
            String chequeAmountStr = tvTotChequeAmt.getText().toString();
            double chequeAmount = 0.0;
//        chequeAmount = Double.parseDouble(chequeAmountStr);
            if (chequeAmountStr.contains("(")) {
                chequeAmountStr = chequeAmountStr.split("\\(")[0].trim(); // Removes "(1)"
            }
            chequeAmount = Double.parseDouble(chequeAmountStr);
//        chequeAmount = safeParseAmount(tvTotChequeAmt.getText().toString());

            if (chequeAmount > 0) {
                tvHoldAmount.setText(getResources().getString(R.string.total_hold_amount_click_to_view_details));
            } else {
                tvHoldAmount.setText(getResources().getString(R.string.Total_Hold_Amount));
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    public static double safeParseAmount(String str) {
        try {
            return Double.parseDouble(str.split("\\(")[0].trim()); // removes "(0)" part
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0;
        }
    }

    private double getTotalOrderAmt() {

        double total = 0.000;

        //total= Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getTotalAmount(customer_id));
        total= CusOrderAmtTableAdapter.getTotalOrderAmount(customer_id);

        String strTotal = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total);
        return Double.parseDouble(strTotal);

    }

    private double getTotalQuotationAmt() {

        double total = 0.000;
        //total= Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getTotalAmount(customer_id));
        total= CusOrderAmtTableAdapter.getTotalQuoattionAmount(customer_id);

        String strTotal = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total);
        return Double.parseDouble(strTotal);

    }

    private double getTotalPDC() {
        if (item_list_ARWithAllStatus.size() > 0) {
            double total = 0.00;
            for (int i = 0; i < item_list_ARWithAllStatus.size(); i++) {
                total = Double.parseDouble(item_list_ARWithAllStatus.get(i).getPdcamount()) + total;
            }
            String strTotal = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total);
            return Double.parseDouble(strTotal);
        } else {
            return 0.00;
        }
    }

    private double getTotalBalance() {
        if (item_list.size() > 0) {
            double total = 0.00;
            for (int i = 0; i < item_list.size(); i++) {
                total = Double.parseDouble(item_list.get(i).getBalanceAmount()) + total;
            }
            String strTotal = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total);
            return Double.parseDouble(strTotal);
        } else {
            return 0;
        }
    }
    @Override
    public void onBackPressed() {
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
    }


    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvTotCreditLimitAmt = findViewById(R.id.tv_total_credit_limit_amount);
            tvTotOutstandingAmt = findViewById(R.id.tv_total_balance_amt_ar_detail);
            tvTotChequeAmt = findViewById(R.id.tv_Total_cheque_amount);
            tvConsumedCrAmt = findViewById(R.id.tv_consumed_credit_limit_amount);
            tvOrderAmt = findViewById(R.id.tv_order_amount);
            tvQuotationAmt = findViewById(R.id.tv_quotation_amount);
            tvAvailableCrAmount = findViewById(R.id.tv_available_credit_amount);
            rlViewDetail = findViewById(R.id.rl_view_ar_detail);
            tvCreditLimitAmt = findViewById(R.id.tv_credit_limit_amount);
            tvGraceLimitAmt = findViewById(R.id.tv_grace_limit_amount);
            tvHoldAmount = findViewById(R.id.tv_Total_cheque);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void initValuesToViews() {

        tvActivityTitle.setText(getText(R.string.Credit_Terms));
    }
    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });
            rlViewDetail.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(CreditTermsActivity.this, ArCollectionListActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    String amt = "0.0";
                    intent.putExtra("totalCollectedAmount", amt);
                    intent.putExtra("totOutstandingAmt", getTotalBalance());
                    startActivity(intent);
                }
            });
            // Set an OnClickListener on the TextView
            tvTotChequeAmt.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String chequeAmountStr = tvTotChequeAmt.getText().toString();
                    double chequeAmount = 0.0;
                    if (chequeAmountStr.contains("(")) {
                        chequeAmountStr = chequeAmountStr.split("\\(")[0].trim(); // Removes "(1)"
                    }
                    chequeAmount = Double.parseDouble(chequeAmountStr);

                    if (chequeAmount > 0) {
                        Intent intent = new Intent(CreditTermsActivity.this, HoldAmountDetailsActivity.class);
                        intent.putExtra("cusid", customer_id);
                        startActivity(intent);
                    } else {
                    }
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

}