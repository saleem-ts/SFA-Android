package com.product.sfa.actionhistory.AHCustomerActivity;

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

public class AHCustomerActivityHeaderAdapter extends RecyclerView.Adapter<AHCustomerActivityHeaderAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<AHCustomerActivityDataModel> taskList;
    LanguageManager languageManager;
    Animation fadeInAnimation;
    String fromPage,transaction_id;


    public AHCustomerActivityHeaderAdapter(Context cContext, ArrayList<AHCustomerActivityDataModel> taskList,String frompage,String transaction_id) {
        this.cContext = cContext;
        this.taskList = taskList;
        this.fromPage=frompage;
        this.transaction_id=transaction_id;
        languageManager = new LanguageManager(cContext);
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);


    }

    @NonNull
    @Override
    public AHCustomerActivityHeaderAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_ah_activity_header_adapter, parent, false);
        return new AHCustomerActivityHeaderAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(ViewHolderCustomer holder, int position) {
        final AHCustomerActivityDataModel model = taskList.get(position);
        holder.tvCusCode.setText(model.getCusCode());
        holder.tvCusName.setText(model.getCusName());
        holder.taskID.setText(model.getCah_Code());
        holder.taskName.setText(model.getCah_Name());
        holder.date.setText(model.getEndDate());
        holder.checkpointCount.setText(model.getDetailCount());
        holder.status.setText(model.getCompletedCount()+"/"+model.getDetailCount());
        holder.taskStatus.setText(cContext.getResources().getText(R.string.Completed));

        holder.relParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.relParent.startAnimation(fadeInAnimation);

                Intent intent = new Intent(cContext, AHCustomerActivityDetailActivity.class);
                intent.putExtra("startDate", model.getStartDate());
                intent.putExtra("endDate", model.getEndDate());
                intent.putExtra("cahname", model.getCah_Name());
                intent.putExtra("cahdes", model.getCah_Description());
                intent.putExtra("cahid", model.getCah_Id());
                intent.putExtra("fromPage", fromPage);
                intent.putExtra("transaction_id", transaction_id);
                cContext.startActivity(intent);

            }  });
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView taskID, taskName, date, checkpointCount, status, taskStatus,tvCusName,tvCusCode;
        RelativeLayout relParent,rlCusDetails;
        public ViewHolderCustomer(View itemView) {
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
