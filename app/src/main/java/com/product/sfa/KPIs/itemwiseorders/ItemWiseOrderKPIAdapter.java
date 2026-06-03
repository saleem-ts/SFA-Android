package com.product.sfa.KPIs.itemwiseorders;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.itemwisesales.ItemWiseCustomersActivity;
import com.product.sfa.R;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ItemWiseOrderKPIAdapter extends RecyclerView.Adapter<ItemWiseOrderKPIAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<ARCollectionHeaderDataModel> customer_list;
    String customer_id;
    public ItemWiseOrderKPIAdapter(Context cContext, ArrayList<ARCollectionHeaderDataModel> customer_list,String customer_id) {
        this.cContext = cContext;
        this.customer_list = customer_list;
        this.customer_id = customer_id;
    }
    @Override
    public ItemWiseOrderKPIAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.iw_last_visit_header_adapter, parent, false);
        return new ItemWiseOrderKPIAdapter.ViewHolderCustomer(view);
    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(ItemWiseOrderKPIAdapter.ViewHolderCustomer holder, int position) {
        ARCollectionHeaderDataModel model = customer_list.get(position);

        holder.tv_item_code.setText(model.getItemCode());
        holder.tv_item_name.setText(model.getItemName());
        holder.tv_invoice_count.setText(model.getTotalInvoice()+" "+cContext.getResources().getString(R.string.orders));
        holder.tv_invoice_amount.setText(model.getGrandTotal()+" AED ");
        holder.tv_item_qty.setText(model.getTotalQty()+" Pcs ");

        holder.rl_iw_lv_adapter.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, ItemWiseOrderCustomersActivity.class);
            intent.putExtra("item_id", model.getItemID());
            intent.putExtra("item_code", model.getItemCode());
            intent.putExtra("item_name", model.getItemName());
            intent.putExtra("invoice_amount", model.getGrandTotal());
            intent.putExtra("inv_count", model.getTotalInvoice());
            intent.putExtra("inv_qty", model.getTotalQty());
            intent.putExtra("customer_id",customer_id);
            cContext.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return customer_list.size();
    }
    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tv_invoice_count,tv_item_name,tv_item_code;
        TextView tv_item_qty,tv_invoice_amount;
        RelativeLayout rl_iw_lv_adapter;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tv_item_code = itemView.findViewById(R.id.tv_item_code);
            tv_item_name = itemView.findViewById(R.id.tv_item_name);
            tv_invoice_count = itemView.findViewById(R.id.tv_invoice_count);
            tv_invoice_amount = itemView.findViewById(R.id.tv_invoice_amount);
            tv_item_qty = itemView.findViewById(R.id.tv_item_qty);
            rl_iw_lv_adapter = itemView.findViewById(R.id.rl_iw_lv_adapter);
        }

    }

    public void updateList(ArrayList<ARCollectionHeaderDataModel> list) {
        customer_list = list;
        notifyDataSetChanged();

    }
}
