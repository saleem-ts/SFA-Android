package com.product.sfa.inventory.inventoryreconfirmation.batch;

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

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadin.loadindetails.DecimalDigitsInputFilter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class InvRecofirmationBatchAdapter extends RecyclerView.Adapter<InvRecofirmationBatchAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{


    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String uomId,ItemID,weighingItem;

    public InvRecofirmationBatchAdapter(Context cContext, ArrayList<BatchArrayList> batch_list,String ItemID,String weighingItem) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.ItemID = ItemID;
        this.weighingItem = weighingItem;
        this.totListener =  (BatchTotal) cContext;
        RouteItemsTableAdapter.init(cContext);

    }

    @NonNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.inv_reconfirmation_batch_adapter, parent, false);

        return new ViewHolderCustomer(view, new CustomTextWatcher());
    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        try {

            final BatchArrayList model = batch_list.get(position);
            uomId = RouteItemsTableAdapter.getBaseUom(ItemID);
            holder.tvBatchDate.setText(model.getBatchNumber());
            holder.tvBatchCode.setText(model.getBatch_Date());
            if (weighingItem.equals("Y"))
                totListener.updateTotalDecimal();
            else
                totListener.updateTotal();

            if (LoginSharedPref.getIsSystemStkEnable().equals("Y")) {
                holder.tvUomQty.setVisibility(View.VISIBLE);
                holder.etAdjQty.setVisibility(View.VISIBLE);
                holder.tvUomQty.setText(model.getBatchQty());
                holder.etAdjQty.setText(model.getAdjQty());
//            holder.etAdjQty.setText((model.getAdjQty()));

            }
            int decimalCount = 2;
            try {
                decimalCount = Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount());
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
            if (weighingItem.equals("Y")){
                holder.etLiQty.setInputType(
                        InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL
                );
                holder.etLiQty.setFilters(new InputFilter[]{
                        new DecimalDigitsInputFilter(true, decimalCount)
                });
            } else {
                holder.etLiQty.setInputType(
                        InputType.TYPE_CLASS_NUMBER
                );
                holder.etLiQty.setFilters(new InputFilter[]{
                        new InputFilter.LengthFilter(10),
                        new DecimalDigitsInputFilter(false, 0)
                });
            }
            holder.tvUom.setText(ItemsUOMTableAdapter.getSingleUomName(uomId));
            holder.etLiQty.setText(model.getPhy_stk());
            holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etLiQty.clearFocus();
                    if (weighingItem.equals("Y")) {

                        if (holder.etLiQty.getText().length() > 0) {
                            Double val = parseDoubleSafe(holder.etLiQty.getText().toString());
                            val = val + 1;
                            holder.etLiQty.setText(String.valueOf(val));
                            Double Value = parseDoubleSafe(model.getBatchQty()) - val;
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
                                if (parseDoubleSafe(holder.etLiQty.getText().toString()) != 0) {
                                    Double val = parseDoubleSafe(holder.etLiQty.getText().toString());
                                    val = val - 1;
                                    if (val > 0) {
                                        val = val;
                                    } else {
                                        val = 0.0;
                                    }
                                    holder.etLiQty.setText(String.valueOf(val));
                                    Double Value = parseDoubleSafe(model.getBatchQty()) - val;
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
    private double parseDoubleSafe(String value) {
        if (value == null || value.isEmpty() || value.equals(".") || value.equals("-") || value.equals("-.")) {
            return 0.0;
        }
        try {
            return Double.parseDouble(value.replace(",", ""));
        } catch (Exception e) {
            return 0.0;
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
        RelativeLayout rlAdjPlus,rlLiPlus,rlAdjMinus,rlLiMinus;

        public CustomTextWatcher textWatcher;

        public ViewHolderCustomer(@NonNull View itemView, CustomTextWatcher watcher) {
            super(itemView);
            tvBatchCode = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            ivMinus = itemView.findViewById(R.id.iv_minus_case_sales_adapter1);
            ivPlus = itemView.findViewById(R.id.iv_plus_case_sales_adapter);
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
                if (strText.startsWith(".")) {
                    editable.insert(0, "0");
                    return;
                }
                // Remove leading zeros
                if (strText.startsWith("0") && strText.length() > 1 && !strText.startsWith("0.")) {
                    strText = strText.replaceFirst("^0+(?!$)", "");
                    etLiQty.setText(strText);
                    etLiQty.setSelection(strText.length());  // Move cursor to the end
                }


                if (tvFlag.equals("case")) {
                    batch_list.get(position).setAdjQty(strText);
                    if (weighingItem.equals("Y")) {

                        if (strText.isEmpty() || strText.equals(".")) {
                            batch_list.get(position).setAdjQty((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", 0.0)));
                            batch_list.get(position).setPhy_stk(batch_list.get(position).getBatchQty());
                        } else {
                            if (parseDoubleSafe(batch_list.get(position).getAdjQty()) != 0) {
                                if (parseDoubleSafe(batch_list.get(position).getBatchQty()) < Double.parseDouble(batch_list.get(position).getAdjQty())) {
                                    batch_list.get(position).setAdjQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
                                    batch_list.get(position).setAdjQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
                                    batch_list.get(position).setPhy_stk((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
                                    etLiQty.setText(batch_list.get(position).getBatchQty());
                                    totListener.updateTotalDecimal();
                                    upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                                } else if (parseDoubleSafe(batch_list.get(position).getBatchQty()) == parseDoubleSafe(batch_list.get(position).getAdjQty())) {
                                    batch_list.get(position).setPhy_stk((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
                                    etLiQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
                                    totListener.updateTotalDecimal();
                                    upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                                } else if (parseDoubleSafe(batch_list.get(position).getBatchQty()) >= parseDoubleSafe(batch_list.get(position).getAdjQty())) {
                                    Double adjVal = -(parseDoubleSafe(batch_list.get(position).getBatchQty()) - parseDoubleSafe(batch_list.get(position).getAdjQty()));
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
                        if (strText.isEmpty() || strText.equals(".")) {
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
                        if (strText.isEmpty() || strText.equals(".")) {
                            batch_list.get(position).setPhy_stk((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",0.0)));
                            batch_list.get(position).setAdjQty(batch_list.get(position).getBatchQty());
                            totListener.updateTotalDecimal();
                            upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                        } else {
                            if (!isNumberValid(strText)) {
                                etLiQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",0.0)));
                                batch_list.get(position).setPhy_stk((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",0.0)));
//                                notifyItemChanged(position);
                                totListener.updateTotalDecimal();
                                upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                            } else {
                                if (parseDoubleSafe(batch_list.get(position).getPhy_stk()) != 0) {
                                    if (parseDoubleSafe(batch_list.get(position).getBatchQty()) < parseDoubleSafe(batch_list.get(position).getPhy_stk())) {

                                        Double adjVal = -(parseDoubleSafe(batch_list.get(position).getBatchQty()) - parseDoubleSafe(batch_list.get(position).getPhy_stk()));
                                        batch_list.get(position).setAdjQty(String.valueOf(adjVal));
                                        etLiQty.setText(batch_list.get(position).getAdjQty());
                                        notifyItemChanged(position);
                                        totListener.updateTotalDecimal();
                                        upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                                    } else if (parseDoubleSafe(batch_list.get(position).getBatchQty()) == parseDoubleSafe(batch_list.get(position).getPhy_stk())) {
                                        batch_list.get(position).setAdjQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",0.0)));
                                        etLiQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",0.0)));
//                                        notifyItemChanged(position);
                                        totListener.updateTotalDecimal();
                                        upDatePhyStock(ItemID, batch_list.get(position).getBatchNumber(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getBatchQty(), batch_list.get(position).getPhy_stk(), batch_list.get(position).getAdjQty(), batch_list.get(position).getBatch_Date());

                                    } else if (parseDoubleSafe(batch_list.get(position).getBatchQty()) >= parseDoubleSafe(batch_list.get(position).getPhy_stk())) {
                                        Double adjVal = -(parseDoubleSafe(batch_list.get(position).getBatchQty()) - parseDoubleSafe(batch_list.get(position).getPhy_stk()));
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
                        if (strText.isEmpty() || strText.equals(".")) {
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
