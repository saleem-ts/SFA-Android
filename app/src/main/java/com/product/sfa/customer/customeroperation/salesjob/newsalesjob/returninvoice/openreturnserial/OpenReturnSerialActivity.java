package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnserial;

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
import com.product.sfa.customer.customeroperation.salesjob.schedulereturnbatch.ReturnBatchListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

public class OpenReturnSerialActivity extends AppCompact implements ReturnBatchListener, ReturnSerialListener, CustomAlertDialogOld.OnAlertButtonClickListeners {

    RelativeLayout rl_Back, rlSerialWise;
    RecyclerView rvSerialBatch;
    TextView tvTitle, tvItemCode, tvTotalReqQty, tvItemName, tvSpec, tvPcCount, tvReqHUom, tvReqHQTy, tvRtnHUom, tvRtnHQty, tvReqLUom, tvReqLQty, tvTotalHQty, tvTotalHUom, tvTotalLUom, tvTotalLQty;
    View inventView;
    ImageView iv_un_checked;
    String Checked = "N", Status, customer_id, isPage, index;
    Button btn_Done;
    int totalReqQty = 0;
    private ArrayList<BatchArrayListInvoice> batch_list = new ArrayList<>();
    String spec, requestId, itemId, itemCode, ItemName, reqHUom, reqHUomName, reqHQty, reqLuomName, reqLuomId, reqLQty, Index, requestNumber, invoiceId, PageName, imageAsBase64, reqHuomUPC, reqLuomUpc, payment_type, higherReturnPrice,lowerReturnPrice, reasonName, retType, page, imagePath,weighingItem;

    // private ArrayList<SerialBatchDataModel> serial_batch_List = new ArrayList<>();
    private OpenReturnSerialAdapter serial_batch_Adapter;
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
        TempOpenReturnBatchTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        SalesTransactionHeaderTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);

        try {
            setContentView(R.layout.activity_open_return_serial);
            getIntentValues();
            cast();
            initValuesToViews();
            lisners();
            initItemsRecyclerView();
            getRequestHeaderData();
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
                lowerReturnPrice = getIntent().getStringExtra("lowerReturnPrice");
                imagePath = getIntent().getStringExtra("imageFilePath");
                page = getIntent().getStringExtra("page");
                PageName = getIntent().getStringExtra("PageName");
                reasonName = getIntent().getStringExtra("reasonName");
                retType = getIntent().getStringExtra("retType");
                weighingItem = getIntent().getStringExtra("weighingItem");
            } else {
                throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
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
        } else {
            btn_Done.setVisibility(View.VISIBLE);
            rlSerialWise.setVisibility(View.VISIBLE);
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
        if(!reqHQty.equals("0")&&!reqLQty.equals("0")) {
            totalReqQty = (Integer.parseInt(reqHQty)) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)) +
                    Integer.parseInt(reqLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
        }else if(reqHQty.equals("0"))
            totalReqQty = Integer.parseInt(reqLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
        else if(reqLQty.equals("0"))
            totalReqQty = Integer.parseInt(reqHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
        else
            totalReqQty=0;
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
            finish();
        }else {
            showAlertDialog("", getResources().getString(R.string.All_changes_will_be_discarded_Do_you_want_to_continue) +
                    "", getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
        }
    }

    private void lisners() {
        try {
            rl_Back.setOnClickListener(view -> {
                if (page.equals("returnAdapter")) {
                    finish();
                }else {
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
                            bundle2.putString("weighingItem", weighingItem);
                            bundle2.putString("invoiceNumber", invoiceNumber);
                            // bundle2.putString("HUom", reqHUom);
                            confirmDialog.setArguments(bundle2);
                            confirmDialog.show(getSupportFragmentManager(), "return");
                        }
                    } catch (Exception e) {
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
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
                                //serial_batch_Adapter.notifyItemChanged(i);
                                // adapter.updateList(item_list);
                            }
                            serial_batch_Adapter.notifyDataSetChanged();
                            checkedCount();
                            updateTotal();

                        }
                    } catch (Exception e) {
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
                        for (int i = 0; i < batch_list.size(); i++) {
                            TempOpenReturnBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatchQty(), "0", itemId, batch_list.get(i).getBatch_Code(), "S");
                        }
//                            }

                        Intent intent = new Intent();
//                        intent.putExtra("Huom", HigherUOMnameid);
//                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                        intent.putExtra("Luom", LowerUOMnameid);
//                        intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                        intent.putExtra("Huom", reqHUom);
                        intent.putExtra("HuomVal", String.valueOf(reqHQty));
                        intent.putExtra("Luom", reqLuomId);
                        intent.putExtra("LuomVal", String.valueOf(reqLQty));
                        intent.putExtra("AdjHuom", HigherUOMnameidAdj);
                        intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
                        intent.putExtra("AdjLuom", LowerUOMnameidAdj);
                        intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
//                        intent.putExtra("Index", String.valueOf(Index));
                        intent.putExtra("PrdId", itemId);
                        intent.putExtra("DelHUomName", HigherUOMname);
                        intent.putExtra("DelLUomName", LowerUOMname);
                        intent.putExtra("reqHuomUPC", reqHuomUPC);
                        intent.putExtra("reqLuomUpc", reqLuomUpc);
                        intent.putExtra("reasonId", reasonId);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("ItemName", ItemName);
                        intent.putExtra("higherReturnPrice", higherReturnPrice);
                        intent.putExtra("lowerReturnPrice", lowerReturnPrice);
                        intent.putExtra("reasonName", reasonName);
                        intent.putExtra("spec", spec);
                        intent.putExtra("weighingItem", weighingItem);
                        if (imagePath != null && !imagePath.isEmpty()) {
                            intent.putExtra("receiptImage", getImageByteArray(imagePath));
                        }
//                        if (imageAsBase64.isEmpty()) {
//                            byte[] byteArrayReceipt = null;
//                            intent.putExtra("receiptImage", byteArrayReceipt);
//                        } else {
//                            byte[] byteArrayReceipt = Base64.decode(imageAsBase64, Base64.DEFAULT);
//                        }
                        setResult(RESULT_OK, intent);
                        finish();

//                        } else {
//                            finish();
//                        }
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Total_serial_qty_must_be_equal_to_total_qty), getResources().getString(R.string.ok), "", "", "");
                    }
//                    } else {
//                        showAlertDialog("Alert", "Total batches entered are not matching with the selling UOM, Try entering proper values",
//                                "Ok", "", "", null);
//                    }
                } catch (Exception e) {
                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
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
        for (int i = 0; i < batch_list.size(); i++) {
            if (batch_list.get(i).getChecked().equals("Y")) {
                totalQty = totalQty + 1;
            }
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
        } catch (IOException e) {
            e.printStackTrace();
        }

        return byteArray;
    }

    private void getRequestHeaderData() {
        try {
            batch_list.clear();
            batch_list.addAll(TempOpenReturnBatchTableAdapter.getAllOpenBatchData(itemId, "S", customer_id, PageName));
            updateTotal();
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

    private void initItemsRecyclerView() {
        try {
            rvSerialBatch = findViewById(R.id.rv_items);
            setCustomerLayoutManager();
            serial_batch_Adapter = new OpenReturnSerialAdapter(this, batch_list, invoiceId, isPage,PageName,page);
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
        try {
            getRequestHeaderData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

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
    public void delete(int pos) {
        updateTotal();
    }

    @Override
    public void SelectionChanged(int pos, int val) {
        try {
            if (val == -1) {
                batch_list.get(pos).setChecked("N");
            } else {
                batch_list.get(pos).setChecked("Y");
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
                TempOpenReturnBatchTableAdapter.deleteByItemId(itemId, PageName, spec);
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