package com.product.sfa.actionhistory.ahfeedback;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.feedback.FeedbackDataModel;
import com.product.sfa.merchandisingothers.feedback.FeedbackDetailAdapter;
import com.product.sfa.utils.listeners.ImageCapturingCallBackListener;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHFeedbackDetailAdapter extends RecyclerView.Adapter<AHFeedbackDetailAdapter.ViewHolder> {

    private String copPage = "customerOperation";
    private String ahPage = "AH";
    private Context cContext;
    private ArrayList<FeedbackDataModel> dataModel;
    String fromPage,pdfUrl;
    ImageCapturingCallBackListener listener;


    public AHFeedbackDetailAdapter(Context cContext, ArrayList<FeedbackDataModel> dataModel ,String pdfurl) {
        this.cContext = cContext;
        this.dataModel = dataModel;
        this.fromPage = fromPage;
        this.pdfUrl = pdfUrl;
        this.listener = listener;
    }

    @NonNull
    @Override
    public AHFeedbackDetailAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_feedback_detail_new_ah, parent, false);
        return new AHFeedbackDetailAdapter.ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return 0;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(View view) {
            super(view);
        }
    }
}
