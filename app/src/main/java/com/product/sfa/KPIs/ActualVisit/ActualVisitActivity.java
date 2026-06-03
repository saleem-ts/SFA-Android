package com.product.sfa.KPIs.ActualVisit;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;


import static com.product.sfa.utils.volley.Constants.SelCusActualVisitHeader;
import static com.product.sfa.utils.volley.Constants.SelCusActualVisitHeaderKeys;
import static com.product.sfa.utils.volley.Constants.SelCusActualVisitHeaderTag;

import static com.product.sfa.utils.volley.Constants.SelCusVisitCount;
import static com.product.sfa.utils.volley.Constants.SelCusVisitCountKeys;
import static com.product.sfa.utils.volley.Constants.SelCusVisitCountTag;
import static com.product.sfa.utils.volley.Constants.SelNonProductiveVisitHeader;
import static com.product.sfa.utils.volley.Constants.SelNonProductiveVisitHeaderKeys;
import static com.product.sfa.utils.volley.Constants.SelNonProductiveVisitHeaderTag;
import static com.product.sfa.utils.volley.Constants.SelProductiveVisitHeader;
import static com.product.sfa.utils.volley.Constants.SelProductiveVisitHeaderKeys;
import static com.product.sfa.utils.volley.Constants.SelProductiveVisitHeaderTag;


public class ActualVisitActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
    RecyclerView rvItems;
    View inventView;
    RelativeLayout rlBack, rlClear, rlTotalPanned, rlPlanned, rlUnPlanned;
    LinearLayout lltitle;
    EditText etSearch;
    TextView tvCount,tvAppBarTitle, tvTotalVisitsCount, tvPlannedCount, tvUnPlannedCount, tvTotalLabel,tvNoData;
    ActualVisitAdapter ActualAdapter;
    String[] CusName = {"Avion", "DivellaDivellaDivellaDivellaDivella ", "Avion", "Avion", "Avion"};
    String page;
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CustomerVisitStatusTableAdapter.init(this);
        InvoiceHeaderTableAdapter.init(this);
        setContentView(R.layout.activity_actual_visit);
        getIntentValues();
        cast();
        initValuestoviews();
        lisners();
        initItemsRecylerView();
        getVisitsCount();
        getcustomerdata();

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    private void getVisitsCount() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + SelCusVisitCount)
                    .setTag(SelCusVisitCountTag)
                    .setListener(this)
                    .setKeys(SelCusVisitCountKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getUsrId(),LoginSharedPref.getRouteId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("page")) {
            page = getIntent().getStringExtra("page");
        } else {
            throw new RuntimeException("No page has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        page = savedInstanceState.getString("page");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("page", page);
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void initValuestoviews() {
        if (page.equals("actual")) {
            rlPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
            rlUnPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
            rlTotalPanned.setBackground(getResources().getDrawable(R.drawable.bg_views));
//            int totalScheduledVisits = CustomerVisitStatusTableAdapter.getScheduledVisitCount();
//            int totalUnScheduledVisits = CustomerVisitStatusTableAdapter.getUnScheduledVisitCount();
//            int totalvisited = totalScheduledVisits + totalUnScheduledVisits;
//
//            tvTotalVisitsCount.setText(String.valueOf(totalvisited));
//            tvPlannedCount.setText(String.valueOf(totalScheduledVisits));
//            tvUnPlannedCount.setText(String.valueOf(totalUnScheduledVisits));
            tvAppBarTitle.setText(R.string.Actual_Visits);
            tvTotalLabel.setText(R.string.Total_Visits);
        }

        if (page.equals("productive")) {
            rlPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
            rlUnPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
            rlTotalPanned.setBackground(getResources().getDrawable(R.drawable.bg_views));
           // int scheduledProductiveVisits = InvoiceHeaderTableAdapter.getScheduledCustomerProductiveCount(LoginSharedPref.getRotProdmodes());
           // int unScheduledProductiveVisits = InvoiceHeaderTableAdapter.getUnScheduledCustomerProductiveCount(LoginSharedPref.getRotProdmodes());

//            int scheduledProductiveVisits = CustomerVisitStatusTableAdapter.getScheduledCustomerProductiveCount();
//            int unScheduledProductiveVisits = CustomerVisitStatusTableAdapter.getUnScheduledCustomerProductiveCount();
//
//            int totalProdVisit = scheduledProductiveVisits + unScheduledProductiveVisits;
//
//            tvTotalVisitsCount.setText(String.valueOf(totalProdVisit));
//            tvPlannedCount.setText(String.valueOf(scheduledProductiveVisits));
//            tvUnPlannedCount.setText(String.valueOf(unScheduledProductiveVisits));
            tvAppBarTitle.setText(R.string.Productive_Visits);
            tvTotalLabel.setText(R.string.Total_Productive);
        }
        if (page.equals("nonProductive")) {
            rlPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
            rlUnPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
            rlTotalPanned.setBackground(getResources().getDrawable(R.drawable.bg_views));
            //int scheduledNonProductiveVisits = CustomerVisitStatusTableAdapter.getNonProductiveScheduledVisitCount(LoginSharedPref.getRotProdmodes());
            //int unScheduledNonProductiveVisits = CustomerVisitStatusTableAdapter.getNonProductiveUnScheduledVisitCount(LoginSharedPref.getRotProdmodes());

//            int scheduledNonProductiveVisits = CustomerVisitStatusTableAdapter.getNonProductiveScheduledVisitCount();
//            int unScheduledNonProductiveVisits = CustomerVisitStatusTableAdapter.getNonProductiveUnScheduledVisitCount();
//
//
//            int totalNonProdVisit = scheduledNonProductiveVisits + unScheduledNonProductiveVisits;
//
//            tvTotalVisitsCount.setText(String.valueOf(totalNonProdVisit));
//            tvPlannedCount.setText(String.valueOf(scheduledNonProductiveVisits));
//            tvUnPlannedCount.setText(String.valueOf(unScheduledNonProductiveVisits));
            tvAppBarTitle.setText(R.string.Non_Productive_Visits);
            tvTotalLabel.setText(R.string.Total_Non_Productive);
        }
    }

    private void getcustomerdata() {

        if (page.equals("actual")) {
            getActualVisitdata();
        } else if (page.equals("productive")) {
            getProductiveData();
        } else if (page.equals("nonProductive")) {
            getNonProductiveData();
        }
    }


//        if (page.equals("actual")) {
//            getActualVisitdata();
//        } else if (page.equals("productive")) {
//            getProductiveData();
//        } else if (page.equals("nonProductive")) {
//            getNonProductiveData();
//        }


    private void lisners() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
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
                if (etSearch.getText().length() > 0) {
                    rlClear.setVisibility(View.VISIBLE);
                    ActualAdapter.updateList(filter(editable.toString().toLowerCase()));
                } else {
                    rlClear.setVisibility(View.INVISIBLE);
                    ActualAdapter.updateList(customerVisitStatusActivityList);


                }

            }

        });

        rlClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        rlTotalPanned.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (page.equals("actual")) {
                    rlPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                    rlUnPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                    rlTotalPanned.setBackground(getResources().getDrawable(R.drawable.bg_views));
                    ActualAdapter.updateList(checkBoxFilter("total"));
                } else if (page.equals("productive")) {
                    rlPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                    rlUnPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                    rlTotalPanned.setBackground(getResources().getDrawable(R.drawable.bg_views));
                    ActualAdapter.updateList(checkBoxFilter("total"));
                } else if (page.equals("nonProductive")) {
                    rlPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                    rlUnPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                    rlTotalPanned.setBackground(getResources().getDrawable(R.drawable.bg_views));
                    ActualAdapter.updateList(checkBoxFilter("total"));
                }
            }

        });
        rlPlanned.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (page.equals("actual")) {
                    rlPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views));
                    rlUnPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                    rlTotalPanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                    ActualAdapter.updateList(checkBoxFilter("planned"));
                } else if (page.equals("productive")) {
                    rlPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views));
                    rlUnPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                    rlTotalPanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                    ActualAdapter.updateList(checkBoxFilter("planned"));
                } else if (page.equals("nonProductive")) {
                    rlPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views));
                    rlUnPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                    rlTotalPanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                    ActualAdapter.updateList(checkBoxFilter("planned"));
                }
            }

        });
        rlUnPlanned.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (page.equals("actual")) {
                    rlPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                    rlUnPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views));
                    rlTotalPanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                    ActualAdapter.updateList(checkBoxFilter("unplanned"));
                } else if (page.equals("productive")) {
                    rlPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                    rlUnPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views));
                    rlTotalPanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                    ActualAdapter.updateList(checkBoxFilter("unplanned"));

                } else if (page.equals("nonProductive")) {
                    rlPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                    rlUnPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views));
                    rlTotalPanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                    ActualAdapter.updateList(checkBoxFilter("unplanned"));
                }
            }

        });

    }
    private ArrayList<CustomerVisitStatusDataModel> checkBoxFilter(String status) {
        ArrayList<CustomerVisitStatusDataModel> filerList = new ArrayList<>();
        for (int i = 0; i < customerVisitStatusActivityList.size(); i++) {
            if (status.equals("total")) {
                filerList.add(customerVisitStatusActivityList.get(i));
            }

            if (status.equals("planned")) {
                if (customerVisitStatusActivityList.get(i).getCusExitStatus().equals("Planned")) {
                    filerList.add(customerVisitStatusActivityList.get(i));
                }
            }
            if (status.equals("unplanned")) {
                if (customerVisitStatusActivityList.get(i).getCusExitStatus().equals("Unplanned")) {
                    filerList.add(customerVisitStatusActivityList.get(i));
                }
            }


        }
//        count.setText(String.valueOf(filerList.size()));
        return filerList;
    }

    public ArrayList<CustomerVisitStatusDataModel> filter(String searchKey) {
        ArrayList<CustomerVisitStatusDataModel> list = new ArrayList<>();
        for (int i = 0; i < customerVisitStatusActivityList.size(); i++) {
            CustomerVisitStatusDataModel model = customerVisitStatusActivityList.get(i);
            if (model.getCustName().toLowerCase().contains(searchKey) || model.getCustNameArabic().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }


    private void cast() {
        inventView = findViewById(R.id.dl_Cus_item_list_parent);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        rlBack = inventView.findViewById(R.id.rl_back);
        etSearch = findViewById(R.id.et_Cus_item_list_search);
        rlClear = findViewById(R.id.rel_clear_search_Cus_item_list);
        tvTotalVisitsCount = findViewById(R.id.tv_total_planned_count);
        tvPlannedCount = findViewById(R.id.total_planned3_count);
        tvUnPlannedCount = findViewById(R.id.tv_total_unplant_count);
        tvTotalLabel = findViewById(R.id.tv_total_planned);
        tvNoData = findViewById(R.id.tv_nodata);
        rlTotalPanned = findViewById(R.id.rl_total_planned);
        rlPlanned = findViewById(R.id.rl_planned);
        rlUnPlanned = findViewById(R.id.rl_unplanned);
        progressBar = new ProgressBar(this);
    }

    //Actual

    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
    Date currentDate = new Date();
    String formattedDate = sdf.format(currentDate);
    private void getActualVisitdata() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + SelCusActualVisitHeader)
                    .setTag(SelCusActualVisitHeaderTag)
                    .setListener(this)
                    .setKeys(SelCusActualVisitHeaderKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(),formattedDate})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
//        customerVisitStatusActivityList.clear();
//        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getTotalActualVisit());
//        ActualAdapter.notifyDataSetChanged();
//        if(customerVisitStatusActivityList.size()>0){
//            tvNoData.setVisibility(View.GONE);
//        }
//        else {
//            tvNoData.setVisibility(View.VISIBLE);
//        }
    }
    private void getTotalActualVisitScheduled() {
        customerVisitStatusActivityList.clear();
        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getTotalActualVisitScheduled());
        ActualAdapter.notifyDataSetChanged();
    }

    private void getTotalActualVisitUnScheduled() {
        customerVisitStatusActivityList.clear();
        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getTotalActualVisitUnScheduled());
        ActualAdapter.notifyDataSetChanged();
    }

    //Productive

    private void getProductiveData() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        Date currentDate = new Date();
        String formattedDate = sdf.format(currentDate);
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + SelProductiveVisitHeader)
                    .setTag(SelProductiveVisitHeaderTag)
                    .setListener(this)
                    .setKeys(SelProductiveVisitHeaderKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(),formattedDate})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
//        customerVisitStatusActivityList.clear();
//        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getTotalProductiveData(LoginSharedPref.getRotProdmodes()));
//        ActualAdapter.notifyDataSetChanged();
//
//        if(customerVisitStatusActivityList.size()>0){
//            tvNoData.setVisibility(View.GONE);
//        }
//        else {
//            tvNoData.setVisibility(View.VISIBLE);
//        }
    }

    private void getTotalProductiveDataScheduled() {
        customerVisitStatusActivityList.clear();
        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getTotalProductiveDataScheduled(LoginSharedPref.getRotProdmodes()));
        ActualAdapter.notifyDataSetChanged();
    }

    private void getTotalProductiveDataUnScheduled() {
        customerVisitStatusActivityList.clear();
        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getTotalProductiveDataUnScheduled(LoginSharedPref.getRotProdmodes()));
        ActualAdapter.notifyDataSetChanged();
    }

    //NonProductive


    private void getNonProductiveData() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        Date currentDate = new Date();
        String formattedDate = sdf.format(currentDate);
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + SelNonProductiveVisitHeader)
                    .setTag(SelNonProductiveVisitHeaderTag)
                    .setListener(this)
                    .setKeys(SelNonProductiveVisitHeaderKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(),formattedDate})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
//        customerVisitStatusActivityList.clear();
//
//        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getTotalNonProductiveData(LoginSharedPref.getRotProdmodes()));
//        ActualAdapter.notifyDataSetChanged();
//
//        if(customerVisitStatusActivityList.size()>0){
//            tvNoData.setVisibility(View.GONE);
//        }
//        else {
//            tvNoData.setVisibility(View.VISIBLE);
//        }
    }
    private void getTotalNonProductiveDataScheduled() {
        customerVisitStatusActivityList.clear();

        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getTotalNonProductiveDataScheduled(LoginSharedPref.getRotProdmodes()));
        ActualAdapter.notifyDataSetChanged();
    }

    private void getTotalNonProductiveDataUnScheduled() {
        customerVisitStatusActivityList.clear();

        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getTotalNonProductiveDataUnScheduled(LoginSharedPref.getRotProdmodes()));
        ActualAdapter.notifyDataSetChanged();
    }

    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_Cus_item_list);
        setCustomerLayoutManager();
        ActualAdapter = new ActualVisitAdapter(this, customerVisitStatusActivityList,page);
        rvItems.setAdapter(ActualAdapter);
        if(customerVisitStatusActivityList.size()>0){
            tvNoData.setVisibility(View.GONE);
        }
        else {
            tvNoData.setVisibility(View.VISIBLE);
        }
    }

    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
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
            case SelCusActualVisitHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    ActualAdapter.notifyDataSetChanged();

                } else {
                    tvNoData.setVisibility(View.GONE);
                    customerVisitStatusActivityList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelCusActualVisitHeaderJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        CustomerVisitStatusDataModel model = new CustomerVisitStatusDataModel();
                        model.setCusID(res[i][0]);
                        model.setCusCode(res[i][1]);
                        model.setCustName(res[i][2]);
                        model.setCustNameArabic(res[i][3]);
                        model.setSeqNo(res[i][4]);
                        model.setCustvisitcount(res[i][5]);
                        model.setCusExitStatus(res[i][6]);
                        customerVisitStatusActivityList.add(model);
                    }
                    ActualAdapter.notifyDataSetChanged();
//                    tvCount.setText(String.valueOf(customer_list.size()));
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            }
            break;
            case SelProductiveVisitHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    ActualAdapter.notifyDataSetChanged();

                } else {
                    tvNoData.setVisibility(View.GONE);
                    customerVisitStatusActivityList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelProductiveVisitHeaderJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        CustomerVisitStatusDataModel model = new CustomerVisitStatusDataModel();
                        model.setCusID(res[i][0]);
                        model.setCusCode(res[i][1]);
                        model.setCustName(res[i][2]);
                        model.setCustNameArabic(res[i][3]);
                        model.setSeqNo(res[i][4]);
                        model.setCustvisitcount(res[i][5]);
                        model.setCusExitStatus(res[i][6]);
                        customerVisitStatusActivityList.add(model);
                    }
                    ActualAdapter.notifyDataSetChanged();
//                    tvCount.setText(String.valueOf(customer_list.size()));
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            }
            break;
            case SelNonProductiveVisitHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    ActualAdapter.notifyDataSetChanged();

                } else {
                    tvNoData.setVisibility(View.GONE);
                    customerVisitStatusActivityList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelNonProductiveVisitHeaderJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        CustomerVisitStatusDataModel model = new CustomerVisitStatusDataModel();
                        model.setCusID(res[i][0]);
                        model.setCusCode(res[i][1]);
                        model.setCustName(res[i][2]);
                        model.setCustNameArabic(res[i][3]);
                        model.setSeqNo(res[i][4]);
                        model.setCustvisitcount(res[i][5]);
                        model.setCusExitStatus(res[i][6]);
                        customerVisitStatusActivityList.add(model);
                    }
                    ActualAdapter.notifyDataSetChanged();
//                    tvCount.setText(String.valueOf(customer_list.size()));
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            }
            break;
            case SelCusVisitCountTag: {
                if (!response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelCusVisitCountJson,
                            Constants.JSON_ARRAY_RESULT);
                    Log.d("VolleyResponse", "Response: " + response);

                    if (page.equals("actual")) {
                        tvTotalVisitsCount.setText(res[0][3]);
                        tvPlannedCount.setText(res[0][4]);
                        tvUnPlannedCount.setText(res[0][5]);
                    } else if (page.equals("productive")) {
                        tvTotalVisitsCount.setText(res[0][6]);
                        tvPlannedCount.setText(res[0][7]);
                        tvUnPlannedCount.setText(res[0][8]);

                    } else if (page.equals("nonProductive")) {
                        tvTotalVisitsCount.setText(res[0][9]);
                        tvPlannedCount.setText(res[0][10]);
                        tvUnPlannedCount.setText(res[0][11]);                    }


                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == SelCusActualVisitHeaderTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), SelCusActualVisitHeaderTag);
        }
        if (tag == SelProductiveVisitHeaderTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), SelProductiveVisitHeaderTag);
        }
        if (tag == SelNonProductiveVisitHeaderTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), SelNonProductiveVisitHeaderTag);
        }
        if (tag == SelCusVisitCountTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), SelCusVisitCountTag);
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }
}