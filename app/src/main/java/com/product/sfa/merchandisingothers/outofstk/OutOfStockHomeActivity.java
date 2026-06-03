package com.product.sfa.merchandisingothers.outofstk;

import android.os.Bundle;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class OutOfStockHomeActivity extends AppCompact {
    private ArrayList<OutOfStockHomeArrayList> item_list = new ArrayList<>();
    RecyclerView rvItems;
    View inventView;
    RelativeLayout rl1,rlBack;
    ImageView ivBack;
    TextView tvAppBarTitle;
    String cusID, transactionId,fromPage;
    private ArrayList<BrandDataModel> brand_list = new ArrayList<>();



    private OutOfStockHomeAdapter OutOfStockAdapter;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        BrandTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_out_of_stock_home);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        getItemData();
        listener();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
        initItemsRecylerView();
        getItemData();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("transaction_id")) {
            cusID = getIntent().getStringExtra("customer_id");
            transactionId = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        cusID = savedInstanceState.getString("customer_id");
        transactionId = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", cusID);
        outState.putString("transaction_id", transactionId);
        outState.putString("fromPage", fromPage);

    }

    private void cast() {
        inventView = findViewById(R.id.abl_customer_selection);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        ivBack = inventView.findViewById(R.id.iv_back);
        rlBack = inventView.findViewById(R.id.rl_back);
        languageManager = new LanguageManager(this);
    }

    private void getItemData() {

        if(fromPage.equals("ahHome")) {
            item_list.clear();
            brand_list = BrandTableAdapter.getAllBrandsWithCompitetor();
            for (int i = 0; i < brand_list.size(); i++) {
                OutOfStockHomeArrayList model = new OutOfStockHomeArrayList();
                if (languageManager.getLang().equals("en")) {
                    model.setBrdName(brand_list.get(i).getBrd_name());
                } else {
                    model.setBrdName(brand_list.get(i).getBrd_name_arabic());
                }
                model.setBrdImage(brand_list.get(i).getBrd_img());
                model.setBrdId(brand_list.get(i).getBrd_id());
//                cusID = item_list.get(i).getCusID();
//                transactionId = item_list.get(i).getTransactionId();
                model.setCusID("");
                model.setTransactionId("");
                item_list.add(model);
            }
//        for (int i =0;i<item_list.size();i++){
//            item_list.get(i).setBrandimg(catimage[ i % catimage.length]);
//        }
            OutOfStockAdapter.notifyDataSetChanged(); //notify to the adapater
        }
        else{
            item_list.clear();
            brand_list = BrandTableAdapter.getAllBrandsWithCompitetor();
            for (int i = 0; i < brand_list.size(); i++) {
                OutOfStockHomeArrayList model = new OutOfStockHomeArrayList();
                if (languageManager.getLang().equals("en")) {
                    model.setBrdName(brand_list.get(i).getBrd_name());
                } else {
                    model.setBrdName(brand_list.get(i).getBrd_name_arabic());
                }
                model.setBrdImage(brand_list.get(i).getBrd_img());
                model.setBrdId(brand_list.get(i).getBrd_id());
                model.setCusID(cusID);
                model.setTransactionId(transactionId);
                item_list.add(model);
            }
//        for (int i =0;i<item_list.size();i++){
//            item_list.get(i).setBrandimg(catimage[ i % catimage.length]);
//        }
            OutOfStockAdapter.notifyDataSetChanged(); //notify to the adapater
        }
    }

    private void initValuesToViews() {
        if(fromPage.equals("ah") || fromPage.equals("ahHome")){
            tvAppBarTitle.setText(getResources().getString(R.string.AH_Out_Of_Stock));
        }
        else {
            tvAppBarTitle.setText(getResources().getString(R.string.Out_Of_Stock));
        }
    }

    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_items_OutOfStk_Home);
        setCustomerLayoutManager();
        rvItems.setLayoutManager(new GridLayoutManager(this, 3));
        OutOfStockAdapter = new OutOfStockHomeAdapter(this, item_list,fromPage);
        rvItems.setAdapter(OutOfStockAdapter);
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

    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }
}