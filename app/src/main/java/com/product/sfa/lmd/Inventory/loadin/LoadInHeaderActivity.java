package com.product.sfa.lmd.Inventory.loadin;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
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
import com.product.sfa.inventory.loadin.LoadInHomeArrayList;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsArrayList;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryDetailTableAdapter;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryHeaderTableAdapter;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.ItemDataList;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.DeliverySerialTableAdapter;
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
import com.product.sfa.utils.sqlite.adapter.LoadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerSequenceTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerSequenceDataModel;
import com.product.sfa.utils.sqlite.model.DeliveryDetailsDataModel;
import com.product.sfa.utils.sqlite.model.DeliveryHeaderDataModel;
import com.product.sfa.utils.sqlite.model.LoadDetailsDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.CustomerMasterAllTag;
import static com.product.sfa.utils.volley.Constants.CustomerMasterPHP;
import static com.product.sfa.utils.volley.Constants.CustomerMasterRequestKeys;
import static com.product.sfa.utils.volley.Constants.CustomerMasterTag;
import static com.product.sfa.utils.volley.Constants.LoadInAllPreDeliveryInvoiceListPHP;
import static com.product.sfa.utils.volley.Constants.LoadInAllPreDeliveryInvoiceListTag;
import static com.product.sfa.utils.volley.Constants.LoadInPostDeliveryInvoiceListPHP;
import static com.product.sfa.utils.volley.Constants.LoadInPreDeliveryInvoiceListPHP;
import static com.product.sfa.utils.volley.Constants.LoadInPreDeliveryInvoiceListTag;
import static com.product.sfa.utils.volley.Constants.SelectRouteItemUOMAllTag;
import static com.product.sfa.utils.volley.Constants.SelectRouteItemUOMTag;

public class LoadInHeaderActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,LoadInHeaderListener, CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<LoadInHomeArrayList> customer_list = new ArrayList<>();
    private ArrayList<LoadInHomeArrayList> pre_order_list = new ArrayList<>();
    private ArrayList<LoadInHomeArrayList> pre_order_listAll = new ArrayList<>();
    private LoadInHeaderAdapter loadInAdapter;
    private PreOrderAdapter preOrderAdapter;
    private RecyclerView rvReadyToLoadin, rvPreOrders;

    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle, tvNoData;
    EditText etSearch;
    public ProgressBar progressBar;
    public ProgressBar progressBarDownload;
    private String empID, intentFlag;
    RelativeLayout rl_title, rlBack;
    View albView;
    SwipeRefreshLayout loadInSwipeRefresh;
    private LogFile logFile;
    LanguageManager languageManager;
    private ArrayList<LoadInDetailsArrayList> item_list = new ArrayList<>();
    private ArrayList<LoadInDetailsArrayList> item_listAll = new ArrayList<>();
    Button btDwnload;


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
        try{
        if (getIntent().hasExtra("intentFlag")) {
            intentFlag = getIntent().getStringExtra("intentFlag");
            empID = getIntent().getStringExtra("empID");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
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
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        LoadHeaderTableAdapter.init(this);
        LoadInBatchTableAdapter.init(this);
        DeliveryHeaderTableAdapter.init(this);
        DeliveryDetailTableAdapter.init(this);
        DeliverySerialTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        setContentView(R.layout.activity_load_in_home_header);
        cast();
        getIntentValues();
        initValuesToViews();
        initCustomerRecyclerView();
        listeners();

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
        callLoadInDataPhp();
    }

    private void callLoadInDataPhp() {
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
    }

    private void callPreDeliveryDownload() {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBarDownload.isShowing()) {
                progressBarDownload.setCancelable(false);
                progressBarDownload.setTitle(getResources().getString(R.string.Please_wait));
                progressBarDownload.setDescription(getResources().getString(R.string.downloading_pre_invoice_orders));
                progressBarDownload.show();

            }

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + LoadInAllPreDeliveryInvoiceListPHP)
                    .setTag(LoadInAllPreDeliveryInvoiceListTag)
                    .setListener(this)
                    .setKeys(Constants.LoadInAllPreDeliveryInvoiceListRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.UserListTag, null);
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
        btDwnload = findViewById(R.id.btn_download_loadin);
        progressBar = new ProgressBar(this);
        progressBarDownload = new ProgressBar(this);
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


    private void initValuesToViews() {
        tvActivityTitle.setText(getString(R.string.load_in));
    }


    private void initCustomerRecyclerView() {
        try{
        rvReadyToLoadin = findViewById(R.id.rv_customers);
        rvPreOrders = findViewById(R.id.rv_pre_orders_list_loadin);
        setCustomerLayoutManager();
        loadInAdapter = new LoadInHeaderAdapter(this, customer_list);
        rvReadyToLoadin.setAdapter(loadInAdapter);
        preOrderAdapter = new PreOrderAdapter(this, pre_order_list);
        rvPreOrders.setAdapter(preOrderAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }


    private void setCustomerLayoutManager() {
        rvReadyToLoadin.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
        rvPreOrders.setLayoutManager(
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

    private void clearPreOrderData() {
        pre_order_list.clear();
        preOrderAdapter.notifyDataSetChanged();
    }

    private void listeners() {
        try{
        rlBack.setOnClickListener(view -> {
            if (languageManager.getLang().equals("en")) {
                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_exit_loadin), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Exit", null);
            } else {
                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_exit_loadin), getResources().getString(R.string.no), getResources().getString(R.string.yes), "ExitA", null);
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
                    preOrderAdapter.updateList(filter1(editable.toString().toLowerCase()));
                } else {
                    loadInAdapter.updateList(customer_list);
                    preOrderAdapter.updateList(pre_order_list);
                    ivClear.setVisibility(View.INVISIBLE);

                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        btDwnload.setOnClickListener(view -> {
            callPreDeliveryDownload();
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

    public ArrayList<LoadInHomeArrayList> filter(String searchKey) {
        ArrayList<LoadInHomeArrayList> list = new ArrayList<>();
        for (int i = 0; i < customer_list.size(); i++) {
            LoadInHomeArrayList model = customer_list.get(i);
            if (model.getOrdId().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    public ArrayList<LoadInHomeArrayList> filter1(String searchKey) {
        ArrayList<LoadInHomeArrayList> list = new ArrayList<>();
        for (int i = 0; i < pre_order_list.size(); i++) {
            LoadInHomeArrayList model = pre_order_list.get(i);
            if (model.getOrdId().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private void callForLoadInCustomerListPhp() {
        try{
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + LoadInPostDeliveryInvoiceListPHP)
                .setTag(Constants.LoadInPostDeliveryInvoiceListTag)
                .setListener(this)
                .setKeys(Constants.LoadInPostDeliveryInvoiceListRequestKeys)
                .setValues(new String[]{LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId()})
                .setSupplementary(null)
                .setLogfile(true)
                .start();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }



    }

    private void callForPreOrderListPhp() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + LoadInPreDeliveryInvoiceListPHP)
                    .setTag(Constants.LoadInPreDeliveryInvoiceListTag)
                    .setListener(this)
                    .setKeys(Constants.LoadInPreDeliveryInvoiceListRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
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

    private void handleResponseLoadInList(String response) {
        try {
            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.LoadInPostDeliveryInvoiceListJson, Constants.JSON_ARRAY_RESULT);
            if (res.length > 0) {
                clearData();
                for (int i = 0; i < res.length; i++) {
                    LoadInHomeArrayList model = new LoadInHomeArrayList();
                    model.setOrdId(res[i][0]);
                    model.setCusId(res[i][4]);
                    model.setDate(res[i][9]);
                    model.setStatus(res[i][10]);
                    model.setLoadStatusManualUpdateFlag("N");
                    model.setDspId(res[i][7]);
                    model.setEmp_ID(empID);
                    model.setCusCode(res[i][5]);
                    model.setDispatchNo(res[i][8]);
                    if(languageManager.getLang().equals("en"))
                        model.setCusName(res[i][6]);
                    else
                        model.setCusName(res[i][12]);
                    model.setTime(res[i][13]);
                    model.setPaymentType(res[i][14]);
                    model.setDsp_ord_id(res[i][15]);
                    customer_list.add(model);
                }
                loadInAdapter.notifyDataSetChanged();
            } else {
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.LoadInPostDeliveryInvoiceListTag);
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


        callForPreOrderListPhp();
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
       try{
        switch (String.valueOf(tag)) {

            case Constants.LoadInPostDeliveryInvoiceListTag:{
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    clearData();
                    tvNoData.setVisibility(View.VISIBLE);
                    loadInAdapter.notifyDataSetChanged();

                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.LoadInPostDeliveryInvoiceListTag);
                        logFile.generateKeyValueLog("Response", response);

                    }
                    callForPreOrderListPhp();

                } else {
                    tvNoData.setVisibility(View.GONE);
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    handleResponseLoadInList(response);
                }}
                break;
            case LoadInPreDeliveryInvoiceListTag:{
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    clearPreOrderData();
                    tvNoData.setVisibility(View.VISIBLE);

                    preOrderAdapter.notifyDataSetChanged();

                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.LoadInPreDeliveryInvoiceListTag);
                        logFile.generateKeyValueLog("Response", response);

                    }

                } else {
                    tvNoData.setVisibility(View.GONE);
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.LoadInPreDeliveryInvoiceListJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            clearPreOrderData();

                            for (int i = 0; i < res.length; i++) {
                                LoadInHomeArrayList model = new LoadInHomeArrayList();
                                model.setDate(res[i][14]);
                                model.setStatus(res[i][15]);
                                model.setLoadStatusManualUpdateFlag("N");
                                model.setDspId(res[i][7]);
                                model.setEmp_ID(empID);
                                model.setCusId(res[i][4]);
                                model.setCusCode(res[i][5]);
                                model.setInvoiceId(res[i][11]);
                                model.setInvoiceNo(res[i][12]);
                                model.setOrdId(res[i][0]);
                                model.setTime(res[i][18]);
                                model.setPaymentType(res[i][19]);
                                model.setDsp_ord_id(res[i][20]);
                                model.setSal_id(res[i][9]);
                                model.setDsp_dispatchId(res[i][8]);
                                model.setDeliveryNumberLoadIn(res[i][8]);
                                model.setIndex(String.valueOf(i));
                                int flag = LoadHeaderTableAdapter.IsLoadExistsPreOrder((res[i][7]));
                                if (flag > 0) {
                                    model.setLoadStatusManualUpdateFlag("Y");
                                } else {
                                    model.setLoadStatusManualUpdateFlag("N");
                                }
                                if(languageManager.getLang().equals("en"))
                                    model.setCusName(res[i][6]);
                                else
                                    model.setCusName(res[i][17]);

                                pre_order_list.add(model);
                            }
                              preOrderAdapter.notifyDataSetChanged();
                        } else {
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.LoadInPreDeliveryInvoiceListTag);
                                logFile.generateKeyValueLog("Response", response);

                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("load in php called : " + LoadInPreDeliveryInvoiceListTag);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }}
                break;
            case LoadInAllPreDeliveryInvoiceListTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBarDownload != null && progressBarDownload.isShowing() && !isFinishing()) {
                        progressBarDownload.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.LoadInAllPreDeliveryInvoiceListTag);
                        logFile.generateKeyValueLog("Response", response);

                    }


                } else {

                   // handleResponseLoadInDetailNw(response);
                    processDispatchData(response);
                }


            }
            break;
            case Constants.LoadInPostDeliveryInvoiceDetailTag: {
                String[] sup = (String[]) supplementary;

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.LoadInPostDeliveryInvoiceDetailTag);
                        logFile.generateKeyValueLog("Response", response);

                    }

                    tvNoData.setVisibility(View.VISIBLE);
                } else {

                    tvNoData.setVisibility(View.GONE);
                    handleResponseLoadInDetail(response, sup[0]);
                }

                break;


            }
            case SelectRouteItemUOMTag: {
                String[] sup = (String[]) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(SelectRouteItemUOMTag);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    progressBar.dismiss();
                    downloadCustomer(Integer.parseInt(sup[0]));
                } else {

                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        RouteItemsSelUOMTableAdapter.insertDataFromLoadin(String.valueOf(resultArray));
                        downloadCustomer(Integer.parseInt(sup[0]));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    progressBar.dismiss();
                }
                // downloadCustomerOrderType();
            }
            break;
            case SelectRouteItemUOMAllTag: {
                String[] sup = (String[]) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(SelectRouteItemUOMAllTag);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    progressBar.dismiss();
                } else {

                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        RouteItemsSelUOMTableAdapter.insertDataFromLoadin(String.valueOf(resultArray));
                        downloadCustomerAll(Integer.parseInt(sup[0]));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    progressBar.dismiss();
                }
                // downloadCustomerOrderType();
            }
            break;
            case CustomerMasterTag: {
                String[] sup = (String[]) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {

                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CustomerTableAdapter.insertData(String.valueOf(resultArray));
//                        pre_order_list.get(Integer.parseInt(sup[0])).setLoadStatusManualUpdateFlag("N");
//                        preOrderAdapter.notifyDataSetChanged();
                    } catch (JSONException e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Route customer php" + Constants.CustomerMasterPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }
                    }
                    customersequenceinsertion();
                }
                //downloadCustomerOrderType();
            }
            break;
            case CustomerMasterAllTag: {
              //  String[] sup = (String[]) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CustomerTableAdapter.insertData(String.valueOf(resultArray));
//                        pre_order_list.get(Integer.parseInt(sup[0])).setLoadStatusManualUpdateFlag("N");
//                        preOrderAdapter.notifyDataSetChanged();
                    } catch (JSONException e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Route customer php" + Constants.CustomerMasterPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }
                    }
                }
                //downloadCustomerOrderType();
            }
            break;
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
            case Constants.LoadInPostDeliveryInvoiceListTag:
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.LoadInPostDeliveryInvoiceListTag);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.LoadInListTag, null);
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.setCancelable(true);
                    progressBar.dismiss();
                }

        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try{
        if (String.valueOf(tag).equals(Constants.LoadInPostDeliveryInvoiceListTag)) {
            callForLoadInCustomerListPhp();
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
        if (String.valueOf(tag).equals("ExitA")) {
            finish();
        }
    }

    @Override
    public void downLoadOrders(String dspId, int index) {
        try{
        progressBar.setDescription(getResources().getString(R.string.downloadinggg));

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.LoadInPostDeliveryInvoiceDetailPHP)
                    .setTag(Constants.LoadInPostDeliveryInvoiceDetailTag)
                    .setKeys(Constants.LoadInPostDeliveryInvoiceDetailRequestKeys)
                    .setValues(new String[]{dspId})
                    .setListener(this)
                    .setLogfile(true)
                    .setSupplementary(new String[]{String.valueOf(index)})
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", Constants.LoadInPostDeliveryInvoiceDetailTag, null);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }



    }


    public void  processDispatchData(String response) {
        try {
            // Extract data from the response
            String invoiceData[][] = CustomVolleyRequest.returnResponse(response, Constants.LoadInAllPreDeliveryInvoiceListJson, Constants.JSON_ARRAY_RESULT);
        //    String dispatchData[][] = CustomVolleyRequest.returnResponse(response, Constants.LoadInAllPreDeliveryDispatchListJson, Constants.JSON_ARRAY_DISPATCH_DETAIL);
           // String batchData[][] = CustomVolleyRequest.returnResponse(response, Constants.LoadInAllPreDeliveryDispatchBatchListJson, Constants.JSON_ARRAY_DISPATCH_BATCH);

            for (String[] invoice : invoiceData) {
                String dispatchID = invoice[7]; // Assuming dispatchID is at index 7

                // Process only if dispatchID is not in LoadHeaderTableAdapter
                if (LoadHeaderTableAdapter.IsLoadExistsPreOrder(dispatchID)<=0) {
                    // Insert into LoadHeaderTableAdapter and DeliveryHeaderTableAdapter
                    LoadHeaderDataModel model2 = new LoadHeaderDataModel();
                    model2.setLih_TransID(invoice[0]);
                    model2.setDate(invoice[14]);
                    model2.setTime(invoice[18]);
                    model2.setStatus("LD");
                    model2.setLih_ID(invoice[7]);
                    model2.setDsp_ord_id(invoice[21]);
                    model2.setSignature(null);
                    model2.setComment("");
                    int lih_head_ID = LoadHeaderTableAdapter.IsLoadAlreadyAdded(invoice[0]);

                    DeliveryHeaderDataModel delModel = new DeliveryHeaderDataModel();
                    delModel.setDsp_dispatch_id(invoice[0]);
                    delModel.setOrder_id(invoice[8]);
                    delModel.setDate(invoice[14]);
                    delModel.setTime(invoice[18]);
                    delModel.setCus_name(invoice[6]);
                    delModel.setCus_id(invoice[4]);
                    delModel.setDsp_id(invoice[7]);
                    delModel.setPaymentType(invoice[19]);
                    delModel.setDsp_ord_id(invoice[21]);
                    delModel.setSalesId(invoice[9]);
                    delModel.setOrder_id(invoice[0]);
                    delModel.setDeliveryNumberLoadIn(invoice[11]);
                    delModel.setInvoiceId(invoice[11]);
                    delModel.setInvoiceNo(invoice[12]);
                    int pkey1 = DeliveryHeaderTableAdapter.insertAllDeliveryHeader(delModel);



//                    DeliveryHeaderTableAdapter.insert(invoice);
                    String[][] dispatchData = CustomVolleyRequest.returnResponse("{\"DispatchDetail\":" + invoice[20] + "}", Constants.LoadInAllPreDeliveryDispatchListJson,
                            Constants.JSON_ARRAY_DISPATCH_DETAIL);
                    // Insert corresponding dispatch details
                    for (String[] dispatch : dispatchData) {

                        if (lih_head_ID == 0) {
                            int pkey = LoadHeaderTableAdapter.insertAllLoadHeaderDetails(model2);
                            if (pkey > 0) {
                                //DeliveryHeaderTableAdapter.updateIsUpdateStatus(dsp_id, "Y");
                                ArrayList<LoadDetailsDataModel> Dmodel = new ArrayList<>();
                              //  for (int j = 0; j < item_listAll.size(); j++) {
                                    LoadDetailsDataModel list = new LoadDetailsDataModel();
                                    list.setLoad_header_id(String.valueOf(pkey));
                                    list.setLoad_id(dispatch[17]);
                                    list.setItem_id(dispatch[0]);

                                    list.setLoadin_hi_uom(dispatch[3]);
                                    list.setLoadin_hi_qty(dispatch[4]);
                                    list.setLoadin_lo_uom(dispatch[5]);
                                    list.setLoadin_lo_qty(dispatch[6]);

                                    list.setAdj_hi_uom(dispatch[7]);
                                    list.setAdj_hi_qty(dispatch[8]);
                                    list.setAdj_lo_uom(dispatch[9]);
                                    list.setAdj_lo_qty(dispatch[10]);

                                    list.setSys_hi_uom(dispatch[11]);
                                    list.setSys_hi_qty(dispatch[12]);
                                    list.setSys_lo_uom(dispatch[13]);
                                    list.setSys_lo_qty(dispatch[14]);

                                    list.setFresh_hi_uom(dispatch[3]);
                                    list.setFresh_lo_uom(dispatch[5]);
                                    list.setFresh_hi_qty(dispatch[4]);
                                    list.setFresh_lo_qty(dispatch[6]);
                                    list.setHigherPrice(dispatch[29]);
                                    list.setLowerPrice(dispatch[30]);
                                    list.setCatId(dispatch[20]);
                                    list.setSubCatId(dispatch[21]);
                                    list.setSpec(dispatch[19]);
                                    list.setDsdId(dispatch[16]);
                                    list.setEnableOrderHold(dispatch[22]);
                                    list.setEnableReturnHold(dispatch[23]);
                                    list.setEnableDeliveryHold(dispatch[24]);
                                    list.setPrd_Name(dispatch[2]);
                                    list.setPrd_NameArabic(dispatch[18]);
                                    list.setPrd_Code(dispatch[1]);
                                    list.setVatPercent(dispatch[25]);
                                    list.setBaseUom(dispatch[27]);
                                    list.setDiscPercent(dispatch[31]);
                                    list.setTransType(dispatch[32]);
                                    list.setWeighingItem(dispatch[33]);
                                    list.setPromoFlag(dispatch[34]);

                                int sortOrderInteger = (int) (Double.parseDouble(dispatch[25]));
                                list.setSortOrder(sortOrderInteger);
                                RouteItemsTableAdapter.insertRouteItemsFromLoad(list);
                                SelectItemUomPhpCallAll(dispatch[0], invoice[4]);
                                if (dispatch[33].equals("Y")){
                                    double Hloadinqty = Double.parseDouble(dispatch[4]);
                                    double Lloadinqty = Double.parseDouble(dispatch[6]);
                                    double HloadinqtyUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dispatch[0], dispatch[3]));
                                    double LloadinqtyUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dispatch[0], dispatch[5]));
                                    double totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
                                    list.setLoadin_total_qty(String.valueOf(totLoadinQty));}
                                else{
                                    {
                                        int Hloadinqty = Integer.parseInt(dispatch[4]);
                                        int Lloadinqty = Integer.parseInt(dispatch[6]);
                                        int HloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dispatch[0], dispatch[3]));
                                        int LloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dispatch[0], dispatch[5]));
                                        int totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
                                        list.setLoadin_total_qty(String.valueOf(totLoadinQty));}
                                }
                                Dmodel.add(list);




                                LoadDetailsTableAdapter.insertAllLoadItemDetails(Dmodel);

                            }
                        }

                        if (pkey1>0){
                            DeliveryDetailsDataModel list1 = new DeliveryDetailsDataModel();
                            ArrayList<DeliveryDetailsDataModel> Dmodel1 = new ArrayList<>();
                            if (Double.parseDouble(dispatch[12]) > 0 || Double.parseDouble(dispatch[14]) > 0) {
                                list1.setDsp_ID(invoice[7]);
                                list1.setItem_id(dispatch[0]);
                                list1.setFinal_qty(dispatch[12]);
                                list1.setFinal_qty_Piece(dispatch[14]);
                                list1.setFinalHuom(dispatch[11]);
                                list1.setFinalLuom(dispatch[13]);
                                list1.setSpec(dispatch[19]);
                                list1.setVat_percentage(dispatch[25]);
                                list1.setHigherPrice(dispatch[29]);
                                list1.setLowerPrice(dispatch[30]);
                                list1.setTrans_type(dispatch[32]);
                                list1.setDiscPercent(dispatch[31]);
                                list1.setPromoFlag(dispatch[34]);
                                Dmodel1.add(list1);
                            }
                            DeliveryDetailTableAdapter.insertAllDeliveryDetails(Dmodel1);
                        }
                        String batchData[][] = CustomVolleyRequest.returnResponse("{\"DispatchBatch\":" + dispatch[28] + "}", Constants.LoadInAllPreDeliveryDispatchBatchListJson, Constants.JSON_ARRAY_DISPATCH_BATCH);
                        ArrayList<BatchArrayList> batchArray1 = new ArrayList<>();
                        for (String[] batch : batchData) {

                                BatchArrayList model1 = new BatchArrayList();
                                // model1.setDspSerialId(resNew[j][9]);
                                model1.setDspSerialId(batch[0]);
                                model1.setDspDetailId(batch[2]);
                                model1.setItemId(dispatch[0]);
                                model1.setBatch_Code(batch[3]);
                                model1.setBatch_Date(batch[4]);
                                model1.setBatch_Uom(batch[5]);
                                model1.setSysQty(batch[6]);
                                model1.setAdjQty(batch[7]);
                                model1.setLiQty(batch[8]);
                                model1.setLih_id(dispatch[17]);
                                model1.setSpec(dispatch[19]);
                                model1.setTransType(dispatch[32]);
                                //  model1.setSpec("Y");
                                //model1.setLineNumber(re[23]);
                                batchArray1.add(model1);

                            }
                            if (dispatch[19].equals("Y") || dispatch[19].equals("S")) {
                                LoadInBatchTableAdapter.insertAllBatchData(batchArray1);
                               // DeliverySerialTableAdapter.insertAllSerialData(batchArray1);
                            }

                        }
                    String itmID1 = "";
//                try {
                    ArrayList<ItemDataList> itmmdl = new ArrayList<>();
                    ;
                    itmmdl = RouteItemsTableAdapter.getAllRouteItemsforloadinnew();
                    for (int k = 0; k < itmmdl.size(); k++) {
                        if (!itmID1.equals("")) {
                            itmID1 = itmID1 + "," + itmmdl.get(k).getPrd_ID();
                        } else {
                            itmID1 = itmmdl.get(k).getPrd_ID();
                        }
                    }
                    SelectItemUomPhpCall(itmID1,"0");
                    }

                    // Insert corresponding batch details

            }


            callLoadInDataPhp();

            System.out.println("Data processing completed successfully!");
            if (progressBarDownload != null && progressBarDownload.isShowing()) {
                progressBarDownload.dismiss();
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }






    private void handleResponseLoadInDetail(String response,String index) {
        try{
        int indexNew= Integer.parseInt(index);
//        try {
        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadInPostDeliveryInvoiceDetailJson, Constants.JSON_ARRAY_RESULT);
        if (res.length > 0) {
            clearData();
            int i = 0;
            for (String[] re : res) {
                LoadInDetailsArrayList model = new LoadInDetailsArrayList();
                model.setLid_prd_ID(re[0]);
                model.setPrd_Name(re[2]);
                model.setPrd_NameArabic(re[18]);
                model.setPrd_Code(re[1]);
                model.setFinal_H_UOM(re[11]);
                model.setFinal_H_Qty(re[12]);
                model.setFinal_L_UOM(re[13]);
                model.setFinal_L_Qty(re[14]);
                model.setAdj_H_UOM(re[7]);
                model.setAdj_L_UOM(re[9]);
                model.setLid_AdjHigherQty(re[8]);
                model.setLid_AdjLowerQty(re[10]);
                model.setLI_H_UOM(re[3]);
                model.setLI_H_Qty(re[4]);
                model.setLI_L_UOM(re[5]);
                model.setLI_L_Qty(re[6]);
                model.setCatId(re[20]);
                model.setSubCatId(re[21]);
                model.setIndex(String.valueOf(i));
                //  model.setSpec(re[28]);
                model.setSpec(re[19]);
                model.setDsdId(re[16]);
                model.setEnableOrderHold(re[22]);
                model.setEnableReturnHold(re[23]);
                model.setEnableDeliveryHold(re[24]);
                model.setVatPercent(re[25]);
                model.setBaseUom(re[27]);
                model.setHigherPrice(re[28]);
                model.setLowerPrice(re[29]);
                model.setLih_id(re[17]);
                model.setTransType(re[31]);
                model.setDiscPercent(re[32]);
                model.setWeighingItem(re[33]);
                model.setPromoFlag(re[34]);
              //  model.setStatus(status);
                i++;
                item_list.add(model);


            }

            String itmid = "";
            ArrayList<ItemDataList> itemmodel = new ArrayList<>();
            for (int j = 0; j < item_list.size(); j++) {
                ItemDataList listitem = new ItemDataList();
                listitem.setPrd_ID(item_list.get(j).getLid_prd_ID());
                listitem.setPrd_Name(item_list.get(j).getPrd_Name());
                listitem.setPrd_code(item_list.get(j).getPrd_Code());
                listitem.setPrd_Desc(item_list.get(j).getPrd_Name());
                listitem.setPrd_long_Desc(item_list.get(j).getPrd_Name());
                listitem.setPrd_cat_id(item_list.get(j).getCatId());
                listitem.setPrd_sct_id(item_list.get(j).getSubCatId());
                listitem.setEnableOrderHold(item_list.get(j).getEnableOrderHold());
                listitem.setEnableReturnHold(item_list.get(j).getEnableReturnHold());
                listitem.setEnableDeliveryHold(item_list.get(j).getEnableDeliveryHold());
                listitem.setPrdNameArabic(item_list.get(j).getPrd_NameArabic());
                listitem.setItm_DescArabic(item_list.get(j).getPrd_NameArabic());
                listitem.setHigherPrice(item_list.get(j).getHigherPrice());
                listitem.setLowerPrice(item_list.get(j).getLowerPrice());
                // listitem.setItmImage(item_list.get(j).getPrd_Image());
                listitem.setBaseUom(item_list.get(j).getBaseUom());
                int sortOrderInteger = (int) (Double.parseDouble(item_list.get(j).getVatPercent()));
                listitem.setSortOrder(sortOrderInteger);
                listitem.setVat_percentage(item_list.get(j).getVatPercent());

                if (itmid.length() > 0) {
                    itmid = itmid + "," + item_list.get(j).getLid_prd_ID();
                } else {
                    itmid = item_list.get(j).getLid_prd_ID();
                }
                itemmodel.add(listitem);

            }
            RouteItemsTableAdapter.insertAllRouteItemsFromLoadin(itemmodel);

            for (String[] re : res) {
                String batchJson = "{\"DispatchBatch\":" + re[26] + "}";
//                    if (re[28].equals("Y")) {
                ArrayList<BatchArrayList> batchArray = new ArrayList<>();
                String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.SelBatchLmdLoadinJson,
                        Constants.JSON_ARRAY_DISPATCH_BATCH);

                for (int j = 0; j < resNew.length; j++) {
                    BatchArrayList model1 = new BatchArrayList();
                    // model1.setDspSerialId(resNew[j][9]);
                    model1.setDspSerialId(resNew[j][0]);
                    model1.setDspDetailId(resNew[j][2]);
                    model1.setItemId(re[0]);
                    model1.setBatch_Code(resNew[j][3]);
                    model1.setBatch_Date(resNew[j][4]);
                    model1.setBatch_Uom(resNew[j][5]);
                    model1.setSysQty(resNew[j][6]);
                    model1.setAdjQty(resNew[j][7]);
                    model1.setLiQty(resNew[j][8]);
                    model1.setLih_id(re[17]);
                    model1.setSpec(re[19]);
                    model1.setTransType(re[31]);
                    //  model1.setSpec("Y");
                    //model1.setLineNumber(re[23]);
                    batchArray.add(model1);

                }
                if (re[19].equals("Y") || re[19].equals("S")) {
                    LoadInBatchTableAdapter.insertAllBatchData(batchArray);
                }
//                    }
            }
            String itmID1 = "";
//                try {
            ArrayList<ItemDataList> itmmdl = new ArrayList<>();
            ;
            itmmdl = RouteItemsTableAdapter.getAllRouteItemsforloadinnew();
            for (int k = 0; k < itmmdl.size(); k++) {
                if (!itmID1.equals("")) {
                    itmID1 = itmID1 + "," + itmmdl.get(k).getPrd_ID();
                } else {
                    itmID1 = itmmdl.get(k).getPrd_ID();
                }
            }
            LoadHeaderDataModel model = new LoadHeaderDataModel();
            model.setLih_TransID(pre_order_list.get(Integer.parseInt(index)).getOrdId());
            model.setDate(pre_order_list.get(Integer.parseInt(index)).getDate());
            model.setTime(pre_order_list.get(Integer.parseInt(index)).getTime());
            model.setStatus("LD");
            model.setLih_ID(pre_order_list.get(Integer.parseInt(index)).getDspId());
            model.setDsp_ord_id(pre_order_list.get(Integer.parseInt(index)).getDsp_ord_id());
                model.setSignature(null);
                model.setComment("");
            int lih_head_ID = LoadHeaderTableAdapter.IsLoadAlreadyAdded(model.getLih_ID());
            if (lih_head_ID == 0) {
                int pkey = LoadHeaderTableAdapter.insertAllLoadHeaderDetails(model);
                if (pkey > 0) {
                    //DeliveryHeaderTableAdapter.updateIsUpdateStatus(dsp_id, "Y");
                    ArrayList<LoadDetailsDataModel> Dmodel = new ArrayList<>();
                    for (int j = 0; j < item_list.size(); j++) {
                        LoadDetailsDataModel list = new LoadDetailsDataModel();
                        list.setLoad_header_id(String.valueOf(pkey));
                        list.setLoad_id(item_list.get(j).getLid_ID());
                        list.setItem_id(item_list.get(j).getLid_prd_ID());
                        list.setSys_hi_qty(item_list.get(j).getFinal_H_Qty());
                        list.setSys_lo_qty(item_list.get(j).getFinal_L_Qty());
                        list.setSys_hi_uom(item_list.get(j).getFinal_H_UOM());
                        list.setSys_lo_uom(item_list.get(j).getFinal_L_UOM());
                        list.setAdj_hi_qty(item_list.get(j).getLid_AdjHigherQty());
                        list.setAdj_lo_qty(item_list.get(j).getLid_AdjLowerQty());
                        list.setAdj_hi_uom(item_list.get(j).getAdj_H_UOM());
                        list.setAdj_lo_uom(item_list.get(j).getAdj_L_UOM());
                        list.setLoadin_hi_qty(item_list.get(j).getLI_H_Qty());
                        list.setLoadin_lo_qty(item_list.get(j).getLI_L_Qty());
                        list.setLoadin_hi_uom(item_list.get(j).getLI_H_UOM());
                        list.setLoadin_lo_uom(item_list.get(j).getLI_L_UOM());
                        if (item_list.get(j).getWeighingItem().equals("Y")){
                            double Hloadinqty = Double.parseDouble(item_list.get(j).getLI_H_Qty());
                            double Lloadinqty = Double.parseDouble(item_list.get(j).getLI_L_Qty());
                            double HloadinqtyUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(j).getLid_prd_ID(), item_list.get(j).getLI_H_UOM()));
                            double LloadinqtyUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(j).getLid_prd_ID(), item_list.get(j).getLI_L_UOM()));
                            double totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
                        list.setLoadin_total_qty(String.valueOf(totLoadinQty));}
                        else
                        {
                            int Hloadinqty = Integer.parseInt(item_list.get(j).getLI_H_Qty());
                            int Lloadinqty = Integer.parseInt(item_list.get(j).getLI_L_Qty());
                            int HloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(j).getLid_prd_ID(), item_list.get(j).getLI_H_UOM()));
                            int LloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(j).getLid_prd_ID(), item_list.get(j).getLI_L_UOM()));
                            int totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
                            list.setLoadin_total_qty(String.valueOf(totLoadinQty));}
                        list.setFresh_hi_uom(item_list.get(j).getFresh_H_UOM());
                        list.setFresh_lo_uom(item_list.get(j).getFresh_L_UOM());
                        list.setHigherPrice(item_list.get(j).getHigherPrice());
                        list.setLowerPrice(item_list.get(j).getLowerPrice());
                        list.setDiscPercent(item_list.get(j).getDiscPercent());
                        list.setTransType(item_list.get(j).getTransType());
                        list.setPromoFlag(item_list.get(j).getPromoFlag());

                        Dmodel.add(list);
                    }

                    LoadDetailsTableAdapter.insertAllLoadItemDetails(Dmodel);
                }
            }

            DeliveryHeaderDataModel delModel = new DeliveryHeaderDataModel();
            delModel.setDsp_dispatch_id(pre_order_list.get(indexNew).getOrdId());
            delModel.setOrder_id(pre_order_list.get(indexNew).getDsp_dispatchId());
            delModel.setDate(pre_order_list.get(indexNew).getDate());
            delModel.setTime(pre_order_list.get(indexNew).getTime());
            delModel.setCus_name(pre_order_list.get(indexNew).getCusName());
            delModel.setCus_id(pre_order_list.get(indexNew).getCusId());
            delModel.setDsp_id(pre_order_list.get(indexNew).getDspId());
            delModel.setPaymentType(pre_order_list.get(indexNew).getPaymentType());
            delModel.setDsp_ord_id(pre_order_list.get(indexNew).getDsp_ord_id());
            delModel.setSalesId(pre_order_list.get(indexNew).getSal_id());
            delModel.setOrder_id(pre_order_list.get(indexNew).getOrdId());
            delModel.setDeliveryNumberLoadIn(pre_order_list.get(indexNew).getInvoiceId());
            delModel.setInvoiceId(pre_order_list.get(indexNew).getInvoiceId());
            delModel.setInvoiceNo(pre_order_list.get(indexNew).getInvoiceNo());
            int pkey1 = DeliveryHeaderTableAdapter.insertAllDeliveryHeader(delModel);
            if (pkey1 > 0) {
                ArrayList<DeliveryDetailsDataModel> Dmodel = new ArrayList<>();
                for (int k = 0; k < item_list.size(); k++) {
                    DeliveryDetailsDataModel list = new DeliveryDetailsDataModel();
                    if (Double.parseDouble(item_list.get(k).getFinal_H_Qty()) > 0 || Double.parseDouble(item_list.get(k).getFinal_L_Qty())>0) {
                        list.setDsp_ID(pre_order_list.get(indexNew).getDspId());
                        list.setItem_id(item_list.get(k).getLid_prd_ID());
                        list.setFinal_qty(item_list.get(k).getFinal_H_Qty());
                        list.setFinal_qty_Piece(item_list.get(k).getFinal_L_Qty());
                        list.setFinalHuom(item_list.get(k).getFinal_H_UOM());
                        list.setFinalLuom(item_list.get(k).getFinal_L_UOM());
                        list.setSpec(item_list.get(k).getSpec());
                        list.setVat_percentage(item_list.get(k).getVatPercent());
                        list.setHigherPrice(item_list.get(k).getHigherPrice());
                        list.setLowerPrice(item_list.get(k).getLowerPrice());
                        list.setDiscPercent(item_list.get(k).getDiscPercent());
                        list.setTrans_type(item_list.get(k).getTransType());
                        list.setPromoFlag(item_list.get(k).getPromoFlag());
                        Dmodel.add(list);
                    }

                }
                DeliveryDetailTableAdapter.insertAllDeliveryDetails(Dmodel);
            }

//                } catch (Exception e){
//                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//                }
            SelectItemUomPhpCall(itmID1,String.valueOf(indexNew));
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }

        } else {

            if (logFile != null) {
                logFile.generateHeadLineLog(Constants.LoadInDetailTag);
                logFile.generateKeyValueLog("Response", response);

            }
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }

        callLoadInDataPhp();
//        }
//        catch (Exception e) {
//            e.printStackTrace();
//            if (logFile != null) {
//                logFile.generateHeadLineLog("Load in batch details php : " + Constants.LoadInPostDeliveryInvoiceDetailPHP);
//                logFile.generateKeyValueLog("response", response);
//                logFile.generateKeyValueLog("exception", e.toString());
//            }
//
//        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }
    private void SelectItemUomPhpCall(String itemID,String index) {
        try {
            progressBar.setDescription(getResources().getString(R.string.downloadinggg));
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.SelectRouteItemUOMPHP)
                        .setTag(SelectRouteItemUOMTag)
                        .setKeys(Constants.SelectRouteItemUOMRequestKeys)
                        .setValues(new String[]{itemID})
                        .setListener(this)
                        .setLogfile(true)
                        .setSupplementary(new String[]{String.valueOf(index)})
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", Constants.UserListTag, null);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }
    private void SelectItemUomPhpCallAll(String itemID,String index) {
        try {
            progressBar.setDescription(getResources().getString(R.string.downloadinggg));
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.SelectRouteItemUOMPHP)
                        .setTag(SelectRouteItemUOMAllTag)
                        .setKeys(Constants.SelectRouteItemUOMRequestKeys)
                        .setValues(new String[]{itemID})
                        .setListener(this)
                        .setLogfile(true)
                        .setSupplementary(new String[]{String.valueOf(index)})
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", Constants.UserListTag, null);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }
    public void downloadCustomer(int index) {
        try{
        if(!progressBar.isShowing()){
            progressBar.show();
        }
        progressBar.setDescription(getResources().getString(R.string.downloadinggg));
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + CustomerMasterPHP)
                .setListener(this)
                .setKeys(CustomerMasterRequestKeys)
                .setValues(new String[]{
                        createCustIDJson(pre_order_list.get(index).getCusId()),LoginSharedPref.getUsrId()
                })
                .setTag(CustomerMasterTag)
                .setExcludePrinting("rcs_Signature,rcs_IsSignatureInvoice,rcs_IsSignatureAR")
                .setLogfile(true)
                .setSupplementary(new String[]{String.valueOf(index)})
                .start();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }
    public void downloadCustomerAll(int index) {
        try{
        progressBar.setDescription(getResources().getString(R.string.downloadinggg));
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + CustomerMasterPHP)
                .setListener(this)
                .setKeys(CustomerMasterRequestKeys)
                .setValues(new String[]{
                        createCustIDJson(String.valueOf(index)),LoginSharedPref.getUsrId()
                })
                .setTag(CustomerMasterAllTag)
                .setExcludePrinting("rcs_Signature,rcs_IsSignatureInvoice,rcs_IsSignatureAR")
                .setLogfile(true)
                .setSupplementary(new String[]{String.valueOf(index)})
                .start();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }
    private String createCustIDJson(String cusid) {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();

        //for (int i = 0; i < data.size(); i++) {
        obj = new JSONObject();
        try {

            obj.put("CusID", cusid);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        jsonArray.put(obj);
        //}
        return String.valueOf(jsonArray);
    }
    public void customersequenceinsertion() {
        try{

        ArrayList<CustomerDataModel> list = CustomerTableAdapter.getAllRouteCustomersforseq();
        if (list.size() != 0) {
            ArrayList<CustomerSequenceDataModel> seqmodel = new ArrayList<>();
            int j=0;
            for (int i = 0; i < list.size(); i++) {
                CustomerSequenceDataModel model = new CustomerSequenceDataModel();
                model.setCusID(list.get(i).getCus_ID());
                if(list.get(i).getIsScheduled().equals("Y")) {
                    model.setSeqno(j + 1);
                    j=j+1;
                }
                else
                {
                    model.setSeqno(0);
                }
                seqmodel.add(model);

            }
            long k= CustomerSequenceTableAdapter.insertCustomerSequence(seqmodel);
        }
      progressBar.dismiss();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }



}