package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.freegoodinvoice.salesbatch;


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

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.BatchBalance;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.TemporarySalesBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadin.loadindetails.DecimalDigitsInputFilter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class FreeGoodBatchAdapter extends RecyclerView.Adapter<FreeGoodBatchAdapter.ViewHolderCustomer> implements CustomAlertDialogOld.OnAlertButtonClickListeners {


    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String weighingItem;
    String isPage,qtyAddedStatus,ItemId;
    double totalQty;
    BatchBalance batchListener;


    public FreeGoodBatchAdapter(Context cContext, ArrayList<BatchArrayList> batch_list, String weighingItem, String isPage, String qtyAddedStatus, double totalQty,String ItemId) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.weighingItem = weighingItem;
        this.isPage = isPage;
        this.qtyAddedStatus = qtyAddedStatus;
        this.ItemId = ItemId;
        this.totalQty = totalQty;
        this.totListener =  (BatchTotal) cContext;
        this.batchListener =  (BatchBalance) cContext;
        StockBatchTableAdapter.init(cContext);
        TemporarySalesBatchTableAdapter.init(cContext);

    }


    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.sales_batch_adapter, parent, false);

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
            if (weighingItem.equals("Y")) {
                holder.etAdjQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                holder.etLiQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                holder.etAdjQty.setFilters(new InputFilter[]{
                        new DecimalDigitsInputFilter(true, Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
                });holder.etLiQty.setFilters(new InputFilter[]{
                        new DecimalDigitsInputFilter(true, Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
                });
            } else {
                holder.etAdjQty.setInputType(InputType.TYPE_CLASS_NUMBER);
                holder.etLiQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            }

            holder.tvBatchDate.setText(model.getBatch_Code());
            holder.tvBatchCode.setText(model.getBatch_Date());
            holder.tvUom.setText(model.getBatch_Uom());
            holder.tvUomQty.setText(model.getSysQty());
            holder.etAdjQty.setText(model.getAdjQty());
            if (model.getLiQty().equals("0")){
                holder.etLiQty.setText("0");
            }
            else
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
//                holder.rlAdjMinus.setEnabled(true);
//                holder.rlAdjMinus.setAlpha(1.0f);
//                holder.rlAdjPlus.setEnabled(true);
//                holder.rlAdjPlus.setAlpha(1.0f);
//                holder.rlLiMinus.setEnabled(true);
//                holder.rlLiMinus.setAlpha(1.0f);
//                holder.rlLiPlus.setEnabled(true);
//                holder.rlLiPlus.setAlpha(1.0f);
////            holder.etAdjQty.setEnabled(true);
//                holder.etLiQty.setEnabled(true);
//            }

            if (weighingItem.equals("Y")) {
                if (model.getAdjQty().equals("0.000")) {
                    holder.etAdjQty.setText("");
                } else {
                    holder.etAdjQty.setText(model.getAdjQty());
                }
                if (model.getLiQty().equals("0.000")||model.getLiQty().equals("0.00")||model.getLiQty().equals("0.0")) {
                    holder.etLiQty.setText("");
                } else {
                    holder.etLiQty.setText(model.getLiQty());
                }
            } else {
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
//                    if(weighingItem.equals("Y")){
//                        double totalPickedQty = calculateTotalPicQtyDb();
//                        if (holder.etLiQty.getText().length() > 0) {
//                            if(totalQty > totalPickedQty) {
//                                if ((Double.parseDouble(model.getSysQty()) > Double.parseDouble(holder.etLiQty.getText().toString())) && (totalQty > Double.parseDouble(holder.etLiQty.getText().toString()))) {
//                                    double val = Double.parseDouble(holder.etLiQty.getText().toString());
//                                    val = val + 1;
//                                    holder.etLiQty.setText(String.valueOf(val));
//                                    Double Value = Double.parseDouble(model.getSysQty()) - val;
//                                    holder.etAdjQty.setText(String.valueOf(Value));
//                                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
//                                    batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
//                                    isEditing = false;
//                                    totListener.updateTotalDecimal();
//                                    upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
//
//                                }
//                            }
//
//                        } else {
//                            holder.etLiQty.setText(String.valueOf(0));
//                        }
//                    }
                    /////
//                    if(weighingItem.equals("Y")){
//                        double totalPickedQty = calculateTotalPicQtyDb();
//                        String quantityText = holder.etLiQty.getText().toString();
//                        double currentQty = 0.0;
//                        try {
//                            if(quantityText.length() > 0 && !quantityText.equals(".")) {
//                                currentQty = Double.parseDouble(quantityText);
//                            }
//                        } catch (NumberFormatException e) {
//                            currentQty = 0.0;
//                        }
//                        // Check if we can increment by 1
//                        // 1. New quantity must not exceed System Quantity (available batch qty)
//                        // 2. New total picked quantity must not exceed Allowed Total Quantity
//                        if ((currentQty + 1 <= Double.parseDouble(model.getSysQty())) &&
//                                (totalPickedQty + 1 <= totalQty)) {
//
//                            double val = currentQty + 1;
//                            holder.etLiQty.setText(String.valueOf(val));
//                            double Value = Double.parseDouble(model.getSysQty()) - val;
//                            holder.etAdjQty.setText(String.valueOf(Value));
//                            batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
//                            batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
//                            isEditing = false;
//                            totListener.updateTotalDecimal();
//                            upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
//                        } else {
//                            // Validation failed (exceeds total or system qty), do nothing or reset if empty
//                            if (quantityText.length() == 0) {
//                                holder.etLiQty.setText(String.valueOf(0));
//                            }
//                        }
//                    }
                    ////
                    if (weighingItem.equals("Y")) {

                        double totalPickedQty = calculateTotalPicQtyDb();
                        double sysQty = Double.parseDouble(model.getSysQty());

                        String quantityText = holder.etLiQty.getText().toString();
                        double currentQty = 0.0;

                        try {
                            if (!quantityText.isEmpty() && !quantityText.equals(".")) {
                                currentQty = Double.parseDouble(quantityText);
                            }
                        } catch (Exception e) {
                            currentQty = 0.0;
                        }

                        // ✅ Calculate max allowed qty for this batch
                        double maxAllowedQty = Math.min(
                                sysQty,
                                totalQty - (totalPickedQty - currentQty)
                        );

                        if (maxAllowedQty < 0) maxAllowedQty = 0;

                        double newQty = currentQty + 1;

                        // ✅ CLAMP instead of block
                        if (newQty > maxAllowedQty) {
                            newQty = maxAllowedQty;
                        }

                        holder.etLiQty.setText(String.valueOf(newQty));

                        double adjQty = sysQty - newQty;
                        holder.etAdjQty.setText(String.valueOf(adjQty));

                        batch_list.get(position).setLiQty(String.valueOf(newQty));
                        batch_list.get(position).setAdjQty(String.valueOf(adjQty));

                        isEditing = false;
                        totListener.updateTotalDecimal();
                        batchListener.updateBalanceDb();
                        upDateTable(
                                ItemId,
                                "Y",
                                batch_list.get(position).getBatch_Date(),
                                batch_list.get(position).getBatch_Code(),
                                batch_list.get(position).getBatchUomId(),
                                batch_list.get(position).getLiQty(),
                                batch_list.get(position).getSysQty(),
                                batch_list.get(position).getAdjQty(),
                                batch_list.get(position).getDspSerialId()
                        );
                    }

                    else{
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
                                    batchListener.updateBalance();
                                    upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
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
                                if (Double.parseDouble(holder.etLiQty.getText().toString()) != 0) {
                                    double val = Double.parseDouble(holder.etLiQty.getText().toString());
                                    val = val - 1;
                                    if(val > 0){
                                        val = val;
                                    }
                                    else {
                                        val = 0;
                                    }
                                    holder.etLiQty.setText(String.valueOf(val));
                                    double Value = Double.parseDouble(model.getSysQty()) - val;
                                    holder.etAdjQty.setText(String.valueOf(Value));

                                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                    batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                                    isEditing = false;
                                    totListener.updateTotalDecimal();
                                    batchListener.updateBalanceDb();
                                    upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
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
                                    batchListener.updateBalance();
                                    upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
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
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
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

        public CustomTextWatcher textWatcher;

        public ViewHolderCustomer(@NonNull View itemView, CustomTextWatcher watcher) {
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

    //    public void updateList(ArrayList<BatchArrayList> list) {
//        batch_list = list;
//        notifyDataSetChanged();
//    }
    public void updateList(ArrayList<BatchArrayList> list) {
        ArrayList<BatchArrayList> filteredList = new ArrayList<>();

        for (BatchArrayList item : list) {
            if (!item.getSysQty().equals("0")) { // Exclude items where SysQty is 0
                filteredList.add(item);
            }
        }

        batch_list = filteredList;
        notifyDataSetChanged();
    }
    public void upDateTable(String ItemId,String Spec,String BatchDate,String BatchNo,String BatchUom,String LiQty,String SysQty,String AdjQty,String DspSerialId){
//        TemporarySalesBatchTableAdapter.insertAllBatchData(ItemId,Spec,BatchDate,BatchNo,BatchUom, LiQty,SysQty,AdjQty, DspSerialId,"FC");
        TemporarySalesBatchTableAdapter.update_Total_qty(ItemId,LiQty,BatchNo,DspSerialId);


        //N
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
                totalDb = totalDb + Double.parseDouble(batch_list.get(i).getLiQty());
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
                    // Remove leading zeros
                    if (strText.startsWith("0") && strText.length() > 1) {
                        strText = strText.replaceFirst("^0+(?!$)", "");
                        etLiQty.setText(strText);
                        etLiQty.setSelection(strText.length());  // Move cursor to the end
                    }


                    if (strText.equals("")) {
                        if(weighingItem.equals("Y")){
                            batch_list.get(position).setLiQty("0");
                            etLiQty.setText("0");
                            notifyItemChanged(position);
                            totListener.updateTotalDecimal();
                            batchListener.updateBalanceDb();
                            upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
                        }
                        else {
                            batch_list.get(position).setLiQty("0");
                            etLiQty.setText("0");
                            etLiQty.setSelection(etLiQty.getText().length()); // Move cursor to the end
                            notifyItemChanged(position);
                            totListener.updateTotal();
                            batchListener.updateBalance();
                            upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
                        }

                    }else{

//                      if(weighingItem.equals("Y")){
//                          batch_list.get(position).setLiQty("0");
//                          double totalPickedQty = calculateTotalPicQtyDb();
//                          if (Double.parseDouble(strText) != 0) {
//
//                              if (totalQty >= totalPickedQty + Double.parseDouble(strText)) {
//                                  if (Double.parseDouble(strText) <= Double.parseDouble(batch_list.get(position).getSysQty())) {
//                                      if (Double.parseDouble(strText) <= totalQty) {
//                                          batch_list.get(position).setLiQty(strText);
//                                          notifyItemChanged(position);
//                                          totListener.updateTotalDecimal();
//                                          upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
//
//                                      } else {
//                                          batch_list.get(position).setLiQty("0");
//                                          etLiQty.setText("0");
//                                          notifyItemChanged(position);
//                                          totListener.updateTotalDecimal();
//                                          upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
//                                      }
//                                  } else {
//                                      batch_list.get(position).setLiQty("0");
//                                      etLiQty.setText("0");
//                                      notifyItemChanged(position);
//                                      totListener.updateTotalDecimal();
//                                      upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
//                                  }
//                              } else {
//                                  batch_list.get(position).setLiQty("0");
//                                  etLiQty.setText("0");
//                                  notifyItemChanged(position);
//                                  totListener.updateTotalDecimal();
//                                  upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
//                              }
//
//                          } else {
//                              batch_list.get(position).setLiQty("0");
//
//                              etLiQty.setText("0");
//                              notifyItemChanged(position);
//                              totListener.updateTotalDecimal();
//                              upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
//
//                          }
//                      }
                        if(weighingItem.equals("Y")){
                            batch_list.get(position).setLiQty("0");
                            double totalPickedQty = calculateTotalPicQtyDb();
                            // --- FIX START ---
                            double currentVal = 0.0;
                            boolean isValidNumber = false;
                            try {
                                // Try to parse. If strText is ".", this throws NumberFormatException
                                currentVal = Double.parseDouble(strText);
                                isValidNumber = true;
                            } catch (NumberFormatException e) {
                                currentVal = 0.0;
                                isValidNumber = false;
                            }
                            // --- FIX END ---
                            if (isValidNumber && currentVal != 0) { // Check isValidNumber flag
                                if (totalQty >= totalPickedQty + currentVal) {
                                    if (currentVal <= Double.parseDouble(batch_list.get(position).getSysQty())) {
                                        if (currentVal <= totalQty) {
                                            batch_list.get(position).setLiQty(strText);
                                            notifyItemChanged(position);
                                            totListener.updateTotalDecimal();
                                            batchListener.updateBalanceDb();
                                            upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
                                        } else {
                                            batch_list.get(position).setLiQty("0");
                                            etLiQty.setText("0");
                                            notifyItemChanged(position);
                                            totListener.updateTotalDecimal();
                                            batchListener.updateBalanceDb();
                                            upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
                                        }
                                    } else {
                                        batch_list.get(position).setLiQty("0");
                                        etLiQty.setText("0");
                                        notifyItemChanged(position);
                                        totListener.updateTotalDecimal();
                                        batchListener.updateBalanceDb();
                                        upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
                                    }
                                } else {
                                    batch_list.get(position).setLiQty("0");
                                    etLiQty.setText("0");
                                    notifyItemChanged(position);
                                    totListener.updateTotalDecimal();
                                    batchListener.updateBalanceDb();
                                    upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
                                }
                            } else {
                                // Value is 0 or invalid (like ".")
                                batch_list.get(position).setLiQty("0");

                                // --- FIX START ---
                                // Only reset text/notify if it's NOT an unfinished number like "." or "-"
                                // If we reset to "0" when user types ".", they can't type ".2"
                                if (!strText.equals(".") && !strText.equals("-")) {
                                    etLiQty.setText("0");
                                    notifyItemChanged(position);
                                }
                                // --- FIX END ---

                                totListener.updateTotalDecimal();
                                batchListener.updateBalanceDb();
                                upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
                            }
                        }
                        else {
                            if (!isNumberValid(strText)) {
                                etLiQty.setText("0");
                                batch_list.get(position).setLiQty("0");
                                notifyItemChanged(position);
                                totListener.updateTotal();
                                batchListener.updateBalance();
                                upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
                            } else {
                                batch_list.get(position).setLiQty("0");
                                int totalPickedQty = calculateTotalPicQty();
                                if (Integer.parseInt(strText) != 0) {

                                    if (totalQty >= totalPickedQty + Integer.parseInt(strText)) {
                                        if (Integer.parseInt(strText) <= Integer.parseInt(batch_list.get(position).getSysQty())) {
                                            if (Integer.parseInt(strText) <= totalQty) {
                                                batch_list.get(position).setLiQty(strText);
                                                notifyItemChanged(position);
                                                totListener.updateTotal();
                                                batchListener.updateBalance();
                                                upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());

                                            } else {
                                                batch_list.get(position).setLiQty("0");
                                                etLiQty.setText("0");
                                                notifyItemChanged(position);
                                                totListener.updateTotal();
                                                batchListener.updateBalance();
                                                upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());
                                            }
                                        } else {
                                            batch_list.get(position).setLiQty("0");
                                            etLiQty.setText("0");
                                            notifyItemChanged(position);
                                            totListener.updateTotal();
                                            batchListener.updateBalance();
                                            upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());

                                        }
                                    } else {
                                        batch_list.get(position).setLiQty("0");
                                        etLiQty.setText("0");
                                        notifyItemChanged(position);
                                        totListener.updateTotal();
                                        batchListener.updateBalance();
                                        upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());

                                    }

                                } else {
                                    batch_list.get(position).setLiQty("0");

                                    etLiQty.setText("0");
                                    notifyItemChanged(position);
                                    totListener.updateTotal();
                                    batchListener.updateBalance();
                                    upDateTable(ItemId,"Y",batch_list.get(position).getBatch_Date(),batch_list.get(position).getBatch_Code(),batch_list.get(position).getBatchUomId(),batch_list.get(position).getLiQty(),batch_list.get(position).getSysQty(),batch_list.get(position).getAdjQty(),batch_list.get(position).getDspSerialId());


                                }
                            }
                        }

                    }

                }
            }
            catch (Exception e){
                showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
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
