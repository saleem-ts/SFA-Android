package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice;

import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.PromotionListAssignment;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.DeliveryBatch.DeliveryBatchActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.deliveryserial.DeliverySerialActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustDeliveryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialSalesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.model.RouteItemsSelUOMDataModel;

import java.util.ArrayList;
import java.util.Locale;

public class SalesDeliveryAdapter extends RecyclerView.Adapter<SalesDeliveryAdapter.ViewHolderItem> implements  CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<SalesDetailDataModel> item_list;
    String isPage,isApproved;
    SalesListener listener;
    PromotionListAssignment promoassignmentListener;
    Boolean isEditing = false;
    LanguageManager languageManager;
    boolean higher = false, lower = false;
    ProgressBar progressBar;
    public SalesDeliveryAdapter(Context cContext, ArrayList<SalesDetailDataModel> item_list, String isPage,String isApproved) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.isPage = isPage;
        this.isApproved = isApproved;
        this.listener = (SalesListener) cContext;

        languageManager = new LanguageManager(cContext);
        PriceChangeTempTableAdapter.init(cContext);
        RouteItemsSelUOMTableAdapter.init(cContext);
        SalesBatchTableAdapter.init(cContext);
        TempSerialAdjustDeliveryTableAdapter.init(cContext);
        StockBatchTableAdapter.init(cContext);
        progressBar = new ProgressBar(cContext);
    }

    public SalesDeliveryAdapter.ViewHolderItem onCreateViewHolder( ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.sales_delivery_adapter, parent, false);
        return new SalesDeliveryAdapter.ViewHolderItem(view, new CustomTextWatcher(), cContext);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @SuppressLint("ResourceAsColor")
    public void onBindViewHolder(SalesDeliveryAdapter.ViewHolderItem holder, int position) {

        try {
            SalesDetailDataModel model = item_list.get(position);

            holder.itmCode.setText(model.getItm_code());

            if (isPage.equals("orderDelivery")) {
                holder.tvOrdHUom.setVisibility(View.VISIBLE);
                holder.tvOrdLUom.setVisibility(View.VISIBLE);
                holder.tvOrdHQty.setVisibility(View.VISIBLE);
                holder.tvOrdLQty.setVisibility(View.VISIBLE);
//                holder.liHighUomSpinner.setVisibility(View.GONE);
//                holder.liLowUomSpinner.setVisibility(View.GONE);
            } else {
                holder.tvOrdHUom.setVisibility(View.GONE);
                holder.tvOrdLUom.setVisibility(View.GONE);
                holder.tvOrdHQty.setVisibility(View.GONE);
                holder.tvOrdLQty.setVisibility(View.GONE);
//                holder.liHighUomSpinner.setVisibility(View.VISIBLE);
//                holder.liLowUomSpinner.setVisibility(View.VISIBLE);
            }
            if (model.getSpec().equals("Y")) {
                holder.tvBatch.setVisibility(View.VISIBLE);
                holder.tvBatch.setText(R.string.batch);
                holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
            } else if (model.getSpec().equals("S")) {
                holder.tvBatch.setVisibility(View.VISIBLE);
                holder.tvBatch.setText(R.string.serial);
                holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
            } else {
                holder.tvBatch.setVisibility(View.GONE);
            }

            if (model.getIs_mus_sell_item().equals("Y")) {
                holder.tvMustSellStatus.setVisibility(View.VISIBLE);
            } else {
                holder.tvMustSellStatus.setVisibility(View.GONE);
            }
            if (model.getIs_promotion().equals("N")) {
                holder.tvPromoStatus.setVisibility(View.GONE);
            } else {
                holder.tvPromoStatus.setVisibility(View.VISIBLE);
            }

            holder.itemName.setText(model.getItm_name());

//        holder.csdelivery.setText(model.getCsdelive());
//        holder.pcdelivery.setText(model.getPcdelive());
            holder.tvOrdHQty.setText(model.getCsdelive());
            holder.tvOrdLQty.setText(model.getPcdelive());
            holder.tvrsn_id.setText(model.getApprovalReasonId());

            holder.tvOrdHUom.setText(RouteItemsSelUOMTableAdapter.getUomName(model.getCld_itm_id(), model.getSelectedHigherUom()));

            holder.tvOrdLUom.setText(RouteItemsSelUOMTableAdapter.getUomName(model.getCld_itm_id(), model.getSelectedLowerUom()));


//            if (Integer.parseInt(model.getCaseQty()) > 0 || Integer.parseInt(model.getPieceQty()) > 0) {
            holder.etCaseQty.setText(model.getCaseQty());
            holder.etPieceQty.setText(model.getPieceQty());

            holder.tvOrdHUom.setText(RouteItemsSelUOMTableAdapter.getUomName(model.getCld_itm_id(), model.getSelectedHigherUom()));
            holder.tvOrdLUom.setText(RouteItemsSelUOMTableAdapter.getUomName(model.getCld_itm_id(), model.getSelectedLowerUom()));


            if (model.getCaseQty().equals("0")) {
                holder.etCaseQty.setText("");
                //holder.csdelivery.setText("");
                //holder.tvOrdHQty.setText("");
            }
            if (model.getPieceQty().equals("0")) {
                holder.etPieceQty.setText("");
                //holder.pcdelivery.setText("");
                // holder.tvOrdLQty.setText("");
            }
//            }

            holder.tvCsVanStock.setText(model.getCaseVanStock());
            holder.tvPcVanStock.setText(model.getPieceVanStock());


            if (languageManager.getLang().equals("en"))
                holder.totPc.setText(model.getTotalpcs() + " " + RouteItemsSelUOMTableAdapter.getMinUom(model.getCld_itm_id()) + ")");
            else
                holder.totPc.setText(model.getTotalpcs() + " " + RouteItemsSelUOMTableAdapter.getMinUomAR(model.getCld_itm_id()) + ")");

            holder.tvStockHuomname.setText(model.getHuomname());
            holder.tvStockLuomname.setText(model.getLuomname());

            //A holder.casePrice.setText(model.getCasePrice());
            holder.casePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getCasePrice())));

            //A  holder.piecePrice.setText(model.getPiecePrice());
            holder.piecePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getPiecePrice())));


            if (!holder.etCaseQty.isFocused()) {

                holder.etCaseQty.removeTextChangedListener(holder.textWatcher);
            }
            holder.etCaseQty.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {

                    // holder.etCaseQty.getText().clear();
                }
            });
            if (!holder.etPieceQty.isFocused()) {
                holder.etPieceQty.removeTextChangedListener(holder.textWatcher);
            }
            holder.etPieceQty.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    //holder.etPieceQty.getText().clear();
                }
            });
            holder.etCaseQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {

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
                        holder.etPieceQty.addTextChangedListener(holder.textWatcher);

                        isEditing = true;
                    } else {
                        holder.etPieceQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                    }
                }
            });

            Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                    (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));  //- Double.parseDouble(model.getDiscount_od())
            holder.tvTranstype.setText(model.getTrans_type());
            if (model.getTrans_type().equals("FG")) {
                total = 0.00;
                model.setLineTotal("0.00");
            } else
                model.setLineTotal(String.valueOf(total));
            holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
            if (model.getWeighingItem().equals("Y")) {
                double orderedQty2 = 0.0;
                try {
                    orderedQty2 = ((Double.parseDouble(model.getHigherUpc()) * Double.parseDouble(model.getCaseQty())) + (Double.parseDouble(model.getLowerUpc()) * Double.parseDouble(model.getPieceQty())));
                } catch (Exception ex) {
                }
                model.setOdd_TotalQty(String.valueOf(orderedQty2));
                model.setEnteredQtypcs(String.valueOf(orderedQty2));

//                holder.rl_detail_section.setBackgroundColor(Color.parseColor("#f4f4f4"));
                if (isPage.equals("orderDelivery")) {
                    if (orderedQty2 > Double.parseDouble(model.getTotalpcs())) {
                        holder.etCaseQty.setText("0");
                        holder.etPieceQty.setText("0");
                        model.setCaseQty("0");
                        model.setPieceQty("0");
                        model.setOdd_TotalQty("0");
                        model.setEnteredQtypcs("0");
                        orderedQty2 = 0;
                        holder.rl_detail_section.setBackgroundColor(Color.parseColor("#ead0d0"));
                    }
//
                    else if (normalizeNumber(model.getCaseQty()).equals("0")
                            && normalizeNumber(model.getPieceQty()).equals("0")) {

                        holder.rl_detail_section.setBackgroundColor(Color.parseColor("#ffffff"));

                    } else if (normalizeNumber(model.getCaseQty())
                            .equals(normalizeNumber(model.getCsdelive()))
                            && normalizeNumber(model.getPieceQty())
                            .equals(normalizeNumber(model.getPcdelive()))) {

                        holder.rl_detail_section.setBackgroundColor(Color.parseColor("#d6f0d3"));

                    } else {
                        holder.rl_detail_section.setBackgroundColor(Color.parseColor("#F4F5DB"));
                    }


                    if (model.getPartialDeliveryApprovalStatus().equals("R")) {
                        if (model.getSpec().equals("N")) {
                            holder.etCaseQty.setText(model.getCaseQty());
                            holder.etPieceQty.setText(model.getPieceQty());
                            double ActualorderedQty = 0.0;
                            try {
                                ActualorderedQty = ((Double.parseDouble(model.getHigherUpc()) * Double.parseDouble(model.getCaseQty())) + (Double.parseDouble(model.getLowerUpc()) * Double.parseDouble(model.getPieceQty())));
                            } catch (Exception ex) {
                            }


                            if (ActualorderedQty > Double.parseDouble(model.getTotalpcs())) {
                                holder.etCaseQty.setText("0");
                                holder.etPieceQty.setText("0");
                                model.setCaseQty("0");
                                model.setPieceQty("0");
                                model.setOdd_TotalQty("0");
                                model.setEnteredQtypcs("0");
                                ActualorderedQty = 0;
                                holder.rl_detail_section.setBackgroundColor(Color.parseColor("#ead0d0"));
                            } else if (ActualorderedQty == Double.parseDouble(model.getTotalpcs())) {
                                holder.rl_detail_section.setBackgroundColor(Color.parseColor("#ead0d0"));
                                holder.etCaseQty.setText(model.getCsdelive());
                                holder.etPieceQty.setText(model.getPcdelive());
                                model.setCaseQty(model.getCsdelive());
                                model.setPieceQty(model.getPcdelive());
                                model.setOdd_TotalQty(String.valueOf(ActualorderedQty));
                                model.setEnteredQtypcs(String.valueOf(ActualorderedQty));
                                ActualorderedQty = 0;


                            } else {
                                holder.rl_detail_section.setBackgroundColor(Color.parseColor("#ffffff"));
                                holder.etCaseQty.setText(model.getCsdelive());
                                holder.etPieceQty.setText(model.getPcdelive());
                                model.setCaseQty(model.getCsdelive());
                                model.setPieceQty(model.getPcdelive());
                                model.setOdd_TotalQty(String.valueOf(ActualorderedQty));
                                model.setEnteredQtypcs(String.valueOf(ActualorderedQty));
                                ActualorderedQty = 0;

                            }

                        }


                    }


                }
                holder.totEnteredPc.setText(String.valueOf(orderedQty2) + " / ");
            } else {
                int orderedQty2 = 0;
                try {
                    orderedQty2 = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                } catch (Exception ex) {
                }
                model.setOdd_TotalQty(String.valueOf(orderedQty2));
                model.setEnteredQtypcs(String.valueOf(orderedQty2));

//                holder.rl_detail_section.setBackgroundColor(Color.parseColor("#f4f4f4"));
                if (isPage.equals("orderDelivery")) {
                    if (orderedQty2 > Integer.parseInt(model.getTotalpcs())) {
                        holder.etCaseQty.setText("0");
                        holder.etPieceQty.setText("0");
                        model.setCaseQty("0");
                        model.setPieceQty("0");
                        model.setOdd_TotalQty("0");
                        model.setEnteredQtypcs("0");
                        //model.setTotalpcs("0");
                        orderedQty2 = 0;
                        holder.rl_detail_section.setBackgroundColor(Color.parseColor("#ead0d0"));
                    }
//
                    else if (normalizeNumber(model.getCaseQty()).equals("0")
                            && normalizeNumber(model.getPieceQty()).equals("0")) {

                        holder.rl_detail_section.setBackgroundColor(Color.parseColor("#ffffff"));

                    } else if (normalizeNumber(model.getCaseQty())
                            .equals(normalizeNumber(model.getCsdelive()))
                            && normalizeNumber(model.getPieceQty())
                            .equals(normalizeNumber(model.getPcdelive()))) {

                        holder.rl_detail_section.setBackgroundColor(Color.parseColor("#d6f0d3"));

                    } else {
                        holder.rl_detail_section.setBackgroundColor(Color.parseColor("#F4F5DB"));
                    }


                    if (model.getPartialDeliveryApprovalStatus().equals("R")) {
                        if (model.getSpec().equals("N")) {
                            holder.etCaseQty.setText(model.getCaseQty());
                            holder.etPieceQty.setText(model.getPieceQty());
                            int ActualorderedQty = 0;
                            try {
                                ActualorderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCsdelive())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPcdelive())));
                            } catch (Exception ex) {
                            }


                            if (ActualorderedQty > Integer.parseInt(model.getTotalpcs())) {
                                holder.etCaseQty.setText("0");
                                holder.etPieceQty.setText("0");
                                model.setCaseQty("0");
                                model.setPieceQty("0");
                                model.setOdd_TotalQty("0");
                                model.setEnteredQtypcs("0");
                                //model.setTotalpcs("0");
                                ActualorderedQty = 0;
                                holder.rl_detail_section.setBackgroundColor(Color.parseColor("#ead0d0"));
                            } else if (ActualorderedQty == Integer.parseInt(model.getTotalpcs())) {
                                holder.rl_detail_section.setBackgroundColor(Color.parseColor("#ead0d0"));
                                holder.etCaseQty.setText(model.getCsdelive());
                                holder.etPieceQty.setText(model.getPcdelive());
                                model.setCaseQty(model.getCsdelive());
                                model.setPieceQty(model.getPcdelive());
                                model.setOdd_TotalQty(String.valueOf(ActualorderedQty));
                                model.setEnteredQtypcs(String.valueOf(ActualorderedQty));
                                ActualorderedQty = 0;


                            } else {
                                holder.rl_detail_section.setBackgroundColor(Color.parseColor("#ffffff"));
                                holder.etCaseQty.setText(model.getCsdelive());
                                holder.etPieceQty.setText(model.getPcdelive());
                                model.setCaseQty(model.getCsdelive());
                                model.setPieceQty(model.getPcdelive());
                                model.setOdd_TotalQty(String.valueOf(ActualorderedQty));
                                model.setEnteredQtypcs(String.valueOf(ActualorderedQty));
                                ActualorderedQty = 0;

                            }


                        }


                    }


                }

                holder.totEnteredPc.setText(String.valueOf(orderedQty2) + " / ");
            }


            listener.PlusPressed(position);

            holder.rlItemDetailpromotion.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {


                    // promoassignmentListener.callPopupPromotion(position);
                    if (isApproved.equals("approved")) {
                       // if (languageManager.getLang().equals("en")) {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.ApprovalCompletd),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
//                        } else {
//                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.ApprovalCompletd),
//                                    "", cContext.getResources().getString(R.string.ok), "", "");
//                        }
                    } else {
                        if (model.getSpec().equals("Y")) {
                            String ActualorderedQuantity;
                            if (model.getWeighingItem().equals("Y")) {
                                double ActualorderedQty = ((Double.parseDouble(model.getHigherUpc()) * Double.parseDouble(model.getCaseQty())) + (Double.parseDouble(model.getLowerUpc()) * Double.parseDouble(model.getPieceQty())));
                                ActualorderedQuantity = String.valueOf(ActualorderedQty);
                            } else {
                                int ActualorderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCsdelive())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPcdelive())));
                                ActualorderedQuantity = String.valueOf(ActualorderedQty);

                            }
                            if (model.getPartialDeliveryApprovalStatus().equals("") || model.getPartialDeliveryApprovalStatus().equals("0") || model.getPartialDeliveryApprovalStatus().equals("R")) {
                                Intent intent = new Intent(cContext, DeliveryBatchActivity.class);
                                intent.putExtra("ItemId", model.getCld_itm_id());
                                intent.putExtra("ItemCode", model.getItm_code());
                                intent.putExtra("ItemName", model.getItm_name());
                                intent.putExtra("ItemDesc", "");
                                intent.putExtra("Type", model.getSpec());
                                intent.putExtra("Index", String.valueOf(model.getIndex()));
                                intent.putExtra("dspId", "");
                                intent.putExtra("weighingItem", "");
                                intent.putExtra("OrdHQTY", model.getCsdelive());
                                intent.putExtra("OrdLQTY", model.getPcdelive());
                                intent.putExtra("sysHuomName", RouteItemsSelUOMTableAdapter.getUomName(model.getCld_itm_id(), model.getSelectedHigherUom()));
                                intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                                intent.putExtra("sysHQty", model.getCaseQty());
                                intent.putExtra("sysLuom", RouteItemsSelUOMTableAdapter.getUomName(model.getCld_itm_id(), model.getSelectedLowerUom()));
                                intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                                intent.putExtra("sysLQty", model.getPieceQty());
                                intent.putExtra("totalPiece", model.getTotalpcs());
                                intent.putExtra("lowerUpc", model.getLowerUpc());
                                intent.putExtra("higherUpc", model.getHigherUpc());
                                intent.putExtra("ActualorderedQty", ActualorderedQuantity);
                                intent.putExtra("calType", model.getTrans_type());

                                intent.putExtra("isPage", isPage);
                                intent.putExtra("ApprovalStatus", "");
                                intent.putExtra("PDApprovalStatus", model.getPartialDeliveryApprovalStatus());
                                intent.putExtra("lineNumber", "");
                                intent.putExtra("reasonId", model.getApprovalReasonId());
                                intent.putExtra("Trans_type", model.getTrans_type());
                                intent.putExtra("weighing_item", model.getWeighingItem());
                                intent.putExtra("is_DelPromo", "N");

                                //intent.putExtra("status",model.getStatus());
                                ((SalesDeliveryActivity) cContext).startActivityForResult(intent, 1);

                            }
                        } else if (model.getSpec().equals("S")) {
                            String ActualorderedQuantity;
                            if (model.getWeighingItem().equals("Y")) {
                                double ActualorderedQty = ((Double.parseDouble(model.getHigherUpc()) * Double.parseDouble(model.getCaseQty())) + (Double.parseDouble(model.getLowerUpc()) * Double.parseDouble(model.getPieceQty())));
                                ActualorderedQuantity = String.valueOf(ActualorderedQty);

                            } else {
                                int ActualorderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCsdelive())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPcdelive())));
                                ActualorderedQuantity = String.valueOf(ActualorderedQty);

                            }
                            if (model.getPartialDeliveryApprovalStatus().equals("") || model.getPartialDeliveryApprovalStatus().equals("0") || model.getPartialDeliveryApprovalStatus().equals("R")) {


                                if (!progressBar.isShowing()) {
                                    progressBar.setCancelable(false);
                                    progressBar.show();
                                }
                                new Handler().postDelayed(() -> {
                                    try {

                                        TempSerialAdjustDeliveryTableAdapter.deleteDetail();
                                        if (!(SalesBatchTableAdapter.getCountDelivery(model.getCld_itm_id(), "SL", model.getTrans_type()) > 0)) {
                                            ArrayList<BatchArrayList> list = StockBatchTableAdapter.getAllSerialDataAllForSerialSales(model.getCld_itm_id(), "S");
                                            SalesBatchTableAdapter.insertAllSerialData(list, model.getTrans_type());
                                        }
                                        ArrayList<BatchArrayList> model1 = SalesBatchTableAdapter.getAllBatchDataNewcheckedData(model.getCld_itm_id(), "S", "SL");

                                        Intent intent = new Intent(cContext, DeliverySerialActivity.class);
                                        intent.putExtra("ItemId", model.getCld_itm_id());
                                        intent.putExtra("ItemCode", model.getItm_code());
                                        intent.putExtra("ItemName", model.getItm_name());
                                        intent.putExtra("ItemDesc", "");
                                        intent.putExtra("Type", model.getSpec());
                                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                                        intent.putExtra("dspId", "");
                                        intent.putExtra("weighingItem", "");
                                        intent.putExtra("OrdHQTY", model.getCsdelive());
                                        intent.putExtra("OrdLQTY", model.getPcdelive());
                                        intent.putExtra("sysHuomName", RouteItemsSelUOMTableAdapter.getUomName(model.getCld_itm_id(), model.getSelectedHigherUom()));
                                        intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                                        intent.putExtra("sysHQty", model.getCaseQty());
                                        intent.putExtra("sysLuom", RouteItemsSelUOMTableAdapter.getUomName(model.getCld_itm_id(), model.getSelectedLowerUom()));
                                        intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                                        intent.putExtra("sysLQty", model.getPieceQty());
                                        intent.putExtra("totalPiece", model.getTotalpcs());
                                        intent.putExtra("lowerUpc", model.getLowerUpc());
                                        intent.putExtra("higherUpc", model.getHigherUpc());
                                        intent.putExtra("calType", model.getTrans_type());
                                        intent.putExtra("isPage", isPage);
                                        intent.putExtra("ApprovalStatus", "");
                                        intent.putExtra("PDApprovalStatus", model.getPartialDeliveryApprovalStatus());
                                        intent.putExtra("lineNumber", "");
                                        intent.putExtra("reasonId", model.getApprovalReasonId());
                                        intent.putExtra("ActualorderedQty", ActualorderedQuantity);
                                        intent.putExtra("Trans_type", model.getTrans_type());

                                        //intent.putExtra("status",model.getStatus());
                                        ((SalesDeliveryActivity) cContext).startActivityForResult(intent, 1);


                                    } finally {
                                        // Hide ProgressBar after execution
                                        if (progressBar != null && progressBar.isShowing()) {
                                            progressBar.dismiss();
                                        }
                                    }
                                    if (progressBar != null && progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                }, 500);
                            }
                        } else {
                            listener.ApprovalData(position);
                        }
                    }
                }
            });

            holder.rlItemLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (!LoginSharedPref.getRouteType().equals("DL")) {
                        listener.callPopup(position);
                    }
                }
            });
            if (model.getPartialDeliveryApprovalStatus() == null || !model.getPartialDeliveryApprovalStatus().equals("")) {
                if (model.getPartialDeliveryApprovalStatus().equals("A")) {
//                if(Integer.parseInt(model.getTotalpcs())>0) {
                    if ((!model.getWeighingItem().equals("Y") && Integer.parseInt(model.getTotalpcs()) > 0) || (model.getWeighingItem().equals("Y") && Double.parseDouble(model.getTotalpcs()) > 0)) {
                        holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                        holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.partial_delivery_approved));
                        holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
                    } else {
                        holder.tvApprovalStatus.setVisibility(View.GONE);
                    }

                } else if (model.getPartialDeliveryApprovalStatus().equals("R")) {
//                if(Integer.parseInt(model.getTotalpcs())>0) {
                    if ((!model.getWeighingItem().equals("Y") && Integer.parseInt(model.getTotalpcs()) > 0) || (model.getWeighingItem().equals("Y") && Double.parseDouble(model.getTotalpcs()) > 0)) {
                        holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                        holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.partial_delivery_rejected));
                        holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
                    } else {
                        holder.tvApprovalStatus.setVisibility(View.GONE);
                    }
                } else {
                    holder.tvApprovalStatus.setVisibility(View.GONE);
                }
            } else {
                holder.tvApprovalStatus.setVisibility(View.GONE);
            }
//        if(Integer.parseInt(model.getTotalpcs())==0)
//        if((!model.getWeighingItem().equals("Y")&&Integer.parseInt(model.getTotalpcs())==0)||(model.getWeighingItem().equals("Y")&&Double.parseDouble(model.getTotalpcs())==0))
//        {
//            holder.rl_detail_section.setBackgroundColor(Color.parseColor("#ead0d0"));
//        }
            if (isApproved.equals("approved")) {
//            holder.spHigherUom.setEnabled(false);
//            holder.spLowerUom.setEnabled(false);
                holder.etCaseQty.setEnabled(false);
                holder.etPieceQty.setEnabled(false);
//            holder.pcMinusIV.setEnabled(false);
//            holder.pcMinusIV.setAlpha(0.5f);
//            holder.pcPlusIv.setEnabled(false);
//            holder.pcPlusIv.setAlpha(0.5f);
//            holder.csMinusIv.setEnabled(false);
//            holder.csMinusIv.setAlpha(0.5f);
//            holder.csPlusIv.setEnabled(false);
//            holder.csPlusIv.setAlpha(0.5f);
                //holder.rlItemLayout.setEnabled(false);
            } else {
//            holder.spHigherUom.setEnabled(true);
//            holder.spLowerUom.setEnabled(true);
                holder.etCaseQty.setEnabled(true);
                holder.etPieceQty.setEnabled(true);
//            holder.pcMinusIV.setEnabled(true);
//            holder.pcMinusIV.setAlpha(1.0f);
//            holder.pcPlusIv.setEnabled(true);
//            holder.pcPlusIv.setAlpha(1.0f);
//            holder.csMinusIv.setEnabled(true);
//            holder.csMinusIv.setAlpha(1.0f);
//            holder.csPlusIv.setEnabled(true);
//            holder.csPlusIv.setAlpha(1.0f);
                // holder.rlItemLayout.setEnabled(true);

            }
            updatePriceChangeStatus(holder, model);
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
        TextView tvPromoStatus,itemName,casePrice,piecePrice,tvUpc,tvLineTotal,tvVat,tvCsVanStock,tvPcVanStock, tvVanStk, tvBracts1, tvBracts2;
        TextView etCaseQty,etPieceQty;
        ImageView csPlusIv, csMinusIv,pcPlusIv,pcMinusIV;
        public CustomTextWatcher textWatcher;
        TextView tvrsn_id,csVal,pcVal,totPc,totEnteredPc,itmCode,tvStockHuomname,tvStockLuomname;
        TextView tvAedVal,tvMustSellStatus;
        RelativeLayout rl_detail_section,rlItemLayout,rlItemDetailpromotion,rlParent;

        TextView tvApprovalStatus,tvApprovalStatusPrice,tvOrdHUom,tvOrdLUom,tvOrdHQty,tvOrdLQty,tvBatch,tvTranstype;
        LinearLayout liHighUomSpinner,liLowUomSpinner;

        SpinnerAdapterUOM spHigherUomAdapter;
        SpinnerAdapterUOM spLowerUomAdapter;

        Spinner spHigherUom, spLowerUom;
        LinearLayout llLowerUomView;
        LinearLayout liCsPlusIv,liCsMinusIv,liPcPlusIv,liPcMinusIV;
        private ArrayList<SpinnerDataModelUOM> spHigherUomList = new ArrayList<>();
        private ArrayList<SpinnerDataModelUOM> spLowerUomList = new ArrayList<>();

        EditText csdelivery,pcdelivery;
        Spinner spCs, spPc;

        public ViewHolderItem(View itemView, CustomTextWatcher watcher, Context context) {



                super(itemView);

                itemName = itemView.findViewById(R.id.tv_item_name_sales_adapter);
                casePrice = itemView.findViewById(R.id.tv_cs_price_sales_adapter);
                piecePrice = itemView.findViewById(R.id.tv_pc_price_sales_adapter);
                etCaseQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter);
                etPieceQty = itemView.findViewById(R.id.et_pc_adj_qty_sales_adapter);

                tvUpc = itemView.findViewById(R.id.tv_upc_count_sales_adapter);
                tvVat = itemView.findViewById(R.id.tv_vat_val_sales_adapter);
                tvLineTotal = itemView.findViewById(R.id.tv_aed_val_sales_adapter);
                tvTranstype = itemView.findViewById(R.id.tv_trans_type_sales_adapter);
                tvCsVanStock = itemView.findViewById(R.id.tv_van_stk_val_sales_adapter);
                tvPcVanStock = itemView.findViewById(R.id.tv_pc_val_sales_adapter);
                tvApprovalStatus = itemView.findViewById(R.id.tv_approval_status);
                tvApprovalStatusPrice = itemView.findViewById(R.id.tv_approval_statusPrice);
            tvrsn_id = itemView.findViewById(R.id.tv_pd_rsn_id);
            tvBatch = itemView.findViewById(R.id.tv_batch_loadin_details_adapter);

                tvStockHuomname = itemView.findViewById(R.id.tv_van_stk);
                tvStockLuomname = itemView.findViewById(R.id.tv_pc);
                //spCs = itemView.findViewById(R.id.sp_cs_sales_adapter);
                //spPc = itemView.findViewById(R.id.tv_pc_price_sales_adapter);
                csVal = itemView.findViewById(R.id.tv_van_stk_val_sales_adapter);
                pcVal = itemView.findViewById(R.id.tv_pc_val_sales_adapter);
                totPc = itemView.findViewById(R.id.tv_tot_sales_adapter);
                totEnteredPc = itemView.findViewById(R.id.tv_tot_eneter_qty_pcs);
                itmCode = itemView.findViewById(R.id.tv_item_code_sales_adapter);
                rlItemLayout = itemView.findViewById(R.id.rl_item);
                rlItemDetailpromotion = itemView.findViewById(R.id.rl_cs_pc);
            rl_detail_section = itemView.findViewById(R.id.cl_layout_sales_adapter);

                tvBracts1 = itemView.findViewById(R.id.tv_tot_open);
                tvBracts2 = itemView.findViewById(R.id.tv_tot_close);
                tvMustSellStatus = itemView.findViewById(R.id.tv_must_sell_status);
            tvPromoStatus = itemView.findViewById(R.id.tv_promo_status);
                tvAedVal = itemView.findViewById(R.id.tv_aed_val_sales_adapter);


                tvOrdHUom = itemView.findViewById(R.id.tv_high_uom_sales_adapter);
                tvOrdLUom = itemView.findViewById(R.id.tv_low_uom_sales_adapter);
                tvOrdHQty = itemView.findViewById(R.id.tv_high_ord_qty_sales_adapter);
                tvOrdLQty = itemView.findViewById(R.id.tv_low_ord_qty_sales_adapter);

                etCaseQty.setSelectAllOnFocus(true);
                etPieceQty.setSelectAllOnFocus(true);

                tvVanStk = itemView.findViewById(R.id.tv_van_stk_label);
//            csdelivery = itemView.findViewById(R.id.et_cs_qty_delivery);
//            pcdelivery = itemView.findViewById(R.id.et_pc_qty_delivery);
            rlParent = itemView.findViewById(R.id.rl_item_list_sales_adapter);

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


//                spHigherUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//                    @Override
//                    public void onItemSelected(AdapterView<?> parent, View view, int spPosition, long id) {
//                        if (higher) {
//                            higher = false;
//                            item_list.get(getAbsoluteAdapterPosition()).setSelectedHigherUom(spHigherUomList.get(spPosition).getUomID());
//                            item_list.get(getAbsoluteAdapterPosition()).setCaseQty("0");
//                            item_list.get(getAbsoluteAdapterPosition()).setSelectedLowerUom("0");
//                            item_list.get(getAbsoluteAdapterPosition()).setPieceQty("0");
//                            spHigherUom.clearFocus();
//                            notifyItemChanged(getAbsoluteAdapterPosition());
//
//
//                        }
//
//                    }
//
//                    @Override
//                    public void onNothingSelected(AdapterView<?> parent) {
//
//                    }
//                });
//                spLowerUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//                    @Override
//                    public void onItemSelected(AdapterView<?> parent, View view, int spPosition, long id) {
//                        if (lower) {
//                            lower = false;
//                            item_list.get(getAbsoluteAdapterPosition()).setSelectedLowerUom(spLowerUomList.get(spPosition).getUomID());
//                            item_list.get(getAbsoluteAdapterPosition()).setPieceQty("0");
//                            spLowerUom.clearFocus();
//                            notifyItemChanged(getAbsoluteAdapterPosition());
//
//                        }
//                    }
//
//                    @Override
//                    public void onNothingSelected(AdapterView<?> parent) {
//
//                    }
//                });
//                spHigherUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
//                    @Override
//                    public void onFocusChange(View v, boolean hasFocus) {
//                        if (hasFocus) {
//                            higher = true;
//                            spHigherUom.performClick();
//                        } else {
//                            higher = false;
//                        }
//                    }
//                });
//                spLowerUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
//                    @Override
//                    public void onFocusChange(View v, boolean hasFocus) {
//                        if (hasFocus) {
//                            lower = true;
//                            spLowerUom.performClick();
//                        } else {
//                            lower = false;
//                        }
//                    }
//                });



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
        private TextView tvTotal,tvTotalEnteredQtypcs;
        private EditText etPieceQty,etCaseQty;
        private EditText csDelivery,pcDelivery;


        public void updatePosition(int position,String tvFlag, int listPosition,TextView tvTotal,EditText etCaseQty,EditText etPieceQty,TextView tvTotEnetereQtypcs,EditText csdel,EditText pcdel) {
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
        public void afterTextChanged(Editable s) {
            try {
                if (isEditing) {
                    strText = s.toString().trim();
                    if (tvFlag.equals("case")) {
                        if (item_list.get(position).getWeighingItem().equals("Y")) {
                            item_list.get(position).setCaseQty(strText);
                            if (item_list.get(position).getCaseQty().equals("")) {
                                item_list.get(position).setCaseQty("0");
                                listener.PlusPressed(position);
                            } else if (Double.parseDouble(item_list.get(position).getPieceQty()) > 0) {
                                double pieceVal = Double.parseDouble(item_list.get(position).getPieceQty());
                                double caseValVs = Double.parseDouble(item_list.get(position).getTotalpcs()) - pieceVal * (Double.parseDouble(item_list.get(position).getLowerUpc()));
                                if (((Double.parseDouble(String.valueOf(item_list.get(position).getCaseQty())) * Double.parseDouble(item_list.get(position).getHigherUpc())) <= caseValVs)) {
                                    if (isPage.equals("orderDelivery") && Double.parseDouble(item_list.get(position).getCaseQty()) > Double.parseDouble(item_list.get(position).getCsdelive())) {
                                        etCaseQty.setText(item_list.get(position).getCsdelive().toString());
                                        item_list.get(position).setCaseQty(item_list.get(position).getCsdelive().toString());
                                        etCaseQty.setSelection(etCaseQty.getText().length());

                                        listener.PlusPressed(position);
                                    } else {
                                        listener.PlusPressed(position);
                                    }
                                } else {
                                    showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                            cContext.getResources().getString(R.string.ok), "", "", "");
                                    //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                    etCaseQty.setText("");
                                    item_list.get(position).setCaseQty("0");
                                    etCaseQty.setSelection(etCaseQty.getText().length());

                                    listener.PlusPressed(position);
                                }


                            } else if (((Double.parseDouble(String.valueOf(item_list.get(position).getCaseQty())) * Double.parseDouble(item_list.get(position).getHigherUpc())) <= Double.parseDouble(item_list.get(position).getTotalpcs()))) {
                                if (isPage.equals("orderDelivery") && Double.parseDouble(item_list.get(position).getCaseQty()) > Double.parseDouble(item_list.get(position).getCsdelive().toString())) {
                                    etCaseQty.setText(item_list.get(position).getCsdelive().toString());
                                    item_list.get(position).setCaseQty(item_list.get(position).getCsdelive().toString());
                                    etCaseQty.setSelection(etCaseQty.getText().length());

                                    listener.PlusPressed(position);
                                } else {
                                    listener.PlusPressed(position);
                                }
                            } else if (((Double.parseDouble(String.valueOf(item_list.get(position).getCaseQty())) * Double.parseDouble(item_list.get(position).getHigherUpc())) > Double.parseDouble(item_list.get(position).getTotalpcs()))) {
                                showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                        cContext.getResources().getString(R.string.ok), "", "", "");
                                //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                item_list.get(position).setCaseQty("0");
                                etCaseQty.setText("");
                                etCaseQty.setSelection(etCaseQty.getText().length());
                                listener.PlusPressed(position);
                            } else {
                                if (isPage.equals("orderDelivery") && Double.parseDouble(item_list.get(position).getCaseQty()) > Double.parseDouble(item_list.get(position).getCsdelive().toString())) {
                                    etCaseQty.setText(item_list.get(position).getCsdelive().toString());
                                    item_list.get(position).setCaseQty(item_list.get(position).getCsdelive().toString());
                                    etCaseQty.setSelection(etCaseQty.getText().length());

                                    listener.PlusPressed(position);
                                } else {
                                    listener.PlusPressed(position);
                                }
                            }
                        }///
                        else {
                            item_list.get(position).setCaseQty(strText);
                            if (item_list.get(position).getCaseQty().equals("")) {
                                item_list.get(position).setCaseQty("0");
                                listener.PlusPressed(position);
                            } else if (Integer.parseInt(item_list.get(position).getPieceQty()) > 0) {
                                int pieceVal = Integer.parseInt(item_list.get(position).getPieceQty());
                                int caseValVs = Integer.parseInt(item_list.get(position).getTotalpcs()) - pieceVal * (Integer.parseInt(item_list.get(position).getLowerUpc()));
                                if (((Integer.parseInt(String.valueOf(item_list.get(position).getCaseQty())) * Integer.parseInt(item_list.get(position).getHigherUpc())) <= caseValVs)) {
                                    if (isPage.equals("orderDelivery") && Integer.parseInt(item_list.get(position).getCaseQty()) > Integer.parseInt(item_list.get(position).getCsdelive())) {
                                        etCaseQty.setText(item_list.get(position).getCsdelive().toString());
                                        item_list.get(position).setCaseQty(item_list.get(position).getCsdelive().toString());
                                        etCaseQty.setSelection(etCaseQty.getText().length());

                                        listener.PlusPressed(position);
                                    } else {
                                        listener.PlusPressed(position);
                                    }
                                } else {
                                    showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                            cContext.getResources().getString(R.string.ok), "", "", "");
                                    //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                    etCaseQty.setText("");
                                    item_list.get(position).setCaseQty("0");
                                    etCaseQty.setSelection(etCaseQty.getText().length());

                                    listener.PlusPressed(position);
                                }


                            } else if (((Integer.parseInt(String.valueOf(item_list.get(position).getCaseQty())) * Integer.parseInt(item_list.get(position).getHigherUpc())) <= Integer.parseInt(item_list.get(position).getTotalpcs()))) {
                                if (isPage.equals("orderDelivery") && Integer.parseInt(item_list.get(position).getCaseQty()) > Integer.parseInt(item_list.get(position).getCsdelive().toString())) {
                                    etCaseQty.setText(item_list.get(position).getCsdelive().toString());
                                    item_list.get(position).setCaseQty(item_list.get(position).getCsdelive().toString());
                                    etCaseQty.setSelection(etCaseQty.getText().length());

                                    listener.PlusPressed(position);
                                } else {
                                    listener.PlusPressed(position);
                                }
                            } else if (((Integer.parseInt(String.valueOf(item_list.get(position).getCaseQty())) * Integer.parseInt(item_list.get(position).getHigherUpc())) > Integer.parseInt(item_list.get(position).getTotalpcs()))) {
                                showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                        cContext.getResources().getString(R.string.ok), "", "", "");
                                //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                item_list.get(position).setCaseQty("0");
                                etCaseQty.setText("");
                                etCaseQty.setSelection(etCaseQty.getText().length());
                                listener.PlusPressed(position);
                            } else {
                                if (isPage.equals("orderDelivery") && Integer.parseInt(item_list.get(position).getCaseQty()) > Integer.parseInt(item_list.get(position).getCsdelive().toString())) {
                                    etCaseQty.setText(item_list.get(position).getCsdelive().toString());
                                    item_list.get(position).setCaseQty(item_list.get(position).getCsdelive().toString());
                                    etCaseQty.setSelection(etCaseQty.getText().length());

                                    listener.PlusPressed(position);
                                } else {
                                    listener.PlusPressed(position);
                                }
                            }
                        }

                    } else {
                        if (item_list.get(position).getWeighingItem().equals("Y")) {
                            item_list.get(position).setPieceQty(strText);
                            if (item_list.get(position).getPieceQty().equals("")) {
                                item_list.get(position).setPieceQty("0");
                                listener.PlusPressed(position);
                            } else if (Double.parseDouble(item_list.get(position).getCaseQty()) > 0) {
                                double VsPieceVal = Double.parseDouble(item_list.get(position).getTotalpcs()) - (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getHigherUpc()));
                                if (((Double.parseDouble(String.valueOf(item_list.get(position).getPieceQty())) * Double.parseDouble(item_list.get(position).getLowerUpc())) <= VsPieceVal)) {

                                    if (isPage.equals("orderDelivery") && Double.parseDouble(item_list.get(position).getPieceQty()) > Double.parseDouble(item_list.get(position).getPcdelive().toString())) {
                                        etPieceQty.setText(item_list.get(position).getPcdelive().toString());
                                        item_list.get(position).setCaseQty(item_list.get(position).getPcdelive().toString());
                                        etPieceQty.setSelection(etPieceQty.getText().length());

                                        listener.PlusPressed(position);
                                    } else {
                                        listener.PlusPressed(position);
                                    }
                                } else {
                                    showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                            cContext.getResources().getString(R.string.ok), "", "", "");
                                    //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                    etPieceQty.setText("");
                                    item_list.get(position).setPieceQty("0");
                                    etPieceQty.setSelection(etPieceQty.getText().length());
                                    listener.PlusPressed(position);
                                }
                            } else if ((((Double.parseDouble(item_list.get(position).getPieceQty())) * Double.parseDouble(item_list.get(position).getLowerUpc())) < Double.parseDouble(item_list.get(position).getTotalpcs()))) {
                                if (isPage.equals("orderDelivery") && Double.parseDouble(item_list.get(position).getPieceQty()) > Double.parseDouble(item_list.get(position).getPcdelive().toString())) {
                                    etPieceQty.setText(item_list.get(position).getPcdelive().toString());
                                    item_list.get(position).setCaseQty(item_list.get(position).getPcdelive().toString());
                                    etPieceQty.setSelection(etPieceQty.getText().length());

                                    listener.PlusPressed(position);
                                } else {
                                    listener.PlusPressed(position);
                                }
                            } else if ((Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getLowerUpc())) > Double.parseDouble(item_list.get(position).getTotalpcs())) {
                                showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                        cContext.getResources().getString(R.string.ok), "", "", "");
                                // Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                item_list.get(position).setPieceQty("0");
                                etPieceQty.setText("");
                                etPieceQty.setSelection(etPieceQty.getText().length());
                                listener.PlusPressed(position);
                            } else {
                                if (isPage.equals("orderDelivery") && Double.parseDouble(item_list.get(position).getPieceQty()) > Double.parseDouble(item_list.get(position).getPcdelive().toString())) {
                                    etPieceQty.setText(item_list.get(position).getPcdelive().toString());
                                    item_list.get(position).setCaseQty(item_list.get(position).getPcdelive().toString());
                                    etPieceQty.setSelection(etPieceQty.getText().length());

                                    listener.PlusPressed(position);
                                } else {
                                    listener.PlusPressed(position);
                                }
                            }
                        }///
                        else {
                            item_list.get(position).setPieceQty(strText);
                            if (item_list.get(position).getPieceQty().equals("")) {
                                item_list.get(position).setPieceQty("0");
                                listener.PlusPressed(position);
                            } else if (Integer.parseInt(item_list.get(position).getCaseQty()) > 0) {
                                int VsPieceVal = Integer.parseInt(item_list.get(position).getTotalpcs()) - (Integer.parseInt(item_list.get(position).getCaseQty()) * Integer.parseInt(item_list.get(position).getHigherUpc()));
                                if (((Integer.parseInt(String.valueOf(item_list.get(position).getPieceQty())) * Integer.parseInt(item_list.get(position).getLowerUpc())) <= VsPieceVal)) {

                                    if (isPage.equals("orderDelivery") && Integer.parseInt(item_list.get(position).getPieceQty()) > Integer.parseInt(item_list.get(position).getPcdelive().toString())) {
                                        etPieceQty.setText(item_list.get(position).getPcdelive().toString());
                                        item_list.get(position).setCaseQty(item_list.get(position).getPcdelive().toString());
                                        etPieceQty.setSelection(etPieceQty.getText().length());

                                        listener.PlusPressed(position);
                                    } else {
                                        listener.PlusPressed(position);
                                    }
                                } else {
                                    showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                            cContext.getResources().getString(R.string.ok), "", "", "");
                                    //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                    etPieceQty.setText("");
                                    item_list.get(position).setPieceQty("0");
                                    etPieceQty.setSelection(etPieceQty.getText().length());
                                    listener.PlusPressed(position);
                                }
                            } else if ((((Integer.parseInt(item_list.get(position).getPieceQty())) * Integer.parseInt(item_list.get(position).getLowerUpc())) < Integer.parseInt(item_list.get(position).getTotalpcs()))) {
                                if (isPage.equals("orderDelivery") && Integer.parseInt(item_list.get(position).getPieceQty()) > Integer.parseInt(item_list.get(position).getPcdelive().toString())) {
                                    etPieceQty.setText(item_list.get(position).getPcdelive().toString());
                                    item_list.get(position).setCaseQty(item_list.get(position).getPcdelive().toString());
                                    etPieceQty.setSelection(etPieceQty.getText().length());

                                    listener.PlusPressed(position);
                                } else {
                                    listener.PlusPressed(position);
                                }
                            } else if ((Integer.parseInt(item_list.get(position).getPieceQty()) * Integer.parseInt(item_list.get(position).getLowerUpc())) > Integer.parseInt(item_list.get(position).getTotalpcs())) {
                                showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                        cContext.getResources().getString(R.string.ok), "", "", "");
                                // Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                item_list.get(position).setPieceQty("0");
                                etPieceQty.setText("");
                                etPieceQty.setSelection(etPieceQty.getText().length());
                                listener.PlusPressed(position);
                            } else {
                                if (isPage.equals("orderDelivery") && Integer.parseInt(item_list.get(position).getPieceQty()) > Integer.parseInt(item_list.get(position).getPcdelive().toString())) {
                                    etPieceQty.setText(item_list.get(position).getPcdelive().toString());
                                    item_list.get(position).setCaseQty(item_list.get(position).getPcdelive().toString());
                                    etPieceQty.setSelection(etPieceQty.getText().length());

                                    listener.PlusPressed(position);
                                } else {
                                    listener.PlusPressed(position);
                                }
                            }
                        }

                    }
                }

                Double total = (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getCasePrice())) +
                        (Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getPiecePrice()));
                item_list.get(position).setLineTotal(String.valueOf(total));
                tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));

                if (item_list.get(position).getWeighingItem().equals("Y")) {
                    double orderedQty = 0.0;
                    try {
                        orderedQty = ((Double.parseDouble(item_list.get(position).getHigherUpc()) * Double.parseDouble(item_list.get(position).getCaseQty()))
                                + (Double.parseDouble(item_list.get(position).getLowerUpc()) * Double.parseDouble(item_list.get(position).getPieceQty())));
                    } catch (Exception ex) {

                    }

                    item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                    tvTotalEnteredQtypcs.setText(String.valueOf(orderedQty) + " / ");
                } else {
                    int orderedQty = 0;
                    try {
                        orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                                + (Integer.parseInt(item_list.get(position).getLowerUpc()) * Integer.parseInt(item_list.get(position).getPieceQty())));
                    } catch (Exception ex) {

                    }

                    item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
                    item_list.get(position).setEnteredQtypcs(String.valueOf(orderedQty));
                    tvTotalEnteredQtypcs.setText(String.valueOf(orderedQty) + " / ");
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

    private void customToastCall(String msg, Boolean isError, int time) {
        new CustomToast.Builder()
                .with(cContext)
                .isError(isError)
                .setDescription(msg)
                .setGravity(Gravity.CENTER)
                .setDuration(time)
                .show();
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

    private void updatePriceChangeStatus(SalesDeliveryAdapter.ViewHolderItem holder, SalesDetailDataModel model) {
        try {
            if (PriceChangeTempTableAdapter.IsUomExist(model.getCld_itm_id(), model.getSelectedHigherUom()) > 0) {
                holder.casePrice.setTextColor(cContext.getResources().getColor(R.color.red_three));
            } else {
                holder.casePrice.setTextColor(cContext.getResources().getColor(R.color.grey_three));
            }
            if (PriceChangeTempTableAdapter.IsUomExist(model.getCld_itm_id(), model.getSelectedLowerUom()) > 0) {
                holder.piecePrice.setTextColor(cContext.getResources().getColor(R.color.red_three));
            } else {
                holder.piecePrice.setTextColor(cContext.getResources().getColor(R.color.grey_three));
            }

            if (model.getIs_mus_sell_item().equals("Y")) {
                holder.tvMustSellStatus.setVisibility(View.VISIBLE);
            } else {
                holder.tvMustSellStatus.setVisibility(View.GONE);
            }
//        if(model.getIs_promotion().equals("0")) {
//            holder.tvPromoStatus.setVisibility(View.GONE);
//        }
//        else
//        {
//            holder.tvPromoStatus.setVisibility(View.VISIBLE);
//        }

            if (model.getPriceChangeStatus() == null || !model.getPriceChangeStatus().equals("")) {
                if (model.getPriceChangeStatus().equals("A")) {
                    holder.tvApprovalStatusPrice.setVisibility(View.VISIBLE);
                    holder.tvApprovalStatusPrice.setText(cContext.getResources().getString(R.string.price_change_approved));
                    holder.tvApprovalStatusPrice.setTextColor(Color.parseColor("#58A753"));

                } else if (model.getPriceChangeStatus().equals("R")) {
                    holder.tvApprovalStatusPrice.setVisibility(View.VISIBLE);
                    holder.tvApprovalStatusPrice.setText(cContext.getResources().getString(R.string.price_change_rejected));
                    holder.tvApprovalStatusPrice.setTextColor(Color.parseColor("#C55757"));
                } else {
                    holder.tvApprovalStatusPrice.setVisibility(View.GONE);
                }
            } else {
                holder.tvApprovalStatusPrice.setVisibility(View.GONE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }
    private String normalizeNumber(String value) {
        if (value == null || value.trim().isEmpty()) {
            return "0";
        }

        // Remove trailing zeros after decimal
        if (value.contains(".")) {
            value = value.replaceAll("0+$", "");
            value = value.replaceAll("\\.$", "");
        }

        return value;
    }

}