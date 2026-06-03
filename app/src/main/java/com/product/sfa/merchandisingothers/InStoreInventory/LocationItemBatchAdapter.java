package com.product.sfa.merchandisingothers.InStoreInventory;

import android.content.Context;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.TemporarySalesBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LocationItemBatchAdapter extends RecyclerView.Adapter<LocationItemBatchAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {


    private Context cContext;
    private ArrayList<InstoreInventoryDataModel> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String weighingItem,itemId;
    String isPage,qtyAddedStatus;
    int totalQty;

    public LocationItemBatchAdapter(Context cContext, ArrayList<InstoreInventoryDataModel> batch_list) {
        this.cContext = cContext;
        this.batch_list = batch_list;

    }

    @Override
    public LocationItemBatchAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.sales_batch_adapter, parent, false);

        return new LocationItemBatchAdapter.ViewHolderCustomer(view, new LocationItemBatchAdapter.CustomTextWatcher());

    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(LocationItemBatchAdapter.@NonNull ViewHolderCustomer holder, int position) {
        {
            InstoreInventoryDataModel model = batch_list.get(position);


            holder.tvBatchDate.setText(model.getBatchNumber());
            holder.tvBatchCode.setText(model.getExpiryDate());
            holder.tvUom.setVisibility(View.GONE);

            holder.tvUomQty.setText(model.getSoldQty());
            holder.etLiQty.setText(model.getAvailableQty());


            holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etLiQty.clearFocus();

                    if ((Integer.parseInt(model.getSoldQty()) > Integer.parseInt(holder.etLiQty.getText().toString()))) {
                        int val = Integer.parseInt(holder.etLiQty.getText().toString());
                        val = val + 1;
                        holder.etLiQty.setText(String.valueOf(val));
                        InstoreInventoryDataModel model = batch_list.get(position);
                        batch_list.get(position).setAvailableQty(holder.etLiQty.getText().toString());
                        isEditing = false;

                    } else {
                        holder.etLiQty.setText(model.getSoldQty());
                    }

                }
            });

            holder.rlLiMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        holder.rlLiMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        holder.etLiQty.clearFocus();
                        if (!holder.etLiQty.getText().toString().equals("")) {
                            if (Integer.parseInt(holder.etLiQty.getText().toString()) != 0) {
                                int val = Integer.parseInt(holder.etLiQty.getText().toString());
                                val = val - 1;
                                if(val > 0){
                                    val = val;
                                }
                                else {
                                    val = 0;
                                }
                                holder.etLiQty.setText(String.valueOf(val));

                                batch_list.get(position).setAvailableQty(holder.etLiQty.getText().toString());
                                isEditing = false;

                            }
                        }



                    }
                }
            });


            holder.etAdjQty.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    holder.etAdjQty.getText().clear();

                }
            });

            holder.etAdjQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {
                        //if(Integer.parseInt(holder.etHUom.getText().toString().trim()) < Integer.parseInt(model.getHQty()))
                        {
                            holder.textWatcher.updatePosition(position, "case", position, holder.etAdjQty, holder.tvUomQty, holder.etLiQty);
                            holder.etAdjQty.addTextChangedListener(holder.textWatcher);
                            isEditing = true;
                        }
                    } else {
                        holder.etAdjQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                    }

                }
            });

            holder.etLiQty.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    holder.etLiQty.getText().clear();

                }
            });

            holder.etLiQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {
                        //if(Integer.parseInt(holder.etHUom.getText().toString().trim()) < Integer.parseInt(model.getHQty()))
                        {
                            holder.textWatcher.updatePosition(position, "liQty", position, holder.etLiQty, holder.tvUomQty, holder.etAdjQty);
                            holder.etLiQty.addTextChangedListener(holder.textWatcher);
                            isEditing = true;
                        }
                    } else {
                        holder.etLiQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                    }
                }
            });
            holder.etAdjQty.setSelection(holder.etAdjQty.getText().length());
            holder.etLiQty.setSelection(holder.etLiQty.getText().length());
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

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvBatchCode;

        TextView tvBatchDate;
        TextView tvUom;
        TextView tvUomQty;

        EditText etAdjQty,etLiQty;
        // RelativeLayout rlCustomerItems;
        RelativeLayout rlAdjPlus,rlLiPlus,rlAdjMinus,rlLiMinus;

        public LocationItemBatchAdapter.CustomTextWatcher textWatcher;

        public ViewHolderCustomer(@NonNull View itemView, LocationItemBatchAdapter.CustomTextWatcher watcher) {
            super(itemView);
            //  rlCustomerItems= itemView.findViewById(R.id.rl_customer_profile_adapter);
            tvBatchCode = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            tvUom = itemView.findViewById(R.id.tv_cs_price_sales_adapter);
            //tvPcPrice = itemView.findViewById(R.id.tv_pc_val);
            tvUomQty = itemView.findViewById(R.id.tv_cs_price_value_return_adapter_adapter);
            rlAdjPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter1);
            rlLiPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
            rlLiMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
            rlAdjMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter);
            etLiQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
            etAdjQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter);
            // tvPcQty = itemView.findViewById(R.id.et2);

            this.textWatcher = watcher;
        }
    }

    public void updateList(ArrayList<InstoreInventoryDataModel> list) {
        batch_list = list;
        notifyDataSetChanged();

    }

    public class CustomTextWatcher implements TextWatcher {

        private int position;
        private int listPosition;
        long delay = 1000;
        private String tvFlag;
        long last_text_edit_time = 0;
        String strText = "";
        Handler handler = new Handler();
        private TextView tvAdjQty;
        private EditText etPieceQty,etLiQty;
        int etVal;

        public void updatePosition(int position, String tvFlag, int listPosition, EditText etPieceQty, TextView tvAdjQty,EditText etLiQty ) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            this.tvAdjQty = tvAdjQty;
            this.etPieceQty = etPieceQty;
            this.etLiQty = etLiQty;

        }

        @Override
        public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

        }

        @Override
        public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

        }

        @Override
        public void afterTextChanged(Editable editable) {
            try {

                if (isEditing) {

                    strText = editable.toString().trim();

                    // Remove leading zeros
                    if (strText.startsWith("0") && strText.length() > 1) {
                        strText = strText.replaceFirst("^0+(?!$)", "");
                        etLiQty.setText(strText);
                        etLiQty.setSelection(strText.length());  // Move cursor to the end
                    }


                    if (strText.equals("")) {
                        batch_list.get(position).setAvailableQty("0");
                        etLiQty.setText("0");
                        etLiQty.setSelection(etLiQty.getText().length()); // Move cursor to the end
                        notifyItemChanged(position);


                    }else {

                        if (!isNumberValid(strText)) {
                            etLiQty.setText("0");
                            batch_list.get(position).setAvailableQty("0");
                            notifyItemChanged(position);

                        } else {
                            batch_list.get(position).setAvailableQty("0");

                            if (Integer.parseInt(strText) != 0) {

                                if (  Integer.parseInt( batch_list.get(position).getSoldQty() ) >=Integer.parseInt(strText) ) {
//                                    if (Integer.parseInt(strText) <= Integer.parseInt(batch_list.get(position).getSysQty())) {
//                                        if (Integer.parseInt(strText) <= totalQty) {
                                            batch_list.get(position).setAvailableQty(strText);
                                            notifyItemChanged(position);


                                        } else {
                                            batch_list.get(position).setAvailableQty("0");
                                            etLiQty.setText("0");
                                            notifyItemChanged(position);


                                        }


//
                            } else {
                                batch_list.get(position).setAvailableQty("0");

                                etLiQty.setText("0");
                                notifyItemChanged(position);


                            }
                        }
                    }

                }
            }
            catch (Exception e){
                showAlertDialog(cContext.getResources().getString(R.string.alert), String.valueOf(e), cContext.getResources().getString(R.string.ok), "", "");
            }

        }


        private Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
                    isEditing = false;
                }
            }
        };

    }
}
