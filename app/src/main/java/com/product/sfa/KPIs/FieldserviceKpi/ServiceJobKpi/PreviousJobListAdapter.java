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

public class PreviousJobListAdapter extends  RecyclerView.Adapter<PreviousJobListAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<ServiceJobKpiModel> jobList;

    public PreviousJobListAdapter(Context cContext, ArrayList<ServiceJobKpiModel> jobList) {
        this.cContext = cContext;
        this.jobList = jobList;
    }

    @NonNull
    @NotNull
    @Override
    public PreviousJobListAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_planned_service_job_kpi_adapter, parent, false);
        return new PreviousJobListAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull PreviousJobListAdapter.ViewHolderCustomer holder, int position) {
        final ServiceJobKpiModel model = jobList.get(position);
        holder.tvJobNumber.setText(model.getJobNumber());
        holder.tvDrNumber.setText(model.getSerialNo()+ " - " + model.getAssetTypeCode());
        holder.tvCus.setText(model.getCuscode()+ " - " + model.getCusname());
        holder.tvOtherSt.setText(R.string.exp_colon+model.getEstimateStartTime()+" | "+model.getDuration());
        DateTimeModel model3 = new DateTimeModel();
        model3.setValue(model.getActualStartTime());
        model3.setFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM1);
        model3.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM);
        String date1 = DateTimeUtils.parseTwoDateFormats(model3);
      holder.tvComplete.setText("Act: " +date1 +" | "+model.getActual_Duration());


        holder.rlDrdetailAdapter.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, PreviousJobListDetailActivity.class);
            intent.putExtra("JobNumber", model.getJobNumber());
            intent.putExtra("JobID", model.getJobID());
            intent.putExtra("ReqID", model.getRequestCode());
            intent.putExtra("serialno", model.getSerialNo());
            intent.putExtra("AssetType", model.getAssetTypeCode());
            intent.putExtra("est_date", model.getEstimateStartTime());
            intent.putExtra("act_date", model.getActualStartTime());
            intent.putExtra("duration", model.getDuration());
            intent.putExtra("act_duration", model.getActual_Duration());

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
