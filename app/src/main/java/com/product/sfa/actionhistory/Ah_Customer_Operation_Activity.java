package com.product.sfa.actionhistory;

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
import com.product.sfa.actionhistory.advpayment.AdvPaymentHomeHistoryActivity;
import com.product.sfa.actionhistory.arcollection.ArCollectionHomeHistoryActivity;
import com.product.sfa.actionhistory.collection.CollectionHomeHistoryActivity;
import com.product.sfa.actionhistory.salesjob.InvoiceListActivity;
import com.product.sfa.merchandising.home.MerchandisingHomeActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FeedbackImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ProductFeedbackImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.BrochureTableAdapter;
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
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.AdvPaymentHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import java.util.ArrayList;

public class  Ah_Customer_Operation_Activity extends AppCompact {

    TextView tvCusCode, tvExit,tvCsName, tvStartTime, tvExitTime, tvTitle;
    View albView, custView;
    ImageView iv_back,cvExit;
    RelativeLayout rl_title,rlBack;
    CardView cvOrderRequest, cvSalesJob, cvArCollection, cvAdavancePayment, cvMerchandising, cvMerchandisingOthers,cvcustomerservice;
    String cus_id, transaction_id, cus_start_datetime, cus_end_datetime, customer_name, customer_code,
            cus_Arabic;
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            InvoiceHeaderTableAdapter.init(this);
            NewCollectionHeaderTableAdapter.init(this);
            ARCollectionHeaderTableAdapter.init(this);
            AdvancePaymentHeaderTableAdapter.init(this);
            ItemPricingTableAdapter.init(this);
            ItemAvilabiltyTableAdapter.init(this);
            CustomerGenComplaintsTableAdapter.init(this);
            CompetitorActivitiesTableAdapter.init(this);
            CustomerCoolerUpdateTableAdapter.init(this);
            BrochureTableAdapter.init(this);
            CustomerSurveyHeaderTableAdapter.init(this);
            CompletedTaskTableAdapter.init(this);
            OutOfStockHeaderTableAdapter.init(this);
            CaptureImageMerchandisingTableAdapter.init(this);
            InventoryHeaderTableAdapter.init(this);
            CusActivityDetailTableAdapter.init(this);
            NewRequestTableAdapter.init(this);
            CustomerGenComplaintsTableAdapter.init(this);
            NewRequestTableAdapter.init(this);
            TransactionIDTableAdapter.init(this);
            FeedbackImageTableAdapter.init(this);
            ProductFeedbackImageTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ah__customer__operation);
            intentValues();
            cast();
            initValuesToViews();
            listeners();
            enableButton();
            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }



    private void intentValues() {
        if (getIntent().hasExtra("transaction_id")) {
            cus_id = getIntent().getStringExtra("cus_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            cus_start_datetime = getIntent().getStringExtra("cus_start_datetime");
            cus_end_datetime = getIntent().getStringExtra("cus_end_datetime");
            customer_name = getIntent().getStringExtra("customer_name");
            customer_code = getIntent().getStringExtra("customer_code");
            cus_Arabic = getIntent().getStringExtra("cus_Arabic");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }
    }

    private void cast() {
        custView = findViewById(R.id.customer_operation_container);
        tvCusCode = custView.findViewById(R.id.tv_customer_id);
        tvCsName = custView.findViewById(R.id.tv_customer_name);
        albView = findViewById(R.id.abl_customer_selection);
        tvTitle = albView.findViewById(R.id.tv_activity_title);
        iv_back = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        rl_title = albView.findViewById(R.id.rl_title);
        tvCsName = findViewById(R.id.tv_customer_name);
        tvStartTime = findViewById(R.id.tv_start_time);
        tvExitTime = findViewById(R.id.tv_exit_time);
        cvExit = findViewById(R.id.iv_exit);
        tvExit = findViewById(R.id.tv_exit);


        cvOrderRequest = findViewById(R.id.cv_order_request_action_history);
        cvSalesJob = findViewById(R.id.cv_sales_job_action_history);
        cvArCollection = findViewById(R.id.cv_ar_collection_action_history);
        cvMerchandising = findViewById(R.id.cv_merchandising_action_history);
        cvMerchandisingOthers = findViewById(R.id.cv_merchandising_others_action_history);
        cvcustomerservice = findViewById(R.id.cv_Merch_CustomerService);
        cvAdavancePayment = findViewById(R.id.cv_advance_payment_action_history);
        languageManager = new LanguageManager(this);
    }

    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.action_history));
        tvCusCode.setText(customer_code);
        if (languageManager.getLang().equals("en")){
        tvCsName.setText(customer_name);}
        else{
        tvCsName.setText(cus_Arabic);}

        DateTimeModel dateTimeModel = new DateTimeModel();
        dateTimeModel.setValue(cus_start_datetime);
        dateTimeModel.setFromFormat("yyyyMMdd HH:mm:ss");
        dateTimeModel.setToFormat("HH:mm");
        DateTimeModel dateTimeModel2 = new DateTimeModel();
        tvStartTime.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel));

        try {
            dateTimeModel2.setValue(cus_end_datetime);
            dateTimeModel2.setFromFormat("yyyyMMdd HH:mm:ss");
            dateTimeModel2.setToFormat("HH:mm");

            tvExitTime.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel2));

            if(cus_end_datetime.equals(""))
            {
                tvExit.setVisibility(View.GONE);
                cvExit.setVisibility(View.GONE);
                tvExitTime.setVisibility(View.GONE);
            }
        }
        catch (Exception ex)
        {
            tvExit.setVisibility(View.GONE);
            cvExit.setVisibility(View.GONE);
            tvExitTime.setVisibility(View.GONE);
        }



    }

    private void listeners() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();
            });

            cvOrderRequest.setOnClickListener(view -> {
                Intent intent = new Intent(Ah_Customer_Operation_Activity.this, CollectionHomeHistoryActivity.class);
                intent.putExtra("transaction_id",transaction_id);
                intent.putExtra("cus_id",cus_id);
                intent.putExtra("fromPage","CusOp");
                startActivity(intent);

            });

            cvArCollection.setOnClickListener(view -> {
                Intent intent = new Intent(Ah_Customer_Operation_Activity.this, ArCollectionHomeHistoryActivity.class);
                intent.putExtra("transaction_id",transaction_id);
                intent.putExtra("cus_id",cus_id);
                intent.putExtra("fromPage","CusOp");
                startActivity(intent);
            });

            cvSalesJob.setOnClickListener(view -> {
                Intent intent = new Intent(Ah_Customer_Operation_Activity.this, InvoiceListActivity.class);
               intent.putExtra("transaction_id",transaction_id);
               intent.putExtra("cus_id",cus_id);
                intent.putExtra("fromPage","CusOp");
                startActivity(intent);
            });

            cvAdavancePayment.setOnClickListener(view -> {
                Intent intent = new Intent(Ah_Customer_Operation_Activity.this, AdvPaymentHomeHistoryActivity.class);
                intent.putExtra("transaction_id",transaction_id);
                intent.putExtra("cus_id",cus_id);
                intent.putExtra("fromPage","CusOp");
                startActivity(intent);
            });
            cvMerchandising.setOnClickListener(view -> {
                Intent intent = new Intent(Ah_Customer_Operation_Activity.this, MerchandisingHomeActivity.class);
              intent.putExtra("customer_id",cus_id);
              intent.putExtra("transaction_id",transaction_id);
              intent.putExtra("fromPage","ah");

                startActivity(intent);
            });
            cvMerchandisingOthers.setOnClickListener(view -> {
                Intent intent = new Intent(Ah_Customer_Operation_Activity.this, AhMerchOthersActivity.class);
                intent.putExtra("customer_id",cus_id);
                intent.putExtra("transaction_id",transaction_id);
                intent.putExtra("fromPage","ah");
                startActivity(intent);
            });
            cvcustomerservice.setOnClickListener(view -> {
                Intent intent = new Intent(Ah_Customer_Operation_Activity.this, AhMerchCustomerserviceActivity.class);
                intent.putExtra("customer_id",cus_id);
                intent.putExtra("transaction_id",transaction_id);
                intent.putExtra("fromPage","ah");
                startActivity(intent);
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void enableButton() {
        ArrayList<SalesHeaderDataModel> saleJobList = new ArrayList<>();
        saleJobList.addAll(InvoiceHeaderTableAdapter.getInvoiceData("'SL','GR','BR','FC'",transaction_id));
        if(saleJobList.size() == 0){
            cvSalesJob.setEnabled(false);
            cvSalesJob.setAlpha(0.5f);
        }else {
            cvSalesJob.setEnabled(true);
            cvSalesJob.setAlpha(1f);
        }

        ArrayList<CollectionHeaderDataModel> orderReqList = new ArrayList<>();
        orderReqList.addAll(NewCollectionHeaderTableAdapter.getAllCollectionHeaderData(transaction_id));
        if(orderReqList.size() == 0){
            cvOrderRequest.setEnabled(false);
            cvOrderRequest.setAlpha(0.5f);
        }else {
            cvOrderRequest.setEnabled(true);
            cvOrderRequest.setAlpha(1f);
        }

        ArrayList<ARCollectionHeaderDataModel> ArList = new ArrayList<>();
        ArList.addAll(ARCollectionHeaderTableAdapter.getAllArCollectionHeaderData(transaction_id));
        if(ArList.size() == 0){
            cvArCollection.setEnabled(false);
            cvArCollection.setAlpha(0.5f);
        }else {
            cvArCollection.setEnabled(true);
            cvArCollection.setAlpha(1f);
        }

        ArrayList<AdvPaymentHeaderDataModel> advanceList = new ArrayList<>();
        advanceList.addAll(AdvancePaymentHeaderTableAdapter.getAllAdvPaymentHeaderData(transaction_id));
        if(advanceList.size() == 0){
            cvAdavancePayment.setEnabled(false);
            cvAdavancePayment.setAlpha(0.5f);
        }else {
            cvAdavancePayment.setEnabled(true);
            cvAdavancePayment.setAlpha(1f);
        }


        if(ItemPricingTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) || ItemAvilabiltyTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) ||
                 CompetitorActivitiesTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) || OutOfStockHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) ||
                CustomerCoolerUpdateTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)){
            cvMerchandising.setEnabled(true);
            cvMerchandising.setAlpha(1f);
        }else{
            cvMerchandising.setEnabled(false);
            cvMerchandising.setAlpha(0.5f);
        }

//        ArrayList<BrochureDataModel> brochure_list = BrochureTableAdapter.getAllBrochure(cus_id);
//        if(CustomerSurveyHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) || CompletedTaskTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) ||
//                OutOfStockHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) || CaptureImageMerchandisingTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id,"before") ||
//                InventoryHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) || brochure_list.size() != 0){
            if(CustomerSurveyHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) || CompletedTaskTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) ||
                     CaptureImageMerchandisingTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id,"before") ||
                    InventoryHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) || CusActivityDetailTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) ){
            cvMerchandisingOthers.setEnabled(true);
            cvMerchandisingOthers.setAlpha(1f);
        }else{
            cvMerchandisingOthers.setEnabled(false);
            cvMerchandisingOthers.setAlpha(0.5f);
        }
        float CustComplaintsCount= CustomerGenComplaintsTableAdapter.getInvoiceCount(transaction_id);
        float CusRequest= NewRequestTableAdapter.getCusRequestCount(transaction_id);
        float CusRequestClosed= NewRequestTableAdapter.getCusRequestCountClosed();
        float scheWICount =  TransactionIDTableAdapter.getCount(transaction_id,"SHWI");
        float scheWOICount =  TransactionIDTableAdapter.getCount(transaction_id,"SHWOI");
        float disputeCount =  TransactionIDTableAdapter.getCount(transaction_id,"DSR");
        float creditNoteCount =  TransactionIDTableAdapter.getCount(transaction_id,"CRN");
        float cfocCount =  TransactionIDTableAdapter.getCount(transaction_id,"CFOC");
        float gfbcount =  FeedbackImageTableAdapter.getInvoiceCount(transaction_id);
        float pfbc =  ProductFeedbackImageTableAdapter.getInvoiceCount(transaction_id);
        if((gfbcount > 0 || pfbc > 0) ||(cfocCount > 0)|| creditNoteCount > 0|| (disputeCount > 0 )|| (scheWICount > 0 || scheWOICount > 0)|| (CusRequest > 0 || CusRequestClosed > 0)|| (CustComplaintsCount> 0) ){
            cvcustomerservice.setEnabled(true);
            cvcustomerservice.setAlpha(1f);
        }else{
            cvcustomerservice.setEnabled(false);
            cvcustomerservice.setAlpha(0.5f);
        }

    }

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .isCancelable(false)
                .show();
    }


}