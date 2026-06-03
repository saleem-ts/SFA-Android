package com.product.sfa.actionhistory.ahcustomerfoc;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerfoc.CustomerFocAdapter;
import com.product.sfa.merchandisingothers.customerfoc.CustomerFocDatamodel;
import com.product.sfa.merchandisingothers.customerfoc.FOCRequestDetailActivity;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHCustomerFOCAdapter extends RecyclerView.Adapter<AHCustomerFOCAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<CustomerFocDatamodel> cusfoc_list;
    String customer_id;

    public AHCustomerFOCAdapter(Context cContext, ArrayList<CustomerFocDatamodel> cusfoc_list,String customer_id) {
        this.cContext = cContext;
        this.cusfoc_list = cusfoc_list;
        this.customer_id=customer_id;
    }

    @Override
    public AHCustomerFOCAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ah_foc_adapter, parent, false);
        return new AHCustomerFOCAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AHCustomerFOCAdapter.ViewHolder holder, int position) {
        final CustomerFocDatamodel model = cusfoc_list.get(position);

        holder.tvHeader.setText(model.getHeaderId());
//        holder.tvCusid.setText(model.getCus_Id()+"-"+model.getCus_Name());
        holder.tvDate.setText(model.getCreatedDate());
        holder.tvFromDate.setText(cContext.getResources().getString(R.string.Exp_Start)+model.getFromDate());
        holder.tvToDate.setText(cContext.getResources().getString(R.string.Exp_End)+model.getToDate());

        holder.rlParent.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, AHFOCRequestDetailActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("cus_code", model.getCus_Code());
            intent.putExtra("cus_name", model.getCus_Name());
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
        TextView tvHeader, tvDate,tvCusid,tvFromDate,tvToDate;
        RelativeLayout rlParent;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvHeader = itemView.findViewById(R.id.tv_foc_header_number);
            tvCusid = itemView.findViewById(R.id.tv_cus_id);
            tvDate = itemView.findViewById(R.id.tv_date_time);
            tvFromDate =itemView.findViewById(R.id.from_date);
            tvToDate =itemView.findViewById(R.id.todate);
            rlParent = itemView.findViewById(R.id.rl_sales_job_home_adapter);


        }
    }
    public void updateList(ArrayList<CustomerFocDatamodel> list) {
        cusfoc_list = list;
        notifyDataSetChanged();

    }
}
