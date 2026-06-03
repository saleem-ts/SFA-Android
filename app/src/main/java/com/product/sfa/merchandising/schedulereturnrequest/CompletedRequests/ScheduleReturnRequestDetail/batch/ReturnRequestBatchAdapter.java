package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.batch;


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
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadin.loadindetails.DecimalDigitsInputFilter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ReturnRequestBatchAdapter extends RecyclerView.Adapter<ReturnRequestBatchAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {


    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String weighingItem;
    String isPage,qtyAddedStatus;
    double totalQty;

    public ReturnRequestBatchAdapter(Context cContext, ArrayList<BatchArrayList> batch_list, String weighingItem, String isPage, String qtyAddedStatus, double totalQty) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.weighingItem = weighingItem;
        this.isPage = isPage;
        this.qtyAddedStatus = qtyAddedStatus;
        this.totalQty = totalQty;
        this.totListener =  (BatchTotal) cContext;

    }


    @Override
    public ReturnRequestBatchAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_request_batch_adapter, parent, false);

        return new ReturnRequestBatchAdapter.ViewHolderCustomer(view, new CustomTextWatcher());

    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(ReturnRequestBatchAdapter.@NonNull ViewHolderCustomer holder, int position) {
        try {

            final BatchArrayList model = batch_list.get(position);
            holder.tvBatchDate.setText(model.getBatch_Code());
            holder.tvBatchCode.setText(model.getBatch_Date());
            holder.tvUom.setText(model.getBatch_Uom());
            holder.tvUomQty.setText(model.getSysQty());
            holder.etAdjQty.setText(model.getAdjQty());
            holder.etLiQty.setText(model.getLiQty());
//            if (isPage.equals("Pending") || qtyAddedStatus.equals("N")) {
//                holder.rlAdjMinus.setEnabled(false);
//                holder.rlAdjMinus.setAlpha(0.5f);
//                holder.rlAdjPlus.setEnabled(false);
//                holder.rlAdjPlus.setAlpha(0.5f);
//                holder.rlLiMinus.setEnabled(false);
//                holder.rlLiMinus.setAlpha(0.5f);
//                holder.rlLiPlus.setEnabled(false);
//                holder.rlLiPlus.setAlpha(0.5f);
////            holder.etAdjQty.setEnabled(false);
//                holder.etLiQty.setEnabled(false);
//            } else {
                holder.rlAdjMinus.setEnabled(true);
                holder.rlAdjMinus.setAlpha(1.0f);
                holder.rlAdjPlus.setEnabled(true);
                holder.rlAdjPlus.setAlpha(1.0f);
                holder.rlLiMinus.setEnabled(true);
                holder.rlLiMinus.setAlpha(1.0f);
                holder.rlLiPlus.setEnabled(true);
                holder.rlLiPlus.setAlpha(1.0f);
//            holder.etAdjQty.setEnabled(true);
                holder.etLiQty.setEnabled(true);
//            }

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
//                    holder.etAdjQty.setText("0");
//                } else {
//                    holder.etAdjQty.setText(model.getAdjQty());
//                }
//                if (model.getLiQty().equals("0")) {
//                    holder.etLiQty.setText("0");
//                } else {
//                    holder.etLiQty.setText(model.getLiQty());
//                }
//            }
            if (weighingItem.equals("Y")) {
                holder.etAdjQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                holder.etLiQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                holder.etAdjQty.setFilters(new InputFilter[]{
                        new DecimalDigitsInputFilter(true, Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
                });
                holder.etLiQty.setFilters(new InputFilter[]{
                        new DecimalDigitsInputFilter(true, Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
                });
            } else {
                holder.etAdjQty.setInputType(InputType.TYPE_CLASS_NUMBER);
                holder.etLiQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            }
            holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etLiQty.clearFocus();
                    if(weighingItem.equals("Y")){
                        double totalPickedQty = calculateTotalPicQtyDb();
                        if (holder.etLiQty.getText().length() > 0) {
                            if(totalQty > totalPickedQty) {
                                if ((safeDouble(model.getSysQty()) > safeDouble(holder.etLiQty.getText().toString())) && (totalQty > safeDouble(holder.etLiQty.getText().toString()))) {
                                    double val = safeDouble(holder.etLiQty.getText().toString());
                                    val = val + 1;
                                    holder.etLiQty.setText(String.valueOf(val));
                                    double Value = safeDouble(model.getSysQty()) - val;
                                    holder.etAdjQty.setText(String.valueOf(Value));
                                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                    batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                                    isEditing = false;
                                    totListener.updateTotalDecimal();
                                }
                            }

                        } else {
                            holder.etLiQty.setText(String.valueOf(0));
                        }
                    }else{
                        int totalPickedQty = calculateTotalPicQty();
                        if (holder.etLiQty.getText().length() > 0) {
                            if(totalQty > totalPickedQty) {
                                if ((Integer.parseInt(model.getSysQty()) > Integer.parseInt(holder.etLiQty.getText().toString())) && (totalQty > Integer.parseInt(holder.etLiQty.getText().toString()))) {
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
                            }

                        } else {
                            holder.etLiQty.setText(String.valueOf(0));
                        }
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
                            if(weighingItem.equals("Y")){
                                if (safeDouble(holder.etLiQty.getText().toString()) != 0) {
                                    double val = safeDouble(holder.etLiQty.getText().toString());
                                    val = val - 1;
                                    if(val > 0){
                                        val = val;
                                    }
                                    else {
                                        val = 0;
                                    }
                                    holder.etLiQty.setText(String.valueOf(val));
                                    double Value = safeDouble(model.getSysQty()) - val;
                                    holder.etAdjQty.setText(String.valueOf(Value));

                                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                    batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                                    isEditing = false;
                                    totListener.updateTotalDecimal();
                                }
                            }else{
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
                            holder.textWatcher.updatePosition(position, "case", model.getIndex(), holder.etAdjQty, holder.tvUomQty, holder.etLiQty);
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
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

        public ReturnRequestBatchAdapter.CustomTextWatcher textWatcher;

        public ViewHolderCustomer(@NonNull View itemView, ReturnRequestBatchAdapter.CustomTextWatcher watcher) {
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

    public void updateList(ArrayList<BatchArrayList> list) {
        batch_list = list;
        notifyDataSetChanged();

    }
    public int calculateTotalPicQty() {
        int Total = 0;
        try {
            for (int i = 0; i < batch_list.size(); i++) {

                Total = Total + Integer.parseInt(batch_list.get(i).getLiQty());
            }

        } catch (Exception e) {
        }
        return Total;
    }
    public double calculateTotalPicQtyDb() {
        double totalDb = 0;
        try {
            for (int i = 0; i < batch_list.size(); i++) {
                totalDb = totalDb + safeDouble(batch_list.get(i).getLiQty());
            }

        } catch (Exception e) {
        }
        return totalDb;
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

                    if (strText.equals("")) {
                        batch_list.get(position).setLiQty("0");
                    }
                    if (!isNumberValid(strText)) {
                        resetLiQty();
                        return;
                    }
                    if ("Y".equalsIgnoreCase(weighingItem)) {
                        if (strText.equals(".") || strText.endsWith(".")) {
                            return;
                        }

                        if (!isNumberValid(strText)) {
                            return;
                        }

                        double enteredQty = safeDouble(strText);
                        batch_list.get(position).setLiQty(strText);

                        double totalPickedQty = calculateTotalPicQtyDb();
                        double sysQty = safeDouble(batch_list.get(position).getSysQty());
                        double maxQty = Double.valueOf(totalQty);

                        if (enteredQty > 0 &&
                                maxQty >= totalPickedQty &&
                                enteredQty <= sysQty &&
                                enteredQty <= maxQty) {
                            notifyItemChanged(position);
                            totListener.updateTotalDecimal();
                        } else {
                            resetLiQty();
                        }
                    }
                    else {
                        int enteredQty = Integer.parseInt(strText);
                        int totalPickedQty = calculateTotalPicQty();

                        if (enteredQty > 0 &&
                                totalQty >= totalPickedQty + enteredQty &&
                                enteredQty <= Integer.parseInt(batch_list.get(position).getSysQty()) &&
                                enteredQty <= totalQty) {

                            batch_list.get(position).setLiQty(strText);
                            notifyItemChanged(position);
                            totListener.updateTotal();

                        } else {
                            resetLiQty();
                        }
                    }
                }
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
            }

        }
        private void resetLiQty() {
            try {
                isEditing = false;
                batch_list.get(position).setLiQty("0");
                etLiQty.setText("0");
                etLiQty.setSelection(etLiQty.getText().length());
                isEditing = true;
                notifyItemChanged(position);
                if ("Y".equalsIgnoreCase(weighingItem))
                    totListener.updateTotalDecimal();
                else
                    totListener.updateTotal();
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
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
    private double safeDouble(String s) {
        if (s == null) return 0.0;        // fixes NullPointerException
        s = s.trim();
        if (s.isEmpty() || s.equals(".")) return 0.0;  // fixes NumberFormatException
        try {
            return Double.parseDouble(s);
        } catch (Exception e) {
            return 0.0;
        }
    }
}
