package com.product.sfa.settlement.payment;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.settlement.arcollection.ArCollectionSettlementArrayList;

import java.util.ArrayList;

public class PreviousVarianceAdapter extends RecyclerView.Adapter<PreviousVarianceAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<ArCollectionSettlementArrayList> invoiceList;


    public PreviousVarianceAdapter(Context cContext, ArrayList<ArCollectionSettlementArrayList> invoiceList) {
        this.cContext = cContext;
        this.invoiceList = invoiceList;

    }

    @NonNull
    @Override
    public PreviousVarianceAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.previous_variance_adapter, parent, false);
        return new PreviousVarianceAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(@NonNull PreviousVarianceAdapter.ViewHolderItem holder, int position) {

        ArCollectionSettlementArrayList model = invoiceList.get(position);

        holder.tvDateTime.setText(model.getDateTime());
        holder.tvVariance.setText(model.getVariance());

    }


    @Override
    public int getItemCount() {
        return invoiceList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvDateTime, tvVariance;
        RelativeLayout rlInvoiceList;


        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvDateTime = itemView.findViewById(R.id.tv_date_time);
            tvVariance = itemView.findViewById(R.id.tv_previous_variance);

        }
    }

    public void updateList(ArrayList<ArCollectionSettlementArrayList> list) {
        invoiceList = list;
        notifyDataSetChanged();

    }
}