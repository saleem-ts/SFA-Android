                                                                                                                                                                                                                                                                                                                                                                                                                            package com.product.sfa.actionhistory.AHCustomerActivity;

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
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.merchandisingothers.customerActivity.TaskDetailImageAdapter;
import com.product.sfa.merchandisingothers.feedback.FeedbackDataModel;
import com.product.sfa.utils.listeners.ImageCapturingCallBackListener;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerActivityImageTableAdapter;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHCustomerActivityImageAdapter extends RecyclerView.Adapter<AHCustomerActivityImageAdapter.MyViewHolder> {
    boolean isDone;
    private ArrayList<AHCustomerActivityDataModel> list;
    private Context context;


    public AHCustomerActivityImageAdapter(Context context,ArrayList<AHCustomerActivityDataModel> list) {
        this.list = list;
        this.context = context;
        this.isDone = isDone;
        CustomerActivityImageTableAdapter.init(context);


    }
    @Override
    public AHCustomerActivityImageAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adaptor_capture_image_customer_activity, parent, false);
        return new AHCustomerActivityImageAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        AHCustomerActivityDataModel DataModel = list.get(position);
        String imageUrl = DataModel.getAttachImages();

        if (imageUrl != null && !imageUrl.isEmpty()) {
            Picasso.get().load(DataModel.getAttachImages()).into(holder.iv_imageGallery);
        }
        holder.cvParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String imageUrl = DataModel.getAttachImages();
                showImageInDialog(context, imageUrl);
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
        return list.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        ImageView iv_imageGallery;
        CardView cvParent;
        ImageView ivDelete;
        public MyViewHolder(View itemView) {
            super(itemView);
            iv_imageGallery = itemView.findViewById(R.id.iv_imageGallery);
            cvParent = itemView.findViewById(R.id.cv_adapter_parent);
            ivDelete = itemView.findViewById(R.id.iv_delete);
        }
    }
}
