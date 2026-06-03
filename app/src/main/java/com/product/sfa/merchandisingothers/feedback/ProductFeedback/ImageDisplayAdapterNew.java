package com.product.sfa.merchandisingothers.feedback.ProductFeedback;

import android.app.Dialog;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.feedback.FeedbackDataModel;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.squareup.picasso.Picasso;
import org.checkerframework.checker.nullness.qual.NonNull;


import java.util.ArrayList;

public class ImageDisplayAdapterNew extends RecyclerView.Adapter<ImageDisplayAdapterNew.MyViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private ArrayList<FeedbackDataModel> list;
    private Context context;

    // Removed img as it's unnecessary if not used

    public ImageDisplayAdapterNew(Context context, ArrayList<FeedbackDataModel> list) {
        this.list = list;
        this.context = context;
    }

    @Override
    public ImageDisplayAdapterNew.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_image_display, parent, false);
        return new ImageDisplayAdapterNew.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder( ImageDisplayAdapterNew.MyViewHolder holder, int position) {
        int size = list.size() - 1;
        FeedbackDataModel feedbackDataModel = list.get(position);
//        try {
        String imageUrl = feedbackDataModel.getHeaderImage(); // Or getImgUrl, depending on what you're using

        if (imageUrl != null && !imageUrl.isEmpty()) {
            Picasso.get().load(feedbackDataModel.getHeaderImage()).into(holder.iv_imageGallery);
            }
        holder.cvParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Get the actual image URL from the model
                String imageUrl = feedbackDataModel.getHeaderImage();

                // Show the image in a full-screen dialog
                showImageInDialog(context, imageUrl);
            }
        });
//        } catch (Exception e) {
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
//        }

        Log.d("ImageLoad", "Loading image from URL: " + feedbackDataModel.getHeaderImage());

        // You can uncomment these sections if the functionality is required
        // holder.cvParent.setOnClickListener(v -> {
        //     if (position == list.size() - 1) {
        //         listener.captureImage();
        //     } else {
        //         listener.showImage(position);
        //     }
        // });

        // if (position == list.size() - 1) {
        //     holder.ivDelete.setVisibility(View.GONE);
        // } else {
        //     holder.ivDelete.setVisibility(View.VISIBLE);
        // }

        // holder.ivDelete.setOnClickListener(v -> listener.deleteImage(position));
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


    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(context)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        // Handle positive button click
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        // Handle negative button click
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
