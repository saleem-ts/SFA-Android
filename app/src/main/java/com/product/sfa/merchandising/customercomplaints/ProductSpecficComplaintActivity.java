package com.product.sfa.merchandising.customercomplaints;

import static java.util.Calendar.DAY_OF_MONTH;
import static java.util.Calendar.MONTH;
import static java.util.Calendar.YEAR;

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
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.BuildConfig;
import com.product.sfa.R;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.listeners.ImageCapturingCallBackListener;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.master.merchandising.ComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ProductComplaintTempImageTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ComplaintsDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ProductComplaintTempImageModels;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ProductSpecficComplaintActivity extends AppCompact implements
        CustomAlertDialog.OnAlertButtonClickListeners, ImageCapturingCallBackListener {

    ImageView ivBackBtn;
    private TextView tvActivityTitle,tvConfirm;
    String prdID, prdName, sctCode, brdName, catName, catNameAR, sctName, date = "", code, compltId, remark, pkey;
    int pos;
    Boolean isEdit;
    TextView tv_ps_row1, tv_ps_row2, tv_ps_row3,tv_ps_row4;
    CardView cvDatePicker;
    TextView tvDate;
    EditText etBatch, etRemark;
    RecyclerView rv_img;
    RecyclerView.LayoutManager layoutManager;
    CaptureImagePrdSpecAdaptor imagePrdSpecAdaptor;
    private List<CaptureImageMerchandisingArrayList> captureImagePrdSpecList;
    Spinner spCompliantNatureProduct;
    ArrayList<SpinnerDataModel> productComplaintsList;
    SpinnerAdapter productComplaintsAdapter;
    String fromPage;
    ArrayList<Bitmap> imageTaken = new ArrayList<>();
    TextView tvSpinnerData;
    LanguageManager languageManager;
    RelativeLayout rlBack;

    TextView tvCnfrm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            ComplaintsTableAdapter.init(this);
            ProductComplaintTempImageTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_product_specfic_complaint);
            new DismissKeyboard(this, findViewById(R.id.cc_pscc_parent));
            getIntentValues();
            cast();
            action();
            initValuesToViews();
            setSpinnerComplaintProduct();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    @Override
    public void onBackPressed() {
        if (fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("kpi") ) {
            finish();
        } else {
            new CustomAlertDialog.Builder()
                    .with(ProductSpecficComplaintActivity.this)
                    .setTitle("")
                    .setDescription(getResources().getString(R.string.Do_you_want_to_exit))
                    .setPositiveButtonText(getResources().getString(R.string.yes))
                    .setNegativeButtonText(getResources().getString(R.string.no))
                    .isCancelable(true)
                    .setListener(ProductSpecficComplaintActivity.this)
                    .setTag("back")
                    .show();
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("prdID")) {
            prdID = getIntent().getStringExtra("prdID");
            prdName = getIntent().getStringExtra("prdName");
            sctCode = getIntent().getStringExtra("sctCode");
            brdName = getIntent().getStringExtra("brdName");
            catName = getIntent().getStringExtra("catName");
            catNameAR = getIntent().getStringExtra("catNameAr");
            sctName = getIntent().getStringExtra("sctName");

            pos = getIntent().getIntExtra("pos", -1);
            isEdit = getIntent().getBooleanExtra("isEdit", false);
            date = getIntent().getStringExtra("date");
            code = getIntent().getStringExtra("code");
            compltId = getIntent().getStringExtra("compltId");
            remark = getIntent().getStringExtra("remark");
            pkey = getIntent().getStringExtra("pkey");
            fromPage = getIntent().getStringExtra("fromPage");
            //    captureImagePrdSpecList.addAll((List<CaptureImageMerchandisingArrayList>) getIntent().getSerializableExtra("image"));
            //   imageTaken.addAll((ArrayList<Bitmap>) getIntent().getSerializableExtra("image"));
            //   imageTaken = (ArrayList<Bitmap>) getIntent().getSerializableExtra("image");


        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        prdID = savedInstanceState.getString("prdID");
        prdName = savedInstanceState.getString("prdName");
        sctCode = savedInstanceState.getString("sctCode");
        brdName = savedInstanceState.getString("brdName");
        catName = savedInstanceState.getString("catName");
        sctName = savedInstanceState.getString("sctName");

        pos = savedInstanceState.getInt("pos");
        isEdit = savedInstanceState.getBoolean("isEdit");
        date = savedInstanceState.getString("date");
        code = savedInstanceState.getString("code");
        compltId = savedInstanceState.getString("compltId");
        remark = savedInstanceState.getString("remark");
        pkey = savedInstanceState.getString("pkey");
        fromPage = savedInstanceState.getString("fromPage");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("prdID", prdID);
        outState.putString("prdName", prdName);
        outState.putString("sctCode", sctCode);
        outState.putString("brdName", brdName);
        outState.putString("catName", catName);
        outState.putString("sctName", sctName);

        outState.putInt("pos", pos);
        outState.putBoolean("isEdit", isEdit);
        outState.putString("date", date);
        outState.putString("code", code);
        outState.putString("compltId", compltId);
        outState.putString("remark", remark);
        outState.putString("pkey", pkey);
        outState.putString("fromPage", fromPage);


    }

    private void cast() {
        try {

            View abView = findViewById(R.id.abl_prd_spec_comp);
            ivBackBtn = abView.findViewById(R.id.iv_back);
            rlBack = abView.findViewById(R.id.rl_back);
            tvActivityTitle = abView.findViewById(R.id.tv_activity_title);
            tv_ps_row1 = findViewById(R.id.tv_ps_row1);
            tv_ps_row2 = findViewById(R.id.tv_ps_row2);
            tv_ps_row3 = findViewById(R.id.tv_ps_row3);
            tv_ps_row4 = findViewById(R.id.tv_row11);
            cvDatePicker = findViewById(R.id.cv_ps_date_picker);
            tvDate = findViewById(R.id.tv_ps_production_date);
            spCompliantNatureProduct = findViewById(R.id.sp_ps_complaint_nature);
            etBatch = findViewById(R.id.et_ps_batch_code);
            etRemark = findViewById(R.id.et_product_remarks);
            // cvConfirm = findViewById(R.id.cv_ps_confirm);
            tvConfirm = findViewById(R.id.tv_Confirm);
            tvSpinnerData = findViewById(R.id.tv_ps_spinnerData);
            rv_img = findViewById(R.id.rv_prd_cmp_img);
            captureImagePrdSpecList = new ArrayList<>();
            layoutManager = new GridLayoutManager(this, 4);
            rv_img.setLayoutManager(layoutManager);
            imageTaken = new ArrayList<>();
            //  imagePrdSpecAdaptor = new CaptureImagePrdSpecAdaptor(captureImagePrdSpecList, this);
            imagePrdSpecAdaptor = new CaptureImagePrdSpecAdaptor(imageTaken, this, fromPage);
            rv_img.setAdapter(imagePrdSpecAdaptor);

            //tvCnfrm = findViewById(R.id.tv_cnfrm_add_complaint);

            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void initValuesToViews() {
        try {

            if (fromPage.equals("ah") || fromPage.equals("ahHome")) {
                tvActivityTitle.setText(getResources().getString(R.string.AH_Product_Specific_Complaint));
                etBatch.setFocusable(false);
                tvSpinnerData.setVisibility(View.VISIBLE);
                spCompliantNatureProduct.setVisibility(View.GONE);
                tvConfirm.setVisibility(View.GONE);
                etRemark.setFocusable(false);

            } else if (fromPage.equals("kpi")) {
                tvActivityTitle.setText(getResources().getString(R.string.KPI_Customer_Complaints));
                etBatch.setFocusable(false);
                tvSpinnerData.setVisibility(View.VISIBLE);
                spCompliantNatureProduct.setVisibility(View.GONE);
                tvConfirm.setVisibility(View.GONE);
                etRemark.setFocusable(false);

            } else {
                tvActivityTitle.setText(getResources().getString(R.string.Product_Specific_Complaint));
                tvSpinnerData.setVisibility(View.GONE);
            }

            tv_ps_row1.setText(sctCode);
            tv_ps_row4.setText(brdName);
            tv_ps_row2.setText(prdName);
            tv_ps_row3.setText(catName + "  |  " + sctName);

            if (isEdit) {
                tvDate.setText(date);
                etBatch.setText(code);
                etRemark.setText(remark);
                imageTaken.clear();
                imageTaken.addAll(ProductComplaintTempImageTableAdapter.getListOfBitmapImage(prdID));
                if (fromPage.equals("customerOperation")) {
                    Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                            R.drawable.ic_attach_image);
                    imageTaken.add(icon);
                }
                imagePrdSpecAdaptor.notifyDataSetChanged();

            } else {

                captureImagePrdSpecList.clear();
                Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                        R.drawable.ic_attach_image);
                CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
                model.setImage(icon);
                captureImagePrdSpecList.add(model);

                imageTaken.add(icon);
                imagePrdSpecAdaptor.notifyDataSetChanged();

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void action() {
        try {
            rlBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("kpi")) {
                        finish();
                    } else {
                        new CustomAlertDialog.Builder()
                                .with(ProductSpecficComplaintActivity.this)
                                .setTitle("")
                                .setDescription(getResources().getString(R.string.Do_you_want_to_exit))
                                .setPositiveButtonText(getResources().getString(R.string.yes))
                                .setNegativeButtonText(getResources().getString(R.string.no))
                                .isCancelable(true)
                                .setListener(ProductSpecficComplaintActivity.this)
                                .setTag("back")
                                .show();
                    }
                }
            });
//        tvActivityTitle.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                if (fromPage.equals("ah")) {
//                    finish();
//                } else {
//                    new CustomAlertDialog.Builder()
//                            .with(ProductSpecficComplaintActivity.this)
//                            .setTitle("")
//                            .setDescription(getResources().getString(R.string.Do_you_want_to_exit))
//                            .setPositiveButtonText(getResources().getString(R.string.yes))
//                            .setNegativeButtonText(getResources().getString(R.string.no))
//                            .isCancelable(true)
//                            .setListener(ProductSpecficComplaintActivity.this)
//                            .setTag("back")
//                            .show();
//                }
//            }
//        });
            cvDatePicker.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (fromPage.equals("customerOperation")) {
                        showDatePicker(tvDate);
                    }

                }
            });
            tvConfirm.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (checkProductComplaintEntries()) {
                        int selected = spCompliantNatureProduct.getSelectedItemPosition();
                        Intent intent = new Intent("prdSpec");
                        intent.putExtra("pos", pos);
                        intent.putExtra("prdID", prdID);
                        intent.putExtra("prdName", prdName);
                        intent.putExtra("sctCode", sctCode);
                        intent.putExtra("brdName", brdName);
                        intent.putExtra("catName", catName);
                        intent.putExtra("catNameAR", catNameAR);
                        intent.putExtra("sctName", sctName);
                        intent.putExtra("date", tvDate.getText().toString());
                        intent.putExtra("batchCode", etBatch.getText().toString());
                        intent.putExtra("complaintsID", productComplaintsList.get(selected).getId());
                        intent.putExtra("complaintName", productComplaintsList.get(selected).getName());
                        intent.putExtra("remark", etRemark.getText().toString());

                        imageTaken.remove(imageTaken.size() - 1);
                        ProductComplaintTempImageTableAdapter.deleteRecordById(prdID);
                        for (int i = 0; i < imageTaken.size(); i++) {
                            ProductComplaintTempImageModels model = new ProductComplaintTempImageModels();
                            model.setPrd_id(prdID);
                            ByteArrayOutputStream stream = new ByteArrayOutputStream();
                            imageTaken.get(i).compress(Bitmap.CompressFormat.JPEG, 100, stream);
                            byte[] byteArray = stream.toByteArray();
                            model.setImage(byteArray);
                            ProductComplaintTempImageTableAdapter.insertAllCaptureImage(model);
                        }
                        LocalBroadcastManager.getInstance(ProductSpecficComplaintActivity.this).sendBroadcast(intent);
                        finish();

                    }
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("back")) {
            finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    private void showDatePicker(final TextView textView) {

        changeLanguage("en");

        Calendar c = Calendar.getInstance();
        final int mYear; //c.get(YEAR);
        final int mMonth; //c.get(MONTH);
        final int mDay;//c.get(DAY_OF_MONTH);
        if (date != "") {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateTimeModel.DD_MMM_YYYY_2, Locale.US);
            try {
                Date date1 = simpleDateFormat.parse(date);
                c.setTime(date1);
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
                    String dateTime = String.format(Locale.ENGLISH, "%d-%02d-%02d",
                            year, (monthOfYear + 1), dayOfMonth);
                    DateTimeModel model = new DateTimeModel();
                    model.setValue(dateTime);
                    model.setFromFormat(DateTimeModel.YYYY_MM_DD);
                    model.setToFormat(DateTimeModel.DD_MMM_YYYY_2);
                    String parsedDate = DateTimeUtils.parseTwoDateFormats(model);
                    textView.setText(parsedDate);
                    if (languageManager.getLang().equals("ar")) {
                        changeLanguage("ar");
                    }
                }, mYear, mMonth, mDay);

        dialog.getDatePicker().setMaxDate(System.currentTimeMillis());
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


    private void setSpinnerComplaintProduct() {
        try {
            int pos1 = 0;
            productComplaintsList = new ArrayList<>();
            ArrayList<ComplaintsDataModel> data = ComplaintsTableAdapter.getComplaintByType("P");
            for (int i = -1; i < data.size(); i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                if (i == -1) {
                    model.setName(getResources().getString(R.string.Select_Complaint));
                    model.setId("0");
                } else {
                    if (languageManager.getLang().equals("en")) {
                        model.setName(data.get(i).getCmnName());
                    } else {
                        model.setName(data.get(i).getCmnNameArabic());
                    }
                    model.setId(data.get(i).getCmnID());
                    if (isEdit) {
                        if (data.get(i).getCmnID().equals(compltId)) {
                            pos1 = i + 1;
                        }
                    }
                }
                productComplaintsList.add(model);
            }
            productComplaintsAdapter = new SpinnerAdapter(ProductSpecficComplaintActivity.this, productComplaintsList);
            spCompliantNatureProduct.setAdapter(productComplaintsAdapter);
            if (isEdit) {
                spCompliantNatureProduct.setSelection(pos1);
                tvSpinnerData.setText(productComplaintsList.get(pos1).getName());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private Boolean checkProductComplaintEntries() {

        int selected = spCompliantNatureProduct.getSelectedItemPosition();
        String id = productComplaintsList.get(selected).getId();

        if (String.valueOf(tvDate.getText()).length() == 0) {
            customAlert(getResources().getString(R.string.Enter_product_date));

            return false;
        } else if (etBatch.getText().toString().isEmpty()) {
            customAlert(getResources().getString(R.string.Enter_Batch_code));

            return false;
        } else if (id.equals("0")) {
            customAlert(getResources().getString(R.string.Select_Product_Complaint_type));
            return false;
        } else if (etRemark.getText().toString().isEmpty()) {
            customAlert(getResources().getString(R.string.Enter_product_remarks));
            return false;
        } else {
            Loggable.d(getResources().getString(R.string.All_Filled));
            return true;
        }
    }

    private void customAlert(String desc) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(getResources().getString(R.string.alert))
                .setDescription(desc)
                .setPositiveButtonText(getResources().getString(R.string.ok))
                .isCancelable(true)
                .setListener(ProductSpecficComplaintActivity.this)
                .setTag("Mandatory")
                .show();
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
            //  CaptureImageMerchandisingArrayList list = captureImagePrdSpecList.get(pos);
            //   Bitmap imageBitmap = list.getImage();
            Bitmap imageBitmap = imageTaken.get(pos);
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void deleteImage(int pos) {
        imageTaken.remove(pos);
        //   captureImagePrdSpecList.remove(pos);
        imagePrdSpecAdaptor.notifyDataSetChanged();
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

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            switch (requestCode) {
                case 101:
                    if (resultCode == RESULT_OK) {
                        File imgFile = new File(currentPhotoPath);
                        if (imgFile.exists()) {
                            int pos = imageTaken.size() - 1;
                            imageTaken.remove(pos);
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
//                        myBitmap = rotateImage(myBitmap, 90);
//                        imageTaken.add(myBitmap);
                            imageTaken.add(rotatedBitmap);
                            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                                    R.drawable.ic_attach_image);
                            imageTaken.add(icon);
                            imagePrdSpecAdaptor.notifyDataSetChanged();
                        }
//                    Bundle extras = data.getExtras();
//                    if (extras != null) {
//
// //                       Bitmap imageBitmap = (Bitmap) extras.get("data");
////                        if (imageBitmap != null) {
//////                            int pos = captureImagePrdSpecList.size() - 1;
//////                            captureImagePrdSpecList.remove(pos);
////                            int pos = imageTaken.size() - 1;
////                            imageTaken.remove(pos);
////
//////                            CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
//////                            model.setImage(imageBitmap);
//////                            captureImagePrdSpecList.add(model);
////                            imageTaken.add(imageBitmap);
////
////                            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
////                                    R.drawable.ic_attach_image);
//////                            CaptureImageMerchandisingArrayList model1 = new CaptureImageMerchandisingArrayList();
//////                            model1.setImage(icon);
//////                            captureImagePrdSpecList.add(model1);
////                            imageTaken.add(icon);
////                            imagePrdSpecAdaptor.notifyDataSetChanged();
////
//////                            ByteArrayOutputStream stream = new ByteArrayOutputStream();
//////                            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//////                            byte[] byteArray = stream.toByteArray();
//////                            CaptureImageMerchandizingDataModel model = new CaptureImageMerchandizingDataModel();
//////                            model.setTransactionId(transaction_id);
//////                            model.setDphId(StartEndProcessSharedPref.getDphId());
//////                            model.setCustId(customerID);
//////                            model.setImage(byteArray);
//////                            model.setFlag(intentFlag);
//////                            CaptureImageMerchandisingTableAdapter.insertAllCaptureImage(model);
//////                            recyclerViewLoadData();
////                        } else {
////                            setResultCancelled();
////                        }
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
//                        int pos = captureImagePrdSpecList.size() - 1;
//                        captureImagePrdSpecList.remove(pos);
                            int pos = imageTaken.size() - 1;
                            imageTaken.remove(pos);
                            Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(),
                                    imageUri);
                            bitmap = getResizedBitmap(bitmap, 1024);
//                        bitmap = rotateImage(bitmap, 90);
                            //      captureImagePrdSpecList.remove(captureImagePrdSpecList.size() - 1);
//                        CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
//                        model.setImage(bitmap);
//                        captureImagePrdSpecList.add(model);
                            imageTaken.add(bitmap);

                            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                                    R.drawable.ic_attach_image);
//                            CaptureImageMerchandisingArrayList model1 = new CaptureImageMerchandisingArrayList();
//                            model1.setImage(icon);
                            //  captureImagePrdSpecList.add(model1);
                            imageTaken.add(icon);


                            imagePrdSpecAdaptor.notifyDataSetChanged();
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
                default:
                    setResultCancelled();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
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
}