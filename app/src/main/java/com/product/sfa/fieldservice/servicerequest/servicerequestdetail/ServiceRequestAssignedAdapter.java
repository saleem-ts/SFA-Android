package com.product.sfa.fieldservice.servicerequest.servicerequestdetail;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ServiceRequestAssignedAdapter extends RecyclerView.Adapter<ServiceRequestAssignedAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<CaptureImageAssetTrackingArrayList> troubleShootData;

    public ServiceRequestAssignedAdapter(Context cContext, ArrayList<CaptureImageAssetTrackingArrayList> troubleShootData){
        this.cContext = cContext;
        this.troubleShootData = troubleShootData;
    }

    @Override
    public ServiceRequestAssignedAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int ViewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.servicerequest_assigned_adapter, parent, false);
        return new ServiceRequestAssignedAdapter.ViewHolderCustomer(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(ServiceRequestAssignedAdapter.@NonNull ViewHolderCustomer holder, int position) {

        final CaptureImageAssetTrackingArrayList model = troubleShootData.get(position);

        if (position == troubleShootData.size() - 1) {
            holder.liDivider.setVisibility(View.GONE);
        }


        holder.tvAssignedDate.setText(cContext.getResources().getString(R.string.assigned_date_) +model.getAssignedDate());
        holder.tvAssignedTo.setText(cContext.getResources().getString(R.string.assigned_to_) + model.getAssignedRouteCode()+" - " +model.getAssignedRouteName());
        holder.tvAssignedToDate.setText(cContext.getResources().getString(R.string.assigned_to_date_) + model.getAssignedToDate());

    }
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
