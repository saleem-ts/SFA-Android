package com.product.sfa.targetandgoals.TargetDetails;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.TargetGoalsArrayList;

import java.util.ArrayList;

public class TargetDetailDailyAdapter extends RecyclerView.Adapter<TargetDetailDailyAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<TargetGoalsArrayList> targetGoalsArrayLists;


    public TargetDetailDailyAdapter(Context cContext, ArrayList<TargetGoalsArrayList> targetGoalsArrayLists) {
        this.cContext = cContext;
        this.targetGoalsArrayLists = targetGoalsArrayLists;
    }

    @NonNull
    @Override
    public TargetDetailDailyAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int ViewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.target_daily_detail_adapter, parent, false);
        return new TargetDetailDailyAdapter.ViewHolderCustomer(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull TargetDetailDailyAdapter.ViewHolderCustomer holder, int position) {

        final TargetGoalsArrayList model = targetGoalsArrayLists.get(position);
        holder.tvTargetAmt.setText(model.getTrgtAmount());
        holder.tvAcheivedAmt.setText(model.getAcheivedAmt());
        holder.tvAcheivedAmtPercent.setText(model.getAcheivedAmtPercent());
        holder.tvTargetQty.setText(model.getTrgtQty());
        holder.tvAcheivedQty.setText(model.getAcheivedQty());
        holder.tvAcheivedQtyPercent.setText(model.getAcheivedQtyPercent());
//        holder.tvRemainingAmt.setText(model.getRemainingAmt());
//        holder.tvRemainingAmtPercent.setText(model.getRemainigAmtPercent());
//        holder.tvRemainingQty.setText(model.getRemainingQty());
//        holder.tvRemainingQtyPercent.setText(model.getRemainingQtyPercent());
        holder.tvRemainingAmt.setText(model.getRemainingAmt());
        holder.tvRemainingAmtPercent.setText(model.getRemainigAmtPercent());
        holder.tvRemainingQty.setText(model.getRemainingQty());
        holder.tvRemainingQtyPercent.setText(model.getRemainingQtyPercent());

    }

    @Override
    public int getItemCount() {
        return targetGoalsArrayLists.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvPackageName, tvNoOfItems,tvTargetAmt,tvAcheivedAmt,tvAcheivedAmtPercent,tvRemainingAmt,tvRemainingQty;
        TextView tvTargetQty,tvAcheivedQty,tvAcheivedQtyPercent,tvRemainingAmtPercent,tvRemainingQtyPercent;
        LinearLayout liTargetGoals;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvTargetAmt = itemView.findViewById(R.id.tv_target_amount_target_goals_adapter);
            tvAcheivedAmt = itemView.findViewById(R.id.tv_acheived_amount_target_goals_adapter);
            tvAcheivedAmtPercent = itemView.findViewById(R.id.tv_acheived_amt_percent_target_goals_adapter);
            tvTargetQty = itemView.findViewById(R.id.tv_target_qty_target_goals_adapter);
            tvAcheivedQty = itemView.findViewById(R.id.tv_acheived_quantity_target_goals_adapter);
            tvAcheivedQtyPercent = itemView.findViewById(R.id.tv_acheived_qty_percent_target_goals_adapter);
            liTargetGoals = itemView.findViewById(R.id.li_target_goals_adapter);
            tvRemainingAmt = itemView.findViewById(R.id.tv_remaining_amount_target_goals_adapter);
            tvRemainingAmtPercent = itemView.findViewById(R.id.tv_remaining_amt_percent_target_goals_adapter);
            tvRemainingQty = itemView.findViewById(R.id.tv_remaining_quantity_target_goals_adapter);
            tvRemainingQtyPercent = itemView.findViewById(R.id.tv_remaining_qty_percent_target_goals_adapter);
        }
    }
}
