package com.product.sfa.KPIs.FieldserviceKpi.ServiceJobKpi.ServiceJobDetailKpi;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.KPIs.FieldserviceKpi.ServiceJobKpi.PreviousInspectionKpi.PreviousInspectionKpiActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.fieldservice.assettracking.assettrackingdetail.CaptureImageAssetTrackingDetailAdapter;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ActionTypeListener;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.CustomerRequestImageServiceListener;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceJobImageAdapter;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceRequestDetailAdapter;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceRequestDetailDataModel;
import com.product.sfa.merchandising.DisputeRequest.DisputeRequestCompleted.DisputeRequestCompletedDetail.DisputeRequestCompletedDetailActivity;
import com.product.sfa.merchandising.DisputeRequest.DisputeRequestCompleted.DisputeRequestCompletedDetailInvoice.DisReqCompleteDetailInvoiceActivity;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

public class ServiceJobDetailKpiActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomerRequestImageServiceListener, ActionTypeListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack , CustomerRequestImageListener {

    RecyclerView rvImagesHeader, rvAttachImages;
    View inventView;
    private ArrayList<ServiceRequestDetailDataModel> service_list = new ArrayList<>();
    private ArrayList<CustomerSurveyDataModel> question_list = new ArrayList<>();
    private ArrayList<CaptureImageAssetTrackingArrayList> imgList = new ArrayList<>();
    private ArrayList<CaptureImageAssetTrackingArrayList> headerImgList = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> required_parts_list = new ArrayList<>();
    private CaptureImageServicejobDetailAdapter captureImageAssetTrackingDetailAdapter;
    private ServiceJobImageAdapter headerImageAdapter;
    private LogFile logFile;
    BroadcastReceiver broadcastReceiver;
    private ArrayList<ImageDataModel> service_img_list = new ArrayList<>();
    CardView cvPreviousInspection;



    // private List<CaptureImageMerchandisingArrayList> captureImageMerchandisingArrayListList;


    private ServiceRequestDetailAdapter addServiceRequestImageAdapter;
    RelativeLayout rl_back, rlArrowSgoListing, rlRepeatOrder, rlRequiredParts, rlArrow,rlRefresh;
    TextView tvActivityTitle,tvAssetserial, tvServiceRequestNo, tvCreatedDate,tvReqPartsCount, tvAssetLaunch, tvComplaintTitle, tvComment, tvCurrentStatus, tvRepeatOrder, tvUpdate, tvResolve;
    CardView cvDd, cvNtb, cvTemperature, cvConsumedParts, cvRequiredParts;

    EditText etNtb, etTemperature,etRemarkAT;
    RecyclerView.LayoutManager layoutManager;
    RecyclerView.LayoutManager layoutManagerImg;
    TextView tvConsumedItemCount,tvNoImage,tvStatusText,tvCus,tvExpTime,tvAct,tvActTime;
    TextView tvComplaintType;

    ImageView ivRepeatOrder, ivExpandArrow, iv_planogram;

    RadioButton rdReplacement, rdRepair, rdUnderWarranty, rdExpired;

    String   AssetName,AssetID,AssetCode,ComplaintTitle,Expd,Actual,Remarks,CreatedDate,ScheduledDate,Jobnumber,Images,ReqID,JobID,SerialNo,ReqstID,ComplaintType;

    private Spinner spinnerWorkingStatus;
    ArrayList<SpinnerDataModel> spinnerWorkingStatusList;
    SpinnerAdapter SpinnerWorkingStatusAdapter;
    String asset, complaint, remark, date, id, imgs,workingStatusId,workingStatusName, customerID, transaction_id, req_ID, asst_id, req_id,assetCode,isPage="",AEflag="",serviceType="",
            warranty="",jobId,jobNumber,remarkAt,remarkService,isApproval="",assetSerialNo,complaint_type;
    int HeaderID = 0;
    ProgressBar progressBar;
    String currentPhotoPath = "",note;
    private ArrayList<SpinnerDataModel> spReasonList;
    SpinnerAdapter spReasonAdapter;
    Spinner reason;
    String pKey = "0";
    String selectedValue="", selectedValueWaranty="";
    String pKeyApproval = "0";




    private void getIntentValues() {
        if (getIntent().hasExtra("AssetName")) {
            AssetName = getIntent().getStringExtra("AssetName");
            AssetID = getIntent().getStringExtra("AssetID");
            AssetCode = getIntent().getStringExtra("AssetCode");
            ComplaintTitle = getIntent().getStringExtra("ComplaintTitle");
            Remarks = getIntent().getStringExtra("Remarks");
            CreatedDate = getIntent().getStringExtra("CreatedDate");
            ScheduledDate = getIntent().getStringExtra("ScheduledDate");
            Jobnumber = getIntent().getStringExtra("Jobnumber");
            Images = getIntent().getStringExtra("Images");
            ReqID = getIntent().getStringExtra("ReqID");
            JobID = getIntent().getStringExtra("JobID");
            SerialNo = getIntent().getStringExtra("SerialNo");
            ComplaintType = getIntent().getStringExtra("ComplaintType");
            ReqstID = getIntent().getStringExtra("ReqstID");
            customerID = getIntent().getStringExtra("customer_id");
            Expd = getIntent().getStringExtra("Expd");
            Actual = getIntent().getStringExtra("Actual");

//            if(isPage.equals("edit")){
//                warranty = getIntent().getStringExtra("warranty");
//                serviceType = getIntent().getStringExtra("serviceType");
//                workingStatusId = getIntent().getStringExtra("workingStatusId");
//                workingStatusName = getIntent().getStringExtra("workingStatusName");
//                remarkAt = getIntent().getStringExtra("remarkAT");
//                remarkService = getIntent().getStringExtra("remark_service");
//                isApproval = getIntent().getStringExtra("IsApproval");
//            }
//
//        } else {
//            throw new RuntimeException("No customerId has been send via intent");
//        }
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_job_detail_kpi);
        getIntentValues();
        cast();
        initValuesToViews();
        listener();
    }
    private void cast() {
//        try {

            inventView = findViewById(R.id.abl_customer_selection);
            rl_back = inventView.findViewById(R.id.rl_back);
            tvActivityTitle = inventView.findViewById(R.id.tv_activity_title);
            tvServiceRequestNo = findViewById(R.id.tv_open_number_request);
            tvCreatedDate = findViewById(R.id.tv_created_date);
            tvAssetLaunch = findViewById(R.id.tv_product_launch_customer_activity);
            tvComplaintTitle = findViewById(R.id.tv_complaint_title);
            tvComplaintType = findViewById(R.id.tv_service_job_complaint_type_desc);
            tvComment = findViewById(R.id.tv_comments);


        tvAssetserial = findViewById(R.id.tv_request_number);
        tvCus = findViewById(R.id.tv_other_request);
        tvExpTime = findViewById(R.id.tv_ExpVal);
        tvAct = findViewById(R.id.tv_Actual);
        tvActTime = findViewById(R.id.tv_ActVal);

            cvDd = findViewById(R.id.cv_dd);
            rdReplacement = findViewById(R.id.rd_replacement);
            rdRepair = findViewById(R.id.rd_repair);
            cvNtb = findViewById(R.id.cv_ntb);
            etNtb = findViewById(R.id.et_ntb);
            rvImagesHeader = findViewById(R.id.rv_images_header);
            rdUnderWarranty = findViewById(R.id.rd_under_Warranty);
            rdExpired = findViewById(R.id.rd_Expired);
            cvTemperature = findViewById(R.id.cv_temperature);
            etTemperature = findViewById(R.id.et_temperature);
            cvConsumedParts = findViewById(R.id.cv_consumed_parts);
            rlArrowSgoListing = findViewById(R.id.rel_arrow_sgo_listing);
            tvCurrentStatus = findViewById(R.id.tv_current_invoice_status);
            rlRepeatOrder = findViewById(R.id.rl_repeat_order);
            ivRepeatOrder = findViewById(R.id.iv_repeat_orders_order_details);
            tvRepeatOrder = findViewById(R.id.tv_repeat_orders_order_details);
            cvRequiredParts = findViewById(R.id.cv_required_parts);
            rlRequiredParts = findViewById(R.id.rl_required_parts);
            rlArrow = findViewById(R.id.rel_arrow);
            ivExpandArrow = findViewById(R.id.iv_expand_arrow);
            tvUpdate = findViewById(R.id.tv_draft_load_request_details);
            tvResolve = findViewById(R.id.tv_submit_load_request_details);
            tvReqPartsCount = findViewById(R.id.tv_required_parts);
            etRemarkAT = findViewById(R.id.et_remark_take_action);
            tvStatusText = findViewById(R.id.tv_status);
            tvNoImage = findViewById(R.id.tv_no_image);
            rlRefresh = findViewById(R.id.rl_repeat_order);
            iv_planogram = findViewById(R.id.iv_planogram);
            cvPreviousInspection = findViewById(R.id.cv_view_previous_inspection);
            spReasonList = new ArrayList<>();
            reason = findViewById(R.id.sp_working_status);
            tvConsumedItemCount = findViewById(R.id.tv_unassigned_listing);
            if (logFile == null)
                logFile = new LogFile(this);

//            spinnerWorkingStatus = findViewById(R.id.sp_working_status);
//            spinnerWorkingStatusList = new ArrayList<>();
            progressBar = new ProgressBar(this);
            rvAttachImages = findViewById(R.id.rv_images_header);
            // rvImages = findViewById(R.id.rv_images);
            layoutManager = new GridLayoutManager(this, 4);
            ///layoutManagerImg = new GridLayoutManager(this, 4);
            rvAttachImages.setLayoutManager(layoutManager);
            //  rvImages.setLayoutManager(layoutManagerImg);
            rvAttachImages.setAdapter(captureImageAssetTrackingDetailAdapter);
            //  rvImages.setAdapter(captureImageAssetTrackingDetailAdapter);
            captureImageAssetTrackingDetailAdapter = new CaptureImageServicejobDetailAdapter(imgList, this, Images);
            rvAttachImages.setAdapter(captureImageAssetTrackingDetailAdapter);
//        rvImages.setAdapter(captureImageAssetTrackingDetailAdapter);
//        }
//        catch (Exception e) {
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
//        }
    }
    private void initValuesToViews() {
//        try {
            tvActivityTitle.setText(getResources().getString(R.string.service_job));
            // tvAssetLaunch.setText(assetCode + "-" + asset);
            //tvAssetLaunch.setText(AssetName);

            tvAssetserial.setText(SerialNo +" -"+AssetName);
            tvComplaintTitle.setText(ComplaintTitle);
            tvComplaintType.setText(ComplaintType);
            tvComment.setText(Remarks);
            tvServiceRequestNo.setText(ReqstID);
            tvCus.setText(customerID);
            tvExpTime.setText(Expd);
            tvActTime.setText(Actual);
            if(Actual.equals(" | ")){
                tvActTime.setVisibility(View.GONE);
                tvAct.setVisibility(View.GONE);}
            tvCreatedDate.setText(CreatedDate);

//            rdReplacement.setChecked(false);
//            rdRepair.setChecked(false);
//            rdUnderWarranty.setChecked(false);
//            rdExpired.setChecked(false);


            if ((Images.equals("") )) {
                tvNoImage.setVisibility(View.VISIBLE);
                rvImagesHeader.setVisibility(View.GONE);
            } else {
                tvNoImage.setVisibility(View.GONE);
                rvImagesHeader.setVisibility(View.VISIBLE);
                loadData();
            }

//            if (isPage.equals("edit")) {
//                if (serviceType.equals("Replacement")) {
//                    rdReplacement.setChecked(true);
//                    selectedValue = "Replacement";
//                    rdRepair.setChecked(false);
//
//                } else if(serviceType.equals("Repair")) {
//                    rdRepair.setChecked(true);
//                    selectedValue = "Repair";
//                    rdReplacement.setChecked(false);
//                }
//                if (warranty.equals("Under Warranty")) {
//                    rdUnderWarranty.setChecked(true);
//                    selectedValueWaranty = "Under Warranty";
//                    rdExpired.setChecked(false);
//                } else if (warranty.equals("Expired")) {
//                    rdExpired.setChecked(true);
//                    selectedValueWaranty = "Expired";
//                    rdUnderWarranty.setChecked(false);
//                }
//                etRemarkAT.setText(remarkAt);
//                etNtb.setText(remarkService);
//
//            }
//        }
//        catch (Exception e) {
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
//        }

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

    private void loadData() {

        String[] image = Images.split(",");
        for(String imageJob : image) {
            CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
            model.setImageUrl(imageJob);
            imgList.add(model);
        }


        captureImageAssetTrackingDetailAdapter.notifyDataSetChanged();
    }
    private void listener() {
        rl_back.setOnClickListener(view -> {
            finish();
        });

        cvPreviousInspection.setOnClickListener(view -> {
            Intent intent = new Intent(ServiceJobDetailKpiActivity.this, PreviousInspectionKpiActivity.class);
            intent.putExtra("AssetName", AssetName);
            intent.putExtra("AssetID", AssetID);
            intent.putExtra("AssetCode", AssetCode);
            intent.putExtra("ComplaintTitle", ComplaintTitle);
            intent.putExtra("Remarks", Remarks);
            intent.putExtra("CreatedDate", CreatedDate);
            intent.putExtra("ScheduledDate", ScheduledDate);
            intent.putExtra("Images", Images);
            intent.putExtra("ComplaintType", ComplaintType);
            intent.putExtra("SerialNo", SerialNo);
            intent.putExtra("ReqID", ReqID);


            startActivity(intent);
        });
    }

    @Override
    public void finishAll() {

    }

    @Override
    public void cancelData() {

    }

    @Override
    public void showImageService(int pos) {

    }

    @Override
    public void captureImage() {

    }

    @Override
    public void showImage(int pos) {

    }

    @Override
    public void deleteImage(int pos) {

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

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
}