package com.product.sfa.actionhistory.FieldServiceActionHistory.AHServiceRequest;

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
import com.product.sfa.actionhistory.FieldServiceActionHistory.AHServiceRequest.AHServiceRequestDetail.AHServiceRequestDetailActivity;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AHServiceRequest.PreviousServiceRequest.AHPreviousServiceRequestActivity;
import com.product.sfa.fieldservice.servicerequest.previousrequest.PreviousServiceRequestActivity;
import com.product.sfa.fieldservice.servicerequest.servicerequestdetail.ServiceRequestDetailActivity;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class ServiceRequestAdapter extends RecyclerView.Adapter<ServiceRequestAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<ServiceRequestDataModel> invList;

    public ServiceRequestAdapter(Context cContext, ArrayList<ServiceRequestDataModel> invList) {
        this.cContext = cContext;
        this.invList = invList;
    }


    @NonNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.servicerequestadapter, parent, false);

        return new ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderCustomer holder, int position) {
        final ServiceRequestDataModel model = invList.get(position);
         holder.tvdate.setText(model.getCreatedDate());
        holder.tvServicereq.setText(model.getSnr_Code());
        holder.tvServiceItem.setText(model.getAst_Code() + "-" + model.getAst_Name());
        holder.tvServiceref.setText(model.getAtm_Code() + "-" +model.getAtm_Name());
        holder.tvStatus.setText(model.getStatus());

        if(model.getStatus().equals("RS"))
        {
            holder.tvStatus.setText(cContext.getResources().getString(R.string.Resolved));

        }else if(model.getStatus().equals("AT"))
        {
            holder.tvStatus.setText(cContext.getResources().getString(R.string.Action_Taken));
        }
        else if(model.getStatus().equals("AS"))
        {
            holder.tvStatus.setText(cContext.getResources().getString(R.string.Assigned));
        }
        else if(model.getStatus().equals("OP"))
        {
            holder.tvStatus.setText(cContext.getResources().getString(R.string.open));

        }        holder.rlparent.setOnClickListener(view -> {
            if(model.getStatus().equals("OP")){
                Intent intent = new Intent(cContext, AHServiceRequestDetailActivity.class);
                intent.putExtra("troubleshoot_id","1,2");
                intent.putExtra("status",model.getStatus());
                intent.putExtra("AssignedRoute","1,2");
                intent.putExtra("AssignedDate","1,2");
                intent.putExtra("DateTime", model.getCreatedDate());
                intent.putExtra("seqNo",model.getServiceReqID());
                intent.putExtra("assetCode",model.getAtm_Name());
                intent.putExtra("compId",model.getAtm_ID());
                intent.putExtra("assettype",model.getAst_Name());
                intent.putExtra("ServiceReqId",model.getServiceReqID());
//                intent.putExtra("remark",model.());
//                intent.putExtra("serialNum",list.getSerialNum());
//                intent.putExtra("complaintType",list.getComplaintType());
                cContext.startActivity(intent);
            }else {
                Intent intent = new Intent(cContext,
                        AHPreviousServiceRequestActivity.class);
                intent.putExtra("req_id",model.getServiceReqID());
                cContext.startActivity(intent);
            }
        });
    }



    @Override
    public int getItemCount() {
        return invList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvdate, tvTime, tvServicereq, tvServiceItem, tvServiceref, tvStatus;
          RelativeLayout rlparent;
        public ViewHolderCustomer(View itemView) {
            super(itemView);
            tvdate = itemView.findViewById(R.id.tv_service_date);
            tvServicereq = itemView.findViewById(R.id.tv_service_req);
            tvServiceItem = itemView.findViewById(R.id.tv_service_item);
            tvServiceref = itemView.findViewById(R.id.tv_service_ref);
            tvStatus = itemView.findViewById(R.id.tv_service_status);
            rlparent = itemView.findViewById(R.id.rl_parent);

        }
    }

    public void updateList(ArrayList<ServiceRequestDataModel> list) {
        invList = list;
        notifyDataSetChanged();
    }
}


