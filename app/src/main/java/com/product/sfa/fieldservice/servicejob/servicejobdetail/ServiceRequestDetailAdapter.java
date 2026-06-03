package com.product.sfa.fieldservice.servicejob.servicejobdetail;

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

public class ServiceRequestDetailAdapter extends RecyclerView.Adapter<ServiceRequestDetailAdapter.MyViewHolder>{

    private ArrayList<CaptureImageAssetTrackingArrayList> serviceRequestDetailDataModels;
    private Context context;
    String  imgs;


    public ServiceRequestDetailAdapter(Context context,ArrayList<CaptureImageAssetTrackingArrayList> serviceRequestDetailDataModels) {
        this.serviceRequestDetailDataModels = serviceRequestDetailDataModels;
        this.context = context;
        this.imgs = imgs;
    }
    @Override
    public ServiceRequestDetailAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adaptor_service_request_detail, parent, false);
        return new ServiceRequestDetailAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ServiceRequestDetailAdapter.@NonNull MyViewHolder holder, int position) {
        CaptureImageAssetTrackingArrayList list = serviceRequestDetailDataModels.get(position);





    }


    @Override
    public int getItemCount() {
        return serviceRequestDetailDataModels.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView iv_img;
        CardView cvParent;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            iv_img = itemView.findViewById(R.id.iv_imageGallery);
            cvParent = itemView.findViewById(R.id.cv_adapter_parent);


        }
    }

}
