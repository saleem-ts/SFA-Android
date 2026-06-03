package com.product.sfa.customer.customeroperation.inventory;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.chauthai.swipereveallayout.SwipeRevealLayout;
import com.chauthai.swipereveallayout.ViewBinderHelper;
import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class InventoryListAdapter extends RecyclerView.Adapter<InventoryListAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<InventoryProductDataModel> inventoryList;


    public final ViewBinderHelper viewBinderHelper = new ViewBinderHelper();

    public InventoryListAdapter(Context cContext, ArrayList<InventoryProductDataModel> inventoryList) {
        this.cContext = cContext;
        this.inventoryList = inventoryList;


    }
    @Override
    public InventoryListAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        InventoryProductsTableAdapter.init(cContext);
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_inventory_list, parent, false);

        return new InventoryListAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(InventoryListAdapter.@NonNull ViewHolderItem holder, int position) {
        try {
            InventoryProductDataModel model = inventoryList.get(position);

            holder.invId.setText(model.getPrd_code());
            holder.invWrkr.setText(model.getPrd_brd_name());
            holder.inItem1.setText(model.getPrd_name());
            holder.invFurniture.setText(model.getPrd_cat_name());
            holder.invitem2.setText(model.getPrd_sct_name());
            holder.invCooler.setText(model.getPrd_loc_name());
            holder.coolerId.setText(model.getBatch_code());
            holder.date.setText(model.getExp_date());
            holder.csQty.setText(model.getCase_qty());
            holder.pcQty.setText(model.getPieces_qty());
            if (model.getBatch_code().equals("")) {
                holder.tvSeparatorBatch.setVisibility(View.GONE);
            } else {
                holder.tvSeparatorBatch.setVisibility(View.VISIBLE);
            }
            if (model.getExp_date().equals("")) {
                holder.tvSeparatorExp.setVisibility(View.GONE);
            } else {
                holder.tvSeparatorExp.setVisibility(View.VISIBLE);
            }
            viewBinderHelper.bind(holder.swipeRevealLayout, String.valueOf(position));
            viewBinderHelper.closeLayout(String.valueOf(position));
            holder.deleteLayout.setOnClickListener(v -> {
                InventoryProductsTableAdapter.deleteOneRecord(String.valueOf(inventoryList.get(position).getId()));
                inventoryList.remove(position);
                notifyDataSetChanged();

            });
            viewBinderHelper.setOpenOnlyOne(true);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
    }


    @Override
    public int getItemCount() {
        return inventoryList.size();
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

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView invId, invWrkr, inItem1, invFurniture, invitem2, invCooler, coolerId, date, csQty, pcQty,tvSeparatorBatch,tvSeparatorExp;
        RelativeLayout rlInventory;
        SwipeRevealLayout swipeRevealLayout;
        RelativeLayout deleteLayout;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            invId = itemView.findViewById(R.id.tv_prd_code_inv_list);
            invWrkr = itemView.findViewById(R.id.tv_brd_inv_list);
            inItem1 = itemView.findViewById(R.id.tv_prd_name_inv_list);
            invFurniture = itemView.findViewById(R.id.tv_cat_inv_list);
            invitem2 = itemView.findViewById(R.id.tv_subcat_inv_list);
            invCooler = itemView.findViewById(R.id.tv_prd_loc_inv_list);
            coolerId = itemView.findViewById(R.id.tv_batch_code_inv_list);
            date = itemView.findViewById(R.id.tv_exp_date_inv_list);
            csQty = itemView.findViewById(R.id.tv_cs_qty_inv_list);
            pcQty = itemView.findViewById(R.id.tv_pc_qty_inv_list);
            rlInventory = itemView.findViewById(R.id.rl_inv_list_parent);
            swipeRevealLayout = itemView.findViewById(R.id.sl_swipe_layout_inv_list_adptr);
            deleteLayout = itemView.findViewById(R.id.rel_delete_inv_list_adptr);
            tvSeparatorBatch = itemView.findViewById(R.id.tv_seperator_three);
            tvSeparatorExp = itemView.findViewById(R.id.tv_seperator_four);

        }
    }

    public void updateList(ArrayList<InventoryProductDataModel> list) {
        inventoryList = list;
        notifyDataSetChanged();
    }
}
