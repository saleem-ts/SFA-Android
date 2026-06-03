package com.product.sfa.customer.customeroperation.inventory.selectitem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.chauthai.swipereveallayout.SwipeRevealLayout;
import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class SelectItemsAdapter extends RecyclerView.Adapter<SelectItemsAdapter.ViewHolderItem> {
    private Context cContext;
    private ArrayList<ProductPriceModel> itemList;


    public SelectItemsAdapter(Context cContext, ArrayList<ProductPriceModel> orderList) {
        this.cContext = cContext;
        this.itemList = orderList;
    }

    @Override
    public SelectItemsAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.select_items_adapter, parent, false);
        return new SelectItemsAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(SelectItemsAdapter.@NonNull ViewHolderItem holder, int position) {
        try {
            ProductPriceModel model = itemList.get(position);

//        holder.tvRequestCode.setText(model.getClr_collection_number());
//        holder.tvDate.setText(model.getCollection_date());
//        holder.tvTime.setText(model.getCollection_time());
            holder.tv_itemName.setText(model.getProductName());
            holder.tv_itemCode.setText(model.getCode());
            holder.tv_itemBrand.setText(model.getBrand());
            holder.tv_subCategory.setText(model.getSubCategory());
            holder.tv_category.setText(model.getCategory());
            holder.rl_item_uom.setOnClickListener(v -> {
                Bundle bundle = new Bundle();
                AddItemFragment dialog = new AddItemFragment();
                dialog.setArguments(bundle);
                dialog.show(((AppCompatActivity) cContext).getSupportFragmentManager(),
                        "AddItemDetail");
                bundle.putString("itemName", model.getProductName());
                bundle.putString("itemSubCategory", model.getSubCategory());
                bundle.putString("itemCategory", model.getCategory());
                bundle.putString("itemCode", model.getCode());
                holder.ivGreenTick.setVisibility(View.VISIBLE);
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }


    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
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