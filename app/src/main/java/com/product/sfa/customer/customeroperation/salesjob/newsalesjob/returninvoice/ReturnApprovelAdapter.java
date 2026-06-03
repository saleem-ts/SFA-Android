package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;


import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;

import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;

import net.cachapa.expandablelayout.ExpandableLayout;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class ReturnApprovelAdapter extends RecyclerView.Adapter<ReturnApprovelAdapter.ViewHolderItem> implements
        CustomAlertDialogOld.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<ReturnArrayList> itemList;
    String PageName;
    LanguageManager languageManager;

    public ReturnApprovelAdapter(Context cContext, ArrayList<ReturnArrayList> itemList,String PageName) {
        this.cContext = cContext;
        ReasonTableAdapter.init(cContext);
        this.itemList = itemList;
        this.PageName = PageName;
        languageManager=new LanguageManager(cContext);
//        this.listener = (ApprovalListener) cContext;
        TempOpenReturnBatchTableAdapter.init(cContext);
        TempRestrictedReturnBatchTableAdapter.init(cContext);
        ReasonTableAdapter.init(cContext);

    }

    @Override
    public ReturnApprovelAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_return_approvel, parent, false);

        return new ReturnApprovelAdapter.ViewHolderItem(view, cContext);
    }

    @Override
    public void onBindViewHolder(ReturnApprovelAdapter.@NonNull ViewHolderItem holder, int position) {
        final ReturnArrayList model = itemList.get(position);
        try {

            holder.tvItemCode.setText(model.getItemCode());
            holder.tvitemname.setText(model.getItemName());
            String spec = model.getSpec();
            if ("Y".equals(spec)) {
                holder.tvbatch.setVisibility(View.VISIBLE);
            } else if ("S".equals(spec)) {
                holder.tvbatch.setVisibility(View.VISIBLE);
                holder.tvbatch.setText(cContext.getResources().getString(R.string.serial));
                holder.tvbatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
            } else {
                holder.tvbatch.setVisibility(View.GONE);
            }

            holder.tvReason.setText(model.getReason());
            holder.tvCaseQty.setText(model.getCaseQty());
            holder.tvPieceQty.setText(model.getPieceQty());
            // holder.tvAmount.setText(model.getAmount());
            String sellingPrice = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getAmount()));

            holder.tvAmount.setText("-" + sellingPrice);
            holder.tvCsPrice.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(decimalFormate(model.getCasePrice()))));
            holder.tvPcPrice.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(decimalFormate(model.getPiecePrice()))));
            holder.tvHUOM.setText(model.getH_uom_name());
            holder.tvHUOM_ID.setText(model.getH_uom_id());
            holder.tvLUOM.setText(model.getL_uom_name());
            holder.tvLUOM_ID.setText(model.getL_uom_id());
            holder.tvHuomPriceName.setText(model.getH_uom_name() + " Price : ");
            holder.tvLuomPriceName.setText(model.getL_uom_name() + " Price : ");

            if (model.getIsVatEnabled().equals("Y")) {
                Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                        (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                Double vat = (Double.parseDouble(model.getVatPercentage()) / 100) * total;
                holder.tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat));
            } else {
                holder.tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
            }
            if (model.getApprovalStatus().equals("A")) {
                holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.approved));
                holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
                holder.tvApprovalReason.setVisibility(View.VISIBLE);
                holder.tvApprovalReasonLabel.setVisibility(View.VISIBLE);
                if (languageManager.getLang().equals("en"))
                    holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleReasonName(model.getApprovalReasonId()));
                else
                    holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleArabicReasonName(model.getApprovalReasonId()));


            } else if (model.getApprovalStatus().equals("R")) {
                holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.rejected));
                holder.tvCaseQty.setText("0");
                holder.tvPieceQty.setText("0");
                holder.tvAmount.setText("-" + "0.00");
                model.setCaseQty("0");
                model.setPieceQty("0");
                model.setVatPercentage("0.0");
                model.setCasePrice("0.0");
                model.setPiecePrice("0.0");
                holder.tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                holder.tvCsPrice.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                holder.tvPcPrice.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                holder.tvApprovalReason.setVisibility(View.VISIBLE);
                holder.tvApprovalReasonLabel.setVisibility(View.VISIBLE);
                if (languageManager.getLang().equals("en")) {
                    holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleReasonName(model.getApprovalReasonId()));
                } else {
                    holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleArabicReasonName(model.getApprovalReasonId()));
                }
                holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
                if ((model.getSpec().equals("Y") || model.getSpec().equals("S")) && model.getRetType().equals("RE")) {
                    TempRestrictedReturnBatchTableAdapter.deleteBatch(model.getItemId(), model.getRet_Invoice_No(), PageName, model.getSpec());
                } else if ((model.getSpec().equals("Y") || model.getSpec().equals("S")) && model.getRetType().equals("OP")) {
                    TempOpenReturnBatchTableAdapter.deleteBatch(model.getItemId(), PageName, model.getSpec());
                }
            } else {
                holder.tvApprovalStatus.setVisibility(View.GONE);
                holder.tvApprovalReason.setVisibility(View.GONE);
                holder.tvApprovalReasonLabel.setVisibility(View.GONE);
            }
//        holder.tvVat.setText(String.format("%.2f", vat));
            model.setVat(holder.tvVat.getText().toString());
//        if(model.l_uom_name.equals("-")){
//            holder.tvLuomPriceName.setVisibility(View.GONE);
//            holder.tvPcPrice.setVisibility(View.GONE);
//        }
//        else {
//            holder.tvLuomPriceName.setVisibility(View.VISIBLE);
//            holder.tvPcPrice.setVisibility(View.VISIBLE);
//        }

//        holder.rlReturnAdapter.setOnClickListener(view -> {
//            if (model.getApprovalStatus().equals("A")) {
//                listener.ApprovalData(position);
//            }
//
//        });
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
    public int getItemCount() {  return itemList.size(); }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {

        TextView tvprntrnid,tvItemCode,tvReason,tvCaseQty,tvPieceQty,tvAmount,tvCsPrice,tvPcPrice,tvVat,
                tvHUOM, tvHUOM_ID, tvLUOM,tvLUOM_ID,tvHuomPriceName,tvLuomPriceName,tvApprovalStatus,tvApprovalReason,tvApprovalReasonLabel;
        ImageView ivCancel;
         TextView tvbatch,tvitemname;

        RelativeLayout rlReturnAdapter;
        ExpandableLayout expandableLayout;

        public ViewHolderItem(@NonNull View itemView, Context context) {
            super(itemView);


            tvItemCode = itemView.findViewById(R.id.tv_item_code);
            tvReason = itemView.findViewById(R.id.tv_reason_adapter);
            tvCaseQty = itemView.findViewById(R.id.tv_cs_qty_return_adapter);
            tvHUOM = itemView.findViewById(R.id.tv_cs);
            tvApprovalStatus = itemView.findViewById(R.id.tv_status_return_adapter);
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
            tvHuomPriceName = itemView.findViewById(R.id.tv_cs_price_return_adapter);
            tvLuomPriceName = itemView.findViewById(R.id.tv_pc_price_return_adapter);
            tvApprovalReason = itemView.findViewById(R.id.tv_reason_qty_return_adapter);
            tvApprovalReasonLabel = itemView.findViewById(R.id.tv_reason_label_return_adapter);
            tvitemname = itemView.findViewById(R.id.tv_item_return_adapter);
            tvbatch = itemView.findViewById(R.id.tv_batch_loadin_details_adapter);

        }
    }

    private String decimalFormate(String str){
        if(str.contains(".")) {

            String[] namesList = str.split("\\.");
            if (namesList.length != 1) {

                if (namesList[0] == null) {

                    return "0" + str;

                } else {

                    if (namesList[0].equals("")) {
                        return "0" + str;
                    } else {
                        return str;
                    }
                }
            } else {
                return str;
            }
        }
        return str;
    }


}
