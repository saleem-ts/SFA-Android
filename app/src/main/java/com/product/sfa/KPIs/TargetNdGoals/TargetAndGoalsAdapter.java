package com.product.sfa.KPIs.TargetNdGoals;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.TargetGoalsArrayList;
import com.product.sfa.targetandgoals.TargetDetails.TargetDailyDetailsActivity;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class TargetAndGoalsAdapter extends RecyclerView.Adapter<TargetAndGoalsAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<TargetGoalsArrayList> targetGoalsArrayLists;
    Animation fadeInAnimation;


    public TargetAndGoalsAdapter(Context cContext, ArrayList<TargetGoalsArrayList> targetGoalsArrayLists) {
        this.cContext = cContext;
        this.targetGoalsArrayLists = targetGoalsArrayLists;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);
    }

    @NonNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int ViewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.target_and_goals_adapter1, parent, false);
        return new ViewHolderCustomer(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {

        final TargetGoalsArrayList model = targetGoalsArrayLists.get(position);
        holder.tvPackageName.setText(cContext.getResources().getString(R.string.package2) + model.getPackageName());
        holder.tvNoOfItems.setText(model.getNumOfItems());
        holder.tvTargetAmt.setText(model.getTrgtAmount());
        holder.tvAcheivedAmt.setText(model.getAcheivedAmt());
        holder.tvAcheivedAmtPercent.setText(model.getAcheivedAmtPercent()+"%");
        holder.tvTargetQty.setText(model.getTrgtQty());
        holder.tvAcheivedQty.setText(model.getAcheivedQty());
        holder.tvAcheivedQtyPercent.setText(model.getAcheivedQtyPercent()+"%");
        holder.tvAcheivedQtyPercent.setText(model.getAcheivedQtyPercent()+"%");
//        holder.tvRemainingAmt.setText(model.getRemainingAmt());
//        holder.tvRemainingAmtPercent.setText(model.getRemainigAmtPercent());
//        holder.tvRemainingQty.setText(model.getRemainingQty());
//        holder.tvRemainingQtyPercent.setText(model.getRemainingQtyPercent());
        holder.tvRemainingAmt.setText(model.getRemainingAmt());
        holder.tvRemainingAmt1.setText(model.getGapAmt());
        holder.tvRemainingAmtPercent.setText(model.getRemainigAmtPercent()+"%");
        holder.tvRemainingQty.setText(model.getRemainingQty());
        holder.tvRemainingQty1.setText(model.getGapQty());
        holder.tvRemainingQtyPercent.setText(model.getRemainingQtyPercent()+"%");
        holder.tvMTDGapAmt.setText(model.getMTDGapAmntper()+"%");
        holder.tvMTDGapQty.setText(model.getMTDGapQtyper()+"%");
        //   Log.d("id",model.getTphID());
        holder.liArrowItems.setOnClickListener(v -> {
            holder.liArrowItems.startAnimation(fadeInAnimation);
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
            intent.putExtra("RemainingAmt1", model.getGapAmt());
            intent.putExtra("RemainingQty1", model.getGapQty());
            intent.putExtra("tphID", model.getTphID());
            intent.putExtra("mtdGapAmt", model.getMTDGapAmntper());
            intent.putExtra("mtdGapQty", model.getMTDGapQtyper());
            cContext.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return targetGoalsArrayLists.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvPackageName, tvNoOfItems,tvTargetAmt,tvAcheivedAmt,tvAcheivedAmtPercent,tvRemainingAmt,tvRemainingAmt1,tvRemainingQty1,tvRemainingQty;
        TextView tvTargetQty,tvAcheivedQty,tvAcheivedQtyPercent,tvRemainingAmtPercent,tvRemainingQtyPercent;
        TextView tvMTDGapAmt,tvMTDGapQty;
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
            tvRemainingAmt1 = itemView.findViewById(R.id.tv_remaining_amount_target_goals_adapter1);
            tvRemainingAmtPercent = itemView.findViewById(R.id.tv_remaining_amt_percent_target_goals_adapter);
            tvRemainingQty = itemView.findViewById(R.id.tv_remaining_quantity_target_goals_adapter);
            tvRemainingQty1 = itemView.findViewById(R.id.tv_remaining_quantity_target_goals_adapter1);
            tvRemainingQtyPercent = itemView.findViewById(R.id.tv_remaining_qty_percent_target_goals_adapter);
            liArrowItems = itemView.findViewById(R.id.li_arrow_items);
            tvMTDGapAmt = itemView.findViewById(R.id.tv_remaining_amt_percent_target_goals_adapter1);
            tvMTDGapQty = itemView.findViewById(R.id.tv_remaining_qty_percent_target_goals_adapter1);
        }
    }
}