package com.product.sfa.merchandisingothers.displayagreement;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class DisplayAgreementHomeAdapter extends RecyclerView.Adapter<DisplayAgreementHomeAdapter.MyViewHolder> {

    private ArrayList<DisplayAgreementArrayList> DisplayArrayLists;
    private Context context;
    String fromPage;
String status;

    public DisplayAgreementHomeAdapter(Context context, ArrayList<DisplayAgreementArrayList> DisplayArrayLists, String fromPage) {
        this.DisplayArrayLists = DisplayArrayLists;
        this.context = context;
        this.fromPage = fromPage;

    }

    @Override
    public DisplayAgreementHomeAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.display_agreement_home_adapter, parent, false);
        return new DisplayAgreementHomeAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(DisplayAgreementHomeAdapter.@NonNull MyViewHolder holder, int position) {

        final DisplayAgreementArrayList model = DisplayArrayLists.get(position);
        holder.tvAgreementCode.setText(model.getAgreementNumber());
        holder.tvAgreementTerm.setText(model.getTerm());
        String status = model.getApproved();
        if ("Approved".equals(status)) {
            holder.tvApproved.setVisibility(View.VISIBLE);
            holder.tvRejected.setVisibility(View.GONE);
            holder.tvPending.setVisibility(View.GONE);

        } else if ("Rejected".equals(status)){
            holder.tvRejected.setVisibility(View.VISIBLE);
            holder.tvApproved.setVisibility(View.GONE);
            holder.tvPending.setVisibility(View.GONE);


        }
        else
        {
            holder.tvPending.setVisibility(View.VISIBLE);
            holder.tvApproved.setVisibility(View.GONE);
            holder.tvRejected.setVisibility(View.GONE);



        }

        holder.tvDate.setText(model.getDate());
        /*if(model.getApproved().contains("Pending")){
            holder.tvApproved.setTextColor(context.getResources().getColor(R.color.yellow_four,null));
        }else{
            holder.tvApproved.setTextColor(context.getResources().getColor(R.color.green_2,null));
        }*/
        if(fromPage.equals("kpi") || fromPage.equals("ahHome")){
            holder.rlCusDetails.setVisibility(View.VISIBLE);
            holder.tvCusName.setText(model.getCusName());
            holder.tvCusCode.setText(model.getCusCode()+"-" + model.getAgreementNumber());
        }
        else {
            holder.rlCusDetails.setVisibility(View.GONE);
        }
        holder.llParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent =  new Intent(context, DisplayAgreementDetailActivity.class);
                intent.putExtra("agreementNumber",model.getAgreementNumber());
                intent.putExtra("agreementId",model.getAgreementId());
                intent.putExtra("fromPage",fromPage);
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
        TextView tvAgreementTerm,tvCusCode,tvCusName;
        TextView tvApproved,tvRejected,tvPending;
        TextView tvDate;
        LinearLayout llParent;
        RelativeLayout rlCusDetails;



        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            //cvParent = itemView.findViewById(R.id.cv_adapter_parent);
            tvAgreementCode= itemView.findViewById(R.id.tv_agreement_code);
            tvAgreementTerm= itemView.findViewById(R.id.tv_agreement_term);
            tvApproved= itemView.findViewById(R.id.tv_Approved);
            tvRejected= itemView.findViewById(R.id.tv_Rejected);
            tvPending= itemView.findViewById(R.id.tv_pending);
            tvDate= itemView.findViewById(R.id.tv_date_dah);
            llParent= itemView.findViewById(R.id.ll_agreement);
            rlCusDetails= itemView.findViewById(R.id.rl_cus_details_display_agreement_adapter);
            tvCusCode= itemView.findViewById(R.id.display_agreement_adapter_cus_code);
            tvCusName= itemView.findViewById(R.id.display_agreement_adapter_cus_name);
        }
    }

    public void updateList(ArrayList<DisplayAgreementArrayList> list) {
        DisplayArrayLists = list;
        notifyDataSetChanged();

    }
}
