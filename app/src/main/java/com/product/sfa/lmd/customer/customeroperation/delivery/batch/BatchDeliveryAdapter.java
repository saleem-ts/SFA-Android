package com.product.sfa.lmd.customer.customeroperation.delivery.batch;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class BatchDeliveryAdapter extends  RecyclerView.Adapter<BatchDeliveryAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<BatchArrayList> itemList;

    public BatchDeliveryAdapter(Context cContext, ArrayList<BatchArrayList> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;
    }

    @Override
    public BatchDeliveryAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_batch_delivery, parent, false);
        return new BatchDeliveryAdapter.ViewHolderCustomer(view);
    }
    @Override
    public void onBindViewHolder(@NonNull BatchDeliveryAdapter.ViewHolderCustomer holder, int position) {
try{
        final BatchArrayList model = itemList.get(position);

        holder.tvbatchCode.setText(model.getBatchCode());
        holder.tvDate.setText(model.getExpDate());
        holder.tvUom.setText(model.getSysUom());
        holder.tvSysQty.setText(model.getSysQty());

} catch (Exception ex) {
    ex.printStackTrace();
}

    }
    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvSysQty,tvbatchCode,tvDate,tvUom;
        EditText etAdjQty,etDelQty;
        RelativeLayout rlParent,rlDelMinus,rlDelPlus;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            try{
            tvbatchCode = itemView.findViewById(R.id.tv_batch_code);
            tvDate = itemView.findViewById(R.id.tv_date);
            tvUom = itemView.findViewById(R.id.tv_cs_price_sales_adapter);
            tvSysQty = itemView.findViewById(R.id.tv_cs_price_value_return_adapter_adapter);
            etAdjQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter);
            etDelQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
            rlDelMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
            rlDelPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
            rlParent = itemView.findViewById(R.id.rl_item_list_sales_adapter);
            } catch (Exception ex) {
                ex.printStackTrace();
                }

        }
    }
    public void updateList(ArrayList<BatchArrayList> list){
        itemList = list;
        notifyDataSetChanged();
    }

}