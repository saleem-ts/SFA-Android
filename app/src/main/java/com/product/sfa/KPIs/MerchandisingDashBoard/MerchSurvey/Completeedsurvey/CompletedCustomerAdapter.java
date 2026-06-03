package com.product.sfa.KPIs.MerchandisingDashBoard.MerchSurvey.Completeedsurvey;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.MerchandisingDashBoard.MerchSurvey.assignedSurvey.SurveyDetailActivity;
import com.product.sfa.R;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CompletedCustomerAdapter  extends RecyclerView.Adapter<CompletedCustomerAdapter.ViewHolder>{


    private Context cContext;
    private ArrayList<CompletedSurveyDataModel> List;
    String srm_id;


    public CompletedCustomerAdapter(Context cContext, ArrayList<CompletedSurveyDataModel> List, String srm_id) {
        this.cContext = cContext;
        this.List = List;
        this.srm_id=srm_id;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_survey_completed_customer, parent, false);
        return new ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolder holder, int position) {
        final CompletedSurveyDataModel model = List.get(position);

        holder.tvCusID.setText(model.getCus_Code());
        holder.tvSurveyName.setText(model.getSrm_Name());
        holder.tvCusName.setText(model.getCus_Name());
        holder.tvDate.setText(model.getCreatedDate());
        holder.tvTransactionId.setText(model.getSrm_Number());
        holder.tvStatus.setText(model.getStatus());
        holder.relParent.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, SurveyDetailActivity.class);
//            intent.putExtra("srm_id",srm_id);
            intent.putExtra("srh_ID",model.getSrh_ID());
            cContext.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {

        return List.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate, tvTime, tvSurveyName, tvDivider, tvCusID, tvCusName,tvTransactionId,tvStatus;
        RelativeLayout relParent;
        public ViewHolder(View view) {
            super(view);
            tvDate = itemView.findViewById(R.id.tv_sh_date_adapter);
            tvTime = itemView.findViewById(R.id.tv_sh_time_adapter);
            tvSurveyName = itemView.findViewById(R.id.tv_sh_name_adapter);
            relParent = itemView.findViewById(R.id.rl_survey_header_adapter);
            tvCusID = itemView.findViewById(R.id.tv_cus_id_adapter);
            tvCusName = itemView.findViewById(R.id.tv_cus_name_adapter);
            tvTransactionId = itemView.findViewById(R.id.tv_trans_id);
            tvStatus = itemView.findViewById(R.id.tv_status);


        }
    }
    public void updateList(ArrayList<CompletedSurveyDataModel> list) {
        List = list;
        notifyDataSetChanged();

    }
}
