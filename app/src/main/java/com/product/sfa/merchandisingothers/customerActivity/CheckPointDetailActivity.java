package com.product.sfa.merchandisingothers.customerActivity;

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
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;
import com.product.sfa.BuildConfig;
import com.product.sfa.R;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.listeners.ImageCapturingCallBackListener;
import com.product.sfa.utils.sqlite.adapter.mechandising.CusActivityDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerActivityImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerActivityTableAdapter;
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

public class CheckPointDetailActivity extends AppCompact implements ImageCapturingCallBackListener, CustomAlertDialog.OnAlertButtonClickListeners {

    public static final String intentFlag = "cusActivity";
    View inventView;
    TextView tvActivityTitle, tvCompleted, tvPending, tvDesc, tvType, tvDueDate, tvTaskName;
    ImageView ivPlanogarm, ivAttchImg;
    RelativeLayout rl_back;
    EditText etRemark;
    Button btnConfirm;
    RecyclerView rvCheckPointActivity;
    String customer_id, fromPage, startDate, endDate, taskName, taskDesc, chkPointCount, taskId, status, tskDetailId, taskDetailName, taskDetailDesc, taskType, taskDueDate;
    TaskDetailImageAdapter taskDetailImageAdapter;
    RecyclerView rv_imageTaken;
    RecyclerView.LayoutManager layoutManager;
    String note, transaction_id, taskCode;
    Bitmap planogramBitmap;
    private Target mTarget;
    boolean isDone = false;


    private ArrayList<CaptureImageAssetTrackingArrayList> chkList = new ArrayList<>();


    String referenceImgUrl = "";

    public static Bitmap rotateImage(Bitmap source, float angle) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        return Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(),
                matrix, true);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CustomerActivityImageTableAdapter.init(this);
        CusActivityDetailTableAdapter.init(this);
        CustomerActivityTableAdapter.init(this);
        setContentView(R.layout.activity_check_point_detail);
        getIntentValues();
        cast();
        getDatas();
        initViewstoValues();
        action();
    }

    @Override
    public void onBackPressed() {
        if (!isDone) {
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
        } else {
            finish();
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            fromPage = getIntent().getStringExtra("fromPage");
            startDate = getIntent().getStringExtra("startDate");
            endDate = getIntent().getStringExtra("endDate");
            taskName = getIntent().getStringExtra("taskName");
            taskDesc = getIntent().getStringExtra("taskDesc");
            chkPointCount = getIntent().getStringExtra("chkPointCount");
            taskId = getIntent().getStringExtra("taskId");
            status = getIntent().getStringExtra("status");
            tskDetailId = getIntent().getStringExtra("tskDetailId");
            taskDetailName = getIntent().getStringExtra("taskDetailName");
            taskDetailDesc = getIntent().getStringExtra("taskDetailDesc");
            taskType = getIntent().getStringExtra("taskType");
            taskDueDate = getIntent().getStringExtra("taskDueDate");
            transaction_id = getIntent().getStringExtra("transaction_id");
            taskCode = getIntent().getStringExtra("taskCode");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
        if(fromPage.equals("ahHome")) {
            isDone = CusActivityDetailTableAdapter.IsDataForAhHome(taskId, tskDetailId);
        }
        else{
            isDone = CusActivityDetailTableAdapter.IsData(taskId, tskDetailId, customer_id);
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        fromPage = savedInstanceState.getString("fromPage");
        startDate = savedInstanceState.getString("startDate");
        endDate = savedInstanceState.getString("endDate");
        taskName = savedInstanceState.getString("taskName");
        taskDesc = savedInstanceState.getString("taskDesc");
        chkPointCount = savedInstanceState.getString("chkPointCount");
        taskId = savedInstanceState.getString("taskId");
        status = savedInstanceState.getString("status");
        tskDetailId = savedInstanceState.getString("tskDetailId");
        taskDetailName = savedInstanceState.getString("taskDetailName");
        taskDetailDesc = savedInstanceState.getString("taskDetailDesc");
        taskType = savedInstanceState.getString("taskType");
        taskDueDate = savedInstanceState.getString("taskDueDate");
        transaction_id = savedInstanceState.getString("transaction_id");
        taskCode = savedInstanceState.getString("taskCode");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("fromPage", fromPage);
        outState.putString("startDate", startDate);
        outState.putString("endDate", endDate);
        outState.putString("taskName", taskName);
        outState.putString("taskDesc", taskDesc);
        outState.putString("status", status);
        outState.putString("chkPointCount", chkPointCount);
        outState.putString("tskDetailId", tskDetailId);
        outState.putString("taskDetailName", taskDetailName);
        outState.putString("taskDetailDesc", taskDetailDesc);
        outState.putString("taskType", taskType);
        outState.putString("taskDueDate", taskDueDate);
        outState.putString("transaction_id", transaction_id);
        outState.putString("taskCode", taskCode);
    }
    private void clearListFromAdapter() {
        if (taskDetailImageAdapter != null) {
            chkList.clear();
            taskDetailImageAdapter.notifyDataSetChanged();
        }
    }

    private void getDatas(){
        if(!isDone){
            loadData();
        }
        else{
            ReloadData();
            }
    }

    private void ReloadData() {
        if(fromPage.equals("ahHome")) {
            referenceImgUrl = CustomerActivityTableAdapter.getCusActivityImage(taskId, tskDetailId);
            note = CusActivityDetailTableAdapter.getNoteForAhHome(taskId, tskDetailId);
            clearListFromAdapter();
            ArrayList<ImageDataModel> list = CustomerActivityImageTableAdapter.getListOfImageForAhHome( tskDetailId);
            for (int i = 0; i < list.size(); i++) {
                CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                if (list.get(i).getImage() != null) {
                    ByteArrayInputStream imageStream = new ByteArrayInputStream(list.get(i).getImage());
                    Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
                    model.setImage(bitmapImage);
                }
                model.setImageUrl(list.get(i).getImgUrl());
                chkList.add(model);
            }
            for (int i = 0; i < chkList.size(); i++) {
                ArrayList<CustomerTaskDataModel> doneList = new ArrayList<>();
                doneList.addAll(CusActivityDetailTableAdapter.getSingleDataForAhHome(taskId, tskDetailId));
                if (doneList.size() > 0) {
                    etRemark.setText(note);
                    etRemark.setFocusable(false);
                    btnConfirm.setVisibility(View.INVISIBLE);
                    tvCompleted.setVisibility(View.VISIBLE);
                    tvPending.setVisibility(View.GONE);
                }

            }
            taskDetailImageAdapter.notifyDataSetChanged();
        }
        else{
            referenceImgUrl = CustomerActivityTableAdapter.getCusActivityImage(taskId, tskDetailId);
            note = CusActivityDetailTableAdapter.getNote(taskId, tskDetailId, customer_id);
            clearListFromAdapter();
            ArrayList<ImageDataModel> list = CustomerActivityImageTableAdapter.getListOfImage(customer_id, tskDetailId);
            for (int i = 0; i < list.size(); i++) {
                CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                if (list.get(i).getImage() != null) {
                    ByteArrayInputStream imageStream = new ByteArrayInputStream(list.get(i).getImage());
                    Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
                    model.setImage(bitmapImage);
                }
                model.setImageUrl(list.get(i).getImgUrl());
                chkList.add(model);
            }
            for (int i = 0; i < chkList.size(); i++) {
                ArrayList<CustomerTaskDataModel> doneList = new ArrayList<>();
                doneList.addAll(CusActivityDetailTableAdapter.getSingleData(taskId, tskDetailId, customer_id));
                if (doneList.size() > 0) {
                    etRemark.setText(note);
                    etRemark.setFocusable(false);
                    btnConfirm.setVisibility(View.INVISIBLE);
                    tvCompleted.setVisibility(View.VISIBLE);
                    tvPending.setVisibility(View.GONE);
                }

            }
            taskDetailImageAdapter.notifyDataSetChanged();
        }

    }

    private void loadData() {
        referenceImgUrl = CustomerActivityTableAdapter.getCusActivityImage(taskId,tskDetailId);

        Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                R.drawable.ic_attach_image);
        CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
        model.setImage(icon);
        chkList.add(model);
        tvCompleted.setVisibility(View.GONE);
        tvPending.setVisibility(View.VISIBLE);
        taskDetailImageAdapter.notifyDataSetChanged();
    }



    private void initViewstoValues() {

        if(fromPage.equals("ah") ) {
            tvActivityTitle.setText(getResources().getText(R.string.AH_Checkpoint));
            tvDesc.setText(taskDetailDesc);
            tvTaskName.setText(taskDetailName);
            tvType.setText(taskType);
            tvDueDate.setText(taskDueDate);

            mTarget = new Target() {
                @Override
                public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
                    planogramBitmap = bitmap;
                    ivPlanogarm.setImageBitmap(bitmap);
                }

                @Override
                public void onBitmapFailed(Exception e, Drawable errorDrawable) {

                }

                @Override
                public void onPrepareLoad(Drawable placeHolderDrawable) {

                }
            };
            Picasso.get().load(referenceImgUrl).into(mTarget);
        }
        else if (fromPage.equals("ahHome")) {
            tvActivityTitle.setText(getResources().getText(R.string.AH_Checkpoint));
            tvDesc.setText(taskDetailDesc);
            tvTaskName.setText(taskDetailName);
            tvType.setText(taskType);
            tvDueDate.setText(taskDueDate);
            btnConfirm.setVisibility(View.GONE);



            mTarget = new Target() {
                @Override
                public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
                    planogramBitmap = bitmap;
                    ivPlanogarm.setImageBitmap(bitmap);
                }

                @Override
                public void onBitmapFailed(Exception e, Drawable errorDrawable) {

                }

                @Override
                public void onPrepareLoad(Drawable placeHolderDrawable) {

                }
            };
        } else {
            tvActivityTitle.setText(getResources().getText(R.string.Checkpoint));
            tvDesc.setText(taskDetailDesc);
            tvTaskName.setText(taskDetailName);
            tvType.setText(taskType);
            tvDueDate.setText(taskDueDate);

            mTarget = new Target() {
                @Override
                public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
                    planogramBitmap = bitmap;
                    ivPlanogarm.setImageBitmap(bitmap);
                }

                @Override
                public void onBitmapFailed(Exception e, Drawable errorDrawable) {

                }

                @Override
                public void onPrepareLoad(Drawable placeHolderDrawable) {

                }
            };
            Picasso.get().load(referenceImgUrl).into(mTarget);
        }


    }



    private void cast() {
        inventView = findViewById(R.id.rl_customer_activity_adapter);
        tvActivityTitle = inventView.findViewById(R.id.tv_activity_title);
        rl_back = inventView.findViewById(R.id.rl_back);
        tvCompleted = findViewById(R.id.tv_completed_customer_activity);
        tvPending = findViewById(R.id.tv_Pending_customer_activity);
        tvDesc = findViewById(R.id.tv_Desc_customer_activity);
        tvType = findViewById(R.id.tv_type_customer_activity);
        tvDueDate = findViewById(R.id.tv_due_date_customer_activity);
        ivPlanogarm = findViewById(R.id.iv_image_planogram);
        ivAttchImg = findViewById(R.id.iv_img_capture);
        etRemark = findViewById(R.id.et_notes_capture);
        btnConfirm = findViewById(R.id.btn_confirm_Customer_Activity);
        tvTaskName = findViewById(R.id.tv_make_space_customer_activity);
        rv_imageTaken = findViewById(R.id.rv_image_customer_activity);
        tvPending = findViewById(R.id.tv_Pending_customer_activity);
        layoutManager = new GridLayoutManager(this, 4);
        rv_imageTaken.setLayoutManager(layoutManager);
        rv_imageTaken.setAdapter(taskDetailImageAdapter);
        chkList = new ArrayList<>();
        taskDetailImageAdapter = new TaskDetailImageAdapter(chkList, this, isDone);
        rv_imageTaken.setAdapter(taskDetailImageAdapter);
    }

    public void action() {

        rl_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isDone) {
                    new CustomAlertDialog.Builder()
                            .with(CheckPointDetailActivity.this)
                            .setTitle("")
                            .setDescription(getString(R.string.Do_you_want_to_exit))
                            .setPositiveButtonText(getString(R.string.yes))
                            .setNegativeButtonText(getString(R.string.no))
                            .isCancelable(true)
                            .setListener(CheckPointDetailActivity.this)
                            .setTag("back")
                            .show();
                } else {
                    finish();
                }
            }
        });
        btnConfirm.setOnClickListener(view -> {
            if(chkList.size() < 2){
                Toast.makeText(this, getResources().getString(R.string.Please_add_attach_image), Toast.LENGTH_SHORT).show();
            }else {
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
            }

        });
        etRemark.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                if (!etRemark.getText().toString().equals(note)) {
                    btnConfirm.setVisibility(View.VISIBLE);
                }
            }
        });

        ivPlanogarm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(planogramBitmap != null) {
                    ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
                    Bundle bundle = new Bundle();
                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
                    planogramBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                    byte[] byteArray = stream.toByteArray();
                    bundle.putByteArray("image", byteArray);
                    showImageDialogFragment.setArguments(bundle);
                    showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
                }
            }
        });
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
                        int pos = chkList.size() - 1;
                        chkList.remove(pos);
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
                        chkList.add(model);
                        if (!isDone) {
                            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                                    R.drawable.ic_attach_image);
                            CaptureImageAssetTrackingArrayList model1 = new CaptureImageAssetTrackingArrayList();
                            model1.setImage(icon);
                            chkList.add(model1);
                            btnConfirm.setVisibility(View.VISIBLE);
                        }
                        taskDetailImageAdapter.notifyDataSetChanged();
                    }

                } else {
                    setResultCancelled();
                }
                break;
            case 102:
                if (resultCode == RESULT_OK) {
                    Uri imageUri = data.getData();
                    try {
                        int pos = chkList.size() - 1;
                        chkList.remove(pos);
                        Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(),
                                imageUri);
                        bitmap = getResizedBitmap(bitmap, 1024);
//                        bitmap = rotateImage(bitmap, 90);
                        //        captureImageMerchandisingArrayListList.remove(captureImageMerchandisingArrayListList.size() - 1);
                        CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                        model.setImage(bitmap);
                        chkList.add(model);
                        if (!isDone) {
                            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                                    R.drawable.ic_attach_image);
                            CaptureImageAssetTrackingArrayList model1 = new CaptureImageAssetTrackingArrayList();
                            model1.setImage(icon);
                            chkList.add(model1);
                            btnConfirm.setVisibility(View.VISIBLE);
                        }
                        taskDetailImageAdapter.notifyDataSetChanged();
//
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
        ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
        Bundle bundle = new Bundle();
        CaptureImageAssetTrackingArrayList list = chkList.get(pos);
        Bitmap imageBitmap = list.getImage();
        if(imageBitmap != null) {
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();
            bundle.putByteArray("image", byteArray);
            showImageDialogFragment.setArguments(bundle);
            showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
        }else {
            Toast.makeText(CheckPointDetailActivity.this, getResources().getString(R.string.Image_not_found), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void deleteImage(int pos) {
        chkList.remove(pos);
        btnConfirm.setVisibility(View.VISIBLE);
        taskDetailImageAdapter.notifyDataSetChanged();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("save")) {
            saveData();
        } else if (String.valueOf(tag).equals("back")) {
            finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public void saveData() {
        int pos = chkList.size() - 1;
        chkList.remove(pos);
        for (int i = 0; i < chkList.size(); i++) {
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            chkList.get(i).getImage().compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();
            ImageDataModel model = new ImageDataModel();
//            model.setTransactionId(transaction_id);
            model.setImage(byteArray);
//            model.setFlag(intentFlag);
            model.setCusId(customer_id);
            model.setTskDetailId(tskDetailId);
            CustomerActivityImageTableAdapter.insertAllCaptureImage(model);

        }
//        CustomerTaskDataModel model = new CustomerTaskDataModel();
//        model.setTransactionId(transaction_id);
//        model.setCusId(customer_id);
//        model.setStatus("C");
//        model.setTaskId(taskId);
//        model.setTaskCode(taskCode);
//        model.setTaskName(taskName);
//        model.setTaskDesc(taskDesc);
//        model.setStartDate(startDate);
//        model.setEndDate(endDate);
//        model.setCheckpointCount(chkPointCount);
//        int pkey = CusActivityHeaderTableAdapter.insertAllCustomerActivityHeaderData(model);
//        if (pkey > 0) {
        CustomerTaskDataModel list = new CustomerTaskDataModel();
        list.setRemark(etRemark.getText().toString().trim());
        list.setTaskId(taskId);
        list.setTaskDetailId(tskDetailId);
        list.setCusId(customer_id);
        list.setTransactionId(transaction_id);
        CusActivityDetailTableAdapter.insertAllCustomerActivityDetailData(list);
        Toast.makeText(this, getResources().getString(R.string.Images_Saved_Successfully), Toast.LENGTH_SHORT).show();
        finish();
//        }
    }
}