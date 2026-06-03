package com.product.sfa.customer.customeroperation.customercoupon;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.CouponIssuingDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Locale;

public class CouponIssuingAdapter extends RecyclerView.Adapter<CouponIssuingAdapter.ViewHolder> {
    private Context cContext;
    private static final int REQUEST_CODE_COUPON_DETAIL = 1;
    private ArrayList<CouponIssuingDataModel> coupon_issue_list;
    Animation fadeInAnimation;
    public CouponIssuingAdapter(Context cContext, ArrayList<CouponIssuingDataModel> coupon_issue_list) {
        this.cContext = cContext;
        this.coupon_issue_list = coupon_issue_list;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }


    @NotNull
    @Override
    public CouponIssuingAdapter.ViewHolder onCreateViewHolder( @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.coupon_issuing_adapter, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NotNull CouponIssuingAdapter.ViewHolder holder, int position) {

        try {
            final CouponIssuingDataModel model = coupon_issue_list.get(position);

            holder.tvCouponName.setText(model.getCouponName());
            holder.tvCouponPrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getPrice())) + "");

            holder.tvCouponInHand.setText(model.getQty());
            holder.etQuantity.setText(model.getEnteredQty());
            holder.tvTotAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getTotAmount())) + " ");

            // holder.tvTotAmount.setText("AED "+model.getTotAmount());
//        holder.etQuantity.setText(model.getQty());
//        holder.ivLoadInDone.setVisibility(View.VISIBLE);
            holder.rlParent.setOnClickListener(view -> {
                holder.rlParent.startAnimation(fadeInAnimation);
                Intent intent = new Intent(cContext, CouponIssuingDetailActivity.class);
                intent.putExtra("CpmID", model.getCpm_id());
                intent.putExtra("Index", String.valueOf(position));
                intent.putExtra("CpmName", model.getCouponName());
                intent.putExtra("CpmImage", model.getCpm_Image());
                intent.putExtra("Qty", model.getQty());
                intent.putExtra("Price", model.getPrice());
                intent.putExtra("customer_id", model.getCus_ID());
//            intent.putExtra("status", model.getStatus());
                ((Activity) cContext).startActivityForResult(intent, REQUEST_CODE_COUPON_DETAIL);
                //((Activity) cContext).startActivityForResult(intent, REQUEST_CODE_COUPON_DETAIL);


                // cContext.startActivity(intent);
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public int getItemCount()
    {
        return coupon_issue_list.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvCouponPrice,tvCouponInHand,tvTotAmount,tvCouponName;
        EditText etQuantity;
        RelativeLayout rlParent;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvCouponPrice = itemView.findViewById(R.id.tv_coupon_price_adapter);
            etQuantity = itemView.findViewById(R.id.et_coupon_quantity);
            tvCouponInHand = itemView.findViewById(R.id.tv_coupon_in_hand);
            tvTotAmount=itemView.findViewById(R.id.tv_total_amount);
            rlParent = itemView.findViewById(R.id.rl_parent);
            tvCouponName=itemView.findViewById(R.id.tv_coupon_name);
        }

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

    public void updateList(ArrayList<CouponIssuingDataModel> list) {
        coupon_issue_list = list;
        notifyDataSetChanged();

    }
}
