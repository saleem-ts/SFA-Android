package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.freegoodinvoice;

import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.freegoodinvoice.salesbatch.FreeGoodBatchActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.freegoodinvoice.salesserial.FreegoodSerialActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.ItemDetailActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesserial.SalesSerialActivity;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.loadindetails.DecimalDigitsInputFilter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.FOCTempBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FreeGoodTempBatchAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;

public class FreeGoodAdapter extends RecyclerView.Adapter<FreeGoodAdapter.ViewHolderItem> implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<SalesDetailDataModel> item_list;
    String isPage,cusId,payType;
    FreeGoodListener listener;
    Boolean isEditing = false;
    LanguageManager languageManager;
    boolean higher = false, lower = false;

    public FreeGoodAdapter(Context cContext, ArrayList<SalesDetailDataModel> item_list, String isPage,String cusId,String payType) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.isPage = isPage;
        this.cusId = cusId;
        this.payType = payType;
        this.listener = (FreeGoodListener) cContext;
        languageManager = new LanguageManager(cContext);
        RouteItemsSelUOMTableAdapter.init(cContext);
        StockBatchTableAdapter.init(cContext);
        SalesBatchTableAdapter.init(cContext);
        FreeGoodTempBatchAdapter.init(cContext);
        FOCTempBatchTableAdapter.init(cContext);
        ItemsUOMTableAdapter.init(cContext);
        RouteItemsTableAdapter.init(cContext);

    }

    public FreeGoodAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.free_good_adapter, parent, false);
        return new FreeGoodAdapter.ViewHolderItem(view, new FreeGoodAdapter.CustomTextWatcher(),cContext);
    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @SuppressLint("ResourceAsColor")
    public void onBindViewHolder(@NonNull FreeGoodAdapter.ViewHolderItem holder, int position) {

        try {

            SalesDetailDataModel model = item_list.get(position);
            holder.etAdjCaseQty.setText("");
            holder.etAdjPieceQty.setText("");
            if (languageManager.getLang().equals("en")) {
                holder.tvTotalPc.setText("(" + model.getTotalpcs() + " " + RouteItemsSelUOMTableAdapter.getMinUom(model.getItmId()) + ")");
                holder.tvTotalPcFoc.setText(model.getTotalpcsFoc() + " " + RouteItemsSelUOMTableAdapter.getMinUom(model.getItmId()) + ")");
            } else if (languageManager.getLang().equals("ar")) {
                holder.tvTotalPc.setText("(" + model.getTotalpcs() + " " + RouteItemsSelUOMTableAdapter.getMinUomAR(model.getItmId()) + ")");
                holder.tvTotalPcFoc.setText(model.getTotalpcsFoc() + " " + RouteItemsSelUOMTableAdapter.getMinUomAR(model.getItmId()) + ")");
            }

            holder.tvHigherUomNameFoc.setText(model.getHuomnameFoc());
            holder.tvLowerUomNameFoc.setText(model.getLuomnameFoc());
            holder.tvItemCode.setText(model.getItm_code());

//        model.setPiecePrice("0.00");
//        model.setLowerUpc("0");
//        model.setSelectedLowerUom("0");

            holder.tvItemName.setText(model.getItm_name());
            String weighingItem = model.getWeighingItem();
            if (weighingItem.equals("Y")) {
                holder.etAdjCaseQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                holder.etAdjCaseQty.setFilters(new InputFilter[]{
                        new DecimalDigitsInputFilter(true, Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
                });
                holder.etAdjPieceQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            } else {
                holder.etAdjCaseQty.setInputType(InputType.TYPE_CLASS_NUMBER);
                holder.etAdjPieceQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            }
            if (weighingItem.equals("Y")) {
                if (Double.parseDouble(model.getCaseQty()) > 0 || Double.parseDouble(model.getPieceQty()) > 0) {
                    holder.etAdjCaseQty.setText(model.getCaseQty());
                    holder.etAdjPieceQty.setText(model.getPieceQty());
                    if (model.getCaseQty().equals("0")) {
                        holder.etAdjCaseQty.setText("");
                    }
                    if (model.getPieceQty().equals("0")) {
                        holder.etAdjPieceQty.setText("");
                    }
                }
            } else {
                if (Integer.parseInt(model.getCaseQty()) > 0 || Integer.parseInt(model.getPieceQty()) > 0) {
                    holder.etAdjCaseQty.setText(model.getCaseQty());
                    holder.etAdjPieceQty.setText(model.getPieceQty());
                    if (model.getCaseQty().equals("0")) {
                        holder.etAdjCaseQty.setText("");
                    }
                    if (model.getPieceQty().equals("0")) {
                        holder.etAdjPieceQty.setText("");
                    }
                }
            }


//        if (model.getSpec().equals("Y")){
//            holder.tv_Batch.setVisibility(View.VISIBLE);
//        }
//        else{
//
//            holder.tv_Batch.setVisibility(View.GONE);
//        }

            if (model.getSpec().equals("Y")) {

                int batchcount = StockBatchTableAdapter.getBatchCount(model.getItmId(), "Y");

                if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {
                    holder.tv_Batch.setVisibility(View.VISIBLE);
                    holder.tv_Batch.setText(R.string.batch);
                    holder.tv_Batch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
                    holder.etAdjCaseQty.setEnabled(true);
                    holder.etAdjCaseQty.setFocusable(false);
                    holder.etAdjCaseQty.setClickable(true);
                    holder.etAdjPieceQty.setEnabled(true);
                    holder.etAdjPieceQty.setFocusable(false);
                    holder.etAdjPieceQty.setClickable(true);

//            holder.etAdjCaseQty.setEnabled(false);
//            holder.etAdjPieceQty.setEnabled(false);
                } else {
                    holder.tv_Batch.setVisibility(View.VISIBLE);
                    holder.tv_Batch.setText(R.string.batch);
                    holder.tv_Batch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
                    holder.etAdjCaseQty.setEnabled(true);
                    holder.etAdjCaseQty.setFocusable(true);
                    holder.etAdjCaseQty.setClickable(false);
                    holder.etAdjPieceQty.setEnabled(true);
                    holder.etAdjPieceQty.setFocusable(true);
                    holder.etAdjPieceQty.setClickable(false);
                }

            } else if (model.getSpec().equals("S")) {
                holder.tv_Batch.setVisibility(View.VISIBLE);
                holder.tv_Batch.setText(R.string.serial);
                holder.tv_Batch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
//            holder.etAdjCaseQty.setEnabled(false);
//            holder.etAdjPieceQty.setEnabled(false);
            } else {

                holder.tv_Batch.setVisibility(View.GONE);
                holder.etAdjCaseQty.setEnabled(true);
                holder.etAdjPieceQty.setEnabled(true);

            }

            holder.tvCsVanStock.setText(model.getHigherStockQty());
            holder.tvPcVanStock.setText(model.getLowerStockQty());
            holder.tvHigherUomName.setText(model.getHigherStockUOMname());
            holder.tvLowerUomName.setText(model.getLowerStockUOMname());
            holder.tvCaseElgQty.setText(model.getEcaseqty());
            holder.tvpieceElgQty.setText(model.getEpieceqty());
            if (weighingItem.equals("Y")) {
                double orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Double.parseDouble(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Double.parseDouble(model.getPieceQty())));
                item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
            } else {
                int orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
            }

            holder.ivCsPlus.setImageResource(R.drawable.plus);
            holder.ivCsMinus.setImageResource(R.drawable.minus);
            holder.ivPcPlus.setImageResource(R.drawable.plus);
            holder.ivPcMinus.setImageResource(R.drawable.minus);


            ///////////////////////////////////
            holder.spHigherUomList.clear();
            holder.spHigherUomList.addAll(model.getUomList());
            int posHigher = -1;
            for (int i = 0; i < holder.spHigherUomList.size(); i++) {
                if (holder.spHigherUomList.get(i).getUomID().equals(model.getSelectedHigherUom())) {
                    posHigher = i;
                }
            }
            holder.spHigherUomAdapter = new SpinnerAdapterUOM(cContext, holder.spHigherUomList);
            holder.spHigherUom.setAdapter(holder.spHigherUomAdapter);
            if (posHigher != -1) {
                holder.spHigherUom.setSelection(posHigher);
                model.setCasePrice(holder.spHigherUomList.get(posHigher).getPrice());
//            holder.casePrice.setText(model.getCasePrice());
                model.setHigherUpc(holder.spHigherUomList.get(posHigher).getUpc());
                model.setSelectedHigherUom(holder.spHigherUomList.get(posHigher).getUomID());
            } else {
                model.setCasePrice(holder.spHigherUomList.get(0).getPrice());
//            holder.casePrice.setText(model.getCasePrice());
                model.setHigherUpc(holder.spHigherUomList.get(0).getUpc());
                model.setSelectedHigherUom(holder.spHigherUomList.get(0).getUomID());
            }
            holder.etAdjCaseQty.setText(model.getCaseQty());


            holder.spLowerUomList.clear();
            holder.spLowerUomList.addAll(getLowerUomList(model.getUomList(), model.getHigherUpc()));
            holder.spHigherUom.setAdapter(holder.spHigherUomAdapter);
            if (posHigher != -1) {
                holder.spHigherUom.setSelection(posHigher);
                model.setCasePrice(holder.spHigherUomList.get(posHigher).getPrice());
//            holder.casePrice.setText(model.getCasePrice());
                model.setHigherUpc(holder.spHigherUomList.get(posHigher).getUpc());
                model.setSelectedHigherUom(holder.spHigherUomList.get(posHigher).getUomID());
            } else {
                model.setCasePrice(holder.spHigherUomList.get(0).getPrice());
//            holder.casePrice.setText(model.getCasePrice());
                model.setHigherUpc(holder.spHigherUomList.get(0).getUpc());
                model.setSelectedHigherUom(holder.spHigherUomList.get(0).getUomID());
            }
            if (holder.spLowerUomList.size() == 0) {
//            model.setPiecePrice("0.00");
//            holder.piecePrice.setText(model.getPiecePrice());
                model.setPieceQty("0");
                holder.etAdjPieceQty.setText(model.getPieceQty());
                model.setLowerUpc("0");
                model.setSelectedLowerUom("0");
                holder.spLowerUomAdapter = new SpinnerAdapterUOM(cContext, holder.spLowerUomList);
                holder.spLowerUom.setAdapter(holder.spLowerUomAdapter);
                disableView(holder.llLowerUomView);
            } else {
                enableView(holder.llLowerUomView);
                int posLower = -1;
                for (int i = 0; i < holder.spLowerUomList.size(); i++) {
                    if (holder.spLowerUomList.get(i).getUomID().equals(model.getSelectedLowerUom())) {
                        posLower = i;
                    }
                }
                holder.spLowerUomAdapter = new SpinnerAdapterUOM(cContext, holder.spLowerUomList);
                holder.spLowerUom.setAdapter(holder.spLowerUomAdapter);
                if (posLower != -1) {
                    holder.spLowerUom.setSelection(posLower);
                    model.setPiecePrice(holder.spLowerUomList.get(posLower).getPrice());
//                holder.piecePrice.setText(holder.spLowerUomList.get(posLower).getPrice());
                    model.setLowerUpc(holder.spLowerUomList.get(posLower).getUpc());
                    model.setSelectedLowerUom(holder.spLowerUomList.get(posLower).getUomID());
                } else {
                    model.setPiecePrice(holder.spLowerUomList.get(0).getPrice());
//                holder.piecePrice.setText(holder.spLowerUomList.get(0).getPrice());
                    model.setLowerUpc(holder.spLowerUomList.get(0).getUpc());
                    model.setSelectedLowerUom(holder.spLowerUomList.get(0).getUomID());
                }
                holder.etAdjPieceQty.setText(model.getPieceQty());
            }


            holder.liCsPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {

                        double priceH = 0.0;
                        try {
                            priceH = Double.parseDouble(model.getCasePrice());
                        } catch (Exception ignored) {
                        }
                        if (priceH > 0) {
                            if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("Y")) {
                                int batchcount = StockBatchTableAdapter.getBatchCount(model.getItmId(), "Y");
                                if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {

                                    Intent intent = new Intent(cContext, FreeGoodBatchActivity.class);
                                    intent.putExtra("ItemId", model.getItmId());
                                    intent.putExtra("ItemCode", model.getItm_code());
                                    intent.putExtra("ItemName", model.getItm_name());
                                    intent.putExtra("ItemDesc", "");
                                    intent.putExtra("Type", RouteItemsTableAdapter.getSpecFromCode(model.getItm_code()).equals("Y"));
                                    intent.putExtra("Index", String.valueOf(model.getIndex()));
                                    intent.putExtra("dspId", "");
                                    intent.putExtra("weighingItem", model.getWeighingItem());
                                    intent.putExtra("sysHuomName", model.getHuomname());
                                    intent.putExtra("sysHuomNameFOC", model.getHuomnameFoc());
                                    intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                                    intent.putExtra("sysHQty", model.getCaseQty());
                                    intent.putExtra("sysLuom", model.getLuomname());
                                    intent.putExtra("sysLuomFOC", model.getLuomnameFoc());
                                    intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                                    intent.putExtra("sysLQty", model.getPieceQty());
                                    intent.putExtra("totalPiece", model.getTotalpcs());

                                    intent.putExtra("lowerUpc", model.getLowerUpc());
                                    intent.putExtra("higherUpc", model.getHigherUpc());

                                    intent.putExtra("isPage", isPage);
                                    intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                                    intent.putExtra("ApprovalStatus", "");
                                    intent.putExtra("lineNumber", "");
                                    intent.putExtra("reasonId", "0");

                                    intent.putExtra("HStokId", model.getHStkUOMid());
                                    intent.putExtra("HStokName", model.getHigherStockUOMname());
                                    intent.putExtra("HStock", model.getHigherStockQty());
                                    intent.putExtra("LStokId", model.getLStkUOMid());
                                    intent.putExtra("LStokName", model.getLowerStockUOMname());
                                    intent.putExtra("LStock", model.getLowerStockQty());

                                    //intent.putExtra("status",model.getStatus());
                                    ((FreeGoodActivity) cContext).startActivityForResult(intent, 1);
                                } else {
                                    handleCsPlusIvClick1(holder, position, model);

                                }
                            } else if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("S")) {
                                Intent intent;
                                //  intent = new Intent(cContext, ItemDetailActivity.class);
                                intent = new Intent(cContext, FreegoodSerialActivity.class);
                                intent.putExtra("ItemId", model.getItmId());
                                intent.putExtra("ItemCode", model.getItm_code());
                                intent.putExtra("ItemName", model.getItm_name());
                                intent.putExtra("item_image", model.getPrd_image());
                                intent.putExtra("ItemDesc", "");
                                intent.putExtra("Type", model.getSpec());
                                intent.putExtra("Index", String.valueOf(model.getIndex()));
                                intent.putExtra("dspId", "");
                                intent.putExtra("weighingItem", model.getWeighingItem());
                                intent.putExtra("sysHuomName", model.getHuomname());
                                intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                                intent.putExtra("sysHQty", model.getCaseQty());
                                intent.putExtra("sysLuom", model.getLuomname());
                                intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                                intent.putExtra("sysLQty", model.getPieceQty());
                                intent.putExtra("totalPiece", model.getTotalpcs());
                                intent.putExtra("lowerUpc", model.getLowerUpc());
                                intent.putExtra("higherUpc", model.getHigherUpc());
                                intent.putExtra("isPage", isPage);
                                intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                                intent.putExtra("vanStockHuom", model.getHuomname());
                                intent.putExtra("vanStockLuom", model.getLuomname());
                                intent.putExtra("vanStockHqty", model.getCaseVanStock());
                                intent.putExtra("vanStockLqty", model.getPieceVanStock());
//                        intent.putExtra("totalCount", holder.totPc.getText().toString());
//                        intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                                intent.putExtra("customerId", cusId);
                                intent.putExtra("payType", payType);

                                intent.putExtra("totalCount", model.getTotalpcs());
                                intent.putExtra("HStokId", model.getHStkUOMid());
                                intent.putExtra("HStokName", model.getHigherStockUOMname());
                                intent.putExtra("HStock", model.getHigherStockQty());
                                intent.putExtra("LStokId", model.getLStkUOMid());
                                intent.putExtra("LStokName", model.getLowerStockUOMname());
                                intent.putExtra("LStock", model.getLowerStockQty());

                                int orderedQty3 = 0;
                                try {
                                    orderedQty3 = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                                } catch (Exception ex) {
                                }
                                intent.putExtra("totEnteredPc", String.valueOf(orderedQty3));
                                intent.putExtra("isPage", isPage);
                                intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                                intent.putExtra("ApprovalStatus", "");
                                intent.putExtra("lineNumber", "");
                                intent.putExtra("reasonId", "0");
                                intent.putExtra("mustsell", model.getIs_mus_sell_item());
                                intent.putExtra("promo", model.getIs_promotion());
                                intent.putExtra("HStokId", model.getHStkUOMid());
                                intent.putExtra("HStokName", model.getHigherStockUOMname());
                                intent.putExtra("HStock", model.getHigherStockQty());
                                intent.putExtra("LStokId", model.getLStkUOMid());
                                intent.putExtra("LStokName", model.getLowerStockUOMname());
                                intent.putExtra("LStock", model.getLowerStockQty());
                                //intent.putExtra("status",model.getStatus());
                                ((FreeGoodActivity) cContext).startActivityForResult(intent, 1);
                            } else {
                                holder.ivCsPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                                holder.etAdjCaseQty.clearFocus();

                                if (model.getWeighingItem().equals("Y")) {
                                    double val = 0.0;
                                    try {
                                        if (holder.etAdjCaseQty.getText().length() > 0) {
                                            val = Double.parseDouble(holder.etAdjCaseQty.getText().toString());
                                        }
                                    } catch (NumberFormatException e) { val = 0.0; }
                                    double pieceQty = 0.0;
                                    try {
                                        if (holder.etAdjPieceQty.getText().length() > 0) {
                                            pieceQty = Double.parseDouble(holder.etAdjPieceQty.getText().toString());
                                        }
                                    } catch (NumberFormatException e) { pieceQty = 0.0; }
                                    // Parse UPCs and Limits
                                    double higherUpc = Double.parseDouble(model.getHigherUpc());
                                    double lowerUpc = Double.parseDouble(model.getLowerUpc());
                                    double totalPcs = Double.parseDouble(model.getTotalpcs());
                                    double totalPcsFoc = Double.parseDouble(model.getTotalpcsFoc());
                                    // Calculate remaining capacity in pieces
                                    double usedPcsByPiece = pieceQty * lowerUpc;
                                    double limitPcs = Math.min(totalPcs, totalPcsFoc);
                                    double remainingPcs = limitPcs - usedPcsByPiece;
                                    // Calculate max allowed cases
                                    double maxCases = remainingPcs / higherUpc;
                                    // Round down to 3 decimal places
                                    maxCases = Math.floor(maxCases * 1000.0) / 1000.0;
                                    if (val + 1 <= maxCases) {
                                        val = val + 1;
                                        holder.etAdjCaseQty.setText(String.valueOf(val));
                                    } else {
                                        // Gap Filling: If we can't add 1, fill to the max possible
                                        if (maxCases > val) {
                                            holder.etAdjCaseQty.setText(String.valueOf(maxCases));
                                        }
                                    }
                                } else {
                                    // Logic for Non-Weighing (Integer) items
                                    int val = 0;
                                    try {
                                        if (holder.etAdjCaseQty.getText().length() > 0)
                                            val = Integer.parseInt(holder.etAdjCaseQty.getText().toString());
                                    } catch (NumberFormatException e) { val = 0; }
                                    int pieceQty = 0;
                                    try {
                                        if (holder.etAdjPieceQty.getText().length() > 0)
                                            pieceQty = Integer.parseInt(holder.etAdjPieceQty.getText().toString());
                                    } catch (NumberFormatException e) { pieceQty = 0; }
                                    int higherUpc = Integer.parseInt(model.getHigherUpc());
                                    int lowerUpc = Integer.parseInt(model.getLowerUpc());
                                    int totalPcs = Integer.parseInt(model.getTotalpcs());
                                    int totalPcsFoc = Integer.parseInt(model.getTotalpcsFoc());
                                    int usedPcsByPiece = pieceQty * lowerUpc;
                                    int limitPcs = Math.min(totalPcs, totalPcsFoc);
                                    int remainingPcs = limitPcs - usedPcsByPiece;
                                    int maxCases = remainingPcs / higherUpc;
                                    if (val + 1 <= maxCases) {
                                        val = val + 1;
                                        holder.etAdjCaseQty.setText(String.valueOf(val));
                                    } else {
                                        if (maxCases > val) {
                                            holder.etAdjCaseQty.setText(String.valueOf(maxCases));
                                        }
                                    }
                                }

                                isEditing = false;
                                if (holder.etAdjCaseQty.getText().toString().equals("")) {
                                    item_list.get(position).setCaseQty("0");
                                } else {
                                    item_list.get(position).setCaseQty(holder.etAdjCaseQty.getText().toString());
                                }

                                // Update Odd Total Qty model logic...
                                if (model.getWeighingItem().equals("Y")) {
                                    double orderedQty = 0;
                                    try {
                                        orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Double.parseDouble(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Double.parseDouble(model.getPieceQty())));
                                    } catch (Exception ex) {}
                                    model.setOdd_TotalQty(String.valueOf(orderedQty));
                                } else {
                                    int orderedQty = 0;
                                    try {
                                        orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                                    } catch (Exception ex) {}
                                    model.setOdd_TotalQty(String.valueOf(orderedQty));
                                }
                                notifyItemChanged(position);
                                listener.PlusPressed(position);
                            }

                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.price_is_zero),
                                    "", cContext.getResources().getString(R.string.ok), "", "");
                        }
                    }


                }
            });
            holder.liPcPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        double priceL = 0.0;

                        try {
                            priceL = Double.parseDouble(model.getPiecePrice());
                        } catch (Exception ignored) {
                        }
                        if (priceL > 0) {
                            if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("Y")) {
                                int batchcount = StockBatchTableAdapter.getBatchCount(model.getItmId(), "Y");

                                if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {
                                    Intent intent = new Intent(cContext, FreeGoodBatchActivity.class);
                                    intent.putExtra("ItemId", model.getItmId());
                                    intent.putExtra("ItemCode", model.getItm_code());
                                    intent.putExtra("ItemName", model.getItm_name());
                                    intent.putExtra("ItemDesc", "");
                                    intent.putExtra("Type", RouteItemsTableAdapter.getSpecFromCode(model.getItm_code()).equals("Y"));
                                    intent.putExtra("Index", String.valueOf(model.getIndex()));
                                    intent.putExtra("dspId", "");
                                    intent.putExtra("weighingItem", model.getWeighingItem());
                                    intent.putExtra("sysHuomName", model.getHuomname());
                                    intent.putExtra("sysHuomNameFOC", model.getHuomnameFoc());
                                    intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                                    intent.putExtra("sysHQty", model.getCaseQty());
                                    intent.putExtra("sysLuom", model.getLuomname());
                                    intent.putExtra("sysLuomFOC", model.getLuomnameFoc());
                                    intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                                    intent.putExtra("sysLQty", model.getPieceQty());
                                    intent.putExtra("totalPiece", model.getTotalpcs());

                                    intent.putExtra("lowerUpc", model.getLowerUpc());
                                    intent.putExtra("higherUpc", model.getHigherUpc());

                                    intent.putExtra("isPage", isPage);
                                    intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                                    intent.putExtra("ApprovalStatus", "");
                                    intent.putExtra("lineNumber", "");
                                    intent.putExtra("reasonId", "0");
                                    intent.putExtra("HStokId", model.getHStkUOMid());
                                    intent.putExtra("HStokName", model.getHigherStockUOMname());
                                    intent.putExtra("HStock", model.getHigherStockQty());
                                    intent.putExtra("LStokId", model.getLStkUOMid());
                                    intent.putExtra("LStokName", model.getLowerStockUOMname());
                                    intent.putExtra("LStock", model.getLowerStockQty());

                                    //intent.putExtra("status",model.getStatus());
                                    ((FreeGoodActivity) cContext).startActivityForResult(intent, 1);
                                } else {
                                    handlePcPlusIvClick1(holder, position, model);

                                }
                            } else if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("S")) {
                                Intent intent;
                                //  intent = new Intent(cContext, ItemDetailActivity.class);
                                intent = new Intent(cContext, FreegoodSerialActivity.class);
                                intent.putExtra("ItemId", model.getItmId());
                                intent.putExtra("ItemCode", model.getItm_code());
                                intent.putExtra("ItemName", model.getItm_name());
                                intent.putExtra("item_image", model.getPrd_image());
                                intent.putExtra("ItemDesc", "");
                                intent.putExtra("Type", model.getSpec());
                                intent.putExtra("Index", String.valueOf(model.getIndex()));
                                intent.putExtra("dspId", "");
                                intent.putExtra("weighingItem", model.getWeighingItem());
                                intent.putExtra("sysHuomName", model.getHuomname());
                                intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                                intent.putExtra("sysHQty", model.getCaseQty());
                                intent.putExtra("sysLuom", model.getLuomname());
                                intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                                intent.putExtra("sysLQty", model.getPieceQty());
                                intent.putExtra("totalPiece", model.getTotalpcs());
                                intent.putExtra("lowerUpc", model.getLowerUpc());
                                intent.putExtra("higherUpc", model.getHigherUpc());
                                intent.putExtra("isPage", isPage);
                                intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                                intent.putExtra("vanStockHuom", model.getHuomname());
                                intent.putExtra("vanStockLuom", model.getLuomname());
                                intent.putExtra("vanStockHqty", model.getCaseVanStock());
                                intent.putExtra("vanStockLqty", model.getPieceVanStock());
//                        intent.putExtra("totalCount", holder.totPc.getText().toString());
//                        intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                                intent.putExtra("customerId", cusId);
                                intent.putExtra("payType", payType);

                                intent.putExtra("totalCount", model.getTotalpcs());
                                int orderedQty3 = 0;
                                try {
                                    orderedQty3 = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                                } catch (Exception ex) {
                                }
                                intent.putExtra("totEnteredPc", String.valueOf(orderedQty3));
                                intent.putExtra("isPage", isPage);
                                intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                                intent.putExtra("ApprovalStatus", "");
                                intent.putExtra("lineNumber", "");
                                intent.putExtra("reasonId", "0");
                                intent.putExtra("mustsell", model.getIs_mus_sell_item());
                                intent.putExtra("promo", model.getIs_promotion());
                                intent.putExtra("HStokId", model.getHStkUOMid());
                                intent.putExtra("HStokName", model.getHigherStockUOMname());
                                intent.putExtra("HStock", model.getHigherStockQty());
                                intent.putExtra("LStokId", model.getLStkUOMid());
                                intent.putExtra("LStokName", model.getLowerStockUOMname());
                                intent.putExtra("LStock", model.getLowerStockQty());
                                //intent.putExtra("status",model.getStatus());
                                ((FreeGoodActivity) cContext).startActivityForResult(intent, 1);
                            } else {
//
                                holder.ivPcPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                                holder.etAdjPieceQty.clearFocus();
                                Log.d("qtylower", model.getLowerUpc());

                                if (holder.etAdjPieceQty.getText().length() > 0) {
                                    int val = Integer.parseInt(holder.etAdjPieceQty.getText().toString());
                                    if (holder.etAdjCaseQty.getText().length() > 0) {
                                        int caseVal = Integer.parseInt(holder.etAdjCaseQty.getText().toString());
                                        int pieceVsTot = Integer.parseInt(model.getTotalpcs()) - (caseVal * Integer.parseInt(model.getHigherUpc()));
                                        int pieceFgTot = Integer.parseInt(model.getTotalpcsFoc()) - (caseVal * Integer.parseInt(model.getHigherUpc()));
                                        if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(model.getLowerUpc())) <= pieceVsTot) &&
                                                ((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(model.getLowerUpc())) <= pieceFgTot)) {
                                            val = val + 1;
                                            holder.etAdjPieceQty.setText(String.valueOf(val));
                                        }
                                    } else {
                                        if ((Integer.parseInt(String.valueOf(val)) < Integer.parseInt(model.getTotalpcs())) &&
                                                (Integer.parseInt(String.valueOf(val)) < Integer.parseInt(model.getTotalpcsFoc()))) {
                                            val = val + 1;
                                            holder.etAdjPieceQty.setText(String.valueOf(val));
                                        }
                                    }
//
                                } else {

                                    holder.etAdjPieceQty.setText(String.valueOf(1));
                                    int newPieceVal = Integer.parseInt(holder.etAdjPieceQty.getText().toString());
                                    if (((Integer.parseInt(String.valueOf(newPieceVal + 1)) * Integer.parseInt(model.getLowerUpc())) <= Integer.parseInt(model.getTotalpcs())) &&
                                            ((Integer.parseInt(String.valueOf(newPieceVal + 1)) * Integer.parseInt(model.getLowerUpc())) <= Integer.parseInt(model.getTotalpcsFoc()))) {
                                    } else {
                                        holder.etAdjPieceQty.setText("");
                                    }
                                }
                                isEditing = false;
                                if (holder.etAdjPieceQty.getText().toString().equals("")) {
                                    item_list.get(position).setPieceQty("0");
                                } else {
                                    item_list.get(position).setPieceQty(holder.etAdjPieceQty.getText().toString());
                                }
                                notifyItemChanged(position);
                                //  listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                                listener.PlusPressed(position);
                            }
                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.price_is_zero),
                                    "", cContext.getResources().getString(R.string.ok), "", "");
                        }
                    }

                }
            });
            holder.ivPcPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        double priceL = 0.0;

                        try {
                            priceL = Double.parseDouble(model.getPiecePrice());
                        } catch (Exception ignored) {
                        }
                        if (priceL > 0) {

                            if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("Y")) {
                                int batchcount = StockBatchTableAdapter.getBatchCount(model.getItmId(), "Y");

                                if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {

                                    Intent intent = new Intent(cContext, FreeGoodBatchActivity.class);
                                    intent.putExtra("ItemId", model.getItmId());
                                    intent.putExtra("ItemCode", model.getItm_code());
                                    intent.putExtra("ItemName", model.getItm_name());
                                    intent.putExtra("ItemDesc", "");
                                    intent.putExtra("Type", RouteItemsTableAdapter.getSpecFromCode(model.getItm_code()).equals("Y"));
                                    intent.putExtra("Index", String.valueOf(model.getIndex()));
                                    intent.putExtra("dspId", "");
                                    intent.putExtra("weighingItem", model.getWeighingItem());
                                    intent.putExtra("sysHuomName", model.getHuomname());
                                    intent.putExtra("sysHuomNameFOC", model.getHuomnameFoc());
                                    intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                                    intent.putExtra("sysHQty", model.getCaseQty());
                                    intent.putExtra("sysLuom", model.getLuomname());
                                    intent.putExtra("sysLuomFOC", model.getLuomnameFoc());
                                    intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                                    intent.putExtra("sysLQty", model.getPieceQty());
                                    intent.putExtra("totalPiece", model.getTotalpcs());

                                    intent.putExtra("lowerUpc", model.getLowerUpc());
                                    intent.putExtra("higherUpc", model.getHigherUpc());

                                    intent.putExtra("isPage", isPage);
                                    intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                                    intent.putExtra("ApprovalStatus", "");
                                    intent.putExtra("lineNumber", "");
                                    intent.putExtra("reasonId", "0");
                                    intent.putExtra("HStokId", model.getHStkUOMid());
                                    intent.putExtra("HStokName", model.getHigherStockUOMname());
                                    intent.putExtra("HStock", model.getHigherStockQty());
                                    intent.putExtra("LStokId", model.getLStkUOMid());
                                    intent.putExtra("LStokName", model.getLowerStockUOMname());
                                    intent.putExtra("LStock", model.getLowerStockQty());

                                    //intent.putExtra("status",model.getStatus());
                                    ((FreeGoodActivity) cContext).startActivityForResult(intent, 1);
                                } else {
                                    handlePcPlusIvClick1(holder, position, model);

                                }

                            } else if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("S")) {
                                Intent intent;
                                //  intent = new Intent(cContext, ItemDetailActivity.class);
                                intent = new Intent(cContext, FreegoodSerialActivity.class);
                                intent.putExtra("ItemId", model.getItmId());
                                intent.putExtra("ItemCode", model.getItm_code());
                                intent.putExtra("ItemName", model.getItm_name());
                                intent.putExtra("item_image", model.getPrd_image());
                                intent.putExtra("ItemDesc", "");
                                intent.putExtra("Type", model.getSpec());
                                intent.putExtra("Index", String.valueOf(model.getIndex()));
                                intent.putExtra("dspId", "");
                                intent.putExtra("weighingItem", model.getWeighingItem());
                                intent.putExtra("sysHuomName", model.getHuomname());
                                intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                                intent.putExtra("sysHQty", model.getCaseQty());
                                intent.putExtra("sysLuom", model.getLuomname());
                                intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                                intent.putExtra("sysLQty", model.getPieceQty());
                                intent.putExtra("totalPiece", model.getTotalpcs());
                                intent.putExtra("lowerUpc", model.getLowerUpc());
                                intent.putExtra("higherUpc", model.getHigherUpc());
                                intent.putExtra("isPage", isPage);
                                intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                                intent.putExtra("vanStockHuom", model.getHuomname());
                                intent.putExtra("vanStockLuom", model.getLuomname());
                                intent.putExtra("vanStockHqty", model.getCaseVanStock());
                                intent.putExtra("vanStockLqty", model.getPieceVanStock());
//                        intent.putExtra("totalCount", holder.totPc.getText().toString());
//                        intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                                intent.putExtra("customerId", cusId);
                                intent.putExtra("payType", payType);

                                intent.putExtra("totalCount", model.getTotalpcs());
                                int orderedQty3 = 0;
                                try {
                                    orderedQty3 = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                                } catch (Exception ex) {
                                }
                                intent.putExtra("totEnteredPc", String.valueOf(orderedQty3));
                                intent.putExtra("isPage", isPage);
                                intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                                intent.putExtra("ApprovalStatus", "");
                                intent.putExtra("lineNumber", "");
                                intent.putExtra("reasonId", "0");
                                intent.putExtra("mustsell", model.getIs_mus_sell_item());
                                intent.putExtra("promo", model.getIs_promotion());
                                intent.putExtra("HStokId", model.getHStkUOMid());
                                intent.putExtra("HStokName", model.getHigherStockUOMname());
                                intent.putExtra("HStock", model.getHigherStockQty());
                                intent.putExtra("LStokId", model.getLStkUOMid());
                                intent.putExtra("LStokName", model.getLowerStockUOMname());
                                intent.putExtra("LStock", model.getLowerStockQty());
                                intent.putExtra("HStokId", model.getHStkUOMid());
                                intent.putExtra("HStokName", model.getHigherStockUOMname());
                                intent.putExtra("HStock", model.getHigherStockQty());
                                intent.putExtra("LStokId", model.getLStkUOMid());
                                intent.putExtra("LStokName", model.getLowerStockUOMname());
                                intent.putExtra("LStock", model.getLowerStockQty());
                                //intent.putExtra("status",model.getStatus());
                                ((FreeGoodActivity) cContext).startActivityForResult(intent, 1);
                            } else {
//
                                holder.ivPcPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                                holder.etAdjPieceQty.clearFocus();
                                Log.d("qtylower", model.getLowerUpc());

                                if (holder.etAdjPieceQty.getText().length() > 0) {
                                    int val = Integer.parseInt(holder.etAdjPieceQty.getText().toString());
                                    if (holder.etAdjCaseQty.getText().length() > 0) {
                                        int caseVal = Integer.parseInt(holder.etAdjCaseQty.getText().toString());
                                        int pieceVsTot = Integer.parseInt(model.getTotalpcs()) - (caseVal * Integer.parseInt(model.getHigherUpc()));
                                        int pieceFgTot = Integer.parseInt(model.getTotalpcsFoc()) - (caseVal * Integer.parseInt(model.getHigherUpc()));
                                        if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(model.getLowerUpc())) <= pieceVsTot) &&
                                                ((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(model.getLowerUpc())) <= pieceFgTot)) {
                                            val = val + 1;
                                            holder.etAdjPieceQty.setText(String.valueOf(val));
                                        }
                                    } else {
                                        if ((Integer.parseInt(String.valueOf(val)) < Integer.parseInt(model.getTotalpcs())) &&
                                                (Integer.parseInt(String.valueOf(val)) < Integer.parseInt(model.getTotalpcsFoc()))) {
                                            val = val + 1;
                                            holder.etAdjPieceQty.setText(String.valueOf(val));
                                        }
                                    }
//
                                } else {

                                    holder.etAdjPieceQty.setText(String.valueOf(1));
                                    int newPieceVal = Integer.parseInt(holder.etAdjPieceQty.getText().toString());
                                    if (((Integer.parseInt(String.valueOf(newPieceVal + 1)) * Integer.parseInt(model.getLowerUpc())) <= Integer.parseInt(model.getTotalpcs())) &&
                                            ((Integer.parseInt(String.valueOf(newPieceVal + 1)) * Integer.parseInt(model.getLowerUpc())) <= Integer.parseInt(model.getTotalpcsFoc()))) {
                                    } else {
                                        holder.etAdjPieceQty.setText("");
                                    }
                                }
                                isEditing = false;
                                if (holder.etAdjPieceQty.getText().toString().equals("")) {
                                    item_list.get(position).setPieceQty("0");
                                } else {
                                    item_list.get(position).setPieceQty(holder.etAdjPieceQty.getText().toString());
                                }
                                notifyItemChanged(position);
                                //  listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                                listener.PlusPressed(position);
                            }
                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.price_is_zero),
                                    "", cContext.getResources().getString(R.string.ok), "", "");
                        }
                    }

                }
            });
            holder.liCsMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("Y")) {
                        int batchcount = StockBatchTableAdapter.getBatchCount(model.getItmId(), "Y");

                        if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {

                            Intent intent = new Intent(cContext, FreeGoodBatchActivity.class);
                            intent.putExtra("ItemId", model.getItmId());
                            intent.putExtra("ItemCode", model.getItm_code());
                            intent.putExtra("ItemName", model.getItm_name());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", RouteItemsTableAdapter.getSpecFromCode(model.getItm_code()).equals("Y"));
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", "");
                            intent.putExtra("weighingItem", model.getWeighingItem());
                            intent.putExtra("sysHuomName", model.getHuomname());
                            intent.putExtra("sysHuomNameFOC", model.getHuomnameFoc());
                            intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                            intent.putExtra("sysHQty", model.getCaseQty());
                            intent.putExtra("sysLuom", model.getLuomname());
                            intent.putExtra("sysLuomFOC", model.getLuomnameFoc());
                            intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                            intent.putExtra("sysLQty", model.getPieceQty());
                            intent.putExtra("totalPiece", model.getTotalpcs());

                            intent.putExtra("lowerUpc", model.getLowerUpc());
                            intent.putExtra("higherUpc", model.getHigherUpc());

                            intent.putExtra("isPage", isPage);
                            intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("HStokId", model.getHStkUOMid());
                            intent.putExtra("HStokName", model.getHigherStockUOMname());
                            intent.putExtra("HStock", model.getHigherStockQty());
                            intent.putExtra("LStokId", model.getLStkUOMid());
                            intent.putExtra("LStokName", model.getLowerStockUOMname());
                            intent.putExtra("LStock", model.getLowerStockQty());

                            //intent.putExtra("status",model.getStatus());
                            ((FreeGoodActivity) cContext).startActivityForResult(intent, 1);
                        } else {
                            handleCsMinusIvClick1
                                    (holder, position, model);

                        }
                    } else if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("S")) {
                        Intent intent;
                        //  intent = new Intent(cContext, ItemDetailActivity.class);
                        intent = new Intent(cContext, FreegoodSerialActivity.class);
                        intent.putExtra("ItemId", model.getItmId());
                        intent.putExtra("ItemCode", model.getItm_code());
                        intent.putExtra("ItemName", model.getItm_name());
                        intent.putExtra("item_image", model.getPrd_image());
                        intent.putExtra("ItemDesc", "");
                        intent.putExtra("Type", model.getSpec());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId", "");
                        intent.putExtra("weighingItem", model.getWeighingItem());
                        intent.putExtra("sysHuomName", model.getHuomname());
                        intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                        intent.putExtra("sysHQty", model.getCaseQty());
                        intent.putExtra("sysLuom", model.getLuomname());
                        intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                        intent.putExtra("sysLQty", model.getPieceQty());
                        intent.putExtra("totalPiece", model.getTotalpcs());
                        intent.putExtra("lowerUpc", model.getLowerUpc());
                        intent.putExtra("higherUpc", model.getHigherUpc());
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                        intent.putExtra("vanStockHuom", model.getHuomname());
                        intent.putExtra("vanStockLuom", model.getLuomname());
                        intent.putExtra("vanStockHqty", model.getCaseVanStock());
                        intent.putExtra("vanStockLqty", model.getPieceVanStock());
//                        intent.putExtra("totalCount", holder.totPc.getText().toString());
//                        intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                        intent.putExtra("customerId", cusId);
                        intent.putExtra("payType", payType);

                        intent.putExtra("totalCount", model.getTotalpcs());
                        int orderedQty3 = 0;
                        try {
                            orderedQty3 = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                        } catch (Exception ex) {
                        }
                        intent.putExtra("totEnteredPc", String.valueOf(orderedQty3));
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                        intent.putExtra("ApprovalStatus", "");
                        intent.putExtra("lineNumber", "");
                        intent.putExtra("reasonId", "0");
                        intent.putExtra("mustsell", model.getIs_mus_sell_item());
                        intent.putExtra("promo", model.getIs_promotion());
                        intent.putExtra("HStokId", model.getHStkUOMid());
                        intent.putExtra("HStokName", model.getHigherStockUOMname());
                        intent.putExtra("HStock", model.getHigherStockQty());
                        intent.putExtra("LStokId", model.getLStkUOMid());
                        intent.putExtra("LStokName", model.getLowerStockUOMname());
                        intent.putExtra("LStock", model.getLowerStockQty());
                        //intent.putExtra("status",model.getStatus());
                        ((FreeGoodActivity) cContext).startActivityForResult(intent, 1);
                    } else {
//
                        holder.etAdjCaseQty.clearFocus();
                        if (holder.etAdjCaseQty.getText().length() > 0) {
                            if (model.getWeighingItem().equals("Y")) {
                                double val = 0.0;
                                try {
                                    if (holder.etAdjCaseQty.getText().length() > 0) {
                                        val = Double.parseDouble(holder.etAdjCaseQty.getText().toString());
                                    }
                                } catch (NumberFormatException e) { val = 0.0; }
//                                double val = Double.parseDouble(holder.etAdjCaseQty.getText().toString());
                                if (val > 0) {
                                    holder.ivCsMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                                    val = val - 1;
//                                    if (val == 0) {
//                                        holder.etAdjCaseQty.setText("");
//                                    } else {
//                                        holder.etAdjCaseQty.setText(String.valueOf(val));
//                                    }
                                    if (val <= 0) {
                                        holder.etAdjCaseQty.setText("0");
                                        val=0;

                                    } else {
                                        holder.etAdjCaseQty.setText(String.valueOf(val));
                                    }

                                    isEditing = false;
                                    item_list.get(position).setCaseQty(String.valueOf(val));
                                    notifyItemChanged(position);
//                        listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                                    listener.PlusPressed(position);
                                }
                            } else {
                                int val = Integer.parseInt(holder.etAdjCaseQty.getText().toString());
                                if (val > 0) {
                                    holder.ivCsMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                                    val = val - 1;
                                    if (val == 0) {
                                        holder.etAdjCaseQty.setText("");
                                    } else {
                                        holder.etAdjCaseQty.setText(String.valueOf(val));
                                    }
                                    isEditing = false;
                                    item_list.get(position).setCaseQty(String.valueOf(val));
                                    notifyItemChanged(position);
//                        listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                                    listener.PlusPressed(position);
                                }
                            }

                        } else {
                            holder.etAdjCaseQty.setText("");
                            isEditing = false;
                            item_list.get(position).setCaseQty("0");
                            notifyItemChanged(position);
                            //  listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                            listener.PlusPressed(position);
                        }
                    }

                }
            });
            holder.liPcMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("Y")) {
                        int batchcount = StockBatchTableAdapter.getBatchCount(model.getItmId(), "Y");

                        if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {

                            Intent intent = new Intent(cContext, FreeGoodBatchActivity.class);
                            intent.putExtra("ItemId", model.getItmId());
                            intent.putExtra("ItemCode", model.getItm_code());
                            intent.putExtra("ItemName", model.getItm_name());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", RouteItemsTableAdapter.getSpecFromCode(model.getItm_code()).equals("Y"));
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", "");
                            intent.putExtra("weighingItem", model.getWeighingItem());
                            intent.putExtra("sysHuomName", model.getHuomname());
                            intent.putExtra("sysHuomNameFOC", model.getHuomnameFoc());
                            intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                            intent.putExtra("sysHQty", model.getCaseQty());
                            intent.putExtra("sysLuom", model.getLuomname());
                            intent.putExtra("sysLuomFOC", model.getLuomnameFoc());
                            intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                            intent.putExtra("sysLQty", model.getPieceQty());
                            intent.putExtra("totalPiece", model.getTotalpcs());

                            intent.putExtra("lowerUpc", model.getLowerUpc());
                            intent.putExtra("higherUpc", model.getHigherUpc());

                            intent.putExtra("isPage", isPage);
                            intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("HStokId", model.getHStkUOMid());
                            intent.putExtra("HStokName", model.getHigherStockUOMname());
                            intent.putExtra("HStock", model.getHigherStockQty());
                            intent.putExtra("LStokId", model.getLStkUOMid());
                            intent.putExtra("LStokName", model.getLowerStockUOMname());
                            intent.putExtra("LStock", model.getLowerStockQty());

                            //intent.putExtra("status",model.getStatus());
                            ((FreeGoodActivity) cContext).startActivityForResult(intent, 1);
                        } else {
                            handlePcMinusIvClick1(holder, position, model);
                        }
                    } else if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("S")) {
                        Intent intent;
                        //  intent = new Intent(cContext, ItemDetailActivity.class);
                        intent = new Intent(cContext, FreegoodSerialActivity.class);
                        intent.putExtra("ItemId", model.getItmId());
                        intent.putExtra("ItemCode", model.getItm_code());
                        intent.putExtra("ItemName", model.getItm_name());
                        intent.putExtra("item_image", model.getPrd_image());
                        intent.putExtra("ItemDesc", "");
                        intent.putExtra("Type", model.getSpec());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId", "");
                        intent.putExtra("weighingItem", model.getWeighingItem());
                        intent.putExtra("sysHuomName", model.getHuomname());
                        intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                        intent.putExtra("sysHQty", model.getCaseQty());
                        intent.putExtra("sysLuom", model.getLuomname());
                        intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                        intent.putExtra("sysLQty", model.getPieceQty());
                        intent.putExtra("totalPiece", model.getTotalpcs());
                        intent.putExtra("lowerUpc", model.getLowerUpc());
                        intent.putExtra("higherUpc", model.getHigherUpc());
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                        intent.putExtra("vanStockHuom", model.getHuomname());
                        intent.putExtra("vanStockLuom", model.getLuomname());
                        intent.putExtra("vanStockHqty", model.getCaseVanStock());
                        intent.putExtra("vanStockLqty", model.getPieceVanStock());
//                        intent.putExtra("totalCount", holder.totPc.getText().toString());
//                        intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                        intent.putExtra("customerId", cusId);
                        intent.putExtra("payType", payType);

                        intent.putExtra("totalCount", model.getTotalpcs());
                        int orderedQty3 = 0;
                        try {
                            orderedQty3 = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                        } catch (Exception ex) {
                        }
                        intent.putExtra("totEnteredPc", String.valueOf(orderedQty3));
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                        intent.putExtra("ApprovalStatus", "");
                        intent.putExtra("lineNumber", "");
                        intent.putExtra("reasonId", "0");
                        intent.putExtra("mustsell", model.getIs_mus_sell_item());
                        intent.putExtra("promo", model.getIs_promotion());
                        //intent.putExtra("status",model.getStatus());
                        intent.putExtra("HStokId", model.getHStkUOMid());
                        intent.putExtra("HStokName", model.getHigherStockUOMname());
                        intent.putExtra("HStock", model.getHigherStockQty());
                        intent.putExtra("LStokId", model.getLStkUOMid());
                        intent.putExtra("LStokName", model.getLowerStockUOMname());
                        intent.putExtra("LStock", model.getLowerStockQty());
                        ((FreeGoodActivity) cContext).startActivityForResult(intent, 1);
                    } else {
                        holder.etAdjPieceQty.clearFocus();
                        if (holder.etAdjPieceQty.getText().length() > 0) {
                            int val = Integer.parseInt(holder.etAdjPieceQty.getText().toString());
                            if (val > 0) {
                                holder.ivPcMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                                val = val - 1;
                                if (val == 0) {
                                    holder.etAdjPieceQty.setText("");
                                } else {
                                    holder.etAdjPieceQty.setText(String.valueOf(val));
                                }
                                isEditing = false;
                                item_list.get(position).setPieceQty(String.valueOf(val));
                                notifyItemChanged(position);
                                // listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                                listener.PlusPressed(position);
                            }
                        } else {
                            holder.etAdjPieceQty.setText("");
                            isEditing = false;
                            item_list.get(position).setPieceQty("0");
                            notifyItemChanged(position);
                            //  listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                            listener.PlusPressed(position);
                        }
                    }

                }
            });
//        holder.ivPcMinus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("Y")) {
//                 int batchcount = StockBatchTableAdapter.getBatchCount( model.getItmId(),"Y");
//
//                    if(LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {
//                    Intent intent = new Intent(cContext, FreeGoodBatchActivity.class);
//                    intent.putExtra("ItemId", model.getItmId());
//                    intent.putExtra("ItemCode", model.getItm_code());
//                    intent.putExtra("ItemName", model.getItm_name());
//                    intent.putExtra("ItemDesc", "");
//                    intent.putExtra("Type", RouteItemsTableAdapter.getSpecFromCode(model.getItm_code()).equals("Y"));
//                    intent.putExtra("Index", String.valueOf(model.getIndex()));
//                    intent.putExtra("dspId", "");
//                    intent.putExtra("weighingItem", "");
//                    intent.putExtra("sysHuomName", model.getHuomname());
//                    intent.putExtra("sysHuomNameFOC", model.getHuomnameFoc());
//                    intent.putExtra("sysHuomId", model.getSelectedHigherUom());
//                    intent.putExtra("sysHQty", model.getCaseQty());
//                    intent.putExtra("sysLuom", model.getLuomname());
//                    intent.putExtra("sysLuomFOC", model.getLuomnameFoc());
//                    intent.putExtra("sysLuomId", model.getSelectedLowerUom());
//                    intent.putExtra("sysLQty", model.getPieceQty());
//                    intent.putExtra("totalPiece", model.getTotalpcs());
//
//                    intent.putExtra("lowerUpc", model.getLowerUpc());
//                    intent.putExtra("higherUpc", model.getHigherUpc());
//
//                    intent.putExtra("isPage", isPage);
//                    intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
//                    intent.putExtra("ApprovalStatus", "");
//                    intent.putExtra("lineNumber", "");
//                    intent.putExtra("reasonId", "0");
//                    intent.putExtra("HStokId", model.getHStkUOMid());
//                    intent.putExtra("HStokName",  model.getHigherStockUOMname());
//                    intent.putExtra("HStock", model.getHigherStockQty());
//                    intent.putExtra("LStokId",  model.getLStkUOMid());
//                    intent.putExtra("LStokName", model.getLowerStockUOMname());
//                    intent.putExtra("LStock", model.getLowerStockQty());
//
//                    //intent.putExtra("status",model.getStatus());
//                    ((FreeGoodActivity) cContext).startActivityForResult(intent, 1);}
//                    else {
//                        handlePcMinusIvClick1(holder, position, model);
//                        }
//                }
//                else if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("S"))
//                {
//                    Intent intent;
//                    //  intent = new Intent(cContext, ItemDetailActivity.class);
//                    intent = new Intent(cContext, FreegoodSerialActivity.class);
//                    intent.putExtra("ItemId", model.getItmId());
//                    intent.putExtra("ItemCode", model.getItm_code());
//                    intent.putExtra("ItemName", model.getItm_name());
//                    intent.putExtra("item_image", model.getPrd_image());
//                    intent.putExtra("ItemDesc", "");
//                    intent.putExtra("Type", model.getSpec());
//                    intent.putExtra("Index", String.valueOf(model.getIndex()));
//                    intent.putExtra("dspId", "");
//                    intent.putExtra("weighingItem", "");
//                    intent.putExtra("sysHuomName", model.getHuomname());
//                    intent.putExtra("sysHuomId", model.getSelectedHigherUom());
//                    intent.putExtra("sysHQty", model.getCaseQty());
//                    intent.putExtra("sysLuom", model.getLuomname());
//                    intent.putExtra("sysLuomId", model.getSelectedLowerUom());
//                    intent.putExtra("sysLQty", model.getPieceQty());
//                    intent.putExtra("totalPiece", model.getTotalpcs());
//                    intent.putExtra("lowerUpc", model.getLowerUpc());
//                    intent.putExtra("higherUpc", model.getHigherUpc());
//                    intent.putExtra("isPage", isPage);
//                    intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
//                    intent.putExtra("vanStockHuom", model.getHuomname());
//                    intent.putExtra("vanStockLuom", model.getLuomname());
//                    intent.putExtra("vanStockHqty", model.getCaseVanStock());
//                    intent.putExtra("vanStockLqty", model.getPieceVanStock());
////                        intent.putExtra("totalCount", holder.totPc.getText().toString());
////                        intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
//                    intent.putExtra("customerId", cusId);
//                    intent.putExtra("payType", payType);
//
//                    intent.putExtra("totalCount", model.getTotalpcs());
//                    int orderedQty3 = 0;
//                    try {
//                        orderedQty3 = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
//                    }
//                    catch (Exception ex)
//                    {
//                    }
//                    intent.putExtra("totEnteredPc", String.valueOf(orderedQty3));
//                    intent.putExtra("isPage", isPage);
//                    intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
//                    intent.putExtra("ApprovalStatus", "");
//                    intent.putExtra("lineNumber", "");
//                    intent.putExtra("reasonId", "0");
//                    intent.putExtra("mustsell", model.getIs_mus_sell_item());
//                    intent.putExtra("promo", model.getIs_promotion());
//                    intent.putExtra("HStokId", model.getHStkUOMid());
//                    intent.putExtra("HStokName",  model.getHigherStockUOMname());
//                    intent.putExtra("HStock", model.getHigherStockQty());
//                    intent.putExtra("LStokId",  model.getLStkUOMid());
//                    intent.putExtra("LStokName", model.getLowerStockUOMname());
//                    intent.putExtra("LStock", model.getLowerStockQty());
//                    //intent.putExtra("status",model.getStatus());
//                    ((FreeGoodActivity) cContext).startActivityForResult(intent, 1);
//                }
//                else {
//                    holder.etAdjPieceQty.clearFocus();
//                    if (holder.etAdjPieceQty.getText().length() > 0) {
//                        int val = Integer.parseInt(holder.etAdjPieceQty.getText().toString());
//                        if (val > 0) {
//                            holder.ivPcMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
//                            val = val - 1;
//                            if (val == 0) {
//                                holder.etAdjPieceQty.setText("");
//                            } else {
//                                holder.etAdjPieceQty.setText(String.valueOf(val));
//                            }
//                            isEditing = false;
//                            item_list.get(position).setPieceQty(String.valueOf(val));
//                            notifyItemChanged(position);
//                            // listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
//                            listener.PlusPressed(position);
//                        }
//                    } else {
//                        holder.etAdjPieceQty.setText("");
//                        isEditing = false;
//                        item_list.get(position).setPieceQty("0");
//                        notifyItemChanged(position);
//                        //  listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
//                        listener.PlusPressed(position);
//                    }
//                }
//
//            }
//        });
            holder.rl_item_promotion_review_adapter.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("Y")) {

                        Intent intent = new Intent(cContext, FreeGoodBatchActivity.class);
                        intent.putExtra("ItemId", model.getItmId());
                        intent.putExtra("ItemCode", model.getItm_code());
                        intent.putExtra("ItemName", model.getItm_name());
                        intent.putExtra("ItemDesc", "");
                        intent.putExtra("Type", RouteItemsTableAdapter.getSpecFromCode(model.getItm_code()).equals("Y"));
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId", "");
                        intent.putExtra("weighingItem", model.getWeighingItem());
                        intent.putExtra("sysHuomName", model.getHuomname());
                        intent.putExtra("sysHuomNameFOC", model.getHuomnameFoc());
                        intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                        intent.putExtra("sysHQty", model.getCaseQty());
                        intent.putExtra("sysLuom", model.getLuomname());
                        intent.putExtra("sysLuomFOC", model.getLuomnameFoc());
                        intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                        intent.putExtra("sysLQty", model.getPieceQty());
                        intent.putExtra("totalPiece", model.getTotalpcs());

                        intent.putExtra("lowerUpc", model.getLowerUpc());
                        intent.putExtra("higherUpc", model.getHigherUpc());

                        intent.putExtra("isPage", isPage);
                        intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                        intent.putExtra("ApprovalStatus", "");
                        intent.putExtra("lineNumber", "");
                        intent.putExtra("reasonId", "0");
                        intent.putExtra("HStokId", model.getHStkUOMid());
                        intent.putExtra("HStokName", model.getHigherStockUOMname());
                        intent.putExtra("HStock", model.getHigherStockQty());
                        intent.putExtra("LStokId", model.getLStkUOMid());
                        intent.putExtra("LStokName", model.getLowerStockUOMname());
                        intent.putExtra("LStock", model.getLowerStockQty());

                        //intent.putExtra("status",model.getStatus());
                        ((FreeGoodActivity) cContext).startActivityForResult(intent, 1);
                    } else if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("S")) {
                        Intent intent;
                        //  intent = new Intent(cContext, ItemDetailActivity.class);
                        intent = new Intent(cContext, FreegoodSerialActivity.class);
                        intent.putExtra("ItemId", model.getItmId());
                        intent.putExtra("ItemCode", model.getItm_code());
                        intent.putExtra("ItemName", model.getItm_name());
                        intent.putExtra("item_image", model.getPrd_image());
                        intent.putExtra("ItemDesc", "");
                        intent.putExtra("Type", model.getSpec());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId", "");
                        intent.putExtra("weighingItem", model.getWeighingItem());
                        intent.putExtra("sysHuomName", model.getHuomname());
                        intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                        intent.putExtra("sysHQty", model.getCaseQty());
                        intent.putExtra("sysLuom", model.getLuomname());
                        intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                        intent.putExtra("sysLQty", model.getPieceQty());
                        intent.putExtra("totalPiece", model.getTotalpcs());
                        intent.putExtra("lowerUpc", model.getLowerUpc());
                        intent.putExtra("higherUpc", model.getHigherUpc());
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                        intent.putExtra("vanStockHuom", model.getHuomname());
                        intent.putExtra("vanStockLuom", model.getLuomname());
                        intent.putExtra("vanStockHqty", model.getCaseVanStock());
                        intent.putExtra("vanStockLqty", model.getPieceVanStock());
//                        intent.putExtra("totalCount", holder.totPc.getText().toString());
//                        intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                        intent.putExtra("customerId", cusId);
                        intent.putExtra("payType", payType);

                        intent.putExtra("totalCount", model.getTotalpcs());
                        int orderedQty3 = 0;
                        try {
                            orderedQty3 = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                        } catch (Exception ex) {
                        }
                        intent.putExtra("totEnteredPc", String.valueOf(orderedQty3));
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                        intent.putExtra("ApprovalStatus", "");
                        intent.putExtra("lineNumber", "");
                        intent.putExtra("reasonId", "0");
                        intent.putExtra("mustsell", model.getIs_mus_sell_item());
                        intent.putExtra("promo", model.getIs_promotion());
                        intent.putExtra("HStokId", model.getHStkUOMid());
                        intent.putExtra("HStokName", model.getHigherStockUOMname());
                        intent.putExtra("HStock", model.getHigherStockQty());
                        intent.putExtra("LStokId", model.getLStkUOMid());
                        intent.putExtra("LStokName", model.getLowerStockUOMname());
                        intent.putExtra("LStock", model.getLowerStockQty());
                        //intent.putExtra("status",model.getStatus());
                        ((FreeGoodActivity) cContext).startActivityForResult(intent, 1);
                    }

                }
            });
            if (!holder.etAdjCaseQty.isFocused()) {

                holder.etAdjCaseQty.removeTextChangedListener(holder.textWatcher);
            }
            holder.etAdjCaseQty.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {
                    {
                        double priceH = 0.0;
                        try {
                            priceH = Double.parseDouble(model.getCasePrice());
                        } catch (Exception ignored) {
                        }
                        if (priceH > 0) {
                            if (model.getSpec().equals("S")) {
                                Intent intent;
                                intent = new Intent(cContext, FreegoodSerialActivity.class);
                                intent.putExtra("ItemId", model.getItmId());
                                intent.putExtra("ItemCode", model.getItm_code());
                                intent.putExtra("ItemName", model.getItm_name());
                                intent.putExtra("item_image", model.getPrd_image());
                                intent.putExtra("ItemDesc", "");
                                intent.putExtra("Type", model.getSpec());
                                intent.putExtra("Index", String.valueOf(model.getIndex()));
                                intent.putExtra("dspId", "");
                                intent.putExtra("weighingItem", model.getWeighingItem());
                                intent.putExtra("sysHuomName", model.getHuomname());
                                intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                                intent.putExtra("sysHQty", model.getCaseQty());
                                intent.putExtra("sysLuom", model.getLuomname());
                                intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                                intent.putExtra("sysLQty", model.getPieceQty());
                                intent.putExtra("totalPiece", model.getTotalpcs());
                                intent.putExtra("lowerUpc", model.getLowerUpc());
                                intent.putExtra("higherUpc", model.getHigherUpc());
                                intent.putExtra("isPage", isPage);
                                intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                                intent.putExtra("vanStockHuom", model.getHuomname());
                                intent.putExtra("vanStockLuom", model.getLuomname());
                                intent.putExtra("vanStockHqty", model.getCaseVanStock());
                                intent.putExtra("vanStockLqty", model.getPieceVanStock());
//                        intent.putExtra("totalCount", holder.totPc.getText().toString());
//                        intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                                intent.putExtra("customerId", cusId);
                                intent.putExtra("payType", payType);

                                intent.putExtra("totalCount", model.getTotalpcs());
                                int orderedQty3 = 0;
                                try {
                                    orderedQty3 = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                                } catch (Exception ex) {
                                }
                                intent.putExtra("totEnteredPc", String.valueOf(orderedQty3));
                                intent.putExtra("isPage", isPage);
                                intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                                intent.putExtra("ApprovalStatus", "");
                                intent.putExtra("lineNumber", "");
                                intent.putExtra("reasonId", "0");
                                intent.putExtra("mustsell", model.getIs_mus_sell_item());
                                intent.putExtra("promo", model.getIs_promotion());
                                intent.putExtra("HStokId", model.getHStkUOMid());
                                intent.putExtra("HStokName", model.getHigherStockUOMname());
                                intent.putExtra("HStock", model.getHigherStockQty());
                                intent.putExtra("LStokId", model.getLStkUOMid());
                                intent.putExtra("LStokName", model.getLowerStockUOMname());
                                intent.putExtra("LStock", model.getLowerStockQty());
                                //intent.putExtra("status",model.getStatus());
                                ((FreeGoodActivity) cContext).startActivityForResult(intent, 1);
                            } else if (model.getSpec().equals("Y")) {
                                int batchcount = StockBatchTableAdapter.getBatchCount(model.getItmId(), "Y");
                                if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {
                                    Intent intent = new Intent(cContext, FreeGoodBatchActivity.class);
                                    intent.putExtra("ItemId", model.getItmId());
                                    intent.putExtra("ItemCode", model.getItm_code());
                                    intent.putExtra("ItemName", model.getItm_name());
                                    intent.putExtra("ItemDesc", "");
                                    intent.putExtra("Type", RouteItemsTableAdapter.getSpecFromCode(model.getItm_code()).equals("Y"));
                                    intent.putExtra("Index", String.valueOf(model.getIndex()));
                                    intent.putExtra("dspId", "");
                                    intent.putExtra("weighingItem", model.getWeighingItem());
                                    intent.putExtra("sysHuomName", model.getHuomname());
                                    intent.putExtra("sysHuomNameFOC", model.getHuomnameFoc());
                                    intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                                    intent.putExtra("sysHQty", model.getCaseQty());
                                    intent.putExtra("sysLuom", model.getLuomname());
                                    intent.putExtra("sysLuomFOC", model.getLuomnameFoc());
                                    intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                                    intent.putExtra("sysLQty", model.getPieceQty());
                                    intent.putExtra("totalPiece", model.getTotalpcs());

                                    intent.putExtra("lowerUpc", model.getLowerUpc());
                                    intent.putExtra("higherUpc", model.getHigherUpc());

                                    intent.putExtra("isPage", isPage);
                                    intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                                    intent.putExtra("ApprovalStatus", "");
                                    intent.putExtra("lineNumber", "");
                                    intent.putExtra("reasonId", "0");
                                    intent.putExtra("HStokId", model.getHStkUOMid());
                                    intent.putExtra("HStokName", model.getHigherStockUOMname());
                                    intent.putExtra("HStock", model.getHigherStockQty());
                                    intent.putExtra("LStokId", model.getLStkUOMid());
                                    intent.putExtra("LStokName", model.getLowerStockUOMname());
                                    intent.putExtra("LStock", model.getLowerStockQty());

                                    //intent.putExtra("status",model.getStatus());
                                    ((FreeGoodActivity) cContext).startActivityForResult(intent, 1);
                                } else {
                                    holder.etAdjCaseQty.getText().clear();
                                }
                            } else {
                                holder.etAdjCaseQty.getText().clear();
//                    handlePcMinusIvClick(holder, position, model);
                            }
                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.price_is_zero),
                                    "", cContext.getResources().getString(R.string.ok), "", "");
                        }

                    }
                }
            });
            if (!holder.etAdjPieceQty.isFocused()) {
                holder.etAdjPieceQty.removeTextChangedListener(holder.textWatcher);
            }
            holder.etAdjPieceQty.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    {
                        double priceL = 0.0;
                        try {
                            priceL = Double.parseDouble(model.getPiecePrice());
                        } catch (Exception ignored) {
                        }
                        if (priceL > 0) {
//                    holder.etAdjPieceQty.getText().clear();
                            if (model.getSpec().equals("S")) {
                                Intent intent;
                                intent = new Intent(cContext, FreegoodSerialActivity.class);
                                intent.putExtra("ItemId", model.getItmId());
                                intent.putExtra("ItemCode", model.getItm_code());
                                intent.putExtra("ItemName", model.getItm_name());
                                intent.putExtra("item_image", model.getPrd_image());
                                intent.putExtra("ItemDesc", "");
                                intent.putExtra("Type", model.getSpec());
                                intent.putExtra("Index", String.valueOf(model.getIndex()));
                                intent.putExtra("dspId", "");
                                intent.putExtra("weighingItem", model.getWeighingItem());
                                intent.putExtra("sysHuomName", model.getHuomname());
                                intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                                intent.putExtra("sysHQty", model.getCaseQty());
                                intent.putExtra("sysLuom", model.getLuomname());
                                intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                                intent.putExtra("sysLQty", model.getPieceQty());
                                intent.putExtra("totalPiece", model.getTotalpcs());
                                intent.putExtra("lowerUpc", model.getLowerUpc());
                                intent.putExtra("higherUpc", model.getHigherUpc());
                                intent.putExtra("isPage", isPage);
                                intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                                intent.putExtra("vanStockHuom", model.getHuomname());
                                intent.putExtra("vanStockLuom", model.getLuomname());
                                intent.putExtra("vanStockHqty", model.getCaseVanStock());
                                intent.putExtra("vanStockLqty", model.getPieceVanStock());
//                        intent.putExtra("totalCount", holder.totPc.getText().toString());
//                        intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                                intent.putExtra("customerId", cusId);
                                intent.putExtra("payType", payType);

                                intent.putExtra("totalCount", model.getTotalpcs());
                                int orderedQty3 = 0;
                                try {
                                    orderedQty3 = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                                } catch (Exception ex) {
                                }
                                intent.putExtra("totEnteredPc", String.valueOf(orderedQty3));
                                intent.putExtra("isPage", isPage);
                                intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                                intent.putExtra("ApprovalStatus", "");
                                intent.putExtra("lineNumber", "");
                                intent.putExtra("reasonId", "0");
                                intent.putExtra("mustsell", model.getIs_mus_sell_item());
                                intent.putExtra("promo", model.getIs_promotion());
                                intent.putExtra("HStokId", model.getHStkUOMid());
                                intent.putExtra("HStokName", model.getHigherStockUOMname());
                                intent.putExtra("HStock", model.getHigherStockQty());
                                intent.putExtra("LStokId", model.getLStkUOMid());
                                intent.putExtra("LStokName", model.getLowerStockUOMname());
                                intent.putExtra("LStock", model.getLowerStockQty());
                                //intent.putExtra("status",model.getStatus());
                                ((FreeGoodActivity) cContext).startActivityForResult(intent, 1);
                            }
                            else if (model.getSpec().equals("Y")) {
                                int batchcount = StockBatchTableAdapter.getBatchCount(model.getItmId(), "Y");
                                if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {
                                    Intent intent = new Intent(cContext, FreeGoodBatchActivity.class);
                                    intent.putExtra("ItemId", model.getItmId());
                                    intent.putExtra("ItemCode", model.getItm_code());
                                    intent.putExtra("ItemName", model.getItm_name());
                                    intent.putExtra("ItemDesc", "");
                                    intent.putExtra("Type", RouteItemsTableAdapter.getSpecFromCode(model.getItm_code()).equals("Y"));
                                    intent.putExtra("Index", String.valueOf(model.getIndex()));
                                    intent.putExtra("dspId", "");
                                    intent.putExtra("weighingItem", model.getWeighingItem());
                                    intent.putExtra("sysHuomName", model.getHuomname());
                                    intent.putExtra("sysHuomNameFOC", model.getHuomnameFoc());
                                    intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                                    intent.putExtra("sysHQty", model.getCaseQty());
                                    intent.putExtra("sysLuom", model.getLuomname());
                                    intent.putExtra("sysLuomFOC", model.getLuomnameFoc());
                                    intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                                    intent.putExtra("sysLQty", model.getPieceQty());
                                    intent.putExtra("totalPiece", model.getTotalpcs());

                                    intent.putExtra("lowerUpc", model.getLowerUpc());
                                    intent.putExtra("higherUpc", model.getHigherUpc());

                                    intent.putExtra("isPage", isPage);
                                    intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                                    intent.putExtra("ApprovalStatus", "");
                                    intent.putExtra("lineNumber", "");
                                    intent.putExtra("reasonId", "0");
                                    intent.putExtra("HStokId", model.getHStkUOMid());
                                    intent.putExtra("HStokName", model.getHigherStockUOMname());
                                    intent.putExtra("HStock", model.getHigherStockQty());
                                    intent.putExtra("LStokId", model.getLStkUOMid());
                                    intent.putExtra("LStokName", model.getLowerStockUOMname());
                                    intent.putExtra("LStock", model.getLowerStockQty());

                                    //intent.putExtra("status",model.getStatus());
                                    ((FreeGoodActivity) cContext).startActivityForResult(intent, 1);
                                } else {

                                }
                            } else {
//                    handlePcMinusIvClick(holder, position, model);
                            }
                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.price_is_zero),
                                    "", cContext.getResources().getString(R.string.ok), "", "");
                        }
                    }
                }
            });
//        holder.etAdjCaseQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
//            @Override
//            public void onFocusChange(View view, boolean b) {
//                if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("Y") ||
//                        RouteItemsTableAdapter.getSpec(model.getItmId()).equals("S")) {
//                    // Disable editing and clear focus
//                    holder.etAdjCaseQty.clearFocus();
//                    holder.etAdjCaseQty.setFocusable(false);
//                    holder.etAdjCaseQty.setFocusableInTouchMode(false);
//
//                    // Redirect to the appropriate detail page
//                    holder.etAdjCaseQty.performClick();
//                }
//                else{
//                if (b){
//
////                    holder.etCaseQty.getText().clear();
//                    holder.textWatcher.updatePosition(position,"case",model.getIndex(),holder.etAdjCaseQty,holder.etAdjPieceQty);
//                    holder.etAdjCaseQty.addTextChangedListener(holder.textWatcher);
//                    isEditing = true;
//                }else {
//
//                    holder.etAdjCaseQty.removeTextChangedListener(holder.textWatcher);
//                    isEditing = false;
//                }
//
//            }}
//        });
            holder.etAdjCaseQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {

//                    holder.etCaseQty.getText().clear();
                        holder.textWatcher.updatePosition(position, "case", model.getIndex(), holder.etAdjCaseQty, holder.etAdjPieceQty);
                        holder.etAdjCaseQty.addTextChangedListener(holder.textWatcher);
                        isEditing = true;
                    } else {

                        holder.etAdjCaseQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                    }

                }
            });
//        holder.etAdjPieceQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
//            @Override
//            public void onFocusChange(View view, boolean b) {
//
//                if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("Y") ||
//                        RouteItemsTableAdapter.getSpec(model.getItmId()).equals("S")) {
//                    // Disable editing and clear focus
//                    holder.etAdjCaseQty.clearFocus();
//                    holder.etAdjCaseQty.setFocusable(false);
//                    holder.etAdjCaseQty.setFocusableInTouchMode(false);
//
//                    // Redirect to the appropriate detail page
//                    holder.etAdjCaseQty.performClick();
//                }
//                else{
//                if (b) {
////                        holder.etPieceQty.getText().clear();
//                    holder.textWatcher.updatePosition(position, "piece", model.getIndex(), holder.etAdjCaseQty,holder.etAdjPieceQty);
//                    holder.etAdjPieceQty.addTextChangedListener(holder.textWatcher);
//
//                    isEditing = true;
//                } else {
//                    holder.etAdjPieceQty.removeTextChangedListener(holder.textWatcher);
//                    isEditing = false;
//                }
//            }
//            }
//        });
            holder.etAdjPieceQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {
//                        holder.etPieceQty.getText().clear();
                        holder.textWatcher.updatePosition(position, "piece", model.getIndex(), holder.etAdjCaseQty, holder.etAdjPieceQty);
                        holder.etAdjPieceQty.addTextChangedListener(holder.textWatcher);

                        isEditing = true;
                    } else {
                        holder.etAdjPieceQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                    }
                }
            });
            if (model.getWeighingItem().equals("Y")) {
                double orderedQty2 = 0;
                try {
                    orderedQty2 = ((Integer.parseInt(model.getHigherUpc()) * Double.parseDouble(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Double.parseDouble(model.getPieceQty())));
                } catch (Exception ex) {
                }
                model.setOdd_TotalQty(String.valueOf(orderedQty2));
            }
            else {
                int orderedQty2 = 0;
                try {
                    orderedQty2 = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                } catch (Exception ex) {
                }
                model.setOdd_TotalQty(String.valueOf(orderedQty2));
            }
            if ("S".equalsIgnoreCase(model.getSpec())) {



                // Restrict typing only
                holder.etAdjCaseQty.setKeyListener(null);

                // ❌ no keyboard
                holder.etAdjCaseQty.setFocusable(false);
                holder.etAdjCaseQty.setFocusableInTouchMode(false);
                holder.etAdjCaseQty.setCursorVisible(false);

                // ✅ allow click
                holder.etAdjCaseQty.setClickable(true);
                holder.etAdjCaseQty.setEnabled(true);



                holder.etAdjPieceQty.setKeyListener(null);

                // ❌ no keyboard
                holder.etAdjPieceQty.setFocusable(false);
                holder.etAdjPieceQty.setFocusableInTouchMode(false);
                holder.etAdjPieceQty.setCursorVisible(false);

                // ✅ allow click
                holder.etAdjPieceQty.setClickable(true);
                holder.etAdjPieceQty.setEnabled(true);


            }

            listener.PlusPressed(position);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "",null);
        }



    }


    @Override
    public int getItemCount() {
        return item_list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public  class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvItemName,tvUpcNo, tvItemCode;
        TextView tvCsVanStock,tvPcVanStock,tv_Batch,tvCaseElgQty,tvpieceElgQty, tvVanStockHUom, tvVanStockLUom, tvVanStockUomTotal,
                tvElgQtyHUom, tvElgQtyLUom, tvElgQtyUomTotal,tvTotalPc,tvTotalPcFoc,tvHigherUomName,tvLowerUomName,tvHigherUomNameFoc,tvLowerUomNameFoc,
                tvVanStk, tvEligable;
        EditText etAdjCaseQty,etAdjPieceQty;
        RelativeLayout rlFreeGood,rlMuom;
        ImageView ivCsPlus,ivCsMinus,ivPcPlus,ivPcMinus;
        SpinnerAdapterUOM spHigherUomAdapter;
        SpinnerAdapterUOM spLowerUomAdapter;

        Spinner spHigherUom, spLowerUom;
        LinearLayout llLowerUomView;
        LinearLayout liCsPlus,liCsMinus,liPcPlus,liPcMinus;
        RelativeLayout rl_item_promotion_review_adapter;
        private ArrayList<SpinnerDataModelUOM> spHigherUomList = new ArrayList<>();
        private ArrayList<SpinnerDataModelUOM> spLowerUomList = new ArrayList<>();
        public FreeGoodAdapter.CustomTextWatcher textWatcher;

        public ViewHolderItem(@NonNull View itemView,  CustomTextWatcher watcher, Context context) {
            super(itemView);

            rl_item_promotion_review_adapter = itemView.findViewById(R.id.rl_item_promotion_review_adapter);
            rlMuom = itemView.findViewById(R.id.rl_cs_pc_promotion_review_adapter);
            tvItemName = itemView.findViewById(R.id.tv_item_name_free_good_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_free_good_adapter);
            tvVanStockHUom = itemView.findViewById(R.id.tv_higher_van_stk_Free_gud_adapter);
            tvCsVanStock = itemView.findViewById(R.id.tv_cs_vs_free_good_adapter);
            tvVanStockLUom = itemView.findViewById(R.id.tv_lower_van_stk_Free_gud_adapter);
            tvPcVanStock = itemView.findViewById(R.id.tv_pc_vs_free_good_adapter);
            tvVanStockUomTotal = itemView.findViewById(R.id.tv_lower_total_van_stk_Free_gud_adapter);
            tvElgQtyHUom = itemView.findViewById(R.id.tv_higher_eligible_qty_Free_gud_adapter);
            tvCaseElgQty = itemView.findViewById(R.id.tv_cs_elg_qty_free_good_adapter);
            tvElgQtyLUom = itemView.findViewById(R.id.tv_lower_eligible_Free_gud_adapter);
            tvpieceElgQty = itemView.findViewById(R.id.tv_pc_elg_qty_free_good_adapter);
            tvElgQtyUomTotal = itemView.findViewById(R.id.tv_total_elg_qty_Free_gud_adapter);
            etAdjCaseQty = itemView.findViewById(R.id.et_adj_cs_qty_free_good_adapter);
            etAdjPieceQty = itemView.findViewById(R.id.et_pc_adj_qty_free_good_adapter);
            ivCsPlus = itemView.findViewById(R.id.iv_plus_case_free_good_adapter);
            ivCsMinus = itemView.findViewById(R.id.iv_minus_case_free_good_adapter);
            ivPcPlus = itemView.findViewById(R.id.iv_pc_plus_free_good_adapter);
            ivPcMinus = itemView.findViewById(R.id.iv_pc_minus_free_good_adapter);
            rlFreeGood = itemView.findViewById(R.id.rl_item_list_free_good_adapter);
            spHigherUom = itemView.findViewById(R.id.sp_cs_Free_gud_adapter);
            spLowerUom = itemView.findViewById(R.id.sp_pc_Free_gud_adapter);
            llLowerUomView = itemView.findViewById(R.id.ll_pc_promotion_review_adapter);
            tvTotalPc = itemView.findViewById(R.id.tv_lower_total_van_stk_Free_gud_adapter);
            tvTotalPcFoc = itemView.findViewById(R.id.tv_total_elg_qty_Free_gud_adapter);
            tvHigherUomName = itemView.findViewById(R.id.tv_higher_van_stk_Free_gud_adapter);
            tvLowerUomName = itemView.findViewById(R.id.tv_lower_van_stk_Free_gud_adapter);
            tvHigherUomNameFoc = itemView.findViewById(R.id.tv_higher_eligible_qty_Free_gud_adapter);
            tvLowerUomNameFoc = itemView.findViewById(R.id.tv_lower_eligible_Free_gud_adapter);
            liCsMinus = itemView.findViewById(R.id.li_minus_case_sales_adapter);
            liCsPlus = itemView.findViewById(R.id.li_plus_case_free_good_adapter);
            liPcMinus = itemView.findViewById(R.id.li_pc_minus_free_good_adapter);
            liPcPlus = itemView.findViewById(R.id.li_pc_plus_free_good_adapter);
            tvVanStk = itemView.findViewById(R.id.tv_van_stk_Free_gud_adapter);
            tvEligable = itemView.findViewById(R.id.tv_eligible_qty_Free_gud_adapter);
            tv_Batch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);

            etAdjCaseQty.setSelectAllOnFocus(true);
            etAdjPieceQty.setSelectAllOnFocus(true);
            this.textWatcher = watcher;


            //font
            tvItemCode.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tvItemName.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            etAdjCaseQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            etAdjPieceQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
//            tvVanStk.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
//            tvVanStockHUom.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
//            tvVanStockLUom.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
//            tvCsVanStock.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
//            tvPcVanStock.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
//            tvVanStockUomTotal.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
//            tvEligable.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
//            tvElgQtyHUom.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
//            tvElgQtyLUom.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
//            tvCaseElgQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
//            tvpieceElgQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
//            tvElgQtyUomTotal.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));


            spHigherUom.setFocusableInTouchMode(true);
            spLowerUom.setFocusableInTouchMode(true);
            this.textWatcher = watcher;


            spHigherUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int spPosition, long id) {
                    if (higher) {
                        higher = false;
                        item_list.get(getAbsoluteAdapterPosition()).setSelectedHigherUom(spHigherUomList.get(spPosition).getUomID());
                        item_list.get(getAbsoluteAdapterPosition()).setCaseQty("0");
                        item_list.get(getAbsoluteAdapterPosition()).setSelectedLowerUom("0");
                        item_list.get(getAbsoluteAdapterPosition()).setPieceQty("0");
                        spHigherUom.clearFocus();
                        FOCTempBatchTableAdapter.deleteBatchRecordItemId(item_list.get(getAbsoluteAdapterPosition()).getItmId(),"FC","Y");
                        notifyItemChanged(getAbsoluteAdapterPosition());


                    }

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            spLowerUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int spPosition, long id) {
                    if (lower) {
                        lower = false;
                        item_list.get(getAbsoluteAdapterPosition()).setSelectedLowerUom(spLowerUomList.get(spPosition).getUomID());
                        item_list.get(getAbsoluteAdapterPosition()).setPieceQty("0");
                        spLowerUom.clearFocus();
                        FOCTempBatchTableAdapter.deleteBatchRecordItemId(item_list.get(getAbsoluteAdapterPosition()).getItmId(),"FC","Y");
                        notifyItemChanged(getAbsoluteAdapterPosition());

                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            spHigherUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View v, boolean hasFocus) {
                    if (hasFocus) {
                        higher = true;
                        spHigherUom.performClick();
                    } else {
                        higher = false;
                    }
                }
            });
            spLowerUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View v, boolean hasFocus) {
                    if (hasFocus) {
                        lower = true;
                        spLowerUom.performClick();
                    } else {
                        lower = false;
                    }
                }
            });

        }


    }

    public void updateList(ArrayList<SalesDetailDataModel> list) {
        item_list = list;
        notifyDataSetChanged();

    }


    public ArrayList<SpinnerDataModelUOM> getLowerUomList(ArrayList<SpinnerDataModelUOM> uomList, String higherUomUpc) {


        ArrayList<SpinnerDataModelUOM> spList = new ArrayList<>();
        for (int i = 0; i < uomList.size(); i++) {
            if (Integer.parseInt(uomList.get(i).getUpc()) < Integer.parseInt(higherUomUpc)) {
                spList.add(uomList.get(i));
            }
        }
        return spList;
    }


    public class CustomTextWatcher implements TextWatcher {

        private int position;
        private int listPosition;
        long delay = 1000;
        private String tvFlag;
        long last_text_edit_time = 0;
        String strText = "";
        Handler handler = new Handler();
        private TextView tvTotal;
        private EditText etPieceQty,etCaseQty;


        public void updatePosition(int position,String tvFlag, int listPosition,EditText etCaseQty,EditText etPieceQty) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            this.tvTotal = tvTotal;
            this.etCaseQty = etCaseQty;
            this.etPieceQty = etPieceQty;

        }

        @Override
        public void afterTextChanged(Editable s) {
            try {
                if (isEditing) {
                    strText = s.toString().trim();
                    // 1) Fix ".5" -> "0.5"
                    if (strText.startsWith("."))
                        strText = "0" + strText;

// 2) Prevent crash when user typed incomplete decimal
                    if (strText.equals(".") || strText.equals("-.") || strText.equals("0.") || strText.equals("-0.")) {
                        return; // WAIT UNTIL USER TYPES A NUMBER
                    }

                    double priceH = 0.0;
                    double priceL = 0.0;

//                try { priceH = Double.parseDouble(item_list.get(position).getCasePrice()); } catch(Exception ignored){}
//                try { priceL = Double.parseDouble(item_list.get(position).getPiecePrice()); } catch(Exception ignored){}

                    // Safety check for empty list or position
                    if (item_list == null || position >= item_list.size()) return;
                    // ---------------------------------------------------------
                    // 1. DECIMAL HANDLING LOGIC
                    // ---------------------------------------------------------
                    String weighingItem = item_list.get(position).getWeighingItem();

                    if (weighingItem.equals("Y")) {
                        // WEIGHING ITEM: ALLOW DECIMALS
                        // If user enters just ".", stop here to let them type the rest (e.g. ".2")
                        // Do not attempt to parse or setQty, but do NOT remove it.
                        if (strText.equals(".")) {
                            return;
                        }
                        if (strText.length() > 0 && strText.charAt(strText.length() - 1) == '.') {
                            // Case like "12." - valid intermediate state, continue but don't parse yet if strict
                            // Actually Double.parseDouble("12.") is valid (12.0), so we can proceed.
                        }
                    } else {
                        // NON-WEIGHING ITEM: STRICTLY NO DECIMALS
                        if (strText.contains(".")) {
                            // Remove all dots
                            String cleanText = strText.replace(".", "");

                            // Update the EditText to remove the dot visuals
                            if (tvFlag.equals("case")) {
                                etCaseQty.setText(cleanText);
                                etCaseQty.setSelection(cleanText.length());
                            } else {
                                etPieceQty.setText(cleanText);
                                etPieceQty.setSelection(cleanText.length());
                            }
                            // Important: The setText above triggers afterTextChanged recursively.
                            // We must return immediately to avoid processing the dirty string and to let the recursive call handle the clean one.
                            return;
                        }
                    }
                    // ---------------------------------------------------------
                    try {
                        priceH = Double.parseDouble(item_list.get(position).getCasePrice());
                    } catch (Exception ignored) {
                    }
                    try {
                        priceL = Double.parseDouble(item_list.get(position).getPiecePrice());
                    } catch (Exception ignored) {
                    }


//                if (tvFlag.equals("case")) {
//                    item_list.get(position).setCaseQty(strText);
//                    if (item_list.get(position).getCaseQty().equals("")) {
//                        item_list.get(position).setCaseQty("0");
//                        listener.PlusPressed(position);
//                        allocateBatchForTyping(item_list.get(position));
//                        return;
//
//                    }
//                    // PRICE ZERO CHECK FOR CASE QTY *****/
//                    if (priceH <= 0) {
//                        etCaseQty.setText("");
//                        item_list.get(position).setCaseQty("0");
//                        showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.price_is_zero),
//                                "", cContext.getResources().getString(R.string.ok), "", "");
//                        return;
//                    }
//                    else if (Double.parseDouble(item_list.get(position).getPieceQty()) > 0) {
//                        if(item_list.get(position).getWeighingItem().equals("Y")){
//                            double pieceVal = Double.parseDouble(item_list.get(position).getPieceQty());
//                            double caseValVs = Double.parseDouble(item_list.get(position).getTotalpcs()) - pieceVal * (Integer.parseInt(item_list.get(position).getLowerUpc()));
//                            double caseValFg = Double.parseDouble(item_list.get(position).getTotalpcsFoc()) - pieceVal * (Integer.parseInt(item_list.get(position).getLowerUpc()));
//
//                            if(((Double.parseDouble(String.valueOf(item_list.get(position).getCaseQty())) * Integer.parseInt(item_list.get(position).getHigherUpc())) <= caseValVs) &&
//                                    ((Double.parseDouble(String.valueOf(item_list.get(position).getCaseQty())) * Integer.parseInt(item_list.get(position).getHigherUpc())) <= caseValFg))
//
////                        if ((Integer.parseInt(item_list.get(position).getCaseQty()) * Integer.parseInt(item_list.get(position).getUpc()))
////                                <= PieceValNew)
//                            {
//                                listener.PlusPressed(position);
//                            }
//                            else {
//                                etCaseQty.setText("");
//                                item_list.get(position).setCaseQty("0");
//                                etCaseQty.setSelection(etCaseQty.getText().length());
//                                listener.PlusPressed(position);
//                            }
//                        }else{
//                            int pieceVal = Integer.parseInt(item_list.get(position).getPieceQty());
//                            int caseValVs = Integer.parseInt(item_list.get(position).getTotalpcs()) - pieceVal * (Integer.parseInt(item_list.get(position).getLowerUpc()));
//                            int caseValFg = Integer.parseInt(item_list.get(position).getTotalpcsFoc()) - pieceVal * (Integer.parseInt(item_list.get(position).getLowerUpc()));
//
//                            if(((Integer.parseInt(String.valueOf(item_list.get(position).getCaseQty())) * Integer.parseInt(item_list.get(position).getHigherUpc())) <= caseValVs) &&
//                                    ((Integer.parseInt(String.valueOf(item_list.get(position).getCaseQty())) * Integer.parseInt(item_list.get(position).getHigherUpc())) <= caseValFg))
//
////                        if ((Integer.parseInt(item_list.get(position).getCaseQty()) * Integer.parseInt(item_list.get(position).getUpc()))
////                                <= PieceValNew)
//                            {
//                                listener.PlusPressed(position);
//                            }
//                            else {
//                                etCaseQty.setText("");
//                                item_list.get(position).setCaseQty("0");
//                                etCaseQty.setSelection(etCaseQty.getText().length());
//                                listener.PlusPressed(position);
//                            }
//                        }
//
//                    }
//                    else if(((Double.parseDouble(String.valueOf(item_list.get(position).getCaseQty())) * Integer.parseInt(item_list.get(position).getHigherUpc())) <= Double.parseDouble(item_list.get(position).getTotalpcs()) &&
//                            ((Double.parseDouble(String.valueOf(item_list.get(position).getCaseQty())) * Integer.parseInt(item_list.get(position).getHigherUpc())) <= Double.parseDouble(item_list.get(position).getTotalpcsFoc()))))
//                    {
//                        listener.PlusPressed(position);
//                    }
//                    else if(((Double.parseDouble(String.valueOf(item_list.get(position).getCaseQty())) * Integer.parseInt(item_list.get(position).getHigherUpc())) > Double.parseDouble(item_list.get(position).getTotalpcs()) ||
//                            ((Double.parseDouble(String.valueOf(item_list.get(position).getCaseQty())) * Integer.parseInt(item_list.get(position).getHigherUpc())) > Double.parseDouble(item_list.get(position).getTotalpcsFoc()))))
//                    {
//                        item_list.get(position).setCaseQty("0");
//                        etCaseQty.setText("");
//                        etCaseQty.setSelection(etCaseQty.getText().length());
//                        listener.PlusPressed(position);
//                    }
//                    else {
//                        listener.PlusPressed(position);
//                    }
//
//                    allocateBatchForTyping(item_list.get(position));
//
//
//                }
                    if (tvFlag.equals("case")) {
                        // Handle Decimal Point Crash
                        if (item_list.get(position).getWeighingItem().equals("Y")) {
                            if (strText.equals(".")) {
                                return; // Do nothing, let user type next digit
                            }
                        } else {
                            // For Non-Weighing (N), prevent/remove decimal
                            if (strText.contains(".")) {
                                strText = strText.replace(".", "");
                                etCaseQty.setText(strText);
                                etCaseQty.setSelection(strText.length());
                            }
                        }
                        item_list.get(position).setCaseQty(strText);
                        if (item_list.get(position).getCaseQty().equals("")) {
                            item_list.get(position).setCaseQty("0");
                            listener.PlusPressed(position);
                            allocateBatchForTyping(item_list.get(position));
                            return;
                        }
                        // PRICE ZERO CHECK FOR CASE QTY *****/
                        if (priceH <= 0) {
                            etCaseQty.setText("");
                            item_list.get(position).setCaseQty("0");
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.price_is_zero),
                                    "", cContext.getResources().getString(R.string.ok), "", "");
                            return;
                        }

//                    if (item_list.get(position).getWeighingItem().equals("Y")) {
                        if (weighingItem.equals("Y")) {
                            // Weighing Item Logic
                            if (Double.parseDouble(item_list.get(position).getPieceQty()) > 0) {
                                double pieceVal = Double.parseDouble(item_list.get(position).getPieceQty());
                                double caseValVs = Double.parseDouble(item_list.get(position).getTotalpcs()) - pieceVal * (Integer.parseInt(item_list.get(position).getLowerUpc()));
                                double caseValFg = Double.parseDouble(item_list.get(position).getTotalpcsFoc()) - pieceVal * (Integer.parseInt(item_list.get(position).getLowerUpc()));

                                double currentCaseVal = 0.0;
                                try {
                                    currentCaseVal = Double.parseDouble(item_list.get(position).getCaseQty());
                                } catch (NumberFormatException e) {
                                    currentCaseVal = 0.0;
                                }
                                if (((currentCaseVal * Integer.parseInt(item_list.get(position).getHigherUpc())) <= caseValVs) &&
                                        ((currentCaseVal * Integer.parseInt(item_list.get(position).getHigherUpc())) <= caseValFg)) {
                                    listener.PlusPressed(position);
                                } else {
                                    etCaseQty.setText("");
                                    item_list.get(position).setCaseQty("0");
                                    etCaseQty.setSelection(etCaseQty.getText().length());
                                    listener.PlusPressed(position);
                                }
                            } else {
                                double currentCaseVal = 0.0;
                                try {
                                    currentCaseVal = Double.parseDouble(item_list.get(position).getCaseQty());
                                } catch (NumberFormatException e) {
                                    currentCaseVal = 0.0;
                                }

                                if (((currentCaseVal * Integer.parseInt(item_list.get(position).getHigherUpc())) <= Double.parseDouble(item_list.get(position).getTotalpcs()) &&
                                        ((currentCaseVal * Integer.parseInt(item_list.get(position).getHigherUpc())) <= Double.parseDouble(item_list.get(position).getTotalpcsFoc())))) {
                                    listener.PlusPressed(position);
                                } else {
                                    item_list.get(position).setCaseQty("0");
                                    etCaseQty.setText("");
                                    etCaseQty.setSelection(etCaseQty.getText().length());
                                    listener.PlusPressed(position);
                                }
                            }
                        } else {
                            // Non-Weighing Item Logic
                            // Ensure parseable integer
                            long caseQtyVal = 0;
                            try {
                                caseQtyVal = Long.parseLong(strText);
                            } catch (NumberFormatException e) {
                                // Handle case where strText might be too large or invalid
                                caseQtyVal = 0;
                            }
                            if (Integer.parseInt(item_list.get(position).getPieceQty()) > 0) {
                                int pieceVal = Integer.parseInt(item_list.get(position).getPieceQty());
                                int caseValVs = Integer.parseInt(item_list.get(position).getTotalpcs()) - pieceVal * (Integer.parseInt(item_list.get(position).getLowerUpc()));
                                int caseValFg = Integer.parseInt(item_list.get(position).getTotalpcsFoc()) - pieceVal * (Integer.parseInt(item_list.get(position).getLowerUpc()));
                                if (((Integer.parseInt(String.valueOf(item_list.get(position).getCaseQty())) * Integer.parseInt(item_list.get(position).getHigherUpc())) <= caseValVs) &&
                                        ((Integer.parseInt(String.valueOf(item_list.get(position).getCaseQty())) * Integer.parseInt(item_list.get(position).getHigherUpc())) <= caseValFg))
                                    if (((caseQtyVal * Integer.parseInt(item_list.get(position).getHigherUpc())) <= caseValVs) &&
                                            ((caseQtyVal * Integer.parseInt(item_list.get(position).getHigherUpc())) <= caseValFg)) {
                                        listener.PlusPressed(position);
                                    } else {
                                        etCaseQty.setText("");
                                        item_list.get(position).setCaseQty("0");
                                        etCaseQty.setSelection(etCaseQty.getText().length());
                                        etCaseQty.setSelection(0);
                                        listener.PlusPressed(position);
                                    }
                            } else {
                                if (((Integer.parseInt(String.valueOf(item_list.get(position).getCaseQty())) * Integer.parseInt(item_list.get(position).getHigherUpc())) <= Integer.parseInt(item_list.get(position).getTotalpcs()) &&
                                        ((Integer.parseInt(String.valueOf(item_list.get(position).getCaseQty())) * Integer.parseInt(item_list.get(position).getHigherUpc())) <= Integer.parseInt(item_list.get(position).getTotalpcsFoc()))))
                                    if (((caseQtyVal * Integer.parseInt(item_list.get(position).getHigherUpc())) <= Integer.parseInt(item_list.get(position).getTotalpcs()) &&
                                            ((caseQtyVal * Integer.parseInt(item_list.get(position).getHigherUpc())) <= Integer.parseInt(item_list.get(position).getTotalpcsFoc())))) {
                                        listener.PlusPressed(position);
                                    } else {
                                        item_list.get(position).setCaseQty("0");
                                        etCaseQty.setText("");
                                        etCaseQty.setSelection(etCaseQty.getText().length());
                                        etCaseQty.setSelection(0);
                                        listener.PlusPressed(position);
                                    }
                            }
                        }
                        allocateBatchForTyping(item_list.get(position));
                    }
                    ////////////////////
                    else {
                        item_list.get(position).setPieceQty(strText);
                        if (item_list.get(position).getPieceQty().equals("")) {
                            item_list.get(position).setPieceQty("0");
                            listener.PlusPressed(position);
                            allocateBatchForTyping(item_list.get(position));
                            return;
                        }
                        // PRICE ZERO CHECK FOR PIECE QTY *****/
                        if (priceL <= 0) {
                            etPieceQty.setText("");
                            item_list.get(position).setPieceQty("0");
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.price_is_zero),
                                    "", cContext.getResources().getString(R.string.ok), "", "");
                            return;
                        } else if (Integer.parseInt(item_list.get(position).getCaseQty()) > 0) {
                            int VsPieceVal = Integer.parseInt(item_list.get(position).getTotalpcs()) - (Integer.parseInt(item_list.get(position).getCaseQty()) * Integer.parseInt(item_list.get(position).getHigherUpc()));
                            int FgPieceVal = Integer.parseInt(item_list.get(position).getTotalpcsFoc()) - (Integer.parseInt(item_list.get(position).getCaseQty()) * Integer.parseInt(item_list.get(position).getHigherUpc()));
                            if (((Integer.parseInt(String.valueOf(item_list.get(position).getPieceQty())) * Integer.parseInt(item_list.get(position).getLowerUpc())) <= VsPieceVal) &&
                                    ((Integer.parseInt(String.valueOf(item_list.get(position).getPieceQty())) * Integer.parseInt(item_list.get(position).getLowerUpc())) <= FgPieceVal)) {
                                listener.PlusPressed(position);
                            } else {
                                etPieceQty.setText("");
                                item_list.get(position).setPieceQty("0");
                                etPieceQty.setSelection(etPieceQty.getText().length());
                                listener.PlusPressed(position);
                            }
                        } else if ((((Integer.parseInt(item_list.get(position).getPieceQty())) * Integer.parseInt(item_list.get(position).getLowerUpc())) < Integer.parseInt(item_list.get(position).getTotalpcs())) &&
                                ((Integer.parseInt(String.valueOf(item_list.get(position).getPieceQty()))) * Integer.parseInt(item_list.get(position).getLowerUpc())) < Integer.parseInt(item_list.get(position).getTotalpcsFoc())) {
                            listener.PlusPressed(position);
                        } else if ((Integer.parseInt(item_list.get(position).getPieceQty()) * Integer.parseInt(item_list.get(position).getLowerUpc())) > Integer.parseInt(item_list.get(position).getTotalpcs()) || (Integer.parseInt(item_list.get(position).getPieceQty()) * Integer.parseInt(item_list.get(position).getLowerUpc())) > Integer.parseInt(item_list.get(position).getTotalpcsFoc())) {
                            item_list.get(position).setPieceQty("0");
                            etPieceQty.setText("");
                            etPieceQty.setSelection(etPieceQty.getText().length());
                            listener.PlusPressed(position);
                        } else {
                            listener.PlusPressed(position);
                        }
                        allocateBatchForTyping(item_list.get(position));

                    }
                }
//
//            Double total = (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getCasePrice())) +
//                    (Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getPiecePrice()));
//            item_list.get(position).setLineTotal(String.valueOf(total));
//            tvTotal.setText(String.format("%.2f",total));
                if (item_list.get(position).getWeighingItem().equals("Y")) {
                    double orderedQty = 0;
                    try {
                        int hupc = Integer.parseInt(item_list.get(position).getHigherUpc());
                        double hqty = Double.parseDouble(item_list.get(position).getCaseQty());
                        int lupc = Integer.parseInt(item_list.get(position).getLowerUpc());
                        double lqty = Double.parseDouble(item_list.get(position).getPieceQty());

                        orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
                                + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
                    } catch (Exception ex) {

                    }
                    item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));

                } else {
                    int orderedQty = 0;
                    try {
                        int hupc = Integer.parseInt(item_list.get(position).getHigherUpc());
                        int hqty = Integer.parseInt(item_list.get(position).getCaseQty());
                        int lupc = Integer.parseInt(item_list.get(position).getLowerUpc());
                        int lqty = Integer.parseInt(item_list.get(position).getPieceQty());

                        orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                                + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                    } catch (Exception ex) {

                    }
                    item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));

                }
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
            }


        }
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            Log.d("piece",etPieceQty.toString());
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
//            handler.removeCallbacks(input_finish_checker);
//            handler.removeCallbacks(null);
            Log.d("piece",etPieceQty.toString());
        }

        private  Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
                    isEditing = false;
                }
            }
        };

    }
//public class CustomTextWatcher implements TextWatcher {
//
//    private int position;
//    private int listPosition;
//    long delay = 1000;
//    private String tvFlag;
//    long last_text_edit_time = 0;
//    String strText = "";
//    Handler handler = new Handler();
//    private EditText etPieceQty,etCaseQty;
//
//
//    public void updatePosition(int position,String tvFlag, int listPosition,EditText etCaseQty,EditText etPieceQty) {
//        this.position = position;
//        this.listPosition = listPosition;
//        this.tvFlag = tvFlag;
//        this.etCaseQty = etCaseQty;
//        this.etPieceQty = etPieceQty;
//
//
//    }
//
//    @Override
//    public void afterTextChanged(Editable s) {
//
//        if(isEditing) {
//            strText = s.toString().trim();
//            int totUnit = (Integer.parseInt(item_list.get(position).getCaseVanStock()) * Integer.parseInt(item_list.get(position).getUpc())) +
//                    Integer.parseInt(item_list.get(position).getPieceVanStock());
//
//            if (tvFlag.equals("case")) {
//                item_list.get(position).setCaseQty(strText);
//                if (item_list.get(position).getCaseQty().equals("")) {
//                    item_list.get(position).setCaseQty("0");
//                    listener.PlusPressed(position);
//                }
//                else if (Integer.parseInt(item_list.get(position).getPieceQty()) > 0) {
//                    int PieceValNew = totUnit - Integer.parseInt(item_list.get(position).getPieceQty());
//
//                    if ((Integer.parseInt(item_list.get(position).getCaseQty()) * Integer.parseInt(item_list.get(position).getUpc()))
//                            <= PieceValNew) {
//                        listener.PlusPressed(position);
//                    } else {
//                        etCaseQty.setText("");
//                        item_list.get(position).setCaseQty("0");
//                        etCaseQty.setSelection(etCaseQty.getText().length());
//                        listener.PlusPressed(position);
//                    }
//                }
//                else if ((Integer.parseInt(item_list.get(position).getCaseQty())
//                        * Integer.parseInt(item_list.get(position).getUpc())) <= totUnit) {
//                    listener.PlusPressed(position);
//                }
//                else if ((Integer.parseInt(item_list.get(position).getCaseQty())
//                        * Integer.parseInt(item_list.get(position).getUpc())) > totUnit) {
//                    item_list.get(position).setCaseQty("0");
//                    etCaseQty.setText("");
//                    etCaseQty.setSelection(etCaseQty.getText().length());
//                    listener.PlusPressed(position);
//                }
//                else {
//                    listener.PlusPressed(position);
//                }
//            }
//
//            else {
//                item_list.get(position).setPieceQty(strText);
//
//                if (item_list.get(position).getPieceQty().equals("")) {
//                    item_list.get(position).setPieceQty("0");
//                    listener.PlusPressed(position);
//                }
//                else if (Integer.parseInt(item_list.get(position).getCaseQty()) > 0) {
//                    int caseValNew = totUnit - (Integer.parseInt(item_list.get(position).getCaseQty()) * Integer.parseInt(item_list.get(position).getUpc()));
//                    if ((Integer.parseInt(item_list.get(position).getPieceQty()) <= caseValNew) &&
//                            (Integer.parseInt(item_list.get(position).getPieceQty()) < Integer.parseInt(item_list.get(position).getUpc()))){
//                        listener.PlusPressed(position);
//                    } else {
//                        etPieceQty.setText("");
//                        item_list.get(position).setPieceQty("0");
//                        etPieceQty.setSelection(etPieceQty.getText().length());
//                        listener.PlusPressed(position);
//                    }
//                }
//                else if ((Integer.parseInt(item_list.get(position).getPieceQty()) <= totUnit) &&
//                        (Integer.parseInt(item_list.get(position).getPieceQty()) < Integer.parseInt(item_list.get(position).getUpc())))
//                {
//                    listener.PlusPressed(position);
//                }
//                else if ((Integer.parseInt(item_list.get(position).getPieceQty()) > totUnit) ||
//                        (Integer.parseInt(item_list.get(position).getPieceQty()) >= Integer.parseInt(item_list.get(position).getUpc())))
//                {
//                    item_list.get(position).setPieceQty("0");
//                    etPieceQty.setText("");
//                    etPieceQty.setSelection(etPieceQty.getText().length());
//                    listener.PlusPressed(position);
//                }
//
////                    else if
////                    {
////                        int newVal = Integer.parseInt(item_list.get(position).getUpc()) - 1;
////                        item_list.get(position).setPieceQty(String.valueOf(newVal));
////                        etPieceQty.setText(String.valueOf(newVal));
////                        etPieceQty.setSelection(etPieceQty.getText().length());
////                        listener.PlusPressed(position);
////                    }
//                else
//                {
//                    listener.PlusPressed(position);
//                }
//
//            }
//        }
////
////            Double total = (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getCasePrice())) +
////                    (Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getPiecePrice()));
////            item_list.get(position).setLineTotal(String.valueOf(total));
////            tvTotal.setText(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",total));
////            int orderedQty = ((Integer.parseInt(item_list.get(position).getUpc()) * Integer.parseInt(item_list.get(position).getCaseQty())) + Integer.parseInt(item_list.get(position).getPieceQty()));
////            item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
//
//        int orderedQty=0;
//        try {
//            orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
//                    + (Integer.parseInt(item_list.get(position).getLowerUpc()) + Integer.parseInt(item_list.get(position).getPieceQty())));
//        }
//        catch (Exception ex)
//        {
//
//        }
//        item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
//
//    }
//    @Override
//    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//
//    }
//
//    @Override
//    public void onTextChanged(CharSequence s, int start, int before, int count) {
////
//    }

//    private  Runnable input_finish_checker = new Runnable() {
//        public void run() {
//            if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
//                isEditing = false;
//            }
//        }
//    };
//
//}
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




    private void handleCsPlusIvClick1(ViewHolderItem holder, int position, SalesDetailDataModel model) {
        try {
            holder.liCsPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
            holder.etAdjCaseQty.clearFocus();

            holder.ivCsPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
            holder.etAdjCaseQty.clearFocus();

            if (model.getWeighingItem().equals("Y")) {
                double val = 0.0;
                try {
                    if (holder.etAdjCaseQty.getText().length() > 0) {
                        val = Double.parseDouble(holder.etAdjCaseQty.getText().toString());
                    }
                } catch (NumberFormatException e) {
                    val = 0.0;
                }
                double pieceQty = 0.0;
                try {
                    if (holder.etAdjPieceQty.getText().length() > 0) {
                        pieceQty = Double.parseDouble(holder.etAdjPieceQty.getText().toString());
                    }
                } catch (NumberFormatException e) {
                    pieceQty = 0.0;
                }
                // Parse UPCs and Limits
                double higherUpc = Double.parseDouble(model.getHigherUpc());
                double lowerUpc = Double.parseDouble(model.getLowerUpc());
                double totalPcs = Double.parseDouble(model.getTotalpcs());
                double totalPcsFoc = Double.parseDouble(model.getTotalpcsFoc());
                // Calculate remaining capacity in pieces
                double usedPcsByPiece = pieceQty * lowerUpc;
                double limitPcs = Math.min(totalPcs, totalPcsFoc);
                double remainingPcs = limitPcs - usedPcsByPiece;
                // Calculate max allowed cases
                double maxCases = remainingPcs / higherUpc;
                // Round down to 3 decimal places
                maxCases = Math.floor(maxCases * 1000.0) / 1000.0;
                if (val + 1 <= maxCases) {
                    val = val + 1;
                    holder.etAdjCaseQty.setText(String.valueOf(val));
                } else {
                    // Gap Filling: If we can't add 1, fill to the max possible
                    if (maxCases > val) {
                        holder.etAdjCaseQty.setText(String.valueOf(maxCases));
                    }
                }
            } else {
                // Logic for Non-Weighing (Integer) items
                int val = 0;
                try {
                    if (holder.etAdjCaseQty.getText().length() > 0)
                        val = Integer.parseInt(holder.etAdjCaseQty.getText().toString());
                } catch (NumberFormatException e) {
                    val = 0;
                }
                int pieceQty = 0;
                try {
                    if (holder.etAdjPieceQty.getText().length() > 0)
                        pieceQty = Integer.parseInt(holder.etAdjPieceQty.getText().toString());
                } catch (NumberFormatException e) {
                    pieceQty = 0;
                }
                int higherUpc = Integer.parseInt(model.getHigherUpc());
                int lowerUpc = Integer.parseInt(model.getLowerUpc());
                int totalPcs = Integer.parseInt(model.getTotalpcs());
                int totalPcsFoc = Integer.parseInt(model.getTotalpcsFoc());
                int usedPcsByPiece = pieceQty * lowerUpc;
                int limitPcs = Math.min(totalPcs, totalPcsFoc);
                int remainingPcs = limitPcs - usedPcsByPiece;
                int maxCases = remainingPcs / higherUpc;
                if (val + 1 <= maxCases) {
                    val = val + 1;
                    holder.etAdjCaseQty.setText(String.valueOf(val));
                } else {
                    if (maxCases > val) {
                        holder.etAdjCaseQty.setText(String.valueOf(maxCases));
                    }
                }
            }

            isEditing = false;
            if (holder.etAdjCaseQty.getText().toString().equals("")) {
                item_list.get(position).setCaseQty("0");
            } else {
                item_list.get(position).setCaseQty(holder.etAdjCaseQty.getText().toString());
            }

            // Update Odd Total Qty model logic...
            if (model.getWeighingItem().equals("Y")) {
                double orderedQty = 0;
                try {
                    orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Double.parseDouble(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Double.parseDouble(model.getPieceQty())));
                } catch (Exception ex) {
                }
                model.setOdd_TotalQty(String.valueOf(orderedQty));
            } else {
                int orderedQty = 0;
                try {
                    orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                } catch (Exception ex) {
                }
                model.setOdd_TotalQty(String.valueOf(orderedQty));
            }
            notifyItemChanged(position);
            listener.PlusPressed(position);

            handleCsPlusIvClickBatch(holder, position, model);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }









//        if (holder.etAdjCaseQty.getText().length() > 0) {
//            int val = Integer.parseInt(holder.etAdjCaseQty.getText().toString());
//            if (holder.etAdjPieceQty.getText().length() > 0) {
//                int pieceVal = Integer.parseInt(holder.etAdjPieceQty.getText().toString());
//                int vsPieceVal = Integer.parseInt(model.getTotalpcs()) - (pieceVal * Integer.parseInt(model.getLowerUpc()));
//                if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(model.getHigherUpc())) <= vsPieceVal)) {
//                    val = val + 1;
//                    holder.etAdjCaseQty.setText(String.valueOf(val));
//
//
//                } else {
//                    // customToastCall("Entered qty is greater than Van Stock!..", false, 0);
//                    showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                            cContext.getResources().getString(R.string.ok), "", "", "");
//                    //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                }
//            } else {
//                if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(model.getHigherUpc())) <= Integer.parseInt(model.getTotalpcs()))) {
//                    val = val + 1;
//                    holder.etAdjCaseQty.setText(String.valueOf(val));
//                } else {
//                    //customToastCall("Entered qty is greater than Van Stock!..", false, 0);
//                    //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                    showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                            cContext.getResources().getString(R.string.ok), "", "", "");
//                }
//            }
//
//        }
//        else {
//            if (holder.etAdjPieceQty.getText().length() > 0) {
//                int pieceVal = Integer.parseInt(holder.etAdjPieceQty.getText().toString());
//                int vsPieceVal = Integer.parseInt(model.getTotalpcs()) - (pieceVal * Integer.parseInt(model.getLowerUpc()));
//                if (((Integer.parseInt("1") * Integer.parseInt(model.getHigherUpc())) <= vsPieceVal)) {
//                    holder.etAdjCaseQty.setText("1");
//
//
//                } else {
//                    // customToastCall("Entered qty is greater than Van Stock!..", false, 0);
//                    showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                            cContext.getResources().getString(R.string.ok), "", "", "");
//                    //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                }
//            }
//
//            else {
//                holder.etAdjCaseQty.setText("1");
//                int newVal = Integer.parseInt(holder.etAdjCaseQty.getText().toString());
//                if (((Integer.parseInt(String.valueOf(newVal)) * Integer.parseInt(model.getHigherUpc())) <= Integer.parseInt(model.getTotalpcs()))) {
////                                newVal = newVal + 1;
////                                holder.etCaseQty.setText(String.valueOf(newVal));
//
//                } else {
//                    //customToastCall("Entered qty is greater than Van Stock!..", false, 0);
//                    //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                    showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                            cContext.getResources().getString(R.string.ok), "", "", "");
//                    holder.etAdjCaseQty.setText("");
//                }
//            }
//        }
//        isEditing = false;
//        if (holder.etAdjCaseQty.getText().toString().equals("")) {
//            item_list.get(position).setCaseQty("0");
//        } else {
//            item_list.get(position).setCaseQty(holder.etAdjCaseQty.getText().toString());
//        }
//        // calculation
//
//        Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
//                (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
//        model.setLineTotal(String.valueOf(total));
//      //  holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
//        int orderedQty = 0;
//        try {
//            orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
//                    + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
//        } catch (Exception ex) {
//
//        }
//        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
//      //  holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");
//        notifyItemChanged(position);
//        //  listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
//        listener.PlusPressed(position);


    private void allocateBatchForTyping(SalesDetailDataModel model) {
        try {
            ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(model.getItmId(), "Y");
            int valToAllocate = 0;
            double valToAllocateDB = 0;
            // Get the total quantity to allocate
            if (model.getWeighingItem().equals("Y")) {
                double orderedQty = 0;
                try {
                    orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Double.parseDouble(model.getCaseQty()))
                            + (Integer.parseInt(model.getLowerUpc()) * Double.parseDouble(model.getPieceQty())));
                } catch (Exception ex) {

                }

                valToAllocateDB = orderedQty;
            } else {
                int orderedQty = 0;
                try {
                    orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty()))
                            + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                } catch (Exception ex) {

                }

                valToAllocate = orderedQty;
            }

            ArrayList<BatchArrayList> batch_list = new ArrayList<>();

            for (BatchArrayList batch : modelBatch) {
                BatchArrayList data = new BatchArrayList();

                // Basic batch info
                data.setBatch_Code(batch.getBatch_Code());
                data.setBatch_Date(batch.getBatch_Date());
                data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(model.getItmId()) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
                data.setBatchUomId(batch.getBatch_Uom());
                data.setDspSerialId(batch.getDspSerialId());
                data.setDspDetailId(batch.getDspDetailId());
                data.setItemId(model.getItmId());
                data.setTransType("FC");
                data.setSpec("Y");

                // Available stock in this batch
                if (model.getWeighingItem().equals("Y")) {
                    double alreadyUsedQty = 0;
                    double alreadyUsedFGQty = 0;
                    double alreadyUsedSLQty = 0;
                    try {
                        alreadyUsedSLQty = Double.parseDouble(SalesBatchTableAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId(), "SL"));
                        alreadyUsedFGQty = Double.parseDouble(FreeGoodTempBatchAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId()));
                        alreadyUsedQty = alreadyUsedFGQty + alreadyUsedSLQty;


                    } catch (Exception ignored) {
                    }

                    double sysQty = Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;

                    // FIFO Allocation Logic
                    double allocatedQty = 0;
                    if (valToAllocateDB > 0 && sysQty > 0) {
                        allocatedQty = Math.min(sysQty, valToAllocateDB);
                        valToAllocateDB -= allocatedQty;
                    }

                    data.setLiQty(String.valueOf(allocatedQty));  // Can be 0
                    data.setSysQty(String.valueOf(sysQty));
                    data.setAdjQty("0");
                } else {
                    int alreadyUsedQty = 0;
                    int alreadyUsedFGQty = 0;
                    int alreadyUsedSLQty = 0;
                    try {
                        alreadyUsedSLQty = Integer.parseInt(SalesBatchTableAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId(), "SL"));
                        alreadyUsedFGQty = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId()));
                        alreadyUsedQty = alreadyUsedFGQty + alreadyUsedSLQty;


                    } catch (Exception ignored) {
                    }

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
                }


                // Always add, even if liQty is 0
                batch_list.add(data);
            }

            // Insert batch allocation for this item
            FOCTempBatchTableAdapter.insertAllBatchData(batch_list);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }
    private void handleCsPlusIvClickBatch(FreeGoodAdapter.ViewHolderItem holder, int position, SalesDetailDataModel model) {
        try {
            ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(model.getItmId(), "Y");
            int valToAllocate = 0;
            double valToAllocateDb = 0;
            // Get the total quantity to allocate
            if (item_list.get(position).getWeighingItem().equals("Y")) {
                double orderedQty = 0;
                try {
                    orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
                            + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
                } catch (Exception ex) {
                    orderedQty = 0;
                }
                valToAllocateDb = orderedQty;
            } else {
                int orderedQty = 0;
                try {
                    orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                            + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                } catch (Exception ex) {
                    orderedQty = 0;
                }
                valToAllocate = orderedQty;

            }


            ArrayList<BatchArrayList> batch_list = new ArrayList<>();

            for (BatchArrayList batch : modelBatch) {
                BatchArrayList data = new BatchArrayList();

                // Basic batch info
                data.setBatch_Code(batch.getBatch_Code());
                data.setBatch_Date(batch.getBatch_Date());
                data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(model.getItmId()) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
                data.setBatchUomId(batch.getBatch_Uom());
                data.setDspSerialId(batch.getDspSerialId());
                data.setDspDetailId(batch.getDspDetailId());
                data.setItemId(model.getItmId());
                data.setTransType("FC");
                data.setSpec("Y");
                data.setWeighingItem(batch.getWeighingItem());
//            String weighingItem = data.getWeighingItem();
                String weighingItem;

                if (data.getWeighingItem() != null) {
                    weighingItem = data.getWeighingItem();
                } else {
                    weighingItem = RouteItemsTableAdapter.getWeighingItem(data.getItemId());
                }

                // Available stock in this batch
                if (weighingItem.equals("Y")) {
                    double alreadyUsedQty = 0;
                    double alreadyUsedFGQty = 0;
                    double alreadyUsedSLQty = 0;
                    try {
                        alreadyUsedSLQty = Double.parseDouble(SalesBatchTableAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId(), "SL"));
                        alreadyUsedFGQty = Double.parseDouble(FreeGoodTempBatchAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId()));
                        alreadyUsedQty = alreadyUsedFGQty + alreadyUsedSLQty;


                    } catch (Exception ignored) {
                    }

                    double sysQty = Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;

                    // FIFO Allocation Logic
                    double allocatedQty = 0;
                    if (valToAllocateDb > 0 && sysQty > 0) {
                        allocatedQty = Math.min(sysQty, valToAllocateDb);
                        valToAllocateDb -= allocatedQty;
                    }

                    data.setLiQty(String.valueOf(allocatedQty));  // Can be 0
                    data.setSysQty(String.valueOf(sysQty));
                    data.setAdjQty("0");
                } else {
                    int alreadyUsedQty = 0;
                    int alreadyUsedFGQty = 0;
                    int alreadyUsedSLQty = 0;
                    try {
                        alreadyUsedSLQty = Integer.parseInt(SalesBatchTableAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId(), "SL"));
                        alreadyUsedFGQty = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId()));
                        alreadyUsedQty = alreadyUsedFGQty + alreadyUsedSLQty;


                    } catch (Exception ignored) {
                    }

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
                }


                // Always add, even if liQty is 0
                batch_list.add(data);
            }

            // Insert batch allocation for this item
            FOCTempBatchTableAdapter.insertAllBatchData(batch_list);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }



    private void handleCsMinusIvClick1(FreeGoodAdapter.ViewHolderItem holder, int position, SalesDetailDataModel model) {
        try {
            holder.liCsMinus.clearFocus();
            if (holder.etAdjCaseQty.getText().length() > 0) {
                handleCsMinusIvClickBatchLIFO(holder, position, model);
                if (model.getWeighingItem().equals("Y")) {
                    double val = 0.0;
                    try {
                        if (holder.etAdjCaseQty.getText().length() > 0) {
                            val = Double.parseDouble(holder.etAdjCaseQty.getText().toString());
                        }
                    } catch (NumberFormatException e) { val = 0.0; }

//                    double val = Double.parseDouble(holder.etAdjCaseQty.getText().toString());
                    if (val > 0) {
                        holder.liCsMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        val = val - 1;
//                    if (val == 0) {
//                        holder.etAdjCaseQty.setText("");
//                    } else {
//                        holder.etAdjCaseQty.setText(String.valueOf(val));
//                    }
                        if (val <= 0) {
                            holder.etAdjCaseQty.setText("0");
                            val = 0;

                        } else {
                            holder.etAdjCaseQty.setText(String.valueOf(val));
                        }

                        isEditing = false;
                        item_list.get(position).setCaseQty(String.valueOf(val));
                        // Get safe values
                        String caseQtyStr = model.getCaseQty();
                        String pieceQtyStr = model.getPieceQty();
                        String casePriceStr = model.getCasePrice();
                        String piecePriceStr = model.getPiecePrice();

                        if (caseQtyStr == null || caseQtyStr.trim().isEmpty()) caseQtyStr = "0";
                        if (pieceQtyStr == null || pieceQtyStr.trim().isEmpty()) pieceQtyStr = "0";
                        if (casePriceStr == null || casePriceStr.trim().isEmpty())
                            casePriceStr = "0";
                        if (piecePriceStr == null || piecePriceStr.trim().isEmpty())
                            piecePriceStr = "0";

// Calculation
                        double total = (Double.parseDouble(caseQtyStr) * Double.parseDouble(casePriceStr))
                                + (Double.parseDouble(pieceQtyStr) * Double.parseDouble(piecePriceStr));

                        model.setLineTotal(String.valueOf(total));

// Ordered Qty calculation
                        double orderedQty = 0;
                        try {
                            String higherUpcStr = item_list.get(position).getHigherUpc();
                            String lowerUpcStr = item_list.get(position).getLowerUpc();

                            if (higherUpcStr == null || higherUpcStr.trim().isEmpty())
                                higherUpcStr = "0";
                            if (lowerUpcStr == null || lowerUpcStr.trim().isEmpty())
                                lowerUpcStr = "0";

                            orderedQty = (Integer.parseInt(higherUpcStr) * Double.parseDouble(caseQtyStr))
                                    + (Integer.parseInt(lowerUpcStr) * Double.parseDouble(pieceQtyStr));

                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }

                        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));

                        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                        //  holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");

                        notifyItemChanged(position);
//                        listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                        listener.PlusPressed(position);
                    }
                } else {
                    int val = Integer.parseInt(holder.etAdjCaseQty.getText().toString());
                    if (val > 0) {
                        holder.liCsMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        val = val - 1;
                        if (val == 0) {
                            holder.etAdjCaseQty.setText("");
                        } else {
                            holder.etAdjCaseQty.setText(String.valueOf(val));
                        }

                        isEditing = false;
                        item_list.get(position).setCaseQty(String.valueOf(val));
                        // calculation
                        Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                                (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                        model.setLineTotal(String.valueOf(total));
                        // holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                        int orderedQty = 0;
                        try {
                            orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                                    + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                        } catch (Exception ex) {

                        }
                        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                        //  holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");

                        notifyItemChanged(position);
//                        listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                        listener.PlusPressed(position);
                    }
                }

            } else {
                holder.etAdjCaseQty.setText("");
                isEditing = false;
                item_list.get(position).setCaseQty("0");


                Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                        (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                model.setLineTotal(String.valueOf(total));
                //  holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                if (model.getWeighingItem().equals("Y")) {
                    double orderedQty = 0;
                    try {
                        orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
                                + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
                    } catch (Exception ex) {

                    }
                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                } else {
                    int orderedQty = 0;
                    try {
                        orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                                + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                    } catch (Exception ex) {

                    }
                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                }

                //holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");
                notifyItemChanged(position);
                //  listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                listener.PlusPressed(position);

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }
    private void handleCsMinusIvClickBatchLIFO(FreeGoodAdapter.ViewHolderItem holder, int position, SalesDetailDataModel model) {
        try {
            ArrayList<BatchArrayList> originalBatchList = StockBatchTableAdapter.getAllBatchDataForSales(model.getItmId(), "Y");
            ArrayList<BatchArrayList> lifoList = new ArrayList<>(originalBatchList);
            Collections.reverse(lifoList); // only reverse for processing logic
            // Map to store updated liQtys (key = batchCode)
            HashMap<String, String> updatedLiQtyMap = new HashMap<>();
            if (item_list.get(position).getWeighingItem().equals("Y")) {
                double valToRemove = 0;
                try {
                    valToRemove = Double.parseDouble(item_list.get(position).getHigherUpc()) * 1;
                } catch (Exception ex) {
                    ex.printStackTrace();
                }


                for (BatchArrayList batch : lifoList) {
                    String batchCode = batch.getBatch_Code();
                    double liQty = 0;
                    try {
                        liQty = Double.parseDouble(FOCTempBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "FC"));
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
            } else {
                int valToRemove = 0;
                try {
                    valToRemove = Integer.parseInt(item_list.get(position).getHigherUpc()) * 1;
                } catch (Exception ex) {
                    ex.printStackTrace();
                }


                for (BatchArrayList batch : lifoList) {
                    String batchCode = batch.getBatch_Code();
                    int liQty = 0;
                    try {
                        liQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "FC"));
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
                data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(model.getItmId()) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
                data.setBatchUomId(batch.getBatch_Uom());
                data.setDspSerialId(batch.getDspSerialId());
                data.setDspDetailId(batch.getDspDetailId());
                data.setItemId(model.getItmId());
                data.setWeighingItem(model.getWeighingItem());
                data.setTransType("FC");
                data.setSpec("Y");

                // Available stock in this batch
                if (model.getWeighingItem().equals("Y")) {
                    double alreadyUsedQty = 0;
                    double alreadyUsedFGQty = 0;
                    double alreadyUsedSLQty = 0;
                    try {
                        alreadyUsedSLQty = Double.parseDouble(SalesBatchTableAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId(), "SL"));
                        alreadyUsedFGQty = Double.parseDouble(FreeGoodTempBatchAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId()));
                        alreadyUsedQty = alreadyUsedFGQty + alreadyUsedSLQty;

                    } catch (Exception ignored) {
                    }

                    double sysQty = Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;
                    String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : FOCTempBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "FC");

                    data.setLiQty(updatedLiQty);
                    data.setSysQty(String.valueOf(sysQty));
                    data.setAdjQty("0");

                } else {
                    int alreadyUsedQty = 0;
                    int alreadyUsedFGQty = 0;
                    int alreadyUsedSLQty = 0;
                    try {
                        alreadyUsedSLQty = Integer.parseInt(SalesBatchTableAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId(), "SL"));
                        alreadyUsedFGQty = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId()));
                        alreadyUsedQty = alreadyUsedFGQty + alreadyUsedSLQty;

                    } catch (Exception ignored) {
                    }

                    int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
                    String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : FOCTempBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "FC");

                    data.setLiQty(updatedLiQty);
                    data.setSysQty(String.valueOf(sysQty));
                    data.setAdjQty("0");

                }

                batch_list.add(data); // preserve original order
            }

            FOCTempBatchTableAdapter.insertAllBatchData(batch_list); // final insert with original order
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }

    private void handlePcPlusIvClick1(FreeGoodAdapter.ViewHolderItem holder, int position, SalesDetailDataModel model) {
        try {
            holder.liPcPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
            holder.etAdjPieceQty.clearFocus();
            Log.d("qtylower", model.getLowerUpc());

            if (holder.etAdjPieceQty.getText().length() > 0) {
                int val = Integer.parseInt(holder.etAdjPieceQty.getText().toString());
                if (holder.etAdjCaseQty.getText().length() > 0) {
                    int caseVal = Integer.parseInt(holder.etAdjCaseQty.getText().toString());
                    int pieceVsTot = Integer.parseInt(model.getTotalpcs()) - (caseVal * Integer.parseInt(model.getHigherUpc()));
                    int pieceFgTot = Integer.parseInt(model.getTotalpcsFoc()) - (caseVal * Integer.parseInt(model.getHigherUpc()));
                    if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(model.getLowerUpc())) <= pieceVsTot) &&
                            ((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(model.getLowerUpc())) <= pieceFgTot)) {
                        val = val + 1;
                        holder.etAdjPieceQty.setText(String.valueOf(val));
                    }
                } else {
                    if ((Integer.parseInt(String.valueOf(val)) < Integer.parseInt(model.getTotalpcs())) &&
                            (Integer.parseInt(String.valueOf(val)) < Integer.parseInt(model.getTotalpcsFoc()))) {
                        val = val + 1;
                        holder.etAdjPieceQty.setText(String.valueOf(val));
                    }
                }
//
            } else {

                holder.etAdjPieceQty.setText(String.valueOf(1));
                int newPieceVal = Integer.parseInt(holder.etAdjPieceQty.getText().toString());
                if (((Integer.parseInt(String.valueOf(newPieceVal + 1)) * Integer.parseInt(model.getLowerUpc())) <= Integer.parseInt(model.getTotalpcs())) &&
                        ((Integer.parseInt(String.valueOf(newPieceVal + 1)) * Integer.parseInt(model.getLowerUpc())) <= Integer.parseInt(model.getTotalpcsFoc()))) {
                } else {
                    holder.etAdjPieceQty.setText("");
                }
            }
            isEditing = false;
            if (holder.etAdjPieceQty.getText().toString().equals("")) {
                item_list.get(position).setPieceQty("0");
            } else {
                item_list.get(position).setPieceQty(holder.etAdjPieceQty.getText().toString());
            }
            notifyItemChanged(position);
            //  listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
            listener.PlusPressed(position);
            //        holder.etAdjPieceQty.clearFocus();
//        Log.d("qtylower", model.getLowerUpc());
//
//        if (holder.etAdjPieceQty.getText().length() > 0) {
//            int val = Integer.parseInt(holder.etAdjPieceQty.getText().toString());
//            if (holder.etAdjCaseQty.getText().length() > 0) {
//                int caseVal = Integer.parseInt(holder.etAdjCaseQty.getText().toString());
//                int pieceVsTot = Integer.parseInt(model.getTotalpcs()) - (caseVal * Integer.parseInt(model.getHigherUpc()));
//                if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(model.getLowerUpc())) <= pieceVsTot)) {
//                    val = val + 1;
//                    holder.etAdjPieceQty.setText(String.valueOf(val));
//
//
//                } else {
//                    showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                            cContext.getResources().getString(R.string.ok), "", "", "");
//                    //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                }
//            } else {
//                if ((Integer.parseInt(String.valueOf(val)) < Integer.parseInt(model.getTotalpcs()))) {
//                    val = val + 1;
//                    holder.etAdjPieceQty.setText(String.valueOf(val));
//
//                } else {
//                    showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                            cContext.getResources().getString(R.string.ok), "", "", "");
//                    //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                }
//            }
////
//        } else {
//            if (holder.etAdjPieceQty.getText().length() > 0) {
//                int caseVal = Integer.parseInt(holder.etAdjCaseQty.getText().toString());
//                int pieceVsTot = Integer.parseInt(model.getTotalpcs()) - (caseVal * Integer.parseInt(model.getHigherUpc()));
//                if (((Integer.parseInt("1") * Integer.parseInt(model.getLowerUpc())) <= pieceVsTot)) {
//                    holder.etAdjPieceQty.setText(String.valueOf(1));
//                } else {
//                    showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                            cContext.getResources().getString(R.string.ok), "", "", "");
//                    //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                }
//            }
//            else {
//
//                holder.etAdjPieceQty.setText(String.valueOf(1));
//                int newPieceVal = Integer.parseInt(holder.etAdjPieceQty.getText().toString());
//                if (((Integer.parseInt(String.valueOf(newPieceVal)) * Integer.parseInt(model.getLowerUpc())) <= Integer.parseInt(model.getTotalpcs()))) {
//
//                } else {
//                    showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                            cContext.getResources().getString(R.string.ok), "", "", "");
//                    // Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                    holder.etAdjPieceQty.setText("");
//                }
//            }
//        }
//        isEditing = false;
//        if (holder.etAdjPieceQty.getText().toString().equals("")) {
//            item_list.get(position).setPieceQty("0");
//        } else {
//            item_list.get(position).setPieceQty(holder.etAdjPieceQty.getText().toString());
//        }
//        Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
//                (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
//        model.setLineTotal(String.valueOf(total));
//       // holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
//        int orderedQty = 0;
//        try {
//            orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
//                    + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
//        } catch (Exception ex) {
//
//        }
//        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
//      //  holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");
//        notifyItemChanged(position);
//        //  listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
//        listener.PlusPressed(position);

            handleCsPlusIvClickBatch(holder, position, model);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }

    }

    private void handlePcMinusIvClick1(FreeGoodAdapter.ViewHolderItem holder, int position, SalesDetailDataModel model) {
        try {
            holder.etAdjPieceQty.clearFocus();
            if (holder.etAdjPieceQty.getText().length() > 0) {
                handlePcMinusIvClickBatchLIFO(holder, position, model);

                int val = Integer.parseInt(holder.etAdjPieceQty.getText().toString());
                if (val > 0) {
                    holder.liPcMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    val = val - 1;
                    if (val == 0) {
                        holder.etAdjPieceQty.setText("");
                    } else {
                        holder.etAdjPieceQty.setText(String.valueOf(val));
                    }

                    isEditing = false;
                    item_list.get(position).setPieceQty(String.valueOf(val));
                    Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                            (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                    model.setLineTotal(String.valueOf(total));
                    //   holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                    int orderedQty = 0;
                    try {
                        orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                                + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                    } catch (Exception ex) {

                    }
                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                    // holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");
                    notifyItemChanged(position);
                    // listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                    listener.PlusPressed(position);
                }
            } else {
//            showAlertDialog(cContext.getResources().getString(R.string.alert), "Entered qty is greater than Van Stock!..",
//                    cContext.getResources().getString(R.string.ok), "", "", "");
                //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                holder.etAdjPieceQty.setText("");
                isEditing = false;
                item_list.get(position).setPieceQty("0");

                Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                        (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                model.setLineTotal(String.valueOf(total));
                //   holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                int orderedQty = 0;
                try {
                    orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                            + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                } catch (Exception ex) {

                }
                item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                //   holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");
                notifyItemChanged(position);
                //  listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                listener.PlusPressed(position);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }

    }
    private void handlePcMinusIvClickBatchLIFO(FreeGoodAdapter.ViewHolderItem holder, int position, SalesDetailDataModel model) {
        try {
            ArrayList<BatchArrayList> originalBatchList = StockBatchTableAdapter.getAllBatchDataForSales(model.getItmId(), "Y");
            ArrayList<BatchArrayList> lifoList = new ArrayList<>(originalBatchList);
            Collections.reverse(lifoList); // only reverse for processing logic
            HashMap<String, String> updatedLiQtyMap = new HashMap<>();

            if (model.getWeighingItem().equals("Y")) {
                double valToRemove = 0;
                try {
                    valToRemove = Double.parseDouble(item_list.get(position).getLowerUpc()) * 1;
                } catch (Exception ex) {
                    ex.printStackTrace();
                }

                // Map to store updated liQtys (key = batchCode)


                for (BatchArrayList batch : lifoList) {
                    String batchCode = batch.getBatch_Code();
                    double liQty = 0;
                    try {
                        liQty = Double.parseDouble(FOCTempBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "FC"));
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
            } else {
                int valToRemove = 0;
                try {
                    valToRemove = Integer.parseInt(item_list.get(position).getLowerUpc()) * 1;
                } catch (Exception ex) {
                    ex.printStackTrace();
                }

                for (BatchArrayList batch : lifoList) {
                    String batchCode = batch.getBatch_Code();
                    int liQty = 0;
                    try {
                        liQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "FC"));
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
                data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(model.getItmId()) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
                data.setBatchUomId(batch.getBatch_Uom());
                data.setDspSerialId(batch.getDspSerialId());
                data.setDspDetailId(batch.getDspDetailId());
                data.setItemId(model.getItmId());
                data.setTransType("FC");
                data.setSpec("Y");


                if (model.getWeighingItem().equals("Y")) {
                    double alreadyUsedQty = 0;
                    double alreadyUsedFGQty = 0;
                    double alreadyUsedSLQty = 0;
                    try {
                        alreadyUsedSLQty = Double.parseDouble(SalesBatchTableAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId(), "SL"));
                        alreadyUsedFGQty = Double.parseDouble(FreeGoodTempBatchAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId()));
                        alreadyUsedQty = alreadyUsedFGQty + alreadyUsedSLQty;

                    } catch (Exception ignored) {
                    }

                    double sysQty = Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;
                    String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : FOCTempBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "FC");

                    data.setLiQty(updatedLiQty);
                    data.setSysQty(String.valueOf(sysQty));
                } else {
                    int alreadyUsedQty = 0;
                    int alreadyUsedFGQty = 0;
                    int alreadyUsedSLQty = 0;
                    try {
                        alreadyUsedSLQty = Integer.parseInt(SalesBatchTableAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId(), "SL"));
                        alreadyUsedFGQty = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId()));
                        alreadyUsedQty = alreadyUsedFGQty + alreadyUsedSLQty;

                    } catch (Exception ignored) {
                    }
//            int alreadyUsedQty = 0;
//            try {
//                alreadyUsedQty = Integer.parseInt(SalesBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "SL"));
//            } catch (Exception ignored) {}

                    int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
                    String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : FOCTempBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "FC");

                    data.setLiQty(updatedLiQty);
                    data.setSysQty(String.valueOf(sysQty));
                }
                data.setAdjQty("0");

                batch_list.add(data); // preserve original order
            }

            FOCTempBatchTableAdapter.insertAllBatchData(batch_list); // final insert with original order
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }



    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
                .with(cContext)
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
}