package com.product.sfa.actionhistory.ahfeedback;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.feedback.FeedbackDetailActivity;

import java.util.ArrayList;

public class AHFeedbackHeaderAdapter extends RecyclerView.Adapter<AHFeedbackHeaderAdapter.ViewHolder>{
    private String copPage = "customerOperation";
    private String ahPage = "AH";
    private Context cContext;
    private ArrayList<ActionHistoryDataModel> dataModel;
    String fromPage;


    public AHFeedbackHeaderAdapter(Context cContext, ArrayList<ActionHistoryDataModel> dataModel) {
        this.cContext = cContext;
        this.dataModel = dataModel;
        this.fromPage = fromPage;
    }
    @Override
    public AHFeedbackHeaderAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_ah_feedback_header, parent, false);
        return new AHFeedbackHeaderAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AHFeedbackHeaderAdapter.ViewHolder holder, int position) {
        final ActionHistoryDataModel model = dataModel.get(position);
        holder.tvFeedbackcode.setText(model.getCfb_Number());
        holder.tvcuscode.setText(model.getCus_Code());
        holder.tvcusname.setText(model.getCus_Name());
        holder.tvfeedbacktype.setText(model.getCfb_FeedBack_Type());
        String type=model.getCfb_FeedBack_Type();
        if (type.equals("Product")) {
            holder.view3.setVisibility(View.VISIBLE);
            holder.view5.setVisibility(View.GONE);
        } else {
            holder.view5.setVisibility(View.VISIBLE);
            holder.view3.setVisibility(View.GONE);
        }

        holder.tvfeedbackDate.setText(model.getDate());
        holder.rlHeader.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(cContext, AHFeedbackDetailActivity.class);
                intent.putExtra("cfb_ID", model.cfb_ID);
                intent.putExtra("fedback_type", model.getCfb_FeedBack_Type());
                intent.putExtra("cfb_number", model.getCfb_Number());

                cContext.startActivity(intent);

            }
        });
    }

    @Override
    public int getItemCount() {
        return dataModel.size();
    }
    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvFeedbackcode, tvfeedbacktype, tvfeedbackDate,tvcuscode,tvcusname;
        RelativeLayout rlHeader;
        View view3,view5;
        ImageView ivalert;
        public ViewHolder(View view)
        {
            super(view);
            tvFeedbackcode = itemView.findViewById(R.id.tv_feedback_code);
            tvfeedbacktype = itemView.findViewById(R.id.tv_feedback_type);
            tvfeedbackDate = itemView.findViewById(R.id.tv_date);
            tvcuscode = itemView.findViewById(R.id.tv_cus_code);
            tvcusname = itemView.findViewById(R.id.tv_cus_name);
            rlHeader = itemView.findViewById(R.id.rl_collection_details);
            view3 = itemView.findViewById(R.id.view3);
            view5 = itemView.findViewById(R.id.view5);
        }
    }
    public void updateList(ArrayList<ActionHistoryDataModel> list){
        dataModel = list;
        notifyDataSetChanged();

    }
}
