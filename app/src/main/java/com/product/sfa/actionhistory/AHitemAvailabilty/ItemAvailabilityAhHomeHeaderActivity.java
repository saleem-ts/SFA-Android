package com.product.sfa.actionhistory.AHitemAvailabilty;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemAvilabiltyTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.AHSelIssuedCouponHeader;
import static com.product.sfa.utils.volley.Constants.AHSelIssuedCouponHeaderKeys;
import static com.product.sfa.utils.volley.Constants.AHSelIssuedCouponHeaderTag;
import static com.product.sfa.utils.volley.Constants.AHSelItemAvailabilityHeaderKeys;
import static com.product.sfa.utils.volley.Constants.AHSelItemAvailabilityHeaderPhp;
import static com.product.sfa.utils.volley.Constants.AHSelItemAvailabilityHeaderTag;

public class ItemAvailabilityAhHomeHeaderActivity extends AppCompact implements  CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{


    private ImageView ivBack;
    private TextView tvActivityTitle, tvCount, tvNodata;
    RecyclerView rv_item_Availability;
    ItemAvailabilityAhHomeHeaderAdapter item_Adapter;
    private ArrayList<ItemAvailabilityDataModel> dataModel = new ArrayList<>();
    String fromPage, customerID,transaction_id ;
    RelativeLayout rl_Back;
    LanguageManager languageManager;
    ProgressBar progressBar;
    private LogFile logFile;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            ItemAvilabiltyTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            setContentView(R.layout.activity_item_availability_ah_home_header);
            getIntentValues();
            cast();
            initView();
            action();
            initRecyclerView();
            getItemData();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("fromPage")) {
            customerID = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException("No intentFlag and customerID has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customerID = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customerID);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);
    }
    private void action() {
        rl_Back.setOnClickListener(view -> {
            finish();
        });
    }

    private void initView() {

        if (fromPage.equals("kpi")){
            tvActivityTitle.setText(getString(R.string.kpi_Item_Availability));
        }else {
            tvActivityTitle.setText(getString(R.string.AH_Item_Availability));
        }
    }

    private void cast() {
        View ablView = findViewById(R.id.abl_item_avilability_ah_header);
        ivBack = ablView.findViewById(R.id.iv_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        tvCount = findViewById(R.id.tv_item_header_count);
        rv_item_Availability = findViewById(R.id.rv_item_avilability_ah_header);
        tvNodata = findViewById(R.id.tv_survey_header_nodata);
        rl_Back = ablView.findViewById(R.id.rl_back);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
    }

    private void initRecyclerView() {
        LinearLayoutManager linearLayoutManager;
        linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,
                false);
        rv_item_Availability.setLayoutManager(linearLayoutManager);
        item_Adapter = new ItemAvailabilityAhHomeHeaderAdapter(ItemAvailabilityAhHomeHeaderActivity.this, dataModel, fromPage);
        rv_item_Availability.setAdapter(item_Adapter);
    }

    private void getItemData() {
        try{
            if(fromPage.equals("ahHome")){
                customerID="";
            }

            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(MyApplication.URLNEW + AHSelItemAvailabilityHeaderPhp)
                        .setTag(AHSelItemAvailabilityHeaderTag)
                        .setListener(this)
                        .setKeys(AHSelItemAvailabilityHeaderKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),customerID, LoginSharedPref.getRotCompanyCode(),LoginSharedPref.getRouteId(),cseID})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case AHSelItemAvailabilityHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    dataModel.clear();
                    tvNodata.setVisibility(View.VISIBLE);
                    item_Adapter.notifyDataSetChanged();


                } else {
                    try {
                        tvNodata.setVisibility(View.GONE);
                        dataModel.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.AHSelItemAvailabilityHeaderJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            ItemAvailabilityDataModel model = new ItemAvailabilityDataModel();
                            model.setTransaction_id(res[i][0]);
                            model.setTransaction_no(res[i][1]);
                            model.setCusCode(res[i][2]);
                            model.setCusName(res[i][3]);
                            model.setTime(res[i][4]);

                            dataModel.add(model);
                        }
                        item_Adapter.notifyDataSetChanged();
                        tvCount.setText(String.valueOf(dataModel.size()));
                        if (progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.AHSelIssuedCouponHeader);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;

        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == AHSelItemAvailabilityHeaderTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.AHSelItemAvailabilityHeaderPhp);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), AHSelItemAvailabilityHeaderTag);
        }

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

}