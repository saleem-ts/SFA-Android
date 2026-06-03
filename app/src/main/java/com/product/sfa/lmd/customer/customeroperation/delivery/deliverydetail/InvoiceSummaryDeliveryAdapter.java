package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class InvoiceSummaryDeliveryAdapter extends RecyclerView.Adapter<InvoiceSummaryDeliveryAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<InvoiceSummaryArrayList> summaryList;

    public InvoiceSummaryDeliveryAdapter(Context cContext, ArrayList<InvoiceSummaryArrayList> summaryList) {
        this.cContext = cContext;
        this.summaryList = summaryList;


    }

    public InvoiceSummaryDeliveryAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.invoice_summary_adapter_delivery, parent, false);
        return new InvoiceSummaryDeliveryAdapter.ViewHolderItem(view,cContext);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(InvoiceSummaryDeliveryAdapter.ViewHolderItem holder, int position) {

        RouteItemsSelUOMTableAdapter.init(cContext);
        final InvoiceSummaryArrayList model = summaryList.get(position);


        holder.tvitemName.setText(model.getItemName());
        holder.tvItemCode.setText(model.getItm_code());
//        holder.tvItemDesc.setText(model.getItemDesc());
        Double tot= Double.parseDouble(model.getLineTotal());
        //holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency()+ " "+ String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",tot));
        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency()+ " "+ String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",tot));
        holder.tvInvoiceType.setText(model.getInvoiceType());
        holder.tvDiscountPercent.setText(StartEndDayProcessSharedPref.getCurrency()+ " "+ String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(model.getDisc_amt())));
        Double finalamt=0.00;
        finalamt=tot-Double.parseDouble(model.getDisc_amt());
        holder.tvFinalAmount.setText(StartEndDayProcessSharedPref.getCurrency()+ " "+ String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",finalamt));


        // holder.tvCasePrice.setText(model.getCasePrice());
        holder.tvCasePrice.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(model.getCasePrice())));

        //holder.tvpiecePrice.setText(model.getPiecePrice());

          if(model.getWeighing_item().equals("Y")){
              holder.tvCaseQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getCaseQty())));
              holder.tvPieceQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getPieceQty())));

          }
          else {
              holder.tvCaseQty.setText(model.getCaseQty());
              holder.tvPieceQty.setText(model.getPieceQty());
          }
        holder.tvHuom.setText(RouteItemsSelUOMTableAdapter.getUomName(model.getItm_id(),model.getHUom()));
        holder.tvLuom.setText(RouteItemsSelUOMTableAdapter.getUomName(model.getItm_id(),model.getLUom()));

        if(model.getPieceQty().equals("0.000") || model.getPieceQty().equals("0.00") || model.getPieceQty().equals("0")){

            holder.tvPieceQty.setVisibility(View.GONE);
            holder.tvpiecePrice.setVisibility(View.GONE);
            holder.tvLuom.setVisibility(View.GONE);
        }
        else {

            holder.tvPieceQty.setVisibility(View.VISIBLE);
            holder.tvpiecePrice.setVisibility(View.VISIBLE);
            holder.tvpiecePrice.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(model.getPiecePrice())));

        }
        if(model.getCaseQty().equals("0.000") || model.getCaseQty().equals("0.00") || model.getCaseQty().equals("0")){
            holder.tvPieceQty.setVisibility(View.GONE);
            holder.tvpiecePrice.setVisibility(View.GONE);
            holder.tvLuom.setVisibility(View.GONE);
            if(model.getWeighing_item().equals("Y")){
                holder.tvCaseQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getPieceQty())));

            }
            else {
                holder.tvCaseQty.setText(model.getPieceQty());
            }
            holder.tvCasePrice.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(model.getPiecePrice())));
            holder.tvHuom.setText(RouteItemsSelUOMTableAdapter.getUomName(model.getItm_id(),model.getLUom()));
        }
        else {

            holder.tvCaseQty.setVisibility(View.VISIBLE);
            holder.tvCasePrice.setVisibility(View.VISIBLE);
            if(model.getWeighing_item().equals("Y"))
            holder.tvCasePrice.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(model.getCasePrice())));
            else
            holder.tvCasePrice.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(model.getPiecePrice())));


        }

        if(holder.tvLuom.getText().equals("0"))
        {
            holder.tvLuom.setText("-");
        }
        if(holder.tvHuom.getText().equals("0")){
            holder.tvHuom.setText("-");
        }
        Double vat= Double.parseDouble(model.getVat());
        holder.tvVat.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",vat));
//        if(model.getEnableDeliveryHold().equals("Y")){
//            holder.tvHold.setVisibility(View.VISIBLE);
//            holder.tvpiecePrice.setText("-");
//            holder.tvCasePrice.setText("-");
//        }
//        else {

        holder.tvHold.setVisibility(View.GONE);
        //    }
        if(model.getSpec().equals("Y")){
            holder.tvSpec.setText(cContext.getResources().getString(R.string.batch));
            holder.tvSpec.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
            holder.tvSpec.setVisibility(View.VISIBLE);
        }
        else if(model.getSpec().equals("S")) {
            holder.tvSpec.setText(cContext.getResources().getString(R.string.batch));
            holder.tvSpec.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
            holder.tvSpec.setVisibility(View.VISIBLE);
        }
        else {
            holder.tvSpec.setText("None");
            holder.tvSpec.setVisibility(View.INVISIBLE);
        }

    }

    @Override
    public int getItemCount() {
        return summaryList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvitemName,tvUpcNo,tvLineTotal,tvVat,tvItemCode,tvItemDesc;
        TextView tvInvoiceType,tvCasePrice,tvpiecePrice;
        TextView tvCaseQty,tvPieceQty,tvHuom,tvLuom,tvHold,tvSpec,tvDiscountPercent,tvFinalAmount;
        RelativeLayout rlInvoiceSummary;


        public ViewHolderItem(@NonNull View itemView,Context context) {
            super(itemView);

            tvitemName = itemView.findViewById(R.id.tv_item_name_invoice_summary_adapter);
//            tvUpcNo = itemView.findViewById(R.id.tv_upc_count_invoice_summary_adapter);
            tvLineTotal = itemView.findViewById(R.id.tv_line_total_invoice_summary_adapter);
            tvVat = itemView.findViewById(R.id.tv_vat_val_invoice_summary_adapter);
            tvInvoiceType = itemView.findViewById(R.id.tv_invoice_type_invoice_summary_adapter);
            tvCasePrice = itemView.findViewById(R.id.tv_cs_price_invoice_summary_adapter);
            tvpiecePrice = itemView.findViewById(R.id.tv_pc_price_invoice_summary_adapter);
            tvCaseQty = itemView.findViewById(R.id.tv_case_qty_invoice_summary_adapter);
            tvPieceQty = itemView.findViewById(R.id.tv_piece_qty_invoice_summary_adapter);
            rlInvoiceSummary = itemView.findViewById(R.id.rl_invoice_summary_adapter);
            tvHuom = itemView.findViewById(R.id.tv_cs_invoice_summary_adapter);
            tvLuom = itemView.findViewById(R.id.tv_pc_invoice_summary_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_invoice_summary_adapter);
            tvHold = itemView.findViewById(R.id.tv_item_Hold_Status_invoiceSumary);
            tvSpec = itemView.findViewById(R.id.tv_batch_serial_dispatch_summary_adapter);
//            tvItemDesc = itemView.findViewById(R.id.tv_item_desc_invoice_summary_adapter);
            tvDiscountPercent = itemView.findViewById(R.id.tv_discount_percent_invoice_summary_adapter);
            tvFinalAmount = itemView.findViewById(R.id.tv_final_amount_summary_adapter);

            tvItemCode.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tvitemName.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
//            tvItemDesc.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            tvCasePrice.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvCaseQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvpiecePrice.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvPieceQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));

        }
    }
    public void updateList(ArrayList<InvoiceSummaryArrayList> list) {
        summaryList = list;
        notifyDataSetChanged();
    }
}
