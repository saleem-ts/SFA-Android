package com.product.sfa.lmd.Inventory.loadin.lmdHeaderNew;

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

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager2.widget.ViewPager2;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.google.android.material.tabs.TabItem;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.VanToVanTransferViewPager;
import com.product.sfa.inventory.loadin.LoadInHomeArrayList;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsArrayList;
import com.product.sfa.lmd.Inventory.loadin.LoadInHeaderAdapter;
import com.product.sfa.lmd.Inventory.loadin.LoadInHeaderListener;
import com.product.sfa.lmd.Inventory.loadin.PreOrderAdapter;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryDetailTableAdapter;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryHeaderTableAdapter;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.ItemDataList;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.DeliverySerialTableAdapter;
import com.product.sfa.lmd.kpi.Return.KPIReturnAdapter;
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

public class LoadInHeaderNewActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, LoadInHeaderListener, CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<LoadInHomeArrayList> customer_list = new ArrayList<>();
    private ArrayList<LoadInHomeArrayList> pre_order_list = new ArrayList<>();
    private ArrayList<LoadInHomeArrayList> pre_order_listAll = new ArrayList<>();
    LoadInLmdPagerAdapter pagerAdapter;
    ViewPager2 viewPager;

    ImageView ivBack, ivSearch, ivClear;
    int preInvoiceCount = 0;
    int dispatchedCount = 0;
    TextView tvActivityTitle, tvNoData;
    EditText etSearch;
    public ProgressBar progressBar;
    public ProgressBar progressBarDownload;
    private String empID, intentFlag;
    RelativeLayout rl_title, rlBack,rlClear;
    View albView;
    SwipeRefreshLayout loadInSwipeRefresh;
    private LogFile logFile;
    LanguageManager languageManager;
    private ArrayList<LoadInDetailsArrayList> item_list = new ArrayList<>();
    TabLayout tabLayout;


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
        setContentView(R.layout.activity_load_in_home_header_new);
        cast();
        getIntentValues();
        initValuesToViews();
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
        super.onBackPressed();
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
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
        rlClear = findViewById(R.id.rl_clear);
        tvNoData = findViewById(R.id.tv_nodata_loadin_home);
        rl_title = albView.findViewById(R.id.rl_title);
        progressBar = new ProgressBar(this);
        progressBarDownload = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        loadInSwipeRefresh = findViewById(R.id.sr_refresh_layout);
        if (logFile == null)
            logFile = new LogFile(this);
            tabLayout = (TabLayout) findViewById(R.id.tabLayout1);
            viewPager = (ViewPager2)findViewById(R.id.vpager);

            pagerAdapter = new LoadInLmdPagerAdapter(this,empID);
            viewPager.setAdapter(pagerAdapter);

            new TabLayoutMediator(tabLayout, viewPager,
                    (tab, position) -> {
                        if(position == 0){
                            tab.setText("Pre-Invoiced (" + preInvoiceCount + ")");
                        }
                        else{
                            tab.setText("Ready to Load In (" + dispatchedCount + ")");
                        }

                    }).attach();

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

    private void listeners() {
        try{
        rlBack.setOnClickListener(view -> {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_exit_loadin), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Exit", null);

        });
            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    if (s.length() > 0) {
                        rlClear.setVisibility(View.VISIBLE);
                    } else {
                        rlClear.setVisibility(View.GONE);
                    }

                    String query = s.toString();

                    int currentTab = viewPager.getCurrentItem();

                    Fragment fragment = getSupportFragmentManager().findFragmentByTag("f" + currentTab);

                    if (fragment instanceof PreInvoicedFragment) {
                        ((PreInvoicedFragment) fragment).filter(query);
                    }

                    if (fragment instanceof DispatchedOrderFragment) {
                        ((DispatchedOrderFragment) fragment).filter(query);
                    }
                }

                @Override
                public void afterTextChanged(Editable s) {}
            });
            rlClear.setOnClickListener(view -> {
            etSearch.setText("");
        });

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    public void updateTabCounts(int preCount, int disCount){

        if(preCount != -1)
            preInvoiceCount = preCount;

        if(disCount != -1)
            dispatchedCount = disCount;

        TabLayout.Tab tab1 = tabLayout.getTabAt(0);
        TabLayout.Tab tab2 = tabLayout.getTabAt(1);

        if(tab1 != null)
            tab1.setText("Pre-Invoiced "+" (" + preInvoiceCount + ")");

        if(tab2 != null)
            tab2.setText("Ready to Load In "+" (" + dispatchedCount + ")");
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
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try{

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
}