package com.product.sfa.actionhistory;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.Dynamic.DynamicArrayList;
import com.product.sfa.customer.customeroperation.Dynamic.DynamicHomeAdaptor;
import com.product.sfa.customer.customeroperation.Dynamic.DynamicListener;

import java.util.ArrayList;
import java.util.List;

public class AhCustomerOperationDynamicAdapter extends RecyclerView.Adapter<AhCustomerOperationDynamicAdapter.MyViewHolder> {

    private List<AhCustomerDynamicArrayList> ahCustomerDynamicArrayLists;
    private Context context;
    private String fromPage;
    AhCustomerDynamicListener listener;
    int viewHeight, viewWidth;

    public AhCustomerOperationDynamicAdapter(Context context, List<AhCustomerDynamicArrayList> ahCustomerDynamicArrayLists) {
        this.ahCustomerDynamicArrayLists = ahCustomerDynamicArrayLists;
        this.context = context;
        listener = (AhCustomerDynamicListener) context;
    }
    @NonNull
    @Override
    public AhCustomerOperationDynamicAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_ah_customer_operation_dynamic, parent, false);
//        viewHeight = ((parent.getMeasuredHeight() / 3) - 20);
//        viewWidth = (parent.getMeasuredWidth() / 3);
        //  viewHeight =  viewWidth;

        return new AhCustomerOperationDynamicAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AhCustomerOperationDynamicAdapter.MyViewHolder holder, int position) {
//        holder.cvParent.setMinimumWidth(viewWidth);
//        holder.cvParent.setMinimumHeight(viewHeight);
        AhCustomerDynamicArrayList list = ahCustomerDynamicArrayLists.get(position);
        holder.tvName.setText(list.getFnName());
        holder.iv_img.setImageDrawable(context.getResources().getDrawable(list.getImg()));

        if (!list.isEnable) {
            holder.cvParent.setEnabled(false);
            holder.cvParent.setAlpha(0.5f);
        } else {
            holder.cvParent.setEnabled(true);
            holder.cvParent.setAlpha(1f);
        }

        if (list.isDone) {
            holder.ivDoneImg.setVisibility(View.VISIBLE);
        } else {
            holder.ivDoneImg.setVisibility(View.GONE);
        }
        holder.cvParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.OnClick(list.getId());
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
        return ahCustomerDynamicArrayLists.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView iv_img;
        CardView cvParent;
        ImageView ivDoneImg;
        TextView tvName;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            iv_img = itemView.findViewById(R.id.iv_ar_collection);
            cvParent = itemView.findViewById(R.id.cv_adapter_parent);
            tvName = itemView.findViewById(R.id.tv_ar_collection);
            ivDoneImg = itemView.findViewById(R.id.iv_ar_collection_checked);
        }
    }

    public void updateList(ArrayList<AhCustomerDynamicArrayList> list) {
        ahCustomerDynamicArrayLists = list;
        notifyDataSetChanged();

    }
}