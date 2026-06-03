package com.product.sfa.inventory.loadtransfer.serial;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.serialListener;
import com.product.sfa.inventory.loadtransfer.batch.BadReturnBatch.LoadTransferBRBatchDataModel;

import java.util.ArrayList;

public class LoadTransferBadSerialAdapter extends RecyclerView.Adapter<LoadTransferBadSerialAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<LoadTransferBRBatchDataModel> batch_list;
    serialListener seriallistner;
    String qtyAddedStatus;

    public LoadTransferBadSerialAdapter(Context cContext, ArrayList<LoadTransferBRBatchDataModel> batch_list,String qtyAddedStatus){
        this.cContext=cContext;
        this.batch_list=batch_list;
        this.seriallistner = (serialListener) cContext;
        this.qtyAddedStatus = qtyAddedStatus;
    }

    @Override
    public LoadTransferBadSerialAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_serial_batch, parent, false);
        return new LoadTransferBadSerialAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(LoadTransferBadSerialAdapter.ViewHolderCustomer holder, int position) {
        try{
        final LoadTransferBRBatchDataModel model= batch_list.get(position);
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
            if (model.getChecked().equals("N")) {
                model.setChecked("Y");
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
                seriallistner.SelectionChanged(position, 1);
            } else {
                model.setChecked("N");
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
    public void updateList(ArrayList<LoadTransferBRBatchDataModel> list) {
        batch_list = list;
        notifyDataSetChanged();
    }
}
