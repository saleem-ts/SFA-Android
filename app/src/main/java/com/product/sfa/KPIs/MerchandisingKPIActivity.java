package com.product.sfa.KPIs;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerActivity.CustomerActivity;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestActivity;
import com.product.sfa.merchandisingothers.displayagreement.DisplayAgreementHomeActivity;
import com.product.sfa.merchandisingothers.tasks.taskheader.TaskHeaderActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerActivityTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompletedTaskTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerSurveyHeaderTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.displayAgreementCountRequestKeys;
import static com.product.sfa.utils.volley.Constants.displayAgreementCountTag;

public class MerchandisingKPIActivity extends AppCompatActivity implements
        CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    TextView tvSurveyCount,tvTaskCount,tvCusActivityCount,tvCusReqCount,tvDisplayAgreementCount,tvAppBarTitle;
    View inventView;
    RelativeLayout rlBack,rlSurvey,rlCusActivity,rlCusRequest,rlDisplayAgreement,rlTask;
    ProgressBar progressBar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CustomerSurveyHeaderTableAdapter.init(this);
        CompletedTaskTableAdapter.init(this);
        CustomerActivityTableAdapter.init(this);
        NewRequestTableAdapter.init(this);
        setContentView(R.layout.activity_merchandising_k_p_i);
        cast();
        initViewsToViews();
        getMerchandisingData();
        listeners();
    }



    private void initViewsToViews() {
        tvAppBarTitle.setText((R.string.merchandising_dashboard));
    }


    private void cast() {
        inventView =findViewById(R.id.abl_customer_selection);
        tvAppBarTitle=inventView.findViewById(R.id.tv_activity_title);
        rlBack=inventView.findViewById(R.id.rl_back);
        tvSurveyCount = findViewById(R.id.tv_survey_count);
        tvDisplayAgreementCount = findViewById(R.id.tv_count_display_agreement_survey_report);
        tvTaskCount = findViewById(R.id.tv_count_completed_tasks_survey_report);
        tvCusActivityCount= findViewById(R.id.tv_count_customer_activity_survey_report);
        tvCusReqCount= findViewById(R.id.tv_count_customer_requests_survey_report);
        rlSurvey= findViewById(R.id.rl_survey);
        rlDisplayAgreement= findViewById(R.id.rl_display_agreement_survey_report);
        rlTask= findViewById(R.id.rl_completed_tasks_survey_report);
        rlCusActivity= findViewById(R.id.rl_customer_activity_survey_report);
        rlCusRequest= findViewById(R.id.rl_customer_requests_survey_report);
        progressBar = new ProgressBar(this);
    }
    private void getMerchandisingData() {
        getDisplayAgreementCount();

        int surveyCount = CustomerSurveyHeaderTableAdapter.getSurveyCount();
        int taskCount = CompletedTaskTableAdapter.getTaskCount();
        //int cusActivityCount = CusActivityDetailTableAdapter.getcusActivtyCount();
        int cusActivityCount = CustomerActivityTableAdapter.getcusActivtyCount();
        int cusRequestCount = NewRequestTableAdapter.getcusRequestCount();
        tvSurveyCount.setText(String.valueOf(surveyCount));
        tvCusActivityCount.setText(String.valueOf(cusActivityCount));
        tvCusReqCount.setText(String.valueOf(cusRequestCount));
        tvTaskCount.setText(String.valueOf(taskCount));
    }

    private void getDisplayAgreementCount() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.displayAgreementCountPHP)
                    .setKeys(displayAgreementCountRequestKeys)
                    .setValues(new String[]{
                            StartEndDayProcessSharedPref.getUdpId(),
                            getString(R.string.datakey)
                    })
                    .setTag(displayAgreementCountTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();

        } else {
            showAlertDialog(getString(R.string.alert), getString(R.string.No_internet_connection),
                    getString(R.string.ok), "", "");
        }
    }
    private void listeners() {
        rlBack.setOnClickListener(v ->
                finish()
        );
        rlCusActivity.setOnClickListener(v -> {
            Intent intent = new Intent(this, CustomerActivity.class);
            intent.putExtra("customer_id", "");
            intent.putExtra("transaction_id", "");
            intent.putExtra("fromPage", "kpi");
            startActivity(intent);
        });
        rlCusRequest.setOnClickListener(v -> {
            Intent intent = new Intent(this, CustomerRequestActivity.class);
            intent.putExtra("customer_id", "");
            intent.putExtra("transaction_id", "");
            intent.putExtra("fromPage", "kpi");
            startActivity(intent);
        });
        rlTask.setOnClickListener(v -> {
            Intent intent = new Intent(this, TaskHeaderActivity.class);
            intent.putExtra("customer_id", "");
            intent.putExtra("transaction_id", "");
            intent.putExtra("fromPage", "kpi");
            startActivity(intent);
        });
        rlDisplayAgreement.setOnClickListener(v -> {
            Intent intent = new Intent(this, DisplayAgreementHomeActivity.class);
            intent.putExtra("customer_id", "");
            intent.putExtra("transaction_id", "");
            intent.putExtra("fromPage", "kpi");
            startActivity(intent);
        });
        rlSurvey.setOnClickListener(v -> {
            Intent intent = new Intent(this, SurveyHeaderKPIActivity.class);
            startActivity(intent);
        });
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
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
        if(tag.equals(displayAgreementCountTag)){
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            } else {
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.displayAgreementCountJson, Constants.JSON_ARRAY_RESULT);
                if(res[0][0].equals("")){
                    tvDisplayAgreementCount.setText("0");
                }
                else {
                    String displayAgreementCount = res[0][0];
                    tvDisplayAgreementCount.setText(String.valueOf(displayAgreementCount));
                }

                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.displayAgreementCountTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
        }
    }
}