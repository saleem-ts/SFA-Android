package com.product.sfa.actionhistory.outofstkah;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.OutOfStockAhHomeAdapter;
import com.product.sfa.R;
import com.product.sfa.merchandisingothers.outofstk.OutOfStockHomeActivity;
import com.product.sfa.merchandisingothers.outofstk.outofstockdetail.OutOfStockDetailArrayList;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class AHOutOfStockHeaderAdapter  extends RecyclerView.Adapter<AHOutOfStockHeaderAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<OutOfStockDetailArrayList> dataModel;
    String  fromPage;


    public AHOutOfStockHeaderAdapter(Context cContext, ArrayList<OutOfStockDetailArrayList> dataModel, String fromPage) {
        this.cContext = cContext;
        this.dataModel = dataModel;
        this.fromPage = fromPage;
    }

    @Override
    public AHOutOfStockHeaderAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_outofstock_header_ah, parent, false);
        return new AHOutOfStockHeaderAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AHOutOfStockHeaderAdapter.ViewHolder holder, int position) {
        final OutOfStockDetailArrayList model = dataModel.get(position);



        holder.tvCusCode.setText(model.getCusCode());
        holder.tvTransactionNumber.setText(model.getBrandName());
        holder.tvCusName.setText(model.getCusName());

        holder.tvDate.setText(model.getDate());
        holder.tvTime.setText(model.getTime());
//        holder.tvTime.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel2));



        holder.relParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                    Intent intent = new Intent(cContext, OutOfStockAHBrandNewActivity.class);
                    intent.putExtra("customer_id", model.getCusId());
                    intent.putExtra("headerID", model.getTransactionId());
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

    public void updateList(ArrayList<OutOfStockDetailArrayList> list) {
        dataModel = list;
        notifyDataSetChanged();

    }
}
