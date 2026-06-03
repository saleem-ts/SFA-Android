package com.product.sfa.inventory.loadout;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadout.batch.TempLoadOutBatchTableAdapter;
import com.product.sfa.inventory.loadout.loadoutbadstock.LoadOutBadStockNewActivity;
import com.product.sfa.inventory.loadout.loadoutgoodstock.LoadoutGoodNewActivity;
import com.product.sfa.inventory.loadout.returnemptybottle.EmptyBottleReturnNewActivity;
import com.product.sfa.inventory.loadtransfer.LoadTransferReturnemptybottle.ltEmptyBottleNew.LoadTransferEmptyBottleAddnewActivity;
import com.product.sfa.inventory.loadtransfer.header.LoadTransferGoodHeaderActivity;
import com.product.sfa.inventory.loadtransfer.loadbadheader.LoadTransferBadHeaderActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.BadStockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadoutNewActivity extends AppCompact {

    RelativeLayout cvGoodStock,cvBadStock,cvEmptyBott;
    TextView tvActivityTitle;
    ImageView ivBack,ivGdStatus,ivBdStatus,ivRtEmptyStatus;
    String isPage;
    RelativeLayout rlTitle,rlBack;
    View albView;
    String pKeyGR = "0";
    String pKeyBR = "0";
    Animation fadeInAnimation;
    ProgressBar progressBar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            LoadOutHeaderTableAdapter.init(this);
            LoadOutBadHeaderTableAdapter.init(this);
            BadStockTableAdapter.init(this);
            StockTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            BadStockBatchTableAdapter.init(this);
            TempLoadOutBatchTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_loadout_new);

            getIntentValues();
            cast();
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
        super.onResume();
        initValuesToViews();
        progressBar.dismiss();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("isPage")) {
            isPage = getIntent().getStringExtra("isPage");
        }else{
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        isPage = savedInstanceState.getString("isPage");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("isPage", isPage);
    }

    private void cast() {
        try{
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            cvGoodStock = findViewById(R.id.ll_good_stock);
            cvBadStock = findViewById(R.id.ll_bad_stock);
            cvEmptyBott = findViewById(R.id.ll_empty_bottles);
            ivGdStatus = findViewById(R.id.ivStatus_gd);
            ivBdStatus = findViewById(R.id.ivStatus_bd);
            ivRtEmptyStatus = findViewById(R.id.ivStatus_rt);
            rlTitle = albView.findViewById(R.id.rl_title);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
            progressBar = new ProgressBar(this);
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    private void initValuesToViews() {
        if(isPage.equals("inventoryLoadTransfer")){
            tvActivityTitle.setText(getText(R.string.Load_Transfer));
        }
        else {
            tvActivityTitle.setText(getResources().getString(R.string.load_out));
        }
        String settings = LoginSharedPref.getRotInvtrans();
        ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
        BadStockList = BadStockTableAdapter.getAllItems();
        ArrayList<StockDataModel> StockList = new ArrayList<>();
        StockList = StockTableAdapter.getAllItems();
        pKeyGR = LoadOutHeaderTableAdapter.getStatus();
        if(Integer.parseInt(pKeyGR) > 0 || StockList.size()<=0) {
            cvGoodStock.setAlpha(0.5f);
            cvGoodStock.setEnabled(false);
        }

        else {
            cvGoodStock.setAlpha(1.f);
            cvGoodStock.setEnabled(true);
        }
        pKeyBR = LoadOutBadHeaderTableAdapter.getStatus();
        if(Integer.parseInt(pKeyBR) > 0 || BadStockList.size()<=0) {
            cvBadStock.setAlpha(0.5f);
            cvBadStock.setEnabled(false);
        }

        else {
            cvBadStock.setAlpha(1.f);
            cvBadStock.setEnabled(true);
        }
//        if (!transaction_id.equals("0")) {
//            //cvStart.setCardBackgroundColor(getResources().getColor(R.color.background));
//            cvStart.setAlpha(0.5f);
//            cvOrderRequest.setAlpha(1.f);
//            cvSalesJob.setAlpha(1.f);
//            cvMerchandising.setAlpha(1.f);
//            cvArCollection.setAlpha(1.f);
//            cvProfile.setAlpha(1.f);
//            cvExit.setAlpha(1.f);
//            cvInventory.setAlpha(1.f);
//            cvOrderRequest.setEnabled(true);
//            cvSalesJob.setEnabled(true);
//            cvMerchandising.setEnabled(true);
//            cvArCollection.setEnabled(true);
//            cvProfile.setEnabled(true);
//            cvExit.setEnabled(true);
//            cvInventory.setEnabled(true);
        SharedPreferences preferences = getSharedPreferences("AppPrefs", MODE_PRIVATE);
        boolean isConfirmed = preferences.getBoolean("isConfirmed", false);

        if (isConfirmed) {
            cvEmptyBott.setEnabled(false);
            cvEmptyBott.setAlpha(0.5f); // Optionally, reduce opacity to indicate disabled state
        } else  if(settings.contains("CC") || settings.contains("CR"))
        {
            cvEmptyBott.setEnabled(true);
            cvEmptyBott.setAlpha(1.f);
        }
        else{
            cvEmptyBott.setEnabled(false);
            cvEmptyBott.setAlpha(0.5f);
        }

        if(Integer.parseInt(pKeyGR) > 0){
            ivGdStatus.setVisibility(View.VISIBLE);
        }else{
            ivGdStatus.setVisibility(View.INVISIBLE);
        }

        if(Integer.parseInt(pKeyBR) > 0){
            ivBdStatus.setVisibility(View.VISIBLE);
        }else{
            ivBdStatus.setVisibility(View.INVISIBLE);
        }

    }
    private void listeners(){
        try {

            rlBack.setOnClickListener(view -> {
                finish();
            });
            if (isPage.equals("inventoryLoadOut")) {
                cvGoodStock.setOnClickListener(view -> {
                    cvGoodStock.startAnimation(fadeInAnimation); // Start animation
                    try {
                        progressBar.show();
                        // Use a background thread for database operations
                        new Thread(() -> {
                            // Delete old data
                            TempLoadOutBatchTableAdapter.delete();

                            // Get all batch data
                            //ArrayList<BatchArrayList> vanStockList = StockBatchTableAdapter.getAllBatchData();
                            ArrayList<com.product.sfa.inventory.loadout.batch.BatchArrayList> vanStockList = StockBatchTableAdapter.getAllBatchDataNew();
                            // Iterate through the list and update spec if needed
                            for (com.product.sfa.inventory.loadout.batch.BatchArrayList batch : vanStockList) {
                                if (batch.getSpec() == null || batch.getSpec().trim().isEmpty()) {
                                    batch.setSpec(RouteItemsTableAdapter.getSpec(batch.getItemId()));  // Fetch spec from RouteItemsTableAdapter
                                }
                            }

                            TempLoadOutBatchTableAdapter.insertAllBatchDataUpdated(vanStockList);
                            // Switch back to the main thread to start the next activity
                            runOnUiThread(() -> {
                                Intent intent = new Intent(LoadoutNewActivity.this, LoadoutGoodNewActivity.class);
                                startActivity(intent);
                            });
                        }).start(); // Start the background thread
                    } catch (Exception e) {

                    }
                });


            } else if (isPage.equals("inventoryLoadTransfer")) {
                cvGoodStock.setOnClickListener(view -> {
                    cvGoodStock.startAnimation(fadeInAnimation);

                    Intent intent = new Intent(LoadoutNewActivity.this, LoadTransferGoodHeaderActivity.class);
                    startActivity(intent);
                });
            }

            if (isPage.equals("inventoryLoadOut")) {
                cvBadStock.setOnClickListener(view -> {
                    try {
                        progressBar.show();
                        // Use a background thread for database operations
                        new Thread(() -> {
                            cvBadStock.startAnimation(fadeInAnimation);
                            TempLoadOutBatchTableAdapter.delete();
                            ArrayList<BatchArrayList> vanStock_list = new ArrayList<>();
                            vanStock_list = BadStockBatchTableAdapter.getAllBatchData();
                            // Iterate through the list and update spec if needed
                            for (BatchArrayList batch : vanStock_list) {
                                if (batch.getSpec() == null || batch.getSpec().trim().isEmpty()) {
                                    batch.setSpec(RouteItemsTableAdapter.getSpec(batch.getItemId()));  // Fetch spec from RouteItemsTableAdapter
                                }
                            }

                            for (int i = 0; i < vanStock_list.size(); i++) {
                                TempLoadOutBatchTableAdapter.insertAllBatchData(vanStock_list.get(i).getItemId(),
                                        vanStock_list.get(i).getBatch_Code(),
                                        vanStock_list.get(i).getBatch_Date(),
                                        vanStock_list.get(i).getBatch_Uom(),
                                        vanStock_list.get(i).getLiQty(), "0", vanStock_list.get(i).getLiQty(), vanStock_list.get(i).getSpec());
                            }
                            // Switch back to the main thread to start the next activity
                            runOnUiThread(() -> {
                                Intent intent = new Intent(LoadoutNewActivity.this, LoadOutBadStockNewActivity.class);
                                startActivity(intent);
                            });
                        }).start(); // Start the background thread
                    } catch (Exception e) {

                    }
                });
            } else if (isPage.equals("inventoryLoadTransfer")) {
                cvBadStock.setOnClickListener(view -> {
                    cvBadStock.startAnimation(fadeInAnimation);

                    Intent intent = new Intent(LoadoutNewActivity.this, LoadTransferBadHeaderActivity.class);
                    startActivity(intent);
                });
            }

            if (isPage.equals("inventoryLoadOut")) {
                cvEmptyBott.setOnClickListener(view -> {
                    cvEmptyBott.startAnimation(fadeInAnimation);

                    Intent intent = new Intent(LoadoutNewActivity.this, EmptyBottleReturnNewActivity.class);
                    startActivity(intent);
                });
            } else if (isPage.equals("inventoryLoadTransfer")) {
                cvEmptyBott.setOnClickListener(view -> {
                    cvEmptyBott.startAnimation(fadeInAnimation);

                    Intent intent = new Intent(LoadoutNewActivity.this, LoadTransferEmptyBottleAddnewActivity.class);
                    startActivity(intent);
                });
            }
        }catch (Exception e){
            e.printStackTrace();
        }

    }
}