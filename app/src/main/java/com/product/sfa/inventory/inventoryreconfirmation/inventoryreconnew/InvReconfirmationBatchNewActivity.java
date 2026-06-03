package com.product.sfa.inventory.inventoryreconfirmation.inventoryreconnew;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.inventoryreconfirmation.batch.AddBatchFragment;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvRecofirmationBatchAdapter;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmBatchTableAdapter;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmTempBatchTableAdapter;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.BatchListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.ReasonListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationNewItemAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;
import java.util.Locale;

public class InvReconfirmationBatchNewActivity extends AppCompatActivity implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners, ReasonListener, BatchListener {
    View inventView,batchHeader,footerHeader;
    RelativeLayout rl1,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty,tvSysQtyHeading,tvAdjQtyHeading;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private ArrayList<BatchArrayList> batch_list2 = new ArrayList<>();
    private InvReconfirmationBatchNewAdapter batchAdapter;
    Button btDone;
    String ItemID,ItemCode,ItemName,currHQty,currLQty,currHUom,currLUom,phyHQty,phyLQty,phyHUom,phyLUom,descHQty,descLQty,descHUom,descLUom,index,pos,NewlyAdded;
    TextView tvHUom,tvLUom,tvLUomVal,tvItemCode,tvItemName,tvfooterLabel,tvItemDesc,tvType,tvLocation;
    LinearLayout llPromotionType,llQtySection,lluomSection,rlAddBatch,ll_left_qty,ll_right_qty,lluom,ll_luomval;
    RecyclerView rvItems;
    String spec,excess,uomId,weighingItem,NonVanStk;
    ImageView ivDivider;
    int totalQty = 0,totalQtyLower=0;
    Double totalQtyDb = 0.0,totalQtyLowerDb=0.0;
    String PhyHuom="",PhyLuom="",PhyHQty="",PhyLQty="";
    String AdjHuom="",AdjLuom="",AdjHQty="",AdjLQty="";
    String huomVal = "",luomVal="",huomTotalVal="",luomTotalVal="";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            InvReconfirmBatchTableAdapter.init(this);
            LoadInBatchTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            InvReconfirmTempBatchTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_inv_reconfirmation_batch_new);
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecylerView();
            getItemData();
            if (weighingItem.equals("Y")) {
                updateTotalDecimal();
            } else {
                updateTotal();
            }
            listner();
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("ItemCode")) {
            ItemID = getIntent().getStringExtra("ItemID");
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemName = getIntent().getStringExtra("ItemName");
            currHQty = getIntent().getStringExtra("currHQty");
            currLQty = getIntent().getStringExtra("currLQty");
            currHUom = getIntent().getStringExtra("currHUom");
            currLUom = (getIntent().getStringExtra("currLUom"));
            phyHQty = (getIntent().getStringExtra("phyHQty"));
            phyLQty = (getIntent().getStringExtra("phyLQty"));
            phyHUom = (getIntent().getStringExtra("phyHUom"));
            phyLUom = (getIntent().getStringExtra("phyLUom"));
            descHQty = (getIntent().getStringExtra("descHQty"));
            descLQty = (getIntent().getStringExtra("descLQty"));
            descHUom = (getIntent().getStringExtra("descHUom"));
            descLUom = (getIntent().getStringExtra("descLUom"));
            index = (getIntent().getStringExtra("index"));
            pos = (getIntent().getStringExtra("pos"));
            spec = (getIntent().getStringExtra("spec"));
            NewlyAdded = (getIntent().getStringExtra("NewlyAdded"));
            weighingItem = (getIntent().getStringExtra("weighingItem"));
            NonVanStk = (getIntent().getStringExtra("NonVanStk"));


        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }
    }

    @Override
    public void onBackPressed() {
        InvReconfirmTempBatchTableAdapter.deleteTempTable();
        finish();
    }
    private void cast() {
        try {
            inventView = findViewById(R.id.abl_customer_selection);
            rl1 = inventView.findViewById(R.id.rl_title);
            tvTitle = inventView.findViewById(R.id.tv_activity_title);
            batchHeader = findViewById(R.id.batch_selection);
            footerHeader = findViewById(R.id.footerLayout);
            tvTotal = footerHeader.findViewById(R.id.tvSelHQty);
            tvHUom = footerHeader.findViewById(R.id.tv_total_load_qty_Uom);
            tvLUom = footerHeader.findViewById(R.id.tvLuom);
            tvLUomVal = footerHeader.findViewById(R.id.tvSelLQty);
            btDone = footerHeader.findViewById(R.id.btn_done_loadin_batch);
            tvfooterLabel = footerHeader.findViewById(R.id.tvTotalLabel);
            tvItemCode = batchHeader.findViewById(R.id.tv_product_code);
            tvItemName = batchHeader.findViewById(R.id.tv_product_name);
            tvHUomName = batchHeader.findViewById(R.id.huomqtyinpcs);
            tvLowerUomName = batchHeader.findViewById(R.id.luomqtyinpcs);
            tvHUomQty = batchHeader.findViewById(R.id.huomqty);
            tvLuomQty = batchHeader.findViewById(R.id.luomqty);
            lluom = batchHeader.findViewById(R.id.lluom);
            ll_luomval = batchHeader.findViewById(R.id.ll_luomval);
            llQtySection = findViewById(R.id.ll_luomval);
            lluomSection = findViewById(R.id.lluom);
            rlAddBatch = findViewById(R.id.rl_add_batch);
            ivDivider = batchHeader.findViewById(R.id.divider);
            ll_left_qty = batchHeader.findViewById(R.id.ll_left_qty);
            ll_right_qty = batchHeader.findViewById(R.id.ll_right_qty);

        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initValuesToViews(){
        try {
            tvTitle.setText(getResources().getString(R.string.inv_reconfirmation_item_detail));
            tvItemName.setText(ItemName);
            tvItemCode.setText(ItemCode);
            tvfooterLabel.setText(getResources().getString(R.string.total_phy_qty_txt));
            if("yes".equals(NonVanStk)){
                ivDivider.setVisibility(View.GONE);
                ll_left_qty.setVisibility(View.GONE);
                ll_right_qty.setVisibility(View.GONE);
            }else{
                ivDivider.setVisibility(View.VISIBLE);
                ll_left_qty.setVisibility(View.VISIBLE);
                ll_right_qty.setVisibility(View.VISIBLE);
            }
            int i=0;
            i= StockTableAdapter.IsItemExits(ItemID);

//            if (LoginSharedPref.getIsSystemStkEnable().equals("Y")) {

//                tvAdjQtyHeading.setVisibility(View.VISIBLE);
//                tvSysQtyHeading.setVisibility(View.VISIBLE);
            if(LoginSharedPref.getIsSystemStkEnable().equals("N")){
                ivDivider.setVisibility(View.GONE);
                ll_right_qty.setVisibility(View.GONE);
                ll_left_qty.setVisibility(View.GONE);
            }
            else {
                if (i > 0) {
                    llQtySection.setVisibility(View.VISIBLE);
                    uomId = RouteItemsTableAdapter.getBaseUom(ItemID);
                    if (weighingItem.equals("N")) {
                        totalQty = Integer.parseInt(currHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currHUom));

                        if (Integer.parseInt(currHQty) > 0) {
                            huomVal = " 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId);
                            huomTotalVal = currHQty + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId);
                            tvHUomName.setText(huomVal);

                            if (currHUom.equals(uomId)) {

                                tvHUomName.setText(huomVal);
                            } else {

                                tvHUomName.setText(huomVal);
                                tvHUomQty.setText(huomTotalVal);

                            }
                        }

                        totalQtyLower = Integer.parseInt(currLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currLUom));
                        if (currLQty.equals("0")) {
                            llQtySection.setVisibility(View.GONE);
                            lluomSection.setVisibility(View.GONE);
                            tvLowerUomName.setVisibility(View.GONE);
                            tvLuomQty.setVisibility(View.GONE);
                        }
                        if (Integer.parseInt(currLQty) > 0) {
                            luomVal = " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId);
                            luomTotalVal = currLQty + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId);
//                            tvLowerUomName.setText(luomVal);
//
//                            if (currHUom.equals(uomId)) {
//
//                                tvLowerUomName.setText(luomVal);
//                            } else {

                            tvLowerUomName.setText(luomVal);
                            tvLuomQty.setText(luomTotalVal);

//                            }
                        }
                    } else {
                        lluom.setVisibility(View.GONE);
                        ll_luomval.setVisibility(View.GONE);
                        totalQtyDb = Double.parseDouble(currHQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currHUom));

                        if (Double.parseDouble(currHQty) > 0) {
                            huomVal = " 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId);
                            huomTotalVal = currHQty + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + String.valueOf(totalQtyDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId);
                            tvHUomName.setText(huomVal);

                            if (currHUom.equals(uomId)) {

                                tvHUomName.setText(huomVal);
                                tvHUomQty.setText(huomTotalVal);
                            } else {

                                tvHUomName.setText(huomVal);
                                tvHUomQty.setText(huomTotalVal);

                            }
                        }
                        totalQtyLowerDb = Double.parseDouble(currLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currLUom));
                        if (currLQty.equals("0")) {
                            tvLowerUomName.setVisibility(View.GONE);
                            tvLuomQty.setVisibility(View.GONE);
                        }
                        if (Double.parseDouble(currLQty) > 0) {

//                            tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currLUom) + " - " + currLQty);
//
//                            if (currHUom.equals(uomId)) {
//
//                                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currLUom) + " - " + currLQty);
//                            } else {

                            tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currLUom) + " - " + currLQty);
                            tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + currLQty + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");

//                            }
                        }
                    }
                } else {
                    llQtySection.setVisibility(View.GONE);
                }
            }


//            }


        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }

    }
    private void listner(){
        try {
            rl1.setOnClickListener(view -> {
                InvReconfirmTempBatchTableAdapter.deleteTempTable();
                finish();
            });

            rlAddBatch.setOnClickListener(view -> {

                AddBatchNewFragment StockAddBatchFragment = new AddBatchNewFragment();
                Bundle bundle = new Bundle();
                bundle.putString("itemId", ItemID);
                bundle.putString("prdCode", ItemCode);
                bundle.putString("prdName", ItemName);
                bundle.putString("huomVal", huomVal);
                bundle.putString("luomVal", luomVal);
                bundle.putString("huomTotalVal", huomTotalVal);
                bundle.putString("luomTotalVal", luomTotalVal);
                bundle.putString("index", index);
                bundle.putString("weighingItem", weighingItem);
                bundle.putString("NonVanStk", NonVanStk);

                StockAddBatchFragment.setArguments(bundle);
                StockAddBatchFragment.show(getSupportFragmentManager(), "AddBatchFragment");

            });

            btDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (weighingItem.equals("Y")) {
                        updateTotalDecimal();
                    } else {
                        updateTotal();
                    }
                    double phyH = Double.parseDouble(PhyHQty);
                    double phyL = Double.parseDouble(PhyLQty);

                    if (phyH <= 0 && phyL <= 0) {
                        showAlertDialog(
                                getResources().getString(R.string.alert),
                                getResources().getString(R.string.there_is_no_physical_stock_added_for_the_item_do_you_want_to_continue),
                                getResources().getString(R.string.yes),
                                getResources().getString(R.string.no),
                                "cancel",
                                null
                        );return;
                    }
                        for (int i = 0; i < batch_list.size(); i++) {
                            InvReconfirmBatchTableAdapter.update_Total_qty(ItemID,batch_list.get(i).getBatchNumber(),batch_list.get(i).getBatch_Date(),batch_list.get(i).getBatch_Uom(),batch_list.get(i).getBatchQty(), String.valueOf(PhyHQty),String.valueOf(PhyLQty),String.valueOf(AdjHQty),String.valueOf(AdjLQty),batch_list.get(i).getPhy_stk(),batch_list.get(i).getAdjQty(),PhyHuom,PhyLuom,AdjHuom,AdjLuom,spec,batch_list.get(i).getIsChecked(),batch_list.get(i).getDsp_serial_id(),batch_list.get(i).getWeighingItem());
                        }

                        if(!(batch_list.size() >0) &&!NewlyAdded.equals("Y")){
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.for_non_van_stock_items), getResources().getString(R.string.cancel), getResources().getString(R.string.ok), "cancel", null);


                        }
                        else {
                            String catId = RouteItemsTableAdapter.getCatIdByPrdId(ItemID);
                            String SubCatId = RouteItemsTableAdapter.getSubCatIdByPrdId(ItemID);
                            if(weighingItem.equals("Y")) {
                                double x = 0.0, y = 0.0;
                                x = Double.parseDouble(String.valueOf(AdjHQty));
                                y = Double.parseDouble(String.valueOf(AdjLQty));
                                descHQty = String.valueOf(x);
                                descLQty = String.valueOf(y);
                                if (x < 0 || y < 0) {
                                    excess = "S";
                                } else if (x == 0 && y == 0) {
                                    excess = "";
                                } else {
                                    excess = "E";
                                }
                            }
                            else{
                                int x = 0, y = 0;
                                x = Integer.parseInt(String.valueOf(AdjHQty));
                                y = Integer.parseInt(String.valueOf(AdjLQty));
                                descHQty = String.valueOf(x);
                                descLQty = String.valueOf(y);
                                if (x < 0 || y < 0) {
                                    excess = "S";
                                } else if (x == 0 && y == 0) {
                                    excess = "";
                                } else {
                                    excess = "E";
                                }
                            }
                            InvReconfirmationNewItemAdapter.updateQtyByReconfirmatnDb(ItemID, PhyHuom, PhyLuom, String.valueOf(PhyHQty), String.valueOf(PhyLQty), AdjHuom, AdjLuom, String.valueOf(AdjHQty), String.valueOf(AdjLQty), catId, SubCatId, spec, excess,weighingItem);

                            InvReconfirmTempBatchTableAdapter.deleteTempTable();
                            if(weighingItem.equals("N")) {
                                Intent intent = new Intent();
                                intent.putExtra("Huom", PhyHuom);
                                intent.putExtra("HuomVal", String.valueOf(PhyHQty));
                                intent.putExtra("Luom", PhyLuom);
                                intent.putExtra("LuomVal", String.valueOf(PhyLQty));
                                intent.putExtra("AdjHuom", AdjHuom);
                                intent.putExtra("AdjHuomVal", String.valueOf(AdjHQty));
                                intent.putExtra("AdjLuom", AdjLuom);
                                intent.putExtra("AdjLuomVal", String.valueOf(AdjLQty));
                                intent.putExtra("Index", String.valueOf(index));
                                intent.putExtra("pos", String.valueOf(pos));
                                intent.putExtra("excess", excess);
                                setResult(RESULT_OK, intent);
                                finish();
                            }
                            else{
                                Intent intent = new Intent();
                                intent.putExtra("Huom", PhyHuom);
                                intent.putExtra("HuomVal", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(PhyHQty)));
                                intent.putExtra("Luom", PhyLuom);
                                intent.putExtra("LuomVal", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(PhyLQty)));
                                intent.putExtra("AdjHuom", AdjHuom);
                                intent.putExtra("AdjHuomVal", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(AdjHQty)));
                                intent.putExtra("AdjLuom", AdjLuom);
                                intent.putExtra("AdjLuomVal", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(AdjLQty)));
                                intent.putExtra("Index", String.valueOf(index));
                                intent.putExtra("pos", String.valueOf(pos));
                                intent.putExtra("excess", excess);
                                setResult(RESULT_OK, intent);
                                finish();
                            }
                        }
                    }



            });
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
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
        try {
            batch_list.clear();

            ArrayList<BatchArrayList> model2 = InvReconfirmTempBatchTableAdapter.getAllBatchData(ItemID);
            if (model2.size() > 0) {
                for (int i = 0; i < model2.size(); i++) {
                    BatchArrayList data = new BatchArrayList();
                    data.setItemId(model2.get(i).getItemId());
                    data.setBatchNumber(model2.get(i).getBatchNumber());
                    data.setBatch_Date(model2.get(i).getBatch_Date());
                    data.setBatch_Uom(model2.get(i).getBatch_Uom());
                    data.setBatchUomId(model2.get(i).getBatchUomId());
                    data.setBatchQty(model2.get(i).getBatchQty());
                    data.setPhy_stk(model2.get(i).getPhy_stk());
                    data.setPhy_StkH(model2.get(i).getPhy_StkH());
                    data.setPhy_StkL(model2.get(i).getPhy_StkL());
                    data.setDsp_serial_id(model2.get(i).getDsp_serial_id());
                    data.setWeighingItem(weighingItem);

                    if (weighingItem.equals("Y")) {
                        if (model2.get(i).getPhy_stk().equals("0")) {
                            double batchQty = Double.parseDouble(model2.get(i).getBatchQty());
                            data.setAdjQty(String.valueOf(-batchQty));
                        } else {

                            data.setAdjQty(model2.get(i).getAdjQty());
                        }
                    } else {
                        if (model2.get(i).getPhy_stk().equals("0")) {
                            int batchQty = Integer.parseInt(model2.get(i).getBatchQty());
                            data.setAdjQty(String.valueOf(-batchQty));
                        } else {

                            data.setAdjQty(model2.get(i).getAdjQty());
                        }
                    }
                    data.setAdj_QtyH(model2.get(i).getAdj_QtyH());
                    data.setAdj_QtyL(model2.get(i).getAdj_QtyL());

                    batch_list.add(data); //saving data into arraylist
                    batchAdapter.notifyDataSetChanged(); //notify to the adapater

                }
            } else {
                ArrayList<BatchArrayList> model = InvReconfirmBatchTableAdapter.getAllBatchData(ItemID);

                for (int i = 0; i < model.size(); i++) {
                    BatchArrayList data = new BatchArrayList();
                    data.setItemId(model.get(i).getItemId());
                    data.setBatchNumber(model.get(i).getBatchNumber());
                    data.setBatch_Date(model.get(i).getBatch_Date());
                    data.setBatch_Uom(model.get(i).getBatch_Uom());
                    data.setBatchUomId(model.get(i).getBatchUomId());
                    data.setBatchQty(model.get(i).getBatchQty());
                    data.setPhy_stk(model.get(i).getPhy_stk());
                    data.setPhy_StkH(model.get(i).getPhy_StkH());
                    data.setPhy_StkL(model.get(i).getPhy_StkL());
                    data.setDsp_serial_id(model.get(i).getDsp_serial_id());
                    data.setWeighingItem(weighingItem);

                    if (weighingItem.equals("Y")) {
                        if (model.get(i).getPhy_stk().equals("0")) {
                            double batchQty = Double.parseDouble(model.get(i).getBatchQty());
                            data.setAdjQty(String.valueOf(-batchQty));
                        } else {

                            data.setAdjQty(model.get(i).getAdjQty());
                        }
                    } else {
                        if (model.get(i).getPhy_stk().equals("0")) {
                            int batchQty = Integer.parseInt(model.get(i).getBatchQty());
                            data.setAdjQty(String.valueOf(-batchQty));
                        } else {

                            data.setAdjQty(model.get(i).getAdjQty());
                        }
                    }
                    data.setAdj_QtyH(model.get(i).getAdj_QtyH());
                    data.setAdj_QtyL(model.get(i).getAdj_QtyL());

                    batch_list.add(data); //saving data into arraylist

                    ArrayList<BatchArrayList> model3 = InvReconfirmBatchTableAdapter.getDataToInsert(ItemID);
                    InvReconfirmTempBatchTableAdapter.insertAllDetailsData(model3);

                    batchAdapter.notifyDataSetChanged(); //notify to the adapater

                }
            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }

    private void initItemsRecylerView() {

        try {
            rvItems = findViewById(R.id.rv_items);
            setCustomerLayoutManager();
            batchAdapter = new InvReconfirmationBatchNewAdapter(this, batch_list,ItemID,weighingItem);
            rvItems.setAdapter(batchAdapter);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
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
    @Override
    public void BatchData() {
        try {
            batchAdapter.notifyDataSetChanged();
            getItemData();
            if (weighingItem.equals("Y")) {
                updateTotalDecimal();
            } else {
                updateTotal();
            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void updateTotal() {
        try {

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemID));

            int total = 0;
            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Integer.parseInt(batch_list.get(i).getPhy_stk());
            }


            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total));
            int higheruomqty = Integer.parseInt(returnArrayH[1]);
            PhyHQty = (String.valueOf(higheruomqty));
            PhyHuom = (returnArrayH[0]);


            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
            int hloweruomqty = Integer.parseInt(returnArrayL[1]);
            PhyLQty = (String.valueOf(hloweruomqty));
            PhyLuom = (returnArrayL[0]);

            if (higheruomqty > 0) {
                tvHUom.setVisibility(View.VISIBLE);
                tvTotal.setVisibility(View.VISIBLE);
            }
            tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyHuom));
            tvTotal.setText(String.valueOf(PhyHQty));


            if (hloweruomqty > 0) {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomVal.setVisibility(View.VISIBLE);
            }
            if (!PhyLQty.equals("0")) {
                tvLUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyLuom));
                tvLUomVal.setText(String.valueOf(PhyLQty));
            } else {
                tvLUom.setVisibility(View.GONE);
                tvLUomVal.setVisibility(View.GONE);
            }

            int adjtotal = 0;
            for (int i = 0; i < batch_list.size(); i++) {
                adjtotal = adjtotal + Integer.parseInt(batch_list.get(i).getAdjQty());
            }
            String[] returnArrayHadj = getQtyDistribution(uomList, String.valueOf(adjtotal));
            int higheruomqtyAdj = Integer.parseInt(returnArrayHadj[1]);
            AdjHQty = (String.valueOf(higheruomqtyAdj));
            AdjHuom = (returnArrayHadj[0]);

            String[] returnArrayLadj = getLQtyDistribution(uomList, returnArrayHadj[2]);
            int hloweruomqtyAdj = Integer.parseInt(returnArrayLadj[1]);
            AdjLQty = (String.valueOf(hloweruomqtyAdj));
            AdjLuom = (returnArrayLadj[0]);
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void updateTotalDecimal() {
        try {
            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemID));

            double total = 0.0;
            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Double.parseDouble(batch_list.get(i).getPhy_stk());
            }


            String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(total));
            Double higheruomqty = Double.parseDouble(returnArrayH[1]);
            PhyHQty = (String.valueOf(higheruomqty));
            PhyHuom = (returnArrayH[0]);


            String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
            Double hloweruomqty = Double.parseDouble(returnArrayL[1]);
            PhyLQty = (String.valueOf(hloweruomqty));
            PhyLuom = (returnArrayL[0]);

            if (higheruomqty > 0) {
                tvHUom.setVisibility(View.VISIBLE);
                tvTotal.setVisibility(View.VISIBLE);
            }
            tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyHuom));
//            tvTotal.setText(String.valueOf(PhyHQty));
            tvTotal.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f",Double.parseDouble(PhyHQty)));



            if (hloweruomqty > 0) {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomVal.setVisibility(View.VISIBLE);
            }
            if (!PhyLQty.equals("0")) {
                tvLUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyLuom));
                tvLUomVal.setText(String.valueOf(PhyLQty));
            } else {
                tvLUom.setVisibility(View.GONE);
                tvLUomVal.setVisibility(View.GONE);
            }

            Double adjtotal = 0.0;
            for (int i = 0; i < batch_list.size(); i++) {
                adjtotal = adjtotal + Double.parseDouble(batch_list.get(i).getAdjQty());
            }
            String[] returnArrayHadj = getQtyDistributionDb(uomList, String.valueOf(adjtotal));
            Double higheruomqtyAdj = Double.parseDouble(returnArrayHadj[1]);
            AdjHQty = (String.valueOf(higheruomqtyAdj));
            AdjHuom = (returnArrayHadj[0]);

            String[] returnArrayLadj = getLQtyDistributionDb(uomList, returnArrayHadj[2]);
            Double hloweruomqtyAdj = Double.parseDouble(returnArrayLadj[1]);
            AdjLQty = (String.valueOf(hloweruomqtyAdj));
            AdjLuom = (returnArrayLadj[0]);
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void reasonconfirm(String selectedId) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("cancel")) {
            String catId = RouteItemsTableAdapter.getCatIdByPrdId(ItemID);
            String SubCatId = RouteItemsTableAdapter.getSubCatIdByPrdId(ItemID);

            String excessHQty;
            String excessLQty;
            if(weighingItem.equals("N")){
                excessHQty = String.valueOf(-Integer.parseInt(currHQty));
                excessLQty = String.valueOf(-Integer.parseInt(currLQty));
            }else{
                excessHQty = String.valueOf(-Double.parseDouble(currHQty));
                excessLQty = String.valueOf(-Double.parseDouble(currLQty));
            }
            InvReconfirmationNewItemAdapter.updateQtyByReconfirmatnDb(ItemID, PhyHuom, PhyLuom, String.valueOf(PhyHQty), String.valueOf(PhyLQty), currHUom, currLUom, excessHQty,excessLQty, catId, SubCatId, spec, excess,weighingItem);
            finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {

                    }
                }
            }
        }

        return returnArray;
    }
    private String[] getQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Double.parseDouble(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {

                    }
                }
            }
        }

        return returnArray;
    }
    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {

                    }
                }
            }
        }

        return returnArray;
    }
    private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Double.parseDouble(totalQty) != 0) {
            Double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Double.parseDouble(uomList.get(i).getUpc()) == 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {

                    }
                }
            }
        }

        return returnArray;
    }
}