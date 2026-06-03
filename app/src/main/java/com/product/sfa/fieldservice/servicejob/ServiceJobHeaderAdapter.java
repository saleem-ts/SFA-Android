package com.product.sfa.fieldservice.servicejob;

import android.content.Context;
import android.content.Intent;
import android.os.Build;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.fieldservice.servicejob.itemparts.ApprovalStatusServiceJobTableAdapter;
import com.product.sfa.fieldservice.servicejob.itemparts.SalesTransactionDetailServiceJobTableAdapter;
import com.product.sfa.fieldservice.servicejob.itemparts.SalesTransactionHeaderServiceJobTableAdapter;
import com.product.sfa.fieldservice.servicejob.servicecharge.ServiceChargeTempTableAdapter;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceJobDetailActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.adapter.RequiredPartsDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ServiceJobImageTableAdapter;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class ServiceJobHeaderAdapter extends RecyclerView.Adapter<ServiceJobHeaderAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<ServiceJobDataModel> product_list;

    Boolean isEditing = false;
    String transaction_id, customer_id;
    ServiceJobHeaderListener listener;

    public ServiceJobHeaderAdapter(Context cContext, ArrayList<ServiceJobDataModel> product_list, String transaction_id, String customer_id ) {
        this.cContext = cContext;
        this.product_list = product_list;
        this.transaction_id = transaction_id;
        this.customer_id = customer_id;
        this.listener = (ServiceJobHeaderListener) cContext;
        SalesTransactionDetailServiceJobTableAdapter.init(cContext);
        SalesTransactionHeaderServiceJobTableAdapter.init(cContext);
        RequiredPartsDetailTableAdapter.init(cContext);
        ServiceJobImageTableAdapter.init(cContext);
        ServiceJobTableAdapter.init(cContext);
        ServiceChargeTempTableAdapter.init(cContext);
        ApprovalStatusServiceJobTableAdapter.init(cContext);

    }
    @Override
    public ServiceJobHeaderAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.service_job_header_adapter, parent, false);

        return new ServiceJobHeaderAdapter.ViewHolderCustomer(view);

    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(ServiceJobHeaderAdapter.@NonNull ViewHolderCustomer holder, int position) {

        final ServiceJobDataModel model = product_list.get(position);
        holder.tvJobId.setText(model.getJobNumber());
//        holder.tvReqId.setText(model.getServiceNumber());
        holder.tvAssetId.setText(model.getAssetSerialNo());
        holder.tvDate.setText(model.getScheduled_date());

        holder.tvAssetType.setText(model.getAssetName());
        //holder.tvName.setText(model.getAssetName());
        holder.tvStatus.setText(model.getStatus());
        DateTimeModel model2 = new DateTimeModel();
        model2.setValue(model.getEstimateStartTime());
        model2.setFromFormat(DateTimeModel.DD_MM_YY_HH_MM_3);
        model2.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM);
        String date = DateTimeUtils.parseTwoDateFormats(model2);

        DateTimeModel model3 = new DateTimeModel();
        model3.setValue(model.getEstimateEndTime());
        model3.setFromFormat(DateTimeModel.DD_MM_YY_HH_MM_3);
        model3.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM);
        String end_date = DateTimeUtils.parseTwoDateFormats(model3);

        DateTimeModel model4 = new DateTimeModel();
        model4.setValue(model.getActualStartTime());
        model4.setFromFormat(DateTimeModel.DD_MM_YY_HH_MM_3);
        model4.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM);
        String ActualStartTime = DateTimeUtils.parseTwoDateFormats(model4);
        if (ActualStartTime.equals("")){
            holder.tv_Act_DatetimeDurationDetails.setVisibility(View.GONE);
            holder.tv_Act_timeDetails.setVisibility(View.GONE);
        }
        holder.tvTime.setText(date+" - "+end_date);
        holder.tvTime.setVisibility(View.GONE);
        holder.tv_Exp_DatetimeDurationDetails.setText(date+" | " + model.getExpDuration());
        holder.tv_Act_DatetimeDurationDetails.setText(ActualStartTime+" | " + model.getActDuration());


        holder.parent.setOnClickListener(view -> {
//            ServiceJobImageTableAdapter.deleteOneRecord(transaction_id,customer_id,model.getReq_id());

            deleteTables();
            String Actual_start_time= DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM) ;
            LoginSharedPref.setStartTime(Actual_start_time);
            if(model.getStatusAr().equals("Open")) {
                Intent intent = new Intent(cContext, ServiceJobDetailActivity.class);
                intent.putExtra("asset_name", model.getAssetName());
                intent.putExtra("asset_id", model.getAsset_id());
                intent.putExtra("asset_code", model.getAssetCode());
                intent.putExtra("complaint_name", model.getComplaintTitle());
                intent.putExtra("remark", model.getRemark());
                intent.putExtra("date", model.getDate());
                intent.putExtra("reqNumber", model.getJobNumber());
                intent.putExtra("img", model.getImg());
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("req_id", model.getReq_id());
                intent.putExtra("job_id", model.getJobId());
                intent.putExtra("job_number", model.getJobNumber());
                intent.putExtra("asset_serial_no", model.getAssetSerialNo());
                intent.putExtra("complaint_type", model.getComplaint_id());
                intent.putExtra("actual_start_time",model.getActualStartTime());
                intent.putExtra("actual_end_time", model.getActualEndTime());
                intent.putExtra("expData", date+" | " + model.getExpDuration());
                intent.putExtra("expData", date+" | " + model.getExpDuration());
                intent.putExtra("service_instruction", model.getBackendInstruction());
                intent.putExtra("schedule_date", model.getScheduled_date());

                intent.putExtra("isPage", "Normal");
                cContext.startActivity(intent);
            }
            else {
               listener.showAlert(model.getReq_id(),model.getJobId());
            }

        });



    }

    private void deleteTables() {

        SalesTransactionDetailServiceJobTableAdapter.deletetrxndetail();
        SalesTransactionHeaderServiceJobTableAdapter.deletetrxndetail();
        ServiceChargeTempTableAdapter.deleteServiceChargedetail();
        RequiredPartsDetailTableAdapter.deleteRecord();
        ServiceJobImageTableAdapter.deleteRecord();
        ServiceJobTableAdapter.deleteRecord();
        ApprovalStatusServiceJobTableAdapter.deleteApprovalTable();

    }
    @Override
    public int getItemCount() {
        return product_list.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvJobId,tvReqId,tvAssetId,tvAssetType, tvName, tvStatus,tvDate,tvTime;
        TextView tv_Act_timeDetails,tv_Act_DatetimeDurationDetails,tv_Exp_timeDetails,tv_Exp_DatetimeDurationDetails;
        CardView parent;




        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvJobId = itemView.findViewById(R.id.tv_service_job_id_service_adapter);
            tvReqId = itemView.findViewById(R.id.tv_service_req_id_adapter);
            tvAssetId = itemView.findViewById(R.id.tv_asset_serial_no_service_adapter);
            tvAssetType = itemView.findViewById(R.id.tv_asset_serial_type_service_adapter);
            tvDate = itemView.findViewById(R.id.tv_scheduled_date);
            tvTime= itemView.findViewById(R.id.tv_actual_start_time);
            parent = itemView.findViewById(R.id.cv_service_job_detail);
            tvStatus = itemView.findViewById(R.id.tv_service_job_status);
            tv_Act_timeDetails = itemView.findViewById(R.id.tv_Act_timeDetails);
            tv_Act_DatetimeDurationDetails = itemView.findViewById(R.id.tv_Act_DatetimeDurationDetails);
            tv_Exp_timeDetails = itemView.findViewById(R.id.tv_Exp_timeDetails);
            tv_Exp_DatetimeDurationDetails = itemView.findViewById(R.id.tv_Exp_DatetimeDurationDetails);
        }
    }

    public void updateList(ArrayList<ServiceJobDataModel> list) {
        product_list = list;
        notifyDataSetChanged();

    }
}
