package com.product.sfa.lmd.customer.customeroperation.Return.ApprovalDetail;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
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
import com.product.sfa.customer.customeroperation.salesjob.schedulereturnbatch.ReturnBatchListener;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.lmd.customer.customeroperation.Return.BatchTotal;
import com.product.sfa.lmd.customer.customeroperation.Return.SelectExpDateFragmentLmdReturnQty;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.InvoiceBatchLmdTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchLMDDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnBatchSerialDataTableAdapter;

import java.util.ArrayList;

public class ApprovalReturnLmdBatchActivity extends AppCompatActivity implements ReturnBatchListener, BatchTotal,CustomAlertDialog.OnAlertButtonClickListeners,ReturnSerialListener {

    View inventView;
    RelativeLayout rl1,rlBatchWise;
    ImageView ivBack,ivSearch, ivClear, ivFilter;
    EditText etSearch;
    TextView tvTitle,tvDelQty,tvNodata,tvSelectReason,tvTotalReqQty,BatchName,tvType,tvItemCode,tvItemName,tvSpec,tvReqHQTy,tvReqLQty,tvReqHUom,tvReqLUom,tvTotalHUom,tvTotalHQty,tvTotalLUom,tvTotalLQty,
    tvHUomName, tvHUomQty, tvLowerUomName, tvLuomQty;
    private ArrayList<com.product.sfa.inventory.loadin.batch.BatchArrayList> batch_list = new ArrayList<>();
    private ApprovalReturnLmdBatchAdapter loadInBatchAdapter;
     String itemCode,itemName,spec,reqHQty,reqLQty,reqHUom,reqLUom,itemId,weighing_item,reqHUomName,index,reqLuomId;
    private Spinner spReason;
    CardView cvSelectReason;
    private ArrayList<SpinnerDataModel> spinnerReason;
    SpinnerAdapter spinnerReasonAdapter;
    LinearLayout ll_excessQty;
    String HigherUOMname =" ",HigherUOMnameId="",sysLUom,sysLQty,approvalStatus,invoiceId,trans_type;
    String LowerUOMname =" ",LowerUOMnameId =" ";
    int higheruomqty;
    int hloweruomqty;
    double higheruomqtyDb;
    double hloweruomqtyDb;
    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,cusId,requestNumber,isPage,reasonId="";
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ";
    int Adjhigheruomqty;
    int Adjhloweruomqty ;
    double AdjhigheruomqtyDb;
    double AdjhloweruomqtyDb;
    String hUomVal = "";
    String hUomValAdj = "";
    int totalReqQty = 0;
    double totalReqQtydb = 0;
    int totalQty = 0, totalQtyLower = 0;
    double totalQtydb = 0, totalQtyLowerdb = 0;
    LanguageManager languageManager;

    RecyclerView rvItems;
    String[] Item_Name = {"25/4/2023","25/4/2023"};
    String[] Item_Code={"PR72635","PR72635"};
    String[] Cs_Price={"PC","PC"};
    String[] Pc_Price={"10","6"};
    String[] Cs_Qty={"7777","5"};
    String[] Pc_Qty={"10","9."};
    Button btDone;
    String value;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        ReturnBatchLMDDataTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        ReasonTableAdapter.init(this);
        ScheduledReturnBatchSerialDataTableAdapter.init(this);
        InvoiceBatchLmdTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        setContentView(R.layout.activity_approvalreturn_batch);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        getItemData();
        setSpinnerReason();
        if(weighing_item.equals("Y")){
            updateTotalDecimal();
        }
        else {
            updateTotal();
        }
        listner();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }



    @Override
    protected void onResume() {
        super.onResume();
    }

    private void getIntentValues() {
        try{
        if (getIntent().hasExtra("ItemName")) {
            itemName = getIntent().getStringExtra("ItemName");
            itemCode = getIntent().getStringExtra("ItemCode");
            spec = getIntent().getStringExtra("Spec");
            reqHUom = getIntent().getStringExtra("reqHuom");
            reqLUom = getIntent().getStringExtra("reqLuom");
            reqHQty = getIntent().getStringExtra("reqHQty");
            reqLQty = getIntent().getStringExtra("reqLQty");
            itemId = getIntent().getStringExtra("ItemId");
            weighing_item = getIntent().getStringExtra("weighing_item");
            reqHUomName = getIntent().getStringExtra("reqHuomName");
            index = getIntent().getStringExtra("index");
            cusId = getIntent().getStringExtra("cusId");
            requestNumber = getIntent().getStringExtra("requestNumber");
            invoiceId = getIntent().getStringExtra("invoiceId");
            isPage = getIntent().getStringExtra("isPage");
            reasonId = getIntent().getStringExtra("reasonId");
            reqLuomId = getIntent().getStringExtra("reqLuomId");
            trans_type = getIntent().getStringExtra("trans_type");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void setSpinnerReason() {
       // try {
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
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }

    }
    private int getIndex(Spinner spinner, String myString){
        //try {
            for (int i = 0; i < spinner.getCount(); i++) {
                //if (spinner.getItemAtPosition(i).toString().equalsIgnoreCase(myString)){
                if (spinnerReason.get(i).getId().equals(myString)) {
                    return i;
                }
            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert1", String.valueOf(e), "OK", "", "","");
//        }
        return 0;
    }
    private void cast() {
        try {
            inventView = findViewById(R.id.abl_customer_selection);
            rl1 = inventView.findViewById(R.id.rl_title);
            tvTitle = inventView.findViewById(R.id.tv_activity_title);
            tvNodata = findViewById(R.id.tv_nodata);
            rlBatchWise = findViewById(R.id.rlAddBatch);
            tvType = findViewById(R.id.tv_trans_load_in_details_adapter);
            btDone = findViewById(R.id.btn_done_loadin_batch);
            tvSpec = findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
            tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
//            tvReqHQTy = findViewById(R.id.tvUOMval);
//            tvReqHUom = findViewById(R.id.tvUom);
//            tvReqLUom = findViewById(R.id.tvLUom);
//            tvReqLQty = findViewById(R.id.tvLUOMval);
            tvTotalHUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvTotalHQty = findViewById(R.id.tv_total_load_qty_Uom_count);
            tvTotalLUom = findViewById(R.id.tv_total_load_qty_Uom1);
            tvTotalLQty = findViewById(R.id.tv_total_load_qty_Uom_count1);
            tvHUomName = findViewById(R.id.tv_higher_uom_name_serial);
            tvLowerUomName = findViewById(R.id.tv_lower_uom_name_serial);
            tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_serial);
            tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_serial);
            tvDelQty = findViewById(R.id.del_qty);
            tvSelectReason = findViewById(R.id.tv_select_reason);
            cvSelectReason = findViewById(R.id.cv_spinner_loc);
            tvTotalReqQty = findViewById(R.id.tv_total_batch_qtys);

            // ll_excessQty = findViewById(R.id.ll_excessQty);

            spinnerReason = new ArrayList<>();
            spReason = findViewById(R.id.sp_reason);
            languageManager = new LanguageManager(this);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "","");
        }
    }
    private void initValuesToViews() {
        try {
        tvTitle.setText(getResources().getString(R.string.item_details));
        tvItemCode.setText(itemCode);
        tvItemName.setText(itemName);
        value = CustomerTableAdapter.getReturnRequestBatch(cusId);

        if (reqLQty.equals("0") || reqLQty.contains("0.00")) {

            tvTotalLQty.setVisibility(View.GONE);
            tvTotalLUom.setVisibility(View.GONE);
        } else {
            tvTotalLQty.setVisibility(View.VISIBLE);
            tvTotalLUom.setVisibility(View.VISIBLE);
        }
        if (isPage.equals("pending")) {
            btDone.setVisibility(View.GONE);
            rlBatchWise.setVisibility(View.GONE);
        } else {
            boolean hasInvoiceId = invoiceId != null && !invoiceId.isEmpty() && !invoiceId.equals("0");

            if (!hasInvoiceId || (hasInvoiceId && value.equals("N"))) {
//                int length = ScheduledReturnBatchSerialDataTableAdapter.getSerialDataCount(itemId, requestNumber, cusId, trans_type);
//
//                if (length > 0) {
//                    rlBatchWise.setVisibility(View.GONE);
//                } else {
//                    rlBatchWise.setVisibility(View.VISIBLE);
//                }
                tvDelQty.setVisibility(View.GONE);
                btDone.setVisibility(View.VISIBLE);
                tvSelectReason.setVisibility(View.VISIBLE);
                cvSelectReason.setVisibility(View.VISIBLE);
            } else {
                rlBatchWise.setVisibility(View.GONE);
                tvDelQty.setVisibility(View.VISIBLE);
                btDone.setVisibility(View.VISIBLE);
                tvSelectReason.setVisibility(View.GONE);
                cvSelectReason.setVisibility(View.GONE);
            }


        }
        String uomId = RouteItemsTableAdapter.getBaseUom(itemId);



        if (weighing_item.equals("Y"))
        {
            totalQtydb = Double.parseDouble(reqHQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));


            if (Double.parseDouble(reqHQty) > 0) {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " - " + reqHQty);

                if (reqHUom.equals(uomId)) {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " - " + reqHQty);
                } else {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " - " + reqHQty);
                    tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + reqHQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            }

            totalQtyLowerdb = Double.parseDouble(reqLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));

            if (Double.parseDouble(reqLQty) > 0) {

                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLuomId) + " - " + reqLQty);

                if (reqHUom.equals(uomId)) {

                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLuomId) + " - " + reqLQty);
                } else {

                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLuomId) + " - " + reqLQty);
                    tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + reqLQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqLuomId) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            }
            totalReqQtydb = (Double.parseDouble(reqHQty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId,reqHUom)) +
                    Double.parseDouble(reqLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));

//            totalReqQty = (Integer.parseInt(reqHQty)) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId,reqHUom)) +
//                    Integer.parseInt(reqLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));

            tvTotalReqQty.setText(String.valueOf(totalReqQtydb));

        }
        else
        {
        totalQty = Integer.parseInt(reqHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));


        if (Integer.parseInt(reqHQty) > 0) {

            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " - " + reqHQty);

            if (reqHUom.equals(uomId)) {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " - " + reqHQty);
            } else {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " - " + reqHQty);
                tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + reqHQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


            }
        }

        totalQtyLower = Integer.parseInt(reqLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));

        if (Integer.parseInt(reqLQty) > 0) {

            tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLuomId) + " - " + reqLQty);

            if (reqHUom.equals(uomId)) {

                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLuomId) + " - " + reqLQty);
            } else {

                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLuomId) + " - " + reqLQty);
                tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + reqLQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqLuomId) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


            }
        }
        totalReqQty = (Integer.parseInt(reqHQty)) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)) +
                Integer.parseInt(reqLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));

        totalReqQty = (Integer.parseInt(reqHQty)) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)) +
                Integer.parseInt(reqLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));

        tvTotalReqQty.setText(String.valueOf(totalReqQty));
    }
            if(reqHQty.equals("0")||reqHQty.equals("0.00")||reqHQty.equals("0.000")){
                tvHUomName.setVisibility(View.GONE);
                tvHUomQty.setVisibility(View.GONE);
            }else {
                tvHUomName.setVisibility(View.VISIBLE);
                tvHUomQty.setVisibility(View.VISIBLE);
            }

            if(reqLQty.equals("0")){
                tvLowerUomName.setVisibility(View.GONE);
                tvLuomQty.setVisibility(View.GONE);
            }else {
                tvLowerUomName.setVisibility(View.VISIBLE);
                tvLuomQty.setVisibility(View.VISIBLE);
            }

//        }
//        catch (Exception e){
//            showAlertDialog("Alert3", String.valueOf(e), "OK", "", "","");
//        }
//        if(weighing_item.equals("Y")){
//            String isDecimal = ItemsUOMTableAdapter.getUomIsDecimal(reqHUom);
//            String uomId = ItemsTableAdapter.getBaseUom(itemId);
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
//            String uomId = ItemsTableAdapter.getBaseUom(itemId);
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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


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

    private void listner(){
   //     try {
            rl1.setOnClickListener(view -> {
                finish();
            });
            btDone.setOnClickListener(view -> {
//                try {
//                    String uomUpc = RouteItemsSelUOMTableAdapter.getPrdUomUpc(itemId, reqHUom);
//                    int completeFlag = 0;
////                    if (weighing_item.equals("N")) {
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
//                if(isDataChangeInAddNew()) {
                    if(getTotalBatchQty()) {
                        if (invoiceId == null || (invoiceId.equals("") || invoiceId.equals("0"))) {
                            boolean excess =false;
                            if (weighing_item.equals("Y"))
                                excess=isExcessDb();
                            else
                               excess= isExcess();
                            if (excess) {
                                if (spinnerReason.get(spReason.getSelectedItemPosition()).getId().equals("0")) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                                } else {
                                    if (ReturnBatchLMDDataTableAdapter.getAllBatchData(itemId, requestNumber, "Y", cusId,trans_type).size() <= 0) {
                                        for (int i = 0; i < batch_list.size(); i++) {
                                            String batchNumber = "";
                                            if (invoiceId != null && !(invoiceId.equals("") || invoiceId.equals("0"))) {
                                                batchNumber = batch_list.get(i).getBatch_Code();
                                            } else {
                                                batchNumber = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS) + i;
                                            }
//                                                com.product.sfalmd.inventory.loadin.batch.BatchArrayList list = new BatchArrayList();
                                            com.product.sfa.inventory.loadin.batch.BatchArrayList list = new com.product.sfa.inventory.loadin.batch.BatchArrayList();
                                            list.setBatch_Date(batch_list.get(i).getBatch_Date());
                                            list.setBatchQty(batch_list.get(i).getBatchQty());
                                            list.setBatch_Uom(batch_list.get(i).getBatchUomId());
                                            list.setItemId(itemId);
                                            list.setBatch_Code(batchNumber);
                                            list.setCusID(cusId);
                                            list.setRequestNumber(requestNumber);
                                            list.setDelQty(batch_list.get(i).getDelQty());
                                            list.setTransType(batch_list.get(i).getTransType());
                                            list.setSpec("Y");
                                            list.setChecked("N");

                                            ReturnBatchLMDDataTableAdapter.insertAllBatchData(list);
                                            InvoiceBatchLmdTableAdapter.insertAllBatchData(list);
                                        }
                                    } else {
                                        for (int i = 0; i < batch_list.size(); i++) {
                                            ReturnBatchLMDDataTableAdapter.update_Total_qty(batch_list.get(i).getBatchQty(), spinnerReason.get(spReason.getSelectedItemPosition()).getId(), itemId, batch_list.get(i).getBatch_Code(), "Y",trans_type);
                                        }
                                    }
//
                                    Intent intent = new Intent();
                                    if(HigherUOMnameId.equals("") && LowerUOMnameId.equals("")){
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
                                        intent.putExtra("trans_type", trans_type);
                                        intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                        setResult(RESULT_OK, intent);
                                        finish();
                                    }else {
                                        if (weighing_item.equals("Y")){
                                            if (Double.parseDouble(reqHQty) != 0) {
                                                if (reqHUom.equals(HigherUOMnameId) && reqLuomId.equals(LowerUOMnameId)) {
                                                    intent.putExtra("Huom", HigherUOMnameId);
                                                    intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
                                                    intent.putExtra("Luom", LowerUOMnameId);
                                                    intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
                                                } else if (!reqHUom.equals(HigherUOMnameId) && reqLuomId.equals(HigherUOMnameId)) {
                                                    intent.putExtra("Huom", "");
                                                    intent.putExtra("HuomVal", String.valueOf(0));
                                                    intent.putExtra("Luom", HigherUOMnameId);
                                                    intent.putExtra("LuomVal", String.valueOf(higheruomqtyDb));
                                                } else if (reqHUom.equals(HigherUOMnameId)) {
                                                    intent.putExtra("Huom", HigherUOMnameId);
                                                    intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
                                                    intent.putExtra("Luom", LowerUOMnameId);
                                                    intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
                                                }
                                            } else {
                                                intent.putExtra("Huom", HigherUOMnameId);
                                                intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
                                                intent.putExtra("Luom", LowerUOMnameId);
                                                intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
                                            }
                                        }
                                        else{
                                        if (Integer.parseInt(reqHQty) != 0) {
                                            if (reqHUom.equals(HigherUOMnameId) && reqLuomId.equals(LowerUOMnameId)) {
                                                intent.putExtra("Huom", HigherUOMnameId);
                                                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                                intent.putExtra("Luom", LowerUOMnameId);
                                                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                            } else if (!reqHUom.equals(HigherUOMnameId) && reqLuomId.equals(HigherUOMnameId)) {
                                                intent.putExtra("Huom", "");
                                                intent.putExtra("HuomVal", String.valueOf(0));
                                                intent.putExtra("Luom", HigherUOMnameId);
                                                intent.putExtra("LuomVal", String.valueOf(higheruomqty));
                                            } else if (reqHUom.equals(HigherUOMnameId)) {
                                                intent.putExtra("Huom", HigherUOMnameId);
                                                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                                intent.putExtra("Luom", LowerUOMnameId);
                                                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                            }
                                        } else {
                                            intent.putExtra("Huom", HigherUOMnameId);
                                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                            intent.putExtra("Luom", LowerUOMnameId);
                                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                        }}
                                        intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                        intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
                                        intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                        intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                                        intent.putExtra("Index", String.valueOf(index));
                                        intent.putExtra("PrdId", itemId);
                                        intent.putExtra("DelHUomName", HigherUOMname);
                                        intent.putExtra("DelLUomName", LowerUOMname);
                                        intent.putExtra("trans_type", trans_type);
                                        intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                        setResult(RESULT_OK, intent);
                                        finish();
                                    }
//                                        }
                                }
                            } else {
                                if (ReturnBatchLMDDataTableAdapter.getAllBatchData(itemId, requestNumber, "Y", cusId, trans_type).size() <= 0) {
                                    for (int i = 0; i < batch_list.size(); i++) {
                                        String batchNumber = "";
                                        if (invoiceId != null && !(invoiceId.equals("") || invoiceId.equals("0"))) {
                                            batchNumber = batch_list.get(i).getBatch_Code();
                                        } else {
                                            batchNumber = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS) + i;
                                        }
                                        com.product.sfa.inventory.loadin.batch.BatchArrayList list = new com.product.sfa.inventory.loadin.batch.BatchArrayList();
                                        list.setBatch_Date(batch_list.get(i).getBatch_Date());
                                        list.setBatchQty(batch_list.get(i).getBatchQty());
                                        list.setBatch_Uom(batch_list.get(i).getBatchUomId());
                                        list.setItemId(itemId);
                                        list.setBatch_Code(batchNumber);
                                        list.setCusID(cusId);
                                        list.setRequestNumber(requestNumber);
                                        list.setDelQty(batch_list.get(i).getDelQty());
                                        list.setTransType(batch_list.get(i).getTransType());
                                        list.setSpec("Y");
                                        list.setChecked("N");
                                        ReturnBatchLMDDataTableAdapter.insertAllBatchData(list);
                                        InvoiceBatchLmdTableAdapter.insertAllBatchData(list);
                                    }
                                } else {
                                    for (int i = 0; i < batch_list.size(); i++) {
                                        ReturnBatchLMDDataTableAdapter.update_Total_qty(batch_list.get(i).getBatchQty(), spinnerReason.get(spReason.getSelectedItemPosition()).getId(), itemId, batch_list.get(i).getBatch_Code(), "Y",trans_type);
                                    }
                                }
                                Intent intent = new Intent();

                                if(HigherUOMnameId.equals("") && LowerUOMnameId.equals("")){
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
                                    intent.putExtra("trans_type", trans_type);
                                    intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                    setResult(RESULT_OK, intent);
                                    finish();
                                }else {
                                    if (weighing_item.equals("Y"))
                                    {
                                        if (Double.parseDouble(reqHQty) != 0) {
                                            if (reqHUom.equals(HigherUOMnameId) && reqLuomId.equals(LowerUOMnameId)) {
                                                intent.putExtra("Huom", HigherUOMnameId);
                                                intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
                                                intent.putExtra("Luom", LowerUOMnameId);
                                                intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
                                            } else if (!reqHUom.equals(HigherUOMnameId) && reqLuomId.equals(HigherUOMnameId)) {
                                                intent.putExtra("Huom", "");
                                                intent.putExtra("HuomVal", String.valueOf(0));
                                                intent.putExtra("Luom", HigherUOMnameId);
                                                intent.putExtra("LuomVal", String.valueOf(higheruomqtyDb));
                                            } else if (reqHUom.equals(HigherUOMnameId)) {
                                                intent.putExtra("Huom", HigherUOMnameId);
                                                intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
                                                intent.putExtra("Luom", LowerUOMnameId);
                                                intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
                                            }
                                        }
                                        else {
                                            intent.putExtra("Huom", HigherUOMnameId);
                                            intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
                                            intent.putExtra("Luom", LowerUOMnameId);
                                            intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
                                        }

                                        intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                        intent.putExtra("AdjHuomVal", String.valueOf(AdjhigheruomqtyDb));
                                        intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                        intent.putExtra("AdjLuomVal", String.valueOf(AdjhloweruomqtyDb));
                                        intent.putExtra("Index", String.valueOf(index));
                                        intent.putExtra("PrdId", itemId);
                                        intent.putExtra("DelHUomName", HigherUOMname);
                                        intent.putExtra("DelLUomName", LowerUOMname);
                                        intent.putExtra("trans_type", trans_type);
                                        intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                        setResult(RESULT_OK, intent);
                                        finish();
                                    }
                                    else{
                                        if (Integer.parseInt(reqHQty) != 0) {
                                            if (reqHUom.equals(HigherUOMnameId) && reqLuomId.equals(LowerUOMnameId)) {
                                                intent.putExtra("Huom", HigherUOMnameId);
                                                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                                intent.putExtra("Luom", LowerUOMnameId);
                                                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                            } else if (!reqHUom.equals(HigherUOMnameId) && reqLuomId.equals(HigherUOMnameId)) {
                                                intent.putExtra("Huom", "");
                                                intent.putExtra("HuomVal", String.valueOf(0));
                                                intent.putExtra("Luom", HigherUOMnameId);
                                                intent.putExtra("LuomVal", String.valueOf(higheruomqty));
                                            } else if (reqHUom.equals(HigherUOMnameId)) {
                                                intent.putExtra("Huom", HigherUOMnameId);
                                                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                                intent.putExtra("Luom", LowerUOMnameId);
                                                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                            }
                                        }
                                        else {
                                            intent.putExtra("Huom", HigherUOMnameId);
                                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                            intent.putExtra("Luom", LowerUOMnameId);
                                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                        }

                                        intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                        intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
                                        intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                        intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                                        intent.putExtra("Index", String.valueOf(index));
                                        intent.putExtra("PrdId", itemId);
                                        intent.putExtra("DelHUomName", HigherUOMname);
                                        intent.putExtra("DelLUomName", LowerUOMname);
                                        intent.putExtra("trans_type", trans_type);
                                        intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                        setResult(RESULT_OK, intent);
                                        finish();
                                    }
                                }
//                                    }
                            }
                        } else {
//                        if (spinnerReason.get(spReason.getSelectedItemPosition()).getId().equals("0")) {
//                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
//                        } else {
                            if (ReturnBatchLMDDataTableAdapter.getAllBatchData(itemId, requestNumber, "Y", cusId,trans_type).size() <= 0) {
                                for (int i = 0; i < batch_list.size(); i++) {
                                    String batchNumber = "";
                                    if (invoiceId != null && !(invoiceId.equals("") || invoiceId.equals("0"))) {
                                        batchNumber = batch_list.get(i).getBatch_Code();
                                    } else {
                                        batchNumber = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS) + i;
                                    }
                                    com.product.sfa.inventory.loadin.batch.BatchArrayList list = new com.product.sfa.inventory.loadin.batch.BatchArrayList();
                                    list.setBatch_Date(batch_list.get(i).getBatch_Date());
                                    list.setBatchQty(batch_list.get(i).getBatchQty());
                                    list.setBatch_Uom(batch_list.get(i).getBatchUomId());
                                    list.setItemId(itemId);
                                    list.setBatch_Code(batchNumber);
                                    list.setCusID(cusId);
                                    list.setRequestNumber(requestNumber);
                                    list.setDelQty(batch_list.get(i).getDelQty());
                                    list.setTransType(batch_list.get(i).getTransType());
                                    list.setSpec("Y");
                                    list.setChecked("N");
                                    ReturnBatchLMDDataTableAdapter.insertAllBatchData(list);
                                    InvoiceBatchLmdTableAdapter.insertAllBatchData(list);
                                }
                            } else {
                                for (int i = 0; i < batch_list.size(); i++) {
                                    ReturnBatchLMDDataTableAdapter.update_Total_qty(batch_list.get(i).getBatchQty(), spinnerReason.get(spReason.getSelectedItemPosition()).getId(), itemId, batch_list.get(i).getBatch_Code(), "Y",trans_type);
                                }
                            }


                            Intent intent = new Intent();
                            if(HigherUOMnameId.equals("") && LowerUOMnameId.equals("")){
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
                                intent.putExtra("trans_type", trans_type);
                                intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                setResult(RESULT_OK, intent);
                                finish();
                            }else {
                                if (weighing_item.equals("Y")){


                                    if (Double.parseDouble(reqHQty) != 0) {
                                        if (reqHUom.equals(HigherUOMnameId) && reqLuomId.equals(LowerUOMnameId)) {
                                            intent.putExtra("Huom", HigherUOMnameId);
                                            intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
                                            intent.putExtra("Luom", LowerUOMnameId);
                                            intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
                                        } else if (!reqHUom.equals(HigherUOMnameId) && reqLuomId.equals(HigherUOMnameId)) {
                                            intent.putExtra("Huom", "");
                                            intent.putExtra("HuomVal", String.valueOf(0));
                                            intent.putExtra("Luom", HigherUOMnameId);
                                            intent.putExtra("LuomVal", String.valueOf(higheruomqtyDb));
                                        } else if (reqHUom.equals(HigherUOMnameId)) {
                                            intent.putExtra("Huom", HigherUOMnameId);
                                            intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
                                            intent.putExtra("Luom", LowerUOMnameId);
                                            intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
                                        }
                                    } else {
                                        intent.putExtra("Huom", HigherUOMnameId);
                                        intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
                                        intent.putExtra("Luom", LowerUOMnameId);
                                        intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
                                    }
                                    intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                    intent.putExtra("AdjHuomVal", String.valueOf(AdjhigheruomqtyDb));
                                    intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                    intent.putExtra("AdjLuomVal", String.valueOf(AdjhloweruomqtyDb));


                                }else{

                                    if (Integer.parseInt(reqHQty) != 0) {
                                        if (reqHUom.equals(HigherUOMnameId) && reqLuomId.equals(LowerUOMnameId)) {
                                            intent.putExtra("Huom", HigherUOMnameId);
                                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                            intent.putExtra("Luom", LowerUOMnameId);
                                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                        } else if (!reqHUom.equals(HigherUOMnameId) && reqLuomId.equals(HigherUOMnameId)) {
                                            intent.putExtra("Huom", "");
                                            intent.putExtra("HuomVal", String.valueOf(0));
                                            intent.putExtra("Luom", HigherUOMnameId);
                                            intent.putExtra("LuomVal", String.valueOf(higheruomqty));
                                        } else if (reqHUom.equals(HigherUOMnameId)) {
                                            intent.putExtra("Huom", HigherUOMnameId);
                                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                            intent.putExtra("Luom", LowerUOMnameId);
                                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                        }
                                    } else {
                                        intent.putExtra("Huom", HigherUOMnameId);
                                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                        intent.putExtra("Luom", LowerUOMnameId);
                                        intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                    }
                                    intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                    intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
                                    intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                    intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                                }
                                intent.putExtra("Index", String.valueOf(index));
                                intent.putExtra("PrdId", itemId);
                                intent.putExtra("DelHUomName", HigherUOMname);
                                intent.putExtra("DelLUomName", LowerUOMname);
                                intent.putExtra("trans_type", trans_type);
                                intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                setResult(RESULT_OK, intent);
                                finish();
                            }
//                                }
//                        }
                        }
                    }else {
                        showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.total_batches_entered_are_not_matching_with_the_selling_uom_try_entering_proper_values),
                                getResources().getString(R.string.ok),"", "",null);
                    }
                        } else {
                            if (ReturnBatchLMDDataTableAdapter.getAllBatchData(itemId, requestNumber, "Y", cusId,trans_type).size() <= 0) {
                                for (int i = 0; i < batch_list.size(); i++) {
                                    String batchNumber = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS) + i;
                                    com.product.sfa.inventory.loadin.batch.BatchArrayList list = new  com.product.sfa.inventory.loadin.batch.BatchArrayList();
                                    list.setBatch_Date(batch_list.get(i).getBatch_Date());
                                    list.setBatchQty(batch_list.get(i).getBatchQty());
                                    list.setBatch_Uom(batch_list.get(i).getBatchUomId());
                                    list.setItemId(itemId);
                                    list.setBatch_Code(batchNumber);
                                    list.setCusID(cusId);
                                    list.setRequestNumber(requestNumber);
                                    list.setDelQty(batch_list.get(i).getDelQty());
                                    list.setTransType(batch_list.get(i).getTransType());
                                    list.setSpec("Y");
                                    list.setChecked("N");
                                    ReturnBatchLMDDataTableAdapter.insertAllBatchData(list);
                                    InvoiceBatchLmdTableAdapter.insertAllBatchData(list);
                                }
                            }
                            finish();
//                    else {
//                        for (int i = 0; i < batch_list.size(); i++) {
//                            ReturnBatchDataTableAdapter.update_Total_qty(batch_list.get(i).getBatchQty(), spinnerReason.get(spReason.getSelectedItemPosition()).getId(), itemId, batch_list.get(i).getBatch_Code(),"B");
//                        }
//                    }
//                    if (weighing_item.equals("Y")) {
//                        Intent intent = new Intent();
//                        intent.putExtra("Huom", HigherUOMnameId);
//                        intent.putExtra("HuomVal", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", higheruomqtyDb));
//                        intent.putExtra("Luom", LowerUOMnameId);
//                        intent.putExtra("LuomVal", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", hloweruomqtyDb));
//                        intent.putExtra("AdjHuom", AdjHigherUOMnameId);
//                        intent.putExtra("AdjHuomVal", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", AdjhigheruomqtyDb));
//                        intent.putExtra("AdjLuom", AdjLowerUOMnameId);
//                        intent.putExtra("AdjLuomVal", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", AdjhloweruomqtyDb));
//                        intent.putExtra("Index", String.valueOf(index));
//                        intent.putExtra("PrdId", itemId);
//                        intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
//                        setResult(RESULT_OK, intent);
//                        finish();
//                    } else {
//                        Intent intent = new Intent();
//                        intent.putExtra("Huom", HigherUOMnameId);
//                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                        intent.putExtra("Luom", LowerUOMnameId);
//                        intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
//                        intent.putExtra("AdjHuom", AdjHigherUOMnameId);
//                        intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
//                        intent.putExtra("AdjLuom", AdjLowerUOMnameId);
//                        intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
//                        intent.putExtra("Index", String.valueOf(index));
//                        intent.putExtra("PrdId", itemId);
//                        intent.putExtra("DelHUomName", HigherUOMname);
//                        intent.putExtra("DelLUomName", LowerUOMname);
//                        intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
//                        setResult(RESULT_OK, intent);
//                        finish();
//                    }
//                }
                        }
//                    } else {
//                        showAlertDialog("Alert4", "Total batches entered are not matching with the selling UOM, Try entering proper values",
//                                "Ok", "", "", null);
//                    }
//                } catch (Exception e) {
//                    showAlertDialog("Alert5", String.valueOf(e), "OK", "", "", "");
//                }

            });
            rlBatchWise.setOnClickListener(view -> {
                SelectExpDateFragmentLmdReturnQty confirmDialog = new SelectExpDateFragmentLmdReturnQty();
                Bundle bundle2 = new Bundle();
                bundle2.putString("itemId", itemId);
                bundle2.putString("HUom", reqHUom);
                bundle2.putString("cusId", cusId);
                bundle2.putString("requestNumber", requestNumber);
                bundle2.putString("isWeighing", weighing_item);
                bundle2.putString("trans_type", trans_type);
                confirmDialog.setArguments(bundle2);
                confirmDialog.show(getSupportFragmentManager(), "expDate");
            });
     //   }
//        catch (Exception e){
//            showAlertDialog("Alert6", String.valueOf(e), "OK", "", "","");
//        }
    }

    private void getItemData() {
        try {
            batch_list.clear();
            ArrayList< com.product.sfa.inventory.loadin.batch.BatchArrayList> model;
            if (ReturnBatchLMDDataTableAdapter.getAllBatchData(itemId, requestNumber, "Y", cusId,trans_type).size() > 0) {
                model = ReturnBatchLMDDataTableAdapter.getAllBatchData(itemId, requestNumber, "Y", cusId,trans_type);
                for (int i = 0; i < model.size(); i++) {
                    com.product.sfa.inventory.loadin.batch.BatchArrayList data = new  com.product.sfa.inventory.loadin.batch.BatchArrayList();
                    data.setBatch_Code(model.get(i).getBatch_Code());
                    data.setBatch_Date(model.get(i).getBatch_Date());
                    data.setBatchQty(model.get(i).getBatchQty());
                    data.setBatchUomId(model.get(i).getBatch_Uom());
                    data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                    data.setDelQty(model.get(i).getDelQty());
                    data.setTransType(model.get(i).getTransType());
                    data.setItemId(itemId);
                    data.setRequestNumber(requestNumber);
                    batch_list.add(data); //saving data into arraylist
                }
                loadInBatchAdapter.notifyDataSetChanged();
            } else {
//                if (invoiceId != null && !(invoiceId.equals("") || invoiceId.equals("0"))) {
                    model = ScheduledReturnBatchSerialDataTableAdapter.getAllBatchDataLMD(itemId, requestNumber, cusId,trans_type);
                    for (int i = 0; i < model.size(); i++) {
                        com.product.sfa.inventory.loadin.batch.BatchArrayList data = new  com.product.sfa.inventory.loadin.batch.BatchArrayList();
                        data.setBatch_Code(model.get(i).getBatch_Code());
                        data.setBatch_Date(model.get(i).getBatch_Date());
                        data.setBatchQty("0");
                        data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                        data.setBatchUomId(model.get(i).getBatch_Uom());
                        data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                        data.setDelQty(model.get(i).getDelQty());
                        data.setTransType(model.get(i).getTransType());
                        data.setItemId(itemId);
                        batch_list.add(data); //saving data into arraylist
                    }
                    loadInBatchAdapter.notifyDataSetChanged();
//                }
            }

            if (weighing_item.equals("Y")) {
                updateTotalDecimal();
            } else {
                updateTotal();
            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert7", String.valueOf(e), "OK", "", "","");
//        }
//        for(int i=0;i< Item_Code.length;i++)
//        {
//            ApprovalReturnBatchArrayList model = new ApprovalReturnBatchArrayList();
//            model.setBatch_Code(Item_Name[i]);
//            model.setBatch_Date(Item_Code[i]);
//            model.setBatch_Uom(Cs_Price[i]);
//            model.setBatch_UomVal(Pc_Price[i]);
//            batch_list.add(model); //saving data into arraylist
////
//
//
//        }
//        loadInBatchAdapter.notifyDataSetChanged(); //notify to the adapater
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void initItemsRecylerView() {
        try{
        rvItems= findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        loadInBatchAdapter = new ApprovalReturnLmdBatchAdapter( this, batch_list,weighing_item,invoiceId,isPage,reqHQty,totalReqQty,totalReqQtydb);
        rvItems.setAdapter(loadInBatchAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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

//    @Override
//    public void updateTotal() {
//        try {
//            if (batch_list.size() > 0) {
//                int total = 0;
//                int adjTotal = 0,picLowerQtyAdj = 0;
//                int picQty = 0,picLowerQty=0;;
//                int picQtyAdj = 0;
//                String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom);
//                String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId);
//                int totalReqHqty = (Integer.parseInt(reqHQty) * Integer.parseInt(batchUomUpc)) + (Integer.parseInt(reqLQty) * Integer.parseInt(batchUomLUpc));
//                for (int i = 0; i < batch_list.size(); i++) {
//                    total = total + Integer.parseInt(batch_list.get(i).getBatchQty());
//
//                }
//                if (totalReqHqty >= total) {
//                    adjTotal = totalReqHqty - total;
//                } else {
//                    adjTotal = total - totalReqHqty;
//                }
//
//                tvTotalHQty.setText(String.valueOf(total));
//
//                int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
//                picQty = total / uomUpc;
//                picLowerQty = total % uomUpc;
//                picQtyAdj = adjTotal / uomUpc;
//                picLowerQtyAdj = adjTotal % uomUpc;
//                higheruomqty = picQty;
//                HigherUOMname = reqHUomName;
//                HigherUOMnameId = reqHUom;
//                hloweruomqty = picLowerQty;
//                LowerUOMname = reqLUom;
//                LowerUOMnameId = reqLuomId;
//                Adjhigheruomqty = picQtyAdj;
//                AdjHigherUOMname = reqHUomName;
//                AdjHigherUOMnameId = reqHUom;
//
//                Adjhloweruomqty = picLowerQtyAdj;
//                AdjLowerUOMname = LowerUOMname;
//                AdjLowerUOMnameId = reqLuomId;
//
//                if (higheruomqty == 0) {
//                    tvTotalHUom.setVisibility(View.GONE);
//                    tvTotalHQty.setVisibility(View.GONE);
//                } else {
//                    tvTotalHUom.setVisibility(View.VISIBLE);
//                    tvTotalHQty.setVisibility(View.VISIBLE);
//                    tvTotalHUom.setText(HigherUOMname + " : ");
//                    tvTotalHQty.setText(String.valueOf(higheruomqty));
//                }
//
//                if (hloweruomqty == 0) {
//                    tvTotalLUom.setVisibility(View.GONE);
//                    tvTotalLQty.setVisibility(View.GONE);
//                } else {
//                    tvTotalLUom.setVisibility(View.VISIBLE);
//                    tvTotalLQty.setVisibility(View.VISIBLE);
//                    tvTotalLUom.setText(LowerUOMname + " : ");
//                    tvTotalLQty.setText(String.valueOf(hloweruomqty));
//                }
//        } catch (Exception e) {
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
//        }
//    }

    @Override
    public void updateTotal() {
//        try {

            int total = 0;
            int adjTotal = 0;
            int picQty = 0,picLowerQty=0;
            int picQtyAdj = 0,picLowerQtyAdj=0;
            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Integer.parseInt(batch_list.get(i).getBatchQty());
//                adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
                batch_list.get(i).getBatchQty();
            }
            tvTotalHQty.setText(String.valueOf(total));
//         int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
//                picQty = total / uomUpc;
//                picLowerQty = total % uomUpc;
//                picQtyAdj = adjTotal / uomUpc;
//                picLowerQtyAdj = adjTotal % uomUpc;

            String lUom,hUom;
            if(reqHQty.equals("0")){
                hUom = "0";
            }else {
                hUom = reqHUom;
            }
            if(reqLQty.equals("0")){
                lUom = "0";
            }else {
                lUom = reqLuomId;
            }

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();

            if(reqHQty.equals("0")){
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, lUom));
                String[] returnArrayL = getLQtyDistribution(uomList, String.valueOf(total));
                hloweruomqty = Integer.parseInt(returnArrayL[1]);
                //hloweruomqty = ((hloweruomqty));
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);

                String[] returnArrayLAdj = getLQtyDistribution(uomList, String.valueOf(adjTotal));
                Adjhloweruomqty = Integer.parseInt(returnArrayLAdj[1]);
                //hloweruomqty = ((hloweruomqty));
                AdjLowerUOMnameId = (returnArrayLAdj[0]);
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
            }else {
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, hUom));


                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, lUom));

                uomList.addAll(uomList1);

                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total));
                higheruomqty = Integer.parseInt(returnArrayH[1]);
                // picQty = ((higheruomqty));
                HigherUOMnameId = (returnArrayH[0]);
                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                hloweruomqty = Integer.parseInt(returnArrayL[1]);
                //hloweruomqty = ((hloweruomqty));
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);


                String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(adjTotal));
                Adjhigheruomqty = Integer.parseInt(returnArrayHAdj[1]);
                // picQty = ((higheruomqty));
                AdjHigherUOMnameId = (returnArrayHAdj[0]);
                AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);

                String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
                Adjhloweruomqty = Integer.parseInt(returnArrayLAdj[1]);
                //hloweruomqty = ((hloweruomqty));
                AdjLowerUOMnameId = (returnArrayLAdj[0]);
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
            }


//
            if (higheruomqty == 0) {
                tvTotalHUom.setVisibility(View.GONE);
                tvTotalHQty.setVisibility(View.GONE);
            } else {
                tvTotalHUom.setVisibility(View.VISIBLE);
                tvTotalHQty.setVisibility(View.VISIBLE);
                tvTotalHUom.setText(HigherUOMname + " : ");
                tvTotalHQty.setText(String.valueOf(higheruomqty));
            }
//        }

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
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }

//
    }


    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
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

        return returnArray;
    }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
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

        return returnArray;
    }
    private String[] getQtyDistributionDB(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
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

        return returnArray;
    }

    private String[] getLQtyDistributionDB(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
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

        return returnArray;
    }


    @Override
    public void updateTotalDecimal() {

        try {

            double total = 0;
            double adjTotal = 0;
            double picQty = 0, picLowerQty = 0;
            double picQtyAdj = 0, picLowerQtyAdj = 0;
            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Double.parseDouble(batch_list.get(i).getBatchQty());
//                adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
                batch_list.get(i).getBatchQty();
            }
            tvTotalHQty.setText(String.valueOf(total));
            String lUom, hUom;
            if (reqHQty.equals("0")) {
                hUom = "0";
            } else {
                hUom = reqHUom;
            }
            if (reqLQty.equals("0")) {
                lUom = "0";
            } else {
                lUom = reqLuomId;
            }

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();

            if (reqHQty.equals("0")) {
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, lUom));
                String[] returnArrayL = getLQtyDistributionDB(uomList, String.valueOf(total));
                hloweruomqtyDb = Double.parseDouble(returnArrayL[1]);
                //hloweruomqty = ((hloweruomqty));
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);

                String[] returnArrayLAdj = getLQtyDistributionDB(uomList, String.valueOf(adjTotal));
                AdjhloweruomqtyDb = Double.parseDouble(returnArrayLAdj[1]);
                //hloweruomqty = ((hloweruomqty));
                AdjLowerUOMnameId = (returnArrayLAdj[0]);
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
            } else {
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, hUom));


                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, lUom));

                uomList.addAll(uomList1);

                String[] returnArrayH = getQtyDistributionDB(uomList, String.valueOf(total));
                higheruomqtyDb = Double.parseDouble(returnArrayH[1]);
                // picQty = ((higheruomqty));
                HigherUOMnameId = (returnArrayH[0]);
                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);

                String[] returnArrayL = getLQtyDistributionDB(uomList, returnArrayH[2]);
                hloweruomqtyDb = Double.parseDouble(returnArrayL[1]);
                //hloweruomqty = ((hloweruomqty));
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);


                String[] returnArrayHAdj = getQtyDistributionDB(uomList, String.valueOf(adjTotal));
                AdjhigheruomqtyDb = Double.parseDouble(returnArrayHAdj[1]);
                // picQty = ((higheruomqty));
                AdjHigherUOMnameId = (returnArrayHAdj[0]);
                AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);

                String[] returnArrayLAdj = getLQtyDistributionDB(uomList, returnArrayHAdj[2]);
                AdjhloweruomqtyDb = Double.parseDouble(returnArrayLAdj[1]);
                //hloweruomqty = ((hloweruomqty));
                AdjLowerUOMnameId = (returnArrayLAdj[0]);
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
            }


//
            if (higheruomqtyDb == 0) {
                tvTotalHUom.setVisibility(View.GONE);
                tvTotalHQty.setVisibility(View.GONE);
            } else {
                tvTotalHUom.setVisibility(View.VISIBLE);
                tvTotalHQty.setVisibility(View.VISIBLE);
                tvTotalHUom.setText(HigherUOMname + " : ");
                tvTotalHQty.setText(String.valueOf(higheruomqtyDb));
            }
//        }

            if (hloweruomqtyDb == 0) {
                tvTotalLUom.setVisibility(View.GONE);
                tvTotalLQty.setVisibility(View.GONE);
            } else {
                tvTotalLUom.setVisibility(View.VISIBLE);
                tvTotalLQty.setVisibility(View.VISIBLE);
                tvTotalLUom.setText(LowerUOMname + " : ");
                tvTotalLQty.setText(String.valueOf(hloweruomqty));
            }

            if (isExcessDb()) {
                spReason.setEnabled(true);
                spReason.setAlpha(1f);
            } else {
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }



    public static Number convertStringToNumber(String inputString) {
        String cleanedString = inputString.replaceAll("[^0-9.-]", "");
   //     try {
            return Integer.parseInt(cleanedString);
//        } catch (NumberFormatException e1) {
//            try {
//                return Double.parseDouble(cleanedString);
//            } catch (NumberFormatException e2) {
//                return null;
//            }
//        }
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
    public Boolean isDataChangeInAddNew() {
    //    try {
            for (int i = 0; i < batch_list.size(); i++) {
//                if (weighing_item.equals("Y")) {
//                    if (!(batch_list.get(i).getBatchQty().equals("0.000"))) {
//                        return true;
//                    }
//                } else {
                    if (!(batch_list.get(i).getBatchQty().equals("0"))) {
                        return true;
                    }
//                }
//            if (!(batch_list.get(i).getBatchQty().equals("0")) || !(batch_list.get(i).getBatchQty().contains("0.000"))) {
//                return true;
//            }
            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert10", String.valueOf(e), "OK", "", "","");
//        }
        return false;
    }
    public Boolean isExcess() {
        String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, HigherUOMnameId);
        String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, LowerUOMnameId);


           int totalRtnQty = (higheruomqty) * Integer.parseInt(batchUomUpc)  + (hloweruomqty) * Integer.parseInt(batchUomLUpc);
           if (totalReqQty< totalRtnQty) {
               return true;
           } else {
               return false;
           }


    }
    public Boolean isExcessDb() {
        String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, HigherUOMnameId);
        String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, LowerUOMnameId);


        double totalRtnQty = (higheruomqtyDb) * Double.parseDouble(batchUomUpc)  + (hloweruomqtyDb) * Double.parseDouble(batchUomLUpc);

        if (totalReqQtydb < totalRtnQty) {
            return true;
        } else {
            return false;
        }


    }
    public Boolean getTotalBatchQty() {
        if (weighing_item.equals("Y")){
            double totalQty = 0;
            double uomUPCH;
            double uomUPCL;
            String Huom;
            if(reqHQty.equals("0")){
                Huom = "0";
            }else {
                Huom =  reqHUom;
            }
            uomUPCH = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, Huom));
            uomUPCL = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
            for (int i = 0; i < batch_list.size(); i++) {
                totalQty = totalQty + Double.parseDouble(batch_list.get(i).getBatchQty());
            }
            if (totalQty >0) {
//            int rem = totalQty / uomUPCH ;
//            int l =totalQty-(rem * uomUPCL);
//            if (l % uomUPCL == 0)
                return true;
//            else
//                return false;
            }
            else {

                    return false;

            }

        }
        else {
            int totalQty = 0;
            int uomUPCH;
            int uomUPCL;
            String Huom;
            if (reqHQty.equals("0")) {
                Huom = "0";
            } else {
                Huom = reqHUom;
            }
            uomUPCH = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, Huom));
            uomUPCL = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
            for (int i = 0; i < batch_list.size(); i++) {
                totalQty = totalQty + Integer.parseInt(batch_list.get(i).getBatchQty());
            }
            if (uomUPCH > 0 && totalQty % uomUPCH == 0) {
//            int rem = totalQty / uomUPCH ;
//            int l =totalQty-(rem * uomUPCL);
//            if (l % uomUPCL == 0)
                return true;
//            else
//                return false;
            } else {
                if (reqLQty.equals("0"))
                    return false;
                else {
                    if (reqHQty.equals("0")) {
                        int rem = totalQty % uomUPCL;
                        if (rem == 0)
                            return true;
                        else
                            return false;
                    } else {
                        int rem = totalQty % uomUPCH;
                        if (rem % uomUPCL == 0)
                            return true;
                        else
                            return false;
                    }
                }
            }
        }

    }


    @Override
    public void delete(int pos) {
        if(weighing_item.equals("Y"))
            updateTotalDecimal();
        else
        updateTotal();
    }

    @Override
    public void SelectionChanged(int pos, int val) {

    }
}
