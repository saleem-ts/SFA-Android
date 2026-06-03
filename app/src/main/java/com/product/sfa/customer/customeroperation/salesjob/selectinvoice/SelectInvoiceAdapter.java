package com.product.sfa.customer.customeroperation.salesjob.selectinvoice;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.model.RecentSalesHomeModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class SelectInvoiceAdapter extends RecyclerView.Adapter<SelectInvoiceAdapter.ViewHolderItem> implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<RecentSalesHomeModel> invoiceList;

    RecentSalesListener listener;

    public SelectInvoiceAdapter(Context cContext, ArrayList<RecentSalesHomeModel> invoiceList) {
        this.cContext = cContext;
        this.invoiceList = invoiceList;
        this.listener = (RecentSalesListener) cContext;

    }
    @Override
    public SelectInvoiceAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_recent_home, parent, false);
        return new SelectInvoiceAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(SelectInvoiceAdapter.@NonNull ViewHolderItem holder, int position) {

        RecentSalesHomeModel model = invoiceList.get(position);
        try {

            holder.tvOrdNumber.setText(model.getSalTxnId());
            holder.tvDate.setText(model.getSalesDate());
            holder.tvTime.setText(model.getSalesTime());

            holder.rlRecent.setOnClickListener(v -> {

                listener.intentPage(position);
            });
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
        return invoiceList.size();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvOrdNumber,tvDate,tvTime;
        RelativeLayout rlRecent;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvOrdNumber = itemView.findViewById(R.id.tv_ord_number_recent_home);
            rlRecent = itemView.findViewById(R.id.rl_recent_home);
            tvDate = itemView.findViewById(R.id.tv_date_recent_order);
            tvTime = itemView.findViewById(R.id.tv_time_recent_order);

        }
    }
}