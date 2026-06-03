package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.invoicelisting;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.product.sfa.R;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.ReturnRequestDetailActivity;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.WithInvoiceActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class RestrictedReturnInvoiceListingAdapter extends  RecyclerView.Adapter<RestrictedReturnInvoiceListingAdapter.ViewHolderCustomer> implements CustomAlertDialogOld.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<InvoiceListingDataModel> transactionList;
    String page,customerid,returntype;

    public RestrictedReturnInvoiceListingAdapter(Context cContext, ArrayList<InvoiceListingDataModel> transactionList,String page,String customerid,String returntype) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        this.page = page;
        this.customerid = customerid;
        this.returntype = returntype;
    }


    @NonNull
    @Override
    public RestrictedReturnInvoiceListingAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.rr_invoice_listing_adapter, parent, false);
        return new RestrictedReturnInvoiceListingAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(ViewHolderCustomer holder, int position) {
        final InvoiceListingDataModel model = transactionList.get(position);
        try {

            holder.tvTransactionId.setText(model.getInvoiceNumber());
            holder.tvDate.setText(model.getDate());
            holder.rl_customer_detail.setOnClickListener(view -> {
                Intent intent = new Intent(cContext, RestrictedReturnInvoiceItemListingActivity.class);
                intent.putExtra("invoiceNumber", model.getInvoiceNumber());
                intent.putExtra("invId", model.getInv_ID());
                intent.putExtra("subtotal", model.getSubTotal());
                intent.putExtra("vat", model.getVAT());
                intent.putExtra("total", model.getTotal());
                intent.putExtra("pagename", page);
                intent.putExtra("cusID", customerid);
                intent.putExtra("returntype", returntype);
                intent.putExtra("inv_no", model.getInvoiceNumber());
                cContext.startActivity(intent);
                ((RestrictedReturnInvoiceListingActivity) cContext).finish();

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

        return transactionList.size();
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvTransactionId;
        TextView tvDate;
        RelativeLayout rl_customer_detail;
        RelativeLayout liEditImg;
        public ViewHolderCustomer(View view) {
            super(view);
            try {
                tvTransactionId = itemView.findViewById(R.id.tv_transaction_id_loadin_home_history_adapter);
                tvDate = itemView.findViewById(R.id.tv_date_loadin_home_history_adapter);
                rl_customer_detail = itemView.findViewById(R.id.rl_loadin_home_history_adapter);
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
            }
        }
    }
    public void updateList(ArrayList<InvoiceListingDataModel> list) {
        transactionList = list;
        notifyDataSetChanged();

    }
}
