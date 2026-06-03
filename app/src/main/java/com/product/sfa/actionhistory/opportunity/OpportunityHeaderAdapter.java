package com.product.sfa.actionhistory.opportunity;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;

import java.util.ArrayList;

public class OpportunityHeaderAdapter extends RecyclerView.Adapter<OpportunityHeaderAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<CustomerVisitStatusDataModel> cusList;




    public OpportunityHeaderAdapter(Context cContext, ArrayList<CustomerVisitStatusDataModel> cusList) {
        this.cContext = cContext;
        this.cusList = cusList;

    }


    @NonNull
    @Override
    public OpportunityHeaderAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_in_home_adapter, parent, false);
        return new OpportunityHeaderAdapter.ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull OpportunityHeaderAdapter.ViewHolderCustomer holder, int position) {

        final CustomerVisitStatusDataModel model = cusList.get(position);

        holder.tvcusName.setText( model.getCustName());
        holder.tvDate.setText(model.getCusCreatedDate());
        holder.tvTime.setText(model.getCreated_start_time());


        holder.rl_customer_detail.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, OpportunityDetailAhActivity.class);
            intent.putExtra("optId", model.getId());
            intent.putExtra("cusName", model.getCustName());
            cContext.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return cusList.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvcusName;
        TextView tvDate;
        TextView tvTime;
        ImageView ivApprovalNeeded, ivLoadInDone;
        RelativeLayout rl_customer_detail;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvcusName = itemView.findViewById(R.id.tv_transaction_id_laoadin_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_loadin_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_loadin_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);
            ivApprovalNeeded = itemView.findViewById(R.id.iv_approve_loadin_adapter);
            ivLoadInDone = itemView.findViewById(R.id.iv_done_loadin_adapter);

        }

    }

    public void updateList(ArrayList<CustomerVisitStatusDataModel> list) {
        cusList = list;
        notifyDataSetChanged();

    }
}
