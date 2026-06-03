package com.product.sfa.Asset.Return;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.Asset.DeliverNewAsset.DeliverNewAssetAdapter;
import com.product.sfa.Asset.DeliverNewAsset.DelivernewAssetArraylist;
import com.product.sfa.R;
import com.product.sfa.inventory.Asset.AssetLoadInFragment;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetAssetReturnDataPhp;
import static com.product.sfa.utils.volley.Constants.GetAssetReturnDataTag;

public class AssetReturnActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners, ReturnAssetUpdateFragment.OnAssetLoadInActionListener  {

    private RecyclerView rvCustomer;
    private ArrayList<AssetReturnArrayList> asset_list = new ArrayList<>();
    private AssetReturnAdapter assetAdapter;
    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle,tvNoData;
    EditText etSearch;
    public ProgressBar progressBar;
    private String empID, intentFlag;
    RelativeLayout rl_title,rlBack;
    View albView;
    String customer_id,Trans_id;
    SwipeRefreshLayout loadInSwipeRefresh;
    private LogFile logFile;
    LanguageManager languageManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_asset_return);
            cast();
            getIntentValues();
            initValuesToViews();
            initCustomerRecyclerView();
            listeners();
            getdeliverData();

        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    private void getdeliverData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetAssetReturnDataPhp)
                        .setKeys(Constants.GetAssetReturnDataKeys)
                        .setValues(new String[]{customer_id,LoginSharedPref.getRouteId()})
                        .setTag(GetAssetReturnDataTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void initCustomerRecyclerView() {
        rvCustomer = findViewById(R.id.rv_customers);
        setCustomerLayoutManager();
        assetAdapter= new AssetReturnAdapter(this,asset_list,customer_id,Trans_id, (ReturnAssetUpdateFragment.OnAssetLoadInActionListener) this);
        rvCustomer.setAdapter(assetAdapter);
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

    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.Return_asset);

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            Trans_id = getIntent().getStringExtra("transaction_id");
        }
    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        loadInSwipeRefresh.setOnRefreshListener(() -> {
            getdeliverData();
        });
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = albView.findViewById(R.id.iv_search);
        etSearch = findViewById(R.id.tv_search);
        ivClear = findViewById(R.id.iv_clear);
        tvNoData = findViewById(R.id.tv_nodata_loadin_home);
        rl_title = albView.findViewById(R.id.rl_title);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
       loadInSwipeRefresh = findViewById(R.id.sr_refresh_layout);
        if (logFile == null)
            logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.const_customer_selection_parent));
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
            case GetAssetReturnDataTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (loadInSwipeRefresh != null && loadInSwipeRefresh.isRefreshing()) {
                        loadInSwipeRefresh.setRefreshing(false);
                    }
                    asset_list.clear();
                    assetAdapter.notifyDataSetChanged();
                    tvNoData.setVisibility(View.VISIBLE);

                }
                else {
                    tvNoData.setVisibility(View.GONE);
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (loadInSwipeRefresh != null && loadInSwipeRefresh.isRefreshing()) {
                        loadInSwipeRefresh.setRefreshing(false);
                    }
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetAssetReturnDataVanJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        asset_list.clear();
                        for (int i = 0; i < res.length; i++) {
                            AssetReturnArrayList model = new AssetReturnArrayList();

                           if(languageManager.getLang().equals("en")){
                               model.setAst_Name(res[i][5]);
                               model.setAah_Name(res[i][9]);

                           }else{
                               model.setAst_Name(res[i][20]);
                               model.setAah_Name(res[i][9]);
                           }
                            model.setArn_ast_ID(res[i][1]);
                            model.setAst_Code(res[i][2]);
                            model.setAdh_DispatchNo(res[i][7]);
                            model.setStatus(res[i][14]);
                            model.setArn_ID(res[i][0]);
                            asset_list.add(model);
                        }
                        assetAdapter.notifyDataSetChanged();
                    }
                }

            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }

        if (loadInSwipeRefresh != null && loadInSwipeRefresh.isRefreshing()) {
            loadInSwipeRefresh.setRefreshing(false);
        }

        tvNoData.setVisibility(View.VISIBLE);
    }


    @Override
    public void onAssetLoadInActionCompleted() {
        getdeliverData();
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
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .isCancelable(false)
                .show();
    }
}