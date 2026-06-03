package com.product.sfa.customer.customeroperation.advancepayment;

import android.Manifest;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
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
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

//import androidx.annotation.NonNull;
//import androidx.annotation.Nullable;
//import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.Print;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.ViewCapturedImageActivity;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LocationServices.SingleRunTimePermissionHandler;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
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
import com.product.sfa.utils.sqlite.adapter.ARCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BankListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.model.ARCollectionDetailDataModel;
import com.product.sfa.utils.sqlite.model.AdvPaymentHeaderDataModel;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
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

public class AdvancePaymentActivity extends AppCompact implements AdvancePaymentDialogFragmentListener,
        CustomAlertDialog.OnAlertButtonClickListeners, GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, DatePickerDialog.OnDateSetListener {

    TextView tvActivityTitle, tvBankName, tvCheckNo, tvCheckDate, tvChequeDate, tvTotalBalanceAmt,
            tv_amount, tvCheckImage, tvTotalCashLabel;
    RadioButton rdCash, rdCheque;
    View view, albView;
    ImageView ivBack, ivDate, ivChequePic, ivClose,ivMenu,ivAddReceipt;
    EditText etChequeNo, etPayableAmt;
    Button btnConfirm;
    RelativeLayout rlTitle, rlViewDetail, rlChequeDetails, rlPdf,rlBack;
    CardView cvPdf;
    final Calendar myCalendar = Calendar.getInstance();
    private static final String IMAGE_DIRECTORY = "/demonuts";
    private final int GALLERY = 1;
    private final int CAMERA = 2;
    private Spinner bankNameSpinner;
    SpinnerAdapter bankNameAdapter;
    private ArrayList<SpinnerDataModel> bankNameList;
    private Boolean isImageSet;
    private String customer_id, transaction_id, totalCollectedAmt, totalBalanceAmount;
    Bitmap chequeImageBitmap;
    private FusedLocationProviderClient client;
    LocationManager locationManager;
    private LogFile logFile;
    CustomerDataModel cusData;
    long pkey = 0;
    RadioButton rBtnHardCash, rBtnPos,rBtnOnlinePay;
    LinearLayout llCashType,llAddReceipt;
    private final ArrayList<ArCollectionArrayList> item_list = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    LanguageManager languageManager;
    String currentPhotoPath = "";
    ProgressBar progressBar;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    private static AdvancePaymentActivity activity;
    //@RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            AdvancePaymentHeaderTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            RouteTableAdapter.init(this);
            BankListTableAdapter.init(this);
            LocationTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            ARCollectionDetailTableAdapter.init(this);
            setContentView(R.layout.activity_advance_collection_detail);

            cast();
            getIntentValues();
            if (StartEndDayProcessSharedPref.getDecimalcount().equals("2")) {
                tv_amount.setText("0.00");
                //etPayableAmt.setText("0.00");
            } else {
                tv_amount.setText("0.000");
                //etPayableAmt.setText("0.000");
            }
            etPayableAmt.requestFocus();
            showSoftKeyboard(etPayableAmt);
            checkLocationPermission();
            client = LocationServices.getFusedLocationProviderClient(this);
            setLocationListener();
            //  getCustomerARDataFromDB(customer_id);
            initValuesToViews();
            listeners();
            setSpinnerCategory();
            initPaymentModeCash();
            isImageSet = false;
            llAddReceipt.setVisibility(View.VISIBLE);
            removeExistingImage();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    public void showSoftKeyboard(View view) {
        if (view.requestFocus()) {
            InputMethodManager imm = (InputMethodManager)
                    getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.showSoftInput(view, InputMethodManager.SHOW_IMPLICIT);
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

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        currentPhotoPath = savedInstanceState.getString("currentPhotoPath");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("currentPhotoPath", currentPhotoPath);
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivMenu = albView.findViewById(R.id.iv_menu);
            etChequeNo = findViewById(R.id.et_cheque_ar_Detail);
            ivDate = findViewById(R.id.iv_date_ar_detail);
            ivChequePic = findViewById(R.id.iv_cheque_image_ar_detail);
            tvCheckImage = findViewById(R.id.tv_check_image_ar_detail);
            btnConfirm = findViewById(R.id.btn_confirm_ar_detail);
            tvBankName = findViewById(R.id.tv_bank);
            tvCheckNo = findViewById(R.id.tv_check_no_ar_detail);
            tvCheckDate = findViewById(R.id.tv_date_label);
            tvChequeDate = findViewById(R.id.tv_cheque_date_ar_detail);
            ivClose = findViewById(R.id.iv_close_ar_detail);
            rdCash = findViewById(R.id.rd_cash_ar_detail);
            rdCheque = findViewById(R.id.rd_cheque_ar_detail);
            ivAddReceipt = findViewById(R.id.iv_add_receipt_ar_collection);
            llAddReceipt = findViewById(R.id.li_add_receipt);
            rlTitle = albView.findViewById(R.id.rl_title);
//        rlPdf = albView.findViewById(R.id.rl_pdf);
//        cvPdf = albView.findViewById(R.id.cv_pdf);
            bankNameSpinner = findViewById(R.id.sp_bank);
            etPayableAmt = findViewById(R.id.et_payable_amt_ar_detail);
            tv_amount = findViewById(R.id.amount_ar_detail);
            rlViewDetail = findViewById(R.id.rl_view_ar_detail);
            rlChequeDetails = findViewById(R.id.rl_cheque_ar_details);
            tvTotalBalanceAmt = findViewById(R.id.tv_total_balance_amt_ar_detail);
            tvTotalCashLabel = findViewById(R.id.tv_tot_cash);
            rBtnHardCash = findViewById(R.id.rbtn_hard_cash_ar_collection);
            rBtnPos = findViewById(R.id.rbtn_pos_ar_collection);
            rBtnOnlinePay = findViewById(R.id.rbtn_online_pay_ar_collection);
            llCashType = findViewById(R.id.ll_cash_type);
            bankNameList = new ArrayList<>();
            languageManager = new LanguageManager(this);

            new DismissKeyboard(this, findViewById(R.id.rl_ar_Collection_detail));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initValuesToViews() {
        try {
            tvActivityTitle.setText(getText(R.string.Advance_Pay));
            tvTotalCashLabel.setVisibility(View.GONE);
            tvTotalBalanceAmt.setVisibility(View.GONE);
            rlViewDetail.setVisibility(View.GONE);
            if (CustomerTableAdapter.getPaymentSubTypes(customer_id).contains("OP") && LoginSharedPref.getRotSettlement().contains("OP")) {
                rBtnOnlinePay.setVisibility(View.VISIBLE);
            } else {
                rBtnOnlinePay.setVisibility(View.GONE);
            }
            if (CustomerTableAdapter.getPaymentSubTypes(customer_id).contains("POS") && LoginSharedPref.getRotSettlement().contains("POS")) {
                rBtnPos.setVisibility(View.VISIBLE);
            } else {
                rBtnPos.setVisibility(View.GONE);
            }
            if (CustomerTableAdapter.getPaymentSubTypes(customer_id).contains("HC") && LoginSharedPref.getRotSettlement().contains("OP")) {
                rBtnHardCash.setVisibility(View.VISIBLE);
                rBtnHardCash.setChecked(true);
                llAddReceipt.setVisibility(View.GONE);
                removeExistingImage();

            } else {
                rBtnHardCash.setVisibility(View.GONE);
                rBtnHardCash.setChecked(false);
                if (CustomerTableAdapter.getPaymentSubTypes(customer_id).contains("POS") && LoginSharedPref.getRotSettlement().contains("POS")) {
                    rBtnPos.setChecked(true);
                    rBtnOnlinePay.setChecked(false);
                    llAddReceipt.setVisibility(View.VISIBLE);
                    removeExistingImage();
                } else if (CustomerTableAdapter.getPaymentSubTypes(customer_id).contains("OP") && LoginSharedPref.getRotSettlement().contains("OP")) {
                    rBtnOnlinePay.setChecked(true);
                    rBtnPos.setChecked(false);
                    llAddReceipt.setVisibility(View.VISIBLE);
                    removeExistingImage();
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void setSpinnerCategory() {
        try {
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
            bankNameAdapter = new SpinnerAdapter(AdvancePaymentActivity.this, bankNameList);
            bankNameSpinner.setAdapter(bankNameAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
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
        } else if (digits.length() == 2) {
            string += "0." + digits;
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
        Dexter.withContext(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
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


    private void listeners() {
        try {

            requestMultiplePermissions();
            ivChequePic.setOnClickListener(v -> {
                //showPictureDialog(isImageSet)
                AskPermission();
            });
            ivAddReceipt.setOnClickListener(v -> {
                // showPictureDialog(isImageSet)
                AskPermission();
            });
            rlBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
                }
            });

            btnConfirm.setOnClickListener(v -> {
                if ((!checkEnteredData().equals(Variables.ALL_OK)) && rdCheque.isChecked()) {
                    customToastCall(checkEnteredData(), false, 0);
                } else if (!checkIfAmtEntered().equals(Variables.ALL_OK)) {
                    customToastCall(checkIfAmtEntered(), false, 0);
                } else if (rdCash.isChecked()) {
                    if (rBtnPos.isChecked() || rBtnOnlinePay.isChecked() || rBtnHardCash.isChecked()) {
                        if (rBtnOnlinePay.isChecked() || rBtnPos.isChecked()) {
                            if (isImageSet) {
                                setLocationListener();
                                customAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_add_this_advance_payment), getResources().getString(R.string.yes), getResources().getString(R.string.no), null, "Confirm");
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_cash_receipt), getResources().getString(R.string.ok), "", "start", null);
                            }
                        } else {
                            customAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_add_this_advance_payment), getResources().getString(R.string.yes), getResources().getString(R.string.no), null, "Confirm");
                        }

                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.payment_type_needed), getResources().getString(R.string.ok), "", "start", null);
                    }

                } else {
                    setLocationListener();
                    customAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_add_this_advance_payment), getResources().getString(R.string.yes), getResources().getString(R.string.no), null, "Confirm");

                }
            });

            rdCheque.setOnClickListener(v -> {
                if (rdCheque.isChecked()) {
                    initPaymentModeCheque();
                    llCashType.setVisibility(View.GONE);
                    rlChequeDetails.setVisibility(View.VISIBLE);
                    llAddReceipt.setVisibility(View.GONE);
                    removeExistingImage();
                }
            });

            rdCash.setOnClickListener(v -> {
                if (rdCash.isChecked()) {
                    initPaymentModeCash();
                    llCashType.setVisibility(View.VISIBLE);
                    rlChequeDetails.setVisibility(View.GONE);
//                llAddReceipt.setVisibility(View.GONE);
//                removeExistingImage();
                }
            });
            rBtnHardCash.setOnClickListener(v -> {
                if (rBtnHardCash.isChecked()) {
                    rBtnOnlinePay.setChecked(false);
                    rBtnPos.setChecked(false);
                    llAddReceipt.setVisibility(View.VISIBLE);
                    removeExistingImage();
                }
            });

            rBtnOnlinePay.setOnClickListener(v -> {
                if (rBtnOnlinePay.isChecked()) {
                    rBtnPos.setChecked(false);
                    rBtnHardCash.setChecked(false);
                    llAddReceipt.setVisibility(View.VISIBLE);
                    removeExistingImage();

                }
            });
            rBtnPos.setOnClickListener(v -> {
                if (rBtnPos.isChecked()) {
                    rBtnOnlinePay.setChecked(false);
                    rBtnHardCash.setChecked(false);
                    llAddReceipt.setVisibility(View.VISIBLE);
                    removeExistingImage();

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


            tv_amount.setOnClickListener(v -> {
                etPayableAmt.requestFocus();
                showSoftKeyboard(etPayableAmt);
                //amount.setVisibility(View.GONE);
                //amount.setEnabled(false);
                //etPayableAmt.setSelection(etPayableAmt.getText().length());

            });
            etPayableAmt.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                    //tv_amount.setText(addCurrencySign(s.toString()));
                    if (StartEndDayProcessSharedPref.getDecimalcount().equals("2")) {
                        tv_amount.setText(addCurrencySign(s.toString()));
                    } else {
                        tv_amount.setText(addCurrencySignfor3decimalplaces(s.toString()));
                    }
                    if (!(tv_amount.getText().toString().equals(""))) {
                        String test = tv_amount.toString();
                        char first = test.charAt(0);
                        if (tv_amount.getText().length() != 0) {
                            if (String.valueOf(first).equals(".")) {
                                tv_amount.setError(getResources().getString(R.string.Amount_should_start_with_a_digit));
                            } else {
//                            totalCollectedAmt = addCurrencySign(s.toString());
                                Double amt = Double.parseDouble(tv_amount.getText().toString());
                                totalCollectedAmt = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", amt);
                            }

                        }

                    }
                }

                @Override
                public void afterTextChanged(Editable s) {
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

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



    private void updateLabel() {
        String myFormat = "dd/MM/yy"; //In which you need put here
        SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);

        tvChequeDate.setText(sdf.format(myCalendar.getTime()));
    }

    private void clearData() {
        item_list.clear();
    }


    private void getCustomerData() {
        try {
            clearData();
            for (int i = 0; i < masterList.size(); i++) {
                ArCollectionArrayList model = new ArCollectionArrayList();
                model.setInvoiceID(masterList.get(i).getInvId());
                model.setInvoiceNumber(masterList.get(i).getInvNumber());
                model.setInvoiceAmount(masterList.get(i).getInvTotalAmt());
                model.setBalanceAmount(masterList.get(i).getInvBalance());
                model.setAllocatedAmount("0");
                model.setInvoiceDate(masterList.get(i).getDate());
                item_list.add(model);
            }
            tvTotalBalanceAmt.setText(String.format("%s", getTotalBalance()));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getCustomerARDataFromDB(String cusID) {
        masterList.clear();
        masterList = ARCollectionTableMasterAdapter.getARMasterData(cusID);
        getCustomerData();
        if (masterList.isEmpty()) {
            customAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_Collection_Data_available_for_this_customer), getResources().getString(R.string.ok), "", null, "Nodata");
        }
    }

    private void resetAllocatedAmt() {
        for (int i = 0; i < item_list.size(); i++) {
            item_list.get(i).setAllocatedAmount("0.00");
        }
    }

    private void allocateAmountsToInvoices(Double amt) {
        double total = amt;
        if (item_list.size() > 0) {
            for (int i = 0; i < item_list.size(); i++) {
                double balance = Double.parseDouble(item_list.get(i).getBalanceAmount());
                if (balance <= total) {
                    String strTotal = String.format("%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", balance);
                    item_list.get(i).setAllocatedAmount(strTotal);
                    total = total - balance;
                } else {
                    String strTotal = String.format("%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total);
                    item_list.get(i).setAllocatedAmount(strTotal);
                    total = 0;
                    break;
                }
            }
        }
        totalCollectedAmt = String.format("%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", amt);
        double currentBalance = getTotalBalance() - amt;
        totalBalanceAmount = String.format("%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", currentBalance);
    }

    private double getTotalBalance() {
        if (item_list.size() > 0) {
            double total = 0.0;
            for (int i = 0; i < item_list.size(); i++) {
                total = Double.parseDouble(item_list.get(i).getBalanceAmount()) + total;
            }
            String strTotal = String.format("%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total);
            return Double.parseDouble(strTotal);
        } else {
            return 0;
        }
    }

    private void insertArCollectionDetailToDB(String headerID) {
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
            data.setHeaderID(headerID);
            data.setStatus(Variables.STATUS_DB_INSERTED);
            pkey = ARCollectionDetailTableAdapter.insertArCollectionData(data);
            String value = "    " + item_list.get(i).getInvoiceID() + "           " +
                    item_list.get(i).getInvoiceAmount() + "         " + item_list.get(i).getInvoiceDate() +
                    "        " + item_list.get(i).getInvoiceNumber() + "         " + item_list.get(i).getAllocatedAmount();
//            logFile.generateValueLog(value);
        }
        updateStatusOfARCollection();
    }

    private void updateStatusOfARCollection() {
        try {
            for (int i = 0; i < masterList.size(); i++) {
                long row;
                Loggable.d("Master Size: " + masterList.size());
                Loggable.d("List Size: " + item_list.size());
                double balAmt = Double.parseDouble(masterList.get(i).getInvBalance());
                double enteredAmt = Double.parseDouble(item_list.get(i).getAllocatedAmount());
                if (balAmt == enteredAmt) {
                    row = ARCollectionTableMasterAdapter.updateARCollectionAllocatedAmountStatus(masterList.get(i).getpKey(), "1", "0.00");
                } else {
                    double currentBalance = balAmt - enteredAmt;
                    String bal = String.format("%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", currentBalance);
                    row = ARCollectionTableMasterAdapter.updateARCollectionBalanceAmountStatus(masterList.get(i).getpKey(), bal, "0.00");
                }
                Loggable.d("AR Master Status Updated at" + row);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        // updateARCollectionDataMaster();
    }

    private void initPaymentModeCash() {
        try {
            rdCheque.setChecked(false);
            tvBankName.setEnabled(false);
            bankNameSpinner.setEnabled(false);
            tvCheckNo.setEnabled(false);
            tvCheckDate.setEnabled(false);
            etChequeNo.setEnabled(false);
            tvChequeDate.setEnabled(false);
            ivDate.setEnabled(false);
            ivClose.setEnabled(false);
            tvCheckImage.setEnabled(false);
            ivChequePic.setEnabled(false);
            if (CustomerTableAdapter.getPaymentSubTypes(customer_id).contains("HC") && LoginSharedPref.getRotSettlement().contains("HC")) {
                rBtnHardCash.setChecked(true);
                llAddReceipt.setVisibility(View.GONE);
                removeExistingImage();
            } else {
                rBtnHardCash.setChecked(false);
                if (CustomerTableAdapter.getPaymentSubTypes(customer_id).contains("POS") && LoginSharedPref.getRotSettlement().contains("POS")) {
                    rBtnPos.setChecked(true);
                    rBtnOnlinePay.setChecked(false);
                    llAddReceipt.setVisibility(View.VISIBLE);
                    removeExistingImage();
                } else if (CustomerTableAdapter.getPaymentSubTypes(customer_id).contains("OP") && LoginSharedPref.getRotSettlement().contains("OP")) {
                    rBtnOnlinePay.setChecked(true);
                    rBtnPos.setChecked(false);
                    llAddReceipt.setVisibility(View.VISIBLE);
                    removeExistingImage();
                }
            }
            rBtnHardCash.setTextColor(getResources().getColor(R.color.grey_four));
            rBtnPos.setTextColor(getResources().getColor(R.color.grey_four));
            rBtnOnlinePay.setTextColor(getResources().getColor(R.color.grey_four));
            rBtnHardCash.setEnabled(true);
            rBtnOnlinePay.setEnabled(true);
            rBtnPos.setEnabled(true);
            clearChequeData();

            rdCheque.setTextColor(getResources().getColor(R.color.grey_one));
            tvBankName.setTextColor(getResources().getColor(R.color.grey_one));
            tvCheckNo.setTextColor(getResources().getColor(R.color.grey_one));
            tvCheckDate.setTextColor(getResources().getColor(R.color.grey_one));
            tvChequeDate.setTextColor(getResources().getColor(R.color.grey_one));
            ivDate.setColorFilter(getResources().getColor(R.color.grey_one));
            ivClose.setColorFilter(getResources().getColor(R.color.grey_one));
            tvCheckImage.setTextColor(getResources().getColor(R.color.grey_one));
            //  ivCheque.setColorFilter(getResources().getColor(R.color.grey_one));

            rdCash.setChecked(true);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void clearChequeData() {
        chequeImageBitmap = null;
        isImageSet = false;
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
        tvCheckImage.setEnabled(true);
        ivChequePic.setEnabled(true);
        rdCheque.setChecked(true);
        ivClose.setEnabled(true);
        rBtnHardCash.setChecked(false);
        rBtnHardCash.setEnabled(false);
        rBtnHardCash.setTextColor(getResources().getColor(R.color.grey_one));
        rBtnPos.setChecked(false);
        rBtnPos.setEnabled(false);
        rBtnPos.setTextColor(getResources().getColor(R.color.grey_one));
        rBtnOnlinePay.setChecked(false);
        rBtnOnlinePay.setEnabled(false);
        rBtnOnlinePay.setTextColor(getResources().getColor(R.color.grey_one));
        rdCheque.setTextColor(getResources().getColor(R.color.grey_four));
        tvBankName.setTextColor(getResources().getColor(R.color.grey_four));
        tvCheckNo.setTextColor(getResources().getColor(R.color.grey_four));
        tvCheckDate.setTextColor(getResources().getColor(R.color.grey_four));
        tvChequeDate.setTextColor(getResources().getColor(R.color.grey_four));
        ivDate.setColorFilter(getResources().getColor(R.color.grey_four));
        ivClose.setColorFilter(getResources().getColor(R.color.grey_four));
        tvCheckImage.setTextColor(getResources().getColor(R.color.grey_four));
        // ivCheque.setColorFilter(getResources().getColor(R.color.grey_four));
    }

    private String checkEnteredData() {

        if (!isChequeNumberEntered()) {
            return getResources().getString(R.string.Enter_Cheque_Number);
        } else if (isBankSelected()) {
            return getResources().getString(R.string.Select_Bank_Name);
        } else if (isCheckDateSelected()) {
            return getResources().getString(R.string.Select_Cheque_Date);
        } else if (chequeImageBitmap == null) {
            return getResources().getString(R.string.Add_Cheque_image);
        } else {
            return Variables.ALL_OK;
        }
    }

    private String checkIfAmtEntered() {
        if (tv_amount.getText().toString().length() == 0) {
            return getResources().getString(R.string.Please_enter_amount);
        } else if (Double.parseDouble(tv_amount.getText().toString()) == 0) {
            return getResources().getString(R.string.Entered_amount_should_be_greater_than_zero);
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
        return bankNameList.get(pos).getName().equals(getResources().getString(R.string.Select_Bank));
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
                            break;
                        case 3:
                            removeExistingImage();
                            break;
                    }
                });
        pictureDialog.show();
    }

    public void choosePhotoFromGallary() {
        Intent galleryIntent = new Intent(Intent.ACTION_PICK,
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI);

        startActivityForResult(galleryIntent, GALLERY);
    }

    private void takePhotoFromCamera() {
        dispatchTakePictureIntent();
    }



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
        takePictureIntent.putExtra(MediaStore.EXTRA_SCREEN_ORIENTATION, ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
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
        try {
            if (resultCode == RESULT_CANCELED) {
                return;
            }
            if (requestCode == GALLERY) {
                if (data != null) {
                    Uri contentURI = data.getData();
                    try {
                        Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), contentURI);
                        bitmap = getResizedBitmap(bitmap, 1024);
//                    bitmap = rotateImage(bitmap, 90);
                        // String path = saveImage(bitmap);
                        Toast.makeText(AdvancePaymentActivity.this, getResources().getString(R.string.Image_Added), Toast.LENGTH_SHORT).show();
                        if (rBtnOnlinePay.isChecked() || rBtnPos.isChecked() || rBtnHardCash.isChecked()) {
                            ivAddReceipt.setImageBitmap(bitmap);
                        } else {
                            ivChequePic.setImageBitmap(bitmap);
                        }
                        chequeImageBitmap = bitmap;
                        isImageSet = true;

                    } catch (IOException e) {
                        e.printStackTrace();
                        Toast.makeText(AdvancePaymentActivity.this, getResources().getString(R.string.Failed_ar), Toast.LENGTH_SHORT).show();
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
                        ivAddReceipt.setImageBitmap(rotatedBitmap);
                    } else {
                        ivChequePic.setImageBitmap(rotatedBitmap);
                    }
                    chequeImageBitmap = rotatedBitmap;
                    isImageSet = true;
                }
                // saveImage(thumbnail);
                Toast.makeText(AdvancePaymentActivity.this, getResources().getString(R.string.Image_Added), Toast.LENGTH_SHORT).show();
            } else if (requestCode == 201 && resultCode == 2) {
                removeExistingImage();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void removeExistingImage() {
        if(rBtnOnlinePay.isChecked() || rBtnPos.isChecked()){
            ivAddReceipt.setImageResource(R.drawable.addimage);
        }
        else {
            ivChequePic.setImageResource(R.drawable.addimage);
        }
        chequeImageBitmap = null;
        isImageSet = false;
    }

    private void viewSelectedImage() {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        chequeImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] byteArray = stream.toByteArray();
        Intent intent = new Intent(this, ViewCapturedImageActivity.class);
        //intent.putExtra("image", byteArray);
        intent.putExtra("intentFlag", "after");

        if(rBtnOnlinePay.isChecked() || rBtnPos.isChecked()){
            ivAddReceipt.buildDrawingCache();
            Bitmap bitmap = ivAddReceipt.getDrawingCache();
            intent.putExtra("BitmapImage", bitmap);
        }
        else {
            ivChequePic.buildDrawingCache();
            Bitmap bitmap = ivChequePic.getDrawingCache();
            intent.putExtra("BitmapImage", bitmap);
        }


        startActivityForResult(intent, 201);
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

    private long saveDataToAdvancePaymentHeaderTable(String comment, Bitmap img) {
        AdvPaymentHeaderDataModel data = new AdvPaymentHeaderDataModel();

        if (getPaymentMode().equals("CASH") || getPaymentMode().equals("C")) {
            data.setBankName("");
            data.setChequeDate("");
            data.setChequeNo("");
            data.setBankID("");
            data.setImage1("");
            data.setImage1URL("");
            data.setImage1Status("");
        } else {
            data.setBankName(getBankName());
            data.setChequeDate(getChequeDate());
            data.setChequeNo(getChequeNo());
            data.setBankID(getBankID());
            try {
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                chequeImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                byte[] byteArray = stream.toByteArray();
                chequeImageBitmap = null;
                String encoded = Base64.encodeToString(byteArray, Base64.DEFAULT);
                data.setImage1(encoded);
            }catch (Exception e){
                data.setImage1("");
            }
            data.setImage1URL("");
            data.setImage1Status(Variables.STATUS_DB_INSERTED);
        }
        if(rBtnOnlinePay.isChecked() || rBtnPos.isChecked() || rBtnHardCash.isChecked()){
            try {
                ByteArrayOutputStream streamReceipt = new ByteArrayOutputStream();
                chequeImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, streamReceipt);
                byte[] byteArrayReceipt = streamReceipt.toByteArray();
                chequeImageBitmap = null;
                String encodedReceipt = Base64.encodeToString(byteArrayReceipt, Base64.DEFAULT);
                data.setCashReceiptImage(encodedReceipt);
            }catch (Exception e) {
                data.setCashReceiptImage("");
            }

        }
        else {

//            if(isImageSet==false)
//            {
                data.setCashReceiptImage("");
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
//                    data.setCashReceiptImage("");
//
//                }
//            }
//            else {
////                ByteArrayOutputStream streamReceipt = new ByteArrayOutputStream();
////                chequeImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, streamReceipt);
////                byte[] byteArrayReceipt = streamReceipt.toByteArray();
////                chequeImageBitmap = null;
////                String encodedReceipt = Base64.encodeToString(byteArrayReceipt, Base64.DEFAULT);
////                data.setCashReceiptImage(encodedReceipt);
//                if (chequeImageBitmap != null) {
//                    ByteArrayOutputStream streamReceipt = new ByteArrayOutputStream();
//                    chequeImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, streamReceipt);
//                    byte[] byteArrayReceipt = streamReceipt.toByteArray();
//                    String encodedReceipt = Base64.encodeToString(byteArrayReceipt, Base64.DEFAULT);
//                    data.setCashReceiptImage(encodedReceipt);
//                    // Optionally, recycle the Bitmap to release its memory
//                    chequeImageBitmap.recycle();
//                } else {
//                    // Handle the case where chequeImageBitmap is null
//                    Log.e("Error", "Bitmap is null");
//                }
//            }

        }
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] byteArray2 = stream.toByteArray();
        img = null;
        String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
        data.setSignature(encoded2);
        String advseq= RouteTableAdapter.GetNextAdvSequence();
        String advNumber = "ADV_"+ LoginSharedPref.getRouteCode()+"_"+advseq;
        data.setAdvPaymentID(advNumber);
        data.setComment(comment);
        data.setCusID(customer_id);
        data.setTransactionID(transaction_id);
        data.setPaymentMode(getPaymentMode());
        // data.setTotalBalanceAmount(totalBalanceAmount);
        data.setTotalCollectedAmount(totalCollectedAmt);
        data.setImage2("");
        data.setImage2Status("");
        data.setImage2URL("");
        data.setStatus(Variables.STATUS_DB_INSERTED);
        data.setCashSubType("CH");
        if(rBtnHardCash.isChecked()){
            data.setCashSubType("HC");
        }
        else if(rBtnOnlinePay.isChecked()){
            data.setCashSubType("OP");
        }
        else if(rBtnPos.isChecked()){
            data.setCashSubType("POS");
        }
        LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
        data.setGeoCodes(geoData.getLatLong());
        data.setGeoName(geoData.getAddress());
        //CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        //if (status.isConnected() != null) {
        //    data.setCreationMode("online");
        //} else {
            data.setCreationMode("Offline");
        //}

//        if (logFile != null) {
//            logFile.generateHeadLineLog("ArCollection data");
//            logFile.generateKeyValueLog("CustomerID", customer_id);
//            logFile.generateKeyValueLog("TransactionID", transaction_id);
//            if (getPaymentMode().equals("CASH") || getPaymentMode().equals("C")) {
//                logFile.generateKeyValueLog("Bank name", "");
//                logFile.generateKeyValueLog("ChequeDate", "");
//                logFile.generateKeyValueLog("ChequeNumber", "");
//            } else {
//                logFile.generateKeyValueLog("Bank name", getBankName());
//                logFile.generateKeyValueLog("ChequeDate", getChequeDate());
//                logFile.generateKeyValueLog("ChequeNumber", getChequeNo());
//            }
//            logFile.generateKeyValueLog("Remark", comment);
//            logFile.generateKeyValueLog("PaymentMode", getPaymentMode());
//            logFile.generateKeyValueLog("Total Balance Amount", totalBalanceAmount);
//            logFile.generateKeyValueLog("Total Collected Amount", totalCollectedAmt);
//            logFile.generateKeyValueLog("ChequeNumber", getChequeNo());
//            logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
//            logFile.generateKeyValueLog("GeoName", geoData.getAddress());
//            logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
//            logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
//            logFile.generateKeyValueLog("Status", "success");
//        }
        long pKey = AdvancePaymentHeaderTableAdapter.insertArCollectionHeaderData(data);
        RouteTableAdapter.UpdateAdvSequence();
        //updateAdvPaymentID(pKey);
//        if (data.getPaymentMode().equals("CASH") || data.getPaymentMode().equals("C")) {
//            updateCustomerUsedCreditLimit(data.getTotalCollectedAmount());
//        }
        return pKey;
    }

    private void updateAdvPaymentID(long pKey) {
        String shortName = CustomerTableAdapter.getSingleCustomerShortName(customer_id);
        String dateStamp = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM);
        String paymentID = shortName + "-" + dateStamp + "-" + "" + pKey;
        AdvancePaymentHeaderTableAdapter.updateARCollectionID(pKey, paymentID);
    }

    private void updateCustomerUsedCreditLimit(String amount) {
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        double usedcreditlimit = Double.parseDouble(cusData.getRcs_UsedCreditLimit());
        double finalamount = usedcreditlimit - Double.parseDouble(amount);
        CustomerTableAdapter.updateUsedCreditLimit(customer_id, String.valueOf(finalamount));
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
        try {
            if (String.valueOf(tag).equals("Confirm")) {
                AdvancePaymentDialogFragment confirmDialog = new AdvancePaymentDialogFragment();
                confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
            }
            if (String.valueOf(tag).equals("share")) {
                String[] sup = (String[]) supplementaryValues;
                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                    Intent intent = new Intent(AdvancePaymentActivity.this, PdfCreatorActivity.class);
                    intent.putExtra("pkey", sup[0]);
                    intent.putExtra("custid", customer_id);
                    intent.putExtra("pageFlag", "ap");
                    startActivity(intent);
                    finish();
                } else {
                    printerlist.clear();
                    printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
                    if (printerlist.size() == 1) {
//                    String dupl_status = ARCollectionHeaderTableAdapter.getDuplicateStatus( sup[0]);
//                    if (printerlist.get(0).getPrinterModel().equals("6824")) {
//                        progressBar.setCancelable(false);
//                        progressBar.setTitle("");
//                        progressBar.setDescription(getResources().getString(R.string.Printing_Advance_Collection));
//                        progressBar.show();
//                        Print print = new Print(AdvancePaymentActivity.this,  sup[0], customer_id, AdvancePaymentActivity.activity, dupl_status, printerlist.get(0).getMacID(), "ARReport");
//                        print.printData();
//                    } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
//                        progressBar.setCancelable(false);
//                        progressBar.setTitle("");
//                        progressBar.setDescription(getResources().getString(R.string.Printing_Advance_Collection));
//                        progressBar.show();
//                        String macAdd = printerlist.get(0).getMacID();
//                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
//                        Rp4Printer printer = new Rp4Printer(AdvancePaymentActivity.this, path, macAdd, "ar", sup[0],customer_id, dupl_status);
//                        printer.print();
//                    }
                        finish();
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
                                getResources().getString(R.string.ok), "", "norpprinter", null);

                    }
                }


            }
            if (String.valueOf(tag).equals("back")) {
                finish();

            }
            if (String.valueOf(tag).equals("norpprinter")) {
                finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("share")) {
            Toast.makeText(this, getResources().getString(R.string.Payment_is_successfully_added), Toast.LENGTH_SHORT).show();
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
                    data.setLocacuracy("" + location.getAccuracy());
                    data.setLatitude("" + location.getLatitude());
                    data.setLongitude("" + location.getLongitude());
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
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(AdvancePaymentActivity.this)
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
                                    AdvancePaymentActivity.this, 1000);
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
    public void apConfirm(String comment, Bitmap img) {
        try {
            Intent intent = new Intent("finish");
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
//        Intent intent = new Intent("finish");
            long row = saveDataToAdvancePaymentHeaderTable(comment, img);
            //Toast.makeText(this, getResources().getString(R.string.Payment_is_successfully_added), Toast.LENGTH_SHORT).show();
            //finish();
            intent.putExtra("headerID", "" + row);
            //    insertArCollectionDetailToDB("" + row);
            intent.setPackage(getPackageName());
            sendBroadcast(intent);
            if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                new CustomAlertDialog.Builder()
                        .with(this)
                        .setTitle("")
                        // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
                        .setDescription(getResources().getString(R.string.adv_successfully_share))
                        .setPositiveButtonText(getResources().getString(R.string.yes))
                        .setNegativeButtonText(getResources().getString(R.string.no))
                        .setTag("share")
                        .setSupplementValues(new String[]{String.valueOf(row), customer_id})
                        .setListener(this)
                        .isCancelable(false)
                        .show();
            } else {

                new CustomAlertDialog.Builder()
                        .with(this)
                        .setTitle("")
                        // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
                        .setDescription(getResources().getString(R.string.adv_successfully_Print))
                        .setPositiveButtonText(getResources().getString(R.string.yes))
                        .setNegativeButtonText(getResources().getString(R.string.no))
                        .setTag("share")
                        .setSupplementValues(new String[]{String.valueOf(row), customer_id})
                        .setListener(this)
                        .isCancelable(false)
                        .show();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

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


}

class DecimalDigitsInputFilter implements InputFilter {
    private Pattern mPattern;

    DecimalDigitsInputFilter(int digitsBeforeZero, int digitsAfterZero) {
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

