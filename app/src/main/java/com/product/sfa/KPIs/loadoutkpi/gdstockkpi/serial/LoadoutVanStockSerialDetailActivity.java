package com.product.sfa.KPIs.loadoutkpi.gdstockkpi.serial;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.inventory.loadout.batch.TempLoadOutBatchTableAdapter;
import com.product.sfa.inventory.loadout.serial.LoadOutGRAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.AHLoadoutBADTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AHLoadoutGDTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustLoadOutTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadoutVanStockSerialDetailActivity extends AppCompatActivity implements  CustomAlertDialog.OnAlertButtonClickListeners {

    View inventView;
    RelativeLayout rl1, rlReason, rl_un_checked;
    ImageView ivReason, iv_un_checked;
    TextView tvTitle, tvNodata, tvTotal, tvHUomName, tvHUomQty, tvLowerUomName, tvLuomQty;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private LoadoutVanStockSerialDetailApapter LoadoutserialAdapter;
    Button btDone;
    String Checked = "N";
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    TextView tvItemCode, tvItemName, tvType, fin_qty, tvLocation, tvHUom, tvLUom, tvLUomVal, tvItemDesc;
    LinearLayout llPromotionType;
    String ItemCode, ItemName, Type, Location, ItemId, ItemDesc, VanToVanFlag;

    ProgressBar progressBar;


    int totalQty = 0, totalQtyLower = 0, AlltotalQty = 0;
    Spinner sp_Reason;
    RecyclerView rvItems;
    String reasonId;

    TextView tv_total_load_qty;
    String EndStckHuomId,EndStckHuom,EndStckQty,EndStckLuomId,EndStckLuom,EndStckLqty,page,LodId;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loadout_van_stock_serial_detail);

        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        listner();
        rvItems.scrollToPosition(0);
        getLoadOutSerialDetailData();
//        updateTotal();

    }
    private void getLoadOutSerialDetailData(){
        if(page.equals("loadOutGd")){
            getGoodItemDataPagination(1,"normal");
        }else if(page.equals("loadOutBd")){
            getBadItemDataPagination(1, "normal");

        }
    }
    private void getIntentValues() {

        if (getIntent().hasExtra("ItemId")) {
            if (getIntent().hasExtra("ItemCode")) {
                LodId = getIntent().getStringExtra("LodId");
                ItemId = getIntent().getStringExtra("ItemId");
                ItemCode = getIntent().getStringExtra("ItemCode");
                ItemName = getIntent().getStringExtra("ItemName");
                page = getIntent().getStringExtra("page");
                EndStckHuomId = getIntent().getStringExtra("EndStckHuomId");
                EndStckHuom = getIntent().getStringExtra("EndStckHuom");
                EndStckQty = getIntent().getStringExtra("EndStckQty");
                EndStckLuomId = getIntent().getStringExtra("EndStckLuomId");
                EndStckLuom = getIntent().getStringExtra("EndStckLuom");
                EndStckLqty = getIntent().getStringExtra("EndStckLqty");


            }

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    private void cast() {
        try {
            inventView = findViewById(R.id.abl_customer_selection);
            rl1 = inventView.findViewById(R.id.rl_title);
            tvTitle = inventView.findViewById(R.id.tv_activity_title);
            tvNodata = findViewById(R.id.tv_nodata);
            tvTotal = findViewById(R.id.tv_total_load_qty_Uom_count);
            tvHUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvLUom = findViewById(R.id.tv_total_load_qty_Uom1);
            tvLUomVal = findViewById(R.id.tv_total_load_qty_Uom_count1);
            tv_total_load_qty = findViewById(R.id.tv_total_load_qty);
            btDone = findViewById(R.id.btn_done_loadin_batch);
            tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
            tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
            tvItemDesc = findViewById(R.id.tv_item_desc_load_in_details_adapter);
            tvType = findViewById(R.id.tv_trans_load_in_details_adapter);
            llPromotionType = findViewById(R.id.li_promotion_type);
            tvLocation = findViewById(R.id.tv_trans_type_load_in_details_adapter);
            tvHUomName = findViewById(R.id.tv_higher_uom_name_batch);
            tvLowerUomName = findViewById(R.id.tv_lower_uom_name_batch);
            tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_batch);
            tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_batch);
            rl_un_checked = findViewById(R.id.rl_un_checked);
            iv_un_checked = findViewById(R.id.iv_un_checked);
            fin_qty = findViewById(R.id.fin_qty);
            rlReason = findViewById(R.id.rl_reason);
            ivReason = findViewById(R.id.iv_reason);
            progressBar = new ProgressBar(this);

        } catch (Exception e) {
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "", "");
        }


    }

    private void initValuesToViews() {
        try {


            tvTitle.setText(getResources().getString(R.string.loadout_item_detail));
            tvItemName.setText(ItemName);
            tvItemCode.setText(ItemCode);
            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            int qty = Integer.parseInt(EndStckQty);
            totalQty = Integer.parseInt(EndStckQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, EndStckHuomId));
            tvHUomName.setText("");
            tvHUomQty.setText("");
            tvLowerUomName.setText("");
            tvLuomQty.setText("");

            if (Integer.parseInt(EndStckQty) > 0) {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(EndStckHuomId) + " - " + EndStckQty);

                if (EndStckHuomId.equals(uomId)) {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(EndStckHuomId) + " - " + EndStckQty);
                } else {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(EndStckHuomId) + " - " + EndStckQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(EndStckHuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, EndStckHuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + EndStckQty + " " + ItemsUOMTableAdapter.getSingleUomName(EndStckHuomId) + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            } else {
                tvHUomName.setText("");
                tvHUomQty.setText("");
            }
           totalQtyLower = Integer.parseInt(EndStckLqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, EndStckLuomId));
            AlltotalQty = totalQty + totalQtyLower;
            if (Integer.parseInt(EndStckLqty) > 0) {

                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(EndStckLuomId) + " - " + EndStckLqty);
                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(EndStckLuomId) + " - " + EndStckLqty + " " +
                        "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(EndStckLuomId) + " = " +
                        RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, EndStckLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + EndStckLqty + " " + ItemsUOMTableAdapter.getSingleUomName(EndStckLuomId) + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
            }

        } catch (Exception e) {
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "", "");
        }

    }
    private void getGoodItemDataPagination(int count, String type) {
        try {
            if (type.equals("normal")) {
                batch_list.clear();
            }
            ArrayList<BatchArrayList> model = AHLoadoutGDTableAdapter.getAllSerialDetailsDataByID(ItemId,LodId,count);
            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setLgb_Code(model.get(i).getLgb_Code());
                data.setBatch_Date(model.get(i).getBatchDate());


                data.setLgb_Qty(model.get(i).getLgb_Qty());

                batch_list.add(data); //saving data into arraylist

            }
            LoadoutserialAdapter.notifyDataSetChanged(); //notify to the adapater
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }

    }

    private void getBadItemDataPagination(int count, String type) {
        try {
            if (type.equals("normal")) {
                batch_list.clear();
            }
        ArrayList<BatchArrayList> model = AHLoadoutBADTableAdapter.getAllSerialDetailsDataByID(ItemId,LodId,count);
        for (int i = 0; i < model.size(); i++) {
            BatchArrayList data = new BatchArrayList();
            data.setLgb_Code(model.get(i).getLgb_Code());
            data.setBatch_Date(model.get(i).getBatchDate());


            data.setLgb_Qty(model.get(i).getLgb_Qty());

            batch_list.add(data); //saving data into arraylist

        }
        LoadoutserialAdapter.notifyDataSetChanged(); //notify to the adapater
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }

    }

    private void initItemsRecylerView() {
        try {
            rvItems = findViewById(R.id.rv_items);
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvItems.setLayoutManager(layoutManager);
            LoadoutserialAdapter = new LoadoutVanStockSerialDetailApapter(this, batch_list);
            rvItems.setAdapter(LoadoutserialAdapter);

        } catch (Exception e) {
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "", "");
        }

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

    private void listner() {

        rl1.setOnClickListener(view -> {
            finish();
        });
        //Pagination process
        rvItems.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                // Check if the last item is visible
                int lastVisibleItemPosition = layoutManager.findLastCompletelyVisibleItemPosition();
                int itemCount = layoutManager.getItemCount();
                if (lastVisibleItemPosition == itemCount - 1) {
                    // End of list is reached
                    // Perform the desired action here
                    if (stopFunctionCall.equals("0")) {
                        progressFlag = "1";
                        i++;
                        if(page.equals("loadOutGd")){
                            getGoodItemDataPagination(i, "scroll");
                        }else if(page.equals("loadOutBd")){
                            getBadItemDataPagination(i, "scroll");

                        }

                    }
                }


            }

            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                switch (newState) {
                    case RecyclerView.SCROLL_STATE_IDLE:
                        //The RecyclerView is not scrolling
                        btDone.setAlpha(1.0f);
                        btDone.setEnabled(true);

                        break;
                    case RecyclerView.SCROLL_STATE_DRAGGING:
                        //Scrolling now
                        btDone.setAlpha(0.5f);
                        btDone.setEnabled(false);

                        break;
                    case RecyclerView.SCROLL_STATE_SETTLING:
                        //Scroll Settling
                        btDone.setAlpha(0.5f);
                        btDone.setEnabled(false);

                        break;
                }
            }
        });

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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}