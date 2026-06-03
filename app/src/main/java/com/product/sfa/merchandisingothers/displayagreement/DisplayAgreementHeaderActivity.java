package com.product.sfa.merchandisingothers.displayagreement;

import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.OpenableColumns;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.Volley;
import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.DexterError;
import com.karumi.dexter.listener.PermissionDeniedResponse;
import com.karumi.dexter.listener.PermissionGrantedResponse;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.PermissionRequestErrorListener;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.karumi.dexter.listener.single.PermissionListener;
import com.product.sfa.BuildConfig;
import com.product.sfa.R;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.mechandising.TransactionIDTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.TransactionIdDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.VolleyMultipartRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import com.android.volley.Request;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.agreementCatRequestKeys;
import static com.product.sfa.utils.volley.Constants.agreementCatTag;
import static com.product.sfa.utils.volley.Constants.agreementOfferTypeRequestKeys;
import static com.product.sfa.utils.volley.Constants.agreementOfferTypeTag;
import static com.product.sfa.utils.volley.Constants.agreementSubCatRequestKeys;
import static com.product.sfa.utils.volley.Constants.agreementSubCatTag;
import static com.product.sfa.utils.volley.Constants.agreementTermsRequestKeys;
import static com.product.sfa.utils.volley.Constants.agreementTermsTag;
import static com.product.sfa.utils.volley.Constants.agreementTypeRequestKeys;
import static com.product.sfa.utils.volley.Constants.agreementTypeTag;
import static java.util.Calendar.DAY_OF_MONTH;
import static java.util.Calendar.MONTH;
import static java.util.Calendar.YEAR;
import static java.util.Calendar.getInstance;

public class DisplayAgreementHeaderActivity extends AppCompact implements
        CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {


    private ArrayList<SpinnerDataModel> agreementTypeSpList = new ArrayList<>();
    private ArrayList<SpinnerDataModel> agreementCatSpList = new ArrayList<>();
    private ArrayList<SpinnerDataModel> agreementSubCatSpList = new ArrayList<>();
    private ArrayList<SpinnerDataModel> agreementBrandSpList = new ArrayList<>();
    private ArrayList<SpinnerDataModel> agreementTermsSpList = new ArrayList<>();
    private ArrayList<SpinnerDataModel> agreementOfferTypeSpList = new ArrayList<>();
    private Spinner spAgreementType, spAgreementCat, spAgreementSubCat, spAgreementBrand, spAgreementTerms, spAgreementOfferType;
    SpinnerAdapter spAgrTypeAdapter, spAgrCatAdapter, spAgrSubCatAdapter, spAgrBrandAdapter, spAgrTermsAdapter, spAgrOfferTypeAdapter;
    ProgressBar progressBar;
    CardView cvStartDate, cvEndDate, cvAttach;
    TextView tvStartDate, tvEndDate;
    RelativeLayout rl1,rlBack;
    ImageView ivBack;
    TextView tvAppBarTitle;
    ImageView ivAddImg, ivCaptureImg, ivClose;
    Uri uriAttach;
    TextView tvDocumentName;
    CardView cvRemarks, cvBtnSubmit;
    View inventView;
    Bitmap bitmapImg = null;
    private RequestQueue rQueue;
    String customer_id, transaction_id;
    EditText etTotalAmount, etMonthlyAmount, etRemark;
    private LogFile logFile;



    TextView tvAgreementTitle;
    TextView tvCategoryTitle;
    TextView tvSubCategoryTitle;
    TextView tvBrandTitle;
    TextView tvPaymentTitle;
    TextView tvOfferTitle;
    TextView tvRemarksTitle;
    TextView tvStartDateTitle;
    TextView tvEndDateTitle;
    TextView tvTotalAmountTitle;
    TextView tvMonthlyAmountTitle;
    TextView tvAttachDocumentTitle;
    ImageView ivStartDate;
    ImageView ivEndDate;
    ImageView ivDocument;
    TextView tvTotalAmount;
    TextView tvMonthlyAmount;
    LanguageManager languageManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        BrandTableAdapter.init(this);
        TransactionIDTableAdapter.init(this);
        setContentView(R.layout.display_agreement_header);
        getIntentValues();
        cast();
        initValuesToViews();
        action();
        agreementTypePhpCall();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    public void onBackPressed() {
        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
    }

    private void initValuesToViews() {
        tvAppBarTitle.setText(getResources().getString(R.string.New_Agreement));
        ivCaptureImg.setVisibility(View.INVISIBLE);
        ivClose.setVisibility(View.INVISIBLE);
        ivAddImg.setVisibility(View.VISIBLE);
    }


    private void cast() {
        spAgreementType = findViewById(R.id.sp_Display_agreement_New_Agreement);
        spAgreementCat = findViewById(R.id.sp_Category_type);
        spAgreementSubCat = findViewById(R.id.sp_Sub_category_type);
        spAgreementBrand = findViewById(R.id.sp_Brand_type);
        spAgreementTerms = findViewById(R.id.sp_Payment_type);
        spAgreementOfferType = findViewById(R.id.sp_ofr_type);
        cvStartDate = findViewById(R.id.cv_start_date);
        cvEndDate = findViewById(R.id.cv_end_date);
        tvStartDate = findViewById(R.id.tv_start_day_text);
        tvEndDate = findViewById(R.id.tv_end_date_text);
        inventView = findViewById(R.id.ab_New_agreement);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        ivBack = inventView.findViewById(R.id.iv_back);
        rlBack = inventView.findViewById(R.id.rl_back);
        progressBar = new ProgressBar(this);
        ivAddImg = findViewById(R.id.iv_Add_img);
        cvAttach = findViewById(R.id.cv_attach);
        tvDocumentName = findViewById(R.id.tv_attachDocument);
        ivCaptureImg = findViewById(R.id.iv_capture_img);
        ivClose = findViewById(R.id.iv_close_da);
        etTotalAmount = findViewById(R.id.et_totalAmount);
        etMonthlyAmount = findViewById(R.id.et_monthly_amount);
        etRemark = findViewById(R.id.et_remark);
        cvBtnSubmit = findViewById(R.id.cv_btn_send);


        tvAgreementTitle = findViewById(R.id.tv_AgreementName);
        tvCategoryTitle = findViewById(R.id.tv_Category_title);
        tvBrandTitle = findViewById(R.id.tv_Brand_title);
        tvSubCategoryTitle = findViewById(R.id.tv_Subcategory_title);
        tvStartDateTitle = findViewById(R.id.tv_start_date);
        tvEndDateTitle = findViewById(R.id.tv_end_date);
        tvPaymentTitle = findViewById(R.id.tv_Payment_title);
        tvOfferTitle = findViewById(R.id.tv_ofr_type_title);
        tvTotalAmountTitle = findViewById(R.id.tv_total_Amount);
        tvTotalAmount = findViewById(R.id.tv_totalAmount_type);
        tvMonthlyAmount = findViewById(R.id.tv_monthly_hint);
        tvMonthlyAmountTitle = findViewById(R.id.tv_monthly);
        tvAttachDocumentTitle = findViewById(R.id.tv_attach_doc);

        tvRemarksTitle = findViewById(R.id.tv_remarks);
        cvRemarks = findViewById(R.id.cv_remark);

        ivStartDate = findViewById(R.id.iv_start_date);
        ivEndDate = findViewById(R.id.iv_end_date);
        ivDocument = findViewById(R.id.iv_Document);


        languageManager = new LanguageManager(this);
        if (logFile == null)
            logFile = new LogFile(this);

    }

    private void action() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
            }
        });
//        tvAppBarTitle.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//            }
//
//        });
        spAgreementCat.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (agreementCatSpList.get(spAgreementCat.getSelectedItemPosition()).getId().equals("0")) {
                    agreementSubCatSpList.clear();
                    SpinnerDataModel model1 = new SpinnerDataModel();
                    model1.setName(getResources().getString(R.string.Select_Sub_Category));
                    model1.setId("0");
                    agreementSubCatSpList.add(model1);
                    spAgrSubCatAdapter = new SpinnerAdapter(DisplayAgreementHeaderActivity.this, agreementSubCatSpList);
                    spAgreementSubCat.setAdapter(spAgrSubCatAdapter);
                } else {
                    agreementSubCatPhpCall(agreementCatSpList.get(spAgreementCat.getSelectedItemPosition()).getId());
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        cvStartDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker(tvStartDate, "start");
            }
        });

        cvEndDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker(tvEndDate, "end");
            }
        });

        ivAddImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AskPermission();
            }
        });
        cvAttach.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                askPermissionAttach();
            }
        });
        ivClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ivAddImg.setVisibility(View.VISIBLE);
                ivClose.setVisibility(View.INVISIBLE);
                ivCaptureImg.setVisibility(View.INVISIBLE);
                bitmapImg = null;
            }
        });
        ivCaptureImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showImage();
            }
        });
        cvBtnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (dataValidation()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_proceed), getResources().getString(R.string.yes), getResources().getString(R.string.no), "submit");
                }
            }
        });
    }


    private void showDatePicker(final TextView textView, String flag) {
        Calendar c = getInstance();
        final int mYear; //c.get(YEAR);
        final int mMonth; //c.get(MONTH);
        final int mDay;//c.get(DAY_OF_MONTH);
        mYear = c.get(YEAR);
        mMonth = c.get(MONTH);
        mDay = c.get(DAY_OF_MONTH);
        java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat("dd-MMM-yyyy",Locale.US);

            changeLanguage("en");

        DatePickerDialog dialog = new DatePickerDialog(this,
                AlertDialog.THEME_HOLO_LIGHT,
                (view, year, monthOfYear, dayOfMonth) -> {
                    String dateTime = String.format(Locale.ENGLISH, "%d-%02d-%02d",
                            year, (monthOfYear + 1), dayOfMonth);
                    DateTimeModel model = new DateTimeModel();
                    model.setValue(dateTime);
                    model.setFromFormat(DateTimeModel.YYYY_MM_DD);
                    model.setToFormat("dd-MMM-yyyy");
                    String parsedDate = DateTimeUtils.parseTwoDateFormats(model);
                    textView.setText(parsedDate);
                    if (languageManager.getLang().equals("ar")) {
                        changeLanguage("ar");
                    }
                }, mYear, mMonth, mDay);
        if (flag.equals("end")) {
            SimpleDateFormat format = new SimpleDateFormat(DateTimeModel.DD_MMM_YYYY_2, Locale.ENGLISH);
            Date date;
            try {
                date = format.parse(tvStartDate.getText().toString());
                long c2 = date.getTime();
                dialog.getDatePicker().setMinDate(c2);
            } catch (ParseException e) {
                e.printStackTrace();
            }

        }
        dialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialog) {
                if (languageManager.getLang().equals("ar")) {
                    changeLanguage("ar");
                }
            }
        });

        dialog.show();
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
        builder.setTitle(getResources().getString(R.string.Choose));
        String[] options = {getResources().getString(R.string.Camera),getResources().getString(R.string.Gallery)};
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


    //file chooser
    private void askPermissionAttach() {
        Dexter.withContext(this)
                .withPermission(Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new PermissionListener() {
                    @Override
                    public void onPermissionGranted(PermissionGrantedResponse permissionGrantedResponse) {
                        showFileChooser();
                    }

                    @Override
                    public void onPermissionDenied(PermissionDeniedResponse permissionDeniedResponse) {
                        showSettingsDialog();
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(PermissionRequest permissionRequest, PermissionToken permissionToken) {
                        permissionToken.continuePermissionRequest();
                    }
                }).withErrorListener(new PermissionRequestErrorListener() {
            @Override
            public void onError(DexterError dexterError) {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.Error_occurred_in_Permission_requesting), Toast.LENGTH_SHORT).show();
            }
        }).onSameThread().check();

    }

    private void showSettingsDialog() {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        builder.setTitle( getResources().getString(R.string.Need_Permissions));
        builder.setMessage(getResources().getString(R.string.This_app_needs_permission_to_use_this_feature_You_can_grant_them_in_app_settings));
        builder.setPositiveButton(getResources().getString(R.string.GOTO_SETTINGS), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
                openSettings();
            }
        });
        builder.setNegativeButton(getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        builder.show();

    }

    private void showFileChooser() {
        String[] mimetypes = {"image/*", "application/pdf"};
        Intent intent = new Intent();
        // intent.putExtra(Intent.EXTRA_MIME_TYPES, mimetypes);
        intent.setType("application/pdf");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, getResources().getString(R.string.Select_Pdf)), 103);
    }


    @SuppressLint("Range")
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
            case 101: {
                if (resultCode == RESULT_OK) {
                    //   Bundle extras = data.getExtras();
                    //   if (extras != null) {

                    //      Bitmap imageBitmap = (Bitmap) extras.get("data");
                    //    if (imageBitmap != null) {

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
                        switch(orientation) {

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
//                        myBitmap = rotateImage(myBitmap, 90);
//                        bitmapImg = myBitmap;
//                        ivCaptureImg.setImageBitmap(myBitmap);
                        bitmapImg = rotatedBitmap;
                        ivCaptureImg.setImageBitmap(rotatedBitmap);
                        ivCaptureImg.setVisibility(View.VISIBLE);
                        ivClose.setVisibility(View.VISIBLE);
                        ivAddImg.setVisibility(View.INVISIBLE);

                    }

                } else {
                    setResultCancelled();
                }
            }
            break;
            case 102: {
                if (resultCode == RESULT_OK) {
                    Uri imageUri = data.getData();
                    try {

                        Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(),
                                imageUri);
                        bitmap = getResizedBitmap(bitmap, 1024);
//                        bitmap = rotateImage(bitmap, 0);
                        bitmapImg = bitmap;
                        ivCaptureImg.setImageBitmap(bitmap);
                        ivCaptureImg.setVisibility(View.VISIBLE);
                        ivClose.setVisibility(View.VISIBLE);
                        ivAddImg.setVisibility(View.INVISIBLE);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                } else {
                    setResultCancelled();
                }
            }
            break;
            case 103: {
                if (requestCode == 103 && resultCode == RESULT_OK && data != null && data.getData() != null) {
                    uriAttach = data.getData();
                    String uriString = uriAttach.toString();
                    File myFile = new File(uriString);
                    String fileName = "";
                    if (uriString.startsWith("content://")) {
                        Cursor cursor = null;
                        try {
                            cursor = this.getContentResolver().query(uriAttach, null, null, null, null);
                            if (cursor != null && cursor.moveToFirst()) {
                                fileName = cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME));
                            }
                        } finally {
                            cursor.close();
                        }
                    } else if (uriString.startsWith("file://")) {
                        fileName = myFile.getName();
                    }
                    if (fileName.equals("")) {
                        tvDocumentName.setText(uriAttach.getLastPathSegment());
                    } else {
                        tvDocumentName.setText(fileName);
                    }

                }
            }
            break;
            default:
                setResultCancelled();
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
                .isCancelable(true)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("back")) {
            finish();
        } else if (String.valueOf(tag).equals("submit")) {
            CheckNetworkStatus status = new CheckNetworkStatus(DisplayAgreementHeaderActivity.this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                UploadPhp();
            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }


    private void agreementTypePhpCall() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.agreementTypePHP)
                    .setKeys(agreementTypeRequestKeys)
                    .setValues(new String[]{
                            getString(R.string.datakey)
                    })
                    .setTag(agreementTypeTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    private void agreementCatPhpCall() {
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.agreementCatPHP)
                .setKeys(agreementCatRequestKeys)
                .setValues(new String[]{
                        getString(R.string.datakey)
                })
                .setTag(agreementCatTag)
                .setListener(this)
                .setLogfile(true)
                .start();

    }

    private void agreementSubCatPhpCall(String id) {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.agreementSubCatPHP)
                    .setKeys(agreementSubCatRequestKeys)
                    .setValues(new String[]{
                            id,
                            getString(R.string.datakey)
                    })
                    .setTag(agreementSubCatTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    private void agreementBrandData() {
        SpinnerDataModel model1 = new SpinnerDataModel();
        model1.setName(getResources().getString(R.string.select_brnd));
        model1.setId("0");
        agreementBrandSpList.add(model1);

        ArrayList<BrandDataModel> brandList = new ArrayList<>(BrandTableAdapter.getAllBrandsWithCompitetor());
        for (int i = 0; i < brandList.size(); i++) {
            SpinnerDataModel model2 = new SpinnerDataModel();
            if (languageManager.getLang().equals("en")){
            model2.setName(brandList.get(i).getBrd_name());}
            else{
                model2.setName(brandList.get(i).getBrd_name_arabic());}
            model2.setId(brandList.get(i).getBrd_id());
            agreementBrandSpList.add(model2);
        }
        spAgrBrandAdapter = new SpinnerAdapter(DisplayAgreementHeaderActivity.this, agreementBrandSpList);
        spAgreementBrand.setAdapter(spAgrBrandAdapter);
    }

    private void agreementTermPhpCall() {
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.agreementTermsPHP)
                .setKeys(agreementTermsRequestKeys)
                .setValues(new String[]{
                        getString(R.string.datakey)
                })
                .setTag(agreementTermsTag)
                .setListener(this)
                .setLogfile(true)
                .start();

    }

    private void agreementOfferTypePhpCall() {
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.agreementOfferTypePHP)
                .setKeys(agreementOfferTypeRequestKeys)
                .setValues(new String[]{
                        getString(R.string.datakey)
                })
                .setTag(agreementOfferTypeTag)
                .setListener(this)
                .setLogfile(true)
                .start();

    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case agreementTypeTag: {
                agreementTypeSpList.clear();
                SpinnerDataModel model1 = new SpinnerDataModel();
                model1.setName(getResources().getString(R.string.Select_type));
                model1.setId("0");
                agreementTypeSpList.add(model1);

                if (response.contains(Constants.JSON_NO_DATA)) {
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.agreementTypeJson, Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            SpinnerDataModel model2 = new SpinnerDataModel();
                            if (languageManager.getLang().equals("en")) {
                                model2.setName(res[i][1]);
                            } else {
                                model2.setName(res[i][2]);
                            }
                            model2.setId(res[i][0]);
                            agreementTypeSpList.add(model2);
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.agreementTypePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                spAgrTypeAdapter = new SpinnerAdapter(DisplayAgreementHeaderActivity.this, agreementTypeSpList);
                spAgreementType.setAdapter(spAgrTypeAdapter);
                agreementCatPhpCall();
            }
            break;
            case agreementCatTag: {
                agreementCatSpList.clear();
                SpinnerDataModel model1 = new SpinnerDataModel();
                model1.setName(getResources().getString(R.string.Select_Category));
                model1.setId("0");
                agreementCatSpList.add(model1);
                if (response.contains(Constants.JSON_NO_DATA)) {
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.agreementCatJson, Constants.JSON_ARRAY_RESULT);

                        for (int i = 0; i < res.length; i++) {
                            SpinnerDataModel model2 = new SpinnerDataModel();
                            if (languageManager.getLang().equals("en")) {

                                model2.setName(res[i][1]);
                            } else {
                                model2.setName(res[i][3]);
                            }
                            model2.setId(res[i][0]);
                            agreementCatSpList.add(model2);
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.agreementCatPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                spAgrCatAdapter = new SpinnerAdapter(DisplayAgreementHeaderActivity.this, agreementCatSpList);
                spAgreementCat.setAdapter(spAgrCatAdapter);
                agreementBrandData();
                agreementTermPhpCall();

            }
            break;
            case agreementSubCatTag: {
                agreementSubCatSpList.clear();
                SpinnerDataModel model1 = new SpinnerDataModel();
                model1.setName(getResources().getString(R.string.Select_Sub_Category));
                model1.setId("0");
                agreementSubCatSpList.add(model1);
                if (response.contains(Constants.JSON_NO_DATA)) {
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.agreementSubCatJson, Constants.JSON_ARRAY_RESULT);

                        for (int i = 0; i < res.length; i++) {
                            SpinnerDataModel model2 = new SpinnerDataModel();
                            if (languageManager.getLang().equals("en")) {
                                model2.setName(res[i][1]);
                            } else {
                                model2.setName(res[i][2]);
                            }
                            model2.setId(res[i][0]);
                            agreementSubCatSpList.add(model2);
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.agreementSubCatPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                spAgrSubCatAdapter = new SpinnerAdapter(DisplayAgreementHeaderActivity.this, agreementSubCatSpList);
                spAgreementSubCat.setAdapter(spAgrSubCatAdapter);
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
            case agreementTermsTag: {
                agreementTermsSpList.clear();
                SpinnerDataModel model1 = new SpinnerDataModel();
                model1.setName(getResources().getString(R.string.Select_Payment_Terms));
                model1.setId("0");
                agreementTermsSpList.add(model1);
                if (response.contains(Constants.JSON_NO_DATA)) {
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.agreementTermsJson, Constants.JSON_ARRAY_RESULT);

                        for (int i = 0; i < res.length; i++) {
                            SpinnerDataModel model2 = new SpinnerDataModel();
                            if (languageManager.getLang().equals("en")) {
                                model2.setName(res[i][1]);
                            } else {
                                model2.setName(res[i][2]);
                            }
                            model2.setId(res[i][0]);
                            agreementTermsSpList.add(model2);
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.agreementTermsPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                spAgrTermsAdapter = new SpinnerAdapter(DisplayAgreementHeaderActivity.this, agreementTermsSpList);
                spAgreementTerms.setAdapter(spAgrTermsAdapter);

                agreementOfferTypePhpCall();
            }
            break;
            case agreementOfferTypeTag: {
                agreementOfferTypeSpList.clear();
                SpinnerDataModel model1 = new SpinnerDataModel();
                model1.setName(getResources().getString(R.string.Select_Offer_Types));
                model1.setId("0");
                agreementOfferTypeSpList.add(model1);
                if (response.contains(Constants.JSON_NO_DATA)) {
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.agreementOfferTypeJson, Constants.JSON_ARRAY_RESULT);

                        for (int i = 0; i < res.length; i++) {
                            SpinnerDataModel model2 = new SpinnerDataModel();
                            if (languageManager.getLang().equals("en")) {
                                model2.setName(res[i][1]);
                            } else {
                                model2.setName(res[i][2]);
                            }
                            model2.setId(res[i][0]);
                            agreementOfferTypeSpList.add(model2);
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.agreementOfferTypePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                spAgrOfferTypeAdapter = new SpinnerAdapter(DisplayAgreementHeaderActivity.this, agreementOfferTypeSpList);
                spAgreementOfferType.setAdapter(spAgrOfferTypeAdapter);
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case agreementTypeTag: {
                agreementTypeSpList.clear();
                SpinnerDataModel model1 = new SpinnerDataModel();
                model1.setName(getResources().getString(R.string.Select_type));
                model1.setId("0");
                agreementTypeSpList.add(model1);
                spAgrTypeAdapter = new SpinnerAdapter(DisplayAgreementHeaderActivity.this, agreementTypeSpList);
                spAgreementType.setAdapter(spAgrTypeAdapter);
                agreementCatPhpCall();
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.agreementTypePHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }

            }
            break;
            case agreementCatTag: {
                agreementCatSpList.clear();
                SpinnerDataModel model1 = new SpinnerDataModel();
                model1.setName(getResources().getString(R.string.Select_Category));
                model1.setId("0");
                agreementCatSpList.add(model1);
                spAgrCatAdapter = new SpinnerAdapter(DisplayAgreementHeaderActivity.this, agreementCatSpList);
                spAgreementCat.setAdapter(spAgrCatAdapter);
                agreementBrandData();
                agreementTermPhpCall();
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.agreementCatPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }


            }
            break;
            case agreementSubCatTag: {
                agreementSubCatSpList.clear();
                SpinnerDataModel model1 = new SpinnerDataModel();
                model1.setName(getResources().getString(R.string.Select_Sub_Category));
                model1.setId("0");
                agreementSubCatSpList.add(model1);
                spAgrSubCatAdapter = new SpinnerAdapter(DisplayAgreementHeaderActivity.this, agreementSubCatSpList);
                spAgreementSubCat.setAdapter(spAgrSubCatAdapter);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.agreementSubCatPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }

            }
            break;
            case agreementTermsTag: {
                agreementTermsSpList.clear();
                SpinnerDataModel model1 = new SpinnerDataModel();
                model1.setName(getResources().getString(R.string.Select_Payment_Terms));
                model1.setId("0");
                agreementTermsSpList.add(model1);
                spAgrTermsAdapter = new SpinnerAdapter(DisplayAgreementHeaderActivity.this, agreementTermsSpList);
                spAgreementTerms.setAdapter(spAgrTermsAdapter);

                agreementOfferTypePhpCall();
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.agreementTermsPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }

            }
            break;
            case agreementOfferTypeTag: {
                agreementOfferTypeSpList.clear();
                SpinnerDataModel model1 = new SpinnerDataModel();
                model1.setName(getResources().getString(R.string.Select_Offer_Types));
                model1.setId("0");
                agreementOfferTypeSpList.add(model1);
                spAgrOfferTypeAdapter = new SpinnerAdapter(DisplayAgreementHeaderActivity.this, agreementOfferTypeSpList);
                spAgreementOfferType.setAdapter(spAgrOfferTypeAdapter);
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.agreementOfferTypePHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }

            }
            break;

        }
    }


    private void UploadPhp() {

        InputStream iStream = null;
        try {
            iStream = getContentResolver().openInputStream(uriAttach);
            final byte[] inputDataPdf = getBytes(iStream);

            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            bitmapImg.compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArrayImg = stream.toByteArray();

            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URL + Constants.insDisplayAgreementTypePHP,
                    new Response.Listener<NetworkResponse>() {
                        @Override
                        public void onResponse(NetworkResponse response) {
                            rQueue.getCache().clear();
                            try {
                                JSONObject jsonObject = new JSONObject(new String(response.data));
                                jsonObject.toString().replace("\\\\", "");
                                JSONArray dataArray = jsonObject.getJSONArray("result");
                                JSONObject dataobj = dataArray.getJSONObject(0);
                                Log.d("ServerResponse", jsonObject.toString());
                                if (Integer.valueOf(dataobj.optString("Res")) > 0) {

                                    TransactionIdDataModel model  = new TransactionIdDataModel();
                                    model.setTransactionId(transaction_id);
                                    model.setType("DA");
                                    TransactionIDTableAdapter.insertTransaction(model);
                                    Toast.makeText(DisplayAgreementHeaderActivity.this, getResources().getString(R.string.Display_Agreement_Successfully_added), Toast.LENGTH_SHORT).show();
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                    finish();

                                } else {
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                    Log.d("error",dataobj.optString("Descr"));
                                    showAlertDialog(dataobj.optString("Title"), dataobj.optString("Descr"), "Ok", "", "");

                                }
                            } catch (JSONException e) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                showAlertDialog("", getResources().getString(R.string.Failed_to_sent_files), getResources().getString(R.string.ok), "", "");
                                e.printStackTrace();
                            }
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            showAlertDialog("", error.getMessage(),  getResources().getString(R.string.ok), "", "");
                        }
                    }) {

                @Override
                protected Map<String, String> getParams() throws AuthFailureError {

                    Map<String, String> params = new HashMap<>();
                    params.put("dag_cus_ID", customer_id);
                    params.put("dag_usr_ID", LoginSharedPref.getUsrId());
                    params.put("dag_dph_ID", StartEndDayProcessSharedPref.getUdpId());
                    params.put("dag_ucp_ID", "1");
                    params.put("dag_rot_ID", LoginSharedPref.getRouteId());
                    params.put("dag_agt_ID", agreementTypeSpList.get(spAgreementType.getSelectedItemPosition()).getId());
                    params.put("dag_act_ID", agreementCatSpList.get(spAgreementCat.getSelectedItemPosition()).getId());
                    params.put("dag_asc_ID", agreementSubCatSpList.get(spAgreementSubCat.getSelectedItemPosition()).getId());
                    params.put("dag_brd_ID", agreementBrandSpList.get(spAgreementBrand.getSelectedItemPosition()).getId());
                    params.put("dag_StartDate", tvStartDate.getText().toString().trim());
                    params.put("dag_EndDate", tvEndDate.getText().toString().trim());
                    params.put("dag_apt_ID", agreementTermsSpList.get(spAgreementTerms.getSelectedItemPosition()).getId());
                    params.put("dag_ago_ID", agreementOfferTypeSpList.get(spAgreementOfferType.getSelectedItemPosition()).getId());
                    params.put("dag_TotalAmount", etTotalAmount.getText().toString().trim());
                    params.put("dag_MonthlyAmount", etMonthlyAmount.getText().toString().trim());
                    params.put("dag_Remarks", etRemark.getText().toString().trim());
                    params.put("CreatedDate", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                    params.put("datakey", getString(R.string.datakey));
                    params.put("dag_CompanyCode", LoginSharedPref.getRotCompanyCode());

                    Log.d("dag_cus_ID",customer_id);
                    Log.d("dag_usr_ID",LoginSharedPref.getUsrId());
                    Log.d("dag_dph_ID",StartEndDayProcessSharedPref.getUdpId());
                    Log.d("dag_ucp_ID","1");
                    Log.d("dag_rot_ID",LoginSharedPref.getRouteId());
                    Log.d("dag_CompanyCode",LoginSharedPref.getRotCompanyCode());
                    Log.d("dag_agt_ID",agreementTypeSpList.get(spAgreementType.getSelectedItemPosition()).getId());
                    Log.d("dag_act_ID",agreementCatSpList.get(spAgreementCat.getSelectedItemPosition()).getId());
                    Log.d("dag_asc_ID",agreementSubCatSpList.get(spAgreementSubCat.getSelectedItemPosition()).getId());
                    Log.d("dag_brd_ID",agreementBrandSpList.get(spAgreementBrand.getSelectedItemPosition()).getId());
                    Log.d("dag_StartDate",tvStartDate.getText().toString().trim());
                    Log.d("dag_EndDate",tvEndDate.getText().toString().trim());
                    Log.d("dag_apt_ID",agreementTermsSpList.get(spAgreementTerms.getSelectedItemPosition()).getId());
                    Log.d("dag_ago_ID",agreementOfferTypeSpList.get(spAgreementOfferType.getSelectedItemPosition()).getId());
                    Log.d("dag_TotalAmount",etTotalAmount.getText().toString().trim());
                    Log.d("dag_MonthlyAmount",etMonthlyAmount.getText().toString().trim());
                    Log.d("dag_Remarks",etRemark.getText().toString().trim());
                    Log.d("datakey",getString(R.string.datakey));

                    return params;


                }

                /*
                 *pass files using below method
                 * */
                @Override
                protected Map<String, DataPart> getByteData() {
                    Map<String, DataPart> params = new HashMap<>();
                    params.put("img", new DataPart("Image", byteArrayImg));
                    params.put("pdf", new DataPart("Document", inputDataPdf));
                    return params;
                }
            };


            volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                    0,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            rQueue = Volley.newRequestQueue(DisplayAgreementHeaderActivity.this);
            rQueue.add(volleyMultipartRequest);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }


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

    private Boolean dataValidation() {
//        String amount=etTotalAmount.getText().toString().trim();
//        String monthlyamount=etMonthlyAmount.getText().toString().trim();
        boolean amount = TextUtils.isEmpty(etTotalAmount.getText().toString());
        boolean monthlyamount = TextUtils.isEmpty(etMonthlyAmount.getText().toString());

        if (bitmapImg == null) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_add_attach_image),  getResources().getString(R.string.ok), "", "alert");
            return false;
        } else if (uriAttach == null) {
            showAlertDialog( getResources().getString(R.string.alert),  getResources().getString(R.string.Please_add_attach_file), getResources().getString(R.string.ok), "", "alert");
            return false;
        } else if(amount)
        {
            showAlertDialog( getResources().getString(R.string.alert),  getResources().getString(R.string.Please_add_totalamount), getResources().getString(R.string.ok), "", "alert");
            return false;

        }else if(monthlyamount)
        {
            showAlertDialog( getResources().getString(R.string.alert),  getResources().getString(R.string.Please_add_monthly_amount), getResources().getString(R.string.ok), "", "alert");
            return false;

        }else {
            return true;
        }
    }


    public void showImage() {
        ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
        Bundle bundle = new Bundle();
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bitmapImg.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] byteArray = stream.toByteArray();
        bundle.putByteArray("image", byteArray);
        showImageDialogFragment.setArguments(bundle);
        showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
    }

}


