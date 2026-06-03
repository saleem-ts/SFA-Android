package com.product.sfa.merchandising.schedulereturnrequest;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;

import androidx.core.content.FileProvider;
import androidx.fragment.app.DialogFragment;

import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.BuildConfig;
import com.product.sfa.R;

import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static android.app.Activity.RESULT_OK;

public class ReturnRequestImageFragment extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners{

    static Context mContext;
    View view;

    Button btDone;
    ImageView ivImageReciept, iv_close_load_out_fragment;
    TextView tvItemCode,tvItemName;
    ReturnRequestImageListener listener1;


    Bitmap chequeImageBitmap;
    private Boolean isImageSet;
    byte[] byteArray,itemImg;
    String ItemCode,ItemName,pos;

    Spinner spReason;
    SpinnerAdapter spReasonAdapter;
    ArrayList<SpinnerDataModel> spReasonList = new ArrayList<>();
    String img,Reason;


    public ReturnRequestImageFragment() {
        // Required empty public constructor
    }
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        listener1 = (ReturnRequestImageListener) context;
        this.mContext = context;
//        listener1 = (ReturnRequestImageListener) context;
    }
    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_return_request_image, container, false);
        try {
            ReasonTableAdapter.init(mContext);
            Bundle bundle = getArguments();
            if (bundle != null) {
                ItemCode = bundle.getString("itemcode");
                ItemName = bundle.getString("itemname");
                Reason = bundle.getString("Reason");
                pos = bundle.getString("pos");
                itemImg = getArguments().getByteArray("itemImg");
            }
            cast(view);
            setSpinnerReason();
            action();
            isImageSet = false;
            tvItemCode.setText(ItemCode);
            tvItemName.setText(ItemName);
            if (itemImg != null) {
                Bitmap bitmap = BitmapFactory.decodeByteArray(itemImg, 0, itemImg.length);
                ivImageReciept.setImageBitmap(bitmap);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
        return view;
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, String supp) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supp)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    private void action() {
        try {
            btDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (isImageSet) {
                        Bitmap imageBitmap = chequeImageBitmap;
                        ByteArrayOutputStream stream = new ByteArrayOutputStream();
                        imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                        byteArray = stream.toByteArray();
                    } else {
                        byteArray = null;
                    }
                    if (byteArray == null) {
                        if (itemImg != null) {
                            byteArray = itemImg;
                        }
                    }

                    listener1.confirms(byteArray, spReasonList.get(spReason.getSelectedItemPosition()).getId(), pos);
                    dismiss();
                }
            });
            iv_close_load_out_fragment.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    dismiss();
                }
            });
            ivImageReciept.setOnClickListener(v -> {
                // showPictureDialog(isImageSet)
                AskPermission();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }

    }
//    public interface ReturnRequestImageListener {
//
//        void confirms(String img,String reasonId);
//    }

    private void cast(View view) {
        try {
            spReason = view.findViewById(R.id.sp_categories);
            btDone = view.findViewById(R.id.btn_confirm_delivery_detail_fragment);
            ivImageReciept = view.findViewById(R.id.iv_add_receipt_ar_collection);
            tvItemCode = view.findViewById(R.id.tv_itmCode_delivery_detail_fragment);
            tvItemName = view.findViewById(R.id.tv_item_name_delivery_detail_fragment);
            iv_close_load_out_fragment = view.findViewById(R.id.iv_close_load_out_fragment);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    private void setSpinnerReason() {
        try {
            int pos = 0;
            spReasonList.clear();
            spReasonList = new ArrayList<>();
            ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("SRR");
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.select_reason));
            spReasonList.add(dataModel);
            for (int i = 0; i < location.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(location.get(i).getId());
                if (Reason.equals(location.get(i).getId())) {
                    pos = i + 1;
                }
                data.setName(location.get(i).getReason());
                spReasonList.add(data);
            }

            spReasonAdapter = new com.product.sfa.utils.spinner.SpinnerAdapter(ReturnRequestImageFragment.mContext, spReasonList);
            spReason.setAdapter(spReasonAdapter);
            spReason.setSelection(pos);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }

    }
    private void AskPermission() {
        Dexter.withContext(mContext)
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
        AlertDialog.Builder builder = new AlertDialog.Builder(mContext);
        builder.setTitle(getResources().getString(R.string.Choose));
        String[] options = {getResources().getString(R.string.Camera)};//,getResources().getString(R.string.Gallery)};
     //   String[] options = {getResources().getString(R.string.Camera),getResources().getString(R.string.Gallery)};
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
        Dexter.withContext(mContext)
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
    private void dispatchTakePictureIntent() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        // Ensure that there's a camera activity to handle the intent
        if (takePictureIntent.resolveActivity(mContext.getPackageManager()) != null) {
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
                Uri photoURI = FileProvider.getUriForFile(mContext,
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
        File storageDir = getActivity().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(
                imageFileName,  /* prefix */
                ".jpg",         /* suffix */
                storageDir      /* directory */
        );

        // Save a file: path for use with ACTION_VIEW intents
        currentPhotoPath = image.getAbsolutePath();
        return image;
    }
    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", mContext.getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 101);
    }
    private void chooseImageFromGallery() {
        Dexter.withContext(mContext)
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
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            switch (requestCode) {
                case 101:
                    if (resultCode == RESULT_OK) {
                        File imgFile = new File(currentPhotoPath);
                        if (imgFile.exists()) {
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

                            // Convert Bitmap to byte array
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            rotatedBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                            byteArray = byteArrayOutputStream.toByteArray();

                            // Convert byte array to Base64 string
                            String encodedImage = Base64.encodeToString(byteArray, Base64.DEFAULT);

                            // Now 'encodedImage' contains the Base64 representation of the image
                            ivImageReciept.setImageBitmap(rotatedBitmap);
                            img = encodedImage; // Assign the Base64 string to 'img'
                            ivImageReciept.setVisibility(View.VISIBLE);
                            chequeImageBitmap = rotatedBitmap;
                            isImageSet = true;
                        }
                        Toast.makeText(mContext, getResources().getString(R.string.Image_Added), Toast.LENGTH_SHORT).show();
                    } else {
                        setResultCancelled();
                    }
                    break;

                case 102:
                    if (resultCode == RESULT_OK) {
                        if (data != null) {
                            Uri contentURI = data.getData();
                            try {
                                Bitmap bitmap = MediaStore.Images.Media.getBitmap(mContext.getContentResolver(), contentURI);
                                bitmap = getResizedBitmap(bitmap, 1024);

                                // Convert Bitmap to byte array
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                                byteArray = byteArrayOutputStream.toByteArray();

                                // Convert byte array to Base64 string
                                String encodedImage = Base64.encodeToString(byteArray, Base64.DEFAULT);

                                // Now 'encodedImage' contains the Base64 representation of the image
                                Toast.makeText(mContext, getResources().getString(R.string.Image_Added), Toast.LENGTH_SHORT).show();
                                ivImageReciept.setImageBitmap(bitmap);
                                img = encodedImage; // Assign the Base64 string to 'img'
                                ivImageReciept.setVisibility(View.VISIBLE);
                                chequeImageBitmap = bitmap;
                                isImageSet = true;

                            } catch (IOException e) {
                                e.printStackTrace();
                                Toast.makeText(mContext, getResources().getString(R.string.Failed_ar), Toast.LENGTH_SHORT).show();
                            }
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
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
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
    public static Bitmap rotateImage(Bitmap source, float angle) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        return Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(),
                matrix, true);
    }
    private void setResultCancelled() {
        Intent intent = new Intent();
        getActivity().setResult(Activity.RESULT_CANCELED, intent);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}