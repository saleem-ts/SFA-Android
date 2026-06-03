package com.product.sfa.inventory.inventoryreconfirmation.inventoryreconnew;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmationDetailActivity;
import com.product.sfa.inventory.loadtransfer.details.LoadTransferBadDetailActivity;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class InventoryReconfirmHeaderNewAdapter extends RecyclerView.Adapter<InventoryReconfirmHeaderNewAdapter.ViewHolderItem>{
    private Context cContext;
    private ArrayList<InvReconfirmDataModel> item_list;

    public InventoryReconfirmHeaderNewAdapter(Context cContext, ArrayList<InvReconfirmDataModel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;

    }

    @Override
    public InventoryReconfirmHeaderNewAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.inv_rec_header_new_adapter, parent, false);
        return new InventoryReconfirmHeaderNewAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(InventoryReconfirmHeaderNewAdapter.@NonNull ViewHolderItem holder, int position) {
        try{

            InvReconfirmDataModel model = item_list.get(position);

        holder.tvHeader.setText(model.getTransferCode());
        holder.tvTime.setText(model.getTime());

        holder.rlLoadRequest.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, InvReconfirmationDetailNewActivity.class);
            intent.putExtra("page", "header");
            intent.putExtra("headerId", model.getHeaderId());
            cContext.startActivity(intent);
        });

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }


    @Override
    public int getItemCount() {
        return item_list.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvHeader, tvDate, tvTime,tvstatus;
        RelativeLayout rlLoadRequest;
        ImageView ivDone;


        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvHeader = itemView.findViewById(R.id.tv_transfer_id);
            tvTime = itemView.findViewById(R.id.tv_transfer_time);
            tvstatus = itemView.findViewById(R.id.tv_transfer_status);
            rlLoadRequest = itemView.findViewById(R.id.rl_parent);


        }
    }
}
