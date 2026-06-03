package com.product.sfa.merchandisingothers.customerrequest;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class NewRequestImgAdapter extends RecyclerView.Adapter<NewRequestImgAdapter.MyViewHolder>{
    private ArrayList<CaptureImageAssetTrackingArrayList> list;
    private Context context;
    CustomerRequestImageListener listener;



    public NewRequestImgAdapter(ArrayList<CaptureImageAssetTrackingArrayList> list, Context context) {
        this.list = list;
        this.context = context;
        listener = (CustomerRequestImageListener) context;


    }

    @Override
    public NewRequestImgAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_new_request_img, parent, false);
        return new NewRequestImgAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(NewRequestImgAdapter.@NonNull MyViewHolder holder, int position) {
        CaptureImageAssetTrackingArrayList captureImageArrayList = list.get(position);

        holder.iv_imageGallery.setImageBitmap(captureImageArrayList.getImage());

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
        }else{
            holder.ivDelete.setVisibility(View.VISIBLE);
        }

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


