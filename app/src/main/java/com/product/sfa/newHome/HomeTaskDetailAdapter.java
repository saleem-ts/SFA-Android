package com.product.sfa.newHome;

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

import com.product.sfa.KPIs.Tasks.TasksDetail.KPITaskDetailActivity;
import com.product.sfa.R;
import com.product.sfa.merchandisingothers.tasks.taskheader.TasksHeaderArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerTasksDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class HomeTaskDetailAdapter extends RecyclerView.Adapter<HomeTaskDetailAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<CustomerTasksDataModel> dataModel;
    Animation fadeInAnimation;
    public HomeTaskDetailAdapter(Context cContext, ArrayList<CustomerTasksDataModel> dataModel) {
        this.cContext = cContext;
        this.dataModel = dataModel;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }
    @NotNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_home_task_detail, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolder holder, int position) {
        final CustomerTasksDataModel model = dataModel.get(position);
        try {
            DateTimeModel dateTimeModel = new DateTimeModel();
            dateTimeModel.setValue(model.getCreatedDate());
            dateTimeModel.setFromFormat("dd-MMM-yyyy");
            dateTimeModel.setToFormat("dd MMM yyyy");

            DateTimeModel dateTimeModel2 = new DateTimeModel();
            dateTimeModel2.setValue(model.getDueDate());
            dateTimeModel2.setFromFormat("dd-MMM-yyyy");
            dateTimeModel2.setToFormat("dd MMM yyyy");

            holder.tvName.setText(model.getCus_name());
            holder.tvCreatedDate.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel));
            holder.tvDueDate.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel2));
            holder.tvTaskNumber.setText(model.getCst_name());
            holder.rlCusDetails.setVisibility(View.GONE);
            if (model.getChecked())
                holder.ivDone.setVisibility(View.VISIBLE);
            else
                holder.ivDone.setVisibility(View.GONE);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    public int getItemCount() {
        return dataModel.size();
    }
    private void showAlertDialog (String title, String description, String postiveBtn, String negtiveBtn, String tag){

        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) cContext)
                .isCancelable(false)
                .show();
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

    public void updateList(ArrayList<CustomerTasksDataModel> list) {
        dataModel = list;
        notifyDataSetChanged();

    }
}
