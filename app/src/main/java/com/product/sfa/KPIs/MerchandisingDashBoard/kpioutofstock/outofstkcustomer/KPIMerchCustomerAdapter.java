package com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock.outofstkcustomer;

import android.content.Context;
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

public class KPIMerchCustomerAdapter extends RecyclerView.Adapter<KPIMerchCustomerAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<OutOfStockDetailArrayList> dataModel;
    public KPIMerchCustomerAdapter(Context cContext, ArrayList<OutOfStockDetailArrayList> dataModel) {
        this.cContext = cContext;
        this.dataModel = dataModel;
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
//        holder.relParent.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(cContext, AHOutofatockBrandActivity.class);
//                intent.putExtra("cseId", model.getCseId());
//                cContext.startActivity(intent);
//            }
//        });
    }

    @Override
    public int getItemCount() {
        return dataModel.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {


        TextView tvTransactionNumber,tvCusName,tvCusCode;
        RelativeLayout relParent;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            relParent = itemView.findViewById(R.id.rl_survey_header_adapter);
            tvCusName = itemView.findViewById(R.id.tv_customer_name);
            tvCusCode = itemView.findViewById(R.id.tv_customer_code);

        }
    }

    public void updateList(ArrayList<OutOfStockDetailArrayList> list) {
        dataModel = list;
        notifyDataSetChanged();

    }
}
