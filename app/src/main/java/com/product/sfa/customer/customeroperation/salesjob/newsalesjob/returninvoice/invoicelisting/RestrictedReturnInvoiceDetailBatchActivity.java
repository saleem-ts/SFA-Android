package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.invoicelisting;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.ItemPricing.PriceChangeDataModel;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.promotion.PromotionListItemActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.FOCTempBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.RRTempInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempBuyBackReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporarySalesRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RestrictedReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.Locale;

public class RestrictedReturnInvoiceDetailBatchActivity extends AppCompact implements BatchTotal,CustomAlertDialogOld.OnAlertButtonClickListeners{
    ImageView ivBack;
    RelativeLayout rlBack,rlLowerUom,rlHigherUom;
    TextView tvActivityTitle,tvSpec, tvNoData,tvItemCode,tvItemName,tvVanStockHuomName,tvVanStockLuomName,tvVanStockHuomQty,tvVanStockLUomQty, tvTotalPc,tvMinVal,tvMaxVal,tvHSellingPrice,tvBalaceQtyToAdd;
    TextView tvHUomPriceRange,tvTotalAmount,tvSelHiCs,etHigherPrice,etCaseQty,tvLSellingPrice,tvLUomPriceRange,tvSelHiPc,etLowerPrice,etPieceQty,tvPriceUpdateRange,tvhigheruom,tvloweruom;
    View albView;
    CardView cvCase,cvPiece,cvPromoDetail;
    Button btnConfirm;
    String itemId,itemCode,itemName,Index,Type,sysHuomName,sysHuomId,sysHqty,sysLuom,sysLuomId,sysLqty,totalPiece,lowerUpc,higherUpc,
            isPage,vanStockHuom,vanStockLuom,vanStockHqty,vanStockLqty,totalCount,hLimit,lLimit,totEnteredPc,customerId,payType,item_image,
            mustsell,promo,linetotal,invoicenumber,cusData,higherprice,lowerprice,page,transtype,weighingitem;
    Spinner spHigherUom,spLowerUom;
    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spLUomList = new ArrayList<>();
    SpinnerAdapterUOM spHUomAdapter;
    SpinnerAdapterUOM spLUomAdapter;
    ImageView rlHigherPlusIv,rlHigherMinusIv;
    RelativeLayout lowervalue,highervalue;
    ImageView rlLowerPlusIv,rlLowerMinusIv,ivImage;
    boolean hUomFlag = false,lUomFlag=false;
    LinearLayout liHigherPlusIv,liHigherMinusIv,liLowerPlusIv,liLowerMinusIv;
    double hPrice,lPrice;
    double csHuomHigherPercent=0.0,csHuomLowerPercent=0.0,csLuomHigherPercent=0.0,csLuomLowerPercent=0.0;
    TextView  tvTotalCaseQty ,
    tvTotalPieceQty ,
    tvTotalCount ;
    int totalCount1=0;
    double totalCount2=0;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private ArrayList<PromotionListDataModel> pomotionList = new ArrayList<>();
    private RRInvoiceDetailBatchAdapter deliveryEditAdapter;
    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,reasonId="";
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ",hUomUpc="",lUomUpc="";
    int Adjhigheruomqty;
    int Adjhloweruomqty ;
    int higheruomqty;
    int hloweruomqty;
    double Adjhigheruomqtyd;
    double Adjhloweruomqtyd ;
    double higheruomqtyd;
    double hloweruomqtyd;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem,sysHUomName,sysHQty,sysLUom,sysLQty,approvalStatus;
    String LowerUOMname =" ",LowerUOMnameId =" ",lineNumber,qtyAddedStatus="";
    RecyclerView rvItems;
    TextView tvHigherDelQty,tvHDelUom,tvLDelUom,tvLDelUomVal;
    RelativeLayout rlHeaader;
    int totalPicQty = 0;
    String curretbatchqty,flag;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            SalesBatchTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            PriceChangeTempTableAdapter.init(this);
            PromotionTableAdapter.init(this);
            FOCTempBatchTableAdapter.init(this);
            RRTempInvoiceBatchTableAdapter.init(this);
            ReturnBatchDataTableAdapter.init(this);
            SalesTransactionHeaderTableAdapter.init(this);
            TempBuyBackReturnBatchTableAdapter.init(this);
            TempRestrictedReturnBatchTableAdapter.init(this);
            TempRestrictedReturnTableAdapter.init(this);
            CustomerTableAdapter.init(this);

            setContentView(R.layout.activity_item_detail_rr_batch);
            getIntentValues();
            cast();
            initItemsRecylerView(0);
            initValuesToViews();
            listeners();
            priceCalculation();
            getItemData();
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
    protected void onResume() {
        super.onResume();
        getItemData();

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("ItemId")) {
            itemId = getIntent().getStringExtra("ItemId");
            itemCode = getIntent().getStringExtra("ItemCode");
            itemName = getIntent().getStringExtra("ItemName");
            item_image = getIntent().getStringExtra("item_image");
            Index= getIntent().getStringExtra("Index");
            Type= getIntent().getStringExtra("Type");
            sysHuomName= getIntent().getStringExtra("sysHuomName");
            sysHuomId= getIntent().getStringExtra("sysHuomId");
            sysHqty= getIntent().getStringExtra("sysHQty");
            sysLuom= getIntent().getStringExtra("sysLuom");
            sysLuomId= getIntent().getStringExtra("sysLuomId");
            sysLqty= getIntent().getStringExtra("sysLQty");
            totalPiece= getIntent().getStringExtra("totalPiece");
            lowerUpc= getIntent().getStringExtra("lowerUpc");
            higherUpc= getIntent().getStringExtra("higherUpc");
            isPage= getIntent().getStringExtra("isPage");
            vanStockHuom= getIntent().getStringExtra("vanStockHuom");
            vanStockLuom= getIntent().getStringExtra("vanStockLuom");
            vanStockHqty= getIntent().getStringExtra("vanStockHqty");
            vanStockLqty= getIntent().getStringExtra("vanStockLqty");
            totalCount= getIntent().getStringExtra("totalCount");
            totEnteredPc= getIntent().getStringExtra("totEnteredPc");
            customerId= getIntent().getStringExtra("customerId");
            payType= getIntent().getStringExtra("payType");
            weighingItem= getIntent().getStringExtra("weighingItem");
            mustsell= getIntent().getStringExtra("mustsell");
            promo= getIntent().getStringExtra("promo");
            linetotal= getIntent().getStringExtra("linetotal");
            invoicenumber= getIntent().getStringExtra("invoicenumber");
            higherprice= getIntent().getStringExtra("higherprice");
            lowerprice= getIntent().getStringExtra("lowerprice");
            page= getIntent().getStringExtra("page");
            transtype= getIntent().getStringExtra("Trans_type");
            weighingitem= getIntent().getStringExtra("weighingitem");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        itemId = savedInstanceState.getString("ItemId");
        itemCode = savedInstanceState.getString("ItemCode");
        itemName = savedInstanceState.getString("ItemName");
        item_image = savedInstanceState.getString("item_image");
        Type = savedInstanceState.getString("Type");
        sysHuomName = savedInstanceState.getString("sysHuomName");
        sysHuomId = savedInstanceState.getString("sysHuomId");
        sysHqty = savedInstanceState.getString("sysHQty");
        sysLuom = savedInstanceState.getString("sysLuom");
        sysLuomId = savedInstanceState.getString("sysLuomId");
        sysLqty = savedInstanceState.getString("sysLQty");
        totalPiece = savedInstanceState.getString("totalPiece");
        lowerUpc = savedInstanceState.getString("lowerUpc");
        higherUpc = savedInstanceState.getString("higherUpc");
        isPage = savedInstanceState.getString("isPage");
        vanStockHuom = savedInstanceState.getString("vanStockHuom");
        vanStockLuom = savedInstanceState.getString("vanStockLuom");
        vanStockHqty = savedInstanceState.getString("vanStockHqty");
        vanStockLqty = savedInstanceState.getString("vanStockLqty");
        totalCount = savedInstanceState.getString("totalCount");
        totEnteredPc = savedInstanceState.getString("totEnteredPc");
        customerId = savedInstanceState.getString("customerId");
        payType = savedInstanceState.getString("payType");
        mustsell= getIntent().getStringExtra("mustsell");
        promo= getIntent().getStringExtra("promo");
        linetotal= getIntent().getStringExtra("linetotal");

    }

    @Override
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("ItemId", itemId);
        outState.putString("ItemCode", itemCode);
        outState.putString("ItemName", itemName);
        outState.putString("item_image", item_image);
        outState.putString("Index", Index);
        outState.putString("Type", Type);
        outState.putString("sysHuomName", sysHuomName);
        outState.putString("sysHuomId", sysHuomId);
        outState.putString("sysHQty", sysHqty);
        outState.putString("sysLuom", sysLuom);
        outState.putString("sysLuomId", sysLuomId);
        outState.putString("sysLQty", sysLqty);
        outState.putString("totalPiece", totalPiece);
        outState.putString("lowerUpc", lowerUpc);
        outState.putString("higherUpc", higherUpc);
        outState.putString("isPage", isPage);
        outState.putString("vanStockHuom", vanStockHuom);
        outState.putString("vanStockLuom", vanStockLuom);
        outState.putString("vanStockHqty", vanStockHqty);
        outState.putString("vanStockLqty", vanStockLqty);
        outState.putString("totalCount", totalCount);
        outState.putString("totEnteredPc", totEnteredPc);
        outState.putString("customerId", customerId);
        outState.putString("payType",payType);
        outState.putString("mustsell",mustsell);
        outState.putString("promo",promo);
        outState.putString("linetotal",linetotal);
    }
    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvItemCode = findViewById(R.id.tv_transaction_id);
            tvItemName = findViewById(R.id.tv_item_name);
            tvVanStockHuomName = findViewById(R.id.tv_cs);
            tvVanStockLuomName = findViewById(R.id.tv_pc);
            tvVanStockHuomQty = findViewById(R.id.tv_cs_value);
            tvVanStockLUomQty = findViewById(R.id.tv_pc_value);
            tvTotalPc = findViewById(R.id.tv_total_pc);
            tvMinVal = findViewById(R.id.tv_min_value);
            tvMaxVal = findViewById(R.id.tv_max_value);
            etCaseQty = findViewById(R.id.et_qty);
            tvSelHiPc = findViewById(R.id.price_range_pc_higher_value);
            etPieceQty = findViewById(R.id.et_qty_pc);
            tvNoData = findViewById(R.id.tv_nodata);
            cvCase = findViewById(R.id.cv_spinner1);
            cvPiece = findViewById(R.id.cv_spinner2);

            rlHigherMinusIv = findViewById(R.id.iv_minus_case);
            rlHigherPlusIv = findViewById(R.id.iv_plus_case);
            rlLowerMinusIv = findViewById(R.id.iv_minus_pc);
            rlLowerPlusIv = findViewById(R.id.iv_plus_pc);
            rlLowerUom = findViewById(R.id.layout7);
            rlHigherUom = findViewById(R.id.layout6);
            tvTotalAmount = findViewById(R.id.rv_total_amount_value);
            btnConfirm = findViewById(R.id.btn_confirm);
            spHUomList = new ArrayList<>();
            spLUomList = new ArrayList<>();
            tvTotalCaseQty = findViewById(R.id.tv_total_case_qty);
            tvTotalPieceQty = findViewById(R.id.tv_total_piece_qty);
            tvTotalCount = findViewById(R.id.tv_total_qty);
            tvSpec = findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvHigherDelQty = findViewById(R.id.tv_total_load_qty_Uom_count);
            tvHDelUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvLDelUom = findViewById(R.id.tv_total_load_qty_Uom1);
            tvLDelUomVal = findViewById(R.id.tv_total_load_qty_Uom_count1);
            tvBalaceQtyToAdd = findViewById(R.id.tv_balace_qty_tobe_added);
            rlHeaader = findViewById(R.id.layout9);
            tvhigheruom = findViewById(R.id.higher_uom);
            tvloweruom = findViewById(R.id.lower_uom);
            lowervalue = findViewById(R.id.ll_return_qty2);
            highervalue = findViewById(R.id.ll_case_qty);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage1", getResources().getString(R.string.ok), "", "","");
        }

    }
    private void initValuesToViews() {
        try {
            tvActivityTitle.setText(R.string.item_detail);
            tvItemCode.setText(itemCode);
            tvItemName.setText(itemName);
            tvhigheruom.setText(vanStockHuom);
            tvloweruom.setText(vanStockLuom);
            tvVanStockHuomName.setText(vanStockHuom);
            tvVanStockLuomName.setText(vanStockLuom);
            tvVanStockHuomQty.setText(" : " + vanStockHqty);
            tvVanStockLUomQty.setText(" : " + vanStockLqty);
            tvTotalPc.setText("(" + totalPiece + " pc)");
            etCaseQty.setText(sysHqty);
            etPieceQty.setText(sysLqty);
            hLimit = RouteItemsTableAdapter.getPrdHigherPercent(itemId);
            lLimit = RouteItemsTableAdapter.getPrdLowerPercent(itemId);
            if (PriceChangeTempTableAdapter.IsUomExist(itemId, sysHuomId) > 0) {
                etHigherPrice.setText(PriceChangeTempTableAdapter.getNewPrice(itemId, sysHuomId));
            }
            if (PriceChangeTempTableAdapter.IsUomExist(itemId, sysLuomId) > 0) {
                etLowerPrice.setText(PriceChangeTempTableAdapter.getNewPrice(itemId, sysLuomId));
            }
            if (Type.equals("Y")) {
                tvSpec.setVisibility(View.VISIBLE);
                rlHeaader.setVisibility(View.VISIBLE);

            } else {
                tvSpec.setVisibility(View.GONE);
                rlHeaader.setVisibility(View.GONE);

            }
            if (weighingItem.equals("N")) {
                if (Integer.parseInt(vanStockLqty) > 0) {
                    lowervalue.setEnabled(true);
                    etPieceQty.setEnabled(true);
                    rlLowerMinusIv.setEnabled(true);
                    rlLowerMinusIv.setEnabled(true);
                    etPieceQty.setAlpha(1f);
                    rlLowerPlusIv.setAlpha(1f);
                    rlLowerPlusIv.setAlpha(1f);
                    lowervalue.setAlpha(1f);
                } else {
                    lowervalue.setEnabled(false);
                    etPieceQty.setEnabled(false);
                    rlLowerMinusIv.setEnabled(false);
                    rlLowerMinusIv.setEnabled(false);
                    etPieceQty.setAlpha(0.5f);
                    rlLowerPlusIv.setAlpha(0.5f);
                    rlLowerPlusIv.setAlpha(0.5f);
                    lowervalue.setAlpha(0.5f);

                }
            } else {
                if (Double.parseDouble(vanStockLqty) > 0) {
                    lowervalue.setEnabled(true);
                    etPieceQty.setEnabled(true);
                    rlLowerMinusIv.setEnabled(true);
                    rlLowerMinusIv.setEnabled(true);
                    etPieceQty.setAlpha(1f);
                    rlLowerPlusIv.setAlpha(1f);
                    rlLowerPlusIv.setAlpha(1f);
                    lowervalue.setAlpha(1f);
                } else {
                    lowervalue.setEnabled(false);
                    etPieceQty.setEnabled(false);
                    rlLowerMinusIv.setEnabled(false);
                    rlLowerMinusIv.setEnabled(false);
                    etPieceQty.setAlpha(0.5f);
                    rlLowerPlusIv.setAlpha(0.5f);
                    rlLowerPlusIv.setAlpha(0.5f);
                    lowervalue.setAlpha(0.5f);

                }

            }


            uomList.clear();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(itemId, customerId, payType));
//        setHigherUomSpinner();
            if (weighingItem.equals("N")) {
                updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());
            } else {
                updateTotalPiecesDecimal(etCaseQty.getText().toString(), etPieceQty.getText().toString());

            }
            double lineTotalValue = 0.0;
            try {
                lineTotalValue = Double.parseDouble(linetotal);
            } catch (NumberFormatException e) {
                e.printStackTrace();  // Log the error
            }

            String decimalCount = StartEndDayProcessSharedPref.getDecimalcount();
            String formatString = "%,." + decimalCount + "f";

            tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " +
                    String.format(Locale.US, formatString, lineTotalValue) + " ");

            int batchcount = StockBatchTableAdapter.getBatchCount(itemId, "Y");
//        if(LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)){
//            rlHigherMinusIv.setEnabled(true);
//            rlHigherMinusIv.setAlpha(1.0f);
//            rlHigherPlusIv.setEnabled(true);
//            rlHigherPlusIv.setAlpha(1.0f);
//            rlLowerMinusIv.setEnabled(true);
//            rlLowerMinusIv.setAlpha(1.0f);
//            rlLowerPlusIv.setEnabled(true);
//            rlLowerPlusIv.setAlpha(1.0f);
//            etCaseQty.setEnabled(true);
//            etCaseQty.setAlpha(1.0f);
//            etPieceQty.setEnabled(true);
//            etPieceQty.setAlpha(1.0f);
//            btnConfirm.setEnabled(true);
//            btnConfirm.setAlpha(1.0f);
////            updatePrice();
//            boolean isMultiUomEnabled = LoginSharedPref.getRotEnableMultipleUom().equals("Y");
//
////            spHigherUom.setEnabled(isMultiUomEnabled);
////            spHigherUom.setClickable(isMultiUomEnabled);
////            spHigherUom.setFocusable(isMultiUomEnabled);
////            spHigherUom.setOnTouchListener(isMultiUomEnabled ? null : (v, event) -> true);
////            spHigherUom.setAlpha(isMultiUomEnabled ? 1f : 0.5f);
////
////            spLowerUom.setEnabled(isMultiUomEnabled);
////            spLowerUom.setClickable(isMultiUomEnabled);
////            spLowerUom.setFocusable(isMultiUomEnabled);
////            spLowerUom.setOnTouchListener(isMultiUomEnabled ? null : (v, event) -> true);
////            spLowerUom.setAlpha(isMultiUomEnabled ? 1f : 0.5f);
//
//        }else {
//            if(LoginSharedPref.getRotBatchautoallocationedit().equals("N")){
//                rlHigherMinusIv.setEnabled(false);
//                rlHigherMinusIv.setAlpha(0.5f);
//                rlHigherPlusIv.setEnabled(false);
//                rlHigherPlusIv.setAlpha(0.5f);
//                rlLowerMinusIv.setEnabled(false);
//                rlLowerMinusIv.setAlpha(0.5f);
//                rlLowerPlusIv.setEnabled(false);
//                rlLowerPlusIv.setAlpha(0.5f);
//                etCaseQty.setEnabled(false);
//                etCaseQty.setAlpha(0.5f);
//                etPieceQty.setEnabled(false);
//                etPieceQty.setAlpha(0.5f);
//                btnConfirm.setEnabled(false);
//                btnConfirm.setAlpha(0.5f);
//
//                rlLowerMinusIv.setClickable(false);
//                rlLowerPlusIv.setClickable(false);
//
////                spHigherUom.setEnabled(false);
////                spLowerUom.setEnabled(false);
////                spHigherUom.setClickable(false);
////                spLowerUom.setClickable(false);
//
//            }else {
//                rlHigherMinusIv.setEnabled(true);
//                rlHigherMinusIv.setAlpha(1.0f);
//                rlHigherPlusIv.setEnabled(true);
//                rlHigherPlusIv.setAlpha(1.0f);
//                rlLowerMinusIv.setEnabled(true);
//                rlLowerMinusIv.setAlpha(1.0f);
//                rlLowerPlusIv.setEnabled(true);
//                rlLowerPlusIv.setAlpha(1.0f);
//                etCaseQty.setEnabled(true);
//                etCaseQty.setAlpha(1.0f);
//                etPieceQty.setEnabled(true);
//                etPieceQty.setAlpha(1.0f);
//                btnConfirm.setEnabled(true);
//                btnConfirm.setAlpha(1.0f);
////                updatePrice();
//                boolean isMultiUomEnabled = LoginSharedPref.getRotEnableMultipleUom().equals("Y");
////
////                spHigherUom.setEnabled(isMultiUomEnabled);
////                spHigherUom.setClickable(isMultiUomEnabled);
////                spHigherUom.setFocusable(isMultiUomEnabled);
////                spHigherUom.setOnTouchListener(isMultiUomEnabled ? null : (v, event) -> true);
////                spHigherUom.setAlpha(isMultiUomEnabled ? 1f : 0.5f);
////
////                spLowerUom.setEnabled(isMultiUomEnabled);
////                spLowerUom.setClickable(isMultiUomEnabled);
////                spLowerUom.setFocusable(isMultiUomEnabled);
////                spLowerUom.setOnTouchListener(isMultiUomEnabled ? null : (v, event) -> true);
////                spLowerUom.setAlpha(isMultiUomEnabled ? 1f : 0.5f);

//            }
//        }
            if (weighingItem.equals("Y")) {
                etPieceQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                etCaseQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);

            } else {
                etPieceQty.setInputType(InputType.TYPE_CLASS_NUMBER);
                etCaseQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage2", getResources().getString(R.string.ok), "", "","");
        }

    }
    private void updatePrice(){
        try {
            cusData = CustomerTableAdapter.getIsPriceChange(customerId);
            if (cusData.equals("Y")) {
                etHigherPrice.setEnabled(true);
                etLowerPrice.setEnabled(true);
                etHigherPrice.setAlpha(1.0f);
                etLowerPrice.setAlpha(1.0f);
                etHigherPrice.setFocusable(true);
                etLowerPrice.setFocusable(true);
                etHigherPrice.setClickable(true);
                etLowerPrice.setClickable(true);
                etHigherPrice.setCursorVisible(true);
                etLowerPrice.setCursorVisible(true);
            } else {
                etHigherPrice.setEnabled(false);
                etLowerPrice.setEnabled(false);
                etHigherPrice.setAlpha(0.5f);
                etLowerPrice.setAlpha(0.5f);
                etHigherPrice.setFocusable(false);
                etLowerPrice.setFocusable(false);
                etHigherPrice.setClickable(false);
                etLowerPrice.setClickable(false);
                etHigherPrice.setCursorVisible(false);
                etLowerPrice.setCursorVisible(false);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage3", getResources().getString(R.string.ok), "", "","");
        }
    }
    private void updateTotalPieces(String higherqty, String lowerQty) {
        try {
            int totalQty = 0, totalQtyLower = 0;
            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);

            if (!higherqty.isEmpty() && Integer.parseInt(higherqty) > 0) {
                totalQty = Integer.parseInt(higherqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId));

                tvTotalCaseQty.setVisibility(View.VISIBLE);
                tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - " + higherqty);

                if (!sysHuomId.equals(uomId)) {
                    tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - " + higherqty + " " +
                            "( 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " = " +
                            RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId) + " " +
                            ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " +
                            higherqty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " = " +
                            totalQty + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
                }
            } else {
                tvTotalCaseQty.setVisibility(View.VISIBLE);  // Keep visible
                tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - 0"); // Show "0" instead of hiding
            }

            if (!lowerQty.isEmpty() && Integer.parseInt(lowerQty) > 0) {
                totalQtyLower = Integer.parseInt(lowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId));

                tvTotalPieceQty.setVisibility(View.VISIBLE);
                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty + " " +
                        "( 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " +
                        RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId) + " " +
                        ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " +
                        lowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " +
                        totalQtyLower + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
            } else {
                tvTotalPieceQty.setVisibility(View.VISIBLE);  // Keep visible
                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - 0"); // Show "0" instead of hiding
            }

            totalCount1 = totalQty + totalQtyLower;
            if (totalCount1 > 0) {
                tvTotalCount.setVisibility(View.VISIBLE);
                tvTotalCount.setText(getString(R.string.total_qty_hyphen) + totalCount1);
            } else {
                tvTotalCount.setVisibility(View.VISIBLE); // Keep visible
                tvTotalCount.setText(getString(R.string.total_qty_hyphen) + "0"); // Show "0"
            }

            initItemsRecylerView(totalCount1);
            Log.d("etHigherUom", String.valueOf(etCaseQty.getText()));
            Log.d("etLowerUom", String.valueOf(etPieceQty.getText()));

            // Only fetch item data if both fields are completely empty (not when they are "0")
            if (etCaseQty.getText().toString().isEmpty() && etPieceQty.getText().toString().isEmpty()) {
                getItemData();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage34", getResources().getString(R.string.ok), "", "","");
        }
    }
    private void updateTotalPiecesDecimal(String higherqty, String lowerQty) {
        try {
            double totalQty = 0, totalQtyLower = 0;
            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
            double hQty = safeParse(higherqty);
            if (hQty > 0) {
//            if (!higherqty.isEmpty() && Double.parseDouble(higherqty) > 0) {
//                totalQty = Double.parseDouble(higherqty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId));
                double upcH = safeParse(
                        RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId)
                );
                totalQty = hQty * upcH;

                tvTotalCaseQty.setVisibility(View.VISIBLE);
                tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - " + higherqty);

                if (!sysHuomId.equals(uomId)) {
                    tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - " + higherqty + " " +
                            "( 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " = " +
                            RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId) + " " +
                            ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " +
                            higherqty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " = " +
                            totalQty + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
                }
            } else {
                tvTotalCaseQty.setVisibility(View.VISIBLE);  // Keep visible
                tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - 0"); // Show "0" instead of hiding
            }
            double lQty = safeParse(lowerQty);
            if (lQty > 0) {
//            if (!lowerQty.isEmpty() && Double.parseDouble(lowerQty) > 0) {
//                totalQtyLower = Double.parseDouble(lowerQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId));
                double upcL = safeParse(
                        RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId)
                );
                totalQtyLower = lQty * upcL;
                tvTotalPieceQty.setVisibility(View.VISIBLE);
                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty + " " +
                        "( 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " +
                        RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId) + " " +
                        ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " +
                        lowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " +
                        totalQtyLower + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
            } else {
                tvTotalPieceQty.setVisibility(View.VISIBLE);  // Keep visible
                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - 0"); // Show "0" instead of hiding
            }

            totalCount2 = totalQty + totalQtyLower;
            if (totalCount2 > 0) {
                tvTotalCount.setVisibility(View.VISIBLE);
                tvTotalCount.setText(getString(R.string.total_qty_hyphen) + totalCount2);
            } else {
                tvTotalCount.setVisibility(View.VISIBLE); // Keep visible
                tvTotalCount.setText(getString(R.string.total_qty_hyphen) + "0"); // Show "0"
            }
            initItemsRecylerView(totalCount2);
            Log.d("etHigherUom", String.valueOf(etCaseQty.getText()));
            Log.d("etLowerUom", String.valueOf(etPieceQty.getText()));

            // Only fetch item data if both fields are completely empty (not when they are "0")
            if (etCaseQty.getText().toString().isEmpty() && etPieceQty.getText().toString().isEmpty()) {
                getItemData();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage4", getResources().getString(R.string.ok), "", "","");
        }
    }


//    private void updateTotalPieces(String higherqty,String lowerQty){
//        int totalQty=0,totalQtyLower=0;
//        String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
//        if (!higherqty.equals("") && Integer.parseInt(higherqty)>0) {
//            totalQty = Integer.parseInt(higherqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId));
//
//
//            tvTotalCaseQty.setVisibility(View.VISIBLE);
//
//            tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - " + higherqty);
//
//            if (sysHuomId.equals(uomId)) {
//
//                tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - " + higherqty);
//            } else {
//
//                tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - " + higherqty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + higherqty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//
//            }
//        } else {
//            tvTotalCaseQty.setVisibility(View.GONE);
//        }
//        if (!lowerQty.equals("") && Integer.parseInt(lowerQty)>0) {
//            totalQtyLower = Integer.parseInt(lowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId));
//
//
//            tvTotalPieceQty.setVisibility(View.VISIBLE);
//
//            tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty);
//
////            if (sysLuomId.equals(uomId)) {
////
////                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " +lowerQty);
////            } else {
//
//            tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + lowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//
////            }
//
//        }
//        else {
//            tvTotalPieceQty.setVisibility(View.GONE);
//        }
//        totalCount1 = totalQty+totalQtyLower;
//        if(totalCount1>0){
//            tvTotalCount.setVisibility(View.VISIBLE);
//            tvTotalCount.setText(getString(R.string.total_qty_hyphen)+String.valueOf(totalCount1));
//        }
//        else {
//            tvTotalCount.setVisibility(View.GONE);
//        }
//
//        initItemsRecylerView(totalCount1);
//        Log.d("etHigherUom", String.valueOf(etCaseQty.getText()));
//        Log.d("etLowerUom", String.valueOf(etPieceQty.getText()));
//        if ((String.valueOf(etCaseQty.getText()).equals("0") || String.valueOf(etCaseQty.getText()).equals("")) && ( String.valueOf(etPieceQty.getText()).equals("") || String.valueOf(etPieceQty.getText()).equals("0")))
//            getItemData();
//    }

    private void initItemsRecylerView(double totalQty) {
        try {
            if (weighingItem.equals("N")) {
                int hQty, lQty;
                if (etCaseQty.getText().toString().equals("")) {
                    hQty = 0;
                } else {
                    hQty = Integer.parseInt(etCaseQty.getText().toString());
                }
                if (etPieceQty.getText().toString().equals("")) {
                    lQty = 0;
                } else {
                    lQty = Integer.parseInt(etPieceQty.getText().toString());
                }
                if (hQty > 0 || lQty > 0) {
                    qtyAddedStatus = "Y";
                } else {
                    qtyAddedStatus = "N";
                }
            } else {
                double hQty, lQty;
                if (etCaseQty.getText().toString().equals("")) {
                    hQty = 0;
                } else {
                    hQty = safeParse(etCaseQty.getText().toString());
//                    hQty = Double.parseDouble(etCaseQty.getText().toString());
                }
                if (etPieceQty.getText().toString().equals("")) {
                    lQty = 0;
                } else {
                    lQty = Double.parseDouble(etPieceQty.getText().toString());
                }
                if (hQty > 0 || lQty > 0) {
                    qtyAddedStatus = "Y";
                } else {
                    qtyAddedStatus = "N";
                }
            }
            rvItems = findViewById(R.id.rv_items);
            setCustomerLayoutManager();
            deliveryEditAdapter = new RRInvoiceDetailBatchAdapter(this, batch_list, weighingItem, isPage, qtyAddedStatus, totalQty, itemId);
            rvItems.setAdapter(deliveryEditAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage6", getResources().getString(R.string.ok), "", "","");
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



    private void getItemData() {

        try {
            batch_list.clear();
            ArrayList<BatchArrayList> model;
            model = RRTempInvoiceBatchTableAdapter.getAllBatchData(itemId, invoicenumber, "Y", customerId, transtype);
            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());

                data.setBatchQty(model.get(i).getBatchQty());
                curretbatchqty = model.get(i).getBatchQty();
                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId));
                data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId));
                data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setInvoiceNumber(model.get(i).getInvoiceNumber());
                data.setSlbSalId(model.get(i).getSlbSalId());
                data.setSalId(model.get(i).getSalId());
                data.setInvoiceNumber(model.get(i).getInvoiceNumber());
                data.setPrmId(model.get(i).getPrmId());
                data.setItemId(itemId);
                data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                data.setTransType(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getTransType()));
                data.setFlag(model.get(i).getFlag());
                flag = model.get(i).getFlag();
                data.setAdjQty("0");

                if (weighingItem.equals("N")) {
                    int delqty = ReturnBatchDataTableAdapter.getcaseqty(itemId, invoicenumber, "Y", "N", model.get(i).getBatch_Code());
                    String tesdelqty = TempRestrictedReturnBatchTableAdapter.getRetQtyN(invoicenumber, itemId, model.get(i).getSalId(), model.get(i).getBatch_Code());
                    int tedelqty = Integer.parseInt(tesdelqty);
                    if (delqty > 0 && tedelqty > 0) {
                        if (flag.equals("N")) {
//                                int sysQty = Integer.parseInt(model.get(i).getSysQty());
//                                int batchqty = Integer.parseInt(model.get(i).getBatchQty());
//                                int newdel = sysQty- (tedelqty - batchqty);
                            int sysQty = Integer.parseInt(model.get(i).getSysQty());
                            int newdel = sysQty - (delqty + tedelqty);
                            data.setDelQty(String.valueOf(newdel));

                        } else {
                            int sysQty = Integer.parseInt(model.get(i).getSysQty());
                            int newdel = sysQty - (delqty + tedelqty);
                            data.setDelQty(String.valueOf(newdel));
                        }

                    } else if (delqty > 0 && tedelqty == 0) {
                        int sysQty = Integer.parseInt(model.get(i).getSysQty());
                        int newdel = sysQty - delqty;
                        data.setDelQty(String.valueOf(newdel));

                    } else if (delqty == 0 && tedelqty > 0) {
                        if (flag.equals("N")) {
//                                int sysQty = Integer.parseInt(model.get(i).getSysQty());
//                                int batchqty = Integer.parseInt(model.get(i).getBatchQty());
//                                int newdel = sysQty- (tedelqty - batchqty);
//                            data.setDelQty(model.get(i).getDelQty());
//                            data.setBatchQty(model.get(i).getBatchQty());
                            int sysQty = Integer.parseInt(model.get(i).getSysQty());
                            int newdel = sysQty - tedelqty;
                            data.setDelQty(String.valueOf(newdel));


                        } else {


                            int sysQty = Integer.parseInt(model.get(i).getSysQty());
                            int newdel = sysQty - tedelqty;
                            data.setDelQty(String.valueOf(newdel));

                        }
                    } else {
                        data.setDelQty(model.get(i).getDelQty());


                    }
                } else {
                    double delqty = ReturnBatchDataTableAdapter.getcaseqtyd(itemId, invoicenumber, "Y", "N", model.get(i).getBatch_Code());
                    String tesdelqty = TempRestrictedReturnBatchTableAdapter.getRetQtyN(invoicenumber, itemId, model.get(i).getSalId(), model.get(i).getBatch_Code());
                    double tedelqty = Double.parseDouble(tesdelqty);
                    if (delqty > 0 && tedelqty > 0) {
                        if (flag.equals("N")) {
//                                int sysQty = Integer.parseInt(model.get(i).getSysQty());
//                                int batchqty = Integer.parseInt(model.get(i).getBatchQty());
//                                int newdel = sysQty- (tedelqty - batchqty);
//                            data.setDelQty(String.valueOf(totalPiece));
//                            data.setBatchQty(model.get(i).getBatchQty());
                            double sysQty = Double.parseDouble(model.get(i).getSysQty());
                            double newdel = sysQty - (delqty + tedelqty);
                            data.setDelQty(String.valueOf(newdel));

                        } else {
                            double sysQty = Double.parseDouble(model.get(i).getSysQty());
                            double newdel = sysQty - (delqty + tedelqty);
                            data.setDelQty(String.valueOf(newdel));
                        }

                    } else if (delqty > 0 && tedelqty == 0) {
                        double sysQty = Double.parseDouble(model.get(i).getSysQty());
                        double newdel = sysQty - delqty;
                        data.setDelQty(String.valueOf(newdel));

                    } else if (delqty == 0 && tedelqty > 0) {
                        if (flag.equals("N")) {
//                                int sysQty = Integer.parseInt(model.get(i).getSysQty());
//                                int batchqty = Integer.parseInt(model.get(i).getBatchQty());
//                                int newdel = sysQty- (tedelqty - batchqty);
                            double sysQty = Double.parseDouble(model.get(i).getSysQty());
                            double newdel = sysQty - tedelqty;
                            data.setDelQty(String.valueOf(newdel));


                        } else {


                            double sysQty = Double.parseDouble(model.get(i).getSysQty());
                            double newdel = sysQty - tedelqty;
                            data.setDelQty(String.valueOf(newdel));

                        }
                    } else {
                        data.setDelQty(model.get(i).getDelQty());


                    }
                }
//                }
//                if ((String.valueOf(tvhigheruom.getText()).equals("0") || String.valueOf(tvhigheruom.getText()).equals("")) && ( String.valueOf(tvloweruom.getText()).equals("") || String.valueOf(tvloweruom.getText()).equals("0")))
//                    data.setLiQty("0");
//                else
//                    data.setLiQty(model.get(i).getLiQty());
                batch_list.add(data); //saving data into arraylist
            }
            deliveryEditAdapter.notifyDataSetChanged();
            if (weighingItem.equals("N"))
                updateTotal();
            else
                updateTotalDecimal();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage7", getResources().getString(R.string.ok), "", "","");
        }
    }

@Override
public void updateTotal() {
    try {
        // sp_Reason.setSelection(0);
        String upc = "";
        String uomName = "";
        int total = 0;
        int adjTotal = 0;
        int balanceqty=0;
        int picQtyAdj = 0, picLowerAdj = 0;
        int picQty = 0, picLowerQty = 0;

        for (int i = 0; i < batch_list.size(); i++) {
            total = total + Integer.parseInt(batch_list.get(i).getBatchQty());
            adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
            batch_list.get(i).getBatchQty();
        }
        balanceqty = totalCount1 - total;
        tvBalaceQtyToAdd.setText(getResources().getString(R.string.balnce_qty_to_added) + " " + String.valueOf(balanceqty));
//        tvHigherDelQty.setText(String.valueOf(total));
//
//        String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
//        //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
//        uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
//        if (sysHuomId.equals(uomId)) {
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
////            int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId));
////            picQty = total / uomUpc;
////            picLowerQty = total % uomUpc;
////            picQtyAdj = adjTotal / uomUpc;
////            picLowerAdj = adjTotal % uomUpc;
////            higheruomqty = picQty;
////            HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(sysHuomId);
////            HigherUOMnameId = sysHuomId;
////            hloweruomqty = picLowerQty;
////            LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(sysLuomId);
////            LowerUOMnameId = sysLuomId;
////            Adjhigheruomqty = picQtyAdj;
////            AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(sysHuomId);
////            AdjHigherUOMnameId = sysHuomId;
////
////            Adjhloweruomqty = picLowerAdj;
////            AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(LowerUOMname);
////            AdjLowerUOMnameId = sysLuomId;
//            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(itemId));
//
//            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total));
//            higheruomqty = Integer.parseInt(returnArrayH[1]);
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
//        }
//        if (higheruomqty == 0) {
//            tvHDelUom.setVisibility(View.GONE);
//            tvHigherDelQty.setVisibility(View.GONE);
//        } else {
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
////        if (!isDataChangeInAddNew()) {
////            sp_Reason.setEnabled(false);
////            sp_Reason.setAlpha(0.5f);
////        } else {
////            sp_Reason.setEnabled(true);
////            sp_Reason.setAlpha(1.0f);
////        }
    }
    catch (Exception ex) {
        StackTraceElement element = ex.getStackTrace()[0];
        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
        String fullMessage = String.valueOf(ex) + "\n" + location;
        showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        showAlertDialog(getResources().getString(R.string.alert), "fullMessage8", getResources().getString(R.string.ok), "", "","");
    }


}
    @Override
    public void updateTotalDecimal() {
        try {
            String upc = "";
            String uomName = "";
            double total = 0;
            double adjTotal = 0;
            double balanqty = 0;
            double picQtyAdj = 0, picLowerAdj = 0;
            double picQty = 0, picLowerQty = 0;

            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Double.parseDouble(batch_list.get(i).getBatchQty());
                adjTotal = adjTotal + Double.parseDouble(batch_list.get(i).getAdjQty());
                batch_list.get(i).getBatchQty();
            }
            balanqty =totalCount2 - total;
            tvBalaceQtyToAdd.setText(getResources().getString(R.string.balnce_qty_to_added) + " " + String.valueOf(balanqty));

//            tvHigherDelQty.setText(String.valueOf(total));
//
//            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
//            //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
//            uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
//            if (sysHuomId.equals(uomId)) {
//                higheruomqtyd = total;
//                HigherUOMname = uomName;
//                HigherUOMnameId = uomId;
//
//                hloweruomqty = 0;
//                LowerUOMname = "";
//                LowerUOMnameId = "";
//
//                Adjhigheruomqtyd = adjTotal;
//                AdjHigherUOMname = uomName;
//                AdjHigherUOMnameId = uomId;
//
//                Adjhloweruomqty = 0;
//                AdjLowerUOMname = "";
//                AdjLowerUOMnameId = "";
//            } else {
//                double uomUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId));
//                picQty = total / uomUpc;
//                picLowerQty = total % uomUpc;
//                picQtyAdj = adjTotal / uomUpc;
//                picLowerAdj = adjTotal % uomUpc;
//                higheruomqtyd = picQty;
//                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(sysHuomId);
//                HigherUOMnameId = sysHuomId;
//                hloweruomqtyd = picLowerQty;
//                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(sysLuomId);
//                LowerUOMnameId = sysLuomId;
//                Adjhigheruomqtyd = picQtyAdj;
//                AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(sysHuomId);
//                AdjHigherUOMnameId = sysHuomId;
//
//                Adjhloweruomqtyd = picLowerAdj;
//                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(LowerUOMname);
//                AdjLowerUOMnameId = sysLuomId;
//
//            }
//            if (higheruomqtyd == 0) {
//                tvHDelUom.setVisibility(View.GONE);
//                tvHigherDelQty.setVisibility(View.GONE);
//            } else {
//                tvHDelUom.setVisibility(View.VISIBLE);
//                tvHigherDelQty.setVisibility(View.VISIBLE);
//                tvHDelUom.setText(HigherUOMname + " : ");
//                tvHigherDelQty.setText(String.valueOf(higheruomqtyd));
//            }
//            if (hloweruomqtyd == 0) {
//                tvLDelUom.setVisibility(View.GONE);
//                tvLDelUomVal.setVisibility(View.GONE);
//            } else {
//                tvLDelUom.setVisibility(View.VISIBLE);
//                tvLDelUomVal.setVisibility(View.VISIBLE);
//                tvLDelUom.setText(LowerUOMname + " : ");
//                tvLDelUomVal.setText(String.valueOf(hloweruomqtyd));
//            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage9", getResources().getString(R.string.ok), "", "","");
        }
    }



    private void listeners() {
        try {
            rlBack.setOnClickListener(v -> {

                finish();

            });
//        rlHigherPlusIv.setOnClickListener(v -> {
//            etCaseQty.clearFocus();
//            int vanStockHqtyInt = Integer.parseInt(vanStockHqty);
//            if (etCaseQty.getText().length() > 0) {
//                int val = Integer.parseInt(etCaseQty.getText().toString());
//                if(val<=vanStockHqtyInt){
//                if (etPieceQty.getText().length() > 0) {
//                    int pieceVal = Integer.parseInt(etPieceQty.getText().toString());
//                    int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
//                    if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= vsPieceVal)) {
//                        val = val + 1;
//                        sysHqty=String.valueOf(val);
//                        etCaseQty.setText(String.valueOf(val));
//
//
//                    }} else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "", "");
//                    }
//                } else {
//                    if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
//                        val = val + 1;
//                        sysHqty=String.valueOf(val);
//                        etCaseQty.setText(String.valueOf(val));
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "", "");
//                    }
//                }
//
//            }
//            else {
//                if (etPieceQty.getText().length() > 0) {
//                    int pieceVal = Integer.parseInt(etPieceQty.getText().toString());
//                    int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
//                    if (((Integer.parseInt("1") * Integer.parseInt(higherUpc)) <= vsPieceVal)) {
//                        sysHqty="1";
//                        etCaseQty.setText("1");
//
//
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "", "");
//                    }
//                }
//
//                else {
//                    sysHqty="1";
//                    etCaseQty.setText("1");
//                    int newVal = Integer.parseInt(etCaseQty.getText().toString());
//                    if (((Integer.parseInt(String.valueOf(newVal)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
//
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "", "");
//                        etCaseQty.setText("");
//                        sysHqty="0";
//                    }
//                }
//            }
//            updateTotalPieces(etCaseQty.getText().toString(),etPieceQty.getText().toString());
//
//        });
            rlHigherPlusIv.setOnClickListener(v -> {
                etCaseQty.clearFocus();
                if (weighingItem.equals("N")) {
                    int vanStockHqtyInt = Integer.parseInt(vanStockHqty); // total stock in CASES

                    int val = 0;
                    if (etCaseQty.getText().length() > 0) {
                        val = Integer.parseInt(etCaseQty.getText().toString());
                    }

                    // Check if the increment will exceed the van stock
                    if (val + 1 <= vanStockHqtyInt) {
                        val = val + 1;
                        sysHqty = String.valueOf(val);
                        etCaseQty.setText(String.valueOf(val));
                        priceCalculation();
                        if (weighingItem.equals("N")) {
                            updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());
                        } else {
                            updateTotalPiecesDecimal(etCaseQty.getText().toString(), etPieceQty.getText().toString());

                        }
                    } else {
                        showAlertDialog(
                                getResources().getString(R.string.alert),
                                getResources().getString(R.string.Entered_qty_is_greater_van),
                                getResources().getString(R.string.ok),
                                "", "", ""
                        );
                    }
                } else {

                    double vanStockHqtyInt = Double.parseDouble(vanStockHqty); // total stock in CASES

//                    double val = 0;
//                    if (etCaseQty.getText().length() > 0) {
//                        val = Double.parseDouble(etCaseQty.getText().toString());
//                    }
                    String txt = etCaseQty.getText().toString().trim();

                    double val;
                    if (txt.isEmpty() || txt.equals(".")) {
                        val = 0.0;
                    } else {
                        try {
                            val = Double.parseDouble(txt);
                        } catch (Exception e) {
                            val = 0.0;   // final safety
                        }
                    }
                    // Check if the increment will exceed the van stock
                    if (val + 1 <= vanStockHqtyInt) {
                        val = val + 1;
                        sysHqty = String.valueOf(val);
                        etCaseQty.setText(String.valueOf(val));
                        priceCalculation();
                        if (weighingItem.equals("N")) {
                            updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());
                        } else {
                            updateTotalPiecesDecimal(etCaseQty.getText().toString(), etPieceQty.getText().toString());

                        }
                    } else {
                        showAlertDialog(
                                getResources().getString(R.string.alert),
                                getResources().getString(R.string.Entered_qty_is_greater_van),
                                getResources().getString(R.string.ok),
                                "", "", ""
                        );
                    }
                }
            });
            rlHigherMinusIv.setOnClickListener(v -> {
                etCaseQty.clearFocus();
                if (weighingItem.equals("N")) {
                    if (etCaseQty.getText().length() > 0) {
                        int val = Integer.parseInt(etCaseQty.getText().toString());
                        if (val > 0) {
                            val = val - 1;
                            if (val == 0) {
                                sysHqty = "0";
                                etCaseQty.setText("0");
                            } else {
                                sysHqty = String.valueOf(val);
                                etCaseQty.setText(String.valueOf(val));
                            }
                        }
                        priceCalculation();
                    } else {
                        sysHqty = "0";
                        etCaseQty.setText("0");
                        priceCalculation();
                    }
                } else {
                    if (etCaseQty.getText().length() > 0) {
                        String txt = etCaseQty.getText().toString().trim();

                        double val;
                        if (txt.isEmpty() || txt.equals(".")) {
                            val = 0.0;
                        } else {
                            try {
                                val = Double.parseDouble(txt);
                            } catch (Exception e) {
                                val = 0.0;   // final safety
                            }
                        }
//                        double val = Double.parseDouble(etCaseQty.getText().toString());
                        if (val > 0) {
                            val = val - 1;
                            if (val == 0) {
                                sysHqty = "0";
                                etCaseQty.setText("0");
                            } else {
                                sysHqty = String.valueOf(val);
                                etCaseQty.setText(String.valueOf(val));
                            }
                        }
                        priceCalculation();
                    } else {
                        sysHqty = "0";
                        etCaseQty.setText("0");
                        priceCalculation();
                    }
                }
                if (weighingItem.equals("N")) {
                    updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());
                } else {
                    updateTotalPiecesDecimal(etCaseQty.getText().toString(), etPieceQty.getText().toString());

                }

            });
//        rlLowerPlusIv.setOnClickListener(v -> {
//            etPieceQty.clearFocus();
//
//            if (etPieceQty.getText().length() > 0) {
//                int val = Integer.parseInt(etPieceQty.getText().toString());
//                if (etCaseQty.getText().length() > 0) {
//                    int caseVal = Integer.parseInt(etCaseQty.getText().toString());
//                    int pieceVsTot = Integer.parseInt(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
//                    if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(lowerUpc)) <= pieceVsTot)) {
//                        val = val + 1;
//                        sysLqty=String.valueOf(val);
//                        etPieceQty.setText(String.valueOf(val));
//
//
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "", "");
//                    }
//                } else {
//                    if ((Integer.parseInt(String.valueOf(val)) < Integer.parseInt(totalPiece))) {
//                        val = val + 1;
//                        sysLqty=String.valueOf(val);
//                        etPieceQty.setText(String.valueOf(val));
//
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "", "");
//                    }
//                }
//                priceCalculation();
//            } else {
//                if (etCaseQty.getText().length() > 0) {
//                    int caseVal = Integer.parseInt(etCaseQty.getText().toString());
//                    int pieceVsTot = Integer.parseInt(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
//                    if (((Integer.parseInt("1") * Integer.parseInt(lowerUpc)) <= pieceVsTot)) {
//                        sysLqty="1";
//                        etPieceQty.setText(String.valueOf(1));
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "", "");
//                    }
//                }
//                else {
//                    sysLqty="1";
//                    etPieceQty.setText(String.valueOf(1));
//                    int newPieceVal = Integer.parseInt(etPieceQty.getText().toString());
//                    if (((Integer.parseInt(String.valueOf(newPieceVal)) * Integer.parseInt(lowerUpc)) <= Integer.parseInt(totalPiece))) {
//
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "", "");
//                        sysLqty="0";
//                        etPieceQty.setText("");
//                    }
//                }
//                priceCalculation();
//            }
//            updateTotalPieces(etCaseQty.getText().toString(),etPieceQty.getText().toString());
//
//        });
            rlLowerPlusIv.setOnClickListener(v -> {
                etPieceQty.clearFocus();
                if (weighingItem.equals("N")) {
                    int vanStockLqtyInt = Integer.parseInt(vanStockLqty); // total lower stock (in pieces or individual units)
                    int val = 0;

                    if (etPieceQty.getText().length() > 0) {
                        val = Integer.parseInt(etPieceQty.getText().toString());
                    }

                    // Check if increment exceeds vanStockLqty
                    if (val + 1 <= vanStockLqtyInt) {
                        val = val + 1;
                        sysLqty = String.valueOf(val);
                        etPieceQty.setText(String.valueOf(val));
                    } else {
                        showAlertDialog(
                                getResources().getString(R.string.alert),
                                getResources().getString(R.string.Entered_qty_is_greater_van),
                                getResources().getString(R.string.ok),
                                "", "", ""
                        );
                    }
                } else {
                    double vanStockLqtyInt = Double.parseDouble(vanStockLqty); // total lower stock (in pieces or individual units)
                    double val = 0;

                    if (etPieceQty.getText().length() > 0) {
                        val = Double.parseDouble(etPieceQty.getText().toString());
                    }

                    // Check if increment exceeds vanStockLqty
                    if (val + 1 <= vanStockLqtyInt) {
                        val = val + 1;
                        sysLqty = String.valueOf(val);
                        etPieceQty.setText(String.valueOf(val));
                    } else {
                        showAlertDialog(
                                getResources().getString(R.string.alert),
                                getResources().getString(R.string.Entered_qty_is_greater_van),
                                getResources().getString(R.string.ok),
                                "", "", ""
                        );
                    }
                }
                priceCalculation();
                if (weighingItem.equals("N")) {
                    updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());
                } else {
                    updateTotalPiecesDecimal(etCaseQty.getText().toString(), etPieceQty.getText().toString());

                }
            });

            rlLowerMinusIv.setOnClickListener(v -> {
                etPieceQty.clearFocus();
                if (weighingItem.equals("N")) {
                    if (etPieceQty.getText().length() > 0) {
                        int val = Integer.parseInt(etPieceQty.getText().toString());
                        if (val > 0) {
                            val = val - 1;
                            if (val == 0) {
                                sysLqty = "0";
                                etPieceQty.setText("0");
                            } else {
                                sysLqty = String.valueOf(val);
                                etPieceQty.setText(String.valueOf(val));
                            }
                        }
                        priceCalculation();
                    } else {
                        sysLqty = "0";
                        etPieceQty.setText("0");
                        priceCalculation();
                    }
                } else {
                    if (etPieceQty.getText().length() > 0) {
                        double val = Double.parseDouble(etPieceQty.getText().toString());
                        if (val > 0) {
                            val = val - 1;
                            if (val == 0) {
                                sysLqty = "0";
                                etPieceQty.setText("0");
                            } else {
                                sysLqty = String.valueOf(val);
                                etPieceQty.setText(String.valueOf(val));
                            }
                        }
                        priceCalculation();
                    } else {
                        sysLqty = "0";
                        etPieceQty.setText("0");
                        priceCalculation();
                    }
                }
                if (weighingItem.equals("N")) {
                    updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());
                } else {
                    updateTotalPiecesDecimal(etCaseQty.getText().toString(), etPieceQty.getText().toString());

                }
            });

//        etCaseQty.addTextChangedListener(new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//
//            }
//
//            @Override
//            public void onTextChanged(CharSequence s, int start, int before, int count) {
//
//            }
//
//            @Override
//            public void afterTextChanged(Editable s) {
//                if(weighingItem.equals("N")){
//                if (etCaseQty.getText().length() > 0) {
//                    if (etPieceQty.getText().length() > 0) {
//                        int pieceVal = Integer.parseInt(etPieceQty.getText().toString());
//                        int caseValVs = Integer.parseInt(totalPiece) - pieceVal * (Integer.parseInt(lowerUpc));
//                        if (((Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc)) <= caseValVs)) {
//
//                        } else {
//                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "", "");
//                            //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                            etCaseQty.setText("");
//                        }
//
//
//                    }
//                    else if (((Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
//
//                    } else if (((Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc)) > Integer.parseInt(totalPiece))) {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "", "");
//                        etCaseQty.setText("");
//                    } else {
//
//                    }
//                }
//                priceCalculation();
//                    if(weighingItem.equals("N")) {
//                        updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());
//                    }else{
//                        updateTotalPiecesDecimal(etCaseQty.getText().toString(), etPieceQty.getText().toString());
//
//                    }//                updateTotal();
//}
//            }
//        });

            etCaseQty.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
                    if (weighingItem.equals("N")) {
                        if (etCaseQty.getText().length() > 0) {
                            if (etPieceQty.getText().length() > 0) {
                                int pieceVal = Integer.parseInt(etPieceQty.getText().toString());
                                int caseValVs = Integer.parseInt(totalPiece) - pieceVal * (Integer.parseInt(lowerUpc));
                                if (((Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc)) <= caseValVs)) {

                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "", "");
                                    //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                    etCaseQty.setText("");
                                }


                            } else if (((Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {

                            } else if (((Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc)) > Integer.parseInt(totalPiece))) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "", "");
                                etCaseQty.setText("");
                            } else {

                            }
                        }
                    } else {
                        if (etCaseQty.getText().length() > 0) {
                            if (etPieceQty.getText().length() > 0) {
                                double pieceVal = Double.parseDouble(etPieceQty.getText().toString());
                                double caseValVs = Double.parseDouble(totalPiece) - pieceVal * (Double.parseDouble(lowerUpc));
                                String hTxt = etCaseQty.getText().toString().trim();
                                if (hTxt.isEmpty() || hTxt.equals(".")) {
                                    hTxt = "0";
                                }
                                if ((Double.parseDouble(hTxt) <= caseValVs)) {

                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "", "");
                                    //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                    etCaseQty.setText("");
                                }


                            } else if (((Double.parseDouble(etCaseQty.getText().toString()) * Double.parseDouble(higherUpc)) <= Double.parseDouble(totalPiece))) {

                            } else if (((Double.parseDouble(etCaseQty.getText().toString()) * Double.parseDouble(higherUpc)) > Double.parseDouble(totalPiece))) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "", "");
                                etCaseQty.setText("");
                            } else {

                            }
                            priceCalculation();
                            updateTotalPiecesDecimal(etCaseQty.getText().toString(), etPieceQty.getText().toString());


                        }
                    }
                    priceCalculation();
                    if (weighingItem.equals("N")) {
                        updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());
                    } else {
                        updateTotalPiecesDecimal(etCaseQty.getText().toString(), etPieceQty.getText().toString());

                    }//                updateTotal();
                }

            });
            etPieceQty.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
                    try {
                        if (etPieceQty.getText().length() > 0) {
                            if (weighingItem.equals("N")) {
                                if (etCaseQty.getText().length() > 0) {
                                    int VsPieceVal = Integer.parseInt(totalPiece) - (Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc));
                                    if (((Integer.parseInt(etPieceQty.getText().toString()) * Integer.parseInt(lowerUpc)) <= VsPieceVal)) {

                                    } else {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "", "");
                                        etPieceQty.setText("");
                                    }
                                } else if ((((Integer.parseInt(etPieceQty.getText().toString())) * Integer.parseInt(lowerUpc)) < Integer.parseInt(totalPiece))) {

                                } else if ((Integer.parseInt(etPieceQty.getText().toString()) * Integer.parseInt(lowerUpc)) > Integer.parseInt(totalPiece)) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "", "");
                                    etPieceQty.setText("");

                                }
                            } else {
                                if (etCaseQty.getText().length() > 0) {
                                    double VsPieceVal = Double.parseDouble(totalPiece) - (Double.parseDouble(etCaseQty.getText().toString()) * Double.parseDouble(higherUpc));
                                    if (((Double.parseDouble(etPieceQty.getText().toString()) * Double.parseDouble(lowerUpc)) <= VsPieceVal)) {

                                    } else {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "", "");
                                        etPieceQty.setText("");
                                    }
                                } else if ((((Double.parseDouble(etPieceQty.getText().toString())) * Double.parseDouble(lowerUpc)) < Double.parseDouble(totalPiece))) {

                                } else if ((Double.parseDouble(etPieceQty.getText().toString()) * Double.parseDouble(lowerUpc)) > Double.parseDouble(totalPiece)) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "", "");
                                    etPieceQty.setText("");

                                }
                            }
                            priceCalculation();
                            if (weighingItem.equals("N")) {
                                updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());
                            } else {
                                updateTotalPiecesDecimal(etCaseQty.getText().toString(), etPieceQty.getText().toString());

                            }
                        }
                    }
                    catch (Exception ex) {
                        StackTraceElement element = ex.getStackTrace()[0];
                        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                        String fullMessage = String.valueOf(ex) + "\n" + location;
                        showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//                        showAlertDialog(getResources().getString(R.string.alert), "fullMessage10", getResources().getString(R.string.ok), "", "","");
                    }

                }

            });

            btnConfirm.setOnClickListener(v -> {

                int itmIdM = TempRestrictedReturnTableAdapter.IsItemExits(itemId, invoicenumber, page, "S");

                if (itmIdM == 0) {
//                try {
                    if (getTotalCount()) {
//                        if (ReturnBatchDataTableAdapter.getAllBatchData(itemId, delNumber, "Y", customer_id).size() <= 0) {
                        if (transtype.equals("SL")) {
                            for (int i = 0; i < batch_list.size(); i++) {
//                            if (page.equals("GR")) {
//                                invoiceNumber = invoiceNumber.replace("INV", "GCR");
//                            } else {
//                                invoiceNumber = invoiceNumber.replace("INV", "BCR");
//                            }
                                BatchArrayListInvoice list = new BatchArrayListInvoice();
                                list.setBatch_Date(batch_list.get(i).getBatch_Date());
                                list.setBatch_Code(batch_list.get(i).getBatch_Code());
                                list.setBatch_Uom(batch_list.get(i).getBatchUomId());
                                list.setBatchQty(batch_list.get(i).getBatchQty());
                                list.setItemId(itemId);
                                list.setCusID(customerId);
                                list.setRequestNumber(batch_list.get(i).getInvoiceNumber());
                                list.setRetType("RE");
                                list.setSalesNumber(invoicenumber);
                                list.setPageRetType(page);
                                list.setDelQty(batch_list.get(i).getDelQty());
                                list.setSlbSalId(batch_list.get(i).getSlbSalId());
                                list.setSalId(batch_list.get(i).getSalId());
                                list.setInvoiceNumber(batch_list.get(i).getInvoiceNumber());
                                list.setSpec("Y");
                                list.setChecked("N");
                                list.setReqId("");
                                list.setWeighingItem(weighingItem);
//                             if (!batch_list.get(i).getBatchQty().equals("0")) {
//                                 int itemexist = TempRestrictedReturnBatchTableAdapter.isItemExistsBatch(itemId, invoicenumber, batch_list.get(i).getBatch_Code(), page,"N");
//                                 if (itemexist == 0) {
//                                     TempRestrictedReturnBatchTableAdapter.insertRestrictedReturnAllBatchDatas(list);
//                                 }
//                                 else {
//                                     if ((weighingItem.equals("Y"))) {
//                                         if(flag.equals("N")){
//                                             double batchQty = TempRestrictedReturnBatchTableAdapter.getBatchQtyDb(itemId, invoicenumber, batch_list.get(i).getBatch_Code());
//                                             double totalQty = (batchQty - (Double.parseDouble(batch_list.get(i).getBatchQty())+Double.parseDouble(curretbatchqty)));
//                                             TempRestrictedReturnBatchTableAdapter.updateBatchQtyinvoice(itemId, String.valueOf(totalQty), invoicenumber, batch_list.get(i).getBatch_Code());
//                                         }
//                                         double batchQty = TempRestrictedReturnBatchTableAdapter.getBatchQtyDb(itemId, invoicenumber, batch_list.get(i).getBatch_Code());
//                                         double totalQty = batchQty + Double.parseDouble(batch_list.get(i).getBatchQty());
//                                         TempRestrictedReturnBatchTableAdapter.updateBatchQtyinvoice(itemId, String.valueOf(totalQty), invoicenumber, batch_list.get(i).getBatch_Code());
//                                     }else {
//                                         if(flag.equals("N")){
//                                             int batchQty = TempRestrictedReturnBatchTableAdapter.getBatchQty(itemId, invoicenumber, batch_list.get(i).getBatch_Code());
//                                             int totalQty = (batchQty + Integer.parseInt(batch_list.get(i).getBatchQty())-Integer.parseInt(curretbatchqty));
//                                             TempRestrictedReturnBatchTableAdapter.updateBatchQtyinvoice(itemId, String.valueOf(totalQty), invoicenumber, batch_list.get(i).getBatch_Code());
//                                         }
//                                         int batchQty = TempRestrictedReturnBatchTableAdapter.getBatchQty(itemId, invoicenumber, batch_list.get(i).getBatch_Code());
//                                         int totalQty = batchQty + Integer.parseInt(batch_list.get(i).getBatchQty());
//                                         TempRestrictedReturnBatchTableAdapter.updateBatchQtyinvoice(itemId, String.valueOf(totalQty), invoicenumber, batch_list.get(i).getBatch_Code());
//                                     }
//
////                                     TempRestrictedReturnBatchTableAdapter.updateBatchQty(itemId, batch_list.get(i).getAdjQty(), invoicenumber, batch_list.get(i).getBatch_Code());
                                RRTempInvoiceBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), itemId, batch_list.get(i).getBatchQty(), batch_list.get(i).getInvoiceNumber());
//                                 } }
                            }
                        } else {
                            if (TempBuyBackReturnBatchTableAdapter.getAllBatchData(itemId, invoicenumber, "Y", isPage).size() <= 0) {
                                for (int i = 0; i < batch_list.size(); i++) {
                                    String invoiceNumber = SalesTransactionHeaderTableAdapter.getInvoiceNumber();
                                    if (isPage.equals("GR")) {
                                        invoiceNumber = invoiceNumber.replace("INV", "GCR");
                                    } else {
                                        invoiceNumber = invoiceNumber.replace("INV", "BCR");
                                    }
                                    BatchArrayListInvoice list = new BatchArrayListInvoice();
                                    list.setBatch_Date(batch_list.get(i).getBatch_Date());
                                    list.setBatch_Code(batch_list.get(i).getBatch_Code());
                                    list.setBatch_Uom(batch_list.get(i).getBatchUomId());
                                    list.setBatchQty(batch_list.get(i).getBatchQty());
                                    list.setItemId(itemId);
                                    list.setCusID(customerId);
                                    list.setRequestNumber(invoiceNumber);
                                    list.setRetType("BBF" + isPage);
                                    list.setSalesNumber(invoiceNumber);
                                    list.setPageRetType(isPage);
                                    list.setDelQty(batch_list.get(i).getDelQty());
                                    list.setSlbSalId(batch_list.get(i).getSlbSalId());
                                    list.setSalId(batch_list.get(i).getSalId());
                                    list.setInvoiceNumber(batch_list.get(i).getInvoiceNumber());
                                    list.setSpec("Y");
                                    list.setChecked("N");
                                    list.setPrn_trn_id(batch_list.get(i).getSlbSalId() + "0" + batch_list.get(i).getPrmId());
//                            if (!batch_list.get(i).getBatchQty().equals("0"))
                                    TempBuyBackReturnBatchTableAdapter.insertRestrictedReturnAllBatchDatas(list);
                                    RRTempInvoiceBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), itemId, batch_list.get(i).getBatchQty(), batch_list.get(i).getInvoiceNumber());

                                }
                            } else {
                                for (int i = 0; i < batch_list.size(); i++) {
                                    TempBuyBackReturnBatchTableAdapter.updateTotalQty(batch_list.get(i).getBatchQty(), invoicenumber, itemId, batch_list.get(i).getBatch_Code(), "Y", isPage);
                                    RRTempInvoiceBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), itemId, batch_list.get(i).getBatchQty(), batch_list.get(i).getInvoiceNumber());

                                }
                            }
                        }

                        Intent intent = new Intent();

                        intent.putExtra("PrdId", itemId);
                        intent.putExtra("payment_type", "");
                        intent.putExtra("customer_id", customerId);
                        intent.putExtra("ItemName", itemName);
                        intent.putExtra("delNumber", invoicenumber);
                        intent.putExtra("reasonName", "");
                        intent.putExtra("spec", Type);
                        intent.putExtra("prmId", "");
                        intent.putExtra("Disc", "");
                        intent.putExtra("delNoteId", "");
                        intent.putExtra("caseElgQty", vanStockHqty);
                        intent.putExtra("pieceElgQty", vanStockLqty);
                        intent.putExtra("index", Index);
//                    if (Integer.parseInt(sysHqty) <= 0 && Integer.parseInt(sysLqty) > 0) {
                        intent.putExtra("higherReturnPrice", hPrice);
                        intent.putExtra("lowerReturnPrice", lPrice);
                        intent.putExtra("reqHuomUPC", hUomUpc);
                        intent.putExtra("reqLuomUpc", lUomUpc);
                        intent.putExtra("Huom", sysHuomId);
                        if (weighingItem.equals("N")) {
                            String hqty = etCaseQty.getText().toString().trim();
                            String lqty = etPieceQty.getText().toString().trim();
                            intent.putExtra("HuomVal", hqty);
                            intent.putExtra("LuomVal", lqty);
                        } else {
                            String hqty = etCaseQty.getText().toString().trim();
                            String lqty = etPieceQty.getText().toString().trim();
                            intent.putExtra("HuomVal", hqty);
                            intent.putExtra("LuomVal", lqty);
                        }
                        intent.putExtra("Luom", sysLuomId);
                        intent.putExtra("DelHUomName", vanStockHuom);
                        intent.putExtra("DelLUomName", vanStockLuom);
//                    } else if (Integer.parseInt(sysHqty) > 0 && Integer.parseInt(sysLqty) > 0) {
//                        intent.putExtra("higherReturnPrice", hPrice);
//                        intent.putExtra("lowerReturnPrice", lPrice);
//                        intent.putExtra("reqHuomUPC", hUomUpc);
//                        intent.putExtra("reqLuomUpc", lUomUpc);
//                        intent.putExtra("Huom", HigherUOMnameId);
//                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                        intent.putExtra("Luom", LowerUOMnameId);
//                        intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
//                        intent.putExtra("DelHUomName", HigherUOMname);
//                        intent.putExtra("DelLUomName", LowerUOMname);
//                    } else if (Integer.parseInt(sysHqty) > 0 && Integer.parseInt(sysLqty) <= 0) {
//                        intent.putExtra("higherReturnPrice", hPrice);
//                        intent.putExtra("lowerReturnPrice", lPrice);
//                        intent.putExtra("reqHuomUPC", hUomUpc);
//                        intent.putExtra("reqLuomUpc", "0");
//                        intent.putExtra("Huom", HigherUOMnameId);
//                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                        intent.putExtra("Luom", "0");
//                        intent.putExtra("LuomVal", String.valueOf(0));
//                        intent.putExtra("DelHUomName", HigherUOMname);
//                        intent.putExtra("DelLUomName", "");
//                    }
//                    if (imagePath != null && !imagePath.isEmpty()) {
//                        intent.putExtra("receiptImage", getImageByteArray(imagePath));
//                    }
                        setResult(RESULT_OK, intent);
                        finish();

//
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Total_batch_qty_must_be_equal_to_total_qty), getResources().getString(R.string.ok), "", "", "");
                    }
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Already_add_this_item), getResources().getString(R.string.ok), "", "alert", "");
                }
//                    } else {
//                        showAlertDialog("Alert", "Total batches entered are not matching with the selling UOM, Try entering proper values",
//                                "Ok", "", "", null);
//                    }
//    } catch (Exception e) {
//        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
//    }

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
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage12", getResources().getString(R.string.ok), "", "","");
        }
        if (totalQty % Integer.parseInt(uomUpc) == 0) {
            return true;
        } else {
            return false;
        }

    }
    public Boolean getTotalBatchQtyd(String uomUpc) {
        double totalQty = 0;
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
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage13", getResources().getString(R.string.ok), "", "","");
        }
        if (totalQty % Double.parseDouble(uomUpc) == 0) {
            return true;
        } else {
            return false;
        }

    }
//    public Boolean getTotalCount() {
//
//        int totalQty = 0;
//        for (int i = 0; i < batch_list.size(); i++) {
//            totalQty = totalQty + Integer.parseInt(batch_list.get(i).getBatchQty());
//        }
//        if (totalQty == totalCount1) {
//            return true;
//        } else {
//            return false;
//        }
//
//    }
    public Boolean getTotalCount() {
    double totalQty = 0;
    try {

        for (int i = 0; i < batch_list.size(); i++) {
            if ("Y".equalsIgnoreCase(weighingItem)) {
                // Use double parsing for weighing items
                totalQty += Double.parseDouble(batch_list.get(i).getBatchQty());
            } else {
                // Use integer parsing for non-weighing items
                totalQty += Integer.parseInt(batch_list.get(i).getBatchQty());
            }
        }
    }
    catch (Exception ex) {
        StackTraceElement element = ex.getStackTrace()[0];
        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
        String fullMessage = String.valueOf(ex) + "\n" + location;
        showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        showAlertDialog(getResources().getString(R.string.alert), "fullMessage14", getResources().getString(R.string.ok), "", "","");
    }

    if ("Y".equalsIgnoreCase(weighingItem)) {
        // For weighing items, compare double values with a tolerance
        return Math.abs(totalQty - totalCount2) < 0.0001;
    } else {
        // For non-weighing items, compare integers exactly
        return (int) totalQty == totalCount1;
    }
}


    public Boolean getTotalCountd() {
        double totalQty = 0;
        try {
            for (int i = 0; i < batch_list.size(); i++) {
                totalQty = totalQty + Double.parseDouble(batch_list.get(i).getBatchQty());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage15", getResources().getString(R.string.ok), "", "","");
        }
        if (totalQty == totalCount1) {
            return true;
        } else {
            return false;
        }

    }



    private void priceCalculation() {
        try {
            double subTotal = 0.00;
            double vatPercent = 0.00;
            String casePrice = "0.00", piecePrice = "0.00", caseQty = "0", pieceQty = "0";
            hPrice = Double.parseDouble(higherprice);
            lPrice = Double.parseDouble(lowerprice);


            if (etCaseQty.getText().length() > 0) {
                caseQty = etCaseQty.getText().toString();
            } else {
                caseQty = "0";
            }
            if (etPieceQty.getText().length() > 0) {
                pieceQty = etPieceQty.getText().toString();
            } else {
                pieceQty = "0";
            }
            double lineTotal =
                (safeParse(caseQty) * hPrice) +
                        (safeParse(pieceQty) * lPrice);
//            double lineTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(caseQty) * hPrice) +
//                    (Double.parseDouble(pieceQty) * lPrice)) + "");

            subTotal = subTotal + lineTotal;


            tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage16", getResources().getString(R.string.ok), "", "","");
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
        try {
            spLUomList.clear();


            int HUpc = Integer.valueOf(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc());
            for (int i = 0; i < uomList.size(); i++) {
                if (Integer.parseInt(uomList.get(i).getUpc()) <= HUpc) {
                    if (spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID().equals(uomList.get(i).getUomID())) {

                    } else {
                        spLUomList.add(uomList.get(i));
                    }
                }
            }

            for (int i = 0; i < spLUomList.size(); i++) {
                if (spLUomList.get(i).getUomID().equals(sysLuomId)) {
                    pos = i;
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage18", getResources().getString(R.string.ok), "", "","");
        }
        return pos;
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

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
    }
    public Boolean isDataChangeInAddNew() {
        for (int i = 0; i < batch_list.size(); i++) {
            if (!((batch_list.get(i).getAdjQty().equals("0.000")) || (batch_list.get(i).getAdjQty().equals("0")))) {
                return true;
            }
        }
        return false;
    }

    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0","0"};
        try {
            if (Integer.parseInt(totalQty) != 0) {
                int total = Integer.parseInt(totalQty);
                for (int i = 0; i < uomList.size(); i++) {

                    if (total % Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                        returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                        returnArray[4] = uomList.get(i).getUpc();
                        if (returnArray[1].equals("0")) {
                            continue;
                        }
                        break;
                    } else {
                        if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
                            returnArray[0] = uomList.get(i).getUomID();
                            returnArray[3] = uomList.get(i).getUomName();
                            returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                            returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                            returnArray[4] = uomList.get(i).getUpc();
                            if (returnArray[1].equals("0")) {
                                continue;
                            }
                            break;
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
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage20", getResources().getString(R.string.ok), "", "","");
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
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage21", getResources().getString(R.string.ok), "", "","");
        }

        return returnArray;
    }
    private double safeParse(String v) {
        if (v == null) return 0.0;
        v = v.trim();
        if (v.isEmpty() || v.equals(".")) return 0.0;
        return Double.parseDouble(v);
    }

}