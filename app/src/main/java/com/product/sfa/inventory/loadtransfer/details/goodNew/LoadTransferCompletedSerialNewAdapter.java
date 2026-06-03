package com.product.sfa.inventory.loadtransfer.details.goodNew;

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
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Locale;

public class LoadTransferCompletedSerialNewAdapter extends RecyclerView.Adapter<LoadTransferCompletedSerialNewAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {

    private Context cContext;
    private ArrayList<LoadTransferBatchDataModel> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String weighingItem;
    String status = "", VanToVanFlag;
    String reqQty, totalQtyD, totalQty;
    String reasonId;
    String spec;

    public LoadTransferCompletedSerialNewAdapter(Context cContext, ArrayList<LoadTransferBatchDataModel> batch_list, String spec) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.spec = spec;
//        this.totListener = (BatchTotal) cContext;
    }

    @NonNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.loadtransfer_completed_serial_new_adapter, parent, false);
        return new ViewHolderCustomer(view, cContext);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderCustomer holder, int position) {
//        try{
        final LoadTransferBatchDataModel model = batch_list.get(position);
//        holder.tvBatchDate.setText(model.getBatch_date());
        holder.tvBatchCode.setText(model.getBatch_no());
//        if ("Y".equals(weighingItem)){
//            holder.etAdjQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getAdj_qty())));
//            holder.tvBatchQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getBatchqty())));
//            holder.tvBal_vanqty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getVan_stk_qty())));
//        }
//        else{
//            holder.etAdjQty.setText(model.getAdj_qty());
//            holder.tvBatchQty.setText(model.getBatchqty());
//            holder.tvBal_vanqty.setText(model.getVan_stk_qty());
//        }
        if (model.getChecked().equals("Y")) {
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.loadin_seleceted_sl_ld));
            holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_item_rounded_pink));
        } else {
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.circle_white));
            holder.rl_parent.setBackground(cContext.getResources().getDrawable(R.drawable.bg_switch_container));
        }
//        if(spec.equals("S"))
//        {
//            holder.rlparentcs.setVisibility(View.GONE);
//
//        }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//             }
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
        TextView tvBatchCode, tvBatchDate, tvUom, tvUomQty,etLiQty,tvBatchQty,tvBal_vanqty;
        ImageView ivMinus, ivPlus;
        EditText etAdjQty;
        RelativeLayout rlAdjPlus, rlLiPlus, rlAdjMinus, rlLiMinus,rlparentcs;

        RelativeLayout rl_parent;
        ImageView ivChecked;

        public ViewHolderCustomer(View itemView, Context cContext) {

            super(itemView);
            tvBatchDate = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchCode   = itemView.findViewById(R.id.tv_item_code_sales_adapter);

//            ivMinus = itemView.findViewById(R.id.iv_minus_case_sales_adapter1);
//            ivPlus = itemView.findViewById(R.id.iv_plus_case_sales_adapter);
//            tvUom = itemView.findViewById(R.id.tv_cs_price_sales_adapter);
//            tvBatchQty = itemView.findViewById(R.id.tv_cs_price_value_return_adapter_adapter);
////            rlAdjPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter1);
//            rlLiPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
//            rlLiMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
//            rlAdjMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter);
//            etAdjQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
//            tvBal_vanqty = itemView.findViewById(R.id.tv_adj_csqty_sales_adapter);

            rl_parent= itemView.findViewById(R.id.rl_parent_load_in_batch);
            tvBatchCode = itemView.findViewById(R.id.tv_batch_code_load_in_batch);
            ivChecked = itemView.findViewById(R.id.iv_checked_loadin_batch);
        }
    }
}
