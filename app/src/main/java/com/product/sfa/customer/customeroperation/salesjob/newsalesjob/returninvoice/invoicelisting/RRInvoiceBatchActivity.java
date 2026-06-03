package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.invoicelisting;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.batch.ReturnRequestBatchAdapter;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.RRTempInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestSingleInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;

public class RRInvoiceBatchActivity extends AppCompact implements BatchTotal, CustomAlertDialogOld.OnAlertButtonClickListeners  {

    View inventView;
    RelativeLayout rl1,rlHigherSection,rlLowerSection;
    ImageView ivHigherPlus,ivHigherMinus,ivLowerPlus,ivLowerMinus;
    EditText etHigherUom,etLowerUom;
    TextView tvTitle,tvNodata,tvHigherDelQty,tvhigherSysQty,tvLowerSysQty,tvHigherSysQtyUom,tvLowerSysQtyUom,tvTotalCount;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private ReturnRequestBatchAdapter requestBatchAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvHDelUom,tvLDelUom,tvLDelUomVal,tvItemDesc,tvHigherUom,tvLowerUom,tvTotalCaseQty,tvTotalPieceQty;
    String itemId,itemCode,itemName,Index,Type,sysHuomName,sysHuomId,sysHqty,sysLuom,sysLuomId,sysLqty,totalPiece,lowerUpc,higherUpc,
            isPage,vanStockHuom,vanStockLuom,vanStockHqty,vanStockLqty,totalCount1,hLimit,lLimit,totEnteredPc,customerId,payType,item_image,
            mustsell,promo,linetotal,invoicenumber,cusData,higherprice,lowerprice,page;
    String qtyAddedStatus="";
    String ItemId,ItemCode,ItemName,Hqty,Lqty,TransType;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem,sysHUom,sysHUomName,sysHQty,sysLUom,sysLQty,approvalStatus;
    String LowerUOMname =" ",LowerUOMnameId =" ",lineNumber;
    int higheruomqty;
    int hloweruomqty;

    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,reasonId="";
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ";
    int Adjhigheruomqty;
    int Adjhloweruomqty ;
    Spinner sp_Reason;
    ArrayList<SpinnerDataModel> spReasonList = new ArrayList<>();
    RecyclerView rvItems;
    int totalCount=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            SalesBatchTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            ReturnRequestSingleInvoiceBatchTableAdapter.init(this);
            RRTempInvoiceBatchTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_return_request_batch);
            getIntentValues();
            cast();
            initItemsRecylerView(0);
            initValuesToViews();
            listner();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("ItemId")) {
            itemId = getIntent().getStringExtra("ItemId");
            itemCode = getIntent().getStringExtra("ItemCode");
            itemName = getIntent().getStringExtra("ItemName");
            item_image = getIntent().getStringExtra("item_image");
            Index= getIntent().getStringExtra("Index");
            Type= getIntent().getStringExtra("Type");
            sysHuomName= getIntent().getStringExtra("sysHuomName");
            sysHuomId= getIntent().getStringExtra("sysHuomId");
            sysHqty= getIntent().getStringExtra("sysHQty");
            sysLuom= getIntent().getStringExtra("sysLuom");
            sysLuomId= getIntent().getStringExtra("sysLuomId");
            sysLqty= getIntent().getStringExtra("sysLQty");
            totalPiece= getIntent().getStringExtra("totalPiece");
            lowerUpc= getIntent().getStringExtra("lowerUpc");
            higherUpc= getIntent().getStringExtra("higherUpc");
            isPage= getIntent().getStringExtra("isPage");
            vanStockHuom= getIntent().getStringExtra("vanStockHuom");
            vanStockLuom= getIntent().getStringExtra("vanStockLuom");
            vanStockHqty= getIntent().getStringExtra("vanStockHqty");
            vanStockLqty= getIntent().getStringExtra("vanStockLqty");
            totalCount1= getIntent().getStringExtra("totalCount");
            totEnteredPc= getIntent().getStringExtra("totEnteredPc");
            customerId= getIntent().getStringExtra("customerId");
            payType= getIntent().getStringExtra("payType");
            weighingItem= getIntent().getStringExtra("weighingItem");
            mustsell= getIntent().getStringExtra("mustsell");
            promo= getIntent().getStringExtra("promo");
            linetotal= getIntent().getStringExtra("linetotal");
            invoicenumber= getIntent().getStringExtra("invoicenumber");
            higherprice= getIntent().getStringExtra("higherprice");
            lowerprice= getIntent().getStringExtra("lowerprice");
            page= getIntent().getStringExtra("page");

        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onResume() {
        super.onResume();
        try {
            getItemData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
        rlHigherSection = findViewById(R.id.ll_case_qty);
        rlLowerSection = findViewById(R.id.ll_return_qty2);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void initValuesToViews(){
        try {
            tvTitle.setText(getResources().getString(R.string.ReturnRequest) + " - " + getResources().getString(R.string.batch_detail));
            tvItemName.setText(ItemName);
            tvItemCode.setText(ItemCode);
            tvHigherUom.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId));
            tvLowerUom.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId));
            if (Double.parseDouble(vanStockHqty) > 0) {
                etHigherUom.setText(vanStockHqty);
            }
            if (Double.parseDouble(vanStockLqty) > 0) {
                etLowerUom.setText(vanStockLqty);
            }
            totalPiece = String.valueOf((Integer.parseInt(vanStockHqty) * Integer.parseInt(higherUpc)) + (Integer.parseInt(vanStockLqty) * Integer.parseInt(lowerUpc)));
            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());


            if (Integer.parseInt(vanStockHqty) > 0) {
                rlHigherSection.setEnabled(true);
                etHigherUom.setEnabled(true);
                ivHigherPlus.setEnabled(true);
                ivHigherMinus.setEnabled(true);
                etHigherUom.setAlpha(1f);
                ivHigherPlus.setAlpha(1f);
                ivHigherMinus.setAlpha(1f);
                rlHigherSection.setAlpha(1f);
            } else {
                rlHigherSection.setEnabled(false);
                etHigherUom.setEnabled(false);
                ivHigherPlus.setEnabled(false);
                ivHigherMinus.setEnabled(false);
                etHigherUom.setAlpha(0.5f);
                ivHigherPlus.setAlpha(0.5f);
                ivHigherMinus.setAlpha(0.5f);
                rlHigherSection.setAlpha(0.5f);
            }


            if (Integer.parseInt(vanStockLqty) > 0) {
                rlLowerSection.setEnabled(true);
                etLowerUom.setEnabled(true);
                ivLowerPlus.setEnabled(true);
                ivLowerMinus.setEnabled(true);
                etLowerUom.setAlpha(1f);
                ivLowerPlus.setAlpha(1f);
                ivLowerMinus.setAlpha(1f);
                rlLowerSection.setAlpha(1f);
            } else {
                rlLowerSection.setEnabled(false);
                etLowerUom.setEnabled(false);
                ivLowerPlus.setEnabled(false);
                ivLowerMinus.setEnabled(false);
                etLowerUom.setAlpha(0.5f);
                ivLowerPlus.setAlpha(0.5f);
                ivLowerMinus.setAlpha(0.5f);
                rlLowerSection.setAlpha(0.5f);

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

//        if (isPage.equals("Approval")) {
//            sp_Reason.setEnabled(false);
//            sp_Reason.setAlpha(0.5f);
//        }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }
    private void updateTotalPieces(String higherqty,String lowerQty){
        try {
            int totalQty = 0, totalQtyLower = 0;
            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
            if (!higherqty.equals("") && Integer.parseInt(higherqty) > 0) {
                totalQty = Integer.parseInt(higherqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId));


                tvTotalCaseQty.setVisibility(View.VISIBLE);

                tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - " + higherqty);

                if (sysHuomId.equals(uomId)) {

                    tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - " + higherqty);
                } else {

                    tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - " + higherqty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + higherqty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            } else {
                tvTotalCaseQty.setVisibility(View.GONE);
            }
            if (!lowerQty.equals("") && Integer.parseInt(lowerQty) > 0) {
                totalQtyLower = Integer.parseInt(lowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId));


                tvTotalPieceQty.setVisibility(View.VISIBLE);

                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty);

//            if (sysLuomId.equals(uomId)) {
//
//                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " +lowerQty);
//            } else {

                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + lowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


//            }

            } else {
                tvTotalPieceQty.setVisibility(View.GONE);
            }
            totalCount = totalQty + totalQtyLower;
            if (totalCount > 0) {
                tvTotalCount.setVisibility(View.VISIBLE);
                tvTotalCount.setText(getResources().getString(R.string.total_qty) + " - " + String.valueOf(totalCount));
            } else {
                tvTotalCount.setVisibility(View.GONE);
            }

            initItemsRecylerView(totalCount);
            Log.d("etHigherUom", String.valueOf(etHigherUom.getText()));
            Log.d("etLowerUom", String.valueOf(etLowerUom.getText()));
            if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && (String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0")))
                getItemData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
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
        try {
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
                    String uomUpc = RouteItemsSelUOMTableAdapter.getPrdUomUpc(itemId, sysHUom);
                    int completeFlag = 0;

//                    if (getTotalBatchQty(uomUpc)) {
//                        completeFlag = 1;
//                    } else {
//                        completeFlag = 0;
//                    }
//
//                if (completeFlag == 1) {
                    if (getTotalCount()) {

                        for (int i = 0; i < batch_list.size(); i++) {
                            ReturnRequestSingleInvoiceBatchTableAdapter.update_bacth_qty(batch_list.get(i).getLiQty(), batch_list.get(i).getItemId(), batch_list.get(i).getBatch_Code(), TransType);
                        }
                        Intent intent = new Intent();
                        intent.putExtra("Huom", HigherUOMnameId);
                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                        intent.putExtra("Luom", LowerUOMnameId);
                        intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                        intent.putExtra("Index", String.valueOf(Index));
                        intent.putExtra("PrdId", ItemId);
                        intent.putExtra("HUomName", HigherUOMname);
                        intent.putExtra("LUomName", LowerUOMname);
                        setResult(RESULT_OK, intent);
                        finish();
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.total_batches_entered_are_not_matching_with_the_return_quantity_try_entering_proper_values),
                                getResources().getString(R.string.ok), "", "", null);
                    }

//                    if (isDataChangeInAddNew()) {
//                        if (isPage.equals("Approval")) {
//                            for (int i = 0; i < batch_list.size(); i++) {
//                                SalesBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId());
//                            }
//                            Intent intent = new Intent();
//                            intent.putExtra("Huom", HigherUOMnameId);
//                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                            intent.putExtra("Luom", LowerUOMnameId);
//                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
////                            intent.putExtra("AdjHuom", AdjHigherUOMnameId);
////                            intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
////                            intent.putExtra("AdjLuom", AdjLowerUOMnameId);
////                            intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
//                            intent.putExtra("Index", String.valueOf(Index));
//                            intent.putExtra("PrdId", ItemId);
//                            intent.putExtra("DelHUomName", HigherUOMname);
//                            intent.putExtra("DelLUomName", LowerUOMname);
//                            //intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
//                            setResult(RESULT_OK, intent);
//                            finish();
//
//                        } else {
////                            if (spReasonList.get(sp_Reason.getSelectedItemPosition()).getId().equals("0")) {
////                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
////                            } else {
//                            for (int i = 0; i < batch_list.size(); i++) {
//                                SalesBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId());
//                            }
//
//                            Intent intent = new Intent();
//                            intent.putExtra("Huom", HigherUOMnameId);
//                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                            intent.putExtra("Luom", LowerUOMnameId);
//                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
////                                intent.putExtra("AdjHuom", AdjHigherUOMnameId);
////                                intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
////                                intent.putExtra("AdjLuom", AdjLowerUOMnameId);
////                                intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
//                            intent.putExtra("Index", String.valueOf(Index));
//                            intent.putExtra("PrdId", ItemId);
//                            intent.putExtra("DelHUomName", HigherUOMname);
//                            intent.putExtra("DelLUomName", LowerUOMname);
//                            //  intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
//                            setResult(RESULT_OK, intent);
//                            finish();
//                        }
////                        }
//                    } else {
//                        for (int i = 0; i < batch_list.size(); i++) {
//                            SalesBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId());
//                        }
//
//                        Intent intent = new Intent();
//                        intent.putExtra("Huom", HigherUOMnameId);
//                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                        intent.putExtra("Luom", LowerUOMnameId);
//                        intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
////                        intent.putExtra("AdjHuom", AdjHigherUOMnameId);
////                        intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
////                        intent.putExtra("AdjLuom", AdjLowerUOMnameId);
////                        intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
//                        intent.putExtra("Index", String.valueOf(Index));
//                        intent.putExtra("PrdId", ItemId);
//                        intent.putExtra("DelHUomName", HigherUOMname);
//                        intent.putExtra("DelLUomName", LowerUOMname);
//                        //intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
//                        setResult(RESULT_OK, intent);
//                        finish();
//
//
//                    }
//                }
//                else {
//                    showAlertDialog("Alert", "Total batches entered are not matching with the sales quantity entered, Try entering proper values",
//                            "Ok", "", "", null);
//                }

                }
            });
            ivHigherPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {

                        if (etHigherUom.getText().length() > 0) {
                            int val = Integer.parseInt(etHigherUom.getText().toString());
                            if (etHigherUom.getText().length() > 0) {
//                            int pieceVal = Integer.parseInt(etLowerUom.getText().toString());
//                            int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
                                if (((Integer.parseInt(String.valueOf(val + 1)) <= Integer.parseInt(sysHQty)))) {
                                    val = val + 1;
                                    etHigherUom.setText(String.valueOf(val));


                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                            getResources().getString(R.string.ok), "", "", "");
                                }
                            }
//                        else {
//                            if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
//                                val = val + 1;
//                                etHigherUom.setText(String.valueOf(val));
//                            } else {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
//                                        getResources().getString(R.string.ok), "", "", "");
//                            }
//                        }
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());

                        }
//                    else {
//                        if (etLowerUom.getText().length() > 0) {
//                            int pieceVal = Integer.parseInt(etLowerUom.getText().toString());
//                            int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
//                            if (((Integer.parseInt("1") * Integer.parseInt(higherUpc)) <= vsPieceVal)) {
//                                etHigherUom.setText("1");
//
//
//                            } else {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
//                                        getResources().getString(R.string.ok), "", "", "");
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
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
//                                        getResources().getString(R.string.ok), "", "", "");
//                                etHigherUom.setText("");
//                            }
//                        }
//                        updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
//
//                    }

                    }
                }
            });
            ivHigherMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (etHigherUom.getText().length() > 0) {

                            int val = Integer.parseInt(etHigherUom.getText().toString());
                            if (val > 0) {
                                ivHigherMinus.startAnimation(AnimationUtils.loadAnimation(getApplicationContext(), R.anim.anim_item));
                                val = val - 1;
                                if (val == 0) {
                                    etHigherUom.setText("");
                                } else {
                                    etHigherUom.setText(String.valueOf(val));
                                }
                            }
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                        } else {
                            etHigherUom.setText("");
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());

                        }
                    }
                }
            });

            ivLowerPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (etLowerUom.getText().length() > 0) {
                            int val = Integer.parseInt(etLowerUom.getText().toString());
                            if (etLowerUom.getText().length() > 0) {
//                            int caseVal = Integer.parseInt(etHigherUom.getText().toString());
//                            int pieceVsTot = Integer.parseInt(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
                                if (((Integer.parseInt(String.valueOf(val + 1)) <= Integer.parseInt(sysLQty)))) {
                                    val = val + 1;
                                    etLowerUom.setText(String.valueOf(val));


                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                            getResources().getString(R.string.ok), "", "", "");
                                }
                            }
//                        else {
//                            if ((Integer.parseInt(String.valueOf(val)) < Integer.parseInt(totalPiece))) {
//                                val = val + 1;
//                                etLowerUom.setText(String.valueOf(val));
//
//                            } else {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
//                                        getResources().getString(R.string.ok), "", "", "");
//                            }
//                        }
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());

                        }
//                    else {
//                        if (etHigherUom.getText().length() > 0) {
//                            int caseVal = Integer.parseInt(etHigherUom.getText().toString());
//                            int pieceVsTot = Integer.parseInt(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
//                            if (((Integer.parseInt("1") * Integer.parseInt(lowerUpc)) <= pieceVsTot)) {
//                                etLowerUom.setText(String.valueOf(1));
//                            } else {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
//                                        getResources().getString(R.string.ok), "", "", "");
//                            }
//                        }
//                        else {
//
//                            etLowerUom.setText(String.valueOf(1));
//                            int newPieceVal = Integer.parseInt(etLowerUom.getText().toString());
//                            if (((Integer.parseInt(String.valueOf(newPieceVal)) * Integer.parseInt(lowerUpc)) <= Integer.parseInt(totalPiece))) {
//
//                            } else {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
//                                        getResources().getString(R.string.ok), "", "", "");
//                                etLowerUom.setText("");
//                            }
//                        }
//                        updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
//                    }
                    }
                }
            });

            ivLowerMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (etLowerUom.getText().length() > 0) {
                            int val = Integer.parseInt(etLowerUom.getText().toString());
                            if (val > 0) {
                                val = val - 1;
                                if (val == 0) {
                                    etLowerUom.setText("");
                                } else {
                                    etLowerUom.setText(String.valueOf(val));
                                }

                            }
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                        } else {
                            etLowerUom.setText("");
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());

                        }
                    }
                }
            });
            etHigherUom.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
                    if (etHigherUom.getText().toString().equals("")) {

                    } else if (!etLowerUom.getText().toString().equals("") && Integer.parseInt(etLowerUom.getText().toString()) > 0) {
                        int pieceVal = Integer.parseInt(etLowerUom.getText().toString());
                        int caseValVs = Integer.parseInt(totalPiece) - pieceVal * (Integer.parseInt(lowerUpc));
                        if (((Integer.parseInt(String.valueOf(etHigherUom.getText().toString())) * Integer.parseInt(higherUpc)) <= caseValVs)) {

                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                    getResources().getString(R.string.ok), "", "", "");
                            etHigherUom.setText("");
                            etHigherUom.setSelection(etHigherUom.getText().length());
                        }


                    } else if (((Integer.parseInt(String.valueOf(etHigherUom.getText().toString())) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
                    } else if (((Integer.parseInt(String.valueOf(etHigherUom.getText().toString())) * Integer.parseInt(higherUpc)) > Integer.parseInt(totalPiece))) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                getResources().getString(R.string.ok), "", "", "");

                        etHigherUom.setText("");
                        etHigherUom.setSelection(etHigherUom.getText().length());

                    } else {

                    }
                    updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                }
            });

            etLowerUom.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
                    if (etLowerUom.getText().toString().equals("")) {
                    }
//                else if (!etHigherUom.getText().toString().equals("") && Integer.parseInt(etHigherUom.getText().toString()) > 0) {
//                    int VsPieceVal = Integer.parseInt(totalPiece) - (Integer.parseInt(etHigherUom.getText().toString()) * Integer.parseInt(higherUpc));
//                    if(((Integer.parseInt(String.valueOf(etLowerUom.getText().toString())) * Integer.parseInt(lowerUpc)) <= VsPieceVal)){
//
//
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
//                                getResources().getString(R.string.ok),"", "","");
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
                    else if ((((Integer.parseInt(etLowerUom.getText().toString())) <= Integer.parseInt(sysLQty)))) {
                        updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());

                    } else if ((Integer.parseInt(etLowerUom.getText().toString()) > Integer.parseInt(sysLQty))) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                getResources().getString(R.string.ok), "", "", "");
                        tvTotalCaseQty.setVisibility(View.GONE);
                        tvTotalPieceQty.setVisibility(View.GONE);
                        tvTotalCount.setVisibility(View.GONE);
                        etLowerUom.setText("");
                        etLowerUom.setSelection(etLowerUom.getText().length());
                    } else {

                    }
//                updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());

                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }

    public Boolean getTotalBatchQty(String uomUpc) {
        int totalQty = 0;
        try {
            for (int i = 0; i < batch_list.size(); i++) {
                totalQty = totalQty + Integer.parseInt(batch_list.get(i).getLiQty());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        if (totalQty % Integer.parseInt(uomUpc) == 0) {
            return true;
        } else {
            return false;
        }

    }
    public Boolean getTotalCount() {
        int totalQty = 0;
        try {
            for (int i = 0; i < batch_list.size(); i++) {
                totalQty = totalQty + Integer.parseInt(batch_list.get(i).getLiQty());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        if (totalQty == totalCount) {
            return true;
        } else {
            return false;
        }

    }


    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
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
            batch_list.clear();
            ArrayList<BatchArrayList> model;
            model = RRTempInvoiceBatchTableAdapter.getAllBatchData(itemId, invoicenumber, "Y", customerId);
            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchQty(model.get(i).getBatchQty());
                data.setDelQty(model.get(i).getDelQty());
                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId));
                data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId));
                data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setInvoiceNumber(model.get(i).getInvoiceNumber());
                data.setSlbSalId(model.get(i).getSlbSalId());
                data.setSalId(model.get(i).getSalId());
                data.setInvoiceNumber(model.get(i).getInvoiceNumber());
                data.setItemId(itemId);
                data.setSysQty(model.get(i).getSysQty());
                data.setAdjQty("0");
                if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && ( String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0")))
                    data.setLiQty("0");
                else
                    data.setLiQty(model.get(i).getLiQty());
                data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                batch_list.add(data); //saving data into arraylist
            }
            requestBatchAdapter.notifyDataSetChanged();
//        }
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
//                data.setTransType("SL");
//                if (!modelBatch.get(j).getLiQty().equals("0"))
//                    batch_list.add(data); //saving data into arraylist
//
//            }
//            SalesBatchTableAdapter.insertAllBatchData(batch_list);
//            requestBatchAdapter.notifyDataSetChanged();
//        }
        //tvHigherSysQtyUom.setText();


//        if (weighingItem.equals("Y")) {
//            updateTotalDecimal();
//        } else {
        updateTotal();
//        }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }

    private void initItemsRecylerView(int totalQty) {
        try {
            int hQty, lQty;
            if (etHigherUom.getText().toString().equals("")) {
                hQty = 0;
            } else {
                hQty = Integer.parseInt(etHigherUom.getText().toString());
            }
            if (etLowerUom.getText().toString().equals("")) {
                lQty = 0;
            } else {
                lQty = Integer.parseInt(etLowerUom.getText().toString());
            }
            if (hQty > 0 || lQty > 0) {
                qtyAddedStatus = "Y";
            } else {
                qtyAddedStatus = "N";
            }
            rvItems = findViewById(R.id.rv_items);
            setCustomerLayoutManager();
            requestBatchAdapter = new ReturnRequestBatchAdapter(this, batch_list, weighingItem, isPage, qtyAddedStatus, totalQty);
            rvItems.setAdapter(requestBatchAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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

        String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
        //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
        uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
        if (sysHuomId.equals(uomId)) {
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
            int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId));
            picQty = total / uomUpc;
            picLowerQty = total % uomUpc;
            picQtyAdj = adjTotal / uomUpc;
            picLowerAdj = adjTotal % uomUpc;
            higheruomqty = picQty;
            HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(sysHuomId);
            HigherUOMnameId = sysHuomId;
            hloweruomqty = picLowerQty;
            LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(sysLuomId);
            LowerUOMnameId = sysLuomId;
            Adjhigheruomqty = picQtyAdj;
            AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(sysHuomId);
            AdjHigherUOMnameId = sysHuomId;

            Adjhloweruomqty = picLowerAdj;
            AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(LowerUOMname);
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
        }
        catch (Exception ex) {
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
        try {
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

        return returnArray;
    }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        try {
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

        return returnArray;
    }
    private String[] getQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        try {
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

        return returnArray;
    }

    private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        try {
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

        return returnArray;
    }



    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Complete")) {

        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

}