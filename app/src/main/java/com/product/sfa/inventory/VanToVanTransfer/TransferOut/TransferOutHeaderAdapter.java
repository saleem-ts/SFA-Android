package com.product.sfa.inventory.VanToVanTransfer.TransferOut;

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
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class TransferOutHeaderAdapter extends RecyclerView.Adapter<TransferOutHeaderAdapter.ViewHolderItem> {
    private Context cContext;
    private ArrayList<VanTransferDataModel> TransferInList;

    public TransferOutHeaderAdapter(Context cContext, ArrayList<VanTransferDataModel> TransferInList) {
        this.cContext = cContext;
        this.TransferInList = TransferInList;
    }

    @Override
    public TransferOutHeaderAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.van_transfer_adapter, parent, false);
        return new TransferOutHeaderAdapter.ViewHolderItem(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TransferOutHeaderAdapter.ViewHolderItem holder, int position) {
        try{

        final VanTransferDataModel model = TransferInList.get(position);
        holder.tvTransferCode.setText(model.getTransferCode());
        holder.tvDate.setText(model.getDate());
        holder.tvRoute.setText(cContext.getResources().getString(R.string.To_Route)+" : " +model.getRoute() + " ( " +  model.getRouteName() +" ) " );
        if (model.getStatus().equals("IN")) {
            holder.ivInitiated.setVisibility(View.VISIBLE);
            holder.ivConfirmed.setVisibility(View.GONE);
            holder.ivReConfirmed.setVisibility(View.GONE);
            holder.ivCompleted.setVisibility(View.GONE);
            holder.ivRejected.setVisibility(View.GONE);
        } else if (model.getStatus().equals("SC")) {
            holder.ivInitiated.setVisibility(View.GONE);
            holder.ivConfirmed.setVisibility(View.GONE);
            holder.ivReConfirmed.setVisibility(View.GONE);
            holder.ivCompleted.setVisibility(View.GONE);
            holder.ivRejected.setVisibility(View.VISIBLE);
        } else if (model.getStatus().equals("RC")) {
            holder.ivInitiated.setVisibility(View.GONE);
            holder.ivConfirmed.setVisibility(View.VISIBLE);
            holder.ivReConfirmed.setVisibility(View.GONE);
            holder.ivCompleted.setVisibility(View.GONE);
            holder.ivRejected.setVisibility(View.GONE);
        } else if (model.getStatus().equals("RR")) {
            holder.ivInitiated.setVisibility(View.GONE);
            holder.ivConfirmed.setVisibility(View.GONE);
            holder.ivReConfirmed.setVisibility(View.GONE);
            holder.ivCompleted.setVisibility(View.GONE);
            holder.ivRejected.setVisibility(View.VISIBLE);
        } else if (model.getStatus().equals("SR")) {
            holder.ivInitiated.setVisibility(View.GONE);
            holder.ivConfirmed.setVisibility(View.GONE);
            holder.ivReConfirmed.setVisibility(View.VISIBLE);
            holder.ivCompleted.setVisibility(View.GONE);
            holder.ivRejected.setVisibility(View.GONE);
        } else if (model.getStatus().equals("SJ")) {
            holder.ivInitiated.setVisibility(View.GONE);
            holder.ivConfirmed.setVisibility(View.GONE);
            holder.ivReConfirmed.setVisibility(View.GONE);
            holder.ivCompleted.setVisibility(View.GONE);
            holder.ivRejected.setVisibility(View.VISIBLE);
        } else if (model.getStatus().equals("RM")) {
            holder.ivInitiated.setVisibility(View.GONE);
            holder.ivConfirmed.setVisibility(View.GONE);
            holder.ivReConfirmed.setVisibility(View.GONE);
            holder.ivCompleted.setVisibility(View.VISIBLE);
            holder.ivRejected.setVisibility(View.GONE);
        }
        //if (model.getStatus().equals("IN") || model.getStatus().equals("SC") || model.getStatus().equals("RR")) {

        if (model.getStatus().equals("RC") || model.getStatus().equals("RM")|| model.getStatus().equals("SR") ) {
            holder.layout.setOnClickListener(view -> {
                Intent intent = new Intent(cContext, TransferOutReconfirmActivity.class);
                intent.putExtra("page", "headerPage");
                intent.putExtra("transferID", model.getTransferCode());
                intent.putExtra("transDate", model.getDate());
                intent.putExtra("transStatus", model.getStatus());
                intent.putExtra("route", model.getRoute());
                intent.putExtra("routeName", model.getRouteName());
                cContext.startActivity(intent);
            });
        }

        else if (model.getStatus().equals("IN")) {
            holder.layout.setOnClickListener(view -> {
                Intent intent = new Intent(cContext, TransferOutActivity.class);
                intent.putExtra("page", "headerPage");
                intent.putExtra("transferID", model.getTransferCode());
                intent.putExtra("transDate", model.getDate());
                intent.putExtra("transStatus", model.getStatus());
                intent.putExtra("routeName", model.getRouteName());
                intent.putExtra("route", model.getRoute());
                intent.putExtra("route_id", model.getRouteId());
                cContext.startActivity(intent);
            });
        }else if (model.getStatus().equals("SC") || model.getStatus().equals("RR")|| model.getStatus().equals("SJ")) {
            holder.layout.setOnClickListener(view -> {

            });
        }else {
            holder.layout.setOnClickListener(view -> {
                Intent intent = new Intent(cContext, TransferOutReconfirmActivity.class);
                intent.putExtra("page", "headerPage");
                intent.putExtra("transferID", model.getTransferCode());
                intent.putExtra("transDate", model.getDate());
                intent.putExtra("transStatus", model.getStatus());
                intent.putExtra("route", model.getRoute());
                intent.putExtra("routeName", model.getRouteName());
                cContext.startActivity(intent);
            });
        }
        } catch (Exception ex) {
            ex.printStackTrace();

        }

    }

    @Override
    public int getItemCount() {

        return TransferInList.size();
    }

    public void updateList(ArrayList<VanTransferDataModel> list) {
        TransferInList = list;
        notifyDataSetChanged();


    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {

        TextView tvTransferCode, tvDate, tvTime, tvRoute;
        RelativeLayout layout;
        ImageView ivInitiated, ivConfirmed, ivReConfirmed, ivCompleted, ivRejected;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);
            layout = itemView.findViewById(R.id.layout);
            tvTransferCode = itemView.findViewById(R.id.tv_code);
            tvDate = itemView.findViewById(R.id.tv_date);
            tvTime = itemView.findViewById(R.id.tv_time);
            tvRoute = itemView.findViewById(R.id.tv_route);
            ivInitiated = itemView.findViewById(R.id.iv_Initiated_Header_adapter);
            ivConfirmed = itemView.findViewById(R.id.iv_Confirmed_Header_adapter);
            ivReConfirmed = itemView.findViewById(R.id.iv_ReConfirmed_Header_adapter);
            ivCompleted = itemView.findViewById(R.id.iv_Completed_Header_adapter);
            ivRejected = itemView.findViewById(R.id.iv_Rejected_Header_adapter);


        }
    }
}
