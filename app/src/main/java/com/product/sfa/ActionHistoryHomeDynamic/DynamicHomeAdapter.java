package com.product.sfa.ActionHistoryHomeDynamic;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import com.product.sfa.R;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.List;

public class DynamicHomeAdapter extends RecyclerView.Adapter<DynamicHomeAdapter.MyViewHolder> {

    private List<DynamicArrayList> dynamicArrayLists;
    private Context context;
    private String fromPage;
    ActionHistoryDynamicListener listener;
    int viewHeight, viewWidth;
    Animation fadeInAnimation;

    public DynamicHomeAdapter(Context context, List<DynamicArrayList> dynamicArrayLists) {
        this.dynamicArrayLists = dynamicArrayLists;
        this.context = context;
        listener = (ActionHistoryDynamicListener) context;
        fadeInAnimation= AnimationUtils.loadAnimation(context,R.anim.dim_and_restore);
    }

    @Override
    public DynamicHomeAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_dynamic_home_adapter, parent, false);
//        viewHeight = ((parent.getMeasuredHeight() / 3) - 20);
//        viewWidth = (parent.getMeasuredWidth() / 3);
        //  viewHeight =  viewWidth;

        return new DynamicHomeAdapter.MyViewHolder(view);
    }



    @Override
    public void onBindViewHolder(DynamicHomeAdapter.@NonNull MyViewHolder holder, int position) {
//        holder.cvParent.setMinimumWidth(viewWidth);
//        holder.cvParent.setMinimumHeight(viewHeight);
        DynamicArrayList list = dynamicArrayLists.get(position);
        holder.tvName.setText(list.getFnName());
        holder.iv_img.setImageDrawable(context.getResources().getDrawable(list.getImg()));

        if (!list.isEnable()) {
            holder.cvParent.setEnabled(false);
            holder.cvParent.setAlpha(0.5f);
        } else {
            holder.cvParent.setEnabled(true);
            holder.cvParent.setAlpha(1f);
        }

//        if (list.isDone()) {
//            holder.ivDoneImg.setVisibility(View.VISIBLE);
//        } else {
//            holder.ivDoneImg.setVisibility(View.GONE);
//        }
        holder.cvParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.cvParent.startAnimation(fadeInAnimation);
                listener.OnClick(list.getId());
//                listener.OnClickCustomer(list.getId());
//                listener.OnClickMerchandiser(list.getId());

            }
        });

//        CaptureImageMerchandisingArrayList captureImageMerchandisingArrayList = captureImageMerchandisingArrayListList.get(position);
//        holder.iv_imageGallery.setImageBitmap(captureImageMerchandisingArrayList.getImage());
//        if (fromPage.equals("customerOperation")) {
//            holder.cvParent.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    if (position == captureImageMerchandisingArrayListList.size() - 1) {
//                        listener.captureImage();
//                    } else {
//                        listener.showImage(position);
//                    }
//                }
//            });
//            if (position == captureImageMerchandisingArrayListList.size() - 1) {
//                holder.ivDelete.setVisibility(View.GONE);
//            }else{
//                holder.ivDelete.setVisibility(View.VISIBLE);
//            }
//        } else {
//            holder.ivDelete.setVisibility(View.GONE);
//            holder.cvParent.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    listener.showImage(position);
//                }
//            });
//        }
//        holder.ivDelete.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//        listener.deleteImage(position);
//            }
//        });

    }

    @Override
    public int getItemCount() {
        return dynamicArrayLists.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView iv_img;
        CardView cvParent;
        ImageView ivDoneImg;
        TextView tvName;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            iv_img = itemView.findViewById(R.id.iv_loadin_action_history);
            cvParent = itemView.findViewById(R.id.cv_OutOfStk_home_adapter_parent);
            tvName = itemView.findViewById(R.id.tv_loadin_action_history);
           // ivDoneImg = itemView.findViewById(R.id.iv_ar_collection_checked);
        }
    }

    public void updateList(ArrayList<DynamicArrayList> list) {
        dynamicArrayLists = list;
        notifyDataSetChanged();

    }
}

