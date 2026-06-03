package com.product.sfa.actionhistory.ahloadout.ahBottleReturnLO;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHBottleReturnLOAdapter extends RecyclerView.Adapter<AHBottleReturnLOAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<CouponCollectionDataModel> bottle_return_list;
    Animation fadeInAnimation;
    public AHBottleReturnLOAdapter(Context cContext, ArrayList<CouponCollectionDataModel> bottle_return_list) {
        this.cContext = cContext;
        this.bottle_return_list = bottle_return_list;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }
    @Override
    public AHBottleReturnLOAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.coupon_collection_adapter, parent, false);
        return new AHBottleReturnLOAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AHBottleReturnLOAdapter.ViewHolder holder, int position) {
        final CouponCollectionDataModel model = bottle_return_list.get(position);

        holder.tvCphID.setText(model.getCph_Number());
        holder.tvDate.setText(model.getDate());
        holder.tvTime.setText(model.getTime());

        holder.rl_customer_detail.setOnClickListener(view -> {
            holder.rl_customer_detail.startAnimation(fadeInAnimation);

            Intent intent = new Intent(cContext, AHBottleReturnLODetailActivity.class);
            intent.putExtra("CphID",model.getCph_ID());
            intent.putExtra("CphNumber", model.getCph_Number());
            intent.putExtra("Date", model.getDate());
            intent.putExtra("Time", model.getTime());
            cContext.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return bottle_return_list.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvCphID;
        TextView tvDate;
        TextView tvTime;
        RelativeLayout rl_customer_detail;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvCphID = itemView.findViewById(R.id.tv_transaction_id_laoadin_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_loadin_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_loadin_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);

        }

    }

    public void updateList(ArrayList<CouponCollectionDataModel> list) {
        bottle_return_list = list;
        notifyDataSetChanged();

    }
}
