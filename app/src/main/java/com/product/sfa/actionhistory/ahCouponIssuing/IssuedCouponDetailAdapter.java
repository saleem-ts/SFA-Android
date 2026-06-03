package com.product.sfa.actionhistory.ahCouponIssuing;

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

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class IssuedCouponDetailAdapter extends RecyclerView.Adapter<IssuedCouponDetailAdapter.ViewHolder>{

    private Context cContext;
    private static final int REQUEST_CODE_COUPON_DETAIL = 1;
    private ArrayList<CouponIssuingDataModel> coupon_issue_list;
    Animation fadeInAnimation;

    public IssuedCouponDetailAdapter(Context cContext, ArrayList<CouponIssuingDataModel> coupon_issue_list) {
        this.cContext = cContext;
        this.coupon_issue_list = coupon_issue_list;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }

    @Override
    public IssuedCouponDetailAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_issued_coupon_detail, parent, false);
        return new IssuedCouponDetailAdapter.ViewHolder(view);    }

    @Override
    public void onBindViewHolder(IssuedCouponDetailAdapter.ViewHolder holder, int position) {
        try {
            final CouponIssuingDataModel model = coupon_issue_list.get(position);

            holder.tvCouponName.setText(model.getCouponName());
            holder.tvCouponPrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getPrice())) + "");
            holder.tvQuantity.setText(model.getQty());

            holder.rlParent.setOnClickListener(view -> {
                holder.rlParent.startAnimation(fadeInAnimation);
                Intent intent = new Intent(cContext, IssuedCouponBookDetailAHActivity.class);
                intent.putExtra("amount", model.getTotAmount());
                intent.putExtra("cih_Id", model.getCih_ID());
                intent.putExtra("cpm_code", model.getCpm_Code());
                intent.putExtra("CpmName", model.getCouponName());
                intent.putExtra("Qty", model.getQty());
//                intent.putExtra("Price", model.getPrice());
//                intent.putExtra("customer_id", model.getCus_ID());
                cContext.startActivity(intent);



            });
        }
        catch (Exception ex)
        {

        }
    }

    @Override
    public int getItemCount() {
        return coupon_issue_list.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvCouponPrice,tvCouponInHand,tvTotAmount,tvCouponName,tvQuantity;
        RelativeLayout rlParent;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvCouponPrice = itemView.findViewById(R.id.tv_coupon_price_adapter);
            tvQuantity = itemView.findViewById(R.id.tv_coupon_quantity);
            tvCouponInHand = itemView.findViewById(R.id.tv_coupon_in_hand);
            tvTotAmount=itemView.findViewById(R.id.tv_total_amount);
            rlParent = itemView.findViewById(R.id.rl_parent);
            tvCouponName=itemView.findViewById(R.id.tv_coupon_name);
        }

    }

    public void updateList(ArrayList<CouponIssuingDataModel> list) {
        coupon_issue_list = list;
        notifyDataSetChanged();

    }
}
