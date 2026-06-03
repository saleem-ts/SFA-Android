package com.product.sfa.KPIs.FieldserviceKpi.AssetTrackingHeaderDetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;

import java.util.ArrayList;

public class AddNewAssetKpiImageAdapter extends   RecyclerView.Adapter<AddNewAssetKpiImageAdapter.MyViewHolder>{
    private ArrayList<CaptureImageAssetTrackingArrayList> list;
    private Context context;
    CustomerRequestImageListener listener;
    String img;
    String page;



    public AddNewAssetKpiImageAdapter(ArrayList<CaptureImageAssetTrackingArrayList> list, Context context, String img, String page) {
        this.list = list;
        this.context = context;
        this.img = img;
        this.page = page;
        listener = (CustomerRequestImageListener) context;


    }



    @NonNull
    @Override
    public AddNewAssetKpiImageAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_add_new_asset_img, parent, false);
        return new AddNewAssetKpiImageAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AddNewAssetKpiImageAdapter.MyViewHolder holder, int position) {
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

//        if (page.equals("AddNew") ) {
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
//        }else {
//            holder.ivDelete.setVisibility(View.GONE);
//            holder.cvParent.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    listener.showImage(position);
//                }
//            });
//        }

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
