package com.product.sfa.actionhistory.loadtransfer.REturnEmptyBottle;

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
import com.product.sfa.inventory.loadtransfer.LoadTransferReturnemptybottle.EmptyBottleHeaderActivity;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;

import java.util.ArrayList;

public class LoadTransferEmptyBotleReturnAHAdapter extends RecyclerView.Adapter<LoadTransferEmptyBotleReturnAHAdapter.ViewHolderItem>{

    private Context cContext;
    private ArrayList<LoadOutHeaderDataModel> item_list;

    public LoadTransferEmptyBotleReturnAHAdapter(Context cContext, ArrayList<LoadOutHeaderDataModel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;

    }


    @Override
    public LoadTransferEmptyBotleReturnAHAdapter.ViewHolderItem onCreateViewHolder( ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_request_adapter, parent, false);
        return new LoadTransferEmptyBotleReturnAHAdapter.ViewHolderItem(view);


    }

    @Override
    public void onBindViewHolder(ViewHolderItem holder, int position) {
        LoadOutHeaderDataModel model = item_list.get(position);

        holder.tvHeader.setText(model.getHeaderId());
        holder.tvDate.setText(model.getDate());
        holder.tvTime.setText(model.getTime());
        holder.rlLoadRequest.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, EmptyBottleHeaderActivity.class);
            intent.putExtra("isPage", "header");
            intent.putExtra("Id", model.getId());
            cContext.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }


    public class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvHeader, tvDate, tvTime,tvDraft;
        RelativeLayout rlLoadRequest;
        ImageView ivDone;
        public ViewHolderItem(View view) {
            super(view);
            tvHeader = itemView.findViewById(R.id.tv_header_id_load_request_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_load_request_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_load_request_adapter);
            rlLoadRequest = itemView.findViewById(R.id.rl_load_request_adapter);
            tvDraft = itemView.findViewById(R.id.tv_draft_load_request_adapter);
            ivDone = itemView.findViewById(R.id.iv_done_load_request_adapter);
        }
    }
}
