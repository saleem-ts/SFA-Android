package com.product.sfa.merchandisingothers.feedback.generalFeedback;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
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
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkError;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.hbb20.CountryCodePicker;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.merchandisingothers.feedback.FeedbackDataModel;
import com.product.sfa.merchandisingothers.feedback.FeedbackHeaderAdapter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.listeners.ImageCapturingCallBackListener;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerFeedbackDataModel;
import com.product.sfa.utils.spinner.SpinnerfeedbackAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FeedbackImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ImageTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.VolleyMultipartRequest;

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
import static com.product.sfa.utils.volley.Constants.ListfeedbackNatureTag;

public class GeneralFeedbackActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, ImageCapturingCallBackListener, CustomAlertDialog.OnAlertButtonClickListeners{
    View inventView;
    RelativeLayout rlback,rlReason;
    ImageView ivReason;
    EditText etname,etmobileNo,etRemarks;
    TextView tvTitle,tvcount,btSubmit;
    private ArrayList<FeedbackDataModel> feed_list = new ArrayList<>();
    private FeedbackHeaderAdapter feedbackHeaderAdapter;
    CardView cvgeneralfeedback,cvproductfeedback;
    RecyclerView rvFeedbackItems;
    Animation fadeInAnimation;
    private Spinner spinnerCat;
    ArrayList<SpinnerFeedbackDataModel> spinnerCatList;
    SpinnerfeedbackAdapter spinnerfeedbackAdapter;
    RecyclerView rvCaptureImage;
    RecyclerView.LayoutManager layoutManager;
    private GeneralFeedbackImageAdapter generalFeedbackImageAdapter;
    private ArrayList<CaptureImagefeedbackArrayList> capturelists = new ArrayList<>();
    String currentPhotoPath = "";
    ProgressBar progressBar;
    String cusID,tran_id;
    private RequestQueue rQueue;
    String type,transaction_id;
    Boolean alertFlag = false;
    Context context;
    String cfn_ID,cfn_name;
    private CountryCodePicker ccp;

    String uniqeid;
    private Boolean Imageset;
    private static final int REQUEST_IMAGE_CAPTURE = 101;
    private static final int REQUEST_IMAGE_PICK = 102;
    private static final int REQUEST_OTHER = 1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ImageTableAdapter.init(this);
        FeedbackImageTableAdapter.init(this);

        setContentView(R.layout.activity_general_feedback);
        getIntentValues();
        cast();
        spinnerfeedbackAdapter = new SpinnerfeedbackAdapter(this, spinnerCatList);
        spinnerCat.setAdapter(spinnerfeedbackAdapter);
        initValuesToViews();
        listner();
        loadData();
//        recyclerViewLoadData();
        fetchSpinnerData();
    }
    private void feedbacknaturespinner() {
        // Check if the data list is not empty
        if (spinnerCatList != null && !spinnerCatList.isEmpty()) {
            spinnerfeedbackAdapter.notifyDataSetChanged();  // Update the spinner adapter
        } else {
            Toast.makeText(this, getResources().getString(R.string.no_data_available), Toast.LENGTH_SHORT).show();
        }
    }

    private void fetchSpinnerData() {
        // Check network status before sending request
        CheckNetworkStatus status = new CheckNetworkStatus(this);

        if (status.isConnected() != null) {
            progressBar.setCancelable(false);  // Show progress bar
            progressBar.show();

            // Create the web service request (using Volley)
            StringRequest stringRequest = new StringRequest(Request.Method.POST, URLNEW + Constants.ListfeedbackNaturePHP,
                    new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            progressBar.dismiss();  // Dismiss progress bar
                            // Parse the response and populate the spinner
                            ArrayList<SpinnerFeedbackDataModel> dataList = parseResponse(response);
                            updateSpinnerData(dataList);  // Update spinner with fetched data
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            progressBar.dismiss();  // Dismiss progress bar on error
                            // Call your existing error handler
                            onVolleyErrorEventListener(error.getMessage(), null, null, null, null, null);
                        }
                    });

            // Add the request to the Volley request queue
            RequestQueue queue = Volley.newRequestQueue(this);
            queue.add(stringRequest);
        } else {
            // Handle no internet connection
            Toast.makeText(this, getResources().getString(R.string.No_internet_connection), Toast.LENGTH_LONG).show();
        }
    }

    private ArrayList<SpinnerFeedbackDataModel> parseResponse(String response) {
        ArrayList<SpinnerFeedbackDataModel> dataList = new ArrayList<>();

        // Parse the response using your custom method
        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.ListfeedbackNatureJson, Constants.JSON_ARRAY_RESULT);

        // Create SpinnerFeedbackDataModel objects and add to the list
        for (int i = 0; i < res.length; i++) {
            SpinnerFeedbackDataModel model = new SpinnerFeedbackDataModel();
            model.setId(res[i][0]);  // Set ID
            model.setCode(res[i][1]);  // Set ID
            model.setName(res[i][2]);  // Set name (assuming this is the display value)
            dataList.add(model);
        }

        return dataList;
    }
    private void updateSpinnerData(ArrayList<SpinnerFeedbackDataModel> dataList) {
        // Clear the old data
        spinnerCatList.clear();

        // Add the new data
        spinnerCatList.addAll(dataList);

        // Notify the adapter that the data has changed
        spinnerfeedbackAdapter.notifyDataSetChanged();
    }

//    private void recyclerViewLoadData() {
//        clearListFromAdapter();
//        ArrayList<CaptureImagefeedbackArrayList> list = FeedbackImageTableAdapter.getListOfImage("before", "1");
//        for (int i = 0; i < list.size(); i++) {
//            ByteArrayInputStream imageStream = new ByteArrayInputStream(list.get(i).getImage());
//            Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
//            CaptureImagefeedbackArrayList model = new CaptureImagefeedbackArrayList();
//            model.setImage(bitmapImage);
//            capturelists.add(model);
//        }
//
//            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
//                    R.drawable.addimage);
//            CaptureImagefeedbackArrayList model = new CaptureImagefeedbackArrayList();
//            model.setImage(icon);
//            capturelists.add(model);
//
//
//
//        generalFeedbackImageAdapter.notifyDataSetChanged();
//    }

    private void clearListFromAdapter() {
        if (generalFeedbackImageAdapter != null) {
            capturelists.clear();
            generalFeedbackImageAdapter.notifyDataSetChanged();
        }
    }

    private void loadData() {
        Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                R.drawable.ic_attach_image);
        CaptureImagefeedbackArrayList model = new CaptureImagefeedbackArrayList();
        model.setImage2(icon);
        capturelists.add(model);
        generalFeedbackImageAdapter.notifyDataSetChanged();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {


            cusID = getIntent().getStringExtra("customer_id");
            tran_id = getIntent().getStringExtra("transaction_id");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    private void cast() {

        inventView = findViewById(R.id.abl_customer_selection);
        rlback = inventView.findViewById(R.id.rl_back);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        etname = findViewById(R.id.et_fullname);
        etmobileNo = findViewById(R.id.et_Mobile_number);
        etRemarks = findViewById(R.id.et_remarks);
        btSubmit = findViewById(R.id.tv_Submit);
        spinnerCat = findViewById(R.id.sp_feedback_nature);
        ccp = findViewById(R.id.cc_picker);
        tvcount = findViewById(R.id.tv_note_count_capture);

        spinnerCatList = new ArrayList<>();
        progressBar = new ProgressBar(this);

        initImageRecyclerView();

    }

    private void initImageRecyclerView() {
        rvCaptureImage = findViewById(R.id.rv_competitor);
        layoutManager = new GridLayoutManager(this, 4);
        rvCaptureImage.setLayoutManager(layoutManager);
        rvCaptureImage.setAdapter(generalFeedbackImageAdapter);
        capturelists = new ArrayList<>();
        generalFeedbackImageAdapter = new GeneralFeedbackImageAdapter(capturelists, this);
        rvCaptureImage.setAdapter(generalFeedbackImageAdapter);
    }

    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.general_feedback));
    }

    private void initItemsRecylerView() {
    }

    private void listner() {
        rlback.setOnClickListener(view -> {
            finish();

        });
        etname.addTextChangedListener(new TextWatcher() {
            private boolean isFormatting = false; // Flag to prevent recursion

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No action needed before text changes
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // No action needed during text changes
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Prevent infinite recursion
                if (isFormatting) return;

                isFormatting = true; // Start formatting

                String inputText = s.toString();
                StringBuilder formattedString = new StringBuilder();

                // Capitalize the first letter of each word
                boolean capitalizeNext = true;
                for (char c : inputText.toCharArray()) {
                    if (Character.isWhitespace(c)) {
                        capitalizeNext = true; // Next character should be capitalized
                        formattedString.append(c); // Preserve space
                    } else {
                        if (capitalizeNext) {
                            formattedString.append(Character.toUpperCase(c)); // Capitalize
                            capitalizeNext = false; // Next character should not be capitalized
                        } else {
                            formattedString.append(Character.toLowerCase(c)); // Lowercase
                        }
                    }
                }

                // Set the formatted text back
                etname.removeTextChangedListener(this); // Remove listener to prevent infinite loop
                etname.setText(formattedString.toString());
                etname.setSelection(formattedString.length()); // Move the cursor to the end
                etname.addTextChangedListener(this); // Re-add listener

                isFormatting = false; // End formatting
            }
        });


//        etRemarks.addTextChangedListener(new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//
//            }
//
//            @Override
//            public void onTextChanged(CharSequence s, int start, int before, int count) {
//
//            }
//
//            @Override
//            public void afterTextChanged(Editable s) {
//                tvcount.setVisibility(View.VISIBLE);
//                tvcount.setText(etRemarks.getText().length() + "/500");
//
//
//            }
//        });

        etRemarks.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No action needed before text changes
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // No action needed during text changes
            }

            @Override
            public void afterTextChanged(Editable s) {
                tvcount.setVisibility(View.VISIBLE);
                tvcount.setText(etRemarks.getText().length() + "/500");

                String inputText = s.toString();
                StringBuilder capitalizedText = new StringBuilder();

                boolean capitalizeNext = true; // To capitalize the first letter of each new sentence
                for (int i = 0; i < inputText.length(); i++) {
                    char currentChar = inputText.charAt(i);

                    // Capitalize the first letter after punctuation or start of text
                    if (capitalizeNext && Character.isLetter(currentChar)) {
                        currentChar = Character.toUpperCase(currentChar);
                        capitalizeNext = false; // Reset so next characters are lowercase unless condition met
                    }

                    capitalizedText.append(currentChar);

                    // Check for sentence-ending characters to set the flag for capitalization
                    if (currentChar == '.' || currentChar == '!' || currentChar == '?') {
                        capitalizeNext = true; // After punctuation, capitalize next letter
                    }
                }

                // Remove listener to avoid recursion
                etRemarks.removeTextChangedListener(this);

                // Set the updated text
                etRemarks.setText(capitalizedText.toString());
                etRemarks.setSelection(etRemarks.getText().length()); // Move cursor to the end

                // Re-add the listener
                etRemarks.addTextChangedListener(this);
            }
        });







        btSubmit.setOnClickListener(view -> {
//            showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
            if (checkGeneralComplaintEntries()) {
                new CustomAlertDialog.Builder()
                        .with(GeneralFeedbackActivity.this)
                        .setTitle("")
                        .setDescription(getResources().getString(R.string.Do_you_want_to_proceed))
                        .setPositiveButtonText(getResources().getString(R.string.yes))
                        .setNegativeButtonText(getResources().getString(R.string.no))
                        .isCancelable(true)
                        .setListener(GeneralFeedbackActivity.this)
                        .setTag("submit")
                        .show();

            }

        } );

        spinnerCat.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//                if (position > 0) {
                // Get the selected asset type ID
//                if (position == 0) {
//                    String cfn_ID = "";
//                }
//                else{
                    cfn_name = spinnerCatList.get(position).getName();
                    cfn_ID = spinnerCatList.get(position).getId();
//                }


            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });



    }

//    private boolean checkGeneralComplaintEntries() {
//        for (int i = 0; i < capturelists.size(); i++) {
//            // Get the image from the list
//            Bitmap image = capturelists.get(i).getImage2();
//
//            // Check if the image is null
//            if (image == null) {
//                customAlert("Please Attach image");
//                return false;
//            }
//
//            // Convert the image to a byte array
//            ByteArrayOutputStream stream = new ByteArrayOutputStream();
//            image.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//            byte[] byteArray = stream.toByteArray();
//
//            // Check if the byte array is empty
//            if (byteArray.length == 0) {
//                customAlert("Please Attach image");
//                return false;
//            }
//        }
//        if (String.valueOf(etname.getText()).length() == 0) {
//                customAlert(getResources().getString(R.string.Enter_Customer_name));
//                return false;
//            } else if (String.valueOf(etmobileNo.getText()).length() == 0) {
//                customAlert(getResources().getString(R.string.Enter_Customer_mobile));
//                return false;
//            } else if (String.valueOf(etRemarks.getText()).length() == 0) {
//                customAlert(getResources().getString(R.string.Enter_Remarks));
//                return false;
//            }  else {
//                Loggable.d(getResources().getString(R.string.All_Filled));
//                return true;
//            }
////        }
////        return true;
//    }
private boolean checkGeneralComplaintEntries() {
    // Check if the name is entered
    if (String.valueOf(etname.getText()).trim().isEmpty()) {
        customAlert(getResources().getString(R.string.Enter_Customer_name));
        return false;
    }

    // Check if the mobile number is entered
    if (String.valueOf(etmobileNo.getText()).trim().isEmpty()) {
        customAlert(getResources().getString(R.string.Enter_Customer_mobile));
        return false;
    }

    // Check if the remarks are entered
    if (String.valueOf(etRemarks.getText()).trim().isEmpty()) {
        customAlert(getResources().getString(R.string.Enter_Remarks));
        return false;
    }

    // Check if the capture list is empty
    if (capturelists.isEmpty()) {
        customAlert(getResources().getString(R.string.please_attach_atleast_one_image));
        return false;
    }

    // Get the image from the first position
    Bitmap image = capturelists.get(0).getImage2();

    // Check if the image is null or is a default placeholder
    if (image == null || isDefaultImage(image)) {
        customAlert(getResources().getString(R.string.please_attach_image));
        return false;
    }

    // Convert the image to a byte array
    ByteArrayOutputStream stream = new ByteArrayOutputStream();
    image.compress(Bitmap.CompressFormat.JPEG, 100, stream);
    byte[] byteArray = stream.toByteArray();

    // Check if the byte array is empty
    if (byteArray.length == 0) {
        customAlert(getResources().getString(R.string.please_attach_image));
        return false;
    }

    // If all checks passed
    Log.d("ComplaintCheck", "All entries are valid.");
    return true;
}

    // Method to check if the image is a default placeholder
    private boolean isDefaultImage(Bitmap bitmap) {
        // Assuming you have a reference to your default image
        Bitmap defaultImage = BitmapFactory.decodeResource(getResources(), R.drawable.ic_attach_image);
        return bitmap.sameAs(defaultImage);
    }





    private void customAlert(String desc) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(getResources().getString(R.string.alert))
                .setDescription(desc)
                .setPositiveButtonText(getResources().getString(R.string.ok))
                .isCancelable(true)
                .setListener(GeneralFeedbackActivity.this)
                .setTag("Mandatory")
                .show();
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

    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 101);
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

    private void takeCameraImage() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            File photoFile = null;
            try {
                // Save to external storage instead of app-specific storage
                photoFile = createExternalImageFile();
            } catch (IOException ex) {
                Log.e("ProductFeedbackActivity", "Error occurred while creating the File", ex);
            }
            if (photoFile != null) {
                Uri photoURI = Uri.fromFile(photoFile);  // Use Uri.fromFile instead of FileProvider
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
            }
        }
    }

    private File createExternalImageFile() throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES); // Public storage
        File image = File.createTempFile(
                imageFileName,  /* prefix */
                ".jpg",         /* suffix */
                storageDir      /* directory */
        );
        currentPhotoPath = image.getAbsolutePath();
        return image;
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
                Log.e("Image Capture", "Error occurred while creating the File", ex);
            }
            // Continue only if the File was successfully created
            if (photoFile != null) {
                Uri photoURI = FileProvider.getUriForFile(this,
                        BuildConfig.APPLICATION_ID + ".fileprovider",
                        photoFile);
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                takePictureIntent.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
                startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
            }
        } else {
            Toast.makeText(this, getResources().getString(R.string.no_application_available_to_take_pictures), Toast.LENGTH_SHORT).show();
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

    @Override
    public void showImage(int pos) {
        ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
        Bundle bundle = new Bundle();
        CaptureImagefeedbackArrayList list = capturelists.get(pos);
        Bitmap imageBitmap = list.getImage2();
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] byteArray = stream.toByteArray();
        bundle.putByteArray("image", byteArray);
        showImageDialogFragment.setArguments(bundle);
        showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
    }

    @Override
    public void deleteImage(int pos) {
        capturelists.remove(pos);
        generalFeedbackImageAdapter.notifyDataSetChanged();
    }




    private void imageUploadGeneralFeedback() {

        ArrayList<CaptureImagefeedbackArrayList> imageData = FeedbackImageTableAdapter.getAllListByImageNotUploaded();
        if (imageData.size() != 0) {
//            byte[] byteArray;
//            if (imageData.size() == 0) {
//
//                byteArray = new byte[0];
//            } else {
//                String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
//                byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
//            }

            if (!progressBar.isShowing()) {
                progressBar.show();
//                progressBar.dismiss();
            }
            SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
            Calendar toCalendar = Calendar.getInstance();
            String date = dateFormat.format(toCalendar.getTime());
            Loggable.d("FeedbackNature",cfn_ID);

            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST,URLNEW + Constants.InsGeneralFeedbackPHP,
                    new Response.Listener<NetworkResponse>() {


                        @Override
                        public void onResponse(NetworkResponse response) {
                            rQueue.getCache().clear();
                            String resultResponse = new String(response.data);
//                            try {
                            Log.d("response123", resultResponse);

                            if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Alert(resultResponse);
                            } else {
                                if (!isFinishing()) {
                                    progressBar.dismiss();
                                }
                                FeedbackImageTableAdapter.updateUploadStatus("Y",Integer.valueOf(imageData.get(0).getPkey()));
                                imageUploadGeneralFeedback();
//                                FeedbackImageTableAdapter.delete();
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
                    String ucpid= CustomerVisitStatusTableAdapter.getSingleCseId(tran_id);
                    if(ucpid == "")
                    {
                        ucpid = "0";
                    }

                    params.put("CusId", cusID);
                    params.put("UserID", LoginSharedPref.getUsrId());
                    params.put("Name", imageData.get(0).getName());
                    params.put("Number", imageData.get(0).getPhone());
                    params.put("Type", "GR");
                    params.put("FeedbackNature",cfn_ID );
                    params.put("Remarks", imageData.get(0).getRemarks());
                    params.put("cfb_Unq_Number",imageData.get(0).getUnique_id());
                    params.put("rot_ID",LoginSharedPref.getRouteId());
                    params.put("cfb_udp_ID", StartEndDayProcessSharedPref.getUdpId());
                    params.put("cfb_cse_ID", ucpid);
                    params.put("CompanyCode", LoginSharedPref.getRotCompanyCode());


                    Loggable.d("CusId",cusID );
                    Loggable.d("UserID", LoginSharedPref.getUsrId());
                    Loggable.d("Name", String.valueOf(etname.getText()));
                    Loggable.d("Number", String.valueOf(etmobileNo.getText()));
                    Loggable.d("Type", "GR");
                    Loggable.d("FeedbackNature",cfn_ID);
                    Loggable.d("Remarks",String.valueOf(etRemarks.getText()));
                    Loggable.d("uniqueid",imageData.get(0).getUnique_id());
                    Loggable.d("cfb_udp_ID",StartEndDayProcessSharedPref.getUdpId());
                    Loggable.d("cfb_cse_ID",ucpid);
                    return params;
                }



                @Override
                protected Map<String, DataPart> getByteData() {
                    Map<String, DataPart> params = new HashMap<>();
                    byte[] byteArray;
                    String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
                    byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());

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

        }
        else {

            Toast.makeText(this, getResources().getString(R.string.Saved_successfully), Toast.LENGTH_SHORT).show();
//            FeedbackImageTableAdapter.delete();

            finish();
        }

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



    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
//        if (String.valueOf(tag).equals("proceed")){
////            sendRequestDataForApproval();
////            if(capturelists.size()> 0){
//                saveData();
////            }
//
//        }
        if (tag.equals("Mandatory")) {

        } else if (String.valueOf(tag).equals("back")) {
            finish();

        } else if (String.valueOf(tag).equals("submit")) {

            saveData();
        }

    }

    private void saveData() {
        if (capturelists.isEmpty()) {
            return; // No data to process
        }

        int pos = capturelists.size() - 1;
        capturelists.remove(pos);
        int pkey = 0;
        String uniqeid= LoginSharedPref.getRouteId()+cusID+ DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);

//        FeedbackImageTableAdapter.delete();

        for (int i = 0; i < capturelists.size(); i++) {
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            capturelists.get(i).getImage2().compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();
//            if (byteArray.length > 0) {

                CaptureImagefeedbackArrayList model = new CaptureImagefeedbackArrayList();
                model.setImage(byteArray);
                model.setName(etname.getText().toString());
                model.setPhone(etmobileNo.getText().toString());
                model.setRemarks(etRemarks.getText().toString());
                model.setUnique_id(uniqeid);
                model.setTransactionId(tran_id);
                pkey = FeedbackImageTableAdapter.insertNewCollectionHeader(model);

//            }

        }

        if (pkey > 0) {
            imageUploadGeneralFeedback();
        }

    }





    private byte[] base64ToByteArray(String base64Data) {
        return Base64.decode(base64Data, Base64.DEFAULT);

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        switch (requestCode) {
            case REQUEST_IMAGE_CAPTURE: {
                if (resultCode == RESULT_OK) {
                    handleImageCapture();
                } else {
                    setResultCancelled();
                }
                break;
            }
            case REQUEST_IMAGE_PICK: {
                if (resultCode == RESULT_OK && data != null && data.getData() != null) {
                    handleImagePick(data.getData());
                } else {
                    setResultCancelled();
                }
                break;
            }
            case REQUEST_OTHER: {
                if (resultCode == RESULT_OK) {
                    String count = data.getStringExtra("InvCount");
                    // Process other data
                }
                break;
            }
            default:
                setResultCancelled();
                break;
        }
    }

    private void handleImageCapture() {
        File imgFile = new File(currentPhotoPath);
        if (imgFile.exists()) {
            int pos = capturelists.size() - 1;
            capturelists.remove(pos);

            Bitmap myBitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
            myBitmap = getResizedBitmap(myBitmap, 1024);

            ExifInterface ei;
            try {
                ei = new ExifInterface(imgFile.getAbsolutePath());
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }

            int orientation = ei.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_UNDEFINED);
            Bitmap rotatedBitmap = rotateBitmapByExifOrientation(myBitmap, orientation);

            CaptureImagefeedbackArrayList model = new CaptureImagefeedbackArrayList();
            model.setImage2(rotatedBitmap);
            capturelists.add(model);

            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(), R.drawable.ic_attach_image);
            CaptureImagefeedbackArrayList iconModel = new CaptureImagefeedbackArrayList();
            iconModel.setImage2(icon);
            Imageset = true;
            capturelists.add(iconModel);

            generalFeedbackImageAdapter.notifyDataSetChanged();
        } else {
            setResultCancelled();
        }
    }

    private void handleImagePick(Uri imageUri) {
        try {
            int pos = capturelists.size() - 1;
            capturelists.remove(pos);

            Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), imageUri);
            bitmap = getResizedBitmap(bitmap, 1024);

            CaptureImagefeedbackArrayList model = new CaptureImagefeedbackArrayList();
            model.setImage2(bitmap);
            capturelists.add(model);

            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(), R.drawable.ic_attach_image);
            CaptureImagefeedbackArrayList iconModel = new CaptureImagefeedbackArrayList();
            iconModel.setImage2(icon);
            Imageset = true;
            capturelists.add(iconModel);

            generalFeedbackImageAdapter.notifyDataSetChanged();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }



    private Bitmap rotateBitmapByExifOrientation(Bitmap bitmap, int orientation) {
        switch (orientation) {
            case ExifInterface.ORIENTATION_ROTATE_90:
                return rotateImage(bitmap, 90);
            case ExifInterface.ORIENTATION_ROTATE_180:
                return rotateImage(bitmap, 180);
            case ExifInterface.ORIENTATION_ROTATE_270:
                return rotateImage(bitmap, 270);
            case ExifInterface.ORIENTATION_NORMAL:
            default:
                return bitmap;
        }
    }

    public static Bitmap rotateImage(Bitmap source, float angle) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        return Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(), matrix, true);
    }

    private void setResultCancelled() {
        setResult(Activity.RESULT_CANCELED, new Intent());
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
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        if (tag == ListfeedbackNatureTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                // Handle no data scenario
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                // Call spinner update function with empty data or fallback logic
                feedbacknaturespinner();
            } else {
                spinnerCatList.clear();  // Clear the old data
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.ListfeedbackNatureJson, Constants.JSON_ARRAY_RESULT);

                // Parse and populate the spinnerCatList
                for (int i = 0; i < res.length; i++) {
                    SpinnerFeedbackDataModel model = new SpinnerFeedbackDataModel();
                    model.setId(res[i][0]);
                    cfn_ID = res[i][0];  // Optional, seems unused in your posted code
                    model.setName(res[i][2]);  // Assuming res[i][2] is the name you want to display
                    spinnerCatList.add(model);  // Add the model to the list
                }

                // Once data is populated, update the spinner
                feedbacknaturespinner();

                // Dismiss the progress bar
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == ListfeedbackNatureTag) {  // Assuming you're handling feedback nature error here
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            if (errorMessage.contains("NetworkError")) {
                Toast.makeText(GeneralFeedbackActivity.this, getResources().getString(R.string.network_error_please_try_again), Toast.LENGTH_LONG).show();
            } else if (errorMessage.contains("ServerError")) {
                Toast.makeText(GeneralFeedbackActivity.this, getResources().getString(R.string.server_error_please_try_again_later), Toast.LENGTH_LONG).show();
            } else if (errorMessage.contains("TimeoutError")) {
                Toast.makeText(GeneralFeedbackActivity.this, getResources().getString(R.string.request_timed_out_please_try_again), Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(GeneralFeedbackActivity.this, getResources().getString(R.string.an_error_occured) + errorMessage, Toast.LENGTH_LONG).show();
            }
        }
    }


}