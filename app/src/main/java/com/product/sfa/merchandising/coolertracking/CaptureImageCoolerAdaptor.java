package com.product.sfa.merchandising.coolertracking;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.listeners.ImageCapturingCallBackListener;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.List;


public class CaptureImageCoolerAdaptor extends RecyclerView.Adapter<CaptureImageCoolerAdaptor.MyViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners{

    private List<CaptureImageMerchandisingArrayList> captureImageMerchandisingArrayListList;
    private Context context;
    private String fromPage;
    ImageCapturingCallBackListener listener;

    public CaptureImageCoolerAdaptor(List<CaptureImageMerchandisingArrayList> captureImageMerchandisingArrayListList, Context context, String fromPage) {
        this.captureImageMerchandisingArrayListList = captureImageMerchandisingArrayListList;
        this.context = context;
        this.fromPage = fromPage;
        if (fromPage.equals("customerOperation")) {
            listener = (ImageCapturingCallBackListener) context;
        }
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adaptor_capture_image_merchandising, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        try {
            int size = captureImageMerchandisingArrayListList.size() - 1;
            CaptureImageMerchandisingArrayList captureImageMerchandisingArrayList = captureImageMerchandisingArrayListList.get(size - position);
            holder.iv_imageGallery.setImageBitmap(captureImageMerchandisingArrayList.getImage());
            if (fromPage.equals("customerOperation")) {
                holder.iv_imageGallery.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (position == captureImageMerchandisingArrayListList.size() - 1) {
                            listener.captureImage();
                        } else {
                            listener.showImage(size - position);
                        }
                    }
                });
                if (position == captureImageMerchandisingArrayListList.size() - 1) {
                    holder.ivDelete.setVisibility(View.GONE);
                } else {
                    holder.ivDelete.setVisibility(View.VISIBLE);
                }
            } else {
                holder.ivDelete.setVisibility(View.GONE);
                holder.cvParent.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        listener.showImage(size - position);
                    }
                });
            }


            holder.ivDelete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.deleteImage(size - position);
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(context.getResources().getString(R.string.alert), fullMessage, context.getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public int getItemCount() {
        return captureImageMerchandisingArrayListList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(context)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        AppCompatImageView iv_imageGallery;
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
