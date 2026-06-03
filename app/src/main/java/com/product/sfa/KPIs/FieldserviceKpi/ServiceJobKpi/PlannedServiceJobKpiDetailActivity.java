package com.product.sfa.KPIs.FieldserviceKpi.ServiceJobKpi;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.KPIs.FieldserviceKpi.ServiceJobKpi.PreviousInspectionKpi.PreviousInspectionKpiActivity;
import com.product.sfa.KPIs.FieldserviceKpi.ServiceJobKpi.ServiceJobDetailKpi.ServiceJobDetailKpiActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.fieldservice.servicejob.previousinspection.PreviousServiceRequestImageAdapter;
import com.product.sfa.fieldservice.servicejob.previousinspection.consumedparts.PreviousInspectionConsumedPartsActivity;
import com.product.sfa.fieldservice.servicejob.previousinspection.requiredparts.PreviousInspectionRequiredPartsActivity;
import com.product.sfa.fieldservice.servicerequest.servicerequestdetail.ServiceRequestHeaderModel;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetServiceJobDetailKeys;
import static com.product.sfa.utils.volley.Constants.GetServiceJobDetailPHP;
import static com.product.sfa.utils.volley.Constants.GetServiceJobDetailTag;
import static com.product.sfa.utils.volley.Constants.GetServiceJobInvoiceKeys;
import static com.product.sfa.utils.volley.Constants.GetServiceJobInvoicePHP;
import static com.product.sfa.utils.volley.Constants.GetServiceJobInvoiceTag;
import static com.product.sfa.utils.volley.Constants.GetServiceJobRequiredPartsKeys;
import static com.product.sfa.utils.volley.Constants.GetServiceJobRequiredPartsPHP;
import static com.product.sfa.utils.volley.Constants.GetServiceJobRequiredPartsTag;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestPreviousHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestPreviousHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestPreviousHeaderTag;

public class PlannedServiceJobKpiDetailActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    TextView tvAssignedRotCode,tvServiceRoute,tvActionType,tvAssignedToDate,tvWrkStatus,tvServiceType,tvActComments,tvWarranty,tvActNoData,tvRemarksLabel,tvActRemark,tvConsumedItems,tvRequiredItems,tvActivityTitle,tvAssignedDate,tvActionDate;
    RecyclerView rvActionImage;
    TextView tvRequestDate,tvAssetName,tvCompDesc,tvServiceRequestRemark,tvNoData,tvRespondedDate,tvStatus,tvSerialNo,tvComplaintTitle,tvAssetType,tvStartTime,tvEndTime,tvEtimateStart,tvEstimateEnd;
    TextView tvDrNumber,tvJobNumber,tvOtherSt,tvCus,tvComplete,tvStatus1;
    RecyclerView rvRequestImage,rvTroubleShoot,rvServiceJovHeader;
    RelativeLayout rlBack,rlActionTaken,rlinspection;
    LinearLayout llLinDivider;
    View ablCustomerSelection;
    RecyclerView rvServiceRequestImages;
    CardView cvPreviousInspection;
    String Est_time,Act_time,duration,Act_duration,Cus_name,Cus_code,date,date1;
    String    AssetRefName,AssetID,SerialNo,ComplaintType,Remarks,CreatedDate,RespondedOn,Images,ComplaintTitle, AssetType;
    TextView  tvServiceRequestDate,tvServiceRequestItem,
            tvServiceRequestStatus,tvServiceRequestComplaint,tvServiceRequestComplaintDesc,
            tvServiceRequestComment,tvServiceRequestCommentDesc,tvServiceRequestImages,tvComplaintType;
    RelativeLayout rlAddServiceDetail;
    LinearLayoutManager layoutManager;
    CardView cvRequiredParts,cvConsumedParts;
    LinearLayout liDivider;
    private ArrayList<CaptureImageAssetTrackingArrayList> serviceRequestDetailModel = new ArrayList<>();
    private ArrayList<ServiceRequestHeaderModel> jobDetailData = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> requiredPartsList = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> consumedPartsList = new ArrayList<>();
    public ProgressBar progressBar;
    private PlannedServiceJobKpiDetailAdapter previousServiceRequestImageAdapter;
    private PlannedServiceJobKpiDetailAdapter serviceRequestDetailAdapter;
    String jobId,req_id ,Type,jobno;
    private boolean isLoopExecuted = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_planned_service_job_kpi_detail);
        cast();
        listener();
        getIntentValues();
        initValuesToViews();
        initRecyclerView();
        getDetailData();
        getDetailData1();
    }
    private void cast() {
        tvJobNumber  = findViewById(R.id.tv_open_number_request);
        tvDrNumber = findViewById(R.id.tv_request_number);
        tvOtherSt =findViewById(R.id.tv_other_request);
        tvCus=findViewById(R.id.tv_cus_code);
        tvComplete=findViewById(R.id.tv_other_completedetails);
        tvStatus1 =findViewById(R.id.tv_select_all_listing_count);
        ablCustomerSelection = findViewById(R.id.abl_customer_selection);
        rlBack = findViewById(R.id.rl_back);
        tvActivityTitle = findViewById(R.id.tv_activity_title);
        rlAddServiceDetail = findViewById(R.id.rl_add_service_detail);
        cvPreviousInspection = findViewById(R.id.cv_view_previous_inspection);
        rlinspection=findViewById(R.id.rl_inspection);
        tvComplaintType = findViewById(R.id.tv_service_request_complaint_type_desc);
        rvServiceRequestImages = findViewById(R.id.rv_service_request_images);
        llLinDivider = findViewById(R.id.ll_lin_divider);
        tvSerialNo = findViewById(R.id.tv_service_request_serial_no);
        tvComplaintTitle = findViewById(R.id.tv_service_request_complaint_title_desc);
        tvAssignedRotCode = findViewById(R.id.tv_Assigned_to_assigned_point1);
        tvAssignedToDate = findViewById(R.id.tv_service_request_date_assignedpoint2);
        tvWrkStatus = findViewById(R.id.tv_wrk_status);
        tvServiceType = findViewById(R.id.tv_service_type);
        tvActComments = findViewById(R.id.tv_comments);
        tvWarranty = findViewById(R.id.tv_warranty);
        tvActNoData = findViewById(R.id.tv_action_taken_images_nodata);
        tvActRemark = findViewById(R.id.tv_at_remark);
        tvConsumedItems = findViewById(R.id.tv_unassigned_listing);
        tvRequiredItems = findViewById(R.id.tv_required_Parts_listing);
        tvActionType = findViewById(R.id.tv_action_Taken_type);
        rvActionImage = findViewById(R.id.rv_action_taken_images);
        tvActivityTitle = findViewById(R.id.tv_activity_title);
        rlBack = findViewById(R.id.rl_back);
        tvAssignedDate = findViewById(R.id.tv_assigned_date);
        tvServiceRoute = findViewById(R.id.tv_Service_done_route);
        cvRequiredParts = findViewById(R.id.cv_required_parts);
        cvConsumedParts = findViewById(R.id.cv_consumed_parts);
        liDivider = findViewById(R.id.ll_lin_divider);
        rlActionTaken = findViewById(R.id.rl_action_taken);
        tvRemarksLabel = findViewById(R.id.tv_at_remark_label);
        tvActionDate = findViewById(R.id.tv_ActionTaken_date);
        tvStartTime = findViewById(R.id.tv_actual_start_time);
        tvEndTime = findViewById(R.id.tv_actual_end_time);
        tvEtimateStart=findViewById(R.id.tv_estimate_start_time);
        tvEstimateEnd=findViewById(R.id.tv_actual_end_time);
        progressBar = new ProgressBar(this);
    }
    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        cvPreviousInspection.setOnClickListener(view -> {
            Intent intent = new Intent(PlannedServiceJobKpiDetailActivity.this, PreviousJobListActivity.class);
            intent.putExtra("ReqID", req_id);
            intent.putExtra("jobno", jobno);
            intent.putExtra("Cus_name", Cus_name);
            intent.putExtra("Cus_code", Cus_code);
            intent.putExtra("AssetType", AssetType);
            intent.putExtra("SerialNo", SerialNo);
            intent.putExtra("est_date", Est_time);
            intent.putExtra("duration", duration);
            intent.putExtra("act_date", Act_time);
            intent.putExtra("act_duration",Act_duration);
            startActivity(intent);
        });

        cvRequiredParts.setOnClickListener(view -> {

            Intent intent = new Intent(PlannedServiceJobKpiDetailActivity.this, PreviousInspectionRequiredPartsActivity.class);
            intent.putExtra("jobId", jobId);
            startActivity(intent);
        });
        cvConsumedParts.setOnClickListener(view -> {

            Intent intent = new Intent(PlannedServiceJobKpiDetailActivity.this, PreviousInspectionConsumedPartsActivity.class);
            intent.putExtra("jobId", jobId);
            startActivity(intent);
        });


    }

    private void getIntentValues() {
        if (getIntent().hasExtra("AssetRefName")) {
            AssetRefName = getIntent().getStringExtra("AssetRefName");
            AssetID = getIntent().getStringExtra("AssetID");
            AssetType = getIntent().getStringExtra("AssetType");
            SerialNo = getIntent().getStringExtra("SerialNo");
            ComplaintTitle = getIntent().getStringExtra("ComplaintTitle");
            ComplaintType = getIntent().getStringExtra("ComplaintType");
            Remarks = getIntent().getStringExtra("Remarks");
            CreatedDate = getIntent().getStringExtra("CreatedDate");
            RespondedOn = getIntent().getStringExtra("RespondedOn");
            Images = getIntent().getStringExtra("Images");
            jobId = getIntent().getStringExtra("JobID");
            req_id = getIntent().getStringExtra("ReqID");
            Type = getIntent().getStringExtra("Type");
            Est_time=getIntent().getStringExtra("EstimateStarttime");
            Act_time=getIntent().getStringExtra("ActualStarttime");
            duration=getIntent().getStringExtra("Duration");
            Act_duration=getIntent().getStringExtra("ActualDuration");
            Cus_name=getIntent().getStringExtra("Cus_name");
            Cus_code=getIntent().getStringExtra("Cus_code");
            jobno=getIntent().getStringExtra("JobNumber");

            DateTimeModel model2 = new DateTimeModel();
            model2.setValue(Est_time);
            model2.setFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM1);
            model2.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM);
        date = DateTimeUtils.parseTwoDateFormats(model2);
            DateTimeModel model3 = new DateTimeModel();
            model3.setValue(Act_time);
            model3.setFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM1);
            model3.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM);
          date1 = DateTimeUtils.parseTwoDateFormats(model2);


        } else {
            throw new RuntimeException("No troubleshoot_id has been send via intent");
        }

    }
    public void getDetailData1() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetServiceRequestPreviousHeaderPHP)
                    .setListener(this)
                    .setKeys(GetServiceRequestPreviousHeaderKeys)
                    .setValues(new String[]{req_id})
                    .setTag(GetServiceRequestPreviousHeaderTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }
    private void initValuesToViews(){
        tvActivityTitle.setText(getResources().getString(R.string.planned_serive_jobs_detail));
//        tvServiceRequestDate.setText(CreatedDate);
//        tvAssetType.setText(AssetType);
//        tvSerialNo.setText(SerialNo);
        tvJobNumber.setText(jobno);
        tvDrNumber.setText(SerialNo+ " - " + AssetType);
       tvCus.setText(Cus_code+ " " + Cus_name);
       tvOtherSt.setText(R.string.exp_colon+date+" | "+duration);
          tvComplete.setText(R.string.act_colon+date1+" |"+Act_duration);
       tvStatus1.setText(Type);
        tvComplaintType.setText(ComplaintType);

        tvComplaintTitle.setText(ComplaintTitle);
        if (Type.equals("Pending")) {
            rlinspection.setVisibility(View.GONE);
            tvComplete.setVisibility(View.GONE);// Hide the RelativeLayout
        } else {
           rlinspection.setVisibility(View.VISIBLE); // Make sure it's visible if condition is not 'completed'
            tvComplete.setVisibility(View.VISIBLE);
        }








    }
    private void initRecyclerView() {

        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        rvServiceRequestImages.setLayoutManager(layoutManager);
        serviceRequestDetailAdapter = new PlannedServiceJobKpiDetailAdapter(serviceRequestDetailModel, this);
        rvServiceRequestImages.setAdapter(serviceRequestDetailAdapter);

        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        rvActionImage.setLayoutManager(layoutManager);
        previousServiceRequestImageAdapter = new PlannedServiceJobKpiDetailAdapter(serviceRequestDetailModel, this);
        rvActionImage.setAdapter(previousServiceRequestImageAdapter);



    }

    public void getRequiredPartDetailData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetServiceJobRequiredPartsPHP)
                    .setListener(this)
                    .setKeys(GetServiceJobRequiredPartsKeys)
                    .setValues(new String[]{jobId})
                    .setTag(GetServiceJobRequiredPartsTag)
                    .setLogfile(true)
                    .start();

        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    public void getDetailData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetServiceJobDetailPHP)
                    .setListener(this)
                    .setKeys(GetServiceJobDetailKeys)
                    .setValues(new String[]{jobId})
                    .setTag(GetServiceJobDetailTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }
    public void getConsumedData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetServiceJobInvoicePHP)
                    .setListener(this)
                    .setKeys(GetServiceJobInvoiceKeys)
                    .setValues(new String[]{jobId})
                    .setTag(GetServiceJobInvoiceTag)
                    .setLogfile(true)
                    .start();

        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }
    private void setRequiredCount(int count) {
        tvRequiredItems.setText(count + " "+"Items required");
    }

    private void setConsumedCount(int count) {
        tvConsumedItems.setText(count + " "+"Items consumed");
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        switch (String.valueOf(tag)) {
            case GetServiceJobDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    getRequiredPartDetailData();
                } else {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
//                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceJobDetailJsonn,
                                Constants.JSON_ARRAY_RESULT);
//                        tvServiceRoute.setText(res[0][0] + " - " + res[0][1]);

                        for (String[] re : res) {
                            String JobHeaderJson = "{\"JobDetails\":" + re[11] + "}";
                            String[][] resNew = CustomVolleyRequest.returnResponse(JobHeaderJson, Constants.GetServiceJobDetailACTJson,
                                    Constants.JSON_ARRAY_JOBDETAIL);
                            for (int j = 0; j < resNew.length; j++) {
                                if (resNew[j][0].equals("Working Status")) {
                                    tvWrkStatus.setText(resNew[j][1]);
                                } else if (resNew[j][0].equals("Service Type")) {
                                    tvServiceType.setText(resNew[j][1]);
                                    tvActComments.setText(resNew[j][3]);
                                } else if (resNew[j][0].equals("Warranty")) {
                                    tvWarranty.setText(resNew[j][1]);
                                } else if (resNew[j][0].equals("Attach Images")) {
                                    if (resNew[j][1].equals("")) {
                                        tvActNoData.setVisibility(View.VISIBLE);
                                    } else {
                                        tvActNoData.setVisibility(View.GONE);
                                        serviceRequestDetailModel.clear();
                                        String[] imageUrlJob = resNew[j][1].split(",");

                                        for (String imageJob : imageUrlJob) {
                                            CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                                            model.setImageUrl(imageJob.trim());
                                            serviceRequestDetailModel.add(model);
                                        }

                                        previousServiceRequestImageAdapter.notifyDataSetChanged();
                                    }
                                } else if (resNew[j][0].equals("Remarks")) {
                                    if (resNew[j][1].equals("")) {
                                        tvRemarksLabel.setVisibility(View.GONE);
                                        tvActRemark.setVisibility(View.GONE);
                                    } else {
                                        tvRemarksLabel.setVisibility(View.VISIBLE);
                                        tvActRemark.setVisibility(View.VISIBLE);
                                        tvActRemark.setText(resNew[j][1]);
                                    }
                                }
                            }
                        }
                        getRequiredPartDetailData();

//                  } catch (Exception e) {
//                        showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//
//                    }

                }
            }
            break;
            case Constants.GetServiceJobRequiredPartsTag:
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    setRequiredCount(requiredPartsList.size());
                    getConsumedData();

                } else {

                    try {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }

                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceJobRequiredPartsJson,
                                Constants.JSON_ARRAY_RESULT);
                        requiredPartsList.clear();
                        if (res.length > 0) {
                            for (int i = 0; i < res.length; i++) {
                                SalesDetailDataModel model = new SalesDetailDataModel();

                                requiredPartsList.add(model);
                            }
                            setRequiredCount(requiredPartsList.size());
                        }
                        getConsumedData();
                    } catch (Exception e) {
                        showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
                    }
                }
                break;

            case Constants.GetServiceJobInvoiceTag:
                if (response.contains(Constants.JSON_NO_DATA)) {
                    setConsumedCount(consumedPartsList.size());
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceJobInvoiceJson,
                                Constants.JSON_ARRAY_RESULT);

                        for (String[] re : res) {
                            String JobHeaderJson = "{\"ItemData\":" + re[5] + "}";
                            String[][] resNew = CustomVolleyRequest.returnResponse(JobHeaderJson, Constants.GetServiceJobInvoiceItemsJson,
                                    Constants.JSON_ARRAY_ITEM);
                            consumedPartsList.clear();
                            for (int j = 0; j < resNew.length; j++) {
                                SalesDetailDataModel model = new SalesDetailDataModel();
                                consumedPartsList.add(model);

                            }
                            setConsumedCount(consumedPartsList.size());

                        }
                    } catch (Exception e) {
                        showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
                    }
                }
                break;
            case GetServiceRequestPreviousHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceRequestPreviousHeaderJson,
                            Constants.JSON_ARRAY_RESULT);

                        if (!(res[0][4].equals(""))) {
                            serviceRequestDetailModel.clear();
                            if (res.length > 0) {
                                String[] imageUrlJob = res[0][4].split(",");

                                for (String imageJob : imageUrlJob) {
                                    CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                                    model.setImageUrl(imageJob.trim());
                                    serviceRequestDetailModel.add(model);
                                }

                                serviceRequestDetailAdapter.notifyDataSetChanged();
                            }
                        }


                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }


                    }
                }
                break;
            }

        }


    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case GetServiceJobDetailTag: {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
                getRequiredPartDetailData();

            }

            case GetServiceJobRequiredPartsTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
                getConsumedData();
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
            case GetServiceJobInvoiceTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

            }
        }

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
}