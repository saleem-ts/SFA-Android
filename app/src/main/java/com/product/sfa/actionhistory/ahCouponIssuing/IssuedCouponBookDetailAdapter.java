package com.product.sfa.actionhistory.ahCouponIssuing;

import android.app.Activity;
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

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialNumberListener;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class IssuedCouponBookDetailAdapter extends RecyclerView.Adapter<IssuedCouponBookDetailAdapter.ViewHolder> {

    private Context cContext;
    private ArrayList<SerialArrayList> item_list;
//    String Cpmname;
    Animation fadeInAnimation;
//    SerialNumberListener listener_two;

    public IssuedCouponBookDetailAdapter(Context cContext, ArrayList<SerialArrayList> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;
//        this.Cpmname=Cpmname;
//        this.listener_two = (SerialNumberListener) cContext;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }


    @Override
    public IssuedCouponBookDetailAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_issued_coupon_book_detail, parent, false);
        return new IssuedCouponBookDetailAdapter.ViewHolder(view);    }

    @Override
    public void onBindViewHolder(IssuedCouponBookDetailAdapter.ViewHolder holder, int position) {
        final SerialArrayList model = item_list.get(position);
//        if(model.getIsChecked().equals("Y")){
//            holder.ivCheck.setImageResource(R.drawable.checked);
//        }else{
//            holder.ivCheck.setImageResource(R.drawable.unchecked);
//        }
        holder.tvCouponName.setText( model.getCpb_BookNumber());
        holder.tvLeafCount.setText( model.getCpm_NoOfLeaf());
    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvCouponName,tvLeafCount;
        ImageView ivCheck;
        RelativeLayout rl_customer_detail,rl_checked;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivCheck = itemView.findViewById(R.id.iv_must_sell);
            tvCouponName = itemView.findViewById(R.id.tv_item_name);
            tvLeafCount = itemView.findViewById(R.id.tv_qty);
            rl_customer_detail = itemView.findViewById(R.id.rl_good_stk_parent_adapter);
            rl_checked=itemView.findViewById(R.id.rl_cs_pc_good_stk_adapter_load_out);

        }

    }
    public void updateList(ArrayList<SerialArrayList> list) {
        item_list = list;
        notifyDataSetChanged();
    }
}
