package com.product.sfa.merchandising.DisputeRequest.DisputeRequestForm;

import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.product.sfa.BuildConfig;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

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
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.DisputeRequest.DisputeRequestForm.DisputeRequestFormDetail.DisputeRequestFormDetailActivity;
import com.product.sfa.merchandising.DisputeRequest.DisputeRequestForm.DisputeRequestFormDetail.DisputeRequestImageAdapter;

import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingArrayList;

import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.listeners.ImageCapturingCallBackListener;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.DisputeRequestImageTableAdapter;

import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageMerchandisingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.TransactionIDTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.TransactionIdDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.VolleyMultipartRequest;

import java.io.ByteArrayInputStream;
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

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsServiceForApprovalTag;
import static com.product.sfa.utils.volley.Constants.PosDisputeImagePHP;
import static com.product.sfa.utils.volley.Constants.PostDisputeNoteRequestPHP;
import static com.product.sfa.utils.volley.Constants.PostDisputeNoteRequestTag;


public class DisputeRequestFormActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, ImageCapturingCallBackListener ,CustomAlertDialog.OnAlertButtonClickListeners{

    RecyclerView rvCaptureImage;
    View ablView;
    RelativeLayout rl_back;
    CardView cvDisputeType, cvOtherInfo, cvAmountText, cvOutstandingInvo, cvRemark;
    Button btnConfirm;
    TextView tvActivityTitle, amount,tvOutstandingInvo,tvCount;
    EditText etPayableAmt,etOtherInfo, etRemark, etEnterAmount;
    RecyclerView.LayoutManager layoutManager;
    String JsonObject="", FromPage;
    String currentPhotoPath = "";
    String type,transaction_id;
    String InvoiceCount = "";

    Boolean alertFlag = false;
    private RequestQueue rQueue;
    private Boolean Imageset;
    Context context;

    String spinner;

    String cusID,pid_pih_ID="nodata", Image, JSONString, OtherInfo, Remark, Amount;

    String date= DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);


    private Spinner spinnerCat;
    ArrayList<SpinnerDataModel> spinnerCatList;
    SpinnerAdapter SpinnerCatAdapter;
    ProgressBar progressBar;

    private ArrayList<CaptureImageMerchandisingArrayList> capturelists = new ArrayList<>();
    private DisputeRequestImageAdapter captureImageDisputeRequestFormAdapter;

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            ImageTableAdapter.init(this);
            CaptureImageMerchandisingTableAdapter.init(this);
            TransactionIDTableAdapter.init(this);
            DisputeRequestImageTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            setContentView(R.layout.activity_dispute_request_form);
            cast();
            getIntentValues();
            initValuesToViews();
            listners();
            loadData();
//        sendRequestDataForApproval();
//        initItemsRecyclerView();
            setSpinnerCat();
            recyclerViewLoadData();

            if (StartEndDayProcessSharedPref.getDecimalcount().equals("2")) {
                amount.setText("0.00");
                //etPayableAmt.setText("0.00");
            } else {
                amount.setText("0.000");


                //etPayableAmt.setText("0.000");
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
//        etPayableAmt.requestFocus();
//        showSoftKeyboard(etPayableAmt);
    }



    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.dispute_request));

    }

    private void loadData() {
        try {
            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                    R.drawable.ic_attach_image);
            CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
            model.setImage(icon);
            capturelists.add(model);
            captureImageDisputeRequestFormAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            FromPage = getIntent().getStringExtra("FromPage");
            cusID = getIntent().getStringExtra("customer_id");
            pid_pih_ID = getIntent().getStringExtra("pid_pih_ID");
            transaction_id = getIntent().getStringExtra("transaction_id");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    private void cast() {
        try {

            ablView = findViewById(R.id.abl_DisputeRequest);
            rl_back = ablView.findViewById(R.id.rl_back);
            tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);

            cvDisputeType = findViewById(R.id.cv_dispute_type);
            cvOtherInfo = findViewById(R.id.cv_other_info);
            cvOutstandingInvo = findViewById(R.id.cv_outstanding_invoice);
            tvOutstandingInvo = findViewById(R.id.tv_outstanding_invoice);
            tvCount = findViewById(R.id.tv_sp_compitetor_data);
            cvAmountText = findViewById(R.id.cv_amount_text);
            cvRemark = findViewById(R.id.cv_remk);
            btnConfirm = findViewById(R.id.btn_confirm);
            etPayableAmt = findViewById(R.id.et_payable_amt_ar_detail);
            amount = findViewById(R.id.amount_ar_detail);

            etOtherInfo = findViewById(R.id.et_other_info);
            etRemark = findViewById(R.id.et_remark);
            etEnterAmount = findViewById(R.id.et_payable_amt_ar_detail);
            rvCaptureImage = findViewById(R.id.rv_competitor);

            spinnerCat = findViewById(R.id.sp_dispute_type);
            spinnerCatList = new ArrayList<>();
            progressBar = new ProgressBar(this);

            initImageRecyclerView();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void initImageRecyclerView() {
        try {
            rvCaptureImage = findViewById(R.id.rv_competitor);
            layoutManager = new GridLayoutManager(this, 4);
            rvCaptureImage.setLayoutManager(layoutManager);
            rvCaptureImage.setAdapter(captureImageDisputeRequestFormAdapter);
            capturelists = new ArrayList<>();
            captureImageDisputeRequestFormAdapter = new DisputeRequestImageAdapter(capturelists, this);
            rvCaptureImage.setAdapter(captureImageDisputeRequestFormAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void setCustomerLayoutManager() {
        rvCaptureImage.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void setSpinnerCat() {
        try {
            String[] sections = {getResources().getString(R.string.select_type), getResources().getString(R.string.Outstanding_invoice), getResources().getString(R.string.others)};
            spinnerCatList.clear();
            for (int i = 0; i < 3; i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                model.setName(sections[i]);
                model.setId(String.valueOf(i));
                spinnerCatList.add(model);

            }
            SpinnerCatAdapter = new SpinnerAdapter(DisputeRequestFormActivity.this, spinnerCatList);
            spinnerCat.setAdapter(SpinnerCatAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }


        @RequiresApi(api = Build.VERSION_CODES.M)
        private void listners() {
        try {
            rl_back.setOnClickListener(view -> {
                finish();

            });

            cvOutstandingInvo.setOnClickListener(view -> {
                Intent intent = new Intent(DisputeRequestFormActivity.this, DisputeRequestFormDetailActivity.class);
                intent.putExtra("pid_pih_ID", pid_pih_ID);
                intent.putExtra("cusID", cusID);
                startActivityForResult(intent, 1);


            });
            btnConfirm.setOnClickListener(view -> {
//            Intent intent = new Intent(DisputeRequestFormActivity.this, DisputeRequestHomeActivity.class);
//            startActivity(intent);

//            sendRequestDataForApproval();
//                if(capturelists.size()==0){
//
//                }
//                else {
//                    saveData();
//                }
                String X = String.valueOf(amount.getText());
                String Y = JsonObject;
                String id = spinnerCatList.get(spinnerCat.getSelectedItemPosition()).getId();
//                        if (X.equals("0.00"))
//                showAlertDialog("", "Amount is mandatory", getResources().getString(R.string.ok), "", "");
//
//                else
                if (!X.equals("0.00") && !id.equals("0")) {
                    // Check if pid_pih_ID is "nodata"
                    if (id.equals("1")) {
                        if (InvoiceCount.equals("0") || InvoiceCount.equals("")) {
                            showAlertDialog("", getResources().getString(R.string.you_need_to_select_atleast_one_invoice), getResources().getString(R.string.ok), "", "");
                        } else {
                            showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
                        }
                    } else {
                        showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");

                    }
                } else {
                    showAlertDialog("", getResources().getString(R.string.amount_and_type_are_mandatory), getResources().getString(R.string.ok), "", "");
                }


//            {
//                Intent intent = new Intent();
//                intent.putExtra("InvCount", String.valueOf(list1.size()));
//                try {
//                    intent.putExtra("JsonObject", getApprovalItemsJson());
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                }
//                setResult(RESULT_OK, intent);
//                finish();
//            }
            });
            spinnerCat.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                    spinner = spinnerCatList.get(position).getId();
                    if (spinner.equals("1"))
                        type = "OSI";
                    else if (spinner.equals("2"))
                        type = "OTH";
                    JsonObject = "";
                    pid_pih_ID = "nodata";
                    tvCount.setText(" " + getResources().getString(R.string.Select_Invoices));
                    InvoiceCount = "0";


                    if (spinner.equals("2") || (spinner.equals("0"))) {

                        cvOutstandingInvo.setVisibility(View.GONE);
                        tvOutstandingInvo.setVisibility(View.GONE);

                    } else {

                        cvOutstandingInvo.setVisibility(View.VISIBLE);
                        tvOutstandingInvo.setVisibility(View.VISIBLE);
                    }

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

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

                    if (StartEndDayProcessSharedPref.getDecimalcount().equals("2")) {
                        amount.setText(addCurrencySign(s.toString()));
                    } else {
                        amount.setText(addCurrencySignfor3decimalplaces(s.toString()));
                    }
                    // amount.setText(addCurrencySign(s.toString()));
                    if (!(amount.getText().toString().equals(""))) {
                        String test = amount.toString();
                        char first = test.charAt(0);
                        if (amount.getText().length() != 0) {
                            if (String.valueOf(first).equals(".")) {
                                etPayableAmt.setError(getResources().getString(R.string.Amount_should_start_with_a_digit));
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
    //load image to recyclerView
    private void recyclerViewLoadData() {
//        if(fromPage.equals("ahHome")) {
//
//            note = CaptureImageMerchandisingTableAdapter.getNoteForAhHome(intentFlag);
//            clearListFromAdapter();
//            ArrayList<ImageDataModel> list = ImageTableAdapter.getListOfImageForAhHome(intentFlag);
//            for (int i = 0; i < list.size(); i++) {
//                ByteArrayInputStream imageStream = new ByteArrayInputStream(list.get(i).getImage());
//                Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
//                CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
//                model.setImage(bitmapImage);
//                captureImageMerchandisingArrayListList.add(model);
//            }
//            etNotes.setText(note);
//        }
//        else {
//        note = CaptureImageMerchandisingTableAdapter.getNote(intentFlag, transaction_id);
        try {
            clearListFromAdapter();
            ArrayList<ImageDataModel> list = ImageTableAdapter.getListOfImage("before", "1");
            for (int i = 0; i < list.size(); i++) {
                ByteArrayInputStream imageStream = new ByteArrayInputStream(list.get(i).getImage());
                Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
                CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
                model.setImage(bitmapImage);
                capturelists.add(model);
            }
            if (FromPage.equals("customerOperation")) {
                Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                        R.drawable.addimage);
                CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
                model.setImage(icon);
                capturelists.add(model);
            }


            captureImageDisputeRequestFormAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    //   }
    private void clearListFromAdapter() {
        if (captureImageDisputeRequestFormAdapter != null) {
            capturelists.clear();
            captureImageDisputeRequestFormAdapter.notifyDataSetChanged();
        }
    }

    public void saveData() {
        try {

            int pos = capturelists.size() - 1;
            capturelists.remove(pos);
            for (int i = 0; i < capturelists.size(); i++) {
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                capturelists.get(i).getImage().compress(Bitmap.CompressFormat.JPEG, 100, stream);
                byte[] byteArray = stream.toByteArray();

                if (byteArray.length > 0) {
                    ImageDataModel model = new ImageDataModel();
                    model.setImage(byteArray);
                    DisputeRequestImageTableAdapter.insertAllCaptureImage(model);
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



    @Override
    public void captureImage() {
        AskPermission();
    }

    @Override
    public void showImage(int pos) {
        try {
            ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
            Bundle bundle = new Bundle();
            CaptureImageMerchandisingArrayList list = capturelists.get(pos);
            Bitmap imageBitmap = list.getImage();
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();
            bundle.putByteArray("image", byteArray);
            showImageDialogFragment.setArguments(bundle);
            showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void deleteImage(int pos) {
        capturelists.remove(pos);
        captureImageDisputeRequestFormAdapter.notifyDataSetChanged();
    }





    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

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
//    String currentPhotoPath = "";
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

    private void sendRequestDataForApproval() {
        try {
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

            String X = String.valueOf(etEnterAmount.getText());
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
//                if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
//                }cusID, Image, type, JSONString, OtherInfo, date, Remark, Amount;
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + PostDisputeNoteRequestPHP)
                        .setTag(PostDisputeNoteRequestTag)
                        .setKeys(Constants.PostDisputeNoteRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), cusID, StartEndDayProcessSharedPref.getUdpId(), type, date, String.valueOf(etRemark.getText()), JsonObject, String.valueOf(etOtherInfo.getText()), String.valueOf(amount.getText()), LoginSharedPref.getUsrId(), cseID, LoginSharedPref.getRotCompanyCode()})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                    getResources().getString(R.string.ok), "", Constants.UserListTag);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }



//    private void showAlertDialog(String string, String string1, String string2, String s, String userListTag) {
//    }



    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (tag == PostDisputeNoteRequestTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    //masterdatanotification( String.valueOf(supplementary));
                    progressBar.dismiss();

                } else {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.PostDisputeNoteRequestJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success")) {
                            progressBar.dismiss();
                            imageUploadDocumentlatest(res[0][2]);
                            TransactionIdDataModel model  = new TransactionIdDataModel();
                            model.setTransactionId(transaction_id);
                            model.setType("DSR");
                            TransactionIDTableAdapter.insertTransaction(model);
                            finish();

                        } else {
//                            showAlertDialog(res[0][0], res[0][1],
//                                    "OK", "", "deliveryApproval", "");
                            progressBar.dismiss();

                        }

                    } else {

                    }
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
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }



    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.PostDisputeNoteRequestTag) {
            progressBar.dismiss();
        }

    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            switch (requestCode) {
                case 101:
                    if (resultCode == RESULT_OK) {
                        //   Bundle extras = data.getExtras();
                        //   if (extras != null) {

                        //      Bitmap imageBitmap = (Bitmap) extras.get("data");
                        //    if (imageBitmap != null) {

                        File imgFile = new File(currentPhotoPath);
                        if (imgFile.exists()) {
                            int pos = capturelists.size() - 1;
                            capturelists.remove(pos);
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
                            CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
//                                model.setImage(myBitmap);
                            model.setImage(rotatedBitmap);
                            capturelists.add(model);
//                        if (fromPage.equals("customerOperation")) {
                            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                                    R.drawable.ic_attach_image);
                            CaptureImageMerchandisingArrayList model1 = new CaptureImageMerchandisingArrayList();
                            model1.setImage(icon);
                            Imageset = true;
                            capturelists.add(model1);
//                        }
                            captureImageDisputeRequestFormAdapter.notifyDataSetChanged();
                        }


//                            ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                            byte[] byteArray = stream.toByteArray();
//                            CaptureImageMerchandizingDataModel model = new CaptureImageMerchandizingDataModel();
//                            model.setTransactionId(transaction_id);
//                            model.setDphId(StartEndProcessSharedPref.getDphId());
//                            model.setCustId(customerID);
//                            model.setImage(byteArray);
//                            model.setFlag(intentFlag);
//                            CaptureImageMerchandisingTableAdapter.insertAllCaptureImage(model);
//                            recyclerViewLoadData();
//                        } else {
//                            setResultCancelled();
//                        }
//                    } else {
//                        setResultCancelled();
//                    }
                    } else {
                        setResultCancelled();
                    }
                    break;
                case 102:
                    if (resultCode == RESULT_OK) {
                        Uri imageUri = data.getData();
                        try {
                            int pos = capturelists.size() - 1;
                            capturelists.remove(pos);
                            Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(),
                                    imageUri);
                            bitmap = getResizedBitmap(bitmap, 1024);
//                        bitmap = rotateImage(bitmap, 90);
                            //        captureImageMerchandisingArrayListList.remove(captureImageMerchandisingArrayListList.size() - 1);
                            CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
                            model.setImage(bitmap);
                            capturelists.add(model);
                            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                                    R.drawable.ic_attach_image);
                            CaptureImageMerchandisingArrayList model1 = new CaptureImageMerchandisingArrayList();
                            model1.setImage(icon);
                            Imageset = true;
                            capturelists.add(model1);

                            captureImageDisputeRequestFormAdapter.notifyDataSetChanged();
//                        ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                        bitmap.compress(Bitmap.CompressFormat.JPEG, 50, stream);
//                        byte[] byteArray = stream.toByteArray();
//                        CaptureImageMerchandizingDataModel model = new CaptureImageMerchandizingDataModel();
//                        model.setTransactionId(transaction_id);
//                        model.setDphId(StartEndProcessSharedPref.getDphId());
//                        model.setCustId(customerID);
//                        model.setImage(byteArray);
//                        model.setFlag(intentFlag);
//                        CaptureImageMerchandisingTableAdapter.insertAllCaptureImage(model);
//                        recyclerViewLoadData();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    } else {
                        setResultCancelled();
                    }
                    break;

                case 1: {
                    if (resultCode == RESULT_OK) {
                        String count = data.getStringExtra("InvCount");
                        pid_pih_ID = data.getStringExtra("InvId");
                        JsonObject = data.getStringExtra("JsonObject");
                        tvCount.setText(count + " " + getResources().getString(R.string.invoices_selected));
                        InvoiceCount = count;
                    }

                }
                break;
                default:
                    setResultCancelled();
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("proceed")) {
                sendRequestDataForApproval();
                if (capturelists.size() > 0) {
                    saveData();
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

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    public void imageUploadDocumentlatest(String transId) {
        try {


            ArrayList<ImageDataModel> imageData = DisputeRequestImageTableAdapter.getAllListByImageNotUploaded();
            if (imageData.size() != 0) {
                byte[] byteArray;
                if (imageData.size() == 0) {

                    byteArray = new byte[0];
                } else {
                    String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
                    byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                }

                if (!progressBar.isShowing()) {
                    progressBar.show();
                }
                SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
                Calendar toCalendar = Calendar.getInstance();
                String date = dateFormat.format(toCalendar.getTime());
                VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + PosDisputeImagePHP,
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
                                        if (!isFinishing()) {
                                            progressBar.dismiss();
                                        }
                                        DisputeRequestImageTableAdapter.updateUploadStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                        imageUploadDocumentlatest(transId);
                                    }

                                } catch (Exception e) {
                                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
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
                        params.put("TransID", transId);

                        return params;
                    }

                    @Override
                    protected Map<String, DataPart> getByteData() {
                        Map<String, DataPart> params = new HashMap<>();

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

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

//        new CustomAlertDialog.Builder()
//                .with(this)
//                .setTitle("")
//                .setDescription("Settlement successfully initiated")
//                .setPositiveButtonText(getResources().getString(R.string.ok))
//                .isCancelable(false)
//                .setListener(this)
//                .setTag("uploadsuccess")
//                .show();

    }
    public byte[] base64ToByteArray(String base64Data) {
        return Base64.decode(base64Data, Base64.DEFAULT);
    }

    private void Alert(String response) {
        try {
            if (alertFlag) {
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setTitle(context.getResources().getString(R.string.alert));
                builder.setMessage(response);
                builder.setCancelable(true);
                builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.cancel();
                    }
                });
                builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // callAllOfflineData();
                    }
                });
                AlertDialog alert = builder.create();
                alert.show();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    @RequiresApi(api = Build.VERSION_CODES.M)
    public void showSoftKeyboard(View view) {
        if (view.requestFocus()) {
            InputMethodManager imm = (InputMethodManager)
                    getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.showSoftInput(view, InputMethodManager.SHOW_IMPLICIT);
        }
    }
    private String addCurrencySign(String digits) {

        int minussign=0;
        String string = ""; // Your currency
        if(digits.toString().contains("-"))
        {
            digits= digits.toString().replace("-","");
            minussign=1;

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


        if( minussign==1)
        {
            string="-"+string;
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
}