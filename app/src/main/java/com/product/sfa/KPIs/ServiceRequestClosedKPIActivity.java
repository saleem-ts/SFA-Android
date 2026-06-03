package com.product.sfa.KPIs;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.KPIs.FieldserviceKpi.ServiceRequestKpi.ServiceRequestKpiAdapter;
import com.product.sfa.KPIs.FieldserviceKpi.ServiceRequestKpi.ServiceRequestKpiModel;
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
import java.util.LinkedHashMap;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.ClosedServiceRequestsPHP;
import static com.product.sfa.utils.volley.Constants.ClosedServiceRequestsTag;
import static com.product.sfa.utils.volley.Constants.ServiceRequestsPHP;
import static com.product.sfa.utils.volley.Constants.ServiceRequestsTag;

public class ServiceRequestClosedKPIActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {

    View ablView;
    RelativeLayout rl_back;
    TextView tvTitle,tvRange,tvRangeCount,tvNodata;
    RecyclerView rvServiceJob;

    private Spinner spinnerCat,spinnerCusData;
    ArrayList<SpinnerDataModel> spinnerCatList,spCusList;
    SpinnerAdapter SpinnerCatAdapter,spCustomer;
    String spinner;
    ProgressBar progressBar;


    private ServiceRequestKpiAdapter serviceRequestKpiAdapter;
    private ArrayList<ServiceRequestKpiModel> joblist = new ArrayList<>();

    String[] itemcode = {"SRE0021", "DFS0125", "DSF021"};
    String[] itemName = {"Divella Farfelle Pasta 500g offer Pack","Divella Farfelle Pasta 500g offer","Divella Farfelle Pasta 500g offer","Divella Farfelle Pasta 500g offer "};
    String[] itemLabel = {"Open", "Resolve", "Resolve", "Open"};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_request_closed_k_p_i);
        cast();
        initValuesToViews();
        initItemsRecyclerView();
        getItemData();
        setSpinnerCat();
        listners();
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
                    serviceRequestKpiAdapter.updateList(joblist);
                } else {
                    serviceRequestKpiAdapter.updateList(spiner(position));
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        spinnerCusData.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (spCusList.size() > 0) {

                    spinnerFilter(spCusList.get(spinnerCusData.getSelectedItemPosition()).getId());
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }
    private void spinnerFilter(String cusId){
        try {
            if (joblist.size() > 0) {
                ArrayList<ServiceRequestKpiModel> list = new ArrayList<>();
                for (int i = 0; i < joblist.size(); i++) {
                    ServiceRequestKpiModel model = joblist.get(i);
                    if (cusId.equals("0")) {
                        list.add(model);
                    } else if (!(cusId.equals("0"))) {
                        if (cusId.equals(model.getCus_ID())) {
                            list.add(model);
                        }
                    }
                }
                serviceRequestKpiAdapter.updateList(list);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                tvRangeCount.setText(String.valueOf(list.size()));
//                if (list.size() == 0) {
//                    tvNoData.setVisibility(View.VISIBLE);
//                } else {
//                    tvNoData.setVisibility(View.GONE);
//                }
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }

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
        spinnerCusData = findViewById(R.id.sp_customer);
        spinnerCatList = new ArrayList<>();
        spCusList = new ArrayList<>();

    }
    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.completed_service_requests));

    }
    private void initItemsRecyclerView() {
        rvServiceJob = findViewById(R.id.rv_completed_request);
        setCustomerLayoutManager();
        serviceRequestKpiAdapter = new ServiceRequestKpiAdapter( this, joblist);
        rvServiceJob.setAdapter(serviceRequestKpiAdapter);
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
        String[] sections = {getResources().getString(R.string.All), getResources().getString(R.string.open), getResources().getString(R.string.assigned),getResources().getString(R.string.action_taken),getResources().getString(R.string.resolved)};
        spinnerCatList.clear();
        for (int i = 0; i < 5; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spinnerCatList.add(model);
        }
        SpinnerCatAdapter = new SpinnerAdapter(ServiceRequestClosedKPIActivity.this, spinnerCatList);
        spinnerCat.setAdapter(SpinnerCatAdapter);
    }
    private ArrayList<ServiceRequestKpiModel> spiner(int position) {

        ArrayList<ServiceRequestKpiModel> spinnerList = new ArrayList<>();
        if (position == 1) {
            for (int i = 0; i < joblist.size(); i++) {
                if (joblist.get(i).getStatus().equalsIgnoreCase("Open")) {
                    spinnerList.add(joblist.get(i));
                }
            }
            return spinnerList;
        }
        else if (position == 2) {
            for (int i = 0; i < joblist.size(); i++) {
                if (joblist.get(i).getStatus().equalsIgnoreCase("Assigned")) {
                    spinnerList.add(joblist.get(i));
                }
            }
            return spinnerList;
        }
        else if (position == 3) {
            for (int i = 0; i < joblist.size(); i++) {
                if (joblist.get(i).getStatus().equalsIgnoreCase("Action Taken")) {
                    spinnerList.add(joblist.get(i));
                }
            }
            return spinnerList;
        }else if (position == 4) {
            for (int i = 0; i < joblist.size(); i++) {
                if (joblist.get(i).getStatus().equalsIgnoreCase("Resolved")) {
                    spinnerList.add(joblist.get(i));
                }
            }
            return spinnerList;
        }else {
            return joblist;
        }

    }
    private void getItemData() {

//
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + ClosedServiceRequestsPHP)
                    .setKeys(Constants.ClosedServiceRequestsReqKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setTag(ClosedServiceRequestsTag)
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
            case ClosedServiceRequestsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    joblist.clear();
                    tvRangeCount.setVisibility(View.VISIBLE);
                    serviceRequestKpiAdapter.notifyDataSetChanged();
                } else {

                    tvRangeCount.setVisibility(View.VISIBLE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.ClosedServiceRequestsJson, Constants.JSON_ARRAY_RESULT);

                    joblist.clear();

                    for (int i = 0; i < res.length; i++) {
                        ServiceRequestKpiModel model = new ServiceRequestKpiModel();
                        model.setAssetID(res[i][0]);
                        model.setAssetRefName(res[i][1]);
                        model.setSerialNo(res[i][2]);
                        model.setCus_ID(res[i][3]);
                        model.setAssetMandColumns(res[i][4]);
                        model.setStatus(res[i][5]);
                        model.setCreatedDate(res[i][6]);
                        model.setImages(res[i][7]);
                        model.setRemarks(res[i][8]);
                        model.setRespondedOn(res[i][9]);
                        model.setRequestCode(res[i][10]);
                        model.setAssetType(res[i][11]);
                        model.setTroubleShoots(res[i][12]);
                        model.setAssignedRotID(res[i][13]);
                        model.setAssignedRotCode(res[i][14]);
                        model.setAssignedRotName(res[i][15]);
                        model.setAssignedDate(res[i][16]);
                        model.setAssetTypeID(res[i][17]);
                        model.setCreatedTime(res[i][18]);
                        model.setComplaintID(res[i][19]);
                        model.setAssetTypeCode(res[i][20]);
                        model.setComplaint(res[i][21]);
                        model.setRequestID(res[i][22]);
                        model.setSerialNo(res[i][23]);
                        model.setComplaintType(res[i][24]);
                        model.setCuscode(res[i][25]);
                        model.setCusname(res[i][26]);
//                        model.setCompletdOn(res[i][27]);
                        SpinnerDataModel data1 = new SpinnerDataModel();
                        data1.setId(res[i][3]);
                        data1.setName(res[i][25]+"-"+res[i][26]);
                        spCusList.add(data1);
                        joblist.add(model);
                    }
                    serviceRequestKpiAdapter.notifyDataSetChanged();
                    progressBar.dismiss();
                    setCustomerSpinner();
                    tvRangeCount.setText(String.valueOf(joblist.size()));

                }
            }
            break;

        }
//        }catch (Exception e){}


    }

    private void setCustomerSpinner() {
        try {
            ArrayList<SpinnerDataModel> newList = new ArrayList<>();
            LinkedHashMap<String, SpinnerDataModel> map = new LinkedHashMap<>();

            for (SpinnerDataModel element : spCusList) {
                // Use a unique key based on id and name
                String key = element.getId() + "_" + element.getName();

                // If the key is not already present, add the element to the list and map
                if (!map.containsKey(key)) {
                    map.put(key, element);
                    newList.add(element);
                }
            }
            spCusList.clear();
            spCusList.addAll(newList);
            SpinnerDataModel dataModel2 = new SpinnerDataModel();
            dataModel2.setId("0");
            dataModel2.setName(getResources().getString(R.string.select_customer));
            spCusList.add(0, dataModel2);
            spCustomer = new SpinnerAdapter(ServiceRequestClosedKPIActivity.this, spCusList);
            spinnerCusData.setAdapter(spCustomer);

        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.alert), "", "","");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.ClosedServiceRequestsTag) {
            progressBar.dismiss();
        }
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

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
                .setListener(this)
                .isCancelable(false)
                .show();
    }
}