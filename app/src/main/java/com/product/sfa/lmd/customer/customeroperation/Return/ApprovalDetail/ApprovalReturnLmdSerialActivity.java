package com.product.sfa.lmd.customer.customeroperation.Return.ApprovalDetail;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
//import com.product.sfalmd.lmd.customer.customeroperation.Return.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.lmd.customer.customeroperation.Return.SelectExpiryDateLmdFragment;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchLMDDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceBatchLmdTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnBatchSerialDataTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class ApprovalReturnLmdSerialActivity extends AppCompatActivity implements ReturnBatchListener,ReturnSerialListener,CustomAlertDialog.OnAlertButtonClickListeners {

    RelativeLayout rl_Back,rlSerialWise;
    RecyclerView rvSerialBatch;
    TextView tvActivityTittle, tvItemCode,tvSelectReason, tvItemName, tvCategory, tvPcCount,tvReqUom,tvReqQty,tvRtnHUom,tvRtnHQty,tvRtnLUom,tvRtnLQty,
            tvHUomName, tvHUomQty, tvLowerUomName, tvLuomQty;
    View inventView;
    ImageView iv_un_checked;
    String Checked="N",Status,cusId,isPage,value;
    Button btn_Done;
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    int totalReqQty = 0;
    int totalQty = 0, totalQtyLower = 0;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    String spec,itemId,itemCode,itemName,reqHuom,reqHUomName,reqHqty,reqLUomName,reqLqty,reqLuomId,Index,requestNumber,invoiceId;

    // private ArrayList<SerialBatchDataModel> serial_batch_List = new ArrayList<>();
    private ApprovalReturnLmdSerialAdapter serial_batch_Adapter;
    String HigherUOMname =" ",HigherUOMnameAdj =" ",sysHigherQty,sysLowerQty,sysHigherUom,sysLowerUom,sysHigherUomName;
    String HigherUOMnameid =" ",HigherUOMnameidAdj =" ",reasonId="",trans_type;
    String LowerUOMname =" ",LowerUOMnameAdj =" ";
    String LowerUOMnameid =" ",LowerUOMnameidAdj =" ";
    int higheruomqty,higheruomqtyAdj;
    int hloweruomqty,hloweruomqtyAdj;
    String[] batchCode = {"B123456","B657899"};
    String[] batchDate = {"12/12/2023","1/1/2023"};
    String[] checked = {"N","N"};
    public ProgressBar progressBar;

    private Spinner spReason;
    private ArrayList<SpinnerDataModel> spinnerReason;
    SpinnerAdapter spinnerReasonAdapter;
    LinearLayout ll_excessQty;
    CardView cvSelectReason;
    LanguageManager languageManager;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
//        ReturnSerialTableAdapter.init(this);
        ReturnBatchLMDDataTableAdapter.init(this);
        ReasonTableAdapter.init(this);
        InvoiceBatchLmdTableAdapter.init(this);
        ScheduledReturnBatchSerialDataTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        TempSerialReturnTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        setContentView(R.layout.activity_approvalreturn_serial);
        TempSerialReturnTableAdapter.deleteDetail();
        TempSerialReturnTableAdapter.deleteTempTable();

        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecyclerView();
        lisners();
        int totalCount = ReturnBatchLMDDataTableAdapter.getBatchDataCount(itemId, requestNumber, "S", cusId,trans_type);
        int length = ScheduledReturnBatchSerialDataTableAdapter.getSerialDataCount(itemId, requestNumber, cusId,trans_type);

        if (totalCount > 0) {
            ArrayList<BatchArrayList> model = ReturnBatchLMDDataTableAdapter.getAllBatchDataNewCheckedData(itemId, requestNumber,trans_type);
            TempSerialReturnTableAdapter.insertLmdSceduledReturnAllBatchDatas(model);
        }else{
            if (!(invoiceId.equals("") || invoiceId.equals("0"))&& length != 0) {
                ArrayList<BatchArrayList> model = ScheduledReturnBatchSerialDataTableAdapter.getAllBatchDataNewCheckedData(itemId, requestNumber, trans_type);
                TempSerialReturnTableAdapter.insertLmdSceduledReturnAllBatchDatas(model);
                ReturnBatchLMDDataTableAdapter.insertAllBatchDataSerial(model);
            }
        }
        rvSerialBatch.scrollToPosition(0);
        getRequestHeaderDataPagination(1,"normal");
//        getRequestHeaderData();
        setSpinnerReason();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void setSpinnerReason() {
        try {
            spinnerReason.clear();
//            ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("PP");
            ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("RTN");
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.select_reasons));
            spinnerReason.add(dataModel);
            for (int i = 0; i < location.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(location.get(i).getId());
                if (languageManager.getLang().equals("en"))
                    data.setName(location.get(i).getReason());
                else
                    data.setName(location.get(i).getArabicReason());
                spinnerReason.add(data);
            }
            spinnerReasonAdapter = new SpinnerAdapter(this, spinnerReason);
            spReason.setAdapter(spinnerReasonAdapter);
            if (!(reasonId.equals("0"))) {
                spReason.setSelection(getIndex(spReason, reasonId));
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "","");
        }

    }
    private int getIndex(Spinner spinner, String myString){
        try {
            for (int i = 0; i < spinner.getCount(); i++) {
                //if (spinner.getItemAtPosition(i).toString().equalsIgnoreCase(myString)){
                if (spinnerReason.get(i).getId().equals(myString)) {
                    return i;
                }
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "","");
        }
        return 0;
    }
    private void cast() {
        try {
            inventView = findViewById(R.id.abl_customer_selection);
            //  ll_excessQty = findViewById(R.id.ll_excessQty);
            rl_Back = inventView.findViewById(R.id.rl_back);
            tvActivityTittle = inventView.findViewById(R.id.tv_activity_title);
            tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
            tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
            tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
            tvCategory = findViewById(R.id.tv_trans_type_load_in_details_adapter);
            rlSerialWise = findViewById(R.id.rl_add_serial_data);
            iv_un_checked = findViewById(R.id.iv_un_checked);
            btn_Done = findViewById(R.id.btn_done_loadin_batch);
            tvReqUom = findViewById(R.id.tvUom);
            tvReqQty = findViewById(R.id.tvUOMval);
            tvRtnHUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvRtnHQty = findViewById(R.id.tv_total_load_qty_Uom_count);
            tvRtnLUom = findViewById(R.id.tv_total_load_qty_Uom1);
            tvRtnLQty = findViewById(R.id.tv_total_load_qty_Uom_count1);
            tvHUomName = findViewById(R.id.tv_higher_uom_name_serial);
            tvLowerUomName = findViewById(R.id.tv_lower_uom_name_serial);
            tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_serial);
            tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_serial);
            spinnerReason = new ArrayList<>();
            spReason = findViewById(R.id.sp_reason);
            tvSelectReason = findViewById(R.id.tv_select_reason);
            cvSelectReason = findViewById(R.id.cv_spinner_loc);
            progressBar = new ProgressBar(this);
            rvSerialBatch = findViewById(R.id.rv_items);
            languageManager = new LanguageManager(this);

        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "","");
        }

    }

    private void getIntentValues() {
        try {
            if (getIntent().hasExtra("ItemName")) {
                spec = getIntent().getStringExtra("spec");
                itemName = getIntent().getStringExtra("ItemName");
                itemId = getIntent().getStringExtra("ItemId");
                itemCode = getIntent().getStringExtra("ItemCode");
                reqHuom = getIntent().getStringExtra("reqHuom");
                reqHUomName = getIntent().getStringExtra("reqHuomName");
                reqHqty = getIntent().getStringExtra("reqHQty");
                reqLUomName = getIntent().getStringExtra("reqLuom");
                reqLuomId = getIntent().getStringExtra("reqLuomId");
                reqLqty = getIntent().getStringExtra("reqLQty");
                Index = getIntent().getStringExtra("index");
                cusId = getIntent().getStringExtra("cusId");
                requestNumber = getIntent().getStringExtra("requestNumber");
                invoiceId = getIntent().getStringExtra("invoiceId");
                isPage = getIntent().getStringExtra("isPage");
                reasonId = getIntent().getStringExtra("reasonId");
                trans_type = getIntent().getStringExtra("trans_type");

            } else {
                throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "","");
        }

    }

    private void initValuesToViews() {
        try {
            tvActivityTittle.setText(getResources().getString(R.string.item_details));
            tvItemCode.setText(itemCode);
            tvItemName.setText(itemName);
//            tvReqUom.setText(reqHUomName + ": ");
//            tvReqQty.setText(reqHqty);
            value = CustomerTableAdapter.getReturnRequestBatch(cusId);
            if (isPage.equals("pending")) {
                btn_Done.setVisibility(View.GONE);
                rlSerialWise.setVisibility(View.GONE);
                iv_un_checked.setVisibility(View.GONE);
            } else {
                boolean hasInvoiceId = invoiceId != null && !invoiceId.isEmpty() && !invoiceId.equals("0");

                Log.d("DEBUG", "hasInvoiceId: " + hasInvoiceId);
                Log.d("DEBUG", "value: " + value);

                if (!hasInvoiceId || (hasInvoiceId && value.equals("N"))) {
                    int length = ScheduledReturnBatchSerialDataTableAdapter.getSerialDataCount(itemId, requestNumber, cusId);

                    if(length>0){
                        rlSerialWise.setVisibility(View.GONE);
                        iv_un_checked.setVisibility(View.VISIBLE);
                    }else{
                        rlSerialWise.setVisibility(View.VISIBLE);
                        iv_un_checked.setVisibility(View.GONE);
                    }
                    // Show rlSerialWise
                    tvSelectReason.setVisibility(View.VISIBLE);
                    cvSelectReason.setVisibility(View.VISIBLE);
                    Log.d("DEBUG", "Showing rlSerialWise");
                } else {
                    // Hide rlSerialWise
                    rlSerialWise.setVisibility(View.GONE);
                    iv_un_checked.setVisibility(View.VISIBLE);
                    tvSelectReason.setVisibility(View.GONE);
                    cvSelectReason.setVisibility(View.GONE);
                    Log.d("DEBUG", "Hiding rlSerialWise");
                }

            }

            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
            int qty = Integer.parseInt(reqHqty);
            totalQty = Integer.parseInt(reqHqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHuom));


            if (Integer.parseInt(reqHqty) > 0) {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqHuom) + " - " + reqHqty);

                if (reqHuom.equals(uomId)) {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqHuom) + " - " + reqHqty);
                } else {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqHuom) + " - " + reqHqty);
                    tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqHuom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHuom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + reqHqty + " " + ItemsUOMTableAdapter.getSingleUomName(reqHuom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            }

            totalQtyLower = Integer.parseInt(reqLqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));

            if (Integer.parseInt(reqLqty) > 0) {

                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLuomId) + " - " + reqLqty);

                if (reqHuom.equals(uomId)) {

                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLuomId) + " - " + reqLqty);
                } else {

                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLuomId) + " - " + reqLqty);
                    tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + reqLqty + " " + ItemsUOMTableAdapter.getSingleUomName(reqLuomId) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            }
            if(!reqHqty.equals("0")&&!reqLqty.equals("0")) {
                totalReqQty = (Integer.parseInt(reqHqty)) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHuom)) +
                        Integer.parseInt(reqLqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
            }else if(reqHqty.equals("0"))
                totalReqQty = Integer.parseInt(reqLqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
            else if(reqLqty.equals("0"))
                totalReqQty = Integer.parseInt(reqHqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHuom));
            else
                totalReqQty=0;
            tvReqQty.setText(String.valueOf(totalReqQty)+" PCS");
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "","");
        }
    }

    private void lisners() {
        try {
            rl_Back.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    TempSerialReturnTableAdapter.deleteDetail();
                    ReturnBatchLMDDataTableAdapter.deleteTempSerialDataTable(requestNumber,itemId);
                    ScheduledReturnBatchSerialDataTableAdapter.deleteTempSerialDataTable(requestNumber,itemId);
                    InvoiceBatchLmdTableAdapter.deleteTempSerialDataTable(requestNumber,itemId);
                    finish();
                }
            });
            rlSerialWise.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
//                        if (getTotalCount()) {
//                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Already_picked_maximum_quantity_for_this_item), getResources().getString(R.string.ok), "", "", "");
//
//                        } else {
                        SelectExpiryDateLmdFragment confirmDialog = new SelectExpiryDateLmdFragment();
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("itemId", itemId);
                        bundle2.putString("retUom", reqHuom);
                        bundle2.putString("cusId", cusId);
                        bundle2.putString("requestNumber", requestNumber);
                        bundle2.putString("trans_type", trans_type);
                        // bundle2.putString("HUom", reqHUom);
                        confirmDialog.setArguments(bundle2);
                        confirmDialog.show(getSupportFragmentManager(), "return");
//                        }
                    } catch (Exception e) {
                        showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                                getResources().getString(R.string.ok),"", "","");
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
                                    Checked = "Y";
                                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.checked));
                                    ArrayList<BatchArrayList> list = new ArrayList<>();
                                    if (invoiceId.equals("") || invoiceId.equals("0")) {
//                                    ReturnBatchLMDDataTableAdapter.UpdateCheckedStatus(itemId, Checked);
                                        list = ReturnBatchLMDDataTableAdapter.getAllBatchData(itemId, requestNumber, "S", cusId,trans_type);
                                    }else {
//                                    ScheduledReturnBatchSerialDataTableAdapter.UpdateCheckedStatus(itemId, Checked);
                                        list = ScheduledReturnBatchSerialDataTableAdapter.getAllSerialDataLmdNew(itemId, requestNumber,  cusId, trans_type);
                                    }
//                                TempSerialReturnTableAdapter.insertSceduledReturnAllBatchDatas(list);
                                    TempSerialReturnTableAdapter.insertSceduledReturnAllBatchDataUpdated(list,Checked,trans_type);
//                                    for (BatchArrayList data : list) {
//                                        data.setChecked(Checked); // Make sure the checked status is updated
//                                    }
//
//                                    // Notify the adapter to update the UI
//                                    serial_batch_Adapter.notifyDataSetChanged();
                                    getRequestHeaderDataPagination(1,"normal");

                                    //for (int i = 0; i < batch_list.size(); i++) {
                                    //  BatchArrayList model = batch_list.get(i);
                                    //model.setChecked("Y");
                                    //serial_batch_Adapter.notifyItemChanged(i);
                                    // adapter.updateList(item_list);
                                    //}
                                    //serial_batch_Adapter.notifyDataSetChanged();
                                    checkedCount();
                                    updateTotal();
                                } finally {
                                    // Hide ProgressBar after execution
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                }
                            }, 500);
                        } else {
                            if (!(isFinishing()) && !progressBar.isShowing()) {
                                progressBar.setCancelable(false);
                                progressBar.show();
                            }
                            new Handler().postDelayed(() -> {
                                try {
                                    Checked = "N";

                                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
                                    //TempSerialReturnTableAdapter.deleteDetail();
                                    ArrayList<BatchArrayList> list = new ArrayList<>();
                                    //for (int i = 0; i < batch_list.size(); i++) {
                                    //  BatchArrayList model = batch_list.get(i);
                                    //model.setChecked("N");
                                    //serial_batch_Adapter.notifyItemChanged(i);
                                    // adapter.updateList(item_list);
                                    //}
                                    //serial_batch_Adapter.notifyDataSetChanged();
                                    if (invoiceId.equals("") || invoiceId.equals("0")) {
                                        list = ReturnBatchLMDDataTableAdapter.getAllBatchData(itemId, requestNumber, "S", cusId,trans_type);
                                    }else {
                                        list = ScheduledReturnBatchSerialDataTableAdapter.getAllSerialDataLmdNew(itemId, requestNumber,  cusId,trans_type);
                                    }
                                    TempSerialReturnTableAdapter.insertSceduledReturnAllBatchDataUpdated(list,Checked,trans_type);
//                                    for (BatchArrayList data : list) {
//                                        data.setChecked(Checked); // Make sure the checked status is updated
//                                    }
//
//                                    // Notify the adapter to update the UI
//                                    serial_batch_Adapter.notifyDataSetChanged();
                                    getRequestHeaderDataPagination(1,"normal");

                                    checkedCount();
                                    updateTotal();
                                } finally {
                                    // Hide ProgressBar after execution
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                }
                            }, 500);
                        }
                    } catch (Exception e) {
                        showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                                getResources().getString(R.string.ok),"", "","");
                    }
                }
            });
            btn_Done.setOnClickListener(v -> {
                try {
                    if (batch_list.size() > 0) {
                        if(getTotalBatchQty()) {
                            if (invoiceId == null || (invoiceId.equals("") || invoiceId.equals("0"))) {
//                                if (value.equals("N")) {
                                    if (isExcess()) {
                                        if (spinnerReason.get(spReason.getSelectedItemPosition()).getId().equals("0")) {
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                                        } else {
                                            saveData();
//
                                            Intent intent = new Intent();
                                            if (HigherUOMnameid.equals("") && LowerUOMnameid.equals("")) {
                                                intent.putExtra("Huom", HigherUOMnameid);
                                                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                                intent.putExtra("Luom", LowerUOMnameid);
                                                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                                intent.putExtra("AdjHuom", HigherUOMnameidAdj);
                                                intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
                                                intent.putExtra("AdjLuom", LowerUOMnameidAdj);
                                                intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
                                                intent.putExtra("Index", String.valueOf(Index));
                                                intent.putExtra("PrdId", itemId);
                                                intent.putExtra("DelHUomName", HigherUOMname);
                                                intent.putExtra("DelHUomName", LowerUOMname);
                                                intent.putExtra("trans_type", trans_type);
                                                intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                                setResult(RESULT_OK, intent);
                                                finish();
                                            } else {
                                                if (Integer.parseInt(reqHqty) != 0) {
                                                    if (reqHuom.equals(HigherUOMnameid) && reqLuomId.equals(LowerUOMnameid)) {
                                                        intent.putExtra("Huom", HigherUOMnameid);
                                                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                                        intent.putExtra("Luom", LowerUOMnameid);
                                                        intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                                    } else if (!reqHuom.equals(HigherUOMnameid) && reqLuomId.equals(HigherUOMnameid)) {
                                                        intent.putExtra("Huom", "");
                                                        intent.putExtra("HuomVal", String.valueOf(0));
                                                        intent.putExtra("Luom", HigherUOMnameid);
                                                        intent.putExtra("LuomVal", String.valueOf(higheruomqty));
                                                    } else if (reqHuom.equals(HigherUOMnameid)) {
                                                        intent.putExtra("Huom", HigherUOMnameid);
                                                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                                        intent.putExtra("Luom", LowerUOMnameid);
                                                        intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                                    }
                                                } else {
                                                    intent.putExtra("Huom", HigherUOMnameid);
                                                    intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                                    intent.putExtra("Luom", LowerUOMnameid);
                                                    intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                                }
//                                            intent.putExtra("Huom", HigherUOMnameid);
//                                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                                            intent.putExtra("Luom", LowerUOMnameid);
//                                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                                intent.putExtra("AdjHuom", HigherUOMnameidAdj);
                                                intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
                                                intent.putExtra("AdjLuom", LowerUOMnameidAdj);
                                                intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
                                                intent.putExtra("Index", String.valueOf(Index));
                                                intent.putExtra("PrdId", itemId);
                                                intent.putExtra("DelHUomName", HigherUOMname);
                                                intent.putExtra("DelHUomName", LowerUOMname);
                                                intent.putExtra("trans_type", trans_type);
                                                intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                                setResult(RESULT_OK, intent);
                                                finish();
                                            }
                                        }
                                    }
                                    else {
                                        saveData();
                                        Intent intent = new Intent();
                                        if (HigherUOMnameid.equals("") && LowerUOMnameid.equals("")) {
                                            intent.putExtra("Huom", HigherUOMnameid);
                                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                            intent.putExtra("Luom", LowerUOMnameid);
                                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                            intent.putExtra("AdjHuom", HigherUOMnameidAdj);
                                            intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
                                            intent.putExtra("AdjLuom", LowerUOMnameidAdj);
                                            intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
                                            intent.putExtra("Index", String.valueOf(Index));
                                            intent.putExtra("PrdId", itemId);
                                            intent.putExtra("DelHUomName", HigherUOMname);
                                            intent.putExtra("DelHUomName", LowerUOMname);
                                            intent.putExtra("trans_type", trans_type);
                                            intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                            setResult(RESULT_OK, intent);
                                            finish();
                                        } else {
                                            if (Integer.parseInt(reqHqty) != 0) {
                                                if (reqHuom.equals(HigherUOMnameid) && reqLuomId.equals(LowerUOMnameid)) {
                                                    intent.putExtra("Huom", HigherUOMnameid);
                                                    intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                                    intent.putExtra("Luom", LowerUOMnameid);
                                                    intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                                } else if (!reqHuom.equals(HigherUOMnameid) && reqLuomId.equals(HigherUOMnameid)) {
                                                    intent.putExtra("Huom", "");
                                                    intent.putExtra("HuomVal", String.valueOf(0));
                                                    intent.putExtra("Luom", HigherUOMnameid);
                                                    intent.putExtra("LuomVal", String.valueOf(higheruomqty));
                                                } else if (reqHuom.equals(HigherUOMnameid)) {
                                                    intent.putExtra("Huom", HigherUOMnameid);
                                                    intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                                    intent.putExtra("Luom", LowerUOMnameid);
                                                    intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                                }
                                            } else {
                                                intent.putExtra("Huom", HigherUOMnameid);
                                                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                                intent.putExtra("Luom", LowerUOMnameid);
                                                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                            }
//                                    intent.putExtra("Huom", HigherUOMnameid);
//                                    intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                                    intent.putExtra("Luom", LowerUOMnameid);
//                                    intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                            intent.putExtra("AdjHuom", HigherUOMnameidAdj);
                                            intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
                                            intent.putExtra("AdjLuom", LowerUOMnameidAdj);
                                            intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
                                            intent.putExtra("Index", String.valueOf(Index));
                                            intent.putExtra("PrdId", itemId);
                                            intent.putExtra("DelHUomName", HigherUOMname);
                                            intent.putExtra("DelHUomName", LowerUOMname);
                                            intent.putExtra("trans_type", trans_type);
                                            intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                            setResult(RESULT_OK, intent);
                                            finish();
                                        }
                                    }
//                                }
                            } else {
                                saveData();
                                Intent intent = new Intent();
                                if(HigherUOMnameid.equals("") && LowerUOMnameid.equals("")){
                                    intent.putExtra("Huom", HigherUOMnameid);
                                    intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                    intent.putExtra("Luom", LowerUOMnameid);
                                    intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                    intent.putExtra("AdjHuom", HigherUOMnameidAdj);
                                    intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
                                    intent.putExtra("AdjLuom", LowerUOMnameidAdj);
                                    intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
                                    intent.putExtra("Index", String.valueOf(Index));
                                    intent.putExtra("PrdId", itemId);
                                    intent.putExtra("DelHUomName", HigherUOMname);
                                    intent.putExtra("DelHUomName", LowerUOMname);
                                    intent.putExtra("trans_type", trans_type);
                                    intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                    setResult(RESULT_OK, intent);
                                    finish();
                                }else {
                                    if (Integer.parseInt(reqHqty) != 0) {
                                        if (reqHuom.equals(HigherUOMnameid) && reqLuomId.equals(LowerUOMnameid)) {
                                            intent.putExtra("Huom", HigherUOMnameid);
                                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                            intent.putExtra("Luom", LowerUOMnameid);
                                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                        } else if (!reqHuom.equals(HigherUOMnameid) && reqLuomId.equals(HigherUOMnameid)) {
                                            intent.putExtra("Huom", "");
                                            intent.putExtra("HuomVal", String.valueOf(0));
                                            intent.putExtra("Luom", HigherUOMnameid);
                                            intent.putExtra("LuomVal", String.valueOf(higheruomqty));
                                        } else if (reqHuom.equals(HigherUOMnameid)) {
                                            intent.putExtra("Huom", HigherUOMnameid);
                                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                            intent.putExtra("Luom", LowerUOMnameid);
                                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                        }
                                    } else {
                                        intent.putExtra("Huom", HigherUOMnameid);
                                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                        intent.putExtra("Luom", LowerUOMnameid);
                                        intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                    }
//                                intent.putExtra("Huom", HigherUOMnameid);
//                                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                                intent.putExtra("Luom", LowerUOMnameid);
//                                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                    intent.putExtra("AdjHuom", HigherUOMnameidAdj);
                                    intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
                                    intent.putExtra("AdjLuom", LowerUOMnameidAdj);
                                    intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
                                    intent.putExtra("Index", String.valueOf(Index));
                                    intent.putExtra("PrdId", itemId);
                                    intent.putExtra("DelHUomName", HigherUOMname);
                                    intent.putExtra("DelHUomName", LowerUOMname);
                                    intent.putExtra("trans_type", trans_type);
                                    intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                    setResult(RESULT_OK, intent);
                                    finish();
                                }
                            }
                        }else {
                            showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.total_serials_entered_are_not_matching_with_the_selling_uom_try_entering_proper_values),
                                    getResources().getString(R.string.ok),"", "","");
                        }
                    } else {
                        finish();
                    }
                } catch (Exception e) {
                    showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                            getResources().getString(R.string.ok),"", "","");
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

                            getRequestHeaderDataPagination( i, "scroll");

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
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "","");
        }
    }

    public Boolean getTotalBatchQty() {
            int totalQty = 0;
            int uomUPCH;
            int uomUPCL;

            String Huom;
            if(reqHqty.equals("0")){
                Huom = "0";
            }else {
                Huom =  reqHuom;
            }
            uomUPCH = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, Huom));
            uomUPCL = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));

            // Count occurrences of "Y" in serial_batch_List
            for (int i = 0; i < batch_list.size(); i++) {
                if ("Y".equals(batch_list.get(i).getChecked())) {
                    totalQty++; // Increment count for "Y"
                }
            }

            if (uomUPCH > 0 && totalQty % uomUPCH == 0) {
                return true;
            } else {
                if (reqLqty.equals("0")) {
                    return false;
                } else {
                    if(reqHqty.equals("0")){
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

    private void saveData() {
        try {
            batch_list.clear();
            batch_list=TempSerialReturnTableAdapter.getAllBatchDataScheduled(itemId,trans_type);
            Checked="N";

            int totalCount = ReturnBatchLMDDataTableAdapter.getBatchDataCount(itemId, requestNumber, "S", cusId,trans_type);

            if (totalCount <= 0) {
                for (int i = 0; i < batch_list.size(); i++) {
                    // String batchNumber = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS)+i;
                    BatchArrayList list = new BatchArrayList();
                    if(batch_list.get(i).getChecked().equals("Y")){
                        list.setBatchQty("1");
                    }
                    else {
                        list.setBatchQty("0");
                    }
                    list.setBatch_Date(batch_list.get(i).getBatch_Date());
                    //list.setBatchQty("1");
//                    list.setBatch_Uom(batch_list.get(i).getBatch_Uom());
                    list.setItemId(itemId);
                    list.setBatch_Code(batch_list.get(i).getBatch_Code());
                    list.setCusID(cusId);
                    list.setRequestNumber(requestNumber);
                    list.setBatch_Uom("2");
                    list.setDelQty("0");
                    list.setSpec("S");
                    list.setChecked(batch_list.get(i).getChecked());
                    list.setTransType(batch_list.get(i).getTransType());
                    ReturnBatchLMDDataTableAdapter.insertAllBatchData(list);
                    InvoiceBatchLmdTableAdapter.insertAllBatchData(list);
//                    ScheduledReturnBatchSerialDataTableAdapter.insertAllSerialDataScheduled(list);
//                    InvoiceBatchLmdTableAdapter.insertAllBatchData(list);
                }
            } else {
                batch_list = TempSerialReturnTableAdapter.getAllBatchDataScheduled(itemId, trans_type);
                Set<String> currentCheckedBatchCodes = new HashSet<>();
                for (BatchArrayList batch : batch_list) {
                    currentCheckedBatchCodes.add(batch.getBatch_Code());
                    BatchArrayList list = new BatchArrayList();
                    if(batch.getChecked().equals("Y")){
                        list.setBatchQty("1");
                    } else {
                        list.setBatchQty("0");
                    }
                    list.setBatch_Date(batch.getBatch_Date());
                    list.setItemId(itemId);
                    list.setBatch_Code(batch.getBatch_Code());
                    list.setCusID(cusId);
                    list.setRequestNumber(requestNumber);
                    list.setBatch_Uom("2");
                    list.setDelQty("0");
                    list.setSpec("S");
                    list.setChecked(batch.getChecked());
                    list.setTransType(batch.getTransType());

                    InvoiceBatchLmdTableAdapter.insertAllBatchData(list);
                }

                ArrayList<BatchArrayList> model = ReturnBatchLMDDataTableAdapter.getAllBatchDataNewCheckedData(itemId, requestNumber, trans_type);
                for (BatchArrayList batch : model) {
                    if (!currentCheckedBatchCodes.contains(batch.getBatch_Code())) {
                        batch.setChecked("N");

                        ReturnBatchLMDDataTableAdapter.updateCheckedStatus(
                                itemId,
                                batch.getBatch_Code(),
                                requestNumber,
                                "N",
                                trans_type
                        );
                    }
                }
            }

        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "","");
        }
    }
    private void getRequestHeaderDataPagination(int count,String type) {
        int length = ScheduledReturnBatchSerialDataTableAdapter.getSerialDataCount(itemId, requestNumber, cusId,trans_type);
        try {
            if (type.equals("normal")) {
                batch_list.clear();
            }
            ArrayList<BatchArrayList> model;
            int totalCount = ReturnBatchLMDDataTableAdapter.getBatchDataCount(itemId, requestNumber, "S", cusId,trans_type);

            if (totalCount > 0) {
                model = ReturnBatchLMDDataTableAdapter.getAllBatchDataPagination(itemId, requestNumber, "S", cusId,count,trans_type);
                for (int i = 0; i < model.size(); i++) {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(model.get(i).getBatch_Code());
                    data.setBatch_Date(model.get(i).getBatch_Date());
                    data.setBatchQty(model.get(i).getBatchQty());
                    data.setBatchUomId(model.get(i).getBatch_Uom());
                    data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHuom));
                    data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                    data.setDelQty(model.get(i).getDelQty());
                    data.setChecked(model.get(i).getChecked());
                    data.setSlbSalId(model.get(i).getSlbSalId());
                    data.setSalId(model.get(i).getSalId());
                    data.setTransType(model.get(i).getTransType());
                    data.setItemId(itemId);
                    data.setRequestNumber(requestNumber);
                    batch_list.add(data); //saving data into arraylist
                }
                serial_batch_Adapter.notifyDataSetChanged();
            } else {
                if (!(invoiceId.equals("") || invoiceId.equals("0"))&& length != 0) {
                    model = ScheduledReturnBatchSerialDataTableAdapter.getAllSerialDatasPagination(itemId, requestNumber, cusId,trans_type, count);

                    for (int i = 0; i < model.size(); i++) {
                        BatchArrayList data = new BatchArrayList();
                        data.setBatch_Code(model.get(i).getBatch_Code());
                        data.setBatch_Date(model.get(i).getBatch_Date());
//                        data.setBatchQty("0");
                        data.setBatchQty(model.get(i).getBatchQty());
                        String uomPrdUpc1 = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHuom);
                        String uomPrdUpc2 = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId);

                        data.setBatchUomUpc(uomPrdUpc1);
                        data.setBatchUomLUpc(uomPrdUpc2);
                        data.setBatchUomId(model.get(i).getBatch_Uom());
                        data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                        data.setDelQty(model.get(i).getDelQty());
                        data.setReqId(model.get(i).getReqId());
                        data.setCusID(model.get(i).getCusID());
                        data.setTransType(model.get(i).getTransType());
                        data.setRequestNumber(requestNumber);
                        data.setChecked(model.get(i).getChecked());
                        data.setSpec("S");
                        data.setItemId(itemId);
                        data.setCusID(cusId);
                        data.setRetType("SC");
                        data.setInvoiceNumber(invoiceId);
                        batch_list.add(data); //saving data into arraylist
                    }
                    serial_batch_Adapter.notifyDataSetChanged();
                }
            }
            updateTotal();
            checkedCount();
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "","");
        }
    }

//    private void getRequestHeaderData() {
////        try {
//            batch_list.clear();
//            ArrayList<com.product.sfalmd.inventory.loadin.batch.BatchArrayList> model;
//            if (ReturnBatchLMDDataTableAdapter.getAllBatchData(itemId, requestNumber, "S", cusId).size() > 0) {
//                model = ReturnBatchLMDDataTableAdapter.getAllBatchData(itemId, requestNumber, "S", cusId);
//                for (int i = 0; i < model.size(); i++) {
//                    BatchArrayList data = new BatchArrayList();
//                    data.setBatch_Code(model.get(i).getBatch_Code());
//                    data.setItemId(itemId);
//                    data.setRequestNumber(requestNumber);
//                    data.setBatch_Date(model.get(i).getBatch_Date());
//                    data.setBatchQty(model.get(i).getBatchQty());
//                    data.setBatchUomId(model.get(i).getBatch_Uom());
//                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
//                    data.setDelQty(model.get(i).getDelQty());
//                    data.setChecked(model.get(i).getChecked());
//                    batch_list.add(data); //saving data into arraylist
//                }
//                serial_batch_Adapter.notifyDataSetChanged();
//            } else {
//                if (invoiceId != null && invoiceId.length() > 0) {
//                    model = ScheduledReturnBatchSerialDataTableAdapter.getAllBatchData(itemId, requestNumber, cusId);
//                    for (int i = 0; i < model.size(); i++) {
//                        BatchArrayList data = new BatchArrayList();
//                        data.setBatch_Code(model.get(i).getBatch_Code());
//                        data.setBatch_Date(model.get(i).getBatch_Date());
//                        data.setBatchQty("0");
//                        data.setBatchUomId(model.get(i).getBatch_Uom());
//                        data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
//                        data.setDelQty(model.get(i).getDelQty());
//                        data.setChecked("N");
//                        batch_list.add(data); //saving data into arraylist
//                    }
//                    serial_batch_Adapter.notifyDataSetChanged();
//                }
//            }
//            checkedCount();
//            updateTotal();
////        }
////        catch (Exception e){
////            showAlertDialog("Alert9", String.valueOf(e), "OK", "", "","");
////        }
//
//    }

    private void initItemsRecyclerView() {
        try {
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvSerialBatch.setLayoutManager(layoutManager);
//            setCustomerLayoutManager();
            serial_batch_Adapter = new ApprovalReturnLmdSerialAdapter(this, batch_list, invoiceId, isPage);
            rvSerialBatch.setAdapter(serial_batch_Adapter);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "","");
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
    public void confirmData()
    {
        getRequestHeaderDataPagination(1,"normal");

    }
//    public void updateTotal() {
//        try {
//            Integer totalAdj = 0;
////            String upc = "";
//            String uomName = "";
//            ArrayList<BatchArrayList> list = new ArrayList<>();
//            if (invoiceId != null && invoiceId.length() > 0) {
//                list = new ArrayList<>();
//                for (int i = 0; i < batch_list.size(); i++) {
//                    BatchArrayList model1 = batch_list.get(i);
//                    if (model1.getChecked().equals("Y")) {
//                        list.add(model1);
//                    }
//                }
//                totalAdj = batch_list.size() - list.size();
//            } else {
//
//                if (batch_list.size() >= Integer.parseInt(reqHqty)) {
//                    totalAdj = batch_list.size() - Integer.parseInt(reqHqty);
//                } else {
//                    totalAdj = Integer.parseInt(reqHqty) - batch_list.size();
//                }
//            }
//            String uomId = String.valueOf(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemId));
////            upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, uomId);
//            uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
//
//
//            if (uomId.equals(reqHuom)) {
//                if (invoiceId != null && invoiceId.length() > 0) {
//                    higheruomqty = list.size();
//                } else {
//                    higheruomqty = batch_list.size();
//                }
//
//                HigherUOMname = uomName;
//                HigherUOMnameid = uomId;
//
//                hloweruomqty = 0;
//                LowerUOMname = "";
//                LowerUOMnameid = "";
//
//                higheruomqtyAdj = totalAdj;
//                HigherUOMnameAdj = uomName;
//                HigherUOMnameidAdj = uomId;
//
//                hloweruomqtyAdj = 0;
//                LowerUOMnameAdj = "";
//                LowerUOMnameidAdj = "";
//            } else {
//
//                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
////                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdDecimalCheck(itemId));
//                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemId));
//                String[] returnArrayH;
//                if (invoiceId != null && invoiceId.length() > 0) {
//                    returnArrayH = getQtyDistribution(uomList, String.valueOf(list.size()));
//                } else {
//                    returnArrayH = getQtyDistribution(uomList, String.valueOf(batch_list.size()));
//                }
//                higheruomqty = Integer.parseInt(returnArrayH[1]);
//                HigherUOMname = returnArrayH[3];
//                HigherUOMnameid = returnArrayH[0];
//
//                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//                hloweruomqty = Integer.parseInt(returnArrayL[1]);
//                LowerUOMname = returnArrayL[3];
//                LowerUOMnameid = returnArrayL[0];
//
//                // tvPcCount.setVisibility(View.GONE);
//                String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(totalAdj));
//                higheruomqtyAdj = Integer.parseInt(returnArrayHAdj[1]);
//                HigherUOMnameAdj = returnArrayHAdj[3];
//                HigherUOMnameidAdj = returnArrayHAdj[0];
//
//                String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
//                hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
//                LowerUOMnameAdj = returnArrayLAdj[3];
//                LowerUOMnameidAdj = returnArrayLAdj[0];
//            }
//            if (hloweruomqty > 0) {
//                tvRtnHUom.setText(HigherUOMname + ":" + higheruomqty + " " + LowerUOMname + ":" + hloweruomqty);
//            } else {
//                tvRtnHUom.setText(HigherUOMname + ":" + higheruomqty);
//            }
//            if(isExcess()){
//                spReason.setEnabled(true);
//                spReason.setAlpha(1f);
//            }
//            else {
//                spReason.setEnabled(false);
//                spReason.setAlpha(0.5f);
//            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert11", String.valueOf(e), "OK", "", "","");
//        }
//
//
//    }

//    public void updateTotal() {
////        try {
//        Integer totalAdj = 0;
//        ArrayList<BatchArrayList> list = new ArrayList<>();
////        if (invoiceId != null && invoiceId.length() > 0) {
////            list = new ArrayList<>();
//            for (int i = 0; i < batch_list.size(); i++) {
//                BatchArrayList model1 = batch_list.get(i);
//                if (model1.getChecked().equals("Y")) {
//                    list.add(model1);
//                }
//            }
//             totalAdj = batch_list.size() - list.size();
////        } else {
////
////            if (batch_list.size() > 0) {
////                totalAdj = batch_list.size();
////            }
////        }
//
//        String lUom,hUom;
//        if(reqHqty.equals("0")){
//            hUom = "0";
//        }else {
//            hUom = reqHuom;
//        }
//        if(reqLqty.equals("0")){
//            lUom = "0";
//        }else {
//            lUom = reqLuomId;
//        }
//
//        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//
//        if(reqHqty.equals("0")){
//            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, lUom));
//
//            String[] returnArrayL = getLQtyDistribution(uomList, String.valueOf(list.size()));
//            hloweruomqty = Integer.parseInt(returnArrayL[1]);
//            LowerUOMname = returnArrayL[3];
//            LowerUOMnameid = returnArrayL[0];
//
//            String[] returnArrayLAdj = getLQtyDistribution(uomList, String.valueOf(totalAdj));
//            hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
//            LowerUOMnameAdj = returnArrayLAdj[3];
//            LowerUOMnameidAdj = returnArrayLAdj[0];
//
//        }else {
//            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, hUom));
//
//
//            ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
//            uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, lUom));
//
//            uomList.addAll(uomList1);
//
//
//            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(list.size()));
//            higheruomqty = Integer.parseInt(returnArrayH[1]);
//            HigherUOMname = returnArrayH[3];
//            HigherUOMnameid = returnArrayH[0];
//
//            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//            hloweruomqty = Integer.parseInt(returnArrayL[1]);
//            LowerUOMname = returnArrayL[3];
//            LowerUOMnameid = returnArrayL[0];
//            //tvUom.setText(HigherUOMname + ":"+higheruomqty + " "+LowerUOMname + ":"+hloweruomqty);
//            //tvPcCount.setText(String.valueOf(list.size()));
////        String higherUpc = RouteItemsSelUOMTableAdapter.getUPC(itemId,sysHigherUom);
////        String lowerUpc = RouteItemsSelUOMTableAdapter.getUPC(itemId,sysLowerUom);
////        Double totalQty = (Double.parseDouble(higherUpc)*Double.parseDouble(sysHigherQty)) + (Double.parseDouble(lowerUpc)*Double.parseDouble(sysLowerQty));
////        Double totalSerial = Double.parseDouble(String.valueOf(list.size()));
////        Double totalVal = totalQty - totalSerial;
//            String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(totalAdj));
//            higheruomqtyAdj = Integer.parseInt(returnArrayHAdj[1]);
//            HigherUOMnameAdj = returnArrayHAdj[3];
//            HigherUOMnameidAdj = returnArrayHAdj[0];
//
//            String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
//            hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
//            LowerUOMnameAdj = returnArrayLAdj[3];
//            LowerUOMnameidAdj = returnArrayLAdj[0];
//
//        }
//
//        if (hloweruomqty > 0) {
//            tvRtnHUom.setText(HigherUOMname + ":" + higheruomqty + " " + LowerUOMname + ":" + hloweruomqty);
//        } else {
//            tvRtnHUom.setText(HigherUOMname + ":" + higheruomqty);
//        }
//
//        if(isExcess()){
//            spReason.setEnabled(true);
//            spReason.setAlpha(1f);
//        }
//        else {
//            spReason.setEnabled(false);
//            spReason.setAlpha(0.5f);
//        }
//
////        }
////        catch (Exception e){
////            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
////        }
//
//
//    }

    public void updateTotal() {
        try {
        if(invoiceId != null && !invoiceId.isEmpty() && !invoiceId.equals("0")){
            Integer totalAdj = 0;
            int totalFinal = 0;
            String upc = "";
            String uomName = "";
            ArrayList<BatchArrayList> list = new ArrayList<>();
            if (invoiceId != null && invoiceId.length() > 0) {
                list = new ArrayList<>();
                for (int i = 0; i < batch_list.size(); i++) {
                    //BatchArrayList model1 = batch_list.get(i);
                    //if (model1.getChecked().equals("Y")) {
                    //  list.add(model1);
                    //}
                }
    //        totalAdj = batch_list.size() - list.size();
                int adj = TempSerialReturnTableAdapter.getCountNew(itemId, trans_type);
                totalFinal = (totalReqQty) - adj;
                totalAdj = adj;
            } else {
                int adj = TempSerialReturnTableAdapter.getCountNew(itemId, trans_type);
                totalFinal = (totalReqQty) - adj;
                totalAdj = adj;
            }
    //
    //            if (batch_list.size() > 0) {
    //                totalAdj = batch_list.size();
    //            }
    //        }

            String lUom, hUom;
            if (reqHqty.equals("0")) {
                hUom = "0";
            } else {
                hUom = reqHuom;
            }
            if (reqLqty.equals("0")) {
                lUom = "0";
            } else {
                lUom = reqLuomId;
            }

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();

            if (reqHqty.equals("0")) {
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, lUom));

                String[] returnArrayL = getLQtyDistribution(uomList, String.valueOf(totalFinal));
                hloweruomqty = Integer.parseInt(returnArrayL[1]);
                LowerUOMname = returnArrayL[3];
                LowerUOMnameid = returnArrayL[0];

                String[] returnArrayLAdj = getLQtyDistribution(uomList, String.valueOf(totalAdj));
                hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
                LowerUOMnameAdj = returnArrayLAdj[3];
                LowerUOMnameidAdj = returnArrayLAdj[0];

            } else {
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, hUom));


                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, lUom));

                uomList.addAll(uomList1);


                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalAdj));
                higheruomqty = Integer.parseInt(returnArrayH[1]);
                HigherUOMname = returnArrayH[3];
                HigherUOMnameid = returnArrayH[0];

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                hloweruomqty = Integer.parseInt(returnArrayL[1]);
                LowerUOMname = returnArrayL[3];
                LowerUOMnameid = returnArrayL[0];
                //tvUom.setText(HigherUOMname + ":"+higheruomqty + " "+LowerUOMname + ":"+hloweruomqty);
                //tvPcCount.setText(String.valueOf(list.size()));
    //        String higherUpc = RouteItemsSelUOMTableAdapter.getUPC(itemId,sysHigherUom);
    //        String lowerUpc = RouteItemsSelUOMTableAdapter.getUPC(itemId,sysLowerUom);
    //        Double totalQty = (Double.parseDouble(higherUpc)*Double.parseDouble(sysHigherQty)) + (Double.parseDouble(lowerUpc)*Double.parseDouble(sysLowerQty));
    //        Double totalSerial = Double.parseDouble(String.valueOf(list.size()));
    //        Double totalVal = totalQty - totalSerial;
                String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(totalAdj));
                higheruomqtyAdj = Integer.parseInt(returnArrayHAdj[1]);
                HigherUOMnameAdj = returnArrayHAdj[3];
                HigherUOMnameidAdj = returnArrayHAdj[0];

                String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
                hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
                LowerUOMnameAdj = returnArrayLAdj[3];
                LowerUOMnameidAdj = returnArrayLAdj[0];

            }

            if (hloweruomqty > 0) {
                tvRtnHUom.setText(HigherUOMname + ":" + higheruomqty + " " + LowerUOMname + ":" + hloweruomqty);
            } else {
                tvRtnHUom.setText(HigherUOMname + ":" + higheruomqty);
            }
        }else{
            String uomName = "";
            int adjTotal = 0;
            ArrayList<BatchArrayList> list = new ArrayList<>();
            for (int i = 0; i < batch_list.size(); i++) {
                BatchArrayList model1 = batch_list.get(i);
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
            if (reqHuom.equals(uomId)) {
                higheruomqty = list.size();
                HigherUOMname = uomName;
                HigherUOMnameid = uomId;

                hloweruomqty = 0;
                LowerUOMname = "";
                LowerUOMnameid = "";
                if (hloweruomqty > 0) {
                    tvRtnHUom.setText(HigherUOMname + ":" + higheruomqty + " " + LowerUOMname + ":" + hloweruomqty);
                } else {
                    tvRtnHUom.setText(HigherUOMname + ":" + higheruomqty);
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

                String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(totalAdj));
                higheruomqtyAdj = Integer.parseInt(returnArrayHAdj[1]);
                HigherUOMnameAdj = returnArrayHAdj[3];
                HigherUOMnameidAdj = returnArrayHAdj[0];

                String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
                hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
                LowerUOMnameAdj = returnArrayLAdj[3];
                LowerUOMnameidAdj = returnArrayLAdj[0];


                if (hloweruomqty > 0) {
                    tvRtnHUom.setText(HigherUOMname + ":" + higheruomqty + " " + LowerUOMname + ":" + hloweruomqty);
                } else {
                    tvRtnHUom.setText(HigherUOMname + ":" + higheruomqty);
                }
            }
        }
        if(isExcess()){
            spReason.setEnabled(true);
            spReason.setAlpha(1f);
        }
        else {
            spReason.setEnabled(false);
            spReason.setAlpha(0.5f);
        }

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }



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
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "","");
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
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "","");
        }

        return returnArray;
    }

    @Override
    public void delete(int pos) {
//        ReturnSerialTableAdapter.deleteSerialData(serial_batch_List.get(pos).getDspSerialId());
//        serial_batch_List.remove(pos);
//        serialBatchList.remove(position);
//        notifyItemRemoved(position);
//        notifyItemRangeChanged(position, serialBatchList.size());

        updateTotal();
    }

    @Override
    public void SelectionChanged(int pos, int val) {
        try {
            if (val == -1) {
                batch_list.get(pos).setChecked("N");
                TempSerialReturnTableAdapter.deleteDetaildata(itemId,batch_list.get(pos).getBatch_Code());
            } else {
                batch_list.get(pos).setChecked("Y");
                TempSerialReturnTableAdapter.insertAllSerailDataScheduled(batch_list.get(pos),trans_type);
            }
            serial_batch_Adapter.notifyItemChanged(pos);
            checkedCount();
            updateTotal();
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "","");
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
    private void checkedCount() {
        try {
//            ArrayList<BatchArrayList> list = new ArrayList<>();
//            for (int i = 0; i < batch_list.size(); i++) {
//                BatchArrayList model1 = batch_list.get(i);
//                if (model1.getChecked().equals("Y")) {
//                    list.add(model1);
//                }
//            }
//
//            int Count = (list.size());
            int Count = totalReqQty;

            int CheckCount= TempSerialReturnTableAdapter.getCountNew(itemId,trans_type);
            if (Count == CheckCount) {
                Checked = "Y";
                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));

            } else {
                Checked = "N";
                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "","");
        }



    }
//    public Boolean isExcess() {
//            if ((Integer.parseInt(reqHqty) <= higheruomqty)) {
//                return true;
//            } else {
//                return false;
//            }
//
//    }

    public Boolean isExcess() {
//        if (Integer.parseInt(reqHqty) < higheruomqty) {
//            return true;
//        } else {
//            return false;
//        }

        String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, HigherUOMnameid);
        String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, LowerUOMnameid);

//        String batchUomReqHUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, model.getReq_h_uom_id());
//        String batchUomReqLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, model.getReq_l_uom_id());
//        int totalReqQty = Integer.parseInt(reqHQty) + Integer.parseInt(reqLQty);
        int totalRtnQty = (higheruomqty) * Integer.parseInt(batchUomUpc)  + (hloweruomqty) * Integer.parseInt(batchUomLUpc);
//        int totalRtnQty = (higheruomqty)  + (hloweruomqty) ;
        int adj= TempSerialReturnTableAdapter.getCountNew(itemId);
        if (totalReqQty < adj) {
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
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

}