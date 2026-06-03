package com.product.sfa.lmd.action_history.AHDelivery.serial;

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
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHDeliverySerialAdapter extends RecyclerView.Adapter<AHDeliverySerialAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private Context cContext;
    private ArrayList<BatchArrayList> serialBatchList;

    public AHDeliverySerialAdapter(Context cContext, ArrayList<BatchArrayList> serialBatchList){
        this.cContext=cContext;
        this.serialBatchList=serialBatchList;

    }


    @Override
    public AHDeliverySerialAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_ah_loadin_serial, parent, false);
        return new AHDeliverySerialAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AHDeliverySerialAdapter.ViewHolderCustomer holder, int position) {
//        try {

        final BatchArrayList model = serialBatchList.get(position);
        holder.tvBatchCode.setText(model.getBatch_Code());
        holder.tvBatchDate.setText(model.getBatch_Date());

//        if (model.getChecked().equals("Y")) {
//            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
//        } else {
//            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
//        }
        holder.rl_parent.setEnabled(true);
//        if (status.equals("LD") || status.equals("ND") || vanToVanFlag.equals("TI")) {
//            holder.rl_parent.setEnabled(false);
//            holder.ivChecked.setEnabled(false);
//            holder.ivChecked.setAlpha(0.5f);
//
//        }




//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }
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
