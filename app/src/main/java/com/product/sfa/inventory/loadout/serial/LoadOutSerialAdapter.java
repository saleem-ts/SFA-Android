package com.product.sfa.inventory.loadout.serial;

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
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmBatchTableAdapter;
import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.inventory.loadout.batch.TempLoadOutBatchTableAdapter;

import java.util.ArrayList;

public class LoadOutSerialAdapter extends RecyclerView.Adapter<LoadOutSerialAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;
    serialListener seriallistner;
    String ItemID;

    public LoadOutSerialAdapter(Context cContext, ArrayList<BatchArrayList> batch_list,String ItemID){
        this.cContext=cContext;
        this.batch_list=batch_list;
        this.seriallistner = (serialListener) cContext;
        this.ItemID=ItemID;
    }
    @Override
    public LoadOutSerialAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_serial_batch, parent, false);
        return new LoadOutSerialAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(LoadOutSerialAdapter.ViewHolderCustomer holder, int position) {
        try{
        final BatchArrayList model= batch_list.get(position);
        holder.tvBatchCode.setText(model.getBatch_Code());

        if (model.getChecked().equals("Y")){
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
        }else {
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
        }

        holder.rl_parent.setOnClickListener(view -> {
            Log.d("LoadOutSerialAdapter", "Checkbox clicked at position: " + position);
            if (model.getChecked().equals("N")) {
                model.setChecked("Y");
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));

                batch_list.get(position).setPhy_stk("1");
//                upDatePhyStock(ItemID,batch_list.get(position).getBatch_Code(),batch_list.get(position).getChecked(),batch_list.get(position).getPhy_stk());

                seriallistner.SelectionChanged(position, 1);
            } else {
                model.setChecked("N");
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
                batch_list.get(position).setPhy_stk("0");
//                upDatePhyStock(ItemID,batch_list.get(position).getBatch_Code(),batch_list.get(position).getChecked(),batch_list.get(position).getPhy_stk());

                seriallistner.SelectionChanged(position, -1);
            }
            notifyItemChanged(position);
        });
        holder.ivChecked.setOnClickListener(view -> {
            Log.d("LoadOutSerialAdapter", "Checkbox clicked at position: " + position);
            if (model.getChecked().equals("N")) {
                model.setChecked("Y");
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));

                batch_list.get(position).setPhy_stk("1");
//                upDatePhyStock(ItemID,batch_list.get(position).getBatch_Code(),batch_list.get(position).getChecked(),batch_list.get(position).getPhy_stk());

                seriallistner.SelectionChanged(position, 1);
            } else {
                model.setChecked("N");
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
                batch_list.get(position).setPhy_stk("0");
//                upDatePhyStock(ItemID,batch_list.get(position).getBatch_Code(),batch_list.get(position).getChecked(),batch_list.get(position).getPhy_stk());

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
    public void updateList(ArrayList<BatchArrayList> list) {
        batch_list = list;
        notifyDataSetChanged();
    }
    public void upDatePhyStock(String ItemID,String BatchNo,String Checked,String PhyStk){
        TempLoadOutBatchTableAdapter.update_checked_qty(ItemID,BatchNo, Checked,PhyStk);
        //N
    }
}
