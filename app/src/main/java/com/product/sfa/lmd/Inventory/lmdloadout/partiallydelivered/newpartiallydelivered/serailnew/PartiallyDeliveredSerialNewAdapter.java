package com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.newpartiallydelivered.serailnew;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.serial.serialListner;
import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.partiallydelivereddetail.serial.PartiallyDeliveredSerialAdapter;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import java.util.ArrayList;

public class PartiallyDeliveredSerialNewAdapter extends RecyclerView.Adapter<PartiallyDeliveredSerialNewAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {

    private Context cContext;
    private ArrayList<BatchArrayList> serialBatchList;
    serialListner seriallistner;

    public PartiallyDeliveredSerialNewAdapter(Context cContext, ArrayList<BatchArrayList> serialBatchList){
        this.cContext=cContext;
        this.serialBatchList=serialBatchList;
        this.seriallistner = (serialListner) cContext;
    }


    @NonNull
    @Override
    public PartiallyDeliveredSerialNewAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.new_adapter_serial_list_pd, parent, false);
        return new PartiallyDeliveredSerialNewAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PartiallyDeliveredSerialNewAdapter.ViewHolderCustomer holder, int position) {
        try{
            final BatchArrayList model = serialBatchList.get(position);
            holder.tvBatchCode.setText(model.getBatch_Code());
            if (model.getChecked().equals("Y")) {
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.loadin_seleceted_sl));
                holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_blue));
            } else {
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.circle_white));
                holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_serial_rounded_blue));
            }
            holder.rl_parent.setEnabled(true);
            holder.rl_parent.setOnClickListener(view -> {
                if (model.getChecked().equals("N")) {
                    model.setChecked("Y");
                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.loadin_seleceted_sl));
                    holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_blue));
                    seriallistner.SelectionChanged(position, 1);
                    //UpdateListener.UpdateSingleItem(model.getIndex());
                } else {
                    model.setChecked("N");
                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.circle_white));
                    holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_serial_rounded_blue));                    seriallistner.SelectionChanged(position, -1);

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

        RelativeLayout rl_parent,rlChecked;
        TextView tvBatchCode, tvBatchDate;
        ImageView ivChecked;

        public ViewHolderCustomer(@org.checkerframework.checker.nullness.qual.NonNull View itemView) {
            super(itemView);
            rl_parent= itemView.findViewById(R.id.rl_parent_load_in_batch);
            tvBatchCode = itemView.findViewById(R.id.tv_batch_code_load_in_batch);
            ivChecked = itemView.findViewById(R.id.ivStatus);
        }
    }
}
