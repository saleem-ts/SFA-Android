package com.product.sfa.inventory.V2VTRANSFER.TransferIn.TRINBatch;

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
import com.product.sfa.inventory.VanToVanTransfer.batch.BatchTotal;
import com.product.sfa.inventory.VanToVanTransfer.batch.TROUTBatchArrayList;
import com.product.sfa.inventory.loadin.loadindetails.DecimalDigitsInputFilter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class TransferInBatchAdapter extends RecyclerView.Adapter<TransferInBatchAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{


    private Context cContext;
    private ArrayList<TROUTBatchArrayList> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String weighingItem;
    String status="",VanToVanFlag;
    String reqQty,totalQtyD,totalQty;
    String reasonId;


    public TransferInBatchAdapter(Context cContext, ArrayList<TROUTBatchArrayList> batch_list, String weighingItem, String status, String VanToVanFlag, String reasonId) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.weighingItem = weighingItem;
        this.status = status;
        this.VanToVanFlag = VanToVanFlag;
        this.reasonId = reasonId;
//        this.reqQty = reqQty;
//        this.totalQtyD = totalQtyD;
//        this.totalQty = totalQty;
        this.totListener =  (BatchTotal) cContext;

    }

    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.transferin_batch_adapter_new, parent, false);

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

            final TROUTBatchArrayList model = batch_list.get(position);
            holder.tvBatchDate.setText(model.getBatch_Code());
            holder.tvBatchCode.setText(model.getBatch_Date());
            holder.tvUom.setText(model.getBatch_Uom());
            holder.baluom.setText(model.getBatch_Uom());
            holder.tvUomQty.setText(model.getSysQty());
            holder.etAdjQty.setText(model.getAdjQty());
        holder.etLiQty.setText(model.getLiQty());
        holder.tvLiQty.setText(model.getLiQty());
                        int pos = holder.etLiQty.getText().length();
                        holder.etLiQty.setSelection(pos);

        if(status.equals("RC")||status.equals("RM")||status.equals("SR")){
            holder.etLiQty.setVisibility(View.INVISIBLE);
            holder.rlLiPlus.setVisibility(View.INVISIBLE);
            holder.rlLiMinus.setVisibility(View.INVISIBLE);
        }
        else{

            holder.tvLiQty.setVisibility(View.INVISIBLE);
        }

        if (weighingItem.equals("Y")){ // Allow decimals
            holder.etLiQty.setInputType(
                    InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL
            );
            holder.etLiQty.setFilters(new InputFilter[]{
                    new DecimalDigitsInputFilter(true, Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
            });

//            holder.etLiQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
//            holder.etLiQty.setFilters(new InputFilter[]{(InputFilter) new DecimalDigitsInputFilter(true)});
        } else {
            // Only integers
            holder.etLiQty.setInputType(
                    InputType.TYPE_CLASS_NUMBER
            );
            holder.etLiQty.setFilters(new InputFilter[]{
                    new InputFilter.LengthFilter(10),
                    new DecimalDigitsInputFilter(false,0)
            });

//            holder.etLiQty.setInputType(InputType.TYPE_CLASS_NUMBER);
//            holder.etLiQty.setFilters(new InputFilter[]{(InputFilter) new DecimalDigitsInputFilter(false)});
        }



            holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etLiQty.clearFocus();
                    if (holder.etLiQty.getText().length() > 0) {
                           if (weighingItem.equals("Y")){
                               if (!holder.etLiQty.getText().toString().equals(".")){
                               double val = Double.parseDouble(holder.etLiQty.getText().toString());
                               val = val + 1;
                               if (Double.parseDouble(model.getSysQty()) >= val) {

//                                   double val = Double.parseDouble(holder.etLiQty.getText().toString());
//                                   val = val + 1;
                                   holder.etLiQty.setText(String.valueOf(val));
                                   double Value = Double.parseDouble(model.getSysQty()) - val;
                                   holder.etAdjQty.setText(String.valueOf(Value));
                                   batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                   batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                                   isEditing = false;
                                   totListener.updateTotalDecimal();
                               }}
                           }
                           else {
                               int val = Integer.parseInt(holder.etLiQty.getText().toString());
                               val = val + 1;
                               if (Integer.parseInt(model.getSysQty()) >=val) {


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
                      //  holder.etLiQty.setText(String.valueOf(0));
                        if (weighingItem.equals("Y")){
                            double val = 0;
                            val = val + 1;
                            if (Double.parseDouble(model.getSysQty()) >= val) {

//                                   double val = Double.parseDouble(holder.etLiQty.getText().toString());
//                                   val = val + 1;
                                holder.etLiQty.setText(String.valueOf(val));
                                double Value = Double.parseDouble(model.getSysQty()) - val;
                                holder.etAdjQty.setText(String.valueOf(Value));
                                batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                                isEditing = false;
                                totListener.updateTotalDecimal();
                            }
                        }
                        else {
                            int val = Integer.parseInt(holder.etLiQty.getText().toString());
                            val = val + 1;
                            if (Integer.parseInt(model.getSysQty()) >= val ) {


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
            });

            holder.rlLiMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        holder.rlLiMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        holder.etLiQty.clearFocus();
                            if (!holder.etLiQty.getText().toString().equals("")) {
                               if (weighingItem.equals("Y")) {
                                   if (!holder.etLiQty.getText().toString().equals(".")){
                                       if (Double.parseDouble(holder.etLiQty.getText().toString()) != 0) {
                                           double val = Double.parseDouble(holder.etLiQty.getText().toString());
                                           val = val - 1;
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
                                       }
                               }
                               }else
                               {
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
            holder.etLiQty.setSelection(holder.etLiQty.getText().length());

        } catch (Exception ex) {
            ex.printStackTrace();

        }

    }
    @Override
    public int getItemCount() {
        return batch_list.size();
    }

    public boolean isNumberValid(String number) {
       // return number.matches("^(?:-?\\d+(?:\\.\\d*)?)$");
       // return number.matches("^-?(?:\\d+(?:\\.\\d+)?|\\.\\d+|\\.)$");
        return number.matches("^-?(?:\\d+(?:\\.\\d*)?|\\.\\d+|\\.)$");
        // return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$");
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

        EditText etLiQty;
        TextView etAdjQty,tvLiQty,baluom;
        // RelativeLayout rlCustomerItems;
        RelativeLayout rlAdjPlus,rlLiPlus,rlAdjMinus,rlLiMinus;

        public CustomTextWatcher textWatcher;

        public ViewHolderCustomer(@NonNull View itemView, CustomTextWatcher watcher) {
            super(itemView);
            //  rlCustomerItems= itemView.findViewById(R.id.rl_customer_profile_adapter);
            tvBatchCode = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            ivMinus = itemView.findViewById(R.id.iv_minus_case_sales_adapter1);
            ivPlus = itemView.findViewById(R.id.iv_plus_case_sales_adapter);
            tvUom = itemView.findViewById(R.id.tv_cs_price_sales_adapter);
            //tvPcPrice = itemView.findViewById(R.id.tv_pc_val);
            tvUomQty = itemView.findViewById(R.id.tv_cs_price_value_return_adapter_adapter);
            rlAdjPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter1);
            rlLiPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
            rlLiMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
            rlAdjMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter);
            etLiQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
            tvLiQty = itemView.findViewById(R.id.tv_adj_csqty_sales_adapter1);
            etAdjQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter);
            baluom = itemView.findViewById(R.id.baluom);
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

    public void updateList(ArrayList<TROUTBatchArrayList> list) {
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
         TextView etLiQty;
        EditText etPieceQty;
        int etVal;

        public void updatePosition(int position, String tvFlag, int listPosition, EditText etPieceQty, TextView tvAdjQty,TextView etLiQty ) {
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

                    {
                        if (strText.equals(".")){

                        }
                        else
                        batch_list.get(position).setLiQty(strText);
                        if (batch_list.get(position).getLiQty().equals("")) {
                            batch_list.get(position).setLiQty("0");
                            batch_list.get(position).setAdjQty(batch_list.get(position).getSysQty());
                            etLiQty.setText(batch_list.get(position).getSysQty());
                            if (weighingItem.equals("Y"))
                            totListener.updateTotalDecimal();
                            else
                                totListener.updateTotal();
                        }
                        else {
                            if (!isNumberValid(strText)) {
                                etLiQty.setText("0");
                                batch_list.get(position).setLiQty("0");
                                notifyItemChanged(position);
                                if (weighingItem.equals("Y"))
                                    totListener.updateTotalDecimal();
                                else
                                    totListener.updateTotal();
                            } else {
                                if (weighingItem.equals("Y")){
                                    if (strText .equals(".")){

                                    }
                                    else{
                                        if (Double.parseDouble(batch_list.get(position).getLiQty()) != 0  ) {
                                            if (Double.parseDouble(batch_list.get(position).getSysQty()) < Double.parseDouble(batch_list.get(position).getLiQty())) {
                                                batch_list.get(position).setLiQty(batch_list.get(position).getSysQty());
                                                //tvAdjQty.setText(batch_list.get(position).getAdjQty());
                                                //etPieceQty.setText(batch_list.get(position).getSysQty());
                                                batch_list.get(position).setAdjQty(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f", Double.parseDouble("0.0")));

                                                etLiQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f", Double.parseDouble("0.0")));
                                                notifyItemChanged(position);
                                                totListener.updateTotalDecimal();
                                            } else if (Double.parseDouble(batch_list.get(position).getSysQty()) == Double.parseDouble(batch_list.get(position).getLiQty())) {
                                                batch_list.get(position).setAdjQty(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f", Double.parseDouble("0.0")));
                                                etLiQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f", Double.parseDouble("0.0")));
                                                notifyItemChanged(position);
                                                totListener.updateTotalDecimal();
                                            } else if (Double.parseDouble(batch_list.get(position).getSysQty()) >= Double.parseDouble(batch_list.get(position).getLiQty())) {
                                                double adjVal = Double.parseDouble(batch_list.get(position).getSysQty()) - Double.parseDouble(batch_list.get(position).getLiQty());
                                                batch_list.get(position).setAdjQty(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f", (adjVal)));
                                                etLiQty.setText(batch_list.get(position).getAdjQty());
                                                notifyItemChanged(position);
                                                totListener.updateTotalDecimal();
                                            }
                                        }
                                        else {
                                            // etPieceQty.setText(batch_list.get(position).getSysQty());
                                            batch_list.get(position).setAdjQty(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f", Double.parseDouble("0.0")));
                                            etLiQty.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f", Double.parseDouble("0.0")));
                                            notifyItemChanged(position);
                                            totListener.updateTotalDecimal();
                                            //tvAdjQty.setText(batch_list.get(position).getHQty());
                                        }
                                    }
                                }
                                else
                                {
                                    if (Integer.parseInt(batch_list.get(position).getLiQty()) != 0) {
                                        if (Integer.parseInt(batch_list.get(position).getSysQty()) < Integer.parseInt(batch_list.get(position).getLiQty())) {
                                            batch_list.get(position).setLiQty(batch_list.get(position).getSysQty());
                                            //tvAdjQty.setText(batch_list.get(position).getAdjQty());
                                            //etPieceQty.setText(batch_list.get(position).getSysQty());
                                            batch_list.get(position).setAdjQty("0");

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
                                    }
                                    else {
                                        // etPieceQty.setText(batch_list.get(position).getSysQty());
                                        batch_list.get(position).setAdjQty("0");
                                        etLiQty.setText("0");
                                        notifyItemChanged(position);
                                        totListener.updateTotal();
                                        //tvAdjQty.setText(batch_list.get(position).getHQty());
                                    }
                                }
                            }
                        }


                    }


                }
            }
            catch (Exception e){
                showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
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
            for (int i = 0; i < batch_list.size(); i++) {

                Total = Total + Double.parseDouble(batch_list.get(i).getLiQty());
            }

        }  catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
        return Total;
    }
}

