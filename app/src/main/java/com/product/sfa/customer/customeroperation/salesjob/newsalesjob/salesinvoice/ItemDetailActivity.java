package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.DigitsKeyListener;
import android.util.Log;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.KPI.KPICusOpActivity;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.iwlastthirty.IWLastThirtyHeaderActivity;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.iwlastthirty.ItemWiseItemDetailInvoiceActivity;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.salesheaderlasttthirty.SalesInvoiceLastThirtyActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.DeliveryBatch.BatchAlertShowFragment;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.BatchBalance;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.TemporarySalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesserial.SalesSerialActivity;
import com.product.sfa.inventory.loadin.loadindetails.DecimalDigitsInputFilter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.ItemPricing.PriceChangeDataModel;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.promotion.PromotionListItemActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.FOCTempBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporarySalesRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.squareup.picasso.Picasso;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;

public class ItemDetailActivity extends AppCompact implements CustomAlertDialogOld.OnAlertButtonClickListeners, BatchBalance {
    ImageView ivBack,ivMenu;
    RelativeLayout rlBack,rlLowerUom,rlHigherUom;
    TextView tvActivityTitle,tvSpec, tvNoData,tvItemCode,tvItemName,tvVanStockHuomName,tvVanStockLuomName,tvVanStockHuomQty,tvVanStockLUomQty, tvTotalPc,tvMinVal,tvMaxVal,tvHSellingPrice;
    TextView tvHUomPriceRange,tvTotalAmount,tvSelHiCs,etHigherPrice,tvLSellingPrice,tvLUomPriceRange,tvSelHiPc,etLowerPrice,tvPriceUpdateRange;
    TextView tvMustSell,tvPromo,tvBalaceQtyToAdd;
    EditText etCaseQty,etPieceQty;
    View albView;
    CardView cvCase,cvPiece,cvPromoDetail,cvInsights;
    Button btnConfirm;
    String itemId,itemCode,itemName,Index,Type,sysHuomName,sysHuomId,sysHqty,sysLuom,sysLuomId,sysLqty,totalPiece,lowerUpc,higherUpc,
            isPage,vanStockHuom,vanStockLuom,vanStockHqty,vanStockLqty,totalCount,hLimit,lLimit,totEnteredPc,customerId,payType,item_image,
            mustsell,promo,linetotal,cusData;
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
    TextView  tvTotalCaseQty ,
            tvTotalPieceQty ,
            tvTotalCount ;

    String isMultiUomEnabled;
    int totalCount1=0;
    double totalCount1Db=0;
    int balancecount=0,addedcount=0;
    double balanceCountdb=0.0,addedcountdb=0.0;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private ArrayList<PromotionListDataModel> pomotionList = new ArrayList<>();
    private SalesBatchAdapter deliveryEditAdapter;

    String HigherUOMname =" ",HigherUOMnameId="",weighingItem,sysHUomName,sysHQty,sysLUom,sysLQty,approvalStatus;
    String LowerUOMname =" ",LowerUOMnameId =" ",lineNumber,qtyAddedStatus="";
    RecyclerView rvItems;
    TextView tvHigherDelQty,tvHDelUom,tvLDelUom,tvLDelUomVal;
    RelativeLayout rlHeaader;
    private boolean isLowerUomSpinnerTouched = false;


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
        FOCTempBatchTableAdapter.init(this);
        TemporarySalesBatchTableAdapter.init(this);
        TemporarySalesRequestTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        setContentView(R.layout.activity_item_detail_sales);
        try{
            getIntentValues();
            cast();


            TemporarySalesBatchTableAdapter.deleteDetail();

            isMultiUomEnabled = LoginSharedPref.getRotEnableMultipleUom();

            int batchcount = SalesBatchTableAdapter.getBatchCount(itemId,"Y");
            if(batchcount > 0) {
                ArrayList<BatchArrayList> model1 = SalesBatchTableAdapter.getAllBatchData(itemId, "Y");

                TemporarySalesBatchTableAdapter.insertAllBatchData(model1);
            }
            initValuesToViews();
            if(weighingItem.equals("Y")){
                initItemsRecylerViewDb(0);
            }
            else {
                initItemsRecylerView(0);
            }

            listeners();

        }
        catch (Exception ex) {
            showAlertDialog("Alert", String.valueOf(ex), "OK", "", "","");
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
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivMenu = albView.findViewById(R.id.iv_menu);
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
        cvPromoDetail =findViewById(R.id.cv_promo_details);
        cvInsights =findViewById(R.id.cv_insights);
        ivImage = findViewById(R.id.iv_item);
        tvMustSell = findViewById(R.id.tv_mustsell_serial_loadin_details_adapter);
        tvPromo = findViewById(R.id.tv_promo_serial_loadin_details_adapter);
        tvBalaceQtyToAdd = findViewById(R.id.tv_balace_qty_tobe_added);
        ivMenu.setVisibility(View.VISIBLE);
    }
    private void initValuesToViews() {
        try{
            tvActivityTitle.setText(R.string.item_detail);
            tvItemCode.setText(itemCode);
            tvItemName.setText(itemName);
            if(weighingItem.equals("Y"))
                updateBalanceDb();
            else
                updateBalance();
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

            //
        if(weighingItem.equals("Y")){
            etCaseQty.setInputType(
                    InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL
            );
            etCaseQty.setFilters(new InputFilter[]{
                    new DecimalDigitsInputFilter(true, Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
            });
            etPieceQty.setInputType(
                    InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL
            );
            etPieceQty.setFilters(new InputFilter[]{
                    new DecimalDigitsInputFilter(true, Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
            });
        }
        else {
            etCaseQty.setInputType(
                    InputType.TYPE_CLASS_NUMBER
            );
            etCaseQty.setFilters(new InputFilter[]{
                    new DecimalDigitsInputFilter(false,0)
            });
            etPieceQty.setInputType(
                    InputType.TYPE_CLASS_NUMBER
            );
            etPieceQty.setFilters(new InputFilter[]{
                    new DecimalDigitsInputFilter(false,0)
            });
//
        }


            if (TextUtils.equals(vanStockHuom, vanStockLuom)) {
                tvVanStockLuomName.setVisibility(View.GONE);
                tvVanStockLUomQty.setVisibility(View.GONE);
            } else {
                tvVanStockLuomName.setVisibility(View.VISIBLE);
                tvVanStockLUomQty.setVisibility(View.VISIBLE);
            }

            tvVanStockHuomName.setText(vanStockHuom);
            tvVanStockLuomName.setText(vanStockLuom);
            if (weighingItem.equals("Y"))
            tvVanStockHuomQty.setText(" : "+String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(vanStockHqty)));
            else
                tvVanStockLUomQty.setText(" : "+vanStockLqty);
            tvTotalPc.setText("("+totEnteredPc+totalCount);
            String decimalCount = StartEndDayProcessSharedPref.getweighing_decimalcount();
            if (weighingItem.equals("N")) {
                etCaseQty.setText(sysHqty);
                etPieceQty.setText(sysLqty);
            }else {
                double csQty = toDouble(sysHqty);
                double pcQty = toDouble(sysLqty);
                etCaseQty.setText((String.format(Locale.US, "%." + decimalCount + "f", csQty)));
                etPieceQty.setText((String.format(Locale.US, "%." + decimalCount + "f", pcQty)));
            }

            hLimit = RouteItemsTableAdapter.getPrdHigherPercent(itemId);
            lLimit = RouteItemsTableAdapter.getPrdLowerPercent(itemId);
            tvPriceUpdateRange.setText(getResources().getString(R.string.Price_Update_Range_min)+lLimit+"%"+getResources().getString(R.string.Max)+hLimit+"%");
            if (PriceChangeTempTableAdapter.IsUomExist(itemId, sysHuomId) > 0) {
                etHigherPrice.setText(PriceChangeTempTableAdapter.getNewPrice(itemId,sysHuomId));
            }
            if(weighingItem.equals("Y")){
                etLowerPrice.setText("0");
            }else {
                if (PriceChangeTempTableAdapter.IsUomExist(itemId, sysLuomId) > 0) {
                    etLowerPrice.setText(PriceChangeTempTableAdapter.getNewPrice(itemId, sysLuomId));
                }
            }
            if (Type.equals("Y")){
                tvSpec.setVisibility(View.VISIBLE);
                rlHeaader.setVisibility(View.VISIBLE);

            }else{
                tvSpec.setVisibility(View.GONE);
                rlHeaader.setVisibility(View.GONE);

            }
            if(!item_image.equals("")) {
                Picasso.get().load(item_image).into(ivImage);
            }else {
                ivImage.setImageDrawable(getResources().getDrawable(R.drawable.image,null) );

            }
            if(mustsell.equals("Y")){
                tvMustSell.setVisibility(View.VISIBLE);
            }else{
                tvMustSell.setVisibility(View.GONE);
            }
            if(promo.equals("0")){
                tvPromo.setVisibility(View.INVISIBLE);
            }else{
                tvPromo.setVisibility(View.VISIBLE);
                tvPromo.setVisibility(View.VISIBLE);
            }
            uomList.clear();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(itemId,customerId,payType));
            setHigherUomSpinner();
            updateTotalPieces(etCaseQty.getText().toString(),etPieceQty.getText().toString());
            double lineTotalValue = 0.0;
            try {
                lineTotalValue = Double.parseDouble(linetotal);
            } catch (NumberFormatException e) {
                e.printStackTrace();  // Log the error
            }

            String formatString = "%,." + decimalCount + "f";

            tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " +
                    String.format(Locale.US, formatString, lineTotalValue) + " ");


            updatePrice();
            isMultiUomEnabled = LoginSharedPref.getRotEnableMultipleUom();
Log.d("isMultiUomEnabled",isMultiUomEnabled);
            if ("N".equalsIgnoreCase(isMultiUomEnabled)) {

                spHigherUom.setEnabled(false);
                spHigherUom.setAlpha(0.5f);
                spLowerUom.setEnabled(false);
                spLowerUom.setAlpha(0.5f); // visual disabled look

            } else {

                spHigherUom.setEnabled(true);
                spHigherUom.setAlpha(1f);
                spLowerUom.setEnabled(true);
                spLowerUom.setAlpha(1f);
            }




//
//            spHigherUom.setEnabled(isMultiUomEnabled);
//            spHigherUom.setClickable(isMultiUomEnabled);
//            spHigherUom.setFocusable(isMultiUomEnabled);
//            spHigherUom.setOnTouchListener(isMultiUomEnabled ? null : (v, event) -> true);
//            spHigherUom.setAlpha(isMultiUomEnabled ? 1f : 0.5f);
//
//            spLowerUom.setEnabled(isMultiUomEnabled);
//            spLowerUom.setClickable(isMultiUomEnabled);
//            spLowerUom.setFocusable(isMultiUomEnabled);
//            spLowerUom.setOnTouchListener(isMultiUomEnabled ? null : (v, event) -> true);
//            spLowerUom.setAlpha(isMultiUomEnabled ? 1f : 0.5f);
        }
        catch (Exception ex) {
            showAlertDialog("Alert", String.valueOf(ex), "OK", "", "","");
        }

    }
    private void updatePrice(){
        cusData = CustomerTableAdapter.getIsPriceChange(customerId);
        if(("Y").equals(cusData)||("YorR").equals(cusData)){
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
        }else {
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
    private String cleanNumber(String value) {
        if (value == null || value.trim().isEmpty()) return "0";

        // Remove commas, currency symbols, letters, keep only digits, dot, minus
        return value.replace(",", "")
                .replaceAll("[^0-9.\\-]", "")
                .trim();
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
    private void updateTotalPieces(String higherqty, String lowerQty) {
        if(weighingItem.equals("Y")){
            double totalQty = 0, totalQtyLower = 0;
            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);

            if (!higherqty.isEmpty() && toDouble(higherqty) > 0) {
                totalQty = toDouble(higherqty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId));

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

            if (!lowerQty.isEmpty() && toDouble(lowerQty) > 0) {
                totalQtyLower = toDouble(lowerQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId));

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

            totalCount1Db = totalQty + totalQtyLower;
            if (totalCount1Db > 0) {
                tvTotalCount.setVisibility(View.VISIBLE);
                // tvTotalCount.setText(getString(R.string.total_qty_hyphen) + totalCount1Db);
                tvTotalCount.setText(getString(R.string.total_qty_hyphen)+String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", totalCount1Db));

            } else {
                tvTotalCount.setVisibility(View.VISIBLE); // Keep visible
                tvTotalCount.setText(getString(R.string.total_qty_hyphen) + "0"); // Show "0"
            }

            initItemsRecylerViewDb(totalCount1Db);
        }
        else {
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
        }
        Log.d("etHigherUom", String.valueOf(etCaseQty.getText()));
        Log.d("etLowerUom", String.valueOf(etPieceQty.getText()));

        // Only fetch item data if both fields are completely empty (not when they are "0")
        if (etCaseQty.getText().toString().isEmpty() && etPieceQty.getText().toString().isEmpty()) {
            getItemData();
        }
        if (TextUtils.equals(vanStockHuom, vanStockLuom)) {
            tvTotalPieceQty.setVisibility(View.GONE);
        } else {
            tvTotalPieceQty.setVisibility(View.VISIBLE);
        }

    }


    private void initItemsRecylerView(int totalQty) {
        int hQty,lQty;
        if(etCaseQty.getText().toString().equals("")){
            hQty=0;
        }
        else {
            hQty = Integer.parseInt(etCaseQty.getText().toString());
        }
        if(etPieceQty.getText().toString().equals("") ){
            lQty=0;
        }
        else {
            lQty=Integer.parseInt(etPieceQty.getText().toString());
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
        deliveryEditAdapter = new SalesBatchAdapter(this, batch_list,weighingItem,isPage,qtyAddedStatus,String.valueOf(totalQty),itemId,sysHuomId);
        rvItems.setAdapter(deliveryEditAdapter);

        getItemData();

    }
    private void initItemsRecylerViewDb(double totalQty) {
        double hQty,lQty;
        if(etCaseQty.getText().toString().equals("")){
            hQty=0;
        }
        else {
            hQty = toDouble(etCaseQty.getText().toString());
        }
        if(etPieceQty.getText().toString().equals("") ){
            lQty=0;
        }
        else {
            lQty=toDouble(etPieceQty.getText().toString());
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
        deliveryEditAdapter = new SalesBatchAdapter(this, batch_list,weighingItem,isPage,qtyAddedStatus,String.valueOf(totalQty),itemId,sysHuomId);
        rvItems.setAdapter(deliveryEditAdapter);

        getItemData();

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
            ArrayList<BatchArrayList> model = TemporarySalesBatchTableAdapter.getAllBatchData(itemId, "Y");
            if (model.size() > 0) {
                for (int i = 0; i < model.size(); i++) {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(model.get(i).getBatch_Code());
                    data.setBatch_Date(model.get(i).getBatch_Date());
                    data.setBatchUomId(model.get(i).getBatch_Uom());
                    data.setDspSerialId(model.get(i).getDspSerialId());
                    data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId));
                    if (model.get(i).getBatch_Uom().equals("")) {
                        data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(itemId));
                    } else {
                        data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                    }
                    if (weighingItem.equals("Y")) {
                        double liQty = Double.parseDouble(FOCTempBatchTableAdapter.getLiQty(model.get(i).getBatch_Code(), itemId, model.get(i).getDspSerialId(), "FC"));
                        double SysQty = Double.parseDouble(StockBatchTableAdapter.getBatchQtyForSales(itemId, model.get(i).getBatch_Code(), model.get(i).getDspSerialId()));
                        double stockQty = SysQty - liQty;
                        if (liQty > 0)
                            data.setSysQty(String.valueOf(stockQty));
                        else
                            data.setSysQty(model.get(i).getSysQty());
                        data.setAdjQty("0");
                        if ((String.valueOf(etCaseQty.getText()).equals("0") || String.valueOf(etPieceQty.getText()).equals("")) && (String.valueOf(etCaseQty.getText()).equals("") || String.valueOf(etPieceQty.getText()).equals("0")))
                            //if ((Double.parseDouble(etCaseQty.getText().toString())==0) || String.valueOf(etPieceQty.getText().equals("")) && (Double.parseDouble(etCaseQty.getText().toString())==0 || Double.parseDouble(etPieceQty.getText().toString())==0))
                            data.setLiQty("0");
                        else
                            data.setLiQty(model.get(i).getLiQty());
                        data.setTransType(model.get(i).getTransType());
                        if (stockQty > 0)
                            batch_list.add(data); //saving data into arraylist
                    } else {
                        int liQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(model.get(i).getBatch_Code(), itemId, model.get(i).getDspSerialId(), "FC"));
                        String batchQty = StockBatchTableAdapter.getBatchQtyForSales(itemId, model.get(i).getBatch_Code(), model.get(i).getDspSerialId());
                        //int SysQty = Integer.parseInt(StockBatchTableAdapter.getBatchQtyForSales(itemId, model.get(i).getBatch_Code(), model.get(i).getDspSerialId()));
                        int SysQty = Integer.parseInt(batchQty.split("\\.")[0]);
                        int stockQty = SysQty - liQty;
                        if (liQty > 0)
                            data.setSysQty(String.valueOf(stockQty));
                        else
                            data.setSysQty(model.get(i).getSysQty().split("\\.")[0]);
                        data.setAdjQty("0");
                        if ((String.valueOf(etCaseQty.getText()).equals("0") || String.valueOf(etPieceQty.getText()).equals("")) && (String.valueOf(etCaseQty.getText()).equals("") || String.valueOf(etPieceQty.getText()).equals("0")))
                            data.setLiQty("0");
                        else
                            data.setLiQty(model.get(i).getLiQty().split("\\.")[0]);
                        data.setTransType(model.get(i).getTransType());
                        if (stockQty > 0)
                            batch_list.add(data); //saving data into arraylist
                    }
                }
                deliveryEditAdapter.notifyDataSetChanged();
            } else {
                ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(itemId, "Y");
                for (int j = 0; j < modelBatch.size(); j++) {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(modelBatch.get(j).getBatch_Code());
                    data.setBatch_Date(modelBatch.get(j).getBatch_Date());
                    data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId));
                    data.setDspSerialId(modelBatch.get(j).getDspSerialId());
                    if (modelBatch.get(j).getBatch_Uom().equals("")) {
                        data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(itemId));
                    } else {
                        data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(modelBatch.get(j).getBatch_Uom()));
                    }
//
                    data.setBatchUomId(modelBatch.get(j).getBatch_Uom());
                    if (weighingItem.equals("Y")) {
                        double liQty = Double.parseDouble(FOCTempBatchTableAdapter.getLiQty(modelBatch.get(j).getBatch_Code(), itemId, modelBatch.get(j).getDspSerialId(), "FC"));
                        double stkSysQty = Double.parseDouble(modelBatch.get(j).getLiQty());
                        double stockQty = stkSysQty - liQty;
                        if (liQty > 0)
                            data.setSysQty(String.valueOf(stockQty));
                        else
                            data.setSysQty(modelBatch.get(j).getLiQty());
                    } else {
                        int liQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(modelBatch.get(j).getBatch_Code(), itemId, modelBatch.get(j).getDspSerialId(), "FC"));
                        //  int stkSysQty = Integer.parseInt(modelBatch.get(j).getLiQty());
                        int stkSysQty = Integer.parseInt(modelBatch.get(j).getLiQty().split("\\.")[0]);
                        int stockQty = stkSysQty - liQty;
                        if (liQty > 0)
                            data.setSysQty(String.valueOf(stockQty));
                        else
                            data.setSysQty(modelBatch.get(j).getLiQty().split("\\.")[0]);
                    }
                    data.setAdjQty("0");
                    data.setLiQty("0");
                    data.setDspSerialId(modelBatch.get(j).getDspSerialId());
                    data.setDspDetailId(modelBatch.get(j).getDspDetailId());
                    data.setItemId(itemId);
                    data.setTransType("SL");
                    data.setSpec("Y");
                    batch_list.add(data); //saving data into arraylist

                }
                TemporarySalesBatchTableAdapter.insertAllBatchDataSl(batch_list);
                deliveryEditAdapter.notifyDataSetChanged();
            }
//            if (weighingItem.equals("Y")) {
//                updateTotalDecimal();
//            } else {
//                updateTotal();
//            }
        } catch (Exception ex) {
            showAlertDialog("Alert", String.valueOf(ex), "OK", "", "","");
        }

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
            if (isMultiUomEnabled.equals("N")) {

                spLowerUom.setEnabled(false);
                spLowerUom.setAlpha(0.5f);
}
            }
        spLUomAdapter = new SpinnerAdapterUOM(getApplicationContext(), spLUomList);
        spLowerUom.setAdapter(spLUomAdapter);
        if (pos1 != -1) {
            spLowerUom.setSelection(pos1);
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

        ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(itemId, "Y");

        // Get the total quantity to allocate
        // Get the total quantity to allocate
        int orderedQty = 0;
        double orderedQtyDb = 0;
        try {
            if(weighingItem.equals("Y")){
                orderedQtyDb = ((Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId)) * HigherQtyDb)
                        + (Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId)) * lowerQtyDb));
            }
            else {
                orderedQty = ((Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId)) * HigherQty)
                        + (Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId)) * lowerQty));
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
            data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(itemId) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
            data.setBatchUomId(batch.getBatch_Uom());
            data.setDspSerialId(batch.getDspSerialId());
            data.setDspDetailId(batch.getDspDetailId());
            data.setItemId(itemId);
            data.setTransType("SL");
            data.setSpec("Y");
            data.setWeighingItem(weighingItem);

            // Available stock in this batch
            int alreadyUsedQty = 0;
            double alreadyUsedQtyDb = 0;
            try {
                if(weighingItem.equals("Y")){
                    alreadyUsedQtyDb = Double.parseDouble(FOCTempBatchTableAdapter.getLiQty(batch.getBatch_Code(), itemId, batch.getDspSerialId(), "FC"));
                }
                else {
                    alreadyUsedQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(batch.getBatch_Code(), itemId, batch.getDspSerialId(), "FC"));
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
        TemporarySalesBatchTableAdapter.insertAllBatchDataSl(batch_list);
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

        ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(itemId, "Y");

        // Get the total quantity to allocate
        int orderedQty = 0;
        double orderedQtyDb = 0;
        try {
            if(weighingItem.equals("Y")){
                orderedQtyDb = ((Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId)) * HigherQtyDb)
                        + (Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId)) * lowerQtyDb));

            }
            else {
                orderedQty = ((Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId)) * HigherQty)
                        + (Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId)) * lowerQty));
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
            data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(itemId) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
            data.setBatchUomId(batch.getBatch_Uom());
            data.setDspSerialId(batch.getDspSerialId());
            data.setDspDetailId(batch.getDspDetailId());
            data.setItemId(itemId);
            data.setTransType("SL");
            data.setSpec("Y");
            data.setWeighingItem(weighingItem);

            // Available stock in this batch
            if(weighingItem.equals("Y")){
                double alreadyUsedQty = 0;

                try {
                    alreadyUsedQty = Double.parseDouble(FOCTempBatchTableAdapter.getLiQty(batch.getBatch_Code(), itemId, batch.getDspSerialId(), "FC"));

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
                    String usedQtyStr = FOCTempBatchTableAdapter.getLiQty(batch.getBatch_Code(), itemId, batch.getDspSerialId(), "FC");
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
        TemporarySalesBatchTableAdapter.insertAllBatchDataSl(batch_list);
    }

    private void handleCsMinusIvClickBatchLIFO() {
        ArrayList<BatchArrayList> originalBatchList = StockBatchTableAdapter.getAllBatchDataForSales(itemId, "Y");
        ArrayList<BatchArrayList> lifoList = new ArrayList<>(originalBatchList);
        Collections.reverse(lifoList); // only reverse for processing logic
        // Map to store updated liQtys (key = batchCode)
        HashMap<String, String> updatedLiQtyMap = new HashMap<>();
        if(weighingItem.equals("Y")){
            double valToRemove = 0;
            try {
                valToRemove = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId)) * 1;
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            for (BatchArrayList batch : lifoList) {
                String batchCode = batch.getBatch_Code();
                double liQty = 0;
                try {
                    liQty = Double.parseDouble(TemporarySalesBatchTableAdapter.getLiQty(batchCode, itemId, batch.getDspSerialId(), "SL"));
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
                valToRemove = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId)) * 1;
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            // Map to store updated liQtys (key = batchCode)


            for (BatchArrayList batch : lifoList) {
                String batchCode = batch.getBatch_Code();
                int liQty = 0;
                try {
                    liQty = Integer.parseInt(TemporarySalesBatchTableAdapter.getLiQty(batchCode, itemId, batch.getDspSerialId(), "SL"));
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
            data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(itemId) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
            data.setBatchUomId(batch.getBatch_Uom());
            data.setDspSerialId(batch.getDspSerialId());
            data.setDspDetailId(batch.getDspDetailId());
            data.setItemId(itemId);
            data.setWeighingItem(weighingItem);
            data.setTransType("SL");
            data.setSpec("Y");

            if(weighingItem.equals("Y")){
                double alreadyUsedQty = 0;
                try {
                    alreadyUsedQty = Double.parseDouble(FOCTempBatchTableAdapter.getLiQty(batchCode, itemId, batch.getDspSerialId(), "FC"));
                } catch (Exception ignored) {
                }

                double sysQty = Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;
                String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : TemporarySalesBatchTableAdapter.getLiQty(batchCode, itemId, batch.getDspSerialId(), "SL");

                data.setLiQty(updatedLiQty);
                data.setSysQty(String.valueOf(sysQty));
            }
            else {
                int alreadyUsedQty = 0;
                try {
                    alreadyUsedQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(batchCode, itemId, batch.getDspSerialId(), "FC"));
                } catch (Exception ignored) {
                }

                //int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
                int sysQty = (int) Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;
                String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : TemporarySalesBatchTableAdapter.getLiQty(batchCode, itemId, batch.getDspSerialId(), "SL");

                data.setLiQty(updatedLiQty);
                data.setSysQty(String.valueOf(sysQty));
            }
            data.setAdjQty("0");

            batch_list.add(data); // preserve original order
        }

        TemporarySalesBatchTableAdapter.insertAllBatchDataSl(batch_list); // final insert with original order
    }
    private void handlePcMinusIvClickBatchLIFO() {
        ArrayList<BatchArrayList> originalBatchList = StockBatchTableAdapter.getAllBatchDataForSales(itemId, "Y");
        ArrayList<BatchArrayList> lifoList = new ArrayList<>(originalBatchList);
        Collections.reverse(lifoList); // only reverse for processing logic
        HashMap<String, String> updatedLiQtyMap = new HashMap<>();

        if(weighingItem.equals("Y")){
            double valToRemove = 0;
            try {
                valToRemove = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId)) * 1;
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            // Map to store updated liQtys (key = batchCode)


            for (BatchArrayList batch : lifoList) {
                String batchCode = batch.getBatch_Code();
                double liQty = 0;
                try {
                    liQty = Double.parseDouble(TemporarySalesBatchTableAdapter.getLiQty(batchCode, itemId, batch.getDspSerialId(), "SL"));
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
                valToRemove = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId)) * 1;
            } catch (Exception ex) {
                ex.printStackTrace();
            }


            for (BatchArrayList batch : lifoList) {
                String batchCode = batch.getBatch_Code();
                int liQty = 0;
                try {
                    liQty = Integer.parseInt(TemporarySalesBatchTableAdapter.getLiQty(batchCode, itemId, batch.getDspSerialId(), "SL"));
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
            data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(itemId) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
            data.setBatchUomId(batch.getBatch_Uom());
            data.setDspSerialId(batch.getDspSerialId());
            data.setDspDetailId(batch.getDspDetailId());
            data.setWeighingItem(weighingItem);
            data.setItemId(itemId);
            data.setTransType("SL");
            data.setSpec("Y");

            if(weighingItem.equals("Y")) {

                int alreadyUsedQty = 0;
                try {
                    alreadyUsedQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(batchCode, itemId, batch.getDspSerialId(), "FC"));
                } catch (Exception ignored) {
                }

                double sysQty = Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;
                String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : TemporarySalesBatchTableAdapter.getLiQty(batchCode, itemId, batch.getDspSerialId(), "SL");

                data.setLiQty(updatedLiQty);
                data.setSysQty(String.valueOf(sysQty));
            }
            else {
                int alreadyUsedQty = 0;
                try {
                    alreadyUsedQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(batchCode, itemId, batch.getDspSerialId(), "FC"));
                } catch (Exception ignored) {
                }

//                int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
                  int sysQty = (int) Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;
                String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : TemporarySalesBatchTableAdapter.getLiQty(batchCode, itemId, batch.getDspSerialId(), "SL");

                data.setLiQty(updatedLiQty);
                data.setSysQty(String.valueOf(sysQty));
            }
            data.setAdjQty("0");

            batch_list.add(data); // preserve original order
        }

        TemporarySalesBatchTableAdapter.insertAllBatchDataSl(batch_list); // final insert with original order
    }

    private void listeners() {
        try
        {
            rlBack.setOnClickListener(v -> {

                finish();

            });
            rlHigherPlusIv.setOnClickListener(v -> {
                int batchcount = StockBatchTableAdapter.getBatchCount(itemId,"Y");

                etCaseQty.clearFocus();
                if (etCaseQty.getText().length() > 0) {
                    if (weighingItem.equals("Y")) {
//                    double val = Double.parseDouble(etCaseQty.getText().toString());
                        double Hval = toDouble(etCaseQty.getText().toString());
                        double val = Hval;
                        if (etPieceQty.getText().length() > 0) {
                            double pieceVal = Double.parseDouble(etPieceQty.getText().toString());
                            double vsPieceVal = Double.parseDouble(totalPiece) - (pieceVal * Double.parseDouble(lowerUpc));
                            if (((Double.parseDouble(String.valueOf(val + 1)) * Double.parseDouble(higherUpc)) <= vsPieceVal)) {
                                val = val + 1;
                                sysHqty = String.valueOf(val);
                                //etCaseQty.setText(String.valueOf(val));
                                etCaseQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",val)));



                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "setZero", "");
                            }
                        } else {
                            if (((Double.parseDouble(String.valueOf(val + 1)) * Double.parseDouble(higherUpc)) <= Double.parseDouble(totalPiece))) {
                                val = val + 1;
                                sysHqty = String.valueOf(val);
                                etCaseQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",val)));

                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "setZero", "");
                            }
                        }
                    }
                    else {
                        int val = Integer.parseInt(etCaseQty.getText().toString());
                        if (etPieceQty.getText().length() > 0) {
                            int pieceVal = Integer.parseInt(etPieceQty.getText().toString());
                            int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
                            if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= vsPieceVal)) {
                                val = val + 1;
                                sysHqty = String.valueOf(val);
                                etCaseQty.setText(String.valueOf(val));


                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "setZero", "");

                            }
                        } else {
                            if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
                                val = val + 1;
                                sysHqty = String.valueOf(val);
                                etCaseQty.setText(String.valueOf(val));
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "setZero", "");
                            }
                        }
                    }
                    priceCalculation();
                    if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                        handleCsPlusIvClickBatch(etCaseQty.getText().toString(),etPieceQty.getText().toString());

                }
                else {
                    if (etPieceQty.getText().length() > 0) {
                        if(weighingItem.equals("Y")){
                            double pieceVal = Double.parseDouble(etPieceQty.getText().toString());
                            double vsPieceVal = Double.parseDouble(totalPiece) - (pieceVal * Double.parseDouble(lowerUpc));
                            if (((Double.parseDouble("1") * Double.parseDouble(higherUpc)) <= vsPieceVal)) {
                                sysHqty = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",1.0);
                                etCaseQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",1.0)));



                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "setZero", "");
                            }
                        }
                        else {
                            int pieceVal = Integer.parseInt(etPieceQty.getText().toString());
                            int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
                            if (((Integer.parseInt("1") * Integer.parseInt(higherUpc)) <= vsPieceVal)) {
                                sysHqty = "1";
                                etCaseQty.setText("1");


                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "setZero", "");
                            }
                        }
                    }

                    else {
                        if (weighingItem.equals("Y")) {
                            sysHqty = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",1.0);
                            etCaseQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",1.0)));
                            double newVal = Double.parseDouble(etCaseQty.getText().toString());
                            if (((Double.parseDouble(String.valueOf(newVal)) * Double.parseDouble(higherUpc)) <= Double.parseDouble(totalPiece))) {

                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "setZero", "");
                                etCaseQty.setText("");
                                sysHqty = "0";
                            }
                        }
                        else {
                            sysHqty = "1";
                            etCaseQty.setText("1");
                            int newVal = Integer.parseInt(etCaseQty.getText().toString());
                            if (((Integer.parseInt(String.valueOf(newVal)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {

                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "setZero", "");
                                etCaseQty.setText("");
                                sysHqty = "0";
                            }
                        }
                    }
                    priceCalculation();
                    if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                        handleCsPlusIvClickBatch(etCaseQty.getText().toString(),etPieceQty.getText().toString());
                }
                updateTotalPieces(etCaseQty.getText().toString(),etPieceQty.getText().toString());
                if (weighingItem.equals("Y"))
                    updateBalanceDb();
                else
                    updateBalance();

            });
            rlHigherMinusIv.setOnClickListener(v -> {
                int batchcount = StockBatchTableAdapter.getBatchCount(itemId,"Y");

                etCaseQty.clearFocus();
                if (etCaseQty.getText().length() > 0) {
                    if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                        handleCsMinusIvClickBatchLIFO();

                    if (weighingItem.equals("Y")) {
                        double val = toDouble(etCaseQty.getText().toString());
                        if (val > 0) {
                            val = val - 1;
//                        if (val == 0) {
//                            sysHqty = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0);
//                            etCaseQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
//                        } else {
////                            sysHqty = String.valueOf(val);
////                            etCaseQty.setText(String.valueOf(val));
//                            sysHqty = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",val);
//                            etCaseQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",val)));
//                        }
                            if (val <= 0) {
                                sysHqty = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",0.0);
                                etCaseQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",0.0)));

                            } else {
                                sysHqty = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",val);
                                etCaseQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",val)));
                            }
                        }else {
                            sysHqty = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",0.0);
                            etCaseQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",0.0)));
                        }
                    }
                    else {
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
                    }
                    priceCalculation();
                } else {
                    if(weighingItem.equals("Y")){
                        sysHqty = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",0.0);
                        etCaseQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",0.0)));
                    }
                    else {
                        sysHqty = "0";
                        etCaseQty.setText("0");
                    }
                    priceCalculation();
                }
                updateTotalPieces(etCaseQty.getText().toString(),etPieceQty.getText().toString());
                if (weighingItem.equals("Y"))
                    updateBalanceDb();
                else
                    updateBalance();

            });
            rlLowerPlusIv.setOnClickListener(v -> {
                etPieceQty.clearFocus();
                int batchcount = StockBatchTableAdapter.getBatchCount(itemId,"Y");
                if (etPieceQty.getText().length() > 0) {
                    if (weighingItem.equals("Y")) {
                        double val = Double.parseDouble(etPieceQty.getText().toString());
                        if (etCaseQty.getText().length() > 0) {
                            double caseVal = Double.parseDouble(etCaseQty.getText().toString());
                            double pieceVsTot = Double.parseDouble(totalPiece) - (caseVal * Double.parseDouble(higherUpc));
                            if (((Double.parseDouble(String.valueOf(val + 1)) * Double.parseDouble(lowerUpc)) <= pieceVsTot)) {
                                val = val + 1;
//                            sysLqty = String.valueOf(val);
//                            etPieceQty.setText(String.valueOf(val));
                                sysLqty = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",val);
                                etPieceQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",val)));


                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "setZero", "");
                            }
                        } else {
                            if ((Double.parseDouble(String.valueOf(val)) < Double.parseDouble(totalPiece))) {
                                val = val + 1;
                                sysLqty = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",val);
                                etPieceQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",val)));

                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "setZero", "");
                            }
                        }
                    }
                    else {
                        int val = Integer.parseInt(etPieceQty.getText().toString());
                        if (etCaseQty.getText().length() > 0) {
                            int caseVal = Integer.parseInt(etCaseQty.getText().toString());
                            int pieceVsTot = Integer.parseInt(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
                            if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(lowerUpc)) <= pieceVsTot)) {
                                val = val + 1;
                                sysLqty = String.valueOf(val);
                                etPieceQty.setText(String.valueOf(val));


                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "setZero", "");
                            }
                        } else {
                            if ((Integer.parseInt(String.valueOf(val)) < Integer.parseInt(totalPiece))) {
                                val = val + 1;
                                sysLqty = String.valueOf(val);
                                etPieceQty.setText(String.valueOf(val));

                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "setZero", "");
                            }
                        }
                    }
                    priceCalculation();
                    if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                        handleCsPlusIvClickBatch(etCaseQty.getText().toString(),etPieceQty.getText().toString());
                } else {
                    if (etCaseQty.getText().length() > 0) {
                        if(weighingItem.equals("Y")){
                            double caseVal = Double.parseDouble(etCaseQty.getText().toString());
                            double pieceVsTot = Double.parseDouble(totalPiece) - (caseVal * Double.parseDouble(higherUpc));
                            if (((Double.parseDouble("1") * Double.parseDouble(lowerUpc)) <= pieceVsTot)) {
//                            sysLqty = "1";
//                            etPieceQty.setText(String.valueOf(1));
                                sysLqty = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",1.0);
                                etPieceQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",1.0)));
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "setZero", "");
                            }
                        }
                        else {
                            int caseVal = Integer.parseInt(etCaseQty.getText().toString());
                            int pieceVsTot = Integer.parseInt(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
                            if (((Integer.parseInt("1") * Integer.parseInt(lowerUpc)) <= pieceVsTot)) {
                                sysLqty = "1";
                                etPieceQty.setText(String.valueOf(1));
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "setZero", "");
                            }
                        }
                    }
                    else {
                        if(weighingItem.equals("Y")){
                            sysLqty = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",1.0);
                            etPieceQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",1.0)));
                            double newPieceVal = Double.parseDouble(etPieceQty.getText().toString());
                            if (((Double.parseDouble(String.valueOf(newPieceVal)) * Double.parseDouble(lowerUpc)) <= Double.parseDouble(totalPiece))) {

                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "setZero", "");
                                sysLqty = "0";
                                etPieceQty.setText("");
                            }
                        }
                        else {
                            sysLqty = "1";
                            etPieceQty.setText(String.valueOf(1));
                            int newPieceVal = Integer.parseInt(etPieceQty.getText().toString());
                            if (((Integer.parseInt(String.valueOf(newPieceVal)) * Integer.parseInt(lowerUpc)) <= Integer.parseInt(totalPiece))) {

                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_van), getResources().getString(R.string.ok), "", "setZero", "");
                                sysLqty = "0";
                                etPieceQty.setText("");
                            }
                        }
                    }
                    priceCalculation();
                    if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                        handleCsPlusIvClickBatch(etCaseQty.getText().toString(),etPieceQty.getText().toString());
                }
                updateTotalPieces(etCaseQty.getText().toString(),etPieceQty.getText().toString());
                if (weighingItem.equals("Y"))
                    updateBalanceDb();
                else
                    updateBalance();

            });
            rlLowerMinusIv.setOnClickListener(v -> {
                etPieceQty.clearFocus();
                int batchcount = StockBatchTableAdapter.getBatchCount(itemId,"Y");

                if (etPieceQty.getText().length() > 0) {
                    if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                        handlePcMinusIvClickBatchLIFO();
                    if (weighingItem.equals("Y")) {
                        double val = Double.parseDouble(etPieceQty.getText().toString());
                        if (val > 0) {
                            val = val - 1;
                            if (val == 0) {
//                            sysLqty = "0";
//                            etPieceQty.setText("0");
                                sysLqty = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",0.0);
                                etPieceQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",0.0)));
                            } else {
//                            sysLqty = String.valueOf(val);
//                            etPieceQty.setText(String.valueOf(val));
                                sysLqty = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",val);
                                etPieceQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",val)));
                            }
                        }
                    }
                    else {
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
                    }
                    priceCalculation();
                } else {
                    if(weighingItem.equals("Y")){
                        sysLqty = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",0.0);
                        etPieceQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",0.0)));
                    }
                    else {
                        sysLqty = "0";
                        etPieceQty.setText("0");
                    }
                    priceCalculation();
                }
                updateTotalPieces(etCaseQty.getText().toString(),etPieceQty.getText().toString());
                if (weighingItem.equals("Y"))
                    updateBalanceDb();
                else
                    updateBalance();

            });
            spHigherUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//                    if (!spHigherUom.isEnabled()) {
//                        return; // Skip everything if the spinner is disabled
//                    }
                    int flag=0;
                    if(!hUomFlag) {
                        hUomFlag = true;
                        if (weighingItem.equals("N")) {
                            etCaseQty.setText(sysHqty);
                        } else {
                            double csQty  = toDouble(sysHqty);
                            etCaseQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",csQty)));
                            etPieceQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f", 0.0)));
//                            etCaseQty.setText(sysHqty.replace(",", ""));  // SAFE
                        }

                        flag=1;
                    }
                    if (flag==0) {
                        sysHqty = "0";
                        sysLqty = "0";
                        etHigherPrice.setText("");
                        etLowerPrice.setText("");
                        if (weighingItem.equals("N")) {
                            etCaseQty.setText(sysHqty);
                            etPieceQty.setText(sysLqty);
                        }else {
                            etCaseQty.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", 0.0)));
                            etPieceQty.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", 0.0)));
                        }


                    }

                    //lowerUom
                    //lowerUom
                    int pos = getLUomList();
                    if (spLUomList.size() == 0) {

                        etPieceQty.setText("");
                        disableView(rlLowerUom);
                    } else {
                        enableView(rlLowerUom);
                        if (isMultiUomEnabled.equals("N")) {

                            spLowerUom.setEnabled(false);
                            spLowerUom.setAlpha(0.5f);
                        }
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
                    tvHUomPriceRange.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", csHuomLowerPercent) + "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", csHuomHigherPercent)));
                    sysHuomId=spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID();


                    updateTotalPieces(etCaseQty.getText().toString(),etPieceQty.getText().toString());
                    if (weighingItem.equals("Y"))
                        updateBalanceDb();
                    else
                        updateBalance();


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

//                    if (!isLowerUomSpinnerTouched) {
//                        return;
//                    }
//                    // 1. Get the ID of the UOM the user just selected
//                    String selectedUomId = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID();
//                    // 2. Compare it with the valid UOM currently in memory (sysLuomId)
//                    if (selectedUomId.equals(sysLuomId)) {
//                        // User selected the SAME UOM that was already active/default.
//                        // Restore/Keep the quantity.
//                        etPieceQty.setText(sysLqty);
//                        etCaseQty.setText(sysHqty);
//                    } else {
//                        // User selected a DIFFERENT UOM.
//                        // Current quantities are invalid for this new UOM. Reset to 0.
//                        sysHqty = "0";
//                        sysLqty = "0";
//
//                        etPieceQty.setText(sysLqty);
//                        etCaseQty.setText(sysHqty);
//                        etLowerPrice.setText("");
//                    }

                    int flag = 0;
                    if (!lUomFlag) {
                        lUomFlag = true;
                        etPieceQty.setText(sysLqty);
                        flag = 1;

                    } else {
                        flag = 0;
                    }
                    if (flag == 0) {
//                         1. Get the ID of the UOM the user just selected
                    String selectedUomId = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID();
                    // 2. Compare it with the valid UOM currently in memory (sysLuomId)
                    if (selectedUomId.equals(sysLuomId)) {
                        // User selected the SAME UOM that was already active/default.
                        // Restore/Keep the quantity.
                        etPieceQty.setText(sysLqty);
                        etCaseQty.setText(sysHqty);
                    } else{
                        sysHqty = "0";
                        sysLqty = "0";
                        etLowerPrice.setText("");
                        etPieceQty.setText(sysLqty);}
                    }
                    double lPrice = Double.parseDouble(spLUomList.get(spLowerUom.getSelectedItemPosition()).getPrice());
                    tvLSellingPrice.setText(String.valueOf(lPrice));
                    lowerUpc = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUpc();
                    csLuomHigherPercent = lPrice + ((lPrice * Double.parseDouble(hLimit)) / 100.00);
                    csLuomLowerPercent = lPrice - ((lPrice * Double.parseDouble(lLimit)) / 100.00);
                    tvLUomPriceRange.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", csLuomLowerPercent) + "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", csLuomHigherPercent)));
                    priceCalculation();
                    sysLuomId=spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID();

//                lUomFlag=false;

                    updateTotalPieces(etCaseQty.getText().toString(),etPieceQty.getText().toString());
                    if (weighingItem.equals("Y"))
                        updateBalanceDb();
                    else
                        updateBalance();


                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });


            etCaseQty.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) { }

                @Override
                public void afterTextChanged(Editable s) {

                    if (!etCaseQty.isFocused()) return;

                    int batchcount = StockBatchTableAdapter.getBatchCount(itemId,"Y");


                    String caseStr = s.toString().trim();

                    // 🔥 1. Weighing = N → DON'T ALLOW "."
                    if (weighingItem.equals("N")) {
                        if (caseStr.contains(".")) {
                            etCaseQty.setText(caseStr.replace(".", ""));
                            etCaseQty.setSelection(etCaseQty.getText().length());
                            return;
                        }
                    }

                    // 🔥 2. Weighing = Y → allow ".", but ignore parsing if value is only "."
                    if (caseStr.equals(".") || caseStr.equals("")) {
                        return; // do NOT validate yet
                    }

                    // 🔥 3. SAFE PARSING
                    double caseVal = 0;
                    try {
                        caseVal = Double.parseDouble(caseStr);
                    } catch (Exception e) {
                        return; // ignore invalid decimal state
                    }

                    // ========== YOUR VALIDATION ==========

                    if (etCaseQty.getText().length() > 0) {

                        if (etPieceQty.getText().length() > 0) {

                            if (weighingItem.equals("Y")) {
                                double pieceVal = Double.parseDouble(etPieceQty.getText().toString());
                                double caseValVs = Double.parseDouble(totalPiece) - pieceVal * Double.parseDouble(lowerUpc);

                                if ((caseVal * Double.parseDouble(higherUpc)) > caseValVs) {
                                    showAlertDialog(getResources().getString(R.string.alert),
                                            getResources().getString(R.string.Entered_qty_is_greater_van),
                                            getResources().getString(R.string.ok), "", "setZero", "");
                                    etCaseQty.setText("");
                                    return;
                                }

                            } else {

                                int pieceVal = Integer.parseInt(etPieceQty.getText().toString());
                                int caseValVs = Integer.parseInt(totalPiece) - pieceVal * Integer.parseInt(lowerUpc);

                                if ((Integer.parseInt(caseStr) * Integer.parseInt(higherUpc)) > caseValVs) {
                                    showAlertDialog(getResources().getString(R.string.alert),
                                            getResources().getString(R.string.Entered_qty_is_greater_van),
                                            getResources().getString(R.string.ok), "", "setZero", "");
                                    etCaseQty.setText("");
                                    return;
                                }
                            }

                        } else {
                            if ((caseVal * Double.parseDouble(higherUpc)) > Double.parseDouble(totalPiece)) {
                                showAlertDialog(getResources().getString(R.string.alert),
                                        getResources().getString(R.string.Entered_qty_is_greater_van),
                                        getResources().getString(R.string.ok), "", "setZero", "");
                                etCaseQty.setText("");
                                return;
                            }
                        }
                    }

                    priceCalculation();
                    if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                        allocateBatchForTyping(etCaseQty.getText().toString(),etPieceQty.getText().toString());
                    updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());
                    if (weighingItem.equals("Y"))
                        updateBalanceDb();
                    else
                        updateBalance();
                }
            });


            etPieceQty.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) { }

                @Override
                public void afterTextChanged(Editable s) {
                    if (!etPieceQty.isFocused()) return;

                    int batchcount = StockBatchTableAdapter.getBatchCount(itemId,"Y");


                    String pieceStr = s.toString().trim();

                    // 🔥 1. Weighing = N → block "."
                    if (weighingItem.equals("N")) {
                        if (pieceStr.contains(".")) {
                            etPieceQty.setText(pieceStr.replace(".", ""));
                            etPieceQty.setSelection(etPieceQty.getText().length());
                            return;
                        }
                    }

                    // 🔥 2. Weighing = Y → allow ".", but skip parsing
                    if (pieceStr.equals(".") || pieceStr.equals("")) {
                        return;
                    }

                    // 🔥 3. safe parse
                    double pieceVal = 0;
                    try {
                        pieceVal = Double.parseDouble(pieceStr);
                    } catch (Exception e) {
                        return;
                    }

                    // ========== YOUR VALIDATION ==========
                    if (pieceStr.length() > 0) {

                        if (etCaseQty.getText().length() > 0) {

                            if (weighingItem.equals("Y")) {

                                double caseVal = Double.parseDouble(etCaseQty.getText().toString());
                                double VsPieceVal = Double.parseDouble(totalPiece) -
                                        (caseVal * Double.parseDouble(higherUpc));

                                if ((pieceVal * Double.parseDouble(lowerUpc)) > VsPieceVal) {
                                    showAlertDialog(getResources().getString(R.string.alert),
                                            getResources().getString(R.string.Entered_qty_is_greater_van),
                                            getResources().getString(R.string.ok), "", "setZero", "");
                                    etPieceQty.setText("");
                                    return;
                                }

                            } else {

                                int caseVal = Integer.parseInt(etCaseQty.getText().toString());
                                int VsPieceVal = Integer.parseInt(totalPiece) -
                                        (caseVal * Integer.parseInt(higherUpc));

                                if ((Integer.parseInt(pieceStr) * Integer.parseInt(lowerUpc)) > VsPieceVal) {
                                    showAlertDialog(getResources().getString(R.string.alert),
                                            getResources().getString(R.string.Entered_qty_is_greater_van),
                                            getResources().getString(R.string.ok), "", "setZero", "");
                                    etPieceQty.setText("");
                                    return;
                                }
                            }

                        } else {

                            if ((pieceVal * Double.parseDouble(lowerUpc)) > Double.parseDouble(totalPiece)) {
                                showAlertDialog(getResources().getString(R.string.alert),
                                        getResources().getString(R.string.Entered_qty_is_greater_van),
                                        getResources().getString(R.string.ok), "", "setZero", "");
                                etPieceQty.setText("");
                                return;
                            }
                        }
                    }

                    if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                        allocateBatchForTyping(etCaseQty.getText().toString(),etPieceQty.getText().toString());

                    priceCalculation();
                    updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());
                    if (weighingItem.equals("Y"))
                        updateBalanceDb();
                    else
                        updateBalance();
                }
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
            if((etCaseQty.getText().toString().equals("") || safeParseDouble(etCaseQty.getText().toString())<=0 || etCaseQty.getText().toString().equals(".")) && (etPieceQty.getText().toString().equals("")||Double.parseDouble(etPieceQty.getText().toString())<=0)){
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "","");
            }
            else {


                double csQtyDb = 0.0;
                double pcQtyDb = 0.0;

                try {
                    csQtyDb = toDouble(etCaseQty.getText().toString().trim().isEmpty() ? "0" : etCaseQty.getText().toString().trim());
                    pcQtyDb = toDouble(etPieceQty.getText().toString().trim().isEmpty() ? "0" : etPieceQty.getText().toString().trim());
                } catch (NumberFormatException e) {
                    csQtyDb = 0.0;
                    pcQtyDb = 0.0;
                }

                String hPrice = tvHSellingPrice.getText().toString();
                String lPrice = tvLSellingPrice.getText().toString();

                if (spHUomList.size() > 0) {
                    HigherUOMnameId = spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID();
                    HigherUOMname = spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomName();
                } else {
                    HigherUOMnameId = "0";
                    HigherUOMname = "";
                }

                if (spLUomList.size() > 0) {
                    LowerUOMnameId = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID();
                    LowerUOMname = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomName();
                } else {
                    LowerUOMnameId = "0";
                    LowerUOMname = "";
                }


                double priceH = 0.0;
                double priceL = 0.0;

                try {
                    priceH = Double.parseDouble(hPrice.trim());
                } catch (Exception ignored) {
                }
                try {
                    priceL = Double.parseDouble(lPrice.trim());
                } catch (Exception ignored) {
                }
                if (Type.equals("Y")) {
                    if (checkUpdatedHigherPrice()) {
                        showAlertDialog("", getResources().getString(R.string.enter_price_within_limit), getResources().getString(R.string.ok), "", "", "");
                    } else if (checkUpdatedLowerPrice()) {
                        showAlertDialog("", getResources().getString(R.string.enter_price_within_limit), getResources().getString(R.string.ok), "", "", "");
                    } else if (csQtyDb > 0 && priceH == 0.0) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.price_is_zero), getResources().getString(R.string.ok), "", "alert", "");
                    } else if (pcQtyDb > 0 && priceL == 0.0) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.price_is_zero), getResources().getString(R.string.ok), "", "alert", "");
                    } else {

                        if (getTotalCount()) {
                            ArrayList<PriceChangeDataModel> model = new ArrayList<>();
                            String uom = "";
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
                                            data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                                        } else {
                                            data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(tvHSellingPrice.getText().toString())));
                                        }
                                    } else {
                                        uom = sysHuomId;
                                        data.setUomId(sysHuomId);
                                        data.setUomName(sysHuomName);
                                        data.setUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId));
                                        data.setReturnPrice("");
                                        if (etHigherPrice.getText().length() > 0) {
                                            data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                                        } else {
                                            data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(RouteItemsSelUOMTableAdapter.getSingleSellingPrice(itemId, customerId, sysHuomId))));
                                        }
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
                                                    TemporarySalesRequestTableAdapter.updateHigherPrice(itemId, spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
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
                                                if (sysHuomId.equals(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID())) {
                                                    TemporarySalesRequestTableAdapter.updateHigherPrice(itemId, spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                                                }
                                            }
                                            data.setIsChanged("Y");
                                        }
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
                                                data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(etLowerPrice.getText().toString())));
                                            } else {
                                                data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(tvLSellingPrice.getText().toString())));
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
                                                data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                                            } else {
                                                data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(tvLSellingPrice.getText().toString())));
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
                                                    TemporarySalesRequestTableAdapter.updateHigherPrice(itemId, spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(etLowerPrice.getText().toString())));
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
                                                    TemporarySalesRequestTableAdapter.updateHigherPrice(itemId, spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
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
                            if (isDataChangeInAddNew()) {
                                if (isPage.equals("Approval")) {
//                                  for (int i = 0; i < batch_list.size(); i++) {
//                                      SalesBatchTableAdapter.update_Total_qtyNw(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(),"SL");
//                                  }
                                    ArrayList<BatchArrayList> model2 = TemporarySalesBatchTableAdapter.getAllBatchDataAll(itemId, "Y");
                                    SalesBatchTableAdapter.insertAllBatchData(model2);


                                    Intent intent = new Intent();
                                    intent.putExtra("Huom", HigherUOMnameId);
                                    if (weighingItem.equals("Y")) {
                                        intent.putExtra("HuomVal", String.valueOf(csQtyDb));
                                        intent.putExtra("LuomVal", String.valueOf(pcQtyDb));
                                    } else {
                                        // Send as integer (remove decimal part)
                                        int hInt = (int) csQtyDb;
                                        int lInt = (int) pcQtyDb;

                                        intent.putExtra("HuomVal", String.valueOf(hInt));     // integer
                                        intent.putExtra("LuomVal", String.valueOf(lInt));
                                    }
                                    intent.putExtra("Luom", LowerUOMnameId);
                                    intent.putExtra("Index", String.valueOf(Index));
                                    intent.putExtra("PrdId", itemId);
                                    intent.putExtra("DelHUomName", HigherUOMname);
                                    intent.putExtra("DelLUomName", LowerUOMname);
                                    setResult(RESULT_OK, intent);
                                    finish();

                                } else {
                                    ArrayList<BatchArrayList> model2 = TemporarySalesBatchTableAdapter.getAllBatchDataAll(itemId, "Y");
                                    SalesBatchTableAdapter.insertAllBatchData(model2);

                                    Intent intent = new Intent();
                                    intent.putExtra("Huom", HigherUOMnameId);
                                    if (weighingItem.equals("Y")) {
                                        intent.putExtra("HuomVal", String.valueOf(csQtyDb));
                                        intent.putExtra("LuomVal", String.valueOf(pcQtyDb));
                                    } else {
                                        // Send as integer (remove decimal part)
                                        int hInt = (int) csQtyDb;
                                        int lInt = (int) pcQtyDb;

                                        intent.putExtra("HuomVal", String.valueOf(hInt));     // integer
                                        intent.putExtra("LuomVal", String.valueOf(lInt));
                                    }
                                    intent.putExtra("Luom", LowerUOMnameId);
                                    intent.putExtra("Index", String.valueOf(Index));
                                    intent.putExtra("PrdId", itemId);
                                    intent.putExtra("DelHUomName", HigherUOMname);
                                    intent.putExtra("DelLUomName", LowerUOMname);
                                    setResult(RESULT_OK, intent);
                                    finish();


                                }
//                        }
                            } else {
                                ArrayList<BatchArrayList> model2 = TemporarySalesBatchTableAdapter.getAllBatchDataAll(itemId, "Y");
                                SalesBatchTableAdapter.insertAllBatchData(model2);

                                Intent intent = new Intent();
                                intent.putExtra("Huom", HigherUOMnameId);
                                if (weighingItem.equals("Y")) {
                                    intent.putExtra("HuomVal", String.valueOf(csQtyDb));
                                    intent.putExtra("LuomVal", String.valueOf(pcQtyDb));
                                } else {
                                    // Send as integer (remove decimal part)
                                    int hInt = (int) csQtyDb;
                                    int lInt = (int) pcQtyDb;

                                    intent.putExtra("HuomVal", String.valueOf(hInt));     // integer
                                    intent.putExtra("LuomVal", String.valueOf(lInt));
                                }
                                intent.putExtra("Luom", LowerUOMnameId);
                                intent.putExtra("Index", String.valueOf(Index));
                                intent.putExtra("PrdId", itemId);
                                intent.putExtra("DelHUomName", HigherUOMname);
                                intent.putExtra("DelLUomName", LowerUOMname);
                                //intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                setResult(RESULT_OK, intent);
                                finish();


                            }
                        } else {
//                            showAlertDialog(getString(R.string.alert), getString(R.string.total_batches_entered_are_not_matching_with_the_sales_quantity_entered_try_entering_proper_values),
//                                    getString(R.string.ok), "", "", null);
                            if (weighingItem.equals("Y")) {
                                BatchAlertShowFragment creditDialog = new BatchAlertShowFragment();
                                Bundle bundle = new Bundle();
                                bundle.putString("addedcount", String.format(Locale.US,
                                        "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", addedcountdb));
                                bundle.putString("balancecount", String.format(Locale.US,
                                        "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", balanceCountdb));
                                creditDialog.setArguments(bundle);
                                creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                            } else {
                                BatchAlertShowFragment creditDialog = new BatchAlertShowFragment();
                                Bundle bundle = new Bundle();
                                bundle.putString("addedcount", String.valueOf(addedcount));
                                bundle.putString("balancecount", String.valueOf(balancecount));
                                creditDialog.setArguments(bundle);
                                creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                            }
                            return;

                        }
                    }
                } else {
                    if ((etCaseQty.getText().toString().equals("") || Double.parseDouble(etCaseQty.getText().toString()) <= 0) && (etPieceQty.getText().toString().equals("") || Double.parseDouble(etPieceQty.getText().toString()) <= 0)) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "", "");
                    } else if (checkUpdatedHigherPrice()) {
                        showAlertDialog("", getResources().getString(R.string.enter_price_within_limit), getResources().getString(R.string.ok), "", "", "");
                    } else if (checkUpdatedLowerPrice()) {
                        showAlertDialog("", getResources().getString(R.string.enter_price_within_limit), getResources().getString(R.string.ok), "", "", "");
                    } else if (csQtyDb > 0 && priceH == 0.0) {
                        showAlertDialog(getResources().getString(R.string.alert), HigherUOMname + " " + getResources().getString(R.string.price_is_zero), getResources().getString(R.string.ok), "", "alert", "");
                    } else if (pcQtyDb > 0 && priceL == 0.0) {
                        showAlertDialog(getResources().getString(R.string.alert), LowerUOMname + " " + getResources().getString(R.string.price_is_zero), getResources().getString(R.string.ok), "", "alert", "");
                    } else {
                        saveData();

                    }
                }
            }
            });
            cvPromoDetail.setOnClickListener(v -> {
                pomotionList.clear();
                pomotionList.addAll(PromotionTableAdapter.GetAllPromotionsWithqualificationitemexist(customerId,itemId));
                if(pomotionList.size()>0) {
                    Intent intent = new Intent(this, PromotionListItemActivity.class);
                    intent.putExtra("customer_id", customerId);
                    intent.putExtra("prd_code", itemCode);
                    intent.putExtra("prd_id", itemId);
                    intent.putExtra("promotion_count", String.valueOf(pomotionList.size()));

                    this.startActivity(intent);
                }
                else
                {
                    showAlertDialog("", getResources().getString(R.string.No_promotion_for_this_item),  getResources().getString(R.string.ok), "", "","");
                }
            });
            cvInsights.setOnClickListener(v -> {

                Intent intent = new Intent(ItemDetailActivity.this, SalesInvoiceLastThirtyActivity.class);
                intent.putExtra("page","salesMonthTillDate");
                intent.putExtra("customer_id",customerId);
                this.startActivity(intent);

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
//                            Intent intent = new Intent(ItemDetailActivity.this, IWLastThirtyHeaderActivity.class);
//                            intent.putExtra("page","IWMonthTillDate");
//                            intent.putExtra("customer_id",customerId);
//                            startActivity(intent);
                                Intent intent = new Intent(ItemDetailActivity.this, ItemWiseItemDetailInvoiceActivity.class);
                                intent.putExtra("page","IWMonthTillDate");
                                intent.putExtra("customer_id",customerId);
                                intent.putExtra("item_id",itemId);
                                intent.putExtra("item_code",itemCode);
                                intent.putExtra("item_name",itemName);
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
            showAlertDialog("Alert", String.valueOf(ex), "OK", "", "","");
        }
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
//    public Boolean getTotalCount() {
//
//        double totalQty = 0;
//        String flag="N";
//        for (int i = 0; i < batch_list.size(); i++) {
//            totalQty = totalQty + Double.parseDouble(batch_list.get(i).getLiQty());
//        }
//        if(weighingItem.equals("Y")){
//            if (totalQty == totalCount1Db) {
//                flag = "Y";
//            }
//        }
//        else {
//            if (Double.parseDouble(String.valueOf(totalQty)) == totalCount1) {
//                flag = "Y";
//            }
//        }
//        if (flag.equals("Y")) {
//            return true;
//        } else {
//            return false;
//        }
//
//    } cmnted by Minsha

    public Boolean getTotalCount() {
        double totalQty = 0;
        // Define a small tolerance for comparison
        double epsilon = 0.0001;
        for (int i = 0; i < batch_list.size(); i++) {
            // Parse and add
            try {
                totalQty += Double.parseDouble(batch_list.get(i).getLiQty());
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        if ("Y".equals(weighingItem)) {
            // Check if the difference is negligible (effectively equal)
            if (Math.abs(totalQty - totalCount1Db) < epsilon) {
                return true;
            }
        } else {
            // Same check for the other case
            if (Math.abs(totalQty - totalCount1) < epsilon) {
                return true;
            }
        }
        return false;
    }

    private void saveData() {

        String uom ="";
        ArrayList<PriceChangeDataModel> model = new ArrayList<>();
        for (int i = 0; i < 2; i++) {
            if(i==0) {

                PriceChangeDataModel data = new PriceChangeDataModel();
                data.setItemId(itemId);
                data.setSpclPrice(tvHSellingPrice.getText().toString());
                if(spLUomList.size()>0){
                    uom = spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID();
                    data.setUomId(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
                    data.setUomName(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomName());
                    data.setUomUpc(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc());
                    data.setReturnPrice(spHUomList.get(spHigherUom.getSelectedItemPosition()).getReturnPrice());
                    if (etHigherPrice.getText().length() > 0) {
                        data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                    }
                    else {
                        data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(tvHSellingPrice.getText().toString())));
                    }
                }
                else {
                    uom =sysHuomId;
                    data.setUomId(sysHuomId);
                    data.setUomName(sysHuomName);
                    data.setUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId,sysHuomId));
                    data.setReturnPrice("");
                    if (etHigherPrice.getText().length() > 0) {
                        data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                    }
                    else {
                        data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(RouteItemsSelUOMTableAdapter.getSingleSellingPrice(itemId,customerId,sysHuomId))));
                    }
                }
                String priceChangeFlag = CustomerTableAdapter.getPriceChangeFlag(customerId);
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
                        int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(itemId);
                        if (itemExist > 0) {
                            if (sysHuomId.equals(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID())) {
                                TemporarySalesRequestTableAdapter.updateHigherPrice(itemId, spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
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
                        int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(itemId);
                        if (itemExist > 0) {
                            if (sysHuomId.equals(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID())) {
                                TemporarySalesRequestTableAdapter.updateHigherPrice(itemId, spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                            }
                        }
                        data.setIsChanged("Y");
                    }
                }
                model.add(data);
            }
            else if(i==1) {

                PriceChangeDataModel data = new PriceChangeDataModel();
                data.setItemId(itemId);

                data.setSpclPrice(tvLSellingPrice.getText().toString());

                if (spLUomList.size() > 0) {
                    if (uom.equals(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID())) {
                        break;

                    }
                    else {
                        data.setUomId(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID());
                        data.setUomName(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomName());
                        data.setUomUpc(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUpc());
                        data.setReturnPrice(spLUomList.get(spLowerUom.getSelectedItemPosition()).getReturnPrice());
                        if (etLowerPrice.getText().length() > 0) {
                            data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(etLowerPrice.getText().toString())));
                        } else {
                            data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(tvLSellingPrice.getText().toString())));
                        }
                    }
                }
                else {
                    if (uom.equals(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID())) {
                        break;

                    }
                    else {
                        data.setUomId(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
                        data.setUomName(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomName());
                        data.setUomUpc(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc());
                        data.setReturnPrice(spHUomList.get(spHigherUom.getSelectedItemPosition()).getReturnPrice());
                        if (etHigherPrice.getText().length() > 0) {
                            data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                        }
                        else {
                            data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(tvLSellingPrice.getText().toString())));
                        }
                    }
                }

                String priceChangeFlag = CustomerTableAdapter.getPriceChangeFlag(customerId);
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
                        int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(itemId);
                        if (itemExist > 0) {
                            if (sysLuomId.equals(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID())) {
                                TemporarySalesRequestTableAdapter.updateHigherPrice(itemId, spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(etLowerPrice.getText().toString())));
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
                        int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(itemId);
                        if (itemExist > 0) {
                            if (sysLuomId.equals(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID())) {
                                TemporarySalesRequestTableAdapter.updateHigherPrice(itemId, spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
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
            intent.putExtra("Huom", spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
            intent.putExtra("HuomVal", etCaseQty.getText().toString());
            intent.putExtra("Luom", sysHuomId);
            intent.putExtra("LuomVal", "0");
        }
        intent.putExtra("Index", String.valueOf(Index));
        intent.putExtra("PrdId", itemId);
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
    private void priceCalculation() {
        double subTotal = 0.00;
        double vatPercent = 0.00;
        String casePrice="0.00",piecePrice="0.00",caseQty="0",pieceQty="0";
        hPrice = Double.parseDouble(spHUomList.get(spHigherUom.getSelectedItemPosition()).getPrice());
        tvHSellingPrice.setText(String.valueOf(hPrice));

        if(etHigherPrice.getText().length() > 0){
            casePrice =etHigherPrice.getText().toString();
        }
        else {
            casePrice =tvHSellingPrice.getText().toString();
        }
        if(etLowerPrice.getText().length() > 0){
            piecePrice =etLowerPrice.getText().toString();
        }
        else {
            piecePrice =tvLSellingPrice.getText().toString();
        }
        if(etCaseQty.getText().length() > 0){
            caseQty =etCaseQty.getText().toString();
        }
        else {
            caseQty="0";
        }
        if(etPieceQty.getText().length() > 0){
            pieceQty =etPieceQty.getText().toString();
        }
        else {
            pieceQty="0";
        }
        double lineTotal =
                (safeDouble(caseQty) * safeDouble(casePrice)) +
                        (safeDouble(pieceQty) * safeDouble(piecePrice));
//        double lineTotal = toDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (toDouble(caseQty) * Double.parseDouble(casePrice)) +
//                (toDouble(pieceQty) * Double.parseDouble(piecePrice))) );

        subTotal = subTotal + lineTotal;


        tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", subTotal) + " ");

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
        if (String.valueOf(tag).equals("setZero")){
            int batchcount = StockBatchTableAdapter.getBatchCount(itemId,"Y");
            priceCalculation();
            if(LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1)) {
                tvTotalCount.setVisibility(View.VISIBLE); // Keep visible
                tvTotalCount.setText(getString(R.string.total_qty_hyphen) + "0");
                for (BatchArrayList batch : batch_list) {
                    batch.setLiQty("0");
                }
                deliveryEditAdapter.notifyDataSetChanged();
            }
        }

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
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {

                if (total % Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[4] = uomList.get(i).getUpc();
                    if(returnArray[1].equals("0")){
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
                        if(returnArray[1].equals("0")){
                            continue;
                        }
                        break;
                    }
                }
            }
        }

        return returnArray;
    }
    private String[] getQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0","0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {

                if (total % Double.parseDouble(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[4] = uomList.get(i).getUpc();
                    if(returnArray[1].equals("0")){
                        continue;
                    }
                    break;
                } else {
                    if (total % Double.parseDouble(uomList.get(i).getUpc()) == 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                        returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                        returnArray[4] = uomList.get(i).getUpc();
                        if(returnArray[1].equals("0")){
                            continue;
                        }
                        break;
                    }
                }
            }
        }

        return returnArray;
    }

    @Override
    public void updateBalance(){
        try {
            int total = 0;
            int adjTotal = 0;
            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Integer.parseInt(batch_list.get(i).getLiQty());
                adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
                batch_list.get(i).getLiQty();

                balancecount = totalCount1 - total;
                addedcount = total;
            }
            tvBalaceQtyToAdd.setText(getResources().getString(R.string.balnce_qty_to_added) + " " + String.valueOf(balancecount));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    @Override
    public void updateBalanceDb(){
        try {
            double total = 0;
            double adjTotal = 0;
            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Double.parseDouble(batch_list.get(i).getLiQty());
                adjTotal = adjTotal + Double.parseDouble(batch_list.get(i).getAdjQty());
                batch_list.get(i).getLiQty();

                balanceCountdb = totalCount1Db - total;
                addedcountdb = total;
            }
//            tvBalaceQtyToAdd.setText(getResources().getString(R.string.balnce_qty_to_added) + " " + String.valueOf(balanceCountdb));
            tvBalaceQtyToAdd.setText(getResources().getString(R.string.balnce_qty_to_added) + " " + String.format(Locale.US,
                    "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", balanceCountdb));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private double safeParseDouble(String value) {
        if (value == null || value.isEmpty() || value.equals(".")) {
            return 0.0;
        }
        if (value.endsWith(".")) {
            value = value + "0"; // "1." → "1.0"
        }
        return Double.parseDouble(value);
    }
}