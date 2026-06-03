package com.product.sfa.KPIs.coupon.issuedCoupons;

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
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class KpiIssuedCouponsDetailAdapter extends RecyclerView.Adapter<KpiIssuedCouponsDetailAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<CustomerCouponDatamodel> item_list;
    Animation fadeInAnimation;

    public KpiIssuedCouponsDetailAdapter(Context cContext, ArrayList<CustomerCouponDatamodel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }
    @NotNull
    @Override
    public KpiIssuedCouponsDetailAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_kpi_coupon_sales_detail, parent, false);
        return new KpiIssuedCouponsDetailAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NotNull KpiIssuedCouponsDetailAdapter.@NonNull ViewHolder holder, int position) {
        final CustomerCouponDatamodel model = item_list.get(position);

        holder.tvCouponName.setText( model.getCpm_Name());
        holder.tvLeafName.setText( model.getBookname());
    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvCouponName,tvLeafName;
        RelativeLayout rl_customer_detail;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvLeafName = itemView.findViewById(R.id.tv_leaf_name);
            tvCouponName = itemView.findViewById(R.id.tv_coupon_name);
            rl_customer_detail = itemView.findViewById(R.id.rl_good_stk_parent_adapter);
        }

    }
    public void updateList(ArrayList<CustomerCouponDatamodel> list) {
        item_list = list;
        notifyDataSetChanged();
    }
}
