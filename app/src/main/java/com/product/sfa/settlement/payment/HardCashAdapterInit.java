package com.product.sfa.settlement.payment;



import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.settlement.arcollection.ArCollectionSettlementArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;

import net.cachapa.expandablelayout.ExpandableLayout;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;


public class HardCashAdapterInit extends RecyclerView.Adapter<HardCashAdapterInit.ViewHolderItem> {

    private Context cContext;
    private ArrayList<HcCurrencyModel>currencyList;
    public ArHardCashListener listener;
    Boolean isEditing = false;


    public HardCashAdapterInit(Context cContext, ArrayList<HcCurrencyModel> currencyList) {
        this.cContext = cContext;
        this.currencyList = currencyList;
        this.listener = (ArHardCashListener) cContext;
    }

    public HardCashAdapterInit.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.hard_cash_adapter, parent, false);
        return new HardCashAdapterInit.ViewHolderItem(view, new CustomTextWatcher(), cContext);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }
    public void showSoftKeyboard(View view) {
        if (view.requestFocus()) {
            InputMethodManager imm = (InputMethodManager)
                    cContext.getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.showSoftInput(view, InputMethodManager.SHOW_IMPLICIT);
        }
    }
    public void onBindViewHolder(HardCashAdapterInit.@NonNull ViewHolderItem holder, int position) {

        final HcCurrencyModel model = currencyList.get(position);

        holder.tvHcCurrency.setText(model.getHcCurrency());
        holder.tvHcAmt.setText(model.getHcAmt());
        holder.tvHcVariance.setText(model.getHcVariance());
        holder.cvHardCash.setAlpha(0.5f);
        holder.tvHcVariance.setAlpha(0.5f);

        if(StartEndDayProcessSharedPref.getDecimalcount().equals("2")) {
            holder.tvHcEnteredValue.setText("0.00");

        }
        else {
            holder.tvHcEnteredValue.setText("0.000");
            //etPayableAmt.setText("0.000");
        }

        // holder.tvBaseCurrency.setText("("+model.getBaseCurrencyValue()+")");
        holder.tvBaseCurrency.setText("("+String.format(Locale.US,"%,."+ model.getDecimalCount()+"f",Double.parseDouble(model.getBaseCurrencyValue()))+")");

        holder.tvCoversionFactor.setText("(1"+model.getHcCurrency() + "="+model.getConversionFactor()+LoginSharedPref.getBaseCurrency()+")");
//        holder.tvHcEnteredValue.setOnClickListener(v -> {
//            holder.etHcAmt.requestFocus();
//            showSoftKeyboard(holder.etHcAmt);
//            //amount.setVisibility(View.GONE);
//            //amount.setEnabled(false);
//            //etPayableAmt.setSelection(etPayableAmt.getText().length());
//
//        });
//
//        holder.etHcAmt.setOnFocusChangeListener(new View.OnFocusChangeListener() {
//            @Override
//            public void onFocusChange(View view, boolean b) {
//                if (b) {
//                    holder.textWatcher.updatePosition(position, "case",Integer.parseInt(model.getIndex()), holder.etHcAmt, holder.tvHcAmt,holder.tvHcVariance,holder.tvHcEnteredValue);
//                    holder.etHcAmt.addTextChangedListener(holder.textWatcher);
//                    isEditing = true;
//                } else {
//                    holder.etHcAmt.removeTextChangedListener(holder.textWatcher);
//                    isEditing = false;
//                }
//
//            }
//        });
//


    }



    @Override
    public int getItemCount() {
        return currencyList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvHcCurrency, tvHcAmt,tvHcEnteredValue, tvHcVariance,tvBaseCurrency,tvCoversionFactor;
        EditText etHcAmt;
        CardView cvHardCash;
        public HardCashAdapterInit.CustomTextWatcher textWatcher;
        public ViewHolderItem(@NonNull View itemView,CustomTextWatcher watcher, Context context) {
            super(itemView);

            tvHcCurrency = itemView.findViewById(R.id.tv_hc_currency);
            tvHcAmt = itemView.findViewById(R.id.tv_hc_amnt_payment);
            etHcAmt = itemView.findViewById(R.id.et_hc_cash_payment);
            tvHcEnteredValue = itemView.findViewById(R.id.tv_hc_amount);
            tvHcVariance = itemView.findViewById(R.id.tv_hc_variance_Amt);
            tvBaseCurrency = itemView.findViewById(R.id.tv_base_currency_value);
            tvCoversionFactor= itemView.findViewById(R.id.tv_base_currency_conversion);
            cvHardCash= itemView.findViewById(R.id.cv_hc_cash);
            this.textWatcher = watcher;


        }


    }

    public void updateList(ArrayList<HcCurrencyModel> list) {
        currencyList = list;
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
        private TextView tvHcAmt,tvVariance,tvEnteredValue;
        private EditText etHcAmt;
        int etVal;

        public void updatePosition(int position, String tvFlag, int listPosition, EditText etHcAmt, TextView tvHcAmt,TextView tvVariance,TextView tvEnteredValue ) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            this.tvHcAmt = tvHcAmt;
            this.etHcAmt = etHcAmt;
            this.tvVariance = tvVariance;
            this.tvEnteredValue = tvEnteredValue;

        }

        @Override
        public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

        }

        @Override
        public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            if(StartEndDayProcessSharedPref.getDecimalcount().equals("2")) {
                tvEnteredValue.setText(addCurrencySign(charSequence.toString()));
            }
            else {
                tvEnteredValue.setText(addCurrencySignfor3decimalplaces(charSequence.toString()));
            }
            if (!(tvEnteredValue.getText().toString().equals(""))) {
                String test = tvEnteredValue.toString();
                char first = test.charAt(0);
                if (tvEnteredValue.getText().length() != 0) {
                    if (String.valueOf(first).equals(".")) {
                        etHcAmt.setError(cContext.getResources().getString(R.string.Amount_should_start_with_a_digit));
                    } else {
//                            double enteredValue = Double.parseDouble(amount.getText().toString());
//                                if (enteredValue > Double.parseDouble(tvTotalCash.getText().toString().trim())) {
//                                // customToastCall("Amount cannot be higher than total amount to pay", false, 0);
//                                etReceivedCash.setError("Enter correct amount");
//                            } else {
//                                //resetAllocatedAmt();
//                                //allocateAmountsToInvoices(Double.parseDouble(amount.getText().toString()));
//                            }
                        // ar_adapter.notifyDataSetChanged();
                    }

                }
            }
        }

        @Override
        public void afterTextChanged(Editable editable) {
            strText = editable.toString().trim();



            Double variance = 0.00;
            if(etHcAmt.getText().toString().equals("")){
//                    variance = Double.parseDouble(tvOnlinePayment.getText().toString());
                variance = Double.parseDouble(tvHcAmt.getText().toString());
            }
            else {
//                    variance = Double.parseDouble(tvOnlinePayment.getText().toString()) - Double.parseDouble(amountOP.getText().toString());
                variance = Double.parseDouble(tvHcAmt.getText().toString()) - Double.parseDouble(tvEnteredValue.getText().toString());
            }
            currencyList.get(listPosition).setHcEnteredAmt(tvEnteredValue.getText().toString());
            currencyList.get(listPosition).setHcVariance(String.valueOf(variance));
            tvVariance.setText(String.format(Locale.US,"%,."+ currencyList.get(listPosition).getDecimalCount()+"f",variance));
            listener.checkVariance();
            //   tvVariance.setText(String.valueOf(variance));
//            onlinePay1= String.valueOf(variance);
////                }
//            tvVarianceAmtOP.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",variance));
//            Stvonlinepayvariance= String.valueOf(variance).trim();

//            try {
//
//
//                Double totalvariance = Double.parseDouble(getTotalVariance());
//                if (totalvariance > Double.parseDouble(LoginSharedPref.getrot_SetlmntVarLimit())) {
//                    btnConfirm.setText(R.string.send_for_approval);
//                    settpending=1;
//                } else {
//                    settpending=0;
//                    btnConfirm.setText(R.string.confirm);
//                }
//            }
//            catch (Exception ex)
//            {
//                settpending=0;
//                btnConfirm.setText(R.string.confirm);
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

    private String addCurrencySignfor3decimalplaces(String digits) {

        int minussign = 0;
        String string = ""; // Your currency
        if (digits.toString().contains("-")) {
            digits = digits.toString().replace("-", "");
            minussign = 1;

        }


        if (digits.length() == 0) {
            string += "0.000";

        }
        // Amount length greater than 2 means we need to add a decimal point
        if (digits.length() > 3) {
            String pound = digits.substring(0, digits.length() - 3); // Pound
            // part
            String pence = digits.substring(digits.length() - 3); // Pence part
            string += pound + "." + pence;
        } else if (digits.length() == 1) {
            string += "0.00" + digits;
            Log.d("TextWatcher", "length 1 " + string);
        } else if (digits.length() == 2) {
            string += "0.0" + digits;
            Log.d("TextWatcher", "length 2 " + string);
        }
        else if (digits.length() == 3) {
            string += "0." + digits;
            Log.d("TextWatcher", "length 3 " + string);
        }


        if (minussign == 1) {
            string = "-" + string;
        }
        return string;
    }



    private String addCurrencySign(String digits) {

        int minussign=0;
        String string = ""; // Your currency
        if(digits.toString().contains("-"))
        {
            digits= digits.toString().replace("-","");
            minussign=1;
        }

        if (digits.length() == 0) {

            string += "0.00";


        }
        // Amount length greater than 2 means we need to add a decimal point
        if (digits.length() > 2) {
            String pound = digits.substring(0, digits.length() - 2); // Pound
            // part
            String pence = digits.substring(digits.length() - 2); // Pence part
            string += pound + "." + pence;
        } else if (digits.length() == 1) {
            string += "0.0" + digits;
            Log.d("TextWatcher", "length 1 " + string);
        } else if (digits.length() == 2) {
            string += "0." + digits;
            Log.d("TextWatcher", "length 2 " + string);
        }


        if( minussign==1)
        {
            string="-"+string;
        }
        return string;
    }

}
