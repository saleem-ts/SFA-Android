package com.product.sfa.inventory.loadtransfer.header;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadtransfer.details.goodNew.LoadTransferActivityNew;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;

import java.util.ArrayList;

public class LoadTransferGoodHeaderAdapter extends RecyclerView.Adapter<LoadTransferGoodHeaderAdapter.ViewHolderItem>{

    private Context cContext;
    private ArrayList<LoadOutHeaderDataModel> item_list;

    public LoadTransferGoodHeaderAdapter(Context cContext, ArrayList<LoadOutHeaderDataModel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;

    }

    @NonNull
    @Override
    public LoadTransferGoodHeaderAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_request_adapter, parent, false);
        return new LoadTransferGoodHeaderAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(@NonNull LoadTransferGoodHeaderAdapter.ViewHolderItem holder, int position) {
        try{

        LoadOutHeaderDataModel model = item_list.get(position);

        holder.tvHeader.setText(model.getHeaderId());
        holder.tvDate.setText(model.getDate());
        holder.tvTime.setText(model.getTime());
        holder.rlLoadRequest.setOnClickListener(view -> {
//            Intent intent = new Intent(cContext, LoadTransferActivity.class);
            Intent intent = new Intent(cContext, LoadTransferActivityNew.class);
            intent.putExtra("isPage", "header");
            intent.putExtra("Id", model.getId());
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
