package com.product.sfa.fieldservice.servicejob.previousinspection;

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
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class PreviousInspectionHeaderAdapter extends RecyclerView.Adapter<PreviousInspectionHeaderAdapter.ViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private ArrayList<ServiceRequestHeaderModel> serviceRequestHeaderModel;
    Context mContext;

    public PreviousInspectionHeaderAdapter(ArrayList<ServiceRequestHeaderModel>serviceRequestHeaderModel,Context mContext){
        this.serviceRequestHeaderModel=serviceRequestHeaderModel;
        this.mContext=mContext;
    }
    @Override
    public PreviousInspectionHeaderAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view= LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_previous_header_adapter,parent,false);
        return new  PreviousInspectionHeaderAdapter.ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(PreviousInspectionHeaderAdapter.@NonNull ViewHolder holder, int position) {
        ServiceRequestHeaderModel list = serviceRequestHeaderModel.get(position);
        try {
        holder.uniqueid.setText(list.getReqCode());
        holder.serialnumber.setText(list.getSerialNum()+" | "+list.getAsset_code());
       // holder.date.setText(list.getDate());
        holder.status.setText(list.getStatus());
        holder.tvDate.setText(R.string.exp_colon+list.getEstimateStartTime() + " | "+ list.getDuration()  );
        holder.tvActD.setText(list.getActualStartTime() + " | "+ list.getActDuration()  );
      //  holder.tvTime.setText(list.getEstimateEndTime());


//        DateTimeModel model1 = new DateTimeModel();
//        model1.setValue(list.getDate());
//        model1.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
//        model1.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM);
//        holder.date.setText(DateTimeUtils.parseTwoDateFormats(model1));

        holder.rlParent.setOnClickListener(view -> {
            Intent intent = new Intent(mContext, PreviousInspectionDetailActivity.class);
            intent.putExtra("jobId",list.getServiceJobId());
            intent.putExtra("Req",list.getReqCode());
            intent.putExtra("Asset",list.getSerialNum()+" | "+list.getAsset_code());
            intent.putExtra("Exp","Exp :"+list.getEstimateStartTime() + " | "+ list.getDuration()  );
            intent.putExtra("Act","Act :"+list.getActualStartTime() + " | "+ list.getActDuration()  );
            mContext.startActivity(intent);
        });
        }catch (Exception e){
            showAlertDialog(mContext.getResources().getString(R.string.alert), String.valueOf(e), mContext.getResources().getString(R.string.ok), "", "","");
        }

    }
    @Override
    public int getItemCount() { return serviceRequestHeaderModel.size();}

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        TextView date,status,tvDate,tvTime,tvAct,uniqueid,serialnumber,tvActD;

        RelativeLayout rlParent;
        public ViewHolder(View itemView){
            super(itemView);
            date=itemView.findViewById(R.id.tv_service_date);
            uniqueid=itemView.findViewById(R.id.tv_asset_unique_id);
            serialnumber=itemView.findViewById(R.id.tv_asset_serial_number);
            tvActD=itemView.findViewById(R.id.tv_scheduled_dateActd);
            status=itemView.findViewById(R.id.tv_select_all_listing_count);
            rlParent=itemView.findViewById(R.id.rl_service_header);
            tvDate=itemView.findViewById(R.id.tv_scheduled_date);
            tvAct=itemView.findViewById(R.id.tv_scheduled_dateAct);
            tvActD=itemView.findViewById(R.id.tv_scheduled_dateActd);
            tvTime=itemView.findViewById(R.id.tv_actual_start_time);
        }

    }

}
