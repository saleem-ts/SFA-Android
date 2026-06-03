package com.product.sfa.KPIs.loadoutkpi.gdstockkpi.serial;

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
import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.inventory.loadout.serial.LoadOutGRAdapter;

import java.util.ArrayList;

public class LoadoutVanStockSerialDetailApapter extends RecyclerView.Adapter<LoadoutVanStockSerialDetailApapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;
    serialListener seriallistner;
    String ItemID;

    public LoadoutVanStockSerialDetailApapter(Context cContext, ArrayList<BatchArrayList> batch_list){
        this.cContext=cContext;
        this.batch_list=batch_list;

    }

    @Override
    public LoadoutVanStockSerialDetailApapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_kpiserial_batch, parent, false);
        return new LoadoutVanStockSerialDetailApapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(LoadoutVanStockSerialDetailApapter.ViewHolderCustomer holder, int position) {
        final BatchArrayList model = batch_list.get(position);
        holder.tvBatchCode.setText(model.getLgb_Code());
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
}
