package com.product.sfa.settlement.payment;

import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.Volley;
import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.BuildConfig;
import com.product.sfa.HomeActivity;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.NewHomeActivity;
import com.product.sfa.R;

import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingArrayList;
import com.product.sfa.settlement.arcollection.ArCollectionSettlementArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.listeners.ImageCapturingCallBackListener;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.BookLeafCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesLeafCustomerDetailsTableAdapter;

import com.product.sfa.utils.sqlite.adapter.PettyCashTableAdapter;
import com.product.sfa.utils.sqlite.adapter.RedeemCouponSettlementTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SettlementReceiptImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CurrencyModel;
import com.product.sfa.utils.sqlite.adapter.master.CurrencyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.VolleyMultipartRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import static com.product.sfa.utils.MyApplication.UAT_URL;
import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetSettlementHardCashDetailKeys;
import static com.product.sfa.utils.volley.Constants.GetSettlementHardCashDetailPhp;
import static com.product.sfa.utils.volley.Constants.GetSettlementHardCashDetailTag;
import static com.product.sfa.utils.volley.Constants.PettyCashImgPHP;
import static com.product.sfa.utils.volley.Constants.SelLoadOutSettlementStatusKeys;
import static com.product.sfa.utils.volley.Constants.SelLoadOutSettlementStatusPHP;
import static com.product.sfa.utils.volley.Constants.SelLoadOutSettlementStatusTag;
import static com.product.sfa.utils.volley.Constants.SettlementImgPHP;
import static com.product.sfa.utils.volley.Constants.TotalCashSubTypePHP;
import static com.product.sfa.utils.volley.Constants.TotalCashSubTypeRequestKeys;
import static com.product.sfa.utils.volley.Constants.TotalCashSubTypeTag;
import static com.product.sfa.utils.volley.Constants.advPaymentSettlementPHP;
import static com.product.sfa.utils.volley.Constants.advPaymentSettlementRequestKeys;
import static com.product.sfa.utils.volley.Constants.advPaymentSettlementTag;
import static com.product.sfa.utils.volley.Constants.arSettlementPHP;
import static com.product.sfa.utils.volley.Constants.arSettlementRequestKeys;
import static com.product.sfa.utils.volley.Constants.arSettlementTag;
import static com.product.sfa.utils.volley.Constants.insSettlementPHP;
import static com.product.sfa.utils.volley.Constants.insSettlementRequestKeys;
import static com.product.sfa.utils.volley.Constants.insSettlementTag;
import static com.product.sfa.utils.volley.Constants.settlementTotalPHP;
import static com.product.sfa.utils.volley.Constants.settlementTotalRequestKeys;
import static com.product.sfa.utils.volley.Constants.settlementTotalTag;
//settlement from App

public class PaymentActivity extends AppCompact implements ArCheckBoxClickListener, CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack, ImageCapturingCallBackListener,ArHardCashListener {

    private ArrayList<ArCollectionSettlementArrayList> paymentList = new ArrayList<>();
    private ArrayList<ArCollectionSettlementArrayList> filterPaymentList = new ArrayList<>();
    private ArrayList<HcCurrencyModel> currencyList = new ArrayList<>();
    private ArrayList<ArPayTypeList> payTypeList = new ArrayList<>();
    private RecyclerView rvItems,rvCaptureImages,rvCurrency;
    CurrencyModel currencyData;
    ImageView ivBack;
    Button btnConfirm;
    RelativeLayout rl_title,rlBack,rlHC,rlPOS,rlOP,rlCoupon;
    TextView  tvStrInvCash, tvStrArCash, tvStrAdvCash, tvStrTotCash, tvStrLoadOutDebitCash, tvLoadOutDebitNote,tvCumulativeVariance,tvVarianceLimit,tvTotalVariance;
    TextView tvActivityTitle, tvCashInvoice,tvcoupon,tv_pettycash, tvArCash,tvAdvPaymentCash, tvTotalCash, tvArCheque,tvAdvPaymentCheque,tvNoData,amountHC,tvVarianceAmtHC,tvTotalcoupons,tvCollected,tvCollect_Coupons,tvSecurityDeposit;
    EditText etReceivedCash,etReceivedPos,etReceivedOp,etRemarks;
    TextView tvHardCash,tvPos,tvOnlinePayment,amountPOS,amountOP,tvVarianceAmtPOS,tvVarianceAmtOP;
    View albView;
    ProgressBar progressBar;
    private PaymentAdapter paymentAdapter;
    private LogFile logFile;
    int imgFlag = 0,settpending=0;
    LanguageManager languageManager;
    String hardCash = "0.00",Pos="0.00",onlinePay="0.00",hardCash1 = "0.00",Pos1="0.00",onlinePay1="0.00";
    private Spinner apSpinner;
    SpinnerAdapter apAdapter;
    private ArrayList<SpinnerDataModel> spinnerApList  = new ArrayList<>();
    String stvCashInvoice,stvArCash,stvTotalCash,stvAdvPaymentCash,Stvhcvariance,Stvposvariance,Stvonlinepayvariance;
    RecyclerView.LayoutManager layoutManager;
    SettlementCashReceiptImageAdapter captureImageMerchandisingAdaptor;
    private List<CaptureImageMerchandisingArrayList> captureImageMerchandisingArrayListList;
    Boolean alertFlag = false;
    private RequestQueue rQueue;
    Context context;
    Button btnPrevioisVariance,btn_petty_cash;
    String totalCash;
    LinearLayout liCollectedCoupons;
    String RedeemCouponFlag="N",settings;
    HardCashAdapter hardCashAdapter;



    @RequiresApi(api = Build.VERSION_CODES.M)
    public void showSoftKeyboard(View view) {
        if (view.requestFocus()) {
            InputMethodManager imm = (InputMethodManager)
                    getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.showSoftInput(view, InputMethodManager.SHOW_IMPLICIT);
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            SettlementReceiptImageTableAdapter.init(this);
            PettyCashTableAdapter.init(this);
            BookLeafCustomerDetailsTableAdapter.init(this);
            BookSalesLeafCustomerDetailsTableAdapter.init(this);
            RedeemCouponSettlementTableAdapter.init(this);
            CurrencyTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_payment);
            String settings = LoginSharedPref.getRotInvtrans();
            cast();
            initValuesToViews();
//        etReceivedCash.requestFocus();
//        showSoftKeyboard(etReceivedCash);
            initCustomerRecyclerView();
            getcustomerdata();
            listener();
            if (StartEndDayProcessSharedPref.getDecimalcount().equals("2")) {
                amountHC.setText("0.00");
                amountPOS.setText("0.00");
                amountOP.setText("0.00");
                //etPayableAmt.setText("0.00");

                Stvonlinepayvariance = "0.00";
                Stvposvariance = "0.00";
                Stvhcvariance = "0.00";
            } else {
                amountHC.setText("0.000");
                amountPOS.setText("0.000");
                amountOP.setText("0.000");
                //etPayableAmt.setText("0.000");

                Stvonlinepayvariance = "0.000";
                Stvposvariance = "0.000";
                Stvhcvariance = "0.000";
            }

            tvStrInvCash.setText(StartEndDayProcessSharedPref.getCurrency());
            tvStrArCash.setText(StartEndDayProcessSharedPref.getCurrency());
            tvStrAdvCash.setText(StartEndDayProcessSharedPref.getCurrency());
            tvStrTotCash.setText(StartEndDayProcessSharedPref.getCurrency());
            tvStrLoadOutDebitCash.setText(StartEndDayProcessSharedPref.getCurrency());
            new DismissKeyboard(this, findViewById(R.id.rel_payment_parent));

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }


    }

    private String addCurrencySignfor3decimalplaces(String digits) {

        int minussign = 0;
        String string = ""; // Your currency
        try {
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
            } else if (digits.length() == 3) {
                string += "0." + digits;
                Log.d("TextWatcher", "length 3 " + string);
            }


            if (minussign == 1) {
                string = "-" + string;
            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }
        return string;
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
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }
        return string;
    }

    @Override
    public void onBackPressed() {
        Intent intent = new Intent(PaymentActivity.this, NewHomeActivity.class);
//        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish();
    }


    private void getSettlmentStatus() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + SelLoadOutSettlementStatusPHP)
                        .setListener(this)
                        .setKeys(SelLoadOutSettlementStatusKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getString(R.string.datakey)})
                        .setTag(SelLoadOutSettlementStatusTag)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", "");
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getcustomerdata() {
        try{

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + settlementTotalPHP)
                        .setListener(this)
                        .setKeys(settlementTotalRequestKeys)
                        .setValues(new String[]{
                                StartEndDayProcessSharedPref.getUdpId(),
                                getString(R.string.datakey)
                        })
                        .setTag(settlementTotalTag)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Check_your_network), getResources().getString(R.string.ok), "", "");
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }
    private void getcurrencyDetails() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetSettlementHardCashDetailPhp)
                        .setListener(this)
                        .setKeys(GetSettlementHardCashDetailKeys)
                        .setValues(new String[]{
                                StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode()
                        })
                        .setTag(GetSettlementHardCashDetailTag)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Check_your_network), getResources().getString(R.string.ok), "", "");
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        btnConfirm = findViewById(R.id.btn_confirm_payment);
        btn_petty_cash = findViewById(R.id.btn_petty_cash);
        rl_title = albView.findViewById(R.id.rl_title);
        tvCashInvoice = findViewById(R.id.tv_cash_invoice_amount_payment);
        tv_pettycash = findViewById(R.id.tv_pettycash);
        tvcoupon = findViewById(R.id.tv_coupon);

        tvVarianceLimit = findViewById(R.id.tv_variance_limt);
        tvTotalVariance = findViewById(R.id.tv_total_variance_Amt);


        tvStrInvCash = findViewById(R.id.tv_aed1_amount_payment);
        tvStrArCash = findViewById(R.id.tv_aed2_cash_qty_payment);
        tvStrAdvCash = findViewById(R.id.tv_aed5__payment);
        tvStrTotCash = findViewById(R.id.tv_aed3_payment);
        tvStrLoadOutDebitCash = findViewById(R.id.tv_aed5_load_out_debit_note);
        tvLoadOutDebitNote = findViewById(R.id.tv_price_load_out_debit_note);
        tvCumulativeVariance = findViewById(R.id.tv_cumulative_varaiance);
        tvArCash = findViewById(R.id.tv_ar_collection_cash_qty_payment);
        tvTotalCash = findViewById(R.id.tv_total_cash_value_payment);
        etReceivedCash = findViewById(R.id.et_received_cash_payment);
        etReceivedPos = findViewById(R.id.et_pos_cash_payment);
        etReceivedOp = findViewById(R.id.et_online_pay_cash_payment);
        tvArCheque = findViewById(R.id.tv_ar_cheque_qty_payment);
        tvNoData = findViewById(R.id.tv_nodata_payment);
        amountHC = findViewById(R.id.amount_ar_detail);
        amountPOS = findViewById(R.id.tv_pos_amount);
        amountOP = findViewById(R.id.tv_online_pay_amount);
        apSpinner = findViewById(R.id.sp_payment_settlement);
        rlCoupon = findViewById(R.id.rl_coupon_section);
        tvAdvPaymentCash = findViewById(R.id.tv_adv_payment_value_payment);
        tvSecurityDeposit = findViewById(R.id.tv_security_depositt_value_payment);
        tvAdvPaymentCheque = findViewById(R.id.tv_adv_payment_cheque_qty_payment);
        tvVarianceAmtHC = findViewById(R.id.tv_variance_Amt);
        tvVarianceAmtPOS = findViewById(R.id.tv_pos_variance_Amt);
        tvVarianceAmtOP = findViewById(R.id.tv_online_pay_variance_Amt);
        tvHardCash = findViewById(R.id.tv_hard_cash_payment);
        tvPos = findViewById(R.id.tv_pos_amnt_payment);
        tvOnlinePayment = findViewById(R.id.tv_online_pay_amnt_payment);
        rlHC = findViewById(R.id.rl_HC_payment);
        rlPOS = findViewById(R.id.rl_pos_payment);
        rlOP = findViewById(R.id.rl_online_payment);
        etRemarks = findViewById(R.id.et_notes_capture);
        btnPrevioisVariance = findViewById(R.id.btn_previous_variance);
        tvTotalcoupons = findViewById(R.id.tv_total_coupons);
        tvCollected = findViewById(R.id.tv_collected);
        tvCollect_Coupons = findViewById(R.id.tv_collect_coupons);
        liCollectedCoupons = findViewById(R.id.li_collected_coupons);
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
        languageManager = new LanguageManager(this);

        initImageRecyclerView();

    }

    private void initImageRecyclerView() {
        try {
            rvCaptureImages = findViewById(R.id.rv_imageTaken);
            layoutManager = new GridLayoutManager(this, 4);
            rvCaptureImages.setLayoutManager(layoutManager);
            rvCaptureImages.setAdapter(captureImageMerchandisingAdaptor);
            captureImageMerchandisingArrayListList = new ArrayList<>();
            captureImageMerchandisingAdaptor = new SettlementCashReceiptImageAdapter(captureImageMerchandisingArrayListList, this);
            rvCaptureImages.setAdapter(captureImageMerchandisingAdaptor);
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }
    }


    private void initValuesToViews() {
        try {

            tvActivityTitle.setText(getText(R.string.payment));
            if (LoginSharedPref.getrot_SetlmntVarLimit().equals(".00"))
                LoginSharedPref.setrot_SetlmntVarLimit(String.valueOf(0.00));
            tvVarianceLimit.setText(LoginSharedPref.getrot_SetlmntVarLimit());
            if (LoginSharedPref.getRotSettlement().contains("HC")) {
                rlHC.setVisibility(View.GONE);
            } else {
                rlHC.setVisibility(View.GONE);
            }
            if (LoginSharedPref.getRotSettlement().contains("POS")) {
                rlPOS.setVisibility(View.VISIBLE);
            } else {
                rlPOS.setVisibility(View.GONE);
            }
            if (LoginSharedPref.getRotSettlement().contains("OP")) {
                rlOP.setVisibility(View.VISIBLE);
            } else {
                rlOP.setVisibility(View.GONE);
            }
            if (LoginSharedPref.getEnablePettyCash().equals("Y")) {
                btn_petty_cash.setVisibility(View.VISIBLE);

            } else if (LoginSharedPref.getEnablePettyCash().equals("N")) {
                btn_petty_cash.setVisibility(View.GONE);

            }
            if(settings.contains("CC") || settings.contains("CR")) {
                rlCoupon.setVisibility(View.VISIBLE);
            } else {
                rlCoupon.setVisibility(View.GONE);
            }
            ArrayList<SerialArrayList> invList = new ArrayList<>();
            invList.addAll(BookSalesLeafCustomerDetailsTableAdapter.getAllBookDetailsData());
            tvTotalcoupons.setText(getResources().getString(R.string.Total_Coupons_Redeemed) + " : " + invList.size());
            if (LoginSharedPref.getrot_RedeemCouponFlag().equals("Y")) {
                ArrayList<SerialArrayList> list = new ArrayList<>();
                ArrayList<SerialArrayList> invList1 = new ArrayList<>();
                invList1.addAll(RedeemCouponSettlementTableAdapter.getAllBookDetailsData());

                for (int i = 0; i < invList1.size(); i++) {
                    SerialArrayList model1 = invList1.get(i);
                    if (model1.getIsChecked().equals("Y")) {
                        list.add(model1);
                    }
                }
                tvCollected.setText(getResources().getString(R.string.Collected) + " :" + list.size());            } else {
//            tvCollected.setText(R.string.Collected +":" + "0");
            }

            recyclerViewLoadData();
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }

    }

    private void varianceCalculation() {
        try {
            double totalVariance = 0.0;
            for (int i = 0; i < currencyList.size(); i++) {
                if (!LoginSharedPref.getBaseCurrency().equals(currencyList.get(i).getHcCurrency())) {
                    double convertedValue = Double.parseDouble(currencyList.get(i).getHcVariance()) * Double.parseDouble(currencyList.get(i).getConversionFactor());
                    totalVariance = totalVariance + convertedValue;
                }
            }
            totalVariance = totalVariance + Double.parseDouble(Pos1) +
                    Double.parseDouble(onlinePay1);
            String strtotalvariance = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalVariance);
            tvTotalVariance.setText(strtotalvariance);
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }
    }


    private void clearListFromAdapter() {
        if (captureImageMerchandisingAdaptor != null) {
            captureImageMerchandisingArrayListList.clear();
            captureImageMerchandisingAdaptor.notifyDataSetChanged();
        }
    }

    private void recyclerViewLoadData() {
        try {
            clearListFromAdapter();
            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                    R.drawable.ic_attach_image);
            CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
            model.setImage(icon);
            captureImageMerchandisingArrayListList.add(model);
            captureImageMerchandisingAdaptor.notifyDataSetChanged();
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }
    }
    private void setSpinner() {
        String[] sections = {getResources().getString(R.string.All), getResources().getString(R.string.AR_collection), getResources().getString(R.string.Advance_Payment)};
        for (int i = 0; i < 3; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spinnerApList.add(model);
        }
        apAdapter = new SpinnerAdapter(PaymentActivity.this, spinnerApList);
        apSpinner.setAdapter(apAdapter);
        try {


            Double totalvariance = Double.parseDouble(getTotalVariance());
            if (totalvariance > Double.parseDouble(LoginSharedPref.getrot_SetlmntVarLimit())) {
                btnConfirm.setText(R.string.send_for_approval);
                settpending=1;
            } else {
                btnConfirm.setText(R.string.confirm);
                settpending=0;
            }
        }
        catch (Exception ex)
        {
            btnConfirm.setText(R.string.confirm);
            settpending=0;
        }

    }

    private void initCustomerRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items_payment);
            rvCurrency = findViewById(R.id.rv_hard_cash_currency);
            setCustomerLayoutManager();
            paymentAdapter = new PaymentAdapter(this, filterPaymentList);
            rvItems.setAdapter(paymentAdapter);
            hardCashAdapter = new HardCashAdapter(this, currencyList);
            rvCurrency.setAdapter(hardCashAdapter);
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }
    }


    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
        rvCurrency.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void clearData() {
        paymentList.clear();
        paymentAdapter.notifyDataSetChanged();
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {
                Intent intent = new Intent(PaymentActivity.this, NewHomeActivity.class);
                startActivity(intent);
                finish();
            });
            btnConfirm.setOnClickListener(view -> {
//            if(amount.getText().toString().trim().isEmpty()){
//                etReceivedCash.setError("Enter amount");
//            }else if (Double.parseDouble(amount.getText().toString().trim()) != Double.parseDouble(tvTotalCash.getText().toString().trim())) {
//                etReceivedCash.setError("Enter correct amount");
//            }
                if(settings.contains("CC") || settings.contains("CR")){
                    if (RedeemCouponFlag.equals("Y") || LoginSharedPref.getrot_RedeemCouponFlag().equals("Y")) {
                        getSettlmentStatus();
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_Select_the_Coupon), getResources().getString(R.string.yes), getResources().getString(R.string.no), "");

                    }
                } else {
                    getSettlmentStatus();
                }


            });

            amountHC.setOnClickListener(v -> {
                etReceivedCash.requestFocus();
                showSoftKeyboard(etReceivedCash);
                //amount.setVisibility(View.GONE);
                //amount.setEnabled(false);
                //etPayableAmt.setSelection(etPayableAmt.getText().length());

            });

            etReceivedCash.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    //amount.setVisibility(View.VISIBLE);
                    //etPayableAmt.setSelection(etPayableAmt.getText().length());
                    //amount.setText(addCurrencySign(s.toString()));
                    // Toast.makeText(getApplicationContext(),"0", Toast.LENGTH_SHORT).show();
                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    //etPayableAmt.setSelection(etPayableAmt.getText().length());

                    //amountHC.setText(addCurrencySign(s.toString()));

                    if (StartEndDayProcessSharedPref.getDecimalcount().equals("2")) {
                        amountHC.setText(addCurrencySign(s.toString()));
                    } else {
                        amountHC.setText(addCurrencySignfor3decimalplaces(s.toString()));
                    }
                    if (!(amountHC.getText().toString().equals(""))) {
                        String test = amountHC.toString();
                        char first = test.charAt(0);
                        if (amountHC.getText().length() != 0) {
                            if (String.valueOf(first).equals(".")) {
                                etReceivedCash.setError(getResources().getString(R.string.Amount_should_start_with_a_digit));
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
                public void afterTextChanged(Editable s) {
                    Double variance = 0.00;
//                if(Double.parseDouble(tvTotalCash.getText().toString())<0) {
//                    if(etReceivedCash.getText().toString().equals("")){
//                        variance = Double.parseDouble(tvTotalCash.getText().toString());
//                    }
//                    else {
//                        variance = Double.parseDouble(tvTotalCash.getText().toString()) + Double.parseDouble(amount.getText().toString());
//                    }
//                }
//                else {
                    if (etReceivedCash.getText().toString().equals("")) {
//                        variance = Double.parseDouble(tvHardCash.getText().toString());
                        variance = Double.parseDouble(hardCash);
                    } else {
//                        variance = Double.parseDouble(tvHardCash.getText().toString()) - Double.parseDouble(amountHC.getText().toString());
                        variance = Double.parseDouble(hardCash) - Double.parseDouble(amountHC.getText().toString());
                    }
//                }
                    Log.d("et", etReceivedCash.getText().toString());
                    Log.d("tct", stvTotalCash);
                    hardCash1 = String.valueOf(variance);
                    tvVarianceAmtHC.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", variance));
                    Stvhcvariance = String.valueOf(variance).trim();

                    try {


                        Double totalvariance = Double.parseDouble(getTotalVariance());
                        if (totalvariance > Double.parseDouble(LoginSharedPref.getrot_SetlmntVarLimit())) {
                            btnConfirm.setText(R.string.send_for_approval);
                            settpending = 1;
                        } else {
                            settpending = 0;
                            btnConfirm.setText(R.string.confirm);
                        }
                    } catch (Exception ex) {
                        settpending = 0;
                        btnConfirm.setText(R.string.confirm);
                    }
                }
            });
            amountPOS.setOnClickListener(v -> {
                etReceivedPos.requestFocus();
                showSoftKeyboard(etReceivedPos);

            });

            etReceivedPos.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {


                    // amountPOS.setText(addCurrencySign(s.toString()));
                    if (StartEndDayProcessSharedPref.getDecimalcount().equals("2")) {
                        amountPOS.setText(addCurrencySign(s.toString()));
                    } else {
                        amountPOS.setText(addCurrencySignfor3decimalplaces(s.toString()));
                    }

                    if (!(amountPOS.getText().toString().equals(""))) {
                        String test = amountPOS.toString();
                        char first = test.charAt(0);
                        if (amountPOS.getText().length() != 0) {
                            if (String.valueOf(first).equals(".")) {
                                etReceivedPos.setError(getResources().getString(R.string.Amount_should_start_with_a_digit));
                            } else {
//
                            }

                        }
                    }
                }

                @Override
                public void afterTextChanged(Editable s) {
                    Double variance = 0.00;
                    if (etReceivedPos.getText().toString().equals("")) {
//                    variance = Double.parseDouble(tvPos.getText().toString());
                        variance = Double.parseDouble(Pos);
                    } else {
//                    variance = Double.parseDouble(tvPos.getText().toString()) - Double.parseDouble(amountPOS.getText().toString());
                        variance = Double.parseDouble(Pos) - Double.parseDouble(amountPOS.getText().toString());
                    }
//                }
                    Pos1 = String.valueOf(variance);
                    tvVarianceAmtPOS.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", variance));
                    Stvposvariance = String.valueOf(variance).trim();

                    try {


                        Double totalvariance = Double.parseDouble(getTotalVariance());
                        if (totalvariance > Double.parseDouble(LoginSharedPref.getrot_SetlmntVarLimit())) {
                            btnConfirm.setText(R.string.send_for_approval);
                            settpending = 1;
                        } else {
                            settpending = 0;
                            btnConfirm.setText(R.string.confirm);
                        }
                    } catch (Exception ex) {
                        settpending = 0;
                        btnConfirm.setText(R.string.confirm);
                    }

                }
            });
            amountOP.setOnClickListener(v -> {
                etReceivedOp.requestFocus();
                showSoftKeyboard(etReceivedOp);

            });

            etReceivedOp.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    //amountOP.setText(addCurrencySign(s.toString()));
                    if (StartEndDayProcessSharedPref.getDecimalcount().equals("2")) {
                        amountOP.setText(addCurrencySign(s.toString()));
                    } else {
                        amountOP.setText(addCurrencySignfor3decimalplaces(s.toString()));
                    }
                    if (!(amountOP.getText().toString().equals(""))) {
                        String test = amountOP.toString();
                        char first = test.charAt(0);
                        if (amountOP.getText().length() != 0) {
                            if (String.valueOf(first).equals(".")) {
                                etReceivedOp.setError(getResources().getString(R.string.Amount_should_start_with_a_digit));
                            } else {
//
                            }

                        }
                    }
                }

                @Override
                public void afterTextChanged(Editable s) {
                    Double variance = 0.00;
                    if (etReceivedOp.getText().toString().equals("")) {
//                    variance = Double.parseDouble(tvOnlinePayment.getText().toString());
                        variance = Double.parseDouble(onlinePay);
                    } else {
//                    variance = Double.parseDouble(tvOnlinePayment.getText().toString()) - Double.parseDouble(amountOP.getText().toString());
                        variance = Double.parseDouble(onlinePay) - Double.parseDouble(amountOP.getText().toString());
                    }
                    onlinePay1 = String.valueOf(variance);
//                }
                    tvVarianceAmtOP.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", variance));
                    Stvonlinepayvariance = String.valueOf(variance).trim();

                    try {


                        Double totalvariance = Double.parseDouble(getTotalVariance());
                        if (totalvariance > Double.parseDouble(LoginSharedPref.getrot_SetlmntVarLimit())) {
                            btnConfirm.setText(R.string.send_for_approval);
                            settpending = 1;
                        } else {
                            settpending = 0;
                            btnConfirm.setText(R.string.confirm);
                        }
                    } catch (Exception ex) {
                        settpending = 0;
                        btnConfirm.setText(R.string.confirm);
                    }
                }
            });


            apSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    if (spinnerApList.get(position).getName().equals(getResources().getString(R.string.All))) {
                        filterPaymentList.clear();
                        filterPaymentList.addAll(paymentList);
                        paymentAdapter.notifyDataSetChanged();
                    } else if (spinnerApList.get(position).getName().equals(getResources().getString(R.string.AR_collection))) {
                        filterPaymentList.clear();
                        filterPaymentList.addAll(filter("AR"));
                        paymentAdapter.notifyDataSetChanged();
                    } else if (spinnerApList.get(position).getName().equals(getResources().getString(R.string.Advance_Payment))) {
                        filterPaymentList.clear();
                        filterPaymentList.addAll(filter("Adv"));
                        paymentAdapter.notifyDataSetChanged();
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            btnPrevioisVariance.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(PaymentActivity.this, PreviousVariancesActivity.class);
                    startActivity(intent);

                }
            });
            btn_petty_cash.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    //    PettyCashTableAdapter.delete();
                    Intent intent = new Intent(PaymentActivity.this, PettyCashActivity.class);
                    intent.putExtra("totalCash", totalCash);
//                startActivity(intent);
                    startActivityForResult(intent, 1);
                }
            });
            tvCollect_Coupons.setOnClickListener(v -> {
                Intent intent = new Intent(PaymentActivity.this, ReturnRedeemcouponsActivity.class);
                intent.putExtra("RedeemCouponFlag", RedeemCouponFlag);
                startActivityForResult(intent, 3);
            });
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }

    }
    private void getAdvPaymentdata() {
        try{
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + advPaymentSettlementPHP)
                    .setListener(this)
                    .setKeys(advPaymentSettlementRequestKeys)
                    .setValues(new String[]{
                            StartEndDayProcessSharedPref.getUdpId(),
                            getString(R.string.datakey)
                    })
                    .setTag(advPaymentSettlementTag)
                    .setLogfile(true)
                    .start();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void getTotalCashSubType() {
        try{
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + TotalCashSubTypePHP)
                    .setListener(this)
                    .setKeys(TotalCashSubTypeRequestKeys)
                    .setValues(new String[]{
                            StartEndDayProcessSharedPref.getUdpId(),
                            getString(R.string.datakey)
                    })
                    .setTag(TotalCashSubTypeTag)
                    .setLogfile(true)
                    .start();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("confirm")) {
            saveData();
            //imageUploadPettyCash();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("confirmA")) {
            saveData();
        }
    }

    public void insSettlement(){
        try {
            String receivedCash;
            if (etReceivedCash.getText().toString().equals("")) {
                receivedCash = "0.00";
            } else {
                receivedCash = etReceivedCash.getText().toString();
            }
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {

                if (!progressBar.isShowing()) {
                    progressBar.show();
                }
                String settlementstatus = "";

                if (settpending == 1) {
                    settlementstatus = "AP";
                } else {
                    settlementstatus = "SC";
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(insSettlementPHP);
                    logFile.generateKeyValueLog("CashInvoice", stvCashInvoice.trim());
                    logFile.generateKeyValueLog("ArCash", stvArCash.trim());
                    logFile.generateKeyValueLog("total", etReceivedCash.getText().toString().trim());
                    logFile.generateKeyValueLog("udpid", StartEndDayProcessSharedPref.getUdpId());
                    logFile.generateKeyValueLog("settlementstatus", settlementstatus);
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + insSettlementPHP)
                        .setListener(this)
                        .setKeys(insSettlementRequestKeys)
                        .setValues(new String[]{stvCashInvoice.trim(),
                                stvArCash.trim(),
                                stvTotalCash,
                                StartEndDayProcessSharedPref.getUdpId(),
                                LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId(), String.valueOf(settlementJson()),
                                getString(R.string.datakey), getRequiredPartsJson(), settlementstatus, getCouponJson(), LoginSharedPref.getRotCompanyCode(), String.valueOf(currencyJson())
                        })
                        .setTag(insSettlementTag)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Check_your_network), getResources().getString(R.string.ok), "", "");
            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch ((String) tag) {

                case settlementTotalTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_data_available), getResources().getString(R.string.ok), "", "");
                        tvCashInvoice.setText("0.00");
                        tvArCash.setText("0.00");
                        tvTotalCash.setText("0.00");
                        tvAdvPaymentCash.setText("0.00");
                        tvSecurityDeposit.setText("0.00");
                        tvLoadOutDebitNote.setText("0.00");
                        tvCumulativeVariance.setText("0.00");
                        tvcoupon.setText("0.00");
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.settlementTotalPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }

                    } else {

                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        try {
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.settlementTotalJson,
                                    Constants.JSON_ARRAY_RESULT);

                            try {
                                totalCash = res[0][2];
                                tvCashInvoice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][0]))));
                                stvCashInvoice = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][0]))));
                                tvArCash.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][1]))));
                                stvArCash = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][1]))));
                                tvTotalCash.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][2]))));
                                stvTotalCash = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][2]))));
                                tvAdvPaymentCash.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][3]))));
                                tvLoadOutDebitNote.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][4]))));
                                tvCumulativeVariance.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][5]))));
                                tvSecurityDeposit.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][6]))));
                                tvcoupon.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][7]))));

                            } catch (NumberFormatException e) {
                            }
                            getTotalCashSubType();
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.settlementTotalPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }

                    }
                }
                break;
                case TotalCashSubTypeTag: {
                    tvHardCash.setText("0.00");
                    tvPos.setText("0.00");
                    tvOnlinePayment.setText("0.00");
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(TotalCashSubTypePHP);
                            logFile.generateKeyValueLog("Response", response);

                        }

                        new CustomVolleyRequest.Builder()
                                .with(this)
                                .setUrl(URL + arSettlementPHP)
                                .setListener(this)
                                .setKeys(arSettlementRequestKeys)
                                .setValues(new String[]{
                                        StartEndDayProcessSharedPref.getUdpId(),
                                        getString(R.string.datakey)
                                })
                                .setTag(arSettlementTag)
                                .setLogfile(true)
                                .start();
                    } else {
                        try {
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.TotalCashSubTypeJson,
                                    Constants.JSON_ARRAY_RESULT);

                            for (int i = 0; i < res.length; i++) {
//                            if (res[i][0].equals("HC")) {
////                            tvHardCash.setText(res[i][1]);
//                                hardCash = res[i][1];
//                                hardCash1 = res[i][1];
//                                tvHardCash.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][1]))));
////                            tvVarianceAmtHC.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",(Double.parseDouble(tvHardCash.getText().toString()))));
//                                tvVarianceAmtHC.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][1]))));
//
//                                Stvhcvariance = String.valueOf(Double.parseDouble(res[i][1])).trim();
//                            } else
                                if (res[i][0].equals("POS")) {
//                            tvPos.setText(res[i][1]);
                                    Pos = res[i][1];
                                    Pos1 = res[i][1];
                                    tvPos.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][1]))));
                                    tvVarianceAmtPOS.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][1]))));
                                    Stvposvariance = String.valueOf(Double.parseDouble(res[i][1])).trim();
                                } else if (res[i][0].equals("OP")) {
                                    onlinePay = res[i][1];
                                    onlinePay1 = res[i][1];
//                            tvOnlinePayment.setText(res[i][1]);
                                    tvOnlinePayment.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][1]))));
                                    tvVarianceAmtOP.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][1]))));
                                    Stvonlinepayvariance = String.valueOf(Double.parseDouble(res[i][1])).trim();
                                }

                            }

                            try {

                                Double totalvariance = Double.parseDouble(getTotalVariance());
                                if (totalvariance > Double.parseDouble(LoginSharedPref.getrot_SetlmntVarLimit())) {
                                    btnConfirm.setText(R.string.send_for_approval);
                                    settpending = 1;
                                } else {
                                    btnConfirm.setText(R.string.confirm);
                                    settpending = 0;
                                }
                            } catch (Exception ex) {
                                btnConfirm.setText(R.string.confirm);
                                settpending = 0;
                            }

//                    if(LoginSharedPref.getRouteAllowSettlementDiscrepency().equals("Y")){
//                        etReceivedCash.setEnabled(true);
//                        amountHC.setEnabled(true);
//                        etReceivedPos.setEnabled(true);
//                        amountPOS.setEnabled(true);
//                        etReceivedOp.setEnabled(true);
//                        amountOP.setEnabled(true);
//                    }
//                    else {
//                            amountHC.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][2]))));
//                            amountHC.setEnabled(false);
//                            etReceivedCash.setEnabled(false);
//                    }
                            new CustomVolleyRequest.Builder()
                                    .with(this)
                                    .setUrl(URL + arSettlementPHP)
                                    .setListener(this)
                                    .setKeys(arSettlementRequestKeys)
                                    .setValues(new String[]{
                                            StartEndDayProcessSharedPref.getUdpId(),
                                            getString(R.string.datakey)
                                    })
                                    .setTag(arSettlementTag)
                                    .setLogfile(true)
                                    .start();
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.TotalCashSubTypePHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }
                }
                break;


                case arSettlementTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        tvArCheque.setText("0" + " - " + StartEndDayProcessSharedPref.getCurrency() + " " + "0.00");
                        if (logFile != null) {
                            logFile.generateHeadLineLog(arSettlementPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }

                        getAdvPaymentdata();
                    } else {
                        try {
                            tvNoData.setVisibility(View.GONE);
                            int chqN = 0;
                            Double chqT = 0.0;

                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.arSettlementJson,
                                    Constants.JSON_ARRAY_RESULT);
                            paymentList.clear();
                            for (int i = 0; i < res.length; i++) {
                                ArCollectionSettlementArrayList model = new ArCollectionSettlementArrayList();
                                if (languageManager.getLang().equals("en")) {
                                    model.setArCustomer(res[i][1]);
                                    model.setArBank(res[i][4]);
                                } else {
                                    model.setArCustomer(res[i][8]);
                                    model.setArBank(res[i][9]);
                                }
                                model.setArChequeNo(res[i][5]);
                                model.setArChequeDate(res[i][6]);
                                model.setArAmount(res[i][7]);
                                model.setIsChecked("N");
                                model.setArCollNo(res[i][0]);
                                model.setType("AR");
                                model.setBankID(res[i][11]);

                                if (!res[i][3].equals("Csh")) {
                                    paymentList.add(model);
                                    chqN = chqN + 1;
                                    chqT = chqT + Double.parseDouble(res[i][7]);
                                }
                            }
                            tvArCheque.setText(chqN + " - " + StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", chqT));
                            getAdvPaymentdata();
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.arSettlementPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }
                }
                break;

                case advPaymentSettlementTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {

                        tvAdvPaymentCheque.setText("0" + " - " + StartEndDayProcessSharedPref.getCurrency() + " " + "0.00");
                        if (paymentList.size() == 0) {
                            tvNoData.setVisibility(View.VISIBLE);
                        }

                        if (logFile != null) {
                            logFile.generateHeadLineLog(advPaymentSettlementPHP);
                            logFile.generateKeyValueLog("Response", response);
                        }
                        // progressBar.dismiss();
                        setSpinner();
                        getcurrencyDetails();
                    } else {
                        try {
                            tvNoData.setVisibility(View.GONE);
                            int chqN = 0;
                            Double chqT = 0.0;

                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.advPaymentSettlementJson,
                                    Constants.JSON_ARRAY_RESULT);
                            for (int i = 0; i < res.length; i++) {
                                ArCollectionSettlementArrayList model = new ArCollectionSettlementArrayList();
                                if (languageManager.getLang().equals("en")) {
                                    model.setArCustomer(res[i][1]);
                                    model.setArBank(res[i][4]);
                                } else {
                                    model.setArCustomer(res[i][8]);
                                    model.setArBank(res[i][9]);
                                }
                                model.setArChequeNo(res[i][5]);
                                model.setArChequeDate(res[i][6]);
                                model.setArAmount(res[i][7]);
                                model.setIsChecked("N");
                                model.setArCollNo(res[i][0]);
                                model.setType("Adv");

                                if (!res[i][3].equals("Csh")) {
                                    paymentList.add(model);
                                    chqN = chqN + 1;
                                    chqT = chqT + Double.parseDouble(res[i][7]);
                                }
                            }
                            tvAdvPaymentCheque.setText(chqN + " - " + StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", chqT));
                            // progressBar.dismiss();
                            setSpinner();
                            getcurrencyDetails();
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.advPaymentSettlementPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }

                    }
                }
                break;
                case GetSettlementHardCashDetailTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {

                        if (paymentList.size() == 0) {
                            tvNoData.setVisibility(View.VISIBLE);
                        }

                        if (logFile != null) {
                            logFile.generateHeadLineLog(GetSettlementHardCashDetailPhp);
                            logFile.generateKeyValueLog("Response", response);
                        }
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        try {
                            Double totalvariance = Double.parseDouble(getTotalVariance());
                            if (totalvariance > Double.parseDouble(LoginSharedPref.getrot_SetlmntVarLimit())) {
                                btnConfirm.setText(R.string.send_for_approval);
                                settpending = 1;
                            } else {
                                btnConfirm.setText(R.string.confirm);
                                settpending = 0;
                            }
                        } catch (Exception ex) {
                            btnConfirm.setText(R.string.confirm);
                            settpending = 0;
                        }

                    } else {
                        try {
                            tvNoData.setVisibility(View.GONE);
                            int chqN = 0;
                            Double chqT = 0.0;

                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetSettlementHardCashDetailJson,
                                    Constants.JSON_ARRAY_RESULT);
                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                            currencyList.clear();
                            for (int i = 0; i < res.length; i++) {
                                if (res[i][1].equals("")) {
                                    continue;
                                }
                                String decimalCount = CurrencyTableAdapter.getDecimalPlaces(res[i][0]);
                                HcCurrencyModel model = new HcCurrencyModel();
                                model.setHcCurrency(res[i][0]);
                                model.setHcAmt(res[i][1]);
                                model.setBaseCurrencyValue(res[i][2]);
                                model.setConversionFactor(res[i][3]);
                                model.setDecimalCount(decimalCount);
                                model.setIndex(String.valueOf(i));
                                model.setHcVariance(res[i][1]);
                                currencyList.add(model);

                            }
                            hardCashAdapter.notifyDataSetChanged();

                            try {


                                Double totalvariance = Double.parseDouble(getTotalVariance());
                                if (totalvariance > Double.parseDouble(LoginSharedPref.getrot_SetlmntVarLimit())) {
                                    btnConfirm.setText(R.string.send_for_approval);
                                    settpending = 1;
                                } else {
                                    btnConfirm.setText(R.string.confirm);
                                    settpending = 0;
                                }
                            } catch (Exception ex) {
                                btnConfirm.setText(R.string.confirm);
                                settpending = 0;
                            }

                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(GetSettlementHardCashDetailPhp);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }

                    }
                }
                break;

                case insSettlementTag: {

                    if (response.contains(Constants.JSON_NO_DATA)) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_data_available), getResources().getString(R.string.ok), "", "");
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        if (logFile != null) {
                            logFile.generateHeadLineLog(insSettlementPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                    } else {
                        try {
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.insSettlementJson, Constants.JSON_ARRAY_RESULT);
                            if (res[0][0].equals("0")) {
                                try {
                                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                        progressBar.dismiss();
                                    }
                                } catch (Exception ex) {

                                }
                                if (logFile != null) {
                                    logFile.generateHeadLineLog(insSettlementPHP);
                                    logFile.generateKeyValueLog("Response", res[0][2]);

                                }
                                showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "");
                            } else {
//                        if (progressBar.isShowing()) {
//                            progressBar.dismiss();
//                        }
                                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                    progressBar.dismiss();
                                }
                                imageUploadPettyCash();
//                        Toast.makeText(this, getResources().getString(R.string.Settlement_done_successfully), Toast.LENGTH_SHORT).show();
//                        StartEndDayProcessSharedPref.setIsSettlementDone(true);
//                        Intent intent = new Intent(PaymentActivity.this, HomeActivity.class);
//                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
//                        startActivity(intent);
//                        finish();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.insSettlementPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }
                }
                break;
                case SelLoadOutSettlementStatusTag: {

                    if (response.contains(Constants.JSON_NO_DATA)) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_data_available), getResources().getString(R.string.ok), "", "");
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        if (logFile != null) {
                            logFile.generateHeadLineLog(SelLoadOutSettlementStatusPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                    } else {
                        try {
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelLoadOutSettlementStatusJson, Constants.JSON_ARRAY_RESULT);
                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                            if (res[0][0].equals("N")) {
                                if (!validation()) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_check_all_Cheque_details), getResources().getString(R.string.ok), "", "");
                                } else {
//                                    if (languageManager.getLang().equals("en")) {
                                        if (settpending == 1) {
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "confirm");
                                        } else {
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "confirm");
                                        }
                                        // showAlertDialog("", getResources().getString(R.string.Do_you_want_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "confirm");
//                                    } else {
//                                        showAlertDialog("", getResources().getString(R.string.Do_you_want_to_continue), getResources().getString(R.string.no), getResources().getString(R.string.yes), "confirmA");
//                                    }

                                }
                            } else {
                                if (logFile != null) {
                                    logFile.generateHeadLineLog(SelLoadOutSettlementStatusPHP);
                                    logFile.generateKeyValueLog("Response", res[0][0]);

                                }

                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Settlement_is_done_from_Backend), getResources().getString(R.string.ok), "", "");
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.SelLoadOutSettlementStatusPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }
                }
            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
       try {
           switch ((String) tag) {
               case settlementTotalTag: {
                   tvCashInvoice.setText("0.00");
                   tvArCash.setText("0.00");
                   tvTotalCash.setText("0.00");
                   tvAdvPaymentCash.setText("0.00");
                   tvSecurityDeposit.setText("0.00");
                   tvLoadOutDebitNote.setText("0.00");
                   tvCumulativeVariance.setText("0.00");
                   if (logFile != null) {
                       logFile.generateHeadLineLog(Constants.settlementTotalPHP);
                       logFile.generateKeyValueLog("Response", errorMessage);

                   }
                   showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "eee");
                   if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                       progressBar.dismiss();
                   }
               }
               break;
               case arSettlementTag: {
                   tvArCheque.setText("0" + " - " + StartEndDayProcessSharedPref.getCurrency() + " " + "0.00");
                   //  showAlertDialog("Alert", errorMessage, "Ok", "", "eee");
                   if (logFile != null) {
                       logFile.generateHeadLineLog(arSettlementPHP);
                       logFile.generateKeyValueLog("Response", errorMessage);

                   }
                   // progressBar.dismiss();
                   getAdvPaymentdata();
               }
               break;
               case advPaymentSettlementTag: {
                   tvAdvPaymentCheque.setText("0" + " - " + StartEndDayProcessSharedPref.getCurrency() + " " + "0.00");
                   showAlertDialog("Alert", errorMessage, "Ok", "", "eee");
                   if (logFile != null) {
                       logFile.generateHeadLineLog(advPaymentSettlementPHP);
                       logFile.generateKeyValueLog("Response", errorMessage);
                   }
                   if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                       progressBar.dismiss();
                   }
               }
               case insSettlementTag: {
                   if (logFile != null) {
                       logFile.generateHeadLineLog(insSettlementPHP);
                       logFile.generateKeyValueLog("Response", errorMessage);

                   }
                   showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "eee");
                   if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                       progressBar.dismiss();
                   }
               }

               case TotalCashSubTypeTag: {
                   if (logFile != null) {
                       logFile.generateHeadLineLog(TotalCashSubTypePHP);
                       logFile.generateKeyValueLog("Response", errorMessage);

                   }
                   showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "eee");
                   if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                       progressBar.dismiss();
                   }
               }
               case SelLoadOutSettlementStatusTag: {
                   if (logFile != null) {
                       logFile.generateHeadLineLog(SelLoadOutSettlementStatusPHP);
                       logFile.generateKeyValueLog("Response", errorMessage);

                   }
                   showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "eee");
                   if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                       progressBar.dismiss();
                   }
               }
           }
       }
       catch (Exception e){
           showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
       }
    }

    @Override
    public void checkBoxClicked(int pos, String status) {
        rvItems.post(new Runnable() {
            @Override
            public void run() {
                paymentList.get(pos).setIsChecked(status);
                paymentAdapter.notifyItemChanged(pos);
            }
        });

    }



    @Override
    public void Click(String bankid, String id, String chequeno, String chequedate, String type, String amt) {
        try {
            BankDetailsFragment cashTypeDialog = new BankDetailsFragment();
            Bundle bundle = new Bundle();
            bundle.putString("bankid", bankid);
            bundle.putString("id", id);
            bundle.putString("chequeno", chequeno);
            bundle.putString("chequedate", chequedate);
            bundle.putString("type", type);
            bundle.putString("amt", amt);
            cashTypeDialog.setArguments(bundle);
            cashTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }

    }
    @Override
    public void finish() {
        getcustomerdata();
    }

    public Boolean validation() {
        for (int i = 0; i < paymentList.size(); i++) {
            if (paymentList.get(i).getIsChecked().equals("N")) {
                return false;
            }
        }
        return true;
    }


    public ArrayList<ArCollectionSettlementArrayList> filter(String type) {
        ArrayList<ArCollectionSettlementArrayList> list = new ArrayList<>();
        for (int i = 0; i < paymentList.size(); i++) {
            ArCollectionSettlementArrayList model = paymentList.get(i);
            if (model.getType().equals(type)) {
                list.add(model);
            }
        }
        return list;
    }
    private JSONArray settlementJson() {

        String[] mode = {"HC", "OP", "POS"};
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < mode.length; i++) {
            obj = new JSONObject();
            try {
                if(mode[i].equals("HC")){
                    obj.put("Mode","HC");
                    //obj.put("ExpectedAmount",tvHardCash.getText().toString().trim());
                    obj.put("ExpectedAmount",String.valueOf(Double.parseDouble(hardCash.trim())));
                    obj.put("CollectedAmount", amountHC.getText().toString().trim());
                    obj.put("Variance", Stvhcvariance.trim());
                }
                else if(mode[i].equals("OP")){
                    obj.put("Mode","OP");
                    //obj.put("ExpectedAmount",tvOnlinePayment.getText().toString().trim());
                    obj.put("ExpectedAmount",String.valueOf(Double.parseDouble(onlinePay.trim())));
                    obj.put("CollectedAmount", amountOP.getText().toString().trim());
                    obj.put("Variance",Stvonlinepayvariance.trim());
                }
                else if(mode[i].equals("POS")){
                    obj.put("Mode","POS");
                    //obj.put("ExpectedAmount",tvPos.getText().toString().trim());
                    obj.put("ExpectedAmount",String.valueOf(Double.parseDouble(Pos.trim())));
                    obj.put("CollectedAmount", amountPOS.getText().toString().trim());
                    obj.put("Variance", Stvposvariance.trim());
                }


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return jsonArray;

    }
    private JSONArray currencyJson() {


        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < currencyList.size(); i++) {
            obj = new JSONObject();
            try {

                    obj.put("BaseCurrency",LoginSharedPref.getBaseCurrency());
                    obj.put("PaymentCurrency",currencyList.get(i).getHcCurrency());
                    obj.put("ConversionFactor", currencyList.get(i).getConversionFactor());
                    obj.put("PaidAmount",currencyList.get(i).getHcEnteredAmt());
                    obj.put("ExpectedAmount",currencyList.get(i).getHcAmt());
                    obj.put("Varience",currencyList.get(i).getHcVariance());


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return jsonArray;

    }
    //image picker related function
    private void AskPermission() {
        Dexter.withContext(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            showImagePickerOptions();
                        }
                        if (report.isAnyPermissionPermanentlyDenied()) {
                            //  showSettingsDialog();
                            openSettings();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions,
                                                                   PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }

    private void showImagePickerOptions() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.Choose));
        String[] options = {getString(R.string.Camera),getString(R.string.Gallery)};
        builder.setItems(options, (dialog, selection) -> {

            switch (selection) {
                case 0:
                    takeCameraImage();
                    break;
                case 1:
                    chooseImageFromGallery();
                    break;
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void takeCameraImage() {
        Dexter.withContext(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            //  fileName = System.currentTimeMillis() + ".jpg";
//                            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//                            //  takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, getCacheImagePath(fileName));
//                            if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
//                                startActivityForResult(takePictureIntent, 101);
//                            }
                            dispatchTakePictureIntent();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions,
                                                                   PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }

    private void chooseImageFromGallery() {
        Dexter.withContext(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            Intent pickPhoto = new Intent(Intent.ACTION_PICK,
                                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                            startActivityForResult(pickPhoto, 102);
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions,
                                                                   PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();

    }

    private void setResultCancelled() {
        Intent intent = new Intent();
        setResult(Activity.RESULT_CANCELED, intent);
    }

    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 101);
    }


    private void dispatchTakePictureIntent() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        // Ensure that there's a camera activity to handle the intent
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            // Create the File where the photo should go
            File photoFile = null;
            try {
                photoFile = createImageFile();
            } catch (IOException ex) {
                // Error occurred while creating the File
                Loggable.d("Image Capture exception:", "" + ex);
            }
            // Continue only if the File was successfully created
            if (photoFile != null) {
                Uri photoURI = FileProvider.getUriForFile(this,
                        BuildConfig.APPLICATION_ID + ".fileprovider",
                        photoFile);
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                startActivityForResult(takePictureIntent, 101);
            }
        }
    }
    String currentPhotoPath = "";
    private File createImageFile() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        // String imageFileName = "JPEG_" + timeStamp + "_";
        String imageFileName = "JPEG_";
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(
                imageFileName,  /* prefix */
                ".jpg",         /* suffix */
                storageDir      /* directory */
        );

        // Save a file: path for use with ACTION_VIEW intents
        currentPhotoPath = image.getAbsolutePath();
        return image;
    }
    public static Bitmap rotateImage(Bitmap source, float angle) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        return Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(),
                matrix, true);
    }
    public Bitmap getResizedBitmap(Bitmap image, int maxSize) {
        int width = image.getWidth();
        int height = image.getHeight();

        float bitmapRatio = (float) width / (float) height;
        if (bitmapRatio > 1) {
            width = maxSize;
            height = (int) (width / bitmapRatio);
        } else {
            height = maxSize;
            width = (int) (height * bitmapRatio);
        }
        return Bitmap.createScaledBitmap(image, width, height, true);
    }

    private String getRequiredPartsJson() {
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();

        ArrayList<PettyCashDataModel> data = PettyCashTableAdapter.getAllList();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("Desc", data.get(i).getDesc());
                obj.put("Amount", data.get(i).getAmount());
//                obj.put("Qty", data.get(i).getH_uom_qty());

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }
    private String getCouponJson() {
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();

        ArrayList<SerialArrayList> data = RedeemCouponSettlementTableAdapter.getAllBookDetailsData();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("cpm_ID", data.get(i).getCpb_Cpm_ID());
                obj.put("cpb_ID", data.get(i).getCpb_ID());
                obj.put("cpl_ID", data.get(i).getCbl_ID());
                obj.put("IsChecked", data.get(i).getIsChecked());

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            switch (requestCode) {
                case 1:
                    if (resultCode == RESULT_OK) {


                        String total = data.getStringExtra("Total");
                        tv_pettycash.setText("-" + total);
                        Double tot = Double.parseDouble(totalCash) - Double.parseDouble(total);
                        tvTotalCash.setText(String.valueOf(tot));
                        //tv_pettycash.setText("-"+data.getStringExtra("Total"));
                        // tv_SubAreaCount.setText(String.valueOf(outletCount) +" Sub Area Selected");
                    }
                    break;
                case 101:
                    if (resultCode == RESULT_OK) {
                        //   Bundle extras = data.getExtras();
                        //   if (extras != null) {

                        //      Bitmap imageBitmap = (Bitmap) extras.get("data");
                        //    if (imageBitmap != null) {

                        File imgFile = new File(currentPhotoPath);
                        if (imgFile.exists()) {
                            int pos = captureImageMerchandisingArrayListList.size() - 1;
                            captureImageMerchandisingArrayListList.remove(pos);
                            Bitmap myBitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                            myBitmap = getResizedBitmap(myBitmap, 1024);
                            ExifInterface ei = null;
                            try {
                                ei = new ExifInterface(imgFile.getAbsolutePath());
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            int orientation = ei.getAttributeInt(ExifInterface.TAG_ORIENTATION,
                                    ExifInterface.ORIENTATION_UNDEFINED);

                            Bitmap rotatedBitmap = null;
                            switch (orientation) {

                                case ExifInterface.ORIENTATION_ROTATE_90:
                                    rotatedBitmap = rotateImage(myBitmap, 90);
                                    break;

                                case ExifInterface.ORIENTATION_ROTATE_180:
                                    rotatedBitmap = rotateImage(myBitmap, 180);
                                    break;

                                case ExifInterface.ORIENTATION_ROTATE_270:
                                    rotatedBitmap = rotateImage(myBitmap, 270);
                                    break;

                                case ExifInterface.ORIENTATION_NORMAL:
                                default:
                                    rotatedBitmap = myBitmap;
                            }
//                                myBitmap = rotateImage(myBitmap, 90);
                            CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
//                                model.setImage(myBitmap);
                            model.setImage(rotatedBitmap);
                            captureImageMerchandisingArrayListList.add(model);
//                        if (fromPage.equals("customerOperation")) {
                            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                                    R.drawable.ic_attach_image);
                            CaptureImageMerchandisingArrayList model1 = new CaptureImageMerchandisingArrayList();
                            model1.setImage(icon);
                            captureImageMerchandisingArrayListList.add(model1);
//                        }
                            captureImageMerchandisingAdaptor.notifyDataSetChanged();
                        }


//                            ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                            byte[] byteArray = stream.toByteArray();
//                            CaptureImageMerchandizingDataModel model = new CaptureImageMerchandizingDataModel();
//                            model.setTransactionId(transaction_id);
//                            model.setDphId(StartEndProcessSharedPref.getDphId());
//                            model.setCustId(customerID);
//                            model.setImage(byteArray);
//                            model.setFlag(intentFlag);
//                            CaptureImageMerchandisingTableAdapter.insertAllCaptureImage(model);
//                            recyclerViewLoadData();
//                        } else {
//                            setResultCancelled();
//                        }
//                    } else {
//                        setResultCancelled();
//                    }
                    } else {
                        setResultCancelled();
                    }
                    break;
                case 102:
                    if (resultCode == RESULT_OK) {
                        Uri imageUri = data.getData();
                        try {
                            int pos = captureImageMerchandisingArrayListList.size() - 1;
                            captureImageMerchandisingArrayListList.remove(pos);
                            Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(),
                                    imageUri);
                            bitmap = getResizedBitmap(bitmap, 1024);
//                        bitmap = rotateImage(bitmap, 90);
                            //        captureImageMerchandisingArrayListList.remove(captureImageMerchandisingArrayListList.size() - 1);
                            CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
                            model.setImage(bitmap);
                            captureImageMerchandisingArrayListList.add(model);
                            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                                    R.drawable.ic_attach_image);
                            CaptureImageMerchandisingArrayList model1 = new CaptureImageMerchandisingArrayList();
                            model1.setImage(icon);
                            captureImageMerchandisingArrayListList.add(model1);

                            captureImageMerchandisingAdaptor.notifyDataSetChanged();
//                        ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                        bitmap.compress(Bitmap.CompressFormat.JPEG, 50, stream);
//                        byte[] byteArray = stream.toByteArray();
//                        CaptureImageMerchandizingDataModel model = new CaptureImageMerchandizingDataModel();
//                        model.setTransactionId(transaction_id);
//                        model.setDphId(StartEndProcessSharedPref.getDphId());
//                        model.setCustId(customerID);
//                        model.setImage(byteArray);
//                        model.setFlag(intentFlag);
//                        CaptureImageMerchandisingTableAdapter.insertAllCaptureImage(model);
//                        recyclerViewLoadData();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    } else {
                        setResultCancelled();
                    }
                    break;
                case 3:
                    if (resultCode == RESULT_OK) {
                        String collectedcoupon, isRedeemCoupn_Select;
                        collectedcoupon = data.getStringExtra("collectedcoupon");
                        isRedeemCoupn_Select = data.getStringExtra("isRedeemCoupn_Select");
                        RedeemCouponFlag = isRedeemCoupn_Select;
                        tvCollected.setText(getResources().getString(R.string.Collected) + " :" + collectedcoupon);
                    }
                    break;
                default:
                    setResultCancelled();
            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }
    }


    @Override
    public void captureImage() {
        AskPermission();
    }

    @Override
    public void showImage(int pos) {
        try {
            ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
            Bundle bundle = new Bundle();
            CaptureImageMerchandisingArrayList list = captureImageMerchandisingArrayListList.get(pos);
            Bitmap imageBitmap = list.getImage();
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();
            bundle.putByteArray("image", byteArray);
            showImageDialogFragment.setArguments(bundle);
            showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }
    }

    @Override
    public void deleteImage(int pos) {
        captureImageMerchandisingArrayListList.remove(pos);
        captureImageMerchandisingAdaptor.notifyDataSetChanged();
    }
    public void saveData() {
        try {
            if (!progressBar.isShowing()) {
                progressBar.show();
            } else {
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }

//        CaptureImageMerchandisingTableAdapter.deleteUploadOneRecordwithdlnid(dln_id);
//        ImageTableAdapter.deleteOneUploadRecordWithDlnid(dln_id);
            int pos = captureImageMerchandisingArrayListList.size() - 1;
            captureImageMerchandisingArrayListList.remove(pos);
            for (int i = 0; i < captureImageMerchandisingArrayListList.size(); i++) {
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                captureImageMerchandisingArrayListList.get(i).getImage().compress(Bitmap.CompressFormat.JPEG, 100, stream);
                byte[] byteArray = stream.toByteArray();
                ImageDataModel model = new ImageDataModel();
                model.setImage(byteArray);
                model.setRemark(etRemarks.getText().toString());
                SettlementReceiptImageTableAdapter.insertAllCaptureImage(model);

            }

            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            imageUploadDocumentlatest();
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }


    }
    public void imageUploadDocumentlatest() {
    try {

        ArrayList<ImageDataModel> imageData = SettlementReceiptImageTableAdapter.getAllListByImageNotUploaded();
        if (imageData.size() != 0) {
            byte[] byteArray;
            if (imageData.size() == 0) {
                byteArray = new byte[0];
            } else {
                String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
                byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
            }

            if (!progressBar.isShowing()) {
                progressBar.show();
            }
            SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
            Calendar toCalendar = Calendar.getInstance();
            String date = dateFormat.format(toCalendar.getTime());

            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + SettlementImgPHP,
                    new Response.Listener<NetworkResponse>() {
                        @Override
                        public void onResponse(NetworkResponse response) {
                            rQueue.getCache().clear();
                            String resultResponse = new String(response.data);
                            Log.d("resultResponse", resultResponse);
                            try {
                                if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                        progressBar.dismiss();
                                    }
                                    Alert(resultResponse);
                                } else {
                                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                        progressBar.dismiss();
                                    }
                                    SettlementReceiptImageTableAdapter.updateUploadStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                    imageUploadDocumentlatest();
                                }
                            } catch (Exception e) {
                                showAlertDialog("Alert", String.valueOf(e), "OK", "", "");

                            }

                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                            Alert(error.getLocalizedMessage());
                        }
                    }) {

                @Override
                protected Map<String, String> getParams() throws AuthFailureError {
                    Map<String, String> params = new HashMap<>();
                    params.put("udpID", StartEndDayProcessSharedPref.getUdpId());
                    params.put("usrID", LoginSharedPref.getUsrId());
                    params.put("rotID", LoginSharedPref.getRouteId());
                    params.put("Remarks", etRemarks.getText().toString());
                    params.put("XMLPettyCashDesc", getRequiredPartsJson());
                    params.put("CouponLeafData", getCouponJson());
                    return params;
                }

                @Override
                protected Map<String, DataPart> getByteData() {
                    Map<String, DataPart> params = new HashMap<>();

                    //params.put("img", new DataPart("imgCapture" + date + ".jpg", byteArray));//imageData.get(0).getImage()
                    params.put("img", new DataPart("imgCapture" + date + ".jpg", imageData.get(0).getImage()));//imageData.get(0).getImage()
                    Log.d("img", String.valueOf(imageData.get(0).getImage()));//imageData.get(0).getImage()
                    return params;
                }
            };

            volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                    0,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            rQueue = Volley.newRequestQueue(this);
            rQueue.add(volleyMultipartRequest);

        } else {
            insSettlement();
        }
    }
    catch (Exception e){
        showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
    }


    }
    public byte[] base64ToByteArray(String base64Data) {
        return Base64.decode(base64Data, Base64.DEFAULT);
    }

    private void Alert(String response) {
        if (alertFlag) {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle(context.getResources().getString(R.string.alert));
            builder.setMessage(response);
            builder.setCancelable(true);
            builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    dialog.cancel();
                }
            });
            builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                }
            });
            AlertDialog alert = builder.create();
            alert.show();
        }
    }

    public void imageUploadPettyCash() {

//
//
//        ArrayList<PettyCashDataModel> imageData = PettyCashTableAdapter.getAllListByImageNotUploaded();
//        if (imageData.size() != 0) {
//           // imgFlag = 1;
//            byte[] byteArray;
//            if (imageData.size() == 0) {
//
//                byteArray = new byte[0];
//            } else {
//                String imgBase64 = Base64.encodeToString(imageData.get(0).getItem_img(), Base64.DEFAULT);
//                byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
//            }
//
//            if (!progressBar.isShowing()) {
//                progressBar.show();
//            }
//            SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
//            Calendar toCalendar = Calendar.getInstance();
//            String date = dateFormat.format(toCalendar.getTime());
//
//            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + PettyCashImgPHP,
//                    new Response.Listener<NetworkResponse>() {
//                        @Override
//                        public void onResponse(NetworkResponse response) {
//                            rQueue.getCache().clear();
//                            String resultResponse = new String(response.data);
//                            try {
//                                if (resultResponse.contains(Constants.JSON_NO_DATA)) {
//                                    if (progressBar.isShowing()) {
//                                        progressBar.dismiss();
//                                    }
//                                    Alert(resultResponse);
//                                } else {
//                                    if (progressBar.isShowing()) {
//                                        progressBar.dismiss();
//                                    }
//                                    PettyCashTableAdapter.updateUploadStatus("Y", Integer.valueOf(imageData.get(0).getId()));
//                                    imageUploadPettyCash();
//                                }
//
//                            }catch (Exception e){
//                                showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//                            }
//
//                        }
//                    },
//                    new Response.ErrorListener() {
//                        @Override
//                        public void onErrorResponse(VolleyError error) {
//                            if (progressBar.isShowing()) {
//                                progressBar.dismiss();
//                            }
//                            Alert(error.getLocalizedMessage());
//                        }
//                    }) {
//
//                @Override
//                protected Map<String, String> getParams() throws AuthFailureError {
//                    Map<String, String> params = new HashMap<>();
//                    params.put("udpID", StartEndDayProcessSharedPref.getUdpId());
//                    params.put("Desc", imageData.get(0).getDesc());
//                    params.put("PettyCash", imageData.get(0).getAmount());
//
//                    return params;
//                }
//
//                @Override
//                protected Map<String, DataPart> getByteData() {
//                    Map<String, DataPart> params = new HashMap<>();
//
//                    params.put("img", new DataPart("imgCapture" + date + ".jpg", byteArray));//imageData.get(0).getImage()
//                    return params;
//                }
//            };
//
//            volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
//                    0,
//                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
//                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
//            rQueue = Volley.newRequestQueue(this);
//            rQueue.add(volleyMultipartRequest);
//
//        }else {
//
//        }
//
        try {

            ArrayList<PettyCashDataModel> imageData = PettyCashTableAdapter.getAllListByImageNotUploaded();
            if (imageData.size() != 0) {

                VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + Constants.uploadPettyCash,
                        new Response.Listener<NetworkResponse>() {
                            @Override
                            public void onResponse(NetworkResponse response) {
                                rQueue.getCache().clear();
                                String resultResponse = new String(response.data);

                                if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                        progressBar.dismiss();
                                    }
                                    Alert(resultResponse);
                                } else {
                                    PettyCashTableAdapter.updateUploadStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                    imageUploadPettyCash();

                                }

                            }
                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {
                                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                    progressBar.dismiss();
                                }
                                Alert(error.getLocalizedMessage());
                            }
                        }) {

                    @Override
                    protected Map<String, String> getParams() throws AuthFailureError {
                        Map<String, String> params = new HashMap<>();
                        params.put("udpID", StartEndDayProcessSharedPref.getUdpId());
                        params.put("Desc", imageData.get(0).getDesc());
                        params.put("PettyCash", imageData.get(0).getAmount());

                        return params;
                    }

                    @Override
                    protected Map<String, DataPart> getByteData() {
                        Map<String, DataPart> params = new HashMap<>();
                        params.put("data", new DataPart("img", imageData.get(0).getItem_img()));
                        return params;
                    }
                };

                volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                        0,
                        DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                        DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
                rQueue = Volley.newRequestQueue(this);
                rQueue.add(volleyMultipartRequest);

            } else {

                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }


                // saveData();
                if (settpending == 1) {
                    //btnConfirm.setText("Send for approval");
                    Toast.makeText(this, getResources().getString(R.string.Settlement_Pending), Toast.LENGTH_SHORT).show();

                } else {
                    Toast.makeText(this, getResources().getString(R.string.Settlement_done_successfully), Toast.LENGTH_SHORT).show();


                }
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                StartEndDayProcessSharedPref.setIsSettlementDone(true);
                Intent intent = new Intent(PaymentActivity.this, NewHomeActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();

            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }
    }
    public String getTotalVariance() {
        tvVarianceAmtHC = findViewById(R.id.tv_variance_Amt);
        tvVarianceAmtPOS = findViewById(R.id.tv_pos_variance_Amt);
        tvVarianceAmtOP = findViewById(R.id.tv_online_pay_variance_Amt);
        double totalVariance=0.0;
        try {
            for (int i = 0; i < currencyList.size(); i++) {
                double convertedValue = Double.parseDouble(currencyList.get(i).getHcVariance()) * Double.parseDouble(currencyList.get(i).getConversionFactor());
                totalVariance = totalVariance + convertedValue;
            }
            totalVariance = totalVariance + Double.parseDouble(Pos1) +
                    Double.parseDouble(onlinePay1);
            String strtotalvariance = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalVariance);
            tvTotalVariance.setText(strtotalvariance);
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "");
        }
//        Double totalvariance= Double.parseDouble(hardCash1)
//                +Double.parseDouble(Pos1)+
//                Double.parseDouble(onlinePay1);
//        String strtotalvariance= String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",totalvariance);
//        tvTotalVariance.setText(strtotalvariance);
        return String.valueOf(totalVariance);

    }


    @Override
    public void checkVariance() {
        try {
            Double totalvariance = Double.parseDouble(getTotalVariance());
            if (totalvariance > Double.parseDouble(LoginSharedPref.getrot_SetlmntVarLimit())) {
                btnConfirm.setText(R.string.send_for_approval);
                settpending=1;
            } else {
                btnConfirm.setText(R.string.confirm);
                settpending=0;
            }
        }
        catch (Exception ex)
        {
            btnConfirm.setText(R.string.confirm);
            settpending=0;
        }
    }
}