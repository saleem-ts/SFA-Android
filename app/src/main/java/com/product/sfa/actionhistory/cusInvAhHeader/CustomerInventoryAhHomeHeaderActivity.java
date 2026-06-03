package com.product.sfa.actionhistory.cusInvAhHeader;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ProductLocationDataModel;

import java.util.ArrayList;


public class CustomerInventoryAhHomeHeaderActivity extends AppCompact {

    private ImageView ivBack;
    private TextView tvActivityTitle, tvCount, tvNodata;
    RecyclerView rv_Inventory;
    CustomerInventoryAhHomeAdapter item_Adapter;
    private ArrayList<ProductLocationDataModel> item_list = new ArrayList<>();
    String fromPage, customerID,transaction_id ;
    RelativeLayout rl_Back;
    LanguageManager languageManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            InventoryHeaderTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            setContentView(R.layout.activity_customer_inventory_ah_home_header);
            getIntentValues();
            cast();
            initView();
            action();
            initRecyclerView();
            getItemData();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("fromPage")) {
            customerID = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customerID = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customerID);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);
    }
    private void action() {
        rl_Back.setOnClickListener(view -> {
            finish();
        });
    }

    private void initView() {
        if (fromPage.equals("kpi")) {
            tvActivityTitle.setText(getString(R.string.KPI_Customer_Inventory));
        }else {
            tvActivityTitle.setText(getString(R.string.AH_Customer_Inventory));

        }
    }

    private void cast() {
        View ablView = findViewById(R.id.abl_item_avilability_ah_header);
        ivBack = ablView.findViewById(R.id.iv_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        tvCount = findViewById(R.id.tv_item_header_count);
        rv_Inventory = findViewById(R.id.rv_item_avilability_ah_header);
        tvNodata = findViewById(R.id.tv_survey_header_nodata);
        rl_Back = ablView.findViewById(R.id.rl_back);
        languageManager = new LanguageManager(this);
    }

    private void initRecyclerView() {
        LinearLayoutManager linearLayoutManager;
        linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,
                false);
        rv_Inventory.setLayoutManager(linearLayoutManager);
        item_Adapter = new CustomerInventoryAhHomeAdapter(CustomerInventoryAhHomeHeaderActivity.this, item_list, fromPage);
        rv_Inventory.setAdapter(item_Adapter);
    }

    private void getItemData() {
        try{
            ArrayList<ProductLocationDataModel> model = new ArrayList<>();
            model.addAll(InventoryHeaderTableAdapter.getItemData());
            item_list.clear();
            for (int i = 0; i < model.size(); i++) {
                ProductLocationDataModel list = new ProductLocationDataModel();
                if(languageManager.getLang().equals("en")) {
                    list.setCustomerName(CustomerTableAdapter.getSingleCustomerName(model.get(i).getCustomerId()));
                }else {
                    list.setCustomerName(CustomerTableAdapter.getSingleCustomerNameArabic(model.get(i).getCustomerId()));
                }
                list.setCustomerCode(CustomerTableAdapter.getSingleCustomerCode(model.get(i).getCustomerId()));
                list.setCustomerId(model.get(i).getCustomerId());
                list.setDate(model.get(i).getDate());
                list.setTime(model.get(i).getDate());
                list.setTransactionId(model.get(i).getTransactionId());
                item_list.add(list);
            }
            if (item_list.size() == 0) {
                tvNodata.setVisibility(View.VISIBLE);
            } else {
                tvNodata.setVisibility(View.GONE);
            }
            item_Adapter.notifyDataSetChanged();
            tvCount.setText(String.valueOf(item_list.size()));
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }
}