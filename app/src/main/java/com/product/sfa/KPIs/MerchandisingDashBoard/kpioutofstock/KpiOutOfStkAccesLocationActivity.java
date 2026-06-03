package com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.outofstk.outofstockdetail.OutOfStockDetailArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.InnerLocationsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockHeaderTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.InnerLocDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.OutOfStockPricingHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetOutOfStockAccessPointsTag;

public class KpiOutOfStkAccesLocationActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    private ArrayList<OutOfStockDetailArrayList> item_list = new ArrayList<>();
    private ArrayList<OutOfStockDetailArrayList> item_list_Access = new ArrayList<>();
    private ArrayList<InnerLocDataModel> inner_loc_list = new ArrayList<>();
    RecyclerView rvItems, rvItemsAccess;
    View inventView;
    RelativeLayout rl1, rlBack;
    ImageView ivBack, ivBrandImg;
    TextView tvAppBarTitle, tvBrandName, tvAccessCount, tvOtherLocation;
    String brandName, customer_id, transaction_id, brdImg, flag, accessPoint, fromPage, brdId,headerId;
    long pKey = 0;
    LanguageManager languageManager;


    String[] AccessPoint = {"P123556324", "P456725884"};
    String[] Location = {"M1235145", "S1456758866"};


    private KpiOutOfStkAccesLocationAdapter OutOfStockDetailAdapters, OutOfStockDetailAccessAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        InnerLocationsTableAdapter.init(this);
        OutOfStockHeaderTableAdapter.init(this);
        BrandTableAdapter.init(this);
        CustomerVisitStatusTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpi_out_of_stk_acces_location);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
//        InsertHeaderData();
        getItemData();
//        getItemDataAccess();
        listener();
        if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }

    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void InsertHeaderData() {
        String brandId;
        if (languageManager.getLang().equals("en")) {
            brandId = BrandTableAdapter.getBrandIDFromName(brandName);
        } else {
            brandId = BrandTableAdapter.getBrandIDFromNameArabic(brandName);
        }
//        String ucpID = CustomerVisitStatusTableAdapter.getUCPID(transactionId);
        Log.d("dcp", StartEndDayProcessSharedPref.getUdpId());
        OutOfStockPricingHeaderDataModel chmodel = new OutOfStockPricingHeaderDataModel();
        chmodel.setTransactionID(transaction_id);
        chmodel.setCusId(customer_id);
        chmodel.setUsrId(LoginSharedPref.getUsrId());
        chmodel.setBrandId(brandId);
        chmodel.setBrandName(brandName);
        chmodel.setDphId(StartEndDayProcessSharedPref.getUdpId());
//        chmodel.setUcpId(ucpID);
        chmodel.setRotId(LoginSharedPref.getRouteId());
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            chmodel.setMode(Variables.ONLINE);
        } else {
            chmodel.setMode(Variables.OFFLINE);
        }

        pKey = OutOfStockHeaderTableAdapter.insertOutOfStockHeader(chmodel);
    }

    @Override
    protected void onResume() {
        super.onResume();
        initItemsRecylerView();
        getItemData();
//        InsertHeaderData();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("brandName")) {
            brandName = getIntent().getStringExtra("brandName");
//            customer_id = getIntent().getStringExtra("customer_id");
//            transaction_id = getIntent().getStringExtra("transaction_id");
            brdImg = getIntent().getStringExtra("brdImage");
            fromPage = getIntent().getStringExtra("fromPage");
            brdId = getIntent().getStringExtra("brdId");
            headerId = getIntent().getStringExtra("headerId");
//            accessPoint = getIntent().getStringExtra("access_point");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        brandName = savedInstanceState.getString("brandName");
//        customer_id = savedInstanceState.getString("customer_id");
//        transaction_id = savedInstanceState.getString("transaction_id");
        brdImg = savedInstanceState.getString("brdImage");
        fromPage = savedInstanceState.getString("fromPage");
        brdId = savedInstanceState.getString("brdId");
        headerId = savedInstanceState.getString("headerId");
//        accessPoint = savedInstanceState.getString("access_point");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("brandName", brandName);
//        outState.putString("customer_id", customer_id);
//        outState.putString("transaction_id", transaction_id);
        outState.putString("brdImage", brdImg);
        outState.putString("fromPage", fromPage);
        outState.putString("brdId", brdId);
        outState.putString("headerId", headerId);
//        outState.putString("access_point", accessPoint);

    }

    private void cast() {
        inventView = findViewById(R.id.abl_customer_selection);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        ivBack = inventView.findViewById(R.id.iv_back);
        rlBack = inventView.findViewById(R.id.rl_back);
        tvBrandName = findViewById(R.id.tv_brand_name);
        ivBrandImg = findViewById(R.id.iv_Brand_image_out_of_stock_detail);
        tvAccessCount = findViewById(R.id.tv_access_point);
        tvOtherLocation = findViewById(R.id.tv_other_location);
        languageManager = new LanguageManager(this);
    }

    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }

    private void initValuesToViews() {
        Log.d("brand", brandName);
        tvBrandName.setText(brandName);

        if(!brdImg.equals("")) {
            Picasso.get().load(brdImg).into(ivBrandImg);
        }else {
            ivBrandImg.setImageDrawable(getResources().getDrawable(R.drawable.image,null) );

        }
//        Picasso.get().load(brdImg).into(ivBrandImg);

            tvAppBarTitle.setText(getResources().getString(R.string.KPI_Out_Of_Stock));

    }

//    private void cast() {
//
//        inventView =findViewById(R.id.abl_customer_selection);
//        rl1=inventView.findViewById(R.id.rl_title);
//        tvTitle=inventView.findViewById(R.id.tv_activity_title);
//        ivBack=inventView.findViewById(R.id.iv_back);
//    }

    private void getItemData() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetOutOfStockAccessPointsPHP)
                    .setTag(GetOutOfStockAccessPointsTag)
                    .setListener(this)
                    .setKeys(Constants.GetOutOfStockAccessPointsKeys)
                    .setValues(new String[]{headerId})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }

    private void getItemDataAccess() {

        if (languageManager.getLang().equals("en")) {
            inner_loc_list = InnerLocationsTableAdapter.getAllLocation("OL");
        } else {
            inner_loc_list = InnerLocationsTableAdapter.getAllLocationArabic("OL");
        }
        for (int i = 0; i < inner_loc_list.size(); i++) {
            OutOfStockDetailArrayList model = new OutOfStockDetailArrayList();
            model.setAccessPoint(inner_loc_list.get(i).getInlName());
            model.setCusId(customer_id);
            model.setTransactionId(transaction_id);
            model.setBrandName(brandName);
            model.setBrdImage(brdImg);
            model.setHeaderKey(String.valueOf(pKey));

            item_list_Access.add(model);
        }
        OutOfStockDetailAccessAdapter.notifyDataSetChanged();

        tvOtherLocation.setText(String.valueOf(inner_loc_list.size()));

    }

    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_items_outofstk_detail);
        rvItems.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        OutOfStockDetailAdapters = new KpiOutOfStkAccesLocationAdapter(this, item_list, fromPage, brdImg,headerId,brandName);
        rvItems.setAdapter(OutOfStockDetailAdapters);

        rvItemsAccess = findViewById(R.id.rv_items2);
        rvItemsAccess.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        OutOfStockDetailAccessAdapter = new KpiOutOfStkAccesLocationAdapter(this, item_list_Access, fromPage, brdImg,headerId,brandName);
        rvItemsAccess.setAdapter(OutOfStockDetailAccessAdapter);
    }

    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
        rvItemsAccess.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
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
            case GetOutOfStockAccessPointsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    item_list.clear();
//                    tvCount.setText("0");
//                    tvNodata.setVisibility(View.VISIBLE);
                    OutOfStockDetailAdapters.notifyDataSetChanged();
                } else {
//                    tvCount.setVisibility(View.VISIBLE);
//                    tvNodata.setVisibility(View.GONE);
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetOutOfStockAccessPointsJson, Constants.JSON_ARRAY_RESULT);
                    item_list.clear();

                    for (int i = 0; i < res.length; i++) {
                        OutOfStockDetailArrayList model = new OutOfStockDetailArrayList();
                        model.setAccessLocationId(res[i][0]);
                        model.setAccessPoint(res[i][1]);
                        item_list.add(model);
                    }

//                    ArrayList<DisputeDataModel> todayData = filterDate(tvDate.getText().toString());

//                    item_Adapter.updateList(todayData);
                    OutOfStockDetailAdapters.notifyDataSetChanged();
                    tvAccessCount.setText(String.valueOf(item_list.size()));

//                    tvCount.setText(String.valueOf(item_list.size()));

                }
            }
            break;
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case GetOutOfStockAccessPointsTag: {

                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
            }
        }
    }
}