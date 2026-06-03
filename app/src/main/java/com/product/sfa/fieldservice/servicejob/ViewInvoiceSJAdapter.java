package com.product.sfa.fieldservice.servicejob;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;


public class ViewInvoiceSJAdapter extends RecyclerView.Adapter<ViewInvoiceSJAdapter.ViewHolderCustomer> implements  CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<SalesDetailDataModel> itemList;
    SalesListener listener;
    String isPage = "";

    public ViewInvoiceSJAdapter(Context cContext, ArrayList<SalesDetailDataModel> itemList, String isPage){
        this.cContext=cContext;
        this.itemList =itemList;
        this.isPage =isPage;
        this.listener = (SalesListener) cContext;
    }

    @Override
    public ViewInvoiceSJAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_view_invoice_sj, parent, false);
        return new ViewInvoiceSJAdapter.ViewHolderCustomer(view, cContext);

    }
    @Override
    public void onBindViewHolder(@NonNull ViewInvoiceSJAdapter.ViewHolderCustomer holder, int position) {
        final SalesDetailDataModel model= itemList.get(position);


        holder.tv_item_name.setText(model.getItm_code());
        holder.tv_item_id.setText(model.getItm_name());
        holder.tvItemUom.setText(model.getHuomname());
        holder.tvVatPercent.setText(model.getVatPercent()+"%");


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
        if(model.getDiscount().equals("0.00")){
            holder.etDiscPrice.setText("");
        }
        else {
            holder.etDiscPrice.setText(model.getDiscount());
        }
        holder.tvPrice.setText(model.getCasePrice());
        holder.rlPlus.setEnabled(false);
        holder.rlMinus.setEnabled(false);
        holder.etQty.setEnabled(false);
        holder.rlPlus.setAlpha(0.5f);
        holder.rlMinus.setAlpha(0.5f);
        holder.ivChargable.setEnabled(false);

        if(model.getIsChargable().equals("Y")){
            holder.rlPriceSection.setVisibility(View.VISIBLE);
            holder.rlNoChargable.setVisibility(View.GONE);
            holder.rlPriceDetails.setAlpha(1.0f);
            Double total = Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice());
            Double disctotal = Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getDiscount());
            model.setLineTotal(String.valueOf(total));
            model.setDiscTotal(String.valueOf(disctotal));
            holder.tvDiscLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total-disctotal));
        }
        else {
            holder.rlPriceDetails.setAlpha(1.0f);
            holder.rlPriceSection.setVisibility(View.GONE);
            holder.rlNoChargable.setVisibility(View.VISIBLE);
            holder.tvDiscLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
        }


        int orderedQty = 0;
        try {
            orderedQty = (Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty()));
        } catch (Exception ex) {
        }
        model.setOdd_TotalQty(String.valueOf(orderedQty));

    }


    @Override
    public int getItemCount() {
        return itemList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tv_item_name, tv_item_id,tvPrice,tvDiscPrice,tvLineTotal,tvDiscLineTotal,tvItemUom,tvVatPercent,tvVatAmt;
        RelativeLayout rlPlus,rlMinus,rlPriceDetails,rlPriceSection,rlNoChargable;
        ImageView ivPlus,ivMinus,ivChargable;
        EditText etQty,etDiscPrice;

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
            tvVatPercent= itemView.findViewById(R.id.tv_vat_percent_value_details_adapter);
            rlPriceDetails= itemView.findViewById(R.id.rl_uom_load_in_details_adapter);
            rlPriceSection= itemView.findViewById(R.id.ll_higher_load_out_good_stk_adapter);
            rlNoChargable= itemView.findViewById(R.id.rl_no_chargable__adapter);

        }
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

    public void updateList(ArrayList<SalesDetailDataModel> list) {
        itemList = list;
        notifyDataSetChanged();

    }
}
