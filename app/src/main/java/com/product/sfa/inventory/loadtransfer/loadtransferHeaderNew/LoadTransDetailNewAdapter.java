package com.product.sfa.inventory.loadtransfer.loadtransferHeaderNew;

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
import com.product.sfa.inventory.loadtransfer.details.goodNew.LoadTransferActivityNew;
import com.product.sfa.inventory.loadtransfer.details.badNew.LoadTransferBadDetailNewActivity;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadTransDetailNewAdapter extends RecyclerView.Adapter<LoadTransDetailNewAdapter.ViewHolderItem>{
    private Context cContext;
    private ArrayList<LoadOutHeaderDataModel> item_list;
    String ispage;

    public LoadTransDetailNewAdapter(Context cContext, ArrayList<LoadOutHeaderDataModel> item_list,String ispage) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.ispage = ispage;

    }

    @Override
    public LoadTransDetailNewAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.loadtransfer_adapter_detail_new, parent, false);
        return new LoadTransDetailNewAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(LoadTransDetailNewAdapter.@NonNull ViewHolderItem holder, int position) {
        try{

        LoadOutHeaderDataModel model = item_list.get(position);

        holder.tvHeader.setText(model.getHeaderId());
        holder.tvTime.setText(model.getTime());

        holder.rlLoadRequest.setOnClickListener(view -> {
            if(ispage.equals("Good")) {
                Intent intent = new Intent(cContext, LoadTransferActivityNew.class);
                intent.putExtra("isPage", "header");
                intent.putExtra("Id", String.valueOf(model.getId()));
                cContext.startActivity(intent);
            }
            else if(ispage.equals("Bad")){
                Intent intent = new Intent(cContext, LoadTransferBadDetailNewActivity.class);
                intent.putExtra("isPage", "header");
                intent.putExtra("Id", String.valueOf(model.getId()));
                cContext.startActivity(intent);
            }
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
