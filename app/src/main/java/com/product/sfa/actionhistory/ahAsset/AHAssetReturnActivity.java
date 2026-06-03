package com.product.sfa.actionhistory.ahAsset;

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

import com.product.sfa.Asset.DeliverNewAsset.DelivernewAssetArraylist;
import com.product.sfa.Asset.Return.AssetReturnArrayList;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.SelAssetReturnDataInAHTag;

public class AHAssetReturnActivity extends AppCompatActivity  implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {

    private RecyclerView rvAssetReturn;
    private ArrayList<AssetReturnArrayList> asset_list = new ArrayList<>();
    private AHAssetReturnAdapter assetAdapter;
    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle,tvNoData;
    EditText etSearch;
    public ProgressBar progressBar;
    private String empID, intentFlag;
    RelativeLayout rl_title,rlBack;
    View albView;
    String customer_id,Trans_id,fromPage;
    SwipeRefreshLayout loadInSwipeRefresh;
    private LogFile logFile;
    LanguageManager languageManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ahasset_return);
            cast();
            getIntentValues();
            initValuesToViews();
            initCustomerRecyclerView();
            getAssetReturnedData();
            listeners();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void getAssetReturnedData() {
        try{
            String cseid="",cusid="";
            if(fromPage.equals("CusOp")){
                cseid = CustomerVisitStatusTableAdapter.getSingleCseId(Trans_id);
                cusid = customer_id;
            }else
            {
                cseid="";
                cusid="";
            }
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.SelAssetReturnDataInAHPHP)
                        .setKeys(Constants.SelAssetReturnDataInAHKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode(),cusid,cseid})
                        .setTag(SelAssetReturnDataInAHTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void initCustomerRecyclerView() {
        rvAssetReturn = findViewById(R.id.rv_assetreturn);
        setCustomerLayoutManager();
        assetAdapter= new AHAssetReturnAdapter(this,asset_list,customer_id,Trans_id);
        rvAssetReturn.setAdapter(assetAdapter);
    }


    private void setCustomerLayoutManager() {
        rvAssetReturn.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.ah_returned_asset));

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("fromPage")) {
            customer_id = getIntent().getStringExtra("custID");
            Trans_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        }
    }

    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });
            loadInSwipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
                @Override
                public void onRefresh() {
                    getAssetReturnedData();
                    loadInSwipeRefresh.setRefreshing(false);
                }
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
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
            case SelAssetReturnDataInAHTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    asset_list.clear();
                    tvNoData.setVisibility(View.VISIBLE);

                }
                else {
                    tvNoData.setVisibility(View.GONE);
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.SelAssetReturnDataInAHJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        asset_list.clear();
                        for (int i = 0; i < res.length; i++) {
                            AssetReturnArrayList model = new AssetReturnArrayList();

                            model.setArn_ID(res[i][0]);
                            model.setArn_ast_ID(res[i][1]);
                            model.setAst_Code(res[i][2]);
                            model.setRot_Code(res[i][3]);
                            model.setArn_Type(res[i][5]);
                            model.setAdh_DispatchNo(res[i][6]);
                            model.setAdh_DispatchDate(res[i][7]);
                            model.setAah_Name(res[i][8]);
                            model.setAtm_Code(res[i][9]);
                            model.setAtm_Name(res[i][10]);
                            model.setArn_img(res[i][11]);
                            model.setArn_Remarks(res[i][12]);
                            model.setStatus(res[i][13]);
                            if(languageManager.getLang().equals("en"))
                            {
                                model.setAst_Name(res[i][4]);
                                model.setCus_Name(res[i][14]);

                            }else{
                                model.setAst_Name(res[i][15]);
                                model.setCus_Name(res[i][16]);
                            }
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
                .setListener(this)
                .isCancelable(true)
                .show();
    }
}