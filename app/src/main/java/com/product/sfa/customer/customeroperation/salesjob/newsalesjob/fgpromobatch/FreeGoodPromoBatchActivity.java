package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.fgpromobatch;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchTotalInvoice;
//import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchAdapter;
//import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.TemporarySalesBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.promotion.promotionreview.PromotionReviewAdapter;
import com.product.sfa.promotion.promotionreview.PromotionReviewDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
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

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class FreeGoodPromoBatchActivity extends AppCompact implements BatchTotal, CustomAlertDialogOld.OnAlertButtonClickListeners  {

    View inventView;
    RelativeLayout rl1;
    ImageView ivBack,ivSearch, ivClear, ivFilter,ivHigherPlus,ivHigherMinus,ivLowerPlus,ivLowerMinus;
    EditText etSearch,etHigherUom,etLowerUom;
    TextView tvTitle,tvNodata,tvHigherDelQty,tvhigherSysQty,tvLowerSysQty,tvHigherSysQtyUom,tvLowerSysQtyUom,tvTotalCount;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private FGPromoBatchAdapter deliveryEditAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHDelUom,tvLDelUom,tvLDelUomVal,tvItemDesc,tvHigherUom,tvLowerUom,tvTotalCaseQty,tvTotalPieceQty;
    String ItemCode,ItemName,Type,Location,ItemId,isPage,ItemDesc,qtyAddedStatus="",prmId;
    String Index,status;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem,sysHUom,sysHUomName,sysHQty,sysLUom,sysLuomId,sysLQty,approvalStatus,position;
    String LowerUOMname =" ",LowerUOMnameId =" ",lineNumber,lowerUpc,higherUpc,prm_eligibility="";
    int higheruomqty;
    int hloweruomqty;
    double higheruomqtyDb;
    double hloweruomqtyDb;
    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,reasonId="";
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ",totalPiece;
    int Adjhigheruomqty;
    int Adjhloweruomqty ;
    double AdjhigheruomqtyDb;
    double AdjhloweruomqtyDb;
    Spinner sp_Reason;
    ArrayList<SpinnerDataModel> spReasonList = new ArrayList<>();
    SpinnerAdapter spReasonAdapter;
    RecyclerView rvItems;
    int totalCount=0;
    double totalCountDb=0.0;
    String prm_eligibilityVal= "";
    RelativeLayout rlLowerUom,rlHigherUom,rlLowerSection;
    Spinner spHigherUom,spLowerUom;
    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spLUomList = new ArrayList<>();
    SpinnerAdapterUOM spHUomAdapter;
    SpinnerAdapterUOM spLUomAdapter;
    boolean hUomFlag = false,lUomFlag=false;
    private boolean isLowerUomSpinnerTouched = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        try{

            FreeGoodTempBatchAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            FOCTempBatchTableAdapter.init(this);
            FreeGoodTempPromoTableAdapter.init(this);
            TemporarySalesBatchTableAdapter.init(this);
            SalesBatchTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_free_good_promo_batch);
            getIntentValues();
            cast();
//        initValuesToViews();

//        if(weighingItem.equals("Y")){
//            initItemsRecylerViewDb(0);
//        }
//        else {
//            initItemsRecylerView(0);
//        }
//        setSpinnerReason();
//        listner();

            TemporarySalesBatchTableAdapter.deleteDetail();




//            int batchcount = FreeGoodTempPromoTableAdapter.getBatchCount(ItemId);
//            if(batchcount > 0) {
//                ArrayList<BatchArrayList> model1 = FreeGoodTempPromoTableAdapter.getAllBatchData(ItemId);
//
//                TemporarySalesBatchTableAdapter.insertAllBatchData(model1);
//            }

            int batchcount = FreeGoodTempPromoTableAdapter.getBatchCountNew(ItemId,prmId);
            int batchcountPromo = FreeGoodTempBatchAdapter.getBatchCountNew(ItemId,prmId);
            if(batchcount > 0) {
                ArrayList<BatchArrayList> model1 = FreeGoodTempPromoTableAdapter.getAllBatchDataNew(ItemId,prmId);

                TemporarySalesBatchTableAdapter.insertAllBatchData(model1);
            }
            else if(batchcountPromo > 0){
                int promoBatchDelete = 0;
                ArrayList<BatchArrayList> model1 = FreeGoodTempBatchAdapter.getAllBatchDataNew(ItemId,prmId);
                promoBatchDelete = FreeGoodTempPromoTableAdapter.deleteBatchRecord(ItemId);
                if(promoBatchDelete > 0){
                    FreeGoodTempPromoTableAdapter.insertAllBatchDataPromo(model1,prmId);
                }

                int batchcount1 = FreeGoodTempPromoTableAdapter.getBatchCountNew(ItemId,prmId);
                if(batchcount1 > 0) {
                    ArrayList<BatchArrayList> model2 = FreeGoodTempPromoTableAdapter.getAllBatchDataNew(ItemId,prmId);

                    TemporarySalesBatchTableAdapter.insertAllBatchData(model2);
                }
            }



            initValuesToViews();
            initItemsRecylerView(totalCount);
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
            position = getIntent().getStringExtra("position");
            ItemName = getIntent().getStringExtra("ItemName");
            Type = getIntent().getStringExtra("Type");
            ItemId = getIntent().getStringExtra("ItemId");
            Index = (getIntent().getStringExtra("Index"));
            dspId = (getIntent().getStringExtra("dspId"));
            weighingItem = (getIntent().getStringExtra("weighingItem"));
            sysHQty = (getIntent().getStringExtra("sysHQty"));
            sysHUomName = (getIntent().getStringExtra("sysHuomName"));
            sysHUom = (getIntent().getStringExtra("sysHuomId"));
            sysLUom = (getIntent().getStringExtra("sysLuomId"));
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
            prm_eligibility = (getIntent().getStringExtra("prm_eligibility"));
            prmId = (getIntent().getStringExtra("prmId"));


            if(prm_eligibility==null){
                prm_eligibility = "";
            }

        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onResume() {
        super.onResume();
        getItemData();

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
            spHigherUom = findViewById(R.id.sp_higher_uom);
            spLowerUom = findViewById(R.id.sp_lower_uom);
            spHUomList = new ArrayList<>();
            spLUomList = new ArrayList<>();
            rlLowerUom = findViewById(R.id.cv_dz_spinner_return_activity);
            rlHigherUom = findViewById(R.id.cv_cs_spinner);
            rlLowerSection = findViewById(R.id.ll_return_qty2);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void initValuesToViews(){
        try {
            tvTitle.setText(R.string.Freegood_Item_Detail);
            tvItemName.setText(ItemName);
            tvItemCode.setText(ItemCode);
            tvHigherUom.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom));
            tvLowerUom.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId));
            weighingItem=RouteItemsTableAdapter.getWeighingItem(ItemId);
            if (weighingItem.equals("Y")) {
                etHigherUom.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                etLowerUom.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            } else {
                etHigherUom.setInputType(InputType.TYPE_CLASS_NUMBER);
                etLowerUom.setInputType(InputType.TYPE_CLASS_NUMBER);
            }
            uomList.clear();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemId));
            setHigherUomSpinner();
//        if(weighingItem.equals("Y")) {
//            if (Double.parseDouble(sysHQty) > 0) {
//                etHigherUom.setText(sysHQty);
//            }
//            if (Double.parseDouble(sysLQty) > 0) {
//                etLowerUom.setText(sysLQty);
//            }
//            updateTotalPiecesDb(etHigherUom.getText().toString(),etLowerUom.getText().toString());
//
//        }
//        else{
            if (Integer.parseInt(sysHQty) > 0) {
                etHigherUom.setText(sysHQty);
            }
            if (Integer.parseInt(sysLQty) > 0) {
                etLowerUom.setText(sysLQty);
            }
            updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
//        }




            if (isPage.equals("Approval")) {
                sp_Reason.setEnabled(false);
                sp_Reason.setAlpha(0.5f);
            }
//        int batchcount = StockBatchTableAdapter.getBatchCount(ItemId,"Y");
//        if(LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)){
//            ivHigherMinus.setEnabled(true);
//            ivHigherMinus.setAlpha(1.0f);
//            ivHigherPlus.setEnabled(true);
//            ivHigherPlus.setAlpha(1.0f);
//            ivLowerMinus.setEnabled(true);
//            ivLowerMinus.setAlpha(1.0f);
//            ivLowerPlus.setEnabled(true);
//            ivLowerPlus.setAlpha(1.0f);
//            etHigherUom.setEnabled(true);
//            etHigherUom.setAlpha(1.0f);
//            etLowerUom.setEnabled(true);
//            etLowerUom.setAlpha(1.0f);
//            btDone.setEnabled(true);
//            btDone.setAlpha(1.0f);
//        }else {
//            if(LoginSharedPref.getRotBatchautoallocationedit().equals("N")){
//                ivHigherMinus.setEnabled(false);
//                ivHigherMinus.setAlpha(0.5f);
//                ivHigherPlus.setEnabled(false);
//                ivHigherPlus.setAlpha(0.5f);
//                ivLowerMinus.setEnabled(false);
//                ivLowerMinus.setAlpha(0.5f);
//                ivLowerPlus.setEnabled(false);
//                ivLowerPlus.setAlpha(0.5f);
//                etHigherUom.setEnabled(false);
//                etHigherUom.setAlpha(0.5f);
//                etLowerUom.setEnabled(false);
//                etLowerUom.setAlpha(0.5f);
//                btDone.setEnabled(false);
//                btDone.setAlpha(0.5f);
//            }else {
//                ivHigherMinus.setEnabled(true);
//                ivHigherMinus.setAlpha(1.0f);
//                ivHigherPlus.setEnabled(true);
//                ivHigherPlus.setAlpha(1.0f);
//                ivLowerPlus.setEnabled(true);
//                ivLowerPlus.setAlpha(1.0f);
//                ivLowerMinus.setEnabled(true);
//                ivLowerMinus.setAlpha(1.0f);
//                etHigherUom.setEnabled(true);
//                etHigherUom.setAlpha(1.0f);
//                etLowerUom.setEnabled(true);
//                etLowerUom.setAlpha(1.0f);
//                btDone.setEnabled(true);
//                btDone.setAlpha(1.0f);
//            }
//        }


            boolean isMultiUomEnabled = LoginSharedPref.getRotEnableMultipleUom().equals("Y");

            spHigherUom.setEnabled(isMultiUomEnabled);
            spHigherUom.setClickable(isMultiUomEnabled);
            spHigherUom.setFocusable(isMultiUomEnabled);
            spHigherUom.setOnTouchListener(isMultiUomEnabled ? null : (v, event) -> true);
            spHigherUom.setAlpha(isMultiUomEnabled ? 1f : 0.5f);

            spLowerUom.setEnabled(isMultiUomEnabled);
            spLowerUom.setClickable(isMultiUomEnabled);
            spLowerUom.setFocusable(isMultiUomEnabled);
            spLowerUom.setOnTouchListener(isMultiUomEnabled ? null : (v, event) -> true);
            spLowerUom.setAlpha(isMultiUomEnabled ? 1f : 0.5f);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void setHigherUomSpinner() {

        // 1. Build Higher UOM list
        spHUomList.clear();
        spHUomList.addAll(uomList);

        int higherPos = -1;
        for (int i = 0; i < uomList.size(); i++) {
            if (sysHUom.equals(uomList.get(i).getUomID())) {
                higherPos = i;
                break;
            }
        }

        // If nothing matched, force first item
        if (higherPos == -1 && spHUomList.size() > 0) {
            higherPos = 0;
        }

        // 2. Set Higher spinner
        spHUomAdapter = new SpinnerAdapterUOM(this, spHUomList);
        spHigherUom.setAdapter(spHUomAdapter);

        if (higherPos >= 0) {
            spHigherUom.setSelection(higherPos, false);
        }

        // --------------------------
        // LOWER UOM BUILD
        // --------------------------
        // Build lower list based on current Higher UOM
        int lowerPos = getLowerUomList();  // this fills spLUomList

        // If nothing matched, default to first lower item
        if (lowerPos == -1 && spLUomList.size() > 0) {
            lowerPos = 0;
        }

        // Enable/Disable UI
        if (spLUomList.isEmpty()) {
            disableView(rlLowerUom);
            disableView(rlLowerSection);
        } else {
            enableView(rlLowerUom);
            enableView(rlLowerSection);
        }

        // 3. Set Lower spinner
        spLUomAdapter = new SpinnerAdapterUOM(getApplicationContext(), spLUomList);
        spLowerUom.setAdapter(spLUomAdapter);

        if (lowerPos >= 0) {
            spLowerUom.setSelection(lowerPos, false);
        }

        Log.e("UOM", "uomList=" + uomList.size()
                + ", spHUomList=" + spHUomList.size()
                + ", spLUomList=" + spLUomList.size());
    }

    private void disableView(ViewGroup layout) {
        layout.setAlpha(0.7f);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            child.setEnabled(false);
            child.setClickable(false);
            if (child instanceof ViewGroup)
                disableView((ViewGroup) child);
        }
    }

    private void enableView(ViewGroup layout) {
        layout.setAlpha(1f);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            child.setEnabled(true);
            child.setClickable(true);
            if (child instanceof ViewGroup)
                enableView((ViewGroup) child);
        }
    }
    public int getLowerUomList() {
        spLUomList.clear();
        int selectedPos = spHigherUom.getSelectedItemPosition();
        if (selectedPos < 0 || selectedPos >= spHUomList.size()) return -1;

        SpinnerDataModelUOM selectedHUomObj = spHUomList.get(selectedPos);
        int selectedUPC = Integer.parseInt(selectedHUomObj.getUpc());

        for (SpinnerDataModelUOM m : uomList) {
            int upc = Integer.parseInt(m.getUpc());
            if (upc < selectedUPC) { // lower levels only
                spLUomList.add(m);
            }
        }

        int pos = -1;
        for (int i = 0; i < spLUomList.size(); i++) {
            if (spLUomList.get(i).getUomID().equals(sysLuomId)) {
                pos = i;
                break;
            }
        }
        return pos;
    }

    private void updateTotalPieces(String higherqty,String lowerQty){
        int totalQty=0,totalQtyLower=0;
        String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
        if (!higherqty.equals("") && Integer.parseInt(higherqty)>0) {
            totalQty = Integer.parseInt(higherqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));


            tvTotalCaseQty.setVisibility(View.GONE);

            tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + higherqty);

            if (sysHUom.equals(uomId)) {

                tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + higherqty);
            } else {

                tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + higherqty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + higherqty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


            }
        } else {
            tvTotalCaseQty.setVisibility(View.GONE);
        }
        if (!lowerQty.equals("") && Integer.parseInt(lowerQty)>0) {
            totalQtyLower = Integer.parseInt(lowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId));
//            totalQtyLower = Integer.parseInt(lowerQty);


            tvTotalPieceQty.setVisibility(View.GONE);

            tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty);

//            if (sysLuomId.equals(uomId)) {
//
//                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " +lowerQty);
//            } else {

            tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + lowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


//            }

        }
        else {
            tvTotalPieceQty.setVisibility(View.GONE);
        }
        totalCount = totalQty+totalQtyLower;
        if(totalCount>0){
            tvTotalCount.setVisibility(View.VISIBLE);
            tvTotalCount.setText(getResources().getString(R.string.Total_Qty)+String.valueOf(totalCount));
        }
        else {
            tvTotalCount.setVisibility(View.GONE);
        }

        initItemsRecylerView(totalCount);

        Log.d("etHigherUom", String.valueOf(etHigherUom.getText()));
        Log.d("etLowerUom", String.valueOf(etLowerUom.getText()));
        if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && ( String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0")))
            getItemData();
    }
    //    private void updateTotalPiecesDb(String higherqty,String lowerQty){
//        double totalQty=0.0,totalQtyLower=0.0;
//        String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
//        if (!higherqty.equals("") && Double.parseDouble(higherqty)>0) {
//            totalQty = Double.parseDouble(higherqty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
//
//
//            tvTotalCaseQty.setVisibility(View.GONE);
//
//            tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + higherqty);
//
//            if (sysHUom.equals(uomId)) {
//
//                tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + higherqty);
//            } else {
//
//                tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + higherqty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + higherqty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//
//            }
//        } else {
//            tvTotalCaseQty.setVisibility(View.GONE);
//        }
//        if (!lowerQty.equals("") && Double.parseDouble(lowerQty)>0) {
//            totalQtyLower = Double.parseDouble(lowerQty);
//
//
//            tvTotalPieceQty.setVisibility(View.GONE);
//
//            tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty);
//
//
//            tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + lowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//
//        }
//        else {
//            tvTotalPieceQty.setVisibility(View.GONE);
//        }
//        totalCountDb = totalQty+totalQtyLower;
//        if(totalCountDb>0){
//            tvTotalCount.setVisibility(View.VISIBLE);
//            tvTotalCount.setText(getResources().getString(R.string.Total_Qty)+String.valueOf(totalCountDb));
//        }
//        else {
//            tvTotalCount.setVisibility(View.GONE);
//        }
//
//        initItemsRecylerViewDb(totalCountDb);
//        Log.d("etHigherUom", String.valueOf(etHigherUom.getText()));
//        Log.d("etLowerUom", String.valueOf(etLowerUom.getText()));
//        if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && ( String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0")))
//            getItemData();
//    }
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
    private void handleCsPlusIvClickBatch(String HQty, String LQty) {
        int HigherQty = 0,lowerQty = 0;
        if (!HQty.isEmpty() && Integer.parseInt(HQty) > 0)
            HigherQty = Integer.parseInt(HQty);
        else
            HigherQty = 0;

        if (!LQty.isEmpty() && Integer.parseInt(LQty) > 0)
            lowerQty = Integer.parseInt(LQty);
        else
            lowerQty = 0;
        ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(ItemId, "Y");

        // Get the total quantity to allocate
        int orderedQty = 0;
        try {
            orderedQty = ((Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom)) * HigherQty)
                    + (Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId)) * lowerQty));
        } catch (Exception ex) {
            orderedQty = 0;
        }

        int valToAllocate = orderedQty;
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
            data.setTransType("FG");
            data.setSpec("Y");

            // Available stock in this batch
            int alreadyUsedFCQty = 0;
            int alreadyUsedSLQty = 0;
            int alreadyUsedQty = 0;
            int alreadyUsedFgQty = 0;

            try {
                alreadyUsedFCQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "FC"));
                alreadyUsedSLQty = Integer.parseInt(SalesBatchTableAdapter.getLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(),"SL"));
                alreadyUsedFgQty = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQtyNew(batch.getBatch_Code(), ItemId, batch.getDspSerialId(),prmId));
                alreadyUsedQty = alreadyUsedFCQty + alreadyUsedSLQty + alreadyUsedFgQty;
            } catch (Exception ignored) {}

            int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;

            // FIFO Allocation Logic
            int allocatedQty = 0;
            if (valToAllocate > 0 && sysQty > 0) {
                allocatedQty = Math.min(sysQty, valToAllocate);
                valToAllocate -= allocatedQty;
            }

            data.setLiQty(String.valueOf(allocatedQty));  // Can be 0
            data.setSysQty(String.valueOf(sysQty));
            data.setAdjQty("0");

            // Always add, even if liQty is 0
            batch_list.add(data);
        }

        // Insert batch allocation for this item
        TemporarySalesBatchTableAdapter.insertAllFgBatchData(batch_list);
    }

    private void handleCsMinusIvClickBatchLIFO() {
        ArrayList<BatchArrayList> originalBatchList = StockBatchTableAdapter.getAllBatchDataForSales(ItemId, "Y");
        ArrayList<BatchArrayList> lifoList = new ArrayList<>(originalBatchList);
        Collections.reverse(lifoList); // only reverse for processing logic

        int valToRemove = 0;
        try {
            valToRemove = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom)) * 1;
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        // Map to store updated liQtys (key = batchCode)
        HashMap<String, String> updatedLiQtyMap = new HashMap<>();

        for (BatchArrayList batch : lifoList) {
            String batchCode = batch.getBatch_Code();
            int liQty = 0;
            try {
                liQty = Integer.parseInt(TemporarySalesBatchTableAdapter.getLiQty(batchCode,ItemId, batch.getDspSerialId(),"FG"));
            } catch (Exception ignored) {}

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
            data.setTransType("FG");
            data.setSpec("Y");

            int alreadyUsedFCQty = 0;
            int alreadyUsedSLQty = 0;
            int alreadyUsedQty = 0;
            int alreadyUsedFgQty = 0;

            try {
                alreadyUsedFCQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(batchCode, ItemId, batch.getDspSerialId(), "FC"));
                alreadyUsedSLQty = Integer.parseInt(SalesBatchTableAdapter.getLiQty(batchCode, ItemId, batch.getDspSerialId(),"SL"));
                alreadyUsedFgQty = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQtyNew(batch.getBatch_Code(), ItemId, batch.getDspSerialId(),prmId));
                alreadyUsedQty = alreadyUsedFCQty + alreadyUsedSLQty + alreadyUsedFgQty;

            } catch (Exception ignored) {}

            int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
            String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : TemporarySalesBatchTableAdapter.getLiQty(batchCode, ItemId, batch.getDspSerialId(),"FG");

            data.setLiQty(updatedLiQty);
            data.setSysQty(String.valueOf(sysQty));
            data.setAdjQty("0");

            batch_list.add(data); // preserve original order
        }

        TemporarySalesBatchTableAdapter.insertAllFgBatchData(batch_list); // final insert with original order
    }
    private void handlePcMinusIvClickBatchLIFO() {
        ArrayList<BatchArrayList> originalBatchList = StockBatchTableAdapter.getAllBatchDataForSales(ItemId, "Y");
        ArrayList<BatchArrayList> lifoList = new ArrayList<>(originalBatchList);
        Collections.reverse(lifoList); // only reverse for processing logic

        int valToRemove = 0;
        try {
            valToRemove = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId)) * 1;
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        // Map to store updated liQtys (key = batchCode)
        HashMap<String, String> updatedLiQtyMap = new HashMap<>();

        for (BatchArrayList batch : lifoList) {
            String batchCode = batch.getBatch_Code();
            int liQty = 0;
            try {
                liQty = Integer.parseInt(TemporarySalesBatchTableAdapter.getLiQty(batchCode, ItemId, batch.getDspSerialId(),"FG"));
            } catch (Exception ignored) {}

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
            data.setTransType("FG");
            data.setSpec("Y");

            int alreadyUsedFCQty = 0;
            int alreadyUsedSLQty = 0;
            int alreadyUsedQty = 0;
            int alreadyUsedFgQty = 0;
            try {
                alreadyUsedFCQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(batchCode, ItemId, batch.getDspSerialId(), "FC"));
                alreadyUsedSLQty = Integer.parseInt(SalesBatchTableAdapter.getLiQty(batchCode, ItemId, batch.getDspSerialId(),"SL"));
                alreadyUsedFgQty = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQtyNew(batch.getBatch_Code(), ItemId, batch.getDspSerialId(),prmId));
                alreadyUsedQty = alreadyUsedFCQty + alreadyUsedSLQty + alreadyUsedFgQty;

            } catch (Exception ignored) {}

            int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
            String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : TemporarySalesBatchTableAdapter.getLiQty(batchCode, ItemId, batch.getDspSerialId(),"FG");

            data.setLiQty(updatedLiQty);
            data.setSysQty(String.valueOf(sysQty));
            data.setAdjQty("0");

            batch_list.add(data); // preserve original order
        }

        TemporarySalesBatchTableAdapter.insertAllFgBatchData(batch_list); // final insert with original order
    }


    private void allocateBatchForTyping(String HQty, String LQty) {
        int HigherQty = 0,lowerQty = 0;
        if (!HQty.isEmpty() && Integer.parseInt(HQty) > 0)
            HigherQty = Integer.parseInt(HQty);
        else
            HigherQty = 0;

        if (!LQty.isEmpty() && Integer.parseInt(LQty) > 0)
            lowerQty = Integer.parseInt(LQty);
        else
            lowerQty = 0;

        try{
            ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(ItemId, "Y");

            // Get the total quantity to allocate
            int orderedQty = 0;
            try {
                orderedQty = ((Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom)) * HigherQty)
                        + (Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId)) * lowerQty));
            } catch (Exception ex) {

            }

            int valToAllocate = orderedQty;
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
                data.setTransType("FG");
                data.setSpec("Y");

                // Available stock in this batch
                int alreadyUsedFCQty = 0;
                int alreadyUsedSLQty = 0;
                int alreadyUsedFGQty = 0;
                int alreadyUsedQty = 0;
                try {
                    alreadyUsedFCQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "FC"));
                    alreadyUsedSLQty = Integer.parseInt(SalesBatchTableAdapter.getLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL"));
                    alreadyUsedFGQty = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQtyNew(batch.getBatch_Code(), ItemId, batch.getDspSerialId(),prmId));
                    alreadyUsedQty = alreadyUsedFCQty + alreadyUsedSLQty + alreadyUsedFGQty;
                } catch (Exception ignored) {}

                int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;

                // FIFO Allocation Logic
                int allocatedQty = 0;
                if (valToAllocate > 0 && sysQty > 0) {
                    allocatedQty = Math.min(sysQty, valToAllocate);
                    valToAllocate -= allocatedQty;
                }

                data.setLiQty(String.valueOf(allocatedQty));  // Can be 0
                data.setSysQty(String.valueOf(sysQty));
                data.setAdjQty("0");

                // Always add, even if liQty is 0
                batch_list.add(data);
            }

            // Insert batch allocation for this item
            TemporarySalesBatchTableAdapter.insertAllFgBatchData(batch_list);
        }
        catch (Exception ex) {
            showAlertDialog("Alert", String.valueOf(ex), "OK", "", "","");
        }

    }
    private void listner(){
//        try{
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
                String uomUpc = RouteItemsSelUOMTableAdapter.getPrdUomUpc(ItemId, sysHUom);
                int completeFlag = 0;

//                    if (getTotalBatchQty(uomUpc)) {
//                        completeFlag = 1;
//                    } else {
//                        completeFlag = 0;
//                    }
//
//                if (completeFlag == 1) {
                int csQty = 0;
                int pcQty = 0;

                try {
                    csQty = Integer.parseInt(etHigherUom.getText().toString().trim().isEmpty() ? "0" : etHigherUom.getText().toString().trim());
                    pcQty = Integer.parseInt(etLowerUom.getText().toString().trim().isEmpty() ? "0" : etLowerUom.getText().toString().trim());
                } catch (NumberFormatException e) {
                    csQty = 0;
                    pcQty = 0;
                }
                if(getTotalCount()){

                    if (isDataChangeInAddNew()) {
//                        for (int i = 0; i < batch_list.size(); i++) {
//                            FreeGoodTempPromoTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId());
//                        }
                        ArrayList<BatchArrayList> model2 = TemporarySalesBatchTableAdapter.getAllBatchDataAll(ItemId, "Y");
                        FreeGoodTempPromoTableAdapter.insertAllBatchDataPromo(model2,prmId);


                        Intent intent = new Intent();
                        intent.putExtra("Huom", sysHUom);
//                        if(weighingItem.equals("Y")) {
//                            intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
//                            intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
//                        }
//                        else{
                        intent.putExtra("HuomVal", String.valueOf(csQty));
                        intent.putExtra("LuomVal", String.valueOf(pcQty));
//                        }
                        intent.putExtra("Luom", sysLuomId);
                        intent.putExtra("lowerUpc", lowerUpc);
                        intent.putExtra("higherUpc", higherUpc);
                        intent.putExtra("Index", String.valueOf(Index));
                        intent.putExtra("PrdId", ItemId);
                        intent.putExtra("DelHUomName", ItemsUOMTableAdapter.getSingleUomName(sysHUom));
                        intent.putExtra("DelLUomName", ItemsUOMTableAdapter.getSingleUomName(sysLuomId));
                        intent.putExtra("position", position);
                        setResult(RESULT_OK, intent);
                        finish();

                    } else {
//                        for (int i = 0; i < batch_list.size(); i++) {
//                            FreeGoodTempPromoTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId());
//                        }

                        ArrayList<BatchArrayList> model2 = TemporarySalesBatchTableAdapter.getAllBatchDataAll(ItemId, "Y");
                        FreeGoodTempPromoTableAdapter.insertAllBatchDataPromo(model2,prmId);


                        Intent intent = new Intent();
                        intent.putExtra("Huom", sysHUom);
//                        if(weighingItem.equals("Y")) {
//                            intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
//                            intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
//
//                        }
//                        else{
                        intent.putExtra("HuomVal", String.valueOf(csQty));
                        intent.putExtra("LuomVal", String.valueOf(pcQty));
//                        }
                        intent.putExtra("Luom", sysLuomId);
                        intent.putExtra("Index", String.valueOf(Index));
                        intent.putExtra("PrdId", ItemId);
                        intent.putExtra("DelHUomName", ItemsUOMTableAdapter.getSingleUomName(sysHUom));
                        intent.putExtra("DelLUomName", ItemsUOMTableAdapter.getSingleUomName(sysLuomId));
                        intent.putExtra("position", position);
                        //intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                        setResult(RESULT_OK, intent);
                        finish();


                    }
                }
                else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Total_batches_entered_are_not_matching),
                            getResources().getString(R.string.ok), "", "", null);
                }
//                } else {
//                    showAlertDialog("Alert", "Total batches entered are not matching with the selling UOM, Try entering proper values",
//                            "Ok", "", "", null);
//                }


//                }
//                catch (Exception e){
//                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//                }
            }
        });
//        ivHigherPlus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                {
//
//                    if (etHigherUom.getText().length() > 0) {
////                        if(weighingItem.equals("Y")) {
////                            double val = Double.parseDouble(etLowerUom.getText().toString());
////                            if (etHigherUom.getText().length() > 0) {
////                                if (prm_eligibility.equals("V")) {
////                                    val = Double.parseDouble(etHigherUom.getText().toString());
////                                    val = val + 1;
////                                    etHigherUom.setText(String.valueOf(val));
////                                } else {
////                                    if (Double.parseDouble(totalPiece) > Double.parseDouble(etHigherUom.getText().toString())) {
////                                        val = Double.parseDouble(etHigherUom.getText().toString());
////                                        val = val + 1;
////                                        etHigherUom.setText(String.valueOf(val));
////
////                                    } else {
////                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Maximum_allowed_freegood_qty),
////                                                getResources().getString(R.string.ok), "", "", "");
////                                        //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
////                                    }
////                                }
////                            } else {
////                                etHigherUom.setText("0");
////                            }
////                            updateTotalPiecesDb(etHigherUom.getText().toString(), etLowerUom.getText().toString());
////                        }//
////                        else{
//                            int val = Integer.parseInt(etLowerUom.getText().toString());
//                            if (etHigherUom.getText().length() > 0) {
//                                if (prm_eligibility.equals("V")) {
//                                    val = Integer.parseInt(etHigherUom.getText().toString());
//                                    val = val + 1;
//                                    etHigherUom.setText(String.valueOf(val));
//                                } else {
//                                    if (Double.parseDouble(totalPiece) > Double.parseDouble(etHigherUom.getText().toString())) {
//                                        val = Integer.parseInt(etHigherUom.getText().toString());
//                                        val = val + 1;
//                                        etHigherUom.setText(String.valueOf(val));
//
//                                    } else {
//                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Maximum_allowed_freegood_qty),
//                                                getResources().getString(R.string.ok), "", "", "");
//                                        //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                                    }
//                                }
//                            } else {
//                                etHigherUom.setText("0");
//                            }
//                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
////                        }
////
//                    }
//                }
//            }
//        });
        ivHigherPlus.setOnClickListener(v -> {
            int batchcount = StockBatchTableAdapter.getBatchCount(ItemId,"Y");

            int val = getInt(etHigherUom);

            if (!prm_eligibility.equals("V")) {
                // Stock limit checking
                if (val >= Double.parseDouble(totalPiece)) {
                    showAlertDialog(getResources().getString(R.string.alert),
                            getResources().getString(R.string.Maximum_allowed_freegood_qty),
                            getResources().getString(R.string.ok), "", "", "");
                    return;
                }
            }

            val++;
            etHigherUom.setText(String.valueOf(val));


            if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                handleCsPlusIvClickBatch(etHigherUom.getText().toString(),etLowerUom.getText().toString());
            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
        });

        ivHigherMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {
                    int batchcount = StockBatchTableAdapter.getBatchCount(ItemId,"Y");

//                    if(weighingItem.equals("Y")) {
//
//                        if (etHigherUom.getText().length() > 0) {
//
//                            double val = Double.parseDouble(etHigherUom.getText().toString());
//                            if (val > 0) {
//                                ivHigherMinus.startAnimation(AnimationUtils.loadAnimation(getApplicationContext(), R.anim.anim_item));
//                                val = val - 1;
//                                if (val == 0) {
//                                    etHigherUom.setText("");
//                                } else {
//                                    etHigherUom.setText(String.valueOf(val));
//                                }
//                            }
//                            updateTotalPiecesDb(etHigherUom.getText().toString(), etLowerUom.getText().toString());
//                        } else {
//                            etHigherUom.setText("");
//                            updateTotalPiecesDb(etHigherUom.getText().toString(), etLowerUom.getText().toString());
//
//                        }
//                    }///
//                    else{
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

//                        }
                    }
                }
            }
        });

        ivLowerPlus.setOnClickListener(v -> {
            int batchcount = StockBatchTableAdapter.getBatchCount(ItemId,"Y");

            int val = getInt(etLowerUom);

            if (!prm_eligibility.equals("V")) {
                if (val >= Double.parseDouble(totalPiece)) {
                    showAlertDialog(getResources().getString(R.string.alert),
                            getResources().getString(R.string.Maximum_allowed_freegood_qty),
                            getResources().getString(R.string.ok), "", "", "");
                    return;
                }
            }

            val++;
            etLowerUom.setText(String.valueOf(val));

            if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                handleCsPlusIvClickBatch(etHigherUom.getText().toString(),etLowerUom.getText().toString());
            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
        });

//        ivLowerPlus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                {
//                    if (etLowerUom.getText().length() > 0) {
////                        if(weighingItem.equals("Y")) {
////                            double val = Double.parseDouble(etLowerUom.getText().toString());
////                            if (etHigherUom.getText().length() > 0) {
////                                if (prm_eligibility.equals("V")) {
////                                    val = Double.parseDouble(etLowerUom.getText().toString());
////                                    val = val + 1;
////                                    etLowerUom.setText(String.valueOf(val));
////                                } else {
////                                    if (Double.parseDouble(totalPiece) > Double.parseDouble(etLowerUom.getText().toString())) {
////                                        val = Double.parseDouble(etLowerUom.getText().toString());
////                                        val = val + 1;
////                                        etLowerUom.setText(String.valueOf(val));
////
////                                    } else {
////                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Maximum_allowed_freegood_qty),
////                                                getResources().getString(R.string.ok), "", "", "");
////                                        //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
////                                    }
////                                }
////                            } else {
////                                etLowerUom.setText("0");
////                            }
////                            updateTotalPiecesDb(etHigherUom.getText().toString(), etLowerUom.getText().toString());
////                        }///
////                        else{
//                            int val = Integer.parseInt(etLowerUom.getText().toString());
//                            if (etHigherUom.getText().length() > 0) {
//                                if (prm_eligibility.equals("V")) {
//                                    val = Integer.parseInt(etLowerUom.getText().toString());
//                                    val = val + 1;
//                                    etLowerUom.setText(String.valueOf(val));
//                                } else {
//                                    if (Double.parseDouble(totalPiece) > Double.parseDouble(etLowerUom.getText().toString())) {
//                                        val = Integer.parseInt(etLowerUom.getText().toString());
//                                        val = val + 1;
//                                        etLowerUom.setText(String.valueOf(val));
//
//                                    } else {
//                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Maximum_allowed_freegood_qty),
//                                                getResources().getString(R.string.ok), "", "", "");
//                                        //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                                    }
//                                }
//                            } else {
//                                etLowerUom.setText("0");
//                            }
//                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
////                        }
////
//                    }
//                }
//            }
//        });

        ivLowerMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {
                    int batchcount = StockBatchTableAdapter.getBatchCount(ItemId,"Y");

//                    if (weighingItem.equals("Y")){
//                        if (etLowerUom.getText().length() > 0) {
//                            double val = Double.parseDouble(etLowerUom.getText().toString());
//                            if (val > 0) {
//                                val = val - 1;
//                                if (val == 0) {
//                                    etLowerUom.setText("");
//                                } else {
//                                    etLowerUom.setText(String.valueOf(val));
//                                }
//
//                            }
//                            updateTotalPiecesDb(etHigherUom.getText().toString(), etLowerUom.getText().toString());
//                        } else {
//                            etLowerUom.setText("");
//                            updateTotalPiecesDb(etHigherUom.getText().toString(), etLowerUom.getText().toString());
//
//                        }
//                    }//
//                    else{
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
//                    }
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
                if (!etHigherUom.isFocused()) return;   // <---- IMPORTANT

                int batchcount = StockBatchTableAdapter.getBatchCount(ItemId,"Y");

                if (etHigherUom.getText().toString().equals("")) {

                }else {
                    if(prm_eligibility.equals("V")){

                    }else {
//                        if(weighingItem.equals("Y")) {
//                            if (!etLowerUom.getText().toString().equals("") && Double.parseDouble(etLowerUom.getText().toString()) > 0) {
//                                if (Double.parseDouble(etHigherUom.getText().toString()) > Double.parseDouble(totalPiece)) {
//
//                                    etHigherUom.setText(totalPiece);
//                                    int pos = etHigherUom.getText().length();
//                                    etHigherUom.setSelection(pos);
//                                }
//
//                            } else if (((Double.parseDouble(String.valueOf(etHigherUom.getText().toString())) * Double.parseDouble(higherUpc)) <= Double.parseDouble(totalPiece))) {
//                            } else if (((Double.parseDouble(String.valueOf(etHigherUom.getText().toString())) * Double.parseDouble(higherUpc)) > Double.parseDouble(totalPiece))) {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van),
//                                        getResources().getString(R.string.ok), "", "", "");
//                                //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//
//                                etHigherUom.setText("");
//                                etHigherUom.setSelection(etHigherUom.getText().length());
//
//                            } else {
//
//                            }
//                        }///
//                        else{
//                            if (!etLowerUom.getText().toString().equals("") && Integer.parseInt(etLowerUom.getText().toString()) > 0) {
//                                if (Double.parseDouble(etHigherUom.getText().toString()) > Double.parseDouble(totalPiece)) {
//
//                                    etHigherUom.setText(totalPiece);
//                                    int pos = etHigherUom.getText().length();
//                                    etHigherUom.setSelection(pos);
//                                }
//
//                            }
                        if (!etLowerUom.getText().toString().equals("") && Integer.parseInt(etLowerUom.getText().toString()) > 0) {
                            double VsPieceVal = Double.parseDouble(totalPiece) - (Double.parseDouble(etLowerUom.getText().toString()) * Double.parseDouble(lowerUpc));
                            if (((Double.parseDouble(String.valueOf(etHigherUom.getText().toString())) * Double.parseDouble(higherUpc)) <= VsPieceVal)) {


                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Maximum_allowed_freegood_qty),
                                        getResources().getString(R.string.ok), "", "", "");
                                //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                etHigherUom.setText("");
                                etHigherUom.setSelection(etHigherUom.getText().length());

                            }
                        } else if (((Double.parseDouble(String.valueOf(etHigherUom.getText().toString())) * Double.parseDouble(higherUpc)) <= Double.parseDouble(totalPiece))) {

                        }
                        else if (((Double.parseDouble(String.valueOf(etHigherUom.getText().toString())) * Double.parseDouble(higherUpc)) > Double.parseDouble(totalPiece))) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van),
                                    getResources().getString(R.string.ok), "", "", "");
                            //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();

                            etHigherUom.setText("");
                            etHigherUom.setSelection(etHigherUom.getText().length());

                        } else {

                        }
//                        }
                    }
                }


                if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                    allocateBatchForTyping(etHigherUom.getText().toString(),etLowerUom.getText().toString());
                updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());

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
                if (!etLowerUom.isFocused()) return;   // <---- IMPORTANT

                int batchcount = StockBatchTableAdapter.getBatchCount(ItemId,"Y");

                if (etLowerUom.getText().toString().equals("")) {
                }
                else {
                    if(prm_eligibility.equals("V")){

                    }else {
//                        if(weighingItem.equals("Y")) {
//                            if (!etHigherUom.getText().toString().equals("") && Double.parseDouble(etHigherUom.getText().toString()) > 0) {
//                                double VsPieceVal = Double.parseDouble(totalPiece) - (Double.parseDouble(etHigherUom.getText().toString()) * Double.parseDouble(higherUpc));
//                                if (((Double.parseDouble(String.valueOf(etLowerUom.getText().toString())) * Double.parseDouble(lowerUpc)) <= VsPieceVal)) {
//
//
//                                } else {
//                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Maximum_allowed_freegood_qty),
//                                            getResources().getString(R.string.ok), "", "", "");
//                                    //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                                    etLowerUom.setText("");
//                                    etLowerUom.setSelection(etLowerUom.getText().length());
//
//                                }
//                            } else if ((((Double.parseDouble(etLowerUom.getText().toString())) * Double.parseDouble(lowerUpc)) < Double.parseDouble(totalPiece))) {
//
//
//                            } else if ((Double.parseDouble(etLowerUom.getText().toString()) * Double.parseDouble(lowerUpc)) > Double.parseDouble(totalPiece)) {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Maximum_allowed_freegood_qty),
//                                        getResources().getString(R.string.ok), "", "", "");
//                                // Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//
//                                etLowerUom.setText("");
//                                etLowerUom.setSelection(etLowerUom.getText().length());
//                            } else {
//
//                            }
//                        }//
//                        else{
                        if (!etHigherUom.getText().toString().equals("") && Integer.parseInt(etHigherUom.getText().toString()) > 0) {
                            double VsPieceVal = Double.parseDouble(totalPiece) - (Double.parseDouble(etHigherUom.getText().toString()) * Double.parseDouble(higherUpc));
                            if (((Double.parseDouble(String.valueOf(etLowerUom.getText().toString())) * Double.parseDouble(lowerUpc)) <= VsPieceVal)) {


                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Maximum_allowed_freegood_qty),
                                        getResources().getString(R.string.ok), "", "", "");
                                //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                etLowerUom.setText("");
                                etLowerUom.setSelection(etLowerUom.getText().length());

                            }
                        } else if ((((Double.parseDouble(etLowerUom.getText().toString())) * Double.parseDouble(lowerUpc)) < Double.parseDouble(totalPiece))) {


                        }
                        else if ((Double.parseDouble(etLowerUom.getText().toString()) * Double.parseDouble(lowerUpc)) > Double.parseDouble(totalPiece)) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Maximum_allowed_freegood_qty),
                                    getResources().getString(R.string.ok), "", "", "");
                            // Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();

                            etLowerUom.setText("");
                            etLowerUom.setSelection(etLowerUom.getText().length());
                        } else {

                        }
//                        }
                    }
                }
//                if(weighingItem.equals("Y"))
//                    updateTotalPiecesDb(etHigherUom.getText().toString(),etLowerUom.getText().toString());
//                else
                if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                    allocateBatchForTyping(etHigherUom.getText().toString(),etLowerUom.getText().toString());
                updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());

            }
        });

//            spHigherUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//                @Override
//                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                    // qty logic
//                    if (!hUomFlag) {
//                        hUomFlag = true;
//                        etHigherUom.setText(sysHQty);
//                    } else {
//                        sysHQty = "0";
//                        sysLQty = "0";
//                        etHigherUom.setText(sysHQty);
//                    }
//
//                    // selected higher UOM ID
//                    String selectedHUom = spHUomList.get(position).getUomID();
//                    sysHUom = selectedHUom;
//                    higherUpc = spHUomList.get(position).getUpc();
//
//                    // rebuild lower list
//                    spLUomList.clear();
//                    for (SpinnerDataModelUOM m : uomList) {
//                        if (!m.getUomID().equals(selectedHUom)) {
//                            spLUomList.add(m);
//                        }
//                    }
//
//
//                    Log.e("UOM", "After filter: spLUomList size=" + spLUomList.size());
//
//                    // set adapter fresh
//                    spLUomAdapter = new SpinnerAdapterUOM(getApplicationContext(), spLUomList);
//                    spLowerUom.setAdapter(spLUomAdapter);
//
//                    // auto select first lower UOM only if available
//                    if (spLUomList.size() > 0) {
//                        spLowerUom.setSelection(0);
//                        sysLuomId = spLUomList.get(0).getUomID();
//                        lowerUpc = spLUomList.get(0).getUpc();
//                    } else {
//                        etLowerUom.setText("");
//                        disableView(rlLowerUom);
//                    }
//                }
//
//                @Override
//                public void onNothingSelected(AdapterView<?> parent) { }
//            });
//            spHigherUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//                @Override
//                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                    // Set higher UOM qty only first time
//                    if (!hUomFlag) {
//                        hUomFlag = true;
//                        etHigherUom.setText(sysHQty);
//                    }
//
//                    SpinnerDataModelUOM selectedHUomModel = spHUomList.get(position);
////                    sysHUom = selectedHUomModel.getUomID();
////                    higherUpc = selectedHUomModel.getUpc();
//                    sysHUom=spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID();
//                    higherUpc=spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc();
//
//                    // Rebuild lower UOM list using your function
//                    int selectedLUomPos = getLowerUomList();
//
//                    Log.e("UOM", "After filter: spLUomList size=" + spLUomList.size());
//
//                    // Update lower UOM spinner adapter
//                    spLUomAdapter = new SpinnerAdapterUOM(getApplicationContext(), spLUomList);
//                    spLowerUom.setAdapter(spLUomAdapter);
//
//                    // Auto-select the previously selected lower UOM if exists, else first one
//                    if (!spLUomList.isEmpty()) {
//                        if (selectedLUomPos >= 0) {
//                            spLowerUom.setSelection(selectedLUomPos);
//                        } else {
//                            spLowerUom.setSelection(0);
////                            sysLuomId = spLUomList.get(0).getUomID();
////                            lowerUpc = spLUomList.get(0).getUpc();
//                            sysLuomId=spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID();
//                            lowerUpc=spLUomList.get(spLowerUom.getSelectedItemPosition()).getUpc();
//                        }
//                        enableView(rlLowerUom);
//                        enableView(rlLowerSection);
//                    } else {
//                        etLowerUom.setText("");
//                        disableView(rlLowerUom);
//                        disableView(rlLowerSection);
//                        sysLuomId = "";
//                        lowerUpc = "";
//                    }
//
//                    updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
//
//                }
//
//                @Override
//                public void onNothingSelected(AdapterView<?> parent) { }
//            });
//
//            spLowerUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//                @Override
//                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                    if (!lUomFlag) {
//                        lUomFlag = true;
//                        etLowerUom.setText(sysLQty);
//                    } else {
//                        sysHQty = "0";
//                        sysLQty = "0";
//                        etLowerUom.setText(sysLQty);
//                    }
//
//                    if (position < 0 || position >= spLUomList.size()) {
//                        Log.e("UOM1234", "Invalid pos=" + position + " size=" + spLUomList.size());
//                        return;
//                    }
//
//                    sysLuomId=spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID();
//                    lowerUpc=spLUomList.get(spLowerUom.getSelectedItemPosition()).getUpc();
//
//                    updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
//
//                }
//
//                @Override
//                public void onNothingSelected(AdapterView<?> parent) { }
//            });

        spHigherUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (!spHigherUom.isEnabled()) {
                    return; // Skip everything if the spinner is disabled
                }
//                    int flag=0;
//                    if(!hUomFlag) {
//                        hUomFlag = true;
//                            etHigherUom.setText(sysHQty);
//
//                        flag=1;
//                    }
//                    if (flag==0) {
//                        sysHQty = "0";
//                        sysLQty = "0";
//                        etHigherUom.setText(sysHQty);
//                        etLowerUom.setText(sysLQty);
//
//                    }

                String selectedUomId = spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID();
                // 2. Compare it with the valid UOM currently in memory (sysLuomId)
                if (selectedUomId.equals(sysHUom)) {
                    // User selected the SAME UOM that was already active/default.
                    // Restore/Keep the quantity.
                    etHigherUom.setText(sysHQty);
                } else {
                    // User selected a DIFFERENT UOM.
                    // Current quantities are invalid for this new UOM. Reset to 0.
                    sysHQty = "0";
                    sysLQty = "0";

                    etLowerUom.setText(sysLQty);
                    etHigherUom.setText(sysHQty);
                }

                //lowerUom
                int pos = getLowerUomList();
                if (spLUomList.size() == 0) {

                    etLowerUom.setText("");
                    disableView(rlLowerUom);
                    disableView(rlLowerSection);
                } else {
                    enableView(rlLowerUom);
                    enableView(rlLowerSection);
                }
                spLUomAdapter = new SpinnerAdapterUOM(getApplicationContext(), spLUomList);
                spLowerUom.setAdapter(spLUomAdapter);
                if (pos != -1) {
                    spLowerUom.setSelection(pos);
                }

                higherUpc = spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc();
                sysHUom=spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID();

                int Lowpos = spLowerUom.getSelectedItemPosition();

                if (spLUomList != null && !spLUomList.isEmpty() && Lowpos >= 0 && Lowpos < spLUomList.size()) {

                    lowerUpc = spLUomList.get(Lowpos).getUpc();
                    sysLuomId = spLUomList.get(Lowpos).getUomID();

                } else {
                    // Spinner has no data OR invalid selection
                    lowerUpc = "0";
                    sysLuomId = "0";
                }


                updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());


            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        spLowerUom.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                isLowerUomSpinnerTouched = true;
                return false; // Return false so the normal click event continues
            }
        });

        spLowerUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (!isLowerUomSpinnerTouched) {
                    return;
                }
                String selectedUomId = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID();
                // 2. Compare it with the valid UOM currently in memory (sysLuomId)
                if (selectedUomId.equals(sysLuomId)) {
                    // User selected the SAME UOM that was already active/default.
                    // Restore/Keep the quantity.
                    etLowerUom.setText(sysLQty);
                    etHigherUom.setText(sysHQty);
                } else {
                    // User selected a DIFFERENT UOM.
                    // Current quantities are invalid for this new UOM. Reset to 0.
                    sysHQty = "0";
                    sysLQty = "0";

                    etLowerUom.setText(sysLQty);
                    etHigherUom.setText(sysHQty);
                }

                lowerUpc = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUpc();
                sysLuomId=spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID();


                updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());


            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });



//        }
//        catch (Exception ex) {
//            showAlertDialog("Alert", String.valueOf(ex), "OK", "", "","");
//        }


    }
    private int getInt(EditText et) {
        String s = et.getText().toString().trim();
        if (s.isEmpty()) return 0;
        return Integer.parseInt(s);
    }

    public Boolean getTotalBatchQty(String uomUpc) {
        int totalQty = 0;
        for (int i = 0; i < batch_list.size(); i++) {
            totalQty = totalQty + Integer.parseInt(batch_list.get(i).getLiQty());
        }
        if (totalQty % Integer.parseInt(uomUpc) == 0) {
            return true;
        } else {
            return false;
        }

    }
    public Boolean getTotalCount() {
        double totalQty = 0.0;
        for (int i = 0; i < batch_list.size(); i++) {
            totalQty = totalQty + Double.parseDouble(batch_list.get(i).getLiQty());
        }
//        if(weighingItem.equals("Y")) {
//
//            if (totalQty == totalCountDb) {
//                return true;
//            } else {
//                return false;
//            }
//        }
//        else{
        if(Double.parseDouble(String.valueOf(totalQty))==totalCount){
            return true;
        }
        else{
            return false;

        }
//        }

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


//    private void getItemData() {
//
////        try {
//        batch_list.clear();
//        ArrayList<BatchArrayList> model = FreeGoodTempPromoTableAdapter.getAllBatchData(ItemId);
//        if(model.size()>0) {
//            for (int i = 0; i < model.size(); i++) {
//                BatchArrayList data = new BatchArrayList();
//                data.setBatch_Code(model.get(i).getBatch_Code());
//                data.setBatch_Date(model.get(i).getBatch_Date());
//                data.setBatchUomId(model.get(i).getBatch_Uom());
//                data.setDspSerialId(model.get(i).getDspSerialId());
//                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
//                if (model.get(i).getBatch_Uom().equals("")) {
//                    data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
//                } else {
//                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
//                }
//                data.setSysQty(model.get(i).getSysQty());
//                data.setAdjQty("0");
//                if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && ( String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0")))
//                    data.setLiQty("0");
//                else
//                    data.setLiQty(model.get(i).getLiQty());
//                if (!model.get(i).getSysQty().equals("0"))
//                    batch_list.add(data); //saving data into arraylist
//            }
//            deliveryEditAdapter.notifyDataSetChanged();
//        }
//        else {
//            ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(ItemId,"Y");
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
//                int batcQty = SalesBatchTableAdapter.getBatchQty(ItemId,modelBatch.get(j).getBatch_Code(),modelBatch.get(j).getDspSerialId());
//                int stockQty = Integer.parseInt(modelBatch.get(j).getLiQty());
//                int sysQty = stockQty - batcQty;
//                data.setSysQty(String.valueOf(sysQty));
//                data.setAdjQty("0");
//                data.setLiQty("0");
//                data.setDspSerialId(modelBatch.get(j).getDspSerialId());
//                data.setDspDetailId(modelBatch.get(j).getDspDetailId());
//                data.setItemId(ItemId);
//                if (!modelBatch.get(j).getLiQty().equals("0") || !modelBatch.get(j).getLiQty().equals(""))
//                    batch_list.add(data); //saving data into arraylist
//
//            }
//            FreeGoodTempPromoTableAdapter.insertAllBatchData(batch_list);
//            deliveryEditAdapter.notifyDataSetChanged();
//        }
//        //tvHigherSysQtyUom.setText();
//
//
////        if (weighingItem.equals("Y")) {
////            updateTotalDecimal();
////        } else {
//        updateTotal();
////        }
////        }
////        catch (Exception e){
////            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
////        }
//
//
//    }


    private void getItemData() {

        try {
            batch_list.clear();
            ArrayList<BatchArrayList> model = TemporarySalesBatchTableAdapter.getAllBatchDataFG(ItemId);
//        weighingItem=RouteItemsTableAdapter.getWeighingItem(ItemId);

            if(model.size()>0) {
                for (int i = 0; i < model.size(); i++) {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(model.get(i).getBatch_Code());
                    data.setBatch_Date(model.get(i).getBatch_Date());
                    data.setBatchUomId(model.get(i).getBatch_Uom());
                    data.setDspSerialId(model.get(i).getDspSerialId());
                    data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
                    if (model.get(i).getBatch_Uom().equals("")) {
                        data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
                    } else {
                        data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                    }
//                if(weighingItem.equals("Y")) {
//                    double liQtyFC = Double.parseDouble(FOCTempBatchTableAdapter.getLiQty(model.get(i).getBatch_Code(), ItemId, model.get(i).getDspSerialId(), "FC"));
//                    double liQtySL = Double.parseDouble(SalesBatchTableAdapter.getLiQty(model.get(i).getBatch_Code(), ItemId, model.get(i).getDspSerialId(), "SL"));
//                    double liQtyFG = Double.parseDouble(FreeGoodTempBatchAdapter.getLiQty(model.get(i).getBatch_Code(), ItemId, model.get(i).getDspSerialId()));
//                    double stockQty = Double.parseDouble(StockBatchTableAdapter.getBatchQtyForSales(ItemId, model.get(i).getBatch_Code(), model.get(i).getDspSerialId()));
//                    double totalSaleQty = liQtyFC + liQtySL + liQtyFG;
//                    double sysQty = stockQty - totalSaleQty;
//                    data.setSysQty(String.valueOf(sysQty));
//                    data.setAdjQty("0");
//                    if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && ( String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0")))
//                        data.setLiQty("0");
//                    else
//                        data.setLiQty(model.get(i).getLiQty());
//                    if (!String.valueOf(sysQty).equals("0"))
//                        batch_list.add(data); //saving data into arraylist
//                }
//                else{
                    int liQtyFC = 0;
                    int liQtySL = 0;
                    int liQtyFG = 0;
                    int totalSaleQty = 0;
                    String liQtyFCS = FOCTempBatchTableAdapter.getLiQty(model.get(i).getBatch_Code(), ItemId, model.get(i).getDspSerialId(), "FC");
                    String liQtySLS = SalesBatchTableAdapter.getLiQty(model.get(i).getBatch_Code(), ItemId, model.get(i).getDspSerialId(), "SL");
                    String liQtyFGS = FreeGoodTempBatchAdapter.getLiQtyNew(model.get(i).getBatch_Code(), ItemId, model.get(i).getDspSerialId(),prmId);
                    String stockQtyS = StockBatchTableAdapter.getBatchQtyForSales(ItemId, model.get(i).getBatch_Code(), model.get(i).getDspSerialId());
//                     totalSaleQty = liQtyFC + liQtySL + liQtyFG;
//                    int sysQty = stockQty - totalSaleQty;
                    if (liQtyFCS != null && !liQtyFCS.isEmpty()) {
                        liQtyFC = (int) Double.parseDouble(liQtyFCS);
                    }
                    if (liQtySLS != null && !liQtySLS.isEmpty()) {
                        liQtySL = (int) Double.parseDouble(liQtySLS);
                    }
                    if (liQtyFGS != null && !liQtyFGS.isEmpty()) {
                        liQtyFG = (int) Double.parseDouble(liQtyFGS);
                    }
                    totalSaleQty = liQtyFC + liQtySL + liQtyFG;
                    int sysQty = 0;
                    try {
                        sysQty = (int) Double.parseDouble(stockQtyS) - totalSaleQty;
                    } catch (NumberFormatException e) {
                        sysQty = 0; // Handle invalid format if necessary
                    }
                    data.setSysQty(String.valueOf(sysQty));
                    data.setAdjQty("0");
                    if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && ( String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0")))
                        data.setLiQty("0");
                    else
                        data.setLiQty(model.get(i).getLiQty());
                    if (!String.valueOf(sysQty).equals("0"))
                        batch_list.add(data); //saving data into arraylist
//                }

                }
                deliveryEditAdapter.notifyDataSetChanged();
            }
            else {
                ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(ItemId,"Y");
                for (int j = 0; j < modelBatch.size(); j++) {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(modelBatch.get(j).getBatch_Code());
                    data.setBatch_Date(modelBatch.get(j).getBatch_Date());
                    data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
                    if (modelBatch.get(j).getBatch_Uom().equals("")) {
                        data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
                    } else {
                        data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(modelBatch.get(j).getBatch_Uom()));
                    }
                    data.setBatchUomId(modelBatch.get(j).getBatch_Uom());
//                if(weighingItem.equals("Y")) {
//                    double liQtyFC = Double.parseDouble(FOCTempBatchTableAdapter.getLiQty(modelBatch.get(j).getBatch_Code(), ItemId, modelBatch.get(j).getDspSerialId(), "FC"));
//                    double liQtySL = Double.parseDouble(SalesBatchTableAdapter.getLiQty(modelBatch.get(j).getBatch_Code(), ItemId, modelBatch.get(j).getDspSerialId(), "SL"));
//                    double liQtyFG = Double.parseDouble(FreeGoodTempBatchAdapter.getLiQty(modelBatch.get(j).getBatch_Code(), ItemId, modelBatch.get(j).getDspSerialId()));
//                    double totalSaleQty = liQtyFC + liQtySL + liQtyFG;
//                    double stockQty = Double.parseDouble(modelBatch.get(j).getLiQty());
//                    double sysQty = stockQty - totalSaleQty;
//                    data.setSysQty(String.valueOf(sysQty));
//                }
//                else{
//                    int liQtyFC = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(modelBatch.get(j).getBatch_Code(), ItemId, modelBatch.get(j).getDspSerialId(), "FC"));
//                    int liQtySL = Integer.parseInt(SalesBatchTableAdapter.getLiQty(modelBatch.get(j).getBatch_Code(), ItemId, modelBatch.get(j).getDspSerialId(), "SL"));
//                    int liQtyFG = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQty(modelBatch.get(j).getBatch_Code(), ItemId, modelBatch.get(j).getDspSerialId()));
//                    int totalSaleQty = liQtyFC + liQtySL + liQtyFG;
//                    int stockQty = Integer.parseInt(modelBatch.get(j).getLiQty());
//                    int sysQty = stockQty - totalSaleQty;
                    int liQtyFC = 0;
                    int liQtySL = 0;
                    int liQtyFG = 0;
                    int totalSaleQty = 0;

//                    int stockQty = Integer.parseInt(modelBatch.get(j).getLiQty());
//                    int sysQty = stockQty - totalSaleQty;

                    try {
                        String  liQtyFCS = FOCTempBatchTableAdapter.getLiQty(modelBatch.get(j).getBatch_Code(), ItemId, modelBatch.get(j).getDspSerialId(), "FC");
                        String liQtySLS = SalesBatchTableAdapter.getLiQty(modelBatch.get(j).getBatch_Code(), ItemId, modelBatch.get(j).getDspSerialId(), "SL");
                        String liQtyFGS = FreeGoodTempBatchAdapter.getLiQtyNew(modelBatch.get(j).getBatch_Code(), ItemId, modelBatch.get(j).getDspSerialId(),prmId);
                        if (liQtyFCS != null && !liQtyFCS.isEmpty()) {
                            liQtyFC = (int) Double.parseDouble(liQtyFCS);
                        }
                        if (liQtySLS != null && !liQtySLS.isEmpty()) {
                            liQtySL = (int) Double.parseDouble(liQtySLS);
                        }
                        if (liQtyFGS != null && !liQtyFGS.isEmpty()) {
                            liQtyFG = (int) Double.parseDouble(liQtyFGS);
                        }
                        totalSaleQty = liQtyFC + liQtySL + liQtyFG;
                    } catch (Exception ignored) {}

//            int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
                    int sysQty = 0;
                    try {
                        sysQty = (int) Double.parseDouble(modelBatch.get(j).getLiQty()) - totalSaleQty;
                    } catch (NumberFormatException e) {
                        sysQty = 0; // Handle invalid format if necessary
                    }
                    data.setSysQty(String.valueOf(sysQty));
//                }
                    data.setAdjQty("0");
                    data.setLiQty("0");
                    data.setTransType("FG");
                    data.setDspSerialId(modelBatch.get(j).getDspSerialId());
                    data.setDspDetailId(modelBatch.get(j).getDspDetailId());
                    data.setItemId(ItemId);
                    data.setSpec("Y");
//                if (!String.valueOf(sysQty).equals("0"))
                    batch_list.add(data); //saving data into arraylist

                }
                TemporarySalesBatchTableAdapter.insertAllFgBatchData(batch_list);
                deliveryEditAdapter.notifyDataSetChanged();
            }
            //tvHigherSysQtyUom.setText();


//        if (weighingItem.equals("Y"))
//            updateTotalDecimal();
//         else
            updateTotal();

        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }


    }

    private void initItemsRecylerView( int totalQty) {
        int hQty,lQty;
        if(etHigherUom.getText().toString().equals("")){
            hQty=0;
        }
        else {
            hQty = Integer.parseInt(etHigherUom.getText().toString());
        }
        if(etLowerUom.getText().toString().equals("")){
            lQty=0;
        }
        else {
            lQty=Integer.parseInt(etLowerUom.getText().toString());
        }
        if(hQty>0 ||lQty>0){
            qtyAddedStatus="Y";
        }
        else {
            qtyAddedStatus="N";
            TemporarySalesBatchTableAdapter.deleteDetail();
        }
        rvItems= findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        deliveryEditAdapter = new FGPromoBatchAdapter(this, batch_list,isPage,String.valueOf(totalQty),ItemId,qtyAddedStatus);
        rvItems.setAdapter(deliveryEditAdapter);

        getItemData();
    }
//    private void initItemsRecylerViewDb( double totalQty) {
//        double hQty,lQty;
//        if(etHigherUom.getText().toString().equals("")){
//            hQty=0;
//        }
//        else {
//            hQty = Double.parseDouble(etHigherUom.getText().toString());
//        }
//        if(etLowerUom.getText().toString().equals("")){
//            lQty=0;
//        }
//        else {
//            lQty=Double.parseDouble(etLowerUom.getText().toString());
//        }
//        if(hQty>0 ||lQty>0){
//            qtyAddedStatus="Y";
//        }
//        else {
//            qtyAddedStatus="N";
//        }
//        rvItems= findViewById(R.id.rv_items);
//        setCustomerLayoutManager();
//        deliveryEditAdapter = new FGPromoBatchAdapter(this, batch_list,isPage,String.valueOf(totalQty),ItemId);
//        rvItems.setAdapter(deliveryEditAdapter);
//    }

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
//        try {
        // sp_Reason.setSelection(0);
//        String upc = "";
//        String uomName = "";
//        int total = 0;
//        int adjTotal = 0;
//        int picQtyAdj = 0,picLowerAdj=0;
//        int picQty = 0,picLowerQty=0;
//
//        for (int i = 0; i < batch_list.size(); i++) {
//            total = total + Integer.parseInt(batch_list.get(i).getLiQty());
//            adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
//            batch_list.get(i).getLiQty();
//        }
//        tvHigherDelQty.setText(String.valueOf(total));
//
//        String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
//        //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
//        uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
//        if (sysHUom.equals(uomId)) {
//            higheruomqty = total;
//            HigherUOMname = uomName;
//            HigherUOMnameId = uomId;
//
//            hloweruomqty = 0;
//            LowerUOMname = "";
//            LowerUOMnameId = "";
//
//            Adjhigheruomqty = adjTotal;
//            AdjHigherUOMname = uomName;
//            AdjHigherUOMnameId = uomId;
//
//            Adjhloweruomqty = 0;
//            AdjLowerUOMname = "";
//            AdjLowerUOMnameId = "";
//        } else {
//            int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
//            picQty = total / uomUpc;
//            picLowerQty = total % uomUpc;
//            picQtyAdj = adjTotal / uomUpc;
//            picLowerAdj = adjTotal % uomUpc;
//            higheruomqty = picQty;
//            HigherUOMname = sysHUomName;
//            HigherUOMnameId = sysHUom;
//            hloweruomqty = picLowerQty;
//            LowerUOMname = RouteItemsSelUOMTableAdapter.getUomName(ItemId,sysLUom);
////            LowerUOMname = sysLUom;
//            LowerUOMnameId = sysLuomId;
//            Adjhigheruomqty = picQtyAdj;
//            AdjHigherUOMname = sysHUomName;
//            AdjHigherUOMnameId = sysHUom;
//
//            Adjhloweruomqty = picLowerAdj;
//            AdjLowerUOMname = LowerUOMname;
//            AdjLowerUOMnameId =sysLuomId;
//
//        }
//        if (higheruomqty==0){
//            tvHDelUom.setVisibility(View.GONE);
//            tvHigherDelQty.setVisibility(View.GONE);
//        }
//        else{
//            tvHDelUom.setVisibility(View.VISIBLE);
//            tvHigherDelQty.setVisibility(View.VISIBLE);
//            tvHDelUom.setText(HigherUOMname + " : ");
//            tvHigherDelQty.setText(String.valueOf(higheruomqty));
//        }
//        if (hloweruomqty == 0) {
//            tvLDelUom.setVisibility(View.GONE);
//            tvLDelUomVal.setVisibility(View.GONE);
//        } else {
//            tvLDelUom.setVisibility(View.VISIBLE);
//            tvLDelUomVal.setVisibility(View.VISIBLE);
//            tvLDelUom.setText(LowerUOMname + " : ");
//            tvLDelUomVal.setText(String.valueOf(hloweruomqty));
//        }
//
//        if (!isDataChangeInAddNew()) {
//            sp_Reason.setEnabled(false);
//            sp_Reason.setAlpha(0.5f);
//        } else {
//            sp_Reason.setEnabled(true);
//            sp_Reason.setAlpha(1.0f);
//        }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }

    }

    @Override
    public void updateTotalDecimal() {
//        try {
//        String upc = "";
//        String uomName = "";
//        double total = 0.0;
//        double adjTotal = 0.0;
//        double picQtyAdj = 0.0,picLowerAdj=0.0;
//        double picQty = 0.0,picLowerQty=0.0;
//
//        for (int i = 0; i < batch_list.size(); i++) {
//            total = total + Double.parseDouble(batch_list.get(i).getLiQty());
//            adjTotal = adjTotal + Double.parseDouble(batch_list.get(i).getAdjQty());
//            batch_list.get(i).getLiQty();
//        }
//        tvHigherDelQty.setText(String.valueOf(total));
//
//        String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
//        //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
//        uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
//        if (sysHUom.equals(uomId)) {
//            higheruomqtyDb = total;
//            HigherUOMname = uomName;
//            HigherUOMnameId = uomId;
//
//            hloweruomqty = 0;
//            LowerUOMname = "";
//            LowerUOMnameId = "";
//
//            AdjhigheruomqtyDb = adjTotal;
//            AdjHigherUOMname = uomName;
//            AdjHigherUOMnameId = uomId;
//
//            Adjhloweruomqty = 0;
//            AdjLowerUOMname = "";
//            AdjLowerUOMnameId = "";
//        } else {
//            double uomUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
//            picQty = total / uomUpc;
//            picLowerQty = total % uomUpc;
//            picQtyAdj = adjTotal / uomUpc;
//            picLowerAdj = adjTotal % uomUpc;
//            higheruomqtyDb = picQty;
//            HigherUOMname = sysHUomName;
//            HigherUOMnameId = sysHUom;
//            hloweruomqtyDb = picLowerQty;
//            LowerUOMname = sysLUom;
//            LowerUOMnameId = sysLuomId;
//            AdjhigheruomqtyDb = picQtyAdj;
//            AdjHigherUOMname = sysHUomName;
//            AdjHigherUOMnameId = sysHUom;
//
//            AdjhloweruomqtyDb = picLowerAdj;
//            AdjLowerUOMname = LowerUOMname;
//            AdjLowerUOMnameId =sysLuomId;
//
//        }
//        if (higheruomqtyDb==0){
//            tvHDelUom.setVisibility(View.GONE);
//            tvHigherDelQty.setVisibility(View.GONE);
//        }
//        else{
//            tvHDelUom.setVisibility(View.VISIBLE);
//            tvHigherDelQty.setVisibility(View.VISIBLE);
//            tvHDelUom.setText(HigherUOMname + " : ");
//            tvHigherDelQty.setText(String.valueOf(higheruomqtyDb));
//        }
//        if (hloweruomqtyDb == 0) {
//            tvLDelUom.setVisibility(View.GONE);
//            tvLDelUomVal.setVisibility(View.GONE);
//        } else {
//            tvLDelUom.setVisibility(View.VISIBLE);
//            tvLDelUomVal.setVisibility(View.VISIBLE);
//            tvLDelUom.setText(LowerUOMname + " : ");
//            tvLDelUomVal.setText(String.valueOf(hloweruomqtyDb));
//        }
//
//        if (!isDataChangeInAddNew()) {
//            sp_Reason.setEnabled(false);
//            sp_Reason.setAlpha(0.5f);
//        } else {
//            sp_Reason.setEnabled(true);
//            sp_Reason.setAlpha(1.0f);
//        }//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }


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

    private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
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
}