package com.product.sfa.actionhistory.disputeRequest;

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
import com.product.sfa.merchandising.DisputeRequest.DisputeRequestCompleted.DisputeRequestCompletedDetail.DisputeRequestCompletedDetailActivity;
import com.product.sfa.merchandising.DisputeRequest.DisputeRequestHomeModel;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class DisputeRequestAdapter extends RecyclerView.Adapter<DisputeRequestAdapter.ViewHolderCustomer> {
    String customer_id;
    private Context cContext;
    private ArrayList<DisputeRequestHomeModel> requestList;

    public DisputeRequestAdapter(Context cContext, ArrayList<DisputeRequestHomeModel> requestList,String customer_id) {
        this.cContext = cContext;
        this.requestList = requestList;
        this.customer_id = customer_id;
    }
    @NonNull
    @NotNull
    @Override
    public DisputeRequestAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_dispute_request_home, parent, false);
        return new DisputeRequestAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull DisputeRequestAdapter.ViewHolderCustomer holder, int position) {
        final DisputeRequestHomeModel model = requestList.get(position);
        holder.tvDrNumber.setText(model.getRequestNumber());
        holder.tvDrAmount.setText(model.getAmount());
        holder.tvVoidFlag.setText(model.getType());
        holder.tvDrDate.setText(model.getCreatedDate());



        holder.rlDrHomeAdapter.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, DisputeRequestCompletedDetailActivity.class);
            intent.putExtra("RequestNumber",model.getRequestNumber());
            intent.putExtra("RequestID",model.getRequestID());
            intent.putExtra("customer_id",model.getCus_ID());
            intent.putExtra("OtherInfo",model.getOtherInfo());
            intent.putExtra("Remark",model.getRemark());
            intent.putExtra("Image",model.getImage());
            intent.putExtra("Status",model.getStatus());
            intent.putExtra("Amount",model.getAmount());
            intent.putExtra("Type",model.getType());
            intent.putExtra("ResponseRemark","");
            intent.putExtra("CreatedDate",model.getCreatedDate());
            intent.putExtra("frompage","detail");


            cContext.startActivity(intent);

        });
    }

    @Override
    public int getItemCount() {
        return requestList.size();
    }
    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvDrNumber, tvDrDate, tvDrTime,tvDrAmount,tvVoidFlag;
        RelativeLayout rlDrHomeAdapter;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvDrNumber = itemView.findViewById(R.id.tv_open_number_request);
            tvDrAmount = itemView.findViewById(R.id.tv_amount_section_top);
            tvDrDate = itemView.findViewById(R.id.tv_date_ar_collection_home_adapter);
            tvDrTime = itemView.findViewById(R.id.tv_time_ar_collection_home_adapter);

            rlDrHomeAdapter = itemView.findViewById(R.id.rl_ar_collection_home_adapter);
            tvVoidFlag = itemView.findViewById(R.id.tv_void_flag_ar_collection);

        }
    }
    public void updateList(ArrayList<DisputeRequestHomeModel> list) {
        requestList = list;
        notifyDataSetChanged();

    }
}
