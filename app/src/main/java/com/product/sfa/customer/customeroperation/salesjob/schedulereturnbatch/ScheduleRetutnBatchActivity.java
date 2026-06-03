package com.product.sfa.customer.customeroperation.salesjob.schedulereturnbatch;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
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
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchTotalInvoice;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempScheduledReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnBatchSerialDataTableAdapter;

import java.util.ArrayList;

public class ScheduleRetutnBatchActivity extends AppCompact implements ReturnBatchListener, BatchTotal, CustomAlertDialogOld.OnAlertButtonClickListeners {

    View inventView;
    RelativeLayout rl1, rlBatchWise;
    ImageView ivBack, ivSearch, ivClear, ivFilter;
    EditText etSearch;
    TextView tvTitle, tvDelQty, tvNodata, tvSelectReason, BatchCode, BatchName, tvType, tvItemCode, tvItemName, tvSpec, tvReqHQTy, tvReqLQty, tvReqHUom, tvReqLUom, tvTotalHUom, tvTotalHQty, tvTotalLUom, tvTotalLQty,tvTotalReqQty;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private ApprovalReturnBatchAdapter loadInBatchAdapter;
    String itemCode, itemName, spec, reqHQty, reqLQty, reqHUom, reqLuomName, itemId, weighing_item, reqHUomName, index,reqLuomId,requestId,TransType;
    private Spinner spReason;
    CardView cvSelectReason;
    private ArrayList<SpinnerDataModel> spinnerReason;
    SpinnerAdapter spinnerReasonAdapter;
    LinearLayout ll_excessQty;
    String HigherUOMname = " ", HigherUOMnameId = "", sysLUom, sysLQty, approvalStatus, invoiceId,PageName;
    String LowerUOMname = " ", LowerUOMnameId = " ";
    int higheruomqty;
    double higheruomqtyDb;
    int hloweruomqty;
    double hloweruomqtyDb;
    int totalReqQty = 0;
    double totalReqQtyDb = 0.0;

    String AdjHigherUOMname = " ", AdjHigherUOMnameId = " ", dspId, customer_id, requestNumber, isPage, reasonId = "";
    String AdjLowerUOMname = " ", AdjLowerUOMnameId = " ";
    int Adjhigheruomqty;
    int Adjhloweruomqty;
    double AdjhigheruomqtyDb;
    double AdjhloweruomqtyDb;
    String hUomVal = "";
    String hUomValAdj = "";

    RecyclerView rvItems;
    String[] Item_Name = {"25/4/2023", "25/4/2023"};
    String[] Item_Code = {"PR72635", "PR72635"};
    String[] Cs_Price = {"PC", "PC"};
    String[] Pc_Price = {"10", "6"};
    String[] Cs_Qty = {"7777", "5"};
    String[] Pc_Qty = {"10", "9."};
    Button btDone;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            ReturnBatchDataTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            ScheduledReturnBatchSerialDataTableAdapter.init(this);
            SalesTransactionHeaderTableAdapter.init(this);
            TempScheduledReturnBatchTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            setContentView(R.layout.activity_schedule_retutn_batch);
            getIntentValues();
            cast();
            initValuesToViews();
            if (weighing_item.equals("Y"))
                initItemsRecylerViewDb();
            else
                initItemsRecylerView();
            getItemData();
            setSpinnerReason();
            if (weighing_item.equals("Y")) {
                updateTotalDecimal();
            } else {
                updateTotal();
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
            itemName = getIntent().getStringExtra("ItemName");
            itemCode = getIntent().getStringExtra("ItemCode");
            spec = getIntent().getStringExtra("Spec");
            reqHUom = getIntent().getStringExtra("reqHuom");
            reqLuomName = getIntent().getStringExtra("reqLuomName");
            reqLuomId = getIntent().getStringExtra("reqLuomId");
            reqHQty = getIntent().getStringExtra("reqHQty");
            reqLQty = getIntent().getStringExtra("reqLQty");
            itemId = getIntent().getStringExtra("ItemId");
            weighing_item = getIntent().getStringExtra("weighing_item");
            reqHUomName = getIntent().getStringExtra("reqHuomName");
            index = getIntent().getStringExtra("index");
            customer_id = getIntent().getStringExtra("customer_id");
            requestNumber = getIntent().getStringExtra("requestNumber");
            invoiceId = getIntent().getStringExtra("invoiceId");
            isPage = getIntent().getStringExtra("isPage");
            reasonId = getIntent().getStringExtra("reasonId");
            requestId = getIntent().getStringExtra("requestId");
            PageName = getIntent().getStringExtra("PageName");
            TransType = getIntent().getStringExtra("TransType");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_intentFlag_intent));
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
                if (languageManager.getLang().equals("en"))
                    data.setName(location.get(i).getName());
                else
                    data.setName(location.get(i).getArabic_name());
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
                //if (spinner.getItemAtPosition(i).toString().equalsIgnoreCase(myString)){
                if (spinnerReason.get(i).getId().equals(myString)) {
                    return i;
                }
            }
        }
        catch (Exception ex) {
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
            tvTotalHUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvTotalHQty = findViewById(R.id.tv_total_load_qty_Uom_count);
            tvTotalLUom = findViewById(R.id.tv_total_load_qty_Uom1);
            tvTotalLQty = findViewById(R.id.tv_total_load_qty_Uom_count1);
            tvDelQty = findViewById(R.id.del_qty);
            tvSelectReason = findViewById(R.id.tv_select_reason);
            cvSelectReason = findViewById(R.id.cv_spinner_loc);
            tvTotalReqQty = findViewById(R.id.tv_total_batch_qtys);
            // ll_excessQty = findViewById(R.id.ll_excessQty);

            spinnerReason = new ArrayList<>();
            spReason = findViewById(R.id.sp_reason);
            languageManager = new LanguageManager(this);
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
            tvTitle.setText(getResources().getString(R.string.Batch_Detail));
            tvItemCode.setText(itemCode);
            tvItemName.setText(itemName);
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
//        if (Status.equals("Completed")){
//            ll_excessQty.setVisibility(View.VISIBLE);
//        }
//        else {
//            ll_excessQty.setVisibility(View.GONE);
//        }
            if (invoiceId.equals("") || invoiceId.equals("0")) {
                rlBatchWise.setVisibility(View.VISIBLE);
                tvDelQty.setVisibility(View.GONE);
                tvSelectReason.setVisibility(View.VISIBLE);
                cvSelectReason.setVisibility(View.VISIBLE);
            } else {
                tvDelQty.setVisibility(View.VISIBLE);
                rlBatchWise.setVisibility(View.GONE);
                tvSelectReason.setVisibility(View.GONE);
                cvSelectReason.setVisibility(View.GONE);
            }
            if (isPage.equals("pending")) {
                btDone.setVisibility(View.GONE);
                rlBatchWise.setVisibility(View.GONE);
            } else {
                if ((invoiceId.equals("") || invoiceId.equals("0"))) {
                    rlBatchWise.setVisibility(View.VISIBLE);
                    btDone.setVisibility(View.VISIBLE);
                }
            }
            if (weighing_item.equals("Y")) {

                totalReqQtyDb = (Double.parseDouble(reqHQty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)) +
                        Double.parseDouble(reqLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));

                tvTotalReqQty.setText(String.valueOf(totalReqQtyDb));
            } else {
                totalReqQty = (Integer.parseInt(reqHQty)) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)) +
                        Integer.parseInt(reqLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));

                tvTotalReqQty.setText(String.valueOf(totalReqQty));
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

//        if(weighing_item.equals("Y")){
//            String isDecimal = ItemsUOMTableAdapter.getUomIsDecimal(reqHUom);
//            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
//            double qty = Double.parseDouble(reqHQty);
//            double totalQty = Double.parseDouble(reqHQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
//            double ordqty = 0.0;
//            if(isDecimal.equals("Y")){
//                ordqty = qty;
//            }else {
//                int i = (int)qty;
//                ordqty = (double)i;
//            }
//
//            if(Double.parseDouble(reqHQty) > 0){
//                if(isDecimal.equals("Y")) {
//                    tvReqHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " - " + String.format("%.3f",ordqty));
//                }else {
//                    tvReqHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " - " + String.format("%.0f",ordqty));
//                }
//                if(reqHUom.equals(uomId)){
//                    if(isDecimal.equals("Y")) {
//                        tvReqHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " - " + String.format("%.3f",ordqty));
//                    }else {
//                        tvReqHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " - " + String.format("%.0f",ordqty));
//                    }
//                }else {
//                    if(isDecimal.equals("Y")){
//                        tvReqHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " - " + String.format("%.3f",ordqty) + " " + "("+" 1 " + ItemsUOMTableAdapter.getSingleUomName(reqHUom) +" = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom) + " "+ ItemsUOMTableAdapter.getSingleUomName(uomId) + "   "+String.format("%.3f",ordqty) +" "+ItemsUOMTableAdapter.getSingleUomName(reqHUom) +" = "+ String.format("%.3f",totalQty) +""+ItemsUOMTableAdapter.getSingleUomName(uomId)+" )");
//                    }else{
//                        tvReqHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " - " + String.format("%.0f",ordqty) + " "+"(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqHUom) +" = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom) + " "+ ItemsUOMTableAdapter.getSingleUomName(uomId) + "    "+String.format("%.0f",ordqty) +" "+ItemsUOMTableAdapter.getSingleUomName(reqHUom) +" = "+String.format("%.3f",totalQty) +""+ItemsUOMTableAdapter.getSingleUomName(uomId)+" )");
//
//                    }
//
//                }
//            }
//        }
//        else {
//            String isDecimal = ItemsUOMTableAdapter.getUomIsDecimal(reqHUom);
//            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
//            int qty = Integer.parseInt(reqHQty);
//            int totalQty = Integer.parseInt(reqHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
//
//            if(Integer.parseInt(reqHQty) > 0){
//
//                tvReqHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " - " + reqHQty);
//
//                if(reqHUom.equals(uomId)){
//
//                    tvReqHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " - " + reqHQty);
//                }else {
//
//                    tvReqHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " - " + reqHQty + " "+"(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqHUom) +" = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom) + " "+ ItemsUOMTableAdapter.getSingleUomName(uomId) + "    "+reqHQty +" "+ItemsUOMTableAdapter.getSingleUomName(reqHUom) +" = "+String.valueOf(totalQty) +""+ItemsUOMTableAdapter.getSingleUomName(uomId)+" )");
//
//
//                }
//            }
//        }


    }

    public Boolean getTotalBatchQty(String uomUpc) {
        int totalQty = 0;
        for (int i = 0; i < batch_list.size(); i++) {
            totalQty = totalQty + Integer.parseInt(batch_list.get(i).getBatchQty());
        }
        if (totalQty % Integer.parseInt(uomUpc) == 0) {
            return true;
        } else {
            return false;
        }
    }

    private void listner() {
        try {
            rl1.setOnClickListener(view -> {
                finish();
            });
            btDone.setOnClickListener(view -> {
                try {
//                    String uomUpc = RouteItemsSelUOMTableAdapter.getPrdUomUpc(itemId, reqHUom);
//                    int completeFlag = 0;
//                    if (weighing_item.equals("N")) {
//                        if (getTotalBatchQty(uomUpc)) {
//                            completeFlag = 1;
//                        } else {
//                            completeFlag = 0;
//                        }
//                    } else {
//                        completeFlag = 1;
//                    }
//                    if (completeFlag == 1) {
                    if (batch_list.size() > 0) {
                        if ((invoiceId.equals("") || invoiceId.equals("0"))) {
                            if (weighing_item.equals("Y")) {
                                if (isExcessDb()) {
                                    if (spinnerReason.get(spReason.getSelectedItemPosition()).getId().equals("0")) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                                    } else {
                                        if (TempScheduledReturnBatchTableAdapter.getAllBatchData(itemId, requestNumber, "Y", customer_id, TransType).size() <= 0) {
                                            for (int i = 0; i < batch_list.size(); i++) {
                                                String batchNumber = "";
                                                if (!(invoiceId.equals("") || invoiceId.equals("0"))) {
                                                    batchNumber = batch_list.get(i).getBatch_Code();
                                                } else {
                                                    batchNumber = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS) + i;
                                                }
                                                String invoiceNumber = SalesTransactionHeaderTableAdapter.getInvoiceNumber();
                                                if (PageName.equals("GR")) {
                                                    invoiceNumber = invoiceNumber.replace("INV", "GCR");
                                                } else {
                                                    invoiceNumber = invoiceNumber.replace("INV", "BCR");
                                                }
                                                BatchArrayList list = new BatchArrayList();
                                                list.setSalesNumber(invoiceNumber);
                                                list.setBatch_Date(batch_list.get(i).getBatch_Date());
                                                list.setBatchQty(batch_list.get(i).getBatchQty());
                                                list.setBatch_Uom(batch_list.get(i).getBatchUomId());
                                                list.setItemId(itemId);
                                                list.setBatch_Code(batchNumber);
                                                list.setCusID(customer_id);
                                                list.setRequestNumber(requestNumber);
                                                list.setRetType("SC");
                                                list.setDelQty(batch_list.get(i).getDelQty());
                                                list.setSlbSalId(batch_list.get(i).getSlbSalId());
                                                list.setSalId(batch_list.get(i).getSalId());
                                                list.setTransType(batch_list.get(i).getTransType());
                                                list.setSpec("Y");
                                                list.setChecked("N");
                                                list.setReqId(requestId);
                                                list.setPageRetType(PageName);
                                                list.setInvoiceNumber("0");
                                                if (!batch_list.get(i).getBatchQty().equals("0"))
                                                    TempScheduledReturnBatchTableAdapter.insertAllBatchData(list);
                                            }
                                        } else {
                                            for (int i = 0; i < batch_list.size(); i++) {
                                                TempScheduledReturnBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatchQty(), spinnerReason.get(spReason.getSelectedItemPosition()).getId(), itemId, batch_list.get(i).getBatch_Code(), "Y", TransType);
                                            }
                                        }

                                        Intent intent = new Intent();
                                        intent.putExtra("Huom", HigherUOMnameId);
                                        intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
                                        intent.putExtra("Luom", LowerUOMnameId);
                                        intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
                                        intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                        intent.putExtra("AdjHuomVal", String.valueOf(AdjhigheruomqtyDb));
                                        intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                        intent.putExtra("AdjLuomVal", String.valueOf(AdjhloweruomqtyDb));
                                        intent.putExtra("Index", String.valueOf(index));
                                        intent.putExtra("PrdId", itemId);
                                        intent.putExtra("DelHUomName", HigherUOMname);
                                        intent.putExtra("DelLUomName", LowerUOMname);
                                        intent.putExtra("TransType", TransType);
                                        intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                        setResult(RESULT_OK, intent);
                                        finish();


                                    }
                                } else {
                                    if (TempScheduledReturnBatchTableAdapter.getAllBatchData(itemId, requestNumber, "Y", customer_id, TransType).size() <= 0) {
                                        for (int i = 0; i < batch_list.size(); i++) {
                                            String batchNumber = "";
                                            if (!(invoiceId.equals("") || invoiceId.equals("0"))) {
                                                batchNumber = batch_list.get(i).getBatch_Code();
                                            } else {
                                                batchNumber = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS) + i;
                                            }
                                            String invoiceNumber = SalesTransactionHeaderTableAdapter.getInvoiceNumber();
                                            if (PageName.equals("GR")) {
                                                invoiceNumber = invoiceNumber.replace("INV", "GCR");
                                            } else {
                                                invoiceNumber = invoiceNumber.replace("INV", "BCR");
                                            }
                                            BatchArrayList list = new BatchArrayList();
                                            list.setSalesNumber(invoiceNumber);
                                            list.setBatch_Date(batch_list.get(i).getBatch_Date());
                                            list.setBatchQty(batch_list.get(i).getBatchQty());
                                            list.setBatch_Uom(batch_list.get(i).getBatchUomId());
                                            list.setItemId(itemId);
                                            list.setBatch_Code(batchNumber);
                                            list.setCusID(customer_id);
                                            list.setRequestNumber(requestNumber);
                                            list.setRetType("SC");
                                            list.setDelQty(batch_list.get(i).getDelQty());
                                            list.setSpec("Y");
                                            list.setChecked("N");
                                            list.setReqId(requestId);
                                            list.setPageRetType(PageName);
                                            list.setInvoiceNumber("0");
                                            list.setSlbSalId(batch_list.get(i).getSlbSalId());
                                            list.setTransType(batch_list.get(i).getTransType());
                                            list.setSalId(batch_list.get(i).getSalId());
                                            if (!batch_list.get(i).getBatchQty().equals("0"))
                                                TempScheduledReturnBatchTableAdapter.insertAllBatchData(list);
                                        }
                                    } else {
                                        for (int i = 0; i < batch_list.size(); i++) {
                                            TempScheduledReturnBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatchQty(), spinnerReason.get(spReason.getSelectedItemPosition()).getId(), itemId, batch_list.get(i).getBatch_Code(), "Y", TransType);
                                        }
                                    }
                                    Intent intent = new Intent();
                                    intent.putExtra("Huom", HigherUOMnameId);
                                    intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
                                    intent.putExtra("Luom", LowerUOMnameId);
                                    intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
                                    intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                    intent.putExtra("AdjHuomVal", String.valueOf(AdjhigheruomqtyDb));
                                    intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                    intent.putExtra("AdjLuomVal", String.valueOf(AdjhloweruomqtyDb));
                                    intent.putExtra("Index", String.valueOf(index));
                                    intent.putExtra("PrdId", itemId);
                                    intent.putExtra("DelHUomName", HigherUOMname);
                                    intent.putExtra("DelLUomName", LowerUOMname);
                                    intent.putExtra("TransType", TransType);
                                    intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                    setResult(RESULT_OK, intent);
                                    finish();


                                }
                            }///
                            ///
                            else {
                                if (isExcess()) {
                                    if (spinnerReason.get(spReason.getSelectedItemPosition()).getId().equals("0")) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                                    } else {
                                        if (TempScheduledReturnBatchTableAdapter.getAllBatchData(itemId, requestNumber, "Y", customer_id, TransType).size() <= 0) {
                                            for (int i = 0; i < batch_list.size(); i++) {
                                                String batchNumber = "";
                                                if (!(invoiceId.equals("") || invoiceId.equals("0"))) {
                                                    batchNumber = batch_list.get(i).getBatch_Code();
                                                } else {
                                                    batchNumber = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS) + i;
                                                }
                                                String invoiceNumber = SalesTransactionHeaderTableAdapter.getInvoiceNumber();
                                                if (PageName.equals("GR")) {
                                                    invoiceNumber = invoiceNumber.replace("INV", "GCR");
                                                } else {
                                                    invoiceNumber = invoiceNumber.replace("INV", "BCR");
                                                }
                                                BatchArrayList list = new BatchArrayList();
                                                list.setSalesNumber(invoiceNumber);
                                                list.setBatch_Date(batch_list.get(i).getBatch_Date());
                                                list.setBatchQty(batch_list.get(i).getBatchQty());
                                                list.setBatch_Uom(batch_list.get(i).getBatchUomId());
                                                list.setItemId(itemId);
                                                list.setBatch_Code(batchNumber);
                                                list.setCusID(customer_id);
                                                list.setRequestNumber(requestNumber);
                                                list.setRetType("SC");
                                                list.setDelQty(batch_list.get(i).getDelQty());
                                                list.setSlbSalId(batch_list.get(i).getSlbSalId());
                                                list.setSalId(batch_list.get(i).getSalId());
                                                list.setTransType(batch_list.get(i).getTransType());
                                                list.setSpec("Y");
                                                list.setChecked("N");
                                                list.setReqId(requestId);
                                                list.setPageRetType(PageName);
                                                list.setInvoiceNumber("0");
                                                if (!batch_list.get(i).getBatchQty().equals("0"))
                                                    TempScheduledReturnBatchTableAdapter.insertAllBatchData(list);
                                            }
                                        } else {
                                            for (int i = 0; i < batch_list.size(); i++) {
                                                TempScheduledReturnBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatchQty(), spinnerReason.get(spReason.getSelectedItemPosition()).getId(), itemId, batch_list.get(i).getBatch_Code(), "Y", TransType);
                                            }
                                        }

                                        Intent intent = new Intent();
                                        intent.putExtra("Huom", HigherUOMnameId);
                                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                        intent.putExtra("Luom", LowerUOMnameId);
                                        intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                        intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                        intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
                                        intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                        intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                                        intent.putExtra("Index", String.valueOf(index));
                                        intent.putExtra("PrdId", itemId);
                                        intent.putExtra("DelHUomName", HigherUOMname);
                                        intent.putExtra("DelLUomName", LowerUOMname);
                                        intent.putExtra("TransType", TransType);
                                        intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                        setResult(RESULT_OK, intent);
                                        finish();


                                    }
                                } else {
                                    if (TempScheduledReturnBatchTableAdapter.getAllBatchData(itemId, requestNumber, "Y", customer_id, TransType).size() <= 0) {
                                        for (int i = 0; i < batch_list.size(); i++) {
                                            String batchNumber = "";
                                            if (!(invoiceId.equals("") || invoiceId.equals("0"))) {
                                                batchNumber = batch_list.get(i).getBatch_Code();
                                            } else {
                                                batchNumber = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS) + i;
                                            }
                                            String invoiceNumber = SalesTransactionHeaderTableAdapter.getInvoiceNumber();
                                            if (PageName.equals("GR")) {
                                                invoiceNumber = invoiceNumber.replace("INV", "GCR");
                                            } else {
                                                invoiceNumber = invoiceNumber.replace("INV", "BCR");
                                            }
                                            BatchArrayList list = new BatchArrayList();
                                            list.setSalesNumber(invoiceNumber);
                                            list.setBatch_Date(batch_list.get(i).getBatch_Date());
                                            list.setBatchQty(batch_list.get(i).getBatchQty());
                                            list.setBatch_Uom(batch_list.get(i).getBatchUomId());
                                            list.setItemId(itemId);
                                            list.setBatch_Code(batchNumber);
                                            list.setCusID(customer_id);
                                            list.setRequestNumber(requestNumber);
                                            list.setRetType("SC");
                                            list.setDelQty(batch_list.get(i).getDelQty());
                                            list.setSpec("Y");
                                            list.setChecked("N");
                                            list.setReqId(requestId);
                                            list.setPageRetType(PageName);
                                            list.setInvoiceNumber("0");
                                            list.setSlbSalId(batch_list.get(i).getSlbSalId());
                                            list.setTransType(batch_list.get(i).getTransType());
                                            list.setSalId(batch_list.get(i).getSalId());
                                            if (!batch_list.get(i).getBatchQty().equals("0"))
                                                TempScheduledReturnBatchTableAdapter.insertAllBatchData(list);
                                        }
                                    } else {
                                        for (int i = 0; i < batch_list.size(); i++) {
                                            TempScheduledReturnBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatchQty(), spinnerReason.get(spReason.getSelectedItemPosition()).getId(), itemId, batch_list.get(i).getBatch_Code(), "Y", TransType);
                                        }
                                    }
                                    Intent intent = new Intent();
                                    intent.putExtra("Huom", HigherUOMnameId);
                                    intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                    intent.putExtra("Luom", LowerUOMnameId);
                                    intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                    intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                    intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
                                    intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                    intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                                    intent.putExtra("Index", String.valueOf(index));
                                    intent.putExtra("PrdId", itemId);
                                    intent.putExtra("DelHUomName", HigherUOMname);
                                    intent.putExtra("DelLUomName", LowerUOMname);
                                    intent.putExtra("TransType", TransType);
                                    intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                    setResult(RESULT_OK, intent);
                                    finish();


                                }

                            }
                        } else {

                            if (TempScheduledReturnBatchTableAdapter.getAllBatchData(itemId, requestNumber, "Y", customer_id, TransType).size() <= 0) {
                                for (int i = 0; i < batch_list.size(); i++) {
                                    String batchNumber = "";
                                    if (!(invoiceId.equals("") || invoiceId.equals("0"))) {
                                        batchNumber = batch_list.get(i).getBatch_Code();
                                    } else {
                                        batchNumber = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS) + i;
                                    }
                                    String invoiceNumber = SalesTransactionHeaderTableAdapter.getInvoiceNumber();
                                    if (PageName.equals("GR")) {
                                        invoiceNumber = invoiceNumber.replace("INV", "GCR");
                                    } else {
                                        invoiceNumber = invoiceNumber.replace("INV", "BCR");
                                    }
                                    BatchArrayList list = new BatchArrayList();
                                    list.setSalesNumber(invoiceNumber);
                                    list.setBatch_Date(batch_list.get(i).getBatch_Date());
                                    list.setBatchQty(batch_list.get(i).getBatchQty());
                                    list.setBatch_Uom(batch_list.get(i).getBatchUomId());
                                    list.setItemId(itemId);
                                    list.setBatch_Code(batchNumber);
                                    list.setCusID(customer_id);
                                    list.setRequestNumber(requestNumber);
                                    list.setRetType("SC");
                                    list.setDelQty(batch_list.get(i).getDelQty());
                                    list.setSpec("Y");
                                    list.setChecked("N");
                                    list.setReqId(requestId);
                                    list.setPageRetType(PageName);
                                    list.setInvoiceNumber(batch_list.get(i).getInvoiceNumber());
                                    list.setSlbSalId(batch_list.get(i).getSlbSalId());
                                    list.setSalId(batch_list.get(i).getSalId());
                                    list.setTransType(batch_list.get(i).getTransType());
//                                    if (!batch_list.get(i).getBatchQty().equals("0"))
                                    TempScheduledReturnBatchTableAdapter.insertAllBatchData(list);
                                }
                            } else {
                                for (int i = 0; i < batch_list.size(); i++) {
                                    TempScheduledReturnBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatchQty(), spinnerReason.get(spReason.getSelectedItemPosition()).getId(), itemId, batch_list.get(i).getBatch_Code(), "Y", TransType);
                                }
                            }
                            if (weighing_item.equals("Y")) {
                                Intent intent = new Intent();
                                intent.putExtra("Huom", HigherUOMnameId);
                                intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
                                intent.putExtra("Luom", LowerUOMnameId);
                                intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
                                intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                intent.putExtra("AdjHuomVal", String.valueOf(AdjhigheruomqtyDb));
                                intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                intent.putExtra("AdjLuomVal", String.valueOf(AdjhloweruomqtyDb));
                                intent.putExtra("Index", String.valueOf(index));
                                intent.putExtra("PrdId", itemId);
                                intent.putExtra("DelHUomName", HigherUOMname);
                                intent.putExtra("DelLUomName", LowerUOMname);
                                intent.putExtra("TransType", TransType);
                                intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                setResult(RESULT_OK, intent);
                                finish();
                            } else {
                                Intent intent = new Intent();
                                intent.putExtra("Huom", HigherUOMnameId);
                                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                intent.putExtra("Luom", LowerUOMnameId);
                                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
                                intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                                intent.putExtra("Index", String.valueOf(index));
                                intent.putExtra("PrdId", itemId);
                                intent.putExtra("DelHUomName", HigherUOMname);
                                intent.putExtra("DelLUomName", LowerUOMname);
                                intent.putExtra("TransType", TransType);
                                intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                setResult(RESULT_OK, intent);
                                finish();
                            }

//                        }
                        }
                    } else {
                        if (TempScheduledReturnBatchTableAdapter.getAllBatchData(itemId, requestNumber, "Y", customer_id, TransType).size() <= 0) {
                            for (int i = 0; i < batch_list.size(); i++) {
                                String batchNumber = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS) + i;
                                String invoiceNumber = SalesTransactionHeaderTableAdapter.getInvoiceNumber();
                                if (PageName.equals("GR")) {
                                    invoiceNumber = invoiceNumber.replace("INV", "GCR");
                                } else {
                                    invoiceNumber = invoiceNumber.replace("INV", "BCR");
                                }
                                BatchArrayList list = new BatchArrayList();
                                list.setSalesNumber(invoiceNumber);
                                list.setBatch_Date(batch_list.get(i).getBatch_Date());
                                list.setBatchQty(batch_list.get(i).getBatchQty());
                                list.setBatch_Uom(batch_list.get(i).getBatchUomId());
                                list.setItemId(itemId);
                                list.setBatch_Code(batchNumber);
                                list.setCusID(customer_id);
                                list.setRequestNumber(requestNumber);
                                list.setRetType("SC");
                                list.setDelQty(batch_list.get(i).getDelQty());
                                list.setSpec("Y");
                                list.setChecked("N");
                                list.setReqId(requestId);
                                list.setPageRetType(PageName);
                                list.setInvoiceNumber(batch_list.get(i).getInvoiceNumber());
                                list.setSlbSalId(batch_list.get(i).getSlbSalId());
                                list.setSalId(batch_list.get(i).getSalId());
                                list.setTransType(batch_list.get(i).getTransType());
//                                if (!batch_list.get(i).getBatchQty().equals("0"))
                                TempScheduledReturnBatchTableAdapter.insertAllBatchData(list);
                            }
                        }
                    }
//                    } else {
//                        showAlertDialog("Alert", "Total batches entered are not matching with the selling UOM, Try entering proper values",
//                                "Ok", "", "", null);
//                    }
                } catch (Exception e) {
                    showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "", "");
                }

            });
            rlBatchWise.setOnClickListener(view -> {
                SelectExpDateFragmentReturnQty confirmDialog = new SelectExpDateFragmentReturnQty();
                Bundle bundle2 = new Bundle();
                bundle2.putString("itemId", itemId);
                bundle2.putString("HUom", reqHUom);
                bundle2.putString("cusId", customer_id);
                bundle2.putString("requestNumber", requestNumber);
                bundle2.putString("requestId", requestId);
                bundle2.putString("PageName", PageName);
                bundle2.putString("TransType", TransType);
                bundle2.putString("isWeighing", weighing_item);
                confirmDialog.setArguments(bundle2);
                confirmDialog.show(getSupportFragmentManager(), "expDate");
            });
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
            ArrayList<BatchArrayList> model;
            if (TempScheduledReturnBatchTableAdapter.getAllBatchData(itemId, requestNumber, "Y", customer_id,TransType).size() > 0) {
                model = TempScheduledReturnBatchTableAdapter.getAllBatchData(itemId, requestNumber, "Y", customer_id,TransType);
                for (int i = 0; i < model.size(); i++) {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(model.get(i).getBatch_Code());
                    data.setBatch_Date(model.get(i).getBatch_Date());
                    data.setBatchQty(model.get(i).getBatchQty());
                    data.setBatchUomId(model.get(i).getBatch_Uom());
                    data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                    data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                    data.setDelQty(model.get(i).getDelQty());
                    data.setSlbSalId(model.get(i).getSlbSalId());
                    data.setTransType(model.get(i).getTransType());
                    data.setRequestNumber(model.get(i).getRequestNumber());
                    data.setSalId(model.get(i).getSalId());
                    data.setItemId(itemId);
                    data.setWeighingItem(RouteItemsTableAdapter.getWeighingItem(itemId));
                    batch_list.add(data); //saving data into arraylist
                }
                loadInBatchAdapter.notifyDataSetChanged();
            } else {
                if (!(invoiceId.equals("") || invoiceId.equals("0"))) {
                    model = ScheduledReturnBatchSerialDataTableAdapter.getAllBatchData(itemId, requestNumber, "Y", customer_id,TransType);
                    for (int i = 0; i < model.size(); i++) {
                        BatchArrayList data = new BatchArrayList();
                        data.setBatch_Code(model.get(i).getBatch_Code());
                        data.setBatch_Date(model.get(i).getBatch_Date());
                        data.setBatchQty("0");
                        data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                        data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                        data.setBatchUomId(model.get(i).getBatch_Uom());
                        data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                        data.setDelQty(model.get(i).getDelQty());
                        data.setSlbSalId(model.get(i).getSlbSalId());
                        data.setSalId(model.get(i).getSalId());
                        data.setInvoiceNumber(model.get(i).getInvoiceNumber());
                        data.setTransType(model.get(i).getTransType());
                        data.setItemId(itemId);
                        data.setWeighingItem(RouteItemsTableAdapter.getWeighingItem(itemId));
                        batch_list.add(data); //saving data into arraylist
                    }
                    loadInBatchAdapter.notifyDataSetChanged();
                }
            }
            if (weighing_item.equals("Y")) {
                updateTotalDecimal();
            } else {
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

    private void initItemsRecylerView() {
        try {
            rvItems = findViewById(R.id.rv_items);
            setCustomerLayoutManager();
            loadInBatchAdapter = new ApprovalReturnBatchAdapter(this, batch_list, weighing_item, invoiceId, isPage, reqHQty, reqLQty, String.valueOf(totalReqQty), TransType);
            rvItems.setAdapter(loadInBatchAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void initItemsRecylerViewDb() {
        try {
            rvItems = findViewById(R.id.rv_items);
            setCustomerLayoutManager();
            loadInBatchAdapter = new ApprovalReturnBatchAdapter(this, batch_list, weighing_item, invoiceId, isPage, reqHQty, reqLQty, String.valueOf(totalReqQtyDb), TransType);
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
        getItemData();

    }

    @Override
    public void updateTotal() {
        try {
            if (batch_list.size() > 0) {
                int total = 0;
                int adjTotal = 0,picLowerQtyAdj = 0;
                int picQty = 0,picLowerQty=0;;
                int picQtyAdj = 0;
                String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom);
                String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId);
                int totalReqHqty = (Integer.parseInt(reqHQty) * Integer.parseInt(batchUomUpc)) + (Integer.parseInt(reqLQty) * Integer.parseInt(batchUomLUpc));
                for (int i = 0; i < batch_list.size(); i++) {
                    total = total + Integer.parseInt(batch_list.get(i).getBatchQty());

                }
                if (totalReqHqty >= total) {
                    adjTotal = totalReqHqty - total;
                } else {
                    adjTotal = total - totalReqHqty;
                }

                tvTotalHQty.setText(String.valueOf(total));

                int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                picQty = total / uomUpc;
                picLowerQty = total % uomUpc;
                picQtyAdj = adjTotal / uomUpc;
                picLowerQtyAdj = adjTotal % uomUpc;
                higheruomqty = picQty;
                HigherUOMname = reqHUomName;
                HigherUOMnameId = reqHUom;
                hloweruomqty = picLowerQty;
                LowerUOMname = reqLuomName;
                LowerUOMnameId = reqLuomId;
                Adjhigheruomqty = picQtyAdj;
                AdjHigherUOMname = reqHUomName;
                AdjHigherUOMnameId = reqHUom;

                Adjhloweruomqty = picLowerQtyAdj;
                AdjLowerUOMname = LowerUOMname;
                AdjLowerUOMnameId = reqLuomId;

                if (higheruomqty == 0) {
                    tvTotalHUom.setVisibility(View.GONE);
                    tvTotalHQty.setVisibility(View.GONE);
                } else {
                    tvTotalHUom.setVisibility(View.VISIBLE);
                    tvTotalHQty.setVisibility(View.VISIBLE);
                    tvTotalHUom.setText(HigherUOMname + " : ");
                    tvTotalHQty.setText(String.valueOf(higheruomqty));
                }

                if (hloweruomqty == 0) {
                    tvTotalLUom.setVisibility(View.GONE);
                    tvTotalLQty.setVisibility(View.GONE);
                } else {
                    tvTotalLUom.setVisibility(View.VISIBLE);
                    tvTotalLQty.setVisibility(View.VISIBLE);
                    tvTotalLUom.setText(LowerUOMname + " : ");
                    tvTotalLQty.setText(String.valueOf(hloweruomqty));
                }
                if (isExcess()) {
                    spReason.setEnabled(true);
                    spReason.setAlpha(1f);
                } else {
                    spReason.setEnabled(false);
                    spReason.setAlpha(0.5f);
                }
            } else {
                spReason.setEnabled(false);
                spReason.setAlpha(0.5f);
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
        try {
            if (batch_list.size() > 0) {
                double total = 0.0;
                double adjTotal = 0.0, picLowerQtyAdj = 0.0;
                double picQty = 0.0, picLowerQty = 0.0;
                double picQtyAdj = 0.0;
                String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom);
                String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId);
                double totalReqHqty = (Double.parseDouble(reqHQty) * Double.parseDouble(batchUomUpc)) + (Double.parseDouble(reqLQty) * Double.parseDouble(batchUomLUpc));
                for (int i = 0; i < batch_list.size(); i++) {
                    total = total + Double.parseDouble(batch_list.get(i).getBatchQty());

                }
                if (totalReqHqty >= total) {
                    adjTotal = totalReqHqty - total;
                } else {
                    adjTotal = total - totalReqHqty;
                }

                tvTotalHQty.setText(String.valueOf(total));

                int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                picQty = total / uomUpc;
//                picLowerQty = total % uomUpc;
                picQtyAdj = adjTotal / uomUpc;
                picLowerQtyAdj = adjTotal % uomUpc;
                higheruomqtyDb = picQty;
                HigherUOMname = reqHUomName;
                HigherUOMnameId = reqHUom;
                hloweruomqtyDb = picLowerQty;
                LowerUOMname = reqLuomName;
                LowerUOMnameId = reqLuomId;
                AdjhigheruomqtyDb = picQtyAdj;
                AdjHigherUOMname = reqHUomName;
                AdjHigherUOMnameId = reqHUom;

                AdjhloweruomqtyDb = picLowerQtyAdj;
                AdjLowerUOMname = LowerUOMname;
                AdjLowerUOMnameId = reqLuomId;

                if (higheruomqtyDb == 0) {
                    tvTotalHUom.setVisibility(View.GONE);
                    tvTotalHQty.setVisibility(View.GONE);
                } else {
                    tvTotalHUom.setVisibility(View.VISIBLE);
                    tvTotalHQty.setVisibility(View.VISIBLE);
                    tvTotalHUom.setText(HigherUOMname + " : ");
                    tvTotalHQty.setText(String.valueOf(higheruomqtyDb));
                }

                if (hloweruomqty == 0) {
                    tvTotalLUom.setVisibility(View.GONE);
                    tvTotalLQty.setVisibility(View.GONE);
                } else {
                    tvTotalLUom.setVisibility(View.VISIBLE);
                    tvTotalLQty.setVisibility(View.VISIBLE);
                    tvTotalLUom.setText(LowerUOMname + " : ");
                    tvTotalLQty.setText(String.valueOf(hloweruomqtyDb));
                }
                if (isExcessDb()) {
                    spReason.setEnabled(true);
                    spReason.setAlpha(1f);
                } else {
                    spReason.setEnabled(false);
                    spReason.setAlpha(0.5f);
                }
            } else {
                spReason.setEnabled(false);
                spReason.setAlpha(0.5f);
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

        return false;
    }

    public Boolean isExcess() {
        String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom);
        String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId);

//        String batchUomReqHUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, model.getReq_h_uom_id());
//        String batchUomReqLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, model.getReq_l_uom_id());
//        int totalReqQty = Integer.parseInt(reqHQty) + Integer.parseInt(reqLQty);
        int i = Integer.parseInt(tvTotalHQty.getText().toString().trim());
        int j = Integer.parseInt(tvTotalLQty.getText().toString().trim());

        int totalRtnQty = (higheruomqty) * Integer.parseInt(batchUomUpc)  + (hloweruomqty) * Integer.parseInt(batchUomLUpc);
        if (totalReqQty < totalRtnQty) {
            return true;
        } else {
            return false;
        }
    }
    public Boolean isExcessDb() {
        String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom);
        String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId);

//        String batchUomReqHUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, model.getReq_h_uom_id());
//        String batchUomReqLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, model.getReq_l_uom_id());
//        int totalReqQty = Integer.parseInt(reqHQty) + Integer.parseInt(reqLQty);
        double i = Double.parseDouble(tvTotalHQty.getText().toString().trim());
        double j = Double.parseDouble(tvTotalLQty.getText().toString().trim());

        double totalRtnQty = (higheruomqtyDb) * Double.parseDouble(batchUomUpc)  + (hloweruomqtyDb) * Double.parseDouble(batchUomLUpc);
        if (totalReqQtyDb < totalRtnQty) {
            return true;
        } else {
            return false;
        }
    }
}

