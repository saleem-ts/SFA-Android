package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;


import com.product.sfa.R;

import java.util.ArrayList;

public class DeliveryPromotionAdapter extends RecyclerView.Adapter<DeliveryPromotionAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<DeliveryPromotionDataModel> itemList;
    Boolean isEditing = false;
    DeliveryPromotionListener listener;

    public DeliveryPromotionAdapter(Context cContext, ArrayList<DeliveryPromotionDataModel> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.listener = (DeliveryPromotionListener) cContext;
    }

    @Override
    public DeliveryPromotionAdapter.ViewHolderItem onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.delivery_promotion_adapter, parent, false);
        return new DeliveryPromotionAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(DeliveryPromotionAdapter.ViewHolderItem holder, int position) {

        DeliveryPromotionDataModel model = itemList.get(position);

        holder.tvItemName.setText(model.getItemName());
        holder.tvItemCode.setText(model.getItem_code());

        holder.etCsBbQty.setText(model.getCase_bb_qty());
        holder.etPcBbQty.setText(model.getPiece_bb_qty());

        holder.tvHuomname.setText(model.getFinHUomName());
        holder.tvLuomName.setText(model.getFinLUomName());

        holder.etCsBbQty.setEnabled(false);
        holder.etPcBbQty.setEnabled(false);


/*
        if(model.getCsplus().equals("0")) {
            holder.ivCsPlus.setVisibility(View.GONE);
            holder.etCsBbQty.setEnabled(false);
            holder.etPcBbQty.setEnabled(false);
        }
        else
        {
            holder.ivCsPlus.setVisibility(View.VISIBLE);
            holder.etCsBbQty.setEnabled(true);
            holder.etPcBbQty.setEnabled(true);


        }
        if(model.getCsminus().equals("0")) {
            holder.ivCsMinus.setVisibility(View.GONE);
        }
        else
        {
            holder.ivCsMinus.setVisibility(View.VISIBLE);
        }

        if(model.getPcplus().equals("0")) {
            holder.ivPcPlus.setVisibility(View.GONE);
        }
        else
        {
            holder.ivPcPlus.setVisibility(View.VISIBLE);
        }
        if(model.getPcminus().equals("0")) {
            holder.ivPcMinus.setVisibility(View.GONE);
        }
        else
        {
            holder.ivPcMinus.setVisibility(View.VISIBLE);
        }

 */

    }


    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvItemName,tvHuomname,tvLuomName, tvCsSalesQty,tvPcSalesQty,tvCsQualQty,tvPcQualQty,tvCsAssignQty,tvPcAssignQty, tvItemCode;
        EditText etCsBbQty,etPcBbQty;
        ImageView ivCsMinus,ivPcMinus,ivCsPlus,ivPcPlus;
        RelativeLayout rlReturnPromotion;


        public ViewHolderItem(View itemView) {
            super(itemView);

            tvItemName = itemView.findViewById(R.id.tv_item_name_return_promotion_adapter);
            etCsBbQty = itemView.findViewById(R.id.et_cs_bb_qty_return_promotion_adapter);
            etPcBbQty = itemView.findViewById(R.id.et_pc_bb_qty_return_promotion_adapter);
            tvHuomname = itemView.findViewById(R.id.tv_cs_van_good_stock_adapter);
            tvLuomName = itemView.findViewById(R.id.tv_pc_van_good_stock_adapter);
            rlReturnPromotion = itemView.findViewById(R.id.rl_return_promotion_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_return_promotion_adapter);


        }
    }

    public void updateList(ArrayList<DeliveryPromotionDataModel> list) {
        itemList = list;
        notifyDataSetChanged();

    }

}