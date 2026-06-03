package com.product.sfa.customer.customeroperation.customercoupon;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CouponIssuingLeafAdapter extends RecyclerView.Adapter<CouponIssuingLeafAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<CustomerCouponDatamodel> item_list;
    Animation fadeInAnimation;
    public CouponIssuingLeafAdapter(Context cContext, ArrayList<CustomerCouponDatamodel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }
    @NotNull
    @Override
    public CouponIssuingLeafAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.coupon_issuing_leaf_adapter, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NotNull CouponIssuingLeafAdapter.@NonNull ViewHolder holder, int position) {
        final CustomerCouponDatamodel model = item_list.get(position);
        holder.tvItemName.setText( model.getCouponName());
    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemName;
        RelativeLayout rl_book;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tv_item_name);
            rl_book = itemView.findViewById(R.id.rl_book);

        }

    }
    public void updateList(ArrayList<CustomerCouponDatamodel> list) {
        item_list = list;
        notifyDataSetChanged();
    }
}
