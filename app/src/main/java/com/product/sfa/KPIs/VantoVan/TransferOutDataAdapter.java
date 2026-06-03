package com.product.sfa.KPIs.VantoVan;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;


public class TransferOutDataAdapter extends RecyclerView.Adapter<TransferOutDataAdapter.ViewHolderItem>{
    private Context cContext;
    private ArrayList<VanTransferDataModel> TransferInList;
    Animation fadeInAnimation;


    public TransferOutDataAdapter(Context cContext, ArrayList<VanTransferDataModel> TransferInList) {
        this.cContext = cContext;
        this.TransferInList = TransferInList;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);

    }

    @NonNull
    @NotNull
    @Override
    public TransferOutDataAdapter.ViewHolderItem onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.van_transfer_adapter, parent, false);
        return new TransferOutDataAdapter.ViewHolderItem(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull TransferOutDataAdapter.ViewHolderItem holder, int position) {
        final VanTransferDataModel model = TransferInList.get(position);
        holder.tvTransferCode.setText(model.getHeaderId());
        holder.tvDate.setText(model.getDate());
        holder.tvRoute.setText(cContext.getResources().getString(R.string.Route) + model.getRoute() + " ( " + model.getRouteName() + " ) ");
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
        }else{
            holder.ivInitiated.setVisibility(View.GONE);
            holder.ivConfirmed.setVisibility(View.GONE);
            holder.ivReConfirmed.setVisibility(View.GONE);
            holder.ivCompleted.setVisibility(View.GONE);
            holder.ivRejected.setVisibility(View.GONE);
        }
        {
            holder.layout.setOnClickListener(view -> {
                holder.layout.startAnimation(fadeInAnimation);

                Intent intent = new Intent(cContext, TransferOutReconfirmActivity.class);
                intent.putExtra("page", "headerPage");
                intent.putExtra("transferID", model.getId());
//                intent.putExtra("transDate", model.getDate());
                intent.putExtra("transStatus", model.getStatus());
                intent.putExtra("routeName", model.getRouteName());
                cContext.startActivity(intent);
            });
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
