package com.product.sfa.KPIs.InvoicesKPI;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.loadin.serial.LoadinSerialAHActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class kpiInvoiceDetailsAdapter extends RecyclerView.Adapter<kpiInvoiceDetailsAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<SalesDetailDataModel> summaryList;
    LanguageManager languageManager;

    public kpiInvoiceDetailsAdapter(Context cContext, ArrayList<SalesDetailDataModel> summaryList) {
        this.cContext = cContext;
        this.summaryList = summaryList;
        languageManager = new LanguageManager(cContext);
        ItemsUOMTableAdapter.init(cContext);
    }

    public kpiInvoiceDetailsAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.invoice_details_adapter, parent, false);
        return new kpiInvoiceDetailsAdapter.ViewHolderItem(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(@NonNull ViewHolderItem holder, int position) {

        final SalesDetailDataModel model = summaryList.get(position);
        if (languageManager.getLang().equals("en")){
            holder.tvitemName.setText(model.getItm_name());
        }
        else{ holder.tvitemName.setText(model.getItm_name_arabic()); }
        holder.tvItemCode.setText(model.getItm_code());
        holder.tvUpcNo.setText(model.getUpc());
        if(model.getTransactionType().equals("GR") || model.getTransactionType().equals("BR") )
        {
            holder.tvInvoiceType.setText(model.getTransactionType()+"-"+model.getRetType());
        }
        else {
            holder.tvInvoiceType.setText(model.getTransactionType());
        }
//        holder.tvCasePrice.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getHuomprice())));
//        holder.tvpiecePrice.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getLuomprice())));
            holder.tvCasePrice.setText(model.getHuomprice());
            holder.tvpiecePrice.setText(model.getLuomprice());
        holder.tvCaseQty.setText(model.getH_uom_qty());
        holder.tvPieceQty.setText(model.getL_uom_qty());

        holder.tvCaseUom.setText(model.getHuomname());
        holder.tvPieceUom.setText(model.getLuomname());

//        Double total = Double.parseDouble(model.getLineTotal());
        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(model.getAmount())));
//        Double vat = (Double.parseDouble(model.getVatPercent()) / 100) * total;
//        holder.tvVat.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", vat));
        if(model.getH_uom_qty().equals("0")){
            holder.tvCaseUom.setText("-");
        }

        if(model.getL_uom_qty().equals("0")){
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
                        Intent intent = new Intent(cContext, InvoiceBatchKPIActivity.class);
                        intent.putExtra("ItemId", model.getItmId());
                        if (languageManager.getLang().equals("en")) {
                            intent.putExtra("ItemName", model.getItm_name());
                        }else{
                            intent.putExtra("ItemName", model.getItm_name_arabic());
                        }
                        intent.putExtra("ItemCode", model.getItm_code());
                        intent.putExtra("transaction_id", model.getTransactionId());
                        intent.putExtra("spec", model.getSpec());

//                        intent.putExtra("headId", pKey);
                        cContext.startActivity(intent);
                        //intent.putExtra("status",model.getStatus());
                    }else if(model.getSpec().equals("S")) {
                        Intent intent = new Intent(cContext, InvoiceSerialKPIActivity.class);
                        intent.putExtra("ItemId", model.getItmId());
                        if (languageManager.getLang().equals("en")) {
                            intent.putExtra("ItemName", model.getItm_name());
                        }else{
                            intent.putExtra("ItemName", model.getItm_name_arabic());
                        }
                        intent.putExtra("ItemCode", model.getItm_code());
                        intent.putExtra("spec", model.getSpec());
                        intent.putExtra("transaction_id", model.getTransactionId());

//                        intent.putExtra("headId", pKey);
                        cContext.startActivity(intent);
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