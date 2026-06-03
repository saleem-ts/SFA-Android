package com.product.sfa.customer.customeroperation.customercoupon;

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
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.BookLeafCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CustomerActiveCouponAdapter extends RecyclerView.Adapter<CustomerActiveCouponAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<StockDataModel> coupon_collection_list;
    Animation fadeInAnimation;
    com.product.sfa.customer.customeroperation.customercoupon.CouponListener listener;
    public CustomerActiveCouponAdapter(Context cContext, ArrayList<StockDataModel> coupon_collection_list) {
        this.cContext = cContext;
        this.listener = (CouponListener) cContext;
        this.coupon_collection_list = coupon_collection_list;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }

    @NotNull
    @Override
    public CustomerActiveCouponAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.coupon_active_adapter, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder( @NotNull CustomerActiveCouponAdapter.ViewHolder holder, int position) {
        BookLeafCustomerDetailsTableAdapter.init(cContext);
        final StockDataModel model = coupon_collection_list.get(position);
        try {

            holder.tvCouponName.setText(model.getItemName());
            holder.tvCouponCount.setText(model.getQuantity());
            ArrayList<CustomerCouponDatamodel> coupon_listtable = new ArrayList<>();
            //coupon_listtable.addAll(BookCustomerDetailsTableAdapter.getCouponBookDetailsBycust(couponid,customer_id));
            coupon_listtable.addAll(BookLeafCustomerDetailsTableAdapter.getCouponBookDetailsBycust(model.getItem_id(), model.getCus_id()));

//        holder.tvCouponLeafCount.setText(String.valueOf(Integer.parseInt(model.getLeaf_count())*
//                Integer.parseInt(model.getQuantity())));
            holder.tvCouponLeafCount.setText(String.valueOf(coupon_listtable.size()));
            holder.rl_customer_detail.setOnClickListener(view -> {
                holder.rl_customer_detail.startAnimation(fadeInAnimation);
                listener.click(model.getItem_id(), String.valueOf(position), model.getItemName(), model.getQuantity(), model.getCus_id(), model.getTrans_id(), model.getItemImg(), String.valueOf(coupon_listtable.size()));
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

        TextView tvCouponName;
        TextView tvCouponCount,tvCouponLeafCount;
        RelativeLayout rl_customer_detail;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvCouponName = itemView.findViewById(R.id.tv_coupon_name);
            tvCouponCount = itemView.findViewById(R.id.tv_coupon_count);
            tvCouponLeafCount = itemView.findViewById(R.id.tv_coupon_leaf_count);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);

        }

    }

    public void updateList(ArrayList<StockDataModel> list) {
        coupon_collection_list = list;
        notifyDataSetChanged();

    }
}
