package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;


import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customerprofile.CustomerProfileActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnbatch.OpenReturnBatchActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnserial.OpenReturnSerialActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import net.cachapa.expandablelayout.ExpandableLayout;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class ReturnNewAdapter extends RecyclerView.Adapter<ReturnNewAdapter.ViewHolderItem>implements
        CustomAlertDialogOld.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<ReturnArrayList> itemList;
    NewPreviousReturnListener listener;
    String customer_id,payment_type,PageName;




    public ReturnNewAdapter(Context cContext, ArrayList<ReturnArrayList> itemList,String customer_id,String payment_type,String PageName) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.customer_id = customer_id;
        this.payment_type = payment_type;
        this.PageName = PageName;
        this.listener = (NewPreviousReturnListener) cContext;
        RouteItemsTableAdapter.init(cContext);
        TempOpenReturnBatchTableAdapter.init(cContext);
        TempReturnListTableAdapter.init(cContext);

    }

    @Override
    public ReturnNewAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_new_adapter, parent, false);

        return new ReturnNewAdapter.ViewHolderItem(view, cContext);
    }

    @TargetApi(Build.VERSION_CODES.M)
    @SuppressLint("ResourceType")
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder( ReturnNewAdapter.ViewHolderItem holder, int position) {
        final ReturnArrayList model = itemList.get(position);
        try {
            if (model.getAmount().equals("0.00")) {
                holder.tvItemName.setTextColor(Color.RED);
//            holder.tvInvoiceNo.setTextColor(Color.RED);
                holder.tvReason.setTextColor(Color.RED);
            } else {
                holder.tvItemName.setTextColor(Color.BLACK);
//            holder.tvInvoiceNo.setTextColor(Color.BLACK);
                holder.tvReason.setTextColor(Color.BLACK);

            }
            holder.tvItemName.setText(model.getItemName());
            holder.tvprd_code.setText(RouteItemsTableAdapter.getSingleItemCode(model.getItemId()));
//        holder.tvInvoiceNo.setText(model.getInvoiceNo());
            holder.tvReason.setText(model.getReason());
            holder.tvCaseQty.setText(model.getCaseQty());
            holder.tvPieceQty.setText(model.getPieceQty());
            //holder.tvAmount.setText(model.getAmount());
            String sellingPrice = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getAmount()));

            holder.tvAmount.setText("-" + sellingPrice);
            holder.tvHUOM.setText(model.getH_uom_name());
            holder.tvHUOM_ID.setText(model.getH_uom_id());
            holder.tvLUOM.setText(model.getL_uom_name());
            holder.tvLUOM_ID.setText(model.getL_uom_id());
            holder.tvHuomPriceName.setText(model.getH_uom_name() + " " + cContext.getResources().getString(R.string.Price_colon));
            holder.tvLuomPriceName.setText(model.getL_uom_name() + " " + cContext.getResources().getString(R.string.Price_colon));
            holder.tvCsPrice.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(decimalFormate(model.getCasePrice()))));
            holder.tvPcPrice.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(decimalFormate(model.getPiecePrice()))));
            if (("Y").equals(model.getHuomChange())) {
                holder.tvHuomPriceName.setTextColor(cContext.getColor(R.color.red_three));
                holder.tvCsPrice.setTextColor(cContext.getColor(R.color.red_three));
            }
            if (("Y").equals(model.getLuomChange())) {
                holder.tvLuomPriceName.setTextColor(cContext.getColor(R.color.red_three));
                holder.tvPcPrice.setTextColor(cContext.getColor(R.color.red_three));
            }
            try {
                int caseQty = Integer.parseInt(model.getCaseQty());
                int pieceQty = Integer.parseInt(model.getPieceQty());

                if (caseQty > 0) {
                    holder.tvHuomPriceName.setVisibility(View.VISIBLE);
                    holder.tvCsPrice.setVisibility(View.VISIBLE);
                } else {
                    holder.tvHuomPriceName.setVisibility(View.GONE);
                    holder.tvCsPrice.setVisibility(View.GONE);
                }

                if (pieceQty > 0) {
                    holder.tvLuomPriceName.setVisibility(View.VISIBLE);
                    holder.tvPcPrice.setVisibility(View.VISIBLE);
                } else {
                    holder.tvLuomPriceName.setVisibility(View.GONE);
                    holder.tvPcPrice.setVisibility(View.GONE);
                }
            } catch (NumberFormatException e) {
                // handle invalid numbers safely: hide the views
                holder.tvHuomPriceName.setVisibility(View.GONE);
                holder.tvCsPrice.setVisibility(View.GONE);
                holder.tvLuomPriceName.setVisibility(View.GONE);
                holder.tvPcPrice.setVisibility(View.GONE);
            }

            holder.tvprntrnid.setText(model.getPrn_trn_id());
            if (!(model.getItem_img() == null)) {
                holder.tvImageAdded.setVisibility(View.VISIBLE);
            } else {
                holder.tvImageAdded.setVisibility(View.GONE);
            }

            if ("R".equals(model.getIs_Approved())) {
                holder.tvStatus.setVisibility(View.VISIBLE);
                String Pricewithoutchange = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getTotAmt_NoPriceChange()));

                holder.tvAmount.setText("-" + Pricewithoutchange);
                holder.tvHuomPriceName.setTextColor(cContext.getColor(R.color.grey_four));
                holder.tvCsPrice.setTextColor(cContext.getColor(R.color.grey_four));
                holder.tvLuomPriceName.setTextColor(cContext.getColor(R.color.grey_four));
                holder.tvPcPrice.setTextColor(cContext.getColor(R.color.grey_four));
            }
            if (model.getSpec().equals("Y")) {
                holder.tvBatch.setVisibility(View.VISIBLE);
                holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
                holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
                holder.tvBatch.setText(R.string.batch);
            } else if (model.getSpec().equals("S")) {
                holder.tvBatch.setVisibility(View.VISIBLE);
                holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
                holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
                holder.tvBatch.setText(R.string.serial);
            } else {
                holder.tvBatch.setVisibility(View.GONE);
            }


            if (model.getIsVatEnabled().equals("Y")) {
                Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                        (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                Double vat = (Double.parseDouble(model.getVatPercentage()) / 100) * total;
                holder.tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat));
            } else {
                holder.tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
            }
//        holder.tvVat.setText(String.format("%.2f", vat));
            model.setVat(holder.tvVat.getText().toString());
            holder.rlReturnAdapter.setOnClickListener(view -> {
                if (model.getSpec().equals("Y")) {
                    Intent intent = new Intent(cContext, OpenReturnBatchActivity.class);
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
                    intent.putExtra("weighingItem", model.getWeighing_item());
                    intent.putExtra("page", "returnAdapter");
                    intent.putExtra("PageName", PageName);
                    cContext.startActivity(intent);
                } else if (model.getSpec().equals("S")) {
                    Intent intent = new Intent(cContext, OpenReturnSerialActivity.class);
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
                    intent.putExtra("weighingItem", model.getWeighing_item());
                    intent.putExtra("higherReturnPrice", model.getCasePrice());
                    intent.putExtra("weighingItem", model.getWeighing_item());
                    intent.putExtra("page", "returnAdapter");
                    intent.putExtra("PageName", PageName);
                    cContext.startActivity(intent);
                }

            });
            holder.tvImageAdded.setOnClickListener(view -> {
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
                    TempOpenReturnBatchTableAdapter.deleteByItemId(model.getItemId(), PageName, model.getSpec());
                    TempReturnListTableAdapter.deleteByItemId(model.getItemId(), model.getSpec(), PageName);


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

    private String decimalFormate(String str){
        try {
            if (str.contains(".")) {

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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
        return str;
    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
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

        TextView tvprd_code,tvInvoiceNo,tvprntrnid,tvItemName,tvReason,tvCaseQty,tvPieceQty,tvAmount,tvCsPrice,tvPcPrice,tvVat,
                tvHUOM, tvHUOM_ID, tvLUOM,tvLUOM_ID,tvHuomPriceName,tvLuomPriceName,tvImageAdded,tvBatch,tvStatus;
        ImageView ivCancel;
        RelativeLayout rlReturnAdapter;
        ExpandableLayout expandableLayout;

        public ViewHolderItem(@NonNull View itemView, Context context) {
            super(itemView);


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
            tvHuomPriceName = itemView.findViewById(R.id.tv_cs_price_return_adapter);
            tvLuomPriceName = itemView.findViewById(R.id.tv_pc_price_return_adapter);
            tvImageAdded = itemView.findViewById(R.id.tv_image_added_caption);
            tvprd_code = itemView.findViewById(R.id.tv_item_code);
            tvBatch = itemView.findViewById(R.id.tv_batch_loadin_details_adapter);
            tvStatus = itemView.findViewById(R.id.tv_status_return_adapter);


            //font
            tvprd_code.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tvItemName.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            tvVat.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvAmount.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvCaseQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvPieceQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));


        }
    }
}

