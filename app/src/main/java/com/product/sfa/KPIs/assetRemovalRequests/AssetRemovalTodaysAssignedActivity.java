package com.product.sfa.KPIs.assetRemovalRequests;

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
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLoadOutCarryForwardFragment;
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
import static com.product.sfa.utils.volley.Constants.GetAssetLoadOutDataKeys;
import static com.product.sfa.utils.volley.Constants.GetAssetLoadOutDataPHP;
import static com.product.sfa.utils.volley.Constants.GetAssetLoadOutDataTag;
import static com.product.sfa.utils.volley.Constants.GetAssetRemovalCollectedKeys;
import static com.product.sfa.utils.volley.Constants.GetAssetRemovalCollectedPHP;
import static com.product.sfa.utils.volley.Constants.GetAssetRemovalCollectedTag;
import static com.product.sfa.utils.volley.Constants.GetAssetRemovalLDDonePHP;
import static com.product.sfa.utils.volley.Constants.GetAssetRemovalLDDoneTag;
import static com.product.sfa.utils.volley.Constants.GetAssetRemovalLDPendingKeys;
import static com.product.sfa.utils.volley.Constants.GetAssetRemovalLDPendingPHP;
import static com.product.sfa.utils.volley.Constants.GetAssetRemovalNotCollectedKeys;
import static com.product.sfa.utils.volley.Constants.GetAssetRemovalNotCollectedPHP;
import static com.product.sfa.utils.volley.Constants.GetAssetRemovalNotCollectedTag;
import static com.product.sfa.utils.volley.Constants.GetAssetRemovalTodaysAssignedKeys;
import static com.product.sfa.utils.volley.Constants.GetAssetRemovalTodaysAssignedPHP;
import static com.product.sfa.utils.volley.Constants.GetAssetRemovalTodaysAssignedTag;
import static com.product.sfa.utils.volley.Constants.GetKpiItemWisePHP;
import static com.product.sfa.utils.volley.Constants.GetMnthTillDatenLastThirtyDaysHeaderTag;

public class AssetRemovalTodaysAssignedActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners, AssetLONotProcessedFragment.OnAssetLoadInActionListener, AssetLoadOutCarryForwardFragment.OnAssetLoadInActionListener {
    private ArrayList<AssetRemovalDataModel> asset_list = new ArrayList<>();
    private AssetRemovalTodaysAssignedAdapter loadoutAdapter;
    private RecyclerView rvCustomer;

    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle,tvNoData,tvassetremoval,tvcount;
    EditText etSearch;
    public ProgressBar progressBar;
    RelativeLayout rl_title,rlBack;
    View albView;
    SwipeRefreshLayout loadInSwipeRefresh;
    private LogFile logFile;
    LanguageManager languageManager;
    String page;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asset_removal_today_assigned);
        getIntenet();
        cast();
        listeners();
        initValuesToViews();
        initCustomerRecyclerView();
        getcustomerdata();
//        getAssetData();

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void getIntenet() {
        if (getIntent().hasExtra("page")) {
            page = getIntent().getStringExtra("page");

        } else {
            throw new RuntimeException("No Coupon has been send via intent");
        }

    }

    private void getcustomerdata() {
        try{
        if(page.equals("Today"))
        {
            getAssetData();
        }else if(page.equals("collected")){
            getcollected();

        }
        else if(page.equals("notcollected")){
            getNotCollected();

        }
        else if(page.equals("Ldone")){
            getLdone();
        }
        else if(page.equals("Lpending")){
            getLpending();
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
                    .setUrl(URLNEW + GetAssetRemovalTodaysAssignedPHP)
                    .setListener(this)
                    .setKeys(GetAssetRemovalTodaysAssignedKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setTag(GetAssetRemovalTodaysAssignedTag)
                    .setLogfile(true)
                    .start();

        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
        }
    }
private void getLdone() {
        clearData();

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetAssetRemovalLDDonePHP)
                    .setListener(this)
                    .setKeys(GetAssetRemovalTodaysAssignedKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setTag(GetAssetRemovalLDDoneTag)
                    .setLogfile(true)
                    .start();

        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
        }
    }
    private void getNotCollected() {
        clearData();

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetAssetRemovalNotCollectedPHP)
                    .setListener(this)
                    .setKeys(GetAssetRemovalNotCollectedKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setTag(GetAssetRemovalNotCollectedTag)
                    .setLogfile(true)
                    .start();

        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
        }
    }
    private void getcollected() {
        clearData();

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetAssetRemovalCollectedPHP)
                    .setListener(this)
                    .setKeys(GetAssetRemovalCollectedKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setTag(GetAssetRemovalCollectedTag)
                    .setLogfile(true)
                    .start();

        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
        }
    }
private void getLpending() {
        clearData();

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetAssetRemovalLDPendingPHP)
                    .setListener(this)
                    .setKeys(GetAssetRemovalLDPendingKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setTag(GetAssetRemovalTodaysAssignedTag)
                    .setLogfile(true)
                    .start();

        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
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
        tvassetremoval = findViewById(R.id.tv_assetremoval_header);
        tvcount = findViewById(R.id.tv_asset_todays_count);
        rl_title = albView.findViewById(R.id.rl_title);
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
    }


    private void initValuesToViews() {
        if(page.equals("Today")){
            tvassetremoval.setText(getResources().getString(R.string.todays_delivery_asset));
            tvActivityTitle.setText(getResources().getString(R.string.todays_delivery_asset));

        }else if(page.equals("collected")){
            tvassetremoval.setText(getResources().getString(R.string.Collected_Asset));
            tvActivityTitle.setText(getResources().getString(R.string.Collected_Asset));

        }else if(page.equals("notcollected")){
            tvassetremoval.setText(getResources().getString(R.string.Not_Collecte_Asset));
            tvActivityTitle.setText(getResources().getString(R.string.Not_Collecte_Asset));

        }else if(page.equals("Ldone")){
            tvassetremoval.setText(getResources().getString(R.string.Loadout_Done_Asset));
            tvActivityTitle.setText(getResources().getString(R.string.Loadout_Done_Asset));

        }else {
            tvassetremoval.setText(getResources().getString(R.string.Loadout_pending_Asset));
            tvActivityTitle.setText(getResources().getString(R.string.Loadout_pending_Asset));

        }
    }


    private void initCustomerRecyclerView() {
        try{
        rvCustomer = findViewById(R.id.rv_customers);
        setCustomerLayoutManager();
        loadoutAdapter = new AssetRemovalTodaysAssignedAdapter(this, asset_list,getSupportFragmentManager(),this);
        rvCustomer.setAdapter(loadoutAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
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
//            if(languageManager.getLang().equals("en")) {
//                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_exit_loadin), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Exit", null);
//            }else {
//                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_exit_loadin), getResources().getString(R.string.no), getResources().getString(R.string.yes),"ExitA", null);
//            }
            finish();

        });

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
      try{
        if (String.valueOf(tag).equals(Constants.GetAssetRemovalTodaysAssignedTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(GetAssetLoadOutDataPHP);
                    logFile.generateKeyValueLog("Response", response);
                }
                clearData();
                tvNoData.setVisibility(View.VISIBLE);
//                tvCount.setText(String.valueOf(iw_header_list.size()));
            } else {

                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetAssetRemovalTodaysAssignedJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    tvNoData.setVisibility(View.GONE);
                    clearData();
                    for (int i = 0; i < res.length; i++) {
                        AssetRemovalDataModel model = new AssetRemovalDataModel();
                            model.setAssetCode(res[i][0]);
                            if(languageManager.getLang().equals("en")){
                            model.setAssetName(res[i][1]);
                            model.setCusName(res[i][3]);
                            }else{
                                model.setAssetName(res[i][5]);
                                model.setCusName(res[i][6]);
                            }
                        model.setCusCode(res[i][2]);

                        model.setAssetSerialNo(res[i][4]);
                            asset_list.add(model);

                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvcount.setText(String.valueOf(asset_list.size()));
                    loadoutAdapter.notifyDataSetChanged();
                }else {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(GetKpiItemWisePHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                }
            }
        }
 if (String.valueOf(tag).equals(Constants.GetAssetRemovalNotCollectedTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(GetAssetLoadOutDataPHP);
                    logFile.generateKeyValueLog("Response", response);
                }
                clearData();
                tvNoData.setVisibility(View.VISIBLE);
//                tvCount.setText(String.valueOf(iw_header_list.size()));
            } else {

                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetAssetRemovalNotCollectedJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    tvNoData.setVisibility(View.GONE);
                    clearData();
                    for (int i = 0; i < res.length; i++) {
                        AssetRemovalDataModel model = new AssetRemovalDataModel();
                            model.setAssetCode(res[i][0]);

                            if(languageManager.getLang().equals("en")){
                                model.setAssetName(res[i][1]);
                                model.setCusName(res[i][3]);

                            }else{
                                model.setAssetName(res[i][5]);
                                model.setCusName(res[i][6]);
                            }
                            model.setCusCode(res[i][2]);
                            model.setAssetSerialNo(res[i][4]);
                            asset_list.add(model);

                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvcount.setText(String.valueOf(asset_list.size()));
                    loadoutAdapter.notifyDataSetChanged();
                }else {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(GetKpiItemWisePHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                }
            }
        }
if (String.valueOf(tag).equals(Constants.GetAssetRemovalCollectedTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(GetAssetLoadOutDataPHP);
                    logFile.generateKeyValueLog("Response", response);
                }
                clearData();
                tvNoData.setVisibility(View.VISIBLE);
//                tvCount.setText(String.valueOf(iw_header_list.size()));
            } else {

                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetAssetRemovalCollectedJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    tvNoData.setVisibility(View.GONE);
                    clearData();
                    for (int i = 0; i < res.length; i++) {
                        AssetRemovalDataModel model = new AssetRemovalDataModel();
                            model.setAssetCode(res[i][0]);
                            if(languageManager.getLang().equals("en")) {
                                model.setAssetName(res[i][1]);
                                model.setCusName(res[i][3]);

                            }else{
                                model.setAssetName(res[i][5]);
                                model.setCusName(res[i][6]);
                            }
                            model.setCusCode(res[i][2]);
                            model.setAssetSerialNo(res[i][4]);
                            asset_list.add(model);

                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvcount.setText(String.valueOf(asset_list.size()));
                    loadoutAdapter.notifyDataSetChanged();
                }else {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(GetKpiItemWisePHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                }
            }
        }
if (String.valueOf(tag).equals(Constants.GetAssetRemovalLDDoneTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(GetAssetLoadOutDataPHP);
                    logFile.generateKeyValueLog("Response", response);
                }
                clearData();
                tvNoData.setVisibility(View.VISIBLE);
//                tvCount.setText(String.valueOf(iw_header_list.size()));
            } else {

                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetAssetRemovalLDDoneJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    tvNoData.setVisibility(View.GONE);
                    clearData();
                    for (int i = 0; i < res.length; i++) {
                        AssetRemovalDataModel model = new AssetRemovalDataModel();
                            model.setAssetCode(res[i][0]);
                            if(languageManager.getLang().equals("en")){
                                model.setAssetName(res[i][1]);
                                model.setCusName(res[i][3]);
                            }else{
                                model.setAssetName(res[i][5]);
                                model.setCusName(res[i][6]);
                            }
                            model.setCusCode(res[i][2]);
                            model.setAssetSerialNo(res[i][4]);
                            asset_list.add(model);

                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvcount.setText(String.valueOf(asset_list.size()));
                    loadoutAdapter.notifyDataSetChanged();
                }else {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(GetKpiItemWisePHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                }
            }
        }
if (String.valueOf(tag).equals(Constants.GetAssetRemovalLDPendingTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(GetAssetLoadOutDataPHP);
                    logFile.generateKeyValueLog("Response", response);
                }
                clearData();
                tvNoData.setVisibility(View.VISIBLE);
//                tvCount.setText(String.valueOf(iw_header_list.size()));
            } else {

                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetAssetRemovalLDPendingJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    tvNoData.setVisibility(View.GONE);
                    clearData();
                    for (int i = 0; i < res.length; i++) {
                        AssetRemovalDataModel model = new AssetRemovalDataModel();
                            model.setAssetCode(res[i][0]);
                            if(languageManager.getLang().equals("en")){
                                model.setAssetName(res[i][1]);
                                model.setCusName(res[i][3]);

                            }else{
                                model.setAssetName(res[i][5]);
                                model.setCusName(res[i][6]);
                            }
                            model.setCusCode(res[i][2]);
                            model.setAssetSerialNo(res[i][4]);
                            asset_list.add(model);

                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvcount.setText(String.valueOf(asset_list.size()));
                    loadoutAdapter.notifyDataSetChanged();
                }else {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(GetKpiItemWisePHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                }
            }
        }
      } catch (Exception ex) {
          ex.printStackTrace();
          StackTraceElement element = ex.getStackTrace()[0];
          String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
          String fullMessage = String.valueOf(ex) + "\n" + location;
          showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
      }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(GetAssetLoadOutDataTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog(GetAssetLoadOutDataPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", GetAssetLoadOutDataTag, null);
        }
    }
    @Override
    public void onAssetLoadInActionCompleted() {
        getAssetData();
    }


}