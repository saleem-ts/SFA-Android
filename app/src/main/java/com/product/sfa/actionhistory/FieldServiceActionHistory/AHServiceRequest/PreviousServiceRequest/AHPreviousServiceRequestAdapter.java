package com.product.sfa.actionhistory.FieldServiceActionHistory.AHServiceRequest.PreviousServiceRequest;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.fieldservice.servicerequest.previousrequest.ServiceRequestPreviousDetailActivity;
import com.product.sfa.fieldservice.servicerequest.servicerequestdetail.ServiceRequestHeaderModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHPreviousServiceRequestAdapter extends RecyclerView.Adapter<AHPreviousServiceRequestAdapter.ViewHolder>{
    private ArrayList<ServiceRequestHeaderModel> serviceRequestHeaderModel;
    Context mContext;

    public AHPreviousServiceRequestAdapter(ArrayList<ServiceRequestHeaderModel>serviceRequestHeaderModel, Context mContext){
        this.serviceRequestHeaderModel=serviceRequestHeaderModel;
        this.mContext=mContext;

    }

    @Override
    public AHPreviousServiceRequestAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view= LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_a_h_previous_header_request_adapter,parent,false);
        return new  AHPreviousServiceRequestAdapter.ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(AHPreviousServiceRequestAdapter.@NonNull ViewHolder holder, int position) {
        ServiceRequestHeaderModel list = serviceRequestHeaderModel.get(position);

        holder.uniqueid.setText(list.getReqCode());
        holder.serialnumber.setText(list.getAsset_code());
        holder.date.setText(list.getEstimateStartTime()+" - "+list.getEstimateEndTime());
//        holder.date.setText(list.getDate());


        if(list.getStatus().equals("RS")){
            holder.tvStatus.setText(mContext.getResources().getString(R.string.Resolved));
        }else if(list.getStatus().equals("AT")){
            holder.tvStatus.setText(mContext.getResources().getString(R.string.Action_Taken));
        }
//        else if(list.getStatus().equals("RP")){
//            holder.tvStatus.setText("Responded");
//        }
        else if(list.getStatus().equals("OP")){
            holder.tvStatus.setText(mContext.getResources().getString(R.string.open));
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
