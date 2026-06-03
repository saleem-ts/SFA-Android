package com.product.sfa;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.product.sfa.targetandgoals.TargetDetails.TargetDailyDetailsActivity;

import java.util.ArrayList;

public class TargetAndGoalsAdapter extends RecyclerView.Adapter<TargetAndGoalsAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<TargetGoalsArrayList> targetGoalsArrayLists;


    public TargetAndGoalsAdapter(Context cContext, ArrayList<TargetGoalsArrayList> targetGoalsArrayLists) {
        this.cContext = cContext;
        this.targetGoalsArrayLists = targetGoalsArrayLists;
    }

    @NonNull
    @Override
    public TargetAndGoalsAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int ViewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.target_and_goals_adapter, parent, false);
        return new TargetAndGoalsAdapter.ViewHolderCustomer(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull TargetAndGoalsAdapter.ViewHolderCustomer holder, int position) {

        final TargetGoalsArrayList model = targetGoalsArrayLists.get(position);
        holder.tvPackageName.setText(model.getPackageName());
        holder.tvNoOfItems.setText(model.getNumOfItems());
        holder.tvTargetAmt.setText(model.getTrgtAmount());
        holder.tvAcheivedAmt.setText(model.getAcheivedAmt());
        holder.tvAcheivedAmtPercent.setText(model.getAcheivedAmtPercent()+"%");
        holder.tvTargetQty.setText(model.getTrgtQty());
        holder.tvAcheivedQty.setText(model.getAcheivedQty());
        holder.tvAcheivedQtyPercent.setText(model.getAcheivedQtyPercent()+"%");
//        holder.tvRemainingAmt.setText(model.getRemainingAmt());
//        holder.tvRemainingAmtPercent.setText(model.getRemainigAmtPercent());
//        holder.tvRemainingQty.setText(model.getRemainingQty());
//        holder.tvRemainingQtyPercent.setText(model.getRemainingQtyPercent());
        holder.tvRemainingAmt.setText(model.getRemainingAmt());
        holder.tvRemainingAmtPercent.setText(model.getRemainigAmtPercent()+"%");
        holder.tvRemainingQty.setText(model.getRemainingQty());
        holder.tvRemainingQtyPercent.setText(model.getRemainingQtyPercent()+"%");
        Log.d("id",model.getTphID());
        holder.liArrowItems.setOnClickListener(v -> {
            Intent intent = new Intent(cContext, TargetDailyDetailsActivity.class);
            intent.putExtra("targetAmt", model.getTrgtAmount());
            intent.putExtra("AcheivedAmt", model.getAcheivedAmt());
            intent.putExtra("RemainingAmt", model.getRemainingAmt());
            intent.putExtra("AcheivedAmtPerc", model.getAcheivedAmtPercent());
            intent.putExtra("RemainingAmtPerc", model.getRemainigAmtPercent());
            intent.putExtra("targetQty", model.getTrgtQty());
            intent.putExtra("AcheivedQty", model.getAcheivedQty());
            intent.putExtra("RemainingQty", model.getRemainingQty());
            intent.putExtra("AcheivedQtyPerc", model.getAcheivedQtyPercent());
            intent.putExtra("RemainingQtyPerc", model.getRemainingQtyPercent());
            intent.putExtra("PackageName", model.getPackageName());
            intent.putExtra("tphID", model.getTphID());


            cContext.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return targetGoalsArrayLists.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvPackageName, tvNoOfItems,tvTargetAmt,tvAcheivedAmt,tvAcheivedAmtPercent,tvRemainingAmt,tvRemainingQty;
        TextView tvTargetQty,tvAcheivedQty,tvAcheivedQtyPercent,tvRemainingAmtPercent,tvRemainingQtyPercent;
        LinearLayout liTargetGoals,liArrowItems;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvPackageName = itemView.findViewById(R.id.tv_package_name_target_goals_adapter);
            tvNoOfItems = itemView.findViewById(R.id.tv_item_no_target_goals_adapter);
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
            liArrowItems = itemView.findViewById(R.id.li_arrow_items);
        }
    }
}