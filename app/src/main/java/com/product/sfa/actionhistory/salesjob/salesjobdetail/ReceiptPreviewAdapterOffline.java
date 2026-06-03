package com.product.sfa.actionhistory.salesjob.salesjobdetail;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.product.sfa.R;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.List;

public class ReceiptPreviewAdapterOffline extends   RecyclerView.Adapter<ReceiptPreviewAdapterOffline.MyViewHolder> {
    private Context context;
//    private List<String> imageList;
    private ArrayList<String> imageList;
    private FragmentManager fragmentManager;



    public ReceiptPreviewAdapterOffline(ArrayList<String> imageList, Context context,FragmentManager fragmentManager) {
        this.context = context;
        this.imageList = imageList;
        this.fragmentManager = fragmentManager;

    }

    @Override
    public ReceiptPreviewAdapterOffline.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_receipt_thumbnail, parent, false);
        return new ReceiptPreviewAdapterOffline.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ReceiptPreviewAdapterOffline.@NonNull MyViewHolder holder, int position) {

        String base64Image = imageList.get(position);
        Bitmap bitmap = null;

        if (base64Image != null && !base64Image.isEmpty()) {

            byte[] decodedBytes = Base64.decode(base64Image, Base64.DEFAULT);
            bitmap = BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);

            holder.imageView.setImageBitmap(bitmap);
        }
        holder.imageView.setOnClickListener(view -> {

                    ShowImageDialogInvoiceFragment showImageDialogInvoiceFragment = new ShowImageDialogInvoiceFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("image", base64Image);
                        showImageDialogInvoiceFragment.setArguments(bundle);
                        showImageDialogInvoiceFragment.show(fragmentManager, "showImage");
        });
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