package com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.ServiceJobDetail;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.PreviousInspection.AHServiceJobPreviousInspectionActivity;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.CustomerRequestImageServiceListener;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceJobImageAdapter;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ShowImageServiceDialogFragment;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

public class AHServiceJobDetailActivity extends AppCompatActivity implements CustomerRequestImageServiceListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {
    
    View intentView;
    RecyclerView rvImagesHeader;
    CardView cvPreviousInspection;
    TextView tvServiceRequestNo,tvActivityTitle,tvCreatedDate,tvAssetLaunch, tvComplaintTitle, tvComment,tvComplaintType,tvAssetserial;
    TextView tvNoImage;
    RelativeLayout rl_back;
    RecyclerView.LayoutManager layoutManagerImg;

    String ServiceReqNo,AssetSerialNo,AssetType,ComplaintType,ComplaintTitle,ReqComments,ReqImages,CreatedDate,ServiceRequestId;

    private ServiceJobImageAdapter headerImageAdapter;
    private AHServiceRequestDetailAdapter addServiceRequestImageAdapter;
    private ArrayList<AHServiceRequestDetailDataModel> service_list = new ArrayList<>();
    private ArrayList<CaptureImageAssetTrackingArrayList> headerImgList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_a_h_service_job_detail);
            getIntentValues();
            cast();
            initImageRecyclerView();
            initValuesToViews();
            loadData();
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
        try{
            rl_back.setOnClickListener(view -> {
                finish();
            });
            cvPreviousInspection.setOnClickListener(view -> {
                Intent intent = new Intent(AHServiceJobDetailActivity.this, AHServiceJobPreviousInspectionActivity.class);
                intent.putExtra("req_id", ServiceRequestId);
                startActivity(intent);
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void cast() {
        intentView = findViewById(R.id.abl_customer_selection);
        rl_back = intentView.findViewById(R.id.rl_back);
        tvActivityTitle = intentView.findViewById(R.id.tv_activity_title);
        tvServiceRequestNo = findViewById(R.id.tv_service_request_no);
        tvCreatedDate = findViewById(R.id.tv_created_date);
        tvAssetLaunch = findViewById(R.id.tv_product_launch_customer_activity);
        tvComplaintTitle = findViewById(R.id.tv_complaint_title);
        tvComplaintType = findViewById(R.id.tv_service_job_complaint_type_desc);
        tvComment = findViewById(R.id.tv_comments);
        tvAssetserial = findViewById(R.id.tv_asset_serial);
        tvNoImage = findViewById(R.id.tv_no_image);
        rvImagesHeader = findViewById(R.id.rv_images_header);



        cvPreviousInspection = findViewById(R.id.cv_view_previous_inspection);

    }

    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.AH_Service_Job_Detail);
        tvServiceRequestNo.setText(ServiceReqNo);
        tvCreatedDate.setText(CreatedDate);
        tvAssetserial.setText(AssetSerialNo);
        tvAssetLaunch.setText(AssetType);
        tvComplaintTitle.setText(ComplaintTitle);
        tvComplaintType.setText(ComplaintType);
        tvComment.setText(ReqComments);
        if (ReqImages.equals("")) {
//        if ((ReqImages==null)) {
            tvNoImage.setVisibility(View.VISIBLE);
            rvImagesHeader.setVisibility(View.GONE);
        } else {
            tvNoImage.setVisibility(View.GONE);
            rvImagesHeader.setVisibility(View.VISIBLE);
            loadData();
        }

    }
    private void initImageRecyclerView() {
//        try {

            layoutManagerImg = new GridLayoutManager(this, 4);
            rvImagesHeader.setLayoutManager(layoutManagerImg);
            rvImagesHeader.setAdapter(headerImageAdapter);
            headerImageAdapter = new ServiceJobImageAdapter(headerImgList, this, ReqImages);
            rvImagesHeader.setAdapter(headerImageAdapter);
//        }
//        catch (Exception e) {
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
//        }

    }
    private void loadData() {
        try{
            String[] image = ReqImages.split(",");
            for(String imageJob : image) {
                CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                model.setImageUrl(imageJob);
                headerImgList.add(model);
            }
            headerImageAdapter.notifyDataSetChanged();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("ServiceReqNo")) {
            ServiceReqNo = getIntent().getStringExtra("ServiceReqNo");
            ServiceRequestId = getIntent().getStringExtra("req_id");
            AssetSerialNo = getIntent().getStringExtra("AssetSerialNo");
            AssetType = getIntent().getStringExtra("AssetType");
            ComplaintType = getIntent().getStringExtra("ComplaintType");
            ComplaintTitle = getIntent().getStringExtra("ComplaintTitle");
            ReqComments = getIntent().getStringExtra("ReqComments");
            ReqImages = getIntent().getStringExtra("ReqImages");
            CreatedDate = getIntent().getStringExtra("CreatedDate");

        }
        else {
            throw new RuntimeException("No customerId has been send via intent");
        }

    }

    @Override
    public void showImageService(int pos) {
        try {
            ShowImageServiceDialogFragment showImageDialogFragment = new ShowImageServiceDialogFragment();
            Bundle bundle = new Bundle();
            CaptureImageAssetTrackingArrayList list = headerImgList.get(pos);
            bundle.putString("image", list.getImageUrl());
            showImageDialogFragment.setArguments(bundle);
            showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), "OK", "", "", "");
        }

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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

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
}