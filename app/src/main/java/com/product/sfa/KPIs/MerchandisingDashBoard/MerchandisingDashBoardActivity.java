package com.product.sfa.KPIs.MerchandisingDashBoard;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.KPIs.MerchandisingDashBoard.MerchSurvey.Completeedsurvey.CompleteedSurveyActivity;
import com.product.sfa.KPIs.MerchandisingDashBoard.MerchSurvey.assignedSurvey.AssignedSurveyActivity;
import com.product.sfa.KPIs.MerchandisingDashBoard.MerchandisingCreditNote.MerchandisingCreditNoteActivity;
import com.product.sfa.KPIs.MerchandisingDashBoard.MerchandisingDisputeNote.MerchandisingDisputeNoteActivity;
import com.product.sfa.KPIs.CustomerRequests.KPIMerchCustomerRequestActivity;
import com.product.sfa.KPIs.DisplayAgreements.KPIMerchDisplayAgreementsActivity;
import com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock.itemsbycustomer.KPIMerchOutOfStkActivity;
import com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock.MerchandisngOOSActivity;
import com.product.sfa.KPIs.Tasks.AssignedCompletedTaskActivity;
import com.product.sfa.KPIs.Tasks.KPIMerchCompletedTaskActivity;
import com.product.sfa.KPIs.CustomerActivity.KPIMerchCompletedActivity;
import com.product.sfa.KPIs.CustomerActivity.KPIMerchCustomerComActivity;
import com.product.sfa.KPIs.activecoupons.ActiveCouponsDetailActivity;
import com.product.sfa.KPIs.activecoupons.ActivecouponcustomersActivity;
import com.product.sfa.KPIs.orderstatus.OrderStatusHeaderActivity;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetActivityManagementCountCompletedTag;
import static com.product.sfa.utils.volley.Constants.GetActivityManagementCountTag;
import static com.product.sfa.utils.volley.Constants.GetCustomerServiceCountCompletedTag;
import static com.product.sfa.utils.volley.Constants.GetCustomerServiceCountTag;
import static com.product.sfa.utils.volley.Constants.GetInventoryMonitoringCountTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetMerchCustomerDetailsKeys;
import static com.product.sfa.utils.volley.ConstantsNew.GetMerchCustomerDetailsPHP;
import static com.product.sfa.utils.volley.ConstantsNew.GetMerchCustomerDetailsTag;


public class MerchandisingDashBoardActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    Animation fadeInAnimation;
    TextView tv_activity_title;
    RelativeLayout rl_title,rlBack;
    RelativeLayout rlOutOfStock,rlTask,rlSurvey,rlDisplayAgreements,rlCustomerActivity,rlCustomerRequest,rlCreditNote,rlDisputeNote,rlReturnRequest;
    TextView rlNewCustomerrequest,rlRespondedCustomerrequest,rlRequestedCNR,rlApprovedCNR,rlRequestedDNR,rlApprovedDNR,rlRequestedReturnReq,rlApprovedReturnReq;
    RelativeLayout rloosItems,rlOosCust;
    CardView cvspinner;
    ProgressBar progressBar;
    TextView tvTotOOSCount,tvOOSItemsCount,tvOOSCustomersCount,tvAssignedTaskCount,tvCompletedTaskCount,tvAssignedSurveyCount,tvCompletedSurveyCount,tvNewAgreementCount,
            tvActiveAgreememtCount,tvOpenActivityCount,tvCompletedActivityCount;
    TextView tvNewCusRequestCount,tvRespondedCusRequestCount,tvReqCreditNoteCount,tvApprovCreditNoteCount,rlOpenAct,rlCloseAct,
            tvReqDisputeCount,tvApproveDisputeCount,tvReqReturnReqCount,tvApproveReturnReqCount,rlAssignedTasks,rlCompletedTasks,rlAssignedSurvey,rlCompletedSurvey,rlDisplayNewAgreements,rlDisplayActiveAgreements,tvcustomer;
    private Spinner spinnercustomer;
    ArrayList<SpinnerDataModel> spinnercusList;
    SpinnerAdapter SpinnercusAdapter;
    String custid,page,customer_id,frompage;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_merchandising_dash_board);
        getIntents();
        cast();
        initValuesToViews();
        getcustomerdata();
        listener();
    }

    private void getIntents() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            frompage = getIntent().getStringExtra("frompage");


        } else {
            customer_id = "0";
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        getActivityManagementCount(customer_id);
        getInventoryMonitoringCount(customer_id);
        getCustomerServiceCount(customer_id);
        getCustomerServiceCompletedCount(customer_id);
        getActivityManagementCompletedCount(customer_id);

    }
    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        spinnercustomer.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (spinnercusList.get(position)!=null){
                    String cusid = spinnercusList.get(position).getId();
                    if (cusid.equals("Select Customer")){
                        getActivityManagementCount("");
                        getInventoryMonitoringCount("");
                        getCustomerServiceCount("");
                        getCustomerServiceCompletedCount("");
                        getActivityManagementCompletedCount("");
                        customer_id="";

                    }else {
                        getActivityManagementCount(cusid);
                        getInventoryMonitoringCount(cusid);
                        getCustomerServiceCount(cusid);
                        getCustomerServiceCompletedCount(cusid);
                        getActivityManagementCompletedCount(cusid);
                        customer_id=cusid;
                    }
                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }

        });
        rlOutOfStock.setOnClickListener(view->{
            Intent intent = new Intent(this, MerchandisngOOSActivity.class);
            intent.putExtra("customer_id",customer_id);

            startActivity(intent);
        });
        rloosItems.setOnClickListener(view->{
            Intent intent = new Intent(this, KPIMerchOutOfStkActivity.class);
            intent.putExtra("customer_id",customer_id);

            startActivity(intent);
        });
//        rlOosCust.setOnClickListener(view->{
//            Intent intent = new Intent(this, KPIMerchCustomerActivity.class);
//            startActivity(intent);
//        });
        rlOpenAct.setOnClickListener(view->{
            Intent intent = new Intent(this, KPIMerchCustomerComActivity.class);
            intent.putExtra("customer_id",customer_id);

            startActivity(intent);
        });
//        rlDisplayAgreements.setOnClickListener(v->{
//            rlDisplayAgreements.startAnimation(fadeInAnimation);
//            Intent intent=new Intent(MerchandisingDashBoardActivity.this,KPIMerchDisplayAgreementsActivity.class);
//            intent.putExtra("page", "all");
//            startActivity(intent);
//        });
        rlDisplayNewAgreements.setOnClickListener(v->{
//            rlDisplayAgreements.startAnimation(fadeInAnimation);
            Intent intent=new Intent(MerchandisingDashBoardActivity.this,KPIMerchDisplayAgreementsActivity.class);
            intent.putExtra("page", "New");
            intent.putExtra("customer_id",customer_id);

            startActivity(intent);
        });
        rlDisplayActiveAgreements.setOnClickListener(v->{
//            rlDisplayAgreements.startAnimation(fadeInAnimation);
            Intent intent=new Intent(MerchandisingDashBoardActivity.this,KPIMerchDisplayAgreementsActivity.class);
            intent.putExtra("page", "Active");
            intent.putExtra("customer_id",customer_id);

            startActivity(intent);
        });
//        rlCustomerRequest.setOnClickListener(v->{
//            rlDisplayAgreements.startAnimation(fadeInAnimation);
//            Intent intent=new Intent(MerchandisingDashBoardActivity.this, KPIMerchCustomerRequestActivity.class);
//            intent.putExtra("page", "active");
//            startActivity(intent);
//        });
        rlNewCustomerrequest.setOnClickListener(v->{
//            rlDisplayAgreements.startAnimation(fadeInAnimation);
            Intent intent=new Intent(MerchandisingDashBoardActivity.this, KPIMerchCustomerRequestActivity.class);
            intent.putExtra("page", "New");
            intent.putExtra("customer_id",customer_id);

            startActivity(intent);
        });
        rlRespondedCustomerrequest.setOnClickListener(v->{
//            rlDisplayAgreements.startAnimation(fadeInAnimation);
            Intent intent=new Intent(MerchandisingDashBoardActivity.this, KPIMerchCustomerRequestActivity.class);
            intent.putExtra("page", "Responded");
            intent.putExtra("customer_id",customer_id);

            startActivity(intent);
        });
//        rlDisputeNote.setOnClickListener(view -> {
//            Intent intent = new Intent(this, MerchandisingDisputeNoteActivity.class);
//            intent.putExtra("page","all");
//            this.startActivity(intent);
//
//        });
        rlRequestedDNR.setOnClickListener(view -> {
            Intent intent = new Intent(this, MerchandisingDisputeNoteActivity.class);
            intent.putExtra("page","requested");
            intent.putExtra("customer_id",customer_id);

            this.startActivity(intent);


        });
        rlApprovedDNR.setOnClickListener(view -> {
            Intent intent = new Intent(this, MerchandisingDisputeNoteActivity.class);
            intent.putExtra("page","approved");
            intent.putExtra("customer_id",customer_id);

            this.startActivity(intent);

        });
        rlCloseAct.setOnClickListener(view->{
            Intent intent = new Intent(this, KPIMerchCompletedActivity.class);
            intent.putExtra("customer_id",customer_id);

            startActivity(intent);
        });

//        rlCreditNote.setOnClickListener(view -> {
//            Intent intent = new Intent(this, MerchandisingCreditNoteActivity.class);
//            intent.putExtra("page","all");
//            this.startActivity(intent);
//
//        });
        rlRequestedCNR.setOnClickListener(view -> {
            Intent intent = new Intent(this, MerchandisingCreditNoteActivity.class);
            intent.putExtra("page","requested");
            intent.putExtra("customer_id",customer_id);

            this.startActivity(intent);


        });
        rlApprovedCNR.setOnClickListener(view -> {
            Intent intent = new Intent(this, MerchandisingCreditNoteActivity.class);
            intent.putExtra("page","approved");
            intent.putExtra("customer_id",customer_id);

            this.startActivity(intent);

        });
//        rlReturnRequest.setOnClickListener(view -> {
//            Intent intent = new Intent(this, MerchandisingReturnRequestActivity.class);
//            intent.putExtra("page","all");
//            this.startActivity(intent);
//
//        });
        rlRequestedReturnReq.setOnClickListener(view -> {
            Intent intent = new Intent(this, MerchandisingReturnRequestActivity.class);
            intent.putExtra("page","requested");
            intent.putExtra("customer_id",customer_id);

            this.startActivity(intent);


        });
        rlApprovedReturnReq.setOnClickListener(view -> {
            Intent intent = new Intent(this, MerchandisingReturnRequestActivity.class);
            intent.putExtra("page","approved");
            intent.putExtra("customer_id",customer_id);

            this.startActivity(intent);

        });
        rlCompletedTasks.setOnClickListener(view->{
            Intent intent = new Intent(this, KPIMerchCompletedTaskActivity.class);
            intent.putExtra("customer_id",customer_id);

            startActivity(intent);
        });
        rlAssignedTasks.setOnClickListener(view->{
            Intent intent = new Intent(this, AssignedCompletedTaskActivity.class);
            intent.putExtra("customer_id",customer_id);

            startActivity(intent);
        });
        rlAssignedSurvey.setOnClickListener(view->{
            Intent intent = new Intent(this, AssignedSurveyActivity.class);
            intent.putExtra("customer_id",customer_id);

            startActivity(intent);
        });
        rlCompletedSurvey.setOnClickListener(view->{
            Intent intent = new Intent(this, CompleteedSurveyActivity.class);
            intent.putExtra("customer_id",customer_id);

            startActivity(intent);
        });



    }

    private void getcustomerdata() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetMerchCustomerDetailsPHP)
                    .setTag(GetMerchCustomerDetailsTag)
                    .setListener(this)
                    .setKeys(GetMerchCustomerDetailsKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getRouteId()
                    })
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }
        else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    private void initValuesToViews()
    {
        tv_activity_title.setText(getResources().getString(R.string.merchandising_dashboard));
    }

    private void cast() {
        fadeInAnimation= AnimationUtils.loadAnimation(this,R.anim.dim_and_restore);
        View abl_title_layout = findViewById(R.id.abl_title_layout);
        tv_activity_title = abl_title_layout.findViewById(R.id.tv_activity_title);
        rl_title = abl_title_layout.findViewById(R.id.rl_title);
        rlBack = abl_title_layout.findViewById(R.id.rl_back);
        rlOutOfStock = findViewById(R.id.rl_out_of_stock_section);
//        rlTask = findViewById(R.id.rl_tasks_section);
//        rlSurvey = findViewById(R.id.rl_survey_section);
//        rlDisplayAgreements = findViewById(R.id.rl_display_agreements);
//        rlCustomerActivity = findViewById(R.id.rl_customer_activities_section);
//        rlCustomerRequest = findViewById(R.id.rl_customer_request_section);
//        rlCreditNote = findViewById(R.id.rl_credit_note_requests);
//        rlDisputeNote = findViewById(R.id.rl_dispute_note_requests);
//        rlReturnRequest=findViewById(R.id.rl_return_request_section);
        rloosItems=findViewById(R.id.rl_oos_items);
        rlOosCust=findViewById(R.id.rl_oos_customers);
        rlOpenAct=findViewById(R.id.tv_open_activity);
        rlCloseAct=findViewById(R.id.tv_completed_activities_label);
        progressBar=new ProgressBar(this);
        tvTotOOSCount=findViewById(R.id.tv_out_of_stock_count);
        tvOOSItemsCount=findViewById(R.id.tv_oos_items_count);
        tvOOSCustomersCount=findViewById(R.id.tv_oos_customers_count);
        tvAssignedTaskCount=findViewById(R.id.tv_assigned_tasks_count);
        tvCompletedTaskCount=findViewById(R.id.tv_completed_tasks_count);
        tvAssignedSurveyCount=findViewById(R.id.tv_assigned_survey_count);
        tvCompletedSurveyCount=findViewById(R.id.tv_completed_survey_count);
        tvNewAgreementCount=findViewById(R.id.tv_new_agreements_count);
        tvActiveAgreememtCount=findViewById(R.id.tv_active_agreements_count);
        tvOpenActivityCount=findViewById(R.id.tv_open_activities_count);
        tvCompletedActivityCount=findViewById(R.id.tv_completed_activities_count);
        tvNewCusRequestCount=findViewById(R.id.tv_new_request_count);
        tvRespondedCusRequestCount=findViewById(R.id.tv_responded_request_count);
        tvReqCreditNoteCount=findViewById(R.id.tv_requested_cnr_count);
        tvApprovCreditNoteCount=findViewById(R.id.tv_approved_cnr_count);
        tvReqDisputeCount=findViewById(R.id.tv_requested_dnr_count);
        tvApproveDisputeCount=findViewById(R.id.tv_approved_dnr_count);
        tvReqReturnReqCount=findViewById(R.id.tv_requested_return_request_count);
        tvApproveReturnReqCount=findViewById(R.id.tv_approved_return_request_count);
        rlRequestedDNR=findViewById(R.id.tv_dis_requested);
        rlApprovedDNR=findViewById(R.id.tv_dis_approved_label);
        rlRequestedCNR=findViewById(R.id.tv_requested);
        rlApprovedCNR=findViewById(R.id.tv_approved_label);
        rlDisplayNewAgreements=findViewById(R.id.tv_new_agreements);
        rlDisplayActiveAgreements=findViewById(R.id.tv_active_agreements_label);
        rlNewCustomerrequest=findViewById(R.id.tv_new_requests);
        rlRespondedCustomerrequest=findViewById(R.id.tv_responded_requests_label);
        rlAssignedTasks=findViewById(R.id.tv_assigned_tasks);
        rlCompletedTasks=findViewById(R.id.tv_completed_tasks_label);

        rlRequestedReturnReq=findViewById(R.id.tv_rtn_requested);
        rlApprovedReturnReq=findViewById(R.id.tv_rtn_approved_label);
        rlAssignedSurvey=findViewById(R.id.tv_assigned_survey);
        rlCompletedSurvey=findViewById(R.id.tv_completed_survey_label);
        cvspinner = findViewById(R.id.cv_spinner_outlet);
        spinnercustomer = findViewById(R.id.sp_cuslist);

    }
    private void getInventoryMonitoringCount(String cusid) {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetInventoryMonitoringCountPHP)
                    .setTag(GetInventoryMonitoringCountTag)
                    .setListener(this)
                    .setKeys(Constants.GetInventoryMonitoringCountKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),StartEndDayProcessSharedPref.getUdpId(),cusid})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void getActivityManagementCount(String cusid) {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetActivityManagementCountPHP)
                    .setTag(GetActivityManagementCountTag)
                    .setListener(this)
                    .setKeys(Constants.GetActivityManagementCountKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),cusid})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void getActivityManagementCompletedCount(String cusid) {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetActivityManagementCountCompletedPHP)
                    .setTag(GetActivityManagementCountCompletedTag)
                    .setListener(this)
                    .setKeys(Constants.GetActivityManagementCountCompletedKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),cusid})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void getCustomerServiceCount(String cusid) {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetCustomerServiceCountPHP)
                    .setTag(GetCustomerServiceCountTag)
                    .setListener(this)
                    .setKeys(Constants.GetCustomerServiceCountKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),cusid})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void getCustomerServiceCompletedCount(String cusid) {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetCustomerServiceCountCompletedPHP)
                    .setTag(GetCustomerServiceCountCompletedTag)
                    .setListener(this)
                    .setKeys(Constants.GetCustomerServiceCountCompletedKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),cusid})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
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
            case GetInventoryMonitoringCountTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if(progressBar.isShowing()){
                        progressBar.dismiss();}
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetInventoryMonitoringCountJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {

                        tvTotOOSCount.setText(res[i][0]);
                        tvOOSItemsCount.setText(res[i][1]);
                        tvOOSCustomersCount.setText(res[i][2]);
                    }
                    if(progressBar.isShowing()){
                        progressBar.dismiss();}
                }
            }
            break;

            case GetActivityManagementCountTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if(progressBar.isShowing()){
                        progressBar.dismiss();}
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetActivityManagementCountJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {

                        tvAssignedTaskCount.setText(res[i][0]);
                        tvAssignedSurveyCount.setText(res[i][1]);
                        tvNewAgreementCount.setText(res[i][2]);
                        tvOpenActivityCount.setText(res[i][3]);
                    }
                    if(progressBar.isShowing()){
                        progressBar.dismiss();
                    }
                }
            }
            case GetActivityManagementCountCompletedTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if(progressBar.isShowing()){
                        progressBar.dismiss();}
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetActivityManagementCountCompletedJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {

                        tvCompletedTaskCount.setText(res[i][0]);
                        tvCompletedSurveyCount.setText(res[i][1]);
                        tvActiveAgreememtCount.setText(res[i][2]);
                        tvCompletedActivityCount.setText(res[i][3]);
                    }
                    if(progressBar.isShowing()){
                        progressBar.dismiss();
                    }
                }
            }
            break;
            case GetCustomerServiceCountTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if(progressBar.isShowing()){
                        progressBar.dismiss();}
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetCustomerServiceCountJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {

                        tvNewCusRequestCount.setText(res[i][0]);
                        tvReqCreditNoteCount.setText(res[i][1]);
                        tvReqDisputeCount.setText(res[i][2]);
                        tvReqReturnReqCount.setText(res[i][3]);
                    }
                    if(progressBar.isShowing()){
                        progressBar.dismiss();
                    }
                }
            }
            break;

            case GetCustomerServiceCountCompletedTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if(progressBar.isShowing()){
                        progressBar.dismiss();}
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetCustomerServiceCountCompletedJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {

                        tvRespondedCusRequestCount.setText(res[i][0]);
                        tvApprovCreditNoteCount.setText(res[i][1]);
                        tvApproveDisputeCount.setText(res[i][2]);
                        tvApproveReturnReqCount.setText(res[i][3]);
                    }
                    if(progressBar.isShowing()){
                        progressBar.dismiss();
                    }
                }
            }
            break;
            case GetMerchCustomerDetailsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if(progressBar.isShowing()){
                        progressBar.dismiss();}
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetMerchCustomerDetailsJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (spinnercusList == null) spinnercusList = new ArrayList<>();
                    spinnercusList.clear();

                    // Add "All Routes" item
                    SpinnerDataModel allRoute = new SpinnerDataModel();
                    allRoute.setId("Select Customer");        // empty means all routes
                    allRoute.setCode("Select Customer");
                    allRoute.setName("Select Customer");
                    spinnercusList.add(allRoute);

                    // Add API routes
                    for (int i = 0; i < res.length; i++) {
                        SpinnerDataModel model = new SpinnerDataModel();
                        model.setId(res[i][0]);      // use ID as unique identifier
                        model.setCode(res[i][1]);
                        model.setName(res[i][2]);
                        model.setArabic_name(res[i][3]);
                        spinnercusList.add(model);
                    }

                    if (SpinnercusAdapter == null) {
                            SpinnercusAdapter = new SpinnerAdapter(MerchandisingDashBoardActivity.this, spinnercusList);
                        spinnercustomer.setAdapter(SpinnercusAdapter);
                    } else {
                        SpinnercusAdapter.updateList(spinnercusList); // update existing adapter
                    }
                    if (frompage.equalsIgnoreCase("outsideCustomer")) {
                        // Default: "Select Customer"
                        spinnercustomer.setSelection(0);
                        customer_id="";
                    } else {
                        // Automatically set the particular customer
                        for (int i = 0; i < spinnercusList.size(); i++) {
                            SpinnerDataModel model = spinnercusList.get(i);
                            if (model.getId().equalsIgnoreCase(customer_id)) {
                                spinnercustomer.setSelection(i);
                            }
                        }
                    }
                    if (progressBar.isShowing()) progressBar.dismiss();
                    if(progressBar.isShowing()){
                        progressBar.dismiss();
                    }
                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}