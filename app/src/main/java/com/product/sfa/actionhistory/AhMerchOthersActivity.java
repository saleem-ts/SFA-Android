package com.product.sfa.actionhistory;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.ActionHistoryHomeDynamic.ActionHistoryDynamicListener;
import com.product.sfa.R;
import com.product.sfa.actionhistory.planogram.PlanogramHeaderActivity;
import com.product.sfa.customer.customeroperation.merchandisingnew.ActivityManagement.planogram.PlanogramsActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.competitoractivities.CompetitorActivitiesListingActivity;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingActivity;
import com.product.sfa.merchandisingothers.customerActivity.CustomerActivity;
import com.product.sfa.merchandisingothers.customerinventory.inventorylocation.InventoryLocationActivity;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestActivity;
import com.product.sfa.merchandisingothers.displayagreement.DisplayAgreementHomeActivity;
import com.product.sfa.merchandisingothers.outofstk.OutOfStockHomeActivity;
import com.product.sfa.merchandisingothers.survey.SurveyHeaderActivity;
import com.product.sfa.merchandisingothers.tasks.taskheader.TaskHeaderActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.BrochureTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageMerchandisingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompetitorActivitiesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompletedTaskTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CusActivityDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerSurveyHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.TransactionIDTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetPlanogramHeaderTag;

public class AhMerchOthersActivity extends AppCompact implements ActionHistoryDynamicListener,CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    TextView tvTitle;
    ImageView iv_back;
    View albView;
    RelativeLayout rl_title,rlBack;
    CardView cvSurvey, cvTask, cvOutStock, cvCusInventory, cvImageCapture, cvDisplayAgreement,cvCusActivity,cvCusRequest,cvPlanogram,cvCompetitor;
    String customer_id, transaction_id, fromPage;
    ProgressBar progressBar;
    int flag=0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            CustomerSurveyHeaderTableAdapter.init(this);
            CompletedTaskTableAdapter.init(this);
            BrochureTableAdapter.init(this);
            InventoryHeaderTableAdapter.init(this);
            CaptureImageMerchandisingTableAdapter.init(this);
            OutOfStockHeaderTableAdapter.init(this);
            TransactionIDTableAdapter.init(this);
            CusActivityDetailTableAdapter.init(this);
            NewRequestTableAdapter.init(this);
            CompetitorActivitiesTableAdapter.init(this);
            setContentView(R.layout.activity_ah_merch_others);
            getIntentValues();
            cast();
            initValuesToViews();
            getPlanogramData();
            listeners();
            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
            if (fromPage.equals("ah")) {
                enableButton();
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getPlanogramData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetPlanogramHeaderPHP)
                        .setTag(GetPlanogramHeaderTag)
                        .setListener(this)
                        .setKeys(Constants.GetPlanogramHeaderKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),"",""})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
    //            dynamicMerchTransactionArraylists3.get(3).setVisible(false);
    //            dynamicMerchTransactionArraylists3.get(3).setEnable(false);
    //            dynamicMerchTransactionAdapter3.updateList(filterByVisibility());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState( Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");


    }

    @Override
    public void onSaveInstanceState( Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);


    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        rl_title = albView.findViewById(R.id.rl_title);
        rlBack = albView.findViewById(R.id.rl_back);
        tvTitle = albView.findViewById(R.id.tv_activity_title);
        iv_back = albView.findViewById(R.id.iv_back);
        cvSurvey = findViewById(R.id.cv_survey);
        cvTask = findViewById(R.id.cv_task);
//        cvOutStock = findViewById(R.id.cv_out_of_stock);
        cvPlanogram = findViewById(R.id.cv_out_of_stock);
        cvCompetitor = findViewById(R.id.cv_cus_inventory);
        cvImageCapture = findViewById(R.id.cv_image_Capture);
        cvDisplayAgreement = findViewById(R.id.cv_display_agreement);
        cvCusActivity = findViewById(R.id.cv_cus_Activity);
        cvCusRequest = findViewById(R.id.cv_cus_request);
        progressBar=new ProgressBar(this);

    }

    private void listeners() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();
            });
            cvImageCapture.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(AhMerchOthersActivity.this, CaptureImageMerchandisingActivity.class);
                    intent.putExtra("intentFlag", "before");
                    intent.putExtra("custID", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
            });

            cvTask.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (transaction_id.equals("0")) {
                    } else {
                        Intent intent = new Intent(AhMerchOthersActivity.this, TaskHeaderActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("fromPage", fromPage);
                        startActivity(intent);
                    }
                }
            });

            cvDisplayAgreement.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(AhMerchOthersActivity.this, DisplayAgreementHomeActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage",fromPage);
                    startActivity(intent);
                }
            });


            cvSurvey.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(AhMerchOthersActivity.this, SurveyHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
            });
    //        cvOutStock.setOnClickListener(new View.OnClickListener() {
    //            @Override
    //            public void onClick(View v) {
    //                Intent intent = new Intent(AhMerchOthersActivity.this, OutOfStockHomeActivity.class);
    //                intent.putExtra("customer_id", customer_id);
    //                intent.putExtra("transaction_id", transaction_id);
    //                intent.putExtra("fromPage",fromPage);
    //                startActivity(intent);
    //            }
    //        });
            cvPlanogram.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(AhMerchOthersActivity.this, PlanogramHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage",fromPage);
                    startActivity(intent);
                }
            });
            cvCusActivity.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(AhMerchOthersActivity.this, CustomerActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage","ah");
                    startActivity(intent);
                }
            });
            cvCusRequest.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(AhMerchOthersActivity.this, CustomerRequestActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage","ah");
                    startActivity(intent);
                }
            });
            cvCompetitor.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(AhMerchOthersActivity.this, CompetitorActivitiesListingActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }


    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.Merch_Others));

    }

    private void enableButton() {
        if(CustomerSurveyHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)){
            cvSurvey.setEnabled(true);
            cvSurvey.setAlpha(1f);
        }else{
            cvSurvey.setEnabled(false);
            cvSurvey.setAlpha(0.5f);
        }
        if(CompletedTaskTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)){
            cvTask.setEnabled(true);
            cvTask.setAlpha(1f);
        }else{
            cvTask.setEnabled(false);
            cvTask.setAlpha(0.5f);
        }
        if (CompetitorActivitiesTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)) {
            cvCompetitor.setEnabled(true);
            cvCompetitor.setAlpha(1f);
        } else {
            cvCompetitor.setEnabled(false);
            cvCompetitor.setAlpha(0.5f);
        }
        if (CompetitorActivitiesTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)) {
            cvCompetitor.setEnabled(true);
            cvCompetitor.setAlpha(1f);
        } else {
            cvCompetitor.setEnabled(false);
            cvCompetitor.setAlpha(0.5f);
        }
//        if(OutOfStockHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)){
//            cvOutStock.setEnabled(true);
//            cvOutStock.setAlpha(1f);
//        }else{
//            cvOutStock.setEnabled(false);
//            cvOutStock.setAlpha(0.5f);
//        }

        if(CaptureImageMerchandisingTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id,"before")){
            cvImageCapture.setEnabled(true);
            cvImageCapture.setAlpha(1f);
        }else{
            cvImageCapture.setEnabled(false);
            cvImageCapture.setAlpha(0.5f);
        }
        if(flag==0)
        {
            cvPlanogram.setEnabled(true);
            cvPlanogram.setAlpha(1f);
        }
        else{
            cvPlanogram.setEnabled(false);
            cvPlanogram.setAlpha(0.5f);
        }
//        ArrayList<BrochureDataModel> brochure_list = BrochureTableAdapter.getAllBrochure(customer_id);
//        if(brochure_list.size() == 0){
//            cvBrochure.setEnabled(false);
//            cvBrochure.setAlpha(0.5f);
//        }else {
//            cvBrochure.setEnabled(true);
//            cvBrochure.setAlpha(1f);
//        }



        float DisplayAgreementCount = TransactionIDTableAdapter.getInvoiceCount(transaction_id, "DA");
        if (DisplayAgreementCount > 0) {
            cvDisplayAgreement.setEnabled(true);
            cvDisplayAgreement.setAlpha(1f);
        }else {
            cvDisplayAgreement.setEnabled(false);
            cvDisplayAgreement.setAlpha(0.5f);
        }

        if(CusActivityDetailTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)){
            cvCusActivity.setEnabled(true);
            cvCusActivity.setAlpha(1f);
        }else{
            cvCusActivity.setEnabled(false);
            cvCusActivity.setAlpha(0.5f);
        }

//        if(NewRequestTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)){
//            cvCusRequest.setEnabled(true);
//            cvCusRequest.setAlpha(1f);
//        }else{
//            cvCusRequest.setEnabled(false);
//            cvCusRequest.setAlpha(0.5f);
//        }
    }

    @Override
    public void OnClick(String id) {

    }

    @Override
    public void OnClickCustomer(String id) {

    }

    @Override
    public void OnClickMerchandiser(String id) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetPlanogramHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    flag=1;

                }   }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .isCancelable(true)
                .show();
    }
}