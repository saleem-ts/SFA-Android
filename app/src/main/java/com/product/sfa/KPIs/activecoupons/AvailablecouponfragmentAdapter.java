package com.product.sfa.KPIs.activecoupons;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerActiveCouponDetailsActivity;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.customer.customeroperation.salesjob.GoodReturnHomeDynamic.DynamicListener;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.utils.sqlite.adapter.BookLeafCustomerDetailsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class AvailablecouponfragmentAdapter extends RecyclerView.Adapter<AvailablecouponfragmentAdapter.ViewHolderCoupon> {

    private List<CouponCollectionDataModel> activecouponarraylist;
    private Context context;
    DynamicListener listener;
    Animation fadeInAnimation;
    String customer_id;

    public AvailablecouponfragmentAdapter(Context context, ArrayList<CouponCollectionDataModel> couponArrayLists, String customer_id) {
        this.activecouponarraylist = couponArrayLists;
        this.context = context;
        this.customer_id=customer_id;
        fadeInAnimation = AnimationUtils.loadAnimation(context, R.anim.dim_and_restore);
    }

    @NonNull
    @NotNull
    @Override
    public AvailablecouponfragmentAdapter.ViewHolderCoupon onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_customercoupon_home, parent, false);
        return new ViewHolderCoupon(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull AvailablecouponfragmentAdapter.ViewHolderCoupon holder, int position) {
        BookLeafCustomerDetailsTableAdapter.init(context);
        final CouponCollectionDataModel model = activecouponarraylist.get(position);

        holder.tvcoupon.setText( model.getCpm_Name());
        holder.tvbook.setText(model.getQty());
        holder.tvleaf.setText(model.getLeaf_count());


    }

    @Override
    public int getItemCount() {
        return activecouponarraylist.size();
    }
    public class ViewHolderCoupon extends RecyclerView.ViewHolder {

        TextView tvcoupon,tvbook,tvleaf;

        public ViewHolderCoupon(@NonNull @NotNull View itemView) {
            super(itemView);
            tvcoupon=itemView.findViewById(R.id.tv_coupon);
            tvbook=itemView.findViewById(R.id.tv_book);
            tvleaf=itemView.findViewById(R.id.tv_leaf);


        }
    }
    public void updateList(ArrayList<CouponCollectionDataModel> list) {
        activecouponarraylist = list;
        notifyDataSetChanged();

    }
}
