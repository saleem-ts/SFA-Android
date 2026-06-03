package com.product.sfa.Asset.DeliverNewAsset;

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
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class DeliverNewAssetImageAdapter extends   RecyclerView.Adapter<DeliverNewAssetImageAdapter.MyViewHolder>{
    private ArrayList<DelivernewAssetArraylist> list;
    private Context context;
    CustomerRequestImageListener listener;
    String img;
    String page;

    public DeliverNewAssetImageAdapter(ArrayList<DelivernewAssetArraylist> list, CustomerRequestImageListener listener, Context context) {
        this.list = list;
        this.context = context;
        this.img = img;
        this.page = page;
//        listener = (CustomerRequestImageListener) context;
        this.listener = listener;

    }

    @Override
    public DeliverNewAssetImageAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_newasset, parent, false);
        return new DeliverNewAssetImageAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(DeliverNewAssetImageAdapter.@NonNull MyViewHolder holder, int position) {

//        int size = list.size() - 1;
//        DelivernewAssetArraylist  captureImageArrayList = list.get(position);
//
//        holder.iv_imageGallery.setImageBitmap(captureImageArrayList.getImage());
////        if (page.equals("AddNew") ) {
//            holder.cvParent.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    if (position == list.size() - 1) {
//                        listener.captureImage();
//                    } else {
//                        listener.showImage(position);
//                    }
//                }
//            });
//            if (position == list.size() - 1) {
//                holder.ivDelete.setVisibility(View.GONE);
//            } else {
//                holder.ivDelete.setVisibility(View.VISIBLE);
//            }
////        }else {
////            holder.ivDelete.setVisibility(View.GONE);
////            holder.cvParent.setOnClickListener(new View.OnClickListener() {
////                @Override
////                public void onClick(View v) {
////                    listener.showImage(position);
////                }
////            });
////        }
//
////
//        holder.ivDelete.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                listener.deleteImage(position);
//            }
//        });
        DelivernewAssetArraylist model = list.get(position);

        // If it's the last item → treat as placeholder
        if (position == list.size() - 1) {
            holder.iv_imageGallery.setImageResource(R.drawable.ic_attach_image);
            holder.ivDelete.setVisibility(View.GONE);
            holder.cvParent.setOnClickListener(v -> listener.captureImage());
        } else {
            holder.iv_imageGallery.setImageBitmap(model.getImage());
            holder.ivDelete.setVisibility(View.VISIBLE);
            holder.cvParent.setOnClickListener(v -> listener.showImage(position));
            holder.ivDelete.setOnClickListener(v -> listener.deleteImage(position));
        }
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
