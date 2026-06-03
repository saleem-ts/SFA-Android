package com.product.sfa.fieldservice.servicejob;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.ConsumedParts.AHPreviousInspectionConsumedPartsActivity;
import com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.PreviousInspection.AHPreviousServiceRequestImageAdapter;
import com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.RequiredParts.AHPreviousInspectionRequiredPartsActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceRequestDetailDataModel;
import com.product.sfa.fieldservice.servicerequest.servicerequestdetail.ServiceRequestDetailModel;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailServiceJobTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewRequiredPartsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobHeaderNewTableAdapter;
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

public class ServiceJobViewSummaryActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    TextView tvAssignedRotCode,tvActionDate,tvNoData,tvServiceRoute,tvActionType,tvRemarksLabel,tvAssignedToDate,tvWrkStatus,tvServiceType,tvActComments,tvWarranty,tvActNoData,tvActRemark,tvConsumedItems,tvRequiredItems,tvActivityTitle,tvAssignedDate,tvStartTime,tvEndTime;
    RecyclerView rvActionImage;
    String jobId,transaction_id,customer_id;
    RelativeLayout rlBack;
    ProgressBar progressBar;
    LinearLayoutManager layoutManager;
    private ArrayList<CaptureImageAssetTrackingArrayList> serviceRequestDetailModel = new ArrayList<>();
//    private ArrayList<ServiceRequestDetailDataModel> serviceRequestDetailModel2 = new ArrayList<>();
//    ArrayList<ServiceRequestDetailDataModel> serviceRequestDetailModel2;
    private ArrayList<ServiceRequestDetailDataModel> serviceRequestDetailModel2;


    private ArrayList<ServiceRequestDetailDataModel> serviceRequestDetailModel3 = new ArrayList<>();
    private AHPreviousServiceRequestImageAdapter previousServiceRequestImageAdapter;
    CardView cvRequiredParts,cvConsumedParts;
    private ArrayList<SalesDetailDataModel> requiredPartsList = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> consumedPartsList = new ArrayList<>();
    int consumedPartsCount,requiredPartsCount;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        InvoiceDetailServiceJobTableAdapter.init(this);
        NewRequiredPartsTableAdapter.init(this);
        ServiceJobHeaderNewTableAdapter.init(this);
        setContentView(R.layout.activity_service_job_view_summary);
        getIntentValues();
        cast();
        initValuesToViews();
        initRecyclerView();
        listener();
        getHeaderData();
        getDetailData();
    }
    public void getHeaderData() {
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

    private void getDetailData() {

        serviceRequestDetailModel2 = ServiceJobHeaderNewTableAdapter.getServiceJobHeaderData(jobId, customer_id);

        if (serviceRequestDetailModel2 != null && !serviceRequestDetailModel2.isEmpty()) {

            ServiceRequestDetailDataModel data = serviceRequestDetailModel2.get(0);

            tvWrkStatus.setText(data.getWorkingStatus());
            tvServiceType.setText(data.getSelectedValue());
            tvWarranty.setText(data.getSelectedWarranty());
            tvStartTime.setText(data.getActualStartTime());
            tvEndTime.setText(data.getActualEndTime());
        }
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("jobId")) {
            jobId = getIntent().getStringExtra("jobId");
            transaction_id = getIntent().getStringExtra("transaction_id");
            customer_id = getIntent().getStringExtra("customer_id");

        } else {
            throw new RuntimeException("No customerId has been send via intent");
        }

    }
    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        cvRequiredParts.setOnClickListener(view -> {

            Intent intent = new Intent(ServiceJobViewSummaryActivity.this, ViewSummaryRequiredPartsActivity.class);
            intent.putExtra("jobId", jobId);
            startActivity(intent);

        });

        cvConsumedParts.setOnClickListener(view -> {

//            Intent intent = new Intent(ServiceJobViewSummaryActivity.this, AHPreviousInspectionConsumedPartsActivity.class);
//            intent.putExtra("jobId", jobId);
//            startActivity(intent);
            Intent intent = new Intent(ServiceJobViewSummaryActivity.this, ViewInvoiceSJActivity.class);
            intent.putExtra("jobId", jobId);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("customer_id", customer_id);
            startActivity(intent);
        });


    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.service_job_summary));
        consumedPartsCount= InvoiceDetailServiceJobTableAdapter.getInvoiceDetailItemCount(customer_id,"");
        requiredPartsCount= NewRequiredPartsTableAdapter.getRequiredPartsCount(jobId);
        tvConsumedItems.setText(consumedPartsCount + " "+"Items consumed");
        tvRequiredItems.setText(requiredPartsCount + " "+"Items consumed");

    }
    private void initRecyclerView() {
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        rvActionImage.setLayoutManager(layoutManager);
        previousServiceRequestImageAdapter = new AHPreviousServiceRequestImageAdapter(serviceRequestDetailModel, this);
        rvActionImage.setAdapter(previousServiceRequestImageAdapter);

    }
    private void cast(){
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
        tvActionType = findViewById(R.id.tv_action_Taken_type);
        cvRequiredParts = findViewById(R.id.cv_required_parts);
        cvConsumedParts = findViewById(R.id.cv_consumed_parts);
        tvNoData = findViewById(R.id.tv_nodata);
        tvRemarksLabel = findViewById(R.id.tv_at_remark_label);
        tvActionDate = findViewById(R.id.tv_ActionTaken_date);
        tvStartTime = findViewById(R.id.tv_actual_start_time);
        tvEndTime = findViewById(R.id.tv_actual_end_time);
        progressBar = new ProgressBar(this);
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

//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }




    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetServiceJobDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)){
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceJobDetailJsonn,
                            Constants.JSON_ARRAY_RESULT);
                    tvAssignedRotCode.setText(res[0][0] + " - " + res[0][1]);
                    tvServiceRoute.setText(res[0][0] + " - " + res[0][1]);
                    tvAssignedToDate.setText(res[0][3]);
                    tvAssignedDate.setText(res[0][2]);


                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                }
            }
            break;



            case Constants.GetServiceJobInvoiceTag:
                if (response.contains(Constants.JSON_NO_DATA)) {
//                    setConsumedCount(consumedPartsList.size());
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

                        }
                    }catch (Exception e){
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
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
//                getRequiredPartDetailData();

            }
            case GetServiceJobRequiredPartsTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
//                getConsumedData();
            }
            case GetServiceJobInvoiceTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }
    }
}