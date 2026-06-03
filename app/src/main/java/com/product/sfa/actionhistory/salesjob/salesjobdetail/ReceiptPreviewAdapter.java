package com.product.sfa.actionhistory.salesjob.salesjobdetail;

import static com.balsikandar.crashreporter.CrashReporter.getContext;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.product.sfa.Asset.DeliverNewAsset.DelivernewAssetArraylist;
import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.List;

public class ReceiptPreviewAdapter extends   RecyclerView.Adapter<ReceiptPreviewAdapter.MyViewHolder> {
    private Context context;
    private List<String> imageList;


    public ReceiptPreviewAdapter(List<String> imageList, Context context) {
        this.context = context;
        this.imageList = imageList;

    }

    @Override
    public ReceiptPreviewAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_receipt_thumbnail, parent, false);
        return new ReceiptPreviewAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ReceiptPreviewAdapter.@NonNull MyViewHolder holder, int position) {


        String imageUrl = imageList.get(position);

        Glide.with(holder.itemView.getContext())
                .load(imageUrl)
                .into(holder.imageView);

        holder.imageView.setOnClickListener(view -> showImageInDialog(context, imageUrl));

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
        return imageList.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView imageView;
        CardView cvParent;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.iv_imageGallery);
            cvParent = itemView.findViewById(R.id.cv_adapter_parent);
        }
    }
}