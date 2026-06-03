package com.product.sfa.inventory.coupons;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.GoodReturnHomeDynamic.DynamicArrayList;
import com.product.sfa.customer.customeroperation.salesjob.GoodReturnHomeDynamic.DynamicListener;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class CouponsAdapter extends RecyclerView.Adapter<CouponsAdapter.ViewHolderCoupon> {
    private List<DynamicArrayList> couponArrayLists;
    private Context context;
    DynamicListener listener;
    Animation fadeInAnimation;

    public CouponsAdapter(Context context, ArrayList<DynamicArrayList> couponArrayLists) {
        this.couponArrayLists = couponArrayLists;
        this.context = context;
        listener = (DynamicListener) context;
        fadeInAnimation = AnimationUtils.loadAnimation(context, R.anim.dim_and_restore);
    }
    @NotNull
    @Override
    public CouponsAdapter.ViewHolderCoupon onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_coupon_home, parent, false);
        return new ViewHolderCoupon(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull CouponsAdapter.ViewHolderCoupon holder, int position) {
        try {
            DynamicArrayList list = couponArrayLists.get(position);
            holder.tvName.setText(list.getFnName());
            holder.tvDesc.setText(list.getDesc());
            holder.iv_img.setImageDrawable(context.getResources().getDrawable(list.getImg()));
            holder.cvParent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    holder.cvParent.startAnimation(fadeInAnimation);

                    listener.OnClick(list.getId());
                }
            });
        }catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    @Override
    public int getItemCount() {
        return couponArrayLists.size();
    }

    public class ViewHolderCoupon extends RecyclerView.ViewHolder {
        ImageView iv_img;
        RelativeLayout cvParent;
        TextView tvName,tvDesc;
        public ViewHolderCoupon(@NonNull @NotNull View itemView) {
            super(itemView);
            iv_img = itemView.findViewById(R.id.iv_ar_collection);
            cvParent = itemView.findViewById(R.id.cv_adapter_parent);
            tvName = itemView.findViewById(R.id.tv_ar_collection);
            tvDesc = itemView.findViewById(R.id.tvDesc);
        }
    }
    public void updateList(ArrayList<DynamicArrayList> list) {
        couponArrayLists = list;
        notifyDataSetChanged();

    }
}
