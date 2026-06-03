package com.product.sfa.inventory.coupons.copuonReturn.couponReturnNew;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.copuonReturn.SerialListener;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;

import java.util.ArrayList;

public class CouponReturnBookDetailNewAdapter extends RecyclerView.Adapter<CouponReturnBookDetailNewAdapter.ViewHolder> {

    private Context cContext;
    private ArrayList<CouponCollectionDataModel> item_list;
    private SerialListener listener_two;
    private OnCheckedCountChangeListener countChangeListener;

    public interface OnCheckedCountChangeListener {
        void onCheckedCountChange(int inHandCount, int adjustCount, int offloadCount);
    }
    public CouponReturnBookDetailNewAdapter(Context cContext, ArrayList<CouponCollectionDataModel> item_list, OnCheckedCountChangeListener countChangeListener) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.listener_two = (SerialListener) cContext;
        this.countChangeListener = countChangeListener;
    }

    @NonNull
    @Override
    public CouponReturnBookDetailNewAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_coupon_return_book_detail_new, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        try{
        final CouponCollectionDataModel model = item_list.get(position);

        holder.tvItemName.setText(model.getCpb_BookNumber());


        // Check the states
        if ("Y".equals(model.getAdjChecked())) {
            holder.ivCheckAdjust.setImageResource(R.drawable.coupon_red_cancel);
        } else {
            holder.ivCheckAdjust.setImageResource(R.drawable.coupon_white_cancel);
        }

        if ("Y".equals(model.getOffloadChecked())) {
            holder.ivCheckOffload.setImageResource(R.drawable.coupon_offload);
        } else {
            holder.ivCheckOffload.setImageResource(R.drawable.coupon_onload);
        }

        if ("Y".equals(model.getIs_checked())) {
            holder.ivInHand.setImageResource(R.drawable.coupon_check);
        } else {
            holder.ivInHand.setImageResource(R.drawable.coupon_uncheck);
        }

        // Handle click events
        holder.rlAdjChecked.setOnClickListener(v -> {
            if (!"Adjust".equals(model.getIs_checked())) {
                updateModelState(holder, model, "Adjust");
            } else {
                updateModelState(holder, model, "");
            }
        });

        holder.rl_checkedOffload.setOnClickListener(v -> {
            if (!"Offload".equals(model.getIs_checked())) {
                updateModelState(holder, model, "Offload");
            } else {
                updateModelState(holder, model, "");
            }
        });

        holder.rlKeepInHand.setOnClickListener(v -> {
            if (!"InHand".equals(model.getIs_checked())) {
                updateModelState(holder, model, "InHand");
            } else {
                updateModelState(holder, model, "");
            }
        });
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void updateInitialState(ViewHolder holder, CouponCollectionDataModel model) {
        if ("Y".equals(model.getAdjChecked())) {
            holder.ivCheckAdjust.setImageResource(R.drawable.coupon_red_cancel);
        } else {
            holder.ivCheckAdjust.setImageResource(R.drawable.coupon_white_cancel);
        }

        if ("Y".equals(model.getOffloadChecked())) {
            holder.ivCheckOffload.setImageResource(R.drawable.coupon_offload);
        } else {
            holder.ivCheckOffload.setImageResource(R.drawable.coupon_onload);
        }

        if ("Y".equals(model.getIs_checked())) {
            holder.ivInHand.setImageResource(R.drawable.coupon_check);
        } else {
            holder.ivInHand.setImageResource(R.drawable.coupon_uncheck);
        }

        // Notify the listener to update counts
        notifyCheckedCounts();
    }
    private void updateModelState(ViewHolder holder, CouponCollectionDataModel model, String newState) {
        try{
        // Update the state in the model
        model.setIs_checked(newState);

        switch (newState) {
            case "Adjust":
                holder.ivCheckAdjust.setImageResource(R.drawable.coupon_red_cancel);
                holder.ivCheckOffload.setImageResource(R.drawable.coupon_onload);
                holder.ivInHand.setImageResource(R.drawable.coupon_uncheck);
                model.setAdjChecked("Y");
                model.setOffloadChecked("N");
                model.setIs_checked("N");
                break;
            case "Offload":
                holder.ivCheckOffload.setImageResource(R.drawable.coupon_offload);
                holder.ivCheckAdjust.setImageResource(R.drawable.coupon_white_cancel);
                holder.ivInHand.setImageResource(R.drawable.coupon_uncheck);
                model.setAdjChecked("N");
                model.setOffloadChecked("Y");
                model.setIs_checked("N");
                break;
            case "InHand":
                holder.ivInHand.setImageResource(R.drawable.coupon_check);
                holder.ivCheckAdjust.setImageResource(R.drawable.coupon_white_cancel);
                holder.ivCheckOffload.setImageResource(R.drawable.coupon_onload);
                model.setAdjChecked("N");
                model.setOffloadChecked("N");
                model.setIs_checked("Y");
                break;
            default:
                // This ensures that 'InHand' is selected if none of the other states are.
                holder.ivInHand.setImageResource(R.drawable.coupon_check);
                holder.ivCheckAdjust.setImageResource(R.drawable.coupon_white_cancel);
                holder.ivCheckOffload.setImageResource(R.drawable.coupon_onload);
                model.setAdjChecked("N");
                model.setOffloadChecked("N");
                model.setIs_checked("Y");
                break;
        }

        // Notify listener (e.g., activity) about the update
        listener_two.SerialDataupdate(holder.getAdapterPosition(), model.getCpb_ID(), newState);

        notifyCheckedCounts();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    private void notifyCheckedCounts() {
        try{
        int inHandCount = 0;
        int adjustCount = 0;
        int offloadCount = 0;

        for (CouponCollectionDataModel model : item_list) {
            if ("Y".equals(model.getIs_checked())) {
                inHandCount++;
            }
            if ("Y".equals(model.getAdjChecked())) {
                adjustCount++;
            }
            if ("Y".equals(model.getOffloadChecked())) {
                offloadCount++;
            }
        }

        // Log the counts for debugging
        Log.d("CouponAdapter", "InHand: " + inHandCount + ", Adjust: " + adjustCount + ", Offload: " + offloadCount);

        if (countChangeListener != null) {
            Log.d("CouponAdapter", "Notifying listener with counts");
            countChangeListener.onCheckedCountChange(inHandCount, adjustCount, offloadCount);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    @Override
    public int getItemCount() {
        return item_list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemName;
        ImageView ivCheckOffload, ivCheckAdjust, ivInHand;
        RelativeLayout rl_customer_detail;
        LinearLayout rl_checkedOffload,rlAdjChecked,rlKeepInHand;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivCheckOffload = itemView.findViewById(R.id.iv_offload);
            ivCheckAdjust = itemView.findViewById(R.id.iv_adjust);
            ivInHand = itemView.findViewById(R.id.iv_keep);
            tvItemName = itemView.findViewById(R.id.tv_item_name);
            rl_customer_detail = itemView.findViewById(R.id.rl_good_stk_parent_adapter);
            rl_checkedOffload = itemView.findViewById(R.id.rl_offload);
            rlAdjChecked = itemView.findViewById(R.id.rl_adj_adapter_load_out);
            rlKeepInHand = itemView.findViewById(R.id.rl_cs_pc_good_stk_adapter_load_out);
        }
    }

    public void updateList(ArrayList<CouponCollectionDataModel> list) {
        item_list = list;
        notifyDataSetChanged();
    }
}

