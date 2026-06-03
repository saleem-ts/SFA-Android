package com.product.sfa.KPIs.ARCollectionKPI;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ARCollectionKPIAdapter extends RecyclerView.Adapter<ARCollectionKPIAdapter.MyViewHolder>  {

    private ArrayList<ARCollectionHeaderDataModel> arCollectionHeaderDataModels;
    private Context context;
    Animation fadeInAnimation;


    public ARCollectionKPIAdapter(Context context, java.util.ArrayList<ARCollectionHeaderDataModel> arCollectionHeaderDataModels) {
        this.arCollectionHeaderDataModels = arCollectionHeaderDataModels;
        this.context = context;
        fadeInAnimation= AnimationUtils.loadAnimation(context,R.anim.dim_and_restore);

    }
    @Override
    public ARCollectionKPIAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_arcollection_kpi, parent, false);
        return new ARCollectionKPIAdapter.MyViewHolder(view);
    }
    @Override
    public void onBindViewHolder(ARCollectionKPIAdapter.@NonNull MyViewHolder holder, int position) {
        final ARCollectionHeaderDataModel model = arCollectionHeaderDataModels.get(position);
        holder.tvCusName.setText(model.getCustomerName());
        holder.tvCusCode.setText(model.getCustomerCode());
//        holder.tvTransactionId.setText(model.getTransactionID());
        holder.tvTransactionId.setText(model.getARNumber());
        holder.tvPaymentMode.setText(model.getPaymentModeSubType());
        holder.tvCashType.setText(model.getPaymentMode());
        holder.tvDate.setText(model.getDate());
        holder.tvTime.setText(model.getTime());
        if(model.getPaymentModeSubType().equals("C")) {
            holder.tvPaymentMode.setText(R.string.cash);
            holder.tvCashType.setVisibility(View.VISIBLE);
            holder.divider.setVisibility(View.VISIBLE);
        }
        else {
            holder.tvPaymentMode.setText(R.string.cheque);
            holder.tvCashType.setVisibility(View.INVISIBLE);
            holder.divider.setVisibility(View.INVISIBLE);
        }
        if (model.getStatus().equals("Active")){
            holder.tvVoidFlag.setText(R.string.Active);
            holder.tvVoidFlag.setTextColor(Color.parseColor("#33C81B"));

        }
        else{
            holder.tvVoidFlag.setText(R.string.Void);
            holder.tvVoidFlag.setTextColor(Color.parseColor("#F7350A"));
        }
        holder.cvArlayout.setOnClickListener(view -> {
            holder.cvArlayout.startAnimation(fadeInAnimation);
            Intent intent = new Intent(context, KpiArCollectionDetailActivity.class);
//            intent.putExtra("pKey",String.valueOf(model.getpKey()));
//            intent.putExtra("cus_name_arabic", model.getCustomerNameArabic());

            intent.putExtra("voidFlag",String.valueOf(model.getStatus()));
            intent.putExtra("customer_id",String.valueOf(model.getCusID()));
            intent.putExtra("cus_name", model.getCustomerName());
            intent.putExtra("cus_code", model.getCustomerCode());
            intent.putExtra("transaction_id", model.getARNumber());
            intent.putExtra("date", model.getDate());
            intent.putExtra("time", model.getTime());
            intent.putExtra("mode", model.getPaymentMode());
            intent.putExtra("bankname", model.getBankName());
            intent.putExtra("chequeno", model.getChequeNo());
            intent.putExtra("chequedate", model.getChequeDate());
            intent.putExtra("collectedamount", model.getTotalCollectedAmount());
            intent.putExtra("comment", model.getComment());
            intent.putExtra("uploadStatus", model.getStatus());
            intent.putExtra("ArCollectionID", model.getArh_ID());
            intent.putExtra("pos", String.valueOf(position));
            intent.putExtra("page", "arKpi");
            intent.putExtra("sign", model.getSignature());
            intent.putExtra("receiptImg", model.getCashReceiptImage());
            intent.putExtra("attachment", model.getAttachment());
            Loggable.d("coments"," " + model.getComment());
            intent.putExtra("SubType", model.getPaymentModeSubType());
            intent.putExtra("transcurrency", model.getSelectedCurrency());
            intent.putExtra("Transamount", model.getBaseAmt());
            context.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return arCollectionHeaderDataModels.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvCusCode, tvCusName, tvTime, tvDate, tvTransactionId, tvVoidFlag, tvPaymentMode, tvCashType,divider;
        CardView cvArlayout;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCusCode = itemView.findViewById(R.id.tv_cus_code_ar_kpi);
            tvCusName= itemView.findViewById(R.id.tv_cus_name_ar_kpi);
            tvDate= itemView.findViewById(R.id.tv_date_ar_kpi);
            tvTime= itemView.findViewById(R.id.tv_time_ar_kpi);
            tvTransactionId= itemView.findViewById(R.id.tv_transacttion_id_ar_kpi);
            tvVoidFlag= itemView.findViewById(R.id.tv_void_ar_kpi);
            tvPaymentMode= itemView.findViewById(R.id.tv_cash_ar_kpi);
            tvCashType= itemView.findViewById(R.id.tv_POS_ar_kpi);
            divider= itemView.findViewById(R.id.divider);
            cvArlayout= itemView.findViewById(R.id.cv_ar);


        }
    }
    public void updateList(ArrayList<ARCollectionHeaderDataModel> list) {
        arCollectionHeaderDataModels = list;
        notifyDataSetChanged();

    }
}