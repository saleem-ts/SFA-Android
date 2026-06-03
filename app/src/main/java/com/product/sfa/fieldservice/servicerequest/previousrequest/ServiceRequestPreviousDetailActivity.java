package com.product.sfa.fieldservice.servicerequest.previousrequest;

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

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.fieldservice.servicejob.previousinspection.PreviousServiceRequestImageAdapter;
import com.product.sfa.fieldservice.servicejob.previousinspection.consumedparts.PreviousInspectionConsumedPartsActivity;
import com.product.sfa.fieldservice.servicejob.previousinspection.requiredparts.PreviousInspectionRequiredPartsActivity;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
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

public class ServiceRequestPreviousDetailActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    TextView tvAssignedRotCode,tvServiceRoute,tvActionType,tvAssignedToDate,tvWrkStatus,tvServiceType,tvActComments,tvWarranty,tvActNoData,tvRemarksLabel,tvActRemark,tvConsumedItems,tvRequiredItems,tvActivityTitle,tvAssignedDate,tvActionDate,tvStartTime,tvEndTime,tvEstimateStart,tvEstimateEnd;
    RecyclerView rvActionImage;
    TextView   tv_service_date,tv_Act_date,  tv_Customer,tv_asset_unique_id,tv_asset_serial_number;

    String jobId,statuss,Asset,Act,Exp,Cus,reqCode;
    RelativeLayout rlBack,rlActionTaken;
    ProgressBar progressBar;
    private LogFile logFile;

    LinearLayoutManager layoutManager;
    private ArrayList<CaptureImageAssetTrackingArrayList> serviceRequestDetailModel = new ArrayList<>();
    private PreviousServiceRequestImageAdapter previousServiceRequestImageAdapter;
    CardView cvRequiredParts,cvConsumedParts;
    LinearLayout liDivider;

    private ArrayList<SalesDetailDataModel> requiredPartsList = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> consumedPartsList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_request_previous_detail);
        getIntentValues();
        cast();
        initValuesToViews();
        initRecyclerView();
        listener();
        getDetailData();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("jobId")) {
            jobId = getIntent().getStringExtra("jobId");
            statuss = getIntent().getStringExtra("statuss");
            Asset = getIntent().getStringExtra("Asset");
            Act = getIntent().getStringExtra("Act");
            Exp = getIntent().getStringExtra("Exp");
            Cus = getIntent().getStringExtra("Cus");
            reqCode = getIntent().getStringExtra("reqCode");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }
    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        cvRequiredParts.setOnClickListener(view -> {

            Intent intent = new Intent(ServiceRequestPreviousDetailActivity.this, PreviousInspectionRequiredPartsActivity.class);
            intent.putExtra("jobId", jobId);
            startActivity(intent);
        });
        cvConsumedParts.setOnClickListener(view -> {

            Intent intent = new Intent(ServiceRequestPreviousDetailActivity.this, PreviousInspectionConsumedPartsActivity.class);
            intent.putExtra("jobId", jobId);
            startActivity(intent);
        });


    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.service_request_detail));
        tv_asset_unique_id.setText(reqCode);
        tv_asset_serial_number.setText(Asset);
        tv_Customer.setText(Cus);
        tv_service_date.setText(Exp);
        if (tv_Act_date != null && "Act : |".equals(Act)) {
            tv_Act_date.setVisibility(View.GONE);
        }
        tv_Act_date.setText(Act);

        if(statuss.equals("OP")){
            liDivider.setVisibility(View.GONE);
            rlActionTaken.setVisibility(View.GONE);
        }else {
            liDivider.setVisibility(View.VISIBLE);
            rlActionTaken.setVisibility(View.VISIBLE);
        }
    }
    private void initRecyclerView() {
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        rvActionImage.setLayoutManager(layoutManager);
        previousServiceRequestImageAdapter = new PreviousServiceRequestImageAdapter(serviceRequestDetailModel, this);
        rvActionImage.setAdapter(previousServiceRequestImageAdapter);

    }
    private void cast(){
        tvAssignedRotCode = findViewById(R.id.tv_Assigned_to_assigned_point1);
        tvAssignedToDate = findViewById(R.id.tv_service_request_date_assignedpoint2);
        tvWrkStatus = findViewById(R.id.tv_wrk_status);
        tvServiceType = findViewById(R.id.tv_service_type);
        tvActComments = findViewById(R.id.tv_comments);
        tvWarranty = findViewById(R.id.tv_warranty);
        tv_asset_unique_id = findViewById(R.id.tv_asset_unique_id);
        tv_asset_serial_number = findViewById(R.id.tv_asset_serial_number);
        tv_Customer = findViewById(R.id.tv_Customer);
        tv_service_date = findViewById(R.id.tv_service_date);
        tv_Act_date = findViewById(R.id.tv_Act_date);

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
        tvEstimateStart=findViewById(R.id.tv_estimate_start_time);
        tvEstimateEnd=findViewById(R.id.tv_estimate_end_time);
        progressBar = new ProgressBar(this);
        logFile = new LogFile(this);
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


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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

    public void getConsumedData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
//            progressBar.setCancelable(false);
//            progressBar.show();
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
//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    private void setRequiredCount(int count) {
        tvRequiredItems.setText(count + " "+getResources().getString(R.string.items_required));
    }

    private void setConsumedCount(int count) {
        tvConsumedItems.setText(count + " "+getResources().getString(R.string.items_consumed));
    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetServiceJobDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)){
                    getRequiredPartDetailData();

//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }

                } else {
                    try {

                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceJobDetailJsonn,
                                Constants.JSON_ARRAY_RESULT);
                        tvAssignedRotCode.setText(res[0][0] + " - " + res[0][1]);
                        tvServiceRoute.setText(res[0][0] + " - " + res[0][1]);
                        tvAssignedToDate.setText(res[0][3]);
                        tvAssignedDate.setText(res[0][2]);
                        tvActionType.setText(res[0][4]);
                        tvActionDate.setText(res[0][5]);
                        tvStartTime.setText(res[0][7]);
                        tvEndTime.setText(res[0][8]);
                        tvEstimateStart.setText(res[0][9]);
                        tvEstimateEnd.setText(res[0][10]);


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
                                    if(resNew[j][1].equals("")){
                                        tvRemarksLabel.setVisibility(View.GONE);
                                        tvActRemark.setVisibility(View.GONE);
                                    }else {
                                        tvRemarksLabel.setVisibility(View.VISIBLE);
                                        tvActRemark.setVisibility(View.VISIBLE);
                                        tvActRemark.setText(resNew[j][1]);
                                    }
                                }
                            }
                        }
                        getRequiredPartDetailData();

//                        if (progressBar.isShowing()) {
//                            progressBar.dismiss();
//                        }
                    }catch (Exception e){
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetServiceJobDetailPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }


                    }


                }
            }
            break;

            case Constants.GetServiceJobRequiredPartsTag:
                if (response.contains(Constants.JSON_NO_DATA)) {
                    setRequiredCount(requiredPartsList.size());
                    getConsumedData();
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }

                } else {
                    try {
//                        if (progressBar.isShowing()) {
//                            progressBar.dismiss();
//                        }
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
                    }catch (Exception e){
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetServiceJobRequiredPartsPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }


                    }
                }
                break;

            case Constants.GetServiceJobInvoiceTag:
                if (response.contains(Constants.JSON_NO_DATA)) {
                    setConsumedCount(consumedPartsList.size());
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }

                } else {
                    try {
                        if (progressBar.isShowing()&& !isFinishing()) {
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
                    }catch (Exception e){
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetServiceJobInvoicePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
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
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
                getRequiredPartDetailData();
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.GetServiceJobDetailPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }

            }

            case GetServiceJobRequiredPartsTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
                getConsumedData();
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.GetServiceJobRequiredPartsPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }

            }
            case GetServiceJobInvoiceTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.GetServiceJobInvoicePHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }


            }
        }
    }
}