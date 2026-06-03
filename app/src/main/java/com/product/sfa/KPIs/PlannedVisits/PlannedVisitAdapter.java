package com.product.sfa.KPIs.PlannedVisits;


import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import com.product.sfa.KPIs.PlannedVisits.visiteddetail.VisitedDetailActivity;
import com.product.sfa.R;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class PlannedVisitAdapter extends  RecyclerView.Adapter<PlannedVisitAdapter.MyViewHolder>  {

    private  ArrayList<CustomerVisitStatusDataModel> customerVisitStatusDataModels;
    private Context context;
    LanguageManager languageManager;
    Animation fadeInAnimation;


    public PlannedVisitAdapter(Context context, java.util.ArrayList<CustomerVisitStatusDataModel> customerVisitStatusDataModels) {
        this.customerVisitStatusDataModels = customerVisitStatusDataModels;
        this.context = context;
        languageManager = new LanguageManager(context);
        fadeInAnimation= AnimationUtils.loadAnimation(context,R.anim.dim_and_restore);
        CustomerVisitStatusTableAdapter.init(context);


    }

    @Override
    public PlannedVisitAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_planned_visit, parent, false);
        return new PlannedVisitAdapter.MyViewHolder(view);
    }
    @Override
    public void onBindViewHolder( PlannedVisitAdapter.MyViewHolder holder, int position) {
        final CustomerVisitStatusDataModel model = customerVisitStatusDataModels.get(position);
        if(languageManager.getLang().equals("en")) {
            holder.tvCusName.setText(model.getCustName());
            if (model.getCustName().length() > 0) {
                holder.customer_alphabet.setText(String.valueOf(model.getCustName().charAt(0)).toUpperCase());
            }
        }else {
            holder.tvCusName.setText(model.getCustNameArabic());
            if (model.getCustNameArabic().length() > 0) {
                holder.customer_alphabet.setText(String.valueOf(model.getCustNameArabic().charAt(0)).toUpperCase());
            }
        }
        holder.tvCusCode.setText(model.getCusCode());
        holder.tvSeqNo.setText(model.getSeqNo());
        holder.tvVisitCount.setText(model.getCustvisitcount());

//        String flag = CustomerVisitStatusTableAdapter.getSingleExitStatus(model.getCusID());
        if (model.getCusExitStatus().equals("Visited")) {
            holder.ivChecked.setVisibility(View.VISIBLE);
        }
        else {
            holder.ivChecked.setVisibility(View.GONE);
        }

        holder.cvParent.setOnClickListener(view -> {
                    holder.cvParent.startAnimation(fadeInAnimation);
                    if(model.getCusExitStatus().equals("Visited")){
                        //if (flag.equals("Y")) {
                            Intent intent = new Intent(context, VisitedDetailActivity.class);
                            intent.putExtra("cusId", model.getCusID());
                            context.startActivity(intent);
                        //}
                    }
                });



//        DateTimeModel dateTimeModel = new DateTimeModel();
//        dateTimeModel.setValue(model.getCusStartDateTime());
//        dateTimeModel.setFromFormat("yyyyMMdd hh:mm:ss");
//        dateTimeModel.setToFormat("dd MMM yyyy");
//        holder.tvDate.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel));
//
//        DateTimeModel dateTimeModel2 = new DateTimeModel();
//        dateTimeModel2.setValue(model.getCusStartDateTime());
//        dateTimeModel2.setFromFormat("yyyyMMdd hh:mm:ss");
//        dateTimeModel2.setToFormat("hh:mm");
//
//        holder.tvStartTime.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel2));

//
//        SimpleDateFormat fromFormat = new SimpleDateFormat("yyyyMMdd hh:mm:ss", Locale.US);
//        try {
//
//            DateTimeModel dateTimeModel3 = new DateTimeModel();
//            dateTimeModel3.setValue(model.getCusExitDateTime());
//            dateTimeModel3.setFromFormat("yyyyMMdd hh:mm:ss");
//            dateTimeModel3.setToFormat("hh:mm");
//
//            holder.tvEndTime.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel3));
//            Date d1 = fromFormat.parse(model.getCusStartDateTime());
//            Date d2 = fromFormat.parse(model.getCusExitDateTime());
//            long difference_In_Time = d2.getTime() - d1.getTime();
//            long difference_In_Minutes = (difference_In_Time / (1000 * 60)) % 60;
//            long difference_In_Hours = (difference_In_Time / (1000 * 60 * 60)) % 24;
//
//            holder.tvHrDuration.setText(String.valueOf(difference_In_Hours) +" hr(s) "+" "+String.valueOf(difference_In_Minutes) +" min(s)");
//
//        }
//        catch (Exception e) {
//            holder.tvHrDuration.setText(" ..");
//            Loggable.d("KPI", "TimeConvert Expc:: " + e + "  " + e.getLocalizedMessage());
//        }

    }

    @Override
    public int getItemCount() {
        return customerVisitStatusDataModels.size();
    }

    public void updateList(ArrayList<CustomerVisitStatusDataModel> list) {
        customerVisitStatusDataModels = list;
        notifyDataSetChanged();

    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvCusCode, tvCusName, tvStartTime, tvEndTime, tvDate,tvSeqNo,tvHrDuration,tvVisitCount,customer_alphabet;
        ImageView ivChecked;
        CardView cvParent;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCusCode = itemView.findViewById(R.id.tv_customer_id_profile_planned_visit);
            tvCusName= itemView.findViewById(R.id.tv_customer_name_planned_Visit);
            tvDate= itemView.findViewById(R.id.tv_date_planned_visit);
            tvStartTime= itemView.findViewById(R.id.tv_start_time_planned_visit);
            tvEndTime= itemView.findViewById(R.id.tv_end_time_planned_visit);
            ivChecked= itemView.findViewById(R.id.iv_done_planned_visit);
            cvParent= itemView.findViewById(R.id.cv_planned_visit);
            tvSeqNo= itemView.findViewById(R.id.tv_seq_no_planned_visit);
            tvHrDuration= itemView.findViewById(R.id.tv_duration1_planned_visit);
            tvVisitCount= itemView.findViewById(R.id.tv_visit_count);
            customer_alphabet= itemView.findViewById(R.id.tv_customer_alaphabet_planned_visit);


        }
    }
}