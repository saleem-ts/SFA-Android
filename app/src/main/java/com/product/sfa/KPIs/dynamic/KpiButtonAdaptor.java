package com.product.sfa.KPIs.dynamic;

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
import com.product.sfa.customer.customeroperation.Dynamic.DynamicListener;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.List;


public class KpiButtonAdaptor extends RecyclerView.Adapter<KpiButtonAdaptor.MyViewHolder> {

    private List<ButtonArrayList> dynamicArrayLists;
    private Context context;
    DynamicListener listener;
    Animation fadeInAnimation;

    public KpiButtonAdaptor(Context context, List<ButtonArrayList> dynamicArrayLists) {
        this.dynamicArrayLists = dynamicArrayLists;
        this.context = context;
        listener = (DynamicListener) context;
        fadeInAnimation = AnimationUtils.loadAnimation(context, R.anim.dim_and_restore);
    }
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adaptor_dynamic_kpi, parent, false);
//        viewHeight = ((parent.getMeasuredHeight() / 3) - 20);
//        viewWidth = (parent.getMeasuredWidth() / 3);
        //  viewHeight =  viewWidth;

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
//        holder.cvParent.setMinimumWidth(viewWidth);
//        holder.cvParent.setMinimumHeight(viewHeight);
        ButtonArrayList list = dynamicArrayLists.get(position);
        holder.tvName.setText(list.getFnName());
        holder.iv_img.setImageDrawable(context.getResources().getDrawable(list.getImg()));

        if (!list.isEnable) {
            holder.cvParent.setEnabled(false);
            holder.cvParent.setAlpha(0.5f);
        } else {
            holder.cvParent.setEnabled(true);
            holder.cvParent.setAlpha(1f);
        }

        holder.cvParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                holder.cvParent.startAnimation(fadeInAnimation);
                listener.OnClick(list.getId());
            }
        });

//        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
//        if (layoutParams instanceof GridLayoutManager.LayoutParams) {
//            GridLayoutManager.LayoutParams params = (GridLayoutManager.LayoutParams) layoutParams;
//
//            // Calculate the desired height and width here
//            int totalWidth = holder.itemView.getWidth();
//            int spanCount = 1; // Assuming you have 4 columns
//            int width = totalWidth / spanCount - 30;
//            int height = 10;// Calculate the desired height based on your requirements
//
//                    params.width = width;
//            params.height = height;
//            holder.itemView.setLayoutParams(params);
//        }

    }

    @Override
    public int getItemCount() {
        return dynamicArrayLists.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView iv_img;
        RelativeLayout cvParent;
        ImageView ivDoneImg;
        TextView tvName;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            iv_img = itemView.findViewById(R.id.iv_card_1);
            cvParent = itemView.findViewById(R.id.cvParent);
            tvName = itemView.findViewById(R.id.tv_card_1);
//            ivDoneImg = itemView.findViewById(R.id.iv_ar_collection_checked);


        }
    }

    public void updateList(ArrayList<ButtonArrayList> list) {
        dynamicArrayLists = list;
        notifyDataSetChanged();

    }
}
