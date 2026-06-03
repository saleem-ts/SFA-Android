package com.product.sfa.KPIs.CustomerActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerActivity.CustomerTaskDataModel;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchCompletedCustomerDetailActivityKeys;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchCompletedCustomerDetailActivityTag;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchOpenCustomerDetailActivityKeys;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchOpenCustomerDetailActivityTag;

public class KPIMerchCustomerActivityDetail extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    RecyclerView rvItems;
    View inventView;
    RelativeLayout rl_back;
    TextView tvAppBarTitle, tvStartDate, tvDueDate, tvtaskName, tvTaskDesc, tvCheckPointCount;
    private ArrayList<CustomerActivityArrayList> item_list = new ArrayList<>();
    KPIMerchCustomerActivityDetailAdapter OpencustActivityrAdapter;
    String fromPage, startDate, endDate, taskName, taskDesc, taskId, status,detailcount;
    private ArrayList<CustomerTaskDataModel> taskList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpimerch_customer_detail);
        getIntentValues();
        cast();
        initRecyclerView();
        initValuesToViews();
        listner();
        if (fromPage.equals("Open")) {
            getOpenCustomerActivityDetails();
        }
        if (fromPage.equals("Completed")) {
            getCompletedCustomerActivityDetails();
        }
        } catch (Exception ex) {
            ex.printStackTrace();
             }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("fromPage")) {
            fromPage = getIntent().getStringExtra("fromPage");
            startDate = getIntent().getStringExtra("startDate");
            endDate = getIntent().getStringExtra("endDate");
            taskName = getIntent().getStringExtra("taskName");
            taskDesc = getIntent().getStringExtra("taskDesc");
            taskId = getIntent().getStringExtra("taskId");
            status = getIntent().getStringExtra("status");
            detailcount=getIntent().getStringExtra("detailcount");


        } else {
            throw new RuntimeException("Page Details has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        fromPage = savedInstanceState.getString("fromPage");
        startDate = savedInstanceState.getString("startDate");
        endDate = savedInstanceState.getString("endDate");
        taskName = savedInstanceState.getString("taskName");
        taskDesc = savedInstanceState.getString("taskDesc");
        taskId = savedInstanceState.getString("taskId");
        status = savedInstanceState.getString("status");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("fromPage", fromPage);
        outState.putString("startDate", startDate);
        outState.putString("endDate", endDate);
        outState.putString("taskName", taskName);
        outState.putString("taskDesc", taskDesc);
        outState.putString("status", status);
    }


    private void initValuesToViews() {
        try{
        tvAppBarTitle.setText(getResources().getString(R.string.kpi_cus_activity_detail));
        tvStartDate.setText(startDate);
        tvDueDate.setText(endDate);
        tvtaskName.setText(taskName);
        tvTaskDesc.setText(taskDesc);
        tvTaskDesc.setText(taskDesc);
        if (fromPage.equals("Open")) {
            getOpenCustomerActivityDetails();
        }
        if (fromPage.equals("Completed")) {
            getCompletedCustomerActivityDetails();
        }
        tvCheckPointCount.setText(detailcount);
        } catch (Exception ex) {
            ex.printStackTrace();
              }
    }
    private void cast() {
        inventView = findViewById(R.id.rl_customer_Activity_parent);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        rl_back = inventView.findViewById(R.id.rl_back);
        tvStartDate = findViewById(R.id.tv_start_date_customer_activity);
        tvDueDate = findViewById(R.id.tv_due_date_customer_activity_seprator);
        tvtaskName = findViewById(R.id.tv_product_launch_customer_activity);
        tvTaskDesc = findViewById(R.id.tv_product_launch_desc_customer_activity);
        tvCheckPointCount = findViewById(R.id.tv_check_points_count_customer_activity);
        rvItems=findViewById(R.id.rv_customer_activity);

    }
    private void listner() {
        rl_back.setOnClickListener(view -> {
            finish();
        });
    }
    private void initRecyclerView() {
        try{
        LinearLayoutManager linearLayoutManager;
        linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,
                false);
        rvItems.setLayoutManager(linearLayoutManager);
        OpencustActivityrAdapter = new KPIMerchCustomerActivityDetailAdapter(KPIMerchCustomerActivityDetail.this, item_list,fromPage,taskId);
        rvItems.setAdapter(OpencustActivityrAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
           }
    }
    private void getOpenCustomerActivityDetails() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetKPIMerchOpenCustomerDetailActivityPHP)
                    .setTag(GetKPIMerchOpenCustomerDetailActivityTag)
                    .setListener(this)
                    .setKeys(GetKPIMerchOpenCustomerDetailActivityKeys)
                    .setValues(new String[]{taskId})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    private void getCompletedCustomerActivityDetails() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetKPIMerchCompletedCustomerDetailActivityPHP)
                    .setTag(GetKPIMerchCompletedCustomerDetailActivityTag)
                    .setListener(this)
                    .setKeys(GetKPIMerchCompletedCustomerDetailActivityKeys)
                    .setValues(new String[]{taskId})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetKPIMerchOpenCustomerDetailActivityTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    item_list.clear();
                    OpencustActivityrAdapter.notifyDataSetChanged();
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetKPIMerchOpenCustomerDetailActivityJson, Constants.JSON_ARRAY_RESULT);
                    item_list.clear();
                    for (int i = 0; i < res.length; i++) {
                        CustomerActivityArrayList model = new CustomerActivityArrayList();
                        model.setCad_ID(res[i][0]);
                        model.setCad_Name(res[i][2]);
                        model.setCad_Description(res[i][3]);
                        model.setCad_Type(res[i][4]);
                        model.setCad_DueDate(res[i][5]);
                        model.setCapture_image(res[i][6]);
                        model.setStatus(res[i][11]);
                        item_list.add(model);
                    }
                    OpencustActivityrAdapter.notifyDataSetChanged();
                }
            }
            break;
            case GetKPIMerchCompletedCustomerDetailActivityTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    item_list.clear();
                    OpencustActivityrAdapter.notifyDataSetChanged();
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetKPIMerchCompletedCustomerDetailActivityJson, Constants.JSON_ARRAY_RESULT);

                    item_list.clear();

                    for (int i = 0; i < res.length; i++) {

                        CustomerActivityArrayList model = new CustomerActivityArrayList();
                        model.setCad_ID(res[i][0]);
                        model.setCad_Name(res[i][2]);
                        model.setCad_Description(res[i][3]);
                        model.setCad_Type(res[i][4]);
                        model.setCad_DueDate(res[i][5]);
                        model.setCapture_image(res[i][6]);
                        model.setStatus(res[i][11]);
                        item_list.add(model);
                    }
                    OpencustActivityrAdapter.notifyDataSetChanged();
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}