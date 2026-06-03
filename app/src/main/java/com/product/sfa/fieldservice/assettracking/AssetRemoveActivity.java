package com.product.sfa.fieldservice.assettracking;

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
import android.widget.Button;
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
import com.product.sfa.BuildConfig;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.fieldservice.assettracking.assettrackingdetail.CaptureImageAssetTrackingDetailAdapter;
import com.product.sfa.fieldservice.assettracking.assettrackingheader.AssetTrackingHeaderActivity;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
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

import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerCoolersTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ImageAssetRemoveTableAdapter;

import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.VolleyMultipartRequest;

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

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsAsstRemovePHP;
import static com.product.sfa.utils.volley.Constants.InsAsstRemoveTag;
import static com.product.sfa.utils.volley.Constants.assetHeaderTag;
import static java.util.Calendar.DAY_OF_MONTH;
import static java.util.Calendar.MONTH;
import static java.util.Calendar.YEAR;
import static java.util.Calendar.getInstance;

public class AssetRemoveActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack , CustomerRequestImageListener {


    View ablCustomerSelection;
    RelativeLayout rlBack;
    CardView cvSpinnerCat;
    TextView tvTitle;
    EditText cvCard2;
    Button btSubmit;
    ImageView ivClear,ivMenu;
    ProgressBar progressBar;
    private LogFile logFile;


    private Spinner spinnerCat;
    ArrayList<SpinnerDataModel> spinnerCatList;
    SpinnerAdapter SpinnerCatAdapter;

    android.widget.SpinnerAdapter spReasonAdapter;
    private ArrayList<SpinnerDataModel> spReasonList;
    Spinner reason;
    String Remark, asst_id, transaction_id, customerId , asc_ID;
    RecyclerView rv_imageTaken;
    private ArrayList<CaptureImageAssetTrackingArrayList> itemList = new ArrayList<>();
    private CaptureImageAssetTrackingDetailAdapter captureImageAssetTrackingDetailAdapter;
    RecyclerView.LayoutManager layoutManager;
    String currentPhotoPath = "";
    String img;
    private RequestQueue rQueue;
    Boolean alertFlag = false;
    String  transaction_id_backup, customer_code, customer_name,transaction_count,customer_arabic,serialName ;
    LanguageManager languageManager;
    CardView cvstartdate;
    TextView startDateTv;



    @Override
    public void onBackPressed() {

//        Intent intent = new Intent(AssetRemoveActivity.this, AssetTrackingHeaderActivity.class);
//        intent.putExtra("customer_id",customerId);
//        intent.putExtra("transaction_id",transaction_id);
//        intent.putExtra("customer_code", customer_code);
//        intent.putExtra("customer_name", customer_name);
//        intent.putExtra("transaction_count", transaction_count);
//        intent.putExtra("customer_arabic", customer_arabic);
//        startActivity(intent);
        finish();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("id")) {
            asst_id = getIntent().getStringExtra("id");
            customerId = getIntent().getStringExtra("customerId");
            transaction_id = getIntent().getStringExtra("transaction_id");
            asc_ID = getIntent().getStringExtra("cooler_id");
            customer_code = getIntent().getStringExtra("customer_code");
            customer_name = getIntent().getStringExtra("customer_name");
            transaction_count = getIntent().getStringExtra("transaction_count");
            customer_arabic = getIntent().getStringExtra("customer_arabic");
            serialName = getIntent().getStringExtra("serialName");


        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ImageAssetRemoveTableAdapter.init(this);
        CustomerVisitStatusTableAdapter.init(this);
        CustomerCoolersTableAdapter.init(this);
        ReasonTableAdapter.init(this);
        setContentView(R.layout.activity_asset_remove);
        getIntentValues();
        cast();

        initValuesToViews();
        listners();
    //    setSpinnerCat();
        setSpinnerReason();
        loadData();

    }

    private void loadData() {
        Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                R.drawable.ic_attach_image);
        CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
        model.setImage(icon);
        itemList.add(model);
        captureImageAssetTrackingDetailAdapter.notifyDataSetChanged();

    }

    private void getData() {
//        invoiceList.clear();
//        invoiceList.addAll(InvoiceHeaderTableAdapter.getAllInvoiceHeaderDataKPI());
//        invoiceHeaderAdapter.notifyDataSetChanged();

        String dateStr = startDateTv.getText().toString().trim();
        SimpleDateFormat inputFormat = new SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH);
        SimpleDateFormat outputFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);

        String formattedDate = "";
        try {
            Date parsedDate = inputFormat.parse(dateStr);
            if (parsedDate != null) {
                formattedDate = outputFormat.format(parsedDate);
            }
        } catch (ParseException e) {
            e.printStackTrace();
            // Handle error here (e.g., show toast or log)
        }



        int pos = itemList.size() - 1;
        itemList.remove(pos);
        String uniqeid=LoginSharedPref.getRouteId()+customerId+ DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
        for (int i = 0; i < itemList.size(); i++) {
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            itemList.get(i).getImage().compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();
            ImageDataModel model = new ImageDataModel();
            model.setImage(byteArray);
            model.setCusId(customerId);
            model.setTransactionId(transaction_id);
            model.setReasonid(spReasonList.get(reason.getSelectedItemPosition()).getId());
            model.setAst_id(asc_ID);
            model.setAst_type_id(asst_id);
            model.setFlag("Asset");
            model.setAst_unique_id(uniqeid);
            model.setRemark(cvCard2.getText().toString().trim());
            model.setSeq_no(serialName);


            model.setDate(formattedDate);
            ImageAssetRemoveTableAdapter.insertAllCaptureImage(model);

        }
        if(itemList.size()==0) {
            ImageDataModel model = new ImageDataModel();
            model.setImage(null);
            model.setCusId(customerId);
            model.setTransactionId(transaction_id);
            model.setReasonid(spReasonList.get(reason.getSelectedItemPosition()).getId());
            model.setAst_id(asc_ID);
            model.setAst_type_id(asst_id);
            model.setFlag("Asset");
            model.setAst_unique_id(uniqeid);
            model.setRemark(cvCard2.getText().toString().trim());
            model.setSeq_no(serialName);
            model.setDate(formattedDate);
            ImageAssetRemoveTableAdapter.insertAllCaptureImage(model);
        }


//        Remark =  cvCard2.getText().toString().trim();
//        CheckNetworkStatus status = new CheckNetworkStatus(this);
//        if (status.isConnected() != null) {
//            progressBar.setCancelable(false);
//            progressBar.show();
//            new CustomVolleyRequest.Builder()
//                    .with(this)
//                    .setUrl("https://uom-sfa.dev-ts.online/WS/"+ InsAsstRemovePHP)
//                    .setTag(InsAsstRemoveTag)
//                    .setListener(this)
//                    .setKeys(Constants.InsAsstRemoveKeys)
//                    .setValues(new String[]{asst_id,"13", Remark, asc_ID, customerId, LoginSharedPref.getUsrId()})
//                    .setSupplementary(null)
//                    .setLogfile(true)
//                    .start();
//
//        } else {
//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
//        }

//        imageUploadDocumentlatest();
        CustomerCoolersTableAdapter.updateUploadStatusRemove(asc_ID);
//        Intent intent = new Intent(AssetRemoveActivity.this, AssetTrackingHeaderActivity.class);
//        intent.putExtra("customer_id",customerId);
//        intent.putExtra("transaction_id",transaction_id);
//        intent.putExtra("customer_code", customer_code);
//        intent.putExtra("customer_name", customer_name);
//        intent.putExtra("transaction_count", transaction_count);
//        intent.putExtra("customer_arabic", customer_arabic);
//        startActivity(intent);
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

    public void imageUploadDocumentlatest() {
        String masterId = CustomerCoolersTableAdapter.getAssetmasterid(customerId);
        ArrayList<ImageDataModel> imageData = ImageAssetRemoveTableAdapter.getAllListByImageNotUploaded();
        if (imageData.size() != 0) {
//            if (!progressBar.isShowing()) {
//                progressBar.show();
//            }
            byte[] byteArray;
            String isImageAvailable;
            if (imageData.get(0).getImage() != null && imageData.get(0).getImage().length > 0) {
                String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
                byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                isImageAvailable = "Y";
            }else {
                byteArray = new byte[0];
                isImageAvailable = "N";

            }



                SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
            Calendar toCalendar = Calendar.getInstance();
            String date = dateFormat.format(toCalendar.getTime());

            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + InsAsstRemovePHP,
                    new Response.Listener<NetworkResponse>() {
                        @Override
                        public void onResponse(NetworkResponse response) {
                            rQueue.getCache().clear();
                            String resultResponse = new String(response.data);

                            if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Alert(resultResponse);
                            } else {


                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                if (resultResponse.contains("Success")) {
                                    ImageAssetRemoveTableAdapter.updateUploadStatusRemove("Y", Integer.valueOf(imageData.get(0).getId()));
                                    imageUploadDocumentlatest();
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
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(error.getLocalizedMessage());
                        }
                    }) {

                @Override
                protected Map<String, String> getParams() throws AuthFailureError {
                    Map<String, String> params = new HashMap<>();
                    params.put("AssetTypeID", imageData.get(0).getAst_type_id());
                    params.put("ReasonID", imageData.get(0).getReasonid());
                    params.put("Remarks", cvCard2.getText().toString().trim());
                    params.put("AssetID", imageData.get(0).getAst_id());
                    params.put("CusID", customerId);
                    params.put("UserID", LoginSharedPref.getUsrId());
                    params.put("rotID", LoginSharedPref.getRouteId());
                    params.put("AssetUniqueID", imageData.get(0).getAst_unique_id());
                    params.put("AssetMasterID", masterId);
                    params.put("udpID", StartEndDayProcessSharedPref.getUdpId());
                    params.put("IsImage", isImageAvailable);
                    params.put("cse_ID", "0");
                    params.put("CompanyCode", LoginSharedPref.getRotCompanyCode());
                    return params;
                }

                @Override
                protected Map<String, DataPart> getByteData() {
                    Map<String, DataPart> params = new HashMap<>();
//                    String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
//                    byte[] byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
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



    private void setSpinnerReason() {

        spReasonList.clear();
        spReasonList = new ArrayList<>();
        ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("AR");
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

        spReasonAdapter = new com.product.sfa.utils.spinner.SpinnerAdapter(AssetRemoveActivity.this, spReasonList);
        reason.setAdapter(spReasonAdapter);

    }

    private void cast() {

        ablCustomerSelection = findViewById(R.id.abl_customer_selection);
        rlBack = ablCustomerSelection.findViewById(R.id.rl_back);
        tvTitle = ablCustomerSelection.findViewById(R.id.tv_activity_title);
        ivMenu = ablCustomerSelection.findViewById(R.id.iv_menu);
        cvSpinnerCat = findViewById(R.id.cv_search);
        cvCard2 = findViewById(R.id.et_comment_details);
        btSubmit = findViewById(R.id.btn_submit);
        logFile = new LogFile(this);

        cvstartdate = findViewById(R.id.cv_start_date);
        startDateTv = findViewById(R.id.tv_start_day_text);

        reason = findViewById(R.id.sp_categories);
        spinnerCatList = new ArrayList<>();
        spReasonList = new ArrayList<>();
        progressBar = new ProgressBar(this);
        rv_imageTaken = findViewById(R.id.rv_imgs);
        layoutManager = new GridLayoutManager(this, 4);
        rv_imageTaken.setLayoutManager(layoutManager);
        rv_imageTaken.setAdapter(captureImageAssetTrackingDetailAdapter);
        captureImageAssetTrackingDetailAdapter = new CaptureImageAssetTrackingDetailAdapter(itemList, this, "");
        rv_imageTaken.setAdapter(captureImageAssetTrackingDetailAdapter);
        languageManager = new LanguageManager(this);

    }
    private void setSpinnerCat() {
        String[] sections = {getResources().getString(R.string.All), getResources().getString(R.string.Cash),getResources().getString(R.string.cheque)};
        spinnerCatList.clear();
        for (int i = 0; i < 3; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spinnerCatList.add(model);
        }
        SpinnerCatAdapter = new SpinnerAdapter(AssetRemoveActivity.this, spinnerCatList);
        spinnerCat.setAdapter(SpinnerCatAdapter);
    }

    private void customAlert(String desc) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(getString(R.string.alert))
                .setDescription(desc)
                .setPositiveButtonText(getString(R.string.ok))
                .isCancelable(true)
                .setListener(AssetRemoveActivity.this)
                .setTag("Mandatory")
                .show();
    }

    private boolean checkIdDataFilled() {

        int requestType = reason.getSelectedItemPosition();
        String reqTypeID = spReasonList.get(requestType).getId();



        if (reqTypeID.equals("0")) {
            customAlert(getResources().getString(R.string.please_select_reason));
            return false;
        }
        else if (cvCard2.equals("0")) {
            customAlert(getResources().getString(R.string.Please_enter_remark));
            return false;
        }
        else {
            return true;
        }
    }

    private void listners() {

        rlBack.setOnClickListener(view -> {
            finish();

        });
        btSubmit.setOnClickListener(view -> {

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


        //    imageUploadDocumentlatest();

        });

        cvstartdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
             //   if (page.equals("AddNew")) {

                    showDatePicker(startDateTv, "start");
               // }
            }


        });

    }
    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.asset_remove_request));
        ivMenu.setVisibility(View.GONE);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("save")) {
            getData();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case InsAsstRemoveTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                   // tvNOData.setVisibility(View.VISIBLE);

                }
                else {
                   // tvNOData.setVisibility(View.GONE);
                    try {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsAsstRemoveJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
//
                            Toast.makeText(getApplicationContext(), getResources().getString(R.string.asset_removed_successfully), Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(AssetRemoveActivity.this, AssetTrackingHeaderActivity.class);
                            intent.putExtra("customer_id", "");
                            intent.putExtra("transaction_id", "");
                            startActivity(intent);
                            finish();

                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.InsAsstRemovePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
                progressBar.dismiss();

            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == InsAsstRemoveTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.InsAsstRemovePHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), InsAsstRemoveTag);
        }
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
                        btSubmit.setVisibility(View.VISIBLE);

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
                        btSubmit.setVisibility(View.VISIBLE);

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
        btSubmit.setVisibility(View.VISIBLE);
        captureImageAssetTrackingDetailAdapter.notifyDataSetChanged();
    }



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
        if (flag.equals("end")) {
            SimpleDateFormat format = new SimpleDateFormat(DateTimeModel.DD_MMM_YYYY_2, Locale.US);
            Date date;
            try {
                date = format.parse(startDateTv.getText().toString());
                long c2 = date.getTime();
                dialog.getDatePicker().setMinDate(c2);
            } catch (ParseException e) {
                e.printStackTrace();
            }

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


}