package com.product.sfa.merchandisingothers.tasks.taskheader;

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

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.tasks.taskdetails.TaskDetailActivity;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class TaskHeaderAdapter extends RecyclerView.Adapter<TaskHeaderAdapter.ViewHolder>{

    private String copPage = "customerOperation";
    private String ahPage = "AH";
    private Context cContext;
    private ArrayList<TasksHeaderArrayList> dataModel;
    String fromPage;
    Animation fadeInAnimation;



    public TaskHeaderAdapter(Context cContext, ArrayList<TasksHeaderArrayList> dataModel, String fromPage) {
        this.cContext = cContext;
        this.dataModel = dataModel;
        this.fromPage = fromPage;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);

    }

    @Override
    public TaskHeaderAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_task_header, parent, false);
        return new TaskHeaderAdapter.ViewHolder(view);

    }


    @Override
    public void onBindViewHolder(TaskHeaderAdapter.@NonNull ViewHolder holder, int position) {

        final TasksHeaderArrayList model = dataModel.get(position);

        DateTimeModel dateTimeModel = new DateTimeModel();
        dateTimeModel.setValue(model.getCreatedDate());
        dateTimeModel.setFromFormat("dd-MMM-yyyy");
        dateTimeModel.setToFormat("dd MMM yyyy");

        DateTimeModel dateTimeModel2 = new DateTimeModel();
        dateTimeModel2.setValue(model.getDueDate());
        dateTimeModel2.setFromFormat("dd-MMM-yyyy");
        dateTimeModel2.setToFormat("dd MMM yyyy");

        holder.tvName.setText(model.getCst_cus_ID());
        holder.tvCreatedDate.setText( DateTimeUtils.parseTwoDateFormats(dateTimeModel));
        holder.tvDueDate.setText( DateTimeUtils.parseTwoDateFormats(dateTimeModel2));
        holder.tvTaskNumber.setText(model.getCst_Name());

        if(fromPage.equals(copPage)) {
            if (model.getIs_Done().equals("Y")) {
                holder.ivDone.setVisibility(View.VISIBLE);
                holder.ivDone.setImageDrawable(cContext.getResources().getDrawable(R.drawable.done));
            } else {
                if(model.getCst_MandColumns().equals("Y")){
                    holder.ivDone.setVisibility(View.VISIBLE);
                    holder.ivDone.setImageDrawable(cContext.getResources().getDrawable(R.drawable.mandatory));
                }else {
                    holder.ivDone.setVisibility(View.INVISIBLE);
                }

            }
        }else{
            holder.ivDone.setVisibility(View.INVISIBLE);
        }
        if(fromPage.equals("kpi") || fromPage.equals("ahHome")){
            holder.rlCusDetails.setVisibility(View.VISIBLE);
            holder.tvCusCode.setText(model.getCusCode());
            holder.tvCusName.setText(model.getCusName());
        }
        else {
            holder.rlCusDetails.setVisibility(View.GONE);
        }
        holder.relParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.relParent.startAnimation(fadeInAnimation);


                Intent intent = new Intent(cContext, TaskDetailActivity.class);
                intent.putExtra("fromPage",fromPage);
                intent.putExtra("transaction_id",model.getTransaction_id());
                intent.putExtra("customer_id",model.getCst_cus_ID());

                intent.putExtra("cst_id",model.getCst_ID());
                if(model.getIs_Done().equals("Y")){
                    intent.putExtra("isEdit",true);
                }else{
                    intent.putExtra("isEdit",false);
                }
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
