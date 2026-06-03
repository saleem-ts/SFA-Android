package com.product.sfa.inventory.vanstock.Vanstocknew.batch;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.tabs.TabLayout;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.ReasonListener;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchTableAdapter;
import com.product.sfa.inventory.vanstock.Vanstocknew.stockhistory.BadStockHistoryFragment;
import com.product.sfa.inventory.vanstock.Vanstocknew.stockhistory.NonBatchItemStockHistoryFragment;
import com.product.sfa.inventory.vanstock.Vanstocknew.stockhistory.StockHistoryFragment;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.BadStockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;

public class NewVanStockBatchActivity extends AppCompatActivity implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners, ReasonListener {


    View albView;
    RelativeLayout rl1,rlBack,rl_title;
    ImageView ivBack;
    TextView tvActivityTitle,tvNodata,tvBatch,tvSerial,tvTi;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    Button btDone;
    TextView tvItemCode,tvItemName,tvTotalGooddQty,tvTotalBadQty;
    String ItemCode,ItemName,Type,Spec,ItemId,tab_index;
    String Index,status,reqLowerUom,reqLowerQty;
    String curntUomH,curntUomL,curntUomHQty,curntUomLQty,currentTotal,offloadUomH,offloadUomL,offloadHQty,offloadLQty;
    String ExpVanStkUomH,ExpVanStkUomL,ExpVanStkHQty,ExpVanStkLQty,index,pos,totalPieces;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem;
    String LowerUOMname =" ",LowerUOMnameId =" ",reqUom;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            LoadInBatchTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            LoadTransferBatchTableAdapter.init(this);
            BadStockBatchTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_new_van_stock_batch);
            getIntentValues();
            cast();
            initValuesToViews();
//            initItemsRecylerView();
//            getItemData();
            listner();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemId = getIntent().getStringExtra("ItemId");
            ItemName = getIntent().getStringExtra("ItemName");

            ExpVanStkUomH = getIntent().getStringExtra("ExpVanStkUomH");
            ExpVanStkUomL = getIntent().getStringExtra("ExpVanStkUomL");
            ExpVanStkHQty = getIntent().getStringExtra("ExpVanStkHQty");
            ExpVanStkLQty = getIntent().getStringExtra("ExpVanStkLQty");
            HigherUOMnameId = getIntent().getStringExtra("HUOMId");
            LowerUOMnameId = getIntent().getStringExtra("LUOMId");
            weighingItem = getIntent().getStringExtra("weighingItem");
            totalPieces = getIntent().getStringExtra("totalPieces");
            Spec = getIntent().getStringExtra("spec");
            tab_index = getIntent().getStringExtra("tabIndex");
            Type = getIntent().getStringExtra("type");


        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    private void cast() {
        try {

            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_title = albView.findViewById(R.id.rl_title);
            tvNodata = findViewById(R.id.tv_nodata);

            btDone = findViewById(R.id.btn_done_batch);
            tvItemCode = findViewById(R.id.tv_product_code);
            tvItemName = findViewById(R.id.tv_product_name);
            tvTotalGooddQty = findViewById(R.id.tv_total_goodpcs);
            tvTotalBadQty = findViewById(R.id.tv_total_badpcs);
            tvBatch = findViewById(R.id.tv_batch);
            tvSerial = findViewById(R.id.tv_serial);


        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }


    }

    private void initValuesToViews() {
        try {
            if (tab_index.equals("1")){
                tvActivityTitle.setText(getResources().getString(R.string.vanstock_itemdetail));
            }
            else if(Type.equals("GoodStock")) {
                tvActivityTitle.setText(getResources().getString(R.string.gdstock_itemdetail));
            }else{
                tvActivityTitle.setText(getResources().getString(R.string.badstock_itemdetail));
            }
            tvItemName.setText(ItemName);
            tvItemCode.setText(ItemCode);
            if(Spec.equals("S")){
                tvSerial.setVisibility(VISIBLE);
                tvBatch.setVisibility(GONE);
            }else if(Spec.equals("Y")){
                tvBatch.setVisibility(VISIBLE);
                tvSerial.setVisibility(GONE);
            }else{
                tvSerial.setVisibility(GONE);
                tvBatch.setVisibility(GONE);
            }
            if(Type.equals("GoodStock")){
                tvTotalBadQty.setVisibility(GONE);
                tvTotalGooddQty.setVisibility(VISIBLE);
                tvTotalGooddQty.setText(totalPieces.replace("(", "").replace(")", ""));

            }else if(Type.equals("BadStock")){
                tvTotalGooddQty.setVisibility(GONE);
                tvTotalBadQty.setVisibility(VISIBLE);
                tvTotalBadQty.setText(totalPieces.replace("(", "").replace(")", ""));

            }

            TabLayout tabLayout = findViewById(R.id.tabLayout);
            tabLayout.removeAllTabs();

// Create tabs based on Spec
            if (Spec.equals("Y")) {
                tabLayout.addTab(tabLayout.newTab().setText("Batch Details")); // index 0
            } else if (Spec.equals("S")) {
                tabLayout.addTab(tabLayout.newTab().setText("Serial Details")); // index 0
            }

            tabLayout.addTab(tabLayout.newTab().setText("Stock Movement")); // index 1

// Get tab index from intent
            String tab_index = getIntent().getStringExtra("tabIndex");

// Default fragment loading based on tab_index
            if (tab_index != null && tab_index.equals("1")) {

                tabLayout.getTabAt(1).select();
                if(Type.equals("GoodStock")) {
                    loadFragment(StockHistoryFragment.newInstance(ItemId, totalPieces, weighingItem, Type, Spec));
                } else if (Type.equals("BadStock")) {
                    loadFragment(BadStockHistoryFragment.newInstance(ItemId, totalPieces, weighingItem, Type, Spec));

                }
            } else {

                tabLayout.getTabAt(0).select();

                    loadFragment(BatchDetailsFragment.newInstance(ItemId, totalPieces, weighingItem, Type, Spec));

            }

// Tab change listener
            tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
                @Override
                public void onTabSelected(TabLayout.Tab tab) {

                    if (tab.getPosition() == 0) {

                            loadFragment(BatchDetailsFragment.newInstance(ItemId, totalPieces, weighingItem, Type, Spec));

                    } else if (tab.getPosition() == 1) {
                        if(Type.equals("GoodStock")) {
                            loadFragment(StockHistoryFragment.newInstance(ItemId, totalPieces, weighingItem, Type, Spec));
                        } else if (Type.equals("BadStock")) {
                            loadFragment(BadStockHistoryFragment.newInstance(ItemId, totalPieces, weighingItem, Type, Spec));

                        }
                    }
                }

                @Override public void onTabUnselected(TabLayout.Tab tab) {}
                @Override public void onTabReselected(TabLayout.Tab tab) {}
            });

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }

//    }
    }
    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    private void listner(){
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });


            btDone.setOnClickListener(view -> {
                finish();
            });



        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }

//
    }

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }
    @Override
    public void updateTotal() {

    }

    @Override
    public void updateTotalDecimal() {

    }

    @Override
    public void reasonconfirm(String selectedId) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}