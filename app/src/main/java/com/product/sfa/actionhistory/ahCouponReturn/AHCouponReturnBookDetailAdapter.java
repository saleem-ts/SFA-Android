package com.product.sfa.actionhistory.ahCouponReturn;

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
import com.product.sfa.actionhistory.ahCouponCollection.AHCouponCollectionBookDetailAdapter;
import com.product.sfa.actionhistory.ahCouponCollection.AHCouponCollectionBookLeafActivity;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialNumberListener;
import com.product.sfa.login.LoginSharedPref;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHCouponReturnBookDetailAdapter extends RecyclerView.Adapter<AHCouponReturnBookDetailAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<SerialArrayList> item_list;
    String Cpmname;
    String CpmImage,leafCount;
    Animation fadeInAnimation;
    SerialNumberListener listener_two;
    public AHCouponReturnBookDetailAdapter(Context cContext, ArrayList<SerialArrayList> item_list,String Cpmname,String CpmImage,String leafCount) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.Cpmname=Cpmname;
        this.CpmImage=CpmImage;
        this.leafCount=leafCount;

        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }

    @Override
    public AHCouponReturnBookDetailAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ah_coupon_return_book_detail_adapter, parent, false);
        return new AHCouponReturnBookDetailAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AHCouponReturnBookDetailAdapter.ViewHolder holder, int position) {
        final SerialArrayList model = item_list.get(position);

        holder.tvItemName.setText( model.getCrb_BookNumber());
        holder.tvLeafCount.setText( leafCount);
    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemName,tvLeafCount;
        ImageView ivCheck;
        RelativeLayout rl_customer_detail,rl_checked;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivCheck = itemView.findViewById(R.id.iv_must_sell);
            tvItemName = itemView.findViewById(R.id.tv_item_name);
            rl_customer_detail = itemView.findViewById(R.id.rl_good_stk_parent_adapter);
            rl_checked=itemView.findViewById(R.id.rl_cs_pc_good_stk_adapter_load_out);
            tvLeafCount=itemView.findViewById(R.id.tv_qty);

        }

    }
    public void updateList(ArrayList<SerialArrayList> list) {
        item_list = list;
        notifyDataSetChanged();
    }
}
