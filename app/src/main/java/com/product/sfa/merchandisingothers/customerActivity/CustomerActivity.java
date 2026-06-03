package com.product.sfa.merchandisingothers.customerActivity;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CusActivityDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerActivityTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CustomerActivity extends AppCompact {

    View inventView;
    RelativeLayout rlTitle;
    TextView tvTitle,tvNoData;
    ImageView ivBack;
    RecyclerView rvTask;
    String customer_id, fromPage, transaction_id;
    private ArrayList<CustomerTaskDataModel> taskList = new ArrayList<>();
    private CustomerTaskAdapter taskAdapter;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        CustomerActivityTableAdapter.init(this);
        CusActivityDetailTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.customer_activity);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecyclerView();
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
        transaction_id = savedInstanceState.getString("transaction_id");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("fromPage", fromPage);
        outState.putString("transaction_id", transaction_id);
    }


    private void cast() {
        inventView = findViewById(R.id.abl_title);
        rlTitle = inventView.findViewById(R.id.rl_title);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        rvTask = findViewById(R.id.cus_task);
        tvNoData = findViewById(R.id.tv_nodata_task);
        languageManager = new LanguageManager(this);
    }

    private void initValuesToViews() {
        if(fromPage.equals("ah") || fromPage.equals("ahHome")) {
            tvTitle.setText(getResources().getString(R.string.AH_cus_activity));
        }
        else if(fromPage.equals("kpi")){
            tvTitle.setText(getResources().getString(R.string.kpi_cus_activity));
        }
        else {
            tvTitle.setText(getResources().getString(R.string.cus_activity));
        }
    }

    private void initItemsRecyclerView() {
        setCustomerLayoutManager();
        taskAdapter = new CustomerTaskAdapter(this, taskList,fromPage,transaction_id,customer_id);
        rvTask.setAdapter(taskAdapter);
    }

    private void setCustomerLayoutManager() {
        rvTask.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );

    }

    private void getItemData() {
        taskList.clear();
        if(fromPage.equals("ahHome")) {
            taskList.addAll(CustomerActivityTableAdapter.getCusActivityHeaderDataKPI());
            for (int i = 0; i < taskList.size(); i++) {
                int totalCount = CusActivityDetailTableAdapter.getTotalCountKPI(taskList.get(i).getTaskId());
                taskList.get(i).setCount(String.valueOf(totalCount));
                if(languageManager.getLang().equals("en")) {
                    taskList.get(i).setCusName(CustomerTableAdapter.getSingleCustomerName(taskList.get(i).getCusId()));
                }
                else {
                    taskList.get(i).setCusName(CustomerTableAdapter.getSingleCustomerNameArabic(taskList.get(i).getCusId()));
                }

                taskList.get(i).setCusCode(CustomerTableAdapter.getSingleCustomerCode(taskList.get(i).getCusId()));
            }
        }
        else if(fromPage.equals("kpi")){
            taskList.addAll(CustomerActivityTableAdapter.getCusActivityHeaderDataKPI());
            for (int i = 0; i < taskList.size(); i++) {
                int totalCount = CusActivityDetailTableAdapter.getTotalCountKPI(taskList.get(i).getTaskId());
                taskList.get(i).setCount(String.valueOf(totalCount));
                if(languageManager.getLang().equals("en")) {
                    taskList.get(i).setCusName(CustomerTableAdapter.getSingleCustomerName(taskList.get(i).getCusId()));
                }
                else {
                    taskList.get(i).setCusName(CustomerTableAdapter.getSingleCustomerNameArabic(taskList.get(i).getCusId()));
                }

                taskList.get(i).setCusCode(CustomerTableAdapter.getSingleCustomerCode(taskList.get(i).getCusId()));
            }
        }

        else {
            taskList.addAll(CustomerActivityTableAdapter.getCusActivityHeaderData(customer_id));
            for (int i = 0; i < taskList.size(); i++) {
                ArrayList<CustomerTaskDataModel> doneList = new ArrayList<>();
                int totalCount = CusActivityDetailTableAdapter.getTotalCount(taskList.get(i).getTaskId(), customer_id);
                taskList.get(i).setCount(String.valueOf(totalCount));
            }
        }

            if (taskList.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
            taskAdapter.notifyDataSetChanged(); //notify to the adapater
        }


    private void listner() {
        rlTitle.setOnClickListener(view -> {
            finish();
        });
    }
}