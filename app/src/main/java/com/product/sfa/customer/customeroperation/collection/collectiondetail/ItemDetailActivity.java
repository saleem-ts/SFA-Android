package com.product.sfa.customer.customeroperation.collection.collectiondetail;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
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

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.DecimalDigitsInputFilter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.ItemPricing.PriceChangeDataModel;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.promotion.PromotionListItemActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempOrderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporaryOrderRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class ItemDetailActivity extends AppCompact implements  CustomAlertDialogOld.OnAlertButtonClickListeners{
    ImageView ivBack,ivImage;
    RelativeLayout rlBack,rlLowerUom,rlHigherUom,btnPromoDetail;
    TextView tvActivityTitle, tvNoData,tvItemCode,tvItemName,tvVanStockHuomName,tvVanStockLuomName,tvVanStockHuomQty,tvVanStockLUomQty, tvTotalPc,tvMinVal,tvMaxVal,tvHSellingPrice;
    TextView tvHUomPriceRange,tv_warehouseStock,tvTotalAmount,tvSelHiCs,etHigherPrice,tvLSellingPrice,tvLUomPriceRange,tvSelHiPc,etLowerPrice,tvPriceUpdateRange;
    View albView;
    CardView cvCase,cvPiece;
    Button btnConfirm;
    EditText etPieceQty,etCaseQty;

    TextView tvMustSell,tvPromo;
    String itemId,itemCode,itemImage,itemName,Index,sysHuomName,sysHuomId,sysHqty,sysLuom,sysLuomId,sysLqty,totalPiece,lowerUpc,higherUpc,mustsell,promo,
    stock, baseuom,isPage,vanStockHuom,vanStockLuom,vanStockHqty,vanStockLqty,totalCount,hLimit,lLimit,totEnteredPc,customerId,payType,linetotal,cusData,WeighingItem;
    Spinner spHigherUom,spLowerUom;
    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spLUomList = new ArrayList<>();
    private ArrayList<PromotionListDataModel> pomotionList = new ArrayList<>();

    SpinnerAdapterUOM spHUomAdapter;
    SpinnerAdapterUOM spLUomAdapter;
    ImageView rlHigherPlusIv,rlHigherMinusIv;
    ImageView rlLowerPlusIv,rlLowerMinusIv;
    boolean hUomFlag = false,lUomFlag=false;
    LinearLayout liHigherPlusIv,liHigherMinusIv,liLowerPlusIv,liLowerMinusIv;
    double hPrice,lPrice;
    double csHuomHigherPercent=0.0,csHuomLowerPercent=0.0,csLuomHigherPercent=0.0,csLuomLowerPercent=0.0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            PriceChangeTempOrderTableAdapter.init(this);
            TemporaryOrderRequestTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            PromotionTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            setContentView(R.layout.activity_item_detail_collection);
            getIntentValues();
            cast();
            initValuesToViews();
            listeners();
            boolean isMultiUomEnabled = LoginSharedPref.getRotEnableMultipleUom().equals("Y");

            spHigherUom.setEnabled(isMultiUomEnabled);
            spHigherUom.setClickable(isMultiUomEnabled);
            spHigherUom.setFocusable(isMultiUomEnabled);
            spHigherUom.setOnTouchListener(isMultiUomEnabled ? null : (v, event) -> true);
            spHigherUom.setAlpha(1f);
            spLowerUom.setEnabled(isMultiUomEnabled);
            spLowerUom.setClickable(isMultiUomEnabled);
            spLowerUom.setFocusable(isMultiUomEnabled);
            spLowerUom.setOnTouchListener(isMultiUomEnabled ? null : (v, event) -> true);
            spLowerUom.setAlpha(1f);        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage", getResources().getString(R.string.ok), "", "","");
        }


        //  PriceChangeTempTableAdapter.deletePriceChangeTable();


    }
    private void getIntentValues() {
        if (getIntent().hasExtra("ItemId")) {
            itemId = getIntent().getStringExtra("ItemId");
            itemCode = getIntent().getStringExtra("ItemCode");
            itemName = getIntent().getStringExtra("ItemName");
            itemImage = getIntent().getStringExtra("itemimage");
            Index= getIntent().getStringExtra("Index");
            sysHuomName= getIntent().getStringExtra("sysHuomName");
            sysHuomId= getIntent().getStringExtra("sysHuomId");
            sysHqty= getIntent().getStringExtra("sysHQty");
            sysLuom= getIntent().getStringExtra("sysLuom");
            sysLuomId= getIntent().getStringExtra("sysLuomId");
            sysLqty= getIntent().getStringExtra("sysLQty");
            Log.d("sysLQty1", sysLqty);
            Log.d("sysHuomId", sysHuomId);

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
            linetotal= getIntent().getStringExtra("linetotal");
            WeighingItem= getIntent().getStringExtra("WeighingItem");
            mustsell= getIntent().getStringExtra("mustsell");
            promo= getIntent().getStringExtra("promo");
            stock= getIntent().getStringExtra("stock");
            baseuom= getIntent().getStringExtra("baseuom");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        itemId = savedInstanceState.getString("ItemId");
        itemCode = savedInstanceState.getString("ItemCode");
        itemName = savedInstanceState.getString("ItemName");
        Index = savedInstanceState.getString("Index");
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
        linetotal = savedInstanceState.getString("linetotal");
        WeighingItem = savedInstanceState.getString("WeighingItem");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("ItemId", itemId);
        outState.putString("ItemCode", itemCode);
        outState.putString("ItemName", itemName);
        outState.putString("Index", Index);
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
        outState.putString("linetotal",linetotal);
        outState.putString("WeighingItem",WeighingItem);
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
            ivImage = findViewById(R.id.iv_item);
            tvTotalAmount = findViewById(R.id.rv_total_amount_value);
            btnPromoDetail = findViewById(R.id.ll_documents);
            btnConfirm = findViewById(R.id.btn_confirm);
            tvMustSell = findViewById(R.id.tv_mustsell_serial_loadin_details_adapter);
            tvPromo = findViewById(R.id.tv_promo_serial_loadin_details_adapter);
            tv_warehouseStock = findViewById(R.id.tv_warehouseStock);
            spHUomList = new ArrayList<>();
            spLUomList = new ArrayList<>();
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
            tv_warehouseStock.setText(getResources().getString(R.string.Warehouse_Stock) + stock + " " + baseuom );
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
            tvVanStockHuomName.setText(vanStockHuom);
            tvVanStockLuomName.setText(vanStockLuom);
            tvVanStockHuomQty.setText(" : " + vanStockHqty);
            tvVanStockLUomQty.setText(" : " + vanStockLqty);
            tvTotalPc.setText("(" + totEnteredPc + totalCount);
            etCaseQty.setText(sysHqty);
            Log.d("sysLqty2", sysLqty);
            etPieceQty.setText(sysLqty);
            hLimit = RouteItemsTableAdapter.getPrdHigherPercent(itemId);
            lLimit = RouteItemsTableAdapter.getPrdLowerPercent(itemId);
            tvPriceUpdateRange.setText(getResources().getString(R.string.Price_Update_Range_min) + lLimit + "%" + getResources().getString(R.string.Max) + hLimit + "%");
//        etLowerPrice.setFilters(new InputFilter[]{
//                new DecimalDigitsInputFilter(10, 3)
//        });
//        etHigherPrice.setFilters(new InputFilter[]{
//                new DecimalDigitsInputFilter(10, 3)
//        });
            if (PriceChangeTempOrderTableAdapter.IsUomExist(itemId, sysHuomId) > 0) {
                etHigherPrice.setText(PriceChangeTempOrderTableAdapter.getNewPrice(itemId, sysHuomId));
            }
            if (PriceChangeTempOrderTableAdapter.IsUomExist(itemId, sysLuomId) > 0) {
                etLowerPrice.setText(PriceChangeTempOrderTableAdapter.getNewPrice(itemId, sysLuomId));
            }
            uomList.clear();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(itemId, customerId, payType));
            setHigherUomSpinner();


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
            if (!itemImage.equals("")) {
                Picasso.get().load(itemImage).into(ivImage);
            } else {
                ivImage.setImageDrawable(getResources().getDrawable(R.drawable.image, null));

            }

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
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage2", getResources().getString(R.string.ok), "", "","");
        }

    }

    private void setHigherUomSpinner() {
        try {
            spHUomList.clear();
            spHUomList.addAll(uomList);
            Log.d("sysHuomId", sysHuomId);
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
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage3", getResources().getString(R.string.ok), "", "","");
        }

//        int pos1 = -1;
//        spLUomList.clear();
//        int HUpc = Integer.valueOf(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc());
//        for (int i = 0; i < uomList.size(); i++) {
//            if (Integer.parseInt(uomList.get(i).getUpc()) < HUpc) {
//                spLUomList.add(uomList.get(i));
//            }
//        }

//        for (int i = 0; i < spLUomList.size(); i++) {
//            if (spLUomList.get(i).getUomID().equals(sysLuomId)) {
//                pos1 = i;
//            }
//        }
//        if (spLUomList.size() == 0) {
//
//            etPieceQty.setText("");
//            disableView(rlLowerUom);
//        } else {
//            enableView(rlLowerUom);
//        }
//        spLUomAdapter = new SpinnerAdapterUOM(getApplicationContext(), spLUomList);
//        spLowerUom.setAdapter(spLUomAdapter);
//        if (pos1 != -1) {
//            spLowerUom.setSelection(pos);
//        }
    }

    private void listeners() {
        try {
            rlBack.setOnClickListener(v -> {
                finish();
            });
            rlHigherPlusIv.setOnClickListener(v -> {
                etCaseQty.clearFocus();
                String weighingItem = WeighingItem; // "Y" or "N"

                if (etCaseQty.getText().length() > 0) {
                    String qtyStr = etCaseQty.getText().toString();

                    if ("Y".equalsIgnoreCase(weighingItem)) {
                        // ✅ Weighing item → allow decimals
                        double val = safeParseDouble(qtyStr);
                        val = val + 1.0; // increment by 1 (you can change to 0.1 if needed)
                        
                        int maxDigits = 100;
                        try {
                            String maxDigitStr = StartEndDayProcessSharedPref.getOrderRequestQtyMaxDigit();
                            if (maxDigitStr != null && !maxDigitStr.isEmpty()) maxDigits = Integer.parseInt(maxDigitStr);
                        } catch (Exception e) {}
                        int decimalLimit = Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount());
                        
                        String formattedVal = String.format(Locale.US, "%." + decimalLimit + "f", val);
                        if (formattedVal.replace(".", "").length() > maxDigits) val = val - 1.0; // Revert

                        sysHqty = String.valueOf(val);

                        etCaseQty.setText(String.format(Locale.US, "%." + decimalLimit + "f", val));
                    } else {
                        // ✅ Non-weighing item → integers only
                        int val = Integer.parseInt(qtyStr);
                        
                        int maxDigits = 100;
                        try {
                            String maxDigitStr = StartEndDayProcessSharedPref.getOrderRequestQtyMaxDigit();
                            if (maxDigitStr != null && !maxDigitStr.isEmpty()) maxDigits = Integer.parseInt(maxDigitStr);
                        } catch (Exception e) {}

                        if (String.valueOf(val + 1).length() <= maxDigits) {
                            val = val + 1;
                        }

                        sysHqty = String.valueOf(val);

                        etCaseQty.setText(String.valueOf(val));
                    }

                    priceCalculation();

                } else {
                    if ("Y".equalsIgnoreCase(weighingItem)) {
                        // ✅ If empty → start from 0.0 for weighing
                        sysHqty = "0.0";
                        etCaseQty.setText("0.0");
                    } else {
                        // ✅ If empty → start from 0 for non-weighing
                        sysHqty = "0";
                        etCaseQty.setText("0");
                    }

                    priceCalculation();
                }
            });
            rlHigherMinusIv.setOnClickListener(v -> {
                etCaseQty.clearFocus();
                String weighingItem = WeighingItem; // "Y" or "N"

                if (etCaseQty.getText().length() > 0) {
                    String qtyStr = etCaseQty.getText().toString();

                    if ("Y".equalsIgnoreCase(weighingItem)) {
                        // ✅ Weighing item → double
                        double val = safeParseDouble(qtyStr);
                        if (val > 0) {
                            val = val - 1.0; // decrement by 1 (can change to 0.1 if needed)
                            
                            int maxDigits = 100;
                            try {
                                String maxDigitStr = StartEndDayProcessSharedPref.getOrderRequestQtyMaxDigit();
                                if (maxDigitStr != null && !maxDigitStr.isEmpty()) maxDigits = Integer.parseInt(maxDigitStr);
                            } catch (Exception e) {}
                            int decimalLimit = Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount());
                            
                            String formattedVal = String.format(Locale.US, "%." + decimalLimit + "f", val);
                            if (formattedVal.replace(".", "").length() > maxDigits) val = val + 1.0; // revert
                            

                            if (val <= 0) {
                                sysHqty = "0.0";
                                etCaseQty.setText("");
                            } else {
                                sysHqty = String.valueOf(val);
                                etCaseQty.setText(String.format(Locale.US, "%." + decimalLimit + "f", val));
                            }
                        }
                    } else {
                        // ✅ Non-weighing item → integer
                        int val = Integer.parseInt(qtyStr);
                        if (val > 0) {
                            val = val - 1;
                            
                            int maxDigits = 100;
                            try {
                                String maxDigitStr = StartEndDayProcessSharedPref.getOrderRequestQtyMaxDigit();
                                if (maxDigitStr != null && !maxDigitStr.isEmpty()) maxDigits = Integer.parseInt(maxDigitStr);
                            } catch (Exception e) {}

                            if (String.valueOf(val).length() > maxDigits) val = val + 1; // revert

                            if (val == 0) {
                                sysHqty = "0";
                                etCaseQty.setText("");
                            } else {
                                sysHqty = String.valueOf(val);
                                etCaseQty.setText(String.valueOf(val));
                            }
                        }
                    }

                    priceCalculation();

                } else {
                    if ("Y".equalsIgnoreCase(weighingItem)) {
                        sysHqty = "0.0";
                    } else {
                        sysHqty = "0";
                    }
                    etCaseQty.setText("");
                    priceCalculation();
                }
            });


//        rlHigherPlusIv.setOnClickListener(v -> {
//            etCaseQty.clearFocus();
//            if (etCaseQty.getText().length() > 0) {
//                int val = Integer.parseInt(etCaseQty.getText().toString());
//                if (etCaseQty.getText().length() > 0) {
//                        val = val + 1;
//                        sysHqty=String.valueOf(val);
//                        etCaseQty.setText(String.valueOf(val));
//
//
//                    }
////                    else {
////                        showAlertDialog(getResources().getString(R.string.alert), "Entered qty is greater than Van Stock!..",
////                                getResources().getString(R.string.ok), "", "", "");
////                    }
////                } else {
////                    if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
////                        val = val + 1;
////                        sysHqty=String.valueOf(val);
////                        etCaseQty.setText(String.valueOf(val));
////                    } else {
////                        showAlertDialog(getResources().getString(R.string.alert), "Entered qty is greater than Van Stock!..",
////                                getResources().getString(R.string.ok), "", "", "");
////                    }
////                }
//                priceCalculation();
//
//            }
//            else {
////                if (etPieceQty.getText().length() > 0) {
////                    int pieceVal = Integer.parseInt(etPieceQty.getText().toString());
////                    int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
////                    if (((Integer.parseInt("1") * Integer.parseInt(higherUpc)) <= vsPieceVal)) {
//                        sysHqty="0";
//                        etCaseQty.setText("0");
//
//
////                    } else {
////                        showAlertDialog(getResources().getString(R.string.alert), "Entered qty is greater than Van Stock!..",
////                                getResources().getString(R.string.ok), "", "", "");
////                    }
//
//
////                else {
////                    sysHqty="1";
////                    etCaseQty.setText("1");
////                    int newVal = Integer.parseInt(etCaseQty.getText().toString());
////                    if (((Integer.parseInt(String.valueOf(newVal)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
////
////                    } else {
////                        showAlertDialog(getResources().getString(R.string.alert), "Entered qty is greater than Van Stock!..",
////                                getResources().getString(R.string.ok), "", "", "");
////                        etCaseQty.setText("");
////                        sysHqty="0";
////                    }
////                }
//                priceCalculation();
//            }
//
//        });
//        rlHigherMinusIv.setOnClickListener(v -> {
//            etCaseQty.clearFocus();
//            if (etCaseQty.getText().length() > 0) {
//                int val = Integer.parseInt(etCaseQty.getText().toString());
//                if (val > 0) {
//                    val = val - 1;
//                    if (val == 0) {
//                        sysHqty="0";
//                        etCaseQty.setText("");
//                    } else {
//                        sysHqty=String.valueOf(val);
//                        etCaseQty.setText(String.valueOf(val));
//                    }
//                }
//                priceCalculation();
//            } else {
//                sysHqty="0";
//                etCaseQty.setText("");
//                priceCalculation();
//            }
//
//        });
            rlLowerPlusIv.setOnClickListener(v -> {
                etPieceQty.clearFocus();

                if (etPieceQty.getText().length() > 0) {
                    int val = Integer.parseInt(etPieceQty.getText().toString());
                    if (etPieceQty.getText().length() > 0) {
//                    int caseVal = Integer.parseInt(etCaseQty.getText().toString());
//                    int pieceVsTot = Integer.parseInt(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
//                    if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(lowerUpc)) <= pieceVsTot)) {
                        int maxDigits = 100;
                        try {
                            String maxDigitStr = StartEndDayProcessSharedPref.getOrderRequestQtyMaxDigit();
                            if (maxDigitStr != null && !maxDigitStr.isEmpty()) maxDigits = Integer.parseInt(maxDigitStr);
                        } catch (Exception e) {}

                        if (String.valueOf(val + 1).length() <= maxDigits) {
                            val = val + 1;
                        }
                        sysLqty = String.valueOf(val);
                        etPieceQty.setText(String.valueOf(val));


//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), "Entered qty is greater than Van Stock!..",
//                                getResources().getString(R.string.ok), "", "", "");
//                    }
                    } else {
                        // if ((Integer.parseInt(String.valueOf(val)) < Integer.parseInt(totalPiece))) {

                        sysLqty = String.valueOf("0");
                        etPieceQty.setText(String.valueOf("0"));

//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), "Entered qty is greater than Van Stock!..",
//                                getResources().getString(R.string.ok), "", "", "");
//                    }
                    }
                    priceCalculation();
                }
//            else {
//
//
//                sysLqty = "1";
//                etPieceQty.setText(String.valueOf(1));
//            }
                priceCalculation();

            });
            rlLowerMinusIv.setOnClickListener(v -> {
                etPieceQty.clearFocus();
                if (etPieceQty.getText().length() > 0) {
                    int val = Integer.parseInt(etPieceQty.getText().toString());
                    if (val > 0) {
                        val = val - 1;

                        int maxDigits = 100;
                        try {
                            String maxDigitStr = StartEndDayProcessSharedPref.getOrderRequestQtyMaxDigit();
                            if (maxDigitStr != null && !maxDigitStr.isEmpty()) maxDigits = Integer.parseInt(maxDigitStr);
                        } catch (Exception e) {}

                        if (String.valueOf(val).length() > maxDigits) val = val + 1; // revert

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
                    etPieceQty.setText("");
                    priceCalculation();
                }
            });

            spHigherUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    String multipleUomFlag = LoginSharedPref.getRotEnableMultipleUom();
                    Log.d("UOM_CHECK", "Multiple UOM Flag: " + multipleUomFlag);


//                    if (LoginSharedPref.getRotEnableMultipleUom().equals("N")) {
//                        // Skip processing if multiple UOMs are not allowed
//
//                    } else
                        {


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

                        // lowerUom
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
                        tvHUomPriceRange.setText(
                                String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHuomLowerPercent)
                                        + "-"
                                        + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHuomHigherPercent)
                        );
                    }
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

                    } else {
                        flag = 0;
                    }
                    if (flag == 0) {
                        sysHqty = "0";
                        sysLqty = "0";
                        etLowerPrice.setText("");
                        etPieceQty.setText(sysLqty);
                    }
                    double lPrice = Double.parseDouble(spLUomList.get(spLowerUom.getSelectedItemPosition()).getPrice());
                    tvLSellingPrice.setText(String.valueOf(lPrice));
                    lowerUpc = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUpc();
                    csLuomHigherPercent = lPrice + ((lPrice * Double.parseDouble(hLimit)) / 100.00);
                    csLuomLowerPercent = lPrice - ((lPrice * Double.parseDouble(lLimit)) / 100.00);
                    tvLUomPriceRange.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLuomLowerPercent) + "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLuomHigherPercent)));
                    priceCalculation();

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
                    String weighingItem = WeighingItem; // "Y" or "N"
                    String strText = s.toString().trim();
                    if (strText.equals(".")) {
                        return;
                    }

                    int maxDigits = 100; // Default large value
                    try {
                        String maxDigitStr = StartEndDayProcessSharedPref.getOrderRequestQtyMaxDigit();
                        if (maxDigitStr != null && !maxDigitStr.isEmpty()) {
                            maxDigits = Integer.parseInt(maxDigitStr);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    boolean limitApplied = false;
                    int currentDigits = strText.replace(".", "").length();
                    if (currentDigits > maxDigits) {
                        StringBuilder sb = new StringBuilder();
                        int digits = 0;
                        for (int i = 0; i < strText.length(); i++) {
                            char c = strText.charAt(i);
                            if (c == '.') {
                                sb.append(c);
                            } else if (Character.isDigit(c)) {
                                if (digits < maxDigits) {
                                    sb.append(c);
                                    digits++;
                                }
                            }
                        }
                        strText = sb.toString();
                        limitApplied = true;
                    }

                    if (limitApplied) {
                        etCaseQty.removeTextChangedListener(this);
                        etCaseQty.setText(strText);
                        etCaseQty.setSelection(strText.length());
                        etCaseQty.addTextChangedListener(this);
                    }
                    if (
                            strText.startsWith(".") ||
                                    strText.matches("^0\\.0+$")
                    ) {
                        double v = safeParseDouble(strText);
                        if (v == 0) {
                            strText = "0";

                            etCaseQty.removeTextChangedListener(this);
                            etCaseQty.setText(strText);
                            etCaseQty.setSelection(strText.length());
                            etCaseQty.addTextChangedListener(this);
                            return;
                        }
                    }

                    int decimalLimit = Integer.parseInt(
                            StartEndDayProcessSharedPref.getweighing_decimalcount()
                    );
                    // 🔹 Restrict input based on weighing type
                    if ("Y".equalsIgnoreCase(weighingItem)) {
                        int index = strText.indexOf(".");
                        if(index != -1) {
                            int decimals = strText.length() - index - 1;

                            if (decimals > decimalLimit) {
                                strText = strText.substring(0, index + decimalLimit + 1);

                                etCaseQty.removeTextChangedListener(this);
                                etCaseQty.setText(strText);
                                etCaseQty.setSelection(strText.length());
                                etCaseQty.addTextChangedListener(this);
                            }
                        }
                    } else {
                        // ✅ Non-weighing → force integers only
                        if (strText.contains(".")) {
                            strText = strText.substring(0, strText.indexOf(".")); // cut decimals
                            etCaseQty.removeTextChangedListener(this);
                            etCaseQty.setText(strText);
                            etCaseQty.setSelection(strText.length());
                            etCaseQty.addTextChangedListener(this);
                        }
                    }

                    // ✅ Always recalculate
                    priceCalculation();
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
//                if (etCaseQty.getText().length() > 0) {
//                    if (etPieceQty.getText().length() > 0) {
//                    }
//                }
//                priceCalculation();
//            }
//        });
            etPieceQty.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                }

                @Override
                public void afterTextChanged(Editable s) {
                    String weighingItem = WeighingItem; // "Y" or "N"
                    String strText = s.toString().trim();
                    if (strText.equals(".")) {
                        return;
                    }

                    int maxDigits = 100; // Default large value
                    try {
                        String maxDigitStr = StartEndDayProcessSharedPref.getOrderRequestQtyMaxDigit();
                        if (maxDigitStr != null && !maxDigitStr.isEmpty()) {
                            maxDigits = Integer.parseInt(maxDigitStr);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    boolean limitApplied = false;
                    int currentDigits = strText.replace(".", "").length();
                    if (currentDigits > maxDigits) {
                        StringBuilder sb = new StringBuilder();
                        int digits = 0;
                        for (int i = 0; i < strText.length(); i++) {
                            char c = strText.charAt(i);
                            if (c == '.') {
                                sb.append(c);
                            } else if (Character.isDigit(c)) {
                                if (digits < maxDigits) {
                                    sb.append(c);
                                    digits++;
                                }
                            }
                        }
                        strText = sb.toString();
                        limitApplied = true;
                    }

                    if (limitApplied) {
                        etPieceQty.removeTextChangedListener(this);
                        etPieceQty.setText(strText);
                        etPieceQty.setSelection(strText.length());
                        etPieceQty.addTextChangedListener(this);
                    }
                    if (
                            strText.startsWith(".") ||
                                    strText.matches("^0\\.0+$")
                    ) {
                        double v = safeParseDouble(strText);
                        if (v == 0) {
                            strText = "0";

                            etPieceQty.removeTextChangedListener(this);
                            etPieceQty.setText(strText);
                            etPieceQty.setSelection(strText.length());
                            etPieceQty.addTextChangedListener(this);
                            return;
                        }
                    }

                    int decimalLimit = Integer.parseInt(
                            StartEndDayProcessSharedPref.getweighing_decimalcount()
                    );
                    // 🔹 Restrict input based on weighing type
                    if ("Y".equalsIgnoreCase(weighingItem)) {
                        int index = strText.indexOf(".");
                        if(index != -1) {
                            int decimals = strText.length() - index - 1;

                            if (decimals > decimalLimit) {
                                strText = strText.substring(0, index + decimalLimit + 1);

                                etPieceQty.removeTextChangedListener(this);
                                etPieceQty.setText(strText);
                                etPieceQty.setSelection(strText.length());
                                etPieceQty.addTextChangedListener(this);
                            }
                        }
                    } else {
                        // ✅ Non-weighing → force integers only
                        if (strText.contains(".")) {
                            strText = strText.substring(0, strText.indexOf(".")); // cut decimals
                            etPieceQty.removeTextChangedListener(this);
                            etPieceQty.setText(strText);
                            etPieceQty.setSelection(strText.length());
                            etPieceQty.addTextChangedListener(this);
                        }
                    }

                    // ✅ Always recalculate
                    priceCalculation();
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
                    String str = s.toString();
                    int decimalCount = Integer.parseInt(StartEndDayProcessSharedPref.getDecimalcount());

                    if (str.contains(".")) {
                        String[] parts = str.split("\\.");
                        // If decimals exceed the allowed count, strip them
                        if (parts.length > 1 && parts[1].length() > decimalCount) {
                            String restricted = parts[0] + "." + parts[1].substring(0, decimalCount);
                            etHigherPrice.removeTextChangedListener(this);
                            etHigherPrice.setText(restricted);

                            // Casting here to resolve the method error while keeping TextView declaration
                            ((android.widget.EditText) etHigherPrice).setSelection(restricted.length());

                            etHigherPrice.addTextChangedListener(this);
                        }
                    }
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
                    String str = s.toString();
                    int decimalCount = Integer.parseInt(StartEndDayProcessSharedPref.getDecimalcount());

                    if (str.contains(".")) {
                        String[] parts = str.split("\\.");
                        // If decimals exceed the allowed count, strip them
                        if (parts.length > 1 && parts[1].length() > decimalCount) {
                            String restricted = parts[0] + "." + parts[1].substring(0, decimalCount);
                            etLowerPrice.removeTextChangedListener(this);
                            etLowerPrice.setText(restricted);

                            // Casting here to resolve the method error while keeping TextView declaration
                            ((android.widget.EditText) etLowerPrice).setSelection(restricted.length());

                            etLowerPrice.addTextChangedListener(this);
                        }
                    }
//
                    priceCalculation();
                }
            });
            btnConfirm.setOnClickListener(v -> {
                if ((etCaseQty.getText().toString().equals("") || Double.parseDouble(etCaseQty.getText().toString()) <= 0) && (etPieceQty.getText().toString().equals("") || Double.parseDouble(etPieceQty.getText().toString()) <= 0)) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "", "");
                } else if (checkUpdatedHigherPrice()) {
                    showAlertDialog("", getResources().getString(R.string.enter_price_within_limit), getResources().getString(R.string.ok), "", "", "");
                } else if (checkUpdatedLowerPrice()) {
                    showAlertDialog("", getResources().getString(R.string.enter_price_within_limit), getResources().getString(R.string.ok), "", "", "");
                } else {
                    saveData();

                }
            });

            btnPromoDetail.setOnClickListener(v -> {
//            btnPromoDetail.startAnimation(fadeInAnimation);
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage4", getResources().getString(R.string.ok), "", "","");
        }

    }
//private void saveData() {
//    ArrayList<PriceChangeDataModel> model = new ArrayList<>();
//    for (int i = 0; i < 2; i++) {
//        if(i==0) {
//
//            PriceChangeDataModel data = new PriceChangeDataModel();
//            data.setItemId(itemId);
//            data.setSpclPrice(tvHSellingPrice.getText().toString());
//            if(spLUomList.size()>0){
//                data.setUomId(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
//                data.setUomName(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomName());
//                data.setUomUpc(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc());
//                data.setReturnPrice(spHUomList.get(spHigherUom.getSelectedItemPosition()).getReturnPrice());
//                if (etHigherPrice.getText().length() > 0) {
//                    data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
//                }
//                else {
//                    data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(tvHSellingPrice.getText().toString())));
//                }
//            }
//            else {
//                data.setUomId(sysHuomId);
//                data.setUomName(sysHuomName);
//                data.setUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId,sysHuomId));
//                data.setReturnPrice("");
//                data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(RouteItemsSelUOMTableAdapter.getSingleSellingPrice(itemId,customerId,sysHuomId))));
//            }
//            String priceChangeFlag = CustomerTableAdapter.getPriceChangeFlagOrder(customerId);
//            if (priceChangeFlag.equals("Y")) {
//                data.setIsApproved("N");
//            } else {
//                data.setIsApproved("Y");
//            }
//            if(spLUomList.size()>0) {
//                if (etHigherPrice.getText().length() == 0) {
//                    data.setIsChanged("N");
//                } else if (Double.parseDouble(tvHSellingPrice.getText().toString()) == Double.parseDouble(etHigherPrice.getText().toString())) {
//                    data.setIsChanged("N");
//                } else {
//                    int itemExist = TemporaryOrderRequestTableAdapter.IsItemExistsInDb(itemId);
//                    if (itemExist > 0) {
//                        if (sysHuomId.equals(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID())) {
//                            TemporaryOrderRequestTableAdapter.updateHigherPrice(itemId, spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
//                        }
//                    }
//                    data.setIsChanged("Y");
//                }
//            }
//            else {
//                data.setIsChanged("N");
//            }
//            model.add(data);
//        }
//        else if(i==1) {
//
//            PriceChangeDataModel data = new PriceChangeDataModel();
//            data.setItemId(itemId);
//
//            data.setSpclPrice(tvLSellingPrice.getText().toString());
//
//            if (spLUomList.size() > 0) {
//                data.setUomId(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID());
//                data.setUomName(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomName());
//                data.setUomUpc(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUpc());
//                data.setReturnPrice(spLUomList.get(spLowerUom.getSelectedItemPosition()).getReturnPrice());
//                if (etLowerPrice.getText().length() > 0) {
//                    data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etLowerPrice.getText().toString())));
//                }
//                else {
//                    data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(tvLSellingPrice.getText().toString())));
//                }
//            }
//            else {
//                data.setUomId(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
//                data.setUomName(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomName());
//                data.setUomUpc(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc());
//                data.setReturnPrice(spHUomList.get(spHigherUom.getSelectedItemPosition()).getReturnPrice());
//                if (etHigherPrice.getText().length() > 0) {
//                    data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
//                }
//                else {
//                    data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(tvLSellingPrice.getText().toString())));
//                }
//            }
//
//            String priceChangeFlag = CustomerTableAdapter.getPriceChangeFlagOrder(customerId);
//            if (priceChangeFlag.equals("Y")) {
//                data.setIsApproved("N");
//            } else {
//                data.setIsApproved("Y");
//            }
//            if(spLUomList.size()>0) {
//                if (etLowerPrice.getText().length() == 0) {
//                    data.setIsChanged("N");
//                } else if (Double.parseDouble(tvLSellingPrice.getText().toString()) == Double.parseDouble(etLowerPrice.getText().toString())) {
//                    data.setIsChanged("N");
//                } else {
//                    int itemExist = TemporaryOrderRequestTableAdapter.IsItemExistsInDb(itemId);
//                    if (itemExist > 0) {
//                            if (sysLuomId.equals(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID())) {
//                                TemporaryOrderRequestTableAdapter.updateHigherPrice(itemId, spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etLowerPrice.getText().toString())));
//                            }
//                    }
//                    data.setIsChanged("Y");
//                }
//            }
//            else {
//                if (etHigherPrice.getText().length() == 0) {
//                    data.setIsChanged("N");
//                } else if (Double.parseDouble(tvHSellingPrice.getText().toString()) == Double.parseDouble(etHigherPrice.getText().toString())) {
//                    data.setIsChanged("N");
//                } else {
//                    int itemExist = TemporaryOrderRequestTableAdapter.IsItemExistsInDb(itemId);
//                    if (itemExist > 0) {
//                            if (sysLuomId.equals(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID())) {
//                                TemporaryOrderRequestTableAdapter.updateHigherPrice(itemId, spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
//                            }
//
//                    }
//                    data.setIsChanged("Y");
//                }
//            }
//            model.add(data);
//        }
//    }
//    if(model.size()>0) {
//        PriceChangeTempOrderTableAdapter.insertPriceChange(model);
//    }
//    Intent intent = new Intent();
//
//    if(spLUomList.size()>0) {
//        Log.d("lower", spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID());
//        Log.d("higher", spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
//        intent.putExtra("Luom", spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID());
//        intent.putExtra("Huom", spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
//        if(etCaseQty.getText().toString().equals("")){
//            intent.putExtra("HuomVal", "0");
//        }
//        else {
//            intent.putExtra("HuomVal", etCaseQty.getText().toString());
//        }
//        if(etPieceQty.getText().toString().equals("")){
//            intent.putExtra("LuomVal", "0");
//        }
//        else {
//            intent.putExtra("LuomVal", etPieceQty.getText().toString());
//        }
//    }
//    else {
//        intent.putExtra("Luom",sysLuomId );
//        intent.putExtra("LuomVal","0");
//        intent.putExtra("Huom", spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
//        intent.putExtra("HuomVal",  etCaseQty.getText().toString());
//    }
//    intent.putExtra("Index", String.valueOf(Index));
//    intent.putExtra("PrdId", itemId);
//    setResult(RESULT_OK, intent);
//    finish();
//}
private void saveData() {
        try {
            ArrayList<PriceChangeDataModel> model = new ArrayList<>();
            int loopCount = spLUomList.size() > 0 ? 2 : 1;
            for (int i = 0; i < loopCount; i++) {
                if (i == 0) {

            PriceChangeDataModel data = new PriceChangeDataModel();
            data.setItemId(itemId);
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
                data.setUomId(sysHuomId);
                data.setUomName(sysHuomName);
                data.setUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId,sysHuomId));
                data.setReturnPrice("");
                if (etHigherPrice.getText().length() > 0) {
                    data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                } else {
                    data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(tvHSellingPrice.getText().toString())));
                }
            }
            String priceChangeFlag = CustomerTableAdapter.getPriceChangeFlagOrder(customerId);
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
                    int itemExist = TemporaryOrderRequestTableAdapter.IsItemExistsInDb(itemId);
                    if (itemExist > 0) {
                        if (sysHuomId.equals(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID())) {
                            TemporaryOrderRequestTableAdapter.updateHigherPrice(itemId, spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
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
                    int itemExist = TemporaryOrderRequestTableAdapter.IsItemExistsInDb(itemId);
                    if (itemExist > 0) {
                        TemporaryOrderRequestTableAdapter.updateHigherPrice(itemId, sysHuomId, String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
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
                        data.setUomId(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID());
                        data.setUomName(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomName());
                        data.setUomUpc(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUpc());
                        data.setReturnPrice(spLUomList.get(spLowerUom.getSelectedItemPosition()).getReturnPrice());
                        if (etLowerPrice.getText().length() > 0) {
                            data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etLowerPrice.getText().toString())));
                        } else {
                            data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(tvLSellingPrice.getText().toString())));
                        }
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

                    String priceChangeFlag = CustomerTableAdapter.getPriceChangeFlagOrder(customerId);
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
                            int itemExist = TemporaryOrderRequestTableAdapter.IsItemExistsInDb(itemId);
                            if (itemExist > 0) {
                                if (sysLuomId.equals(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID())) {
                                    TemporaryOrderRequestTableAdapter.updateHigherPrice(itemId, spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etLowerPrice.getText().toString())));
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
                            int itemExist = TemporaryOrderRequestTableAdapter.IsItemExistsInDb(itemId);
                            if (itemExist > 0) {
                                if (sysLuomId.equals(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID())) {
                                    TemporaryOrderRequestTableAdapter.updateHigherPrice(itemId, spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                                }
                            }
                            data.setIsChanged("Y");
                        }
                    }
                    model.add(data);
                }
            }
            if (model.size() > 0) {
                PriceChangeTempOrderTableAdapter.insertPriceChange(model);
            }
            Intent intent = new Intent();
            if (spLUomList.size() > 0) {
                Log.d("lower", spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID());
                Log.d("higher", spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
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
                intent.putExtra("Luom", sysLuomId);
                intent.putExtra("LuomVal", "0");
                intent.putExtra("Huom", spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
                intent.putExtra("HuomVal", etCaseQty.getText().toString());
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
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage5", getResources().getString(R.string.ok), "", "","");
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
            hPrice = Double.parseDouble(spHUomList.get(spHigherUom.getSelectedItemPosition()).getPrice());
            tvHSellingPrice.setText(String.valueOf(hPrice));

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
            double cQty   = safeParseDouble(caseQty);
            double cPrice = safeParseDouble(casePrice);
            double pQty   = safeParseDouble(pieceQty);
            double pPrice = safeParseDouble(piecePrice);
            double lineTotal = (cQty * cPrice) + (pQty * pPrice);
//        double lineTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(caseQty) * Double.parseDouble(casePrice)) +
//                    (Double.parseDouble(pieceQty) * Double.parseDouble(piecePrice))) + "");

            subTotal = subTotal + lineTotal;

            tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage6", getResources().getString(R.string.ok), "", "","");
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
                if (Integer.parseInt(uomList.get(i).getUpc()) < HUpc) {
                    spLUomList.add(uomList.get(i));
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

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private double safeParseDouble(String value) {
        if (value == null) return 0.0;
        value = value.trim();
        if (value.isEmpty() || value.equals(".")) return 0.0;
        return Double.parseDouble(value);
    }

}