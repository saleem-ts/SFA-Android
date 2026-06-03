package com.product.sfa.customer.customeroperation.inventory;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CustomerInventoryAdapter extends RecyclerView.Adapter<CustomerInventoryAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<InventoryProductDataModel> inventory;


    public CustomerInventoryAdapter(Context cContext, ArrayList<InventoryProductDataModel> inventory) {
        this.cContext = cContext;
        this.inventory = inventory;
    }

    @Override
    public CustomerInventoryAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_inventory_adapter, parent, false);
        return new CustomerInventoryAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(CustomerInventoryAdapter.@NonNull ViewHolderItem holder, int position) {
        try {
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
        return inventory.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvPrdCode, tvPrdBrand,tvPrdDecription,tvPrdCategory,tvPrdSubCategory,tvInventoryLocation,tvBatchCode,tvExpDate,tvCsQty,tvPcQty;
        RelativeLayout rlInventory;
//        TextView tvItemName , tvItemCode, tvItemDesc, tvUomH, tvUomL;
//        ImageView ivPlusH, ivPlusL, ivMinusL, ivMinusH;
//        EditText etUomH,etUomL;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);
//            tvItemName = itemView.findViewById(R.id.tv_Item_Customer_Inv_Adapter);
//            tvItemCode = itemView.findViewById(R.id.tv_Item_code_Customer_Inv_Adapter);
//            tvItemDesc = itemView.findViewById(R.id.tv_item_name_Customer_Inv_Adapter);
//            tvUomH = itemView.findViewById(R.id.tv_Higher_Customer_Inv_Adapter);
//            tvUomL = itemView.findViewById(R.id.tv_Lower_Customer_Inv_Adapter);
//            ivPlusH = itemView.findViewById(R.id.iv_plus_Higher_Customer_Inv_Adapter);
//            ivPlusL = itemView.findViewById(R.id.iv_plus_Lower_Customer_Inv_Adapter);
//            ivMinusL = itemView.findViewById(R.id.iv_minus_Lower_Customer_Inv_Adapter);
//            ivMinusH = itemView.findViewById(R.id.iv_minus_Higher_Customer_Inv_Adapter);
//            etUomH = itemView.findViewById(R.id.et_Higher_Customer_Inv_Adapter);
//            etUomL = itemView.findViewById(R.id.et_Lower_Customer_Inv_Adapter);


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

        }
    }
    public void updateList(ArrayList<InventoryProductDataModel> list) {
        inventory = list;
        notifyDataSetChanged();
    }
}