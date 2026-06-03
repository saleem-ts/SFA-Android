package com.product.sfa.customer.customeroperation.customercoupon.returnbottleconfirm;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class ReturnEmptyBottlesConfirrrmDetailAdapter extends RecyclerView.Adapter<com.product.sfa.customer.customeroperation.customercoupon.returnbottleconfirm.ReturnEmptyBottlesConfirrrmDetailAdapter.ViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private Context cContext;
    private ArrayList<CustomerCouponDatamodel> coupon_collection_list;
    Animation fadeInAnimation;


    public ReturnEmptyBottlesConfirrrmDetailAdapter(Context cContext, ArrayList<CustomerCouponDatamodel> coupon_collection_list) {
        this.cContext = cContext;
        this.coupon_collection_list = coupon_collection_list;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }
    @NotNull
    @Override
    public com.product.sfa.customer.customeroperation.customercoupon.returnbottleconfirm.ReturnEmptyBottlesConfirrrmDetailAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_bottles_detail_adapter, parent, false);
        return new com.product.sfa.customer.customeroperation.customercoupon.returnbottleconfirm.ReturnEmptyBottlesConfirrrmDetailAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NotNull com.product.sfa.customer.customeroperation.customercoupon.returnbottleconfirm.ReturnEmptyBottlesConfirrrmDetailAdapter.ViewHolder holder, int position) {
        final CustomerCouponDatamodel model = coupon_collection_list.get(position);
        try {
        holder.tvCouponName.setText(model.getPrdCode());
        holder.tvCouponDesc.setText(model.getPrd_Name());
        holder.etRetQty.setText(model.getQty());
        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }


    }

    @Override
    public int getItemCount() {
        return coupon_collection_list.size();
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvCouponName, tvCouponDesc;
        TextView tvVanStock;
        TextView etRetQty;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvCouponName = itemView.findViewById(R.id.tv_coupon_name);
            tvCouponDesc = itemView.findViewById(R.id.tv_coupon_desc);
            tvVanStock = itemView.findViewById(R.id.tv_van_stk);
            etRetQty = itemView.findViewById(R.id.et_selected);


        }

    }

    public void updateList(ArrayList<CustomerCouponDatamodel> list) {
        coupon_collection_list = list;
        notifyDataSetChanged();

    }
}

