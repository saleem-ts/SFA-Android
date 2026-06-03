package com.product.sfa.actionhistory.ahCouponRedeem;

import android.content.Context;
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
import com.product.sfa.inventory.coupons.couponCollection.SerialNumberListener;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class AHCouponRedeemLeafAdapter  extends RecyclerView.Adapter<AHCouponRedeemLeafAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<CouponRedeemDataModel> item_list;
    Animation fadeInAnimation;
    SerialNumberListener listener_two;
    public AHCouponRedeemLeafAdapter(Context cContext, ArrayList<CouponRedeemDataModel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }

    @NotNull
    @Override
    public AHCouponRedeemLeafAdapter.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_leaf_ah_adapter, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        final CouponRedeemDataModel model = item_list.get(position);
        holder.tvCouponName.setText( model.getLeafNumber());

    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvCouponName;
        ImageView ivCheck;
        RelativeLayout rl_checked,rl_customer_detail;
        public ViewHolder(View view) {
            super(view);
            ivCheck = itemView.findViewById(R.id.iv_must_sell);
            tvCouponName = itemView.findViewById(R.id.tv_item_name);
            rl_customer_detail = itemView.findViewById(R.id.rl_good_stk_parent_adapter);
            rl_checked=itemView.findViewById(R.id.rl_cs_pc_good_stk_adapter_load_out);
        }
    }
}
