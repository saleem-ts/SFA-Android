package com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock.itemsbycustomer;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.outofstk.OutOfStockHomeArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchOutOfStockCustomerBrdTag;

public class KpiOutOfStkBrandActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    private ArrayList<OutOfStockHomeArrayList> item_list = new ArrayList<>();
    RecyclerView rvItems;
    View inventView;
    RelativeLayout rl1,rlBack;
    ImageView ivBack;
    TextView tvAppBarTitle;
    String cseId, itemId;
    private ArrayList<BrandDataModel> brand_list = new ArrayList<>();



    private KpiOutOfStkBrandAdapter OutOfStockAdapter;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        BrandTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpi_out_of_stk_brand);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        getItemData();
        listener();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
        initItemsRecylerView();
        getItemData();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("cseId")) {
            cseId = getIntent().getStringExtra("cseId");
            itemId = getIntent().getStringExtra("itemId");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        cseId = savedInstanceState.getString("cseId");
        itemId = savedInstanceState.getString("itemId");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("cseId", cseId);
        outState.putString("itemId", itemId);

    }

    private void cast() {
        inventView = findViewById(R.id.abl_customer_selection);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        ivBack = inventView.findViewById(R.id.iv_back);
        rlBack = inventView.findViewById(R.id.rl_back);
        languageManager = new LanguageManager(this);
    }

    private void getItemData() {
         CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetKPIMerchOutOfStockCustomerBrdPHP)
                        .setTag(GetKPIMerchOutOfStockCustomerBrdTag)
                        .setListener(this)
                        .setKeys(Constants.GetKPIMerchOutOfStockCustomerBrdKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),StartEndDayProcessSharedPref.getUdpId(),cseId,itemId})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }

    }

    private void initValuesToViews() {
            tvAppBarTitle.setText(getResources().getString(R.string.KPI_Out_Of_Stock));
    }

    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_items_OutOfStk_Home);
        setCustomerLayoutManager();
        rvItems.setLayoutManager(new GridLayoutManager(this, 3));
        OutOfStockAdapter = new KpiOutOfStkBrandAdapter(this, item_list);
        rvItems.setAdapter(OutOfStockAdapter);
    }

    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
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
            case GetKPIMerchOutOfStockCustomerBrdTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    item_list.clear();
                    OutOfStockAdapter.notifyDataSetChanged();
                } else {


                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetKPIMerchOutOfStockCustomerBrdJson, Constants.JSON_ARRAY_RESULT);

                    item_list.clear();

                    for (int i = 0; i < res.length; i++) {

                        OutOfStockHomeArrayList model = new OutOfStockHomeArrayList();
                        model.setBrdId(res[i][0]);
                        model.setBrdName(res[i][1]);
                        model.setBrandImage(res[i][3]);
                        model.setHeaderId(res[i][4]);
//
                        item_list.add(model);
                    }
                    OutOfStockAdapter.notifyDataSetChanged();
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case GetKPIMerchOutOfStockCustomerBrdTag: {

                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
            }
        }
    }
}