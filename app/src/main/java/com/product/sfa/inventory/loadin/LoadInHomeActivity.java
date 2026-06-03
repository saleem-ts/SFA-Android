package com.product.sfa.inventory.loadin;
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
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import org.checkerframework.checker.nullness.qual.NonNull;
import java.util.ArrayList;
import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.LoadInListPHP;
public class LoadInHomeActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {
    private ArrayList<LoadInHomeArrayList> customer_list = new ArrayList<>();
    private LoadInHomeAdapter loadInAdapter;
    private RecyclerView rvCustomer;
    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle,tvNoData;
    EditText etSearch;
    public ProgressBar progressBar;
    private String empID, intentFlag;
    RelativeLayout rl_title,rlBack;
    View albView;
    SwipeRefreshLayout loadInSwipeRefresh;
    private LogFile logFile;
    LanguageManager languageManager;
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        intentFlag = savedInstanceState.getString("intentFlag");
        empID = savedInstanceState.getString("empID");
    }
    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("intentFlag", intentFlag);
        outState.putString("empID", empID);
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("intentFlag")) {
            intentFlag = getIntent().getStringExtra("intentFlag");
            empID = getIntent().getStringExtra("empID");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            LoadHeaderTableAdapter.init(this);
            TempSerialAdjustTableAdapter.init(this);
            setContentView(R.layout.activity_load_in_home);
            TempSerialAdjustTableAdapter.deleteDetail();
            cast();
            listeners();
            getIntentValues();
            initValuesToViews();
            initCustomerRecyclerView();
            //getCustomerData();
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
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
    @Override
    public void onBackPressed() {
        finish();
    }
    @Override
    protected void onResume() {
        super.onResume();
        try {
            callLoadInDataPhp();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void callLoadInDataPhp() {
        try {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                callForLoadInCustomerListPhp();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.UserListTag, null);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    //    private void getCustomerData() {
//        for (int i = 0; i < customer_name.length; i++) {
//            LoadInHomeArrayList model = new LoadInHomeArrayList();
//            model.setCustomerName(customer_name[i]);
//            model.setCustomer_phone(customer_phone[i]);
//            model.setCustomerId(customer_id[i]);
//            model.setDate(customer_date[i]);
//            customer_list.add(model);
//
//        }
//        loadOutAdapter.notifyDataSetChanged();
//
//    }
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
    private void initValuesToViews() {
        tvActivityTitle.setText(getString(R.string.load_in));
    }
    private void initCustomerRecyclerView() {
        rvCustomer = findViewById(R.id.rv_customers);
        setCustomerLayoutManager();
        loadInAdapter = new LoadInHomeAdapter(this, customer_list);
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
        rlBack.setOnClickListener(view -> {
            if(languageManager.getLang().equals("en")) {
                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_exit_loadin), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Exit", null);
            }else {
                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_exit_loadin), getResources().getString(R.string.no), getResources().getString(R.string.yes),"ExitA", null);
            }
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
    }
    public ArrayList<LoadInHomeArrayList> filter(String searchKey) {
        ArrayList<LoadInHomeArrayList> list = new ArrayList<>();
        for (int i = 0; i < customer_list.size(); i++) {
            LoadInHomeArrayList model = customer_list.get(i);
            //if (model.getDisPatchRefId().toLowerCase().contains(searchKey) || model.getOrderID().toLowerCase().contains(searchKey)) {
            if ( model.getTransactionId().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void callForLoadInCustomerListPhp() {
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.LoadInListPHP)
                .setTag(Constants.LoadInListTag)
                .setListener(this)
                .setKeys(Constants.LoadInListRequestKeys)
                .setValues(new String[]{LoginSharedPref.getRouteId(), getString(R.string.datakey)})
                .setSupplementary(null)
                .setLogfile(true)
                .start();
    }
    private void handleResponseLoadInList(String response) {
        try {
            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.LoadInListJson, Constants.JSON_ARRAY_RESULT);
            if (res.length > 0) {
                clearData();
                for (int i = 0; i < res.length; i++) {
                    LoadInHomeArrayList model = new LoadInHomeArrayList();
                    model.setTransactionId(res[i][0]);
                    model.setTime(res[i][1]);
                    model.setDate(res[i][2]);
                    if (res[i][3].equals("LD")) {
                        int flag = LoadHeaderTableAdapter.IsLoadExists((res[i][4]));
                        if (flag > 0) {
                            model.setStatus(res[i][3]);
                            model.setLoadStatusManualUpdateFlag("N");
                        } else {
                            model.setStatus("DD");
                            model.setLoadStatusManualUpdateFlag("Y");
                        }
                    } else {
                        //Modified by Hrishi on 04Feb2026
                        int flag = LoadHeaderTableAdapter.IsLoadExists((res[i][4]));
                        if (flag > 0) {
                            model.setStatus("LD");
                            model.setLoadStatusManualUpdateFlag("N");
                        }
                        else {
                            model.setStatus(res[i][3]);
                            model.setLoadStatusManualUpdateFlag("N");
                        }
//                        model.setStatus(res[i][3]);
//                        model.setLoadStatusManualUpdateFlag("N");
                    }
                    model.setLih_ID(res[i][4]);
                    model.setEmp_ID(empID);
                    customer_list.add(model);
                }
                loadInAdapter.notifyDataSetChanged();
            } else {
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.LoadInListTag);
                    logFile.generateKeyValueLog("Response", response);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            if (logFile != null) {
                logFile.generateHeadLineLog("load in php called : " + LoadInListPHP);
                logFile.generateKeyValueLog("response", response);
                logFile.generateKeyValueLog("exception", ex.toString());
            }
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case Constants.LoadInListTag:
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar != null && progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        clearData();
                        tvNoData.setVisibility(View.VISIBLE);
//                    LoadInHomeArrayList model = new LoadInHomeArrayList();
//                    model.setTransactionId("s");
//                    model.setTime("S");
//                    model.setDate("s");
//                    model.setStatus("s");
//                    model.setLih_ID("d");
//                    model.setEmp_ID(empID);
//                    customer_list.add(model);
                        loadInAdapter.notifyDataSetChanged();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.LoadInListTag);
                            logFile.generateKeyValueLog("Response", response);
                        }
                    } else {
                        tvNoData.setVisibility(View.GONE);
                        if (progressBar != null && progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        handleResponseLoadInList(response);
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
        try {
            switch (String.valueOf(tag)) {
                case Constants.LoadInListTag:
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.LoadInListTag);
                        logFile.generateKeyValueLog("Response", errorMessage);
                    }
                    showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.LoadInListTag, null);
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.setCancelable(true);
                        progressBar.dismiss();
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
        if (String.valueOf(tag).equals(Constants.LoadInListTag)) {
            callForLoadInCustomerListPhp();
        }
        if (String.valueOf(tag).equals("Exit")) {
            finish();
        }
    }
    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("ExitA")) {
            finish();
        }
    }
}