package com.product.sfa.actionhistory.AHCustomerActivity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.merchandisingothers.customerActivity.TaskDetailImageAdapter;
import com.product.sfa.merchandisingothers.feedback.FeedbackDataModel;
import com.product.sfa.merchandisingothers.feedback.ProductFeedback.ImageDisplayAdapterNew;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.getCustomerActvityDetailImageKeys;
import static com.product.sfa.utils.volley.Constants.getCustomerActvityDetailImageTag;
import static com.product.sfa.utils.volley.Constants.getCustomerActvityDetailKeys;
import static com.product.sfa.utils.volley.Constants.getCustomerActvityDetailTag;

public class AHCustomerActivityImageActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    View inventView;
    TextView tvActivityTitle, tvCompleted, tvPending, tvDesc, tvType, tvDueDate, tvTaskName;
    ImageView ivPlanogarm, ivAttchImg;
    RelativeLayout rl_back;
    EditText etRemark;
    Button btnConfirm;
    RecyclerView rvCheckPointActivity;
    String customer_id, fromPage, startDate, endDate, taskName, taskDesc, chkPointCount, taskId, status, tskDetailId, taskDetailName, taskDetailDesc, taskType, taskDueDate;
    AHCustomerActivityImageAdapter imgadapter;
    RecyclerView rv_imageTaken;
    RecyclerView.LayoutManager layoutManager;
    String note, transaction_id, taskCode;
    Bitmap planogramBitmap;
    private Target mTarget;
    boolean isDone = false;
    private ArrayList<AHCustomerActivityDataModel> activityList = new ArrayList<>();
    private ArrayList<AHCustomerActivityDataModel> imglist = new ArrayList<>();
ProgressBar progressBar;
    String referenceImgUrl = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ahcustomer_image);
            getIntentValues();
            cast();
            initValuesToView();
            initImageRecyclerView();
            getItemData();
            listener();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void listener() {
            rl_back.setOnClickListener(view -> {
                finish();
            });

    }

    private void getItemData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.getCustomerActvityDetailImagePHP)
                        .setKeys(getCustomerActvityDetailImageKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),taskId})
                        .setTag(getCustomerActvityDetailImageTag)
                        .setListener(this)
                        .setLogfile(true)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", "","");
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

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


    private void loadImageUsingPicasso(Context context, String imageData, ImageView imageView) {
        if (imageData == null || imageData.isEmpty()) {
            imageView.setImageResource(R.drawable.ic_attach_image); // fallback image
            return;
        }
        if (imageData.startsWith("http")) {
            // Load image from URL
            Picasso.get()
                    .load(imageData)
                    .placeholder(R.drawable.im_mer)
                    .error(R.drawable.ic_attach_image)
                    .into(imageView);
        } else {
            // Load image from Base64
            try {
                if (imageData.contains(",")) {
                    imageData = imageData.split(",")[1]; // clean data:image/...;base64,
                }
                byte[] decodedBytes = android.util.Base64.decode(imageData, android.util.Base64.DEFAULT);
                Bitmap bitmap = android.graphics.BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
                imageView.setImageBitmap(bitmap);
            } catch (Exception e) {
                e.printStackTrace();
                imageView.setImageResource(R.drawable.ic_attach_image); // fallback on error
            }
        }
    }


    private void initValuesToView() {
        tvActivityTitle.setText(getResources().getString(R.string.AH_cus_activity_detail));
        tvDueDate.setText(endDate);

    }
    private void initImageRecyclerView() {
        rv_imageTaken = findViewById(R.id.rv_image_customer_activity);
        layoutManager = new GridLayoutManager(this, 4);
        rv_imageTaken.setLayoutManager(layoutManager);
        rv_imageTaken.setAdapter(imgadapter);
        activityList = new ArrayList<>();
        imgadapter = new AHCustomerActivityImageAdapter(this,imglist);
        rv_imageTaken.setAdapter(imgadapter);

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
        tvPending = findViewById(R.id.tv_Pending_customer_activity);
        progressBar = new ProgressBar(this);


    }

    private void getIntentValues() {
        if (getIntent().hasExtra("cadid")) {
            endDate = getIntent().getStringExtra("endDate");
            taskId = getIntent().getStringExtra("cadid");
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case getCustomerActvityDetailImageTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    activityList.clear();
                } else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.getCustomerActvityDetailImageJson, Constants.JSON_ARRAY_RESULT);
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    activityList.clear();

                    for (int i = 0; i < res.length; i++) {

                        AHCustomerActivityDataModel model = new AHCustomerActivityDataModel();
                        model.setReferenceImage(res[i][0]);
                        String[] Images = res[i][1].split(",");
                        for (String imageJob : Images) {
                            AHCustomerActivityDataModel model1 = new AHCustomerActivityDataModel();
                            model.setAttachImages(imageJob.trim()); // Make sure this is the correct setter
                            imglist.add(model);
                        }
                        Log.d("ImageLoad", "Images response: " + res[0][2]);

//                        model.setAttachImages(res[i][1]);
                        loadImageUsingPicasso(this, res[i][0], ivPlanogarm); // <-- Add this line

                        model.setImgStatus(res[i][2]);
                        model.setCad_Code(res[i][3]);
                        model.setCad_Name(res[i][4]);
                        model.setCad_Description(res[i][5]);
                        tvTaskName.setText(res[i][4]);
                        tvDesc.setText(res[i][5]);
                        etRemark.setText(res[i][6]);
                        model.setCad_Remarks(res[i][6]);
                        model.setCad_Type(res[i][7]);
                        tvType.setText(res[i][7]);
                        activityList.add(model);
                    }
                    imgadapter.notifyDataSetChanged();


//                        progressBar.dismiss();
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}