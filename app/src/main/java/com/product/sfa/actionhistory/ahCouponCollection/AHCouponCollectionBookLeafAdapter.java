package com.product.sfa.actionhistory.ahCouponCollection;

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
import com.product.sfa.inventory.coupons.couponCollection.SerialLeafArrayList;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHCouponCollectionBookLeafAdapter extends RecyclerView.Adapter<AHCouponCollectionBookLeafAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<SerialLeafArrayList> item_list;
    Animation fadeInAnimation;

    public AHCouponCollectionBookLeafAdapter(Context cContext, ArrayList<SerialLeafArrayList> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }

    @Override
    public AHCouponCollectionBookLeafAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.coupon_leaf_detail_adapter, parent, false);
        return new AHCouponCollectionBookLeafAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AHCouponCollectionBookLeafAdapter.ViewHolder holder, int position) {
        final SerialLeafArrayList model = item_list.get(position);
        holder.tvItemName.setText( model.getCbl_LeafNumber());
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
