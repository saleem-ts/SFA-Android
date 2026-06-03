package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;


import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.buybackbatch.BuybackBatchActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.buybackserial.BuyBackSerialActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.restrictedbatch.RestrictedReturnBatchActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.restrictedserial.RestrictedReturnSerialActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.RRTempInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempBuyBackReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import net.cachapa.expandablelayout.ExpandableLayout;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

public class RestrictedReturnAdapter extends RecyclerView.Adapter<RestrictedReturnAdapter.ViewHolderItem>implements CustomAlertDialogOld.OnAlertButtonClickListeners {

    private Context cContext;
    private ArrayList<ReturnArrayList> itemList;
    NewPreviousReturnListener listener;
    String customer_id, payment_type, PageName,transtype;
    LanguageManager languageManager;

    public RestrictedReturnAdapter(Context cContext, ArrayList<ReturnArrayList> itemList,String customer_id, String payment_type, String PageName) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.listener = (NewPreviousReturnListener) cContext;
        this.customer_id = customer_id;
        this.payment_type = payment_type;
        this.PageName = PageName;
        languageManager=new LanguageManager(cContext);
        this.listener = (NewPreviousReturnListener) cContext;
        TempRestrictedReturnBatchTableAdapter.init(cContext);
        TempBuyBackReturnBatchTableAdapter.init(cContext);
        TempRestrictedReturnTableAdapter.init(cContext);
        RouteItemsSelUOMTableAdapter.init(cContext);
        ReturnItemsTableAdapter.init(cContext);
        RouteItemsTableAdapter.init(cContext);
        RRTempInvoiceBatchTableAdapter.init(cContext);
        ReasonTableAdapter.init(cContext);

    }

    @Override
    public RestrictedReturnAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.restricted_return_adapter, parent, false);

        return new RestrictedReturnAdapter.ViewHolderItem(view, cContext);
    }

    @Override
    public void onBindViewHolder(RestrictedReturnAdapter.@NonNull ViewHolderItem holder, int position) {
        try{
        final ReturnArrayList model = itemList.get(position);
        if(model.getAmount().equals("0.00")) {
            holder.tvItemName.setTextColor(Color.RED);
            holder.tvInvoiceNo.setTextColor(Color.RED);
            holder.tvReason.setTextColor(Color.RED);
        }
        else
        {
            holder.tvItemName.setTextColor(Color.BLACK);
            holder.tvInvoiceNo.setTextColor(Color.BLACK);
            holder.tvReason.setTextColor(Color.BLACK);

        }
        if(languageManager.getLang().equals("en"))
            holder.tvItemName.setText(RouteItemsTableAdapter.getSingleItemName(model.getItemId()));
        else
            holder.tvItemName.setText(RouteItemsTableAdapter.getSingleArabicItemName(model.getItemId()));
        holder.tvItemCode.setText(RouteItemsTableAdapter.getSingleItemCode(model.getItemId()));
        holder.tvInvoiceNo.setText(model.getInvoiceNo());
        holder.tvReason.setText(model.getReason());
        holder.tvCaseQty.setText(model.getCaseQty());
        holder.tvPieceQty.setText(model.getPieceQty());
        //holder.tvAmount.setText(model.getAmount());
        String sellingPrice= String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getAmount()));

        holder.tvAmount.setText("-"+sellingPrice);
        holder.tvCsPrice.setText(model.getCasePrice());
        holder.tvPcPrice.setText(model.getPiecePrice());
//        holder.tvHUOM.setText(model.getH_uom_name());
        holder.tvHUOM_ID.setText(model.getH_uom_id());
//        holder.tvLUOM.setText(model.getL_uom_name());
        holder.tvLUOM_ID.setText(model.getL_uom_id());
        holder.tvprntrnid.setText(model.getPrn_trn_id());

        if(model.getCaseQty().equals("0")){
            holder.tvHUOM.setText("-");
            holder.tvHUomName.setText(cContext.getResources().getString(R.string.pricee));
            holder.tvHUomName.setVisibility(View.GONE);
            holder.tvCsPrice.setVisibility(View.GONE);
        }else {
            holder.tvHUomName.setVisibility(View.VISIBLE);
            holder.tvCsPrice.setVisibility(View.VISIBLE);
            holder.tvHUOM.setText(model.getH_uom_name());
            holder.tvHUomName.setText(model.getH_uom_name() +" "+ cContext.getResources().getString(R.string.pricee));
        }

        if(model.getPieceQty().equals("0")){
            holder.tvLUOM.setText("-");
            holder.tvLUomName.setText(cContext.getResources().getString(R.string.pricee));
            holder.tvLUomName.setVisibility(View.GONE);
            holder.tvPcPrice.setVisibility(View.GONE);
        }else {
            holder.tvLUOM.setText(model.getL_uom_name());
            holder.tvLUomName.setText(model.getL_uom_name() +" "+ cContext.getResources().getString(R.string.pricee));
            holder.tvLUomName.setVisibility(View.VISIBLE);
            holder.tvPcPrice.setVisibility(View.VISIBLE);
        }

        if(!(model.getItem_img()==null)){
            holder.tvImageAdded.setVisibility(View.VISIBLE);
        }
        else {
            holder.tvImageAdded.setVisibility(View.GONE);
        }

          String approvalString = "";
            String batchApprovalString = "";

            boolean hasRestrictedReturn = LoginSharedPref.getRotRestrictedReturnApproval().contains("GR") ||
                    LoginSharedPref.getRotRestrictedReturnApproval().contains("BR");

            boolean hasBatchEdit = LoginSharedPref.getRotEnablebatchitemeditApproval().contains("GR") ||
                    LoginSharedPref.getRotEnablebatchitemeditApproval().contains("BR");

            if (hasRestrictedReturn) {
                approvalString = "R";
            }
            if (hasBatchEdit) {
                batchApprovalString = "B";
            }
            String statusN;
            boolean allApprovedN;
            String status = TempRestrictedReturnBatchTableAdapter.IsBatchApprovalExits(model.getItemId(), model.getInvoiceNo(), model.getSpec(), PageName);
            if (PageName.equals("GR") && model.getTransTypenew().equals("BBFGR")) {
                statusN = TempBuyBackReturnBatchTableAdapter.IsBatchStatusExits(model.getItemId(), model.getInvoiceNo(), model.getSpec(), PageName, "N", "BBFGR");
            } else if (PageName.equals("BR") && model.getTransTypenew().equals("BBFBR")) {
                statusN = TempBuyBackReturnBatchTableAdapter.IsBatchStatusExits(model.getItemId(), model.getInvoiceNo(), model.getSpec(), PageName, "N", "BBFBR");
            } else {
                statusN = TempRestrictedReturnBatchTableAdapter.IsBatchStatusExits(model.getItemId(), model.getInvoiceNo(), model.getSpec(), PageName, "N");
            }
            String statusM = TempRestrictedReturnBatchTableAdapter.IsBatchStatusExits(model.getItemId(), model.getInvoiceNo(), model.getSpec(), PageName, "M");
            boolean allApprovedM = TempRestrictedReturnBatchTableAdapter.isAllApprovalStatusA(model.getItemId(), model.getInvoiceNo(), model.getSpec(), customer_id, PageName, "M");
            boolean allApprovedMNull = TempRestrictedReturnBatchTableAdapter.isAllApprovalStatusEmptyOrNull(model.getItemId(), model.getInvoiceNo(), model.getSpec(), customer_id, PageName, "M");
            if (PageName.equals("GR") && model.getTransTypenew().equals("BBFGR")) {
                allApprovedN = TempBuyBackReturnBatchTableAdapter.isAllApprovalStatusA(model.getItemId(), model.getInvoiceNo(), model.getSpec(), PageName, "N", "BBFGR");
            } else if (PageName.equals("BR") && model.getTransTypenew().equals("BBFBR")) {
                allApprovedN = TempBuyBackReturnBatchTableAdapter.isAllApprovalStatusA(model.getItemId(), model.getInvoiceNo(), model.getSpec(), PageName, "N", "BBFBR");
            } else {
                allApprovedN = TempRestrictedReturnBatchTableAdapter.isAllApprovalStatusA(model.getItemId(), model.getInvoiceNo(), model.getSpec(), customer_id, PageName, "N");
            }
            boolean allStatusR;

            if(model.getSpec().equals("N")){
                if (model.getApprovalStatus().equals("A")) {
                    holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                    holder.view1.setVisibility(View.VISIBLE);
                    holder.ivCancel.setVisibility(View.INVISIBLE);
                    holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.approved));
                    holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
                    if (model.getApprovalReasonId().equals("") || model.getApprovalReasonId().equals("0")) {
                        holder.tvApprovalReason.setVisibility(View.GONE);
                        holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                    } else {
                        holder.tvApprovalReason.setVisibility(View.VISIBLE);
                        holder.tvApprovalReasonLabel.setVisibility(View.VISIBLE);
                        holder.tvApprovalReason.setTextColor(Color.parseColor("#C55757"));
                    }
                    if (languageManager.getLang().equals("en"))
                        holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleReasonName(model.getApprovalReasonId()));
                    else
                        holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleArabicReasonName(model.getApprovalReasonId()));


                } else if (model.getApprovalStatus().equals("R")) {
                    holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                    holder.view1.setVisibility(View.VISIBLE);
                    holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.rejected));
                    holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
                    holder.ivCancel.setVisibility(View.VISIBLE);
                    if (model.getApprovalReasonId().equals("") || model.getApprovalReasonId().equals("0")) {
                        holder.tvApprovalReason.setVisibility(View.GONE);
                        holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                    } else {
                        holder.tvApprovalReason.setVisibility(View.VISIBLE);
                        holder.tvApprovalReasonLabel.setVisibility(View.VISIBLE);
                        holder.tvApprovalReason.setTextColor(Color.parseColor("#C55757"));
                    }
                    if (languageManager.getLang().equals("en"))
                        holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleReasonName(model.getApprovalReasonId()));
                    else
                        holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleArabicReasonName(model.getApprovalReasonId()));
                } else {
                    holder.tvApprovalStatus.setVisibility(View.GONE);
                    holder.tvApprovalReason.setVisibility(View.GONE);
                    holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                    holder.view1.setVisibility(View.GONE);
                    holder.ivCancel.setVisibility(View.VISIBLE);
                }
            }else {
                if ((PageName.equals("GR") && model.getTransTypenew().equals("BBFGR")) || (PageName.equals("BR") && model.getTransTypenew().equals("BBFBR"))) {
                    holder.view1.setVisibility(View.VISIBLE);
                    if (approvalString.equals("R") && (!statusN.equals("") && !allApprovedN)) {
                        holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                        holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.rejected));
                        holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
                        holder.tvApprovalReason.setVisibility(View.GONE);
                        holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                        model.setApprovalStatus("R");
                        if (PageName.equals("GR") && model.getTransTypenew().equals("BBFGR")) {
                            TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "R", "BBFGR", "RE");
                        } else if (PageName.equals("BR") && model.getTransTypenew().equals("BBFBR")) {
                            TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "R", "BBFBR", "RE");
                        }
                    } else if (approvalString.equals("R") && (!statusN.equals("") && allApprovedN)) {
                        holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                        holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.approved));
                        holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
                        model.setApprovalStatus("A");
                        holder.tvApprovalReason.setVisibility(View.GONE);
                        holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                        if (PageName.equals("GR") && model.getTransTypenew().equals("BBFGR")) {
                            TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "A", "BBFGR", "RE");
                        } else if (PageName.equals("BR") && model.getTransTypenew().equals("BBFBR")) {
                            TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "A", "BBFBR", "RE");
                        }

                    } else if (approvalString.equals("R") && (statusN.equals("") && !allApprovedN)) {
                        holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                        holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.approved));
                        holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
                        model.setApprovalStatus("A");
                        holder.tvApprovalReason.setVisibility(View.GONE);
                        holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                        if (PageName.equals("GR") && model.getTransTypenew().equals("BBFGR")) {
                            TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "A", "BBFGR", "RE");
                        } else if (PageName.equals("BR") && model.getTransTypenew().equals("BBFBR")) {
                            TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "A", "BBFBR", "RE");
                        }
                    }
                } else if ((PageName.equals("GR") && model.getTransTypenew().equals("GR")) || (PageName.equals("BR") && model.getTransTypenew().equals("BR"))) {
                    holder.view1.setVisibility(View.VISIBLE);
                    if (approvalString.equals("R") && batchApprovalString.equals("B") && ((!statusM.equals("") && !allApprovedM) || (!statusN.equals("") && !allApprovedN))) {
                        holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                        holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.rejected));
                        holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
                        holder.tvApprovalReason.setVisibility(View.GONE);
                        holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                        model.setApprovalStatus("R");
                        TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "R", PageName, "RE");
                    } else if (approvalString.equals("R") && batchApprovalString.equals("B") && ((!statusM.equals("") && allApprovedM) && (!statusN.equals("") && allApprovedN))) {
                        holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                        holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.approved));
                        holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
                        model.setApprovalStatus("A");
                        holder.tvApprovalReason.setVisibility(View.GONE);
                        holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                        TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "A", PageName, "RE");
                    } else if (approvalString.equals("R") && batchApprovalString.equals("B") && ((statusM.equals("") && !allApprovedM) && (!statusN.equals("") && allApprovedN))) {
                        holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                        holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.approved));
                        holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
                        model.setApprovalStatus("A");
                        holder.tvApprovalReason.setVisibility(View.GONE);
                        holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                        TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "A", PageName, "RE");
                    } else if (approvalString.equals("R") && batchApprovalString.equals("B") && ((!statusM.equals("") && allApprovedM) && (statusN.equals("") && !allApprovedN))) {
                        holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                        holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.approved));
                        holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
                        model.setApprovalStatus("A");
                        holder.tvApprovalReason.setVisibility(View.GONE);
                        holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                        TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "A", PageName, "RE");
                    } else if (approvalString.equals("") && batchApprovalString.equals("B") && (!statusM.equals("") && !allApprovedM)) {
                        if (PageName.equals("GR") && model.getTransTypenew().equals("BBFGR")) {
                            holder.tvApprovalStatus.setVisibility(View.GONE);
                            holder.tvApprovalReason.setVisibility(View.GONE);
                            holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                            model.setApprovalStatus("N");
                            TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "N", "BBFGR", "RE");
                        } else if (PageName.equals("BR") && model.getTransTypenew().equals("BBFBR")) {
                            holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                            holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.rejected));
                            holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
                            holder.tvApprovalReason.setVisibility(View.GONE);
                            holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                            model.setApprovalStatus("N");
                            TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "N", "BBFBR", "RE");
                        } else {
                            holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                            holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.rejected));
                            holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
                            holder.tvApprovalReason.setVisibility(View.GONE);
                            holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                            model.setApprovalStatus("R");
                            TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "R", PageName, "RE");
                        }
                    } else if (approvalString.equals("") && batchApprovalString.equals("B") && (!statusM.equals("") && allApprovedM)) {
                        if (PageName.equals("GR") && model.getTransTypenew().equals("BBFGR")) {
                            holder.tvApprovalStatus.setVisibility(View.GONE);
                            holder.tvApprovalReason.setVisibility(View.GONE);
                            holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                            model.setApprovalStatus("N");
                            TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "N", "BBFGR", "RE");
                        } else if (PageName.equals("BR") && model.getTransTypenew().equals("BBFBR")) {
                            holder.tvApprovalStatus.setVisibility(View.GONE);
                            holder.tvApprovalReason.setVisibility(View.GONE);
                            holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                            model.setApprovalStatus("N");
                            TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "N", "BBFBR", "RE");
                        } else {
                            holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                            holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.approved));
                            holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
                            holder.tvApprovalReason.setVisibility(View.GONE);
                            holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                            model.setApprovalStatus("A");
                            TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "A", PageName, "RE");
                        }
                    } else if (approvalString.equals("") && batchApprovalString.equals("B") && (statusM.equals("") && allApprovedMNull)) {
                        if (PageName.equals("GR") && model.getTransTypenew().equals("BBFGR")) {
                            holder.tvApprovalStatus.setVisibility(View.GONE);
                            model.setApprovalStatus("N");
                            holder.tvApprovalReason.setVisibility(View.GONE);
                            holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                            TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "N", "BBFGR", "RE");
                        } else if (PageName.equals("BR") && model.getTransTypenew().equals("BBFBR")) {
                            holder.tvApprovalStatus.setVisibility(View.GONE);
                            model.setApprovalStatus("N");
                            holder.tvApprovalReason.setVisibility(View.GONE);
                            holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                            TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "N", "BBFBR", "RE");
                        } else {
                            holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                            holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.approved));
                            holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
                            model.setApprovalStatus("N");
                            holder.tvApprovalReason.setVisibility(View.GONE);
                            holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                            TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "N", PageName, "RE");
                        }
                    } else if (approvalString.equals("R") && batchApprovalString.equals("") && ((!statusM.equals("") && allApprovedM) && (!statusN.equals("") && allApprovedN))) {
                        holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                        holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.approved));
                        holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
                        model.setApprovalStatus("A");
                        holder.tvApprovalReason.setVisibility(View.GONE);
                        holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                        TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "A", PageName, "RE");
                    } else if (approvalString.equals("R") && batchApprovalString.equals("") && ((!statusM.equals("") && !allApprovedM) || (!statusN.equals("") && !allApprovedN))) {
                        holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                        holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.rejected));
                        holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
                        holder.tvApprovalReason.setVisibility(View.GONE);
                        holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                        model.setApprovalStatus("R");
                        TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "R", PageName, "RE");
                    } else if (approvalString.equals("R") && batchApprovalString.equals("") && ((statusM.equals("") && !allApprovedM) && (!statusN.equals("") && allApprovedN))) {
                        holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                        holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.approved));
                        holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
                        model.setApprovalStatus("A");
                        holder.tvApprovalReason.setVisibility(View.GONE);
                        holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                        TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "A", PageName, "RE");
                    } else if (approvalString.equals("R") && batchApprovalString.equals("") && ((!statusM.equals("") && allApprovedM) && (statusN.equals("") && !allApprovedN))) {
                        holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                        holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.approved));
                        holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
                        model.setApprovalStatus("A");
                        holder.tvApprovalReason.setVisibility(View.GONE);
                        holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                        TempRestrictedReturnTableAdapter.updateQtyWithReasonInvoice(model.getItemId(), model.getSal_id(), model.getSpec(), "A", PageName, "RE");
                    }
                }
            }

            if (status != null && (!statusM.equals("") || !statusN.equals(""))) {
                if (model.getApprovalStatus().equals("A")) {
                    holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                    holder.view1.setVisibility(View.VISIBLE);
                    holder.ivCancel.setVisibility(View.INVISIBLE);
                    holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.approved));
                    holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
                    if (model.getApprovalReasonId().equals("") || model.getApprovalReasonId().equals("0")) {
                        holder.tvApprovalReason.setVisibility(View.GONE);
                        holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                    } else {
                        holder.tvApprovalReason.setVisibility(View.VISIBLE);
                        holder.tvApprovalReasonLabel.setVisibility(View.VISIBLE);
                        holder.tvApprovalReason.setTextColor(Color.parseColor("#C55757"));
                    }
                    if (languageManager.getLang().equals("en"))
                        holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleReasonName(model.getApprovalReasonId()));
                    else
                        holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleArabicReasonName(model.getApprovalReasonId()));


                } else if (model.getApprovalStatus().equals("R")) {
                    holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                    holder.view1.setVisibility(View.VISIBLE);
                    holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.rejected));
                    holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
                    if (PageName.equals("GR") && model.getTransTypenew().equals("BBFGR")) {
                        allStatusR = TempBuyBackReturnBatchTableAdapter.isAllApprovalStatusR(model.getItemId(), model.getInvoiceNo(), model.getSpec(), PageName, "BBFGR");
                    } else if (PageName.equals("BR") && model.getTransTypenew().equals("BBFBR")) {
                        allStatusR = TempBuyBackReturnBatchTableAdapter.isAllApprovalStatusR(model.getItemId(), model.getInvoiceNo(), model.getSpec(), PageName, "BBFBR");
                    } else {
                        allStatusR = TempRestrictedReturnBatchTableAdapter.isAllApprovalStatusR(model.getItemId(), model.getInvoiceNo(), model.getSpec(), customer_id, PageName);
                    }
                    if (model.getSpec().equals("N"))
                        if (allStatusR) {
                            holder.ivCancel.setVisibility(View.INVISIBLE);
                        } else {
                            holder.ivCancel.setVisibility(View.VISIBLE);
                        }
                    else
                        holder.ivCancel.setVisibility(View.VISIBLE);
                    if (model.getApprovalReasonId().equals("") || model.getApprovalReasonId().equals("0")) {
                        holder.tvApprovalReason.setVisibility(View.GONE);
                        holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                    } else {
                        holder.tvApprovalReason.setVisibility(View.VISIBLE);
                        holder.tvApprovalReasonLabel.setVisibility(View.VISIBLE);
                        holder.tvApprovalReason.setTextColor(Color.parseColor("#C55757"));
                    }
                    if (languageManager.getLang().equals("en"))
                        holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleReasonName(model.getApprovalReasonId()));
                    else
                        holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleArabicReasonName(model.getApprovalReasonId()));
                } else {
                    holder.tvApprovalStatus.setVisibility(View.GONE);
                    holder.tvApprovalReason.setVisibility(View.GONE);
                    holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                    holder.view1.setVisibility(View.GONE);
                    holder.ivCancel.setVisibility(View.VISIBLE);
                }
            } else {
                if (model.getApprovalStatus().equals("A")) {
                    holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                    holder.view1.setVisibility(View.VISIBLE);
                    holder.ivCancel.setVisibility(View.INVISIBLE);
                    holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.approved));
                    holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
                    if (model.getApprovalReasonId().equals("") || model.getApprovalReasonId().equals("0")) {
                        holder.tvApprovalReason.setVisibility(View.GONE);
                        holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                    } else {
                        holder.tvApprovalReason.setVisibility(View.VISIBLE);
                        holder.tvApprovalReasonLabel.setVisibility(View.VISIBLE);
                        holder.tvApprovalReason.setTextColor(Color.parseColor("#C55757"));
                    }
                    if (languageManager.getLang().equals("en"))
                        holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleReasonName(model.getApprovalReasonId()));
                    else
                        holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleArabicReasonName(model.getApprovalReasonId()));


                } else if (model.getApprovalStatus().equals("R")) {
                    holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                    holder.view1.setVisibility(View.VISIBLE);
                    holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.rejected));
                    holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
                    holder.ivCancel.setVisibility(View.VISIBLE);
                    if (model.getApprovalReasonId().equals("") || model.getApprovalReasonId().equals("0")) {
                        holder.tvApprovalReason.setVisibility(View.GONE);
                        holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                    } else {
                        holder.tvApprovalReason.setVisibility(View.VISIBLE);
                        holder.tvApprovalReasonLabel.setVisibility(View.VISIBLE);
                        holder.tvApprovalReason.setTextColor(Color.parseColor("#C55757"));
                    }
                    if (languageManager.getLang().equals("en"))
                        holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleReasonName(model.getApprovalReasonId()));
                    else
                        holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleArabicReasonName(model.getApprovalReasonId()));
                } else {
                    holder.tvApprovalStatus.setVisibility(View.GONE);
                    holder.tvApprovalReason.setVisibility(View.GONE);
                    holder.tvApprovalReasonLabel.setVisibility(View.GONE);
                    holder.view1.setVisibility(View.GONE);
                    holder.ivCancel.setVisibility(View.VISIBLE);
                }
            }


        Log.d("case",model.getCaseQty());
        Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
        Double vat = (Double.parseDouble(model.getVatPercentage()) / 100) * total;
        if(model.getIsVatEnabled().equals("Y")){
            holder.tvVat.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", vat));
        }
//        holder.tvVat.setText(String.format("%.2f", vat));
        model.setVat(holder.tvVat.getText().toString());
        holder.rlReturnAdapter.setOnClickListener(view -> {
            if (model.getSpec().equals("Y")) {
                if(model.getTransTypenew().equals("BBFGR") || model.getTransTypenew().equals("BBFBR")){
                    Intent intent = new Intent(cContext, BuybackBatchActivity.class);
                    int Huomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getPrdUomUpc(model.getItemId(),model.getH_uom_id()));
                    int Luomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getPrdUomUpc(model.getItemId(),model.getL_uom_id()));
                    String SalID = ReturnItemsTableAdapter.getSalID( model.getInvoiceNo());
                    intent.putExtra("ItemId", model.getItemId());
                    intent.putExtra("ItemName", model.getItemName());
                    intent.putExtra("spec", model.getSpec());
                    intent.putExtra("reqHuomName", model.getH_uom_name());
                    intent.putExtra("reqHuom", model.getH_uom_id());
                    intent.putExtra("reqHQty", model.getCaseQty());
                    intent.putExtra("reqLuomName",  model.getL_uom_name());
                    intent.putExtra("reqLuomId", model.getL_uom_id());
                    intent.putExtra("reqLQty", model.getPieceQty());
                    intent.putExtra("reqHuomUPC", Huomupc);
                    intent.putExtra("reqLuomUpc", Luomupc);
                    intent.putExtra("Index", "");
                    intent.putExtra("PageName", PageName);
                    intent.putExtra("reasonId", model.getReason());
                    intent.putExtra("reasonName", "");
                    intent.putExtra("delNumber", model.getInvoiceNo());
                    intent.putExtra("prmId", model.getPrm_id());
                    intent.putExtra("prn_trn_Id", model.getPrn_trn_id());
                    intent.putExtra("weighingItem", model.getWeighing_item());
                    intent.putExtra("delNoteId", SalID);
                    intent.putExtra("retType", "");
                    intent.putExtra("newEQty", "");
                    intent.putExtra("page", "returnAdapter");
//                    cContext.startActivity(intent);
                    ((ReturnActivity) cContext).startActivityForResult(intent, 5);
                }else {
                    Intent intent = new Intent(cContext, RestrictedReturnBatchActivity.class);
                    intent.putExtra("imageFilePath", model.getItem_img());
                    intent.putExtra("ItemId", model.getItemId());
                    intent.putExtra("ItemName", model.getItemName());
                    intent.putExtra("reqHuom", model.getH_uom_id());
                    intent.putExtra("reqLuomId", model.getL_uom_id());
                    intent.putExtra("reqHuomName", model.getH_uom_name());
                    intent.putExtra("reqHuomUPC", model.getH_uom_upc());
                    intent.putExtra("reqHQty", model.getCaseQty());
                    intent.putExtra("reqLuomName", model.getL_uom_name());
                    intent.putExtra("reqLuomUpc", model.getL_uom_upc());
                    intent.putExtra("reqLQty", model.getPieceQty());
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("reasonId", model.getReason());
                    intent.putExtra("higherReturnPrice", model.getCasePrice());
                    intent.putExtra("lowerReturnPrice", model.getPiecePrice());
                    intent.putExtra("delNumber", model.getInvoiceNo());
                    intent.putExtra("prn_trn_Id", model.getPrn_trn_id());
                    intent.putExtra("weighingItem", model.getWeighing_item());
                    intent.putExtra("page", "returnAdapter");
                    intent.putExtra("PageName", PageName);
//                    cContext.startActivity(intent);
                    ((ReturnActivity) cContext).startActivityForResult(intent, 5);
                }
            }else if(model.getSpec().equals("S")) {
                if(model.getTransTypenew().equals("BBFGR") || model.getTransTypenew().equals("BBFBR")){
                    Intent intent = new Intent(cContext, BuyBackSerialActivity.class);
                    int Huomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getPrdUomUpc(model.getItemId(),model.getH_uom_id()));
                    int Luomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getPrdUomUpc(model.getItemId(),model.getL_uom_id()));
                    String SalID = ReturnItemsTableAdapter.getSalID( model.getInvoiceNo());
                    intent.putExtra("ItemId", model.getItemId());
                    intent.putExtra("ItemName", model.getItemName());
                    intent.putExtra("spec", model.getSpec());
                    intent.putExtra("reqHuomName", model.getH_uom_name());
                    intent.putExtra("reqHuom", model.getH_uom_id());
                    intent.putExtra("reqHQty", model.getCaseQty());
                    intent.putExtra("reqLuomName",  model.getL_uom_name());
                    intent.putExtra("reqLuomId", model.getL_uom_id());
                    intent.putExtra("reqLQty", model.getPieceQty());
                    intent.putExtra("reqHuomUPC", Huomupc);
                    intent.putExtra("reqLuomUpc", Luomupc);
                    intent.putExtra("Index", "");
                    intent.putExtra("PageName", PageName);
                    intent.putExtra("reasonId", model.getReason());
                    intent.putExtra("reasonName", "");
                    intent.putExtra("delNumber", model.getInvoiceNo());
                    intent.putExtra("prmId", model.getPrm_id());
                    intent.putExtra("prn_trn_Id", model.getPrn_trn_id());
                    intent.putExtra("delNoteId", SalID);
                    intent.putExtra("weighingItem", model.getWeighing_item());
                    intent.putExtra("retType", "");
                    intent.putExtra("newEQty", "");
                    intent.putExtra("page", "returnAdapter");
//                    cContext.startActivity(intent);
                    ((ReturnActivity) cContext).startActivityForResult(intent, 5);
                }else {
                    Intent intent = new Intent(cContext, RestrictedReturnSerialActivity.class);
                    intent.putExtra("imageFilePath", model.getItem_img());
                    intent.putExtra("ItemId", model.getItemId());
                    intent.putExtra("ItemName", model.getItemName());
                    intent.putExtra("reqHuom", model.getH_uom_id());
                    intent.putExtra("reqLuomId", model.getL_uom_id());
                    intent.putExtra("reqHuomName", model.getH_uom_name());
                    intent.putExtra("reqHuomUPC", model.getH_uom_upc());
                    intent.putExtra("reqHQty", model.getCaseQty());
                    intent.putExtra("reqLuomName", model.getL_uom_name());
                    intent.putExtra("reqLuomUpc", model.getL_uom_upc());
                    intent.putExtra("reqLQty", model.getPieceQty());
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("reasonId", model.getReason());
                    intent.putExtra("higherReturnPrice", model.getCasePrice());
                    intent.putExtra("lowerReturnPrice", model.getPiecePrice());
                    intent.putExtra("delNumber", model.getInvoiceNo());
                    intent.putExtra("prmId", model.getPrm_id());
                    intent.putExtra("prn_trn_Id", model.getPrn_trn_id());
                    intent.putExtra("weighingItem", model.getWeighing_item());
                    intent.putExtra("Disc", model.getDisc());
                    intent.putExtra("page", "returnAdapter");
                    intent.putExtra("PageName", PageName);
//                    cContext.startActivity(intent);
                    ((ReturnActivity) cContext).startActivityForResult(intent, 4);
                }
            }


        });

        holder.tvImageAdded.setOnClickListener(view -> {
//            holder.expandableLayout.toggle();
            listener.PopUp(position);

        });

//        if (model.getSpec().equals("Y")) {
//            holder.tvBatch.setVisibility(View.VISIBLE);
//            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
//
//        } else {
//            holder.tvBatch.setVisibility(View.GONE);
//
//        }
        if(model.getSpec().equals("Y")){
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
            holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
            holder.tvBatch.setText(R.string.batch);
        }else if(model.getSpec().equals("S")){
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
            holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
            holder.tvBatch.setText(R.string.serial);
        }else {
            holder.tvBatch.setVisibility(View.GONE);
        }
        holder.ivCancel.setOnClickListener(v -> {


                if (model.getSpec().equals("Y") || model.getSpec().equals("S")) {
                    boolean noDta;
                    if (PageName.equals("GR") && model.getTransTypenew().equals("BBFGR")) {
//                        TempBuyBackReturnBatchTableAdapter.deleteByItemId(model.getItemId(), PageName, model.getInvoiceNo(), "BBFGR",model.getPrn_trn_id());
                        TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(model.getPrm_id(), PageName, model.getInvoiceNo(), "BBFGR");
                        TempRestrictedReturnTableAdapter.deleteByItemIdByPrmId(model.getPrm_id(), model.getInvoiceNo(), PageName);
                        TempRestrictedReturnBatchTableAdapter.deleteByItemIdPrmId(model.getPrm_id(), PageName, model.getInvoiceNo());
                    } else if (PageName.equals("BR") && model.getTransTypenew().equals("BBFBR")) {
//                        TempBuyBackReturnBatchTableAdapter.deleteByItemId(model.getItemId(), PageName, model.getInvoiceNo(), "BBFBR",model.getPrn_trn_id());
                        TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(model.getPrm_id(), PageName, model.getInvoiceNo(), "BBBGR");
                        TempRestrictedReturnTableAdapter.deleteByItemIdByPrmId(model.getPrm_id(), model.getInvoiceNo(), PageName);
                        TempRestrictedReturnBatchTableAdapter.deleteByItemIdPrmId(model.getPrm_id(), PageName, model.getInvoiceNo());
                    } else {
                        TempRestrictedReturnBatchTableAdapter.deleteByItemId(model.getItemId(), PageName, model.getInvoiceNo());
                        TempRestrictedReturnBatchTableAdapter.deleteByItemIdPrmId(model.getPrm_id(), PageName, model.getInvoiceNo());
                        TempRestrictedReturnTableAdapter.deleteByItemIdByPrmId(model.getPrm_id(), model.getInvoiceNo(), PageName);
                        if (PageName.equals("GR"))
                            TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(model.getPrm_id(), PageName, model.getInvoiceNo(), "BBFGR");
                        else
                            TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(model.getPrm_id(), PageName, model.getInvoiceNo(), "BBFBR");

                    }


                    if (PageName.equals("GR") && model.getTransTypenew().equals("BBFGR")) {

                        noDta = TempBuyBackReturnBatchTableAdapter.isNoData(model.getItemId(), model.getInvoiceNo(), model.getSpec(), PageName, "BBFGR",model.getPrm_id());
                        if (noDta) {
                            TempRestrictedReturnTableAdapter.deleteByItemIdByPrmId(model.getPrm_id(), model.getInvoiceNo(), PageName);
                            TempRestrictedReturnBatchTableAdapter.deleteByItemIdPrmId(model.getPrm_id(), PageName, model.getInvoiceNo());
                        }
                    } else if (PageName.equals("BR") && model.getTransTypenew().equals("BBFBR")) {
                        noDta = TempBuyBackReturnBatchTableAdapter.isNoData(model.getItemId(), model.getInvoiceNo(), model.getSpec(), PageName, "BBFBR",model.getPrm_id());
                        if (noDta) {
                            TempRestrictedReturnTableAdapter.deleteByItemIdByPrmId(model.getPrm_id(), model.getInvoiceNo(),PageName);
                            TempRestrictedReturnBatchTableAdapter.deleteByItemIdPrmId(model.getPrm_id(), PageName, model.getInvoiceNo());
                        }
                    } else {
                        noDta = TempRestrictedReturnBatchTableAdapter.isNoData(model.getItemId(), model.getInvoiceNo(), model.getSpec(), PageName);
                        if (noDta) {
                            TempRestrictedReturnTableAdapter.deleteByItemId(model.getItemId(), model.getInvoiceNo(), model.getSpec(), PageName, PageName);
                        }

                        boolean allNoData;
                        allNoData = TempRestrictedReturnTableAdapter.isNoDataBuy(model.getItemId(), model.getInvoiceNo(), PageName, PageName, model.getPrm_id());
                        if (allNoData)
                            if (PageName.equals("GR")) {
                                TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(model.getPrm_id(), PageName, model.getInvoiceNo(), "BBFGR");
//                                TempRestrictedReturnTableAdapter.deleteByItemIdBuy(model.getInvoiceNo(),PageName, "BBFGR", model.getPrn_trn_id());
                                TempRestrictedReturnTableAdapter.deleteByItemIdByPrmId(model.getPrm_id(), model.getInvoiceNo(), PageName);
                                TempRestrictedReturnTableAdapter.deleteByItemIdByPrmId(model.getPrm_id(), model.getInvoiceNo(), PageName);

                            } else if (PageName.equals("BR")) {
                                TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(model.getPrm_id(), PageName, model.getInvoiceNo(), "BBFBR");
//                                TempRestrictedReturnTableAdapter.deleteByItemIdBuy(model.getInvoiceNo(),PageName, "BBFBR", model.getPrn_trn_id());
                                TempRestrictedReturnTableAdapter.deleteByItemIdByPrmId(model.getPrm_id(), model.getInvoiceNo(), PageName);
                                TempRestrictedReturnTableAdapter.deleteByItemIdByPrmId(model.getPrm_id(), model.getInvoiceNo(), PageName);

                            }


                    }

                } else {
                    if (PageName.equals("GR") && model.getTransTypenew().equals("BBFGR")) {
                        TempRestrictedReturnTableAdapter.deleteByItemIdPrm(model.getItemId(), model.getInvoiceNo(), model.getSpec(), PageName, "BBFGR",model.getPrm_id());
                        TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(model.getPrm_id(), PageName, model.getInvoiceNo(), "BBFGR");
                        TempRestrictedReturnBatchTableAdapter.deleteByItemId(model.getItemId(), PageName, model.getInvoiceNo());
                        TempRestrictedReturnTableAdapter.deleteByItemIdByPrmId(model.getPrm_id(), model.getInvoiceNo(), PageName);
                    } else if (PageName.equals("BR") && model.getTransTypenew().equals("BBFBR")) {
                        TempRestrictedReturnTableAdapter.deleteByItemIdPrm(model.getItemId(), model.getInvoiceNo(), model.getSpec(), PageName, "BBFBR",model.getPrm_id());
                        TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(model.getPrm_id(), PageName, model.getInvoiceNo(), "BBFBR");
                        TempRestrictedReturnTableAdapter.deleteByItemIdByPrmId(model.getPrm_id(), model.getInvoiceNo(), PageName);
                        TempRestrictedReturnBatchTableAdapter.deleteByItemId(model.getItemId(), PageName, model.getInvoiceNo());
                    } else {
                        TempRestrictedReturnTableAdapter.deleteByItemId(model.getItemId(), model.getInvoiceNo(), model.getSpec(), PageName, PageName);
                        TempRestrictedReturnBatchTableAdapter.deleteByItemIdPrmId(model.getPrm_id(), PageName, model.getInvoiceNo());
                        TempRestrictedReturnTableAdapter.deleteByItemIdByPrmId(model.getPrm_id(), model.getInvoiceNo(), PageName);
                        if (PageName.equals("GR"))
                            TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(model.getPrm_id(), PageName, model.getInvoiceNo(), "BBFGR");
                        else
                            TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(model.getPrm_id(), PageName, model.getInvoiceNo(), "BBFBR");

                        boolean allNoData;
                        allNoData = TempRestrictedReturnTableAdapter.isNoDataBuy(model.getItemId(), model.getInvoiceNo(), PageName, PageName, model.getPrm_id());
                        if (allNoData)
                            if (PageName.equals("GR")) {
                                TempRestrictedReturnTableAdapter.deleteByItemIdBuy(model.getInvoiceNo(), PageName, "BBFGR", model.getPrm_id());
                                TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(model.getPrm_id(), PageName, model.getInvoiceNo(), "BBFGR");
                                TempRestrictedReturnBatchTableAdapter.deleteByItemId(model.getItemId(), PageName, model.getInvoiceNo());

                            } else if (PageName.equals("BR")) {
                                TempRestrictedReturnTableAdapter.deleteByItemIdBuy(model.getInvoiceNo(), PageName, "BBFBR", model.getPrm_id());
                                TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(model.getPrm_id(), PageName, model.getInvoiceNo(), "BBFBR");
                                TempRestrictedReturnBatchTableAdapter.deleteByItemId(model.getItemId(), PageName, model.getInvoiceNo());
                            }
                    }
                }

//                TempRestrictedReturnBatchTableAdapter.deleteByItemId(model.getItemId(),PageName);
//                TempRestrictedReturnTableAdapter.deleteByItemId(model.getItemId(),model.getTransTypenew(),model.getInvoiceNo());
                if(model.getTransTypenew().equals("GR"))
                {
                    transtype = "SL";
                }else{
                    transtype = "FG";
                }
                if(model.getSpec().equals("S"))
                {
                    RRTempInvoiceBatchTableAdapter.UpdateCheckedcancelStatus(model.getItemId(),"N",model.getInvoiceNo(),transtype);
                }else if(model.getSpec().equals("Y"))
                {
                    ArrayList<BatchArrayListInvoice> temp = RRTempInvoiceBatchTableAdapter.getAllBatchDataN(
                            model.getItemId(),
                            model.getInvoiceNo(),
                            "Y",
                            customer_id,
                            model.getTransactionType()
                    );
                    HashMap<String, Integer> batchQtyMap = new HashMap<>();

                    for (BatchArrayListInvoice batch : temp) {

                        String batchCode = batch.getBatch_Code();
                        double delQty = Double.parseDouble(batch.getDelQty());
                        double batchQty = Double.parseDouble(batch.getBatchQty());
                        double newdel = delQty + batchQty;
                        RRTempInvoiceBatchTableAdapter.UpdateCheckedcancelBatchStatus(model.getItemId(),model.getInvoiceNo(),transtype, String.valueOf(newdel),batchCode);

                    }
                }

                try {
                    int k = itemList.size();
                    int a[];
                    String s1 = "";
                    for (int i = k - 1; i >= 0; i--) {
                        try {
                            if (itemList.get(i).getPrn_trn_id().equals(holder.tvprntrnid.getText().toString())
                                    && !itemList.get(i).getPrm_id().equals("0")) {
                                if (s1.equals("")) {
                                    s1 = String.valueOf(i);
                                } else {
                                    s1 = s1 + "," + String.valueOf(i);
                                }
                                //sales_details.remove(i);
                            }
                        }
                        catch (Exception ex) {

                        }

                    }

                    if (s1.equals("")) {
                        itemList.remove(position);
                        notifyItemRemoved(position);
                        notifyItemRangeChanged(position, itemList.size());
                        listener.cancel(position,holder.tvprntrnid.getText().toString(),1);

                    }
                    else
                    {
                        String[] namesList = s1.split(",");
                        for (String name : namesList) {
                            itemList.remove(Integer.parseInt(name));
                            notifyItemRemoved(Integer.parseInt(name));
                            notifyItemRangeChanged(Integer.parseInt(name), itemList.size());
                            listener.cancel(Integer.parseInt(name), holder.tvprntrnid.getText().toString(), 2);
                        }
                    }

//                TempBuyBackReturnBatchTableAdapter.deleteByItemId(model.getItemId(),PageName);
            }

            catch (Exception ex) {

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

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public int getItemCount() {  return itemList.size(); }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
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

    public static class ViewHolderItem extends RecyclerView.ViewHolder {

        TextView tvItemCode,tvprntrnid,tvItemName,tvInvoiceNo,tvReason,tvCaseQty,tvPieceQty,tvAmount,tvCsPrice,tvPcPrice,tvVat,
                tvHUOM, tvHUOM_ID, tvLUOM,tvLUOM_ID,tvImageAdded,tvBatch,tvHUomName,tvLUomName,tvApprovalStatus,tvApprovalReason,tvApprovalReasonLabel;
        ImageView ivCancel;
        RelativeLayout rlReturnAdapter;
        ExpandableLayout expandableLayout;
        View view1;


        public ViewHolderItem(@NonNull View itemView, Context context) {
            super(itemView);

            tvImageAdded = itemView.findViewById(R.id.tv_image_added_caption);

            tvItemCode = itemView.findViewById(R.id.tv_item_code);
            tvItemName = itemView.findViewById(R.id.tv_item_return_adapter);
            tvInvoiceNo = itemView.findViewById(R.id.tv_invoice_qty_return_adapter);
            tvReason = itemView.findViewById(R.id.tv_reason_qty_return_adapter);
            tvCaseQty = itemView.findViewById(R.id.tv_cs_qty_return_adapter);
            tvHUOM = itemView.findViewById(R.id.tv_cs);
            tvHUOM_ID = itemView.findViewById(R.id.tv_huomid);
            tvLUOM = itemView.findViewById(R.id.tv_pc);
            tvLUOM_ID = itemView.findViewById(R.id.tv_luomid);
            tvCaseQty = itemView.findViewById(R.id.tv_cs_qty_return_adapter);
            tvPieceQty = itemView.findViewById(R.id.tv_pc_qty_return_adapter);
            tvAmount = itemView.findViewById(R.id.tv_amount_return_adapter);
            ivCancel = itemView.findViewById(R.id.iv_cancel_return_adapter);
            rlReturnAdapter = itemView.findViewById(R.id.rl_return_adapter);
            expandableLayout = itemView.findViewById(R.id.expandable_layout_return_adapter);
            tvCsPrice = itemView.findViewById(R.id.tv_cs_price_value_return_adapter);
            tvPcPrice = itemView.findViewById(R.id.tv_pc_price_value_return_adapter);
            tvVat = itemView.findViewById(R.id.tv_vat_return_adapter);
            tvprntrnid = itemView.findViewById(R.id.tv_prn_trn_id);
            tvBatch = itemView.findViewById(R.id.tv_batch_loadin_details_adapter);
            tvHUomName = itemView.findViewById(R.id.tv_cs_price_return_adapter);
            tvLUomName = itemView.findViewById(R.id.tv_pc_price_return_adapter);
            tvApprovalStatus = itemView.findViewById(R.id.tv_approval_status);
            tvApprovalReason = itemView.findViewById(R.id.tv_approval_remark);
            tvApprovalReasonLabel = itemView.findViewById(R.id.tv_approval_reason_label_return_adapter);
            view1 = itemView.findViewById(R.id.view1);


            //font
            tvItemCode.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tvItemName.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            tvVat.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvAmount.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvCaseQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvPieceQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));


        }
    }
}
