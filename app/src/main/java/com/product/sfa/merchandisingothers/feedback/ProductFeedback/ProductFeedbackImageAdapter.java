package com.product.sfa.merchandisingothers.feedback.ProductFeedback;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.feedback.generalFeedback.CaptureImagefeedbackArrayList;
import com.product.sfa.utils.listeners.ImageCapturingCallBackListener;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.List;


public class ProductFeedbackImageAdapter extends RecyclerView.Adapter<ProductFeedbackImageAdapter.MyViewHolder>{
private List<CaptureImagefeedbackArrayList> captureImagefeedbackArrayLists;
private Context context;
private String fromPage;
        ImageCapturingCallBackListener listener;

public ProductFeedbackImageAdapter(List<CaptureImagefeedbackArrayList> captureImagefeedbackArrayLists, Context context) {
        this.captureImagefeedbackArrayLists = captureImagefeedbackArrayLists;
        this.context = context;
        this.fromPage = fromPage;
        listener = (ImageCapturingCallBackListener) context;
        }


@Override
public ProductFeedbackImageAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adaptor_capture_image_settlement, parent, false);
        return new ProductFeedbackImageAdapter.MyViewHolder(view);
        }

@Override
public void onBindViewHolder( ProductFeedbackImageAdapter.MyViewHolder holder, int position) {
        CaptureImagefeedbackArrayList captureImagefeedbackArrayList = captureImagefeedbackArrayLists.get(position);
        holder.iv_imageGallery.setImageBitmap(captureImagefeedbackArrayList.getImage2());

//        if (fromPage.equals("customerOperation")) {
        holder.cvParent.setOnClickListener(new View.OnClickListener() {
@Override
public void onClick(View v) {
        if (position == captureImagefeedbackArrayLists.size() - 1) {
        listener.captureImage();
        } else {
        listener.showImage(position);
        }
        }
        });
        if (position == captureImagefeedbackArrayLists.size() - 1) {
        holder.ivDelete.setVisibility(View.GONE);
        }else{
        holder.ivDelete.setVisibility(View.VISIBLE);
        }
//        } else {
//            holder.ivDelete.setVisibility(View.GONE);
//            holder.cvParent.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    listener.showImage(position);
//                }
//            });
//        }
        holder.ivDelete.setOnClickListener(new View.OnClickListener() {
@Override
public void onClick(View v) {
        listener.deleteImage(position);
        }
        });

        }

@Override
public int getItemCount() {
        return captureImagefeedbackArrayLists.size();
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