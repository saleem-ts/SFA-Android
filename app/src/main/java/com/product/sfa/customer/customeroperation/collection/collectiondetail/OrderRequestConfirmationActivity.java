package com.product.sfa.customer.customeroperation.collection.collectiondetail;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;

import android.Manifest;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.OpenableColumns;
import android.provider.Settings;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.github.gcacace.signaturepad.views.SignaturePad;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.DexterError;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.PermissionRequestErrorListener;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.CollectionActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;

import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FGValueTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FGValueTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.OrderARInvoiceImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.OrderRequestImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailAssignmentTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;

import com.product.sfa.utils.sqlite.model.AssignmentQtyDataModel;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.FGValueDataModel;
import com.product.sfa.utils.sqlite.model.LineItemDiscDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.QualificationQtyDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderDetailsDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

public class OrderRequestConfirmationActivity extends AppCompatActivity implements DatePickerDialog.OnDateSetListener, CustomAlertDialogOld.OnAlertButtonClickListeners{
    CardView cvSelectDate;
    TextView tv_confirm, tvSelectDate, tvLpoPdf,tvOtherFilePdf;
    EditText etComments,etLpoNumber;
    ImageView ivLpoAttachment, ivAttachFileImage, ivClear, ivFilter, ivDot, ivMenu;
    Button btnProceed, btnQuotation;
    RelativeLayout rlClose, rlDate, rlPoAttachment, rlBack,rlOtherAttachFiles,rlRemarks,rlSignature,rlLpoNumber;
    CardView cvAttachPO,cvAttachFile,cvLpoAttachment,cvAttachFileImage;
    Button btnRemove,btnClear;
    TextView tvActivityTitle;
    View albView;
    LanguageManager languageManager;
    private Animator currentAnimator;
    Uri uriPdfFile;
    String pdfName = "";
    Uri uriPdfFileOthers;
    String pdfNameOthers = "";
    String encoded;
    Boolean isImageSet = false;
    Boolean isImageSetOthers = false;
    private int shortAnimationDuration;
    String imageCalled = "";
    CustomerDataModel cusData;
    String isPage,remarks,List,pKey,customer_id,Type, transaction_id,header_id,paymentType,approval_header_id,ooa_id;
    SignaturePad signaturePad;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    private ArrayList<SalesOrderHeaderDataModel> item_header_list = new ArrayList<>();
    private ArrayList<SalesOrderDetailsDataModel> item_list = new ArrayList<>();

    private ArrayList<FGValueDataModel> FGValue_list = new ArrayList<>();

    private static final String IMAGE_DIRECTORY = "/demonuts";
    private static final String IMAGE_DIRECTORY1 = "/demonuts";
    private int GALLERY = 1, CAMERA = 2,FILE = 3;


    private ArrayList<QualificationQtyDataModel> Qual_list = new ArrayList<>();
    private ArrayList<AssignmentQtyDataModel> Assign_list = new ArrayList<>();
    private ArrayList<LineItemDiscDataModel> LineItem_list = new ArrayList<>();
    private ArrayList<AssignmentQtyDataModel> AssgnQtyArray = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        OrderRequestImageAndPdfTableAdapter.init(this);
        OrderARInvoiceImageAndPdfTableAdapter.init(this);
        SalesOrderHeaderTableAdapter.init(this);
        NewCollectionDetailTableAdapter.init(this);
        RouteTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        NewCollectionHeaderTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        AssignmentQtyTableAdapter.init(this);
        LineItemDiscTableAdapter.init(this);
        FGValueTempTableAdapter.init(this);
        FGValueTableAdapter.init(this);
        SalesOrderDetailTableAdapter.init(this);
        CusOrderAmtTableAdapter.init(this);
        PrinterTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_request_confirmation);
        getIntentValues();
        cast();
        listener();
        initValuesToViews();
    }

    @Override
    public void onBackPressed() {
        if (!isImageSet) {
            finish();
        }
//        if (!isImageSetOthers) {
//            finish();
//        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("isPage")) {
            isPage = getIntent().getStringExtra("isPage");
            pKey = getIntent().getStringExtra("pKey");
            List = getIntent().getStringExtra("transaction_id");
            remarks = getIntent().getStringExtra("remarks");
            customer_id = getIntent().getStringExtra("customer_id");
            Type = getIntent().getStringExtra("Type");
            transaction_id = getIntent().getStringExtra("transaction_id");
            header_id = getIntent().getStringExtra("header_id");
            paymentType = getIntent().getStringExtra("paymentType");
            approval_header_id = getIntent().getStringExtra("approval_header_id");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        isPage = savedInstanceState.getString("isPage");
        pKey = savedInstanceState.getString("pKey");
        List = savedInstanceState.getString("List");
        remarks = savedInstanceState.getString("remarks");
        customer_id = savedInstanceState.getString("customer_id");
        Type = savedInstanceState.getString("Type");
        transaction_id = savedInstanceState.getString("transaction_id");
        header_id = savedInstanceState.getString("header_id");
        paymentType = savedInstanceState.getString("paymentType");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("isPage", isPage);
        outState.putString("pKey", pKey);
        outState.putString("List", List);
        outState.putString("remarks", remarks);
        outState.putString("Type", Type);
        outState.putString("transaction_id", transaction_id);
        outState.putString("header_id", header_id);
        outState.putString("paymentType",paymentType);
    }
//
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.order_request));

        CustomerDataModel cusData = CustomerTableAdapter.getOrderData(customer_id);

        if (Type.equals("D")) {
            rlDate.setVisibility(View.VISIBLE);
            rlSignature.setVisibility(View.GONE);
            rlRemarks.setVisibility(View.GONE);
            rlPoAttachment.setVisibility(View.GONE);
            rlOtherAttachFiles.setVisibility(View.GONE);
            rlLpoNumber.setVisibility(View.GONE);
        } else {
            rlDate.setVisibility(View.VISIBLE);
            rlPoAttachment.setVisibility(View.VISIBLE);
            rlLpoNumber.setVisibility(View.VISIBLE);
            rlOtherAttachFiles.setVisibility(View.VISIBLE);
            if (cusData.getEnableOrderSign().equals("Y")) {
                rlSignature.setVisibility(View.VISIBLE);
            } else {
                rlSignature.setVisibility(View.GONE);
            }

            if (cusData.getRcs_IsRemarkOrderReq().equals("Y")) {
                rlRemarks.setVisibility(View.VISIBLE);
            } else {
                rlRemarks.setVisibility(View.GONE);
            }
            if (cusData.getRCS_IsAttachmentsOrder().equals("Y")) {
                rlOtherAttachFiles.setVisibility(View.VISIBLE);
                rlPoAttachment.setVisibility(View.VISIBLE);
            } else {
                rlOtherAttachFiles.setVisibility(View.GONE);
                rlPoAttachment.setVisibility(View.GONE);
            }
        }


        if (LoginSharedPref.getWeekendDays().equals("") || LoginSharedPref.getWeekendDays().equals("0")) {
            Calendar tomorrowCalendar = Calendar.getInstance();
            tomorrowCalendar.add(Calendar.DAY_OF_MONTH, 1);
            int year = tomorrowCalendar.get(Calendar.YEAR);
            int month = tomorrowCalendar.get(Calendar.MONTH);
            int dayOfMonth = tomorrowCalendar.get(Calendar.DAY_OF_MONTH);

            // Set tomorrow's date on the TextView
            String tomorrowDate = dayOfMonth + "/" + (month + 1) + "/" + year;
            tvSelectDate.setText(tomorrowDate);
        } else {

            dateIs();

//            Calendar tomorrowCalendar = Calendar.getInstance();
//            tomorrowCalendar.add(Calendar.DAY_OF_MONTH, 1);
//
//            // Loop until we find a valid (non-weekend) date
//            while (isWeekend(tomorrowCalendar)) {
//                tomorrowCalendar.add(Calendar.DAY_OF_MONTH, 1);
//            }
//
//            // Get the non-weekend date
//            int year = tomorrowCalendar.get(Calendar.YEAR);
//            int month = tomorrowCalendar.get(Calendar.MONTH);
//            int dayOfMonth = tomorrowCalendar.get(Calendar.DAY_OF_MONTH);
//
//            // Set the non-weekend date on the TextView
//            String tomorrowDate = dayOfMonth + "/" + (month + 1) + "/" + year;
//            tvSelectDate.setText(tomorrowDate);
        }
    }


    private void dateIs() {
        // Get tomorrow's date
        Calendar tomorrowCalendar = Calendar.getInstance();
        tomorrowCalendar.add(Calendar.DAY_OF_MONTH, 1);

        // Check if tomorrow's date is a weekend
        if (isWeekend(tomorrowCalendar)) {
            // If tomorrow is a weekend, find the next available weekday
            while (isWeekend(tomorrowCalendar)) {
                tomorrowCalendar.add(Calendar.DAY_OF_MONTH, 1);
            }
        }

        // Get the date components
        int year = tomorrowCalendar.get(Calendar.YEAR);
        int month = tomorrowCalendar.get(Calendar.MONTH);
        int dayOfMonth = tomorrowCalendar.get(Calendar.DAY_OF_MONTH);

        // Set the non-weekend date on the TextView
        String tomorrowDate = dayOfMonth + "/" + (month + 1) + "/" + year;
        tvSelectDate.setText(tomorrowDate);
    }

//// Function to check if a given date is a weekend
//        private boolean isWeekend(Calendar calendar) {
//            String weekendDays = LoginSharedPref.getWeekendDays();
//            int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
//            if (weekendDays.contains("Sun") && dayOfWeek == Calendar.SUNDAY) {
//                return true;
//            }
//            if (weekendDays.contains("Mon") && dayOfWeek == Calendar.MONDAY) {
//                return true;
//            }
//            if (weekendDays.contains("Tue") && dayOfWeek == Calendar.TUESDAY) {
//                return true;
//            }
//            if (weekendDays.contains("Wed") && dayOfWeek == Calendar.WEDNESDAY) {
//                return true;
//            }
//            if (weekendDays.contains("Thu") && dayOfWeek == Calendar.THURSDAY) {
//                return true;
//            }
//            if (weekendDays.contains("Fri") && dayOfWeek == Calendar.FRIDAY) {
//                return true;
//            }
//            if (weekendDays.contains("Sat") && dayOfWeek == Calendar.SATURDAY) {
//                return true;
//            }
//            return false;
//        }

    private void cast() {
        albView = findViewById(R.id.ab_order);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rlBack = albView.findViewById(R.id.rl_back);
        cvSelectDate = findViewById(R.id.cv_start_date);
        tvSelectDate = findViewById(R.id.tv_select_date);
        cvAttachPO = findViewById(R.id.cv_attach);
        cvAttachFile = findViewById(R.id.cv_other_files);
        cvLpoAttachment = findViewById(R.id.LpoAttachment);
        ivLpoAttachment = findViewById(R.id.iv_img_capture);
        cvAttachFileImage = findViewById(R.id.cv_otherfiles);
        ivAttachFileImage = findViewById(R.id.iv_otherfiles);
        tvLpoPdf = findViewById(R.id.tv_attachDocument);
        tvOtherFilePdf = findViewById(R.id.tv_other_filess);
        btnRemove = findViewById(R.id.btn_remove_place_order);
        rlClose = findViewById(R.id.rl_close);
        etComments = findViewById(R.id.et_remark);
        etLpoNumber = findViewById(R.id.et_lpoNumber);
        rlDate = findViewById(R.id.rl_date);
        rlPoAttachment = findViewById(R.id.rl_lpo);
        rlOtherAttachFiles = findViewById(R.id.rl_other_files);
        rlRemarks = findViewById(R.id.rl_remarks);
        rlSignature = findViewById(R.id.rl_signature);
        btnProceed = findViewById(R.id.btn_proceed_collection_detail);
        signaturePad = findViewById(R.id.signaturePad);
        btnClear = findViewById(R.id.btn_clear_signature);
        rlLpoNumber = findViewById(R.id.rl_lpoNo);
        languageManager = new LanguageManager(this);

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


//    private void showDatePickerDialog() {
//        changeLanguage("en");
//
//        // Get current date
//        Calendar currentCalendar = Calendar.getInstance();
//        int currentYear = currentCalendar.get(Calendar.YEAR);
//        int currentMonth = currentCalendar.get(Calendar.MONTH);
//        int currentDayOfMonth = currentCalendar.get(Calendar.DAY_OF_MONTH);
//
//        // Create DatePickerDialog with today's date as default
//        DatePickerDialog datePickerDialog = new DatePickerDialog(
//                this,
//                this,
//                currentYear,
//                currentMonth,
//                currentDayOfMonth
//        );
//
//        // Disable weekends
//        disableWeekends(datePickerDialog);
//
//        datePickerDialog.show();
//    }

    private void showDatePickerDialog(){

        changeLanguage("en");
        // Get today's calendar instance
        Calendar calendar = Calendar.getInstance();

        // Calculate the maximum selectable date (3 days from today)
        Calendar maxCalendar = Calendar.getInstance();
        maxCalendar.add(Calendar.DAY_OF_MONTH, 2); // 2 because today is also counted

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                this,
                Calendar.getInstance().get(Calendar.YEAR),
                Calendar.getInstance().get(Calendar.MONTH),
                Calendar.getInstance().get(Calendar.DAY_OF_MONTH)



        );
        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());

        // Set the minimum selectable date to today
        datePickerDialog.getDatePicker().setMinDate(calendar.getTimeInMillis());
        // Set the maximum selectable date to 3 days from today
        datePickerDialog.getDatePicker().setMaxDate(maxCalendar.getTimeInMillis());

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


    // Function to disable weekends
    private void disableWeekends(DatePickerDialog datePickerDialog) {
        Calendar calendar = Calendar.getInstance();
        int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
        if (dayOfWeek == Calendar.SATURDAY || dayOfWeek == Calendar.SUNDAY) {
            // Move to the next available weekday
            while (dayOfWeek == Calendar.SATURDAY || dayOfWeek == Calendar.SUNDAY) {
                calendar.add(Calendar.DAY_OF_MONTH, 1);
                dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
            }
        }
        datePickerDialog.getDatePicker().setMinDate(calendar.getTimeInMillis());
    }

    @Override
    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
        // Get the selected date
        Calendar selectedDate = Calendar.getInstance();
        selectedDate.set(year, month, dayOfMonth);

        // Check if the selected date is today and not a weekend
        Calendar today = Calendar.getInstance();
        if (!isWeekend(selectedDate) && selectedDate.get(Calendar.YEAR) == today.get(Calendar.YEAR)
                && selectedDate.get(Calendar.MONTH) == today.get(Calendar.MONTH)
                && selectedDate.get(Calendar.DAY_OF_MONTH) == today.get(Calendar.DAY_OF_MONTH)) {
            // Set the selected date
            setSelectedDate(selectedDate);
        } else {
            // Check if the selected date is a weekend
            if (isWeekend(selectedDate)) {
                // Show an alert dialog indicating it's a holiday
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Selected_day_is_a_holiday), getResources().getString(R.string.ok), "", "");

            }
            // Move to the next available weekday
            while (isWeekend(selectedDate)) {
                selectedDate.add(Calendar.DAY_OF_MONTH, 1);
            }
            // Set the next available weekday as the selected date
            setSelectedDate(selectedDate);
        }
        if (languageManager.getLang().equals("ar")) {
            changeLanguage("ar");
        }
    }

    // Function to set the selected date to the TextView
    private void setSelectedDate(Calendar selectedDate) {
        // Format the selected date
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        String formattedDate = sdf.format(selectedDate.getTime());

        // Set the formatted date to the TextView
        tvSelectDate.setText(formattedDate);
    }

    // Function to check if a given date is a weekend
    private boolean isWeekend(Calendar calendar) {
        String weekendDays = LoginSharedPref.getWeekendDays();
        int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
        switch (dayOfWeek) {
            case Calendar.SUNDAY:
                return weekendDays.contains("Sun");
            case Calendar.MONDAY:
                return weekendDays.contains("Mon");
            case Calendar.TUESDAY:
                return weekendDays.contains("Tue");
            case Calendar.WEDNESDAY:
                return weekendDays.contains("Wed");
            case Calendar.THURSDAY:
                return weekendDays.contains("Thu");
            case Calendar.FRIDAY:
                return weekendDays.contains("Fri");
            case Calendar.SATURDAY:
                return weekendDays.contains("Sat");
            default:
                return false;
        }
    }
    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        cvSelectDate.setOnClickListener(v -> {
            showDatePickerDialog();
        });
        cvAttachPO.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imageCalled = "po";
                requestMultiplePermissions();
            }
        });
        cvAttachFile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imageCalled = "others";
                requestMultiplePermissions();
            }
        });
        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                signaturePad.clear();
            }
        });
        signaturePad.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                // Clear focus from etComments
                etComments.clearFocus();

                // Hide the soft keyboard
                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.hideSoftInputFromWindow(signaturePad.getWindowToken(), 0);

                // Return false to allow the touch event to be handled normally
                return false;
            }
        });
        btnProceed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(tvSelectDate.getText().toString().equals("") || tvSelectDate.getText().toString().equals("Select Date")){
                    tvSelectDate.setError(getResources().getString(R.string.date_is_mandatory));
                    tvSelectDate.clearFocus();
                }
                 else {

                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
                }
            }
        });
    }
    private void  requestMultiplePermissions(){
        Dexter.withActivity(this)
                .withPermissions(
                        Manifest.permission.CAMERA,
                        Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        // check if all permissions are granted
                        if (report.areAllPermissionsGranted()) {
//                            Toast.makeText(getApplicationContext(), "All permissions are granted by user!", Toast.LENGTH_SHORT).show();
                            showPictureDialog();
                        }

                        // check for permanent denial of any permission
                        if (report.isAnyPermissionPermanentlyDenied()) {
                            // show alert dialog navigating to Settings
                            //openSettingsDialog();
                            openSettings();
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
//                        Toast.makeText(getApplicationContext(), "Some Error! ", Toast.LENGTH_SHORT).show();
                    }
                })
                .onSameThread()
                .check();
    }

    private void showPictureDialog() {

        AlertDialog.Builder pictureDialog = new AlertDialog.Builder(this);
        pictureDialog.setTitle( getResources().getString(R.string.Select_Action));
        String[] pictureDialogItems = {
                getResources().getString(R.string.Select_photo_from_gallery),
                getResources().getString(R.string.Capture_photo_from_camera),
                getResources().getString(R.string.select_file)
        };
        pictureDialog.setItems(pictureDialogItems,
                new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        switch (which) {
                            case 0:
                                choosePhotoFromGallary();
                                break;
                            case 1:
                                takePhotoFromCamera();
                                break;
                            case 2:
                                showFileChooser();
                                break;
                        }
                    }
                });
        pictureDialog.show();
    }

    public void choosePhotoFromGallary() {
        String[] mimeTypes =
                {"image/jpeg", "image/x-png"};
        Intent galleryIntent = new Intent(Intent.ACTION_PICK,
                android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        galleryIntent.putExtra(Intent.EXTRA_MIME_TYPES, mimeTypes);
        galleryIntent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(galleryIntent, GALLERY);
    }

    private void takePhotoFromCamera() {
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

    private void showFileChooser() {
        String[] mimeTypes =
                {"application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", // .doc & .docx
//                        "application/vnd.ms-powerpoint", "application/vnd.openxmlformats-officedocument.presentationml.presentation", // .ppt & .pptx
                        "application/vnd.ms-excel", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", // .xls & .xlsx
                        "text/plain",
                        "application/pdf"};

        //  String[] mimetypes = {"image/*", "application/pdf"};
        Intent intent = new Intent();
        intent.putExtra(Intent.EXTRA_MIME_TYPES, mimeTypes);
        intent.setType("*/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, getResources().getString(R.string.Select_Pdf)),FILE);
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

    @SuppressLint("Range")
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == this.RESULT_CANCELED) {
            return;
        }

        if(imageCalled.equals("po")) {
            if (requestCode == GALLERY) {
                if (data != null) {
                    Uri contentURI = data.getData();
                    try {
                        cvLpoAttachment.setVisibility(View.VISIBLE);
                        cvAttachPO.setVisibility(View.GONE);
//                        cvAttachFileImage.setVisibility(View.VISIBLE);
//                        cvAttachFile.setVisibility(View.GONE);
                        final Bitmap[] finalBitmap = new Bitmap[1];
                        finalBitmap[0] = MediaStore.Images.Media.getBitmap(this.getContentResolver(), contentURI);
                        finalBitmap[0] = getResizedBitmap(finalBitmap[0], 1024);
                        String path = saveImage(finalBitmap[0]);
                        Toast.makeText(OrderRequestConfirmationActivity.this, getResources().getString(R.string.Image_Saved), Toast.LENGTH_SHORT).show();
                        ivLpoAttachment.setImageBitmap(finalBitmap[0]);
//                        ivAttachFileImage.setImageBitmap(bitmap2);

                        ivLpoAttachment.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                zoomImageFromThumb(ivLpoAttachment, finalBitmap[0],"po");
                                isImageSet = true;
                                pdfName = "";
//                            scrollView.setVisibility(View.GONE);
                                rlDate.setVisibility(View.GONE);
                                albView.setVisibility(View.GONE);
                                rlPoAttachment.setVisibility(View.GONE);
                                rlOtherAttachFiles.setVisibility(View.GONE);
                                rlRemarks.setVisibility(View.GONE);
                                rlLpoNumber.setVisibility(View.GONE);
                                rlSignature.setVisibility(View.GONE);
                                btnProceed.setVisibility(View.GONE);
                                btnRemove.setVisibility(View.VISIBLE);
                                rlClose.setVisibility(View.VISIBLE);
                            }
                        });

//

                    } catch (IOException e) {
                        e.printStackTrace();
                        Toast.makeText(OrderRequestConfirmationActivity.this, getResources().getString(R.string.Failed), Toast.LENGTH_SHORT).show();
                    }
                }

            } else if (requestCode == CAMERA) {
                cvLpoAttachment.setVisibility(View.VISIBLE);
                cvAttachPO.setVisibility(View.GONE);
//                cvAttachFileImage.setVisibility(View.VISIBLE);
//                cvAttachFile.setVisibility(View.GONE);
                final Bitmap[] finalBitmap1 = new Bitmap[1];

                File imgFile = new File(currentPhotoPath);
                finalBitmap1[0] = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                finalBitmap1[0] = getResizedBitmap(finalBitmap1[0], 1024);
                ivLpoAttachment.setImageBitmap(finalBitmap1[0]);
//                ivAttachFileImage.setImageBitmap(thumbnail1);
                saveImage(finalBitmap1[0]);
//                ivAttachFileImage.setImageBitmap(thumbnail1);
                ivLpoAttachment.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        zoomImageFromThumb(ivLpoAttachment, finalBitmap1[0],"po");
                        isImageSet = true;
                        pdfName = "";
//                    scrollView.setVisibility(View.GONE);
                        rlDate.setVisibility(View.GONE);
                        albView.setVisibility(View.GONE);
                        rlPoAttachment.setVisibility(View.GONE);
                        rlOtherAttachFiles.setVisibility(View.GONE);
                        rlRemarks.setVisibility(View.GONE);
                        rlLpoNumber.setVisibility(View.GONE);
                        rlSignature.setVisibility(View.GONE);
                        btnProceed.setVisibility(View.GONE);
                        btnRemove.setVisibility(View.VISIBLE);
                        rlClose.setVisibility(View.VISIBLE);
                    }
                });

                Toast.makeText(OrderRequestConfirmationActivity.this, getResources().getString(R.string.Image_Saved), Toast.LENGTH_SHORT).show();

            } else if (requestCode == FILE) {
                cvLpoAttachment.setVisibility(View.GONE);
                cvAttachPO.setVisibility(View.VISIBLE);
                if (tvLpoPdf.getText().length() > 0) {
                    tvLpoPdf.setText("");
                }

                /////////////
                String uriString = data.getData().toString();
                File myFile = new File(uriString);
                if (getFileSize(data.getData()) <= 2.0) {
                    uriPdfFile = data.getData();
                    if (uriString.startsWith("content://")) {
                        Cursor cursor = null;
                        try {
                            cursor = this.getContentResolver().query(uriPdfFile, null, null, null, null);
                            if (cursor != null && cursor.moveToFirst()) {
                                pdfName = cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME));
                            }
                        } finally {
                            if (cursor != null) {
                                cursor.close();
                            }
                        }
                    } else if (uriString.startsWith("file://")) {
                        pdfName = myFile.getName();
                    }
                    if (pdfName.equals("")) {
                        tvLpoPdf.setText(uriPdfFile.getLastPathSegment());
                    } else {
                        tvLpoPdf.setText(pdfName);
                    }

                    String destinationFolderName = "/SFA/OrderPdf";
                    String destinationPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + destinationFolderName+"/";

                    File destinationFolder = new File(destinationPath);
                    if (!destinationFolder.exists()) {
                        destinationFolder.mkdirs();
                    }

                    String ordNumber;
                    ordNumber = SalesOrderHeaderTableAdapter.getOrderNumber();
                    String destinationFileName = ordNumber+".pdf"; // Replace with your desired file name
                    File destinationFile = new File(destinationFolder, destinationFileName);

                    try {
                        InputStream inputStream = getContentResolver().openInputStream(uriPdfFile);
                        OutputStream outputStream = new FileOutputStream(destinationFile);
                        byte[] buffer = new byte[1024];
                        int length;
                        while ((length = inputStream.read(buffer)) > 0) {
                            outputStream.write(buffer, 0, length);
                        }
                        outputStream.flush();
                        outputStream.close();
                        inputStream.close();

                        // File saved successfully
                        Toast.makeText(this, "File saved successfully", Toast.LENGTH_SHORT).show();

                    } catch (IOException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Failed to save file", Toast.LENGTH_SHORT).show();
                    }

                } else {
                    Toast.makeText(this, "Pick file size less than 2mb", Toast.LENGTH_SHORT).show();
                }
//
//                String uriString = data.getData().toString();
//                File myFile = new File(uriString);
//                if (getFileSize(data.getData()) <= 2.0) {
//                    uriPdfFile = data.getData();
//                    if (uriString.startsWith("content://")) {
//                        Cursor cursor = null;
//                        try {
//                            cursor = this.getContentResolver().query(uriPdfFile, null, null, null, null);
//                            if (cursor != null && cursor.moveToFirst()) {
//                                pdfName = cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME));
//                            }
//                        } finally {
//                            cursor.close();
//                        }
//                    } else if (uriString.startsWith("file://")) {
//                        pdfName = myFile.getName();
//                    }
//                    if (pdfName.equals("")) {
//                        tvLpoPdf.setText(uriPdfFile.getLastPathSegment());
//                    } else {
//                        tvLpoPdf.setText(pdfName);
//                    }
//
//                } else {
//                    Toast.makeText(this, "Pick file size less than 2mb", Toast.LENGTH_SHORT).show();
//                }


            }
        }else if(imageCalled.equals("others")){
            if (requestCode == GALLERY) {
                if (data != null) {
                    Uri contentURI = data.getData();
                    try {
                        cvAttachFileImage.setVisibility(View.VISIBLE);
                        cvAttachFile.setVisibility(View.GONE);
                        Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), contentURI);
                        String path = saveImage1(bitmap);
                        Toast.makeText(OrderRequestConfirmationActivity.this, getResources().getString(R.string.Image_Saved), Toast.LENGTH_SHORT).show();
                        ivAttachFileImage.setImageBitmap(bitmap);

                        ivAttachFileImage.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                zoomImageFromThumb(ivAttachFileImage, bitmap,"others");
                                isImageSet = true;
                                pdfNameOthers = "";
                                rlDate.setVisibility(View.GONE);
                                albView.setVisibility(View.GONE);
                                rlPoAttachment.setVisibility(View.GONE);
                                rlOtherAttachFiles.setVisibility(View.GONE);
                                rlRemarks.setVisibility(View.GONE);
                                rlLpoNumber.setVisibility(View.GONE);
                                rlSignature.setVisibility(View.GONE);
                                btnProceed.setVisibility(View.GONE);
                                btnRemove.setVisibility(View.VISIBLE);
                                rlClose.setVisibility(View.VISIBLE);
                            }
                        });


                    } catch (IOException e) {
                        e.printStackTrace();
                        Toast.makeText(OrderRequestConfirmationActivity.this, getResources().getString(R.string.Failed), Toast.LENGTH_SHORT).show();
                    }
                }

            } else if (requestCode == CAMERA) {
//                cvLpoAttachment.setVisibility(View.VISIBLE);
//                cvAttachPO.setVisibility(View.GONE);
                cvAttachFileImage.setVisibility(View.VISIBLE);
                cvAttachFile.setVisibility(View.GONE);
                final Bitmap[] finalBitmap1 = new Bitmap[1];

                File imgFile = new File(currentPhotoPath);
                finalBitmap1[0] = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                finalBitmap1[0] = getResizedBitmap(finalBitmap1[0], 1024);
                ivAttachFileImage.setImageBitmap(finalBitmap1[0]);
                saveImage1(finalBitmap1[0]);
                ivAttachFileImage.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        zoomImageFromThumb(ivAttachFileImage, finalBitmap1[0],"others");
                        isImageSet = true;
                        pdfNameOthers = "";
                        rlDate.setVisibility(View.GONE);
                        albView.setVisibility(View.GONE);
                        rlPoAttachment.setVisibility(View.GONE);
                        rlOtherAttachFiles.setVisibility(View.GONE);
                        rlRemarks.setVisibility(View.GONE);
                        rlLpoNumber.setVisibility(View.GONE);
                        rlSignature.setVisibility(View.GONE);
                        btnProceed.setVisibility(View.GONE);
                        btnRemove.setVisibility(View.VISIBLE);
                        rlClose.setVisibility(View.VISIBLE);
                    }
                });

                Toast.makeText(OrderRequestConfirmationActivity.this, getResources().getString(R.string.Image_Saved), Toast.LENGTH_SHORT).show();

            } else if (requestCode == FILE) {
                cvAttachFileImage.setVisibility(View.GONE);
                cvAttachFile.setVisibility(View.VISIBLE);
                if (tvOtherFilePdf.getText().length() > 0) {
                    tvOtherFilePdf.setText("");
                }
                String uriString = data.getData().toString();
                File myFile = new File(uriString);
                if (getFileSize(data.getData()) <= 2.0) {
                    uriPdfFileOthers = data.getData();
                    if (uriString.startsWith("content://")) {
                        Cursor cursor = null;
                        try {
                            cursor = this.getContentResolver().query(uriPdfFileOthers, null, null, null, null);
                            if (cursor != null && cursor.moveToFirst()) {
                                pdfNameOthers = cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME));
                            }
                        } finally {
                            if (cursor != null) {
                                cursor.close();
                            }
                        }
                    } else if (uriString.startsWith("file://")) {
                        pdfNameOthers = myFile.getName();
                    }
                    if (pdfNameOthers.equals("")) {
                        tvOtherFilePdf.setText(uriPdfFileOthers.getLastPathSegment());
                    } else {
                        tvOtherFilePdf.setText(pdfNameOthers);
                    }

                    String destinationFolderName = "/SFA/OrderArInvoice";
                    String destinationPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + destinationFolderName+"/";

                    File destinationFolder = new File(destinationPath);
                    if (!destinationFolder.exists()) {
                        destinationFolder.mkdirs();
                    }

                    String ordNumber;
                    ordNumber = SalesOrderHeaderTableAdapter.getOrderNumber();
                    String destinationFileName = ordNumber+".pdf"; // Replace with your desired file name
                    File destinationFile = new File(destinationFolder, destinationFileName);

                    try {
                        InputStream inputStream = getContentResolver().openInputStream(uriPdfFileOthers);
                        OutputStream outputStream = new FileOutputStream(destinationFile);
                        byte[] buffer = new byte[1024];
                        int length;
                        while ((length = inputStream.read(buffer)) > 0) {
                            outputStream.write(buffer, 0, length);
                        }
                        outputStream.flush();
                        outputStream.close();
                        inputStream.close();

                        // File saved successfully
                        Toast.makeText(this, "File saved successfully", Toast.LENGTH_SHORT).show();

                    } catch (IOException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Failed to save file", Toast.LENGTH_SHORT).show();
                    }

                } else {
                    Toast.makeText(this, "Pick file size less than 2mb", Toast.LENGTH_SHORT).show();
                }


            }
        }

    }
    private double getFileSize(Uri uri) {
        double fileSizeInMB,fileSizeInKB,fileSizeInBytes;
        if (uri.getScheme().equals("file")) {
            File file = new File(uri.toString());
            fileSizeInBytes = file.length();
            fileSizeInKB = fileSizeInBytes / 1024;
            fileSizeInMB = fileSizeInKB / 1024;
            return fileSizeInMB;
        } else if (uri.getScheme().equals("content")) {
            Cursor returnCursor = this.getContentResolver().query(uri, null, null, null, null);
            assert returnCursor != null;
            int sizeIndex = returnCursor.getColumnIndex(OpenableColumns.SIZE);
            returnCursor.moveToFirst();
            fileSizeInBytes = Long.parseLong(returnCursor.getString(sizeIndex));
            fileSizeInKB = fileSizeInBytes / 1024;
            fileSizeInMB = fileSizeInKB / 1024;
            return fileSizeInMB;
        }else{
            return 0;
        }

    }
    public String saveImage(Bitmap myBitmap) {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        myBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] byteArray = stream.toByteArray();
        encoded = Base64.encodeToString(byteArray, Base64.DEFAULT);
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        myBitmap.compress(Bitmap.CompressFormat.JPEG, 90, bytes);
        File wallpaperDirectory = new File(
                Environment.getExternalStorageDirectory() + IMAGE_DIRECTORY);
        // have the object build the directory structure, if needed.
        if (!wallpaperDirectory.exists()) {
            wallpaperDirectory.mkdirs();
        }

        try {
            File f = new File(wallpaperDirectory, Calendar.getInstance()
                    .getTimeInMillis() + ".jpg");
            f.createNewFile();
            FileOutputStream fo = new FileOutputStream(f);
            fo.write(bytes.toByteArray());
            MediaScannerConnection.scanFile(this,
                    new String[]{f.getPath()},
                    new String[]{"image/jpeg"}, null);
            fo.close();

            return f.getAbsolutePath();
        } catch (IOException e1) {
            e1.printStackTrace();
        }
        return "";
    }
    public String saveImage1(Bitmap myBitmap) {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        myBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] byteArray = stream.toByteArray();
        encoded = Base64.encodeToString(byteArray, Base64.DEFAULT);
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        myBitmap.compress(Bitmap.CompressFormat.JPEG, 90, bytes);
        File wallpaperDirectory = new File(
                Environment.getExternalStorageDirectory() + IMAGE_DIRECTORY1);
        // have the object build the directory structure, if needed.
        if (!wallpaperDirectory.exists()) {
            wallpaperDirectory.mkdirs();
        }

        try {
            File f = new File(wallpaperDirectory, Calendar.getInstance()
                    .getTimeInMillis() + ".jpg");
            f.createNewFile();
            FileOutputStream fo = new FileOutputStream(f);
            fo.write(bytes.toByteArray());
            MediaScannerConnection.scanFile(this,
                    new String[]{f.getPath()},
                    new String[]{"image/jpeg"}, null);
            fo.close();

            return f.getAbsolutePath();
        } catch (IOException e1) {
            e1.printStackTrace();
        }
        return "";
    }
    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 101);
    }
    private void zoomImageFromThumb(final View thumbView, Bitmap bmp,String imageIsCalled) {
        // If there's an animation in progress, cancel it
        // immediately and proceed with this one.
        if (currentAnimator != null) {
            currentAnimator.cancel();
        }

        // Load the high-resolution "zoomed-in" image.
        final ImageView expandedImageView = (ImageView) findViewById(
                R.id.expanded_image_place_order);
        expandedImageView.setImageBitmap(bmp);

        // Calculate the starting and ending bounds for the zoomed-in image.
        // This step involves lots of math. Yay, math.
        final Rect startBounds = new Rect();
        final Rect finalBounds = new Rect();
        final Point globalOffset = new Point();

        // The start bounds are the global visible rectangle of the thumbnail,
        // and the final bounds are the global visible rectangle of the container
        // view. Also set the container view's offset as the origin for the
        // bounds, since that's the origin for the positioning animation
        // properties (X, Y).
        thumbView.getGlobalVisibleRect(startBounds);
        findViewById(R.id.rel_order)
                .getGlobalVisibleRect(finalBounds, globalOffset);
        startBounds.offset(-globalOffset.x, -globalOffset.y);
        finalBounds.offset(-globalOffset.x, -globalOffset.y);

        // Adjust the start bounds to be the same aspect ratio as the final
        // bounds using the "center crop" technique. This prevents undesirable
        // stretching during the animation. Also calculate the start scaling
        // factor (the end scaling factor is always 1.0).
        float startScale;
        if ((float) finalBounds.width() / finalBounds.height()
                > (float) startBounds.width() / startBounds.height()) {
            // Extend start bounds horizontally
            startScale = (float) startBounds.height() / finalBounds.height();
            float startWidth = startScale * finalBounds.width();
            float deltaWidth = (startWidth - startBounds.width()) / 2;
            startBounds.left -= deltaWidth;
            startBounds.right += deltaWidth;
        } else {
            // Extend start bounds vertically
            startScale = (float) startBounds.width() / finalBounds.width();
            float startHeight = startScale * finalBounds.height();
            float deltaHeight = (startHeight - startBounds.height()) / 2;
            startBounds.top -= deltaHeight;
            startBounds.bottom += deltaHeight;
        }

        // Hide the thumbnail and show the zoomed-in view. When the animation
        // begins, it will position the zoomed-in view in the place of the
        // thumbnail.
        thumbView.setAlpha(0f);
        expandedImageView.setVisibility(View.VISIBLE);

        // Set the pivot point for SCALE_X and SCALE_Y transformations
        // to the top-left corner of the zoomed-in view (the default
        // is the center of the view).
        expandedImageView.setPivotX(0f);
        expandedImageView.setPivotY(0f);

        // Construct and run the parallel animation of the four translation and
        // scale properties (X, Y, SCALE_X, and SCALE_Y).
        AnimatorSet set = new AnimatorSet();
        set
                .play(ObjectAnimator.ofFloat(expandedImageView, View.X,
                        startBounds.left, finalBounds.left))
                .with(ObjectAnimator.ofFloat(expandedImageView, View.Y,
                        startBounds.top, finalBounds.top))
                .with(ObjectAnimator.ofFloat(expandedImageView, View.SCALE_X,
                        startScale, 1f))
                .with(ObjectAnimator.ofFloat(expandedImageView,
                        View.SCALE_Y, startScale, 1f));
        set.setDuration(shortAnimationDuration);
        set.setInterpolator(new DecelerateInterpolator());
        set.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                currentAnimator = null;
            }

            @Override
            public void onAnimationCancel(Animator animation) {
                currentAnimator = null;
            }
        });
        set.start();
        currentAnimator = set;

        // Upon clicking the zoomed-in image, it should zoom back down
        // to the original bounds and show the thumbnail instead of
        // the expanded image.
        final float startScaleFinal = startScale;
        expandedImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (currentAnimator != null) {
                    currentAnimator.cancel();
                }

                // Animate the four positioning/sizing properties in parallel,
                // back to their original values.
                AnimatorSet set = new AnimatorSet();
                set.play(ObjectAnimator
                        .ofFloat(expandedImageView, View.X, startBounds.left))
                        .with(ObjectAnimator
                                .ofFloat(expandedImageView,
                                        View.Y,startBounds.top))
                        .with(ObjectAnimator
                                .ofFloat(expandedImageView,
                                        View.SCALE_X, startScaleFinal))
                        .with(ObjectAnimator
                                .ofFloat(expandedImageView,
                                        View.SCALE_Y, startScaleFinal));
                set.setDuration(shortAnimationDuration);
                set.setInterpolator(new DecelerateInterpolator());
                set.addListener(new AnimatorListenerAdapter() {
                    @Override
                    public void onAnimationEnd(Animator animation) {
                        thumbView.setAlpha(1f);
                        expandedImageView.setVisibility(View.GONE);
//                        scrollView.setVisibility(View.VISIBLE);
                        rlDate.setVisibility(View.VISIBLE);
                        albView.setVisibility(View.VISIBLE);
                        rlPoAttachment.setVisibility(View.VISIBLE);
                        rlOtherAttachFiles.setVisibility(View.VISIBLE);
                        rlRemarks.setVisibility(View.VISIBLE);
                        rlLpoNumber.setVisibility(View.VISIBLE);
                        rlSignature.setVisibility(View.VISIBLE);
                        btnProceed.setVisibility(View.VISIBLE);
                        btnRemove.setVisibility(View.INVISIBLE);
                        rlClose.setVisibility(View.INVISIBLE);
                            isImageSet = false;
                        currentAnimator = null;
                    }

                    @Override
                    public void onAnimationCancel(Animator animation) {
                        thumbView.setAlpha(1f);
                        expandedImageView.setVisibility(View.GONE);
//                        scrollView.setVisibility(View.VISIBLE);
                        rlDate.setVisibility(View.VISIBLE);
                        albView.setVisibility(View.VISIBLE);
                        rlPoAttachment.setVisibility(View.VISIBLE);
                        rlOtherAttachFiles.setVisibility(View.VISIBLE);
                        rlRemarks.setVisibility(View.VISIBLE);
                        rlLpoNumber.setVisibility(View.VISIBLE);
                        rlSignature.setVisibility(View.VISIBLE);
                        btnProceed.setVisibility(View.VISIBLE);
                        rlClose.setVisibility(View.INVISIBLE);
                        isImageSet = false;
                        currentAnimator = null;
                    }
                });
                set.start();
                currentAnimator = set;
            }
        });

        btnRemove.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (currentAnimator != null) {
                    currentAnimator.cancel();
                }
                if(imageIsCalled.equals("po")) {
                    cvLpoAttachment.setVisibility(View.GONE);
                    cvAttachPO.setVisibility(View.VISIBLE);
                    // Animate the four positioning/sizing properties in parallel,
                    // back to their original values.
                    AnimatorSet set = new AnimatorSet();
                    set.play(ObjectAnimator
                            .ofFloat(expandedImageView, View.X, startBounds.left))
                            .with(ObjectAnimator
                                    .ofFloat(expandedImageView,
                                            View.Y, startBounds.top))
                            .with(ObjectAnimator
                                    .ofFloat(expandedImageView,
                                            View.SCALE_X, startScaleFinal))
                            .with(ObjectAnimator
                                    .ofFloat(expandedImageView,
                                            View.SCALE_Y, startScaleFinal));
                    set.setDuration(shortAnimationDuration);
                    set.setInterpolator(new DecelerateInterpolator());
                    set.addListener(new AnimatorListenerAdapter() {
                        @Override
                        public void onAnimationEnd(Animator animation) {
                            thumbView.setAlpha(1f);
                            expandedImageView.setVisibility(View.GONE);
                            rlDate.setVisibility(View.VISIBLE);
                            albView.setVisibility(View.VISIBLE);
                            rlPoAttachment.setVisibility(View.VISIBLE);
                            rlOtherAttachFiles.setVisibility(View.VISIBLE);
                            rlRemarks.setVisibility(View.VISIBLE);
                            rlLpoNumber.setVisibility(View.VISIBLE);
                            rlSignature.setVisibility(View.VISIBLE);
                            btnProceed.setVisibility(View.VISIBLE);
                            btnRemove.setVisibility(View.INVISIBLE);
                            rlClose.setVisibility(View.INVISIBLE);
                            tvLpoPdf.setText(getResources().getString(R.string.select_file));
                            pdfName = "";

                                isImageSet = false;
                                ivLpoAttachment.setImageResource(R.drawable.ic_attach_image);
                                ivLpoAttachment.setOnClickListener(v1 -> {
                                    showPictureDialog();
                                });
                            currentAnimator = null;
                        }

                        @Override
                        public void onAnimationCancel(Animator animation) {
                            thumbView.setAlpha(1f);
                            expandedImageView.setVisibility(View.GONE);
//                        scrollView.setVisibility(View.VISIBLE);
                            rlDate.setVisibility(View.VISIBLE);
                            albView.setVisibility(View.VISIBLE);
                            rlPoAttachment.setVisibility(View.VISIBLE);
                            rlOtherAttachFiles.setVisibility(View.VISIBLE);
                            rlRemarks.setVisibility(View.VISIBLE);
                            rlLpoNumber.setVisibility(View.VISIBLE);
                            rlSignature.setVisibility(View.VISIBLE);
                            btnProceed.setVisibility(View.VISIBLE);
                            rlClose.setVisibility(View.INVISIBLE);
                            tvLpoPdf.setText(getResources().getString(R.string.select_file));
                            pdfName = "";
                                isImageSet = false;
                                ivLpoAttachment.setImageResource(R.drawable.ic_attach_image);
                                ivLpoAttachment.setOnClickListener(v1 -> {
                                    showPictureDialog();
                                });
                            currentAnimator = null;
                        }
                    });
                    set.start();
                    currentAnimator = set;
                }else if(imageIsCalled.equals("others")){
                    cvAttachFileImage.setVisibility(View.GONE);
                    cvAttachFile.setVisibility(View.VISIBLE);
                    // Animate the four positioning/sizing properties in parallel,
                    // back to their original values.
                    AnimatorSet set = new AnimatorSet();
                    set.play(ObjectAnimator
                            .ofFloat(expandedImageView, View.X, startBounds.left))
                            .with(ObjectAnimator
                                    .ofFloat(expandedImageView,
                                            View.Y, startBounds.top))
                            .with(ObjectAnimator
                                    .ofFloat(expandedImageView,
                                            View.SCALE_X, startScaleFinal))
                            .with(ObjectAnimator
                                    .ofFloat(expandedImageView,
                                            View.SCALE_Y, startScaleFinal));
                    set.setDuration(shortAnimationDuration);
                    set.setInterpolator(new DecelerateInterpolator());
                    set.addListener(new AnimatorListenerAdapter() {
                        @Override
                        public void onAnimationEnd(Animator animation) {
                            thumbView.setAlpha(1f);
                            expandedImageView.setVisibility(View.GONE);
                            rlDate.setVisibility(View.VISIBLE);
                            albView.setVisibility(View.VISIBLE);
                            rlPoAttachment.setVisibility(View.VISIBLE);
                            rlOtherAttachFiles.setVisibility(View.VISIBLE);
                            rlRemarks.setVisibility(View.VISIBLE);
                            rlLpoNumber.setVisibility(View.VISIBLE);
                            rlSignature.setVisibility(View.VISIBLE);
                            btnProceed.setVisibility(View.VISIBLE);
                            btnRemove.setVisibility(View.INVISIBLE);
                            rlClose.setVisibility(View.INVISIBLE);
                            tvOtherFilePdf.setText(getResources().getString(R.string.select_file));
                            pdfNameOthers = "";
                            isImageSet = false;
                                ivAttachFileImage.setImageResource(R.drawable.ic_attach_image);
                                ivAttachFileImage.setOnClickListener(v1 -> {
                                    showPictureDialog();
                                });

                            currentAnimator = null;
                        }

                        @Override
                        public void onAnimationCancel(Animator animation) {
                            thumbView.setAlpha(1f);
                            expandedImageView.setVisibility(View.GONE);
//                        scrollView.setVisibility(View.VISIBLE);
                            rlDate.setVisibility(View.VISIBLE);
                            albView.setVisibility(View.VISIBLE);
                            rlPoAttachment.setVisibility(View.VISIBLE);
                            rlOtherAttachFiles.setVisibility(View.VISIBLE);
                            rlRemarks.setVisibility(View.VISIBLE);
                            rlLpoNumber.setVisibility(View.VISIBLE);
                            rlSignature.setVisibility(View.VISIBLE);
                            btnProceed.setVisibility(View.VISIBLE);
                            rlClose.setVisibility(View.INVISIBLE);
                            tvOtherFilePdf.setText(getResources().getString(R.string.select_file));
                            pdfNameOthers = "";
                            isImageSet = false;
                                ivAttachFileImage.setImageResource(R.drawable.ic_attach_image);
                                ivAttachFileImage.setOnClickListener(v1 -> {
                                    showPictureDialog();
                                });
                            currentAnimator = null;
                        }
                    });
                    set.start();
                    currentAnimator = set;
                }
            }
        });
        rlClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (currentAnimator != null) {
                    currentAnimator.cancel();
                }

                if(imageIsCalled.equals("po")) {

                    // Animate the four positioning/sizing properties in parallel,
                    // back to their original values.
                    AnimatorSet set = new AnimatorSet();
                    set.play(ObjectAnimator
                            .ofFloat(expandedImageView, View.X, startBounds.left))
                            .with(ObjectAnimator
                                    .ofFloat(expandedImageView,
                                            View.Y, startBounds.top))
                            .with(ObjectAnimator
                                    .ofFloat(expandedImageView,
                                            View.SCALE_X, startScaleFinal))
                            .with(ObjectAnimator
                                    .ofFloat(expandedImageView,
                                            View.SCALE_Y, startScaleFinal));
                    set.setDuration(shortAnimationDuration);
                    set.setInterpolator(new DecelerateInterpolator());
                    set.addListener(new AnimatorListenerAdapter() {
                        @Override
                        public void onAnimationEnd(Animator animation) {
                            thumbView.setAlpha(1f);
                            expandedImageView.setVisibility(View.GONE);
                                isImageSet = false;
                                ivLpoAttachment.setImageResource(R.drawable.ic_attach_image);
                                ivLpoAttachment.setOnClickListener(v1 -> {
                                    showPictureDialog();
                                });
//                        scrollView.setVisibility(View.VISIBLE);
                            rlDate.setVisibility(View.VISIBLE);
                            albView.setVisibility(View.VISIBLE);
                            rlPoAttachment.setVisibility(View.VISIBLE);
                            rlOtherAttachFiles.setVisibility(View.VISIBLE);
                            rlRemarks.setVisibility(View.VISIBLE);
                            rlLpoNumber.setVisibility(View.VISIBLE);
                            rlSignature.setVisibility(View.VISIBLE);
                            btnProceed.setVisibility(View.VISIBLE);
                            btnRemove.setVisibility(View.INVISIBLE);
                            rlClose.setVisibility(View.INVISIBLE);

                            currentAnimator = null;
                        }

                        @Override
                        public void onAnimationCancel(Animator animation) {
                            thumbView.setAlpha(1f);
                            expandedImageView.setVisibility(View.GONE);
//                        scrollView.setVisibility(View.VISIBLE);
                            rlDate.setVisibility(View.VISIBLE);
                            albView.setVisibility(View.VISIBLE);
                            rlPoAttachment.setVisibility(View.VISIBLE);
                            rlOtherAttachFiles.setVisibility(View.VISIBLE);
                            rlRemarks.setVisibility(View.VISIBLE);
                            rlLpoNumber.setVisibility(View.VISIBLE);
                            rlSignature.setVisibility(View.VISIBLE);
                            btnProceed.setVisibility(View.VISIBLE);
                            rlClose.setVisibility(View.INVISIBLE);
                                isImageSet = false;
                                ivLpoAttachment.setImageResource(R.drawable.ic_attach_image);
                                ivLpoAttachment.setOnClickListener(v1 -> {
                                    showPictureDialog();
                                });
                            currentAnimator = null;
                        }
                    });
                    set.start();
                    currentAnimator = set;
                }else if(imageIsCalled.equals("others")){
                    // Animate the four positioning/sizing properties in parallel,
                    // back to their original values.
                    AnimatorSet set = new AnimatorSet();
                    set.play(ObjectAnimator
                            .ofFloat(expandedImageView, View.X, startBounds.left))
                            .with(ObjectAnimator
                                    .ofFloat(expandedImageView,
                                            View.Y, startBounds.top))
                            .with(ObjectAnimator
                                    .ofFloat(expandedImageView,
                                            View.SCALE_X, startScaleFinal))
                            .with(ObjectAnimator
                                    .ofFloat(expandedImageView,
                                            View.SCALE_Y, startScaleFinal));
                    set.setDuration(shortAnimationDuration);
                    set.setInterpolator(new DecelerateInterpolator());
                    set.addListener(new AnimatorListenerAdapter() {
                        @Override
                        public void onAnimationEnd(Animator animation) {
                            thumbView.setAlpha(1f);
                            expandedImageView.setVisibility(View.GONE);

                            isImageSet = false;
                                ivAttachFileImage.setImageResource(R.drawable.ic_attach_image);
                                ivAttachFileImage.setOnClickListener(v1 -> {
                                    showPictureDialog();
                                });
//                        scrollView.setVisibility(View.VISIBLE);
                            rlDate.setVisibility(View.VISIBLE);
                            albView.setVisibility(View.VISIBLE);
                            rlPoAttachment.setVisibility(View.VISIBLE);
                            rlOtherAttachFiles.setVisibility(View.VISIBLE);
                            rlRemarks.setVisibility(View.VISIBLE);
                            rlLpoNumber.setVisibility(View.VISIBLE);
                            rlSignature.setVisibility(View.VISIBLE);
                            btnProceed.setVisibility(View.VISIBLE);
                            btnRemove.setVisibility(View.INVISIBLE);
                            rlClose.setVisibility(View.INVISIBLE);

                            currentAnimator = null;
                        }

                        @Override
                        public void onAnimationCancel(Animator animation) {
                            thumbView.setAlpha(1f);
                            expandedImageView.setVisibility(View.GONE);
//                        scrollView.setVisibility(View.VISIBLE);
                            rlDate.setVisibility(View.VISIBLE);
                            albView.setVisibility(View.VISIBLE);
                            rlPoAttachment.setVisibility(View.VISIBLE);
                            rlOtherAttachFiles.setVisibility(View.VISIBLE);
                            rlRemarks.setVisibility(View.VISIBLE);
                            rlLpoNumber.setVisibility(View.VISIBLE);
                            rlSignature.setVisibility(View.VISIBLE);
                            btnProceed.setVisibility(View.VISIBLE);
                            rlClose.setVisibility(View.INVISIBLE);
                            isImageSet = false;
                                ivAttachFileImage.setImageResource(R.drawable.ic_attach_image);
                                ivAttachFileImage.setOnClickListener(v1 -> {
                                    showPictureDialog();
                                });
                            currentAnimator = null;
                        }
                    });
                    set.start();
                    currentAnimator = set;
                }
            }
        });
    }

    private RequestBody createPartFromString(String desc) {
        return RequestBody.create(MultipartBody.FORM, desc);
    }
    private MultipartBody.Part createFilePart(String partName, Uri fileUri) {
//        String fileName = "";
//
//        fileName = pdfName;
//        fileName = fileName.replaceAll("[^a-zA-Z0-9\\s.-]", "");
//
//        fileName = fileName.replaceAll(" ", "");
//        InputStream iStream = null;
        if(pdfName.equals("")){
            try {
                Bitmap bitmap = ((BitmapDrawable) ivLpoAttachment.getDrawable()).getBitmap();
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                byte[] imageInByte = baos.toByteArray();
                SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmm",Locale.US);
                Calendar toCalendar = Calendar.getInstance();
                String date = dateFormat.format(toCalendar.getTime());
                RequestBody body = RequestBody.create(imageInByte);
                return MultipartBody.Part.createFormData(partName, date+".jpg", body);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        else {
            try {
                String fileName = "";

                fileName = pdfName;
                fileName = fileName.replaceAll("[^a-zA-Z0-9\\s.-]", "");

                fileName = fileName.replaceAll(" ", "");
                InputStream iStream = null;
                iStream = getContentResolver().openInputStream(fileUri);
                final byte[] inputData = getBytes(iStream);
                RequestBody requestFile = RequestBody.create(MediaType.parse(getContentResolver().getType(fileUri)), inputData);
                return MultipartBody.Part.createFormData(partName, fileName, requestFile);

            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public byte[] getBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteBuffer = new ByteArrayOutputStream();
        int bufferSize = 1024;
        byte[] buffer = new byte[bufferSize];

        int len = 0;
        while ((len = inputStream.read(buffer)) != -1) {
            byteBuffer.write(buffer, 0, len);
        }
        return byteBuffer.toByteArray();
    }
    private void saveDataToArCollectionHeaderTable() {
        android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(this).getWritableDatabase();
        dbOuter.beginTransaction();
        try {
            CollectionHeaderDataModel data = new CollectionHeaderDataModel();


        if(pdfName.equals("")){
            if (ivLpoAttachment.getDrawable() ==null) {
                data.setAttachImagePo("");
            }else {
                Bitmap bitmap = ((BitmapDrawable) ivLpoAttachment.getDrawable()).getBitmap();
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                byte[] imageInByte = baos.toByteArray();
                String encodedReceipt = Base64.encodeToString(imageInByte, Base64.DEFAULT);
                data.setAttachImagePo(encodedReceipt);
            }
        }else {
            data.setAttachImagePo("");
        }
//        else {
//            String fileName = "";
//
//            fileName = pdfName;
//            fileName = fileName.replaceAll("[^a-zA-Z0-9\\s.-]", "");
//
//            fileName = fileName.replaceAll(" ", "");
//            InputStream iStream = null;
//            try {
//                iStream = getContentResolver().openInputStream(uriPdfFile);
//                final byte[] inputData = getBytes(iStream);
//                String encodedReceipt = Base64.encodeToString(inputData, Base64.DEFAULT);
//                data.setAttachImagePo(encodedReceipt);
////                RequestBody requestFile = RequestBody.create(MediaType.parse(getContentResolver().getType(fileUri)), inputData);
////                return MultipartBody.Part.createFormData(partName, fileName, requestFile);
//
//            } catch (FileNotFoundException e) {
//                e.printStackTrace();
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//        }
        if(pdfNameOthers.equals("")){
            if (ivAttachFileImage.getDrawable() ==null) {
                data.setOtherAttachImage("");
                data.setAttachType("");
            }else {
                Bitmap bitmap1 = ((BitmapDrawable) ivAttachFileImage.getDrawable()).getBitmap();
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                bitmap1.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                byte[] imageInByte1 = baos.toByteArray();
                String encodedReceipt1 = Base64.encodeToString(imageInByte1, Base64.DEFAULT);
                data.setOtherAttachImage(encodedReceipt1);
                data.setAttachType("order");
            }

        }
        else {
            data.setOtherAttachImage("");
            data.setAttachType("order");
//            String fileName = "";
//
//            fileName = pdfNameOthers;
//            fileName = fileName.replaceAll("[^a-zA-Z0-9\\s.-]", "");
//
//            fileName = fileName.replaceAll(" ", "");
//            InputStream iStream = null;
//            try {
//                iStream = getContentResolver().openInputStream(uriPdfFileOthers);
//                final byte[] inputData = getBytes(iStream);
//                String encodedReceipt = Base64.encodeToString(inputData, Base64.DEFAULT);
//                data.setOtherAttachImage(encodedReceipt);
//
//            } catch (FileNotFoundException e) {
//                e.printStackTrace();
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
        }


        String ordNumber;
        ordNumber = SalesOrderHeaderTableAdapter.getOrderNumberDb(dbOuter);
        if(!(pdfNameOthers.equals("")) || (ivAttachFileImage.getDrawable() !=null)) {
            OrderARInvoiceImageAndPdfTableAdapter.insertNewCollectionHeaderDb(dbOuter, data, ordNumber);
        }

        if(!(pdfName.equals("")) || (ivLpoAttachment.getDrawable() !=null)) {
            long pKey = OrderRequestImageAndPdfTableAdapter.insertNewCollectionHeaderDb(dbOuter, data,ordNumber,transaction_id);
        }
        
        dbOuter.setTransactionSuccessful();
        } catch (Exception e) {
            e.printStackTrace();
            android.util.Log.e("saveDataToAr", "Transaction exception: " + e.getLocalizedMessage());
        } finally {
            if (dbOuter.inTransaction()) {
                dbOuter.endTransaction();
            }
        }
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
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

        if (String.valueOf(tag).equals("proceed")) {
          //  saveDataToArCollectionHeaderTable();
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            if (signaturePad.isEmpty()) {
                saveToDb(etComments.getText().toString(),etLpoNumber.getText().toString(),isPage,tvSelectDate.getText().toString(),pKey,null);
            } else {
                saveToDb(etComments.getText().toString(),etLpoNumber.getText().toString(),isPage,tvSelectDate.getText().toString(),pKey,signaturePad.getSignatureBitmap());
            }

//            if(cusData.getIs_order_promo().toString().equals("Y")) {
//                Intent intent = new Intent("order");
//               // Intent intent = new Intent("order");
//                intent.putExtra("Comment", etComments.getText().toString());
//                intent.putExtra("isPage", isPage);
//                intent.putExtra("pKey", pKey);
//                intent.putExtra("date", tvSelectDate.getText().toString());
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("header_id", header_id);
//                intent.putExtra("customer_id", customer_id);
//                if (signaturePad.isEmpty()) {
//                    byte[] byteArray = null;
//                    intent.putExtra("signature", byteArray);
//                } else {
//                    Bitmap signatureBitmap = signaturePad.getSignatureBitmap();
//                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
//                    signatureBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
//                    byte[] byteArray = byteArrayOutputStream.toByteArray();
//                    intent.putExtra("signature", byteArray);
//                }
////        setResult(RESULT_OK, intent);
//                sendBroadcast(intent);
//                finish();
//                saveToDb(etComments.getText().toString(),isPage,tvSelectDate.getText().toString(),pKey,signaturePad.getSignatureBitmap());
//            }
//            else {
//                saveToDb(etComments.getText().toString(),isPage,tvSelectDate.getText().toString(),pKey,signaturePad.getSignatureBitmap());
//            }
        } else if (String.valueOf(tag).equals("success")) {
//            Intent intentNew = new Intent();
//            intentNew.putExtra("isPage", isPage);
//            setResult(RESULT_OK, intentNew);
//            Intent intent = new Intent(OrderRequestConfirmationActivity.this, CollectionActivity.class);
//            intent.putExtra("customer_id", customer_id);
//            intent.putExtra("transaction_id", transaction_id);
//            intent.putExtra("payment_type", paymentType);
//            startActivity(intent);
//            finish();
            Intent intentNew = new Intent();
            intentNew.putExtra("isPage", isPage);
            setResult(RESULT_OK, intentNew);
            finish();
        }
       else if (String.valueOf(tag).equals("share")) {
            if(LoginSharedPref.getEnablePrinterInvMode().equals("pdf")) {
                String[] sup = (String[]) supplementaryValues;
                Intent intent = new Intent(OrderRequestConfirmationActivity.this, PdfCreatorActivity.class);
                intent.putExtra("pkey", sup[0]);
                intent.putExtra("custid", sup[1]);
                intent.putExtra("pageFlag", "orderRequest");
                startActivity(intent);
                Toast.makeText(this, getResources().getString(R.string.Order_Request_added_successfully), Toast.LENGTH_SHORT).show();
                Intent intentNew = new Intent();
                intentNew.putExtra("isPage", isPage);
                setResult(RESULT_OK, intentNew);
                finish();
            }
            else{
                printerlist.clear();
                printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
                if (printerlist.size() == 1) {
                    Intent intentNew = new Intent();
                    intentNew.putExtra("isPage", isPage);
                    setResult(RESULT_OK, intentNew);
                    finish();
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
                            getResources().getString(R.string.ok), "", "norpprinter");
                }
            }
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("share")) {
            //Toast.makeText(this, getResources().getString(R.string.Order_Request_added_successfully), Toast.LENGTH_SHORT).show();
            Intent intent = new Intent();
            intent.putExtra("isPage", isPage);
            setResult(RESULT_OK, intent);
            finish();
        }
    }
    private void saveToDb(String Comment,String lpoNumber, String isPage, String date,String pkey,Bitmap img){
        int pKey = 0;
        android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(this).getWritableDatabase();
        dbOuter.beginTransaction();
        try {
           //Ar insertion
            CollectionHeaderDataModel data = new CollectionHeaderDataModel();
            if(pdfName.equals("")){
                if (ivLpoAttachment.getDrawable() ==null) {
                    data.setAttachImagePo("");
                }else {
                    Bitmap bitmap = ((BitmapDrawable) ivLpoAttachment.getDrawable()).getBitmap();
                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                    byte[] imageInByte = baos.toByteArray();
                    String encodedReceipt = Base64.encodeToString(imageInByte, Base64.DEFAULT);
                    data.setAttachImagePo(encodedReceipt);
                }
            }else {
                data.setAttachImagePo("");
            }
            if(pdfNameOthers.equals("")){
                if (ivAttachFileImage.getDrawable() ==null) {
                    data.setOtherAttachImage("");
                    data.setAttachType("");
                }else {
                    Bitmap bitmap1 = ((BitmapDrawable) ivAttachFileImage.getDrawable()).getBitmap();
                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                    bitmap1.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                    byte[] imageInByte1 = baos.toByteArray();
                    String encodedReceipt1 = Base64.encodeToString(imageInByte1, Base64.DEFAULT);
                    data.setOtherAttachImage(encodedReceipt1);
                    data.setAttachType("order");
                }

            }
            else {
                data.setOtherAttachImage("");
                data.setAttachType("order");

                String ordNumber;
                ordNumber = SalesOrderHeaderTableAdapter.getOrderNumberDb(dbOuter);
                if (!(pdfNameOthers.equals("")) || (ivAttachFileImage.getDrawable() != null)) {
                    OrderARInvoiceImageAndPdfTableAdapter.insertNewCollectionHeaderDb(dbOuter, data, ordNumber);
                }

                if (!(pdfName.equals("")) || (ivLpoAttachment.getDrawable() != null)) {
                    long pKeyAr = OrderRequestImageAndPdfTableAdapter.insertNewCollectionHeaderDb(dbOuter, data, ordNumber, transaction_id);
                }
            }
            //ar insertion
        SalesOrderHeaderTableAdapter.updateDeliveryDateDb(dbOuter,Long.parseLong(header_id), date);
        SalesOrderHeaderTableAdapter.updateRemarksDb(dbOuter,Long.parseLong(header_id), Comment);
        SalesOrderHeaderTableAdapter.updateLpoDb(dbOuter,Long.parseLong(header_id), lpoNumber);
        item_header_list = SalesOrderHeaderTableAdapter.getAllSalesOrderHeaderDataDb(dbOuter, header_id);
       // String CollectionNumber= SalesOrderHeaderTableAdapter.getOrderNumberForQualification(header_id);
        CustomerDataModel cusData;
        cusData = CustomerTableAdapter.getSingleCustomerTypeDb(dbOuter, customer_id);
       // String CustomerpaymentType=cusData.getRcs_CusType();
        String TotalOrderAmount="";
        String paytype="";
        String Orderupdatestatus="N";
        String draftcollectionnumber ="";
        String draftamt ="0.00";
        String ordertype ="";
        if(isPage.equals("draft")) {
            draftcollectionnumber = NewCollectionHeaderTableAdapter.getCollectionNumberDb(dbOuter, Integer.parseInt(pkey));
            //draftamt = NewCollectionHeaderTableAdapter.getCollectionQuotationamtDb(dbOuter, Integer.parseInt(pkey));

        }
        String orderdeliveryheaderid="";
        CollectionHeaderDataModel chmodel = new CollectionHeaderDataModel();
        for (int i = 0; i < item_header_list.size(); i++) {
            chmodel.setTransaction_id(item_header_list.get(i).getTransaction_id());
            if(isPage.equals("draft")) {
                chmodel.setClr_collection_number(draftcollectionnumber);
                if(NewCollectionHeaderTableAdapter.DataexistDb(dbOuter, Integer.parseInt(pkey)))
                {
                    Orderupdatestatus="Y";
                }
                NewCollectionHeaderTableAdapter.deleteCollection(dbOuter, Integer.parseInt(pkey));

            }
            else
            {
                chmodel.setClr_collection_number(item_header_list.get(i).getClr_collection_number());
            }
            //chmodel.setClr_collection_number(item_header_list.get(i).getClr_collection_number());
            orderdeliveryheaderid=item_header_list.get(i).getClr_collection_number();
            chmodel.setCus_id(item_header_list.get(i).getCus_id());
            chmodel.setOty_id(item_header_list.get(i).getOty_id());
            chmodel.setOrd_room_no(item_header_list.get(i).getOrd_room_no());
            chmodel.setOrd_coll_remarks(item_header_list.get(i).getOrd_coll_remarks());
            chmodel.setClr_id(item_header_list.get(i).getClr_id());
            chmodel.setRot_ID(item_header_list.get(i).getRot_ID());
            chmodel.setExpectedDate(item_header_list.get(i).getExpectedDate());
            chmodel.setUser_id(item_header_list.get(i).getUser_id());
            chmodel.setVoidFlag(item_header_list.get(i).getVoidFlag());
            chmodel.setMode(item_header_list.get(i).getMode());
            chmodel.setGeoCode(item_header_list.get(i).getGeoCode());
            chmodel.setGeoName(item_header_list.get(i).getGeoName());
            chmodel.setLpoNumber(item_header_list.get(i).getLpoNumber());
//            chmodel.setVat(item_header_list.get(i).getVat());
            chmodel.setVat(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(item_header_list.get(i).getVat())));
//            chmodel.setSubTotal(item_header_list.get(i).getSubTotal());
            chmodel.setSubTotal(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(item_header_list.get(i).getSubTotal())));
//            chmodel.setTotalAmount(item_header_list.get(i).getTotalAmount());
            chmodel.setTotalAmount(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(item_header_list.get(i).getTotalAmount())));
            TotalOrderAmount=item_header_list.get(i).getTotalAmount();
            chmodel.setHeaderID("");
            if(isPage.equals("freeSample")){
                chmodel.setVat("0");
                chmodel.setSubTotal("0");
                chmodel.setTotalAmount("0");
                TotalOrderAmount="0";
                chmodel.setHeaderID(approval_header_id);

            }
            chmodel.setPayment_type(item_header_list.get(i).getPayment_type());
            paytype=item_header_list.get(i).getPayment_type();
            chmodel.setCreate_date_time(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            chmodel.setCollection_date(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            chmodel.setCollection_time(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_2));
            chmodel.setUpdate_status("N");
            chmodel.setCreate_date(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            chmodel.setCreated_by(LoginSharedPref.getUsrId());
            chmodel.setStatus("Y");
            chmodel.setKey(item_header_list.get(i).getKey());
            chmodel.setPass(item_header_list.get(i).getPass());
            chmodel.setOverridetype(item_header_list.get(i).getOverridetype());
            chmodel.setCreditlimitkey(item_header_list.get(i).getCreditlimitkey());
            chmodel.setCreditlimitpass(item_header_list.get(i).getCreditlimitpass());
            chmodel.setCreditlimitpass(item_header_list.get(i).getCreditlimitpass());
            chmodel.setType(item_header_list.get(i).getType());
            chmodel.setOrder_update_status(Orderupdatestatus);
            chmodel.setMustSellId(LoginSharedPref.getMustSellId());
            chmodel.setOoa_id(item_header_list.get(i).getOoa_id());
            chmodel.setMsa_id(item_header_list.get(i).getMsa_id());
            chmodel.setPch_ID(item_header_list.get(i).getPch_ID());
            ordertype=item_header_list.get(i).getType();
            if (img != null) {
                // Bitmap img is not null, perform operations here
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                byte[] byteArray2 = stream.toByteArray();
                img = null;
                if(byteArray2.length > 0) {
                    String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                    chmodel.setSignature(encoded2);
                }else{
                    chmodel.setSignature("");
                }


            } else {
                chmodel.setSignature("");
            }


        }
        pKey = NewCollectionHeaderTableAdapter.insertNewCollectionHeader(dbOuter, chmodel);
        if(cusData.getEnable_instant_delivery().equals("Y") && LoginSharedPref.getRouteType().equals("OD")) {

            RecentOrderDeliveryHeaderTableAdapter.insertNewCollectionHeaderDb(dbOuter, chmodel);
        }
        if(isPage.equals("draft")) {

        }
        else {

            RouteTableAdapter.UpdateOrdSequenceDb(dbOuter);
        }
        if (pKey > 0) {
            NewCollectionHeaderTableAdapter.RemoveDb(dbOuter, pkey);
            ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
            //long headerkey = SalesOrderHeaderTableAdapter.GetSalesHeaderIDDb(dbOuter, header_id);
            item_list.clear();
            item_list = SalesOrderDetailTableAdapter.getSalesOrderDetailsDb(dbOuter, String.valueOf(header_id));
            for (int i = 0; i < item_list.size(); i++) {
                //     SalesDetailDataModel model = new SalesDetailDataModel ();
                CollectionReqDetailsDataModel list = new CollectionReqDetailsDataModel();
                list.setCld_clr_id(String.valueOf(pKey));
                list.setCld_itm_id(item_list.get(i).getCld_itm_id());
                list.setCasePrice(item_list.get(i).getH_uom_price());
//                if(isPage.equals("freeSample")){
//                    list.setType("FG");}else{list.setType("OR");}
                list.setType(item_list.get(i).getType());
                list.setPiecePrice(item_list.get(i).getL_uom_price());
                list.setCaseQty(item_list.get(i).getH_uom_qty());
                list.setPieceQty(item_list.get(i).getL_uom_qty());
                list.setLineTotal(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(item_list.get(i).getLineTotal())));
//                list.setLineTotal(item_list.get(i).getLineTotal());
                list.setOdd_TotalQty(item_list.get(i).getOdd_TotalQty());
                list.setVatPercent(item_list.get(i).getVatPercent());
                list.setDiscount(item_list.get(i).getDiscount());
                Double tot = Double.parseDouble(item_list.get(i).getLineTotal());
                Double discamt =0.00;
                discamt = item_list.get(i).getDiscount();
                tot=tot-discamt;
                Double vatper = Double.parseDouble(item_list.get(i).getVatPercent());
                Double vat = tot * vatper / 100;
                list.setVat_amt(Double.parseDouble(String.format(Locale.US, "%.2f", vat)));
                list.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                list.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPriceDb(dbOuter, item_list.get(i).getCld_itm_id(), item_list.get(i).getH_uom_id()));
                list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPriceDb(dbOuter, item_list.get(i).getCld_itm_id(), item_list.get(i).getL_uom_id()));
                list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNewDb(dbOuter, item_list.get(i).getCld_itm_id(),item_list.get(i).getH_uom_id(), customer_id, paymentType));
                list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNewDb(dbOuter, item_list.get(i).getCld_itm_id(),item_list.get(i).getL_uom_id(), customer_id, paymentType));
                list.setHigherUpc(item_list.get(i).getH_uom_upc());
                list.setLowerUpc(item_list.get(i).getL_uom_upc());
                list.setHigherSpclPriceId(item_list.get(i).getHigherSpclPriceId());
                list.setLowerSpclPriceId(item_list.get(i).getLowerSpclPriceId());
                model.add(list);
            }



            //AssignmentQtyTableAdapter.GetCaseQty(pomotionList.get(i).getPrmId(),pomotionList.get(i).getPromoAssignID(),ItmCode);
//            AssgnQtyArray.clear();
//            AssgnQtyArray = AssignmentQtyTableAdapter.getPromotionItemsQty();
//            for (int i = 0; i < AssgnQtyArray.size(); i++) {
//                CollectionReqDetailsDataModel list = new CollectionReqDetailsDataModel();
//                list.setCld_clr_id(String.valueOf(pKey));
//                list.setCld_itm_id(AssgnQtyArray.get(i).getItm_ID());
//                list.setCasePrice("0");
//                list.setType("FG");
//                list.setPiecePrice("0");
//
//                list.setLineTotal("0");
//                list.setOdd_TotalQty(AssgnQtyArray.get(i).getTotQty());
//                list.setVatPercent("0");
//                list.setDiscount(0.0);
//
//                list.setCaseQty(String.valueOf(AssgnQtyArray.get(i).getCsQty()));
//                list.setPieceQty(String.valueOf(AssgnQtyArray.get(i).getPcQty()));
//                list.setHigherUpc(String.valueOf(AssgnQtyArray.get(i).getHuomupc()));
//                list.setLowerUpc(String.valueOf(AssgnQtyArray.get(i).getLuomupc()));
//                list.setSelectedHigherUom(String.valueOf(AssgnQtyArray.get(i).getHuomid()));
//                list.setSelectedLowerUom(String.valueOf(AssgnQtyArray.get(i).getLuomid()));
//                list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(i).getItm_ID(), AssgnQtyArray.get(i).getHuomid()));
//                list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(i).getItm_ID(), AssgnQtyArray.get(i).getLuomid()));
//                list.setSellingCasePrice("0");
//                list.setSellingPiecePrice("0");
//                //list.setUpc(String.valueOf(upc));
//                model.add(list);
//            }

            /////////////////////////////
            //QualificationDetails start
            ArrayList<QualificationQtyDataModel> Qualmodel = new ArrayList<>();
            Qual_list.clear();
            Qual_list = QualificationQtyTableAdapter.getAllQualDetailsDb(dbOuter);
            for (int i = 0; i < Qual_list.size(); i++) {
                QualificationQtyDataModel Quallist = new QualificationQtyDataModel();
                Quallist.setCld_clr_id(String.valueOf(pKey));
                Quallist.setPrm_ID(Qual_list.get(i).getPrm_ID());
                Quallist.setItm_ID(Qual_list.get(i).getItm_ID());
                Quallist.setTotQty(Qual_list.get(i).getTotQty());
                Quallist.setCsQty(Qual_list.get(i).getCsQty());
                Quallist.setPcQty(Qual_list.get(i).getPcQty());
                Quallist.setSelectedHigherUom(Qual_list.get(i).getSelectedHigherUom());
                Quallist.setSelectedLowerUom(Qual_list.get(i).getSelectedLowerUom());
                Quallist.setCollection_ID(String.valueOf(pKey));
                Qualmodel.add(Quallist);
            }
            if( Qual_list.size()>0) {
                PromotionDetailQualificationTableAdapter.insertAllQualificationItems(dbOuter, Qualmodel);
            }
            //QualificationDetails end

            //AssignmentDetails FG start
            ArrayList<AssignmentQtyDataModel> Assignmodel = new ArrayList<>();
            Assign_list.clear();
            Assign_list = AssignmentQtyTableAdapter.getAllAssignDetailsDb(dbOuter);
            for (int i = 0; i < Assign_list.size(); i++) {
                AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
                Assignlist.setCld_clr_id(String.valueOf(pKey));
                Assignlist.setPrm_ID(Assign_list.get(i).getPrm_ID());
                Assignlist.setItm_ID(Assign_list.get(i).getItm_ID());
                Assignlist.setTotQty(Assign_list.get(i).getTotQty());
                Assignlist.setCsQty(Assign_list.get(i).getCsQty());
                Assignlist.setPcQty(Assign_list.get(i).getPcQty());
                Assignlist.setPrm_Type(Assign_list.get(i).getPrm_Type());
                Assignlist.setDisc_value(Assign_list.get(i).getDisc_value());
                Assignlist.setDisc_amt(Assign_list.get(i).getDisc_amt());
                Assignlist.setHuomid(Assign_list.get(i).getHuomid());
                Assignlist.setLuomid(Assign_list.get(i).getLuomid());
                Assignmodel.add(Assignlist);
            }
            if( Assign_list.size()>0) {
                PromotionDetailAssignmentTableAdapter.insertAllPromotionDetailAssignmentItemsDb(dbOuter, Assignmodel);
            }
            //AssignmentDetails FG End

            //AssignmentDetails Lineitem start
            ArrayList<AssignmentQtyDataModel> lineitemmodel = new ArrayList<>();
            LineItem_list.clear();
            LineItem_list = LineItemDiscTableAdapter.getAllAssignDetailsDb(dbOuter);
            for (int i = 0; i < LineItem_list.size(); i++) {
                AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
                Assignlist.setCld_clr_id(String.valueOf(pKey));
                Assignlist.setPrm_ID(LineItem_list.get(i).getPrm_ID());
                Assignlist.setItm_ID(LineItem_list.get(i).getItm_ID());
                Assignlist.setTotQty(LineItem_list.get(i).getTotQty());
                Assignlist.setCsQty(LineItem_list.get(i).getCsQty());
                Assignlist.setPcQty(LineItem_list.get(i).getPcQty());
                Assignlist.setPrm_Type(LineItem_list.get(i).getPrm_Type());
                Assignlist.setDisc_value(String.valueOf(LineItem_list.get(i).getDiscvalue()));
                Assignlist.setDisc_amt(String.valueOf(LineItem_list.get(i).getDisc()));
                lineitemmodel.add(Assignlist);
            }
            if( LineItem_list.size()>0) {
                PromotionDetailAssignmentTableAdapter.insertAllPromotionDetailAssignmentItemsDb(dbOuter, lineitemmodel);
            }
            //AssignmentDetails Lineitem End


            //FGValue
            ArrayList<FGValueDataModel> FGValuemodel = new ArrayList<>();
            FGValue_list.clear();
            FGValue_list = FGValueTempTableAdapter.getAllAssignDetailsDb(dbOuter);
            for (int i = 0; i < FGValue_list.size(); i++) {
                FGValueDataModel FgValuelist = new FGValueDataModel();
                FgValuelist.setSal_ID(String.valueOf(pKey));
                FgValuelist.setPrm_ID(FGValue_list.get(i).getPrm_ID());
                FgValuelist.setCus_ID(FGValue_list.get(i).getCus_ID());
                FgValuelist.setTotal_value(FGValue_list.get(i).getTotal_value());
                FgValuelist.setRemaining_value(FGValue_list.get(i).getRemaining_value());
                FGValuemodel.add(FgValuelist);
            }
            if (FGValue_list.size() > 0) {
                FGValueTableAdapter.insertLineItemDiscDb(dbOuter,FGValuemodel);
            }



            NewCollectionDetailTableAdapter.insertAllNewCollectionReqDetailsDb(dbOuter, model);

            if(cusData.getEnable_instant_delivery().equals("Y") && LoginSharedPref.getRouteType().equals("OD")) {
                RecentOrderDeliveryDetailTableAdapter.insertAllNewCollectionReqDetailsDb(dbOuter, model, orderdeliveryheaderid);
            }

//            if(cusData.getRcs_CusType().equals("CR"))
//            {
//                CustomerTableAdapter.updateUsedOrderCreditAmt(customer_id,TotalOrderAmount);
//            }
            if(paytype.equals("CR"))
            {
                if(ordertype.equals("D")) {
                    CusOrderAmtTableAdapter.updateQuotationAmountDb(dbOuter, customer_id, Double.parseDouble(TotalOrderAmount));
                }
                else {
                    CusOrderAmtTableAdapter.updateOrderAmountDb(dbOuter, customer_id, Double.parseDouble(TotalOrderAmount));
                }
            }

//            //FGValue
//            ArrayList<FGValueDataModel> FGValuemodel = new ArrayList<>();
//            FGValue_list.clear();
//            FGValue_list = FGValueTempTableAdapter.getAllAssignDetails();
//            for (int i = 0; i < FGValue_list.size(); i++) {
//                FGValueDataModel FgValuelist = new FGValueDataModel();
//                FgValuelist.setSal_ID(String.valueOf(pKey));
//                FgValuelist.setPrm_ID(FGValue_list.get(i).getPrm_ID());
//                FgValuelist.setCus_ID(FGValue_list.get(i).getCus_ID());
//                FgValuelist.setTotal_value(FGValue_list.get(i).getTotal_value());
//                FgValuelist.setRemaining_value(FGValue_list.get(i).getRemaining_value());
//                FGValuemodel.add(FgValuelist);
//            }
//            if (FGValue_list.size() > 0) {
//                FGValueTableAdapter.insertLineItemDisc(FGValuemodel);
//            }
//            FGValueTempTableAdapter.deletePromoRangeData();
//


//            SalesOrderHeaderTableAdapter.deletetrxnhdr();
//            SalesOrderDetailTableAdapter.deletetrxndetail();
//            AssignmentQtyTableAdapter.deletetempAssignmentData();
//            LineItemDiscTableAdapter.deletePromoRangeData();

            SalesOrderHeaderTableAdapter.deletetrxnhdr(dbOuter);
            SalesOrderDetailTableAdapter.deletetrxndetail(dbOuter);
            AssignmentQtyTableAdapter.deletetempAssignmentData(dbOuter);
            LineItemDiscTableAdapter.deletePromoRangeData(dbOuter);
            QualificationQtyTableAdapter.deletetempAssignmentData(dbOuter);
//            Toast.makeText(this, "Order Request added successfully", Toast.LENGTH_SHORT).show();


            new CustomAlertDialogOld.Builder()
                    .with(this)
                    .setTitle(getResources().getString(R.string.alert))
                    // .setDescription(getResources().getString(R.string.Do_you_want_to_shar
                    // e))
                    .setDescription(getResources().getString(R.string.Order_created_successfully))
                    .setPositiveButtonText(getResources().getString(R.string.Ok))
                    .setTag("success")
                    .setSupplementValues(new String[]{String.valueOf(pKey), customer_id})
                    .setListener(this)
                    .isCancelable(false)
                    .show();

//            if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")){
//                new CustomAlertDialog.Builder()
//                        .with(this)
//                        .setTitle("")
//                        // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
//                        .setDescription("Order created successfully... Do you want to share?")
//                        .setPositiveButtonText(getResources().getString(R.string.yes))
//                        .setNegativeButtonText(getResources().getString(R.string.no))
//                        .setTag("share")
//                        .setSupplementValues(new String[]{String.valueOf(pKey), customer_id})
//                        .setListener(this)
//                        .isCancelable(false)
//                        .show();
//                //finish();
//            }
//            else{
//                new CustomAlertDialog.Builder()
//                        .with(this)
//                        .setTitle("")
//                        // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
//                        .setDescription("Order created successfully... Do you want to Print?")
//                        .setPositiveButtonText(getResources().getString(R.string.yes))
//                        .setNegativeButtonText(getResources().getString(R.string.no))
//                        .setTag("share")
//                        .setSupplementValues(new String[]{String.valueOf(pKey), customer_id})
//                        .setListener(this)
//                        .isCancelable(false)
//                        .show();
//            }
        }
        dbOuter.setTransactionSuccessful();
    } catch (Exception e) {
        e.printStackTrace();
        android.util.Log.e("saveToDb", "Transaction exception: " + e.getLocalizedMessage());
    } finally {
        if (dbOuter.inTransaction()) {
            dbOuter.endTransaction();
        }
    }
    }
}