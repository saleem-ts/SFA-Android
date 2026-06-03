package com.product.sfa.lmd.Inventory.loadin.lmdloadserial;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.serial.serialListner;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadInLmdSerialAdapter extends RecyclerView.Adapter<LoadInLmdSerialAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {

    private Context cContext;
    private ArrayList<BatchArrayList> serialBatchList;
    serialListner seriallistner;
    String status,vanToVanFlag,reasonId;
    String flag = "0";

    public LoadInLmdSerialAdapter(Context cContext, ArrayList<BatchArrayList> serialBatchList,String status,String vanToVanFlag,String reasonId){
        this.cContext=cContext;
        this.serialBatchList=serialBatchList;
        this.seriallistner = (serialListner) cContext;
        this.status = status;
        this.vanToVanFlag = vanToVanFlag;
        this.reasonId = reasonId;

    }


    @Override
    public LoadInLmdSerialAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_serial_loadin, parent, false);
        return new LoadInLmdSerialAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LoadInLmdSerialAdapter.ViewHolderCustomer holder, int position) {
        try {

        final BatchArrayList model = serialBatchList.get(position);
        holder.tvBatchCode.setText(model.getBatch_Code());
        holder.tvBatchDate.setText(model.getBatch_Date());

        if (model.getChecked().equals("Y")) {
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
        } else {
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
        }
        holder.rl_parent.setEnabled(true);
        if (status.equals("LD") || status.equals("ND") || vanToVanFlag.equals("TI")) {
            holder.rl_parent.setEnabled(false);
            holder.ivChecked.setEnabled(false);
            holder.ivChecked.setAlpha(0.5f);

        }
        //else {
////            holder.ivChecked.setEnabled(true);
////            holder.ivChecked.setAlpha(1.0f);
////            if(flag.equals("0")) {
//                if (Integer.parseInt(reasonId) > 0) {
//                    holder.ivChecked.setEnabled(false);
//                    model.setChecked("N");
//                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
//                    holder.ivChecked.setAlpha(0.5f);
//                    seriallistner.SelectionChanged(position, -1);
//                } else {
////                    holder.ivChecked.setEnabled(true);
////                    model.setChecked("Y");
////                    holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
////                    holder.ivChecked.setAlpha(1.0f);
////                    seriallistner.SelectionChanged(position, 1);
//                }
////
////            }
//            }


        holder.rl_parent.setOnClickListener(view -> {
            if (model.getChecked().equals("N")) {
                model.setChecked("Y");
                model.setLiQty("1");
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
                seriallistner.SelectionChanged(position, 1);
                flag = "1";
            } else {
                model.setChecked("N");
                model.setLiQty("0");
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
                seriallistner.SelectionChanged(position, -1);
                flag = "1";
            }
            notifyItemChanged(position);
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage,cContext.getResources().getString(R.string.ok), "", "", "");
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
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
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
    public void updateList(ArrayList<BatchArrayList> list) {
        serialBatchList = list;
        notifyDataSetChanged();
    }
}
