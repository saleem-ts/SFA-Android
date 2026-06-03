package com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock.itemsbycustomer;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.outofstk.outofstockdetail.OutOfStockDetailArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchOutOfStockCusTag;

public class KPIOutOfStkItemsByCustomerActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,CustomAlertDialog.OnAlertButtonClickListeners{
    private ImageView ivBack;
    private TextView tvActivityTitle, tvCount, tvNodata;
    RecyclerView rv_Inventory;
    KPIOutOfStkItemCustomerAdapter customer_Adapter;
    private ArrayList<OutOfStockDetailArrayList> item_list = new ArrayList<>();
    String itemId, customerID,transaction_id ;
    RelativeLayout rl_Back;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_k_p_i_out_of_stk_items_by_customer);
        getIntentValues();
        cast();
        initView();
        initRecyclerView();
        listener();
        getOutOfStockCustomers();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("itemId")) {
            itemId = getIntent().getStringExtra("itemId");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        itemId = savedInstanceState.getString("itemId");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("itemId", itemId);

    }
    private void listener() {
        rl_Back.setOnClickListener(view -> {
            finish();
        });
    }
    private void cast() {
        View ablView = findViewById(R.id.abl_item_avilability_ah_header);
        ivBack = ablView.findViewById(R.id.iv_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        tvCount = findViewById(R.id.tv_item_header_count);
        rv_Inventory = findViewById(R.id.rv_item_avilability_ah_header);
        tvNodata = findViewById(R.id.tv_survey_header_nodata);
        rl_Back = ablView.findViewById(R.id.rl_back);
        languageManager = new LanguageManager(this);
    }
    private void initView() {
        tvActivityTitle.setText(getString(R.string.Out_Of_Stock_Customer));
    }
    private void initRecyclerView() {
        LinearLayoutManager linearLayoutManager;
        linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,
                false);
        rv_Inventory.setLayoutManager(linearLayoutManager);
        customer_Adapter = new KPIOutOfStkItemCustomerAdapter(KPIOutOfStkItemsByCustomerActivity.this, item_list,itemId);
        rv_Inventory.setAdapter(customer_Adapter);
    }
    private void getOutOfStockCustomers() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetKPIMerchOutOfStockCusPHP)
                    .setTag(GetKPIMerchOutOfStockCusTag)
                    .setListener(this)
                    .setKeys(Constants.GetKPIMerchOutOfStockCusKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),StartEndDayProcessSharedPref.getUdpId(),itemId})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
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
            case GetKPIMerchOutOfStockCusTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    item_list.clear();
                    tvCount.setVisibility(View.VISIBLE);
                    customer_Adapter.notifyDataSetChanged();
                } else {

                    tvCount.setVisibility(View.VISIBLE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetKPIMerchOutOfStockCusJson, Constants.JSON_ARRAY_RESULT);

                    item_list.clear();

                    for (int i = 0; i < res.length; i++) {

                        OutOfStockDetailArrayList model = new OutOfStockDetailArrayList();
                        model.setCusId(res[i][0]);
                        model.setCusCode(res[i][1]);
                        model.setCusName(res[i][2]);
                        model.setCseId(res[i][3]);
                        model.setCusStart(res[i][4]);
                        model.setCusExit(res[i][5]);
                        item_list.add(model);
                    }
                    customer_Adapter.notifyDataSetChanged();
                    tvCount.setText(String.valueOf(item_list.size()));
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case GetKPIMerchOutOfStockCusTag: {

                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
            }
        }
    }
}