package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

import android.content.Context;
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
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class DeliveryEditAdapter extends RecyclerView.Adapter<DeliveryEditAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {


    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String isPage,weighingItem;

    public DeliveryEditAdapter(Context cContext, ArrayList<BatchArrayList> batch_list,String isPage) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.isPage = isPage;
        this.totListener =  (BatchTotal) cContext;

    }

    @Override
    public DeliveryEditAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.delivery_edit_adapter, parent, false);

        return new DeliveryEditAdapter.ViewHolderCustomer(view, new CustomTextWatcher());

    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(DeliveryEditAdapter.ViewHolderCustomer holder, int position) {
        try {

            final BatchArrayList model = batch_list.get(position);
            weighingItem=model.getWeighingItem();
            holder.tvBatchDate.setText(model.getBatch_Code());
            holder.tvBatchCode.setText(model.getBatch_Date());
            holder.tvUom.setText(model.getBatch_Uom());
            holder.tvUomQty.setText(model.getSysQty());
            holder.etAdjQty.setText(model.getAdjQty());
            holder.etLiQty.setText(model.getLiQty());
            if (isPage.equals("Pending")) {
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
            } else {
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

            holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etLiQty.clearFocus();
                    if (holder.etLiQty.getText().length() > 0) {
                        if(model.getWeighingItem().equals("Y")){
                            double current = parseDoubleSafe(holder.etLiQty.getText().toString());
                            double sysQty  = parseDoubleSafe(model.getSysQty());

                            if ((current+1) <= sysQty) {
                                double val = parseDoubleSafe(holder.etLiQty.getText().toString());
                                //val = val + Integer.parseInt(model.getBatchUomUpc());
                                val = val + 1;
                                //holder.etLiQty.setText(String.valueOf(val));
                                holder.etLiQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", val));

                                double Value = parseDoubleSafe(model.getSysQty()) - val;
                               // holder.etAdjQty.setText(String.valueOf(Value));
                                holder.etAdjQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Value));

                                batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                                isEditing = false;
                                totListener.updateTotalDecimal();
                            } else {
                                double balance = parseDoubleSafe(model.getSysQty()) - parseDoubleSafe(holder.etLiQty.getText().toString());
                                double val = parseDoubleSafe(holder.etLiQty.getText().toString());
                                val = val + balance;
                                double Value = parseDoubleSafe(model.getSysQty()) - val;
                                holder.etAdjQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Value));
                                batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                batch_list.get(position).setLiQty(String.valueOf(val));
                                holder.etLiQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", val));
                                isEditing = false;
                                totListener.updateTotalDecimal();
                            }
                        }
                        else {
                            //  if (Integer.parseInt(model.getSysQty()) > Integer.parseInt(holder.etLiQty.getText().toString()) + Double.parseDouble(model.getBatchUomUpc())) {
                            if (Integer.parseInt(model.getSysQty()) > Integer.parseInt(holder.etLiQty.getText().toString())) {
                                int val = Integer.parseInt(holder.etLiQty.getText().toString());
                                //val = val + Integer.parseInt(model.getBatchUomUpc());
                                val = val + 1;
                                holder.etLiQty.setText(String.valueOf(val));
                                int Value = Integer.parseInt(model.getSysQty()) - val;
                                holder.etAdjQty.setText(String.valueOf(Value));
                                batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                                isEditing = false;
                                totListener.updateTotal();
                            } else {
                                int balance = Integer.parseInt(model.getSysQty()) - Integer.parseInt(holder.etLiQty.getText().toString());
                                int val = Integer.parseInt(holder.etLiQty.getText().toString());
                                val = val + balance;
                                int Value = Integer.parseInt(model.getSysQty()) - val;
                                holder.etAdjQty.setText(String.valueOf(Value));
                                batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                batch_list.get(position).setLiQty(String.valueOf(val));
                                holder.etLiQty.setText(String.valueOf(val));
                                isEditing = false;
                                totListener.updateTotal();
                            }
                        }

                    } else {

                        if(model.getWeighingItem().equals("Y")){
                            holder.etLiQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 1.0));

                            int Value = Integer.parseInt(model.getSysQty()) - 1;
                            holder.etAdjQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Value));
                            batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                            batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                            isEditing = false;
                            totListener.updateTotalDecimal();


                        }
                        else {
                            holder.etLiQty.setText(String.valueOf(1));
                            int Value = Integer.parseInt(model.getSysQty()) - 1;
                            holder.etAdjQty.setText(String.valueOf(Value));
                            batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                            batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                            isEditing = false;
                            totListener.updateTotal();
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
                                if(model.getWeighingItem().equals("Y")){
                                    if (parseDoubleSafe(holder.etLiQty.getText().toString()) != 0) {
                                        double val = parseDoubleSafe(holder.etLiQty.getText().toString());
                                        //  val = val - Integer.parseInt(model.getBatchUomUpc());
                                        val = val - 1;
                                        if (val > 0) {
                                            val = val;
                                        } else {
                                            val = 0;
                                        }
                                        holder.etLiQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", val));
                                        double Value = parseDoubleSafe(model.getSysQty()) - val;
                                        holder.etAdjQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Value));


                                        batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                        batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                                        isEditing = false;
                                        totListener.updateTotalDecimal();
                                    }
                                }
                                else {
                                    if (Integer.parseInt(holder.etLiQty.getText().toString()) != 0) {
                                        int val = Integer.parseInt(holder.etLiQty.getText().toString());
                                        //  val = val - Integer.parseInt(model.getBatchUomUpc());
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

        return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$");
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

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvBatchCode;

        TextView tvBatchDate;
        TextView tvUom;
        TextView tvUomQty;

        EditText etAdjQty,etLiQty;
        // RelativeLayout rlCustomerItems;
        RelativeLayout rlAdjPlus,rlLiPlus,rlAdjMinus,rlLiMinus;

        public DeliveryEditAdapter.CustomTextWatcher textWatcher;

        public ViewHolderCustomer(@NonNull View itemView, DeliveryEditAdapter.CustomTextWatcher watcher) {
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
                    if (strText.startsWith(".")) {
                        editable.insert(0, "0");
                        return;
                    }
                    if (batch_list.get(position).getWeighingItem().equals("N") && strText.contains(".")) {
                        editable.replace(0, editable.length(), strText.replace(".", ""));
                        Toast.makeText(etLiQty.getContext(), cContext.getResources().getString(R.string.Decimal_not_allowed_for_this_item), Toast.LENGTH_SHORT).show();
                        return;
                    }
                    if (tvFlag.equals("case")) {
                        batch_list.get(position).setAdjQty(strText);
                        if (batch_list.get(position).getAdjQty().equals("")) {
                            if(batch_list.get(position).getWeighingItem().equals("Y")){
                               // batch_list.get(position).setAdjQty("0");
                                batch_list.get(position).setAdjQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
                                batch_list.get(position).setLiQty(batch_list.get(position).getSysQty());
                                totListener.updateTotalDecimal();

                            }
                            else {
                                batch_list.get(position).setAdjQty("0");
                                batch_list.get(position).setLiQty(batch_list.get(position).getSysQty());
                                totListener.updateTotal();
                            }
                        } else {
                            if (batch_list.get(position).getWeighingItem().equals("Y")) {
                                if (parseDoubleSafe(batch_list.get(position).getAdjQty()) != 0) {
                                    if (parseDoubleSafe(batch_list.get(position).getSysQty()) < parseDoubleSafe(batch_list.get(position).getAdjQty())) {
                                        batch_list.get(position).setAdjQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
                                        batch_list.get(position).setLiQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
                                        etLiQty.setText(batch_list.get(position).getSysQty());
                                        totListener.updateTotalDecimal();
                                    } else if (parseDoubleSafe(batch_list.get(position).getSysQty()) == parseDoubleSafe(batch_list.get(position).getAdjQty())) {
                                        batch_list.get(position).setLiQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
                                        etLiQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));

                                        totListener.updateTotalDecimal();
                                    } else if (parseDoubleSafe(batch_list.get(position).getSysQty()) >= parseDoubleSafe(batch_list.get(position).getAdjQty())) {
                                        double adjVal = parseDoubleSafe(batch_list.get(position).getSysQty()) - parseDoubleSafe(batch_list.get(position).getAdjQty());
                                        //batch_list.get(position).setLiQty(Integer.toString(adjVal));
                                        batch_list.get(position).setLiQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", adjVal));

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
                            } else {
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
                                        batch_list.get(position).setLiQty(String.format("%.3f", adjVal));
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
                        if (strText.isEmpty() || strText.equals(".")) {
                            if(batch_list.get(position).getWeighingItem().equals("Y")){
                                batch_list.get(position).setLiQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
                                batch_list.get(position).setAdjQty(batch_list.get(position).getSysQty());
                                totListener.updateTotalDecimal();
                            }
                            else {
                                batch_list.get(position).setLiQty("0");
                                batch_list.get(position).setAdjQty(batch_list.get(position).getSysQty());
                                totListener.updateTotal();
                            }

                        } else {
                            if (batch_list.get(position).getWeighingItem().equals("Y")) {
                                        if (parseDoubleSafe(batch_list.get(position).getLiQty()) != 0) {
                                            if (parseDoubleSafe(batch_list.get(position).getSysQty()) < parseDoubleSafe(batch_list.get(position).getLiQty())) {
                                                batch_list.get(position).setLiQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
                                                batch_list.get(position).setAdjQty(batch_list.get(position).getSysQty());
                                                etLiQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
                                                notifyItemChanged(position);
                                                totListener.updateTotalDecimal();
                                            } else if (parseDoubleSafe(batch_list.get(position).getSysQty()) == parseDoubleSafe(batch_list.get(position).getLiQty())) {
                                               // batch_list.get(position).setAdjQty("0");
                                                batch_list.get(position).setAdjQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));

                                                etLiQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
                                                notifyItemChanged(position);
                                                totListener.updateTotalDecimal();
                                            } else if (parseDoubleSafe(batch_list.get(position).getSysQty()) >= parseDoubleSafe(batch_list.get(position).getLiQty())) {
                                                double adjVal = parseDoubleSafe(batch_list.get(position).getSysQty()) - parseDoubleSafe(batch_list.get(position).getLiQty());
                                                batch_list.get(position).setAdjQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", adjVal));
                                                etLiQty.setText(batch_list.get(position).getAdjQty());
                                                notifyItemChanged(position);
                                                totListener.updateTotalDecimal();
                                            }
                                        } else {
                                            batch_list.get(position).setAdjQty(batch_list.get(position).getSysQty());
                                            etLiQty.setText(batch_list.get(position).getLiQty());
                                            notifyItemChanged(position);
                                            totListener.updateTotalDecimal();
                                        }
                                    } else {
                                        if (Integer.parseInt(batch_list.get(position).getLiQty()) != 0) {

                                            if (Integer.parseInt(batch_list.get(position).getSysQty()) < Integer.parseInt(batch_list.get(position).getLiQty())) {
                                                batch_list.get(position).setLiQty("0");
                                                batch_list.get(position).setAdjQty(batch_list.get(position).getSysQty());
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
                                            batch_list.get(position).setAdjQty(batch_list.get(position).getSysQty());
                                            etLiQty.setText(batch_list.get(position).getLiQty());
                                            notifyItemChanged(position);
                                            totListener.updateTotal();
                                        }
                                    }
//                                }
                        }


                    }

                }
//            }
//            catch (Exception e){
//                showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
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
