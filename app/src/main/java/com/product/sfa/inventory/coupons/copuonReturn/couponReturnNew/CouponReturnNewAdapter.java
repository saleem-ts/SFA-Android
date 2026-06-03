package com.product.sfa.inventory.coupons.copuonReturn.couponReturnNew;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CouponReturnNewAdapter extends RecyclerView.Adapter<CouponReturnNewAdapter.ViewHolder> {
    private static final int REQUEST_CODE_COUPON_DETAIL = 1;
    private Context cContext;
    private ArrayList<StockDataModel> item_list;
    String cphId;
    Animation fadeInAnimation;
    public CouponReturnNewAdapter(Context cContext, ArrayList<StockDataModel> item_list, String cphId) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.cphId = cphId;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }
    @NotNull
    @Override
    public CouponReturnNewAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.coupon_retun_new_adapter, parent, false);
        return new CouponReturnNewAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NotNull CouponReturnNewAdapter.@NonNull ViewHolder holder, int position) {
        try{
        final StockDataModel model = item_list.get(position);
        String cpdAdjHigherQtyString = model.getAdj_qty();
        int cpdAdjHigherQty = Integer.parseInt(cpdAdjHigherQtyString);
        if (cpdAdjHigherQty == 0) {
//            holder.ll_bottom_section.setBackgroundColor(Color.cardborder);
            holder.ll_bottom_section.setBackgroundResource(R.drawable.ash_inventory_loadin_detail);

        }else{
//            holder.ll_bottom_section.setBackgroundColor(Color.parseColor("#FFCDD2"));
            holder.ll_bottom_section.setBackgroundResource(R.drawable.red_inventory_loadin_detail);

        }

        holder.tv_Cpm_Code.setText( model.getCpm_Code());
        holder.tvItemName.setText( model.getItemName());
        holder.tvInHand.setText(model.getQuantity());
        holder.tvAdj.setText(model.getAdj_qty());
        holder.tvRet.setText(model.getRet_qty());
        holder.tvOffload.setText(model.getOffloadqty());
        holder.rl_return.setOnClickListener(view -> {
            holder.rl_return.startAnimation(fadeInAnimation);

            Intent intent = new Intent(cContext, CouponReturnDetailNewActivity.class);
            intent.putExtra("CpmID",model.getItem_id());
            intent.putExtra("CphID",cphId);
            intent.putExtra("Index",String.valueOf(position));
            intent.putExtra("CpmName", model.getItemName());
            intent.putExtra("CpmImage", model.getItemImg());
            intent.putExtra("Sys", model.getQuantity());
            intent.putExtra("Coll", model.getRet_qty());
            intent.putExtra("adj", model.getAdj_qty());
            intent.putExtra("offloadQty", model.getOffloadqty());
            intent.putExtra("CpmCode", model.getCpm_Code());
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
        TextView tvItemName,tv_Cpm_Code;
        TextView tvInHand;
        TextView tvAdj;
        TextView tvRet;
        TextView tvOffload;
        RelativeLayout rl_return;
        LinearLayout ll_bottom_section;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvItemName = itemView.findViewById(R.id.tv_item_name);
            tvInHand  = itemView.findViewById(R.id.tv_in_hand);
            tvAdj = itemView.findViewById(R.id.tv_adj);
            tvRet = itemView.findViewById(R.id.tv_ret);
            tvOffload = itemView.findViewById(R.id.tv_offload);
            rl_return = itemView.findViewById(R.id.rl_good_stk_parent_adapter);
            ll_bottom_section = itemView.findViewById(R.id.ll_bottom_section);
            tv_Cpm_Code = itemView.findViewById(R.id.tv_Cpm_Code);

        }

    }
    public void updateList(ArrayList<StockDataModel> list) {
        item_list = list;
        notifyDataSetChanged();
    }
}
