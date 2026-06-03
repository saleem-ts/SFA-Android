package com.product.sfa.lmd.action_history.AHReturn;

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

public class AHReturnSerialAdapter extends RecyclerView.Adapter<AHReturnSerialAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<GoodReturnSerialDataModel> serialBatchList;

    public AHReturnSerialAdapter(Context cContext, ArrayList<GoodReturnSerialDataModel> serialBatchList){
        this.cContext=cContext;
        this.serialBatchList=serialBatchList;
    }
    @Override
    public AHReturnSerialAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_serial_ah_return, parent, false);
        return new AHReturnSerialAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(AHReturnSerialAdapter.ViewHolderCustomer holder, int position) {
        final GoodReturnSerialDataModel model= serialBatchList.get(position);
        holder.tvBatchCode.setText(model.getBatchCode());
        holder.tvBatchDate.setText(model.getBatchDate());
//        if (model.getChecked().equals("Y")){
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
//        }else {
//            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
//        }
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
