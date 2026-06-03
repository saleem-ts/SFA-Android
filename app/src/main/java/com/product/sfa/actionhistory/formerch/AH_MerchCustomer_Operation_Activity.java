package com.product.sfa.actionhistory.formerch;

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
import com.product.sfa.actionhistory.AhMerchOthersActivity;
import com.product.sfa.actionhistory.Ah_Customer_Operation_Activity;
import com.product.sfa.actionhistory.advpayment.AdvPaymentHomeHistoryActivity;
import com.product.sfa.actionhistory.arcollection.ArCollectionHomeHistoryActivity;
import com.product.sfa.actionhistory.collection.CollectionHomeHistoryActivity;
import com.product.sfa.actionhistory.salesjob.InvoiceListActivity;
import com.product.sfa.merchandising.home.MerchandisingHomeActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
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
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.AdvPaymentHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import java.util.ArrayList;

public class AH_MerchCustomer_Operation_Activity extends AppCompatActivity {
    TextView tvCusCode, tvExit,tvCsName, tvStartTime, tvExitTime, tvTitle;
    View albView, custView;
    ImageView iv_back,cvExit;
    RelativeLayout rl_title,rlBack;
    CardView cvMerchandising;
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
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_a_h__merch_customer__operation);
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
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


        cvMerchandising = findViewById(R.id.cv_merchandising_action_history);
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

            cvMerchandising.setOnClickListener(view -> {
                Intent intent = new Intent(AH_MerchCustomer_Operation_Activity.this, MerchHomeAhActivity.class);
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private void enableButton() {

        if(CustomerSurveyHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) || NewRequestTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) ||
                CustomerGenComplaintsTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) || CaptureImageMerchandisingTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id,"before")){
            cvMerchandising.setEnabled(true);
            cvMerchandising.setAlpha(1f);
        }else{
            cvMerchandising.setEnabled(false);
            cvMerchandising.setAlpha(0.5f);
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