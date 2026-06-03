package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.DeliveryBatch;


import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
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

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.TemporarySalesBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Locale;

public class DeliveryBatchAdapter extends RecyclerView.Adapter<DeliveryBatchAdapter.ViewHolderCustomer> implements CustomAlertDialogOld.OnAlertButtonClickListeners {


    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String weighingItem;
    String isPage,qtyAddedStatus;
    String totalQty,itemId;

    public DeliveryBatchAdapter(Context cContext, ArrayList<BatchArrayList> batch_list, String weighingItem,
                                String isPage, String qtyAddedStatus, String totalQty,String itemId) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.weighingItem = weighingItem;
        this.isPage = isPage;
        this.qtyAddedStatus = qtyAddedStatus;
        this.totalQty = totalQty;
        this.itemId = itemId;
        this.totListener =  (BatchTotal) cContext;
        TemporarySalesBatchTableAdapter.init(cContext);


    }


    @Override
    public DeliveryBatchAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.sales_batch_adapter, parent, false);

        return new ViewHolderCustomer(view, new CustomTextWatcher());

    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(DeliveryBatchAdapter.@NonNull ViewHolderCustomer holder, int position) {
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

            int batchcount = StockBatchTableAdapter.getBatchCount(itemId,"Y");
            if(LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)){
                if (isPage.equals("Pending") ) {
                    holder.rlAdjMinus.setEnabled(false);
                    holder.rlAdjMinus.setAlpha(0.5f);
                    holder.rlAdjPlus.setEnabled(false);
                    holder.rlAdjPlus.setAlpha(0.5f);
                    holder.rlLiMinus.setEnabled(false);
                    holder.rlLiMinus.setAlpha(0.5f);
                    holder.rlLiPlus.setEnabled(false);
                    holder.rlLiPlus.setAlpha(0.5f);
//            holder.etAdjQty.setEnabled(false);
                    holder.etLiQty.setEnabled(false);
                }
                else {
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
                }
            }else {
                if(LoginSharedPref.getRotBatchautoallocationedit().equals("N")){
                    holder.rlLiMinus.setEnabled(false);
                    holder.rlLiMinus.setAlpha(0.5f);
                    holder.rlLiPlus.setEnabled(false);
                    holder.rlLiPlus.setAlpha(0.5f);
                    holder.etLiQty.setEnabled(false);
                    holder.etLiQty.setAlpha(0.5f);

                }else {
                    if (isPage.equals("Pending") ) {
                        holder.rlAdjMinus.setEnabled(false);
                        holder.rlAdjMinus.setAlpha(0.5f);
                        holder.rlAdjPlus.setEnabled(false);
                        holder.rlAdjPlus.setAlpha(0.5f);
                        holder.rlLiMinus.setEnabled(false);
                        holder.rlLiMinus.setAlpha(0.5f);
                        holder.rlLiPlus.setEnabled(false);
                        holder.rlLiPlus.setAlpha(0.5f);
//            holder.etAdjQty.setEnabled(false);
                        holder.etLiQty.setEnabled(false);
                    }
                    else {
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
                    }
                }
            }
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

            holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etLiQty.clearFocus();
                    if (weighingItem.equals("Y")) {
                        double totalPickedQty = calculateTotalPicQtyDb();
                        double totalD = Double.parseDouble(totalQty);
                        double sysD = Double.parseDouble(model.getSysQty());

                        double currentVal = holder.etLiQty.getText().length() > 0 ?
                                Double.parseDouble(holder.etLiQty.getText().toString()) : 0.0;

                        // Remaining allowed considering BOTH constraints
                        double remTotal = totalD - totalPickedQty;     // total qty remaining
                        double remSys = sysD - currentVal;            // sys qty remaining

                        if (remTotal <= 0 || remSys <= 0) {
                            return; // cannot add anything
                        }

                        // Try to add 1.0 but limit to min of remaining
                        double addQty = Math.min(1.0, Math.min(remTotal, remSys));

                        double newVal = currentVal + addQty;

                        holder.etLiQty.setText(String.format(Locale.US,
                                "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", newVal));

                        double adj = sysD - newVal;

                        holder.etAdjQty.setText(String.format(Locale.US,
                                "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", adj));

                        batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                        batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                        isEditing = false;
                        totListener.updateTotalDecimal();
                        upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatchUomId(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId(),batch_list.get(position).getDelType());


                    }
                    else {
                        int totalPickedQty = calculateTotalPicQty();
                        if (holder.etLiQty.getText().length() > 0) {
                            if (Integer.parseInt(totalQty) > totalPickedQty) {
                                if ((Integer.parseInt(model.getSysQty()) > Integer.parseInt(holder.etLiQty.getText().toString())) && (Integer.parseInt(totalQty) > Integer.parseInt(holder.etLiQty.getText().toString()))) {
                                    int val = Integer.parseInt(holder.etLiQty.getText().toString());
                                    val = val + 1;
                                    holder.etLiQty.setText(String.valueOf(val));
                                    int Value = Integer.parseInt(model.getSysQty()) - val;
                                    holder.etAdjQty.setText(String.valueOf(Value));
                                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                    batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                                    isEditing = false;
                                    totListener.updateTotal();
                                    upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatchUomId(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId(),batch_list.get(position).getDelType());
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
                            if (weighingItem.equals("Y")) {
                                if (safeParseDouble(holder.etLiQty.getText().toString()) != 0) {
//                                    double val = Double.parseDouble(holder.etLiQty.getText().toString());
                                    double val = safeParseDouble(holder.etLiQty.getText().toString());
//                                    val = val - 1;
                                    val = subtractOne(val);

                                    if (val > 0) {
                                        val = val;
                                    } else {
                                        val = 0;
                                    }
                                    holder.etLiQty.setText(String.valueOf(val));
                                    double Value = Double.parseDouble(model.getSysQty()) - val;
                                    holder.etAdjQty.setText(String.valueOf(Value));

                                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                    batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                                    isEditing = false;
                                    totListener.updateTotalDecimal();
                                    upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatchUomId(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId(),batch_list.get(position).getDelType());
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
                                    upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatchUomId(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId(),batch_list.get(position).getDelType());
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
    private double safeParseDouble(String value) {
        if (value == null || value.isEmpty() || value.equals(".")) {
            return 0.0;
        }
        if (value.endsWith(".")) {
            value = value + "0"; // "1." → "1.0"
        }
        return Double.parseDouble(value);
    }
    private double subtractOne(double value) {
        return BigDecimal.valueOf(value)
                .subtract(BigDecimal.ONE)
                .setScale(Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()), RoundingMode.HALF_UP) // use your decimal count
                .doubleValue();
    }

    @Override
    public int getItemCount() {
        return batch_list.size();
    }

    public boolean isNumberValid(String number) {
        if(weighingItem.equals("Y")) {
            return number.matches("^(?:-?\\d+(?:\\.\\d*)?)$");
        }
        else{
            return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$");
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
        RelativeLayout rlAdjPlus,rlLiPlus,rlAdjMinus,rlLiMinus;

        public CustomTextWatcher textWatcher;

        public ViewHolderCustomer(@NonNull View itemView, CustomTextWatcher watcher) {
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
    public void upDateTable(String ItemId,String Spec,String BatchDate,String BatchNo,String BatchUom,String LiQty,String SysQty,String AdjQty,String DspSerialId,String delType){
        try {
            TemporarySalesBatchTableAdapter.update_Total_qtyDl(ItemId, LiQty, BatchNo, DspSerialId,delType);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

        //N
    }
    public int calculateTotalPicQty() {
        int Total = 0;
        try {
            for (int i = 0; i < batch_list.size(); i++) {

                Total = Total + Integer.parseInt(batch_list.get(i).getLiQty());
            }

        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
        return Total;
    }
    public double calculateTotalPicQtyDb() {
        double Total = 0.0;
        try {
            for (int i = 0; i < batch_list.size(); i++) {

                Total = Total + Double.parseDouble(batch_list.get(i).getLiQty());
            }

        } catch (Exception ex) {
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
//            try {

                if (isEditing) {

                    strText = editable.toString().trim();

                    if (strText.isEmpty()) {
                        batch_list.get(position).setLiQty("0");
                        return;
                    }

                    // 2️⃣ Allow decimal typing state (0.)
                    if (weighingItem.equals("Y") && strText.endsWith(".")) {
                        return;
                    }
                    if(weighingItem.equals("Y")){
                        if (strText.equals("-")) {
                            etLiQty.setText("");
                            etLiQty.addTextChangedListener(this);
                            return;
                        }

// If starts with ".", prefix 0
                        if (strText.startsWith(".")) {
                            etLiQty.setText("0" + strText);
                            etLiQty.setSelection(etLiQty.getText().length());
                            etLiQty.addTextChangedListener(this);
                            return;
                        }
                    }

                    if (strText.startsWith("0") && strText.length() > 1 && !strText.startsWith("0.")) {
                        strText = strText.replaceFirst("^0+(?!$)", "");
                        etLiQty.setText(strText);
                        etLiQty.setSelection(strText.length());  // Move cursor to the end
                    }

                    if (strText.equals("")) {
                        batch_list.get(position).setLiQty("0");
                    } else {
                        if (!isNumberValid(strText)) {
                            etLiQty.setText("0");
                            batch_list.get(position).setLiQty("0");
                            notifyItemChanged(position);

                            upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId(),batch_list.get(position).getDelType());

                            if (weighingItem.equals("Y"))
                                totListener.updateTotalDecimal();
                            else
                                totListener.updateTotalDecimal();

                        } else {
                            batch_list.get(position).setLiQty("0");

                            if (weighingItem.equals("Y")) {
                                double totalPickedQty = calculateTotalPicQtyDb();
                                if (Double.parseDouble(strText) != 0) {

                                    if (Double.parseDouble(totalQty) >= totalPickedQty + Double.parseDouble(strText)) {
                                        if (Double.parseDouble(strText) <= Double.parseDouble(batch_list.get(position).getSysQty())) {
                                            if (Double.parseDouble(strText) <= Double.parseDouble(totalQty)) {
                                                batch_list.get(position).setLiQty(strText);
                                                notifyItemChanged(position);
                                                totListener.updateTotalDecimal();
                                                upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId(),batch_list.get(position).getDelType());
                                            } else {
                                                batch_list.get(position).setLiQty("0");
                                                etLiQty.setText("0");
                                                notifyItemChanged(position);
                                                totListener.updateTotalDecimal();
                                                upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId(),batch_list.get(position).getDelType());

                                            }
                                        } else {
                                            batch_list.get(position).setLiQty("0");
                                            etLiQty.setText("0");
                                            notifyItemChanged(position);
                                            totListener.updateTotalDecimal();
                                            upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId(),batch_list.get(position).getDelType());

                                        }
                                    } else {
                                        batch_list.get(position).setLiQty("0");
                                        etLiQty.setText("0");
                                        notifyItemChanged(position);
                                        totListener.updateTotalDecimal();
                                        upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId(),batch_list.get(position).getDelType());

                                    }
                                } else {
                                    batch_list.get(position).setLiQty("0");

                                    etLiQty.setText("0");
                                    notifyItemChanged(position);
                                    totListener.updateTotalDecimal();
                                    upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId(),batch_list.get(position).getDelType());

                                }
                            }
                            ///
                            else {
                                int totalPickedQty = calculateTotalPicQty();

                                if (Integer.parseInt(strText) != 0) {

                                    if (Integer.parseInt(totalQty) >= totalPickedQty + Integer.parseInt(strText)) {
                                        if (Integer.parseInt(strText) <= Integer.parseInt(batch_list.get(position).getSysQty())) {
                                            if (Integer.parseInt(strText) <= Integer.parseInt(totalQty)) {
                                                batch_list.get(position).setLiQty(strText);
                                                notifyItemChanged(position);
                                                totListener.updateTotal();
                                                upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId(),batch_list.get(position).getDelType());

                                            } else {
                                                batch_list.get(position).setLiQty("0");
                                                etLiQty.setText("0");
                                                notifyItemChanged(position);
                                                totListener.updateTotal();
                                                upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId(),batch_list.get(position).getDelType());

                                            }
                                        } else {
                                            batch_list.get(position).setLiQty("0");
                                            etLiQty.setText("0");
                                            notifyItemChanged(position);
                                            totListener.updateTotal();
                                            upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId(),batch_list.get(position).getDelType());

                                        }
                                    } else {
                                        batch_list.get(position).setLiQty("0");
                                        etLiQty.setText("0");
                                        notifyItemChanged(position);
                                        totListener.updateTotal();
                                        upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId(),batch_list.get(position).getDelType());

                                    }
                                } else {
                                    batch_list.get(position).setLiQty("0");

                                    etLiQty.setText("0");
                                    notifyItemChanged(position);
                                    totListener.updateTotal();
                                    upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId(),batch_list.get(position).getDelType());

                                }
                            }
                        }
                    }

                }
//            }
//            catch (Exception ex) {
//                StackTraceElement element = ex.getStackTrace()[0];
//                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//                String fullMessage = String.valueOf(ex) + "\n" + location;
//                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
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
}
