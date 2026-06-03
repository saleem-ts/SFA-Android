package com.product.sfa.KPIs.FieldserviceKpi.ServiceJobKpi;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.ServiceFieldsKeys;
import static com.product.sfa.utils.volley.Constants.ServiceFieldsPHP;
import static com.product.sfa.utils.volley.Constants.ServiceFieldsTag;

public class PreviousJobListActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {
    View ablView;
    RelativeLayout rl_back;
    TextView tvTitle,tvcount,tvnodota;
    RecyclerView rv_completed_request;
    PreviousJobListAdapter previousjob;
    String req_id,cusname,cuscode,serialno,assettype,jobno;
    private ArrayList<ServiceJobKpiModel> jobDetailData = new ArrayList<>();

    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_previous_job_list);
        cast();
        listerners();
        initValuesToViews();
        getintentvalues();
        initItemsRecyclerView();
        getDetailData();
    }
    private void listerners(){
        rl_back.setOnClickListener(view -> {
            finish();
        });
    }
    private  void getintentvalues(){
        req_id = getIntent().getStringExtra("ReqID");
        cuscode=getIntent().getStringExtra("Cus_code");
        cusname=getIntent().getStringExtra("Cus_name");
        serialno=getIntent().getStringExtra("SerialNo");
        assettype=getIntent().getStringExtra("AssetType");
        jobno=getIntent().getStringExtra("jobno");
    }
    private void cast() {
        ablView = findViewById(R.id.abl_customer_selection);
        tvTitle = ablView.findViewById(R.id.tv_activity_title);
        rl_back = ablView.findViewById(R.id.rl_back);
        tvcount = findViewById(R.id.tv_job_count);
        tvnodota=findViewById(R.id.tv_no_data);
        progressBar = new ProgressBar(this);

    }
    public void getDetailData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + ServiceFieldsPHP)
                    .setListener(this)
                    .setKeys(ServiceFieldsKeys)
                    .setValues(new String[]{req_id})
                    .setTag(ServiceFieldsTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }
    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.previous_service_jobs));

    }
    private void initItemsRecyclerView() {
        rv_completed_request = findViewById(R.id.rv_completed_request);
        setCustomerLayoutManager();
        previousjob = new PreviousJobListAdapter( this, jobDetailData);
        rv_completed_request.setAdapter(previousjob);
    }


    private void setCustomerLayoutManager() {
        rv_completed_request.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
        case ServiceFieldsTag: {
            if (response.contains(Constants.JSON_NO_DATA)) {
                tvnodota.setVisibility(View.VISIBLE);
                tvnodota.setText(getResources().getString(R.string.previous_job_details_not_available));

                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

            } else {
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.ServiceFieldsJson,
                        Constants.JSON_ARRAY_RESULT);

                for (String[] re : res) {
                    String JobHeaderJson = "{\"JobHeader\":" + re[10] + "}";
                    String[][] resNew = CustomVolleyRequest.returnResponse(JobHeaderJson, Constants.ServiceFieldsJsonDetail,
                            Constants.JSON_ARRAY_JOB);
                    if (resNew.length > 0) {
                        for (int j = 0; j < resNew.length; j++) {

                            ServiceJobKpiModel model1 = new ServiceJobKpiModel();
                            model1.setJobID(resNew[j][0]);
                            model1.setJobNumber(resNew[j][1]);
                            model1.setAssetTypeCode(resNew[j][2]);
                            model1.setEstimateStartTime(resNew[j][9]);
                            model1.setEstimateEndTime(resNew[j][10]);
                            model1.setDuration(resNew[j][8]);
                            model1.setActualStartTime(resNew[j][12]);
                            model1.setActualEndTime(resNew[j][12]);
                            model1.setActual_Duration(resNew[j][12]);
                            model1.setCusname(cusname);
                            model1.setCuscode(cuscode);
                            model1.setSerialNo(serialno);
                            model1.setAssetTypeCode(assettype);
                            model1.setRequestCode(req_id);
                            jobDetailData.add(model1);
                        }
                        tvcount.setText(String.valueOf(jobDetailData.size()));
                        previousjob.notifyDataSetChanged();
                        if ("0".equals(tvcount)) {
                            tvnodota.setVisibility(View.VISIBLE);
                            tvnodota.setText(getResources().getString(R.string.previous_job_details_not_available));
                        }
                    }

                }

                if (progressBar.isShowing()) {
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}