package com.product.sfa.lmd.kpi.Return;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.lmd.customer.customeroperation.Return.ReturnDataModel;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class KPIReturnFragmentAdapter extends RecyclerView.Adapter<KPIReturnFragmentAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private Context cContext;
    private ArrayList<ReturnDataModel> returnList;

    public KPIReturnFragmentAdapter(Context cContext, ArrayList<ReturnDataModel> returnBatchList){
        this.cContext=cContext;
        this.returnList=returnBatchList;

    }
    @Override
    public KPIReturnFragmentAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_kpi_return_fragment, parent, false);
        return new KPIReturnFragmentAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(KPIReturnFragmentAdapter.ViewHolderCustomer holder, int position) {
        try{
        final ReturnDataModel model= returnList.get(position);
        holder.tvReturnNumber.setText(model.getInvoiceNumber());
        holder.tvDate.setText(model.getDate());
        holder.tvStatus.setText(model.getStatus());
        holder.tvCusCode.setText(model.getCus_Code() +" - ");
        holder.tvCusName.setText(model.getCus_Name());

        if(model.getInv_InvoiceID().equals("") || model.getInv_InvoiceID().equals("0")){
            holder.tvWithOutInvoice.setVisibility(View.VISIBLE);
            holder.tvSep.setVisibility(View.VISIBLE);
            holder.tvInvoice.setVisibility(View.VISIBLE);
            holder.tvInvoiceNumber.setVisibility(View.VISIBLE);
            holder.tvInvoiceNumber.setText(model.getType());
            holder.tvWithInvoice.setVisibility(View.GONE);
        }
        else {
            holder.tvInvoice.setVisibility(View.VISIBLE);
            holder.tvWithInvoice.setVisibility(View.VISIBLE);
            holder.tvWithOutInvoice.setVisibility(View.GONE);
            holder.tvSep.setVisibility(View.VISIBLE);
            holder.tvInvoiceNumber.setVisibility(View.VISIBLE);
            holder.tvInvoiceNumber.setText(model.getType());
        }

        holder.cv_parent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(cContext, KPIReturnDetailActivity.class);
                intent.putExtra("return_number", model.getInvoiceNumber());
                intent.putExtra("isType", model.getType());
                intent.putExtra("customerId", model.getCus_ID());
                intent.putExtra("invoiceId", model.getInv_InvoiceID());
                intent.putExtra("invoiceDate", model.getDate());
                intent.putExtra("requestId", String.valueOf(model.getRrh_ID()));
                intent.putExtra("customerCode", model.getCus_Code());
                intent.putExtra("customerName", model.getCus_Name());
                cContext.startActivity(intent);
            }
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public int getItemCount() {
        return returnList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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
                .isCancelable(true)
                .show();
    }


    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        CardView cv_parent;
        ImageView ivCompleted;
        TextView tvRes,tvCusCode,tvCusName;
        TextView tvReturnNumber, tvDate,tvStatus,tvInvoiceNumber,tvSep,tvInvoice, tvWithInvoice ,tvWithOutInvoice;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            cv_parent= itemView.findViewById(R.id.cv_parent);
            tvReturnNumber = itemView.findViewById(R.id.tv_return_header_number);
            tvDate = itemView.findViewById(R.id.tv_return_date);
            tvStatus = itemView.findViewById(R.id.tv_return_header_staus);
            tvInvoiceNumber = itemView.findViewById(R.id.tv_return_invoice_number);
            tvSep = itemView.findViewById(R.id.tv_return_date_sep);
            tvInvoice = itemView.findViewById(R.id.tv_return_invoice);
            ivCompleted = itemView.findViewById(R.id.iv_completed);
            tvRes = itemView.findViewById(R.id.tv_res_return_adapter);
            tvWithOutInvoice = itemView.findViewById(R.id.tv_with_Out_invoice);
            tvWithInvoice = itemView.findViewById(R.id.tv_with_invoice);
            tvCusCode = itemView.findViewById(R.id.tv_code);
            tvCusName = itemView.findViewById(R.id.tv_cus_name);
        }
    }
    public void updateList(ArrayList<ReturnDataModel> list) {
        returnList = list;
        notifyDataSetChanged();

    }
}
