package com.product.sfa.KPIs.loadoutkpi.gdstockkpi.batch;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadoutVanStockBatchDetailAdapter extends RecyclerView.Adapter<LoadoutVanStockBatchDetailAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {

    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;


    public LoadoutVanStockBatchDetailAdapter(Context cContext, ArrayList<BatchArrayList> batch_list) {
        this.cContext = cContext;
        this.batch_list = batch_list;
    }

    @Override
    public LoadoutVanStockBatchDetailAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.vanstock_batch_adapter, parent, false);
        return new LoadoutVanStockBatchDetailAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(LoadoutVanStockBatchDetailAdapter.ViewHolderCustomer holder, int position) {
        final BatchArrayList model = batch_list.get(position);
        holder.tvBatchDate.setText(model.getBatch_Date());
        holder.tvBatchCode.setText(model.getLgb_Code());
        holder.tvUomQty.setText(model.getLgb_Qty());
    }

    @Override
    public int getItemCount() {
        return batch_list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvBatchCode, tvBatchDate, tvUom, tvUomQty;
        ImageView ivMinus, ivPlus;
        EditText etAdjQty, etLiQty;
        RelativeLayout rlAdjPlus, rlLiPlus, rlAdjMinus, rlLiMinus;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvBatchDate  = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchCode= itemView.findViewById(R.id.tv_item_code_sales_adapter);
            ivMinus = itemView.findViewById(R.id.iv_minus_case_sales_adapter1);
            ivPlus = itemView.findViewById(R.id.iv_plus_case_sales_adapter);
            tvUom = itemView.findViewById(R.id.tv_cs_price_sales_adapter);
            tvUomQty = itemView.findViewById(R.id.tv_cs_price_value_return_adapter_adapter);
            rlAdjPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter1);
            rlLiPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
            rlLiMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
            rlAdjMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter);
            etLiQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
            etAdjQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter);
        }
    }

    public void updateList(ArrayList<BatchArrayList> list) {
        batch_list = list;
        notifyDataSetChanged();
    }



}
