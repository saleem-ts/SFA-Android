package com.product.sfa.merchandisingothers.customerActivity;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CustomerActivityDetailAdapter extends RecyclerView.Adapter<CustomerActivityDetailAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<CustomerTaskDataModel> CusList;
    String fromPage;
    String transaction_id;
    String customer_id;
    LanguageManager languageManager;


    public CustomerActivityDetailAdapter(Context cContext, ArrayList<CustomerTaskDataModel> collectionList,String fromPage,String transaction_id,String customer_id) {
        this.cContext = cContext;
        this.CusList = collectionList;
        this.fromPage = fromPage;
        this.transaction_id = transaction_id;
        this.customer_id = customer_id;
        languageManager = new LanguageManager(cContext);

    }
    @Override
    public CustomerActivityDetailAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int ViewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_customer_detail, parent, false);
        return new CustomerActivityDetailAdapter.ViewHolderCustomer(view);
    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(CustomerActivityDetailAdapter.@NonNull ViewHolderCustomer holder, int position) {

        final CustomerTaskDataModel model = CusList.get(position);

        if (languageManager.getLang().equals("en")){
            holder.tvTask.setText(model.getTaskDetailName());
            holder.tvType.setText(model.getTaskType());}
        else{
            holder.tvType.setText(model.getTaskTypeArabic());
            holder.tvTask.setText(model.getTaskDetailNameArabic());
        }
        holder.tvDueDate.setText(model.getDueDate());

        if(model.getStatus().equals("C")){
            holder.ivTick.setVisibility(View.VISIBLE);
        }else {
            holder.ivTick.setVisibility(View.INVISIBLE);
        }

        holder.rlParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(fromPage.equals("ah") || fromPage.equals("ahHome")|| fromPage.equals("kpi")){
                    if(model.getStatus().equals("C")){
                        IntentToDetail(position);
                    }
                }else{
                    IntentToDetail(position);
                }
            }
        });

    }

    @Override
    public int getItemCount() {
        return CusList.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvTask,tvType,tvDueDate;
        ImageView ivTick;
        RelativeLayout rlParent;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvTask = itemView.findViewById(R.id.tv_task_customer_activity_adapter);
            tvType = itemView.findViewById(R.id.tv_type_customer_activity_adapter);
            tvDueDate = itemView.findViewById(R.id.tv_due_date_customer_activity_adapter);
            ivTick = itemView.findViewById(R.id.iv_done_loadin_adapter);
            rlParent = itemView.findViewById(R.id.rl_customer_activity_adapter);

        }
    }
    public void upDateList(ArrayList<CustomerTaskDataModel> list) {

        CusList = list;
        notifyDataSetChanged();
    }
    public  void IntentToDetail(int pos){
        final CustomerTaskDataModel model = CusList.get(pos);
        Intent intent = new Intent(cContext, CheckPointDetailActivity.class);
        intent.putExtra("startDate", model.getStartDate());
        intent.putExtra("endDate", model.getEndDate());
        intent.putExtra("fromPage", fromPage);
        intent.putExtra("taskName", model.getTaskName());
        intent.putExtra("chkPointCount", model.getCheckpointCount());
        intent.putExtra("taskId", model.getTaskId());
        intent.putExtra("status", model.getStatus());
        intent.putExtra("tskDetailId", model.getTaskDetailId());
        intent.putExtra("taskDueDate", model.getDueDate());
        intent.putExtra("transaction_id", transaction_id);
        intent.putExtra("taskCode", model.getTaskCode());
        intent.putExtra("customer_id", customer_id);
        if (languageManager.getLang().equals("en")) {
            intent.putExtra("taskType", model.getTaskType());
            intent.putExtra("taskDetailName", model.getTaskDetailName());
            intent.putExtra("taskDetailDesc", model.getTaskDetailDesc());
            intent.putExtra("taskDesc", model.getTaskDesc());
        } else {
            intent.putExtra("taskType", model.getTaskTypeArabic());
            intent.putExtra("taskDetailName", model.getTaskDetailNameArabic());
            intent.putExtra("taskDetailDesc", model.getTaskDescDetailArabic());
            intent.putExtra("taskDesc", model.getTaskDescArabic());
        }
        cContext.startActivity(intent);

    }
}
