package com.product.sfa.actionhistory.ahCouponRedeem;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.SerialNumberListener;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class AHCouponRedeemBottleAdapter extends RecyclerView.Adapter<AHCouponRedeemBottleAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<CouponRedeemDataModel> item_list;
    Animation fadeInAnimation;
    SerialNumberListener listener_two;
    public AHCouponRedeemBottleAdapter(Context cContext, ArrayList<CouponRedeemDataModel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }

    @NotNull
    @Override
    public AHCouponRedeemBottleAdapter.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_bottle_ah_adapter, parent, false);
        return new AHCouponRedeemBottleAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        final CouponRedeemDataModel model = item_list.get(position);
        holder.tvCouponName.setText( model.getBottleID());
        holder.tvCouponDesc.setText( model.getBottleName());
        holder.etRetQty.setText( model.getBottleQty());


    }

    @Override
    public int getItemCount() {
        return item_list.size();    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvCouponName,tvCouponDesc;
        TextView tvVanStock;
        ImageView ivplus,ivminus;
        TextView etRetQty;
        public ViewHolder(View view) {
            super(view);
            tvCouponName = itemView.findViewById(R.id.tv_coupon_name);
            tvCouponDesc = itemView.findViewById(R.id.tv_coupon_desc);
            etRetQty= itemView.findViewById(R.id.tv_selected);
        }
    }
}
