package com.product.sfa.lmd.customer.customeroperation.Return.Serial;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ReturnSerialAdapter extends RecyclerView.Adapter<ReturnSerialAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<ReturnSerialDataModel> serialBatchList;

    public ReturnSerialAdapter(Context cContext, ArrayList<ReturnSerialDataModel> serialBatchList){
        this.cContext=cContext;
        this.serialBatchList=serialBatchList;
    }

    @NonNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_serial_batch, parent, false);
        return new ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
try{
        final ReturnSerialDataModel model= serialBatchList.get(position);
        holder.tvBatchCode.setText(model.getBatchCode());
        holder.tvBatchDate.setText(model.getBatchDate());
        if (model.getChecked().equals("Y")){
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
        }else {
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
        }
        holder.ivChecked.setOnClickListener(view -> {
            if (model.getChecked().equals("N")) {
                model.setChecked("Y");
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
                //UpdateListener.UpdateSingleItem(model.getIndex());
            } else {
                model.setChecked("N");
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
                //UpdateListener.deleteSingleItem(model.getIndex());
            }
            notifyItemChanged(position);
        });
} catch (Exception ex) {
    ex.printStackTrace();
   }

    }

    @Override
    public int getItemCount() {
        return serialBatchList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        RelativeLayout rl_parent;
        TextView tvBatchCode, tvBatchDate;
        ImageView ivChecked;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            rl_parent= itemView.findViewById(R.id.rl_parent);
            tvBatchCode = itemView.findViewById(R.id.tv_batch_code_load_in_batch);
            tvBatchDate = itemView.findViewById(R.id.tv_batch_date_load_in_batch);
            ivChecked = itemView.findViewById(R.id.iv_checked_loadin_batch);
        }
    }
}