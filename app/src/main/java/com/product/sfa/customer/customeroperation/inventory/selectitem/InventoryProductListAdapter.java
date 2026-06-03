package com.product.sfa.customer.customeroperation.inventory.selectitem;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class InventoryProductListAdapter extends RecyclerView.Adapter<InventoryProductListAdapter.ViewHolderProduct> {


    private static final String TAG = "ProductComplaintListAdapter";
    private static int VIEW_TYPE;

    public static int getViewType() {
        return VIEW_TYPE;
    }

    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }

    private Context cContext;
    private ArrayList<OutOfStockDBModel> product_list = new ArrayList<>();
    String transaction_id,cust_id;
    InventoryProductListListener listener;

    public InventoryProductListAdapter(Context cContext, ArrayList<OutOfStockDBModel> product_list,String transaction_id,String cust_id) {
        this.cContext = cContext;
        this.product_list = product_list;
        this.transaction_id = transaction_id;
        this.cust_id = cust_id;
        this.listener = (InventoryProductListListener) cContext;
    }


    public static class ViewHolderProduct extends RecyclerView.ViewHolder {

        TextView tvRow1, tvRow2, tvRow3;
        RelativeLayout parent;
        ImageView ivSelected;

        public ViewHolderProduct(@NonNull View itemView) {
            super(itemView);

            tvRow1 = itemView.findViewById(R.id.tv_row_outofstock1);
            tvRow2 = itemView.findViewById(R.id.tv_row_outofstock2);
            tvRow3 = itemView.findViewById(R.id.tv_row_outofstock3);
            parent = itemView.findViewById(R.id.rel_adpter_parent);
            ivSelected = itemView.findViewById(R.id.iv_outofstock);
        }
    }

    @Override
    public InventoryProductListAdapter.ViewHolderProduct onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_inventory_product_list, parent, false);
        return new InventoryProductListAdapter.ViewHolderProduct(view);
    }

    @Override
    public void onBindViewHolder(InventoryProductListAdapter.@NonNull ViewHolderProduct holder, int position) {
        try {
            final OutOfStockDBModel model = product_list.get(position);


            holder.tvRow1.setText(model.getPrd_code() + "  |  " + model.getBrd_Name());
            holder.tvRow2.setText(model.getPrd_Name());
            holder.tvRow3.setText(model.getCat_Name() + "  |  " + model.getSct_Name());

            if (model.isSelected.equals("Y")) {
                holder.ivSelected.setVisibility(View.VISIBLE);
            } else {
                holder.ivSelected.setVisibility(View.INVISIBLE);
            }

            holder.parent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.callPopup(position, model.getIndex());
                }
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
    public int getItemViewType(int position) {
        return getViewType();
    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public int getItemCount() {
        return product_list.size();
    }

    public void updateList(ArrayList<OutOfStockDBModel> list) {
        product_list = list;
        notifyDataSetChanged();
    }


}
