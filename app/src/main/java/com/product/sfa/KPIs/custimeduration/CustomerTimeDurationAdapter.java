package com.product.sfa.KPIs.custimeduration;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class CustomerTimeDurationAdapter extends  RecyclerView.Adapter<CustomerTimeDurationAdapter.MyViewHolder> {

    private ArrayList<CustomerVisitStatusDataModel> customerVisitStatusDataModels;
    private Context context;
    LanguageManager languageManager;


    public CustomerTimeDurationAdapter(Context context, java.util.ArrayList<CustomerVisitStatusDataModel> customerVisitStatusDataModels) {
        this.customerVisitStatusDataModels = customerVisitStatusDataModels;
        this.context = context;
        languageManager = new LanguageManager(context);
    }
    @NonNull
    @Override
    public CustomerTimeDurationAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_time_duration_adapter, parent, false);
        return new CustomerTimeDurationAdapter.MyViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull CustomerTimeDurationAdapter.MyViewHolder holder, int position) {
        try{
        final CustomerVisitStatusDataModel model = customerVisitStatusDataModels.get(position);
        if (languageManager.getLang().equals("en")){
        holder.tvCusName.setText(model.getCustName());}
        else{
            holder.tvCusName.setText(model.getCustNameArabic());
        }
        holder.tvCusCode.setText(model.getCusCode());
//        DateTimeModel dateTimeModel = new DateTimeModel();
//        dateTimeModel.setValue(model.getCusStartDateTime());
//        dateTimeModel.setFromFormat("yyyyMMdd HH:mm:ss");
//        dateTimeModel.setToFormat("dd MMM yyyy");
//        holder.tvDate.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel));
        holder.tvDate.setText(model.getCreated_start_date());

//        DateTimeModel dateTimeModel2 = new DateTimeModel();
//        dateTimeModel2.setValue(model.getCusStartDateTime());
//        dateTimeModel2.setFromFormat("yyyyMMdd HH:mm:ss");
//        dateTimeModel2.setToFormat("HH:mm");

        holder.tvStartTime.setText(model.getStartTime());
        holder.tvEndTime.setText(model.getEndTime());
        holder.tvHrDuration.setText(model.getDuration());


//        SimpleDateFormat fromFormat = new SimpleDateFormat("yyyyMMdd HH:mm:ss", Locale.US);
//        try {
//
//            DateTimeModel dateTimeModel3 = new DateTimeModel();
//            dateTimeModel3.setValue(model.getCusExitDateTime());
//            dateTimeModel3.setFromFormat("yyyyMMdd HH:mm:ss");
//            dateTimeModel3.setToFormat("HH:mm");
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
        } catch (Exception ex) {
            ex.printStackTrace();
             }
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

        TextView tvCusCode, tvCusName, tvStartTime, tvEndTime, tvDate,tvSeqNo,tvHrDuration;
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


        }
    }
}