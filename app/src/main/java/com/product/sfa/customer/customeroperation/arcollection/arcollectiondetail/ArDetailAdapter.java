package com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.model.ARCollectionDetailDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class ArDetailAdapter extends RecyclerView.Adapter<ArDetailAdapter.ViewHolderItem> {

    View view;
    private Context cContext;
    private ArrayList<ARCollectionDetailDataModel> item_list;

    public ArDetailAdapter(Context cContext, ArrayList<ARCollectionDetailDataModel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;

    }

    public ArDetailAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ar_detail_adapter, parent, false);
        return new ArDetailAdapter.ViewHolderItem(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(ArDetailAdapter.@NonNull ViewHolderItem holder, int position) {

        final ARCollectionDetailDataModel model = item_list.get(position);
        try {

            holder.tvInvoiceNo.setText(model.getInvNumber());
            holder.tvInvoiceDate.setText(model.getInvDate());
            holder.tvInvoiceAmt.setText(model.getInvAmt());
            holder.tvAllocatedAmt.setText(model.getAllocatedAmt());
//        holder.tvBalancAmt.setText(model.getBalanceAmt());
            Double total = Double.parseDouble(model.getBalanceAmt());
            holder.tvBalancAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
//        holder.tvInvoiceAmt.setText(model.getInvAmt());
//        holder.tvAllocatedAmt.setText(model.getAllocatedAmt());
//        holder.tvBalancAmt.setText(model.getBalanceAmt());
            holder.tvInvoiceAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getInvAmt())));
            holder.tvAllocatedAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getAllocatedAmt())));
            //  holder.tvBalancAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getBalanceAmt())));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }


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
    private void showAlertDialog (String title, String description, String postiveBtn, String negtiveBtn, String tag){

        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) cContext)
                .isCancelable(false)
                .show();
    }
}