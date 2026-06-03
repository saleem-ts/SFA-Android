package com.product.sfa.actionhistory.ahcompetitor;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandising.competitoractivities.CompetitorActivitiesActivity;
import com.product.sfa.merchandising.competitoractivities.CompetitorActivitiesModel;
import com.product.sfa.merchandising.competitoractivities.CompetitorActivityListAdapter;
import com.product.sfa.merchandising.competitoractivities.CompetitorListener;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;

import java.util.List;

public class AHCompetitorActivitiesListAdapter extends RecyclerView.Adapter<AHCompetitorActivitiesListAdapter.MyViewHolder> {
    private List<CompetitorActivitiesModel> competitorActivitiesModels;
    private Context context;
    private CompetitorListener listener;
    String fromPage;
    LanguageManager languageManager;

    public AHCompetitorActivitiesListAdapter(List<CompetitorActivitiesModel> competitorActivitiesModels, Context context, String fromPage) {
        this.competitorActivitiesModels = competitorActivitiesModels;
        this.context = context;
        this.listener = (CompetitorListener) context;
        this.fromPage = fromPage;
        languageManager = new LanguageManager(context);
    }

    @NonNull
    @Override
    public AHCompetitorActivitiesListAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_competitor_activity_ah_list, parent, false);
        AHCompetitorActivitiesListAdapter.MyViewHolder myViewHolder = new AHCompetitorActivitiesListAdapter.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull AHCompetitorActivitiesListAdapter.MyViewHolder holder, @SuppressLint("RecyclerView") int position) {
        CompetitorActivitiesModel list = competitorActivitiesModels.get(position);
        DateTimeModel dateTimeModel = new DateTimeModel();
        dateTimeModel.setValue(list.getDate());
        dateTimeModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
        dateTimeModel.setToFormat("dd MMM yyyy");

        DateTimeModel dateTimeModel2 = new DateTimeModel();
        dateTimeModel2.setValue(list.getTime());
        dateTimeModel2.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
        dateTimeModel2.setToFormat("HH:mm");
        if (fromPage.equals("ahHome") || fromPage.equals("kpi")) {
            holder.iv_cancel.setVisibility(View.GONE);
            holder.tvDate.setVisibility(View.VISIBLE);
            holder.tvTime.setVisibility(View.VISIBLE);
            holder.tvDate.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel));
            holder.tvTime.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel2));
            holder.tvCusName.setText(list.getCusCode() + "-" + list.getCusName());
            holder.tvTransId.setText(list.getTransactionID());

        } else if (fromPage.equals("customerOperation")) {
            holder.iv_cancel.setVisibility(View.VISIBLE);
            holder.tvDate.setVisibility(View.GONE);
            holder.tvTime.setVisibility(View.GONE);
            holder.tvCusName.setVisibility(View.GONE);
            holder.tvDivider.setVisibility(View.GONE);
        } else {
            holder.tvDate.setVisibility(View.GONE);
            holder.tvTime.setVisibility(View.GONE);
            holder.tvCusName.setVisibility(View.GONE);
            holder.tvDivider.setVisibility(View.GONE);
            holder.iv_cancel.setVisibility(View.GONE);
        }
        holder.competitorNameTv.setText(list.getCompetitorName());
        holder.activityNameTv.setText(list.getActivity());
        holder.btnIconLetter.setText(String.valueOf(list.getCompetitorName().charAt(0)).toUpperCase());

        holder.rl_competitor_details.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, CompetitorActivitiesActivity.class);
                intent.putExtra("id", String.valueOf(list.getId()));
                intent.putExtra("customer_id", list.getCustID());
                intent.putExtra("transaction_id", list.getTransactionID());
                intent.putExtra("fromPage", fromPage);
                intent.putExtra("isEdit", true);
                context.startActivity(intent);
            }
        });
        holder.iv_cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.delete(position);
            }
        });
        if (fromPage.equals("ah") || fromPage.equals("ahHome")) {
            holder.iv_cancel.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return competitorActivitiesModels.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView competitorNameTv;
        TextView activityNameTv, tvCusName, tvDate, tvDivider, tvTime,tvTransId;
        Button btnIconLetter;
        RelativeLayout rl_competitor_details;
        ImageView iv_cancel;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            competitorNameTv = itemView.findViewById(R.id.tv_competitor_name);
            activityNameTv = itemView.findViewById(R.id.tv_activity);
            btnIconLetter = itemView.findViewById(R.id.btn_customer_icon);
            rl_competitor_details = itemView.findViewById(R.id.rl_competitor_details);
            iv_cancel = itemView.findViewById(R.id.iv_delete_competitor);
            tvCusName = itemView.findViewById(R.id.tv_customer_name);
            tvDate = itemView.findViewById(R.id.tv_sh_date_adapter);
            tvTime = itemView.findViewById(R.id.tv_sh_time_adapter);
            tvDivider = itemView.findViewById(R.id.tv_divider_sh2);
            tvTransId = itemView.findViewById(R.id.tv_trans_id);
        }
    }
}