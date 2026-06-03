package com.product.sfa.lmd.customer.customeroperation.Return;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ReturnHeaderAdapter extends RecyclerView.Adapter<ReturnHeaderAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<ReturnDataModel> returnList;

    public ReturnHeaderAdapter(Context cContext, ArrayList<ReturnDataModel> returnBatchList){
        this.cContext=cContext;
        this.returnList=returnBatchList;
    }

    @NonNull
    @Override
    public ReturnHeaderAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_return, parent, false);
        return new ReturnHeaderAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReturnHeaderAdapter.ViewHolderCustomer holder, int position) {
        try{

        final ReturnDataModel model= returnList.get(position);
        if(model.getStatus().equals("Pending")){
            holder.tvStatus.setTextColor(Color.parseColor("#4D4D4D"));
            holder.ivCompleted.setVisibility(View.GONE);
        }
        else{
            holder.tvStatus.setTextColor(Color.parseColor("#C55757"));
            holder.ivCompleted.setVisibility(View.VISIBLE);

        }
        if (position==1 || position==3){
            holder.tvSep.setVisibility(View.GONE);
            holder.tvInvoice.setVisibility(View.GONE);
            holder.tvInvoiceNumber.setVisibility(View.GONE);
        }

        holder.tvStatus.setText(model.getStatus());
        holder.tvReturnNumber.setText(model.getReturnNumber());
        holder.tvDate.setText(model.getDate());
        holder.cv_parent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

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
        TextView tvReturnNumber, tvDate,tvInvoiceNumber,tvStatus,tvSep,tvInvoice;
        ImageView ivCompleted;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            cv_parent= itemView.findViewById(R.id.cv_parent);
            tvReturnNumber = itemView.findViewById(R.id.tv_return_header_number);
            tvDate = itemView.findViewById(R.id.tv_return_date);
            tvInvoiceNumber = itemView.findViewById(R.id.tv_return_invoice_number);
            tvStatus = itemView.findViewById(R.id.tv_return_header_staus);
            tvSep = itemView.findViewById(R.id.tv_return_date_sep);
            tvInvoice = itemView.findViewById(R.id.tv_return_invoice);
            ivCompleted = itemView.findViewById(R.id.iv_completed);
        }
    }
}