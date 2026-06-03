package com.product.sfa.customer.customeroperation.salesjob.DocumentUpload;

import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.listeners.ImageCapturingCallBackListener;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;
import java.util.List;

public class StampedDocumentImgAdapter extends RecyclerView.Adapter<StampedDocumentImgAdapter.MyViewHolder> implements  CustomAlertDialog.OnAlertButtonClickListeners{

    private List<CaptureImageMerchandisingArrayList> captureImageMerchandisingArrayListList;
    private Context context;
    private String fromPage;
    ImageCapturingCallBackListener listener;

    public StampedDocumentImgAdapter(List<CaptureImageMerchandisingArrayList> captureImageMerchandisingArrayListList, Context context, String fromPage) {
        this.captureImageMerchandisingArrayListList = captureImageMerchandisingArrayListList;
        this.context = context;
        this.fromPage = fromPage;
        listener = (ImageCapturingCallBackListener) context;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_stamped_document_img_adapter2, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        try {
            CaptureImageMerchandisingArrayList captureImageMerchandisingArrayList = captureImageMerchandisingArrayListList.get(position);
            holder.iv_imageGallery.setImageBitmap(captureImageMerchandisingArrayList.getImage());

            if (fromPage.equals("customerOperation")) {
                holder.cvParent.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (position == captureImageMerchandisingArrayListList.size() - 1) {
                            listener.captureImage();
                        } else {
                            listener.showImage(position);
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
                        listener.showImage(position);
                    }
                });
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

    @Override
    public int getItemCount() {
        return captureImageMerchandisingArrayListList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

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
    public String BitMapToString(Bitmap bitmap){
        ByteArrayOutputStream baos=new  ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG,100, baos);
        byte [] b=baos.toByteArray();
        String temp= Base64.encodeToString(b, Base64.DEFAULT);
        return temp;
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

}
