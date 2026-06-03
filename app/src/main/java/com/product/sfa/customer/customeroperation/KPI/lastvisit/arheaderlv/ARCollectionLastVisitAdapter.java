package com.product.sfa.customer.customeroperation.KPI.lastvisit.arheaderlv;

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

public class ARCollectionLastVisitAdapter extends RecyclerView.Adapter<ARCollectionLastVisitAdapter.ViewHolderItem> implements CustomAlertDialog.OnAlertButtonClickListeners{

    View view;
    private Context cContext;
    private ArrayList<ARCollectionDetailDataModel> item_list;

    public ARCollectionLastVisitAdapter(Context cContext, ArrayList<ARCollectionDetailDataModel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;

    }

    public ARCollectionLastVisitAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_ar_collection_insigts, parent, false);
        return new ARCollectionLastVisitAdapter.ViewHolderItem(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(ARCollectionLastVisitAdapter.@NonNull ViewHolderItem holder, int position) {

        final ARCollectionDetailDataModel model = item_list.get(position);
        try {
        holder.tvInvoiceNo.setText(model.getInvNumber());
            if (model.getInvDate() != null) {
                holder.tvInvoiceDate.setText(model.getInvDate());
            }
            else{
                holder.tvInvoiceDate.setText("");
            }
            if (model.getInvAmt() != null) {
                double invoiceAmount = Double.parseDouble(model.getInvAmt().replace(",", ""));
                holder.tvInvoiceAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                        invoiceAmount));
            }
            else{
                holder.tvInvoiceAmt.setText("");
            }

//        holder.tvAllocatedAmt.setText(model.getAllocatedAmt());
//        holder.tvBalancAmt.setText(model.getBalanceAmt());
//        Double total = Double.parseDouble(model.getBalanceAmt());
//        holder.tvBalancAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",total));
//        holder.tvInvoiceAmt.setText(model.getInvAmt());
//        holder.tvAllocatedAmt.setText(model.getAllocatedAmt());
//        holder.tvBalancAmt.setText(model.getBalanceAmt());
//        double invoiceAmount = Double.parseDouble(model.getInvAmt().replace(",", ""));

        // Format the number with the specified decimal count
//        holder.tvInvoiceAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", invoiceAmount));
//        holder.tvInvoiceAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getInvAmt())));
        double allocatedAmount = Double.parseDouble(model.getAllocatedAmt().replace(",", ""));

        // Format the number with the specified decimal count
        holder.tvAllocatedAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", allocatedAmount));
//        holder.tvAllocatedAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getAllocatedAmt())));
        //  holder.tvBalancAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getBalanceAmt())));
        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }


    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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
}
