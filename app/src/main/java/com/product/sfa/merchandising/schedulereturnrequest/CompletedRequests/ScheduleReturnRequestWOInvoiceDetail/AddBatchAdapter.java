package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestWOInvoiceDetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestSingleInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnRequestBatchTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AddBatchAdapter extends RecyclerView.Adapter<AddBatchAdapter.ViewHolderItem> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<BatchArrayListInvoice> batchArrayList;
    totalupdate listener;

    public AddBatchAdapter(Context cContext, ArrayList<BatchArrayListInvoice> batchArrayList) {
        this.cContext = cContext;
        this.batchArrayList = batchArrayList;
        listener = (totalupdate) cContext;
        TempReturnRequestBatchTableAdapter.init(cContext);
        ReturnRequestSingleInvoiceBatchTableAdapter.init(cContext);
    }
    @Override
    public AddBatchAdapter.ViewHolderItem onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.added_batch_adapter, parent, false);
        return new AddBatchAdapter.ViewHolderItem(view);
    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(AddBatchAdapter.ViewHolderItem holder, int position) {
        try {
            BatchArrayListInvoice model = batchArrayList.get(position);
            holder.tvBatchCode.setText(model.getBatch_Code());
            holder.tvBatchDate.setText(model.getBatch_Date());
            holder.tvQty.setText(model.getBatchQty());
            holder.ivCancel.setOnClickListener(v -> {
                try {
                    int k = batchArrayList.size();
                    int a[];
                    String s1 = "";
                    for (int i = k - 1; i >= 0; i--) {
                        try {
                            if (batchArrayList.get(i).getBatch_Code().equals(holder.tvBatchCode.getText().toString())
                                    && !batchArrayList.get(i).getBatch_Code().equals("0")) {
                                if (s1.equals("")) {
                                    s1 = String.valueOf(i);
                                } else {
                                    s1 = s1 + "," + String.valueOf(i);
                                }
                            }
                        } catch (Exception ex) {

                        }

                    }

                    if (s1.equals("")) {
                        batchArrayList.remove(position);
                        notifyItemRemoved(position);
                        notifyItemRangeChanged(position, batchArrayList.size());

                    } else {
                        String[] namesList = s1.split(",");
                        for (String name : namesList) {
                            batchArrayList.remove(Integer.parseInt(name));
                            notifyItemRemoved(Integer.parseInt(name));
                            notifyItemRangeChanged(Integer.parseInt(name), batchArrayList.size());
                        }
                    }
                    listener.updatetotal();
                    TempReturnRequestBatchTableAdapter.deleteByItemId(model.getItemId(), model.getBatch_Code());
                    ReturnRequestSingleInvoiceBatchTableAdapter.deleteByItemId(model.getItemId(), model.getBatch_Code());
                } catch (Exception ex) {

                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public int getItemCount() {
        return batchArrayList.size();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, String supp) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supp)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvBatchCode, tvBatchDate, tvQty;
        ImageView ivCancel;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvBatchCode = itemView.findViewById(R.id.tv_batch_code);
            tvBatchDate = itemView.findViewById(R.id.tv_batch_date);
            tvQty = itemView.findViewById(R.id.tv_qty);

            ivCancel = itemView.findViewById(R.id.iv_cancel_return_adapter);

        }
    }
    public void updateList(ArrayList<BatchArrayListInvoice> list) {
        batchArrayList = list;
        notifyDataSetChanged();

    }
}
