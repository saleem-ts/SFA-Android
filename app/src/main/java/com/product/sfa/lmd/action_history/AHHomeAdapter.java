package com.product.sfa.lmd.action_history;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.product.sfa.R;


import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;


import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.lmd.action_history.AHCustomerVist.AHCustomerVisitHomeActivity;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;


public class AHHomeAdapter extends RecyclerView.Adapter<AHHomeAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel> product_list;
    LanguageManager languageManager;


    public AHHomeAdapter(Context cContext, ArrayList<com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel> product_list) {
        this.cContext = cContext;
        this.product_list = product_list;
        languageManager = new LanguageManager(cContext);

    }

    @Override
    public AHHomeAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ah_home_adapter, parent, false);
        return new AHHomeAdapter.ViewHolderCustomer(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public void onBindViewHolder(AHHomeAdapter.@NonNull ViewHolderCustomer holder, int position) {

        final com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel model = product_list.get(position);
        if(languageManager.getLang().equals("en")) {
            if (model.getCustName().length() > 0) {
                holder.customer_alphabet.setText(String.valueOf(model.getCustName().charAt(0)).toUpperCase());
            }
            holder.customer_name.setText(model.getCustName());

        }else {
            if (model.getCustNameArabic().length() > 0) {
                holder.customer_alphabet.setText(String.valueOf(model.getCustNameArabic().charAt(0)).toUpperCase());
            }
            holder.customer_name.setText(model.getCustNameArabic());
        }
        holder.customer_id.setText(model.getCusCode());
        holder.tv_seq_no.setVisibility(View.GONE);

        DateTimeModel dateTimeModel = new DateTimeModel();
        dateTimeModel.setValue(model.getCusStartDateTime());
        dateTimeModel.setFromFormat("yyyyMMdd hh:mm:ss");
        dateTimeModel.setToFormat("dd MMM yyyy");
        holder.tvDate.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel));
        DateTimeModel dateTimeModel2 = new DateTimeModel();
        dateTimeModel2.setValue(model.getCusStartDateTime());
        dateTimeModel2.setFromFormat("yyyyMMdd hh:mm:ss");
        //dateTimeModel2.setToFormat("hh:mm");
        dateTimeModel2.setToFormat(DateTimeModel.HH_MM2);

        DateTimeModel dateTimeModel3 = new DateTimeModel();
        dateTimeModel3.setValue(model.getCusExitDateTime());
        dateTimeModel3.setFromFormat("yyyyMMdd hh:mm:ss");
        //dateTimeModel3.setToFormat("hh:mm");
        dateTimeModel3.setToFormat(DateTimeModel.HH_MM2);

        holder.tvTime.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel2) + " - " + DateTimeUtils.parseTwoDateFormats(dateTimeModel3));
        SimpleDateFormat fromFormat = new SimpleDateFormat("yyyyMMdd hh:mm:ss", Locale.US);
        try {
            Date d1 = fromFormat.parse(model.getCusStartDateTime());
            Date d2 = fromFormat.parse(model.getCusExitDateTime());
            long difference_In_Time = d2.getTime() - d1.getTime();
            long difference_In_Minutes = (difference_In_Time / (1000 * 60)) % 60;
            long difference_In_Hours = (difference_In_Time / (1000 * 60 * 60)) % 24;
//            long difference_In_Seconds = (difference_In_Time / 1000) % 60;

            holder.tvHrDuration.setText(String.valueOf(difference_In_Hours) +" hr(s) "+" "+String.valueOf(difference_In_Minutes) +" min(s)");

        }
        catch (Exception e) {
            holder.tvHrDuration.setText(" ..");
            Loggable.d("KPI", "TimeConvert Expc:: " + e + "  " + e.getLocalizedMessage());
        }


        holder.cv_customer_detail.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, AHCustomerVisitHomeActivity.class);
            intent.putExtra("cus_id", model.getCusID());
            intent.putExtra("transaction_id", model.getTransactionID());
            intent.putExtra("cus_start_datetime", model.getCusStartDateTime());
            intent.putExtra("cus_end_datetime", model.getCusExitDateTime());
            intent.putExtra("customer_name", model.getCustName());
            intent.putExtra("customer_nameArabic", model.getCustNameArabic());
            intent.putExtra("customer_code", model.getCusCode());
            intent.putExtra("cus_Arabic", model.getCustNameArabic());
            intent.putExtra("fromPage", "customer_visit");
            cContext.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return product_list.size();
    }

    public void updateList(ArrayList<com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel> list) {
        product_list = list;
        notifyDataSetChanged();

    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {


        TextView customer_alphabet,tvHrDuration;
        TextView customer_name;
        TextView customer_id, tv_seq_no;
        TextView tvDate, tvTime;
        CardView cv_customer_detail;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            customer_alphabet = itemView.findViewById(R.id.tv_customer_alaphabet);
            customer_id = itemView.findViewById(R.id.tv_customer_id_profile);
            customer_name = itemView.findViewById(R.id.tv_customer_name_profile);
            cv_customer_detail = itemView.findViewById(R.id.cv_customer_detail_customer_list);
            tv_seq_no = itemView.findViewById(R.id.tv_seq_no);
            tvDate = itemView.findViewById(R.id.tv_date_ah_customer_list);
            tvTime = itemView.findViewById(R.id.tv_time_ah_customer_list);
            tvHrDuration = itemView.findViewById(R.id.tv_duration1_ah_customer_list);
        }
    }
}