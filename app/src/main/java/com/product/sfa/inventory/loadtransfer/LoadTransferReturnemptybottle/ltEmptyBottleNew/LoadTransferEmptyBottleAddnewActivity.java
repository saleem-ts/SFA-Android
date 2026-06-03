package com.product.sfa.inventory.loadtransfer.LoadTransferReturnemptybottle.ltEmptyBottleNew;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;

import com.product.sfa.inventory.loadtransfer.LoadTransferReturnemptybottle.EmptyBottleHeaderActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.LoadOutCouponDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoaoutCouponHeaderTable;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;

import java.util.ArrayList;

public class LoadTransferEmptyBottleAddnewActivity extends AppCompact {

    private ArrayList<LoadOutHeaderDataModel> loadList = new ArrayList<>();
    private RecyclerView rvLoadRequest;
    ImageView ivBack,ivSearch, ivClear;
    TextView tvActivityTitle,tvNoData;
    EditText etSearch;
    RelativeLayout rl_title,relAddNew,rlBack;
    View albView;
    private LoadTransferEmptyBottleAddnewAdapter loadTransferEmptyBottleAddnewAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        LoadOutHeaderTableAdapter.init(this);
        LoaoutCouponHeaderTable.init(this);
        LoadOutCouponDetailTableAdapter.init(this);
        setContentView(R.layout.activity_load_transfer_empty_bottle_addnew);
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        listeners();

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    protected void onResume() {
        super.onResume();
        getCustomerData();



    }

    @Override
    public void onBackPressed() {
        finish();
    }


    private void cast() {

        try{
        albView = findViewById(R.id.abl_title);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        relAddNew = findViewById(R.id.rl_add_load_tranfer_header);
        rl_title = albView.findViewById(R.id.rl_title);
        new DismissKeyboard(this, findViewById(R.id.rl_load_tranfer_header));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void getCustomerData() {
        loadList.clear();
        ArrayList<LoadOutHeaderDataModel> list = new ArrayList<>();
        list.addAll(LoaoutCouponHeaderTable.getAllLoadTransferGoodHeaderData());
        for (int i = 0; i < list.size(); i++) {
            LoadOutHeaderDataModel model = new LoadOutHeaderDataModel();
            model.setHeaderId(list.get(i).getHeaderId());
            model.setId(list.get(i).getId());
            model.setDate(list.get(i).getDate());
            model.setTime(list.get(i).getTime());
            loadList.add(model);
        }
        loadTransferEmptyBottleAddnewAdapter.notifyDataSetChanged();


    }

    private void initValuesToViews() {
        tvActivityTitle.setText(String.format(getResources().getString(R.string.load_transfer_empty_bottles)));
    }

    private void initCustomerRecyclerView() {
        try{
        rvLoadRequest = findViewById(R.id.rv_new_load_tranfer_header);
        setCustomerLayoutManager();
        loadTransferEmptyBottleAddnewAdapter = new LoadTransferEmptyBottleAddnewAdapter(this, loadList);
        rvLoadRequest.setAdapter(loadTransferEmptyBottleAddnewAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    private void setCustomerLayoutManager() {
        rvLoadRequest.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void listeners() {
        try{
        rlBack.setOnClickListener(view -> {
            finish();
        });

        relAddNew.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoadTransferEmptyBottleAddnewActivity.this, EmptyBottleHeaderActivity.class);
                intent.putExtra("isPage", "addNew");
                startActivity(intent);
            }
        });
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}