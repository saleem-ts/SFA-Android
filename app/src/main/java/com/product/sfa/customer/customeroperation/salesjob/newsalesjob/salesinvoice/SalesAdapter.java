
package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice;

import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.wifi.p2p.WifiP2pManager;
import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextWatcher;
import android.text.method.DigitsKeyListener;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.PromotionListAssignment;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesserial.SalesSerialActivity;
import com.product.sfa.inventory.loadin.loadindetails.DecimalDigitsInputFilter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;

import com.product.sfa.utils.sqlite.adapter.FOCTempBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.zip.DeflaterOutputStream;

public class SalesAdapter extends RecyclerView.Adapter<SalesAdapter.ViewHolderItem> implements  CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<SalesDetailDataModel> item_list;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    String isPage,isApproved,cusId,payType;
    SalesListener listener;
    PromotionListAssignment promoassignmentListener;
    Boolean isEditing = false;
    LanguageManager languageManager;
    boolean higher = false, lower = false;
    private long lastClickTime = 0;
    boolean isNavigating = false;

    public SalesAdapter(Context cContext, ArrayList<SalesDetailDataModel> item_list, String isPage,String isApproved,String cusId,String payType) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.isPage = isPage;
        this.isApproved = isApproved;
        this.listener = (SalesListener) cContext;
        this.cusId = cusId;
        this.payType = payType;
        languageManager = new LanguageManager(cContext);
        RouteItemsSelUOMTableAdapter.init(cContext);
        PriceChangeTempTableAdapter.init(cContext);
        StockBatchTableAdapter.init(cContext);
        SalesBatchTableAdapter.init(cContext);
        FOCTempBatchTableAdapter.init(cContext);
        RouteItemsTableAdapter.init(cContext);
        ItemsUOMTableAdapter.init(cContext);
    }

    public SalesAdapter.ViewHolderItem onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.sales_adapter1, parent, false);
        return new SalesAdapter.ViewHolderItem(view, new CustomTextWatcher(), cContext);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @SuppressLint("ResourceAsColor")
    public void onBindViewHolder(SalesAdapter.ViewHolderItem holder, int position) {

        try{

        SalesDetailDataModel model = item_list.get(position);

        enableViews(holder);
            if (model.getWeighing_item().equals("Y")) {
                holder.etCaseQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                holder.etCaseQty.setFilters(new InputFilter[]{
                        new DecimalDigitsInputFilter(true, Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
                });
                holder.etPieceQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            } else {
                holder.etCaseQty.setInputType(InputType.TYPE_CLASS_NUMBER);
                holder.etPieceQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            }

//        holder.etCaseQty.setText("");
//        holder.etPieceQty.setText("");
//        holder.csdelivery.setText("");
//        holder.pcdelivery.setText("");
//            if (model.getWeighing_item().equals("Y")) {
//                //Allow decimals
//                holder.etCaseQty.setInputType(
//                        InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL
//                );
//                holder.etCaseQty.setFilters(new InputFilter[]{
//                        new DecimalDigitsInputFilter(true, Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
//                });
//
//            } else {
//                // Only integers
//
//                holder.etCaseQty.setInputType(
//                        InputType.TYPE_CLASS_NUMBER
//                );
//                holder.etPieceQty.setInputType(
//                        InputType.TYPE_CLASS_NUMBER
//                );
//                holder.etCaseQty.setFilters(new InputFilter[]{
//                        new DecimalDigitsInputFilter(false,0)
//                });
//                holder.etPieceQty.setFilters(new InputFilter[]{
//                        new DecimalDigitsInputFilter(false,0)
//                });
//            }

        holder.itmCode.setText(model.getItm_code());

        holder.tvHigherUom.setVisibility(View.VISIBLE);
        holder.tvLowerUom.setVisibility(View.VISIBLE);
        holder.tvHigherUom.setText(model.gethUomName());
        holder.tvLowerUom.setText(model.getlUomName());

        if(model.getRcs_EnableFrequentlyBoughtItems().equals("1")){
            holder.tvFreqBoughtItemsStatus.setVisibility(View.VISIBLE);
        }else {
            holder.tvFreqBoughtItemsStatus.setVisibility(View.GONE);
        }

        if (model.gethUomName().equals(model.getlUomName())|| model.getlUomName().equals("")) {
            disableViews(holder);
        }


        updatePriceChangeStatus(holder,model);

        holder.itemName.setText(model.getItm_name());


        if (model.getSpec().equals("Y")){

            holder.tvIsBatch.setVisibility(View.VISIBLE);
            holder.tvIsBatch.setText(R.string.batch);
            holder.tvIsBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));

        }
        else if(model.getSpec().equals("S")){
            holder.tvIsBatch.setVisibility(View.VISIBLE);
            holder.tvIsBatch.setText(R.string.serial);
            holder.tvIsBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
        }
        else {

            holder.tvIsBatch.setVisibility(View.GONE);

        }
            if(model.getWeighing_item().equals("Y")){
                double csQty  = toSafeDouble(model.getCaseQty());
                double pcQty = toSafeDouble(model.getPieceQty());
//                if (csQty > 0) {
//                    holder.etCaseQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", csQty));
//                } else {
//                    holder.etCaseQty.setText("");
//                }
//                if (pcQty > 0) {
//                    holder.etPieceQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", pcQty));
//                } else {
//                    holder.etPieceQty.setText("");
//                }
                String formattedCs = csQty > 0 ? String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", csQty) : "";
// Only update if the text is different
                if (!holder.etCaseQty.getText().toString().equals(formattedCs)) {
                    holder.etCaseQty.setText(formattedCs);
                }
                String formattedPc = pcQty > 0 ? String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", pcQty) : "";
// Only update if the text is different
                if (!holder.etPieceQty.getText().toString().equals(formattedPc)) {
                    holder.etPieceQty.setText(formattedPc);
                }
            }
            else {
//                if (toSafeDouble(model.getCaseQty()) > 0) {
//                    holder.etCaseQty.setText(model.getCaseQty());
//                } else {
//                    holder.etCaseQty.setText("");
//                }
//                if (toSafeDouble(model.getPieceQty()) > 0) {
//                    holder.etPieceQty.setText(model.getPieceQty());
//                } else {
//                    holder.etPieceQty.setText("");
//                }
                String caseQtyStr = toSafeDouble(model.getCaseQty()) > 0 ? model.getCaseQty() : "";
                if (!holder.etCaseQty.getText().toString().equals(caseQtyStr)) {
                    holder.etCaseQty.setText(caseQtyStr);
                }
                String pieceQtyStr = toSafeDouble(model.getPieceQty()) > 0 ? model.getPieceQty() : "";
                if (!holder.etPieceQty.getText().toString().equals(pieceQtyStr)) {
                    holder.etPieceQty.setText(pieceQtyStr);
                }
            }


        double caseQty = toSafeDouble(model.getCaseQty());
        double pieceQty = toSafeDouble(model.getPieceQty());

        if (caseQty > 0 || pieceQty > 0) {
//        if (Double.parseDouble(model.getCaseQty()) > 0 || Double.parseDouble(model.getPieceQty()) > 0) {
            if(model.getWeighing_item().equals("Y")){
                //   holder.casePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getCasePrice())));
//                holder.etCaseQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getCaseQty())));
//                holder.etPieceQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getPieceQty())));
                double csQty  = toSafeDouble(model.getCaseQty());
                double pcQty = toSafeDouble(model.getPieceQty());

                holder.etCaseQty.setText(
                        String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", csQty)
                );

                holder.etPieceQty.setText(
                        String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", pcQty)
                );
            }
            else {
                holder.etCaseQty.setText(model.getCaseQty());
                holder.etPieceQty.setText(model.getPieceQty());

            }

            if (model.getCaseQty().equals("0")) {
                holder.etCaseQty.setText("");
            }
            if (model.getPieceQty().equals("0")) {
                holder.etPieceQty.setText("");
            }
        }
        if(model.getWeighing_item().equals("Y")){
            holder.tvCsVanStock.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getCaseVanStock())));
            holder.tvPcVanStock.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getPieceVanStock())));
        }
        else {
            holder.tvCsVanStock.setText(model.getCaseVanStock());
            holder.tvPcVanStock.setText(model.getPieceVanStock());
        }
        if(languageManager.getLang().equals("en")) {
            if (model.getWeighing_item().equals("Y")) {
                holder.totPc.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getTotalpcs())) + " " + RouteItemsSelUOMTableAdapter.getMinUom(model.getCld_itm_id()) + ")");

            } else {
                holder.totPc.setText(model.getTotalpcs() + " " + RouteItemsSelUOMTableAdapter.getMinUom(model.getCld_itm_id()) + ")");
            }
        }
        else {
            if (model.getWeighing_item().equals("Y")) {
                holder.totPc.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getTotalpcs())) + " " + RouteItemsSelUOMTableAdapter.getMinUomAR(model.getCld_itm_id()) + ")");

            } else {
                holder.totPc.setText(model.getTotalpcs() + " " + RouteItemsSelUOMTableAdapter.getMinUomAR(model.getCld_itm_id()) + ")");
            }
        }
        holder.tvStockHuomname.setText(model.getHuomname());
        holder.tvStockLuomname.setText(model.getLuomname());
        if(model.getCasePrice() != null && !model.getCasePrice().equals(""))
            holder.casePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getCasePrice())));
        if (model.getPiecePrice() != null &&!model.getPiecePrice().equals(""))
            holder.piecePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getPiecePrice())));


        if(model.getlUomName().equals(""))
        {
            holder.piecePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));

        }
        holder.csPlusIv.setImageResource(R.drawable.plus);
        holder.csMinusIv.setImageResource(R.drawable.minus);
        holder.pcPlusIv.setImageResource(R.drawable.plus);
        holder.pcMinusIV.setImageResource(R.drawable.minus);

        holder.csPlusIv.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                {
                    double priceH = 0.0;
                    try { priceH = Double.parseDouble(model.getCasePrice()); } catch (Exception ignored) {}

                    if(priceH > 0) {
                        long now = System.currentTimeMillis();
                        if (now - lastClickTime < 800) return; // ignore if within 800ms
                        lastClickTime = now;

                        if (model.getSpec().equals("Y")) {
                            int batchcount = StockBatchTableAdapter.getBatchCount(model.getItmId(), "Y");
                            if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {
                                Intent intent;
                                intent = new Intent(cContext, ItemDetailActivity.class);
                                intent.putExtra("ItemId", model.getItmId());
                                intent.putExtra("ItemCode", model.getItm_code());
                                intent.putExtra("ItemName", model.getItm_name());
                                intent.putExtra("item_image", model.getPrd_image());
                                intent.putExtra("ItemDesc", "");
                                intent.putExtra("Type", model.getSpec());
                                intent.putExtra("Index", String.valueOf(model.getIndex()));
                                intent.putExtra("dspId", "");
                                //  intent.putExtra("weighingItem", "");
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
                                intent.putExtra("vanStockHuom", model.getHuomname());
                                intent.putExtra("vanStockLuom", model.getLuomname());
                                intent.putExtra("vanStockHqty", model.getCaseVanStock());
                                intent.putExtra("vanStockLqty", model.getPieceVanStock());
                                intent.putExtra("totalCount", holder.totPc.getText().toString());
                                intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                                intent.putExtra("customerId", cusId);
                                intent.putExtra("payType", payType);
                                intent.putExtra("isPage", isPage);
                                intent.putExtra("ApprovalStatus", "");
                                intent.putExtra("lineNumber", "");
                                intent.putExtra("reasonId", "0");
                                intent.putExtra("mustsell", model.getIs_mus_sell_item());
                                intent.putExtra("promo", model.getIs_promotion());
                                intent.putExtra("linetotal", model.getLineTotal());
                                intent.putExtra("weighingItem", model.getWeighing_item());
                                //intent.putExtra("status",model.getStatus());
                                ((SalesActivity) cContext).startActivityForResult(intent, 1);
                            } else {
                                handleCsPlusIvClick1(holder, position, model);

                            }
                        } else if (model.getSpec().equals("S")) {
                            Intent intent;
                            intent = new Intent(cContext, SalesSerialActivity.class);
                            intent.putExtra("ItemId", model.getItmId());
                            intent.putExtra("ItemCode", model.getItm_code());
                            intent.putExtra("ItemName", model.getItm_name());
                            intent.putExtra("item_image", model.getPrd_image());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", model.getSpec());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", "");
                            intent.putExtra("weighingItem", "");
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
                            intent.putExtra("vanStockHuom", model.getHuomname());
                            intent.putExtra("vanStockLuom", model.getLuomname());
                            intent.putExtra("vanStockHqty", model.getCaseVanStock());
                            intent.putExtra("vanStockLqty", model.getPieceVanStock());
                            intent.putExtra("totalCount", holder.totPc.getText().toString());
                            intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                            intent.putExtra("customerId", cusId);
                            intent.putExtra("payType", payType);
                            intent.putExtra("isPage", isPage);
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("mustsell", model.getIs_mus_sell_item());
                            intent.putExtra("promo", model.getIs_promotion());
                            intent.putExtra("linetotal", model.getLineTotal());
                            //intent.putExtra("status",model.getStatus());
                            ((SalesActivity) cContext).startActivityForResult(intent, 1);
                        } else {
                            handleCsPlusIvClick(holder, position, model);
                        }
                    }else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.price_is_zero),
                                    "", cContext.getResources().getString(R.string.ok), "", "");
                        }
                }

            }
        });
        holder.csMinusIv.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                long now = System.currentTimeMillis();
                if (now - lastClickTime < 800) return; // ignore if within 800ms
                lastClickTime = now;

                if (model.getSpec().equals("Y")) {
                    int batchcount = StockBatchTableAdapter.getBatchCount( model.getItmId(),"Y");
                    if(LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)){
                        Intent intent;
                        intent = new Intent(cContext, ItemDetailActivity.class);
                        intent.putExtra("ItemId", model.getItmId());
                        intent.putExtra("ItemCode", model.getItm_code());
                        intent.putExtra("ItemName", model.getItm_name());
                        intent.putExtra("item_image", model.getPrd_image());
                        intent.putExtra("ItemDesc", "");
                        intent.putExtra("Type", model.getSpec());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId", "");
                        //intent.putExtra("weighingItem", "");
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
                        intent.putExtra("vanStockHuom", model.getHuomname());
                        intent.putExtra("vanStockLuom", model.getLuomname());
                        intent.putExtra("vanStockHqty", model.getCaseVanStock());
                        intent.putExtra("vanStockLqty", model.getPieceVanStock());
                        intent.putExtra("totalCount", holder.totPc.getText().toString());
                        intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                        intent.putExtra("customerId", cusId);
                        intent.putExtra("payType", payType);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("ApprovalStatus", "");
                        intent.putExtra("lineNumber", "");
                        intent.putExtra("reasonId", "0");
                        intent.putExtra("mustsell", model.getIs_mus_sell_item());
                        intent.putExtra("promo", model.getIs_promotion());
                        intent.putExtra("linetotal", model.getLineTotal());
                        intent.putExtra("weighingItem", model.getWeighing_item());
                        //intent.putExtra("status",model.getStatus());
                        ((SalesActivity) cContext).startActivityForResult(intent, 1);
                    }else {
                        handleCsMinusIvClick1(holder, position, model);
                    }
                }
                else if (model.getSpec().equals("S")) {
                    Intent intent;
                    intent = new Intent(cContext,SalesSerialActivity.class);
                    intent.putExtra("ItemId", model.getItmId());
                    intent.putExtra("ItemCode", model.getItm_code());
                    intent.putExtra("ItemName", model.getItm_name());
                    intent.putExtra("item_image", model.getPrd_image());
                    intent.putExtra("ItemDesc", "");
                    intent.putExtra("Type", model.getSpec());
                    intent.putExtra("Index", String.valueOf(model.getIndex()));
                    intent.putExtra("dspId", "");
                    intent.putExtra("weighingItem", "");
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
                    intent.putExtra("vanStockHuom", model.getHuomname());
                    intent.putExtra("vanStockLuom", model.getLuomname());
                    intent.putExtra("vanStockHqty", model.getCaseVanStock());
                    intent.putExtra("vanStockLqty", model.getPieceVanStock());
                    intent.putExtra("totalCount", holder.totPc.getText().toString());
                    intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                    intent.putExtra("customerId", cusId);
                    intent.putExtra("payType", payType);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("ApprovalStatus", "");
                    intent.putExtra("lineNumber", "");
                    intent.putExtra("reasonId", "0");
                    intent.putExtra("mustsell", model.getIs_mus_sell_item());
                    intent.putExtra("promo", model.getIs_promotion());
                    intent.putExtra("linetotal", model.getLineTotal());
                    //intent.putExtra("status",model.getStatus());
                    ((SalesActivity) cContext).startActivityForResult(intent, 1);
                }
                else {
                    handleCsMinusIvClick(holder, position, model);
                }
            }
        });
        holder.pcPlusIv.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                {
                    double priceL = 0.0;

                    try { priceL = Double.parseDouble(model.getPiecePrice()); } catch (Exception ignored) {}
                    if(priceL > 0) {
                        long now = System.currentTimeMillis();
                        if (now - lastClickTime < 800) return; // ignore if within 800ms
                        lastClickTime = now;
                        if (model.getSpec().equals("Y")) {
                            int batchcount = StockBatchTableAdapter.getBatchCount(model.getItmId(), "Y");
                            if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {
                                Intent intent;
                                intent = new Intent(cContext, ItemDetailActivity.class);
                                intent.putExtra("ItemId", model.getItmId());
                                intent.putExtra("ItemCode", model.getItm_code());
                                intent.putExtra("ItemName", model.getItm_name());
                                intent.putExtra("item_image", model.getPrd_image());
                                intent.putExtra("ItemDesc", "");
                                intent.putExtra("Type", model.getSpec());
                                intent.putExtra("Index", String.valueOf(model.getIndex()));
                                intent.putExtra("dspId", "");
                                // intent.putExtra("weighingItem", "");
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
                                intent.putExtra("vanStockHuom", model.getHuomname());
                                intent.putExtra("vanStockLuom", model.getLuomname());
                                intent.putExtra("vanStockHqty", model.getCaseVanStock());
                                intent.putExtra("vanStockLqty", model.getPieceVanStock());
                                intent.putExtra("totalCount", holder.totPc.getText().toString());
                                intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                                intent.putExtra("customerId", cusId);
                                intent.putExtra("payType", payType);
                                intent.putExtra("isPage", isPage);
                                intent.putExtra("ApprovalStatus", "");
                                intent.putExtra("lineNumber", "");
                                intent.putExtra("reasonId", "0");
                                intent.putExtra("mustsell", model.getIs_mus_sell_item());
                                intent.putExtra("promo", model.getIs_promotion());
                                intent.putExtra("linetotal", model.getLineTotal());
                                intent.putExtra("weighingItem", model.getWeighing_item());
                                //intent.putExtra("status",model.getStatus());
                                ((SalesActivity) cContext).startActivityForResult(intent, 1);
                            } else {
                                handlePcPlusIvClick1(holder, position, model);
                            }
                        } else if (model.getSpec().equals("S")) {
                            Intent intent;
                            intent = new Intent(cContext, SalesSerialActivity.class);
                            intent.putExtra("ItemId", model.getItmId());
                            intent.putExtra("ItemCode", model.getItm_code());
                            intent.putExtra("ItemName", model.getItm_name());
                            intent.putExtra("item_image", model.getPrd_image());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", model.getSpec());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", "");
                            intent.putExtra("weighingItem", "");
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
                            intent.putExtra("vanStockHuom", model.getHuomname());
                            intent.putExtra("vanStockLuom", model.getLuomname());
                            intent.putExtra("vanStockHqty", model.getCaseVanStock());
                            intent.putExtra("vanStockLqty", model.getPieceVanStock());
                            intent.putExtra("totalCount", holder.totPc.getText().toString());
                            intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                            intent.putExtra("customerId", cusId);
                            intent.putExtra("payType", payType);
                            intent.putExtra("isPage", isPage);
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("mustsell", model.getIs_mus_sell_item());
                            intent.putExtra("promo", model.getIs_promotion());
                            intent.putExtra("linetotal", model.getLineTotal());
                            //intent.putExtra("status",model.getStatus());
                            ((SalesActivity) cContext).startActivityForResult(intent, 1);
                        } else {
                            handlePcPlusIvClick(holder, position, model);
                        }
                    }else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.price_is_zero),
                                    "", cContext.getResources().getString(R.string.ok), "", "");
                        }
                }

            }
        });
        holder.pcMinusIV.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                long now = System.currentTimeMillis();
                if (now - lastClickTime < 800) return; // ignore if within 800ms
                lastClickTime = now;

                if (model.getSpec().equals("Y")) {
                    int batchcount = StockBatchTableAdapter.getBatchCount( model.getItmId(),"Y");
                    if(LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)){
                        Intent intent;
                        intent = new Intent(cContext, ItemDetailActivity.class);
                        intent.putExtra("ItemId", model.getItmId());
                        intent.putExtra("ItemCode", model.getItm_code());
                        intent.putExtra("ItemName", model.getItm_name());
                        intent.putExtra("item_image", model.getPrd_image());
                        intent.putExtra("ItemDesc", "");
                        intent.putExtra("Type", model.getSpec());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId", "");
                        intent.putExtra("weighingItem", model.getWeighing_item());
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
                        intent.putExtra("vanStockHuom", model.getHuomname());
                        intent.putExtra("vanStockLuom", model.getLuomname());
                        intent.putExtra("vanStockHqty", model.getCaseVanStock());
                        intent.putExtra("vanStockLqty", model.getPieceVanStock());
                        intent.putExtra("totalCount", holder.totPc.getText().toString());
                        intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                        intent.putExtra("customerId", cusId);
                        intent.putExtra("payType", payType);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("ApprovalStatus", "");
                        intent.putExtra("lineNumber", "");
                        intent.putExtra("reasonId", "0");
                        intent.putExtra("mustsell", model.getIs_mus_sell_item());
                        intent.putExtra("promo", model.getIs_promotion());
                        intent.putExtra("linetotal", model.getLineTotal());
                        //intent.putExtra("status",model.getStatus());
                        ((SalesActivity) cContext).startActivityForResult(intent, 1);
                    }else {
                        handlePcMinusIvClick1(holder, position, model);
                    }
                }
                else if (model.getSpec().equals("S")) {
                    Intent intent;
                    intent = new Intent(cContext,SalesSerialActivity.class);
                    intent.putExtra("ItemId", model.getItmId());
                    intent.putExtra("ItemCode", model.getItm_code());
                    intent.putExtra("ItemName", model.getItm_name());
                    intent.putExtra("item_image", model.getPrd_image());
                    intent.putExtra("ItemDesc", "");
                    intent.putExtra("Type", model.getSpec());
                    intent.putExtra("Index", String.valueOf(model.getIndex()));
                    intent.putExtra("dspId", "");
                    intent.putExtra("weighingItem", model.getWeighing_item());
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
                    intent.putExtra("vanStockHuom", model.getHuomname());
                    intent.putExtra("vanStockLuom", model.getLuomname());
                    intent.putExtra("vanStockHqty", model.getCaseVanStock());
                    intent.putExtra("vanStockLqty", model.getPieceVanStock());
                    intent.putExtra("totalCount", holder.totPc.getText().toString());
                    intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                    intent.putExtra("customerId", cusId);
                    intent.putExtra("payType", payType);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("ApprovalStatus", "");
                    intent.putExtra("lineNumber", "");
                    intent.putExtra("reasonId", "0");
                    intent.putExtra("mustsell", model.getIs_mus_sell_item());
                    intent.putExtra("promo", model.getIs_promotion());
                    intent.putExtra("linetotal", model.getLineTotal());
                    //intent.putExtra("status",model.getStatus());
                    ((SalesActivity) cContext).startActivityForResult(intent, 1);
                }
                else {
                    handlePcMinusIvClick(holder, position, model);
                }
            }
        });
        holder.etCaseQty.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                holder.etCaseQty.requestFocus();
                return false;
            }
        });
        holder.etPieceQty.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                holder.etPieceQty.requestFocus();
                return false;
            }
        });
        holder.etCaseQty.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                double priceH = 0.0;
                try { priceH = Double.parseDouble(model.getCasePrice()); } catch (Exception ignored) {}

                if(priceH > 0) {
                    // prevent double click within 800 ms
                    long now = System.currentTimeMillis();
                    if (now - lastClickTime < 800) return;
                    lastClickTime = now;

                    if (model.getSpec().equals("S")) {
                        Intent intent;
                        intent = new Intent(cContext, SalesSerialActivity.class);
                        intent.putExtra("ItemId", model.getItmId());
                        intent.putExtra("ItemCode", model.getItm_code());
                        intent.putExtra("ItemName", model.getItm_name());
                        intent.putExtra("item_image", model.getPrd_image());
                        intent.putExtra("ItemDesc", "");
                        intent.putExtra("Type", model.getSpec());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId", "");
                        intent.putExtra("weighingItem", "");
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
                        intent.putExtra("vanStockHuom", model.getHuomname());
                        intent.putExtra("vanStockLuom", model.getLuomname());
                        intent.putExtra("vanStockHqty", model.getCaseVanStock());
                        intent.putExtra("vanStockLqty", model.getPieceVanStock());
                        intent.putExtra("totalCount", holder.totPc.getText().toString());
                        intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                        intent.putExtra("customerId", cusId);
                        intent.putExtra("payType", payType);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("ApprovalStatus", "");
                        intent.putExtra("lineNumber", "");
                        intent.putExtra("reasonId", "0");
                        intent.putExtra("mustsell", model.getIs_mus_sell_item());
                        intent.putExtra("promo", model.getIs_promotion());
                        intent.putExtra("linetotal", model.getLineTotal());
                        //intent.putExtra("status",model.getStatus());
                        ((SalesActivity) cContext).startActivityForResult(intent, 1);
                    } else if (model.getSpec().equals("Y")) {
                        int batchcount = StockBatchTableAdapter.getBatchCount(model.getItmId(), "Y");
                        if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {
                            Intent intent;
                            intent = new Intent(cContext, ItemDetailActivity.class);
                            intent.putExtra("ItemId", model.getItmId());
                            intent.putExtra("ItemCode", model.getItm_code());
                            intent.putExtra("ItemName", model.getItm_name());
                            intent.putExtra("item_image", model.getPrd_image());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", model.getSpec());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", "");
                            intent.putExtra("weighingItem", model.getWeighing_item());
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
                            intent.putExtra("vanStockHuom", model.getHuomname());
                            intent.putExtra("vanStockLuom", model.getLuomname());
                            intent.putExtra("vanStockHqty", model.getCaseVanStock());
                            intent.putExtra("vanStockLqty", model.getPieceVanStock());
                            intent.putExtra("totalCount", holder.totPc.getText().toString());
                            intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                            intent.putExtra("customerId", cusId);
                            intent.putExtra("payType", payType);
                            intent.putExtra("isPage", isPage);
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("mustsell", model.getIs_mus_sell_item());
                            intent.putExtra("promo", model.getIs_promotion());
                            intent.putExtra("linetotal", model.getLineTotal());
                            //intent.putExtra("status",model.getStatus());
                            ((SalesActivity) cContext).startActivityForResult(intent, 1);
                        } else {

                        }
                    } else {
//                    handlePcMinusIvClick(holder, position, model);
                    }
                }else {
                     showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.price_is_zero),
                                    "", cContext.getResources().getString(R.string.ok), "", "");
                }

            }
        });
        holder.etPieceQty.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                double priceL = 0.0;

                try { priceL = Double.parseDouble(model.getPiecePrice()); } catch (Exception ignored) {}
                if(priceL > 0) {
                    // prevent double click within 800 ms
                    long now = System.currentTimeMillis();
                    if (now - lastClickTime < 800) return;
                    lastClickTime = now;

                    if (model.getSpec().equals("S")) {
                        Intent intent;
                        intent = new Intent(cContext, SalesSerialActivity.class);
                        intent.putExtra("ItemId", model.getItmId());
                        intent.putExtra("ItemCode", model.getItm_code());
                        intent.putExtra("ItemName", model.getItm_name());
                        intent.putExtra("item_image", model.getPrd_image());
                        intent.putExtra("ItemDesc", "");
                        intent.putExtra("Type", model.getSpec());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId", "");
                        intent.putExtra("weighingItem", "");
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
                        intent.putExtra("vanStockHuom", model.getHuomname());
                        intent.putExtra("vanStockLuom", model.getLuomname());
                        intent.putExtra("vanStockHqty", model.getCaseVanStock());
                        intent.putExtra("vanStockLqty", model.getPieceVanStock());
                        intent.putExtra("totalCount", holder.totPc.getText().toString());
                        intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                        intent.putExtra("customerId", cusId);
                        intent.putExtra("payType", payType);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("ApprovalStatus", "");
                        intent.putExtra("lineNumber", "");
                        intent.putExtra("reasonId", "0");
                        intent.putExtra("mustsell", model.getIs_mus_sell_item());
                        intent.putExtra("promo", model.getIs_promotion());
                        intent.putExtra("linetotal", model.getLineTotal());
                        //intent.putExtra("status",model.getStatus());
                        ((SalesActivity) cContext).startActivityForResult(intent, 1);
                    } else if (model.getSpec().equals("Y")) {
                        int batchcount = StockBatchTableAdapter.getBatchCount(model.getItmId(), "Y");
                        if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {
                            Intent intent;
                            intent = new Intent(cContext, ItemDetailActivity.class);
                            intent.putExtra("ItemId", model.getItmId());
                            intent.putExtra("ItemCode", model.getItm_code());
                            intent.putExtra("ItemName", model.getItm_name());
                            intent.putExtra("item_image", model.getPrd_image());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", model.getSpec());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", "");
                            intent.putExtra("weighingItem", model.getWeighing_item());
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
                            intent.putExtra("vanStockHuom", model.getHuomname());
                            intent.putExtra("vanStockLuom", model.getLuomname());
                            intent.putExtra("vanStockHqty", model.getCaseVanStock());
                            intent.putExtra("vanStockLqty", model.getPieceVanStock());
                            intent.putExtra("totalCount", holder.totPc.getText().toString());
                            intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                            intent.putExtra("customerId", cusId);
                            intent.putExtra("payType", payType);
                            intent.putExtra("isPage", isPage);
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("mustsell", model.getIs_mus_sell_item());
                            intent.putExtra("promo", model.getIs_promotion());
                            intent.putExtra("linetotal", model.getLineTotal());
                            //intent.putExtra("status",model.getStatus());
                            ((SalesActivity) cContext).startActivityForResult(intent, 1);
                        } else {

                        }
                    } else {
//                    handlePcMinusIvClick(holder, position, model);
                    }
                }else {
                   showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.price_is_zero),
                                    "", cContext.getResources().getString(R.string.ok), "", "");
                }

            }
        });
        holder.etCaseQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if (b) {
                    holder.textWatcher.updatePosition(position, "case", model.getIndex(), holder.tvLineTotal, holder.etCaseQty, holder.etPieceQty, holder.totEnteredPc, holder.csdelivery, holder.pcdelivery);
                    holder.etCaseQty.addTextChangedListener(holder.textWatcher);
                    isEditing = true;
                } else {

                    holder.etCaseQty.removeTextChangedListener(holder.textWatcher);
                    isEditing = false;
                }

            }
        });
        holder.etPieceQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {

                if (b) {
                    holder.textWatcher.updatePosition(position, "piece", model.getIndex(), holder.tvLineTotal, holder.etPieceQty, holder.etPieceQty, holder.totEnteredPc, holder.csdelivery, holder.pcdelivery);
                    holder.etPieceQty.addTextChangedListener(holder.textWatcher);

                    isEditing = true;
                } else {
                    holder.etPieceQty.removeTextChangedListener(holder.textWatcher);
                    isEditing = false;
                }

            }
        });

        totalCalculations(holder,model,position);
        holder.rlItemLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // 🔒 Prevent accidental rapid taps
                if (isNavigating) return;
                isNavigating = true;
                v.postDelayed(() -> isNavigating = false, 1000); // Unlock after 1s

                // ⏱️ Debounce protection
                long now = System.currentTimeMillis();
                if (now - lastClickTime < 800) return;
                lastClickTime = now;

                // 🚫 Check approval lock
                if (isApproved.equals("approved")) {
                   // if (languageManager.getLang().equals("en")) {
                        showAlertDialog(
                                cContext.getString(R.string.alert),
                                cContext.getString(R.string.editing_not_possible),
                                cContext.getString(R.string.ok), "", "", ""
                        );
//                    } else {
//                        showAlertDialog(
//                                cContext.getString(R.string.alert),
//                                cContext.getString(R.string.editing_not_possible),
//                                "", cContext.getString(R.string.ok), "", ""
//                        );
//                    }
                    return;
                }

                // ✅ Handle click based on spec type
                Intent intent = null;

                if (model.getSpec().equals("Y")) {
                    intent = new Intent(cContext, ItemDetailActivity.class);
                } else if (model.getSpec().equals("S")) {
                    intent = new Intent(cContext, SalesSerialActivity.class);
                } else if (LoginSharedPref.getRotEnableMultipleUom().equals("Y")) {
                    intent = new Intent(cContext, ItemDetailActivity.class);
                }else{
                    intent = new Intent(cContext, ItemDetailActivity.class);
                }

                if (intent != null) {
                    intent.putExtra("ItemId", model.getItmId());
                    intent.putExtra("ItemCode", model.getItm_code());
                    intent.putExtra("ItemName", model.getItm_name());
                    intent.putExtra("item_image", model.getPrd_image());
                    intent.putExtra("ItemDesc", "");
                    intent.putExtra("Type", model.getSpec());
                    intent.putExtra("Index", String.valueOf(model.getIndex()));
                    intent.putExtra("weighingItem", model.getWeighing_item());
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
                    intent.putExtra("vanStockHuom", model.getHuomname());
                    intent.putExtra("vanStockLuom", model.getLuomname());
                    intent.putExtra("vanStockHqty", model.getCaseVanStock());
                    intent.putExtra("vanStockLqty", model.getPieceVanStock());
                    intent.putExtra("totalCount", holder.totPc.getText().toString());
                    intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                    intent.putExtra("customerId", cusId);
                    intent.putExtra("payType", payType);
                    intent.putExtra("ApprovalStatus", "");
                    intent.putExtra("lineNumber", "");
                    intent.putExtra("reasonId", "0");
                    intent.putExtra("mustsell", model.getIs_mus_sell_item());
                    intent.putExtra("promo", model.getIs_promotion());
                    intent.putExtra("linetotal", model.getLineTotal());

                    ((SalesActivity) cContext).startActivityForResult(intent, 1);
                }
            }
        });

//        holder.rlItemLayout.setOnClickListener(new View.OnClickListener() {
//
//            @Override
//            public void onClick(View v) {
//                if (isNavigating) return;
//                isNavigating = true;
//
//                v.postDelayed(() -> isNavigating = false, 1000); // reset after 1s
//                if(isApproved.equals("approved")){
//                    if (languageManager.getLang().equals("en")) {
//                        showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.editing_not_possible),
//                                cContext.getResources().getString(R.string.ok), "", "", "");
//                    }
//                    else {
//                        showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.editing_not_possible),
//                                "", cContext.getResources().getString(R.string.ok), "", "");
//                    }
//                }
//                else {
//                    // prevent double click within 800 ms
//                    long now = System.currentTimeMillis();
//                    if (now - lastClickTime < 800) return;
//                    lastClickTime = now;
//
//                    //
//                    //          listener.callPopup(position);
//                    if (model.getSpec().equals("Y")) {
//                        Intent intent;
//                        intent = new Intent(cContext, ItemDetailActivity.class);
//                        intent.putExtra("ItemId", model.getItmId());
//                        intent.putExtra("ItemCode", model.getItm_code());
//                        intent.putExtra("ItemName", model.getItm_name());
//                        intent.putExtra("item_image", model.getPrd_image());
//                        intent.putExtra("ItemDesc", "");
//                        intent.putExtra("Type", model.getSpec());
//                        intent.putExtra("Index", String.valueOf(model.getIndex()));
//                        intent.putExtra("dspId", "");
//                        intent.putExtra("weighingItem", model.getWeighing_item());
//                        intent.putExtra("sysHuomName", model.getHuomname());
//                        intent.putExtra("sysHuomId", model.getSelectedHigherUom());
//                        intent.putExtra("sysHQty", model.getCaseQty());
//                        intent.putExtra("sysLuom", model.getLuomname());
//                        intent.putExtra("sysLuomId", model.getSelectedLowerUom());
//                        intent.putExtra("sysLQty", model.getPieceQty());
//                        intent.putExtra("totalPiece", model.getTotalpcs());
//                        intent.putExtra("lowerUpc", model.getLowerUpc());
//                        intent.putExtra("higherUpc", model.getHigherUpc());
//                        intent.putExtra("isPage", isPage);
//                        intent.putExtra("vanStockHuom", model.getHuomname());
//                        intent.putExtra("vanStockLuom", model.getLuomname());
//                        intent.putExtra("vanStockHqty", model.getCaseVanStock());
//                        intent.putExtra("vanStockLqty", model.getPieceVanStock());
//                        intent.putExtra("totalCount", holder.totPc.getText().toString());
//                        intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
//                        intent.putExtra("customerId", cusId);
//                        intent.putExtra("payType", payType);
//                        intent.putExtra("isPage", isPage);
//                        intent.putExtra("ApprovalStatus", "");
//                        intent.putExtra("lineNumber", "");
//                        intent.putExtra("reasonId", "0");
//                        intent.putExtra("mustsell", model.getIs_mus_sell_item());
//                        intent.putExtra("promo", model.getIs_promotion());
//                        intent.putExtra("linetotal", model.getLineTotal());
//
//                        //intent.putExtra("status",model.getStatus());
//                        ((SalesActivity) cContext).startActivityForResult(intent, 1);
//                    }
//                    if (model.getSpec().equals("S")) {
//                        Intent intent;
//                        intent = new Intent(cContext,SalesSerialActivity.class);
//                        intent.putExtra("ItemId", model.getItmId());
//                        intent.putExtra("ItemCode", model.getItm_code());
//                        intent.putExtra("ItemName", model.getItm_name());
//                        intent.putExtra("item_image", model.getPrd_image());
//                        intent.putExtra("ItemDesc", "");
//                        intent.putExtra("Type", model.getSpec());
//                        intent.putExtra("Index", String.valueOf(model.getIndex()));
//                        intent.putExtra("dspId", "");
//                        intent.putExtra("weighingItem", "");
//                        intent.putExtra("sysHuomName", model.getHuomname());
//                        intent.putExtra("sysHuomId", model.getSelectedHigherUom());
//                        intent.putExtra("sysHQty", model.getCaseQty());
//                        intent.putExtra("sysLuom", model.getLuomname());
//                        intent.putExtra("sysLuomId", model.getSelectedLowerUom());
//                        intent.putExtra("sysLQty", model.getPieceQty());
//                        intent.putExtra("totalPiece", model.getTotalpcs());
//                        intent.putExtra("lowerUpc", model.getLowerUpc());
//                        intent.putExtra("higherUpc", model.getHigherUpc());
//                        intent.putExtra("isPage", isPage);
//                        intent.putExtra("vanStockHuom", model.getHuomname());
//                        intent.putExtra("vanStockLuom", model.getLuomname());
//                        intent.putExtra("vanStockHqty", model.getCaseVanStock());
//                        intent.putExtra("vanStockLqty", model.getPieceVanStock());
//                        intent.putExtra("totalCount", holder.totPc.getText().toString());
//                        intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
//                        intent.putExtra("customerId", cusId);
//                        intent.putExtra("payType", payType);
//                        intent.putExtra("isPage", isPage);
//                        intent.putExtra("ApprovalStatus", "");
//                        intent.putExtra("lineNumber", "");
//                        intent.putExtra("reasonId", "0");
//                        intent.putExtra("mustsell", model.getIs_mus_sell_item());
//                        intent.putExtra("promo", model.getIs_promotion());
//                        intent.putExtra("linetotal", model.getLineTotal());
//                        //intent.putExtra("status",model.getStatus());
//                        ((SalesActivity) cContext).startActivityForResult(intent, 1);
//                    }
//                    else {
////                        if(!(model.getSpec().equals("Y")||model.getSpec().equals("S")))
////                            listener.callPopup(position);
//                        if (LoginSharedPref.getRotEnableMultipleUom().equals("Y")){
//                            Intent intent;
//                            intent = new Intent(cContext, ItemDetailActivity.class);
//                            intent.putExtra("ItemId", model.getItmId());
//                            intent.putExtra("ItemCode", model.getItm_code());
//                            intent.putExtra("ItemName", model.getItm_name());
//                            intent.putExtra("item_image", model.getPrd_image());
//                            intent.putExtra("ItemDesc", "");
//                            intent.putExtra("Type", model.getSpec());
//                            intent.putExtra("Index", String.valueOf(model.getIndex()));
//                            intent.putExtra("dspId", "");
//                            intent.putExtra("weighingItem", model.getWeighing_item());
//                            intent.putExtra("sysHuomName", model.getHuomname());
//                            intent.putExtra("sysHuomId", model.getSelectedHigherUom());
//                            intent.putExtra("sysHQty", model.getCaseQty());
//                            intent.putExtra("sysLuom", model.getLuomname());
//                            intent.putExtra("sysLuomId", model.getSelectedLowerUom());
//                            intent.putExtra("sysLQty", model.getPieceQty());
//                            intent.putExtra("totalPiece", model.getTotalpcs());
//                            intent.putExtra("lowerUpc", model.getLowerUpc());
//                            intent.putExtra("higherUpc", model.getHigherUpc());
//                            intent.putExtra("isPage", isPage);
//                            intent.putExtra("vanStockHuom", model.getHuomname());
//                            intent.putExtra("vanStockLuom", model.getLuomname());
//                            intent.putExtra("vanStockHqty", model.getCaseVanStock());
//                            intent.putExtra("vanStockLqty", model.getPieceVanStock());
//                            intent.putExtra("totalCount", holder.totPc.getText().toString());
//                            intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
//                            intent.putExtra("customerId", cusId);
//                            intent.putExtra("payType", payType);
//                            intent.putExtra("isPage", isPage);
//                            intent.putExtra("ApprovalStatus", "");
//                            intent.putExtra("lineNumber", "");
//                            intent.putExtra("reasonId", "0");
//                            intent.putExtra("mustsell", model.getIs_mus_sell_item());
//                            intent.putExtra("promo", model.getIs_promotion());
//                            intent.putExtra("linetotal", model.getLineTotal());
//
//                            //intent.putExtra("status",model.getStatus());
//                            ((SalesActivity) cContext).startActivityForResult(intent, 1);
//
//                        }
//                    }
//
//                }
//
//            }
//        });
//        holder.rlItemDetailpromotion.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if(isApproved.equals("approved")){
//                    if (languageManager.getLang().equals("en")) {
//                        showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.editing_not_possible),
//                                cContext.getResources().getString(R.string.ok), "", "", "");
//                    }
//                    else {
//                        showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.editing_not_possible),
//                                "", cContext.getResources().getString(R.string.ok), "", "");
//                    }
//                }
//
//                else {
//                    // prevent double click within 800 ms
//                    long now = System.currentTimeMillis();
//                    if (now - lastClickTime < 800) return;
//                    lastClickTime = now;
//
//                    if (model.getSpec().equals("Y")) {
//                        int batchcount = StockBatchTableAdapter.getBatchCount( model.getItmId(),"Y");
//                        if(LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)){
//
//                            Intent intent;
//                            intent = new Intent(cContext, ItemDetailActivity.class);
//                            intent.putExtra("ItemId", model.getItmId());
//                            intent.putExtra("ItemCode", model.getItm_code());
//                            intent.putExtra("ItemName", model.getItm_name());
//                            intent.putExtra("item_image", model.getPrd_image());
//                            intent.putExtra("ItemDesc", "");
//                            intent.putExtra("Type", model.getSpec());
//                            intent.putExtra("Index", String.valueOf(model.getIndex()));
//                            intent.putExtra("dspId", "");
//                            intent.putExtra("weighingItem", model.getWeighing_item());
//                            intent.putExtra("sysHuomName", model.getHuomname());
//                            intent.putExtra("sysHuomId", model.getSelectedHigherUom());
//                            intent.putExtra("sysHQty", model.getCaseQty());
//                            intent.putExtra("sysLuom", model.getLuomname());
//                            intent.putExtra("sysLuomId", model.getSelectedLowerUom());
//                            intent.putExtra("sysLQty", model.getPieceQty());
//                            intent.putExtra("totalPiece", model.getTotalpcs());
//                            intent.putExtra("lowerUpc", model.getLowerUpc());
//                            intent.putExtra("higherUpc", model.getHigherUpc());
//                            intent.putExtra("isPage", isPage);
//                            intent.putExtra("vanStockHuom", model.getHuomname());
//                            intent.putExtra("vanStockLuom", model.getLuomname());
//                            intent.putExtra("vanStockHqty", model.getCaseVanStock());
//                            intent.putExtra("vanStockLqty", model.getPieceVanStock());
//                            intent.putExtra("totalCount", holder.totPc.getText().toString());
//                            intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
//                            intent.putExtra("customerId", cusId);
//                            intent.putExtra("payType", payType);
//                            intent.putExtra("isPage", isPage);
//                            intent.putExtra("ApprovalStatus", "");
//                            intent.putExtra("lineNumber", "");
//                            intent.putExtra("reasonId", "0");
//                            intent.putExtra("mustsell", model.getIs_mus_sell_item());
//                            intent.putExtra("promo", model.getIs_promotion());
//                            intent.putExtra("linetotal", model.getLineTotal());
//
//                            //intent.putExtra("status",model.getStatus());
//                            ((SalesActivity) cContext).startActivityForResult(intent, 1);
//                        }else{
//
//                        }
//                    }
//                    if (model.getSpec().equals("S")) {
//                        Intent intent;
//                        intent = new Intent(cContext,SalesSerialActivity.class);
//                        intent.putExtra("ItemId", model.getItmId());
//                        intent.putExtra("ItemCode", model.getItm_code());
//                        intent.putExtra("ItemName", model.getItm_name());
//                        intent.putExtra("item_image", model.getPrd_image());
//                        intent.putExtra("ItemDesc", "");
//                        intent.putExtra("Type", model.getSpec());
//                        intent.putExtra("Index", String.valueOf(model.getIndex()));
//                        intent.putExtra("dspId", "");
//                        intent.putExtra("weighingItem", "");
//                        intent.putExtra("sysHuomName", model.getHuomname());
//                        intent.putExtra("sysHuomId", model.getSelectedHigherUom());
//                        intent.putExtra("sysHQty", model.getCaseQty());
//                        intent.putExtra("sysLuom", model.getLuomname());
//                        intent.putExtra("sysLuomId", model.getSelectedLowerUom());
//                        intent.putExtra("sysLQty", model.getPieceQty());
//                        intent.putExtra("totalPiece", model.getTotalpcs());
//                        intent.putExtra("lowerUpc", model.getLowerUpc());
//                        intent.putExtra("higherUpc", model.getHigherUpc());
//                        intent.putExtra("isPage", isPage);
//                        intent.putExtra("vanStockHuom", model.getHuomname());
//                        intent.putExtra("vanStockLuom", model.getLuomname());
//                        intent.putExtra("vanStockHqty", model.getCaseVanStock());
//                        intent.putExtra("vanStockLqty", model.getPieceVanStock());
//                        intent.putExtra("totalCount", holder.totPc.getText().toString());
//                        intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
//                        intent.putExtra("customerId", cusId);
//                        intent.putExtra("payType", payType);
//                        intent.putExtra("isPage", isPage);
//                        intent.putExtra("ApprovalStatus", "");
//                        intent.putExtra("lineNumber", "");
//                        intent.putExtra("reasonId", "0");
//                        intent.putExtra("mustsell", model.getIs_mus_sell_item());
//                        intent.putExtra("promo", model.getIs_promotion());
//                        intent.putExtra("linetotal", model.getLineTotal());
//                        //intent.putExtra("status",model.getStatus());
//                        ((SalesActivity) cContext).startActivityForResult(intent, 1);
//                    }
////                    else {
////                        listener.callPopup(position);
////                    }
//
//                }
//            }
//        });
        holder.tvHigherUom.setOnClickListener(v -> {
            // prevent double click within 800 ms
            long now = System.currentTimeMillis();
            if (now - lastClickTime < 800) return;
            lastClickTime = now;

            if(LoginSharedPref.getRotEnableMultipleUom().equals("Y")) {
                Intent intent = new Intent(cContext, ItemDetailActivity.class);
                intent.putExtra("ItemId", model.getItmId());
                intent.putExtra("ItemCode", model.getItm_code());
                intent.putExtra("ItemName", model.getItm_name());
                intent.putExtra("item_image", model.getPrd_image());
                intent.putExtra("ItemDesc", "");
                intent.putExtra("Type", model.getSpec());
                intent.putExtra("Index", String.valueOf(model.getIndex()));
                intent.putExtra("dspId", "");
                intent.putExtra("weighingItem", model.getWeighing_item());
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
                intent.putExtra("vanStockHuom", model.getHuomname());
                intent.putExtra("vanStockLuom", model.getLuomname());
                intent.putExtra("vanStockHqty", model.getCaseVanStock());
                intent.putExtra("vanStockLqty", model.getPieceVanStock());
                intent.putExtra("totalCount", holder.totPc.getText().toString());
                intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                intent.putExtra("customerId", cusId);
                intent.putExtra("payType", payType);
                intent.putExtra("isPage", isPage);
                intent.putExtra("ApprovalStatus", "");
                intent.putExtra("lineNumber", "");
                intent.putExtra("reasonId", "0");
                intent.putExtra("mustsell", model.getIs_mus_sell_item());
                intent.putExtra("promo", model.getIs_promotion());
                intent.putExtra("linetotal", model.getLineTotal());
                //intent.putExtra("status",model.getStatus());
                ((SalesActivity) cContext).startActivityForResult(intent, 1);
            }
        });
        holder.tvLowerUom.setOnClickListener(v -> {
            // prevent double click within 800 ms
            long now = System.currentTimeMillis();
            if (now - lastClickTime < 800) return;
            lastClickTime = now;

            if(LoginSharedPref.getRotEnableMultipleUom().equals("Y")) {
                Intent intent = new Intent(cContext, ItemDetailActivity.class);
                intent.putExtra("ItemId", model.getItmId());
                intent.putExtra("ItemCode", model.getItm_code());
                intent.putExtra("ItemName", model.getItm_name());
                intent.putExtra("item_image", model.getPrd_image());
                intent.putExtra("ItemDesc", "");
                intent.putExtra("Type", model.getSpec());
                intent.putExtra("Index", String.valueOf(model.getIndex()));
                intent.putExtra("dspId", "");
                intent.putExtra("weighingItem", model.getWeighing_item());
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
                intent.putExtra("vanStockHuom", model.getHuomname());
                intent.putExtra("vanStockLuom", model.getLuomname());
                intent.putExtra("vanStockHqty", model.getCaseVanStock());
                intent.putExtra("vanStockLqty", model.getPieceVanStock());
                intent.putExtra("totalCount", holder.totPc.getText().toString());
                intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                intent.putExtra("customerId", cusId);
                intent.putExtra("payType", payType);
                intent.putExtra("isPage", isPage);
                intent.putExtra("ApprovalStatus", "");
                intent.putExtra("lineNumber", "");
                intent.putExtra("reasonId", "0");//intent.putExtra("status",model.getStatus());
                intent.putExtra("mustsell", model.getIs_mus_sell_item());
                intent.putExtra("promo", model.getIs_promotion());
                intent.putExtra("linetotal", model.getLineTotal());
                ((SalesActivity) cContext).startActivityForResult(intent, 1);
            }
        });

        if(isApproved.equals("approved")){
            disableApprovedViews(holder);
        }
        else {
//            if(model.getSpec().equals("Y")){
//               // disableApprovedViews(holder);
//                holder.etCaseQty.setEnabled(false);
//                holder.etPieceQty.setEnabled(false);
//            }
//            else {
            enableApprovedViews(holder);
//            }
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
    public int getItemCount() {
        return item_list.size();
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public  class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvPromoStatus,tvFreqBoughtItemsStatus,itemName,casePrice,piecePrice,tvUpc,tvLineTotal,tvVat,tvCsVanStock,tvPcVanStock, tvVanStk, tvBracts1, tvBracts2;
        EditText etCaseQty,etPieceQty;
        ImageView csPlusIv, csMinusIv,pcPlusIv,pcMinusIV;
        public CustomTextWatcher textWatcher;
        TextView csVal,pcVal,totPc,totEnteredPc,itmCode,tvStockHuomname,tvStockLuomname;
        TextView tvAedVal,tvMustSellStatus,tvApprovalStatus,tvIsBatch;
        RelativeLayout rl_detail_section,rlItemLayout,rlItemDetailpromotion;

        TextView tvHigherUom,tvLowerUom;
        LinearLayout llLowerUomView;
        LinearLayout liCsPlusIv,liCsMinusIv,liPcPlusIv,liPcMinusIV;
        EditText csdelivery,pcdelivery;

        public ViewHolderItem(View itemView, CustomTextWatcher watcher, Context context) {
            super(itemView);
            itemName = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            casePrice = itemView.findViewById(R.id.tv_cs_price_sales_adapter);
            piecePrice = itemView.findViewById(R.id.tv_pc_price_sales_adapter);
            llLowerUomView = itemView.findViewById(R.id.ll_pc);
            etCaseQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter);
            etPieceQty = itemView.findViewById(R.id.et_pc_adj_qty_sales_adapter);
            csPlusIv = itemView.findViewById(R.id.iv_plus_case_sales_adapter);
            csMinusIv = itemView.findViewById(R.id.iv_minus_case_sales_adapter);
            pcPlusIv = itemView.findViewById(R.id.iv_pc_plus_sales_adapter);
            pcMinusIV = itemView.findViewById(R.id.iv_pc_minus_sales_adapter);
            tvUpc = itemView.findViewById(R.id.tv_upc_count_sales_adapter);
            tvVat = itemView.findViewById(R.id.tv_vat_val_sales_adapter);
            tvLineTotal = itemView.findViewById(R.id.tv_aed_val_sales_adapter);
            tvCsVanStock = itemView.findViewById(R.id.tv_van_stk_val_sales_adapter);
            tvPcVanStock = itemView.findViewById(R.id.tv_pc_val_sales_adapter);

            liCsPlusIv = itemView.findViewById(R.id.li_plus_case_sales_adapter);
            liCsMinusIv = itemView.findViewById(R.id.li_minus_case_sales_adapter);
            liPcPlusIv = itemView.findViewById(R.id.li_pc_plus_sales_adapter);
            liPcMinusIV = itemView.findViewById(R.id.li_pc_minus_sales_adapter);

            tvStockHuomname = itemView.findViewById(R.id.tv_van_stk);
            tvStockLuomname = itemView.findViewById(R.id.tv_pc);
            csVal = itemView.findViewById(R.id.tv_van_stk_val_sales_adapter);
            pcVal = itemView.findViewById(R.id.tv_pc_val_sales_adapter);
            totPc = itemView.findViewById(R.id.tv_tot_sales_adapter);
            totEnteredPc = itemView.findViewById(R.id.tv_tot_eneter_qty_pcs);
            itmCode = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            rlItemLayout = itemView.findViewById(R.id.rl_item);
            rlItemDetailpromotion = itemView.findViewById(R.id.rl_cs_pc);
            tvHigherUom = itemView.findViewById(R.id.tv_high_uom_normal_sales_adapter);
            tvLowerUom = itemView.findViewById(R.id.tv_low_uom_normal_sales_adapter);
            rl_detail_section = itemView.findViewById(R.id.cl_layout_sales_adapter);

            tvBracts1 = itemView.findViewById(R.id.tv_tot_open);
            tvBracts2 = itemView.findViewById(R.id.tv_tot_close);
            tvMustSellStatus = itemView.findViewById(R.id.tv_must_sell_status);
            tvPromoStatus = itemView.findViewById(R.id.tv_promo_status);
            tvFreqBoughtItemsStatus = itemView.findViewById(R.id.tv_freq_bought_items_status);
            tvAedVal = itemView.findViewById(R.id.tv_aed_val_sales_adapter);
            tvApprovalStatus = itemView.findViewById(R.id.tv_approval_status);
            etCaseQty.setSelectAllOnFocus(true);
            etPieceQty.setSelectAllOnFocus(true);

            tvVanStk = itemView.findViewById(R.id.tv_van_stk_label);
            csdelivery = itemView.findViewById(R.id.et_cs_qty_delivery);
            pcdelivery = itemView.findViewById(R.id.et_pc_qty_delivery);
            tvIsBatch= itemView.findViewById(R.id.tv_batch_serial_sales_details_adapter);
            this.textWatcher = watcher;
            //font
            itmCode.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            itemName.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            casePrice.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            piecePrice.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            etCaseQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            etPieceQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvCsVanStock.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
            tvPcVanStock.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
            tvStockHuomname.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
            tvStockLuomname.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
            totPc.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
            tvLineTotal.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
            tvVanStk.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
            totEnteredPc.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
            tvBracts2.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
            tvBracts1.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));
            tvFreqBoughtItemsStatus.setVisibility(View.GONE);
        }


    }

    public void updateList(ArrayList<SalesDetailDataModel> list) {
        item_list = list;
        notifyDataSetChanged();

    }
//    public class CustomTextWatcher implements TextWatcher {
//
//        private int position;
//        private int listPosition;
//        long delay = 1000;
//        private String tvFlag;
//        long last_text_edit_time = 0;
//        String strText = "";
//        Handler handler = new Handler();
//        private TextView tvTotal,tvTotalEnteredQtypcs;
//        private EditText etPieceQty,etCaseQty;
//        private EditText csDelivery,pcDelivery;
//
//
//        public void updatePosition(int position,String tvFlag, int listPosition,TextView tvTotal,EditText etCaseQty,EditText etPieceQty,TextView tvTotEnetereQtypcs,EditText csdel,EditText pcdel) {
//            this.position = position;
//            this.listPosition = listPosition;
//            this.tvFlag = tvFlag;
//            this.tvTotal = tvTotal;
//            this.etCaseQty = etCaseQty;
//            this.etPieceQty = etPieceQty;
//            this.csDelivery = csdel;
//            this.pcDelivery = pcdel;
//            this.tvTotalEnteredQtypcs = tvTotEnetereQtypcs;
//
//
//        }
//
//        @Override
//        public void afterTextChanged(Editable s) {
//            try {
//                if (isEditing) {
//                    strText = s.toString().trim();
//                    double priceH = 0.0;
//                    double priceL = 0.0;
//
//                    try {
//                        priceH = Double.parseDouble(item_list.get(position).getCasePrice());
//                    } catch (Exception ignored) {
//                    }
//                    try {
//                        priceL = Double.parseDouble(item_list.get(position).getPiecePrice());
//                    } catch (Exception ignored) {
//                    }
//                    if (tvFlag.equals("case")) {
//                        if (item_list.get(position).getWeighing_item().equals("N")) {
//                            if (strText.contains(".")) {
//                                etCaseQty.setText(strText.replace(".", ""));
//                                etCaseQty.setSelection(etCaseQty.getText().length());
//                                return;
//                            }
//                        }
//                        item_list.get(position).setCaseQty(strText);
//                        int orderedQty = 0;
//                        double orderQtyDb = 0.0;
//                        if (item_list.get(position).getCaseQty().equals("")) {
//                            item_list.get(position).setCaseQty("0");
//                            listener.PlusPressed(position);
//                            allocateBatchForTyping(item_list.get(position));
//                            return;
//                        }
//                        // PRICE ZERO CHECK FOR CASE QTY *****/
//                        if (priceH <= 0) {
//                            etCaseQty.setText("");
//                            item_list.get(position).setCaseQty("0");
//                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.price_is_zero),
//                                    "", cContext.getResources().getString(R.string.ok), "", "");
//                            return;
//                        } else if (Double.parseDouble(item_list.get(position).getPieceQty()) > 0) {
//
//                            double pieceVal = Double.parseDouble(item_list.get(position).getPieceQty());
//                            double caseValVs = Double.parseDouble(item_list.get(position).getTotalpcs()) - pieceVal * (Double.parseDouble(item_list.get(position).getLowerUpc()));
//                            if (((Double.parseDouble(String.valueOf(item_list.get(position).getCaseQty())) * Double.parseDouble(item_list.get(position).getHigherUpc())) <= caseValVs)) {
//                                Double total = (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getCasePrice())) +
//                                        (Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getPiecePrice()));
//                                item_list.get(position).setLineTotal(String.valueOf(total));
//                                tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
////                            int orderedQty=0;
//                                try {
//                                    if (item_list.get(position).getWeighing_item().equals("Y")) {
//                                        orderQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
//                                                + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
//                                        item_list.get(position).setOdd_TotalQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                        item_list.get(position).setEnteredQtypcs(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
////                                    tvTotalEnteredQtypcs.setText(String.valueOf(orderedQty) + " / ");
//                                        tvTotalEnteredQtypcs.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//
//                                    } else {
//                                        orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
//                                                + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
//                                        item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
//                                        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
//                                        tvTotalEnteredQtypcs.setText(String.valueOf(orderedQty) + " / ");
//                                    }
//                                } catch (Exception ex) {
//
//                                }
//
//                                listener.PlusPressed(position);
//
//                            } else {
//                                showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                                        cContext.getResources().getString(R.string.ok), "", "", "");
//                                //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                                etCaseQty.setText("");
//                                item_list.get(position).setCaseQty("0");
//                                etCaseQty.setSelection(etCaseQty.getText().length());
//
//
//                                Double total = (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getCasePrice())) +
//                                        (Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getPiecePrice()));
//                                item_list.get(position).setLineTotal(String.valueOf(total));
//                                tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
////                            int orderedQty=0;
//                                try {
//                                    if (item_list.get(position).getWeighing_item().equals("Y")) {
//                                        orderQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
//                                                + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
//                                        item_list.get(position).setOdd_TotalQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                        item_list.get(position).setEnteredQtypcs(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
////                                    tvTotalEnteredQtypcs.setText(String.valueOf(orderedQty) + " / ");
//                                        tvTotalEnteredQtypcs.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//
//                                    } else {
//                                        orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
//                                                + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
//                                        item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
//                                        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
//                                        tvTotalEnteredQtypcs.setText(String.valueOf(orderedQty) + " / ");
//                                    }
//                                } catch (Exception ex) {
//
//                                }
//
//                                listener.PlusPressed(position);
//                            }
//
//
//                        } else if (((Double.parseDouble(String.valueOf(item_list.get(position).getCaseQty())) * Double.parseDouble(item_list.get(position).getHigherUpc())) <= Double.parseDouble(item_list.get(position).getTotalpcs()))) {
//
//                            Double total = (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getCasePrice())) +
//                                    (Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getPiecePrice()));
//                            item_list.get(position).setLineTotal(String.valueOf(total));
//                            tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
////                        int orderedQty=0;
//                            try {
//                                if (item_list.get(position).getWeighing_item().equals("Y")) {
//                                    orderQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
//                                            + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
//                                    item_list.get(position).setOdd_TotalQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                    item_list.get(position).setEnteredQtypcs(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                    tvTotalEnteredQtypcs.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//
//                                } else {
//                                    orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
//                                            + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
//                                    item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
//                                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
//                                    tvTotalEnteredQtypcs.setText(String.valueOf(orderedQty) + " / ");
//                                }
//                            } catch (Exception ex) {
//
//                            }
//                            listener.PlusPressed(position);
//
//                        } else if (((Double.parseDouble(String.valueOf(item_list.get(position).getCaseQty())) * Double.parseDouble(item_list.get(position).getHigherUpc())) > Double.parseDouble(item_list.get(position).getTotalpcs()))) {
//                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                                    cContext.getResources().getString(R.string.ok), "", "", "");
//                            //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                            item_list.get(position).setCaseQty("0");
//                            etCaseQty.setText("");
//                            etCaseQty.setSelection(etCaseQty.getText().length());
//
//                            Double total = (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getCasePrice())) +
//                                    (Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getPiecePrice()));
//                            item_list.get(position).setLineTotal(String.valueOf(total));
//                            tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
////                        int orderedQty=0;
//                            try {
//                                if (item_list.get(position).getWeighing_item().equals("Y")) {
//                                    orderQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
//                                            + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
//                                    item_list.get(position).setOdd_TotalQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                    item_list.get(position).setEnteredQtypcs(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                    tvTotalEnteredQtypcs.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                } else {
//                                    orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
//                                            + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
//                                    item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
//                                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
//                                    tvTotalEnteredQtypcs.setText(String.valueOf(orderedQty) + " / ");
//                                }
//                            } catch (Exception ex) {
//
//                            }
//                            listener.PlusPressed(position);
//                        } else {
//
//                            Double total = (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getCasePrice())) +
//                                    (Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getPiecePrice()));
//                            item_list.get(position).setLineTotal(String.valueOf(total));
//                            tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
////                        int orderedQty=0;
//                            try {
//                                if (item_list.get(position).getWeighing_item().equals("Y")) {
//                                    orderQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
//                                            + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
//                                    item_list.get(position).setOdd_TotalQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                    item_list.get(position).setEnteredQtypcs(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                    tvTotalEnteredQtypcs.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                } else {
//                                    orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
//                                            + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
//                                    item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
//                                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
//                                    tvTotalEnteredQtypcs.setText(String.valueOf(orderedQty) + " / ");
//                                }
//                            } catch (Exception ex) {
//
//                            }
//                            listener.PlusPressed(position);
//
//                        }
//
//                        allocateBatchForTyping(item_list.get(position));
//
//                    }
//
//                 ///////////////////////////////////////////////////////////////////////////////////
//
//                    else {
//                        if (item_list.get(position).getWeighing_item().equals("N")) {
//                            if (strText.contains(".")) {
//                                etPieceQty.setText(strText.replace(".", ""));
//                                etPieceQty.setSelection(etCaseQty.getText().length());
//                                return;
//                            }
//                        }
//                        item_list.get(position).setPieceQty(strText);
//                        int orderedQty = 0;
//                        double orderQtyDb = 0.0;
//                        if (item_list.get(position).getPieceQty().equals("")) {
//                            item_list.get(position).setPieceQty("0");
//                            listener.PlusPressed(position);
//                            allocateBatchForTyping(item_list.get(position));
//                            return;
//                        }
//                        // PRICE ZERO CHECK FOR PIECE QTY *****/
//                        if (priceL <= 0) {
//                            etPieceQty.setText("");
//                            item_list.get(position).setPieceQty("0");
//                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.price_is_zero),
//                                    "", cContext.getResources().getString(R.string.ok), "", "");
//                            return;
//                        } else if (Double.parseDouble(item_list.get(position).getCaseQty()) > 0) {
//                            double VsPieceVal = Double.parseDouble(item_list.get(position).getTotalpcs()) - (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getHigherUpc()));
//                            if (((Double.parseDouble(String.valueOf(item_list.get(position).getPieceQty())) * Double.parseDouble(item_list.get(position).getLowerUpc())) <= VsPieceVal)) {
//
//                                Double total = (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getCasePrice())) +
//                                        (Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getPiecePrice()));
//                                item_list.get(position).setLineTotal(String.valueOf(total));
//                                tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
////                            int orderedQty=0;
//                                try {
//                                    if (item_list.get(position).getWeighing_item().equals("Y")) {
//                                        orderQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
//                                                + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
//                                        item_list.get(position).setOdd_TotalQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                        item_list.get(position).setEnteredQtypcs(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                        tvTotalEnteredQtypcs.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                    } else {
//                                        orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
//                                                + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
//                                        item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
//                                        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
//                                        tvTotalEnteredQtypcs.setText(String.valueOf(orderedQty) + " / ");
//                                    }
//                                } catch (Exception ex) {
//
//                                }
//                                listener.PlusPressed(position);
//
//                            } else {
//                                showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                                        cContext.getResources().getString(R.string.ok), "", "", "");
//                                //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                                etPieceQty.setText("");
//                                item_list.get(position).setPieceQty("0");
//                                etPieceQty.setSelection(etPieceQty.getText().length());
//
//                                Double total = (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getCasePrice())) +
//                                        (Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getPiecePrice()));
//                                item_list.get(position).setLineTotal(String.valueOf(total));
//                                tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
////                            int orderedQty=0;
//                                try {
//                                    if (item_list.get(position).getWeighing_item().equals("Y")) {
//                                        orderQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
//                                                + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
//                                        item_list.get(position).setOdd_TotalQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                        item_list.get(position).setEnteredQtypcs(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                        tvTotalEnteredQtypcs.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                    } else {
//                                        orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
//                                                + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
//                                        item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
//                                        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
//                                        tvTotalEnteredQtypcs.setText(String.valueOf(orderedQty) + " / ");
//                                    }
//                                } catch (Exception ex) {
//
//                                }
//                                listener.PlusPressed(position);
//                            }
//                        } else if ((((Double.parseDouble(item_list.get(position).getPieceQty())) * Double.parseDouble(item_list.get(position).getLowerUpc())) < Double.parseDouble(item_list.get(position).getTotalpcs()))) {
//                            Double total = (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getCasePrice())) +
//                                    (Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getPiecePrice()));
//                            item_list.get(position).setLineTotal(String.valueOf(total));
//                            tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
////                        int orderedQty=0;
//                            try {
//                                if (item_list.get(position).getWeighing_item().equals("Y")) {
//                                    orderQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
//                                            + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
//                                    item_list.get(position).setOdd_TotalQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                    item_list.get(position).setEnteredQtypcs(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                    tvTotalEnteredQtypcs.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                } else {
//                                    orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
//                                            + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
//                                    item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
//                                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
//                                    tvTotalEnteredQtypcs.setText(String.valueOf(orderedQty) + " / ");
//                                }
//                            } catch (Exception ex) {
//
//                            }
//                            listener.PlusPressed(position);
//
//                        } else if ((Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getLowerUpc())) > Double.parseDouble(item_list.get(position).getTotalpcs())) {
//                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                                    cContext.getResources().getString(R.string.ok), "", "", "");
//                            // Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                            item_list.get(position).setPieceQty("0");
//                            etPieceQty.setText("");
//                            etPieceQty.setSelection(etPieceQty.getText().length());
//
//                            Double total = (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getCasePrice())) +
//                                    (Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getPiecePrice()));
//                            item_list.get(position).setLineTotal(String.valueOf(total));
//                            tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
////                        int orderedQty=0;
//                            try {
//                                if (item_list.get(position).getWeighing_item().equals("Y")) {
//                                    orderQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
//                                            + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
//                                    item_list.get(position).setOdd_TotalQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                    item_list.get(position).setEnteredQtypcs(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                    tvTotalEnteredQtypcs.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                } else {
//                                    orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
//                                            + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
//                                    item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
//                                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
//                                    tvTotalEnteredQtypcs.setText(String.valueOf(orderedQty) + " / ");
//                                }
//                            } catch (Exception ex) {
//
//                            }
//                            listener.PlusPressed(position);
//                        } else {
//                            Double total = (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getCasePrice())) +
//                                    (Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getPiecePrice()));
//                            item_list.get(position).setLineTotal(String.valueOf(total));
//                            tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
////                        int orderedQty=0;
//                            try {
//                                if (item_list.get(position).getWeighing_item().equals("Y")) {
//                                    orderQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
//                                            + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
//                                    item_list.get(position).setOdd_TotalQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                    item_list.get(position).setEnteredQtypcs(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                    tvTotalEnteredQtypcs.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
//                                } else {
//                                    orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
//                                            + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
//                                    item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
//                                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
//                                    tvTotalEnteredQtypcs.setText(String.valueOf(orderedQty) + " / ");
//                                }
//                            } catch (Exception ex) {
//
//                            }
//                            listener.PlusPressed(position);
//
//                        }
//
//                        allocateBatchForTyping(item_list.get(position));
//                    }
//                }
//            }
//             catch (Exception ex) {
//               showAlertDialog("Alert", String.valueOf(ex), "OK", "", "","");
//            }
//        }
//        @Override
//        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//        }
//
//        @Override
//        public void onTextChanged(CharSequence s, int start, int before, int count) {
//        }
//        private  Runnable input_finish_checker = new Runnable() {
//            public void run() {
//                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
//                    isEditing = false;
//                }
//            }
//        };
//
//    }

    public class CustomTextWatcher implements TextWatcher {

        private int position;
        private int listPosition;
        private String tvFlag;
        private String strText = "";
        private final Handler handler = new Handler();
        private long last_text_edit_time = 0;
        private long delay = 1000;

        private TextView tvTotal, tvTotalEnteredQtypcs;
        private EditText etPieceQty, etCaseQty;
        private EditText csDelivery, pcDelivery;

        // Prevent recursion when we setText programmatically
        private boolean isProgrammaticChange = false;

        // If you used an external isEditing flag previously, you can set it using this setter.
        // By default we treat editing allowed; adapter can call setEditing(false) when needed.
        private boolean isEditing = true;
        public void setEditing(boolean editing) { this.isEditing = editing; }

        public void updatePosition(int position, String tvFlag, int listPosition,
                                   TextView tvTotal, EditText etCaseQty, EditText etPieceQty,
                                   TextView tvTotEnetereQtypcs, EditText csdel, EditText pcdel) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            this.tvTotal = tvTotal;
            this.etCaseQty = etCaseQty;
            this.etPieceQty = etPieceQty;
            this.csDelivery = csdel;
            this.pcDelivery = pcdel;
            this.tvTotalEnteredQtypcs = tvTotEnetereQtypcs;
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            // record typing time if you need debounce
            last_text_edit_time = System.currentTimeMillis();
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            // nothing
        }

        @Override
        public void afterTextChanged(Editable s) {
            // Prevent recursion caused by setText inside this watcher
            if (isProgrammaticChange) return;
            if (!isEditing) return;

            // Read user's input first
            strText = s.toString().trim();

            // safe guard: if position invalid (race), skip
            if (position < 0 || position >= item_list.size()) return;

            SalesDetailDataModel model = item_list.get(position); // replace with your model class

            String weighingItem = "";
            try { weighingItem = model.getWeighing_item(); } catch (Exception ignored) {}

            // ---------- 1) Handle weighing = "N" -> forbid '.' ----------
            if ("N".equalsIgnoreCase(weighingItem)) {
                if (strText.contains(".")) {
                    // remove dots immediately
                    isProgrammaticChange = true;
                    String cleaned = strText.replace(".", "");
                    if (tvFlag.equals("case")) {
                        etCaseQty.setText(cleaned);
                        etCaseQty.setSelection(cleaned.length());
                        model.setCaseQty(cleaned);
                    } else {
                        etPieceQty.setText(cleaned);
                        etPieceQty.setSelection(cleaned.length());
                        model.setPieceQty(cleaned);
                    }
                    isProgrammaticChange = false;
                    return;
                }
            }

            // ---------- 2) Handle weighing = "Y" -> allow decimal but prevent "." crash ----------
            if ("Y".equalsIgnoreCase(weighingItem)) {
                // If user typed only ".", let them continue typing but do not parse; convert "." -> "0." for safety
                if (strText.equals(".")) {
                    isProgrammaticChange = true;
                    if (tvFlag.equals("case")) {
                        etCaseQty.setText("0.");
                        etCaseQty.setSelection(2);
                        model.setCaseQty("0.");
                    } else {
                        etPieceQty.setText("0.");
                        etPieceQty.setSelection(2);
                        model.setPieceQty("0.");
                    }
                    isProgrammaticChange = false;
                    return;
                }

                // If leading dot e.g. ".5", convert to "0.5" for consistency
                if (strText.startsWith(".") && strText.length() > 1) {
                    isProgrammaticChange = true;
                    String fixed = "0" + strText;
                    if (tvFlag.equals("case")) {
                        etCaseQty.setText(fixed);
                        etCaseQty.setSelection(fixed.length());
                        model.setCaseQty(fixed);
                    } else {
                        etPieceQty.setText(fixed);
                        etPieceQty.setSelection(fixed.length());
                        model.setPieceQty(fixed);
                    }
                    isProgrammaticChange = false;
                    return;
                }

                // If ends with dot (e.g., "25.") allow the user to continue typing decimal digits; don't parse yet
                if (strText.endsWith(".")) {
                    // update model for UI reflection but don't parse numeric calculations
                    if (tvFlag.equals("case")) model.setCaseQty(strText);
                    else model.setPieceQty(strText);
                    return;
                }
            }

            // ---------- 3) At this point input does not contain a naked "." so parsing is safe ----------
            // Update model with raw input or default "0" for empty
            if (tvFlag.equals("case")) {
                model.setCaseQty(strText.isEmpty() ? "0" : strText);
            } else {
                model.setPieceQty(strText.isEmpty() ? "0" : strText);
            }

            // ---------- 4) Safe parse helpers to avoid NumberFormatException ----------
            double safeCaseQty = safeParseDouble(model.getCaseQty());
            double safePieceQty = safeParseDouble(model.getPieceQty());
            double safeCasePrice = safeParseDouble(model.getCasePrice());
            double safePiecePrice = safeParseDouble(model.getPiecePrice());
            double safeHigherUpc = safeParseDouble(model.getHigherUpc());
            double safeLowerUpc = safeParseDouble(model.getLowerUpc());
            double safeTotalPcs = safeParseDouble(model.getTotalpcs());

            // ---------- 5) Your business logic (kept but guarded) ----------
            try {
                if (tvFlag.equals("case")) {

                    // If empty/zero after edit
                    if (model.getCaseQty() == null || model.getCaseQty().equals("")) {
                        model.setCaseQty("0");
                        try { listener.PlusPressed(position); } catch (Exception ignored) {}
                        try { allocateBatchForTyping(model); } catch (Exception ignored) {}
                        return;
                    }

                    // PRICE ZERO CHECK FOR CASE
                    if (safeCasePrice <= 0.0) {
                        // clear and alert
                        isProgrammaticChange = true;
                        etCaseQty.setText("");
                        model.setCaseQty("0");
                        isProgrammaticChange = false;
                        showAlertDialog(cContext.getResources().getString(R.string.alert),
                                cContext.getResources().getString(R.string.price_is_zero),
                                "", cContext.getResources().getString(R.string.ok), "", "");
                        return;
                    }

                    // If piece qty > 0 compute case available vs piece value
                    if (safePieceQty > 0) {
                        double caseValVs = safeTotalPcs - (safePieceQty * safeLowerUpc);
                        if ((safeCaseQty * safeHigherUpc) <= caseValVs) {
                            // allowed
                            double total = (safeCaseQty * safeCasePrice) + (safePieceQty * safePiecePrice);
                            model.setLineTotal(String.valueOf(total));
                            tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " "
                                    + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));

                            // update entered qty display
                            if ("Y".equalsIgnoreCase(weighingItem)) {
                                double orderQtyDb = (safeHigherUpc * safeCaseQty) + (safeLowerUpc * safePieceQty);
                                model.setOdd_TotalQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
                                model.setEnteredQtypcs(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
                                tvTotalEnteredQtypcs.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", orderQtyDb)+ " / ");
                            } else {
                                int orderedQty = (int) ((safeHigherUpc * safeCaseQty) + (safeLowerUpc * safePieceQty));
                                model.setOdd_TotalQty(String.valueOf(orderedQty));
                                model.setEnteredQtypcs(String.valueOf(orderedQty));
                                tvTotalEnteredQtypcs.setText(String.valueOf(orderedQty) + " / ");
                            }

                            try { listener.PlusPressed(position); } catch (Exception ignored) {}
                        } else {
                            // entered qty > van stock
                            showAlertDialog(cContext.getResources().getString(R.string.alert),
                                    cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                            isProgrammaticChange = true;
                            etCaseQty.setText("");
                            model.setCaseQty("0");
                            etCaseQty.setSelection(etCaseQty.getText().length());
                            isProgrammaticChange = false;

                            // recalc totals to reflect reset
                            double total = (safeCaseQty * safeCasePrice) + (safePieceQty * safePiecePrice);
                            model.setLineTotal(String.valueOf(total));
                            tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " "
                                    + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));

                            try { listener.PlusPressed(position); } catch (Exception ignored) {}
                        }
                    } else {
                        // No piece qty case when case only
                        if ((safeCaseQty * safeHigherUpc) <= safeTotalPcs) {
                            double total = (safeCaseQty * safeCasePrice) + (safePieceQty * safePiecePrice);
                            model.setLineTotal(String.valueOf(total));
                            tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " "
                                    + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));

                            // update entered qty display
                            if ("Y".equalsIgnoreCase(weighingItem)) {
                                double orderQtyDb = (safeHigherUpc * safeCaseQty) + (safeLowerUpc * safePieceQty);
                                model.setOdd_TotalQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
                                model.setEnteredQtypcs(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
                                tvTotalEnteredQtypcs.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", orderQtyDb)+ " / ");
                            } else {
                                int orderedQty = (int) ((safeHigherUpc * safeCaseQty) + (safeLowerUpc * safePieceQty));
                                model.setOdd_TotalQty(String.valueOf(orderedQty));
                                model.setEnteredQtypcs(String.valueOf(orderedQty));
                                tvTotalEnteredQtypcs.setText(String.valueOf(orderedQty) + " / ");
                            }

                            try { listener.PlusPressed(position); } catch (Exception ignored) {}
                        } else {
                            // > van stock
                            showAlertDialog(cContext.getResources().getString(R.string.alert),
                                    cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                            isProgrammaticChange = true;
                            model.setCaseQty("0");
                            etCaseQty.setText("");
                            etCaseQty.setSelection(etCaseQty.getText().length());
                            isProgrammaticChange = false;

                            double total = (safeCaseQty * safeCasePrice) + (safePieceQty * safePiecePrice);
                            model.setLineTotal(String.valueOf(total));
                            tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " "
                                    + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                            try { listener.PlusPressed(position); } catch (Exception ignored) {}
                        }
                    }

                    // finally call batch allocation
                    try { allocateBatchForTyping(model); } catch (Exception ignored) {}

                } else { // piece branch (tvFlag != "case")
                    // similar protection and validations for piece side
                    if (model.getPieceQty() == null || model.getPieceQty().equals("")) {
                        model.setPieceQty("0");
                        try { listener.PlusPressed(position); } catch (Exception ignored) {}
                        try { allocateBatchForTyping(model); } catch (Exception ignored) {}
                        return;
                    }

                    if (safePiecePrice <= 0.0) {
                        isProgrammaticChange = true;
                        etPieceQty.setText("");
                        model.setPieceQty("0");
                        isProgrammaticChange = false;
                        showAlertDialog(cContext.getResources().getString(R.string.alert),
                                cContext.getResources().getString(R.string.price_is_zero),
                                "", cContext.getResources().getString(R.string.ok), "", "");
                        return;
                    }

                    // piece validation vs case presence
                    if (safeCaseQty > 0) {
                        double vsPieceVal = safeTotalPcs - (safeCaseQty * safeHigherUpc);
                        if ((safePieceQty * safeLowerUpc) <= vsPieceVal) {
                            double total = (safeCaseQty * safeCasePrice) + (safePieceQty * safePiecePrice);
                            model.setLineTotal(String.valueOf(total));
                            tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " "
                                    + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));

                            if ("Y".equalsIgnoreCase(weighingItem)) {
                                double orderQtyDb = (safeHigherUpc * safeCaseQty) + (safeLowerUpc * safePieceQty);
                                model.setOdd_TotalQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
                                model.setEnteredQtypcs(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
                                tvTotalEnteredQtypcs.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", orderQtyDb)+ " / ");
                            } else {
                                int orderedQty = (int) ((safeHigherUpc * safeCaseQty) + (safeLowerUpc * safePieceQty));
                                model.setOdd_TotalQty(String.valueOf(orderedQty));
                                model.setEnteredQtypcs(String.valueOf(orderedQty));
                                tvTotalEnteredQtypcs.setText(String.valueOf(orderedQty) + " / ");
                            }

                            try { listener.PlusPressed(position); } catch (Exception ignored) {}
                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert),
                                    cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                            isProgrammaticChange = true;
                            etPieceQty.setText("");
                            model.setPieceQty("0");
                            etPieceQty.setSelection(etPieceQty.getText().length());
                            isProgrammaticChange = false;

                            double total = (safeCaseQty * safeCasePrice) + (safePieceQty * safePiecePrice);
                            model.setLineTotal(String.valueOf(total));
                            tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " "
                                    + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                            try { listener.PlusPressed(position); } catch (Exception ignored) {}
                        }
                    } else {
                        // simple piece-only logic
                        if ((safePieceQty * safeLowerUpc) <= safeTotalPcs) {
                            double total = (safeCaseQty * safeCasePrice) + (safePieceQty * safePiecePrice);
                            model.setLineTotal(String.valueOf(total));
                            tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " "
                                    + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                            if ("Y".equalsIgnoreCase(weighingItem)) {
                                double orderQtyDb = (safeHigherUpc * safeCaseQty) + (safeLowerUpc * safePieceQty);
                                model.setOdd_TotalQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
                                model.setEnteredQtypcs(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderQtyDb));
                                tvTotalEnteredQtypcs.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", orderQtyDb)+ " / ");
                            } else {
                                int orderedQty = (int) ((safeHigherUpc * safeCaseQty) + (safeLowerUpc * safePieceQty));
                                model.setOdd_TotalQty(String.valueOf(orderedQty));
                                model.setEnteredQtypcs(String.valueOf(orderedQty));
                                tvTotalEnteredQtypcs.setText(String.valueOf(orderedQty) + " / ");
                            }
                            try { listener.PlusPressed(position); } catch (Exception ignored) {}
                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert),
                                    cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                            isProgrammaticChange = true;
                            etPieceQty.setText("");
                            model.setPieceQty("0");
                            etPieceQty.setSelection(etPieceQty.getText().length());
                            isProgrammaticChange = false;

                            double total = (safeCaseQty * safeCasePrice) + (safePieceQty * safePiecePrice);
                            model.setLineTotal(String.valueOf(total));
                            tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " "
                                    + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                            try { listener.PlusPressed(position); } catch (Exception ignored) {}
                        }
                    }

                    try { allocateBatchForTyping(model); } catch (Exception ignored) {}
                }

            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
            }
        }

        // Safe parse helper
        private double safeParseDouble(String val) {
            try {
                if (val == null) return 0.0;
                val = val.trim();
                if (val.isEmpty() || val.equals(".")) return 0.0;
                return Double.parseDouble(val);
            } catch (Exception ex) {
                return 0.0;
            }
        }

        private Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
                    isEditing = false;
                }
            }
        };
    }

    private void allocateBatchForTyping(SalesDetailDataModel model) {
        try {
            ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(model.getItmId(), "Y");

            // Get the total quantity to allocate
            int orderedQty = 0;
            double orderedQtyDb = 0;
            try {
                if (model.getWeighing_item().equals("Y")) {
                    orderedQtyDb = ((Double.parseDouble(model.getHigherUpc()) * Double.parseDouble(model.getCaseQty()))
                            + (Double.parseDouble(model.getLowerUpc()) * Double.parseDouble(model.getPieceQty())));
                } else {
                    orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty()))
                            + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                }
            } catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
            }

            int valToAllocate = orderedQty;
            double valToAllocateDb = orderedQtyDb;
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
                data.setTransType("SL");
                data.setSpec("Y");

                // Available stock in this batch
                int alreadyUsedQty = 0;
                double alreadyUsedQtyDb = 0;
                try {
                    if (model.getWeighing_item().equals("Y")) {
                        alreadyUsedQtyDb = Double.parseDouble(FOCTempBatchTableAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId(), "FC"));
                    } else {
                        alreadyUsedQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId(), "FC"));
                    }
                } catch (Exception ignored) {
                }
                if (model.getWeighing_item().equals("Y")) {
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
                } else {
//                    int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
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
            SalesBatchTableAdapter.insertAllBatchData(batch_list);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }
    private void handleCsPlusIvClick(SalesAdapter.ViewHolderItem holder, int position, SalesDetailDataModel model) {
        try {
            holder.csPlusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
            holder.etCaseQty.clearFocus();
            if (holder.etCaseQty.getText().length() > 0) {

                if (model.getWeighing_item().equals("Y")) {
                    double val = 0.0;
                    try {
                        // Use your toDouble helper if available, or parse directly
                        val = toDouble(holder.etCaseQty.getText().toString());
                    } catch (Exception e) {
                        val = 0.0;
                    }
                    double pieceQty = 0.0;
                    try {
                        if (holder.etPieceQty.getText().length() > 0) {
                            pieceQty = Double.parseDouble(holder.etPieceQty.getText().toString());
                        }
                    } catch (Exception e) {
                        pieceQty = 0.0;
                    }
                    // Parse UPCs and Stock Limits
                    double higherUpc = Double.parseDouble(model.getHigherUpc());
                    double lowerUpc = Double.parseDouble(model.getLowerUpc());
                    double totalPcs = Double.parseDouble(model.getTotalpcs());
                    // Calculate remaining capacity in pcs
                    double usedPcsByPiece = pieceQty * lowerUpc;
                    double remainingPcs = totalPcs - usedPcsByPiece;
                    // Calculate max allowed cases
                    double maxCases = remainingPcs / higherUpc;

                    // Round down to avoid floating point issues (e.g. 1.99999 -> 1.0)
                    // Adjust precision as needed, here assuming 3 decimal places logic or standard double behavior
                    // A safe approach for "filling" is usually floor or just direct comparison if precise

                    // If we can add 1 full unit
                    if (val + 1 <= maxCases) {
                        val = val + 1;
                        holder.etCaseQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", val));
                    } else {
                        // Gap Filling: If we can't add 1, but can add *something* to reach max
                        // Check if we are already at max
                        if (val < maxCases) {
                            // Fill to max
                            // Truncate/Format maxCases to avoid tiny decimals exceeding limits when displayed
                            // or just set it.
                            // Using floor/formatting matching your system's precision is recommended.

                            // let's try to set it to maxCases, formatted
                            holder.etCaseQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", maxCases));
                        } else {
                            // Already full or over
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                        }
                    }
                } else {
                    // Non-Weighing (Integer) Logic
                    int val = Integer.parseInt(holder.etCaseQty.getText().toString());
                    int pieceVal = 0;
                    if (holder.etPieceQty.getText().length() > 0) {
                        pieceVal = Integer.parseInt(holder.etPieceQty.getText().toString());
                    }

                    int higherUpc = Integer.parseInt(model.getHigherUpc());
                    int lowerUpc = Integer.parseInt(model.getLowerUpc());
                    int totalPcs = Integer.parseInt(model.getTotalpcs());
                    int usedPcsByPiece = pieceVal * lowerUpc;
                    int remainingPcs = totalPcs - usedPcsByPiece;
                    int maxCases = remainingPcs / higherUpc;
                    if (val + 1 <= maxCases) {
                        val = val + 1;
                        holder.etCaseQty.setText(String.valueOf(val));
                    } else {
                        // Gap Filling for Integers
                        if (val < maxCases) {
                            holder.etCaseQty.setText(String.valueOf(maxCases));
                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                        }
                    }
                }
            } else {
                // Field is empty, treating as 0 -> 1
                if (model.getWeighing_item().equals("Y")) {
                    double totalPcs = Double.parseDouble(model.getTotalpcs());
                    double higherUpc = Double.parseDouble(model.getHigherUpc());
                    double pieceQty = 0.0;
                    if (holder.etPieceQty.getText().length() > 0) {
                        try {
                            pieceQty = Double.parseDouble(holder.etPieceQty.getText().toString());
                        } catch (Exception e) {
                        }
                    }
                    double lowerUpc = Double.parseDouble(model.getLowerUpc());

                    double usedPcs = pieceQty * lowerUpc;
                    double maxCases = (totalPcs - usedPcs) / higherUpc;
                    if (1.0 <= maxCases) {
                        holder.etCaseQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 1.0));
                    } else if (maxCases > 0) {
                        // If can't fit 1, fit max
                        holder.etCaseQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", maxCases));
                    } else {
                        showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                cContext.getResources().getString(R.string.ok), "", "", "");
                    }
                } else {
                    // Integer logic for empty field
                    int totalPcs = Integer.parseInt(model.getTotalpcs());
                    int higherUpc = Integer.parseInt(model.getHigherUpc());
                    int pieceQty = 0;
                    if (holder.etPieceQty.getText().length() > 0) {
                        try {
                            pieceQty = Integer.parseInt(holder.etPieceQty.getText().toString());
                        } catch (Exception e) {
                        }
                    }
                    int lowerUpc = Integer.parseInt(model.getLowerUpc());

                    int usedPcs = pieceQty * lowerUpc;
                    int maxCases = (totalPcs - usedPcs) / higherUpc;
                    if (1 <= maxCases) {
                        holder.etCaseQty.setText("1");
                    } else {
                        showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                cContext.getResources().getString(R.string.ok), "", "", "");
                    }
                }
            }

            isEditing = false;
            if (holder.etCaseQty.getText().toString().equals("")) {
                item_list.get(position).setCaseQty("0");
            } else {
                item_list.get(position).setCaseQty(holder.etCaseQty.getText().toString());
            }

            // ... (Re-run calculation logic present in your original code) ...

            Double total = (toDouble(model.getCaseQty()) * toDouble(model.getCasePrice())) +
                    (toDouble(model.getPieceQty()) * toDouble(model.getPiecePrice()));
            model.setLineTotal(String.valueOf(total));
            holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));

            // ... (Update OrderedQty Logic) ...
            int orderedQty = 0;
            double orderedQtyDb = 0;
            try {
                if (model.getWeighing_item().equals("Y")) {
                    orderedQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
                            + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQtyDb));
                    holder.totEnteredPc.setText(String.valueOf(orderedQtyDb) + " / ");
                } else {
                    orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                            + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                    holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");
                }
            } catch (Exception ex) {
            }
            notifyItemChanged(position);
            listener.PlusPressed(position);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }
    private void handleCsPlusIvClick1(SalesAdapter.ViewHolderItem holder, int position, SalesDetailDataModel model)
    {
        try {
            holder.csPlusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
            holder.etCaseQty.clearFocus();
            if (holder.etCaseQty.getText().length() > 0) {

                if (model.getWeighing_item().equals("Y")) {
                    double val = 0.0;
                    try {
                        // Use your toDouble helper if available, or parse directly
                        val = toDouble(holder.etCaseQty.getText().toString());
                    } catch (Exception e) {
                        val = 0.0;
                    }
                    double pieceQty = 0.0;
                    try {
                        if (holder.etPieceQty.getText().length() > 0) {
                            pieceQty = Double.parseDouble(holder.etPieceQty.getText().toString());
                        }
                    } catch (Exception e) {
                        pieceQty = 0.0;
                    }
                    // Parse UPCs and Stock Limits
                    double higherUpc = Double.parseDouble(model.getHigherUpc());
                    double lowerUpc = Double.parseDouble(model.getLowerUpc());
                    double totalPcs = Double.parseDouble(model.getTotalpcs());
                    // Calculate remaining capacity in pcs
                    double usedPcsByPiece = pieceQty * lowerUpc;
                    double remainingPcs = totalPcs - usedPcsByPiece;
                    // Calculate max allowed cases
                    double maxCases = remainingPcs / higherUpc;

                    // Round down to avoid floating point issues (e.g. 1.99999 -> 1.0)
                    // Adjust precision as needed, here assuming 3 decimal places logic or standard double behavior
                    // A safe approach for "filling" is usually floor or just direct comparison if precise

                    // If we can add 1 full unit
                    if (val + 1 <= maxCases) {
                        val = val + 1;
                        holder.etCaseQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", val));
                    } else {
                        // Gap Filling: If we can't add 1, but can add *something* to reach max
                        // Check if we are already at max
                        if (val < maxCases) {
                            // Fill to max
                            // Truncate/Format maxCases to avoid tiny decimals exceeding limits when displayed
                            // or just set it.
                            // Using floor/formatting matching your system's precision is recommended.

                            // let's try to set it to maxCases, formatted
                            holder.etCaseQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", maxCases));
                        } else {
                            // Already full or over
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                        }
                    }
                } else {
                    // Non-Weighing (Integer) Logic
                    int val = Integer.parseInt(holder.etCaseQty.getText().toString());
                    int pieceVal = 0;
                    if (holder.etPieceQty.getText().length() > 0) {
                        pieceVal = Integer.parseInt(holder.etPieceQty.getText().toString());
                    }

                    int higherUpc = Integer.parseInt(model.getHigherUpc());
                    int lowerUpc = Integer.parseInt(model.getLowerUpc());
                    int totalPcs = Integer.parseInt(model.getTotalpcs());
                    int usedPcsByPiece = pieceVal * lowerUpc;
                    int remainingPcs = totalPcs - usedPcsByPiece;
                    int maxCases = remainingPcs / higherUpc;
                    if (val + 1 <= maxCases) {
                        val = val + 1;
                        holder.etCaseQty.setText(String.valueOf(val));
                    } else {
                        // Gap Filling for Integers
                        if (val < maxCases) {
                            holder.etCaseQty.setText(String.valueOf(maxCases));
                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                        }
                    }
                }
            } else {
                // Field is empty, treating as 0 -> 1
                if (model.getWeighing_item().equals("Y")) {
                    double totalPcs = Double.parseDouble(model.getTotalpcs());
                    double higherUpc = Double.parseDouble(model.getHigherUpc());
                    double pieceQty = 0.0;
                    if (holder.etPieceQty.getText().length() > 0) {
                        try {
                            pieceQty = Double.parseDouble(holder.etPieceQty.getText().toString());
                        } catch (Exception e) {
                        }
                    }
                    double lowerUpc = Double.parseDouble(model.getLowerUpc());

                    double usedPcs = pieceQty * lowerUpc;
                    double maxCases = (totalPcs - usedPcs) / higherUpc;
                    if (1.0 <= maxCases) {
                        holder.etCaseQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 1.0));
                    } else if (maxCases > 0) {
                        // If can't fit 1, fit max
                        holder.etCaseQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", maxCases));
                    } else {
                        showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                cContext.getResources().getString(R.string.ok), "", "", "");
                    }
                } else {
                    // Integer logic for empty field
                    int totalPcs = Integer.parseInt(model.getTotalpcs());
                    int higherUpc = Integer.parseInt(model.getHigherUpc());
                    int pieceQty = 0;
                    if (holder.etPieceQty.getText().length() > 0) {
                        try {
                            pieceQty = Integer.parseInt(holder.etPieceQty.getText().toString());
                        } catch (Exception e) {
                        }
                    }
                    int lowerUpc = Integer.parseInt(model.getLowerUpc());

                    int usedPcs = pieceQty * lowerUpc;
                    int maxCases = (totalPcs - usedPcs) / higherUpc;
                    if (1 <= maxCases) {
                        holder.etCaseQty.setText("1");
                    } else {
                        showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                cContext.getResources().getString(R.string.ok), "", "", "");
                    }
                }
            }

            isEditing = false;
            if (holder.etCaseQty.getText().toString().equals("")) {
                item_list.get(position).setCaseQty("0");
            } else {
                item_list.get(position).setCaseQty(holder.etCaseQty.getText().toString());
            }

            // ... (Re-run calculation logic present in your original code) ...

            Double total = (toDouble(model.getCaseQty()) * toDouble(model.getCasePrice())) +
                    (toDouble(model.getPieceQty()) * toDouble(model.getPiecePrice()));
            model.setLineTotal(String.valueOf(total));
            holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));

            // ... (Update OrderedQty Logic) ...
            int orderedQty = 0;
            double orderedQtyDb = 0;
            try {
                if (model.getWeighing_item().equals("Y")) {
                    orderedQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
                            + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQtyDb));
                    holder.totEnteredPc.setText(String.valueOf(orderedQtyDb) + " / ");
                } else {
                    orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                            + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                    holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");
                }
            } catch (Exception ex) {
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
    private void handleCsPlusIvClickBatch(SalesAdapter.ViewHolderItem holder, int position, SalesDetailDataModel model)
    {
        try {
            ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(model.getItmId(), "Y");

            // Get the total quantity to allocate
            int orderedQty = 0;
            double orderedQtyDb = 0;
            try {
                if (model.getWeighing_item().equals("Y")) {
                    orderedQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * toDouble(item_list.get(position).getCaseQty()))
                            + (Double.parseDouble(item_list.get(position).getLowerUpc()) * toDouble(item_list.get(position).getPieceQty())));

//                orderedQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
//                        + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQtyDb));
                    holder.totEnteredPc.setText(String.valueOf(orderedQtyDb) + " / ");
                } else {
                    orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                            + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                    holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");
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
                data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(model.getItmId()) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
                data.setBatchUomId(batch.getBatch_Uom());
                data.setDspSerialId(batch.getDspSerialId());
                data.setDspDetailId(batch.getDspDetailId());
                data.setItemId(model.getItmId());
                data.setTransType("SL");
                data.setSpec("Y");

                // Available stock in this batch
                if (model.getWeighing_item().equals("Y")) {
                    double alreadyUsedQty = 0;

                    try {
                        alreadyUsedQty = Double.parseDouble(FOCTempBatchTableAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId(), "FC"));

                    } catch (Exception ignored) {
                    }

                    double sysQty = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(batch.getLiQty()))) - alreadyUsedQty;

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
                } else {
                    int alreadyUsedQty = 0;

//                try {
//                    alreadyUsedQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId(), "FC"));
//
//                } catch (Exception ignored) {
//                }
//
//                int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;

                    try {
                        // It is safer to use Double parse here as well, just in case
                        String usedQtyStr = FOCTempBatchTableAdapter.getLiQty(batch.getBatch_Code(), model.getItmId(), batch.getDspSerialId(), "FC");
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
            SalesBatchTableAdapter.insertAllBatchData(batch_list);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }
    private void handleCsMinusIvClick(SalesAdapter.ViewHolderItem holder, int position, SalesDetailDataModel model) {
        try {
            holder.etCaseQty.clearFocus();
            if (holder.etCaseQty.getText().length() > 0) {
                if (model.getWeighing_item().equals("Y")) {
//                double val = Double.parseDouble(holder.etCaseQty.getText().toString());
                    double Hval = toDouble(holder.etCaseQty.getText().toString());
                    double val = Hval;
                    if (val > 0) {
                        holder.csMinusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        val = val - 1;
                        if (val <= 0) {
                            holder.etCaseQty.setText("0");
                            val = 0;

                        } else {
                            //holder.etCaseQty.setText(String.valueOf(val));
                            holder.etCaseQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", val));

                        }

                        isEditing = false;
                        item_list.get(position).setCaseQty(String.valueOf(val));
                        // calculation
                        Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                                (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                        model.setLineTotal(String.valueOf(total));
                        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                        double orderedQty = 0;
                        try {
                            orderedQty = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
                                    + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
                        } catch (Exception ex) {

                        }
                        // item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                        item_list.get(position).setEnteredQtypcs(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", orderedQty));

                        holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");

                        notifyItemChanged(position);
//                        listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                        listener.PlusPressed(position);
                    }
                } else {
                    int val = Integer.parseInt(holder.etCaseQty.getText().toString());
                    if (val > 0) {
                        holder.csMinusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        val = val - 1;
                        if (val == 0) {
                            holder.etCaseQty.setText("");
                        } else {
                            holder.etCaseQty.setText(String.valueOf(val));
                        }

                        isEditing = false;
                        item_list.get(position).setCaseQty(String.valueOf(val));
                        // calculation
                        Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                                (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                        model.setLineTotal(String.valueOf(total));
                        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                        int orderedQty = 0;
                        try {
                            orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                                    + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                        } catch (Exception ex) {

                        }
                        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                        holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");

                        notifyItemChanged(position);
//                        listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                        listener.PlusPressed(position);
                    }
                }
            } else {
                holder.etCaseQty.setText("");
                isEditing = false;
                item_list.get(position).setCaseQty("0");

                Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                        (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                model.setLineTotal(String.valueOf(total));
                holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                int orderedQty = 0;
                double orderedQtyDb = 0;
                try {
                    if (model.getWeighing_item().equals("Y")) {
                        orderedQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
                                + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
                        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQtyDb));
                        holder.totEnteredPc.setText(String.valueOf(orderedQtyDb) + " / ");
                    } else {
                        orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                                + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                        holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");
                    }
                } catch (Exception ex) {

                }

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
    private void handleCsMinusIvClick1(SalesAdapter.ViewHolderItem holder, int position, SalesDetailDataModel model) {
        try {
            holder.etCaseQty.clearFocus();
            if (holder.etCaseQty.getText().length() > 0) {
                handleCsMinusIvClickBatchLIFO(holder, position, model);
                if (model.getWeighing_item().equals("Y")) {
                    double Hval = toDouble(holder.etCaseQty.getText().toString());
                    double val = Hval;
//                double val = Double.parseDouble(holder.etCaseQty.getText().toString());
                    if (val > 0) {
                        holder.csMinusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        val = val - 1;
                        if (val <= 0) {
                            val = 0;
                            holder.etCaseQty.setText("");
                        } else {
                            holder.etCaseQty.setText(String.valueOf(val));
                        }

                        isEditing = false;
                        item_list.get(position).setCaseQty(String.valueOf(val));
                        // calculation
                        Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                                (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                        model.setLineTotal(String.valueOf(total));
                        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                        int orderedQty = 0;
                        double orderedQtyDb = 0;
                        try {
                            if (model.getWeighing_item().equals("Y")) {
                                orderedQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
                                        + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
                                item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQtyDb));
                                holder.totEnteredPc.setText(String.valueOf(orderedQtyDb) + " / ");
                            } else {
                                orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                                        + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                                item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                                holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");
                            }
                        } catch (Exception ex) {

                        }


                        notifyItemChanged(position);
//                        listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                        listener.PlusPressed(position);
                    }
                } else {
                    int val = Integer.parseInt(holder.etCaseQty.getText().toString());
                    if (val > 0) {
                        holder.csMinusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        val = val - 1;
                        if (val <= 0) {
                            val = 0;
                            holder.etCaseQty.setText("");
                        } else {
                            holder.etCaseQty.setText(String.valueOf(val));
                        }

                        isEditing = false;
                        item_list.get(position).setCaseQty(String.valueOf(val));
                        // calculation
                        Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                                (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                        model.setLineTotal(String.valueOf(total));
                        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                        int orderedQty = 0;
                        try {
                            orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                                    + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                        } catch (Exception ex) {

                        }
                        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                        holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");

                        notifyItemChanged(position);
//                        listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                        listener.PlusPressed(position);
                    }
                }
            } else {
                holder.etCaseQty.setText("");
                isEditing = false;
                item_list.get(position).setCaseQty("0");


                Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                        (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                model.setLineTotal(String.valueOf(total));
                holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                int orderedQty = 0;
                double orderedQtyDb = 0;
                try {
                    if (model.getWeighing_item().equals("Y")) {
                        orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                                + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQtyDb));
                        // holder.totEnteredPc.setText(String.valueOf(orderedQtyDb) + " / ");
                        holder.totEnteredPc.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", orderedQtyDb) + " / ");

                    } else {
                        orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                                + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                        holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");
                    }
                } catch (Exception ex) {

                }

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
    private void handleCsMinusIvClickBatchLIFO(SalesAdapter.ViewHolderItem holder, int position, SalesDetailDataModel model) {
        try {
            ArrayList<BatchArrayList> originalBatchList = StockBatchTableAdapter.getAllBatchDataForSales(model.getItmId(), "Y");
            ArrayList<BatchArrayList> lifoList = new ArrayList<>(originalBatchList);
            Collections.reverse(lifoList); // only reverse for processing logic
            // Map to store updated liQtys (key = batchCode)
            HashMap<String, String> updatedLiQtyMap = new HashMap<>();
            if (model.getWeighing_item().equals("Y")) {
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
                        liQty = Double.parseDouble(SalesBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "SL"));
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
            } else {
                int valToRemove = 0;
                try {
                    valToRemove = Integer.parseInt(item_list.get(position).getHigherUpc()) * 1;
                } catch (Exception ex) {
                    ex.printStackTrace();
                }

                // Map to store updated liQtys (key = batchCode)


                for (BatchArrayList batch : lifoList) {
                    String batchCode = batch.getBatch_Code();
                    int liQty = 0;
                    try {
                        liQty = Integer.parseInt(SalesBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "SL"));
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
                data.setTransType("SL");
                data.setSpec("Y");
                if (model.getWeighing_item().equals("Y")) {
                    double alreadyUsedQty = 0;
                    try {
                        alreadyUsedQty = Double.parseDouble(FOCTempBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "FC"));
                    } catch (Exception ignored) {
                    }

                    double sysQty = Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;
                    String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : SalesBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "SL");

                    data.setLiQty(updatedLiQty);
                    data.setSysQty(String.valueOf(sysQty));
                } else {
                    int alreadyUsedQty = 0;
                    try {
                        alreadyUsedQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "FC"));
                    } catch (Exception ignored) {
                    }

                    //int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
                    int sysQty = (int) Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;

                    String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : SalesBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "SL");

                    data.setLiQty(updatedLiQty);
                    data.setSysQty(String.valueOf(sysQty));
                }
                data.setAdjQty("0");

                batch_list.add(data); // preserve original order
            }

            SalesBatchTableAdapter.insertAllBatchData(batch_list); // final insert with original order
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }
    private void handlePcPlusIvClick(SalesAdapter.ViewHolderItem holder, int position, SalesDetailDataModel model) {
        try {
            holder.pcPlusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
            holder.etPieceQty.clearFocus();
            Log.d("qtylower", model.getLowerUpc());

            if (holder.etPieceQty.getText().length() > 0) {
                if (model.getWeighing_item().equals("Y")) {
                    double val = Double.parseDouble(holder.etPieceQty.getText().toString());
                    if (holder.etCaseQty.getText().length() > 0) {
                        double caseVal = Double.parseDouble(holder.etCaseQty.getText().toString());
                        double pieceVsTot = Double.parseDouble(model.getTotalpcs()) - (caseVal * Double.parseDouble(model.getHigherUpc()));
                        if (((Double.parseDouble(String.valueOf(val + 1)) * Double.parseDouble(model.getLowerUpc())) <= pieceVsTot)) {
                            val = val + 1;
                            //  holder.etPieceQty.setText(String.valueOf(val));
                            holder.etPieceQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", val));


                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                            //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        if ((Double.parseDouble(String.valueOf(val)) < Double.parseDouble(model.getTotalpcs()))) {
                            val = val + 1;
                            holder.etPieceQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", val));

                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                            //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                        }
                    }
                } else {
                    int val = Integer.parseInt(holder.etPieceQty.getText().toString());
                    if (holder.etCaseQty.getText().length() > 0) {
                        int caseVal = Integer.parseInt(holder.etCaseQty.getText().toString());
                        int pieceVsTot = Integer.parseInt(model.getTotalpcs()) - (caseVal * Integer.parseInt(model.getHigherUpc()));
                        if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(model.getLowerUpc())) <= pieceVsTot)) {
                            val = val + 1;
                            holder.etPieceQty.setText(String.valueOf(val));


                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                            //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        if ((Integer.parseInt(String.valueOf(val)) < Integer.parseInt(model.getTotalpcs()))) {
                            val = val + 1;
                            holder.etPieceQty.setText(String.valueOf(val));

                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                            //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
//
            } else {
                if (holder.etCaseQty.getText().length() > 0) {
                    if (model.getWeighing_item().equals("Y")) {
                        double caseVal = Double.parseDouble(holder.etCaseQty.getText().toString());
                        double pieceVsTot = Double.parseDouble(model.getTotalpcs()) - (caseVal * Double.parseDouble(model.getHigherUpc()));
                        if (((Double.parseDouble("1") * Double.parseDouble(model.getLowerUpc())) <= pieceVsTot)) {
                            holder.etPieceQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 1.0));

                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                            //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        int caseVal = Integer.parseInt(holder.etCaseQty.getText().toString());
                        int pieceVsTot = Integer.parseInt(model.getTotalpcs()) - (caseVal * Integer.parseInt(model.getHigherUpc()));
                        if (((Integer.parseInt("1") * Integer.parseInt(model.getLowerUpc())) <= pieceVsTot)) {
                            holder.etPieceQty.setText(String.valueOf(1));
                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                            //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                        }
                    }
                } else {

                    holder.etPieceQty.setText(String.valueOf(1));
                    double newPieceVal = Double.parseDouble(holder.etPieceQty.getText().toString());
                    if (((Double.parseDouble(String.valueOf(newPieceVal)) * Double.parseDouble(model.getLowerUpc())) <= Double.parseDouble(model.getTotalpcs()))) {

                    } else {
                        showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                cContext.getResources().getString(R.string.ok), "", "", "");
                        // Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                        holder.etPieceQty.setText("");
                    }
                }
            }
            isEditing = false;
            if (holder.etPieceQty.getText().toString().equals("")) {
                item_list.get(position).setPieceQty("0");
            } else {
                item_list.get(position).setPieceQty(holder.etPieceQty.getText().toString());
            }
            Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                    (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
            model.setLineTotal(String.valueOf(total));
            holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
            int orderedQty = 0;
            double orderedQtyDb = 0;
            try {
                if (model.getWeighing_item().equals("Y")) {
                    orderedQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
                            + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQtyDb));
                    //   holder.totEnteredPc.setText(String.valueOf(orderedQtyDb) + " / ");
                    holder.totEnteredPc.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", orderedQtyDb) + " / ");

                } else {
                    orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                            + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                    holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");
                }
            } catch (Exception ex) {

            }

            notifyItemChanged(position);
            //  listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
            listener.PlusPressed(position);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }
    private void handlePcPlusIvClick1(SalesAdapter.ViewHolderItem holder, int position, SalesDetailDataModel model) {
        try {
            holder.pcPlusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
            holder.etPieceQty.clearFocus();
            Log.d("qtylower", model.getLowerUpc());

            if (holder.etPieceQty.getText().length() > 0) {
                if (model.getWeighing_item().equals("Y")) {
                    double val = Double.parseDouble(holder.etPieceQty.getText().toString());
                    if (holder.etCaseQty.getText().length() > 0) {
                        double caseVal = Double.parseDouble(holder.etCaseQty.getText().toString());
                        double pieceVsTot = Double.parseDouble(model.getTotalpcs()) - (caseVal * Double.parseDouble(model.getHigherUpc()));
                        if (((Double.parseDouble(String.valueOf(val + 1)) * Double.parseDouble(model.getLowerUpc())) <= pieceVsTot)) {
                            val = val + 1;
                            // holder.etPieceQty.setText(String.valueOf(val));
                            holder.etPieceQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", val));


                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                            //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        if ((Double.parseDouble(String.valueOf(val)) < Double.parseDouble(model.getTotalpcs()))) {
                            val = val + 1;
                            holder.etPieceQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", val));

                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                            //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                        }
                    }
                } else {
                    int val = Integer.parseInt(holder.etPieceQty.getText().toString());
                    if (holder.etCaseQty.getText().length() > 0) {
                        int caseVal = Integer.parseInt(holder.etCaseQty.getText().toString());
                        int pieceVsTot = Integer.parseInt(model.getTotalpcs()) - (caseVal * Integer.parseInt(model.getHigherUpc()));
                        if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(model.getLowerUpc())) <= pieceVsTot)) {
                            val = val + 1;
                            holder.etPieceQty.setText(String.valueOf(val));


                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                            //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        if ((Integer.parseInt(String.valueOf(val)) < Integer.parseInt(model.getTotalpcs()))) {
                            val = val + 1;
                            holder.etPieceQty.setText(String.valueOf(val));

                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                            //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
//
            } else {
                if (holder.etCaseQty.getText().length() > 0) {
                    double caseVal = Double.parseDouble(holder.etCaseQty.getText().toString());
                    double pieceVsTot = Double.parseDouble(model.getTotalpcs()) - (caseVal * Double.parseDouble(model.getHigherUpc()));
                    if (((Double.parseDouble("1") * Double.parseDouble(model.getLowerUpc())) <= pieceVsTot)) {
                        if (model.getWeighing_item().equals("Y")) {
                            holder.etPieceQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 1.0));
                        } else {
                            holder.etPieceQty.setText(String.valueOf(1));
                        }
                    } else {
                        showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                cContext.getResources().getString(R.string.ok), "", "", "");
                        //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                    }
                } else {

                    holder.etPieceQty.setText(String.valueOf(1));
                    double newPieceVal = Double.parseDouble(holder.etPieceQty.getText().toString());
                    if (((Double.parseDouble(String.valueOf(newPieceVal)) * Double.parseDouble(model.getLowerUpc())) <= Double.parseDouble(model.getTotalpcs()))) {

                    } else {
                        showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                cContext.getResources().getString(R.string.ok), "", "", "");
                        // Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                        holder.etPieceQty.setText("");
                    }
                }
            }
            isEditing = false;
            if (holder.etPieceQty.getText().toString().equals("")) {
                item_list.get(position).setPieceQty("0");
            } else {
                item_list.get(position).setPieceQty(holder.etPieceQty.getText().toString());
            }
            Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                    (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
            model.setLineTotal(String.valueOf(total));
            holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
            int orderedQty = 0;
            double orderedQtyDb = 0;
            try {
                if (model.getWeighing_item().equals("Y")) {
                    orderedQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
                            + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQtyDb));
                    //   holder.totEnteredPc.setText(String.valueOf(orderedQtyDb) + " / ");
                    holder.totEnteredPc.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", orderedQtyDb) + " / ");

                } else {
                    orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                            + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                    holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");
                }
            } catch (Exception ex) {

            }
            notifyItemChanged(position);
            //  listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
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
    private void handlePcMinusIvClick(SalesAdapter.ViewHolderItem holder, int position, SalesDetailDataModel model) {
        try {
            holder.etPieceQty.clearFocus();
            if (holder.etPieceQty.getText().length() > 0) {
                if (model.getWeighing_item().equals("Y")) {
                    double val = Double.parseDouble(holder.etPieceQty.getText().toString());
                    if (val > 0) {
                        holder.pcMinusIV.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        val = val - 1;
                        if (val == 0) {
                            holder.etPieceQty.setText("");
                        } else {
                            holder.etPieceQty.setText(String.valueOf(val));
                        }

                        isEditing = false;
                        item_list.get(position).setPieceQty(String.valueOf(val));
                        Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                                (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                        model.setLineTotal(String.valueOf(total));
                        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                        double orderedQty = 0;
                        try {
                            orderedQty = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
                                    + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
                        } catch (Exception ex) {

                        }
                        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                        // holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");
                        holder.totEnteredPc.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", orderedQty) + " / ");

                        notifyItemChanged(position);
                        // listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                        listener.PlusPressed(position);
                    }
                } else {
                    int val = Integer.parseInt(holder.etPieceQty.getText().toString());
                    if (val > 0) {
                        holder.pcMinusIV.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        val = val - 1;
                        if (val == 0) {
                            holder.etPieceQty.setText("");
                        } else {
                            holder.etPieceQty.setText(String.valueOf(val));
                        }

                        isEditing = false;
                        item_list.get(position).setPieceQty(String.valueOf(val));
                        Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                                (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                        model.setLineTotal(String.valueOf(total));
                        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                        int orderedQty = 0;
                        try {
                            orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                                    + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                        } catch (Exception ex) {

                        }
                        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                        holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");
                        notifyItemChanged(position);
                        // listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                        listener.PlusPressed(position);
                    }
                }
            } else {
//            showAlertDialog(cContext.getResources().getString(R.string.alert), "Entered qty is greater than Van Stock!..",
//                    cContext.getResources().getString(R.string.ok), "", "", "");
                //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                holder.etPieceQty.setText("");
                isEditing = false;
                item_list.get(position).setPieceQty("0");

                Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                        (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                model.setLineTotal(String.valueOf(total));
                holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                int orderedQty = 0;
                double orderedQtyDb = 0;
                try {
                    if (model.getWeighing_item().equals("Y")) {
                        orderedQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
                                + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
                        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQtyDb));
                        //   holder.totEnteredPc.setText(String.valueOf(orderedQtyDb) + " / ");
                        holder.totEnteredPc.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", orderedQtyDb) + " / ");

                    } else {
                        orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                                + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                        holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");
                    }
                } catch (Exception ex) {

                }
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
    private void handlePcMinusIvClick1(SalesAdapter.ViewHolderItem holder, int position, SalesDetailDataModel model) {
        try {
            holder.etPieceQty.clearFocus();
            if (holder.etPieceQty.getText().length() > 0) {
                handlePcMinusIvClickBatchLIFO(holder, position, model);
                if (model.getWeighing_item().equals("Y")) {
                    double val = Double.parseDouble(holder.etPieceQty.getText().toString());
                    if (val > 0) {
                        holder.pcMinusIV.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        val = val - 1;
                        if (val == 0) {
                            holder.etPieceQty.setText("");
                        } else {
                            holder.etPieceQty.setText(String.valueOf(val));
                        }

                        isEditing = false;
                        item_list.get(position).setPieceQty(String.valueOf(val));
                        Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                                (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                        model.setLineTotal(String.valueOf(total));
                        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                        int orderedQty = 0;
                        double orderedQtyDb = 0;
                        try {
                            orderedQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
                                    + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
                            item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQtyDb));
                            //   holder.totEnteredPc.setText(String.valueOf(orderedQtyDb) + " / ");
                            holder.totEnteredPc.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", orderedQtyDb) + " / ");

                        } catch (Exception ex) {

                        }
                        notifyItemChanged(position);
                        // listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                        listener.PlusPressed(position);
                    }
                } else {

                    int val = Integer.parseInt(holder.etPieceQty.getText().toString());
                    if (val > 0) {
                        holder.pcMinusIV.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        val = val - 1;
                        if (val == 0) {
                            holder.etPieceQty.setText("");
                        } else {
                            holder.etPieceQty.setText(String.valueOf(val));
                        }

                        isEditing = false;
                        item_list.get(position).setPieceQty(String.valueOf(val));
                        Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                                (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                        model.setLineTotal(String.valueOf(total));
                        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                        int orderedQty = 0;
                        try {
                            orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                                    + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                        } catch (Exception ex) {

                        }
                        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                        holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");
                        notifyItemChanged(position);
                        // listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                        listener.PlusPressed(position);
                    }
                }
            } else {
//            showAlertDialog(cContext.getResources().getString(R.string.alert), "Entered qty is greater than Van Stock!..",
//                    cContext.getResources().getString(R.string.ok), "", "", "");
                //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                holder.etPieceQty.setText("");
                isEditing = false;
                item_list.get(position).setPieceQty("0");

                Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                        (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                model.setLineTotal(String.valueOf(total));
                holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                int orderedQty = 0;
                double orderedQtyDb = 0;
                try {
                    if (model.getWeighing_item().equals("Y")) {
                        orderedQtyDb = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
                                + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
                        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQtyDb));
                        //   holder.totEnteredPc.setText(String.valueOf(orderedQtyDb) + " / ");
                        holder.totEnteredPc.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", orderedQtyDb) + " / ");

                    } else {
                        orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                                + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                        item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                        holder.totEnteredPc.setText(String.valueOf(orderedQty) + " / ");
                    }
                } catch (Exception ex) {

                }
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
    private void handlePcMinusIvClickBatchLIFO(SalesAdapter.ViewHolderItem holder, int position, SalesDetailDataModel model) {
        try {
            ArrayList<BatchArrayList> originalBatchList = StockBatchTableAdapter.getAllBatchDataForSales(model.getItmId(), "Y");
            ArrayList<BatchArrayList> lifoList = new ArrayList<>(originalBatchList);
            Collections.reverse(lifoList); // only reverse for processing logic
            HashMap<String, String> updatedLiQtyMap = new HashMap<>();
            if (model.getWeighing_item().equals("Y")) {
                double valToRemove = 0;
                try {
                    valToRemove = Integer.parseInt(item_list.get(position).getLowerUpc()) * 1;
                } catch (Exception ex) {
                    ex.printStackTrace();
                }

                // Map to store updated liQtys (key = batchCode)


                for (BatchArrayList batch : lifoList) {
                    String batchCode = batch.getBatch_Code();
                    double liQty = 0;
                    try {
                        liQty = Integer.parseInt(SalesBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "SL"));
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

//            // Map to store updated liQtys (key = batchCode)
//            HashMap<String, String> updatedLiQtyMap = new HashMap<>();

                for (BatchArrayList batch : lifoList) {
                    String batchCode = batch.getBatch_Code();
                    int liQty = 0;
                    try {
                        liQty = Integer.parseInt(SalesBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "SL"));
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
                data.setTransType("SL");
                data.setSpec("Y");
                if (model.getWeighing_item().equals("Y")) {

                    int alreadyUsedQty = 0;
                    try {
                        alreadyUsedQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "FC"));
                    } catch (Exception ignored) {
                    }

//                    int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
                    double sysQty = Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;
                    String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : SalesBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "SL");

                    data.setLiQty(updatedLiQty);
                    data.setSysQty(String.valueOf(sysQty));
                } else {
                    double alreadyUsedQty = 0;
                    try {
                        alreadyUsedQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "FC"));
                    } catch (Exception ignored) {
                    }

                    double sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
                    String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : SalesBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "SL");

                    data.setLiQty(updatedLiQty);
                    data.setSysQty(String.valueOf(sysQty));
                }
                data.setAdjQty("0");

                batch_list.add(data); // preserve original order
            }

            SalesBatchTableAdapter.insertAllBatchData(batch_list); // final insert with original order
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }

    private void disableApprovedViews(SalesAdapter.ViewHolderItem holder) {
        holder.etCaseQty.setEnabled(false);
        holder.etPieceQty.setEnabled(false);
        holder.pcMinusIV.setEnabled(false);
        holder.pcMinusIV.setAlpha(0.5f);
        holder.pcPlusIv.setEnabled(false);
        holder.pcPlusIv.setAlpha(0.5f);
        holder.csMinusIv.setEnabled(false);
        holder.csMinusIv.setAlpha(0.5f);
        holder.csPlusIv.setEnabled(false);
        holder.csPlusIv.setAlpha(0.5f);
    }
    private void totalCalculations(SalesAdapter.ViewHolderItem holder, SalesDetailDataModel model,int position) {
        try {
            if (model.getCasePrice() == null || model.getCasePrice().equals("")) {
                model.setCasePrice("0");
            }
            if (model.getPiecePrice() == null || model.getPiecePrice().equals("")) {
                model.setPiecePrice("0");
            }
//        Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
//                (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
            Double total = (toDouble(model.getCaseQty()) * toDouble(model.getCasePrice())) +
                    (toDouble(model.getPieceQty()) * toDouble(model.getPiecePrice()));
            model.setLineTotal(String.valueOf(total));
            holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));

            int orderedQty2 = 0;
            double orderedQty2Db = 0;
            try {
                if (model.getWeighing_item().equals("Y")) {
                    orderedQty2Db = ((Double.parseDouble(model.getHigherUpc()) * Double.parseDouble(model.getCaseQty())) + (Double.parseDouble(model.getLowerUpc()) * Double.parseDouble(model.getPieceQty())));
                    model.setOdd_TotalQty(String.valueOf(orderedQty2Db));
                    model.setEnteredQtypcs(String.valueOf(orderedQty2Db));
                    holder.totEnteredPc.setText(String.valueOf(orderedQty2Db) + " / ");

                } else {
                    orderedQty2 = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                    model.setOdd_TotalQty(String.valueOf(orderedQty2));
                    model.setEnteredQtypcs(String.valueOf(orderedQty2));
                    holder.totEnteredPc.setText(String.valueOf(orderedQty2) + " / ");

                }
            } catch (Exception ex) {
            }

            if (isPage.equals("orderDelivery")) {
                if (model.getWeighing_item().equals("Y")) {
                    if (orderedQty2Db > Double.parseDouble(model.getTotalpcs())) {
                        holder.etCaseQty.setText("0");
                        holder.etPieceQty.setText("0");
                        model.setCaseQty("0");
                        model.setPieceQty("0");
                        model.setOdd_TotalQty("0");
                        model.setEnteredQtypcs("0");
                        //model.setTotalpcs("0");
                        orderedQty2Db = 0;
                        holder.rl_detail_section.setBackgroundColor(Color.parseColor("#F4F5DB"));
                    } else if (orderedQty2Db == Double.parseDouble(model.getTotalpcs())) {
                        holder.rl_detail_section.setBackgroundColor(Color.parseColor("#ead0d0"));
                    } else {
                        holder.rl_detail_section.setBackgroundColor(Color.parseColor("#f4f4f4"));
                    }
                    //   holder.totEnteredPc.setText(String.valueOf(orderedQty2) + " / ");
                    holder.totEnteredPc.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", orderedQty2Db) + " / ");

                } else {
                    if (orderedQty2 > Integer.parseInt(model.getTotalpcs())) {
                        holder.etCaseQty.setText("0");
                        holder.etPieceQty.setText("0");
                        model.setCaseQty("0");
                        model.setPieceQty("0");
                        model.setOdd_TotalQty("0");
                        model.setEnteredQtypcs("0");
                        //model.setTotalpcs("0");
                        orderedQty2 = 0;
                        holder.rl_detail_section.setBackgroundColor(Color.parseColor("#F4F5DB"));
                    } else if (orderedQty2 == Integer.parseInt(model.getTotalpcs())) {
                        holder.rl_detail_section.setBackgroundColor(Color.parseColor("#ead0d0"));
                    } else {
                        holder.rl_detail_section.setBackgroundColor(Color.parseColor("#f4f4f4"));
                    }
                    holder.totEnteredPc.setText(String.valueOf(orderedQty2) + " / ");
                }
            }

            listener.PlusPressed(position);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }
    private double toDouble(String value) {
        if (value == null || value.trim().isEmpty()) return 0.0;

        // Remove commas, currency symbols, and trim spaces
        value = value.replace(",", "")        // remove thousands separator
                .replaceAll("[^0-9.\\-]", "")  // remove any non-digit except dot and minus
                .trim();

        if (value.isEmpty()) return 0.0;

        return Double.parseDouble(value);
    }
    private double toSafeDouble(String value) {
        if (value == null || value.trim().isEmpty()) return 0.0;

        // Remove commas and any non-numeric characters except dot and minus
        String clean = value.replace(",", "")         // remove commas
                .replaceAll("[^0-9.\\-]", "") // remove letters/currency symbols
                .trim();

        if (clean.isEmpty()) return 0.0;

        return Double.parseDouble(clean);
    }
    private void enableApprovedViews(SalesAdapter.ViewHolderItem holder) {
        holder.etCaseQty.setEnabled(true);
        holder.etPieceQty.setEnabled(true);
        holder.pcMinusIV.setEnabled(true);
        holder.pcMinusIV.setAlpha(1.0f);
        holder.pcPlusIv.setEnabled(true);
        holder.pcPlusIv.setAlpha(1.0f);
        holder.csMinusIv.setEnabled(true);
        holder.csMinusIv.setAlpha(1.0f);
        holder.csPlusIv.setEnabled(true);
        holder.csPlusIv.setAlpha(1.0f);
    }
    private void updatePriceChangeStatus(SalesAdapter.ViewHolderItem holder, SalesDetailDataModel model) {
        if(PriceChangeTempTableAdapter.IsUomExist(model.getCld_itm_id(),model.getSelectedHigherUom())>0){
            holder.casePrice.setTextColor(cContext.getResources().getColor(R.color.red_three));
        }
        else {
            holder.casePrice.setTextColor(cContext.getResources().getColor(R.color.grey_three));
        }
        if(PriceChangeTempTableAdapter.IsUomExist(model.getCld_itm_id(),model.getSelectedLowerUom())>0){
            if(model.getWeighing_item().equals("Y"))
                holder.piecePrice.setTextColor(cContext.getResources().getColor(R.color.grey_three));
            else
                holder.piecePrice.setTextColor(cContext.getResources().getColor(R.color.red_three));
        }
        else {
            holder.piecePrice.setTextColor(cContext.getResources().getColor(R.color.grey_three));
        }

        if(model.getIs_mus_sell_item().equals("Y")) {
            holder.tvMustSellStatus.setVisibility(View.VISIBLE);
        }
        else
        {
            holder.tvMustSellStatus.setVisibility(View.GONE);
        }
        if(model.getIs_promotion().equals("0")) {
            holder.tvPromoStatus.setVisibility(View.GONE);
        }
        else
        {
            holder.tvPromoStatus.setVisibility(View.VISIBLE);
        }

        if(model.getPriceChangeStatus() == null || !model.getPriceChangeStatus().equals("")) {
            if (model.getPriceChangeStatus().equals("A")) {
                holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.price_change_approved));
                holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));

            }
            else if(model.getPriceChangeStatus().equals("R")) {
                holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.price_change_rejected));
                holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
            }
            else {
                holder.tvApprovalStatus.setVisibility(View.GONE);
            }
        }
        else {
            holder.tvApprovalStatus.setVisibility(View.GONE);
        }
    }
    private void disableViews(SalesAdapter.ViewHolderItem holder ) {
        holder.llLowerUomView.setEnabled(false);
        holder.llLowerUomView.setAlpha(0.5f);

        holder.pcPlusIv.setEnabled(false);
        holder.pcPlusIv.setClickable(false);
        holder.pcPlusIv.setFocusable(false);
        holder.pcPlusIv.setAlpha(0.5f);
        holder.pcPlusIv.setOnTouchListener((v, event) -> true);

        holder.pcMinusIV.setEnabled(false);
        holder.pcMinusIV.setClickable(false);
        holder.pcMinusIV.setFocusable(false);
        holder.pcMinusIV.setAlpha(0.5f);
        holder.pcMinusIV.setOnTouchListener((v, event) -> true);

        holder.tvLowerUom.setEnabled(false);
        holder.tvLowerUom.setAlpha(0.5f);

        holder.etPieceQty.setEnabled(false);
        holder.etPieceQty.setClickable(false);
        holder.etPieceQty.setFocusable(false);
        holder.etPieceQty.setFocusableInTouchMode(false);
        holder.etPieceQty.setAlpha(0.5f);
    }
    private void enableViews(SalesAdapter.ViewHolderItem holder) {
        holder.llLowerUomView.setEnabled(true);
        holder.llLowerUomView.setAlpha(1.0f);

        holder.pcPlusIv.setEnabled(true);
        holder.pcPlusIv.setClickable(true);
        holder.pcPlusIv.setFocusable(true);
        holder.pcPlusIv.setAlpha(1.0f);
        holder.pcPlusIv.setOnTouchListener(null); // Remove previous touch listener

        holder.pcMinusIV.setEnabled(true);
        holder.pcMinusIV.setClickable(true);
        holder.pcMinusIV.setFocusable(true);
        holder.pcMinusIV.setAlpha(1.0f);
        holder.pcMinusIV.setOnTouchListener(null); // Remove previous touch listener

        holder.tvLowerUom.setEnabled(true);
        holder.tvLowerUom.setAlpha(1.0f);

        holder.etPieceQty.setEnabled(true);
        holder.etPieceQty.setClickable(true);
        holder.etPieceQty.setFocusable(true);
        holder.etPieceQty.setFocusableInTouchMode(true);
        holder.etPieceQty.setAlpha(1.0f);
    }
}