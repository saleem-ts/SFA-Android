package com.product.sfa.merchandising.customercomplaints;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerGenComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerProdComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerGeneralComplaintDBModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerProdComplaintsDBModel;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CustomerComplaintsActionHistoryActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners{


    private ArrayList<CustomerProdComplaintsDBModel> product_complaint_list = new ArrayList<>();
    CustomerComplaintsActionHistoryAdapter customerComplaintsActionHistoryAdapter;

    TextView tvName, tvMobileNumber, tvNatureOfComplaints, tvRemarks, tvProductComplaintCount, tvActivityTitle;
    RecyclerView rvProductComplaint;

    ImageView ivBackBtn;
    String transaction_id,pkey_id;
    RelativeLayout rlBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            CustomerGenComplaintsTableAdapter.init(this);
            CustomerProdComplaintsTableAdapter.init(this);
            setContentView(R.layout.activity_customer_complaints_action_history);
            cast();
            getIntentValues();
            initValue();
            getGeneralComplaintData();
            initCustomerRecyclerView();
            getProductComplaintrData();
            action();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        pkey_id = savedInstanceState.getString("pkey_id");
        transaction_id = savedInstanceState.getString("transaction_id");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("pkey_id", pkey_id);
        outState.putString("transaction_id", transaction_id);

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("pkey_id")) {
            pkey_id = getIntent().getStringExtra("pkey_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }

    }

    @Override
    public void onBackPressed() {
        finish();
    }



    private void initValue() {
        tvActivityTitle.setText(getResources().getString(R.string.Customer_Complaints));
    }


    private void cast() {
        try {
            View abView = findViewById(R.id.abl_customer_complain_action_history);
            ivBackBtn = abView.findViewById(R.id.iv_back);
            rlBack = abView.findViewById(R.id.rl_back);
            tvActivityTitle = abView.findViewById(R.id.tv_activity_title);
            tvName = findViewById(R.id.tv_name_cust_compl_act_his);
            tvMobileNumber = findViewById(R.id.tv_mobile_cust_compl_act_his);
            tvNatureOfComplaints = findViewById(R.id.tv_nature_of_complt_cust_compl_act_his);
            tvRemarks = findViewById(R.id.tv_remarks_cust_compl_act_his);
            rvProductComplaint = findViewById(R.id.rv_prd_spec_cust_compl_act_his);
            tvProductComplaintCount = findViewById(R.id.tv_count_cust_compl_act_his);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void action() {
        try {
            rlBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    finish();
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
//        tvActivityTitle.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                finish();
//            }
//        });
    }

    private void getGeneralComplaintData() {
        try {
            ArrayList<CustomerGeneralComplaintDBModel> list = CustomerGenComplaintsTableAdapter.getSingleUserData(pkey_id, transaction_id);
            tvName.setText(list.get(0).getGenComp_Cus_Name());
            tvMobileNumber.setText(list.get(0).getGenComp_Cus_Mob());
            tvNatureOfComplaints.setText(list.get(0).getGenComp_Comp_Name());
            tvRemarks.setText(list.get(0).getGenComp_Desc());
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void initCustomerRecyclerView() {
        try {

            setCustomerLayoutManager();
            customerComplaintsActionHistoryAdapter = new CustomerComplaintsActionHistoryAdapter(CustomerComplaintsActionHistoryActivity.this, product_complaint_list);
            rvProductComplaint.setAdapter(customerComplaintsActionHistoryAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void setCustomerLayoutManager() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvProductComplaint.setLayoutManager(linearLayoutManager);
    }

    private void getProductComplaintrData() {
        try {
            product_complaint_list.clear();
            ArrayList<CustomerProdComplaintsDBModel> list = CustomerProdComplaintsTableAdapter.getSingleUserData(pkey_id);
            for (int i = 0; i < list.size(); i++) {
                CustomerProdComplaintsDBModel model = new CustomerProdComplaintsDBModel();
                model.setpComp_PrdName(list.get(i).getpComp_PrdName());
                model.setpComp_PrdDate(list.get(i).getpComp_PrdDate());
                model.setpComp_Batch_Code(list.get(i).getpComp_Batch_Code());
                model.setpComp_Comp_Name(list.get(i).getpComp_Comp_Name());
                model.setpComp_Desc(list.get(i).getpComp_Desc());
                product_complaint_list.add(model);
            }
            tvProductComplaintCount.setText(String.valueOf(product_complaint_list.size()));
            customerComplaintsActionHistoryAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}