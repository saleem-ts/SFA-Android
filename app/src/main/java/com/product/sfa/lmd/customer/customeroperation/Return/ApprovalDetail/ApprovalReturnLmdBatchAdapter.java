package com.product.sfa.lmd.customer.customeroperation.Return.ApprovalDetail;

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

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.loadindetails.DecimalDigitsInputFilter;
import com.product.sfa.lmd.customer.customeroperation.Return.BatchTotal;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.sqlite.adapter.InvoiceBatchLmdTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchLMDDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialReturnTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class ApprovalReturnLmdBatchAdapter extends RecyclerView.Adapter<ApprovalReturnLmdBatchAdapter.ViewHolderCustomer> {


    private Context cContext;
    private ArrayList<com.product.sfa.inventory.loadin.batch.BatchArrayList> product_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    ReturnSerialListener listener;
    String weighingItem;
    String invoiceId,isPage,reqHQty;
    int totalReqQty;
    double totalReqQtyDb;

    public ApprovalReturnLmdBatchAdapter(Context cContext, ArrayList<com.product.sfa.inventory.loadin.batch.BatchArrayList> product_list, String weighingItem, String invoiceId, String isPage, String reqHQty, int totalReqQty, double totalReqQtyDb) {
        this.cContext = cContext;
        this.product_list = product_list;
        this.weighingItem = weighingItem;
        this.invoiceId = invoiceId;
        this.isPage = isPage;
        this.reqHQty = reqHQty;
        this.totalReqQty = totalReqQty;
        this.totalReqQtyDb = totalReqQtyDb;
        this.totListener =  (BatchTotal) cContext;
        this.listener = (ReturnSerialListener) cContext;
        ReturnBatchLMDDataTableAdapter.init(cContext);
        InvoiceBatchLmdTableAdapter.init(cContext);

    }

    @NonNull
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

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        try{

        final com.product.sfa.inventory.loadin.batch.BatchArrayList model = product_list.get(position);
        holder.tvBatchCode.setText(model.getBatch_Code());
        //holder.tvItemName.setText(model.getProduct_name_arabic());
        if(invoiceId != null || !(invoiceId.equals("") || invoiceId.equals("0"))){
            holder.tvBatchDate.setText(model.getBatch_Date());
            holder.tvBatchDate.setVisibility(View.VISIBLE);
        }
        else {
            //holder.tvBatchDate.setText(model.getBatch_Code());
            holder.tvBatchDate.setVisibility(View.GONE);
        }

//        if(weighingItem.equals("Y")){
//            holder.etLiQty.setText(String.format("%.3f",Double.parseDouble(model.getBatchQty())));
//        }
//        else {
            holder.etLiQty.setText(model.getBatchQty());
//        }
        if(invoiceId != null && !(invoiceId.equals("") || invoiceId.equals("0"))){
            holder.tvDelQty.setVisibility(View.VISIBLE);
            holder.tvDelQty.setText(model.getDelQty());
            holder.ivCancel.setVisibility(View.INVISIBLE);
        }
        else {
            holder.tvDelQty.setVisibility(View.GONE);
            holder.ivCancel.setVisibility(View.VISIBLE);
        }
        if(isPage.equals("pending")){
            holder.rlLiMinus.setEnabled(false);
            holder.rlLiMinus.setAlpha(0.5f);
            holder.rlLiPlus.setEnabled(false);
            holder.rlLiPlus.setAlpha(0.5f);
//            holder.etAdjQty.setEnabled(false);
            holder.etLiQty.setEnabled(false);
        }
        else {
            holder.rlLiMinus.setEnabled(true);
            holder.rlLiMinus.setAlpha(1.0f);
            holder.rlLiPlus.setEnabled(true);
            holder.rlLiPlus.setAlpha(1.0f);
//            holder.etAdjQty.setEnabled(true);
            holder.etLiQty.setEnabled(true);
        }

        //      holder.tvPcQty.setText(model.getPcQty());

            if (weighingItem.equals("Y")) {
                holder.etLiQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                holder.etLiQty.setFilters(new InputFilter[]{
                        new DecimalDigitsInputFilter(true, Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
                });
            } else {
                holder.etLiQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            }

        holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etLiQty.clearFocus();
//                if (holder.etLiQty.getText().length() > 0){
//                       if(weighingItem.equals("Y")){
//                          double totalReqHqty = Double.parseDouble(String.format("%.3f",Double.parseDouble(reqHQty) * Double.parseDouble(model.getBatchUomUpc())));
//                           double totalPickedQtyD = calculatePicQty();
//                           if(!(invoiceId.equals("") || invoiceId.equals("0"))){
//                               if(totalReqHqty >= totalPickedQtyD + Double.parseDouble(model.getBatchUomUpc())){
//                                   double val = Double.parseDouble(holder.etLiQty.getText().toString());
//                                   val = val + Double.parseDouble(model.getBatchUomUpc());
////                                   if(val>0){
////                                       val = val;
////                                   }
////                                   else {
////                                       val  = 0;
////                                   }
//                                   holder.etLiQty.setText(String.format("%.3f", val));
//                                   model.setBatchQty(String.format("%.3f", val));
//                                   isEditing = false;
//                                   totListener.updateTotalDecimal();
//                               }
//                               else {
//                                   Double balance = totalReqHqty - totalPickedQtyD;
//                                   Double val = Double.parseDouble(holder.etLiQty.getText().toString());
//                                       val = val + balance;
//                                       model.setBatchQty(String.format("%.3f", val));
//                                   isEditing = false;
//                                       totListener.updateTotalDecimal();
//                                       //notifyItemChanged(position);
//                               }
//                           }
//                           else {
//                               double val = Double.parseDouble(holder.etLiQty.getText().toString());
//                               val = val + Double.parseDouble(model.getBatchUomUpc());
//                               holder.etLiQty.setText(String.format("%.3f", val));
//                               model.setBatchQty(String.format("%.3f", val));
//                               ReturnBatchLMDDataTableAdapter.update_bacth_qty(String.format("%.3f", val),model.getItemId(),model.getBatch_Code(), "B");
//                               isEditing = false;
//                               totListener.updateTotalDecimal();
//                           }
//
//                       }
//                       else {
//                           int totalReqHqty = Integer.parseInt(reqHQty) * Integer.parseInt(model.getBatchUomUpc());
//                           if(invoiceId != null && !(invoiceId.equals("") || invoiceId.equals("0"))){
//                               int totalPickedQty = calculateTotalPicQty();
//                               if(totalReqHqty >= totalPickedQty+ Integer.parseInt(model.getBatchUomUpc())){
//                                   int val = Integer.parseInt(holder.etLiQty.getText().toString());
//                                   val = val + Integer.parseInt(model.getBatchUomUpc());
//                                   holder.etLiQty.setText(String.valueOf(val));
//                                   model.setBatchQty(String.valueOf(val));
//                                   //int Value = Integer.parseInt(model.getBatch_UomVal()) - val;
//                                   //holder.et.setText(String.valueOf(val));
//                                   isEditing = false;
//                                   totListener.updateTotal();
//                               }
//                               else {
//                                   int balance = totalReqHqty - totalPickedQty;
//                                   int val = Integer.parseInt(holder.etLiQty.getText().toString());
//                                   val = val + balance;
//                                   model.setBatchQty(String.valueOf(val));
//                                   isEditing = false;
//                                   totListener.updateTotal();
//                                   notifyItemChanged(position);

//                                   }
//                               }
//                           }
//                           else {
//                               int val = Integer.parseInt(holder.etLiQty.getText().toString());
//                               val = val + Integer.parseInt(model.getBatchUomUpc());
//                               holder.etLiQty.setText(String.valueOf(val));
//                               model.setBatchQty(String.valueOf(val));
//                               ReturnBatchLMDDataTableAdapter.update_bacth_qty(String.format("%.3f", val),model.getItemId(),model.getBatch_Code(), "Y");
//                               //int Value = Integer.parseInt(model.getBatch_UomVal()) - val;
//                               //holder.et.setText(String.valueOf(val));
//                               isEditing = false;
//                               totListener.updateTotal();
//                           }
//                       }


                    //}
//                }else{
//                    holder.etLiQty.setText(String.valueOf(0));
//                    ReturnBatchLMDDataTableAdapter.update_bacth_qty("0",model.getItemId(),model.getBatch_Code(), "B");
//                }

                    if (holder.etLiQty.getText().length() > 0) {

                        if (!(invoiceId.equals("") || invoiceId.equals("0"))) {
                            if (weighingItem.equals("Y")) {
                                String Currentvalue = holder.etLiQty.getText().toString();
                                if (Currentvalue.equals(".") || Currentvalue.equals(" ")) {
                                    Currentvalue = "0";
                                }
                                if (Double.parseDouble(model.getDelQty()) > Double.parseDouble(Currentvalue)) {

                                    double val = Double.parseDouble(holder.etLiQty.getText().toString());
                                    val = val + 1;
                                    holder.etLiQty.setText(String.valueOf(val));
                                    isEditing = false;
                                    product_list.get(position).setBatchQty(String.valueOf(val));
                                    totListener.updateTotalDecimal();
                                }
                            } else {
                                if (Integer.parseInt(model.getDelQty()) > Integer.parseInt(holder.etLiQty.getText().toString())) {

                                    int val = Integer.parseInt(holder.etLiQty.getText().toString());
                                    val = val + 1;
                                    holder.etLiQty.setText(String.valueOf(val));
                                    isEditing = false;
                                    product_list.get(position).setBatchQty(String.valueOf(val));
                                    totListener.updateTotal();
                                }
                            }
                        } else {
                            if (weighingItem.equals("Y")) {
                                String Currentvalue = holder.etLiQty.getText().toString();
                                if (Currentvalue.equals(".") || Currentvalue.equals(" ")) {
                                    Currentvalue = "0";
                                }
                                double val = Double.parseDouble(Currentvalue);
                                val = val + 1;
                                holder.etLiQty.setText(String.valueOf(val));
                                model.setBatchQty(String.valueOf(val));
                                ReturnBatchLMDDataTableAdapter.update_bacth_qty(String.valueOf(val), model.getItemId(), model.getBatch_Code(), "Y");
                                isEditing = false;
                                totListener.updateTotalDecimal();

                            } else {
                                int val = Integer.parseInt(holder.etLiQty.getText().toString());
                                val = val + 1;
                                holder.etLiQty.setText(String.valueOf(val));
                                model.setBatchQty(String.valueOf(val));
                                ReturnBatchLMDDataTableAdapter.update_bacth_qty(String.valueOf(val), model.getItemId(), model.getBatch_Code(), "Y");
                                isEditing = false;
                                totListener.updateTotal();
                            }
                        }

                    } else {
                        holder.etLiQty.setText(String.valueOf(0));
                        product_list.get(position).setBatchQty("0");
                    }

                }catch (Exception e){
                    e.printStackTrace();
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
                        if (weighingItem.equals("Y")) {
                            if (!holder.etLiQty.getText().toString().equals("") || !holder.etLiQty.getText().toString().equals(".")) {
                                if (Double.parseDouble(holder.etLiQty.getText().toString()) != 0) {
                                    double val = Double.parseDouble(holder.etLiQty.getText().toString());
                                    val = val - 1;
                                    if (val <= 0) {
                                        val = Double.parseDouble(String.valueOf(0));
                                        holder.etLiQty.setText(String.valueOf(val));

                                    } else {
                                        holder.etLiQty.setText(String.valueOf(val));
                                    }
                                    isEditing = false;
                                    product_list.get(position).setBatchQty(String.valueOf(val));
                                    notifyItemChanged(position);
                                    totListener.updateTotalDecimal();
                                }
                                if (invoiceId != null && (invoiceId.equals("") || invoiceId.equals("0"))) {
                                    ReturnBatchLMDDataTableAdapter.update_bacth_qty(holder.etLiQty.getText().toString(), model.getItemId(), model.getBatch_Code(), "Y");
                                }
                            }


                        } else {
                            if (!holder.etLiQty.getText().toString().equals("")) {
                                if (Integer.parseInt(holder.etLiQty.getText().toString()) != 0) {
                                    int val = Integer.parseInt(holder.etLiQty.getText().toString());
                                    val = val - 1;
                                    holder.etLiQty.setText(String.valueOf(val));
                                    isEditing = false;
                                    product_list.get(position).setBatchQty(String.valueOf(val));
                                    notifyItemChanged(position);
                                    totListener.updateTotal();
                                }
                                if (invoiceId != null && (invoiceId.equals("") || invoiceId.equals("0"))) {
                                    ReturnBatchLMDDataTableAdapter.update_bacth_qty(holder.etLiQty.getText().toString(), model.getItemId(), model.getBatch_Code(), "Y");
                                }
                            }
                        }
                    }catch (Exception e)
                    {
                        e.printStackTrace();
                    }
                }
            }
        });
        holder.etLiQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                try {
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
                            holder.etLiQty.setText("0");
                            product_list.get(position).setBatchQty("0");
                            notifyItemChanged(position);
                            totListener.updateTotal();
                        }
                    }
                }catch (Exception e)
                {
                    e.printStackTrace();
                }
            }
        });
        holder.ivCancel.setOnClickListener(v -> {
            if (!(isPage.equals("pending"))) {

                ReturnBatchLMDDataTableAdapter.deleteSerialData(model.getBatch_Code(),model.getItemId(),model.getRequestNumber());
                InvoiceBatchLmdTableAdapter.deleteSerialData(model.getBatch_Code(),model.getItemId(),model.getRequestNumber());
//                TempSerialReturnTableAdapter.deleteSerialDataLMD(model.getBatch_Code(),model.getItemId(),model.getRequestNumber());
                //                    ReturnBatchLMDDataTableAdapter.deleteSerialData(model.getBatch_Code());
                product_list.remove(position);
                notifyItemRemoved(position);
                notifyItemRangeChanged(position, product_list.size());
                listener.delete(position);
            }

            //listener.cancel(position,holder.tvprntrnid.getText().toString(),1);
        });
        } catch (Exception ex) {
            ex.printStackTrace();
             }


    }
    public boolean isNumberValid(String number) {

        return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$");
    }

    @Override
    public int getItemCount() {
        return product_list.size();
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
        public ApprovalReturnLmdBatchAdapter.CustomTextWatcher textWatcher;


        public ViewHolderCustomer(@NonNull View itemView, ApprovalReturnLmdBatchAdapter.CustomTextWatcher watcher) {
            super(itemView);
            //  rlCustomerItems= itemView.findViewById(R.id.rl_customer_profile_adapter);
            tvBatchCode = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            rlLiPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
            rlLiMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
            tvDelQty = itemView.findViewById(R.id.tv_del_qty_batch_adpater);

            etLiQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
            ivCancel = itemView.findViewById(R.id.iv_cancel);
            this.textWatcher = watcher;

        }
    }

    public void updateList(ArrayList<com.product.sfa.inventory.loadin.batch.BatchArrayList> list) {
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
            try{
            if (!isEditing) return;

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
//            notifyItemChanged(position);
            if (weighingItem.equals("Y"))
            totListener.updateTotalDecimal();
            else
            totListener.updateTotal();

            if (isEditing) {
                if(!(invoiceId.equals("") || invoiceId.equals("0"))){

                    strText = editable.toString().trim();
                    product_list.get(position).setBatchQty(strText.equals("") ? "0" : strText);

                    // Remove leading zeros
                    if (strText.startsWith("0") && strText.length() > 1) {
                        strText = strText.replaceFirst("^0+(?!$)", "");
                        etLiQty.setText(strText);
                        etLiQty.setSelection(strText.length());  // Move cursor to the end
                    }

                    product_list.get(position).setBatchQty(strText);
                    if (strText.equals("")) {
                        product_list.get(position).setBatchQty("0");
                        if (weighingItem.equals("Y")){
                            product_list.get(position).setBatchQty("0.0");
                            totListener.updateTotalDecimal();}
                        else
                        {
                            totListener.updateTotal();
                        }
                    } else {
                        try {

                            if (weighingItem.equals("Y"))
                            {
                                if (Double.parseDouble(strText) > 0) {

                                    Double totalPickedQty = calculateTotalPicQtyDouble(position);

                                    if (totalReqQtyDb >= totalPickedQty + Double.parseDouble(strText)) {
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
                                        Double balance = totalReqQtyDb - totalPickedQty;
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
//
                                }
                                else {
                                    etLiQty.removeTextChangedListener(this);
                                    etLiQty.setText("0.0");
                                    etLiQty.addTextChangedListener(this);
                                    int pos = etLiQty.getText().length();
                                    etLiQty.setSelection(pos);
                                    totListener.updateTotalDecimal();
                                }
                            }
                            else
                            {
                                if (Integer.parseInt(strText) > 0) {

                                    int totalPickedQty = calculateTotalPicQty(position);

                                    if (totalReqQty >= totalPickedQty + Integer.parseInt(strText)) {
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
                                        int balance = totalReqQty - totalPickedQty;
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
                            }

                        } catch (Exception e) {

                        }

                    }

                }
                else {
//                    strText = editable.toString().trim();
//                    product_list.get(position).setBatchQty(strText);
//                    if (product_list.get(position).getBatchQty().equals("")) {
//                        product_list.get(position).setBatchQty("0");
//                        ReturnBatchLMDDataTableAdapter.update_bacth_qty("0",product_list.get(position).getItemId(),product_list.get(position).getBatch_Code(), "Y");
//                    } else {

//                        if(weighingItem.equals("Y")){
//                            try {
//                                if (Double.parseDouble(product_list.get(position).getBatchQty()) != 0) {
//                                    ReturnBatchLMDDataTableAdapter.update_bacth_qty(String.format("%.3f", Double.parseDouble(product_list.get(position).getBatchQty())),product_list.get(position).getItemId(),product_list.get(position).getBatch_Code(), "Y");
//                                    totListener.updateTotalDecimal();
//                                }
//                            }catch (Exception e){
//
//                            }
//
//                        }
//                        else {
//                            if (!isNumberValid(strText)) {
//                                etLiQty.setText("0");
//                                int pos = etLiQty.getText().length();
//                                etLiQty.setSelection(pos);
//                                product_list.get(position).setBatchQty("0");
//                                ReturnBatchLMDDataTableAdapter.update_bacth_qty("0",product_list.get(position).getItemId(),product_list.get(position).getBatch_Code(), "Y");
//                                totListener.updateTotal();
//                            }else {
//                                if (Integer.parseInt(product_list.get(position).getBatchQty()) != 0) {
//                                    ReturnBatchLMDDataTableAdapter.update_bacth_qty(String.valueOf(product_list.get(position).getBatchQty()),product_list.get(position).getItemId(),product_list.get(position).getBatch_Code(), "Y");
//                                    totListener.updateTotal();
//                                }
//                            }
//                        }
//                    }

                    strText = editable.toString().trim();
                    product_list.get(position).setBatchQty(strText.equals("") ? "0" : strText);
                    if (strText.startsWith("0") && strText.length() > 1) {
                        strText = strText.replaceFirst("^0+(?!$)", "");
                        etLiQty.setText(strText);
                        etLiQty.setSelection(strText.length());  // Move cursor to the end
                    }
                    product_list.get(position).setBatchQty(strText);
                    if (product_list.get(position).getBatchQty().equals("")) {
                        if(weighingItem.equals("Y")){
                            product_list.get(position).setBatchQty("0");
                            ReturnBatchLMDDataTableAdapter.update_bacth_qty("0",product_list.get(position).getItemId(),product_list.get(position).getBatch_Code(), "Y");
                            totListener.updateTotalDecimal();
                        }else {
                            product_list.get(position).setBatchQty("0");
                            ReturnBatchLMDDataTableAdapter.update_bacth_qty("0", product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y");
                            totListener.updateTotal();
                        }
                    } else {
                            if (weighingItem.equals("Y")) {
                                String qty = product_list.get(position).getBatchQty();

                                if (!qty.equals(".") && !qty.equals("") && Double.parseDouble(qty) != 0) {
                                    ReturnBatchLMDDataTableAdapter.update_bacth_qty(String.valueOf(product_list.get(position).getBatchQty()), product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y");
                                    totListener.updateTotalDecimal();
                                    }
                            } else {
                                if (!isNumberValid(strText)) {
                                    etLiQty.setText("0");
                                    int pos = etLiQty.getText().length();
                                    etLiQty.setSelection(pos);
                                    product_list.get(position).setBatchQty("0");
                                    ReturnBatchLMDDataTableAdapter.update_bacth_qty("0", product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y");
                                    totListener.updateTotal();
                                } else {
                                    if (Integer.parseInt(product_list.get(position).getBatchQty()) != 0) {
                                        ReturnBatchLMDDataTableAdapter.update_bacth_qty(String.valueOf(product_list.get(position).getBatchQty()), product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y");
                                        totListener.updateTotal();
                                    }
                                }
                            }
                    }


                }
            }
            } catch (Exception ex) {
                ex.printStackTrace();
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
    public double calculatePicQty() {
        double Total = 0;
        try {
            for (int i = 0; i < product_list.size(); i++) {

                Total = Total + Double.parseDouble(product_list.get(i).getBatchQty());
            }

        } catch (Exception e) {
        }
        return Total;
    }
    public int calculateTotalPicQty() {
        int Total = 0;
        try {
            for (int i = 0; i < product_list.size(); i++) {

                Total = Total + Integer.parseInt(product_list.get(i).getBatchQty());
            }

        } catch (Exception e) {
        }
        return Total;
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
    public double calculateTotalPicQtyDouble(int pos) {
        double Total = 0;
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
