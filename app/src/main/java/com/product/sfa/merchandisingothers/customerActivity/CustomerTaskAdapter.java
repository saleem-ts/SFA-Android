package com.product.sfa.merchandisingothers.customerActivity;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CustomerTaskAdapter extends RecyclerView.Adapter<CustomerTaskAdapter.ViewHolderCustomer> {

    String fromPage;
    String transaction_id;
    String customer_id;
    private Context cContext;
    private ArrayList<CustomerTaskDataModel> taskList;
    LanguageManager languageManager;
    Animation fadeInAnimation;


    public CustomerTaskAdapter(Context cContext, ArrayList<CustomerTaskDataModel> taskList, String fromPage, String transaction_id, String customer_id) {
        this.cContext = cContext;
        this.taskList = taskList;
        this.fromPage = fromPage;
        this.transaction_id = transaction_id;
        this.customer_id = customer_id;
        languageManager = new LanguageManager(cContext);
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);


    }

    @NonNull
    @Override
    public CustomerTaskAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_task_adapter, parent, false);
        return new CustomerTaskAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull CustomerTaskAdapter.ViewHolderCustomer holder, int position) {
        final CustomerTaskDataModel model = taskList.get(position);
        holder.taskID.setText(model.getTaskCode());
        if (languageManager.getLang().equals("en")){
            holder.taskName.setText(model.getTaskName());}
        else {
            holder.taskName.setText(model.getTaskNameArabic());
        }
        holder.date.setText(model.getEndDate());
        holder.checkpointCount.setText(model.getCheckpointCount());

        if (Integer.parseInt(model.getCount()) > 0) {
            holder.status.setVisibility(View.VISIBLE);
            holder.status.setText(model.getCount() + "/" + model.getCheckpointCount());
            holder.taskStatus.setText(cContext.getResources().getText(R.string.Completed));
            if (model.getCount().equals(model.getCheckpointCount())) {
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

        if(fromPage.equals("kpi") || fromPage.equals("ahHome")){
            holder.rlCusDetails.setVisibility(View.VISIBLE);
            holder.tvCusName.setText(model.getCusName());
            holder.tvCusCode.setText(model.getCusCode());
        }
        else {
            holder.rlCusDetails.setVisibility(View.GONE);
        }
        holder.relParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.relParent.startAnimation(fadeInAnimation);

                Intent intent = new Intent(cContext, CustomerActivityDetail.class);
                intent.putExtra("startDate", model.getStartDate());
                intent.putExtra("endDate", model.getEndDate());
                intent.putExtra("fromPage", fromPage);
                if (languageManager.getLang().equals("en")) {
                    intent.putExtra("taskName", model.getTaskName());
                    intent.putExtra("taskDesc", model.getTaskDesc());
                }else {
                    intent.putExtra("taskName", model.getTaskNameArabic());
                    intent.putExtra("taskDesc", model.getTaskDescArabic());
                }
                if(fromPage.equals("kpi")) {
                    intent.putExtra("customer_id", model.getCusId());
                    intent.putExtra("transaction_id", model.getTransactionId());
                }
                else {
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                }
                intent.putExtra("chkPointCount", model.getCheckpointCount());
                intent.putExtra("taskId", model.getTaskId());
                intent.putExtra("status", model.getStatus());
                cContext.startActivity(intent);

            }
        });

    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    public void updateList(ArrayList<CustomerTaskDataModel> list) {
        taskList = list;
        notifyDataSetChanged();

    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView taskID, taskName, date, checkpointCount, status, taskStatus,tvCusName,tvCusCode;
        RelativeLayout relParent,rlCusDetails;


        public ViewHolderCustomer(@NonNull View itemView) {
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

        }
    }
}

