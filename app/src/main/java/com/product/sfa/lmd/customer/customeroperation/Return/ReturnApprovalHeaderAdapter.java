package com.product.sfa.lmd.customer.customeroperation.Return;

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
import com.product.sfa.lmd.customer.customeroperation.Return.ApprovalDetail.ApprovalReturnDetailActivity;
import com.product.sfa.utils.sqlite.adapter.ReturnApprovalStatusTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ReturnApprovalHeaderAdapter extends RecyclerView.Adapter<ReturnApprovalHeaderAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<ReturnDataModel> returnList;
    String customerId, transactionId,payment_type;

    public ReturnApprovalHeaderAdapter(Context cContext, ArrayList<ReturnDataModel> returnBatchList, String customerId, String transactionId,String payment_type) {
        this.cContext = cContext;
        this.returnList = returnBatchList;
        this.customerId = customerId;
        this.transactionId = transactionId;
        this.payment_type = payment_type;
        ReturnApprovalStatusTableAdapter.init(cContext);
    }

    @NonNull
    @Override
    public ReturnApprovalHeaderAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_return_approval, parent, false);
        return new ReturnApprovalHeaderAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReturnApprovalHeaderAdapter.ViewHolderCustomer holder, int position) {
           try{
        final ReturnDataModel model = returnList.get(position);
        holder.tvReturnNumber.setText(model.getRequestNumber());
        holder.tvDate.setText(model.getDate());
        holder.tvInvoiceNumber.setText(model.getInvoiceNumber());
        if(model.getInvoiceNumber().equals("0")||model.getInvoiceNumber().equals("0.00")||model.getInvoiceNumber().equals("")) {
            holder.tvInvoiceNumber.setText(cContext.getResources().getString(R.string.without_invoice));
            holder.tvInvoice.setVisibility(View.GONE);

        }

        holder.tvApprovalStatus.setText(model.getApprovalStatus());
        holder.cv_parent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    ReturnApprovalStatusTableAdapter.deleteApprovalTable();
                    Intent intent = new Intent(cContext, ApprovalReturnDetailActivity.class);
                    intent.putExtra("req_number", model.getRequestNumber());
                    intent.putExtra("return_number", model.getReturnNumber());
                    intent.putExtra("approval_trans_id", model.getApprovalTransId());
                    intent.putExtra("isType", "noInvoice");
                    intent.putExtra("customerId", customerId);
                    intent.putExtra("transactionId", transactionId);
                    intent.putExtra("invoiceId", model.getInvoiceNumber());
                    intent.putExtra("invoiceDate", model.getDate());
                    intent.putExtra("requestId", model.getReturnId());
                    intent.putExtra("payment_type", payment_type);
                intent.putExtra("return_type", model.getReturnType());
                if(model.getApprovalStatus().equals("Pending")) {
                    intent.putExtra("isPage", "pending");
                }
                else {
                    intent.putExtra("isPage", "approved");
                }
                   cContext.startActivity(intent);
            }
        });
           } catch (Exception ex) {
               ex.printStackTrace();
                }
    }

    @Override
    public int getItemCount() {
        return returnList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        CardView cv_parent;
        ImageView ivCompleted;
        TextView tvRes, tvOpen,tvApprovalStatus;
        TextView tvReturnNumber, tvDate, tvStatus, tvInvoiceNumber, tvSep, tvInvoice;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            cv_parent = itemView.findViewById(R.id.cv_parent);
            tvReturnNumber = itemView.findViewById(R.id.tv_return_header_number);
            tvDate = itemView.findViewById(R.id.tv_return_date);
            tvStatus = itemView.findViewById(R.id.tv_return_header_staus);
            tvInvoiceNumber = itemView.findViewById(R.id.tv_return_invoice_number);
            tvSep = itemView.findViewById(R.id.tv_return_date_sep);
            tvInvoice = itemView.findViewById(R.id.tv_return_invoice);
            ivCompleted = itemView.findViewById(R.id.iv_completed);
            tvRes = itemView.findViewById(R.id.tv_res_return_adapter);
            tvApprovalStatus = itemView.findViewById(R.id.tv_status_approval_adapter);
        }
    }
}