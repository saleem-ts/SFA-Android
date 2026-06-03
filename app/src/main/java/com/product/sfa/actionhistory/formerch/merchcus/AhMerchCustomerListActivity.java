package com.product.sfa.actionhistory.formerch.merchcus;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.ActionHistoryHomeActivity;
import com.product.sfa.actionhistory.AhCustomerListActivity;
import com.product.sfa.actionhistory.AhCustomerListAdapter;
import com.product.sfa.actionhistory.formerch.ActionHistoryMerchHomeActivity;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;

import java.util.ArrayList;

public class AhMerchCustomerListActivity extends AppCompatActivity {
    TextView tvActivityTitle,tvCusVisitsCount,tvOpportunityCount;
    RelativeLayout rlTitle,rlBack;
    View albView;
    RecyclerView rvCustomerList;
    EditText etSearch;
    ImageView ivClear;
    public ProgressBar progressBar;

    private AhMerchCustomerAdapter customer_adapter;
    ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
    private ArrayList<CustomerVisitStatusDataModel> customer_list = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            CustomerVisitStatusTableAdapter.init(this);
            setContentView(R.layout.activity_ah_customer_list);
            cast();
            initValuesToViews();
            listeners();
            initCustomerRecyclerView();
            getcustomerdata();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rlTitle = albView.findViewById(R.id.rl_title);
        rlBack = albView.findViewById(R.id.rl_back);
        etSearch = findViewById(R.id.et_search);
        ivClear = findViewById(R.id.iv_clear);
        tvOpportunityCount = findViewById(R.id.tv_opportunity_count);
        tvCusVisitsCount = findViewById(R.id.tv_customer_visit_count);
        rvCustomerList = findViewById(R.id.rv_customers_ah);
        progressBar = new ProgressBar(this);
    }

    @Override
    public void onBackPressed() {
        //Intent intent = new Intent(AhCustomerListActivity.this, KPIsActivity.class);
        //startActivity(intent);
        Intent intent = new Intent(AhMerchCustomerListActivity.this, ActionHistoryMerchHomeActivity.class);
        startActivity(intent);
        finish();

    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.ah_Customer_visit));
    }
    private void listeners() {
        try{
            rlBack.setOnClickListener(view -> {
                Intent intent = new Intent(AhMerchCustomerListActivity.this, ActionHistoryMerchHomeActivity.class);
                startActivity(intent);
                finish();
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
                        customer_adapter.updateList(filter(editable.toString().toLowerCase()));
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        customer_adapter.updateList(customerVisitStatusActivityList);
                        tvCusVisitsCount.setText(String.valueOf(customerVisitStatusActivityList.size()));

                    }

                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    public ArrayList<CustomerVisitStatusDataModel> filter(String searchKey) {
        ArrayList<CustomerVisitStatusDataModel> list = new ArrayList<>();
        for (int i = 0; i < customerVisitStatusActivityList.size(); i++) {
            CustomerVisitStatusDataModel model = customerVisitStatusActivityList.get(i);
            if (model.getCustName().toLowerCase().contains(searchKey) || model.getCusCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        tvCusVisitsCount.setText(String.valueOf(list.size()));
        return list;
    }
    private void initCustomerRecyclerView() {
        setCustomerLayoutManager();
        customer_adapter = new AhMerchCustomerAdapter(this, customerVisitStatusActivityList);
        rvCustomerList.setAdapter(customer_adapter);
    }
    private void setCustomerLayoutManager() {
        rvCustomerList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    private void getcustomerdata(){
        try{
            customerVisitStatusActivityList.clear();
            customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getCustomerSelectionActionHistory("Y"));
            customer_adapter.notifyDataSetChanged();
            tvCusVisitsCount.setText(String.valueOf(customerVisitStatusActivityList.size()));
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .isCancelable(true)
                .show();
    }
}
