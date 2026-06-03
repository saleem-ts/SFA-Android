package com.product.sfa.inventory.inventoryreconfirmation.inventoryreconnew;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.serialListener;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmBatchTableAdapter;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmTempBatchTableAdapter;
import com.product.sfa.inventory.inventoryreconfirmation.serial.InvAddSerialFragment;
import com.product.sfa.inventory.inventoryreconfirmation.serial.InvReconfirmationSerialAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationNewItemAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Random;

public class InvReconfirmationSerialNewActivity extends AppCompatActivity implements  CustomAlertDialog.OnAlertButtonClickListeners, serialListener {
    View inventView,serialHeader,serialFooter;
    RelativeLayout rl1, rlReason;
    LinearLayout rlCheck,rlAddSerial;
    ImageView ivReason,iv_un_checked;
    TextView tvTitle, tvNodata, tvTotal, tvHUomName, tvHUomQty, tvLowerUomName, tvLuomQty, tvUnChecked,tvTotalLabel,tvSysQtyHeading, tvAdjQtyHeading;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private ArrayList<BatchArrayList> batch_list2 = new ArrayList<>();
    private InvReconfirmationSerialNewAdapter serialAdapter;
    Button btDone;
    String ItemID, ItemCode, ItemName, currHQty, currLQty, currHUom, currLUom, phyHQty, phyLQty, phyHUom, phyLUom, descHQty, descLQty, descHUom, descLUom, index, pos, NewlyAdded;
    TextView tvHUom, tvLUom, tvLUomVal, tvItemCode, tvItemName, tvItemDesc, tvType, tvLocation;
    RelativeLayout llPromotionType, llQtySection;
    LinearLayout ll_lower_uom_total,ll_lower_uom,ll_left_qty,ll_right_qty;
    ImageView ivDivider;
    RecyclerView rvItems;
    EditText etSerialNo;
    String Checked="N",PhyStock="";

    String spec, excess, uomId,NonVanStk;
    public ProgressBar progressBar;

    int totalQty = 0, totalQtyLower = 0, AlltotalQty = 0;
    String PhyHuom = "", PhyLuom = "", PhyHQty = "", PhyLQty = "";
    String AdjHuom = "", AdjLuom = "", AdjHQty = "", AdjLQty = "";
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    View view_unselected;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_inv_reconfirmation_serial_new);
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
            rvItems.scrollToPosition(0);
            getRequestHeaderDataPagination(1, "normal");
            updateTotal();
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
                batch_list.add(data); //saving data into arraylist
            }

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
            NonVanStk = (getIntent().getStringExtra("NonVanStk"));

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
            serialHeader = findViewById(R.id.batch_selection);
            serialFooter = findViewById(R.id.footerLayout);

            tvNodata = findViewById(R.id.tv_nodata);
            etSerialNo = findViewById(R.id.et_Enter_Batch_Number);
            rlAddSerial = findViewById(R.id.rl_add_serial);
            tvTotal = serialFooter.findViewById(R.id.tvSelHQty);
            tvHUom = serialFooter.findViewById(R.id.tv_total_load_qty_Uom);
            tvLUom = serialFooter.findViewById(R.id.tvLuom);
            tvLUomVal = serialFooter.findViewById(R.id.tvSelLQty);
            btDone = serialFooter.findViewById(R.id.btn_done_loadin_batch);
            tvTotalLabel = serialFooter.findViewById(R.id.tvTotalLabel);
            tvItemCode = serialHeader.findViewById(R.id.tv_item_code_loadin_details_batch);
            tvItemName = serialHeader.findViewById(R.id.tv_item_name_load_in_details_adapter);
            tvHUomName = serialHeader.findViewById(R.id.tv_higher_uom_qty_name_serial);
            tvLowerUomName = serialHeader.findViewById(R.id.tv_lower_uom_qty_name_serial);
            ivDivider = serialHeader.findViewById(R.id.divider);
            ll_left_qty = serialHeader.findViewById(R.id.ll_left_qty);
            ll_right_qty = serialHeader.findViewById(R.id.ll_right_qty);
            tvHUomQty = serialHeader.findViewById(R.id.tv_totalHQty);
            tvLuomQty = serialHeader.findViewById(R.id.tv_totalLQty);
            llQtySection = serialHeader.findViewById(R.id.ll_qty_section);
            rlCheck = findViewById(R.id.iv_un_checked);
            ll_lower_uom = findViewById(R.id.ll_lower_uom);
            ll_lower_uom_total = findViewById(R.id.ll_lower_uom_total);
            view_unselected = findViewById(R.id.view_unselected);
            tvUnChecked = findViewById(R.id.tv_unselected);
//            iv_un_checked = findViewById(R.id.iv_un_checked);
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
            tvTotalLabel.setText(getResources().getString(R.string.total_phy_qty_txt));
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
                    ll_lower_uom_total.setVisibility(View.VISIBLE);
                    ll_lower_uom.setVisibility(View.VISIBLE);
                    uomId = RouteItemsTableAdapter.getBaseUom(ItemID);
                    if (Integer.parseInt(currHQty) > 0) {

//                        tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currHQty) + " - " + currHQty);
                        tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currHUom) + " " +ItemsUOMTableAdapter.getSingleUomName(uomId));

                        if (currHUom.equals(uomId)) {
                            tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currHUom)+ " " +ItemsUOMTableAdapter.getSingleUomName(uomId));
//                            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currHUom) + " - " + currHQty);
                        } else {
                            tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currHUom)+ " " +ItemsUOMTableAdapter.getSingleUomName(uomId));
//                            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currHUom) + " - " + currHQty);
                            tvHUomQty.setText(currHQty + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));

                        }
                    }

                    AlltotalQty=totalQtyLower+totalQty;
                    if (currLQty.equals("0"))
                    {
                        ll_lower_uom_total.setVisibility(View.GONE);
                        ll_lower_uom.setVisibility(View.GONE);
                        tvLowerUomName.setVisibility(View.GONE);
                        tvLuomQty.setVisibility(View.GONE);
                    }
                    if (Integer.parseInt(currLQty) > 0) {
                        tvLowerUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                        if (currHUom.equals(uomId)) {
                            tvLowerUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                        } else {
                            tvLowerUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemID, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                            tvLuomQty.setText(currLQty + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));

                        }
                    }
                }
                else{
                    ll_lower_uom_total.setVisibility(View.GONE);
                    ll_lower_uom.setVisibility(View.GONE);
                }


            }
            else{
                ivDivider.setVisibility(View.GONE);
                ll_right_qty.setVisibility(View.GONE);
                ll_left_qty.setVisibility(View.GONE);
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
                int batchNo;
                batchNo = InvReconfirmBatchTableAdapter.IsBatchNumberExits(ItemID,etSerialNo.getText().toString());
                if(batchNo == 0) {

                    if (etSerialNo.getText().toString().equals("")) {
                        showAlertDialog(getResources().getString(R.string.alert), getString(R.string.Enter_Serial_Number), getResources().getString(R.string.ok), "", "", "");
                    }  else if (etSerialNo.getText().toString().equals("") || etSerialNo.getText().toString().equals("0")) {
                        showAlertDialog(getResources().getString(R.string.alert), getString(R.string.enter_physical_stock), getResources().getString(R.string.ok), "", "", "");
                    } else {

                        BatchArrayList list = new BatchArrayList();
                        long timestamp = System.currentTimeMillis();
                        int randomNum = new Random().nextInt(1000);
                        long uniqueNumber = timestamp * 1000 + randomNum;
                        list.setBatchNumber(etSerialNo.getText().toString());
                        list.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemID));
                        list.setPhy_stk("1");
                        list.setAdj_Qty("1");
                        list.setBatchQty("1");
                        list.setItemId(ItemID);
                        list.setDsp_serial_id(String.valueOf(uniqueNumber));
                        list.setIsChecked("Y");
                        list.setSpec("S");
                        list.setNewBatch_flag("Y");
                        list.setAdd_status("N");

                        String PhyStk=list.getPhy_stk();
                        String batchno=list.getBatchNumber();
                        String batchuom=list.getBatch_Uom();
                        String checked="Y";

                        TempSerialAdjustTableAdapter.insertAllBatchDataInvReconfirmNw(ItemID,etSerialNo.getText().toString(),"S","Y");

                        InvReconfirmBatchTableAdapter.insertStkBatchData(list);
                        getReqHeaderDataAfterAddSerial(1, "normal");
                        updateTotal();
                        etSerialNo.setText("");
                    }
                }else {
                    showAlertDialog(getString(R.string.Alert), getString(R.string.this_serial_is_already_added), getString(R.string.ok), "", "","");

                }


            });

            btDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (Double.parseDouble(PhyHQty) == 0) {

                        boolean isAnySerialSelected = false;

                        for (int i = 0; i < batch_list2.size(); i++) {
                            if ("Y".equals(batch_list2.get(i).getIsChecked())) {
                                isAnySerialSelected = true;
                                break;
                            }
                        }

                        if (!isAnySerialSelected) {
                            showAlertDialog(
                                    getResources().getString(R.string.alert),
                                    getResources().getString(R.string.there_is_no_physical_stock_added_for_the_item_do_you_want_to_continue),
                                    getResources().getString(R.string.yes),
                                    getResources().getString(R.string.no),
                                    "cancel",
                                    null
                            );
                            return;
                        }
                    }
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
                                    rlCheck.setBackground(getDrawable(R.drawable.bg_switch_container1));
                                    view_unselected.setBackground(getDrawable(R.drawable.loadin_green_completed_sl));
                                    tvUnChecked.setText(getResources().getString(R.string.Unselect_all));
//                                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.selected));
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
                                    rlCheck.setBackground(getDrawable(R.drawable.bg_switch_container1));
                                    view_unselected.setBackground(getDrawable(R.drawable.ellipsenew));
                                    tvUnChecked.setText(getResources().getString(R.string.select_all));
//                                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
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
                            recyclerView.post(() -> {
                                getRequestHeaderDataPagination(i, "scroll");
                            });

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
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvItems.setLayoutManager(layoutManager);
            serialAdapter = new InvReconfirmationSerialNewAdapter(this, batch_list,ItemID);
            rvItems.setAdapter(serialAdapter);
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }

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
            tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyHuom));
            tvTotal.setText(PhyHQty);

            // Update UI visibility for lower UOM
            if (hloweruomqty > 0) {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomVal.setVisibility(View.VISIBLE);
            }
            if (!PhyLQty.equals("0")) {
                tvLUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyLuom));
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
                rlCheck.setBackground(getDrawable(R.drawable.bg_switch_container1));
                view_unselected.setBackground(getDrawable(R.drawable.loadin_green_completed_sl));
                tvUnChecked.setText(getResources().getString(R.string.Unselect_all));
//                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));

            } else {
                Checked = "N";
                rlCheck.setBackground(getDrawable(R.drawable.bg_switch_container));
                view_unselected.setBackground(getDrawable(R.drawable.ellipsenew));
                tvUnChecked.setText(getResources().getString(R.string.select_all));
//                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }



    }
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("cancel")) {
            String catId = RouteItemsTableAdapter.getCatIdByPrdId(ItemID);
            String SubCatId = RouteItemsTableAdapter.getSubCatIdByPrdId(ItemID);

            String excessHQty;
            String excessLQty;

                excessHQty = String.valueOf(-Integer.parseInt(currHQty));
                excessLQty = String.valueOf(-Integer.parseInt(currLQty));
            InvReconfirmationNewItemAdapter.updateQtyByReconfirmatnDb(ItemID, PhyHuom, PhyLuom, String.valueOf(PhyHQty), String.valueOf(PhyLQty), currHUom, currLUom, excessHQty,excessLQty, catId, SubCatId, spec, excess,"N");
            finish();
            finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}