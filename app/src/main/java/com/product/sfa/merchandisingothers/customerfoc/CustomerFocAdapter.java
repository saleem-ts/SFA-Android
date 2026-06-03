package com.product.sfa.merchandisingothers.customerfoc;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.displayagreement.DisplayAgreementArrayList;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class CustomerFocAdapter extends RecyclerView.Adapter<CustomerFocAdapter.ViewHolder>{

    private Context cContext;
    private ArrayList<CustomerFocDatamodel> cusfoc_list;
    String customer_id;

    public CustomerFocAdapter(Context cContext, ArrayList<CustomerFocDatamodel> cusfoc_list,String customer_id) {
        this.cContext = cContext;
        this.cusfoc_list = cusfoc_list;
        this.customer_id=customer_id;
    }

    @Override
    public CustomerFocAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_foc_adapter, parent, false);
        return new CustomerFocAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NotNull CustomerFocAdapter.@NonNull ViewHolder holder, int position) {

        final CustomerFocDatamodel model = cusfoc_list.get(position);

        holder.tvHeader.setText(model.getHeaderId());
        holder.tvDate.setText(model.getCreatedDate());
        holder.tvStatus.setText(model.getStatus());
        if(model.getStatus().equals("Action Taken")){
            holder.tvStatus.setTextColor(cContext.getResources().getColor(R.color.red_three));
        }
        else{
            holder.tvStatus.setTextColor(cContext.getResources().getColor(R.color.green_1));
        }
        holder.rlParent.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, FOCRequestDetailActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("headerid", model.getHeaderId());
            intent.putExtra("fromdate", model.getFromDate());
            intent.putExtra("todate", model.getToDate());
            intent.putExtra("createddate", model.getCreatedDate());
            cContext.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return cusfoc_list.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvHeader, tvDate,tvStatus;
        RelativeLayout rlParent;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvHeader = itemView.findViewById(R.id.tv_foc_header_number);
            tvDate = itemView.findViewById(R.id.tv_date_time);
            rlParent = itemView.findViewById(R.id.rl_sales_job_home_adapter);
            tvStatus = itemView.findViewById(R.id.tv_status);


        }
    }
    public void updateList(ArrayList<CustomerFocDatamodel> list) {
        cusfoc_list = list;
        notifyDataSetChanged();

    }
}
