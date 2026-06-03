package com.product.sfa.KPIs.OrderDeliveryStatus;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.Orders.SalesOrderAndQuotationDetailActivity;
import com.product.sfa.R;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class KpiOrderDeliveryFragmentAdapter extends RecyclerView.Adapter<KpiOrderDeliveryFragmentAdapter.MyViewHolder>  {

    private ArrayList<CollectionHeaderDataModel> collectionHeaderDataModels;
    private Context context;
    Animation fadeInAnimation;


    public KpiOrderDeliveryFragmentAdapter(Context context, ArrayList<CollectionHeaderDataModel> collectionHeaderDataModels) {
        this.collectionHeaderDataModels = collectionHeaderDataModels;
        this.context = context;
        fadeInAnimation= AnimationUtils.loadAnimation(context,R.anim.dim_and_restore);

    }
    @Override
    public KpiOrderDeliveryFragmentAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_order_deilvery_status_kpi, parent, false);
        return new KpiOrderDeliveryFragmentAdapter.MyViewHolder(view);
    }
    @Override
    public void onBindViewHolder(KpiOrderDeliveryFragmentAdapter.@NonNull MyViewHolder holder, int position) {
        final CollectionHeaderDataModel model = collectionHeaderDataModels.get(position);
        holder.tvCusName.setText(model.getCustomer_name());
        holder.tvCusCode.setText(model.getCustomer_code());
        holder.tvTransactionNo.setText(model.getOrderNumber());
        holder.tvDateTime.setText(model.getCollection_date()+" | "+model.getCollection_time());
        holder.tvExpDelDate.setText(context.getResources().getString(R.string.exp_del_date)  +" " +model.getExpectedDate());

        if (model.getStatus().equals("Not Processed")){
            holder.tvStatus.setText(R.string.Not_Processed);
            holder.tvStatus.setTextColor(Color.parseColor("#33C81B"));
        }
        else if (model.getStatus().equals("Delivered")){
            holder.tvStatus.setText(R.string.Delivered);
            holder.tvStatus.setTextColor(Color.parseColor("#F7350A"));
        }
        else if(model.getStatus().equals("Not Delivered")){
            holder.tvStatus.setText(R.string.Not_delivered);
            holder.tvStatus.setTextColor(Color.parseColor("#F7350A"));
        }
        else if(model.getStatus().equals("Outdated")){
            holder.tvStatus.setText(R.string.outdated);
            holder.tvStatus.setTextColor(Color.parseColor("#F7350A"));
        }
        else if(model.getStatus().equals("Pending")){
            holder.tvStatus.setText(R.string.pending);
            holder.tvStatus.setTextColor(Color.parseColor("#33C81B"));

        }


    }

    @Override
    public int getItemCount() {
        return collectionHeaderDataModels.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvCusCode, tvCusName, tvDateTime, tvExpDelDate, tvTransactionNo, tvStatus;
        CardView cv_customer_detail;
        LinearLayout liMenu;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCusCode = itemView.findViewById(R.id.tv_cus_code_Order_kpi);
            tvCusName= itemView.findViewById(R.id.tv_cus_name_Order_kpi);
            tvDateTime= itemView.findViewById(R.id.tv_date_Order_kpi);
            tvExpDelDate= itemView.findViewById(R.id.tv_dexpected_date_Order_kpi);
            tvTransactionNo= itemView.findViewById(R.id.tv_transaction_number);
            tvStatus= itemView.findViewById(R.id.tv_status);
            cv_customer_detail= itemView.findViewById(R.id.cv_collection);




        }
    }
    public void updateList(ArrayList<CollectionHeaderDataModel> list) {
        collectionHeaderDataModels = list;
        notifyDataSetChanged();

    }
}