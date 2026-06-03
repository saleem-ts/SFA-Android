package com.product.sfa.fieldservice.assettracking.assettrackingdetail;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AllAssetTypeKeys;
import static com.product.sfa.utils.volley.Constants.AllAssetTypePHP;
import static com.product.sfa.utils.volley.Constants.AllAssetTypeTag;
import static com.product.sfa.utils.volley.Constants.InsAsstAddPHP;
import static com.product.sfa.utils.volley.Constants.updateAssetTrackingTag;
import static java.util.Calendar.DAY_OF_MONTH;
import static java.util.Calendar.MONTH;
import static java.util.Calendar.YEAR;
import static java.util.Calendar.getInstance;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.util.Base64;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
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
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.fieldservice.servicerequest.closedrequest.ClosedRequestModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.competitoractivities.CompetitorActivitiesActivity;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.AssetTrackingDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.AssetTypeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ImageTableAdapter;

import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.VolleyMultipartRequest;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class AssetTrackingDetailActivity extends AppCompact implements CustomerRequestImageListener,   CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {


    CardView cvSearch,cvstartdate,cvenddate;
    RelativeLayout rlBack;
    View ablView;
    TextView tvActivityTitle, tvId, tvName, btnSubmit,tvAssetType,tvReason,startDateTv,endDateTv;
    ImageView ivAttachImg;
    RecyclerView rv_imageTaken;
    RecyclerView.LayoutManager layoutManager;
    private ArrayList<CaptureImageAssetTrackingArrayList> itemList = new ArrayList<>();
    private ArrayList<ClosedRequestModel> assetTypeList = new ArrayList<>();
    private AssetTrackingNewAssetImageAdapter captureImageAssetTrackingDetailAdapter;

    ArrayList<CaptureImageAssetTrackingArrayList> addedRequestData;


    String Cooler_id, Cooler_Name, customerId, transaction_id,id, img,page;
    String currentPhotoPath = "";
    EditText etRemark, etId, etName;
    ProgressBar progressBar;
    private LogFile logFile;
    SpinnerAdapter spReasonAdapter;
    SpinnerAdapter spinnerAreaAdapter;
    private ArrayList<SpinnerDataModel> spReasonList;
    Spinner reason;
    private Spinner spinnerCat, spinnerSubCat, spinnerAreaType;
    ArrayList<SpinnerDataModel> spinnerCatList, spinnerSubCatList, spinnerAreaList;
    private RequestQueue rQueue;
    Boolean alertFlag = false;
    String assetUniqueId;
    RelativeLayout rlImage;
    LanguageManager languageManager;
    Boolean isEdit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asset_tracking_detail);
        AssetTrackingDetailsTableAdapter.init(this);
        ImageTableAdapter.init(this);
        CustomerVisitStatusTableAdapter.init(this);
        AssetTypeTableAdapter.init(this);
        ReasonTableAdapter.init(this);
        getIntentValues();
        cast();
        initValuesToViews();
        //    initItemsRecyclerView();
        loadData();
        setSpinnerReason();
        assetTypePhp();
        setAreaType(assetTypeList);
        listners();

    }

    private void assetTypePhp() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + AllAssetTypePHP)
                    .setTag(AllAssetTypeTag)
                    .setListener(this)
                    .setKeys(AllAssetTypeKeys)
                    .setValues(new String[]{})
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "", null);
        }


    }


    private void setAreaType(ArrayList<ClosedRequestModel> itemList) {
        spinnerAreaList = new ArrayList<>();
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.asset_type));
        spinnerAreaList.add(dataModel);
        for (int i = 0; i < itemList.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(itemList.get(i).getAsset_typeId());
            data.setName(itemList.get(i).getAsset_typeName());
            spinnerAreaList.add(data);
        }

        spinnerAreaAdapter = new SpinnerAdapter(AssetTrackingDetailActivity.this, spinnerAreaList);
        spinnerAreaType.setAdapter(spinnerAreaAdapter);


    }


    private void customAlert(String desc) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(getString(R.string.alert))
                .setDescription(desc)
                .setPositiveButtonText(getString(R.string.ok))
                .isCancelable(true)
                .setListener(AssetTrackingDetailActivity.this)
                .setTag("Mandatory")
                .show();
    }
    private boolean checkIdDataFilled() {

        int requestType = spinnerAreaType.getSelectedItemPosition();
        String reqTypeID = spinnerAreaList.get(requestType).getId();

        int reqReason = reason.getSelectedItemPosition();
        String reqReasonID = spReasonList.get(reqReason).getId();

        if (reqTypeID.equals("0")) {
            customAlert(getResources().getString(R.string.please_select_asset_type));
            return false;
        }
     else  if (reqReasonID.equals("0")) {
            customAlert(getResources().getString(R.string.please_select_reason));
            return false;
        }
        else if (etRemark.getText().toString().equals("")) {
            customAlert(getResources().getString(R.string.Enter_Remarks));
            return false;
        }
//        else if (etId.getText().toString().equals("")) {
//            customAlert(" enter asset serial number");
//            return false;
//        }
          else if (etName.getText().toString().equals("")) {
            customAlert(getResources().getString(R.string.enter_asset_name));
            return false;
        }else if (startDateTv.getText().toString().equals("") || startDateTv.getText().toString().equals("dd-mm-yyyy")) {
            customAlert(getString(R.string.Select_start_date));
            return false;
        } else if (endDateTv.getText().toString().equals("") || endDateTv.getText().toString().equals("dd-mm-yyyy")) {
            customAlert(getString(R.string.select_End_date));
            return false;
        }

        else {
            return true;
        }
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customerId")) {
            customerId = getIntent().getStringExtra("customerId");
            transaction_id = getIntent().getStringExtra("transaction_id");
            page = getIntent().getStringExtra("page");
            id = getIntent().getStringExtra("id");
            assetUniqueId = getIntent().getStringExtra("assetUniqueId");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }


    private void loadData() {

        if(page.equals("AddNew")) {
            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                    R.drawable.ic_attach_image);
            CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
            model.setImage(icon);
            itemList.add(model);
        }else {
            ArrayList<CaptureImageAssetTrackingArrayList> imgData = AssetTrackingDetailsTableAdapter.getImgData(assetUniqueId);
            if (imgData != null && imgData.size() > 0) {
                rlImage.setVisibility(View.VISIBLE);
                for (int i = 0; i < imgData.size(); i++) {
                    ByteArrayInputStream imageStream = new ByteArrayInputStream(imgData.get(i).getImages());
                    Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
                    CaptureImageAssetTrackingArrayList model12 = new CaptureImageAssetTrackingArrayList();
                    model12.setImage(bitmapImage);
                    itemList.add(model12);
                }
            }else {
                rlImage.setVisibility(View.GONE);
            }
        }
        captureImageAssetTrackingDetailAdapter.notifyDataSetChanged();

    }

    private void initValuesToViews() {

        if(page.equals("addedRequest")){
            tvActivityTitle.setText(getResources().getString(R.string.new_asset));
            spinnerAreaType.setVisibility(View.GONE);
            reason.setVisibility(View.GONE);
            btnSubmit.setVisibility(View.INVISIBLE);
            etName.setEnabled(false);
            etRemark.setEnabled(false);
            tvAssetType.setVisibility(View.VISIBLE);
            tvReason.setVisibility(View.VISIBLE);
            addedRequestData = new ArrayList<>();
            addedRequestData.addAll(AssetTrackingDetailsTableAdapter.getSingleActivityData(assetUniqueId));
            tvAssetType.setText(AssetTypeTableAdapter.getAssetTypeName(addedRequestData.get(0).getAsc_id()));
            tvReason.setText(ReasonTableAdapter.getSingleReasonName(addedRequestData.get(0).getReason()));
            etRemark.setText(addedRequestData.get(0).getRemark());
            etName.setText(addedRequestData.get(0).getCooler_Name());
            startDateTv.setText(addedRequestData.get(0).getStartDay());
            endDateTv.setText(addedRequestData.get(0).getEndDay());

        }else {
            tvActivityTitle.setText(getResources().getString(R.string.add_new_asset));
            spinnerAreaType.setVisibility(View.VISIBLE);
            reason.setVisibility(View.VISIBLE);
            btnSubmit.setVisibility(View.VISIBLE);
            etName.setEnabled(true);
            etRemark.setEnabled(true);
            tvAssetType.setVisibility(View.GONE);
            tvReason.setVisibility(View.GONE);
        }
    }

    private void listners() {
        rlBack.setOnClickListener(view -> {

            finish();

        });
        btnSubmit.setOnClickListener(view -> {
            if (checkIdDataFilled()) {
                new CustomAlertDialog.Builder()
                        .with(this)
                        .setTitle("")
                        .setDescription(getString(R.string.Do_you_want_to_save))
                        .setPositiveButtonText(getString(R.string.yes))
                        .setNegativeButtonText(getString(R.string.no))
                        .isCancelable(true)
                        .setTag("save")
                        .setListener(this)
                        .show();
            }


        });
        cvstartdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (page.equals("AddNew")) {

                    showDatePicker(startDateTv, "start");
                }
            }


        });

        cvenddate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (page.equals("AddNew")) {

                    if (startDateTv.getText().equals("dd-mm-yyyy")) {
                        Toast.makeText(AssetTrackingDetailActivity.this, getString(R.string.Select_start_date), Toast.LENGTH_SHORT).show();
                    } else {
                        showDatePicker(endDateTv, "end");
                    }

            }}
        });

    }

//    private void initItemsRecyclerView() {
//        rv_imageTaken = findViewById(R.id.rv_imageTaken);
//        setCustomerLayoutManager();
//        captureImageAssetTrackingDetailAdapter = new CaptureImageAssetTrackingDetailAdapter(itemList, this);
//        rv_imageTaken.setAdapter(captureImageAssetTrackingDetailAdapter);
//    }
private void showDatePicker(final TextView textView, String flag) {
    changeLanguage("en");

    Calendar c = getInstance();
    final int mYear; //c.get(YEAR);
    final int mMonth; //c.get(MONTH);
    final int mDay;//c.get(DAY_OF_MONTH);
    if (!textView.getText().equals(R.string.dd_mm_yyyy)) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateTimeModel.DD_MMM_YYYY_2,Locale.US);
        try {
            Date date = simpleDateFormat.parse(textView.getText().toString());
            c.setTime(date);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }


    mYear = c.get(YEAR);
    mMonth = c.get(MONTH);
    mDay = c.get(DAY_OF_MONTH);

    DatePickerDialog dialog = new DatePickerDialog(this,
            AlertDialog.THEME_HOLO_LIGHT,
            (view, year, monthOfYear, dayOfMonth) -> {
                if (languageManager.getLang().equals("ar")) {
                    changeLanguage("ar");
                }
                String dateTime = String.format(Locale.US, "%d-%02d-%02d",
                        year, (monthOfYear + 1), dayOfMonth);
                DateTimeModel model = new DateTimeModel();
                model.setValue(dateTime);
                model.setFromFormat(DateTimeModel.YYYY_MM_DD);
                model.setToFormat(DateTimeModel.DD_MMM_YYYY_2);
                String parsedDate = DateTimeUtils.parseTwoDateFormats(model);
                textView.setText(parsedDate);
            }, mYear, mMonth, mDay);
//    if (flag.equals("end")) {
//        SimpleDateFormat format = new SimpleDateFormat(DateTimeModel.DD_MMM_YYYY_2, Locale.US);
//        Date date;
//        try {
//            date = format.parse(startDateTv.getText().toString());
//            long c2 = date.getTime();
//            dialog.getDatePicker().setMinDate(c2);
//        } catch (ParseException e) {
//            e.printStackTrace();
//        }
//
//    }
    if (flag.equals("end")) {
        // End date should not be before start date
        SimpleDateFormat format = new SimpleDateFormat(DateTimeModel.DD_MMM_YYYY_2, Locale.US);
        try {
            Date date = format.parse(startDateTv.getText().toString());
            if (date != null) {
                dialog.getDatePicker().setMinDate(date.getTime());
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
    } else {
        // Start date → from today onwards
        dialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
    }

    dialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
        @Override
        public void onCancel(DialogInterface dialogInterface) {
            if (languageManager.getLang().equals("ar")) {
                changeLanguage("ar");
            }
        }
    });
    dialog.show();
}

    private void setCustomerLayoutManager() {
        rv_imageTaken.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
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


//    private void setImageData() {
//        service_list.clear();
//
//
//        for (int i = 0; i < img.length; i++) {
//            CaptureImageAssetTrackingArrayList list = new CaptureImageAssetTrackingArrayList();
//            list.setImage(img[i]);
//            service_list.add(list);
//        }
//    }

    private void cast() {

        ablView = findViewById(R.id.abl_customer_selection);
        rlBack = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        btnSubmit = findViewById(R.id.btn_submit);
        tvAssetType = findViewById(R.id.tv_select_part_brand);
        tvReason = findViewById(R.id.tv_reasn);
        //etId = findViewById(R.id.tv_id);
        etRemark = findViewById(R.id.et_notes_capture);
        etName = findViewById(R.id.tv_cooler_detail);
        rv_imageTaken = findViewById(R.id.rv_imageTaken);
        spinnerAreaType = findViewById(R.id.sp_sub_categories);
        reason = findViewById(R.id.sp_categories);
        rlImage = findViewById(R.id.rl_attached_image);
        cvstartdate = findViewById(R.id.cv_start_date);
        cvenddate = findViewById(R.id.cv_end_date);
        startDateTv = findViewById(R.id.tv_start_day_text);
        endDateTv = findViewById(R.id.tv_end_date_text);
        layoutManager = new GridLayoutManager(this, 4);
        rv_imageTaken.setLayoutManager(layoutManager);
        rv_imageTaken.setAdapter(captureImageAssetTrackingDetailAdapter);
        captureImageAssetTrackingDetailAdapter = new AssetTrackingNewAssetImageAdapter(itemList, this, img,page);
        rv_imageTaken.setAdapter(captureImageAssetTrackingDetailAdapter);
        progressBar= new ProgressBar(this);
        spReasonList = new ArrayList<>();
        logFile = new LogFile(this);
        languageManager = new LanguageManager(this);

    }

    private void setSpinnerReason() {

        spReasonList.clear();
        spReasonList = new ArrayList<>();
        ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("AA");
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.select_reason));
        spReasonList.add(dataModel);
        for (int i = 0; i < location.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(location.get(i).getId());
            if(languageManager.getLang().equals("en"))
                data.setName(location.get(i).getReason());
            else
                data.setName(location.get(i).getArabicReason());
            spReasonList.add(data);
        }

        spReasonAdapter = new com.product.sfa.utils.spinner.SpinnerAdapter(AssetTrackingDetailActivity.this, spReasonList);
        reason.setAdapter(spReasonAdapter);

    }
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
        String[] options = {getString(R.string.Camera), getString(R.string.Gallery)};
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
//                Uri photoURI = FileProvider.getUriForFile(this,
//                        BuildConfig.APPLICATION_ID + "com.product.sfa.fileprovider",
//                        photoFile);
                Uri photoURI = FileProvider.getUriForFile(this,
                        "com.product.sfa.fileprovider",
                        photoFile);

                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                startActivityForResult(takePictureIntent, 101);
            }
        }
    }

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

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
            case 101:
                if (resultCode == RESULT_OK) {
                    //   Bundle extras = data.getExtras();
                    //   if (extras != null) {

                    //      Bitmap imageBitmap = (Bitmap) extras.get("data");
                    //    if (imageBitmap != null) {

                    File imgFile = new File(currentPhotoPath);
                    if (imgFile.exists()) {
                        int pos = itemList.size() - 1;
                        itemList.remove(pos);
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
                        CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
//                                model.setImage(myBitmap);
                        model.setImage(rotatedBitmap);
                        itemList.add(model);
                        Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                                R.drawable.ic_attach_image);
                        CaptureImageAssetTrackingArrayList model1 = new CaptureImageAssetTrackingArrayList();
                        model1.setImage(icon);
                        itemList.add(model1);
                        btnSubmit.setVisibility(View.VISIBLE);

                        captureImageAssetTrackingDetailAdapter.notifyDataSetChanged();
                    }

                }
                setResultCancelled();

                break;
            case 102:
                if (resultCode == RESULT_OK) {
                    Uri imageUri = data.getData();
                    try {
                        int pos = itemList.size() - 1;
                        itemList.remove(pos);
                        Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(),
                                imageUri);
                        bitmap = getResizedBitmap(bitmap, 1024);
//                        bitmap = rotateImage(bitmap, 90);
                        //        captureImageMerchandisingArrayListList.remove(captureImageMerchandisingArrayListList.size() - 1);
                        CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                        model.setImage(bitmap);
                        itemList.add(model);

                        Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                                R.drawable.ic_attach_image);
                        CaptureImageAssetTrackingArrayList model1 = new CaptureImageAssetTrackingArrayList();
                        model1.setImage(icon);
                        itemList.add(model1);
                        btnSubmit.setVisibility(View.VISIBLE);

                        captureImageAssetTrackingDetailAdapter.notifyDataSetChanged();
//
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                setResultCancelled();

                break;
            default:
                setResultCancelled();
        }
    }


    @Override
    public void captureImage() {
        AskPermission();
    }

    @Override
    public void showImage(int pos) {
        ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
        Bundle bundle = new Bundle();
        CaptureImageAssetTrackingArrayList list = itemList.get(pos);
        Bitmap imageBitmap = list.getImage();
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] byteArray = stream.toByteArray();
        bundle.putByteArray("image", byteArray);
        showImageDialogFragment.setArguments(bundle);
        showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
    }

    @Override
    public void deleteImage(int pos) {
        itemList.remove(pos);
        btnSubmit.setVisibility(View.VISIBLE);
        captureImageAssetTrackingDetailAdapter.notifyDataSetChanged();
    }

    public void saveData() {
        int pos = itemList.size() - 1;
        itemList.remove(pos);
        CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
        ImageDataModel model1 = new ImageDataModel();
        String uniqeid=LoginSharedPref.getRouteId()+customerId+DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);

        for (int i = 0; i < itemList.size(); i++) {
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            itemList.get(i).getImage().compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();

            model.setCooler_ID("0");//etId.getText().toString().trim());
            model.setCooler_Name(etName.getText().toString().trim());
            //model.setReason(spReasonList.get(i).getId());
            model.setReason(spReasonList.get(reason.getSelectedItemPosition()).getId());
//            model.setReason(spReasonList.get(reason.getSelectedItemPosition()).getId());
            model.setTransaction_id(transaction_id);
            model1.setTransactionId(transaction_id);
            model.setCus_id(customerId);
            model1.setCusId(customerId);
            //model.setAsc_id(id);
            model.setAsc_id(spinnerAreaList.get(spinnerAreaType.getSelectedItemPosition()).getId());
            model.setAsset_typeName(spinnerAreaList.get(spinnerAreaType.getSelectedItemPosition()).getName());

            //model1.setAst_type_id(id);
//            String img = new String(byteArray, StandardCharsets.UTF_8);
            model.setImages(byteArray);
            model1.setImage(byteArray);
            model.setRemark(etRemark.getText().toString().trim());
            model.setAst_unique_id(uniqeid);
            model.setStartDay(String.valueOf(startDateTv.getText()));
            model.setEndDay(String.valueOf(endDateTv.getText()));
            AssetTrackingDetailsTableAdapter.insertAllCustomerRequest(model);
           // ImageTableAdapter.insertAllCaptureImage(model1);
            //finish();

        }
        if(itemList.size()==0) {
            model.setCooler_ID("");
            model.setCooler_Name(etName.getText().toString().trim());
            //model.setReason(spReasonList.get(i).getId());
            model.setReason(spReasonList.get(reason.getSelectedItemPosition()).getId());
//            model.setReason(spReasonList.get(reason.getSelectedItemPosition()).getId());
            model.setTransaction_id(transaction_id);
            model1.setTransactionId(transaction_id);
            model.setCus_id(customerId);
            model1.setCusId(customerId);
            //model.setAsc_id(id);
            model.setAsc_id(spinnerAreaList.get(spinnerAreaType.getSelectedItemPosition()).getId());
            model.setAsset_typeName(spinnerAreaList.get(spinnerAreaType.getSelectedItemPosition()).getName());

            //model1.setAst_type_id(id);
//            String img = new String(byteArray, StandardCharsets.UTF_8);
            model.setImages(null);
            model1.setImage(null);
            model.setRemark(etRemark.getText().toString().trim());
            model.setAst_unique_id(uniqeid);
            model.setStartDay(String.valueOf(startDateTv.getText()));
            model.setEndDay(String.valueOf(endDateTv.getText()));
            AssetTrackingDetailsTableAdapter.insertAllCustomerRequest(model);

        }
//        imageUploadDocumentlatestAssetdetailsinsert();
//        Toast.makeText(this, "Asset details Inserted ", Toast.LENGTH_SHORT).show();
        finish();


    }


    private void Alert(String response) {
        if (alertFlag) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle(this.getResources().getString(R.string.alert));
            builder.setMessage(response);
            builder.setCancelable(true);
            builder.setNegativeButton(this.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    dialog.cancel();
                }
            });
            builder.setPositiveButton(this.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    // callAllOfflineData();
                }
            });
            AlertDialog alert = builder.create();
            alert.show();
        }
    }

    public void imageUploadDocumentlatestAssetdetailsinsert() {
        ArrayList<ImageDataModel> imageData = AssetTrackingDetailsTableAdapter.getAllListByImageNotUploadedNew();
        if (imageData.size() != 0) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.show();
            }
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            byte[] byteArray;
            if (imageData.get(0).getImage() != null && imageData.get(0).getImage().length > 0) {
                String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
                byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
            }else {
                byteArray = new byte[0];

            }
            SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
            Calendar toCalendar = Calendar.getInstance();
            String date = dateFormat.format(toCalendar.getTime());

            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + InsAsstAddPHP,
                    new Response.Listener<NetworkResponse>() {
                        @Override
                        public void onResponse(NetworkResponse response) {
                            rQueue.getCache().clear();
                            String resultResponse = new String(response.data);

                            if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                if ((isFinishing()) && progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Alert(resultResponse);
                            } else {


                                if ((isFinishing()) && progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                if (resultResponse.contains("Success")) {
                                    //AssetTrackingDetailsTableAdapter.updateUploadStatusRemove("Y", Integer.valueOf(imageData.get(0).getId()));
                                    AssetTrackingDetailsTableAdapter.updateUploadImgStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                    imageUploadDocumentlatestAssetdetailsinsert();
                                }
                                else{
                                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.upload_failed), Toast.LENGTH_SHORT).show();
                                }
                            }

                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            if ((isFinishing()) && progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(error.getLocalizedMessage());
                        }
                    }) {

                @Override
                protected Map<String, String> getParams() throws AuthFailureError {
                    Map<String, String> params = new HashMap<>();
                    params.put("AssetTypeID", spinnerAreaList.get(spinnerAreaType.getSelectedItemPosition()).getId());
                    params.put("SerialNo", "0");
                    params.put("AssetName", etName.getText().toString().trim());
                    params.put("ReasonID",spReasonList.get(reason.getSelectedItemPosition()).getId());
                    params.put("Remarks", etRemark.getText().toString().trim());
                    params.put("UdpID", StartEndDayProcessSharedPref.getUdpId());
                    params.put("CusID", customerId);
                    params.put("AssetUniqueID", imageData.get(0).getAst_unique_id());
                    params.put("UserID", LoginSharedPref.getUsrId());
                    params.put("rotID", LoginSharedPref.getRouteId());
                    params.put("cse_ID", "0");
                    params.put("CompanyCode", LoginSharedPref.getRotCompanyCode());

                    return params;
                }

                @Override
                protected Map<String, DataPart> getByteData() {
                    Map<String, DataPart> params = new HashMap<>();
//                    String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
//                    byte[] byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                    //Log.d("bytearray1", String.valueOf(byteArray));
                    params.put("img", new DataPart("imgCapture"+date+".jpg", byteArray));//imageData.get(0).getImage()
                    return params;
                }
            };

            volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                    0,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            rQueue = Volley.newRequestQueue(this);
            rQueue.add(volleyMultipartRequest);

//            String imgBase64 = Base64.encodeToString(list.get(0).getImage(), Base64.DEFAULT);
//            new CustomVolleyRequest.Builder()
//                    .with(context)
//                    .setUrl(URL + uploadImagePHP)
//                    .setKeys(uploadImageRequestKeys)
//                    .setValues(new String[]{imgBase64, LoginSharedPref.getUserId(), StartEndProcessSharedPref.getDphId(),
//                            list.get(0).getCusId(), context.getString(R.string.datakey)})
//                    .setTag(uploadImageTag)
//                    .setListener(this)
//                    .setSupplementary(list.get(0).getId())
//                    .setLogfile(true)
//                    .start();

        } else {

            Toast.makeText(this, getResources().getString(R.string.asset_details_inserted), Toast.LENGTH_SHORT).show();

            finish();

//            new CustomAlertDialog.Builder()
//                    .with(this)
//                    .setTitle("")
//                    .setDescription(getResources().getString(R.string.Images_Uploaded_Successfully))
//                    .setPositiveButtonText(getResources().getString(R.string.ok))
//                    .isCancelable(false)
//                    .setListener(this)
//                    .setTag("uploadsuccess")
//                    .show();


        }
    }
    public byte[] base64ToByteArray(String base64Data) {
        return Base64.decode(base64Data, Base64.DEFAULT);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("save")) {
            saveData();

        }
        if (String.valueOf(tag).equals("uploadsuccess")) {

            finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.updateAssetTrackingTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if ((isFinishing()) && progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }

                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.updateAssetTrackingPHP, null);
                } else {
                    try {
                        if ((isFinishing()) && progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.updateAssetTrackingJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
                                Toast.makeText(getApplicationContext(), getResources().getString(R.string.asset_details_inserted), Toast.LENGTH_SHORT).show();

                            } else {
                                showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                            }
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.updateAssetTrackingPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case AllAssetTypeTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
//                    assetType();
                } else {
                    try {
                        assetTypeList.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.AllAssetTypeJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            ClosedRequestModel model = new ClosedRequestModel();
                            model.setAsset_typeId(res[i][0]);
                            model.setAsset_typeCode(res[i][1]);
                            if(languageManager.getLang().equals("en"))
                                model.setAsset_typeName(res[i][2]);
                            else
                                model.setAsset_typeName(res[i][3]);
                            assetTypeList.add(model);
                            setAreaType(assetTypeList);
                        }

//                    assetType();
//                    assetSerialNumber(assetTypeId);
                        captureImageAssetTrackingDetailAdapter.notifyDataSetChanged();
                        progressBar.dismiss();
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.AllAssetTypePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case updateAssetTrackingTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "updateAssetTrackingTag", null);
                if ((isFinishing()) && progressBar != null && progressBar.isShowing()) {
                    progressBar.setCancelable(true);
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.updateAssetTrackingPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }

            }
            break;
            case AllAssetTypeTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "AllAssetTypeTag", null);
                if ((isFinishing()) && progressBar != null && progressBar.isShowing()) {
                    progressBar.setCancelable(true);
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.AllAssetTypePHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }

            }
            break;
        }
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
}