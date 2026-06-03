package com.product.sfa.KPIs.FieldserviceKpi.ServiceJobKpi;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class PlannedServiceJobKpiAdapter extends  RecyclerView.Adapter<PlannedServiceJobKpiAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<ServiceJobKpiModel> jobList;

    public PlannedServiceJobKpiAdapter(Context cContext, ArrayList<ServiceJobKpiModel> jobList) {
        this.cContext = cContext;
        this.jobList = jobList;
    }
    @NonNull
    @NotNull
    @Override
    public PlannedServiceJobKpiAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_planned_service_job_kpi_adapter, parent, false);
        return new PlannedServiceJobKpiAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull PlannedServiceJobKpiAdapter.ViewHolderCustomer holder, int position) {
        final ServiceJobKpiModel model = jobList.get(position);
      holder.tvJobNumber.setText(model.getJobNumber());
        holder.tvDrNumber.setText(model.getSerialNo()+ " - " + model.getAssetType());
        holder.tvCus.setText(model.getCuscode()+ " - " + model.getCusname());
//        holder.tvOtherSt.setText(model.getScheduledDate()+" | "+model.getActualStartTime()+"-"+model.getActualEndTime());
        DateTimeModel model2 = new DateTimeModel();
        model2.setValue(model.getEstimateStartTime());
        model2.setFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM1);
        model2.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM);
        String date = DateTimeUtils.parseTwoDateFormats(model2);
        holder.tvOtherSt.setText(R.string.exp_colon+date+" | "+model.getDuration());
        if(model.getType().equals("Completed")){
            DateTimeModel model3 = new DateTimeModel();
            model3.setValue(model.getActualStartTime());
            model3.setFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM1);
            model3.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM);
            String date1 = DateTimeUtils.parseTwoDateFormats(model2);
            holder.tvComplete.setText(R.string.act_colon +date1 +" | "+model.getActual_Duration());
        }
        if(model.getType().equals("Pending")){
            holder.tvComplete.setVisibility(View.GONE);
        } else {
            holder.tvComplete.setVisibility(View.VISIBLE);
        }

        holder.tvStatus.setText(model.getType());


        holder.rlDrdetailAdapter.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, PlannedServiceJobKpiDetailActivity.class);
            intent.putExtra("AssetRefName", model.getAssetRefName());
            intent.putExtra("AssetType", model.getAssetType());
            intent.putExtra("AssetID", model.getAssetID());
            intent.putExtra("Type", model.getType());
            intent.putExtra("SerialNo", model.getSerialNo());
            intent.putExtra("ComplaintTitle", model.getComplaint());
            intent.putExtra("Remarks", model.getRemarks());
            intent.putExtra("CreatedDate", model.getCreatedDate());
            intent.putExtra("ResponedOn", model.getRespondedOn());
            intent.putExtra("JobNumber", model.getJobNumber());
            intent.putExtra("JobID", model.getJobID());
            intent.putExtra("Images", model.getImages());
            intent.putExtra("ReqID", model.getRequestID());
            intent.putExtra("EstimateStarttime", model.getEstimateStartTime());
            intent.putExtra("ActualStarttime", model.getActualStartTime());
            intent.putExtra("Duration", model.getDuration());
            intent.putExtra("ActualDuration", model.getActual_Duration());
            intent.putExtra("Cus_code", model.getCuscode());
            intent.putExtra("Cus_name", model.getCusname());

            intent.putExtra("ComplaintType", model.getComplaintType());
            cContext.startActivity(intent);

        });

    }

    @Override
    public int getItemCount() {
        return jobList.size();
    }
    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvDrNumber,tvJobNumber,tvOtherSt,tvStatus,tvCus,tvComplete;
        RelativeLayout rlDrdetailAdapter;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvJobNumber  = itemView.findViewById(R.id.tv_open_number_request);
            tvDrNumber = itemView.findViewById(R.id.tv_request_number);
            tvOtherSt = itemView.findViewById(R.id.tv_other_request);
            tvCus=itemView.findViewById(R.id.tv_cus_code);
            tvComplete=itemView.findViewById(R.id.tv_other_completedetails);

            rlDrdetailAdapter = itemView.findViewById(R.id.rl_plannedservice_request_completed_adapter);
            tvStatus = itemView.findViewById(R.id.tv_select_all_listing_count);


        }
    }
    public void updateList(ArrayList<ServiceJobKpiModel> list) {
        jobList = list;
        notifyDataSetChanged();

    }
}
