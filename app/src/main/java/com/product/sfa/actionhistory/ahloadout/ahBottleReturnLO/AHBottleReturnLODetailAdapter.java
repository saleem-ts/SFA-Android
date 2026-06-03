package com.product.sfa.actionhistory.ahloadout.ahBottleReturnLO;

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
import com.product.sfa.actionhistory.ahCouponCollection.AHCouponCollectionDetailAdapter;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHBottleReturnLODetailAdapter  extends RecyclerView.Adapter<AHBottleReturnLODetailAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<CouponCollectionDataModel> item_list;
    String cphId;
    Animation fadeInAnimation;
    public AHBottleReturnLODetailAdapter(Context cContext, ArrayList<CouponCollectionDataModel> item_list,String cphId) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.cphId = cphId;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }
    @Override
    public AHBottleReturnLODetailAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.bottle_return_detail_adapter, parent, false);
        return new AHBottleReturnLODetailAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AHBottleReturnLODetailAdapter.ViewHolder holder, int position) {
        final CouponCollectionDataModel model = item_list.get(position);
        holder.tvItemCode.setText( model.getItem_Code());
        holder.tvItemName.setText( model.getItem_Name());
        holder.tvSys.setText(model.getCpd_HigherQty());
        holder.tvAdj.setText(model.getCpd_AdjHigherQty());
        holder.tvColl.setText(model.getCpd_FinalHigherQty());
    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemCode;
        TextView tvItemName;
        TextView tvSys;
        TextView tvAdj;
        TextView tvColl;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvItemCode = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            tvItemName = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvSys = itemView.findViewById(R.id.tv_cs_adj_price_good_stock_adapter);
            tvAdj = itemView.findViewById(R.id.tv_cs_bal_price_good_stock_adapter);
            tvColl = itemView.findViewById(R.id.tv_cs_Li_price_good_stock_adapter);

        }

    }
    public void updateList(ArrayList<CouponCollectionDataModel> list) {
        item_list = list;
        notifyDataSetChanged();
    }
}
