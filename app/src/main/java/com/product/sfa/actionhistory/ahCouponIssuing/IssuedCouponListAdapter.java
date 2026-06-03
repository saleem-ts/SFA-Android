package com.product.sfa.actionhistory.ahCouponIssuing;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.merchandisingothers.itemexpiry.expiryitemdetail.ExpiryAlertItemDetailActivity;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class IssuedCouponListAdapter extends RecyclerView.Adapter<IssuedCouponListAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<CustomerCouponDatamodel> coupon_collection_list;
    Animation fadeInAnimation;

    public IssuedCouponListAdapter(Context cContext, ArrayList<CustomerCouponDatamodel> coupon_collection_list) {
        this.cContext = cContext;
        this.coupon_collection_list = coupon_collection_list;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);

    }
    @Override
    public IssuedCouponListAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_issued_coupon_list, parent, false);
        return new IssuedCouponListAdapter.ViewHolder(view);    }

    @Override
    public void onBindViewHolder(IssuedCouponListAdapter.ViewHolder holder, int position) {
        final CustomerCouponDatamodel model = coupon_collection_list.get(position);
        holder.tvInvoice.setText(model.getRetTransNumber());
        holder.tvDate.setText(model.getDate());
        holder.tvTime.setText(model.getTime());

        holder.rlParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.rlParent.startAnimation(fadeInAnimation);

                Intent intent = new Intent(cContext, IssuedCouponDetailActivityAH.class);
                intent.putExtra("transactionId",model.getTransactionId());
                intent.putExtra("transactionCode",model.getRetTransNumber());
                intent.putExtra("cusId",model.getCusId());
//                intent.putExtra("batchCount",model.getBatchCount());
//                intent.putExtra("itemCount",model.getItemCount());
//                intent.putExtra("days",days);
//                intent.putExtra("customerId",customerId);

                cContext.startActivity(intent);

            }
        });
    }

    @Override
    public int getItemCount() {
        return coupon_collection_list.size();    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTime,tvInvoice, tvDate;
        RelativeLayout rlParent;



        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvInvoice = itemView.findViewById(R.id.tv_Coupon_no_job_home_adapter);
            tvDate = itemView.findViewById(R.id.tv_coupon_date_job_home_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_issuing_collection_home_adapter);
            rlParent = itemView.findViewById(R.id.rl_coupon_parent_adapter);
        }

    }

    public void updateList(ArrayList<CustomerCouponDatamodel> list) {
        coupon_collection_list = list;
        notifyDataSetChanged();

    }
}
