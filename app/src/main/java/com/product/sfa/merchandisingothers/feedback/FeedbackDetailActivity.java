package com.product.sfa.merchandisingothers.feedback;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.media.ExifInterface;
import android.media.MediaScannerConnection;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.provider.MediaStore;
import android.provider.OpenableColumns;
import android.provider.Settings;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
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
import com.karumi.dexter.listener.DexterError;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.PermissionRequestErrorListener;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.feedback.ProductFeedback.ImageDisplayAdapterNew;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.FeedbackPdfAndImageTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.VolleyMultipartRequest;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.ListFeedbackMessageKeys;
import static com.product.sfa.utils.volley.Constants.ListFeedbackMessageTag;
import static com.product.sfa.utils.volley.Constants.SelFeedbackHeaderImagesTag;
import static com.product.sfa.utils.volley.Constants.selFeedbackHeaderTag;


public class FeedbackDetailActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack  {
    View inventView,productdetail,productview;
    TextView tvTitle,tvDate,tvName,tvremarksdate,tvMobilenumber,tvSelectfile,tvNatureoffeedback,tvsatff_behavior,tvRemarks,tvstatus,tvfeedbacktype,tv_attachDocument;
    RecyclerView rvImagesItem,rvChat;
    ImageView ivAttach,ivLpoAttachment,ivFile,ivfileclose;
    EditText etMessage;
    String name;
    CardView cvMark_resolve,cvsend_reply,cvLpoAttachment,cvAttach;
    RelativeLayout rlback;
    TextView tvitemcode,tvitemname,tvitemcat,tvitemsubcat,tvitembrand;
    RecyclerView.LayoutManager layoutManager;
    private ArrayList<FeedbackDataModel> feed_list = new ArrayList<>();
    private ArrayList<FeedbackDataModel> image_list = new ArrayList<>();
    private ArrayList<FeedbackDataModel> chat_list = new ArrayList<>();
    private ImageDisplayAdapterNew imgdisplayadapter;
    private FeedbackDetailAdapter feedbackDetailAdapter;
    String Images="",cfb_id,fedback_type,encoded,cfb_number;
    ProgressBar progressBar;
    LanguageManager languageManager;
    Uri uriPdfFile;
    private RequestQueue rQueue;
    String pdfUrl = "";
    String pdfName = "";
    String nature_of_feedback;
    WebView webView;
    private static final String IMAGE_DIRECTORY = "/demonuts";
    private int GALLERY = 1, CAMERA = 2, FILE = 3;
    Boolean isImageSetAttach=false;
    String pdfpath="";
    String currentPhotoPath="";
    NestedScrollView nestedScrollView;
    private Handler handler = new Handler();
    private Runnable refreshRunnable;
    private final int REFRESH_INTERVAL = 5000;
    private boolean userScrolledUp = false;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FeedbackPdfAndImageTableAdapter.init(this);
        setContentView(R.layout.activity_feedback_detail);
        getIntentvalues();
        cast();
        initvaluetoview();
        listener();
        initImageRecyclerView();
        getFeedbackImageData();
        getFeedbackdetaildata();
        initItemRecyclerView();
        getchatData();
        NestedScrollView nestedScrollView = findViewById(R.id.nest_id);

// Scroll to the bottom when the page is loaded
        nestedScrollView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                // Remove the listener to avoid multiple calls
                nestedScrollView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                nestedScrollView.smoothScrollTo(0, nestedScrollView.getChildAt(0).getBottom());
            }
        });

// Listen for scroll changes
        nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() {
            @Override
            public void onScrollChange(NestedScrollView v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
                // Check if the user scrolled up
                if (scrollY < oldScrollY) {
                    userScrolledUp = true; // User scrolled up
                } else if (scrollY > oldScrollY && userScrolledUp) {
                    // User scrolled down after scrolling up
                    nestedScrollView.post(new Runnable() {
                        @Override
                        public void run() {
                            nestedScrollView.smoothScrollTo(0, nestedScrollView.getChildAt(0).getBottom());
                            userScrolledUp = false; // Reset the flag
                        }
                    });
                }
            }
        });

        if (nestedScrollView != null) {
            nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() {
                @Override
                public void onScrollChange(NestedScrollView v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
                }
            });
        } else {
            Log.e("FeedbackDetailActivity", "NestedScrollView is null");
        }

        startAutoRefresh();

    }

    private void startAutoRefresh() {
        refreshRunnable = new Runnable() {
            @Override
            public void run() {
                getchatData();  // Refresh chat data
                handler.postDelayed(this, REFRESH_INTERVAL);  // Schedule next refresh
            }
        };
        handler.post(refreshRunnable);
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(refreshRunnable);  // Stop the refresh when the activity is destroyed
    }

    @Override
    protected void onResume()
    {
        super.onResume();
        getchatData();

    }


    @Override
    protected void onStart()
    {
        super.onStart();
        getFeedbackImageData();
        getFeedbackdetaildata();
        getchatData();
    }

    private void getchatData() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
//                progressBar.setCancelable(false);
//                progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.ListFeedbackMessagePHP)
                    .setKeys(ListFeedbackMessageKeys)
                    .setValues(new String[]{cfb_id})
                    .setTag(ListFeedbackMessageTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
//        } else {
//            showAlertDialog("", "Alert", "No internet connection",
//                    "Ok", "", "");
        }


    }

    private void listener() {
        rlback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
            }
        });
        ivfileclose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cvAttach.setVisibility(View.GONE);
                tvSelectfile.setText("");
            }
        });
        ivAttach.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                requestMultiplePermissions();

            }
        });
        cvsend_reply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                validation();
            }
        });
        cvMark_resolve.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_resolve), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");


            }
        });

    }

    private void validation() {
        if(!(pdfName.equals("")) || (ivLpoAttachment.getDrawable() !=null) || !(etMessage.getText().toString().isEmpty())) {
//            cvLpoAttachment.setVisibility(View.GONE);
            saveTotable();
        }
        else
        {
            String msg=getResources().getString(R.string.no_message_to_send);
            Toast.makeText(FeedbackDetailActivity.this,msg, Toast.LENGTH_SHORT).show();

        }
        }

//    private void savetoResolved() {
//        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//        if (status.isConnected() != null) {
//            progressBar.setCancelable(false);
//            progressBar.show();
//            new CustomVolleyRequest.Builder()
//                    .with(this)
//                    .setUrl( URLNEW + Constants.ResovedFeedbackPHP)
//                    .setKeys(Constants.ResovedFeedbackKeys)
//                    .setValues(new String[]{cfb_id})
//                    .setTag(ResovedFeedbackTag)
//                    .setListener(this)
//                    .setLogfile(true)
//                    .setFullResponsePrint(false)
//                    .start();
//        }
//
//    }
private void savetoResolved() {
    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
    NetworkInfo networkInfo = status.isConnected();

    // Check if networkInfo is not null and the network is connected
//    if (networkInfo != null && networkInfo.isConnected()) {
//        // Initialize and show progress dialog
//        if (progressBar != null) {
//            progressBar.setCancelable(false);
//            progressBar.show();
//        }

        // Initiate the network request using CustomVolleyRequest
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + Constants.ResovedFeedbackPHP)
                .setKeys(Constants.ResovedFeedbackKeys)
                .setValues(new String[]{cfb_id})
                .setTag(Constants.ResovedFeedbackTag)
                .setListener(this)  // Set listener to handle response
                .setLogfile(true)
                .setFullResponsePrint(false)
                .start();
//    } else {
        // Handle no connection case
//        showAlertDialog(
//                getResources().getString(R.string.no_network_connection),
//                getResources().getString(R.string.please_check_internet),
//                getResources().getString(R.string.ok),
//                "",
//                ""
//        );
    }
//}



    private void saveTotable()
    {
        FeedbackDataModel data = new FeedbackDataModel();


        if(pdfName.equals("")){
            if (ivLpoAttachment.getDrawable() ==null)
            {
                data.setImgUrl("");
                data.setAttachImage("");
                data.setImage(null);
            }
            else {

                Bitmap bitmap1 = ((BitmapDrawable) ivLpoAttachment.getDrawable()).getBitmap();
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                bitmap1.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                byte[] imageInByte1 = baos.toByteArray();
                String encodedReceipt1 = Base64.encodeToString(imageInByte1, Base64.DEFAULT);
                data.setAttachImage(encodedReceipt1);
                data.setImgUrl("");
            }

        }
        else
            {
            data.setImgUrl(pdfpath);
            data.setAttachImage("");
        }
        data.setIns_message(etMessage.getText().toString());


        int pkey=0;


        if(!(tvSelectfile.equals("")) || (ivLpoAttachment.getDrawable() !=null) || !(etMessage.getText().toString().isEmpty())) {
            pkey=FeedbackPdfAndImageTableAdapter.insertNewCollectionHeader(data);
        }
        if(pkey>0)
        {
            UploadPhp();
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
        String[] mimeTypes =
                {"image/jpeg", "image/x-png"};
        Intent galleryIntent = new Intent(Intent.ACTION_PICK,
                android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        galleryIntent.putExtra(Intent.EXTRA_MIME_TYPES, mimeTypes);
        galleryIntent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(galleryIntent, GALLERY);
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
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions, PermissionToken token) {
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
        String[] mimeTypes = {
                "application/pdf",   // PDF files
                "application/msword",   // .doc
                "application/vnd.openxmlformats-officedocument.wordprocessingml.document",  // .docx
                "application/vnd.ms-excel",  // .xls
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",  // .xlsx
                "text/plain"  // Plain text files
        };

//        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
//        intent.setType("/"); // This allows multiple types of files to be selected
//        intent.putExtra(Intent.EXTRA_MIME_TYPES, mimeTypes); // Set the MIME types
//        intent.addCategory(Intent.CATEGORY_OPENABLE); // Make sure only openable files are shown
//        startActivityForResult(Intent.createChooser(intent, getResources().getString(R.string.Select_Pdf)), FILE);

        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("application/pdf"); // Set this to the type of file you want to pick
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        startActivityForResult(Intent.createChooser(intent, "Select PDF"), FILE);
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
                    cvLpoAttachment.setVisibility(View.VISIBLE);
                    Toast.makeText(FeedbackDetailActivity.this, getResources().getString(R.string.Image_Saved), Toast.LENGTH_SHORT).show();
                    ivLpoAttachment.setImageBitmap(finalBitmap[0]);
                    isImageSetAttach = true;
                    pdfName = "";


                } catch (IOException e) {
                    e.printStackTrace();
                    Toast.makeText(FeedbackDetailActivity.this, getResources().getString(R.string.Failed), Toast.LENGTH_SHORT).show();
                }
            }

        }
//        else if (requestCode == CAMERA) {
//            cvLpoAttachment.setVisibility(View.VISIBLE);
//            cvAttach.setVisibility(View.GONE);
////                cvAttachFileImage.setVisibility(View.VISIBLE);
////                cvAttachFile.setVisibility(View.GONE);
//            final Bitmap[] finalBitmap1 = new Bitmap[1];
//
//            File imgFile = new File(currentPhotoPath);
//            finalBitmap1[0] = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
//            finalBitmap1[0] = getResizedBitmap(finalBitmap1[0], 1024);
//            ivLpoAttachment.setImageBitmap(finalBitmap1[0]);
////                ivAttachFileImage.setImageBitmap(thumbnail1);
//            saveImage(finalBitmap1[0]);
//            isImageSetAttach = true;
//            pdfName = "";
//
//
//            Toast.makeText(FeedbackDetailActivity.this, getResources().getString(R.string.Image_Saved), Toast.LENGTH_SHORT).show();
//
//        }


        else if (requestCode == CAMERA) {
            cvLpoAttachment.setVisibility(View.VISIBLE);
            cvAttach.setVisibility(View.GONE);

            // Ensure the image is not null
            File imgFile = new File(currentPhotoPath);
            if (imgFile.exists()) {
                Bitmap bitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());

                // Optionally resize the bitmap
                bitmap = getResizedBitmap(bitmap, 1024);

                // Correct the orientation if necessary
                try {
                    bitmap = rotateImageIfRequired(bitmap, Uri.fromFile(imgFile));
                } catch (IOException e) {
                    e.printStackTrace();
                }

                // Set the image to ImageView
                ivLpoAttachment.setImageBitmap(bitmap);

                // Save the image
                saveImage(bitmap);

                // Set flags or any other variables
                isImageSetAttach = true;
                pdfName = "";

                // Show a confirmation Toast
                cvLpoAttachment.setVisibility(View.VISIBLE);
                Toast.makeText(FeedbackDetailActivity.this, getResources().getString(R.string.Image_Saved), Toast.LENGTH_SHORT).show();
            }
        }

        else if (requestCode == FILE) {
            cvLpoAttachment.setVisibility(View.GONE);
            cvAttach.setVisibility(View.VISIBLE);
            if (tvSelectfile.getText().length() > 0) {
                tvSelectfile.setText("");
            }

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
                String createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                pdfpath="FB_"+createdDate;
                String destinationFolderName = "/SFA/feedback";
                String destinationPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + destinationFolderName+"/";

                File destinationFolder = new File(destinationPath);
                if (!destinationFolder.exists()) {
                    destinationFolder.mkdirs();
                }
//                String invoiceNumber;
//                invoiceNumber = SalesTransactionHeaderTableAdapter.getInvoiceNumber();
                String destinationFileName = pdfpath+".pdf"; // Replace with your desired file name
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

    private Bitmap rotateImageIfRequired(Bitmap img, Uri selectedImage) throws IOException {
        ExifInterface ei = new ExifInterface(selectedImage.getPath());
        int orientation = ei.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_UNDEFINED);

        switch (orientation) {
            case ExifInterface.ORIENTATION_ROTATE_90:
                return rotateImage(img, 90);
            case ExifInterface.ORIENTATION_ROTATE_180:
                return rotateImage(img, 180);
            case ExifInterface.ORIENTATION_ROTATE_270:
                return rotateImage(img, 270);
            default:
                return img;
        }
    }

    private Bitmap rotateImage(Bitmap img, int degree) {
        Matrix matrix = new Matrix();
        matrix.postRotate(degree);
        return Bitmap.createBitmap(img, 0, 0, img.getWidth(), img.getHeight(), matrix, true);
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



    private void getIntentvalues() {
        if (getIntent().hasExtra("cfb_ID")) {


            cfb_id = getIntent().getStringExtra("cfb_ID");
            fedback_type = getIntent().getStringExtra("fedback_type");
            cfb_number = getIntent().getStringExtra("cfb_number");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    private void initvaluetoview() {
        if(fedback_type.equals("Product"))
        {
            productview.setVisibility(View.VISIBLE);
        }
        else
        {
            productview.setVisibility(View.GONE);
        }
    }
    private void getFeedbackImageData() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl( URLNEW + Constants.SelFeedbackHeaderImagesPHP)
                    .setKeys(Constants.SelFeedbackHeaderImagesKeys)
                    .setValues(new String[]{cfb_id})
                    .setTag(SelFeedbackHeaderImagesTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        }
    }

    private void getFeedbackdetaildata() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl( URLNEW + Constants.selFeedbackHeaderPHP)
                    .setKeys(Constants.selFeedbackHeaderKeys)
                    .setValues(new String[]{cfb_id})
                    .setTag(selFeedbackHeaderTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        }
    }

    private void initItemRecyclerView() {
        rvChat = findViewById(R.id.rv_chat_items);
        setCustomerLayoutManager();
        feedbackDetailAdapter = new FeedbackDetailAdapter(this, chat_list,pdfUrl);
        rvChat.setAdapter(feedbackDetailAdapter);


    }

    private void setCustomerLayoutManager() {
        rvChat.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void initImageRecyclerView() {
        rvImagesItem = findViewById(R.id.rv_item_images);
        layoutManager = new GridLayoutManager(this, 2);
        rvImagesItem.setLayoutManager(layoutManager);
        rvImagesItem.setAdapter(imgdisplayadapter);
        image_list = new ArrayList<>();
        imgdisplayadapter = new ImageDisplayAdapterNew(this,image_list);
        rvImagesItem.setAdapter(imgdisplayadapter);

    }

    private void cast() {
        inventView = findViewById(R.id.abl_customer_selection);
        rlback = inventView.findViewById(R.id.rl_back);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        productview = findViewById(R.id.product_details_con);
        tvitemcode = productview.findViewById(R.id.tv_item_code);
        tvitemname = productview.findViewById(R.id.tv_item_name);
        tvitemcat = productview.findViewById(R.id.tv_item_category);
        tvitemsubcat = productview.findViewById(R.id.tv_item_sub_category);
        tvitembrand = productview.findViewById(R.id.tv_brand);
        productdetail = findViewById(R.id.product_details);
        tvremarksdate= findViewById(R.id.tv_date_remarks);
        tvDate = productdetail.findViewById(R.id.tv_date);
        tvName = productdetail.findViewById(R.id.tv_cus_name);
        tvMobilenumber =productdetail. findViewById(R.id.tv_mobile);
        tvNatureoffeedback =productdetail. findViewById(R.id.tv_natureof_feedback);
        tvsatff_behavior =productdetail. findViewById(R.id.tv_staff_behaviour);
        tvstatus =productdetail. findViewById(R.id.tv_status);
        tvRemarks = findViewById(R.id.tv_remarks);
        tv_attachDocument = findViewById(R.id.tv_attachDocument);
        ivAttach = findViewById(R.id.iv_attach_pdf);
        ivFile = findViewById(R.id.iv_file);
        ivfileclose = findViewById(R.id.iv_file1);
        cvMark_resolve = findViewById(R.id.cv_mark_as_read);
        cvsend_reply = findViewById(R.id.cv_send_reply);
        cvLpoAttachment = findViewById(R.id.LpoAttachment);
        cvAttach = findViewById(R.id.cv_attach);
        ivLpoAttachment = findViewById(R.id.iv_img_capture);
        tvSelectfile = findViewById(R.id.tv_attachDocument_new);
        etMessage = findViewById(R.id.et_dcd_search);
        NestedScrollView nestedScrollView = findViewById(R.id.nest_id);
        Handler handler = new Handler();

        progressBar = new ProgressBar(this);
        languageManager=new LanguageManager(this);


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
//        } else if (String.valueOf(tag).equals("submit")) {
//            CheckNetworkStatus status = new CheckNetworkStatus(FeedbackDetailActivity.this);
//            if (status.isConnected() != null) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//                UploadPhp();
//            } else {
//                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
//
//            }
        }
        else if (String.valueOf(tag).equals("proceed")) {
            savetoResolved();
            finish();

        }


    }

//    private void UploadPhp() {
//        InputStream iStream = null;
//        try {
//            iStream = getContentResolver().openInputStream(uriAttach);
//            final byte[] inputDataPdf = getBytes(iStream);
//
//
//            if (!progressBar.isShowing()) {
//                progressBar.show();
//                progressBar.dismiss();
//            }
//            SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
//            Calendar toCalendar = Calendar.getInstance();
//            String date = dateFormat.format(toCalendar.getTime());
//            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST,URLNEW + Constants.PostInsFeedbackMessagesPHP,
//                    new Response.Listener<NetworkResponse>() {
//                        @Override
//                        public void onResponse(NetworkResponse response) {
//                            rQueue.getCache().clear();
//                            String resultResponse = new String(response.data);
////                            try {
//                            Log.d("response", resultResponse);
//
//                            if (resultResponse.contains(Constants.JSON_NO_DATA)) {
//                                if (progressBar.isShowing()) {
//                                    progressBar.dismiss();
//                                }
//                                Alert(resultResponse);
//                            } else {
//                                if (!isFinishing()) {
//                                    progressBar.dismiss();
//                                }
//
//                            }
//
//                        }
//                    },
//                    new Response.ErrorListener() {
//                        @Override
//                        public void onErrorResponse(VolleyError error) {
//                            if (progressBar.isShowing()) {
//                                progressBar.dismiss();
//                            }
//                            showAlertDialog("", error.getMessage(),  getResources().getString(R.string.ok), "", "");
//                        }
//                    }) {
//
//                @Override
//                protected Map<String, String> getParams() throws AuthFailureError {
//                    Map<String, String> params = new HashMap<>();
//                    params.put("fdm_cfb_ID", cfb_id);
//                    params.put("UserID", LoginSharedPref.getUserId() );
//                    params.put("Message", String.valueOf(etMessage.getText()));
//
//                    Loggable.d("fdm_cfb_ID",cfb_id );
//                    Loggable.d("UserID", LoginSharedPref.getUserId());
//                    Loggable.d("Message", String.valueOf(etMessage.getText()));
////                    Loggable.d("Number", String.valueOf(etmobileNo.getText()));
////                    Loggable.d("Type", "GR");
////                    Loggable.d("FeedbackNature",cfn_ID);
////                    Loggable.d("Remarks",String.valueOf(etRemarks.getText()));
//
//
//                    return params;
//                }
//
//                /*
//                 *pass files using below method
//                 * */
//                @Override
//                protected Map<String, DataPart> getByteData() {
//                    Map<String, DataPart> params = new HashMap<>();
//                    params.put("ImageType", new DataPart("Document", inputDataPdf));
//                    Loggable.d("ImageType", String.valueOf(inputDataPdf));
//
//                    return params;
//                }
//            };
//
//
//            volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
//                    0,
//                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
//                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
//            rQueue = Volley.newRequestQueue(FeedbackDetailActivity.this);
//            rQueue.add(volleyMultipartRequest);
//
//        } catch (FileNotFoundException e) {
//            e.printStackTrace();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//
//
//    }
private void UploadPhp() {
//        try {
    ArrayList<FeedbackDataModel> imageData = FeedbackPdfAndImageTableAdapter.getAllListByAttachImageNotUploaded();
    if (imageData.size() != 0) {
        if (!progressBar.isShowing()) {
            progressBar.show();
        }

        SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
        Calendar toCalendar = Calendar.getInstance();
        String date = dateFormat.format(toCalendar.getTime());

        VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + Constants.PostInsFeedbackMessagesPHP,
                new Response.Listener<NetworkResponse>() {
                    @Override
                    public void onResponse(NetworkResponse response) {
                        rQueue.getCache().clear();
                        String resultResponse = new String(response.data);

                        Log.d("response", resultResponse);

                        if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
//                                Alert(resultResponse);
                        } else {
                            // Dismiss the progress bar when the upload is successful
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            FeedbackPdfAndImageTableAdapter.updateUploadStatus("Y", Integer.valueOf(imageData.get(0).getpKey()));
                            String path3 = imageData.get(0).getImgUrl();
                            String path1 = "/SFA/feedback/";
                            deleteFile(path3, path1);
                            etMessage.setText(""); // Clear message input
//                                tv_attachDocument.setText(""); // Clear attachment field
                            cvAttach.setVisibility(View.GONE);
                            tvSelectfile.setText("");
                            ivLpoAttachment.setImageDrawable(null);
                            cvLpoAttachment.setVisibility(View.GONE);
                            FeedbackPdfAndImageTableAdapter.delete();
                            getchatData();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        showAlertDialog("", error.getMessage(), getResources().getString(R.string.ok), "", "");
                    }
                }) {

            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("fdm_cfb_ID", cfb_id);
                params.put("UserID", LoginSharedPref.getUsrId());
                params.put("Message", imageData.get(0).getIns_message());

                Loggable.d("fdm_cfb_ID", cfb_id);
                Loggable.d("UserID", LoginSharedPref.getUsrId());
                Loggable.d("Message", String.valueOf(etMessage.getText()));

                return params;
            }

            @Override
            protected Map<String, DataPart> getByteData() {
                Map<String, DataPart> params = new HashMap<>();
                byte[] byteArray;
                String fileName = "";
                String pdfpath2 = imageData.get(0).getImgUrl();
                String pdfFilePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/feedback/" + pdfpath2 + ".pdf";
                String path = "/SFA/feedback/";
                // Check if PDF file exists for the collection number
                boolean pdfExists = checkPdfExists(pdfFilePath);
                if (pdfExists || (imageData.get(0).getImage() != null && imageData.get(0).getImage().length > 0)) {

                    if (pdfExists) {
                        byteArray = convertPdfToByteArray(imageData.get(0).getImgUrl(), path); // Convert PDF file to byte array
                        fileName = "pdfCapture" + date + ".pdf";
                    } else {
                        fileName = "imgCapture" + date + ".jpg";
                        String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
                        byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                    }
                } else {
//                        fileName = "imgCapture" + date + ".jpg";
                    byteArray = new byte[0];
                }
                params.put("file", new DataPart(fileName, byteArray)); // Add the data part
                return params;
            }

        };

        volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                0,
                DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        rQueue = Volley.newRequestQueue(FeedbackDetailActivity.this);
        rQueue.add(volleyMultipartRequest);
//        }
//        catch (Exception e){
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//        }
    }
}


    public byte[] base64ToByteArray(String base64Data) {
        return Base64.decode(base64Data, Base64.DEFAULT);
    }

    public void deleteDirectory(String path) {
        // Create the full path to the directory
        String directoryPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/" + path;

        // Create a File object for the specified directory
        File directory = new File(directoryPath);

        // Check if the directory exists
        if (directory.exists() && directory.isDirectory()) {
            // Call the recursive method to delete all files and subdirectories
            deleteRecursive(directory);

            // After deleting contents, delete the directory itself
            if (directory.delete()) {
                // Directory deleted successfully
                // Toast.makeText(this, "Directory deleted successfully", Toast.LENGTH_SHORT).show();
            } else {
                // Failed to delete the directory
                // Toast.makeText(this, "Failed to delete the directory", Toast.LENGTH_SHORT).show();
            }
        } else {
            // Directory does not exist or is not a directory
            // Toast.makeText(this, "Directory does not exist", Toast.LENGTH_SHORT).show();
        }
    }

    private void deleteRecursive(File fileOrDirectory) {
        // If it's a directory, delete all its contents recursively
        if (fileOrDirectory.isDirectory()) {
            File[] contents = fileOrDirectory.listFiles();
            if (contents != null) {
                for (File file : contents) {
                    deleteRecursive(file);
                }
            }
        }

        // Delete the file or empty directory
        fileOrDirectory.delete();
    }


    //     private void Alert(String resultResponse)
//     {
//    }
    private boolean checkPdfExists(String filePath) {
        File file = new File(filePath);
        return file.exists() && file.isFile();
    }
    public void deleteFile(String fileName,String path) {

        String destinationPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + path +fileName+".pdf";

        File destinationFolder = new File(destinationPath);

// Check if the folder exists before attempting to delete
        if (destinationFolder.exists()) {
            // Delete all files inside the folder first (if needed)
            File[] files = destinationFolder.listFiles();
            if (files != null) {
                for (File file : files) {
                    file.delete();
                }
            }

            // Delete the folder itself
            if (destinationFolder.delete()) {
                // Folder deleted successfully
//                Toast.makeText(this, "PDF folder deleted successfully", Toast.LENGTH_SHORT).show();
            } else {
                // Unable to delete the folder
//                Toast.makeText(this, "Failed to delete PDF folder", Toast.LENGTH_SHORT).show();
            }
        } else {
            // Folder does not exist
//            Toast.makeText(this, "PDF folder does not exist", Toast.LENGTH_SHORT).show();
        }

    }

    private byte[] convertPdfToByteArray(String filename,String path) {

        File savedFile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + path+filename+".pdf");
        byte[] pdfByteArray = null;

        try {
            InputStream inputStream = new FileInputStream(savedFile);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            int length;
            while ((length = inputStream.read(buffer)) > 0) {
                byteArrayOutputStream.write(buffer, 0, length);
            }
            pdfByteArray = byteArrayOutputStream.toByteArray();

            // Close streams
            byteArrayOutputStream.close();
            inputStream.close();

            // File content successfully read into byte array
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, getResources().getString(R.string.failed_to_read_file_content), Toast.LENGTH_SHORT).show();
        }
        return pdfByteArray;
    }




    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case SelFeedbackHeaderImagesTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    image_list.clear();
//                    imgdisplayadapter.notifyDataSetChanged();
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelFeedbackHeaderImagesJson, Constants.JSON_ARRAY_RESULT);
                    tvRemarks.setText(res[0][1]);


                    // Clear the list and add new image data
                    image_list.clear();
                    String[] Images = res[0][2].split(",");

                    if (Images.length == 0 || res[0][2].isEmpty()) {
                        rvImagesItem.setVisibility(View.GONE); // Hide RecyclerView if no images
                    } else {
                        rvImagesItem.setVisibility(View.VISIBLE); // Show RecyclerView if images exist

                        for (String imageJob : Images) {
                            FeedbackDataModel model = new FeedbackDataModel();
                            model.setHeaderImage(imageJob.trim()); // Make sure this is the correct setter
                            image_list.add(model);
                        }
                        Log.d("ImageLoad", "Images response: " + res[0][2]);

                        imgdisplayadapter.notifyDataSetChanged();
                    }

                    // Dismiss progress bar after updating images
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            }
            break;


            case selFeedbackHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
//                    statusList.clear();
//                    serviceJobKpiAdapter.notifyDataSetChanged();
                } else {

//                    tvRangeCount.setVisibility(View.VISIBLE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.selFeedbackHeaderJson, Constants.JSON_ARRAY_RESULT);
                    tvDate.setText(res[0][0]);
                    tvremarksdate.setText(res[0][0]);
                    tvstatus.setText(res[0][1]);
                    tvMobilenumber.setText(res[0][2]);
                    tvsatff_behavior.setText(res[0][3]);
                    nature_of_feedback=res[0][3];
                    tvName.setText(res[0][4]);
                    tvTitle.setText(res[0][4]);
                    tvitemcode.setText(res[0][6]);
                    if(languageManager.getLang().equals("en")){
                        tvitemname.setText(res[0][7]);
                        tvitemcat.setText(res[0][8]);
                        tvitemsubcat.setText(res[0][10]);
                        tvitembrand.setText(res[0][9]);
                    }
                    else{
                        tvitemname.setText(res[0][11]);
                        tvitemcat.setText(res[0][12]);
                        tvitemsubcat.setText(res[0][13]);
                        tvitembrand.setText(res[0][14]);
                    }
//                    cvOpen.setCardBackgroundColor(Color.parseColor("#ffffff"));
//                    cvResolved.setCardBackgroundColor(Color.parseColor("#ffffff"));
//                    cvActionTaken.setCardBackgroundColor(Color.parseColor("#ffffff"));
//                    serviceJobKpiAdapter.notifyDataSetChanged();
//                    tvRangeCount.setText(String.valueOf(joblist.size()));
                    progressBar.dismiss();
                }
            }
            break;
            case ListFeedbackMessageTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    chat_list.clear();
//                    tvRangeCount.setVisibility(View.VISIBLE);
                    feedbackDetailAdapter.notifyDataSetChanged();
                } else {

//                    tvRangeCount.setVisibility(View.VISIBLE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.ListFeedbackMessageJson, Constants.JSON_ARRAY_RESULT);

                    chat_list.clear();


                    for (int i = 0; i < res.length; i++) {

                        FeedbackDataModel model = new FeedbackDataModel();
                        model.setFdm_ID(res[i][0]);
                        model.setFdm_Message(res[i][1]);
                        model.setFdm_Attachments(res[i][2]);
                        if(languageManager.getLang().equals("en")){
                            model.setUsr_Name(res[i][3]);
                        }
                        else{
                            model.setUsr_Name(res[i][7]);
                        }
                        model.setMsg_createddate(res[i][4]);
                        model.setMsg_type(res[i][5]);
                        model.setMode(res[i][6]);
                        chat_list.add(model);
                    }
                    feedbackDetailAdapter.notifyDataSetChanged();
//                    NestedScrollView nestedScrollView = (NestedScrollView) findViewById(R.id.nest_id);
//
//                    nestedScrollView.post(new Runnable() {
//                        @Override
//                        public void run() {
//                            // Scroll to the bottom of the NestedScrollView content
//                            nestedScrollView.smoothScrollTo(0, nestedScrollView.getChildAt(0).getBottom());
//                        }
//                    });
////                    NestedScrollView nestedScrollView = findViewById(R.id.nest_id);


                }
            }


            break;

            case Constants.ResovedFeedbackTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.ResovedFeedbackTag);
                } else {

                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.ResovedFeedbackJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success")) {

                            finish();

                        } else {


                            showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "");
                        }
                    }
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
                }
            }
                break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == SelFeedbackHeaderImagesTag) {
            progressBar.dismiss();
        }
    }



}