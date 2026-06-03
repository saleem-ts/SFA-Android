package com.product.sfa.merchandisingothers.feedback;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CalendarView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class FeedbackHeaderAdapter extends RecyclerView.Adapter<FeedbackHeaderAdapter.ViewHolder>{

    private String copPage = "customerOperation";
    private String ahPage = "AH";
    private Context cContext;
    private ArrayList<FeedbackDataModel> dataModel;
    String fromPage;


    public FeedbackHeaderAdapter(Context cContext, ArrayList<FeedbackDataModel> dataModel) {
        this.cContext = cContext;
        this.dataModel = dataModel;
        this.fromPage = fromPage;
    }

    @NonNull
    @Override
    public FeedbackHeaderAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_feedback_header, parent, false);
        return new FeedbackHeaderAdapter.ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(FeedbackHeaderAdapter.ViewHolder holder, int position) {
        final FeedbackDataModel model = dataModel.get(position);
        holder.tvFeedbackcode.setText(model.getCfb_Number());
        holder.tvCus_name.setText(model.getUsr_Name());
        holder.tvfeedbacktype.setText(model.getCfb_FeedBack_Type());
        String type=model.getCfb_FeedBack_Type();
        if (type.equals("Product")) {
            holder.view3.setVisibility(View.VISIBLE);
            holder.view5.setVisibility(View.GONE);
        } else {
            holder.view5.setVisibility(View.VISIBLE);
            holder.view3.setVisibility(View.GONE);
        }

        holder.tvfeedbackDate.setText(model.getCreatedDate());
        String new_message=model.getMsg_rcd();
        if(new_message.equals("Y"))
        {
            holder.ivalert.setVisibility(View.VISIBLE);
        }
        else
        {
            holder.ivalert.setVisibility(View.GONE);

        }
        holder.rlHeader.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(cContext, FeedbackDetailActivity.class);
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
        TextView tvFeedbackcode, tvfeedbacktype, tvfeedbackDate,tvCus_name;
        RelativeLayout rlHeader;
        View view3,view5;
        ImageView ivalert;
        public ViewHolder(View view)
        {
            super(view);
            tvFeedbackcode = itemView.findViewById(R.id.tv_feedback_code);
            tvfeedbacktype = itemView.findViewById(R.id.tv_feedback_type);
            tvfeedbackDate = itemView.findViewById(R.id.tv_date);
            tvCus_name = itemView.findViewById(R.id.tv_feedback_cus_name);
            rlHeader = itemView.findViewById(R.id.rl_collection_details);
            ivalert = itemView.findViewById(R.id.iv_options_collection_adapter);
            view3 = itemView.findViewById(R.id.view3);
            view5 = itemView.findViewById(R.id.view5);
        }
    }
}
