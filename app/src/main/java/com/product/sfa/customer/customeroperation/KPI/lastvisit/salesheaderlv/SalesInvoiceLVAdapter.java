package com.product.sfa.customer.customeroperation.KPI.lastvisit.salesheaderlv;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.salesheaderlv.salesdetails.SalesInvoiceLVDetailActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class SalesInvoiceLVAdapter extends RecyclerView.Adapter<SalesInvoiceLVAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<SalesHeaderDataModel> invoiceList;
    String page;


    public SalesInvoiceLVAdapter(Context cContext, ArrayList<SalesHeaderDataModel> invoiceList,String page) {
        this.cContext = cContext;
        this.invoiceList = invoiceList;
        this.page = page;

    }
    @Override
    public SalesInvoiceLVAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.sales_invoice_last_visit_adapter, parent, false);
        return new SalesInvoiceLVAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(SalesInvoiceLVAdapter.@NonNull ViewHolderItem holder, int position) {
        try {
            final SalesHeaderDataModel model = invoiceList.get(position);

            holder.tvInvoice.setText(model.getSaleNumber());
            holder.tvDate.setText(model.getCreatedDate());
            holder.tvTime.setText(model.getCreatedTime());
            // holder.tvSalesAmt.setText(model.getSalesAmount());
            holder.tvSalesAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(model.getSalesAmount()))));

            // holder.tvBdAmt.setText(model.getBdAmount());
            holder.tvBdAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(model.getBdAmount()))));

            // holder.tvGdAmt.setText(model.getGdAmount());
            holder.tvGdAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(model.getGdAmount()))));

            // holder.tvFocAmt.setText(model.getFcAmount());
            holder.tvFocAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(model.getFcAmount()))));

            holder.tvTotalInvoiceAmnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(model.getTotInvAmnt()))));
            // holder.tvTotalInvoiceAmnt.setText(model.getTotInvAmnt());

            holder.rlInvoiceList.setOnClickListener(view -> {
                Intent intent = new Intent(cContext, SalesInvoiceLVDetailActivity.class);
                intent.putExtra("salId", model.getSalId());
                intent.putExtra("page", page);
                intent.putExtra("invAmount", model.getTotInvAmnt());
                intent.putExtra("invoicenumber", model.getSaleNumber());
                intent.putExtra("time", model.getCreatedTime());
                intent.putExtra("date", model.getCreatedDate());
                cContext.startActivity(intent);
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }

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
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }


    @Override
    public int getItemCount() {
        return invoiceList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvInvoice, tvDate, tvTime,tvSalesAmt,tvGdAmt,tvBdAmt,tvFocAmt,tvTotalInvoiceAmnt;
        RelativeLayout rlInvoiceList;



        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvInvoice = itemView.findViewById(R.id.tv_invoice_sales_invoice_last_visit_adapter);
            tvSalesAmt = itemView.findViewById(R.id.tv_sales_amount_sales_invoice_last_visit_adapter);
            tvGdAmt = itemView.findViewById(R.id.tv_gd_amount_sales_invoice_last_visit_adapter);
            tvBdAmt = itemView.findViewById(R.id.tv_bd_amount_sales_invoice_last_visit_adapter);
            tvFocAmt = itemView.findViewById(R.id.tv_foc_amount_sales_invoice_last_visit_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_sales_invoice_last_visit_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_sales_invoice_last_visit_adapter);
            rlInvoiceList = itemView.findViewById(R.id.rl_sales_invoice_last_visit_adapter);
            tvTotalInvoiceAmnt = itemView.findViewById(R.id.tv_total_amount_sales_invoice_last_visit_adapter);

        }
    }
    public void updateList(ArrayList<SalesHeaderDataModel> list) {
        invoiceList = list;
        notifyDataSetChanged();

    }
}
