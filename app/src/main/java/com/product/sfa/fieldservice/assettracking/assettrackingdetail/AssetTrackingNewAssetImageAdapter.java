package com.product.sfa.fieldservice.assettracking.assettrackingdetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AssetTrackingNewAssetImageAdapter extends   RecyclerView.Adapter<AssetTrackingNewAssetImageAdapter.MyViewHolder>{
    private ArrayList<com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList> list;
    private Context context;
    CustomerRequestImageListener listener;
    String img;
    String page;

    public AssetTrackingNewAssetImageAdapter(ArrayList<com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList> list, Context context, String img, String page) {
        this.list = list;
        this.context = context;
        this.img = img;
        this.page = page;
        listener = (CustomerRequestImageListener) context;
    }

    @Override
    public AssetTrackingNewAssetImageAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_new_request_img, parent, false);
        return new AssetTrackingNewAssetImageAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AssetTrackingNewAssetImageAdapter.@NonNull MyViewHolder holder, int position) {
//        CaptureImageMerchandisingArrayList  captureImageArrayList = list.get(position);
////        Picasso.get().load(captureImageArrayList.getImage().into(holder.iv_imageGallery);
//        holder.iv_imageGallery.setImageBitmap(captureImageArrayList.getImage());
//
//        holder.cvParent.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if (position == list.size() - 1) {
//                    listener.captureImage();
//                } else {
//                    listener.showImage(position);
//                }
//            }
//        });
//        if (position == list.size() - 1) {
//            holder.ivDelete.setVisibility(View.GONE);
//        }else{
//            holder.ivDelete.setVisibility(View.VISIBLE);
//        }
//
//        holder.ivDelete.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                listener.deleteImage(position);
//            }
//        });
        int size = list.size() - 1;
        CaptureImageAssetTrackingArrayList captureImageMerchandisingArrayList = list.get(position);
        holder.iv_imageGallery.setImageBitmap(captureImageMerchandisingArrayList.getImage());

        if (page.equals("AddNew") ) {
            holder.cvParent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (position == list.size() - 1) {
                        listener.captureImage();
                    } else {
                        listener.showImage(position);
                    }
                }
            });
            if (position == list.size() - 1) {
                holder.ivDelete.setVisibility(View.GONE);
            } else {
                holder.ivDelete.setVisibility(View.VISIBLE);
            }
        }else {
            holder.ivDelete.setVisibility(View.GONE);
            holder.cvParent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.showImage(position);
                }
            });
        }

//
        holder.ivDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.deleteImage(position);
            }
        });

    }



    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView iv_imageGallery;
        CardView cvParent;
        ImageView ivDelete;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            iv_imageGallery = itemView.findViewById(R.id.iv_imageGallery);
            cvParent = itemView.findViewById(R.id.cv_adapter_parent);
            ivDelete = itemView.findViewById(R.id.iv_delete);

        }
    }
}
