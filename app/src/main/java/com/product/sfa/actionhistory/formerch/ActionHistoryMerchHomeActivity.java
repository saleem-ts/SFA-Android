package com.product.sfa.actionhistory.formerch;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.KPIs.KPIsActivity;
import com.product.sfa.R;
import com.product.sfa.actionhistory.AhCustomerListAdapter;
import com.product.sfa.actionhistory.ImgCaptureAHHeader.ImageCaptureAhHomeActivity;
import com.product.sfa.actionhistory.formerch.merchcus.AhMerchCustomerListActivity;
import com.product.sfa.actionhistory.opportunity.OpportunityHeaderActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.customercomplaints.CustomerComplaintsListActivity;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestActivity;
import com.product.sfa.merchandisingothers.survey.SurveyHeaderActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadRequestHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferInHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageMerchandisingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompetitorActivitiesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompletedTaskTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CusActivityDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerCoolerUpdateTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerGenComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerSurveyHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemAvilabiltyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemPricingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.TransactionIDTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;

public class ActionHistoryMerchHomeActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    CardView cvCusOpportunity,
            cvCustomerVisit,cvCusRequest, cvComplaints, cv_survey,cv_Img_capture;
    TextView tvActivityTitle,tvCusVisitsCount,tvOpportunityCount;
    RelativeLayout rlTitle,rlBack;
    View albView;
    RecyclerView rvCustomerList;
    EditText etSearch;
    ImageView ivClear;
    public ProgressBar progressBar;

    private AhCustomerListAdapter customer_adapter;
    ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
    private ArrayList<CustomerVisitStatusDataModel> customer_list = new ArrayList<>();



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            CustomerVisitStatusTableAdapter.init(this);
            LoadHeaderTableAdapter.init(this);
            LoadOutHeaderTableAdapter.init(this);
            LoadOutBadHeaderTableAdapter.init(this);
            LoadRequestHeaderTableAdapter.init(this);
            NewCollectionHeaderTableAdapter.init(this);
            AdvancePaymentHeaderTableAdapter.init(this);
            ARCollectionHeaderTableAdapter.init(this);
            InvoiceHeaderTableAdapter.init(this);
            CustomerSurveyHeaderTableAdapter.init(this);
            CompletedTaskTableAdapter.init(this);
            OutOfStockHeaderTableAdapter.init(this);
            CaptureImageMerchandisingTableAdapter.init(this);
            InventoryHeaderTableAdapter.init(this);
            TransactionIDTableAdapter.init(this);
            CusActivityDetailTableAdapter.init(this);
            NewRequestTableAdapter.init(this);
            ItemPricingTableAdapter.init(this);
            ItemAvilabiltyTableAdapter.init(this);
            CustomerGenComplaintsTableAdapter.init(this);
            CompetitorActivitiesTableAdapter.init(this);
            CustomerCoolerUpdateTableAdapter.init(this);
            TransferInHeaderTableAdapter.init(this);
            TransferOutHeaderTableAdapter.init(this);
            setContentView(R.layout.activity_action_history_merch_home);
            cast();
            initValuesToViews();
            listeners();
            getcustomerdata();
            getOpportunityData();
            enableButton();
            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getcustomerdata(){
        try{
            customerVisitStatusActivityList.clear();
            customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getCustomerSelectionActionHistory("Y"));
            tvCusVisitsCount.setText(String.valueOf(customerVisitStatusActivityList.size()));
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }



    @Override
    public void onBackPressed() {
        Intent intent = new Intent(ActionHistoryMerchHomeActivity.this, KPIsActivity.class);
        startActivity(intent);
        finish();

    }

    private void listeners() {
        try{
            rlBack.setOnClickListener(view -> {
                Intent intent = new Intent(ActionHistoryMerchHomeActivity.this, KPIsActivity.class);
                startActivity(intent);
                finish();
            });

            cvCusOpportunity.setOnClickListener(view -> {
                Intent intent = new Intent(ActionHistoryMerchHomeActivity.this, OpportunityHeaderActivity.class);
                startActivity(intent);
            });
            cvCustomerVisit.setOnClickListener(view -> {
                Intent intent = new Intent(ActionHistoryMerchHomeActivity.this, AhMerchCustomerListActivity.class);
                startActivity(intent);
                finish();
            });

            cvCusRequest.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ActionHistoryMerchHomeActivity.this, CustomerRequestActivity.class);
                    intent.putExtra("fromPage", "ahHome");
                    intent.putExtra("customer_id", " ");
                    intent.putExtra("transaction_id", " ");
                    startActivity(intent);
                }
            });

            cvComplaints.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ActionHistoryMerchHomeActivity.this, CustomerComplaintsListActivity.class);
                    intent.putExtra("fromPage", "ahHome");
                    intent.putExtra("customer_id", " ");
                    intent.putExtra("transaction_id", " ");
                    startActivity(intent);
                }
            });
            cv_survey.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ActionHistoryMerchHomeActivity.this, SurveyHeaderActivity.class);
                    intent.putExtra("fromPage", "ahHome");
                    intent.putExtra("customer_id", " ");
                    intent.putExtra("transaction_id", " ");
                    startActivity(intent);
                }
            });

            cv_Img_capture.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ActionHistoryMerchHomeActivity.this, ImageCaptureAhHomeActivity.class);
                    intent.putExtra("fromPage", "ahHome");
                    intent.putExtra("custID", " ");
                    intent.putExtra("transaction_id", " ");
                    intent.putExtra("intentFlag", "before");
                    startActivity(intent);
                }
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private void cast() {

        albView = findViewById(R.id.abl_customer_selection);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rlTitle = albView.findViewById(R.id.rl_title);
        rlBack = albView.findViewById(R.id.rl_back);
        tvCusVisitsCount = findViewById(R.id.tv_customer_Visit_count);
//        rvCustomerList = findViewById(R.id.rv_customers_ah);
        cvCusOpportunity = findViewById(R.id.cv_customer_opportunity);
        tvOpportunityCount = findViewById(R.id.tv_opportunity_count);
        cvCustomerVisit = findViewById(R.id.cv_customer_Visit);
        cvComplaints = findViewById(R.id.cv_Customer_compalints);
        cv_survey = findViewById(R.id.cv_survey);
        cv_Img_capture = findViewById(R.id.cv_Img_capture);
        cvCusRequest = findViewById(R.id.cv_cus_request);
        progressBar = new ProgressBar(this);


    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.action_history));
        if (LoginSharedPref.getEnableOptCreation().equals("Y")) {
            cvCusOpportunity.setVisibility(View.VISIBLE);
        }
        else {
            cvCusOpportunity.setVisibility(View.GONE);
        }

    }


    private void enableButton(){


        //Merchendiser Transactions

        if(CustomerSurveyHeaderTableAdapter.CheckIsDataAlreadyInDBorNotForAh()){
            cv_survey.setEnabled(true);
            cv_survey.setAlpha(1f);
        }else{
            cv_survey.setEnabled(false);
            cv_survey.setAlpha(0.5f);
        }


        if(CaptureImageMerchandisingTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome("before")){
            cv_Img_capture.setEnabled(true);
            cv_Img_capture.setAlpha(1f);
        }else{
            cv_Img_capture.setEnabled(false);
            cv_Img_capture.setAlpha(0.5f);
        }



        if(NewRequestTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()){
            cvCusRequest.setEnabled(true);
            cvCusRequest.setAlpha(1f);
        }else{
            cvCusRequest.setEnabled(false);
            cvCusRequest.setAlpha(0.5f);
        }

        if (CustomerGenComplaintsTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()) {
            cvComplaints.setEnabled(true);
            cvComplaints.setAlpha(1f);
        } else {
            cvComplaints.setEnabled(false);
            cvComplaints.setAlpha(0.5f);
        }
    }


    private void getOpportunityData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + Constants.OpportunityHeaderPHP)
                        .setTag(Constants.OpportunityHeaderTag)
                        .setListener(this)
                        .setKeys(Constants.OpportunityHeaderRequestKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getString(R.string.datakey)})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                cvCusOpportunity.setEnabled(false);
                cvCusOpportunity.setAlpha(0.5f);
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.OpportunityHeaderTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (response.contains(Constants.JSON_NO_DATA)) {
                cvCusOpportunity.setEnabled(false);
                cvCusOpportunity.setAlpha(0.5f);
                tvOpportunityCount.setText("0");
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.OpportunityHeaderJson, Constants.JSON_ARRAY_RESULT);
                for (int i = 0; i < res.length; i++) {
                    CustomerVisitStatusDataModel model = new CustomerVisitStatusDataModel();
                    model.setId(res[i][0]);
                    customer_list.add(model);
                }
                tvOpportunityCount.setText(String.valueOf(customer_list.size()));
                cvCusOpportunity.setEnabled(true);
                cvCusOpportunity.setAlpha(1f);
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.OpportunityHeaderTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            cvCusOpportunity.setEnabled(false);
            cvCusOpportunity.setAlpha(0.5f);
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .isCancelable(true)
                .show();
    }


}