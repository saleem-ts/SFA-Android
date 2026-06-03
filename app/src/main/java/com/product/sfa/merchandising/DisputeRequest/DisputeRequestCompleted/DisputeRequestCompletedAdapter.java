package com.product.sfa.merchandising.DisputeRequest.DisputeRequestCompleted;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.merchandising.DisputeRequest.DisputeRequestCompleted.DisputeRequestCompletedDetail.DisputeRequestCompletedDetailActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;



public class DisputeRequestCompletedAdapter extends  RecyclerView.Adapter<DisputeRequestCompletedAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<DisputeRequestCompletedModel> statusList;

    public DisputeRequestCompletedAdapter(Context cContext, ArrayList<DisputeRequestCompletedModel> statusList) {
        this.cContext = cContext;
        this.statusList = statusList;
    }
    @Override
    public DisputeRequestCompletedAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_dispute_request_completed, parent, false);
        return new DisputeRequestCompletedAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {

        final DisputeRequestCompletedModel model = statusList.get(position);
        try {
            holder.tvDrAmount.setText(model.getAmount());
            holder.tvDrNumber.setText(model.getRequestNumber());
            holder.tvOtherSt.setText(model.getType() + " | " + model.getCreatedDate());
            holder.tvStatus.setText(model.getStatus());


            if (model.getStatus().equals("A")) {
                holder.tvStatus.setText(cContext.getResources().getString(R.string.approved));
                holder.tvStatus.setTextColor(Color.parseColor("#58A753"));

            } else if (model.getStatus().equals("R")) {
                holder.tvStatus.setText(cContext.getResources().getString(R.string.rejected));
                holder.tvStatus.setTextColor(Color.parseColor("#FF0000"));
            }

            holder.rlDrdetailAdapter.setOnClickListener(view -> {
                Intent intent = new Intent(cContext, DisputeRequestCompletedDetailActivity.class);
                intent.putExtra("RequestNumber", model.getRequestNumber());
                intent.putExtra("RequestID", model.getRequestID());
                intent.putExtra("OtherInfo", model.getOtherInfo());
                intent.putExtra("Remark", model.getRemark());
                intent.putExtra("Image", model.getImage());
                intent.putExtra("Amount", model.getAmount());
                intent.putExtra("Type", model.getType());
                intent.putExtra("Status", model.getStatus());
                intent.putExtra("ResponseRemark", model.getResponseRemark());
                intent.putExtra("CreatedDate", model.getCreatedDate());


                cContext.startActivity(intent);

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }


    @Override
    public int getItemCount() {
        return statusList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvDrNumber,tvDrAmount,tvOtherSt,tvStatus;
        RelativeLayout rlDrdetailAdapter;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvDrAmount  = itemView.findViewById(R.id.tv_open_number_request);
            tvDrNumber = itemView.findViewById(R.id.tv_request_number);
            tvOtherSt = itemView.findViewById(R.id.tv_other_request);

            rlDrdetailAdapter = itemView.findViewById(R.id.rl_dispute_request_completed_adapter);
            tvStatus = itemView.findViewById(R.id.tv_select_all_listing_count);


        }
    }
    public void updateList(ArrayList<DisputeRequestCompletedModel> list) {
        statusList = list;
        notifyDataSetChanged();

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }
}