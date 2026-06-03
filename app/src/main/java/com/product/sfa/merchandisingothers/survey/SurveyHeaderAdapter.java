package com.product.sfa.merchandisingothers.survey;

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
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class SurveyHeaderAdapter extends RecyclerView.Adapter<SurveyHeaderAdapter.ViewHolder>{

    private String copPage = "customerOperation";
    private String ahPage = "AH";
    private Context cContext;
    private ArrayList<SurveyHeaderArrayList> dataModel;
    String fromPage;


    public SurveyHeaderAdapter(Context cContext, ArrayList<SurveyHeaderArrayList> dataModel, String fromPage) {
        this.cContext = cContext;
        this.dataModel = dataModel;
        this.fromPage = fromPage;
    }

    @Override
    public SurveyHeaderAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_survey_header, parent, false);
        return new SurveyHeaderAdapter.ViewHolder(view);

    }


    @Override
    public void onBindViewHolder(SurveyHeaderAdapter.@NonNull ViewHolder holder, int position) {

        final SurveyHeaderArrayList model = dataModel.get(position);

        if ( fromPage.equals("ahHome")){
            holder.tvCusID.setText(model.getCusCode());
            holder.tvCusName.setText(model.getCusName());
        }
        else{
            holder.tvCusID.setVisibility(View.GONE);
            holder.tvCusName.setVisibility(View.GONE);
        }
        holder.tvSurveyName.setText(model.getSrm_name());
        if(fromPage.equals(copPage)) {
            if (model.getIsDone().equals("Y")) {
                DateTimeModel dateTimeModel = new DateTimeModel();
                dateTimeModel.setValue(model.getDate());
                dateTimeModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                dateTimeModel.setToFormat("dd MMM yyyy");
                DateTimeModel dateTimeModel2 = new DateTimeModel();
                dateTimeModel2.setValue(model.getTime());
                dateTimeModel2.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                dateTimeModel2.setToFormat("HH.mm");
                holder.ivDone.setVisibility(View.VISIBLE);
                holder.ivDone.setImageDrawable(cContext.getResources().getDrawable(R.drawable.done));
                holder.tvDate.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel));
                holder.tvTime.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel2));
                holder.tvDate.setVisibility(View.VISIBLE);
                holder.tvTime.setVisibility(View.VISIBLE);
                holder.tvDivider.setVisibility(View.VISIBLE);
                holder.tvCusID.setVisibility(View.GONE);
                holder.tvCusName.setVisibility(View.GONE);
            } else {
                if(model.getCrs_MandColumns().equals("Y")){
                    holder.ivDone.setVisibility(View.VISIBLE);
                    holder.ivDone.setImageDrawable(cContext.getResources().getDrawable(R.drawable.mandatory));
                }else{
//                    holder.ivDone.setVisibility(View.INVISIBLE);
                }
                holder.tvDate.setVisibility(View.GONE);
                holder.tvTime.setVisibility(View.GONE);
                holder.tvDivider.setVisibility(View.GONE);

            }
        }else{
            DateTimeModel dateTimeModel = new DateTimeModel();
            dateTimeModel.setValue(model.getDate());
            dateTimeModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
            dateTimeModel.setToFormat("dd MMM yyyy");

            DateTimeModel dateTimeModel2 = new DateTimeModel();
            dateTimeModel2.setValue(model.getTime());
            dateTimeModel2.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
            dateTimeModel2.setToFormat("HH.mm");
            holder.ivDone.setVisibility(View.INVISIBLE);
            holder.tvDate.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel));
            holder.tvTime.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel2));
            holder.tvDate.setVisibility(View.VISIBLE);
            holder.tvTime.setVisibility(View.VISIBLE);
            holder.tvDivider.setVisibility(View.VISIBLE);
        }

        holder.relParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(cContext, DynamicSurveyActivity.class);
                intent.putExtra("customer_id", model.getCustomer_id());
                intent.putExtra("transaction_id", model.getTransaction_id());
                intent.putExtra("fromPage", fromPage);
                intent.putExtra("srm_id", model.getSrmID());
                intent.putExtra("SurveyNumber", model.getSurveyNumber());
                cContext.startActivity(intent);

            }
        });
    }

    @Override
    public int getItemCount() {
        return dataModel.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {


        TextView tvDate,tvTime, tvSurveyName,tvDivider, tvCusID,tvCusName;
        RelativeLayout relParent;
        ImageView ivDone;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvDate = itemView.findViewById(R.id.tv_sh_date_adapter);
            tvTime = itemView.findViewById(R.id.tv_sh_time_adapter);
            tvSurveyName = itemView.findViewById(R.id.tv_sh_name_adapter);
            relParent = itemView.findViewById(R.id.rl_survey_header_adapter);
            ivDone = itemView.findViewById(R.id.iv_sh_tick);
            tvDivider = itemView.findViewById(R.id.tv_divider_sh2);
            tvDivider = itemView.findViewById(R.id.tv_divider_sh2);
            tvCusID = itemView.findViewById(R.id.tv_cus_id_adapter);
            tvCusName = itemView.findViewById(R.id.tv_cus_name_adapter);

        }
    }

    public void updateList(ArrayList<SurveyHeaderArrayList> list) {
        dataModel = list;
        notifyDataSetChanged();

    }
}
