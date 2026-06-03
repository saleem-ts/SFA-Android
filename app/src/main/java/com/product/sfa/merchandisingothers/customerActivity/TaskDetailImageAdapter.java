package com.product.sfa.merchandisingothers.customerActivity;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;
import com.product.sfa.R;
import com.product.sfa.utils.listeners.ImageCapturingCallBackListener;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerActivityImageTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class TaskDetailImageAdapter extends RecyclerView.Adapter<TaskDetailImageAdapter.MyViewHolder> {
    boolean isDone;
    ImageCapturingCallBackListener listener;
    private ArrayList<CaptureImageAssetTrackingArrayList> list;
    private Context context;


    public TaskDetailImageAdapter(ArrayList<CaptureImageAssetTrackingArrayList> list, Context context, boolean isDone) {
        this.list = list;
        this.context = context;
        this.isDone = isDone;
        listener = (ImageCapturingCallBackListener) context;
        CustomerActivityImageTableAdapter.init(context);


    }
    @Override
    public TaskDetailImageAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adaptor_capture_image_merchandising, parent, false);
        return new TaskDetailImageAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(TaskDetailImageAdapter.@NonNull MyViewHolder holder, int position) {
        CaptureImageAssetTrackingArrayList captureImageArrayList = list.get(position);
        if (captureImageArrayList.getImage() != null) {
            holder.iv_imageGallery.setImageBitmap(captureImageArrayList.getImage());
        } else {
            Target mTarget = new Target() {
                @Override
                public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
//                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                    byte[] byteArray = stream.toByteArray();
//                    CustomerActivityImageTableAdapter.updateImageData(byteArray,captureImageArrayList.getImageUrl());
                    captureImageArrayList.setImage(bitmap);
                    holder.iv_imageGallery.setImageBitmap(bitmap);
                }

                @Override
                public void onBitmapFailed(Exception e, Drawable errorDrawable) {


                }

                @Override
                public void onPrepareLoad(Drawable placeHolderDrawable) {
                    holder.iv_imageGallery.setImageDrawable(context.getResources().getDrawable(R.drawable.image, null));

                }
            };
            Picasso.get().load(captureImageArrayList.getImageUrl()).into(mTarget);
        }

        if (!isDone) {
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
