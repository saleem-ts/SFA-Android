package com.product.sfa.inventory.loadtransfer.serial;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.serialListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;

import java.util.ArrayList;


public class LoadTransferSerialAdapter extends RecyclerView.Adapter<LoadTransferSerialAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<LoadTransferBatchDataModel> batch_list;
    serialListener seriallistner;
    String qtyAddedStatus;

    public LoadTransferSerialAdapter(Context cContext, ArrayList<LoadTransferBatchDataModel> batch_list,String qtyAddedStatus){
        this.cContext=cContext;
        this.batch_list=batch_list;
        this.seriallistner = (serialListener) cContext;
        this.qtyAddedStatus = qtyAddedStatus;
    }

    @Override
    public LoadTransferSerialAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_serial_batch, parent, false);
        return new LoadTransferSerialAdapter.ViewHolderCustomer(view);
    }

    @SuppressLint("LongLogTag")
    @Override
    public void onBindViewHolder(LoadTransferSerialAdapter.ViewHolderCustomer holder, int position) {
        try{
        final LoadTransferBatchDataModel model= batch_list.get(position);
        holder.tvBatchCode.setText(model.getBatch_no());
        if (qtyAddedStatus.equals("N")) {
//            holder.ivChecked.setEnabled(false);
//            holder.ivChecked.setAlpha(0.5f);
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));

        } else {
//            holder.ivChecked.setEnabled(true);
//            holder.ivChecked.setAlpha(1.0f);
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
        }
        if (model.getChecked().equals("Y")){
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
        }else {
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
        }

        holder.rl_parent.setOnClickListener(view -> {
            Log.d("LoadTransferSerialAdapter", "Checkbox clicked at position: " + position);
            if (model.getChecked().equals("N")) {
                model.setChecked("Y");
                model.setAdj_qty("1");
                model.setVan_stk_qty("0");
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
                seriallistner.SelectionChanged(position, 1);
            } else {
                model.setChecked("N");
                model.setAdj_qty("0");
                model.setVan_stk_qty("1");
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
                seriallistner.SelectionChanged(position, -1);
            }
            notifyItemChanged(position);
        });
        } catch (Exception ex) {
            ex.printStackTrace();
          }
    }

    @Override
    public int getItemCount() {
        return batch_list.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        RelativeLayout rl_parent;
        TextView tvBatchCode;
        ImageView ivChecked;

        public ViewHolderCustomer(View itemView) {
            super(itemView);
            rl_parent= itemView.findViewById(R.id.rl_parent);
            tvBatchCode = itemView.findViewById(R.id.tv_batch_code_load_in_batch);
            ivChecked = itemView.findViewById(R.id.iv_checked_loadin_batch);
        }
    }
    public void updateList(ArrayList<LoadTransferBatchDataModel> list) {
        batch_list = list;
        notifyDataSetChanged();
    }
}
