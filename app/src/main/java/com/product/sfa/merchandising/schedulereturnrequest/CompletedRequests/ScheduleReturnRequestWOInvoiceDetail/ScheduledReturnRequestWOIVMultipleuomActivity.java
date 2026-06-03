package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestWOInvoiceDetail;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;
import java.util.Locale;

public class ScheduledReturnRequestWOIVMultipleuomActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners{
    ImageView ivBack;
    RelativeLayout rlBack,rlLowerUom,rlHigherUom;
    TextView tvActivityTitle,tvSpec, tvNoData,tvItemCode,tvItemName,tvVanStockHuomName,tvVanStockLuomName,tvVanStockHuomQty,tvVanStockLUomQty, tvTotalPc,tvMinVal,tvMaxVal,tvHSellingPrice;
    TextView tvHUomPriceRange,tvTotalAmount,tvSelHiCs,etHigherPrice,etCaseQty,tvLSellingPrice,tvLUomPriceRange,tvSelHiPc,etLowerPrice,etPieceQty,tvPriceUpdateRange;
    View albView;
    CardView cvCase,cvPiece;
    Button btnConfirm;
    String itemId,itemCode,itemName,Index,Type,sysHuomName,sysHuomId,sysHqty,sysLuom,sysLuomId,sysLqty,totalPiece,lowerUpc,higherUpc,
            isPage,vanStockHuom,vanStockLuom,vanStockHqty,vanStockLqty,totalCount,hLimit,lLimit,totEnteredPc,customerId,payType;
    Spinner spHigherUom,spLowerUom;
    double total;
    double csHuomHigherPercent=0.0,csHuomLowerPercent=0.0,csLuomHigherPercent=0.0,csLuomLowerPercent=0.0;
    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spLUomList = new ArrayList<>();
    SpinnerAdapterUOM spHUomAdapter;
    SpinnerAdapterUOM spLUomAdapter;
    ImageView rlHigherPlusIv,rlHigherMinusIv;
    ImageView rlLowerPlusIv,rlLowerMinusIv;
    boolean hUomFlag = false,lUomFlag=false;
    TextView tvHigherDelQty,tvHDelUom,tvLDelUom,tvLDelUomVal;
    TextView  tvTotalCaseQty , tvTotalPieceQty , tvTotalCount ;
    RelativeLayout rlHeaader;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem,sysHUomName,sysLUomName,sysHQty,sysLUom,sysLQty,approvalStatus;
    double hPrice,lPrice;
    String casePrice="0.00",piecePrice="0.00",caseQty="0",pieceQty="0";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_scheduled_return_request_woivmultipleuom);
            PriceChangeTempTableAdapter.init(this);
            getIntentValues();
            cast();
            initValuesToView();
            Listeners();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void Listeners() {
        try {
            rlBack.setOnClickListener(v -> {

                finish();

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
//                    etHigherPrice.setText("");
//                    etLowerPrice.setText("");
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
//                higherUpc = spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc();
//                csHuomHigherPercent = hPrice + ((hPrice * Double.parseDouble(hLimit)) / 100.00);
//                csHuomLowerPercent = hPrice - ((hPrice * Double.parseDouble(lLimit)) / 100.00);
//                tvHUomPriceRange.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHuomLowerPercent) + "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHuomHigherPercent)));
                    sysHuomId = spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID();
                    priceCalculation();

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
//                    etLowerPrice.setText("");
                        etPieceQty.setText(sysLqty);
                    }
                    double lPrice = Double.parseDouble(spLUomList.get(spLowerUom.getSelectedItemPosition()).getPrice());
                    tvLSellingPrice.setText(String.valueOf(lPrice));
//                lowerUpc = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUpc();
//                csLuomHigherPercent = lPrice + ((lPrice * Double.parseDouble(hLimit)) / 100.00);
//                csLuomLowerPercent = lPrice - ((lPrice * Double.parseDouble(lLimit)) / 100.00);
//                tvLUomPriceRange.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLuomLowerPercent) + "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLuomHigherPercent)));
                    priceCalculation();
                    sysLuomId = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID();

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            rlHigherPlusIv.setOnClickListener(v -> {
                etCaseQty.clearFocus();
                if (etCaseQty.getText().length() > 0) {
                    int val = Integer.parseInt(etCaseQty.getText().toString());
                    if (etPieceQty.getText().length() > 0) {
                        int pieceVal = Integer.parseInt(etPieceQty.getText().toString());
                        val = val + 1;
                        sysHqty = String.valueOf(val);
                        etCaseQty.setText(String.valueOf(val));

                    } else {
                        val = val + 1;
                        sysHqty = String.valueOf(val);
                        etCaseQty.setText(String.valueOf(val));

                    }
                    priceCalculation();

                } else {
                    if (etPieceQty.getText().length() > 0) {
                        int pieceVal = Integer.parseInt(etPieceQty.getText().toString());
//                    int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
                        sysHqty = "1";
                        etCaseQty.setText("1");
                    } else {
                        sysHqty = "1";
                        etCaseQty.setText("1");
                        int newVal = Integer.parseInt(etCaseQty.getText().toString());
                    }
                    priceCalculation();
                }
                updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());

                priceCalculation();


//            updateTotalPieces(etCaseQty.getText().toString(),etPieceQty.getText().toString());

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
//                    int pieceVsTot = Integer.parseInt(totalPiece) - (caseVal * Integer.parseInt(higherUpc));

                        val = val + 1;
                        sysLqty = String.valueOf(val);
                        etPieceQty.setText(String.valueOf(val));


                    } else {

                        val = val + 1;
                        sysLqty = String.valueOf(val);
                        etPieceQty.setText(String.valueOf(val));


                    }
                    priceCalculation();
                } else {
                    if (etCaseQty.getText().length() > 0) {
                        int caseVal = Integer.parseInt(etCaseQty.getText().toString());
//                    int pieceVsTot = Integer.parseInt(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
                        sysLqty = "1";
                        etPieceQty.setText(String.valueOf(1));

                    } else {
                        sysLqty = "1";
                        etPieceQty.setText(String.valueOf(1));
                        int newPieceVal = Integer.parseInt(etPieceQty.getText().toString());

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
//                        int VsPieceVal = Integer.parseInt(totalPiece) - (Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc));
                            sysLqty = etPieceQty.getText().toString();
                        }
                    }
                    priceCalculation();
                    updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());

                }
                // }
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
                            sysHqty = etCaseQty.getText().toString();

                        }

                    }
                    priceCalculation();
                    updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());

                }
            });
            btnConfirm.setOnClickListener(v -> {
                if (sysHUomName.equals("PCS")) {
                    sysLUomName = "PCS";
                    sysLqty = sysHqty;
                    sysHqty = "0";
                    sysHUomName = "PCS";
                }
                if (sysLUomName == null) {
                    sysLUomName = "PCS";
                    sysLqty = "0";
                }

                Intent intent = new Intent();
                intent.putExtra("Huom", sysHuomId);
                intent.putExtra("HuomVal", String.valueOf(sysHqty));
                intent.putExtra("Luom", sysLuomId);
                intent.putExtra("LuomVal", String.valueOf(sysLqty));
                intent.putExtra("Index", String.valueOf(Index));
                intent.putExtra("PrdId", itemId);
                intent.putExtra("DelHUomName", sysHUomName);
                intent.putExtra("DelLUomName", sysLUomName);
                intent.putExtra("hprice", casePrice);
                intent.putExtra("lprice", piecePrice);
                intent.putExtra("index", Index);
                setResult(RESULT_OK, intent);
                finish();

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
    private void priceCalculation() {
        try {
            double subTotal = 0.00;
            double vatPercent = 0.00;

            casePrice = tvHSellingPrice.getText().toString();
            piecePrice = tvLSellingPrice.getText().toString();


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
            double lineTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(caseQty) * Double.parseDouble(casePrice)) +
                    (Double.parseDouble(pieceQty) * Double.parseDouble(piecePrice))) + "");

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

    private void initValuesToView() {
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
            tvPriceUpdateRange.setText(getResources().getString(R.string.price_update_range) + getResources().getString(R.string.min) + " - " + lLimit + "%" + getResources().getString(R.string.max) + " - " + hLimit + "%");
            if (PriceChangeTempTableAdapter.IsUomExist(itemId, sysHuomId) > 0) {
                etHigherPrice.setText(PriceChangeTempTableAdapter.getNewPrice(itemId, sysHuomId));
            }
            if (PriceChangeTempTableAdapter.IsUomExist(itemId, sysLuomId) > 0) {
                etLowerPrice.setText(PriceChangeTempTableAdapter.getNewPrice(itemId, sysLuomId));
            }
//        if (Type.equals("Y")){
//            tvSpec.setVisibility(View.VISIBLE);
//            rlHeaader.setVisibility(View.VISIBLE);
//
//        }else{
//            tvSpec.setVisibility(View.GONE);
//            rlHeaader.setVisibility(View.GONE);
//
//        }
            uomList.clear();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(itemId));
            setHigherUomSpinner();
            updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());
            priceCalculation();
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

    }
    private void updateTotalPieces(String higherqty,String lowerQty){
        try {
            int totalQty = 0, totalQtyLower = 0;
            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
            if (!higherqty.equals("") && Integer.parseInt(higherqty) > 0) {
                totalQty = Integer.parseInt(higherqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId));


                tvTotalCaseQty.setVisibility(View.VISIBLE);

                tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - " + higherqty);
                sysHUomName = ItemsUOMTableAdapter.getSingleUomName(sysHuomId);

                if (sysHuomId.equals(uomId)) {

                    tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - " + higherqty);
                    sysHUomName = ItemsUOMTableAdapter.getSingleUomName(sysHuomId);
                } else {

                    tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - " + higherqty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + higherqty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            } else {
                tvTotalCaseQty.setVisibility(View.GONE);
            }
            if (!lowerQty.equals("") && Integer.parseInt(lowerQty) > 0) {
                totalQtyLower = Integer.parseInt(lowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId));


                tvTotalPieceQty.setVisibility(View.VISIBLE);
                sysLUomName = ItemsUOMTableAdapter.getSingleUomName(sysLuomId);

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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
//        totalCount1 = totalQty+totalQtyLower;
//        if(totalCount1>0){
//            tvTotalCount.setVisibility(View.VISIBLE);
//            tvTotalCount.setText("Total Qty - "+String.valueOf(totalCount1));
//        }
//        else {
//            tvTotalCount.setVisibility(View.GONE);
//        }
//
////        initItemsRecylerView(totalCount1);
//        Log.d("etHigherUom", String.valueOf(etCaseQty.getText()));
//        Log.d("etLowerUom", String.valueOf(etPieceQty.getText()));
//        if ((String.valueOf(etCaseQty.getText()).equals("0") || String.valueOf(etCaseQty.getText()).equals("")) && ( String.valueOf(etPieceQty.getText()).equals("") || String.valueOf(etPieceQty.getText()).equals("0")))
////            getItemData();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("ItemId")) {
            itemId = getIntent().getStringExtra("ItemId");
            itemCode = getIntent().getStringExtra("ItemCode");
            itemName = getIntent().getStringExtra("ItemName");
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
            total= getIntent().getDoubleExtra("total",0);

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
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
            tvTotalCaseQty = findViewById(R.id.tv_total_case_qty);
            tvTotalPieceQty = findViewById(R.id.tv_total_piece_qty);
            tvTotalCount = findViewById(R.id.tv_total_qty);
            tvSpec = findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvHigherDelQty = findViewById(R.id.tv_total_load_qty_Uom_count);
            tvHDelUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvLDelUom = findViewById(R.id.tv_total_load_qty_Uom1);
            tvLDelUomVal = findViewById(R.id.tv_total_load_qty_Uom_count1);
            rlHeaader = findViewById(R.id.layout9);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}