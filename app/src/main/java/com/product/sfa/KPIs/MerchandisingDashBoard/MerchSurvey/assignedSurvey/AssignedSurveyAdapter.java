package com.product.sfa.KPIs.MerchandisingDashBoard.MerchSurvey.assignedSurvey;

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

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class AssignedSurveyAdapter extends RecyclerView.Adapter<AssignedSurveyAdapter.ViewHolder>{


    private Context cContext;
    private ArrayList<AssignedSurveyDatamodel> List;


    public AssignedSurveyAdapter(Context cContext, ArrayList<AssignedSurveyDatamodel> List) {
        this.cContext = cContext;
        this.List = List;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_survey_assigned, parent, false);
        return new ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolder holder, int position) {
        final AssignedSurveyDatamodel model = List.get(position);

        holder.tvsurveyname.setText(model.getSrm_Name());
        holder.tvcusno.setText(model.getTotalCustomers());
        holder.rl_layout.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, AssignedCustomerActivity.class);
            intent.putExtra("srm_id",model.getSrm_ID());
            intent.putExtra("cusid",model.getCus_Code());

            cContext.startActivity(intent);
        });


    }

    @Override
    public int getItemCount() {

        return List.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvsurveyname,tvcusno;
        RelativeLayout rl_layout;
        public ViewHolder(@NonNull @NotNull View itemView) {

            super(itemView);
            tvsurveyname = itemView.findViewById(R.id.tv_sh_name);
            tvcusno = itemView.findViewById(R.id.tv_cstr_nor);
            rl_layout = itemView.findViewById(R.id.rl_survey_header_adapter);
        }
    }
    public void updateList(ArrayList<AssignedSurveyDatamodel> list) {
        List = list;
        notifyDataSetChanged();

    }
}
