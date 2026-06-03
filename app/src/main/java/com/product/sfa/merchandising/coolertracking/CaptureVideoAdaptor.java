package com.product.sfa.merchandising.coolertracking;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.IOException;
import java.util.List;


public class CaptureVideoAdaptor extends RecyclerView.Adapter<CaptureVideoAdaptor.MyViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners{

    private List<CaptureVideoArrayList> captureImageArrayLists;
    private Context context;
    private int parentPos;
    CaptureImageListener listener;
    String fromPage;



    public CaptureVideoAdaptor(List<CaptureVideoArrayList> captureImageArrayLists, Context context, int parentPos, String fromPage) {
        this.captureImageArrayLists = captureImageArrayLists;
        this.context = context;
        this.parentPos = parentPos;
        this.listener = (CaptureImageListener) context;
        this.fromPage = fromPage;
    }
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adaptor_capture_video_merchandising, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        try {
            int size = captureImageArrayLists.size() - 1;
            CaptureVideoArrayList list = captureImageArrayLists.get(size - position);

            String videoPath = list.getVideoPath();
            if (videoPath == null || videoPath.isEmpty()) {
                // Show the dummy image if there's no video path
                Bitmap icon = BitmapFactory.decodeResource(context.getResources(), R.drawable.addvideo);
                holder.iv_imageGallery.setImageBitmap(icon);
            } else {
// Create a MediaMetadataRetriever to extract a frame from the video
                MediaMetadataRetriever retriever = new MediaMetadataRetriever();
                retriever.setDataSource(videoPath); // Set the video path

// Extract a frame (thumbnail) from the video at the start (time 0)
                Bitmap thumbnail = retriever.getFrameAtTime(0, MediaMetadataRetriever.OPTION_CLOSEST);

// Release the retriever to free up resources
                try {
                    retriever.release();
                } catch (IOException e) {
                    e.printStackTrace();
                }

// Now set the thumbnail as a bitmap in your ImageView
                holder.iv_imageGallery.setImageBitmap(thumbnail);
            }
            //  holder.iv_imageGallery.setImageBitmap(list.getVideoPath());
            holder.iv_imageGallery.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("surveyKpi")) {
                        listener.showImage(parentPos, size - position);
                    } else {
                        if (position == captureImageArrayLists.size() - 1) {
                            listener.captureVideo(parentPos, position);
                        } else {
                            listener.showVideo(parentPos, size - position);
                        }
                    }
                }
            });
            if (position == captureImageArrayLists.size() - 1) {
                holder.ivDelete.setVisibility(View.GONE);
            } else {
                holder.ivDelete.setVisibility(View.VISIBLE);
            }


            holder.ivDelete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.deleteVideo(parentPos, size - position);
                }
            });
            if (fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("surveyKpi")) {
                holder.ivDelete.setVisibility(View.GONE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(context.getResources().getString(R.string.alert), fullMessage, context.getResources().getString(R.string.ok), "", "");
        }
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
    public int getItemCount() {
        return captureImageArrayLists.size();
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


}
