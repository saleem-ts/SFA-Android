package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.batch;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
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
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadin.loadindetails.DecimalDigitsInputFilter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestSingleInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;

public class ReturnRequestBatchActivity extends AppCompact implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners  {

    View inventView;
    RelativeLayout rl1,rlHigherSection,rlLowerSection;
    ImageView ivHigherPlus,ivHigherMinus,ivLowerPlus,ivLowerMinus;
    EditText etHigherUom,etLowerUom;
    TextView tvTitle,tvNodata,tvHigherDelQty,tvhigherSysQty,tvLowerSysQty,tvHigherSysQtyUom,tvLowerSysQtyUom,tvTotalCount;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private ReturnRequestBatchAdapter requestBatchAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvHDelUom,tvLDelUom,tvLDelUomVal,tvItemDesc,tvHigherUom,tvLowerUom,tvTotalCaseQty,tvTotalPieceQty;
    String isPage,qtyAddedStatus="";
    String ItemId,ItemCode,ItemName,Hqty,Lqty,TransType;
    String Index;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem,sysHUom,sysHUomName,sysHQty,sysLUom,sysLQty,approvalStatus;
    String LowerUOMname =" ",LowerUOMnameId =" ",lineNumber,lowerUpc,higherUpc;
    int higheruomqty;
    int hloweruomqty;
    double higheruomqtyDb,hloweruomqtyDb;
    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,reasonId="";
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ",totalPiece,totalPieceDB;
    int Adjhigheruomqty;
    int Adjhloweruomqty ;
    double AdjhigheruomqtyDb,AdjhloweruomqtyDb;
    Spinner sp_Reason;
    ArrayList<SpinnerDataModel> spReasonList = new ArrayList<>();
    RecyclerView rvItems;
    int totalCount=0;
    double totalCountDb=0;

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
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_return_request_batch);
            getIntentValues();
            cast();
            initItemsRecylerView(0);
            initValuesToViews();
            listner();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage", getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onBackPressed() {
//        Intent intent = new Intent("backClick");
//        intent.putExtra("isBatch", "Y");
//        sendBroadcast(intent);
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("ItemId")) {
            ItemId = getIntent().getStringExtra("ItemId");
            ItemName = getIntent().getStringExtra("ItemName");
            ItemCode = getIntent().getStringExtra("ItemCode");
            sysHQty = getIntent().getStringExtra("sysHQty");
            sysLQty = getIntent().getStringExtra("sysLQty");
            Hqty = getIntent().getStringExtra("Hqty");
            Lqty = getIntent().getStringExtra("Lqty");
            sysHUom = (getIntent().getStringExtra("Huom"));
            sysLUom = (getIntent().getStringExtra("Luom"));
            Index = (getIntent().getStringExtra("Index"));
            TransType = (getIntent().getStringExtra("TransType"));
            weighingItem = (getIntent().getStringExtra("weighingItem"));
        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onResume() {
        super.onResume();
        try {
            getItemData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "1", getResources().getString(R.string.ok), "", "","");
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
        rlHigherSection = findViewById(R.id.ll_case_qty);
        rlLowerSection = findViewById(R.id.ll_return_qty2);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "2", getResources().getString(R.string.ok), "", "","");
        }

    }
    private void initValuesToViews(){
        try {
            tvTitle.setText(getResources().getString(R.string.ReturnRequest) + " - " + getResources().getString(R.string.batch_detail));
            tvItemName.setText(ItemName);
            tvItemCode.setText(ItemCode);
            tvHigherUom.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom));
            tvLowerUom.setText(ItemsUOMTableAdapter.getSingleUomName(sysLUom));
            if (safeParseDouble(Hqty) > 0) {
                etHigherUom.setText(Hqty);
            }
            if (safeParseDouble(Lqty) > 0) {
                etLowerUom.setText(Lqty);
            }
            higherUpc = RouteItemsSelUOMTableAdapter.getUPC(ItemId, sysHUom);
            lowerUpc = RouteItemsSelUOMTableAdapter.getUPC(ItemId, sysLUom);
            if (weighingItem.equals("Y")) {
                etHigherUom.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                etHigherUom.setFilters(new InputFilter[]{
                        new DecimalDigitsInputFilter(true, Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
                });
                totalPieceDB = String.valueOf((safeParseDouble(sysHQty) * Integer.parseInt(higherUpc)) + (safeParseDouble(sysLQty) * Integer.parseInt(lowerUpc)));
                updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
            } else {
                etHigherUom.setInputType(InputType.TYPE_CLASS_NUMBER);
                etLowerUom.setInputType(InputType.TYPE_CLASS_NUMBER);
                totalPiece = String.valueOf((Integer.parseInt(sysHQty) * Integer.parseInt(higherUpc)) + (Integer.parseInt(sysLQty) * Integer.parseInt(lowerUpc)));
                updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
            }

            if (weighingItem.equals("Y")) {
                if (safeParseDouble(sysHQty) > 0) {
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
                if (safeParseDouble(sysLQty) > 0) {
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
            } else {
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

//        if (isPage.equals("Approval")) {
//            sp_Reason.setEnabled(false);
//            sp_Reason.setAlpha(0.5f);
//        }

            if (weighingItem.equals("Y")) {
                etHigherUom.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                etHigherUom.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                etLowerUom.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                etLowerUom.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            } else {
                etHigherUom.setInputType(InputType.TYPE_CLASS_NUMBER);
                etHigherUom.setInputType(InputType.TYPE_CLASS_NUMBER);
                etLowerUom.setInputType(InputType.TYPE_CLASS_NUMBER);
                etLowerUom.setInputType(InputType.TYPE_CLASS_NUMBER);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "3", getResources().getString(R.string.ok), "", "","");
        }

    }
    private void updateTotalPieces(String higherqty,String lowerQty){
//        try {
            int totalQty = 0, totalQtyLower = 0;
            double totalQtyDb = 0, totalQtyLowerDb = 0;
            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            if (weighingItem.equals("Y")) {
                double higherQty = safeParseDouble(higherqty);
                if (!higherqty.equals("") && higherQty > 0) {
                    totalQtyDb = safeParseDouble(higherqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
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
            } else {
                if (!higherqty.equals("") && Integer.parseInt(higherqty) > 0) {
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
            }
            if (weighingItem.equals("Y")) {
                if (!lowerQty.equals("") && safeParseDouble(lowerQty) > 0) {
                    totalQtyLowerDb = safeParseDouble(lowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLUom));
                    tvTotalPieceQty.setVisibility(View.VISIBLE);
                    tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLUom) + " - " + lowerQty);
                    tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLUom) + " - " + lowerQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + lowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLUom) + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
                } else {
                    tvTotalPieceQty.setVisibility(View.GONE);
                }
            } else {
                if (!lowerQty.equals("") && Integer.parseInt(lowerQty) > 0) {
                    totalQtyLower = Integer.parseInt(lowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLUom));
                    tvTotalPieceQty.setVisibility(View.VISIBLE);
                    tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLUom) + " - " + lowerQty);
                    tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLUom) + " - " + lowerQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + lowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLUom) + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
                } else {
                    tvTotalPieceQty.setVisibility(View.GONE);
                }
            }
            if (weighingItem.equals("Y")) {
                totalCountDb = totalQtyDb + totalQtyLowerDb;
                if (totalCountDb > 0) {
                    tvTotalCount.setVisibility(View.VISIBLE);
                    tvTotalCount.setText(getResources().getString(R.string.total_qty_hyphen) + String.valueOf(totalCountDb));
                } else {
                    tvTotalCount.setVisibility(View.GONE);
                }

                initItemsRecylerView(totalCountDb);
            } else {
                totalCount = totalQty + totalQtyLower;
                if (totalCount > 0) {
                    tvTotalCount.setVisibility(View.VISIBLE);
                    tvTotalCount.setText(getResources().getString(R.string.total_qty_hyphen) + String.valueOf(totalCount));
                } else {
                    tvTotalCount.setVisibility(View.GONE);
                }

                initItemsRecylerView(totalCount);
            }
            Log.d("etHigherUom", String.valueOf(etHigherUom.getText()));
            Log.d("etLowerUom", String.valueOf(etLowerUom.getText()));
            if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && (String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0")))
                getItemData();
//        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
////            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "4", getResources().getString(R.string.ok), "", "","");
//        }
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

                        for (int i = 0; i < batch_list.size(); i++) {
                            ReturnRequestSingleInvoiceBatchTableAdapter.update_bacth_qty(batch_list.get(i).getLiQty(), batch_list.get(i).getItemId(), batch_list.get(i).getBatch_Code(), TransType);
                        }
                        Intent intent = new Intent();
                        intent.putExtra("Huom", HigherUOMnameId);
                        intent.putExtra("Luom", LowerUOMnameId);
                        if (weighingItem.equals("Y")) {
                            intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
                            intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
                        } else {
                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                        }
                        intent.putExtra("Index", String.valueOf(Index));
                        intent.putExtra("PrdId", ItemId);
                        intent.putExtra("HUomName", HigherUOMname);
                        intent.putExtra("LUomName", LowerUOMname);
                        intent.putExtra("weighingItem", weighingItem);
                        setResult(RESULT_OK, intent);
                        finish();
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.total_batches_entered_are_not_matching_with_the_return_quantity_try_entering_proper_values),
                                getResources().getString(R.string.ok), "", "", null);
                    }

//                    if (isDataChangeInAddNew()) {
//                        if (isPage.equals("Approval")) {
//                            for (int i = 0; i < batch_list.size(); i++) {
//                                SalesBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId());
//                            }
//                            Intent intent = new Intent();
//                            intent.putExtra("Huom", HigherUOMnameId);
//                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                            intent.putExtra("Luom", LowerUOMnameId);
//                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
////                            intent.putExtra("AdjHuom", AdjHigherUOMnameId);
////                            intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
////                            intent.putExtra("AdjLuom", AdjLowerUOMnameId);
////                            intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
//                            intent.putExtra("Index", String.valueOf(Index));
//                            intent.putExtra("PrdId", ItemId);
//                            intent.putExtra("DelHUomName", HigherUOMname);
//                            intent.putExtra("DelLUomName", LowerUOMname);
//                            //intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
//                            setResult(RESULT_OK, intent);
//                            finish();
//
//                        } else {
////                            if (spReasonList.get(sp_Reason.getSelectedItemPosition()).getId().equals("0")) {
////                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
////                            } else {
//                            for (int i = 0; i < batch_list.size(); i++) {
//                                SalesBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId());
//                            }
//
//                            Intent intent = new Intent();
//                            intent.putExtra("Huom", HigherUOMnameId);
//                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                            intent.putExtra("Luom", LowerUOMnameId);
//                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
////                                intent.putExtra("AdjHuom", AdjHigherUOMnameId);
////                                intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
////                                intent.putExtra("AdjLuom", AdjLowerUOMnameId);
////                                intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
//                            intent.putExtra("Index", String.valueOf(Index));
//                            intent.putExtra("PrdId", ItemId);
//                            intent.putExtra("DelHUomName", HigherUOMname);
//                            intent.putExtra("DelLUomName", LowerUOMname);
//                            //  intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
//                            setResult(RESULT_OK, intent);
//                            finish();
//                        }
////                        }
//                    } else {
//                        for (int i = 0; i < batch_list.size(); i++) {
//                            SalesBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId());
//                        }
//
//                        Intent intent = new Intent();
//                        intent.putExtra("Huom", HigherUOMnameId);
//                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                        intent.putExtra("Luom", LowerUOMnameId);
//                        intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
////                        intent.putExtra("AdjHuom", AdjHigherUOMnameId);
////                        intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
////                        intent.putExtra("AdjLuom", AdjLowerUOMnameId);
////                        intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
//                        intent.putExtra("Index", String.valueOf(Index));
//                        intent.putExtra("PrdId", ItemId);
//                        intent.putExtra("DelHUomName", HigherUOMname);
//                        intent.putExtra("DelLUomName", LowerUOMname);
//                        //intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
//                        setResult(RESULT_OK, intent);
//                        finish();
//
//
//                    }
//                }
//                else {
//                    showAlertDialog("Alert", "Total batches entered are not matching with the sales quantity entered, Try entering proper values",
//                            "Ok", "", "", null);
//                }

                }
            });
            ivHigherPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (etHigherUom.getText().length() > 0) {
                            if (weighingItem.equals("Y")) {
                                String txt = etHigherUom.getText().toString().trim();

                                double val;
                                if (txt.isEmpty() || txt.equals(".")) {
                                    val = 0.0;
                                } else {
                                    try {
                                        val = safeParseDouble(txt);
                                    } catch (Exception e) {
                                        val = 0.0;   // final safety
                                    }
                                }

//                                double val = Double.parseDouble(etHigherUom.getText().toString());
                                if (etHigherUom.getText().length() > 0) {
                                    if (((safeParseDouble(String.valueOf(val + 1)) <= safeParseDouble(sysHQty)))) {
                                        val = val + 1;
                                        etHigherUom.setText(String.valueOf(val));
                                    } else {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                                getResources().getString(R.string.ok), "", "", "");
                                    }
                                }
                            } else {
//                                int val = Integer.parseInt(etHigherUom.getText().toString());
                                String txt = etHigherUom.getText().toString().trim();

                                int val;
                                if (txt.isEmpty() || txt.equals(".")) {
                                    val = 0;
                                } else {
                                    try {
                                        val = Integer.parseInt(txt);
                                    } catch (Exception e) {
                                        val = 0;   // final safety
                                    }
                                }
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
                            }

//                        else {
//                            if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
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
                            if (weighingItem.equals("Y")) {
//                                double val = Double.parseDouble(etHigherUom.getText().toString());
                                String txt = etHigherUom.getText().toString().trim();

                                double val;
                                if (txt.isEmpty() || txt.equals(".")) {
                                    val = 0.0;
                                } else {
                                    try {
                                        val = safeParseDouble(txt);
                                    } catch (Exception e) {
                                        val = 0.0;   // final safety
                                    }
                                }
                                if (val > 0) {
                                    ivHigherMinus.startAnimation(AnimationUtils.loadAnimation(getApplicationContext(), R.anim.anim_item));
                                    val = val - 1;
                                    if (val == 0 || val<0) {
                                        etHigherUom.setText("0");
                                    } else {
                                        etHigherUom.setText(String.valueOf(val));
                                    }
                                }
                            } else {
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
//                            if ((Integer.parseInt(String.valueOf(val)) < Integer.parseInt(totalPiece))) {
//                                val = val + 1;
//                                etLowerUom.setText(String.valueOf(val));
//
//                            } else {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
//                                        getResources().getString(R.string.ok), "", "", "");
//                            }
//                        }
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());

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
                    String hTxt = etHigherUom.getText().toString().trim();
                    if (hTxt.isEmpty() || hTxt.equals(".")) {
                        hTxt = "0";
                    }
                    if (hTxt.equals("")) {

                    } else if (!etLowerUom.getText().toString().equals("") && safeParseDouble(etLowerUom.getText().toString()) > 0) {
//                        double pieceVal = Double.parseDouble(etLowerUom.getText().toString());
//                        double caseValVs = Double.parseDouble(totalPiece) - pieceVal * (Integer.parseInt(lowerUpc));
//                        if (((Double.parseDouble(String.valueOf(etHigherUom.getText().toString())) * Integer.parseInt(higherUpc)) <= caseValVs)) {
//
//                        } else {
//                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
//                                    getResources().getString(R.string.ok), "", "", "");
//                            etHigherUom.setText("");
//                            etHigherUom.setSelection(etHigherUom.getText().length());
//                        }
                        double pieceVal = safeParseDouble(etLowerUom.getText().toString());
                        double total = safeParseDouble(totalPiece);
                        int lowerUpcVal = Integer.parseInt(lowerUpc);

                        double caseValVs = total - (pieceVal * lowerUpcVal);

                        double higherQty = safeParseDouble(etHigherUom.getText().toString());
                        int higherUpcVal = Integer.parseInt(higherUpc);

                        if ((higherQty * higherUpcVal) <= caseValVs) {
                            // valid
                        } else {
                            showAlertDialog(
                                    getResources().getString(R.string.alert),
                                    getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                    getResources().getString(R.string.ok),
                                    "", "", ""
                            );

                            etHigherUom.setText("");
                        }


                    } else if (weighingItem.equals("Y")) {
                        double higherQty;
                        try {
                            higherQty = safeParseDouble(hTxt);
                        } catch (Exception e) {
                            higherQty = 0.0;
                        }
                        if (((higherQty * Integer.parseInt(higherUpc)) <= safeParseDouble(totalPieceDB))) {
                        } else if (((higherQty * Integer.parseInt(higherUpc)) > safeParseDouble(totalPieceDB))) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                    getResources().getString(R.string.ok), "", "", "");

                            etHigherUom.setText("");
                            etHigherUom.setSelection(etHigherUom.getText().length());

                        }
                    } else if (weighingItem.equals("N")) {
//                        if (((Double.parseDouble(String.valueOf(etHigherUom.getText().toString())) * Integer.parseInt(higherUpc)) <= Double.parseDouble(totalPiece))) {
//                        } else if (((Double.parseDouble(String.valueOf(etHigherUom.getText().toString())) * Integer.parseInt(higherUpc)) > Double.parseDouble(totalPiece))) {
//                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
//                                    getResources().getString(R.string.ok), "", "", "");
//
//                            etHigherUom.setText("");
//                            etHigherUom.setSelection(etHigherUom.getText().length());
//
//                        }
                        double higherQty = safeParseDouble(etHigherUom.getText().toString());
                        int upc = Integer.parseInt(higherUpc);
                        double total = safeParseDouble(totalPiece);

                        double calculatedQty = higherQty * upc;

                        if (calculatedQty <= total) {
                            // valid
                        } else {
                            showAlertDialog(
                                    getResources().getString(R.string.alert),
                                    getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                    getResources().getString(R.string.ok),
                                    "", "", ""
                            );

                            etHigherUom.setText("");
                        }

                    } else {

                    }
                    updateTotalPieces(hTxt, etLowerUom.getText().toString());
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
//                    if(((Integer.parseInt(String.valueOf(etLowerUom.getText().toString())) * Integer.parseInt(lowerUpc)) <= VsPieceVal)){
//
//
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
//                                getResources().getString(R.string.ok),"", "","");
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "5", getResources().getString(R.string.ok), "", "","");
        }
    }

    public Boolean getTotalBatchQty(String uomUpc) {
        int totalQty = 0;
        double totalQtyDb =0;
        if(weighingItem.equals("Y")){
            for (int i = 0; i < batch_list.size(); i++) {
                totalQtyDb = totalQtyDb + safeParseDouble(batch_list.get(i).getLiQty());
            }
        }else{
            for (int i = 0; i < batch_list.size(); i++) {
                totalQty = totalQty + Integer.parseInt(batch_list.get(i).getLiQty());
            }
        }
        if(weighingItem.equals("Y")) {
            if (totalQtyDb % Integer.parseInt(uomUpc) == 0) {
                return true;
            } else {
                return false;
            }
        }else{
            if (totalQty % Integer.parseInt(uomUpc) == 0) {
                return true;
            } else {
                return false;
            }
        }
    }
    public Boolean getTotalCount() {
        int totalQty = 0;
        double totalQtyDb = 0;
        for (int i = 0; i < batch_list.size(); i++) {
            if(weighingItem.equals("Y")) {
                totalQtyDb = totalQtyDb + safeParseDouble(batch_list.get(i).getLiQty());
            }
            else {
                totalQty = totalQty + Integer.parseInt(batch_list.get(i).getLiQty());
            }
        }
        if(weighingItem.equals("Y")) {
            if (totalQtyDb == totalCountDb) {
                return true;
            } else {
                return false;
            }
        }else{
            if (totalQty == totalCount) {
                return true;
            } else {
                return false;
            }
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
    public Boolean isDataChangeInAddNew() {
        for (int i = 0; i < batch_list.size(); i++) {
            if (!((batch_list.get(i).getAdjQty().equals("0.000")) || (batch_list.get(i).getAdjQty().equals("0")))) {
                return true;
            }
        }
        return false;
    }


    private void getItemData() {

        try {
        batch_list.clear();
        ArrayList<BatchArrayList> model = ReturnRequestSingleInvoiceBatchTableAdapter.getBatchData(ItemId,TransType);
//        if(model.size()>0) {
            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setItemId(model.get(i).getItemId());
                if (model.get(i).getBatch_Uom().equals("")) {
                    data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
                } else {
                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                }
                data.setTransType(model.get(i).getTransType());
                data.setSysQty(model.get(i).getSysQty());
                data.setAdjQty("0");
                if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && ( String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0")))
                    data.setLiQty("0");
                else
                    data.setLiQty(model.get(i).getLiQty());
                if (!model.get(i).getSysQty().equals("0"))
                    batch_list.add(data); //saving data into arraylist
            }
            requestBatchAdapter.notifyDataSetChanged();
//        }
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
//                data.setTransType("SL");
//                if (!modelBatch.get(j).getLiQty().equals("0"))
//                    batch_list.add(data); //saving data into arraylist
//
//            }
//            SalesBatchTableAdapter.insertAllBatchData(batch_list);
//            requestBatchAdapter.notifyDataSetChanged();
//        }
        //tvHigherSysQtyUom.setText();


        if (weighingItem.equals("Y")) {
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
//            showAlertDialog(getResources().getString(R.string.alert), "6", getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initItemsRecylerView(double totalQty) {
        try {
            double hQty, lQty;
            if (etHigherUom.getText().toString().equals("")||etHigherUom.getText().toString().equals(".")) {
                hQty = 0;
            } else {
                hQty = safeParseDouble(etHigherUom.getText().toString());
            }
            if (etLowerUom.getText().toString().equals("")) {
                lQty = 0;
            } else {
                lQty = safeParseDouble(etLowerUom.getText().toString());
            }
            if (hQty > 0 || lQty > 0) {
                qtyAddedStatus = "Y";
            } else {
                qtyAddedStatus = "N";
            }
            rvItems = findViewById(R.id.rv_items);
            setCustomerLayoutManager();
            requestBatchAdapter = new ReturnRequestBatchAdapter(this, batch_list, weighingItem, isPage, qtyAddedStatus, totalQty);
            rvItems.setAdapter(requestBatchAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "7", getResources().getString(R.string.ok), "", "","");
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
    public void updateTotal() {
        try {
        // sp_Reason.setSelection(0);
        String upc = "";
        String uomName = "";
        int total = 0;
        int adjTotal = 0;
        int picQtyAdj = 0,picLowerAdj=0;
        int picQty = 0,picLowerQty=0;

        for (int i = 0; i < batch_list.size(); i++) {
            total = total + Integer.parseInt(batch_list.get(i).getLiQty());
            adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
            batch_list.get(i).getLiQty();
        }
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
            AdjLowerUOMnameId =sysLUom;

        }
        if (higheruomqty==0){
            tvHDelUom.setVisibility(View.GONE);
            tvHigherDelQty.setVisibility(View.GONE);
        }
        else{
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

        if (!isDataChangeInAddNew()) {
            sp_Reason.setEnabled(false);
            sp_Reason.setAlpha(0.5f);
        } else {
            sp_Reason.setEnabled(true);
            sp_Reason.setAlpha(1.0f);
        }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "8", getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void updateTotalDecimal() {
        try {
            // sp_Reason.setSelection(0);
            String upc = "";
            String uomName = "";
            double total = 0;
            double adjTotal = 0;
            double picQtyAdj = 0,picLowerAdj=0;
            double picQty = 0,picLowerQty=0;

            for (int i = 0; i < batch_list.size(); i++) {
                total = total + safeParseDouble(batch_list.get(i).getLiQty());
                adjTotal = adjTotal + safeParseDouble(batch_list.get(i).getAdjQty());
                batch_list.get(i).getLiQty();
            }
            tvHigherDelQty.setText(String.valueOf(total));

            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
            uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
            if (sysHUom.equals(uomId)) {
                higheruomqtyDb = total;
                HigherUOMname = uomName;
                HigherUOMnameId = uomId;

                hloweruomqty = 0;
                LowerUOMname = "";
                LowerUOMnameId = "";

                AdjhigheruomqtyDb = adjTotal;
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
                higheruomqtyDb = picQty;
                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(sysHUom);
                HigherUOMnameId = sysHUom;
                hloweruomqtyDb = picLowerQty;
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(sysLUom);
                LowerUOMnameId = sysLUom;
                AdjhigheruomqtyDb = picQtyAdj;
                AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(sysHUom);
                AdjHigherUOMnameId = sysHUom;

                AdjhloweruomqtyDb = picLowerAdj;
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(LowerUOMname);
                AdjLowerUOMnameId =sysLUom;

            }
            if (higheruomqtyDb==0){
                tvHDelUom.setVisibility(View.GONE);
                tvHigherDelQty.setVisibility(View.GONE);
            }
            else{
                tvHDelUom.setVisibility(View.VISIBLE);
                tvHigherDelQty.setVisibility(View.VISIBLE);
                tvHDelUom.setText(HigherUOMname + " : ");
                tvHigherDelQty.setText(String.valueOf(higheruomqtyDb));
            }
            if (hloweruomqtyDb == 0) {
                tvLDelUom.setVisibility(View.GONE);
                tvLDelUomVal.setVisibility(View.GONE);
            } else {
                tvLDelUom.setVisibility(View.VISIBLE);
                tvLDelUomVal.setVisibility(View.VISIBLE);
                tvLDelUom.setText(LowerUOMname + " : ");
                tvLDelUomVal.setText(String.valueOf(hloweruomqtyDb));
            }

            if (!isDataChangeInAddNew()) {
                sp_Reason.setEnabled(false);
                sp_Reason.setAlpha(0.5f);
            } else {
                sp_Reason.setEnabled(true);
                sp_Reason.setAlpha(1.0f);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "9", getResources().getString(R.string.ok), "", "","");
        }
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
    private String[] getQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (safeParseDouble(totalQty) != 0) {
            double total = safeParseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / safeParseDouble(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / safeParseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % safeParseDouble(uomList.get(i).getUpc()));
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

    private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (safeParseDouble(totalQty) != 0) {
            double total = safeParseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % safeParseDouble(uomList.get(i).getUpc()) == 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / safeParseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % safeParseDouble(uomList.get(i).getUpc()));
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
    private double safeParseDouble(String value) {
        if (value == null) return 0.0;
        value = value.trim();
        if (value.isEmpty() || value.equals(".")) return 0.0;
        return Double.parseDouble(value);
    }

}