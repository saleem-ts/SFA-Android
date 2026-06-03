package com.product.sfa.inventory.loadtransfer.details;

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
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class LoadTransferBadReturnDetailBatchAdapter extends RecyclerView.Adapter<LoadTransferBadReturnDetailBatchAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {

    private Context cContext;
    private ArrayList<LoadTransferBatchDataModel> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String weighingItem;
    String status = "", VanToVanFlag;
    String reqQty, totalQtyD, totalQty;
    String reasonId;
    String spec;

    public LoadTransferBadReturnDetailBatchAdapter(Context cContext, ArrayList<LoadTransferBatchDataModel> batch_list,String spec) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.spec = spec;
//        this.totListener = (BatchTotal) cContext;
    }

    @NonNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.loadtransfer_detail_batch_adapter, parent, false);
        return new ViewHolderCustomer(view, cContext);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderCustomer holder, int position) {
        try{
        final LoadTransferBatchDataModel model = batch_list.get(position);
        holder.tvBatchDate.setText(model.getBatch_date());
        holder.tvBatchCode.setText(model.getBatch_no());
        holder.etAdjQty.setText(model.getAdj_qty());
        holder.tvUomQty.setText(model.getBatchqty());
        holder.etLiQty.setText(model.getVan_stk_qty());
        if(spec.equals("S"))
        {
            holder.etAdjQty.setVisibility(View.GONE);
            holder.tvUomQty.setVisibility(View.GONE);
            holder.etLiQty.setVisibility(View.GONE);
            holder.rlparent.setVisibility(View.GONE);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            }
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

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvBatchCode, tvBatchDate, tvUom, tvUomQty, etLiQty;
        ImageView ivMinus, ivPlus;
        EditText etAdjQty;
        RelativeLayout rlAdjPlus, rlLiPlus, rlAdjMinus, rlLiMinus,rlparent;
        public ViewHolderCustomer(View itemView, Context cContext) {

            super(itemView);
            tvBatchCode = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_code_sales_adapter);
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
            rlparent = itemView.findViewById(R.id.rl_cs_pc);
        }
    }
}
