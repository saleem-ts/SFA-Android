package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.deliveryserial;

import android.annotation.TargetApi;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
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

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesSerialAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.serialListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustDeliveryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialSalesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class DeliverySerialActivity extends AppCompatActivity implements BatchTotal, serialListener, CustomAlertDialogOld.OnAlertButtonClickListeners  {
    SalesBatchTableAdapter databaseHelper;
    View inventView;
    RelativeLayout rl1,rl_check;
    ImageView ivBack,ivSearch, ivClear, ivFilter,ivHigherPlus,ivHigherMinus,ivLowerPlus,ivLowerMinus,iv_un_checked;
    EditText etSearch,etHigherUom,etLowerUom;
    TextView tvTitle,tvNodata,tvSelectReason,tvHigherDelQty,tvhigherSysQty,tvLowerSysQty,tvHigherSysQtyUom,tvLowerSysQtyUom,tvTotalCount;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private ArrayList<BatchArrayList> temp_list = new ArrayList<>();
    private DeliverySalesAdapter deliveryEditAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvOrdHuom,tvOrdLuom,tvOrdHuomCount,tvOrdLuomCount,tvHDelUom,tvLDelUom,tvLDelUomVal,tvItemDesc,tvHigherUom,tvLowerUom,tvTotalCaseQty,tvTotalPieceQty;
    String ItemCode,ItemName,Type,Location,ItemId,isPage,ItemDesc,qtyAddedStatus="",calType;
    String Index,status;
    String HigherUOMname =" ",HigherUOMnameid="",weighingItem,sysHUom,sysHUomName,sysHQty,sysLUom,sysLuomId,sysLQty,approvalStatus;
    String LowerUOMname =" ",LowerUOMnameid =" ",lineNumber,lowerUpc,higherUpc,OrdHQTY,OrdLQTY,ActualorderedQty;
    int higheruomqty;
    int hloweruomqty;
    double higheruomqtyDb;
    double hloweruomqtyDb;
    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,reasonId="";
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ",totalPiece,PDApprovalStatus;
    int Adjhigheruomqty;
    int Adjhloweruomqty ;
    double AdjhigheruomqtyDb;
    double AdjhloweruomqtyDb;
    Spinner sp_Reason;
    ArrayList<SpinnerDataModel> spReasonList = new ArrayList<>();
    SpinnerAdapter spReasonAdapter;
    RecyclerView rvItems;
    int totalCount=0;
    LanguageManager languageManager;

    Spinner reasonSpinner;
    SpinnerAdapter reasonAdapter;
    ArrayList<SpinnerDataModel> reasonList;
    CardView cvReason;
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    String Checked  = "N",Trans_type;
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {

            SalesBatchTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            TempSerialAdjustDeliveryTableAdapter.init(this);

            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_delivery_serial);
            getIntentValues();
            cast();
            initValuesToViews();
            TempSerialAdjustDeliveryTableAdapter.deleteDetail();
//        if( !(SalesBatchTableAdapter.getCount(ItemId,"SL")>0)){
//            ArrayList<BatchArrayList> list = StockBatchTableAdapter.getAllBatchDataAllForSerialSales(ItemId, "S");
//            SalesBatchTableAdapter.insertAllBatchData(list);
//        }
            ArrayList<BatchArrayList> model1 = SalesBatchTableAdapter.getAllSerialDeliveryDataNewcheckedData(ItemId, "S", "SL", calType);
            TempSerialAdjustDeliveryTableAdapter.insertAllBatchDataUpdated(model1);
            selectReason();
            iv_un_checked.setEnabled(false);
            iv_un_checked.setAlpha(0.5f);
            Checked = "N";
            iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
            initItemsRecylerView(0);
            listner();
            rvItems.scrollToPosition(0);
            getRequestHeaderDataPagination(1, "normal");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }
    private void getRequestHeaderDataPagination(int count, String type) {
        try {

            if (type.equals("normal")) {
                batch_list.clear();
            }

            ArrayList<BatchArrayList> modelNew = SalesBatchTableAdapter.getAllBatchDataPaginationSerialfordelivery2(ItemId, count, calType);

            if (modelNew.size() > 0) {
                for (int i = 0; i < modelNew.size(); i++) {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(modelNew.get(i).getBatch_Code());
                    data.setBatch_Date(modelNew.get(i).getBatch_Date());
                    data.setChecked(modelNew.get(i).getChecked());
                    data.setDspSerialId(modelNew.get(i).getDspSerialId());
                    data.setTransType(modelNew.get(i).getTransType());
                    data.setLiQty(modelNew.get(i).getLiQty());
                    data.setDelType(modelNew.get(i).getDelType());
                    batch_list.add(data);
                }

                // Update adapter
                deliveryEditAdapter.notifyDataSetChanged();
                updateTotal();

                // Allow next scroll-based call
                stopFunctionCall = "0";

            } else {
                // No more data to load
                stopFunctionCall = "1";
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    //
//    private void getRequestHeaderDataPagination(int count,String type) {
//
//
//
//
//        if (type.equals("normal")) {
//            batch_list.clear();
//        }
////        try{
//        ArrayList<BatchArrayList> modelNew = SalesBatchTableAdapter.getAllBatchDataPaginationSerialfordelivery(ItemId,count);
//        if(modelNew.size()>0) {
//            for (int i = 0; i < modelNew.size(); i++) {
//                BatchArrayList data = new BatchArrayList();
//                data.setBatch_Code(modelNew.get(i).getBatch_Code());
//                data.setBatch_Date(modelNew.get(i).getBatch_Date());
//                data.setChecked(modelNew.get(i).getChecked());
//                data.setDspSerialId(modelNew.get(i).getDspSerialId());
//                data.setTransType(modelNew.get(i).getTransType());
//                data.setLiQty(modelNew.get(i).getLiQty());
//                batch_list.add(data);
//            }
//            deliveryEditAdapter.notifyDataSetChanged();
//            updateTotal();
//        }
////        else {
////            ArrayList<BatchArrayList> list = StockBatchTableAdapter.getAllBatchDataForSerial(ItemId,"S");
////            for (int i = 0; i < list.size(); i++) {
////                BatchArrayList model = new BatchArrayList();
////                model.setBatch_Code(list.get(i).getBatch_Code());
////                model.setBatch_Date(list.get(i).getBatch_Date());
////                model.setChecked("N");
////                model.setSpec(list.get(i).getSpec());
////                model.setItemId(ItemId);
////                model.setTransType("SL");
////                model.setDspSerialId(list.get(i).getDspSerialId());
////                model.setLiQty("0");
////                batch_list.add(model);
////            }
////            SalesBatchTableAdapter.insertAllBatchData(batch_list);
////            deliveryEditAdapter.notifyDataSetChanged();
////
////
////        }
////        if (batch_list.size() > 0) {
////            if (progressFlag.equals("1")) {
////                stopFunctionCall = "0";
////            }
////        } else {
////            if (progressFlag.equals("1")) {
////                stopFunctionCall = "1";
////            }
////        }
////        catch (Exception e){
////            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
////        }
//
//
//    }
    private void selectReason() {
        try {
            int spPos = 0;
            reasonList.clear();
            ArrayList<SpinnerDataModel> list = ReasonTableAdapter.getAllReasonNew(languageManager.getLang(), "PD");
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(getResources().getString(R.string.select_reason));
            model.setId("0");
            reasonList.add(model);
            for (int i = 0; i < list.size(); i++) {
                SpinnerDataModel model1 = new SpinnerDataModel();
                model1.setName(list.get(i).getName());
                model1.setId(list.get(i).getId());
                if (reasonId.equals(list.get(i).getId())) {
                    spPos = i + 1;
                }
                reasonList.add(model1);
            }

            reasonAdapter = new SpinnerAdapter(this, reasonList);
            reasonSpinner.setAdapter(reasonAdapter);
            reasonSpinner.setSelection(spPos);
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
        Intent intent = new Intent("backClick");
        intent.putExtra("isBatch", "Y");
        intent.setPackage(getPackageName());
        sendBroadcast(intent);
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemName = getIntent().getStringExtra("ItemName");
            Type = getIntent().getStringExtra("Type");
            ItemId = getIntent().getStringExtra("ItemId");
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
            OrdHQTY = (getIntent().getStringExtra("OrdHQTY"));
            OrdLQTY = (getIntent().getStringExtra("OrdLQTY"));
            PDApprovalStatus = (getIntent().getStringExtra("PDApprovalStatus"));
            ActualorderedQty = (getIntent().getStringExtra("ActualorderedQty"));
            calType = (getIntent().getStringExtra("calType"));
            Trans_type = (getIntent().getStringExtra("Trans_type"));

        }
        else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onResume() {
        super.onResume();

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
            rl_check = findViewById(R.id.rl_check);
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
            tvOrdHuom = findViewById(R.id.tv_total_sys_qty_Uom);
            tvOrdHuomCount = findViewById(R.id.tv_total_sys_qty_Uom_count);
            tvOrdLuom = findViewById(R.id.tv_total_sys_qty_Uom1);
            tvOrdLuomCount = findViewById(R.id.tv_total_load_sys_Uom_count1);
            reasonList = new ArrayList<>();
            reasonSpinner = findViewById(R.id.sp_select_non_batch);
            tvSelectReason = findViewById(R.id.tv_select_reason);
            iv_un_checked = findViewById(R.id.iv_un_checked);

            languageManager = new LanguageManager(this);
            progressBar = new ProgressBar(this);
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
            tvTitle.setText(getResources().getString(R.string.item_detail));
            tvItemName.setText(ItemName);
            tvItemCode.setText(ItemCode);
            tvHigherUom.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom));
            tvLowerUom.setText(sysLUom);
            tvOrdHuom.setText(sysHUomName);
            tvOrdLuom.setText(sysLUom);
            tvOrdHuomCount.setText(OrdHQTY);
            tvOrdLuomCount.setText(OrdLQTY);
            if (Double.parseDouble(sysHQty) > 0) {
                etHigherUom.setText(sysHQty);
            }
            if (Double.parseDouble(sysLQty) > 0) {
                etLowerUom.setText(sysLQty);
            }
            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());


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
            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);

            String sysHuom_new = ItemsUOMTableAdapter.getSingleUomName(sysHUom);
            String uom_Name = ItemsUOMTableAdapter.getSingleUomName(uomId);
            String sysLuom_name = ItemsUOMTableAdapter.getSingleUomName(sysLuomId);
            if (!higherqty.equals("") && Integer.parseInt(higherqty) > 0) {
                totalQty = Integer.parseInt(higherqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));

                tvTotalCaseQty.setVisibility(View.VISIBLE);

                tvTotalCaseQty.setText(sysHuom_new + " - " + higherqty);

                if (sysHUom.equals(uomId)) {

                    tvTotalCaseQty.setText(sysHuom_new + " - " + higherqty);
                } else {

                    tvTotalCaseQty.setText(sysHuom_new + " - " + higherqty + " " + "(" + " 1 " + sysHuom_new + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom) + " " + uom_Name + "    " + higherqty + " " + sysHuom_new + " = " + String.valueOf(totalQty) + "" + uom_Name + " )");


                }
            } else {
                tvTotalCaseQty.setVisibility(View.GONE);
            }
            if (!lowerQty.equals("") && Integer.parseInt(lowerQty) > 0) {
                totalQtyLower = Integer.parseInt(lowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId));


                tvTotalPieceQty.setVisibility(View.VISIBLE);

                tvTotalPieceQty.setText(sysLuom_name + " - " + lowerQty);

//            if (sysLuomId.equals(uomId)) {
//
//                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " +lowerQty);
//            } else {

                tvTotalPieceQty.setText(sysLuom_name + " - " + lowerQty + " " + "(" + " 1 " + sysLuom_name + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId) + " " + uom_Name + "    " + lowerQty + " " + sysLuom_name + " = " + String.valueOf(totalQtyLower) + "" + uom_Name + " )");


//            }

            } else {
                tvTotalPieceQty.setVisibility(View.GONE);
            }
            totalCount = totalQty + totalQtyLower;
            if (totalCount > 0) {
                tvTotalCount.setVisibility(View.VISIBLE);
                tvTotalCount.setText(getResources().getString(R.string.total_qty_hyphen) + String.valueOf(totalCount));
            } else {
                tvTotalCount.setVisibility(View.GONE);
            }

            initItemsRecylerView(totalCount);
            Log.d("etHigherUom", String.valueOf(etHigherUom.getText()));
            Log.d("etLowerUom", String.valueOf(etLowerUom.getText()));
            if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && (String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0"))) {
                getRequestHeaderDataPagination(1, "normal");
            }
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
                    String uomUpc = RouteItemsSelUOMTableAdapter.getPrdUomUpc(ItemId, sysHUom);
                    int completeFlag = 0;

//                    if (getTotalBatchQty(uomUpc)) {
//                        completeFlag = 1;
//                    } else {
//                        completeFlag = 0;
//                    }
//
//                if (completeFlag == 1) {
                    if (getTotalCount()) {

                        if (getStatus().equals("Y")) {
                            if (progressBar != null && !(isFinishing()) && !progressBar.isShowing()) {
                                progressBar.setCancelable(false);
                                progressBar.show();
                            }
                            new Handler().postDelayed(() -> {
                                try {
                                    performFunction1();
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
                        } else {
                            if (reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason_for_partial_delivery),
                                        getResources().getString(R.string.ok), "", "", null);
                            } else {
                                if (progressBar != null && !(isFinishing()) && !progressBar.isShowing()) {
                                    progressBar.setCancelable(false);
                                    progressBar.show();
                                }
                                new Handler().postDelayed(() -> {
                                    try {
                                        performFunction2();
                                    } finally {
                                        // Hide ProgressBar after execution
                                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                            progressBar.dismiss();
                                        }
                                    }
                                }, 500); // Optional delay

                            }
                        }
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.total_batches_entered_are_not_matching_with_the_sales_quantity_entered_try_entering_proper_values),
                                getResources().getString(R.string.ok), "", "", null);
                    }
                }
            });
//        ivHigherPlus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                {
//                    etHigherUom.clearFocus();
//                    if (etHigherUom.getText().length() > 0) {
//                        int val = Integer.parseInt(etHigherUom.getText().toString());
//                        if (etLowerUom.getText().length() > 0) {
//                            int pieceVal = Integer.parseInt(etLowerUom.getText().toString());
//                            int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
//                            if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= vsPieceVal)) {
//                                if (val<Integer.parseInt(OrdHQTY)){
//                                    val = val + 1;
//                                    etHigherUom.setText(String.valueOf(val));}
//                                else {
//                                    // customToastCall("Entered qty is greater than Van Stock!..", false, 0);
//                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_ordered_qty),
//                                            getResources().getString(R.string.ok), "", "", "");
//                                    //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                                }
//
//                            } else {
//                                // customToastCall("Entered qty is greater than Van Stock!..", false, 0);
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                                        getResources().getString(R.string.ok), "", "", "");
//                                //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                            }
//                        } else {
//                            if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
//                                if (val<Integer.parseInt(OrdHQTY)){
//                                    val = val + 1;
//                                    etHigherUom.setText(String.valueOf(val));
//                                }
//                                else {
//                                    // customToastCall("Entered qty is greater than Van Stock!..", false, 0);
//                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_ordered_qty),
//                                            getResources().getString(R.string.ok), "", "", "");
//                                    //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                                }
//                            } else {
//                                //customToastCall("Entered qty is greater than Van Stock!..", false, 0);
//                                //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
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
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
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
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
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

            ivHigherPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    etHigherUom.clearFocus();

                    int val = 0;
                    if (etHigherUom.getText().length() > 0) {
                        val = Integer.parseInt(etHigherUom.getText().toString());
                    }

                    int pieceVal = 0;
                    if (etLowerUom.getText().length() > 0) {
                        pieceVal = Integer.parseInt(etLowerUom.getText().toString());
                    }

                    int totalPiecesInt = Integer.parseInt(totalPiece);
                    int lowerUpcInt = Integer.parseInt(lowerUpc);
                    int higherUpcInt = Integer.parseInt(higherUpc);
                    int ordHQTYInt = Integer.parseInt(OrdHQTY);

                    int availablePieces = totalPiecesInt - (pieceVal * lowerUpcInt);
                    int nextHigherQty = val + 1;
                    int requiredPieces = nextHigherQty * higherUpcInt;

                    if (requiredPieces <= availablePieces) {
                        if (nextHigherQty <= ordHQTYInt) {
                            int finalVal = nextHigherQty;
                            etHigherUom.post(() -> etHigherUom.setText(String.valueOf(finalVal))); // Update UI smoothly
                        } else {
                            showAlertDialog(
                                    getResources().getString(R.string.alert),
                                    getResources().getString(R.string.entered_qty_is_greater_than_ordered_qty),
                                    getResources().getString(R.string.ok), "", "", "");
                        }
                    } else {
                        showAlertDialog(
                                getResources().getString(R.string.alert),
                                getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                getResources().getString(R.string.ok), "", "", "");
                    }

                    updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                }
            });
            ivHigherMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        etHigherUom.clearFocus();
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

//        ivLowerPlus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                {
//                    etLowerUom.clearFocus();
//                    if (etLowerUom.getText().length() > 0) {
//                        int val = Integer.parseInt(etLowerUom.getText().toString());
//                        if (etHigherUom.getText().length() > 0) {
//                            int caseVal = Integer.parseInt(etHigherUom.getText().toString());
//                            int pieceVsTot = Integer.parseInt(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
//                            if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(lowerUpc)) <= pieceVsTot)) {
//                                if (val<Integer.parseInt(OrdLQTY)){
//                                    val = val + 1;
//                                    etLowerUom.setText(String.valueOf(val));}
//                                else {
//                                    // customToastCall("Entered qty is greater than Van Stock!..", false, 0);
//                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_ordered_qty),
//                                            getResources().getString(R.string.ok), "", "", "");
//                                    //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                                }
//
//
//                            } else {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                                        getResources().getString(R.string.ok), "", "", "");
//                                //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                            }
//                        } else {
//                            if ((Integer.parseInt(String.valueOf(val)) < Integer.parseInt(totalPiece))) {
//                                if (val<Integer.parseInt(OrdLQTY)){
//                                    val = val + 1;
//                                    etLowerUom.setText(String.valueOf(val));}
//                                else {
//                                    // customToastCall("Entered qty is greater than Van Stock!..", false, 0);
//                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_ordered_qty),
//                                            getResources().getString(R.string.ok), "", "", "");
//                                    //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                                }
//
//                            } else {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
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
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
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
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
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

            ivLowerPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    etLowerUom.clearFocus();

                    int val = 0;
                    if (etLowerUom.getText().length() > 0) {
                        val = Integer.parseInt(etLowerUom.getText().toString());
                    }

                    int caseVal = 0;
                    if (etHigherUom.getText().length() > 0) {
                        caseVal = Integer.parseInt(etHigherUom.getText().toString());
                    }

                    int totalPiecesInt = Integer.parseInt(totalPiece);
                    int lowerUpcInt = Integer.parseInt(lowerUpc);
                    int higherUpcInt = Integer.parseInt(higherUpc);
                    int ordLQTYInt = Integer.parseInt(OrdLQTY);

                    int availablePieces = totalPiecesInt - (caseVal * higherUpcInt);
                    int nextLowerQty = val + 1;
                    int requiredPieces = nextLowerQty * lowerUpcInt;

                    if (requiredPieces <= availablePieces) {
                        if (nextLowerQty <= ordLQTYInt) {
                            int finalVal = nextLowerQty;
                            etLowerUom.post(() -> etLowerUom.setText(String.valueOf(finalVal))); // Smooth UI update
                        } else {
                            showAlertDialog(
                                    getResources().getString(R.string.alert),
                                    getResources().getString(R.string.entered_qty_is_greater_than_ordered_qty),
                                    getResources().getString(R.string.ok), "", "", "");
                        }
                    } else {
                        showAlertDialog(
                                getResources().getString(R.string.alert),
                                getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                getResources().getString(R.string.ok), "", "", "");
                    }

                    updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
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
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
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
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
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
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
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
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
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
            etHigherUom.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                }

                @Override
                public void afterTextChanged(Editable s) {
                    validateHigherUOM();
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
                    validateLowerUOM();
                    updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                }
            });
            // Inside your onCreate or appropriate method:
            rvItems.addOnScrollListener(new RecyclerView.OnScrollListener() {
                @Override
                public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                    super.onScrolled(recyclerView, dx, dy);

                    int lastVisibleItemPosition = layoutManager.findLastCompletelyVisibleItemPosition();
                    int itemCount = layoutManager.getItemCount();

                    if (lastVisibleItemPosition == itemCount - 1) {
                        if (stopFunctionCall.equals("0")) {
                            progressFlag = "1";
                            i++;

                            // 🔒 Safe call: Postpone data update to next frame
                            new Handler(Looper.getMainLooper()).post(() -> {
                                getRequestHeaderDataPagination(i, "scroll");
                            });
                        }
                    }
                }

                @Override
                public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                    super.onScrollStateChanged(recyclerView, newState);

                    switch (newState) {
                        case RecyclerView.SCROLL_STATE_IDLE:
                            btDone.setAlpha(1.0f);
                            btDone.setEnabled(true);
                            break;

                        case RecyclerView.SCROLL_STATE_DRAGGING:
                        case RecyclerView.SCROLL_STATE_SETTLING:
                            btDone.setAlpha(0.5f);
                            btDone.setEnabled(false);
                            break;
                    }
                }
            });


//        //Pagination process
//        rvItems.addOnScrollListener(new RecyclerView.OnScrollListener() {
//            @Override
//            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
//                super.onScrolled(recyclerView, dx, dy);
//                // Check if the last item is visible
//                int lastVisibleItemPosition = layoutManager.findLastCompletelyVisibleItemPosition();
//                int itemCount = layoutManager.getItemCount();
//                if (lastVisibleItemPosition == itemCount - 1) {
//                    // End of list is reached
//                    // Perform the desired action here
//                    if (stopFunctionCall.equals("0")) {
//                        progressFlag = "1";
//                        i++;
//
//                        getRequestHeaderDataPagination( i, "scroll");
//
//                    }
//                }
//
//
//            }
//
//            @Override
//            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
//                super.onScrollStateChanged(recyclerView, newState);
//
//                switch (newState) {
//                    case RecyclerView.SCROLL_STATE_IDLE:
//                        btDone.setAlpha(1.0f);
//                        btDone.setEnabled(true);
//                        break;
//
//                    case RecyclerView.SCROLL_STATE_DRAGGING:
//                        btDone.setAlpha(0.5f);
//                        btDone.setEnabled(false);
//
//                        break;
//                    case RecyclerView.SCROLL_STATE_SETTLING:
//                        btDone.setAlpha(0.5f);
//                        btDone.setEnabled(false);
//                        break;
//                }
//            }
//        });

            rl_check.setOnClickListener(new View.OnClickListener() {
                @TargetApi(Build.VERSION_CODES.N)
                @Override
                public void onClick(View v) {
                    try {
                        if (Checked.equals("N")) {
                            if (!(isFinishing()) && !progressBar.isShowing()) {
                                progressBar.setCancelable(false);
                                progressBar.show();
                            }
                            new Handler().postDelayed(() -> {
                                try {


                                    Checked = "Y";
                                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.selected));


                                    //SalesBatchTableAdapter.UpdateCheckedStatus(ItemId,"S",Checked,"SL");
                                    ArrayList<BatchArrayList> model1 = SalesBatchTableAdapter.getAllBatchDeliveryData(ItemId, "S", calType);
                                    TempSerialAdjustDeliveryTableAdapter.insertAllBatchDataUpdatednewDelivery(model1, Checked, calType);


//                                for (int i = 0; i < serial_batch_List.size(); i++) {
//                                    BatchArrayList model = serial_batch_List.get(i);
//                                    model.setChecked("N");
//                                }
                                    getRequestHeaderDataPagination(1, "normal");
//                                batch_list.forEach(model -> model.setChecked("Y"));
//                                deliveryEditAdapter.notifyDataSetChanged();


                                    checkedCount();
                                    updateTotal();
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


                        } else {
                            if (!(isFinishing()) && !progressBar.isShowing()) {
                                progressBar.setCancelable(false);
                                progressBar.show();
                            }
                            new Handler().postDelayed(() -> {
                                try {

                                    Checked = "N";
                                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));


//                                SalesBatchTableAdapter.UpdateCheckedStatus(ItemId,"S",Checked,"SL");
//                                //ArrayList<BatchArrayList> model1 = SalesBatchTableAdapter.getAllBatchData(itemId,"S");
//                                TempSerialAdjustDeliveryTableAdapter.deleteDetail();

                                    ArrayList<BatchArrayList> model1 = SalesBatchTableAdapter.getAllBatchDeliveryData(ItemId, "S", calType);
                                    TempSerialAdjustDeliveryTableAdapter.insertAllBatchDataUpdatednewDelivery(model1, Checked, calType);
                                    getRequestHeaderDataPagination(1, "normal");


//                                for (int i = 0; i < serial_batch_List.size(); i++) {
//                                    BatchArrayList model = serial_batch_List.get(i);
//                                    model.setChecked("Y");
//                                }
                                    //batch_list.forEach(model -> model.setChecked("N"));

                                    //deliveryEditAdapter.notifyDataSetChanged();
                                    checkedCount();
                                    updateTotal();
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

//                        else {
//
//                            Checked = "N";
//                            iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
//                            ArrayList<SerialBatchDataModel> list = new ArrayList<>();
//                            for (int i = 0; i < serial_batch_List.size(); i++) {
//                                BatchArrayList model = serial_batch_List.get(i);
//                                model.setChecked("N");
//                                TempSerialSalesTableAdapter.insertAllBatchData(itemId,serial_batch_List.get(i).getBatch_Code(),serial_batch_List.get(i).getDspSerialId());
//                            }
//
//                            serial_batch_Adapter.notifyDataSetChanged();
//                            checkedCount();
//                            updateTotal();
//                        }
                    } catch (Exception e) {
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                    }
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
    private void validateHigherUOM() {
        try {
            String higherStr = etHigherUom.getText().toString();
            String lowerStr = etLowerUom.getText().toString();

            if (higherStr.isEmpty()) return;

            int higherQty = Integer.parseInt(higherStr);
            int lowerQty = lowerStr.isEmpty() ? 0 : Integer.parseInt(lowerStr);

            int usedPieces = lowerQty * Integer.parseInt(lowerUpc);
            int requiredPieces = higherQty * Integer.parseInt(higherUpc);
            int availablePieces = Integer.parseInt(totalPiece) - usedPieces;

            if (requiredPieces > availablePieces) {
                showAlertDialog(getString(R.string.alert), getString(R.string.entered_qty_is_greater_than_vanstock),
                        getString(R.string.ok), "", "", "");
                etHigherUom.setText("");
            } else if (higherQty > Integer.parseInt(OrdHQTY)) {
                showAlertDialog(getString(R.string.alert), getString(R.string.entered_qty_is_greater_than_ordered_qty),
                        getString(R.string.ok), "", "", "");
                etHigherUom.setText("");
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void validateLowerUOM() {
        try {
            String higherStr = etHigherUom.getText().toString();
            String lowerStr = etLowerUom.getText().toString();

            if (lowerStr.isEmpty()) return;

            int lowerQty = Integer.parseInt(lowerStr);
            int higherQty = higherStr.isEmpty() ? 0 : Integer.parseInt(higherStr);

            int usedPieces = higherQty * Integer.parseInt(higherUpc);
            int requiredPieces = lowerQty * Integer.parseInt(lowerUpc);
            int availablePieces = Integer.parseInt(totalPiece) - usedPieces;

            if (requiredPieces > availablePieces) {
                showAlertDialog(getString(R.string.alert), getString(R.string.entered_qty_is_greater_than_vanstock),
                        getString(R.string.ok), "", "", "");
                etLowerUom.setText("");
            } else if (lowerQty > Integer.parseInt(OrdLQTY)) {
                showAlertDialog(getString(R.string.alert), getString(R.string.entered_qty_is_greater_than_ordered_qty),
                        getString(R.string.ok), "", "", "");
                etLowerUom.setText("");
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void performFunction2() {
//        batch_list.clear();
//        batch_list=TempSerialAdjustDeliveryTableAdapter.getAllBatchData(ItemId);
////                            liQty = 1;
////                            adjQty = 0;
////                            Checked = "Y";
//        SalesBatchTableAdapter.UpdateCheckedStatus(ItemId,"S","N","SL");
//        for (int i = 0; i <batch_list.size(); i++) {
//            // SalesBatchTableAdapter.updateSerial(serial_batch_List.get(i).getChecked(), serial_batch_List.get(i).getBatch_Code(), HigherUOMnameid, liQty, String.valueOf(adjQty));
//            SalesBatchTableAdapter.update_Total_qty_serial(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(),batch_list.get(i).getChecked());
//        }
        try {
            int liQty = 0;

            temp_list.clear();
            temp_list = TempSerialAdjustDeliveryTableAdapter.getAllBatchDataDelivery(ItemId, calType);
            Checked = "Y";
//        SalesBatchTableAdapter.UpdateCheckedStatus(ItemId,"S","N","SL","0");
            SalesBatchTableAdapter.UpdateCheckedStatusDelivery(ItemId, "S", "N", "SL", "0", calType);
            for (int i = 0; i < temp_list.size(); i++) {
                liQty = 1;
                SalesBatchTableAdapter.update_Total_qty_serialNwDelivery(temp_list.get(i).getBatch_Code(), String.valueOf(liQty), temp_list.get(i).getDspSerialId(), temp_list.get(i).getChecked(), Trans_type, calType);
            }


            String huomvalue = etHigherUom.getText().toString();
            String luomvalue = etLowerUom.getText().toString();
            String huomid = sysHUom;
            String luomid = sysLuomId;
            Intent intent = new Intent();
            intent.putExtra("Huom", huomid);
            intent.putExtra("HuomVal", String.valueOf(huomvalue));
            intent.putExtra("Luom", luomid);
            intent.putExtra("LuomVal", String.valueOf(luomvalue));
            intent.putExtra("Index", String.valueOf(Index));
            intent.putExtra("PrdId", ItemId);
            intent.putExtra("DelHUomName", HigherUOMname);
            intent.putExtra("DelLUomName", LowerUOMname);
            intent.putExtra("calType", calType);
            intent.putExtra("reason", "");
            setResult(RESULT_OK, intent);
            finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void performFunction1() {
        try {
            int liQty = 0;
            if (OrdHQTY.equals(String.valueOf(higheruomqty)) && OrdLQTY.equals(String.valueOf(hloweruomqty))) {

                if (isPage.equals("Approval")) {
//                for (int i = 0; i < batch_list.size(); i++) {
//                    // SalesBatchTableAdapter.updateSerial(serial_batch_List.get(i).getChecked(), serial_batch_List.get(i).getBatch_Code(), HigherUOMnameid, liQty, String.valueOf(adjQty));
//                    SalesBatchTableAdapter.update_Total_qty_serial(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), batch_list.get(i).getChecked());
//                }
                    temp_list.clear();
                    temp_list = TempSerialAdjustDeliveryTableAdapter.getAllBatchDataDelivery(ItemId, calType);
                    Checked = "Y";
//                SalesBatchTableAdapter.UpdateCheckedStatus(ItemId,"S","N","SL","0");
                    SalesBatchTableAdapter.UpdateCheckedStatusDelivery(ItemId, "S", "N", "SL", "0", calType);
                    for (int i = 0; i < temp_list.size(); i++) {
                        liQty = 1;
//                    SalesBatchTableAdapter.update_Total_qty_serialNw(temp_list.get(i).getBatch_Code(), String.valueOf(liQty), temp_list.get(i).getDspSerialId(),temp_list.get(i).getChecked(),"SL");
                        SalesBatchTableAdapter.update_Total_qty_serialNwDelivery(temp_list.get(i).getBatch_Code(), String.valueOf(liQty), temp_list.get(i).getDspSerialId(), temp_list.get(i).getChecked(), Trans_type, calType);

                    }
                    String huomvalue = etHigherUom.getText().toString();
                    String luomvalue = etLowerUom.getText().toString();
                    String huomid = sysHUom;
                    String luomid = sysLuomId;
                    Intent intent = new Intent();
                    intent.putExtra("Huom", huomid);
                    intent.putExtra("HuomVal", String.valueOf(huomvalue));
                    intent.putExtra("Luom", luomid);
                    intent.putExtra("LuomVal", String.valueOf(luomvalue));
                    intent.putExtra("Index", String.valueOf(Index));
                    intent.putExtra("PrdId", ItemId);
                    intent.putExtra("DelHUomName", HigherUOMname);
                    intent.putExtra("DelLUomName", LowerUOMname);
                    intent.putExtra("calType", calType);
                    intent.putExtra("reason", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                    // intent.putExtra("reason","");
                    setResult(RESULT_OK, intent);
                    finish();

                } else {
//                for (int i = 0; i < batch_list.size(); i++) {
//                    // SalesBatchTableAdapter.updateSerial(serial_batch_List.get(i).getChecked(), serial_batch_List.get(i).getBatch_Code(), HigherUOMnameid, liQty, String.valueOf(adjQty));
//                    SalesBatchTableAdapter.update_Total_qty_serial(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), batch_list.get(i).getChecked());
//                }
                    temp_list.clear();
                    temp_list = TempSerialAdjustDeliveryTableAdapter.getAllBatchDataDelivery(ItemId, calType);
                    Checked = "Y";
                    SalesBatchTableAdapter.UpdateCheckedStatusDelivery(ItemId, "S", "N", "SL", "0", calType);
                    for (int i = 0; i < temp_list.size(); i++) {
                        liQty = 1;
                        SalesBatchTableAdapter.update_Total_qty_serialNwDelivery(temp_list.get(i).getBatch_Code(), String.valueOf(liQty), temp_list.get(i).getDspSerialId(), temp_list.get(i).getChecked(), Trans_type, calType);
                    }
                    String huomvalue = etHigherUom.getText().toString();
                    String luomvalue = etLowerUom.getText().toString();
                    String huomid = sysHUom;
                    String luomid = sysLuomId;
                    Intent intent = new Intent();
                    intent.putExtra("Huom", huomid);
                    intent.putExtra("HuomVal", String.valueOf(huomvalue));
                    intent.putExtra("Luom", luomid);
                    intent.putExtra("LuomVal", String.valueOf(luomvalue));
                    intent.putExtra("Index", String.valueOf(Index));
                    intent.putExtra("PrdId", ItemId);
                    intent.putExtra("DelHUomName", HigherUOMname);
                    intent.putExtra("DelLUomName", LowerUOMname);
                    intent.putExtra("calType", calType);
                    intent.putExtra("reason", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                    //intent.putExtra("reason", "");
                    setResult(RESULT_OK, intent);
                    finish();

                }
            } else {
                if (Integer.parseInt(ActualorderedQty) != ((higheruomqty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUPC(ItemId, HigherUOMnameid))) +
                        (hloweruomqty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUPC(ItemId, LowerUOMnameid))))
                        && reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0")) {
                    //   if ( reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0"))
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason_for_partial_delivery),
                            getResources().getString(R.string.ok), "", "", null);

                } else {
                    if (isPage.equals("Approval")) {
//                    for (int i = 0; i < batch_list.size(); i++) {
//                        // SalesBatchTableAdapter.updateSerial(serial_batch_List.get(i).getChecked(), serial_batch_List.get(i).getBatch_Code(), HigherUOMnameid, liQty, String.valueOf(adjQty));
//                        SalesBatchTableAdapter.update_Total_qty_serial(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), batch_list.get(i).getChecked());
//                    }
                        temp_list.clear();
                        temp_list = TempSerialAdjustDeliveryTableAdapter.getAllBatchDataDelivery(ItemId, calType);
                        Checked = "Y";
                        SalesBatchTableAdapter.UpdateCheckedStatusDelivery(ItemId, "S", "N", "SL", "0", calType);
                        for (int i = 0; i < temp_list.size(); i++) {
                            liQty = 1;
                            SalesBatchTableAdapter.update_Total_qty_serialNwDelivery(temp_list.get(i).getBatch_Code(), String.valueOf(liQty), temp_list.get(i).getDspSerialId(), temp_list.get(i).getChecked(), Trans_type
                                    , calType);
                        }
                        String huomvalue = etHigherUom.getText().toString();
                        String luomvalue = etLowerUom.getText().toString();
                        String huomid = sysHUom;
                        String luomid = sysLuomId;
                        Intent intent = new Intent();
                        intent.putExtra("Huom", huomid);
                        intent.putExtra("HuomVal", String.valueOf(huomvalue));
                        intent.putExtra("Luom", luomid);
                        intent.putExtra("LuomVal", String.valueOf(luomvalue));
                        intent.putExtra("Index", String.valueOf(Index));
                        intent.putExtra("PrdId", ItemId);
                        intent.putExtra("DelHUomName", HigherUOMname);
                        intent.putExtra("DelLUomName", LowerUOMname);
                        intent.putExtra("calType", calType);
                        intent.putExtra("reason", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                        // intent.putExtra("reason","");
                        setResult(RESULT_OK, intent);
                        finish();

                    } else {
                        temp_list.clear();
                        temp_list = TempSerialAdjustDeliveryTableAdapter.getAllBatchDataDelivery(ItemId, calType);
                        Checked = "Y";
                        SalesBatchTableAdapter.UpdateCheckedStatusDelivery(ItemId, "S", "N", "SL", "0", calType);
                        for (int i = 0; i < temp_list.size(); i++) {
                            liQty = 1;
                            SalesBatchTableAdapter.update_Total_qty_serialNwDelivery(temp_list.get(i).getBatch_Code(), String.valueOf(liQty), temp_list.get(i).getDspSerialId(), temp_list.get(i).getChecked(), Trans_type, calType);

                        }
                        String huomvalue = etHigherUom.getText().toString();
                        String luomvalue = etLowerUom.getText().toString();
                        String huomid = sysHUom;
                        String luomid = sysLuomId;
                        Intent intent = new Intent();
                        intent.putExtra("Huom", huomid);
                        intent.putExtra("HuomVal", String.valueOf(huomvalue));
                        intent.putExtra("Luom", luomid);
                        intent.putExtra("LuomVal", String.valueOf(luomvalue));
                        intent.putExtra("Index", String.valueOf(Index));
                        intent.putExtra("PrdId", ItemId);
                        intent.putExtra("DelHUomName", HigherUOMname);
                        intent.putExtra("DelLUomName", LowerUOMname);
                        intent.putExtra("calType", calType);
                        intent.putExtra("reason", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                        //intent.putExtra("reason", "");
                        setResult(RESULT_OK, intent);
                        finish();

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
//        for (int i = 0; i < batch_list.size(); i++) {
//            totalQty = totalQty + Integer.parseInt(batch_list.get(i).getLiQty());
//        }
//        totalQty=TempSerialAdjustDeliveryTableAdapter.getCountNew(ItemId);
        try {
            totalQty = TempSerialAdjustDeliveryTableAdapter.getCountNewDelivery(ItemId, calType);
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

    public Boolean getTotalBatchQty() {
        int totalQty = 0;
        int uomUPCH;
        int uomUPCL;
        String sysHigherQty = etHigherUom.getText().toString();
        String sysLowerQty = etLowerUom.getText().toString();
        String Huom;
        if(sysHigherQty.equals("0")){
            Huom = "0";
        }else {
            Huom =  sysHUom;
        }
        uomUPCH = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, Huom));
        uomUPCL = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId));

        // Count occurrences of "Y" in serial_batch_List
//        for (int i = 0; i < serial_batch_List.size(); i++) {
//            if ("Y".equals(serial_batch_List.get(i).getChecked())) {
//                totalQty++; // Increment count for "Y"
//            }
//        }
//        int count= SalesBatchTableAdapter.getCountNew(ItemId,"S");
        int countnew=TempSerialAdjustDeliveryTableAdapter.getCountNewDelivery(ItemId,calType);
        totalQty=countnew;

        if (uomUPCH > 0 && totalQty % uomUPCH == 0) {
            return true;
        } else {
            if (sysLowerQty.equals("0")) {
                return false;
            } else {
                if(sysHigherQty.equals("0")){
                    int rem = totalQty % uomUPCL;
                    if (rem == 0)
                        return true;
                    else
                        return false;
                }else {
                    int rem = totalQty % uomUPCH;
                    if (rem % uomUPCL == 0)
                        return true;
                    else
                        return false;
                }
            }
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
//    private String getStatus() {
//        // if qty is adjusted status should be 'D', if no qty is altered status should be 'LD'
//        String flag = "N";
////        try {
//            for (int i = 0; i < batch_list.size(); i++) {
//                if (batch_list.get(i).getChecked().equals("Y")) {
//                    flag = "Y";
//                    break;
//                }
//            }
////        }
////        catch (Exception e){
////            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
////        }
//        return flag;
//    }

    private String getStatus() {
        String flag = "N";
        try {
            int tempcount;
            tempcount= TempSerialAdjustDeliveryTableAdapter.getCountNewDelivery(ItemId,calType);
            if (tempcount>0)
                flag = "Y";
            else
                flag = "N";

        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        return flag;

    }


    private void getItemData() {

        batch_list.clear();
//        try{
        ArrayList<BatchArrayList> modelNew = SalesBatchTableAdapter.getAllBatchDataSerial(ItemId);
        if(modelNew.size()>0) {
            for (int i = 0; i < modelNew.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(modelNew.get(i).getBatch_Code());
                data.setBatch_Date(modelNew.get(i).getBatch_Date());
                data.setChecked(modelNew.get(i).getChecked());
                data.setDspSerialId(modelNew.get(i).getDspSerialId());
                data.setTransType(modelNew.get(i).getTransType());
                data.setLiQty(modelNew.get(i).getLiQty());
                batch_list.add(data);
            }
            deliveryEditAdapter.notifyDataSetChanged();
            updateTotal();
        }
        else {
            ArrayList<BatchArrayList> list = StockBatchTableAdapter.getAllBatchDataForSerial(ItemId,"S");
            for (int i = 0; i < list.size(); i++) {
                BatchArrayList model = new BatchArrayList();
                model.setBatch_Code(list.get(i).getBatch_Code());
                model.setBatch_Date(list.get(i).getBatch_Date());
                model.setChecked("N");
                model.setSpec(list.get(i).getSpec());
                model.setItemId(ItemId);
                model.setTransType("SL");
                model.setDspSerialId(list.get(i).getDspSerialId());
                model.setLiQty("0");
                batch_list.add(model);
            }
            SalesBatchTableAdapter.insertAllBatchData(batch_list);
            deliveryEditAdapter.notifyDataSetChanged();
        }
//
//        }
//        catch (Exception e){
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
//        }
//        }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }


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
                iv_un_checked.setEnabled(true);
                iv_un_checked.setAlpha(1.0f);

            } else {
                qtyAddedStatus = "N";
                iv_un_checked.setEnabled(false);
                iv_un_checked.setAlpha(0.5f);
            }
            rvItems = findViewById(R.id.rv_items);
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvItems.setLayoutManager(layoutManager);
            deliveryEditAdapter = new DeliverySalesAdapter(this, batch_list, weighingItem, isPage, qtyAddedStatus, totalQty);
            rvItems.setAdapter(deliveryEditAdapter);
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

    public void updateTotal() {
        try {
            String sysHigherQty = etHigherUom.getText().toString();
            String sysLowerQty = etLowerUom.getText().toString();
            int higherQtyVal = sysHigherQty.isEmpty() ? 0 : Integer.parseInt(sysHigherQty);
            int lowerQtyVal = sysLowerQty.isEmpty() ? 0 : Integer.parseInt(sysLowerQty);
            int adjTotal = 0;

            if (etHigherUom.getText().toString().equals("")) {
                higheruomqty = 0;
            }
            if (etLowerUom.getText().toString().equals("")) {
                hloweruomqty = 0;
            }
            int totalpc = Integer.parseInt(totalPiece);
            int adj = TempSerialAdjustDeliveryTableAdapter.getCountNewDelivery(ItemId, calType);
            Integer totalFinal = (totalpc) - adj;
            Integer totalAdj = adj;
            adjTotal = adj;
            if (higherQtyVal == 0 && lowerQtyVal == 0) {
                Checked = "N";
                iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
            } else if (adj == totalpc) {

                Checked = "Y";
                iv_un_checked.setImageDrawable(getDrawable(R.drawable.selected));

            } else {
                Checked = "N";
                iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));

            }


            String lUom, hUom;
            if (sysHigherQty.equals("0")) {
                hUom = "0";
            } else {
                hUom = sysHUom;
            }
            if (sysLowerQty.equals("0")) {
                lUom = "0";
            } else {
                lUom = sysLuomId;
            }

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();

            if (sysHigherQty.equals("0")) {
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));

                String[] returnArrayL = getLQtyDistribution(uomList, String.valueOf(totalAdj));
                hloweruomqty = Integer.parseInt(returnArrayL[1]);
                LowerUOMname = returnArrayL[3];
                LowerUOMnameid = returnArrayL[0];

            } else {
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, hUom));


                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));

                uomList.addAll(uomList1);


//            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(list.size()));
                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalAdj));
                higheruomqty = Integer.parseInt(returnArrayH[1]);
                HigherUOMname = returnArrayH[3];
                HigherUOMnameid = returnArrayH[0];

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                hloweruomqty = Integer.parseInt(returnArrayL[1]);
                LowerUOMname = returnArrayL[3];
                LowerUOMnameid = returnArrayL[0];
            }

            if (higheruomqty > 0 && hloweruomqty > 0) {
                tvHDelUom.setVisibility(View.VISIBLE);
                tvHDelUom.setText(HigherUOMname + ":" + higheruomqty + " " + LowerUOMname + ":" + hloweruomqty);
            } else if (higheruomqty > 0 && hloweruomqty == 0) {
                tvHDelUom.setVisibility(View.VISIBLE);
                tvHDelUom.setText(HigherUOMname + ":" + higheruomqty);
            } else if (higheruomqty == 0 && hloweruomqty > 0) {
                tvHDelUom.setVisibility(View.VISIBLE);
                tvHDelUom.setText(LowerUOMname + ":" + hloweruomqty);
            } else if (higheruomqty == 0 && hloweruomqty == 0) {
                tvHDelUom.setVisibility(View.GONE);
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

    @Override
    public void SelectionChanged(int pos, int val) {
//        try {
//        if (val == -1) {
//            batch_list.get(pos).setChecked("N");
//            TempSerialAdjustDeliveryTableAdapter.insertAllBatchDataDelivery(
//                    ItemId, batch_list.get(pos).getBatch_Code(), batch_list.get(pos).getDspSerialId(), "0", "N",calType
//            );
//        } else {
//            batch_list.get(pos).setChecked("Y");
//            TempSerialAdjustDeliveryTableAdapter.insertAllBatchDataDelivery(
//                    ItemId, batch_list.get(pos).getBatch_Code(), batch_list.get(pos).getDspSerialId(), "1", "Y",calType
//            );
//        }
//
//        // Update only the changed item
//        new Handler(Looper.getMainLooper()).post(() -> deliveryEditAdapter.notifyItemChanged(pos));
//
//        checkedCount();
//        updateTotal();
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }

        try {
            // Update adj count before making changes
            int adj = TempSerialAdjustDeliveryTableAdapter.getCountNewDelivery(ItemId,calType);
            Log.d("Updated Adj", String.valueOf(adj));


            // **Update selection based on val**
            if (val == -1) {
                batch_list.get(pos).setChecked("N");
                TempSerialAdjustDeliveryTableAdapter.deleteDetaildataserial(
                        batch_list.get(pos).getItemId(),
                        batch_list.get(pos).getBatch_Code(),
                        batch_list.get(pos).getDspSerialId()
                );
                batch_list.get(pos).setLiQty("0");
            } else {
                if(adj==totalCount){
                    showAlertDialog(getResources().getString(R.string.alert),
                            getResources().getString(R.string.already_picked_maximum_quantity_for_this_item),
                            "Ok", "", "", null);
                }
                else{
                    batch_list.get(pos).setChecked("Y");
                    batch_list.get(pos).setLiQty("1");
                    TempSerialAdjustDeliveryTableAdapter.insertAllBatchDataDelivery(
                            ItemId,
                            batch_list.get(pos).getBatch_Code(),
                            batch_list.get(pos).getDspSerialId(),
                            batch_list.get(pos).getLiQty(),
                            batch_list.get(pos).getChecked(),calType
                    );
                }
            }

            // **Recalculate adj count after database update**
            adj = TempSerialAdjustDeliveryTableAdapter.getCountNewDelivery(ItemId,calType);
            Log.d("Updated Adj After", String.valueOf(adj));

            deliveryEditAdapter.notifyItemChanged(pos);
            checkedCount();
            updateTotal();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void checkedCount() {
//        try {
//            ArrayList<BatchArrayList> list = new ArrayList<>();
//            for (int i = 0; i < batch_list.size(); i++) {
//                BatchArrayList model1 = batch_list.get(i);
//                if (model1.getChecked().equals("Y")) {
//                    list.add(model1);
//                }
//            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }



    }

    @Override
    public void SerialData() {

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

    @Override
    protected void onDestroy() {
        if (progressBar != null && progressBar.isShowing()) {
            progressBar.dismiss();
        }
        super.onDestroy();
    }
}