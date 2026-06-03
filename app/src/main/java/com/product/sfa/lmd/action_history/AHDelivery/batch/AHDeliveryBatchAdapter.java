package com.product.sfa.lmd.action_history.AHDelivery.batch;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHDeliveryBatchAdapter extends RecyclerView.Adapter<AHDeliveryBatchAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    public AHDeliveryBatchAdapter(Context cContext, ArrayList<BatchArrayList> batch_list) {
        this.cContext = cContext;
        this.batch_list = batch_list;
    }


    @Override
    public AHDeliveryBatchAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_ah_loadin_batch, parent, false);

        return new AHDeliveryBatchAdapter.ViewHolderCustomer(view);

    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(AHDeliveryBatchAdapter.@NonNull ViewHolderCustomer holder, int position) {
//        try {

        final BatchArrayList model = batch_list.get(position);
        holder.tvBatchDate.setText(model.getBatch_Code());
        holder.tvBatchCode.setText(model.getBatch_Date());
        holder.tvUom.setText(model.getBatch_Uom());
        holder.tvUomQty.setText(model.getSysQty());

            if (model.getAdjQty().equals("0")) {
                holder.etAdjQty.setText("");
            } else {
                holder.etAdjQty.setText(model.getAdjQty());
            }
            if (model.getLiQty().equals("0")) {
                holder.etLiQty.setHint("0");
            } else {
                holder.etLiQty.setText(model.getLiQty());
            }



    }
    @Override
    public int getItemCount() {
        return batch_list.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvBatchCode;

        TextView tvBatchDate;
        TextView tvUom;
        TextView tvUomQty;
        EditText etAdjQty,etLiQty;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvBatchCode = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            tvUom = itemView.findViewById(R.id.tv_cs_price_sales_adapter);
            tvUomQty = itemView.findViewById(R.id.tv_cs_price_value_return_adapter_adapter);

            etLiQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
            etAdjQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter);

        }
    }

    public void updateList(ArrayList<BatchArrayList> list) {
        batch_list = list;
        notifyDataSetChanged();

    }
}
