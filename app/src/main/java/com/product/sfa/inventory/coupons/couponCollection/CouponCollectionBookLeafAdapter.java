package com.product.sfa.inventory.coupons.couponCollection;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CouponCollectionBookLeafAdapter extends RecyclerView.Adapter<CouponCollectionBookLeafAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<SerialLeafArrayList> item_list;
    Animation fadeInAnimation;

    public CouponCollectionBookLeafAdapter(Context cContext, ArrayList<SerialLeafArrayList> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }

    @NonNull
    @NotNull
    @Override
    public CouponCollectionBookLeafAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.coupon_leaf_detail_adapter, parent, false);
        return new CouponCollectionBookLeafAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull CouponCollectionBookLeafAdapter.ViewHolder holder, int position) {
        try{
        final SerialLeafArrayList model = item_list.get(position);
        holder.tvItemName.setText( model.getCbl_LeafNumber());
        } catch (Exception ex) {
            ex.printStackTrace();
           }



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
    public void updateList(ArrayList<SerialLeafArrayList> list) {
        item_list = list;
        notifyDataSetChanged();
    }
}
