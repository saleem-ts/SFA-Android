package com.product.sfa.fieldservice.servicerequest.closedrequest.resolvedrequestdetail;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.fieldservice.servicejob.previousinspection.PreviousRequestTroubleshootAdapter;
import com.product.sfa.fieldservice.servicejob.previousinspection.PreviousServiceRequestImageAdapter;
import com.product.sfa.fieldservice.servicerequest.servicerequestdetail.ServiceRequestHeaderModel;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestPreviousHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestPreviousHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestPreviousHeaderTag;

public class ResolvedRequestHeaderActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    TextView tvRequestDate,tv_serviceCreated,tv_service_req,tv_serviceClosed,tvAssetName,tvCompDesc,tvServiceRequestRemark,tvNoData,tvRespondedDate,tvActivityTitle,tvStatus,tvSerialNo,tvComplaintTypeDes;
    RecyclerView rvRequestImage,rvTroubleShoot,rvServiceJovHeader;
    RelativeLayout rlTroubleshoot,rlBack,rlServiceJob;
    LinearLayout llLinDivider;
    private PreviousServiceRequestImageAdapter previousServiceRequestImageAdapter;
    private PreviousRequestTroubleshootAdapter previousRequestTroubleshootAdapter;
    private ResolvedRequestHeaderAdapter previousInspectionHeaderAdapter;
    LinearLayoutManager layoutManager;
    private ArrayList<CaptureImageAssetTrackingArrayList> serviceRequestDetailModel = new ArrayList<>();
    private ArrayList<CaptureImageAssetTrackingArrayList> troubleShootData = new ArrayList<>();
    private ArrayList<ServiceRequestHeaderModel> jobDetailData = new ArrayList<>();
    public ProgressBar progressBar;
    private LogFile logFile;
    LanguageManager languageManager;

    String req_id,req_Code,Created_on,Closed_on;
    TextView tv_req_Code,tv_Created_on,tv_Closed_on;
    private boolean isLoopExecuted = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_previous_request);
        getIntentValues();
        cast();
        initValuesToViews();
        initRecyclerView();
        getDetailData();
        listener();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("req_id")) {
            req_id = getIntent().getStringExtra("req_id");
            req_Code = getIntent().getStringExtra("req_Code");
            Created_on = getIntent().getStringExtra("Created_on");
            Closed_on = getIntent().getStringExtra("Closed_on");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });

    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.resolved_request_detail));
        tv_serviceCreated.setText(Created_on);
        tv_service_req.setText(req_Code);
        if (Closed_on.equals(""))
            tv_serviceClosed.setVisibility(View.GONE);
        else
        tv_serviceClosed.setText(Closed_on);
    }

    private void cast(){
        tvSerialNo=findViewById(R.id.tv_service_serial_number);
        tvRequestDate = findViewById(R.id.tv_service_request_date);
        tvAssetName = findViewById(R.id.tv_service_request_item);
        tvCompDesc = findViewById(R.id.tv_service_request_complaint_title_desc);
        tvServiceRequestRemark = findViewById(R.id.tv_service_request_comments_desc);
        tvNoData = findViewById(R.id.tv_nodata);
        tv_serviceCreated = findViewById(R.id.tv_service_item);
        tv_service_req = findViewById(R.id.tv_service_req);
        tv_serviceClosed = findViewById(R.id.tv_service_item_ClosedDate);
        tvRespondedDate = findViewById(R.id.tv_responded_date);
        rvRequestImage = findViewById(R.id.rv_service_request_images);
        rlTroubleshoot = findViewById(R.id.rl_troubleshoot);
        llLinDivider = findViewById(R.id.ll_lin_divider);
        tvActivityTitle = findViewById(R.id.tv_activity_title);
        rlServiceJob = findViewById(R.id.rl_service_job);
        rlBack = findViewById(R.id.rl_back);
        tvStatus = findViewById(R.id.tv_service_request_status);
        tvComplaintTypeDes = findViewById(R.id.tv_service_request_complaint_desc);
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
        languageManager = new LanguageManager(this);

    }

    private void initRecyclerView() {
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        rvRequestImage.setLayoutManager(layoutManager);
        previousServiceRequestImageAdapter = new PreviousServiceRequestImageAdapter(serviceRequestDetailModel, this);
        rvRequestImage.setAdapter(previousServiceRequestImageAdapter);

        rvTroubleShoot = findViewById(R.id.rv_troubleshoot);
        rvTroubleShoot.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        previousRequestTroubleshootAdapter = new PreviousRequestTroubleshootAdapter(this, troubleShootData);
        rvTroubleShoot.setAdapter(previousRequestTroubleshootAdapter);

        rvServiceJovHeader = findViewById(R.id.rv_service_jobs);
        rvServiceJovHeader.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        previousInspectionHeaderAdapter = new ResolvedRequestHeaderAdapter(jobDetailData,this);
        rvServiceJovHeader.setAdapter(previousInspectionHeaderAdapter);

    }

    public void getDetailData() {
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

                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }

                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceRequestPreviousHeaderJson,
                                Constants.JSON_ARRAY_RESULT);
                        if ((res[0][5]).equals("")) {
                            llLinDivider.setVisibility(View.GONE);
                            rlTroubleshoot.setVisibility(View.GONE);
                        } else if (!(res[0][5]).equals("")) {
                            llLinDivider.setVisibility(View.VISIBLE);
                            rlTroubleshoot.setVisibility(View.VISIBLE);
                        }


//                    if(res[0][7].equals("AS")){
//                        tvStatus.setText("Assigned");
//                    }else if(res[0][7].equals("AT")){
//                        tvStatus.setText("Action Taken");
//                    }else if(res[0][7].equals("RP")){
//                        tvStatus.setText("Responded");
//                    }else if(res[0][7].equals("OP")){
//                        tvStatus.setText("Open");
//                        rlServiceJob.setVisibility(View.GONE);
//                        rlServiceJob.setVisibility(View.GONE);
//                        llLinDivider.setVisibility(View.GONE);
//                        rlTroubleshoot.setVisibility(View.GONE);
//                    }
//                    tvRequestDate.setText(res[0][1]);
//                    tvAssetName.setText(res[0][0]);
                        if(languageManager.getLang().equals("en")) {
                            tvCompDesc.setText(res[0][2]);
                            tvServiceRequestRemark.setText(res[0][3]);
                            tvComplaintTypeDes.setText(res[0][9]);

                        }else{
                            tvCompDesc.setText(res[0][14]);
                            tvServiceRequestRemark.setText(res[0][15]);
                            tvComplaintTypeDes.setText(res[0][17]);
                        }
                        tvRespondedDate.setText(res[0][6]);
//                    tvSerialNo.setText(res[0][8]);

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

                        if (res[0][4].equals("")) {
                            tvNoData.setVisibility(View.VISIBLE);
                        } else {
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
                            for (int j = 0; j < resNew.length; j++) {

                                ServiceRequestHeaderModel model1 = new ServiceRequestHeaderModel();
                                model1.setReqCode(resNew[j][1]);
                                model1.setAsset_code(resNew[j][2]);
                                model1.setDate(resNew[j][3]);
                                model1.setServiceJobId(resNew[j][0]);
                                model1.setActualStartTime(resNew[j][9]);
                                model1.setEstimateStartTime(resNew[j][7]);
                                model1.setActDuration(resNew[j][12]);
                                model1.setExpDuration(resNew[j][6]);
                                model1.setSerialNum(resNew[j][13]);
                                model1.setCusCode(resNew[j][14]);
                                model1.setStatus(resNew[j][4]);

                                if(languageManager.getLang().equals("en")){
//                                    model1.setStatus(resNew[j][4]);
                                    model1.setCusName(resNew[j][15]);
                                }
                                else{
//                                    model1.setStatus(resNew[j][17]);
                                    model1.setCusName(resNew[j][16]);
                                }
                                jobDetailData.add(model1);

                            }
                            previousInspectionHeaderAdapter.notifyDataSetChanged();
                        }

                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetServiceRequestPreviousHeaderPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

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
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.GetServiceRequestPreviousHeaderPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
            }
        }
    }
}