package com.product.sfa.inventory.coupons.couponInHand.newcouponinhand;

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

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponInHand.CouponInHandBookLeafActivity;
import com.product.sfa.inventory.coupons.couponInHand.CouponInHandDetailAdapter;
import com.product.sfa.login.LoginSharedPref;

import java.util.ArrayList;


public class CouponInHandDetailsNewAdapter extends RecyclerView.Adapter<CouponInHandDetailsNewAdapter.ViewHolder>{

    private Context cContext;
    private ArrayList<CouponCollectionDataModel> item_list;
    Animation fadeInAnimation;
    String CpmName;
    public CouponInHandDetailsNewAdapter(Context cContext, ArrayList<CouponCollectionDataModel> item_list,String CpmName) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.CpmName=CpmName;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }

    @NonNull
    @Override
    public CouponInHandDetailsNewAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.new_coupon_in_hand_detail_newadapter, parent, false);
        return new CouponInHandDetailsNewAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CouponInHandDetailsNewAdapter.ViewHolder holder, int position) {
        try{
            final CouponCollectionDataModel model = item_list.get(position);
            holder.tvItemName.setText( model.getCpb_BookNumber());
            holder.tvLeafCount.setText( model.getLeaf_count());
            holder.rl_book.setOnClickListener(view -> {
                holder.rl_book.startAnimation(fadeInAnimation);
                if (LoginSharedPref.getrot_EnableCouponLeaf().equals("Y")) {
                    Intent intent = new Intent(cContext, NewCouponInHandBookLeafDetailsActivity.class);
                    intent.putExtra("CpbID",model.getCpb_ID());
                    intent.putExtra("CpmName",CpmName);
                    intent.putExtra("CpmImage",model.getCpm_Image());
                    intent.putExtra("CpmCode",model.getCpm_Code());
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

        public ViewHolder(@org.checkerframework.checker.nullness.qual.NonNull View itemView) {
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
