package com.product.sfa.inventory.loadtransfer.details.badNew;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.serialListener;
import com.product.sfa.inventory.loadtransfer.batch.BadReturnBatch.LoadTransferBRBatchDataModel;

import java.util.ArrayList;

public class LoadTransferBRSerialNewAdapter extends RecyclerView.Adapter<LoadTransferBRSerialNewAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<LoadTransferBRBatchDataModel> batch_list;
    serialListener seriallistner;
    String qtyAddedStatus;

    public LoadTransferBRSerialNewAdapter(Context cContext, ArrayList<LoadTransferBRBatchDataModel> batch_list, String qtyAddedStatus){
        this.cContext=cContext;
        this.batch_list=batch_list;
        this.seriallistner = (serialListener) cContext;
        this.qtyAddedStatus = qtyAddedStatus;
    }

    @Override
    public LoadTransferBRSerialNewAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_serial_bad_new, parent, false);
        return new LoadTransferBRSerialNewAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(LoadTransferBRSerialNewAdapter.ViewHolderCustomer holder, int position) {
//        try{
        final LoadTransferBRBatchDataModel model= batch_list.get(position);
        holder.tvBatchCode.setText(model.getBatch_no());
        if (qtyAddedStatus.equals("N")) {
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.circle_white));
            holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_switch_container));
        } else {
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.loadin_seleceted_sl_ld));
            holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_pink));
        }
        if (model.getChecked().equals("Y")) {
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.loadin_seleceted_sl_ld));
            holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_pink));
        } else {
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.circle_white));
            holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_switch_container));
        }

        holder.rl_parent.setOnClickListener(view -> {
            if (model.getChecked().equals("N")) {
                model.setChecked("Y");
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.loadin_seleceted_sl_ld));
                holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_pink));
                seriallistner.SelectionChanged(position, 1);
            } else {
                model.setChecked("N");
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.circle_white));
                holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_switch_container));
                seriallistner.SelectionChanged(position, -1);
            }
            notifyItemChanged(position);
        });
//        } catch (Exception ex) {
//            ex.printStackTrace();
//             }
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
            rl_parent= itemView.findViewById(R.id.rl_parent_load_in_batch);
            tvBatchCode = itemView.findViewById(R.id.tv_batch_code_load_in_batch);
            ivChecked = itemView.findViewById(R.id.iv_checked_loadin_batch);
        }
    }
    public void updateList(ArrayList<LoadTransferBRBatchDataModel> list) {
        batch_list = list;
        notifyDataSetChanged();
    }
}
