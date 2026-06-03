package com.product.sfa.settlement.arcollection;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;

import net.cachapa.expandablelayout.ExpandableLayout;

import java.util.ArrayList;
import java.util.Locale;

public class ArCollectionSettlementAdapter extends RecyclerView.Adapter<ArCollectionSettlementAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<ArCollectionSettlementArrayList> arCollectionList;

    public ArCollectionSettlementAdapter(Context cContext, ArrayList<ArCollectionSettlementArrayList> arCollectionList) {
        this.cContext = cContext;
        this.arCollectionList = arCollectionList;

    }

    public ArCollectionSettlementAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ar_collection_settlement_adapter, parent, false);
        return new ArCollectionSettlementAdapter.ViewHolderItem(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(@NonNull ArCollectionSettlementAdapter.ViewHolderItem holder, int position) {

        final ArCollectionSettlementArrayList model = arCollectionList.get(position);

        holder.tvCollNo.setText(model.getArCollNo());
        holder.tvDate.setText(model.getArDate());
        holder.tvCustomer.setText(model.getArCustomer());
        holder.tvAmount.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(model.getArAmount())));
        holder.tvMode.setText(model.getArMode());
        holder.tvBank.setText(model.getArBank());
        holder.tvChequeNo.setText(model.getArChequeNo());
        holder.tvChequeDate.setText(model.getArChequeDate());
    }


    @Override
    public int getItemCount() {
        return arCollectionList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvCollNo, tvDate, tvCustomer, tvAmount,tvMode,tvBank,tvChequeNo,tvChequeDate;
        ExpandableLayout expandableLayout;
        ConstraintLayout clLayout;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvCollNo = itemView.findViewById(R.id.tv_collno_ar_settlement_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_ar_settlement_adapter);
            tvCustomer = itemView.findViewById(R.id.tv_customer_ar_settlement_adapter);
            tvAmount = itemView.findViewById(R.id.tv_amount_ar_settlement_adapter);
            tvMode = itemView.findViewById(R.id.tv_mode_ar_settlement_adapter);
            tvBank = itemView.findViewById(R.id.tv_bank_name_ar_settlement_adapter);
            tvChequeNo = itemView.findViewById(R.id.tv_cheque_no_ar_settlement_adapter);
            tvChequeDate = itemView.findViewById(R.id.tv_cheque_date_value_ar_settlement_adapter);
            expandableLayout = itemView.findViewById(R.id.expandable_layout_ar_collection_settlement_adapter);
            clLayout = itemView.findViewById(R.id.cl_layout_ar_collection_settlement_adapter);

        }


    }

    public void updateList(ArrayList<ArCollectionSettlementArrayList> list) {
        arCollectionList = list;
        notifyDataSetChanged();

    }
}