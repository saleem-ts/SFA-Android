package com.product.sfa.customer.customeroperation.salesjob.schedulereturnbatch;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextWatcher;
import android.util.Log;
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
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchTotalInvoice;
import com.product.sfa.inventory.loadin.DecimalDigitsInputFilter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.InvoiceBatchLmdTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchLMDDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempScheduledReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RestrictedReturnBatchDataTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ApprovalReturnBatchAdapter extends RecyclerView.Adapter<ApprovalReturnBatchAdapter.ViewHolderCustomer> implements  CustomAlertDialogOld.OnAlertButtonClickListeners{


    private Context cContext;
    private ArrayList<BatchArrayList> product_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String weighingItem;
    String invoiceId,isPage,reqHQty,reqLQty,transType;
    String totalReqQty;

    public ApprovalReturnBatchAdapter(Context cContext, ArrayList<BatchArrayList> product_list,String weighingItem,String invoiceId,String isPage,String reqHQty,String reqLQty,String totalReqQty,String transType) {
        this.cContext = cContext;
        this.product_list = product_list;
        this.weighingItem = weighingItem;
        this.invoiceId = invoiceId;
        this.isPage = isPage;
        this.reqHQty = reqHQty;
        this.reqLQty = reqLQty;
        this.totalReqQty = totalReqQty;
        this.transType = transType;
        this.totListener =  (BatchTotal) cContext;
        ReturnBatchDataTableAdapter.init(cContext);
        TempScheduledReturnBatchTableAdapter.init(cContext);

    }

    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_approval_batch_adapter, parent, false);

        return new ViewHolderCustomer(view,new CustomTextWatcher());

    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {

        final BatchArrayList model = product_list.get(position);
        try {
            holder.tvBatchCode.setText(model.getBatch_Code());
            holder.tvBatchDate.setText(model.getBatch_Date());
            //holder.tvItemName.setText(model.getProduct_name_arabic());
//        if(!(invoiceId.equals("") || invoiceId.equals("0"))){
//            holder.tvBatchDate.setText(model.getBatch_Date());
//            holder.tvBatchDate.setVisibility(View.VISIBLE);
//        }
//        else {
//            holder.tvBatchDate.setText(model.getBatch_Date());
//            holder.tvBatchDate.setVisibility(View.GONE);
//        }

//        if(weighingItem.equals("Y")){
//            holder.etLiQty.setText(String.format("%.3f",Double.parseDouble(model.getBatchQty())));
//        }
//        else {
            holder.etLiQty.setText(model.getBatchQty());
//        }
            if (!(invoiceId.equals("") || invoiceId.equals("0"))) {
                holder.tvDelQty.setVisibility(View.VISIBLE);
                holder.tvDelQty.setText(model.getDelQty());
                holder.ivCancel.setVisibility(View.INVISIBLE);
            } else {
                holder.tvDelQty.setVisibility(View.GONE);
                holder.ivCancel.setVisibility(View.VISIBLE);
            }
            if (isPage.equals("pending")) {
                holder.rlLiMinus.setEnabled(false);
                holder.rlLiMinus.setAlpha(0.5f);
                holder.rlLiPlus.setEnabled(false);
                holder.rlLiPlus.setAlpha(0.5f);
//            holder.etAdjQty.setEnabled(false);
                holder.etLiQty.setEnabled(false);
            } else {
                holder.rlLiMinus.setEnabled(true);
                holder.rlLiMinus.setAlpha(1.0f);
                holder.rlLiPlus.setEnabled(true);
                holder.rlLiPlus.setAlpha(1.0f);
//            holder.etAdjQty.setEnabled(true);
                holder.etLiQty.setEnabled(true);
            }

            holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etLiQty.clearFocus();
//                if (holder.etLiQty.getText().length() > 0){
//                        int totalReqHqty = Integer.parseInt(reqHQty) * Integer.parseInt(model.getBatchUomUpc());
//                        if(!(invoiceId.equals("") || invoiceId.equals("0"))){
//                            int totalPickedQty = calculateTotalPicQty();
//                            if(totalReqHqty >= totalPickedQty+ Integer.parseInt(model.getBatchUomUpc())){
//                                int val = Integer.parseInt(holder.etLiQty.getText().toString());
//                                val = val + Integer.parseInt(model.getBatchUomUpc());
//                                holder.etLiQty.setText(String.valueOf(val));
//                                model.setBatchQty(String.valueOf(val));
//                                //int Value = Integer.parseInt(model.getBatch_UomVal()) - val;
//                                //holder.et.setText(String.valueOf(val));
//                                isEditing = false;
//                                totListener.updateTotal();
//                            }
//                            else {
//                                int balance = totalReqHqty - totalPickedQty;
//                                int val = Integer.parseInt(holder.etLiQty.getText().toString());
//                                val = val + balance;
//                                model.setBatchQty(String.valueOf(val));
//                                isEditing = false;
//                                totListener.updateTotal();
//                                notifyItemChanged(position);
//
////                                   }
//                            }
//                        }
//                        else {
//                            int val = Integer.parseInt(holder.etLiQty.getText().toString());
//                            val = val + Integer.parseInt(model.getBatchUomUpc());
//                            holder.etLiQty.setText(String.valueOf(val));
//                            model.setBatchQty(String.valueOf(val));
//                            ReturnBatchDataTableAdapter.update_bacth_qty(String.format("%.3f", val),model.getItemId(),model.getBatch_Code(), "B");
//                            //int Value = Integer.parseInt(model.getBatch_UomVal()) - val;
//                            //holder.et.setText(String.valueOf(val));
//                            isEditing = false;
//                            totListener.updateTotal();
//                        }
//
//                }else{
//                    holder.etLiQty.setText(String.valueOf(0));
//                }


                    if (holder.etLiQty.getText().length() > 0) {

                        if (weighingItem.equals("Y")) {

                            if (!(invoiceId.equals("") || invoiceId.equals("0"))) {
                                if (Double.parseDouble(model.getDelQty()) > Double.parseDouble(holder.etLiQty.getText().toString())) {

                                    double val = Double.parseDouble(holder.etLiQty.getText().toString());
                                    val = val + 1;
                                    holder.etLiQty.setText(String.valueOf(val));
                                    isEditing = false;
                                    product_list.get(position).setBatchQty(String.valueOf(val));
                                    totListener.updateTotalDecimal();
                                }
                            } else {
                                double val = Double.parseDouble(holder.etLiQty.getText().toString());
                                val = val + 1;
                                holder.etLiQty.setText(String.valueOf(val));
                                model.setBatchQty(String.valueOf(val));
                                TempScheduledReturnBatchTableAdapter.update_bacth_qty(String.valueOf(val), model.getItemId(), model.getBatch_Code(), "Y", transType);
                                isEditing = false;
                                totListener.updateTotalDecimal();
                            }
                        }
                        ///
                        else {
                            if (!(invoiceId.equals("") || invoiceId.equals("0"))) {
                                if (Integer.parseInt(model.getDelQty()) > Integer.parseInt(holder.etLiQty.getText().toString())) {

                                    int val = Integer.parseInt(holder.etLiQty.getText().toString());
                                    val = val + 1;
                                    holder.etLiQty.setText(String.valueOf(val));
                                    isEditing = false;
                                    product_list.get(position).setBatchQty(String.valueOf(val));
                                    totListener.updateTotal();
                                }
                            } else {
                                int val = Integer.parseInt(holder.etLiQty.getText().toString());
                                val = val + 1;
                                holder.etLiQty.setText(String.valueOf(val));
                                model.setBatchQty(String.valueOf(val));
                                TempScheduledReturnBatchTableAdapter.update_bacth_qty(String.valueOf(val), model.getItemId(), model.getBatch_Code(), "Y", transType);
                                isEditing = false;
                                totListener.updateTotal();
                            }
                        }

                    } else {
                        holder.etLiQty.setText(String.valueOf(0));
                        product_list.get(position).setBatchQty("0");
                    }


                }
            });
            holder.rlLiMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        holder.rlLiMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        holder.etLiQty.clearFocus();
//                    if(weighingItem.equals("Y")) {
//                        if(!holder.etLiQty.getText().toString().equals("")) {
//                            Double val = Double.parseDouble(holder.etLiQty.getText().toString());
//                            if (val > 0.0) {
//                                if (val >= Double.parseDouble(model.getBatchUomUpc())) {
//                                    val = val - Double.parseDouble(model.getBatchUomUpc());
//                                    holder.etLiQty.setText(String.format("%.3f", val));
//                                    model.setBatchQty(String.format("%.3f", val));
//
//                                    isEditing = false;
//                                    totListener.updateTotalDecimal();
//                                } else {
//                                    product_list.get(position).setBatchQty("0.000");
//                                    holder.etLiQty.setText("");
//                                    totListener.updateTotalDecimal();
//                                }
//                            }
//                            if((invoiceId.equals("") || invoiceId.equals("0"))) {
//                                ReturnBatchDataTableAdapter.update_bacth_qty(String.format("%.3f", Double.parseDouble(holder.etLiQty.getText().toString())), model.getItemId(), model.getBatch_Code(), "B");
//                            }
//                        }
//
//
//                    }
//                    else {

                        if (!holder.etLiQty.getText().toString().equals("")) {

                            if (!holder.etLiQty.getText().toString().equals("")) {
                                if (weighingItem.equals("Y")) {

                                    if (Double.parseDouble(holder.etLiQty.getText().toString()) != 0) {
                                        double val = Double.parseDouble(holder.etLiQty.getText().toString());
                                        val = val - 1;
                                        holder.etLiQty.setText(String.valueOf(val));
                                        isEditing = false;
                                        product_list.get(position).setBatchQty(String.valueOf(val));
                                        notifyItemChanged(position);
                                        totListener.updateTotalDecimal();
                                    }
                                }///
                                else {
                                    if (Integer.parseInt(holder.etLiQty.getText().toString()) != 0) {
                                        int val = Integer.parseInt(holder.etLiQty.getText().toString());
                                        val = val - 1;
                                        holder.etLiQty.setText(String.valueOf(val));
                                        isEditing = false;
                                        product_list.get(position).setBatchQty(String.valueOf(val));
                                        notifyItemChanged(position);
                                        totListener.updateTotal();
                                    }
                                }
                            }
                            if ((invoiceId.equals("") || invoiceId.equals("0"))) {
                                TempScheduledReturnBatchTableAdapter.update_bacth_qty(holder.etLiQty.getText().toString(), model.getItemId(), model.getBatch_Code(), "Y", transType);
                            }
                        }


                    }
                }
            });
            holder.etLiQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {
                        //if(Integer.parseInt(holder.etHUom.getText().toString().trim()) < Integer.parseInt(model.getHQty()))
                        {
                            holder.textWatcher.updatePosition(position, "case", model.getIndex(), holder.etLiQty);
                            holder.etLiQty.addTextChangedListener(holder.textWatcher);
                            isEditing = true;
                        }
                    } else {
                        holder.etLiQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                        String text = holder.etLiQty.getText().toString().trim();
                        if (text.isEmpty()) {
                            if (weighingItem.equals("Y")) {
                                holder.etLiQty.setText("0");
                                product_list.get(position).setBatchQty("0");
                                notifyItemChanged(position);
                                totListener.updateTotalDecimal();
                            } else {
                                holder.etLiQty.setText("0");
                                product_list.get(position).setBatchQty("0");
                                notifyItemChanged(position);
                                totListener.updateTotal();
                            }
                        }
                    }
                }
            });
            holder.ivCancel.setOnClickListener(v -> {
                if (!(isPage.equals("pending"))) {

                    TempScheduledReturnBatchTableAdapter.deleteBatch(model.getItemId(), model.getBatch_Code(), model.getRequestNumber());
                    product_list.remove(position);
                    notifyItemRemoved(position);
                    notifyItemRangeChanged(position, product_list.size());
                }

                //listener.cancel(position,holder.tvprntrnid.getText().toString(),1);
            });
            boolean isWeighing = "Y".equalsIgnoreCase(weighingItem);
            int decimalCount = 0;
            try {
                decimalCount = Integer.parseInt(
                        StartEndDayProcessSharedPref.getweighing_decimalcount()
                );
            } catch (Exception ignored) {
            }
            if (weighingItem.equals("Y")) {
//            holder.etLiQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
//            holder.etLiQty.setFilters(new InputFilter[]{ new DecimalDigitsInputFilter(InputType.TYPE_CLASS_NUMBER, decimalCount) });
            } else {
                holder.etLiQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }
    public boolean isNumberValid(String number) {
        if(weighingItem.equals("Y")) {
            return number.matches("^(?:-?\\d+(?:\\.\\d*)?)$");
        }
        else{
            return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$");

        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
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
    public int getItemCount() {
        return product_list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvBatchCode,tvDelQty;

        TextView tvBatchDate;
        TextView tvUom;
        TextView tvUomQty;
        ImageView ivCancel;
        EditText etAdjQty,etLiQty;
        // RelativeLayout rlCustomerItems;
        RelativeLayout rlAdjPlus,rlLiPlus,rlAdjMinus,rlLiMinus;
        public ApprovalReturnBatchAdapter.CustomTextWatcher textWatcher;


        public ViewHolderCustomer(@NonNull View itemView,ApprovalReturnBatchAdapter.CustomTextWatcher watcher) {
            super(itemView);
            //  rlCustomerItems= itemView.findViewById(R.id.rl_customer_profile_adapter);
            tvBatchCode = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            rlLiPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
            rlLiMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
            tvDelQty = itemView.findViewById(R.id.tv_del_qty_batch_adpater);
            ivCancel = itemView.findViewById(R.id.iv_cancel);
            etLiQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
            this.textWatcher = watcher;

        }
    }

    public void updateList(ArrayList<BatchArrayList> list) {
        product_list = list;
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
        private EditText etLiQty;
        int etVal;

        public void updatePosition(int position, String tvFlag, int listPosition,EditText etLiQty ) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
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
                if (!isEditing) return;
                if (weighingItem.equals("Y")) {

                    String text = editable.toString().trim();
                    double val = 0.0;
                    if (!text.isEmpty()) {
                        try {
                            val = Double.parseDouble(text);
                        } catch (NumberFormatException e) {
                            val = 0;
                        }
                    }

                    product_list.get(position).setBatchQty(String.valueOf(val));
//                notifyItemChanged(position);
                    totListener.updateTotalDecimal();

                    if (isEditing) {
                        if (!(invoiceId.equals("") || invoiceId.equals("0"))) {
                            strText = editable.toString().trim();
                            product_list.get(position).setBatchQty(strText.equals("") ? "0" : strText);

                            strText = editable.toString().trim();


                            // Remove leading zeros
                            if (strText.startsWith("0") && strText.length() > 1) {
                                strText = strText.replaceFirst("^0+(?!$)", "");
                                etLiQty.setText(strText);
                                etLiQty.setSelection(strText.length());  // Move cursor to the end
                            }

                            product_list.get(position).setBatchQty(strText);
                            if (strText.equals("")) {
                                product_list.get(position).setBatchQty("0");
                                totListener.updateTotalDecimal();
                            } else {
                                try {
                                    if (Double.parseDouble(strText) > 0) {

                                        double totalPickedQty = calculateTotalPicQtyDb(position);

                                        if (Double.parseDouble(totalReqQty) >= totalPickedQty + Double.parseDouble(strText)) {
                                            if (Double.parseDouble(product_list.get(position).getDelQty()) >= Double.parseDouble(strText)) {
                                                int pos = etLiQty.getText().length();
                                                etLiQty.setSelection(pos);
                                                product_list.get(position).setBatchQty(strText);
                                                totListener.updateTotalDecimal();
                                            } else {
                                                product_list.get(position).setBatchQty(product_list.get(position).getDelQty());
                                                etLiQty.removeTextChangedListener(this);
                                                etLiQty.setText(product_list.get(position).getDelQty());
                                                etLiQty.addTextChangedListener(this);
                                                int pos = etLiQty.getText().length();
                                                etLiQty.setSelection(pos);
                                                totListener.updateTotalDecimal();
                                            }
                                        } else {
                                            double balance = Double.parseDouble(totalReqQty) - totalPickedQty;
                                            if (Double.parseDouble(product_list.get(position).getDelQty()) >= balance) {
                                                product_list.get(position).setBatchQty(String.valueOf(balance));
                                                etLiQty.removeTextChangedListener(this);
                                                etLiQty.setText(String.valueOf(balance));
                                                etLiQty.addTextChangedListener(this);
                                                int pos = etLiQty.getText().length();
                                                etLiQty.setSelection(pos);
                                                totListener.updateTotalDecimal();
                                            } else {
                                                product_list.get(position).setBatchQty(product_list.get(position).getDelQty());
                                                etLiQty.removeTextChangedListener(this);
                                                etLiQty.setText(product_list.get(position).getDelQty());
                                                etLiQty.addTextChangedListener(this);
                                                int pos = etLiQty.getText().length();
                                                etLiQty.setSelection(pos);
                                                totListener.updateTotalDecimal();
                                            }

                                        }
                                    } else {
                                        etLiQty.removeTextChangedListener(this);
                                        etLiQty.setText("0");
                                        etLiQty.addTextChangedListener(this);
                                        int pos = etLiQty.getText().length();
                                        etLiQty.setSelection(pos);
                                        totListener.updateTotalDecimal();
                                    }

                                } catch (Exception e) {

                                }

                            }

                        } else {
                            strText = editable.toString().trim();
                            product_list.get(position).setBatchQty(strText.equals("") ? "0" : strText);
                            if (strText.startsWith("0") && strText.length() > 1) {
                                strText = strText.replaceFirst("^0+(?!$)", "");
                                etLiQty.setText(strText);
                                etLiQty.setSelection(strText.length());  // Move cursor to the end
                            }
                            product_list.get(position).setBatchQty(strText);
                            if (product_list.get(position).getBatchQty().equals("")) {
                                product_list.get(position).setBatchQty("0");
                                TempScheduledReturnBatchTableAdapter.update_bacth_qty("0", product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y", transType);
                            } else {
                                if (!isNumberValid(strText)) {
                                    etLiQty.setText("0");
                                    int pos = etLiQty.getText().length();
                                    etLiQty.setSelection(pos);
                                    product_list.get(position).setBatchQty("0");
                                    TempScheduledReturnBatchTableAdapter.update_bacth_qty("0", product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y", transType);
                                    totListener.updateTotalDecimal();
                                } else {
                                    if (Double.parseDouble(product_list.get(position).getBatchQty()) != 0) {
                                        TempScheduledReturnBatchTableAdapter.update_bacth_qty(String.valueOf(product_list.get(position).getBatchQty()), product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y", transType);
                                        totListener.updateTotalDecimal();
                                    }
                                }
//                        }
                            }

                        }
                    }
                }////
                else {
                    String text = editable.toString().trim();
                    int val = 0;
                    if (!text.isEmpty()) {
                        try {
                            val = Integer.parseInt(text);
                        } catch (NumberFormatException e) {
                            val = 0;
                        }
                    }

                    product_list.get(position).setBatchQty(String.valueOf(val));
//                notifyItemChanged(position);
                    totListener.updateTotal();

                    if (isEditing) {
                        if (!(invoiceId.equals("") || invoiceId.equals("0"))) {
                            strText = editable.toString().trim();
                            product_list.get(position).setBatchQty(strText.equals("") ? "0" : strText);

                            strText = editable.toString().trim();


                            // Remove leading zeros
                            if (strText.startsWith("0") && strText.length() > 1) {
                                strText = strText.replaceFirst("^0+(?!$)", "");
                                etLiQty.setText(strText);
                                etLiQty.setSelection(strText.length());  // Move cursor to the end
                            }

                            product_list.get(position).setBatchQty(strText);
                            if (strText.equals("")) {
                                product_list.get(position).setBatchQty("0");
                                totListener.updateTotal();
                            } else {
                                try {
                                    if (Integer.parseInt(strText) > 0) {

                                        int totalPickedQty = calculateTotalPicQty(position);

                                        if (Integer.parseInt(totalReqQty) >= totalPickedQty + Integer.parseInt(strText)) {
                                            if (Integer.parseInt(product_list.get(position).getDelQty()) >= Integer.parseInt(strText)) {
                                                int pos = etLiQty.getText().length();
                                                etLiQty.setSelection(pos);
                                                product_list.get(position).setBatchQty(strText);
                                                totListener.updateTotal();
                                            } else {
                                                product_list.get(position).setBatchQty(product_list.get(position).getDelQty());
                                                etLiQty.removeTextChangedListener(this);
                                                etLiQty.setText(product_list.get(position).getDelQty());
                                                etLiQty.addTextChangedListener(this);
                                                int pos = etLiQty.getText().length();
                                                etLiQty.setSelection(pos);
                                                totListener.updateTotal();
                                            }
                                        } else {
                                            int balance = Integer.parseInt(totalReqQty) - totalPickedQty;
                                            if (Integer.parseInt(product_list.get(position).getDelQty()) >= balance) {
                                                product_list.get(position).setBatchQty(String.valueOf(balance));
                                                etLiQty.removeTextChangedListener(this);
                                                etLiQty.setText(String.valueOf(balance));
                                                etLiQty.addTextChangedListener(this);
                                                int pos = etLiQty.getText().length();
                                                etLiQty.setSelection(pos);
                                                totListener.updateTotal();
                                            } else {
                                                product_list.get(position).setBatchQty(product_list.get(position).getDelQty());
                                                etLiQty.removeTextChangedListener(this);
                                                etLiQty.setText(product_list.get(position).getDelQty());
                                                etLiQty.addTextChangedListener(this);
                                                int pos = etLiQty.getText().length();
                                                etLiQty.setSelection(pos);
                                                totListener.updateTotal();
                                            }

                                        }
//
                                    } else {
                                        etLiQty.removeTextChangedListener(this);
                                        etLiQty.setText("0");
                                        etLiQty.addTextChangedListener(this);
                                        int pos = etLiQty.getText().length();
                                        etLiQty.setSelection(pos);
                                        totListener.updateTotal();
                                    }

                                } catch (Exception e) {

                                }

                            }

                        } else {
                            strText = editable.toString().trim();
                            product_list.get(position).setBatchQty(strText.equals("") ? "0" : strText);
                            if (strText.startsWith("0") && strText.length() > 1) {
                                strText = strText.replaceFirst("^0+(?!$)", "");
                                etLiQty.setText(strText);
                                etLiQty.setSelection(strText.length());  // Move cursor to the end
                            }
                            product_list.get(position).setBatchQty(strText);
                            if (product_list.get(position).getBatchQty().equals("")) {
                                product_list.get(position).setBatchQty("0");
                                TempScheduledReturnBatchTableAdapter.update_bacth_qty("0", product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y", transType);
                            } else {
//                        else {
                                if (!isNumberValid(strText)) {
                                    etLiQty.setText("0");
                                    int pos = etLiQty.getText().length();
                                    etLiQty.setSelection(pos);
                                    product_list.get(position).setBatchQty("0");
                                    TempScheduledReturnBatchTableAdapter.update_bacth_qty("0", product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y", transType);
                                    totListener.updateTotal();
                                } else {
                                    if (Integer.parseInt(product_list.get(position).getBatchQty()) != 0) {
                                        TempScheduledReturnBatchTableAdapter.update_bacth_qty(String.valueOf(product_list.get(position).getBatchQty()), product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y", transType);
                                        totListener.updateTotal();
                                    }
                                }
//                        }
                            }

                        }
                    }
                }
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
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

    public int calculateTotalPicQty(int pos) {
        int Total = 0;
        try {
            for (int i = 0; i < product_list.size(); i++) {
                if (i != pos) {
                    Total = Total + Integer.parseInt(product_list.get(i).getBatchQty());
                }
            }

        } catch (Exception e) {
        }
        return Total;
    }
    public double calculateTotalPicQtyDb(int pos) {
        double Total = 0.0;
        try {
            for (int i = 0; i < product_list.size(); i++) {
                if (i != pos) {
                    Total = Total + Double.parseDouble(product_list.get(i).getBatchQty());
                }
            }

        } catch (Exception e) {
        }
        return Total;
    }


}
