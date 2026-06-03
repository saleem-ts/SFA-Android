package com.product.sfa.KPIs;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.InvoicesKPI.KpiInvoiceDetailsActivity;
import com.product.sfa.R;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class TotalInvoiceKpiAdapter extends RecyclerView.Adapter<TotalInvoiceKpiAdapter.MyViewHolder>{
    private ArrayList<SalesHeaderDataModel> salesHeaderDataModels;
    private Context context;


    public TotalInvoiceKpiAdapter(Context context, java.util.ArrayList<SalesHeaderDataModel> salesHeaderDataModels) {
        this.salesHeaderDataModels = salesHeaderDataModels;
        this.context = context;

    }
    @Override
    public TotalInvoiceKpiAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.invoice_payment_type_adapter, parent, false);
        return new TotalInvoiceKpiAdapter.MyViewHolder(view);
    }
    @Override
    public void onBindViewHolder(TotalInvoiceKpiAdapter.@NonNull MyViewHolder holder, int position) {
        final SalesHeaderDataModel model = salesHeaderDataModels.get(position);
//        holder.tvTransactionNo.setText(model.getTransactionID());
        holder.tvTransactionNo.setText(model.getSaleNumber());
        holder.tvDate.setText(model.getTransactiobDate());
        holder.tvTime.setText(model.getTransactionTime());
        holder.tvCusCode.setText(model.getCusCode());
        holder.tvCusName.setText(model.getCusName());
        holder.tvPaymentType.setText(model.getPayment_type());
        if (model.getVoidFlag().equals("Active")){
            holder.tvVoid.setText(R.string.Active);
            holder.tvVoid.setTextColor(Color.parseColor("#33C81B"));

        }
        else{
            holder.tvVoid.setText(R.string.Void);
            holder.tvVoid.setTextColor(Color.parseColor("#F7350A"));
        }
        if("INV".equals(model.getDelNoteInvoiceType())){
            holder.tvInvoiceTag.setVisibility(View.VISIBLE);
            holder.tvDelnoteTag.setVisibility(View.GONE);
        }else if("DNS".equals(model.getDelNoteInvoiceType())){
            holder.tvDelnoteTag.setVisibility(View.VISIBLE);
            holder.tvInvoiceTag.setVisibility(View.GONE);
        }
        holder.cvInvoiceList.setOnClickListener(view -> {
            Intent intent = new Intent(context, KpiInvoiceDetailsActivity.class);
            intent.putExtra("customer_id",String.valueOf(model.getCusId()));
            intent.putExtra("transaction_id",String.valueOf(model.getTransactionID()));
            intent.putExtra("totalInvAmt",String.valueOf(model.getInv_Amount()));
            intent.putExtra("paymentType",String.valueOf(model.getPayment_type()));
            intent.putExtra("amountPaid",String.valueOf(model.getPaid_Amount()));
            intent.putExtra("voidFlag",String.valueOf(model.getVoidFlag()));
            intent.putExtra("salesNumber",String.valueOf(model.getSaleNumber()));
            intent.putExtra("transactionDate",String.valueOf(model.getTransactiobDate()));
            intent.putExtra("transactionTime",String.valueOf(model.getTransactionTime()));
            intent.putExtra("signature",String.valueOf(model.getSignature()));
            intent.putExtra("page","invoiceKpi");
            intent.putExtra("cusCode",model.getCusCode());
            intent.putExtra("cusName",model.getCusName());
            intent.putExtra("delNoteInvType",model.getDelNoteInvoiceType());

            context.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return salesHeaderDataModels.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvCusCode, tvCusName, tvTime, tvDate, tvTransactionNo, tvVoid, tvPaymentType, tvDelnoteTag, tvInvoiceTag;
        CardView cvInvoiceList;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCusCode = itemView.findViewById(R.id.tv_cus_code_Order_kpi);
            tvCusName= itemView.findViewById(R.id.tv_cus_name_Order_kpi);
            tvDate= itemView.findViewById(R.id.tv_date_Order_kpi);
            tvTime= itemView.findViewById(R.id.tv_time_Order_kpi);
            tvTransactionNo= itemView.findViewById(R.id.tv_transaction_number);
            tvVoid= itemView.findViewById(R.id.tv_void_Order_kpi);
            tvPaymentType= itemView.findViewById(R.id.tv_payment_type);
            cvInvoiceList= itemView.findViewById(R.id.cv_invoice_list);
            tvDelnoteTag= itemView.findViewById(R.id.tv_delnote);
            tvInvoiceTag = itemView.findViewById(R.id.tv_invoice_tag);


        }
    }
    public void updateList(ArrayList<SalesHeaderDataModel> list) {
        salesHeaderDataModels = list;
        notifyDataSetChanged();

    }
}
