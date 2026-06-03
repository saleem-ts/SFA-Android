package com.product.sfa.customer.customeroperation.customercoupon;


import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customerprofile.securityDeposit.SecurityDepositDetailActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialLeafArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.ReturnEmptyBottleApprovalTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesLeafCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesLeafTempCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesTempCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponItemMappingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerSalesQtyTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailCouponTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderCouponTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleTemTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RBCouponCountTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetInsSalesInvoiceTag;

public class SecurityDepositActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {
    ImageView ivBack;
    RelativeLayout rlTitle, rlBack;
    LinearLayout llCashType;
    RadioButton rBtnHardCash,rBtnPos,rBtnOnlinePay;
    TextView tvAmountCollected,tvSecurityAmount, tvActivityTitle, tvNoData,amount,
    tvBottles,tvCurrentStock,tvBottleReturn,tvBalanceDepositReturn,tvSalesDeposit,bottleDetails;
    EditText etPayableAmt;
    View albView;
    Button btnConfirm;
    String resValue="";
    public ProgressBar progressBar;
    private LogFile logFile;
    Double totLineTotal =0.0;
    double securityDepoToCollect= 0;

    Animation fadeInAnimation;
    String formattedAmountToCollected,formattedSecurityAmount,couponid,formattedRBValue;
    String couponName,couponImage;
    String transaction_id,customer_id,payment_type = "HC",currentSecurity,amountToCollected,page,Qty,count;
    String availDeposit,RBstockValue,BottleCount,bottleReturnValue,balanceDepositReturn,depositValue,retEmpBtlVal;
    private ArrayList<SalesHeaderDataModel> item_header_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> item_list_sales = new ArrayList<>();
    private ArrayList<SerialArrayList> security_deposit_list = new ArrayList<SerialArrayList>();
    private SecurityDepositAdapter securityDepositAdapter;
    private RecyclerView rvSecurityDepositList;
    CustomerDataModel cusData;
    double  afterRetBal =0;
    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            CustomerVisitStatusTableAdapter.init(this);
            ReturnEmptyBottleApprovalTableAdapter.init(this);
            BookSalesLeafTempCustomerDetailsTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            SalesTransactionHeaderTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            ReturnEmptyBottleTemTableAdapter.init(this);
            ReturnEmptyBottleStockTableAdapter.init(this);
            ReturnEmptyBottleHeaderTableAdapter.init(this);
            ReturnEmptyBottleDetailTableAdapter.init(this);
            BookCustomerDetailsTableAdapter.init(this);
            RouteTableAdapter.init(this);
            BookSalesTempCustomerDetailsTableAdapter.init(this);
            BookSalesCustomerDetailsTableAdapter.init(this);
            BookSalesLeafCustomerDetailsTableAdapter.init(this);
            BookLeafCustomerDetailsTableAdapter.init(this);
            InvoiceHeaderCouponTableAdapter.init(this);
            InvoiceDetailCouponTableAdapter.init(this);
            InvoiceHeaderTableAdapter.init(this);
            InvoiceDetailTableAdapter.init(this);
            RBCouponCountTableAdapter.init(this);
            CouponItemMappingTableAdapter.init(this);
            CouponMasterTableAdapter.init(this);
            StockTableAdapter.init(this);
            CustomerSalesQtyTempTableAdapter.init(this);
            CouponSecurityHeaderTableAdapter.init(this);
            setContentView(R.layout.activity_security_deposit);
            cast();
            listeners();
            getIntentValues();
            initValuesToViews();
            initSecurityDepositRecyclerView();
            availDeposit = CouponSecurityHeaderTableAdapter.getCurrAvailableDeposit(customer_id);
            RBstockValue = CouponSecurityHeaderTableAdapter.getRBStockValue(customer_id);
            BottleCount = CouponSecurityHeaderTableAdapter.getTotCurrRBStockCount(customer_id);
            if (StartEndDayProcessSharedPref.getDecimalcount().equals("2")) {
                formattedAmountToCollected = String.format("%.2f", Double.parseDouble(amountToCollected));
                formattedSecurityAmount = String.format("%.2f", Double.parseDouble(availDeposit));
                formattedRBValue = String.format("%.2f", Double.parseDouble(RBstockValue));
                // amount.setText("0.00");
                amount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));

            } else {
                formattedAmountToCollected = String.format(Locale.US,"%.3f", Double.parseDouble(amountToCollected));
                formattedSecurityAmount = String.format(Locale.US,"%.3f", Double.parseDouble(availDeposit));
                formattedRBValue = String.format("%.3f", Double.parseDouble(RBstockValue));
                //amount.setText("0.000");
                amount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));

            }
            tvSecurityAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(formattedSecurityAmount)));
            tvCurrentStock.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(RBstockValue)));
            //  tvBottles.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",  Double.parseDouble(BottleCount)));
            tvBottleReturn.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(retEmpBtlVal)));

            // tvSecurityAmount.setText(formattedSecurityAmount);
            // tvCurrentStock.setText(RBstockValue);
            tvBottles.setText(BottleCount);
            //  tvBottleReturn.setText(retEmpBtlVal);
            double afterRetBal = Double.parseDouble(formattedSecurityAmount) - (Double.parseDouble(RBstockValue) - Double.parseDouble(retEmpBtlVal));
            tvBalanceDepositReturn.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (afterRetBal)));
            tvSalesDeposit.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (totLineTotal)));

            //  tvBalanceDepositReturn.setText(String.valueOf((afterRetBal)));

            //     tvSalesDeposit.setText(String.valueOf(totLineTotal));

//        double securityDepoToCollect =totLineTotal-afterRetBal;
//
//        tvAmountCollected.setText(String.valueOf(securityDepoToCollect));

            etPayableAmt.requestFocus();
            showSoftKeyboard(etPayableAmt);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    @Override
    protected void onResume() {
        super.onResume();
        try {
            securityDepoToCollect = 0;
            getDetailData();
            double afterRetBal = Double.parseDouble(formattedSecurityAmount) - (Double.parseDouble(RBstockValue) - Double.parseDouble(retEmpBtlVal));

            securityDepoToCollect = totLineTotal - afterRetBal;
            if (securityDepoToCollect <= 0) {
                tvAmountCollected.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble("0")));
                securityDepoToCollect = 0.0;
            } else {
                tvAmountCollected.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (securityDepoToCollect)));
            }
            tvBalanceDepositReturn.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (afterRetBal)));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

      //  tvBalanceDepositReturn.setText(String.valueOf((afterRetBal)));
    }
    @RequiresApi(api = Build.VERSION_CODES.M)
    public void showSoftKeyboard(View view) {
        if (view.requestFocus()) {
            InputMethodManager imm = (InputMethodManager)
                    getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.showSoftInput(view, InputMethodManager.SHOW_IMPLICIT);
        }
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

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            currentSecurity = getIntent().getStringExtra("currentSecurity");
            amountToCollected = getIntent().getStringExtra("amountToCollected");
            page = getIntent().getStringExtra("page");
            couponid = getIntent().getStringExtra("couponid");
            retEmpBtlVal = getIntent().getStringExtra("retEmpBtlVal");
            couponName = getIntent().getStringExtra("couponName");
            Qty = getIntent().getStringExtra("Qty");
            count = getIntent().getStringExtra("count");
            couponImage = getIntent().getStringExtra("couponImage");


        } else {
            throw new RuntimeException("No customerId has been send via intent");
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {

                int RBcount = Integer.parseInt(CouponSecurityHeaderTableAdapter.getTotCurrRBStockCount(customer_id));
                if (RBcount > 0) {
                    Intent intent = new Intent(SecurityDepositActivity.this, ReturnEmptyBottlesSalesActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("Qty", Qty);
                    intent.putExtra("couponid", couponid);
                    intent.putExtra("count", count);
                    intent.putExtra("couponName", couponName);
                    intent.putExtra("couponImage", couponImage);
                    intent.putExtra("isPage", "Sale");

                    startActivity(intent);
                    finish();
                } else {
                    Intent intent = new Intent(SecurityDepositActivity.this, CustomerLeafActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("Qty", Qty);
                    intent.putExtra("couponid", couponid);
                    intent.putExtra("count", count);
                    intent.putExtra("couponName", couponName);
                    intent.putExtra("couponImage", couponImage);
                    intent.putExtra("isPage", "Sale");

                    startActivity(intent);
                    finish();
                }

            });

            rBtnHardCash.setOnClickListener(v -> {
                if (rBtnHardCash.isChecked()) {
                    rBtnOnlinePay.setChecked(false);
                    rBtnPos.setChecked(false);
                    payment_type = "HC";
                }
            });

            rBtnOnlinePay.setOnClickListener(v -> {
                if (rBtnOnlinePay.isChecked()) {
                    rBtnPos.setChecked(false);
                    rBtnHardCash.setChecked(false);
                    payment_type = "OP";

                }
            });
            rBtnPos.setOnClickListener(v -> {
                if (rBtnPos.isChecked()) {
                    rBtnOnlinePay.setChecked(false);
                    rBtnHardCash.setChecked(false);
                    payment_type = "POS";

                }

            });
            amount.setOnClickListener(v -> {
                etPayableAmt.requestFocus();
                showSoftKeyboard(etPayableAmt);

            });
            etPayableAmt.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                    if (StartEndDayProcessSharedPref.getDecimalcount().equals("2")) {
                        amount.setText(addCurrencySign(s.toString()));
                    } else {
                        amount.setText(addCurrencySignfor3decimalplaces(s.toString()));
                    }
                    // amount.setText(addCurrencySign(s.toString()));
                    if (!(amount.getText().toString().equals(""))) {
                        String test = amount.toString();
                        char first = test.charAt(0);
                        if (amount.getText().length() != 0) {
                            if (String.valueOf(first).equals(".")) {
                                etPayableAmt.setError(getResources().getString(R.string.Amount_should_start_with_a_digit));
                            } else {
                                double enteredValue = Double.parseDouble(amount.getText().toString());
//                            if (enteredValue > getTotalBalance()) {
//                                // customToastCall("Amount cannot be higher than total amount to pay", false, 0);
//                                etPayableAmt.setError(getResources().getString(R.string.Amount_cannot_be_higher_than_total_amount_to_pay));
//                            } else {
//                                resetAllocatedAmt();
//                                allocateAmountsToInvoices(Double.parseDouble(amount.getText().toString()));
//                            }
                            }

                        }

                    }
                }

                @Override
                public void afterTextChanged(Editable s) {

                }
            });

            btnConfirm.setOnClickListener(view -> {
                double amount2 = Double.parseDouble((amount.getText().toString()));

                if (securityDepoToCollect < 0)
                    amount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble("0")));

                    //  amount.setText("0.0");
                else {
                    if (securityDepoToCollect == amount2)
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "confirm", null);
                    else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_enter_correct_amount), getResources().getString(R.string.ok), "", "", null);

                    }
                }

            });
            bottleDetails.setOnClickListener(view -> {
                Intent intent = new Intent(SecurityDepositActivity.this, SecurityDepositDetailActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("isPage", "isPage");

                startActivity(intent);
                //finish();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }



    private void initValuesToViews() {
        try {
            tvActivityTitle.setText(R.string.security_deposit);
            if (CustomerTableAdapter.getCouponPaymentSubTypes(customer_id).contains("OP") && LoginSharedPref.getRotSettlement().contains("OP")) {
                rBtnOnlinePay.setVisibility(View.VISIBLE);
            } else {
                rBtnOnlinePay.setVisibility(View.GONE);
            }
            if (CustomerTableAdapter.getCouponPaymentSubTypes(customer_id).contains("POS") && LoginSharedPref.getRotSettlement().contains("POS")) {
                rBtnPos.setVisibility(View.VISIBLE);
            } else {
                rBtnPos.setVisibility(View.GONE);
            }
            if (CustomerTableAdapter.getCouponPaymentSubTypes(customer_id).contains("HC") && LoginSharedPref.getRotSettlement().contains("HC")) {
                rBtnHardCash.setVisibility(View.VISIBLE);
                rBtnHardCash.setChecked(true);
                payment_type = "HC";

            } else {
                rBtnHardCash.setVisibility(View.GONE);
                rBtnHardCash.setChecked(false);
                if (CustomerTableAdapter.getCouponPaymentSubTypes(customer_id).contains("POS") && LoginSharedPref.getRotSettlement().contains("POS")) {
                    rBtnPos.setChecked(true);
                    rBtnOnlinePay.setChecked(false);
                    payment_type = "POS";
                } else if (CustomerTableAdapter.getCouponPaymentSubTypes(customer_id).contains("OP") && LoginSharedPref.getRotSettlement().contains("OP")) {
                    rBtnOnlinePay.setChecked(true);
                    rBtnPos.setChecked(false);
                    payment_type = "OP";
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }
    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            progressBar = new ProgressBar(this);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvSecurityAmount = findViewById(R.id.tv_security_amount);
            tvBottles = findViewById(R.id.tv_bottles);
            tvCurrentStock = findViewById(R.id.tv_current_stock_value);
            tvBottleReturn = findViewById(R.id.tv_bottle_return_value);
            tvBalanceDepositReturn = findViewById(R.id.tv_balance_deposit_return_value);
            tvSalesDeposit = findViewById(R.id.tv_security_deposit_value);
            etPayableAmt = findViewById(R.id.et_payable_amt);
            tvNoData = findViewById(R.id.tv_nodata_loadin_details);
            btnConfirm = findViewById(R.id.btn_confirm);
            tvAmountCollected = findViewById(R.id.tv_amount_collected);
            amount = findViewById(R.id.amount_collected);
            rBtnHardCash = findViewById(R.id.rbtn_hard_cash);
            rBtnPos = findViewById(R.id.rbtn_pos);
            rBtnOnlinePay = findViewById(R.id.rbtn_online_pay);
            llCashType = findViewById(R.id.ll_cash_type);
            bottleDetails = findViewById(R.id.tv_bottles_details);
            rvSecurityDepositList = findViewById(R.id.rv_items);
            rlTitle = albView.findViewById(R.id.rl_title);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
            if (logFile == null)
                logFile = new LogFile(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case GetInsSalesInvoiceTag: {
                    Log.d("VolleyResponse", response);
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    } else {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetInsSalesInvoiceJson, Constants.JSON_ARRAY_RESULT);
                        Log.d("ParsedResponse", Arrays.deepToString(res));
                        if (res.length > 0) {
                            try {
                                if (Integer.parseInt(res[0][0]) > 0) {
                                    ArrayList<SerialArrayList> dataSerial = new ArrayList<>();
                                    ArrayList<SerialLeafArrayList> dataSerialLeaf = new ArrayList<>();

                                    dataSerialLeaf = BookSalesLeafTempCustomerDetailsTableAdapter.getAllBookDetailsDataWithchecked();
                                    dataSerial = BookSalesTempCustomerDetailsTableAdapter.getAllBookDetailsDatawithchecked();
//                            BookSalesLeafCustomerDetailsTableAdapter.insertAllSerialLeaf(dataSerialLeaf);


                                    BookLeafCustomerDetailsTableAdapter.deletedata(dataSerialLeaf);
                                    //BookCustomerDetailsTableAdapter.deletedata(dataSerial);
                                    BookCustomerDetailsTableAdapter.deletedataNew();


                                    int pKey = 0;
                                    int OrderID = 0;
                                    SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
                                    chmodel.setTransactionID(transaction_id);
                                    chmodel.setCusId(customer_id);
                                    chmodel.setUsrId(LoginSharedPref.getUsrId());
                                    Double invamt1 = 0.0;
                                    String salnumber = "";

                                    item_header_list = SalesTransactionHeaderTableAdapter.getAllSalesHeaderData(transaction_id);
                                    for (int i = 0; i < item_header_list.size(); i++) {

                                        chmodel.setSaleNumber(item_header_list.get(i).getSaleNumber());
                                        salnumber = item_header_list.get(i).getSaleNumber();
                                        chmodel.setTotalSalesAmt(item_header_list.get(i).getTotalSalesAmt());
                                        chmodel.setPayment_type(item_header_list.get(i).getPayment_type());
                                        chmodel.setTotalSalesVatAmt(item_header_list.get(i).getTotalSalesVatAmt());
                                        chmodel.setTotalPaidAmt(item_header_list.get(i).getSubTotal());
                                        chmodel.setTotalInvoiceAmt(item_header_list.get(i).getSubTotal());
                                        invamt1 = item_header_list.get(i).getTotalInvoiceAmt();
                                        chmodel.setVat(0.00);
                                        chmodel.setSubTotal(item_header_list.get(i).getSubTotal());
                                        chmodel.setSubTotalWithoutDisc(item_header_list.get(i).getSubTotal());
                                    }

                                    pKey = InvoiceHeaderCouponTableAdapter.insertInvoiceHeader(chmodel);
                                    RouteTableAdapter.UpdateInvSequence();
                                    DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                                    String date = df.format(Calendar.getInstance().getTime());
//                            logFile.generateHeadLineLog("Invoice sequence number updation creation    Time: " + date);
//                            logFile.generateValueLog("inv seq updated");
                                    cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                                    Double TotDiscount = 0.0;
                                    if (pKey > 0) {
                                        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                                        long headerkey = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(transaction_id);
                                        item_list_sales.clear();
                                        item_list_sales = SalesTransactionDetailTableAdapter.getAllSalesDetails(String.valueOf(headerkey));
                                        for (int i = 0; i < item_list_sales.size(); i++) {
                                            //     SalesDetailDataModel model = new SalesDetailDataModel ();
                                            SalesDetailDataModel list = new SalesDetailDataModel();
                                            list.setCld_clr_id(String.valueOf(pKey));
                                            list.setCld_itm_id(item_list_sales.get(i).getCld_itm_id());
                                            list.setCasePrice(item_list_sales.get(i).getH_uom_price());
                                            list.setTransactionType(item_list_sales.get(i).getTransactionType());
                                            list.setPiecePrice(item_list_sales.get(i).getL_uom_price());
                                            list.setCaseQty(item_list_sales.get(i).getH_uom_qty());
                                            list.setPieceQty(item_list_sales.get(i).getL_uom_qty());
                                            list.setSelectedHigherUom(item_list_sales.get(i).getH_uom_id());
                                            list.setSelectedLowerUom(item_list_sales.get(i).getL_uom_id());
                                            list.setHigherUpc(item_list_sales.get(i).getH_uom_upc());
                                            list.setLowerUpc(item_list_sales.get(i).getL_uom_upc());
                                            list.setLineTotal(item_list_sales.get(i).getLineTotal());
                                            list.setOdd_TotalQty(item_list_sales.get(i).getOdd_TotalQty());
                                            list.setVatPercent(item_list_sales.get(i).getVatPercent());
                                            list.setDiscount(item_list_sales.get(i).getDiscount());
                                            list.setPrd_SecurityDepositAmount(item_list_sales.get(i).getPrd_SecurityDepositAmount());
                                            model.add(list);
                                        }
                                        InvoiceDetailCouponTableAdapter.insertAllSalesDetails(model);

                                        BookSalesLeafCustomerDetailsTableAdapter.insertAllSerialLeaf(dataSerialLeaf, String.valueOf(pKey));
                                        BookSalesCustomerDetailsTableAdapter.insertAllSerial(dataSerial, String.valueOf(pKey));


                                        //InvoiceHeaderTableAdapter.updateTotDsicount(pKey, TotDiscount);
//                                for (int i = 0; i < item_list.size(); i++) {
//
//                                    if (!item_list.get(i).getQty().equals("0")) {
//                                        ReturnEmptyBottleStockTableAdapter.insertReturnBottleStock(item_list.get(i).getPrd_ID(), item_list.get(i).getPrd_Name(),item_list.get(i).getPrdCode(), item_list.get(i).getQty());
//                                        int rbQty = Integer.parseInt(item_list.get(i).getRbCount());
//                                        int rtnQty = Integer.parseInt(item_list.get(i).getQty());
//                                        int netQty = rbQty - rtnQty;
//                                        RBCouponCountTableAdapter.update_Total_qty(item_list.get(i).getPrd_ID(),customer_id,String.valueOf(netQty));
//                                    }
//                                }

                                        BookSalesTempCustomerDetailsTableAdapter.deleteStockItemsData();
                                        BookSalesLeafTempCustomerDetailsTableAdapter.deleteStockItemsData();


                                        long headerkey1 = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(transaction_id);
                                        item_list_sales.clear();
                                        item_list_sales = SalesTransactionDetailTableAdapter.getAllSalesDetails(String.valueOf(headerkey1));
                                        for (int i = 0; i < item_list_sales.size(); i++) {
                                            if (!item_list_sales.get(i).getH_uom_qty().equals("0")) {
                                                StockTableAdapter.updateStockQty(Integer.parseInt(item_list_sales.get(i).getCld_itm_id()), Integer.parseInt(item_list_sales.get(i).getOdd_TotalQty()));
                                            }
                                        }
                                        if (progressBar.isShowing()) {
                                            progressBar.dismiss();
                                        }
                                        if (payment_type.equals("POS")) {
                                            Intent intent = new Intent(SecurityDepositActivity.this, CouponSecurityDepositPaymentActivity.class);
                                            intent.putExtra("amount", amount.getText());
                                            intent.putExtra("page", "redeem");
                                            startActivity(intent);
                                            finish();

                                        } else {
                                            Toast.makeText(this, getResources().getString(R.string.Coupon_Sales_has_been_done_successfully), Toast.LENGTH_SHORT).show();
                                        }
                                        finish();
//                                Intent intent = new Intent(this, CustomerCouponHomeActivity.class);
//                                intent.putExtra("transaction_id", transaction_id);
//                                intent.putExtra("customer_id", customer_id);
//                                startActivity(intent);

                                    }
                                } else {
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                    showAlertDialog(res[0][1], res[0][2],
                                            getResources().getString(R.string.ok), "", "", "");
                                }
                                //Toast.makeText(this, getResources().getString(R.string.Coupon_Sales_has_been_done_successfully), Toast.LENGTH_SHORT).show();
                                //finish();

                            } catch (Exception e) {
                                Log.e("Error", "Exception in processing response: " + e.getMessage());
                                e.printStackTrace();
                                if (logFile != null) {
                                    logFile.generateHeadLineLog(Constants.masterDataNotificationPHP);
                                    logFile.generateKeyValueLog("response", response);
                                    logFile.generateKeyValueLog("exception", e.toString());
                                }
                            }
                        } else {
                            Log.d("LoopCheck", "No data found in res array");
                        }
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }
                    break;
                }

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetInsSalesInvoiceTag:
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", "");
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.GetInsSalesInvoicePHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                break;

        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("confirm")) {
                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                String amountValue = amount.getText().toString();

                getInsertion();


            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }



    private void getInsertion() {
        try {
            String cseId = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            item_header_list = SalesTransactionHeaderTableAdapter.getAllSalesHeaderData(transaction_id);
            String salnumber = "", createdatetime = "";
            Double subtotal = 0.00;
            for (int i = 0; i < item_header_list.size(); i++) {


                salnumber = item_header_list.get(i).getSaleNumber();
                subtotal = item_header_list.get(i).getTotalSalesAmt();
                createdatetime = item_header_list.get(i).getCreatedDateTime();

            }

            CustomerSalesQtyTempTableAdapter.deleteStockItemsData();
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetInsSalesInvoicePHP)
                        .setKeys(Constants.GetInsSalesInvoiceKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), customer_id,
                                LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(),
                                cseId,
                                salnumber, createdatetime, String.valueOf(subtotal), "0.00", String.valueOf(subtotal),
                                "Offline", "0.00", String.valueOf(subtotal),
                                getinvoicedetail(), getcoupondetail(),
                                getItemDetail(), amount.getText().toString(), payment_type, "", LoginSharedPref.getRotCompanyCode(), getSecurityDeposit()})
                        .setTag(GetInsSalesInvoiceTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", "", null);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private String getinvoicedetail() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        long headerkey = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(transaction_id);
        item_list_sales.clear();
        item_list_sales = SalesTransactionDetailTableAdapter.getAllSalesDetails(String.valueOf(headerkey));
        for (int i = 0; i < item_list_sales.size(); i++) {
            if (!item_list_sales.get(i).getH_uom_qty().equals("0")) {

                obj = new JSONObject();
                try {

                    obj.put("sld_itm_ID", item_list_sales.get(i).getCld_itm_id());
                    obj.put("sld_HigherUOM", item_list_sales.get(i).getH_uom_id());
                    obj.put("sld_LowerUOM", item_list_sales.get(i).getL_uom_id());
                    obj.put("sld_HigherQty", item_list_sales.get(i).getH_uom_qty());
                    obj.put("sld_LowerQty", item_list_sales.get(i).getL_uom_qty());
                    obj.put("sld_HigherPrice", item_list_sales.get(i).getH_uom_price());
                    obj.put("sld_LowerPrice", item_list_sales.get(i).getL_uom_price());
                    obj.put("sld_LineTotal", item_list_sales.get(i).getLineTotal());
                    obj.put("sld_TotalQty", item_list_sales.get(i).getOdd_TotalQty());
                    obj.put("sld_VatPercent", "0.00");
                    obj.put("sld_Discount", item_list_sales.get(i).getDiscount());
                    obj.put("sld_GrandTotal", item_list_sales.get(i).getLineTotal());
                    obj.put("sld_VatAmount", "0.00");
                    obj.put("prd_SecurityDepositAmount", item_list_sales.get(i).getPrd_SecurityDepositAmount());


                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }
        Loggable.d("SalesItemDetailXML : ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }
    private String getcoupondetail() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        ArrayList<SerialLeafArrayList> dataSerialLeaf = new ArrayList<>();
        dataSerialLeaf = BookSalesLeafTempCustomerDetailsTableAdapter.getAllBookDetailsDataWithchecked();
        for (int i = 0; i < dataSerialLeaf.size(); i++) {

            obj = new JSONObject();
            try {

                obj.put("cpb_ID", dataSerialLeaf.get(i).getCbl_Cpb_ID());
                obj.put("cpl_ID", dataSerialLeaf.get(i).getCbl_ID());
            } catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
            }
            jsonArray.put(obj);

        }
        Loggable.d("CouponBookLeafXML: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }
    private String getItemDetail() {
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        ArrayList<CustomerCouponDatamodel> dataItemDetail = new ArrayList<>();
        dataItemDetail = ReturnEmptyBottleApprovalTableAdapter.getItemDetails();
        for (int i = 0; i < dataItemDetail.size(); i++) {
            if (!dataItemDetail.get(i).getQty().equals("0")) {

                obj = new JSONObject();
                try {

                    obj.put("itmID", dataItemDetail.get(i).getPrd_ID());
                    obj.put("QTY", dataItemDetail.get(i).getQty());
                    obj.put("prd_SecurityDepositAmount", dataItemDetail.get(i).getPrd_SecurityDepositAmount());
                    obj.put("inv_ID", dataItemDetail.get(i).getCes_Inv_ID());
                 //   obj.put("inv_InvoiceID", dataItemDetail.get(i).getInv_InvoiceID());
                } catch (Exception ex) {
                    StackTraceElement element = ex.getStackTrace()[0];
                    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                    String fullMessage = String.valueOf(ex) + "\n" + location;
                    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
                }
                jsonArray.put(obj);
            }
        }
        Loggable.d("CouponReturnXML : ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);



    }
    private String getSecurityDeposit() {
        JSONArray jsonArray = new JSONArray();
        if (securityDepoToCollect<=0  ){
            return "[]";
        }
        else {
            for (SerialArrayList model : security_deposit_list) {
                JSONObject obj = new JSONObject();
                try {

                    double qty = Double.parseDouble(model.getItemQty())-Double.parseDouble(model.getRetQty());

                    obj.put("csd_cpm_ID", model.getCpb_Cpm_ID());
                    obj.put("csd_prd_ID", model.getItemID());
                    obj.put("csd_Qty", Double.parseDouble(model.getItemQty())-Double.parseDouble(model.getRetQty()));
                    obj.put("csd_prd_SecurityDeposit", model.getItemPrice());
                    obj.put("csd_LineTotal", qty*Double.parseDouble(model.getItemPrice()));
                    obj.put("csd_UnPaid", "Y");
                } catch (Exception ex) {
                    StackTraceElement element = ex.getStackTrace()[0];
                    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                    String fullMessage = String.valueOf(ex) + "\n" + location;
                    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
                }
                jsonArray.put(obj);
            }
            Loggable.d("LoadInJson: ", jsonArray.toString());
            return jsonArray.toString();
        }
    }

//    private String getSecurityDeposit() {
//        JSONObject obj;
//        JSONArray jsonArray = new JSONArray();
//        ArrayList<SalesDetailDataModel> dataItemDetail = new ArrayList<>();
//        dataItemDetail = SalesTransactionDetailTableAdapter.getSecuritDepositSaleItems();
//        for (int i = 0; i < dataItemDetail.size(); i++) {
//
//                obj = new JSONObject();
//                try {
//                    String qtyStr = dataItemDetail.get(i).getH_uom_Qty();
//                    String priceStr = dataItemDetail.get(i).getItemPrice();
//                    double qty = 0.0;
//                    double price = 0.0;
//                    try {
//                        qty = Double.parseDouble(qtyStr);
//                    } catch (NumberFormatException e) {
//                        qty = 0.0;
//                    }
//                    try {
//                        price = Double.parseDouble(priceStr);
//                    } catch (NumberFormatException e) {
//                        price = 0.0;
//                    }
//                    double lineTotal = qty * price;
//                    obj.put("csd_cpm_ID", dataItemDetail.get(i).getCld_clr_id());
//                    obj.put("csd_prd_ID", dataItemDetail.get(i).getCld_itm_id());
//                    obj.put("csd_Qty", qtyStr);
//                    obj.put("csd_prd_SecurityDeposit", priceStr);
//                    obj.put("csd_LineTotal", lineTotal);
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                }
//                jsonArray.put(obj);
//        }
//        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
//        return String.valueOf(jsonArray);
//
//
//
//    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void initSecurityDepositRecyclerView() {
        try {
            setCustomerLayoutManager();

            securityDepositAdapter = new SecurityDepositAdapter(this, security_deposit_list);
            rvSecurityDepositList.setAdapter(securityDepositAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void setCustomerLayoutManager() {
        rvSecurityDepositList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void getDetailData() {
        try {
            totLineTotal = 0.0;
            security_deposit_list.clear();
            ArrayList<SalesDetailDataModel> itemList = new ArrayList<>();

            itemList.addAll(SalesTransactionDetailTableAdapter.getSecuritDepositSaleItems());
            for (int i = 0; i < itemList.size(); i++) {
                SerialArrayList model = new SerialArrayList();
                model.setItemID(itemList.get(i).getCld_itm_id());
                model.setCpb_Cpm_ID(itemList.get(i).getCld_clr_id());
                model.setItemCode(itemList.get(i).getItmCode());
                model.setItemName(itemList.get(i).getItm_name());
                model.setItemQty(itemList.get(i).getH_uom_qty());
                model.setBalance(itemList.get(i).getBalance());
                model.setRetQty(itemList.get(i).getRetQty());
                model.setItemPrice(itemList.get(i).getItemPrice());
                String qtyStr = itemList.get(i).getH_uom_qty();
                String priceStr = itemList.get(i).getItemPrice();
                double qty = 0.0;
                double price = 0.0;
                try {
                    qty = Double.parseDouble(qtyStr);
                } catch (NumberFormatException e) {
                    qty = 0.0;
                }
                try {
                    price = Double.parseDouble(priceStr);
                } catch (NumberFormatException e) {
                    price = 0.0;
                }

                double lineTotal = qty * price;
                totLineTotal += lineTotal;
                model.setItemLineTotal(String.valueOf(lineTotal));
                security_deposit_list.add(model);

            }
            securityDepositAdapter.notifyDataSetChanged();
            //  tvSalesDeposit.setText(String.valueOf(totLineTotal));
            tvSalesDeposit.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (totLineTotal)));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

}