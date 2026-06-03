package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.invoicelisting;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.serialListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.serial.ReturnRequestSerialAdapter;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.RRTempInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestSingleInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnRequestSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class InvoiceRRSerialActivity extends AppCompatActivity implements  CustomAlertDialogOld.OnAlertButtonClickListeners, serialListener {
    View inventView;
    RelativeLayout rl1,rlHigherSection,rlLowerSection;;
    ImageView ivHigherPlus,ivHigherMinus,ivLowerPlus,ivLowerMinus;
    EditText etHigherUom,etLowerUom;
    TextView tvTitle,tvNodata,tvHigherDelQty,tvhigherSysQty,tvLowerSysQty,tvHigherSysQtyUom,tvLowerSysQtyUom,tvTotalCount;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private ArrayList<BatchArrayList> batch_list_done = new ArrayList<>();
    private InvoiceRRSerialAdapter requestSerialAdapter;
    public ProgressBar progressBar;
    Button btDone;
    TextView tvItemCode,tvItemName,tvHDelUom,tvLDelUom,tvLDelUomVal,tvItemDesc,tvHigherUom,tvLowerUom,tvTotalCaseQty,tvTotalPieceQty;
    String isPage,qtyAddedStatus="";
    String ItemId,ItemCode,ItemName,Hqty,Lqty,TransType,customerId;
    String Index;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem,sysHUom,sysHUomName,sysHQty,sysLUom,sysLQty,approvalStatus,higherprice,lowerprice,Pagename,invoicenumber,getLineNumber;
    String LowerUOMname =" ",LowerUOMnameId =" ",lineNumber,lowerUpc,higherUpc,payType,linetotal;
    int higheruomqty;
    int hloweruomqty;
    String HUOM,LUOM;
    String uomName = "";

    ImageView iv_un_checked;
    String Checked = "N";
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;

    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,reasonId="";
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ",totalPiece;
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
            TempReturnRequestSerialAdjustTableAdapter.init(this);
            TempSerialReturnTableAdapter.init(this);
            RRTempInvoiceBatchTableAdapter.init(this);
            TempRestrictedReturnBatchTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_return_request_serial);
            getIntentValues();
            cast();
            initItemsRecylerView(0);
            initValuesToViews();
            ArrayList<BatchArrayList> model1 = RRTempInvoiceBatchTableAdapter.getAllBatchDataNewUncheckedData(ItemId, dspId, "S", invoicenumber, isPage);
            TempSerialReturnTableAdapter.insertRestrictedReturnAllserialDataNew(model1, Checked);
            rvItems.scrollToPosition(0);
            getItemDataPagination(1, "normal");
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
        try {
            TempSerialReturnTableAdapter.deleteTempTable();
            finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("ItemId")) {
            ItemId = getIntent().getStringExtra("ItemId");
            ItemName = getIntent().getStringExtra("ItemName");
            ItemCode = getIntent().getStringExtra("ItemCode");
            sysHQty = getIntent().getStringExtra("vanStockHqty");
            sysLQty = getIntent().getStringExtra("vanStockLqty");
            Hqty = getIntent().getStringExtra("sysHQty");
            Lqty = getIntent().getStringExtra("sysLQty");
            sysHUom = (getIntent().getStringExtra("sysHuomId"));
            sysLUom = (getIntent().getStringExtra("sysLuomId"));
            Index = (getIntent().getStringExtra("Index"));
            TransType = (getIntent().getStringExtra("TransType"));
            customerId= getIntent().getStringExtra("customerId");
            payType= getIntent().getStringExtra("payType");
            linetotal= getIntent().getStringExtra("linetotal");
            invoicenumber= getIntent().getStringExtra("invoicenumber");
            higherprice= getIntent().getStringExtra("higherprice");
            lowerprice= getIntent().getStringExtra("lowerprice");
            Pagename= getIntent().getStringExtra("page");
            isPage = getIntent().getStringExtra("isPage");

        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onResume() {
        super.onResume();
//        getItemData();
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
            iv_un_checked = findViewById(R.id.iv_un_checked);
            rlHigherSection = findViewById(R.id.ll_case_qty);
            rlLowerSection = findViewById(R.id.ll_return_qty2);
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
            tvTitle.setText(getResources().getString(R.string.return_request_serial_detail));
            tvItemName.setText(ItemName);
            tvItemCode.setText(ItemCode);
            HUOM = ItemsUOMTableAdapter.getSingleUomName(sysHUom);
            LUOM = ItemsUOMTableAdapter.getSingleUomName(sysLUom);
            tvHigherUom.setText(HUOM);
            tvLowerUom.setText(LUOM);
            if (Double.parseDouble(Hqty) > 0) {
                etHigherUom.setText(Hqty);
            }
            if (Double.parseDouble(Lqty) > 0) {
                etLowerUom.setText(Lqty);
            }
//        else
//            etLowerUom.setText("0");
            higherUpc = RouteItemsSelUOMTableAdapter.getUPC(ItemId, sysHUom);
            lowerUpc = RouteItemsSelUOMTableAdapter.getUPC(ItemId, sysLUom);
            totalPiece = String.valueOf((Integer.parseInt(sysHQty) * Integer.parseInt(higherUpc)) + (Integer.parseInt(sysLQty) * Integer.parseInt(lowerUpc)));
            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());

            if (Integer.parseInt(sysHQty) > 0) {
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


            if (Integer.parseInt(sysLQty) > 0) {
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
            uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);

            if (!higherqty.equals("") && Integer.parseInt(higherqty) > 0) {
                totalQty = Integer.parseInt(higherqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));


                tvTotalCaseQty.setVisibility(View.VISIBLE);
                tvTotalCaseQty.setText(HUOM + " - " + higherqty);

                if (sysHUom.equals(uomId)) {

                    tvTotalCaseQty.setText(HUOM + " - " + higherqty);
                } else {

                    tvTotalCaseQty.setText(HUOM + " - " + higherqty + " " + "(" + " 1 " + HUOM + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom) + " " + uomName + "    " + higherqty + " " + HUOM + " = " + String.valueOf(totalQty) + "" + uomName + " )");


                }
            } else {
                tvTotalCaseQty.setVisibility(View.GONE);
            }
            if (!lowerQty.equals("") && Integer.parseInt(lowerQty) > 0) {
                totalQtyLower = Integer.parseInt(lowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLUom));


                tvTotalPieceQty.setVisibility(View.VISIBLE);

                tvTotalPieceQty.setText(LUOM + " - " + lowerQty);


                tvTotalPieceQty.setText(LUOM + " - " + lowerQty + " " + "(" + " 1 " + LUOM + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLUom) + " " + uomName + "    " + lowerQty + " " + LUOM + " = " + String.valueOf(totalQtyLower) + "" + uomName + " )");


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
                getItemDataPagination(1, "normal");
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
                TempSerialReturnTableAdapter.deleteTempTable();
                Intent intent = new Intent("backClick");
                intent.putExtra("isBatch", "Y");
                intent.setPackage(getPackageName());
                sendBroadcast(intent);
                finish();
            });
            iv_un_checked.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {

                        if (Checked.equals("N")) {
                            if (!isFinishing() && !progressBar.isShowing()) {
                                progressBar.setCancelable(false);
                                progressBar.show();
                            }

                            new Handler().postDelayed(() -> {
                                try {
                                    // Update Checked to "Y"
                                    Checked = "Y";

                                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.selected));
                                    ArrayList<BatchArrayList> model = RRTempInvoiceBatchTableAdapter.getAllBatchData(ItemId, invoicenumber, "S", customerId);
//                                TempReturnRequestSerialAdjustTableAdapter.insertAllSerailDataChecked(model);
                                    TempSerialReturnTableAdapter.insertRestrictedReturnAllserialData(model, Checked);
                                    getItemDataPagination(1, "normal");

//                                requestSerialAdapter.notifyDataSetChanged();
                                    checkedCount();
                                    updateTotal();
                                } finally {
                                    // Hide ProgressBar after execution
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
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
//                                TempReturnRequestSerialAdjustTableAdapter.deleteDetail();
//                                for (int i = 0; i < batch_list.size(); i++) {
//                                    BatchArrayList model1 = batch_list.get(i);
//                                    model1.setChecked("N");
//                                }
                                    ArrayList<BatchArrayList> model = RRTempInvoiceBatchTableAdapter.getAllBatchData(ItemId, invoicenumber, "S", customerId);
//                                TempReturnRequestSerialAdjustTableAdapter.insertAllSerailDataChecked(model);
                                    TempSerialReturnTableAdapter.insertRestrictedReturnAllserialData(model, Checked);
                                    getItemDataPagination(1, "normal");
//                                requestSerialAdapter.notifyDataSetChanged();
                                    checkedCount();
                                    updateTotal();
                                } finally {
                                    // Hide ProgressBar after execution
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                }
                            }, 500); // Optional delay


                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        }

                    } catch (Exception e) {
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                    }
                }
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
                            String uomUpc = RouteItemsSelUOMTableAdapter.getPrdUomUpc(ItemId, sysHUom);
                            int completeFlag = 0;


                            if (getTotalCount()) {
                                batch_list_done.clear();
                                batch_list_done = TempSerialReturnTableAdapter.getAllBatchDataFinal(ItemId);
                                Checked = "N";
                                RRTempInvoiceBatchTableAdapter.UpdateCheckedStatus(ItemId, Checked, invoicenumber, isPage);
                                for (int i = 0; i < batch_list_done.size(); i++) {
                                    RRTempInvoiceBatchTableAdapter.updateSerialChecked(batch_list_done.get(i).getChecked(), batch_list_done.get(i).getBatchQty(), batch_list_done.get(i).getItemId(), batch_list_done.get(i).getBatch_Code(), invoicenumber, isPage);
                                }
                                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                    progressBar.dismiss();
                                }
//                        Checked = "N";
//                        TempRestrictedReturnBatchTableAdapter.UpdateCheckedStatus(itemId, Checked);

                                for (int i = 0; i < batch_list_done.size(); i++) {
                                    String invnum = invoicenumber;
                                    if (isPage.equals("GR")) {
                                        invnum = invnum.replace("INV", "GCR");
                                    } else {
                                        invnum = invnum.replace("INV", "BCR");
                                    }
                                    BatchArrayListInvoice list = new BatchArrayListInvoice();
                                    list.setBatch_Date(batch_list_done.get(i).getBatch_Date());
                                    list.setBatch_Code(batch_list_done.get(i).getBatch_Code());
                                    list.setBatch_Uom(batch_list_done.get(i).getBatchUomId());
                                    if (batch_list_done.get(i).getChecked().equals("Y")) {
                                        list.setBatchQty("1");
                                    } else {
                                        list.setBatchQty("0");
                                    }
                                    list.setItemId(ItemId);
                                    list.setCusID(customerId);
                                    list.setRequestNumber(batch_list_done.get(i).getInvoiceNumber());
                                    list.setRetType("RE");
                                    list.setSalesNumber(invnum);
                                    list.setPageRetType(isPage);
                                    list.setDelQty("0");
                                    list.setSlbSalId(batch_list_done.get(i).getSlbSalId());
                                    list.setSalId(batch_list_done.get(i).getSalId());
                                    list.setInvoiceNumber(batch_list_done.get(i).getInvoiceNumber());
                                    list.setSpec("S");
                                    list.setChecked(batch_list_done.get(i).getChecked());
                                    list.setWeighingItem("N");
                                    list.setReqId("");
                                    if (!batch_list_done.get(i).getBatchQty().equals("0"))
                                        TempRestrictedReturnBatchTableAdapter.insertRestrictedReturnAllBatchDatas(list);
                                }
                                TempSerialReturnTableAdapter.deleteDetail();
                                Intent intent = new Intent();
                                intent.putExtra("Huom", sysHUom);
                                intent.putExtra("HuomVal", etHigherUom.getText().toString());
                                intent.putExtra("Luom", sysLUom);
                                intent.putExtra("LuomVal", etLowerUom.getText().toString());
                                intent.putExtra("index", String.valueOf(Index));
                                intent.putExtra("PrdId", ItemId);
                                intent.putExtra("DelHUomName", ItemsUOMTableAdapter.getSingleUomName(sysHUom));
                                intent.putExtra("DelLUomName", ItemsUOMTableAdapter.getSingleUomName(sysLUom));
                                intent.putExtra("reqHuomUPC", higherUpc);
                                intent.putExtra("reqLuomUpc", lowerUpc);
                                setResult(RESULT_OK, intent);
                                finish();
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Total_serial_qty_must_be_equal_to_total_qty),
                                        getResources().getString(R.string.ok), "", "", null);
                            }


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
//                            if (((Integer.parseInt(String.valueOf(val + 1)) <Integer.parseInt(sysHQty))) {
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
//                            if ((Integer.parseInt(String.valueOf(val)) <= Integer.parseInt(sysLQty))) {
//                                val = val + 1;
//                                etLowerUom.setText(String.valueOf(val));
//
//                            } else {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
//                                        getResources().getString(R.string.ok), "", "", "");
//                            }
//                        }
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
//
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

                    } else if (((Integer.parseInt(String.valueOf(etHigherUom.getText().toString())) <= Integer.parseInt(sysHQty)))) {
                        updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                    } else if (((Integer.parseInt(String.valueOf(etHigherUom.getText().toString())) > Integer.parseInt(sysHQty)))) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                getResources().getString(R.string.ok), "", "", "");
                        tvTotalCaseQty.setVisibility(View.GONE);
                        tvTotalPieceQty.setVisibility(View.GONE);
                        tvTotalCount.setVisibility(View.GONE);
                        etHigherUom.setText(sysHQty);
                        etHigherUom.setSelection(etHigherUom.getText().length());

                    } else {

                    }
//                updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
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
////                    if(((Integer.parseInt(String.valueOf(etLowerUom.getText().toString())) * Integer.parseInt(lowerUpc)) <= VsPieceVal)){
////
////
////                    }
//                    if(((Integer.parseInt(String.valueOf(etLowerUom.getText().toString()))  <= Integer.parseInt(sysLQty)))){
//
//
//                    }
//                    else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
//                                getResources().getString(R.string.ok),"", "","");
//                        etLowerUom.setText("");
//                        etLowerUom.setSelection(etLowerUom.getText().length());
//                        tvTotalCaseQty.setVisibility(View.GONE);
//                        tvTotalPieceQty.setVisibility(View.GONE);
//                        tvTotalCount.setVisibility(View.GONE);
//                    }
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

                            getItemDataPagination(i, "scroll");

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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    public Boolean getTotalCount() {
        int totalQty = 0;
        try {
            batch_list_done = TempSerialReturnTableAdapter.getAllBatchDataFinal(ItemId);
            for (int i = 0; i < batch_list_done.size(); i++) {
                if (batch_list_done.get(i).getChecked().equals("Y")) {
                    totalQty = totalQty + 1;
                }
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
    private void getItemDataPagination(int count,String type) {
        if (type.equals("normal")) {
            batch_list.clear();
        }

        try {
            ArrayList<BatchArrayList> model = RRTempInvoiceBatchTableAdapter.getBatchDataPagination(ItemId, count, invoicenumber, isPage);
//        if(model.size()>0) {
            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setItemId(model.get(i).getItemId());
                data.setSpec(model.get(i).getSpec());
                data.setTransType(model.get(i).getTransType());
                data.setChecked(model.get(i).getIsChecked());
                if (model.get(i).getBatch_Uom().equals("")) {
                    data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
                } else {
                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                }
                data.setSysQty(model.get(i).getSysQty());
                data.setAdjQty("0");
                if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && (String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0")))
                    data.setLiQty("0");
                else
                    data.setLiQty(model.get(i).getLiQty());
                if (!model.get(i).getSysQty().equals("0"))
                    batch_list.add(data); //saving data into arraylist
            }
            requestSerialAdapter.notifyDataSetChanged();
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

    private void getItemData() {

        try {
            batch_list.clear();
            ArrayList<BatchArrayList> model = ReturnRequestSingleInvoiceBatchTableAdapter.getBatchData(ItemId);
//        if(model.size()>0) {
            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setItemId(model.get(i).getItemId());
                data.setSpec(model.get(i).getSpec());
                data.setChecked(model.get(i).getIsChecked());
                if (model.get(i).getBatch_Uom().equals("")) {
                    data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
                } else {
                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                }
                data.setSysQty(model.get(i).getSysQty());
                data.setAdjQty("0");
                if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && ( String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0")))
                    data.setLiQty("0");
                else
                    data.setLiQty(model.get(i).getLiQty());
                if (!model.get(i).getSysQty().equals("0"))
                    batch_list.add(data); //saving data into arraylist
            }
            requestSerialAdapter.notifyDataSetChanged();

            updateTotal();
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
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvItems.setLayoutManager(layoutManager);
            requestSerialAdapter = new InvoiceRRSerialAdapter(this, batch_list, ItemId, isPage, qtyAddedStatus, totalQty);
            rvItems.setAdapter(requestSerialAdapter);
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
            // sp_Reason.setSelection(0);
            String upc = "";
            int total = 0;
            int adjTotal = 0;
            int picQtyAdj = 0, picLowerAdj = 0;
            int picQty = 0, picLowerQty = 0;

            int adj = TempSerialReturnTableAdapter.getCountNew(ItemId, invoicenumber);
            total = adj;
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
                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(sysHUom);
                HigherUOMnameId = sysHUom;
                hloweruomqty = picLowerQty;
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(sysLUom);
                LowerUOMnameId = sysLUom;
                Adjhigheruomqty = picQtyAdj;
                AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(sysHUom);
                AdjHigherUOMnameId = sysHUom;

                Adjhloweruomqty = picLowerAdj;
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(LowerUOMname);
                AdjLowerUOMnameId = sysLUom;

            }
            adjTotal = Integer.parseInt(totalPiece) - total;

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemId));


            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total));
            higheruomqty = Integer.parseInt(returnArrayH[1]);
            HigherUOMnameId = (returnArrayH[0]);
            HigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(HigherUOMnameId);


            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
            hloweruomqty = Integer.parseInt(returnArrayL[1]);
            LowerUOMnameId = (returnArrayL[0]);
            LowerUOMname = ItemsUOMTableAdapter.getUomNameFromID(LowerUOMnameId);


            String[] returnArrayHadj = getQtyDistribution(uomList, String.valueOf(adjTotal));
            Adjhigheruomqty = Integer.parseInt(returnArrayHadj[1]);
            AdjHigherUOMnameId = (returnArrayHadj[0]);
            AdjHigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(AdjHigherUOMnameId);


            String[] returnArrayLadj = getLQtyDistribution(uomList, returnArrayHadj[2]);
            Adjhloweruomqty = Integer.parseInt(returnArrayLadj[1]);
            AdjLowerUOMnameId = (returnArrayLadj[0]);
            AdjLowerUOMname = ItemsUOMTableAdapter.getUomNameFromID(AdjLowerUOMnameId);


            if (higheruomqty == 0) {
                tvHDelUom.setVisibility(View.GONE);
                tvHigherDelQty.setVisibility(View.GONE);
            } else {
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

//            if (!isDataChangeInAddNew()) {
//                sp_Reason.setEnabled(false);
//                sp_Reason.setAlpha(0.5f);
//            } else {
//                sp_Reason.setEnabled(true);
//                sp_Reason.setAlpha(1.0f);
//            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }



    }

    private void checkedCount() {
        try {
            ArrayList<BatchArrayList> list = RRTempInvoiceBatchTableAdapter.getAllBatchData(ItemId, invoicenumber, "S", customerId);
            int Count = (list.size());

            int CheckCount = TempSerialReturnTableAdapter.getCountNew(ItemId, invoicenumber);


            if (Count == CheckCount) {
                Checked = "Y";
                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));

            } else {
                Checked = "N";
                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }





//        try {
//            ArrayList<BatchArrayList> list = new ArrayList<>();
//            for (int i = 0; i < batch_list.size(); i++) {
//                BatchArrayList model1 = batch_list.get(i);
//                if (model1.getChecked().equals("Y")) {
//                    list.add(model1);
//                }
//            }
//            int Count = (list.size());
//            if (Count == batch_list.size()) {
//                Checked = "Y";
//                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
//
//            } else {
//                Checked = "N";
//                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
//            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }



    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void SelectionChanged(int pos, int val) {
        try {
            if (val == -1) {
                batch_list.get(pos).setChecked("N");
                batch_list.get(pos).setLiQty("0");
                TempSerialReturnTableAdapter.deleteDetaildataserial(ItemId,batch_list.get(pos).getBatch_Code());
            } else {
                batch_list.get(pos).setChecked("Y");
                batch_list.get(pos).setLiQty("1");
                batch_list.get(pos).setSysQty("1");
                TempSerialReturnTableAdapter.insertAllSerailData(batch_list.get(pos));
            }
            requestSerialAdapter.notifyItemChanged(pos);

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

    @Override
    public void SerialData() {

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


}