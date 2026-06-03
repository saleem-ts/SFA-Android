package com.product.sfa.inventory.coupons.couponInHand;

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
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.login.LoginSharedPref;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CouponInHandDetailAdapter extends RecyclerView.Adapter<CouponInHandDetailAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<CouponCollectionDataModel> item_list;
    Animation fadeInAnimation;
    public CouponInHandDetailAdapter(Context cContext, ArrayList<CouponCollectionDataModel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }
    @Override
    public CouponInHandDetailAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.coupon_in_hand_detail_adapter, parent, false);
        return new CouponInHandDetailAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NotNull CouponInHandDetailAdapter.@NonNull ViewHolder holder, int position) {
        try{
        final CouponCollectionDataModel model = item_list.get(position);
        holder.tvItemName.setText( model.getCpb_BookNumber());
        holder.tvLeafCount.setText( model.getLeaf_count());
        holder.rl_book.setOnClickListener(view -> {
            holder.rl_book.startAnimation(fadeInAnimation);
            if (LoginSharedPref.getrot_EnableCouponLeaf().equals("Y")) {
                Intent intent = new Intent(cContext, CouponInHandBookLeafActivity.class);
                intent.putExtra("CpbID",model.getCpb_ID());
                intent.putExtra("CpmName",model.getCpm_Name());
                intent.putExtra("CpmImage",model.getCpm_Image());
                intent.putExtra("booknumber",model.getCpb_BookNumber());
                cContext.startActivity(intent);
            }
            else {
                Toast.makeText(cContext, "You are not permitted to view Book leaf details.", Toast.LENGTH_SHORT).show();
            }


        });
        }catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemName,tvLeafCount;
        ImageView ivArrow;
        RelativeLayout rl_book;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tv_item_name);
            tvLeafCount = itemView.findViewById(R.id.tv_leaflets_count);
            ivArrow = itemView.findViewById(R.id.iv_arrow);
            rl_book = itemView.findViewById(R.id.rl_book);

        }

    }
    public void updateList(ArrayList<CouponCollectionDataModel> list) {
        item_list = list;
        notifyDataSetChanged();
    }
}
