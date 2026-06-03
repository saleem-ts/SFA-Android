package com.product.sfa.KPIs.FieldserviceKpi.ServiceJobKpi;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.KPIs.FieldserviceKpi.ServiceJobKpi.ServiceJobDetailKpi.ServiceJobDetailKpiActivity;
import com.product.sfa.R;


import java.util.ArrayList;

public class ServiceJobKpiAdapter extends  RecyclerView.Adapter<ServiceJobKpiAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<ServiceJobKpiModel> jobList;

    public ServiceJobKpiAdapter(Context cContext, ArrayList<ServiceJobKpiModel> jobList) {
        this.cContext = cContext;
        this.jobList = jobList;
    }
    @Override
    public ServiceJobKpiAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_service_job_kpi_adapter, parent, false);
        return new ServiceJobKpiAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        final ServiceJobKpiModel model = jobList.get(position);
        holder.tvDrAmount.setText(model.getRequestID());
        holder.tvDrNumber.setText(model.getSerialNo()+ " - " + model.getAssetName());
        holder.tvOtherSt.setText(model.getCuscode()+ " " + model.getCusname());
        holder.tvExpTime.setText(model.getExpectedStartTime()+ " | " + model.getDuration());
        holder.tvActTime.setText(model.getActualStartTime()+ " | " + model.getActualDuration());
        if (model.getActualStartTime().equals("")){
            holder.tvActTime.setVisibility(View.GONE);
            holder.tvAct.setVisibility(View.GONE);
        }
        holder.tvStatus.setText(model.getStatus());

//
//        if(model.getStatus().equals("Open")){
//            holder.tvStatus.setText("Open");
//            holder.tvStatus.setTextColor(Color.parseColor("#58A753"));
//
//        }else if(model.getStatus().equals("Action Taken")) {
//            holder.tvStatus.setText("Action Taken");
//            holder.tvStatus.setTextColor(Color.parseColor("#FF0000"));
//        }else if(model.getStatus().equals("RS")) {
//            holder.tvStatus.setText("Resolved");
//            holder.tvStatus.setTextColor(Color.parseColor("#FF0000"));
//        }
        holder.rlDrdetailAdapter.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, ServiceJobDetailKpiActivity.class);
            intent.putExtra("AssetName", model.getAssetName());
            intent.putExtra("AssetID", model.getAssetID());
            intent.putExtra("AssetCode", model.getAssetCode());
            intent.putExtra("ComplaintTitle", model.getComplaintTitle());
            intent.putExtra("Remarks", model.getRemarks());
            intent.putExtra("CreatedDate", model.getCreatedDate());
            intent.putExtra("ScheduledDate", model.getScheduledDate());
            intent.putExtra("JobNumber", model.getJobNumber());
            intent.putExtra("Images", model.getImages());
            intent.putExtra("customer_id", model.getCuscode() +" - " +model.getCusname());
            intent.putExtra("Actual", model.getActualStartTime()+ " | " + model.getActualDuration());
            intent.putExtra("Expd", model.getExpectedStartTime()+ " | " + model.getDuration());
            intent.putExtra("ReqID", model.getReqID());
            intent.putExtra("ReqstID", model.getRequestID());
            intent.putExtra("JobID", model.getJobID());
            intent.putExtra("JobNumber", model.getJobNumber());
            intent.putExtra("SerialNo", model.getSerialNo());
            intent.putExtra("ComplaintType", model.getComplaintType());


            cContext.startActivity(intent);

        });
    }

    @Override
    public int getItemCount() {
        return jobList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvDrNumber,tvDrAmount,tvOtherSt,tvStatus,tvExpTime,tvActTime,tvAct;
        RelativeLayout rlDrdetailAdapter;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvDrAmount  = itemView.findViewById(R.id.tv_open_number_request);
            tvDrNumber = itemView.findViewById(R.id.tv_request_number);
            tvOtherSt = itemView.findViewById(R.id.tv_other_request);
            tvExpTime = itemView.findViewById(R.id.tv_ExpVal);
            tvAct = itemView.findViewById(R.id.tv_Actual);
            tvActTime = itemView.findViewById(R.id.tv_ActVal);

            rlDrdetailAdapter = itemView.findViewById(R.id.rl_dispute_request_completed_adapter);
            tvStatus = itemView.findViewById(R.id.tv_select_all_listing_count);


        }
    }
    public void updateList(ArrayList<ServiceJobKpiModel> list) {
        jobList = list;
        notifyDataSetChanged();

    }
}