package com.product.sfa.inventory.vanstock.badstock;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class VanBadStockSerialAdapter extends RecyclerView.Adapter<VanBadStockSerialAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {

    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    BatchTotal totListener;
    String reasonId;
    public VanBadStockSerialAdapter(Context cContext, ArrayList<BatchArrayList> batch_list) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.totListener = (BatchTotal) cContext;
    }

    @Override
    public VanBadStockSerialAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.vanstock_serial_adapter, parent, false);
        return new VanBadStockSerialAdapter.ViewHolderCustomer(view, new CustomTextWatcher());
    }

    @Override
    public void onBindViewHolder(VanBadStockSerialAdapter.@NonNull ViewHolderCustomer holder, int position) {
        final BatchArrayList model = batch_list.get(position);
        holder.tvBatchDate.setText(model.getBatch_Date());
        holder.tvBatchCode.setText(model.getBatchNumber());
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
        // Handle alert positive button click
    }


    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        // Handle alert negative button click
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvBatchCode, tvBatchDate, tvUom, tvUomQty;
        ImageView ivChecked;

        public ViewHolderCustomer(@NonNull View itemView, CustomTextWatcher watcher) {
            super(itemView);

            tvBatchCode = itemView.findViewById(R.id.tv_batch_code_load_in_batch);
            tvBatchDate = itemView.findViewById(R.id.tv_batch_date_load_in_batch);
            ivChecked = itemView.findViewById(R.id.iv_checked_loadin_batch);
        }
    }

    public void updateList(ArrayList<BatchArrayList> list) {
        batch_list = list;
        notifyDataSetChanged();
    }

    public class CustomTextWatcher implements TextWatcher {
        private int position;
        private EditText etPieceQty, etLiQty,etAdjQty;
        private TextView tvAdjQty;

        public void updatePosition(int position, String tvFlag, EditText etPieceQty, EditText etAdjQty, EditText etLiQty) {
            this.position = position;
            this.etPieceQty = etPieceQty;
            this.etAdjQty = etAdjQty;
            this.etLiQty = etLiQty;
        }

        @Override
        public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            // Initialize etAdjQty to 0 when editing begins
            etAdjQty.setText("0");
            batch_list.get(position).setAdj_Qty("0");
        }

        @Override
        public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {}

        @Override
        public void afterTextChanged(Editable editable) {
//            if (isEditing) {
//                String strText = editable.toString().trim();
//
//                if (strText.isEmpty()) {
//                    batch_list.get(position).setSys_qty("0");
//                    batch_list.get(position).setAdj_qty(batch_list.get(position).getBatchqty());
//                    etLiQty.setText("0");
//                } else {
//                    if (!isNumberValid(strText)) {
//                        etLiQty.setText("0");
//                        batch_list.get(position).setSys_qty("0");
//                        batch_list.get(position).setAdj_qty(batch_list.get(position).getBatchqty());
//                    } else {
//                        int sysQty = Integer.parseInt(strText);
//                        int batchQty = Integer.parseInt(batch_list.get(position).getBatchqty());
//                        if (sysQty > batchQty) {
//                            batch_list.get(position).setSys_qty("0");
//                            batch_list.get(position).setAdj_qty(String.valueOf(batchQty));
//                            etLiQty.setText("0");
//                        } else {
//                            int adjQty = batchQty - sysQty;
//                            batch_list.get(position).setAdj_qty(String.valueOf(adjQty));
//                            batch_list.get(position).setSys_qty(String.valueOf(sysQty));
//                            etAdjQty.setText(String.valueOf(adjQty)); // Update etAdjQty field
//                        }
//                    }
//                }
//
//                totListener.updateTotal();
//            }
        }

    }
}

