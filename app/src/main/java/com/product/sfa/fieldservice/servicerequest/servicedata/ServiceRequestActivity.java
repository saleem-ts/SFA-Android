package com.product.sfa.fieldservice.servicerequest.servicedata;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsServiceRequestPHP;
import static com.product.sfa.utils.volley.Constants.lastThirtyHeaderAPJson;


import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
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
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.BuildConfig;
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

import com.product.sfa.fieldservice.assettracking.assettrackingdetail.CaptureImageAssetTrackingDetailAdapter;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.ServiceRequestHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerComplaintsTypeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerCoolersTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ImageTableAdapter;

import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.VolleyMultipartRequest;
import com.squareup.picasso.Picasso;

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

public class ServiceRequestActivity extends AppCompact implements CustomerRequestImageListener,CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {



    TextView tvAsset, tvAssetNames,tvActivityTitle, tvAssetCode,tv_code_value2, tvAssetValue, tvPlanogram, tvComplaintType, tvComplaintTypeItems, tvComplaintTitle, tvComplaintTitleItems, tvComment, tvCommentDetails, tvCurrentImage,tvMessage;
    ImageView ivPlanogram, ivCurrent;
    Button btnSubmit;
    CardView cvSearch, cvSearch2, cvSearch3, cvSearch4, cvSearch5;
    RelativeLayout rlBack;
    Boolean alertFlag = false;
    private Spinner spinnerCategories, spinnerCompalaintType,spinnerCompalaint;
    ArrayList<SpinnerDataModel> spinnerCategoriesList, spinnerCategories2List,spinnerCategories3List;
    SpinnerAdapter SpinnerCategoriesListAdapter, SpinnerCategories2ListAdapter,SpinnerCategories3ListAdapter;
    CaptureImageAssetTrackingDetailAdapter captureImageAssetTrackingDetailAdapter;
    private Spinner spinnerCat, spinnerSubCat, spinnerAreaType;
    ArrayList<SpinnerDataModel> spinnerComplaintTypeList, spinnerComplaintList, spinnerAreaList;
    private ArrayList<CaptureImageAssetTrackingArrayList> itemList = new ArrayList<>();
    SpinnerAdapter spinnerComplaintTypeAdapter, spinnerComplaintAdapter, spinnerAreaAdapter;
    RecyclerView rv_imageTaken;
    RecyclerView.LayoutManager layoutManager;
    String currentPhotoPath = "",  customerId, transaction_id,asset_code,planogram, asset_id;
    EditText et_comment_details, tv_comp_tile, et_complaint_title;
    ProgressBar progressBar;
    private RequestQueue rQueue;
    String sPos;
    int spPos, spPosimg;
    String asset_type_id,customer_id,asset_type_id_name, transaction_id_backup, customer_code, customer_name,transaction_count,customer_arabic ;
    LanguageManager languageManager;


    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customerId = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            asset_code = getIntent().getStringExtra("asset_code");
            asset_type_id_name = getIntent().getStringExtra("asset_type_id_name");
            asset_type_id = getIntent().getStringExtra("asset_type_id");
            planogram = getIntent().getStringExtra("planogram");
            asset_id = getIntent().getStringExtra("asset_id");
            customer_code = getIntent().getStringExtra("customer_code");
            customer_name = getIntent().getStringExtra("customer_name");
            transaction_count = getIntent().getStringExtra("transaction_count");
            transaction_id_backup = getIntent().getStringExtra("transaction_id");
            customer_arabic = getIntent().getStringExtra("customer_arabic");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_service_request);
            CustomerCoolersTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            ImageTableAdapter.init(this);
            CustomerComplaintsTableAdapter.init(this);
            ServiceRequestHeaderTableAdapter.init(this);
            CustomerComplaintsTypeTableAdapter.init(this);
            Log.d("sample","first 1" );
//            Log.d("sample",CustomerTableAdapter.GetServiceReqSequence() );
            getIntentValues();
            cast();
            initValuesToViews();
            listners();
            loadData();
            setAreaType();
            setSpinnerComplaintType();

            setSpinnerComplaint();
            Log.d("sample","two 1" );
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
    }

    private void setAreaType() {
        try {
            spinnerAreaList = new ArrayList<>();
            ArrayList<CategoryDataModel> cateList = CustomerCoolersTableAdapter.getAllAreaType();
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.select_asset));
            spinnerAreaList.add(dataModel);
            for (int i = 0; i < cateList.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cateList.get(i).getId());
                data.setName(cateList.get(i).getName());
                data.setCode(cateList.get(i).getCode());
                data.setImg(cateList.get(i).getImg());
                if(asset_id.equals(cateList.get(i).getId())){
                    spPos = i + 1;
                }

                if(planogram.equals(cateList.get(i).getImg())){
                    spPosimg = i + 1;
                }
                spinnerAreaList.add(data);
            }

            spinnerAreaAdapter = new SpinnerAdapter(ServiceRequestActivity.this, spinnerAreaList);
            spinnerAreaType.setAdapter(spinnerAreaAdapter);
            spinnerAreaType.setSelection((spPos));
            spinnerAreaType.setSelection((spPosimg));
           // tvAssetValue.setText(asset_code);

//            SpinnerDataModel selectedModel = spinnerAreaList.get(spPos);



        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }

    }

    private void cast() {
try {
    View ablView = findViewById(R.id.abl_customer_selection);
    rlBack = ablView.findViewById(R.id.rl_back);
    tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
    tvMessage=findViewById(R.id.tv_warning);
    tvAsset = findViewById(R.id.tv_select_asset);
    tvAssetNames = findViewById(R.id.tv_asset_names);
    tvAssetCode = findViewById(R.id.tv_asset_code);
    tvAssetValue = findViewById(R.id.tv_code_value);
    tv_code_value2 = findViewById(R.id.tv_code_value2);
    tvPlanogram = findViewById(R.id.tv_planogram);
    tvComplaintType = findViewById(R.id.tv_complaint_type);
    tvComplaintTypeItems = findViewById(R.id.tv_complaint_type_items);
    tvComplaintTitle = findViewById(R.id.tv_complaint_title);
    et_complaint_title = findViewById(R.id.et_complaint_title);
    tvComment = findViewById(R.id.tv_comment);
    et_comment_details = findViewById(R.id.et_comment_details);
    tvCurrentImage = findViewById(R.id.tv_current_image);
   // ivPlanogram = findViewById(R.id.iv_image_planogram);
    ivCurrent = findViewById(R.id.iv_image_current);
    btnSubmit = findViewById(R.id.btn_submit);
    cvSearch = findViewById(R.id.cv_search);
    cvSearch2 = findViewById(R.id.cv_search2);
    cvSearch3 = findViewById(R.id.cv_search3);
    cvSearch4 = findViewById(R.id.cv_search_4);
    cvSearch5 = findViewById(R.id.cv_search_5);
    progressBar = new ProgressBar(this);
    ivPlanogram = (ImageView) findViewById(R.id.iv_image_planogram);
    spinnerAreaType = findViewById(R.id.sp_categories);
    spinnerCompalaintType = findViewById(R.id.sp_categories_2);
    spinnerCategoriesList = new ArrayList<>();
    spinnerCategories2List = new ArrayList<>();
    spinnerCategories3List = new ArrayList<>();
    rv_imageTaken = findViewById(R.id.rv_imageTaken);
    layoutManager = new GridLayoutManager(this, 4);
    rv_imageTaken.setLayoutManager(layoutManager);
    rv_imageTaken.setAdapter(captureImageAssetTrackingDetailAdapter);
    captureImageAssetTrackingDetailAdapter = new CaptureImageAssetTrackingDetailAdapter(itemList, this, "");
    rv_imageTaken.setAdapter(captureImageAssetTrackingDetailAdapter);
    languageManager=new LanguageManager(this);
}
catch (Exception e){
    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
}

    }

    private void initValuesToViews(){

        tvActivityTitle.setText(getResources().getString(R.string.Service_Requests));
        tvMessage.setText(getResources().getString(R.string.if_this_asset_is_removed_from_this_customer));
        tvAssetValue.setText(asset_code);
        tvAssetNames.setText(asset_type_id_name);
     //   ivPlanogram.setImageBitmap(planogram);
        Picasso.get()
                .load(planogram)
                //  .placeholder(R.drawable.actionhistory) // Your dummy image...
                .into(ivPlanogram, new com.squareup.picasso.Callback() {
                    @Override
                    public void onSuccess() {
                        // Image is loaded successfully...
                    }

                    @Override
                    public void onError(Exception e) {
                        //   ivItem.setImageResource(R.drawable.calendar2);
                    }

                });
    }

    private void setSpinnerComplaintType() {
        try {
            spinnerComplaintTypeList = new ArrayList<>();
            ArrayList<CategoryDataModel> cateList = CustomerComplaintsTypeTableAdapter.getAllAreaType();
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.complaint_type));
            spinnerComplaintTypeList.add(dataModel);
            for (int i = 0; i < cateList.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cateList.get(i).getId());
                if(languageManager.getLang().equals("en"))
                data.setName(cateList.get(i).getName());
                else
                    data.setName(cateList.get(i).getCatArabicName());

                spinnerComplaintTypeList.add(data);
            }

            spinnerComplaintTypeAdapter = new SpinnerAdapter(ServiceRequestActivity.this, spinnerComplaintTypeList);
            spinnerCompalaintType.setAdapter(spinnerComplaintTypeAdapter);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
    }

    private void setSpinnerComplaint() {
//        try {
//            spinnerComplaintList = new ArrayList<>();
//            ArrayList<CategoryDataModel> cateList = CustomerComplaintsTableAdapter.getAllAreaType();
//            SpinnerDataModel dataModel = new SpinnerDataModel();
//            dataModel.setId("0");
//            dataModel.setName("Select Complaint");
//            spinnerComplaintList.add(dataModel);
//            for (int i = 0; i < cateList.size(); i++) {
//                SpinnerDataModel data = new SpinnerDataModel();
//                data.setId(cateList.get(i).getId());
//                data.setName(cateList.get(i).getName());
//                spinnerComplaintList.add(data);
//            }
//
//            spinnerComplaintAdapter = new SpinnerAdapter(ServiceRequestActivity.this, spinnerComplaintList);
//            spinnerCompalaint.setAdapter(spinnerComplaintAdapter);
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }
    }
    private void customAlert(String desc) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(getString(R.string.alert))
                .setDescription(desc)
                .setPositiveButtonText(getString(R.string.ok))
                .isCancelable(true)
                .setListener(ServiceRequestActivity.this)
                .setTag("Mandatory")
                .show();
    }

    private boolean checkIdDataFilled() {

        int requestType = spinnerAreaType.getSelectedItemPosition();
        String reqTypeID = spinnerAreaList.get(requestType).getId();


        int complaintype = spinnerCompalaintType.getSelectedItemPosition();
        String complainttypeid = spinnerComplaintTypeList.get(complaintype).getId();


        if (reqTypeID.equals("0")) {
            customAlert(getResources().getString(R.string.please_select_asset_type));
            return false;
        }

        if (complainttypeid.equals("0")) {
            customAlert(getResources().getString(R.string.please_select_complaint_type));
            return false;
        }
        if (et_complaint_title.getText().toString().equals("")) {
            customAlert(getResources().getString(R.string.please_enter_complaint_title));
            return false;
        }

        else if (et_comment_details.getText().toString().equals("")) {
            customAlert(getResources().getString(R.string.please_enter_comment));
            return false;
        }
        else {
            return true;
        }
    }


    @Override
    public void onBackPressed() {
//        Intent intent = new Intent(this, AssetListServiceRequestActivity.class);
//        intent.putExtra("customer_id", customerId);
//        intent.putExtra("transaction_id", transaction_id);
//        intent.putExtra("customer_code", customer_code);
//        intent.putExtra("customer_name", customer_name);
//        intent.putExtra("transaction_count", transaction_count);
//        intent.putExtra("customer_arabic", customer_arabic);
//        startActivity(intent);
        finish();
    }

    private void listners() {
        try {

            rlBack.setOnClickListener(view -> {
//                Intent intent = new Intent(this, AssetListServiceRequestActivity.class);
//                intent.putExtra("customer_id", customerId);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("customer_code", customer_code);
//                intent.putExtra("customer_name", customer_name);
//                intent.putExtra("transaction_count", transaction_count);
//                intent.putExtra("customer_arabic", customer_arabic);
//                startActivity(intent);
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
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }



        spinnerAreaType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                // Get the selected SpinnerDataModel
                SpinnerDataModel selectedModel = spinnerAreaList.get(position);

                // Check if it's not the "Asset Type" item
                if (!selectedModel.getId().equals("0")) {
                    // Set the text in a TextView
                    tvAssetValue.setText(selectedModel.getCode());

                    // Load the image from the URL using Picasso
                    Picasso.get()
                            .load(selectedModel.getImg()) // Assuming getImg() returns the URL as a string
                            .into(ivPlanogram);
                } else {
                    // Set the text in a TextView for the "Asset Type" item
                    tvAssetValue.setText(selectedModel.getCode());
                    Picasso.get()
                            .load(selectedModel.getImg()) // Assuming getImg() returns the URL as a string
                            .into(ivPlanogram);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // Do nothing here if not needed
            }
        });


    }

    private void loadData() {
        try {


            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                    R.drawable.ic_attach_image);
            CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
            model.setImage(icon);
            itemList.add(model);
            captureImageAssetTrackingDetailAdapter.notifyDataSetChanged();
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }

    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("save")) {
            saveData();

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
//        switch (String.valueOf(tag)) {
//            case Constants.InsServiceRequestTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
//
//                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
//                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsServiceRequestPHP, null);
//                } else {
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
//                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsServiceRequestJson, Constants.JSON_ARRAY_RESULT);
//                    if (res.length > 0) {
//                        if (res[0][1].contains("Success")) {
//                            Toast.makeText(getApplicationContext(), "Service Request inserted", Toast.LENGTH_SHORT).show();
//
//                        } else {
//
//
//                            showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
//                        }
//                    }
//                }
//            }
//            break;
//        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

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
//                        BuildConfig.APPLICATION_ID + ".fileprovider",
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

//    public void imageUploadDocumentlatest() {
//        try {
//            ArrayList<ImageDataModel> imageData = ImageTableAdapter.getAllListByImageNotUploaded();
//            if (imageData.size() != 0) {
//
//                SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
//                Calendar toCalendar = Calendar.getInstance();
//                String date = dateFormat.format(toCalendar.getTime());
//
//                VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, UAT_URL + DocumentUploadPHP,
//                        new Response.Listener<NetworkResponse>() {
//                            @Override
//                            public void onResponse(NetworkResponse response) {
//                                rQueue.getCache().clear();
//                                String resultResponse = new String(response.data);
//                                try {
//                                    if (resultResponse.contains(Constants.JSON_NO_DATA)) {
//                                        if (progressBar.isShowing()) {
//                                            progressBar.dismiss();
//                                        }
//                                        ImageTableAdapter.updateErrorUploadStatus("Y", Integer.valueOf(imageData.get(0).getId()));
//                                        imageUploadDeliveryNote();
////                            Alert(resultResponse);
//                                    } else {
//                                        ImageTableAdapter.updateUploadStatus("Y", resultResponse, Integer.valueOf(imageData.get(0).getId()));
//                                        imageUploadDocumentlatest();
//                                    }
//                                } catch (Exception e) {
//                                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//                                }
//                            }
//
//                        },
//                        new Response.ErrorListener() {
//                            @Override
//                            public void onErrorResponse(VolleyError error) {
//                                if (progressBar.isShowing()) {
//                                    progressBar.dismiss();
//                                }
//                                Alert(error.getLocalizedMessage());
//                            }
//                        }) {
//
//                    @Override
//                    protected Map<String, String> getParams() throws AuthFailureError {
//                        Map<String, String> params = new HashMap<>();
//                        params.put("Mode", "DL");
//                        params.put("InvoiceID", imageData.get(0).getDln_id());
//                        params.put("UserID", LoginSharedPref.getUsrId());
//                        params.put("AttachType", "Stamped");
//                        return params;
//                    }
//
//                    @Override
//                    protected Map<String, DataPart> getByteData() {
//                        Map<String, DataPart> params = new HashMap<>();
//                        String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
//                        byte[] byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
//                        //Log.d("bytearray1", String.valueOf(byteArray));
//                        params.put("img", new DataPart("imgCapture" + date + ".jpg", byteArray));//imageData.get(0).getImage()
//                        return params;
//                    }
//                };
//
//                volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
//                        0,
//                        DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
//                        DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
//                rQueue = Volley.newRequestQueue(context);
//                rQueue.add(volleyMultipartRequest);
//
////            String imgBase64 = Base64.encodeToString(list.get(0).getImage(), Base64.DEFAULT);
////            new CustomVolleyRequest.Builder()
////                    .with(context)
////                    .setUrl(URL + uploadImagePHP)
////                    .setKeys(uploadImageRequestKeys)
////                    .setValues(new String[]{imgBase64, LoginSharedPref.getUserId(), StartEndProcessSharedPref.getDphId(),
////                            list.get(0).getCusId(), context.getString(R.string.datakey)})
////                    .setTag(uploadImageTag)
////                    .setListener(this)
////                    .setSupplementary(list.get(0).getId())
////                    .setLogfile(true)
////                    .start();
//
//            } else {
//                imageUploadDeliveryNote();
//            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//        }
//    }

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

                }
            });
            AlertDialog alert = builder.create();
            alert.show();
        }
    }

    public byte[] base64ToByteArray(String base64Data) {
        return Base64.decode(base64Data, Base64.DEFAULT);
    }

    public void imageUploadDocumentServiceRequestlatest() {

        //String etRemark = (et_comment_details.getText().toString().trim());
        try {
            ArrayList<ImageDataModel> imageData = ServiceRequestHeaderTableAdapter.getAllListByImageNotUploaded();
            if (imageData.size() != 0) {

                SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
                Calendar toCalendar = Calendar.getInstance();
                String date = dateFormat.format(toCalendar.getTime());

                VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + InsServiceRequestPHP,
                        new Response.Listener<NetworkResponse>() {
                            @Override
                            public void onResponse(NetworkResponse response) {
                                rQueue.getCache().clear();
                                String resultResponse = new String(response.data);
                                try {
                                    if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                        if (progressBar.isShowing()) {
                                            progressBar.dismiss();
                                        }
                                        Alert(resultResponse);
                                    } else {
                                        ServiceRequestHeaderTableAdapter.updateImageStatus( String.valueOf(imageData.get(0).getId()));
                                        imageUploadDocumentServiceRequestlatest();
                                    }
                                } catch (Exception e) {
                                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
                                }
                            }

                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Alert(error.getLocalizedMessage());
                            }
                        }) {

                    @Override
                    protected Map<String, String> getParams() throws AuthFailureError {
                        Map<String, String> params = new HashMap<>();
                        params.put("AssetID", imageData.get(0).getAst_type_id());
                        params.put("ComplaintID", imageData.get(0).getComplaint_type());
                        params.put("Remarks", imageData.get(0).getRemark());
                        params.put("cusID", imageData.get(0).getCusId());
                        params.put("udpID",StartEndDayProcessSharedPref.getUdpId());
                        params.put("cseID", "2");
                        params.put("RequestCode", imageData.get(0).getSeq_no());
                        params.put("ComplaintTitle", imageData.get(0).getComplaint_title());
                        params.put("CompanyCode", LoginSharedPref.getRotCompanyCode());
                        return params;
                    }

                    @Override
                    protected Map<String, DataPart> getByteData() {
                        Map<String, DataPart> params = new HashMap<>();
                        String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
                        byte[] byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                        //Log.d("bytearray1", String.valueOf(byteArray));
                        params.put("img", new DataPart("imgCapture" + date + ".jpg", byteArray));//imageData.get(0).getImage()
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
                // imageUploadDeliveryNote();
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
    }


    public void saveData() {
        int pos = itemList.size() - 1;
        itemList.remove(pos);
//        String serviceReqNumber = RouteTableAdapter.GetServiceReqSequence();
//        String serviceReqNumber = CustomerTableAdapter.GetServiceReqSequence();
        String serviceReqNumber = CustomerTableAdapter.GetServiceReqSequenceByCusId(customerId);
        String cusCode = CustomerTableAdapter.getCustomerCode(customerId);
        String serviceReqId = "SR_"+LoginSharedPref.getRouteCode()+cusCode + "_" + serviceReqNumber ;
        CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
        for (int i = 0; i < itemList.size(); i++) {
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            itemList.get(i).getImage().compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();

            model.setTransaction_id(transaction_id);
            model.setCus_id(customerId);
            model.setImages(byteArray);
            model.setAsset_type(asset_type_id);
            model.setAsset_Code(tvAssetValue.getText().toString());
            model.setComplaint_title(et_complaint_title.getText().toString().trim());
            model.setRemark(et_comment_details.getText().toString().trim());
            model.setSeq_no(serviceReqId);
            model.setAsc_id(asset_id);
//            model.setAsc_id(asset_id);
            model.setTroubleshoot_id("1,2");
//            model.setComplaint_id("");
            model.setComplaint_type(spinnerComplaintTypeList.get(spinnerCompalaintType.getSelectedItemPosition()).getId());
//            ImageTableAdapter.insertAllCaptureImage(model);
            ServiceRequestHeaderTableAdapter.insertAllCustomerRequest(model);

        }
        if(itemList.size()==0)
        {

            model.setTransaction_id(transaction_id);
            model.setCus_id(customerId);
            model.setImages(null);
            model.setAsset_type(asset_type_id);
            model.setAsc_id(asset_id);
            model.setAsset_Code(tvAssetValue.getText().toString());
            model.setComplaint_title(et_complaint_title.getText().toString().trim());
            model.setRemark(et_comment_details.getText().toString().trim());
            model.setSeq_no(serviceReqId);
            model.setTroubleshoot_id("1,2");
//            model.setComplaint_id("");
            model.setComplaint_type(spinnerComplaintTypeList.get(spinnerCompalaintType.getSelectedItemPosition()).getId());
//            ImageTableAdapter.insertAllCaptureImage(model);
            ServiceRequestHeaderTableAdapter.insertAllCustomerRequest(model);
        }



     //   RouteTableAdapter.UpdateServiceReqSequence();
        CustomerTableAdapter.UpdateServiceReqSequence();
//        Intent intent = new Intent(ServiceRequestActivity.this, ServiceRequestHeaderActivity.class);
//        intent.putExtra("customer_id",customerId);
//        intent.putExtra("transaction_id",transaction_id);
//        intent.putExtra("customer_id", customerId);
//        intent.putExtra("transaction_id", transaction_id);
//        intent.putExtra("customer_code", customer_code);
//        intent.putExtra("customer_name", customer_name);
//        intent.putExtra("transaction_count", transaction_count);
//        intent.putExtra("customer_arabic", customer_arabic);
//        startActivity(intent);
//        startActivity(intent);
        finish();

        //  imageUploadDocumentlatest();


        Toast.makeText(this, getResources().getString(R.string.asset_details_inserted), Toast.LENGTH_SHORT).show();

    }

}