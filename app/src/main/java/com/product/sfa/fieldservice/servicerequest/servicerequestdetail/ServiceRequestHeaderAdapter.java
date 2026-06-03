package com.product.sfa.fieldservice.servicerequest.servicerequestdetail;


import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.fieldservice.servicerequest.previousrequest.PreviousServiceRequestActivity;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ServiceRequestHeaderAdapter extends RecyclerView.Adapter<ServiceRequestHeaderAdapter.ViewHolder>{
    private ArrayList<ServiceRequestHeaderModel>serviceRequestHeaderModel;
    Context mContext;

    public ServiceRequestHeaderAdapter(ArrayList<ServiceRequestHeaderModel>serviceRequestHeaderModel,Context mContext){
        this.serviceRequestHeaderModel=serviceRequestHeaderModel;
        this.mContext=mContext;
    }
    @Override
    public ServiceRequestHeaderAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view= LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_service_request_header_adapter,parent,false);
        return new  ServiceRequestHeaderAdapter.ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(ServiceRequestHeaderAdapter.@NonNull ViewHolder holder, int position) {
        ServiceRequestHeaderModel list = serviceRequestHeaderModel.get(position);

        holder.item.setText(list.getAsset_type());
        holder.serialnumber.setText(list.getAsset_code());
        holder.uniqueid.setText(list.getReqCode());
        holder.status.setText(list.getStatus());

        DateTimeModel model1 = new DateTimeModel();
        model1.setValue(list.getDate());
        model1.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
        model1.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM);
        holder.date.setText(DateTimeUtils.parseTwoDateFormats(model1));

        holder.rlParent.setOnClickListener(view -> {
            if(list.getStatus().equals("Created")){
                Intent intent = new Intent(mContext, ServiceRequestDetailActivity.class);
                intent.putExtra("troubleshoot_id","1,2");
                intent.putExtra("status",list.getStatus());
                intent.putExtra("AssignedRoute","1,2");
                intent.putExtra("AssignedDate","1,2");
                intent.putExtra("DateTime",DateTimeUtils.parseTwoDateFormats(model1));
                intent.putExtra("seqNo",list.getReqCode());
                intent.putExtra("assetCode",list.getAsset_code());
                intent.putExtra("compId",list.getCompId());
                intent.putExtra("compType",list.getComplaintType());
                intent.putExtra("remark",list.getRemark());
                intent.putExtra("assetId",list.getAssetId());
               // intent.putExtra("assetId",list.getass());
//                intent.putExtra("serialNum",list.getSerialNum());
                intent.putExtra("complaintTitle",list.getComplaint_title());
                mContext.startActivity(intent);
            }else {
                Intent intent = new Intent(mContext,
                        PreviousServiceRequestActivity.class);
                intent.putExtra("req_id",list.getServiceReqId());
                mContext.startActivity(intent);
            }
        });
    }
    @Override
    public int getItemCount() { return serviceRequestHeaderModel.size();}
    public static class ViewHolder extends RecyclerView.ViewHolder{
        TextView date,item,status,uniqueid,serialnumber;
        RelativeLayout rlParent;
        public ViewHolder(View itemView){
            super(itemView);
            date=itemView.findViewById(R.id.tv_service_date);
            item=itemView.findViewById(R.id.tv_service_item);
            uniqueid=itemView.findViewById(R.id.tv_asset_unique_id);
            serialnumber=itemView.findViewById(R.id.tv_asset_serial_number);
            status=itemView.findViewById(R.id.tv_service_status);
            rlParent=itemView.findViewById(R.id.rl_service_header);
        }

    }

}