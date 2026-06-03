package com.product.sfa.KPIs.SpecialPricing;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.KPIs.SpecialPricing.SpecialPricingDetail.KPISpPricingDetailActivity;
import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class KPISpecialPricingAdapter extends RecyclerView.Adapter<KPISpecialPricingAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<KPISpecialPricingDataModel> spList;
    Animation fadeInAnimation;

    public KPISpecialPricingAdapter(Context cContext, ArrayList<KPISpecialPricingDataModel> spList) {
        this.cContext = cContext;
        this.spList = spList;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);
    }
    @Override
    public KPISpecialPricingAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.k_p_i_special_pricing_adapter, parent, false);

        return new KPISpecialPricingAdapter.ViewHolderCustomer(view);

    }
    @Override
    public void onBindViewHolder(KPISpecialPricingAdapter.@NonNull ViewHolderCustomer holder, int position) {
        final KPISpecialPricingDataModel model= spList.get(position);
        holder.tvSpclPricingName.setText(model.getSpName());
        holder.tvPricingCode.setText(model.getSpCode());
//        holder.rl_parent.setOnClickListener(view -> {
//            Intent intent = new Intent(cContext, SpecialPricingCustomerListActivity.class);
//            intent.putExtra("specialpricing",model.getSpecialPricing());
//            intent.putExtra("fromDate",model.getFromDate());
//            intent.putExtra("toDate",model.getToDate());
//            intent.putExtra("pricingcode",model.getPricingCode());
//            intent.putExtra("prh_id",model.getPrh_ID());
//
//            cContext.startActivity(intent);
//        });
        holder.rlDetails.setOnClickListener(view -> {
            holder.rlDetails.startAnimation(fadeInAnimation);
            Intent intent = new Intent(cContext, KPISpPricingDetailActivity.class);
            intent.putExtra("specialpricing",model.getSpName());
            intent.putExtra("pricingcode",model.getSpCode());
            intent.putExtra("prh_id",model.getPrh_id());
            cContext.startActivity(intent);
        });
    }
    public int getItemCount()
    {
        return spList.size();
    }
    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvSpclPricingName,tvPricingCode;
        RelativeLayout rl_parent,rlDetails;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvSpclPricingName = itemView.findViewById(R.id.tv_special_pricing);
            tvPricingCode = itemView.findViewById(R.id.tv_special_pricing_code);
            rl_parent = itemView.findViewById(R.id.rl_parent);
            rlDetails = itemView.findViewById(R.id.rlDetails);

        }
    }
    public void updateList(ArrayList<KPISpecialPricingDataModel> list) {
        spList = list;
        notifyDataSetChanged();

    }
}