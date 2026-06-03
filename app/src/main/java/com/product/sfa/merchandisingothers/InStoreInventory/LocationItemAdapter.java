package com.product.sfa.merchandisingothers.InStoreInventory;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import java.util.ArrayList;

public class LocationItemAdapter extends RecyclerView.Adapter<LocationItemAdapter.ViewHolderItem>{

    private Context cContext;
    private ArrayList<InstoreInventoryDataModel> item_list;
    String customer_id,transaction_id,Location;

    public LocationItemAdapter(Context cContext, ArrayList<InstoreInventoryDataModel> item_list,String Location) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.customer_id = customer_id;
        this.transaction_id = transaction_id;
        this.Location = Location;

    }


    @Override
    public ViewHolderItem onCreateViewHolder( ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.location_item_adapter, parent, false);
        return new ViewHolderItem(view);


    }

    @Override
    public void onBindViewHolder(ViewHolderItem holder, int position) {
        InstoreInventoryDataModel model = item_list.get(position);

        holder.tvHeader.setText(model.getPrd_Code());
        holder.tvDate.setText(model.getPrd_Name());
        holder.tvTime.setText(model.getBatchCount()+ " Batches");
        holder.rlLoadRequest.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, InstoreInventoryBatchActivity.class);
            intent.putExtra("PrdId",(model.getPrd_ID()));
            intent.putExtra("Prd_Code",(model.getPrd_Code()));
            intent.putExtra("Prd_Name",(model.getPrd_Name()));
            intent.putExtra("BatchCount",(model.getBatchCount()));
            intent.putExtra("Location",(Location));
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
