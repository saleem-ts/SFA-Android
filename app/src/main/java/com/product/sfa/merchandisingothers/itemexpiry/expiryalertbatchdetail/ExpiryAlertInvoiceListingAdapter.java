package com.product.sfa.merchandisingothers.itemexpiry.expiryalertbatchdetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.itemexpiry.ExpiryAlertDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class ExpiryAlertInvoiceListingAdapter extends RecyclerView.Adapter<ExpiryAlertInvoiceListingAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<ExpiryAlertDataModel> invList;


    public ExpiryAlertInvoiceListingAdapter(Context cContext, ArrayList<ExpiryAlertDataModel> invList) {
        this.cContext = cContext;
        this.invList = invList;
    }


    @NonNull
    @NotNull
    @Override
    public ExpiryAlertInvoiceListingAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.expiry_alert_invoice_list_adapter, parent, false);

        return new ExpiryAlertInvoiceListingAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ExpiryAlertInvoiceListingAdapter.ViewHolderCustomer holder, int position) {
        final ExpiryAlertDataModel model = invList.get(position);
        holder.tvInvoiceNumber.setText(model.getInvoiceNumber());
        holder.tvInvDate.setText(model.getInvDate());
        holder.tvInvTime.setText(model.getInvTime());
        holder.tvTotalPieces.setText(model.getNumberOfInvoices());
        holder.tvUom.setText(model.getItemUOM());
    }

    @Override
    public int getItemCount() {
        return invList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        RelativeLayout rl_layout;
        TextView tvInvoiceNumber, tvInvDate, tvInvTime, tvTotalPieces,tvUom;

        public ViewHolderCustomer(View itemView) {
            super(itemView);
            tvInvoiceNumber = itemView.findViewById(R.id.tv_batch_number);
            tvInvDate = itemView.findViewById(R.id.tv_invoice_date);
            tvInvTime = itemView.findViewById(R.id.tv_invoice_time);
            tvTotalPieces = itemView.findViewById(R.id.tv_piece_count_adapter);
            rl_layout = itemView.findViewById(R.id.rl_item_list_loadin_details_adapter);
            tvUom = itemView.findViewById(R.id.tv_piece_adapter);
        }
    }
}
