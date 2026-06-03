package com.product.sfa.KPIs;


import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.pdf.PdfDocument;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.util.Base64;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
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
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingArrayList;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.listeners.ImageCapturingCallBackListener;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.ImagePdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ImageSignCopyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageMerchandisingTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;
import com.product.sfa.utils.volley.BitmapUtils;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.VolleyMultipartRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.DocumentUploadPHP;
import static com.product.sfa.utils.volley.Constants.InsDocumentPdfPHP;
import static com.product.sfa.utils.volley.Constants.uploadPendingCompletePHP;
import static com.product.sfa.utils.volley.Constants.uploadPendingImageCompleteTag;
import static com.product.sfa.utils.volley.Constants.uploadPendingImageTag;
import static com.product.sfa.utils.volley.Constants.uploadPendingPHP;

public class StampedDocumentImgCaptureActivity extends AppCompact implements ImageCapturingCallBackListener, CustomAlertDialog.OnAlertButtonClickListeners {

    public static final String TAG = "captureImage";



    public static final String CAPTURE_IMAGE_BEFORE = "before";
    public static final String CAPTURE_IMAGE_AFTER = "after";
    private LogFile logFile;
    public ProgressBar progressBar;
    public ProgressBar progressBarDocument;
    RecyclerView rv_imageTaken;
    RecyclerView.LayoutManager layoutManager;
    CaptureImageMerchandisingAdaptor captureImageMerchandisingAdaptor;
    private List<CaptureImageMerchandisingArrayList> captureImageMerchandisingArrayListList;
    TextView tvSummit,tvRemarks;
    private ImageView ivBack;
    private TextView tvActivityTitle, tvCount;
    EditText etNotes;
    RelativeLayout rlTitle,rl_back;
    String intentFlag, customerID,dln_id, transaction_id, fromPage, note;
    private RequestQueue rQueue;
    Context context;
    Boolean alertFlag = false;
    private List<Drawable> imageList;

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        intentFlag = savedInstanceState.getString("intentFlag");
        customerID = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");
        dln_id = savedInstanceState.getString("dln_id");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("intentFlag", intentFlag);
        outState.putString("customer_id", customerID);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);
        outState.putString("dln_id", dln_id);
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("intentFlag")) {
            intentFlag = getIntent().getStringExtra("intentFlag");
            customerID = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
            dln_id = getIntent().getStringExtra("dln_id");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        CaptureImageMerchandisingTableAdapter.init(this);
        ImageSignCopyTableAdapter.init(this);
        ImagePdfTableAdapter.init(this);


        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpi_signed_copy);
        new DismissKeyboard(this, findViewById(R.id.inf_parent));
        try {
            getIntentValues();
            cast();
            initViews();
            action();
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onBackPressed() {
        if (fromPage.equals("customerOperation")) {
            new CustomAlertDialog.Builder()
                    .with(this)
                    .setTitle("")
                    .setDescription(getString(R.string.Do_you_want_to_exit))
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

    public void cast() {
        rv_imageTaken = findViewById(R.id.rv_imageTaken);
        tvSummit = findViewById(R.id.tv_Submit);
        layoutManager = new GridLayoutManager(this, 4);
        rv_imageTaken.setLayoutManager(layoutManager);
        rv_imageTaken.setAdapter(captureImageMerchandisingAdaptor);
        captureImageMerchandisingArrayListList = new ArrayList<>();
        captureImageMerchandisingAdaptor = new CaptureImageMerchandisingAdaptor(captureImageMerchandisingArrayListList, this, fromPage);
        rv_imageTaken.setAdapter(captureImageMerchandisingAdaptor);

        View ablView = findViewById(R.id.abl_customer_selection);
        ivBack = ablView.findViewById(R.id.iv_back);
        rlTitle = ablView.findViewById(R.id.rl_title);
        rl_back = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        progressBar = new ProgressBar(this);
        progressBarDocument = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
    }

    private void initViews() {
        if (fromPage.equals("customerOperation")) {
            if (intentFlag.equals("after")) {
                tvActivityTitle.setText(getResources().getString(R.string.Document_Upload));
            } else {
                tvActivityTitle.setText(getResources().getString(R.string.Document_Upload));
            }
        }else if(fromPage.equals("ah") || fromPage.equals("ahHome")){
            if (intentFlag.equals("after")) {
                tvActivityTitle.setText(getResources().getString(R.string.Document_Upload));
            } else {
                tvActivityTitle.setText(getResources().getString(R.string.Document_Upload));

            }

        }
        tvSummit.setVisibility(View.GONE);
        recyclerViewLoadData();
    }

    public void action() {
        try {

            rl_back.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (fromPage.equals("customerOperation")) {
                        new CustomAlertDialog.Builder()
                                .with(StampedDocumentImgCaptureActivity.this)
                                .setTitle("")
                                .setDescription(getString(R.string.Do_you_want_to_exit))
                                .setPositiveButtonText(getString(R.string.yes))
                                .setNegativeButtonText(getString(R.string.no))
                                .isCancelable(true)
                                .setListener(StampedDocumentImgCaptureActivity.this)
                                .setTag("back")
                                .show();
                    } else {
                        finish();
                    }
                }
            });
            tvSummit.setOnClickListener(view -> {
                new CustomAlertDialog.Builder()
                        .with(this)
                        .setTitle("")
                        .setDescription(getString(R.string.save_alert))
                        .setPositiveButtonText(getString(R.string.yes))
                        .setNegativeButtonText(getString(R.string.no))
                        .isCancelable(true)
                        .setListener(this)
                        .setTag("save")
                        .show();

            });
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
        }

    }

    //load image to recyclerView
    private void recyclerViewLoadData() {
        try {
            if (fromPage.equals("ahHome")) {

                note = CaptureImageMerchandisingTableAdapter.getNoteForAhHome(intentFlag);
                clearListFromAdapter();
                ArrayList<ImageDataModel> list = ImageSignCopyTableAdapter.getListOfImageForAhHome(intentFlag);
                for (int i = 0; i < list.size(); i++) {
                    ByteArrayInputStream imageStream = new ByteArrayInputStream(list.get(i).getImage());
                    Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
                    CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
                    model.setImage(bitmapImage);
                    captureImageMerchandisingArrayListList.add(model);
                }
                if (fromPage.equals("customerOperation")) {
                    Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                            R.drawable.ic_attach_image);
                    CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
                    model.setImage(icon);
                    captureImageMerchandisingArrayListList.add(model);
                }
//            etNotes.setText(note);
//            if (note.equals("")) {
//                etNotes.setVisibility(View.GONE);
//                tvRemarks.setVisibility(View.GONE);
//            } else {
//                etNotes.setVisibility(View.VISIBLE);
//                etNotes.setText(note);
//            }
            } else {
                note = CaptureImageMerchandisingTableAdapter.getNote(dln_id);
                clearListFromAdapter();
                //ArrayList<ImageDataModel> list = ImageTableAdapter.getListOfImage(intentFlag, transaction_id);
                ArrayList<ImageDataModel> list = ImageSignCopyTableAdapter.getListOfImageWithDlnID(dln_id);
                for (int i = 0; i < list.size(); i++) {
                    ByteArrayInputStream imageStream = new ByteArrayInputStream(list.get(i).getImage());
                    Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
                    CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
                    model.setImage(bitmapImage);
                    captureImageMerchandisingArrayListList.add(model);
                }
                if (fromPage.equals("customerOperation")) {
                    Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                            R.drawable.ic_attach_image);
                    CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
                    model.setImage(icon);
                    captureImageMerchandisingArrayListList.add(model);
                }

                //etNotes.setText(note);

//            if (fromPage.equals("ah") ) {
//                if (note.equals("")) {
//                    etNotes.setVisibility(View.GONE);
//                    tvRemarks.setVisibility(View.GONE);
//                } else {
//                    etNotes.setVisibility(View.VISIBLE);
//                    etNotes.setText(note);
//                }
//            }


                captureImageMerchandisingAdaptor.notifyDataSetChanged();
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
        }
    }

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
                                    R.drawable.ic_attach_image);
                            CaptureImageMerchandisingArrayList model1 = new CaptureImageMerchandisingArrayList();
                            model1.setImage(icon);
                            captureImageMerchandisingArrayListList.add(model1);
                            tvSummit.setVisibility(View.VISIBLE);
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
                                    R.drawable.ic_attach_image);
                            CaptureImageMerchandisingArrayList model1 = new CaptureImageMerchandisingArrayList();
                            model1.setImage(icon);
                            captureImageMerchandisingArrayListList.add(model1);
                            tvSummit.setVisibility(View.VISIBLE);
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

    @Override
    public void captureImage() {
        AskPermission();
    }

    @Override
    public void showImage(int pos) {
        try {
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
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void deleteImage(int pos) {
        captureImageMerchandisingArrayListList.remove(pos);
        tvSummit.setVisibility(View.VISIBLE);
        captureImageMerchandisingAdaptor.notifyDataSetChanged();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("save")) {
            saveData();

        } else if (String.valueOf(tag).equals("success")) {
            finish();
        }
        else if (String.valueOf(tag).equals("uploadsuccess")) {
            finish();
        }
        else if (String.valueOf(tag).equals("back")) {
            finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("save")) {

        }
    }
    public void imageUploadDocumentlatest() {
        try {
            ArrayList<ImageDataModel> imageData = ImageSignCopyTableAdapter.getAllListByImageNotUploadedKPI(dln_id);
            if (imageData.size() != 0) {
                if (!progressBar.isShowing()) {
//                progressBar.show();
//            }
                    progressBar.setCancelable(false);
                    progressBar.setTitle(getResources().getString(R.string.Please_wait));
                    progressBar.setDescription(getResources().getString(R.string.Syncing_image_upload));
                    progressBar.show();
                }
                SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
                Calendar toCalendar = Calendar.getInstance();
                String date = dateFormat.format(toCalendar.getTime());

                VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + DocumentUploadPHP,
                        new Response.Listener<NetworkResponse>() {
                            @Override
                            public void onResponse(NetworkResponse response) {
                                rQueue.getCache().clear();
                                String resultResponse = new String(response.data);
                                try {
                                    JSONObject jsonObject = new JSONObject(new String(response.data));
                                    jsonObject.toString().replace("\\\\", "");
                                    JSONArray dataArray = jsonObject.getJSONArray("result");
                                    JSONObject dataobj = dataArray.getJSONObject(0);
                                    if (resultResponse.contains(Constants.JSON_NO_DATA) || dataobj.optString("Mode").equals("0")) {
                                        if (progressBar.isShowing()) {
                                            progressBar.dismiss();
                                        }
                                        Alert(resultResponse);
                                    } else {
//                                        if (progressBar.isShowing()) {
//                                            progressBar.dismiss();
//                                        }
                                        ImageSignCopyTableAdapter.updateUploadStatus("Y", resultResponse, Integer.valueOf(imageData.get(0).getId()));
                                        imageUploadDocumentlatest();


                                    }
                                } catch (Exception e) {
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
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
                        params.put("Mode", "DL");
                        params.put("InvoiceID", imageData.get(0).getInv_Id());
                        params.put("UserID", LoginSharedPref.getUsrId());
                        params.put("AttachType", "Stamped");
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
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                uploadDocumentPdf();
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
        }
    }
    public byte[] base64ToByteArray(String base64Data) {
        return Base64.decode(base64Data, Base64.DEFAULT);
    }
    public void uploadDocumentPdf(){
//        try {

            ArrayList<ImageDataModel> imageData = ImagePdfTableAdapter.getAllListByImageNotUploaded();
            if (imageData.size() != 0) {
                // progressBar.dismiss();
                progressBarDocument.setCancelable(false);
                progressBarDocument.setTitle(getResources().getString(R.string.Please_wait));
                progressBarDocument.setDescription(getResources().getString(R.string.Syncing_document_upload));
                progressBarDocument.show();

                byte[] pdfByteArray = convertPdfToByteArray(imageData.get(0).getImagePdf());

                VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + InsDocumentPdfPHP,
                        new Response.Listener<NetworkResponse>() {
                            @Override
                            public void onResponse(NetworkResponse response) {
                                rQueue.getCache().clear();
                                String resultResponse = new String(response.data);
                                try {

                                    JSONObject jsonObject = new JSONObject(new String(response.data));
                                    jsonObject.toString().replace("\\\\", "");
                                    JSONArray dataArray = jsonObject.getJSONArray("result");
                                    JSONObject dataobj = dataArray.getJSONObject(0);
                                    if (resultResponse.contains(Constants.JSON_NO_DATA) || dataobj.optString("Res").equals("0")) {
                                        if (progressBarDocument.isShowing()) {
                                            progressBarDocument.dismiss();
                                        }
                                        ImagePdfTableAdapter.updateErrorUploadStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                        uploadDocumentPdf();
                                    } else {
                                        if (progressBarDocument.isShowing()) {
                                            progressBarDocument.dismiss();
                                        }
                                        ImagePdfTableAdapter.updateUploadStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                        uploadDocumentPdf();
                                    }
                                } catch (Exception e) {
                                    if (progressBarDocument.isShowing()) {
                                        progressBarDocument.dismiss();
                                    }
                                    ImagePdfTableAdapter.updateErrorUploadStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                    uploadDocumentPdf();
                                    Toast.makeText(context, getResources().getString(R.string.error_in_uploading_document_pdf), Toast.LENGTH_SHORT).show();
                                }
                            }
                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {
                                if (progressBarDocument.isShowing()) {
                                    progressBarDocument.dismiss();
                                }
                                ImagePdfTableAdapter.updateErrorUploadStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                uploadDocumentPdf();
                                Toast.makeText(context, getResources().getString(R.string.error_in_uploading_document_pdf), Toast.LENGTH_SHORT).show();
                            }
                        }) {


                    @Override
                    protected Map<String, String> getParams() throws AuthFailureError {
                        Map<String, String> params = new HashMap<>();
                        params.put("INV_ID", imageData.get(0).getInv_Id());
                        return params;
                    }

                    protected Map<String, DataPart> getByteData() {
                        Map<String, DataPart> params = new HashMap<>();
                        params.put("img", new DataPart(imageData.get(0).getInv_Id() + ".pdf", pdfByteArray));


                        return params;
                    }
                };

                volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                        0,
                        DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                        DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
                rQueue = Volley.newRequestQueue(this);
                rQueue.add(volleyMultipartRequest);
            } else {
                new CustomAlertDialog.Builder()
                        .with(this)
                        .setTitle("")
                        .setDescription(getResources().getString(R.string.Document_Uploaded_Successfully))
                        .setPositiveButtonText(getResources().getString(R.string.ok))
                        .isCancelable(false)
                        .setListener(this)
                        .setTag("uploadsuccess")
                        .show();
            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//        }
//        new CustomAlertDialog.Builder()
//                .with(this)
//                .setTitle("")
//                .setDescription(getResources().getString(R.string.Images_Uploaded_Successfully))
//                .setPositiveButtonText(getResources().getString(R.string.ok))
//                .isCancelable(false)
//                .setListener(this)
//                .setTag("uploadsuccess")
//                .show();


    }
    private byte[] convertPdfToByteArray(String filePath) {
        try {
            File pdfFile = new File(filePath);

            FileInputStream fileInputStream = new FileInputStream(pdfFile);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

            byte[] buffer = new byte[1024];
            int length;
            while ((length = fileInputStream.read(buffer)) != -1) {
                byteArrayOutputStream.write(buffer, 0, length);
            }

            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            fileInputStream.close();

            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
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

    private void Alert(String response) {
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
    public void saveData() {
        try {
//            if (!progressBar.isShowing()) {
//                progressBar.show();
//            } else {
//                progressBar.dismiss();
//            }
            progressBar.setCancelable(false);
//            progressBar.setTitle(getResources().getString(R.string.Please_wait));
//            progressBar.setDescription(getResources().getString(R.string.Syncing_image_upload));
            progressBar.show();

            CaptureImageMerchandisingTableAdapter.deleteOneRecordwithdlnid(dln_id);
            ImageSignCopyTableAdapter.deleteOneRecordWithDlnid(dln_id);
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
                model.setInv_Id(dln_id);
                ImageSignCopyTableAdapter.insertAllCaptureImage(model);

            }
//            CaptureImageMerchandizingDataModel model = new CaptureImageMerchandizingDataModel();
//            model.setTransactionId(transaction_id);
//            model.setCustId(customerID);
//            // model.setRemark(etNotes.getText().toString().trim());
//            model.setFlag(intentFlag);
//            model.setPROCESS_ID(dln_id);
//            model.setRemark("Stamped");
//            CaptureImageMerchandisingTableAdapter.insertAllCaptureImage(model);
            //Toast.makeText(this, getResources().getString(R.string.Documents_Uploaded_Successfully), Toast.LENGTH_SHORT).show();

            convertToPdf();
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
        }


    }
    private void convertToPdf() {
        try {
            imageList = new ArrayList<>();
            // Add your images to the list

            for (int i = 0; i < captureImageMerchandisingArrayListList.size(); i++) {
                Drawable myDrawable = BitmapUtils.bitmapToDrawable(getApplicationContext(), captureImageMerchandisingArrayListList.get(i).getImage());
                imageList.add(myDrawable);
            }
//        imageList.add(getResources().getDrawable(R.drawable.image1));
//        imageList.add(getResources().getDrawable(R.drawable.image2));
            PdfDocument pdfDocument = new PdfDocument();

            for (Drawable drawable : imageList) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();

                PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(bitmap.getWidth(), bitmap.getHeight(), 1).create();
                PdfDocument.Page page = pdfDocument.startPage(pageInfo);
                Canvas canvas = page.getCanvas();
                canvas.drawBitmap(bitmap, 0, 0, null);
                pdfDocument.finishPage(page);
            }

            // Save the PDF to external storage
            //File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), dln_id+".pdf");
            File documentsFolder = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), "SFA/Document_image");
            File file = new File(documentsFolder, dln_id + ".pdf");
            String filePath = file.getAbsolutePath();

            try {
                file.getParentFile().mkdirs(); // Create parent directories if they don't exist
                file.createNewFile(); // Create the file

                FileOutputStream fos = new FileOutputStream(file);
                pdfDocument.writeTo(fos);
                pdfDocument.close();
                fos.close();
//            byte[] pdfByteArray = convertPdfToByteArray();
                ImagePdfTableAdapter.deleteOneRecordWithDlnid(dln_id);
                ImageDataModel model = new ImageDataModel();
                model.setTransactionId(transaction_id);
                model.setImagePdf(filePath);
                model.setFlag(intentFlag);
                model.setCusId(customerID);
                model.setInv_Id(dln_id);
                ImagePdfTableAdapter.insertAllCaptureImage(model);
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
                imageUploadDocumentlatest();

                // Toast.makeText(this, "PDF saved to Downloads folder", Toast.LENGTH_SHORT).show();
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(this, getResources().getString(R.string.error_in_saving_pdf), Toast.LENGTH_SHORT).show();
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
        }
    }
}