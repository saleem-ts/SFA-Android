package com.product.sfa.inventory.loadout.serial;

import android.content.Context;
import android.util.Log;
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
import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.inventory.loadout.batch.TempLoadOutBatchTableAdapter;

import java.util.ArrayList;

public class LoadOutGRNewSerialAdapter extends RecyclerView.Adapter<LoadOutGRNewSerialAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;
    serialListener seriallistner;
    String ItemID;

    public LoadOutGRNewSerialAdapter(Context cContext, ArrayList<BatchArrayList> batch_list,String ItemID){
        this.cContext=cContext;
        this.batch_list=batch_list;
        this.seriallistner = (serialListener) cContext;
        this.ItemID=ItemID;
    }
    @Override
    public LoadOutGRNewSerialAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_serial_loadout, parent, false);
        return new LoadOutGRNewSerialAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(LoadOutGRNewSerialAdapter.ViewHolderCustomer holder, int position) {
        try{
            final BatchArrayList model= batch_list.get(position);
            holder.tvBatchCode.setText(model.getBatch_Code());
            if (model.getChecked().equals("Y")){
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.loadin_seleceted_sl_ld));
                holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_pink));
            }else {
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.circle_white));
                holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_blue));
            }
            holder.rl_parent.setEnabled(true);

            holder.rl_parent.setOnClickListener(view -> {
                Log.d("LoadOutSerialAdapter", "Checkbox clicked at position: " + position);
                if (model.getChecked().equals("N")) {
                    model.setChecked("Y");
//                batch_list.get(position).setPhy_stk("1");
//                upDatePhyStock(ItemID,batch_list.get(position).getBatch_Code(),batch_list.get(position).getChecked(),batch_list.get(position).getPhy_stk());

                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.loadin_seleceted_sl_ld));
                    holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_pink));
                    seriallistner.SelectionChanged(position, 1);
                } else {
                    model.setChecked("N");
                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.circle_white));
                    holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_blue));                    //batch_list.get(position).setPhy_stk("0");
                    //upDatePhyStock(ItemID,batch_list.get(position).getBatch_Code(),batch_list.get(position).getChecked(),batch_list.get(position).getPhy_stk());

                    seriallistner.SelectionChanged(position, -1);
                }
                notifyItemChanged(position);
            });
            holder.ivChecked.setOnClickListener(view -> {
                Log.d("LoadOutSerialAdapter", "Checkbox clicked at position: " + position);
                if (model.getChecked().equals("N")) {
                    model.setChecked("Y");
//                batch_list.get(position).setPhy_stk("1");
//                upDatePhyStock(ItemID,batch_list.get(position).getBatch_Code(),batch_list.get(position).getChecked(),batch_list.get(position).getPhy_stk());


                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.loadin_seleceted_sl_ld));
                    holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_pink));                    seriallistner.SelectionChanged(position, 1);
                } else {
                    model.setChecked("N");
                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.circle_white));
                    holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_blue));                    //batch_list.get(position).setPhy_stk("0");
                    //upDatePhyStock(ItemID,batch_list.get(position).getBatch_Code(),batch_list.get(position).getChecked(),batch_list.get(position).getPhy_stk());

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
            rl_parent= itemView.findViewById(R.id.rl_parent_load_in_batch);
            tvBatchCode = itemView.findViewById(R.id.tv_batch_code_load_in_batch);
            ivChecked = itemView.findViewById(R.id.ivStatus);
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
