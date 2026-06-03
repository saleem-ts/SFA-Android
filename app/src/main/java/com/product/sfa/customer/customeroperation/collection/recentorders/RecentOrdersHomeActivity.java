package com.product.sfa.customer.customeroperation.collection.recentorders;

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
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;

import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrdersTableAdapter;

import com.product.sfa.utils.sqlite.model.SalesOrderHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.screenTextSize;

public class RecentOrdersHomeActivity extends AppCompact implements RecentOrderListener{
    View albView;
    ImageView ivBack;
    TextView tvActivityTitle;
    RecyclerView rvItems;
    RelativeLayout rlTitle,rlBack;
    String customeId,transactionId,payment_type;
    private RecentOrderHomeAdapter recent_adapter;
    private ArrayList<RecentOrderHomeModel> recent_list = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            RecentOrdersTableAdapter.init(this);
            NewCollectionHeaderTableAdapter.init(this);
            CollectionHeaderTableAdapter.init(this);
            SalesOrderHeaderTableAdapter.init(this);
            SalesOrderDetailTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_recent_orders_home);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            fontSizeAssign(screenTextSize);
            getRecentData();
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

    private void getRecentData() {
        try {
            recent_list.clear();
            recent_list.addAll(RecentOrdersTableAdapter.getAllRecentHeaderDataNew(customeId));
            recent_adapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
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
                .setListener((CustomAlertDialogOld.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customeId = getIntent().getStringExtra("customer_id");
            transactionId = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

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

    @Override
    public void onBackPressed() {
        finish();
    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }

    private void fontSizeAssign(float i) {
        tvActivityTitle.setTextSize(i + 2);
    }

    private void initCustomerRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_recent_orders_home);
            rvItems.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            recent_adapter = new RecentOrderHomeAdapter(this, recent_list, "collection");
            rvItems.setAdapter(recent_adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.select_previous_order));
    }


    private void deleteSalesTable() {
        SalesOrderHeaderDataModel chmodel = new SalesOrderHeaderDataModel();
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
        SalesOrderHeaderTableAdapter.deletetrxnhdr();
        SalesOrderDetailTableAdapter.deletetrxndetail();
//        SalesTransactionHeaderTableAdapter.insertNewSalesHeader(chmodel);
        SalesHeaderEntry();
    }

    private void SalesHeaderEntry() {
        try {
            long pKey = 0;
            SalesOrderHeaderDataModel chmodel = new SalesOrderHeaderDataModel();
            chmodel.setTransaction_id(transactionId);
            chmodel.setCus_id(customeId);
//        if ((isPage.equals("edit"))){

//        }
            pKey = SalesOrderHeaderTableAdapter.insertNewCollectionHeader(chmodel);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        //String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(customer_id)
        //        + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;
        //SalesOrderHeaderTableAdapter.updateSalesNumber(pKey, orderNumber);

//
    }


    private void cast() {
        albView = findViewById(R.id.abl_title_recent_orders_home);
        ivBack = albView.findViewById(R.id.iv_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rlTitle = albView.findViewById(R.id.rl_title);
        rlBack = albView.findViewById(R.id.rl_back);
    }

    @Override
    public void intentPage(int pos) {
        try {

            //deleteSalesTable();
            Intent intent = new Intent(RecentOrdersHomeActivity.this, CollectionDetailActivity.class);
            intent.putExtra("customer_id", customeId);
            intent.putExtra("orderId", recent_list.get(pos).getOrderId());
            intent.putExtra("ordNumber", recent_list.get(pos).getOrderNumber());
            intent.putExtra("pkey", String.valueOf(recent_list.get(pos).getpKey()));
            intent.putExtra("isPage", "recent");
            intent.putExtra("transaction_id", transactionId);
            intent.putExtra("typee", recent_list.get(pos).getTypee());
            intent.putExtra("payment_type", payment_type);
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
}