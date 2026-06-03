package com.product.sfa.lmd.action_history.AHReturn;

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

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHReturnAdapter extends RecyclerView.Adapter<AHReturnAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<ReturnDataModel> returnList;

    public AHReturnAdapter(Context cContext, ArrayList<ReturnDataModel> returnBatchList){
        this.cContext=cContext;
        this.returnList=returnBatchList;

    }
    @Override
    public AHReturnAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_shedule_return, parent, false);
        return new AHReturnAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(AHReturnAdapter.ViewHolderCustomer holder, int position) {
        final ReturnDataModel model= returnList.get(position);
        holder.tvReturnNumber.setText(model.getInvoiceNumber());
        holder.tvDate.setText(model.getDate());
        holder.tvStatus.setText(model.getStatus());
        holder.tvCusCode.setText(model.getCus_Code() +" - ");
        holder.tvCusName.setText(model.getCus_Name() );

        if(model.getInv_InvoiceID().equals("") || model.getInv_InvoiceID().equals("0")){
            holder.tvWithOutInvoice.setVisibility(View.VISIBLE);
            holder.tvSep.setVisibility(View.VISIBLE);
            holder.tvInvoice.setVisibility(View.VISIBLE);
            holder.tvInvoiceNumber.setVisibility(View.VISIBLE);
            if ("BR".equalsIgnoreCase(model.getType())) {
                holder.tvInvoiceNumber.setText(cContext.getResources().getString(R.string.bad_return));
            } else {
                holder.tvInvoiceNumber.setText(cContext.getResources().getString(R.string.good_return));
            }
            holder.tvWithInvoice.setVisibility(View.GONE);
        }
        else {
            holder.tvInvoice.setVisibility(View.VISIBLE);
            holder.tvWithInvoice.setVisibility(View.VISIBLE);
            holder.tvWithOutInvoice.setVisibility(View.GONE);
            holder.tvSep.setVisibility(View.VISIBLE);
            holder.tvInvoiceNumber.setVisibility(View.VISIBLE);
            if ("BR".equalsIgnoreCase(model.getType())) {
                holder.tvInvoiceNumber.setText(cContext.getResources().getString(R.string.bad_return));
            } else {
                holder.tvInvoiceNumber.setText(cContext.getResources().getString(R.string.good_return));
            }
//            holder.tvInvoiceNumber.setText(model.getInv_InvoiceID());
        }

        holder.ivCompleted.setVisibility(View.GONE);
        holder.cv_parent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(cContext, AHReturnDetailActivity.class);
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
    }

    @Override
    public int getItemCount() {
        return returnList.size();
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
