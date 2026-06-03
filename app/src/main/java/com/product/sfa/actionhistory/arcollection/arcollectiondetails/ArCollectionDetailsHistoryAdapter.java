package com.product.sfa.actionhistory.arcollection.arcollectiondetails;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.sqlite.model.ARCollectionDetailDataModel;

import java.util.ArrayList;
import java.util.Locale;

public class ArCollectionDetailsHistoryAdapter extends RecyclerView.Adapter<ArCollectionDetailsHistoryAdapter.ViewHolderItem> {

    View view;
    private Context cContext;
    private ArrayList<ARCollectionDetailDataModel> item_list;

    public ArCollectionDetailsHistoryAdapter(Context cContext, ArrayList<ARCollectionDetailDataModel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;

    }

    public ArCollectionDetailsHistoryAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ar_collection_details_history_adapter, parent, false);
        return new ArCollectionDetailsHistoryAdapter.ViewHolderItem(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(@NonNull ArCollectionDetailsHistoryAdapter.ViewHolderItem holder, int position) {

        final ARCollectionDetailDataModel model = item_list.get(position);

        holder.tvInvoiceNo.setText(model.getInvNumber());
        holder.tvInvoiceDate.setText(model.getInvDate());
        holder.tvInvoiceAmt.setText(model.getInvAmt());
        holder.tvAllocatedAmt.setText(model.getAllocatedAmt());
//        holder.tvBalancAmt.setText(model.getBalanceAmt());
        Double total = Double.parseDouble(model.getBalanceAmt());
        holder.tvBalancAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",total));
//        holder.tvInvoiceAmt.setText(model.getInvAmt());
//        holder.tvAllocatedAmt.setText(model.getAllocatedAmt());
//        holder.tvBalancAmt.setText(model.getBalanceAmt());
        holder.tvInvoiceAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getInvAmt())));
        holder.tvAllocatedAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getAllocatedAmt())));
      //  holder.tvBalancAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getBalanceAmt())));


    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvInvoiceNo;
        TextView tvInvoiceDate;
        TextView tvInvoiceAmt;
        TextView tvAllocatedAmt,tvBalancAmt;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvInvoiceNo = itemView.findViewById(R.id.tv_invoice_no_ar_collection_details_history_adapter);
            tvInvoiceDate = itemView.findViewById(R.id.tv_date_ar_collection_details_history_adapter);
            tvInvoiceAmt = itemView.findViewById(R.id.tv_inv_amt_ar_collection_details_history_adapter);
            tvAllocatedAmt = itemView.findViewById(R.id.tv_alct_Amt_ar_collection_details_history_adapter);
            tvBalancAmt = itemView.findViewById(R.id.tv_inv_bal_amt_ar_collection_details_history_adapter);
        }


    }

    public void updateList(ArrayList<ARCollectionDetailDataModel> list) {
        item_list = list;
        notifyDataSetChanged();

    }
}