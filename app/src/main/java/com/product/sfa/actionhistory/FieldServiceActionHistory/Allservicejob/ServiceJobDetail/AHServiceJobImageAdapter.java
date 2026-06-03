package com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.ServiceJobDetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.CustomerRequestImageServiceListener;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;


public class AHServiceJobImageAdapter extends   RecyclerView.Adapter<AHServiceJobImageAdapter.MyViewHolder>{
    private ArrayList<CaptureImageAssetTrackingArrayList> list;
    private Context context;
    CustomerRequestImageServiceListener listener;
    String img;



    public AHServiceJobImageAdapter(ArrayList<CaptureImageAssetTrackingArrayList> list, Context context, String img) {
        this.list = list;
        this.context = context;
        this.img = img;
        listener = (CustomerRequestImageServiceListener) context;


    }



    @NonNull
    @Override
    public AHServiceJobImageAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.a_h_service_job_image_adapter, parent, false);
        return new AHServiceJobImageAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AHServiceJobImageAdapter.MyViewHolder holder, int position) {
        CaptureImageAssetTrackingArrayList captureImageMerchandisingArrayList = list.get(position);
       // holder.iv_imageGallery.setImageBitmap(captureImageMerchandisingArrayList.getImage());
        Picasso.get()
                .load(captureImageMerchandisingArrayList.getImageUrl())
                //  .placeholder(R.drawable.actionhistory) // Your dummy image...
                .into(holder.iv_imageGallery, new com.squareup.picasso.Callback() {
                    @Override
                    public void onSuccess() {
                        // Image is loaded successfully...
                    }

                    @Override
                    public void onError(Exception e) {
                        //   ivItem.setImageResource(R.drawable.calendar2);
                    }

                });

        holder.cvParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    listener.showImageService(position);

            }
        });

//


    }



    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView iv_imageGallery;
        CardView cvParent;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            iv_imageGallery = itemView.findViewById(R.id.iv_imageGallery);
            cvParent = itemView.findViewById(R.id.cv_adapter_parent);

        }
    }
}



