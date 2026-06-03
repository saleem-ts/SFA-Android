package com.product.sfa.merchandisingothers.customerinventory.inventorylocation;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.inventory.InventoryProductDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.InventoryHeaderDataModel;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.merchandisingothers.customerinventory.CustomerInventoryActivity;
import com.product.sfa.utils.sqlite.adapter.master.ProductLocationMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.InventoryLocationTable;
import com.product.sfa.utils.sqlite.adapter.mechandising.InventoryProductDetailTable;
import com.product.sfa.utils.sqlite.adapter.mechandising.InventoryProductHeaderTable;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ProductLocationDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class InventoryLocationActivity extends AppCompact implements InventoryLocationListener{

    private String copPage = "customerOperation";
    private String ahPage = "ah";
    private ImageView ivBack;
    private TextView tvActivityTitle, tvCount, tvNodata,tvSubTitle;
    RecyclerView rv_invLoc;
    String customer_id, fromPage, transaction_id;
    ArrayList<ProductLocationDataModel> dataModel = new ArrayList<>();
    InventoryLocationAdapter inventoryLocationAdapter;
    RelativeLayout rlBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ProductLocationMasterAdapter.init(this);
        InventoryHeaderTableAdapter.init(this);
        InventoryLocationTable.init(this);
        InventoryProductHeaderTable.init(this);
        InventoryProductDetailTable.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inventory_location);

        getIntentValues();
        cast();
        initView();
        action();
        initRecyclerView();
//        loadData();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (fromPage.equals(copPage)) {
           initRecyclerView();
            loadData();
        }
        else if(fromPage.equals("ahHome")){
            loadHistoryDataForAhHome();
        }
        else  {
            loadHistoryData();
        }

    }

    @Override
    public void onBackPressed() {
        finish();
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
        View ablView = findViewById(R.id.abl_inv_loc);
        ivBack = ablView.findViewById(R.id.iv_back);
        rlBack = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        tvCount = findViewById(R.id.tv_inv_loc_count);
        rv_invLoc = findViewById(R.id.rv_inv_loc);
        tvNodata = findViewById(R.id.tv_nodata_inv_loc);
        tvSubTitle = findViewById(R.id.tv_inv_loc_title);
    }

    private void initView() {
        if (fromPage.equals(copPage)) {
            tvActivityTitle.setText(getString(R.string.Customer_Inventory));
            tvSubTitle.setText(getString(R.string.Select_Inventory_Location));
        }else if (fromPage.equals("kpi")) {
            tvActivityTitle.setText(getString(R.string.KPI_Customer_Inventory));
            tvSubTitle.setText(getString(R.string.Inventory_Location));
        }
        else {
            tvActivityTitle.setText(getString(R.string.AH_Customer_Inventory));
            tvSubTitle.setText(getString(R.string.Inventory_Location));
        }
    }

    private void initRecyclerView() {
        LinearLayoutManager linearLayoutManager;
        linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,
                false);
        rv_invLoc.setLayoutManager(linearLayoutManager);
        inventoryLocationAdapter = new InventoryLocationAdapter(InventoryLocationActivity.this, dataModel, fromPage);
        rv_invLoc.setAdapter(inventoryLocationAdapter);
    }

    private void action() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
//        tvActivityTitle.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                finish();
//            }
//        });
    }


    private void loadData() {
        dataModel.clear();
        dataModel.addAll(ProductLocationMasterAdapter.getAllInvLocation(customer_id));

        for (int i = 0; i < dataModel.size(); i++) {
            ArrayList<InventoryProductDataModel> doneList = new ArrayList<>();
//            doneList.addAll(InventoryProductHeaderTable.getSingleHeaderId(dataModel.get(i).getCil_ID()));
            doneList.addAll(InventoryProductHeaderTable.getSingleInvData(transaction_id,dataModel.get(i).getCil_ID()));
//            doneList.addAll(InventoryHeaderTableAdapter.getSingleInvData(transaction_id,customer_id,dataModel.get(i).getCil_ID()));

        if(doneList.size() > 0){
            dataModel.get(i).setIsDone("Y");
        }else{
            dataModel.get(i).setIsDone("N");
        }

        }

        tvCount.setText(String.valueOf(dataModel.size()));
        if (dataModel.size() == 0) {
            tvNodata.setVisibility(View.VISIBLE);
        } else {
            tvNodata.setVisibility(View.GONE);
        }

        inventoryLocationAdapter.notifyDataSetChanged();
    }

    private void loadHistoryData() {
        dataModel.clear();
        ArrayList<ProductLocationDataModel> list = new ArrayList<>();
        list.addAll(ProductLocationMasterAdapter.getAllInvLocation(customer_id));

        for (int i = 0; i < list.size(); i++) {
            ArrayList<InventoryHeaderDataModel> doneList = new ArrayList<>();
            doneList.addAll(InventoryHeaderTableAdapter.getSingleInvData(transaction_id,customer_id,list.get(i).getCil_ID()));
            if(doneList.size() > 0){
                dataModel.add(list.get(i));
            }

        }
        tvCount.setText(String.valueOf(dataModel.size()));
        if (dataModel.size() == 0) {
            tvNodata.setVisibility(View.VISIBLE);
        } else {
            tvNodata.setVisibility(View.GONE);
        }
        inventoryLocationAdapter.notifyDataSetChanged();
    }
    private void loadHistoryDataForAhHome() {
        dataModel.clear();
        ArrayList<ProductLocationDataModel> list = new ArrayList<>();
        list.addAll(ProductLocationMasterAdapter.getAllInvLocationForAhHome());

        for (int i = 0; i < list.size(); i++) {
            ArrayList<InventoryHeaderDataModel> doneList = new ArrayList<>();
            doneList.addAll(InventoryHeaderTableAdapter.getSingleInvDataForAhHome(list.get(i).getCil_ID()));
            if(doneList.size() > 0){
                dataModel.add(list.get(i));
            }

        }
        tvCount.setText(String.valueOf(dataModel.size()));
        if (dataModel.size() == 0) {
            tvNodata.setVisibility(View.VISIBLE);
        } else {
            tvNodata.setVisibility(View.GONE);
        }
        inventoryLocationAdapter.notifyDataSetChanged();
    }

    @Override
    public void OnClick(int pos) {
        Intent intent = new Intent(InventoryLocationActivity.this, CustomerInventoryActivity.class);
        intent.putExtra("customer_id", customer_id);
        intent.putExtra("transaction_id", transaction_id);
        intent.putExtra("fromPage", fromPage);
        intent.putExtra("locId", dataModel.get(pos).getCil_ID());
        intent.putExtra("locName", dataModel.get(pos).getCil_Name());
        intent.putExtra("isdone", dataModel.get(pos).getIsDone());
        ArrayList<InventoryHeaderDataModel> doneList = new ArrayList<>();
//        doneList.addAll(InventoryHeaderTableAdapter.getSingleInvDataPresent(transaction_id,customer_id,dataModel.get(pos).getCil_ID()));
        doneList.addAll(InventoryLocationTable.getSingleInvDataPresent(transaction_id,customer_id,dataModel.get(pos).getCil_ID()));
       if(doneList.size() > 0){
           intent.putExtra("pKey", String.valueOf(doneList.get(0).getpKey()));
       }else{
           intent.putExtra("pKey", "0");
       }
        startActivity(intent);
    }
}