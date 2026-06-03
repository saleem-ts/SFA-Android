package com.product.sfa.KPIs.OutstandingKpi;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class OutstandingDOAdapter  extends RecyclerView.Adapter<OutstandingDOAdapter.MyViewHolder>  {

    private ArrayList<ArCollectionArrayList> arCollectionHeaderDataModels;
    private Context context;


    public OutstandingDOAdapter(Context context, java.util.ArrayList<ArCollectionArrayList> arCollectionHeaderDataModels) {
        this.arCollectionHeaderDataModels = arCollectionHeaderDataModels;
        this.context = context;

    }
    @Override

    public OutstandingDOAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_outstanding_d_o, parent, false);
        return new OutstandingDOAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(OutstandingDOAdapter.@NonNull MyViewHolder holder, int position) {
        ArCollectionArrayList model = arCollectionHeaderDataModels.get(position);
        holder.tvTransactionId.setText(model.getInvoiceNumber());
        holder.tvCusCode.setText(model.getCustomer_code());
        holder.tvCusName.setText(model.getCustomer_name());
        holder.tvStatus.setText(model.getDueOverDueStatus());
        holder.tvDate.setText(model.getDate());
//        holder.tvInvoiceAmt.setText(model.getInvAmount());
//        holder.tvBalanceAmt.setText(model.getBalanceAmount());

        holder.tvBalanceAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(model.getBalanceAmount())));
        holder.tvInvoiceAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(model.getInvAmount())));


    }

    @Override
    public int getItemCount() {
        return arCollectionHeaderDataModels.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvCusCode, tvCusName, tvTime,tvInvoiceAmt,tvBalanceAmt,tvStatus, tvDate, tvTransactionId;
        CardView cvArlayout;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCusCode = itemView.findViewById(R.id.tv_cus_code_ar_kpi);
            tvCusName= itemView.findViewById(R.id.tv_cus_name_ar_kpi);
            tvDate= itemView.findViewById(R.id.tv_date_ar_kpi);
            tvTime= itemView.findViewById(R.id.tv_time_ar_kpi);
            tvTransactionId= itemView.findViewById(R.id.tv_transacttion_id_ar_kpi);
            cvArlayout= itemView.findViewById(R.id.cv_ar);
            tvStatus= itemView.findViewById(R.id.tv_void_ar_kpi);
            tvInvoiceAmt= itemView.findViewById(R.id.tv_invoice_amount);
            tvBalanceAmt= itemView.findViewById(R.id.tv_balance_amount);



        }
    }
    public void updateList(ArrayList<ArCollectionArrayList> list) {
        arCollectionHeaderDataModels = list;
        notifyDataSetChanged();

    }
}