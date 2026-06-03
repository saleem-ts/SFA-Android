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
import com.product.sfa.R;
import com.product.sfa.creditNoteRequest.CreditNoteRequestHeaderActivity;
import com.product.sfa.merchandising.DisputeRequest.DisputeRequestHomeActivity;
import com.product.sfa.merchandising.customercomplaints.CustomerComplaintsListActivity;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ReturnRequestHeaderActivity;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingActivity;
import com.product.sfa.merchandisingothers.customerActivity.CustomerActivity;
import com.product.sfa.merchandisingothers.customerfoc.CustomerFocActivity;
import com.product.sfa.merchandisingothers.customerinventory.inventorylocation.InventoryLocationActivity;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestActivity;
import com.product.sfa.merchandisingothers.displayagreement.DisplayAgreementHomeActivity;
import com.product.sfa.merchandisingothers.feedback.FeedbackHeaderActivity;
import com.product.sfa.merchandisingothers.outofstk.OutOfStockHomeActivity;
import com.product.sfa.merchandisingothers.survey.SurveyHeaderActivity;
import com.product.sfa.merchandisingothers.tasks.taskheader.TaskHeaderActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FeedbackImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ProductFeedbackImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageMerchandisingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompletedTaskTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CusActivityDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerGenComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerSurveyHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemAvilabiltyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.TransactionIDTableAdapter;

public class AhMerchCustomerserviceActivity extends AppCompatActivity {
    TextView tvTitle;
    ImageView iv_back;
    View albView;
    RelativeLayout rl_title,rlBack;
    CardView cvCustomerComplaints, cvcustomerRequest, cvReturnRequest, cvDisputeRequest, cvcreditnoterequest, cvfoc,cvfeedback,cvCusRequest;
    String customer_id, transaction_id, fromPage;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            CustomerGenComplaintsTableAdapter.init(this);
            NewRequestTableAdapter.init(this);
            TransactionIDTableAdapter.init(this);
            FeedbackImageTableAdapter.init(this);
            ProductFeedbackImageTableAdapter.init(this);
            setContentView(R.layout.activity_ah_merch_customerservice);
            getIntentValues();
            cast();
            initValuesToViews();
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
        cvCustomerComplaints = findViewById(R.id.cv_survey);
        cvcustomerRequest = findViewById(R.id.cv_task);
        cvReturnRequest = findViewById(R.id.cv_out_of_stock);
        cvDisputeRequest = findViewById(R.id.cv_cus_inventory);
        cvcreditnoterequest = findViewById(R.id.cv_image_Capture);
        cvfoc = findViewById(R.id.cv_display_agreement);
        cvfeedback = findViewById(R.id.cv_cus_Activity);
//        cvCusRequest = findViewById(R.id.cv_cus_request);

    }

    private void listeners() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();
            });
            cvCustomerComplaints.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(AhMerchCustomerserviceActivity.this, CustomerComplaintsListActivity.class);
    //                intent.putExtra("intentFlag", "before");
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
            });

            cvcustomerRequest.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (transaction_id.equals("0")) {
                    } else {
                        Intent intent = new Intent(AhMerchCustomerserviceActivity.this, CustomerRequestActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("fromPage", fromPage);
                        startActivity(intent);
                    }
                }
            });

            cvfoc.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(AhMerchCustomerserviceActivity.this, CustomerFocActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage",fromPage);
                    startActivity(intent);
                }
            });
            cvDisputeRequest.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(AhMerchCustomerserviceActivity.this, DisputeRequestHomeActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
            });

            cvcreditnoterequest.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(AhMerchCustomerserviceActivity.this, CreditNoteRequestHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
            });
            cvReturnRequest.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(AhMerchCustomerserviceActivity.this, ReturnRequestHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage",fromPage);
                    startActivity(intent);
                }
            });
            cvfeedback.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(AhMerchCustomerserviceActivity.this, FeedbackHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage","ah");
                    startActivity(intent);
                }
            });
    //        cvCusRequest.setOnClickListener(new View.OnClickListener() {
    //            @Override
    //            public void onClick(View v) {
    //                Intent intent = new Intent(AhMerchCustomerserviceActivity.this, CustomerRequestActivity.class);
    //                intent.putExtra("customer_id", customer_id);
    //                intent.putExtra("transaction_id", transaction_id);
    //                intent.putExtra("fromPage","ah");
    //                startActivity(intent);
    //            }
    //        });

        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.customer_services));

    }

    private void enableButton() {
        float CustComplaintsCount= CustomerGenComplaintsTableAdapter.getInvoiceCount(transaction_id);
        if(CustComplaintsCount> 0){
            cvCustomerComplaints.setEnabled(true);
            cvCustomerComplaints.setAlpha(1f);
        }else{
            cvCustomerComplaints.setEnabled(false);
            cvCustomerComplaints.setAlpha(0.5f);
        }
        float CusRequest= NewRequestTableAdapter.getCusRequestCount(transaction_id);
        float CusRequestClosed= NewRequestTableAdapter.getCusRequestCountClosed();
        if(CusRequest > 0 || CusRequestClosed > 0){
            cvcustomerRequest.setEnabled(true);
            cvcustomerRequest.setAlpha(1f);
        }else{
            cvcustomerRequest.setEnabled(false);
            cvcustomerRequest.setAlpha(0.5f);
        }
        float scheWICount =  TransactionIDTableAdapter.getCount(transaction_id,"SHWI");
        float scheWOICount =  TransactionIDTableAdapter.getCount(transaction_id,"SHWOI");
        if(scheWICount > 0 || scheWOICount > 0){
            cvReturnRequest.setEnabled(true);
            cvReturnRequest.setAlpha(1f);
        }else{
            cvReturnRequest.setEnabled(false);
            cvReturnRequest.setAlpha(0.5f);
        }
        float disputeCount =  TransactionIDTableAdapter.getCount(transaction_id,"DSR");

        if(disputeCount > 0 ){
            cvDisputeRequest.setEnabled(true);
            cvDisputeRequest.setAlpha(1f);
        }else{
            cvDisputeRequest.setEnabled(false);
            cvDisputeRequest.setAlpha(0.5f);
        }

//        ArrayList<BrochureDataModel> brochure_list = BrochureTableAdapter.getAllBrochure(customer_id);
//        if(brochure_list.size() == 0){
//            cvBrochure.setEnabled(false);
//            cvBrochure.setAlpha(0.5f);
//        }else {
//            cvBrochure.setEnabled(true);
//            cvBrochure.setAlpha(1f);
//        }

        float creditNoteCount =  TransactionIDTableAdapter.getCount(transaction_id,"CRN");
        if(creditNoteCount > 0 ){

            cvcreditnoterequest.setEnabled(true);
            cvcreditnoterequest.setAlpha(1f);
        }else{
            cvcreditnoterequest.setEnabled(false);
            cvcreditnoterequest.setAlpha(0.5f);
        }


        float cfocCount =  TransactionIDTableAdapter.getCount(transaction_id,"CFOC");
        if (cfocCount > 0) {
            cvfoc.setEnabled(true);
            cvfoc.setAlpha(1f);
        }else {
            cvfoc.setEnabled(false);
            cvfoc.setAlpha(0.5f);
        }
        float gfbcount =  FeedbackImageTableAdapter.getInvoiceCount(transaction_id);
        float pfbc =  ProductFeedbackImageTableAdapter.getInvoiceCount(transaction_id);

        if(gfbcount > 0 || pfbc > 0){
            cvfeedback.setEnabled(true);
            cvfeedback.setAlpha(1f);
        }else{
            cvfeedback.setEnabled(false);
            cvfeedback.setAlpha(0.5f);
        }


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