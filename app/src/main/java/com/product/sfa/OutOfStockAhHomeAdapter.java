package com.product.sfa;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.actionhistory.outofstkah.AHOutofatockBrandActivity;
import com.product.sfa.merchandisingothers.outofstk.OutOfStockHomeActivity;
import com.product.sfa.merchandisingothers.outofstk.outofstockdetail.OutOfStockDetailArrayList;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;

import java.util.ArrayList;

public class OutOfStockAhHomeAdapter extends RecyclerView.Adapter<OutOfStockAhHomeAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<OutOfStockDetailArrayList> dataModel;
    String  fromPage;


    public OutOfStockAhHomeAdapter(Context cContext, ArrayList<OutOfStockDetailArrayList> dataModel, String fromPage) {
        this.cContext = cContext;
        this.dataModel = dataModel;
        this.fromPage = fromPage;
    }

    @NonNull
    @Override
    public OutOfStockAhHomeAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_survey_header_kpi, parent, false);
        return new OutOfStockAhHomeAdapter.ViewHolder(view);

    }


    @Override
    public void onBindViewHolder(@NonNull OutOfStockAhHomeAdapter.ViewHolder holder, int position) {

        final OutOfStockDetailArrayList model = dataModel.get(position);



        holder.tvCusCode.setText(model.getCusCode());
        holder.tvTransactionNumber.setText(model.getTransactionId());
        holder.tvCusName.setText(model.getCusName());
        DateTimeModel dateTimeModel = new DateTimeModel();
        dateTimeModel.setValue(model.getDate());
        dateTimeModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
        dateTimeModel.setToFormat("dd MMM yyyy");

        DateTimeModel dateTimeModel2 = new DateTimeModel();
        dateTimeModel2.setValue(model.getTime());
        dateTimeModel2.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
        dateTimeModel2.setToFormat("HH:mm");
        holder.tvDate.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel));
        holder.tvTime.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel2));



        holder.relParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(fromPage.equals("ahHome")) {

                    Intent intent = new Intent(cContext, AHOutofatockBrandActivity.class);
                    intent.putExtra("customer_id", model.getCusId());
                    intent.putExtra("transaction_id", model.getTransactionId());
                    intent.putExtra("fromPage", fromPage);
                    intent.putExtra("brdId", model.getBrdId());
                    cContext.startActivity(intent);
                }else if(fromPage.equals("kpi")) {

                    Intent intent = new Intent(cContext, AHOutofatockBrandActivity.class);
                    intent.putExtra("customer_id", model.getCusId());
                    intent.putExtra("transaction_id", model.getTransactionId());
                    intent.putExtra("fromPage", fromPage);
                    intent.putExtra("brdId", model.getBrdId());
                    cContext.startActivity(intent);
                }
                else {
                    Intent intent = new Intent(cContext, OutOfStockHomeActivity.class);
                    intent.putExtra("customer_id", model.getCusId());
                    intent.putExtra("transaction_id", model.getTransactionId());
                    intent.putExtra("fromPage", fromPage);
                    cContext.startActivity(intent);
                }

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

    public void updateList(ArrayList<OutOfStockDetailArrayList> list) {
        dataModel = list;
        notifyDataSetChanged();

    }
}


