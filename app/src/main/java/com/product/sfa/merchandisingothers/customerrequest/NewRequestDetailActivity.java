package com.product.sfa.merchandisingothers.customerrequest;

import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.BuildConfig;
import com.product.sfa.R;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.ImageNewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTypeAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class NewRequestDetailActivity extends AppCompact implements CustomerRequestImageListener,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    View inventView;
    TextView tvActivityTitle;;
    RelativeLayout rl_back;
    EditText etRemark;
    TextView tvConfirm;
    Spinner spRequest;
    String fromPage;
    NewRequestImgAdapter imgAdapter;
    ArrayList<CaptureImageAssetTrackingArrayList> cusList = new ArrayList<>();
    ArrayList<SpinnerDataModel> spReqTypeArrayList;
    SpinnerAdapter spReqTypeAdapter;

    RecyclerView rv_imageTaken;
    RecyclerView.LayoutManager layoutManager;
    String currentPhotoPath = "";
    String intentFlag, customer_id, transaction_id;
    LanguageManager languageManager;
    Animation fadeInAnimation;

    int[] image = {R.drawable.attach};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ImageNewRequestTableAdapter.init(this);
        NewRequestTableAdapter.init(this);
        NewRequestTypeAdapter.init(this);
        setContentView(R.layout.activity_new_request_detail);
        getIntentValues();
        cast();
        loadData();
        initViewstoValues();
        listners();
    }
    @Override
    public void onBackPressed() {
        finish();
        new CustomAlertDialog.Builder()
                .with(NewRequestDetailActivity.this)
                .setTitle("")
                .setDescription(getString(R.string.do_u_want_to_exit))
                .setPositiveButtonText(getString(R.string.yes))
                .setNegativeButtonText(getString(R.string.no))
                .isCancelable(true)
                .setListener(NewRequestDetailActivity.this)
                .setTag("back")
                .show();

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }
    private void customAlert(String desc) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(getString(R.string.alert))
                .setDescription(desc)
                .setPositiveButtonText(getString(R.string.ok))
                .isCancelable(true)
                .setListener(NewRequestDetailActivity.this)
                .setTag("Mandatory")
                .show();
    }

    private boolean checkIdDataFilled() {

        int requestType = spRequest.getSelectedItemPosition();
        String reqTypeID = spReqTypeArrayList.get(requestType).getId();

        if (reqTypeID.equals("0")) {
            customAlert(getResources().getString(R.string.Select_Request_Type));
            return false;
        }
        else if (etRemark.getText().toString().equals("")) {
            customAlert(getString(R.string.Enter_Remarks));
            return false;
        } else {
            return true;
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
    private void loadData() {
        Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                R.drawable.ic_attach_image);
        CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
        model.setImage(icon);
        cusList.add(model);
        imgAdapter.notifyDataSetChanged();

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
                .isCancelable(true)
                .show();
    }
    private void listners() {
        rl_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
            }
        });
        spRequest.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                spRequest.startAnimation(fadeInAnimation);


            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        }   );

        tvConfirm.setOnClickListener(view -> {
            tvConfirm.startAnimation(fadeInAnimation);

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

    }

    private void initViewstoValues() {
        tvActivityTitle.setText(getResources().getString(R.string.New_Request));
        setSpinnerReqType();
    }

    private void cast() {
        inventView =findViewById(R.id.abl_customer_selection);
        tvActivityTitle =inventView.findViewById(R.id.tv_activity_title);
        rl_back =inventView.findViewById(R.id.rl_back);
        spRequest =findViewById(R.id.sp_Request);
        rv_imageTaken =findViewById(R.id.rv_imageTaken);
        layoutManager = new GridLayoutManager(this, 4);
        rv_imageTaken.setLayoutManager(layoutManager);
        rv_imageTaken.setAdapter(imgAdapter);
        etRemark =findViewById(R.id.et_notes_capture);
        tvConfirm =findViewById(R.id.tv_Submit);
        spReqTypeArrayList = new ArrayList<>();
        cusList = new ArrayList<>();
        imgAdapter = new NewRequestImgAdapter(cusList, this);
        rv_imageTaken.setAdapter(imgAdapter);
        languageManager= new LanguageManager(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);




    }

    private void setSpinnerReqType() {
        spReqTypeArrayList = new ArrayList<>();
        SpinnerDataModel model1 = new SpinnerDataModel();
        model1.setName(getResources().getString(R.string.Select_Request));
        model1.setId("0");
        spReqTypeArrayList.add(model1);
        ArrayList<CaptureImageAssetTrackingArrayList> data = NewRequestTypeAdapter.getAllReqTypes();
        for (int i = 0; i < data.size(); i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setId(data.get(i).getID());
            if (languageManager.getLang().equals("en")){
                model.setName(data.get(i).getName());}
            else {
                model.setName(data.get(i).getReqTypeArabic());
            }

            spReqTypeArrayList.add(model);
        }

        spReqTypeAdapter = new SpinnerAdapter(NewRequestDetailActivity .this, spReqTypeArrayList);
        spRequest.setAdapter(spReqTypeAdapter);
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
                        int pos = cusList.size() - 1;
                        cusList.remove(pos);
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
//                                myBitmap = rotateImage(myBitmap, 90);
                        CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
//                                model.setImage(myBitmap);
                        model.setImage(rotatedBitmap);
                        cusList.add(model);
                        Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                                R.drawable.ic_attach_image);
                        CaptureImageAssetTrackingArrayList model1 = new CaptureImageAssetTrackingArrayList();
                        model1.setImage(icon);
                        cusList.add(model1);
                        tvConfirm.setVisibility(View.VISIBLE);

                        imgAdapter.notifyDataSetChanged();
                    }

                }
                setResultCancelled();

                break;
            case 102:
                if (resultCode == RESULT_OK) {
                    Uri imageUri = data.getData();
                    try {
                        int pos = cusList.size() - 1;
                        cusList.remove(pos);
                        Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(),
                                imageUri);
                        bitmap = getResizedBitmap(bitmap, 1024);
//                        bitmap = rotateImage(bitmap, 90);
                        //        captureImageMerchandisingArrayListList.remove(captureImageMerchandisingArrayListList.size() - 1);
                        CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                        model.setImage(bitmap);
                        cusList.add(model);

                        Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                                R.drawable.ic_attach_image);
                        CaptureImageAssetTrackingArrayList model1 = new CaptureImageAssetTrackingArrayList();
                        model1.setImage(icon);
                        cusList.add(model1);
                        tvConfirm.setVisibility(View.VISIBLE);

                        imgAdapter.notifyDataSetChanged();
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
        CaptureImageAssetTrackingArrayList list = cusList.get(pos);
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
        cusList.remove(pos);
        tvConfirm.setVisibility(View.VISIBLE);
        imgAdapter.notifyDataSetChanged();
    }


    public void saveData() {
        int pos = cusList.size() - 1;
        cusList.remove(pos);
        String HeaderId = ("REQ" + DateTimeUtils.getCurrentDateTimeFromFormat((DateTimeModel.DD_MM_YY_HH_MM_SS)));

        for (int i = 0; i < cusList.size(); i++) {
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            cusList.get(i).getImage().compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();
            ImageDataModel model = new ImageDataModel();
            model.setTransactionId(transaction_id);
            model.setReqTransID(HeaderId);
            int posReqID = spRequest.getSelectedItemPosition();
            model.setReq_ID(spReqTypeArrayList.get(posReqID).getId());
            model.setCusId(customer_id);
            model.setImage(byteArray);
            // model.setFlag(intentFlag);

            ImageNewRequestTableAdapter.insertAllCaptureImage(model,HeaderId);

        }

        CustomerRequestDataModel model = new CustomerRequestDataModel();
        int posReqID = spRequest.getSelectedItemPosition();
        model.setReq_ID(spReqTypeArrayList.get(posReqID).getId());
        int posReqName = spRequest.getSelectedItemPosition();
        model.setReq_Name(spReqTypeArrayList.get(posReqName).getName());
        model.setCustId(customer_id);
        model.setTransactionId(transaction_id);
        model.setReqTransID(HeaderId);

        // model.setReq_ID(spRequest);
        model.setRemark(etRemark.getText().toString().trim());
        // model.setFlag(intentFlag);
        NewRequestTableAdapter.insertAllCustomerRequest(model,HeaderId);
        Toast.makeText(this, getResources().getString(R.string.Request_Saved_Successfully), Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("save")) {
            saveData();

        } else if (String.valueOf(tag).equals("success")) {
            finish();
        }  else if (String.valueOf(tag).equals("back")) {
            finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("save")) {

        }
        else if (String.valueOf(tag).equals("back")) {
            finish();
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}
