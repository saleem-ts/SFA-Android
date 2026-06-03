package com.product.sfa.merchandising.competitoractivities;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.List;

public class CompetitorActivityListAdapter extends RecyclerView.Adapter<CompetitorActivityListAdapter.MyViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private List<CompetitorActivitiesModel> competitorActivitiesModels;
    private Context context;
    private CompetitorListener listener;
    String fromPage;
    LanguageManager languageManager;
    Animation fadeInAnimation;


    public CompetitorActivityListAdapter(List<CompetitorActivitiesModel> competitorActivitiesModels, Context context,String fromPage) {
        this.competitorActivitiesModels = competitorActivitiesModels;
        this.context = context;
        this.listener = (CompetitorListener) context;
        this.fromPage = fromPage;
        languageManager = new LanguageManager(context);
        fadeInAnimation = AnimationUtils.loadAnimation(context, R.anim.dim_and_restore);

    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_competitor_activity_list, parent, false);
        MyViewHolder myViewHolder = new MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, @SuppressLint("RecyclerView") int position) {
        CompetitorActivitiesModel list = competitorActivitiesModels.get(position);
        try {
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
            //  if(languageManager.getLang().equals("en")){
            holder.competitorNameTv.setText(list.getCompetitorName());
            holder.activityNameTv.setText(list.getActivity());
            if (languageManager.getLang().equals("en"))
                holder.btnIconLetter.setText(String.valueOf(list.getCompetitorName().charAt(0)).toUpperCase());
            else {
                if (list.getCompetitorName().length() > 0) {
                    holder.btnIconLetter.setText(String.valueOf(list.getCompetitorName().charAt(0)).toUpperCase());
                }
            }

//    }
//            holder.competitorNameTv.setText(list.getCompetitorNameArabic());
//            holder.activityNameTv.setText(list.getActivityArabic());
//            holder.btnIconLetter.setText(String.valueOf(list.getCompetitorNameArabic().charAt(0)).toUpperCase());
//        }

            holder.rl_competitor_details.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    holder.rl_competitor_details.startAnimation(fadeInAnimation);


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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(context.getResources().getString(R.string.alert), fullMessage, context.getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public int getItemCount() {
        return competitorActivitiesModels.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView competitorNameTv;
        TextView activityNameTv,  tvCusName, tvDate, tvDivider, tvTime;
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

}