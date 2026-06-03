package com.product.sfa.fieldservice.servicerequest.previousrequest;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.fieldservice.servicerequest.servicerequestdetail.ServiceRequestHeaderModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class PreviousServiceRequestAdapter extends RecyclerView.Adapter<PreviousServiceRequestAdapter.ViewHolder>{
    private ArrayList<ServiceRequestHeaderModel> serviceRequestHeaderModel;
    Context mContext;

    public PreviousServiceRequestAdapter(ArrayList<ServiceRequestHeaderModel>serviceRequestHeaderModel,Context mContext){
        this.serviceRequestHeaderModel=serviceRequestHeaderModel;
        this.mContext=mContext;
    }
    @Override
    public PreviousServiceRequestAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view= LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_previous_header_request_adapter,parent,false);
        return new  PreviousServiceRequestAdapter.ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(PreviousServiceRequestAdapter.@NonNull ViewHolder holder, int position) {
        ServiceRequestHeaderModel list = serviceRequestHeaderModel.get(position);

        holder.uniqueid.setText(list.getReqCode());
        holder.serialnumber.setText(list.getSerialNum()+" - "+list.getAsset_code());
        if (list.getActualStartTime().equals(""))
            holder.date.setVisibility(View.GONE);
        else
            holder.date.setText(R.string.act_colon+list.getActualStartTime()+" | "+list.getAct_Duration());
        holder.estimateDate.setText(R.string.exp_colon+list.getEstimateStartTime()+" | "+list.getDuration());
        holder.customerDetail.setText(list.getCusCode()+" - "+list.getCusName());

        if(list.getStatus().equals("AS")){
            holder.tvStatus.setText(mContext.getResources().getString(R.string.assigned));
        }else if(list.getStatus().equals("AT")){
            holder.tvStatus.setText(mContext.getResources().getString(R.string.action_taken));
        }else if(list.getStatus().equals("RP")){
            holder.tvStatus.setText(mContext.getResources().getString(R.string.Responded));
        }else if(list.getStatus().equals("OP")){
            holder.tvStatus.setText(mContext.getResources().getString(R.string.open));
        }
        else if(list.getStatus().equals("RS")){
            holder.tvStatus.setText(mContext.getResources().getString(R.string.resolved));
        }

//        DateTimeModel model1 = new DateTimeModel();
//        model1.setValue(list.getDate());
//        model1.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
//        model1.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM);
//        holder.date.setText(DateTimeUtils.parseTwoDateFormats(model1));

        holder.rlParent.setOnClickListener(view -> {
            Intent intent = new Intent(mContext, ServiceRequestPreviousDetailActivity.class);
            intent.putExtra("jobId",list.getServiceJobId());
            intent.putExtra("statuss",list.getStatus());
            intent.putExtra("reqCode",list.getReqCode());

            intent.putExtra("Asset",list.getSerialNum()+" - "+list.getAsset_code());
            if (list.getActualStartTime().equals(""))
                intent.putExtra("Act","");
            else
                intent.putExtra("Act","Act : "+list.getActualStartTime()+" | "+list.getAct_Duration());
            intent.putExtra("Exp","Exp : "+list.getEstimateStartTime()+" | "+list.getDuration());
            intent.putExtra("Cus",list.getCusCode()+" - "+list.getCusName());

            mContext.startActivity(intent);
        });
    }
    @Override
    public int getItemCount() { return serviceRequestHeaderModel.size();}
    public static class ViewHolder extends RecyclerView.ViewHolder{
        TextView date,uniqueid,serialnumber,tvStatus,estimateDate,customerDetail;
        RelativeLayout rlParent;
        public ViewHolder(View itemView){
            super(itemView);
            estimateDate=itemView.findViewById(R.id.tv_service_date);
            date=itemView.findViewById(R.id.tv_estimated_date);
            uniqueid=itemView.findViewById(R.id.tv_asset_unique_id);
            serialnumber=itemView.findViewById(R.id.tv_asset_serial_number);
            rlParent=itemView.findViewById(R.id.rl_service_header);
            tvStatus=itemView.findViewById(R.id.tv_service_status);
            customerDetail=itemView.findViewById(R.id.tv_customer_detail);
        }
    }

}