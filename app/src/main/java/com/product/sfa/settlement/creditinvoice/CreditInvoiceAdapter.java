package com.product.sfa.settlement.creditinvoice;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;

import java.util.ArrayList;
import java.util.Locale;

public class CreditInvoiceAdapter extends RecyclerView.Adapter<CreditInvoiceAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<CreditInvoiceArrayList> creditList;
    public CreditInvoiceAdapter(Context cContext, ArrayList<CreditInvoiceArrayList> creditList){
        this.cContext = cContext;
        this.creditList = creditList;

    }
    public CreditInvoiceAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.credit_invoice_adapter, parent, false);
        return new CreditInvoiceAdapter.ViewHolderItem(view);

    }




    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(@NonNull CreditInvoiceAdapter.ViewHolderItem holder, int position) {

        final CreditInvoiceArrayList model = creditList.get(position);

        holder.tvInvNo.setText(model.getCreditInvNo());
        holder.tvDate.setText(model.getCreditDate());
        holder.tvCustomer.setText(model.getCreditCustomer());
        holder.tvAmount.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(model.getCreditAmount())));

    }


    @Override
    public int getItemCount() {
        return creditList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder{
        TextView tvInvNo,tvDate,tvCustomer,tvAmount;
        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvInvNo = itemView.findViewById(R.id.tv_invno_credit_invoice_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_credit_invoice_adapter);
            tvCustomer = itemView.findViewById(R.id.tv_customer_credit_invoice_adapter);
            tvAmount = itemView.findViewById(R.id.tv_amount_credit_invoice_adapter);

        }


    }

    public void updateList(ArrayList<CreditInvoiceArrayList> list){
        creditList = list;
        notifyDataSetChanged();

    }
}