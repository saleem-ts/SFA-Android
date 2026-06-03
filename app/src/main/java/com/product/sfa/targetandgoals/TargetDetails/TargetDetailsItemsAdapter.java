package com.product.sfa.customer.customeroperation.inventory.selectitem;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.chauthai.swipereveallayout.SwipeRevealLayout;
import com.product.sfa.R;

import java.util.ArrayList;

public class TargetDetailsItemsAdapter extends RecyclerView.Adapter<TargetDetailsItemsAdapter.ViewHolderItem> {
    private Context cContext;
    private ArrayList<ProductPriceModel> itemList;


    public TargetDetailsItemsAdapter(Context cContext, ArrayList<ProductPriceModel> orderList) {
        this.cContext = cContext;
        this.itemList = orderList;
    }

    @NonNull
    @Override
    public TargetDetailsItemsAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.select_items_adapter, parent, false);
        return new TargetDetailsItemsAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(@NonNull TargetDetailsItemsAdapter.ViewHolderItem holder, int position) {

        ProductPriceModel model = itemList.get(position);

//        holder.tvRequestCode.setText(model.getClr_collection_number());
//        holder.tvDate.setText(model.getCollection_date());
//        holder.tvTime.setText(model.getCollection_time());
        holder.tv_itemName.setText(model.getProductName());
        holder.tv_itemCode.setText(model.getCode());
        holder.tv_itemBrand.setText(model.getBrand());
        holder.tv_subCategory.setText(model.getSubCategory());
        holder.tv_category.setText(model.getCategory());
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }


    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tv_itemName, tv_itemCode, tv_itemBrand, tv_subCategory, tv_category, tv_unitOfMeasure,
                tv_sellPrice, tv_retailPrice;
        ImageView ivGreenTick;
        LinearLayout ll_uom_sellPrice;
        RelativeLayout rl_item_parent_view, rl_remove,rl_item_uom;
        public SwipeRevealLayout swipeLayout;


        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            ll_uom_sellPrice = itemView.findViewById(R.id.ll_uom_sell_price);
            tv_itemName = itemView.findViewById(R.id.tv_item_name);
            tv_category = itemView.findViewById(R.id.tv_item_category);
            tv_subCategory = itemView.findViewById(R.id.tv_item_subcategory);
            tv_itemCode = itemView.findViewById(R.id.tv_item_code);
            tv_itemBrand = itemView.findViewById(R.id.tv_item_brand);
            tv_unitOfMeasure = itemView.findViewById(R.id.tv_item_uom);
            tv_sellPrice = itemView.findViewById(R.id.tv_item_sell_price);
            tv_retailPrice = itemView.findViewById(R.id.tv_retail_price);
            rl_item_parent_view = itemView.findViewById(R.id.rl_item_parent_view);
            ivGreenTick = itemView.findViewById(R.id.iv_item_added_tick);
            swipeLayout = itemView.findViewById(R.id.sw_swipe_layout);
            rl_remove = itemView.findViewById(R.id.rel_delete);
            rl_item_uom = itemView.findViewById(R.id.rl_item_uom);
        }
    }

}