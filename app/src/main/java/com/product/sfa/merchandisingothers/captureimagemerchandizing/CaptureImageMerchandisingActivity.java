package com.product.sfa.merchandisingothers.captureimagemerchandizing;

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
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.BuildConfig;
import com.product.sfa.R;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.login.LoginSharedPref;

import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.listeners.ImageCapturingCallBackListener;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageMerchandisingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ImageTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CaptureImageMerchandizingDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static com.product.sfa.utils.MyApplication.URL;

public class CaptureImageMerchandisingActivity extends AppCompact implements
        CustomVolleyRequest.OnCustomVolleyRequestCallBack, ImageCapturingCallBackListener, CustomAlertDialog.OnAlertButtonClickListeners {

    public static final String TAG = "captureImage";



    public static final String CAPTURE_IMAGE_BEFORE = "before";
    public static final String CAPTURE_IMAGE_AFTER = "after";
    private LogFile logFile;
    public ProgressBar progressBar;
    RecyclerView rv_imageTaken;
    RecyclerView.LayoutManager layoutManager;
    CaptureImageMerchandisingAdaptor captureImageMerchandisingAdaptor;
    private List<CaptureImageMerchandisingArrayList> captureImageMerchandisingArrayListList;
    private ImageView ivBack;
    private TextView tvActivityTitle, tvCount,tvSubmit,tvRemarks,tvCaptureType;
    EditText etNotes;
    String intentFlag, customerID, transaction_id, fromPage, note,captureType;
    RelativeLayout rlBack,rlPreviousCaptures;
    String currentPhotoPath = "";
    Spinner spType;
    ArrayList<SpinnerDataModel> spTypeList;
    SpinnerAdapter spTypeAdapter;
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        intentFlag = savedInstanceState.getString("intentFlag");
        currentPhotoPath = savedInstanceState.getString("currentPhotoPath");
        customerID = savedInstanceState.getString("custID");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("intentFlag", intentFlag);
        outState.putString("currentPhotoPath", currentPhotoPath);
        outState.putString("custID", customerID);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("intentFlag")) {
            intentFlag = getIntent().getStringExtra("intentFlag");
            customerID = getIntent().getStringExtra("custID");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        CaptureImageMerchandisingTableAdapter.init(this);
        ImageTableAdapter.init(this);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_capture_image_merchandizing);
        new DismissKeyboard(this, findViewById(R.id.inf_parent));
        getIntentValues();
        cast();
        initViews();
        setSpinnerType();
        action();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    public void onBackPressed() {
        if (fromPage.equals("customerOperation")) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle("")
                .setDescription(getString(R.string.do_u_want_to_exit))
                .setPositiveButtonText(getString(R.string.yes))
                .setNegativeButtonText(getString(R.string.no))
                .isCancelable(true)
                .setListener(this)
                .setTag("back")
                .show();
        }else{
            finish();
        }
    }

    private void setSpinnerType() {
        captureType = CaptureImageMerchandisingTableAdapter.getCaptureType(intentFlag, transaction_id);
        String type = "";
        if(captureType.equals("G")){
            type =  "General";
        }else if(captureType.equals("F")){
            type =  "Flyer";
        }
        int pos = 0;
        String[] sections = {getResources().getString(R.string.Select_type), getResources().getString(R.string.General), getResources().getString(R.string.Flyer)};
        spTypeList.clear();
        for (int i = 0; i < sections.length; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            if (fromPage.equals("customerOperation")) {
                if (type.equals(model.getName())) {
                    pos = i;
                }
            }

            spTypeList.add(model);
        }
        spTypeAdapter = new SpinnerAdapter(CaptureImageMerchandisingActivity.this, spTypeList);
        spType.setAdapter(spTypeAdapter);
        spType.setSelection(pos);
    }


    public void cast() {
        rv_imageTaken = findViewById(R.id.rv_imageTaken);
        tvSubmit = findViewById(R.id.tv_Submit);
        etNotes = findViewById(R.id.et_notes_capture);
        tvRemarks = findViewById(R.id.tv_notes);
        tvCaptureType = findViewById(R.id.tv_capture_type);
        tvCount = findViewById(R.id.tv_note_count_capture);
        spType = findViewById(R.id.sp_type);
        rlPreviousCaptures = findViewById(R.id.rl_Previous_captures);
        spTypeList = new ArrayList<>();
        layoutManager = new GridLayoutManager(this, 4);
        rv_imageTaken.setLayoutManager(layoutManager);
        rv_imageTaken.setAdapter(captureImageMerchandisingAdaptor);
        captureImageMerchandisingArrayListList = new ArrayList<>();
        captureImageMerchandisingAdaptor = new CaptureImageMerchandisingAdaptor(captureImageMerchandisingArrayListList, this, fromPage);
        rv_imageTaken.setAdapter(captureImageMerchandisingAdaptor);

        View ablView = findViewById(R.id.abl_customer_selection);
        ivBack = ablView.findViewById(R.id.iv_back);
        rlBack = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
    }

    private void initViews() {
        if (fromPage.equals("customerOperation")) {
            if (intentFlag.equals("after")) {
                tvActivityTitle.setText(R.string.capture_image_after_merchandising);
            } else {
                tvActivityTitle.setText(R.string.Image_Capture);
            }
            rlPreviousCaptures.setVisibility(View.VISIBLE);
        }else if(fromPage.equals("ah") || fromPage.equals("ahHome")){
            if (intentFlag.equals("after")) {
                tvActivityTitle.setText(R.string.AH_Final_Image_Capture);
            } else {
                tvActivityTitle.setText(R.string.AH_Image_Capture);
            }
            rlPreviousCaptures.setVisibility(View.GONE);

            tvCaptureType.setVisibility(View.VISIBLE);
            spType.setVisibility(View.GONE);
            etNotes.setFocusable(false);
            tvCount.setVisibility(View.GONE);
        }else if(fromPage.equals("kpi")){
            if (intentFlag.equals("after")) {
                tvActivityTitle.setText(R.string.KPI_Final_Image_Capture);
            } else {
                tvActivityTitle.setText(R.string.KPI_Image_Capture);
            }
            rlPreviousCaptures.setVisibility(View.GONE);

            tvCaptureType.setVisibility(View.VISIBLE);
            spType.setVisibility(View.GONE);
            etNotes.setFocusable(false);
            tvCount.setVisibility(View.GONE);
        }
        tvSubmit.setVisibility(View.GONE);
        recyclerViewLoadData();
    }

    public void action() {

        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (fromPage.equals("customerOperation")) {
                    new CustomAlertDialog.Builder()
                            .with(CaptureImageMerchandisingActivity.this)
                            .setTitle("")
                            .setDescription(getString(R.string.do_u_want_to_exit))
                            .setPositiveButtonText(getString(R.string.yes))
                            .setNegativeButtonText(getString(R.string.no))
                            .isCancelable(true)
                            .setListener(CaptureImageMerchandisingActivity.this)
                            .setTag("back")
                            .show();
                }else{
                    finish();
                }
            }
            });
//        tvActivityTitle.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if (fromPage.equals("customerOperation")) {
//                    new CustomAlertDialog.Builder()
//                            .with(CaptureImageMerchandisingActivity.this)
//                            .setTitle("")
//                            .setDescription(getString(R.string.do_u_want_to_exit))
//                            .setPositiveButtonText(getString(R.string.yes))
//                            .setNegativeButtonText(getString(R.string.no))
//                            .isCancelable(true)
//                            .setListener(CaptureImageMerchandisingActivity.this)
//                            .setTag("back")
//                            .show();
//                }else {
//                    finish();
//                }
//            }
//        });

        tvSubmit.setOnClickListener(view -> {
            if (spTypeList.get(spType.getSelectedItemPosition()).getName().equals(getResources().getString(R.string.select_type))) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_capture_type), getResources().getString(R.string.ok), "", "", "");
            }else {
                new CustomAlertDialog.Builder()
                        .with(this)
                        .setTitle("")
                        .setDescription(getString(R.string.Do_you_want_to_save))
                        .setPositiveButtonText(getString(R.string.yes))
                        .setNegativeButtonText(getString(R.string.no))
                        .isCancelable(true)
                        .setListener(this)
                        .setTag("save")
                        .show();
            }

        });
        etNotes.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                tvCount.setText(etNotes.getText().length() + "/120");
                if (!etNotes.getText().toString().equals(note)) {
                    tvSubmit.setVisibility(View.VISIBLE);
                }
            }
        });
        rlPreviousCaptures.setOnClickListener(view -> {
            Intent intent = new Intent(CaptureImageMerchandisingActivity.this, FlyerListActivity.class);
            intent.putExtra("custID", customerID);
            startActivity(intent);
        });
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
            note = CaptureImageMerchandisingTableAdapter.getNote(intentFlag, transaction_id);
            String Type = CaptureImageMerchandisingTableAdapter.getCaptureType(intentFlag, transaction_id);
            clearListFromAdapter();
            ArrayList<ImageDataModel> list = ImageTableAdapter.getListOfImage(intentFlag, transaction_id);
            for (int i = 0; i < list.size(); i++) {
                ByteArrayInputStream imageStream = new ByteArrayInputStream(list.get(i).getImage());
                Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
                CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
                model.setImage(bitmapImage);
                captureImageMerchandisingArrayListList.add(model);
            }
            if (fromPage.equals("customerOperation")) {
                Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                        R.drawable.addimage);
                CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
                model.setImage(icon);
                captureImageMerchandisingArrayListList.add(model);
            }
            etNotes.setText(note);

            String value ="";
        if(Type.equals("G")){
            value =  "General";
        }else if(Type.equals("F")){
            value =  "Flyer";
        }
            tvCaptureType.setText(value);

            if (fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("kpi")) {
                if (note.equals("")) {
                    etNotes.setVisibility(View.GONE);
                    tvRemarks.setVisibility(View.GONE);
                } else {
                    etNotes.setVisibility(View.VISIBLE);
                    etNotes.setText(note);
                }
            }


            captureImageMerchandisingAdaptor.notifyDataSetChanged();
        }
 //   }

    private void clearListFromAdapter() {
        if (captureImageMerchandisingAdaptor != null) {
            captureImageMerchandisingArrayListList.clear();
            captureImageMerchandisingAdaptor.notifyDataSetChanged();
        }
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
                                int pos = captureImageMerchandisingArrayListList.size() - 1;
                                captureImageMerchandisingArrayListList.remove(pos);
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
                                CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
//                                model.setImage(myBitmap);
                                model.setImage(rotatedBitmap);
                                captureImageMerchandisingArrayListList.add(model);
                                if (fromPage.equals("customerOperation")) {
                                    Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                                            R.drawable.addimage);
                                    CaptureImageMerchandisingArrayList model1 = new CaptureImageMerchandisingArrayList();
                                    model1.setImage(icon);
                                    captureImageMerchandisingArrayListList.add(model1);
                                    tvSubmit.setVisibility(View.VISIBLE);
                                }
                                captureImageMerchandisingAdaptor.notifyDataSetChanged();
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
                        int pos = captureImageMerchandisingArrayListList.size() - 1;
                        captureImageMerchandisingArrayListList.remove(pos);
                        Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(),
                                imageUri);
                        bitmap = getResizedBitmap(bitmap, 1024);
//                        bitmap = rotateImage(bitmap, 90);
                //        captureImageMerchandisingArrayListList.remove(captureImageMerchandisingArrayListList.size() - 1);
                        CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
                        model.setImage(bitmap);
                        captureImageMerchandisingArrayListList.add(model);
                        if (fromPage.equals("customerOperation")) {
                            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                                    R.drawable.addimage);
                            CaptureImageMerchandisingArrayList model1 = new CaptureImageMerchandisingArrayList();
                            model1.setImage(icon);
                            captureImageMerchandisingArrayListList.add(model1);
                            tvSubmit.setVisibility(View.VISIBLE);
                        }
                        captureImageMerchandisingAdaptor.notifyDataSetChanged();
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


    //uploading image to server
    private void uploadImage() {

        ArrayList<ImageDataModel> list = ImageTableAdapter.getListByImageNotUploaded(intentFlag, transaction_id);
        if (list.size() != 0) {
            //   for (int i = 0; i < list.size(); i++) {
            String imgBase64 = Base64.encodeToString(list.get(0).getImage(), Base64.DEFAULT);
            int[] val = {list.get(0).getId(), list.size() - 1};
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            imageUploadPhpCall(StartEndDayProcessSharedPref.getUdpId(), customerID, imgBase64, val);
            //  }
        } else {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            imageUrlUploadPhpCall();
        }
    }

    private void imageUploadPhpCall(String dphID, String custID, String base64, int[] val) {
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.uploadImagePHP)
                .setKeys(Constants.uploadImageRequestKeys)
                .setValues(new String[]{base64, LoginSharedPref.getUsrId(), dphID, custID,
                        getString(R.string.datakey)})
                .setTag(Constants.uploadImageTag)
                .setListener(this)
                .setSupplementary(val)
                .start();
        if (logFile != null) {
            logFile.generateHeadLineLog(Constants.uploadImageTag);
            logFile.generateKeyValueLog("PHP", Constants.uploadImagePHP);
          //  logFile.generateKeyValueLog("base64", base64);
            logFile.generateKeyValueLog("userid", LoginSharedPref.getUsrId());
            logFile.generateKeyValueLog("dphID", dphID);
            logFile.generateKeyValueLog("custID", custID);
            logFile.generateKeyValueLog("Status", "called");
        }
    }

    private void imageUrlUploadPhpCall() {

        String url;
        if (intentFlag.equals(CAPTURE_IMAGE_AFTER)) {
            url = URL + Constants.uploadAfterImageUrlPHP;
        } else {
            url = URL + Constants.uploadBeforeImageUrlPHP;
        }
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(url)
                .setKeys(Constants.uploadImageUrlRequestKeys)
                .setValues(new String[]{String.valueOf(createJson()), getString(R.string.datakey),LoginSharedPref.getRotCompanyCode()})
                .setTag(Constants.uploadImageUrlTag)
                .setListener(this)
                .setExcludePrinting("Image")
                .start();

        if (logFile != null) {
            logFile.generateHeadLineLog(Constants.uploadImageUrlTag);
            logFile.generateKeyValueLog("PHP", Constants.uploadAfterImageUrlPHP);
            logFile.generateKeyValueLog("json", String.valueOf(createJson()));
            logFile.generateKeyValueLog("Status", "called");
        }
    }

    private JSONArray createJson() {
        ArrayList<ImageDataModel> list = ImageTableAdapter.getListforUploadAll(intentFlag, transaction_id);
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("cusID", customerID);
                obj.put("usrID", LoginSharedPref.getUsrId());
                obj.put("dphID", StartEndDayProcessSharedPref.getUdpId());
                obj.put("Image", list.get(i).getImgUrl());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d(TAG, "createJson: " + jsonArray);
        return jsonArray;

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values,
                                             Object tag, Object supplementary, String url) {

        if (logFile != null) {
            logFile.generateHeadLineLog((String) tag);
            logFile.generateKeyValueLog("Response", response);
        }
        if (tag == Constants.uploadImageTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                new CustomToast.Builder()
                        .with(this)
                        .setDescription(getResources().getString(R.string.Failed_to_upload_image))
                        .setDuration(Toast.LENGTH_SHORT)
                        .setGravity(Gravity.CENTER)
                        .isError(true)
                        .show();
                progressBar.dismiss();
            } else {
                int[] array = (int[]) supplementary;

                ImageTableAdapter.updateUploadStatus("Y", response, array[0]);
                uploadImage();
//                if (array[1] == 1) {
//                    imageUrlUploadPhpCall();
//                }
            }
        } else if (tag == Constants.uploadImageUrlTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                Loggable.d(TAG, "onVolleySuccessEventListener: 1");
                new CustomToast.Builder()
                        .with(this)
                        .setDescription(getResources().getString(R.string.Failed_to_upload_image))
                        .setDuration(Toast.LENGTH_SHORT)
                        .setGravity(Gravity.CENTER)
                        .isError(true)
                        .show();
                progressBar.dismiss();
            } else {
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.uploadImageUrlJson,
                        Constants.JSON_ARRAY_RESULT);
                progressBar.dismiss();
                if (res[0][1].equals("Images Uploaded Successfully")) {
                    CaptureImageMerchandisingTableAdapter.updateUploadStatus("Y", transaction_id);
                    new CustomAlertDialog.Builder()
                            .with(this)
                            .setTitle("")
                            .setDescription(getResources().getString(R.string.Images_Uploaded_Successfully))
                            .setPositiveButtonText(getResources().getString(R.string.ok))
                            .isCancelable(false)
                            .setListener(this)
                            .setTag("success")
                            .show();

                }else{
                    new CustomToast.Builder()
                            .with(this)
                            .setDescription(getResources().getString(R.string.Failed_to_upload_image))
                            .setDuration(Toast.LENGTH_SHORT)
                            .setGravity(Gravity.CENTER)
                            .isError(true)
                            .show();
                }


            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values,
                                           Object tag, Object supplementary, String url) {
        if (logFile != null) {
            logFile.generateHeadLineLog((String) tag);
            logFile.generateKeyValueLog("Response", errorMessage);
        }
        if (tag == Constants.uploadImageTag) {
            Loggable.d(TAG, "onVolleyErrorEventListener: " + errorMessage);
            progressBar.dismiss();
        } else if (tag == Constants.uploadImageUrlTag) {
            Loggable.d(TAG, "onVolleyErrorEventListener: " + errorMessage);
            progressBar.dismiss();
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
        CaptureImageMerchandisingArrayList list = captureImageMerchandisingArrayListList.get(pos);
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
        captureImageMerchandisingArrayListList.remove(pos);
        tvSubmit.setVisibility(View.VISIBLE);
        captureImageMerchandisingAdaptor.notifyDataSetChanged();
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("save")) {
            saveData();

//            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//            if (status.isConnected() != null) {
//                uploadImage();
//            } else {
////                new CustomAlertDialog.Builder()
////                        .with(this)
////                        .setTitle("Success")
////                        .setDescription("Images Uploaded Successfully")
////                        .setPositiveButtonText("OK")
////                        .isCancelable(false)
////                        .setListener(this)
////                        .setTag("success")
////                        .show();
//
//
//            }
        } else if (String.valueOf(tag).equals("success")) {
            finish();
        } else if (String.valueOf(tag).equals("back")) {
            finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("save")) {

        }
    }

    public void saveData() {
        CaptureImageMerchandisingTableAdapter.deleteOneRecord(intentFlag, transaction_id);
        ImageTableAdapter.deleteOneRecord(intentFlag, transaction_id);
        int pos = captureImageMerchandisingArrayListList.size() - 1;
        captureImageMerchandisingArrayListList.remove(pos);
        for (int i = 0; i < captureImageMerchandisingArrayListList.size(); i++) {
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            captureImageMerchandisingArrayListList.get(i).getImage().compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();
            ImageDataModel model = new ImageDataModel();
            model.setTransactionId(transaction_id);
            model.setImage(byteArray);
            model.setFlag(intentFlag);
            model.setCusId(customerID);
            model.setPROCESS_ID("");
            ImageTableAdapter.insertAllCaptureImage(model);

        }
        String type = "";
        CaptureImageMerchandizingDataModel model = new CaptureImageMerchandizingDataModel();
        model.setTransactionId(transaction_id);
        model.setCustId(customerID);
        model.setRemark(etNotes.getText().toString().trim());
        model.setFlag(intentFlag);
        model.setRemark(etNotes.getText().toString().trim());
        if(spTypeList.get(spType.getSelectedItemPosition()).getName().equals(getResources().getString(R.string.General))){
            type = "G";
        }else if(spTypeList.get(spType.getSelectedItemPosition()).getName().equals(getResources().getString(R.string.Flyer))){
            type = "F";
        }
        model.setCaptureType(type);
        CaptureImageMerchandisingTableAdapter.insertAllCaptureImage(model);
        Toast.makeText(this, getResources().getString(R.string.Images_Saved_Successfully), Toast.LENGTH_SHORT).show();
        finish();
    }
}