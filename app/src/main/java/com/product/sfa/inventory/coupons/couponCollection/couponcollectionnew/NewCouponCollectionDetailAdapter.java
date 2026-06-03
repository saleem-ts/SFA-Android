package com.product.sfa.inventory.coupons.couponCollection.couponcollectionnew;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;

import java.util.ArrayList;

public class NewCouponCollectionDetailAdapter extends RecyclerView.Adapter<NewCouponCollectionDetailAdapter.ViewHolder> {

    private static final int REQUEST_CODE_COUPON_DETAIL = 1;
    private Context cContext;
    private ArrayList<CouponCollectionDataModel> item_list;
    String cphId;
    Animation fadeInAnimation;
    public NewCouponCollectionDetailAdapter(Context cContext, ArrayList<CouponCollectionDataModel> item_list,String cphId) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.cphId = cphId;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }

    @NonNull
    @Override
    public NewCouponCollectionDetailAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.new_coupon_collection_detail_adapter, parent, false);
        return new NewCouponCollectionDetailAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NewCouponCollectionDetailAdapter.ViewHolder holder, int position) {
        try{
            final CouponCollectionDataModel model = item_list.get(position);
            String cpdAdjHigherQtyString = model.getCpd_AdjHigherQty();
            int cpdAdjHigherQty = Integer.parseInt(cpdAdjHigherQtyString);
            if (cpdAdjHigherQty == 0) {
//            holder.ll_bottom_section.setBackgroundColor(Color.cardborder);
                holder.ll_bottom_section.setBackgroundResource(R.drawable.ash_inventory_loadin_detail);

            }else{
//            holder.ll_bottom_section.setBackgroundColor(Color.parseColor("#FFCDD2"));
                holder.ll_bottom_section.setBackgroundResource(R.drawable.red_inventory_loadin_detail);

            }


            holder.tvCouponName.setText( model.getCpm_Name());
            holder.tvCouponCode.setText( model.getCpm_Code());
            holder.tvSys.setText(model.getCpd_HigherQty());
            holder.tvAdj.setText(model.getCpd_AdjHigherQty());
            holder.tvColl.setText(model.getCpd_FinalHigherQty());
            holder.rl_customer_detail.setOnClickListener(view -> {
                holder.rl_customer_detail.startAnimation(fadeInAnimation);

                Intent intent = new Intent(cContext, NewCouponCollectionBookDetailsActivity.class);
                intent.putExtra("CpmID",model.getCpd_Cpm_ID());
                intent.putExtra("CpdID",model.getCpd_ID());
                intent.putExtra("CphID",cphId);
                intent.putExtra("Index",String.valueOf(position));
                intent.putExtra("CpmName", model.getCpm_Name());
                intent.putExtra("CpmCode", model.getCpm_Code());
                intent.putExtra("CpmImage", model.getCpm_Image());
                intent.putExtra("Sys", model.getCpd_HigherQty());
                intent.putExtra("Coll", model.getCpd_FinalHigherQty());
                intent.putExtra("Status", model.getStatus());
//            cContext.startActivity(intent);
                ((Activity) cContext).startActivityForResult(intent, REQUEST_CODE_COUPON_DETAIL);
            });
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvCouponName,tvCouponCode;
        TextView tvSys;
        TextView tvAdj;
        TextView tvColl;
        RelativeLayout rl_customer_detail;
        LinearLayout ll_bottom_section;


        public ViewHolder(@org.checkerframework.checker.nullness.qual.NonNull View itemView) {
            super(itemView);

            tvCouponName = itemView.findViewById(R.id.tv_item_name);
            tvCouponCode = itemView.findViewById(R.id.tv_coupon_code);
            tvSys = itemView.findViewById(R.id.tv_sysQty);
            tvAdj = itemView.findViewById(R.id.tv_adjQty);
            tvColl = itemView.findViewById(R.id.tv_finalcolQty);
            ll_bottom_section = itemView.findViewById(R.id.ll_bottom_section);
            rl_customer_detail = itemView.findViewById(R.id.rl_couponcollection_parent_adapter);

        }

    }
    public void updateList(ArrayList<CouponCollectionDataModel> list) {
        item_list = list;
        notifyDataSetChanged();
    }
}
