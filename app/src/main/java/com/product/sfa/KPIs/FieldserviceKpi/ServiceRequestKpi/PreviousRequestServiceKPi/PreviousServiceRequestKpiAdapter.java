package com.product.sfa.KPIs.FieldserviceKpi.ServiceRequestKpi.PreviousRequestServiceKPi;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.fieldservice.servicerequest.previousrequest.ServiceRequestPreviousDetailActivity;
import com.product.sfa.fieldservice.servicerequest.servicerequestdetail.ServiceRequestHeaderModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class PreviousServiceRequestKpiAdapter extends RecyclerView.Adapter<PreviousServiceRequestKpiAdapter.ViewHolder>{
    private ArrayList<ServiceRequestHeaderModel> serviceRequestHeaderModel;
    Context mContext;

    public PreviousServiceRequestKpiAdapter(ArrayList<ServiceRequestHeaderModel>serviceRequestHeaderModel,Context mContext){
        this.serviceRequestHeaderModel=serviceRequestHeaderModel;
        this.mContext=mContext;
    }
    @Override
    public PreviousServiceRequestKpiAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view= LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_previous_service_request_kpi,parent,false);
        return new  PreviousServiceRequestKpiAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ServiceRequestHeaderModel list = serviceRequestHeaderModel.get(position);

        holder.uniqueid.setText(list.getReqCode());
        holder.serialnumber.setText(list.getAsset_code());
        holder.date.setText(list.getDate());

        if(list.getStatus().equals("AS")){
            holder.tvStatus.setText(mContext.getResources().getString(R.string.assigned));
        }else if(list.getStatus().equals("AT")){
            holder.tvStatus.setText(mContext.getResources().getString(R.string.action_taken));
        }else if(list.getStatus().equals("RP")){
            holder.tvStatus.setText(mContext.getResources().getString(R.string.Responded));
        }else if(list.getStatus().equals("OP")){
            holder.tvStatus.setText(mContext.getResources().getString(R.string.Open));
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
            mContext.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() { return serviceRequestHeaderModel.size();}
    public static class ViewHolder extends RecyclerView.ViewHolder{
        TextView date,uniqueid,serialnumber,tvStatus;
        RelativeLayout rlParent;
        public ViewHolder(View itemView){
            super(itemView);
            date=itemView.findViewById(R.id.tv_service_date);
            uniqueid=itemView.findViewById(R.id.tv_asset_unique_id);
            serialnumber=itemView.findViewById(R.id.tv_asset_serial_number);
            rlParent=itemView.findViewById(R.id.rl_service_header);
            tvStatus=itemView.findViewById(R.id.tv_service_status);
        }

    }

}