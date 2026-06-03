package com.product.sfa.lmd.customer.customeroperation.Return;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.ReturnDataModel;
import com.product.sfa.lmd.customer.customeroperation.Return.ApprovalDetail.ApprovalReturnDetailActivity;
import com.product.sfa.lmd.customer.customeroperation.Return.ApprovalDetail.ReturnLMDVoidListner;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchLMDDataTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ApprovalAdapter extends RecyclerView.Adapter<ApprovalAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<com.product.sfa.customer.customeroperation.salesjob.ReturnDataModel> returnList;
    String customerId,transactionId,payment_type;
    ReturnLMDVoidListner listenerVoid;
    private Fragment dialogFragment;

    public ApprovalAdapter(Context cContext, ArrayList<com.product.sfa.customer.customeroperation.salesjob.ReturnDataModel> returnBatchList, String customerId, String transactionId, String payment_type, ReturnLMDVoidListner listenerVoid){
        this.cContext=cContext;
        this.returnList=returnBatchList;
        this.customerId=customerId;
        this.transactionId=transactionId;
        this.payment_type=payment_type;
        this.dialogFragment = dialogFragment;
        this.listenerVoid = listenerVoid;
        ReturnBatchLMDDataTableAdapter.init(cContext);
    }

    @NonNull
    @Override
    public ApprovalAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_approval_return, parent, false);
        return new ApprovalAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ApprovalAdapter.ViewHolderCustomer holder, int position) {
        try{

        final ReturnDataModel model= returnList.get(position);
        holder.tvReturnNumber.setText(model.getReturnNumber());
        holder.tvDate.setText(model.getDate());
        holder.tvStatus.setText(model.getStatus());
        holder.tvRes.setText(model.getReturnType());
        if(model.getReturnType().equals("GR")){
            holder.tvRes.setText(R.string.good_return);
            holder.tvRes.setTextColor(Color.parseColor("#33C81B"));
        } else {
            holder.tvRes.setText(R.string.bad_return);
            holder.tvRes.setTextColor(Color.parseColor("#F7350A"));
        }

        if (model.getInvoiceNumber() == null || model.getInvoiceNumber().equals("") || model.getInvoiceNumber().equals("0")) {
            holder.tvWithOutInvoice.setVisibility(View.VISIBLE);
            holder.tvWithInvoice.setVisibility(View.GONE);
            holder.tvSep.setVisibility(View.GONE);
            holder.tvInvoice.setVisibility(View.GONE);
            holder.tvInvoiceNumber.setVisibility(View.GONE);
        } else {
            holder.tvInvoice.setVisibility(View.VISIBLE);
            holder.tvWithInvoice.setVisibility(View.VISIBLE);
            holder.tvWithOutInvoice.setVisibility(View.GONE);
            holder.tvSep.setVisibility(View.VISIBLE);
            holder.tvInvoiceNumber.setVisibility(View.VISIBLE);
            holder.tvInvoiceNumber.setText(model.getInvoiceNumber());
        }

        if(model.getStatus().equals("Y")){
            holder.ivCompleted.setVisibility(View.VISIBLE);
            holder.ivMenu.setVisibility(View.VISIBLE);
        }
        else {
            holder.ivCompleted.setVisibility(View.GONE);
            holder.ivMenu.setVisibility(View.GONE);
        }
        holder.cv_parent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ReturnBatchLMDDataTableAdapter.deleteTable();
//                if (LoginSharedPref.getIsHelperRoute().equals("Y")){
                if(model.getStatus().equals("N")) {
                    Intent intent = new Intent(cContext, ApprovalReturnDetailActivity.class);
                    intent.putExtra("return_number", model.getReturnNumber());
                    intent.putExtra("req_number", model.getReturnNumber());
                    intent.putExtra("isType", "noInvoice");
                    intent.putExtra("customerId", customerId);
                    intent.putExtra("transactionId", transactionId);
                    intent.putExtra("invoiceId", model.getInvoiceNumber());
                    intent.putExtra("invoiceDate", model.getDate());
                    intent.putExtra("requestId", model.getRequestId());
                    intent.putExtra("sal_id", model.getSal_Id());
                    intent.putExtra("isPage", "normal");
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("return_type", model.getReturnType());
                    cContext.startActivity(intent);
                }
//            }
                else {
                        if(model.getStatus().equals("N")) {
                            Intent intent = new Intent(cContext, ApprovalReturnDetailActivity.class);
                            intent.putExtra("return_number", model.getReturnNumber());
                            intent.putExtra("req_number", model.getReturnNumber());
                            intent.putExtra("isType", "noInvoice");
                            intent.putExtra("customerId", customerId);
                            intent.putExtra("transactionId", transactionId);
                            intent.putExtra("invoiceId", model.getInvoiceNumber());
                            intent.putExtra("invoiceDate", model.getDate());
                            intent.putExtra("requestId", model.getRequestId());
                            intent.putExtra("sal_id", model.getSal_Id());
                            intent.putExtra("isPage", "normal");
                            intent.putExtra("return_type", model.getReturnType());
                            cContext.startActivity(intent);
                        }
//                    }
                }
            }
        });
        holder.ivMenu.setClickable(true);
        holder.ivMenu.setFocusable(true);
        holder.ivMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d("ApprovalAdapter", "ivMenu clicked at position: " + holder.getAdapterPosition());

                PopupMenu menuObject = new PopupMenu(cContext, v);
                menuObject.inflate(R.menu.void_menu_lmd);

                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        if (item.getItemId() == R.id.delete) {
                            Log.d("ApprovalAdapter", "Delete clicked for requestId: " + model.getRequestId());
                            listenerVoid.deleteDelivery(position, model.getRequestId(),model.getReturnNumber());
                            return true;
                        }
                        return false;
                    }
                });

                menuObject.show();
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
        ImageView ivCompleted,ivMenu;
        TextView tvRes,tvOpen;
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
            ivMenu = itemView.findViewById(R.id.iv_menu);
        }
    }
}