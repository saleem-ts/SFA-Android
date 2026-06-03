package com.product.sfa.customer.customeroperation.salesjob.offtakesalesnew;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempLoadRequestDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class OffTakeSalesItemDetailActivity extends AppCompatActivity implements  CustomAlertDialogOld.OnAlertButtonClickListeners{
    ImageView ivBack;
    RelativeLayout rlBack,rlLowerUom,rlHigherUom;
    TextView tvActivityTitle, tvNoData,tvItemCode,tvItemName,tvVanStockHuomName,tvVanStockLuomName,tvVanStockHuomQty,tvVanStockLUomQty, tvTotalPc,tvMinVal,tvMaxVal,tvHSellingPrice;
    TextView tvHUomPriceRange,etHigherPrice,etLowerPrice,tvTotalAmount,tvSelHiCs,etCaseQty,tvLSellingPrice,tvLUomPriceRange,tvSelHiPc,etPieceQty,tvPriceUpdateRange;
    View albView;
    CardView cvCase,cvPiece;

    Button btnConfirm;
    String CurrentHuom,CurrentLuom,CurrentLqty,CurrentHqty,itemId,itemCode,itemName,Index,sysHuomName,sysHuomId,sysHqty,sysLuom,sysLuomId,sysLqty,totalPiece,lowerUpc,higherUpc,
            isPage,vanStockHuom,vanStockLuom,vanStockHqty,vanStockLqty,totalCount,hLimit,lLimit,totEnteredPc,customerId,payType;
    Spinner spHigherUom,spLowerUom;
    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spLUomList = new ArrayList<>();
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
            PriceChangeTempTableAdapter.init(this);
            TempLoadRequestDetailTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            setContentView(R.layout.activity_off_take_sales_item_detail);
            getIntentValues();
            cast();
            initValuesToViews();
            listeners();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
      //  PriceChangeTempTableAdapter.deletePriceChangeTable();


    }
    private void getIntentValues() {
        if (getIntent().hasExtra("ItemId")) {
            itemId = getIntent().getStringExtra("ItemId");
            itemCode = getIntent().getStringExtra("ItemCode");
            itemName = getIntent().getStringExtra("ItemName");
            Index= getIntent().getStringExtra("Index");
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
            tvTotalAmount = findViewById(R.id.rv_total_amount_value);
            btnConfirm = findViewById(R.id.btn_confirm);
            spHUomList = new ArrayList<>();
            spLUomList = new ArrayList<>();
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
            tvPriceUpdateRange.setText(R.string.Price_Update_Range_min + lLimit + "%" + R.string.Max + hLimit + "%");
            if (PriceChangeTempTableAdapter.IsUomExist(itemId, sysHuomId) > 0) {
                etHigherPrice.setText(PriceChangeTempTableAdapter.getNewPrice(itemId, sysHuomId));
            }
            if (PriceChangeTempTableAdapter.IsUomExist(itemId, sysLuomId) > 0) {
                etLowerPrice.setText(PriceChangeTempTableAdapter.getNewPrice(itemId, sysLuomId));
            }
            uomList.clear();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(itemId));
            setHigherUomSpinner();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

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

//        int pos1 = getLUomList();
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
//        hPrice = Double.parseDouble(spHUomList.get(spHigherUom.getSelectedItemPosition()).getPrice());
//        tvHSellingPrice.setText(String.valueOf(hPrice));
//        higherUpc = spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc();
//        csHuomHigherPercent = hPrice + ((hPrice * Double.parseDouble(hLimit)) / 100.00);
//        csHuomLowerPercent = hPrice - ((hPrice * Double.parseDouble(lLimit)) / 100.00);
//        tvHUomPriceRange.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHuomLowerPercent) + "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHuomHigherPercent)));

    }

    private void listeners() {
        try {
            rlBack.setOnClickListener(v -> {
                finish();
            });
            rlHigherPlusIv.setOnClickListener(v -> {
                etCaseQty.clearFocus();
                if (etCaseQty.getText().length() > 0) {
                    int val = Integer.parseInt(etCaseQty.getText().toString());
                    val = val + 1;
                    sysHqty = String.valueOf(val);
                    etCaseQty.setText(String.valueOf(val));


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
                } else {
                    sysHqty = "0";
                    etCaseQty.setText("");
                    // priceCalculation();
                }

            });
            rlLowerPlusIv.setOnClickListener(v -> {
                etPieceQty.clearFocus();

                if (etPieceQty.getText().length() > 0) {
                    int val = Integer.parseInt(etPieceQty.getText().toString());
                    val = val + 1;
                    sysLqty = String.valueOf(val);
                    etPieceQty.setText(String.valueOf(val));


//
                }
            });
            rlLowerMinusIv.setOnClickListener(v -> {
                etPieceQty.clearFocus();
                if (etPieceQty.getText().length() > 0) {
                    int val = Integer.parseInt(etPieceQty.getText().toString());
                    if (val > 0) {
                        val = val - 1;
                        if (val == 0) {
//                        sysLqty="0";
//                        etPieceQty.setText("");
                        } else {
                            //  sysLqty=String.valueOf(val);
                            etPieceQty.setText(String.valueOf(val));
                        }
                    }
                    //  priceCalculation();
//            } else {
//                sysLqty="0";
//                etPieceQty.setText("");
//                priceCalculation();
                }
            });
            spHigherUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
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

                    lowerUpc = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUpc();
                    csLuomHigherPercent = lPrice + ((lPrice * Double.parseDouble(hLimit)) / 100.00);
                    csLuomLowerPercent = lPrice - ((lPrice * Double.parseDouble(lLimit)) / 100.00);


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
//                if (etCaseQty.getText().length() > 0) {
//                    if (etPieceQty.getText().length() > 0) {
//                        int pieceVal = Integer.parseInt(etPieceQty.getText().toString());
//                        int caseValVs = Integer.parseInt(totalPiece) - pieceVal * (Integer.parseInt(lowerUpc));
//                        if (((Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc)) <= caseValVs)) {
//
//                        } else {
//                            showAlertDialog(getResources().getString(R.string.alert), "Entered qty is greater than Van Stock!..",
//                                    getResources().getString(R.string.ok), "", "", "");
//                            //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                            etCaseQty.setText("");
//                        }
//
//
//                    }
//                    else if (((Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
//
//                    } else if (((Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc)) > Integer.parseInt(totalPiece))) {
//                        showAlertDialog(getResources().getString(R.string.alert), "Entered qty is greater than Van Stock!..",
//                                getResources().getString(R.string.ok), "", "", "");
//                        etCaseQty.setText("");
//                    } else {
//
//                    }
//                }
//                priceCalculation();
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
//                if(etPieceQty.getText().length()>0) {
//
//                    if (etCaseQty.getText().length() > 0) {
//                        int VsPieceVal = Integer.parseInt(totalPiece) - (Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc));
//                        if (((Integer.parseInt(etPieceQty.getText().toString()) * Integer.parseInt(lowerUpc)) <= VsPieceVal)) {
//
//                        } else {
//                            showAlertDialog(getResources().getString(R.string.alert), "Entered qty is greater than Van Stock!..",
//                                    getResources().getString(R.string.ok), "", "", "");
//                            etPieceQty.setText("");
//                        }
//                    } else if ((((Integer.parseInt(etPieceQty.getText().toString())) * Integer.parseInt(lowerUpc)) < Integer.parseInt(totalPiece))) {
//
//                    } else if ((Integer.parseInt(etPieceQty.getText().toString()) * Integer.parseInt(lowerUpc)) > Integer.parseInt(totalPiece)) {
//                        showAlertDialog(getResources().getString(R.string.alert), "Entered qty is greater than Van Stock!..",
//                                getResources().getString(R.string.ok), "", "", "");
//                        etPieceQty.setText("");
//
//                    } else {
//
//                    }
//                }
//                priceCalculation();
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
                }
            });
            btnConfirm.setOnClickListener(v -> {
                if ((etCaseQty.getText().toString().equals("") || Double.parseDouble(etCaseQty.getText().toString()) <= 0) && (etPieceQty.getText().toString().equals("") || Double.parseDouble(etPieceQty.getText().toString()) <= 0)) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "", "");
                }
//            else if(checkUpdatedHigherPrice()){
//                    showAlertDialog("", getResources().getString(R.string.enter_price_within_limit), getResources().getString(R.string.ok), "", "","");
//            }
//            else if(checkUpdatedLowerPrice()){
//                showAlertDialog("", getResources().getString(R.string.enter_price_within_limit), getResources().getString(R.string.ok), "", "","");
//            }
                else {
                    saveData();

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
private void saveData() {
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
//                data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(RouteItemsSelUOMTableAdapter.getSellingPrice(itemId,sysHuomId))));
//            }
//            String priceChangeFlag = CustomerTableAdapter.getPriceChangeFlag(customerId);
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
//                    int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(itemId);
//                    if (itemExist > 0) {
//                        if (sysHuomId.equals(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID())) {
//                                TemporarySalesRequestTableAdapter.updateHigherPrice(itemId, spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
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
//            String priceChangeFlag = CustomerTableAdapter.getPriceChangeFlag(customerId);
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
//                    int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(itemId);
//                    if (itemExist > 0) {
//                            if (sysLuomId.equals(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID())) {
//                                TemporarySalesRequestTableAdapter.updateHigherPrice(itemId, spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etLowerPrice.getText().toString())));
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
//                    int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(itemId);
//                    if (itemExist > 0) {
//                            if (sysLuomId.equals(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID())) {
//                                TemporarySalesRequestTableAdapter.updateHigherPrice(itemId, spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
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
//        PriceChangeTempTableAdapter.insertPriceChange(model);
//    }
    try {

        int itemExist = TempLoadRequestDetailTableAdapter.IsItemExistsInDb(itemId);
        if (itemExist > 0) {

        }
        Intent intent = new Intent();
        int orderedQty = 0, HuomVal = 0, LuomVal = 0;

        if (spLUomList.size() > 0) {
            intent.putExtra("Luom", spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID());
            intent.putExtra("Huom", spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
            if (etCaseQty.getText().toString().equals("")) {
                intent.putExtra("HuomVal", "0");
            } else {
                intent.putExtra("HuomVal", etCaseQty.getText().toString());
                HuomVal = Integer.parseInt(etCaseQty.getText().toString());
            }
            if (etPieceQty.getText().toString().equals("")) {
                intent.putExtra("LuomVal", "0");
            } else {
                intent.putExtra("LuomVal", etPieceQty.getText().toString());
                LuomVal = Integer.parseInt(etPieceQty.getText().toString());

            }
            try {
                orderedQty = ((Integer.parseInt(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc()) * HuomVal) + Integer.parseInt(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUpc()) * LuomVal);
            } catch (Exception ex) {
            }
        } else {
            intent.putExtra("Luom", spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
            intent.putExtra("LuomVal", etCaseQty.getText().toString());
            intent.putExtra("Huom", sysHuomId);
            intent.putExtra("HuomVal", "0");
            HuomVal = Integer.parseInt("0");
            LuomVal = Integer.parseInt(etCaseQty.getText().toString());
            try {
                orderedQty = ((Integer.parseInt(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc()) * LuomVal) + 0);
            } catch (Exception ex) {
            }

        }
        intent.putExtra("Index", String.valueOf(Index));
        intent.putExtra("PrdId", itemId);
        intent.putExtra("TotQty", String.valueOf(orderedQty));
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
        double subTotal = 0.00;
        double vatPercent = 0.00;
        String casePrice="0.00",piecePrice="0.00",caseQty="0",pieceQty="0";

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
                double lineTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(caseQty) * Double.parseDouble(casePrice)) +
                        (Double.parseDouble(pieceQty) * Double.parseDouble(piecePrice))) + "");

                subTotal = subTotal + lineTotal;


        tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");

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
}