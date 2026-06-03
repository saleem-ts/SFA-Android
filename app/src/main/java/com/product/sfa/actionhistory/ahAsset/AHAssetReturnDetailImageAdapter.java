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
import com.product.sfa.Asset.Return.AssetReturnArrayList;
import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AHAssetReturnDetailImageAdapter extends   RecyclerView.Adapter<AHAssetReturnDetailImageAdapter.MyViewHolder>{

    private List<String> imageUrls;
    private AHAssetReturnDetailFragment context;


    public AHAssetReturnDetailImageAdapter(AHAssetReturnDetailFragment context, String PltImg) {
        this.context = context;
        this.imageUrls = new ArrayList<>();
        // Split the URLs and store them in the list
        if (PltImg != null && !PltImg.isEmpty()) {
            this.imageUrls = Arrays.asList(PltImg.split(","));
            for (int i = 0; i < imageUrls.size(); i++) {
                imageUrls.set(i, imageUrls.get(i).trim());
            }
        }

    }

    @Override
    public AHAssetReturnDetailImageAdapter.MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_newasset, parent, false);
        return new AHAssetReturnDetailImageAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AHAssetReturnDetailImageAdapter.MyViewHolder holder, int position) {

        String imageUrl = imageUrls.get(position).trim(); // Get the correct image URL
        if (!imageUrl.isEmpty()) {
            // Try loading from cache first, then fallback to network
            Picasso.get()
                    .load(imageUrl)
                    .resize(500, 500)  // Resize to reduce load time (adjust size as needed)
                    .onlyScaleDown()
                    .centerCrop()
                    .placeholder(R.drawable.image) // Placeholder while loading
                    .error(R.drawable.image) // Error image in case of failure
                    .into(holder.iv_imageGallery);
//            Picasso.get().setIndicatorsEnabled(true); // Shows red (network), green (memory), blue (disk)

        }
        // Set click listener to show full image in a dialog
//        holder.cvParent.setOnClickListener(view -> showImageInDialog(context, imageUrl));
    }

    private void showImageInDialog(AHAssetReturnDetailFragment context, String imageUrl) {
//        Dialog dialog = new Dialog(context, android.R.style.Theme_Black_NoTitleBar_Fullscreen);
//        dialog.setContentView(R.layout.dialog_fullscreen_image);
//
//        ImageView fullScreenImageView = dialog.findViewById(R.id.fullScreenImageView);
//        Picasso.get().load(imageUrl).into(fullScreenImageView);
//
//        fullScreenImageView.setOnClickListener(v -> dialog.dismiss());
//        dialog.show();
    }

    @Override
    public int getItemCount() {
        return imageUrls.size();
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
