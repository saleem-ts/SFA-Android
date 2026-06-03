package com.product.sfa.customer.customeroperation.merchandisingnew.ActivityManagement.planogram;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class PlanogramImageAdapter extends   RecyclerView.Adapter<PlanogramImageAdapter.MyViewHolder>{
    private ArrayList<PlanogramImageArrayList> list;
    private Context context;
    CustomerRequestImageListener listener;
    String img;
    String page;



    public PlanogramImageAdapter(ArrayList<PlanogramImageArrayList> list, Context context, String img, String page ) {
        this.list = list;
        this.context = context;
        this.img = img;
        this.page = page;
        listener = (CustomerRequestImageListener) context;
        CustomerTableAdapter.init(context);



    }
    @Override
    public PlanogramImageAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_planogram_img, parent, false);
        return new PlanogramImageAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(PlanogramImageAdapter.@NonNull MyViewHolder holder, int position) {
        PlanogramImageArrayList item = list.get(position);

//        int size = list.size() - 1;
        try {
            if (item.getImage() != null) {
                holder.iv_imageGallery.setImageBitmap(item.getImage());
            } else if (item.getImageUrl() != null && !item.getImageUrl().trim().isEmpty()) {
                Picasso.get()
                        .load(item.getImageUrl())
                        .resize(500, 500)
                        .onlyScaleDown()
                        .centerCrop()
                        .placeholder(R.drawable.image)  // optional: a placeholder image
                        .error(R.drawable.image)       // optional: error fallback
                        .into(holder.iv_imageGallery);
            }

            // Handle click logic
            holder.cvParent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (item.getImage() != null && position == list.size() - 1) {
                        listener.captureImage();
                    } else if (item.getImage() != null) {
                        listener.showImage(position);
                    } else if (item.getImageUrl() != null && !item.getImageUrl().isEmpty()) {
                        showImageInDialog(context, item.getImageUrl()); // Define this in adapter
                    }
                }
            });

            // Show/hide delete icon
            if (position == list.size() - 1 && item.getImage() != null) {
                holder.ivDelete.setVisibility(View.GONE);
            } else {
                holder.ivDelete.setVisibility(View.VISIBLE);
            }

            holder.ivDelete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.deleteImage(position);
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(context.getResources().getString(R.string.alert), fullMessage, context.getResources().getString(R.string.ok), "", "","");
        }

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
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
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
    public void updateList(ArrayList<PlanogramImageArrayList> list) {
        list = list;
        notifyDataSetChanged();

    }
}
