package com.product.sfa.merchandisingothers.customerrequest;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTypeAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;

public class CustomerRequestAdapter extends  RecyclerView.Adapter<CustomerRequestAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<CustomerRequestDataModel> reqList;
    String customer_id, transaction_id,fromPage;
    LanguageManager languageManager;
    Animation fadeInAnimation;

    public CustomerRequestAdapter(Context cContext, ArrayList<CustomerRequestDataModel> reqList, String customer_id,String fromPage){
        this.cContext=cContext;
        this.reqList=reqList;
        this.customer_id=customer_id;
        this.fromPage=fromPage;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
        NewRequestTypeAdapter.init(cContext);

    }

    @Override
    public CustomerRequestAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_customer_request, parent, false);
        return new CustomerRequestAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull CustomerRequestAdapter.ViewHolderCustomer holder, int position) {
        final CustomerRequestDataModel model= reqList.get(position);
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

        if (languageManager.getLang().equals("en")){
            holder.reqType.setText(NewRequestTypeAdapter.getSingleReqTypeName(model.getReq_ID()));}
        else{
            holder.reqType.setText(NewRequestTypeAdapter.getSingleReqNameArabic(model.getReq_ID()));
        }
        holder.date.setText(model.getDate());
        if (model.getStaus().equals(cContext.getResources().getString(R.string.Responded))){
            holder.status.setText(model.getReq_response());
        }
        else
        {
            holder.status.setText(model.getStaus());
        }
        if(fromPage.equals("kpi") || fromPage.equals("ahHome")){
            holder.rlCusDetails.setVisibility(View.VISIBLE);
            holder.tvCusName.setText(model.getCusName());
            holder.tvCusCode.setText(model.getCusCode());
            holder.rlCusDetails.setVisibility(View.GONE);

        }
        else {
            holder.rlCusDetails.setVisibility(View.GONE);
        }
        holder.reqAdapter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.reqAdapter.startAnimation(fadeInAnimation);


                Intent intent = new Intent(cContext, NewRequestResponseActivity.class);

                intent.putExtra("req_id", model.getReq_code());
                if(fromPage.equals("kpi")){
                    intent.putExtra("customer_id", model.getCustId());
                }
                else {
                    intent.putExtra("customer_id", customer_id);
                }
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", fromPage);
                cContext.startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return reqList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        RelativeLayout reqAdapter,rlCusDetails;
        TextView reqID, reqName, date, reqType, status,tvCusCode,tvCusName;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            reqAdapter= itemView.findViewById(R.id.reqAdapter);
            reqID = itemView.findViewById(R.id.req_id);
            date = itemView.findViewById(R.id.date);
            reqType = itemView.findViewById(R.id.requestType);
            status = itemView.findViewById(R.id.status);
            languageManager = new LanguageManager(cContext);
            tvCusCode = itemView.findViewById(R.id.request_adapter_cus_code);
            tvCusName = itemView.findViewById(R.id.request_adapter_cus_name);
            rlCusDetails = itemView.findViewById(R.id.rl_cus_details_request_adapter);

        }
    }

    public void updateList(ArrayList<CustomerRequestDataModel> list) {
        reqList = list;
        notifyDataSetChanged();

    }

}

