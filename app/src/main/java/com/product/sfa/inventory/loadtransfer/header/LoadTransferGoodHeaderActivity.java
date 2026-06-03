package com.product.sfa.inventory.loadtransfer.header;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.inventory.loadtransfer.details.goodNew.LoadTransferActivityNew;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.multilanguage.AppCompact;

import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;

import java.util.ArrayList;

public class LoadTransferGoodHeaderActivity extends AppCompact {

    private ArrayList<LoadOutHeaderDataModel> loadList = new ArrayList<>();
    private RecyclerView rvLoadRequest;
    ImageView ivBack,ivSearch, ivClear;
    TextView tvActivityTitle,tvNoData;
    EditText etSearch;
    RelativeLayout rl_title,relAddNew,rlBack;
    View albView;
    private LoadTransferGoodHeaderAdapter loadTransferGoodHeaderAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        LoadOutHeaderTableAdapter.init(this);
        TempSerialAdjustTableAdapter.init(this);
        setContentView(R.layout.activity_load_transfer_header);
        TempSerialAdjustTableAdapter.deleteDetail();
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

    @Override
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
        try{
        loadList.clear();
        ArrayList<LoadOutHeaderDataModel> list = new ArrayList<>();
        list.addAll(LoadOutHeaderTableAdapter.getAllLoadTransferGoodHeaderData());
        for (int i = 0; i < list.size(); i++) {
            LoadOutHeaderDataModel model = new LoadOutHeaderDataModel();
            model.setHeaderId(list.get(i).getHeaderId());
            model.setId(list.get(i).getId());
            model.setDate(list.get(i).getDate());
            model.setTime(list.get(i).getTime());
            loadList.add(model);
        }
        loadTransferGoodHeaderAdapter.notifyDataSetChanged();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    private void initValuesToViews() {
        tvActivityTitle.setText(String.format(getText(R.string.load_transfer) + "  " + getText(R.string.good_stock)));
    }

    private void initCustomerRecyclerView() {
        try{
        rvLoadRequest = findViewById(R.id.rv_new_load_tranfer_header);
        setCustomerLayoutManager();
        loadTransferGoodHeaderAdapter = new LoadTransferGoodHeaderAdapter(this, loadList);
        rvLoadRequest.setAdapter(loadTransferGoodHeaderAdapter);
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
//                Intent intent = new Intent(LoadTransferGoodHeaderActivity.this, LoadTransferActivity.class);
                Intent intent = new Intent(LoadTransferGoodHeaderActivity.this, LoadTransferActivityNew.class);
                intent.putExtra("isPage", "addNew");
                startActivity(intent);
            }
        });
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        }
}