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


public class KPIMerchOutOfStkAdapter extends RecyclerView.Adapter<KPIMerchOutOfStkAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<OutOfStockDetailArrayList> dataModel;

    public KPIMerchOutOfStkAdapter(Context cContext, ArrayList<OutOfStockDetailArrayList> dataModel) {
        this.cContext = cContext;
        this.dataModel = dataModel;
    }

    @NonNull
    @NotNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_merch_kpi, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolder holder, int position) {
        final OutOfStockDetailArrayList model = dataModel.get(position);

        holder.tvPrdCode.setText(model.getPrd_Code());
        holder.tvPrdName.setText(model.getPrd_Name());

        holder.relParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(cContext, KPIOutOfStkItemsByCustomerActivity.class);
                intent.putExtra("itemId",model.getPrdId());
                cContext.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return dataModel.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {


        TextView tvTransactionNumber, tvPrdName, tvPrdCode;
        RelativeLayout relParent;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTransactionNumber = itemView.findViewById(R.id.tv_sh_name_adapter);
            relParent = itemView.findViewById(R.id.rl_survey_header_adapter);
            tvPrdName = itemView.findViewById(R.id.tv_customer_name);
            tvPrdCode = itemView.findViewById(R.id.tv_customer_code);

        }
    }

    public void updateList(ArrayList<OutOfStockDetailArrayList> list) {
        dataModel = list;
        notifyDataSetChanged();

    }
}
