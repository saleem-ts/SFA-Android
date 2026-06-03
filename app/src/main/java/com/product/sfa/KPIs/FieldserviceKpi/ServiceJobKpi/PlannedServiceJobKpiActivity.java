package com.product.sfa.KPIs.FieldserviceKpi.ServiceJobKpi;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.PlannedServiceJobsPHP;
import static com.product.sfa.utils.volley.Constants.PlannedServiceJobsTag;

public class PlannedServiceJobKpiActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {
    View ablView;
    RelativeLayout rl_back;
    TextView tvTitle,tvRange,tvRangeCount,tvNodata;
    RecyclerView rvServiceJob;

    private Spinner spinnerCat;
    ArrayList<SpinnerDataModel> spinnerCatList;
    SpinnerAdapter SpinnerCatAdapter;
    String spinner;
    ProgressBar progressBar;
    private PlannedServiceJobKpiAdapter plannedserviceJobKpiAdapter;
    private ArrayList<ServiceJobKpiModel> joblist = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_planned_service_job_kpi);
        cast();
        initValuesToViews();
        initItemsRecyclerView();
        getItemData();
        setSpinnerCat();
        listners();
    }
    private void cast() {
        ablView = findViewById(R.id.abl_customer_selection);
        tvTitle = ablView.findViewById(R.id.tv_activity_title);
        rl_back = ablView.findViewById(R.id.rl_back);

        tvRange = findViewById(R.id.tv_In_Range);
        tvRangeCount = findViewById(R.id.tv_In_Range_count);
        progressBar = new ProgressBar(this);
        tvNodata = findViewById(R.id.tv_no_data);

        spinnerCat = findViewById(R.id.sp_dispute_type);
        spinnerCatList = new ArrayList<>();

    }
    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.planned_serive_jobs));

    }
    private void initItemsRecyclerView() {
        rvServiceJob = findViewById(R.id.rv_completed_request);
        setCustomerLayoutManager();
        plannedserviceJobKpiAdapter = new PlannedServiceJobKpiAdapter( this, joblist);
        rvServiceJob.setAdapter(plannedserviceJobKpiAdapter);
    }


    private void setCustomerLayoutManager() {
        rvServiceJob.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    private void setSpinnerCat() {
        String[] sections = {getResources().getString(R.string.All), getResources().getString(R.string.completed), getResources().getString(R.string.pending)};
        spinnerCatList.clear();
        for (int i = 0; i < 3; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spinnerCatList.add(model);
        }
        SpinnerCatAdapter = new SpinnerAdapter(PlannedServiceJobKpiActivity.this, spinnerCatList);
        spinnerCat.setAdapter(SpinnerCatAdapter);
    }
    private ArrayList<ServiceJobKpiModel> spiner(int position) {

        ArrayList<ServiceJobKpiModel> spinnerList = new ArrayList<>();
        if (position == 1) {
            for (int i = 0; i < joblist.size(); i++) {
                if (joblist.get(i).getType().equalsIgnoreCase("Completed")) {
                    spinnerList.add(joblist.get(i));
                }
            }
            tvRangeCount.setText(String.valueOf(spinnerList.size()));
            return spinnerList;
        }
        else if (position == 2) {
            for (int i = 0; i < joblist.size(); i++) {
                if (joblist.get(i).getType().equalsIgnoreCase("Pending")) {
                    spinnerList.add(joblist.get(i));
                }
            }
            tvRangeCount.setText(String.valueOf(spinnerList.size()));
            return spinnerList;
        }
     else {
            return joblist;
        }

    }
    private void listners() {
        rl_back.setOnClickListener(view -> {

            finish();

        });
        spinnerCat.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                spinner = spinnerCatList.get(position).getName();
                if (spinner.equals("All")) {
                    tvRangeCount.setText(String.valueOf(joblist.size()));

                    plannedserviceJobKpiAdapter.updateList(joblist);
                } else {
                    plannedserviceJobKpiAdapter.updateList(spiner(position));
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    private void getItemData() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + PlannedServiceJobsPHP)
                    .setKeys(Constants.PlannedServiceJobsReqKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setTag(PlannedServiceJobsTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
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
            case  PlannedServiceJobsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    joblist.clear();
                    tvRangeCount.setVisibility(View.VISIBLE);
                    plannedserviceJobKpiAdapter.notifyDataSetChanged();
                } else {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvRangeCount.setVisibility(View.VISIBLE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.PlannedServiceJobsJson, Constants.JSON_ARRAY_RESULT);

                    joblist.clear();

                    for (int i = 0; i < res.length; i++) {
                        ServiceJobKpiModel model = new ServiceJobKpiModel();
                        model.setAssetID(res[i][0]);
                        model.setAssetRefName(res[i][1]);
                        model.setSerialNo(res[i][2]);
                        model.setComplaint(res[i][3]);
                        model.setRemarks(res[i][4]);
                        model.setCus_ID(res[i][5]);
                        model.setImages(res[i][6]);
                        model.setStatus(res[i][7]);
                        model.setCreatedDate(res[i][8]);
                        model.setRespondedOn(res[i][9]);
                        model.setRequestCode(res[i][10]);
                        model.setAssetType(res[i][11]);
                        model.setCreatedTime(res[i][12]);
                        model.setAssetTypeId(res[i][13]);
                        model.setComplaintID(res[i][14]);
                        model.setAssetTypeCode(res[i][15]);
                        model.setRequestID(res[i][16]);
                        model.setComplaintType(res[i][17]);
                        model.setCuscode(res[i][18]);
                        model.setCusname(res[i][19]);
                        model.setType(res[i][20]);
                        model.setJobID(res[i][21]);
                     model.setJobNumber(res[i][22]);
                     model.setScheduledDate(res[i][23]);
                     model.setDuration(res[i][24]);
                     model.setEstimateStartTime(res[i][25]);
                     model.setEstimateEndTime(res[i][26]);
                     model.setActualStartTime(res[i][27]);
                     model.setActualEndTime(res[i][28]);
                     model.setActual_Duration(res[i][29]);


                        joblist.add(model);
                    }
                   plannedserviceJobKpiAdapter.notifyDataSetChanged();
                    tvRangeCount.setText(String.valueOf(joblist.size()));
                    progressBar.dismiss();
                }
            }
            break;

        }
//        }catch (Exception e){}




    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == PlannedServiceJobsTag) {
            progressBar.dismiss();
        }
    }
}