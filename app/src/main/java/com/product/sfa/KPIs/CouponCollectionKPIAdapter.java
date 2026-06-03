package com.product.sfa.KPIs;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.CouponCollection.CouponCollectionDetailKPIActivity;
import com.product.sfa.KPIs.coupon.issuedCoupons.CouponSalesDataModel;
import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CouponCollectionKPIAdapter extends RecyclerView.Adapter<CouponCollectionKPIAdapter.MyViewHolder> {

    private ArrayList<CouponSalesDataModel> itemListArrayLists;
    private Context context;

    Animation fadeInAnimation;

    public CouponCollectionKPIAdapter(Context context, ArrayList<CouponSalesDataModel> itemListArrayLists) {
        this.itemListArrayLists = itemListArrayLists;
        this.context = context;


    }

    @Override
    public CouponCollectionKPIAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.coupon_collection_kpi_adapter, parent, false);
        return new CouponCollectionKPIAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        final CouponSalesDataModel model = itemListArrayLists.get(position);
        holder.tvTransactionId.setText(model.getTransID());
        holder.tvDate.setText(model.getDate());
//        holder.tvTime.setText(model.getTime());
        if (model.getStatus().equals("C")) {
            holder.view3.setVisibility(View.VISIBLE);
            holder.view5.setVisibility(View.GONE);
        } else {
            holder.view5.setVisibility(View.VISIBLE);
            holder.view3.setVisibility(View.GONE);
        }
        holder.rl_customer_detail.setOnClickListener(view -> {
//            holder.rl_customer_detail.startAnimation(fadeInAnimation);

            Intent intent = new Intent(context, CouponCollectionDetailKPIActivity.class);
            intent.putExtra("transid",model.getTransID());
            intent.putExtra("date",model.getDate());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount()
    {
        return itemListArrayLists.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView tvTransactionId;
        TextView tvDate;
        TextView tvTime,tvStatus;
        RelativeLayout rl_customer_detail;
        ImageView ivComplete,ivPending,ivMenu;
        View view3,view5;

        public MyViewHolder(View itemView) {

            super(itemView);
            tvTransactionId = itemView.findViewById(R.id.tv_transaction_id_loadin_home_history_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_loadin_home_history_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_loadin_home_history_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_loadin_home_history_adapter);
            tvStatus = itemView.findViewById(R.id.tv_status_loadin_home_history_adapter);
            view3 = itemView.findViewById(R.id.view3);
            view5 = itemView.findViewById(R.id.view5);
        }
    }
}
