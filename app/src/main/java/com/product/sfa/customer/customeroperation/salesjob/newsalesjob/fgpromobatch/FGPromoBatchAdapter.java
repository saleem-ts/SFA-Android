package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.fgpromobatch;

import android.content.Context;
import android.os.Build;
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
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchTotalInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.TemporarySalesBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class FGPromoBatchAdapter extends RecyclerView.Adapter<FGPromoBatchAdapter.ViewHolderCustomer> implements CustomAlertDialogOld.OnAlertButtonClickListeners {


    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String isPage,ItemId;
    String totalQty,weighingItem,qtyAddedStatus;

    public FGPromoBatchAdapter(Context cContext, ArrayList<BatchArrayList> batch_list, String isPage,String totalQty,String ItemId,String qtyAddedStatus) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.isPage = isPage;
        this.ItemId = ItemId;
        this.totalQty = totalQty;
        this.qtyAddedStatus = qtyAddedStatus;
        this.totListener =  (BatchTotal) cContext;
        StockBatchTableAdapter.init(cContext);
        TemporarySalesBatchTableAdapter.init(cContext);
        RouteItemsTableAdapter.init(cContext);
    }

    @Override
    public FGPromoBatchAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.fg_batch_adapter, parent, false);

        return new FGPromoBatchAdapter.ViewHolderCustomer(view, new FGPromoBatchAdapter.CustomTextWatcher());

    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(FGPromoBatchAdapter.@NonNull ViewHolderCustomer holder, int position) {
        try {

            final BatchArrayList model = batch_list.get(position);
            weighingItem= RouteItemsTableAdapter.getWeighingItem(ItemId);
//            if (weighingItem.equals("Y")) {
//                holder.etLiQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
//            } else {
//                holder.etLiQty.setInputType(InputType.TYPE_CLASS_NUMBER);
//            }
            // If SysQty is zero, make the itemView GONE (not recommended for RecyclerView performance)
            if (model.getSysQty().equals("0")) {
                holder.itemView.setVisibility(View.GONE);
                holder.itemView.setLayoutParams(new RecyclerView.LayoutParams(0, 0)); // Hide item
                return;
            } else {
                holder.itemView.setVisibility(View.VISIBLE);
                holder.itemView.setLayoutParams(new RecyclerView.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
                ));
            }
            holder.tvBatchDate.setText(model.getBatch_Code());
            holder.tvBatchCode.setText(model.getBatch_Date());
            holder.tvUom.setText(model.getBatch_Uom());
            holder.tvUomQty.setText(model.getSysQty());
            holder.etAdjQty.setText(model.getAdjQty());
            holder.etLiQty.setText(model.getLiQty());

            if (model.getAdjQty().equals("0")) {
                holder.etAdjQty.setText("0");
            } else {
                holder.etAdjQty.setText(model.getAdjQty());
            }
            if (model.getLiQty().equals("0")) {
                holder.etLiQty.setText("0");
            } else {
                holder.etLiQty.setText(model.getLiQty());
            }
            int batchcount = StockBatchTableAdapter.getBatchCount(ItemId,"Y");
            if(LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)){
                holder.rlLiMinus.setEnabled(true);
                holder.rlLiMinus.setAlpha(1.0f);
                holder.rlLiPlus.setEnabled(true);
                holder.rlLiPlus.setAlpha(1.0f);
                holder.etLiQty.setEnabled(true);
                holder.etLiQty.setAlpha(1.0f);
            }else {
                if (LoginSharedPref.getRotBatchautoallocationedit().equals("N")) {
                    holder.rlLiMinus.setEnabled(false);
                    holder.rlLiMinus.setAlpha(0.5f);
                    holder.rlLiPlus.setEnabled(false);
                    holder.rlLiPlus.setAlpha(0.5f);
                    holder.etLiQty.setEnabled(false);
                    holder.etLiQty.setAlpha(0.5f);
                }else {
                    holder.rlLiMinus.setEnabled(true);
                    holder.rlLiMinus.setAlpha(1.0f);
                    holder.rlLiPlus.setEnabled(true);
                    holder.rlLiPlus.setAlpha(1.0f);
                    holder.etLiQty.setEnabled(true);
                    holder.etLiQty.setAlpha(1.0f);
                }
            }
            if(qtyAddedStatus.equals("N"))
                holder.etLiQty.setText("0");
            else
                holder.etLiQty.setText(model.getLiQty());

            holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etLiQty.clearFocus();
//                    if(weighingItem.equals("Y")) {
//                        double totalPickedQty = calculateTotalPicQtyDb();
//                        if (holder.etLiQty.getText().length() > 0) {
//                            if (Double.parseDouble(totalQty )> totalPickedQty) {
//                                if ((Double.parseDouble(model.getSysQty()) > Double.parseDouble(holder.etLiQty.getText().toString())) && (Double.parseDouble(totalQty ) > Double.parseDouble(holder.etLiQty.getText().toString()))) {
//                                    double val = Double.parseDouble(holder.etLiQty.getText().toString());
//                                    val = val + 1;
//                                    holder.etLiQty.setText(String.valueOf(val));
//                                    double Value = Double.parseDouble(model.getSysQty()) - val;
//                                    holder.etAdjQty.setText(String.valueOf(Value));
//                                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
//                                    batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
//                                    isEditing = false;
//                                    totListener.updateTotalDecimal();
//                                }
//                            }
//
//                        } else {
//                            holder.etLiQty.setText(String.valueOf(0));
//                        }
//                    }//
//                    else{
                        int totalPickedQty = calculateTotalPicQty();
                        if (holder.etLiQty.getText().length() > 0) {
                            if (Double.parseDouble(totalQty) > totalPickedQty) {
                                if ((Double.parseDouble(model.getSysQty()) > Double.parseDouble(holder.etLiQty.getText().toString())) && (Double.parseDouble(totalQty) > Double.parseDouble(holder.etLiQty.getText().toString()))) {
                                    int val = Integer.parseInt(holder.etLiQty.getText().toString());
                                    val = val + 1;
                                    holder.etLiQty.setText(String.valueOf(val));
                                    int Value = Integer.parseInt(model.getSysQty()) - val;
                                    holder.etAdjQty.setText(String.valueOf(Value));
                                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                    batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                                    isEditing = false;
                                    totListener.updateTotal();
                                    upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
                                }
                            }

                        } else {
                            holder.etLiQty.setText(String.valueOf(0));
                        }
//                    }

                }
            });

            holder.rlLiMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        holder.rlLiMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        holder.etLiQty.clearFocus();
                        if (!holder.etLiQty.getText().toString().equals("")) {
//                            if(weighingItem.equals("Y")) {
//                                if (Double.parseDouble(holder.etLiQty.getText().toString()) != 0) {
//                                    double val = Double.parseDouble(holder.etLiQty.getText().toString());
//                                    val = val - 1;
//                                    if (val > 0) {
//                                        val = val;
//                                    } else {
//                                        val = 0;
//                                    }
//                                    holder.etLiQty.setText(String.valueOf(val));
//                                    double Value = Double.parseDouble(model.getSysQty()) - val;
//                                    holder.etAdjQty.setText(String.valueOf(Value));
//
//                                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
//                                    batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
//                                    isEditing = false;
//                                    totListener.updateTotalDecimal();
//                                }
//                            }///
//                            else{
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
                                    upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
                                }
//                            }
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

//        return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$");
//        if(weighingItem.equals("Y"))
//            return number.matches("^(?:-?\\d+(?:\\.\\d*)?)$");
//
//
//        else
            return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$");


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

        public FGPromoBatchAdapter.CustomTextWatcher textWatcher;

        public ViewHolderCustomer(@NonNull View itemView, FGPromoBatchAdapter.CustomTextWatcher watcher) {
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
        double Total = 0.0;
        try {
            for (int i = 0; i < batch_list.size(); i++) {

                Total = Total + Double.parseDouble(batch_list.get(i).getLiQty());
            }

        } catch (Exception e) {
        }
        return Total;
    }
    public void upDateTable(String ItemId,String Spec,String BatchDate,String BatchNo,String BatchUom,String LiQty,String SysQty,String AdjQty,String DspSerialId){
        TemporarySalesBatchTableAdapter.update_Total_qty(ItemId,LiQty,BatchNo,DspSerialId);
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
//                    if (strText.startsWith("0") && strText.length() > 1) {
//                        strText = strText.replaceFirst("^0+(?!$)", "");
//                        etLiQty.setText(strText);
//                        etLiQty.setSelection(strText.length());  // Move cursor to the end
//                    }


                    if (strText.equals("")) {
                        batch_list.get(position).setLiQty("0");
                        upDateTable(ItemId, "Y", batch_list.get(position).getBatch_Date(),
                                batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatchUomId(),
                                batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(),
                                batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());
                    }else {
//                        if(weighingItem.equals("Y")) {
//
//                            if (!isNumberValid(strText)) {
//                                etLiQty.setText("0");
//                                batch_list.get(position).setLiQty("0");
//                                notifyItemChanged(position);
//                                totListener.updateTotalDecimal();
//                            } else {
//                                batch_list.get(position).setLiQty("0");
//                                double totalPickedQty = calculateTotalPicQtyDb();
//                                if (Double.parseDouble(strText) != 0) {
//
//                                    if (Double.parseDouble(totalQty) >= totalPickedQty + Double.parseDouble(strText)) {
//                                        if (Double.parseDouble(strText) <= Double.parseDouble(batch_list.get(position).getSysQty())) {
//                                            if (Double.parseDouble(strText) <= Double.parseDouble(totalQty)) {
//                                                batch_list.get(position).setLiQty(strText);
//                                                notifyItemChanged(position);
//                                                totListener.updateTotalDecimal();
//                                            } else {
//                                                batch_list.get(position).setLiQty("0");
//                                                etLiQty.setText("0");
//                                                notifyItemChanged(position);
//                                                totListener.updateTotalDecimal();
//                                            }
//                                        } else {
//                                            batch_list.get(position).setLiQty("0");
//                                            etLiQty.setText("0");
//                                            notifyItemChanged(position);
//                                            totListener.updateTotalDecimal();
//                                        }
//                                    } else {
//                                        batch_list.get(position).setLiQty("0");
//                                        etLiQty.setText("0");
//                                        notifyItemChanged(position);
//                                        totListener.updateTotalDecimal();
//                                    }
//
////                            if (Integer.parseInt(batch_list.get(position).getSysQty()) < Integer.parseInt(strText)){
////                                    if(totalQty < Integer.parseInt(strText)) {
////
////                                }
////
////                                batch_list.get(position).setLiQty("0");
////
////                                etLiQty.setText("0");
////                                notifyItemChanged(position);
////                                totListener.updateTotal();
////                            }
//////                                        else if (Integer.parseInt(batch_list.get(position).getSysQty()) == Integer.parseInt(batch_list.get(position).getLiQty())) {
//////                                            batch_list.get(position).setAdjQty("0");
//////                                            etLiQty.setText("0");
//////                                            notifyItemChanged(position);
//////                                            totListener.updateTotal();
//////                                        }
////                            else if ((Integer.parseInt(batch_list.get(position).getSysQty()) >= Integer.parseInt(strText))) {
////                                if((totalQty >= Integer.parseInt(strText))) {
//////                                            int adjVal = Integer.parseInt(batch_list.get(position).getSysQty()) - Integer.parseInt(batch_list.get(position).getLiQty());
//////                                            batch_list.get(position).setAdjQty(String.valueOf(adjVal));
//////                                            etLiQty.setText(batch_list.get(position).getAdjQty());
//////                                            notifyItemChanged(position);
//////                                            totListener.updateTotal();
////
////                                    // etLiQty.setText("0");
////                                    batch_list.get(position).setLiQty(strText);
////                                    notifyItemChanged(position);
////                                    totListener.updateTotal();
////                                }
////                                else{
////                                    batch_list.get(position).setLiQty("0");
////                                    etLiQty.setText("0");
////                                    notifyItemChanged(position);
////                                    totListener.updateTotal();
////                                }
////                            }
//                                } else {
//                                    batch_list.get(position).setLiQty("0");
//
//                                    etLiQty.setText("0");
//                                    notifyItemChanged(position);
//                                    totListener.updateTotalDecimal();
//                                }
//                            }
//                        }///
//                        else{
                            if (!isNumberValid(strText)) {
                                etLiQty.setText("0");
                                batch_list.get(position).setLiQty("0");
                                notifyItemChanged(position);
                                totListener.updateTotal();
                                upDateTable(ItemId, "Y", batch_list.get(position).getBatch_Date(),
                                        batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatchUomId(),
                                        batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(),
                                        batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());
                            }
                            else {
                                batch_list.get(position).setLiQty("0");
                                int totalPickedQty = calculateTotalPicQty();
                                if (Integer.parseInt(strText) != 0) {

                                    if (Integer.parseInt(totalQty) >= totalPickedQty + Integer.parseInt(strText)) {
                                        if (Integer.parseInt(strText) <= Integer.parseInt(batch_list.get(position).getSysQty())) {
                                            if (Integer.parseInt(strText) <= Integer.parseInt(totalQty)) {
                                                batch_list.get(position).setLiQty(strText);
                                                notifyItemChanged(position);
                                                totListener.updateTotal();
                                                upDateTable(ItemId, "Y", batch_list.get(position).getBatch_Date(),
                                                        batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatchUomId(),
                                                        batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(),
                                                        batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());
                                            } else {
                                                batch_list.get(position).setLiQty("0");
                                                etLiQty.setText("0");
                                                notifyItemChanged(position);
                                                totListener.updateTotal();
                                                upDateTable(ItemId, "Y", batch_list.get(position).getBatch_Date(),
                                                        batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatchUomId(),
                                                        batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(),
                                                        batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());
                                            }
                                        } else {
                                            batch_list.get(position).setLiQty("0");
                                            etLiQty.setText("0");
                                            notifyItemChanged(position);
                                            totListener.updateTotal();
                                            upDateTable(ItemId, "Y", batch_list.get(position).getBatch_Date(),
                                                    batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatchUomId(),
                                                    batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(),
                                                    batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());
                                        }
                                    } else {
                                        batch_list.get(position).setLiQty("0");
                                        etLiQty.setText("0");
                                        notifyItemChanged(position);
                                        totListener.updateTotal();
                                        upDateTable(ItemId, "Y", batch_list.get(position).getBatch_Date(),
                                                batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatchUomId(),
                                                batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(),
                                                batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());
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
                                } else {
                                    batch_list.get(position).setLiQty("0");

                                    etLiQty.setText("0");
                                    notifyItemChanged(position);
                                    totListener.updateTotal();
                                    upDateTable(ItemId, "Y", batch_list.get(position).getBatch_Date(),
                                            batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatchUomId(),
                                            batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(),
                                            batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());
                                }
                            }
//                        }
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


        private Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
                    isEditing = false;
                }
            }
        };

    }
}
