package com.product.sfa.KPIs.DisplayAgreements;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.displayagreement.DisplayAgreementArrayList;
import com.product.sfa.merchandisingothers.displayagreement.DisplayAgreementDetailActivity;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;


public class KPIMerchDisplayAgreementsAdapter extends RecyclerView.Adapter<KPIMerchDisplayAgreementsAdapter.MyViewHolder> {
    private ArrayList<DisplayAgreementArrayList> DisplayArrayLists;
    private Context context;


    public KPIMerchDisplayAgreementsAdapter(Context context, ArrayList<DisplayAgreementArrayList> DisplayArrayLists) {
        this.DisplayArrayLists = DisplayArrayLists;
        this.context = context;

    }

    @NonNull
    @NotNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.display_agreement_merch_adapter, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull MyViewHolder holder, int position) {
        final DisplayAgreementArrayList model = DisplayArrayLists.get(position);
        holder.tvAgreementCode.setText(model.getAgreementNumber());
        holder.tvAgreementTerm.setText(model.getAgreement_type());
        holder.tvApproved.setText(model.getStatus());
        holder.tvCreatedDate.setText(model.getCreatedDate());
        holder.tvDate.setText(model.getDate() + " - " + model.getEnddate());

        holder.llParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, DisplayAgreementDetailActivity.class);
                intent.putExtra("agreementNumber", model.getAgreementNumber());
                intent.putExtra("agreementId", model.getAgreementId());
                context.startActivity(intent);
            }
        });


    }

    @Override
    public int getItemCount() {
        return DisplayArrayLists.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {


        //CardView cvParent;
        TextView tvAgreementCode;
        TextView tvAgreementTerm, tvCusCode, tvCusName;
        TextView tvApproved;
        TextView tvDate,tvCreatedDate;
        LinearLayout llParent;
        RelativeLayout rlCusDetails;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            //cvParent = itemView.findViewById(R.id.cv_adapter_parent);
            tvAgreementCode = itemView.findViewById(R.id.tv_agreement_code);
            tvAgreementTerm = itemView.findViewById(R.id.tv_agreement_term);
            tvApproved = itemView.findViewById(R.id.tv_Approved);
            tvDate = itemView.findViewById(R.id.tv_date_dah);
            llParent = itemView.findViewById(R.id.ll_agreement);
            rlCusDetails = itemView.findViewById(R.id.rl_cus_details_display_agreement_adapter);
            tvCusCode = itemView.findViewById(R.id.display_agreement_adapter_cus_code);
            tvCusName = itemView.findViewById(R.id.display_agreement_adapter_cus_name);
            tvCreatedDate = itemView.findViewById(R.id.tv_created_date);
        }
    }

    public void updateList(ArrayList<DisplayAgreementArrayList> list) {
        DisplayArrayLists = list;
        notifyDataSetChanged();

    }
}
