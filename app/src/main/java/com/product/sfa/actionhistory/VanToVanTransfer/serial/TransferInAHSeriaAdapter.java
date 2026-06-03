package com.product.sfa.actionhistory.VanToVanTransfer.serial;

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
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.Serial.TransferInSerialAdapter;
import com.product.sfa.inventory.VanToVanTransfer.batch.BatchTotal;
import com.product.sfa.inventory.VanToVanTransfer.batch.TROUTBatchArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class TransferInAHSeriaAdapter extends RecyclerView.Adapter<TransferInAHSeriaAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{



    private Context cContext;
    private ArrayList<TROUTBatchArrayList> batch_list;


    public TransferInAHSeriaAdapter(Context cContext, ArrayList<TROUTBatchArrayList> batch_list) {
        this.cContext = cContext;
        this.batch_list = batch_list;

    }
    @Override
    public TransferInAHSeriaAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.tr_in_ah_serial_adapter, parent, false);

        return new TransferInAHSeriaAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(TransferInAHSeriaAdapter.ViewHolderCustomer holder, int position) {
        final TROUTBatchArrayList model = batch_list.get(position);
        holder.tvBatchCode.setText(model.getBatch_Code());
        holder.iv_checked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
    }

    @Override
    public int getItemCount() {
        return batch_list.size();
    }



    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvBatchCode;


        ImageView ivMinus,ivPlus,iv_checked;

        EditText etLiQty;
        // RelativeLayout rlCustomerItems;
        RelativeLayout rl_parent;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            //  rlCustomerItems= itemView.findViewById(R.id.rl_customer_profile_adapter);
            tvBatchCode = itemView.findViewById(R.id.tv_batch_code_load_in_serial);
            iv_checked = itemView.findViewById(R.id.iv_checked_loadin_batch);
            rl_parent = itemView.findViewById(R.id.rl_cs_pc);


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
