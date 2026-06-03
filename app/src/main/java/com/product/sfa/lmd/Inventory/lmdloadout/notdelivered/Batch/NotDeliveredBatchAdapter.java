package com.product.sfa.lmd.Inventory.lmdloadout.notdelivered.Batch;

import android.content.Context;
import android.os.Handler;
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
import com.product.sfa.inventory.loadin.DecimalDigitsInputFilter;
import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.lmd.customer.customeroperation.Return.BatchTotal;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class NotDeliveredBatchAdapter extends RecyclerView.Adapter<NotDeliveredBatchAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{


    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String weighingItem;
    String status="",VanToVanFlag;
    String reqQty,totalQtyD,totalQty;
    String reasonId;


    public NotDeliveredBatchAdapter(Context cContext, ArrayList<BatchArrayList> batch_list,String weighingItem, String status) {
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

    @NonNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.loadin_batch_adapter, parent, false);

        return new ViewHolderCustomer(view, new CustomTextWatcher());

    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        try {

        final BatchArrayList model = batch_list.get(position);
        holder.tvBatchDate.setText(model.getBatch_Code());
        holder.tvBatchCode.setText(model.getBatch_Date());
        holder.tvUom.setText(model.getBatch_Uom());
        holder.tvUomQty.setText(model.getSysQty());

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

        if (weighingItem.equals("Y")) {
            if (model.getAdjQty().equals("0.000")) {
                holder.etAdjQty.setText("");
            } else {
                holder.etAdjQty.setText(model.getAdjQty());
            }
            if (model.getLiQty().equals("0.000")) {
                holder.etLiQty.setText("");
            } else {
                holder.etLiQty.setText(model.getLiQty());
            }
        } else
        {
            if (model.getAdjQty().equals("0")) {
                holder.etAdjQty.setText("");
            } else {
                holder.etAdjQty.setText(model.getAdjQty());
            }
            if (model.getLiQty().equals("0")) {
                holder.etLiQty.setText("");
            } else {
                holder.etLiQty.setText(model.getLiQty());
            }
        }
            if (weighingItem.equals("Y")) {

                int decimalCount = 0;
                String dCount = StartEndDayProcessSharedPref.getweighing_decimalcount();
                if (dCount != null && !dCount.isEmpty()) {
                    decimalCount = Integer.parseInt(dCount);
                }
                if (decimalCount > 0) {
                    InputFilter[] filters = new InputFilter[]{new DecimalDigitsInputFilter(10, decimalCount)};
                    holder.etLiQty.setFilters(filters);

                }
            } else {
                holder.etLiQty.setInputType(InputType.TYPE_CLASS_NUMBER);

            }
        holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                holder.etLiQty.clearFocus();
                String qtyText = holder.etLiQty.getText().toString().trim();
                if(weighingItem.equals("Y")){
                    double sysqty= safeParseDouble(model.getSysQty());
                    double currentval=safeParseDouble(holder.etLiQty.getText().toString());
                    if (sysqty > currentval) {
                        double newval = currentval + 1;
                        if(newval <= sysqty) {
                            holder.etLiQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(String.valueOf(newval))));
                            double Value = Double.parseDouble(model.getSysQty()) - newval;
                            holder.etAdjQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(String.valueOf(Value))));
                        }else{
                            holder.etLiQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(String.valueOf(currentval))));
                            double Value = Double.parseDouble(model.getSysQty()) - currentval;
                            holder.etAdjQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(String.valueOf(Value))));

                        }
//                                holder.etAdjQty.setText(String.valueOf(Value));
                        batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                        batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                        isEditing = false;
                        totListener.updateTotalDecimal();
                    } else {
                        Double balance = Double.parseDouble(model.getSysQty()) - Double.parseDouble(holder.etLiQty.getText().toString());
                        Double val = Double.parseDouble(String.valueOf(0));
                        val = val + 1;
                        Double Value = Double.parseDouble(model.getSysQty()) - val;
//                                holder.etAdjQty.setText(String.valueOf(Value));
                        holder.etLiQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(String.valueOf( val))));
                        holder.etAdjQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(String.valueOf(Value))));
                        batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                        batch_list.get(position).setLiQty(String.valueOf(val));
                        isEditing = false;
                        totListener.updateTotalDecimal();
                    }
                } else{
                    int currentQty = 0;
                    try {
                        currentQty = Integer.parseInt(qtyText);
                    } catch (NumberFormatException e) {
                        currentQty = 0;
                    }
                    int sysQty = Integer.parseInt(model.getSysQty());
                    if (currentQty < sysQty) {
                        currentQty += 1;
                        holder.etLiQty.setText(String.valueOf(currentQty));
                        int adjQty = sysQty - currentQty;
                        holder.etAdjQty.setText(String.valueOf(adjQty));
                        batch_list.get(position).setAdjQty(String.valueOf(adjQty));
                        batch_list.get(position).setLiQty(String.valueOf(currentQty));
                        isEditing = false;
                        totListener.updateTotal();
                    }
                }

            }
        });
//        holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
//                holder.etLiQty.clearFocus();
//                if (holder.etLiQty.getText().length() > 0) {
//                    if (Integer.parseInt(model.getSysQty()) > Integer.parseInt(holder.etLiQty.getText().toString())) {
////
////                                int val = Integer.parseInt(holder.etLiQty.getText().toString());
////                                val = val + Integer.parseInt(model.getBatchUomUpc());
////                                holder.etLiQty.setText(String.valueOf(val));
////                                int Value = Integer.parseInt(model.getSysQty()) - val;
////                                holder.etAdjQty.setText(String.valueOf(Value));
////                                batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
////                                batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
////                                isEditing = false;
////                                totListener.updateTotal();
////                            } else {
////                                int balance = Integer.parseInt(model.getSysQty()) - Integer.parseInt(holder.etLiQty.getText().toString());
////                                int val = Integer.parseInt(holder.etLiQty.getText().toString());
////                                val = val + balance;
////                                int Value = Integer.parseInt(model.getSysQty()) - val;
////                                holder.etAdjQty.setText(String.valueOf(Value));
////                                batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
////                                batch_list.get(position).setLiQty(String.valueOf(val));
////                                holder.etLiQty.setText(String.valueOf(val));
////                                isEditing = false;
////                                totListener.updateTotal();
////                            }
//                        int val = Integer.parseInt(holder.etLiQty.getText().toString());
//                        val = val + 1;
//                        holder.etLiQty.setText(String.valueOf(val));
//                        int Value = Integer.parseInt(model.getSysQty()) - val;
//                        holder.etAdjQty.setText(String.valueOf(Value));
//                        batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
//                        batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
//                        isEditing = false;
//                        totListener.updateTotal();
//                    }
//                } else {
//                    holder.etLiQty.setText(String.valueOf(0));
//                }
//
//            }
//        });

        holder.rlLiMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {
                    holder.rlLiMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etLiQty.clearFocus();
                    if (!holder.etLiQty.getText().toString().equals("") || !holder.etLiQty.getText().toString().equals(".")) {
                        if(weighingItem.equals("Y")){
                            if (!holder.etLiQty.getText().toString().equals("") || !holder.etLiQty.getText().toString().equals(".")) {
                                Double val = safeParseDouble(holder.etLiQty.getText().toString());
                                Double sysqty = safeParseDouble(model.getSysQty());
                                if (val > 0.0) {
                                    if (val <= sysqty) {
                                        val = val - 1;
                                        if(val <= 0)
                                        {
                                            holder.etLiQty.setText(String.valueOf(Double.parseDouble(String.valueOf(0))));
                                            holder.etAdjQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(String.valueOf(sysqty))));

                                        }else {
                                            holder.etLiQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(String.valueOf(val))));
                                            double Value = sysqty - val;
//                                        holder.etAdjQty.setText(String.valueOf(Value));
                                            holder.etAdjQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(String.valueOf(Value))));

                                        }

                                        batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                        batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                                        isEditing = false;
                                        totListener.updateTotalDecimal();
                                    } else {
                                        batch_list.get(position).setLiQty("0.000");
                                        holder.etLiQty.setText("");
                                        holder.etAdjQty.setText(model.getSysQty());
                                        batch_list.get(position).setAdjQty(model.getSysQty());
                                        totListener.updateTotalDecimal();
                                    }
                                }
                            }
                        }else{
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
            }
        });


        holder.etLiQty.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.etLiQty.getText().clear();
                holder.etLiQty.setText("");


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
        holder.etAdjQty.setSelection(holder.etAdjQty.getText().length());
        holder.etLiQty.setSelection(holder.etLiQty.getText().length());
//


        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
        }



    }
    @Override
    public int getItemCount() {
        return batch_list.size();
    }

    public boolean isNumberValid(String number) {
        if (number == null || number.trim().isEmpty()) {
            return false;
        }

        if (weighingItem.equals("Y")) {
            return number.matches("^-?(\\d+\\.?\\d*|\\.\\d+)$");
        } else {
            return number.matches("^-?\\d+$");
        }
//        return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$");
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }
    private double safeParseDouble(String val) {
        if (val == null || val.isEmpty() || val.trim().equals(".") || val.trim().equals("-") || val.trim().equals("-.")) {
            return 0.0;
        }
        try {
            return Double.parseDouble(val.trim().replace(",", ""));
        } catch (NumberFormatException e) {
            return 0.0;
        }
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

    public void updateList(ArrayList<BatchArrayList> list) {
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
        EditText etPieceQty,etLiQty;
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
//            try {

            if (isEditing) {

                strText = editable.toString().trim();

                if (tvFlag.equals("case")) {
                    batch_list.get(position).setAdjQty(strText);
                    if (batch_list.get(position).getAdjQty().equals("")) {
                        batch_list.get(position).setAdjQty("0");
                        batch_list.get(position).setLiQty(batch_list.get(position).getSysQty());
                    } else {
                        if(weighingItem.equals("Y")){
                            if (Double.parseDouble(batch_list.get(position).getAdjQty()) != 0) {
                                if (Double.parseDouble(batch_list.get(position).getSysQty()) < Double.parseDouble(batch_list.get(position).getAdjQty())) {
                                    batch_list.get(position).setAdjQty("0");
                                    //tvAdjQty.setText(batch_list.get(position).getAdjQty());
                                    //etPieceQty.setText("0");
                                    batch_list.get(position).setAdjQty("0");
                                    batch_list.get(position).setLiQty("0");
                                    etLiQty.setText(batch_list.get(position).getSysQty());
                                    totListener.updateTotalDecimal();
                                } else if (Double.parseDouble(batch_list.get(position).getSysQty()) == Double.parseDouble(batch_list.get(position).getAdjQty())) {
                                    batch_list.get(position).setLiQty("0");
                                    etLiQty.setText("0");

                                    totListener.updateTotalDecimal();
                                } else if (Double.parseDouble(batch_list.get(position).getSysQty()) >= Double.parseDouble(batch_list.get(position).getAdjQty())) {
                                    double adjVal = Double.parseDouble(batch_list.get(position).getSysQty()) - Double.parseDouble(batch_list.get(position).getAdjQty());
                                    //batch_list.get(position).setLiQty(Integer.toString(adjVal));
                                    batch_list.get(position).setLiQty(String.valueOf(adjVal));
                                    etLiQty.setText(batch_list.get(position).getLiQty());

                                    totListener.updateTotalDecimal();
                                }
                            } else {
                                // etPieceQty.setText(batch_list.get(position).getAdjQty());
                                batch_list.get(position).setAdjQty(batch_list.get(position).getAdjQty());
                                etLiQty.setText(batch_list.get(position).getSysQty());
                                notifyItemChanged(position);
                                totListener.updateTotalDecimal();
                                //tvAdjQty.setText(batch_list.get(position).getHQty());
                            }
                        }else {
                            if (Integer.parseInt(batch_list.get(position).getAdjQty()) != 0) {
                                if (Integer.parseInt(batch_list.get(position).getSysQty()) < Integer.parseInt(batch_list.get(position).getAdjQty())) {
                                    batch_list.get(position).setAdjQty("0");
                                    //tvAdjQty.setText(batch_list.get(position).getAdjQty());
                                    //etPieceQty.setText("0");
                                    batch_list.get(position).setAdjQty("0");
                                    batch_list.get(position).setLiQty("0");
                                    etLiQty.setText(batch_list.get(position).getSysQty());
                                    totListener.updateTotal();
                                } else if (Integer.parseInt(batch_list.get(position).getSysQty()) == Integer.parseInt(batch_list.get(position).getAdjQty())) {
                                    batch_list.get(position).setLiQty("0");
                                    etLiQty.setText("0");

                                    totListener.updateTotal();
                                } else if (Integer.parseInt(batch_list.get(position).getSysQty()) >= Integer.parseInt(batch_list.get(position).getAdjQty())) {
                                    int adjVal = Integer.parseInt(batch_list.get(position).getSysQty()) - Integer.parseInt(batch_list.get(position).getAdjQty());
                                    //batch_list.get(position).setLiQty(Integer.toString(adjVal));
                                    batch_list.get(position).setLiQty(String.valueOf(adjVal));
                                    etLiQty.setText(batch_list.get(position).getLiQty());

                                    totListener.updateTotal();
                                }
                            } else {
                                // etPieceQty.setText(batch_list.get(position).getAdjQty());
                                batch_list.get(position).setAdjQty(batch_list.get(position).getAdjQty());
                                etLiQty.setText(batch_list.get(position).getSysQty());
                                notifyItemChanged(position);
                                totListener.updateTotal();
                                //tvAdjQty.setText(batch_list.get(position).getHQty());
                            }
                        }


                    }

                } else {

                    batch_list.get(position).setLiQty(strText);
                    if (batch_list.get(position).getLiQty().equals("")) {
//                        batch_list.get(position).setLiQty("0");
//
//                        batch_list.get(position).setAdjQty(batch_list.get
//                        (position).getSysQty());
//                        notifyItemChanged(position);
//                        if(weighingItem.equals("Y"))
//                            totListener.updateTotalDecimal();
//                        else
//                            totListener.updateTotal();
                    } else {
                        if (!isNumberValid(strText)) {
//                            etLiQty.setText("0");
//                            batch_list.get(position).setLiQty("0");
//                            notifyItemChanged(position);
//                            if(weighingItem.equals("Y"))
//                                totListener.updateTotalDecimal();
//                            else
//                                totListener.updateTotal();
                        } else {
                            if(weighingItem.equals("Y")){
                                if (Double.parseDouble(batch_list.get(position).getLiQty()) != 0) {
                                    if (Double.parseDouble(batch_list.get(position).getSysQty()) < Double.parseDouble(batch_list.get(position).getLiQty())) {
                                        batch_list.get(position).setLiQty("0");
                                        //tvAdjQty.setText(batch_list.get(position).getAdjQty());
                                        //etPieceQty.setText(batch_list.get(position).getSysQty());
                                        batch_list.get(position).setAdjQty(batch_list.get(position).getSysQty());

                                        etLiQty.setText(batch_list.get(position).getSysQty());
                                        notifyItemChanged(position);
                                        totListener.updateTotalDecimal();
                                    } else if (Double.parseDouble(batch_list.get(position).getSysQty()) == Double.parseDouble(batch_list.get(position).getLiQty())) {
                                        batch_list.get(position).setAdjQty("0");
                                        etLiQty.setText("0");
                                        notifyItemChanged(position);
                                        totListener.updateTotalDecimal();
                                    } else if (Double.parseDouble(batch_list.get(position).getSysQty()) >= Double.parseDouble(batch_list.get(position).getLiQty())) {
                                        double adjVal = Double.parseDouble(batch_list.get(position).getSysQty()) - Double.parseDouble(batch_list.get(position).getLiQty());
                                        batch_list.get(position).setAdjQty(String.valueOf(adjVal));
                                        etLiQty.setText(batch_list.get(position).getAdjQty());
                                        notifyItemChanged(position);
                                        totListener.updateTotalDecimal();
                                    }
                                } else {
                                    // etPieceQty.setText(batch_list.get(position).getSysQty());
                                    batch_list.get(position).setAdjQty(batch_list.get(position).getSysQty());
                                    etLiQty.setText(batch_list.get(position).getLiQty());
                                    notifyItemChanged(position);
                                    totListener.updateTotalDecimal();
                                    //tvAdjQty.setText(batch_list.get(position).getHQty());
                                }
                            }else {
                                if (Integer.parseInt(batch_list.get(position).getLiQty()) != 0) {
                                    if (Integer.parseInt(batch_list.get(position).getSysQty()) < Integer.parseInt(batch_list.get(position).getLiQty())) {
                                        batch_list.get(position).setLiQty("0");
                                        //tvAdjQty.setText(batch_list.get(position).getAdjQty());
                                        //etPieceQty.setText(batch_list.get(position).getSysQty());
                                        batch_list.get(position).setAdjQty(batch_list.get(position).getSysQty());

                                        etLiQty.setText(batch_list.get(position).getSysQty());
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
                                    batch_list.get(position).setAdjQty(batch_list.get(position).getSysQty());
                                    etLiQty.setText(batch_list.get(position).getLiQty());
                                    notifyItemChanged(position);
                                    totListener.updateTotal();
                                    //tvAdjQty.setText(batch_list.get(position).getHQty());
                                }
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
