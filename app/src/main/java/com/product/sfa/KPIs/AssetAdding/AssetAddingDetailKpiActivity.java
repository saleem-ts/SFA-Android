package com.product.sfa.KPIs.AssetAdding;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLONotProcessedAdapter;
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLONotProcessedFragment;
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLoadOutArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetAssetAddStatusDetailsKpiKeys;
import static com.product.sfa.utils.volley.Constants.GetAssetAddStatusDetailsKpiPHP;
import static com.product.sfa.utils.volley.Constants.GetAssetAddStatusDetailsKpiTag;
import static com.product.sfa.utils.volley.Constants.GetAssetLoadOutDataKeys;
import static com.product.sfa.utils.volley.Constants.GetAssetLoadOutDataPHP;
import static com.product.sfa.utils.volley.Constants.GetAssetLoadOutDataTag;
import static com.product.sfa.utils.volley.Constants.GetKpiItemWisePHP;
import static com.product.sfa.utils.volley.Constants.GetMnthTillDatenLastThirtyDaysHeaderTag;

public class AssetAddingDetailKpiActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {
    private ArrayList<AssetLoadOutArrayList> asset_list = new ArrayList<>();
    private AssetAddingDetailKpiAdapter loadoutAdapter;
    private RecyclerView rvCustomer;

    ImageView ivBack;
    TextView tvActivityTitle,tvNoData,tvAssetLabelCount,tvCount;
    public ProgressBar progressBar;
    RelativeLayout rl_title,rlBack;
    View albView;
    SwipeRefreshLayout loadInSwipeRefresh;
    private LogFile logFile;
    LanguageManager languageManager;
    String fromPage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpi_asset_adding_request_detail);
        cast();
        getIntentValues();
        listeners();
        initValuesToViews();
        initCustomerRecyclerView();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    private void getAssetData() {
        clearData();

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetAssetAddStatusDetailsKpiPHP)
                    .setListener(this)
                    .setKeys(GetAssetAddStatusDetailsKpiKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),fromPage})
                    .setTag(GetAssetAddStatusDetailsKpiTag)
                    .setLogfile(true)
                    .start();

        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("fromPage")) {
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }
    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);

        tvNoData = findViewById(R.id.tv_nodata_loadin_home);
        rl_title = albView.findViewById(R.id.rl_title);
        tvAssetLabelCount = findViewById(R.id.tv_asset_count_label);
        tvCount = findViewById(R.id.tv_asset_count);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        loadInSwipeRefresh = findViewById(R.id.sr_refresh_layout);

        if (logFile == null)
            logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.const_customer_selection_parent));
    }
    @Override
    public void onBackPressed() {
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
        getAssetData();
    }


    private void initValuesToViews() {
        if(fromPage.equals("TD")) {
            tvActivityTitle.setText(getResources().getString(R.string.todays_delivery));
            tvAssetLabelCount.setText(getResources().getString(R.string.todays_delivery_assets));
        }
        else if(fromPage.equals("LIP")) {
            tvActivityTitle.setText(getResources().getString(R.string.assets_li_pendind));
            tvAssetLabelCount.setText(getResources().getString(R.string.li_pending_assets));
        }
        else if(fromPage.equals("LIC")) {
            tvActivityTitle.setText(getResources().getString(R.string.assets_li_completed));
            tvAssetLabelCount.setText(getResources().getString(R.string.li_completed_assets));
        }
        else if(fromPage.equals("D")) {
            tvActivityTitle.setText(getResources().getString(R.string.assets_delivered));
            tvAssetLabelCount.setText(getResources().getString(R.string.delivered_assets));
        }
        else if(fromPage.equals("ND")) {
            tvActivityTitle.setText(getResources().getString(R.string.assets_not_delivered));
            tvAssetLabelCount.setText(getResources().getString(R.string.not_delivered_assets));
        }
        else if(fromPage.equals("NP")) {
            tvActivityTitle.setText(getResources().getString(R.string.assets_not_processed));
            tvAssetLabelCount.setText(getResources().getString(R.string.not_processed_assets));
        }
        else if(fromPage.equals("CF")) {
            tvActivityTitle.setText(getResources().getString(R.string.assets_carry_forward));
            tvAssetLabelCount.setText(getResources().getString(R.string.carry_forward_assets));
        }
        else if(fromPage.equals("LOD")) {
            tvActivityTitle.setText(getResources().getString(R.string.assets_lo_done));
            tvAssetLabelCount.setText(getResources().getString(R.string.lo_done_assets));
        }

    }


    private void initCustomerRecyclerView() {
        rvCustomer = findViewById(R.id.rv_customers);
        setCustomerLayoutManager();
        loadoutAdapter = new AssetAddingDetailKpiAdapter(this, asset_list,getSupportFragmentManager());
        rvCustomer.setAdapter(loadoutAdapter);
    }


    private void setCustomerLayoutManager() {
        rvCustomer.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );


    }

    private void clearData() {
        asset_list.clear();
        loadoutAdapter.notifyDataSetChanged();
    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {

            finish();

        });

        loadInSwipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                getAssetData();
                loadInSwipeRefresh.setRefreshing(false);
            }
        });
    }

    public ArrayList<AssetLoadOutArrayList> filter(String searchKey) {
        ArrayList<AssetLoadOutArrayList> list = new ArrayList<>();
        for (int i = 0; i < asset_list.size(); i++) {
            AssetLoadOutArrayList model = asset_list.get(i);
            if ( model.getAst_Code().toLowerCase().contains(searchKey)||model.getAst_Name().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.GetAssetAddStatusDetailsKpiTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(GetAssetAddStatusDetailsKpiPHP);
                    logFile.generateKeyValueLog("Response", response);
                }
                clearData();
                tvNoData.setVisibility(View.VISIBLE);
                tvCount.setText(String.valueOf(asset_list.size()));
            } else {

                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetAssetAddStatusDetailsKpiJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    tvNoData.setVisibility(View.GONE);
                    clearData();
                    for (int i = 0; i < res.length; i++) {
                        AssetLoadOutArrayList model = new AssetLoadOutArrayList();
                            model.setAst_Code(res[i][0]);
                            model.setAst_Name(res[i][1]);
                            model.setCus_Code(res[i][2]);
                            model.setCus_Name(res[i][3]);
                            model.setAah_SerialNumber(res[i][4]);
                            asset_list.add(model);

                    }
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvCount.setText(String.valueOf(asset_list.size()));
                    loadoutAdapter.notifyDataSetChanged();
                }else {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(GetAssetAddStatusDetailsKpiPHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                }
            }
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(GetAssetAddStatusDetailsKpiTag)) {
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog(GetAssetAddStatusDetailsKpiPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", GetAssetAddStatusDetailsKpiTag, null);
        }
    }


}