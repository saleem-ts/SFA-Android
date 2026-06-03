package com.product.sfa.actionhistory.ahAsset;

import android.app.Dialog;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.Asset.DeliverNewAsset.DelivernewAssetArraylist;
import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;
import com.product.sfa.merchandisingothers.feedback.FeedbackDataModel;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.List;

public class AHDeliverNewAssetImageAdapter extends   RecyclerView.Adapter<AHDeliverNewAssetImageAdapter.MyViewHolder>{
    private List<String> imageList;
    private Context context;
    CustomerRequestImageListener listener;
    String image;
    String page;

    public AHDeliverNewAssetImageAdapter(List<String> imageList, String image,CustomerRequestImageListener listener, Context context) {
        this.imageList = imageList;
        this.context = context;
        this.image = image;
        this.page = page;
        this.listener = listener;

    }

    @Override
    public AHDeliverNewAssetImageAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_newasset, parent, false);
        return new AHDeliverNewAssetImageAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AHDeliverNewAssetImageAdapter.@NonNull MyViewHolder holder, int position) {
        if (image != null && !image.isEmpty()) {
            Picasso.get().load(image).into(holder.iv_imageGallery);
        }
        holder.cvParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showImageInDialog(context, image);
            }
        });
    }
    private void showImageInDialog(Context context, String imageUrl) {
        // Create a dialog with a full-screen style
        Dialog dialog = new Dialog(context, android.R.style.Theme_Black_NoTitleBar_Fullscreen);
        dialog.setContentView(R.layout.dialog_fullscreen_image);

        ImageView fullScreenImageView = dialog.findViewById(R.id.fullScreenImageView);

        // Log the image URL
        Log.d("ImageLoad", "Loading full-screen image from URL: " + imageUrl);

        // Load the image into the ImageView using Picasso
        Picasso.get()
                .load(imageUrl)
//                .error(R.drawable.error_image) // Set an error image if loading fails
                .into(fullScreenImageView, new com.squareup.picasso.Callback() {
                    @Override
                    public void onSuccess() {
                        // Successfully loaded the image
                        Log.d("ImageLoad", "Image loaded successfully");
                    }

                    @Override
                    public void onError(Exception e) {
                        Log.e("ImageLoadError", "Error loading image: " + e.getMessage());
                    }
                });

        // Set an OnClickListener on the ImageView to close the dialog when clicked
        fullScreenImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();  // Close the dialog when the image is clicked
            }
        });

        // Show the dialog
        dialog.show();
    }



    @Override
    public int getItemCount() {
        return imageList.size();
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
