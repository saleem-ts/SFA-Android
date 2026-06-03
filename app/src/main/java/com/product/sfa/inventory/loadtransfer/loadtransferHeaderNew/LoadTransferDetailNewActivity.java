package com.product.sfa.inventory.loadtransfer.loadtransferHeaderNew;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.inventory.loadtransfer.LoadTransferReturnemptybottle.ltEmptyBottleNew.EmptyBottleHeaderNewActivity;
import com.product.sfa.inventory.loadtransfer.details.goodNew.LoadTransferActivityNew;
import com.product.sfa.inventory.loadtransfer.details.badNew.LoadTransferBadDetailNewActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoaoutCouponHeaderTable;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;

import java.util.ArrayList;
// Add new transfer page - for Good ,Bad and empty return bottle
public class LoadTransferDetailNewActivity extends AppCompact {
    private ArrayList<LoadOutHeaderDataModel> loadList = new ArrayList<>();
    private ArrayList<LoadOutHeaderDataModel> loadListGood = new ArrayList<>();
    private ArrayList<LoadOutHeaderDataModel> loadListnew = new ArrayList<>();

    ImageView ivBack;
    TextView tvActivityTitle;
    View albView;
    RecyclerView rv_transfer_list;
    RelativeLayout rl_back,rl_menu_layout,rl_add;
    String ispage;
    private LoadTransDetailNewAdapter loadTransDetailNewAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        LoadOutBadHeaderTableAdapter.init(this);
        LoadOutHeaderTableAdapter.init(this);
        LoaoutCouponHeaderTable.init(this);
        setContentView(R.layout.activity_load_transfer_detailactivity_new);
        getIntentvalues();
        cast();
        initValuestoView();
        Listener();
        initTransferRecyclerView();
        getTransferData();


        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void getTransferData() {
       if(ispage.equals("Good"))
        {
            getGoodstockdata();
        }else if(ispage.equals("Bad"))
       {
           getBadStockData();
       }else{
           getReturnBottleData();
       }
    }

    private void getReturnBottleData() {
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
        loadTransDetailNewAdapter.notifyDataSetChanged();
    }

    private void getBadStockData() {
        loadList.clear();
        ArrayList<LoadOutHeaderDataModel> list = new ArrayList<>();
        list.addAll(LoadOutBadHeaderTableAdapter.getAllLoadTransferBadHeaderDataNew());
        for (int i = 0; i < list.size(); i++) {
            LoadOutHeaderDataModel model = new LoadOutHeaderDataModel();
            model.setId(list.get(i).getId());
            model.setHeaderId(list.get(i).getHeaderId());
            model.setDate(list.get(i).getDate());
            model.setTime(list.get(i).getTime());
            loadList.add(model);
        }
        loadTransDetailNewAdapter.notifyDataSetChanged();
    }

    private void getGoodstockdata() {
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
            loadTransDetailNewAdapter.notifyDataSetChanged();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    private void getIntentvalues() {
        if (getIntent().hasExtra("ispage")) {
            ispage = getIntent().getStringExtra("ispage");

        } else {
            throw new RuntimeException("No PRINT has been send via intent");
        }
    }

    private void initTransferRecyclerView() {
        rv_transfer_list = findViewById(R.id.rv_transfer_list);
        setCustomerLayoutManager();
        loadTransDetailNewAdapter = new LoadTransDetailNewAdapter(this, loadList,ispage);
        rv_transfer_list.setAdapter(loadTransDetailNewAdapter);
    }
    private void setCustomerLayoutManager() {
        rv_transfer_list.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void Listener() {
        rl_back.setOnClickListener(view -> {
            finish();
        });
        rl_add.setOnClickListener(v -> {
              if(ispage.equals("Good")) {
//            cvLoadOut.startAnimation(fadeInAnimation);
//                  Intent intent = new Intent(LoadTransferDetailNewActivity.this, LoadTransferActivity.class);
                  Intent intent = new Intent(LoadTransferDetailNewActivity.this, LoadTransferActivityNew.class);
                  intent.putExtra("isPage", "addNew");
                  startActivity(intent);
              } else if (ispage.equals("Bad")) {
//                  Intent intent = new Intent(LoadTransferDetailNewActivity.this, LoadTransferBadDetailActivity.class);
                  Intent intent = new Intent(LoadTransferDetailNewActivity.this, LoadTransferBadDetailNewActivity.class);
                  intent.putExtra("isPage", "addNew");
                  startActivity(intent);
              }else{
                  Intent intent = new Intent(LoadTransferDetailNewActivity.this, EmptyBottleHeaderNewActivity.class);
//                  Intent intent = new Intent(LoadTransferDetailNewActivity.this, EmptyBottleReturnLTNewActivity.class);
                  intent.putExtra("isPage", "addNew");
                  startActivity(intent);
              }

        });
    }

    private void initValuestoView() {
        if(ispage.equals("Good")) {
            tvActivityTitle.setText(getResources().getString(R.string.Load_Transfer_Good_Stock));
        } else if (ispage.equals("Bad")) {
            tvActivityTitle.setText(getResources().getString(R.string.Load_Transfer_bad_Stock));
        }else{
            tvActivityTitle.setText(getResources().getString(R.string.load_transfer_empty_bottles));

        }
        rl_menu_layout.setVisibility(albView.GONE);
    }

    @Override
    public void onBackPressed() {
        finish();
    }


    @Override
    protected void onResume() {
        getTransferData();
        super.onResume();

    }

    private void cast() {
        try{
        albView = findViewById(R.id.abl_title);
        rl_back = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_menu_layout = albView.findViewById(R.id.rl_menu_layout);
            rl_add = findViewById(R.id.rl_add_new_transfer);
       
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

//    private void getCustomerData() {
//        loadList.clear();
//        ArrayList<LoadOutBadHeaderDataModel> list = new ArrayList<>();
//        list.addAll(LoadOutBadHeaderTableAdapter.getAllLoadTransferBadHeaderData());
//        for (int i = 0; i < list.size(); i++) {
//            LoadOutBadHeaderDataModel model = new LoadOutBadHeaderDataModel();
//            model.setId(list.get(i).getId());
//            model.setHeaderId(list.get(i).getHeaderId());
//            model.setDate(list.get(i).getDate());
//            model.setTime(list.get(i).getTime());
//            loadList.add(model);
//        }
//        loadTransferBadHeaderAdapter.notifyDataSetChanged();
//    }




}
