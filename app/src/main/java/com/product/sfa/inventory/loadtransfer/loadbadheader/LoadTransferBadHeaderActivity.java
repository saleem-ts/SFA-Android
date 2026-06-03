package com.product.sfa.inventory.loadtransfer.loadbadheader;

import android.content.Intent;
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
import com.product.sfa.inventory.loadtransfer.details.LoadTransferBadDetailActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.model.LoadOutBadHeaderDataModel;

import java.util.ArrayList;

public class LoadTransferBadHeaderActivity extends AppCompact {
    private ArrayList<LoadOutBadHeaderDataModel> loadList = new ArrayList<>();
    private RecyclerView rvLoadRequest;
    ImageView ivBack;
    TextView tvActivityTitle;
    RelativeLayout rl_title,relAddNew,rlBack;
    View albView;
    private LoadTransferBadHeaderAdapter loadTransferBadHeaderAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        LoadOutBadHeaderTableAdapter.init(this);
        setContentView(R.layout.activity_load_transfer_header);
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
    public void onBackPressed() {
        finish();
    }


    @Override
    protected void onResume() {
        relAddNew.setEnabled(true);
        getCustomerData();
        super.onResume();
    }

    private void cast() {
        try{
        albView = findViewById(R.id.abl_title);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_title);
        relAddNew = findViewById(R.id.rl_add_load_tranfer_header);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void getCustomerData() {
        loadList.clear();
        ArrayList<LoadOutBadHeaderDataModel> list = new ArrayList<>();
        list.addAll(LoadOutBadHeaderTableAdapter.getAllLoadTransferBadHeaderData());
        for (int i = 0; i < list.size(); i++) {
            LoadOutBadHeaderDataModel model = new LoadOutBadHeaderDataModel();
            model.setId(list.get(i).getId());
            model.setHeaderId(list.get(i).getHeaderId());
            model.setDate(list.get(i).getDate());
            model.setTime(list.get(i).getTime());
            loadList.add(model);
        }
        loadTransferBadHeaderAdapter.notifyDataSetChanged();
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.Load_Transfer_Bad_Stock));
    }

    private void initCustomerRecyclerView() {
        rvLoadRequest = findViewById(R.id.rv_new_load_tranfer_header);
        setCustomerLayoutManager();
        loadTransferBadHeaderAdapter = new LoadTransferBadHeaderAdapter(this, loadList);
        rvLoadRequest.setAdapter(loadTransferBadHeaderAdapter);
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
                relAddNew.setEnabled(false);
                Intent intent = new Intent(LoadTransferBadHeaderActivity.this, LoadTransferBadDetailActivity.class);
                intent.putExtra("isPage", "addNew");
                startActivity(intent);
            }
        }); } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
