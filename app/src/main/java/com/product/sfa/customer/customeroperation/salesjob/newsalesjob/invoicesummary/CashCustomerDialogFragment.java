package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;

import androidx.fragment.app.FragmentTransaction;

import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;

import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CurrencyModel;
import com.product.sfa.utils.sqlite.adapter.master.CurrencyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.screenTextSize;
//Delivery
public class CashCustomerDialogFragment extends DialogFragmentChild implements  CustomAlertDialogOld.OnAlertButtonClickListeners{
    private Button btnConfirm, btnCancel;
    TextView tvCustomer,tvTotal,tvTotalAmount,tvAmount,etAmount,amount,tvSelectedCurrency,tvEquvAmtText,tvConversionFactor,tvEqviAmt;
    RelativeLayout rlCashCustomer;
    View view;
    String total,customer_id,paymentType;
    CustomerDataModel cusData;
    private final ArrayList<ArCollectionArrayList> item_list_AR = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    LanguageManager languageManager;
    String samount;
    Context mContext;
    Spinner spCurrency;
    ArrayList<SpinnerDataModel> spinnerCurrencyList;
    SpinnerAdapter spinnerCurrency;
    String currency="";
    CurrencyModel currencyData;
    double aedAmount=0.0;

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        languageManager = new LanguageManager(mContext);


    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }

    private void clearDataAR() {
        item_list_AR.clear();
    }

    private void getCustomerDataAR() {
        try {
            clearDataAR();
            for (int i = 0; i < masterList.size(); i++) {
                ArCollectionArrayList model = new ArCollectionArrayList();
                model.setInvoiceID(masterList.get(i).getInvId());
                model.setInvoiceNo(masterList.get(i).getInvNumber());
                model.setInvAmount(masterList.get(i).getInvTotalAmt());
                model.setBalAmount(masterList.get(i).getInvBalance());
                model.setAllocatedAmount("0");
                model.setDate(masterList.get(i).getDate());
                item_list_AR.add(model);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void getCustomerARDataFromDB(String cusID) {
        masterList.clear();
        masterList = ARCollectionTableMasterAdapter.getARMasterData(cusID);
        getCustomerDataAR();
        if (masterList.isEmpty()) {
            //customAlertDialog("", "No Collection Data available for this customer", "OK", "", null, "Nodata");
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_cash_customer, container, false);
        ARCollectionTableMasterAdapter.init(mContext);
        CustomerTableAdapter.init(mContext);
        CurrencyTableAdapter.init(mContext);
        new DismissKeyboard(getActivity(), view.findViewById(R.id.rl_cash_customer));
        Bundle bundle = getArguments();
        try {
            total = bundle.getString("total", "");
            customer_id = bundle.getString("customer_id", "");
            paymentType = bundle.getString("paymentType", paymentType);

            tvSelectedCurrency = view.findViewById(R.id.tv_selected_currency_value);
            tvEquvAmtText = view.findViewById(R.id.tv_equi_amt_in_aed);
            tvConversionFactor = view.findViewById(R.id.tv_conversion_value);
            tvEqviAmt = view.findViewById(R.id.tv_equi_amt_in_aed_value);
            btnCancel = view.findViewById(R.id.btn_cancel_cash_customer);
            btnConfirm = view.findViewById(R.id.btn_confirm_cash_customer);
            tvCustomer = view.findViewById(R.id.tv_customer_cash_customer);
            tvTotal = view.findViewById(R.id.tv_total_cash_customer);
            tvTotalAmount = view.findViewById(R.id.tv_total_amount_cash_customer);
            tvAmount = view.findViewById(R.id.tv_amount_cash_customer);
            rlCashCustomer = view.findViewById(R.id.rl_cash_customer);
            etAmount = view.findViewById(R.id.et_amount_cash_customer);
            amount = view.findViewById(R.id.amount_ar_detail);
            spCurrency = view.findViewById(R.id.sp_currency);
            spinnerCurrencyList = new ArrayList<>();
            // getCustomerARDataFromDB(customer_id);

            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            currency = CustomerTableAdapter.getCurrency(customer_id);
            //multiple currency setting is given as static in lmd route
            if (LoginSharedPref.getBaseCurrency().equals(currency) && cusData.getRcs_EnableMultipleCurrencySL().equals("N")) {
                tvSelectedCurrency.setVisibility(View.GONE);
                tvEqviAmt.setVisibility(View.GONE);
                tvEquvAmtText.setVisibility(View.GONE);
                tvConversionFactor.setVisibility(View.GONE);
            } else {
                tvSelectedCurrency.setVisibility(View.VISIBLE);
                tvEqviAmt.setVisibility(View.VISIBLE);
                tvEquvAmtText.setVisibility(View.GONE);
                tvConversionFactor.setVisibility(View.VISIBLE);
            }

            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            if (cusData.getRcs_CusType().equals("TC")) {
                amount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                tvCustomer.setText(getResources().getString(R.string.TC_Customer));
            } else {
                tvCustomer.setText(getResources().getString(R.string.cash_customer));
                if (Double.parseDouble(total) < 0) {
                    //  amount.setText("-" + String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble("0")));
//            amount.setText("-0.00");
                } else {
                    amount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble("0")));
                }
            }
//        etAmount.requestFocus();
//        showSoftKeyboard(etAmount);
            fontSizeAssign(screenTextSize);
            StartDayFunction();
            setCurrencySpinner();

            if (Double.parseDouble(total) == 0.0) {
                InvoiceSummaryCommentDialogFragment newDialogFragment = new InvoiceSummaryCommentDialogFragment();
                Bundle bundle1 = new Bundle();
                bundle1.putString("amount", "0");
                bundle1.putString("isImageSet", "N");
                bundle1.putString("paymentType", paymentType);
                newDialogFragment.setArguments(bundle1);
                FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                newDialogFragment.show(transaction, "New_Dialog_Fragment");
                dismiss();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

        return view;

    }
    private void setCurrencySpinner() {
        try {
            currency = CustomerTableAdapter.getCurrency(customer_id);

            ArrayList<CurrencyModel> currencylist = CurrencyTableAdapter.getAllCurrrency();
            spinnerCurrencyList.clear();

            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(LoginSharedPref.getBaseCurrency());
            spinnerCurrencyList.add(dataModel);
            // if(!LoginSharedPref.getBaseCurrency().equals(currency)) {
            if (!LoginSharedPref.getBaseCurrency().equals(currency) && cusData.getRcs_EnableMultipleCurrencySL().equals("Y")) {
                for (int i = 0; i < currencylist.size(); i++) {
                    SpinnerDataModel model = new SpinnerDataModel();
//                if (i == 0) {
//                    model.setName(LoginSharedPref.getBaseCurrency());
//                    model.setId(String.valueOf(i));
//                } else {

                    if (!currencylist.get(i).getCurrencyCode().equals(LoginSharedPref.getBaseCurrency())) {
                        model.setName(currencylist.get(i).getCurrencyCode());
                        model.setId(String.valueOf(i));
                    } else {
                        continue;
                    }

//                }
                    spinnerCurrencyList.add(model);
                    //}
                }
            }


            spinnerCurrency = new SpinnerAdapter(getContext(), spinnerCurrencyList);
            spCurrency.setAdapter(spinnerCurrency);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }



    private String addCurrencySign(String digits) {

        int minussign=0;
        String string = ""; // Your currency
        try {
            if (digits.toString().contains("-")) {
                digits = digits.toString().replace("-", "");
                minussign = 1;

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


            if (minussign == 1) {
                string = "-" + string;
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        return string;
    }



    private void fontSizeAssign(float i) {
        tvCustomer.setTextSize(i + 4);
        tvTotal.setTextSize(i + 2);
        tvTotalAmount.setTextSize(i + 2);
        tvAmount.setTextSize(i + 2);
        etAmount.setTextSize(i + 2);
    }

    public void showSoftKeyboard(View view) {
        if (view.requestFocus()) {
            InputMethodManager imm = (InputMethodManager)
                    mContext.getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.showSoftInput(view, InputMethodManager.SHOW_IMPLICIT);
        }
    }


    private int getInvoiceCount() {
        if (item_list_AR.size() > 0) {
            double total = 0.0;
            int count=0;
            for (int i = 0; i < item_list_AR.size(); i++) {
                total =0.0;
                total = Double.parseDouble(item_list_AR.get(i).getBalAmount());
                if(total!=0)
                {
                    count=count+1;
                }

            }
            return count;
        } else {
            return 0;
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void StartDayFunction() {
        setTotalAmt();
        try {

//        tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency()+" "+ String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(total)));
//        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
//        if (cusData.getRcs_CusType().equals("TC")) {
//            etAmount.setEnabled(true);
//            amount.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00));
//            samount=(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00));
//
//        }
//        else
//        {
//            amount.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(total)));
//            samount=(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00));
//
//            etAmount.setEnabled(false);
//        }
            btnConfirm.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

                    double d1 = Double.parseDouble(samount.trim());
                    double d2 = Double.parseDouble(total);
                    if (cusData.getRcs_CusType().equals("TC")) {

//                        int InvCount=0;
//                        InvCount=Integer.parseInt(cusData.getRcs_NoOfInvoice());
//                        int count=getInvoiceCount();
//                        if(count>InvCount)
//                        {
//                            return;
//                        }
                        InvoiceSummaryCommentDialogFragment newDialogFragment = new InvoiceSummaryCommentDialogFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("amount", samount.trim());
                        bundle.putString("isImageSet", "Y");
                        bundle.putString("paymentType", paymentType);

                        if (!spinnerCurrencyList.get(spCurrency.getSelectedItemPosition()).getName().equals(LoginSharedPref.getBaseCurrency())) {
                            bundle.putString("transaction_currency", "");
                            bundle.putString("transaction_amt", "");
                        } else {
                            bundle.putString("transaction_currency", spinnerCurrencyList.get(spCurrency.getSelectedItemPosition()).getName());
                            bundle.putString("transaction_amt", String.format(Locale.US, "%,." + currencyData.getDecimalPlaces() + "f", aedAmount));
                        }
                        newDialogFragment.setArguments(bundle);
                        FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                        newDialogFragment.show(transaction, "New_Dialog_Fragment");
                        dismiss();

                    } else {
                        if (samount.equals("")) {
                            amount.setError(getResources().getString(R.string.enter_amount));
                        } else if (!(Double.parseDouble(samount.trim()) == (Double.parseDouble(total)))) {
                            amount.setError(getResources().getString(R.string.enter_correct_amount));
                        } else {
                            InvoiceSummaryCommentDialogFragment newDialogFragment = new InvoiceSummaryCommentDialogFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("amount", samount.trim());
                            bundle.putString("isImageSet", "N");
                            bundle.putString("paymentType", paymentType);

                            if (!spinnerCurrencyList.get(spCurrency.getSelectedItemPosition()).getName().equals(LoginSharedPref.getBaseCurrency())) {

                                bundle.putString("transaction_currency", spinnerCurrencyList.get(spCurrency.getSelectedItemPosition()).getName());
                                bundle.putString("transaction_amt", String.format(Locale.US, "%,." + currencyData.getDecimalPlaces() + "f", aedAmount));
                            } else {
                                bundle.putString("transaction_currency", "");
                                bundle.putString("transaction_amt", "");
                            }
                            newDialogFragment.setArguments(bundle);
                            FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                            newDialogFragment.show(transaction, "New_Dialog_Fragment");
                            dismiss();
                        }
                    }
                }
            });

            btnCancel.setOnClickListener(v -> {
                dismiss();
            });

            amount.setOnClickListener(v -> {
                etAmount.requestFocus();
                showSoftKeyboard(etAmount);
                //amount.setVisibility(View.GONE);
                //amount.setEnabled(false);
                //etPayableAmt.setSelection(etPayableAmt.getText().length());

            });
            etAmount.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    //amount.setVisibility(View.VISIBLE);
                    //etPayableAmt.setSelection(etPayableAmt.getText().length());
                    //amount.setText(addCurrencySign(s.toString()));
                    // Toast.makeText(getApplicationContext(),"0", Toast.LENGTH_SHORT).show();
                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    amount.setText(addCurrencySign(s.toString()));

                }

                @Override
                public void afterTextChanged(Editable s) {


//                if (!(s.toString().equals(""))) {
//                    String test = s.toString();
//                    char first = test.charAt(0);
//                    if (s.length() != 0) {
//                        if (String.valueOf(first).equals(".")) {
//                            etPayableAmt.setError("Amount should start with a digit");
//                        } else {
//                            double enteredValue = Double.parseDouble(s.toString());
//                            if (enteredValue > getTotalBalance()) {
//                                // customToastCall("Amount cannot be higher than total amount to pay", false, 0);
//                                etPayableAmt.setError("Amount cannot be higher than total amount to pay");
//                            } else {
//                                resetAllocatedAmt();
//                                allocateAmountsToInvoices(Double.parseDouble(s.toString()));
//                            }
//                            // ar_adapter.notifyDataSetChanged();
//                        }
//
//                    }
//                }

                }
            });
            spCurrency.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    int pos = spCurrency.getSelectedItemPosition();

                    if (spinnerCurrencyList != null && !spinnerCurrencyList.isEmpty() &&
                            pos >= 0 && pos < spinnerCurrencyList.size()) {

                        SpinnerDataModel currency = spinnerCurrencyList.get(pos);
                        if (currency != null && currency.getName() != null) {
                            convertToTransactionCurrency(currency.getName());
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), "No currency for this customer ", getResources().getString(R.string.ok), "", "");
                        }

                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), "No currency for this customer ", getResources().getString(R.string.ok), "", "");
                    }

//                convertToTransactionCurrency(spinnerCurrencyList.get(spCurrency.getSelectedItemPosition()).getName());


                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
    private void convertToTransactionCurrency(String currencyCode) {
        try {
            currencyData = CurrencyTableAdapter.getSingleCurrencyDetails(currencyCode);
            tvConversionFactor.setText("( " + currencyCode + " 1 = " + LoginSharedPref.getBaseCurrency() + " " + currencyData.getConversionValue() + " )");

// Step 1: Calculate AED
            aedAmount = Double.parseDouble(total) * Double.parseDouble(currencyData.getConversionValue());

// Step 2: Split into Dirhams and Fils
//        int dirhams = (int) aedAmount;
//        int fils = (int) Math.round((aedAmount - dirhams) * 100);

// Result
            //String result = dirhams + " Dirhams and " + fils + " Fils";
            // String finalAmount = dirhams + " " +currencyData.getLowerDeno() + " and "+ fils + " " + currencyData.getUpperDeno();
            //  tvTotalAmount.setText(finalAmount);
            tvSelectedCurrency.setText("( " + StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(total)) + " )");

            tvTotalAmount.setText(String.format(Locale.US, "%,." + currencyData.getDecimalPlaces() + "f", aedAmount));
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            if (cusData.getRcs_CusType().equals("TC") && paymentType.equals("CR")) {
                etAmount.setEnabled(true);
                amount.setText(String.format(Locale.US, "%." + currencyData.getDecimalPlaces() + "f", 0.00));

            } else {
                amount.setText(String.format(Locale.US, "%,." + currencyData.getDecimalPlaces() + "f", aedAmount));
                tvEqviAmt.setText("( " + StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(total)) + " )");
                etAmount.setEnabled(false);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private void setTotalAmt() {
        try {
            tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(total)));
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            if (cusData.getRcs_CusType().equals("TC")) {
                etAmount.setEnabled(true);
                amount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                samount = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));

            } else {
                amount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(total)));
                double totalValue = Double.parseDouble(total);

                samount = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalValue));

                etAmount.setEnabled(false);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}