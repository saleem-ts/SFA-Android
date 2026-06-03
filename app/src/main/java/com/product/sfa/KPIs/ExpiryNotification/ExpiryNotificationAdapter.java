package com.product.sfa.KPIs.ExpiryNotification;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;

import java.util.ArrayList;
import java.util.Locale;

public class ExpiryNotificationAdapter extends RecyclerView.Adapter<ExpiryNotificationAdapter.MyViewHolder>  {

    private ArrayList<NotificationArrayList> arCollectionHeaderDataModels;
    private Context context;


    public ExpiryNotificationAdapter(Context context, ArrayList<NotificationArrayList> arCollectionHeaderDataModels) {
        this.arCollectionHeaderDataModels = arCollectionHeaderDataModels;
        this.context = context;

    }

    @NonNull
    @Override

    public ExpiryNotificationAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_expiry, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExpiryNotificationAdapter.MyViewHolder holder, int position) {
        NotificationArrayList model = arCollectionHeaderDataModels.get(position);
        holder.tvTransactionId.setText(model.getName());
        holder.tvCusCode.setText(model.getCusCode());
        holder.tvCusName.setText(model.getCusName());
        holder.tv_StartDate.setText((context.getResources().getString(R.string.start_Date)) +" "+ model.getStartDate());
        holder.tv_EndDate.setText((context.getResources().getString(R.string.end_Date)) +" " + model.getEndDate());


    }

    @Override
    public int getItemCount() {
        return arCollectionHeaderDataModels.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvCusCode, tvCusName, tvTime,tvInvoiceAmt,tvBalanceAmt,tvStatus, tvDate, tvTransactionId,tv_StartDate,tv_EndDate;
        CardView cvArlayout;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCusCode = itemView.findViewById(R.id.tv_cus_code_ar_kpi);
            tvCusName= itemView.findViewById(R.id.tv_cus_name_ar_kpi);
            tv_StartDate= itemView.findViewById(R.id.tv_StartDate);
            tv_EndDate= itemView.findViewById(R.id.tv_EndDate);
            tvDate= itemView.findViewById(R.id.tv_date_ar_kpi);
            tvTime= itemView.findViewById(R.id.tv_time_ar_kpi);
            tvTransactionId= itemView.findViewById(R.id.tv_transacttion_id_ar_kpi);
            cvArlayout= itemView.findViewById(R.id.cv_ar);
            tvStatus= itemView.findViewById(R.id.tv_void_ar_kpi);
            tvInvoiceAmt= itemView.findViewById(R.id.tv_invoice_amount);
            tvBalanceAmt= itemView.findViewById(R.id.tv_balance_amount);



        }
    }
    public void updateList(ArrayList<NotificationArrayList> list) {
        arCollectionHeaderDataModels = list;
        notifyDataSetChanged();

    }
}