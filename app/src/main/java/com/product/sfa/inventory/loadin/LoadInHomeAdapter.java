package com.product.sfa.inventory.loadin;
import androidx.recyclerview.widget.RecyclerView;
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
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsActivity;
import com.product.sfa.inventory.loadin.loadindetails.LoadInHomeIntentParcelable;
import org.checkerframework.checker.nullness.qual.NonNull;
import java.util.ArrayList;
public class LoadInHomeAdapter extends RecyclerView.Adapter<LoadInHomeAdapter.ViewHolderCustomer> {
    private static final String TAG = "RecyclerViewAdapter";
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
    public LoadInHomeAdapter(Context cContext, ArrayList<LoadInHomeArrayList> transactionList) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);
    }
    @Override
    public LoadInHomeAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_in_home_adapter, parent, false);
        return new ViewHolderCustomer(view);
    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(LoadInHomeAdapter.@NonNull ViewHolderCustomer holder, int position) {
        try {
            final LoadInHomeArrayList model = transactionList.get(position);
            holder.tvTransactionId.setText(model.getTransactionId());
            holder.tvDate.setText(cContext.getString(R.string.created_on) + model.getDate());
            holder.tvTime.setText(model.getTime());
            if (model.getStatus().equals("D")) {
                holder.ivApprovalNeeded.setVisibility(View.VISIBLE);
                holder.ivLoadInDone.setVisibility(View.GONE);
            } else if (model.getStatus().equals("LD")) {
                holder.ivApprovalNeeded.setVisibility(View.GONE);
                holder.ivLoadInDone.setVisibility(View.VISIBLE);
            } else {
                holder.ivApprovalNeeded.setVisibility(View.GONE);
                holder.ivLoadInDone.setVisibility(View.GONE);
            }
            if (model.getLoadStatusManualUpdateFlag().equals("Y")) {
                //Modified by hrishi on 05April2024
                holder.rl_customer_detail.setBackgroundColor(Color.parseColor("#fff8e3"));
                //holder.ivApprovalNeeded.setVisibility(View.GONE);
                //holder.ivLoadInDone.setVisibility(View.VISIBLE);
            } else {
                holder.rl_customer_detail.setBackgroundColor(Color.parseColor("#FFFFFF"));
            }
            holder.rl_customer_detail.setOnClickListener(view -> {
                try {
                    holder.rl_customer_detail.startAnimation(fadeInAnimation);
                    //Intent intent = new Intent(cContext, LoadInDetailsActivity.class);
                    //cContext.startActivity(intent);
                    LoadInHomeIntentParcelable parcelable = new LoadInHomeIntentParcelable();
                    parcelable.setTransactionId(model.getTransactionId());
                    parcelable.setDate(model.getDate());
                    parcelable.setTime(model.getTime());
                    parcelable.setStatus(model.getStatus());
                    parcelable.setLih_ID(model.getLih_ID());
                    parcelable.setEmpID(model.getEmp_ID());
                    parcelable.setLoadStatusManualUpdateFlag(model.getLoadStatusManualUpdateFlag());
                    Intent intent = new Intent(cContext, LoadInDetailsActivity.class);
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
    @Override
    public int getItemCount() {
        return transactionList.size();
    }
    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvTransactionId;
        TextView tvDate;
        TextView tvTime;
        ImageView ivApprovalNeeded, ivLoadInDone;
        RelativeLayout rl_customer_detail;
        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            try {
                tvTransactionId = itemView.findViewById(R.id.tv_transaction_id_laoadin_adapter);
                tvDate = itemView.findViewById(R.id.tv_date_loadin_adapter);
                tvTime = itemView.findViewById(R.id.tv_time_loadin_adapter);
                rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);
                ivApprovalNeeded = itemView.findViewById(R.id.iv_approve_loadin_adapter);
                ivLoadInDone = itemView.findViewById(R.id.iv_done_loadin_adapter);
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