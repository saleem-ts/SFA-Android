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

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.fieldservice.servicejob.previousinspection.consumedparts.PreviousInspectionConsumedPartsActivity;
import com.product.sfa.fieldservice.servicejob.previousinspection.requiredparts.PreviousInspectionRequiredPartsActivity;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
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

public class PreviousJobListDetailActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    TextView tvActionType,tvWrkStatus,tvServiceType,tvActComments,tvWarranty,tvActNoData,tvRemarksLabel,tvActRemark,tvConsumedItems,tvRequiredItems,tvActivityTitle,tvServicefield;
    RecyclerView rvActionImage;
    RelativeLayout rlBack;
    View ablCustomerSelection;
    LinearLayoutManager layoutManager;
    String jobid,jobno,req_id;
    TextView tvDrNumber,tvJobNumber,tvOtherSt,tvCus,tvComplete,tvStatus1;
    private ArrayList<CaptureImageAssetTrackingArrayList> serviceRequestDetailModel = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> requiredPartsList = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> consumedPartsList = new ArrayList<>();
    CardView cvRequiredParts,cvConsumedParts;
    public ProgressBar progressBar;
    String sno,asset,est_date,act_date,act_duration,duration;

    private boolean isLoopExecuted = false;
    private PlannedServiceJobKpiDetailAdapter previousServiceRequestImageAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_previous_job_list_detail2);
        cast();
        getintentvalues();
        initvaluestoviews();
        getDetailData();
        initRecyclerView();
        listerners();

    }
    private  void getintentvalues(){

        req_id = getIntent().getStringExtra("ReqID");
        jobid = getIntent().getStringExtra("JobID");
        jobno = getIntent().getStringExtra("JobNumber");
       sno = getIntent().getStringExtra("serialno");
        asset = getIntent().getStringExtra("AssetType");
        est_date = getIntent().getStringExtra("est_date");
       duration = getIntent().getStringExtra("duration");
        act_date = getIntent().getStringExtra("act_date");
        act_duration= getIntent().getStringExtra("act_duration");



    }
    private void initvaluestoviews(){
        tvActivityTitle.setText(jobno);
        tvJobNumber.setText(jobno);
        tvDrNumber.setText(sno+" - "+asset);
        tvOtherSt.setText(R.string.exp_colon+est_date+"|"+duration);
        tvComplete.setText(R.string.act_colon+act_date+"|"+act_duration);
    }
    private void listerners(){
        rlBack.setOnClickListener(view -> {
            finish();
        });
        cvRequiredParts.setOnClickListener(view -> {

            Intent intent = new Intent(PreviousJobListDetailActivity.this, PreviousInspectionRequiredPartsActivity.class);
            intent.putExtra("jobId", jobid);
            startActivity(intent);
        });
        cvConsumedParts.setOnClickListener(view -> {

            Intent intent = new Intent(PreviousJobListDetailActivity.this, PreviousInspectionConsumedPartsActivity.class);
            intent.putExtra("jobId", jobid);
            startActivity(intent);
        });

    }
    private void cast() {
        tvServicefield=findViewById(R.id.tv_servicejob);
        tvJobNumber  = findViewById(R.id.tv_open_number_request);
        tvDrNumber = findViewById(R.id.tv_request_number);
        tvOtherSt =findViewById(R.id.tv_other_request);
        tvCus=findViewById(R.id.tv_cus_code);
        tvComplete=findViewById(R.id.tv_other_completedetails);

        ablCustomerSelection = findViewById(R.id.abl_customer_selection);
        rlBack = findViewById(R.id.rl_back);
        tvActivityTitle = findViewById(R.id.tv_activity_title);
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
        cvRequiredParts = findViewById(R.id.cv_required_parts);
        cvConsumedParts = findViewById(R.id.cv_consumed_parts);
        rlBack = findViewById(R.id.rl_back);
        tvConsumedItems = findViewById(R.id.tv_unassigned_listing);
        tvRequiredItems = findViewById(R.id.tv_required_Parts_listing);
        tvActionType = findViewById(R.id.tv_action_Taken_type);
        progressBar = new ProgressBar(this);


    }
    private void initRecyclerView() {

        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        rvActionImage.setLayoutManager(layoutManager);
        previousServiceRequestImageAdapter = new PlannedServiceJobKpiDetailAdapter(serviceRequestDetailModel, this);
        rvActionImage.setAdapter(previousServiceRequestImageAdapter);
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
                    .setValues(new String[]{jobid})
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
    public void getRequiredPartDetailData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetServiceJobRequiredPartsPHP)
                    .setListener(this)
                    .setKeys(GetServiceJobRequiredPartsKeys)
                    .setValues(new String[]{jobid})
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
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetServiceJobInvoicePHP)
                    .setListener(this)
                    .setKeys(GetServiceJobInvoiceKeys)
                    .setValues(new String[]{jobid})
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
                    getRequiredPartDetailData();
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceJobDetailJsonn,
                                Constants.JSON_ARRAY_RESULT);
                        tvServicefield.setText("Service Done By:"+res[0][0] + " - " + res[0][1]);
//                        tvAssignedRotCode.setText(res[0][0] + " - " + res[0][1]);
//                        tvServiceRoute.setText(res[0][0] + " - " + res[0][1]);
//                        tvAssignedToDate.setText(res[0][3]);
//                        tvAssignedDate.setText(res[0][2]);
//                        tvActionType.setText(res[0][4]);
//                        tvActionDate.setText(res[0][5]);
//                        tvStartTime.setText(res[0][7]);
//                        tvEndTime.setText(res[0][8]);
//                        tvEtimateStart.setText(res[0][9]);
//                        tvEstimateEnd.setText(res[0][10]);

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
                                }
//                                else if (resNew[j][0].equals("Remarks")) {
//                                    if (resNew[j][1].equals("")) {
//                                        tvRemarksLabel.setVisibility(View.GONE);
//                                        tvActRemark.setVisibility(View.GONE);
//                                    } else {
//                                        tvRemarksLabel.setVisibility(View.VISIBLE);
//                                        tvActRemark.setVisibility(View.VISIBLE);
//                                        tvActRemark.setText(resNew[j][1]);
//                                    }
//                                }
                            }
                        }
                        getRequiredPartDetailData();

                    } catch (Exception e) {
                        showAlertDialog("Alert", String.valueOf(e), "OK", "", "");

                    }

                }
            }
            break;
            case Constants.GetServiceJobRequiredPartsTag:
                if (response.contains(Constants.JSON_NO_DATA)) {
                    setRequiredCount(requiredPartsList.size());
                    getConsumedData();

                } else {
                    try {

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
        }


    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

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