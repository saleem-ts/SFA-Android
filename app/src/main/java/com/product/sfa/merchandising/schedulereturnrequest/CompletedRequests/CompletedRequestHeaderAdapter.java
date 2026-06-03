package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.CompletedReturnRequestsDetail.CompletedRequestsDetailActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CompletedRequestHeaderAdapter extends RecyclerView.Adapter<CompletedRequestHeaderAdapter.ViewHolderCustomer> implements  CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<CompletedRequestHeaderDataModel> List;

    public CompletedRequestHeaderAdapter(Context cContext, ArrayList<CompletedRequestHeaderDataModel> List) {
        this.cContext = cContext;
        this.List = List;


    }
    @Override
    public CompletedRequestHeaderAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.completed_request_header_adapter, parent, false);

        return new CompletedRequestHeaderAdapter.ViewHolderCustomer(view);

    }
    @Override
    public void onBindViewHolder(CompletedRequestHeaderAdapter.@NonNull ViewHolderCustomer holder, int position) {
        final CompletedRequestHeaderDataModel model = List.get(position);
        try {
            if (model.getStatus().equals("R")) {
                holder.tvRejected.setVisibility(View.VISIBLE);
            } else if (model.getStatus().equals("A")) {
                holder.tvApproved.setVisibility(View.VISIBLE);
            }

            if (model.getReturnType().equals("GR")) {
                holder.tvGoodRet.setVisibility(View.VISIBLE);
                holder.tvBadRet.setVisibility(View.INVISIBLE);

            } else if (model.getReturnType().equals("BR")) {
                holder.tvBadRet.setVisibility(View.VISIBLE);
                holder.tvGoodRet.setVisibility(View.INVISIBLE);

            }


            if (model.getInvoiceStatus().equals("Y")) {
                holder.tvInvNo.setText(model.getInvoiceNumber());
            } else if (model.getInvoiceStatus().equals("N")) {
                holder.tvInvNo.setVisibility(View.GONE);
                holder.tvInvLabel.setVisibility(View.GONE);
            }
//        holder.tvRetType.setText(model.getReturnType());
            holder.tvHeaderNo.setText(model.getRequestNumber());
            holder.tvDate.setText(model.getDate());
//        holder.tvStatus.setText(model.getStatus());

            holder.rl_layout.setOnClickListener(view -> {
                Intent intent = new Intent(cContext, CompletedRequestsDetailActivity.class);
                intent.putExtra("requestID", model.getRequestID());
                intent.putExtra("subTot", model.getSubTotal());
                intent.putExtra("vat", model.getVat());
                intent.putExtra("total", model.getTotal());
                intent.putExtra("status", model.getStatus());
                intent.putExtra("retType", model.getReturnType());
                intent.putExtra("invNo", model.getInvoiceNumber());
                intent.putExtra("headerId", model.getRequestNumber());
                intent.putExtra("date", model.getDate());
                intent.putExtra("invoiceStatus", model.getInvoiceStatus());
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
    @Override
    public int getItemCount()
    {
        return List.size();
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvGoodRet,tvBadRet,tvHeaderNo,tvInvNo,tvInvLabel,tvDate,tvApproved,tvRejected;
        RelativeLayout rl_layout;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvGoodRet = itemView.findViewById(R.id.tv_return_type_return_adapter_GR);
            tvBadRet = itemView.findViewById(R.id.tv_return_type_return_adapter_BR);
            tvHeaderNo = itemView.findViewById(R.id.tv_return_header_number);
            tvInvNo = itemView.findViewById(R.id.tv_return_invoice_number);
            tvInvLabel = itemView.findViewById(R.id.tv_return_invoice);
            tvDate = itemView.findViewById(R.id.tv_date_time);
            tvApproved = itemView.findViewById(R.id.tv_status_approval_adapter_approved);
            tvRejected = itemView.findViewById(R.id.tv_status_approval_adapter_rejected);
            rl_layout = itemView.findViewById(R.id.rl_parent);


        }
    }
    public void updateList(ArrayList<CompletedRequestHeaderDataModel> list) {
        List = list;
        notifyDataSetChanged();

    }
}