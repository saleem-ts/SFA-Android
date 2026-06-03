package com.product.sfa.customer.customeroperation.customercoupon;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CouponIssuingListAdapter extends RecyclerView.Adapter<CouponIssuingListAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<CustomerCouponDatamodel> coupon_collection_list;

    public CouponIssuingListAdapter(Context cContext, ArrayList<CustomerCouponDatamodel> coupon_collection_list) {
        this.cContext = cContext;
        this.coupon_collection_list = coupon_collection_list;
    }
    @NotNull
    @Override
    public CouponIssuingListAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.coupon_issuinglist_adapter, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NotNull CouponIssuingListAdapter.@NonNull ViewHolder holder, int position) {
        final CustomerCouponDatamodel model = coupon_collection_list.get(position);
        try {
            holder.tvInvoice.setText(model.getHeaderId());
            holder.tvDate.setText(model.getCreated_date());
            holder.tvTime.setText(model.getCreated_time());
        }
        catch (Exception ex) {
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
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTime,tvInvoice, tvDate;



        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvInvoice = itemView.findViewById(R.id.tv_Coupon_no_job_home_adapter);
            tvDate = itemView.findViewById(R.id.tv_coupon_date_job_home_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_issuing_collection_home_adapter);



        }

    }

    public void updateList(ArrayList<CustomerCouponDatamodel> list) {
        coupon_collection_list = list;
        notifyDataSetChanged();

    }
}
