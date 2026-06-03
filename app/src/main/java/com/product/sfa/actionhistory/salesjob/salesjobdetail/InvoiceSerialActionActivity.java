package com.product.sfa.actionhistory.salesjob.salesjobdetail;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadtransfer.serial.LoadTransferSerialAdapter;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.InvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class InvoiceSerialActionActivity extends AppCompatActivity implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners{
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
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_invoice_serial_action);
            getIntentValues();
            cast();
            initItemsRecylerView(0);
            initValuesToViews();
            setSpinnerReason();
            listner();
            rvItems.scrollToPosition(0);
            getItemDataForPagination(1,"normal");
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getItemDataForPagination(int count, String type) {
        try{
            if (type.equals("normal")) {
                batch_list.clear();
            }
            ArrayList<BatchArrayList> model= new ArrayList<>();
            batch_list.clear();
    //        if (isPage.equals("summary")){
            if(Type.equals("SL")||Type.equals("FC")||Type.equals("FG"))
                model = InvoiceBatchTableAdapter.getAllBatchDataUsingHeaderrPagination(ItemId,headId,Type,count);
            else
    //            model = ReturnBatchDataTableAdapter.getAllBatchDataUsingHeaderrPagination(ItemId,headId,count);
                if(retType.equals("RE")) {
                    if (Type.equals("BBFGR")) {
                        model = ReturnBatchDataTableAdapter.getAllBatchDataUsingHeaderrPaginationNew(ItemId, headId, "BBFGR", "GR",retInvoiceNumber,count);
                    } else if (Type.equals("BBFBR")) {
                        model = ReturnBatchDataTableAdapter.getAllBatchDataUsingHeaderrPaginationNew(ItemId, headId, "BBFBR", "BR",retInvoiceNumber,count);
                    }else {
                        model = ReturnBatchDataTableAdapter.getAllBatchDataUsingHeaderrPaginationNew(ItemId, headId, Type, Type,retInvoiceNumber,count);
                    }
                }
                else {
                    model = ReturnBatchDataTableAdapter.getAllBatchDataUsingHeaderrPagination1(ItemId, headId, retType,Type,count);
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
            updateTotal();
    //        }
    //        }
    //        catch (Exception e){
    //            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
    //        }

        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void listner() {
        try{
            rl1.setOnClickListener(view -> {
                Intent intent = new Intent("backClick");
                intent.putExtra("isBatch", "Y");
                sendBroadcast(intent);
                finish();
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

                            getItemDataForPagination( i, "scroll");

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
            }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void setSpinnerReason() {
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
    //        getItemData();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void initValuesToViews() {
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

    }

    private void initItemsRecylerView(int totalQty) {
        int hQty,lQty;
        if(etHigherUom.getText().toString().equals("")){
            hQty=0;
        }
        else {
            hQty = Integer.parseInt(etHigherUom.getText().toString());
        }
        if(etLowerUom.getText().toString().equals("")){
            lQty=0;
        }
        else {
            lQty=Integer.parseInt(etLowerUom.getText().toString());
        }
        if(hQty>0 ||lQty>0){
            qtyAddedStatus="Y";
        }
        else {
            qtyAddedStatus="N";
        }

        rvItems = findViewById(R.id.rv_items);
        qtyAddedStatus="N";
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvItems.setLayoutManager(layoutManager);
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}