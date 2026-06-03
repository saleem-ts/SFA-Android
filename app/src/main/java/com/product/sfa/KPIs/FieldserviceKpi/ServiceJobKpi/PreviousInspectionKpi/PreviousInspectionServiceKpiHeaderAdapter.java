package com.product.sfa.KPIs.FieldserviceKpi.ServiceJobKpi.PreviousInspectionKpi;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.KPIs.FieldserviceKpi.ServiceJobKpi.PreviousInspectionKpi.PreviousInspectionDetailKpi.PreviousInspectionDetailKpiActivity;
import com.product.sfa.R;

import com.product.sfa.fieldservice.servicerequest.servicerequestdetail.ServiceRequestHeaderModel;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import java.util.ArrayList;

public class PreviousInspectionServiceKpiHeaderAdapter extends RecyclerView.Adapter<PreviousInspectionServiceKpiHeaderAdapter.ViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private ArrayList<ServiceRequestHeaderModel> serviceRequestHeaderModel;
    Context mContext;

    public PreviousInspectionServiceKpiHeaderAdapter(ArrayList<ServiceRequestHeaderModel>serviceRequestHeaderModel,Context mContext){
        this.serviceRequestHeaderModel=serviceRequestHeaderModel;
        this.mContext=mContext;
    }

    @NonNull
    @Override
    public PreviousInspectionServiceKpiHeaderAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view= LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_previous_inspection_service_kpi_header,parent,false);
        return new  PreviousInspectionServiceKpiHeaderAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ServiceRequestHeaderModel list = serviceRequestHeaderModel.get(position);
        try {
            holder.uniqueid.setText(list.getReqCode());
            holder.serialnumber.setText(list.getAsset_code());
            holder.date.setText(list.getDate());

//        DateTimeModel model1 = new DateTimeModel();
//        model1.setValue(list.getDate());
//        model1.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
//        model1.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM);
//        holder.date.setText(DateTimeUtils.parseTwoDateFormats(model1));

            holder.rlParent.setOnClickListener(view -> {
                Intent intent = new Intent(mContext, PreviousInspectionDetailKpiActivity.class);
                intent.putExtra("jobId",list.getServiceJobId());
                mContext.startActivity(intent);
            });
        }catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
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
        TextView date,uniqueid,serialnumber;
        RelativeLayout rlParent;
        public ViewHolder(View itemView){
            super(itemView);
            date=itemView.findViewById(R.id.tv_service_date);
            uniqueid=itemView.findViewById(R.id.tv_asset_unique_id);
            serialnumber=itemView.findViewById(R.id.tv_asset_serial_number);
            rlParent=itemView.findViewById(R.id.rl_service_header);
        }

    }

}
