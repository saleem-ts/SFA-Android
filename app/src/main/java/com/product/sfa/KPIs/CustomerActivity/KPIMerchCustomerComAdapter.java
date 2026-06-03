package com.product.sfa.KPIs.CustomerActivity;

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

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class KPIMerchCustomerComAdapter extends RecyclerView.Adapter<KPIMerchCustomerComAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<CustomerActivityArrayList> dataModel;
    public KPIMerchCustomerComAdapter(Context cContext, ArrayList<CustomerActivityArrayList> dataModel) {
        this.cContext = cContext;
        this.dataModel = dataModel;
    }

    @NonNull
    @NotNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_kpi_task_adapter, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolder holder, int position) {
        final CustomerActivityArrayList model = dataModel.get(position);
        holder.taskID.setText(model.getCah_Code());
        holder.taskName.setText(model.getCah_Name());
        holder.date.setText(model.getCah_EndDate());
        holder.status.setText(model.getStatus());
        holder.status.setTextColor(cContext.getResources().getColor(R.color.green_one));

        holder.rlCusDetails.setVisibility(View.VISIBLE);
        holder.tvCusName.setText(model.getCus_Name());
        holder.tvCusCode.setText(model.getCus_Code());
        holder.tvCreatedDate.setText(model.getTransDate());
        holder.checkpointCount.setText(model.getDetailCount());

        if (Integer.parseInt(model.getCompletedCount()) > 0) {
            holder.status.setVisibility(View.VISIBLE);
            holder.status.setText(model.getCompletedCount() + "/" + model.getDetailCount());
            holder.taskStatus.setText(cContext.getResources().getText(R.string.Completed));
            if (model.getCompletedCount().equals(model.getDetailCount())) {
                holder.taskStatus.setTextColor(cContext.getResources().getColor(R.color.green_one));
                holder.status.setTextColor(cContext.getResources().getColor(R.color.green_one));

            } else {
                holder.taskStatus.setTextColor(cContext.getResources().getColor(R.color.orange_one));
                holder.status.setTextColor(cContext.getResources().getColor(R.color.orange_one));
            }

        } else {
            holder.status.setVisibility(View.GONE);
            holder.taskStatus.setText(cContext.getResources().getText(R.string.Not_yet_started));
            holder.taskStatus.setTextColor(cContext.getResources().getColor(R.color.red_dark));
        }



        holder.relParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(cContext, KPIMerchCustomerActivityDetail.class);
                intent.putExtra("startDate", model.getCah_StartDate());
                intent.putExtra("endDate", model.getCah_EndDate());
                intent.putExtra("fromPage", "Open");
                intent.putExtra("taskName", model.getCah_Name());
                intent.putExtra("taskDesc", model.getCah_Description());
                intent.putExtra("taskId", model.getCah_id());
                intent.putExtra("status", model.getStatus());
                intent.putExtra("detailcount", model.getDetailCount());
                cContext.startActivity(intent);

            }
        });
    }

    @Override
    public int getItemCount() {
        return dataModel.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView taskID, taskName, date, checkpointCount, status, taskStatus,tvCusName,tvCusCode,tvCreatedDate;
        RelativeLayout relParent,rlCusDetails;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            taskID = itemView.findViewById(R.id.task_id);
            taskName = itemView.findViewById(R.id.task_name);
            date = itemView.findViewById(R.id.date);
            checkpointCount = itemView.findViewById(R.id.checkpoint_val);
            status = itemView.findViewById(R.id.status_data);
            relParent = itemView.findViewById(R.id.rl_cus_activity);
            taskStatus = itemView.findViewById(R.id.status_name);
            tvCusName = itemView.findViewById(R.id.task_cus_name);
            rlCusDetails = itemView.findViewById(R.id.rl_cus_details_task_adapter);
            tvCusCode = itemView.findViewById(R.id.task_cus_code);
            tvCreatedDate = itemView.findViewById(R.id.tv_created_date);

        }
    }

    public void updateList(ArrayList<CustomerActivityArrayList> list) {
        dataModel = list;
        notifyDataSetChanged();

    }
}
