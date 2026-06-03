package com.product.sfa.KPIs.ActualVisit;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

import static com.product.sfa.utils.volley.Constants.GetInvRecHeaderTag;
import static com.product.sfa.utils.volley.Constants.SelCusVisitCount;
import static com.product.sfa.utils.volley.Constants.SelCusVisitCountKeys;
import static com.product.sfa.utils.volley.Constants.SelCusVisitCountTag;
import static com.product.sfa.utils.volley.Constants.SelCusVisitDetail;
import static com.product.sfa.utils.volley.Constants.SelCusVisitDetailKeys;
import static com.product.sfa.utils.volley.Constants.SelCusVisitDetailTag;

public class ActualProductiveNonProductiveActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {
    ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
    RecyclerView rvItems;
    View inventView;
    EditText etSearch;
    RelativeLayout rlBack, rlClear;
    TextView tvAppBarTitle, tvTotalPlannedCount, tvVisitedCount, tvPendingCount, tvNoData;
    ActualProductiveNonProductiveAdapter actualProductiveNonProductiveAdapter;
    String[] CusName = {"Avion", "DivellaDivellaDivellaDivellaDivella ", "Avion", "Avion", "Avion"};
    String cusId, pageType, CusExitStatus;
    ProgressBar progressBar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CustomerTableAdapter.init(this);
        CustomerVisitStatusTableAdapter.init(this);
        setContentView(R.layout.activity_visited_detail);
        getIntentValues();
        cast();
        initValuestoviews();
        lisners();
        initItemsRecylerView();
        getcustomerdata();
        if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("cusId")) {
            cusId = getIntent().getStringExtra("cusId");
            pageType = getIntent().getStringExtra("pageType");
            CusExitStatus = getIntent().getStringExtra("CusExitStatus");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        cusId = savedInstanceState.getString("cusId");
        pageType = savedInstanceState.getString("pageType");
        CusExitStatus = savedInstanceState.getString("CusExitStatus");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("cusId", cusId);
        outState.putString("pageType", pageType);
        outState.putString("CusExitStatus", CusExitStatus);
    }

    private void getcustomerdata() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        Date currentDate = new Date();
        String formattedDate = sdf.format(currentDate);
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + SelCusVisitDetail)
                    .setTag(SelCusVisitDetailTag)
                    .setListener(this)
                    .setKeys(SelCusVisitDetailKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),cusId,formattedDate})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
//        if (pageType.equals("ActualTot")) {
//            getActualVisitCusData();
//        } else if (pageType.equals("ActualSche")) {
//            getTotalActualVisitCusScheduledData();
//        } else if (pageType.equals("ActualUnSche")) {
//            getTotalActualVisitCusUnScheduled();
//        }else if (pageType.equals("ProductiveTot")) {
//            getProductiveCusData();
//        } else if (pageType.equals("ProductiveSche")) {
//            getTotalProductiveCusDataScheduled();
//        }else if (pageType.equals("ProductiveUnSche")) {
//            getTotalProductiveCusDataUnScheduled();
//        }else if (pageType.equals("NonProductiveTot")) {
//            getNonProductiveCusData();
//        } else if (pageType.equals("NonProductiveSche")) {
//            getTotalNonProductiveCusDataScheduled();
//        }else if (pageType.equals("NonProductiveUnSche")) {
//            getTotalNonProductiveCusDataUnScheduled();
//        }
    }

    //Actual
    private void getActualVisitCusData() {
        customerVisitStatusActivityList.clear();
        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getTotalActualVisitCustomer(cusId));
        actualProductiveNonProductiveAdapter.notifyDataSetChanged();
        if (customerVisitStatusActivityList.size() > 0) {
            tvNoData.setVisibility(View.GONE);
        } else {
            tvNoData.setVisibility(View.VISIBLE);
        }
    }

    private void getTotalActualVisitCusScheduledData() {
        customerVisitStatusActivityList.clear();
        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getTotalActualVisitScheduledCustomer(cusId));
        actualProductiveNonProductiveAdapter.notifyDataSetChanged();
        if (customerVisitStatusActivityList.size() > 0) {
            tvNoData.setVisibility(View.GONE);
        } else {
            tvNoData.setVisibility(View.VISIBLE);
        }
    }

    private void getTotalActualVisitCusUnScheduled() {
        customerVisitStatusActivityList.clear();
        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getTotalActualVisitUnScheduledCustomer(cusId));
        actualProductiveNonProductiveAdapter.notifyDataSetChanged();
        if (customerVisitStatusActivityList.size() > 0) {
            tvNoData.setVisibility(View.GONE);
        } else {
            tvNoData.setVisibility(View.VISIBLE);
        }
    }

    // Productive

    private void getProductiveCusData() {
        customerVisitStatusActivityList.clear();
        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getTotalProductiveDataCustomer(cusId));
        actualProductiveNonProductiveAdapter.notifyDataSetChanged();

        if (customerVisitStatusActivityList.size() > 0) {
            tvNoData.setVisibility(View.GONE);
        } else {
            tvNoData.setVisibility(View.VISIBLE);
        }
    }

    private void getTotalProductiveCusDataScheduled() {
        customerVisitStatusActivityList.clear();
        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getTotalProductiveDataScheduledCustomer(cusId));
        actualProductiveNonProductiveAdapter.notifyDataSetChanged();
        if (customerVisitStatusActivityList.size() > 0) {
            tvNoData.setVisibility(View.GONE);
        } else {
            tvNoData.setVisibility(View.VISIBLE);
        }
    }

    private void getTotalProductiveCusDataUnScheduled() {
        customerVisitStatusActivityList.clear();
        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getTotalProductiveDataUnScheduledCustomer(cusId));
        actualProductiveNonProductiveAdapter.notifyDataSetChanged();
        if (customerVisitStatusActivityList.size() > 0) {
            tvNoData.setVisibility(View.GONE);
        } else {
            tvNoData.setVisibility(View.VISIBLE);
        }
    }

    //NonProductive

    private void getNonProductiveCusData() {
        customerVisitStatusActivityList.clear();

        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getTotalNonProductiveDataCustomer(cusId));
        actualProductiveNonProductiveAdapter.notifyDataSetChanged();

        if (customerVisitStatusActivityList.size() > 0) {
            tvNoData.setVisibility(View.GONE);
        } else {
            tvNoData.setVisibility(View.VISIBLE);
        }
    }

    private void getTotalNonProductiveCusDataScheduled() {
        customerVisitStatusActivityList.clear();
        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getTotalNonProductiveDataScheduledCustomer(cusId));
        actualProductiveNonProductiveAdapter.notifyDataSetChanged();
        if (customerVisitStatusActivityList.size() > 0) {
            tvNoData.setVisibility(View.GONE);
        } else {
            tvNoData.setVisibility(View.VISIBLE);
        }
    }

    private void getTotalNonProductiveCusDataUnScheduled() {
        customerVisitStatusActivityList.clear();
        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getTotalNonProductiveDataUnScheduledCustomer(cusId));
        actualProductiveNonProductiveAdapter.notifyDataSetChanged();
        if (customerVisitStatusActivityList.size() > 0) {
            tvNoData.setVisibility(View.GONE);
        } else {
            tvNoData.setVisibility(View.VISIBLE);
        }
    }

    private void initValuestoviews() {
        if (pageType.equals("ActualTot")) {
            tvAppBarTitle.setText(R.string.Actual_TotalVisits);
        } else if (pageType.equals("ActualSche")) {
            tvAppBarTitle.setText(R.string.Actual_PlannedVisits);
        } else if (pageType.equals("ActualUnSche")) {
            tvAppBarTitle.setText(R.string.Actual_UnPlannedVisits);
        } else if (pageType.equals("ProductiveTot")) {
            tvAppBarTitle.setText(R.string.Productive_TotalVisits);
        } else if (pageType.equals("ProductiveSche")) {
            tvAppBarTitle.setText(R.string.Productive_PlannedVisits);
        } else if (pageType.equals("ProductiveUnSche")) {
            tvAppBarTitle.setText(R.string.Productive_UnplannedVisits);
        } else if (pageType.equals("NonProductiveTot")) {
            tvAppBarTitle.setText(R.string.NonProductive_TotalVisits);
        } else if (pageType.equals("NonProductiveSche")) {
            tvAppBarTitle.setText(R.string.NonProductive_PlannedVisits);
        } else if (pageType.equals("NonProductiveUnSche")) {
            tvAppBarTitle.setText(R.string.NonProductive_UnplannedVisits);
        }else{
            tvAppBarTitle.setText(R.string.Actual_Visits);
        }
    }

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
                    actualProductiveNonProductiveAdapter.updateList(filter(editable.toString().toLowerCase()));
                } else {
                    rlClear.setVisibility(View.INVISIBLE);
                    actualProductiveNonProductiveAdapter.updateList(customerVisitStatusActivityList);


                }

            }

        });
        rlClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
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
        tvTotalPlannedCount = findViewById(R.id.tv_total_planned_count);
        tvVisitedCount = findViewById(R.id.total_planned3_count);
        tvPendingCount = findViewById(R.id.tv_total_pending);
        tvNoData = findViewById(R.id.tv_nodata);
        progressBar = new ProgressBar(this);
    }

    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_Cus_item_list);
        setCustomerLayoutManager();
        actualProductiveNonProductiveAdapter = new ActualProductiveNonProductiveAdapter(this, customerVisitStatusActivityList);
        rvItems.setAdapter(actualProductiveNonProductiveAdapter);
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
            case SelCusVisitDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    actualProductiveNonProductiveAdapter.notifyDataSetChanged();

                } else {
                    tvNoData.setVisibility(View.GONE);
                    customerVisitStatusActivityList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelCusVisitDetailJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        CustomerVisitStatusDataModel model = new CustomerVisitStatusDataModel();
                        model.setCusID(res[i][0]);
                        model.setCusCode(res[i][1]);
                        model.setCustName(res[i][2]);
                        model.setCustNameArabic(res[i][3]);
                        model.setCusStartDateTime(res[i][4]);
                        model.setCusExitDateTime(res[i][5]);
                        model.setSeqNo(res[i][6]);
                        model.setDuration(res[i][7]);
                        model.setCusExitStatus(res[i][8]);
                        model.setCseID(res[i][9]);
                        String cseid=res[i][9];
                        model.setTransactionID(CustomerVisitStatusTableAdapter.getTransId(cseid));
                        customerVisitStatusActivityList.add(model);
                    }
                    actualProductiveNonProductiveAdapter.notifyDataSetChanged();
//                    tvCount.setText(String.valueOf(customer_list.size()));
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == SelCusVisitDetailTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("", getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), SelCusVisitDetailTag);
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
