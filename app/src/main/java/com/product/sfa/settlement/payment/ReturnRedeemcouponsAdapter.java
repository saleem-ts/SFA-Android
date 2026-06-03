package com.product.sfa.settlement.payment;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialNumberListener;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class ReturnRedeemcouponsAdapter extends RecyclerView.Adapter<ReturnRedeemcouponsAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<SerialArrayList> item_list;
    Animation fadeInAnimation;
    SerialNumberListener listener_two;
    public ReturnRedeemcouponsAdapter(Context cContext, ArrayList<SerialArrayList> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.listener_two = (SerialNumberListener) cContext;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }

    @NonNull
    @NotNull
    @Override
    public ReturnRedeemcouponsAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_redeemcoupons_adapter, parent, false);
        return new ReturnRedeemcouponsAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ReturnRedeemcouponsAdapter.ViewHolder holder, int position) {
        final SerialArrayList model = item_list.get(position);
        holder.tvCouponName.setText( model.getCbl_BookLeaf());
        if(model.getIsChecked().equals("Y")){
            holder.ivCheck.setImageResource(R.drawable.checked);
        }else{
            holder.ivCheck.setImageResource(R.drawable.unchecked);
        }
        holder.rl_checked.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getIsChecked().equals("Y")) {
                    holder.ivCheck.setImageResource(R.drawable.unchecked);
                    model.setIsChecked("N");
                    notifyItemChanged(position);
                    listener_two.SerialDataupdate(position,model.getCbl_ID(),"N");

                } else {
                    holder.ivCheck.setImageResource(R.drawable.checked);
                    model.setIsChecked("Y");
                    notifyItemChanged(position);
                    listener_two.SerialDataupdate(position,model.getCbl_ID(),"Y");
                }

            }

        });
    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvCouponName;
        ImageView ivCheck;
        RelativeLayout rl_customer_detail,rl_checked;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivCheck = itemView.findViewById(R.id.iv_must_sell);
            tvCouponName = itemView.findViewById(R.id.tv_item_name);
            rl_customer_detail = itemView.findViewById(R.id.rl_good_stk_parent_adapter);
            rl_checked=itemView.findViewById(R.id.rl_cs_pc_good_stk_adapter_load_out);

        }

    }
    public void updateList(ArrayList<SerialArrayList> list) {
        item_list = list;
        notifyDataSetChanged();
    }
}
