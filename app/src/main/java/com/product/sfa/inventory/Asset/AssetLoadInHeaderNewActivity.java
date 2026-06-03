package com.product.sfa.inventory.Asset;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.LoadInListPHP;
import static com.product.sfa.utils.volley.ConstantsNew.GetAssetLoadInStatusKeys;
import static com.product.sfa.utils.volley.ConstantsNew.GetAssetLoadInStatusTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetAssetLoadOutStatusTag;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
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
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

public class AssetLoadInHeaderNewActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners, AssetLoadInNewFragment.OnAssetLoadInActionListener {
    private ArrayList<AssetLoadInArrayList> customer_list = new ArrayList<>();
    private AssetLoadInHeaderNewAdapter loadInAdapter;
    private RecyclerView rvCustomer;

    ImageView ivBack, ivSearch, ivClear;
    TextView tvcompleted,tvpending,tvActivityTitle,tvNoData;
    EditText etSearch;
    public ProgressBar progressBar;
    RelativeLayout rl_title,rlBack;
    View albView;
    SwipeRefreshLayout loadInSwipeRefresh;
    private LogFile logFile;
    LanguageManager languageManager;

    String[] ItemCode = {"40047977","40047977","40047977","40047977"};
    String[] ItemName = {"Divelle Farfalle Faralle Pasta 500mg Offer Pack","Divelle Farfalle Faralle Pasta 500mg Offer Pack","Divelle Farfalle Faralle Pasta 500mg Offer Pack","Divelle Farfalle Faralle Pasta 500mg Offer Pack"};
    String[] LQty = {"A2002","A2003","A20022","A20028"};
    String[] HQty = {"Divelle Farfalle ","Faralle Pasta","500mg Offer","pack Pack"};



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asset_new_load_in_header);
        cast();
        listeners();
        initValuesToViews();
        initCustomerRecyclerView();
        getCountData();
        //getCustomerData();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void cast() {
        try{
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = albView.findViewById(R.id.iv_search);
        etSearch = findViewById(R.id.tv_search);
        ivClear = findViewById(R.id.iv_clear);
        tvNoData = findViewById(R.id.tv_nodata_loadin_home);
        rl_title = albView.findViewById(R.id.rl_title);
        tvcompleted =findViewById(R.id.tv_completed_count);
        tvpending = findViewById(R.id.tv_pending_count);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        loadInSwipeRefresh = findViewById(R.id.sr_refresh_layout);
        if (logFile == null)
            logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.const_customer_selection_parent));
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    @Override
    public void
    onBackPressed() {
        finish();
    }


    @Override
    protected void onResume() {
        super.onResume();

        getCountData();
        callLoadInDataPhp();
    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getString(R.string.Asset_LoadIn));
    }

    private void getCountData() {
//        try{

            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + ConstantsNew.GetAssetLoadInStatusPHP)
                        .setTag(GetAssetLoadInStatusTag)
                        .setListener(this)
                        .setKeys(GetAssetLoadInStatusKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId()})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.UserListTag, null);
            }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
    }

    private void initCustomerRecyclerView() {
        rvCustomer = findViewById(R.id.rv_customers);
        setCustomerLayoutManager();
        loadInAdapter = new AssetLoadInHeaderNewAdapter(this, customer_list,getSupportFragmentManager(),this);
        rvCustomer.setAdapter(loadInAdapter);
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
        customer_list.clear();
        loadInAdapter.notifyDataSetChanged();
    }

    private void listeners() {
        try{
        rlBack.setOnClickListener(view -> {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_exit_loadin), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Exit", null);

        });
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);
                    loadInAdapter.updateList(filter(editable.toString().toLowerCase()));
                } else {
                    loadInAdapter.updateList(customer_list);
                    ivClear.setVisibility(View.INVISIBLE);

                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        loadInSwipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                callLoadInDataPhp();
                loadInSwipeRefresh.setRefreshing(false);
            }
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    public ArrayList<AssetLoadInArrayList> filter(String searchKey) {
        ArrayList<AssetLoadInArrayList> list = new ArrayList<>();
        for (int i = 0; i < customer_list.size(); i++) {
            AssetLoadInArrayList model = customer_list.get(i);
            //if (model.getDisPatchRefId().toLowerCase().contains(searchKey) || model.getOrderID().toLowerCase().contains(searchKey)) {
            if ( model.getAdh_DispatchNo().toLowerCase().contains(searchKey) || model.getAst_Code().toLowerCase().contains(searchKey) || model.getAst_Name().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }


    private void callLoadInDataPhp(){
        Log.d("called","call");
//        for (int i =0; i<4;i++){
//            AssetLoadInArrayList model = new AssetLoadInArrayList();
//            model.setAst_Code(ItemCode[i]);
//            model.setAst_Name(ItemName[i]);
//            model.setCus_Code(LQty[i]);
//            model.setStatus("s");
//            model.setAah_Name(HQty[i]);
//            // model.setEmp_ID(empID);
//            customer_list.add(model);
//        }
//        loadInAdapter.notifyDataSetChanged();
        clearData();
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.AssetLoadInListPHP)
                    .setTag(Constants.AssetLoadInListTag)
                    .setListener(this)
                    .setKeys(Constants.AssetLoadInListRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), LoginSharedPref.getRotCompanyCode()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.UserListTag, null);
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Exit")) {
         finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values,
                                             Object tag, Object supplementary, String url) {

        if (Constants.AssetLoadInListTag.equals(String.valueOf(tag))) {

            try {

                if (response.contains(Constants.JSON_NO_DATA)) {

                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }

                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.LoadInDetailWebSerivceTag);
                        logFile.generateKeyValueLog("Response", response);
                    }

                    tvNoData.setVisibility(View.VISIBLE);
                    clearData();
                    loadInAdapter.notifyDataSetChanged();

                } else {

                    tvNoData.setVisibility(View.GONE);

                    clearData();
                    loadInAdapter.notifyDataSetChanged();

                    handleResponseLoadInList(response);
                }

            } catch (Exception ex) {

                ex.printStackTrace();

                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName()
                        + " (Line " + element.getLineNumber() + ")";

                String fullMessage = String.valueOf(ex) + "\n" + location;

                showAlertDialog(
                        getResources().getString(R.string.alert),
                        fullMessage,
                        getResources().getString(R.string.ok),
                        "", "", ""
                );
            }
        }
        if (GetAssetLoadInStatusTag.equals(String.valueOf(tag))) {

            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                customer_list.clear();


            } else {


                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                String res[][] = CustomVolleyRequest.returnResponse(
                        response,
                        ConstantsNew.GetAssetLoadInStatusJson,
                        Constants.JSON_ARRAY_RESULT
                );

                if (res.length > 0) {
                    for (int i = 0; i < res.length; i++) {
                        tvcompleted.setText(res[i][0]);
                        tvpending.setText(res[i][1]);
                    }
                }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }


    private void handleResponseLoadInList(String response) {
        try {
            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AssetLoadInListJson, Constants.JSON_ARRAY_RESULT);
            if (res.length > 0) {
                clearData();
                for (int i = 0; i < res.length; i++) {
                    AssetLoadInArrayList model = new AssetLoadInArrayList();
                    model.setAdh_ID(res[i][0]);
                    model.setAah_Name(res[i][1]);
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
                    model.setCreatedBy(res[i][13]);
                    model.setCreatedDate(res[i][14]);
                    model.setStatus(res[i][15]);
//                    model.setStatus("N");
                    model.setAdh_DispatchNo(res[i][16]);
                    model.setAah_SerialNumber(res[i][18]);
                   if(languageManager.getLang().equals("en"))
                    {
                        model.setAst_Name(res[i][4]);
                        model.setCus_Name(res[i][17]);
                    }else{
                       model.setAst_Name(res[i][20]);
                       model.setCus_Name(res[i][19]);
                   }

                            model.setPos(String.valueOf(i));
                    customer_list.add(model);
                }
                loadInAdapter.notifyDataSetChanged();
            } else {
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.AssetLoadInListTag);
                    logFile.generateKeyValueLog("Response", response);

                }
            }
        }catch (Exception e) {
            e.printStackTrace();
            if (logFile != null) {
                logFile.generateHeadLineLog("load in php called : " + LoadInListPHP);
                logFile.generateKeyValueLog("response", response);
                logFile.generateKeyValueLog("exception", e.toString());
            }

        }
        if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
            progressBar.dismiss();
        }
    }

    @Override
    public void onAssetLoadInActionCompleted() {
        callLoadInDataPhp();
        getCountData();
    }
}