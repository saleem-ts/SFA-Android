package com.product.sfa.KPIs.FieldserviceKpi.ServiceJobKpi.PreviousInspectionKpi.PreviousInspectionDetailKpi;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.fieldservice.servicejob.previousinspection.PreviousServiceRequestImageAdapter;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetRequiredPartsKeys;
import static com.product.sfa.utils.volley.Constants.GetRequiredPartsPHP;
import static com.product.sfa.utils.volley.Constants.GetRequiredPartsTag;

import static com.product.sfa.utils.volley.Constants.ServiceJobDetailsKeys;
import static com.product.sfa.utils.volley.Constants.ServiceJobDetailsPHP;
import static com.product.sfa.utils.volley.Constants.ServiceJobDetailsTag;
import static com.product.sfa.utils.volley.Constants.ServiceJobInvoiceKeys;
import static com.product.sfa.utils.volley.Constants.ServiceJobInvoicePHP;
import static com.product.sfa.utils.volley.Constants.ServiceJobInvoiceTag;

public class PreviousInspectionDetailKpiActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    TextView tvAssignedRotCode,tvActionDate,tvNoData,tvServiceRoute,tvActionType,tvRemarksLabel,tvAssignedToDate,tvWrkStatus,tvServiceType,tvActComments,tvWarranty,tvActNoData,tvActRemark,tvConsumedItems,tvRequiredItems,tvActivityTitle,tvAssignedDate;
    RecyclerView rvActionImage;
    String jobId;
    RelativeLayout rlBack;
    ProgressBar progressBar;
    LinearLayoutManager layoutManager;
    private ArrayList<CaptureImageAssetTrackingArrayList> serviceRequestDetailModel = new ArrayList<>();
    private PreviousServiceRequestImageAdapter previousServiceRequestImageAdapter;
    CardView cvRequiredParts,cvConsumedParts;
    private ArrayList<SalesDetailDataModel> requiredPartsList = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> consumedPartsList = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_previous_inspection_detail_kpi);
        cast();
        initValuesToViews();
        initRecyclerView();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("jobId")) {
            jobId = getIntent().getStringExtra("jobId");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.previous_inspections));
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
        progressBar = new ProgressBar(this);
    }
    public void getDetailData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + ServiceJobDetailsPHP)
                    .setListener(this)
                    .setKeys(ServiceJobDetailsKeys)
                    .setValues(new String[]{jobId})
                    .setTag(ServiceJobDetailsTag)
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
                    .setUrl(URLNEW + GetRequiredPartsPHP)
                    .setListener(this)
                    .setKeys(GetRequiredPartsKeys)
                    .setValues(new String[]{jobId})
                    .setTag(GetRequiredPartsTag)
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
                    .setUrl(URLNEW + ServiceJobInvoicePHP)
                    .setListener(this)
                    .setKeys(ServiceJobInvoiceKeys)
                    .setValues(new String[]{jobId})
                    .setTag(ServiceJobInvoiceTag)
                    .setLogfile(true)
                    .start();

        } else {

//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }


    private void setRequiredCount(int count) {
        tvRequiredItems.setText(count + " "+"Items required");
    }

    private void setConsumedCount(int count) {
        tvConsumedItems.setText(count + " "+"Items consumed");
    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        switch (String.valueOf(tag)) {
            case ServiceJobDetailsTag: {
                if (response.contains(Constants.JSON_NO_DATA)){
                    getRequiredPartDetailData();
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceJobDetailJsonn,
                            Constants.JSON_ARRAY_RESULT);
                    tvAssignedRotCode.setText(res[0][0] + " - " + res[0][1]);
                    tvServiceRoute.setText(res[0][0] + " - " + res[0][1]);
                    tvAssignedToDate.setText(res[0][3]);
                    tvAssignedDate.setText(res[0][2]);
                    tvActionType.setText(res[0][4]);
                    tvActionDate.setText(res[0][5]);


                    for (String[] re : res) {
                        String JobHeaderJson = "{\"JobDetails\":" + re[7] + "}";
                        String[][] resNew = CustomVolleyRequest.returnResponse(JobHeaderJson, Constants.GetServiceJobDetailACTJson,
                                Constants.JSON_ARRAY_JOBDETAIL);
                        for (int j = 0; j < resNew.length; j++) {
                            if(resNew[j][0].equals("Working Status")) {
                                tvWrkStatus.setText(resNew[j][1]);
                            }else if(resNew[j][0].equals("Service Type")){
                                tvServiceType.setText(resNew[j][1]);
                                tvActComments.setText(resNew[j][3]);
                            }else if(resNew[j][0].equals("Warranty")){
                                tvWarranty.setText(resNew[j][1]);
                            }else if (resNew[j][0].equals("Attach Images")) {
                                if(resNew[j][1].equals("")){
                                    tvActNoData.setVisibility(View.VISIBLE);
                                }else {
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
                            }else if(resNew[j][0].equals("Remarks")){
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

//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
                    getRequiredPartDetailData();

                }
            }
            break;

            case Constants.GetRequiredPartsTag:
                if (response.contains(Constants.JSON_NO_DATA)) {
                    getConsumedData();
                    setRequiredCount(requiredPartsList.size());
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }

                } else {
                    try {
//                        if (progressBar.isShowing()) {
//                            progressBar.dismiss();
//                        }
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetRequiredPartsJson,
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
                        showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
                    }
                }
                break;

            case Constants.ServiceJobInvoiceTag:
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

                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.ServiceJobInvoiceJson,
                                Constants.JSON_ARRAY_RESULT);

                        for (String[] re : res) {
                            String JobHeaderJson = "{\"ItemData\":" + re[3] + "}";
                            String[][] resNew = CustomVolleyRequest.returnResponse(JobHeaderJson, Constants.ServiceJobInvoiceItemsJson,
                                    Constants.JSON_ARRAY_ITEM);
                            consumedPartsList.clear();
                            for (int j = 0; j < resNew.length; j++) {
                                SalesDetailDataModel model = new SalesDetailDataModel();

                                consumedPartsList.add(model);


                            }
                            setConsumedCount(consumedPartsList.size());

                        }
                    }catch (Exception e){
                        showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
                    }
                }
                break;



        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
}