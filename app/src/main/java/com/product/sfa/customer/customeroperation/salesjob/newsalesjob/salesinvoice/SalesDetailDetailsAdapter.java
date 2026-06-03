package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.invoicebatch.InvoiceBatchActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class SalesDetailDetailsAdapter extends RecyclerView.Adapter<SalesDetailDetailsAdapter.ViewHolderItem> implements  CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<SalesDetailDataModel> summaryList;
    String pKey,spec;


    public SalesDetailDetailsAdapter(Context cContext, ArrayList<SalesDetailDataModel> summaryList,String pKey) {
        this.cContext = cContext;
        this.summaryList = summaryList;
        this.pKey = pKey;
        ItemsUOMTableAdapter.init(cContext);
        RouteItemsTableAdapter.init(cContext);
    }

    public SalesDetailDetailsAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.sales_details_adapter, parent, false);
        return new SalesDetailDetailsAdapter.ViewHolderItem(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(SalesDetailDetailsAdapter.@NonNull ViewHolderItem holder, int position) {

        final SalesDetailDataModel model = summaryList.get(position);
        try {
            String spec = RouteItemsTableAdapter.getSpec(model.getItmId());
            holder.tvitemName.setText(model.getItm_name());
            holder.tvItemCode.setText(model.getItm_code());
            holder.tvUpcNo.setText(model.getUpc());
            if (model.getTransactionType().equals("GR") || model.getTransactionType().equals("BR")) {
                holder.tvInvoiceType.setText(model.getTransactionType() + "-" + model.getRetType());
            } else {
                holder.tvInvoiceType.setText(model.getTransactionType());
            }
            holder.tvCasePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getCasePrice())));

            //  holder.tvCasePrice.setText(model.getCasePrice());
            holder.tvpiecePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getPiecePrice())));

            //   holder.tvpiecePrice.setText(model.getPiecePrice());
            holder.tvCaseQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getCaseQty())));

            holder.tvCaseUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getSelectedHigherUom()));
            holder.tvPieceQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getPieceQty())));
            holder.tvPieceUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getSelectedLowerUom()));
            Double total = Double.parseDouble(model.getLineTotal());
            holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
            Double vat = (Double.parseDouble(model.getVatPercent()) / 100) * total;
            holder.tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat));
            if (model.getSelectedHigherUom().equals("0")) {
                holder.tvCaseUom.setText("-");
            }

            if (model.getSelectedLowerUom().equals("0")) {
                holder.tvPieceUom.setText("-");
            }
            if (model.getPieceQty().equals("0")) {
                holder.tvPieceQty.setVisibility(View.GONE);
                holder.tvPieceUom.setVisibility(View.GONE);
                holder.tvpiecePrice.setVisibility(View.GONE);
            }
            if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("Y")) {
                holder.tvBatch.setVisibility(View.VISIBLE);
                holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
                holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
                holder.tvBatch.setText(R.string.batch);
            } else if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("S")) {
                holder.tvBatch.setVisibility(View.VISIBLE);
                holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
                holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
                holder.tvBatch.setText(R.string.serial);
            } else {
                holder.tvBatch.setVisibility(View.GONE);
            }

            holder.rlInvoiceSummary.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (RouteItemsTableAdapter.getSpec(model.getItmId()).equals("Y") || RouteItemsTableAdapter.getSpec(model.getItmId()).equals("S")) {
                            Intent intent = new Intent(cContext, InvoiceBatchActivity.class);
                            intent.putExtra("ItemId", model.getItmId());
                            intent.putExtra("ItemName", model.getItm_name());
                            intent.putExtra("ItemCode", model.getItm_code());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", model.getTransactionType());
                            intent.putExtra("retType", model.getRetType());
                            intent.putExtra("dspId", "");
                            intent.putExtra("weighingItem", "");
                            intent.putExtra("sysHuomName", ItemsUOMTableAdapter.getSingleUomName(model.getSelectedHigherUom()));
                            intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                            intent.putExtra("sysHQty", model.getCaseQty());
                            intent.putExtra("sysLuom", ItemsUOMTableAdapter.getSingleUomName(model.getSelectedLowerUom()));
                            intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                            intent.putExtra("sysLQty", model.getPieceQty());
                            intent.putExtra("retInvoiceNumber", model.getRet_Invoice_No());
                            intent.putExtra("spec", spec);

                            intent.putExtra("isPage", "summary");
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("headId", pKey);
                            cContext.startActivity(intent);
                            //intent.putExtra("status",model.getStatus());
                        }


                    }
                }
            });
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

    @Override
    public int getItemCount() {
        return summaryList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvitemName,tvUpcNo,tvLineTotal,tvVat,tvItemCode;
        TextView tvInvoiceType,tvCasePrice,tvpiecePrice;
        TextView tvCaseQty,tvPieceQty,tvCaseUom,tvPieceUom,tvBatch;
        RelativeLayout rlInvoiceSummary;


        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvitemName = itemView.findViewById(R.id.tv_item_name_invoice_details_adapter);
            tvUpcNo = itemView.findViewById(R.id.tv_upc_count_invoice_details_adapter);
            tvLineTotal = itemView.findViewById(R.id.tv_line_total_invoice_details_adapter);
            tvVat = itemView.findViewById(R.id.tv_vat_val_invoice_details_adapter);
            tvInvoiceType = itemView.findViewById(R.id.tv_invoice_type_invoice_details_adapter);
            tvCasePrice = itemView.findViewById(R.id.tv_cs_price_invoice_details_adapter);
            tvpiecePrice = itemView.findViewById(R.id.tv_pc_price_invoice_details_adapter);
            tvCaseQty = itemView.findViewById(R.id.tv_case_qty_invoice_details_adapter);
            tvCaseUom = itemView.findViewById(R.id.tv_cs_invoice_details_adapter);
            tvPieceQty = itemView.findViewById(R.id.tv_piece_qty_invoice_details_adapter);
            tvPieceUom = itemView.findViewById(R.id.tv_pc_invoice_details_adapter);
            rlInvoiceSummary = itemView.findViewById(R.id.rl_invoice_details_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_Item_code_Load_request_adapter);
            tvBatch = itemView.findViewById(R.id.tv_batch_loadin_details_adapter);

        }
    }
    public void updateList(ArrayList<SalesDetailDataModel> list) {
        summaryList = list;
        notifyDataSetChanged();
    }
}
