package com.product.sfa.KPIs.FieldserviceKpi.ServiceJobKpi.PreviousInspectionKpi.ConsumedPartKpi;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import java.util.ArrayList;
import java.util.Locale;

public class PreviousInspectionConsumedPartsKpiAdapter extends RecyclerView.Adapter<PreviousInspectionConsumedPartsKpiAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<SalesDetailDataModel> itemList;

    public PreviousInspectionConsumedPartsKpiAdapter(Context cContext, ArrayList<SalesDetailDataModel> itemList){
        this.cContext=cContext;
        this.itemList =itemList;
    }

    @NonNull
    @Override
    public PreviousInspectionConsumedPartsKpiAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_previous_inspection_consumed_parts_kpi, parent, false);
        return new PreviousInspectionConsumedPartsKpiAdapter.ViewHolderCustomer(view, cContext);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        final SalesDetailDataModel model= itemList.get(position);

        try {

            holder.tv_item_name.setText(model.getItm_code());
            holder.tv_item_id.setText(model.getItm_name());
            holder.tvItemUom.setText(model.getHuomname());
            if(model.getCaseQty().equals("0")){
                holder.etQty.setText("");
            }
            else {
                holder.etQty.setText(model.getCaseQty());
            }
            if(model.getIsChargable().equals("N")){
                holder.ivChargable.setImageResource(R.drawable.unchecked);
            }
            else {
                holder.ivChargable.setImageResource(R.drawable.checked);
            }
            if(model.getDiscAmt().equals("")){
                holder.etDiscPrice.setText("");
            }
            else {
                holder.etDiscPrice.setText(model.getDiscAmt());
            }
            if(model.getCasePrice().equals("")) {
                holder.tvPrice.setText("0.00");
            }else {
                holder.tvPrice.setText(model.getCasePrice());
            }

            if(model.getLineTotal().equals(""))
            {
                holder.tvDiscLineTotal.setText("0.00");
            }else {
                holder.tvDiscLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getLineTotal())));
            }
        }catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }

    }


    @Override
    public int getItemCount() {
        return itemList.size();
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tv_item_name, tv_item_id,tvPrice,tvDiscPrice,tvLineTotal,tvDiscLineTotal,tvItemUom;
        RelativeLayout rlPlus,rlMinus,rlPriceDetails;
        ImageView ivPlus,ivMinus,ivChargable;
        TextView etQty,etDiscPrice;

        public ViewHolderCustomer(@NonNull View itemView, Context context) {
            super(itemView);
            tv_item_name = itemView.findViewById(R.id.tv_item_code_invoice_summary_adapter);
            tv_item_id = itemView.findViewById(R.id.tv_item_name_invoice_summary_adapter);
            tvPrice = itemView.findViewById(R.id.tv_price_amt_details_adapter);
            etDiscPrice = itemView.findViewById(R.id.tv_disc_amt_details_adapter);
            tvLineTotal = itemView.findViewById(R.id.tv_line_amt_details_adapter);
            tvDiscLineTotal = itemView.findViewById(R.id.tv_line_total_amt_details_adapter);
            rlPlus = itemView.findViewById(R.id.rl_adj_plus_qlty_detail_fragment);
            rlMinus = itemView.findViewById(R.id.rl_adj_minus_qlty_detail_fragment);
            ivPlus = itemView.findViewById(R.id.iv_plus_qlty_load_in_fragment);
            ivMinus = itemView.findViewById(R.id.iv_minus_qlty_load_in_fragment);
            etQty = itemView.findViewById(R.id.et_minus_qlty_load_in_fragment);
            tvItemUom= itemView.findViewById(R.id.tv_pc_details_adapter);
            ivChargable= itemView.findViewById(R.id.iv_chargable);
            rlPriceDetails= itemView.findViewById(R.id.rl_uom_load_in_details_adapter);

        }
    }

    public void updateList(ArrayList<SalesDetailDataModel> list) {
        itemList = list;
        notifyDataSetChanged();

    }
}