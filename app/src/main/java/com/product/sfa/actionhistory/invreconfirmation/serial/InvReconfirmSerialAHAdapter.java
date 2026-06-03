package com.product.sfa.actionhistory.invreconfirmation.serial;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class InvReconfirmSerialAHAdapter  extends RecyclerView.Adapter<InvReconfirmSerialAHAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    String uomId, ItemID;


    public InvReconfirmSerialAHAdapter(Context cContext, ArrayList<BatchArrayList> batch_list, String ItemID) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.ItemID = ItemID;

    }


    @Override
    public InvReconfirmSerialAHAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.inv_reconfirmation_serial_ah_adapter, parent, false);
        return new InvReconfirmSerialAHAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(InvReconfirmSerialAHAdapter.ViewHolderCustomer holder, int position) {
        final BatchArrayList model = batch_list.get(position);
        holder.tvBatchCode.setText(model.getBatchNumber());
        holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));


    }

    @Override
    public int getItemCount() {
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

    public void updateList(ArrayList<BatchArrayList> list) {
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
