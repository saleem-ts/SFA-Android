package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.restrictedserial;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch.ResReturnSerialListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnserial.OpenReturnSerialAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnserial.ReturnSerialListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnserial.SelectExpiryDateSerialFragment;
import com.product.sfa.customer.customeroperation.salesjob.schedulereturnbatch.ReturnBatchListener;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.serial.SerialBatchAdapter;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchTableAdapter;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RestrictedReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

public class RestrictedReturnSerialActivity extends AppCompact implements ReturnBatchListener, ResReturnSerialListener, CustomAlertDialogOld.OnAlertButtonClickListeners {

    RelativeLayout rl_Back, rlSerialWise;
    RecyclerView rvSerialBatch;
    TextView tvTitle, tvItemCode, tvTotalReqQty, tvItemName, tvSpec, tvPcCount, tvReqHUom, tvReqHQTy, tvRtnHUom, tvRtnHQty, tvReqLUom, tvReqLQty, tvTotalHQty, tvTotalHUom, tvTotalLUom, tvTotalLQty;
    View inventView;
    ImageView iv_un_checked;
    String Checked = "N", Status, customer_id, isPage, index;
    Button btn_Done;
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    public ProgressBar progressBar;
    int i = 1;
    int totalReqQty = 0;
    int totalAvailQty = 0;
    private ArrayList<BatchArrayListInvoice> batch_list = new ArrayList<>();
    private ArrayList<BatchArrayListInvoice> batch_list_done = new ArrayList<>();
    String requestId, itemId, itemCode, ItemName, reqHUom, reqHUomName, reqHQty, reqLuomName, reqLuomId, reqLQty, Index, requestNumber, invoiceId, PageName, imageAsBase64, reqHuomUPC, reqLuomUpc, payment_type, higherReturnPrice, reasonName, page, imagePath;
    String delNoteId, retType, delNumber, Disc, caseElgQty, pieceElgQty, prmId,prn_trn_Id, lowerReturnPrice, spec,weighingItem;
    // private ArrayList<SerialBatchDataModel> serial_batch_List = new ArrayList<>();
    private RestrictedReturnSerialAdapter serial_batch_Adapter;
    String HigherUOMname = " ", HigherUOMnameAdj = " ", sysHigherQty, sysLowerQty, sysHigherUom, sysLowerUom, sysHigherUomName;
    String HigherUOMnameid = " ", HigherUOMnameidAdj = " ", reasonId = "";
    String LowerUOMname = " ", LowerUOMnameAdj = " ";
    String LowerUOMnameid = " ", LowerUOMnameidAdj = " ";
    int higheruomqty, higheruomqtyAdj;
    int hloweruomqty, hloweruomqtyAdj;
    int totalPicQty = 0;
    String[] batchCode = {"B123456", "B657899"};
    String[] batchDate = {"12/12/2023", "1/1/2023"};
    String[] checked = {"N", "N"};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            TempSerialReturnTableAdapter.init(this);
            TempSerialReturnTableAdapter.deleteDetail();
            TempRestrictedReturnBatchTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RestrictedReturnBatchDataTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            TempSerialAdjustTableAdapter.init(this);
            TempRestrictedReturnTableAdapter.init(this);
            TempSerialAdjustTableAdapter.deleteDetail();
            SalesTransactionHeaderTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            setContentView(R.layout.activity_restricted_return_serial);
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecyclerView();
//        ArrayList<BatchArrayListInvoice> model1 = RestrictedReturnBatchDataTableAdapter.getAllSerialDataUnchecked(itemId,"S");
//        TempSerialAdjustTableAdapter.insertAllBatchDataUpdatedRestrictedReturn(model1);
            lisners();
            rvSerialBatch.scrollToPosition(0);
            getBatchDataPagination(1, "normal");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getBatchDataPagination(int count,String type) {
        try {
            if (page.equals("returnAdapter")) {
                getItemDataConfirmPagination(count, type);
            } else {
                getItemDataPagination(count, type);
            }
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
            rl_Back = inventView.findViewById(R.id.rl_back);
            tvTitle = inventView.findViewById(R.id.tv_activity_title);
            tvSpec = findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
            tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
            rlSerialWise = findViewById(R.id.rlAddSerial);
            iv_un_checked = findViewById(R.id.iv_un_checked);
            btn_Done = findViewById(R.id.btn_done_loadin_batch);
            tvReqHQTy = findViewById(R.id.tvUOMval);
            tvReqHUom = findViewById(R.id.tvUom);
            tvReqLUom = findViewById(R.id.tvLUom);
            tvReqLQty = findViewById(R.id.tvLUOMval);
            tvTotalHUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvTotalHQty = findViewById(R.id.tv_total_load_qty_Uom_count);
            tvTotalLUom = findViewById(R.id.tv_total_load_qty_Uom1);
            tvTotalLQty = findViewById(R.id.tv_total_load_qty_Uom_count1);
            tvTotalLUom = findViewById(R.id.tv_total_load_qty_Uom1);
            tvTotalLQty = findViewById(R.id.tv_total_load_qty_Uom_count1);
            tvTotalReqQty = findViewById(R.id.tv_total_batch_qtys);
            progressBar = new ProgressBar(this);
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void getIntentValues() {
        try {
            if (getIntent().hasExtra("ItemName")) {
                ItemName = getIntent().getStringExtra("ItemName");
                itemCode = getIntent().getStringExtra("ItemCode");
                spec = getIntent().getStringExtra("spec");
                reqHUom = getIntent().getStringExtra("reqHuom");
                reqLuomName = getIntent().getStringExtra("reqLuomName");
                reqLuomId = getIntent().getStringExtra("reqLuomId");
                reqHQty = getIntent().getStringExtra("reqHQty");
                reqLQty = getIntent().getStringExtra("reqLQty");
                itemId = getIntent().getStringExtra("ItemId");
                reqHUomName = getIntent().getStringExtra("reqHuomName");
                index = getIntent().getStringExtra("index");
                customer_id = getIntent().getStringExtra("customer_id");
                requestNumber = getIntent().getStringExtra("requestNumber");
                invoiceId = getIntent().getStringExtra("invoiceId");
                isPage = getIntent().getStringExtra("isPage");
                reasonId = getIntent().getStringExtra("reasonId");
                requestId = getIntent().getStringExtra("requestId");
                imageAsBase64 = getIntent().getStringExtra("imageAsBase64");
                reqHuomUPC = getIntent().getStringExtra("reqHuomUPC");
                reqLuomUpc = getIntent().getStringExtra("reqLuomUpc");
                payment_type = getIntent().getStringExtra("payment_type");
                higherReturnPrice = getIntent().getStringExtra("higherReturnPrice");
                imagePath = getIntent().getStringExtra("imageFilePath");
                page = getIntent().getStringExtra("page");
                PageName = getIntent().getStringExtra("PageName");
                reasonName = getIntent().getStringExtra("reasonName");
                retType = getIntent().getStringExtra("retType");
                lowerReturnPrice = getIntent().getStringExtra("lowerReturnPrice");
                delNumber = getIntent().getStringExtra("delNumber");
                caseElgQty = getIntent().getStringExtra("caseElgQty");
                pieceElgQty = getIntent().getStringExtra("pieceElgQty");
                prmId = getIntent().getStringExtra("prmId");
                Disc = getIntent().getStringExtra("Disc");
                delNoteId = getIntent().getStringExtra("delNoteId");
                retType = getIntent().getStringExtra("retType");
                prn_trn_Id = getIntent().getStringExtra("prn_trn_Id");
                weighingItem = getIntent().getStringExtra("weighingItem");
            } else {
                throw new RuntimeException("No customerID has been send via intent");
            }
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void initValuesToViews() {
        try {
            tvTitle.setText(getResources().getString(R.string.Serial_Detail));
            tvItemCode.setText(RouteItemsTableAdapter.getSingleItemCode(itemId));
            tvItemName.setText(ItemName);
            tvReqHUom.setText(reqHUomName);
            tvReqHQTy.setText(reqHQty);
            tvReqLUom.setText(reqLuomName);
            tvReqLQty.setText(reqLQty);
            if (reqLQty.equals("0") || reqLQty.contains("0.00")) {
                tvReqLQty.setVisibility(View.GONE);
                tvReqLUom.setVisibility(View.GONE);
                tvTotalLQty.setVisibility(View.GONE);
                tvTotalLUom.setVisibility(View.GONE);
            } else {
                tvReqLQty.setVisibility(View.VISIBLE);
                tvReqLUom.setVisibility(View.VISIBLE);
                tvTotalLQty.setVisibility(View.VISIBLE);
                tvTotalLUom.setVisibility(View.VISIBLE);
            }

            if (page.equals("returnAdapter")) {
                btn_Done.setVisibility(View.INVISIBLE);
                rlSerialWise.setVisibility(View.INVISIBLE);
                iv_un_checked.setVisibility(View.INVISIBLE);
            } else {
                btn_Done.setVisibility(View.VISIBLE);
                rlSerialWise.setVisibility(View.INVISIBLE);
                iv_un_checked.setVisibility(View.VISIBLE);
            }


//            if (isPage.equals("pending")) {
//                btDone.setVisibility(View.GONE);
//                rlBatchWise.setVisibility(View.GONE);
//            } else {
//                if ((invoiceId.equals("") || invoiceId.equals("0"))) {
//                    rlBatchWise.setVisibility(View.VISIBLE);
//                    btDone.setVisibility(View.VISIBLE);
//                }
//            }

            totalReqQty = (Integer.parseInt(reqHQty)) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)) +
                    Integer.parseInt(reqLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));


            tvTotalReqQty.setText(String.valueOf(totalReqQty));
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
            if (page.equals("returnAdapter")) {
                Intent intent = new Intent();
                intent.putExtra("AdjHuom", HigherUOMnameidAdj);
                intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
                intent.putExtra("AdjLuom", LowerUOMnameidAdj);
                intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
                intent.putExtra("PrdId", itemId);
                intent.putExtra("reasonId", reasonId);
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("ItemName", ItemName);
                if (Integer.parseInt(reqHQty) <= 0 && Integer.parseInt(reqLQty) > 0) {
                    intent.putExtra("higherReturnPrice", higherReturnPrice);
                    intent.putExtra("lowerReturnPrice", lowerReturnPrice);
                    intent.putExtra("reqHuomUPC", reqHuomUPC);
                    intent.putExtra("reqLuomUpc", reqLuomUpc);
                    intent.putExtra("Huom", "0");
                    intent.putExtra("HuomVal", String.valueOf(0));
                    intent.putExtra("Luom", HigherUOMnameid);
                    intent.putExtra("LuomVal", String.valueOf(higheruomqty));
                    intent.putExtra("DelHUomName", "");
                    intent.putExtra("DelLUomName", HigherUOMname);
                    TempRestrictedReturnTableAdapter.updateQtySerial(itemId, "0", HigherUOMnameid, "0", String.valueOf(higheruomqty), delNumber, PageName, "S");
                } else if (Integer.parseInt(reqHQty) > 0 && Integer.parseInt(reqLQty) > 0) {
                    intent.putExtra("higherReturnPrice", higherReturnPrice);
                    intent.putExtra("lowerReturnPrice", lowerReturnPrice);
                    intent.putExtra("reqHuomUPC", reqHuomUPC);
                    intent.putExtra("reqLuomUpc", reqLuomUpc);
                    intent.putExtra("Huom", HigherUOMnameid);
                    intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                    intent.putExtra("Luom", LowerUOMnameid);
                    intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                    intent.putExtra("DelHUomName", HigherUOMname);
                    intent.putExtra("DelLUomName", LowerUOMname);
                    TempRestrictedReturnTableAdapter.updateQtySerial(itemId, HigherUOMnameid, LowerUOMnameid, String.valueOf(higheruomqty), String.valueOf(hloweruomqty), delNumber, PageName, "S");
                } else if (Integer.parseInt(reqHQty) > 0 && Integer.parseInt(reqLQty) <= 0) {
                    intent.putExtra("higherReturnPrice", higherReturnPrice);
                    intent.putExtra("lowerReturnPrice", lowerReturnPrice);
                    intent.putExtra("reqHuomUPC", reqHuomUPC);
                    intent.putExtra("reqLuomUpc", "0");
                    intent.putExtra("Huom", HigherUOMnameid);
                    intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                    intent.putExtra("Luom", "0");
                    intent.putExtra("LuomVal", String.valueOf(0));
                    intent.putExtra("DelHUomName", HigherUOMname);
                    intent.putExtra("DelLUomName", "");
                    TempRestrictedReturnTableAdapter.updateQtySerial(itemId, HigherUOMnameid, "0", String.valueOf(higheruomqty), "0", delNumber, PageName, "S");
                }

                intent.putExtra("delNumber", delNumber);
                intent.putExtra("reasonName", reasonName);
                intent.putExtra("spec", "S");
                intent.putExtra("prmId", prmId);
                intent.putExtra("Disc", Disc);
                intent.putExtra("delNoteId", delNoteId);
                intent.putExtra("caseElgQty", caseElgQty);
                intent.putExtra("pieceElgQty", pieceElgQty);
                intent.putExtra("weighingItem", weighingItem);
                if (imagePath != null && !imagePath.isEmpty()) {
                    intent.putExtra("receiptImage", getImageByteArray(imagePath));
                }
                setResult(RESULT_OK, intent);
                finish();
            } else {
                showAlertDialog("", getResources().getString(R.string.All_changes_will_be_discarded_Do_you_want_to_continue) +
                        "", getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void lisners() {
        try {
            rl_Back.setOnClickListener(view -> {
                if (page.equals("returnAdapter")) {
                    Intent intent = new Intent();
                    intent.putExtra("AdjHuom", HigherUOMnameidAdj);
                    intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
                    intent.putExtra("AdjLuom", LowerUOMnameidAdj);
                    intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
                    intent.putExtra("PrdId", itemId);
                    intent.putExtra("reasonId", reasonId);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("ItemName", ItemName);
                    if (Integer.parseInt(reqHQty) <= 0 && Integer.parseInt(reqLQty) > 0) {
                        intent.putExtra("higherReturnPrice", higherReturnPrice);
                        intent.putExtra("lowerReturnPrice", lowerReturnPrice);
                        intent.putExtra("reqHuomUPC", reqHuomUPC);
                        intent.putExtra("reqLuomUpc", reqLuomUpc);
                        intent.putExtra("Huom", "0");
                        intent.putExtra("HuomVal", String.valueOf(0));
                        intent.putExtra("Luom", HigherUOMnameid);
                        intent.putExtra("LuomVal", String.valueOf(higheruomqty));
                        intent.putExtra("DelHUomName", "");
                        intent.putExtra("DelLUomName", HigherUOMname);
                        TempRestrictedReturnTableAdapter.updateQtySerial(itemId,"0",HigherUOMnameid, "0", String.valueOf(higheruomqty), delNumber, PageName, "S");
                    } else if (Integer.parseInt(reqHQty) > 0 && Integer.parseInt(reqLQty) > 0) {
                        intent.putExtra("higherReturnPrice", higherReturnPrice);
                        intent.putExtra("lowerReturnPrice", lowerReturnPrice);
                        intent.putExtra("reqHuomUPC", reqHuomUPC);
                        intent.putExtra("reqLuomUpc", reqLuomUpc);
                        intent.putExtra("Huom", HigherUOMnameid);
                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                        intent.putExtra("Luom", LowerUOMnameid);
                        intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                        intent.putExtra("DelHUomName", HigherUOMname);
                        intent.putExtra("DelLUomName", LowerUOMname);
                        TempRestrictedReturnTableAdapter.updateQtySerial(itemId,HigherUOMnameid,LowerUOMnameid, String.valueOf(higheruomqty), String.valueOf(hloweruomqty), delNumber, PageName, "S");
                    } else if (Integer.parseInt(reqHQty) > 0 && Integer.parseInt(reqLQty) <= 0) {
                        intent.putExtra("higherReturnPrice", higherReturnPrice);
                        intent.putExtra("lowerReturnPrice", lowerReturnPrice);
                        intent.putExtra("reqHuomUPC", reqHuomUPC);
                        intent.putExtra("reqLuomUpc", "0");
                        intent.putExtra("Huom", HigherUOMnameid);
                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                        intent.putExtra("Luom", "0");
                        intent.putExtra("LuomVal", String.valueOf(0));
                        intent.putExtra("DelHUomName", HigherUOMname);
                        intent.putExtra("DelLUomName", "");
                        TempRestrictedReturnTableAdapter.updateQtySerial(itemId,HigherUOMnameid,"0", String.valueOf(higheruomqty), "0", delNumber, PageName, "S");
                    }

                    intent.putExtra("delNumber", delNumber);
                    intent.putExtra("reasonName", reasonName);
                    intent.putExtra("spec", "S");
                    intent.putExtra("prmId", prmId);
                    intent.putExtra("Disc", Disc);
                    intent.putExtra("delNoteId", delNoteId);
                    intent.putExtra("caseElgQty", caseElgQty);
                    intent.putExtra("pieceElgQty", pieceElgQty);
                    intent.putExtra("weighingItem", weighingItem);
                    if (imagePath != null && !imagePath.isEmpty()) {
                        intent.putExtra("receiptImage", getImageByteArray(imagePath));
                    }
                    setResult(RESULT_OK, intent);
                    finish();
                } else {
                    showAlertDialog("", getResources().getString(R.string.All_changes_will_be_discarded_Do_you_want_to_continue) +
                            "",  getResources().getString(R.string.yes),  getResources().getString(R.string.no), "back", "");
                }
            });
            rlSerialWise.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        if (getTotalCount()) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Already_picked_maximum_quantity_for_this_item), getResources().getString(R.string.ok), "", "", "");

                        } else {
                            String invoiceNumber = SalesTransactionHeaderTableAdapter.getInvoiceNumber();
                            if (PageName.equals("GR")) {
                                invoiceNumber = invoiceNumber.replace("INV", "GCR");
                            } else {
                                invoiceNumber = invoiceNumber.replace("INV", "BCR");
                            }
                            SelectExpiryDateSerialFragment confirmDialog = new SelectExpiryDateSerialFragment();
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("itemId", itemId);
                            bundle2.putString("retUom", reqHUom);
                            bundle2.putString("cusId", customer_id);
                            bundle2.putString("itemId", itemId);
                            bundle2.putString("HUom", reqHUom);
                            bundle2.putString("retType", retType);
                            bundle2.putString("cusId", customer_id);
                            bundle2.putString("requestNumber", requestNumber);
                            bundle2.putString("requestId", requestId);
                            bundle2.putString("PageName", PageName);
                            bundle2.putString("invoiceNumber", invoiceNumber);
                            // bundle2.putString("HUom", reqHUom);
                            confirmDialog.setArguments(bundle2);
                            confirmDialog.show(getSupportFragmentManager(), "return");
                        }
                    } catch (Exception e) {
                        showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
                    }

                }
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
                                    ArrayList<BatchArrayListInvoice> model;
                                    if (page.equals("returnAdapter")) {
                                        model = TempRestrictedReturnBatchTableAdapter.getAllBatchData(itemId, delNumber, "S", customer_id, PageName);
                                    } else
                                    {
                                        model = RestrictedReturnBatchDataTableAdapter.getAllSerialData(itemId, delNumber, "S", customer_id,"N");
                                    }
                                    TempSerialReturnTableAdapter.insertRestrictedReturnAllBatchDataNew(model,Checked);
                                    getItemDataPagination(1,"normal");

                                    checkedCount();
                                    updateTotal();
                                } finally {
                                    // Hide ProgressBar after execution
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                }
                            }, 500); // Optional delay
                        }

                        else {
                            if (!(isFinishing()) && !progressBar.isShowing()) {
                                progressBar.setCancelable(false);
                                progressBar.show();
                            }
                            new Handler().postDelayed(() -> {
                                try {

                                    Checked = "N";
                                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
                                    ArrayList<BatchArrayListInvoice> model;
                                    if (page.equals("returnAdapter")) {
                                        model = TempRestrictedReturnBatchTableAdapter.getAllBatchData(itemId, delNumber, "S", customer_id, PageName);
                                    } else
                                    {
                                        model = RestrictedReturnBatchDataTableAdapter.getAllSerialData(itemId, delNumber, "S", customer_id,"N");
                                    }
                                    TempSerialReturnTableAdapter.insertRestrictedReturnAllBatchDataNew(model,Checked);
                                    getItemDataPagination(1,"normal");

                                    checkedCount();
                                    updateTotal();
                                } finally {
                                    // Hide ProgressBar after execution
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                }
                            }, 500); // Optional delay


                        }

                    }
                    catch (Exception e) {
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                    }
                }
            });
//            btn_Done.setOnClickListener(v -> {
//                try {
//                    if (batch_list.size() > 0) {
//                        if ((invoiceId.equals("") || invoiceId.equals("0"))) {
//                            if (isExcess()) {
//                                if (spinnerReason.get(spReason.getSelectedItemPosition()).getId().equals("0")) {
//                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
//                                } else {
//                                    saveData();
////
//                                    Intent intent = new Intent();
//                                    intent.putExtra("Huom", HigherUOMnameid);
//                                    intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                                    intent.putExtra("Luom", LowerUOMnameid);
//                                    intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
//                                    intent.putExtra("AdjHuom", HigherUOMnameidAdj);
//                                    intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
//                                    intent.putExtra("AdjLuom", LowerUOMnameidAdj);
//                                    intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
//                                    intent.putExtra("Index", String.valueOf(Index));
//                                    intent.putExtra("PrdId", itemId);
//                                    intent.putExtra("DelHUomName", HigherUOMname);
//                                    intent.putExtra("DelLUomName", LowerUOMname);
//                                    intent.putExtra("reqHuomUPC", reqHuomUPC);
//                                    intent.putExtra("reqLuomUpc", reqLuomUpc);
//                                    intent.putExtra("reasonId", reasonId);
//                                    intent.putExtra("payment_type", payment_type);
//                                    intent.putExtra("customer_id", customer_id);
//                                    intent.putExtra("ItemName", ItemName);
//                                    intent.putExtra("higherReturnPrice", higherReturnPrice);
//                                    intent.putExtra("reasonName", reasonName);
//                                    intent.putExtra("spec", spec);
//                                    if (imagePath != null && !imagePath.isEmpty()) {
//                                        intent.putExtra("receiptImage", getImageByteArray(imagePath));
//                                    }
//                                    setResult(RESULT_OK, intent);
//                                    finish();
//                                }
//                            } else {
//                                saveData();
//                                Intent intent = new Intent();
//                                intent.putExtra("Huom", HigherUOMnameid);
//                                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                                intent.putExtra("Luom", LowerUOMnameid);
//                                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
//                                intent.putExtra("AdjHuom", HigherUOMnameidAdj);
//                                intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
//                                intent.putExtra("AdjLuom", LowerUOMnameidAdj);
//                                intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
//                                intent.putExtra("Index", String.valueOf(Index));
//                                intent.putExtra("PrdId", itemId);
//                                intent.putExtra("DelHUomName", HigherUOMname);
//                                intent.putExtra("DelHUomName", LowerUOMname);
//                                intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
//                                setResult(RESULT_OK, intent);
//                                finish();
//                            }
//                        }
//                    } else {
//                        finish();
//                    }
//                } catch (Exception e) {
//                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
//                }
//            });
            btn_Done.setOnClickListener(view -> {
                try {
                    if (page.equals("returnAdapter")) {
                        Intent intent = new Intent();
                        intent.putExtra("AdjHuom", HigherUOMnameidAdj);
                        intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
                        intent.putExtra("AdjLuom", LowerUOMnameidAdj);
                        intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
//                        intent.putExtra("Index", String.valueOf(Index));
                        intent.putExtra("PrdId", itemId);
                        intent.putExtra("reasonId", reasonId);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("ItemName", ItemName);
                        if (Integer.parseInt(reqHQty) <= 0 && Integer.parseInt(reqLQty) > 0) {
                            intent.putExtra("higherReturnPrice", higherReturnPrice);
                            intent.putExtra("lowerReturnPrice", lowerReturnPrice);
                            intent.putExtra("reqHuomUPC", reqHuomUPC);
                            intent.putExtra("reqLuomUpc", reqLuomUpc);
                            intent.putExtra("Huom", "0");
                            intent.putExtra("HuomVal", String.valueOf(0));
                            intent.putExtra("Luom", HigherUOMnameid);
                            intent.putExtra("LuomVal", String.valueOf(higheruomqty));
                            intent.putExtra("DelHUomName", "");
                            intent.putExtra("DelLUomName", HigherUOMname);
                            TempRestrictedReturnTableAdapter.updateQtySerial(itemId,"0",HigherUOMnameid, "0", String.valueOf(higheruomqty), delNumber, PageName, "S");
                        } else if (Integer.parseInt(reqHQty) > 0 && Integer.parseInt(reqLQty) > 0) {
                            intent.putExtra("higherReturnPrice", higherReturnPrice);
                            intent.putExtra("lowerReturnPrice", lowerReturnPrice);
                            intent.putExtra("reqHuomUPC", reqHuomUPC);
                            intent.putExtra("reqLuomUpc", reqLuomUpc);
                            intent.putExtra("Huom", HigherUOMnameid);
                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                            intent.putExtra("Luom", LowerUOMnameid);
                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                            intent.putExtra("DelHUomName", HigherUOMname);
                            intent.putExtra("DelLUomName", LowerUOMname);
                            TempRestrictedReturnTableAdapter.updateQtySerial(itemId,HigherUOMnameid,LowerUOMnameid, String.valueOf(higheruomqty), String.valueOf(hloweruomqty), delNumber, PageName, "S");
                        } else if (Integer.parseInt(reqHQty) > 0 && Integer.parseInt(reqLQty) <= 0) {
                            intent.putExtra("higherReturnPrice", higherReturnPrice);
                            intent.putExtra("lowerReturnPrice", lowerReturnPrice);
                            intent.putExtra("reqHuomUPC", reqHuomUPC);
                            intent.putExtra("reqLuomUpc", "0");
                            intent.putExtra("Huom", HigherUOMnameid);
                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                            intent.putExtra("Luom", "0");
                            intent.putExtra("LuomVal", String.valueOf(0));
                            intent.putExtra("DelHUomName", HigherUOMname);
                            intent.putExtra("DelLUomName", "");
                            TempRestrictedReturnTableAdapter.updateQtySerial(itemId,HigherUOMnameid,"0", String.valueOf(higheruomqty), "0", delNumber, PageName, "S");
                        }

                        intent.putExtra("delNumber", delNumber);
                        intent.putExtra("reasonName", reasonName);
                        intent.putExtra("spec", "S");
                        intent.putExtra("prmId", prmId);
                        intent.putExtra("Disc", Disc);
                        intent.putExtra("delNoteId", delNoteId);
                        intent.putExtra("caseElgQty", caseElgQty);
                        intent.putExtra("pieceElgQty", pieceElgQty);
                        intent.putExtra("weighingItem", weighingItem);
                        if (imagePath != null && !imagePath.isEmpty()) {
                            intent.putExtra("receiptImage", getImageByteArray(imagePath));
                        }
                        setResult(RESULT_OK, intent);
                        finish();
                    } else {
                        if (!(isFinishing()) && !progressBar.isShowing()) {
                            progressBar.setCancelable(false);
                            progressBar.show();
                        }
//                    if (totalReqQty == totalPicQty) {
                        if (getTotalCount()) {
//                        if (batch_list.size() > 0) {
//                            if (ReturnBatchDataTableAdapter.getAllOpenBatchData(itemId, "Y", customer_id).size() <= 0) {
//                                for (int i = 0; i < batch_list.size(); i++) {
////                                        String batchNumber = "";
//
////                                        batchNumber = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS) + i;
//                                    BatchArrayList list = new BatchArrayList();
//                                    list.setBatch_Date(batch_list.get(i).getBatch_Date());
//                                    list.setBatchQty(batch_list.get(i).getBatchQty());
//                                    list.setBatch_Uom(batch_list.get(i).getBatchUomId());
//                                    list.setItemId(itemId);
//                                    list.setBatch_Code(batch_list.get(i).getBatch_Code());
//                                    list.setCusID(customer_id);
//                                    list.setRequestNumber(requestNumber);
//                                    list.setDelQty(batch_list.get(i).getDelQty());
//                                    list.setSpec("Y");
//                                    list.setChecked("N");
//                                    list.setReqId(requestId);
//                                    ReturnBatchDataTableAdapter.insertAllBatchData(list);
//                                }
//                            } else {
//                        for (int i = 0; i < batch_list.size(); i++) {
//                            TempOpenReturnBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatchQty(), "0", itemId, batch_list.get(i).getBatch_Code(), "S");
//                        }
//                            }

                            batch_list.clear();
                            batch_list = TempSerialReturnTableAdapter.getAllBatchData(itemId);
//                        Checked = "N";
//                        TempRestrictedReturnBatchTableAdapter.UpdateCheckedStatus(itemId, Checked);

                            for (int i = 0; i < batch_list.size(); i++) {
                                String invoiceNumber = SalesTransactionHeaderTableAdapter.getInvoiceNumber();
                                if (PageName.equals("GR")) {
                                    invoiceNumber = invoiceNumber.replace("INV", "GCR");
                                } else {
                                    invoiceNumber = invoiceNumber.replace("INV", "BCR");
                                }
                                BatchArrayListInvoice list = new BatchArrayListInvoice();
                                list.setBatch_Date(batch_list.get(i).getBatch_Date());
                                list.setBatch_Code(batch_list.get(i).getBatch_Code());
                                list.setBatch_Uom(batch_list.get(i).getBatchUomId());
                                if (batch_list.get(i).getChecked().equals("Y")) {
                                    list.setBatchQty("1");
                                } else {
                                    list.setBatchQty("0");
                                }
                                list.setItemId(itemId);
                                list.setCusID(customer_id);
                                list.setRequestNumber(delNumber);
                                list.setRetType("RE");
                                list.setSalesNumber(invoiceNumber);
                                list.setPageRetType(PageName);
                                list.setDelQty("0");
                                list.setSlbSalId(batch_list.get(i).getSlbSalId());
                                list.setSalId(batch_list.get(i).getSalId());
                                list.setInvoiceNumber(delNumber);
                                list.setSpec("S");
                                list.setWeighingItem("N");
                                list.setChecked(batch_list.get(i).getChecked());
                                list.setReqId("");
                                list.setPrn_trn_id(prn_trn_Id);
                                list.setPrmId(prmId);
                                if (!batch_list.get(i).getBatchQty().equals("0"))
                                    TempRestrictedReturnBatchTableAdapter.insertRestrictedReturnAllBatchDatas(list);
                            }
                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }

                            Intent intent = new Intent();
                            intent.putExtra("AdjHuom", HigherUOMnameidAdj);
                            intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
                            intent.putExtra("AdjLuom", LowerUOMnameidAdj);
                            intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
//                        intent.putExtra("Index", String.valueOf(Index));
                            intent.putExtra("PrdId", itemId);
                            intent.putExtra("reasonId", reasonId);
                            intent.putExtra("payment_type", payment_type);
                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("ItemName", ItemName);
                            if (Integer.parseInt(reqHQty) <= 0 && Integer.parseInt(reqLQty) > 0) {
                                intent.putExtra("higherReturnPrice", higherReturnPrice);
                                intent.putExtra("lowerReturnPrice", lowerReturnPrice);
                                intent.putExtra("reqHuomUPC", reqHuomUPC);
                                intent.putExtra("reqLuomUpc", reqLuomUpc);
                                intent.putExtra("Huom", "0");
                                intent.putExtra("HuomVal", String.valueOf(0));
                                intent.putExtra("Luom", HigherUOMnameid);
                                intent.putExtra("LuomVal", String.valueOf(higheruomqty));
                                intent.putExtra("DelHUomName", "");
                                intent.putExtra("DelLUomName", HigherUOMname);
                            } else if (Integer.parseInt(reqHQty) > 0 && Integer.parseInt(reqLQty) > 0) {
                                intent.putExtra("higherReturnPrice", higherReturnPrice);
                                intent.putExtra("lowerReturnPrice", lowerReturnPrice);
                                intent.putExtra("reqHuomUPC", reqHuomUPC);
                                intent.putExtra("reqLuomUpc", reqLuomUpc);
                                intent.putExtra("Huom", HigherUOMnameid);
                                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                intent.putExtra("Luom", LowerUOMnameid);
                                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                intent.putExtra("DelHUomName", HigherUOMname);
                                intent.putExtra("DelLUomName", LowerUOMname);
                            } else if (Integer.parseInt(reqHQty) > 0 && Integer.parseInt(reqLQty) <= 0) {
                                intent.putExtra("higherReturnPrice", higherReturnPrice);
                                intent.putExtra("lowerReturnPrice", lowerReturnPrice);
                                intent.putExtra("reqHuomUPC", reqHuomUPC);
                                intent.putExtra("reqLuomUpc", "0");
                                intent.putExtra("Huom", HigherUOMnameid);
                                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                intent.putExtra("Luom", "0");
                                intent.putExtra("LuomVal", String.valueOf(0));
                                intent.putExtra("DelHUomName", HigherUOMname);
                                intent.putExtra("DelLUomName", "");
                            }

                            intent.putExtra("delNumber", delNumber);
                            intent.putExtra("reasonName", reasonName);
                            intent.putExtra("spec", "S");
                            intent.putExtra("prmId", prmId);
                            intent.putExtra("Disc", Disc);
                            intent.putExtra("delNoteId", delNoteId);
                            intent.putExtra("caseElgQty", caseElgQty);
                            intent.putExtra("pieceElgQty", pieceElgQty);
                            intent.putExtra("weighingItem", weighingItem);
                            if (imagePath != null && !imagePath.isEmpty()) {
                                intent.putExtra("receiptImage", getImageByteArray(imagePath));
                            }
                            setResult(RESULT_OK, intent);
                            finish();
//                        if (imageAsBase64.isEmpty()) {
//                            byte[] byteArrayReceipt = null;
//                            intent.putExtra("receiptImage", byteArrayReceipt);
//                        } else {
//                            byte[] byteArrayReceipt = Base64.decode(imageAsBase64, Base64.DEFAULT);
//                        }
//                        } else {
//                            finish();
//                        }
                        } else {
                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Total_serial_qty_must_be_equal_to_total_qty), getResources().getString(R.string.ok), "", "", "");
                        }
                    }
//                    } else {
//                        showAlertDialog("Alert", "Total batches entered are not matching with the selling UOM, Try entering proper values",
//                                "Ok", "", "", null);
//                    }
                } catch (Exception e) {
                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
                }

            });

            //Pagination process
            rvSerialBatch.addOnScrollListener(new RecyclerView.OnScrollListener() {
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

                            getBatchDataPagination( i, "scroll");

                        }
                    }


                }

                public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                    super.onScrollStateChanged(recyclerView, newState);
                    switch (newState) {
                        case RecyclerView.SCROLL_STATE_IDLE:
                            //The RecyclerView is not scrolling
                            btn_Done.setAlpha(1.0f);
                            btn_Done.setEnabled(true);

                            break;
                        case RecyclerView.SCROLL_STATE_DRAGGING:
                            //Scrolling now
                            btn_Done.setAlpha(0.5f);
                            btn_Done.setEnabled(false);

                            break;
                        case RecyclerView.SCROLL_STATE_SETTLING:
                            //Scroll Settling
                            btn_Done.setAlpha(0.5f);
                            btn_Done.setEnabled(false);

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
            batch_list_done.clear();
            batch_list_done = TempSerialReturnTableAdapter.getAllBatchData(itemId);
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
        if (totalQty == totalReqQty) {
            return true;
        } else {
            return false;
        }

    }

    private byte[] getImageByteArray(String imagePath) {
        File imgFile = new File(imagePath);
        byte[] byteArray = null;

        try (FileInputStream fis = new FileInputStream(imgFile);
             ByteArrayOutputStream baos = new ByteArrayOutputStream()) {

            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = fis.read(buffer)) != -1) {
                baos.write(buffer, 0, bytesRead);
            }

            byteArray = baos.toByteArray();
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

        return byteArray;
    }

    private void getItemData() {
        try {
            batch_list.clear();
            ArrayList<BatchArrayListInvoice> model;
            model = RestrictedReturnBatchDataTableAdapter.getAllSerialData(itemId, delNumber, "S", customer_id, "N");
            for (int i = 0; i < model.size(); i++) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchQty(model.get(i).getBatchQty());
                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setInvoiceNumber(model.get(i).getInvoiceNumber());
                data.setSlbSalId(model.get(i).getSlbSalId());
                data.setSalId(model.get(i).getSalId());
                data.setInvoiceNumber(model.get(i).getInvoiceNumber());
                data.setPrn_trn_id(prn_trn_Id);
                data.setPrmId(prmId);
                data.setChecked("N");
                data.setItemId(itemId);
                data.setPrn_trn_id(model.get(i).getPrn_trn_id());
                data.setPrmId(model.get(i).getPrmId());
                data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                int tempReqQty = Integer.parseInt(TempRestrictedReturnBatchTableAdapter.getReqQty(model.get(i).getInvoiceNumber(), itemId, model.get(i).getSalId(), model.get(i).getBatch_Code()));
//            int tempBatchQty = Integer.parseInt(TempRestrictedReturnBatchTableAdapter.getRetQty(model.get(i).getInvoiceNumber(), itemId, model.get(i).getSalId(), model.get(i).getBatch_Code()));
//            int reqQty = Integer.parseInt(ReturnBatchDataTableAdapter.getReqQty(model.get(i).getInvoiceNumber(), itemId, model.get(i).getSalId(), model.get(i).getBatch_Code()));
//            if (tempReqQty > 0) {
//                int diffReqQty = tempReqQty - tempBatchQty;
//                data.setDelQty(String.valueOf(diffReqQty));
//            } else if (reqQty > 0) {
//                data.setDelQty(String.valueOf(reqQty));
//            } else {
                data.setDelQty(model.get(i).getDelQty());
//            }
                batch_list.add(data); //saving data into arraylist
            }
            serial_batch_Adapter.notifyDataSetChanged();
            updateTotal();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }
    private void getItemDataPagination(int count,String type) {
        try {
            if (type.equals("normal")) {
                batch_list.clear();
            }
            ArrayList<BatchArrayListInvoice> model;
            model = RestrictedReturnBatchDataTableAdapter.getAllSerialDataPagination(itemId, delNumber, "S", customer_id, "N", count);
            for (int i = 0; i < model.size(); i++) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchQty(model.get(i).getBatchQty());
                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setInvoiceNumber(model.get(i).getRequestNumber());
                data.setSlbSalId(model.get(i).getSlbSalId());
                data.setSalId(model.get(i).getSalId());
                data.setInvoiceNumber(delNumber);
                data.setChecked(model.get(i).getChecked());
                data.setPrn_trn_id(prn_trn_Id);
                data.setPrmId(prmId);
                data.setItemId(itemId);
                data.setAddNewBatchFlag("N");
                data.setReasonId("");
                data.setApprovalStatus("");
//            data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                int tempReqQty = Integer.parseInt(TempRestrictedReturnBatchTableAdapter.getReqQty(model.get(i).getInvoiceNumber(), itemId, model.get(i).getSalId(), model.get(i).getBatch_Code()));
//            int tempBatchQty = Integer.parseInt(TempRestrictedReturnBatchTableAdapter.getRetQty(model.get(i).getInvoiceNumber(), itemId, model.get(i).getSalId(), model.get(i).getBatch_Code()));
//            int reqQty = Integer.parseInt(ReturnBatchDataTableAdapter.getReqQty(model.get(i).getInvoiceNumber(), itemId, model.get(i).getSalId(), model.get(i).getBatch_Code()));
//            if (tempReqQty > 0) {
//                int diffReqQty = tempReqQty - tempBatchQty;
//                data.setDelQty(String.valueOf(diffReqQty));
//            } else if (reqQty > 0) {
//                data.setDelQty(String.valueOf(reqQty));
//            } else {
                data.setDelQty(model.get(i).getDelQty());
//            TempSerialReturnTableAdapter.insertRestrictedReturnAllBatchDatas(data);
//            }
                batch_list.add(data); //saving data into arraylist
            }
            serial_batch_Adapter.notifyDataSetChanged();
            updateTotal();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getItemDataConfirm() {
        try {
            batch_list.clear();
            ArrayList<BatchArrayListInvoice> model;
            model = TempRestrictedReturnBatchTableAdapter.getAllBatchData(itemId, delNumber, "S", customer_id, PageName);
            for (int i = 0; i < model.size(); i++) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchQty(model.get(i).getBatchQty());
                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                data.setDelQty(model.get(i).getDelQty());
                data.setSlbSalId(model.get(i).getSlbSalId());
                data.setSalId(model.get(i).getSalId());
                data.setInvoiceNumber(model.get(i).getInvoiceNumber());
                data.setItemId(itemId);
                data.setChecked(model.get(i).getChecked());
                batch_list.add(data); //saving data into arraylist
            }
            serial_batch_Adapter.notifyDataSetChanged();
            updateTotal();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void getItemDataConfirmPagination(int count,String type) {
        try {
            if (type.equals("normal")) {
                batch_list.clear();
            }
            ArrayList<BatchArrayListInvoice> model;
            model = TempRestrictedReturnBatchTableAdapter.getAllBatchDataPagination(itemId, delNumber, "S", customer_id, PageName,count);
            for (int i = 0; i < model.size(); i++) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchQty(model.get(i).getBatchQty());
                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setDelQty(model.get(i).getDelQty());
                data.setSlbSalId(model.get(i).getSlbSalId());
                data.setSalId(model.get(i).getSalId());
                data.setInvoiceNumber(model.get(i).getInvoiceNumber());
                data.setPrn_trn_id(model.get(i).getPrn_trn_id());
                data.setPrmId(model.get(i).getPrmId());
                data.setItemId(itemId);
                data.setChecked(model.get(i).getChecked());
                data.setAddNewBatchFlag(model.get(i).getAddNewBatchFlag());
                data.setReasonId(model.get(i).getReasonId());
                data.setApprovalStatus(model.get(i).getApprovalStatus());
//                if(model.get(i).getChecked().equals("Y")){
//                    TempSerialReturnTableAdapter.insertAllSerailData(data);
//                }
                batch_list.add(data); //saving data into arraylist
            }
            serial_batch_Adapter.notifyDataSetChanged();
            updateTotalNew();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void initItemsRecyclerView() {
        try {
            rvSerialBatch = findViewById(R.id.rv_items);
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvSerialBatch.setLayoutManager(layoutManager);
            serial_batch_Adapter = new RestrictedReturnSerialAdapter(this, batch_list, invoiceId, isPage,page,PageName);
            rvSerialBatch.setAdapter(serial_batch_Adapter);


        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void setCustomerLayoutManager() {
        rvSerialBatch.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    @Override
    public void confirmData() {

    }

    public void updateTotal() {
        try {
            String uomName = "";
            int adjTotal = 0;

            int adj= TempSerialReturnTableAdapter.getCountNew(itemId);
            Integer totalFinal = (totalReqQty)-adj;

            Integer totalAdj = adj;

            if (page.equals("returnAdapter")) {
             totalAdj=totalReqQty;
            }

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemId));
            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
            //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
            uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
            if (reqHUom.equals(uomId)) {
                higheruomqty = adj;
                HigherUOMname = uomName;
                HigherUOMnameid = uomId;

                hloweruomqty = 0;
                LowerUOMname = "";
                LowerUOMnameid = "";

                if (higheruomqty > 0) {
                    tvTotalHUom.setVisibility(View.VISIBLE);
                    tvTotalHQty.setVisibility(View.VISIBLE);
                    tvTotalHUom.setText(HigherUOMname + " : ");
                    tvTotalHQty.setText(String.valueOf(higheruomqty));
                    tvTotalHUom.setVisibility(View.VISIBLE);
                    tvTotalHQty.setVisibility(View.VISIBLE);
                } else {
                    tvTotalHUom.setVisibility(View.GONE);
                    tvTotalHQty.setVisibility(View.GONE);
                }

                if (hloweruomqty > 0) {
                    tvTotalLUom.setVisibility(View.VISIBLE);
                    tvTotalLQty.setVisibility(View.VISIBLE);
                    tvTotalLUom.setText(LowerUOMname + " : ");
                    tvTotalLQty.setText(String.valueOf(hloweruomqty));
                } else {
                    tvTotalLUom.setVisibility(View.GONE);
                    tvTotalLQty.setVisibility(View.GONE);
                }

            } else {

                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalAdj));
                higheruomqty = Integer.parseInt(returnArrayH[1]);
                HigherUOMnameid = returnArrayH[0];
                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                hloweruomqty = Integer.parseInt(returnArrayL[1]);
                LowerUOMnameid = returnArrayL[0];
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);
//                if (hloweruomqty > 0) {
//                    tvHDelUom.setVisibility(View.VISIBLE);
//                    tvHDelUom.setText(HigherUOMname + ":" + higheruomqty + " " + LowerUOMname + ":" + hloweruomqty);
//                } else {
//                    tvHDelUom.setVisibility(View.VISIBLE);
//                    tvHDelUom.setText(HigherUOMname + ":" + higheruomqty);
//                }
                String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(totalAdj));
                higheruomqtyAdj = Integer.parseInt(returnArrayHAdj[1]);
                HigherUOMnameAdj = returnArrayHAdj[3];
                HigherUOMnameidAdj = returnArrayHAdj[0];

                String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
                hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
                LowerUOMnameAdj = returnArrayLAdj[3];
                LowerUOMnameidAdj = returnArrayLAdj[0];


                if (higheruomqty > 0) {
                    tvTotalHUom.setVisibility(View.VISIBLE);
                    tvTotalHQty.setVisibility(View.VISIBLE);
                    tvTotalHUom.setText(HigherUOMname + " : ");
                    tvTotalHQty.setText(String.valueOf(higheruomqty));
                    tvTotalHUom.setVisibility(View.VISIBLE);
                    tvTotalHQty.setVisibility(View.VISIBLE);
                } else {
                    tvTotalHUom.setVisibility(View.GONE);
                    tvTotalHQty.setVisibility(View.GONE);
                }

                if (hloweruomqty > 0) {
                    tvTotalLUom.setVisibility(View.VISIBLE);
                    tvTotalLQty.setVisibility(View.VISIBLE);
                    tvTotalLUom.setText(LowerUOMname + " : ");
                    tvTotalLQty.setText(String.valueOf(hloweruomqty));
                } else {
                    tvTotalLUom.setVisibility(View.GONE);
                    tvTotalLQty.setVisibility(View.GONE);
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

    public void updateTotalNew() {
        try {
            String uomName = "";
            int adjTotal = 0;

            int adj= TempRestrictedReturnBatchTableAdapter.getCountNew(itemId,delNumber,"S",customer_id,PageName);
            Integer totalFinal = (totalReqQty)-adj;

            Integer totalAdj = adj;

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemId));
            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
            //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
            uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
            if (reqHUom.equals(uomId)) {
                higheruomqty = adj;
                HigherUOMname = uomName;
                HigherUOMnameid = uomId;

                hloweruomqty = 0;
                LowerUOMname = "";
                LowerUOMnameid = "";

                if (higheruomqty > 0) {
                    tvTotalHUom.setVisibility(View.VISIBLE);
                    tvTotalHQty.setVisibility(View.VISIBLE);
                    tvTotalHUom.setText(HigherUOMname + " : ");
                    tvTotalHQty.setText(String.valueOf(higheruomqty));
                    tvTotalHUom.setVisibility(View.VISIBLE);
                    tvTotalHQty.setVisibility(View.VISIBLE);
                } else {
                    tvTotalHUom.setVisibility(View.GONE);
                    tvTotalHQty.setVisibility(View.GONE);
                }

                if (hloweruomqty > 0) {
                    tvTotalLUom.setVisibility(View.VISIBLE);
                    tvTotalLQty.setVisibility(View.VISIBLE);
                    tvTotalLUom.setText(LowerUOMname + " : ");
                    tvTotalLQty.setText(String.valueOf(hloweruomqty));
                } else {
                    tvTotalLUom.setVisibility(View.GONE);
                    tvTotalLQty.setVisibility(View.GONE);
                }

            } else {

                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalAdj));
                higheruomqty = Integer.parseInt(returnArrayH[1]);
                HigherUOMnameid = returnArrayH[0];
                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                hloweruomqty = Integer.parseInt(returnArrayL[1]);
                LowerUOMnameid = returnArrayL[0];
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);
//                if (hloweruomqty > 0) {
//                    tvHDelUom.setVisibility(View.VISIBLE);
//                    tvHDelUom.setText(HigherUOMname + ":" + higheruomqty + " " + LowerUOMname + ":" + hloweruomqty);
//                } else {
//                    tvHDelUom.setVisibility(View.VISIBLE);
//                    tvHDelUom.setText(HigherUOMname + ":" + higheruomqty);
//                }
                String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(totalAdj));
                higheruomqtyAdj = Integer.parseInt(returnArrayHAdj[1]);
                HigherUOMnameAdj = returnArrayHAdj[3];
                HigherUOMnameidAdj = returnArrayHAdj[0];

                String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
                hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
                LowerUOMnameAdj = returnArrayLAdj[3];
                LowerUOMnameidAdj = returnArrayLAdj[0];


                if (higheruomqty > 0) {
                    tvTotalHUom.setVisibility(View.VISIBLE);
                    tvTotalHQty.setVisibility(View.VISIBLE);
                    tvTotalHUom.setText(HigherUOMname + " : ");
                    tvTotalHQty.setText(String.valueOf(higheruomqty));
                    tvTotalHUom.setVisibility(View.VISIBLE);
                    tvTotalHQty.setVisibility(View.VISIBLE);
                } else {
                    tvTotalHUom.setVisibility(View.GONE);
                    tvTotalHQty.setVisibility(View.GONE);
                }

                if (hloweruomqty > 0) {
                    tvTotalLUom.setVisibility(View.VISIBLE);
                    tvTotalLQty.setVisibility(View.VISIBLE);
                    tvTotalLUom.setText(LowerUOMname + " : ");
                    tvTotalLQty.setText(String.valueOf(hloweruomqty));
                } else {
                    tvTotalLUom.setVisibility(View.GONE);
                    tvTotalLQty.setVisibility(View.GONE);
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

//    public void updateTotal() {
//        try {
//            int total = 0;
//            Double totalD = 0.00;
//            for (int i = 0; i < batch_list.size(); i++) {
//                total = total + Integer.parseInt(batch_list.get(i).getBatchQty());
//            }
////
//            higheruomqty = total / Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
//            int rem = total % Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
//            if(!reqLuomId.equals("0"))
//                hloweruomqty = rem / Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
//            totalPicQty = hloweruomqty*Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId))+(higheruomqty*Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)));
//
//            if (higheruomqty > 0) {
//                tvTotalHUom.setVisibility(View.VISIBLE);
//                tvTotalHQty.setVisibility(View.VISIBLE);
//                tvTotalHUom.setText(reqHUomName + " : ");
//                tvTotalHQty.setText(String.valueOf(higheruomqty));
//                tvTotalHUom.setVisibility(View.VISIBLE);
//                tvTotalHQty.setVisibility(View.VISIBLE);
//            } else {
//                tvTotalHUom.setVisibility(View.GONE);
//                tvTotalHQty.setVisibility(View.GONE);
//            }
//
//            if (hloweruomqty > 0) {
//                tvTotalLUom.setVisibility(View.VISIBLE);
//                tvTotalLQty.setVisibility(View.VISIBLE);
//                tvTotalLUom.setText(reqLuomName + " : ");
//                tvTotalLQty.setText(String.valueOf(hloweruomqty));
//            } else {
//                tvTotalLUom.setVisibility(View.GONE);
//                tvTotalLQty.setVisibility(View.GONE);
//            }
//        }catch (Exception e){
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
//        }
//    }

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
    public void delete(int pos, String prmtrnid, int type) {
        try {
            btn_Done.setVisibility(View.VISIBLE);
            getItemDataConfirmPagination(1, "normal");
        }
        catch (Exception ex) {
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

                    batch_list.get(pos).setChecked("N");
                     TempSerialReturnTableAdapter.deleteDetaildataserial(itemId,batch_list.get(pos).getBatch_Code());
            }
                else{
                batch_list.get(pos).setChecked("Y");
                TempSerialReturnTableAdapter.insertAllSerailData(batch_list.get(pos));
                }

            serial_batch_Adapter.notifyItemChanged(pos);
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
        try{

            ArrayList<BatchArrayListInvoice> model;

            if (page.equals("returnAdapter")) {
                model = TempRestrictedReturnBatchTableAdapter.getAllBatchData(itemId, delNumber, "S", customer_id, PageName);
            } else
            {
                model = RestrictedReturnBatchDataTableAdapter.getAllSerialData(itemId, delNumber, "S", customer_id,"N");
            }

            int Count = (model.size());
            int CheckCount= TempSerialReturnTableAdapter.getCountNew(itemId);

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


    }

    public Boolean isExcess() {
        if (Integer.parseInt(reqHQty) < higheruomqty) {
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("back")) {
                TempRestrictedReturnBatchTableAdapter.deleteBatch(itemId, delNumber, PageName, "Y");
                finish();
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
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}