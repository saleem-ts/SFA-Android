package com.product.sfa.actionhistory.AHitemAvailabilty;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandising.home.ItemAvailability.ItemAvailabilityActivity;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class ItemAvailabilityAhHomeHeaderAdapter  extends RecyclerView.Adapter<ItemAvailabilityAhHomeHeaderAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<ItemAvailabilityDataModel> dataModel;
    String  fromPage;


    public ItemAvailabilityAhHomeHeaderAdapter(Context cContext, ArrayList<ItemAvailabilityDataModel> dataModel, String fromPage) {
        this.cContext = cContext;
        this.dataModel = dataModel;
        this.fromPage = fromPage;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_survey_header_kpi, parent, false);
        return new ViewHolder(view);

    }


    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        final ItemAvailabilityDataModel model = dataModel.get(position);



        holder.tvCusCode.setText(model.getCusCode());
        holder.tvTransactionNumber.setText(model.getTransaction_no());
        holder.tvCusName.setText(model.getCusName());
        holder.tvDate.setVisibility(View.GONE);
        holder.tvDivider.setVisibility(View.GONE);
        holder.tvTime.setText(model.getTime());



        holder.relParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(cContext, AHItemAvailabilityDetailActivity.class);
                intent.putExtra("customer_id", model.getCus_id());
                intent.putExtra("transaction_id", model.getTransaction_id());
                intent.putExtra("fromPage", fromPage);
                cContext.startActivity(intent);

            }
        });
    }

    @Override
    public int getItemCount() {
        return dataModel.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {


        TextView tvDate,tvTime, tvTransactionNumber,tvDivider,tvCusName,tvCusCode;
        RelativeLayout relParent;
        ImageView ivDone;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvDate = itemView.findViewById(R.id.tv_sh_date_adapter);
            tvTime = itemView.findViewById(R.id.tv_sh_time_adapter);
            tvTransactionNumber = itemView.findViewById(R.id.tv_sh_name_adapter);
            relParent = itemView.findViewById(R.id.rl_survey_header_adapter);
            ivDone = itemView.findViewById(R.id.iv_sh_tick);
            tvDivider = itemView.findViewById(R.id.tv_divider_sh2);
            tvCusName = itemView.findViewById(R.id.tv_customer_name);
            tvCusCode = itemView.findViewById(R.id.tv_customer_code);

        }
    }

    public void updateList(ArrayList<ItemAvailabilityDataModel> list) {
        dataModel = list;
        notifyDataSetChanged();

    }
}

