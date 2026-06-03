package com.product.sfa.lmd.Inventory.lmdloadout.badreturn.badReturnNew;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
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
import com.product.sfa.lmd.Inventory.lmdloadout.badreturn.DamageHomeAdapter;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.FullyDeliveredHomeArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class DamageHomeNewActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<FullyDeliveredHomeArrayList> customer_list = new ArrayList<>();
    private DamageHomeNewAdapter damageAdapter;
    private RecyclerView rvCustomer;

    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle,tvNoData;
    EditText etSearch;
    RelativeLayout rl_title,rlBack,rlClear;
    View albView;
    public ProgressBar progressBar;
    LanguageManager languageManager;

    private LogFile logFile;
    private String driverID, loadOutType, intentFlag;
    SwipeRefreshLayout loSwipeRefresh;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
//        try{

        super.onCreate(savedInstanceState);
        ScheduledReturnTableAdapter.init(this);
        setContentView(R.layout.activity_damage_home_bad_new);
        cast();
        getIntentValues();
        initValuesToViews();
        initCustomerRecyclerView();

        listeners();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }


    }
    public void onBackPressed() {
        finish();
    }
    @Override
    protected void onResume() {
        super.onResume();
//        try{
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            clearData();
            callForDamageCustomerListPhp();
        } else {
            showAlertDialog(getString(R.string.alert), getString(R.string.No_internet_connection),
                    getString(R.string.Try_again), getString(R.string.Discard), Constants.LoReworkListTag, null);
        }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }


    }

    //    private void getcustomerdata() {
//        for(int i=0;i< customer_name.length;i++)
//        {
//            FullyDeliveredHomeArrayList model = new FullyDeliveredHomeArrayList();
//            model.setCustomer_name(customer_name[i]);
//            model.setCustomer_phone(customer_phone[i]);
//            model.setCusShortName(customer_order_no[i]);
//            model.setCreatedDate(customer_date[i]);
//            model.setCustomer_time(customer_time[i]);
//            customer_list.add(model);
//
//        }
//        rework_adapter.notifyDataSetChanged();
//
//    }
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        intentFlag = savedInstanceState.getString("intentFlag");
        //empID = savedInstanceState.getString("empID");
        loadOutType = savedInstanceState.getString("loadOutType");
        driverID = savedInstanceState.getString("driverID");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("intentFlag", intentFlag);
        // outState.putString("empID", empID);
        outState.putString("loadOutType", loadOutType);
        outState.putString("driverID", driverID);

    }

    private void getIntentValues() {
        try{
        if (getIntent().hasExtra("intentFlag")) {
            intentFlag = getIntent().getStringExtra("intentFlag");
            //empID = getIntent().getStringExtra("empID");
            loadOutType = getIntent().getStringExtra("loadOutType");
//            if (loadOutType.equals("V")) {
//                driverID = getIntent().getStringExtra("driverID");
//            } else
                {
                driverID = "";
            }


        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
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
//        try{
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rlBack = albView.findViewById(R.id.rl_back);
        ivSearch = albView.findViewById(R.id.iv_search_damage_home);
        etSearch = findViewById(R.id.tv_search_damage_home);
        ivClear = findViewById(R.id.iv_clear_damage_home);
        rlClear = findViewById(R.id.rl_clear);
        tvNoData = findViewById(R.id.tv_nodata_damage_loadout);
        rl_title = albView.findViewById(R.id.rl_title);
        loSwipeRefresh = findViewById(R.id.sr_refresh_layout);

        progressBar = new ProgressBar(this);
        languageManager =new LanguageManager(this);
        if (logFile == null)
            logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.const_load_selection_parent));
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }


    }


    private void initValuesToViews() {
//        tvActivityTitle.setText(R.string.LObad_return2);
        tvActivityTitle.setText(R.string.lo_bad_transfer);
    }


    private void initCustomerRecyclerView() {
        try{
        rvCustomer = findViewById(R.id.rv_customers_damage_home);
        setCustomerLayoutManager();
        damageAdapter = new DamageHomeNewAdapter(this, customer_list);
        rvCustomer.setAdapter(damageAdapter);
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
        customer_list.clear();
        damageAdapter.notifyDataSetChanged();
    }

    private void listeners() {
//        try{
        rlBack.setOnClickListener(view -> {
            finish();
        });
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (etSearch.getText().length() > 0) {
                    rlClear.setVisibility(View.VISIBLE);
                } else {
                    rlClear.setVisibility(View.INVISIBLE);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {
                damageAdapter.updateList(filter(editable.toString().toLowerCase()));
                if (etSearch.getText().length() > 0) {
                    rlClear.setVisibility(View.VISIBLE);
                } else {
                    rlClear.setVisibility(View.INVISIBLE);
                }
            }

        });
            rlClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        loSwipeRefresh.setOnRefreshListener(() -> {
            callForDamageCustomerListPhp();
        });
//        }
//        catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }


    }

    private void callForDamageCustomerListPhp() {
//        try{
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(MyApplication.URLNEW + Constants.LoReworkListPHP)
                .setTag(Constants.LoReworkListTag)
                .setListener(this)
                .setKeys(Constants.LoReworkListRequestKeys)
                .setValues(new String[]{LoginSharedPref.getRouteId(),"BR"})
                .setSupplementary(null)
                .setLogfile(true)
                .start();

//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }


    }

    private void handleResponseDamageList(String response) {
        try{
        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.LoReworkListJson, Constants.JSON_ARRAY_RESULT);
        if (res.length > 0) {
            clearData();
            for (int i = 0; i < res.length; i++) {
                FullyDeliveredHomeArrayList model = new FullyDeliveredHomeArrayList();
                model.setDeliveryNumber(res[i][5]);
                String reqNum = res[i][5];
                int reqID = ScheduledReturnTableAdapter.getReturnID(reqNum);
                String reqIDString = String.valueOf(reqID);
                if (languageManager.getLang().equals("en")){
                    model.setCustomer_name(res[i][2]);
                }
                else
                {
                    model.setCustomer_name(res[i][11]);
                }
                model.setReqID(reqIDString);
                model.setCusShortName(res[i][1]);
                model.setDelId(res[i][3]);
                model.setRrh_ID(res[i][10]);
                model.setCreatedDate(res[i][0]);
                model.setCusID(res[i][8]);
                model.setLoadOutType("BR");
                model.setCustomer_time(res[i][6]);
                customer_list.add(model);
            }
            damageAdapter.notifyDataSetChanged();
        }else{
            if (logFile != null) {
                logFile.generateHeadLineLog(Constants.LoReworkListPHP);
                logFile.generateKeyValueLog("Response", response);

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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try{
        if (String.valueOf(tag).equals(Constants.LoReworkListTag)) {
            callForDamageCustomerListPhp();
        }
        if (String.valueOf(tag).equals("Exit")) {
            finish();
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
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Nodata")) {
            finish();
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

       try{ switch (String.valueOf(tag)) {
            case Constants.LoReworkListTag:
                loSwipeRefresh.setRefreshing(false);
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if(logFile != null){
                        logFile.generateHeadLineLog( Constants.LoReworkListPHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
//                    showAlertDialog("", "No transactions available",
//                            "", "Ok", "Nodata", null);
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    handleResponseDamageList(response);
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
        switch (String.valueOf(tag)) {
            case Constants.LoReworkListTag:
                loSwipeRefresh.setRefreshing(false);
                if(logFile != null){
                    logFile.generateHeadLineLog(Constants.LoReworkListPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                showAlertDialog(getString(R.string.alert), errorMessage, getString(R.string.Try_again), getString(R.string.Discard), Constants.LoReworkListTag, null);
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

    private void customToastCall(String msg, Boolean isError, int time) {
        new CustomToast.Builder()
                .with(this)
                .isError(isError)
                .setDescription(msg)
                .setGravity(Gravity.CENTER)
                .setDuration(time)
                .show();
    }


//    private void fontSizeAssign(float i) {
//        tvActivityTitle.setTextSize(i + 2);
//    }

    public ArrayList<FullyDeliveredHomeArrayList> filter(String searchKey) {
        ArrayList<FullyDeliveredHomeArrayList> list = new ArrayList<>();
        for (int i = 0; i < customer_list.size(); i++) {
            FullyDeliveredHomeArrayList model = customer_list.get(i);
            if (model.getDeliveryNumber().toLowerCase().contains(searchKey) ||model.getCustomer_name().toLowerCase().contains(searchKey)||model.getCusShortName().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
}