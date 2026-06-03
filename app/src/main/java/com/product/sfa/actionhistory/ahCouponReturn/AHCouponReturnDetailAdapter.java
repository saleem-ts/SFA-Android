package com.product.sfa.actionhistory.ahCouponReturn;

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
import com.product.sfa.actionhistory.ahCouponCollection.AHCouponCollectionBookDetailActivity;
import com.product.sfa.actionhistory.ahCouponCollection.AHCouponCollectionDetailAdapter;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHCouponReturnDetailAdapter  extends RecyclerView.Adapter<AHCouponReturnDetailAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<CouponCollectionDataModel> item_list;
    String cphId;
    Animation fadeInAnimation;
    public AHCouponReturnDetailAdapter(Context cContext, ArrayList<CouponCollectionDataModel> item_list, String cphId) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.cphId = cphId;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }

    @Override
    public AHCouponReturnDetailAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ah_coupon_return_detail_adapter, parent, false);
        return new AHCouponReturnDetailAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AHCouponReturnDetailAdapter.ViewHolder holder, int position) {
        final CouponCollectionDataModel model = item_list.get(position);

        holder.rl_customer_detail.setBackgroundColor(Color.WHITE);

        holder.tvTransactionId.setText( model.getCpm_Name());
        holder.tvSys.setText(model.getCrd_HigherQty());
        holder.tvAdj.setText(model.getCrd_AdjHigherQty());
        holder.tvOffload.setText(model.getCrd_OffloadQty());
        holder.tvColl.setText(model.getCrd_FinalHigherQty());
        holder.rl_customer_detail.setOnClickListener(view -> {
            holder.rl_customer_detail.startAnimation(fadeInAnimation);

            Intent intent = new Intent(cContext, AHCouponReturnBookDetailActivity.class);

            intent.putExtra("crdId",model.getCrd_ID());
            intent.putExtra("CrhId",model.getCrd_crh_ID());
            intent.putExtra("CphID",cphId);
            intent.putExtra("cpmId",model.getCrd_cpm_ID());
            intent.putExtra("Index",String.valueOf(position));
            intent.putExtra("CpmName", model.getCpm_Name());
            intent.putExtra("CpmImage", model.getCpm_Image());
            intent.putExtra("leafCount", model.getLeaf_count());
            intent.putExtra("Sys", model.getCrd_HigherQty());
            intent.putExtra("Coll", model.getCrd_FinalHigherQty());
            intent.putExtra("Adj", model.getCrd_AdjHigherQty());
            intent.putExtra("offloadQty", model.getCrd_OffloadQty());
            intent.putExtra("Status", model.getStatus());
            cContext.startActivity(intent);

//            intent.putExtra("status", model.getStatus());

//            ((Activity) cContext).startActivityForResult(intent, REQUEST_CODE_COUPON_DETAIL);
        });
    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTransactionId;
        TextView tvSys;
        TextView tvAdj;
        TextView tvColl,tvOffload;
        RelativeLayout rl_customer_detail;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTransactionId = itemView.findViewById(R.id.tv_item_name);
            tvSys = itemView.findViewById(R.id.iv_cs_offload_price_good_stock_adapter);
            tvAdj = itemView.findViewById(R.id.tv_cs_adj_price_good_stock_adapter);
            tvOffload= itemView.findViewById(R.id.tv_cs_bal_price_good_stock_adapter);
            tvColl = itemView.findViewById(R.id.tv_cs_Li_price_good_stock_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_good_stk_parent_adapter);

        }

    }
    public void updateList(ArrayList<CouponCollectionDataModel> list) {
        item_list = list;
        notifyDataSetChanged();
    }
}
