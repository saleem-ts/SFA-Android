package com.product.sfa.KPIs;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.RecentSalesHomeModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class KpiRouteDeliveryAdapter extends RecyclerView.Adapter<KpiRouteDeliveryAdapter.MyViewHolder> {

    private ArrayList<RecentSalesHomeModel> recentSalesHomeModels;
    private Context context;
    LanguageManager languageManager;


    public KpiRouteDeliveryAdapter(Context context, ArrayList<RecentSalesHomeModel> recentSalesHomeModels) {
        this.recentSalesHomeModels = recentSalesHomeModels;
        this.context = context;
        languageManager = new LanguageManager(context);

    }
    @Override
    public KpiRouteDeliveryAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_route_delivery_kpi, parent, false);
        return new KpiRouteDeliveryAdapter.MyViewHolder(view);
    }
    @Override
    public void onBindViewHolder(KpiRouteDeliveryAdapter.@NonNull MyViewHolder holder, int position) {
        final RecentSalesHomeModel model = recentSalesHomeModels.get(position);
//        if (languageManager.getLang().equals("en")){
        holder.tvCusName.setText(model.getCustName());
//    }
//        else{ holder.tvCusName.setText(model.getArabicName()); }
       holder.tvCusCode.setText(model.getCustCode());
        holder.tvTransactionNo.setText(model.getOrderNumber());
        holder.tvDate.setText(model.getSalesDate());
        holder.tvTime.setText(model.getSalesTime());
//        if(model.getOrdDelstatus().equals("OP"))
//        {
//            holder.tvStatus.setText(R.string.not_Delivered);
//        }
//        if(model.getOrdDelstatus().equals("PD"))
//        {
//            holder.tvStatus.setText(R.string.partially_Delivered);
//            holder.tvTime.setText(model.getSalesTime());
//        }
//        if(model.getOrdDelstatus().equals("FD"))
//        {
//            holder.tvStatus.setText(R.string.Delivered);
//            holder.tvTime.setText(model.getSalesTime());
//        }
//        if(model.getOrdDelstatus().equals("ND"))
//        {
//            holder.tvStatus.setText(R.string.not_Delivered);
//        }
        holder.tvStatus.setText(model.getOrdDelstatus());

        //holder.tvTime.setText(model.getCreatedTime());

        holder.rlParent.setOnClickListener(view -> {
            Intent intent = new Intent(context, KpiRouteDeliverysDeatilsActivity.class);
            intent.putExtra("salId", model.getOrderId());
            intent.putExtra("tranNo", model.getOrderNumber());
            intent.putExtra("custcode", model.getCustCode());
            intent.putExtra("custname", model.getCustName());
            intent.putExtra("salesdate", model.getSalesDate());
            intent.putExtra("salestime", model.getSalesTime());
            intent.putExtra("orddelstatus", model.getOrdDelstatus());
            intent.putExtra("paymentmode", model.getOrd_paymode());
            intent.putExtra("CusNameArabic", model.getArabicName());
            context.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return recentSalesHomeModels.size();
    }

    public void updateList(ArrayList<RecentSalesHomeModel> list) {
        recentSalesHomeModels = list;
        notifyDataSetChanged();

    }


    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvCusCode, tvCusName, tvTime, tvDate, tvTransactionNo, tvStatus;
        RelativeLayout rlParent;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCusCode = itemView.findViewById(R.id.tv_cus_code_Order_kpi);
            tvCusName= itemView.findViewById(R.id.tv_cus_name_Order_kpi);
            tvDate= itemView.findViewById(R.id.tv_date_Order_kpi);
            tvTime= itemView.findViewById(R.id.tv_time_Order_kpi);
            tvTransactionNo= itemView.findViewById(R.id.tv_transaction_number);
            tvStatus= itemView.findViewById(R.id.tv_void_Order_kpi);
           rlParent= itemView.findViewById(R.id.rl_Order_paraent_kpi);



        }
    }
}
