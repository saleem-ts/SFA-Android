package com.product.sfa.KPIs;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import java.util.ArrayList;


public class TotalInvoiceServiceJobKpiAdapter extends RecyclerView.Adapter<TotalInvoiceServiceJobKpiAdapter.MyViewHolder>{
    private ArrayList<SalesHeaderDataModel> salesHeaderDataModels;
    private Context context;


    public TotalInvoiceServiceJobKpiAdapter(Context context, java.util.ArrayList<SalesHeaderDataModel> salesHeaderDataModels) {
        this.salesHeaderDataModels = salesHeaderDataModels;
        this.context = context;

    }
    @NonNull
    @Override
    public TotalInvoiceServiceJobKpiAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.invoice_payment_type_adapter, parent, false);
        return new TotalInvoiceServiceJobKpiAdapter.MyViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull TotalInvoiceServiceJobKpiAdapter.MyViewHolder holder, int position) {
        final SalesHeaderDataModel model = salesHeaderDataModels.get(position);
//        holder.tvTransactionNo.setText(model.getTransactionID());
        holder.tvTransactionNo.setText(model.getSaleNumber());
        holder.tvDate.setText(model.getTransactiobDate());
        holder.tvTime.setText(model.getTransactionTime());
        holder.tvCusCode.setText(model.getCusCode());
        holder.tvCusName.setText(model.getCusName());
        if (model.getPayment_type().equals("CS"))
            holder.tvPaymentType.setText(model.getPayment_typeSub());
        else
            holder.tvPaymentType.setText(model.getPayment_type());

        if (model.getVoidFlag().equals("0")){
            holder.tvVoid.setText(R.string.Active);
            holder.tvVoid.setTextColor(Color.parseColor("#33C81B"));

        }
        else{
            holder.tvVoid.setText(R.string.Void);
            holder.tvVoid.setTextColor(Color.parseColor("#F7350A"));
        }

        holder.cvInvoiceList.setOnClickListener(view -> {
            Intent intent = new Intent(context, ServiceJobInvoiceDetailActivity.class);
            intent.putExtra("pKey",String.valueOf(model.getpKey()));
            intent.putExtra("Vat",String.valueOf(model.getVat()));
            intent.putExtra("TotalInvoiceAmt",String.valueOf(model.getTotalInvoiceAmt()));
            intent.putExtra("SubTotal",String.valueOf(model.getSubTotal()));
            intent.putExtra("TotalSalesAmt",String.valueOf(model.getTotalSalesAmt()));
            intent.putExtra("PayType",String.valueOf(model.getPayment_typeSub()));
            context.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return salesHeaderDataModels.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvCusCode, tvCusName, tvTime, tvDate, tvTransactionNo, tvVoid, tvPaymentType;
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


        }
    }
}

