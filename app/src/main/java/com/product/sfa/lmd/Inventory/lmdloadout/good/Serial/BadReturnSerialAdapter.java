package com.product.sfa.lmd.Inventory.lmdloadout.good.Serial;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.serial.serialListner;
import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class BadReturnSerialAdapter extends RecyclerView.Adapter<BadReturnSerialAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private Context cContext;
    private ArrayList<BatchArrayList> serialBatchList;
    serialListner seriallistner;

    public BadReturnSerialAdapter(Context cContext, ArrayList<BatchArrayList> serialBatchList){
        this.cContext=cContext;
        this.serialBatchList=serialBatchList;
        this.seriallistner = (serialListner) cContext;
    }
    @Override
    public BadReturnSerialAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_serial_batch_return, parent, false);
        return new ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(BadReturnSerialAdapter.ViewHolderCustomer holder, int position) {
        try{
        final BatchArrayList model= serialBatchList.get(position);
        holder.tvBatchCode.setText(model.getBatch_Code());
        holder.tvBatchDate.setText(model.getBatch_Date());
        if ("Y".equals(model.getChecked())){
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
        }else {
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
        }
        holder.rl_parent.setOnClickListener(view -> {
            if ("N".equals(model.getChecked())) {
                model.setChecked("Y");
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
                //UpdateListener.UpdateSingleItem(model.getIndex());
                seriallistner.SelectionChanged(position, 1);
            } else {
                model.setChecked("N");
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
                //UpdateListener.deleteSingleItem(model.getIndex());
                seriallistner.SelectionChanged(position, -1);
            }
            notifyItemChanged(position);
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public int getItemCount() {
        return serialBatchList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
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
