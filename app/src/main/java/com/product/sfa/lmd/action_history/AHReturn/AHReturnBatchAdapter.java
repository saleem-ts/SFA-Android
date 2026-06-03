package com.product.sfa.lmd.action_history.AHReturn;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.lmd.customer.customeroperation.Return.BatchArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHReturnBatchAdapter extends RecyclerView.Adapter<AHReturnBatchAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;


    public AHReturnBatchAdapter(Context cContext, ArrayList<BatchArrayList> batch_list) {
        this.cContext = cContext;
        this.batch_list = batch_list;
    }
    @Override
    public AHReturnBatchAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.batch_adapter_return_ah, parent, false);

        return new AHReturnBatchAdapter.ViewHolderCustomer(view);
    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(AHReturnBatchAdapter.ViewHolderCustomer holder, int position) {
        try {
            final BatchArrayList model = batch_list.get(position);
            holder.tvBatchDate.setText(model.getBatch_Code());
            holder.tvBatchCode.setText(model.getBatch_Date());
            holder.tvUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getBatch_Uom()));
            holder.tvUomQty.setText(model.getLiQty());

        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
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
                .isCancelable(false)
                .show();
    }

    @Override
    public int getItemCount() {
        return batch_list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvBatchCode;
        TextView tvBatchDate;
        TextView tvUom;
        TextView tvUomQty;



        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvBatchCode = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            tvUom = itemView.findViewById(R.id.tv_uom_adapter);
            tvUomQty = itemView.findViewById(R.id.tv_rtn_qty_adapter);

        }
    }

    public void updateList(ArrayList<BatchArrayList> list) {
        batch_list = list;
        notifyDataSetChanged();

    }
}
