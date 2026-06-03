package com.product.sfa.inventory.loadin.batch;

import android.content.Context;
import android.os.Build;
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
import com.product.sfa.inventory.loadin.loadindetails.DecimalDigitsInputFilter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class LoadInBatchAdapter extends RecyclerView.Adapter<LoadInBatchAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{


    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String weighingItem;
    String status="",VanToVanFlag;
    String reqQty,totalQtyD,totalQty;
    String reasonId;


    public LoadInBatchAdapter(Context cContext, ArrayList<BatchArrayList> batch_list,String weighingItem,String status,String VanToVanFlag,String reasonId) {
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
//        if (weighingItem.equals("Y")){ // Allow decimals
//            holder.etLiQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
//            holder.etLiQty.setFilters(new InputFilter[]{(InputFilter) new com.product.sfa.inventory.loadtransfer.DecimalDigitsInputFilter(true)});
//        } else {
//            // Only integers
//            holder.etLiQty.setInputType(InputType.TYPE_CLASS_NUMBER);
//            holder.etLiQty.setFilters(new InputFilter[]{(InputFilter) new com.product.sfa.inventory.loadtransfer.DecimalDigitsInputFilter(false)});
//            }

            // Parse decimal count safely
            int decimalCount = 2; // Default
            try {
                decimalCount = Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount());
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
            if (weighingItem.equals("Y")){ // Allow decimals
                holder.etLiQty.setInputType(
                        InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL
                );
                holder.etLiQty.setFilters(new InputFilter[]{
                        new DecimalDigitsInputFilter(true, decimalCount)
                });
            } else {
                // Only integers
                holder.etLiQty.setInputType(
                        InputType.TYPE_CLASS_NUMBER
                );
                holder.etLiQty.setFilters(new InputFilter[]{
                        new InputFilter.LengthFilter(10),
                        new DecimalDigitsInputFilter(false, 0)
                });
            }



            holder.tvBatchDate.setText(model.getBatch_Code());
        holder.tvBatchCode.setText(model.getBatch_Date());
        holder.tvUom.setText(model.getBatch_Uom());
        if (weighingItem.equals("Y")){
            holder.tvUomQty.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getSysQty()))));
        }
        else
        holder.tvUomQty.setText(model.getSysQty());
        String editStatus= LoginSharedPref.getIsloadinedit();

        if (status.equals("LD") || status.equals("ND") || VanToVanFlag.equals("TI") || editStatus.equals("N")) {
            holder.rlLiPlus.setEnabled(false);
            holder.rlLiPlus.setAlpha(0.5f);
            holder.rlLiMinus.setAlpha(0.5f);
            holder.rlLiMinus.setEnabled(false);
            holder.ivMinus.setEnabled(false);
            holder.ivPlus.setEnabled(false);
            holder.etLiQty.setEnabled(false);
        }
        else {

            if (Integer.parseInt(reasonId) > 0) {
                holder.rlLiPlus.setEnabled(false);
                holder.rlLiPlus.setAlpha(0.5f);
                holder.rlLiMinus.setAlpha(0.5f);
                holder.rlLiMinus.setEnabled(false);
                holder.ivMinus.setEnabled(false);
                holder.ivPlus.setEnabled(false);
                holder.etLiQty.setEnabled(false);
                if (weighingItem.equals("Y")) {
                    holder.etLiQty.setHint("0.000");
                    int pos = holder.etLiQty.getText().length();
                    holder.etLiQty.setSelection(pos);
                    batch_list.get(position).setAdjQty("0");
                    batch_list.get(position).setLiQty("0");
                    totListener.updateTotalDecimal();
                    holder.etLiQty.setEnabled(false);
                    holder.etLiQty.setAlpha(0.5f);
                    holder.etAdjQty.setEnabled(false);
                    holder.etAdjQty.setAlpha(0.5f);
                } else {
                    holder.etLiQty.setHint("0");
                    int pos = holder.etLiQty.getText().length();
                    holder.etLiQty.setSelection(pos);
                    batch_list.get(position).setAdjQty("0");
                    batch_list.get(position).setLiQty("0");
                    totListener.updateTotal();
                    holder.etLiQty.setEnabled(false);
                    holder.etLiQty.setAlpha(0.5f);
                    holder.etAdjQty.setEnabled(false);
                    holder.etAdjQty.setAlpha(0.5f);
                }
            } else {
                holder.rlLiMinus.setEnabled(true);
                holder.rlLiMinus.setAlpha(1.0f);
                holder.rlLiPlus.setEnabled(true);
                holder.rlLiPlus.setAlpha(1.0f);
                holder.etLiQty.setEnabled(true);
                holder.etAdjQty.setEnabled(true);
                holder.ivMinus.setEnabled(true);
                holder.ivPlus.setEnabled(true);
            }
        }

//        if (weighingItem.equals("Y")) {
//            if (model.getAdjQty().equals("0.000")) {
//                holder.etAdjQty.setText("");
//            } else {
//                holder.etAdjQty.setText(model.getAdjQty());
//            }
//            if (model.getLiQty().equals("0.000")) {
//                holder.etLiQty.setHint("0");
//            } else {
//                holder.etLiQty.setText(model.getLiQty());
//            }
//        } else {
//            if (model.getAdjQty().equals("0")) {
//                holder.etAdjQty.setText("");
//            } else {
//                holder.etAdjQty.setText(model.getAdjQty());
//            }
//            if (model.getLiQty().equals("0")) {
//                holder.etLiQty.setHint("0");
//            } else {
//                holder.etLiQty.setText(model.getLiQty());
//            }
//        }
            // FIXED LOGIC START
            if (weighingItem.equals("Y")) {
                if (model.getAdjQty().equals("0.000")) {
                    holder.etAdjQty.setText("");
                } else {
                    holder.etAdjQty.setText(model.getAdjQty());
                }

                // Parse and format LiQty correctly before setting text to pass the filter
                double liQtyVal = 0.0;
                try {
                    liQtyVal = Double.parseDouble(model.getLiQty());
                } catch (NumberFormatException e) {
                    liQtyVal = 0.0;
                }
                if (liQtyVal == 0) {
                    holder.etLiQty.setText("");
                    holder.etLiQty.setHint("0");
                } else {
                    // Formatting ensures the string matches the allowed decimal count (e.g. 2 decimal places)
                    // so the InputFilter accepts it.
                    String formattedLiQty = String.format(Locale.US, "%." + decimalCount + "f", liQtyVal);
                    holder.etLiQty.setText(formattedLiQty);
                }
            } else {
                // Existing integer logic
                if (model.getAdjQty().equals("0")) {
                    holder.etAdjQty.setText("");
                } else {
                    holder.etAdjQty.setText(model.getAdjQty());
                }
                if (model.getLiQty().equals("0")) {
                    holder.etLiQty.setHint("0");
                } else {
                    holder.etLiQty.setText(model.getLiQty());
                }
            }

        holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etLiQty.clearFocus();
                    if (weighingItem.equals("Y")) {
                        String currentText = holder.etLiQty.getText().toString();

                        if (currentText.equals(".")) currentText = "0";

                        if (currentText.length() > 0) {
//                        if (holder.etLiQty.getText().length() > 0) {
                            if (Double.parseDouble(model.getSysQty()) > Double.parseDouble(currentText)) {
                                double val = 0;
                                if (holder.etLiQty.getText().toString().equals(""))
                                    val = 0;
                                else
                                    val = Double.parseDouble(currentText);
                                val = val + 1;
                                if (Double.parseDouble(model.getSysQty()) >= val) {
                                    //   holder.etLiQty.setText(String.valueOf(val));
                                    holder.etLiQty.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", val)));

                                    double Value = Double.parseDouble(model.getSysQty()) - val;
                                    // holder.etAdjQty.setText(String.valueOf(Value));
                                    holder.etAdjQty.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Value)));
                                } else {
                                    val = Double.parseDouble(model.getSysQty());
                                    holder.etLiQty.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", val)));

                                    double Value = Double.parseDouble(model.getSysQty()) - val;
                                    // holder.etAdjQty.setText(String.valueOf(Value));
                                    holder.etAdjQty.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Value)));

                                }
                                batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                                isEditing = false;
                                totListener.updateTotalDecimal();
                            }
                        } else {
//                            holder.etLiQty.setText("1");
                            holder.etLiQty.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", 1.0)));
                            batch_list.get(position).setLiQty((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", 1.0)));

                        }
                    } else {
                        if (holder.etLiQty.getText().length() > 0) {
                            if (Integer.parseInt(model.getSysQty()) > Integer.parseInt(holder.etLiQty.getText().toString())) {
                                int val = 0;
                                if (holder.etLiQty.getText().toString().equals(""))
                                    val = 0;
                                else
                                    val = Integer.parseInt(holder.etLiQty.getText().toString());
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
                            holder.etLiQty.setText("1");
                            batch_list.get(position).setLiQty("1");

                        }
                    }
                }   catch (Exception ex) {
                        ex.printStackTrace();
                        StackTraceElement element = ex.getStackTrace()[0];
                        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                        String fullMessage = String.valueOf(ex) + "\n" + location;
                        showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage,cContext.getResources().getString(R.string.ok), "", "", "");
                    }
            }
        });

        holder.rlLiMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {
                    try {
                        holder.rlLiMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        holder.etLiQty.clearFocus();
//                        if (!holder.etLiQty.getText().toString().equals("")) {
                        String currentText = holder.etLiQty.getText().toString();

                        if (currentText.equals(".")) currentText = "0";
                        if (!currentText.equals("")) {
                            if (weighingItem.equals("Y")) {
                                if (Double.parseDouble(currentText) != 0) {
                                    double val = Double.parseDouble(currentText);
                                    val = val - 1;
                                    if (val > 0) {
                                        val = val;
                                    } else {
                                        val = 0;
                                    }
                                    holder.etLiQty.setText(String.valueOf(val));
                                    holder.etLiQty.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", val)));

                                    double Value = Double.parseDouble(model.getSysQty()) - val;
                                    holder.etAdjQty.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Value)));

                                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                    batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                                    isEditing = false;
                                    totListener.updateTotalDecimal();
                                }
                            } else {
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

                    }catch (Exception ex) {
                            ex.printStackTrace();
                            StackTraceElement element = ex.getStackTrace()[0];
                            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                            String fullMessage = String.valueOf(ex) + "\n" + location;
                            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage,cContext.getResources().getString(R.string.ok), "", "", "");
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
        holder.etAdjQty.setSelection(holder.etAdjQty.getText().length());
        holder.etLiQty.setSelection(holder.etLiQty.getText().length());
//
    } catch (Exception e) {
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
                    if (weighingItem.equals("Y")) {
                        if (batch_list.get(position).getAdjQty().equals("")) {
                            batch_list.get(position).setAdjQty("0");
                            batch_list.get(position).setAdjQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",0.0)));

                            batch_list.get(position).setLiQty(batch_list.get(position).getSysQty());
                        }
                        else {
                            if (Double.parseDouble(batch_list.get(position).getAdjQty()) != 0) {
                                if (Double.parseDouble(batch_list.get(position).getSysQty()) < Double.parseDouble(batch_list.get(position).getAdjQty())) {
                                    batch_list.get(position).setAdjQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",0.0)));
                                    batch_list.get(position).setLiQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",0.0)));
                                    etLiQty.setText(batch_list.get(position).getSysQty());
                                    totListener.updateTotalDecimal();
                                } else if (Double.parseDouble(batch_list.get(position).getSysQty()) == Double.parseDouble(batch_list.get(position).getAdjQty())) {
                                    batch_list.get(position).setLiQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",0.0)));
                                    etLiQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",0.0));

                                    totListener.updateTotalDecimal();
                                } else if (Double.parseDouble(batch_list.get(position).getSysQty()) >= Double.parseDouble(batch_list.get(position).getAdjQty())) {
                                    double adjVal = Double.parseDouble(batch_list.get(position).getSysQty()) - Double.parseDouble(batch_list.get(position).getAdjQty());
                                    //batch_list.get(position).setLiQty(Integer.toString(adjVal));
                                    batch_list.get(position).setLiQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",adjVal)));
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


                        }
                    }
                    else {
                        if (batch_list.get(position).getAdjQty().equals("")) {
                            batch_list.get(position).setAdjQty("0");
                            batch_list.get(position).setLiQty(batch_list.get(position).getSysQty());
                        }
                        else {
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

                }
                else {

//                    batch_list.get(position).setLiQty(strText);
//                    if (batch_list.get(position).getLiQty().equals("")) {
//                        batch_list.get(position).setLiQty("0");
//
//                        batch_list.get(position).setAdjQty(batch_list.get(position).getSysQty());
//                        etLiQty.setText(batch_list.get(position).getSysQty());
////                            notifyItemChanged(position);
////                            totListener.updateTotal();
//                    } else {
//                        if (weighingItem.equals("Y")) {
//                            if (!strText.equals(".")){
//                            if (Double.parseDouble(batch_list.get(position).getLiQty()) != 0) {
//                                if (Double.parseDouble(batch_list.get(position).getSysQty()) < Double.parseDouble(strText)) {
//                                    batch_list.get(position).setLiQty("0");
//                                    //tvAdjQty.setText(batch_list.get(position).getAdjQty());
//                                    //etPieceQty.setText(batch_list.get(position).getSysQty());
//                                    batch_list.get(position).setLiQty(batch_list.get(position).getSysQty());
//                                    batch_list.get(position).setAdjQty("0");
//
//                                    etPieceQty.setText(batch_list.get(position).getSysQty());
//                                    etLiQty.setText("0");
//
//                                    notifyItemChanged(position);
//                                    totListener.updateTotalDecimal();
//                                } else if (Double.parseDouble(batch_list.get(position).getSysQty()) == Double.parseDouble(batch_list.get(position).getLiQty())) {
//                                    batch_list.get(position).setAdjQty("0");
//                                    etLiQty.setText("0");
//                                    notifyItemChanged(position);
//                                    totListener.updateTotalDecimal();
//                                } else if (Double.parseDouble(batch_list.get(position).getSysQty()) >= Double.parseDouble(batch_list.get(position).getLiQty())) {
//                                    double adjVal = Double.parseDouble(batch_list.get(position).getSysQty()) - Double.parseDouble(batch_list.get(position).getLiQty());
//                                    batch_list.get(position).setAdjQty(String.valueOf(adjVal));
//                                    etLiQty.setText(batch_list.get(position).getAdjQty());
//                                    notifyItemChanged(position);
//                                    totListener.updateTotalDecimal();
//                                }
//                            } else
//                                {
//                                // etPieceQty.setText(batch_list.get(position).getSysQty());
//                                batch_list.get(position).setAdjQty(batch_list.get(position).getSysQty());
//                                etLiQty.setText(batch_list.get(position).getLiQty());
//                                notifyItemChanged(position);
//                                totListener.updateTotalDecimal();
//                                //tvAdjQty.setText(batch_list.get(position).getHQty());
//                            }}
                    // Logic for "liQty" (The input field)
                    batch_list.get(position).setLiQty(strText);
                    if (batch_list.get(position).getLiQty().equals("")) {
                        batch_list.get(position).setLiQty("0");
                        batch_list.get(position).setAdjQty(batch_list.get(position).getSysQty());

                        // Update the Adjustment EditText directly instead of notifyItemChanged
                        etLiQty.setText(batch_list.get(position).getSysQty());

                        // notifyItemChanged(position); // <--- REMOVE THIS
                        // totListener.updateTotal(); // <--- REMOVE THIS (handled by specific calls below if needed)
                    } else {
                        if (weighingItem.equals("Y")) {
                            if (!strText.equals(".")) {
                                double currentVal = 0;
                                try {
                                    currentVal = Double.parseDouble(batch_list.get(position).getLiQty());
                                } catch (NumberFormatException e) { currentVal = 0; }

                                if (currentVal != 0) {
                                    double sysQty = Double.parseDouble(batch_list.get(position).getSysQty());

                                    if (sysQty < currentVal) {
                                        // Case: Input exceeds System Quantity
                                        batch_list.get(position).setLiQty(batch_list.get(position).getSysQty());
                                        batch_list.get(position).setAdjQty("0");
                                        // Reset inputs directly
                                        isEditing = false; // Prevent infinite loop
                                        etPieceQty.setText(batch_list.get(position).getSysQty());
                                        etPieceQty.setSelection(etPieceQty.getText().length());
                                        isEditing = true;

                                        etLiQty.setText("0");
                                        // Here we might need notify to clean up redrawing if bold/colors changed,
                                        // but usually direct setText is enough.
                                        // notifyItemChanged(position);
                                        totListener.updateTotalDecimal();

                                    } else {
                                        // Case: valid input (e.g. typing "3")

                                        // Determine adjustment
                                        if (sysQty == currentVal) {
                                            batch_list.get(position).setAdjQty("0");
                                            etLiQty.setText("0");
                                        } else {
                                            double adjVal = sysQty - currentVal;

                                            // Optional: Format adjustment to 2 decimals
                                            String decimalCount = StartEndDayProcessSharedPref.getweighing_decimalcount();
                                            String formattedAdj = String.format(Locale.US, "%." + decimalCount + "f", adjVal);

                                            batch_list.get(position).setAdjQty(formattedAdj);
                                            etLiQty.setText(formattedAdj);
                                        }

                                        // IMPORTANT: DO NOT CALL notifyItemChanged(position) HERE
                                        // Calling it triggers onBindViewHolder -> setText("3.00") which disrupts "3.2..."

                                        totListener.updateTotalDecimal();
                                    }
                                } else {
                                    // Value is 0
                                    batch_list.get(position).setAdjQty(batch_list.get(position).getSysQty());
                                    etLiQty.setText(batch_list.get(position).getSysQty());
                                    totListener.updateTotalDecimal();
                                }
                            }
                        } else {
                            if (!isNumberValid(strText)) {
                                etLiQty.setText("0");
                                batch_list.get(position).setLiQty("0");
                                notifyItemChanged(position);
                                totListener.updateTotal();
                            } else {
                                if (Integer.parseInt(batch_list.get(position).getLiQty()) != 0) {
                                    if (Integer.parseInt(batch_list.get(position).getSysQty()) < Integer.parseInt(strText)) {
                                        batch_list.get(position).setLiQty("0");
                                        //tvAdjQty.setText(batch_list.get(position).getAdjQty());
                                        //etPieceQty.setText(batch_list.get(position).getSysQty());
                                        batch_list.get(position).setLiQty(batch_list.get(position).getSysQty());
                                        batch_list.get(position).setAdjQty("0");

                                        etPieceQty.setText(batch_list.get(position).getSysQty());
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

