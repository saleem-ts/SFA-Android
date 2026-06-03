package com.product.sfa.KPIs.Tasks;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.Tasks.TasksDetail.KPITaskDetailActivity;
import com.product.sfa.R;
import com.product.sfa.merchandisingothers.tasks.taskheader.TasksHeaderArrayList;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class KPIMerchCompletedAdapter extends RecyclerView.Adapter<KPIMerchCompletedAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<TasksHeaderArrayList> dataModel;
    Animation fadeInAnimation;
    public KPIMerchCompletedAdapter(Context cContext, ArrayList<TasksHeaderArrayList> dataModel) {
        this.cContext = cContext;
        this.dataModel = dataModel;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }
    @NonNull
    @NotNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_kpis_task_header1, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolder holder, int position) {
        final TasksHeaderArrayList model = dataModel.get(position);

        DateTimeModel dateTimeModel = new DateTimeModel();
        dateTimeModel.setValue(model.getCreatedDate());
        dateTimeModel.setFromFormat("dd-MMM-yyyy");
        dateTimeModel.setToFormat("dd MMM yyyy");

        DateTimeModel dateTimeModel2 = new DateTimeModel();
        dateTimeModel2.setValue(model.getDueDate());
        dateTimeModel2.setFromFormat("dd-MMM-yyyy");
        dateTimeModel2.setToFormat("dd MMM yyyy");

        holder.tvName.setText(model.getCst_cusName());
        holder.tvCreatedDate.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel));
        holder.tvDueDate.setText( DateTimeUtils.parseTwoDateFormats(dateTimeModel2));
        holder.tvTaskNumber.setText(model.getCst_Name());
        holder.rlCusDetails.setVisibility(View.GONE);
        holder.relParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.relParent.startAnimation(fadeInAnimation);
                Intent intent = new Intent(cContext, KPITaskDetailActivity.class);
                intent.putExtra("fromPage","completed");
                intent.putExtra("cus_name",model.getCst_cusName());
                intent.putExtra("created_date",DateTimeUtils.parseTwoDateFormats(dateTimeModel));
                intent.putExtra("due_date",DateTimeUtils.parseTwoDateFormats(dateTimeModel2));
                intent.putExtra("cst_id",model.getCst_ID());
                intent.putExtra("cst_cus_id",model.getCst_cus_ID());
                intent.putExtra("Cst_brd_ID",model.getCst_brd_ID());
                intent.putExtra("Cst_Name",model.getCst_Name());
                intent.putExtra("Cst_Status",model.getCst_Status());
                intent.putExtra("Cst_brd_Name",model.getCst_brd_Name());
                intent.putExtra("Cst_Desc",model.getCst_Desc());
                intent.putExtra("Cst_ReferenceImage",model.getCst_ReferenceImage());
                intent.putExtra("Image",model.getImage());
                intent.putExtra("Remarks",model.getRemarks());
                cContext.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return dataModel.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {


        TextView tvName,tvTaskNumber,tvCreatedDate,tvDueDate,tvCusName,tvCusCode;
        RelativeLayout relParent,rlCusDetails;
        ImageView ivDone;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvName = itemView.findViewById(R.id.tv_task_header_name_adapter);
            tvTaskNumber = itemView.findViewById(R.id.tv_task_header_task_number_adapter);
            tvCreatedDate = itemView.findViewById(R.id.tv_task_header_created_date_adapter);
            tvDueDate = itemView.findViewById(R.id.tv_task_header_due_date_adapter);
            relParent = itemView.findViewById(R.id.rl_task_header_adapter);
            ivDone = itemView.findViewById(R.id.iv_task_header_tick);
            rlCusDetails = itemView.findViewById(R.id.rl_cus_details_task);
            tvCusCode = itemView.findViewById(R.id.task_cus_code);
            tvCusName = itemView.findViewById(R.id.task_cus_name);

        }
    }

    public void updateList(ArrayList<TasksHeaderArrayList> list) {
        dataModel = list;
        notifyDataSetChanged();

    }
}
