package com.product.sfa.actionhistory.planogram;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.android.volley.RequestQueue;
import com.product.sfa.KPIs.CustomerRequests.KPIReqResImageAdapter;
import com.product.sfa.R;
import com.product.sfa.actionhistory.salesjob.salesjobdetail.ShowImageDialogFragment2;
import com.product.sfa.customer.customeroperation.merchandisingnew.ActivityManagement.planogram.PlanogramImageAdapter;
import com.product.sfa.customer.customeroperation.merchandisingnew.ActivityManagement.planogram.PlanogramImageArrayList;
import com.product.sfa.customer.customeroperation.merchandisingnew.ActivityManagement.planogram.PlanogramsDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.merchandisingothers.feedback.ProductFeedback.ImageDisplayAdapterNew;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;



public class AHPlanogramDetailActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,CustomAlertDialog.OnAlertButtonClickListeners{
    private TextView tvActivityTitle;
    RelativeLayout rlBack;
    LanguageManager languageManager;
    ProgressBar progressBar;
    Animation fadeInAnimation;
    String  PlgId,cus_ID,PlgCode,PlgName,remarks,PlgImg,PltImg;
    TextView tvPlgCode,tvPlgName;
    EditText etRemarks;
    ImageView ivPlg,ivPlgImg;
    RecyclerView rvImagesItem;
    private KPIReqResImageAdapter imageAdapter;
    private ArrayList<CaptureImageAssetTrackingArrayList> responseimage = new ArrayList<>();
    private ArrayList<PlanogramsDataModel> item_list = new ArrayList<>();
    RecyclerView rv_imageTaken;
    RecyclerView.LayoutManager layoutManager;
    private PlanogramImageDisplayAdapter imgdisplayadapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ahplanogram_detail);
            getIntentValues();
            cast();
            action();
            getItemData();
            initView();
            initImageRecyclerView();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
//        initRecyclerView();

    }

    private void getItemData() {

    }


    private void initImageRecyclerView() {
        rvImagesItem = findViewById(R.id.rv_imgs);
        layoutManager = new GridLayoutManager(this, 3);
        rvImagesItem.setLayoutManager(layoutManager);
        item_list = new ArrayList<>();
        imgdisplayadapter = new PlanogramImageDisplayAdapter(this, PltImg);
        rvImagesItem.setAdapter(imgdisplayadapter);
    }

    //    private void getItemData() {
//        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//        if (status.isConnected() != null) {
//
//            new CustomVolleyRequest.Builder()
//                    .with(this)
//                    .setUrl(URLNEW + GetPlanogramDetailDataPHP)
//                    .setKeys(Constants.GetPlanogramDetailDataKeys)
//                    .setValues(new String[]{LoginSharedPref.getRouteId(),PlgId,cus_ID})
//                    .setTag(GetPlanogramDetailDataTag)
//                    .setListener(this)
//                    .setLogfile(true)
//                    .start();
//        } else {
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection), getResources().getString(R.string.ok), "" , "", "");
//        }
//    }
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

    @Override
    public void onBackPressed() {
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();

    }
//    private void initRecyclerView() {
//        LinearLayoutManager linearLayoutManager;
//        linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL,
//                false);
//        rv_imageTaken.setLayoutManager(linearLayoutManager);
//        imageAdapter = new KPIReqResImageAdapter(responseimage,this);
//        rv_imageTaken.setAdapter(imageAdapter);
//    }

    private void getIntentValues() {
        if (getIntent().hasExtra("PlgId")) {
            PlgId = getIntent().getStringExtra("PlgId");
            cus_ID = getIntent().getStringExtra("cus_ID");
            PlgCode = getIntent().getStringExtra("PlgCode");
            PlgName = getIntent().getStringExtra("PlgName");
            remarks = getIntent().getStringExtra("remarks");
            PlgImg = getIntent().getStringExtra("PlgImg");
            PltImg = getIntent().getStringExtra("PltImg");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }
    private void action() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
    private void initView() {
        tvActivityTitle.setText(R.string.planogram_detail);
        tvPlgCode.setText(PlgCode);
        tvPlgName.setText(PlgName);
        etRemarks.setText(remarks);
        Picasso.get().load(PlgImg).into(ivPlg);
//        Picasso.get().load(PltImg).into(ivPlgImg);

    }
    private void cast() {
        View ablView = findViewById(R.id.abl_customer_selection);
        rlBack = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        tvPlgCode = findViewById(R.id.tv_plg_code);
        tvPlgName = findViewById(R.id.tv_plg_names);
        etRemarks = findViewById(R.id.et_notes_capture);
        ivPlg = findViewById(R.id.iv_image_planogram);
//        ivPlgImg = findViewById(R.id.iv_image_planogram2);

        rv_imageTaken = findViewById(R.id.rv_imgs);


    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
//            case GetPlanogramDetailDataTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                } else {
//                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetPlanogramDetailDataJson, Constants.JSON_ARRAY_RESULT);
//
//                    for (int i = 0; i < res.length; i++) {
//                        if (res[i][0].equals(PlgId)) {
//                            tvPlgCode.setText(res[i][1]);
//                            if (languageManager.getLang().equals("en")) {
//                                tvPlgName.setText(res[i][2]);
//                            }else
//                            {
//                                tvPlgName.setText(res[i][6]);
//
//                            }
//                            etRemarks.setText(res[i][5]);
//                            String imageUrl = "http://sfa-muom.dev-ts.online" + res[i][3].substring(2);
//                            Picasso.get().load(imageUrl).into(ivPlg);
//                            if (!(res[0][4].equals(""))) {
//                                responseimage.clear();
//                                if (res.length > 0) {
//                                    String[] imageUrlJob = res[0][4].split(",");
//                                    for (String imageJob : imageUrlJob) {
//                                        CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
//                                        model.setImageUrl(imageJob.trim());
//                                        responseimage.add(model);
//                                    }
//                                    imageAdapter.notifyDataSetChanged();
//                                }
//                            }
//
//                        }
//
//                    }
//                }
//            }
//            break;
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