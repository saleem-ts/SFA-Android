package com.product.sfa.KPIs.FieldserviceKpi.ServiceRequestKpi.PreviousRequestServiceKPi;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.fieldservice.servicejob.previousinspection.PreviousRequestTroubleshootAdapter;
import com.product.sfa.fieldservice.servicejob.previousinspection.PreviousServiceRequestImageAdapter;
import com.product.sfa.fieldservice.servicerequest.previousrequest.PreviousServiceRequestAdapter;
import com.product.sfa.fieldservice.servicerequest.servicerequestdetail.ServiceRequestHeaderModel;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.ProgressBar;

import java.util.ArrayList;

public class PreviousServiceRequestKpiActivity extends AppCompatActivity {

    TextView tvRequestDate,tvAssetName,tvCompDesc,tvServiceRequestRemark,tvNoData,tvRespondedDate,tvActivityTitle,tvStatus,tvSerialNo,tvComplaintTitle;
    RecyclerView rvRequestImage,rvTroubleShoot,rvServiceJovHeader;
    RelativeLayout rlTroubleshoot,rlBack,rlServiceJob;
    LinearLayout llLinDivider;
    private PreviousServiceRequestImageAdapter previousServiceRequestImageAdapter;
    private PreviousRequestTroubleshootAdapter previousRequestTroubleshootAdapter;
    private PreviousServiceRequestAdapter previousInspectionHeaderAdapter;
    LinearLayoutManager layoutManager;
    private ArrayList<CaptureImageAssetTrackingArrayList> serviceRequestDetailModel = new ArrayList<>();
    private ArrayList<CaptureImageAssetTrackingArrayList> troubleShootData = new ArrayList<>();
    private ArrayList<ServiceRequestHeaderModel> jobDetailData = new ArrayList<>();
    public ProgressBar progressBar;
    String req_id;
    private boolean isLoopExecuted = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_previous_service_request_kpi);
        cast();
        initValuesToViews();
    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.service_request_detail));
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


    }
}