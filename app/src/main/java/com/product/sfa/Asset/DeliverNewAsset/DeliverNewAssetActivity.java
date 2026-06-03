package com.product.sfa.Asset.DeliverNewAsset;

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

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.LoadInHomeAdapter;
import com.product.sfa.inventory.loadin.LoadInHomeArrayList;
import com.product.sfa.inventory.loadtransfer.details.LoadTransferAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.AssetLoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.DocumentUploadAHTag;
import static com.product.sfa.utils.volley.Constants.GetAssetToBeDeliveredPhp;
import static com.product.sfa.utils.volley.Constants.GetAssetToBeDeliveredTag;
import static com.product.sfa.utils.volley.Constants.ServiceJobsPHP;
import static com.product.sfa.utils.volley.Constants.ServiceJobsTag;
import static com.product.sfa.utils.volley.Constants.UpdateAssetLoadInStatusPHP;
import static com.product.sfa.utils.volley.Constants.UpdateAssetLoadInStatusTag;

public class DeliverNewAssetActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners,AssetListner,DeliverNewAssetUpdateFragment.OnAssetLoadInActionListener  {

    private RecyclerView rvCustomer;
    private ArrayList<DelivernewAssetArraylist> asset_list = new ArrayList<>();
    private DeliverNewAssetAdapter assetAdapter;
    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle,tvNoData;
    EditText etSearch;
    public ProgressBar progressBar;
    private String empID, intentFlag,dispatchNo;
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
            setContentView(R.layout.activity_deliver_new_asset);
            cast();
            getIntentValues();
            initValuesToViews();
            initCustomerRecyclerView();
    //        getdeliverData();
            listeners();
            getSupportFragmentManager().setFragmentResultListener("refresh_key", this, (key, bundle) -> {
                boolean shouldRefresh = bundle.getBoolean("refresh", false);
                if (shouldRefresh) {
                    getdeliverData();
                }
            });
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


            getdeliverData();

    }
    public void getdeliverData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetAssetToBeDeliveredPhp)
                        .setKeys(Constants.GetAssetToBeDeliveredKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id,LoginSharedPref.getRotCompanyCode()})
                        .setTag(GetAssetToBeDeliveredTag)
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
         assetAdapter= new DeliverNewAssetAdapter(this,asset_list,customer_id,Trans_id,(DeliverNewAssetUpdateFragment.OnAssetLoadInActionListener) this);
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
        tvActivityTitle.setText(R.string.Deliver_asset);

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
//        loadInSwipeRefresh = findViewById(R.id.sr_refresh_layout);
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
            case GetAssetToBeDeliveredTag: {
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
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetAssetToBeDeliveredJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        asset_list.clear();
                        for (int i = 0; i < res.length; i++) {
                            DelivernewAssetArraylist model = new DelivernewAssetArraylist();
                            model.setAdh_ID(res[i][0]);
                            model.setAtm_Code(res[i][2]);
                            model.setAtm_Name(res[i][3]);
                            model.setAst_Code(res[i][5]);
                            model.setRot_Code(res[i][6]);
                            model.setCus_Code(res[i][7]);
                            model.setAdh_DispatchDate(res[i][8]);
                            model.setDsp_IsRotChanged(res[i][9]);
                            model.setAdh_DeliveryStatus(res[i][10]);
                            model.setAdh_LOStatus(res[i][11]);
                            model.setVoidStatus(res[i][12]);
                            model.setCreatedDate(res[i][14]);
                            model.setCreatedBy(res[i][13]);
                            model.setStatus(res[i][15]);
                            model.setAdh_DispatchNo(res[i][16]);
                            model.setAst_id(res[i][18]);
                            model.setAah_SerialNumber(res[i][19]);
//                            model.setAah_SerialNumber(res[i][19]);
                            if(languageManager.getLang().equals("en")) {
                                model.setAah_Name(res[i][1]);
                                model.setAst_Name(res[i][4]);
                            }
                            else {
                                model.setAah_Name(res[i][21]);
                                model.setAst_Name(res[i][20]);
                            }

                            asset_list.add(model);
                        }
                        assetAdapter.notifyDataSetChanged();
                    }

                }

            }
            break;

            case UpdateAssetLoadInStatusTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                    progressBar.dismiss();
                } else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.UpdateAssetLoadInStatusJson,
                            Constants.JSON_ARRAY_RESULT);
                    if(res.length>0) {
                        if (res[0][0].contains("1")) {
                            if (progressBar != null && progressBar.isShowing() ) {
                                progressBar.dismiss();
                            }
                            AssetLoadHeaderTableAdapter.updateNDStatusandReason(dispatchNo);
                            getdeliverData();
                        } else {
                            showAlertDialog(res[0][1], res[0][2],
                                    "OK", "", "" ,"");
                        }

                    }

                    progressBar.dismiss();

                }
            }

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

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
    public void markAsND(String adh_DispatchNo) {
        try{
            dispatchNo= adh_DispatchNo;
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + UpdateAssetLoadInStatusPHP)
                        .setKeys(Constants.UpdateAssetLoadInStatusDataKeys)
                        .setValues(new String[]{"0",LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),adh_DispatchNo,LoginSharedPref.getRotCompanyCode(),"ND"})
                        .setTag(UpdateAssetLoadInStatusTag)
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

    @Override
    public void onAssetLoadInActionCompleted() {
        getdeliverData();
    }
}