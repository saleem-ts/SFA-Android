package com.product.sfa.actionhistory.VanToVanTransfer.batch;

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
import com.product.sfa.inventory.VanToVanTransfer.batch.BatchTotal;
import com.product.sfa.inventory.VanToVanTransfer.batch.TROUTBatchArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class TransferOutAHBatchAdapter extends RecyclerView.Adapter<TransferOutAHBatchAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{


    private Context cContext;
    private ArrayList<TROUTBatchArrayList> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String weighingItem;
    String status="",VanToVanFlag;
    String reqQty,totalQtyD,totalQty;
    String reasonId;


    public TransferOutAHBatchAdapter(Context cContext, ArrayList<TROUTBatchArrayList> batch_list, String weighingItem, String status, String VanToVanFlag, String reasonId) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.weighingItem = weighingItem;
        this.status = status;
        this.VanToVanFlag = VanToVanFlag;
        this.reasonId = reasonId;
//        this.reqQty = reqQty;
//        this.totalQtyD = totalQtyD;
//        this.totalQty = totalQty;
        this.totListener =  (BatchTotal) cContext;

    }

    @Override
    public TransferOutAHBatchAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.tr_out_ah_batch_adapter, parent, false);

        return new ViewHolderCustomer(view, new CustomTextWatcher());

    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
//        try {

            final TROUTBatchArrayList model = batch_list.get(position);
            holder.tvBatchDate.setText(model.getBatch_Code());
            holder.tvBatchCode.setText(model.getBatch_Date());
            holder.tvUom.setText(model.getBatch_Uom());
            holder.tvUomQty.setText(model.getSysQty());
        holder.etLiQty.setText(model.getLiQty());
        holder.tvLiQty.setText(model.getLiQty());
        holder.etAdjQty.setText(model.getAdjQty());
            if (status.equals("SR") || status.equals("SJ") || status.equals("RM")|| status.equals("RC")|| status.equals("IN")){
                holder.rlLiPlus.setVisibility(View.INVISIBLE);
                holder.rlLiMinus.setVisibility(View.INVISIBLE);
                holder.etLiQty.setVisibility(View.INVISIBLE);
            }
            else{

                holder.tvLiQty.setVisibility(View.INVISIBLE);
            }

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




            holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etLiQty.clearFocus();
                    if (holder.etLiQty.getText().length() > 0) {
                            if (Integer.parseInt(model.getSysQty()) > Integer.parseInt(holder.etLiQty.getText().toString())) {
//
//                                int val = Integer.parseInt(holder.etLiQty.getText().toString());
//                                val = val + Integer.parseInt(model.getBatchUomUpc());
//                                holder.etLiQty.setText(String.valueOf(val));
//                                int Value = Integer.parseInt(model.getSysQty()) - val;
//                                holder.etAdjQty.setText(String.valueOf(Value));
//                                batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
//                                batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
//                                isEditing = false;
//                                totListener.updateTotal();
//                            } else {
//                                int balance = Integer.parseInt(model.getSysQty()) - Integer.parseInt(holder.etLiQty.getText().toString());
//                                int val = Integer.parseInt(holder.etLiQty.getText().toString());
//                                val = val + balance;
//                                int Value = Integer.parseInt(model.getSysQty()) - val;
//                                holder.etAdjQty.setText(String.valueOf(Value));
//                                batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
//                                batch_list.get(position).setLiQty(String.valueOf(val));
//                                holder.etLiQty.setText(String.valueOf(val));
//                                isEditing = false;
//                                totListener.updateTotal();
//                            }
                                int val = Integer.parseInt(holder.etLiQty.getText().toString());
                                val = val + 1;
                                holder.etLiQty.setText(String.valueOf(val));
                                int Value = Integer.parseInt(model.getSysQty()) - val;
                                holder.etAdjQty.setText(String.valueOf(Value));
                                batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                                isEditing = false;
                                totListener.updateTotal();
                            }
                    } else {
                        holder.etLiQty.setText(String.valueOf(0));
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
                                    if (val > 0) {
                                        val = val;
                                    } else {
                                        val = 0;
                                    }
                                    holder.etLiQty.setText(String.valueOf(val));
                                    int Value = Integer.parseInt(model.getSysQty()) - val;
                                    holder.etAdjQty.setText(String.valueOf(Value));

                                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                    batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                                    isEditing = false;
                                    totListener.updateTotal();
                                }
                            }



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
                            holder.textWatcher.updatePosition(position, "liQty", model.getIndex(), holder.etLiQty, holder.tvUomQty, holder.etAdjQty);
                            holder.etLiQty.addTextChangedListener(holder.textWatcher);
                            isEditing = true;
                        }
                    } else {
                        holder.etLiQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                    }
                }
            });
       //     holder.etAdjQty.setSelection(holder.etAdjQty.getText().length());
            holder.etLiQty.setSelection(holder.etLiQty.getText().length());
//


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
        ImageView ivMinus,ivPlus;

        EditText etLiQty;
        // RelativeLayout rlCustomerItems;
        RelativeLayout rlAdjPlus,rlLiPlus,rlAdjMinus,rlLiMinus;

        public CustomTextWatcher textWatcher;

        public ViewHolderCustomer(@NonNull View itemView, CustomTextWatcher watcher) {
            super(itemView);
            //  rlCustomerItems= itemView.findViewById(R.id.rl_customer_profile_adapter);
            tvBatchCode = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            ivMinus = itemView.findViewById(R.id.iv_minus_case_sales_adapter1);
            ivPlus = itemView.findViewById(R.id.iv_plus_case_sales_adapter);
            tvUom = itemView.findViewById(R.id.tv_cs_price_sales_adapter);
            //tvPcPrice = itemView.findViewById(R.id.tv_pc_val);
            tvUomQty = itemView.findViewById(R.id.tv_cs_price_value_return_adapter_adapter);
            rlAdjPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter1);
            rlLiPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
            rlLiMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
            rlAdjMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter);
            etLiQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
            tvLiQty = itemView.findViewById(R.id.tv_adj_csqty_sales_adapter1);
            etAdjQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter);
            // tvPcQty = itemView.findViewById(R.id.et2);

            this.textWatcher = watcher;
//        SpinnerDataModel values= new SpinnerDataModel();
//        values.setId("0");
//values.setName("123");
//
//        SpinnerDataModel value2s= new SpinnerDataModel();
//        value2s.setId("0");
//        value2s.setName("123");
//        cusTypeList.add(value2s);
        }
    }

    public void updateList(ArrayList<TROUTBatchArrayList> list) {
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
        private TextView tvAdjQty,etLiQty;
        EditText etPieceQty;
        int etVal;

        public void updatePosition(int position, String tvFlag, int listPosition, EditText etPieceQty, TextView tvAdjQty,TextView etLiQty ) {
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
//            try {

                if (isEditing) {

                    strText = editable.toString().trim();

                     {

                        batch_list.get(position).setLiQty(strText);
                        if (batch_list.get(position).getLiQty().equals("")) {
                                batch_list.get(position).setLiQty("0");
                            batch_list.get(position).setAdjQty(batch_list.get(position).getSysQty());
                            etLiQty.setText(batch_list.get(position).getSysQty());
                            totListener.updateTotal();
                        } else {
                                if (!isNumberValid(strText)) {
                                    etLiQty.setText("0");
                                    batch_list.get(position).setLiQty("0");
                                    notifyItemChanged(position);
                                    totListener.updateTotal();
                                } else {
                                    if (Integer.parseInt(batch_list.get(position).getLiQty()) != 0) {
                                        if (Integer.parseInt(batch_list.get(position).getSysQty()) < Integer.parseInt(batch_list.get(position).getLiQty())) {
                                            batch_list.get(position).setLiQty(batch_list.get(position).getSysQty());
                                            //tvAdjQty.setText(batch_list.get(position).getAdjQty());
                                            //etPieceQty.setText(batch_list.get(position).getSysQty());
                                            batch_list.get(position).setAdjQty("0");

                                            etLiQty.setText("0");
                                            notifyItemChanged(position);
                                            totListener.updateTotal();
                                        } else if (Integer.parseInt(batch_list.get(position).getSysQty()) == Integer.parseInt(batch_list.get(position).getLiQty())) {
                                            batch_list.get(position).setAdjQty("0");
                                            etLiQty.setText("0");
                                            notifyItemChanged(position);
                                            totListener.updateTotal();
                                        } else if (Integer.parseInt(batch_list.get(position).getSysQty()) >= Integer.parseInt(batch_list.get(position).getLiQty())) {
                                            int adjVal = Integer.parseInt(batch_list.get(position).getSysQty()) - Integer.parseInt(batch_list.get(position).getLiQty());
                                            batch_list.get(position).setAdjQty(String.valueOf(adjVal));
                                            etLiQty.setText(batch_list.get(position).getAdjQty());
                                            notifyItemChanged(position);
                                            totListener.updateTotal();
                                        }
                                    } else {
                                        // etPieceQty.setText(batch_list.get(position).getSysQty());
                                        batch_list.get(position).setAdjQty("0");
                                        etLiQty.setText("0");
                                        notifyItemChanged(position);
                                        totListener.updateTotal();
                                        //tvAdjQty.setText(batch_list.get(position).getHQty());
                                    }
                                }
                        }


                    }

                }
//            }
//            catch (Exception e){
//                showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//            }

        }


        private Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
                    isEditing = false;
                }
            }
        };
    }
    public double calculatePicQty() {
        double Total = 0;
//        try {
            for (int i = 0; i < batch_list.size(); i++) {

                Total = Total + Double.parseDouble(batch_list.get(i).getLiQty());
            }

//        }  catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }
        return Total;
    }
}

