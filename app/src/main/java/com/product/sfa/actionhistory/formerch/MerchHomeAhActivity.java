package com.product.sfa.actionhistory.formerch;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.actionhistory.AhMerchOthersActivity;
import com.product.sfa.merchandising.ItemPricing.ItemPricingActivity;
import com.product.sfa.merchandising.competitoractivities.CompetitorActivitiesListingActivity;
import com.product.sfa.merchandising.coolertracking.CoolersActivity;
import com.product.sfa.merchandising.customercomplaints.CustomerComplaintsListActivity;
import com.product.sfa.merchandising.home.ItemAvailability.ItemAvailabilityActivity;
import com.product.sfa.merchandising.home.MerchandisingHomeActivity;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingActivity;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestActivity;
import com.product.sfa.merchandisingothers.survey.SurveyHeaderActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.BrochureTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerCoolersTableAdapter;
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
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomCoolerUpdateDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerCoolersDataModel;

import java.io.File;
import java.util.ArrayList;

public class MerchHomeAhActivity extends AppCompatActivity {

    TextView tvTitle;
    ImageView iv_back;
    View albView;
    RelativeLayout rl_title, rlBack;
    CardView cvComplaints,cvSurvey,cvCusRequest,cvImageCapture;
    String customer_id, transaction_id, fromPage;


    ImageView ivCheckedCusComplaints;
    CustomerDataModel cusData;


    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            CustomerTableAdapter.init(this);
            ItemPricingTableAdapter.init(this);
            ItemAvilabiltyTableAdapter.init(this);
            CustomerGenComplaintsTableAdapter.init(this);
            CompetitorActivitiesTableAdapter.init(this);
            CustomerCoolerUpdateTableAdapter.init(this);
            CustomerCoolersTableAdapter.init(this);
            CustomerSurveyHeaderTableAdapter.init(this);
            CompletedTaskTableAdapter.init(this);
            BrochureTableAdapter.init(this);
            InventoryHeaderTableAdapter.init(this);
            CaptureImageMerchandisingTableAdapter.init(this);
            OutOfStockHeaderTableAdapter.init(this);
            TransactionIDTableAdapter.init(this);
            CusActivityDetailTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            NewRequestTableAdapter.init(this);
            setContentView(R.layout.activity_merch_home_ah);
            getIntentValues();
            cast();
            initValuesToViews();
            listeners();
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            if (fromPage.equals("ah")) {
                enableButton();
            }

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

    @Override
    public void onBackPressed() {
        finish();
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
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);


    }


    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        rl_title = albView.findViewById(R.id.rl_title);
        tvTitle = albView.findViewById(R.id.tv_activity_title);
        iv_back = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        cvComplaints = findViewById(R.id.cv_complaints);
        ivCheckedCusComplaints = findViewById(R.id.iv_check_custCompl);
        cvSurvey = findViewById(R.id.cv_survey);
        cvImageCapture = findViewById(R.id.cv_image_Capture);
        cvCusRequest = findViewById(R.id.cv_cus_request);


    }

    private void listeners() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();
            });
            cvComplaints.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MerchHomeAhActivity.this, CustomerComplaintsListActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
            });
            cvImageCapture.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MerchHomeAhActivity.this, CaptureImageMerchandisingActivity.class);
                    intent.putExtra("intentFlag", "before");
                    intent.putExtra("custID", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
            });
            cvSurvey.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MerchHomeAhActivity.this, SurveyHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
            });
            cvCusRequest.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MerchHomeAhActivity.this, CustomerRequestActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage","ah");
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

    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.Merchandising));

    }

    private void enableButton() {

        if (CustomerGenComplaintsTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)) {
            cvComplaints.setEnabled(true);
            cvComplaints.setAlpha(1f);
        } else {
            cvComplaints.setEnabled(false);
            cvComplaints.setAlpha(0.5f);
        }

        if(CustomerSurveyHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)){
            cvSurvey.setEnabled(true);
            cvSurvey.setAlpha(1f);
        }else{
            cvSurvey.setEnabled(false);
            cvSurvey.setAlpha(0.5f);
        }

        if(NewRequestTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)){
            cvCusRequest.setEnabled(true);
            cvCusRequest.setAlpha(1f);
        }else{
            cvCusRequest.setEnabled(false);
            cvCusRequest.setAlpha(0.5f);
        }

        if(CaptureImageMerchandisingTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id,"before")){
            cvImageCapture.setEnabled(true);
            cvImageCapture.setAlpha(1f);
        }else{
            cvImageCapture.setEnabled(false);
            cvImageCapture.setAlpha(0.5f);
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