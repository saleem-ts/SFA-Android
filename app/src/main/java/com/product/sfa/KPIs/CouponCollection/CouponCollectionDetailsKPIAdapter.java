package com.product.sfa.KPIs.CouponCollection;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionBookDetailActivity;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CouponCollectionDetailsKPIAdapter extends RecyclerView.Adapter<CouponCollectionDetailsKPIAdapter.ViewHolder> {
    private static final int REQUEST_CODE_COUPON_DETAIL = 1;
    private Context cContext;
    private ArrayList<CouponCollectionDataModel> item_list;
    String transid;
    Animation fadeInAnimation;
    public CouponCollectionDetailsKPIAdapter(Context cContext, ArrayList<CouponCollectionDataModel> item_list, String transid) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.transid = transid;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }

    @NotNull
    @Override
    public CouponCollectionDetailsKPIAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.coupon_collection_detail_kpi_adapter, parent, false);
        return new CouponCollectionDetailsKPIAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NotNull CouponCollectionDetailsKPIAdapter.@NonNull ViewHolder holder, int position) {
       try{
        final CouponCollectionDataModel model = item_list.get(position);
//        String cpdAdjHigherQtyString = model.getCpd_AdjHigherQty();
//        int cpdAdjHigherQty = Integer.parseInt(cpdAdjHigherQtyString);
//        if (cpdAdjHigherQty == 0) {
//            holder.rl_customer_detail.setBackgroundColor(Color.WHITE);
//        }else{
//            holder.rl_customer_detail.setBackgroundColor(Color.parseColor("#FFCDD2"));
//        }

        holder.tvTransactionId.setText( model.getCpm_Name());
        holder.tvSys.setText(model.getCpd_HigherQty());
        holder.tvAdj.setText(model.getCpd_AdjHigherQty());
        holder.tvColl.setText(model.getCpd_FinalHigherQty());
        holder.rl_customer_detail.setOnClickListener(view -> {
//            holder.rl_customer_detail.startAnimation(fadeInAnimation);

            Intent intent = new Intent(cContext, CouponCollectionBookDetaiKPIlActivity.class);
            intent.putExtra("transid",transid);
            intent.putExtra("cpmid",model.getCpm_ID());
            intent.putExtra("qty",model.getCpd_FinalHigherQty());
            intent.putExtra("sysqty",model.getCpd_HigherQty());
            cContext.startActivity(intent);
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
        TextView tvTransactionId;
        TextView tvSys;
        TextView tvAdj;
        TextView tvColl;
        RelativeLayout rl_customer_detail;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTransactionId = itemView.findViewById(R.id.tv_item_name);
            tvSys = itemView.findViewById(R.id.tv_cs_adj_price_good_stock_adapter);
            tvAdj = itemView.findViewById(R.id.tv_cs_bal_price_good_stock_adapter);
            tvColl = itemView.findViewById(R.id.tv_cs_Li_price_good_stock_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_good_stk_parent_adapter);

        }

    }
    public void updateList(ArrayList<CouponCollectionDataModel> list) {
        item_list = list;
        notifyDataSetChanged();
    }
}
