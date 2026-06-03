package com.product.sfa.lmd.customer.customeroperation.delivery.promotion.promotionreview;


import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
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

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.fgpromobatch.FreegoodPromoSerialActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.FOCTempBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FreeGoodTempBatchAdapter;
import com.product.sfa.utils.sqlite.adapter.FreeGoodTempPromoTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.PromoAssignmentDataModel;
import com.product.sfa.utils.sqlite.model.RouteItemsSelUOMDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class PromotionReviewAdapter extends RecyclerView.Adapter<PromotionReviewAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<PromotionReviewDataModel> promotionReview;
    List<PromotionListDataModel> list;
    PromotionReviewListener listener;
    Boolean isEditing = false;
    boolean higher = false, lower = false;
    private ArrayList<PromoAssignmentDataModel> promoAssignmentNew=new ArrayList<>();
    String routeType,totalPiece,customer_id,prmId;
    String eligibility="",salID;
    LanguageManager languageManager;
    public PromotionReviewAdapter(List<PromotionListDataModel> list, Context cContext, ArrayList<PromotionReviewDataModel> promotionReview, String routeType, String totalPiece, String customer_id, String prmId, String salID) {
        this.list=list;
        this.cContext = cContext;
        this.promotionReview = promotionReview;
        this.listener = (PromotionReviewListener) cContext;
        this.routeType = routeType;
        this.totalPiece = totalPiece;
        this.customer_id = customer_id;
        this.prmId = prmId;
        this.salID = salID;
        languageManager = new LanguageManager(cContext);
        RouteItemsSelUOMTableAdapter.init(cContext);
        PriceChangeTempTableAdapter.init(cContext);
        StockBatchTableAdapter.init(cContext);
        SalesBatchTableAdapter.init(cContext);
        FOCTempBatchTableAdapter.init(cContext);
        RouteItemsTableAdapter.init(cContext);
        ItemsUOMTableAdapter.init(cContext);
        FreeGoodTempBatchAdapter.init(cContext);
        FreeGoodTempPromoTableAdapter.init(cContext);
    }



    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        //view = LayoutInflater.from(parent.getContext()).inflate(R.layout.promotion_review_adapter, parent, false);


        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.promotion_review_adapter1, parent, false);
        return new ViewHolderCustomer(view,new CustomTextWatcher(), cContext);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }


    @Override
    public void onBindViewHolder(@NonNull PromotionReviewAdapter.ViewHolderCustomer holder, int position) {



//        try
        {
            final PromotionReviewDataModel model = promotionReview.get(position);
            holder.tvItemName.setText(model.getItemName());
            holder.tvItemCode.setText(model.getPrd_code());
            if (model.getPrm_Eligibility() != null) {
                String eligibility = model.getPrm_Eligibility();
            } else {
                String eligibility = ""; // or default value
            }
            String weighingItem = RouteItemsTableAdapter.getWeighingItem(model.getItemCode());

            if (weighingItem.equals("Y")) {
                holder.etAssCaseQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                holder.etAssPieceQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            } else {
                holder.etAssCaseQty.setInputType(InputType.TYPE_CLASS_NUMBER);
                holder.etAssPieceQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            }

            if (eligibility.equals("V") && model.getPromotionType().equals("FG")) {
                holder.tvSold.setText("Price -        " + model.getPieceprice());
                holder.tvSoldCsQty.setText(model.getSoldCsQty());
                if (languageManager.getLang().equals("en")) {
                    holder.tvSoldTotQty.setText(model.getSoldtotQty() + " " + RouteItemsSelUOMTableAdapter.getMinUom(model.getItemCode()));
                } else {
                    holder.tvSoldTotQty.setText(model.getSoldtotQty() + " " + RouteItemsSelUOMTableAdapter.getMinUomAR(model.getItemCode()));
                }
                holder.tvPcQty.setText(model.getPcQty());
                if (model.getPcQty().equals("")) {
                    holder.tvsoldluomqty_semicolon.setText("");
                } else {
                    holder.tvsoldluomqty_semicolon.setText(":");
                }

                holder.tvSoldCsQty.setVisibility(View.GONE);
                holder.tvSoldTotQty.setVisibility(View.GONE);
                holder.tvPcQty.setVisibility(View.GONE);
                holder.tvsoldluomqty_semicolon.setVisibility(View.GONE);
            } else {
                holder.tvSold.setText(cContext.getString(R.string.Sold_Qty));
                holder.tvSoldCsQty.setText(model.getSoldCsQty());
                if (languageManager.getLang().equals("en")) {
                    holder.tvSoldTotQty.setText(model.getSoldtotQty() + " " + RouteItemsSelUOMTableAdapter.getMinUom(model.getItemCode()));
                } else {
                    holder.tvSoldTotQty.setText(model.getSoldtotQty() + " " + RouteItemsSelUOMTableAdapter.getMinUomAR(model.getItemCode()));
                }
                holder.tvPcQty.setText(model.getPcQty());
                if (model.getPcQty().equals("")) {
                    holder.tvsoldluomqty_semicolon.setText("");
                } else {
                    holder.tvsoldluomqty_semicolon.setText(":");
                }
            }


            if (eligibility.equals("V") && model.getPromotionType().equals("FG")) {
                holder.tventeredtotal.setText("Total Value - ");
                holder.tventeredtotalqty.setText(
                        String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.enteredtotalQty) * Double.parseDouble(model.getPieceprice()))
                );
            } else {
                holder.tventeredtotal.setText(model.enteredtotal);
                holder.tventeredtotalqty.setText(model.enteredtotalQty);
            }


            holder.etAssCaseQty.setText(model.getAssCaseQty());
            holder.etAssPieceQty.setText(model.getAssPieceQty());

            //holder.tvSoldCs.setText(model.getCs());
            //holder.tvPc.setText(model.getPc());

            if (eligibility.equals("V") && model.getPromotionType().equals("FG")) {
                holder.tvSoldCs.setText("");
                holder.tvPc.setText("");
                holder.tv_tot_open_promotion_review_adapter.setText("");
                holder.tv_tot_close_promotion_review_adapter.setText("");
                holder.tv_sold_qty_hip_promotion_review_adapter.setText("");

                holder.tv_sold_qty_hip_promotion_review_adapter.setText("");
                holder.tv_pc_col_promotion_review_adapter.setText("");
                holder.tv_sold_qty_col_promotion_review_adapter.setText("");
            } else {
                holder.tvSoldCs.setText("-");
                holder.tvPc.setText("-");
                if (model.getCs().equals("0")) {
                    holder.tvSoldCs.setText("-");
                } else {
                    holder.tvSoldCs.setText(model.getCs());
                }
                if (model.getPc().equals("0")) {
                    holder.tvPc.setText("-");
                } else {
                    holder.tvPc.setText(model.getPc());
                }
            }


            if (model.getPromotionType().equals("FG") && (routeType.equals("SL") || routeType.equals("DL") || routeType.equals("LDL"))) {
                if (model.getSpec().equals("Y")) {
                    int batchcount = StockBatchTableAdapter.getBatchCount(model.getItemCode(), "Y");
                    if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {
                        holder.tvSpec.setVisibility(View.VISIBLE);
                        holder.etAssCaseQty.setEnabled(true);
                        holder.tvSpec.setText(R.string.batch);
                        holder.tvSpec.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
                        holder.tvSpec.setTextColor(cContext.getResources().getColor(R.color.white));

                        holder.etAssCaseQty.setEnabled(true);
                        holder.etAssCaseQty.setFocusable(false);
                        holder.etAssCaseQty.setClickable(true);

                        holder.etAssPieceQty.setEnabled(true);
                        holder.etAssPieceQty.setFocusable(false);
                        holder.etAssPieceQty.setClickable(true);
                    } else {
                        holder.tvSpec.setVisibility(View.VISIBLE);
                        holder.etAssCaseQty.setEnabled(true);
                        holder.tvSpec.setText(R.string.batch);
                        holder.tvSpec.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
                        holder.tvSpec.setTextColor(cContext.getResources().getColor(R.color.white));
                        holder.etAssCaseQty.setEnabled(true);
                        holder.etAssCaseQty.setFocusable(true);
                        holder.etAssCaseQty.setClickable(false);
                        holder.etAssPieceQty.setEnabled(true);
                        holder.etAssPieceQty.setFocusable(true);
                        holder.etAssPieceQty.setClickable(false);
                    }
                } else if (model.getSpec().equals("S")) {
                    holder.tvSpec.setVisibility(View.VISIBLE);
                    holder.etAssCaseQty.setEnabled(false);
                    holder.tvSpec.setText(R.string.serial);
                    holder.tvSpec.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
                } else {
                    holder.tvSpec.setVisibility(View.GONE);
                }
            } else {
                holder.tvSpec.setVisibility(View.GONE);
            }
            holder.tvSold.setVisibility(View.VISIBLE);
            holder.tvSoldCs.setVisibility(View.VISIBLE);
            holder.tvPc.setVisibility(View.VISIBLE);
            holder.tvcs_promotion.setText(model.cs);
            holder.tvpc_promotion.setText(model.pc);
            holder.tvDiscItemAmt.setText(model.getDisc());
            holder.tvDiscItem.setText(model.getTvdisc());

            if (routeType.equals("OR")) {
                holder.tvStkhuomqty.setVisibility(View.INVISIBLE);
                holder.tvStkluomqty.setVisibility(View.INVISIBLE);
                holder.tvStkhuomname.setVisibility(View.INVISIBLE);
                holder.tvStkluomname.setVisibility(View.INVISIBLE);
                holder.tvVanstockLabel.setVisibility(View.INVISIBLE);
            } else if (routeType.equals("SL") || routeType.equals("DL")||routeType.equals("LDL")) {
                holder.tvStkhuomqty.setVisibility(View.VISIBLE);
                holder.tvStkluomqty.setVisibility(View.VISIBLE);
                holder.tvStkhuomname.setVisibility(View.VISIBLE);
                holder.tvStkluomname.setVisibility(View.VISIBLE);
                holder.tvVanstockLabel.setVisibility(View.VISIBLE);
                holder.tvStkhuomqty.setText(model.getVanStkcsqty());
                holder.tvStkluomqty.setText(model.getVanStkpcqty());

                //holder.tvStkhuomname.setText(model.getVanstkhuomname());
                //holder.tvStkluomname.setText(model.getVanstkluomname());

                if (model.getVanstkhuomname().equals("0")) {
                    holder.tvStkhuomname.setText("-");
                } else {
                    holder.tvStkhuomname.setText(model.getVanstkhuomname());
                }
                if (model.getVanstkluomname().equals("0")) {
                    holder.tvStkluomname.setText("-");
                } else {
                    holder.tvStkluomname.setText(model.getVanstkluomname());
                }
            }
            if (model.getCsplus().equals("0")) {
                holder.ivCsPlus.setVisibility(View.GONE);
                holder.etAssCaseQty.setEnabled(false);
                holder.etAssPieceQty.setEnabled(false);
                holder.spHigherUom.setVisibility(View.GONE);
                holder.spLowerUom.setVisibility(View.GONE);
                holder.llHigherUomView.setVisibility(View.GONE);
                holder.llLowerSpUomView.setVisibility(View.GONE);
                holder.tvOld.setVisibility(View.VISIBLE);
                holder.tvNew.setVisibility(View.VISIBLE);
            } else {
                holder.ivCsPlus.setVisibility(View.VISIBLE);
                holder.etAssCaseQty.setEnabled(true);
                holder.etAssPieceQty.setEnabled(true);

                holder.spHigherUom.setVisibility(View.VISIBLE);
                holder.spLowerUom.setVisibility(View.VISIBLE);
                holder.llHigherUomView.setVisibility(View.VISIBLE);
                holder.llLowerSpUomView.setVisibility(View.VISIBLE);
                holder.tvOld.setVisibility(View.GONE);
                holder.tvNew.setVisibility(View.GONE);
            }
            if (model.getCsminus().equals("0")) {
                holder.ivCsMinus.setVisibility(View.GONE);
            } else {
                holder.ivCsMinus.setVisibility(View.VISIBLE);
            }

            if (model.getPcplus().equals("0")) {
                holder.ivPcPlus.setVisibility(View.GONE);
            } else {
                holder.ivPcPlus.setVisibility(View.VISIBLE);
            }
            if (model.getPcminus().equals("0")) {
                holder.ivPcMinus.setVisibility(View.GONE);
            } else {
                holder.ivPcMinus.setVisibility(View.VISIBLE);
            }


            holder.spHigherUomList.clear();
            holder.spHigherUomList.addAll(model.getUomList());
            int posHigher = -1;
            for (int i = 0; i < holder.spHigherUomList.size(); i++) {
                // Modified by hrishi on 16Apr24 for lower uom default load- only one uom for qty entry
                if (holder.spHigherUomList.get(i).getUomID().equals(model.getSelectedHigherUom())) {
                    posHigher = i;
                }
                // posHigher = holder.spHigherUomList.size()-1;
            }
            holder.spHigherUomAdapter = new SpinnerAdapterUOM(cContext, holder.spHigherUomList);
            holder.spHigherUom.setAdapter(holder.spHigherUomAdapter);
            if (posHigher != -1) {
                holder.spHigherUom.setSelection(posHigher);
                //model.setCasePrice(holder.spHigherUomList.get(posHigher).getPrice());
                //holder.casePrice.setText(model.getCasePrice());
                model.setHigherUpc(holder.spHigherUomList.get(posHigher).getUpc());
                model.setSelectedHigherUom(holder.spHigherUomList.get(posHigher).getUomID());
            } else {
                //model.setCasePrice(holder.spHigherUomList.get(0).getPrice());
                //holder.casePrice.setText(model.getCasePrice());
                model.setHigherUpc(holder.spHigherUomList.get(0).getUpc());
                model.setSelectedHigherUom(holder.spHigherUomList.get(0).getUomID());
            }
            holder.etAssCaseQty.setText(model.getAssCaseQty());


            holder.spLowerUomList.clear();
            holder.spLowerUomList.addAll(getLowerUomList(model.getUomList(), model.getHigherUpc()));
            //if (holder.spLowerUomList.size() == 0 ) { //Modified by Hrishi on 27Sep2022
            if (holder.spLowerUomList.size() == 0) {
                //model.setPiecePrice("0.00");
                //holder.piecePrice.setText(model.getPiecePrice());

                if (model.getCsplus().equals("0")) {
                    holder.etAssPieceQty.setText(model.getAssPieceQty());
                } else {
                    model.setAssPieceQty("0");
                    holder.etAssPieceQty.setText(model.getAssPieceQty());
                }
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
                    //model.setPiecePrice(holder.spLowerUomList.get(posLower).getPrice());
                    //holder.piecePrice.setText(holder.spLowerUomList.get(posLower).getPrice());
                    model.setLowerUpc(holder.spLowerUomList.get(posLower).getUpc());
                    model.setSelectedLowerUom(holder.spLowerUomList.get(posLower).getUomID());
                } else {
                    //model.setPiecePrice(holder.spLowerUomList.get(0).getPrice());
                    //holder.piecePrice.setText(holder.spLowerUomList.get(0).getPrice());
                    model.setLowerUpc(holder.spLowerUomList.get(0).getUpc());
                    model.setSelectedLowerUom(holder.spLowerUomList.get(0).getUomID());
                }
                holder.etAssPieceQty.setText(model.getAssPieceQty());
            }


            Double total = 0.0;
            //(Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
            //(Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
            int totalUnit = 0;
            //(Integer.parseInt(model.getCaseVanStock()) * Integer.parseInt(model.getUpc())) +
            //Integer.parseInt(model.getPieceVanStock());
            holder.ivCsPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (model.getSpec().equals("Y") && (routeType.equals("SL") || routeType.equals("DL")||routeType.equals("LDL")) && model.getPromotionType().equals("FG")) {
                            if (Integer.parseInt(model.getVanStkcsqty()) > 0 || Integer.parseInt(model.getVanStkpcqty()) > 0) {
                                int batchcount = StockBatchTableAdapter.getBatchCount(model.getItemCode(), "Y");
                                if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {
                                    Intent intent = new Intent(cContext, FreeGoodPromoBatchActivity.class);
                                    intent.putExtra("position", String.valueOf(position));
                                    intent.putExtra("ItemId", model.getItemCode());
                                    intent.putExtra("ItemCode", model.getPrd_code());
                                    intent.putExtra("ItemName", model.getItemName());
                                    intent.putExtra("ItemDesc", "");
                                    intent.putExtra("Type", model.getSpec());
                                    intent.putExtra("dspId", salID);
                                    intent.putExtra("sysHuomName", "");
                                    intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                                    intent.putExtra("sysHQty", model.getAssCaseQty());
                                    intent.putExtra("sysLuom", "");
                                    intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                                    intent.putExtra("sysLQty", model.getAssPieceQty());
                                    intent.putExtra("totalPiece", totalPiece);
                                    intent.putExtra("lowerUpc", model.getLowerUpc());
                                    intent.putExtra("higherUpc", model.getHigherUpc());
                                    intent.putExtra("Index", String.valueOf(model.getIndex()));
                                    intent.putExtra("isPage", "");
                                    intent.putExtra("ApprovalStatus", "");
                                    intent.putExtra("lineNumber", "");
                                    intent.putExtra("reasonId", "0");
                                    intent.putExtra("customer_id", customer_id);
                                    intent.putExtra("totalpieceqty", model.getTotalpieceqty());
                                    intent.putExtra("prm_eligibility", model.getPrm_Eligibility());
                                    intent.putExtra("prm_eligibility", eligibility);
                                    intent.putExtra("prmId", prmId);
                                    //intent.putExtra("status",model.getStatus());
                                    ((PromotionReviewActivity) cContext).startActivityForResult(intent, 1);
                                } else {
                                    handleCsPlusIvClick1(holder, position, model);
                                }
                            } else {
                                if(routeType.equals("DL")|| routeType.equals("LDL")  ){
                                 showAlertDialog(cContext.getResources().getString(R.string.alert),"Insufficient van stock for item " + model.getPrd_code() + " to provide as a free good.",
                                        cContext.getResources().getString(R.string.ok), "", "");}
                                else
                                showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.No_vanstock_available),
                                        cContext.getResources().getString(R.string.ok), "", "");

                            }

                        }
                        else if (model.getSpec().equals("S") && (routeType.equals("SL") || routeType.equals("DL") || routeType.equals("LDL"))) {
                            if (Integer.parseInt(model.getVanStkcsqty()) > 0 || Integer.parseInt(model.getVanStkpcqty()) > 0) {
                                Intent intent;
                                //  intent = new Intent(cContext, ItemDetailActivity.class);
                                intent = new Intent(cContext, FreegoodPromoSerialActivity.class);
                                intent.putExtra("position", String.valueOf(position));
                                intent.putExtra("ItemId", model.getItemCode());
                                intent.putExtra("ItemCode", model.getPrd_code());
                                intent.putExtra("ItemName", model.getItemName());
                                intent.putExtra("ItemDesc", "");
                                intent.putExtra("Type", model.getSpec());
                                intent.putExtra("dspId", salID);
                                intent.putExtra("sysHuomName", "");
                                intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                                intent.putExtra("sysHQty", model.getAssCaseQty());
                                intent.putExtra("sysLuom", "");
                                intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                                intent.putExtra("sysLQty", model.getAssPieceQty());
                                //intent.putExtra("totalPiece", totalPiece);
                                intent.putExtra("totalPiece", model.getAssCaseQty());
                                intent.putExtra("lowerUpc", model.getLowerUpc());
                                intent.putExtra("higherUpc", model.getHigherUpc());
                                intent.putExtra("Index", String.valueOf(model.getIndex()));
                                intent.putExtra("isPage", "");
                                intent.putExtra("ApprovalStatus", "");
                                intent.putExtra("lineNumber", "");
                                intent.putExtra("reasonId", "0");
                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("prmId", prmId);
                                intent.putExtra("totalpieceqty", model.getTotalpieceqty());
                                intent.putExtra("prm_eligibility", eligibility);

                                ((PromotionReviewActivity) cContext).startActivityForResult(intent, 1);
                            } else {
                                if(routeType.equals("DL") || routeType.equals("LDL")){
                                    showAlertDialog(cContext.getResources().getString(R.string.alert),"Insufficient van stock for item " + model.getPrd_code() + " to provide as a free good.",
                                            cContext.getResources().getString(R.string.ok), "", "");}
                                else
                                showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.No_vanstock_available),
                                        cContext.getResources().getString(R.string.ok), "", "");
                            }
                        } else {
                            handleCsPlusIvClick(holder, position, model);
                        }
//                }

                    }

                }
            });
            holder.ivPcPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
////                            if(Integer.parseInt(totalPiece) > 0 ) {
////                            }
////
                        if (model.getSpec().equals("Y") && (routeType.equals("SL") || routeType.equals("DL")|| routeType.equals("LDL")) && model.getPromotionType().equals("FG")) {
//                            if(Integer.parseInt(totalPiece) > 0 ) {
                            if (Integer.parseInt(model.getVanStkcsqty()) > 0 || Integer.parseInt(model.getVanStkpcqty()) > 0) {
                                int batchcount = StockBatchTableAdapter.getBatchCount(model.getItemCode(), "Y");
                                if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {
                                    Intent intent = new Intent(cContext, FreeGoodPromoBatchActivity.class);
                                    intent.putExtra("position", String.valueOf(position));
                                    intent.putExtra("ItemId", model.getItemCode());
                                    intent.putExtra("ItemCode", model.getPrd_code());
                                    intent.putExtra("ItemName", model.getItemName());
                                    intent.putExtra("ItemDesc", "");
                                    intent.putExtra("Type", model.getSpec());
                                    intent.putExtra("dspId", salID);
                                    intent.putExtra("sysHuomName", "");
                                    intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                                    intent.putExtra("sysHQty", model.getAssCaseQty());
                                    intent.putExtra("sysLuom", "");
                                    intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                                    intent.putExtra("sysLQty", model.getAssPieceQty());
                                    intent.putExtra("totalPiece", totalPiece);
                                    intent.putExtra("lowerUpc", model.getLowerUpc());
                                    intent.putExtra("higherUpc", model.getHigherUpc());
                                    intent.putExtra("Index", String.valueOf(model.getIndex()));
                                    intent.putExtra("isPage", "");
                                    intent.putExtra("ApprovalStatus", "");
                                    intent.putExtra("lineNumber", "");
                                    intent.putExtra("reasonId", "0");
                                    intent.putExtra("customer_id", customer_id);
                                    intent.putExtra("totalpieceqty", model.getTotalpieceqty());
                                    intent.putExtra("prm_eligibility", model.getPrm_Eligibility());
                                    intent.putExtra("prmId", prmId);
                                    //intent.putExtra("status",model.getStatus());
                                    ((PromotionReviewActivity) cContext).startActivityForResult(intent, 1);
                                } else {
                                    handlePcPlusIvClick1(holder, position, model);
                                }
                            } else {
                                if(routeType.equals("DL")|| routeType.equals("LDL")){
                                    showAlertDialog(cContext.getResources().getString(R.string.alert),"Insufficient van stock for item " + model.getPrd_code() + " to provide as a free good.",
                                            cContext.getResources().getString(R.string.ok), "", "");}
                                else
                                showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.No_vanstock_available),
                                        cContext.getResources().getString(R.string.ok), "", "");
                            }
//                            }
                        } else if (model.getSpec().equals("S") && (routeType.equals("SL") || routeType.equals("DL")|| routeType.equals("LDL"))) {
                            if (Integer.parseInt(model.getVanStkcsqty()) > 0 || Integer.parseInt(model.getVanStkpcqty()) > 0) {
                                Intent intent;
                                //  intent = new Intent(cContext, ItemDetailActivity.class);
                                intent = new Intent(cContext, FreegoodPromoSerialActivity.class);
                                intent.putExtra("position", String.valueOf(position));
                                intent.putExtra("ItemId", model.getItemCode());
                                intent.putExtra("ItemCode", model.getPrd_code());
                                intent.putExtra("ItemName", model.getItemName());
                                intent.putExtra("ItemDesc", "");
                                intent.putExtra("Type", model.getSpec());
                                intent.putExtra("dspId", salID);
                                intent.putExtra("sysHuomName", "");
                                intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                                intent.putExtra("sysHQty", model.getAssCaseQty());
                                intent.putExtra("sysLuom", "");
                                intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                                intent.putExtra("sysLQty", model.getAssPieceQty());
                                //intent.putExtra("totalPiece", totalPiece);
                                intent.putExtra("totalPiece", model.getAssCaseQty());
                                intent.putExtra("lowerUpc", model.getLowerUpc());
                                intent.putExtra("higherUpc", model.getHigherUpc());
                                intent.putExtra("Index", String.valueOf(model.getIndex()));
                                intent.putExtra("isPage", "");
                                intent.putExtra("ApprovalStatus", "");
                                intent.putExtra("lineNumber", "");
                                intent.putExtra("reasonId", "0");
                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("prmId", prmId);
                                intent.putExtra("totalpieceqty", model.getTotalpieceqty());
                                intent.putExtra("prm_eligibility", model.getPrm_Eligibility());

                                ((PromotionReviewActivity) cContext).startActivityForResult(intent, 1);
                            } else {
                                showAlertDialog(cContext.getResources().getString(R.string.alert), "No vanstock available",
                                        cContext.getResources().getString(R.string.ok), "", "");
                            }
                        } else {
                            holder.ivPcPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                            holder.etAssPieceQty.clearFocus();
//
                            if (holder.etAssPieceQty.getText().length() > 0) {
                                int val = Integer.parseInt(holder.etAssPieceQty.getText().toString());

                                val = val + 1;
                                holder.etAssPieceQty.setText(String.valueOf(val));


                            } else {

                                holder.etAssPieceQty.setText(String.valueOf(1));


                            }
                            isEditing = false;
                            if (holder.etAssPieceQty.getText().toString().equals("")) {
                                promotionReview.get(position).setAssPieceQty("0");
                            } else {
                                promotionReview.get(position).setAssPieceQty(holder.etAssPieceQty.getText().toString());
                            }
                            notifyItemChanged(position);
                            //  listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                            listener.PlusPressed(position);
                        }
//                    }
                    }

                }
            });
            holder.ivCsMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
//                if(weighingItem.equals("Y")) {
//
//                    if (model.getSpec().equals("Y") && routeType.equals("SL")) {
////                    if(Integer.parseInt(totalPiece) > 0 ) {
//                        if (Double.parseDouble(model.getVanStkcsqty()) > 0 || Double.parseDouble(model.getVanStkpcqty()) > 0) {
//                            int batchcount = StockBatchTableAdapter.getBatchCount(model.getItemCode(), "Y");
//                            if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {
//                                Intent intent = new Intent(cContext, FreeGoodPromoBatchActivity.class);
//                                intent.putExtra("position", String.valueOf(position));
//                                intent.putExtra("ItemId", model.getItemCode());
//                                intent.putExtra("ItemCode", model.getPrd_code());
//                                intent.putExtra("ItemName", model.getItemName());
//                                intent.putExtra("ItemDesc", "");
//                                intent.putExtra("Type", model.getSpec());
//                                intent.putExtra("dspId", "");
//                                intent.putExtra("sysHuomName", "");
//                                intent.putExtra("sysHuomId", model.getSelectedHigherUom());
//                                intent.putExtra("sysHQty", model.getAssCaseQty());
//                                intent.putExtra("sysLuom", "");
//                                intent.putExtra("sysLuomId", model.getSelectedLowerUom());
//                                intent.putExtra("sysLQty", model.getAssPieceQty());
//                                intent.putExtra("totalPiece", totalPiece);
//                                intent.putExtra("lowerUpc", model.getLowerUpc());
//                                intent.putExtra("higherUpc", model.getHigherUpc());
//                                intent.putExtra("Index", String.valueOf(model.getIndex()));
//                                intent.putExtra("isPage", "");
//                                intent.putExtra("ApprovalStatus", "");
//                                intent.putExtra("lineNumber", "");
//                                intent.putExtra("reasonId", "0");
//                                intent.putExtra("customer_id", customer_id);
//                                intent.putExtra("prm_eligibility", eligibility);
//                                intent.putExtra("totalpieceqty", model.getTotalpieceqty());
//                                intent.putExtra("prm_eligibility", model.getPrm_Eligibility());
//                                //intent.putExtra("status",model.getStatus());
//                                ((PromotionReviewActivity) cContext).startActivityForResult(intent, 1);
//                            } else {
//                                handleCsMinusIvClick1(holder, position, model);
//
//                            }
//                        } else {
//                            showAlertDialog(cContext.getResources().getString(R.string.alert), "No vanstock available",
//                                    cContext.getResources().getString(R.string.ok), "", "");
//                        }
////                    }
                    if (model.getSpec().equals("Y") && (routeType.equals("SL") || routeType.equals("DL") || routeType.equals("LDL"))) {
//                    if(Integer.parseInt(totalPiece) > 0 ) {
                        if (Integer.parseInt(model.getVanStkcsqty()) > 0 || Integer.parseInt(model.getVanStkpcqty()) > 0) {
                            int batchcount = StockBatchTableAdapter.getBatchCount(model.getItemCode(), "Y");
                            if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {
                                Intent intent = new Intent(cContext, FreeGoodPromoBatchActivity.class);
                                intent.putExtra("position", String.valueOf(position));
                                intent.putExtra("ItemId", model.getItemCode());
                                intent.putExtra("ItemCode", model.getPrd_code());
                                intent.putExtra("ItemName", model.getItemName());
                                intent.putExtra("ItemDesc", "");
                                intent.putExtra("Type", model.getSpec());
                                intent.putExtra("dspId", salID);
                                intent.putExtra("sysHuomName", "");
                                intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                                intent.putExtra("sysHQty", model.getAssCaseQty());
                                intent.putExtra("sysLuom", "");
                                intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                                intent.putExtra("sysLQty", model.getAssPieceQty());
                                intent.putExtra("totalPiece", totalPiece);
                                intent.putExtra("lowerUpc", model.getLowerUpc());
                                intent.putExtra("higherUpc", model.getHigherUpc());
                                intent.putExtra("Index", String.valueOf(model.getIndex()));
                                intent.putExtra("isPage", "");
                                intent.putExtra("ApprovalStatus", "");
                                intent.putExtra("lineNumber", "");
                                intent.putExtra("reasonId", "0");
                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("prm_eligibility", eligibility);
                                intent.putExtra("totalpieceqty", model.getTotalpieceqty());
                                intent.putExtra("prm_eligibility", model.getPrm_Eligibility());
                                intent.putExtra("prmId", prmId);
                                //intent.putExtra("status",model.getStatus());
                                ((PromotionReviewActivity) cContext).startActivityForResult(intent, 1);
                            } else {
                                handleCsMinusIvClick1(holder, position, model);

                            }
                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), "No vanstock available",
                                    cContext.getResources().getString(R.string.ok), "", "");
                        }
//                    }
                    }
                    else if (model.getSpec().equals("S") && (routeType.equals("SL") || routeType.equals("DL")|| routeType.equals("LDL"))) {
                        Intent intent;
                        //  intent = new Intent(cContext, ItemDetailActivity.class);
                        intent = new Intent(cContext, FreegoodPromoSerialActivity.class);
                        intent.putExtra("position", String.valueOf(position));
                        intent.putExtra("ItemId", model.getItemCode());
                        intent.putExtra("ItemCode", model.getPrd_code());
                        intent.putExtra("ItemName", model.getItemName());
                        intent.putExtra("item_image", "");
                        intent.putExtra("ItemDesc", "");
                        intent.putExtra("Type", model.getSpec());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId", salID);
                        intent.putExtra("weighingItem", "");
                        intent.putExtra("sysHuomName", "");
                        intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                        intent.putExtra("sysHQty", model.getAssCaseQty());
                        intent.putExtra("sysLuom", "");
                        intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                        intent.putExtra("sysLQty", model.getAssPieceQty());
                        intent.putExtra("totalPiece", totalPiece);
                        intent.putExtra("lowerUpc", model.getLowerUpc());
                        intent.putExtra("higherUpc", model.getHigherUpc());
                        intent.putExtra("isPage", "");
                        //intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                        intent.putExtra("vanStockHuom", model.getVanstkhuomname());
                        intent.putExtra("vanStockLuom", model.getVanstkluomname());
                        intent.putExtra("vanStockHqty", model.getVanStkcsqty());
                        intent.putExtra("vanStockLqty", model.getVanStkpcqty());
                        intent.putExtra("prm_eligibility", eligibility);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("totalpieceqty", model.getTotalpieceqty());
                        intent.putExtra("prmId", prmId);

//                        intent.putExtra("totalCount", holder.totPc.getText().toString());
//                        intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
//                        intent.putExtra("customerId", cusId);
//                        intent.putExtra("payType", payType);

                        intent.putExtra("totalCount", totalPiece);
                        int orderedQty3 = 0;
                        try {
                            orderedQty3 = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getAssCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getAssPieceQty())));
                        } catch (Exception ex) {
                        }
                        intent.putExtra("totEnteredPc", String.valueOf(orderedQty3));
                        //intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                        intent.putExtra("ApprovalStatus", "");
                        intent.putExtra("lineNumber", "");
                        intent.putExtra("reasonId", "0");
                        intent.putExtra("mustsell", "0");
                        intent.putExtra("promo", "0");
                        //intent.putExtra("status",model.getStatus());
                        ((PromotionReviewActivity) cContext).startActivityForResult(intent, 1);
                    } else {
                        handleCsMinusIvClick(holder, position, model);
                    }
//                }
                }
            });
            holder.ivPcMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {


                    if (model.getSpec().equals("Y") && (routeType.equals("SL") || routeType.equals("DL")|| routeType.equals("LDL"))) {
                        if (Integer.parseInt(model.getVanStkcsqty()) > 0 || Integer.parseInt(model.getVanStkpcqty()) > 0) {
                            int batchcount = StockBatchTableAdapter.getBatchCount(model.getItemCode(), "Y");
                            if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {
                                Intent intent = new Intent(cContext, FreeGoodPromoBatchActivity.class);
                                intent.putExtra("position", String.valueOf(position));
                                intent.putExtra("ItemId", model.getItemCode());
                                intent.putExtra("ItemCode", model.getPrd_code());
                                intent.putExtra("ItemName", model.getItemName());
                                intent.putExtra("ItemDesc", "");
                                intent.putExtra("Type", model.getSpec());
                                intent.putExtra("dspId", salID);
                                intent.putExtra("sysHuomName", "");
                                intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                                intent.putExtra("sysHQty", model.getAssCaseQty());
                                intent.putExtra("sysLuom", "");
                                intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                                intent.putExtra("sysLQty", model.getAssPieceQty());
                                intent.putExtra("totalPiece", totalPiece);
                                intent.putExtra("lowerUpc", model.getLowerUpc());
                                intent.putExtra("higherUpc", model.getHigherUpc());
                                intent.putExtra("Index", String.valueOf(model.getIndex()));
                                intent.putExtra("isPage", "");
                                intent.putExtra("ApprovalStatus", "");
                                intent.putExtra("lineNumber", "");
                                intent.putExtra("reasonId", "0");
                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("totalpieceqty", model.getTotalpieceqty());
                                intent.putExtra("prm_eligibility", model.getPrm_Eligibility());
                                intent.putExtra("prmId", prmId);
                                //intent.putExtra("status",model.getStatus());
                                ((PromotionReviewActivity) cContext).startActivityForResult(intent, 1);
                            } else {
                                handlePcMinusIvClick1(holder, position, model);

                            }
                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), "No vanstock available",
                                    cContext.getResources().getString(R.string.ok), "", "");
                        }
//                    }
                    } else if (model.getSpec().equals("S") && (routeType.equals("SL") || routeType.equals("DL")|| routeType.equals("LDL"))) {
                        Intent intent;
                        //  intent = new Intent(cContext, ItemDetailActivity.class);
                        intent = new Intent(cContext, FreegoodPromoSerialActivity.class);
                        intent.putExtra("position", String.valueOf(position));
                        intent.putExtra("ItemId", model.getItemCode());
                        intent.putExtra("ItemCode", model.getPrd_code());
                        intent.putExtra("ItemName", model.getItemName());
                        intent.putExtra("item_image", "");
                        intent.putExtra("ItemDesc", "");
                        intent.putExtra("Type", model.getSpec());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId", salID);
                        intent.putExtra("weighingItem", "");
                        intent.putExtra("sysHuomName", "");
                        intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                        intent.putExtra("sysHQty", model.getAssCaseQty());
                        intent.putExtra("sysLuom", "");
                        intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                        intent.putExtra("sysLQty", model.getAssPieceQty());
                        intent.putExtra("totalPiece", totalPiece);
                        intent.putExtra("lowerUpc", model.getLowerUpc());
                        intent.putExtra("higherUpc", model.getHigherUpc());
                        intent.putExtra("isPage", "");
                        //intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                        intent.putExtra("vanStockHuom", model.getVanstkhuomname());
                        intent.putExtra("vanStockLuom", model.getVanstkluomname());
                        intent.putExtra("vanStockHqty", model.getVanStkcsqty());
                        intent.putExtra("vanStockLqty", model.getVanStkpcqty());
                        intent.putExtra("prm_eligibility", model.getPrm_Eligibility());
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("totalpieceqty", model.getTotalpieceqty());
                        intent.putExtra("prmId", prmId);

                        intent.putExtra("totalCount", totalPiece);
                        int orderedQty3 = 0;
                        try {
                            orderedQty3 = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getAssCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getAssPieceQty())));
                        } catch (Exception ex) {
                        }
                        intent.putExtra("totEnteredPc", String.valueOf(orderedQty3));
                        //intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                        intent.putExtra("ApprovalStatus", "");
                        intent.putExtra("lineNumber", "");
                        intent.putExtra("reasonId", "0");
                        intent.putExtra("mustsell", "0");
                        intent.putExtra("promo", "0");
                        //intent.putExtra("status",model.getStatus());
                        ((PromotionReviewActivity) cContext).startActivityForResult(intent, 1);
                    } else {
                        holder.etAssPieceQty.clearFocus();
                        if (holder.etAssPieceQty.getText().length() > 0) {
                            int val = Integer.parseInt(holder.etAssPieceQty.getText().toString());
                            if (val > 0) {
                                holder.ivPcMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                                val = val - 1;
                                if (val == 0) {
                                    holder.etAssPieceQty.setText("");
                                } else {
                                    holder.etAssPieceQty.setText(String.valueOf(val));
                                }
                                isEditing = false;
                                promotionReview.get(position).setAssPieceQty(String.valueOf(val));
                                notifyItemChanged(position);
                                // listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                                listener.PlusPressed(position);
                            }
                        } else {
                            holder.etAssPieceQty.setText("");
                            isEditing = false;
                            promotionReview.get(position).setAssPieceQty("0");
                            notifyItemChanged(position);
                            //  listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                            listener.PlusPressed(position);
                        }

                    }
//                }
                }
            });
            if (!holder.etAssCaseQty.isFocused()) {

                holder.etAssCaseQty.removeTextChangedListener(holder.textWatcher);
            }
            holder.etAssCaseQty.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (model.getSpec().equals("S") && (routeType.equals("SL") || routeType.equals("DL")|| routeType.equals("LDL"))) {
                            if (Integer.parseInt(model.getVanStkcsqty()) > 0 || Integer.parseInt(model.getVanStkpcqty()) > 0) {
                                Intent intent;
                                //  intent = new Intent(cContext, ItemDetailActivity.class);
                                intent = new Intent(cContext, FreegoodPromoSerialActivity.class);
                                intent.putExtra("position", String.valueOf(position));
                                intent.putExtra("ItemId", model.getItemCode());
                                intent.putExtra("ItemCode", model.getPrd_code());
                                intent.putExtra("ItemName", model.getItemName());
                                intent.putExtra("ItemDesc", "");
                                intent.putExtra("Type", model.getSpec());
                                intent.putExtra("dspId", salID);
                                intent.putExtra("sysHuomName", "");
                                intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                                intent.putExtra("sysHQty", model.getAssCaseQty());
                                intent.putExtra("sysLuom", "");
                                intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                                intent.putExtra("sysLQty", model.getAssPieceQty());
                                //intent.putExtra("totalPiece", totalPiece);
                                intent.putExtra("totalPiece", model.getAssCaseQty());
                                intent.putExtra("lowerUpc", model.getLowerUpc());
                                intent.putExtra("higherUpc", model.getHigherUpc());
                                intent.putExtra("Index", String.valueOf(model.getIndex()));
                                intent.putExtra("isPage", "");
                                intent.putExtra("ApprovalStatus", "");
                                intent.putExtra("lineNumber", "");
                                intent.putExtra("reasonId", "0");
                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("prmId", prmId);
                                intent.putExtra("totalpieceqty", model.getTotalpieceqty());
                                intent.putExtra("prm_eligibility", model.getPrm_Eligibility());

                                ((PromotionReviewActivity) cContext).startActivityForResult(intent, 1);
                            } else {
                                showAlertDialog(cContext.getResources().getString(R.string.alert), "No vanstock available",
                                        cContext.getResources().getString(R.string.ok), "", "");
                            }
                    }
                    else if (model.getSpec().equals("Y") && (routeType.equals("SL") || routeType.equals("DL")|| routeType.equals("LDL")) && model.getPromotionType().equals("FG")) {
                        int batchcount = StockBatchTableAdapter.getBatchCount(model.getItemCode(), "Y");
                        if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {
                            Intent intent = new Intent(cContext, FreeGoodPromoBatchActivity.class);
                            intent.putExtra("position", String.valueOf(position));
                            intent.putExtra("ItemId", model.getItemCode());
                            intent.putExtra("ItemCode", model.getPrd_code());
                            intent.putExtra("ItemName", model.getItemName());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", model.getSpec());
                            intent.putExtra("dspId", salID);
                            intent.putExtra("sysHuomName", "");
                            intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                            intent.putExtra("sysHQty", model.getAssCaseQty());
                            intent.putExtra("sysLuom", "");
                            intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                            intent.putExtra("sysLQty", model.getAssPieceQty());
                            intent.putExtra("totalPiece", totalPiece);
                            intent.putExtra("lowerUpc", model.getLowerUpc());
                            intent.putExtra("higherUpc", model.getHigherUpc());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("isPage", "");
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("prm_eligibility", eligibility);
                            intent.putExtra("totalpieceqty", model.getTotalpieceqty());
                            intent.putExtra("prm_eligibility", model.getPrm_Eligibility());
                            intent.putExtra("prmId", prmId);
                            //intent.putExtra("status",model.getStatus());
                            ((PromotionReviewActivity) cContext).startActivityForResult(intent, 1);
                        } else {
                            holder.etAssCaseQty.getText().clear();
                        }
                    } else {
                        holder.etAssCaseQty.getText().clear();
                    }
                }
            });
//        if(!holder.etAssPieceQty.isFocused()){
//            holder.etAssPieceQty.removeTextChangedListener(holder.textWatcher);
//        }
            holder.etAssPieceQty.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    holder.etAssPieceQty.requestFocus();
                    return false;
                }
            });
            holder.etAssPieceQty.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    holder.etAssPieceQty.getText().clear();
                }
            });
            holder.etAssCaseQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {

//                    holder.etCaseQty.getText().clear();
                        holder.textWatcher.updatePosition(position, "case", holder.etAssCaseQty, holder.etAssPieceQty, holder.tventeredtotalqty);
                        holder.etAssCaseQty.addTextChangedListener(holder.textWatcher);
                        isEditing = true;
                    } else {

                        holder.etAssCaseQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                    }

                }
            });
            if (!holder.etAssPieceQty.isFocused()) {

                holder.etAssPieceQty.removeTextChangedListener(holder.textWatcher);
            }
            holder.etAssPieceQty.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (model.getSpec().equals("S") && (routeType.equals("SL") || routeType.equals("DL")|| routeType.equals("LDL")) && model.getPromotionType().equals("FG")) {
                        Intent intent;
                        //  intent = new Intent(cContext, ItemDetailActivity.class);
                        intent = new Intent(cContext, FreegoodPromoSerialActivity.class);
                        intent.putExtra("position", String.valueOf(position));
                        intent.putExtra("ItemId", model.getItemCode());
                        intent.putExtra("ItemCode", model.getPrd_code());
                        intent.putExtra("ItemName", model.getItemName());
                        intent.putExtra("item_image", "");
                        intent.putExtra("ItemDesc", "");
                        intent.putExtra("Type", model.getSpec());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId", salID);
                        intent.putExtra("weighingItem", "");
                        intent.putExtra("sysHuomName", "");
                        intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                        intent.putExtra("sysHQty", model.getAssCaseQty());
                        intent.putExtra("sysLuom", "");
                        intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                        intent.putExtra("sysLQty", model.getAssPieceQty());
                        intent.putExtra("totalPiece", totalPiece);
                        intent.putExtra("lowerUpc", model.getLowerUpc());
                        intent.putExtra("higherUpc", model.getHigherUpc());
                        intent.putExtra("isPage", "");
                        //intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                        intent.putExtra("vanStockHuom", model.getVanstkhuomname());
                        intent.putExtra("vanStockLuom", model.getVanstkluomname());
                        intent.putExtra("vanStockHqty", model.getVanStkcsqty());
                        intent.putExtra("vanStockLqty", model.getVanStkpcqty());


                        intent.putExtra("totalCount", totalPiece);
                        intent.putExtra("prmId", prmId);
                        intent.putExtra("prm_eligibility", eligibility);
//                    if(weighingItem.equals("Y")) {
//                        double orderedQty3 = 0.0;
//                        try {
//                            orderedQty3 = ((Double.parseDouble(model.getHigherUpc()) * Double.parseDouble(model.getAssCaseQty())) + (Double.parseDouble(model.getLowerUpc()) * Double.parseDouble(model.getAssPieceQty())));
//                            intent.putExtra("totEnteredPc", String.valueOf(orderedQty3));
//
//                        } catch (Exception ex) {
//                        }
//                    }else{
                        int orderedQty3 = 0;
                        try {
                            orderedQty3 = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getAssCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getAssPieceQty())));
                            intent.putExtra("totEnteredPc", String.valueOf(orderedQty3));

                        } catch (Exception ex) {
                        }
//                    }
                        //intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                        intent.putExtra("ApprovalStatus", "");
                        intent.putExtra("lineNumber", "");
                        intent.putExtra("reasonId", "0");
                        intent.putExtra("mustsell", "0");
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("totalpieceqty", model.getTotalpieceqty());
                        intent.putExtra("promo", "0");
                        //intent.putExtra("status",model.getStatus());
                        ((PromotionReviewActivity) cContext).startActivityForResult(intent, 1);
                    } else if (model.getSpec().equals("Y") && routeType.equals("SL") && model.getPromotionType().equals("FG")) {
                        int batchcount = StockBatchTableAdapter.getBatchCount(model.getItemCode(), "Y");
                        if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {
                            Intent intent = new Intent(cContext, FreeGoodPromoBatchActivity.class);
                            intent.putExtra("position", String.valueOf(position));
                            intent.putExtra("ItemId", model.getItemCode());
                            intent.putExtra("ItemCode", model.getPrd_code());
                            intent.putExtra("ItemName", model.getItemName());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", model.getSpec());
                            intent.putExtra("dspId", salID);
                            intent.putExtra("sysHuomName", "");
                            intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                            intent.putExtra("sysHQty", model.getAssCaseQty());
                            intent.putExtra("sysLuom", "");
                            intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                            intent.putExtra("sysLQty", model.getAssPieceQty());
                            intent.putExtra("totalPiece", totalPiece);
                            intent.putExtra("lowerUpc", model.getLowerUpc());
                            intent.putExtra("higherUpc", model.getHigherUpc());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("isPage", "");
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("prm_eligibility", eligibility);
                            intent.putExtra("totalpieceqty", model.getTotalpieceqty());
                            intent.putExtra("prm_eligibility", model.getPrm_Eligibility());
                            intent.putExtra("prmId", prmId);
                            //intent.putExtra("status",model.getStatus());
                            ((PromotionReviewActivity) cContext).startActivityForResult(intent, 1);
                        } else {
                            holder.etAssPieceQty.getText().clear();
                        }
                    } else {
                        holder.etAssPieceQty.getText().clear();
                    }
                }
            });
            holder.etAssPieceQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {
//                        holder.etPieceQty.getText().clear();
                        holder.textWatcher.updatePosition(position, "piece", holder.etAssCaseQty, holder.etAssPieceQty, holder.tventeredtotalqty);
                        holder.etAssPieceQty.addTextChangedListener(holder.textWatcher);

                        isEditing = true;
                    } else {
                        holder.etAssPieceQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                    }
                }
            });
            holder.rlitemdetail.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (model.getSpec().equals("Y") && (routeType.equals("SL") || routeType.equals("DL")|| routeType.equals("LDL"))) {

                        Intent intent = new Intent(cContext, FreeGoodPromoBatchActivity.class);
                        intent.putExtra("position", String.valueOf(position));
                        intent.putExtra("ItemId", model.getItemCode());
                        intent.putExtra("ItemCode", model.getPrd_code());
                        intent.putExtra("ItemName", model.getItemName());
                        intent.putExtra("ItemDesc", "");
                        intent.putExtra("Type", model.getSpec());
                        intent.putExtra("dspId", salID);
                        intent.putExtra("sysHuomName", "");
                        intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                        intent.putExtra("sysHQty", model.getAssCaseQty());
                        intent.putExtra("sysLuom", "");
                        intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                        intent.putExtra("sysLQty", model.getAssPieceQty());
                        intent.putExtra("totalPiece", totalPiece);
                        intent.putExtra("lowerUpc", model.getLowerUpc());
                        intent.putExtra("higherUpc", model.getHigherUpc());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("isPage", "");
                        intent.putExtra("ApprovalStatus", "");
                        intent.putExtra("lineNumber", "");
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("totalpieceqty", model.getTotalpieceqty());
                        intent.putExtra("reasonId", "0");
                        intent.putExtra("prmId", prmId);
                        //intent.putExtra("status",model.getStatus());
                        ((PromotionReviewActivity) cContext).startActivityForResult(intent, 1);
                    }
                    else if (model.getSpec().equals("S") && (routeType.equals("SL") || routeType.equals("DL") || routeType.equals("LDL"))) {
                        Intent intent;
                        //  intent = new Intent(cContext, ItemDetailActivity.class);
                        intent = new Intent(cContext, FreegoodPromoSerialActivity.class);
                        intent.putExtra("position", String.valueOf(position));
                        intent.putExtra("ItemId", model.getItemCode());
                        intent.putExtra("ItemCode", model.getPrd_code());
                        intent.putExtra("ItemName", model.getItemName());
                        intent.putExtra("item_image", "");
                        intent.putExtra("ItemDesc", "");
                        intent.putExtra("Type", model.getSpec());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId", salID);
                        intent.putExtra("weighingItem", "");
                        intent.putExtra("sysHuomName", "");
                        intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                        intent.putExtra("sysHQty", model.getAssCaseQty());
                        intent.putExtra("sysLuom", "");
                        intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                        intent.putExtra("sysLQty", model.getAssPieceQty());
                        intent.putExtra("totalPiece", totalPiece);
                        intent.putExtra("lowerUpc", model.getLowerUpc());
                        intent.putExtra("higherUpc", model.getHigherUpc());
                        intent.putExtra("isPage", "");
                        //intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                        intent.putExtra("vanStockHuom", model.getVanstkhuomname());
                        intent.putExtra("vanStockLuom", model.getVanstkluomname());
                        intent.putExtra("vanStockHqty", model.getVanStkcsqty());
                        intent.putExtra("vanStockLqty", model.getVanStkpcqty());

//                        intent.putExtra("totalCount", holder.totPc.getText().toString());
//                        intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
//                        intent.putExtra("customerId", cusId);
//                        intent.putExtra("payType", payType);

                        intent.putExtra("totalCount", totalPiece);
                        intent.putExtra("prmId", prmId);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("prm_eligibility", eligibility);
                        intent.putExtra("totalpieceqty", model.getTotalpieceqty());
                        intent.putExtra("prm_eligibility", model.getPrm_Eligibility());
//                    if(weighingItem.equals("Y")) {
//                        double orderedQty3 = 0.0;
//                        try {
//                            orderedQty3 = ((Double.parseDouble(model.getHigherUpc()) * Double.parseDouble(model.getAssCaseQty())) + (Double.parseDouble(model.getLowerUpc()) * Double.parseDouble(model.getAssPieceQty())));
//                        } catch (Exception ex) {
//                        }
//                        intent.putExtra("totEnteredPc", String.valueOf(orderedQty3));
//                    }
//                    else{
                        int orderedQty3 = 0;
                        try {
                            orderedQty3 = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getAssCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getAssPieceQty())));
                        } catch (Exception ex) {
                        }
                        intent.putExtra("totEnteredPc", String.valueOf(orderedQty3));
//                    }
                        //intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                        intent.putExtra("ApprovalStatus", "");
                        intent.putExtra("lineNumber", "");
                        intent.putExtra("reasonId", "0");
                        intent.putExtra("mustsell", "0");
                        intent.putExtra("promo", "0");
                        //intent.putExtra("status",model.getStatus());
                        ((PromotionReviewActivity) cContext).startActivityForResult(intent, 1);
                    }
                }
            });

            holder.rlBatchClick.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (model.getSpec().equals("S") && (routeType.equals("SL") || routeType.equals("DL")|| routeType.equals("LDL"))) {
                        Intent intent;
                        //  intent = new Intent(cContext, ItemDetailActivity.class);
                        intent = new Intent(cContext, FreegoodPromoSerialActivity.class);
                        intent.putExtra("position", String.valueOf(position));
                        intent.putExtra("ItemId", model.getItemCode());
                        intent.putExtra("ItemCode", model.getPrd_code());
                        intent.putExtra("ItemName", model.getItemName());
                        intent.putExtra("item_image", "");
                        intent.putExtra("ItemDesc", "");
                        intent.putExtra("Type", model.getSpec());
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("dspId", salID);
                        intent.putExtra("weighingItem", "");
                        intent.putExtra("sysHuomName", "");
                        intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                        intent.putExtra("sysHQty", model.getAssCaseQty());
                        intent.putExtra("sysLuom", "");
                        intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                        intent.putExtra("sysLQty", model.getAssPieceQty());
                        intent.putExtra("totalPiece", totalPiece);
                        intent.putExtra("lowerUpc", model.getLowerUpc());
                        intent.putExtra("higherUpc", model.getHigherUpc());
                        intent.putExtra("isPage", "");
                        //intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                        intent.putExtra("vanStockHuom", model.getVanstkhuomname());
                        intent.putExtra("vanStockLuom", model.getVanstkluomname());
                        intent.putExtra("vanStockHqty", model.getVanStkcsqty());
                        intent.putExtra("vanStockLqty", model.getVanStkpcqty());

//                        intent.putExtra("totalCount", holder.totPc.getText().toString());
//                        intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
//                        intent.putExtra("customerId", cusId);
//                        intent.putExtra("payType", payType);

                        intent.putExtra("totalCount", totalPiece);
                        intent.putExtra("prmId", prmId);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("prm_eligibility", eligibility);
                        intent.putExtra("totalpieceqty", model.getTotalpieceqty());
                        intent.putExtra("prm_eligibility", model.getPrm_Eligibility());
//                    if(weighingItem.equals("Y")) {
//                        double orderedQty3 = 0.0;
//                        try {
//                            orderedQty3 = ((Double.parseDouble(model.getHigherUpc()) * Double.parseDouble(model.getAssCaseQty())) + (Double.parseDouble(model.getLowerUpc()) * Double.parseDouble(model.getAssPieceQty())));
//                        } catch (Exception ex) {
//                        }
//                        intent.putExtra("totEnteredPc", String.valueOf(orderedQty3));
//                    }
//                    else{
                        int orderedQty3 = 0;
                        try {
                            orderedQty3 = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getAssCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getAssPieceQty())));
                        } catch (Exception ex) {
                        }
                        intent.putExtra("totEnteredPc", String.valueOf(orderedQty3));
//                    }
                        //intent.putExtra("totalPieceFOC", model.getTotalpcsFoc());
                        intent.putExtra("ApprovalStatus", "");
                        intent.putExtra("lineNumber", "");
                        intent.putExtra("reasonId", "0");
                        intent.putExtra("mustsell", "0");
                        intent.putExtra("promo", "0");
                        //intent.putExtra("status",model.getStatus());
                        ((PromotionReviewActivity) cContext).startActivityForResult(intent, 1);
                    }
                    else if (model.getSpec().equals("Y") && (routeType.equals("SL") || routeType.equals("DL")|| routeType.equals("LDL"))) {
                        int batchcount = StockBatchTableAdapter.getBatchCount(model.getItemCode(), "Y");
                        if (LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1)) {
                        } else if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {
                            Intent intent = new Intent(cContext, FreeGoodPromoBatchActivity.class);
                            intent.putExtra("position", String.valueOf(position));
                            intent.putExtra("ItemId", model.getItemCode());
                            intent.putExtra("ItemCode", model.getPrd_code());
                            intent.putExtra("ItemName", model.getItemName());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", model.getSpec());
                            intent.putExtra("dspId", salID);
                            intent.putExtra("sysHuomName", "");
                            intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                            intent.putExtra("sysHQty", model.getAssCaseQty());
                            intent.putExtra("sysLuom", "");
                            intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                            intent.putExtra("sysLQty", model.getAssPieceQty());
                            intent.putExtra("totalPiece", totalPiece);
                            intent.putExtra("lowerUpc", model.getLowerUpc());
                            intent.putExtra("higherUpc", model.getHigherUpc());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("isPage", "");
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("prm_eligibility", eligibility);
                            intent.putExtra("totalpieceqty", model.getTotalpieceqty());
                            intent.putExtra("prm_eligibility", model.getPrm_Eligibility());
                            intent.putExtra("prmId", prmId);
                            //intent.putExtra("status",model.getStatus());
                            ((PromotionReviewActivity) cContext).startActivityForResult(intent, 1);
                        } else {
                            if (Validate() || eligibility.equals("V")) {
                                Intent intent = new Intent(cContext, FreeGoodPromoBatchActivity.class);
                                intent.putExtra("position", String.valueOf(position));
                                intent.putExtra("ItemId", model.getItemCode());
                                intent.putExtra("ItemCode", model.getPrd_code());
                                intent.putExtra("ItemName", model.getItemName());
                                intent.putExtra("ItemDesc", "");
                                intent.putExtra("Type", model.getSpec());
                                intent.putExtra("dspId", salID);
                                intent.putExtra("sysHuomName", "");
                                intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                                intent.putExtra("sysHQty", model.getAssCaseQty());
                                intent.putExtra("sysLuom", "");
                                intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                                intent.putExtra("sysLQty", model.getAssPieceQty());
                                intent.putExtra("totalPiece", totalPiece);
                                intent.putExtra("lowerUpc", model.getLowerUpc());
                                intent.putExtra("higherUpc", model.getHigherUpc());
                                intent.putExtra("Index", String.valueOf(model.getIndex()));
                                intent.putExtra("isPage", "");
                                intent.putExtra("ApprovalStatus", "");
                                intent.putExtra("lineNumber", "");
                                intent.putExtra("reasonId", "0");
                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("prm_eligibility", eligibility);
                                intent.putExtra("totalpieceqty", model.getTotalpieceqty());
                                intent.putExtra("prm_eligibility", model.getPrm_Eligibility());
                                intent.putExtra("prmId", prmId);
                                //intent.putExtra("status",model.getStatus());
                                ((PromotionReviewActivity) cContext).startActivityForResult(intent, 1);
                            } else {
                                showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.Qty_Assigned_incorrectly), cContext.getResources().getString(R.string.ok), "", "alert");
                            }
//                         }
                        }
                    } else {

                    }

                }
            });

//        if(model.getCsplus().equals("0")) {
//            holder.etAssCaseQty.setEnabled(false);
//            holder.etAssPieceQty.setEnabled(false);
//        }
//        else
//        {
//            holder.etAssCaseQty.setEnabled(true);
//            holder.etAssPieceQty.setEnabled(true);
//
//        }

            if (model.getCsplus().equals("0")) {
                holder.etAssCaseQty.setEnabled(false);
                holder.etAssPieceQty.setEnabled(false);
            }
            else {
                if ((routeType.equals("SL") || routeType.equals("DL")|| routeType.equals("LDL"))) {
                    if (model.getPromotionType().equals("FG")) {
                        if (model.getSpec().equals("Y")) {
                            int batchcount = StockBatchTableAdapter.getBatchCount(model.getItemCode(), "Y");
                            if (LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)) {
                                holder.tvSpec.setVisibility(View.VISIBLE);
                                holder.tvSpec.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
                                holder.tvSpec.setTextColor(cContext.getResources().getColor(R.color.white));
                                holder.tvSpec.setText(R.string.batch);
                                holder.etAssCaseQty.setEnabled(true);
                                holder.etAssCaseQty.setFocusable(false);
                                holder.etAssCaseQty.setClickable(true);
                            } else {
                                holder.tvSpec.setVisibility(View.VISIBLE);
                                holder.tvSpec.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
                                holder.tvSpec.setTextColor(cContext.getResources().getColor(R.color.white));
                                holder.tvSpec.setText(R.string.batch);
                                holder.etAssCaseQty.setEnabled(true);
                                holder.etAssCaseQty.setFocusable(true);
                                holder.etAssCaseQty.setClickable(false);
                            }
                        } else if (model.getSpec().equals("S")) {
                            holder.tvSpec.setVisibility(View.VISIBLE);
                            holder.tvSpec.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
                            holder.tvSpec.setTextColor(cContext.getResources().getColor(R.color.white));
                            holder.tvSpec.setText(R.string.serial);
                            holder.etAssCaseQty.setEnabled(false);
                        } else {
                            holder.tvSpec.setVisibility(View.GONE);
                            holder.etAssCaseQty.setEnabled(true);
                            holder.etAssPieceQty.setEnabled(true);
                        }
                    } else {
                        holder.tvSpec.setVisibility(View.GONE);
                        holder.etAssCaseQty.setEnabled(true);
                        holder.etAssPieceQty.setEnabled(true);
                    }
                } else {
                    holder.etAssCaseQty.setEnabled(true);
                    holder.etAssPieceQty.setEnabled(true);
                }

            }
            int Qty = 0;
            try {
                Qty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getAssCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getAssPieceQty())));
            } catch (Exception ex) {
            }

            if (Qty == 0) {
                holder.tventeredtotalqty.setText("");
            } else {
                if (eligibility.equals("V") && model.getPromotionType().equals("FG")) {
                    holder.tventeredtotalqty.setText(
                            String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(String.valueOf(Qty)) * Double.parseDouble(model.getPieceprice()))
                    );
                } else {
                    holder.tventeredtotalqty.setText(String.valueOf(Qty) + "");
                }
                //holder.tventeredtotalqty.setText(String.valueOf(Qty) + "");
            }
//        }

            if (model.getSpec().equals("Y") || model.getSpec().equals("S")) {
                holder.spHigherUom.setEnabled(false);
                holder.spLowerUom.setEnabled(false);
            } else {
                holder.spHigherUom.setEnabled(true);
                holder.spLowerUom.setEnabled(true);
            }
            if ("S".equalsIgnoreCase(model.getSpec())&&(!routeType.equals("OR"))) {

                // Restrict typing only
                holder.etAssCaseQty.setKeyListener(null);

                // ❌ no keyboard
                holder.etAssCaseQty.setFocusable(false);
                holder.etAssCaseQty.setFocusableInTouchMode(false);
                holder.etAssCaseQty.setCursorVisible(false);

                // ✅ allow click
                holder.etAssCaseQty.setClickable(true);
                holder.etAssCaseQty.setEnabled(true);



                holder.etAssPieceQty.setKeyListener(null);

                // ❌ no keyboard
                holder.etAssPieceQty.setFocusable(false);
                holder.etAssPieceQty.setFocusableInTouchMode(false);
                holder.etAssPieceQty.setCursorVisible(false);

                // ✅ allow click
                holder.etAssPieceQty.setClickable(true);
                holder.etAssPieceQty.setEnabled(true);
            }

        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
//        }
    }

    private boolean Validate()
    {
        int tot=0;

        for (int i = 0; i < promotionReview.size(); i++) {

            //upc = Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(pomotionReview.get(i).getItemCode()));
            int csQty = Integer.parseInt(promotionReview.get(i).getAssCaseQty());
            int pcQty = Integer.parseInt(promotionReview.get(i).getAssPieceQty());
            int huomupc=Integer.parseInt(promotionReview.get(i).getHigherUpc());
            int luomupc=Integer.parseInt(promotionReview.get(i).getLowerUpc());
            tot = tot + (csQty * huomupc) + (pcQty*luomupc);
        }


        if (tot <= Integer.parseInt(totalPiece)) {
            return true;
        }else {
            return false;
        }

    }
    private boolean ValidateDb()
    {
        double tot=0;

        for (int i = 0; i < promotionReview.size(); i++) {

            //upc = Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(pomotionReview.get(i).getItemCode()));
            double csQty = Double.parseDouble(promotionReview.get(i).getAssCaseQty());
            double pcQty = Double.parseDouble(promotionReview.get(i).getAssPieceQty());
            double huomupc=Double.parseDouble(promotionReview.get(i).getHigherUpc());
            double luomupc=Double.parseDouble(promotionReview.get(i).getLowerUpc());
            tot = tot + (csQty * huomupc) + (pcQty*luomupc);
        }


        if (tot <= Double.parseDouble(totalPiece)) {
            return true;
        }else {
            return false;
        }

    }

    public int ValidateAllowedQty() {
        int Total = 0;
        try {
            for (int i = 0; i < promotionReview.size(); i++) {

                //upc = Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(pomotionReview.get(i).getItemCode()));
                int csQty = Integer.parseInt(promotionReview.get(i).getAssCaseQty());
                int pcQty = Integer.parseInt(promotionReview.get(i).getAssPieceQty());
                int huomupc=Integer.parseInt(promotionReview.get(i).getHigherUpc());
                int luomupc=Integer.parseInt(promotionReview.get(i).getLowerUpc());
                Total = Total + (csQty * huomupc) + (pcQty*luomupc);
            }

        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
        return Total;
    }

    private void handleCsPlusIvClick(ViewHolderCustomer holder, int position, PromotionReviewDataModel model) {
        try {
            holder.ivCsPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
            holder.etAssCaseQty.clearFocus();
            if (holder.etAssCaseQty.getText().length() > 0) {
                int val = Integer.parseInt(holder.etAssCaseQty.getText().toString());
                val = val + 1;
                holder.etAssCaseQty.setText(String.valueOf(val));


            } else {
                holder.etAssCaseQty.setText("1");

            }
            isEditing = false;
            if (holder.etAssCaseQty.getText().toString().equals("")) {
                promotionReview.get(position).setAssCaseQty("0");
            } else {
                promotionReview.get(position).setAssCaseQty(holder.etAssCaseQty.getText().toString());
            }

            notifyItemChanged(position);
            //  listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
            listener.PlusPressed(position);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
    }
    private void handlePcPlusIvClick1(ViewHolderCustomer holder, int position, PromotionReviewDataModel model) {

        try {

            {
                holder.ivPcPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                holder.etAssPieceQty.clearFocus();
//
                if (holder.etAssPieceQty.getText().length() > 0) {
                    int val = Integer.parseInt(holder.etAssPieceQty.getText().toString());

                    val = val + 1;
                    holder.etAssPieceQty.setText(String.valueOf(val));


                } else {

                    holder.etAssPieceQty.setText(String.valueOf(1));


                }
                isEditing = false;
                if (holder.etAssPieceQty.getText().toString().equals("")) {
                    promotionReview.get(position).setAssPieceQty("0");
                } else {
                    promotionReview.get(position).setAssPieceQty(holder.etAssPieceQty.getText().toString());
                }
                notifyItemChanged(position);
                //  listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                listener.PlusPressed(position);
            }

            handleCsPlusIvClickBatch(holder, position, model);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
    }
    private void handleCsPlusIvClick1(ViewHolderCustomer holder, int position, PromotionReviewDataModel model) {
        try {
            holder.ivCsPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
            holder.etAssCaseQty.clearFocus();
            if (holder.etAssCaseQty.getText().length() > 0) {
                int val = Integer.parseInt(holder.etAssCaseQty.getText().toString());
                val = val + 1;
                holder.etAssCaseQty.setText(String.valueOf(val));


            } else {
                holder.etAssCaseQty.setText("1");

            }
            isEditing = false;
            if (holder.etAssCaseQty.getText().toString().equals("")) {
                promotionReview.get(position).setAssCaseQty("0");
            } else {
                promotionReview.get(position).setAssCaseQty(holder.etAssCaseQty.getText().toString());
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
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
    }
    private void handleCsPlusIvClickBatch(ViewHolderCustomer holder, int position, PromotionReviewDataModel model) {
        try {
            ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(model.getItemCode(), "Y");

            // Get the total quantity to allocate
            int orderedQty = 0;
            try {
                orderedQty = ((Integer.parseInt(promotionReview.get(position).getHigherUpc()) * Integer.parseInt(promotionReview.get(position).getAssCaseQty()))
                        + (Integer.parseInt(promotionReview.get(position).getLowerUpc()) * Integer.parseInt(promotionReview.get(position).getAssPieceQty())));
            } catch (Exception ex) {
                orderedQty = 0;
            }

            int valToAllocate = orderedQty;
            ArrayList<BatchArrayList> batch_list = new ArrayList<>();

            for (BatchArrayList batch : modelBatch) {
                BatchArrayList data = new BatchArrayList();

                // Basic batch info
                data.setBatch_Code(batch.getBatch_Code());
                data.setBatch_Date(batch.getBatch_Date());
                data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(model.getItemCode()) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
                data.setBatchUomId(batch.getBatch_Uom());
                data.setDspSerialId(batch.getDspSerialId());
                data.setDspDetailId(batch.getDspDetailId());
                data.setItemId(model.getItemCode());
                data.setTransType("FG");
                data.setSpec("Y");

                // Available stock in this batch
                int alreadyUsedFCQty = 0;
                int alreadyUsedSLQty = 0;
                int alreadyUsedQty = 0;
                int alreadyUsedFgQty = 0;
                try {
                    alreadyUsedFCQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(batch.getBatch_Code(), model.getItemCode(), batch.getDspSerialId(), "FC"));
                    alreadyUsedSLQty = Integer.parseInt(SalesBatchTableAdapter.getLiQty(batch.getBatch_Code(), model.getItemCode(), batch.getDspSerialId(), "SL"));
                    alreadyUsedFgQty = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQtyNew(batch.getBatch_Code(), model.getItemCode(), batch.getDspSerialId(),prmId));
                    alreadyUsedQty = alreadyUsedFCQty + alreadyUsedSLQty + alreadyUsedFgQty;
                } catch (Exception ignored) {
                }

                //int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
                int sysQty = (int) Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;

                // FIFO Allocation Logic
                int allocatedQty = 0;
                if (valToAllocate > 0 && sysQty > 0) {
                    allocatedQty = Math.min(sysQty, valToAllocate);
                    valToAllocate -= allocatedQty;
                }

                data.setLiQty(String.valueOf(allocatedQty));  // Can be 0
                data.setSysQty(String.valueOf(sysQty));
                data.setAdjQty("0");
                data.setPrmId(prmId);


                // Always add, even if liQty is 0
                batch_list.add(data);
            }
            FreeGoodTempPromoTableAdapter.insertAllBatchData(batch_list);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

    }

    private void handleCsMinusIvClick(ViewHolderCustomer holder, int position, PromotionReviewDataModel model) {
        try {
            holder.etAssCaseQty.clearFocus();
            if (holder.etAssCaseQty.getText().length() > 0) {

                int val = Integer.parseInt(holder.etAssCaseQty.getText().toString());
                if (val > 0) {
                    holder.ivCsMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    val = val - 1;
                    if (val == 0) {
                        holder.etAssCaseQty.setText("");
                    } else {
                        holder.etAssCaseQty.setText(String.valueOf(val));
                    }
                    isEditing = false;
                    promotionReview.get(position).setAssCaseQty(String.valueOf(val));
                    notifyItemChanged(position);
//                        listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                    listener.PlusPressed(position);
                }
            } else {
                holder.etAssCaseQty.setText("");
                isEditing = false;
                promotionReview.get(position).setAssCaseQty("0");
                notifyItemChanged(position);
                //  listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                listener.PlusPressed(position);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

    }

    private void handleCsMinusIvClick1(ViewHolderCustomer holder, int position, PromotionReviewDataModel model) {
        try {
            holder.etAssCaseQty.clearFocus();
            if (holder.etAssCaseQty.getText().length() > 0) {
                handleCsMinusIvClickBatchLIFO(holder, position, model);
                int val = Integer.parseInt(holder.etAssCaseQty.getText().toString());
                if (val > 0) {
                    holder.ivCsMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    val = val - 1;
                    if (val == 0) {
                        holder.etAssCaseQty.setText("");
                    } else {
                        holder.etAssCaseQty.setText(String.valueOf(val));
                    }
                    isEditing = false;
                    promotionReview.get(position).setAssCaseQty(String.valueOf(val));
                    notifyItemChanged(position);
//                        listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                    listener.PlusPressed(position);
                }
            } else {
                holder.etAssCaseQty.setText("");
                isEditing = false;
                promotionReview.get(position).setAssCaseQty("0");
                notifyItemChanged(position);
                //  listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                listener.PlusPressed(position);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

    }
   private void handlePcMinusIvClick1(ViewHolderCustomer holder, int position, PromotionReviewDataModel model) {
        try {
            holder.etAssPieceQty.clearFocus();
            if (holder.etAssPieceQty.getText().length() > 0) {
                handlePcMinusIvClickBatchLIFO(holder, position, model);
                int val = Integer.parseInt(holder.etAssPieceQty.getText().toString());
                if (val > 0) {
                    holder.ivPcMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    val = val - 1;
                    if (val == 0) {
                        holder.etAssPieceQty.setText("");
                    } else {
                        holder.etAssPieceQty.setText(String.valueOf(val));
                    }
                    isEditing = false;
                    promotionReview.get(position).setAssPieceQty(String.valueOf(val));
                    notifyItemChanged(position);
                    // listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                    listener.PlusPressed(position);
                }
            } else {
                holder.etAssPieceQty.setText("");
                isEditing = false;
                promotionReview.get(position).setAssPieceQty("0");
                notifyItemChanged(position);
                //  listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                listener.PlusPressed(position);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

    }
    private void handleCsMinusIvClickBatchLIFO(ViewHolderCustomer holder, int position, PromotionReviewDataModel model) {
        try {
            ArrayList<BatchArrayList> originalBatchList = StockBatchTableAdapter.getAllBatchDataForSales(model.getItemCode(), "Y");
            ArrayList<BatchArrayList> lifoList = new ArrayList<>(originalBatchList);
            Collections.reverse(lifoList); // only reverse for processing logic

            int valToRemove = 0;
            try {
                valToRemove = Integer.parseInt(promotionReview.get(position).getHigherUpc()) * 1;
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            // Map to store updated liQtys (key = batchCode)
            HashMap<String, String> updatedLiQtyMap = new HashMap<>();

            for (BatchArrayList batch : lifoList) {
                String batchCode = batch.getBatch_Code();
                int liQty = 0;
                try {
                    liQty = Integer.parseInt(FreeGoodTempPromoTableAdapter.getLiQty(batchCode, model.getItemCode(), batch.getDspSerialId()));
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

            // Now apply updates in original batch order
            ArrayList<BatchArrayList> batch_list = new ArrayList<>();

            for (BatchArrayList batch : originalBatchList) {
                BatchArrayList data = new BatchArrayList();
                String batchCode = batch.getBatch_Code();

                data.setBatch_Code(batchCode);
                data.setBatch_Date(batch.getBatch_Date());
                data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(model.getItemCode()) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
                data.setBatchUomId(batch.getBatch_Uom());
                data.setDspSerialId(batch.getDspSerialId());
                data.setDspDetailId(batch.getDspDetailId());
                data.setItemId(model.getItemCode());
                data.setTransType("FG");
                data.setSpec("Y");

                int alreadyUsedFCQty = 0;
                int alreadyUsedSLQty = 0;
                int alreadyUsedQty = 0;
                int alreadyUsedFgQty = 0;
                try {
                    alreadyUsedFCQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(batchCode, model.getItemCode(), batch.getDspSerialId(), "FC"));
                    alreadyUsedSLQty = Integer.parseInt(SalesBatchTableAdapter.getLiQty(batchCode, model.getItemCode(), batch.getDspSerialId(), "SL"));
                    alreadyUsedFgQty = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQtyNew(batch.getBatch_Code(), model.getItemCode(), batch.getDspSerialId(),prmId));
                    alreadyUsedQty = alreadyUsedFCQty + alreadyUsedSLQty + alreadyUsedFgQty;

                } catch (Exception ignored) {
                }

//                int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
                int sysQty = (int) Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;

                String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : FreeGoodTempPromoTableAdapter.getLiQty(batchCode, model.getItemCode(), batch.getDspSerialId());

                data.setLiQty(updatedLiQty);
                data.setSysQty(String.valueOf(sysQty));
                data.setAdjQty("0");
                data.setPrmId(prmId);


                batch_list.add(data); // preserve original order
            }

            FreeGoodTempPromoTableAdapter.insertAllBatchData(batch_list); // final insert with original order
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
    }
    private void handlePcMinusIvClickBatchLIFO(ViewHolderCustomer holder, int position, PromotionReviewDataModel model) {
        try {
            ArrayList<BatchArrayList> originalBatchList = StockBatchTableAdapter.getAllBatchDataForSales(model.getItemCode(), "Y");
            ArrayList<BatchArrayList> lifoList = new ArrayList<>(originalBatchList);
            Collections.reverse(lifoList); // only reverse for processing logic

            int valToRemove = 0;
            try {
                valToRemove = Integer.parseInt(promotionReview.get(position).getLowerUpc()) * 1;
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            // Map to store updated liQtys (key = batchCode)
            HashMap<String, String> updatedLiQtyMap = new HashMap<>();

            for (BatchArrayList batch : lifoList) {
                String batchCode = batch.getBatch_Code();
                int liQty = 0;
                try {
                    liQty = Integer.parseInt(FreeGoodTempPromoTableAdapter.getLiQty(batchCode, model.getItemCode(), batch.getDspSerialId()));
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

            // Now apply updates in original batch order
            ArrayList<BatchArrayList> batch_list = new ArrayList<>();

            for (BatchArrayList batch : originalBatchList) {
                BatchArrayList data = new BatchArrayList();
                String batchCode = batch.getBatch_Code();

                data.setBatch_Code(batchCode);
                data.setBatch_Date(batch.getBatch_Date());
                data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(model.getItemCode()) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
                data.setBatchUomId(batch.getBatch_Uom());
                data.setDspSerialId(batch.getDspSerialId());
                data.setDspDetailId(batch.getDspDetailId());
                data.setItemId(model.getItemCode());
                data.setTransType("FG");
                data.setSpec("Y");

                int alreadyUsedFCQty = 0;
                int alreadyUsedSLQty = 0;
                int alreadyUsedQty = 0;
                int alreadyUsedFgQty = 0;
                try {
                    alreadyUsedFCQty = Integer.parseInt(FOCTempBatchTableAdapter.getLiQty(batchCode, model.getItemCode(), batch.getDspSerialId(), "FC"));
                    alreadyUsedSLQty = Integer.parseInt(SalesBatchTableAdapter.getLiQty(batchCode, model.getItemCode(), batch.getDspSerialId(), "SL"));
                    alreadyUsedFgQty = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQtyNew(batch.getBatch_Code(), model.getItemCode(), batch.getDspSerialId(),prmId));
                    alreadyUsedQty = alreadyUsedFCQty + alreadyUsedSLQty + alreadyUsedFgQty;

                } catch (Exception ignored) {
                }

//                int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
                int sysQty = (int) Double.parseDouble(batch.getLiQty()) - alreadyUsedQty;

                String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : FreeGoodTempPromoTableAdapter.getLiQty(batchCode, model.getItemCode(), batch.getDspSerialId());

                data.setLiQty(updatedLiQty);
                data.setSysQty(String.valueOf(sysQty));
                data.setAdjQty("0");
                data.setPrmId(prmId);

                batch_list.add(data); // preserve original order
            }

            FreeGoodTempPromoTableAdapter.insertAllBatchData(batch_list); // final insert with original order
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
    }


    private void allocateBatchForTyping(PromotionReviewDataModel model) {
        try {
            ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(model.getItemCode(), "Y");

            // Get the total quantity to allocate
            int orderedQty = 0;
            try {
                orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getAssCaseQty()))
                        + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getAssPieceQty())));
            } catch (Exception ex) {

            }

            int valToAllocate = orderedQty;
            ArrayList<BatchArrayList> batch_list = new ArrayList<>();

            for (BatchArrayList batch : modelBatch) {
                BatchArrayList data = new BatchArrayList();

                // Basic batch info
                data.setBatch_Code(batch.getBatch_Code());
                data.setBatch_Date(batch.getBatch_Date());
                data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(model.getItemCode()) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
                data.setBatchUomId(batch.getBatch_Uom());
                data.setDspSerialId(batch.getDspSerialId());
                data.setDspDetailId(batch.getDspDetailId());
                data.setItemId(model.getItemCode());
                data.setTransType("FG");
                data.setSpec("Y");

                // Available stock in this batch
                int alreadyUsedFCQty = 0;
                int alreadyUsedSLQty = 0;
                int alreadyUsedQty = 0;
                int alreadyUsedFgQty = 0;
                try {
                    String alreadyUsedFCQtyS = FOCTempBatchTableAdapter.getLiQty(batch.getBatch_Code(), model.getItemCode(), batch.getDspSerialId(), "FC");
                    String alreadyUsedSLQtyS = SalesBatchTableAdapter.getLiQty(batch.getBatch_Code(), model.getItemCode(), batch.getDspSerialId(), "SL");
                    String alreadyUsedFgQtyS = FreeGoodTempBatchAdapter.getLiQtyNew(batch.getBatch_Code(), model.getItemCode(), batch.getDspSerialId(),prmId);
                    if (alreadyUsedFCQtyS != null && !alreadyUsedFCQtyS.isEmpty()) {
                        alreadyUsedFCQty = (int) Double.parseDouble(alreadyUsedFCQtyS);
                    }
                    if (alreadyUsedSLQtyS != null && !alreadyUsedSLQtyS.isEmpty()) {
                        alreadyUsedSLQty = (int) Double.parseDouble(alreadyUsedSLQtyS);
                    }
                    if (alreadyUsedFgQtyS != null && !alreadyUsedFgQtyS.isEmpty()) {
                        alreadyUsedFgQty = (int) Double.parseDouble(alreadyUsedFgQtyS);
                    }
                    alreadyUsedQty = alreadyUsedFCQty + alreadyUsedSLQty + alreadyUsedFgQty;
                } catch (Exception ignored) {
                }

//            int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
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
                data.setAdjQty("0");
                data.setPrmId(prmId);

                // Always add, even if liQty is 0
                batch_list.add(data);
            }

            // Insert batch allocation for this item
            FreeGoodTempPromoTableAdapter.insertAllBatchData(batch_list);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
    }



    @Override
    public int getItemCount() {
        return promotionReview.size();
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tv_sold_qty_col_promotion_review_adapter,tv_pc_col_promotion_review_adapter,tv_sold_qty_hip_promotion_review_adapter,tv_tot_open_promotion_review_adapter,tv_tot_close_promotion_review_adapter,tventeredtotal,tventeredtotalqty,tvItemName,tvUpc,tvSoldCsQty,tvSoldTotQty,tvPcQty,tvSold,tvPc,tvcs_promotion,tvpc_promotion,
                tvStkhuomqty,tvStkluomqty,tvcsStkqty,tvpcStkqty,tvSoldCs,tvsoldluomqty_semicolon,tvOld,tvNew,tvVanstockLabel;
        EditText etAssCaseQty,etAssPieceQty;
        ImageView ivCsMinus,ivCsPlus,ivPcMinus,ivPcPlus;
        RelativeLayout rlPromotionReview,rlBatchClick,rlitemdetail;
        public CustomTextWatcher textWatcher;
        TextView  tvDiscItem,tvDiscItemAmt;
        Spinner spHigherUom, spLowerUom;
        TextView tvTotPc, tvItemCode,tvStkhuomname,tvStkluomname,tvSpec;
        Spinner spCs,spPc;

        SpinnerAdapterUOM spHigherUomAdapter;
        SpinnerAdapterUOM spLowerUomAdapter;
        LinearLayout llHigherUomView,llLowerSpUomView;
        ConstraintLayout llLowerUomView,llHigherrUomView;
        private ArrayList<SpinnerDataModelUOM> spHigherUomList = new ArrayList<>();
        private ArrayList<SpinnerDataModelUOM> spLowerUomList = new ArrayList<>();

        public ViewHolderCustomer(@NonNull View itemView ,CustomTextWatcher watcher, Context context) {
            super(itemView);
            try {

                tvItemName = itemView.findViewById(R.id.tv_item_name_promotion_review_adapter);
                tvUpc = itemView.findViewById(R.id.tv_upc_count_promotion_review_adapter);
                tvSold = itemView.findViewById(R.id.tv_sold_qty_promotion_review_adapter);
                tvSoldCs = itemView.findViewById(R.id.tv_sold_qty_cs_promotion_review_adapter);
                tvSoldCsQty = itemView.findViewById(R.id.tv_sold_qty_val_promotion_review_adapter);
                tvSoldTotQty = itemView.findViewById(R.id.tv_tot_promotion_review_adapter);
                tvPc = itemView.findViewById(R.id.tv_pc_promotion_review_adapter);
                tvPcQty = itemView.findViewById(R.id.tv_pc_val_promotion_review_adapter);
                etAssCaseQty = itemView.findViewById(R.id.et_cs_ass_qty_promotion_review_adapter);
                etAssPieceQty = itemView.findViewById(R.id.et_pc_ass_qty_promotion_review_adapter);
                ivCsMinus = itemView.findViewById(R.id.iv_minus_case_promotion_review_adapter);
                ivCsPlus = itemView.findViewById(R.id.iv_plus_case_promotion_review_adapter);
                ivPcMinus = itemView.findViewById(R.id.iv_pc_minus_promotion_review_adapter);
                ivPcPlus = itemView.findViewById(R.id.iv_pc_plus_promotion_review_adapter);
                rlPromotionReview = itemView.findViewById(R.id.rl_promotion_review_adapter);
                rlitemdetail = itemView.findViewById(R.id.rl_item_promotion_review_adapter);
                tvcs_promotion = itemView.findViewById(R.id.tv_cs_promotion_review_adapter);
                tvpc_promotion = itemView.findViewById(R.id.tv_pc_promotion_review_adapter);
                tvsoldluomqty_semicolon = itemView.findViewById(R.id.tv_pc_col_promotion_review_adapter);
                tvOld = itemView.findViewById(R.id.tv_old_promotion_review_adapter);
                tvNew = itemView.findViewById(R.id.tv_new_promotion_review_adapter);
                tvSpec = itemView.findViewById(R.id.tv_batch_serial_sales_details_adapter);
                rlBatchClick = itemView.findViewById(R.id.rl_cs_pc_promotion_review_adapter);

                tv_tot_open_promotion_review_adapter = itemView.findViewById(R.id.tv_tot_open_promotion_review_adapter);
                tv_tot_close_promotion_review_adapter = itemView.findViewById(R.id.tv_tot_close_promotion_review_adapter);
                tv_sold_qty_hip_promotion_review_adapter = itemView.findViewById(R.id.tv_sold_qty_hip_promotion_review_adapter);
                tv_pc_col_promotion_review_adapter = itemView.findViewById(R.id.tv_pc_col_promotion_review_adapter);
                tv_sold_qty_col_promotion_review_adapter = itemView.findViewById(R.id.tv_sold_qty_col_promotion_review_adapter);

                tvDiscItem = itemView.findViewById(R.id.tv_item_disc);
                tvDiscItemAmt = itemView.findViewById(R.id.tv_item_disc_amt);
                tvVanstockLabel = itemView.findViewById(R.id.tv_van_stk_title);
                tvStkhuomqty = itemView.findViewById(R.id.tv_van_stk_h_uom_qty);
                tvStkluomqty = itemView.findViewById(R.id.tv_van_stk_l_uom_qty);
                tvStkhuomname = itemView.findViewById(R.id.tv_van_stk_h_uom);
                tvStkluomname = itemView.findViewById(R.id.tv_van_stk_l_uom);
                etAssCaseQty.setSelectAllOnFocus(true);
                etAssPieceQty.setSelectAllOnFocus(true);
                llLowerUomView = itemView.findViewById(R.id.ll_pc_promotion_review_adapter);
                llHigherrUomView = itemView.findViewById(R.id.ll_cs_promotion_review_adapter);
                llHigherUomView = itemView.findViewById(R.id.ll_cs_sp_promotion_review_adapter);
                llLowerSpUomView = itemView.findViewById(R.id.ll_pc_sp_promotion_review_adapter);


                spHigherUom = itemView.findViewById(R.id.sp_cs_promotion_review_adapter);
                spLowerUom = itemView.findViewById(R.id.sp_pc_promotion_review_adapter);
                spHigherUom.setFocusableInTouchMode(true);
                spLowerUom.setFocusableInTouchMode(true);
                tvItemCode = itemView.findViewById(R.id.tv_item_code_promotion_review_adapter);
                tventeredtotal = itemView.findViewById(R.id.tv_entered_total);
                tventeredtotalqty = itemView.findViewById(R.id.tv_entered_total_qty);

                tvTotPc = itemView.findViewById(R.id.tv_tot_promotion_review_adapter);
                //spHigherUom = itemView.findViewById(R.id.sp_cs_collection_detail_adapter);
                //spLowerUom = itemView.findViewById(R.id.sp_pc_collection_detail_adapter);
                this.textWatcher = watcher;

                tvItemCode.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
                tvItemName.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
                etAssCaseQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
                etAssPieceQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
                tvDiscItemAmt.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));

                spHigherUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parent, View view, int spPosition, long id) {

                        if (higher) {
                            higher = false;
                            promotionReview.get(getAbsoluteAdapterPosition()).setSelectedHigherUom(spHigherUomList.get(spPosition).getUomID());
                            promotionReview.get(getAbsoluteAdapterPosition()).setAssCaseQty("0");
                            promotionReview.get(getAbsoluteAdapterPosition()).setSelectedLowerUom("0");
                            promotionReview.get(getAbsoluteAdapterPosition()).setAssPieceQty("0");
                            spHigherUom.clearFocus();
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
                            promotionReview.get(getAbsoluteAdapterPosition()).setSelectedLowerUom(spLowerUomList.get(spPosition).getUomID());
                            promotionReview.get(getAbsoluteAdapterPosition()).setAssPieceQty("0");
                            spLowerUom.clearFocus();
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
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
            }

        }

    }

    public void updateList(ArrayList<PromotionReviewDataModel> list) {
        promotionReview = list;
        notifyDataSetChanged();

    }




    @TargetApi(Build.VERSION_CODES.N)
    public ArrayList<SpinnerDataModelUOM> getLowerUomList(ArrayList<SpinnerDataModelUOM> uomList, String higherUomUpc) {


        ArrayList<SpinnerDataModelUOM> spList = new ArrayList<>();
        for (int i = 0; i < uomList.size(); i++) {
            if (Integer.parseInt(uomList.get(i).getUpc()) < Integer.parseInt(higherUomUpc)) {
                spList.add(uomList.get(i));
            }
        }

        // Sort in ascending order (lowest first)
        spList.sort((a, b) -> Integer.compare(Integer.parseInt(a.getUpc()), Integer.parseInt(b.getUpc())));



        return spList;
    }

    public int getSelectedLowerUomPosition(ArrayList<SpinnerDataModel> list, String selectedUomID) {

        for (int i = 0; i < list.size(); i++) {

            if (Integer.parseInt(list.get(i).getId()) == Integer.parseInt(selectedUomID))
                return i;
        }

        return -1;
    }

    public RouteItemsSelUOMDataModel getLowerUomDetailList(ArrayList<RouteItemsSelUOMDataModel> uomList, String lowerUomId) {

        for (int i = 0; i < uomList.size(); i++) {
            if (uomList.get(i).getUomID().equals(lowerUomId)) {
                return uomList.get(i);
            }
        }

        return null;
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
        private TextView tventeredtotqtynew;
        private EditText etPieceQty,etCaseQty;


        public void updatePosition(int position,String tvFlag,EditText etCaseQty,EditText etPieceQty,TextView tventeredtotqtynew) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            //this.tvTotal = tvTotal;
            this.tventeredtotqtynew = tventeredtotqtynew;
            this.etCaseQty = etCaseQty;
            this.etPieceQty = etPieceQty;


        }

        @Override
        public void afterTextChanged(Editable s) {
            try {

                if (isEditing) {
                    strText = s.toString().trim();
                    int totUnit = 0;
                    //(Integer.parseInt(promotionReview.get(position).getCaseVanStock()) * Integer.parseInt(item_list.get(position).getUpc())) +
                    //Integer.parseInt(promotionReview.get(position).getPieceVanStock());


                    if (tvFlag.equals("case")) {
                        int orderedQty = 0;
                        promotionReview.get(position).setAssCaseQty(strText);
                        if (promotionReview.get(position).getAssCaseQty().equals("")) {
                            promotionReview.get(position).setAssCaseQty("0");
                            listener.PlusPressed(position);

                            allocateBatchForTyping(promotionReview.get(position));

                        } else if (Integer.parseInt(promotionReview.get(position).getAssCaseQty()) > 0) {

                            listener.PlusPressed(position);
                            allocateBatchForTyping(promotionReview.get(position));
                        } else {
                            listener.PlusPressed(position);
                            allocateBatchForTyping(promotionReview.get(position));
                        }
                    } else {
                        promotionReview.get(position).setAssPieceQty(strText);

                        if (promotionReview.get(position).getAssPieceQty().equals("")) {
                            promotionReview.get(position).setAssPieceQty("0");
                            listener.PlusPressed(position);
                            allocateBatchForTyping(promotionReview.get(position));

                        } else if (Integer.parseInt(promotionReview.get(position).getAssCaseQty()) > 0) {
                            listener.PlusPressed(position);
                            allocateBatchForTyping(promotionReview.get(position));
                        } else {
                            listener.PlusPressed(position);
                            allocateBatchForTyping(promotionReview.get(position));
                        }

                    }
                }
                int Qty = 0;
                try {
                    Qty = ((Integer.parseInt(promotionReview.get(position).getHigherUpc()) * Integer.parseInt(promotionReview.get(position).getAssCaseQty())) + (Integer.parseInt(promotionReview.get(position).getLowerUpc()) * Integer.parseInt(promotionReview.get(position).getAssPieceQty())));
                } catch (Exception ex) {
                }

                tventeredtotqtynew.setText(String.valueOf(Qty) + "");
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
            }
//
            /*
            Double total = (Double.parseDouble(promotionReview.get(position).getCaseQty()) * Double.parseDouble(promotionReview.get(position).getCasePrice())) +
                    (Double.parseDouble(promotionReview.get(position).getPieceQty()) * Double.parseDouble(promotionReview.get(position).getPiecePrice()));
            promotionReview.get(position).setLineTotal(String.valueOf(total));
            tvTotal.setText(String.format("%.2f",total));
            int orderedQty = ((Integer.parseInt(promotionReview.get(position).getUpc()) * Integer.parseInt(promotionReview.get(position).getCaseQty())) + Integer.parseInt(item_list.get(position).getPieceQty()));
            promotionReview.get(position).setOdd_TotalQty(String.valueOf(orderedQty));

             */

        }
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {

        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
//
        }

        private  Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
                    isEditing = false;
                }
            }
        };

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
}