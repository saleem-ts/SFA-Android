package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.DeliveryBatch;

import android.content.Intent;
import android.os.Bundle;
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
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.TemporarySalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.startexitprocess.RestrictedPromtionCheckFragment;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.FOCTempBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FreeGoodTempBatchAdapter;
import com.product.sfa.utils.sqlite.adapter.FreeGoodTempPromoTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;

public class DeliveryBatchActivity extends AppCompatActivity implements BatchTotal, CustomAlertDialogOld.OnAlertButtonClickListeners  {

    View inventView;
    RelativeLayout rl1,ll_return_qty2;
    ImageView ivBack,ivSearch, ivClear, ivFilter,ivHigherPlus,ivHigherMinus,ivLowerPlus,ivLowerMinus;
    EditText etSearch,etHigherUom,etLowerUom;
    TextView tvTitle,tvNodata,tvSelectReason,tvHigherDelQty,tvhigherSysQty,tvLowerSysQty,tvHigherSysQtyUom,tvLowerSysQtyUom,tvTotalCount,
    tvOrdHuom,tvOrdLuom,tvOrdHuomCount,tvOrdLuomCount,tvBalaceQtyToAdd;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private DeliveryBatchAdapter deliveryEditAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHDelUom,tvLDelUom,tvLDelUomVal,tvItemDesc,tvHigherUom,tvLowerUom,tvTotalCaseQty,tvTotalPieceQty;
    String ItemCode,ItemName,Type,Location,ItemId,isPage,ItemDesc,qtyAddedStatus="",ActualorderedQty;
    String Index,status,Trans_type,is_DelPromo;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem,sysHUom,sysHUomName,sysHQty,sysLUom,sysLuomId,sysLQty,approvalStatus;
    String LowerUOMname =" ",LowerUOMnameId =" ",lineNumber,lowerUpc,higherUpc,OrdHQTY,OrdLQTY,Transtype;
    int higheruomqty;
    double higheruomqtydb;
    int hloweruomqty;
    double hloweruomqtydb;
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
    int balancecount=0,addedcount=0;
    double totalCountdb=0.0;
    double balanceCountdb=0.0,addedcountdb=0.0;

    LanguageManager languageManager;

    Spinner reasonSpinner;
    SpinnerAdapter reasonAdapter;
    ArrayList<SpinnerDataModel> reasonList;
    CardView cvReason;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            SalesBatchTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            FreeGoodTempBatchAdapter.init(this);
            ReasonTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            TemporarySalesBatchTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_delivery_batch);
            getIntentValues();
            cast();
            TemporarySalesBatchTableAdapter.deleteDetail();


            int batchcount = SalesBatchTableAdapter.getBatchCount(ItemId,"Y");
            if(batchcount > 0) {
                ArrayList<BatchArrayList> model1 = SalesBatchTableAdapter.getAllBatchDeliveryData(ItemId, "Y", Transtype);

                TemporarySalesBatchTableAdapter.insertAllBatchDataDL(model1);
            }
            selectReason();
            initValuesToViews();
            initItemsRecylerView("0");
            setSpinnerReason();
            listner();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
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
            weighingItem = (getIntent().getStringExtra("weighing_item"));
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
            Transtype = (getIntent().getStringExtra("calType"));
            Trans_type = (getIntent().getStringExtra("Trans_type"));
            is_DelPromo = (getIntent().getStringExtra("is_DelPromo"));

        }
        else {
            throw new RuntimeException("No customerID has been send via intent");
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
        tvOrdHuom = findViewById(R.id.tv_total_ord_qty_Uom);
        tvOrdLuom = findViewById(R.id.tv_total_ord_qty_Uom1);
        tvOrdHuomCount = findViewById(R.id.tv_total_ord_qty_Uom_count);
        tvOrdLuomCount = findViewById(R.id.tv_total_load_ord_Uom_count1);
        reasonList = new ArrayList<>();
        reasonSpinner= findViewById(R.id.sp_select_non_batch);
        tvSelectReason= findViewById(R.id.tv_select_reason);
        tvBalaceQtyToAdd= findViewById(R.id.tv_balace_qty_tobe_added);
            ll_return_qty2= findViewById(R.id.ll_return_qty2);
        languageManager = new LanguageManager(this);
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
        tvTitle.setText(isPage + getResources().getString(R.string.item_detail));
        tvItemName.setText(ItemName);
        tvItemCode.setText(ItemCode);
        tvOrdHuom.setText(sysHUomName);
        tvOrdLuom.setText(sysLUom);
        tvOrdHuomCount.setText(OrdHQTY);
        tvOrdLuomCount.setText(OrdLQTY);
        tvHigherUom.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom));
        tvLowerUom.setText(sysLUom);
        if(Double.parseDouble(sysHQty)>0) {
            etHigherUom.setText(sysHQty);
        }
        if(Double.parseDouble(sysLQty)>0) {
            etLowerUom.setText(sysLQty);
        }
        if(weighingItem.equals("Y"))
            updateTotalPiecesDb(etHigherUom.getText().toString(),etLowerUom.getText().toString());
        else
            updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());

        if (isPage.equals("Approval")) {
            sp_Reason.setEnabled(false);
            sp_Reason.setAlpha(0.5f);
        }

            if (Double.parseDouble(OrdLQTY) == 0)      {
                ll_return_qty2.setEnabled(false);
                ll_return_qty2.setAlpha(0.5f);
                tvOrdLuom.setVisibility(View.INVISIBLE);
                tvOrdLuomCount.setVisibility(View.INVISIBLE);
                etLowerUom.setEnabled(false);
                etLowerUom.setAlpha(0.5f);
                ivLowerPlus.setEnabled(false);
                ivLowerPlus.setAlpha(0.5f);
                ivLowerMinus.setEnabled(false);
                ivLowerMinus.setAlpha(0.5f);
            } else {
                tvOrdLuom.setVisibility(View.VISIBLE);
                tvOrdLuomCount.setVisibility(View.VISIBLE);
                ll_return_qty2.setEnabled(true);
                ll_return_qty2.setAlpha(1.0f);
                etLowerUom.setEnabled(true);
                etLowerUom.setAlpha(1.0f);
                ivLowerPlus.setEnabled(true);
                ivLowerPlus.setAlpha(1.0f);
                ivLowerMinus.setEnabled(true);
                ivLowerMinus.setAlpha(1.0f);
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
            if (!lowerQty.equals("") && Integer.parseInt(lowerQty) > 0) {
                totalQtyLower = Integer.parseInt(lowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId));


                tvTotalPieceQty.setVisibility(View.VISIBLE);

                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty);

                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + lowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");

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

            initItemsRecylerView(String.valueOf(totalCount));
            Log.d("etHigherUom", String.valueOf(etHigherUom.getText()));
            Log.d("etLowerUom", String.valueOf(etLowerUom.getText()));
            if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && (String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0")))
                getItemData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void updateTotalPiecesDb(String higherqty,String lowerQty){
        try {
            double totalQty = 0.0, totalQtyLower = 0.0;
            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            if (!higherqty.equals("") && Double.parseDouble(higherqty) > 0) {
                totalQty = Double.parseDouble(higherqty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));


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
            if (!lowerQty.equals("") && Double.parseDouble(lowerQty) > 0) {
                totalQtyLower = Double.parseDouble(lowerQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId));


                tvTotalPieceQty.setVisibility(View.VISIBLE);

                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty);

                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + lowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");

            } else {
                tvTotalPieceQty.setVisibility(View.GONE);
            }
            totalCountdb = totalQty + totalQtyLower;
            if (totalCountdb > 0) {
                tvTotalCount.setVisibility(View.VISIBLE);
                tvTotalCount.setText(getResources().getString(R.string.total_qty_hyphen) + String.valueOf(totalCountdb));
            } else {
                tvTotalCount.setVisibility(View.GONE);
            }

            initItemsRecylerView(String.valueOf(totalCountdb));
            Log.d("etHigherUom", String.valueOf(etHigherUom.getText()));
            Log.d("etLowerUom", String.valueOf(etLowerUom.getText()));
            if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && (String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0")))
                getItemData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private double toDouble(String val) {
        if (val == null || val.isEmpty() || val.trim().equals(".") || val.trim().equals("-") || val.trim().equals("-.")) {
            return 0.0;
        }
        try {
            return Double.parseDouble(val.trim().replace(",", ""));
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
    private void allocateBatchForTyping(String HQty, String LQty) {
        int HigherQty = 0,lowerQty = 0;
        double HigherQtyDb = 0,lowerQtyDb = 0;

        if(weighingItem.equals("N")) {
            if (!HQty.isEmpty() && Integer.parseInt(HQty) > 0)
                HigherQty = Integer.parseInt(HQty);
            else
                HigherQty = 0;

            if (!LQty.isEmpty() && Integer.parseInt(LQty) > 0)
                lowerQty = Integer.parseInt(LQty);
            else
                lowerQty = 0;
        }else {
            if (!HQty.isEmpty() && toDouble(HQty) > 0)
                HigherQtyDb = toDouble(HQty);
            else
                HigherQtyDb = 0;

            if (!LQty.isEmpty() && toDouble(LQty) > 0)
                lowerQtyDb = toDouble(LQty);
            else
                lowerQtyDb = 0;
        }

        ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(ItemId, "Y");

        // Get the total quantity to allocate
        // Get the total quantity to allocate
        int orderedQty = 0;
        double orderedQtyDb = 0;
        try {
            if(weighingItem.equals("Y")){
                orderedQtyDb = ((Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom)) * HigherQtyDb)
                        + (Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId)) * lowerQtyDb));
            }
            else {
                orderedQty = ((Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom)) * HigherQty)
                        + (Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId)) * lowerQty));
            }
        } catch (Exception ex) {

        }

        int valToAllocate = orderedQty;
        double valToAllocateDb = orderedQtyDb;
        ArrayList<BatchArrayList> batch_list = new ArrayList<>();

        for (BatchArrayList batch : modelBatch) {
            BatchArrayList data = new BatchArrayList();

            // Basic batch info
            data.setBatch_Code(batch.getBatch_Code());
            data.setBatch_Date(batch.getBatch_Date());
            data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(ItemId) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
            data.setBatchUomId(batch.getBatch_Uom());
            data.setDspSerialId(batch.getDspSerialId());
            data.setDspDetailId(batch.getDspDetailId());
            data.setItemId(ItemId);
            data.setTransType(Trans_type);
            data.setDelType(Transtype);
            data.setSpec("Y");
            data.setWeighingItem(weighingItem);

            // Available stock in this batch
            int alreadyUsedQty = 0;
            double alreadyUsedQtyDb = 0;
            try {
                if(weighingItem.equals("Y")){
                    if (Transtype.equals("FG")) {
                        alreadyUsedQtyDb = Double.parseDouble(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "SL"));
                    } else {
                        alreadyUsedQtyDb = Double.parseDouble(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "FG"));
                    }
                }
                else {
                    if (Transtype.equals("FG")) {
                        alreadyUsedQty = Integer.parseInt(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "SL"));
                    } else {
                        alreadyUsedQty = Integer.parseInt(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "FG"));
                    }
                }
            } catch (Exception ignored) {}
            if(weighingItem.equals("Y")){
                double sysQty = Double.parseDouble(batch.getLiQty()) - alreadyUsedQtyDb;

                // FIFO Allocation Logic
                double allocatedQty = 0;
                if (valToAllocateDb > 0 && sysQty > 0) {
                    allocatedQty = Math.min(sysQty, valToAllocateDb);
                    valToAllocateDb -= allocatedQty;
                    String decimal_correct=String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", valToAllocateDb);
                    valToAllocateDb =Double.parseDouble(decimal_correct);
                }

                data.setLiQty(String.valueOf(allocatedQty));  // Can be 0
                data.setSysQty(String.valueOf(sysQty));
            }
            else {

                //  int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
                int sysQty = (int) Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;

                // FIFO Allocation Logic
                int allocatedQty = 0;
                if (valToAllocate > 0 && sysQty > 0) {
                    allocatedQty = Math.min(sysQty, valToAllocate);
                    valToAllocate -= allocatedQty;
                }

                data.setLiQty(String.valueOf(allocatedQty));  // Can be 0
                data.setSysQty(String.valueOf(sysQty));
            }
            data.setAdjQty("0");

            // Always add, even if liQty is 0
            batch_list.add(data);
        }

        // Insert batch allocation for this item
        TemporarySalesBatchTableAdapter.insertAllBatchDataDl(batch_list);
    }
    private void handleCsPlusIvClickBatch(String HQty, String LQty) {

        int HigherQty = 0,lowerQty = 0;
        double HigherQtyDb = 0,lowerQtyDb = 0;

        if(weighingItem.equals("N")) {
            if (!HQty.isEmpty() && Integer.parseInt(HQty) > 0)
                HigherQty = Integer.parseInt(HQty);
            else
                HigherQty = 0;

            if (!LQty.isEmpty() && Integer.parseInt(LQty) > 0)
                lowerQty = Integer.parseInt(LQty);
            else
                lowerQty = 0;
        }else {
            if (!HQty.isEmpty() && toDouble(HQty) > 0)
                HigherQtyDb = toDouble(HQty);
            else
                HigherQtyDb = 0;

            if (!LQty.isEmpty() && toDouble(LQty) > 0)
                lowerQtyDb = toDouble(LQty);
            else
                lowerQtyDb = 0;
        }

        ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(ItemId, "Y");

        // Get the total quantity to allocate
        int orderedQty = 0;
        double orderedQtyDb = 0;
        try {
            if(weighingItem.equals("Y")){
                orderedQtyDb = ((Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom)) * HigherQtyDb)
                        + (Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId)) * lowerQtyDb));

            }
            else {
                orderedQty = ((Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom)) * HigherQty)
                        + (Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId)) * lowerQty));
            }
        } catch (Exception ex) {

        }

        int valToAllocate = orderedQty;
        double valToAllocateDb = orderedQtyDb;
        ArrayList<BatchArrayList> batch_list = new ArrayList<>();

        for (BatchArrayList batch : modelBatch) {
            BatchArrayList data = new BatchArrayList();

            // Basic batch info
            data.setBatch_Code(batch.getBatch_Code());
            data.setBatch_Date(batch.getBatch_Date());
            data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(ItemId) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
            data.setBatchUomId(batch.getBatch_Uom());
            data.setDspSerialId(batch.getDspSerialId());
            data.setDspDetailId(batch.getDspDetailId());
            data.setItemId(ItemId);
            data.setTransType(Trans_type);
            data.setDelType(Transtype);
            data.setSpec("Y");
            data.setWeighingItem(weighingItem);

            // Available stock in this batch
            if(weighingItem.equals("Y")){
                double alreadyUsedQty = 0;

                try {
                    if (Transtype.equals("FG")) {
                        alreadyUsedQty = Double.parseDouble(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "SL"));
                    } else {
                        alreadyUsedQty = Double.parseDouble(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "FG"));
                    }

                } catch (Exception ignored) {
                }

                double sysQty =Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;

                // FIFO Allocation Logic
                double allocatedQty = 0;
                if (valToAllocateDb > 0 && sysQty > 0) {
                    allocatedQty = Math.min(sysQty, valToAllocateDb);
                    valToAllocateDb -= allocatedQty;
                    String decimal_correct=String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", valToAllocateDb);
                    valToAllocateDb =Double.parseDouble(decimal_correct);
                }

                data.setLiQty(String.valueOf(allocatedQty));  // Can be 0
                data.setSysQty(String.valueOf(sysQty));
            }
            else {
                int alreadyUsedQty = 0;
//
//                try {
//                    alreadyUsedQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(batch.getBatch_Code(), itemId, batch.getDspSerialId(), "FC"));
//
//                } catch (Exception ignored) {
//                }
//
//                int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
                try {
                    // It is safer to use Double parse here as well, just in case
                    String usedQtyStr = "0";
                    if (Transtype.equals("FG")) {
                        usedQtyStr = TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "SL");
                    } else {
                        usedQtyStr = TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "FG");
                    }
                    if (usedQtyStr != null && !usedQtyStr.isEmpty()) {
                        alreadyUsedQty = (int) Double.parseDouble(usedQtyStr);
                    }
                } catch (Exception ignored) {
                }
                // FIX: Parse as Double first to handle "500.0", then cast to int
                int sysQty = 0;
                try {
                    sysQty = (int) Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;
                } catch (NumberFormatException e) {
                    sysQty = 0; // Handle invalid format if necessary
                }


                // FIFO Allocation Logic
                int allocatedQty = 0;
                if (valToAllocate > 0 && sysQty > 0) {
                    allocatedQty = Math.min(sysQty, valToAllocate);
                    valToAllocate -= allocatedQty;
                }

                data.setLiQty(String.valueOf(allocatedQty));  // Can be 0
                data.setSysQty(String.valueOf(sysQty));
            }
            data.setAdjQty("0");

            // Always add, even if liQty is 0
            batch_list.add(data);
        }

        // Insert batch allocation for this item
        TemporarySalesBatchTableAdapter.insertAllBatchDataDl(batch_list);
    }

    private void handleCsMinusIvClickBatchLIFO() {
        ArrayList<BatchArrayList> originalBatchList = StockBatchTableAdapter.getAllBatchDataForSales(ItemId, "Y");
        ArrayList<BatchArrayList> lifoList = new ArrayList<>(originalBatchList);
        Collections.reverse(lifoList); // only reverse for processing logic
        // Map to store updated liQtys (key = batchCode)
        HashMap<String, String> updatedLiQtyMap = new HashMap<>();
        if(weighingItem.equals("Y")){
            double valToRemove = 0;
            try {
                valToRemove = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom)) * 1;
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            for (BatchArrayList batch : lifoList) {
                String batchCode = batch.getBatch_Code();
                double liQty = 0;
                try {
                    if (Transtype.equals("FG")) {
                        liQty =Double.parseDouble(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "FG"));
                    } else {
                        liQty = Double.parseDouble(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "SL"));
                    }
                } catch (Exception ignored) {
                }

                if (liQty > 0 && valToRemove > 0) {
                    double toKeep = Math.max(0, liQty - valToRemove);
                    double removedQty = liQty - toKeep;
                    valToRemove -= removedQty;
                    String decimal_correct=String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", valToRemove);
                    valToRemove =Double.parseDouble(decimal_correct);
                    updatedLiQtyMap.put(batchCode, String.valueOf(toKeep));
                } else {
                    updatedLiQtyMap.put(batchCode, String.valueOf(liQty));
                }

                if (valToRemove <= 0) break;
            }
        }
        else {
            int valToRemove = 0;
            try {
                valToRemove = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom)) * 1;
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            // Map to store updated liQtys (key = batchCode)


            for (BatchArrayList batch : lifoList) {
                String batchCode = batch.getBatch_Code();
                int liQty = 0;
                try {
                    if (Transtype.equals("FG")) {
                        liQty = Integer.parseInt(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "FG"));
                    } else {
                        liQty = Integer.parseInt(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "SL"));
                    }
                } catch (Exception ignored) {
                }

                if (liQty > 0 && valToRemove > 0) {
                    int toKeep = Math.max(0, liQty - valToRemove);
                    int removedQty = liQty - toKeep;
                    valToRemove -= removedQty;
                    updatedLiQtyMap.put(batchCode, String.valueOf(toKeep));
                } else {
                    updatedLiQtyMap.put(batchCode, String.valueOf(liQty));
                }

                if (valToRemove <= 0) break;
            }
        }


        // Now apply updates in original batch order
        ArrayList<BatchArrayList> batch_list = new ArrayList<>();

        for (BatchArrayList batch : originalBatchList) {
            BatchArrayList data = new BatchArrayList();
            String batchCode = batch.getBatch_Code();

            data.setBatch_Code(batchCode);
            data.setBatch_Date(batch.getBatch_Date());
            data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(ItemId) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
            data.setBatchUomId(batch.getBatch_Uom());
            data.setDspSerialId(batch.getDspSerialId());
            data.setDspDetailId(batch.getDspDetailId());
            data.setItemId(ItemId);
            data.setWeighingItem(weighingItem);
            data.setTransType(Trans_type);
            data.setDelType(Transtype);
            data.setSpec("Y");

            if(weighingItem.equals("Y")){
                double alreadyUsedQty = 0;
                try {
                    if (Transtype.equals("FG")) {
                        alreadyUsedQty = Double.parseDouble(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "SL"));
                    } else {
                        alreadyUsedQty = Double.parseDouble(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "FG"));
                    }
                } catch (Exception ignored) {
                }

                double sysQty = Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;
                String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : TemporarySalesBatchTableAdapter.getLiQty(batchCode, ItemId, batch.getDspSerialId(), "SL");

                data.setLiQty(updatedLiQty);
                data.setSysQty(String.valueOf(sysQty));
            }
            else {
                int alreadyUsedQty = 0;
                try {
                    if (Transtype.equals("FG")) {
                        alreadyUsedQty = Integer.parseInt(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "SL"));
                    } else {
                        alreadyUsedQty = Integer.parseInt(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "FG"));
                    }
                } catch (Exception ignored) {
                }

                //int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
                int sysQty = (int) Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;
                String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : TemporarySalesBatchTableAdapter.getLiQty(batchCode, ItemId, batch.getDspSerialId(), "SL");

                data.setLiQty(updatedLiQty);
                data.setSysQty(String.valueOf(sysQty));
            }
            data.setAdjQty("0");

            batch_list.add(data); // preserve original order
        }

        TemporarySalesBatchTableAdapter.insertAllBatchDataDl(batch_list); // final insert with original order
    }
    private void handlePcMinusIvClickBatchLIFO() {
        ArrayList<BatchArrayList> originalBatchList = StockBatchTableAdapter.getAllBatchDataForSales(ItemId, "Y");
        ArrayList<BatchArrayList> lifoList = new ArrayList<>(originalBatchList);
        Collections.reverse(lifoList); // only reverse for processing logic
        HashMap<String, String> updatedLiQtyMap = new HashMap<>();

        if(weighingItem.equals("Y")){
            double valToRemove = 0;
            try {
                valToRemove = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId)) * 1;
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            // Map to store updated liQtys (key = batchCode)


            for (BatchArrayList batch : lifoList) {
                String batchCode = batch.getBatch_Code();
                double liQty = 0;
                try {
                    if (Transtype.equals("FG")) {
                        liQty =Double.parseDouble(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "FG"));
                    } else {
                        liQty = Double.parseDouble(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "SL"));
                    }
                } catch (Exception ignored) {
                }

                if (liQty > 0 && valToRemove > 0) {
                    double toKeep = Math.max(0, liQty - valToRemove);
                    double removedQty = liQty - toKeep;
                    valToRemove -= removedQty;
                    updatedLiQtyMap.put(batchCode, String.valueOf(toKeep));
                } else {
                    updatedLiQtyMap.put(batchCode, String.valueOf(liQty));
                }

                if (valToRemove <= 0) break;
            }
        }
        else {
            int valToRemove = 0;
            try {
                valToRemove = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId)) * 1;
            } catch (Exception ex) {
                ex.printStackTrace();
            }


            for (BatchArrayList batch : lifoList) {
                String batchCode = batch.getBatch_Code();
                int liQty = 0;
                try {
                    if (Transtype.equals("FG")) {
                        liQty =Integer.parseInt(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "FG"));
                    } else {
                        liQty = Integer.parseInt(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "SL"));
                    }
                } catch (Exception ignored) {
                }

                if (liQty > 0 && valToRemove > 0) {
                    int toKeep = Math.max(0, liQty - valToRemove);
                    int removedQty = liQty - toKeep;
                    valToRemove -= removedQty;
                    updatedLiQtyMap.put(batchCode, String.valueOf(toKeep));
                } else {
                    updatedLiQtyMap.put(batchCode, String.valueOf(liQty));
                }

                if (valToRemove <= 0) break;
            }
        }

        // Now apply updates in original batch order
        ArrayList<BatchArrayList> batch_list = new ArrayList<>();

        for (BatchArrayList batch : originalBatchList) {
            BatchArrayList data = new BatchArrayList();
            String batchCode = batch.getBatch_Code();

            data.setBatch_Code(batchCode);
            data.setBatch_Date(batch.getBatch_Date());
            data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(ItemId) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
            data.setBatchUomId(batch.getBatch_Uom());
            data.setDspSerialId(batch.getDspSerialId());
            data.setDspDetailId(batch.getDspDetailId());
            data.setWeighingItem(weighingItem);
            data.setItemId(ItemId);
            data.setTransType(Trans_type);
            data.setDelType(Transtype);
            data.setSpec("Y");

            if(weighingItem.equals("Y")) {

                double alreadyUsedQty = 0;
                try {
                    if (Transtype.equals("FG")) {
                        alreadyUsedQty =Double.parseDouble(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "SL"));
                    } else {
                        alreadyUsedQty = Double.parseDouble(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "FG"));
                    }
                    alreadyUsedQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(batchCode, ItemId, batch.getDspSerialId(), "FC"));
                } catch (Exception ignored) {
                }

                double sysQty = Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;
                String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : TemporarySalesBatchTableAdapter.getLiQty(batchCode, ItemId, batch.getDspSerialId(), "SL");

                data.setLiQty(updatedLiQty);
                data.setSysQty(String.valueOf(sysQty));
            }
            else {
                int alreadyUsedQty = 0;
                try {
                    if (Transtype.equals("FG")) {
                        alreadyUsedQty = Integer.parseInt(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "SL"));
                    } else {
                        alreadyUsedQty = Integer.parseInt(TemporarySalesBatchTableAdapter.getDelLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL", "FG"));
                    }
                } catch (Exception ignored) {
                }

//                int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
                int sysQty = (int) Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;
                String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : TemporarySalesBatchTableAdapter.getLiQty(batchCode, ItemId, batch.getDspSerialId(), "SL");

                data.setLiQty(updatedLiQty);
                data.setSysQty(String.valueOf(sysQty));
            }
            data.setAdjQty("0");

            batch_list.add(data); // preserve original order
        }

        TemporarySalesBatchTableAdapter.insertAllBatchDataDl(batch_list); // final insert with original order
    }

    private void setSpinnerReason() {
//        try {
//            spReasonList.clear();
//            ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("OCN");
//            SpinnerDataModel dataModel = new SpinnerDataModel();
//            dataModel.setId("0");
//            dataModel.setName(getResources().getString(R.string.select_reasons));
//            spReasonList.add(dataModel);
//            for (int i = 0; i < location.size(); i++) {
//                SpinnerDataModel data = new SpinnerDataModel();
//                data.setId(location.get(i).getId());
//                data.setName(location.get(i).getReason());
//                spReasonList.add(data);
//            }
//            spReasonAdapter = new SpinnerAdapter(this, spReasonList);
//            sp_Reason.setAdapter(spReasonAdapter);
//            if (!(reasonId.equals("0"))) {
//                sp_Reason.setSelection(getIndex(sp_Reason, reasonId));
//            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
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
                intent.setPackage(getPackageName());
                sendBroadcast(intent);
                finish();
            });

            btDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
//                try {
                    int selected = ((higheruomqty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUPC(ItemId, HigherUOMnameId))) +
                            (hloweruomqty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUPC(ItemId, LowerUOMnameId))));
                    String uomUpc = RouteItemsSelUOMTableAdapter.getPrdUomUpc(ItemId, sysHUom);
                    int completeFlag = 0;

                    if (weighingItem.equals("Y")) {
                        if (getTotalCountDb()) {
                            if (isDataChangeInAddNew()) {
                                if (OrdHQTY.equals(String.valueOf(higheruomqtydb)) && OrdLQTY.equals(String.valueOf(hloweruomqtydb))) {
                                    if (isPage.equals("Approval")) {
//                                        for (int i = 0; i < batch_list.size(); i++) {
//                                            SalesBatchTableAdapter.update_delTotal_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), reasonList.get(reasonSpinner.getSelectedItemPosition()).getId(), Transtype);
//                                        }
                                        ArrayList<BatchArrayList> model2 = TemporarySalesBatchTableAdapter.getAllBatchDeliveryData(ItemId, "Y",Transtype);

                                        SalesBatchTableAdapter.insertAllDeliveryBatchData(model2);
                                        if (is_DelPromo.equals("Y"))
                                            FreeGoodTempBatchAdapter.insertAllBatchData(model2);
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
                                        intent.putExtra("calType", Transtype);
                                        intent.putExtra("reason", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                                        setResult(RESULT_OK, intent);
                                        finish();
                                    } else {

//                                        for (int i = 0; i < batch_list.size(); i++) {
//                                            SalesBatchTableAdapter.update_delTotal_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), reasonList.get(reasonSpinner.getSelectedItemPosition()).getId(), Transtype);
//                                        }
                                        ArrayList<BatchArrayList> model2 = TemporarySalesBatchTableAdapter.getAllBatchDeliveryData(ItemId, "Y",Transtype);


                                            SalesBatchTableAdapter.insertAllDeliveryBatchData(model2);
                                        if (is_DelPromo.equals("Y"))
                                            FreeGoodTempBatchAdapter.insertAllBatchData(model2);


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
                                        intent.putExtra("DelLUomName", LowerUOMname);
                                        intent.putExtra("calType", Transtype);
                                        intent.putExtra("reason", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());

                                        setResult(RESULT_OK, intent);
                                        finish();
                                    }
                                } else {
                                    if (Double.parseDouble(ActualorderedQty) != ((higheruomqtydb * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUPC(ItemId, HigherUOMnameId))) +
                                            (hloweruomqtydb * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUPC(ItemId, LowerUOMnameId))))
                                            && reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0")) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason_for_partial_delivery),
                                                getResources().getString(R.string.ok), "", "", null);

                                    } else {
                                        if (isPage.equals("Approval")) {
//                                            for (int i = 0; i < batch_list.size(); i++) {
//                                                SalesBatchTableAdapter.update_delTotal_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), reasonList.get(reasonSpinner.getSelectedItemPosition()).getId(), Transtype);
//                                            }
                                            ArrayList<BatchArrayList> model2 = TemporarySalesBatchTableAdapter.getAllBatchDeliveryData(ItemId, "Y",Transtype);
                                            SalesBatchTableAdapter.insertAllDeliveryBatchData(model2);
                                            if (is_DelPromo.equals("Y"))
                                                FreeGoodTempBatchAdapter.insertAllBatchData(model2);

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
                                            intent.putExtra("calType", Transtype);
                                            intent.putExtra("reason", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                                            //intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                            setResult(RESULT_OK, intent);
                                            finish();

                                        } else {

//                                            for (int i = 0; i < batch_list.size(); i++) {
//                                                SalesBatchTableAdapter.update_delTotal_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), reasonList.get(reasonSpinner.getSelectedItemPosition()).getId(), Transtype);
//                                            }
                                            ArrayList<BatchArrayList> model2 = TemporarySalesBatchTableAdapter.getAllBatchDeliveryData(ItemId, "Y",Transtype);
                                            SalesBatchTableAdapter.insertAllDeliveryBatchData(model2);
                                            if (is_DelPromo.equals("Y"))
                                                FreeGoodTempBatchAdapter.insertAllBatchData(model2);


                                            String huomvalue = etHigherUom.getText().toString();
                                            String luomvalue = etLowerUom.getText().toString();
                                            String huomid = sysHUom;
                                            String luomid = sysLuomId;
                                            Intent intent = new Intent();
                                            intent.putExtra("Huom", huomid);
                                            intent.putExtra("HuomVal", String.valueOf(huomvalue));
                                            intent.putExtra("Luom", luomid);
                                            intent.putExtra("LuomVal", String.valueOf(luomvalue));
//
                                            intent.putExtra("Index", String.valueOf(Index));
                                            intent.putExtra("PrdId", ItemId);
                                            intent.putExtra("DelHUomName", HigherUOMname);
                                            intent.putExtra("DelLUomName", LowerUOMname);
                                            intent.putExtra("calType", Transtype);
                                            intent.putExtra("reason", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());

                                            setResult(RESULT_OK, intent);
                                            finish();


                                        }
                                    }
                                }
                            } else {
//                                if (Double.parseDouble(ActualorderedQty) != ((higheruomqtydb * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUPC(ItemId, HigherUOMnameId))) +
//                                        (hloweruomqtydb * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUPC(ItemId, LowerUOMnameId))))
//                                        && reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0")) {

                                double ordHQty = Double.parseDouble(OrdHQTY);
                                double ordLQty = Double.parseDouble(OrdLQTY);

                                double enteredHQty = getSafeDouble(etHigherUom);
                                double enteredLQty = getSafeDouble(etLowerUom);
                                if ((ordHQty != enteredHQty || ordLQty != enteredLQty) &&
                                        reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0")) {
//                                     if ( (!OrdHQTY.equals(String.valueOf(etHigherUom.getText())) || !OrdLQTY.equals(String.valueOf(etLowerUom.getText()))) && reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0")){

                                    // if ( reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0"))
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason_for_partial_delivery),
                                            getResources().getString(R.string.ok), "", "", null);

                                } else {
//                                    for (int i = 0; i < batch_list.size(); i++) {
//                                        SalesBatchTableAdapter.update_delTotal_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), reasonList.get(reasonSpinner.getSelectedItemPosition()).getId(), Transtype);
//                                    }
                                    ArrayList<BatchArrayList> model2 = TemporarySalesBatchTableAdapter.getAllBatchDeliveryData(ItemId, "Y",Transtype);
                                    SalesBatchTableAdapter.insertAllDeliveryBatchData(model2);
                                    if (is_DelPromo.equals("Y"))
                                        FreeGoodTempBatchAdapter.insertAllBatchData(model2);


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
                                    intent.putExtra("calType", Transtype);
                                    intent.putExtra("reason", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                                    setResult(RESULT_OK, intent);
                                    finish();


                                }
                            }
                        } else {
//                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.total_batches_entered_are_not_matching_with_the_sales_quantity_entered_try_entering_proper_values),
//                                    getResources().getString(R.string.ok), "", "", null);

                            BatchAlertShowFragment creditDialog = new BatchAlertShowFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("addedcount", String.valueOf(addedcountdb));
                            bundle.putString("balancecount", String.valueOf(balanceCountdb));
                            creditDialog.setArguments(bundle);
                            creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                            return;
                        }
                    }
                    ///
                    else {
                        if (getTotalCount()) {

                            if (isDataChangeInAddNew()) {
                                if (OrdHQTY.equals(String.valueOf(higheruomqty)) && OrdLQTY.equals(String.valueOf(hloweruomqty))) {
                                    if (isPage.equals("Approval")) {
//                                        for (int i = 0; i < batch_list.size(); i++) {
//                                            SalesBatchTableAdapter.update_delTotal_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), reasonList.get(reasonSpinner.getSelectedItemPosition()).getId(), Transtype);
//                                        }
                                        ArrayList<BatchArrayList> model2 = TemporarySalesBatchTableAdapter.getAllBatchDeliveryData(ItemId, "Y",Transtype);
                                        SalesBatchTableAdapter.insertAllDeliveryBatchData(model2);
                                        if (is_DelPromo.equals("Y"))
                                            FreeGoodTempBatchAdapter.insertAllBatchData(model2);

                                        String huomvalue = etHigherUom.getText().toString();
                                        String luomvalue = etLowerUom.getText().toString();
                                        String huomid = sysHUom;
                                        String luomid = sysLuomId;
                                        Intent intent = new Intent();
                                        intent.putExtra("Huom", huomid);
                                        intent.putExtra("HuomVal", String.valueOf(huomvalue));
                                        intent.putExtra("Luom", luomid);
                                        intent.putExtra("LuomVal", String.valueOf(luomvalue));
                                        //                            intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                        //                            intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
                                        //                            intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                        //                            intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                                        intent.putExtra("Index", String.valueOf(Index));
                                        intent.putExtra("PrdId", ItemId);
                                        intent.putExtra("DelHUomName", HigherUOMname);
                                        intent.putExtra("DelLUomName", LowerUOMname);
                                        intent.putExtra("calType", Transtype);
                                        intent.putExtra("reason", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                                        //intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                        setResult(RESULT_OK, intent);
                                        finish();
                                    } else {
//                            if (spReasonList.get(sp_Reason.getSelectedItemPosition()).getId().equals("0")) {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
//                            } else {
//                                        for (int i = 0; i < batch_list.size(); i++) {
//                                            SalesBatchTableAdapter.update_delTotal_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), reasonList.get(reasonSpinner.getSelectedItemPosition()).getId(), Transtype);
//                                        }
                                        ArrayList<BatchArrayList> model2 = TemporarySalesBatchTableAdapter.getAllBatchDeliveryData(ItemId, "Y",Transtype);
                                        SalesBatchTableAdapter.insertAllDeliveryBatchData(model2);
                                        if (is_DelPromo.equals("Y"))
                                            FreeGoodTempBatchAdapter.insertAllBatchData(model2);

                                        String huomvalue = etHigherUom.getText().toString();
                                        String luomvalue = etLowerUom.getText().toString();
                                        String huomid = sysHUom;
                                        String luomid = sysLuomId;
                                        Intent intent = new Intent();
                                        intent.putExtra("Huom", huomid);
                                        intent.putExtra("HuomVal", String.valueOf(huomvalue));
                                        intent.putExtra("Luom", luomid);
                                        intent.putExtra("LuomVal", String.valueOf(luomvalue));
//                                Intent intent = new Intent();
//                                intent.putExtra("Huom", HigherUOMnameId);
//                                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                                intent.putExtra("Luom", LowerUOMnameId);
//                                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                        //                                intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                        //                                intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
                                        //                                intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                        //                                intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                                        intent.putExtra("Index", String.valueOf(Index));
                                        intent.putExtra("PrdId", ItemId);
                                        intent.putExtra("DelHUomName", HigherUOMname);
                                        intent.putExtra("DelLUomName", LowerUOMname);
                                        intent.putExtra("DelLUomName", LowerUOMname);
                                        intent.putExtra("calType", Transtype);
                                        intent.putExtra("reason", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());

                                        //  intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                        setResult(RESULT_OK, intent);
                                        finish();
                                    }
                                } else {
                                    if (Integer.parseInt(ActualorderedQty) != ((higheruomqty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUPC(ItemId, HigherUOMnameId))) +
                                            (hloweruomqty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUPC(ItemId, LowerUOMnameId))))
                                            && reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0")) {
                                        //   if ( reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0"))
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason_for_partial_delivery),
                                                getResources().getString(R.string.ok), "", "", null);

                                    } else {
                                        if (isPage.equals("Approval")) {
//                                            for (int i = 0; i < batch_list.size(); i++) {
//                                                SalesBatchTableAdapter.update_delTotal_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), reasonList.get(reasonSpinner.getSelectedItemPosition()).getId(), Transtype);
//                                            }
                                            ArrayList<BatchArrayList> model2 = TemporarySalesBatchTableAdapter.getAllBatchDeliveryData(ItemId, "Y",Transtype);
                                            SalesBatchTableAdapter.insertAllDeliveryBatchData(model2);
                                            if (is_DelPromo.equals("Y"))
                                                FreeGoodTempBatchAdapter.insertAllBatchData(model2);

                                            String huomvalue = etHigherUom.getText().toString();
                                            String luomvalue = etLowerUom.getText().toString();
                                            String huomid = sysHUom;
                                            String luomid = sysLuomId;
                                            Intent intent = new Intent();
                                            intent.putExtra("Huom", huomid);
                                            intent.putExtra("HuomVal", String.valueOf(huomvalue));
                                            intent.putExtra("Luom", luomid);
                                            intent.putExtra("LuomVal", String.valueOf(luomvalue));
//                                    Intent intent = new Intent();
//                                    intent.putExtra("Huom", HigherUOMnameId);
//                                    intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                                    intent.putExtra("Luom", LowerUOMnameId);
//                                    intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
//
                                            intent.putExtra("Index", String.valueOf(Index));
                                            intent.putExtra("PrdId", ItemId);
                                            intent.putExtra("DelHUomName", HigherUOMname);
                                            intent.putExtra("DelLUomName", LowerUOMname);
                                            intent.putExtra("calType", Transtype);
                                            intent.putExtra("reason", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                                            //intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                            setResult(RESULT_OK, intent);
                                            finish();

                                        } else {
//                            if (spReasonList.get(sp_Reason.getSelectedItemPosition()).getId().equals("0")) {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
//                            } else {
//                                            for (int i = 0; i < batch_list.size(); i++) {
//                                                SalesBatchTableAdapter.update_delTotal_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), reasonList.get(reasonSpinner.getSelectedItemPosition()).getId(), Transtype);
//                                            }

                                            ArrayList<BatchArrayList> model2 = TemporarySalesBatchTableAdapter.getAllBatchDeliveryData(ItemId, "Y",Transtype);
                                            SalesBatchTableAdapter.insertAllDeliveryBatchData(model2);
                                            if (is_DelPromo.equals("Y"))
                                                FreeGoodTempBatchAdapter.insertAllBatchData(model2);


                                            String huomvalue = etHigherUom.getText().toString();
                                            String luomvalue = etLowerUom.getText().toString();
                                            String huomid = sysHUom;
                                            String luomid = sysLuomId;
                                            Intent intent = new Intent();
                                            intent.putExtra("Huom", huomid);
                                            intent.putExtra("HuomVal", String.valueOf(huomvalue));
                                            intent.putExtra("Luom", luomid);
                                            intent.putExtra("LuomVal", String.valueOf(luomvalue));
//                                    Intent intent = new Intent();
//                                    intent.putExtra("Huom", HigherUOMnameId);
//                                    intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                                    intent.putExtra("Luom", LowerUOMnameId);
//                                    intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                            intent.putExtra("Index", String.valueOf(Index));
                                            intent.putExtra("PrdId", ItemId);
                                            intent.putExtra("DelHUomName", HigherUOMname);
                                            intent.putExtra("DelLUomName", LowerUOMname);
                                            intent.putExtra("calType", Transtype);
                                            intent.putExtra("reason", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());

                                            //  intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                            setResult(RESULT_OK, intent);
                                            finish();


                                        }
                                    }
                                }
                            } else {
                                if (Integer.parseInt(ActualorderedQty) != ((higheruomqty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUPC(ItemId, HigherUOMnameId))) +
                                        (hloweruomqty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUPC(ItemId, LowerUOMnameId))))
                                        && reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0")) {


                                    // if ( (!OrdHQTY.equals(String.valueOf(higheruomqty)) || !OrdLQTY.equals(String.valueOf(hloweruomqty))) && reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0")){

                                    // if ( reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0"))
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason_for_partial_delivery),
                                            getResources().getString(R.string.ok), "", "", null);

                                } else {
//                                    for (int i = 0; i < batch_list.size(); i++) {
//                                        SalesBatchTableAdapter.update_delTotal_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), reasonList.get(reasonSpinner.getSelectedItemPosition()).getId(), Transtype);
//                                    }
                                    ArrayList<BatchArrayList> model2 = TemporarySalesBatchTableAdapter.getAllBatchDeliveryData(ItemId, "Y",Transtype);
                                    SalesBatchTableAdapter.insertAllDeliveryBatchData(model2);
                                    if (is_DelPromo.equals("Y"))
                                        FreeGoodTempBatchAdapter.insertAllBatchData(model2);


                                    String huomvalue = etHigherUom.getText().toString();
                                    String luomvalue = etLowerUom.getText().toString();
                                    String huomid = sysHUom;
                                    String luomid = sysLuomId;
                                    Intent intent = new Intent();
                                    intent.putExtra("Huom", huomid);
                                    intent.putExtra("HuomVal", String.valueOf(huomvalue));
                                    intent.putExtra("Luom", luomid);
                                    intent.putExtra("LuomVal", String.valueOf(luomvalue));

//                            Intent intent = new Intent();
//                            intent.putExtra("Huom", HigherUOMnameId);
//                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                            intent.putExtra("Luom", LowerUOMnameId);
//                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
//                        intent.putExtra("AdjHuom", AdjHigherUOMnameId);
//                        intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
//                        intent.putExtra("AdjLuom", AdjLowerUOMnameId);
//                        intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                                    intent.putExtra("Index", String.valueOf(Index));
                                    intent.putExtra("PrdId", ItemId);
                                    intent.putExtra("DelHUomName", HigherUOMname);
                                    intent.putExtra("DelLUomName", LowerUOMname);
                                    intent.putExtra("calType", Transtype);
                                    intent.putExtra("reason", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                                    setResult(RESULT_OK, intent);
                                    finish();


                                }
                            }
                        } else {
//                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.total_batches_entered_are_not_matching_with_the_sales_quantity_entered_try_entering_proper_values),
//                                    getResources().getString(R.string.ok), "", "", null);
                            BatchAlertShowFragment creditDialog = new BatchAlertShowFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("addedcount", String.valueOf(addedcount));
                            bundle.putString("balancecount", String.valueOf(balancecount));
                            creditDialog.setArguments(bundle);
                            creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                            return;
                        }
                    }


//                }
//                catch (Exception e){
//                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//                }
                }
            });
            ivHigherPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        int batchcount = StockBatchTableAdapter.getBatchCount(ItemId,"Y");

                        if (weighingItem.equals("Y")) {
                            if (etHigherUom.getText().length() > 0) {
                                double val = Double.parseDouble(etHigherUom.getText().toString());
                                if (etLowerUom.getText().length() > 0) {
                                    double pieceVal = Double.parseDouble(etLowerUom.getText().toString());
                                    double vsPieceVal = Double.parseDouble(totalPiece) - (pieceVal * Double.parseDouble(lowerUpc));
                                    if (((Double.parseDouble(String.valueOf(val + 1)) * Double.parseDouble(higherUpc)) <= vsPieceVal)) {
                                        if (val < Double.parseDouble(OrdHQTY)) {
                                            val = val + 1;
                                            etHigherUom.setText(String.valueOf(val));
                                        } else {
                                            // customToastCall("Entered qty is greater than Van Stock!..", false, 0);
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_ordered_qty),
                                                    getResources().getString(R.string.ok), "", "", "");
                                            //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                        }

                                    } else {
                                        // customToastCall("Entered qty is greater than Van Stock!..", false, 0);
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                getResources().getString(R.string.ok), "", "", "");
                                        //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                    }
                                } else {
                                    if (((Double.parseDouble(String.valueOf(val + 1)) * Double.parseDouble(higherUpc)) <= Double.parseDouble(totalPiece))) {
                                        if (val < Double.parseDouble(OrdHQTY)) {
                                            val = val + 1;
                                            etHigherUom.setText(String.valueOf(val));
                                        } else {
                                            // customToastCall("Entered qty is greater than Van Stock!..", false, 0);
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_ordered_qty),
                                                    getResources().getString(R.string.ok), "", "", "");
                                            //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                        }
                                    } else {
                                        //customToastCall("Entered qty is greater than Van Stock!..", false, 0);
                                        //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                getResources().getString(R.string.ok), "", "", "");
                                    }
                                }
                                if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                    handleCsPlusIvClickBatch(etHigherUom.getText().toString(),etLowerUom.getText().toString());

                                updateTotalPiecesDb(etHigherUom.getText().toString(), etLowerUom.getText().toString());

                            } else {
                                if (etLowerUom.getText().length() > 0) {
                                    double pieceVal = Double.parseDouble(etLowerUom.getText().toString());
                                    double vsPieceVal = Double.parseDouble(totalPiece) - (pieceVal * Double.parseDouble(lowerUpc));
                                    if (((Double.parseDouble("1") * Double.parseDouble(higherUpc)) <= vsPieceVal)) {
                                        etHigherUom.setText("1");


                                    } else {
                                        // customToastCall("Entered qty is greater than Van Stock!..", false, 0);
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                getResources().getString(R.string.ok), "", "", "");
                                        //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                    }
                                } else {
                                    etHigherUom.setText("1");
                                    double newVal = Double.parseDouble(etHigherUom.getText().toString());
                                    if (((Double.parseDouble(String.valueOf(newVal)) * Double.parseDouble(higherUpc)) <= Double.parseDouble(totalPiece))) {
//                                newVal = newVal + 1;
//                                holder.etCaseQty.setText(String.valueOf(newVal));

                                    } else {
                                        //customToastCall("Entered qty is greater than Van Stock!..", false, 0);
                                        //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                getResources().getString(R.string.ok), "", "", "");
                                        etHigherUom.setText("");
                                    }
                                }
                                if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                    handleCsPlusIvClickBatch(etHigherUom.getText().toString(),etLowerUom.getText().toString());
                                updateTotalPiecesDb(etHigherUom.getText().toString(), etLowerUom.getText().toString());

                            }
                            updateTotalDecimal();
                        }///
                        else {
                            if (etHigherUom.getText().length() > 0) {
                                int val = Integer.parseInt(etHigherUom.getText().toString());
                                if (etLowerUom.getText().length() > 0) {
                                    int pieceVal = Integer.parseInt(etLowerUom.getText().toString());
                                    int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
                                    if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= vsPieceVal)) {
                                        if (val < Integer.parseInt(OrdHQTY)) {
                                            val = val + 1;
                                            etHigherUom.setText(String.valueOf(val));
                                        } else {
                                            // customToastCall("Entered qty is greater than Van Stock!..", false, 0);
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_ordered_qty),
                                                    getResources().getString(R.string.ok), "", "", "");
                                            //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                        }

                                    } else {
                                        // customToastCall("Entered qty is greater than Van Stock!..", false, 0);
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                getResources().getString(R.string.ok), "", "", "");
                                        //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                    }
                                } else {
                                    if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
                                        if (val < Integer.parseInt(OrdHQTY)) {
                                            val = val + 1;
                                            etHigherUom.setText(String.valueOf(val));
                                        } else {
                                            // customToastCall("Entered qty is greater than Van Stock!..", false, 0);
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_ordered_qty),
                                                    getResources().getString(R.string.ok), "", "", "");
                                            //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                        }
                                    } else {
                                        //customToastCall("Entered qty is greater than Van Stock!..", false, 0);
                                        //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                getResources().getString(R.string.ok), "", "", "");
                                    }
                                }
                                if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                    handleCsPlusIvClickBatch(etHigherUom.getText().toString(),etLowerUom.getText().toString());
                                updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());

                            } else {
                                if (etLowerUom.getText().length() > 0) {
                                    int pieceVal = Integer.parseInt(etLowerUom.getText().toString());
                                    int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
                                    if (((Integer.parseInt("1") * Integer.parseInt(higherUpc)) <= vsPieceVal)) {
                                        etHigherUom.setText("1");


                                    } else {
                                        // customToastCall("Entered qty is greater than Van Stock!..", false, 0);
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                getResources().getString(R.string.ok), "", "", "");
                                        //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                    }
                                } else {
                                    etHigherUom.setText("1");
                                    int newVal = Integer.parseInt(etHigherUom.getText().toString());
                                    if (((Integer.parseInt(String.valueOf(newVal)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
//                                newVal = newVal + 1;
//                                holder.etCaseQty.setText(String.valueOf(newVal));

                                    } else {
                                        //customToastCall("Entered qty is greater than Van Stock!..", false, 0);
                                        //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                getResources().getString(R.string.ok), "", "", "");
                                        etHigherUom.setText("");
                                    }
                                }
                                if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                    handleCsPlusIvClickBatch(etHigherUom.getText().toString(),etLowerUom.getText().toString());
                                updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());

                            }
                            updateTotal();

                        }

                    }
                }
            });
            ivHigherMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        int batchcount = StockBatchTableAdapter.getBatchCount(ItemId,"Y");

                        if (weighingItem.equals("Y")) {
                            if (etHigherUom.getText().length() > 0) {
                                if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                    handleCsMinusIvClickBatchLIFO();
                                double val = Double.parseDouble(etHigherUom.getText().toString());
                                if (val > 0) {
                                    ivHigherMinus.startAnimation(AnimationUtils.loadAnimation(getApplicationContext(), R.anim.anim_item));
//                                    val = val - 1;
                                    val = subtractOne(val);
                                    if (val == 0) {
                                        etHigherUom.setText("");
                                    } else {
                                        etHigherUom.setText(String.valueOf(val));
                                    }
                                }
                                updateTotalPiecesDb(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                            } else {
                                etHigherUom.setText("");
                                updateTotalPiecesDb(etHigherUom.getText().toString(), etLowerUom.getText().toString());

                            }
                        } else {
                            if (etHigherUom.getText().length() > 0) {
                                if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                    handleCsMinusIvClickBatchLIFO();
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
                }
            });

            ivLowerPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        int batchcount = StockBatchTableAdapter.getBatchCount(ItemId,"Y");

                        if (weighingItem.equals("Y")) {
                            if (etLowerUom.getText().length() > 0) {
                                double val = Double.parseDouble(etLowerUom.getText().toString());
                                if (etHigherUom.getText().length() > 0) {
                                    double caseVal = Double.parseDouble(etHigherUom.getText().toString());
                                    double pieceVsTot = Double.parseDouble(totalPiece) - (caseVal * Double.parseDouble(higherUpc));
                                    if (((Double.parseDouble(String.valueOf(val + 1)) * Double.parseDouble(lowerUpc)) <= pieceVsTot)) {
                                        if (val < Double.parseDouble(OrdLQTY)) {
                                            val = val + 1;
                                            etLowerUom.setText(String.valueOf(val));
                                        } else {
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_ordered_qty),
                                                    getResources().getString(R.string.ok), "", "", "");
                                        }


                                    } else {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                getResources().getString(R.string.ok), "", "", "");
                                    }
                                } else {
                                    if ((Double.parseDouble(String.valueOf(val)) < Double.parseDouble(totalPiece))) {
                                        if (val < Double.parseDouble(OrdLQTY)) {
                                            val = val + 1;
                                            etLowerUom.setText(String.valueOf(val));
                                        } else {
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_ordered_qty),
                                                    getResources().getString(R.string.ok), "", "", "");
                                        }

                                    } else {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                getResources().getString(R.string.ok), "", "", "");
                                    }
                                }
                                if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                    handleCsPlusIvClickBatch(etHigherUom.getText().toString(),etLowerUom.getText().toString());
                                updateTotalPiecesDb(etHigherUom.getText().toString(), etLowerUom.getText().toString());

                            } else {
                                if (etHigherUom.getText().length() > 0) {
                                    double caseVal = Double.parseDouble(etHigherUom.getText().toString());
                                    double pieceVsTot = Double.parseDouble(totalPiece) - (caseVal * Double.parseDouble(higherUpc));
                                    if (((Double.parseDouble("1") * Double.parseDouble(lowerUpc)) <= pieceVsTot)) {
                                        etLowerUom.setText(String.valueOf(1));
                                    } else {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                getResources().getString(R.string.ok), "", "", "");
                                        //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                    }
                                } else {

                                    etLowerUom.setText(String.valueOf(1));
                                    double newPieceVal = Double.parseDouble(etLowerUom.getText().toString());
                                    if (((Double.parseDouble(String.valueOf(newPieceVal)) * Double.parseDouble(lowerUpc)) <= Double.parseDouble(totalPiece))) {

                                    } else {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                getResources().getString(R.string.ok), "", "", "");
                                        // Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                        etLowerUom.setText("");
                                    }
                                }
                                if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                    handleCsPlusIvClickBatch(etHigherUom.getText().toString(),etLowerUom.getText().toString());
                                updateTotalPiecesDb(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                            }
                            updateTotalDecimal();
                        }//
                        else {
                            if (etLowerUom.getText().length() > 0) {
                                int val = Integer.parseInt(etLowerUom.getText().toString());
                                if (etHigherUom.getText().length() > 0) {
                                    int caseVal = Integer.parseInt(etHigherUom.getText().toString());
                                    int pieceVsTot = Integer.parseInt(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
                                    if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(lowerUpc)) <= pieceVsTot)) {
                                        if (val < Integer.parseInt(OrdLQTY)) {
                                            val = val + 1;
                                            etLowerUom.setText(String.valueOf(val));
                                        } else {
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_ordered_qty),
                                                    getResources().getString(R.string.ok), "", "", "");
                                        }


                                    } else {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                getResources().getString(R.string.ok), "", "", "");
                                    }
                                } else {
                                    if ((Integer.parseInt(String.valueOf(val)) < Integer.parseInt(totalPiece))) {
                                        if (val < Integer.parseInt(OrdLQTY)) {
                                            val = val + 1;
                                            etLowerUom.setText(String.valueOf(val));
                                        } else {
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_ordered_qty),
                                                    getResources().getString(R.string.ok), "", "", "");
                                        }

                                    } else {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                getResources().getString(R.string.ok), "", "", "");
                                    }
                                }
                                if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                    handleCsPlusIvClickBatch(etHigherUom.getText().toString(),etLowerUom.getText().toString());
                                updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());

                            } else {
                                if (etHigherUom.getText().length() > 0) {
                                    int caseVal = Integer.parseInt(etHigherUom.getText().toString());
                                    int pieceVsTot = Integer.parseInt(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
                                    if (((Integer.parseInt("1") * Integer.parseInt(lowerUpc)) <= pieceVsTot)) {
                                        etLowerUom.setText(String.valueOf(1));
                                    } else {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                getResources().getString(R.string.ok), "", "", "");
                                        //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                    }
                                } else {

                                    etLowerUom.setText(String.valueOf(1));
                                    int newPieceVal = Integer.parseInt(etLowerUom.getText().toString());
                                    if (((Integer.parseInt(String.valueOf(newPieceVal)) * Integer.parseInt(lowerUpc)) <= Integer.parseInt(totalPiece))) {

                                    } else {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                getResources().getString(R.string.ok), "", "", "");
                                        // Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                        etLowerUom.setText("");
                                    }
                                }
                                if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                    handleCsPlusIvClickBatch(etHigherUom.getText().toString(),etLowerUom.getText().toString());
                                updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                            }
                            updateTotal();

                        }
                    }
                }
            });

            ivLowerMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        int batchcount = StockBatchTableAdapter.getBatchCount(ItemId,"Y");

                        if (weighingItem.equals("Y")) {
                            if (etLowerUom.getText().length() > 0) {
                                if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                    handlePcMinusIvClickBatchLIFO();
                                double val = Double.parseDouble(etLowerUom.getText().toString());
                                if (val > 0) {
//                                    val = val - 1;
                                    val = subtractOne(val);

                                    if (val == 0) {
                                        etLowerUom.setText("");
                                    } else {
                                        etLowerUom.setText(String.valueOf(val));
                                    }

                                }
                                updateTotalPiecesDb(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                            } else {
                                etLowerUom.setText("");
                                updateTotalPiecesDb(etHigherUom.getText().toString(), etLowerUom.getText().toString());

                            }
                            updateTotalDecimal();
                        }///
                        else {
                            if (etLowerUom.getText().length() > 0) {
                                if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                    handlePcMinusIvClickBatchLIFO();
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
                            updateTotal();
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
                    etHigherUom.removeTextChangedListener(this); // prevent recursion

                    int batchcount = StockBatchTableAdapter.getBatchCount(ItemId,"Y");


                    String highText = etHigherUom.getText().toString();
                    String lowText = etLowerUom.getText().toString();

                    if (weighingItem.equals("Y")) {

                        // Allow "." as first character
                        if (highText.equals("-")) {
                            etHigherUom.setText("");
                            etHigherUom.addTextChangedListener(this);
                            return;
                        }

// If starts with ".", prefix 0
                        if (highText.startsWith(".")) {
                            etHigherUom.setText("0" + highText);
                            etHigherUom.setSelection(etHigherUom.getText().length());
                            etHigherUom.addTextChangedListener(this);
                            return;
                        }

                        if (!highText.isEmpty()) {
                            double highQty = Double.parseDouble(highText);
                            double highUpcVal = Double.parseDouble(higherUpc);
                            double vanStock = Double.parseDouble(totalPiece);
                            double ordQtyLimit = Double.parseDouble(OrdHQTY);

                            // Ordered qty check
                            if (highQty > ordQtyLimit) {
                                showAlertDialog(getResources().getString(R.string.alert),
                                        getResources().getString(R.string.entered_qty_is_greater_than_ordered_qty),
                                        getResources().getString(R.string.ok), "", "", "");
                                etHigherUom.setText("");
                                etHigherUom.addTextChangedListener(this);
                                return;
                            }

                            // Van stock check
                            double usedPieces = (!lowText.isEmpty()) ? Double.parseDouble(lowText) * Double.parseDouble(lowerUpc) : 0;
                            double totalUsed = highQty * highUpcVal + usedPieces;

                            if (totalUsed > vanStock) {
                                showAlertDialog(getResources().getString(R.string.alert),
                                        getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                        getResources().getString(R.string.ok), "", "", "");
                                etHigherUom.setText("");
                                etHigherUom.addTextChangedListener(this);
                                return;
                            }
                        }
                        if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                            allocateBatchForTyping(etHigherUom.getText().toString(),etLowerUom.getText().toString());
                        updateTotalPiecesDb(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                        etHigherUom.addTextChangedListener(this);
                        updateTotalDecimal();
                    }//
                    else {
                        if (!highText.isEmpty()) {
                            if (highText.contains(".")) {
                                Toast.makeText(getApplicationContext(), getResources().getString(R.string.decimals_not_allowed), Toast.LENGTH_SHORT).show();

                                etHigherUom.setText("");
                                etHigherUom.addTextChangedListener(this);
                                return;
                            }
                            int highQty = Integer.parseInt(highText);
                            int highUpcVal = Integer.parseInt(higherUpc);
                            int vanStock = Integer.parseInt(totalPiece);
                            int ordQtyLimit = Integer.parseInt(OrdHQTY);

                            // Ordered qty check
                            if (highQty > ordQtyLimit) {
                                showAlertDialog(getResources().getString(R.string.alert),
                                        getResources().getString(R.string.entered_qty_is_greater_than_ordered_qty),
                                        getResources().getString(R.string.ok), "", "", "");
                                etHigherUom.setText("");
                                etHigherUom.addTextChangedListener(this);
                                return;
                            }

                            // Van stock check
                            int usedPieces = (!lowText.isEmpty()) ? Integer.parseInt(lowText) * Integer.parseInt(lowerUpc) : 0;
                            int totalUsed = highQty * highUpcVal + usedPieces;

                            if (totalUsed > vanStock) {
                                showAlertDialog(getResources().getString(R.string.alert),
                                        getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                        getResources().getString(R.string.ok), "", "", "");
                                etHigherUom.setText("");
                                etHigherUom.addTextChangedListener(this);
                                return;
                            }
                        }
                        if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                            allocateBatchForTyping(etHigherUom.getText().toString(),etLowerUom.getText().toString());
                        updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                        etHigherUom.addTextChangedListener(this);
                        updateTotal();
                    }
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
                    try {

                        etLowerUom.removeTextChangedListener(this); // prevent recursion

                        int batchcount = StockBatchTableAdapter.getBatchCount(ItemId,"Y");


                        String lowText = etLowerUom.getText().toString();
                        String highText = etHigherUom.getText().toString();

                        if (weighingItem.equals("Y")) {

                            // Allow "." as first character
                            if (lowText.equals("-")) {
                                etLowerUom.setText("");
                                etLowerUom.addTextChangedListener(this);
                                return;
                            }

                            // If starts with ".", prefix 0
                            if (lowText.startsWith(".")) {
                                etLowerUom.setText("0" + lowText);
                                etLowerUom.setSelection(etLowerUom.getText().length());
                                etLowerUom.addTextChangedListener(this);
                                return;
                            }


                            if (!lowText.isEmpty()) {
                                double lowQty = Double.parseDouble(lowText);
                                double lowerUpcVal = Double.parseDouble(lowerUpc);
                                double vanStock = Double.parseDouble(totalPiece);
                                double ordQtyLimit = Double.parseDouble(OrdLQTY);

                                // Ordered qty check
                                if (lowQty > ordQtyLimit) {
                                    showAlertDialog(getResources().getString(R.string.alert),
                                            getResources().getString(R.string.entered_qty_is_greater_than_ordered_qty),
                                            getResources().getString(R.string.ok), "", "", "");
                                    etLowerUom.setText("");
                                    etLowerUom.addTextChangedListener(this);
                                    return;
                                }

                                // Van stock check
                                double usedPieces = (!highText.isEmpty()) ? Double.parseDouble(highText) * Double.parseDouble(higherUpc) : 0;
                                double totalUsed = lowQty * lowerUpcVal + usedPieces;

                                if (totalUsed > vanStock) {
                                    showAlertDialog(getResources().getString(R.string.alert),
                                            getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                            getResources().getString(R.string.ok), "", "", "");
                                    etLowerUom.setText("");
                                    etLowerUom.addTextChangedListener(this);
                                    return;
                                }
                            }
                            if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                allocateBatchForTyping(etHigherUom.getText().toString(),etLowerUom.getText().toString());
                            updateTotalPiecesDb(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                            updateTotalDecimal();
                        }//
                        else {
                            if (!lowText.isEmpty()) {
                                if (lowText.contains(".")) {
                                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.decimals_not_allowed), Toast.LENGTH_SHORT).show();

                                    etLowerUom.setText("");
                                    etLowerUom.addTextChangedListener(this);
                                    return;
                                }
                                int lowQty = Integer.parseInt(lowText);
                                int lowerUpcVal = Integer.parseInt(lowerUpc);
                                int vanStock = Integer.parseInt(totalPiece);
                                int ordQtyLimit = Integer.parseInt(OrdLQTY);

                                // Ordered qty check
                                if (lowQty > ordQtyLimit) {
                                    showAlertDialog(getResources().getString(R.string.alert),
                                            getResources().getString(R.string.entered_qty_is_greater_than_ordered_qty),
                                            getResources().getString(R.string.ok), "", "", "");
                                    etLowerUom.setText("");
                                    etLowerUom.addTextChangedListener(this);
                                    return;
                                }

                                // Van stock check
                                int usedPieces = (!highText.isEmpty()) ? Integer.parseInt(highText) * Integer.parseInt(higherUpc) : 0;
                                int totalUsed = lowQty * lowerUpcVal + usedPieces;

                                if (totalUsed > vanStock) {
                                    showAlertDialog(getResources().getString(R.string.alert),
                                            getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                            getResources().getString(R.string.ok), "", "", "");
                                    etLowerUom.setText("");
                                    etLowerUom.addTextChangedListener(this);
                                    return;
                                }
                            }
                            if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                allocateBatchForTyping(etHigherUom.getText().toString(),etLowerUom.getText().toString());
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                            updateTotal();
                        }
                        etLowerUom.addTextChangedListener(this);
                    }
                    catch (Exception ex) {
                        StackTraceElement element = ex.getStackTrace()[0];
                        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                        String fullMessage = String.valueOf(ex) + "\n" + location;
                        showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
        if (totalQty == totalCount) {
            return true;
        } else {
            return false;
        }

    }
    public Boolean getTotalCountDb() {
        double totalQty = 0.0;
        try {
            for (int i = 0; i < batch_list.size(); i++) {
                totalQty = totalQty + Double.parseDouble(batch_list.get(i).getLiQty());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        if (totalQty == totalCountdb) {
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


    private void getItemData() {

        try {
            batch_list.clear();
            ArrayList<BatchArrayList> model = TemporarySalesBatchTableAdapter.getAllBatchDeliveryData(ItemId, "Y", Transtype);
            if (model.size() > 0) {
                for (int i = 0; i < model.size(); i++) {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(model.get(i).getBatch_Code());
                    data.setBatch_Date(model.get(i).getBatch_Date());
                    data.setBatchUomId(model.get(i).getBatch_Uom());
                    data.setDspSerialId(model.get(i).getDspSerialId());
                    data.setWeighingItem(model.get(i).getWeighingItem());
                    data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
                    if (model.get(i).getBatch_Uom().equals("")) {
                        data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
                    } else {
                        data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                    }
                    data.setWeighingItem(model.get(i).getWeighingItem());
                    if (weighingItem.equals("Y")) {
                        double liQty = 0.0;
                        if (Transtype.equals("FG")) {
                            liQty = Double.parseDouble(TemporarySalesBatchTableAdapter.getDelLiQty(model.get(i).getBatch_Code(), ItemId, model.get(i).getDspSerialId(), "SL", "SL"));
                        } else {
                            liQty = Double.parseDouble(TemporarySalesBatchTableAdapter.getDelLiQty(model.get(i).getBatch_Code(), ItemId, model.get(i).getDspSerialId(), "SL", "FG"));
                        }

                        double SysQty = Double.parseDouble(StockBatchTableAdapter.getBatchQtyForSales(ItemId, model.get(i).getBatch_Code(), model.get(i).getDspSerialId()));
                        double stockQty = SysQty - liQty;
                        if (liQty > 0)
                            data.setSysQty(String.valueOf(stockQty));
                        else
                            data.setSysQty(model.get(i).getSysQty());
                    } else {
                        int liQty = 0;
                        if (Transtype.equals("FG")) {
                            liQty = Integer.parseInt(TemporarySalesBatchTableAdapter.getDelLiQty(model.get(i).getBatch_Code(), ItemId, model.get(i).getDspSerialId(), "SL", "SL"));
                        } else {
                            liQty = Integer.parseInt(TemporarySalesBatchTableAdapter.getDelLiQty(model.get(i).getBatch_Code(), ItemId, model.get(i).getDspSerialId(), "SL", "FG"));
                        }

                        int SysQty = Integer.parseInt(StockBatchTableAdapter.getBatchQtyForSales(ItemId, model.get(i).getBatch_Code(), model.get(i).getDspSerialId()));
                        int stockQty = SysQty - liQty;
                        if (liQty > 0)
                            data.setSysQty(String.valueOf(stockQty));
                        else
                            data.setSysQty(model.get(i).getSysQty());
                    }
                    data.setAdjQty("0");
                    data.setDelType(Transtype);
                    if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && (String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0")))
                        data.setLiQty("0");
                    else
                        data.setLiQty(model.get(i).getLiQty());
                    if (!model.get(i).getSysQty().equals("0"))
                        batch_list.add(data); //saving data into arraylist
                }
                deliveryEditAdapter.notifyDataSetChanged();
            } else {
                ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(ItemId, "Y");
                for (int j = 0; j < modelBatch.size(); j++) {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(modelBatch.get(j).getBatch_Code());
                    data.setBatch_Date(modelBatch.get(j).getBatch_Date());
                    data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
                    data.setWeighingItem(modelBatch.get(j).getWeighingItem());

                    if (modelBatch.get(j).getBatch_Uom().equals("")) {
                        data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
                    } else {
                        data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(modelBatch.get(j).getBatch_Uom()));
                    }
                    data.setBatchUomId(modelBatch.get(j).getBatch_Uom());

                    if (weighingItem.equals("Y")) {
                        double liQty = 0.0;
                        if (Transtype.equals("FG")) {
                            liQty = Double.parseDouble(TemporarySalesBatchTableAdapter.getDelLiQty(modelBatch.get(j).getBatch_Code(), ItemId, modelBatch.get(j).getDspSerialId(), "SL", "SL"));
                        } else {
                            liQty = Double.parseDouble(TemporarySalesBatchTableAdapter.getDelLiQty(modelBatch.get(j).getBatch_Code(), ItemId, modelBatch.get(j).getDspSerialId(), "SL", "FG"));
                        }
                        double stkSysQty = Double.parseDouble(modelBatch.get(j).getLiQty());
                        double stockQty = stkSysQty - liQty;

                        if (liQty > 0)
                            data.setSysQty(String.valueOf(stockQty));
                        else
                            data.setSysQty(modelBatch.get(j).getLiQty());
                    } else {
                        int liQty = 0;
                        if (Transtype.equals("FG")) {
                            liQty = Integer.parseInt(TemporarySalesBatchTableAdapter.getDelLiQty(modelBatch.get(j).getBatch_Code(), ItemId, modelBatch.get(j).getDspSerialId(), "SL", "SL"));
                        } else {
                            liQty = Integer.parseInt(TemporarySalesBatchTableAdapter.getDelLiQty(modelBatch.get(j).getBatch_Code(), ItemId, modelBatch.get(j).getDspSerialId(), "SL", "FG"));
                        }
                        int stkSysQty = Integer.parseInt(modelBatch.get(j).getLiQty());
                        int stockQty = stkSysQty - liQty;

                        if (liQty > 0)
                            data.setSysQty(String.valueOf(stockQty));
                        else
                            data.setSysQty(modelBatch.get(j).getLiQty());
                    }
                    data.setAdjQty("0");
                    data.setLiQty("0");
                    data.setDspSerialId(modelBatch.get(j).getDspSerialId());
                    data.setDspDetailId(modelBatch.get(j).getDspDetailId());
                    data.setItemId(ItemId);
                    data.setTransType(Trans_type);
                    data.setDelType(Transtype);
                    data.setWeighingItem(weighingItem);
                    data.setSpec("Y");
                    if (!modelBatch.get(j).getLiQty().equals("0"))
                        batch_list.add(data); //saving data into arraylist

                }
                SalesBatchTableAdapter.insertAllDeliveryBatchData(batch_list);
                TemporarySalesBatchTableAdapter.insertAllBatchDataDl(batch_list);
                deliveryEditAdapter.notifyDataSetChanged();
            }

            if (weighingItem.equals("Y"))
                updateTotalDecimal();
            else
                updateTotal();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void initItemsRecylerView(String totalQty) {
        try {
            if (weighingItem.equals("Y")) {
                double hQty, lQty;
                if (etHigherUom.getText().toString().equals("")) {
                    hQty = 0.0;
                } else {
                    hQty = Double.parseDouble(etHigherUom.getText().toString());
                }
                if (etLowerUom.getText().toString().equals("")) {
                    lQty = 0;
                } else {
                    lQty = Double.parseDouble(etLowerUom.getText().toString());
                }
                if (hQty > 0 || lQty > 0) {
                    qtyAddedStatus = "Y";
                } else {
                    qtyAddedStatus = "N";
                    TemporarySalesBatchTableAdapter.deleteDetail();
                }
            } else {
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
                    TemporarySalesBatchTableAdapter.deleteDetail();
                }
            }
            rvItems = findViewById(R.id.rv_items);
            setCustomerLayoutManager();
            deliveryEditAdapter = new DeliveryBatchAdapter(this, batch_list, weighingItem, isPage, qtyAddedStatus, totalQty,ItemId);
            rvItems.setAdapter(deliveryEditAdapter);

            getItemData();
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

            String reqQty = etHigherUom.getText().toString();
            String reqLowerQty = etLowerUom.getText().toString();
            int total = 0;
            int adjTotal = 0;
            int picQty = 0, picLowerQty = 0;
            int picQtyAdj = 0, picLowerQtyAdj = 0;
            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Integer.parseInt(batch_list.get(i).getLiQty());
                adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
                batch_list.get(i).getLiQty();
                balancecount = totalCount - total;
                addedcount = total;
                if (adjTotal > 0) {
                    sp_Reason.setEnabled(true);
                    sp_Reason.setAlpha(1f);
                } else {
                    sp_Reason.setEnabled(false);
                    sp_Reason.setAlpha(0.5f);
                }
            }
            tvHigherDelQty.setText(String.valueOf(total));

            String lUom, hUom;
            if (reqQty.equals("0")) {
                hUom = "0";
            } else {
                hUom = sysHUom;
            }
            if (reqLowerQty.equals("0")) {
                lUom = "0";
            } else {
                lUom = sysLuomId;
            }

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();

            if (reqQty.equals("0")) {
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));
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
            } else {
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, hUom));


                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));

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
            tvBalaceQtyToAdd.setText(getResources().getString(R.string.balnce_qty_to_added) + " " + String.valueOf(balancecount));
//            tvBalaceQtyToAdd.setText(getResources().getString(R.string.balnce_qty_to_added) + " " + String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",balancecount));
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

            String reqQty = etHigherUom.getText().toString();
            String reqLowerQty = etLowerUom.getText().toString();
            double total = 0;
            double adjTotal = 0;

            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Double.parseDouble(batch_list.get(i).getLiQty());
                adjTotal = adjTotal + Double.parseDouble(batch_list.get(i).getAdjQty());
                batch_list.get(i).getLiQty();
                balanceCountdb = totalCountdb - total;
                addedcountdb = total;
                if (adjTotal > 0) {
                    sp_Reason.setEnabled(true);
                    sp_Reason.setAlpha(1f);
                } else {
                    sp_Reason.setEnabled(false);
                    sp_Reason.setAlpha(0.5f);
                }
            }
            tvHigherDelQty.setText(String.valueOf(total));

            String lUom, hUom;
            if (reqQty.equals("0")) {
                hUom = "0";
            } else {
                hUom = sysHUom;
            }
            if (reqLowerQty.equals("0")) {
                lUom = "0";
            } else {
                lUom = sysLuomId;
            }

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();

            if (reqQty.equals("0")) {
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));
                String[] returnArrayL = getLQtyDistributionDb(uomList, String.valueOf(total));
                hloweruomqtydb = Double.parseDouble(returnArrayL[1]);
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);

                String[] returnArrayLAdj = getLQtyDistributionDb(uomList, String.valueOf(adjTotal));
                AdjhloweruomqtyDb = Double.parseDouble(returnArrayLAdj[1]);
                AdjLowerUOMnameId = (returnArrayLAdj[0]);
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
            } else {
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, hUom));


                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));

                uomList.addAll(uomList1);

                String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(total));
                higheruomqtydb = Double.parseDouble(returnArrayH[1]);
                HigherUOMnameId = (returnArrayH[0]);
                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);

                String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                hloweruomqtydb = Double.parseDouble(returnArrayL[1]);
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);


                String[] returnArrayHAdj = getQtyDistributionDb(uomList, String.valueOf(adjTotal));
                AdjhigheruomqtyDb = Double.parseDouble(returnArrayHAdj[1]);
                AdjHigherUOMnameId = (returnArrayHAdj[0]);
                AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);

                String[] returnArrayLAdj = getLQtyDistributionDb(uomList, returnArrayHAdj[2]);
                AdjhloweruomqtyDb = Double.parseDouble(returnArrayLAdj[1]);
                AdjLowerUOMnameId = (returnArrayLAdj[0]);
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
            }

            if (higheruomqtydb == 0) {
                tvHDelUom.setVisibility(View.GONE);
                tvHigherDelQty.setVisibility(View.GONE);
            } else {
                tvHDelUom.setVisibility(View.VISIBLE);
                tvHigherDelQty.setVisibility(View.VISIBLE);
                tvHDelUom.setText(HigherUOMname + " : ");
                tvHigherDelQty.setText(String.valueOf(higheruomqtydb));
            }
            if (hloweruomqty == 0) {
                tvLDelUom.setVisibility(View.GONE);
                tvLDelUomVal.setVisibility(View.GONE);
            } else {
                tvLDelUom.setVisibility(View.VISIBLE);
                tvLDelUomVal.setVisibility(View.VISIBLE);
                tvLDelUom.setText(LowerUOMname + " : ");
                tvLDelUomVal.setText(String.valueOf(hloweruomqtydb));
            }
//            tvBalaceQtyToAdd.setText(getResources().getString(R.string.balnce_qty_to_added) + " " + String.valueOf(balanceCountdb));
            tvBalaceQtyToAdd.setText(getResources().getString(R.string.balnce_qty_to_added) + " " + String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",balanceCountdb));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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

        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private double subtractOne(double value) {
        return BigDecimal.valueOf(value)
                .subtract(BigDecimal.ONE)
                .setScale(Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()), RoundingMode.HALF_UP) // use your decimal count
                .doubleValue();
    }

private double getSafeDouble(EditText editText) {
    if (editText == null) return 0.0;

    String value = editText.getText() != null ? editText.getText().toString().trim() : "";

    if (value.isEmpty() || value.equals(".")) {
        return 0.0;
    }

    try {
        return Double.parseDouble(value);
    } catch (NumberFormatException e) {
        return 0.0;
    }
}

}