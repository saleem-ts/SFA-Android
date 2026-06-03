package com.product.sfa.actionhistory.AHSplPrice;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.SpecialPrice.SpecialPriceDataModel;
import com.product.sfa.merchandisingothers.SpecialPrice.SpecialPriceHeaderDetailActivity;

import java.util.ArrayList;

public class AHSpecialPriceHeaderAdapter extends RecyclerView.Adapter<AHSpecialPriceHeaderAdapter.ViewHolderItem>{

    private Context cContext;
    private ArrayList<SpecialPriceDataModel> item_list;

    public AHSpecialPriceHeaderAdapter(Context cContext, ArrayList<SpecialPriceDataModel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;

    }


    @Override
    public ViewHolderItem onCreateViewHolder( ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.special_price_header_adapterah, parent, false);
        return new ViewHolderItem(view);


    }

    @Override
    public void onBindViewHolder(ViewHolderItem holder, int position) {
        SpecialPriceDataModel model = item_list.get(position);
        holder.tvHeader.setText(model.getSpr_Name());
        holder.tvDate.setText(model.getCreatedDate());
        holder.tvstatus.setText(model.getStatus());
        if (model.getStatus().equals(cContext.getResources().getString(R.string.level_approved)) || model.getStatus().equals(cContext.getResources().getString(R.string.rejected)) ){
            if (model.getStatus().equals(cContext.getResources().getString(R.string.rejected))){
                holder.tvstatus.setText(model.getStatus());
                holder.tvstatus.setTextColor(Color.parseColor("#e4a5a5"));}
            else  if (model.getStatus().equals(cContext.getResources().getString(R.string.level_approved))) {
                holder.tvstatus.setText(cContext.getResources().getString(R.string.Completed));
                holder.tvstatus.setTextColor(Color.parseColor("#bbdeb8"));
            }
        }
        else{
            holder.tvstatus.setText(cContext.getResources().getString(R.string.level)+model.getCurrent_Level());
            if (model.getCurrent_Level().equals("1"))
            holder.tvstatus.setTextColor(Color.parseColor("#d7d1a9"));
            else if (model.getCurrent_Level().equals("2"))
            holder.tvstatus.setTextColor(Color.parseColor("#b4badc"));
        }

        holder.rlLoadRequest.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, AHSpecialPriceHeaderDetailActivity.class);
            intent.putExtra("spr_ID",(model.getSpr_ID()));
            intent.putExtra("spr_Name",(model.getSpr_Name()));
            intent.putExtra("spr_fromDate",(model.getSpr_fromDate()));
            intent.putExtra("spr_toDate",(model.getSpr_toDate()));
            intent.putExtra("CreatedDate",(model.getCreatedDate()));
            intent.putExtra("Status",(model.getStatus()));
            intent.putExtra("Current_Level",(model.getCurrent_Level()));
            intent.putExtra("page","Customer");

            cContext.startActivity(intent);
        });


    }

    @Override
    public int getItemCount() {

        return item_list.size();    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvHeader, tvDate, tvTime,tvstatus;
        RelativeLayout rlLoadRequest;
//        ImageView ivDone;
        public ViewHolderItem(View view) {
            super(view);
            tvHeader = itemView.findViewById(R.id.tv_header_id_new_request_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_load_request_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_load_request_adapter);
            rlLoadRequest = itemView.findViewById(R.id.rl_new_request_adapter);
            tvstatus = itemView.findViewById(R.id.tv_status_request);
//            ivDone = itemView.findViewById(R.id.iv_done_load_request_adapter);
        }
    }
}
