package com.product.sfa.actionhistory.salesjob.salesjobdetail;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class InvoiceDetailsAHAdapter extends RecyclerView.Adapter<InvoiceDetailsAHAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<SalesDetailDataModel> summaryList;
    String pKey;

    public InvoiceDetailsAHAdapter(Context cContext, ArrayList<SalesDetailDataModel> summaryList, String pKey) {
        this.cContext = cContext;
        this.summaryList = summaryList;
        this.pKey = pKey;
        ItemsUOMTableAdapter.init(cContext);
    }

    public ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.invoice_details_adapter, parent, false);
        return new ViewHolderItem(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(InvoiceDetailsAHAdapter.@NonNull ViewHolderItem holder, int position) {

        final SalesDetailDataModel model = summaryList.get(position);

        holder.tvitemName.setText(model.getItm_name());
        holder.tvItemCode.setText(model.getItm_code());
        holder.tvUpcNo.setText(model.getUpc());
        if(model.getTransactionType().equals("GR") || model.getTransactionType().equals("BR") )
        {
            holder.tvInvoiceType.setText(model.getTransactionType()+"-"+model.getRetType());
        }
        else {
            holder.tvInvoiceType.setText(model.getTransactionType());
        }
        holder.tvCasePrice.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getCasePrice())));

      //  holder.tvCasePrice.setText(model.getCasePrice());
        holder.tvpiecePrice.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getPiecePrice())));

     //   holder.tvpiecePrice.setText(model.getPiecePrice());
        holder.tvCaseQty.setText(model.getCaseQty());
        holder.tvCaseUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getSelectedHigherUom()));
        holder.tvPieceQty.setText(model.getPieceQty());
        holder.tvPieceUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getSelectedLowerUom()));
        Double total = Double.parseDouble(model.getLineTotal());
        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",total));
        Double vat = (Double.parseDouble(model.getVatPercent()) / 100) * total;
        holder.tvVat.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", vat));
        if(model.getSelectedHigherUom().equals("0")){
            holder.tvCaseUom.setText("-");
        }

        if(model.getSelectedLowerUom().equals("0")){
            holder.tvPieceUom.setText("-");
        }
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


        holder.rlInvoiceSummary.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {
                    if (model.getSpec().equals("Y") ) {
                        Intent intent = new Intent(cContext, InvoiceBatchAHActivity.class);
                        intent.putExtra("ItemId", model.getItmId());
                        intent.putExtra("ItemName", model.getItm_name());
                        intent.putExtra("ItemCode", model.getItm_code());
                        intent.putExtra("spec", model.getSpec());
                        intent.putExtra("ItemDesc", "");
                        intent.putExtra("Type", model.getTransactionType());
                        intent.putExtra("dspId", "");
                        intent.putExtra("weighingItem", RouteItemsTableAdapter.getWeighingItem(model.getItmId()));
                        intent.putExtra("sysHuomName", ItemsUOMTableAdapter.getSingleUomName(model.getSelectedHigherUom()));
                        intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                        intent.putExtra("sysHQty", model.getCaseQty());
                        intent.putExtra("sysLuom", ItemsUOMTableAdapter.getSingleUomName(model.getSelectedLowerUom()));
                        intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                        intent.putExtra("sysLQty", model.getPieceQty());

                        intent.putExtra("isPage", "summary");
                        intent.putExtra("ApprovalStatus", "");
                        intent.putExtra("lineNumber", "");
                        intent.putExtra("reasonId", "0");
                        intent.putExtra("headId", pKey);
                        intent.putExtra("retInvoiceNumber", model.getRet_Invoice_No());
                        intent.putExtra("retType", model.getRetType());
                        cContext.startActivity(intent);
                        //intent.putExtra("status",model.getStatus());
                    }
                  else if (model.getSpec().equals("S")) {
                        Intent intent = new Intent(cContext, InvoiceSerialActionActivity.class);
                        intent.putExtra("ItemId", model.getItmId());
                        intent.putExtra("ItemName", model.getItm_name());
                        intent.putExtra("ItemCode", model.getItm_code());
                        intent.putExtra("spec", model.getSpec());
                        intent.putExtra("ItemDesc", "");
                        intent.putExtra("Type", model.getTransactionType());
                        intent.putExtra("dspId", "");
                        intent.putExtra("weighingItem", "");
                        intent.putExtra("sysHuomName", ItemsUOMTableAdapter.getSingleUomName(model.getSelectedHigherUom()));
                        intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                        intent.putExtra("sysHQty", model.getCaseQty());
                        intent.putExtra("sysLuom", ItemsUOMTableAdapter.getSingleUomName(model.getSelectedLowerUom()));
                        intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                        intent.putExtra("sysLQty", model.getPieceQty());

                        intent.putExtra("isPage", "summary");
                        intent.putExtra("ApprovalStatus", "");
                        intent.putExtra("lineNumber", "");
                        intent.putExtra("reasonId", "0");
                        intent.putExtra("headId", pKey);
                        intent.putExtra("retInvoiceNumber", model.getRet_Invoice_No());
                        intent.putExtra("retType", model.getRetType());
                        cContext.startActivity(intent);
                        //intent.putExtra("status",model.getStatus());
                    }


                }
            }
        });

    }

    @Override
    public int getItemCount() {
        return summaryList.size();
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