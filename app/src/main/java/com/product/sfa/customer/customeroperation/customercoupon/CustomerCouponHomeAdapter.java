package com.product.sfa.customer.customeroperation.customercoupon;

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
import com.product.sfa.customer.customeroperation.salesjob.GoodReturnHomeDynamic.DynamicListener;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.BookLeafCustomerDetailsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class CustomerCouponHomeAdapter extends RecyclerView.Adapter<CustomerCouponHomeAdapter.ViewHolderCoupon> {

    private List<CouponCollectionDataModel> activecouponarraylist;
    private Context context;
    DynamicListener listener;
    Animation fadeInAnimation;
    String customer_id;

    public CustomerCouponHomeAdapter(Context context, ArrayList<CouponCollectionDataModel> couponArrayLists,String customer_id) {
        this.activecouponarraylist = couponArrayLists;
        this.context = context;
        this.customer_id=customer_id;
        fadeInAnimation = AnimationUtils.loadAnimation(context, R.anim.dim_and_restore);
        BookLeafCustomerDetailsTableAdapter.init(context);
    }

    @NonNull
    @NotNull
    @Override
    public CustomerCouponHomeAdapter.ViewHolderCoupon onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_customercoupon_home, parent, false);
        return new ViewHolderCoupon(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull CustomerCouponHomeAdapter.ViewHolderCoupon holder, int position) {
        BookLeafCustomerDetailsTableAdapter.init(context);
        final CouponCollectionDataModel model = activecouponarraylist.get(position);
        try {
            holder.tvcoupon.setText(model.getCpm_Name());
            holder.tvbook.setText(model.getQty());
            ArrayList<CustomerCouponDatamodel> coupon_listtable = new ArrayList<>();
            //coupon_listtable.addAll(BookCustomerDetailsTableAdapter.getCouponBookDetailsBycust(couponid,customer_id));
            coupon_listtable.addAll(BookLeafCustomerDetailsTableAdapter.getCouponBookDetailsBycust(model.getCpb_Cpm_ID(), model.getCus_ID()));

            //holder.tvleaf.setText(String.valueOf(Integer.parseInt(model.getQty())*Integer.parseInt(model.getCount())));
            holder.tvleaf.setText(String.valueOf(coupon_listtable.size()));
            holder.tvcoupon.setOnClickListener(view -> {
                holder.tvcoupon.startAnimation(fadeInAnimation);
                Intent intent = new Intent(context, CustomerActiveCouponDetailsActivity.class);
                intent.putExtra("CpmId", model.getCpb_Cpm_ID());
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("couponname", model.getCpm_Name());
                intent.putExtra("CpmImg", model.getCpm_Image());
                context.startActivity(intent);

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(context.getResources().getString(R.string.alert), fullMessage, context.getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public int getItemCount() {
        return activecouponarraylist.size();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(context)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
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
