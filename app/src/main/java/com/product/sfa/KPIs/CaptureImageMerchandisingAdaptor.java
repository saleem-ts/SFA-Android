package com.product.sfa.KPIs;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingArrayList;
import com.product.sfa.utils.listeners.ImageCapturingCallBackListener;

import java.io.ByteArrayOutputStream;
import java.util.List;

public class CaptureImageMerchandisingAdaptor extends RecyclerView.Adapter<CaptureImageMerchandisingAdaptor.MyViewHolder> {

    private List<CaptureImageMerchandisingArrayList> captureImageMerchandisingArrayListList;
    private Context context;
    private String fromPage;
    ImageCapturingCallBackListener listener;

    public CaptureImageMerchandisingAdaptor(List<CaptureImageMerchandisingArrayList> captureImageMerchandisingArrayListList, Context context, String fromPage) {
        this.captureImageMerchandisingArrayListList = captureImageMerchandisingArrayListList;
        this.context = context;
        this.fromPage = fromPage;
        listener = (ImageCapturingCallBackListener) context;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adaptor_capture_image_merchandising, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        CaptureImageMerchandisingArrayList captureImageMerchandisingArrayList = captureImageMerchandisingArrayListList.get(position);
        holder.iv_imageGallery.setImageBitmap(captureImageMerchandisingArrayList.getImage());

//        Picasso.get().load(BitMapToString(captureImageMerchandisingArrayList.getImage())).into(holder.iv_imageGallery);
//        Glide.with(context).load(captureImageMerchandisingArrayList.getImage()).into(holder.iv_imageGallery);
        if (fromPage.equals("customerOperation")) {
            holder.cvParent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (position == captureImageMerchandisingArrayListList.size() - 1) {
                        listener.captureImage();
                    } else {
                        listener.showImage(position);
                    }
                }
            });
            if (position == captureImageMerchandisingArrayListList.size() - 1) {
                holder.ivDelete.setVisibility(View.GONE);
            }else{
                holder.ivDelete.setVisibility(View.VISIBLE);
            }
        } else {
            holder.ivDelete.setVisibility(View.GONE);
            holder.cvParent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.showImage(position);
                }
            });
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
        return captureImageMerchandisingArrayListList.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        AppCompatImageView iv_imageGallery;
        CardView cvParent;
        ImageView ivDelete;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            iv_imageGallery = itemView.findViewById(R.id.iv_imageGallery);
            cvParent = itemView.findViewById(R.id.cv_adapter_parent);
            ivDelete = itemView.findViewById(R.id.iv_delete);
        }
    }
    public String BitMapToString(Bitmap bitmap){
        ByteArrayOutputStream baos=new  ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG,100, baos);
        byte [] b=baos.toByteArray();
        String temp= Base64.encodeToString(b, Base64.DEFAULT);
        return temp;
    }

}
