package com.product.sfa.merchandisingothers.tasks.taskdetails;

import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;
import com.product.sfa.BuildConfig;
import com.product.sfa.R;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompletedTaskTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerTasksTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompleteTasksDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerTasksDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TaskDetailActivity extends AppCompact implements
        CustomAlertDialog.OnAlertButtonClickListeners{

    String customerOperationPage = "customerOperation";
    private ImageView ivBack;
    private TextView tvActivityTitle;
    String customer_id,transaction_id,fromPage,cst_id;
    Boolean isEdit;
    TextView tvName,tvTaskNumber,tvCreateDate,tvDueDate,tvDescription;
    ArrayList<CustomerTasksDataModel> dataModel = new ArrayList<>();
    ArrayList<CompleteTasksDataModel> completeTasksDataModels = new ArrayList<>();
    String isImageTaken = "N";
    ImageView iv_planogram, iv_current_img, iv_img_capture,iv_delete;
    private Target mTarget;
    Bitmap imageBitmap, planogramBitmap;
    String captureTime;
    CardView cvSubmit;
    EditText etRemark;
    LanguageManager languageManager;
    RelativeLayout rlBack;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CustomerTasksTableAdapter.init(this);
        CompletedTaskTableAdapter.init(this);
        BrandTableAdapter.init(this);
        setContentView(R.layout.activity_task_detail);

        getIntentValues();
        cast();
        loadData();
        initValueToView();
        action();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }
    @Override
    public void onBackPressed() {
        if(fromPage.equals(customerOperationPage)){
            showAlertDialog(getString(R.string.alert), getString(R.string.do_u_want_to_exit), getString(R.string.yes), getString(R.string.no), "back");
        }else{
            finish();
        }

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            fromPage = getIntent().getStringExtra("fromPage");
            transaction_id = getIntent().getStringExtra("transaction_id");
            cst_id = getIntent().getStringExtra("cst_id");
            isEdit = getIntent().getBooleanExtra("isEdit", false);

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        fromPage = savedInstanceState.getString("fromPage");
        transaction_id = savedInstanceState.getString("transaction_id");
        cst_id = savedInstanceState.getString("cst_id");
        isEdit = savedInstanceState.getBoolean("isEdit");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("fromPage", fromPage);
        outState.putString("transaction_id", transaction_id);
        outState.putString("cst_id", cst_id);
        outState.putBoolean("isEdit", isEdit);
    }

    private void cast() {
        View ablView = findViewById(R.id.abl_task_details);
        ivBack = ablView.findViewById(R.id.iv_back);
        rlBack = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        tvName = findViewById(R.id.tv_task_detail_name_adapter);
        tvTaskNumber = findViewById(R.id.tv_task_detail_task_number_adapter);
        tvCreateDate = findViewById(R.id.tv_task_detail_created_date_adapter);
        tvDueDate = findViewById(R.id.tv_task_detail_due_date_adapter);
        tvDescription = findViewById(R.id.tv_description_task_detail);
        iv_planogram = findViewById(R.id.iv_image_reference);
        iv_current_img = findViewById(R.id.iv_image_attach);
        iv_img_capture = findViewById(R.id.iv_img_capture);
        iv_delete = findViewById(R.id.iv_delete_attach_img);
        cvSubmit = findViewById(R.id.cv_btn_submit_td);
        etRemark = findViewById(R.id.et_remark_td);
        languageManager = new LanguageManager(this);

    }

    private void loadData() {
        dataModel.addAll(CustomerTasksTableAdapter.getSingleTask(cst_id));
        if(isEdit || fromPage.equals("ah")){
            completeTasksDataModels.addAll(CompletedTaskTableAdapter.getSingleTask(transaction_id,cst_id));
        }
        else if(fromPage.equals("ahHome")){
            completeTasksDataModels.addAll(CompletedTaskTableAdapter.getSingleTaskForAhHome(cst_id));
        }
        else if(fromPage.equals("kpi")){
            completeTasksDataModels.addAll(CompletedTaskTableAdapter.getSingleTaskKPI(cst_id));
        }
    }

    private void initValueToView() {
        if (fromPage.equals(customerOperationPage)) {
            tvActivityTitle.setText(getText(R.string.Tasks));
            if (isEdit) {
                iv_img_capture.setVisibility(View.INVISIBLE);
                iv_current_img.setVisibility(View.VISIBLE);
                iv_delete.setVisibility(View.VISIBLE);
            }
        }
        else if(fromPage.equals("kpi")){
            tvActivityTitle.setText(getText(R.string.kpi_Tasks));
            iv_delete.setVisibility(View.INVISIBLE);
            etRemark.setFocusable(false);
            cvSubmit.setVisibility(View.GONE);
            iv_current_img.setVisibility(View.VISIBLE);
            iv_img_capture.setVisibility(View.INVISIBLE);
        }
        else{
            tvActivityTitle.setText(getText(R.string.Ah_Tasks));
            iv_delete.setVisibility(View.INVISIBLE);
            etRemark.setFocusable(false);
            cvSubmit.setVisibility(View.GONE);
            iv_current_img.setVisibility(View.VISIBLE);
            iv_img_capture.setVisibility(View.INVISIBLE);
        }


        if (languageManager.getLang().equals("en")) {
            tvName.setText(BrandTableAdapter.getBrandNameFromID(dataModel.get(0).getCst_brd_ID()));
            tvTaskNumber.setText(dataModel.get(0).getCst_name());

        } else {
            tvName.setText(BrandTableAdapter.getBrandNameArabicFromID(dataModel.get(0).getCst_brd_ID()));
            tvTaskNumber.setText(dataModel.get(0).getCst_name_ar());

        }



//        tvTaskNumber.setText(dataModel.get(0).getCst_name());
        tvDescription.setText(dataModel.get(0).getCst_Desc());

        DateTimeModel dateTimeModel = new DateTimeModel();
        dateTimeModel.setValue(dataModel.get(0).getCreatedDate());
        dateTimeModel.setFromFormat("dd-MMM-yyyy");
        dateTimeModel.setToFormat("dd MMM yyyy");
        tvCreateDate.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel));

        DateTimeModel dateTimeModel2 = new DateTimeModel();
        dateTimeModel2.setValue(dataModel.get(0).getDueDate());
        dateTimeModel2.setFromFormat("dd-MMM-yyyy");
        dateTimeModel2.setToFormat("dd MMM yyyy");
        tvDueDate.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel2));

        mTarget = new Target() {
            @Override
            public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
                planogramBitmap = bitmap;
                iv_planogram.setImageBitmap(bitmap);
            }

            @Override
            public void onBitmapFailed(Exception e, Drawable errorDrawable) {

            }

            @Override
            public void onPrepareLoad(Drawable placeHolderDrawable) {

            }
        };
        Picasso.get().load(dataModel.get(0).getCst_ReferenceImage()).into(mTarget);
        // Picasso.get().load("https://merch.dev-ts.online/uploadFiles/NewClaims/74_1_01.jpg").into(mTarget);

        if (isEdit || fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("kpi")) {
            if (completeTasksDataModels.size() != 0) {
                captureTime = completeTasksDataModels.get(0).getCaptureTime();
                ByteArrayInputStream imageStream = new ByteArrayInputStream(completeTasksDataModels.get(0).getImage());
                Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
                imageBitmap = bitmapImage;
                iv_current_img.setImageBitmap(bitmapImage);
                etRemark.setText(completeTasksDataModels.get(0).getRemark());
                isImageTaken = "Y";
            }
        }

    }


    private void action() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(fromPage.equals(customerOperationPage)){
                    showAlertDialog(getString(R.string.alert), getString(R.string.do_u_want_to_exit), getString(R.string.yes), getString(R.string.no), "back");
                }else{
                    finish();
                }

            }
        });
//        tvActivityTitle.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if(fromPage.equals(customerOperationPage)){
//                    showAlertDialog(getString(R.string.alert), getString(R.string.do_u_want_to_exit), getString(R.string.yes), getString(R.string.no), "back");
//                }else{
//                    finish();
//                }
//
//            }
//        });

        iv_planogram.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(planogramBitmap != null) {
                    ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
                    Bundle bundle = new Bundle();
                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
                    planogramBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                    byte[] byteArray = stream.toByteArray();
                    bundle.putByteArray("image", byteArray);
                    showImageDialogFragment.setArguments(bundle);
                    showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
                }
            }
        });
        iv_img_capture.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AskPermission();
            }
        });
        iv_delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                iv_current_img.setVisibility(View.GONE);
                iv_img_capture.setVisibility(View.VISIBLE);
                iv_delete.setVisibility(View.GONE);
                isImageTaken = "N";
            }
        });
        iv_current_img.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
                Bundle bundle = new Bundle();
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                byte[] byteArray = stream.toByteArray();
                bundle.putByteArray("image", byteArray);
                showImageDialogFragment.setArguments(bundle);
                showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
            }
        });
        cvSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(validating()){
                    showAlertDialog(getString(R.string.alert), getString(R.string.do_u_want_to_exit), getString(R.string.yes), getString(R.string.no), "submit");
                }

            }
        });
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

    private void takeCameraImage() {
        Dexter.withActivity(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {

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
    private void setResultCancelled() {
        Intent intent = new Intent();
        setResult(Activity.RESULT_CANCELED, intent);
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
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date());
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

    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
            case 101: {
                if (resultCode == RESULT_OK) {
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
                        iv_current_img.setVisibility(View.VISIBLE);
                        iv_img_capture.setVisibility(View.GONE);
                        iv_current_img.setImageBitmap(rotatedBitmap);
//                        iv_current_img.setImageBitmap(myBitmap);
                        iv_delete.setVisibility(View.VISIBLE);
//                        imageBitmap = myBitmap;
                        imageBitmap = rotatedBitmap;
                        captureTime = DateTimeUtils.getCurrentDateTimeFromFormat("yyyyMMdd HH:mm:ss");
                        isImageTaken = "Y";
                    }
//                    Bundle extras = data.getExtras();
//                    if (extras != null) {
//                        imageBitmap = (Bitmap) extras.get("data");
//
//                        if (imageBitmap != null) {
//                            isImageTaken = "Y";
//                            iv_current_img.setVisibility(View.VISIBLE);
//                            iv_img_capture.setVisibility(View.GONE);
//                            iv_current_img.setImageBitmap(imageBitmap);
//                            iv_delete.setVisibility(View.VISIBLE);
//
//                            //    ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                            //     imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                            //    byte[] byteArray = stream.toByteArray();
////                            if (isSaveToDB == -1) {
////                                long pKey = CustomerCoolerUpdateTableAdapter.insertCoolerUpdate(
////                                        StartEndProcessSharedPref.getDphId(),
////                                        customerID,
////                                        coolerID,
////                                        "",
////                                        "",
////                                        "",
////                                        byteArray
////                                );
////                                if (pKey != -1) {
////                                    isSaveToDB = pKey;
////                                    fetchUpdatedImageByPkey(isSaveToDB);
////                                }
////                            } else {
////                                long pKey = CustomerCoolerUpdateTableAdapter.updateImage(byteArray, isSaveToDB);
////                                if (pKey != -1) {
////                                    fetchUpdatedImageByPkey(isSaveToDB);
////                                }
////                            }
//                        } else {
//                            setResultCancelled();
//                        }
//                    } else {
//                        setResultCancelled();
//                    }
                } else {
                    setResultCancelled();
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
        }

        if (String.valueOf(tag).equals("submit")) {
            if(isEdit){
                UpdateIntoDB();
            }else{
                InsertIntoDB();
            }


        }


    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }


    public Boolean validating() {
        if(isImageTaken == "N"){
            showAlertDialog(getString(R.string.alert), getString(R.string.Please_add_attach_image), getString(R.string.ok), "", "alert");
            return false;
        }else if(etRemark.getText().length() == 0){
            showAlertDialog(getString(R.string.alert), getString(R.string.Please_enter_remark), getString(R.string.ok), "", "alert");
            return false;
        }
        return true;
    }

    public void InsertIntoDB(){
        CompleteTasksDataModel model = new CompleteTasksDataModel();
        model.setCst_ID(cst_id);
        model.setCst_cus_ID(customer_id);
        model.setTransaction_id(transaction_id);
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] byteArray = stream.toByteArray();
        model.setImage(byteArray);
        model.setCaptureTime(captureTime);
        model.setRemark(etRemark.getText().toString().trim());
        CompletedTaskTableAdapter.insertCompletedTask(model);
        finish();


    }

    public void UpdateIntoDB(){
        CompleteTasksDataModel model = new CompleteTasksDataModel();
        model.setCst_ID(cst_id);
        model.setCst_cus_ID(customer_id);
        model.setTransaction_id(transaction_id);
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] byteArray = stream.toByteArray();
        model.setImage(byteArray);
        model.setCaptureTime(captureTime);
        model.setRemark(etRemark.getText().toString().trim());
        CompletedTaskTableAdapter.updateSingleTask(model);
        finish();


    }
}