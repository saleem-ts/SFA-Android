package com.product.sfa.merchandisingothers.customerrequest.closedRequest;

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
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestDataModel;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTypeAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ClosedCustomerRequestAdapter extends  RecyclerView.Adapter<ClosedCustomerRequestAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<CustomerRequestDataModel> reqList;
//    String customer_id, transaction_id,fromPage;
    LanguageManager languageManager;
    Animation fadeInAnimation;
    String[] id,id2;

    public ClosedCustomerRequestAdapter(Context cContext, ArrayList<CustomerRequestDataModel> reqList){
        this.cContext=cContext;
        this.reqList=reqList;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
        NewRequestTypeAdapter.init(cContext);

    }

    @NonNull
    @Override
    public ClosedCustomerRequestAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_closed_customer_request, parent, false);
        return new ClosedCustomerRequestAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ClosedCustomerRequestAdapter.ViewHolderCustomer holder, int position) {
        final CustomerRequestDataModel model= reqList.get(position);
        holder.reqID.setText(model.getReq_code());
        if (languageManager.getLang().equals("en")) {
            holder.reqType.setText(NewRequestTypeAdapter.getSingleReqTypeName(model.getReq_type()));
        }else {
            holder.reqType.setText(NewRequestTypeAdapter.getSingleReqNameArabic(model.getReq_type()));
        }
        holder.date.setText(model.getDate());
        holder.status.setText(model.getStaus());
        holder.rlCusDetails.setVisibility(View.GONE);

        holder.reqAdapter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.reqAdapter.startAnimation(fadeInAnimation);
                id=model.getRei_image().split(",");
                id2=model.getReq_response_img().split(",");

                Intent intent = new Intent(cContext, ClosedRequestDetailActivity.class);

                intent.putExtra("req_id", model.getReq_code());
                intent.putExtra("req_type", model.getReq_type());
                intent.putExtra("date", model.getDate());
                intent.putExtra("status", model.getStaus());
                intent.putExtra("remark", model.getRemark());
                intent.putExtra("request_response", model.getReq_response_type());
                intent.putExtra("request_response_remark", model.getResponse_Remark());
                intent.putExtra("rei_image", id);
                intent.putExtra("req_res_img", id2);
                intent.putExtra("request_desc", model.getReq_desc());
//                if(fromPage.equals("kpi")){
//                    intent.putExtra("customer_id", model.getCustId());
//                }
//                else {
//                    intent.putExtra("customer_id", customer_id);
//                }
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage", fromPage);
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

