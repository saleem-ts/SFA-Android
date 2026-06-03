package com.product.sfa.KPIs.coupon.SecurityDeposit;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;
import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class KPISecurityDepositAdapter extends RecyclerView.Adapter<KPISecurityDepositAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<SecurityDepositDataModel> deposit_list;
    Animation fadeInAnimation;

    public KPISecurityDepositAdapter(Context cContext, ArrayList<SecurityDepositDataModel> deposit_list) {
        this.cContext = cContext;
        this.deposit_list = deposit_list;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }
    @Override
    public KPISecurityDepositAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_kpi_security_deposit, parent, false);
        return new KPISecurityDepositAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(KPISecurityDepositAdapter.ViewHolder holder, int position) {
        try{
        final SecurityDepositDataModel model = deposit_list.get(position);

        holder.tvCouponCode.setText(model.getCouponCode());
        holder.tvCusCode.setText(model.getCusCode());
        holder.tvCusName.setText(model.getCusName());
        holder.tvDateTime.setText(model.getDateTime());
        holder.tvAmount.setText(model.getDepositAmount());
        } catch (Exception ex) {
            ex.printStackTrace();
            }
    }

    @Override
    public int getItemCount() {
        return deposit_list.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvCouponCode,tvCusCode,tvCusName,tvDateTime,tvAmount;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvCouponCode = itemView.findViewById(R.id.tv_coupon_code);
            tvCusCode = itemView.findViewById(R.id.tv_cus_code);
            tvCusName = itemView.findViewById(R.id.tv_customer_name);
            tvDateTime = itemView.findViewById(R.id.tv_date_time);
            tvAmount = itemView.findViewById(R.id.tv_amount);

        }

    }

    public void updateList(ArrayList<SecurityDepositDataModel> list) {
        deposit_list = list;
        notifyDataSetChanged();

    }
}
