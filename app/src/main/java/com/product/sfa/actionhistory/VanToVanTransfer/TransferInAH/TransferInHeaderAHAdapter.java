package com.product.sfa.actionhistory.VanToVanTransfer.TransferInAH;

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

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class TransferInHeaderAHAdapter extends RecyclerView.Adapter<TransferInHeaderAHAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<VanTransferDataModel> TransferInList;
    Animation fadeInAnimation;

    public TransferInHeaderAHAdapter(Context cContext, ArrayList<VanTransferDataModel> TransferInList) {
        this.cContext = cContext;
        this.TransferInList = TransferInList;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);


    }

    @NonNull
    @Override
    public TransferInHeaderAHAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.van_transfer_adapter, parent, false);
        return new TransferInHeaderAHAdapter.ViewHolderItem(view);

    }

    @Override
    public void onBindViewHolder(@NonNull TransferInHeaderAHAdapter.ViewHolderItem holder, int position) {

        // final TransferOutDataModel model = TransferInList.get(position);
        final VanTransferDataModel model = TransferInList.get(position);
        holder.tvTransferCode.setText(model.getTransferCode());
        holder.tvDate.setText(model.getDate());
        //holder.tvTime.setText(model.getTransferCode());
        holder.tvRoute.setText(" "+cContext.getResources().getString(R.string.route_name)+" " +model.getRoute() + " ( " +  model.getRouteName() +" ) " );
         if(model.getStatus().equals("RM")){
            holder.ivInitiated.setVisibility(View.GONE);
            holder.ivConfirmed.setVisibility(View.GONE);
            holder.ivReConfirmed.setVisibility(View.GONE);
            holder.ivCompleted.setVisibility(View.VISIBLE);
            holder.ivRejected.setVisibility(View.GONE);
        }else if(model.getStatus().equals("RR") || model.getStatus().equals("SC") || model.getStatus().equals("SJ")){
            holder.ivInitiated.setVisibility(View.GONE);
            holder.ivConfirmed.setVisibility(View.GONE);
            holder.ivReConfirmed.setVisibility(View.GONE);
            holder.ivCompleted.setVisibility(View.GONE);
            holder.ivRejected.setVisibility(View.VISIBLE);
        }
        if (model.getStatus().equals("RM")){
            holder.layout.setOnClickListener(view -> {
                holder.layout.startAnimation(fadeInAnimation);

                Intent intent = new Intent(cContext, TransferInCompleteAHActivity.class);
                intent.putExtra("route",(model.getRoute()));
                intent.putExtra("TransferCode",String.valueOf(model.getTransferCode()));
                //intent.putExtra("HeadID",String.valueOf(model.getHeaderID()));
                intent.putExtra("Status",(model.getStatus()));
                intent.putExtra("date",(model.getDate()));
                intent.putExtra("routeName",(model.getRouteName()));

                cContext.startActivity(intent);
            });
        }
        else if (model.getStatus().equals("RR") || model.getStatus().equals("SC") || model.getStatus().equals("SJ")){
            holder.layout.setOnClickListener(null);
        }
       /* holder.tvTransferCode.setText(model.getRot_Name());
        holder.tvDate.setText(model.getRot_ID());
        holder.tvTime.setText(model.getRot_Code());*/
        //   holder.tvRoute.setText(model.getRoute());
    }

    @Override
    public int getItemCount() {

        return TransferInList.size();
    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {

        TextView tvTransferCode, tvDate, tvTime, tvRoute;
        RelativeLayout layout;
        ImageView ivInitiated , ivConfirmed ,ivReConfirmed ,ivCompleted , ivRejected;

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

    //public void updateList(ArrayList<TransferOutDataModel> list) {
    public void updateList(ArrayList<VanTransferDataModel> list) {
        TransferInList = list;
        notifyDataSetChanged();


    }
}
