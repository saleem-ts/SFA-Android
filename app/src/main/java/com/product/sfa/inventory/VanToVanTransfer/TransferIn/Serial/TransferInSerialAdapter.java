package com.product.sfa.inventory.VanToVanTransfer.TransferIn.Serial;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.batch.BatchTotal;
import com.product.sfa.inventory.VanToVanTransfer.batch.TROUTBatchArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class TransferInSerialAdapter extends RecyclerView.Adapter<TransferInSerialAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{


    private Context cContext;
    private ArrayList<TROUTBatchArrayList> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String weighingItem;
    String status="",VanToVanFlag;
    String reqQty,totalQtyD,totalQty;
    String reasonId,ItemId;


    public TransferInSerialAdapter(Context cContext, ArrayList<TROUTBatchArrayList> batch_list, String weighingItem, String status, String VanToVanFlag, String reasonId, String ItemId) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.weighingItem = weighingItem;
        this.status = status;
        this.VanToVanFlag = VanToVanFlag;
        this.reasonId = reasonId;
        this.ItemId = ItemId;

//        this.reqQty = reqQty;
//        this.totalQtyD = totalQtyD;
//        this.totalQty = totalQty;
        this.totListener =  (BatchTotal) cContext;

    }

    @Override
    public TransferInSerialAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.tr_out_serial_adapter, parent, false);

        return new TransferInSerialAdapter.ViewHolderCustomer(view);

    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(TransferInSerialAdapter.@NonNull ViewHolderCustomer holder, int position) {
        try {

        final TROUTBatchArrayList model = batch_list.get(position);
        holder.tvBatchDate.setText(model.getBatch_Code());
        holder.tvBatchCode.setText(model.getBatch_Date());
        holder.tvUom.setText(model.getBatch_Uom());
        holder.tvUomQty.setText(model.getSysQty());
        holder.etLiQty.setText(model.getLiQty());
        holder.tvLiQty.setText(model.getLiQty());
        holder.etAdjQty.setText(model.getAdjQty());
        if (status.equals("SR") || status.equals("SJ") || status.equals("RM")|| status.equals("RC")|| status.equals("IN")){

        }
        else{

            holder.rl_parent.setOnClickListener(view -> {
                //   Log.d("LoadTransferSerialAdapter", "Checkbox clicked at position: " + position);
                if (model.getChecked().equals("Y")) {
                    model.setLiQty("0");
                    model.setChecked("N");
                    TempSerialAdjustTableAdapter.insertAllBatchDataNew(batch_list.get(position).getItemId(),batch_list.get(position).getBatch_Code(),"N");
                    //   TempSerialAdjustTableAdapter.deleteDetaildataserial(ItemId,batch_list.get(position).getBatch_Code());
                    holder.iv_checked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
                    totListener.updateTotal();
                } else {
                    model.setLiQty("1");
                    model.setChecked("Y");
                    holder.iv_checked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
                    // TempSerialAdjustTableAdapter.insertAllSerialDataTrIN(ItemId,batch_list.get(position).getBatch_Code(),batch_list.get(position).getLiQty(),batch_list.get(position).getAdjQty());
                    TempSerialAdjustTableAdapter.insertAllBatchDataNew(batch_list.get(position).getItemId(),batch_list.get(position).getBatch_Code(),"Y");
                    totListener.updateTotal();

                }
                notifyItemChanged(position);
            });




            holder.tvLiQty.setVisibility(View.INVISIBLE);
        }
        if (model.getChecked().equals("Y")){
            holder.iv_checked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
        }else {
            holder.iv_checked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
        }
        } catch (Exception ex) {
            ex.printStackTrace();

        }



    }
    @Override
    public int getItemCount() {
        return batch_list.size();
    }

    public boolean isNumberValid(String number) {

        return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$");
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
        TextView tvUomQty,etAdjQty,tvLiQty;
        ImageView ivMinus,ivPlus,iv_checked;

        EditText etLiQty;
        // RelativeLayout rlCustomerItems;
        RelativeLayout rl_parent;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            //  rlCustomerItems= itemView.findViewById(R.id.rl_customer_profile_adapter);
            tvBatchCode = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            rl_parent = itemView.findViewById(R.id.rl_cs_pc);

            tvUom = itemView.findViewById(R.id.tv_cs_price_sales_adapter);
            //tvPcPrice = itemView.findViewById(R.id.tv_pc_val);
            tvUomQty = itemView.findViewById(R.id.tv_cs_price_value_return_adapter_adapter);
           etLiQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
            tvLiQty = itemView.findViewById(R.id.tv_adj_csqty_sales_adapter1);
            etAdjQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter);
            iv_checked = itemView.findViewById(R.id.iv_checked_loadin_batch);
            // tvPcQty = itemView.findViewById(R.id.et2);

//
        }
    }

    public void updateList(ArrayList<TROUTBatchArrayList> list) {
        batch_list = list;
        notifyDataSetChanged();

    }


}

