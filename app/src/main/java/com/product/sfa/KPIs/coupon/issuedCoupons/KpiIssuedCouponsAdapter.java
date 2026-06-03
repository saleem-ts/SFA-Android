package com.product.sfa.KPIs.coupon.issuedCoupons;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class KpiIssuedCouponsAdapter extends RecyclerView.Adapter<KpiIssuedCouponsAdapter.ViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private Context cContext;
    private ArrayList<CouponSalesDataModel> coupon_list;
    Animation fadeInAnimation;

    public KpiIssuedCouponsAdapter(Context cContext, ArrayList<CouponSalesDataModel> coupon_list) {
        this.cContext = cContext;
        this.coupon_list = coupon_list;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }

    @NotNull
    @Override
    public KpiIssuedCouponsAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_kpi_coupon_sales, parent, false);
        return new KpiIssuedCouponsAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NotNull KpiIssuedCouponsAdapter.@NonNull ViewHolder holder, int position) {
        try{
        final CouponSalesDataModel model = coupon_list.get(position);

        holder.tvCouponName.setText(model.getCouponName());
        holder.tvTotCollectedCount.setText(model.getTotalCollected());
        holder.tvSoldCount.setText(model.getSold());
        holder.tvNotSoldCount.setText(model.getNotSold());
        holder.tvReturnedCount.setText(model.getReturned());

        holder.cvTotalCollected.setOnClickListener(view -> {
            holder.cvTotalCollected.startAnimation(fadeInAnimation);
            Intent intent = new Intent(cContext, KpiIssuedCouponsDetailActivity.class);
            intent.putExtra("flag","total");
            intent.putExtra("couponId", model.getCpmID());
            cContext.startActivity(intent);
        });

        holder.cvSold.setOnClickListener(view -> {
            holder.cvSold.startAnimation(fadeInAnimation);
            Intent intent = new Intent(cContext, KpiIssuedCouponsDetailActivity.class);
            intent.putExtra("flag","sold");
            intent.putExtra("couponId", model.getCpmID());
            cContext.startActivity(intent);
        });
        holder.cvNotSold.setOnClickListener(view -> {
            holder.cvNotSold.startAnimation(fadeInAnimation);
            Intent intent = new Intent(cContext, KpiIssuedCouponsDetailActivity.class);
            intent.putExtra("flag","notsold");
            intent.putExtra("couponId", model.getCpmID());
            cContext.startActivity(intent);
        });
        holder.cvReturned.setOnClickListener(view -> {
            holder.cvReturned.startAnimation(fadeInAnimation);
            Intent intent = new Intent(cContext, KpiIssuedCouponsDetailActivity.class);
            intent.putExtra("flag","returned");
            intent.putExtra("couponId", model.getCpmID());
            cContext.startActivity(intent);
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public int getItemCount() {
        return coupon_list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvTotCollectedCount,tvSoldCount,tvNotSoldCount,tvReturnedCount,tvCouponName;
        RelativeLayout rlParent;
        CardView cvTotalCollected,cvSold,cvNotSold,cvReturned;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTotCollectedCount = itemView.findViewById(R.id.tv_tot_collected_coupon_count);
            tvSoldCount = itemView.findViewById(R.id.tv_sold_coupon_count);
            tvNotSoldCount = itemView.findViewById(R.id.tv_not_sold_coupon_count);
            tvReturnedCount = itemView.findViewById(R.id.tv_returned_coupon_count);
            tvCouponName = itemView.findViewById(R.id.tv_coupon_name);
            rlParent = itemView.findViewById(R.id.rl_parent);
            cvTotalCollected = itemView.findViewById(R.id.cv_tot_collected);
            cvSold = itemView.findViewById(R.id.cv_sold_coupon);
            cvNotSold = itemView.findViewById(R.id.cv_not_sold_coupon);
            cvReturned = itemView.findViewById(R.id.cv_returned_coupon);
        }

    }

    public void updateList(ArrayList<CouponSalesDataModel> list) {
        coupon_list = list;
        notifyDataSetChanged();

    }
}
