package com.product.sfa.KPIs.ARCollectionKPI;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.sqlite.model.ARCollectionDetailDataModel;

import java.util.ArrayList;
import java.util.Locale;

public class KpiArCollectionDetailAdapter extends RecyclerView.Adapter<KpiArCollectionDetailAdapter.ViewHolderItem> {

    View view;
    private Context cContext;
    private ArrayList<ARCollectionDetailDataModel> item_list;

    public KpiArCollectionDetailAdapter(Context cContext, ArrayList<ARCollectionDetailDataModel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;

    }

    public KpiArCollectionDetailAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ar_collection_details_history_adapter, parent, false);
        return new KpiArCollectionDetailAdapter.ViewHolderItem(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(@NonNull KpiArCollectionDetailAdapter.ViewHolderItem holder, int position) {

        final ARCollectionDetailDataModel model = item_list.get(position);

        holder.tvInvoiceNo.setText(model.getInvId());
        holder.tvInvoiceDate.setText(model.getInvDate());

        holder.tvInvoiceAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getInvAmt())));
        holder.tvAllocatedAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getArd_Amount())));
        holder.tvBalancAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getBalanceAmt())));


    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvInvoiceNo;
        TextView tvInvoiceDate;
        TextView tvInvoiceAmt;
        TextView tvAllocatedAmt,tvBalancAmt;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvInvoiceNo = itemView.findViewById(R.id.tv_invoice_no_ar_collection_details_history_adapter);
            tvInvoiceDate = itemView.findViewById(R.id.tv_date_ar_collection_details_history_adapter);
            tvInvoiceAmt = itemView.findViewById(R.id.tv_inv_amt_ar_collection_details_history_adapter);
            tvAllocatedAmt = itemView.findViewById(R.id.tv_alct_Amt_ar_collection_details_history_adapter);
            tvBalancAmt = itemView.findViewById(R.id.tv_inv_bal_amt_ar_collection_details_history_adapter);
        }


    }

    public void updateList(ArrayList<ARCollectionDetailDataModel> list) {
        item_list = list;
        notifyDataSetChanged();

    }
}