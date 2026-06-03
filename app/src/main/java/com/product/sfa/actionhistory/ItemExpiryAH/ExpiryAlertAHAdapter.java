package com.product.sfa.actionhistory.ItemExpiryAH;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.ItemExpiryAH.ExpiryItemList.ExpiryItemDetailAHActivity;
import com.product.sfa.actionhistory.ReturnRequest.RRDetail.AHReturnRequestHeaderBatchActivity;
import com.product.sfa.merchandisingothers.itemexpiry.ExpiryAlertDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class ExpiryAlertAHAdapter extends RecyclerView.Adapter<ExpiryAlertAHAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<ExpiryDataAhModel> invList;
   String sectionValue;


    public ExpiryAlertAHAdapter(Context cContext, ArrayList<ExpiryDataAhModel> invList) {
        this.cContext = cContext;
        this.invList = invList;
    }

    @NonNull
    @NotNull
    @Override
    public ExpiryAlertAHAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.expiry_alert_ah_adapter, parent, false);

        return new ExpiryAlertAHAdapter.ViewHolderCustomer(view);
    }
    public void setSectionValue(String sectionValue) {
        this.sectionValue = sectionValue;
    }
    @Override
    public void onBindViewHolder(ViewHolderCustomer holder, int position) {
        final ExpiryDataAhModel model = invList.get(position);

        holder.tvItemCode.setText(model.getItemCode());
        holder.tvItemName.setText(model.getItemName());
        holder.tvNoOfBatches.setText(model.getItemTotExpiryCount());
        holder.tvTotalPieces.setText(model.getItemCount());


        holder.rl_layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent;
                intent = new Intent(cContext, ExpiryItemDetailAHActivity.class);
                intent.putExtra("ItemId", model.getItemId());
                intent.putExtra("ItemCode", model.getItemCode());
                intent.putExtra("ItemName", model.getItemName());
                intent.putExtra("ExpiryCount", model.getItemTotExpiryCount());
                intent.putExtra("Itemcount", model.getItemCount());
                intent.putExtra("range", sectionValue);
                cContext.startActivity(intent);


            }
        });
    }


    @Override
    public int getItemCount() {
        return invList.size();    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        RelativeLayout rl_layout;
        TextView tvItemCode, tvItemName, tvNoOfBatches, tvTotalPieces;
        public ViewHolderCustomer(View view) {
            super(view);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_good_stock_adapter);
            tvItemName = itemView.findViewById(R.id.tv_item_name_good_stock_adapter);
            tvNoOfBatches = itemView.findViewById(R.id.tv_number_of_batches);
            tvTotalPieces =itemView.findViewById(R.id.tv_piece_count_adapter);
            rl_layout=itemView.findViewById(R.id.rl_item_list_loadin_details_adapter);
        }
    }
}
