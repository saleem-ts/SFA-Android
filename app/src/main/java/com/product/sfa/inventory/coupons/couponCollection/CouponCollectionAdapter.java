package com.product.sfa.inventory.coupons.couponCollection;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CouponCollectionAdapter extends RecyclerView.Adapter<CouponCollectionAdapter.ViewHolder> {
    private Context cContext;
    private ArrayList<CouponCollectionDataModel> coupon_collection_list;
    Animation fadeInAnimation;
    String empID;
    public CouponCollectionAdapter(Context cContext, ArrayList<CouponCollectionDataModel> coupon_collection_list,String empID) {
        this.cContext = cContext;
        this.coupon_collection_list = coupon_collection_list;
        this.empID = empID;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }

    @NotNull
    @Override
    public CouponCollectionAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.coupon_collection_adapter, parent, false);
        return new CouponCollectionAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NotNull CouponCollectionAdapter.@NonNull ViewHolder holder, int position) {
        final CouponCollectionDataModel model = coupon_collection_list.get(position);
        try{

        holder.tvCphID.setText(model.getCph_Number());
        holder.tvDate.setText(model.getDate());
        holder.tvTime.setText(model.getTime());
        if (model.getStatus().equals("P")){
            holder.ivLoadInDone.setVisibility(View.GONE);
        }else {
            holder.ivLoadInDone.setVisibility(View.VISIBLE);
        }

        if (model.getStatus().equals("AR")) {
            holder.ivApprovalNeeded.setVisibility(View.VISIBLE);
            holder.ivLoadInDone.setVisibility(View.GONE);

        } else if (model.getStatus().equals("C")) {
            holder.ivApprovalNeeded.setVisibility(View.GONE);
            holder.ivLoadInDone.setVisibility(View.VISIBLE);
        } else {
            holder.ivApprovalNeeded.setVisibility(View.GONE);
            holder.ivLoadInDone.setVisibility(View.GONE);
        }

        holder.rl_customer_detail.setOnClickListener(view -> {
            holder.rl_customer_detail.startAnimation(fadeInAnimation);

            Intent intent = new Intent(cContext, CouponCollectionDetailActivity.class);
            intent.putExtra("CphID",model.getCph_ID());
            intent.putExtra("CphNumber", model.getCph_Number());
            intent.putExtra("Date", model.getDate());
            intent.putExtra("Time", model.getTime());
            intent.putExtra("Status", model.getStatus());
            intent.putExtra("empID", empID);
            cContext.startActivity(intent);
        });
        } catch (Exception ex) {
            ex.printStackTrace();
           }
    }


    @Override
    public int getItemCount() {
        return coupon_collection_list.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvCphID;
        TextView tvDate;
        TextView tvTime;
        ImageView ivApprovalNeeded, ivLoadInDone;
        RelativeLayout rl_customer_detail;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvCphID = itemView.findViewById(R.id.tv_transaction_id_laoadin_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_loadin_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_loadin_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);
            ivApprovalNeeded = itemView.findViewById(R.id.iv_approve_loadin_adapter);
            ivLoadInDone = itemView.findViewById(R.id.iv_done_loadin_adapter);

        }

    }

    public void updateList(ArrayList<CouponCollectionDataModel> list) {
        coupon_collection_list = list;
        notifyDataSetChanged();

    }
}
