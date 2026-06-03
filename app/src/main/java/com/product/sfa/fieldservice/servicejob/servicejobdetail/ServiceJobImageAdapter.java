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
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class ServiceJobImageAdapter extends   RecyclerView.Adapter<ServiceJobImageAdapter.MyViewHolder>{
    private ArrayList<CaptureImageAssetTrackingArrayList> list;
    private Context context;
    CustomerRequestImageServiceListener listener;
    String img;



    public ServiceJobImageAdapter(ArrayList<CaptureImageAssetTrackingArrayList> list,Context context, String img) {
        this.list = list;
        this.context = context;
        this.img = img;
        listener = (CustomerRequestImageServiceListener) context;


    }
    @Override
    public ServiceJobImageAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_service_img, parent, false);
        return new ServiceJobImageAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ServiceJobImageAdapter.@NonNull MyViewHolder holder, int position) {
        CaptureImageAssetTrackingArrayList captureImageMerchandisingArrayList = list.get(position);
        String imageUrl = captureImageMerchandisingArrayList.getImageUrl();

        // holder.iv_imageGallery.setImageBitmap(captureImageMerchandisingArrayList.getImage());
        if (imageUrl != null && !imageUrl.trim().isEmpty()) {
            Picasso.get()
                    .load(imageUrl)
                    // .placeholder(R.drawable.actionhistory) // Uncomment if needed
                    .error(R.drawable.ic_attach_image) // Set a fallback image on failure
                    .into(holder.iv_imageGallery, new com.squareup.picasso.Callback() {
                        @Override
                        public void onSuccess() {
                            // Image loaded successfully...
                        }

                        @Override
                        public void onError(Exception e) {
                            holder.iv_imageGallery.setImageResource(R.drawable.ic_attach_image); // Default fallback image
                        }
                    });
        } else {
            holder.iv_imageGallery.setImageResource(R.drawable.calendar2); // Handle empty/null case
        }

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



