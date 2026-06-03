package com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob;


import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.ServiceJobDetail.AHServiceJobDetailActivity;
import com.product.sfa.actionhistory.loadout.loadoutdetails.LoadOutDetailsHistoryActivity;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class AllServiceJobAdapter extends  RecyclerView.Adapter<AllServiceJobAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<AllServiceJobDataModel> invList;

    public AllServiceJobAdapter(Context cContext, ArrayList<AllServiceJobDataModel> invList) {
        this.cContext = cContext;
        this.invList = invList;
    }


    @NonNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.service_job_adapter_design, parent, false);

        return new ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderCustomer holder, int position) {
        final AllServiceJobDataModel model = invList.get(position);
        holder.tvServiceJobHeader.setText(model.getSnr_Code());
        holder.tvAssetName.setText(model.getAst_Code() + " - " + model.getAst_Name());
        holder.tvAssetReference.setText(model.getCusCode() + " - " + model.getCusName());
        holder.tvStatus.setText(model.getStatus());
          if(model.getStatus().equals("RS"))
          {
              holder.tvStatus.setText(cContext.getResources().getString(R.string.Resolved));

          }else if(model.getStatus().equals("AT"))
          {
              holder.tvStatus.setText(cContext.getResources().getString(R.string.Action_Taken));
          }
          else if(model.getStatus().equals("OP"))
          {
              holder.tvStatus.setText(cContext.getResources().getString(R.string.Open));

          }
        holder.cvParent.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, AHServiceJobDetailActivity.class);
            intent.putExtra("ServiceReqNo",model.getSnr_Code());
            intent.putExtra("req_id",model.getServiceReqID());
            intent.putExtra("AssetSerialNo",model.getAtm_Code());
            intent.putExtra("AssetType",model.getAst_Name());
            intent.putExtra("ComplaintType",model.getComplaintType());
            intent.putExtra("ComplaintTitle",model.getComplaintTitle());
            intent.putExtra("ReqComments",model.getReqComments());
            intent.putExtra("ReqImages",model.getReqImages());
            intent.putExtra("CreatedDate",model.getCreatedDate());
            cContext.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return invList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvServiceJobHeader,tvAssetName,tvStatus,tvAssetReference;
        CardView cvParent;
        public ViewHolderCustomer(View view) {
            super(view);
            tvServiceJobHeader = itemView.findViewById(R.id.tv_service_job_header);
            tvAssetName = itemView.findViewById(R.id.tv_service_header_desc);
            tvStatus = itemView.findViewById(R.id.tv_service_status);
            tvAssetReference = itemView.findViewById(R.id.tv_service_reference);
            cvParent = itemView.findViewById(R.id.cv_service_job_detail);
        }
    }
    public void updateList(ArrayList<AllServiceJobDataModel> list) {
        invList = list;
        notifyDataSetChanged();

    }
}



