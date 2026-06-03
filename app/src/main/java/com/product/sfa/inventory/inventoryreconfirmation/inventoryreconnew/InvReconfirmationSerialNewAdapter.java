package com.product.sfa.inventory.inventoryreconfirmation.inventoryreconnew;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.serialListener;
import com.product.sfa.inventory.inventoryreconfirmation.serial.InvReconfirmationSerialAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;

import java.util.ArrayList;

public class InvReconfirmationSerialNewAdapter extends RecyclerView.Adapter<InvReconfirmationSerialNewAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;
    serialListener seriallistner;
    String ItemID;

    public InvReconfirmationSerialNewAdapter(Context cContext, ArrayList<BatchArrayList> batch_list,String ItemID){
        this.cContext=cContext;
        this.batch_list=batch_list;
        this.ItemID = ItemID;
        this.seriallistner = (serialListener) cContext;
    }
    @NonNull
    @Override
    public InvReconfirmationSerialNewAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_serial_batch_new, parent, false);
        return new InvReconfirmationSerialNewAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull InvReconfirmationSerialNewAdapter.ViewHolderCustomer holder, int position) {
        try {
            final BatchArrayList model = batch_list.get(position);
            holder.tvBatchCode.setText(model.getBatchNumber());
            if (model.getIsChecked().equals("Y")) {
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.loadin_seleceted_sl));
                holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_green));
            } else {
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.circle_white));
                holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_serial_rounded_blue));
            }

            holder.rl_parent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Log.d("InvReconfSerialAdapter", "Checkbox clicked at position: " + position);
                    if (model.getIsChecked().equals("N")) {
                        model.setIsChecked("Y");
                        holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.loadin_seleceted_sl));
                        holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_green));
                        batch_list.get(position).setPhy_stk("1");
                        upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getIsChecked(), batch_list.get(position).getPhy_stk(), model.getIsChecked());
                        seriallistner.SelectionChanged(position, 1);
                    } else {
                        model.setIsChecked("N");
                        holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.circle_white));
                        holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_serial_rounded_blue));
                        batch_list.get(position).setPhy_stk("0");
                        upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getIsChecked(), batch_list.get(position).getPhy_stk(), model.getIsChecked());
                        seriallistner.SelectionChanged(position, -1);
                    }
                    notifyItemChanged(position);
                }
            });
        }catch (Exception e)
        {
            e.printStackTrace();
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
            rl_parent= itemView.findViewById(R.id.rl_parent_load_in_batch);
            tvBatchCode = itemView.findViewById(R.id.tv_batch_code_load_in_batch);
            ivChecked = itemView.findViewById(R.id.iv_checked_loadin_batch);
        }
    }
    public void updateList(ArrayList<BatchArrayList> list) {
        batch_list = list;
        notifyDataSetChanged();
    }
    public void upDatePhyStock(String ItemID,String BatchNo,String Checked,String PhyStk,String isChecked){
        TempSerialAdjustTableAdapter.insertAllBatchDataInvReconfirm(ItemID,BatchNo,PhyStk,"S",isChecked);
        TempSerialAdjustTableAdapter.insertAllBatchDataInvReconfirm(ItemID,BatchNo,PhyStk,"S",isChecked);

    }
}
