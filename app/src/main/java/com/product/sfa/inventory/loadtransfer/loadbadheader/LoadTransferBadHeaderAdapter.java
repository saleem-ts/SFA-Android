package com.product.sfa.inventory.loadtransfer.loadbadheader;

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
import com.product.sfa.inventory.loadtransfer.details.LoadTransferBadDetailActivity;
import com.product.sfa.utils.sqlite.model.LoadOutBadHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadTransferBadHeaderAdapter extends RecyclerView.Adapter<LoadTransferBadHeaderAdapter.ViewHolderItem>{
    private Context cContext;
    private ArrayList<LoadOutBadHeaderDataModel> item_list;

    public LoadTransferBadHeaderAdapter(Context cContext, ArrayList<LoadOutBadHeaderDataModel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;

    }

    @Override
    public LoadTransferBadHeaderAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_request_adapter, parent, false);
        return new LoadTransferBadHeaderAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(LoadTransferBadHeaderAdapter.@NonNull ViewHolderItem holder, int position) {
        try{

        LoadOutBadHeaderDataModel model = item_list.get(position);

        holder.tvHeader.setText(model.getHeaderId());
        holder.tvDate.setText(model.getDate());
        holder.tvTime.setText(model.getTime());

        holder.rlLoadRequest.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, LoadTransferBadDetailActivity.class);
            intent.putExtra("isPage", "header");
            intent.putExtra("Id", String.valueOf(model.getId()));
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
        TextView tvHeader, tvDate, tvTime,tvDraft;
        RelativeLayout rlLoadRequest;
        ImageView ivDone;


        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvHeader = itemView.findViewById(R.id.tv_header_id_load_request_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_load_request_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_load_request_adapter);
            rlLoadRequest = itemView.findViewById(R.id.rl_load_request_adapter);
            tvDraft = itemView.findViewById(R.id.tv_draft_load_request_adapter);
            ivDone = itemView.findViewById(R.id.iv_done_load_request_adapter);


        }
    }
}
