package com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.outofstk.outofstockdetail.OutOfStockDetailArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockHeaderTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetOutOfStockCustomerTag;

public class MerchandisngOOSActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    private ImageView ivBack;
    private TextView tvActivityTitle, tvCount, tvNodata;
    RecyclerView rv_Inventory;
    MerchandisingOOSAdapter item_Adapter;
    private ArrayList<OutOfStockDetailArrayList> item_list = new ArrayList<>();
    String fromPage,customer_id;
    RelativeLayout rl_Back;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        OutOfStockHeaderTableAdapter.init(this);
        setContentView(R.layout.activity_merchandising_oos);
        getIntentValues();
        cast();
        initView();
        action();
        initRecyclerView();
        getItemData();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
//            fromPage = getIntent().getStringExtra("fromPage");
            customer_id = getIntent().getStringExtra("customer_id");

        } else {
            throw new RuntimeException("No intentFlag and customerID has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        fromPage = savedInstanceState.getString("fromPage");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("fromPage", fromPage);
    }
    private void action() {
        rl_Back.setOnClickListener(view -> {
            finish();
        });
    }

    private void initView() {
            tvActivityTitle.setText(getString(R.string.KPI_Out_Of_Stock));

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

    private void initRecyclerView() {
        LinearLayoutManager linearLayoutManager;
        linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,
                false);
        rv_Inventory.setLayoutManager(linearLayoutManager);
        item_Adapter = new MerchandisingOOSAdapter(MerchandisngOOSActivity.this, item_list, fromPage);
        rv_Inventory.setAdapter(item_Adapter);
    }

    private void getItemData() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetOutOfStockCustomerPHP)
                    .setTag(GetOutOfStockCustomerTag)
                    .setListener(this)
                    .setKeys(Constants.GetOutOfStockCustomerKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), StartEndDayProcessSharedPref.getUdpId(),customer_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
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
            case GetOutOfStockCustomerTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    item_list.clear();
                    tvCount.setText("0");
                    tvNodata.setVisibility(View.VISIBLE);
                    item_Adapter.notifyDataSetChanged();
                }
                else {
                    tvCount.setVisibility(View.VISIBLE);
                    tvNodata.setVisibility(View.GONE);
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetOutOfStockCustomerJson, Constants.JSON_ARRAY_RESULT);
                    item_list.clear();

                    for (int i = 0; i < res.length; i++) {
                        OutOfStockDetailArrayList model = new OutOfStockDetailArrayList();
                        model.setCusId(res[i][0]);
                        model.setCusCode(res[i][1]);
                        model.setCusName(res[i][2]);
                        model.setCse_ID(res[i][3]);
                        model.setCse_Start(res[i][4]);
                        model.setCse_End(res[i][5]);
                        item_list.add(model);
                    }

//                    ArrayList<DisputeDataModel> todayData = filterDate(tvDate.getText().toString());

//                    item_Adapter.updateList(todayData);
                    item_Adapter.notifyDataSetChanged();
                    tvCount.setText(String.valueOf(item_list.size()));

                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}