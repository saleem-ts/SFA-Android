package com.product.sfa.inventory.coupons.couponInHand;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CouponInHandAdapter extends RecyclerView.Adapter<CouponInHandAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<StockDataModel> coupon_handin_list;
    Animation fadeInAnimation;
    public CouponInHandAdapter(Context cContext, ArrayList<StockDataModel> coupon_handin_list) {
        this.cContext = cContext;
        this.coupon_handin_list = coupon_handin_list;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }
    @NotNull
    @Override
    public CouponInHandAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.coupon_inhand_adapter, parent, false);
        return new CouponInHandAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NotNull CouponInHandAdapter.@NonNull ViewHolder holder, int position) {
        try{
        final StockDataModel model = coupon_handin_list.get(position);

        holder.tvCouponName.setText(model.getItemName());
        holder.tvAvlCoupon.setText(model.getQuantity());

        holder.rlParent.setOnClickListener(view -> {
            holder.rlParent.startAnimation(fadeInAnimation);
            Intent intent = new Intent(cContext, CouponInHandDetailActivity.class);
            intent.putExtra("CpmID",model.getItem_id());
            intent.putExtra("CpmName",model.getItemName());
            intent.putExtra("CpmImage",model.getItemImg());
            intent.putExtra("Quantity",model.getQuantity());
            cContext.startActivity(intent);

        });
        } catch (Exception ex) {
            ex.printStackTrace();
             }

    }

    @Override
    public int getItemCount() {
        return coupon_handin_list.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvAvlCoupon,tvCouponName;
        RelativeLayout rlParent;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvAvlCoupon = itemView.findViewById(R.id.tv_available);
            rlParent = itemView.findViewById(R.id.rl_good_stk_parent_adapter);
            tvCouponName=itemView.findViewById(R.id.tv_item);

        }

    }

    public void updateList(ArrayList<StockDataModel> list) {
        coupon_handin_list = list;
        notifyDataSetChanged();

    }
}
