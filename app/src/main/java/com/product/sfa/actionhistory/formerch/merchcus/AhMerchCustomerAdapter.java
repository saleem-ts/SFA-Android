package com.product.sfa.actionhistory.formerch.merchcus;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.AhCustomerListAdapter;
import com.product.sfa.actionhistory.Ah_Customer_Operation_Activity;
import com.product.sfa.actionhistory.formerch.AH_MerchCustomer_Operation_Activity;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class AhMerchCustomerAdapter extends RecyclerView.Adapter<AhMerchCustomerAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<CustomerVisitStatusDataModel> product_list;
    LanguageManager languageManager;


    public AhMerchCustomerAdapter(Context cContext, ArrayList<CustomerVisitStatusDataModel> product_list) {
        this.cContext = cContext;
        this.product_list = product_list;
        languageManager = new LanguageManager(cContext);

    }

    @NonNull
    @Override
    public AhMerchCustomerAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ah_customer_list_adapter, parent, false);
        return new AhMerchCustomerAdapter.ViewHolderCustomer(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull AhMerchCustomerAdapter.ViewHolderCustomer holder, int position) {

        final CustomerVisitStatusDataModel model = product_list.get(position);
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
        dateTimeModel.setFromFormat("yyyyMMdd HH:mm:ss");
        dateTimeModel.setToFormat("dd MMM yyyy");
        holder.tvDate.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel));
        DateTimeModel dateTimeModel2 = new DateTimeModel();
        dateTimeModel2.setValue(model.getCusStartDateTime());
        dateTimeModel2.setFromFormat("yyyyMMdd HH:mm:ss");
        dateTimeModel2.setToFormat("HH:mm");

        DateTimeModel dateTimeModel3 = new DateTimeModel();
        dateTimeModel3.setValue(model.getCusExitDateTime());
        dateTimeModel3.setFromFormat("yyyyMMdd HH:mm:ss");
        dateTimeModel3.setToFormat("HH:mm");

        holder.tvTime.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel2) + " - " + DateTimeUtils.parseTwoDateFormats(dateTimeModel3));

        SimpleDateFormat fromFormat = new SimpleDateFormat("yyyyMMdd HH:mm:ss", Locale.US);
        try {
            Date d1 = fromFormat.parse(model.getCusStartDateTime());
            Date d2 = fromFormat.parse(model.getCusExitDateTime());
            long difference_In_Time = d2.getTime() - d1.getTime();
            long difference_In_Minutes = (difference_In_Time / (1000 * 60)) % 60;
            long difference_In_Hours = (difference_In_Time / (1000 * 60 * 60)) % 24;

            holder.tvHrDuration.setText(String.valueOf(difference_In_Hours) +" hr(s) "+" "+String.valueOf(difference_In_Minutes) +" min(s)");
//            holder.tvDuration.setText(String.valueOf(difference_In_Minutes));

        }
        catch (Exception e) {
            holder.tvHrDuration.setText(" ..");
            Loggable.d("KPI", "TimeConvert Expc:: " + e + "  " + e.getLocalizedMessage());
        }


        holder.cv_customer_detail.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, AH_MerchCustomer_Operation_Activity.class);
            intent.putExtra("cus_id", model.getCusID());
            intent.putExtra("transaction_id", model.getTransactionID());
            intent.putExtra("cus_start_datetime", model.getCusStartDateTime());
            intent.putExtra("cus_end_datetime", model.getCusExitDateTime());
            intent.putExtra("customer_name", model.getCustName());
            intent.putExtra("customer_code", model.getCusCode());
            intent.putExtra("cus_Arabic", model.getCustNameArabic());
            cContext.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return product_list.size();
    }

    public void updateList(ArrayList<CustomerVisitStatusDataModel> list) {
        product_list = list;
        notifyDataSetChanged();

    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {


        TextView customer_alphabet,tvDuration,tvHrDuration;
        TextView customer_name;
        TextView customer_id, tv_seq_no;
        TextView tvDate, tvTime;
        CardView cv_customer_detail;
        RelativeLayout rl_inner;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            customer_alphabet = itemView.findViewById(R.id.tv_customer_alaphabet);
            customer_id = itemView.findViewById(R.id.tv_customer_id_profile);
            customer_name = itemView.findViewById(R.id.tv_customer_name_profile);
            cv_customer_detail = itemView.findViewById(R.id.cv_customer_detail_customer_list);
            tv_seq_no = itemView.findViewById(R.id.tv_seq_no);
            tvDate = itemView.findViewById(R.id.tv_date_ah_customer_list);
            tvTime = itemView.findViewById(R.id.tv_time_ah_customer_list);
//            tvDuration = itemView.findViewById(R.id.tv_duration_ah_customer_list);
            tvHrDuration = itemView.findViewById(R.id.tv_duration1_ah_customer_list);
        }
    }
}
