package com.product.sfa.fieldservice.servicejob.serviceJobKpi;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import com.product.sfa.fieldservice.servicerequest.closedrequest.resolvedrequestdetail.ResolvedRequestHeaderActivity;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class ServiceRequestDetailKpiAdapter extends RecyclerView.Adapter<ServiceRequestDetailKpiAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<ServiceJobKpiDataModel> ser_list;



    public ServiceRequestDetailKpiAdapter(Context cContext,ArrayList<ServiceJobKpiDataModel> ser_list) {
        this.cContext = cContext;
        this.ser_list = ser_list;
    }

    @Override
    public ServiceRequestDetailKpiAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.service_request_detail_kpi_adapter, parent, false);

        return new ServiceRequestDetailKpiAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ServiceRequestDetailKpiAdapter.ViewHolderCustomer holder, int position) {
        final ServiceJobKpiDataModel model = ser_list.get(position);
        holder.tvdate.setText(model.getCreatedDate() + " | " + model.getCreatedTime());
        holder.tvServicereq.setText(model.getRequestCode());
        holder.tvServiceItem.setText(model.getAssetTypeCode()+"-"+ model.getAssetType());
        holder.tvCount.setText(model.getJobCount());
        holder.tvStatus.setText(model.getStatus());
//        if(model.getStatus().equals("Open")) {
//            holder.tvStatus.setTextColor(Color.b);
//        }
//        else  if(model.getStatus().equals("Resolved")) {
//            holder.tvStatus.setTextColor(Color.GREEN);
//        }
//        else  if(model.getStatus().equals("Assigned")) {
//            holder.tvStatus.setTextColor(Color.RED);
//        }
        holder.rlparent.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, ResolvedRequestHeaderActivity.class);
            intent.putExtra("req_id",model.getRequestID());
            intent.putExtra("req_Code",model.getRequestCode());
            intent.putExtra("Created_on",model.getCreatedDate() + " | " + model.getCreatedTime());
            intent.putExtra("Closed_on",model.getCreatedDate() + " | " + model.getCreatedTime());
            cContext.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {

        return ser_list.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvdate, tvCount, tvServicereq, tvServiceItem, tvServiceref, tvStatus;
        RelativeLayout rlparent;
        CardView cv_parent;
        public ViewHolderCustomer(View itemview) {
            super(itemview);
            tvdate = itemView.findViewById(R.id.tv_service_date);
            tvStatus = itemView.findViewById(R.id.tv_status);
            tvServicereq = itemView.findViewById(R.id.tv_service_req);
            tvServiceItem = itemView.findViewById(R.id.tv_service_item);
            tvServiceref = itemView.findViewById(R.id.tv_service_ref);
            tvCount = itemView.findViewById(R.id.tv_service_Count);
            rlparent = itemView.findViewById(R.id.rl_service_request_kpi);
        }
    }
    public void updateList(ArrayList<ServiceJobKpiDataModel> list) {
        ser_list = list;
        notifyDataSetChanged();
    }
}
