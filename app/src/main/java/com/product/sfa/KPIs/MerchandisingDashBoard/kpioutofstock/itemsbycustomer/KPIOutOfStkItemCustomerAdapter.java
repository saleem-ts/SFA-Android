package com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock.itemsbycustomer;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.outofstk.outofstockdetail.OutOfStockDetailArrayList;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class KPIOutOfStkItemCustomerAdapter extends RecyclerView.Adapter<KPIOutOfStkItemCustomerAdapter.ViewHolder> {
    private Context cContext;
    private ArrayList<OutOfStockDetailArrayList> dataModel;
    String itemId;

    public KPIOutOfStkItemCustomerAdapter(Context cContext, ArrayList<OutOfStockDetailArrayList> dataModel,String itemId) {
        this.cContext = cContext;
        this.dataModel = dataModel;
        this.itemId = itemId;
    }

    @NonNull
    @NotNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_merch_customer_kpi, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolder holder, int position) {
        final OutOfStockDetailArrayList model = dataModel.get(position);

        holder.tvCusCode.setText(model.getCusCode());
        holder.tvCusName.setText(model.getCusName());
        holder.tvdate.setText(model.getCusStart());
        holder.tvTime.setText(model.getCusExit());
        holder.relParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(cContext, KpiOutOfStkBrandActivity.class);
                intent.putExtra("cseId", model.getCseId());
                intent.putExtra("itemId", itemId);
                cContext.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return dataModel.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {


        TextView tvTransactionNumber, tvCusName, tvCusCode,tvdate,tvTime;
        RelativeLayout relParent;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            relParent = itemView.findViewById(R.id.rl_survey_header_adapter);
            tvCusName = itemView.findViewById(R.id.tv_customer_name);
            tvCusCode = itemView.findViewById(R.id.tv_customer_code);
            tvdate = itemView.findViewById(R.id.tv_date_ah_customer_list);
            tvTime = itemView.findViewById(R.id.tv_time_ah_customer_list);

        }
    }

    public void updateList(ArrayList<OutOfStockDetailArrayList> list) {
        dataModel = list;
        notifyDataSetChanged();

    }
}