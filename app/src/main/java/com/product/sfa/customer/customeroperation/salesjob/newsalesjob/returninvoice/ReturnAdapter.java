package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;


import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.fontsettings.FontSharedPref;

import net.cachapa.expandablelayout.ExpandableLayout;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class ReturnAdapter extends RecyclerView.Adapter<ReturnAdapter.ViewHolderItem> implements CustomAlertDialogOld.OnAlertButtonClickListeners {

    private Context cContext;
    private ArrayList<ReturnArrayList> itemList;
    NewPreviousReturnListener listener;



    public ReturnAdapter(Context cContext, ArrayList<ReturnArrayList> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.listener = (NewPreviousReturnListener) cContext;

    }


    @Override
    public ReturnAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_adapter, parent, false);

        return new ReturnAdapter.ViewHolderItem(view, cContext);
    }

    @Override
    public void onBindViewHolder(ReturnAdapter.@NonNull ViewHolderItem holder, int position) {
        final ReturnArrayList model = itemList.get(position);
        try {
            if (model.getAmount().equals("0.00")) {
                holder.tvItemName.setTextColor(Color.RED);
                holder.tvInvoiceNo.setTextColor(Color.RED);
                holder.tvReason.setTextColor(Color.RED);
            } else {
                holder.tvItemName.setTextColor(Color.BLACK);
                holder.tvInvoiceNo.setTextColor(Color.BLACK);
                holder.tvReason.setTextColor(Color.BLACK);

            }
            holder.tvItemName.setText(model.getItemName());
            holder.tvInvoiceNo.setText(model.getInvoiceNo());
            holder.tvReason.setText(model.getReason());
            holder.tvCaseQty.setText(model.getCaseQty());
            holder.tvPieceQty.setText(model.getPieceQty());
            //holder.tvAmount.setText(model.getAmount());
            String sellingPrice = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getAmount()));

            holder.tvAmount.setText("-" + sellingPrice);
            holder.tvCsPrice.setText(model.getCasePrice());
            holder.tvPcPrice.setText(model.getPiecePrice());
            holder.tvHUOM.setText(model.getH_uom_name());
            holder.tvHUOM_ID.setText(model.getH_uom_id());
            holder.tvLUOM.setText(model.getL_uom_name());
            holder.tvLUOM_ID.setText(model.getL_uom_id());
            holder.tvprntrnid.setText(model.getPrn_trn_id());

            if (!(model.getItem_img() == null)) {
                holder.tvImageAdded.setVisibility(View.VISIBLE);
            } else {
                holder.tvImageAdded.setVisibility(View.GONE);
            }

            Log.d("case", model.getCaseQty());
            Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                    (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
            Double vat = (Double.parseDouble(model.getVatPercentage()) / 100) * total;
            if (model.getIsVatEnabled().equals("Y")) {
                holder.tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat));
            }
//        holder.tvVat.setText(String.format("%.2f", vat));
            model.setVat(holder.tvVat.getText().toString());
            holder.rlReturnAdapter.setOnClickListener(view -> {
//            holder.expandableLayout.toggle();
                listener.PopUp(position);

            });
            holder.ivCancel.setOnClickListener(v -> {

                //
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
                        } catch (Exception ex) {

                        }

                    }

                    if (s1.equals("")) {
                        itemList.remove(position);
                        notifyItemRemoved(position);
                        notifyItemRangeChanged(position, itemList.size());
                        listener.cancel(position, holder.tvprntrnid.getText().toString(), 1);

                    } else {
                        String[] namesList = s1.split(",");
                        for (String name : namesList) {
                            itemList.remove(Integer.parseInt(name));
                            notifyItemRemoved(Integer.parseInt(name));
                            notifyItemRangeChanged(Integer.parseInt(name), itemList.size());
                            listener.cancel(Integer.parseInt(name), holder.tvprntrnid.getText().toString(), 2);
                        }
                    }
                } catch (Exception ex) {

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

        TextView tvprntrnid,tvItemName,tvInvoiceNo,tvReason,tvCaseQty,tvPieceQty,tvAmount,tvCsPrice,tvPcPrice,tvVat,
                tvHUOM, tvHUOM_ID, tvLUOM,tvLUOM_ID,tvImageAdded;
        ImageView ivCancel;
        RelativeLayout rlReturnAdapter;
        ExpandableLayout expandableLayout;

        public ViewHolderItem(@NonNull View itemView, Context context) {
            super(itemView);

            tvImageAdded = itemView.findViewById(R.id.tv_image_added_caption);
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

            //font
          //  itmCode.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tvItemName.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            tvVat.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvAmount.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvCaseQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvPieceQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));


        }
    }
}