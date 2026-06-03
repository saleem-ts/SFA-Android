package com.product.sfa.actionhistory.loadin.serial;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadInSerialAHAdapter extends RecyclerView.Adapter<LoadInSerialAHAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{


    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String weighingItem;
    String status="",VanToVanFlag;
    String reqQty,totalQtyD,totalQty;
    String reasonId,spec;


    public LoadInSerialAHAdapter(Context cContext, ArrayList<BatchArrayList> batch_list, String weighingItem, String status, String VanToVanFlag, String reasonId, String spec) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.weighingItem = weighingItem;
        this.status = status;
        this.VanToVanFlag = VanToVanFlag;
        this.reasonId = reasonId;
        this.spec = spec;
        this.totListener =  (BatchTotal) cContext;

    }

    @Override
    public LoadInSerialAHAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.loadin_serial_ah_adapter, parent, false);
        return new LoadInSerialAHAdapter.ViewHolderCustomer(view);


    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(LoadInSerialAHAdapter.@NonNull ViewHolderCustomer holder, int position) {
//        try {

            final BatchArrayList model = batch_list.get(position);
            holder.tvBatchDate.setText(model.getBatch_Code());
            holder.tvBatchCode.setText(model.getBatch_Date());
//            holder.tvUom.setText(model.getBatch_Uom());
//            holder.tvUomQty.setText(model.getSysQty());

//            if (status.equals("LD") || status.equals("ND") || VanToVanFlag.equals("TI")) {
//                holder.rlLiPlus.setEnabled(false);
//                holder.rlLiPlus.setAlpha(0.5f);
//                holder.rlLiMinus.setAlpha(0.5f);
//                holder.rlLiMinus.setEnabled(false);
//                holder.ivMinus.setEnabled(false);
//                holder.ivPlus.setEnabled(false);
//                holder.etLiQty.setEnabled(false);
//            } else {
//
//                if (Integer.parseInt(reasonId) > 0) {
//                    holder.rlLiPlus.setEnabled(false);
//                    holder.rlLiPlus.setAlpha(0.5f);
//                    holder.rlLiMinus.setAlpha(0.5f);
//                    holder.rlLiMinus.setEnabled(false);
//                    holder.ivMinus.setEnabled(false);
//                    holder.ivPlus.setEnabled(false);
//                    holder.etLiQty.setEnabled(false);
//                    if (weighingItem.equals("Y")) {
//                        holder.etLiQty.setText("0.000");
//                        int pos = holder.etLiQty.getText().length();
//                        holder.etLiQty.setSelection(pos);
//                        batch_list.get(position).setAdjQty("0");
//                        batch_list.get(position).setLiQty("0");
//                        totListener.updateTotalDecimal();
//                        holder.etLiQty.setEnabled(false);
//                        holder.etLiQty.setAlpha(0.5f);
//                        holder.etAdjQty.setEnabled(false);
//                        holder.etAdjQty.setAlpha(0.5f);
//                    } else {
//                        holder.etLiQty.setText("0");
//                        int pos = holder.etLiQty.getText().length();
//                        holder.etLiQty.setSelection(pos);
//                        batch_list.get(position).setAdjQty("0");
//                        batch_list.get(position).setLiQty("0");
//                        totListener.updateTotal();
//                        holder.etLiQty.setEnabled(false);
//                        holder.etLiQty.setAlpha(0.5f);
//                        holder.etAdjQty.setEnabled(false);
//                        holder.etAdjQty.setAlpha(0.5f);
//                    }
//                } else {
//                    holder.rlLiMinus.setEnabled(true);
//                    holder.rlLiMinus.setAlpha(1.0f);
//                    holder.rlLiPlus.setEnabled(true);
//                    holder.rlLiPlus.setAlpha(1.0f);
//                    holder.etLiQty.setEnabled(true);
//                    holder.etAdjQty.setEnabled(true);
//                    holder.ivMinus.setEnabled(true);
//                    holder.ivPlus.setEnabled(true);
//                }
//            }
//
//            if (weighingItem.equals("Y")) {
//                if (model.getAdjQty().equals("0.000")) {
//                    holder.etAdjQty.setText("");
//                } else {
//                    holder.etAdjQty.setText(model.getAdjQty());
//                }
//                if (model.getLiQty().equals("0.000")) {
//                    holder.etLiQty.setText("");
//                } else {
//                    holder.etLiQty.setText(model.getLiQty());
//                }
//            } else {
//                if (model.getAdjQty().equals("0")) {
//                    holder.etAdjQty.setText("");
//                } else {
//                    holder.etAdjQty.setText(model.getAdjQty());
//                }
//                if (model.getLiQty().equals("0")) {
//                    holder.etLiQty.setText("");
//                } else {
//                    holder.etLiQty.setText(model.getLiQty());
//                }
//            }
//            if(spec.equals("S")){
//                holder.rlQty.setVisibility(View.GONE);
//            }









//


    }
    @Override
    public int getItemCount() {
        return batch_list.size();
    }



    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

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
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvBatchCode;

        TextView tvBatchDate;
        TextView tvUom;
        TextView tvUomQty;
        ImageView ivMinus,ivPlus;
        EditText etAdjQty,etLiQty;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            //  rlCustomerItems= itemView.findViewById(R.id.rl_customer_profile_adapter);
            tvBatchCode = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            ivMinus = itemView.findViewById(R.id.iv_minus_case_sales_adapter1);
            ivPlus = itemView.findViewById(R.id.iv_plus_case_sales_adapter);
            tvUom = itemView.findViewById(R.id.tv_cs_price_sales_adapter);
            //tvPcPrice = itemView.findViewById(R.id.tv_pc_val);
            tvUomQty = itemView.findViewById(R.id.tv_cs_price_value_return_adapter_adapter);

            etLiQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
            etAdjQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter);


        }
    }

    public void updateList(ArrayList<BatchArrayList> list) {
        batch_list = list;
        notifyDataSetChanged();

    }


}

