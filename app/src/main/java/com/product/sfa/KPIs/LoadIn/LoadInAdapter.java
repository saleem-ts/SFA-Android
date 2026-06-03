package com.product.sfa.KPIs.LoadIn;

import androidx.recyclerview.widget.RecyclerView;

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

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.LoadInHomeArrayList;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsActivity;
import com.product.sfa.inventory.loadin.loadindetails.LoadInHomeIntentParcelable;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadInAdapter extends RecyclerView.Adapter<LoadInAdapter.MyViewHolder> {

    private ArrayList<LoadInHomeArrayList> itemListArrayLists;
    private Context context;

    Animation fadeInAnimation;

    public LoadInAdapter(Context context, ArrayList<LoadInHomeArrayList> itemListArrayLists) {
        this.itemListArrayLists = itemListArrayLists;
        this.context = context;
        fadeInAnimation = AnimationUtils.loadAnimation(context, R.anim.dim_and_restore);


    }

    @Override
    public LoadInAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_in_home_action_kpi_adapter, parent, false);
        return new LoadInAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(LoadInAdapter.@NonNull MyViewHolder holder, int position) {
        final LoadInHomeArrayList model = itemListArrayLists.get(position);
        holder.tvTransactionId.setText(model.getTransactionId());
        holder.tvDate.setText(model.getDate());
        holder.tvTime.setText(model.getTime());

        if(model.getStatus().equals("Load In Completed")){
          holder.tvStatus.setText(context.getResources().getString(R.string.completed));
          holder.tvStatus.setTextColor(context.getResources().getColor(R.color.green_one));
        }else if(model.getStatus().equals("Load In Pending")){
            holder.tvStatus.setText(context.getResources().getString(R.string.approval_pending));
            holder.tvStatus.setTextColor(context.getResources().getColor(R.color.planned));
        }else if(model.getStatus().equals("Load In Not Processed")){
            holder.tvStatus.setText(context.getResources().getString(R.string.Not_Processed));
            holder.tvStatus.setTextColor(context.getResources().getColor(R.color.unplanned));
        }else if(model.getStatus().equals("Rejected")){
            holder.tvStatus.setText(context.getResources().getString(R.string.Rejected));
            holder.tvStatus.setTextColor(context.getResources().getColor(R.color.red_three));
        }
        holder.rl_customer_detail.setOnClickListener(view -> {
            holder.rl_customer_detail.startAnimation(fadeInAnimation);

           // Intent intent = new Intent(context, LoadInDetailKpiActivity.class);
//
//            intent.putExtra("lih_id",String.valueOf(model.getLih_ID()));
//            intent.putExtra("transaction_id",String.valueOf(model.getTransactionId()));
//            intent.putExtra("date",String.valueOf(model.getDate()));
//            intent.putExtra("time",String.valueOf(model.getTime()));
//            context.startActivity(intent);



            LoadInHomeIntentParcelable parcelable = new LoadInHomeIntentParcelable();
            parcelable.setTransactionId(model.getTransactionId());
            parcelable.setDate(model.getDate());
            parcelable.setTime(model.getTime());
            parcelable.setStatus(model.getStatusNew());
            parcelable.setLih_ID(model.getLih_ID());
            parcelable.setEmpID(model.getEmp_ID());
            parcelable.setLoadStatusManualUpdateFlag(model.getLoadStatusManualUpdateFlag());

            Intent intent = new Intent(context, LoadInDetailsActivity.class);
            intent.putExtra("data", parcelable);
            context.startActivity(intent);
        });

    }



    @Override
    public int getItemCount() {
        return itemListArrayLists.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvTransactionId;
        TextView tvDate;
        TextView tvTime,tvStatus;
        RelativeLayout rl_customer_detail;
        ImageView ivComplete,ivPending,ivMenu;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTransactionId = itemView.findViewById(R.id.tv_transaction_id_loadin_home_history_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_loadin_home_history_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_loadin_home_history_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_loadin_home_history_adapter);
            tvStatus = itemView.findViewById(R.id.tv_status_loadin_home_history_adapter);

        }
    }
    public void updateList(ArrayList<LoadInHomeArrayList> list) {
        itemListArrayLists = list;
        notifyDataSetChanged();

    }


}
