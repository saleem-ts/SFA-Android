package com.product.sfa.KPIs.adavancekpi;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import com.product.sfa.utils.sqlite.model.AdvPaymentHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AdavanceCollectionKpiAdapter extends RecyclerView.Adapter<AdavanceCollectionKpiAdapter.MyViewHolder> {
    private ArrayList<AdvPaymentHeaderDataModel> arCollectionHeaderDataModels;
    private Context context;
    Animation fadeInAnimation;


    public AdavanceCollectionKpiAdapter(Context context, java.util.ArrayList<AdvPaymentHeaderDataModel> arCollectionHeaderDataModels) {
        this.arCollectionHeaderDataModels = arCollectionHeaderDataModels;
        this.context = context;
        fadeInAnimation=AnimationUtils.loadAnimation(context,R.anim.dim_and_restore);

    }
    @Override
    public AdavanceCollectionKpiAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_arcollection_kpi, parent, false);
        return new AdavanceCollectionKpiAdapter.MyViewHolder(view);
    }
    @Override
    public void onBindViewHolder(AdavanceCollectionKpiAdapter.@NonNull MyViewHolder holder, int position) {
        final AdvPaymentHeaderDataModel model = arCollectionHeaderDataModels.get(position);
        holder.tvCusName.setText(model.getCustomerName());
        holder.tvCusCode.setText(model.getCustomerCode());
        holder.tvTransactionId.setText(model.getTransId());
        holder.tvPaymentMode.setText(model.getPaymentMode());
        holder.tvCashType.setText(model.getPaymentType());
        holder.tvDate.setText(model.getDate());
        holder.tvTime.setText(model.getTime());
        if(model.getPaymentMode().equals("C")) {
            holder.tvPaymentMode.setText(R.string.cash);
            holder.tvCashType.setVisibility(View.VISIBLE);
            holder.divider.setVisibility(View.VISIBLE);
        }
        else {
            holder.tvPaymentMode.setText(R.string.cheque);
            holder.tvCashType.setVisibility(View.INVISIBLE);
            holder.divider.setVisibility(View.INVISIBLE);
        }
        if (model.getVoidFlag().equals("Active")){
            holder.tvVoidFlag.setText(R.string.Active);
            holder.tvVoidFlag.setTextColor(Color.parseColor("#33C81B"));

        }
        else{
            holder.tvVoidFlag.setText(R.string.Void);
            holder.tvVoidFlag.setTextColor(Color.parseColor("#F7350A"));
        }
        holder.cvArlayout.setOnClickListener(view -> {
            holder.cvArlayout.startAnimation(fadeInAnimation);
            Intent intent = new Intent(context, KpiAdvCollectionDetailActivity.class);

            intent.putExtra("voidFlag", String.valueOf(model.getVoidFlag()));
            intent.putExtra("cus_name", model.getCustomerName());
            intent.putExtra("cus_name_arabic", model.getCustomerNameArabic());
            intent.putExtra("cus_code", model.getCustomerCode());
            intent.putExtra("transaction_id", model.getTransId());
            intent.putExtra("date", model.getDate());
            intent.putExtra("time", model.getTime());
            intent.putExtra("payment_type", model.getPaymentType());
            intent.putExtra("chequeno", model.getChequeNo());
            intent.putExtra("chequedate", model.getChequeDate());
            intent.putExtra("comment", model.getComment());
            intent.putExtra("AdvPaymentID", model.getId());
            intent.putExtra("pos", String.valueOf(position));
            intent.putExtra("page", "advanceKpi");
            intent.putExtra("payment_mode", model.getPaymentMode());
            intent.putExtra("attachment", model.getCashReceiptImage());
            intent.putExtra("receiptImg", model.getAttachment());
            intent.putExtra("signature", model.getSignature());

            intent.putExtra("bankname", model.getBankName());
            intent.putExtra("collectedamount", model.getTotalCollectedAmount());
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
    public void updateList(ArrayList<AdvPaymentHeaderDataModel> list) {
        arCollectionHeaderDataModels = list;
        notifyDataSetChanged();

    }
}
