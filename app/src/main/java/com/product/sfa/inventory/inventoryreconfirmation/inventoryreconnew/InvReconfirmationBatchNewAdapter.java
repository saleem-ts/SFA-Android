package com.product.sfa.inventory.inventoryreconfirmation.inventoryreconnew;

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

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvRecofirmationBatchAdapter;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmTempBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadin.loadindetails.DecimalDigitsInputFilter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;
import java.util.Locale;

public class InvReconfirmationBatchNewAdapter extends RecyclerView.Adapter<InvReconfirmationBatchNewAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String uomId,ItemID,weighingItem;

    public InvReconfirmationBatchNewAdapter(Context cContext, ArrayList<BatchArrayList> batch_list,String ItemID,String weighingItem) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.ItemID = ItemID;
        this.weighingItem = weighingItem;
        this.totListener =  (BatchTotal) cContext;

    }
    @NonNull
    @Override
    public InvReconfirmationBatchNewAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.inv_reconfirmation_batch_new_adapter, parent, false);

        return new InvReconfirmationBatchNewAdapter.ViewHolderCustomer(view, new InvReconfirmationBatchNewAdapter.CustomTextWatcher());
    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }
    @Override
    public void onBindViewHolder(@NonNull InvReconfirmationBatchNewAdapter.ViewHolderCustomer holder, int position) {
        try {

            final BatchArrayList model = batch_list.get(position);
            uomId = RouteItemsTableAdapter.getBaseUom(ItemID);
            holder.tvBatchDate.setText(model.getBatchNumber());
            holder.tvBatchCode.setText(model.getBatch_Date());
            if (weighingItem.equals("Y"))
                totListener.updateTotalDecimal();
            else
                totListener.updateTotal();

            if (LoginSharedPref.getIsSystemStkEnable().equals("N")) {
                holder.tvUomQty.setVisibility(View.INVISIBLE);
                holder.etAdjQty.setVisibility(View.INVISIBLE);
                holder.tvAdjQtyLabel.setVisibility(View.INVISIBLE);
                holder.tvLIQtyLabel.setVisibility(View.INVISIBLE);
                holder.view1.setVisibility(View.INVISIBLE);
                holder.view2.setVisibility(View.INVISIBLE);
                holder.tvShrtUom.setVisibility(View.INVISIBLE);
                holder.tvUom.setVisibility(View.INVISIBLE);
//            holder.etAdjQty.setText((model.getAdjQty()));

            }else{
                holder.tvAdjQtyLabel.setVisibility(View.VISIBLE);
                holder.tvLIQtyLabel.setVisibility(View.VISIBLE);
                holder.view1.setVisibility(View.VISIBLE);
                holder.view2.setVisibility(View.VISIBLE);
                holder.tvUomQty.setVisibility(View.VISIBLE);
                holder.etAdjQty.setVisibility(View.VISIBLE);
                holder.tvShrtUom.setVisibility(View.VISIBLE);
                holder.tvUom.setVisibility(View.VISIBLE);
                holder.tvUomQty.setText(model.getBatchQty());
                holder.etAdjQty.setText(model.getAdjQty());
            }
            if(weighingItem.equals("Y"))
            {
                holder.tvUomQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getBatchQty())));
                holder.etAdjQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getAdjQty())));
            }else{
                holder.tvUomQty.setText(model.getBatchQty());
                holder.etAdjQty.setText(model.getAdjQty());
            }
            int decimalCount = 2;
            try {
                decimalCount = Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount());
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
            if (weighingItem.equals("Y")) {

                holder.etLiQty.setInputType(
                        InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL
                );

                holder.etLiQty.setFilters(new InputFilter[]{
                        new DecimalDigitsFilterInv(8, decimalCount)
                });

            } else {

                holder.etLiQty.setInputType(
                        InputType.TYPE_CLASS_NUMBER
                );

                holder.etLiQty.setFilters(new InputFilter[]{
                        new DecimalDigitsFilterInv(8, 0)
                });
            }

            holder.tvUom.setText(ItemsUOMTableAdapter.getSingleUomName(uomId));
            holder.tvShrtUom.setText(ItemsUOMTableAdapter.getSingleUomName(uomId));
            holder.etLiQty.setText(model.getPhy_stk());
            holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etLiQty.clearFocus();
                    if (weighingItem.equals("Y")) {

                        if (holder.etLiQty.getText().length() > 0) {
                            Double val = Double.parseDouble(holder.etLiQty.getText().toString());
                            val = val + 1;
                            holder.etLiQty.setText(String.valueOf(val));
                            Double Value = Double.parseDouble(model.getBatchQty()) - val;
                            Double invertedValue = -Value;
                            holder.etAdjQty.setText(String.valueOf(invertedValue));
                            batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                            batch_list.get(position).setPhy_stk(holder.etLiQty.getText().toString());
                            isEditing = false;
                            totListener.updateTotalDecimal();
                            upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());
                        } else {
                            holder.etLiQty.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0)));
                        }
                    } else {
                        if (holder.etLiQty.getText().length() > 0) {
                            int val = Integer.parseInt(holder.etLiQty.getText().toString());
                            val = val + 1;
                            holder.etLiQty.setText(String.valueOf(val));
                            int Value = Integer.parseInt(model.getBatchQty()) - val;
                            int invertedValue = -Value;
                            holder.etAdjQty.setText(String.valueOf(invertedValue));
                            batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                            batch_list.get(position).setPhy_stk(holder.etLiQty.getText().toString());
                            isEditing = false;
                            totListener.updateTotal();
                            upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());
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
                                if (Double.parseDouble(holder.etLiQty.getText().toString()) != 0) {
                                    Double val = Double.parseDouble(holder.etLiQty.getText().toString());
                                    val = val - 1;
                                    if (val > 0) {
                                        val = val;
                                    } else {
                                        val = 0.0;
                                    }
                                    holder.etLiQty.setText(String.valueOf(val));
                                    Double Value = Double.parseDouble(model.getBatchQty()) - val;
                                    Double invertedValue = -Value;
                                    holder.etAdjQty.setText(String.valueOf(invertedValue));
                                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                    batch_list.get(position).setPhy_stk(holder.etLiQty.getText().toString());
                                    isEditing = false;
                                    totListener.updateTotalDecimal();
                                    upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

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
                                    int Value = Integer.parseInt(model.getBatchQty()) - val;
                                    int invertedValue = -Value;
                                    holder.etAdjQty.setText(String.valueOf(invertedValue));

                                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                    batch_list.get(position).setPhy_stk(holder.etLiQty.getText().toString());
                                    isEditing = false;
                                    totListener.updateTotal();
                                    upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());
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
                    if (weighingItem.equals("Y"))
                        totListener.updateTotalDecimal();
                    else
                        totListener.updateTotal();

                    upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());


                }
            });
            holder.etLiQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {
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
            showAlertDialog(cContext.getResources().getString(R.string.Alert), String.valueOf(e), cContext.getResources().getString(R.string.ok), "", "","");
        }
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
    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvBatchCode;
        TextView tvBatchDate;
        TextView tvUom,tvShrtUom;
        TextView tvUomQty,tvLIQtyLabel,tvAdjQtyLabel;
        ImageView ivMinus,ivPlus;
        EditText etAdjQty,etLiQty;
        RelativeLayout rlAdjPlus,rlLiPlus,rlAdjMinus,rlLiMinus;
        View view1,view2;

        public InvReconfirmationBatchNewAdapter.CustomTextWatcher textWatcher;

        public ViewHolderCustomer(@org.checkerframework.checker.nullness.qual.NonNull View itemView, InvReconfirmationBatchNewAdapter.CustomTextWatcher watcher) {
            super(itemView);
            tvBatchCode = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            ivMinus = itemView.findViewById(R.id.iv_minus_case_sales_adapter1);
            ivPlus = itemView.findViewById(R.id.iv_plus_case_sales_adapter);
            tvLIQtyLabel = itemView.findViewById(R.id.tv_li_qty_label);
            tvUom = itemView.findViewById(R.id.tv_cs_price_sales_adapter);
            tvUomQty = itemView.findViewById(R.id.tv_cs_price_value_return_adapter_adapter);
            rlAdjPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter1);
            rlLiPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
            rlLiMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
            rlAdjMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter);
            etLiQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
            etAdjQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter);
            tvAdjQtyLabel = itemView.findViewById(R.id.tv_adj_qty_label);
            view1 = itemView.findViewById(R.id.view1);
            view2 = itemView.findViewById(R.id.view2);
            tvShrtUom = itemView.findViewById(R.id.tv_cs_bal_transfer_out_adapter);

            this.textWatcher = watcher;

        }
    }

    public void updateList(ArrayList<BatchArrayList> list) {
        batch_list = list;
        notifyDataSetChanged();

    }
    public void upDatePhyStock(String ItemID,String BatchNo,String BatchUom,String BatchQty,String PhyStk,String AdjStk,String BatchDate){
        InvReconfirmTempBatchTableAdapter.insertAllBatchData(ItemID,BatchNo,BatchUom,BatchQty, PhyStk,AdjStk,BatchDate);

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
                // Remove leading zeros
                if (strText.startsWith("0") && strText.length() > 1) {
                    strText = strText.replaceFirst("^0+(?!$)", "");
                    etLiQty.setText(strText);
                    etLiQty.setSelection(strText.length());  // Move cursor to the end
                }


                if (tvFlag.equals("case")) {
                    batch_list.get(position).setAdjQty(strText);
                    if (weighingItem.equals("Y")) {

                        if (batch_list.get(position).getAdjQty().equals("")) {
                            batch_list.get(position).setAdjQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
                            batch_list.get(position).setPhy_stk(batch_list.get(position).getBatchQty());
                        } else {
                            if (Double.parseDouble(batch_list.get(position).getAdjQty()) != 0) {
                                if (Double.parseDouble(batch_list.get(position).getBatchQty()) < Double.parseDouble(batch_list.get(position).getAdjQty())) {
                                    batch_list.get(position).setAdjQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
                                    batch_list.get(position).setAdjQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
                                    batch_list.get(position).setPhy_stk((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
                                    etLiQty.setText(batch_list.get(position).getBatchQty());
                                    totListener.updateTotalDecimal();
                                    upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                                } else if (Double.parseDouble(batch_list.get(position).getBatchQty()) == Double.parseDouble(batch_list.get(position).getAdjQty())) {
                                    batch_list.get(position).setPhy_stk((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
                                    etLiQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
                                    totListener.updateTotalDecimal();
                                    upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                                } else if (Double.parseDouble(batch_list.get(position).getBatchQty()) >= Double.parseDouble(batch_list.get(position).getAdjQty())) {
                                    Double adjVal = -(Double.parseDouble(batch_list.get(position).getBatchQty()) - Double.parseDouble(batch_list.get(position).getAdjQty()));
                                    batch_list.get(position).setPhy_stk(String.valueOf(adjVal));
                                    etLiQty.setText(batch_list.get(position).getPhy_stk());
                                    totListener.updateTotalDecimal();
                                    upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                                }
                            } else {
                                batch_list.get(position).setAdjQty(batch_list.get(position).getAdjQty());
                                etLiQty.setText(batch_list.get(position).getBatchQty());
                                notifyItemChanged(position);
                                totListener.updateTotalDecimal();
                                upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());
                            }
                        }
                    }
                    else{
                        if (batch_list.get(position).getAdjQty().equals("")) {
                            batch_list.get(position).setAdjQty("0");
                            batch_list.get(position).setPhy_stk(batch_list.get(position).getBatchQty());
                        }
                        else {
                            if (Integer.parseInt(batch_list.get(position).getAdjQty()) != 0) {
                                if (Integer.parseInt(batch_list.get(position).getBatchQty()) < Integer.parseInt(batch_list.get(position).getAdjQty())) {
                                    batch_list.get(position).setAdjQty("0");
                                    batch_list.get(position).setAdjQty("0");
                                    batch_list.get(position).setPhy_stk("0");
                                    etLiQty.setText(batch_list.get(position).getBatchQty());
                                    totListener.updateTotal();
                                    upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                                } else if (Integer.parseInt(batch_list.get(position).getBatchQty()) == Integer.parseInt(batch_list.get(position).getAdjQty())) {
                                    batch_list.get(position).setPhy_stk("0");
                                    etLiQty.setText("0");
                                    totListener.updateTotal();
                                    upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                                } else if (Integer.parseInt(batch_list.get(position).getBatchQty()) >= Integer.parseInt(batch_list.get(position).getAdjQty())) {
                                    int adjVal = -(Integer.parseInt(batch_list.get(position).getBatchQty()) - Integer.parseInt(batch_list.get(position).getAdjQty()));
                                    //batch_list.get(position).setPhy_stk(Integer.toString(adjVal));
                                    batch_list.get(position).setPhy_stk(String.valueOf(adjVal));
                                    etLiQty.setText(batch_list.get(position).getPhy_stk());
                                    totListener.updateTotal();
                                    upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                                }
                            } else {
                                // etPieceQty.setText(batch_list.get(position).getAdjQty());
                                batch_list.get(position).setAdjQty(batch_list.get(position).getAdjQty());
                                etLiQty.setText(batch_list.get(position).getBatchQty());
                                notifyItemChanged(position);
                                totListener.updateTotal();
                                upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                                //tvAdjQty.setText(batch_list.get(position).getHQty());
                            }
                        }
                    }

                }
                else {

                    batch_list.get(position).setPhy_stk(strText);
                    if (weighingItem.equals("Y")) {
                        if (batch_list.get(position).getPhy_stk().equals("")) {
                            batch_list.get(position).setPhy_stk((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
                            batch_list.get(position).setAdjQty(batch_list.get(position).getBatchQty());
                            totListener.updateTotalDecimal();
                            upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                        } else {
                            if (!isNumberValid(strText)) {
                                etLiQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
                                batch_list.get(position).setPhy_stk((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
                                notifyItemChanged(position);
                                totListener.updateTotalDecimal();
                                upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                            } else {
                                if (Double.parseDouble(batch_list.get(position).getPhy_stk()) != 0) {
                                    if (Double.parseDouble(batch_list.get(position).getBatchQty()) < Double.parseDouble(batch_list.get(position).getPhy_stk())) {

                                        Double adjVal = -(Double.parseDouble(batch_list.get(position).getBatchQty()) - Double.parseDouble(batch_list.get(position).getPhy_stk()));
                                        batch_list.get(position).setAdjQty(String.valueOf(adjVal));
                                        etLiQty.setText(batch_list.get(position).getAdjQty());
                                        notifyItemChanged(position);
                                        totListener.updateTotalDecimal();
                                        upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                                    } else if (Double.parseDouble(batch_list.get(position).getBatchQty()) == Double.parseDouble(batch_list.get(position).getPhy_stk())) {
                                        batch_list.get(position).setAdjQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
                                        etLiQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
                                        notifyItemChanged(position);
                                        totListener.updateTotalDecimal();
                                        upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                                    } else if (Double.parseDouble(batch_list.get(position).getBatchQty()) >= Double.parseDouble(batch_list.get(position).getPhy_stk())) {
                                        Double adjVal = -(Double.parseDouble(batch_list.get(position).getBatchQty()) - Double.parseDouble(batch_list.get(position).getPhy_stk()));
                                        batch_list.get(position).setAdjQty(String.valueOf(adjVal));
                                        etLiQty.setText(batch_list.get(position).getAdjQty());
                                        notifyItemChanged(position);
                                        totListener.updateTotalDecimal();
                                        upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                                    }
                                } else {
                                    // etPieceQty.setText(batch_list.get(position).getBatchQty());
                                    batch_list.get(position).setAdjQty(batch_list.get(position).getBatchQty());
                                    etLiQty.setText(batch_list.get(position).getPhy_stk());
                                    notifyItemChanged(position);
                                    totListener.updateTotalDecimal();
                                    upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                                    //tvAdjQty.setText(batch_list.get(position).getHQty());
                                }
                            }
                        }
                    }
                    else{
                        if (batch_list.get(position).getPhy_stk().equals("")) {
                            batch_list.get(position).setPhy_stk("0");
                            batch_list.get(position).setAdjQty(batch_list.get(position).getBatchQty());
                            totListener.updateTotal();
                            upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                        } else {
                            if (!isNumberValid(strText)) {
                                etLiQty.setText("0");
                                batch_list.get(position).setPhy_stk("0");
                                notifyItemChanged(position);
                                totListener.updateTotal();
                                upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                            }
                            else {
//                                Log.d("position:",String.valueOf(position));
//                                Log.d("getPhy_stk:",String.valueOf(batch_list.get(position).getPhy_stk()));
                                if (Integer.parseInt(batch_list.get(position).getPhy_stk()) != 0) {
                                    if (Integer.parseInt(batch_list.get(position).getBatchQty()) < Integer.parseInt(batch_list.get(position).getPhy_stk())) {

                                        int adjVal = -(Integer.parseInt(batch_list.get(position).getBatchQty()) - Integer.parseInt(batch_list.get(position).getPhy_stk()));
                                        batch_list.get(position).setAdjQty(String.valueOf(adjVal));
                                        etLiQty.setText(batch_list.get(position).getAdjQty());
                                        notifyItemChanged(position);
                                        totListener.updateTotal();
                                        upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                                    } else if (Integer.parseInt(batch_list.get(position).getBatchQty()) == Integer.parseInt(batch_list.get(position).getPhy_stk())) {
                                        batch_list.get(position).setAdjQty("0");
                                        etLiQty.setText("0");
                                        notifyItemChanged(position);
                                        totListener.updateTotal();
                                        upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                                    } else if (Integer.parseInt(batch_list.get(position).getBatchQty()) >= Integer.parseInt(batch_list.get(position).getPhy_stk())) {
                                        int adjVal = -(Integer.parseInt(batch_list.get(position).getBatchQty()) - Integer.parseInt(batch_list.get(position).getPhy_stk()));
                                        batch_list.get(position).setAdjQty(String.valueOf(adjVal));
                                        etLiQty.setText(batch_list.get(position).getAdjQty());
                                        notifyItemChanged(position);
                                        totListener.updateTotal();
                                        upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                                    }
                                } else {
                                    // etPieceQty.setText(batch_list.get(position).getBatchQty());
                                    batch_list.get(position).setAdjQty(batch_list.get(position).getBatchQty());
                                    etLiQty.setText(batch_list.get(position).getPhy_stk());
                                    notifyItemChanged(position);
                                    totListener.updateTotal();
                                    upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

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
}
