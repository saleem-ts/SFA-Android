package com.product.sfa.merchandising.schedulereturnrequest.Confirmation;

import android.Manifest;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.OpenableColumns;
import android.provider.Settings;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

//import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;

import com.github.gcacace.signaturepad.views.SignaturePad;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.DexterError;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.PermissionRequestErrorListener;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.R;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.RetReqImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

public class ReturnRequestConfirmActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners{
    RelativeLayout rlAttachFile, rlComment, rlSignature, rlBack,rlClose,rlItemSummary;
    TextView tvSelectfile, tvSignature, tvComments, tvAttachfile;
    EditText etComment;
    Button btnClear,btnRemove,btnProceed;
    ImageView ivFile,ivLpoAttachment;
    View albView;
    TextView tvActivityTitle;
    CardView cvAttach, cvComment,cvLpoAttachment;
    String arNumber = "";
    ProgressBar progressBar;

    LanguageManager languageManager;
    private Animator currentAnimator;
    Uri uriPdfFile;
    String pdfName = "";
    String encoded,customer_id,transaction_id,RetReqSeq;

    Boolean isImageSet = false;
    private int shortAnimationDuration;
    SignaturePad signaturePad;
    String isPage, remarks, List, pKey,amount="";

    private static final String IMAGE_DIRECTORY = "/demonuts";

    private int GALLERY = 1, CAMERA = 2, FILE = 3;


    Animation fadeInAnimation;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            RouteTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            RetReqImageAndPdfTableAdapter.init(this);
            setContentView(R.layout.activity_return_request_confirm);
            getIntentValues();
            cast();
            initValuesToViews();
            listener();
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
        if (!isImageSet) {
            finish();
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            RetReqSeq = getIntent().getStringExtra("RetReqSeq");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        RetReqSeq = savedInstanceState.getString("RetReqSeq");
        amount = savedInstanceState.getString("amount");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("RetReqSeq", RetReqSeq);
        outState.putString("amount", amount);
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.ReturnRequest));

//        try {
//
//
//            if (ARCollectionHeaderTableAdapter.isdataexist().equals("1")) {
//                String lastseq = ARCollectionHeaderTableAdapter.getlastsequencenumber();
//                if (!lastseq.equals("0")) {
//                    RouteTableAdapter.UpdateArSequencewithlatestdata(Integer.parseInt(lastseq));
//                }
//                String arseq = RouteTableAdapter.GetNextArSequence();
//                arNumber = "AR_" + LoginSharedPref.getRouteCode() + "_" + arseq;
//            } else {
//
//                String arseq = RouteTableAdapter.GetNextArSequence();
//                arNumber = "AR_" + LoginSharedPref.getRouteCode() + "_" + arseq;
//            }
//        }
//        catch (Exception ex)
//        {
//            String arseq = RouteTableAdapter.GetNextArSequence();
//            arNumber = "AR_" + LoginSharedPref.getRouteCode() + "_" + arseq;
//        }
//        CustomerDataModel cusData = CustomerTableAdapter.getArData(customer_id);
//
//        if(cusData.getRcs_IsSignatureAR().equals("Y")){
//            rlSignature.setVisibility(View.VISIBLE);
//        }else {
//            rlSignature.setVisibility(View.GONE);
//        }
//
//        if(cusData.getRcs_IsRemarkAR().equals("Y")){
//            rlComment.setVisibility(View.VISIBLE);
//        }else {
//            rlComment.setVisibility(View.GONE);
//        }
    }


    private void cast() {
        try {
            albView = findViewById(R.id.ab_order);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rlBack = albView.findViewById(R.id.rl_back);
            rlAttachFile = findViewById(R.id.rl_attach_file);
            rlComment = findViewById(R.id.rl_comments);
            rlSignature = findViewById(R.id.rl_signature);
            tvSelectfile = findViewById(R.id.tv_attachDocument);
            btnRemove = findViewById(R.id.btn_remove_place_order);
            rlClose = findViewById(R.id.rl_close);
            tvSignature = findViewById(R.id.tv_signature);
            tvComments = findViewById(R.id.tv_comments);
            tvAttachfile = findViewById(R.id.tv_attach_file);
            etComment = findViewById(R.id.et_comments);
            ivFile = findViewById(R.id.iv_file);
            cvAttach = findViewById(R.id.cv_attach);
            cvLpoAttachment = findViewById(R.id.LpoAttachment);
            ivLpoAttachment = findViewById(R.id.iv_img_capture);
            btnProceed = findViewById(R.id.btn_proceed_collection_detail);
            cvComment = findViewById(R.id.cv_comments);
            signaturePad = findViewById(R.id.signaturePad);
            btnClear = findViewById(R.id.btn_clear_signature);
            rlItemSummary = findViewById(R.id.rl_items);
            languageManager = new LanguageManager(this);
            progressBar = new ProgressBar(this);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.anim_item);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });


//        btnRemove.setOnClickListener(view -> {
//            finish();
//        });
            cvAttach.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    requestMultiplePermissions();
                }
            });
            btnClear.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    signaturePad.clear();
                }
            });
            signaturePad.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    // Clear focus from etComments
                    etComment.clearFocus();

                    // Hide the soft keyboard
                    InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                    imm.hideSoftInputFromWindow(signaturePad.getWindowToken(), 0);

                    // Return false to allow the touch event to be handled normally
                    return false;
                }
            });
            btnProceed.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    btnProceed.startAnimation(fadeInAnimation);
                    showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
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

    private void requestMultiplePermissions() {
        Dexter.withActivity(this)
                .withPermissions(
                        Manifest.permission.CAMERA,
                        Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        // check if all permissions are granted
                        if (report.areAllPermissionsGranted()) {
//                            Toast.makeText(getApplicationContext(), "All permissions are granted by user!", Toast.LENGTH_SHORT).show();
                            showPictureDialog();
                        }

                        // check for permanent denial of any permission
                        if (report.isAnyPermissionPermanentlyDenied()) {
                            // show alert dialog navigating to Settings
                            //openSettingsDialog();
                            openSettings();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(java.util.List<PermissionRequest> permissions, PermissionToken token) {
                        token.continuePermissionRequest();

                    }
                }).
                withErrorListener(new PermissionRequestErrorListener() {
                    @Override
                    public void onError(DexterError error) {
//                        Toast.makeText(getApplicationContext(), "Some Error! ", Toast.LENGTH_SHORT).show();
                    }
                })
                .onSameThread()
                .check();
    }

    private void showPictureDialog() {

        AlertDialog.Builder pictureDialog = new AlertDialog.Builder(this);
        pictureDialog.setTitle(getResources().getString(R.string.Select_Action));
        String[] pictureDialogItems = {
                getResources().getString(R.string.Select_photo_from_gallery),
                getResources().getString(R.string.Capture_photo_from_camera),
                getResources().getString(R.string.select_file)
        };
        pictureDialog.setItems(pictureDialogItems,
                new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        switch (which) {
                            case 0:
                                choosePhotoFromGallary();
                                break;
                            case 1:
                                takePhotoFromCamera();
                                break;
                            case 2:
                                showFileChooser();
                                break;
                        }
                    }
                });
        pictureDialog.show();
    }

    public void choosePhotoFromGallary() {
        try {
            String[] mimeTypes =
                    {"image/jpeg", "image/x-png"};
            Intent galleryIntent = new Intent(Intent.ACTION_PICK,
                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            galleryIntent.putExtra(Intent.EXTRA_MIME_TYPES, mimeTypes);
            galleryIntent.setAction(Intent.ACTION_GET_CONTENT);
            startActivityForResult(galleryIntent, GALLERY);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void takePhotoFromCamera() {
        Dexter.withActivity(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
//                            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//                            if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
//                                startActivityForResult(takePictureIntent, 101);
//                            }
                            dispatchTakePictureIntent();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(java.util.List<PermissionRequest> permissions, PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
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
//                        "com.example.android.fileprovider",
//                        photoFile);
                Uri photoURI = FileProvider.getUriForFile(this,
                        "com.product.sfa.fileprovider",
                        photoFile);

                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                startActivityForResult(takePictureIntent, CAMERA);
            }
        }
    }
    String currentPhotoPath;

    private File createImageFile() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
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

    private void showFileChooser() {
        String[] mimeTypes =
                {"application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", // .doc & .docx
//                        "application/vnd.ms-powerpoint", "application/vnd.openxmlformats-officedocument.presentationml.presentation", // .ppt & .pptx
                        "application/vnd.ms-excel", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", // .xls & .xlsx
                        "text/plain",
                        "application/pdf"};

        //  String[] mimetypes = {"image/*", "application/pdf"};
        Intent intent = new Intent();
        intent.putExtra(Intent.EXTRA_MIME_TYPES, mimeTypes);
        intent.setType("*/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, getResources().getString(R.string.Select_Pdf)), FILE);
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

    @SuppressLint("Range")
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);
        try {
            if (resultCode == this.RESULT_CANCELED) {
                return;
            }
            if (requestCode == GALLERY) {
                if (data != null) {
                    Uri contentURI = data.getData();
                    try {
                        cvLpoAttachment.setVisibility(View.VISIBLE);
                        cvAttach.setVisibility(View.GONE);
//                        cvAttachFileImage.setVisibility(View.VISIBLE);
//                        cvAttachFile.setVisibility(View.GONE);

                        final Bitmap[] finalBitmap = new Bitmap[1];
                        finalBitmap[0] = MediaStore.Images.Media.getBitmap(this.getContentResolver(), contentURI);
                        finalBitmap[0] = getResizedBitmap(finalBitmap[0], 1024);
                        String path = saveImage(finalBitmap[0]);
                        Toast.makeText(ReturnRequestConfirmActivity.this, getResources().getString(R.string.Image_Saved), Toast.LENGTH_SHORT).show();
                        ivLpoAttachment.setImageBitmap(finalBitmap[0]);
//                        ivAttachFileImage.setImageBitmap(bitmap2);

                        ivLpoAttachment.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                zoomImageFromThumb(ivLpoAttachment, finalBitmap[0]);
                                isImageSet = true;
                                pdfName = "";
                                albView.setVisibility(View.GONE);
                                rlAttachFile.setVisibility(View.GONE);
                                rlComment.setVisibility(View.GONE);
                                rlSignature.setVisibility(View.GONE);
                                rlSignature.setVisibility(View.GONE);
                                btnProceed.setVisibility(View.GONE);
                                btnRemove.setVisibility(View.VISIBLE);
                                rlClose.setVisibility(View.VISIBLE);
                            }
                        });

//

                    } catch (IOException e) {
                        e.printStackTrace();
                        Toast.makeText(ReturnRequestConfirmActivity.this, getResources().getString(R.string.Failed), Toast.LENGTH_SHORT).show();
                    }
                }

            } else if (requestCode == CAMERA) {
                cvLpoAttachment.setVisibility(View.VISIBLE);
                cvAttach.setVisibility(View.GONE);
//                cvAttachFileImage.setVisibility(View.VISIBLE);
//                cvAttachFile.setVisibility(View.GONE);
                final Bitmap[] finalBitmap1 = new Bitmap[1];

                File imgFile = new File(currentPhotoPath);
                finalBitmap1[0] = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                finalBitmap1[0] = getResizedBitmap(finalBitmap1[0], 1024);
                ivLpoAttachment.setImageBitmap(finalBitmap1[0]);
//                ivAttachFileImage.setImageBitmap(thumbnail1);
                saveImage(finalBitmap1[0]);
//                ivAttachFileImage.setImageBitmap(thumbnail1);
                ivLpoAttachment.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        zoomImageFromThumb(ivLpoAttachment, finalBitmap1[0]);
                        isImageSet = true;
                        pdfName = "";
//                    scrollView.setVisibility(View.GONE);
                        albView.setVisibility(View.GONE);
                        rlAttachFile.setVisibility(View.GONE);
                        rlSignature.setVisibility(View.GONE);
                        rlComment.setVisibility(View.GONE);
                        btnProceed.setVisibility(View.GONE);
                        btnRemove.setVisibility(View.VISIBLE);
                        rlClose.setVisibility(View.VISIBLE);
                    }
                });

                Toast.makeText(ReturnRequestConfirmActivity.this, getResources().getString(R.string.Image_Saved), Toast.LENGTH_SHORT).show();

            } else if (requestCode == FILE) {
                cvLpoAttachment.setVisibility(View.GONE);
                cvAttach.setVisibility(View.VISIBLE);
                if (tvSelectfile.getText().length() > 0) {
                    tvSelectfile.setText("");
                }

                /////////////
                String uriString = data.getData().toString();
                File myFile = new File(uriString);
                if (getFileSize(data.getData()) <= 2.0) {
                    uriPdfFile = data.getData();
                    if (uriString.startsWith("content://")) {
                        Cursor cursor = null;
                        try {
                            cursor = this.getContentResolver().query(uriPdfFile, null, null, null, null);
                            if (cursor != null && cursor.moveToFirst()) {
                                pdfName = cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME));
                            }
                        } finally {
                            if (cursor != null) {
                                cursor.close();
                            }
                        }
                    } else if (uriString.startsWith("file://")) {
                        pdfName = myFile.getName();
                    }
                    if (pdfName.equals("")) {
                        tvSelectfile.setText(uriPdfFile.getLastPathSegment());
                    } else {
                        tvSelectfile.setText(pdfName);
                    }

                    String destinationFolderName = "/SFA/OrderArInvoice";
                    String destinationPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + destinationFolderName + "/";

                    File destinationFolder = new File(destinationPath);
                    if (!destinationFolder.exists()) {
                        destinationFolder.mkdirs();
                    }

                    String destinationFileName = arNumber + ".pdf"; // Replace with your desired file name
                    File destinationFile = new File(destinationFolder, destinationFileName);

                    try {
                        InputStream inputStream = getContentResolver().openInputStream(uriPdfFile);
                        OutputStream outputStream = new FileOutputStream(destinationFile);
                        byte[] buffer = new byte[1024];
                        int length;
                        while ((length = inputStream.read(buffer)) > 0) {
                            outputStream.write(buffer, 0, length);
                        }
                        outputStream.flush();
                        outputStream.close();
                        inputStream.close();

                        // File saved successfully
                        Toast.makeText(this, getResources().getString(R.string.file_saved_successfully), Toast.LENGTH_SHORT).show();

                    } catch (IOException e) {
                        e.printStackTrace();
                        Toast.makeText(this, getResources().getString(R.string.failed_to_save_file), Toast.LENGTH_SHORT).show();
                    }

                } else {
                    Toast.makeText(this, getResources().getString(R.string.pick_file_size_less_than_2_mb), Toast.LENGTH_SHORT).show();
                }
//
//                String uriString = data.getData().toString();
//                File myFile = new File(uriString);
//                if (getFileSize(data.getData()) <= 2.0) {
//                    uriPdfFile = data.getData();
//                    if (uriString.startsWith("content://")) {
//                        Cursor cursor = null;
//                        try {
//                            cursor = this.getContentResolver().query(uriPdfFile, null, null, null, null);
//                            if (cursor != null && cursor.moveToFirst()) {
//                                pdfName = cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME));
//                            }
//                        } finally {
//                            cursor.close();
//                        }
//                    } else if (uriString.startsWith("file://")) {
//                        pdfName = myFile.getName();
//                    }
//                    if (pdfName.equals("")) {
//                        tvLpoPdf.setText(uriPdfFile.getLastPathSegment());
//                    } else {
//                        tvLpoPdf.setText(pdfName);
//                    }
//
//                } else {
//                    Toast.makeText(this, "Pick file size less than 2mb", Toast.LENGTH_SHORT).show();
//                }


            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    private double getFileSize(Uri uri) {
        double fileSizeInMB,fileSizeInKB,fileSizeInBytes;
        if (uri.getScheme().equals("file")) {
            File file = new File(uri.toString());
            fileSizeInBytes = file.length();
            fileSizeInKB = fileSizeInBytes / 1024;
            fileSizeInMB = fileSizeInKB / 1024;
            return fileSizeInMB;
        } else if (uri.getScheme().equals("content")) {
            Cursor returnCursor = this.getContentResolver().query(uri, null, null, null, null);
            assert returnCursor != null;
            int sizeIndex = returnCursor.getColumnIndex(OpenableColumns.SIZE);
            returnCursor.moveToFirst();
            fileSizeInBytes = Long.parseLong(returnCursor.getString(sizeIndex));
            fileSizeInKB = fileSizeInBytes / 1024;
            fileSizeInMB = fileSizeInKB / 1024;
            return fileSizeInMB;
        }else{
            return 0;
        }

    }
    public String saveImage(Bitmap myBitmap) {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        myBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] byteArray = stream.toByteArray();
        encoded = Base64.encodeToString(byteArray, Base64.DEFAULT);
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        myBitmap.compress(Bitmap.CompressFormat.JPEG, 90, bytes);
        File wallpaperDirectory = new File(
                Environment.getExternalStorageDirectory() + IMAGE_DIRECTORY);
        // have the object build the directory structure, if needed.
        if (!wallpaperDirectory.exists()) {
            wallpaperDirectory.mkdirs();
        }

        try {
            File f = new File(wallpaperDirectory, Calendar.getInstance()
                    .getTimeInMillis() + ".jpg");
            f.createNewFile();
            FileOutputStream fo = new FileOutputStream(f);
            fo.write(bytes.toByteArray());
            MediaScannerConnection.scanFile(this,
                    new String[]{f.getPath()},
                    new String[]{"image/jpeg"}, null);
            fo.close();

            return f.getAbsolutePath();
        } catch (IOException e1) {
            e1.printStackTrace();
        }
        return "";
    }
    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 101);
    }
    private void zoomImageFromThumb(final View thumbView, Bitmap bmp) {
        // If there's an animation in progress, cancel it
        // immediately and proceed with this one.
        if (currentAnimator != null) {
            currentAnimator.cancel();
        }

        // Load the high-resolution "zoomed-in" image.
        final ImageView expandedImageView = (ImageView) findViewById(
                R.id.expanded_image_place_order);
        expandedImageView.setImageBitmap(bmp);

        // Calculate the starting and ending bounds for the zoomed-in image.
        // This step involves lots of math. Yay, math.
        final Rect startBounds = new Rect();
        final Rect finalBounds = new Rect();
        final Point globalOffset = new Point();

        // The start bounds are the global visible rectangle of the thumbnail,
        // and the final bounds are the global visible rectangle of the container
        // view. Also set the container view's offset as the origin for the
        // bounds, since that's the origin for the positioning animation
        // properties (X, Y).
        thumbView.getGlobalVisibleRect(startBounds);
        findViewById(R.id.rel_order)
                .getGlobalVisibleRect(finalBounds, globalOffset);
        startBounds.offset(-globalOffset.x, -globalOffset.y);
        finalBounds.offset(-globalOffset.x, -globalOffset.y);

        // Adjust the start bounds to be the same aspect ratio as the final
        // bounds using the "center crop" technique. This prevents undesirable
        // stretching during the animation. Also calculate the start scaling
        // factor (the end scaling factor is always 1.0).
        float startScale;
        if ((float) finalBounds.width() / finalBounds.height()
                > (float) startBounds.width() / startBounds.height()) {
            // Extend start bounds horizontally
            startScale = (float) startBounds.height() / finalBounds.height();
            float startWidth = startScale * finalBounds.width();
            float deltaWidth = (startWidth - startBounds.width()) / 2;
            startBounds.left -= deltaWidth;
            startBounds.right += deltaWidth;
        } else {
            // Extend start bounds vertically
            startScale = (float) startBounds.width() / finalBounds.width();
            float startHeight = startScale * finalBounds.height();
            float deltaHeight = (startHeight - startBounds.height()) / 2;
            startBounds.top -= deltaHeight;
            startBounds.bottom += deltaHeight;
        }

        // Hide the thumbnail and show the zoomed-in view. When the animation
        // begins, it will position the zoomed-in view in the place of the
        // thumbnail.
        thumbView.setAlpha(0f);
        expandedImageView.setVisibility(View.VISIBLE);

        // Set the pivot point for SCALE_X and SCALE_Y transformations
        // to the top-left corner of the zoomed-in view (the default
        // is the center of the view).
        expandedImageView.setPivotX(0f);
        expandedImageView.setPivotY(0f);

        // Construct and run the parallel animation of the four translation and
        // scale properties (X, Y, SCALE_X, and SCALE_Y).
        AnimatorSet set = new AnimatorSet();
        set
                .play(ObjectAnimator.ofFloat(expandedImageView, View.X,
                        startBounds.left, finalBounds.left))
                .with(ObjectAnimator.ofFloat(expandedImageView, View.Y,
                        startBounds.top, finalBounds.top))
                .with(ObjectAnimator.ofFloat(expandedImageView, View.SCALE_X,
                        startScale, 1f))
                .with(ObjectAnimator.ofFloat(expandedImageView,
                        View.SCALE_Y, startScale, 1f));
        set.setDuration(shortAnimationDuration);
        set.setInterpolator(new DecelerateInterpolator());
        set.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                currentAnimator = null;
            }

            @Override
            public void onAnimationCancel(Animator animation) {
                currentAnimator = null;
            }
        });
        set.start();
        currentAnimator = set;

        // Upon clicking the zoomed-in image, it should zoom back down
        // to the original bounds and show the thumbnail instead of
        // the expanded image.
        final float startScaleFinal = startScale;
        expandedImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (currentAnimator != null) {
                    currentAnimator.cancel();
                }

                // Animate the four positioning/sizing properties in parallel,
                // back to their original values.
                AnimatorSet set = new AnimatorSet();
                set.play(ObjectAnimator
                        .ofFloat(expandedImageView, View.X, startBounds.left))
                        .with(ObjectAnimator
                                .ofFloat(expandedImageView,
                                        View.Y,startBounds.top))
                        .with(ObjectAnimator
                                .ofFloat(expandedImageView,
                                        View.SCALE_X, startScaleFinal))
                        .with(ObjectAnimator
                                .ofFloat(expandedImageView,
                                        View.SCALE_Y, startScaleFinal));
                set.setDuration(shortAnimationDuration);
                set.setInterpolator(new DecelerateInterpolator());
                set.addListener(new AnimatorListenerAdapter() {
                    @Override
                    public void onAnimationEnd(Animator animation) {
                        thumbView.setAlpha(1f);
                        expandedImageView.setVisibility(View.GONE);
//                        scrollView.setVisibility(View.VISIBLE);
                        albView.setVisibility(View.VISIBLE);
                        rlAttachFile.setVisibility(View.VISIBLE);
                        rlComment.setVisibility(View.VISIBLE);
                        rlSignature.setVisibility(View.VISIBLE);
                        btnProceed.setVisibility(View.VISIBLE);
                        btnRemove.setVisibility(View.INVISIBLE);
                        rlClose.setVisibility(View.INVISIBLE);
                        isImageSet = false;
                        currentAnimator = null;
                    }

                    @Override
                    public void onAnimationCancel(Animator animation) {
                        thumbView.setAlpha(1f);
                        expandedImageView.setVisibility(View.GONE);
//                        scrollView.setVisibility(View.VISIBLE);
                        albView.setVisibility(View.VISIBLE);
                        rlComment.setVisibility(View.VISIBLE);
                        rlAttachFile.setVisibility(View.VISIBLE);
                        rlSignature.setVisibility(View.VISIBLE);
                        btnProceed.setVisibility(View.VISIBLE);
                        rlClose.setVisibility(View.INVISIBLE);
                        isImageSet = false;
                        currentAnimator = null;
                    }
                });
                set.start();
                currentAnimator = set;
            }
        });

        btnRemove.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (currentAnimator != null) {
                    currentAnimator.cancel();
                }
                cvLpoAttachment.setVisibility(View.GONE);
                cvAttach.setVisibility(View.VISIBLE);
                // Animate the four positioning/sizing properties in parallel,
                // back to their original values.
                AnimatorSet set = new AnimatorSet();
                set.play(ObjectAnimator
                        .ofFloat(expandedImageView, View.X, startBounds.left))
                        .with(ObjectAnimator
                                .ofFloat(expandedImageView,
                                        View.Y, startBounds.top))
                        .with(ObjectAnimator
                                .ofFloat(expandedImageView,
                                        View.SCALE_X, startScaleFinal))
                        .with(ObjectAnimator
                                .ofFloat(expandedImageView,
                                        View.SCALE_Y, startScaleFinal));
                set.setDuration(shortAnimationDuration);
                set.setInterpolator(new DecelerateInterpolator());
                set.addListener(new AnimatorListenerAdapter() {
                    @Override
                    public void onAnimationEnd(Animator animation) {
                        thumbView.setAlpha(1f);
                        expandedImageView.setVisibility(View.GONE);
                        albView.setVisibility(View.VISIBLE);
                        rlAttachFile.setVisibility(View.VISIBLE);
                        rlComment.setVisibility(View.VISIBLE);
                        rlSignature.setVisibility(View.VISIBLE);
                        btnProceed.setVisibility(View.VISIBLE);
                        btnRemove.setVisibility(View.INVISIBLE);
                        rlClose.setVisibility(View.INVISIBLE);
                        tvSelectfile.setText(getResources().getString(R.string.select_file));
                        pdfName = "";
                        isImageSet = false;
                        ivLpoAttachment.setImageResource(R.drawable.ic_attach_image);
                        ivLpoAttachment.setOnClickListener(v1 -> {
                            showPictureDialog();
                        });

                        currentAnimator = null;
                    }

                    @Override
                    public void onAnimationCancel(Animator animation) {
                        thumbView.setAlpha(1f);
                        expandedImageView.setVisibility(View.GONE);
//                        scrollView.setVisibility(View.VISIBLE);
                        albView.setVisibility(View.VISIBLE);
                        rlAttachFile.setVisibility(View.VISIBLE);
                        rlComment.setVisibility(View.VISIBLE);
                        rlSignature.setVisibility(View.VISIBLE);
                        btnProceed.setVisibility(View.VISIBLE);
                        rlClose.setVisibility(View.INVISIBLE);
                        tvAttachfile.setText(getResources().getString(R.string.select_file));
                        pdfName = "";
                        isImageSet = false;
                        ivLpoAttachment.setImageResource(R.drawable.ic_attach_image);
                        ivLpoAttachment.setOnClickListener(v1 -> {
                            showPictureDialog();
                        });
                        currentAnimator = null;
                    }
                });
                set.start();
                currentAnimator = set;
            }
        });
        rlClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (currentAnimator != null) {
                    currentAnimator.cancel();
                }
                // Animate the four positioning/sizing properties in parallel,
                // back to their original values.
                AnimatorSet set = new AnimatorSet();
                set.play(ObjectAnimator
                        .ofFloat(expandedImageView, View.X, startBounds.left))
                        .with(ObjectAnimator
                                .ofFloat(expandedImageView,
                                        View.Y, startBounds.top))
                        .with(ObjectAnimator
                                .ofFloat(expandedImageView,
                                        View.SCALE_X, startScaleFinal))
                        .with(ObjectAnimator
                                .ofFloat(expandedImageView,
                                        View.SCALE_Y, startScaleFinal));
                set.setDuration(shortAnimationDuration);
                set.setInterpolator(new DecelerateInterpolator());
                set.addListener(new AnimatorListenerAdapter() {
                    @Override
                    public void onAnimationEnd(Animator animation) {
                        thumbView.setAlpha(1f);
                        expandedImageView.setVisibility(View.GONE);

                        isImageSet = false;
                        ivLpoAttachment.setImageResource(R.drawable.ic_attach_image);
                        ivLpoAttachment.setOnClickListener(v1 -> {
                            showPictureDialog();
                        });
//                        scrollView.setVisibility(View.VISIBLE);
                        rlComment.setVisibility(View.VISIBLE);
                        albView.setVisibility(View.VISIBLE);
                        rlAttachFile.setVisibility(View.VISIBLE);
                        rlSignature.setVisibility(View.VISIBLE);
                        btnProceed.setVisibility(View.VISIBLE);
                        btnRemove.setVisibility(View.INVISIBLE);
                        rlClose.setVisibility(View.INVISIBLE);

                        currentAnimator = null;
                    }

                    @Override
                    public void onAnimationCancel(Animator animation) {
                        thumbView.setAlpha(1f);
                        expandedImageView.setVisibility(View.GONE);
//                        scrollView.setVisibility(View.VISIBLE);
                        rlAttachFile.setVisibility(View.VISIBLE);
                        albView.setVisibility(View.VISIBLE);
                        rlComment.setVisibility(View.VISIBLE);
                        rlSignature.setVisibility(View.VISIBLE);
                        btnProceed.setVisibility(View.VISIBLE);
                        rlClose.setVisibility(View.INVISIBLE);
                        isImageSet = false;
                        ivLpoAttachment.setImageResource(R.drawable.ic_attach_image);
                        ivLpoAttachment.setOnClickListener(v1 -> {
                            showPictureDialog();
                        });
                        currentAnimator = null;
                    }
                });
                set.start();
                currentAnimator = set;
            }
        });
    }

    private RequestBody createPartFromString(String desc) {
        return RequestBody.create(MultipartBody.FORM, desc);
    }
    private MultipartBody.Part createFilePart(String partName, Uri fileUri) {
        String fileName = "";

        fileName = pdfName;
        fileName = fileName.replaceAll("[^a-zA-Z0-9\\s.-]", "");

        fileName = fileName.replaceAll(" ", "");
        InputStream iStream = null;
        if(pdfName.equals("")){
            try {
                Bitmap bitmap = ((BitmapDrawable) ivLpoAttachment.getDrawable()).getBitmap();
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                byte[] imageInByte = baos.toByteArray();
                SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmm", Locale.US);
                Calendar toCalendar = Calendar.getInstance();
                String date = dateFormat.format(toCalendar.getTime());
                RequestBody body = RequestBody.create(imageInByte);
                return MultipartBody.Part.createFormData(partName, date+".jpg", body);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        else {
            try {
                iStream = getContentResolver().openInputStream(fileUri);
                final byte[] inputData = getBytes(iStream);
                RequestBody requestFile = RequestBody.create(MediaType.parse(getContentResolver().getType(fileUri)), inputData);
                return MultipartBody.Part.createFormData(partName, fileName, requestFile);

            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public byte[] getBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteBuffer = new ByteArrayOutputStream();
        int bufferSize = 1024;
        byte[] buffer = new byte[bufferSize];

        int len = 0;
        while ((len = inputStream.read(buffer)) != -1) {
            byteBuffer.write(buffer, 0, len);
        }
        return byteBuffer.toByteArray();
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

    private void saveDataToTable() {
        try {
            CollectionHeaderDataModel data = new CollectionHeaderDataModel();


            if (pdfName.equals("")) {
                if (ivLpoAttachment.getDrawable() == null) {
                    data.setOtherAttachImage("");
                    data.setAttachType("");
                } else {
                    Bitmap bitmap1 = ((BitmapDrawable) ivLpoAttachment.getDrawable()).getBitmap();
                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                    bitmap1.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                    byte[] imageInByte1 = baos.toByteArray();
                    String encodedReceipt1 = Base64.encodeToString(imageInByte1, Base64.DEFAULT);
                    data.setOtherAttachImage(encodedReceipt1);
                    data.setAttachType("ArAttach");
                }

            } else {
                data.setOtherAttachImage("");
                data.setAttachType("ArAttach");
            }
//        String arseq= RouteTableAdapter.GetNextArSequence();
//        String arNumber1 = "AR_"+ LoginSharedPref.getRouteCode()+"_"+arseq;
            if (!(pdfName.equals("")) || (ivLpoAttachment.getDrawable() != null)) {
                RetReqImageAndPdfTableAdapter.insertNewCollectionHeader(data, arNumber);
            }

            // progressBar.show();

            Intent intent = new Intent();

            //Intent intent = new Intent("ar");
            intent.putExtra("Comment", etComment.getText().toString());
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("RetReqSeq", RetReqSeq);
            intent.putExtra("transaction_id", transaction_id);

            if (signaturePad.isEmpty()) {
                byte[] byteArray = null;
                intent.putExtra("signature", "");
            } else {
                Bitmap signatureBitmap = signaturePad.getSignatureBitmap();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                signatureBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                String encoded2 = Base64.encodeToString(byteArray, Base64.DEFAULT);
                intent.putExtra("signature", encoded2);
            }
            setResult(RESULT_OK, intent);

            finish();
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
        try {
            if (String.valueOf(tag).equals("proceed")) {
                saveDataToTable();
            }
            if (String.valueOf(tag).equals("sequence_error")) {
                return;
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
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

}