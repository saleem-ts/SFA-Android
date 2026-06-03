package com.product.sfa.inventory.loadtransfer.batch.BadReturnBatch;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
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

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadtransfer.DecimalDigitsInputFilter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class LoadTransferBRBatchAdapter extends RecyclerView.Adapter<LoadTransferBRBatchAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {

    private Context cContext;
    private ArrayList<LoadTransferBRBatchDataModel> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String weighingItem;
    String status = "", VanToVanFlag;
    String reqQty, totalQtyD, totalQty;
    String reasonId;

    public LoadTransferBRBatchAdapter(Context cContext, ArrayList<LoadTransferBRBatchDataModel> batch_list,String weighingItem) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.totListener = (BatchTotal) cContext;
        this.weighingItem = weighingItem;

    }

    @NonNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.loadtransfer_bad_batch_adapter, parent, false);
        return new ViewHolderCustomer(view, new CustomTextWatcher());
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        try {
            final LoadTransferBRBatchDataModel model = batch_list.get(position);

            holder.tvBatchDate.setText(model.getBatch_date());
            holder.tvBatchCode.setText(model.getBatch_no());
            if ("Y".equals(weighingItem)) {
                holder.etAdjQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getAdj_qty())));
                holder.tvBatchQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getBatchqty())));
                holder.tvBal_vanqty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getVan_stk_qty())));
            } else {
                holder.etAdjQty.setText(model.getAdj_qty());
                holder.tvBatchQty.setText(model.getBatchqty());
                holder.tvBal_vanqty.setText(model.getVan_stk_qty());
            }

            // Set the CustomTextWatcher position and views
            holder.textWatcher.updatePosition(position, holder.etAdjQty, holder.tvBal_vanqty);
            holder.etAdjQty.addTextChangedListener(holder.textWatcher);
            if (weighingItem.equals("Y")) { // Allow decimals
                holder.etAdjQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                holder.etAdjQty.setFilters(new InputFilter[]{(InputFilter) new DecimalDigitsInputFilter(true)});
            } else {
                // Only integers
                holder.etAdjQty.setInputType(InputType.TYPE_CLASS_NUMBER);
                holder.etAdjQty.setFilters(new InputFilter[]{(InputFilter) new DecimalDigitsInputFilter(false)});
            }

            holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etAdjQty.clearFocus();

                    // Get the current adjustment quantity
                    String adjText = holder.etAdjQty.getText().toString().trim();
                    if (!adjText.equals("")) {
                        try {
                            if (weighingItem.equals("Y")) {
                                double batchQty = Double.parseDouble(model.getBatchqty().trim());
                                double adjQty = Double.parseDouble(adjText);

                                // Check if adjQty is less than batchQty before incrementing
                                if (adjQty < batchQty) {
                                    adjQty += 1;

                                    holder.etAdjQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (adjQty)));


                                    // Calculate the new van stock quantity, ensuring it doesn't go below 0
                                    double vanqty = batchQty - adjQty;
                                    if (vanqty < 0)
                                        vanqty = 0;
                                    holder.tvBal_vanqty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vanqty));

                                    // Update the batch list with the new quantities
                                    batch_list.get(position).setAdj_qty(holder.etAdjQty.getText().toString());
                                    batch_list.get(position).setVan_stk_qty(holder.tvBal_vanqty.getText().toString());

                                    // Notify the listener to update the total if needed
                                    totListener.updateTotalDecimal();
                                }
                            } else {
                                int batchQty = Integer.parseInt(model.getBatchqty().trim());
                                int adjQty = Integer.parseInt(adjText);

                                // Check if adjQty is less than batchQty before incrementing
                                if (adjQty < batchQty) {
                                    adjQty += 1;
                                    holder.etAdjQty.setText(String.valueOf(adjQty));

                                    // Calculate the new van stock quantity, ensuring it doesn't go below 0
                                    int vanqty = batchQty - adjQty;
                                    if (vanqty < 0)
                                        vanqty = 0;
                                    holder.tvBal_vanqty.setText(String.valueOf(Math.max(vanqty, 0)));

                                    // Update the batch list with the new quantities
                                    batch_list.get(position).setAdj_qty(holder.etAdjQty.getText().toString());
                                    batch_list.get(position).setVan_stk_qty(holder.tvBal_vanqty.getText().toString());

                                    // Notify the listener to update the total if needed
                                    totListener.updateTotal();
                                }
                            }
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                    } else {
                        holder.etAdjQty.setText(String.valueOf(0));
                    }
                }
            });

            holder.rlLiMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.rlLiMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etAdjQty.clearFocus();

                    // Get the current adjustment quantity
                    String adjqtyText = holder.etAdjQty.getText().toString().trim();
                    if (!adjqtyText.equals("")) {
                        try {
                            if (weighingItem.equals("Y")) {

                                double adjQty = Double.parseDouble(adjqtyText);
                                if (adjQty > 0) {
                                    // Decrease the adjustment quantity by 1
                                    adjQty -= 1;
                                    if (adjQty < 0)
                                        adjQty = 0;

                                    // Get the batch quantity
                                    double batchQty = Double.parseDouble(model.getBatchqty().trim());

                                    // Calculate the new van stock quantity, ensuring it doesn't exceed batchQty
                                    double vanqty = Double.parseDouble(holder.tvBal_vanqty.getText().toString().trim());
                                    vanqty = batchQty - adjQty;  // Increment by 1 up to batchQty

                                    holder.tvBal_vanqty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vanqty));
                                    holder.etAdjQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (adjQty)));

                                    // Update the batch list with the new quantities
                                    batch_list.get(position).setAdj_qty(holder.etAdjQty.getText().toString());
                                    batch_list.get(position).setVan_stk_qty(holder.tvBal_vanqty.getText().toString());

                                    // Notify the listener to update the total if needed
                                    totListener.updateTotalDecimal();
                                }
                            } else {

                                int adjQty = Integer.parseInt(adjqtyText);
                                if (adjQty > 0) {
                                    // Decrease the adjustment quantity by 1
                                    adjQty -= 1;
                                    if (adjQty < 0)
                                        adjQty = 0;
                                    holder.etAdjQty.setText(String.valueOf(adjQty));

                                    // Get the batch quantity
                                    int batchQty = Integer.parseInt(model.getBatchqty().trim());

                                    // Calculate the new van stock quantity, ensuring it doesn't exceed batchQty
                                    int vanqty = Integer.parseInt(holder.tvBal_vanqty.getText().toString().trim());
                                    vanqty = batchQty - adjQty;  // Increment by 1 up to batchQty
                                    holder.tvBal_vanqty.setText(String.valueOf(vanqty));

                                    // Update the batch list with the new quantities
                                    batch_list.get(position).setAdj_qty(holder.etAdjQty.getText().toString());
                                    batch_list.get(position).setVan_stk_qty(holder.tvBal_vanqty.getText().toString());

                                    // Notify the listener to update the total if needed
                                    totListener.updateTotal();
                                }
                            }
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                    }
                }
            });
        }catch (Exception e){
e.printStackTrace();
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
        TextView tvBatchCode, tvBatchDate, tvUom, tvBatchQty,tvBal_vanqty;
        ImageView ivMinus, ivPlus;
        EditText etAdjQty, etLiQty;
        RelativeLayout rlAdjPlus, rlLiPlus, rlAdjMinus, rlLiMinus;
        public CustomTextWatcher textWatcher;

        public ViewHolderCustomer(@NonNull View itemView, CustomTextWatcher watcher) {
            super(itemView);
            tvBatchCode = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            ivMinus = itemView.findViewById(R.id.iv_minus_case_sales_adapter1);
            ivPlus = itemView.findViewById(R.id.iv_plus_case_sales_adapter);
            tvUom = itemView.findViewById(R.id.tv_cs_price_sales_adapter);
            tvBatchQty = itemView.findViewById(R.id.tv_cs_price_value_return_adapter_adapter);
            rlAdjPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter1);
            rlLiPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
            rlLiMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
            rlAdjMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter);
            etAdjQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
            tvBal_vanqty = itemView.findViewById(R.id.tv_adj_csqty_sales_adapter);
            this.textWatcher = watcher;
        }
    }

    public void updateList(ArrayList<LoadTransferBRBatchDataModel> list) {
        batch_list = list;
        notifyDataSetChanged();
    }
    public class CustomTextWatcher implements TextWatcher {
        private int position;
        private EditText etAdjQty;
        private TextView tvbalvanqty;

        public void updatePosition(int position, EditText etAdjQty, TextView tvbalvanqty) {
            this.position = position;
            this.etAdjQty = etAdjQty;
            this.tvbalvanqty = tvbalvanqty;
        }

        @Override
        public void beforeTextChanged(CharSequence charSequence, int start, int count, int after) {
            // No need to clear etAdjQty here, as it can lead to unwanted behavior
        }

        @Override
        public void onTextChanged(CharSequence charSequence, int start, int before, int count) {
            // This method can be left empty unless you want to handle something specifically here
        }

        @Override
        public void afterTextChanged(Editable editable) {
            // Ensure that the TextWatcher doesn't trigger another text change by avoiding setText inside this method
            if (!editable.toString().isEmpty()) {
                if(weighingItem.equals("Y")) {
                    double batchQty = Double.parseDouble(batch_list.get(position).getBatchqty());
                    double enteredQty = Double.parseDouble(editable.toString().trim());

                    // Ensure enteredQty does not exceed batchQty
                    if (enteredQty > batchQty) {
                        enteredQty = batchQty;
                        etAdjQty.removeTextChangedListener(this); // Temporarily remove TextWatcher
                        etAdjQty.setText(String.valueOf(batchQty));
                        etAdjQty.setSelection(etAdjQty.getText().length());
                        etAdjQty.addTextChangedListener(this); // Re-add TextWatcher
                    }

                    double adjQty = batchQty - enteredQty;
                    tvbalvanqty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", adjQty));

                    // Update the batch list with the new quantities
                    batch_list.get(position).setAdj_qty(String.valueOf(enteredQty));
                    batch_list.get(position).setVan_stk_qty(String.valueOf(adjQty));

                    // Notify the listener to update the total if needed
                    totListener.updateTotalDecimal();
                }
                else{
                    int batchQty = Integer.parseInt(batch_list.get(position).getBatchqty());
                    int enteredQty = Integer.parseInt(editable.toString().trim());

                    // Ensure enteredQty does not exceed batchQty
                    if (enteredQty > batchQty) {
                        enteredQty = batchQty;
                        etAdjQty.removeTextChangedListener(this); // Temporarily remove TextWatcher
                        etAdjQty.setText(String.valueOf(batchQty));
                        etAdjQty.setSelection(etAdjQty.getText().length());
                        etAdjQty.addTextChangedListener(this); // Re-add TextWatcher
                    }

                    int adjQty = batchQty - enteredQty;
                    tvbalvanqty.setText(String.valueOf(adjQty));

                    // Update the batch list with the new quantities
                    batch_list.get(position).setAdj_qty(String.valueOf(enteredQty));
                    batch_list.get(position).setVan_stk_qty(String.valueOf(adjQty));

                    // Notify the listener to update the total if needed
                    totListener.updateTotal();
                }
            }
        }

    }

    }







