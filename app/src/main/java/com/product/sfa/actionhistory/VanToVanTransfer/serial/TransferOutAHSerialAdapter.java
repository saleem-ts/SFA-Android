package com.product.sfa.actionhistory.VanToVanTransfer.serial;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.batch.BatchTotal;
import com.product.sfa.inventory.VanToVanTransfer.batch.TROUTBatchArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class TransferOutAHSerialAdapter extends RecyclerView.Adapter<TransferOutAHSerialAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {


    private Context cContext;
    private ArrayList<TROUTBatchArrayList> batch_list;



    public TransferOutAHSerialAdapter(Context cContext, ArrayList<TROUTBatchArrayList> batch_list) {
        this.cContext = cContext;
        this.batch_list = batch_list;


    }

    @Override
    public TransferOutAHSerialAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.transfer_out_serial_ah_adapter, parent, false);
        return new TransferOutAHSerialAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(TransferOutAHSerialAdapter.ViewHolderCustomer holder, int position) {
        final TROUTBatchArrayList model = batch_list.get(position);
        holder.tvBatchCode.setText(model.getBatch_Code());
        holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));


    }

    @Override
    public int getItemCount(){
    return batch_list.size();
}

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {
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

    public void updateList(ArrayList<TROUTBatchArrayList> list) {
        batch_list = list;
        notifyDataSetChanged();

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}
