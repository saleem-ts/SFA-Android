package com.product.sfa.merchandisingothers.feedback;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.listeners.ImageCapturingCallBackListener;
import com.squareup.picasso.Picasso;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class FeedbackDetailAdapter extends RecyclerView.Adapter<FeedbackDetailAdapter.ViewHolder> {

    private String copPage = "customerOperation";
    private String ahPage = "AH";
    private Context cContext;
    private ArrayList<FeedbackDataModel> dataModel;
    String fromPage,pdfUrl;
    ImageCapturingCallBackListener listener;


    public FeedbackDetailAdapter(Context cContext, ArrayList<FeedbackDataModel> dataModel ,String pdfurl) {
        this.cContext = cContext;
        this.dataModel = dataModel;
        this.fromPage = fromPage;
        this.pdfUrl = pdfUrl;
        this.listener = listener;
    }

    @NonNull
    @Override
    public FeedbackDetailAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_feedback_detail_new, parent, false);
        return new FeedbackDetailAdapter.ViewHolder(view);

    }

    @Override
    public void onBindViewHolder( FeedbackDetailAdapter.ViewHolder holder, int position) {
        final FeedbackDataModel model = dataModel.get(position);

        String mode=model.getMode();
        if(mode.equals("0"))
        {
            holder.cvsender.setVisibility(View.GONE);
            holder.cvreceiver.setVisibility(View.VISIBLE);
            holder.tvfeedbackDate.setText(model.getMsg_createddate());
//            holder.tvattachDocument.setText(model.getFdm_Attachments());
            holder.tvmessage.setText(model.getFdm_Message());
            holder.tv_username.setText(model.getUsr_Name());
            String message = model.getFdm_Message();
            if(message.equals("0"))
        {
            holder.tvmessage.setVisibility(View.GONE);

        }
            String type = model.getMsg_type();
            if (type == null || type.isEmpty()) {
                // Hide both views if type is null or empty
                holder.LpoAttachment.setVisibility(View.GONE);
                holder.cvAttach.setVisibility(View.GONE);
            } else if (type.equals("IMG")) {
                // Show image attachment
                holder.LpoAttachment.setVisibility(View.VISIBLE);
                String imageUrl = model.getFdm_Attachments();  // Get the actual image URL from the model
                Picasso.get().load(imageUrl).into(holder.ivimgcapture);
                holder.LpoAttachment.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        // Get the actual image URL from the model
                        String imageUrl = model.getFdm_Attachments();

                        // Show the image in a full-screen dialog
                        showImageInDialog(cContext, imageUrl);
                    }
                });
//            Picasso.get().load(type).into(holder.ivimgcapture);
                holder.cvAttach.setVisibility(View.GONE);  // Hide the other view
            } else {
                // Show PDF attachment
                holder.LpoAttachment.setVisibility(View.GONE);
                holder.cvAttach.setVisibility(View.VISIBLE);
                String pdfUrl = model.getFdm_Attachments();
//                holder.tvattachDocument.setText(pdfUrl);

                holder.cvAttach.setOnClickListener(v -> {
                    openPdf(pdfUrl);
                });

            }
        }
        else
        {
            holder.cvreceiver.setVisibility(View.GONE);
            holder.cvsender.setVisibility(View.VISIBLE);
            holder.tvfeedbackDatesnd.setText(model.getMsg_createddate());
//            holder.tvattachDocumentsend.setText(model.getFdm_Attachments());
            holder.tvmessagesnd.setText(model.getFdm_Message());
            holder.tv_usernamesend.setText(model.getUsr_Name());
            String message = model.getFdm_Message();
            if(message.equals("0"))
            {
                holder.tvmessagesnd.setVisibility(View.GONE);

            }
            String type = model.getMsg_type();
            if (type == null || type.isEmpty()) {
                // Hide both views if type is null or empty
                holder.LpoAttachmentsender.setVisibility(View.GONE);
                holder.cvAttachsender.setVisibility(View.GONE);
            } else if (type.equals("IMG")) {
                // Show image attachment
                holder.LpoAttachmentsender.setVisibility(View.VISIBLE);
                String imageUrl = model.getFdm_Attachments();  // Get the actual image URL from the model
                Picasso.get().load(imageUrl).into(holder.ivimgcapturesend);
                holder.LpoAttachmentsender.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        // Get the actual image URL from the model
                        String imageUrl = model.getFdm_Attachments();

                        // Show the image in a full-screen dialog
                        showImageInDialog(cContext, imageUrl);
                    }
                });
//            Picasso.get().load(type).into(holder.ivimgcapture);
                holder.cvAttachsender.setVisibility(View.GONE);  // Hide the other view
            } else {
                // Show PDF attachment
                holder.LpoAttachmentsender.setVisibility(View.GONE);
                holder.cvAttachsender.setVisibility(View.VISIBLE);
                String pdfUrl = model.getFdm_Attachments();
//                holder.tvattachDocumentsend.setText(pdfUrl);

                holder.cvAttachsender.setOnClickListener(v -> {
                    openPdf(pdfUrl);
                });

            }

        }

//        holder.tvfeedbackDate.setText(model.getMsg_createddate());
//        holder.tvmessage.setText(model.getFdm_Message());
//        holder.tvattachDocument.setText(model.getFdm_Attachments());
//        holder.tv_username.setText(model.getUsr_Name());
//        String message = model.getFdm_Message();
//        if(message.equals("0"))
//        {
//            holder.tvmessage.setVisibility(View.GONE);
//
//        }
//

    }
    private void showImageInDialog(Context context, String imageUrl) {
        // Create a dialog with a full-screen style
        Dialog dialog = new Dialog(context, android.R.style.Theme_Black_NoTitleBar_Fullscreen);
        dialog.setContentView(R.layout.dialog_fullscreen_image);

        ImageView fullScreenImageView = dialog.findViewById(R.id.fullScreenImageView);

        // Load the image into the ImageView using Picasso
        Picasso.get().load(imageUrl).into(fullScreenImageView);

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




        private void openPdf(String pdfUrl) {
        if (URLUtil.isValidUrl(pdfUrl)) {
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(pdfUrl));
                intent.setPackage("com.google.android.apps.docs");  // Opens in Google Drive (if installed)
                cContext.startActivity(intent);  // Use context here to start the activity
            } catch (Exception e) {
                Toast.makeText(cContext, cContext.getResources().getString(R.string.Invalid_file_formate), Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(cContext, cContext.getResources().getString(R.string.Invalid_file_formate), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public int getItemCount() {

        return dataModel.size();
    }


    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tv_username, tvattachDocument, tvmessage, tvfeedbackDate;
        TextView tv_usernamesend, tvattachDocumentsend, tvmessagesnd, tvfeedbackDatesnd;
        CardView cvAttach,LpoAttachment;
        CardView cvAttachsender,LpoAttachmentsender,cvsender,cvreceiver;
        RelativeLayout ln_head;
        ImageView ivimgcapture,ivimgcapturesend;
        public ViewHolder(View view) {
            super(view);
            tvfeedbackDate = itemView.findViewById(R.id.tv_feedback_date);
            tvfeedbackDatesnd = itemView.findViewById(R.id.tv_feedback_date1);
            tvmessage = itemView.findViewById(R.id.tv_feedback_message);
            tvmessagesnd = itemView.findViewById(R.id.tv_feedback_message1);
            cvAttach = itemView.findViewById(R.id.cv_attach);
            cvAttachsender = itemView.findViewById(R.id.cv_attach1);
            cvsender = itemView.findViewById(R.id.cv_general_feedback1);
            cvreceiver = itemView.findViewById(R.id.cv_general_feedback);
            tvattachDocument = itemView.findViewById(R.id.tv_attachDocument);
            tvattachDocumentsend = itemView.findViewById(R.id.tv_attachDocument1);
            ivimgcapture = itemView.findViewById(R.id.iv_img_capture);
            ivimgcapturesend = itemView.findViewById(R.id.iv_img_capture1);
            LpoAttachment = itemView.findViewById(R.id.LpoAttachment);
            LpoAttachmentsender = itemView.findViewById(R.id.LpoAttachment1);
            tv_username = itemView.findViewById(R.id.tv_username);
            tv_usernamesend = itemView.findViewById(R.id.tv_username1);
            ln_head = itemView.findViewById(R.id.rl_collection_details);
        }
    }
}
