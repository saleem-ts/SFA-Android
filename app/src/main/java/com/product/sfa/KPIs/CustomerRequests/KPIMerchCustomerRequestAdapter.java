package com.product.sfa.KPIs.CustomerRequests;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestDataModel;
import com.product.sfa.utils.datetime.DateTimeModel;

import org.jetbrains.annotations.NotNull;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;

public class KPIMerchCustomerRequestAdapter extends RecyclerView.Adapter<KPIMerchCustomerRequestAdapter.MyViewHolder>{
    private ArrayList<CustomerRequestDataModel> RequestArrayLists;
    private Context context;
    Animation fadeInAnimation;

    public KPIMerchCustomerRequestAdapter(Context context, ArrayList<CustomerRequestDataModel>RequestArrayLists) {
        this.RequestArrayLists = RequestArrayLists;
        this.context = context;
        fadeInAnimation = AnimationUtils.loadAnimation(context, R.anim.dim_and_restore);

    }

    @NonNull
    @NotNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_request_merch_adapter, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull MyViewHolder holder, int position) {
        final CustomerRequestDataModel model= RequestArrayLists.get(position);
        holder.reqID.setText(model.getReq_code());
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss-SSS", Locale.US);
        DateTimeModel dateTimeModel3 = new DateTimeModel();
        dateTimeModel3.setValue(model.getDate());
        dateTimeModel3.setFromFormat("yyyy-MM-dd-HH-mm-ss-SSS");
        dateTimeModel3.setToFormat("dd-MM-yyyy");
        DateTimeModel dateTimeModel4 = new DateTimeModel();
        dateTimeModel4.setValue(model.getDate());
        dateTimeModel4.setFromFormat("yyyy-MM-dd-HH-mm-ss-SSS");
        dateTimeModel4.setToFormat("HH:mm");
        //  holder.date.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel3) + " | " +DateTimeUtils.parseTwoDateFormats(dateTimeModel4));

        holder.reqType.setText(model.getReq_Name());
        holder.date.setText(model.getDate());
        holder.status.setText(model.getStaus());
        holder.reqAdapter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.reqAdapter.startAnimation(fadeInAnimation);
                Intent intent = new Intent(context,KPIRequestResponseActivity.class);
                intent.putExtra("req_id", model.getReq_ID());
                    intent.putExtra("customer_id", model.getCustId());
                intent.putExtra("transaction_id", model.getTransactionId());
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("status", model.getStaus());
                intent.putExtra("ReqCode", model.getReq_code());
                intent.putExtra("Date", model.getDate());

                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return RequestArrayLists.size();
    }
    public class MyViewHolder extends RecyclerView.ViewHolder {
        RelativeLayout reqAdapter,rlCusDetails;
        TextView reqID, reqName, date, reqType, status,tvCusCode,tvCusName;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            reqAdapter= itemView.findViewById(R.id.reqAdapter);
            reqID = itemView.findViewById(R.id.req_id);
            date = itemView.findViewById(R.id.date);
            reqType = itemView.findViewById(R.id.requestType);
            status = itemView.findViewById(R.id.status);
            tvCusCode = itemView.findViewById(R.id.request_adapter_cus_code);
            tvCusName = itemView.findViewById(R.id.request_adapter_cus_name);
            rlCusDetails = itemView.findViewById(R.id.rl_cus_details_request_adapter);

        }
    }

    public void updateList(ArrayList<CustomerRequestDataModel> list) {
        RequestArrayLists = list;
        notifyDataSetChanged();

    }

}
