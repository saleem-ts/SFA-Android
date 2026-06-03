package com.product.sfa.inventory.loadin;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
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

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsActivity;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsNewActivity;
import com.product.sfa.inventory.loadin.loadindetails.LoadInHomeIntentParcelable;

import java.util.ArrayList;

public class LoadInHomeNewAdapter extends RecyclerView.Adapter<LoadInHomeNewAdapter.ViewHolderCustomer> {
    private static int VIEW_TYPE;
    public static int getViewType() {
        return VIEW_TYPE;
    }
    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }
    private Context cContext;
    private ArrayList<LoadInHomeArrayList> transactionList;
    Animation fadeInAnimation;
    public LoadInHomeNewAdapter(Context cContext, ArrayList<LoadInHomeArrayList> transactionList) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);
    }
    @NonNull
    @Override
    public LoadInHomeNewAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_in_list_home_new_adapter, parent, false);
        return new LoadInHomeNewAdapter.ViewHolderCustomer(view);
    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public int getItemCount() {
        return transactionList.size();
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull LoadInHomeNewAdapter.ViewHolderCustomer holder, int position) {
        try {
            final LoadInHomeArrayList model = transactionList.get(position);
            holder.tvTransactionId.setText(model.getTransactionId());
            holder.tvDate.setText(cContext.getString(R.string.created_on) + model.getDate());
            holder.tvTime.setText(model.getTime());
            if (model.getStatus().equals("D")) {
                holder.tvApproval.setVisibility(View.VISIBLE);
                holder.tvPending.setVisibility(View.INVISIBLE);
                holder.tvCompleted.setVisibility(View.INVISIBLE);
            } else if (model.getStatus().equals("LD")) {
                holder.tvCompleted.setVisibility(View.VISIBLE);
                holder.tvPending.setVisibility(View.INVISIBLE);
                holder.tvApproval.setVisibility(View.INVISIBLE);
            } else {
                holder.tvPending.setVisibility(View.VISIBLE);
                holder.tvCompleted.setVisibility(View.INVISIBLE);
                holder.tvApproval.setVisibility(View.INVISIBLE);
            }
            if (model.getLoadStatusManualUpdateFlag().equals("Y")) {
                holder.rl_customer_detail.setBackgroundColor(Color.parseColor("#fff8e3"));
            } else {
                holder.rl_customer_detail.setBackgroundColor(Color.parseColor("#FFFFFF"));
            }
            holder.rl_customer_detail.setOnClickListener(view -> {
                try {
                    holder.rl_customer_detail.startAnimation(fadeInAnimation);
                    LoadInHomeIntentParcelable parcelable = new LoadInHomeIntentParcelable();
                    parcelable.setTransactionId(model.getTransactionId());
                    parcelable.setDate(model.getDate());
                    parcelable.setTime(model.getTime());
                    parcelable.setStatus(model.getStatus());
                    parcelable.setLih_ID(model.getLih_ID());
                    parcelable.setEmpID(model.getEmp_ID());
                    parcelable.setLoadStatusManualUpdateFlag(model.getLoadStatusManualUpdateFlag());
                    Intent intent = new Intent(cContext, LoadInDetailsNewActivity.class);
                    intent.putExtra("data", parcelable);
                    cContext.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvTransactionId;
        TextView tvDate;
        TextView tvTime,tvPending,tvApproval,tvCompleted;
        RelativeLayout rl_customer_detail;
        public ViewHolderCustomer(@org.checkerframework.checker.nullness.qual.NonNull View itemView) {
            super(itemView);
            try {
                tvTransactionId = itemView.findViewById(R.id.tv_transaction_id_laoadin_adapter);
                tvDate = itemView.findViewById(R.id.tv_date_loadin_adapter);
                tvTime = itemView.findViewById(R.id.tv_time_loadin_adapter);
                rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);
                tvPending = itemView.findViewById(R.id.tv_pending);
                tvCompleted = itemView.findViewById(R.id.tv_completed);
                tvApproval = itemView.findViewById(R.id.tv_approval);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    public void updateList(ArrayList<LoadInHomeArrayList> list) {
        transactionList = list;
        notifyDataSetChanged();
    }
}
