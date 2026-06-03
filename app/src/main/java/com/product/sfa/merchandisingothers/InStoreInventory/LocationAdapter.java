package com.product.sfa.merchandisingothers.InStoreInventory;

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

import java.util.ArrayList;

public class LocationAdapter extends RecyclerView.Adapter<LocationAdapter.ViewHolderItem>{

    private Context cContext;
    private ArrayList<InstoreInventoryDataModel> item_list;
    String customer_id,transaction_id,fromPage;

    public LocationAdapter(Context cContext, ArrayList<InstoreInventoryDataModel> item_list,String customer_id,String transaction_id,String fromPage) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.customer_id = customer_id;
        this.transaction_id = transaction_id;
        this.fromPage = fromPage;

    }


    @Override
    public ViewHolderItem onCreateViewHolder( ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_adapter, parent, false);
        return new ViewHolderItem(view);


    }

    @Override
    public void onBindViewHolder(ViewHolderItem holder, int position) {
        InstoreInventoryDataModel model = item_list.get(position);

        holder.tvHeader.setText(model.getLocation());
        if (model.getStatus().equals("Y")){
            holder.iv_tick.setVisibility(View.VISIBLE);
        }
        else
            holder.iv_tick.setVisibility(View.GONE);
        holder.rlLoadRequest.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, LocationItemsActivity.class);
            intent.putExtra("LocId",(model.getLocId()));
            intent.putExtra("Location",(model.getLocation()));
            intent.putExtra("customer_id",(customer_id));
            intent.putExtra("transaction_id",(transaction_id));
            intent.putExtra("fromPage",(fromPage));
//            intent.putExtra("CreatedDate",(model.getCreatedDate()));
//            intent.putExtra("Status",(model.getStatus()));
//            intent.putExtra("Current_Level",(model.getCurrent_Level()));
//            intent.putExtra("page","Customer");
//
            cContext.startActivity(intent);

        });

    }

    @Override
    public int getItemCount() {

        return item_list.size();    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvHeader, tvDate, tvTime,tvstatus;
        RelativeLayout rlLoadRequest;
        ImageView iv_tick;
        public ViewHolderItem(View view) {
            super(view);
            tvHeader = itemView.findViewById(R.id.tv_header_id_new_request_adapter);

            rlLoadRequest = itemView.findViewById(R.id.rl_new_request_adapter);
            tvstatus = itemView.findViewById(R.id.tv_status_request);
            iv_tick = itemView.findViewById(R.id.iv_tick);
        }
    }
}
