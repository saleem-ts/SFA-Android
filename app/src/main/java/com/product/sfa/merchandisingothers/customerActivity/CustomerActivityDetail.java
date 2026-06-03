package com.product.sfa.merchandisingothers.customerActivity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.mechandising.CusActivityDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerActivityTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CustomerActivityDetail extends AppCompact {
    RecyclerView rvItems;
    View inventView;
    RelativeLayout rl_back;
    TextView tvAppBarTitle, tvStartDate, tvDueDate, tvtaskName, tvTaskDesc, tvCheckPointCount;
    CustomerActivityDetailAdapter customerAdapter;
    String customer_id, fromPage, startDate, endDate, taskName, taskDesc, chkPointCount, taskId, status,transaction_id;
    private ArrayList<CustomerTaskDataModel> taskList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        CustomerActivityTableAdapter.init(this);
        CusActivityDetailTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_detail);
        getIntentValues();
        cast();
        initItemsRecylerView();
//        getItemData();
        initValuesToViews();
        listner();
    }

    @Override
    protected void onResume() {
        super.onResume();
        getItemData();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            fromPage = getIntent().getStringExtra("fromPage");
            startDate = getIntent().getStringExtra("startDate");
            endDate = getIntent().getStringExtra("endDate");
            taskName = getIntent().getStringExtra("taskName");
            taskDesc = getIntent().getStringExtra("taskDesc");
            chkPointCount = getIntent().getStringExtra("chkPointCount");
            taskId = getIntent().getStringExtra("taskId");
            status = getIntent().getStringExtra("status");
            transaction_id = getIntent().getStringExtra("transaction_id");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        fromPage = savedInstanceState.getString("fromPage");
        startDate = savedInstanceState.getString("startDate");
        endDate = savedInstanceState.getString("endDate");
        taskName = savedInstanceState.getString("taskName");
        taskDesc = savedInstanceState.getString("taskDesc");
        chkPointCount = savedInstanceState.getString("chkPointCount");
        taskId = savedInstanceState.getString("taskId");
        status = savedInstanceState.getString("status");
        transaction_id = savedInstanceState.getString("transaction_id");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("fromPage", fromPage);
        outState.putString("startDate", startDate);
        outState.putString("endDate", endDate);
        outState.putString("taskName", taskName);
        outState.putString("taskDesc", taskDesc);
        outState.putString("status", status);
        outState.putString("chkPointCount", chkPointCount);
        outState.putString("transaction_id", transaction_id);
    }


    private void initValuesToViews() {
        if(fromPage.equals("ah") || fromPage.equals("ahHome")) {
            tvAppBarTitle.setText(getResources().getString(R.string.AH_cus_activity_detail));
            tvStartDate.setText(startDate);
            tvDueDate.setText(endDate);
            tvtaskName.setText(taskName);
            tvTaskDesc.setText(taskDesc);
            tvTaskDesc.setText(taskDesc);
            tvCheckPointCount.setText(chkPointCount);
        }
        else if(fromPage.equals("kpi")){
            tvAppBarTitle.setText(getResources().getString(R.string.kpi_cus_activity_detail));
            tvStartDate.setText(startDate);
            tvDueDate.setText(endDate);
            tvtaskName.setText(taskName);
            tvTaskDesc.setText(taskDesc);
            tvTaskDesc.setText(taskDesc);
            tvCheckPointCount.setText(chkPointCount);
        }
        else {
            tvAppBarTitle.setText(getResources().getString(R.string.cus_activity_detail));
            tvStartDate.setText(startDate);
            tvDueDate.setText(endDate);
            tvtaskName.setText(taskName);
            tvTaskDesc.setText(taskDesc);
            tvTaskDesc.setText(taskDesc);
            tvCheckPointCount.setText(chkPointCount);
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

    }

    private void listner() {
        rl_back.setOnClickListener(view -> {
            finish();
        });
    }

    private void getItemData() {
        taskList.clear();
        if(fromPage.equals("ahHome")) {
            taskList.addAll(CustomerActivityTableAdapter.getCusActivityHeaderDetailDataForAhHome( taskId));
            for (int i = 0; i < taskList.size(); i++) {
                int totalSubTskCount = CusActivityDetailTableAdapter.getTotalSubTaskCountForAhHome(taskId, taskList.get(i).getTaskDetailId());
                if (totalSubTskCount > 0) {
                    taskList.get(i).setStatus("C");
                } else {
                    taskList.get(i).setStatus("N");
                }

            }
        }
        else{
            taskList.addAll(CustomerActivityTableAdapter.getCusActivityHeaderDetailData(customer_id, taskId));
            for (int i = 0; i < taskList.size(); i++) {
                int totalSubTskCount = CusActivityDetailTableAdapter.getTotalSubTaskCount(taskId, taskList.get(i).getTaskDetailId(), customer_id);
                if (totalSubTskCount > 0) {
                    taskList.get(i).setStatus("C");
                } else {
                    taskList.get(i).setStatus("N");
                }

            }
        }
        customerAdapter.notifyDataSetChanged(); //notify to the adapater

    }

    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_customer_activity);
        setCustomerLayoutManager();
        customerAdapter = new CustomerActivityDetailAdapter(this, taskList,fromPage,transaction_id,customer_id);
        rvItems.setAdapter(customerAdapter);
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

}





