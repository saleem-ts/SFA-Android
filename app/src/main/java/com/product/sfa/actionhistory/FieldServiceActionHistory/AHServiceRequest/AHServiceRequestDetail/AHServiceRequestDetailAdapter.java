package com.product.sfa.actionhistory.FieldServiceActionHistory.AHServiceRequest.AHServiceRequestDetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class AHServiceRequestDetailAdapter extends RecyclerView.Adapter<AHServiceRequestDetailAdapter.ViewHolder>{
    private ArrayList<CaptureImageAssetTrackingArrayList> list;
    Context mContext;

    public AHServiceRequestDetailAdapter(ArrayList<CaptureImageAssetTrackingArrayList>list, Context mContext){
        this.list=list;
        this.mContext=mContext;
    }


    @NonNull
    @Override
    public AHServiceRequestDetailAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view= LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_a_h_service_request_detail_adapter,parent,false);
        return new  AHServiceRequestDetailAdapter.ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull AHServiceRequestDetailAdapter.ViewHolder holder, int position) {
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