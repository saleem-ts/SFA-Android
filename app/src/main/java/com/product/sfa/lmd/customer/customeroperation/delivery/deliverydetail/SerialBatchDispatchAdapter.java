package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.serial.SerialBatchDataModel;
import com.product.sfa.inventory.loadin.serial.serialListner;

import java.util.ArrayList;


public class SerialBatchDispatchAdapter extends RecyclerView.Adapter<SerialBatchDispatchAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<SerialBatchDataModel> serialBatchList;
    serialListner seriallistner;
    String status,isPage;


    public SerialBatchDispatchAdapter(Context cContext, ArrayList<SerialBatchDataModel> serialBatchList,String status,String isPage){
        this.cContext=cContext;
        this.serialBatchList=serialBatchList;
        this.seriallistner = (serialListner) cContext;
        this.status = status;
        this.isPage = isPage;

    }

    @Override
    public SerialBatchDispatchAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_serial_batch, parent, false);
        return new SerialBatchDispatchAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(SerialBatchDispatchAdapter.ViewHolderCustomer holder, int position) {

        final SerialBatchDataModel model= serialBatchList.get(position);
        holder.tvBatchCode.setText(model.getBatchCode());
        holder.tvBatchDate.setText(model.getBatchDate());

        if (model.getChecked().equals("Y")){
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
        }else {
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
        }
//        if(isPage.equals("Approval")){
//            holder.ivChecked.setEnabled(true);
//            holder.ivChecked.setAlpha(1.0f);
//
//
//        } else {
//            holder.ivChecked.setEnabled(false);
//            holder.ivChecked.setAlpha(0.5f);
//        }


        holder.rl_parent.setOnClickListener(view -> {
            if (model.getChecked().equals("N")) {
                model.setChecked("Y");
                model.setLiQty("1");
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
                seriallistner.SelectionChanged(position, 1);
            } else {
                model.setChecked("N");
                model.setLiQty("0");

                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
                seriallistner.SelectionChanged(position, -1);
            }
            notifyItemChanged(position);
        });
    }

    @Override
    public int getItemCount() {
        return serialBatchList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        RelativeLayout rl_parent;
        TextView tvBatchCode, tvBatchDate;
        ImageView ivChecked;

        public ViewHolderCustomer(View itemView) {
            super(itemView);
            rl_parent= itemView.findViewById(R.id.rl_parent);
            tvBatchCode = itemView.findViewById(R.id.tv_batch_code_load_in_batch);
            tvBatchDate = itemView.findViewById(R.id.tv_batch_date_load_in_batch);
            ivChecked = itemView.findViewById(R.id.iv_checked_loadin_batch);
        }
    }
    public void updateList(ArrayList<SerialBatchDataModel> list) {
        serialBatchList = list;
        notifyDataSetChanged();
    }
}
