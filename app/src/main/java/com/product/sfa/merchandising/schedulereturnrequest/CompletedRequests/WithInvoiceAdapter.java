package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.ReturnRequestDetailActivity;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class WithInvoiceAdapter extends RecyclerView.Adapter<WithInvoiceAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<WithInvoiceDataModel> invList;
    String transaction_id, subtotal, vat, total,cusID,RetReqSeq;

    public WithInvoiceAdapter(Context cContext, ArrayList<WithInvoiceDataModel> invList, String transaction_id, String subtotal, String vat, String total,String cusID,String RetReqSeq) {
        this.cContext = cContext;
        this.invList = invList;
        this.transaction_id = transaction_id;
        this.subtotal = subtotal;
        this.vat = vat;
        this.total = total;
        this.cusID = cusID;
        this.RetReqSeq = RetReqSeq;
    }
    @NonNull
    @NotNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.withinvoice_adapter, parent, false);

        return new ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderCustomer holder, int position) {
        final WithInvoiceDataModel model= invList.get(position);
        holder.tvInvoiceId.setText(model.getInvNumber());
        holder.tvdate.setText(model.getDate());
        holder.rl_Parent.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, ReturnRequestDetailActivity.class);
                intent.putExtra("invoiceNumber", model.getInvNumber());
                intent.putExtra("invId", model.getInvoiceId());
                intent.putExtra("RequestID", model.getInvoiceId());
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("cusID", cusID);
                intent.putExtra("RetReqSeq", RetReqSeq);
            intent.putExtra("subtotal",subtotal);
            intent.putExtra("vat",vat);
            intent.putExtra("total",total);
                cContext.startActivity(intent);
            ((WithInvoiceActivity)cContext).finish();

        });
    }
    @Override
    public int getItemCount() {
        return invList.size();
    }
    public class ViewHolderCustomer extends RecyclerView.ViewHolder{
        TextView tvInvoiceId,tvdate,tvtime;
        CardView rl_Parent;

        public ViewHolderCustomer(@NonNull @NotNull View itemView) {
            super(itemView);
            tvInvoiceId = itemView.findViewById(R.id.tv_headerId);
            tvdate = itemView.findViewById(R.id.tv_date);
            tvtime = itemView.findViewById(R.id.tv_time);
            rl_Parent = itemView.findViewById(R.id.rl_parent);

        }
    }
    public void updateList(ArrayList<WithInvoiceDataModel> list) {
        invList = list;
        notifyDataSetChanged();

    }
}