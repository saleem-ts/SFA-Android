package com.product.sfa.inventory.coupons;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CouponRedeemAdapter extends RecyclerView.Adapter<CouponRedeemAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<CouponRedeemDataModel> coupon_redeem_list;
    Animation fadeInAnimation;
    public CouponRedeemAdapter(Context cContext, ArrayList<CouponRedeemDataModel> coupon_redeem_list) {
        this.cContext = cContext;
        this.coupon_redeem_list = coupon_redeem_list;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }
    @NonNull
    @NotNull
    @Override
    public CouponRedeemAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.coupon_redeem_adapter, parent, false);
        return new CouponRedeemAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull CouponRedeemAdapter.ViewHolder holder, int position) {
        try {
            final CouponRedeemDataModel model = coupon_redeem_list.get(position);

            holder.tvCouponName.setText(model.getCouponName());
            holder.tvAvlCoupon.setText(model.getAvlCoupon());
            holder.etSelected.setText(model.getSelected());
        }catch (Exception e)
        {
            e.printStackTrace();
        }


    }

    @Override
    public int getItemCount() {
        return coupon_redeem_list.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvAvlCoupon,tvCouponName;
        EditText etSelected;
        RelativeLayout rlParent;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            etSelected = itemView.findViewById(R.id.et_selected);
            tvAvlCoupon = itemView.findViewById(R.id.tv_avl_coupon);
            rlParent = itemView.findViewById(R.id.rl_parent);
            tvCouponName=itemView.findViewById(R.id.tv_coupon_name);
        }

    }

    public void updateList(ArrayList<CouponRedeemDataModel> list) {
        coupon_redeem_list = list;
        notifyDataSetChanged();

    }
}
