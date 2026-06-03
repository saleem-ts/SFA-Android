package com.product.sfa.KPIs.PlannedVisits;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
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
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetInvRecHeader;
import static com.product.sfa.utils.volley.Constants.GetInvRecHeaderRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetInvRecHeaderTag;
import static com.product.sfa.utils.volley.Constants.SelCusPlannedVisitHeader;
import static com.product.sfa.utils.volley.Constants.SelCusPlannedVisitHeaderKeys;
import static com.product.sfa.utils.volley.Constants.SelCusPlannedVisitHeaderTag;
import static com.product.sfa.utils.volley.Constants.SelCusVisitCount;
import static com.product.sfa.utils.volley.Constants.SelCusVisitCountKeys;
import static com.product.sfa.utils.volley.Constants.SelCusVisitCountTag;

public class PlanningVisitActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
    RecyclerView rvItems;
    View inventView;
    RelativeLayout rlBack, rlClear, rlTotalPlanned, rlVisit, rlPending;
    EditText etSearch;
    TextView tvAppBarTitle,tvTotalPlannedCount,tvVisitedCount,tvPendingCount,tvNoData;
    PlannedVisitAdapter plannedVisitAdapter;
    String[] CusName = {"Avion","DivellaDivellaDivellaDivellaDivella ","Avion","Avion","Avion"};
    ProgressBar progressBar;
//    Boolean totplanned = true,visited = true,pending = true;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CustomerTableAdapter.init(this);
        CustomerVisitStatusTableAdapter.init(this);
        setContentView(R.layout.activity_planning_visit);
        cast();
        initValuestoviews();
        lisners();
        initItemsRecylerView();
        getVisitsCount();
        getTotalPlannedData();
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

    @Override
    public void onBackPressed() {
        finish();
    }

    private void initValuestoviews() {

        rlVisit.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
        rlPending.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
        rlTotalPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views));

//        int totalScheduledCus = CustomerTableAdapter.getScheduledCustomerCount();
//        int pendingScheduledVisits = CustomerVisitStatusTableAdapter.getPendingVisitCount();
//        int totalvisited = totalScheduledCus - pendingScheduledVisits;
//
//        tvVisitedCount.setText(String.valueOf(totalvisited));
//        tvTotalPlannedCount.setText(String.valueOf(totalScheduledCus));
//        tvPendingCount.setText(String.valueOf(pendingScheduledVisits));
        tvAppBarTitle.setText(R.string.Planned_Visits);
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
                    plannedVisitAdapter.updateList(filter(editable.toString().toLowerCase()));
                } else {
                    rlClear.setVisibility(View.INVISIBLE);
                    plannedVisitAdapter.updateList(customerVisitStatusActivityList);


                }

            }

        });
        rlClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        rlTotalPlanned.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                rlVisit.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                rlPending.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                rlTotalPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views));
                plannedVisitAdapter.updateList(checkBoxFilter("total"));
            }

        });
        rlVisit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                rlVisit.setBackground(getResources().getDrawable(R.drawable.bg_views));
                rlPending.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                rlTotalPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                plannedVisitAdapter.updateList(checkBoxFilter("visited"));
            }

        });
        rlPending.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                rlVisit.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                rlPending.setBackground(getResources().getDrawable(R.drawable.bg_views));
                rlTotalPlanned.setBackground(getResources().getDrawable(R.drawable.bg_views_grey));
                plannedVisitAdapter.updateList(checkBoxFilter("pending"));
            }

        });
    }
    private ArrayList<CustomerVisitStatusDataModel> checkBoxFilter(String status) {
        ArrayList<CustomerVisitStatusDataModel> filerList = new ArrayList<>();
        for (int i = 0; i < customerVisitStatusActivityList.size(); i++) {
            if (status.equals("total")) {
                    filerList.add(customerVisitStatusActivityList.get(i));
            }

            if (status.equals("visited")) {
                if (customerVisitStatusActivityList.get(i).getCusExitStatus().equals("Visited")) {
                    filerList.add(customerVisitStatusActivityList.get(i));
                }
            }
            if (status.equals("pending")) {
                if (customerVisitStatusActivityList.get(i).getCusExitStatus().equals("Pending")) {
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
        inventView =findViewById(R.id.dl_Cus_item_list_parent);
        tvAppBarTitle=inventView.findViewById(R.id.tv_activity_title);
        rlBack=inventView.findViewById(R.id.rl_back);
        etSearch=findViewById(R.id.et_Cus_item_list_search);
        rlClear=findViewById(R.id.rel_clear_search_Cus_item_list);
        tvTotalPlannedCount=findViewById(R.id.tv_total_planned_count);
        tvVisitedCount=findViewById(R.id.total_planned3_count);
        tvPendingCount=findViewById(R.id.tv_total_pending);
        tvNoData=findViewById(R.id.tv_nodata);
        rlTotalPlanned=findViewById(R.id.rl_total_visit_planned_visit);
        rlVisit=findViewById(R.id.rl_visits_planned_visit);
        rlPending=findViewById(R.id.rl_pending_planning_visit);
        progressBar = new ProgressBar(this);

    }

//    private void getItemData() {
//        for(int i=0;i< CusName.length;i++)
//        {
//            CustomerDataModel model = new CustomerDataModel();
//            model.setCus_Name(CusName[i]);
//            item_list.add(model); //saving data into arraylist
//
//        }
//        OrderNewItemAdapters.notifyDataSetChanged(); //notify to the adapater
//    }

    private void getTotalPlannedData(){
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + SelCusPlannedVisitHeader)
                    .setTag(SelCusPlannedVisitHeaderTag)
                    .setListener(this)
                    .setKeys(SelCusPlannedVisitHeaderKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
//        customerVisitStatusActivityList.clear();
//
//        customerVisitStatusActivityList.addAll(CustomerTableAdapter.getTotalPlanned());
//        //customerVisitStatusActivityList.addAll(CustomerTableAdapter.getTotalPlannedPendingVisit());
//        //customerVisitStatusActivityList.addAll(CustomerTableAdapter.getTotalPlannedVisit());
//        plannedVisitAdapter.notifyDataSetChanged();
//
//        if(customerVisitStatusActivityList.size()>0){
//            tvNoData.setVisibility(View.GONE);
//        }
//        else {
//            tvNoData.setVisibility(View.VISIBLE);
//        }
    }
    private void getTotalPlannedPendingVisit() {
        customerVisitStatusActivityList.clear();

        customerVisitStatusActivityList.addAll(CustomerTableAdapter.getTotalPlannedPendingVisit());
        plannedVisitAdapter.notifyDataSetChanged();
    }
    private void getTotalPlannedVisit() {
        customerVisitStatusActivityList.clear();
        customerVisitStatusActivityList.addAll(CustomerTableAdapter.getTotalPlannedVisit());
        plannedVisitAdapter.notifyDataSetChanged();
    }

    private void initItemsRecylerView() {
        rvItems= findViewById(R.id.rv_Cus_item_list);
        setCustomerLayoutManager();
        plannedVisitAdapter= new PlannedVisitAdapter( this, customerVisitStatusActivityList);
        rvItems.setAdapter( plannedVisitAdapter);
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
            case SelCusPlannedVisitHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    plannedVisitAdapter.notifyDataSetChanged();

                } else {
                    tvNoData.setVisibility(View.GONE);
                    customerVisitStatusActivityList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelCusPlannedVisitHeaderJson,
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
                    plannedVisitAdapter.notifyDataSetChanged();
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
                    tvTotalPlannedCount.setText(res[0][0]);
                    tvVisitedCount.setText(res[0][1]);
                    tvPendingCount.setText(res[0][2]);

                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == SelCusPlannedVisitHeaderTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), SelCusPlannedVisitHeaderTag);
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