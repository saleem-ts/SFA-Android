package com.product.sfa.KPIs.FieldserviceKpi.ServiceRequestKpi.ServiceRequestDetalKpi;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.product.sfa.R;
import com.product.sfa.fieldservice.servicerequest.servicerequestdetail.ServiceRequestDetailAdapter;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class ServiceRequestDetailKpiAdapter extends RecyclerView.Adapter<ServiceRequestDetailKpiAdapter.ViewHolder>{
    private ArrayList<CaptureImageAssetTrackingArrayList> list;
    Context mContext;

    public ServiceRequestDetailKpiAdapter(ArrayList<CaptureImageAssetTrackingArrayList>list,Context mContext){
        this.list=list;
        this.mContext=mContext;
    }

    @NonNull
    @Override
    public ServiceRequestDetailKpiAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view= LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_service_request_detail_kpi_adapter,parent,false);
        return new  ServiceRequestDetailKpiAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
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