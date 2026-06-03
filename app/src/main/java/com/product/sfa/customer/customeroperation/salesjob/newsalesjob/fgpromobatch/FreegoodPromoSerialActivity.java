package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.fgpromobatch;

import android.annotation.TargetApi;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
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
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.freegoodinvoice.salesbatch.FreeGoodSerialAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesSerialTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.freegoodinvoice.salesbatch.serialListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadin.loadindetails.StockSerialTableAdapter;
import com.product.sfa.merchandising.ItemPricing.PriceChangeDataModel;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialSalesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporarySalesRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class FreegoodPromoSerialActivity extends AppCompatActivity implements BatchTotal, serialListener,CustomAlertDialog.OnAlertButtonClickListeners{

    View inventView;
    RelativeLayout rl1;
    ImageView ivBack,ivSearch, ivClear, ivFilter,ivHigherPlus,ivHigherMinus,ivLowerPlus,ivLowerMinus;
    EditText etSearch,etHigherUom,etLowerUom;
    TextView tvTitle,tvNodata,tvHigherDelQty,tvhigherSysQty,tvLowerSysQty,tvHigherSysQtyUom,tvLowerSysQtyUom,tvTotalCount;
    int totalCount=0;
    RelativeLayout rlBack,rlLowerUom,rlHigherUom,rlLowerSection;
    TextView tvHigherUom,tvLowerUom,tvActivityTitle,tvSpec, tvNoData,tvItemCode,tvItemName,tvVanStockHuomName,tvVanStockLuomName,tvVanStockHuomQty,tvVanStockLUomQty, tvTotalPc,tvMinVal,tvMaxVal,tvHSellingPrice;
    TextView tvHUomPriceRange,tvTotalAmount,tvSelHiCs,etHigherPrice,etCaseQty,tvLSellingPrice,tvLUomPriceRange,tvSelHiPc,etLowerPrice,etPieceQty,tvPriceUpdateRange;
    TextView tvMustSell,tvPromo;
    ImageView iv_un_checked;
    ProgressBar progressBar;
    TextView tvType,tvLocation,tvHDelUom,tvLDelUom,tvLDelUomVal,tvItemDesc,tvTotalCaseQty,tvTotalPieceQty;
    String ItemCode,ItemName,Type,Location,ItemId,isPage,position,ItemDesc,qtyAddedStatus="",prm_eligibility="";
    String Index,status;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem,sysHUom,sysHUomName,sysHQty,sysLUom,sysLuomId,sysLQty,approvalStatus;
    String LowerUOMname =" ",LowerUOMnameId =" ",lineNumber,lowerUpc,higherUpc;
    int higheruomqty;
    int hloweruomqty;

    View albView;
    CardView cvCase,cvPiece,cvPromoDetail;
    Button btnConfirm,btDone;
    String Checked  = "N";
    String itemId,itemCode,itemName,sysHuomName,sysHuomId,sysHqty,sysLuom,sysLqty,totalPiece,
            vanStockHuom,vanStockLuom,vanStockHqty,vanStockLqty,hLimit,lLimit,totEnteredPc, customer_id,payType,item_image,
            mustsell,promo,hUomUpc="",lUomUpc="",prmId;
    Spinner spHigherUom,spLowerUom;
    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spLUomList = new ArrayList<>();
    SpinnerAdapterUOM spHUomAdapter;
    SpinnerAdapterUOM spLUomAdapter;
    ImageView rlHigherPlusIv,rlHigherMinusIv;
    ImageView rlLowerPlusIv,rlLowerMinusIv,ivImage;
    boolean hUomFlag = false,lUomFlag=false;
    LinearLayout liHigherPlusIv,liHigherMinusIv,liLowerPlusIv,liLowerMinusIv;
    double hPrice,lPrice;
    double csHuomHigherPercent=0.0,csHuomLowerPercent=0.0,csLuomHigherPercent=0.0,csLuomLowerPercent=0.0;
    int totalCount1=0;
    private ArrayList<BatchArrayList> serial_batch_List = new ArrayList<>();
    private ArrayList<BatchArrayList> serial_batch_List_done = new ArrayList<>();
    private ArrayList<BatchArrayList> temp_list = new ArrayList<>();
    private ArrayList<PromotionListDataModel> pomotionList = new ArrayList<>();
    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,reasonId="",totalpieceqty="";
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ";
    int Adjhigheruomqty;
    int Adjhloweruomqty ;

    RecyclerView rvItems;

    RelativeLayout rlHeaader;
    private FreeGoodSerialAdapter serial_batch_Adapter;
    //
    String HigherUOMnameAdj =" ",sysHigherQty,sysLowerQty,sysHigherUom,sysLowerUom,sysHigherUomName;
    String HigherUOMnameid =" ",HigherUOMnameidAdj =" ";
    String LowerUOMnameAdj =" ";
    String LowerUOMnameid =" ",LowerUOMnameidAdj =" ";
    int higheruomqtyAdj;
    int hloweruomqtyAdj;
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SalesBatchTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        ReasonTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        StockBatchTableAdapter.init(this);
        PriceChangeTempTableAdapter.init(this);
        PromotionTableAdapter.init(this);
        SalesSerialTableAdapter.init(this);
        StockSerialTableAdapter.init(this);
        TempSerialSalesTableAdapter.init(this);
        TemporarySalesRequestTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        TempSerialSalesTableAdapter.deleteDetail();
        setContentView(R.layout.activity_freegood_promo_serial);
        getIntentValues();
        cast();

        initValuesToViews();
        initItemsRecylerView(0);



        TempSerialSalesTableAdapter.deleteDetail();
        SalesBatchTableAdapter.resetRemaining(ItemId,"S","N","FG");
        if( !(SalesBatchTableAdapter.getFgCount(ItemId,"FG",prmId)>0)){
            ArrayList<BatchArrayList> list = StockBatchTableAdapter.getAllBatchDataAllForSerialFG(ItemId, "S",prmId);
            SalesBatchTableAdapter.insertAllBatchData(list);
        }


        ArrayList<BatchArrayList> model1 = SalesBatchTableAdapter.getAllFGSerialDataNewcheckedData(ItemId,"S","FG",prmId);
        TempSerialSalesTableAdapter.insertAllBatchDataUpdatedFreegood(model1);

        iv_un_checked.setEnabled(false);
        iv_un_checked.setAlpha(0.5f);
        Checked = "N";
        iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));

        initItemsRecylerView(0);
        listeners();
        rvItems.scrollToPosition(0);
        getRequestHeaderDataPagination(1,"normal");
        //  PriceChangeTempTableAdapter.deletePriceChangeTable();


    }
    @Override
    protected void onResume() {
        super.onResume();
//        getItemData();

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemName = getIntent().getStringExtra("ItemName");
            Type = getIntent().getStringExtra("Type");
            ItemId = getIntent().getStringExtra("ItemId");
            position = getIntent().getStringExtra("position");
            Index = (getIntent().getStringExtra("Index"));
            dspId = (getIntent().getStringExtra("dspId"));
            weighingItem = (getIntent().getStringExtra("weighingItem"));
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
            totalpieceqty = (getIntent().getStringExtra("totalpieceqty"));
            sysLuomId = (getIntent().getStringExtra("sysLuomId"));
            //totalPiece = (getIntent().getStringExtra("totalPiece"));
            totalPiece = (getIntent().getStringExtra("totalpieceqty"));
            lowerUpc = (getIntent().getStringExtra("lowerUpc"));
            higherUpc = (getIntent().getStringExtra("higherUpc"));
            customer_id = (getIntent().getStringExtra("customer_id"));
            prm_eligibility = (getIntent().getStringExtra("prm_eligibility"));
            prmId = (getIntent().getStringExtra("prmId"));


        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }


    private void cast() {
        try {
            inventView = findViewById(R.id.abl_customer_selection);
            rl1 = inventView.findViewById(R.id.rl_title);
            rlBack = inventView.findViewById(R.id.rl_back);
            iv_un_checked = findViewById(R.id.iv_un_checked);
            tvTitle = inventView.findViewById(R.id.tv_activity_title);
            tvNodata = findViewById(R.id.tv_nodata);
            tvHigherDelQty = findViewById(R.id.tv_total_load_qty_Uom_count);
            tvHDelUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvLDelUom = findViewById(R.id.tv_total_load_qty_Uom1);
            tvLDelUomVal = findViewById(R.id.tv_total_load_qty_Uom_count1);
            btDone = findViewById(R.id.btn_done_dispatch_edit);
            tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
            tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
//        tvItemDesc = findViewById(R.id.tv_item_desc_delivery_edit);
            //tvType = findViewById(R.id.tv_trans_load_in_details_adapter);
            // tvLocation = findViewById(R.id.tv_trans_type_load_in_details_adapter);
            //sp_Reason = findViewById(R.id.sp_Reason);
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
            progressBar = new ProgressBar(this);
            spHigherUom = findViewById(R.id.sp_higher_uom);
            spLowerUom = findViewById(R.id.sp_lower_uom);
            spHUomList = new ArrayList<>();
            spLUomList = new ArrayList<>();
            rlLowerUom = findViewById(R.id.cv_dz_spinner_return_activity);
            rlHigherUom = findViewById(R.id.cv_cs_spinner);
            rlLowerSection = findViewById(R.id.ll_return_qty2);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }

    }
    private void initValuesToViews(){
//        try {
        tvTitle.setText(R.string.Freegood_Item_Detail);
        tvItemName.setText(ItemName);
        tvItemCode.setText(ItemCode);
//        tvItemDesc.setText(ItemDesc);
        tvHigherUom.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom));
        tvLowerUom.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId));
        if(Integer.parseInt(sysHQty)>0) {
            etHigherUom.setText(sysHQty);
        }
        if(Integer.parseInt(sysLQty)>0) {
            etLowerUom.setText(sysLQty);
        }
        updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
        uomList.clear();
        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemId));
        setHigherUomSpinner();

    }
    //    private void updateTotalPieces(String higherqty,String lowerQty){
//        int totalQty=0,totalQtyLower=0;
//        String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
//        if (!higherqty.equals("") && Integer.parseInt(higherqty)>0) {
//            totalQty = Integer.parseInt(higherqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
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
//        if (!lowerQty.equals("") && Integer.parseInt(lowerQty)>0) {
////            totalQtyLower = Integer.parseInt(lowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId));
//            totalQtyLower = Integer.parseInt(lowerQty);
//
//
//            tvTotalPieceQty.setVisibility(View.GONE);
//
//            tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty);
//
////            if (sysLuomId.equals(uomId)) {
////
////                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " +lowerQty);
////            } else {
//
//            tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + lowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//
////            }
//
//        }
//        else {
//            tvTotalPieceQty.setVisibility(View.GONE);
//        }
//        totalCount = totalQty+totalQtyLower;
//        if(totalCount>0){
//            tvTotalCount.setVisibility(View.VISIBLE);
//            tvTotalCount.setText(getResources().getString(R.string.Total_Qty)+String.valueOf(totalCount));
//        }
//        else {
//            tvTotalCount.setVisibility(View.GONE);
//        }
//
//        initItemsRecylerView(totalCount);
//        Log.d("etHigherUom", String.valueOf(etHigherUom.getText()));
//        Log.d("etLowerUom", String.valueOf(etLowerUom.getText()));
//        if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && ( String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0")))
//            getItemData();
//    }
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
//            totalQtyLower = Integer.parseInt(lowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId));
            totalQtyLower = Integer.parseInt(lowerQty);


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
//        if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && ( String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0")))
////            getItemData();
//            getRequestHeaderDataPagination(1,"normal");
    }

    private void initItemsRecylerView(int totalQty) {
        int hQty,lQty;
        if(etHigherUom.getText().toString().equals("")){
            hQty=0;
        }
        else {
            hQty = Integer.parseInt(etHigherUom.getText().toString());
        }
        if(etLowerUom.getText().toString().equals("") ){
            lQty=0;
        }
        else {
            lQty=Integer.parseInt(etLowerUom.getText().toString());
        }
        if(hQty>0 ||lQty>0){
            qtyAddedStatus="Y";
            iv_un_checked.setEnabled(true);
            iv_un_checked.setAlpha(1.0f);
        }
        else {
            qtyAddedStatus="N";
            iv_un_checked.setEnabled(false);
            iv_un_checked.setAlpha(0.5f);
            TempSerialSalesTableAdapter.deleteDetail();

        }
//        rvItems= findViewById(R.id.rv_items);
//        setCustomerLayoutManager();
//        deliveryEditAdapter = new SalesBatchAdapter(this, batch_list,weighingItem,isPage,qtyAddedStatus,totalQty);
//        rvItems.setAdapter(deliveryEditAdapter);
        rvItems= findViewById(R.id.rv_items);
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvItems.setLayoutManager(layoutManager);
        serial_batch_Adapter = new FreeGoodSerialAdapter(this, serial_batch_List,"",isPage,qtyAddedStatus,totalQty);
        rvItems.setAdapter(serial_batch_Adapter);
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
    private void getRequestHeaderDataPagination(int count,String type) {

        if (type.equals("normal")) {
            serial_batch_List.clear();
        }
        ArrayList<BatchArrayList> modelNew = SalesBatchTableAdapter.getAllFGSerialataPaginationSerialforPromo(ItemId,count,"S",prmId);
        if(modelNew.size()>0) {
            for (int i = 0; i < modelNew.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(modelNew.get(i).getBatch_Code());
                data.setBatch_Date(modelNew.get(i).getBatch_Date());
                data.setChecked(modelNew.get(i).getChecked());
                data.setDspSerialId(modelNew.get(i).getDspSerialId());
                data.setTransType(modelNew.get(i).getTransType());
                data.setLiQty(modelNew.get(i).getLiQty());
                data.setItemId(modelNew.get(i).getItemId());
//                if(modelNew.get(i).getChecked().equals("Y"))
//                {
//                    TempSerialSalesTableAdapter.insertAllBatchDataSales(ItemId,modelNew.get(i).getBatch_Code(),modelNew.get(i).getDsp_serial_id(),modelNew.get(i).getLiQty(),modelNew.get(i).getChecked());
//                }
                serial_batch_List.add(data);
            }
            serial_batch_Adapter.notifyDataSetChanged();
            updateTotal();
        }
//        else {
//            ArrayList<BatchArrayList> list = StockBatchTableAdapter.getAllBatchDataPaginationForSerialPromo(ItemId,"S",count);
//            for (int i = 0; i < list.size(); i++) {
//                BatchArrayList model = new BatchArrayList();
//                model.setBatch_Code(list.get(i).getBatch_Code());
//                model.setBatch_Date(list.get(i).getBatch_Date());
//                model.setChecked(list.get(i).getIsChecked());
//                model.setSpec(list.get(i).getSpec());
//                model.setItemId(ItemId);
//                model.setTransType("FG");
//                model.setDspSerialId(list.get(i).getDspSerialId());
//                model.setLiQty("0");
//                if (!list.get(i).getLiQty().equals("0"))
//                    serial_batch_List.add(model);
//            }
//            SalesBatchTableAdapter.insertAllBatchData(serial_batch_List);
//
//
//            serial_batch_Adapter.notifyDataSetChanged();
//        }
    }

    private void getItemData() {
        serial_batch_List.clear();
        try{
            ArrayList<BatchArrayList> modelNew = SalesBatchTableAdapter.getAllBatchDataSerialforPromo(ItemId);
            if(modelNew.size()>0) {
                for (int i = 0; i < modelNew.size(); i++) {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(modelNew.get(i).getBatch_Code());
                    data.setBatch_Date(modelNew.get(i).getBatch_Date());
                    data.setChecked(modelNew.get(i).getChecked());
                    data.setDspSerialId(modelNew.get(i).getDspSerialId());
                    data.setTransType(modelNew.get(i).getTransType());
                    data.setLiQty(modelNew.get(i).getLiQty());
                    serial_batch_List.add(data);
                }
                serial_batch_Adapter.notifyDataSetChanged();
                updateTotal();
            }
            else {
                ArrayList<BatchArrayList> list = StockBatchTableAdapter.getAllBatchDataForSerialPromo(ItemId,"S");
                for (int i = 0; i < list.size(); i++) {
                    BatchArrayList model = new BatchArrayList();
                    model.setBatch_Code(list.get(i).getBatch_Code());
                    model.setBatch_Date(list.get(i).getBatch_Date());
                    model.setChecked(list.get(i).getIsChecked());
                    model.setSpec(list.get(i).getSpec());
                    model.setItemId(ItemId);
                    model.setTransType("FG");
                    model.setDspSerialId(list.get(i).getDspSerialId());
                    model.setLiQty("0");
                    if (!list.get(i).getLiQty().equals("0"))
                        serial_batch_List.add(model);
                }
                SalesBatchTableAdapter.insertAllBatchData(serial_batch_List);


                serial_batch_Adapter.notifyDataSetChanged();
            }

        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }

    }
    private String getStatus() {
        // if qty is adjusted status should be 'D', if no qty is altered status should be 'LD'
        String flag = "N";
        try {
            for (int i = 0; i < serial_batch_List.size(); i++) {
                if (serial_batch_List.get(i).getChecked().equals("Y")) {
                    flag = "Y";
                    break;
                }
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
        return flag;
    }


    @Override
    public void updateTotal() {
        try {
            String uomName = "";
            int adjTotal = 0;
            ArrayList<BatchArrayList> list = new ArrayList<>();
//            for (int i = 0; i < serial_batch_List.size(); i++) {
//                BatchArrayList model1 = serial_batch_List.get(i);
//                if (model1.getChecked().equals("Y")) {
//                    list.add(model1);
//                }
//            }
//            Integer totalAdj = serial_batch_List.size() - list.size();
            //int totalpc=Integer.parseInt(totalPiece);




            try {


                int hQty = 0, lQty = 0;

                //if (etCaseQty.getText().toString().equals("")) {
                if (etHigherUom.getText().toString().equals("")) {
                    hQty = 1;
                    higheruomqty = 0;
                }
                if (etPieceQty.getText().toString().equals("")) {
                    lQty = 1;
                    hloweruomqty = 0;
                }

            }
            catch (Exception ex)
            {

            }

            //totalPiece=String.valueOf(SalesBatchTableAdapter.getCountfgrem(ItemId,"FG"));
            int totalpc=SalesBatchTableAdapter.getCountfgremNew(ItemId,"FG","S",prmId);
            int adj= TempSerialSalesTableAdapter.getCountNew(ItemId);
            Integer totalFinal = (totalpc)-adj;
            Integer totalAdj = adj;
            adjTotal=adj;

            if(adj==totalpc){

                Checked = "Y";
                iv_un_checked.setImageDrawable(getDrawable(R.drawable.selected));

            }
            else {
                Checked = "N";
                iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));

            }

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemId));
            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
            uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
//            if (sysHUom.equals(uomId)) {
//                higheruomqty = totalAdj;
//                HigherUOMname = uomName;
//                HigherUOMnameid = uomId;
//
//                hloweruomqty = 0;
//                LowerUOMname = "";
//                LowerUOMnameid = "";
//
//                Adjhigheruomqty = totalAdj;
//                AdjHigherUOMname = uomName;
//                AdjHigherUOMnameId = uomId;
//
//                Adjhloweruomqty = 0;
//                AdjLowerUOMname = "";
//                AdjLowerUOMnameId = "";
//            } else {

            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalAdj));
            higheruomqty = Integer.parseInt(returnArrayH[1]);
            HigherUOMname = returnArrayH[3];
            HigherUOMnameid = returnArrayH[0];
            hUomUpc = returnArrayH[4];

            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
            hloweruomqty = Integer.parseInt(returnArrayL[1]);
            LowerUOMname = returnArrayL[3];
            LowerUOMnameid = returnArrayL[0];
            lUomUpc=returnArrayL[4];
            if (hloweruomqty > 0) {
                tvHDelUom.setVisibility(View.VISIBLE);
                tvHDelUom.setText(HigherUOMname + ":" + higheruomqty + " " + LowerUOMname + ":" + hloweruomqty);
            } else {
                tvHDelUom.setVisibility(View.VISIBLE);
                tvHDelUom.setText(HigherUOMname + ":" + higheruomqty);
            }
            //tvPcCount.setVisibility(View.GONE);
            String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(totalAdj));
            higheruomqtyAdj = Integer.parseInt(returnArrayHAdj[1]);
            HigherUOMnameAdj = returnArrayHAdj[3];
            HigherUOMnameidAdj = returnArrayHAdj[0];

            String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
            hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
            LowerUOMnameAdj = returnArrayLAdj[3];
            LowerUOMnameidAdj = returnArrayLAdj[0];
//            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
    }



    @Override
    protected void onDestroy() {
        if (progressBar != null && progressBar.isShowing()) {
            progressBar.dismiss();
        }
        super.onDestroy();
    }

    @Override
    public void updateTotalDecimal() {

    }



    private void listeners() {
        rlBack.setOnClickListener(v -> {


            finish();

        });
//        rl1.setOnClickListener(view -> {
//            Intent intent = new Intent("backClick");
//            intent.putExtra("isBatch", "Y");
//            sendBroadcast(intent);
//            finish();
//        });

        iv_un_checked.setOnClickListener(new View.OnClickListener() {
            @TargetApi(Build.VERSION_CODES.N)
            @Override
            public void onClick(View v) {
                try {
                    if (Checked.equals("N")) {
                        if (!(isFinishing()) && !progressBar.isShowing()) {
                            progressBar.setCancelable(false);
                            progressBar.show();
                        }
                        new Handler().postDelayed(() -> {
                            try {


                                Checked = "Y";
                                iv_un_checked.setImageDrawable(getDrawable(R.drawable.selected));


//                                SalesBatchTableAdapter.UpdateCheckedStatus(ItemId,"S",Checked,"FG");
                                ArrayList<BatchArrayList> model1 = SalesBatchTableAdapter.getAllBatchDataFGNew(ItemId,"S",prmId);
                                TempSerialSalesTableAdapter.insertAllBatchDataUpdatedFreegoodNew(model1,Checked);
//                                for (int i = 0; i < serial_batch_List.size(); i++) {
//                                    BatchArrayList model = serial_batch_List.get(i);
//                                    model.setChecked("N");
//                                }
//                                serial_batch_List.forEach(model -> model.setChecked("Y"));
//                                serial_batch_Adapter.notifyDataSetChanged();
                                getRequestHeaderDataPagination(1,"normal");

                                checkedCount();
                                updateTotal();
                            } finally {
                                // Hide ProgressBar after execution
                                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                    progressBar.dismiss();
                                }
                            }
                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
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




//                                SalesBatchTableAdapter.UpdateCheckedStatus(ItemId,"S",Checked,"FG");
                                //ArrayList<BatchArrayList> model1 = SalesBatchTableAdapter.getAllBatchData(ItemId,"S");
                                ArrayList<BatchArrayList> model1 = SalesBatchTableAdapter.getAllBatchDataFGNew(ItemId,"S",prmId);
                                TempSerialSalesTableAdapter.insertAllBatchDataUpdatedFreegoodNew(model1,Checked);
                                // TempSerialSalesTableAdapter.deleteDetail();
//                                for (int i = 0; i < serial_batch_List.size(); i++) {
//                                    BatchArrayList model = serial_batch_List.get(i);
//                                    model.setChecked("Y");
//                                }
//
                                getRequestHeaderDataPagination(1,"normal");
                                checkedCount();
                                updateTotal();
                            } finally {
                                // Hide ProgressBar after execution
                                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                    progressBar.dismiss();
                                }
                            }
                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        }, 500); // Optional delay



                    }

//                        else {
//
//                            Checked = "N";
//                            iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
//                            ArrayList<SerialBatchDataModel> list = new ArrayList<>();
//                            for (int i = 0; i < serial_batch_List.size(); i++) {
//                                BatchArrayList model = serial_batch_List.get(i);
//                                model.setChecked("N");
//                                TempSerialSalesTableAdapter.insertAllBatchData(itemId,serial_batch_List.get(i).getBatch_Code(),serial_batch_List.get(i).getDspSerialId());
//                            }
//
//                            serial_batch_Adapter.notifyDataSetChanged();
//                            checkedCount();
//                            updateTotal();
//                        }
                } catch (Exception e) {
                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                }
            }
        });
//        ivHigherPlus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                {
//
//                    if (etHigherUom.getText().length() > 0) {
//                        int val = Integer.parseInt(etLowerUom.getText().toString());
//                        if (etHigherUom.getText().length() > 0) {
//                            if (Integer.parseInt(totalPiece) > Integer.parseInt(etHigherUom.getText().toString())) {
//                                val = Integer.parseInt(etHigherUom.getText().toString());
//                                val = val + 1;
//                                etHigherUom.setText(String.valueOf(val));
//
//                            } else {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Maximum_allowed_freegood_qty),
//                                        getResources().getString(R.string.ok), "", "", "");
//                                //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                            }
//                        } else {
//                            etHigherUom.setText("0");
//                        }
//                        updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
////
//                    }
//                }
//            }
//        });

        ivHigherPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String higherUomText = etHigherUom.getText().toString().trim();
                int val = higherUomText.isEmpty() ? 0 : Integer.parseInt(higherUomText);

                if (Double.parseDouble(totalPiece) > val || prm_eligibility.equals("V")) {
                    val += 1;
                    etHigherUom.setText(String.valueOf(val));
                } else {
                    showAlertDialog(getResources().getString(R.string.alert),
                            getResources().getString(R.string.Maximum_allowed_freegood_qty),
                            getResources().getString(R.string.ok), "", "", "");
                }

                updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
            }
        });

        ivHigherMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {
                    if (etHigherUom.getText().length() > 0) {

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
                        updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
                    } else {
                        etHigherUom.setText("");
                        updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());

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
                        if (etHigherUom.getText().length() > 0) {
                            if (Double.parseDouble(totalPiece) > Double.parseDouble(etLowerUom.getText().toString()) || prm_eligibility.equals("V")) {
                                val = Integer.parseInt(etLowerUom.getText().toString());
                                val = val + 1;
                                etLowerUom.setText(String.valueOf(val));

                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Maximum_allowed_freegood_qty),
                                        getResources().getString(R.string.ok), "", "", "");
                                //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            etLowerUom.setText("0");
                        }
                        updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
//
                    }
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
                        updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
                    } else {
                        etLowerUom.setText("");
                        updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());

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

                try {
                    if (totalPiece == null) {
                        totalPiece = "0";
                    }
                }
                catch (Exception ex)
                {
                    totalPiece = "0";
                }
                if (etHigherUom.getText().toString().equals("")) {

                }
                else if (!etLowerUom.getText().toString().equals("") && Double.parseDouble(etLowerUom.getText().toString()) > 0) {
                    if (Double.parseDouble(etHigherUom.getText().toString()) > Double.parseDouble(totalPiece)) {

                        etHigherUom.setText(totalPiece);
                        int pos = etHigherUom.getText().length();
                        etHigherUom.setSelection(pos);
                    }

                }
                else if(((Double.parseDouble(String.valueOf(etHigherUom.getText().toString())) * Double.parseDouble(higherUpc)) <= Double.parseDouble(totalPiece))  || prm_eligibility.equals("V"))
                {
                    updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
                }
                else if(((Double.parseDouble(String.valueOf(etHigherUom.getText().toString())) * Double.parseDouble(higherUpc)) > Double.parseDouble(totalPiece)))
                {

                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van),
                            getResources().getString(R.string.ok),"", "","");
                    //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                    tvTotalCaseQty.setVisibility(View.GONE);
                    tvTotalPieceQty.setVisibility(View.GONE);
                    tvTotalCount.setVisibility(View.GONE);
                    etHigherUom.setText("0");
                    etHigherUom.setSelection(etHigherUom.getText().length());
                    updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());

                }
                else {

                }
//                updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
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
                else if (!etHigherUom.getText().toString().equals("") && Double.parseDouble(etHigherUom.getText().toString()) > 0) {
                    double VsPieceVal = Double.parseDouble(totalPiece) - (Double.parseDouble(etHigherUom.getText().toString()) * Double.parseDouble(higherUpc));
                    if(((Double.parseDouble(String.valueOf(etLowerUom.getText().toString())) * Double.parseDouble(lowerUpc)) <= VsPieceVal) || prm_eligibility.equals("V")){


                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Maximum_allowed_freegood_qty),
                                getResources().getString(R.string.ok),"", "","");
                        //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                        etLowerUom.setText("");
                        etLowerUom.setSelection(etLowerUom.getText().length());

                    }
                }
                else if ((((Double.parseDouble(etLowerUom.getText().toString())) * Double.parseDouble(lowerUpc)) < Double.parseDouble(totalPiece)))
                {


                }
                else if ((Double.parseDouble(etLowerUom.getText().toString()) * Double.parseDouble(lowerUpc)) > Double.parseDouble(totalPiece) && !prm_eligibility.equals("V"))
                {
                    showAlertDialog(getResources().getString(R.string.alert),  getResources().getString(R.string.Maximum_allowed_freegood_qty),
                            getResources().getString(R.string.ok),"", "","");
                    // Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();

                    etLowerUom.setText("");
                    etLowerUom.setSelection(etLowerUom.getText().length());
                }
                else
                {

                }
                updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());

            }
        });



        btDone.setOnClickListener(new View.OnClickListener() {
            int liQty = 0;
            int adjQty = 0;

            @Override
            public void onClick(View v) {
//                try {


                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new Handler().postDelayed(() -> {
                    try {
                        String uomUpc = RouteItemsSelUOMTableAdapter.getPrdUomUpc(ItemId, sysHUom);
                        int completeFlag = 0;
                        int csQty = 0;
                        int pcQty = 0;

                        try {
                            csQty = Integer.parseInt(etHigherUom.getText().toString().trim().isEmpty() ? "0" : etHigherUom.getText().toString().trim());
                            pcQty = Integer.parseInt(etLowerUom.getText().toString().trim().isEmpty() ? "0" : etLowerUom.getText().toString().trim());
                        } catch (NumberFormatException e) {
                            csQty = 0;
                            pcQty = 0;
                        }

//                    if (getTotalBatchQty(uomUpc)) {
//                        completeFlag = 1;
//                    } else {
//                        completeFlag = 0;
//                    }
//
//                if (completeFlag == 1) {
                        SalesBatchTableAdapter.UpdateFGCheckedStatus(ItemId,"S","N","FG","0",prmId);
                        // SalesBatchTableAdapter.UpdateCheckedStatus(ItemId,"S","N","FG");
                        if(getTotalCount()){

                            serial_batch_List_done.clear();
                            serial_batch_List_done=TempSerialSalesTableAdapter.getAllBatchData(ItemId);


                            // SalesBatchTableAdapter.UpdateCheckedStatus(ItemId,"S","N","FG");
                            for (int i = 0; i < serial_batch_List_done.size(); i++) {
//                            if (serial_batch_List.get(i).getChecked().equals("Y")) {
                                liQty = 1;
                                adjQty = 0;
//                            } else {
//                                liQty = 0;
//                                adjQty = 1;
//                            }

                                // SalesSerialTableAdapter.updateSerial(serial_batch_List.get(i).getChecked(), serial_batch_List.get(i).getBatch_Code(), HigherUOMnameid, liQty, String.valueOf(adjQty));
                                SalesBatchTableAdapter.update_Total_qty_serial_promofreegood(serial_batch_List_done.get(i).getBatch_Code(), serial_batch_List_done.get(i).getLiQty(), serial_batch_List_done.get(i).getDspSerialId(),serial_batch_List_done.get(i).getChecked(),"FG",prmId);
                            }


                            Intent intent = new Intent();
                            //   intent.putExtra("Huom", HigherUOMnameId);
                            intent.putExtra("Huom", sysHUom);
                            //   intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                        intent.putExtra("HuomVal", etHigherUom.getText().toString().trim());
                            intent.putExtra("HuomVal",String.valueOf(csQty));
                            //   intent.putExtra("Luom", LowerUOMnameId);
//                        intent.putExtra("Luom", sysLuomId);
//                        intent.putExtra("lowerUpc", lowerUpc);
                            // Assuming sysLuomId and lowerUpc are Integers
                            intent.putExtra("Luom", sysLuomId != null ? sysLuomId : 0);
                            intent.putExtra("lowerUpc", lowerUpc != null ? lowerUpc : 0);

                            intent.putExtra("higherUpc", higherUpc);
                            // intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
//                        intent.putExtra("LuomVal" , etLowerUom.getText().toString().trim());
                            intent.putExtra("LuomVal" ,String.valueOf(pcQty));
                            intent.putExtra("Index", String.valueOf(Index));
                            intent.putExtra("PrdId", ItemId);
                            intent.putExtra("DelHUomName", HigherUOMname);
                            intent.putExtra("DelLUomName", LowerUOMname);
                            intent.putExtra("position", position);
                            setResult(RESULT_OK, intent);
                            finish();


                        }
                        else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Total_serial_qty_must_be_equal_to_total_qty),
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

                    } finally {
                        // Hide ProgressBar after execution
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }
                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                }, 500); // Optional delay

            }
        });
        //Pagination process
        rvItems.addOnScrollListener(new RecyclerView.OnScrollListener() {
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
                        btDone.setAlpha(1.0f);
                        btDone.setEnabled(true);

                        break;
                    case RecyclerView.SCROLL_STATE_DRAGGING:
                        //Scrolling now
                        btDone.setAlpha(0.5f);
                        btDone.setEnabled(false);

                        break;
                    case RecyclerView.SCROLL_STATE_SETTLING:
                        //Scroll Settling
                        btDone.setAlpha(0.5f);
                        btDone.setEnabled(false);

                        break;
                }
            }
        });
        spHigherUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                // Set higher UOM qty only first time
                if (!hUomFlag) {
                    hUomFlag = true;
                    etHigherUom.setText(sysHQty);
                }

                SpinnerDataModelUOM selectedHUomModel = spHUomList.get(position);
                sysHUom = selectedHUomModel.getUomID();
                higherUpc = selectedHUomModel.getUpc();

                // Rebuild lower UOM list using your function
                int selectedLUomPos = getLowerUomList();

                Log.e("UOM", "After filter: spLUomList size=" + spLUomList.size());

                // Update lower UOM spinner adapter
                spLUomAdapter = new SpinnerAdapterUOM(getApplicationContext(), spLUomList);
                spLowerUom.setAdapter(spLUomAdapter);

                // Auto-select the previously selected lower UOM if exists, else first one
                if (!spLUomList.isEmpty()) {
                    if (selectedLUomPos >= 0) {
                        spLowerUom.setSelection(selectedLUomPos);
                    } else {
                        spLowerUom.setSelection(0);
                        sysLuomId = spLUomList.get(0).getUomID();
                        lowerUpc = spLUomList.get(0).getUpc();
                    }
                    enableView(rlLowerUom);
                    enableView(rlLowerSection);
                } else {
                    etLowerUom.setText("");
                    disableView(rlLowerUom);
                    disableView(rlLowerSection);
                    sysLuomId = "";
                    lowerUpc = "";
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        spLowerUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (!lUomFlag) {
                    lUomFlag = true;
                    etLowerUom.setText(sysLQty);
                } else {
                    sysHQty = "0";
                    sysLQty = "0";
                    etLowerUom.setText(sysLQty);
                }

                if (position < 0 || position >= spLUomList.size()) {
                    Log.e("UOM1234", "Invalid pos=" + position + " size=" + spLUomList.size());
                    return;
                }

                sysLuomId = spLUomList.get(position).getUomID();
                lowerUpc = spLUomList.get(position).getUpc();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });



    }


    public Boolean getTotalBatchQty(String uomUpc) {
        int totalQty = 0;
        for (int i = 0; i < serial_batch_List.size(); i++) {
            totalQty = totalQty + Integer.parseInt(serial_batch_List.get(i).getLiQty());
        }
        if (totalQty % Integer.parseInt(uomUpc) == 0) {
            return true;
        } else {
            return false;
        }

    }
    public Boolean getTotalCount() {
        int totalQty = 0;
//        for (int i = 0; i < serial_batch_List.size(); i++) {
//            if(serial_batch_List.get(i).getChecked().equals("Y")){
//                totalQty=totalQty+1;
//            }
//        }
        totalQty= TempSerialSalesTableAdapter.getCountNew(ItemId);

        if (totalQty == totalCount) {
            return true;
        } else {
            return false;
        }

    }

    private void saveData() {
        ArrayList<PriceChangeDataModel> model = new ArrayList<>();
        for (int i = 0; i < 2; i++) {
            if(i==0) {

                PriceChangeDataModel data = new PriceChangeDataModel();
                data.setItemId(ItemId);
                data.setSpclPrice(tvHSellingPrice.getText().toString());
                if(spLUomList.size()>0){
                    data.setUomId(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
                    data.setUomName(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomName());
                    data.setUomUpc(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc());
                    data.setReturnPrice(spHUomList.get(spHigherUom.getSelectedItemPosition()).getReturnPrice());
                    if (etHigherPrice.getText().length() > 0) {
                        data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                    }
                    else {
                        data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(tvHSellingPrice.getText().toString())));
                    }
                }
                else {
                    data.setUomId(sysHUom);
                    data.setUomName(sysHuomName);
                    data.setUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId,sysHUom));
                    data.setReturnPrice("");
                    data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(RouteItemsSelUOMTableAdapter.getSingleSellingPrice(ItemId, customer_id,sysHUom))));
                }
                String priceChangeFlag = CustomerTableAdapter.getPriceChangeFlag(customer_id);
                if (priceChangeFlag.equals("Y")) {
                    data.setIsApproved("N");
                } else {
                    data.setIsApproved("Y");
                }
                if(spLUomList.size()>0) {
                    if (etHigherPrice.getText().length() == 0) {
                        data.setIsChanged("N");
                    } else if (Double.parseDouble(tvHSellingPrice.getText().toString()) == Double.parseDouble(etHigherPrice.getText().toString())) {
                        data.setIsChanged("N");
                    } else {
                        int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(ItemId);
                        if (itemExist > 0) {
                            if (sysHUom.equals(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID())) {
                                TemporarySalesRequestTableAdapter.updateHigherPrice(ItemId, spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                            }
                        }
                        data.setIsChanged("Y");
                    }
                }
                else {
                    data.setIsChanged("N");
                }
                model.add(data);
            }
            else if(i==1) {

                PriceChangeDataModel data = new PriceChangeDataModel();
                data.setItemId(ItemId);

                data.setSpclPrice(tvLSellingPrice.getText().toString());

                if (spLUomList.size() > 0) {
                    data.setUomId(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID());
                    data.setUomName(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomName());
                    data.setUomUpc(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUpc());
                    data.setReturnPrice(spLUomList.get(spLowerUom.getSelectedItemPosition()).getReturnPrice());
                    if (etLowerPrice.getText().length() > 0) {
                        data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etLowerPrice.getText().toString())));
                    }
                    else {
                        data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(tvLSellingPrice.getText().toString())));
                    }
                }
                else {
                    data.setUomId(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
                    data.setUomName(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomName());
                    data.setUomUpc(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc());
                    data.setReturnPrice(spHUomList.get(spHigherUom.getSelectedItemPosition()).getReturnPrice());
                    if (etHigherPrice.getText().length() > 0) {
                        data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                    }
                    else {
                        data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(tvLSellingPrice.getText().toString())));
                    }
                }

                String priceChangeFlag = CustomerTableAdapter.getPriceChangeFlag(customer_id);
                if (priceChangeFlag.equals("Y")) {
                    data.setIsApproved("N");
                } else {
                    data.setIsApproved("Y");
                }
                if(spLUomList.size()>0) {
                    if (etLowerPrice.getText().length() == 0) {
                        data.setIsChanged("N");
                    } else if (Double.parseDouble(tvLSellingPrice.getText().toString()) == Double.parseDouble(etLowerPrice.getText().toString())) {
                        data.setIsChanged("N");
                    } else {
                        int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(ItemId);
                        if (itemExist > 0) {
                            if (sysLuomId.equals(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID())) {
                                TemporarySalesRequestTableAdapter.updateHigherPrice(ItemId, spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etLowerPrice.getText().toString())));
                            }
                        }
                        data.setIsChanged("Y");
                    }
                }
                else {
                    if (etHigherPrice.getText().length() == 0) {
                        data.setIsChanged("N");
                    } else if (Double.parseDouble(tvHSellingPrice.getText().toString()) == Double.parseDouble(etHigherPrice.getText().toString())) {
                        data.setIsChanged("N");
                    } else {
                        int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(ItemId);
                        if (itemExist > 0) {
                            if (sysLuomId.equals(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID())) {
                                TemporarySalesRequestTableAdapter.updateHigherPrice(ItemId, spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                            }

                        }
                        data.setIsChanged("Y");
                    }
                }
                model.add(data);
            }
        }
        if(model.size()>0) {
            PriceChangeTempTableAdapter.insertPriceChange(model);
        }
        Intent intent = new Intent();

        if(spLUomList.size()>0) {
            intent.putExtra("Luom", spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID());
            intent.putExtra("Huom", spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
            if(etCaseQty.getText().toString().equals("")){
                intent.putExtra("HuomVal", "0");
            }
            else {
                intent.putExtra("HuomVal", etCaseQty.getText().toString());
            }
            if(etPieceQty.getText().toString().equals("")){
                intent.putExtra("LuomVal", "0");
            }
            else {
                intent.putExtra("LuomVal", etPieceQty.getText().toString());
            }
        }
        else {
            intent.putExtra("Luom", spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
            intent.putExtra("LuomVal", etCaseQty.getText().toString());
            intent.putExtra("Huom", sysHUom);
            intent.putExtra("HuomVal", "0");
        }
        intent.putExtra("Index", String.valueOf(Index));
        intent.putExtra("PrdId", ItemId);
        intent.putExtra("position", position);
        setResult(RESULT_OK, intent);
        finish();
    }

    private boolean checkUpdatedHigherPrice() {
        String updatePrice;
        if(etHigherPrice.getText().toString().equals("")){
            updatePrice = "0";
        }
        else {
            updatePrice = etHigherPrice.getText().toString();
        }
        if(Double.parseDouble(updatePrice)>0) {
            if ((Double.parseDouble(updatePrice) >= csHuomLowerPercent) &&
                    (Double.parseDouble(updatePrice) <= csHuomHigherPercent)) {
                return  false;
            } else {
                return true;

            }
        }
        else {
            return false;
        }

    }
    private boolean checkUpdatedLowerPrice() {

        String updatePrice;
        if(etLowerPrice.getText().toString().equals("")){
            updatePrice = "0";
        }
        else {
            updatePrice = etLowerPrice.getText().toString();
        }
        if(Double.parseDouble(updatePrice)>0) {
            if ((Double.parseDouble(updatePrice) >= csLuomLowerPercent) &&
                    (Double.parseDouble(updatePrice) <= csLuomHigherPercent)) {
                return false;
            } else {
                return true;

            }
        }
        else{
            return false;
        }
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
    public int getLUomList() {
        int pos = -1;
        spLUomList.clear();




        int HUpc = Integer.valueOf(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc());
        for (int i = 0; i < uomList.size(); i++) {
            if (Integer.parseInt(uomList.get(i).getUpc()) <=HUpc) {
                if (spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID().equals(uomList.get(i).getUomID())){

                }else{
                    spLUomList.add(uomList.get(i));}
            }
        }

        for (int i = 0; i < spLUomList.size(); i++) {
            if (spLUomList.get(i).getUomID().equals(sysLuomId)) {
                pos = i;
            }
        }
        return pos;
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
    public Boolean isDataChangeInAddNew() {
        for (int i = 0; i < serial_batch_List.size(); i++) {
            if (!((serial_batch_List.get(i).getAdjQty().equals("0.000")) || (serial_batch_List.get(i).getAdjQty().equals("0")))) {
                return true;
            }
        }
        return false;
    }
    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0","0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[4] = uomList.get(i).getUpc();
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
        String[] returnArray = {"0", "0", "0", "0","0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[4] = uomList.get(i).getUpc();
                    break;
                } else {
                    if (total == 0) {

                    }
                }
            }
        }

        return returnArray;
    }
    @Override
    public void SelectionChanged(int pos, int val) {
        try {
            if (val == -1 ) {
                serial_batch_List.get(pos).setChecked("N");
                TempSerialSalesTableAdapter.deleteDetaildataserial(serial_batch_List.get(pos).getItemId(),serial_batch_List.get(pos).getBatch_Code(),serial_batch_List.get(pos).getDspSerialId());

                serial_batch_List.get(pos).setLiQty("0");
            } else {
                serial_batch_List.get(pos).setChecked("Y");
                serial_batch_List.get(pos).setLiQty("1");

                TempSerialSalesTableAdapter.insertAllBatchDataSales(ItemId,serial_batch_List.get(pos).getBatch_Code(),serial_batch_List.get(pos).getDspSerialId(),serial_batch_List.get(pos).getLiQty(),serial_batch_List.get(pos).getChecked());
            }
            serial_batch_Adapter.notifyItemChanged(pos);
//            if (getStatus().equals("N")) {
//                spReason.setEnabled(false);
//                spReason.setAlpha(0.5f);
//            } else {
//                spReason.setEnabled(true);
//                spReason.setAlpha(1.0f);
//            }
            checkedCount();
            updateTotal();
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
    }
    @Override
    public void SerialData() {

    }


    private void checkedCount() {
        try {
//            ArrayList<BatchArrayList> list = new ArrayList<>();
//            for (int i = 0; i < serial_batch_List.size(); i++) {
//                BatchArrayList model1 = serial_batch_List.get(i);
//                if (model1.getChecked().equals("Y")) {
//                    list.add(model1);
//                }
            temp_list.clear();
            temp_list = TempSerialSalesTableAdapter.getAllBatchData(ItemId);
            ArrayList<BatchArrayList> list = new ArrayList<>();
            for (int i = 0; i < temp_list.size(); i++) {
                BatchArrayList model1 = temp_list.get(i);
//                if (model1.getChecked().equals("Y")) {
                list.add(model1);
//                }
            }
        }


        // int Count = (list.size());
//            if (Count == serial_batch_List.size()) {
//                Checked = "Y";
//               // ivSelected.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
//
//            } else {
//                Checked = "N";
//                //ivSelected.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
//            }

        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }



    }
}