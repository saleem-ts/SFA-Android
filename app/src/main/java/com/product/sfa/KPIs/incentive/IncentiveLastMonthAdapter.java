package com.product.sfa.KPIs.incentive;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class IncentiveLastMonthAdapter extends RecyclerView.Adapter<IncentiveLastMonthAdapter.MyViewHolder>  {

    private ArrayList<IncentiveArrayList> arCollectionHeaderDataModels;
    private Context context;


    public IncentiveLastMonthAdapter(Context context, ArrayList<IncentiveArrayList> arCollectionHeaderDataModels) {
        this.arCollectionHeaderDataModels = arCollectionHeaderDataModels;
        this.context = context;

    }

    @Override

    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_lastmonth, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        IncentiveArrayList model = arCollectionHeaderDataModels.get(position);
        holder.tv_incentive_percent_val.setText(model.getIncentivePercentage());

        holder.tv_LevelWise_Sales_percent_val.setText(model.getLevelWiseSalesPerc());

        holder.tv_LevelWise_Sales_val.setText(model.getInd_Incentive());
        holder.tv_Eligible_amount_val.setText(model.getInd_ApprovedIncentiveAmount());
        holder.tv_final_incentive_val.setText(model.getInd_SalesValue());
        //  holder.tv_final_incentive_val.setText(model.getInd_ApprovedIncentiveAmount());
        holder.tv_Leval.setText(model.getLevel());


    }

    @Override
    public int getItemCount() {
        return arCollectionHeaderDataModels.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tv_incentive_percent_val,tv_LevelWise_Sales_percent_val,tv_LevelWise_Sales_val,tv_Eligible_amount_val,tv_final_incentive_val,tv_Leval;
        CardView cvArlayout;
        LinearLayout ll_item,llItem1;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            tv_incentive_percent_val = itemView.findViewById(R.id.tv_incentive_percent_val);
            tv_LevelWise_Sales_percent_val = itemView.findViewById(R.id.tv_LevelWise_Sales_percent_val);
            tv_LevelWise_Sales_val = itemView.findViewById(R.id.tv_LevelWise_Sales_val);
            tv_Eligible_amount_val = itemView.findViewById(R.id.tv_Eligible_amount_val);
            tv_final_incentive_val = itemView.findViewById(R.id.tv_final_incentive_val);
            tv_Leval = itemView.findViewById(R.id.tv_Leval);
            cvArlayout= itemView.findViewById(R.id.cv_ar);



        }
    }
    public void updateList(ArrayList<IncentiveArrayList> list) {
        arCollectionHeaderDataModels = list;
        notifyDataSetChanged();

    }
}