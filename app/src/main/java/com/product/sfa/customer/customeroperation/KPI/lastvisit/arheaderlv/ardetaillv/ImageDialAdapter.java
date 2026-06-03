package com.product.sfa.customer.customeroperation.KPI.lastvisit.arheaderlv.ardetaillv;

import android.app.Dialog;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.Arrays;



public class ImageDialAdapter extends RecyclerView.Adapter<ImageDialAdapter.ViewHolderItem> {

        private Context cContext;
        private ArrayList<String> customer_list;  // We now store the image URLs directly
        private String page;

        // Constructor accepts a Context and a single String of image URLs (comma-separated)
        public ImageDialAdapter(Context cContext, String imageUrls) {
            this.cContext = cContext;
            // Split the comma-separated string into an ArrayList
            this.customer_list = new ArrayList<>(Arrays.asList(imageUrls.split(",")));
        }

        @Override
        public ImageDialAdapter.ViewHolderItem onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_image_display, parent, false);
            return new ImageDialAdapter.ViewHolderItem(view);
        }

        @Override
        public void onBindViewHolder(ImageDialAdapter.ViewHolderItem holder, int position) {
            // Get the image URL from the list
            String imageUrl = customer_list.get(position);

            // If the image URL is not null or empty, load it into the ImageView
            if (imageUrl != null && !imageUrl.isEmpty()) {
                Picasso.get().load(imageUrl.trim()).into(holder.iv_imageGallery);  // Load image using Picasso
            }
        }

//    private void showImageInDialog(Context context, String imageUrl) {
//        // Create a dialog with a full-screen style
//        Dialog dialog = new Dialog(context, android.R.style.Theme_Black_NoTitleBar_Fullscreen);
//        dialog.setContentView(R.layout.dialog_fullscreen_image);
//
//        ImageView fullScreenImageView = dialog.findViewById(R.id.fullScreenImageView);
//
//        // Log the image URL
//        Log.d("ImageLoad", "Loading full-screen image from URL: " + imageUrl);
//
//        // Load the image into the ImageView using Picasso
//        Picasso.get()
//                .load(imageUrl)
////                .error(R.drawable.error_image) // Set an error image if loading fails
//                .into(fullScreenImageView, new com.squareup.picasso.Callback() {
//                    @Override
//                    public void onSuccess() {
//                        // Successfully loaded the image
//                        Log.d("ImageLoad", "Image loaded successfully");
//                    }
//
//                    @Override
//                    public void onError(Exception e) {
//                        Log.e("ImageLoadError", "Error loading image: " + e.getMessage());
//                    }
//                });
//
//        // Set an OnClickListener on the ImageView to close the dialog when clicked
//        fullScreenImageView.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                dialog.dismiss();  // Close the dialog when the image is clicked
//            }
//        });
//
//        // Show the dialog
//        dialog.show();
//    }

        @Override
        public int getItemCount() {
            return customer_list.size();
        }

        // ViewHolder class to hold the ImageView for displaying images
        public static class ViewHolderItem extends RecyclerView.ViewHolder {
            ImageView iv_imageGallery;
            CardView cvParent;
            ImageView ivDelete;

            public ViewHolderItem(View itemView) {
                super(itemView);
                iv_imageGallery = itemView.findViewById(R.id.iv_imageGallery);
                cvParent = itemView.findViewById(R.id.cv_adapter_parent);
                ivDelete = itemView.findViewById(R.id.iv_delete);
            }
        }
    }
