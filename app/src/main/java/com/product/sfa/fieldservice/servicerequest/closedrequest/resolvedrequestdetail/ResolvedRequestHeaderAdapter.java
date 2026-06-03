package com.product.sfa.fieldservice.servicerequest.closedrequest.resolvedrequestdetail;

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

public class ResolvedRequestHeaderAdapter extends RecyclerView.Adapter<ResolvedRequestHeaderAdapter.ViewHolder>{
    private ArrayList<ServiceRequestHeaderModel> serviceRequestHeaderModel;
    Context mContext;

    public ResolvedRequestHeaderAdapter(ArrayList<ServiceRequestHeaderModel>serviceRequestHeaderModel,Context mContext){
        this.serviceRequestHeaderModel=serviceRequestHeaderModel;
        this.mContext=mContext;
    }

    @Override
    public ResolvedRequestHeaderAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view= LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_resolved_header_request_adapter,parent,false);
        return new  ResolvedRequestHeaderAdapter.ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(ResolvedRequestHeaderAdapter.@NonNull ViewHolder holder, int position) {
        ServiceRequestHeaderModel list = serviceRequestHeaderModel.get(position);

        holder.uniqueid.setText(list.getReqCode());
        holder.serialnumber.setText(list.getSerialNum()+ " - "+list.getAsset_code());
        holder.tv_Customer.setText(list.getCusCode()+ " - "+list.getCusName());
        holder.date.setText(mContext.getResources().getString(R.string.exp_colon)+list.getEstimateStartTime()+" | "+ list.getExpDuration());
        holder.tv_Act_date.setText(mContext.getResources().getString(R.string.act_colon)+list.getActualStartTime()+" | "+ list.getActDuration());

        if(list.getStatus().equals("AS")){
            holder.tvStatus.setText(mContext.getResources().getString(R.string.assigned));
        }else if(list.getStatus().equals("AT")){
            holder.tvStatus.setText(mContext.getResources().getString(R.string.action_taken));
        }else if(list.getStatus().equals("RP")){
            holder.tvStatus.setText(mContext.getResources().getString(R.string.Responded));
        }else if(list.getStatus().equals("OP")){
            holder.tvStatus.setText(mContext.getResources().getString(R.string.open));
        }else if(list.getStatus().equals("RS")){
            holder.tvStatus.setText(mContext.getResources().getString(R.string.resolved));
        }

//        DateTimeModel model1 = new DateTimeModel();
//        model1.setValue(list.getDate());
//        model1.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
//        model1.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM);
//        holder.date.setText(DateTimeUtils.parseTwoDateFormats(model1));

        holder.rlParent.setOnClickListener(view -> {
            Intent intent = new Intent(mContext, ResolvedRequestDetailActivity.class);
            intent.putExtra("jobId",list.getServiceJobId());
            intent.putExtra("statuss",list.getStatus());
            intent.putExtra("request",list.getReqCode());
            intent.putExtra("Asset",list.getSerialNum()+ " - "+list.getAsset_code());
            intent.putExtra("Cus",list.getCusCode()+ " - "+list.getCusName());
            intent.putExtra("Exp",mContext.getResources().getString(R.string.exp_colon)+list.getEstimateStartTime()+" | "+ list.getExpDuration());
            intent.putExtra("Act",mContext.getResources().getString(R.string.act_colon)+list.getActualStartTime()+" | "+ list.getActDuration());
            mContext.startActivity(intent);
        });
    }
    @Override
    public int getItemCount() { return serviceRequestHeaderModel.size();}
    public static class ViewHolder extends RecyclerView.ViewHolder{
        TextView date,uniqueid,serialnumber,tvStatus,tv_Act_date,tv_Customer;

        RelativeLayout rlParent;
        public ViewHolder(View itemView){
            super(itemView);
            date=itemView.findViewById(R.id.tv_service_date);
            uniqueid=itemView.findViewById(R.id.tv_asset_unique_id);
            serialnumber=itemView.findViewById(R.id.tv_asset_serial_number);
            tv_Act_date=itemView.findViewById(R.id.tv_Act_date);
            tv_Customer=itemView.findViewById(R.id.tv_Customer);
            rlParent=itemView.findViewById(R.id.rl_service_header);
            tvStatus=itemView.findViewById(R.id.tv_service_status);
        }

    }
}
