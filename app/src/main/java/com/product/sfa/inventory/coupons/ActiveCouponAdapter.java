package com.product.sfa.inventory.coupons;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.LoadInHomeArrayList;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class ActiveCouponAdapter extends  RecyclerView.Adapter<ActiveCouponAdapter.ViewHolder> {

    private Context cContext;
    private ArrayList<LoadInHomeArrayList> coupon_collection_list;
    Animation fadeInAnimation;
    public ActiveCouponAdapter(Context cContext, ArrayList<LoadInHomeArrayList> coupon_collection_list) {
        this.cContext = cContext;
        this.coupon_collection_list = coupon_collection_list;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }
    @NonNull
    @NotNull
    @Override
    public ActiveCouponAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.active_coupon_adapter, parent, false);
        return new ActiveCouponAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ActiveCouponAdapter.ViewHolder holder, int position) {
        try {

            final LoadInHomeArrayList model = coupon_collection_list.get(position);

            holder.tvitem.setText(model.getTransactionId());
            holder.tvavailable.setText(model.getEmp_ID());
        }catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    @Override
    public int getItemCount() {
            return coupon_collection_list.size();
        }
        public static class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvitem,tvavailable;




            public ViewHolder(@NonNull View itemView) {
                super(itemView);
                tvitem = itemView.findViewById(R.id.tv_item);
                tvavailable = itemView.findViewById(R.id.tv_available);



            }

        }
}
