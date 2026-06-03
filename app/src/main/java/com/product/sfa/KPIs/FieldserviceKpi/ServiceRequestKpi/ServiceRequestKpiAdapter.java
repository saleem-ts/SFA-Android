package com.product.sfa.KPIs.FieldserviceKpi.ServiceRequestKpi;


import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.KPIs.FieldserviceKpi.ServiceRequestKpi.ServiceRequestDetalKpi.ServiceRequestDetailKpiActivity;
import com.product.sfa.R;
import com.product.sfa.fieldservice.servicerequest.previousrequest.PreviousServiceRequestActivity;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ServiceRequestKpiAdapter extends  RecyclerView.Adapter<ServiceRequestKpiAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<ServiceRequestKpiModel> jobList;

    public ServiceRequestKpiAdapter(Context cContext, ArrayList<ServiceRequestKpiModel> jobList) {
        this.cContext = cContext;
        this.jobList = jobList;
    }
    @Override
    public ServiceRequestKpiAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_service_request_kpi, parent, false);
        return new ServiceRequestKpiAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        final ServiceRequestKpiModel model = jobList.get(position);
        holder.tvDrAmount.setText(model.getRequestCode());
        holder.tvDrNumber.setText(model.getAssetTypeCode() + " - " + model.getAssetType());
        DateTimeModel model2 = new DateTimeModel();
        model2.setValue(model.getCreatedTime());
        model2.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
        model2.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM);
        String date = DateTimeUtils.parseTwoDateFormats(model2);
        holder.tvOtherSt.setText(cContext.getResources().getString(R.string.Created_on)+date);
        holder.tvCuscode.setText(model.getCuscode() + " - " + model.getCusname());
//        holder.tvCompleteDate.setText("Completed On : "+model.getCompletdOn());
        holder.tvStatus.setText(model.getStatus());


        if (model.getStatus().equals("OP")) {
            holder.tvStatus.setText(cContext.getResources().getString(R.string.open));
//            holder.tvCompleteDate.setVisibility(View.GONE);
            holder.tvStatus.setTextColor(Color.parseColor("#58A753"));

        } else if (model.getStatus().equals("RS")) {
            holder.tvStatus.setText(cContext.getResources().getString(R.string.resolved));
            holder.tvStatus.setTextColor(Color.parseColor("#FF0000"));
        } else if (model.getStatus().equals("AT")) {
            holder.tvStatus.setText(cContext.getResources().getString(R.string.Action_Taken));
            holder.tvStatus.setTextColor(Color.parseColor("#FF0000"));
        }

        holder.rlDrdetailAdapter.setOnClickListener(view -> {
            if (model.getAssetID().equals("0")) {
                Intent intent = new Intent(cContext, ServiceRequestDetailKpiActivity.class);
                intent.putExtra("AssetRefName", model.getAssetRefName());
                intent.putExtra("AssetID", model.getAssetID());
                intent.putExtra("AssetType", model.getAssetType());
                intent.putExtra("SerialNo", model.getSerialNo());
                intent.putExtra("ComplaintType", model.getComplaintType());
                intent.putExtra("Complaint", model.getComplaint());
                intent.putExtra("Remarks", model.getRemarks());
                intent.putExtra("CreatedDate", model.getCreatedDate());
                intent.putExtra("RespondedOn", model.getRespondedOn());
                intent.putExtra("RequestCode", model.getRequestCode());
                intent.putExtra("Images", model.getImages());
//            intent.putExtra("customer_id", customer_id);
//            intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("RequestID", model.getRequestID());
                intent.putExtra("TroubleShoots", model.getTroubleShoots());
                intent.putExtra("AssignedRotID", model.getAssignedRotID());
                intent.putExtra("AssignedDate", model.getAssignedDate());
                intent.putExtra("Status", model.getStatus());
                cContext.startActivity(intent);
            } else {
                Intent intent = new Intent(cContext, PreviousServiceRequestActivity.class);
                intent.putExtra("req_id", model.getRequestID());
                cContext.startActivity(intent);
            }

        });
    }

    @Override
    public int getItemCount() {
        return jobList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvDrNumber,tvDrAmount,tvOtherSt,tvStatus,tvCuscode,tvCompleteDate;
        RelativeLayout rlDrdetailAdapter;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvDrAmount  = itemView.findViewById(R.id.tv_open_number_request);
            tvDrNumber = itemView.findViewById(R.id.tv_request_number);
            tvOtherSt = itemView.findViewById(R.id.tv_other_request);
            tvCuscode = itemView.findViewById(R.id.tv_cus_code);
//            tvCompleteDate=itemView.findViewById(R.id.tv_complete_date);

            rlDrdetailAdapter = itemView.findViewById(R.id.rl_dispute_request_completed_adapter);
            tvStatus = itemView.findViewById(R.id.tv_select_all_listing_count);


        }
    }
    public void updateList(ArrayList<ServiceRequestKpiModel> list) {
        jobList = list;
        notifyDataSetChanged();

    }
}