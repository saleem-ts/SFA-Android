package com.product.sfa.fieldservice.servicerequest.servicerequestdetail;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ServiceRequestDetailAdapter extends RecyclerView.Adapter<ServiceRequestDetailAdapter.ViewHolder>{
    private ArrayList<CaptureImageAssetTrackingArrayList> list;
    Context mContext;

    public ServiceRequestDetailAdapter(ArrayList<CaptureImageAssetTrackingArrayList>list,Context mContext){
        this.list=list;
        this.mContext=mContext;
    }


    @Override
    public ServiceRequestDetailAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view= LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_service_request_detail_adapter,parent,false);
        return new  ServiceRequestDetailAdapter.ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(ServiceRequestDetailAdapter.@NonNull ViewHolder holder, int position) {
        CaptureImageAssetTrackingArrayList captureImageMerchandisingArrayList = list.get(position);
        if (captureImageMerchandisingArrayList.getImage() != null) {
            holder.img.setImageBitmap(captureImageMerchandisingArrayList.getImage());
        }else {

            if (captureImageMerchandisingArrayList.getImageUrl().equals("")) {
                holder.img.setImageDrawable(mContext.getResources().getDrawable(R.drawable.image, null));

            } else {
                holder.img.setVisibility(View.VISIBLE);

                Picasso.get().load(captureImageMerchandisingArrayList.getImageUrl()).into(holder.img);
            }
        }

    }
    @Override
    public int getItemCount() { return list.size();}
    public static class ViewHolder extends RecyclerView.ViewHolder{
    ImageView img;
        public ViewHolder(View itemView){
            super(itemView);
            img=itemView.findViewById(R.id.iv_imageGallery);

        }

    }
}