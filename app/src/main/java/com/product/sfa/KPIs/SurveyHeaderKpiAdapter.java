package com.product.sfa.KPIs;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.survey.DynamicSurveyActivity;
import com.product.sfa.merchandisingothers.survey.SurveyHeaderArrayList;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;

import java.util.ArrayList;

public class SurveyHeaderKpiAdapter  extends RecyclerView.Adapter<SurveyHeaderKpiAdapter.ViewHolder>{

    private Context cContext;
    private ArrayList<SurveyHeaderArrayList> dataModel;


    public SurveyHeaderKpiAdapter(Context cContext, ArrayList<SurveyHeaderArrayList> dataModel) {
        this.cContext = cContext;
        this.dataModel = dataModel;
    }

    @NonNull
    @Override
    public SurveyHeaderKpiAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_survey_header_kpi, parent, false);
        return new SurveyHeaderKpiAdapter.ViewHolder(view);

    }


    @Override
    public void onBindViewHolder(@NonNull SurveyHeaderKpiAdapter.ViewHolder holder, int position) {

        final SurveyHeaderArrayList model = dataModel.get(position);


        holder.tvSurveyName.setText(model.getSrm_name());
        holder.tvCusName.setText(model.getCusName());
        holder.tvCusCode.setText(model.getCusCode()+" - ");
        DateTimeModel dateTimeModel = new DateTimeModel();
        dateTimeModel.setValue(model.getDate());
        dateTimeModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
        dateTimeModel.setToFormat("dd MMM yyyy");

        DateTimeModel dateTimeModel2 = new DateTimeModel();
        dateTimeModel2.setValue(model.getTime());
        dateTimeModel2.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
        dateTimeModel2.setToFormat("HH:mm");
        holder.ivDone.setVisibility(View.INVISIBLE);
        holder.tvDate.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel));
        holder.tvTime.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel2));
        holder.tvDate.setVisibility(View.VISIBLE);
        holder.tvTime.setVisibility(View.VISIBLE);
        holder.tvDivider.setVisibility(View.VISIBLE);

        holder.relParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(cContext, DynamicSurveyActivity.class);
                intent.putExtra("customer_id", model.getCustomer_id());
                intent.putExtra("transaction_id", model.getTransaction_id());
                intent.putExtra("srm_id", model.getSrmID());
                intent.putExtra("fromPage", "surveyKpi");
                cContext.startActivity(intent);

            }
        });
    }

    @Override
    public int getItemCount() {
        return dataModel.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {


        TextView tvDate,tvTime, tvSurveyName,tvDivider,tvCusName,tvCusCode;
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
            tvCusName = itemView.findViewById(R.id.tv_customer_name);
            tvCusCode = itemView.findViewById(R.id.tv_customer_code);

        }
    }

    public void updateList(ArrayList<SurveyHeaderArrayList> list) {
        dataModel = list;
        notifyDataSetChanged();

    }
}
