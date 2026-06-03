package com.product.sfa.KPIs.loadoutkpi.gdstockkpi.batch;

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
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.AHLoadoutBADTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AHLoadoutGDTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;

public class LoadoutVanStockBatchDetailActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners{

    View inventView;
    RelativeLayout rl1,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private LoadoutVanStockBatchDetailAdapter vanStockBatchAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHUom,tvLUom,tvLUomVal,tvItemDesc;
    LinearLayout llPromotionType;
    String ItemCode,ItemName,page,LodId,ItemId,ItemDesc,VanToVanFlag;

    String EndStckHuom,EndStckHuomId,EndStckQty,EndStckLuom,EndStckLuomId,EndStckLqty;

    int totalQty = 0,totalQtyLower=0,AlltotalQty=0;
    RecyclerView rvItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loadout_van_stock_batch_detail);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        getLoadOutBatchDetailData();
        listner();
    }

    private void getIntentValues() {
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
        else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }

    }
    private void getLoadOutBatchDetailData(){
        if(page.equals("loadOutGd")){
            getItemData();
        }else if(page.equals("loadOutBd")){
            getBadItemData();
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
            //sp_Reason = findViewById(R.id.sp_Reason);
            rlReason = findViewById(R.id.rl_reason);
            ivReason = findViewById(R.id.iv_reason);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }


    }

    private void initValuesToViews() {
        try {
        tvTitle.setText(getResources().getString(R.string.loadout_item_detail));
        tvItemName.setText(ItemName);
        tvItemDesc.setText(ItemDesc);
        tvItemCode.setText(ItemCode);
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
    private void listner(){
        try {
            rl1.setOnClickListener(view -> {
                finish();
            });



            btDone.setOnClickListener(view -> {
                finish();
            });

        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }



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

    private void getItemData() {
//        try {

        ArrayList<BatchArrayList> model = AHLoadoutGDTableAdapter.getAllBatchDetailsDataByID(ItemId,LodId);
        for (int i = 0; i < model.size(); i++) {
            BatchArrayList data = new BatchArrayList();
            data.setLgb_Code(model.get(i).getLgb_Code());
            data.setBatch_Date(model.get(i).getBatchDate());
//            data.setBatch_Uom(model.get(i).getBatch_Uom());
//            data.setItemId(model.get(i).getItemId());

            data.setLgb_Qty(model.get(i).getLgb_Qty());

            batch_list.add(data); //saving data into arraylist

        }
        vanStockBatchAdapter.notifyDataSetChanged(); //notify to the adapater
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }


    }

    private void getBadItemData() {
//        try {

        ArrayList<BatchArrayList> model = AHLoadoutBADTableAdapter.getAllBatchDetailsDataByID(ItemId,LodId);
        for (int i = 0; i < model.size(); i++) {
            BatchArrayList data = new BatchArrayList();
            data.setLgb_Code(model.get(i).getLgb_Code());
            data.setBatch_Date(model.get(i).getBatchDate());

            data.setLgb_Qty(model.get(i).getLgb_Qty());

            batch_list.add(data); //saving data into arraylist

        }
        vanStockBatchAdapter.notifyDataSetChanged(); //notify to the adapater
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }


    }

    private void initItemsRecylerView() {
//        try {
        rvItems = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        vanStockBatchAdapter = new LoadoutVanStockBatchDetailAdapter(this, batch_list);
        rvItems.setAdapter(vanStockBatchAdapter);
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }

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






    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}