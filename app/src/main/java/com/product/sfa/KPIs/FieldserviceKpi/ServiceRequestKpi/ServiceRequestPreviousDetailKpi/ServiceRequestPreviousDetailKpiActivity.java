package com.product.sfa.KPIs.FieldserviceKpi.ServiceRequestKpi.ServiceRequestPreviousDetailKpi;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.fieldservice.servicejob.previousinspection.PreviousServiceRequestImageAdapter;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.ProgressBar;

import java.util.ArrayList;

public class ServiceRequestPreviousDetailKpiActivity extends AppCompatActivity {

    TextView tvAssignedRotCode,tvServiceRoute,tvActionType,tvAssignedToDate,tvWrkStatus,tvServiceType,tvActComments,tvWarranty,tvActNoData,tvRemarksLabel,tvActRemark,tvConsumedItems,tvRequiredItems,tvActivityTitle,tvAssignedDate,tvActionDate;
    RecyclerView rvActionImage;
    String jobId,statuss;
    RelativeLayout rlBack,rlActionTaken;
    ProgressBar progressBar;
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
        setContentView(R.layout.activity_service_request_previous_detail_kpi);
        cast();
        initValuesToViews();
    }
    private void initValuesToViews() {
        tvActivityTitle.setText("Service Request Detail");

        if(statuss.equals("OP")){
            liDivider.setVisibility(View.GONE);
            rlActionTaken.setVisibility(View.GONE);
        }else {
            liDivider.setVisibility(View.VISIBLE);
            rlActionTaken.setVisibility(View.VISIBLE);
        }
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
        cvRequiredParts = findViewById(R.id.cv_required_parts);
        cvConsumedParts = findViewById(R.id.cv_consumed_parts);
        liDivider = findViewById(R.id.ll_lin_divider);
        rlActionTaken = findViewById(R.id.rl_action_taken);
        tvRemarksLabel = findViewById(R.id.tv_at_remark_label);
        tvActionDate = findViewById(R.id.tv_ActionTaken_date);
        progressBar = new ProgressBar(this);
    }
}