package com.product.sfa.inventory.inventoryreconfirmation.serial;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.serialListener;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmBatchTableAdapter;

import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmTempBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationNewItemAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempScheduledReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class InvReconfirmationSerialActivity extends AppCompatActivity  implements  CustomAlertDialog.OnAlertButtonClickListeners, serialListener {
    View inventView;
    RelativeLayout rl1, rlReason, rlAddSerial,rlCheck;
    ImageView ivReason,iv_un_checked;
    TextView tvTitle, tvNodata, tvTotal, tvHUomName, tvHUomQty, tvLowerUomName, tvLuomQty, tvSysQtyHeading, tvAdjQtyHeading;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private ArrayList<BatchArrayList> batch_list2 = new ArrayList<>();
    private InvReconfirmationSerialAdapter serialAdapter;
    Button btDone;
    String ItemID, ItemCode, ItemName, currHQty, currLQty, currHUom, currLUom, phyHQty, phyLQty, phyHUom, phyLUom, descHQty, descLQty, descHUom, descLUom, index, pos, NewlyAdded;
    TextView tvHUom, tvLUom, tvLUomVal, tvItemCode, tvItemName, tvItemDesc, tvType, tvLocation;
    LinearLayout llPromotionType, llQtySection;
    RecyclerView rvItems;
    String Checked="N",PhyStock="";

    String spec, excess, uomId;
    public ProgressBar progressBar;

    int totalQty = 0, totalQtyLower = 0, AlltotalQty = 0;
    String PhyHuom = "", PhyLuom = "", PhyHQty = "", PhyLQty = "";
    String AdjHuom = "", AdjLuom = "", AdjHQty = "", AdjLQty = "";
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inv_reconfirmation_serial);
        TempSerialAdjustTableAdapter.init(this);
        InvReconfirmBatchTableAdapter.init(this);
        TempSerialAdjustTableAdapter.deleteDetail();
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        listner();
        ArrayList<BatchArrayList> model = InvReconfirmBatchTableAdapter.getAllBatchDataNewUncheckedData(ItemID, "S");
        TempSerialAdjustTableAdapter.insertAllBatchDataUpdatedInvReconfirm(model);
//        if (TempSerialAdjustTableAdapter.getCountItem(ItemID)<=0){
//        ArrayList<BatchArrayList> model = InvReconfirmBatchTableAdapter.getAllBatchData(ItemID);
//           // TempSerialAdjustTableAdapter.insertAllBatchDataUpdatedInvReconfirm(model);
//            TempSerialAdjustTableAdapter.insertAllBatchDataUpdatedInventoryNew(model,"N");
//
//        }


//        ArrayList<BatchArrayList> model2 = InvReconfirmBatchTableAdapter.getAllBatchData(ItemID);
//        InvReconfirmTempBatchTableAdapter.insertAllDetailsDataTemp(model2);

        rvItems.scrollToPosition(0);
        getRequestHeaderDataPagination(1, "normal");
//        getItemData();
        updateTotal();
//        checkedCount();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }





    private void getRequestHeaderDataPagination(int count, String type) {
        try{
        if (type.equals("normal")) {
            batch_list.clear();
        }
//        batch_list.clear();
//        ArrayList<BatchArrayList> model2 = InvReconfirmTempBatchTableAdapter.getAllBatchData(ItemID);
//        if(model2.size()>0) {
//            for (int i = 0; i < model2.size(); i++) {
//                BatchArrayList data = new BatchArrayList();
//                data.setBatchNumber(model2.get(i).getBatchNumber());
//                data.setBatch_Date(model2.get(i).getBatch_Date());
//                data.setBatch_Uom(model2.get(i).getBatch_Uom());
//                data.setBatchUomId(model2.get(i).getBatchUomId());
//                data.setBatchQty(model2.get(i).getBatchQty());
//                data.setPhy_stk(model2.get(i).getPhy_stk());
//                data.setPhy_StkH(model2.get(i).getPhy_StkH());
//                data.setPhy_StkL(model2.get(i).getPhy_StkL());
//                data.setIsChecked(model2.get(i).getIsChecked());
//                data.setSpec(model2.get(i).getSpec());
//
//                if (model2.get(i).getPhy_stk().equals("0")) {
//                    int batchQty = Integer.parseInt(model2.get(i).getBatchQty());
//                    data.setAdjQty(String.valueOf(-batchQty));
//                } else {
//
//                    data.setAdjQty(model2.get(i).getAdjQty());
//                }
//                data.setAdj_QtyH(model2.get(i).getAdj_QtyH());
//                data.setAdj_QtyL(model2.get(i).getAdj_QtyL());
////            if(model.get(i).getIsChecked().equals("Y"))
////            {
////                TempSerialAdjustTableAdapter.insertAllBatchData(ItemID,model.get(i).getBatchNumber());
//////                TempSerialAdjustTableAdapter.insertAllBatchData(ItemID,model.get(i).getBatchNumber(),model.get(i).getDspSerialId());
////            }
//                batch_list.add(data);
//            }
//        }
//        else {
            ArrayList<BatchArrayList> model = InvReconfirmBatchTableAdapter.getAllBatchDataPagination(ItemID, count);
            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatchNumber(model.get(i).getBatchNumber());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatch_Uom(model.get(i).getBatch_Uom());
                data.setBatchUomId(model.get(i).getBatchUomId());
                data.setBatchQty(model.get(i).getBatchQty());
                data.setPhy_stk(model.get(i).getPhy_stk());
                data.setPhy_StkH(model.get(i).getPhy_StkH());
                data.setPhy_StkL(model.get(i).getPhy_StkL());
                data.setIsChecked(model.get(i).getIsChecked());
                data.setSpec(model.get(i).getSpec());
                data.setItemId(model.get(i).getItemId());

                if (model.get(i).getPhy_stk().equals("0")) {
                    int batchQty = Integer.parseInt(model.get(i).getBatchQty());
                    data.setAdjQty(String.valueOf(-batchQty));
                } else {

                    data.setAdjQty(model.get(i).getAdjQty());
                }
                data.setAdj_QtyH(model.get(i).getAdj_QtyH());
                data.setAdj_QtyL(model.get(i).getAdj_QtyL());
//            if(model.get(i).getIsChecked().equals("Y"))
//            {
//                TempSerialAdjustTableAdapter.insertAllBatchData(ItemID,model.get(i).getBatchNumber());
////                TempSerialAdjustTableAdapter.insertAllBatchData(ItemID,model.get(i).getBatchNumber(),model.get(i).getDspSerialId());
//            }
                batch_list.add(data); //saving data into arraylist
            }

//        }
        serialAdapter.notifyDataSetChanged();

        checkedCount();
        updateTotal();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }



    private void getReqHeaderDataAfterAddSerial(int count, String type) {
        if (type.equals("normal")) {
            batch_list.clear();
        }

        ArrayList<BatchArrayList> model = InvReconfirmBatchTableAdapter.getAllSerialDataAfterAdd(ItemID, count);
        for (int i = 0; i < model.size(); i++) {
            BatchArrayList data = new BatchArrayList();
            data.setBatchNumber(model.get(i).getBatchNumber());
            data.setBatch_Date(model.get(i).getBatch_Date());
            data.setBatch_Uom(model.get(i).getBatch_Uom());
            data.setBatchUomId(model.get(i).getBatchUomId());
            data.setBatchQty(model.get(i).getBatchQty());
            data.setPhy_stk(model.get(i).getPhy_stk());
            data.setPhy_StkH(model.get(i).getPhy_StkH());
            data.setPhy_StkL(model.get(i).getPhy_StkL());
            data.setIsChecked(model.get(i).getIsChecked());
            data.setSpec(model.get(i).getSpec());
            data.setItemId(model.get(i).getItemId());

            if (model.get(i).getPhy_stk().equals("0")) {
                int batchQty = Integer.parseInt(model.get(i).getBatchQty());
                data.setAdjQty(String.valueOf(-batchQty));
            } else {

                data.setAdjQty(model.get(i).getAdjQty());
            }
            data.setAdj_QtyH(model.get(i).getAdj_QtyH());
            data.setAdj_QtyL(model.get(i).getAdj_QtyL());
//            if(model.get(i).getIsChecked().equals("Y"))
//            {
//                TempSerialAdjustTableAdapter.insertAllBatchData(ItemID,model.get(i).getBatchNumber());
////                TempSerialAdjustTableAdapter.insertAllBatchData(ItemID,model.get(i).getBatchNumber(),model.get(i).getDspSerialId());
//            }
            batch_list.add(data); //saving data into arraylist
        }

//        }
        serialAdapter.notifyDataSetChanged();

        checkedCount();
        updateTotal();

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

        }
        else {
            throw new RuntimeException("No ItemCode has been send via intent");
        }
    }

    @Override
    public void onBackPressed() {
        finish();
        TempSerialAdjustTableAdapter.deleteDetail();
        InvReconfirmTempBatchTableAdapter.deleteTempTable();
        InvReconfirmBatchTableAdapter.deleteTempSerialDataTable(ItemID);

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
            llQtySection = findViewById(R.id.ll_qty_section);
            rlReason = findViewById(R.id.rl_reason);
            ivReason = findViewById(R.id.iv_reason);
            rlAddSerial = findViewById(R.id.rl_add_batch);
            tvSysQtyHeading = findViewById(R.id.sys_qty);
            rlCheck = findViewById(R.id.rlCheck);
            iv_un_checked = findViewById(R.id.iv_un_checked);
            progressBar = new ProgressBar(this);

        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }

    private void initValuesToViews(){
        try {

            tvTitle.setText(getResources().getString(R.string.inv_reconfirmation_item_detail));
            tvItemName.setText(ItemName);
            tvItemCode.setText(ItemCode);

            int i=0;
            i= StockTableAdapter.IsItemExits(ItemID);



            if (LoginSharedPref.getIsSystemStkEnable().equals("Y")) {

//                totalQty = Integer.parseInt(currHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currHUom));
//                totalQtyLower = Integer.parseInt(currLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currLUom));
                String hQty = currHQty != null ? currHQty : "0";
                String lQty = currLQty != null ? currLQty : "0";
                if (currHUom == null) {
                    currHUom = RouteItemsTableAdapter.getBaseUom(ItemID);
                }
                if (currLUom == null) {
                    currLUom = RouteItemsTableAdapter.getBaseUom(ItemID);
                }

                String hUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currHUom);
                String lUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currLUom);

                hUomUpc = hUomUpc != null ? hUomUpc : "1"; // Default to 1 if null
                lUomUpc = lUomUpc != null ? lUomUpc : "1"; // Default to 1 if null

                totalQty = Integer.parseInt(hQty) * Integer.parseInt(hUomUpc);
                totalQtyLower = Integer.parseInt(lQty) * Integer.parseInt(lUomUpc);

                if(i>0) {
                    llQtySection.setVisibility(View.VISIBLE);
                    uomId = RouteItemsTableAdapter.getBaseUom(ItemID);
                    if (Integer.parseInt(currHQty) > 0) {

                        tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currHQty) + " - " + currHQty);

                        if (currHUom.equals(uomId)) {

                            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currHUom) + " - " + currHQty);
                        } else {

                            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currHUom) + " - " + currHQty);
                            tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + currHQty + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId)+" )" );

                        }
                    }

                   AlltotalQty=totalQtyLower+totalQty;
                    if (currLQty.equals("0"))
                    {
                        tvLowerUomName.setVisibility(View.GONE);
                        tvLuomQty.setVisibility(View.GONE);
                    }
                    if (Integer.parseInt(currLQty) > 0) {

                        tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currLUom) + " - " + currLQty);

                        if (currHUom.equals(uomId)) {

                            tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currLUom) + " - " + currLQty);
                        } else {

                            tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currLUom) + " - " + currLQty);
                            tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + currLQty + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");

                        }
                    }
                }
                else{
                    llQtySection.setVisibility(View.GONE);
                }


            }


        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }

    }
    private void listner(){
        try {
            rl1.setOnClickListener(view -> {
                TempSerialAdjustTableAdapter.deleteDetail();
                InvReconfirmTempBatchTableAdapter.deleteTempTable();
                InvReconfirmBatchTableAdapter.deleteTempSerialDataTable(ItemID);

                finish();
            });

            rlAddSerial.setOnClickListener(view -> {

                InvAddSerialFragment StockAddBatchFragment = new InvAddSerialFragment();
                Bundle bundle = new Bundle();
                bundle.putString("itemId", ItemID);
                bundle.putString("prdCode", ItemCode);
                bundle.putString("index", index);

                StockAddBatchFragment.setArguments(bundle);
                StockAddBatchFragment.show(getSupportFragmentManager(), "AddBatchFragment");

            });

            btDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (!(isFinishing()) && !progressBar.isShowing()) {
                        progressBar.setCancelable(false);
                        progressBar.show();
                    }
                    new Handler().postDelayed(() -> {
                        try {

                    batch_list2.clear();
                    batch_list2=TempSerialAdjustTableAdapter.getAllBatchDataInvReconfirm(ItemID);

                            Checked = "N";
                            InvReconfirmBatchTableAdapter.UpdateCheckedStatus(ItemID, "S", Checked);
                            InvReconfirmBatchTableAdapter.UpdateADDSerialStatus(ItemID);
                    if (LoginSharedPref.getIsSystemStkEnable().equals("N")&&PhyHQty.equals("0"))
                        AdjHQty= "-1";

//                    for (int i = 0; i < batch_list.size(); i++) {
//                        InvReconfirmBatchTableAdapter.update_Total_qty(ItemID, batch_list.get(i).getBatchNumber(), String.valueOf(PhyHQty), String.valueOf(PhyLQty), String.valueOf(AdjHQty), String.valueOf(AdjLQty), batch_list.get(i).getPhy_stk(), batch_list.get(i).getAdjQty(), PhyHuom, PhyLuom, AdjHuom, AdjLuom, spec, batch_list.get(i).getIsChecked());
//                    }
                    for (int i = 0; i < batch_list2.size(); i++) {
                       // InvReconfirmBatchTableAdapter.update_Total_qty(ItemID, batch_list2.get(i).getBatchNumber(), String.valueOf(PhyHQty), String.valueOf(PhyLQty), String.valueOf(AdjHQty), String.valueOf(AdjLQty), batch_list2.get(i).getLiQty(), batch_list2.get(i).getAdjQty(), PhyHuom, PhyLuom, AdjHuom, AdjLuom, spec, "Y");
                        InvReconfirmBatchTableAdapter.update_Total_qtySerial(ItemID, batch_list2.get(i).getBatchNumber(), String.valueOf(PhyHQty), String.valueOf(PhyLQty), String.valueOf(AdjHQty), String.valueOf(AdjLQty), batch_list2.get(i).getLiQty(), batch_list2.get(i).getAdjQty(), PhyHuom, PhyLuom, AdjHuom, AdjLuom, spec, batch_list2.get(i).getIsChecked(),"N");
                    }


                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                        progressBar.dismiss();
                    }

                        String catId = RouteItemsTableAdapter.getCatIdByPrdId(ItemID);
                        String SubCatId = RouteItemsTableAdapter.getSubCatIdByPrdId(ItemID);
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
//                            int tranOutqty = (Integer.parseInt(descHQty) *
//                                    Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, AdjHuom))) +
//                                    (Integer.parseInt(descLQty) *
//                                            Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID,AdjLuom)));
//                            int phyQty = (Integer.parseInt(PhyHQty) *
//                                    Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, PhyHuom))) +
//                                    (Integer.parseInt(PhyLQty) *
//                                            Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, PhyLuom)));
                        InvReconfirmationNewItemAdapter.updateQtyByReconfirmatnDb(ItemID, PhyHuom, PhyLuom, String.valueOf(PhyHQty), String.valueOf(PhyLQty), AdjHuom, AdjLuom, String.valueOf(AdjHQty), String.valueOf(AdjLQty), catId, SubCatId, spec,excess,"N");
                        InvReconfirmTempBatchTableAdapter.deleteTempTable();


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


                        } finally {
                            // Hide ProgressBar after execution
                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        }

                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }, 500); // Optional delay

                }

            });


            rlCheck.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        if (!isFinishing() && !progressBar.isShowing()) {
                            progressBar.setCancelable(false);
                            progressBar.show();
                        }

                        new Handler().postDelayed(() -> {
                            try {
                                if (Checked.equals("N")) {
                                    // Update Checked to "Y"
                                    Checked = "Y";
                                    PhyStock="1";
                                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.selected));
//                                    InvReconfirmBatchTableAdapter.UpdateCheckedStatusAll(ItemID, Checked,PhyStock);
//                                    InvReconfirmTempBatchTableAdapter.UpdateCheckedStatusAll(ItemID, Checked,PhyStock);
//                                    TempSerialAdjustTableAdapter.deleteDetail();
//                                    ArrayList<BatchArrayList> model1 = InvReconfirmBatchTableAdapter.getAllBatchData(ItemID);
////                                    ArrayList<BatchArrayList> model1 = InvReconfirmTempBatchTableAdapter.getAllBatchData(ItemID);
//                                    TempSerialAdjustTableAdapter.insertAllBatchDataUpdatedInventory(model1);
                                    TempSerialAdjustTableAdapter.deleteDetail();
                                    ArrayList<BatchArrayList> model1 = InvReconfirmBatchTableAdapter.getAllBatchData(ItemID);
//                                    ArrayList<BatchArrayList> model1 = InvReconfirmTempBatchTableAdapter.getAllBatchData(ItemID);
                                   // TempSerialAdjustTableAdapter.insertAllBatchDataUpdatedInventory(model1);
                                    TempSerialAdjustTableAdapter.insertAllBatchDataUpdatedInventoryNew(model1,Checked);

//                                    ArrayList<BatchArrayList> model1 = LoadInBatchTableAdapter.getAllBatchDataNewUnchecked(itemId, dspId,"S");
//                                    TempSerialAdjustTableAdapter.insertAllBatchDataUpdatedNew(model1,Checked);
//                                    for (int i = 0; i < serial_batch_List.size(); i++) {
//                                        BatchArrayList model = serial_batch_List.get(i);
//                                        model.setChecked("N");
//                                    }
//                                    serial_batch_List.forEach(model -> model.setChecked("N"));
//                                    serial_batch_Adapter.notifyDataSetChanged();
                                    getRequestHeaderDataPagination(1,"normal");

//                                    for (BatchArrayList model : batch_list) {
//                                        model.setIsChecked("Y");
////                                        model.setLiQty("1");
////                                        model.setPhy_stk("1");
//                                    }
                                } else {
                                    // Update Checked to "N"
                                    Checked = "N";
                                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
//                                    InvReconfirmBatchTableAdapter.UpdateCheckedStatusAll(ItemID, Checked,PhyStock);
//                                    InvReconfirmTempBatchTableAdapter.UpdateCheckedStatusAll(ItemID, Checked,PhyStock);
                                  //  TempSerialAdjustTableAdapter.deleteDetail();

//                                    for (BatchArrayList model : batch_list) {
//                                        model.setIsChecked("N");
//                                    }

                                    TempSerialAdjustTableAdapter.deleteDetail();
                                    ArrayList<BatchArrayList> model1 = InvReconfirmBatchTableAdapter.getAllBatchData(ItemID);
//                                    ArrayList<BatchArrayList> model1 = InvReconfirmTempBatchTableAdapter.getAllBatchData(ItemID);
                                    // TempSerialAdjustTableAdapter.insertAllBatchDataUpdatedInventory(model1);
                                    TempSerialAdjustTableAdapter.insertAllBatchDataUpdatedInventoryNew(model1,Checked);
                                    getRequestHeaderDataPagination(1,"normal");

                                }

                                // Notify adapters and update UI
                                serialAdapter.notifyDataSetChanged();
                                checkedCount();
                                updateTotal();
                            } finally {
                                // Hide ProgressBar after execution
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                            }
                        }, 500); // Optional delay
                    } catch (Exception e) {
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                    }
                }
            });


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

                            getRequestHeaderDataPagination( i, "scroll");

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
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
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



    private void initItemsRecylerView() {

        try {
            rvItems = findViewById(R.id.rv_items);
//            setCustomerLayoutManager();
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvItems.setLayoutManager(layoutManager);
            serialAdapter = new InvReconfirmationSerialAdapter(this, batch_list,ItemID);
            rvItems.setAdapter(serialAdapter);
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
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
    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        int total = Integer.parseInt(totalQty);

        if (total == 0) {
            return returnArray; // If no quantity, return default values
        }

        boolean isNegative = total < 0;
        total = Math.abs(total); // Convert to positive for calculation

        for (SpinnerDataModelUOM uom : uomList) {
            int upc = Integer.parseInt(uom.getUpc());
            if (total / upc != 0) {
                returnArray[0] = uom.getUomID();
                returnArray[3] = uom.getUomName();
                returnArray[1] = String.valueOf(total / upc);
                returnArray[2] = String.valueOf(total % upc);
                break;
            }
        }

        // Convert back to negative if needed
        if (isNegative) {
            returnArray[1] = "-" + returnArray[1];
            returnArray[2] = "-" + returnArray[2];
        }

        return returnArray;
    }


    //    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
//        String[] returnArray = {"0", "0", "0", "0"};
//        if (Integer.parseInt(totalQty) != 0) {
//            int total = Integer.parseInt(totalQty);
//            boolean isNegative = total < 0;
//            total = Math.abs(total); // Convert to positive for calculation
//            for (int i = 0; i < uomList.size(); i++) {
//                if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
//                    returnArray[0] = uomList.get(i).getUomID();
//                    returnArray[3] = uomList.get(i).getUomName();
//                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
//                    break;
//                } else {
//                    if (total == 0) {
//
//                    }
//                }
//            }
//            // Convert back to negative if needed
//            if (isNegative) {
//                returnArray[1] = "-" + returnArray[1];
//                returnArray[2] = "-" + returnArray[2];
//            }
//
//        }
//
//        return returnArray;
//    }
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

    public void updateTotal() {
        try{
        int totalFinal = TempSerialAdjustTableAdapter.getCountNewChecked(ItemID);
        int totalQtySum = totalQty + totalQtyLower;
        int adj; // Adjustment calculation

        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemID));

        // Calculate physical quantity in UOM
        String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalFinal));
        int higheruomqty = Integer.parseInt(returnArrayH[1]);
        PhyHQty = String.valueOf(higheruomqty);
        PhyHuom = returnArrayH[0];

        String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
        int hloweruomqty = Integer.parseInt(returnArrayL[1]);
        PhyLQty = String.valueOf(hloweruomqty);
        PhyLuom = returnArrayL[0];

        // Update UI visibility for higher UOM
        if (higheruomqty > 0) {
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
        }
        tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyHuom) + " : ");
        tvTotal.setText(PhyHQty);

        // Update UI visibility for lower UOM
        if (hloweruomqty > 0) {
            tvLUom.setVisibility(View.VISIBLE);
            tvLUomVal.setVisibility(View.VISIBLE);
        }
        if (!PhyLQty.equals("0")) {
            tvLUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyLuom) + " : ");
            tvLUomVal.setText(PhyLQty);
        } else {
            tvLUom.setVisibility(View.GONE);
            tvLUomVal.setVisibility(View.GONE);
        }

        // ✅ **Corrected Adjustment Calculation**
        if (totalFinal == 0) {
            // If no serial is selected, remove ALL cartons and pieces
            adj = -totalQtySum;
        } else {
//            adj = totalQtySum - totalFinal;
            adj = totalFinal - totalQtySum;
        }

        // Convert Adjustment quantity to UOM
        String[] returnArrayHadj = getQtyDistribution(uomList, String.valueOf(adj));
        int higheruomqtyAdj = Integer.parseInt(returnArrayHadj[1]);
        AdjHQty = String.valueOf(higheruomqtyAdj);
        AdjHuom = returnArrayHadj[0];

        String[] returnArrayLadj = getLQtyDistribution(uomList, returnArrayHadj[2]);
        int hloweruomqtyAdj = Integer.parseInt(returnArrayLadj[1]);
        AdjLQty = String.valueOf(hloweruomqtyAdj);
        AdjLuom = returnArrayLadj[0];

        // Debug Log
        Log.d("Adj Calculation", "AdjHQty: " + AdjHQty + ", AdjLQty: " + AdjLQty);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }




//    public void updateTotal() {
//
//
//
//        int totalFinal= TempSerialAdjustTableAdapter.getCountNewChecked(ItemID);
//        Integer adj = (totalQty+totalQtyLower)-totalFinal;
//        Integer totalAdj = adj;
//
//        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemID));
//
//
//        String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalFinal));
//        int higheruomqty = Integer.parseInt(returnArrayH[1]);
//        PhyHQty = (String.valueOf(higheruomqty));
//        PhyHuom = (returnArrayH[0]);
//
//
//        String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//        int hloweruomqty = Integer.parseInt(returnArrayL[1]);
//        PhyLQty = (String.valueOf(hloweruomqty));
//        PhyLuom = (returnArrayL[0]);
//
//        if(higheruomqty>0){
//            tvHUom.setVisibility(View.VISIBLE);
//            tvTotal.setVisibility(View.VISIBLE);
//        }
//        tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyHuom) + " : ");
//        tvTotal.setText(String.valueOf(PhyHQty));
//
//
//        if(hloweruomqty>0){
//            tvLUom.setVisibility(View.VISIBLE);
//            tvLUomVal.setVisibility(View.VISIBLE);
//        }
//        if(!PhyLQty.equals("0")) {
//            tvLUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyLuom) + " : ");
//            tvLUomVal.setText(String.valueOf(PhyLQty));
//        }
//        else{
//            tvLUom.setVisibility(View.GONE);
//            tvLUomVal.setVisibility(View.GONE);
//        }
//
//        int adjtotal=0;
//
//        adjtotal=AlltotalQty-totalFinal;
//        if(AlltotalQty>totalFinal) {
//            adjtotal = -adjtotal;
//        }
//        else
//            adjtotal=adjtotal;
//
//        String[] returnArrayHadj = getQtyDistribution(uomList, String.valueOf(adjtotal));
//        int higheruomqtyAdj = Integer.parseInt(returnArrayHadj[1]);
//        AdjHQty = (String.valueOf(higheruomqtyAdj));
//        AdjHuom = (returnArrayHadj[0]);
//
//
//        String[] returnArrayLadj = getLQtyDistribution(uomList, returnArrayHadj[2]);
//        int hloweruomqtyAdj = Integer.parseInt(returnArrayLadj[1]);
//        AdjLQty = (String.valueOf(hloweruomqtyAdj));
//        AdjLuom = (returnArrayLadj[0]);
//
//
//    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("cancel")) {
            finish();
        }

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void SelectionChanged(int pos, int val) {
        try {
        if (val == -1) {
            batch_list.get(pos).setIsChecked("N");
            TempSerialAdjustTableAdapter.deleteDetaildata(ItemID,batch_list.get(pos).getBatchNumber());


        } else {
            batch_list.get(pos).setIsChecked("Y");
            TempSerialAdjustTableAdapter.insertAllSerialDataInvReconfirm(ItemID,batch_list.get(pos).getBatchNumber(),spec,batch_list.get(pos).getIsChecked(),batch_list.get(pos).getDspSerialId());

//            TempSerialAdjustTableAdapter.deleteDetaildata(batch_list.get(pos).getItemId(),batch_list.get(pos).getBatch_Code(),batch_list.get(pos).getDspSerialId());

        }
        serialAdapter.notifyItemChanged(pos);

        checkedCount();
        updateTotal();
        serialAdapter.notifyItemChanged(pos);
    }

    catch (Exception e){
        showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
    }


    }

    @Override
    public void SerialData() {
        serialAdapter.notifyDataSetChanged();
//        getItemData();
        getReqHeaderDataAfterAddSerial(1, "normal");
        updateTotal();


    }

    private void checkedCount() {
        try{
            ArrayList<BatchArrayList> list = InvReconfirmBatchTableAdapter.getAllBatchData(ItemID);
//            ArrayList<BatchArrayList> list = InvReconfirmTempBatchTableAdapter.getAllBatchData(ItemID);
            int Count = (list.size());
            int CheckCount= TempSerialAdjustTableAdapter.getCountNewChecked(ItemID);// count of items which Checked Status =Y


            if (Count == CheckCount) {
                Checked = "Y";
                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));

            } else {
                Checked = "N";
                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }



    }

}