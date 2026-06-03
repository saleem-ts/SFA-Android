package com.product.sfa.actionhistory.FieldServiceActionHistory.AHServiceRequest.PreviousServiceRequest;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.PreviousInspection.AHPreviousRequestTroubleshootAdapter;
import com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.PreviousInspection.AHPreviousServiceRequestImageAdapter;
import com.product.sfa.fieldservice.servicerequest.servicerequestdetail.ServiceRequestHeaderModel;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestPreviousHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestPreviousHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestPreviousHeaderTag;

public class AHPreviousServiceRequestActivity extends AppCompatActivity  implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    TextView tvRequestDate,tvAssetName,tvCompDesc,tvServiceRequestRemark,tvNoData,tvRespondedDate,tvActivityTitle,tvStatus,tvSerialNo,tvComplaintTitle;
    RecyclerView rvRequestImage,rvTroubleShoot,rvServiceJovHeader;
    RelativeLayout rlTroubleshoot,rlBack,rlServiceJob;
    LinearLayout llLinDivider;
    private AHPreviousServiceRequestImageAdapter previousServiceRequestImageAdapter;
    private AHPreviousRequestTroubleshootAdapter previousRequestTroubleshootAdapter;
    private AHPreviousServiceRequestAdapter previousInspectionHeaderAdapter;
    LinearLayoutManager layoutManager;
    private ArrayList<CaptureImageAssetTrackingArrayList> serviceRequestDetailModel = new ArrayList<>();
    private ArrayList<CaptureImageAssetTrackingArrayList> troubleShootData = new ArrayList<>();
    private ArrayList<ServiceRequestHeaderModel> jobDetailData = new ArrayList<>();
    public ProgressBar progressBar;
    String req_id;
    private boolean isLoopExecuted = false;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_a_h_previous_service_request);
            getIntentValues();
            cast();
            initValuesToViews();
            initRecyclerView();
            getDetailData();
            listener();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("req_id")) {
            req_id = getIntent().getStringExtra("req_id");

        } else {
            throw new RuntimeException("No customerId has been send via intent");
        }

    }

    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });

    }
    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.AH_Service_Request_detail);
    }

    private void cast(){
        tvRequestDate = findViewById(R.id.tv_service_request_date);
        tvAssetName = findViewById(R.id.tv_service_request_item);
        tvCompDesc = findViewById(R.id.tv_service_request_complaint_desc);
        tvServiceRequestRemark = findViewById(R.id.tv_service_request_comments_desc);
        tvNoData = findViewById(R.id.tv_nodata);
        tvRespondedDate = findViewById(R.id.tv_responded_date);
        rvRequestImage = findViewById(R.id.rv_service_request_images);
        rlTroubleshoot = findViewById(R.id.rl_troubleshoot);
        llLinDivider = findViewById(R.id.ll_lin_divider);
        tvActivityTitle = findViewById(R.id.tv_activity_title);
        rlServiceJob = findViewById(R.id.rl_service_job);
        rlBack = findViewById(R.id.rl_back);
        tvStatus = findViewById(R.id.tv_service_request_status);
        tvSerialNo = findViewById(R.id.tv_service_serial_number);
        tvComplaintTitle = findViewById(R.id.tv_service_request_complaint_title_desc);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);


    }

    private void initRecyclerView() {
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        rvRequestImage.setLayoutManager(layoutManager);
        previousServiceRequestImageAdapter = new AHPreviousServiceRequestImageAdapter(serviceRequestDetailModel, this);
        rvRequestImage.setAdapter(previousServiceRequestImageAdapter);

        rvTroubleShoot = findViewById(R.id.rv_troubleshoot);
        rvTroubleShoot.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        previousRequestTroubleshootAdapter = new AHPreviousRequestTroubleshootAdapter(this, troubleShootData);
        rvTroubleShoot.setAdapter(previousRequestTroubleshootAdapter);

        rvServiceJovHeader = findViewById(R.id.rv_service_jobs);
        rvServiceJovHeader.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        previousInspectionHeaderAdapter = new AHPreviousServiceRequestAdapter(jobDetailData,this);
        rvServiceJovHeader.setAdapter(previousInspectionHeaderAdapter);

    }

    public void getDetailData() {
        try{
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
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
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

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetServiceRequestPreviousHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    llLinDivider.setVisibility(View.GONE);
                    rlTroubleshoot.setVisibility(View.GONE);

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceRequestPreviousHeaderJson,
                            Constants.JSON_ARRAY_RESULT);
                    if ((res[0][5]).equals("")) {
                        llLinDivider.setVisibility(View.GONE);
                        rlTroubleshoot.setVisibility(View.GONE);
                    }
                    else if (!(res[0][5]).equals("")) {
                        llLinDivider.setVisibility(View.VISIBLE);
                        rlTroubleshoot.setVisibility(View.VISIBLE);
                    }


                    if(res[0][7].equals("AS")){
                        tvStatus.setText(getResources().getString(R.string.Assigned)
                        );
                    }else if(res[0][7].equals("AT")){
                        tvStatus.setText(getResources().getString(R.string.Action_Taken)
                        );
                    }else if(res[0][7].equals("RP")){
                        tvStatus.setText(getResources().getString(R.string.Responded)
                        );
                    }else if(res[0][7].equals("OP")){
                        tvStatus.setText(getResources().getString(R.string.open)
                        );
                        rlServiceJob.setVisibility(View.GONE);
                        rlServiceJob.setVisibility(View.GONE);
                        llLinDivider.setVisibility(View.GONE);
                        rlTroubleshoot.setVisibility(View.GONE);
                    }
                    tvRequestDate.setText(res[0][1]);

                    if (languageManager.getLang().equals("en")) {
                        tvAssetName.setText(res[0][0]);
                        tvComplaintTitle.setText(res[0][2]);
                        tvCompDesc.setText(res[0][9]);
                    }else{
                        tvAssetName.setText(res[0][16]);
                        tvComplaintTitle.setText(res[0][14]);
                        tvCompDesc.setText(res[0][17]);
                    }
                    tvServiceRequestRemark.setText(res[0][3]);
                    tvRespondedDate.setText(res[0][6]);
                    tvSerialNo.setText(res[0][8]);




                    if (!isLoopExecuted) {
                        troubleShootData.clear();
                        if (res.length > 0) {
                            String[] troubleshootNames = res[0][5].split(",");
                            for (String troubleshootName : troubleshootNames) {
                                CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                                model.setTroubleshootName(troubleshootName.trim());
                                troubleShootData.add(model);
                            }
                            previousRequestTroubleshootAdapter.notifyDataSetChanged();

                            isLoopExecuted = true;
                        }
                    }

                    if(res[0][4].equals("")){
                        tvNoData.setVisibility(View.VISIBLE);
                    }else {
                        tvNoData.setVisibility(View.GONE);

                        serviceRequestDetailModel.clear();
                        if (res.length > 0) {
                            String[] imageUrlJob = res[0][4].split(",");

                            for (String imageJob : imageUrlJob) {
                                CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                                model.setImageUrl(imageJob.trim());
                                serviceRequestDetailModel.add(model);
                            }

                            previousServiceRequestImageAdapter.notifyDataSetChanged();
                        }
                    }



                    for (String[] re : res) {
                        String JobHeaderJson = "{\"JobHeader\":" + re[13] + "}";
                        jobDetailData.clear();
                        String[][] resNew = CustomVolleyRequest.returnResponse(JobHeaderJson, Constants.GetServiceRequesttPreviousHeaderJson,
                                Constants.JSON_ARRAY_JOB);
                        if (resNew.length > 0) {
                            rlServiceJob.setVisibility(View.VISIBLE);

                            for (int j = 0; j < resNew.length; j++) {

                                ServiceRequestHeaderModel model1 = new ServiceRequestHeaderModel();
                                model1.setReqCode(resNew[j][1]);
                                model1.setAsset_code(resNew[j][2]);
                                model1.setDate(resNew[j][3]);
                                model1.setServiceJobId(resNew[j][0]);
                                model1.setDuration(resNew[j][6]);
                                model1.setEstimateStartTime(resNew[j][7]);
                                model1.setEstimateEndTime(resNew[j][8]);
                                model1.setActualStartTime(resNew[j][9]);
                                model1.setActualEndTime(resNew[j][10]);
                                if(languageManager.getLang().equals("en")){
                                    model1.setStatus(resNew[j][4]);
                                    model1.setCusName(resNew[j][15]);
                                }
                                else{
                                    model1.setStatus(resNew[j][17]);
                                    model1.setCusName(resNew[j][16]);
                                }
                                jobDetailData.add(model1);
                            }
                            previousInspectionHeaderAdapter.notifyDataSetChanged();
                        }else {
                            rlServiceJob.setVisibility(View.GONE);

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
            case GetServiceRequestPreviousHeaderTag: {
                llLinDivider.setVisibility(View.GONE);
                rlTroubleshoot.setVisibility(View.GONE);
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }
    }
}
