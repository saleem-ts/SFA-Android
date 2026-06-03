package com.product.sfa.actionhistory.salesjob.salesjobdetail;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.InvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;

public class InvoiceBatchAHActivity extends AppCompatActivity implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners  {

    View inventView;
    RelativeLayout rl1;
    ImageView ivHigherPlus,ivHigherMinus,ivLowerPlus,ivLowerMinus;
    EditText etSearch,etHigherUom,etLowerUom;
    TextView tvTitle,tvNodata,tvItemLabel,tvHigherDelQty,tvhigherSysQty,tvLowerSysQty,tvHigherSysQtyUom,tvLowerSysQtyUom,tvTotalCount,tvBatch;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private InvoiceBatchAHAdapter deliveryEditAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHDelUom,tvLDelUom,tvLDelUomVal,tvItemDesc,tvHigherUom,tvLowerUom,tvTotalCaseQty,tvTotalPieceQty;
    String ItemCode,ItemName,Type,spec,headId,ItemId,isPage,ItemDesc,retType,retInvoiceNumber,qtyAddedStatus="";
    String Index,status;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem,sysHUom,sysHUomName,sysHQty,sysLUom,sysLuomId,sysLQty,approvalStatus;
    String LowerUOMname =" ",LowerUOMnameId =" ",lineNumber,lowerUpc,higherUpc;
    int higheruomqty;
    int hloweruomqty;

    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,reasonId="";
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ",totalPiece;
    int Adjhigheruomqty;
    int Adjhloweruomqty ;

    Spinner sp_Reason;
    ArrayList<SpinnerDataModel> spReasonList = new ArrayList<>();
    RecyclerView rvItems;
    int totalCount=0;
    double totalCountDb=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            SalesBatchTableAdapter.init(this);
            InvoiceBatchTableAdapter.init(this);
            ReturnBatchDataTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_invoice_batch_ah);
            getIntentValues();
            cast();
            initItemsRecylerView(0);
            initValuesToViews();
            setSpinnerReason();
            listner();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        getItemData();

    }
    @Override
    public void onBackPressed() {

        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemName = getIntent().getStringExtra("ItemName");
            Type = getIntent().getStringExtra("Type");
            ItemId = getIntent().getStringExtra("ItemId");
            headId = getIntent().getStringExtra("headId");
            Index = (getIntent().getStringExtra("Index"));
            dspId = (getIntent().getStringExtra("dspId"));
            weighingItem = (getIntent().getStringExtra("weighingItem"));
            sysHQty = (getIntent().getStringExtra("sysHQty"));
            sysHUomName = (getIntent().getStringExtra("sysHuomName"));
            sysHUom = (getIntent().getStringExtra("sysHuomId"));
            sysLUom = (getIntent().getStringExtra("sysLuom"));
            sysLQty = (getIntent().getStringExtra("sysLQty"));
            isPage = (getIntent().getStringExtra("isPage"));
            approvalStatus = (getIntent().getStringExtra("ApprovalStatus"));
            lineNumber = (getIntent().getStringExtra("lineNumber"));
            ItemDesc = (getIntent().getStringExtra("ItemDesc"));
            reasonId = (getIntent().getStringExtra("reasonId"));
            sysLuomId = (getIntent().getStringExtra("sysLuomId"));
            totalPiece = (getIntent().getStringExtra("totalPiece"));
            lowerUpc = (getIntent().getStringExtra("lowerUpc"));
            higherUpc = (getIntent().getStringExtra("higherUpc"));
            spec = (getIntent().getStringExtra("spec"));
            retType = (getIntent().getStringExtra("retType"));
            retInvoiceNumber = (getIntent().getStringExtra("retInvoiceNumber"));

        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }



    private void cast() {
        try {
        inventView = findViewById(R.id.abl_customer_selection);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        tvNodata = findViewById(R.id.tv_nodata);
        tvHigherDelQty = findViewById(R.id.tv_total_load_qty_Uom_count);
        tvHDelUom = findViewById(R.id.tv_total_load_qty_Uom);
        tvLDelUom = findViewById(R.id.tv_total_load_qty_Uom1);
        tvLDelUomVal = findViewById(R.id.tv_total_load_qty_Uom_count1);
        btDone = findViewById(R.id.btn_done_dispatch_edit);
        tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
        tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
        sp_Reason = findViewById(R.id.sp_Reason);
        tvHigherSysQtyUom = findViewById(R.id.tv_total_sys_qty_Uom);
        tvhigherSysQty = findViewById(R.id.tv_total_sys_qty_Uom_count);
        tvLowerSysQtyUom = findViewById(R.id.tv_total_sys_qty_Uom1);
        tvLowerSysQty = findViewById(R.id.tv_total_load_sys_Uom_count1);
        tvHigherUom = findViewById(R.id.tv_H_uom_name);
        ivHigherMinus = findViewById(R.id.iv_case_minus);
        etHigherUom = findViewById(R.id.et_case_qty);
        ivHigherPlus = findViewById(R.id.iv_case_plus);
        tvLowerUom = findViewById(R.id.tv_piece_uom_name);
        ivLowerMinus = findViewById(R.id.iv_piece_minus);
        etLowerUom = findViewById(R.id.et_piece_qty);
        ivLowerPlus = findViewById(R.id.iv_piece_plus);
        tvTotalCaseQty = findViewById(R.id.tv_total_case_qty);
        tvTotalPieceQty = findViewById(R.id.tv_total_piece_qty);
        tvTotalCount = findViewById(R.id.tv_total_qty);
        tvBatch = findViewById(R.id.tv_batch_serial_loadin_details_adapter);
        tvItemLabel = findViewById(R.id.tv_item);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }

    }
    private void initValuesToViews(){
     //   try {
        tvTitle.setText(R.string.AH_SalesJob_ItemDetail);
        tvItemName.setText(ItemName);
        tvItemCode.setText(ItemCode);
//        tvItemDesc.setText(ItemDesc);
        tvHigherUom.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom));
        tvLowerUom.setText(sysLUom);
        if(Double.parseDouble(sysHQty)>0) {
            etHigherUom.setText(sysHQty);
        }
        if(Double.parseDouble(sysLQty)>0) {
            etLowerUom.setText(sysLQty);
        }
        if (weighingItem.equals("Y"))
            updateTotalPiecesDouble(etHigherUom.getText().toString(),etLowerUom.getText().toString());
        else
        updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());

            if(spec.equals("Y")){
                tvBatch.setVisibility(View.VISIBLE);
                tvBatch.setBackground(getResources().getDrawable(R.drawable.batch_bg));
                tvBatch.setTextColor(getResources().getColor(R.color.white));
                tvBatch.setText(R.string.batch);
                tvItemLabel.setText(getResources().getString(R.string.Batch_No_Exp));
            }else if(spec.equals("S")){
                tvBatch.setVisibility(View.VISIBLE);
                tvBatch.setBackground(getResources().getDrawable(R.drawable.batch_serial));
                tvBatch.setTextColor(getResources().getColor(R.color.white));
                tvBatch.setText(R.string.serial);
                tvItemLabel.setText(getResources().getString(R.string.serial_no));

            }else {
                tvBatch.setVisibility(View.GONE);
            }






//                String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
//                int qty = Integer.parseInt(sysHQty);
//                int totalQty = Integer.parseInt(sysHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
//
//                if (Integer.parseInt(sysHQty) > 0) {
//
//                    tvHigherSysQtyUom.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + sysHQty);
//
//                    if (sysHUom.equals(uomId)) {
//
//                        tvHigherSysQtyUom.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + sysHQty);
//                    } else {
//
//                        tvHigherSysQtyUom.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + sysHQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + sysHQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//
//                    }
//                }

        if (isPage.equals("Approval")) {
            sp_Reason.setEnabled(false);
            sp_Reason.setAlpha(0.5f);
        }
//        }
//        catch (Exception e){
//            showAlertDialog(getResources().getString(R.string.alert)
//                    , String.valueOf(e), getResources().getString(R.string.ok)
//                    , "", "","");
//        }

    }
    private void updateTotalPiecesDouble(String higherqty,String lowerQty){
       try{
            double totalQty=0,totalQtyLower=0;
            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            if (!higherqty.equals("") && Double.parseDouble(higherqty)>0) {
                totalQty = Double.parseDouble(higherqty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));


                tvTotalCaseQty.setVisibility(View.VISIBLE);

                tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + higherqty);

                if (sysHUom.equals(uomId)) {

                    tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + higherqty);
                } else {

                    tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + higherqty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + higherqty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            } else {
                tvTotalCaseQty.setVisibility(View.GONE);
            }
            if (!lowerQty.equals("") && Double.parseDouble(lowerQty)>0) {
                totalQtyLower = Double.parseDouble(lowerQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId));


                tvTotalPieceQty.setVisibility(View.VISIBLE);

                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty);

    //            if (sysLuomId.equals(uomId)) {
    //
    //                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " +lowerQty);
    //            } else {

                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + lowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


    //            }

            }
            else {
                tvTotalPieceQty.setVisibility(View.GONE);
            }
            totalCountDb = totalQty+totalQtyLower;
            if(totalCount>0){
                tvTotalCount.setVisibility(View.VISIBLE);
                tvTotalCount.setText(getResources().getString(R.string.total_qty_hyphen)+String.valueOf(totalCount));
            }
            else {
                tvTotalCount.setVisibility(View.GONE);
            }
    if (weighingItem.equals("Y"))
            initItemsRecylerView(totalCountDb);
    else
            initItemsRecylerView(totalCount);
            getItemData();
       }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void updateTotalPieces(String higherqty,String lowerQty){
        try{
            int totalQty=0,totalQtyLower=0;
            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            if (!higherqty.equals("") && Integer.parseInt(higherqty)>0) {
                totalQty = Integer.parseInt(higherqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));


                tvTotalCaseQty.setVisibility(View.VISIBLE);

                tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + higherqty);

                if (sysHUom.equals(uomId)) {

                    tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + higherqty);
                } else {

                    tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + higherqty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + higherqty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            } else {
                tvTotalCaseQty.setVisibility(View.GONE);
            }
            if (!lowerQty.equals("") && Integer.parseInt(lowerQty)>0) {
                totalQtyLower = Integer.parseInt(lowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId));


                tvTotalPieceQty.setVisibility(View.VISIBLE);

                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty);

    //            if (sysLuomId.equals(uomId)) {
    //
    //                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " +lowerQty);
    //            } else {

                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + lowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


    //            }

            }
            else {
                tvTotalPieceQty.setVisibility(View.GONE);
            }
            totalCount = totalQty+totalQtyLower;
            if(totalCount>0){
                tvTotalCount.setVisibility(View.VISIBLE);
                tvTotalCount.setText(getResources().getString(R.string.total_qty_hyphen)+String.valueOf(totalCount));
            }
            else {
                tvTotalCount.setVisibility(View.GONE);
            }

            initItemsRecylerView(totalCount);
            getItemData();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void setSpinnerReason() {
//        try {
//            spReasonList.clear();
//            ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("OCN");
//            SpinnerDataModel dataModel = new SpinnerDataModel();
//            dataModel.setId("0");
//            dataModel.setName(getResources().getString(R.string.select_reasons));
//            spReasonList.add(dataModel);
//            for (int i = 0; i < location.size(); i++) {
//                SpinnerDataModel data = new SpinnerDataModel();
//                data.setId(location.get(i).getId());
//                data.setName(location.get(i).getReason());
//                spReasonList.add(data);
//            }
//            spReasonAdapter = new SpinnerAdapter(this, spReasonList);
//            sp_Reason.setAdapter(spReasonAdapter);
//            if (!(reasonId.equals("0"))) {
//                sp_Reason.setSelection(getIndex(sp_Reason, reasonId));
//            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }

    }
    private int getIndex(Spinner spinner, String myString){
        for (int i=0;i<spinner.getCount();i++){
            //if (spinner.getItemAtPosition(i).toString().equalsIgnoreCase(myString)){
            if(spReasonList.get(i).getId().equals(myString)){
                return i;
            }
        }
        return 0;
    }
    private void listner(){
        try{
            rl1.setOnClickListener(view -> {
                Intent intent = new Intent("backClick");
                intent.putExtra("isBatch", "Y");
                intent.setPackage(getPackageName());
                sendBroadcast(intent);
                finish();
            });

            btDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
    //                try {
                    String uomUpc = RouteItemsSelUOMTableAdapter.getPrdUomUpc(ItemId, sysHUom);
                    int completeFlag = 0;

    //                    if (getTotalBatchQty(uomUpc)) {
    //                        completeFlag = 1;
    //                    } else {
    //                        completeFlag = 0;
    //                    }
    //
    //                if (completeFlag == 1) {
                    if(getTotalCount()){

                        if (isDataChangeInAddNew()) {
                            if (isPage.equals("Approval")) {
                                for (int i = 0; i < batch_list.size(); i++) {
                                    SalesBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId());
                                }
                                Intent intent = new Intent();
                                intent.putExtra("Huom", HigherUOMnameId);
                                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                intent.putExtra("Luom", LowerUOMnameId);
                                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
    //                            intent.putExtra("AdjHuom", AdjHigherUOMnameId);
    //                            intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
    //                            intent.putExtra("AdjLuom", AdjLowerUOMnameId);
    //                            intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                                intent.putExtra("Index", String.valueOf(Index));
                                intent.putExtra("PrdId", ItemId);
                                intent.putExtra("DelHUomName", HigherUOMname);
                                intent.putExtra("DelLUomName", LowerUOMname);
                                //intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                setResult(RESULT_OK, intent);
                                finish();

                            } else {
    //                            if (spReasonList.get(sp_Reason.getSelectedItemPosition()).getId().equals("0")) {
    //                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
    //                            } else {
                                for (int i = 0; i < batch_list.size(); i++) {
                                    SalesBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId());
                                }

                                Intent intent = new Intent();
                                intent.putExtra("Huom", HigherUOMnameId);
                                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                intent.putExtra("Luom", LowerUOMnameId);
                                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
    //                                intent.putExtra("AdjHuom", AdjHigherUOMnameId);
    //                                intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
    //                                intent.putExtra("AdjLuom", AdjLowerUOMnameId);
    //                                intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                                intent.putExtra("Index", String.valueOf(Index));
                                intent.putExtra("PrdId", ItemId);
                                intent.putExtra("DelHUomName", HigherUOMname);
                                intent.putExtra("DelLUomName", LowerUOMname);
                                //  intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                setResult(RESULT_OK, intent);
                                finish();


                            }
    //                        }
                        } else {
                            for (int i = 0; i < batch_list.size(); i++) {
                                SalesBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId());
                            }

                            Intent intent = new Intent();
                            intent.putExtra("Huom", HigherUOMnameId);
                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                            intent.putExtra("Luom", LowerUOMnameId);
                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
    //                        intent.putExtra("AdjHuom", AdjHigherUOMnameId);
    //                        intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
    //                        intent.putExtra("AdjLuom", AdjLowerUOMnameId);
    //                        intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                            intent.putExtra("Index", String.valueOf(Index));
                            intent.putExtra("PrdId", ItemId);
                            intent.putExtra("DelHUomName", HigherUOMname);
                            intent.putExtra("DelLUomName", LowerUOMname);
                            //intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                            setResult(RESULT_OK, intent);
                            finish();


                        }
                    }
                    else {
                        showAlertDialog(getResources().getString(R.string.alert)
                                , getResources().getString(R.string.total_batches_entered_are_not_matching_with_the_sales_quantity_entered_try_entering_proper_values),
                                getResources().getString(R.string.ok), "", "", null);
                    }
    //                } else {
    //                    showAlertDialog("Alert", "Total batches entered are not matching with the selling UOM, Try entering proper values",
    //                            "Ok", "", "", null);
    //                }


    //                }
    //                catch (Exception e){
    //                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
    //                }
                }
            });
    //        ivHigherPlus.setOnClickListener(new View.OnClickListener() {
    //            @Override
    //            public void onClick(View view) {
    //                {
    //
    //                    if (etHigherUom.getText().length() > 0) {
    //                        int val = Integer.parseInt(etHigherUom.getText().toString());
    //                        if (etLowerUom.getText().length() > 0) {
    //                            int pieceVal = Integer.parseInt(etLowerUom.getText().toString());
    //                            int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
    //                            if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= vsPieceVal)) {
    //                                val = val + 1;
    //                                etHigherUom.setText(String.valueOf(val));
    //
    //
    //                            } else {
    //                                // customToastCall("Entered qty is greater than Van Stock!..", false, 0);
    //                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "", "");
    //                                //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
    //                            }
    //                        } else {
    //                            if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
    //                                val = val + 1;
    //                                etHigherUom.setText(String.valueOf(val));
    //                            } else {
    //                                //customToastCall("Entered qty is greater than Van Stock!..", false, 0);
    //                                //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
    //                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van),
    //                                        getResources().getString(R.string.ok), "", "", "");
    //                            }
    //                        }
    //                        updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
    //
    //                    }
    //                    else {
    //                        if (etLowerUom.getText().length() > 0) {
    //                            int pieceVal = Integer.parseInt(etLowerUom.getText().toString());
    //                            int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
    //                            if (((Integer.parseInt("1") * Integer.parseInt(higherUpc)) <= vsPieceVal)) {
    //                                etHigherUom.setText("1");
    //
    //
    //                            } else {
    //                                // customToastCall("Entered qty is greater than Van Stock!..", false, 0);
    //                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van),
    //                                        getResources().getString(R.string.ok), "", "", "");
    //                                //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
    //                            }
    //                        }
    //
    //                        else {
    //                            etHigherUom.setText("1");
    //                            int newVal = Integer.parseInt(etHigherUom.getText().toString());
    //                            if (((Integer.parseInt(String.valueOf(newVal)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
    ////                                newVal = newVal + 1;
    ////                                holder.etCaseQty.setText(String.valueOf(newVal));
    //
    //                            } else {
    //                                //customToastCall("Entered qty is greater than Van Stock!..", false, 0);
    //                                //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
    //                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van),
    //                                        getResources().getString(R.string.ok), "", "", "");
    //                                etHigherUom.setText("");
    //                            }
    //                        }
    //                        updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
    //
    //                    }
    //
    //                }
    //            }
    //        });
    //        ivHigherMinus.setOnClickListener(new View.OnClickListener() {
    //            @Override
    //            public void onClick(View view) {
    //                {
    //                    if (etHigherUom.getText().length() > 0) {
    //
    //                        int val = Integer.parseInt(etHigherUom.getText().toString());
    //                        if (val > 0) {
    //                            ivHigherMinus.startAnimation(AnimationUtils.loadAnimation(getApplicationContext(), R.anim.anim_item));
    //                            val = val - 1;
    //                            if (val == 0) {
    //                                etHigherUom.setText("");
    //                            } else {
    //                                etHigherUom.setText(String.valueOf(val));
    //                            }
    //                        }
    //                        updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
    //                    } else {
    //                        etHigherUom.setText("");
    //                        updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
    //
    //                    }
    //                }
    //            }
    //        });
    //
    //        ivLowerPlus.setOnClickListener(new View.OnClickListener() {
    //            @Override
    //            public void onClick(View view) {
    //                {
    //                    if (etLowerUom.getText().length() > 0) {
    //                        int val = Integer.parseInt(etLowerUom.getText().toString());
    //                        if (etHigherUom.getText().length() > 0) {
    //                            int caseVal = Integer.parseInt(etHigherUom.getText().toString());
    //                            int pieceVsTot = Integer.parseInt(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
    //                            if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(lowerUpc)) <= pieceVsTot)) {
    //                                val = val + 1;
    //                                etLowerUom.setText(String.valueOf(val));
    //
    //
    //                            } else {
    //                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van),
    //                                        getResources().getString(R.string.ok), "", "", "");
    //                                //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
    //                            }
    //                        } else {
    //                            if ((Integer.parseInt(String.valueOf(val)) < Integer.parseInt(totalPiece))) {
    //                                val = val + 1;
    //                                etLowerUom.setText(String.valueOf(val));
    //
    //                            } else {
    //                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van),
    //                                        getResources().getString(R.string.ok), "", "", "");
    //                                //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
    //                            }
    //                        }
    //                        updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
    ////
    //                    } else {
    //                        if (etHigherUom.getText().length() > 0) {
    //                            int caseVal = Integer.parseInt(etHigherUom.getText().toString());
    //                            int pieceVsTot = Integer.parseInt(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
    //                            if (((Integer.parseInt("1") * Integer.parseInt(lowerUpc)) <= pieceVsTot)) {
    //                                etLowerUom.setText(String.valueOf(1));
    //                            } else {
    //                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van),
    //                                        getResources().getString(R.string.ok), "", "", "");
    //                                //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
    //                            }
    //                        }
    //                        else {
    //
    //                            etLowerUom.setText(String.valueOf(1));
    //                            int newPieceVal = Integer.parseInt(etLowerUom.getText().toString());
    //                            if (((Integer.parseInt(String.valueOf(newPieceVal)) * Integer.parseInt(lowerUpc)) <= Integer.parseInt(totalPiece))) {
    //
    //                            } else {
    //                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van),
    //                                        getResources().getString(R.string.ok), "", "", "");
    //                                // Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
    //                                etLowerUom.setText("");
    //                            }
    //                        }
    //                        updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
    //                    }
    //                }
    //            }
    //        });
    //
    //        ivLowerMinus.setOnClickListener(new View.OnClickListener() {
    //            @Override
    //            public void onClick(View view) {
    //                {
    //                    if (etLowerUom.getText().length() > 0) {
    //                        int val = Integer.parseInt(etLowerUom.getText().toString());
    //                        if (val > 0) {
    //                            val = val - 1;
    //                            if (val == 0) {
    //                                etLowerUom.setText("");
    //                            } else {
    //                                etLowerUom.setText(String.valueOf(val));
    //                            }
    //
    //                        }
    //                        updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
    //                    } else {
    //                        etLowerUom.setText("");
    //                        updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
    //
    //                    }
    //                }
    //            }
    //        });
    //        etHigherUom.addTextChangedListener(new TextWatcher() {
    //            @Override
    //            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    //
    //            }
    //
    //            @Override
    //            public void onTextChanged(CharSequence s, int start, int before, int count) {
    //
    //            }
    //
    //            @Override
    //            public void afterTextChanged(Editable s) {
    //                if (etHigherUom.getText().toString().equals("")) {
    //
    //                }
    //                else if (!etLowerUom.getText().toString().equals("") && Integer.parseInt(etLowerUom.getText().toString()) > 0) {
    //                    int pieceVal = Integer.parseInt(etLowerUom.getText().toString());
    //                    int caseValVs = Integer.parseInt(totalPiece) - pieceVal * (Integer.parseInt(lowerUpc));
    //                    if(((Integer.parseInt(String.valueOf(etHigherUom.getText().toString())) * Integer.parseInt(higherUpc)) <= caseValVs))
    //
    //                    {
    //
    //                    }
    //                    else {
    //                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van),
    //                                getResources().getString(R.string.ok),"", "","");
    //                        //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
    //                        etHigherUom.setText("");
    //                        etHigherUom.setSelection(etHigherUom.getText().length());
    //                    }
    //
    //
    //                }
    //                else if(((Integer.parseInt(String.valueOf(etHigherUom.getText().toString())) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece)))
    //                {
    //                }
    //                else if(((Integer.parseInt(String.valueOf(etHigherUom.getText().toString())) * Integer.parseInt(higherUpc)) > Integer.parseInt(totalPiece)))
    //                {
    //                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van),
    //                            getResources().getString(R.string.ok),"", "","");
    //                    //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
    //
    //                    etHigherUom.setText("");
    //                    etHigherUom.setSelection(etHigherUom.getText().length());
    //
    //                }
    //                else {
    //
    //                }
    //                updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
    //            }
    //        });
    //
    //        etLowerUom.addTextChangedListener(new TextWatcher() {
    //            @Override
    //            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    //
    //            }
    //
    //            @Override
    //            public void onTextChanged(CharSequence s, int start, int before, int count) {
    //
    //            }
    //
    //            @Override
    //            public void afterTextChanged(Editable s) {
    //                if (etLowerUom.getText().toString().equals("")) {
    //                }
    //                else if (!etHigherUom.getText().toString().equals("") && Integer.parseInt(etHigherUom.getText().toString()) > 0) {
    //                    int VsPieceVal = Integer.parseInt(totalPiece) - (Integer.parseInt(etHigherUom.getText().toString()) * Integer.parseInt(higherUpc));
    //                    if(((Integer.parseInt(String.valueOf(etLowerUom.getText().toString())) * Integer.parseInt(lowerUpc)) <= VsPieceVal)){
    //
    //
    //                    } else {
    //                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van),
    //                                getResources().getString(R.string.ok),"", "","");
    //                        //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
    //                        etLowerUom.setText("");
    //                        etLowerUom.setSelection(etLowerUom.getText().length());
    //
    //                    }
    //                }
    //                else if ((((Integer.parseInt(etLowerUom.getText().toString())) * Integer.parseInt(lowerUpc)) < Integer.parseInt(totalPiece)))
    //                {
    //
    //
    //                }
    //                else if ((Integer.parseInt(etLowerUom.getText().toString()) * Integer.parseInt(lowerUpc)) > Integer.parseInt(totalPiece))
    //                {
    //                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van),
    //                            getResources().getString(R.string.ok),"", "","");
    //                    // Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
    //
    //                    etLowerUom.setText("");
    //                    etLowerUom.setSelection(etLowerUom.getText().length());
    //                }
    //                else
    //                {
    //
    //                }
    //                updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
    //
    //            }
    //        });

        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    public Boolean getTotalBatchQty(String uomUpc) {
        int totalQty = 0;
        for (int i = 0; i < batch_list.size(); i++) {
            totalQty = totalQty + Integer.parseInt(batch_list.get(i).getLiQty());
        }
        if (totalQty % Integer.parseInt(uomUpc) == 0) {
            return true;
        } else {
            return false;
        }

    }
    public Boolean getTotalCount() {
        int totalQty = 0;
        for (int i = 0; i < batch_list.size(); i++) {
            totalQty = totalQty + Integer.parseInt(batch_list.get(i).getLiQty());
        }
        if (totalQty == totalCount) {
            return true;
        } else {
            return false;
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
    public Boolean isDataChangeInAddNew() {
        for (int i = 0; i < batch_list.size(); i++) {
            if (!((batch_list.get(i).getAdjQty().equals("0.000")) || (batch_list.get(i).getAdjQty().equals("0")))) {
                return true;
            }
        }
        return false;
    }


    private void getItemData() {

        try {
        ArrayList<BatchArrayList> model= new ArrayList<>();
        batch_list.clear();
//        if (isPage.equals("summary")){
        if(Type.equals("SL")||Type.equals("FC")||Type.equals("FG"))
         model = InvoiceBatchTableAdapter.getAllBatchDataUsingHeaderr(ItemId,headId,Type);
        else
//            model = ReturnBatchDataTableAdapter.getAllBatchDataUsingHeaderr(ItemId,headId);
            if(retType.equals("RE")) {

                if (Type.equals("BBFGR")) {
                    model = ReturnBatchDataTableAdapter.getAllBatchDataInvoiceUsingHeader(ItemId, headId, "BBFGR", "GR",retInvoiceNumber);
                } else if (Type.equals("BBFBR")) {
                    model = ReturnBatchDataTableAdapter.getAllBatchDataInvoiceUsingHeader(ItemId, headId, "BBFBR", "BR",retInvoiceNumber);
                }else {
                    model = ReturnBatchDataTableAdapter.getAllBatchDataInvoiceUsingHeader(ItemId, headId, Type, Type,retInvoiceNumber);
                }
            }
            else {
                model = ReturnBatchDataTableAdapter.getAllBatchDataUsingHeader(ItemId, headId, retType,Type);
            }
//    }

//        else
//        model = SalesBatchTableAdapter.getAllBatchData(ItemId);
        if(model.size()>0) {
            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setDspSerialId(model.get(i).getDspSerialId());
                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
                if(spec.equals("Y")) {
                    if (model.get(i).getBatch_Uom().equals("")) {
                        data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
                    } else {
                        data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                    }
                }else {
                    String baseUomId = RouteItemsTableAdapter.getBaseUom(ItemId);
                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(baseUomId));

                }
                data.setSysQty(model.get(i).getSysQty());
                data.setAdjQty("0");
                data.setLiQty(model.get(i).getLiQty());
//                if (!model.get(i).getSysQty().equals("0"))
                    batch_list.add(data); //saving data into arraylist
            }
            deliveryEditAdapter.notifyDataSetChanged();
        }
//        else {
//            ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(ItemId);
//            for (int j = 0; j < modelBatch.size(); j++) {
//                BatchArrayList data = new BatchArrayList();
//                data.setBatch_Code(modelBatch.get(j).getBatch_Code());
//                data.setBatch_Date(modelBatch.get(j).getBatch_Date());
//                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
//                if (modelBatch.get(j).getBatch_Uom().equals("")) {
//                    data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
//                } else {
//                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(modelBatch.get(j).getBatch_Uom()));
//                }
//                data.setBatchUomId(modelBatch.get(j).getBatch_Uom());
//                data.setSysQty(modelBatch.get(j).getLiQty());
//                data.setAdjQty("0");
//                data.setLiQty("0");
//                data.setDspSerialId(modelBatch.get(j).getDspSerialId());
//                data.setDspDetailId(modelBatch.get(j).getDspDetailId());
//                data.setItemId(ItemId);
//                if (!modelBatch.get(j).getLiQty().equals("0"))
//                    batch_list.add(data); //saving data into arraylist
//
//            }
//            SalesBatchTableAdapter.insertAllBatchData(batch_list);
//            deliveryEditAdapter.notifyDataSetChanged();
//        }
        //tvHigherSysQtyUom.setText();


//        if (weighingItem.equals("Y")) {
//            updateTotalDecimal();
//        } else {
//        updateTotal();
//        }
}catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }

    private void initItemsRecylerView(double totalQty) {
        int hQty=0,lQty=0;
        double hQtyDb=0,lQtyDb = 0;
        if(etHigherUom.getText().toString().equals("")){
            hQty=0;
            hQtyDb=0;
        }
        else {
            if(weighingItem.equals("Y"))
            hQtyDb = Double.parseDouble(etHigherUom.getText().toString());
            else
            hQty = Integer.parseInt(etHigherUom.getText().toString());
        }
        if(etLowerUom.getText().toString().equals("")){
            lQty=0;
            lQtyDb=0;
        }
        else {
            if (weighingItem.equals("Y"))
            lQtyDb=Integer.parseInt(etLowerUom.getText().toString());
            else
            lQty=Integer.parseInt(etLowerUom.getText().toString());
        }
        if(hQty>0 || lQty>0 || hQtyDb>0 || lQtyDb>0){
            qtyAddedStatus="Y";
        }
        else {
            qtyAddedStatus="N";
        }
        rvItems= findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        deliveryEditAdapter = new InvoiceBatchAHAdapter(this, batch_list,weighingItem,isPage,qtyAddedStatus,totalQty);
        rvItems.setAdapter(deliveryEditAdapter);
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
    public void updateTotal() {
        try {
        // sp_Reason.setSelection(0);
        String upc = "";
        String uomName = "";
        int total = 0;
        int adjTotal = 0;
        int picQtyAdj = 0,picLowerAdj=0;
        int picQty = 0,picLowerQty=0;

        for (int i = 0; i < batch_list.size(); i++) {
            total = total + Integer.parseInt(batch_list.get(i).getLiQty());
            adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
            batch_list.get(i).getLiQty();
        }
        tvHigherDelQty.setText(String.valueOf(total));

        String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
        //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
        uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
        if (sysHUom.equals(uomId)) {
            higheruomqty = total;
            HigherUOMname = uomName;
            HigherUOMnameId = uomId;

            hloweruomqty = 0;
            LowerUOMname = "";
            LowerUOMnameId = "";

            Adjhigheruomqty = adjTotal;
            AdjHigherUOMname = uomName;
            AdjHigherUOMnameId = uomId;

            Adjhloweruomqty = 0;
            AdjLowerUOMname = "";
            AdjLowerUOMnameId = "";
        } else {
            int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
            picQty = total / uomUpc;
            picLowerQty = total % uomUpc;
            picQtyAdj = adjTotal / uomUpc;
            picLowerAdj = adjTotal % uomUpc;
            higheruomqty = picQty;
            HigherUOMname = sysHUomName;
            HigherUOMnameId = sysHUom;
            hloweruomqty = picLowerQty;
            LowerUOMname = sysLUom;
            LowerUOMnameId = sysLuomId;
            Adjhigheruomqty = picQtyAdj;
            AdjHigherUOMname = sysHUomName;
            AdjHigherUOMnameId = sysHUom;

            Adjhloweruomqty = picLowerAdj;
            AdjLowerUOMname = LowerUOMname;
            AdjLowerUOMnameId =sysLuomId;

        }
        if (higheruomqty==0){
            tvHDelUom.setVisibility(View.GONE);
            tvHigherDelQty.setVisibility(View.GONE);
        }
        else{
            tvHDelUom.setVisibility(View.VISIBLE);
            tvHigherDelQty.setVisibility(View.VISIBLE);
            tvHDelUom.setText(HigherUOMname + " : ");
            tvHigherDelQty.setText(String.valueOf(higheruomqty));
        }
        if (hloweruomqty == 0) {
            tvLDelUom.setVisibility(View.GONE);
            tvLDelUomVal.setVisibility(View.GONE);
        } else {
            tvLDelUom.setVisibility(View.VISIBLE);
            tvLDelUomVal.setVisibility(View.VISIBLE);
            tvLDelUom.setText(LowerUOMname + " : ");
            tvLDelUomVal.setText(String.valueOf(hloweruomqty));
        }

        if (!isDataChangeInAddNew()) {
            sp_Reason.setEnabled(false);
            sp_Reason.setAlpha(0.5f);
        } else {
            sp_Reason.setEnabled(true);
            sp_Reason.setAlpha(1.0f);
        }
}catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void updateTotalDecimal() {
//        try {
//
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }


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
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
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
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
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
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }

    private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Double.parseDouble(uomList.get(i).getUpc()) == 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }



    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Complete")) {
//            for (int i=0;i<batch_list.size();i++){
//                LoadInBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(),batch_list.get(i).getAdjQty(),batch_list.get(i).getLiQty());
//
//            }
//
//            Intent intent = new Intent();
//            intent.putExtra("Huom", HigherUOMname);
//            intent.putExtra("HuomVal",higheruomqty);
//            intent.putExtra("Luom" , LowerUOMname);
//            intent.putExtra("LuomVal", hloweruomqty);
//            intent.putExtra("AdjHuom", AdjHigherUOMname);
//            intent.putExtra("AdjHuomVal",Adjhigheruomqty);
//            intent.putExtra("AdjLuom" , AdjLowerUOMname);
//            intent.putExtra("AdjLuomVal", Adjhloweruomqty);
//            intent.putExtra("Index", 4);
//            setResult(RESULT_OK, intent);
//
//            finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
//    private void getItemData() {
//
//
//        ArrayList<BatchArrayList> model = DeliveryBatchTableAdapter.getAllBatchData(ItemId,dspId);
//        for(int i=0;i< model.size();i++)
//        {
//            DeliveryEditArrayList data = new DeliveryEditArrayList();
//            data.setBatch_Code(model.get(i).getBatch_Code());
//            data.setBatch_Date(model.get(i).getBatch_Date());
//            data.setBatchUomId(model.get(i).getBatch_Uom());
//            data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
//            data.setSysQty(model.get(i).getSysQty());
//            data.setAdjQty(model.get(i).getAdjQty());
//            data.setLiQty(model.get(i).getLiQty());
//            batch_list.add(data); //saving data into arraylist
//        }
//        deliveryEditAdapter.notifyDataSetChanged(); //notify to the adapater
//
//    }
}