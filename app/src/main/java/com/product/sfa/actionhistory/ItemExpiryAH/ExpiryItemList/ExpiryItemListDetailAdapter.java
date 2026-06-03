package com.product.sfa.actionhistory.ItemExpiryAH.ExpiryItemList;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.ItemExpiryAH.ExpiryAlertInvoice.ExpiryAlertInvoiceListingActivity;
import com.product.sfa.actionhistory.ItemExpiryAH.ExpiryDataAhModel;
import com.product.sfa.merchandisingothers.itemexpiry.ExpiryAlertAdapter;
import com.product.sfa.merchandisingothers.itemexpiry.ExpiryAlertDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class ExpiryItemListDetailAdapter extends RecyclerView.Adapter<ExpiryItemListDetailAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<ExpiryDataAhModel> invList;
    String itemcount,range;



    public ExpiryItemListDetailAdapter(Context cContext, ArrayList<ExpiryDataAhModel> invList,String itemcount,String range) {
        this.cContext = cContext;
        this.invList = invList;
        this.itemcount = itemcount;
        this.range = range;
    }

    @NonNull
    @NotNull
    @Override
    public ExpiryItemListDetailAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.expiry_alert_item_detail_adapter, parent, false);

        return new ExpiryItemListDetailAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(ViewHolderCustomer holder, int position) {
        final ExpiryDataAhModel model = invList.get(position);
        holder.tvBatchCode.setText(model.getBatchNo());
        holder.tvBatchExpDate.setText(model.getExpiryDate());
        holder.tvNoOfInvoices.setText(model.getInvoiceCount());
        holder.tvTotalPieces.setText(model.getBatchQty());
        holder.tvExpdays.setText(model.getExpiryDay() +" "+cContext.getResources().getString(R.string.days));


        holder.rl_layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent;
                intent = new Intent(cContext, ExpiryAlertInvoiceListingActivity.class);
                intent.putExtra("ItemId", model.getItemId());
                intent.putExtra("ItemCode", model.getItemCode());
                intent.putExtra("ItemName", model.getItemName());
                intent.putExtra("ExpiryCount", model.getItemTotExpiryCount());
                intent.putExtra("Itemcount", model.getItemCount());
                intent.putExtra("range", range);
                intent.putExtra("batchno", model.getBatchNo());
                intent.putExtra("expirydate", model.getExpiryDate());
                intent.putExtra("expiryday", model.getExpiryDay());
                intent.putExtra("invoicec", model.getInvoiceCount());
                intent.putExtra("batchcount", model.getBatchQty());
                cContext.startActivity(intent);

            }
        });
    }

    @Override
    public int getItemCount() {
        return invList.size();    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        RelativeLayout rl_layout;
        TextView tvBatchCode, tvBatchExpDate, tvNoOfInvoices, tvExpdays, tvTotalPieces;
        public ViewHolderCustomer(View view) {
            super(view);
            tvBatchCode = itemView.findViewById(R.id.tv_batch_number);
            tvBatchExpDate = itemView.findViewById(R.id.tv_batch_date);
            tvNoOfInvoices = itemView.findViewById(R.id.tv_invoice_number);
            tvExpdays = itemView.findViewById(R.id.tv_expire_days);
            tvTotalPieces = itemView.findViewById(R.id.tv_piece_count_adapter);
            rl_layout = itemView.findViewById(R.id.rl_item_list_loadin_details_adapter);
        }
    }
}
