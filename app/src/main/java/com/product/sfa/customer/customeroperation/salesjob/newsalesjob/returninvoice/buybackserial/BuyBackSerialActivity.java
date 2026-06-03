package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.buybackserial;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch.ResReturnSerialListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnserial.ReturnSerialListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnserial.SelectExpiryDateSerialFragment;
import com.product.sfa.customer.customeroperation.salesjob.schedulereturnbatch.ReturnBatchListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.BuyBackReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BuyBackTempReturnBatchSerialTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempBuyBackReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RestrictedReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

public class BuyBackSerialActivity extends AppCompact implements ReturnBatchListener, ResReturnSerialListener, CustomAlertDialogOld.OnAlertButtonClickListeners {

    RelativeLayout rl_Back, rlSerialWise;
    RecyclerView rvSerialBatch;
    TextView tvTitle, tvItemCode, tvTotalReqQty, tvItemName, tvSpec, tvPcCount, tvReqHUom, tvReqHQTy, tvRtnHUom, tvRtnHQty, tvReqLUom, tvReqLQty, tvTotalHQty, tvTotalHUom, tvTotalLUom, tvTotalLQty;
    View inventView;
    ImageView iv_un_checked;
    String Checked = "N", Status, customer_id, isPage, index;
    Button btn_Done;
    int totalReqQty = 0;
    private ArrayList<BatchArrayListInvoice> batch_list = new ArrayList<>();
    String requestId, itemId,promoItemId, itemCode, ItemName, reqHUom, reqHUomName, reqHQty, reqLuomName, reqLuomId, reqLQty, Index, requestNumber, invoiceId, PageName, imageAsBase64, reqHuomUPC, reqLuomUpc, payment_type, higherReturnPrice, reasonName, page, imagePath;
    String delNoteId, retType, delNumber, Disc, caseElgQty, pieceElgQty, prm_id, lowerReturnPrice, spec,newEQty,prn_trn_Id,weighingItem;
    // private ArrayList<SerialBatchDataModel> serial_batch_List = new ArrayList<>();
    private BuyBackSerialAdapter serial_batch_Adapter;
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
            TempBuyBackReturnBatchTableAdapter.init(this);
            BuyBackTempReturnBatchSerialTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            BuyBackReturnBatchTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            SalesTransactionHeaderTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            setContentView(R.layout.activity_buy_back_serial);
            getIntentValues();
            cast();
            initValuesToViews();
            lisners();
            initItemsRecyclerView();
            getBatchData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getBatchData() {
        try {
            if (page.equals("returnAdapter")) {
                getItemData();
            } else {
                getItemDataConfirm();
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
            //  ll_excessQty = findViewById(R.id.ll_excessQty);
            rl_Back = inventView.findViewById(R.id.rl_back);
            tvTitle = inventView.findViewById(R.id.tv_activity_title);
            btn_Done = findViewById(R.id.btn_done_loadin_batch);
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
        }
        catch (Exception ex) {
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
//                weighing_item = getIntent().getStringExtra("weighing_item");
                reqHUomName = getIntent().getStringExtra("reqHuomName");
                index = getIntent().getStringExtra("Index");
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
                lowerReturnPrice = getIntent().getStringExtra("lowerReturnPrice");
                caseElgQty = getIntent().getStringExtra("caseElgQty");
                pieceElgQty = getIntent().getStringExtra("pieceElgQty");
                prm_id = getIntent().getStringExtra("prmId");
                Disc = getIntent().getStringExtra("Disc");
                delNoteId = getIntent().getStringExtra("delNoteId");
                retType = getIntent().getStringExtra("retType");
                newEQty = getIntent().getStringExtra("newEQty");
                prn_trn_Id = getIntent().getStringExtra("prn_trn_Id");
                promoItemId = getIntent().getStringExtra("promoItemId");
                weighingItem = getIntent().getStringExtra("weighingItem");
            } else {
                throw new RuntimeException("No customerID has been send via intent");
            }
        }
        catch (Exception ex) {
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
        if (page.equals("returnAdapter")) {
            Intent intent = new Intent();
            intent.putExtra("spec", spec);
            setResult(RESULT_OK, intent);
            finish();
        } else {
            showAlertDialog("", getResources().getString(R.string.all_changes_will_be_discsrded_do_you_want_to_continue) +
                    "", getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
        }
    }

    private void lisners() {
        try {
            rl_Back.setOnClickListener(view -> {
                if (page.equals("returnAdapter")) {
                    Intent intent = new Intent();
                    intent.putExtra("spec", spec);
                    setResult(RESULT_OK, intent);
                    finish();
                } else {
                    showAlertDialog("", getResources().getString(R.string.all_changes_will_be_discsrded_do_you_want_to_continue) +
                            "", getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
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
                            Checked = "Y";
                            iv_un_checked.setImageDrawable(getDrawable(R.drawable.checked));
                            ArrayList<BatchArrayListInvoice> list = new ArrayList<>();
                            for (int i = 0; i < batch_list.size(); i++) {
                                BatchArrayListInvoice model = batch_list.get(i);
                                model.setChecked("Y");
                                model.setBatchQty("1");
                                //serial_batch_Adapter.notifyItemChanged(i);
                                // adapter.updateList(item_list);
                            }
                            serial_batch_Adapter.notifyDataSetChanged();
                            checkedCount();
                            updateTotal();
                        } else {
                            Checked = "N";

                            iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
                            ArrayList<BatchArrayListInvoice> list = new ArrayList<>();
                            for (int i = 0; i < batch_list.size(); i++) {
                                BatchArrayListInvoice model = batch_list.get(i);
                                model.setChecked("N");
                                model.setBatchQty("0");
                                //serial_batch_Adapter.notifyItemChanged(i);
                                // adapter.updateList(item_list);
                            }
                            serial_batch_Adapter.notifyDataSetChanged();
                            checkedCount();
                            updateTotal();

                        }
                    } catch (Exception e) {
                        showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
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
//                    if (totalReqQty == totalPicQty) {
//                    if (getTotalCount()) {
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

                    if (page.equals("returnAdapter")) {
                        Intent intent = new Intent();
                        intent.putExtra("spec", spec);
                        setResult(RESULT_OK, intent);
                        finish();
                    } else {

                        if (BuyBackTempReturnBatchSerialTableAdapter.getAllBuyBatchData(itemId, promoItemId, delNumber, "S", PageName).size() <= 0) {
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
                                list.setDelQty("0");
                                list.setSlbSalId(batch_list.get(i).getSlbSalId());
                                list.setSalId(batch_list.get(i).getSalId());
                                list.setInvoiceNumber(delNumber);
                                list.setSpec("S");
                                list.setWeighingItem(weighingItem);
                                list.setChecked(batch_list.get(i).getChecked());
                                list.setReqId("");
                                list.setItemId(itemId);
                                list.setPrmItemId(promoItemId);
                                list.setCusID(customer_id);
                                list.setRequestNumber(delNumber);
                                list.setRetType("BBF" + PageName);
                                list.setSalesNumber(invoiceNumber);
                                list.setPageRetType(PageName);
                                list.setPrn_trn_id(prn_trn_Id);
                                list.setPrmId(prm_id);
                                BuyBackTempReturnBatchSerialTableAdapter.insertRestrictedReturnAllBuyBatchDatas(list);
                            }
                        } else {
                            for (int i = 0; i < batch_list.size(); i++) {
                                BuyBackTempReturnBatchSerialTableAdapter.updateIsChecked(batch_list.get(i).getChecked(), delNumber, itemId, batch_list.get(i).getBatch_Code(), "S", PageName);
                            }
                        }

                        Intent intent = new Intent();
                        intent.putExtra("HuomName", HigherUOMname);
                        intent.putExtra("Huom", HigherUOMnameid);
                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                        intent.putExtra("Luom", LowerUOMnameid);
                        intent.putExtra("LuomName", LowerUOMname);
                        intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                        intent.putExtra("Index", index);
                        intent.putExtra("PrdId", itemId);
                        intent.putExtra("newQty", newEQty);
                        intent.putExtra("caseElgQty", caseElgQty);
                        intent.putExtra("pieceElgQty", pieceElgQty);
                        setResult(RESULT_OK, intent);
                        finish();
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Total_serial_qty_must_be_equal_to_total_qty), getResources().getString(R.string.ok), "", "", "");
//                    }
//                    } else {
//                        showAlertDialog("Alert", "Total batches entered are not matching with the selling UOM, Try entering proper values",
//                                "Ok", "", "", null);
//                    }
                    }
                } catch (Exception e) {
                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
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
            for (int i = 0; i < batch_list.size(); i++) {
                if (batch_list.get(i).getChecked().equals("Y")) {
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
        }
        catch (Exception ex) {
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
            model = TempBuyBackReturnBatchTableAdapter.getAllSerialData(itemId, delNumber, "S",PageName);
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
                data.setPrn_trn_id(model.get(i).getPrn_trn_id());
                data.setPrmId(model.get(i).getPrmId());
                data.setApprovalStatus(model.get(i).getApprovalStatus());
                data.setReasonId(model.get(i).getReasonId());
                data.setApprovalStatus(model.get(i).getApprovalStatus());
                data.setReasonId(model.get(i).getReasonId());
                data.setPageRetType(model.get(i).getPageRetType());
                data.setRetType(model.get(i).getRetType());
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

    private void getItemDataConfirm() {
        try {
            batch_list.clear();
            ArrayList<BatchArrayListInvoice> model;
            model = BuyBackTempReturnBatchSerialTableAdapter.getAllBuyBatchData(itemId,promoItemId, delNumber, "S",PageName);
            if(model.size()>0) {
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
                    data.setPrn_trn_id(model.get(i).getPrn_trn_id());
                    data.setPrmId(model.get(i).getPrmId());
                    data.setChecked(model.get(i).getChecked());
                    data.setItemId(itemId);
                    data.setPrmItemId(promoItemId);
                    data.setApprovalStatus("");
                    data.setReasonId("0");
                    batch_list.add(data); //saving data into arraylist
                }
                serial_batch_Adapter.notifyDataSetChanged();
                updateTotal();
            }else {
                batch_list.clear();
                ArrayList<BatchArrayListInvoice> modelBatch;
                modelBatch = BuyBackReturnBatchTableAdapter.getAllSerialData(itemId, delNumber, "S","N");
                for (int i = 0; i < modelBatch.size(); i++) {
                    BatchArrayListInvoice data = new BatchArrayListInvoice();
                    data.setBatch_Code(modelBatch.get(i).getBatch_Code());
                    data.setBatch_Date(modelBatch.get(i).getBatch_Date());
                    data.setBatchQty(modelBatch.get(i).getBatchQty());
                    data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                    data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                    data.setBatchUomId(modelBatch.get(i).getBatch_Uom());
                    data.setInvoiceNumber(modelBatch.get(i).getInvoiceNumber());
                    data.setSlbSalId(modelBatch.get(i).getSlbSalId());
                    data.setSalId(modelBatch.get(i).getSalId());
                    data.setInvoiceNumber(modelBatch.get(i).getInvoiceNumber());
                    data.setItemId(itemId);
                    data.setPrmItemId(promoItemId);
                    data.setPrn_trn_id(prn_trn_Id);
                    data.setPrmId(prm_id);
                    data.setChecked("N");
                    data.setApprovalStatus("");
                    data.setReasonId("0");
                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(modelBatch.get(i).getBatch_Uom()));
                    data.setDelQty(modelBatch.get(i).getDelQty());

                    batch_list.add(data); //saving data into arraylist
                }
                serial_batch_Adapter.notifyDataSetChanged();
                updateTotal();
            }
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
            setCustomerLayoutManager();
            serial_batch_Adapter = new BuyBackSerialAdapter(this, batch_list, invoiceId, PageName,page);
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
//        getRequestHeaderData();
    }

    public void updateTotal() {
        try {
            String uomName = "";
            int adjTotal = 0;
            ArrayList<BatchArrayListInvoice> list = new ArrayList<>();
            for (int i = 0; i < batch_list.size(); i++) {
                BatchArrayListInvoice model1 = batch_list.get(i);
                if (model1.getChecked().equals("Y")) {
                    list.add(model1);
                }
            }
            Integer totalAdj = batch_list.size() - list.size();

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemId));
            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
            //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
            uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
            if (reqHUom.equals(uomId)) {
                higheruomqty = list.size();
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

                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(list.size()));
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
            getItemData();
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
    public void SelectionChanged(int pos, int val) {
        try {
            if (val == -1) {
                batch_list.get(pos).setChecked("N");
                batch_list.get(pos).setBatchQty("0");
            } else {
                batch_list.get(pos).setChecked("Y");
                batch_list.get(pos).setBatchQty("1");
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
        try {
            ArrayList<BatchArrayListInvoice> list = new ArrayList<>();
            for (int i = 0; i < batch_list.size(); i++) {
                BatchArrayListInvoice model1 = batch_list.get(i);
                if (model1.getChecked().equals("Y")) {
                    list.add(model1);
                }
            }

            int Count = (list.size());
            if (Count == batch_list.size()) {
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
                BuyBackTempReturnBatchSerialTableAdapter.deleteBatch(itemId, delNumber, PageName, "S");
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