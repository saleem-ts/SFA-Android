package com.product.sfa.actionhistory.ItemExpiryAH.ExpiryAlertInvoice;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.ItemExpiryAH.ExpiryAlertAHAdapter;
import com.product.sfa.actionhistory.ItemExpiryAH.ExpiryDataAhModel;
import com.product.sfa.merchandisingothers.itemexpiry.ExpiryAlertDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class ExpiryAlertInvoiceListingAHAdapter extends RecyclerView.Adapter<ExpiryAlertInvoiceListingAHAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<ExpiryDataAhModel> invList;



    public ExpiryAlertInvoiceListingAHAdapter(Context cContext, ArrayList<ExpiryDataAhModel> invList) {
        this.cContext = cContext;
        this.invList = invList;
    }

    @NonNull
    @NotNull
    @Override
    public ExpiryAlertInvoiceListingAHAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.expiry_alert_invoice_list_ah_adapter, parent, false);

        return new ExpiryAlertInvoiceListingAHAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(ViewHolderCustomer holder, int position) {
        final ExpiryDataAhModel model = invList.get(position);
        holder.tvInvoiceNumber.setText(model.getInvoiceNumber());
        holder.tvInvDate.setText(model.getInvoiceDate());
        holder.tvInvTime.setText(model.getInvoiceTime());
        holder.tvTotalPieces.setText(model.getInvoiceQty());
    }

    @Override
    public int getItemCount() {
        return invList.size();    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        RelativeLayout rl_layout;
        TextView tvInvoiceNumber, tvInvDate, tvInvTime, tvTotalPieces;
        public ViewHolderCustomer(View view) {
            super(view);
            tvInvoiceNumber = itemView.findViewById(R.id.tv_batch_number);
            tvInvDate = itemView.findViewById(R.id.tv_invoice_date);
            tvInvTime = itemView.findViewById(R.id.tv_invoice_time);
            tvTotalPieces = itemView.findViewById(R.id.tv_piece_count_adapter);
            rl_layout = itemView.findViewById(R.id.rl_item_list_loadin_details_adapter);
        }
    }
}
