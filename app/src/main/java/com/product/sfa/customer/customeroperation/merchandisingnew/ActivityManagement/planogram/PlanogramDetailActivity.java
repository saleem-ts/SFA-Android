package com.product.sfa.customer.customeroperation.merchandisingnew.ActivityManagement.planogram;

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
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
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
import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.BuildConfig;
import com.product.sfa.R;

import com.product.sfa.actionhistory.planogram.PlanogramImageDisplayAdapter;
import com.product.sfa.login.LoginSharedPref;

import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.PlanogramImageTableAdapter;

import com.product.sfa.utils.sqlite.adapter.mechandising.TransactionIDTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.TransactionIdDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.VolleyMultipartRequest;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.DelPlanogramImageKeys;
import static com.product.sfa.utils.volley.Constants.DelPlanogramImageTag;
import static com.product.sfa.utils.volley.Constants.GetPlanogramDetailsKeys;
import static com.product.sfa.utils.volley.Constants.GetPlanogramDetailsTag;
import static com.product.sfa.utils.volley.Constants.PostPlanogramImagePHP;


public class PlanogramDetailActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,CustomerRequestImageListener,CustomVolleyRequest.OnCustomVolleyRequestCallBack {
    private TextView tvActivityTitle;
    RelativeLayout rlBack;
    LanguageManager languageManager;
    ProgressBar progressBar;
    Animation fadeInAnimation;
    String  PlgCode,PlgName,Status,PlgId,PlgImg,transaction_id,customer_id,PltImg,Remarks;
    TextView tvPlgCode,tvPlgName;
    EditText etRemarks;
    Button btSubmit;
    ImageView ivPlg,iv_img_capture,iv_current_img,iv_delete;
    String currentPhotoPath = "";
    private Target mTarget;
    Bitmap imageBitmap, planogramBitmap;
    private RequestQueue rQueue;
    Boolean alertFlag = false;
    String isImageTaken = "N";
    String position;

    RecyclerView rv_imageTaken;
    RecyclerView.LayoutManager layoutManager;

    private ArrayList<PlanogramImageArrayList> itemList = new ArrayList<>();
    private PlanogramImageAdapter captureImageAdapter;

    private LogFile logFile;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_planogram_detail);
            PlanogramImageTableAdapter.init(this);
            TransactionIDTableAdapter.init(this);
//        TempPlanogramImageTableAdapter.init(this);
//        TempPlanogramImageTableAdapter.deleteDetail();
            CustomerVisitStatusTableAdapter.init(this);
            getIntentValues();
            cast();
            action();
            initView();
            initRecyclerView();
//        try {
//            loadData();
            loadDataWithGlide(this);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void initRecyclerView() {
        try {
            rv_imageTaken = findViewById(R.id.rv_imgs);
            layoutManager = new GridLayoutManager(this, 4);

            rv_imageTaken.setLayoutManager(layoutManager);
            rv_imageTaken.setAdapter(captureImageAdapter);

            captureImageAdapter = new PlanogramImageAdapter(itemList, this, PltImg, "");
            rv_imageTaken.setAdapter(captureImageAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();

    }
    private void clearListFromAdapter() {
        if (captureImageAdapter != null) {
            itemList.clear();
            captureImageAdapter.notifyDataSetChanged();
        }
    }
    private void loadData() throws IOException {
        if ("Y".equalsIgnoreCase(Status) && PltImg != null && !PltImg.trim().isEmpty()) {
            String[] urls = PltImg.split(",");
            for (String url : urls) {
                String trimmedUrl = url.trim();
//                if (!trimmedUrl.isEmpty()) {
//                    PlanogramImageArrayList model = new PlanogramImageArrayList();
//                    model.setImageUrl(trimmedUrl); // Set only URL
//                    itemList.add(model);
//                }
                URL imageUrl = new URL(trimmedUrl);
                HttpURLConnection connection = (HttpURLConnection) imageUrl.openConnection();
                connection.setDoInput(true);
                connection.connect();
                InputStream input = connection.getInputStream();
                Bitmap bitmap = BitmapFactory.decodeStream(input);

                if (bitmap != null) {
                    PlanogramImageArrayList model = new PlanogramImageArrayList();
                    model.setImage(bitmap); // Assuming your model has this method
                    itemList.add(model);
                }
            }
        }

        Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                R.drawable.ic_attach_image);
        PlanogramImageArrayList model = new PlanogramImageArrayList();
        model.setImage(icon);
        itemList.add(model);
        if (captureImageAdapter != null) {
            captureImageAdapter.notifyDataSetChanged();
        }
    }
    private void loadDataWithGlide(Context context) {
        try {
            if ("Y".equalsIgnoreCase(Status) && PltImg != null && !PltImg.trim().isEmpty()) {
                String[] urls = PltImg.split(",");
                int totalImages = urls.length;
                AtomicInteger loadedCount = new AtomicInteger(0); // To track loaded images

                for (String url : urls) {
                    String trimmedUrl = url.trim();
                    if (!trimmedUrl.isEmpty()) {
                        Glide.with(context)
                                .asBitmap()
                                .load(trimmedUrl)
                                .into(new CustomTarget<Bitmap>() {
                                    @Override
                                    public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                                        PlanogramImageArrayList model = new PlanogramImageArrayList();
                                        model.setImage(resource);
                                        model.setImageUrl(trimmedUrl);
                                        itemList.add(model);

                                        model.setCusId(customer_id);
                                        model.setPlgId(PlgId);
                                        model.setPlgCode(PlgCode);
                                        model.setPlgName(PlgName);
                                        model.setRemarks(etRemarks.getText().toString().trim());
                                        model.setTransactionId(transaction_id);
                                        model.setIsFromWeb("Y");

//                                    TempPlanogramImageTableAdapter.insertAllCaptureImage(model);

                                        if (captureImageAdapter != null) {
                                            captureImageAdapter.notifyDataSetChanged();
                                        }

                                        checkAndAddDefaultImage();
                                    }

                                    @Override
                                    public void onLoadCleared(@Nullable Drawable placeholder) {
                                        // Optional
                                    }

                                    @Override
                                    public void onLoadFailed(@Nullable Drawable errorDrawable) {
                                        super.onLoadFailed(errorDrawable);
                                        // Optionally handle error

                                        checkAndAddDefaultImage(); // Still count as one finished
                                    }

                                    private void checkAndAddDefaultImage() {
                                        if (loadedCount.incrementAndGet() == totalImages) {
                                            // All images are done (success or fail)
                                            Bitmap icon = BitmapFactory.decodeResource(context.getResources(), R.drawable.ic_attach_image);
                                            PlanogramImageArrayList model = new PlanogramImageArrayList();
                                            model.setImage(icon);
                                            itemList.add(model);

                                            if (captureImageAdapter != null) {
                                                captureImageAdapter.notifyDataSetChanged();
                                            }
                                        }
                                    }
                                });
                    } else {
                        loadedCount.incrementAndGet(); // Skip invalid entries
                    }
                }
            } else {
                // No valid URL; directly add default image
                Bitmap icon = BitmapFactory.decodeResource(context.getResources(), R.drawable.ic_attach_image);
                PlanogramImageArrayList model = new PlanogramImageArrayList();
                model.setImage(icon);
                itemList.add(model);

                if (captureImageAdapter != null) {
                    captureImageAdapter.notifyDataSetChanged();
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("PlgCode")) {
            PlgCode = getIntent().getStringExtra("PlgCode");
            PlgName = getIntent().getStringExtra("PlgName");
            PlgId = getIntent().getStringExtra("PlgId");
            PlgImg = getIntent().getStringExtra("PlgImg");
            transaction_id = getIntent().getStringExtra("transaction_id");
            customer_id = getIntent().getStringExtra("customer_id");
            Status = getIntent().getStringExtra("Status");
            PltImg = getIntent().getStringExtra("PltImg");
            Remarks = getIntent().getStringExtra("Remarks");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }
    }
    private void action() {
        try {
            rlBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });
//        iv_img_capture.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                AskPermission();
//            }
//        });
//        iv_delete.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                iv_current_img.setVisibility(View.GONE);
//                iv_img_capture.setVisibility(View.VISIBLE);
//                iv_delete.setVisibility(View.GONE);
//                isImageTaken = "N";
//            }
//        });

//        iv_current_img.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
//                Bundle bundle = new Bundle();
//                ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                byte[] byteArray = stream.toByteArray();
//                bundle.putByteArray("image", byteArray);
//                showImageDialogFragment.setArguments(bundle);
//                showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
//            }
//        });
            btSubmit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (isImageTaken.equals("N")) {
                        new CustomAlertDialog.Builder()
                                .with(PlanogramDetailActivity.this)
                                .setTitle(getResources().getString(R.string.alert))
                                .setDescription(getResources().getString(R.string.Capture_current_planogram))
                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                .isCancelable(true)
                                .setListener(PlanogramDetailActivity.this)
                                .setTag("mand")
                                .show();

                    } else {
                        new CustomAlertDialog.Builder()
                                .with(PlanogramDetailActivity.this)
                                .setTitle("")
                                .setDescription(getString(R.string.Do_you_want_to_save))
                                .setPositiveButtonText(getString(R.string.yes))
                                .setNegativeButtonText(getString(R.string.no))
                                .isCancelable(true)
                                .setListener(PlanogramDetailActivity.this)
                                .setTag("save")
                                .show();
                    }


                }
            });


//        btSubmit.setOnClickListener(view -> {
//                new CustomAlertDialog.Builder()
//                        .with(this)
//                        .setTitle("")
//                        .setDescription(getString(R.string.Do_you_want_to_save))
//                        .setPositiveButtonText(getString(R.string.yes))
//                        .setNegativeButtonText(getString(R.string.no))
//                        .isCancelable(true)
//                        .setTag("save")
//                        .setListener(this)
//                        .show();
//                //    imageUploadDocumentlatest();
//
//        });
//        ivPlg.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                ShowImageDialogFragment2 showImageDialogFragment = new ShowImageDialogFragment2();
//                Bundle bundle = new Bundle();
////                ByteArrayOutputStream stream = new ByteArrayOutputStream();
////                planogramBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
////                byte[] byteArray = stream.toByteArray();
////                byte[] byteArray = String.valueOf(PlgImg).getBytes();
//                bundle.putString("image", PlgImg);
//                showImageDialogFragment.setArguments(bundle);
//                showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
//            }
//        });
            ivPlg.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (planogramBitmap != null) {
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void initView() {
        try {
            tvActivityTitle.setText(getResources().getString(R.string.planogram_detail));
            tvPlgCode.setText(PlgCode);
            tvPlgName.setText(PlgName);
//        Picasso.get().load(String.valueOf(PlgImg)).into(ivPlg);
            if (PlgImg != null && !PlgImg.isEmpty()) {
                mTarget = new Target() {
                    @Override
                    public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
                        planogramBitmap = bitmap;
                        ivPlg.setImageBitmap(bitmap);
//                ivPlg.setEnabled(true);
                    }

                    @Override
                    public void onBitmapFailed(Exception e, Drawable errorDrawable) {

                    }

                    @Override
                    public void onPrepareLoad(Drawable placeHolderDrawable) {

                    }
                };
                Picasso.get().load(PlgImg).into(mTarget);
            } else {
                ivPlg.setImageResource(R.drawable.image);
            }

            if (Status.equals("Y")) {
                etRemarks.setText(Remarks);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }






    }
    private void cast() {
        try {
            View ablView = findViewById(R.id.abl_customer_selection);
            rlBack = ablView.findViewById(R.id.rl_back);
            tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
            tvPlgCode = findViewById(R.id.tv_plg_code);
            tvPlgName = findViewById(R.id.tv_plg_names);
            etRemarks = findViewById(R.id.et_notes_capture);
            btSubmit = findViewById(R.id.btn_submit);
            iv_img_capture = findViewById(R.id.iv_img_capture);
            iv_current_img = findViewById(R.id.iv_image_current);
            iv_delete = findViewById(R.id.iv_delete_coolertracking);
            ivPlg = findViewById(R.id.iv_image_planogram);

            if (logFile == null)
                logFile = new LogFile(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("save")) {
                insertDataToDB();

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void insertDataToDB() {
        try {

//        PlanogramImageArrayList model1 = new PlanogramImageArrayList();
//        ByteArrayOutputStream stream = new ByteArrayOutputStream();
//        imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//        byte[] byteArray = stream.toByteArray();
//        model1.setCusId(CusId);
//        model1.setPlgId(PlgId);
//        model1.setImage2(byteArray);
//        model1.setPlgCode(PlgCode);
//        model1.setPlgName(PlgName);
//        model1.setRemarks(etRemarks.getText().toString().trim());
//        model1.setTransactionId(transaction_id);
//        PlanogramImageTableAdapter.insertAllCaptureImage(model1);
//
//        Toast.makeText(this, getResources().getString(R.string.Saved_successfully), Toast.LENGTH_SHORT).show();
//        finish();
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }


            int pos = itemList.size() - 1;
            itemList.remove(pos);
//        String uniqeid= LoginSharedPref.getRouteId()+customerId+ DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
            for (int i = 0; i < itemList.size(); i++) {
                Bitmap image = itemList.get(i).getImage();

                if (image != null) {
                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
                    image.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                    byte[] byteArray = stream.toByteArray();

                    PlanogramImageArrayList model = new PlanogramImageArrayList();
                    model.setImage2(byteArray);
                    model.setCusId(customer_id);
                    model.setPlgId(PlgId);
                    model.setPlgCode(PlgCode);
                    model.setPlgName(PlgName);
                    model.setRemarks(etRemarks.getText().toString().trim());
                    model.setTransactionId(transaction_id);
                    model.setIsFromWeb(itemList.get(i).getIsFromWeb());
                    PlanogramImageTableAdapter.insertAllCaptureImage(model);
                } else {
                    // Optionally handle image URLs here (e.g., skip or save metadata)
                    // For now, skip if image is null
                    continue;
                }

            }
            if (itemList.size() == 0) {
                PlanogramImageArrayList model = new PlanogramImageArrayList();
                model.setImage(null);
                model.setCusId(customer_id);
                model.setPlgId(PlgId);
                model.setPlgCode(PlgCode);
                model.setPlgName(PlgName);
                model.setRemarks(etRemarks.getText().toString().trim());
                model.setTransactionId(transaction_id);
                PlanogramImageTableAdapter.insertAllCaptureImage(model);
            }

            TransactionIdDataModel model = new TransactionIdDataModel();
            model.setTransactionId(transaction_id);
            model.setType("PLG");
            TransactionIDTableAdapter.insertTransaction(model);
            uploadPlanogramImageTag();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    public void uploadPlanogramImageTag() {
        try {
            ArrayList<PlanogramImageArrayList> list = PlanogramImageTableAdapter.getAllListByImageNotUploaded();
            if (list.size() != 0) {

                SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
                Calendar toCalendar = Calendar.getInstance();
                String date = dateFormat.format(toCalendar.getTime());

                String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);


                VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + PostPlanogramImagePHP,
                        new Response.Listener<NetworkResponse>() {
                            @Override
                            public void onResponse(NetworkResponse response) {
                                rQueue.getCache().clear();
                                String resultResponse = new String(response.data);

                                if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                    Alert(resultResponse);
                                    Loggable.d("resultResponse", resultResponse);


                                } else {
                                    PlanogramImageTableAdapter.updateUploadStatus("Y", Integer.valueOf(list.get(0).getId()));
                                    uploadPlanogramImageTag();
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
                                Loggable.d("onErrorResponse", error.getLocalizedMessage());

                            }
                        }) {

                    @Override
                    protected Map<String, String> getParams() throws AuthFailureError {
                        Map<String, String> params = new HashMap<>();
                        params.put("UserID", LoginSharedPref.getUsrId());
                        params.put("Remarks", list.get(0).getRemarks());
                        params.put("ResponseId", list.get(0).getPlgId());
                        params.put("UdpId", StartEndDayProcessSharedPref.getUdpId());
                        params.put("CusId", customer_id);
                        params.put("CseId", cseID);
                        params.put("RouteId", LoginSharedPref.getRouteId());
                        params.put("CompanyCode", LoginSharedPref.getRotCompanyCode());

                        Loggable.d("cseID", cseID);
                        Loggable.d("UserID", LoginSharedPref.getUsrId());
                        Loggable.d("ResponseId", list.get(0).getPlgId());
                        Loggable.d("UdpId", StartEndDayProcessSharedPref.getUdpId());
                        Loggable.d("CusId", customer_id);
                        Loggable.d("RouteId", LoginSharedPref.getRouteId());
                        Loggable.d("CompanyCode", LoginSharedPref.getRotCompanyCode());
                        Loggable.d("remarks", list.get(0).getRemarks());

                        return params;
                    }

                    @Override
                    protected Map<String, DataPart> getByteData() {
                        Map<String, DataPart> params = new HashMap<>();
                        byte[] byteArray = list.get(0).getImage2();

                        if (byteArray == null) {
                            Log.e("Error", "Image byte array is null.");
                            return params; // Return an empty map if the byte array is null
                        }

                        String imgBase64 = Base64.encodeToString(byteArray, Base64.DEFAULT);
                        params.put("img", new DataPart("imgCapture" + date + ".jpg", base64ToByteArray(imgBase64)));
                        Loggable.d("img", String.valueOf(base64ToByteArray(imgBase64)));

                        return params;


//                    Map<String, DataPart> params = new HashMap<>();
//                    String imgBase64 = Base64.encodeToString(list.get(0).getImage2(), Base64.DEFAULT);
//                    byte[] byteArray = base64ToByteArray(imgBase64);
//                    params.put("img", new DataPart("imgCapture" + date + ".jpg", byteArray));//imageData.get(0).getImage()
//                    return params;
                    }
                };

                volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                        0,
                        DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                        DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
                rQueue = Volley.newRequestQueue(this);
                rQueue.add(volleyMultipartRequest);


            } else {

                Toast.makeText(this, getResources().getString(R.string.Saved_successfully), Toast.LENGTH_SHORT).show();
                if (progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    public byte[] base64ToByteArray(String base64Data) {
        return Base64.decode(base64Data, Base64.DEFAULT);
    }
    private void Alert(String response) {
        if (alertFlag) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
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


    @Override
    public void captureImage() {
        AskPermission();
    }

    @Override
    public void showImage(int pos) {
        try {
            ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
            Bundle bundle = new Bundle();
            PlanogramImageArrayList list = itemList.get(pos);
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void deleteImage(int pos) {
        try {
            position = String.valueOf(pos);
//        String isFromWeb = PlanogramImageTableAdapter.getIsFromWeb();
            String isFromWeb = itemList.get(pos).getIsFromWeb();
            if (isFromWeb.equals("Y"))
                deleteImageOnline(pos);
            else {
                itemList.remove(pos);
                btSubmit.setVisibility(View.VISIBLE);
                captureImageAdapter.notifyDataSetChanged();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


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
    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 101);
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
                            int pos = itemList.size() - 1;
                            itemList.remove(pos);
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
                            PlanogramImageArrayList model = new PlanogramImageArrayList();
                            model.setImage(rotatedBitmap);
                            itemList.add(model);
                            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                                    R.drawable.ic_attach_image);
                            PlanogramImageArrayList model1 = new PlanogramImageArrayList();
                            model1.setImage(icon);
                            itemList.add(model1);
                            isImageTaken = "Y";
                            btSubmit.setVisibility(View.VISIBLE);


                            model.setCusId(customer_id);
                            model.setPlgId(PlgId);
                            model.setPlgCode(PlgCode);
                            model.setPlgName(PlgName);
                            model.setRemarks(etRemarks.getText().toString().trim());
                            model.setTransactionId(transaction_id);
                            model.setIsFromWeb("N");

//                        TempPlanogramImageTableAdapter.insertAllCaptureImage(model);


                            captureImageAdapter.notifyDataSetChanged();
                        }

                    }
                    setResultCancelled();

                    break;
                case 102:
                    if (resultCode == RESULT_OK) {
                        Uri imageUri = data.getData();
                        try {
                            int pos = itemList.size() - 1;
                            itemList.remove(pos);
                            Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(),
                                    imageUri);
                            bitmap = getResizedBitmap(bitmap, 1024);
//                        bitmap = rotateImage(bitmap, 90);
                            //        captureImageMerchandisingArrayListList.remove(captureImageMerchandisingArrayListList.size() - 1);
                            PlanogramImageArrayList model = new PlanogramImageArrayList();
                            model.setImage(bitmap);
                            itemList.add(model);

                            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                                    R.drawable.ic_attach_image);
                            PlanogramImageArrayList model1 = new PlanogramImageArrayList();
                            model1.setImage(icon);
                            itemList.add(model1);
                            btSubmit.setVisibility(View.VISIBLE);
                            isImageTaken = "Y";

                            model.setCusId(customer_id);
                            model.setPlgId(PlgId);
                            model.setPlgCode(PlgCode);
                            model.setPlgName(PlgName);
                            model.setRemarks(etRemarks.getText().toString().trim());
                            model.setTransactionId(transaction_id);
                            model.setIsFromWeb("N");

//                        TempPlanogramImageTableAdapter.insertAllCaptureImage(model);


                            captureImageAdapter.notifyDataSetChanged();
//
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    setResultCancelled();

                    break;
                default:
                    setResultCancelled();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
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
    private void setResultCancelled() {
        Intent intent = new Intent();
        setResult(Activity.RESULT_CANCELED, intent);
    }
    private void deleteImageOnline(int pos) {
        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + Constants.DelPlanogramImagePHP)
                    .setTag(DelPlanogramImageTag)
                    .setListener(this)
                    .setKeys(DelPlanogramImageKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(),PlgId,StartEndDayProcessSharedPref.getUdpId(),customer_id,cseID,LoginSharedPref.getRouteId(),itemList.get(pos).getImageUrl()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }
        else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case DelPlanogramImageTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                                getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.DelPlanogramImageTag, null);

                    } else {
                        try {

                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.DelPlanogramImageJson,
                                    Constants.JSON_ARRAY_RESULT);
                            if (res.length > 0) {
                                if (res[0][1].contains("Success")) {
                                    itemList.remove(Integer.parseInt(position));
                                    btSubmit.setVisibility(View.VISIBLE);
                                    captureImageAdapter.notifyDataSetChanged();
                                    Toast.makeText(this, "Image deleted!", Toast.LENGTH_SHORT).show();

                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), "Deletion" + " " + res[0][1], getResources().getString(R.string.ok), "", "", null);
                                }
                            }
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.DelPlanogramImagePHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }

                    }
                }
                break;

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }
}