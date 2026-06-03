package com.product.sfa.Asset.DeliverNewAsset;

import android.Manifest;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.content.FileProvider;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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
import com.product.sfa.R;
import com.product.sfa.fieldservice.assettracking.assettrackingdetail.AssetTrackingDetailActivity;
import com.product.sfa.fieldservice.assettracking.assettrackingdetail.AssetTrackingNewAssetImageAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.adapter.AssetLoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AssetTrackingDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.DeliverNewAssetTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.TransactionIDTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.TransactionIdDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.VolleyMultipartRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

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

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsAsstAddPHP;
import static com.product.sfa.utils.volley.Constants.UpdateDeliveryCompleteStatusPhp;


public class DeliverNewAssetUpdateFragment extends DialogFragment implements CustomerRequestImageListener , CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    Context mContext;
    View view;
    ImageView ivCancel;
    TextView tvAssetCodeLabel, tvAssetName, tvReferenceValue, tvRequestedOnValue;
    RecyclerView rvImageTaken;
    EditText etRemarks;
    Button btnCancel, btnDeliver;
    ImageView ivCloseLoadOutFragment;
    byte[] img;
    String ItemId;
    RecyclerView.LayoutManager layoutManager;
    private DeliverNewAssetImageAdapter deliverNewAssetImageAdapter;
    String currentPhotoPath = "",assetcode,assetname,ref_name,req_date,dispatchno,cusid,ast_id,adhID,transid,aah_SerialNumber;
    private static final int REQUEST_IMAGE_CAPTURE = 101;
    private static final int REQUEST_GALLERY_IMAGE = 102;
    ArrayList<DelivernewAssetArraylist> imgdata=new ArrayList<>();
    private RequestQueue rQueue;
    Boolean alertFlag = false;
    ProgressBar progressBar;

    private DeliverNewAssetUpdateFragment.OnAssetLoadInActionListener mListener;
    public void setOnAssetLoadInActionListener(DeliverNewAssetUpdateFragment.OnAssetLoadInActionListener listener) {
        this.mListener = listener;
    }



    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        RouteItemsTableAdapter.init(mContext);
        DeliverNewAssetTableAdapter.init(mContext);
        Bundle bundle = getArguments();
        if (bundle != null) {
            assetcode = bundle.getString("asset_code");
            assetname = bundle.getString("asst_name");
            ref_name=bundle.getString("refere_name");
            req_date=bundle.getString("req_date");
            dispatchno=bundle.getString("dispatchno");
            cusid=bundle.getString("cusid");
            transid=bundle.getString("transid");
            ast_id=bundle.getString("ast_id");
            adhID=bundle.getString("adhID");
            aah_SerialNumber=bundle.getString("aah_SerialNumber");

        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putByteArray("img", img);
        outState.putString("itemId", ItemId);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {


        view = inflater.inflate(R.layout.fragment_deliver_new, container, false);

//        getIntentData();
        cast(view);
        initData();
        action();
        loaddata();


//        Bitmap decodedBitmap = BitmapFactory.decodeByteArray(img, 0, img.length);
        return view;
    }

    private void loaddata() {

//            if(page.equals("AddNew")) {
        Bitmap icon = BitmapFactory.decodeResource(mContext.getApplicationContext().getResources(),
                R.drawable.ic_attach_image);
        DelivernewAssetArraylist model = new DelivernewAssetArraylist();
        model.setImage(icon);
        imgdata.add(model);
//            }else {
//                ArrayList<CaptureImageAssetTrackingArrayList> imgData = AssetTrackingDetailsTableAdapter.getImgData(assetUniqueId);
//                if (imgData != null && imgData.size() > 0) {
//                    rlImage.setVisibility(View.VISIBLE);
//                    for (int i = 0; i < imgData.size(); i++) {
//                        ByteArrayInputStream imageStream = new ByteArrayInputStream(imgData.get(i).getImages());
//                        Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
//                        CaptureImageAssetTrackingArrayList model12 = new CaptureImageAssetTrackingArrayList();
//                        model12.setImage(bitmapImage);
//                        itemList.add(model12);
//                    }
//                }else {
//                    rlImage.setVisibility(View.GONE);
//                }
//            }
        deliverNewAssetImageAdapter.notifyDataSetChanged();

    }


    private void initData() {
        tvAssetCodeLabel.setText(aah_SerialNumber+"  |  "+assetcode);
        tvAssetName.setText(assetname);
        tvReferenceValue.setText(ref_name);
        tvRequestedOnValue.setText(req_date);
    }


    private void action() {
//        ivImageReciept.setOnClickListener(v -> {
//            // showPictureDialog(isImageSet)
//            AskPermission();
//        });
        btnCancel.setOnClickListener(v -> {
            dismiss();
        });
        ivCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
        btnDeliver.setOnClickListener(view -> {
            if (checkIdDataFilled()) {
                new CustomAlertDialog.Builder()
                        .with(mContext)
                        .setTitle("")
                        .setDescription(getString(R.string.Do_you_want_to_save))
                        .setPositiveButtonText(getString(R.string.yes))
                        .setNegativeButtonText(getString(R.string.no))
                        .isCancelable(true)
                        .setTag("save")
                        .setListener(this)
                        .show();
            }


        });

    }
    private void customAlert(String desc) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(getString(R.string.alert))
                .setDescription(desc)
                .setPositiveButtonText(getString(R.string.ok))
                .isCancelable(true)
                .setListener(DeliverNewAssetUpdateFragment.this)
                .setTag("Mandatory")
                .show();
    }
    private boolean checkIdDataFilled() {
        if (etRemarks.getText().toString().equals("")) {
            customAlert(getResources().getString(R.string.Enter_Remarks));
            return false;
        }
        if (imgdata == null || imgdata.size() == 0) {
            customAlert("Please attach at least one image.");
            return false;
        }
        return true;
    }

    private void cast(View view) {

        ivCancel = view.findViewById(R.id.iv_close_load_out_fragment);
        tvAssetCodeLabel = view.findViewById(R.id.tv_asset_code_label);
        tvAssetName = view.findViewById(R.id.tv_asset_name);
        tvReferenceValue = view.findViewById(R.id.tv_reference_value);
        tvRequestedOnValue = view.findViewById(R.id.tv_requested_on_value);
        rvImageTaken = view.findViewById(R.id.rv_imageTaken);
        etRemarks = view.findViewById(R.id.et_remarks);
        btnCancel = view.findViewById(R.id.btn_cancel_delivery_detail_fragment);
        btnDeliver = view.findViewById(R.id.btn_deliver_delivery_detail_fragment);
        layoutManager = new GridLayoutManager(mContext, 3);
        rvImageTaken.setLayoutManager(layoutManager);
        deliverNewAssetImageAdapter = new DeliverNewAssetImageAdapter(imgdata, this, mContext);
        rvImageTaken.setAdapter(deliverNewAssetImageAdapter);
        progressBar= new ProgressBar(mContext);

    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;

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
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);
    }


    @Override
    public void captureImage() {
        AskPermission();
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
//                Uri photoURI = FileProvider.getUriForFile(this,
//                        BuildConfig.APPLICATION_ID + "com.product.sfa.fileprovider",
//                        photoFile);
                Uri photoURI = FileProvider.getUriForFile(mContext,
                        "com.product.sfa.fileprovider",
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
        File storageDir = mContext.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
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
        Uri uri = Uri.fromParts("package",mContext.getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 101);
    }

    @Override
    public void showImage(int pos) {
        ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
        Bundle bundle = new Bundle();
        DelivernewAssetArraylist list = imgdata.get(pos);
        Bitmap imageBitmap = list.getImage();
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] byteArray = stream.toByteArray();
        bundle.putByteArray("image", byteArray);
        showImageDialogFragment.setArguments(bundle);
        showImageDialogFragment.show(requireActivity().getSupportFragmentManager(), "showImage");

    }

    @Override
    public void deleteImage(int pos) {
        imgdata.remove(pos);
        deliverNewAssetImageAdapter.notifyDataSetChanged();
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == getActivity().RESULT_OK) {
            Bitmap bitmap = null;

            if (requestCode == REQUEST_IMAGE_CAPTURE) {
                File imgFile = new File(currentPhotoPath);
                if (imgFile.exists()) {
                    bitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());

                    try {
                        ExifInterface ei = new ExifInterface(imgFile.getAbsolutePath());
                        int orientation = ei.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL);
                        switch (orientation) {
                            case ExifInterface.ORIENTATION_ROTATE_90:
                                bitmap = rotateImage(bitmap, 90);
                                break;
                            case ExifInterface.ORIENTATION_ROTATE_180:
                                bitmap = rotateImage(bitmap, 180);
                                break;
                            case ExifInterface.ORIENTATION_ROTATE_270:
                                bitmap = rotateImage(bitmap, 270);
                                break;
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } else if (requestCode == REQUEST_GALLERY_IMAGE && data != null) {
                Uri selectedImageUri = data.getData();
                try {
                    bitmap = MediaStore.Images.Media.getBitmap(mContext.getContentResolver(), selectedImageUri);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            if (bitmap != null) {
                bitmap = getResizedBitmap(bitmap, 1024);

                // ✅ Remove the last item (placeholder) based on position
                if (!imgdata.isEmpty()) {
                    imgdata.remove(imgdata.size() - 1);  // remove last item ("+" image)
                }

                // Add actual captured/selected image
                DelivernewAssetArraylist newImg = new DelivernewAssetArraylist();
                newImg.setImage(bitmap);
                imgdata.add(newImg);

                // Add the "+" placeholder back at the end
                DelivernewAssetArraylist placeholder = new DelivernewAssetArraylist();
                placeholder.setImage(BitmapFactory.decodeResource(mContext.getResources(), R.drawable.ic_attach_image));
                imgdata.add(placeholder);

                deliverNewAssetImageAdapter.notifyDataSetChanged();
            }
        }
    }


    private Bitmap getResizedBitmap(Bitmap image, int maxSize) {
        int width = image.getWidth();
        int height = image.getHeight();
        float ratio = (float) width / height;

        if (ratio > 1) {
            width = maxSize;
            height = (int) (width / ratio);
        } else {
            height = maxSize;
            width = (int) (height * ratio);
        }
        return Bitmap.createScaledBitmap(image, width, height, true);
    }
    private Bitmap rotateImage(Bitmap source, float angle) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        return Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(), matrix, true);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("save")) {
            saveData();

        }
    }

    private void saveData() {
        int pos = imgdata.size() - 1;
        imgdata.remove(pos);
        DelivernewAssetArraylist model = new DelivernewAssetArraylist();
        ImageDataModel model1 = new ImageDataModel();
        String uniqeid= LoginSharedPref.getRouteId()+cusid+ DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);

        for (int i = 0; i < imgdata.size(); i++) {
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            imgdata.get(i).getImage().compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();
            model.setImages(byteArray);
            model.setImage( imgdata.get(i).getImage());
            model.setRemarks(etRemarks.getText().toString());
            model.setTransac_id(transid);
            model.setAdh_DispatchNo(dispatchno);
            model.setAst_Code(ast_id);
            model.setAst_unique_id(uniqeid);

            DeliverNewAssetTableAdapter.insertAllCustomerRequest(model);
            // ImageTableAdapter.insertAllCaptureImage(model1);
            //finish();

        }
        imageUploadDocumentlatestAssetdetailsinsert();

//        Toast.makeText(requireContext(), "Asset details inserted", Toast.LENGTH_SHORT).show();
//        requireActivity().getSupportFragmentManager().beginTransaction().remove(this).commit();
    }

    private void imageUploadDocumentlatestAssetdetailsinsert() {
        ArrayList<DelivernewAssetArraylist> imageData = DeliverNewAssetTableAdapter.getAllListByImageNotUploadedNew();
        if (imageData.size() != 0) {
            if ( !progressBar.isShowing()) {
                progressBar.show();
            }
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transid);
            byte[] byteArray;
            if (imageData.get(0).getImages() != null && imageData.get(0).getImages().length > 0) {
                String imgBase64 = Base64.encodeToString(imageData.get(0).getImages(), Base64.DEFAULT);
                byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
            }else {
                byteArray = new byte[0];

            }
            SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
            Calendar toCalendar = Calendar.getInstance();
            String date = dateFormat.format(toCalendar.getTime());

            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + UpdateDeliveryCompleteStatusPhp,
                    new Response.Listener<NetworkResponse>() {
                        @Override
                        public void onResponse(NetworkResponse response) {
                            rQueue.getCache().clear();
                            String resultResponse = new String(response.data);
                            Log.d("response", resultResponse);

                            if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                if ( progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Alert(resultResponse);
                            } else {


                                if ( progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                if (resultResponse.contains("Success")) {
                                    //AssetTrackingDetailsTableAdapter.updateUploadStatusRemove("Y", Integer.valueOf(imageData.get(0).getId()));
                                    DeliverNewAssetTableAdapter.updateUploadImgStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                    AssetLoadHeaderTableAdapter.updateDeliveryStatusandReason(dispatchno);
                                    imageUploadDocumentlatestAssetdetailsinsert();
                                }
                                else{
                                    Toast.makeText(requireContext(), "upload failed", Toast.LENGTH_SHORT).show();
                                }
                            }

                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            if ( progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(error.getLocalizedMessage());
                        }
                    }) {

                @Override
                protected Map<String, String> getParams() throws AuthFailureError {
                    Map<String, String> params = new HashMap<>();
                    params.put("rotID",LoginSharedPref.getRouteId());
                    params.put("cusID", cusid);
                    params.put("companyCode",LoginSharedPref.getRotCompanyCode());
                    params.put("DispatchNo",imageData.get(0).getAdh_DispatchNo());
                    params.put("AssetID",imageData.get(0).getAst_Code());
                    params.put("UserID",LoginSharedPref.getUsrId());
                    params.put("Remarks", imageData.get(0).getRemarks());
                    params.put("adhID", adhID);
                    params.put("cseID", cseID);

                    Loggable.d("rotID", LoginSharedPref.getRouteId());
                    Loggable.d("cusID", cusid);
                    Loggable.d("companyCode", LoginSharedPref.getRotCompanyCode());
                    Loggable.d("DispatchNo", imageData.get(0).getAdh_DispatchNo());
                    Loggable.d("AssetID",imageData.get(0).getAst_Code());
                    Loggable.d("UserID",LoginSharedPref.getUsrId());
                    Loggable.d("Remarks",imageData.get(0).getRemarks());
                    Loggable.d("adhID",adhID);
                    Loggable.d("cseID", cseID);


                    return params;
                }

                @Override
                protected Map<String, DataPart> getByteData() {
                    Map<String, DataPart> params = new HashMap<>();
//                    String imgBase64 = Base64.encodeToString(imageData.get(0).getImage(), Base64.DEFAULT);
//                    byte[] byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
                    //Log.d("bytearray1", String.valueOf(byteArray));
                    params.put("img", new DataPart("imgCapture"+date+".jpg", byteArray));//imageData.get(0).getImage()
                    return params;
                }
            };

            volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                    0,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            rQueue = Volley.newRequestQueue(mContext);
            rQueue.add(volleyMultipartRequest);



        } else {
            TransactionIdDataModel model  = new TransactionIdDataModel();
            model.setTransactionId(transid);
            model.setType("ADR");
            TransactionIDTableAdapter.insertTransaction(model);
            if (mListener != null) {
                mListener.onAssetLoadInActionCompleted();
            }

            Toast.makeText(mContext, mContext.getResources().getString(R.string.asset_details_inserted), Toast.LENGTH_SHORT).show();

            if (isAdded() && getActivity() != null) {
                // 🔁 Notify parent (activity or fragment) to refresh data
                Bundle result = new Bundle();
                result.putBoolean("refresh", true);
                getParentFragmentManager().setFragmentResult("refresh_key", result);

                getActivity()
                        .getSupportFragmentManager()
                        .beginTransaction()
                        .remove(this)
                        .commitAllowingStateLoss(); // or dismiss() if you're using a DialogFragment
            }

        }
    }
    public byte[] base64ToByteArray(String base64Data) {
        return Base64.decode(base64Data, Base64.DEFAULT);
    }


    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
    private void Alert(String response) {
        if (alertFlag) {
            AlertDialog.Builder builder = new AlertDialog.Builder(mContext);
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

    public interface OnAssetLoadInActionListener {
        void onAssetLoadInActionCompleted();
    }
}