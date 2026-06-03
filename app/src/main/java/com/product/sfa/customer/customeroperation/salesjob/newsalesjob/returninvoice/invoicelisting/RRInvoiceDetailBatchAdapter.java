package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.invoicelisting;


import android.content.Context;
import android.os.Handler;
import android.text.Editable;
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

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.TemporarySalesBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class RRInvoiceDetailBatchAdapter extends RecyclerView.Adapter<RRInvoiceDetailBatchAdapter.ViewHolderCustomer> implements CustomAlertDialogOld.OnAlertButtonClickListeners {


    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String weighingItem,itemId;
    String isPage,qtyAddedStatus;
    double totalQty;

    public RRInvoiceDetailBatchAdapter(Context cContext, ArrayList<BatchArrayList> batch_list, String weighingItem, String isPage, String qtyAddedStatus, double totalQty, String itemId) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.weighingItem = weighingItem;
        this.isPage = isPage;
        this.itemId = itemId;
        this.qtyAddedStatus = qtyAddedStatus;
        this.totalQty = totalQty;
        this.totListener =  (BatchTotal) cContext;
        TemporarySalesBatchTableAdapter.init(cContext);
        StockBatchTableAdapter.init(cContext);

    }

    @Override
    public RRInvoiceDetailBatchAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.rr_invoice_batch_adapter, parent, false);

        return new RRInvoiceDetailBatchAdapter.ViewHolderCustomer(view, new CustomTextWatcher());

    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(RRInvoiceDetailBatchAdapter.@NonNull ViewHolderCustomer holder, int position) {
        try {

            final BatchArrayList model = batch_list.get(position);

            holder.tvBatchDate.setText(model.getBatch_Code());
            holder.tvBatchCode.setText(model.getBatch_Date());
            holder.tvUom.setText(model.getBatch_Uom());
            holder.tvUomQty.setText(model.getDelQty());
            holder.etLiQty.setText(model.getBatchQty());
            if (weighingItem.equals("Y")) {
                holder.etLiQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);

            } else {
                holder.etLiQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            }

            int batchcount = StockBatchTableAdapter.getBatchCount(itemId, "Y");
//            if(LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)){
//                if (isPage.equals("Pending") ) {
//                    holder.rlAdjMinus.setEnabled(false);
//                    holder.rlAdjMinus.setAlpha(0.5f);
//                    holder.rlAdjPlus.setEnabled(false);
//                    holder.rlAdjPlus.setAlpha(0.5f);
//                    holder.rlLiMinus.setEnabled(false);
//                    holder.rlLiMinus.setAlpha(0.5f);
//                    holder.rlLiPlus.setEnabled(false);
//                    holder.rlLiPlus.setAlpha(0.5f);
//                    holder.etLiQty.setEnabled(false);
//                }
//                else {
//                    holder.rlAdjMinus.setEnabled(true);
//                    holder.rlAdjMinus.setAlpha(1.0f);
//                    holder.rlAdjPlus.setEnabled(true);
//                    holder.rlAdjPlus.setAlpha(1.0f);
//                    holder.rlLiMinus.setEnabled(true);
//                    holder.rlLiMinus.setAlpha(1.0f);
//                    holder.rlLiPlus.setEnabled(true);
//                    holder.rlLiPlus.setAlpha(1.0f);
////            holder.etAdjQty.setEnabled(true);
//                    holder.etLiQty.setEnabled(true);
//                }
//            }else {
//                if(LoginSharedPref.getRotBatchautoallocationedit().equals("N")){
//                    holder.rlLiMinus.setEnabled(false);
//                    holder.rlLiMinus.setAlpha(0.5f);
//                    holder.rlLiPlus.setEnabled(false);
//                    holder.rlLiPlus.setAlpha(0.5f);
//                    holder.etLiQty.setEnabled(false);
//                    holder.etLiQty.setAlpha(0.5f);
//
//                }else {
//                    if (isPage.equals("Pending") ) {
//                        holder.rlAdjMinus.setEnabled(false);
//                        holder.rlAdjMinus.setAlpha(0.5f);
//                        holder.rlAdjPlus.setEnabled(false);
//                        holder.rlAdjPlus.setAlpha(0.5f);
//                        holder.rlLiMinus.setEnabled(false);
//                        holder.rlLiMinus.setAlpha(0.5f);
//                        holder.rlLiPlus.setEnabled(false);
//                        holder.rlLiPlus.setAlpha(0.5f);
////            holder.etAdjQty.setEnabled(false);
//                        holder.etLiQty.setEnabled(false);
//                    }
//                    else {
//                        holder.rlAdjMinus.setEnabled(true);
//                        holder.rlAdjMinus.setAlpha(1.0f);
//                        holder.rlAdjPlus.setEnabled(true);
//                        holder.rlAdjPlus.setAlpha(1.0f);
//                        holder.rlLiMinus.setEnabled(true);
//                        holder.rlLiMinus.setAlpha(1.0f);
//                        holder.rlLiPlus.setEnabled(true);
//                        holder.rlLiPlus.setAlpha(1.0f);
////            holder.etAdjQty.setEnabled(true);
//                        holder.etLiQty.setEnabled(true);
//                    }
//                }
//            }
            holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etLiQty.clearFocus();
                    if (weighingItem.equals("N")) {
                        int totalPickedQty = calculateTotalPicQty();
                        if (holder.etLiQty.getText().length() > 0) {
                            if (totalQty > totalPickedQty) {
                                if ((Integer.parseInt(model.getDelQty()) > Integer.parseInt(holder.etLiQty.getText().toString())) && (totalQty > Integer.parseInt(holder.etLiQty.getText().toString()))) {
                                    int val = Integer.parseInt(holder.etLiQty.getText().toString());
                                    val = val + 1;
                                    holder.etLiQty.setText(String.valueOf(val));
                                    int Value = Integer.parseInt(model.getDelQty()) - val;
                                    holder.etAdjQty.setText(String.valueOf(Value));
                                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                    batch_list.get(position).setBatchQty(holder.etLiQty.getText().toString());
                                    isEditing = false;
                                    totListener.updateTotal();
                                }
                            }

                        } else {
                            holder.etLiQty.setText(String.valueOf(0));
                        }
                    } else {
                        double totalPickedQty = calculateTotalPicQtyD();
                        if (holder.etLiQty.getText().length() > 0) {
                            if (totalQty > totalPickedQty) {
                                if ((safeDouble(model.getDelQty()) > safeDouble(holder.etLiQty.getText().toString())) && (totalQty > safeDouble(holder.etLiQty.getText().toString()))) {
                                    double val = safeDouble(holder.etLiQty.getText().toString());
                                    val = val + 1;
                                    holder.etLiQty.setText(String.valueOf(val));
                                    double Value = safeDouble(model.getDelQty()) - val;
                                    holder.etAdjQty.setText(String.valueOf(Value));
                                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                    batch_list.get(position).setBatchQty(holder.etLiQty.getText().toString());
                                    isEditing = false;
                                    totListener.updateTotalDecimal();
                                }
                            }

                        } else {
                            holder.etLiQty.setText(String.valueOf(0));
                        }
                    }

                }
            });

//            holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View view) {
//                    holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
//                    holder.etLiQty.clearFocus();
//                    int totalPickedQty = calculateTotalPicQty();
//                    if (holder.etLiQty.getText().length() > 0) {
//                        if(totalQty > totalPickedQty) {
//                            if ((Integer.parseInt(model.getDelQty()) > Integer.parseInt(holder.etLiQty.getText().toString())) && (totalQty > Integer.parseInt(holder.etLiQty.getText().toString()))) {
//                                int val = Integer.parseInt(holder.etLiQty.getText().toString());
//                                val = val + 1;
//                                holder.etLiQty.setText(String.valueOf(val));
//                                batch_list.get(position).setDelQty(holder.etLiQty.getText().toString());
////                                isEditing = false;
//                                totListener.updateTotal();
//
//                            }
//                        }
//
//                    } else {
//                        holder.etLiQty.setText(String.valueOf(0));
//                    }
//
//                }
//            });
            holder.rlLiMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        holder.rlLiMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        holder.etLiQty.clearFocus();
                        if (weighingItem.equals("N")) {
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
                                    int Value = Integer.parseInt(model.getDelQty()) - val;
                                    holder.etAdjQty.setText(String.valueOf(Value));

                                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                    batch_list.get(position).setBatchQty(holder.etLiQty.getText().toString());
                                    isEditing = false;
                                    totListener.updateTotal();
                                }
                            }
                        } else {
                            if (!holder.etLiQty.getText().toString().equals("")) {
                                if (safeDouble(holder.etLiQty.getText().toString()) != 0) {
                                    double val = safeDouble(holder.etLiQty.getText().toString());
                                    val = val - 1;
                                    if (val > 0) {
                                        val = val;
                                    } else {
                                        val = 0;
                                    }
                                    holder.etLiQty.setText(String.valueOf(val));
                                    double Value = safeDouble(model.getDelQty()) - val;
                                    holder.etAdjQty.setText(String.valueOf(Value));

                                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                    batch_list.get(position).setBatchQty(holder.etLiQty.getText().toString());
                                    isEditing = false;
                                    totListener.updateTotalDecimal();
                                }
                            }
                        }
                    }
                }
            });
//            holder.rlLiMinus.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View view) {
//                    {
//                        holder.rlLiMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
//                        holder.etLiQty.clearFocus();
//                        if (!holder.etLiQty.getText().toString().equals("")) {
//                            if (Integer.parseInt(holder.etLiQty.getText().toString()) != 0) {
//                                int val = Integer.parseInt(holder.etLiQty.getText().toString());
//                                val = val - 1;
//                                if(val > 0){
//                                    val = val;
//                                }
//                                else {
//                                    val = 0;
//                                }
//                                holder.etLiQty.setText(String.valueOf(val));
//                                batch_list.get(position).setDelQty(holder.etLiQty.getText().toString());
//                                isEditing = false;
//                                totListener.updateTotal();
//
//                            }
//                        }
//
//
//
//                    }
//                }
//            });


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

        return number.matches("^-?\\d*(\\.\\d+)?$");
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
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

        public RRInvoiceDetailBatchAdapter.CustomTextWatcher textWatcher;

        public ViewHolderCustomer(@NonNull View itemView, RRInvoiceDetailBatchAdapter.CustomTextWatcher watcher) {
            super(itemView);
            tvBatchCode = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_code_sales_adapter);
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
    public void upDateTable(String ItemId,String Spec,String BatchDate,String BatchNo,String BatchUom,String LiQty,String SysQty,String AdjQty,String DspSerialId){
        try {
            TemporarySalesBatchTableAdapter.insertAllBatchData(ItemId, Spec, BatchDate, BatchNo, BatchUom, LiQty, SysQty, AdjQty, DspSerialId);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

    }
    public int calculateTotalPicQty() {
        int Total = 0;

        try {
            for (int i = 0; i < batch_list.size(); i++) {

                Total = Total + Integer.parseInt(batch_list.get(i).getBatchQty());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

        return Total;
    }
    public double calculateTotalPicQtyD() {
        double Total = 0;

        try {
            for (int i = 0; i < batch_list.size(); i++) {

                Total = Total + safeDouble(batch_list.get(i).getBatchQty());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

        return Total;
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
                    if(weighingItem.equals("N")){

                    strText = editable.toString().trim();

                    if (strText.equals("")) {
                        batch_list.get(position).setLiQty("0");
                    }else {

                        if (!isNumberValid(strText)) {
                            etLiQty.setText("0");
                            batch_list.get(position).setLiQty("0");
                            notifyItemChanged(position);
                            totListener.updateTotal();
                        } else {
                            batch_list.get(position).setBatchQty("0");
                            int totalPickedQty = calculateTotalPicQty();
                            if (Integer.parseInt(strText) != 0) {

                                if (totalQty >= totalPickedQty + Integer.parseInt(strText)) {
                                    if (Integer.parseInt(strText) <= Integer.parseInt(batch_list.get(position).getDelQty())) {
                                        if (Integer.parseInt(strText) <= totalQty) {
                                            batch_list.get(position).setBatchQty(strText);
                                            notifyItemChanged(position);
                                            totListener.updateTotal();
                                        } else {
                                            batch_list.get(position).setBatchQty("0");
                                            etLiQty.setText("0");
                                            notifyItemChanged(position);
                                            totListener.updateTotal();
                                        }
                                    } else {
                                        batch_list.get(position).setBatchQty("0");
                                        etLiQty.setText("0");
                                        notifyItemChanged(position);
                                        totListener.updateTotal();
                                    }
                                } else {
                                    batch_list.get(position).setBatchQty("0");
                                    etLiQty.setText("0");
                                    notifyItemChanged(position);
                                    totListener.updateTotal();
                                }
                            } else {
                                batch_list.get(position).setBatchQty("0");

                                etLiQty.setText("0");
                                notifyItemChanged(position);
                                totListener.updateTotal();
                            }
                        }
                    }

                }else{
                        strText = editable.toString().trim();

                        if (strText.equals("")) {
                            batch_list.get(position).setLiQty("0");
                        }else {

//                            if (!isNumberValid(strText)) {
//                                etLiQty.setText("0");
//                                batch_list.get(position).setLiQty("0");
//                                notifyItemChanged(position);
//                                totListener.updateTotalDecimal();
//                            } else {
                                batch_list.get(position).setBatchQty("0");
                                double totalPickedQty = calculateTotalPicQtyD();
                                if (safeDouble(strText) != 0) {

                                    if (totalQty >= totalPickedQty + safeDouble(strText)) {
                                        if (safeDouble(strText) <= safeDouble(batch_list.get(position).getDelQty())) {
                                            if (safeDouble(strText) <= totalQty) {
                                                batch_list.get(position).setBatchQty(strText);
                                                notifyItemChanged(position);
                                                totListener.updateTotalDecimal();
                                            } else {
                                                batch_list.get(position).setBatchQty("0");
                                                etLiQty.setText("0");
                                                notifyItemChanged(position);
                                                totListener.updateTotalDecimal();
                                            }
                                        } else {
                                            batch_list.get(position).setBatchQty("0");
                                            etLiQty.setText("0");
                                            notifyItemChanged(position);
                                            totListener.updateTotalDecimal();
                                        }
                                    } else {
                                        batch_list.get(position).setBatchQty("0");
                                        etLiQty.setText("0");
                                        notifyItemChanged(position);
                                        totListener.updateTotalDecimal();
                                    }
                                } else {
                                    batch_list.get(position).setBatchQty("0");

                                    etLiQty.setText("0");
                                    notifyItemChanged(position);
                                    totListener.updateTotalDecimal();
                                }
                            }
                        }
//                    }
                }
            }

//                            if (Integer.parseInt(batch_list.get(position).getSysQty()) < Integer.parseInt(strText)){
//                                    if(totalQty < Integer.parseInt(strText)) {
//
//                                }
//
//                                batch_list.get(position).setLiQty("0");
//
//                                etLiQty.setText("0");
//                                notifyItemChanged(position);
//                                totListener.updateTotal();
//                            }
////                                        else if (Integer.parseInt(batch_list.get(position).getSysQty()) == Integer.parseInt(batch_list.get(position).getLiQty())) {
////                                            batch_list.get(position).setAdjQty("0");
////                                            etLiQty.setText("0");
////                                            notifyItemChanged(position);
////                                            totListener.updateTotal();
////                                        }
//                            else if ((Integer.parseInt(batch_list.get(position).getSysQty()) >= Integer.parseInt(strText))) {
//                                if((totalQty >= Integer.parseInt(strText))) {
////                                            int adjVal = Integer.parseInt(batch_list.get(position).getSysQty()) - Integer.parseInt(batch_list.get(position).getLiQty());
////                                            batch_list.get(position).setAdjQty(String.valueOf(adjVal));
////                                            etLiQty.setText(batch_list.get(position).getAdjQty());
////                                            notifyItemChanged(position);
////                                            totListener.updateTotal();
//
//                                    // etLiQty.setText("0");
//                                    batch_list.get(position).setLiQty(strText);
//                                    notifyItemChanged(position);
//                                    totListener.updateTotal();
//                                }
//                                else{
//                                    batch_list.get(position).setLiQty("0");
//                                    etLiQty.setText("0");
//                                    notifyItemChanged(position);
//                                    totListener.updateTotal();
//                                }
//                            }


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
    private double safeDouble(String v) {
        if (v == null) return 0;
        v = v.trim();
        if (v.isEmpty() || v.equals(".")) return 0;
        return Double.parseDouble(v);
    }

}
