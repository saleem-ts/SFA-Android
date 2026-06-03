package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesserial;

import android.annotation.TargetApi;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.Print;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.iwlastthirty.IWLastThirtyHeaderActivity;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.iwlastthirty.ItemWiseItemDetailInvoiceActivity;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.salesheaderlasttthirty.SalesInvoiceLastThirtyActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.ItemDetailActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesSerialAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesSerialList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesSerialTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.serialListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.loadindetails.StockSerialTableAdapter;
import com.product.sfa.inventory.loadin.serial.SerialBatchAdapter;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;
import com.product.sfa.inventory.vanstock.VanStockActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.ItemPricing.PriceChangeDataModel;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.promotion.PromotionListItemActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.print.Rp4Printer;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialSalesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporarySalesRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class SalesSerialActivity extends AppCompact implements BatchTotal, serialListener,CustomAlertDialogOld.OnAlertButtonClickListeners{
    ImageView ivBack;
    RelativeLayout rlBack,rlLowerUom,rlHigherUom;
    TextView tvActivityTitle,tvSpec, tvNoData,tvItemCode,tvItemName,tvVanStockHuomName,tvVanStockLuomName,tvVanStockHuomQty,tvVanStockLUomQty, tvTotalPc,tvMinVal,tvMaxVal,tvHSellingPrice;
    TextView tvHUomPriceRange,tvTotalAmount,tvSelHiCs,etHigherPrice,etCaseQty,tvLSellingPrice,tvLUomPriceRange,tvSelHiPc,etLowerPrice,etPieceQty,tvPriceUpdateRange;
    TextView tvMustSell,tvPromo;
    View albView;
    CardView cvCase,cvPiece,cvPromoDetail,cvInsights;
    Button btnConfirm;
    ImageView ivMenu;
    String Checked  = "N",linetotal,cusData;
    String itemId,itemCode,itemName,Index,Type,sysHuomName,sysHuomId,sysHqty,sysLuom,sysLuomId,sysLqty,totalPiece,lowerUpc,higherUpc,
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
    ImageView rlLowerPlusIv,rlLowerMinusIv,ivImage;
    boolean hUomFlag = false,lUomFlag=false;
    LinearLayout liHigherPlusIv,liHigherMinusIv,liLowerPlusIv,liLowerMinusIv;
    double hPrice,lPrice;
    double csHuomHigherPercent=0.0,csHuomLowerPercent=0.0,csLuomHigherPercent=0.0,csLuomLowerPercent=0.0;
    TextView  tvTotalCaseQty ,
            tvTotalPieceQty ,
            tvTotalCount ;
    int totalCount1=0;
    private ArrayList<BatchArrayList> serial_batch_List = new ArrayList<>();
    private ArrayList<BatchArrayList> temp_list = new ArrayList<>();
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
    TextView tvHigherDelQty,tvHDelUom,tvLDelUom,tvLDelUomVal;
    RelativeLayout rlHeaader;
    private SalesSerialAdapter serial_batch_Adapter;
    //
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
            TemporarySalesRequestTableAdapter.init(this);
            CustomerTableAdapter.init(this);

            TempSerialSalesTableAdapter.init(this);

            setContentView(R.layout.activity_sales_serial);
            getIntentValues();
            cast();
            initValuesToViews();
            TempSerialSalesTableAdapter.deleteDetail();
            SalesBatchTableAdapter.resetRemainingSales(itemId, "S", "N", "SL");
            if (!(SalesBatchTableAdapter.getCount(itemId, "SL") > 0)) {
                ArrayList<BatchArrayList> list = StockBatchTableAdapter.getAllBatchDataAllForSerialdataSales(itemId, "S");
                SalesBatchTableAdapter.insertAllBatchData(list);
            }

            ArrayList<BatchArrayList> model1 = SalesBatchTableAdapter.getAllBatchDataNewcheckedData(itemId, "S", "SL");
            TempSerialSalesTableAdapter.insertAllBatchDataUpdated(model1);
            iv_un_checked.setEnabled(false);
            iv_un_checked.setAlpha(0.5f);
            Checked = "N";
            iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
            initItemsRecylerView(0);

            listeners();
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

            //getRequestHeaderData();
            rvItems.scrollToPosition(0);
            getRequestHeaderDataPagination(1, "normal");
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
//        getItemData();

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
            ivMenu = albView.findViewById(R.id.iv_menu);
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
            tvHSellingPrice = findViewById(R.id.tv_selling_price_value);
            tvHUomPriceRange = findViewById(R.id.price_range_lower_value);
            etHigherPrice = findViewById(R.id.update_price_value);
            etCaseQty = findViewById(R.id.et_qty);
            tvLSellingPrice = findViewById(R.id.tv_selling_price_pc_value);
            tvLUomPriceRange = findViewById(R.id.price_range_pc_lower_value);
            tvSelHiPc = findViewById(R.id.price_range_pc_higher_value);
            etLowerPrice = findViewById(R.id.update_pc_price_value);
            etPieceQty = findViewById(R.id.et_qty_pc);
            tvNoData = findViewById(R.id.tv_nodata);
            cvCase = findViewById(R.id.cv_spinner1);
            cvPiece = findViewById(R.id.cv_spinner2);
            tvPriceUpdateRange = findViewById(R.id.tv_price_update_range);
            spHigherUom = findViewById(R.id.sp_higher_uom);
            spLowerUom = findViewById(R.id.sp_lower_uom);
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
            rlHeaader = findViewById(R.id.layout9);
            cvPromoDetail = findViewById(R.id.cv_promo_details);
            cvInsights = findViewById(R.id.cv_insights);
            ivImage = findViewById(R.id.iv_item);
            tvMustSell = findViewById(R.id.tv_mustsell_serial_loadin_details_adapter);
            tvPromo = findViewById(R.id.tv_promo_serial_loadin_details_adapter);
            ivMenu.setVisibility(View.VISIBLE);
            progressBar = new ProgressBar(this);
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
            tvTotalPc.setText("(" + totEnteredPc + totalCount);
            etCaseQty.setText(sysHqty);
            etPieceQty.setText(sysLqty);
            hLimit = RouteItemsTableAdapter.getPrdHigherPercent(itemId);
            lLimit = RouteItemsTableAdapter.getPrdLowerPercent(itemId);
            Log.d("ethisseel", (String) tvHSellingPrice.getText());
            tvPriceUpdateRange.setText(getResources().getString(R.string.Price_Update_Range_min) + lLimit + "%" + getResources().getString(R.string.Max) + hLimit + "%");
            if (PriceChangeTempTableAdapter.IsUomExist(itemId, sysHuomId) > 0) {
                etHigherPrice.setText(PriceChangeTempTableAdapter.getNewPrice(itemId, sysHuomId));
            }
            // update price  -decimal restriction
            int priceDecimalCount = 0;
            String dCount = StartEndDayProcessSharedPref.getDecimalcount();
            if (dCount != null && !dCount.isEmpty()) {
                priceDecimalCount = Integer.parseInt(dCount);
            }
            if (priceDecimalCount > 0) {
                InputFilter[] filters = new InputFilter[]{new com.product.sfa.inventory.loadin.DecimalDigitsInputFilter(10, priceDecimalCount)};
                etHigherPrice.setFilters(filters);
                etLowerPrice.setFilters(filters);

            }

            if (PriceChangeTempTableAdapter.IsUomExist(itemId, sysLuomId) > 0) {
                etLowerPrice.setText(PriceChangeTempTableAdapter.getNewPrice(itemId, sysLuomId));
            }

            if (Type.equals("Y") || Type.equals("S")) {
                tvSpec.setVisibility(View.VISIBLE);
                rlHeaader.setVisibility(View.VISIBLE);

            } else {
                tvSpec.setVisibility(View.GONE);
                rlHeaader.setVisibility(View.GONE);

            }
            if (!item_image.equals("")) {
                Picasso.get().load(item_image).into(ivImage);
            } else {
                ivImage.setImageDrawable(getResources().getDrawable(R.drawable.image, null));

            }
            if (mustsell.equals("Y")) {
                tvMustSell.setVisibility(View.VISIBLE);
            } else {
                tvMustSell.setVisibility(View.GONE);
            }
            if (promo.equals("0")) {
                tvPromo.setVisibility(View.INVISIBLE);
            } else {
                tvPromo.setVisibility(View.VISIBLE);
            }


            uomList.clear();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(itemId, customerId, payType));
            setHigherUomSpinner();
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

            cusData = CustomerTableAdapter.getIsPriceChange(customerId);
            if (("Y").equals(cusData) || ("YorR").equals(cusData)) {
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

            initItemsRecylerView(totalCount1);
            Log.d("etHigherUom", String.valueOf(etCaseQty.getText()));
            Log.d("etLowerUom", String.valueOf(etPieceQty.getText()));
            if ((String.valueOf(etCaseQty.getText()).equals("0") || String.valueOf(etCaseQty.getText()).equals("")) && (String.valueOf(etPieceQty.getText()).equals("") || String.valueOf(etPieceQty.getText()).equals("0")))
                getRequestHeaderDataPagination(1, "normal");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initItemsRecylerView(int totalQty) {
        try {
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
                iv_un_checked.setEnabled(true);
                iv_un_checked.setAlpha(1.0f);

            } else {
                qtyAddedStatus = "N";
                iv_un_checked.setEnabled(false);
                iv_un_checked.setAlpha(0.5f);
                TempSerialSalesTableAdapter.deleteDetail();
            }
            rvItems = findViewById(R.id.rv_items);
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvItems.setLayoutManager(layoutManager);
            serial_batch_Adapter = new SalesSerialAdapter(this, serial_batch_List, "", isPage, qtyAddedStatus, totalQty, totalCount1);
            rvItems.setAdapter(serial_batch_Adapter);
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
    private void getRequestHeaderDataPagination(int count,String type) {
        try {
            if (type.equals("normal")) {
                serial_batch_List.clear();
            }

            ArrayList<BatchArrayList> modelNew = SalesBatchTableAdapter.getAllBatchDataPaginationSerialforSales(itemId, count);
            if (modelNew.size() > 0) {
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
//                    TempSerialSalesTableAdapter.insertAllBatchDataSales(itemId,modelNew.get(i).getBatch_Code(),modelNew.get(i).getDspSerialId(),modelNew.get(i).getLiQty(),modelNew.get(i).getChecked());
//                }
                    serial_batch_List.add(data);
                }
                serial_batch_Adapter.notifyDataSetChanged();
                updateTotal();
            }
//        else {
//            ArrayList<BatchArrayList> list = StockBatchTableAdapter.getAllBatchDataPaginationForSerialSales(itemId,"S",count);
//            for (int i = 0; i < list.size(); i++) {
//                BatchArrayList model = new BatchArrayList();
//                model.setBatch_Code(list.get(i).getBatch_Code());
//                model.setBatch_Date(list.get(i).getBatch_Date());
//                model.setChecked("N");
//                model.setSpec(list.get(i).getSpec());
//                model.setItemId(itemId);
//                model.setTransType("SL");
//                model.setDspSerialId(list.get(i).getDspSerialId());
//                model.setLiQty("0");
//
//                if (!list.get(i).getLiQty().equals("0"))
//                    serial_batch_List.add(model);
//            }
//            SalesBatchTableAdapter.insertAllBatchData(serial_batch_List);
//
//
//            serial_batch_Adapter.notifyDataSetChanged();
//        }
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        return flag;
    }


    @Override
    public void updateTotal() {
        try {
//            String uomName = "";
//            int adjTotal = 0;
//            ArrayList<BatchArrayList> list = new ArrayList<>();
////            for (int i = 0; i < serial_batch_List.size(); i++) {
////                BatchArrayList model1 = serial_batch_List.get(i);
////                if (model1.getChecked().equals("Y")) {
////                    list.add(model1);
////                }
////            }
////            Integer totalAdj = serial_batch_List.size() - list.size();
//            int hQty = 0, lQty = 0;
//
//            if (etCaseQty.getText().toString().equals("")) {
//                hQty = 1;
//                higheruomqty = 0;
//            }
//            if (etPieceQty.getText().toString().equals("")) {
//                lQty = 1;
//                hloweruomqty = 0;
//            }
//            int totalpc = Integer.parseInt(totalPiece);
//            int adj = TempSerialSalesTableAdapter.getCountNew(itemId);
//            Integer totalFinal = (totalpc) - adj;
//            Integer totalAdj = adj;
//            adjTotal = adj;
//
//            if (adj == totalpc) {
//
//                Checked = "Y";
//                iv_un_checked.setImageDrawable(getDrawable(R.drawable.selected));
//
//            } else {
//                Checked = "N";
//                iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
//
//            }
//
//            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemId));
//            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
////            upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, uomId);
//            uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
//            if (sysHuomId.equals(uomId)) {
//                //higheruomqty = list.size();
//                higheruomqty = adjTotal;
//                HigherUOMname = uomName;
//                HigherUOMnameid = uomId;
//
//                hloweruomqty = 0;
//                LowerUOMname = "";
//                LowerUOMnameid = "";
//
//                Adjhigheruomqty = adjTotal;
//                AdjHigherUOMname = uomName;
//                AdjHigherUOMnameId = uomId;
//
//                Adjhloweruomqty = 0;
//                AdjLowerUOMname = "";
//                AdjLowerUOMnameId = "";
//            } else {
//
//                //String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalAdj));
//                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalAdj));
//                higheruomqty = Integer.parseInt(returnArrayH[1]);
//                HigherUOMname = returnArrayH[3];
//                HigherUOMnameid = returnArrayH[0];
//                hUomUpc = returnArrayH[4];
//
//                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//                hloweruomqty = Integer.parseInt(returnArrayL[1]);
//                LowerUOMname = returnArrayL[3];
//                LowerUOMnameid = returnArrayL[0];
//                lUomUpc = returnArrayL[4];
////                if (hloweruomqty > 0) {
////                    tvHDelUom.setVisibility(View.VISIBLE);
////                    tvHDelUom.setText(HigherUOMname + ":" + higheruomqty + " " + LowerUOMname + ":" + hloweruomqty);
////                } else {
////                    tvHDelUom.setVisibility(View.VISIBLE);
////                    tvHDelUom.setText(HigherUOMname + ":" + higheruomqty);
////                }
//                //tvPcCount.setVisibility(View.GONE);
//                // String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(totalAdj));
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
//
//            if (higheruomqty == 0 || hQty == 1) {
//                tvHDelUom.setVisibility(View.GONE);
//                tvHigherDelQty.setVisibility(View.GONE);
//            } else {
//                tvHDelUom.setVisibility(View.VISIBLE);
//                tvHigherDelQty.setVisibility(View.VISIBLE);
//                tvHDelUom.setText(HigherUOMname + " : ");
//                tvHigherDelQty.setText(String.valueOf(higheruomqty));
//            }
//            if (hloweruomqty == 0 || lQty == 1) {
//                tvLDelUom.setVisibility(View.GONE);
//                tvLDelUomVal.setVisibility(View.GONE);
//            } else {
//                tvLDelUom.setVisibility(View.VISIBLE);
//                tvLDelUomVal.setVisibility(View.VISIBLE);
//                tvLDelUom.setText(LowerUOMname + " : ");
//                tvLDelUomVal.setText(String.valueOf(hloweruomqty));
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
        try {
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
//        lowerUom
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


                                    //SalesBatchTableAdapter.UpdateCheckedStatus(itemId,"S",Checked,"SL");
                                    ArrayList<BatchArrayList> model1 = SalesBatchTableAdapter.getAllBatchData(itemId, "S");
                                    TempSerialSalesTableAdapter.insertAllBatchDataUpdatednew(model1, Checked);
//                                for (int i = 0; i < serial_batch_List.size(); i++) {
//                                    BatchArrayList model = serial_batch_List.get(i);
//                                    model.setChecked("N");
//                                }
//                                serial_batch_List.forEach(model -> model.setChecked("Y"));
//                                serial_batch_Adapter.notifyDataSetChanged();

                                    getRequestHeaderDataPagination(1, "normal");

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


                        } else {
                            if (!(isFinishing()) && !progressBar.isShowing()) {
                                progressBar.setCancelable(false);
                                progressBar.show();
                            }
                            new Handler().postDelayed(() -> {
                                try {

                                    Checked = "N";
                                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));


                                    //SalesBatchTableAdapter.UpdateCheckedStatus(itemId,"S",Checked,"SL");
                                    ArrayList<BatchArrayList> model1 = SalesBatchTableAdapter.getAllBatchData(itemId, "S");
                                    TempSerialSalesTableAdapter.insertAllBatchDataUpdatednew(model1, Checked);
                                    //                               TempSerialSalesTableAdapter.deleteDetail();
//                                for (int i = 0; i < serial_batch_List.size(); i++) {
//                                    BatchArrayList model = serial_batch_List.get(i);
//                                    model.setChecked("Y");
//                                }
//                                serial_batch_List.forEach(model -> model.setChecked("N"));
//
//                                serial_batch_Adapter.notifyDataSetChanged();
                                    getRequestHeaderDataPagination(1, "normal");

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
            rlHigherPlusIv.setOnClickListener(v -> {
                etCaseQty.clearFocus();
                if (etCaseQty.getText().length() > 0) {
                    int val = Integer.parseInt(etCaseQty.getText().toString());
                    if (etPieceQty.getText().length() > 0) {
                        int pieceVal = Integer.parseInt(etPieceQty.getText().toString());
                        int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
                        if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= vsPieceVal)) {
                            val = val + 1;
                            sysHqty = String.valueOf(val);
                            etCaseQty.setText(String.valueOf(val));


                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    getResources().getString(R.string.ok), "", "", "");
                        }
                    } else {
                        if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
                            val = val + 1;
                            sysHqty = String.valueOf(val);
                            etCaseQty.setText(String.valueOf(val));
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    getResources().getString(R.string.ok), "", "", "");
                        }
                    }
                    priceCalculation();

                } else {
                    if (etPieceQty.getText().length() > 0) {
                        int pieceVal = Integer.parseInt(etPieceQty.getText().toString());
                        int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
                        if (((Integer.parseInt("1") * Integer.parseInt(higherUpc)) <= vsPieceVal)) {
                            sysHqty = "1";
                            etCaseQty.setText("1");


                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    getResources().getString(R.string.ok), "", "", "");
                        }
                    } else {
                        sysHqty = "1";
                        etCaseQty.setText("1");
                        int newVal = Integer.parseInt(etCaseQty.getText().toString());
                        if (((Integer.parseInt(String.valueOf(newVal)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {

                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    getResources().getString(R.string.ok), "", "", "");
                            etCaseQty.setText("");
                            sysHqty = "0";
                        }
                    }
                    priceCalculation();
                }
                updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());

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
            rlLowerPlusIv.setOnClickListener(v -> {
                etPieceQty.clearFocus();

                if (etPieceQty.getText().length() > 0) {
                    int val = Integer.parseInt(etPieceQty.getText().toString());
                    if (etCaseQty.getText().length() > 0) {
                        int caseVal = Integer.parseInt(etCaseQty.getText().toString());
                        int pieceVsTot = Integer.parseInt(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
                        if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(lowerUpc)) <= pieceVsTot)) {
                            val = val + 1;
                            sysLqty = String.valueOf(val);
                            etPieceQty.setText(String.valueOf(val));


                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    getResources().getString(R.string.ok), "", "", "");
                        }
                    } else {
                        if ((Integer.parseInt(String.valueOf(val)) < Integer.parseInt(totalPiece))) {
                            val = val + 1;
                            sysLqty = String.valueOf(val);
                            etPieceQty.setText(String.valueOf(val));

                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    getResources().getString(R.string.ok), "", "", "");
                        }
                    }
                    priceCalculation();
                } else {
                    if (etCaseQty.getText().length() > 0) {
                        int caseVal = Integer.parseInt(etCaseQty.getText().toString());
                        int pieceVsTot = Integer.parseInt(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
                        if (((Integer.parseInt("1") * Integer.parseInt(lowerUpc)) <= pieceVsTot)) {
                            sysLqty = "1";
                            etPieceQty.setText(String.valueOf(1));
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    getResources().getString(R.string.ok), "", "", "");
                        }
                    } else {
                        sysLqty = "1";
                        etPieceQty.setText(String.valueOf(1));
                        int newPieceVal = Integer.parseInt(etPieceQty.getText().toString());
                        if (((Integer.parseInt(String.valueOf(newPieceVal)) * Integer.parseInt(lowerUpc)) <= Integer.parseInt(totalPiece))) {

                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    getResources().getString(R.string.ok), "", "", "");
                            sysLqty = "0";
                            etPieceQty.setText("");
                        }
                    }
                    priceCalculation();
                }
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
            spHigherUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    if (!spHigherUom.isEnabled()) {
                        return; // Skip everything if the spinner is disabled
                    }
                    int flag = 0;
                    if (!hUomFlag) {
                        hUomFlag = true;
                        etCaseQty.setText(sysHqty);
                        flag = 1;
                    }
                    if (flag == 0) {
                        sysHqty = "0";
                        sysLqty = "0";
                        etHigherPrice.setText("");
                        etLowerPrice.setText("");
                        etCaseQty.setText(sysHqty);

                    }

                    //lowerUom
                    int pos = getLUomList();
                    if (spLUomList.size() == 0) {

                        etPieceQty.setText("");
                        disableView(rlLowerUom);
                    } else {
                        enableView(rlLowerUom);
                    }
                    spLUomAdapter = new SpinnerAdapterUOM(getApplicationContext(), spLUomList);
                    spLowerUom.setAdapter(spLUomAdapter);
                    if (pos != -1) {
                        spLowerUom.setSelection(pos);
                    }
                    hPrice = Double.parseDouble(spHUomList.get(spHigherUom.getSelectedItemPosition()).getPrice());
                    tvHSellingPrice.setText(String.valueOf(hPrice));
                    higherUpc = spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc();
                    csHuomHigherPercent = hPrice + ((hPrice * Double.parseDouble(hLimit)) / 100.00);
                    csHuomLowerPercent = hPrice - ((hPrice * Double.parseDouble(lLimit)) / 100.00);
                    tvHUomPriceRange.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHuomLowerPercent) + "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHuomHigherPercent)));
                    sysHuomId = spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID();

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            spLowerUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    int flag = 0;
                    if (!lUomFlag) {
                        lUomFlag = true;
                        etPieceQty.setText(sysLqty);
                        flag = 1;

                    }
                    else {
                        flag = 0;
                    }
                    if (flag == 0) {
//                        sysHqty = "0";
//                        sysLqty = "0";
//                        etLowerPrice.setText("");
                        etPieceQty.setText(sysLqty);
                    }
                    double lPrice = Double.parseDouble(spLUomList.get(spLowerUom.getSelectedItemPosition()).getPrice());
                    tvLSellingPrice.setText(String.valueOf(lPrice));
                    lowerUpc = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUpc();
                    csLuomHigherPercent = lPrice + ((lPrice * Double.parseDouble(hLimit)) / 100.00);
                    csLuomLowerPercent = lPrice - ((lPrice * Double.parseDouble(lLimit)) / 100.00);
                    tvLUomPriceRange.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLuomLowerPercent) + "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLuomHigherPercent)));
                    priceCalculation();
                    sysLuomId = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID();

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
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
            etHigherPrice.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
//
                    priceCalculation();

                }
            });
            etLowerPrice.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
//
                    priceCalculation();
                }
            });
            btnConfirm.setOnClickListener(v -> {

                int liQty = 0;
                int adjQty = 0;

//            if((etCaseQty.getText().toString().equals("") || Double.parseDouble(etCaseQty.getText().toString())<=0) && (etPieceQty.getText().toString().equals("")||Double.parseDouble(etPieceQty.getText().toString())<=0)){
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "","");
//            }
//            else
                if (Type.equals("S")) {
                    if (checkUpdatedHigherPrice()) {
                        showAlertDialog("", getResources().getString(R.string.enter_price_within_limit), getResources().getString(R.string.ok), "", "", "");
                    } else if (checkUpdatedLowerPrice()) {
                        showAlertDialog("", getResources().getString(R.string.enter_price_within_limit), getResources().getString(R.string.ok), "", "", "");
                    } else {
                        if (getTotalCount()) {
                            if (progressBar != null && !(isFinishing()) && !progressBar.isShowing()) {
                                progressBar.setCancelable(false);
                                progressBar.show();
                            }
                            new Handler().postDelayed(() -> {
                                try {
                                    performFunction1();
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
//                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
//                            progressBar.dismiss();
//                        }

                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.total_serials_entered_are_not_matching_with_the_sales_quantity_entered_try_entering_proper_values),
                                    "Ok", "", "", null);
                        }
                    }

                } else {
//                if((etCaseQty.getText().toString().equals("") || Double.parseDouble(etCaseQty.getText().toString())<=0) && (etPieceQty.getText().toString().equals("")||Double.parseDouble(etPieceQty.getText().toString())<=0)){
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "","");
//                }
//                else
                    if (checkUpdatedHigherPrice()) {
                        showAlertDialog("", getResources().getString(R.string.enter_price_within_limit), getResources().getString(R.string.ok), "", "", "");
                    } else if (checkUpdatedLowerPrice()) {
                        showAlertDialog("", getResources().getString(R.string.enter_price_within_limit), getResources().getString(R.string.ok), "", "", "");
                    } else {

                        if (progressBar != null && !(isFinishing()) && !progressBar.isShowing()) {
                            progressBar.setCancelable(false);
                            progressBar.show();
                        }
                        new Handler().postDelayed(() -> {
                            try {
                                saveData();
                            } finally {
                                // Hide ProgressBar after execution
                                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                    progressBar.dismiss();
                                }
                            }
                        }, 500); // Optional delay


                    }
                }
            });
            cvPromoDetail.setOnClickListener(v -> {
                pomotionList.clear();
                pomotionList.addAll(PromotionTableAdapter.GetAllPromotionsWithqualificationitemexist(customerId, itemId));
                if (pomotionList.size() > 0) {
                    Intent intent = new Intent(this, PromotionListItemActivity.class);
                    intent.putExtra("customer_id", customerId);
                    intent.putExtra("prd_code", itemCode);
                    intent.putExtra("prd_id", itemId);
                    intent.putExtra("promotion_count", String.valueOf(pomotionList.size()));

                    this.startActivity(intent);
                } else {
                    showAlertDialog("", getResources().getString(R.string.No_promotion_for_this_item), getResources().getString(R.string.ok), "", "", "");
                }
            });
            cvInsights.setOnClickListener(v -> {

                Intent intent = new Intent(SalesSerialActivity.this, SalesInvoiceLastThirtyActivity.class);
                intent.putExtra("page", "salesMonthTillDate");
                intent.putExtra("customer_id", customerId);
                this.startActivity(intent);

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
            ivMenu.setOnClickListener(v -> {
                PopupMenu menuObject = new PopupMenu(this, v);


                menuObject.inflate(R.menu.insights);
                MenuItem getVanStockItem = menuObject.getMenu().findItem(R.id.insights);


                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch ((item.getItemId())) {
                            case R.id.insights:

                                Intent intent = new Intent(SalesSerialActivity.this, ItemWiseItemDetailInvoiceActivity.class);
                                intent.putExtra("page", "IWMonthTillDate");
                                intent.putExtra("customer_id", customerId);
                                intent.putExtra("item_id", itemId);
                                intent.putExtra("item_code", itemCode);
                                intent.putExtra("item_name", itemName);
                                startActivity(intent);

                                return true;
                            default:
                                return false;

                        }


                    }
                });
                menuObject.show();
            });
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
    private void performFunction1() {
        try {
            if (spHUomList.size() > 0) {
                HigherUOMnameid = spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID();
                HigherUOMname = spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomName();
            } else {
                HigherUOMnameid = "0";
                HigherUOMname = "";
            }

            if (spLUomList.size() > 0) {
                LowerUOMnameid = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID();
                LowerUOMname = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomName();
            } else {
                LowerUOMnameid = "0";
                LowerUOMname = "";
            }

            double csQtyDb = 0.0;
            double pcQtyDb = 0.0;

            try {
                csQtyDb = toDouble(etCaseQty.getText().toString().trim().isEmpty() ? "0" : etCaseQty.getText().toString().trim());
                pcQtyDb = toDouble(etPieceQty.getText().toString().trim().isEmpty() ? "0" : etPieceQty.getText().toString().trim());
            } catch (NumberFormatException e) {
                csQtyDb = 0.0;
                pcQtyDb = 0.0;
            }

            int liQty = 0;
            int adjQty = 0;
            String uom = "";
            ArrayList<PriceChangeDataModel> model = new ArrayList<>();
            for (int i = 0; i < 2; i++) {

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
                        data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(RouteItemsSelUOMTableAdapter.getSingleSellingPrice(itemId, customerId, sysHuomId))));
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
            if (getStatus().equals("Y")) {
                if (isPage.equals("Approval")) {
                    temp_list.clear();
                    temp_list = TempSerialSalesTableAdapter.getAllBatchDataSl(itemId);
                    liQty = 1;
                    adjQty = 0;
                    Checked = "Y";
                    SalesBatchTableAdapter.UpdateCheckedStatus(itemId, "S", "N", "SL", "0");
                    for (int i = 0; i < temp_list.size(); i++) {
//                    if (temp_list.get(i).getChecked().equals("Y")) {
//                        liQty = 1;
//                        adjQty = 0;
//                    } else {
                        liQty = 1;
                        adjQty = 0;
//                    }
                        //SalesBatchTableAdapter.updateSerial(serial_batch_List.get(i).getChecked(), serial_batch_List.get(i).getBatch_Code(), HigherUOMnameid, liQty, String.valueOf(adjQty));
                        //SalesBatchTableAdapter.update_Total_qty_serial(temp_list.get(i).getBatch_Code(), temp_list.get(i).getLiQty(), temp_list.get(i).getDspSerialId(),temp_list.get(i).getChecked());
                        SalesBatchTableAdapter.update_Total_qty_serialNw(temp_list.get(i).getBatch_Code(), String.valueOf(liQty), temp_list.get(i).getDspSerialId(), temp_list.get(i).getChecked(), "SL");

                    }
                    Intent intent = new Intent();
//                                if(HigherUOMnameid.equals("0")){
//                                    HigherUOMnameid=spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID();
//                                }
                    intent.putExtra("Huom", HigherUOMnameid);
//                    intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                                if(LowerUOMnameid.equals("0")){
//                                    LowerUOMnameid=spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID();
//                                }
                    intent.putExtra("Luom", LowerUOMnameid);
//                    intent.putExtra("LuomVal", String.valueOf(hloweruomqty));

                    int hInt = (int) csQtyDb;
                    int lInt = (int) pcQtyDb;

                    intent.putExtra("HuomVal", String.valueOf(hInt));     // integer
                    intent.putExtra("LuomVal", String.valueOf(lInt));
                    intent.putExtra("Index", String.valueOf(Index));
                    intent.putExtra("PrdId", itemId);
                    intent.putExtra("DelHUomName", HigherUOMname);
                    intent.putExtra("DelLUomName", LowerUOMname);
                    setResult(RESULT_OK, intent);
                    finish();
                } else {
                    temp_list.clear();
                    temp_list = TempSerialSalesTableAdapter.getAllBatchDataSl(itemId);
                    Checked = "Y";
                    SalesBatchTableAdapter.UpdateCheckedStatus(itemId, "S", "N", "SL", "0");
                    for (int i = 0; i < temp_list.size(); i++) {
//                    if (serial_batch_List.get(i).getChecked().equals("Y")) {
//                        liQty = 1;
//                        adjQty = 0;
//                    } else {
                        liQty = 1;
                        adjQty = 0;
//                    }
                        // SalesSerialTableAdapter.updateSerial(serial_batch_List.get(i).getChecked(), serial_batch_List.get(i).getBatch_Code(), HigherUOMnameid, liQty, String.valueOf(adjQty));
                        //SalesBatchTableAdapter.update_Total_qty_serial(temp_list.get(i).getBatch_Code(), temp_list.get(i).getLiQty(), temp_list.get(i).getDspSerialId(),temp_list.get(i).getChecked());
                        SalesBatchTableAdapter.update_Total_qty_serialNw(temp_list.get(i).getBatch_Code(), String.valueOf(liQty), temp_list.get(i).getDspSerialId(), temp_list.get(i).getChecked(), "SL");

                    }
                    Intent intent = new Intent();
//                                if(HigherUOMnameid.equals("0")){
//                                    HigherUOMnameid=spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID();
//                                }
                    intent.putExtra("Huom", HigherUOMnameid);
//                    intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                                if(LowerUOMnameid.equals("0")){
//                                    LowerUOMnameid=spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID();
//                                }
                    intent.putExtra("Luom", LowerUOMnameid);
//                    intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                    int hInt = (int) csQtyDb;
                    int lInt = (int) pcQtyDb;

                    intent.putExtra("HuomVal", String.valueOf(hInt));     // integer
                    intent.putExtra("LuomVal", String.valueOf(lInt));
                    intent.putExtra("Index", String.valueOf(Index));
                    intent.putExtra("PrdId", itemId);
                    intent.putExtra("DelHUomName", HigherUOMname);
                    intent.putExtra("DelLUomName", LowerUOMname);
                    setResult(RESULT_OK, intent);
                    finish();
                }
            } else {
                temp_list.clear();
                temp_list = TempSerialSalesTableAdapter.getAllBatchDataSl(itemId);
                for (int i = 0; i < temp_list.size(); i++) {
//                if (serial_batch_List.get(i).getChecked().equals("Y")) {
                    liQty = 1;
                    adjQty = 0;
//                } else {
//                    liQty = 0;
//                    adjQty = 1;
//                }
                    // SalesSerialTableAdapter.updateSerial(serial_batch_List.get(i).getChecked(), serial_batch_List.get(i).getBatch_Code(), HigherUOMnameid, liQty, String.valueOf(adjQty));
                    SalesBatchTableAdapter.update_Total_qty_serialNw(temp_list.get(i).getBatch_Code(), temp_list.get(i).getLiQty(), temp_list.get(i).getDspSerialId(), temp_list.get(i).getChecked(), "SL");
                }
                Intent intent = new Intent();
//                            if(HigherUOMnameid.equals("0")){
//                                HigherUOMnameid=spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID();
//                            }
                intent.putExtra("Huom", HigherUOMnameid);
//                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                            if(LowerUOMnameid.equals("0")){
//                                LowerUOMnameid=spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID();
//                            }
                intent.putExtra("Luom", LowerUOMnameid);
//                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                int hInt = (int) csQtyDb;
                int lInt = (int) pcQtyDb;

                intent.putExtra("HuomVal", String.valueOf(hInt));     // integer
                intent.putExtra("LuomVal", String.valueOf(lInt));
                intent.putExtra("Index", String.valueOf(Index));
                intent.putExtra("PrdId", itemId);
                intent.putExtra("DelHUomName", HigherUOMname);
                intent.putExtra("DelLUomName", LowerUOMname);
                setResult(RESULT_OK, intent);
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
        try {

            totalQty = TempSerialSalesTableAdapter.getCountNew(itemId);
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
                        data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(RouteItemsSelUOMTableAdapter.getSingleSellingPrice(itemId, customerId, sysHuomId))));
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
    private double safeDouble(String val) {
        if (val == null || val.trim().isEmpty() || ".".equals(val.trim())) {
            return 0.0;
        }
        try {
            return Double.parseDouble(val);
        } catch (Exception e) {
            return 0.0;
        }
    }
    private void priceCalculation() {
        try {
            double subTotal = 0.00;
            double vatPercent = 0.00;
            String casePrice = "0.00", piecePrice = "0.00", caseQty = "0", pieceQty = "0";
            hPrice = Double.parseDouble(spHUomList.get(spHigherUom.getSelectedItemPosition()).getPrice());
            tvHSellingPrice.setText(String.valueOf(hPrice));
            higherUpc = spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc();
            csHuomHigherPercent = hPrice + ((hPrice * Double.parseDouble(hLimit)) / 100.00);
            csHuomLowerPercent = hPrice - ((hPrice * Double.parseDouble(lLimit)) / 100.00);
            tvHUomPriceRange.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHuomLowerPercent) + "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHuomHigherPercent)));

            if (etHigherPrice.getText().length() > 0) {
                casePrice = etHigherPrice.getText().toString();
            } else {
                casePrice = tvHSellingPrice.getText().toString();
            }
            if (etLowerPrice.getText().length() > 0) {
                piecePrice = etLowerPrice.getText().toString();
            } else {

                piecePrice = tvLSellingPrice.getText().toString();
            }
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
//            double lineTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(caseQty) * Double.parseDouble(casePrice)) +
//                    (Double.parseDouble(pieceQty) * Double.parseDouble(piecePrice))) + "");
            double lineTotal =
                    (safeDouble(caseQty) * safeDouble(casePrice)) +
                            (safeDouble(pieceQty) * safeDouble(piecePrice));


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
            // Update adj count before making changes
            int adj = TempSerialSalesTableAdapter.getCountNew(itemId);
            Log.d("Updated Adj", String.valueOf(adj));


            // **Update selection based on val**
            if (val == -1) {
                serial_batch_List.get(pos).setChecked("N");
                TempSerialSalesTableAdapter.deleteDetaildataserial(
                        serial_batch_List.get(pos).getItemId(),
                        serial_batch_List.get(pos).getBatch_Code(),
                        serial_batch_List.get(pos).getDspSerialId()
                );
                serial_batch_List.get(pos).setLiQty("0");
            } else {
                if(adj==totalCount1){
                    showAlertDialog(getResources().getString(R.string.alert),
                            getResources().getString(R.string.already_picked_maximum_quantity_for_this_item),
                            "Ok", "", "", null);
                }
                else{
                    serial_batch_List.get(pos).setChecked("Y");
                    serial_batch_List.get(pos).setLiQty("1");
                    TempSerialSalesTableAdapter.insertAllBatchDataSales(
                            itemId,
                            serial_batch_List.get(pos).getBatch_Code(),
                            serial_batch_List.get(pos).getDspSerialId(),
                            serial_batch_List.get(pos).getLiQty(),
                            serial_batch_List.get(pos).getChecked()
                    );
                }
            }

            // **Recalculate adj count after database update**
            adj = TempSerialSalesTableAdapter.getCountNew(itemId);
            Log.d("Updated Adj After", String.valueOf(adj));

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
//        try {
//            ArrayList<BatchArrayList> list = new ArrayList<>();
//            for (int i = 0; i < serial_batch_List.size(); i++) {
//                BatchArrayList model1 = serial_batch_List.get(i);
//                if (model1.getChecked().equals("Y")) {
//                    list.add(model1);
//                }
//            temp_list.clear();
//            temp_list=TempSerialAdjustTableAdapter.getAllBatchData(itemId);
//            ArrayList<BatchArrayList> list = new ArrayList<>();
//            for (int i = 0; i < temp_list.size(); i++) {
//                BatchArrayList model1 = temp_list.get(i);
////                if (model1.getChecked().equals("Y")) {
//                list.add(model1);
////                }
//            }


           // int Count = (list.size());
//            if (Count == serial_batch_List.size()) {
//                Checked = "Y";
//               // ivSelected.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
//
//            } else {
//                Checked = "N";
//                //ivSelected.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
//            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }



    }

    @Override
    protected void onDestroy() {
        if (progressBar != null && progressBar.isShowing()) {
            progressBar.dismiss();
        }
        super.onDestroy();
    }
}