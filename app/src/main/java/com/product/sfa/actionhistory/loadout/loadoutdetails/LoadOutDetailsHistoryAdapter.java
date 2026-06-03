package com.product.sfa.actionhistory.loadout.loadoutdetails;

import androidx.annotation.NonNull;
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

public class LoadOutDetailsHistoryAdapter extends RecyclerView.Adapter<LoadOutDetailsHistoryAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<LoadOutDetailsArrayList> itemList;


    public LoadOutDetailsHistoryAdapter(Context cContext, ArrayList<LoadOutDetailsArrayList> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;


    }

    public LoadOutDetailsHistoryAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_out_details_history_adapter, parent, false);
        return new LoadOutDetailsHistoryAdapter.ViewHolderItem(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(@NonNull LoadOutDetailsHistoryAdapter.ViewHolderItem holder, int position) {

        final LoadOutDetailsArrayList model = itemList.get(position);

        holder.tvitemName.setText(model.getItemName());
        holder.tvUpcNo.setText(model.getUpc());
        holder.tvCsCurrStock.setText(model.getCase_qty());
        holder.tvPcCurrStock.setText(model.getPiece_qty());
        holder.etCsOffloadQty.setText(model.getCsOffload());
        holder.etPcOffloadQty.setText(model.getPcOffload());
        holder.etCsadjQty.setText(model.getCsAdjQty());
        holder.etPcadjQty.setText(model.getPcAdjQty());
        holder.tvCsBalance.setText(model.getCsBalance());
        holder.tvPcBalance.setText(model.getPcBalance());

    }
    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvitemName,tvUpcNo,tvLineTotal;
        TextView tvCsCurrStock,tvPcCurrStock;
        EditText etCsOffloadQty,etPcOffloadQty,etCsadjQty,etPcadjQty;
        TextView tvCsBalance,tvPcBalance;
        RelativeLayout rlItemParentLayout;
        ImageView ivCsPlusOffload,ivCsMinusOffload,ivPcPlusOffload,ivPcMinusOffload,ivCsMinus,ivCsPlus,ivPcMinus,ivPcPlus;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvitemName = itemView.findViewById(R.id.tv_item_name_good_stock_adapter);
            tvUpcNo = itemView.findViewById(R.id.tv_upc_no_good_stock_adapter);
            tvCsCurrStock = itemView.findViewById(R.id.tv_cs_curr_stock_good_stock_adapter);
            tvPcCurrStock = itemView.findViewById(R.id.tv_pc_curr_stock_good_stock_adapter);
//            etCsOffloadQty = itemView.findViewById(R.id.et_cs_offload_qty_good_stock_adapter);
//            etPcOffloadQty = itemView.findViewById(R.id.et_pc_offload_qty_good_stock_adapter);
//            etCsadjQty = itemView.findViewById(R.id.et_cs_adj_qty_good_stock_adapter);
//            etPcadjQty = itemView.findViewById(R.id.et_pc_adj_qty_good_stock_adapter);
//            tvCsBalance = itemView.findViewById(R.id.tv_cs_bal_good_stock_adapter);
//            tvPcBalance = itemView.findViewById(R.id.tv_pc_bal_good_stock_adapter);
//            ivCsPlusOffload = itemView.findViewById(R.id.iv_cs_offload_plus_good_stock_adapter);
//            ivCsMinusOffload = itemView.findViewById(R.id.iv_cs_offload_minus_good_stock_adapter);
//            ivPcPlusOffload = itemView.findViewById(R.id.iv_pc_offload_plus_good_stock_adapter);
//            ivPcMinusOffload = itemView.findViewById(R.id.iv_pc_offload_minus_good_stock_adapter);
//            ivCsMinus = itemView.findViewById(R.id.iv_cs_minus_good_stock_adapter);
//            ivCsPlus = itemView.findViewById(R.id.iv_cs_plus_good_stock_adapter);
//            ivPcPlus = itemView.findViewById(R.id.iv_pc_plus_good_stock_adapter);
//            ivPcMinus = itemView.findViewById(R.id.iv_pc_minus_good_stock_adapter);
//            rlItemParentLayout = itemView.findViewById(R.id.rl_item_list_good_stock_adapter);

        }
    }
    public void updateList(ArrayList<LoadOutDetailsArrayList> list) {
        itemList = list;
        notifyDataSetChanged();
    }
}