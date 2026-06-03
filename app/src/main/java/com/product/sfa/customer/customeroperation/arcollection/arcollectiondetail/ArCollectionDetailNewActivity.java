package com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail;

//import androidx.annotation.NonNull;
//import androidx.annotation.Nullable;
//import androidx.annotation.RequiresApi;
import static android.view.View.VISIBLE;

import androidx.appcompat.widget.PopupMenu;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import android.Manifest;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.BluetoothDevicesListActivity;
import com.product.sfa.KPIs.KPIsActivity;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.PrintMIP480;
import com.product.sfa.PrintMIP480forMIPOnly;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.KPI.KPICusOpActivity;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionListActivity;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionListActivityNew;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionListManualActivity;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionListManualActivitynew;
import com.product.sfa.customer.customeroperation.customerprofile.CustomerItemListActivity;
import com.product.sfa.customer.customeroperation.customerprofile.CustomerProfileActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.promotion.PromotionListNewActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LocationServices.SingleRunTimePermissionHandler;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.print.Rp4Printer;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.adapter.ARCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionTabletTempAdapter;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.OrderARInvoiceImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BankListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CurrencyModel;
import com.product.sfa.utils.sqlite.adapter.master.CurrencyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;

import com.product.sfa.utils.sqlite.model.ARCollectionDetailDataModel;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.LocationSettingsStatusCodes;
import com.google.android.gms.tasks.OnSuccessListener;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.DexterError;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.PermissionRequestErrorListener;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import com.product.sfa.customer.customeroperation.customerprofile.NewCustomerProfileActivity;

import static com.product.sfa.utils.volley.Constants.GetCustomerRouteWiseARPHP;
import static com.product.sfa.utils.volley.Constants.GetCustomerRouteWiseARRequestsKeys;
import static com.product.sfa.utils.volley.Constants.GetCustomerRouteWiseARTag;


public class ArCollectionDetailNewActivity extends AppCompact implements ArConfirmFragmentListener, PrintMIP480.PrintCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners, GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener,
        DatePickerDialog.OnDateSetListener,Rp4Printer.Rp4PrinterCallBack,CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    TextView tvQuotationAmt, tvActivityTitle, tvBankName, tvCheckNo, tvCheckDate, tvChequeDate, tvTotalBalanceAmt, amount,
            tvCheckImage, tvCreditLimitAmt, tvGraceLimitAmt, tvHoldAmount, tvEquiAmtInAEd, tvEquiAmtTxt;
    RadioButton rdCash, rdCheque;
    View view, albView;
    ImageView ivBack, ivDate, ivChequePic, ivChequePic2, ivClose, ivClose2, ivCloseRec1, ivCloseRec2, ivMenu, ivAddReceipt, ivAddReceipt2;
    EditText etChequeNo, etPayableAmt;
    Button btnConfirm;
    String tempTable = "N";
    Animation fadeInAnimation;
    String ImageReceipt1 = "N", ImageReceipt2 = "N";
    Spinner spCurrency;
    ArrayList<SpinnerDataModel> spinnerCurrencyList;
    SpinnerAdapter spinnerCurrency;
    String currency;
    CurrencyModel currencyData;
    TextView tvDetails;


    private static ArCollectionDetailNewActivity activity;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    ProgressBar progressBar;
    private ArrayList<ArCollectionMasterModel> masterListWithAllStatus = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list_ARWithAllStatus = new ArrayList<>();
    RelativeLayout rlTitle, rlPdf, rlBack, rlDownloadOutstanding;
    RelativeLayout rlReceipt1CashContainer, rlReceipt2CashContainer, rlReceipt1ChequeContainer, rlReceipt2ChequeContainer;
    TextView tvReceipt1NameCash, tvReceipt1StatusCash, tvReceipt2NameCash, tvReceipt2StatusCash;
    TextView tvReceipt1NameCheque, tvReceipt1StatusCheque, tvReceipt2NameCheque, tvReceipt2StatusCheque;
    ImageView ivAttachIcon1Cash, ivAttachIcon2Cash, ivAttachIcon1Cheque, ivAttachIcon2Cheque;
    View llClearAttachmentsCash, llClearAttachmentsCheque;
    LinearLayout llViewDetail, llChequeDetails;
    CardView cvPdf;
    RadioButton rBtnHardCash, rBtnPos, rBtnOnlinePay;
    RadioGroup llCashType;
    RelativeLayout llAddReceipt;
    final Calendar myCalendar = Calendar.getInstance();
    private static final String IMAGE_DIRECTORY = "/demonuts";
    private final int GALLERY = 1;
    private final int CAMERA = 2;
    private Spinner bankNameSpinner;
    SpinnerAdapter bankNameAdapter;
    private ArrayList<SpinnerDataModel> bankNameList;
    private boolean isImageSet1 = false, isImageSet2 = false;
    private String customer_id, transaction_id, totalCollectedAmt, totalBalanceAmount;
    Bitmap chequeImageBitmap1, chequeImageBitmap2;
    private FusedLocationProviderClient client;
    LocationManager locationManager;
    private LogFile logFile;
    CustomerDataModel cusData;
    //Animation fadeInAnimation;
    long pkey = 0;
    double aedAmount = 0.0;
    String cashSubType, broadcastrecivercalled = "N";
    private final ArrayList<ArCollectionArrayList> item_list = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterList1 = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterList2 = new ArrayList<>();
    LanguageManager languageManager;
    TextView tvTotCreditLimitAmt, tvTotOutstandingAmt, tvTotChequeAmt, tvConsumedCrAmt, tvOrderAmt, tvAvailableCrAmount;
    String Allocatedamt_new = "";

    // @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        try {
        ARCollectionTabletTempAdapter.init(this);
        ARCollectionHeaderTableAdapter.init(this);
        InvoiceHeaderTableAdapter.init(this);
        NewCollectionHeaderTableAdapter.init(this);
        AdvancePaymentHeaderTableAdapter.init(this);
        RouteTableAdapter.init(this);
        PrinterTableAdapter.init(this);
        CusOrderAmtTableAdapter.init(this);
        ARCollectionDetailTableAdapter.init(this);
        ARCollectionTableMasterAdapter.init(this);
        RecentOrderDeliveryHeaderTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        BankListTableAdapter.init(this);
        LocationTableAdapter.init(this);
        CurrencyTableAdapter.init(this);
        setContentView(R.layout.activity_ar_collection_detail_new);

        cast();
        getIntentValues();
        if (StartEndDayProcessSharedPref.getDecimalcount().equals("2")) {
            amount.setHint("0.00");
            //etPayableAmt.setText("0.00");
        } else {
            amount.setHint("0.000");
            //etPayableAmt.setText("0.000");
        }
        etPayableAmt.requestFocus();
        showSoftKeyboard(etPayableAmt);
        checkLocationPermission();
        client = LocationServices.getFusedLocationProviderClient(this);
        setLocationListener();
        getCustomerARDataFromDB(customer_id);
        initValuesToViews();
        listeners();
        setSpinnerCategory();
        setCurrencySpinner();
        initPaymentModeCash();
        isImageSet1 = false;
        isImageSet2 = false;
        llAddReceipt.setVisibility(rBtnHardCash.isChecked() ? View.GONE : VISIBLE);
        removeExistingImage();
        removeExistingImage2();
        if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
//        }
//        catch (Exception e) {
//            showAlertDialog(getResources().getString(R.string.alert), e.getLocalizedMessage().toString(), "OK", "", "","");
//        }
    }

//    @Override
//    protected void onDestroy() {
//        super.onDestroy();
//        if (progressBar != null) {
//            progressBar.dismiss();
//            progressBar = null;
//        }
//        //pbMasterDownload.dismiss();
//       // mHandler = null;
//    }
//
//    @Override
//    protected void onPause() {
//        super.onPause();
//        if (progressBar != null) {
//            progressBar.dismiss();
//            progressBar = null;
//        }
//        //pbMasterDownload.dismiss();
//    }
//
//
//    @Override public void onStop() {
//        super.onStop();
//        if (progressBar != null) {
//            progressBar.dismiss();
//            progressBar = null;
//        }
//    }


    //  @RequiresApi(api = Build.VERSION_CODES.M)
    public void showSoftKeyboard(View view) {
        if (view.requestFocus()) {
            InputMethodManager imm = (InputMethodManager)
                    getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.showSoftInput(view, InputMethodManager.SHOW_IMPLICIT);
        }
    }

    public void hideSoftKeyboard(View view) {
        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        if (imm != null) {
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override
    public void onBackPressed() {
        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            // totalBalanceAmount = getIntent().getStringExtra("totalBalanceAmount");
            // totalCollectedAmt = getIntent().getStringExtra("totalCollectedAmount");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        //  totalBalanceAmount = savedInstanceState.getString("totalBalanceAmount");
        //  totalCollectedAmt = savedInstanceState.getString("totalCollectedAmount");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        //   outState.putString("totalBalanceAmount", totalBalanceAmount);
        //  outState.putString("totalCollectedAmount", totalCollectedAmt);

    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivMenu = albView.findViewById(R.id.iv_menu_ar);
        etChequeNo = findViewById(R.id.et_cheque_ar_Detail);
        ivDate = findViewById(R.id.iv_date_ar_detail);
        ivChequePic = findViewById(R.id.iv_cheque_image_ar_detail);
        //tvCheckImage = findViewById(R.id.tv_check_image_ar_detail);
        btnConfirm = findViewById(R.id.btn_confirm_ar_detail);
        tvBankName = findViewById(R.id.tv_bank);
        tvCheckNo = findViewById(R.id.tv_check_no_ar_detail);
        tvCheckDate = findViewById(R.id.tv_date_label);
        tvChequeDate = findViewById(R.id.tv_cheque_date_ar_detail);
        tvHoldAmount = findViewById(R.id.tv_hold_amount_lbl);
        ivClose = findViewById(R.id.iv_close_ar_detail);
        ivCloseRec1 = findViewById(R.id.iv_close_receipt1_detail);
        ivCloseRec2 = findViewById(R.id.iv_close_receipt2_detail);
        ivClose2 = findViewById(R.id.iv_close_ar_detail_2);
        rdCash = findViewById(R.id.rd_cash_ar_detail);
        rdCheque = findViewById(R.id.rd_cheque_ar_detail);
        ivAddReceipt = findViewById(R.id.iv_add_receipt_ar_collection);
        ivAddReceipt2 = findViewById(R.id.iv_add_receipt_ar_collection_2);
        ivChequePic2 = findViewById(R.id.iv_cheque_image_ar_detail_2);
        llAddReceipt = findViewById(R.id.li_add_receipt);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);

        rlTitle = albView.findViewById(R.id.rl_title);
//        rlPdf = albView.findViewById(R.id.rl_pdf);
//        cvPdf = albView.findViewById(R.id.cv_pdf);
        bankNameSpinner = findViewById(R.id.sp_bank);
        etPayableAmt = findViewById(R.id.et_payable_amt_ar_detail);
        tvQuotationAmt = findViewById(R.id.tv_quotation_amount);
        amount = findViewById(R.id.amount_ar_detail);
        tvEquiAmtInAEd = findViewById(R.id.tv_equi_amt_value);
        llViewDetail = findViewById(R.id.rl_view_ar_detail);
        llChequeDetails = findViewById(R.id.rl_cheque_ar_details);
//        tvTotalBalanceAmt = findViewById(R.id.tv_total_balance_amt_ar_detail);
        rBtnHardCash = findViewById(R.id.rbtn_hard_cash_ar_collection);
        rBtnPos = findViewById(R.id.rbtn_pos_ar_collection);
        rBtnOnlinePay = findViewById(R.id.rbtn_online_pay_ar_collection);
        llCashType = findViewById(R.id.ll_cash_type);
        tvTotCreditLimitAmt = findViewById(R.id.tv_total_credit_limit_amount);
        tvTotOutstandingAmt = findViewById(R.id.tv_total_balance_amt_ar_detail);
        tvTotChequeAmt = findViewById(R.id.tv_Total_cheque_amount);
        tvConsumedCrAmt = findViewById(R.id.tv_consumed_credit_limit_amount);
        tvOrderAmt = findViewById(R.id.tv_order_amount);
        tvAvailableCrAmount = findViewById(R.id.tv_available_credit_amount);
        tvCreditLimitAmt = findViewById(R.id.tv_credit_limit_amount);
        tvGraceLimitAmt = findViewById(R.id.tv_grace_limit_amount);
        tvEquiAmtTxt = findViewById(R.id.tv_equi_amt);
        tvDetails = findViewById(R.id.tv_details_dummy);
        spCurrency = findViewById(R.id.sp_currency);
        spinnerCurrencyList = new ArrayList<>();

        bankNameList = new ArrayList<>();
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
        logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.rl_ar_Collection_detail));
        rlDownloadOutstanding = findViewById(R.id.rl_view_ar_detail_2);

        // Receipt attachment layouts
        rlReceipt1CashContainer = findViewById(R.id.rl_receipt1_cash_container);
        rlReceipt2CashContainer = findViewById(R.id.rl_receipt2_cash_container);
        rlReceipt1ChequeContainer = findViewById(R.id.rl_receipt1_cheque_container);
        rlReceipt2ChequeContainer = findViewById(R.id.rl_receipt2_cheque_container);

        tvReceipt1NameCash = findViewById(R.id.tv_receipt1_name_cash);
        tvReceipt1StatusCash = findViewById(R.id.tv_receipt1_status_cash);
        tvReceipt2NameCash = findViewById(R.id.tv_receipt2_name_cash);
        tvReceipt2StatusCash = findViewById(R.id.tv_receipt2_status_cash);

        tvReceipt1NameCheque = findViewById(R.id.tv_receipt1_name_cheque);
        tvReceipt1StatusCheque = findViewById(R.id.tv_receipt1_status_cheque);
        tvReceipt2NameCheque = findViewById(R.id.tv_receipt2_name_cheque);
        tvReceipt2StatusCheque = findViewById(R.id.tv_receipt2_status_cheque);

        ivAttachIcon1Cash = findViewById(R.id.iv_attach_icon1_cash);
        ivAttachIcon2Cash = findViewById(R.id.iv_attach_icon2_cash);
        ivAttachIcon1Cheque = findViewById(R.id.iv_attach_icon1_cheque);
        ivAttachIcon2Cheque = findViewById(R.id.iv_attach_icon2_cheque);

        llClearAttachmentsCash = findViewById(R.id.ll_clear_attachments_cash);
        llClearAttachmentsCheque = findViewById(R.id.ll_clear_attachments_cheque);
    }

    private void initValuesToViews() {
        ivMenu.setVisibility(VISIBLE);
        CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        tvActivityTitle.setText(getText(R.string.AR_collection));
        rlDownloadOutstanding.setVisibility(View.GONE);
        currency = CustomerTableAdapter.getCurrency(customer_id);
        tvEquiAmtTxt.setText("Equivalent amount in " + LoginSharedPref.getBaseCurrency() + ":");
        if (LoginSharedPref.getBaseCurrency().equals(currency) && cusData.getRcs_EnableMultipleCurrencyAR().equals("N")) {
            tvEquiAmtTxt.setVisibility(View.GONE);
            tvEquiAmtInAEd.setVisibility(View.GONE);
        } else {
            tvEquiAmtTxt.setVisibility(VISIBLE);
            tvEquiAmtInAEd.setVisibility(VISIBLE);
        }
        if (CustomerTableAdapter.getARPaymentSubTypes(customer_id).contains("OP") && LoginSharedPref.getRotSettlement().contains("OP")) {
            rBtnOnlinePay.setVisibility(VISIBLE);
        } else {
            rBtnOnlinePay.setVisibility(View.GONE);
        }
        if (CustomerTableAdapter.getARPaymentSubTypes(customer_id).contains("POS") && LoginSharedPref.getRotSettlement().contains("POS")) {
            rBtnPos.setVisibility(VISIBLE);
        } else {
            rBtnPos.setVisibility(View.GONE);
        }
        if (CustomerTableAdapter.getARPaymentSubTypes(customer_id).contains("HC") && LoginSharedPref.getRotSettlement().contains("HC")) {
            rBtnHardCash.setVisibility(VISIBLE);
            rBtnHardCash.setChecked(true);
            llAddReceipt.setVisibility(View.GONE);
            removeExistingImage();
            removeExistingImage2();

        } else {
            rBtnHardCash.setVisibility(View.GONE);
            rBtnHardCash.setChecked(false);
            if (CustomerTableAdapter.getARPaymentSubTypes(customer_id).contains("POS") && LoginSharedPref.getRotSettlement().contains("POS")) {
                rBtnPos.setChecked(true);
                rBtnOnlinePay.setChecked(false);
                llAddReceipt.setVisibility(VISIBLE);
                removeExistingImage();
                removeExistingImage2();
            } else if (CustomerTableAdapter.getARPaymentSubTypes(customer_id).contains("OP") && LoginSharedPref.getRotSettlement().contains("OP")) {
                rBtnOnlinePay.setChecked(true);
                rBtnPos.setChecked(false);
                llAddReceipt.setVisibility(VISIBLE);
                removeExistingImage();
                removeExistingImage2();
            }
        }

    }


    private void setSpinnerCategory() {
        bankNameList.clear();
        SpinnerDataModel model = new SpinnerDataModel();
        model.setName(getResources().getString(R.string.Select_Bank));
        model.setId("0");
        if (languageManager.getLang().equals("en")) {
            bankNameList = BankListTableAdapter.getBankListMaster();
        } else if (languageManager.getLang().equals("ar")) {
            bankNameList = BankListTableAdapter.getBankListMasterArabic();
        }
        bankNameList.add(0, model);
        bankNameAdapter = new SpinnerAdapter(ArCollectionDetailNewActivity.this, bankNameList);
        bankNameSpinner.setAdapter(bankNameAdapter);
    }

    private void setCurrencySpinner() {
        CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        //  ArrayList<ReasonModel> sections = CurrencyTableAdapter.getAllReason(Type);
        currency = CustomerTableAdapter.getCurrency(customer_id);
//        for (int i = 0; i < 2; i++) {
//            SpinnerDataModel model = new SpinnerDataModel();
//            if(i==0) {
//                model.setName(LoginSharedPref.getBaseCurrency());
//                model.setId(String.valueOf(i));
//            }
//            if(i==1){
//                if(!currency.equals("")) {
//                    model.setName(currency);
//                    model.setId("1");
//                }
//            }
//            spinnerCurrencyList.add(model);
//        }
        ArrayList<CurrencyModel> currencylist = CurrencyTableAdapter.getAllCurrrency();
        spinnerCurrencyList.clear();

        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(LoginSharedPref.getBaseCurrency());
        spinnerCurrencyList.add(dataModel);
        // if(!LoginSharedPref.getBaseCurrency().equals(currency)) {
        if (!(LoginSharedPref.getBaseCurrency().equals(currency)) && cusData.getRcs_EnableMultipleCurrencyAR().equals("Y")) {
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


        spinnerCurrency = new SpinnerAdapter(ArCollectionDetailNewActivity.this, spinnerCurrencyList);
        spCurrency.setAdapter(spinnerCurrency);
    }


    private String addCurrencySign(String digits) {

        int minussign = 0;
        String string = ""; // Your currency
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
        } else if (digits.length() == 3) {
            string += "0." + digits;
            Log.d("TextWatcher", "length 3 " + string);
        }


        if (minussign == 1) {
            string = "-" + string;
        }
        return string;
    }

    private String addCurrencySignDynamic(String digits, String decimalPlacesStr) {
        int minusSign = 0;
        String string = "";

        // Parse decimalPlaces from String safely
        int decimalPlaces = 2; // default
        try {
            decimalPlaces = Integer.parseInt(decimalPlacesStr);
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }

        // Handle negative numbers
        if (digits.contains("-")) {
            digits = digits.replace("-", "");
            minusSign = 1;
        }

        // Handle empty input
        if (digits.length() == 0) {
            string = "0.";
            for (int i = 0; i < decimalPlaces; i++) {
                string += "0";
            }
        }
        // When digits length greater than decimal places
        else if (digits.length() > decimalPlaces) {
            String intPart = digits.substring(0, digits.length() - decimalPlaces);
            String decimalPart = digits.substring(digits.length() - decimalPlaces);
            string = intPart + "." + decimalPart;
        }
        // When digits length less than or equal to decimal places
        else {
            string = "0.";
            for (int i = 0; i < decimalPlaces - digits.length(); i++) {
                string += "0";
            }
            string += digits;
        }

        // Add minus sign if needed
        if (minusSign == 1) {
            string = "-" + string;
        }

        return string;
    }

    private void takeCameraImage() {
        Dexter.withActivity(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
//                            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//                            if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
//                                startActivityForResult(takePictureIntent, 101);
//                            }
                            dispatchTakePictureIntent();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions, PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }

    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 101);
    }


    private void AskPermission() {
        Dexter.withActivity(this)
                .withPermissions(
                        Manifest.permission.CAMERA,
                        Manifest.permission.READ_MEDIA_IMAGES
                )
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            takeCameraImage();
                        }
                        if (report.isAnyPermissionPermanentlyDenied()) {
                            openSettings();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions, PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                })
                .check();

    }

    private void AskPermissionBelowSdk33() {
        Dexter.withContext(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            takeCameraImage();
                        }
                        if (report.isAnyPermissionPermanentlyDenied()) {
                            openSettings();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions, PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }


    //  @RequiresApi(api = Build.VERSION_CODES.M)
    private void listeners() {

        requestMultiplePermissions();
        rlReceipt1ChequeContainer.setOnClickListener(v -> {
            ImageReceipt1 = "Y";
            ImageReceipt2 = "N";
            if (isImageSet1) {
                viewSelectedImage();
            } else {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    AskPermission();
                } else {
                    AskPermissionBelowSdk33();
                }
            }
        });

        rlReceipt2ChequeContainer.setOnClickListener(v -> {
            if (chequeImageBitmap1 == null) {
                Toast.makeText(ArCollectionDetailNewActivity.this, getResources().getString(R.string.Please_select_first_image), Toast.LENGTH_SHORT).show();
            } else {
                ImageReceipt2 = "Y";
                ImageReceipt1 = "N";
                if (isImageSet2) {
                    viewSelectedImage2();
                } else {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        AskPermission();
                    } else {
                        AskPermissionBelowSdk33();
                    }
                }
            }
        });

        rlReceipt1CashContainer.setOnClickListener(v -> {
            ImageReceipt1 = "Y";
            ImageReceipt2 = "N";
            if (isImageSet1) {
                viewSelectedImage();
            } else {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    AskPermission();
                } else {
                    AskPermissionBelowSdk33();
                }
            }
        });

        rlReceipt2CashContainer.setOnClickListener(v -> {
            if (chequeImageBitmap1 == null) {
                Toast.makeText(ArCollectionDetailNewActivity.this, getResources().getString(R.string.Please_select_first_image), Toast.LENGTH_SHORT).show();
            } else {
                ImageReceipt2 = "Y";
                ImageReceipt1 = "N";
                if (isImageSet2) {
                    viewSelectedImage2();
                } else {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        AskPermission();
                    } else {
                        AskPermissionBelowSdk33();
                    }
                }
            }
        });

        llClearAttachmentsCash.setOnClickListener(v -> {
            removeExistingImage();
            removeExistingImage2();
        });

        llClearAttachmentsCheque.setOnClickListener(v -> {
            removeExistingImage();
            removeExistingImage2();
        });
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
            }
        });


        btnConfirm.setOnClickListener(v -> {
            btnConfirm.startAnimation(fadeInAnimation);
            masterList1.clear();
            masterList1 = ARCollectionTabletTempAdapter.getARMasterDataDB(customer_id);
            Log.d("size", String.valueOf(masterList1.size()));
            Log.d("getARManualAlloc", StartEndDayProcessSharedPref.getARManualAlloc());
            String ARManualAlloc = StartEndDayProcessSharedPref.getARManualAlloc();
            if ((ARManualAlloc.equals("Y")) && (masterList1.size() == 0)) {
                customAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Allocate_amount_Invoices), getResources().getString(R.string.ok), "", null, "");

            } else if ((!checkEnteredData().equals(Variables.ALL_OK)) && rdCheque.isChecked()) {
                customToastCall(checkEnteredData(), false, 0);
            } else if (!checkIfAmtEntered().equals(Variables.ALL_OK)) {
                customToastCall(checkIfAmtEntered(), false, 0);
            } else {
                if (rdCash.isChecked()) {
                    CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                    if (rBtnPos.isChecked() || rBtnOnlinePay.isChecked() || rBtnHardCash.isChecked()) {
                        if (rBtnHardCash.isChecked()) {
                            if ("1".equals(cusData.getAR_HC_Rcpt_imgMand())) {
                                if (chequeImageBitmap1 == null) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_cash_receipt), getResources().getString(R.string.ok), "", "start", null);
                                    return;
                                }
                            } else if ("2".equals(cusData.getAR_HC_Rcpt_imgMand())) {
                                if (chequeImageBitmap1 == null || chequeImageBitmap2 == null) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_cash_receipt), getResources().getString(R.string.ok), "", "start", null);
                                    return;
                                }
                            }
                        } else if (rBtnPos.isChecked()) {
                            if ("1".equals(cusData.getAR_POS_Rcpt_imgMand())) {
                                if (chequeImageBitmap1 == null) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_cash_receipt), getResources().getString(R.string.ok), "", "start", null);
                                    return;
                                }
                            } else if ("2".equals(cusData.getAR_POS_Rcpt_imgMand())) {
                                if (chequeImageBitmap1 == null || chequeImageBitmap2 == null) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_cash_receipt), getResources().getString(R.string.ok), "", "start", null);
                                    return;
                                }
                            }
                        } else if (rBtnOnlinePay.isChecked()) {
                            if ("1".equals(cusData.getAR_OP_Rcpt_imgMand())) {
                                if (chequeImageBitmap1 == null) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_cash_receipt), getResources().getString(R.string.ok), "", "start", null);
                                    return;
                                }
                            } else if ("2".equals(cusData.getAR_OP_Rcpt_imgMand())) {
                                if (chequeImageBitmap1 == null || chequeImageBitmap2 == null) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_cash_receipt), getResources().getString(R.string.ok), "", "start", null);
                                    return;
                                }
                            }
                        }

                    }
                } else if (rdCheque.isChecked()) {
                    CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                    if ("1".equals(cusData.getAR_CH_Rcpt_imgMand())) {
                        if (chequeImageBitmap1 == null) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Add_Cheque_image), getResources().getString(R.string.ok), "", "start", null);
                            return;
                        }
                    } else if ("2".equals(cusData.getAR_CH_Rcpt_imgMand())) {
                        if (chequeImageBitmap1 == null || chequeImageBitmap2 == null) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Add_Cheque_image), getResources().getString(R.string.ok), "", "start", null);
                            return;
                        }
                    }
                }
                setLocationListener();
                customAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_add_this_Ar_Collection), getResources().getString(R.string.yes), getResources().getString(R.string.no), null, "Confirm");

            }
        });

        rdCheque.setOnClickListener(v -> {
            if (rdCheque.isChecked()) {
                initPaymentModeCheque();
                llCashType.setVisibility(View.GONE);
                llChequeDetails.setVisibility(VISIBLE);
                llAddReceipt.setVisibility(View.GONE);
                removeExistingImage();
                removeExistingImage2();
            }
        });

        rdCash.setOnClickListener(v -> {
            if (rdCash.isChecked()) {
                llCashType.setVisibility(VISIBLE);
                initPaymentModeCash();
                llChequeDetails.setVisibility(View.GONE);
                // llAddReceipt.setVisibility(rBtnHardCash.isChecked() ? View.GONE : VISIBLE);
                removeExistingImage();
                removeExistingImage2();
            }
        });
        rBtnHardCash.setOnClickListener(v -> {
            if (rBtnHardCash.isChecked()) {
                llAddReceipt.setVisibility(View.GONE);
                removeExistingImage();
                removeExistingImage2();
            }
        });

        rBtnOnlinePay.setOnClickListener(v -> {
            if (rBtnOnlinePay.isChecked()) {
                llAddReceipt.setVisibility(VISIBLE);
                removeExistingImage();
                removeExistingImage2();

            }
        });
        rBtnPos.setOnClickListener(v -> {
            if (rBtnPos.isChecked()) {
                llAddReceipt.setVisibility(VISIBLE);
                removeExistingImage();
                removeExistingImage2();

            }

        });

//        DatePickerDialog.OnDateSetListener date = (view, year, monthOfYear, dayOfMonth) -> {
//
//            myCalendar.set(Calendar.YEAR, year);
//            myCalendar.set(Calendar.MONTH, monthOfYear);
//            myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
//            updateLabel();
//        };

        tvChequeDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog();
            }
        });


        amount.setOnClickListener(v -> {
            etPayableAmt.requestFocus();
            showSoftKeyboard(etPayableAmt);
            //amount.setVisibility(View.GONE);
            //amount.setEnabled(false);
            //etPayableAmt.setSelection(etPayableAmt.getText().length());

        });
        etPayableAmt.addTextChangedListener(new TextWatcher() {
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

//                if(StartEndDayProcessSharedPref.getDecimalcount().equals("2")) {
//                    amount.setText(addCurrencySign(s.toString()));
//                }
//                else {
//                    amount.setText(addCurrencySignfor3decimalplaces(s.toString()));
//                }
                currencyData = CurrencyTableAdapter.getSingleCurrencyDetails(
                        spinnerCurrencyList.get(spCurrency.getSelectedItemPosition()).getName()
                );

// Get decimal places from currency
                String decimalPlaces = currencyData.getDecimalPlaces();

// Format the amount dynamically
                amount.setText(addCurrencySignDynamic(s.toString(), decimalPlaces));
                // amount.setText(addCurrencySign(s.toString()));
                if (!(amount.getText().toString().equals(""))) {
                    String test = amount.toString();
                    char first = test.charAt(0);
                    if (amount.getText().length() != 0) {
                        if (String.valueOf(first).equals(".")) {
                            etPayableAmt.setError(getResources().getString(R.string.Amount_should_start_with_a_digit));
                            amount.setError(getResources().getString(R.string.Amount_should_start_with_a_digit));
                        } else {
                            double enteredValue = Double.parseDouble(amount.getText().toString());
                            if (LoginSharedPref.getBaseCurrency().equals(spinnerCurrencyList.get(spCurrency.getSelectedItemPosition()).getName())) {

                                if (enteredValue > getTotalBalance()) {
                                    // customToastCall("Amount cannot be higher than total amount to pay", false, 0);
                                    etPayableAmt.setError(getResources().getString(R.string.Amount_cannot_be_higher_than_total_amount_to_pay));
                                    amount.setError(getResources().getString(R.string.Amount_cannot_be_higher_than_total_amount_to_pay));
                                } else {
                                    etPayableAmt.setError(null);
                                    amount.setError(null);
                                    resetAllocatedAmt();
                                    allocateAmountsToInvoices(Double.parseDouble(amount.getText().toString()));
                                    convertToTransactionCurrency(spinnerCurrencyList.get(spCurrency.getSelectedItemPosition()).getName(), amount.getText().toString());
                                }
                            } else {
                                if (enteredValue > getTotalBalanceInPayCurrency()) {
                                    // customToastCall("Amount cannot be higher than total amount to pay", false, 0);
                                    etPayableAmt.setError(getResources().getString(R.string.Amount_cannot_be_higher_than_total_amount_to_pay));
                                    amount.setError(getResources().getString(R.string.Amount_cannot_be_higher_than_total_amount_to_pay));
                                } else {
                                    etPayableAmt.setError(null);
                                    amount.setError(null);
                                    resetAllocatedAmt();
                                    allocateAmountsToInvoices(Double.parseDouble(amount.getText().toString()));
                                    convertToTransactionCurrency(spinnerCurrencyList.get(spCurrency.getSelectedItemPosition()).getName(), amount.getText().toString());

                                }
                            }
                            // ar_adapter.notifyDataSetChanged();
                        }

                    }

                }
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
        etPayableAmt.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_DONE) {
                hideSoftKeyboard(v);
                return true;
            }
            return false;
        });

        etChequeNo.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_DONE) {
                hideSoftKeyboard(v);
                return true;
            }
            return false;
        });
        llViewDetail.setOnClickListener(v -> {
            //  ARCollectionTabletTempAdapter.delete();
            llViewDetail.startAnimation(fadeInAnimation);

            CustomerDataModel cusData = CustomerTableAdapter.getSingleARManual(customer_id);
            Log.d("amount", amount.getText().toString());
            if (amount.getText().toString().length() > 0) {
                if (Double.parseDouble(amount.getText().toString()) <= (getTotalBalance())) {
                    Intent intent;
//                    if (cusData.getARManual().equals("Y")) {
                    if (StartEndDayProcessSharedPref.getARManualAlloc().equals("Y")) {

                        if (amount.getText().toString().equals("0.00") || amount.getText().toString().equals("0.000")) {
                            intent = new Intent(ArCollectionDetailNewActivity.this, ArCollectionListActivityNew.class);
                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("transaction_id", transaction_id);
                            // String amt = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(amount.getText().toString()));
                            String amt = String.format(Locale.US, "%." + currencyData.getDecimalPlaces() + "f", aedAmount);
                            intent.putExtra("totalCollectedAmount", amt);
                            startActivity(intent);
                        } else {
//                            intent = new Intent(ArCollectionDetailNewActivity.this, ArCollectionListManualActivity.class);
//                            intent.putExtra("customer_id", customer_id);
//                            intent.putExtra("transaction_id", transaction_id);
////                            String amt = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(amount.getText().toString()));
//                            String amt = String.format(Locale.US,"%."+ currencyData.getDecimalPlaces()+"f", aedAmount);
//                            intent.putExtra("totalCollectedAmount", amt);
//                            intent.putExtra("flag", tempTable);
//                            startActivityForResult(intent,1);
                            intent = new Intent(ArCollectionDetailNewActivity.this, ArCollectionListManualActivitynew.class);
                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("transaction_id", transaction_id);
//                            String amt = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(amount.getText().toString()));
                            String amt = String.format(Locale.US, "%." + currencyData.getDecimalPlaces() + "f", aedAmount);
                            intent.putExtra("totalCollectedAmount", amt);
                            intent.putExtra("flag", tempTable);
                            startActivityForResult(intent, 1);

                        }
                    } else {
                        intent = new Intent(ArCollectionDetailNewActivity.this, ArCollectionListActivityNew.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
//                        String amt = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(amount.getText().toString()));
                        String amt = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", aedAmount);
                        intent.putExtra("totalCollectedAmount", amt);
                        startActivity(intent);
                    }

                } else {
                    customAlertDialog(getResources().getString(R.string.Alert), getResources().getString(R.string.Current_outstanding_is_less_than_zero_you_can_not_proceed_further), getResources().getString(R.string.ok), "", null, "");

                }
            } else {
                Intent intent;
//                if (cusData.getARManual().equals("Y")) {
                if (StartEndDayProcessSharedPref.getARManualAlloc().equals("Y")) {
                    intent = new Intent(ArCollectionDetailNewActivity.this, ArCollectionListManualActivitynew.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    String amt = "0.0";
                    intent.putExtra("totalCollectedAmount", amt);
                    intent.putExtra("flag", tempTable);
                    startActivityForResult(intent, 1);
                } else {
                    intent = new Intent(ArCollectionDetailNewActivity.this, ArCollectionListActivityNew.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    String amt = "0.0";
                    intent.putExtra("totalCollectedAmount", amt);
                    startActivity(intent);
                }

                //  customToastCall("Enter Amount", false, 0);
            }
        });
        rlDownloadOutstanding.setOnClickListener(v -> {
            masterList1.clear();
            masterList1 = ARCollectionTabletTempAdapter.getARMasterDataDB(customer_id);

            rlDownloadOutstanding.startAnimation(fadeInAnimation);
            float invoiceCount = InvoiceHeaderTableAdapter.getInvoiceCount(transaction_id);
            float arCount = ARCollectionHeaderTableAdapter.getARCount(transaction_id);
            float OrderCount = NewCollectionHeaderTableAdapter.getCollectionCountCusOptn(transaction_id);
            float advPaymentCount = AdvancePaymentHeaderTableAdapter.getDoneCount(transaction_id);
            if (invoiceCount > 0 || arCount > 0 || OrderCount > 0 || advPaymentCount > 0) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_done_some_transactions_on_these_visit), getResources().getString(R.string.ok), "", "", "");
            } else if (masterList1.size() > 0) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_manually_allocated), getResources().getString(R.string.ok), "", "", "");
            } else {
                getDownloadedData();
            }
        });
        tvDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String chequeAmountStr = tvTotChequeAmt.getText().toString();
                double chequeAmount = 0.0;
                if (chequeAmountStr.contains("(")) {
                    chequeAmountStr = chequeAmountStr.split("\\(")[0].trim(); // Removes "(1)"
                }
                chequeAmount = Double.parseDouble(chequeAmountStr);

                if (chequeAmount > 0) {
                    // tvHoldAmount.setText(getResources().getString(R.string.total_hold_amount_click_to_view_details));
                    Intent intent = new Intent(ArCollectionDetailNewActivity.this, HoldAmountDetailsActivity.class);
                    intent.putExtra("cusid", customer_id);
                    startActivity(intent);
                }
            }
        });
        // Set an OnClickListener on the TextView
//        tvTotChequeAmt.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                String chequeAmountStr = tvTotChequeAmt.getText().toString();
//                double chequeAmount = 0.0;
//                if (chequeAmountStr.contains("(")) {
//                    chequeAmountStr = chequeAmountStr.split("\\(")[0].trim(); // Removes "(1)"
//                }
//                chequeAmount = Double.parseDouble(chequeAmountStr);
//
//                if (chequeAmount > 0) {
//                    tvDetails.setVisibility(VISIBLE);
//                   // tvHoldAmount.setText(getResources().getString(R.string.total_hold_amount_click_to_view_details));
//                    Intent intent = new Intent(ArCollectionDetailNewActivity.this, HoldAmountDetailsActivity.class);
//                    intent.putExtra("cusid", customer_id);
//                    startActivity(intent);
//                } else {
//                    tvHoldAmount.setText(getResources().getString(R.string.Total_Hold_Amount));
//                }
//            }
//        });
        spCurrency.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (StartEndDayProcessSharedPref.getDecimalcount().equals("2")) {
                    amount.setText("0.00");
                    //etPayableAmt.setText("0.00");
                } else {
                    amount.setText("0.000");
                    //etPayableAmt.setText("0.000");
                }
                etPayableAmt.setText("");
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });


        ivMenu.setOnClickListener(v -> {
            PopupMenu menuObject = new PopupMenu(this, v);
            menuObject.inflate(R.menu.eligeblepromotion);


            //if (!(LoginSharedPref.getRouteType().equals("DL") || LoginSharedPref.getRouteType().equals("OD"))) {
            MenuItem menuItem = menuObject.getMenu().findItem(R.id.delivery_note_cancel);
            menuItem.setVisible(false); // Hides the menu item

            MenuItem menuItem1 = menuObject.getMenu().findItem(R.id.delivery_note_no);
            menuItem1.setVisible(false); // Hides the menu item
            MenuItem menuItem2 = menuObject.getMenu().findItem(R.id.delivery_note_lpo);
            menuItem2.setVisible(false); // Hides the menu item

            MenuItem menuItem3 = menuObject.getMenu().findItem(R.id.eli_prtn);
            menuItem3.setVisible(false); // Hides the menu item
            MenuItem menuItem4 = menuObject.getMenu().findItem(R.id.cus_itemlist);
            menuItem4.setVisible(false); // Hides the menu item
            //}

            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                @Override
                public boolean onMenuItemClick(MenuItem item) {
                    switch ((item.getItemId())) {
                        case R.id.cus_profile:

//                            Intent intent2 = new Intent(ArCollectionDetailNewActivity.this, CustomerProfileActivity.class);
                            Intent intent2 = new Intent(ArCollectionDetailNewActivity.this, NewCustomerProfileActivity.class);
                            intent2.putExtra("customer_id", customer_id);
                            intent2.putExtra("transaction_id", transaction_id);
                            //intent2.putExtra("page", "SL");
                            startActivity(intent2);

                            return true;
                        case R.id.kpi:

                            Intent intent3 = new Intent(ArCollectionDetailNewActivity.this, KPIsActivity.class);
                            intent3.putExtra("customer_id", customer_id);
                            intent3.putExtra("transaction_id", transaction_id);
                            intent3.putExtra("frompage", "inside_customer");
                            //intent3.putExtra("page", "SL");
                            startActivity(intent3);

                            return true;
                        case R.id.insights:

                            Intent intent4 = new Intent(ArCollectionDetailNewActivity.this, KPICusOpActivity.class);
                            intent4.putExtra("customer_id", customer_id);
                            intent4.putExtra("transaction_id", transaction_id);
                            //intent4.putExtra("page", "SL");
                            startActivity(intent4);

                            return true;

                    }
                    return true;
                }
            });
            menuObject.show();
        });


    }

    private void convertToTransactionCurrency(String currencyCode, String amount) {
        currencyData = CurrencyTableAdapter.getSingleCurrencyDetails(currencyCode);
//        if((Double.parseDouble(amount) !=0)) {
        aedAmount = Double.parseDouble(amount) * Double.parseDouble(currencyData.getConversionValue());
//        }
        Allocatedamt_new = String.format(Locale.US, "%." + currencyData.getDecimalPlaces() + "f", aedAmount);
        tvEquiAmtInAEd.setText(String.format(Locale.US, "%,." + currencyData.getDecimalPlaces() + "f", aedAmount));

    }

    private void getDownloadedData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetCustomerRouteWiseARPHP)
                    .setTag(GetCustomerRouteWiseARTag)
                    .setListener(this)
                    .setKeys(GetCustomerRouteWiseARRequestsKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), customer_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }


    private void updateLabel() {
        String myFormat = "dd/MM/yy"; //In which you need put here
        SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);

        tvChequeDate.setText(sdf.format(myCalendar.getTime()));
    }

    private void showDatePickerDialog() {

        changeLanguage("en");

        Calendar gc = Calendar.getInstance();
        gc.add(Calendar.DATE, 1);
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                this,
                Calendar.getInstance().get(Calendar.YEAR),
                Calendar.getInstance().get(Calendar.MONTH),
                Calendar.getInstance().get(Calendar.DAY_OF_MONTH)
        );

        datePickerDialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialog) {
                if (languageManager.getLang().equals("ar")) {
                    changeLanguage("ar");
                }
            }
        });
        datePickerDialog.setCancelable(false);
        datePickerDialog.show();
    }

    private void changeLanguage(String langCode) {
        Locale locale = new Locale(langCode);
        Locale.setDefault(locale);
        Resources resources = this.getResources();
        Configuration configuration = resources.getConfiguration();
        configuration.locale = locale;
        configuration.setLayoutDirection(locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }


    private void clearData() {
        item_list.clear();
    }

    private void getCustomerData() {
        clearData();
        for (int i = 0; i < masterList.size(); i++) {
            ArCollectionArrayList model = new ArCollectionArrayList();
            model.setInvoiceID(masterList.get(i).getInvId());
            model.setInvoiceNumber(masterList.get(i).getInvNumber());
            model.setInvoiceAmount(masterList.get(i).getInvTotalAmt());
            model.setBalanceAmount(masterList.get(i).getInvBalance());
            model.setPdcamount(masterList.get(i).getPdcAmount());
            model.setAllocatedAmount("0");
            model.setMode_status(masterList.get(i).getMode_status());
            model.setInvoiceDate(masterList.get(i).getDate());
            item_list.add(model);
        }
        item_list_ARWithAllStatus.clear();
        for (int i = 0; i < masterListWithAllStatus.size(); i++) {
            ArCollectionArrayList model = new ArCollectionArrayList();
            model.setInvoiceID(masterListWithAllStatus.get(i).getInvId());
            model.setInvoiceNo(masterListWithAllStatus.get(i).getInvNumber());
            model.setInvAmount(masterListWithAllStatus.get(i).getInvTotalAmt());
            model.setBalAmount(masterListWithAllStatus.get(i).getInvBalance());
            model.setPdcamount(masterListWithAllStatus.get(i).getPdcAmount());
            model.setAllocatedAmount("0");
            model.setDate(masterListWithAllStatus.get(i).getDate());
            item_list_ARWithAllStatus.add(model);
        }
        //tvTotOutstandingAmt.setText(String.format(Locale.US,"%s", getTotalBalance()));


        cusData = CustomerTableAdapter.getSingleRouteCustomers(customer_id);
        String strCreditLimit = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(cusData.getRcs_TotalCreditLimit()));
        String strGraceLimit = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(cusData.getRcs_Grace_Amount()));
        tvGraceLimitAmt.setText(strGraceLimit);
        double creditLimit = Double.parseDouble(strCreditLimit.replace(",", ""));
        double graceLimit = Double.parseDouble(strGraceLimit.replace(",", ""));
        double total = creditLimit;
        double creditAmt = creditLimit - graceLimit;
        String strCreditAmt = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", creditAmt);
        tvCreditLimitAmt.setText(strCreditAmt);
        String strTotalCreditLimit = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total);
        tvTotCreditLimitAmt.setText(strTotalCreditLimit);
        tvConsumedCrAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", getTotalBalance() + getTotalPDC()));
        ///tvTotChequeAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", getTotalPDC()));
        //tvTotChequeAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", getTotalPDC()));
        //String count=ARCollectionHeaderTableAdapter.getHoldAmountCount(customer_id);
        //String value=ARCollectionHeaderTableAdapter.getHoldAmountValue(customer_id);
        //String count=String.valueOf(getTotalPDCcount());
        //String value=String.valueOf(getTotalPDC());

        String value = ARCollectionHeaderTableAdapter.getHoldAmountValueNew(customer_id);
        String count = ARCollectionHeaderTableAdapter.getHoldAmountCountNew(customer_id);
        tvTotChequeAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                Double.parseDouble(value)) + "(" + count + ")");

        tvOrderAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", getTotalOrderAmt()));
        tvQuotationAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", getTotalQuotationAmt()));

        double tot = 0.00;
        tot = getTotalBalance() + getTotalQuotationAmt() + getTotalOrderAmt() + getTotalPDC();
        tvTotOutstandingAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", getTotalBalance()));
        double avail = 0.00;
        avail = Double.parseDouble(cusData.getRcs_TotalCreditLimit()) - tot;
        tvAvailableCrAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", avail));
        String chequeAmountStr = tvTotChequeAmt.getText().toString();
        double chequeAmount = 0.0;
        chequeAmountStr = chequeAmountStr.replace(",", ""); // Remove the comma
        String amountOnly = chequeAmountStr.split("\\(")[0].trim(); // Gets "0.000"
        chequeAmount = Double.parseDouble(amountOnly);
//        chequeAmount = Double.parseDouble(chequeAmountStr);
//        if (chequeAmount > 0) {
//            tvHoldAmount.setText(getResources().getString(R.string.total_hold_amount_click_to_view_details));
//        } else {
//            tvHoldAmount.setText(getResources().getString(R.string.Total_Hold_Amount));
//        }

    }

    private double getTotalQuotationAmt() {

        double total = 0.000;
        //total= Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getTotalAmount(customer_id));
        total = CusOrderAmtTableAdapter.getTotalQuoattionAmount(customer_id);

        String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total);
        return Double.parseDouble(strTotal);

    }

    private double getTotalOrderAmt() {

        double total = 0.000;
        //total= Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getTotalAmount(customer_id));
        total = CusOrderAmtTableAdapter.getTotalOrderAmount(customer_id);
        String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total);
        return Double.parseDouble(strTotal);

    }

    private double getTotalPDC() {
        if (item_list_ARWithAllStatus.size() > 0) {
            double total = 0.00;
            for (int i = 0; i < item_list_ARWithAllStatus.size(); i++) {
                total = Double.parseDouble(item_list_ARWithAllStatus.get(i).getPdcamount()) + total;
            }
            String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total);
            return Double.parseDouble(strTotal);
        } else {
            return 0.00;
        }
    }

    private void getCustomerARDataFromDB(String cusID) {
        masterList.clear();
        masterList = ARCollectionTableMasterAdapter.getARMasterData(cusID);
        masterListWithAllStatus.clear();
        masterListWithAllStatus = ARCollectionTableMasterAdapter.getARMasterDataWithAllStatus(cusID);
        getCustomerData();
        if (masterList.isEmpty()) {
            customAlertDialog("", getResources().getString(R.string.No_Collection_Data_available_for_this_customer), getResources().getString(R.string.ok), "", null, "Nodata");
        }
    }

    private void resetAllocatedAmt() {
        for (int i = 0; i < item_list.size(); i++) {
            item_list.get(i).setAllocatedAmount("0.00");
        }
    }

    private void allocateAmountsToInvoices(Double amt) {
        double total = amt;
        if (total != 0.00) {
            double minusBalTotal = 0.0;
            if (item_list.size() > 0) {
                for (int i = 0; i < item_list.size(); i++) {
                    if (Double.parseDouble(item_list.get(i).getBalanceAmount()) < 0.0) {
                        minusBalTotal = minusBalTotal + Double.parseDouble(item_list.get(i).getBalanceAmount());
                    }
                }
            }
            if (item_list.size() > 0) {
                total = total - minusBalTotal;
                boolean doneflag = false;
                for (int i = 0; i < item_list.size(); i++) {
                    double balance = Double.parseDouble(item_list.get(i).getBalanceAmount());
                    if (balance > 0.0) {

                        if (!doneflag) {
                            if (balance <= total) {
                                String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", balance);
                                item_list.get(i).setAllocatedAmount(strTotal);
                                total = total - balance;
                            } else {
                                String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total);
                                item_list.get(i).setAllocatedAmount(strTotal);
                                total = 0;
                                //break;
                                doneflag = true;
                            }
                        }
                    } else {
                        String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", balance);
                        item_list.get(i).setAllocatedAmount(strTotal);
                    }
                }
            }
        }
        totalCollectedAmt = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", amt);
        double currentBalance = getTotalBalance() - amt;
        totalBalanceAmount = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", currentBalance);
    }

    private double getTotalBalance() {
        if (item_list.size() > 0) {
            double total = 0.0;
            for (int i = 0; i < item_list.size(); i++) {
                total = Double.parseDouble(item_list.get(i).getBalanceAmount()) + total;
            }
            String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total);
            return Double.parseDouble(strTotal);
        } else {
            return 0;
        }
    }

    private void insertArCollectionDetailToDB(String headerID) {
        cusData = CustomerTableAdapter.getSingleARManual(customer_id);
        masterList1.clear();
        masterList1 = ARCollectionTabletTempAdapter.getARMasterDataDB(customer_id);
        if (masterList1.size() == 0) {

        } else {

//            if (cusData.getARManual().equals("Y")){
            if (StartEndDayProcessSharedPref.getARManualAlloc().equals("Y")) {
                item_list.clear();

                for (int i = 0; i < masterList1.size(); i++) {
                    ArCollectionArrayList model = new ArCollectionArrayList();
                    model.setIndex(i);
                    model.setInvoiceID(masterList1.get(i).getInvId());
                    model.setInvoiceNumber(masterList1.get(i).getInvNumber());
                    model.setInvoiceAmount(masterList1.get(i).getInvTotalAmt());
                    model.setBalanceAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(masterList1.get(i).getInvBalance())));
                    model.setAllocatedAmount(masterList1.get(i).getStatus());
                    model.setInvoiceDate(masterList1.get(i).getDate());
                    cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                    long creditlimitdays = Long.parseLong(cusData.getRcs_CreditDays());

                    item_list.add(model);

                }
            }
        }
        ARCollectionDetailDataModel data = new ARCollectionDetailDataModel();
        String head = "\n\t" + "InVoiceID" + "   " + "InVoiceAmt" + "   " + "InVoiceDate" +
                "   " + "InVoiceNumber" + "   " + "AllocatedAmt";
//        logFile.generateValueLog(head);
        for (int i = 0; i < item_list.size(); i++) {
            data.setInvId(item_list.get(i).getInvoiceID());
            data.setCusID(customer_id);
            data.setTransactionID(transaction_id);
            data.setInvAmt(item_list.get(i).getInvoiceAmount());
            data.setInvDate(item_list.get(i).getInvoiceDate());
            data.setInvNumber(item_list.get(i).getInvoiceNumber());
            data.setAllocatedAmt(item_list.get(i).getAllocatedAmount());
//            data.setBalanceAmt(item_list.get(i).getBalanceAmount());
            data.setBalanceAmt(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_list.get(i).getBalanceAmount())));
            data.setHeaderID(headerID);
            data.setStatus(Variables.STATUS_DB_INSERTED);
            data.setMode_status(item_list.get(i).getMode_status());
            pkey = ARCollectionDetailTableAdapter.insertArCollectionData(data);
            String value = "    " + item_list.get(i).getInvoiceID() + "           " +
                    item_list.get(i).getInvoiceAmount() + "         " + item_list.get(i).getInvoiceDate() +
                    "        " + item_list.get(i).getInvoiceNumber() + "         " + item_list.get(i).getAllocatedAmount();
//            logFile.generateValueLog(value);
        }
        cusData = CustomerTableAdapter.getSingleARManual(customer_id);
//        if (cusData.getARManual().equals("Y")){
        if (StartEndDayProcessSharedPref.getARManualAlloc().equals("Y")) {
            masterList1 = ARCollectionTabletTempAdapter.getARMasterDataDB(customer_id);
            if (masterList1.size() == 0) {
                updateStatusOfARCollection(headerID);
            } else {
                updateStatusOfARCollectionMANUAL(headerID);
            }
        } else {

            updateStatusOfARCollection(headerID);
        }

    }

    private void insertArCollectionDetailToDB(SQLiteDatabase db, String headerID) {
//        cusData=CustomerTableAdapter.getSingleARManual(customer_id);
        masterList1.clear();
//        masterList1 = ARCollectionTabletTempAdapter.getARMasterDataDB(customer_id);
        masterList1 = ARCollectionTabletTempAdapter.getARMasterDataDB(db, customer_id);
        if (masterList1.size() == 0) {

        } else {

//            if (cusData.getARManual().equals("Y")){
            if (StartEndDayProcessSharedPref.getARManualAlloc().equals("Y")) {
                item_list.clear();

                for (int i = 0; i < masterList1.size(); i++) {
                    ArCollectionArrayList model = new ArCollectionArrayList();
                    model.setIndex(i);
                    model.setInvoiceID(masterList1.get(i).getInvId());
                    model.setInvoiceNumber(masterList1.get(i).getInvNumber());
                    model.setInvoiceAmount(masterList1.get(i).getInvTotalAmt());
                    model.setBalanceAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(masterList1.get(i).getInvBalance())));
                    model.setAllocatedAmount(masterList1.get(i).getStatus());
                    model.setInvoiceDate(masterList1.get(i).getDate());
                    cusData = CustomerTableAdapter.getSingleCustomerType(db, customer_id);
                    String creditDays = CustomerTableAdapter.getRcs_CreditDays(db, customer_id);
                    long creditlimitdays = Long.parseLong(creditDays);

                    item_list.add(model);

                }
            }
        }
        ARCollectionDetailDataModel data = new ARCollectionDetailDataModel();
        String head = "\n\t" + "InVoiceID" + "   " + "InVoiceAmt" + "   " + "InVoiceDate" +
                "   " + "InVoiceNumber" + "   " + "AllocatedAmt";
//        logFile.generateValueLog(head);
        for (int i = 0; i < item_list.size(); i++) {
            data.setInvId(item_list.get(i).getInvoiceID());
            data.setCusID(customer_id);
            data.setTransactionID(transaction_id);
            data.setInvAmt(item_list.get(i).getInvoiceAmount());
            data.setInvDate(item_list.get(i).getInvoiceDate());
            data.setInvNumber(item_list.get(i).getInvoiceNumber());
            data.setAllocatedAmt(item_list.get(i).getAllocatedAmount());
//            data.setBalanceAmt(item_list.get(i).getBalanceAmount());
            data.setBalanceAmt(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_list.get(i).getBalanceAmount())));
            data.setHeaderID(headerID);
            data.setStatus(Variables.STATUS_DB_INSERTED);
            data.setMode_status(item_list.get(i).getMode_status());
//            pkey = ARCollectionDetailTableAdapter.insertArCollectionData(data);
            pkey = ARCollectionDetailTableAdapter.insertArCollectionData(db, data);
            String value = "    " + item_list.get(i).getInvoiceID() + "           " +
                    item_list.get(i).getInvoiceAmount() + "         " + item_list.get(i).getInvoiceDate() +
                    "        " + item_list.get(i).getInvoiceNumber() + "         " + item_list.get(i).getAllocatedAmount();
//            logFile.generateValueLog(value);
        }

//        if (cusData.getARManual().equals("Y")){
        if (StartEndDayProcessSharedPref.getARManualAlloc().equals("Y")) {
//            masterList1 = ARCollectionTabletTempAdapter.getARMasterDataDB(customer_id);
            masterList1 = ARCollectionTabletTempAdapter.getARMasterDataDB(db, customer_id);
            if (masterList1.size() == 0) {
//                updateStatusOfARCollection(headerID);
                updateStatusOfARCollection(db, headerID);
            } else {
//                updateStatusOfARCollectionMANUAL(headerID);
                updateStatusOfARCollectionMANUAL(db, headerID);
            }
        } else {

//            updateStatusOfARCollection(headerID);
            updateStatusOfARCollection(db, headerID);
        }

    }

    private void updateStatusOfARCollection(String headerId) {
        boolean flag = true;
        for (int i = 0; i < masterList.size(); i++) {
            long row;
            Loggable.d("Master Size: " + masterList.size());
            Loggable.d("List Size: " + item_list.size());
            double balAmt = Double.parseDouble(masterList.get(i).getInvBalance());
            double enteredAmt = Double.parseDouble(item_list.get(i).getAllocatedAmount());
            if (balAmt == enteredAmt) {
                if (rdCheque.isChecked()) {
                    double oldpdcamt = 0.00;
                    oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(masterList.get(i).getpKey()));
                    row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatus(masterList.get(i).getpKey(), "1", String.valueOf(oldpdcamt + enteredAmt));
                } else {

                    double oldpdcamt = 0.00;

                    if (rBtnOnlinePay.isChecked() || rBtnPos.isChecked()) {
                        oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(masterList.get(i).getpKey()));
                        row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatus(masterList.get(i).getpKey(), "1", String.valueOf(oldpdcamt + enteredAmt));

                    } else {
                        oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(masterList.get(i).getpKey()));
                        row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatus(masterList.get(i).getpKey(), "1", String.valueOf(oldpdcamt));

                    }
                }
            } else {
                double currentBalance = balAmt - enteredAmt;
                String bal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", currentBalance);
                if (rdCheque.isChecked()) {
//                    if(flag) {
//                        row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatus(masterList.get(i).getpKey(), bal, String.valueOf(Double.parseDouble(amount.getText().toString())));
//                        flag = false;
//                    }
//                    else
//                    {
                    double oldpdcamt = 0.00;
                    oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(masterList.get(i).getpKey()));
                    row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatus(masterList.get(i).getpKey(), bal, String.valueOf(enteredAmt + oldpdcamt));
//
//                    }
                } else {
                    double oldpdcamt = 0.00;
                    if (rBtnOnlinePay.isChecked() || rBtnPos.isChecked()) {
                        oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(masterList.get(i).getpKey()));
                        row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatus(masterList.get(i).getpKey(), bal, String.valueOf(enteredAmt + oldpdcamt));

                    } else {
                        oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(masterList.get(i).getpKey()));
                        row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatus(masterList.get(i).getpKey(), bal, String.valueOf(oldpdcamt));
                    }
                }
            }
            Loggable.d("AR Master Status Updated at" + row);
        }
        Intent intent = new Intent("finish");
        intent.putExtra("headerID", "" + headerId);
        intent.setPackage(getPackageName());
        sendBroadcast(intent);
        if (progressBar.isShowing())
            progressBar.dismiss();
        Log.d("Toast1", "1");
        Toast.makeText(this, getResources().getString(R.string.AR_Collection_added), Toast.LENGTH_SHORT).show();
        finish();
//        if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")){
//            new CustomAlertDialog.Builder()
//                    .with(this)
//                    .setTitle("")
//
//                    // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
//                    .setDescription(getResources().getString(R.string.Collection_successfully_share))
//                    .setPositiveButtonText(getResources().getString(R.string.yes))
//                    .setNegativeButtonText(getResources().getString(R.string.no))
//                    .setTag("share")
//                    .setSupplementValues(new String[]{String.valueOf(headerId), customer_id})
//                    .setListener(this)
//                    .isCancelable(false)
//                    .show();
//        }
//        else{new CustomAlertDialog.Builder()
//                .with(this)
//                .setTitle("")
//
//                // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
//                .setDescription(getResources().getString(R.string.Collection_successfully_Print))
//                .setPositiveButtonText(getResources().getString(R.string.yes))
//                .setNegativeButtonText(getResources().getString(R.string.no))
//                .setTag("share")
//                .setSupplementValues(new String[]{String.valueOf(headerId), customer_id})
//                .setListener(this)
//                .isCancelable(false)
//                .show();}

        // updateARCollectionDataMaster();
    }

    private void updateStatusOfARCollection(SQLiteDatabase db, String headerId) {
        boolean flag = true;
        for (int i = 0; i < masterList.size(); i++) {
            long row;
            Loggable.d("Master Size: " + masterList.size());
            Loggable.d("List Size: " + item_list.size());
            double balAmt = Double.parseDouble(masterList.get(i).getInvBalance());
            double enteredAmt = Double.parseDouble(item_list.get(i).getAllocatedAmount());
            if (balAmt == enteredAmt) {
                if (rdCheque.isChecked()) {
                    double oldpdcamt = 0.00;
//                    oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(masterList.get(i).getpKey()));
                    oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(db, String.valueOf(masterList.get(i).getpKey()));
//                    row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatus(masterList.get(i).getpKey(), "1", String.valueOf(oldpdcamt+enteredAmt));
                    row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatus(db, masterList.get(i).getpKey(), "1", String.valueOf(oldpdcamt + enteredAmt));
                } else {

                    double oldpdcamt = 0.00;

                    if (rBtnOnlinePay.isChecked() || rBtnPos.isChecked()) {
//                        oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(masterList.get(i).getpKey()));
                        oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(db, String.valueOf(masterList.get(i).getpKey()));
//                        row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatus(masterList.get(i).getpKey(), "1", String.valueOf(oldpdcamt+enteredAmt));
                        row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatus(db, masterList.get(i).getpKey(), "1", String.valueOf(oldpdcamt + enteredAmt));

                    } else {
//                        oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(masterList.get(i).getpKey()));
                        oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(db, String.valueOf(masterList.get(i).getpKey()));
//                        row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatus(masterList.get(i).getpKey(), "1", String.valueOf(oldpdcamt));
                        row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatus(db, masterList.get(i).getpKey(), "1", String.valueOf(oldpdcamt));

                    }
                }
            } else {
                double currentBalance = balAmt - enteredAmt;
                String bal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", currentBalance);
                if (rdCheque.isChecked()) {
//                    if(flag) {
//                        row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatus(masterList.get(i).getpKey(), bal, String.valueOf(Double.parseDouble(amount.getText().toString())));
//                        flag = false;
//                    }
//                    else
//                    {
                    double oldpdcamt = 0.00;
//                    oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(masterList.get(i).getpKey()));
                    oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(db, String.valueOf(masterList.get(i).getpKey()));
//                    row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatus(masterList.get(i).getpKey(), bal, String.valueOf(enteredAmt+oldpdcamt));
                    row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatus(db, masterList.get(i).getpKey(), bal, String.valueOf(enteredAmt + oldpdcamt));
//
//                    }
                } else {
                    double oldpdcamt = 0.00;
                    if (rBtnOnlinePay.isChecked() || rBtnPos.isChecked()) {
//                        oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(masterList.get(i).getpKey()));
                        oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(db, String.valueOf(masterList.get(i).getpKey()));
//                        row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatus(masterList.get(i).getpKey(), bal, String.valueOf(enteredAmt+oldpdcamt));
                        row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatus(db, masterList.get(i).getpKey(), bal, String.valueOf(enteredAmt + oldpdcamt));

                    } else {
//                        oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(masterList.get(i).getpKey()));
                        oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(db, String.valueOf(masterList.get(i).getpKey()));
//                        row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatus(masterList.get(i).getpKey(), bal, String.valueOf(oldpdcamt));
                        row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatus(db, masterList.get(i).getpKey(), bal, String.valueOf(oldpdcamt));
                    }
                }
            }


            Loggable.d("AR Master Status Updated at" + row);
        }
        Intent intent = new Intent("finish");
        intent.putExtra("headerID", "" + headerId);
        intent.setPackage(getPackageName());
        sendBroadcast(intent);
        if (progressBar.isShowing())
            progressBar.dismiss();
        Log.d("Toast1", "1");
        Toast.makeText(this, getResources().getString(R.string.AR_Collection_added), Toast.LENGTH_SHORT).show();
        finish();
//        if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")){
//            new CustomAlertDialog.Builder()
//                    .with(this)
//                    .setTitle("")
//
//                    // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
//                    .setDescription(getResources().getString(R.string.Collection_successfully_share))
//                    .setPositiveButtonText(getResources().getString(R.string.yes))
//                    .setNegativeButtonText(getResources().getString(R.string.no))
//                    .setTag("share")
//                    .setSupplementValues(new String[]{String.valueOf(headerId), customer_id})
//                    .setListener(this)
//                    .isCancelable(false)
//                    .show();
//        }
//        else{new CustomAlertDialog.Builder()
//                .with(this)
//                .setTitle("")
//
//                // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
//                .setDescription(getResources().getString(R.string.Collection_successfully_Print))
//                .setPositiveButtonText(getResources().getString(R.string.yes))
//                .setNegativeButtonText(getResources().getString(R.string.no))
//                .setTag("share")
//                .setSupplementValues(new String[]{String.valueOf(headerId), customer_id})
//                .setListener(this)
//                .isCancelable(false)
//                .show();}

        // updateARCollectionDataMaster();
    }

    private void updateStatusOfARCollectionMANUAL(String headerId) {
        boolean flag = true;
        for (int i = 0; i < item_list.size(); i++) {
            long row;
            Loggable.d("Master Size: " + masterList.size());
            Loggable.d("List Size: " + item_list.size());
            double balAmt = Double.parseDouble(item_list.get(i).getBalanceAmount());
            double enteredAmt = Double.parseDouble(item_list.get(i).getAllocatedAmount());
            if (balAmt == enteredAmt) {
                if (rdCheque.isChecked()) {
                    double oldpdcamt = 0.00;
                    //oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceID()));
                    oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceNumber()));
                    //row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatusManual((item_list.get(i).getInvoiceID()), "1", String.valueOf(oldpdcamt+enteredAmt));
                    row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatusManual((item_list.get(i).getInvoiceNumber()), "1", String.valueOf(oldpdcamt + enteredAmt));

                } else {
                    double oldpdcamt = 0.00;
//                   // oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceID()));
//                    oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceNumber()));
//                    //row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatusManual(item_list.get(i).getInvoiceID(), "1", String.valueOf(oldpdcamt));
//                    row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatusManual(item_list.get(i).getInvoiceNumber(), "1", String.valueOf(oldpdcamt));

                    if (rBtnOnlinePay.isChecked() || rBtnPos.isChecked()) {
                        oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceNumber()));
                        row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatusManual(item_list.get(i).getInvoiceNumber(), "1", String.valueOf(oldpdcamt + enteredAmt));

                    } else {
                        oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceNumber()));
                        row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatusManual(item_list.get(i).getInvoiceNumber(), "1", String.valueOf(oldpdcamt));

                    }
                }
            } else {
                double currentBalance = balAmt - enteredAmt;
                String bal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", currentBalance);
                if (rdCheque.isChecked()) {
//                    if(flag) {
//                        row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatus(masterList.get(i).getpKey(), bal, String.valueOf(Double.parseDouble(amount.getText().toString())));
//                        flag = false;
//                    }
//                    else
//                    {
                    double oldpdcamt = 0.0;
                    // oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceID()));
                    oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceNumber()));
                    //row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatusManual(item_list.get(i).getInvoiceID(), bal, String.valueOf(enteredAmt+oldpdcamt));
                    row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatusManual(item_list.get(i).getInvoiceNumber(), bal, String.valueOf(enteredAmt + oldpdcamt));

//
//                    }
                } else {
                    double oldpdcamt = 0.0;
                    //oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceID()));
                    oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceNumber()));
                    //row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatusManual(item_list.get(i).getInvoiceID(), bal, String.valueOf(oldpdcamt));
                    row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatusManual(item_list.get(i).getInvoiceNumber(), bal, String.valueOf(oldpdcamt));

                    if (rBtnOnlinePay.isChecked() || rBtnPos.isChecked()) {
                        oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceNumber()));
                        row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatusManual(item_list.get(i).getInvoiceNumber(), bal, String.valueOf(enteredAmt + oldpdcamt));

                    } else {
                        oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceNumber()));
                        row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatusManual(item_list.get(i).getInvoiceNumber(), bal, String.valueOf(oldpdcamt));

                    }
                }
            }
            Loggable.d("AR Master Status Updated at" + row);
        }
        Intent intent = new Intent("finish");
        intent.putExtra("headerID", "" + headerId);
        intent.setPackage(getPackageName());
        sendBroadcast(intent);
        if (progressBar.isShowing())
            progressBar.dismiss();
        Log.d("Toast1", "2");
        Toast.makeText(this, getResources().getString(R.string.AR_Collection_added), Toast.LENGTH_SHORT).show();
        finish();

        // updateARCollectionDataMaster();
    }

    private void updateStatusOfARCollectionMANUAL(SQLiteDatabase db, String headerId) {
        boolean flag = true;
        for (int i = 0; i < item_list.size(); i++) {
            long row;
            Loggable.d("Master Size: " + masterList.size());
            Loggable.d("List Size: " + item_list.size());
            double balAmt = Double.parseDouble(item_list.get(i).getBalanceAmount());
            double enteredAmt = Double.parseDouble(item_list.get(i).getAllocatedAmount());
            if (balAmt == enteredAmt) {
                if (rdCheque.isChecked()) {
                    double oldpdcamt = 0.00;
                    //oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceID()));
//                    oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceNumber()));
                    oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(db, String.valueOf(item_list.get(i).getInvoiceNumber()));
                    //row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatusManual((item_list.get(i).getInvoiceID()), "1", String.valueOf(oldpdcamt+enteredAmt));
                    row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatusManual(db, (item_list.get(i).getInvoiceNumber()), "1", String.valueOf(oldpdcamt + enteredAmt));

                } else {
                    double oldpdcamt = 0.00;
//                   // oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceID()));
//                    oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceNumber()));
//                    //row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatusManual(item_list.get(i).getInvoiceID(), "1", String.valueOf(oldpdcamt));
//                    row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatusManual(item_list.get(i).getInvoiceNumber(), "1", String.valueOf(oldpdcamt));

                    if (rBtnOnlinePay.isChecked() || rBtnPos.isChecked()) {
//                        oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceNumber()));
                        oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(db, String.valueOf(item_list.get(i).getInvoiceNumber()));
//                        row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatusManual(item_list.get(i).getInvoiceNumber(), "1", String.valueOf(oldpdcamt+enteredAmt));
                        row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatusManual(db, item_list.get(i).getInvoiceNumber(), "1", String.valueOf(oldpdcamt + enteredAmt));

                    } else {
//                        oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceNumber()));
                        oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(db, String.valueOf(item_list.get(i).getInvoiceNumber()));
//                        row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatusManual(item_list.get(i).getInvoiceNumber(), "1", String.valueOf(oldpdcamt));
                        row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatusManual(db, item_list.get(i).getInvoiceNumber(), "1", String.valueOf(oldpdcamt));

                    }
                }
            } else {
                double currentBalance = balAmt - enteredAmt;
                String bal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", currentBalance);
                if (rdCheque.isChecked()) {
//                    if(flag) {
//                        row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatus(masterList.get(i).getpKey(), bal, String.valueOf(Double.parseDouble(amount.getText().toString())));
//                        flag = false;
//                    }
//                    else
//                    {
                    double oldpdcamt = 0.0;
                    // oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceID()));
//                    oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceNumber()));
                    oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(db, String.valueOf(item_list.get(i).getInvoiceNumber()));
                    //row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatusManual(item_list.get(i).getInvoiceID(), bal, String.valueOf(enteredAmt+oldpdcamt));
//                    row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatusManual(item_list.get(i).getInvoiceNumber(), bal, String.valueOf(enteredAmt+oldpdcamt));
                    row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatusManual(db, item_list.get(i).getInvoiceNumber(), bal, String.valueOf(enteredAmt + oldpdcamt));

//
//                    }
                } else {
                    double oldpdcamt = 0.0;
                    //oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceID()));
//                    oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceNumber()));
                    oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(db, String.valueOf(item_list.get(i).getInvoiceNumber()));
                    //row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatusManual(item_list.get(i).getInvoiceID(), bal, String.valueOf(oldpdcamt));
//                    row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatusManual(item_list.get(i).getInvoiceNumber(), bal, String.valueOf(oldpdcamt));
                    row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatusManual(db, item_list.get(i).getInvoiceNumber(), bal, String.valueOf(oldpdcamt));

                    if (rBtnOnlinePay.isChecked() || rBtnPos.isChecked()) {
//                        oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceNumber()));
                        oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(db, String.valueOf(item_list.get(i).getInvoiceNumber()));
//                        row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatusManual(item_list.get(i).getInvoiceNumber(), bal, String.valueOf(enteredAmt+oldpdcamt));
                        row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatusManual(db, item_list.get(i).getInvoiceNumber(), bal, String.valueOf(enteredAmt + oldpdcamt));

                    } else {
//                        oldpdcamt=ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(String.valueOf(item_list.get(i).getInvoiceNumber()));
                        oldpdcamt = ARCollectionTableMasterAdapter.GetPDCAMOUNTNew(db, String.valueOf(item_list.get(i).getInvoiceNumber()));
//                        row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatusManual(item_list.get(i).getInvoiceNumber(), bal, String.valueOf(oldpdcamt));
                        row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatusManual(db, item_list.get(i).getInvoiceNumber(), bal, String.valueOf(oldpdcamt));

                    }
                }
            }

            Loggable.d("AR Master Status Updated at" + row);
        }
        Intent intent = new Intent("finish");
        intent.putExtra("headerID", "" + headerId);
        intent.setPackage(getPackageName());
        sendBroadcast(intent);
        if (progressBar.isShowing())
            progressBar.dismiss();
        Log.d("Toast1", "2");
        Toast.makeText(this, getResources().getString(R.string.AR_Collection_added), Toast.LENGTH_SHORT).show();
        finish();

        // updateARCollectionDataMaster();
    }


    private void initPaymentModeCash() {
        rdCheque.setChecked(false);
        tvBankName.setEnabled(false);
        bankNameSpinner.setEnabled(false);
        tvCheckNo.setEnabled(false);
        tvCheckDate.setEnabled(false);
        etChequeNo.setEnabled(false);
        tvChequeDate.setEnabled(false);
        ivDate.setEnabled(false);
        ivClose.setEnabled(false);
        ivClose2.setEnabled(false);
        ivCloseRec1.setEnabled(false);
        ivCloseRec2.setEnabled(false);
        // tvCheckImage.setEnabled(false);
        ivChequePic.setEnabled(false);

        ivCloseRec1.setEnabled(false);
        ivCloseRec2.setEnabled(false);

        rBtnHardCash.setEnabled(true);
        rBtnOnlinePay.setEnabled(true);
        rBtnPos.setEnabled(true);

        llCashType.clearCheck();

        if (CustomerTableAdapter.getARPaymentSubTypes(customer_id).contains("HC") && LoginSharedPref.getRotSettlement().contains("HC")) {
            rBtnHardCash.setChecked(true);
            llAddReceipt.setVisibility(View.GONE);
            removeExistingImage();
            removeExistingImage2();
        } else {
            if (CustomerTableAdapter.getARPaymentSubTypes(customer_id).contains("POS") && LoginSharedPref.getRotSettlement().contains("POS")) {
                rBtnPos.setChecked(true);
                llAddReceipt.setVisibility(VISIBLE);
                removeExistingImage();
                removeExistingImage2();
            } else if (CustomerTableAdapter.getARPaymentSubTypes(customer_id).contains("OP") && LoginSharedPref.getRotSettlement().contains("OP")) {
                rBtnOnlinePay.setChecked(true);
                llAddReceipt.setVisibility(VISIBLE);
                removeExistingImage();
                removeExistingImage2();
            }
        }
        rBtnHardCash.setTextColor(getResources().getColor(R.color.grey_four));
        rBtnPos.setTextColor(getResources().getColor(R.color.grey_four));
        rBtnOnlinePay.setTextColor(getResources().getColor(R.color.grey_four));
        clearChequeData();
        rdCheque.setTextColor(getResources().getColor(R.color.black4));
        tvBankName.setTextColor(getResources().getColor(R.color.grey_one));
        tvCheckNo.setTextColor(getResources().getColor(R.color.grey_one));
        tvCheckDate.setTextColor(getResources().getColor(R.color.grey_one));
        tvChequeDate.setTextColor(getResources().getColor(R.color.grey_one));
        ivDate.setColorFilter(getResources().getColor(R.color.grey_one));
        // ivClose.setColorFilter(getResources().getColor(R.color.grey_one));
        //   ivClose2.setColorFilter(getResources().getColor(R.color.grey_one));
        //   ivCloseRec1.setColorFilter(getResources().getColor(R.color.grey_one));
        //  ivCloseRec2.setColorFilter(getResources().getColor(R.color.grey_one));
        //   tvCheckImage.setTextColor(getResources().getColor(R.color.grey_one));
        //  ivCheque.setColorFilter(getResources().getColor(R.color.grey_one));

        rdCash.setChecked(true);
    }

    private void clearChequeData() {
        chequeImageBitmap1 = null;
        isImageSet1 = false;
        ivChequePic.setImageDrawable(getResources().getDrawable(R.drawable.addimage));
        bankNameSpinner.setSelection(0);
        tvChequeDate.setText(getString(R.string.dd_mm_yyyy));
        etChequeNo.setText("");
    }

    private void initPaymentModeCheque() {
        rdCash.setChecked(false);
        tvBankName.setEnabled(true);
        bankNameSpinner.setEnabled(true);
        tvCheckNo.setEnabled(true);
        tvCheckDate.setEnabled(true);
        etChequeNo.setEnabled(true);
        tvChequeDate.setEnabled(true);
        ivDate.setEnabled(true);
        // tvCheckImage.setEnabled(true);
        ivChequePic.setEnabled(true);
        rdCheque.setChecked(true);
        ivClose.setEnabled(false);
        ivClose2.setEnabled(false);

        rBtnHardCash.setChecked(false);
        rBtnHardCash.setEnabled(false);
        rBtnHardCash.setTextColor(getResources().getColor(R.color.grey_one));
        rBtnPos.setChecked(false);
        rBtnPos.setEnabled(false);
        rBtnPos.setTextColor(getResources().getColor(R.color.grey_one));
        rBtnOnlinePay.setChecked(false);
        rBtnOnlinePay.setEnabled(false);
        rBtnOnlinePay.setTextColor(getResources().getColor(R.color.grey_one));
        rdCheque.setTextColor(getResources().getColor(R.color.white));
        tvBankName.setTextColor(getResources().getColor(R.color.grey_four));
        tvCheckNo.setTextColor(getResources().getColor(R.color.grey_four));
        tvCheckDate.setTextColor(getResources().getColor(R.color.grey_four));
        tvChequeDate.setTextColor(getResources().getColor(R.color.grey_four));
        ivDate.setColorFilter(getResources().getColor(R.color.grey_four));
        // ivClose.setColorFilter(getResources().getColor(R.color.grey_four));
        // ivClose2.setColorFilter(getResources().getColor(R.color.grey_four));
        // ivCloseRec1.setColorFilter(getResources().getColor(R.color.grey_four));
        // ivCloseRec2.setColorFilter(getResources().getColor(R.color.grey_four));
        //  tvCheckImage.setTextColor(getResources().getColor(R.color.grey_four));
        // ivCheque.setColorFilter(getResources().getColor(R.color.grey_four));
    }

    private String checkEnteredData() {
        CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

        if (!isChequeNumberEntered()) {
            return getResources().getString(R.string.Enter_Cheque_Number);
        } else if (isBankSelected()) {
            return getResources().getString(R.string.Select_Bank_Name);
        } else if (isCheckDateSelected()) {
            return getResources().getString(R.string.Select_Cheque_Date);
        }
//        else if (cusData.getAR_CH_Rcpt_imgMand().equals("0")) {
//
//        }
//        else if (cusData.getAR_CH_Rcpt_imgMand().equals("1")) {
//            if (chequeImageBitmap1 == null) {
//                return getResources().getString(R.string.Add_Cheque_image);
//            }
//            else
//                return Variables.ALL_OK;
//
//        }else if (cusData.getAR_CH_Rcpt_imgMand().equals("2")) {
//            if (chequeImageBitmap1 == null && chequeImageBitmap2 ==null) {
//                return getResources().getString(R.string.Add_Cheque_image);
//            }
//            else
//                return Variables.ALL_OK;
//        }
//        else if (chequeImageBitmap == null) {
//            return getResources().getString(R.string.Add_Cheque_image);
//        }
        else {
            return Variables.ALL_OK;
        }
    }

    private String checkIfAmtEntered() {
        cusData = CustomerTableAdapter.getSingleARManual(customer_id);
        masterList1 = ARCollectionTabletTempAdapter.getARMasterDataDB(customer_id);
        if (masterList1.size() == 0) {

        } else {

//            if (cusData.getARManual().equals("Y")){
            if (StartEndDayProcessSharedPref.getARManualAlloc().equals("Y")) {
                item_list.clear();

                for (int i = 0; i < masterList1.size(); i++) {
                    ArCollectionArrayList model = new ArCollectionArrayList();
                    model.setIndex(i);
                    model.setInvoiceID(masterList1.get(i).getInvId());
                    model.setInvoiceNumber(masterList1.get(i).getInvNumber());
                    model.setInvoiceAmount(masterList1.get(i).getInvTotalAmt());
                    model.setBalanceAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(masterList1.get(i).getInvBalance())));
                    model.setAllocatedAmount(masterList1.get(i).getStatus());
                    model.setInvoiceDate(masterList1.get(i).getDate());
                    cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                    long creditlimitdays = Long.parseLong(cusData.getRcs_CreditDays());

                    item_list.add(model);

                }
            }
        }
        Double total = 0.0;
        for (int i = 0; i < item_list.size(); i++) {
            String allocated = (String.format(Locale.US, "%." + currencyData.getDecimalPlaces() + "f", (Double.parseDouble(item_list.get(i).getAllocatedAmount()))));
            total += Double.parseDouble(allocated);
            String amtNew = (String.format(Locale.US, "%." + currencyData.getDecimalPlaces() + "f", (total)));
            total = Double.parseDouble(amtNew);
        }

        Loggable.d("Payamt Tv " + amount.getText().toString().length());
        Loggable.d("totalproceed " + String.valueOf(total));
        //  if (amount.getText().toString().length() == 0) {
//        if (tvEquiAmtInAEd.getText().toString().length() == 0) {
        if (Allocatedamt_new.length() == 0) {
            //ease enter allocated amount", false, 0);
            return getResources().getString(R.string.Please_enter_allocated_amount);
//        } else if (Double.parseDouble(tvEquiAmtInAEd.getText().toString()) > (getTotalBalance())) {
        } else if (Double.parseDouble(Allocatedamt_new) > (getTotalBalance())) {
            Loggable.d("coll :" + Double.parseDouble(tvEquiAmtInAEd.getText().toString()));
            Loggable.d("balance :" + (getTotalBalance()));
            // customToastCall("Please entered should be less than or equal to total balance", false, 0);
            return getResources().getString(R.string.Entered_should_be_less_than_or_equal_to_total_balance);
//        } else if (Double.parseDouble(tvEquiAmtInAEd.getText().toString()) == 0) {
        } else if (Double.parseDouble(Allocatedamt_new) == 0) {
            return getResources().getString(R.string.Entered_amount_should_be_greater_than_zero);
//        } else if (Double.parseDouble(tvEquiAmtInAEd.getText().toString()) != total) {
        } else if (Double.parseDouble(Allocatedamt_new) != total) {
            return getResources().getString(R.string.allocated_and_invoice_allocated_amount);
        } else {
            return Variables.ALL_OK;
        }
    }


    private boolean isChequeNumberEntered() {
        return etChequeNo.getText().toString().length() > 0;
    }

    private boolean isCheckDateSelected() {
        String str = tvChequeDate.getText().toString();
        return tvChequeDate.getText().toString().equals(getString(R.string.dd_mm_yyyy));
    }

    private boolean isBankSelected() {
        int pos = bankNameSpinner.getSelectedItemPosition();
        return bankNameList.get(pos).getName().equals((getResources().getString(R.string.Select_Bank)));
    }

    private String getPaymentMode() {
        if (rdCash.isChecked()) {
            return "C";
        } else if (rdCheque.isChecked()) {
            return "CH";
        } else {
            return "";
        }
    }

    private String getBankID() {
        int pos = bankNameSpinner.getSelectedItemPosition();
        return bankNameList.get(pos).getId();
    }

    private String getBankName() {
        int pos = bankNameSpinner.getSelectedItemPosition();
        return bankNameList.get(pos).getName();
    }

    private String getChequeNo() {
        return etChequeNo.getText().toString();
    }

    private String getChequeDate() {
        DateTimeModel dateModel = new DateTimeModel();
        String date = tvChequeDate.getText().toString();
        dateModel.setValue(date);
        dateModel.setFromFormat("dd/MM/yy");
        dateModel.setToFormat("yyyyMMdd");
        return DateTimeUtils.parseTwoDateFormats(dateModel);
    }


    private void showPictureDialog(boolean isImageSelected) {
        String[] pictureDialogItems;
        if (isImageSelected) {
            pictureDialogItems = new String[]{
                    getResources().getString(R.string.Select_photo_from_gallery),
                    getResources().getString(R.string.Capture_photo_from_camera),
                    getResources().getString(R.string.View_Image),
                    getResources().getString(R.string.Remove_Image)};

        } else {
            pictureDialogItems = new String[]{
                    getResources().getString(R.string.Select_photo_from_gallery),
                    getResources().getString(R.string.Capture_photo_from_camera)};
        }

        AlertDialog.Builder pictureDialog = new AlertDialog.Builder(this);
        pictureDialog.setTitle(getResources().getString(R.string.Select_Action));

        pictureDialog.setItems(pictureDialogItems,
                (dialog, which) -> {
                    switch (which) {
                        case 0:
                            choosePhotoFromGallary();
                            break;
                        case 1:
                            takePhotoFromCamera();
                            break;
                        case 2:
                            viewSelectedImage();
                            viewSelectedImage2();
                            break;
                        case 3:
                            removeExistingImage();
                            removeExistingImage2();
                            break;
                    }
                });
        pictureDialog.show();
    }

    public void choosePhotoFromGallary() {
        Intent galleryIntent = new Intent(Intent.ACTION_PICK,
                android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI);

        startActivityForResult(galleryIntent, GALLERY);
    }

    private void takePhotoFromCamera() {
        dispatchTakePictureIntent();
    }

    String currentPhotoPath;

    private File createImageFile() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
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
//                Uri photoURI = FileProvider.getUriForFile(this,
//                        "com.example.android.fileprovider",
//                        photoFile);
                Uri photoURI = FileProvider.getUriForFile(this,
                        "com.product.sfa.fileprovider",
                        photoFile);

                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                startActivityForResult(takePictureIntent, CAMERA);
            }
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_CANCELED) {
            return;
        }
        if (requestCode == 1) {
            if (resultCode == RESULT_OK) {
                tempTable = data.getStringExtra("pickId");
            }
        } else if (requestCode == 201) {
            if (resultCode == RESULT_OK) {
                ImageReceipt1 = "Y";
                ImageReceipt2 = "N";
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    AskPermission();
                } else {
                    AskPermissionBelowSdk33();
                }
            } else if (resultCode == 2) {
                removeExistingImage();
            }
        } else if (requestCode == 202) {
            if (resultCode == RESULT_OK) {
                ImageReceipt2 = "Y";
                ImageReceipt1 = "N";
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    AskPermission();
                } else {
                    AskPermissionBelowSdk33();
                }
            } else if (resultCode == 2) {
                removeExistingImage2();
            }
        } else if (requestCode == GALLERY) {
            if (data != null) {
                Uri contentURI = data.getData();
                try {
                    Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), contentURI);
                    bitmap = getResizedBitmap(bitmap, 1024);
//                    bitmap = rotateImage(bitmap, 90);
                    // String path = saveImage(bitmap);
                    Toast.makeText(ArCollectionDetailNewActivity.this, getResources().getString(R.string.Image_Added), Toast.LENGTH_SHORT).show();
                    if (rBtnOnlinePay.isChecked() || rBtnPos.isChecked() || rBtnHardCash.isChecked()) {
                        if (ImageReceipt1.equals("Y")) {
                            ivAddReceipt.setImageBitmap(bitmap);
                            chequeImageBitmap1 = bitmap;
                            isImageSet1 = true;
                            updateReceiptUIState(true, 1, true);
//                        ivAddReceipt2.setImageBitmap(bitmap);
                        } else if (ImageReceipt2.equals("Y")) {
                            ivAddReceipt2.setImageBitmap(bitmap);
                            chequeImageBitmap2 = bitmap;
                            isImageSet2 = true;
                            updateReceiptUIState(true, 2, true);
                        }
                    } else {

//                        ivChequePic2.setImageBitmap(bitmap);


                        if (ImageReceipt1.equals("Y")) {
                            ivChequePic.setImageBitmap(bitmap);
                            chequeImageBitmap1 = bitmap;
                            isImageSet1 = true;
                            updateReceiptUIState(true, 1, false);
//                        ivAddReceipt2.setImageBitmap(bitmap);
                        } else if (ImageReceipt2.equals("Y")) {
                            ivChequePic2.setImageBitmap(bitmap);
                            chequeImageBitmap2 = bitmap;
                            isImageSet2 = true;
                            updateReceiptUIState(true, 2, false);
                        }
                    }
//                    chequeImageBitmap = bitmap;
//                    isImageSet = true;

                } catch (IOException e) {
                    e.printStackTrace();
                    Toast.makeText(ArCollectionDetailNewActivity.this, getResources().getString(R.string.Failed_ar), Toast.LENGTH_SHORT).show();
                }
            }
        } else if (requestCode == CAMERA) {
//            Bitmap thumbnail = (Bitmap) data.getExtras().get("data");
//            ivChequePic.setImageBitmap(thumbnail);
//            chequeImageBitmap = thumbnail;
//            isImageSet = true;
            File imgFile = new File(currentPhotoPath);
            if (imgFile.exists()) {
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
//                myBitmap = rotateImage(myBitmap, 90);
//                ivChequePic.setImageBitmap(myBitmap);
//                chequeImageBitmap = myBitmap;
                if (rBtnOnlinePay.isChecked() || rBtnPos.isChecked() || rBtnHardCash.isChecked()) {
                    if (ImageReceipt1.equals("Y")) {
                        ivAddReceipt.setImageBitmap(rotatedBitmap);
                        chequeImageBitmap1 = rotatedBitmap;
                        isImageSet1 = true;
                        updateReceiptUIState(true, 1, true);
//                        ivCloseRec1.setVisibility(VISIBLE);
//                        ivCloseRec1.setEnabled(true);
//                    ivAddReceipt2.setImageBitmap(rotatedBitmap);
                    } else if (ImageReceipt2.equals("Y")) {
                        ivAddReceipt2.setImageBitmap(rotatedBitmap);
                        chequeImageBitmap2 = rotatedBitmap;
                        isImageSet2 = true;
                        updateReceiptUIState(true, 2, true);
//                        ivCloseRec2.setVisibility(VISIBLE);
//                        ivCloseRec2.setEnabled(true);
                    }
                } else {
                    //ivChequePic.setImageBitmap(rotatedBitmap);
//                    ivChequePic2.setImageBitmap(rotatedBitmap);
                    if (ImageReceipt1.equals("Y")) {
                        ivChequePic.setImageBitmap(rotatedBitmap);
                        chequeImageBitmap1 = rotatedBitmap;
                        isImageSet1 = true;
                        updateReceiptUIState(true, 1, false);
//                        ivClose.setVisibility(VISIBLE);
//                        ivClose.setEnabled(true);
//                    ivAddReceipt2.setImageBitmap(rotatedBitmap);
                    } else if (ImageReceipt2.equals("Y")) {
                        ivChequePic2.setImageBitmap(rotatedBitmap);
                        chequeImageBitmap2 = rotatedBitmap;
                        isImageSet2 = true;
                        updateReceiptUIState(true, 2, false);
//                        ivClose2.setVisibility(VISIBLE);
//                        ivClose2.setEnabled(true);
                    }
                }
//                chequeImageBitmap = rotatedBitmap;
//                isImageSet = true;
            }
            // saveImage(thumbnail);
            Toast.makeText(ArCollectionDetailNewActivity.this, getResources().getString(R.string.Image_Added), Toast.LENGTH_SHORT).show();
        }

    }


    private void removeExistingImage() {
        chequeImageBitmap1 = null;
        isImageSet1 = false;

        if (rdCash.isChecked()) {
            ivAddReceipt.setImageDrawable(null);
            updateReceiptUIState(false, 1, true);
        } else {
            ivChequePic.setImageDrawable(null);
            updateReceiptUIState(false, 1, false);
        }

        ivClose.setVisibility(View.INVISIBLE);
        ivCloseRec1.setVisibility(View.INVISIBLE);


    }

    private void removeExistingImage2() {
        chequeImageBitmap2 = null;
        isImageSet2 = false;

        if (rdCash.isChecked()) {
            ivAddReceipt2.setImageDrawable(null);
            updateReceiptUIState(false, 2, true);
        } else {
            ivChequePic2.setImageDrawable(null);
            updateReceiptUIState(false, 2, false);
        }

        ivClose2.setVisibility(View.INVISIBLE);
        ivCloseRec2.setVisibility(View.INVISIBLE);
    }

    private void updateReceiptUIState(boolean isAttached, int receiptNum, boolean isCash) {
        if (isCash) {
            String fileName = "IMG_Receipt" + receiptNum + ".jpg";
            if (isAttached) {
                if (receiptNum == 1) {
                    rlReceipt1CashContainer.setBackgroundResource(R.drawable.bg_ar_outline_card_blue);
                    ivAttachIcon1Cash.setImageResource(R.drawable.attch_img);
                    tvReceipt1NameCash.setText(fileName);
                    tvReceipt1NameCash.setTextColor(getResources().getColor(R.color.black_one));
                    tvReceipt1StatusCash.setVisibility(VISIBLE);
                } else {
                    rlReceipt2CashContainer.setBackgroundResource(R.drawable.bg_ar_outline_card_blue);
                    ivAttachIcon2Cash.setImageResource(R.drawable.attch_img);
                    tvReceipt2NameCash.setText(fileName);
                    tvReceipt2NameCash.setTextColor(getResources().getColor(R.color.black_one));
                    tvReceipt2StatusCash.setVisibility(VISIBLE);
                }
                llClearAttachmentsCash.setVisibility(VISIBLE);
            } else {
                if (receiptNum == 1) {
                    rlReceipt1CashContainer.setBackgroundResource(R.drawable.bg_ar_outline_card_new);
                    ivAttachIcon1Cash.setImageResource(R.drawable.attch_img);
                    tvReceipt1NameCash.setText(getResources().getString(R.string.Attach_Receipt_1));
                    tvReceipt1NameCash.setTextColor(getResources().getColor(R.color.black_one));
                    tvReceipt1StatusCash.setVisibility(View.GONE);
                } else {
                    rlReceipt2CashContainer.setBackgroundResource(R.drawable.bg_ar_outline_card_new);
                    ivAttachIcon2Cash.setImageResource(R.drawable.attch_img);
                    tvReceipt2NameCash.setText(getResources().getString(R.string.Attach_Receipt_2));
                    tvReceipt2NameCash.setTextColor(getResources().getColor(R.color.black_one));
                    tvReceipt2StatusCash.setVisibility(View.GONE);
                }
                if (!isImageSet1 && !isImageSet2) {
                    llClearAttachmentsCash.setVisibility(View.GONE);
                }
            }
        } else {
            String fileName = "IMG_Receipt" + receiptNum + ".jpg";
            if (isAttached) {
                if (receiptNum == 1) {
                    rlReceipt1ChequeContainer.setBackgroundResource(R.drawable.bg_ar_outline_card_blue);
                    ivAttachIcon1Cheque.setImageResource(R.drawable.attch_img);
                    tvReceipt1NameCheque.setText(fileName);
                    tvReceipt1NameCheque.setTextColor(getResources().getColor(R.color.black_one));
                    tvReceipt1StatusCheque.setVisibility(VISIBLE);
                } else {
                    rlReceipt2ChequeContainer.setBackgroundResource(R.drawable.bg_ar_outline_card_blue);
                    ivAttachIcon2Cheque.setImageResource(R.drawable.attch_img);
                    tvReceipt2NameCheque.setText(fileName);
                    tvReceipt2NameCheque.setTextColor(getResources().getColor(R.color.black_one));
                    tvReceipt2StatusCheque.setVisibility(VISIBLE);
                }
                llClearAttachmentsCheque.setVisibility(VISIBLE);
            } else {
                if (receiptNum == 1) {
                    rlReceipt1ChequeContainer.setBackgroundResource(R.drawable.bg_ar_outline_card_new);
                    ivAttachIcon1Cheque.setImageResource(R.drawable.attch_img);
                    tvReceipt1NameCheque.setText(getResources().getString(R.string.Attach_Receipt_1));
                    tvReceipt1NameCheque.setTextColor(getResources().getColor(R.color.black4));
                    tvReceipt1StatusCheque.setVisibility(View.GONE);
                } else {
                    rlReceipt2ChequeContainer.setBackgroundResource(R.drawable.bg_ar_outline_card_new);
                    ivAttachIcon2Cheque.setImageResource(R.drawable.attch_img);
                    tvReceipt2NameCheque.setText(getResources().getString(R.string.Attach_Receipt_2));
                    tvReceipt2NameCheque.setTextColor(getResources().getColor(R.color.black4));
                    tvReceipt2StatusCheque.setVisibility(View.GONE);
                }
                if (!isImageSet1 && !isImageSet2) {
                    llClearAttachmentsCheque.setVisibility(View.GONE);
                }
            }
        }
    }

    private void viewSelectedImage() {
        Intent intent = new Intent(this, ViewCapturedImageActivity.class);
        intent.putExtra("intentFlag", "after");
        ViewCapturedImageActivity.globalBitmap = chequeImageBitmap1;
        startActivityForResult(intent, 201);
    }

    private void viewSelectedImage2() {
        Intent intent = new Intent(this, ViewCapturedImageActivity.class);
        intent.putExtra("intentFlag", "after");
        ViewCapturedImageActivity.globalBitmap = chequeImageBitmap2;
        startActivityForResult(intent, 202);
    }

    public static Bitmap rotateImage(Bitmap source, float angle) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        return Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(),
                matrix, true);
    }

    /**
     * reduces the size of the image
     *
     * @param image
     * @param maxSize
     * @return
     */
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

    private long saveDataToArCollectionHeaderTable(String comment, Bitmap img, String arNumber, String amountNew, String selectedCurrency, String baseAmt) {
    Long pKey = 0L;
        android.database.sqlite.SQLiteDatabase dbOuter = DatabaseHelper.getInstance(this).getWritableDatabase();

        try {
            ARCollectionHeaderDataModel data = new ARCollectionHeaderDataModel();

            if (getPaymentMode().equals("CASH") || getPaymentMode().equals("C") || getPaymentMode().equals("CS")) {
                data.setBankName("");
                data.setChequeDate("");
                data.setChequeNo("");
                data.setBankID("");
                //  chequeImageBitmap.recycle();
                data.setImage1("");
                data.setImage1URL("");
                data.setImage1Status("");
                data.setImage2("");
                data.setImage2URL("");
                data.setImage2Status("");
            } else {
                data.setBankName(getBankName());
                data.setChequeDate(getChequeDate());
                data.setChequeNo(getChequeNo());
                data.setBankID(getBankID());
                try {
                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
                    chequeImageBitmap1.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                    byte[] byteArray = stream.toByteArray();
                    chequeImageBitmap1 = null;
                    String encoded = Base64.encodeToString(byteArray, Base64.DEFAULT);
                    data.setImage1(encoded);


                } catch (Exception e) {
                    data.setImage1("");
                }
                data.setImage1URL("");
                data.setImage1Status(Variables.STATUS_DB_INSERTED);
                try {
                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
                    chequeImageBitmap2.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                    byte[] byteArray = stream.toByteArray();
                    chequeImageBitmap2 = null;
                    String encoded = Base64.encodeToString(byteArray, Base64.DEFAULT);
                    data.setImage2(encoded);
                } catch (Exception e) {
                    data.setImage2("");
                }
                data.setImage2URL("");
                data.setImage2Status(Variables.STATUS_DB_INSERTED);
            }
            if (rBtnOnlinePay.isChecked() || rBtnPos.isChecked() || rBtnHardCash.isChecked()) {
                try {
                    ByteArrayOutputStream streamReceipt = new ByteArrayOutputStream();
                    chequeImageBitmap1.compress(Bitmap.CompressFormat.JPEG, 100, streamReceipt);
                    byte[] byteArrayReceipt = streamReceipt.toByteArray();
                    chequeImageBitmap1 = null;
                    String encodedReceipt = Base64.encodeToString(byteArrayReceipt, Base64.DEFAULT);
                    data.setCashReceiptImage(encodedReceipt);
                } catch (Exception e) {
                    data.setCashReceiptImage("");
                }
                try {
                    ByteArrayOutputStream streamReceipt = new ByteArrayOutputStream();
                    chequeImageBitmap2.compress(Bitmap.CompressFormat.JPEG, 100, streamReceipt);
                    byte[] byteArrayReceipt = streamReceipt.toByteArray();
                    chequeImageBitmap2 = null;
                    String encodedReceipt = Base64.encodeToString(byteArrayReceipt, Base64.DEFAULT);
                    data.setCashReceiptImage2(encodedReceipt);
                } catch (Exception e) {
                    data.setCashReceiptImage2("");
                }
            } else {
//            if(isImageSet==false)
//            {
                data.setCashReceiptImage("");
                data.setCashReceiptImage2("");
//            }
//            else {
//                try {
//                    ByteArrayOutputStream streamReceipt = new ByteArrayOutputStream();
//                    chequeImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, streamReceipt);
//                    byte[] byteArrayReceipt = streamReceipt.toByteArray();
//                    chequeImageBitmap = null;
//                    String encodedReceipt = Base64.encodeToString(byteArrayReceipt, Base64.DEFAULT);
//                    data.setCashReceiptImage(encodedReceipt);
//                }catch (Exception e){
//
//                }
//
//            }
            }
            if (img != null) {
                // Bitmap img is not null, perform operations here
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                byte[] byteArray2 = stream.toByteArray();
                img = null;
                String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                data.setSignature(encoded2);

            } else {
                data.setSignature("");
            }
//        ByteArrayOutputStream stream = new ByteArrayOutputStream();
//        img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//        byte[] byteArray2 = stream.toByteArray();
//        img = null;
//        String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
//        data.setSignature(encoded2);
//        String arseq= RouteTableAdapter.GetNextArSequence();
//        String arNumber = "AR_"+ LoginSharedPref.getRouteCode()+"_"+arseq;
            data.setArCollectionID(arNumber);
            data.setComment(comment);
            data.setCusID(customer_id);
            data.setTransactionID(transaction_id);
            data.setPaymentMode(getPaymentMode());
            data.setTotalBalanceAmount(totalBalanceAmount);
            //data.setTotalCollectedAmount(totalCollectedAmt);
            data.setTotalCollectedAmount(amountNew);
            Log.d("amount", etPayableAmt.getText().toString());
//        data.setImage2("");
//        data.setImage2Status("");
//        data.setImage2URL("");
//        data.setStatus(Variables.STATUS_DB_INSERTED);
            data.setCashSubType("CH");
            if (rBtnHardCash.isChecked()) {
                data.setCashSubType("HC");
            } else if (rBtnOnlinePay.isChecked()) {
                data.setCashSubType("OP");
            } else if (rBtnPos.isChecked()) {
                data.setCashSubType("POS");
            }
//        LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
            dbOuter.beginTransaction();
            LocationDBModel geoData = LocationTableAdapter.getLocationData(dbOuter, LoginSharedPref.getUsrId());
            data.setGeoCodes(geoData.getLatLong());
            data.setGeoName(geoData.getAddress());
            //CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            //if (status.isConnected() != null) {
            //    data.setCreationMode("online");
            //} else {
            data.setCreationMode("Offline");
            if (LoginSharedPref.getBaseCurrency().equals(selectedCurrency)) {
                data.setSelectedCurrency("");
//            data.setBaseAmt("0");
                data.setBaseAmt(baseAmt);
                data.setConversionFactor("0");
            } else {
                String conversionFactor = CurrencyTableAdapter.getConversionValue(dbOuter, selectedCurrency);
                data.setSelectedCurrency(selectedCurrency);
                data.setBaseAmt(baseAmt);
                data.setConversionFactor(conversionFactor);
            }
            //}

            if (logFile != null) {
                logFile.generateHeadLineLog("ArCollection data");
                logFile.generateKeyValueLog("CustomerID", customer_id);
                logFile.generateKeyValueLog("TransactionID", transaction_id);
                if (getPaymentMode().equals("CASH") || getPaymentMode().equals("C")) {
                    logFile.generateKeyValueLog("Bank name", "");
                    logFile.generateKeyValueLog("ChequeDate", "");
                    logFile.generateKeyValueLog("ChequeNumber", "");
                } else {
                    logFile.generateKeyValueLog("Bank name", getBankName());
                    logFile.generateKeyValueLog("ChequeDate", getChequeDate());
                    logFile.generateKeyValueLog("ChequeNumber", getChequeNo());
                }
                logFile.generateKeyValueLog("Remark", comment);
                logFile.generateKeyValueLog("PaymentMode", getPaymentMode());
                logFile.generateKeyValueLog("Total Balance Amount", totalBalanceAmount);
                logFile.generateKeyValueLog("Total Collected Amount", totalCollectedAmt);
                logFile.generateKeyValueLog("ChequeNumber", getChequeNo());
                logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                logFile.generateKeyValueLog("Status", "success");
            }
//        long pKey = ARCollectionHeaderTableAdapter.insertArCollectionHeaderData(data);
           pKey= ARCollectionHeaderTableAdapter.insertArCollectionHeaderData(dbOuter, data);

//        RouteTableAdapter.UpdateArSequence();
            RouteTableAdapter.UpdateArSequence(dbOuter);
            // updateARCollectionID(pKey);
//        if (data.getPaymentMode().equals("CASH") || data.getPaymentMode().equals("C")) {
//            updateCustomerUsedCreditLimit(data.getTotalCollectedAmount());
//        }
//        insertArCollectionDetailToDB("" + pKey);
            insertArCollectionDetailToDB(dbOuter, "" + pKey);
            dbOuter.setTransactionSuccessful();



        }
        catch (Exception e) {
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "", "");
        }
        finally {
            if (dbOuter.inTransaction()) {
                dbOuter.endTransaction();
            }
        }
        return pKey;
    }


    private void updateARCollectionID(long pKey) {
        String shortName = CustomerTableAdapter.getSingleCustomerShortName(customer_id);
        String dateStamp = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM);
        String collectionID = shortName + "-" + dateStamp + "-" + "" + pKey;
        ARCollectionHeaderTableAdapter.updateARCollectionID(pKey, collectionID);
    }

    private void updateCustomerUsedCreditLimit(String amount) {

        try {


            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            double usedcreditlimit = Double.parseDouble(cusData.getRcs_UsedCreditLimit());
            double finalamount = usedcreditlimit - Double.parseDouble(amount);
            CustomerTableAdapter.updateUsedCreditLimit(customer_id, String.valueOf(finalamount));
        }
        catch (Exception ex)
        {

        }
    }

    private void requestMultiplePermissions() {
        Dexter.withActivity(this)
                .withPermissions(
                        Manifest.permission.CAMERA,
                        Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        // check if all permissions are granted
                        if (report.areAllPermissionsGranted()) {
                            //Toast.makeText(getApplicationContext(), "All permissions are granted by user!", Toast.LENGTH_SHORT).show();
                            Loggable.d(getApplicationContext(), "All permissions are granted by user!");
                        }

                        // check for permanent denial of any permission
                        if (report.isAnyPermissionPermanentlyDenied()) {
                            // show alert dialog navigating to Settings
                            //openSettingsDialog();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions, PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).
                withErrorListener(new PermissionRequestErrorListener() {
                    @Override
                    public void onError(DexterError error) {
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.Some_Error), Toast.LENGTH_SHORT).show();
                    }
                })
                .onSameThread()
                .check();
    }

    private void customAlertDialog(String title, String descr, String postiveBtn, String negativeBtn, Object supplement, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setSupplementValues(supplement)
                .setDescription(descr)
                .setTitle(title)
                .setTag(tag)
                .setListener(this)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negativeBtn)
                .show();
    }



    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Confirm")) {
//            ArConfirmFragment confirmDialog = new ArConfirmFragment();
//            confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                registerReceiver(broadcast_reciever, new IntentFilter("ar"),Context.RECEIVER_NOT_EXPORTED);

            } else {
                registerReceiver(broadcast_reciever, new IntentFilter("ar"));

            }
            // Use BottomSheet Fragment instead of Activity
            ArCollectionConfirmationFragment confirmationFragment = ArCollectionConfirmationFragment.newInstance(
                    customer_id, 
                    amount.getText().toString(), 
                    spinnerCurrencyList.get(spCurrency.getSelectedItemPosition()).getName(), 
                    tvEquiAmtInAEd.getText().toString()
            );
            confirmationFragment.show(getSupportFragmentManager(), "ArCollectionConfirmationFragment");
        }
        if (String.valueOf(tag).equals("share")) {
            String[] sup = (String[]) supplementaryValues;
            if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                Intent intent = new Intent(ArCollectionDetailNewActivity.this, PdfCreatorActivity.class);
                intent.putExtra("pkey", sup[0]);
                intent.putExtra("custid", sup[1]);
                intent.putExtra("pageFlag", "ar");
                startActivity(intent);
                finish();
            }
            else {
                printerlist.clear();
                printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
                if (printerlist.size() == 1) {
                    String dupl_status = ARCollectionHeaderTableAdapter.getDuplicateStatus(String.valueOf(sup[0]));
                    if (printerlist.get(0).getPrinterModel().equals("6824")) {
                        progressBar.setCancelable(false);
                        progressBar.setTitle("");
                        progressBar.setDescription(getResources().getString(R.string.Printing_AR_Collection));
                        progressBar.show();
                        PrintMIP480 print = new PrintMIP480(ArCollectionDetailNewActivity.this, String.valueOf(sup[0]), sup[1], ArCollectionDetailNewActivity.activity, dupl_status, printerlist.get(0).getMacID(), "ARReport",printerlist.get(0).getPrinterModel());
                        print.printData();
                        //finish();
                    }
                    else if (printerlist.get(0).getPrinterModel().equals("MIP")) {
                        progressBar.setCancelable(false);
                        progressBar.setTitle("");
                        progressBar.setDescription(getResources().getString(R.string.Printing_AR_Collection));
                        progressBar.show();
                        PrintMIP480forMIPOnly print = new PrintMIP480forMIPOnly(ArCollectionDetailNewActivity.this, String.valueOf(sup[0]), sup[1], ArCollectionDetailNewActivity.activity, dupl_status, printerlist.get(0).getMacID(), "ARReport",printerlist.get(0).getPrinterModel());
                        print.printData();
                        //finish();
                    }
                    else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
                        progressBar.setCancelable(false);
                        progressBar.setTitle("");
                        progressBar.setDescription(getResources().getString(R.string.Printing_AR_Collection));
                        progressBar.show();
                        String macAdd = printerlist.get(0).getMacID();
                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
                        Rp4Printer printer = new Rp4Printer(ArCollectionDetailNewActivity.this, path, macAdd, "ar", String.valueOf(sup[0]), sup[1], dupl_status);
                        printer.print();
                    }
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
                            getResources().getString(R.string.ok), "", "norpprinter","");
                    //finish();

                }
            }



        }
        if (String.valueOf(tag).equals("Nodata")) {
            finish();
        }
        if (String.valueOf(tag).equals("back")) {
            finish();

        }
        if (String.valueOf(tag).equals("norpprinter")) {
            finish();
        }
        else if (String.valueOf(tag).equals("print")) {
            finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("share")) {
            Log.d("Toast1","3");
            Toast.makeText(this, getResources().getString(R.string.AR_Collection_added), Toast.LENGTH_SHORT).show();
            finish();
        }

        if (String.valueOf(tag).equals("print")) {
            finish();
        }
    }


    // TODO:: Location Functions Starts
    private void checkLocationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager
                    .PERMISSION_GRANTED) {
                if (SingleRunTimePermissionHandler.neverAskAgainSelected(this, Manifest.permission.ACCESS_FINE_LOCATION)) {
                    displayNeverAskAgainDialog("location");
                } else {
                    ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                            Variables.FINE_LOCATION_PERMISSION_REQUEST_CODE);
                }

            } else {
                checkGPSService();
            }
        } else {
            checkGPSService();
        }
    }

    private void displayNeverAskAgainDialog(String permissionName) {

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setMessage("We need the " + permissionName.toUpperCase() + " permission. Please permit the permission through "
                + "Settings screen.\n\nSelect Permissions -> Enable permission");
        builder.setCancelable(false);
        builder.setPositiveButton(getResources().getString(R.string.Permit_Manually), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                Intent intent = new Intent();
                intent.setAction(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                Uri uri = Uri.fromParts("package", getPackageName(), null);
                intent.setData(uri);
                startActivity(intent);
            }
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    // TODO:: Calling this Function will update the location to db
    private void setLocationListener() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            // TODO: Consider calling
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            return;
        }
        client.getLastLocation().addOnSuccessListener(this, new OnSuccessListener<Location>() {
            @Override
            public void onSuccess(Location location) {
                if (location != null) {
                    double lat = location.getLatitude();
                    double longi = location.getLongitude();
                    String msg = "New Latitude: " + lat + "New Longitude: " + longi;
                    Loggable.d(msg);

                    LocationDBModel data = new LocationDBModel();
                    data.setUsrID(LoginSharedPref.getUsrId());
                    data.setLatitude("" + location.getLatitude());
                    data.setLongitude("" + location.getLongitude());
                    data.setLocacuracy("" + location.getAccuracy());
                    data.setGeoCode("" + location.getLatitude() + "," + location.getLongitude());
                    if (LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId()).getLatitude() == null) {
                        LocationTableAdapter.insertGeoCode(data);
                    } else {
                        LocationTableAdapter.updateGeoCode(data);
                    }
                    fetchAddress(lat, longi,String.valueOf(location.getAccuracy()));
                }
            }
        });
    }

    private void fetchAddress(double latitude, double longitude,String locaccuracy) {
        String msg = "New Latitude: " + latitude + "New Longitude: " + longitude;
        Loggable.d(msg);
        Geocoder geocoder;
        List<Address> addresses;
        geocoder = new Geocoder(this, Locale.getDefault());
        // Toast r = Toast.makeText(this, msg, Toast.LENGTH_LONG);
        // r.show();
        try {
            addresses = geocoder.getFromLocation(latitude, longitude, 1); // Here 1 represent max location result to returned, by documents it recommended 1 to 5
            String address = ((addresses.get(0).getAddressLine(0) == null) ? "" : addresses.get(0).getAddressLine(0)); // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
            String city = addresses.get(0).getLocality();
            String state = addresses.get(0).getAdminArea();
            String country = addresses.get(0).getCountryName();
            String postalCode = addresses.get(0).getPostalCode();
            String knownName = addresses.get(0).getFeatureName();
            String subLocality = addresses.get(0).getSubLocality();
            String locality = addresses.get(0).getLocality();
            String fullAddress = "" + knownName + ", " + subLocality + ", " + locality + ", " + city + ", " + state + ", " + country + ", " + postalCode;
            Loggable.d("locationservice", "knownName : " + knownName
                    + "\n address : " + URLEncoder.encode(address, "UTF-8")
                    + "\n city : " + city
                    + "\n state : " + state
                    + "\n country : " + country
                    + "\n postalCode : " + postalCode);
            LocationDBModel data = new LocationDBModel();
            data.setUsrID(LoginSharedPref.getUsrId());
            data.setAddress(fullAddress);
            data.setLocacuracy(locaccuracy);
            LocationTableAdapter.updateGeoLocation(data);
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    private void checkGPSService() {
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(ArCollectionDetailNewActivity.this)
                .addApi(LocationServices.API)
                .addConnectionCallbacks(this)
                .addOnConnectionFailedListener(this).build();
        googleApiClient.connect();

        LocationRequest locationRequest = LocationRequest.create();
        locationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
        locationRequest.setInterval(5 * 1000);
        locationRequest.setFastestInterval(2 * 1000);
        LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder()
                .addLocationRequest(locationRequest);

        //**************************
        builder.setAlwaysShow(true); //this is the key ingredient
        //**************************

        PendingResult<LocationSettingsResult> result =
                LocationServices.SettingsApi.checkLocationSettings(googleApiClient, builder.build());
        result.setResultCallback(new ResultCallback<LocationSettingsResult>() {
            @Override
            public void onResult(@NonNull LocationSettingsResult result) {
                final Status status = result.getStatus();
//                final LocationSettingsStates state = result.getLocationSettingsStates();

                switch (status.getStatusCode()) {
                    case LocationSettingsStatusCodes.SUCCESS:

                        break;
                    case LocationSettingsStatusCodes.RESOLUTION_REQUIRED:

                        // Location settings are not satisfied. But could be fixed by showing the user
                        // a dialog.
                        try {
                            // Show the dialog by calling startResolutionForResult(),
                            // and check the result in onActivityResult().
                            status.startResolutionForResult(
                                    ArCollectionDetailNewActivity.this, 1000);
                        } catch (IntentSender.SendIntentException e) {
                            // Ignore the error.
                        }
                        break;
                    case LocationSettingsStatusCodes.SETTINGS_CHANGE_UNAVAILABLE:

                        break;
                }
            }
        });
    }

    @Override
    public void onConnected(@Nullable Bundle bundle) {
        Loggable.d("Location Service", "onConnected");
    }

    @Override
    public void onConnectionSuspended(int i) {
        Loggable.d("Location Service", "onConnectionSuspended i :" + i);
    }

    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        Loggable.d("Location Service", "onConnectionFailed connectionResult :" + connectionResult.getErrorMessage());
    }
    // TODO:: Loc Functions ends here



    private void customToastCall(String msg, Boolean isError, int time) {
        new CustomToast.Builder()
                .with(this)
                .isError(isError)
                .setDescription(msg)
                .setGravity(Gravity.CENTER)
                .setDuration(time)
                .show();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            this.registerReceiver(broadcast_reciever, new IntentFilter("ar"),Context.RECEIVER_NOT_EXPORTED);

        } else {
            this.registerReceiver(broadcast_reciever, new IntentFilter("ar"));

        }
        if (!isImageSet1 && !isImageSet2) {
            llClearAttachmentsCash.setVisibility(View.GONE);
            llClearAttachmentsCheque.setVisibility(View.GONE);
        }
    }

//    @Override
//    public void onPause() {
//        super.onPause();
//        this.unregisterReceiver(broadcast_reciever);
//        //this.unregisterReceiver(broadcast_reciever_retpromo);
//
//    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        this.unregisterReceiver(broadcast_reciever);
    }

    BroadcastReceiver broadcast_reciever = new BroadcastReceiver() {
        @Override
        public void onReceive(Context arg0, Intent intent) {
            String action = intent.getAction();

            if (action.equals("ar")) {

                if(broadcastrecivercalled.equals("N")) {
                    broadcastrecivercalled="Y";
                    String Comment, customerId, arNumber,amountNew,selectedCurrency,baseAmt;
                    Comment = intent.getStringExtra("Comment");
                    customerId = intent.getStringExtra("customer_id");
                    arNumber = intent.getStringExtra("arNumber");
                    amountNew = intent.getStringExtra("amountNew");
                    selectedCurrency = intent.getStringExtra("selectedCurrency");
                    baseAmt = intent.getStringExtra("baseAmt");
                    Bitmap signatureBitmap = null;
                    byte[] byteArray = intent.getByteArrayExtra("signature");
                    if (byteArray != null) {
                        signatureBitmap = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                        // Now you have the signature bitmap to use in this activity
                        // Do whatever you want with the signatureBitmap
                    } else {

                    }
                    saveToDb(Comment, signatureBitmap, customerId, arNumber,amountNew,selectedCurrency,baseAmt);
                }
            }

        }
    };

    private void saveToDb(String Comment,Bitmap img,String customerId,String arNumber,String amountNew,String selectedCurrency,String baseAmt){
        saveDataToArCollectionHeaderTable(Comment,img,arNumber,amountNew,selectedCurrency,baseAmt);

//        Intent intent = new Intent("finish");
//        long row = saveDataToArCollectionHeaderTable(Comment,img,arNumber);
//        intent.putExtra("headerID", "" + row);
//        insertArCollectionDetailToDB("" + row);
//        sendBroadcast(intent);
//
//        Toast.makeText(this, getResources().getString(R.string.AR_Collection_added), Toast.LENGTH_SHORT).show();
//        finish();


//        if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")){
//            new CustomAlertDialog.Builder()
//                    .with(this)
//                    .setTitle("")
//
//                    // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
//                    .setDescription(getResources().getString(R.string.Collection_successfully_share))
//                    .setPositiveButtonText(getResources().getString(R.string.yes))
//                    .setNegativeButtonText(getResources().getString(R.string.no))
//                    .setTag("share")
//                    .setSupplementValues(new String[]{String.valueOf(row), customerId})
//                    .setListener(this)
//                    .isCancelable(false)
//                    .show();
//        }
//        else{new CustomAlertDialog.Builder()
//                .with(this)
//                .setTitle("")
//
//                // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
//                .setDescription(getResources().getString(R.string.Collection_successfully_Print))
//                .setPositiveButtonText(getResources().getString(R.string.yes))
//                .setNegativeButtonText(getResources().getString(R.string.no))
//                .setTag("share")
//                .setSupplementValues(new String[]{String.valueOf(row), customerId})
//                .setListener(this)
//                .isCancelable(false)
//                .show();}


    }

    @Override
    public void arConfirm(String comment,Bitmap img) {
//        Intent intent = new Intent("finish");
//        long row = saveDataToArCollectionHeaderTable(comment,img);
//        intent.putExtra("headerID", "" + row);
//        insertArCollectionDetailToDB("" + row);
//        sendBroadcast(intent);
//        new CustomAlertDialog.Builder()
//                .with(this)
//                .setTitle("")
//                .setDescription("Do you want to share?")
//                .setPositiveButtonText("Yes")
//                .setNegativeButtonText("No")
//                .setTag("share")
//                .setSupplementValues(new String[]{String.valueOf(pkey), customer_id})
//                .setListener(this)
//                .isCancelable(true)
//                .show();
        Intent intent = new Intent("finish");
        long row = saveDataToArCollectionHeaderTable(comment,img,"","","","");
        intent.putExtra("headerID", "" + row);
        insertArCollectionDetailToDB("" + row);
        intent.setPackage(getPackageName());
        sendBroadcast(intent);
        if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")){
            new CustomAlertDialog.Builder()
                    .with(this)
                    .setTitle("")

                    // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
                    .setDescription(getResources().getString(R.string.Collection_successfully_share))
                    .setPositiveButtonText(getResources().getString(R.string.yes))
                    .setNegativeButtonText(getResources().getString(R.string.no))
                    .setTag("share")
                    .setSupplementValues(new String[]{String.valueOf(row), customer_id})
                    .setListener(this)
                    .isCancelable(false)
                    .show();
        }
        else{new CustomAlertDialog.Builder()
                .with(this)
                .setTitle("")

                // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
                .setDescription(getResources().getString(R.string.Collection_successfully_Print))
                .setPositiveButtonText(getResources().getString(R.string.yes))
                .setNegativeButtonText(getResources().getString(R.string.no))
                .setTag("share")
                .setSupplementValues(new String[]{String.valueOf(row), customer_id})
                .setListener(this)
                .isCancelable(false)
                .show();}
//        customToastCall("AR Collection added", false, 0);
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, String supp) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supp)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
        if (languageManager.getLang().equals("ar")) {
            changeLanguage("ar");
        }
        String dateTime = String.format(Locale.US, "%d-%02d-%02d",
                year, (month + 1), dayOfMonth);
        DateTimeModel model = new DateTimeModel();
        model.setValue(dateTime);
        model.setFromFormat(DateTimeModel.YYYY_MM_DD);
        model.setToFormat("dd/MM/yy");
        String parsedDate = DateTimeUtils.parseTwoDateFormats(model);
        tvChequeDate.setText(parsedDate);

    }
    private double getTotalBalanceInPayCurrency() {
        currencyData = CurrencyTableAdapter.getSingleCurrencyDetails(spinnerCurrencyList.get(spCurrency.getSelectedItemPosition()).getName());
        //tvConversionFactor.setText("( 1 "+LoginSharedPref.getBaseCurrency()+" = "+currencyData.getConversionValue()+" "+currencyCode+" )");

// Step 1: Calculate AED

        if (item_list.size() > 0) {
            double total = 0.0;
            for (int i = 0; i < item_list.size(); i++) {
                total = Double.parseDouble(item_list.get(i).getBalanceAmount()) + total;
            }
            double aedAmount = total* Double.parseDouble(currencyData.getConversionValue());
            String strTotal = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", aedAmount);

            return Double.parseDouble(strTotal);
        } else {
            return 0;
        }
    }

    @Override
    public void OnSuccessPrinting(String msg) {
        //Toast.makeText(this,msg,Toast.LENGTH_SHORT).show();

        runOnUiThread(new Runnable(){
            @Override
            public void run(){
                if( progressBar.isShowing()){
                    progressBar.dismiss();
                }

//                showAlertDialog(getResources().getString(R.string.alert),msg, getResources().getString(R.string.ok),
//                        "", "","");

                showAlertDialog(getResources().getString(R.string.alert),msg, getResources().getString(R.string.ok), "", "print", "");
            }
        });
    }


    @Override
    public void OnErrorPrinting(String msg, String id, String cusid) {
        //Toast.makeText(this,msg,Toast.LENGTH_SHORT).show();
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if ( progressBar.isShowing()) {
                    progressBar.dismiss();
                }

//                showAlertDialog(getResources().getString(R.string.alert), msg, getResources().getString(R.string.ok),
//                        "", "print", "");
                Intent intent = new Intent(ArCollectionDetailNewActivity.this, BluetoothDevicesListActivity.class);
                intent.putExtra("Print", "ARReport");
                intent.putExtra("printcustid", cusid);
                intent.putExtra("printpkey", id);
                startActivity(intent);
            }
        });
    }


    @Override
    public void OnErrorPrinting(String msg) {

        //Toast.makeText(this,msg,Toast.LENGTH_SHORT).show();
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if ( progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.alert), msg, getResources().getString(R.string.ok),
                        "", "print", "");
            }
        });
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetCustomerRouteWiseARTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {
//                    try {
                        ARCollectionTableMasterAdapter.DeleteARCollectionDataByCusID(customer_id);
                        masterList2.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetCustomerRouteWiseARJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            ArCollectionMasterModel model = new ArCollectionMasterModel();
                            if (res[i][0].equals("O")) {
                                model.setInvIdNew((res[i][0] + i));
                            } else
                                model.setInvIdNew(res[i][0]);
                            model.setInvId(res[i][0]);
                            model.setInvNumber(res[i][1]);
                            model.setDate(res[i][2]);
                            model.setInvTotalAmt(res[i][3]);
                            model.setInvBalance(res[i][4]);
                            model.setCusID(res[i][5]);
                            model.setPdcAmount(res[i][7]);
                            model.setSortdate(res[i][8]);
                            masterList2.add(model);
//                        masterListWithAllStatus.add(model);
                            ARCollectionTableMasterAdapter.insertArCollectionDataByCustomer(model, i + 1);
                        }
//                    cusData = CustomerTableAdapter.getSingleRouteCustomers(customer_id);
//                    String strTotalCreditLimit = String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(cusData.getRcs_TotalCreditLimit()));
//                    tvTotCreditLimitAmt.setText(strTotalCreditLimit);
//                    tvConsumedCrAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",getTotalBalance()+getTotalPDC()));
//                    tvTotChequeAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", getTotalPDC()));
//                    tvOrderAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", getTotalOrderAmt()));
//                    tvQuotationAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", getTotalQuotationAmt()));
//
//                    double tot=0.00;
//                    tot= getTotalBalance()+getTotalQuotationAmt()+getTotalOrderAmt()+getTotalPDC();
//                    tvTotOutstandingAmt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", getTotalBalance()));
//                    double avail=0.00;
//                    avail=Double.parseDouble(cusData.getRcs_TotalCreditLimit())-tot;
//                    tvAvailableCrAmount.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", avail));


                        getCustomerARDataFromDB(customer_id);
                        setSpinnerCategory();
                        initPaymentModeCash();
                        isImageSet1 = false;
                        isImageSet2 = false;
                        llAddReceipt.setVisibility(rBtnHardCash.isChecked() ? View.GONE : VISIBLE);
                        removeExistingImage();
                        removeExistingImage2();
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
//                    }catch (Exception e) {
//                        e.printStackTrace();
//                        if (logFile != null) {
//                            logFile.generateHeadLineLog(Constants.GetCustomerRouteWiseARPHP);
//                            logFile.generateKeyValueLog("response", response);
//                            logFile.generateKeyValueLog("exception", e.toString());
//                        }
//
//                    }

                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.GetCustomerRouteWiseARTag) {
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetCustomerRouteWiseARPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.GetCustomerRouteWiseARTag);
        }
    }
}

class DecimalDigitsInputFilterNew implements InputFilter {
    private Pattern mPattern;

    DecimalDigitsInputFilterNew(int digitsBeforeZero, int digitsAfterZero) {
        mPattern = Pattern.compile("[0-9]{0," + (digitsBeforeZero - 1) + "}+((\\.[0-9]{0," + (digitsAfterZero - 1) + "})?)||(\\.)?");
    }

    @Override
    public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
        Matcher matcher = mPattern.matcher(dest);
        if (!matcher.matches())
            return "";
        return null;
    }

}



