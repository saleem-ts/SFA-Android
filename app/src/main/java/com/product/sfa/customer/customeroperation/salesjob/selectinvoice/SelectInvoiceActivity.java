package com.product.sfa.customer.customeroperation.salesjob.selectinvoice;

//import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;

import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;
import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentSalesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;

import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.RecentSalesHomeModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class SelectInvoiceActivity extends AppCompact implements RecentSalesListener, CustomAlertDialogOld.OnAlertButtonClickListeners {

    private ArrayList<RecentSalesHomeModel> recent_list = new ArrayList<>();

    private RecyclerView rvSelectInvoiceList;
    ImageView ivBack;
    TextView tvActivityTitle,tvNodata;
    RelativeLayout rl_title,rlBack;
    View albView;
    String customeId,transactionId,payment_type;
    private SelectInvoiceAdapter selectInvoiceAdapter;
    CustomerDataModel cusData;
    String[] invoiceNumber = {"M1245853","M1245854","M1245855","M1245856"};
    String[] invoiceDate = {"21 Feb 2021","21 Feb 2021","21 Feb 2021","21 Feb 2021"};
    String[] invoiceTime = {"10.30 AM","10.30 AM","10.30 AM","10.30 AM"};
    String[] invoiceAmount = {"1200.00 AED","1200.00 AED","1200.00 AED","1200.00 AED"};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            SalesTransactionHeaderTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            RouteTableAdapter.init(this);
            InvoiceHeaderTableAdapter.init(this);
            InvoiceDetailTableAdapter.init(this);
            StockTableAdapter.init(this);
            BadStockTableAdapter.init(this);
            AssignmentQtyTableAdapter.init(this);
            LineItemDiscTableAdapter.init(this);
            QualificationQtyTableAdapter.init(this);
            RecentSalesTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_select_invoice);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getcustomerdata();
            listeners();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customeId = getIntent().getStringExtra("customer_id");
            transactionId = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent)
            );
        }

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customeId  = savedInstanceState.getString("customer_id");
        transactionId = savedInstanceState.getString("transaction_id");
        payment_type = savedInstanceState.getString("payment_type");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id",  customeId );
        outState.putString("transaction_id",transactionId);
        outState.putString("payment_type",payment_type);
    }
    private void getcustomerdata() {

//        invoiceList.clear();
//        for (int i = 0; i < invoiceNumber.length; i++) {
//            SalesJobHomeDataModel model = new SalesJobHomeDataModel();
//            model.setInvoiceNumber(invoiceNumber[i]);
//            model.setInvoiceDate(invoiceDate[i]);
//            model.setInvoiceTime(invoiceTime[i]);
//            model.setInvoiceAmount(invoiceAmount[i]);
//
//            invoiceList.add(model);
//
//        }
//        selectInvoiceAdapter.notifyDataSetChanged();
        try {
            recent_list.addAll(RecentSalesTableAdapter.getAllRecentSalesHeaderData(customeId));
            //recent_list.addAll(InvoiceHeaderTableAdapter.getAllRecentSalesHeaderData(customeId));
            if (recent_list.size() <= 0) {
                tvNodata.setVisibility(View.VISIBLE);
            } else {
                tvNodata.setVisibility(View.GONE);
            }
            selectInvoiceAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    private void cast() {
        try {
            albView = findViewById(R.id.abl_title);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_title = albView.findViewById(R.id.rl_title);
            rvSelectInvoiceList = findViewById(R.id.rv_invoice_list_select_invoice);
            tvNodata = findViewById(R.id.tv_nodata_Cus_item_list);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.select_invoice));
    }

    private void initCustomerRecyclerView() {
        try {
            rvSelectInvoiceList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            selectInvoiceAdapter = new SelectInvoiceAdapter(this, recent_list);
            rvSelectInvoiceList.setAdapter(selectInvoiceAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }


    private void deleteSalesTable() {
        SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
//        chmodel.setTransactionID(transactionId);
//        chmodel.setCusId(cusId);
//        chmodel.setUsrId(LoginSharedPref.getUsrId());
//        if ((isPage.equals("edit"))){
//            NewCollectionHeaderTableAdapter.deleteCollection(Integer.parseInt(headId));
//            NewCollectionDetailTableAdapter.deleteCollection(Integer.parseInt(headId));
//        }
//        if ((isPage.equals("recent"))){
//            NewCollectionHeaderTableAdapter.deleteCollection(Integer.parseInt(headIdRecent));
//            NewCollectionDetailTableAdapter.deleteCollection(Integer.parseInt(headIdRecent));
//        }
        SalesTransactionHeaderTableAdapter.deletetrxnhdr();
        SalesTransactionDetailTableAdapter.deletetrxndetail();
        AssignmentQtyTableAdapter.deletetempAssignmentData();
        LineItemDiscTableAdapter.deletePromoRangeData();
        QualificationQtyTableAdapter.deletetempAssignmentData();
//        SalesTransactionHeaderTableAdapter.insertNewSalesHeader(chmodel);
        SalesHeaderEntry();
    }

    private void SalesHeaderEntry() {
        try {
            long pKey = 0;
            SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
            chmodel.setTransactionID(transactionId);
            chmodel.setCusId(customeId);
            chmodel.setUsrId(LoginSharedPref.getUsrId());
            chmodel.setPayment_type(payment_type);
            chmodel.setScheduledRequestNumber("0");
            chmodel.setRetType("");
//        if ((isPage.equals("edit"))){

//        }
            pKey = SalesTransactionHeaderTableAdapter.insertNewSalesHeader(chmodel);
            //String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(customeId)
            //       + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;

            String invseq = RouteTableAdapter.GetNextInvSequence();
            String invoiceNumber = "INV_" + LoginSharedPref.getRouteCode() + "_" + invseq;
            cusData = CustomerTableAdapter.getSingleCustomerType(customeId);
            String altinvoiceNumber = "";
            if (cusData.getIsaltinvreq().equals("Y")) {
                String altinvseq = RouteTableAdapter.GetNextAltInvSequence();
                String altinvyear = RouteTableAdapter.GetAltInvYear();
                altinvoiceNumber = altinvyear + "" + LoginSharedPref.getAltRotCode() + "" + altinvseq;
            } else {
                altinvoiceNumber = "";
            }
            SalesTransactionHeaderTableAdapter.updateSalesNumber(pKey, invoiceNumber, altinvoiceNumber);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }



    @Override
    public void intentPage(int pos) {
      //  deleteSalesTable();
        try {
            Intent intent = new Intent(SelectInvoiceActivity.this, SalesActivity.class);
            intent.putExtra("customer_id", customeId);
            intent.putExtra("salID", recent_list.get(pos).getSalID());
            intent.putExtra("headIdRecent", String.valueOf(recent_list.get(pos).getpKey()));
            intent.putExtra("isPage", "recentSales");
            intent.putExtra("transaction_id", transactionId);
            intent.putExtra("payment_type", payment_type);
            intent.putExtra("recent_type", recent_list.get(pos).getRecentType());
            startActivity(intent);
            finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}