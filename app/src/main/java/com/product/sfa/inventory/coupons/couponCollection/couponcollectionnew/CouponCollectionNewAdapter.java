package com.product.sfa.inventory.coupons.couponCollection.couponcollectionnew;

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

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionAdapter;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDetailActivity;

import java.util.ArrayList;

public class CouponCollectionNewAdapter extends RecyclerView.Adapter<CouponCollectionNewAdapter.ViewHolder> {

    private Context cContext;
    private ArrayList<CouponCollectionDataModel> coupon_collection_list;
    Animation fadeInAnimation;
    String empID;
    public CouponCollectionNewAdapter(Context cContext, ArrayList<CouponCollectionDataModel> coupon_collection_list,String empID) {
        this.cContext = cContext;
        this.coupon_collection_list = coupon_collection_list;
        this.empID = empID;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }
    @NonNull
    @Override
    public CouponCollectionNewAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.new_coupon_collection_adapter, parent, false);
        return new CouponCollectionNewAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CouponCollectionNewAdapter.ViewHolder holder, int position) {
        final CouponCollectionDataModel model = coupon_collection_list.get(position);
        try{

            holder.tvCphID.setText(model.getCph_Number());
            holder.tvDate.setText(cContext.getString(R.string.created_on) + model.getDate());
            holder.tvTime.setText(model.getTime());

            if (model.getStatus().equals("AR")) {
                holder.tvApproval.setVisibility(View.VISIBLE);
                holder.tvCompleted.setVisibility(View.GONE);
                holder.tvPending.setVisibility(View.GONE);

            } else if (model.getStatus().equals("C")) {
                holder.tvCompleted.setVisibility(View.VISIBLE);
                holder.tvPending.setVisibility(View.GONE);
                holder.tvApproval.setVisibility(View.GONE);
            } else {
                holder.tvPending.setVisibility(View.VISIBLE);
                holder.tvCompleted.setVisibility(View.GONE);
                holder.tvApproval.setVisibility(View.GONE);
            }

            holder.rl_customer_detail.setOnClickListener(view -> {
                holder.rl_customer_detail.startAnimation(fadeInAnimation);

                Intent intent = new Intent(cContext, NewCouponCollectionDetailActivity.class);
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
        TextView tvDate,tvPending,tvApproval,tvCompleted;
        TextView tvTime;
        RelativeLayout rl_customer_detail;


        public ViewHolder(@org.checkerframework.checker.nullness.qual.NonNull View itemView) {
            super(itemView);

            tvCphID = itemView.findViewById(R.id.tv_transaction_id_coupon_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_loadin_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_loadin_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);
            tvPending = itemView.findViewById(R.id.tv_pending);
            tvCompleted = itemView.findViewById(R.id.tv_completed);
            tvApproval = itemView.findViewById(R.id.tv_approval);

        }

    }

    public void updateList(ArrayList<CouponCollectionDataModel> list) {
        coupon_collection_list = list;
        notifyDataSetChanged();

    }
}
