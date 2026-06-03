package com.product.sfa;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.merchandisingothers.outofstk.outofstockdetail.OutOfStockDetailArrayList;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockHeaderTableAdapter;

import java.util.ArrayList;

public class OutOfStkAhHeaderActivity extends AppCompact {

    private ImageView ivBack;
    private TextView tvActivityTitle, tvCount, tvNodata;
    RecyclerView rv_Inventory;
    OutOfStockAhHomeAdapter item_Adapter;
    private ArrayList<OutOfStockDetailArrayList> item_list = new ArrayList<>();
    String fromPage, customerID,transaction_id ;
    RelativeLayout rl_Back;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        OutOfStockHeaderTableAdapter.init(this);
        setContentView(R.layout.activity_out_of_stk_ah_header);
        getIntentValues();
        cast();
        initView();
        action();
        initRecyclerView();
        getItemData();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("fromPage")) {
            customerID = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException("No intentFlag and customerID has been send via intent");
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
            tvActivityTitle.setText(getString(R.string.KPI_Out_Of_Stock));
        }else {
            tvActivityTitle.setText(getString(R.string.AH_Out_Of_Stock));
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
        item_Adapter = new OutOfStockAhHomeAdapter(OutOfStkAhHeaderActivity.this, item_list, fromPage);
        rv_Inventory.setAdapter(item_Adapter);
    }

    private void getItemData() {
        ArrayList<OutOfStockDetailArrayList> model = new ArrayList<>();
        model.addAll(OutOfStockHeaderTableAdapter.getItemData());
        item_list.clear();
        for (int i = 0; i < model.size(); i++) {
            OutOfStockDetailArrayList list = new OutOfStockDetailArrayList();
            if(languageManager.getLang().equals("en")) {
                list.setCusName(CustomerTableAdapter.getSingleCustomerName(model.get(i).getCusId()));
            }else {
                list.setCusName(CustomerTableAdapter.getSingleCustomerNameArabic(model.get(i).getCusId()));
            }
            list.setCusCode(CustomerTableAdapter.getSingleCustomerCode(model.get(i).getCusId()));
            list.setCusId(model.get(i).getCusId());
            list.setDate(model.get(i).getDate());
            list.setTime(model.get(i).getDate());
            list.setBrdId(model.get(i).getBrdId());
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

    }
}