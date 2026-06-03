package com.product.sfa.lmd.Inventory.lmdloadout.notdelivered;

import static com.product.sfa.utils.MyApplication.URLNEW;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class NotDeliveredHomeNewActivity extends AppCompatActivity  implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {



    private ArrayList<NotDeliveredHomeArrayList> customer_list = new ArrayList<>();
    private NotDeliveredHomeNewAdapter not_delivered_adapter;
    private RecyclerView rvCustomer;
    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle,tvNoData;
    EditText etSearch;
    RelativeLayout rl_title,rlBack;
    View albView;
    public ProgressBar progressBar;
    private LogFile logFile;
    private String driverID, loadOutType, intentFlag,empId;
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
//        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_not_delivered_home_new);
        cast();
        getIntentValues();
        initValuesToViews();
        initCustomerRecyclerView();
        listeners();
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
            callForNotDeliveredCustomerListPhp();
        } else {
            showAlertDialog(getString(R.string.alert), getString(R.string.No_internet_connection),
                    getString(R.string.try_again), getString(R.string.Discard),"", null);
        }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
    }

    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        intentFlag = savedInstanceState.getString("intentFlag");
        //empID = savedInstanceState.getString("empID");
        loadOutType = savedInstanceState.getString("loadOutType");
        driverID = savedInstanceState.getString("driverID");
        empId = savedInstanceState.getString("empId");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("intentFlag", intentFlag);
        // outState.putString("empID", empID);
        outState.putString("loadOutType", loadOutType);
        outState.putString("driverID", driverID);
        outState.putString("empId", empId);

    }

    private void getIntentValues() {
//        try{
        if (getIntent().hasExtra("intentFlag")) {
            intentFlag = getIntent().getStringExtra("intentFlag");
            loadOutType = getIntent().getStringExtra("loadOutType");
            empId = getIntent().getStringExtra("empID");
//            if (loadOutType.equals("V")) {
//                driverID = getIntent().getStringExtra("driverID");
//            } else {
//                driverID = "";
//            }


        } else {
            throw new RuntimeException("No intentFlag has been send via intent");
        }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
    }

    private void cast() {
//        try{
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rlBack = albView.findViewById(R.id.rl_back);
        ivSearch = albView.findViewById(R.id.iv_search);
        etSearch = findViewById(R.id.tv_search_not_processed_home);
        ivClear = findViewById(R.id.iv_clear_not_processed_home);
        tvNoData = findViewById(R.id.tv_nodata_not_processed_loadout);
        rl_title = albView.findViewById(R.id.rl_title);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
//        new DismissKeyboard(this, findViewById(R.id.rl_not_delivered_home));
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
    }


    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.LOnot_delivered);
    }


    private void initCustomerRecyclerView() {
//        try{
        rvCustomer = findViewById(R.id.rv_customers_not_processed_home);
        setCustomerLayoutManager();
        not_delivered_adapter = new NotDeliveredHomeNewAdapter(this, customer_list);
        rvCustomer.setAdapter(not_delivered_adapter);
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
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
        not_delivered_adapter.notifyDataSetChanged();
    }

    private void listeners() {
//        try {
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
                        ivClear.setVisibility(View.VISIBLE);
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable editable) {
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                        not_delivered_adapter.updateList(filter(editable.toString().toLowerCase()));
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        not_delivered_adapter.updateList(customer_list);
                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
    }
//
    private void callForNotDeliveredCustomerListPhp() {
//        try{
        Log.d("RouteId", LoginSharedPref.getRouteId());
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + Constants.LoNotDeliveredListPHP)
                .setTag(Constants.LoNotDeliveredListTag)
                .setListener(this)
                .setKeys(Constants.LoNotDeliveredListRequestKeys)
                .setValues(new String[]{LoginSharedPref.getUsrId(),LoginSharedPref.getRouteId()})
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

    private void handleResponseNotDeliveredList(String response) {
//        try {
            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.LoNotDeliveredListJson, Constants.JSON_ARRAY_RESULT);
            if (res.length > 0) {
                clearData();
                for (int i = 0; i < res.length; i++) {
                    NotDeliveredHomeArrayList model = new NotDeliveredHomeArrayList();
                    model.setHeader_ID(res[i][0]);
                    model.setCreatedDate(res[i][1]);
                    model.setCusCode(res[i][2]);
                    if(languageManager.getLang().equals("en")){
                        model.setCustomer_name(res[i][3]);

                    }else {
                        model.setCustomer_name(res[i][6]);
                    }
                    model.setDsp_Id(res[i][4]);
                    model.setOrd_ID(res[i][5]);
                    model.setReadyToLoadOut(res[i][11]);
                    model.setCusID(res[i][12]);
                    model.setEmpId(empId);
                    customer_list.add(model);
                }
                not_delivered_adapter.notifyDataSetChanged();
            } else {
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.LoNotDeliveredListPHP);
                    logFile.generateKeyValueLog("Response", response);

                }
            }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
    }



    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
       try{
        switch (String.valueOf(tag)) {
            case Constants.LoNotDeliveredListTag:
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.LoNotDeliveredListPHP);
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
                    handleResponseNotDeliveredList(response);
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
            case Constants.LoNotDeliveredListTag:
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.LoNotDeliveredListPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                showAlertDialog(getString(R.string.alert), errorMessage, getString(R.string.try_again), getString(R.string.Discard), "", null);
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


    public ArrayList<NotDeliveredHomeArrayList> filter(String searchKey) {
        ArrayList<NotDeliveredHomeArrayList> list = new ArrayList<>();
        for (int i = 0; i < customer_list.size(); i++) {
            NotDeliveredHomeArrayList model = customer_list.get(i);
            if (model.getHeader_ID().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
//        try{
        if (String.valueOf(tag).equals(Constants.LoNotDeliveredListTag)) {
            callForNotDeliveredCustomerListPhp();
        }
        if (String.valueOf(tag).equals("Exit")) {
            finish();
        }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Nodata")) {
            finish();
        }
    }


}