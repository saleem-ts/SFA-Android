package com.product.sfa.actionhistory.outofstkah;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock.KpiOutOfStkInitialmageAdapter;
import com.product.sfa.R;
import com.product.sfa.actionhistory.planogram.PlanogramImageDisplayAdapter;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingArrayList;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AHOutOfStocklmageAdapter extends RecyclerView.Adapter<AHOutOfStocklmageAdapter.MyViewHolder> {
    private Context context;
    private List<String> imageUrls;


    public AHOutOfStocklmageAdapter(Context context, String Image) {
        this.context = context;
        this.imageUrls = new ArrayList<>();
        // Split the URLs and store them in the list
        if (Image != null && !Image.isEmpty()) {
            this.imageUrls = Arrays.asList(Image.split(","));
            for (int i = 0; i < imageUrls.size(); i++) {
                imageUrls.set(i, imageUrls.get(i).trim());
            }
        }

    }

    @Override
    public AHOutOfStocklmageAdapter.MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ah_initial_out_of_stock_home_adapter, parent, false);
        return new AHOutOfStocklmageAdapter.MyViewHolder(view);

    }

    @Override
    public void onBindViewHolder(AHOutOfStocklmageAdapter.MyViewHolder holder, int position) {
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
        holder.cvParent.setOnClickListener(view -> showImageInDialog(context, imageUrl));

    }

    private void showImageInDialog(Context context, String imageUrl) {
        Dialog dialog = new Dialog(context, android.R.style.Theme_Black_NoTitleBar_Fullscreen);
        dialog.setContentView(R.layout.dialog_fullscreen_image);

        ImageView fullScreenImageView = dialog.findViewById(R.id.fullScreenImageView);
        Picasso.get().load(imageUrl).into(fullScreenImageView);

        fullScreenImageView.setOnClickListener(v -> dialog.dismiss());
        dialog.show();
    }

    @Override
    public int getItemCount() {
        return imageUrls.size(); // Return the correct number of images
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        ImageView iv_imageGallery;
        CardView cvParent;

        public MyViewHolder(View view) {
            super(view);
            iv_imageGallery = itemView.findViewById(R.id.iv_imageGallery);
            cvParent = itemView.findViewById(R.id.cv_adapter_parent);
        }
    }


}
