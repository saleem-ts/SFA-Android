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

import com.product.sfa.R;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CompletedSurveyAdapter extends RecyclerView.Adapter<CompletedSurveyAdapter.ViewHolder>{


    private Context cContext;
    private ArrayList<CompletedSurveyDataModel> List;


    public CompletedSurveyAdapter(Context cContext, ArrayList<CompletedSurveyDataModel> List) {
        this.cContext = cContext;
        this.List = List;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_survey_completed, parent, false);
        return new ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolder holder, int position) {
        final CompletedSurveyDataModel model = List.get(position);

        holder.tvsurveyname.setText(model.getSrm_Name());
        holder.tvcusno.setText(model.getTotalCustomers());
        holder.rl_layout.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, CompletedCustomerActivity.class);
            intent.putExtra("srm_id",model.getSrm_ID());
            intent.putExtra("cusid",model.cus_Code);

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
        public ViewHolder(View view) {
            super(view);
            tvsurveyname = itemView.findViewById(R.id.tv_sh_name);
            tvcusno = itemView.findViewById(R.id.tv_cstr_nor);
            rl_layout = itemView.findViewById(R.id.rl_survey_header_adapter);
        }
    }
    public void updateList(ArrayList<CompletedSurveyDataModel> list) {
        List = list;
        notifyDataSetChanged();

    }
}
