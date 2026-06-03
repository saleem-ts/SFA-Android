package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.invoicelisting;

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
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.restrictedserial.RestrictedReturnSerialAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesSerialTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.serialListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadin.loadindetails.StockSerialTableAdapter;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.ItemPricing.PriceChangeDataModel;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.promotion.PromotionListItemActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.RRTempInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestSingleInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempBuyBackReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnRequestSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialSalesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporarySalesRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RestrictedReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class RRInvoiceDetailSerialActivity extends AppCompact implements BatchTotal, serialListener,CustomAlertDialogOld.OnAlertButtonClickListeners{
    ImageView ivBack;
    RelativeLayout rlBack,rlLowerUom,rlHigherUom;
    TextView tvActivityTitle,tvSpec, tvNoData,tvItemCode,tvItemName,tvVanStockHuomName,tvVanStockLuomName,tvVanStockHuomQty,tvVanStockLUomQty, tvTotalPc,tvMinVal,tvMaxVal,tvHSellingPrice;
    TextView tvHUomPriceRange,tvTotalAmount,tvSelHiCs,etHigherPrice,etCaseQty,tvLSellingPrice,tvLUomPriceRange,tvSelHiPc,etLowerPrice,etPieceQty,tvPriceUpdateRange;
    TextView tvMustSell,tvPromo;
    View albView;
    CardView cvCase,cvPiece,cvPromoDetail;
    Button btnConfirm;
    String Checked  = "N",linetotal,cusData,invoicenumber,higherprice,lowerprice,Pagename;
    String itemId,itemCode,itemName,Index,Type,sysHuomName,sysHuomId,sysHqty,sysLuom,sysLuomId,sysLqty,totalPiece,lowerUpc,higherUpc,transtype,
            isPage,vanStockHuom,vanStockLuom,vanStockHqty,vanStockLqty,totalCount,hLimit,lLimit,totEnteredPc,customerId,payType,item_image,
            mustsell,promo,hUomUpc="",lUomUpc="";
    Spinner spHigherUom,spLowerUom;
    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spLUomList = new ArrayList<>();
    SpinnerAdapterUOM spHUomAdapter;
    SpinnerAdapterUOM spLUomAdapter;
    ImageView rlHigherPlusIv,rlHigherMinusIv;
    ImageView iv_un_checked;
    ImageView rlLowerPlusIv,rlLowerMinusIv;
    boolean hUomFlag = false,lUomFlag=false;
    LinearLayout liHigherPlusIv,liHigherMinusIv,liLowerPlusIv,liLowerMinusIv;
    double hPrice,lPrice;
    double csHuomHigherPercent=0.0,csHuomLowerPercent=0.0,csLuomHigherPercent=0.0,csLuomLowerPercent=0.0;
    TextView  tvTotalCaseQty ,
            tvTotalPieceQty ,
            tvTotalCount ;
    int totalCount1=0;
    int totalReqQty = 0;

    private ArrayList<BatchArrayList> serial_batch_List = new ArrayList<>();
    private ArrayList<BatchArrayList> temp_list = new ArrayList<>();
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private ArrayList<PromotionListDataModel> pomotionList = new ArrayList<>();
    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,reasonId="";
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ";
    int Adjhigheruomqty;
    int Adjhloweruomqty ;
    int higheruomqty;
    int hloweruomqty;
    String HigherUOMname =" ",weighingItem,sysHUomName,sysHQty,sysLUom,sysLQty,approvalStatus;
    String LowerUOMname =" ",lineNumber,qtyAddedStatus="";
    RecyclerView rvItems;
    TextView tvBalaceQtyToAdd, tvHigherDelQty,tvHDelUom,tvLDelUom,tvLDelUomVal,tvloweuom,tvhigheruom;
    RelativeLayout rlHeaader,lowervalue,highervalue;
    private RRInvoiceDetailSerialAdapter serial_batch_Adapter;

    ProgressBar progressBar;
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
        try {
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
            TempSerialReturnTableAdapter.init(this);
            RRTempInvoiceBatchTableAdapter.init(this);
            ReturnBatchDataTableAdapter.init(this);
            TempSerialReturnTableAdapter.deleteDetail();
            SalesTransactionHeaderTableAdapter.init(this);
            TempBuyBackReturnBatchTableAdapter.init(this);
            TempRestrictedReturnBatchTableAdapter.init(this);
            TempRestrictedReturnTableAdapter.init(this);
            TemporarySalesRequestTableAdapter.init(this);
            CustomerTableAdapter.init(this);

            setContentView(R.layout.activity_rr_invoice_serial);
            getIntentValues();
            cast();
            initValuesToViews();

//        iv_un_checked.setEnabled(false);
//        iv_un_checked.setAlpha(0.5f);
//        Checked = "N";
//          initItemsRecylerView(0);
            initItemsRecyclerView();
            ArrayList<BatchArrayListInvoice> batchlist;
            batchlist = ReturnBatchDataTableAdapter.getAllSerialData(itemId, invoicenumber, "S", customerId, "N");
            for (int j = 0; j < batchlist.size(); j++) {
                RRTempInvoiceBatchTableAdapter.updateStatus("Y", batchlist.get(j).getBatch_Code(), batchlist.get(j).getRequestNumber(), batchlist.get(j).getItemId(), "S");
            }
            ArrayList<BatchArrayList> model1 = RRTempInvoiceBatchTableAdapter.getAllBatchDataNewUncheckedData(itemId, dspId, "S", invoicenumber, transtype);
            TempSerialReturnTableAdapter.insertRestrictedReturnAllserialDataNew(model1, Checked);
            listeners();
            boolean isMultiUomEnabled = LoginSharedPref.getRotEnableMultipleUom().equals("Y");

            rvItems.scrollToPosition(0);
            getRequestHeaderDataPagination(1, "normal");
            priceCalculation();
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
            rvItems = findViewById(R.id.rv_items);
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvItems.setLayoutManager(layoutManager);
            serial_batch_Adapter = new RRInvoiceDetailSerialAdapter(this, serial_batch_List, invoicenumber, isPage);
            rvItems.setAdapter(serial_batch_Adapter);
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
            isPage= getIntent().getStringExtra("page");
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
            Pagename= getIntent().getStringExtra("isPage");
            transtype= getIntent().getStringExtra("Trans_type");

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
            iv_un_checked = findViewById(R.id.iv_un_checked);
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
            etLowerPrice = findViewById(R.id.update_pc_price_value);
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
            tvBalaceQtyToAdd = findViewById(R.id.tv_balace_qty_tobe_added);
            tvLDelUomVal = findViewById(R.id.tv_total_load_qty_Uom_count1);
            rlHeaader = findViewById(R.id.layout9);
            tvloweuom = findViewById(R.id.lower_uom);
            tvhigheruom = findViewById(R.id.higher_uom);
            progressBar = new ProgressBar(this);
            lowervalue = findViewById(R.id.ll_return_qty2);
            highervalue = findViewById(R.id.ll_case_qty);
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

            tvActivityTitle.setText(R.string.item_detail);
            tvItemCode.setText(itemCode);
            tvItemName.setText(itemName);
            tvVanStockHuomName.setText(vanStockHuom);
            tvVanStockLuomName.setText(vanStockLuom);
            tvVanStockHuomQty.setText(" : " + vanStockHqty);
            tvVanStockLUomQty.setText(" : " + vanStockLqty);
            tvTotalPc.setText("(" + totalPiece + " pcs )");
            etCaseQty.setText(sysHqty);
            etPieceQty.setText(sysLqty);
            tvhigheruom.setText(sysHuomName);
            tvloweuom.setText(sysLuom);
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
            hLimit = RouteItemsTableAdapter.getPrdHigherPercent(itemId);
            lLimit = RouteItemsTableAdapter.getPrdLowerPercent(itemId);


            if (Type.equals("Y") || Type.equals("S")) {
                tvSpec.setVisibility(View.VISIBLE);
                rlHeaader.setVisibility(View.VISIBLE);

            } else {
                tvSpec.setVisibility(View.GONE);
                rlHeaader.setVisibility(View.GONE);

            }


            uomList.clear();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(itemId, customerId, payType));
            updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());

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
            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
            if (!higherqty.equals("") && Integer.parseInt(higherqty) > 0) {
                totalQty = Integer.parseInt(higherqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId));


                tvTotalCaseQty.setVisibility(View.VISIBLE);

                tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - " + higherqty);

                if (sysHuomId.equals(uomId)) {

                    tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - " + higherqty);
                } else {

                    tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - " + higherqty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + higherqty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            } else {
                tvTotalCaseQty.setVisibility(View.GONE);
            }
            if (!lowerQty.equals("") && Integer.parseInt(lowerQty) > 0) {
                totalQtyLower = Integer.parseInt(lowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId));


                tvTotalPieceQty.setVisibility(View.VISIBLE);

                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty);

//            if (sysLuomId.equals(uomId)) {
//
//                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " +lowerQty);
//            } else {

                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + lowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


//            }

            } else {
                tvTotalPieceQty.setVisibility(View.GONE);
            }
            totalCount1 = totalQty + totalQtyLower;

            if (totalCount1 > 0) {
                tvTotalCount.setVisibility(View.VISIBLE);
                tvTotalCount.setText(getString(R.string.Total_Qty) + String.valueOf(totalCount1));
            } else {
                tvTotalCount.setVisibility(View.GONE);
            }
            updateTotal();

            Log.d("etHigherUom", String.valueOf(etCaseQty.getText()));
            Log.d("etLowerUom", String.valueOf(etPieceQty.getText()));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

//    private void initItemsRecylerView(int totalQty) {
//        int hQty,lQty;
//        if(etCaseQty.getText().toString().equals("")){
//            hQty=0;
//        }
//        else {
//            hQty = Integer.parseInt(etCaseQty.getText().toString());
//        }
//        if(etPieceQty.getText().toString().equals("") ){
//            lQty=0;
//        }
//        else {
//            lQty=Integer.parseInt(etPieceQty.getText().toString());
//        }
//        if(hQty>0 ||lQty>0){
//            qtyAddedStatus="Y";
//            iv_un_checked.setEnabled(true);
//            iv_un_checked.setAlpha(1.0f);
//
//        }
//        else {
//            qtyAddedStatus="N";
//            iv_un_checked.setEnabled(false);
//            iv_un_checked.setAlpha(0.5f);
//            TempSerialSalesTableAdapter.deleteDetail();
//        }
////        rvItems= findViewById(R.id.rv_items);
////        setCustomerLayoutManager();
////        deliveryEditAdapter = new SalesBatchAdapter(this, batch_list,weighingItem,isPage,qtyAddedStatus,totalQty);
////        rvItems.setAdapter(deliveryEditAdapter);
//        rvItems= findViewById(R.id.rv_items);
////        setCustomerLayoutManager();
//
//        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
//        rvItems.setLayoutManager(layoutManager);
//        serial_batch_Adapter = new RRInvoiceDetailSerialAdapter(this, serial_batch_List,"",isPage,qtyAddedStatus,totalQty,totalCount1);
//        rvItems.setAdapter(serial_batch_Adapter);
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
    private void getRequestHeaderDataPagination(int count,String type) {
        try {
            if (type.equals("normal")) {
                serial_batch_List.clear();
            }
            ArrayList<BatchArrayList> model;
            model = RRTempInvoiceBatchTableAdapter.getBatchDataPagination(itemId, count, invoicenumber, transtype);
            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchQty(model.get(i).getBatchQty());
                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId));
                data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId));
                data.setBatch_Uom(model.get(i).getBatch_Uom());
                data.setDelQty(model.get(i).getDelQty());
                data.setSlbSalId(model.get(i).getSlbSalId());
                data.setSalId(model.get(i).getSalId());
                data.setInvoiceNumber(model.get(i).getInvoiceNumber());
                data.setItemId(itemId);
                data.setIsChecked(model.get(i).getIsChecked());
                data.setTransType(model.get(i).getTransType());

                serial_batch_List.add(data); //saving data into arraylist
            }
            serial_batch_Adapter.notifyDataSetChanged();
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
            int balanceqty = 0;
//            ArrayList<BatchArrayListInvoice> list = new ArrayList<>();
//            for (int i = 0; i < batch_list.size(); i++) {
//                BatchArrayListInvoice model1 = batch_list.get(i);
//                if (model1.getChecked().equals("Y")) {
//                    list.add(model1);
//                }
//            }
//            Integer totalAdj = batch_list.size() - list.size();

            int adj = TempSerialReturnTableAdapter.getCountNew(itemId);
            Integer totalFinal = (totalCount1) - adj;

            Integer totalAdj = adj;
            balanceqty = totalCount1 - adj;
            tvBalaceQtyToAdd.setText(getResources().getString(R.string.balnce_qty_to_added) + " " + String.valueOf(balanceqty));

//            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemId));
//            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
//            //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
//            uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
//            if (sysHuomId.equals(uomId)) {
//                higheruomqty = adj;
//                HigherUOMname = uomName;
//                HigherUOMnameid = uomId;
//
//                hloweruomqty = 0;
//                LowerUOMname = "";
//                LowerUOMnameid = "";
//
//                if (higheruomqty > 0) {
//                    tvHDelUom.setVisibility(View.VISIBLE);
//                    tvHigherDelQty.setVisibility(View.VISIBLE);
//                    tvHDelUom.setText(HigherUOMname + " : ");
//                    tvHigherDelQty.setText(String.valueOf(higheruomqty));
//                    tvHDelUom.setVisibility(View.VISIBLE);
//                    tvHigherDelQty.setVisibility(View.VISIBLE);
//                } else {
//                    tvHDelUom.setVisibility(View.GONE);
//                    tvHigherDelQty.setVisibility(View.GONE);
//                }
//
//                if (hloweruomqty > 0) {
//                    tvLDelUom.setVisibility(View.VISIBLE);
//                    tvLDelUomVal.setVisibility(View.VISIBLE);
//                    tvLDelUom.setText(LowerUOMname + " : ");
//                    tvLDelUomVal.setText(String.valueOf(hloweruomqty));
//                } else {
//                    tvLDelUom.setVisibility(View.GONE);
//                    tvLDelUomVal.setVisibility(View.GONE);
//                }
//
//            } else {
//
//                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalAdj));
//                higheruomqty = Integer.parseInt(returnArrayH[1]);
//                HigherUOMnameid = returnArrayH[0];
//                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);
//
//                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//                hloweruomqty = Integer.parseInt(returnArrayL[1]);
//                LowerUOMnameid = returnArrayL[0];
//                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);
////                if (hloweruomqty > 0) {
////                    tvHDelUom.setVisibility(View.VISIBLE);
////                    tvHDelUom.setText(HigherUOMname + ":" + higheruomqty + " " + LowerUOMname + ":" + hloweruomqty);
////                } else {
////                    tvHDelUom.setVisibility(View.VISIBLE);
////                    tvHDelUom.setText(HigherUOMname + ":" + higheruomqty);
////                }
//                String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(totalAdj));
//                higheruomqtyAdj = Integer.parseInt(returnArrayHAdj[1]);
//                HigherUOMnameAdj = returnArrayHAdj[3];
//                HigherUOMnameidAdj = returnArrayHAdj[0];
//
//                String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
//                hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
//                LowerUOMnameAdj = returnArrayLAdj[3];
//                LowerUOMnameidAdj = returnArrayLAdj[0];
//
//
//                if (higheruomqty > 0) {
//                    tvHDelUom.setVisibility(View.VISIBLE);
//                    tvHigherDelQty.setVisibility(View.VISIBLE);
//                    tvHDelUom.setText(HigherUOMname + " : ");
//                    tvHigherDelQty.setText(String.valueOf(higheruomqty));
//                    tvHDelUom.setVisibility(View.VISIBLE);
//                    tvHigherDelQty.setVisibility(View.VISIBLE);
//                } else {
//                    tvHDelUom.setVisibility(View.GONE);
//                    tvHigherDelQty.setVisibility(View.GONE);
//                }
//
//                if (hloweruomqty > 0) {
//                    tvLDelUom.setVisibility(View.VISIBLE);
//                    tvLDelUomVal.setVisibility(View.VISIBLE);
//                    tvLDelUom.setText(LowerUOMname + " : ");
//                    tvLDelUomVal.setText(String.valueOf(hloweruomqty));
//                } else {
//                    tvLDelUom.setVisibility(View.GONE);
//                    tvLDelUomVal.setVisibility(View.GONE);
//                }
//            }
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

    }

    private void setHigherUomSpinner() {
        spHUomList.clear();
        spHUomList.addAll(uomList);
        int pos = -1;
        for (int i = 0; i < uomList.size(); i++) {
            if (sysHuomId.equals(uomList.get(i).getUomID())) {
                pos = i;
            }
        }
        spHUomAdapter = new SpinnerAdapterUOM(this, spHUomList);
        spHigherUom.setAdapter(spHUomAdapter);
        if (pos != -1) {
            spHigherUom.setSelection(pos);
        }
        //lowerUom
        int pos1 = getLUomList();
        if (spLUomList.size() == 0) {

            etPieceQty.setText("");
            disableView(rlLowerUom);
        } else {
            enableView(rlLowerUom);
        }
        spLUomAdapter = new SpinnerAdapterUOM(getApplicationContext(), spLUomList);
        spLowerUom.setAdapter(spLUomAdapter);
        if (pos1 != -1) {
            spLowerUom.setSelection(pos1);
        }


    }

    private void listeners() {
        try {
            rlBack.setOnClickListener(v -> {
                finish();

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
                                    // Update Checked to "Y"
                                    Checked = "Y";

                                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.selected));
                                    ArrayList<BatchArrayList> model = RRTempInvoiceBatchTableAdapter.getAllBatchData(itemId, invoicenumber, "S", customerId, transtype);
//                                TempReturnRequestSerialAdjustTableAdapter.insertAllSerailDataChecked(model);
                                    TempSerialReturnTableAdapter.insertAllSerialDataUpdatedNew(model, Checked);
                                    getRequestHeaderDataPagination(1, "normal");

//                                requestSerialAdapter.notifyDataSetChanged();
                                    checkedCount();
                                    updateTotal();
                                } finally {
                                    // Hide ProgressBar after execution
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                }
                            }, 500); // Optional delay
                        } else {
                            if (!(isFinishing()) && !progressBar.isShowing()) {
                                progressBar.setCancelable(false);
                                progressBar.show();
                            }
                            new Handler().postDelayed(() -> {
                                try {
                                    Checked = "N";
                                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
//                                TempReturnRequestSerialAdjustTableAdapter.deleteDetail();
//                                for (int i = 0; i < batch_list.size(); i++) {
//                                    BatchArrayList model1 = batch_list.get(i);
//                                    model1.setChecked("N");
//                                }
                                    ArrayList<BatchArrayList> model = RRTempInvoiceBatchTableAdapter.getAllBatchData(itemId, invoicenumber, "S", customerId, transtype);
//                                TempReturnRequestSerialAdjustTableAdapter.insertAllSerailDataChecked(model);
                                    TempSerialReturnTableAdapter.insertAllSerialDataUpdatedNew(model, Checked);
//                                TempSerialReturnTableAdapter.deleteDetaildataserial(itemId,serial_batch_List.get(pos).getBatch_Code());

                                    getRequestHeaderDataPagination(1, "normal");
//                                requestSerialAdapter.notifyDataSetChanged();
                                    checkedCount();
                                    updateTotal();
                                } finally {
                                    // Hide ProgressBar after execution
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                }
                            }, 500); // Optional delay


                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        }

                    } catch (Exception e) {
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                    }
                }
            });
//        rlHigherPlusIv.setOnClickListener(v -> {
//            etCaseQty.clearFocus();
//            if (etCaseQty.getText().length() > 0) {
//                int val = Integer.parseInt(etCaseQty.getText().toString());
//                if (etPieceQty.getText().length() > 0) {
//                    int pieceVal = Integer.parseInt(etPieceQty.getText().toString());
//                    int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
//                    if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= vsPieceVal)) {
//                        val = val + 1;
//                        sysHqty=String.valueOf(val);
//                        etCaseQty.setText(String.valueOf(val));
//
//
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                                getResources().getString(R.string.ok), "", "", "");
//                    }
//                } else {
//                    if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
//                        val = val + 1;
//                        sysHqty=String.valueOf(val);
//                        etCaseQty.setText(String.valueOf(val));
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                                getResources().getString(R.string.ok), "", "", "");
//                    }
//                }
//                priceCalculation();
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
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                                getResources().getString(R.string.ok), "", "", "");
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
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                                getResources().getString(R.string.ok), "", "", "");
//                        etCaseQty.setText("");
//                        sysHqty="0";
//                    }
//                }
//                priceCalculation();
//            }
//            updateTotalPieces(etCaseQty.getText().toString(),etPieceQty.getText().toString());
//
//        });
            rlHigherPlusIv.setOnClickListener(v -> {
                etCaseQty.clearFocus();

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
                    updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());
                } else {
                    showAlertDialog(
                            getResources().getString(R.string.alert),
                            getResources().getString(R.string.Entered_qty_is_greater_van),
                            getResources().getString(R.string.ok),
                            "", "", ""
                    );
                }
            });
            rlHigherMinusIv.setOnClickListener(v -> {
                etCaseQty.clearFocus();
                if (etCaseQty.getText().length() > 0) {
                    int val = Integer.parseInt(etCaseQty.getText().toString());
                    if (val > 0) {
                        val = val - 1;
                        if (val == 0) {
                            sysHqty = "0";
                            etCaseQty.setText("");
                        } else {
                            sysHqty = String.valueOf(val);
                            etCaseQty.setText(String.valueOf(val));
                        }
                    }
                    priceCalculation();
                } else {
                    sysHqty = "0";
                    etCaseQty.setText("");
                    priceCalculation();
                }
                updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());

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
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                                getResources().getString(R.string.ok), "", "", "");
//                    }
//                } else {
//                    if ((Integer.parseInt(String.valueOf(val)) < Integer.parseInt(totalPiece))) {
//                        val = val + 1;
//                        sysLqty=String.valueOf(val);
//                        etPieceQty.setText(String.valueOf(val));
//
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                                getResources().getString(R.string.ok), "", "", "");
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
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                                getResources().getString(R.string.ok), "", "", "");
//                    }
//                }
//                else {
//                    sysLqty="1";
//                    etPieceQty.setText(String.valueOf(1));
//                    int newPieceVal = Integer.parseInt(etPieceQty.getText().toString());
//                    if (((Integer.parseInt(String.valueOf(newPieceVal)) * Integer.parseInt(lowerUpc)) <= Integer.parseInt(totalPiece))) {
//
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                                getResources().getString(R.string.ok), "", "", "");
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

                priceCalculation();
                updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());
            });
            rlLowerMinusIv.setOnClickListener(v -> {
                etPieceQty.clearFocus();
                if (etPieceQty.getText().length() > 0) {
                    int val = Integer.parseInt(etPieceQty.getText().toString());
                    if (val > 0) {
                        val = val - 1;
                        if (val == 0) {
                            sysLqty = "0";
                            etPieceQty.setText("");
                        } else {
                            sysLqty = String.valueOf(val);
                            etPieceQty.setText(String.valueOf(val));
                        }
                    }
                    priceCalculation();
                } else {
                    sysLqty = "0";
                    etPieceQty.setText("");
                    priceCalculation();
                }
                updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());

            });

            etCaseQty.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
                    if (etCaseQty.getText().length() > 0) {
                        if (etPieceQty.getText().length() > 0) {
                            int pieceVal = Integer.parseInt(etPieceQty.getText().toString());
                            int caseValVs = Integer.parseInt(totalPiece) - pieceVal * (Integer.parseInt(lowerUpc));
                            if (((Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc)) <= caseValVs)) {

                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                        getResources().getString(R.string.ok), "", "", "");
                                //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                etCaseQty.setText("");
                            }


                        } else if (((Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {

                        } else if (((Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc)) > Integer.parseInt(totalPiece))) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    getResources().getString(R.string.ok), "", "", "");
                            etCaseQty.setText("");
                        } else {

                        }
                    }
                    priceCalculation();
                    updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());
//                updateTotal();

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
                    if (etPieceQty.getText().length() > 0) {

                        if (etCaseQty.getText().length() > 0) {
                            int VsPieceVal = Integer.parseInt(totalPiece) - (Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc));
                            if (((Integer.parseInt(etPieceQty.getText().toString()) * Integer.parseInt(lowerUpc)) <= VsPieceVal)) {

                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                        getResources().getString(R.string.ok), "", "", "");
                                etPieceQty.setText("");
                            }
                        } else if ((((Integer.parseInt(etPieceQty.getText().toString())) * Integer.parseInt(lowerUpc)) < Integer.parseInt(totalPiece))) {

                        } else if ((Integer.parseInt(etPieceQty.getText().toString()) * Integer.parseInt(lowerUpc)) > Integer.parseInt(totalPiece)) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    getResources().getString(R.string.ok), "", "", "");
                            etPieceQty.setText("");

                        } else {

                        }
                    }
                    priceCalculation();
                    updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());
//                updateTotal();

                }
                // }
            });

            btnConfirm.setOnClickListener(v -> {
                int itmIdM = TempRestrictedReturnTableAdapter.IsItemExits(itemId, invoicenumber, isPage, "S");


                if (itmIdM == 0) {
//            try {
                    if (!(isFinishing()) && !progressBar.isShowing()) {
                        progressBar.setCancelable(false);
                        progressBar.show();
                    }
//                    if (totalReqQty == totalPicQty) {
                    if (getTotalCount()) {
                        batch_list.clear();
                        batch_list = TempSerialReturnTableAdapter.getAllBatchDataNEW(itemId, invoicenumber);
//
//                    temp_list.clear();
//                    temp_list=RRTempInvoiceBatchTableAdapter.getAllBatchData(itemId,invoicenumber,"S",customerId);
                        Checked = "N";
                        RRTempInvoiceBatchTableAdapter.UpdateCheckedStatus(itemId, Checked, invoicenumber, transtype);
                        for (int i = 0; i < batch_list.size(); i++) {
                            RRTempInvoiceBatchTableAdapter.updateSerialChecked(batch_list.get(i).getChecked(), batch_list.get(i).getBatchQty(), batch_list.get(i).getItemId(), batch_list.get(i).getBatch_Code(), invoicenumber, transtype);
                        }
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        TempSerialReturnTableAdapter.deleteDetail();
                        ArrayList<BatchArrayList> model1 = RRTempInvoiceBatchTableAdapter.getAllBatchDataNewUncheckedData(itemId, dspId, "S", invoicenumber, transtype);

                        if (transtype.equals("SL")) {

                            for (int i = 0; i < model1.size(); i++) {
                                String invnum = invoicenumber;
//                            if (isPage.equals("GR")) {
//                                invnum = invnum.replace("INV", "GCR");
//                            } else {
//                                invnum = invnum.replace("INV", "BCR");
//                            }
                                BatchArrayListInvoice list = new BatchArrayListInvoice();
                                list.setBatch_Date(model1.get(i).getBatch_Date());
                                list.setBatch_Code(model1.get(i).getBatch_Code());
                                list.setBatch_Uom(model1.get(i).getBatch_Uom());
                                if (model1.get(i).getChecked().equals("Y")) {
                                    list.setBatchQty("1");
                                } else {
                                    list.setBatchQty("0");
                                }
                                list.setItemId(itemId);
                                list.setCusID(customerId);
                                list.setRequestNumber(model1.get(i).getInvoiceNumber());
                                list.setRetType("RE");
                                list.setSalesNumber(invoicenumber);
                                list.setPageRetType(isPage);
                                list.setDelQty("0");
                                list.setSlbSalId(model1.get(i).getSlbSalId());
                                list.setSalId(model1.get(i).getSalId());
                                list.setInvoiceNumber(model1.get(i).getInvoiceNumber());
                                list.setSpec("S");
                                list.setChecked(model1.get(i).getChecked());
                                list.setReqId("");
                                list.setWeighingItem("N");
                                if (!model1.get(i).getBatchQty().equals("0"))
                                    TempRestrictedReturnBatchTableAdapter.insertRestrictedReturnAllBatchDatas(list);
                            }
                        } else {
                            if (TempBuyBackReturnBatchTableAdapter.getAllBatchData(itemId, invoicenumber, "S", isPage).size() <= 0) {
                                for (int i = 0; i < model1.size(); i++) {
                                    String invNumber = SalesTransactionHeaderTableAdapter.getInvoiceNumber();
                                    if (isPage.equals("GR")) {
                                        invNumber = invNumber.replace("INV", "GCR");
                                    } else {
                                        invNumber = invNumber.replace("INV", "BCR");
                                    }
                                    BatchArrayListInvoice list = new BatchArrayListInvoice();
                                    list.setBatch_Date(model1.get(i).getBatch_Date());
                                    list.setBatch_Code(model1.get(i).getBatch_Code());
                                    list.setBatch_Uom(model1.get(i).getBatchUomId());
                                    if (model1.get(i).getChecked().equals("Y")) {
                                        list.setBatchQty("1");
                                    } else {
                                        list.setBatchQty("0");
                                    }
                                    list.setDelQty("0");
                                    list.setSlbSalId(model1.get(i).getSlbSalId());
                                    list.setSalId(model1.get(i).getSalId());
                                    list.setInvoiceNumber(model1.get(i).getInvoiceNumber());
                                    list.setSpec("S");
                                    list.setChecked(model1.get(i).getChecked());
                                    list.setReqId("");
                                    list.setItemId(itemId);
                                    list.setCusID(customerId);
                                    list.setRequestNumber(invoicenumber);
                                    list.setRetType("BBF" + isPage);
                                    list.setSalesNumber(invNumber);
                                    list.setPageRetType(isPage);
                                    list.setPrn_trn_id(model1.get(i).getSlbSalId() + "0" + model1.get(i).getPrmId());
                                    TempBuyBackReturnBatchTableAdapter.insertRestrictedReturnAllBatchDatas(list);
                                }
                            } else {
                                for (int i = 0; i < model1.size(); i++) {
                                    TempBuyBackReturnBatchTableAdapter.updateIsChecked(model1.get(i).getChecked(), invoicenumber, itemId, model1.get(i).getBatch_Code(), "S", isPage);
                                }
                            }

                        }
                        Intent intent = new Intent();
                        intent.putExtra("AdjHuom", HigherUOMnameidAdj);
                        intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
                        intent.putExtra("AdjLuom", LowerUOMnameidAdj);
                        intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
                        intent.putExtra("index", String.valueOf(Index));
                        intent.putExtra("PrdId", itemId);
                        intent.putExtra("reasonId", reasonId);
                        intent.putExtra("payment_type", "");
                        intent.putExtra("customer_id", customerId);
                        intent.putExtra("ItemName", itemName);
//                        if (Integer.parseInt(sysHqty) <= 0 && Integer.parseInt(sysLqty) > 0) {
                            intent.putExtra("higherReturnPrice", higherprice);
                            intent.putExtra("lowerReturnPrice", lowerprice);
                            intent.putExtra("reqHuomUPC", hUomUpc);
                            intent.putExtra("reqLuomUpc", lUomUpc);
                            intent.putExtra("Huom", sysHuomId);
                        String hqty = etCaseQty.getText().toString().trim();
                        String lqty = etPieceQty.getText().toString().trim();
                            intent.putExtra("HuomVal", hqty);
                            intent.putExtra("Luom", sysLuomId);
                            intent.putExtra("LuomVal", lqty);
                            intent.putExtra("DelHUomName", vanStockHuom);
                            intent.putExtra("DelLUomName", vanStockLuom);
//                        } else if (Integer.parseInt(sysHqty) > 0 && Integer.parseInt(sysLqty) > 0) {
//                            intent.putExtra("higherReturnPrice", higherprice);
//                            intent.putExtra("lowerReturnPrice", lowerprice);
//                            intent.putExtra("reqHuomUPC", hUomUpc);
//                            intent.putExtra("reqLuomUpc", lUomUpc);
//                            intent.putExtra("Huom", HigherUOMnameid);
//                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                            intent.putExtra("Luom", LowerUOMnameid);
//                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
//                            intent.putExtra("DelHUomName", HigherUOMname);
//                            intent.putExtra("DelLUomName", LowerUOMname);
//                        } else if (Integer.parseInt(sysHqty) > 0 && Integer.parseInt(sysLqty) <= 0) {
//                            intent.putExtra("higherReturnPrice", higherprice);
//                            intent.putExtra("lowerReturnPrice", lowerprice);
//                            intent.putExtra("reqHuomUPC", hUomUpc);
//                            intent.putExtra("reqLuomUpc", "0");
//                            intent.putExtra("Huom", HigherUOMnameid);
//                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                            intent.putExtra("Luom", "0");
//                            intent.putExtra("LuomVal", String.valueOf(0));
//                            intent.putExtra("DelHUomName", HigherUOMname);
//                            intent.putExtra("DelLUomName", "");
//                        }

                        intent.putExtra("delNumber", invoicenumber);
                        intent.putExtra("reasonName", "");
                        intent.putExtra("spec", "S");
                        intent.putExtra("prmId", "");
                        intent.putExtra("Disc", "");
                        intent.putExtra("delNoteId", "");
                        intent.putExtra("caseElgQty", vanStockHqty);
                        intent.putExtra("pieceElgQty", vanStockLqty);
//                    if (imagePath != null && !imagePath.isEmpty()) {
//                        intent.putExtra("receiptImage", getImageByteArray(imagePath));
//                    }
                        setResult(RESULT_OK, intent);
                        finish();
//                        if (imageAsBase64.isEmpty()) {
//                            byte[] byteArrayReceipt = null;
//                            intent.putExtra("receiptImage", byteArrayReceipt);
//                        } else {
//                            byte[] byteArrayReceipt = Base64.decode(imageAsBase64, Base64.DEFAULT);
//                        }
//                        } else {
//                            finish();
//                        }
                    } else {
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Total_serial_qty_must_be_equal_to_total_qty), getResources().getString(R.string.ok), "", "", "");
                    }
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Already_add_this_item), getResources().getString(R.string.ok), "", "alert", "");
                }
//                } catch (Exception e) {
//                showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
//            }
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

                            getRequestHeaderDataPagination(i, "scroll");

                        }
                    }


                }

                public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                    super.onScrollStateChanged(recyclerView, newState);
                    switch (newState) {
                        case RecyclerView.SCROLL_STATE_IDLE:
                            //The RecyclerView is not scrolling
                            btnConfirm.setAlpha(1.0f);
                            btnConfirm.setEnabled(true);

                            break;
                        case RecyclerView.SCROLL_STATE_DRAGGING:
                            //Scrolling now
                            btnConfirm.setAlpha(0.5f);
                            btnConfirm.setEnabled(false);

                            break;
                        case RecyclerView.SCROLL_STATE_SETTLING:
                            //Scroll Settling
                            btnConfirm.setAlpha(0.5f);
                            btnConfirm.setEnabled(false);

                            break;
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
            for (int i = 0; i < serial_batch_List.size(); i++) {
                totalQty = totalQty + Integer.parseInt(serial_batch_List.get(i).getLiQty());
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
        temp_list.clear();
        try {
            temp_list = TempSerialReturnTableAdapter.getAllBatchDataNEW(itemId, invoicenumber);
            for (int i = 0; i < temp_list.size(); i++) {
                if (temp_list.get(i).getChecked().equals("Y")) {
                    totalQty = totalQty + 1;
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        if (totalQty == totalCount1) {
            return true;
        } else {
            return false;
        }

    }

    private void saveData() {
        try {
            ArrayList<PriceChangeDataModel> model = new ArrayList<>();
            for (int i = 0; i < 2; i++) {
                String uom = "";
                if (i == 0) {

                    PriceChangeDataModel data = new PriceChangeDataModel();
                    data.setItemId(itemId);
                    data.setSpclPrice(tvHSellingPrice.getText().toString());
                    if (spLUomList.size() > 0) {
                        uom = spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID();
                        data.setUomId(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
                        data.setUomName(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomName());
                        data.setUomUpc(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc());
                        data.setReturnPrice(spHUomList.get(spHigherUom.getSelectedItemPosition()).getReturnPrice());
                        if (etHigherPrice.getText().length() > 0) {
                            data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                        } else {
                            data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(tvHSellingPrice.getText().toString())));
                        }
                    } else {
                        uom = sysHuomId;
                        data.setUomId(sysHuomId);
                        data.setUomName(sysHuomName);
                        data.setUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId));
                        data.setReturnPrice("");
                        data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(RouteItemsSelUOMTableAdapter.getSellingPrice(itemId, sysHuomId))));
                    }
                    String priceChangeFlag = CustomerTableAdapter.getPriceChangeFlag(customerId);
                    if (priceChangeFlag.equals("Y")) {
                        data.setIsApproved("N");
                    } else {
                        data.setIsApproved("Y");
                    }
                    if (spLUomList.size() > 0) {
                        if (etHigherPrice.getText().length() == 0) {
                            data.setIsChanged("N");
                        } else if (Double.parseDouble(tvHSellingPrice.getText().toString()) == Double.parseDouble(etHigherPrice.getText().toString())) {
                            data.setIsChanged("N");
                        } else {
                            int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(itemId);
                            if (itemExist > 0) {
                                if (sysHuomId.equals(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID())) {
                                    TemporarySalesRequestTableAdapter.updateHigherPrice(itemId, spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                                }
                            }
                            data.setIsChanged("Y");
                        }
                    } else {
                        data.setIsChanged("N");
                    }
                    model.add(data);
                } else if (i == 1) {

                    PriceChangeDataModel data = new PriceChangeDataModel();
                    data.setItemId(itemId);

                    data.setSpclPrice(tvLSellingPrice.getText().toString());

                    if (spLUomList.size() > 0) {
                        if (uom.equals(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID())) {
                            break;
                        } else {
                            data.setUomId(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID());
                            data.setUomName(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomName());
                            data.setUomUpc(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUpc());
                            data.setReturnPrice(spLUomList.get(spLowerUom.getSelectedItemPosition()).getReturnPrice());
                            if (etLowerPrice.getText().length() > 0) {
                                data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etLowerPrice.getText().toString())));
                            } else {
                                data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(tvLSellingPrice.getText().toString())));
                            }
                        }
                    } else {
                        if (uom.equals(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID())) {
                            break;
                        } else {
                            data.setUomId(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
                            data.setUomName(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomName());
                            data.setUomUpc(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc());
                            data.setReturnPrice(spHUomList.get(spHigherUom.getSelectedItemPosition()).getReturnPrice());
                            if (etHigherPrice.getText().length() > 0) {
                                data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                            } else {
                                data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(tvLSellingPrice.getText().toString())));
                            }
                        }
                    }

                    String priceChangeFlag = CustomerTableAdapter.getPriceChangeFlag(customerId);
                    if (priceChangeFlag.equals("Y")) {
                        data.setIsApproved("N");
                    } else {
                        data.setIsApproved("Y");
                    }
                    if (spLUomList.size() > 0) {
                        if (etLowerPrice.getText().length() == 0) {
                            data.setIsChanged("N");
                        } else if (Double.parseDouble(tvLSellingPrice.getText().toString()) == Double.parseDouble(etLowerPrice.getText().toString())) {
                            data.setIsChanged("N");
                        } else {
                            int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(itemId);
                            if (itemExist > 0) {
                                if (sysLuomId.equals(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID())) {
                                    TemporarySalesRequestTableAdapter.updateHigherPrice(itemId, spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etLowerPrice.getText().toString())));
                                }
                            }
                            data.setIsChanged("Y");
                        }
                    } else {
                        if (etHigherPrice.getText().length() == 0) {
                            data.setIsChanged("N");
                        } else if (Double.parseDouble(tvHSellingPrice.getText().toString()) == Double.parseDouble(etHigherPrice.getText().toString())) {
                            data.setIsChanged("N");
                        } else {
                            int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(itemId);
                            if (itemExist > 0) {
                                if (sysLuomId.equals(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID())) {
                                    TemporarySalesRequestTableAdapter.updateHigherPrice(itemId, spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                                }

                            }
                            data.setIsChanged("Y");
                        }
                    }
                    model.add(data);
                }
            }
            if (model.size() > 0) {
                PriceChangeTempTableAdapter.insertPriceChange(model);
            }
            Intent intent = new Intent();

            if (spLUomList.size() > 0) {
                intent.putExtra("Luom", spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID());
                intent.putExtra("Huom", spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
                if (etCaseQty.getText().toString().equals("")) {
                    intent.putExtra("HuomVal", "0");
                } else {
                    intent.putExtra("HuomVal", etCaseQty.getText().toString());
                }
                if (etPieceQty.getText().toString().equals("")) {
                    intent.putExtra("LuomVal", "0");
                } else {
                    intent.putExtra("LuomVal", etPieceQty.getText().toString());
                }
            } else {
                intent.putExtra("Luom", spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
                intent.putExtra("LuomVal", etCaseQty.getText().toString());
                intent.putExtra("Huom", sysHuomId);
                intent.putExtra("HuomVal", "0");
            }
            intent.putExtra("Index", String.valueOf(Index));
            intent.putExtra("PrdId", itemId);
            setResult(RESULT_OK, intent);
            finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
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
            double lineTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(caseQty) * hPrice) +
                    (Double.parseDouble(pieceQty) * lPrice)) + "");

            subTotal = subTotal + lineTotal;

            tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
        try {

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
        for (int i = 0; i < serial_batch_List.size(); i++) {
            if (!((serial_batch_List.get(i).getAdjQty().equals("0.000")) || (serial_batch_List.get(i).getAdjQty().equals("0")))) {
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
        String[] returnArray = {"0", "0", "0", "0","0"};
        try {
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
    public void SelectionChanged(int pos, int val) {
        try {
            if (val == -1) {

                serial_batch_List.get(pos).setIsChecked("N");
                TempSerialReturnTableAdapter.deleteDetaildataserial(itemId, serial_batch_List.get(pos).getBatch_Code());

            } else {
                serial_batch_List.get(pos).setIsChecked("Y");
                TempSerialReturnTableAdapter.insertAllSerailData(serial_batch_List.get(pos));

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




    @Override
    public void SerialData() {

    }


    private void checkedCount() {
        try {

            ArrayList<BatchArrayList> model;


            model = RRTempInvoiceBatchTableAdapter.getAllBatchData(itemId, invoicenumber, "S", customerId, transtype);


            int Count = (model.size());
            int CheckCount = TempSerialReturnTableAdapter.getCountNew(itemId);

            if (Count == CheckCount) {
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

    @Override
    protected void onDestroy() {
        if (progressBar != null && progressBar.isShowing()) {
            progressBar.dismiss();
        }
        super.onDestroy();
    }
}