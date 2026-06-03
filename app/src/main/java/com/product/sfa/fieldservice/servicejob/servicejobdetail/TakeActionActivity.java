package com.product.sfa.fieldservice.servicejob.servicejobdetail;

import androidx.appcompat.app.AppCompatActivity;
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
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.BuildConfig;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.fieldservice.assettracking.assettrackingdetail.CaptureImageAssetTrackingDetailAdapter;
import com.product.sfa.fieldservice.servicejob.InvoiceSummaryServiceJobActivity;
import com.product.sfa.fieldservice.servicejob.itemparts.SalesTransactionHeaderServiceJobTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.NewRequiredPartsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.RequiredPartsDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobHeaderNewTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobImageNewTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ServiceJobImageTableAdapter;

import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TakeActionActivity extends AppCompact implements CustomerRequestImageListener,CustomAlertDialog.OnAlertButtonClickListeners {
    Spinner spActionType;
    ArrayList<SpinnerDataModel> spActionTypeList;
    RelativeLayout rlBack;
    View inventView;
    TextView tvActivityTitle;
    SpinnerAdapter spActionTypeAdapter;
    EditText etRemark;
    RecyclerView rvAttachImage;
    String currentPhotoPath = "",jobId,cusID,transaction_id,reqId, isPage="",serviceType,warranty,asset,complaint,remark,
    date,id,imgs,asst_id,assetCode,workingStatusId,workingStatusName;
    Button btnSubmit;

    private ArrayList<CaptureImageAssetTrackingArrayList> imgList = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> required_parts_list = new ArrayList<>();
    private ArrayList<ServiceRequestDetailDataModel> service_job_list = new ArrayList<>();
    private ArrayList<ImageDataModel> service_img_list = new ArrayList<>();
    private ArrayList<ImageDataModel> service_img_list_at = new ArrayList<>();
    private CaptureImageAssetTrackingDetailAdapter captureImageAssetTrackingDetailAdapter;
    private LogFile logFile;
    RecyclerView.LayoutManager layoutManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ServiceJobTableAdapter.init(this);
        ServiceJobHeaderNewTableAdapter.init(this);
        ServiceJobImageTableAdapter.init(this);
        ServiceJobImageNewTableAdapter.init(this);
        SalesTransactionHeaderServiceJobTableAdapter.init(this);
        RequiredPartsDetailTableAdapter.init(this);
        NewRequiredPartsTableAdapter.init(this);
        ReasonTableAdapter.init(this);
        ServiceJobHeaderTableAdapter.init(this);
        setContentView(R.layout.activity_take_action);
        getIntentValues();
        cast();
        initValuesToValues();
        initRecyclerview();
        setSpinnerActionType();
        loadData();
        listeners();
    }

    private void initRecyclerview() {
        layoutManager = new GridLayoutManager(this, 4);
        rvAttachImage.setLayoutManager(layoutManager);
        rvAttachImage.setAdapter(captureImageAssetTrackingDetailAdapter);
        captureImageAssetTrackingDetailAdapter = new CaptureImageAssetTrackingDetailAdapter(imgList, this,imgs);
        rvAttachImage.setAdapter(captureImageAssetTrackingDetailAdapter);
    }

    private void initValuesToValues() {
        tvActivityTitle.setText(getResources().getString(R.string.take_action));
    }

    @Override
    public void onBackPressed() {
        ServiceJobTableAdapter.updateRemarkActionTaken(reqId,"","");
        Intent intent = new Intent(TakeActionActivity.this, ServiceJobDetailActivity.class);
        intent.putExtra("customer_id", cusID);
        intent.putExtra("transaction_id", transaction_id);
        intent.putExtra("req_id", reqId);
        intent.putExtra("isPage", "edit");
        intent.putExtra("serviceType", serviceType);
        intent.putExtra("warranty", warranty);
        intent.putExtra("asset_name", asset);
        intent.putExtra("complaint_name", complaint);
        intent.putExtra("remark", remark);
        intent.putExtra("img", imgs);
        intent.putExtra("reqNumber", id);
        intent.putExtra("asset_id", asst_id);
        intent.putExtra("asset_code", assetCode);
        intent.putExtra("date", date);
        intent.putExtra("workingStatusId", workingStatusId);
        intent.putExtra("workingStatusName", workingStatusName);
        intent.putExtra("job_id", jobId);
        startActivity(intent);
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            cusID = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            reqId = getIntent().getStringExtra("req_id");
            isPage = getIntent().getStringExtra("isPage");
            serviceType = getIntent().getStringExtra("serviceType");
            warranty = getIntent().getStringExtra("warranty");
            asset = getIntent().getStringExtra("asset_name");
            complaint = getIntent().getStringExtra("complaint_name");
            remark = getIntent().getStringExtra("remark");
            date = getIntent().getStringExtra("date");
            id = getIntent().getStringExtra("reqNumber");
            imgs = getIntent().getStringExtra("img");
            asst_id = getIntent().getStringExtra("asset_id");
            assetCode = getIntent().getStringExtra("asset_code");
            workingStatusId = getIntent().getStringExtra("workingStatusId");
            workingStatusName = getIntent().getStringExtra("workingStatusName");
            jobId = getIntent().getStringExtra("job_id");



        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        cusID = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        reqId = savedInstanceState.getString("req_id");
        isPage = savedInstanceState.getString("isPage");
        serviceType = savedInstanceState.getString("serviceType");
        warranty = savedInstanceState.getString("warranty");
        asset = savedInstanceState.getString("asset_name");
        complaint = savedInstanceState.getString("complaint_name");
        remark = savedInstanceState.getString("remark");
        date = savedInstanceState.getString("date");
        id = savedInstanceState.getString("reqNumber");
        imgs = savedInstanceState.getString("img");
        asst_id = savedInstanceState.getString("asset_id");
        assetCode = savedInstanceState.getString("asset_code");
        workingStatusId = savedInstanceState.getString("workingStatusId");
        workingStatusName = savedInstanceState.getString("workingStatusName");
        jobId = savedInstanceState.getString("job_id");



    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", cusID);
        outState.putString("transaction_id", transaction_id);
        outState.putString("req_id", reqId);
        outState.putString("isPage", isPage);
        outState.putString("serviceType", serviceType);
        outState.putString("warranty", warranty);
        outState.putString("asset_name", asset);
        outState.putString("complaint_name", complaint);
        outState.putString("remark", remark);
        outState.putString("date", date);
        outState.putString("reqNumber", id);
        outState.putString("img", imgs);
        outState.putString("asset_id", asst_id);
        outState.putString("asset_code", assetCode);
        outState.putString("workingStatusId", workingStatusId);
        outState.putString("workingStatusName", workingStatusName);
        outState.putString("job_id", jobId);

    }
    private void loadData() {
        clearListFromAdapter();
        ArrayList<ImageDataModel> list = ServiceJobImageTableAdapter.getListOfImage(cusID, transaction_id,reqId);
        for (int i = 0; i < list.size(); i++) {
            ByteArrayInputStream imageStream = new ByteArrayInputStream(list.get(i).getImage());
            Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
            CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
            model.setImage(bitmapImage);
            imgList.add(model);
        }
        Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                R.drawable.addimage);
        CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
        model.setImage(icon);
        imgList.add(model);

        captureImageAssetTrackingDetailAdapter.notifyDataSetChanged();



    }
    private void clearListFromAdapter() {
        if (captureImageAssetTrackingDetailAdapter != null) {
            imgList.clear();
            captureImageAssetTrackingDetailAdapter.notifyDataSetChanged();
        }
    }

    private void listeners() {
        rlBack.setOnClickListener(v -> {
            ServiceJobTableAdapter.updateRemarkActionTaken(reqId,"","");
            Intent intent = new Intent(TakeActionActivity.this, ServiceJobDetailActivity.class);
            intent.putExtra("customer_id", cusID);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("req_id", reqId);
            intent.putExtra("isPage", "edit");
            intent.putExtra("serviceType", serviceType);
            intent.putExtra("warranty", warranty);
            intent.putExtra("asset_name", asset);
            intent.putExtra("complaint_name", complaint);
            intent.putExtra("remark", remark);
            intent.putExtra("img", imgs);
            intent.putExtra("reqNumber", id);
            intent.putExtra("asset_id", asst_id);
            intent.putExtra("asset_code", assetCode);
            intent.putExtra("date", date);
            intent.putExtra("workingStatusId", workingStatusId);
            intent.putExtra("workingStatusName", workingStatusName);
            intent.putExtra("job_id", jobId);
            startActivity(intent);
            finish();
        });
        btnSubmit.setOnClickListener(v -> {

            if (spActionTypeList.get(spActionType.getSelectedItemPosition()).getId().equals("0")) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_action_type),
                        getResources().getString(R.string.ok), "", "","");
            }
            else {
                saveData();
            }
        });
    }

    private void saveData() {
        int pos = imgList.size() - 1;
        imgList.remove(pos);

//        ServiceRequestDetailDataModel model = new ServiceRequestDetailDataModel();
//        model.setTransaction_id(transaction_id);
//        model.setCus_ID(cusID);
//        model.setAsset_Name(asset);
//        model.setComplaint_title(complaint);
//        model.setReq_ID(reqId);
//        model.setRequestNumber(id);
//        model.setRemark(remark);
//        model.setRemarkAt(etRemark.getText().toString().trim());
//        model.setActionType(spActionTypeList.get(spActionType.getSelectedItemPosition()).getId());
//        model.setSelectedValue("");
//        model.setSelectedWarranty("");
//        model.setWorkingStatus("");
//        model.setStatus("Action Taken");
//        int pkey =  ServiceJobTableAdapter.insertAllCustomerRequest(model);
        ServiceJobTableAdapter.updateRemarkActionTaken(reqId,etRemark.getText().toString().trim(),spActionTypeList.get(spActionType.getSelectedItemPosition()).getId());

//
        for (int j = 0; j < imgList.size(); j++) {
            CaptureImageAssetTrackingArrayList modelimg = new CaptureImageAssetTrackingArrayList();
            ///modelimg.setHeadId(String.valueOf(pkey));
            modelimg.setTransaction_id(transaction_id);
            modelimg.setReqId(reqId);
            modelimg.setCusID(cusID);
            modelimg.setJobId(jobId);
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            imgList.get(j).getImage().compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();
            modelimg.setImages(byteArray);
           // ServiceJobImageActionTakenTableAdapter.insertAllCaptureImage(modelimg);
        }

        String pKeyCount = SalesTransactionHeaderServiceJobTableAdapter.getSingleIdServiceJob(transaction_id,cusID);
        if(Integer.parseInt(pKeyCount) > 0){
            Intent intent = new Intent(TakeActionActivity.this, InvoiceSummaryServiceJobActivity.class);
            intent.putExtra("customer_id", cusID);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("req_id", reqId);
            intent.putExtra("isPage", "takeAction");
            intent.putExtra("serviceType", serviceType);
            intent.putExtra("warranty", warranty);
            intent.putExtra("asset_name", asset);
            intent.putExtra("complaint_name", complaint);
            intent.putExtra("remark", remark);
            intent.putExtra("img", imgs);
            intent.putExtra("reqNumber", id);
            intent.putExtra("asset_id", asst_id);
            intent.putExtra("asset_code", assetCode);
            intent.putExtra("date", date);
            intent.putExtra("job_id", jobId);
            intent.putExtra("workingStatusId", workingStatusId);
            intent.putExtra("workingStatusName", workingStatusName);
            startActivity(intent);
            finish();
        }

        else {

            saveConfirmedData();
        }

    }

    private void saveConfirmedData() {
        try {
            ArrayList<SalesDetailDataModel> model = new ArrayList<>();
            required_parts_list = RequiredPartsDetailTableAdapter.getRequiredPartsDataInvoice(transaction_id,cusID,reqId);
            for (int i = 0; i < required_parts_list.size(); i++) {

                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(required_parts_list.get(i).getCld_itm_id());
                list.setH_uom_qty(required_parts_list.get(i).getH_uom_qty());
                list.setH_uom_id(required_parts_list.get(i).getH_uom_id());
                list.setH_uom_name("");
                list.setReq_id(reqId);
                list.setRemarks(required_parts_list.get(i).getRemarks());
                list.setTransactionId(transaction_id);
                list.setCusId(cusID);
                model.add(list);
            }

            NewRequiredPartsTableAdapter.insertAllSalesDetails(model);
            RequiredPartsDetailTableAdapter.deleteRecord();

            if (logFile != null) {
                logFile.generateHeadLineLog("Invoice data");

                logFile.generateKeyValueLog("CustomerID", cusID);
                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                logFile.generateKeyValueLog("Status", "success");

                String head = "\n\t" + "ItemId"  + "   " + "CaseQty";
                logFile.generateValueLog(head);
                for (int i = 0; i < required_parts_list.size(); i++) {
                    if ((!(required_parts_list.get(i).getH_uom_qty().equals("0")))) {
                        String value = " " + required_parts_list.get(i).getCld_itm_id() +
                                required_parts_list.get(i).getH_uom_qty();
                        logFile.generateValueLog(value);
                    }
                }
            }

            service_job_list = ServiceJobTableAdapter.getAllJobHeaderData(cusID, transaction_id, reqId);

            ServiceRequestDetailDataModel list = new ServiceRequestDetailDataModel();
            list.setTransaction_id(transaction_id);
            list.setCus_ID(cusID);
            list.setAsset_Name(asset);
            list.setComplaint_title(service_job_list.get(0).getComplaint_title());
            list.setReq_ID(service_job_list.get(0).getReq_ID());
            list.setRequestNumber(service_job_list.get(0).getRequestNumber());
            list.setRemark(service_job_list.get(0).getRemark());
            list.setSelectedValue(service_job_list.get(0).getSelectedValue());
            list.setSelectedWarranty(service_job_list.get(0).getSelectedWarranty());
            list.setWorkingStatus(service_job_list.get(0).getWorkingStatus());
            list.setStatus(service_job_list.get(0).getStatus());
            list.setRemarkAt(service_job_list.get(0).getRemarkAt());
            list.setActionType(service_job_list.get(0).getActionType());
            String   actual_end_time=DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);
            list.setActualStartTime(LoginSharedPref.getStartTime());
            list.setActualEndTime(actual_end_time);
            int pkeyNew = ServiceJobHeaderNewTableAdapter.insertAllServiceJobData(list);

            service_img_list = ServiceJobImageTableAdapter.getListOfImage(cusID, transaction_id, reqId);
            for (int j = 0; j < service_img_list.size(); j++) {
                CaptureImageAssetTrackingArrayList modelimg = new CaptureImageAssetTrackingArrayList();
                modelimg.setHeadId(String.valueOf(pkeyNew));
                modelimg.setTransaction_id(transaction_id);
                modelimg.setReqId(reqId);
                modelimg.setCusID(cusID);
                modelimg.setImages(service_img_list.get(j).getImage());
                ServiceJobImageNewTableAdapter.insertAllServiceJobImage(modelimg);
            }
            ServiceJobImageTableAdapter.deleteRecord();

//            service_img_list_at = ServiceJobImageActionTakenTableAdapter.getListOfImage(cusID, transaction_id, reqId);
//            for (int j = 0; j < service_img_list_at.size(); j++) {
//                CaptureImageAssetTrackingArrayList modelimg = new CaptureImageAssetTrackingArrayList();
//                modelimg.setHeadId(String.valueOf(pkeyNew));
//                modelimg.setTransaction_id(transaction_id);
//                modelimg.setReqId(reqId);
//                modelimg.setCusID(cusID);
//                modelimg.setImages(service_img_list_at.get(j).getImage());
//                ServiceJobImageATNewTableAdapter.insertAllCaptureImage(modelimg);
//            }
//
//            ServiceJobImageActionTakenTableAdapter.deleteRecord();


            ServiceJobHeaderTableAdapter.updateStatus(reqId, "Action Taken");


            finish();
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void cast() {
        inventView = findViewById(R.id.abl_customer_selection);
        rlBack = inventView.findViewById(R.id.rl_back);
        tvActivityTitle = inventView.findViewById(R.id.tv_activity_title);
        etRemark = findViewById(R.id.et_comment_details);
        rvAttachImage = findViewById(R.id.rv_attch_img);
        spActionType = findViewById(R.id.sp_categories);
        btnSubmit = findViewById(R.id.btn_submit);
        spActionTypeList = new ArrayList<>();

        if (logFile == null)
            logFile = new LogFile(this);
    }
    private void setSpinnerActionType() {
        spActionTypeList.clear();
        spActionTypeList = new ArrayList<>();
        ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("FS");

            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName("Action Type");
            spActionTypeList.add(dataModel);

        for (int i = 0; i < location.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(location.get(i).getId());
            data.setName(location.get(i).getReason());
            spActionTypeList.add(data);
        }

        spActionTypeAdapter = new com.product.sfa.utils.spinner.SpinnerAdapter(TakeActionActivity.this, spActionTypeList);
        spActionType.setAdapter(spActionTypeAdapter);
    }


    @Override
    public void captureImage() {
        AskPermission();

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
                    File imgFile = new File(currentPhotoPath);
                    if (imgFile.exists()) {
                        int pos = imgList.size() - 1;
                        imgList.remove(pos);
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
                        CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                        model.setImage(rotatedBitmap);
                        imgList.add(model);

                        Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                                R.drawable.addimage);
                        CaptureImageAssetTrackingArrayList model1 = new CaptureImageAssetTrackingArrayList();
                        model1.setImage(icon);
                        imgList.add(model1);
                        captureImageAssetTrackingDetailAdapter.notifyDataSetChanged();
                    }
                } else {
                    setResultCancelled();
                }
                break;
            case 102:
                if (resultCode == RESULT_OK) {
                    Uri imageUri = data.getData();
                    try {
                        int pos = imgList.size() - 1;
                        imgList.remove(pos);
                        Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(),
                                imageUri);
                        bitmap = getResizedBitmap(bitmap, 1024);
                        CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                        model.setImage(bitmap);
                        imgList.add(model);

                        Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                                R.drawable.addimage);
                        CaptureImageAssetTrackingArrayList model1 = new CaptureImageAssetTrackingArrayList();
                        model1.setImage(icon);
                        imgList.add(model1);


                        captureImageAssetTrackingDetailAdapter.notifyDataSetChanged();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                } else {
                    setResultCancelled();
                }
                break;
            default:
                setResultCancelled();
        }
    }


    @Override
    public void showImage(int pos) {
        ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
        Bundle bundle = new Bundle();
        CaptureImageAssetTrackingArrayList list = imgList.get(pos);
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
        imgList.remove(pos);
        captureImageAssetTrackingDetailAdapter.notifyDataSetChanged();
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}