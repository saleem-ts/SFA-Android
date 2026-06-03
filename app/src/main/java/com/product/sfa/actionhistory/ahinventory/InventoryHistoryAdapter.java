package com.product.sfa.actionhistory.ahinventory;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.inventory.InventoryProductDataModel;

import java.util.ArrayList;

public class InventoryHistoryAdapter  extends RecyclerView.Adapter<InventoryHistoryAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<InventoryProductDataModel> inventory;


    public InventoryHistoryAdapter(Context cContext, ArrayList<InventoryProductDataModel> inventory) {
        this.cContext = cContext;
        this.inventory = inventory;
    }

    @NonNull
    @Override
    public InventoryHistoryAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_inventory_adapter, parent, false);
        return new InventoryHistoryAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(@NonNull InventoryHistoryAdapter.ViewHolderItem holder, int position) {

        InventoryProductDataModel model = inventory.get(position);

        holder.tvPrdCode.setText(model.getPrd_code());
        holder.tvPrdBrand.setText(model.getPrd_brd_name());
        holder.tvPrdDecription.setText(model.getPrd_name());
        holder.tvPrdCategory.setText(model.getPrd_cat_name());
        holder.tvPrdSubCategory.setText(model.getPrd_sct_name());
        holder.tvInventoryLocation.setText(model.getPrd_loc_name());
        holder.tvBatchCode.setText(model.getBatch_code());
        holder.tvExpDate.setText(model.getExp_date());
        holder.tvCsQty.setText(model.getCase_qty());
        holder.tvPcQty.setText(model.getPieces_qty());
        if(model.getBatch_code().equals("")){
            holder.tvSeparatorBatch.setVisibility(View.GONE);
        }
        else {
            holder.tvSeparatorBatch.setVisibility(View.VISIBLE);
        }
        if(model.getExp_date().equals("")){
            holder.tvSeparatorExp.setVisibility(View.GONE);
        }
        else {
            holder.tvSeparatorExp.setVisibility(View.VISIBLE);
        }

    }


    @Override
    public int getItemCount() {
        return inventory.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvPrdCode, tvPrdBrand,tvPrdDecription,tvPrdCategory,tvPrdSubCategory,tvInventoryLocation,tvBatchCode,
                tvExpDate,tvCsQty,tvPcQty,tvSeparatorBatch,tvSeparatorExp;
        RelativeLayout rlInventory;


        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvPrdCode = itemView.findViewById(R.id.tv_product_code_customer_inventory_adapter);
            tvPrdBrand = itemView.findViewById(R.id.tv_product_brand_customer_inventory_adapter);
            tvPrdDecription = itemView.findViewById(R.id.tv_prd_decsription_customer_inventory_adapter);
            tvPrdCategory = itemView.findViewById(R.id.tv_prd_category_customer_inventory_adapter);
            tvPrdSubCategory = itemView.findViewById(R.id.tv_prd_subcategory_customer_inventory_adapter);
            tvInventoryLocation = itemView.findViewById(R.id.tv_inventory_location_customer_inventory_adapter);
            tvBatchCode = itemView.findViewById(R.id.tv_batch_code_customer_inventory_adapter);
            tvExpDate = itemView.findViewById(R.id.tv_expiry_date_customer_inventory_adapter);
            tvCsQty = itemView.findViewById(R.id.tv_case_qty_customer_inventory_adapter);
            tvPcQty = itemView.findViewById(R.id.tv_piece_qty_customer_inventory_adapter);
            rlInventory = itemView.findViewById(R.id.rl_customer_inventory_adapter);
            tvSeparatorBatch = itemView.findViewById(R.id.tv_seperator_three);
            tvSeparatorExp = itemView.findViewById(R.id.tv_seperator_four);

        }
    }
    public void updateList(ArrayList<InventoryProductDataModel> list) {
        inventory = list;
        notifyDataSetChanged();
    }
}