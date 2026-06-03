package com.product.sfa.KPIs.coupon.CouponRedeem;

import android.content.Context;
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
import com.product.sfa.inventory.coupons.couponCollection.SerialNumberListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class KpiCouponRedeemAdapter extends RecyclerView.Adapter<KpiCouponRedeemAdapter.ViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private Context cContext;
    private ArrayList<CustomerCouponDatamodel> item_list;
    Animation fadeInAnimation;

    public KpiCouponRedeemAdapter(Context cContext, ArrayList<CustomerCouponDatamodel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }
    @NotNull
    @Override
    public KpiCouponRedeemAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_kpi_coupon_redeem, parent, false);
        return new KpiCouponRedeemAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NotNull KpiCouponRedeemAdapter.@NonNull ViewHolder holder, int position) {

        try{
        final CustomerCouponDatamodel model = item_list.get(position);

        holder.tvCouponName.setText( model.getCpm_Name());
        holder.tvLeafName.setText( model.getLeaf());
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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


    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvCouponName,tvLeafName;
        RelativeLayout rl_customer_detail;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvLeafName = itemView.findViewById(R.id.tv_leaf_name);
            tvCouponName = itemView.findViewById(R.id.tv_coupon_name);
            rl_customer_detail = itemView.findViewById(R.id.rl_good_stk_parent_adapter);
        }

    }
    public void updateList(ArrayList<CustomerCouponDatamodel> list) {
        item_list = list;
        notifyDataSetChanged();
    }
}
