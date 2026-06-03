package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnbatch;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Environment;
import android.util.Base64;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.schedulereturnbatch.ReturnBatchListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;

public class OpenReturnBatchActivity extends AppCompact implements ReturnBatchListener, OpenReturnBatchListerner, CustomAlertDialogOld.OnAlertButtonClickListeners {

    View inventView;
    RelativeLayout rl1, rlBatchWise;
    ImageView ivBack, ivSearch, ivClear, ivFilter;
    EditText etSearch;
    TextView tvTitle, tvDelQty, tvNodata, tvSelectReason, BatchCode, BatchName, tvType, tvItemCode, tvItemName, tvSpec, tvReqHQTy, tvReqLQty, tvReqHUom, tvReqLUom, tvTotalReqQty;
    private ArrayList<BatchArrayListInvoice> batch_list = new ArrayList<>();
    private OpenReturnBatchAdapter loadInBatchAdapter;
    String itemCode,reasonName, ItemName,retType, spec,page,PageName, reqHQty, reqLQty,imagePath, reqHUom, reqLuomName, itemId, reqHUomName, index, reqLuomId, requestId, imageAsBase64,reqHuomUPC,reqLuomUpc,payment_type,higherReturnPrice,lowerReturnPrice;
    private Spinner spReason;
    CardView cvSelectReason;
    private ArrayList<SpinnerDataModel> spinnerReason;
    SpinnerAdapter spinnerReasonAdapter;
    LinearLayout ll_excessQty;
    String HigherUOMname = " ", HigherUOMnameId = "", sysLUom, sysLQty, approvalStatus, invoiceId;
    String LowerUOMname = " ", LowerUOMnameId = " ";
    int higheruomqty;
    int hloweruomqty;
    int totalReqQty = 0;
    double totalReqQtyD = 0;
    double higheruomqtyDb;
    double hloweruomqtyDb;
    String AdjHigherUOMname = " ", AdjHigherUOMnameId = " ", dspId, customer_id, requestNumber, isPage, reasonId = "",weighingItem;
    String AdjLowerUOMname = " ", AdjLowerUOMnameId = " ";
    int Adjhigheruomqty;
    int Adjhloweruomqty;
    double AdjhigheruomqtyDb;
    double AdjhloweruomqtyDb;
    String hUomVal = "";
    String hUomValAdj = "";
    int totalPicQty = 0;
    double totalPicQtyD = 0;


    RecyclerView rvItems;
    String[] Item_Name = {"25/4/2023", "25/4/2023"};
    String[] Item_Code = {"PR72635", "PR72635"};
    String[] Cs_Price = {"PC", "PC"};
    String[] Pc_Price = {"10", "6"};
    String[] Cs_Qty = {"7777", "5"};
    String[] Pc_Qty = {"10", "9."};
    Button btDone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ReturnBatchDataTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        ReasonTableAdapter.init(this);
        TempOpenReturnBatchTableAdapter.init(this);
        SalesTransactionHeaderTableAdapter.init(this);
        setContentView(R.layout.activity_open_return_batch);
        try{
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        getItemData();
        setSpinnerReason();
        if(weighingItem.equals("N")) {
            updateTotal();
        }else {
            updateTotalDecimal();
        }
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
    protected void onResume() {
        super.onResume();
    }

    private void getIntentValues() {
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

    private void setSpinnerReason() {
        try {
            spinnerReason.clear();
            ArrayList<SpinnerDataModel> location = ReasonTableAdapter.getAllReason();
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.select_reasons));
            spinnerReason.add(dataModel);
            for (int i = 0; i < location.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(location.get(i).getId());
                data.setName(location.get(i).getName());
                spinnerReason.add(data);
            }
            spinnerReasonAdapter = new SpinnerAdapter(this, spinnerReason);
            spReason.setAdapter(spinnerReasonAdapter);
            if (!(reasonId.equals("0"))) {
                spReason.setSelection(getIndex(spReason, reasonId));
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private int getIndex(Spinner spinner, String myString) {
        try {
            for (int i = 0; i < spinner.getCount(); i++) {
                if (spinnerReason.get(i).getId().equals(myString)) {
                    return i;
                }
            }
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        return 0;
    }

    private void cast() {
        try {
        inventView = findViewById(R.id.abl_customer_selection);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        tvNodata = findViewById(R.id.tv_nodata);
        BatchCode = findViewById(R.id.tv_item_code_loadin_details_batch);
        BatchName = findViewById(R.id.tv_item_name_load_in_details_adapter);
        rlBatchWise = findViewById(R.id.rlAddBatch);
        tvType = findViewById(R.id.tv_trans_load_in_details_adapter);
        btDone = findViewById(R.id.btn_done_loadin_batch);
        tvSpec = findViewById(R.id.tv_batch_serial_loadin_details_adapter);
        tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
        tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
        tvReqHQTy = findViewById(R.id.tvUOMval);
        tvReqHUom = findViewById(R.id.tvUom);
        tvReqLUom = findViewById(R.id.tvLUom);
        tvReqLQty = findViewById(R.id.tvLUOMval);
        tvDelQty = findViewById(R.id.del_qty);
        tvSelectReason = findViewById(R.id.tv_select_reason);
        cvSelectReason = findViewById(R.id.cv_spinner_loc);
        tvTotalReqQty = findViewById(R.id.tv_total_batch_qtys);
        // ll_excessQty = findViewById(R.id.ll_excessQty);

        spinnerReason = new ArrayList<>();
        spReason = findViewById(R.id.sp_reason);
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initValuesToViews() {
        try {
        tvTitle.setText(getResources().getString(R.string.item_detail));
        tvItemCode.setText(RouteItemsTableAdapter.getSingleItemCode(itemId));
        tvItemName.setText(ItemName);
        tvReqHUom.setText(reqHUomName);
        tvReqLUom.setText(reqLuomName);
            if (reqLQty.equals("0") || reqLQty.contains("0.00")) {
                tvReqLQty.setVisibility(View.GONE);
                tvReqLUom.setVisibility(View.GONE);
            } else {
                tvReqLQty.setVisibility(View.VISIBLE);
                tvReqLUom.setVisibility(View.VISIBLE);
            }
            if (reqHQty.equals("0") || reqHQty.contains("0.00")) {
                tvReqHQTy.setVisibility(View.GONE);
                tvReqHUom.setVisibility(View.GONE);
            } else {
                tvReqHQTy.setVisibility(View.VISIBLE);
                tvReqHUom.setVisibility(View.VISIBLE);
            }
        if (page.equals("returnAdapter")) {
            btDone.setVisibility(View.INVISIBLE);
            rlBatchWise.setVisibility(View.INVISIBLE);
        }else {
            btDone.setVisibility(View.VISIBLE);
            rlBatchWise.setVisibility(View.VISIBLE);
        }


        tvDelQty.setVisibility(View.GONE);
        tvSelectReason.setVisibility(View.GONE);
        cvSelectReason.setVisibility(View.GONE);

//            if (isPage.equals("pending")) {
//                btDone.setVisibility(View.GONE);
//                rlBatchWise.setVisibility(View.GONE);
//            } else {
//                if ((invoiceId.equals("") || invoiceId.equals("0"))) {
//                    rlBatchWise.setVisibility(View.VISIBLE);
//                    btDone.setVisibility(View.VISIBLE);
//                }
//            }

//        totalReqQty = (Integer.parseInt(reqHQty)) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)) +
//                Integer.parseInt(reqLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
//
//        tvTotalReqQty.setText(String.valueOf(totalReqQty));

            if(weighingItem.equals("N")) {
                tvReqHQTy.setText(reqHQty);
                tvReqLQty.setText(reqLQty);

                if (!reqHQty.equals("0") && !reqLQty.equals("0")) {
                    totalReqQty = (Integer.parseInt(reqHQty)) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)) +
                            Integer.parseInt(reqLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                } else if (reqHQty.equals("0"))
                    totalReqQty = Integer.parseInt(reqLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                else if (reqLQty.equals("0"))
                    totalReqQty = Integer.parseInt(reqHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                else
                    totalReqQty = 0;
                tvTotalReqQty.setText(String.valueOf(totalReqQty));
            }else {
                tvReqHQTy.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(reqHQty)));
                tvReqLQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(reqLQty)));
                if (!reqHQty.equals("0") && !reqLQty.equals("0")) {
                    totalReqQtyD = (Double.parseDouble(reqHQty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)) +
                            Double.parseDouble(reqLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                } else if (reqHQty.equals("0"))
                    totalReqQtyD = Double.parseDouble(reqLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                else if (reqLQty.equals("0"))
                    totalReqQtyD = Double.parseDouble(reqHQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                else
                    totalReqQtyD = 0;
                tvTotalReqQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", totalReqQtyD));

            }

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
                totalQty = totalQty + Integer.parseInt(batch_list.get(i).getBatchQty());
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
    public Boolean getTotalCountD() {
        double totalQty = 0;
        try {
            for (int i = 0; i < batch_list.size(); i++) {
                String qtyStr = batch_list.get(i).getBatchQty();
                String safeQty = (qtyStr == null || qtyStr.trim().isEmpty() || qtyStr.equals(".")) ? "0" : qtyStr;
                totalQty = totalQty + Double.parseDouble(safeQty);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        if (totalQty == totalReqQtyD) {
            return true;
        } else {
            return false;
        }
    }
    @Override
    public void onBackPressed() {
        if (page.equals("returnAdapter")) {
            finish();
        }else {
            showAlertDialog("", getResources().getString(R.string.All_changes_will_be_discarded_Do_you_want_to_continue) + "", getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
        }
    }

    private void listner() {
        try {
            rl1.setOnClickListener(view -> {
                if (page.equals("returnAdapter")) {
                    finish();
                }else {
                    showAlertDialog("", getResources().getString(R.string.All_changes_will_be_discarded_Do_you_want_to_continue) +
                            "",  getResources().getString(R.string.yes),  getResources().getString(R.string.no), "back", "");
                }
            });
//            btDone.setOnClickListener(view -> {
//                try {
//                    if(totalReqQty == totalPicQty) {
////                        if (batch_list.size() > 0) {
////                            if (ReturnBatchDataTableAdapter.getAllOpenBatchData(itemId, "Y", customer_id).size() <= 0) {
////                                for (int i = 0; i < batch_list.size(); i++) {
//////                                        String batchNumber = "";
////
//////                                        batchNumber = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS) + i;
////                                    BatchArrayList list = new BatchArrayList();
////                                    list.setBatch_Date(batch_list.get(i).getBatch_Date());
////                                    list.setBatchQty(batch_list.get(i).getBatchQty());
////                                    list.setBatch_Uom(batch_list.get(i).getBatchUomId());
////                                    list.setItemId(itemId);
////                                    list.setBatch_Code(batch_list.get(i).getBatch_Code());
////                                    list.setCusID(customer_id);
////                                    list.setRequestNumber(requestNumber);
////                                    list.setDelQty(batch_list.get(i).getDelQty());
////                                    list.setSpec("Y");
////                                    list.setChecked("N");
////                                    list.setReqId(requestId);
////                                    ReturnBatchDataTableAdapter.insertAllBatchData(list);
////                                }
////                            } else {
//                                for (int i = 0; i < batch_list.size(); i++) {
//                                    TempOpenReturnBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatchQty(), spinnerReason.get(spReason.getSelectedItemPosition()).getId(), itemId, batch_list.get(i).getBatch_Code(), "Y");
//                                }
////                            }
//
//                        if(weighingItem.equals("Y")){
//                            Intent intent = new Intent();
////                            intent.putExtra("Huom", HigherUOMnameId);
////                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
////                            intent.putExtra("Luom", LowerUOMnameId);
////                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
//                            intent.putExtra("Huom", reqHUom);
//                            intent.putExtra("HuomVal", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", reqHQty));
//                            intent.putExtra("Luom", reqLuomId);
//                            intent.putExtra("LuomVal", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", reqLQty));
//
//
//                            intent.putExtra("AdjHuom", AdjHigherUOMnameId);
//                            intent.putExtra("AdjHuomVal", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", AdjhigheruomqtyDb));
//                            intent.putExtra("AdjLuom", AdjLowerUOMnameId);
//                            intent.putExtra("AdjLuomVal", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", AdjhloweruomqtyDb));
////                        intent.putExtra("Index", String.valueOf(index));
//                            intent.putExtra("PrdId", itemId);
//                            intent.putExtra("DelHUomName", HigherUOMname);
//                            intent.putExtra("DelLUomName", LowerUOMname);
//                            intent.putExtra("reqHuomUPC", reqHuomUPC);
//                            intent.putExtra("reqLuomUpc", reqLuomUpc);
//                            intent.putExtra("reasonId", reasonId);
//                            intent.putExtra("payment_type", payment_type);
//                            intent.putExtra("customer_id", customer_id);
//                            intent.putExtra("ItemName", ItemName);
//                            intent.putExtra("higherReturnPrice", higherReturnPrice);
//                            intent.putExtra("lowerReturnPrice", lowerReturnPrice);
//                            intent.putExtra("reasonName", reasonName);
//                            intent.putExtra("spec", spec);
//                            intent.putExtra("weighingItem", weighingItem);
//                            if (imagePath != null && !imagePath.isEmpty()) {
//                                intent.putExtra("receiptImage", getImageByteArray(imagePath));
//                            }
////                        if (imageAsBase64.isEmpty()) {
////                            byte[] byteArrayReceipt = null;
////                            intent.putExtra("receiptImage", byteArrayReceipt);
////                        } else {
////                            byte[] byteArrayReceipt = Base64.decode(imageAsBase64, Base64.DEFAULT);
////                        }
//                            setResult(RESULT_OK, intent);
//                            finish();
//
////                        } else {
////                            finish();
//                        }else {
//                            Intent intent = new Intent();
////                            intent.putExtra("Huom", HigherUOMnameId);
////                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
////                            intent.putExtra("Luom", LowerUOMnameId);
////                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
//                            intent.putExtra("Huom", reqHUom);
//                            intent.putExtra("HuomVal", String.valueOf(reqHQty));
//                            intent.putExtra("Luom", reqLuomId);
//                            intent.putExtra("LuomVal", String.valueOf(reqLQty));
//
//                            intent.putExtra("AdjHuom", AdjHigherUOMnameId);
//                            intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
//                            intent.putExtra("AdjLuom", AdjLowerUOMnameId);
//                            intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
////                        intent.putExtra("Index", String.valueOf(index));
//                            intent.putExtra("PrdId", itemId);
//                            intent.putExtra("DelHUomName", HigherUOMname);
//                            intent.putExtra("DelLUomName", LowerUOMname);
//                            intent.putExtra("reqHuomUPC", reqHuomUPC);
//                            intent.putExtra("reqLuomUpc", reqLuomUpc);
//                            intent.putExtra("reasonId", reasonId);
//                            intent.putExtra("payment_type", payment_type);
//                            intent.putExtra("customer_id", customer_id);
//                            intent.putExtra("ItemName", ItemName);
//                            intent.putExtra("higherReturnPrice", higherReturnPrice);
//                            intent.putExtra("lowerReturnPrice", lowerReturnPrice);
//                            intent.putExtra("reasonName", reasonName);
//                            intent.putExtra("spec", spec);
//                            intent.putExtra("weighingItem", weighingItem);
//                            if (imagePath != null && !imagePath.isEmpty()) {
//                                intent.putExtra("receiptImage", getImageByteArray(imagePath));
//                            }
////                        if (imageAsBase64.isEmpty()) {
////                            byte[] byteArrayReceipt = null;
////                            intent.putExtra("receiptImage", byteArrayReceipt);
////                        } else {
////                            byte[] byteArrayReceipt = Base64.decode(imageAsBase64, Base64.DEFAULT);
////                        }
//                            setResult(RESULT_OK, intent);
//                            finish();
//
////                        } else {
////                            finish();
//                        }
////                        }
//                    }else {
//                        showAlertDialog( getResources().getString(R.string.alert), getResources().getString(R.string.Total_batch_qty_must_be_equal_to_total_qty), getResources().getString(R.string.ok), "", "", "");
//                    }
////                    } else {
////                        showAlertDialog("Alert", "Total batches entered are not matching with the selling UOM, Try entering proper values",
////                                "Ok", "", "", null);
////                    }
//                } catch (Exception e) {
//                    showAlertDialog( getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
//                }
//
//            });
            btDone.setOnClickListener(view -> {
                try {
                    if(weighingItem.equals("Y")){
                        if (getTotalCountD()) {
                            for (int i = 0; i < batch_list.size(); i++) {
                                TempOpenReturnBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatchQty(), spinnerReason.get(spReason.getSelectedItemPosition()).getId(), itemId, batch_list.get(i).getBatch_Code(), "Y");
                            }
                                Intent intent = new Intent();
                                intent.putExtra("Huom", reqHUom);
                                intent.putExtra("HuomVal", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(reqHQty)));
                                intent.putExtra("Luom", reqLuomId);
                                intent.putExtra("LuomVal", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(reqLQty)));


                                intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                intent.putExtra("AdjHuomVal", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", AdjhigheruomqtyDb));
                                intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                intent.putExtra("AdjLuomVal", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", AdjhloweruomqtyDb));
//                        intent.putExtra("Index", String.valueOf(index));
                                intent.putExtra("PrdId", itemId);
                                intent.putExtra("DelHUomName", reqHUomName);
                                intent.putExtra("DelLUomName", reqLuomName);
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
                                setResult(RESULT_OK, intent);
                                finish();

                        }else {
                            showAlertDialog( getResources().getString(R.string.alert), getResources().getString(R.string.Total_batch_qty_must_be_equal_to_total_qty), getResources().getString(R.string.ok), "", "", "");
                        }
                    }else {
                        if (getTotalCount()) {
                            for (int i = 0; i < batch_list.size(); i++) {
                                TempOpenReturnBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatchQty(), spinnerReason.get(spReason.getSelectedItemPosition()).getId(), itemId, batch_list.get(i).getBatch_Code(), "Y");
                            }
                                Intent intent = new Intent();
                                intent.putExtra("Huom", reqHUom);
                                intent.putExtra("HuomVal", String.valueOf(reqHQty));
                                intent.putExtra("Luom", reqLuomId);
                                intent.putExtra("LuomVal", String.valueOf(reqLQty));

                                intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
                                intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
//                        intent.putExtra("Index", String.valueOf(index));
                                intent.putExtra("PrdId", itemId);
                                intent.putExtra("DelHUomName", reqHUomName);
                                intent.putExtra("DelLUomName", reqLuomName);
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
                                setResult(RESULT_OK, intent);
                                finish();

                        }else {
                            showAlertDialog( getResources().getString(R.string.alert), getResources().getString(R.string.Total_batch_qty_must_be_equal_to_total_qty), getResources().getString(R.string.ok), "", "", "");
                        }
                    }

                } catch (Exception e) {
                    showAlertDialog( getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                }

            });
            rlBatchWise.setOnClickListener(view -> {
                if(weighingItem.equals("N")) {
                    if (getTotalCount()) {
                        showAlertDialog( getResources().getString(R.string.alert), getResources().getString(R.string.already_picked_maximum_quantity_for_this_item), getResources().getString(R.string.ok), "", "", "");
                    }
                    else {
                        int balanceQty = (totalReqQty - calculateTotalPicQty());
                        if (balanceQty < 0) {
                            balanceQty = -1 * balanceQty;
                        }
                        String invoiceNumber = SalesTransactionHeaderTableAdapter.getInvoiceNumber();
                        if (PageName.equals("GR")) {
                            invoiceNumber = invoiceNumber.replace("INV", "GCR");
                        } else {
                            invoiceNumber = invoiceNumber.replace("INV", "BCR");
                        }
                        OpenReturnBatchFragment confirmDialog = new OpenReturnBatchFragment();
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("itemId", itemId);
                        bundle2.putString("HUom", reqHUom);
                        bundle2.putString("retType", retType);
                        bundle2.putString("cusId", customer_id);
                        bundle2.putString("requestNumber", requestNumber);
                        bundle2.putString("requestId", requestId);
                        bundle2.putString("PageName", PageName);
                        bundle2.putString("weighingItem", weighingItem);
                        bundle2.putString("balPicQty", String.valueOf(balanceQty));
                        bundle2.putString("invoiceNumber", invoiceNumber);
                        confirmDialog.setArguments(bundle2);
                        confirmDialog.show(getSupportFragmentManager(), "expDate");
                    }
                }else {
                    if (getTotalCountD()) {
                        showAlertDialog( getResources().getString(R.string.alert), getResources().getString(R.string.already_picked_maximum_quantity_for_this_item), getResources().getString(R.string.ok), "", "", "");
                    }
                    else {
                        double balanceQty = (totalReqQtyD - calculateTotalPicQtyD());
                        if (balanceQty < 0) {
                            balanceQty = -1 * balanceQty;
                        }
                        String invoiceNumber = SalesTransactionHeaderTableAdapter.getInvoiceNumber();
                        if (PageName.equals("GR")) {
                            invoiceNumber = invoiceNumber.replace("INV", "GCR");
                        } else {
                            invoiceNumber = invoiceNumber.replace("INV", "BCR");
                        }
                        OpenReturnBatchFragment confirmDialog = new OpenReturnBatchFragment();
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("itemId", itemId);
                        bundle2.putString("HUom", reqHUom);
                        bundle2.putString("retType", retType);
                        bundle2.putString("cusId", customer_id);
                        bundle2.putString("requestNumber", requestNumber);
                        bundle2.putString("requestId", requestId);
                        bundle2.putString("PageName", PageName);
                        bundle2.putString("weighingItem", weighingItem);
                        bundle2.putString("balPicQty", String.valueOf(balanceQty));
                        bundle2.putString("invoiceNumber", invoiceNumber);
                        confirmDialog.setArguments(bundle2);
                        confirmDialog.show(getSupportFragmentManager(), "expDate");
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


//    private void getItemData() {
//        try {
//        batch_list.clear();
//        ArrayList<BatchArrayList> model;
////            if (ReturnBatchDataTableAdapter.getAllOpenBatchData(itemId, "Y", customer_id).size() > 0) {
//        model = TempOpenReturnBatchTableAdapter.getAllOpenBatchData(itemId, "Y", customer_id);
//        for (int i = 0; i < model.size(); i++) {
//            BatchArrayList data = new BatchArrayList();
//            data.setBatch_Code(model.get(i).getBatch_Code());
//            data.setBatch_Date(model.get(i).getBatch_Date());
//            data.setBatchQty(model.get(i).getBatchQty());
//            data.setBatchUomId(model.get(i).getBatch_Uom());
//            data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
//            data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
//            data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
//            data.setDelQty(model.get(i).getDelQty());
//            data.setItemId(itemId);
//            batch_list.add(data); //saving data into arraylist
//        }
//        loadInBatchAdapter.notifyDataSetChanged();
////            }
//
//        updateTotal();
//        } catch (Exception e) {
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
//        }
//
//    }
    private void getItemData() {
        try {
            batch_list.clear();
            batch_list.addAll(TempOpenReturnBatchTableAdapter.getAllOpenBatchData(itemId, "Y", customer_id, PageName));
            if (weighingItem.equals("N")) {
                updateTotal();
            } else {
                updateTotalDecimal();
            }
            loadInBatchAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initItemsRecylerView() {
        try {
            rvItems = findViewById(R.id.rv_items);
            setCustomerLayoutManager();
            loadInBatchAdapter = new OpenReturnBatchAdapter(this, batch_list, isPage, reqHQty, reqLQty, totalReqQty, page, PageName, weighingItem, totalReqQtyD, reqHUom);
            rvItems.setAdapter(loadInBatchAdapter);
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
    public void confirmData() {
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
    public int calculateTotalPicQty() {
        int Total = 0;
        try {
            for (int i = 0; i < batch_list.size(); i++) {

                Total = Total + Integer.parseInt(batch_list.get(i).getBatchQty());
            }

        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        return Total;
    }

    public double calculateTotalPicQtyD() {
        double Total = 0;
        try {
            for (int i = 0; i < batch_list.size(); i++) {
                String qtyStr = batch_list.get(i).getBatchQty();
                String safeQty = (qtyStr == null || qtyStr.trim().isEmpty() || qtyStr.equals(".")) ? "0" : qtyStr;
                Total = Total + Double.parseDouble(safeQty);
            }
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        return Total;
    }

    @Override
    public void updateTotal() {
        try {
//            if (batch_list.size() > 0) {
//            int total = 0;
//            int adjTotal = 0, picLowerQtyAdj = 0;
//            int picQty = 0, picLowerQty = 0;
//            ;
//            int picQtyAdj = 0;
//            String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom);
//            String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId);
//            int totalReqHqty = (Integer.parseInt(reqHQty) * Integer.parseInt(batchUomUpc)) + (Integer.parseInt(reqLQty) * Integer.parseInt(batchUomLUpc));
//            for (int i = 0; i < batch_list.size(); i++) {
//                total = total + Integer.parseInt(batch_list.get(i).getBatchQty());
//                TempOpenReturnBatchTableAdapter.updateQty(itemId,batch_list.get(i).getSalesNumber(),batch_list.get(i).getBatch_Code(),"Y",batch_list.get(i).getBatchQty());
//
//
//            }
//            if (totalReqHqty >= total) {
//                adjTotal = totalReqHqty - total;
//            } else {
//                adjTotal = total - totalReqHqty;
//            }
//
//            tvTotalHQty.setText(String.valueOf(total));
//
//            int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
//            picQty = total / uomUpc;
//            picLowerQty = total % uomUpc;
//            picQtyAdj = adjTotal / uomUpc;
//            picLowerQtyAdj = adjTotal % uomUpc;
//
//            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(itemId));
//
//            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total));
//            higheruomqty = Integer.parseInt(returnArrayH[1]);
//            // picQty = ((higheruomqty));
//            HigherUOMnameId = (returnArrayH[0]);
//            HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);
//
//            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//            hloweruomqty = Integer.parseInt(returnArrayL[1]);
//            //hloweruomqty = ((hloweruomqty));
//            LowerUOMnameId = (returnArrayL[0]);
//            LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);
//
//
//            String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(adjTotal));
//            Adjhigheruomqty = Integer.parseInt(returnArrayHAdj[1]);
//            // picQty = ((higheruomqty));
//            AdjHigherUOMnameId = (returnArrayHAdj[0]);
//            AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);
//
//            String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
//            Adjhloweruomqty = Integer.parseInt(returnArrayLAdj[1]);
//            //hloweruomqty = ((hloweruomqty));
//            AdjLowerUOMnameId = (returnArrayLAdj[0]);
//            AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
////            higheruomqty = picQty;
////            HigherUOMname = reqHUomName;
////            HigherUOMnameId = reqHUom;
////            hloweruomqty = picLowerQty;
////            LowerUOMname = reqLuomName;
////            LowerUOMnameId = reqLuomId;
////            Adjhigheruomqty = picQtyAdj;
////            AdjHigherUOMname = reqHUomName;
////            AdjHigherUOMnameId = reqHUom;
////
////            Adjhloweruomqty = picLowerQtyAdj;
////            AdjLowerUOMname = LowerUOMname;
////            AdjLowerUOMnameId = reqLuomId;
//
//            if (higheruomqty > 0) {
//                tvTotalHUom.setVisibility(View.VISIBLE);
//                tvTotalHQty.setVisibility(View.VISIBLE);
//                tvTotalHUom.setText(HigherUOMname + " : ");
//                tvTotalHQty.setText(String.valueOf(higheruomqty));
//                totalPicQty = (picQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom))) + picLowerQty;
//
//            } else {
//                tvTotalHUom.setVisibility(View.GONE);
//                tvTotalHQty.setVisibility(View.GONE);
//                totalPicQty = 0 + picLowerQty;
//            }
//
//            if (hloweruomqty > 0) {
//                tvTotalLUom.setVisibility(View.VISIBLE);
//                tvTotalLQty.setVisibility(View.VISIBLE);
//                tvTotalLUom.setText(LowerUOMname + " : ");
//                tvTotalLQty.setText(String.valueOf(hloweruomqty));
//                totalPicQty = picLowerQty + (picQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)));
//            } else {
//                tvTotalLUom.setVisibility(View.GONE);
//                tvTotalLQty.setVisibility(View.GONE);
//            }
//            if (isExcess()) {
//                spReason.setEnabled(true);
//                spReason.setAlpha(1f);
//            } else {
//                spReason.setEnabled(false);
//                spReason.setAlpha(0.5f);
//            }
//            } else {
//                spReason.setEnabled(false);
//                spReason.setAlpha(0.5f);
//            }
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }



    @Override
    public void updateTotalDecimal() {
//        try {
//            if (batch_list.size() > 0) {
//            double total = 0;
//            double adjTotal = 0, picLowerQtyAdj = 0;
//            double picQty = 0, picLowerQty = 0;
//            ;
//            double picQtyAdj = 0;
//            String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom);
//            String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId);
//            double totalReqHqty = (Double.parseDouble(reqHQty) * Double.parseDouble(batchUomUpc)) + (Double.parseDouble(reqLQty) * Double.parseDouble(batchUomLUpc));
//            for (int i = 0; i < batch_list.size(); i++) {
//                total = total + Double.parseDouble(batch_list.get(i).getBatchQty());
//                TempOpenReturnBatchTableAdapter.updateQty(itemId,batch_list.get(i).getSalesNumber(),batch_list.get(i).getBatch_Code(),"Y",batch_list.get(i).getBatchQty());
//            }
//            if (totalReqHqty >= total) {
//                adjTotal = totalReqHqty - total;
//            } else {
//                adjTotal = total - totalReqHqty;
//            }
//
//            tvTotalHQty.setText(String.valueOf(total));
//
//            double uomUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
//            picQty = total / uomUpc;
//            picLowerQty = total % uomUpc;
//            picQtyAdj = adjTotal / uomUpc;
//            picLowerQtyAdj = adjTotal % uomUpc;
//
//            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(itemId));
//
//            String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(total));
//            higheruomqtyDb = Double.parseDouble(returnArrayH[1]);
//            // picQty = ((higheruomqty));
//            HigherUOMnameId = (returnArrayH[0]);
//            HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);
//
//            String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
//            hloweruomqtyDb = Double.parseDouble(returnArrayL[1]);
//            //hloweruomqty = ((hloweruomqty));
//            LowerUOMnameId = (returnArrayL[0]);
//            LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);
//
//
//            String[] returnArrayHAdj = getQtyDistributionDb(uomList, String.valueOf(adjTotal));
//            AdjhigheruomqtyDb = Double.parseDouble(returnArrayHAdj[1]);
//            // picQty = ((higheruomqty));
//            AdjHigherUOMnameId = (returnArrayHAdj[0]);
//            AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);
//
//            String[] returnArrayLAdj = getLQtyDistributionDb(uomList, returnArrayHAdj[2]);
//            AdjhloweruomqtyDb = Double.parseDouble(returnArrayLAdj[1]);
//            //hloweruomqty = ((hloweruomqty));
//            AdjLowerUOMnameId = (returnArrayLAdj[0]);
//            AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
//            higheruomqty = picQty;
//            HigherUOMname = reqHUomName;
//            HigherUOMnameId = reqHUom;
//            hloweruomqty = picLowerQty;
//            LowerUOMname = reqLuomName;
//            LowerUOMnameId = reqLuomId;
//            Adjhigheruomqty = picQtyAdj;
//            AdjHigherUOMname = reqHUomName;
//            AdjHigherUOMnameId = reqHUom;
//
//            Adjhloweruomqty = picLowerQtyAdj;
//            AdjLowerUOMname = LowerUOMname;
//            AdjLowerUOMnameId = reqLuomId;

//            if (higheruomqtyDb > 0) {
//                tvTotalHUom.setVisibility(View.VISIBLE);
//                tvTotalHQty.setVisibility(View.VISIBLE);
//                tvTotalHUom.setText(HigherUOMname + " : ");
//                tvTotalHQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", higheruomqtyDb));
//                totalPicQtyD = (higheruomqtyDb * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom))) + (hloweruomqtyDb * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId)));
//
//            } else {
//                tvTotalHUom.setVisibility(View.GONE);
//                tvTotalHQty.setVisibility(View.GONE);
//                totalPicQtyD = 0 + picLowerQty;
//            }
//
//            if (hloweruomqtyDb > 0) {
//                tvTotalLUom.setVisibility(View.VISIBLE);
//                tvTotalLQty.setVisibility(View.VISIBLE);
//                tvTotalLUom.setText(LowerUOMname + " : ");
//                tvTotalLQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", hloweruomqtyDb));
//                totalPicQtyD = (higheruomqtyDb * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom))) + (hloweruomqtyDb * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId)));
//            } else {
//                tvTotalLUom.setVisibility(View.GONE);
//                tvTotalLQty.setVisibility(View.GONE);
//            }
//            if (isExcess()) {
//                spReason.setEnabled(true);
//                spReason.setAlpha(1f);
//            } else {
//                spReason.setEnabled(false);
//                spReason.setAlpha(0.5f);
//            }
//            } else {
//                spReason.setEnabled(false);
//                spReason.setAlpha(0.5f);
//            }
//        } catch (Exception e) {
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
//        }
    }


    @Override
    public void delete(int pos) {
        getItemData();
//        updateTotal();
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

    public static Number convertStringToNumber(String inputString) {
        String cleanedString = inputString.replaceAll("[^0-9.-]", "");
        try {
            return Integer.parseInt(cleanedString);
        } catch (NumberFormatException e1) {
            try {
                return Double.parseDouble(cleanedString);
            } catch (NumberFormatException e2) {
                return null;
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

    public Boolean isDataChangeInAddNew() {
        try {
            for (int i = 0; i < batch_list.size(); i++) {
                if (!(batch_list.get(i).getBatchQty().equals("0"))) {
                    return true;
                }

            }
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        return false;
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

}