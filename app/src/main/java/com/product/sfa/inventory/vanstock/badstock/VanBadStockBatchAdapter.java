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
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class VanBadStockBatchAdapter extends RecyclerView.Adapter<VanBadStockBatchAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {

    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String weighingItem;
    String status = "", VanToVanFlag;
    String reqQty, totalQtyD, totalQty;
    String reasonId;

    public VanBadStockBatchAdapter(Context cContext, ArrayList<BatchArrayList> batch_list,String weighingItem) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.weighingItem = weighingItem;
        this.totListener = (BatchTotal) cContext;
    }

    @Override
    public VanBadStockBatchAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.vanstock_batch_adapter, parent, false);
        return new VanBadStockBatchAdapter.ViewHolderCustomer(view, new CustomTextWatcher());
    }

    @Override
    public void onBindViewHolder(VanBadStockBatchAdapter.@NonNull ViewHolderCustomer holder, int position) {
        try{
        final BatchArrayList model = batch_list.get(position);
        holder.tvBatchDate.setText(model.getBatch_Date());
        holder.tvBatchCode.setText(model.getBatchNumber());
//        holder.etAdjQty.setText(model.getAdj_qty());
        if(weighingItem.equals("Y")) {
            holder.tvUomQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getBatchQty())));
        }
        else {
            int intBatchQty = (int) Double.parseDouble(model.getBatchQty());
            holder.tvUomQty.setText(String.valueOf(intBatchQty));
        }
        holder.tvUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getBatch_Uom()));

//        holder.etLiQty.setText(model.getLi_qty());

//        holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
//                holder.etLiQty.clearFocus();
//                if (holder.etLiQty.getText().length() > 0) {
//                    if (Integer.parseInt(model.getBatchqty()) > Integer.parseInt(holder.etLiQty.getText().toString())) {
//                        int val = Integer.parseInt(holder.etLiQty.getText().toString());
//                        val = val + 1;
//                        holder.etLiQty.setText(String.valueOf(val));
//                        int Value = Integer.parseInt(model.getBatchqty()) - val;
//                        holder.etAdjQty.setText(String.valueOf(Value));
//                        batch_list.get(position).setAdj_qty(holder.etAdjQty.getText().toString());
//                        batch_list.get(position).setSys_qty(holder.etLiQty.getText().toString());
//                        isEditing = false;
//                        totListener.updateTotal();
//                    }
//                } else {
//                    holder.etLiQty.setText(String.valueOf(0));
//                }
//            }
//        });
//
//        holder.rlLiMinus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                holder.rlLiMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
//                holder.etLiQty.clearFocus();
//                if (!holder.etLiQty.getText().toString().equals("")) {
//                    if (Integer.parseInt(holder.etLiQty.getText().toString()) != 0) {
//                        int val = Integer.parseInt(holder.etLiQty.getText().toString());
//                        val = val - 1;
//                        val = Math.max(val, 0);
//                        holder.etLiQty.setText(String.valueOf(val));
//                        int Value = Integer.parseInt(model.getBatchqty()) - val;
//                        holder.etAdjQty.setText(String.valueOf(Value));
//                        batch_list.get(position).setAdj_qty(holder.etAdjQty.getText().toString());
//                        batch_list.get(position).setSys_qty(holder.etLiQty.getText().toString());
//                        isEditing = false;
//                        totListener.updateTotal();
//                    }
//                }
//            }
//        });
//
//        holder.etLiQty.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                holder.etLiQty.getText().clear();
//            }
//        });
//
//        holder.etLiQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
//            @Override
//            public void onFocusChange(View view, boolean b) {
//                if (b) {
//                    holder.textWatcher.updatePosition(position, "liQty", holder.etLiQty, holder.etAdjQty, holder.etAdjQty);
//                    holder.etLiQty.addTextChangedListener(holder.textWatcher);
//                    isEditing = true;
//                } else {
//                    holder.etLiQty.removeTextChangedListener(holder.textWatcher);
//                    isEditing = false;
//                }
//            }
//        });
//
//        holder.etAdjQty.setSelection(holder.etAdjQty.getText().length());
//        holder.etLiQty.setSelection(holder.etLiQty.getText().length());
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
        // Handle alert positive button click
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
        // Handle alert negative button click
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvBatchCode, tvBatchDate, tvUom, tvUomQty;
        ImageView ivMinus, ivPlus;
        EditText etAdjQty, etLiQty;
        RelativeLayout rlAdjPlus, rlLiPlus, rlAdjMinus, rlLiMinus;
        public CustomTextWatcher textWatcher;

        public ViewHolderCustomer(@NonNull View itemView, CustomTextWatcher watcher) {
            super(itemView);
            tvBatchDate = itemView.findViewById(R.id.tv_item_name_sales_adapter);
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
            this.textWatcher = watcher;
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

