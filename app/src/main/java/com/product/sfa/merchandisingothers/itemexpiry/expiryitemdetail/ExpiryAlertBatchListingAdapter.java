package com.product.sfa.merchandisingothers.itemexpiry.expiryitemdetail;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.itemexpiry.ExpiryAlertAdapter;
import com.product.sfa.merchandisingothers.itemexpiry.ExpiryAlertDataModel;
import com.product.sfa.merchandisingothers.itemexpiry.expiryalertbatchdetail.ExpiryAlertBatchDetailActivity;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class ExpiryAlertBatchListingAdapter extends RecyclerView.Adapter<ExpiryAlertBatchListingAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<ExpiryAlertDataModel> invList;
    Animation fadeInAnimation;
    String days,customerId;


    public ExpiryAlertBatchListingAdapter(Context cContext, ArrayList<ExpiryAlertDataModel> invList,String days,String customerId) {
        this.cContext = cContext;
        this.invList = invList;
        this.days = days;
        this.customerId = customerId;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);

    }


    @NonNull
    @NotNull
    @Override
    public ExpiryAlertBatchListingAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.expiry_alert_batch_list_adapter, parent, false);

        return new ExpiryAlertBatchListingAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ExpiryAlertBatchListingAdapter.ViewHolderCustomer holder, int position) {
        final ExpiryAlertDataModel model = invList.get(position);
        holder.tvBatchCode.setText(model.getBatchCode());
        holder.tvBatchExpDate.setText(model.getExpDate());
        holder.tvNoOfInvoices.setText(model.getNumberOfInvoices());
        holder.tvTotalPieces.setText(model.getNumberOfBatches());
        holder.tvExpdays.setText(model.getExpDays() +" "+cContext.getResources().getString(R.string.days));


        holder.rl_layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.rl_layout.startAnimation(fadeInAnimation);
                Intent intent = new Intent(cContext, ExpiryAlertBatchDetailActivity.class);
                intent.putExtra("itemCode",model.getItemCode());
                intent.putExtra("itemName",model.getItemName());
                intent.putExtra("itemId",model.getItemId());
                intent.putExtra("batchCount",model.getNumberOfBatches());
                intent.putExtra("totalQty",model.getTotalPieces());
                intent.putExtra("itemTotExpiryCount",model.getItemTotExpiryCount());
                intent.putExtra("expDate",model.getExpDate());
                intent.putExtra("expDays",model.getExpDays());
                intent.putExtra("batchNumber",model.getBatchCode());
                intent.putExtra("invoiceCount",model.getNumberOfInvoices());
                intent.putExtra("NoOfBatches",model.getBatchCount());
                intent.putExtra("batchUom",model.getItemUOM());

                intent.putExtra("days",days);
                intent.putExtra("customerId",customerId);

                cContext.startActivity(intent);

            }
        });
    }

    @Override
    public int getItemCount() {
        return invList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        RelativeLayout rl_layout;
        TextView tvBatchCode, tvBatchExpDate, tvNoOfInvoices, tvExpdays, tvTotalPieces;

        public ViewHolderCustomer(View itemView) {
            super(itemView);
            tvBatchCode = itemView.findViewById(R.id.tv_batch_number);
            tvBatchExpDate = itemView.findViewById(R.id.tv_batch_date);
            tvNoOfInvoices = itemView.findViewById(R.id.tv_invoice_number);
            tvExpdays = itemView.findViewById(R.id.tv_expire_days);
            tvTotalPieces = itemView.findViewById(R.id.tv_piece_count_adapter);
            rl_layout = itemView.findViewById(R.id.rl_item_list_loadin_details_adapter);
        }
    }
}

