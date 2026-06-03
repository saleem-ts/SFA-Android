package com.product.sfa.actionhistory.ImgCaptureAHHeader;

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

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingActivity;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingArrayList;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;

import java.util.ArrayList;


public class ImageCaptureAhHomeAdapter extends RecyclerView.Adapter<ImageCaptureAhHomeAdapter.ViewHolder>{
    private Context cContext;
    private ArrayList<CaptureImageMerchandisingArrayList> dataModel;
    String  fromPage;


    public ImageCaptureAhHomeAdapter(Context cContext, ArrayList<CaptureImageMerchandisingArrayList> dataModel, String fromPage) {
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

        final CaptureImageMerchandisingArrayList model = dataModel.get(position);



        holder.tvCusCode.setText(model.getCusCode());
        holder.tvTransactionNumber.setText(model.getTransactionID());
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

                Intent intent = new Intent(cContext, CaptureImageMerchandisingActivity.class);
                intent.putExtra("customer_id", model.getCusID());
                intent.putExtra("transaction_id", model.getTransactionID());
                intent.putExtra("fromPage", fromPage);
                intent.putExtra("intentFlag", "before");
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

    public void updateList(ArrayList<CaptureImageMerchandisingArrayList> list) {
        dataModel = list;
        notifyDataSetChanged();

    }
}

