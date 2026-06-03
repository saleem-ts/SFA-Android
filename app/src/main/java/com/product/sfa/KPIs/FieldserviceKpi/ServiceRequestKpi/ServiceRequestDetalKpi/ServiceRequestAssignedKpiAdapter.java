package com.product.sfa.KPIs.FieldserviceKpi.ServiceRequestKpi.ServiceRequestDetalKpi;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;

import java.util.ArrayList;

public class ServiceRequestAssignedKpiAdapter extends RecyclerView.Adapter<ServiceRequestAssignedKpiAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<CaptureImageAssetTrackingArrayList> troubleShootData;

    public ServiceRequestAssignedKpiAdapter(Context cContext, ArrayList<CaptureImageAssetTrackingArrayList> troubleShootData){
        this.cContext = cContext;
        this.troubleShootData = troubleShootData;
    }
    @NonNull
    @Override
    public ServiceRequestAssignedKpiAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int ViewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_service_request_assigned_kpi, parent, false);
        return new ServiceRequestAssignedKpiAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        final CaptureImageAssetTrackingArrayList model = troubleShootData.get(position);

        if (position == troubleShootData.size() - 1) {
            holder.liDivider.setVisibility(View.GONE);
        }


        holder.tvAssignedDate.setText(cContext.getResources().getString(R.string.assigned_date_)+model.getAssignedDate());
        holder.tvAssignedTo.setText(cContext.getResources().getString(R.string.assigned_to_) + model.getAssignedRouteCode()+" - " +model.getAssignedRouteName());
        holder.tvAssignedToDate.setText(cContext.getResources().getString(R.string.assigned_to_date_)+ model.getAssignedToDate());

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)

    @Override
    public int getItemCount() {
        return troubleShootData.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvAssignedTo,tvAssignedToDate,tvAssignedDate;
        LinearLayout liDivider;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvAssignedDate = itemView.findViewById(R.id.tv_service_request_assigned_point1);
            tvAssignedTo = itemView.findViewById(R.id.tv_service_request_assigned_point2);
            tvAssignedToDate = itemView.findViewById(R.id.tv_service_request_assignedpoint3);
            liDivider = itemView.findViewById(R.id.lin_divider);
        }
    }
}