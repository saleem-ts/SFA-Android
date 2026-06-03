package com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class ArCollectionListAdapter extends RecyclerView.Adapter<ArCollectionListAdapter.ViewHolderItem> implements  CustomAlertDialog.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<ArCollectionArrayList> invoiceList;


    public ArCollectionListAdapter(Context cContext, ArrayList<ArCollectionArrayList> invoiceList) {
        this.cContext = cContext;
        this.invoiceList = invoiceList;

    }
    @Override
    public ArCollectionListAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ar_collection_list_adapter, parent, false);
        return new ArCollectionListAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(ArCollectionListAdapter.@NonNull ViewHolderItem holder, int position) {

        ArCollectionArrayList model = invoiceList.get(position);
        try {

            holder.tvInvoiceNumber.setText(model.getInvoiceNumber());
            holder.tvInvoiceDate.setText(model.getInvoiceDate());
            holder.tvinvoiceAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getInvoiceAmount())));
            holder.tvBalanceAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getBalanceAmount())));
            holder.tvAllocatedAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getAllocatedAmount())));
            holder.tvDueOverDueStatus.setText(model.getDueOverDueStatus());
            if (Double.parseDouble(model.getAllocatedAmount()) != 0.0) {
                holder.rlInvoiceList.setBackgroundColor(Color.parseColor("#DCF1E2"));
            } else {
                holder.rlInvoiceList.setBackgroundColor(Color.parseColor("#ffffff"));
            }
            holder.tvDueOverDueStatus.setText(model.getDueOverDueStatus());
            if (model.getDueOverDueStatus().equals(cContext.getResources().getString(R.string.Overdue))) {
                holder.tvDueOverDueStatus.setTextColor(Color.parseColor("#AC2424"));
            } else {
                holder.tvDueOverDueStatus.setTextColor(Color.parseColor("#C09255"));
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }


    @Override
    public int getItemCount() {
        return invoiceList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvInvoiceNumber, tvInvoiceDate, tvinvoiceAmt,tvBalanceAmt,tvAllocatedAmt,tvDueOverDueStatus;
        RelativeLayout rlInvoiceList;


        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvInvoiceNumber = itemView.findViewById(R.id.tv_invno_ar_collection_list_adapter);
            tvInvoiceDate = itemView.findViewById(R.id.tv_date_ar_collection_list_adapter);
            tvinvoiceAmt = itemView.findViewById(R.id.tv_inv_amount_ar_collection_list_adapter);
            tvBalanceAmt = itemView.findViewById(R.id.tv_balamount_ar_collection_list_adapter);
            tvAllocatedAmt = itemView.findViewById(R.id.tv_alctamount_ar_collection_list_adapter);
            rlInvoiceList = itemView.findViewById(R.id.rl_ar_collection_list_adapter);
            tvDueOverDueStatus = itemView.findViewById(R.id.tv_due_overdue_status_ar_collection_list_adapter);

        }
    }

    public void updateList(ArrayList<ArCollectionArrayList> list){
        invoiceList = list;
        notifyDataSetChanged();

    }
}