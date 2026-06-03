
package com.product.sfa.KPIs.FieldserviceKpi.ServiceJobKpi;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.KPIs.RequiresApi;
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

import static com.product.sfa.utils.volley.Constants.GetAllServiceJobsCountPHP;
import static com.product.sfa.utils.volley.Constants.GetAllServiceJobsCountTag;
import static com.product.sfa.utils.volley.Constants.ServiceJobsPHP;
import static com.product.sfa.utils.volley.Constants.ServiceJobsTag;

public class ServiceJobKpiActivity extends AppCompatActivity  implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {

    View ablView;
    RelativeLayout rl_back;
    TextView tvTitle,tvRange,tvRangeCount,tvNodata,tvTitle1,tvTitle2,tvTitle3,tvTitle4,tvAll,tvOpen,tvActionTaken,tvResolved;
    RecyclerView rvServiceJob;
    CardView cvAll,cvOpen,cvActionTaken,cvResolved;
 String pos="0";
    private Spinner spinnerCat;
    ArrayList<SpinnerDataModel> spinnerCatList;
    SpinnerAdapter SpinnerCatAdapter;
    String spinner;
    ProgressBar progressBar;

    private Spinner statusSpinner;
    SpinnerAdapter statusAdapter;
    private ArrayList<SpinnerDataModel> schList;

    private ServiceJobKpiAdapter serviceJobKpiAdapter;
    private ArrayList<ServiceJobKpiModel> joblist = new ArrayList<>();
    private ArrayList<ServiceJobStatusDataModel> statusList = new ArrayList<>();

    String[] itemcode = {"SRE0021", "DFS0125", "DSF021"};
    String[] itemName = {"Divella Farfelle Pasta 500g offer Pack","Divella Farfelle Pasta 500g offer","Divella Farfelle Pasta 500g offer","Divella Farfelle Pasta 500g offer "};
    String[] itemLabel = {"Open", "Resolve", "Resolve", "Open"};
String status="All";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_job_kpi);
        cast();
        initValuesToViews();
        getCustomerData();
        initItemsRecyclerView();
//        SetValues();
        listners();
        getItemData();
//        setSpinnerCat();

    }

    private void SetValues() {
            ServiceJobStatusDataModel status = new ServiceJobStatusDataModel();
            // Set values to TextViews
            tvAll.setText(status.getAll());
            tvOpen.setText(status.getOpen());
            tvResolved.setText(status.getResolved());
           tvActionTaken.setText(status.getActionTaken());

    }

    private void getCustomerData() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetAllServiceJobsCountPHP)
                    .setKeys(Constants.GetAllServiceJobsCountKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setTag(GetAllServiceJobsCountTag )
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        }

    }

    private void listners() {
        rl_back.setOnClickListener(view -> {
            finish();
        });
        cvAll.setOnClickListener(v -> {
            cvAll.setCardBackgroundColor(Color.parseColor("#CDE8F0"));
            cvOpen.setCardBackgroundColor(Color.parseColor("#ffffff"));
            cvResolved.setCardBackgroundColor(Color.parseColor("#ffffff"));
            cvActionTaken.setCardBackgroundColor(Color.parseColor("#ffffff"));
            status="All";
            serviceJobKpiAdapter.updateList(filter("All"));
        });
        cvOpen.setOnClickListener(v -> {
            cvOpen.setCardBackgroundColor(Color.parseColor("#CDE8F0"));
            cvAll.setCardBackgroundColor(Color.parseColor("#ffffff"));
            cvResolved.setCardBackgroundColor(Color.parseColor("#ffffff"));
            cvActionTaken.setCardBackgroundColor(Color.parseColor("#ffffff"));
            status="Open";
            serviceJobKpiAdapter.updateList(filter("Open"));

        });
        cvActionTaken.setOnClickListener(v -> {
            cvActionTaken.setCardBackgroundColor(Color.parseColor("#CDE8F0"));
            cvOpen.setCardBackgroundColor(Color.parseColor("#ffffff"));
            cvAll.setCardBackgroundColor(Color.parseColor("#ffffff"));
            cvResolved.setCardBackgroundColor(Color.parseColor("#ffffff"));
            status="Action";
            serviceJobKpiAdapter.updateList(filter("Action"));

        });
        cvResolved.setOnClickListener(v -> {
            cvActionTaken.setCardBackgroundColor(Color.parseColor("#ffffff"));
            cvResolved.setCardBackgroundColor(Color.parseColor("#CDE8F0"));
            cvOpen.setCardBackgroundColor(Color.parseColor("#ffffff"));
            cvAll.setCardBackgroundColor(Color.parseColor("#ffffff"));
            status="Resolved";
            serviceJobKpiAdapter.updateList(filter("Resolved"));
        });

        statusSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @RequiresApi(api = Build.VERSION_CODES.O)
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                schList.get(statusSpinner.getSelectedItemPosition()).getId();
                serviceJobKpiAdapter.updateList(filter(status));
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                statusSpinner.clearFocus();
            }
        });
        statusSpinner.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {

            }
        });


//        spinnerCat.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                spinner = spinnerCatList.get(position).getName();
//                if (spinner.equals("All")) {
//                    serviceJobKpiAdapter.updateList(joblist);
//                } else {
//                    serviceJobKpiAdapter.updateList(spiner(position));
//                }
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//
//            }
//        });
//        cv1.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                String name;
//                name=tvTitle.getText().toString();
//                if (name.equals("All")) {
//                    serviceJobKpiAdapter.updateList(joblist);
//                } else {
////                    serviceJobKpiAdapter.updateList(spinnerList);
//                }
//            }



                // Call the adapter's notifyDataSetChanged() method
//                serviceJobKpiAdapter.notifyDataSetChanged();
//            });
        }

    public ArrayList<ServiceJobKpiModel> filter(String searchKey) {
        ArrayList<ServiceJobKpiModel> list = new ArrayList<>();
        for (int i = 0; i < joblist.size(); i++) {
            ServiceJobKpiModel model = joblist.get(i);
            Log.d("Status",model.getJobStatus());
            Log.d("Sp",model.getJobStatus());
            Log.d("Sp",schList.get(statusSpinner.getSelectedItemPosition()).getCode());
            if (schList.get(statusSpinner.getSelectedItemPosition()).getId().equals("0")){
            if(searchKey.equals("All")){
                list.add(model);
            }
           else if (model.getStatus().contains(searchKey)) {
                list.add(model);
            }
            }
            else{
                if(searchKey.equals("All")&& model.getJobStatus().equals(schList.get(statusSpinner.getSelectedItemPosition()).getCode())){
                    list.add(model);
                }
                else if (model.getStatus().contains(searchKey) && model.getJobStatus().equals(schList.get(statusSpinner.getSelectedItemPosition()).getCode())) {
                    list.add(model);
                }
            }
        }
        tvRangeCount.setText(String.valueOf(list.size()));
        return list;
    }


    private void cast() {
        ablView = findViewById(R.id.abl_customer_selection);
        tvTitle = ablView.findViewById(R.id.tv_activity_title);
        rl_back = ablView.findViewById(R.id.rl_back);

        tvRange = findViewById(R.id.tv_In_Range);
        tvRangeCount = findViewById(R.id.tv_In_Range_count);
        progressBar = new ProgressBar(this);
        tvNodata = findViewById(R.id.tv_no_data);

        tvAll = findViewById(R.id.tv_card_1);
        tvOpen = findViewById(R.id.tv_card_2);
        tvActionTaken = findViewById(R.id.tv_card_3);
        tvResolved = findViewById(R.id.tv_card_4);

        cvAll = findViewById(R.id.cv_dispute_type);
        cvOpen = findViewById(R.id.cv_dispute_type1);
        cvActionTaken = findViewById(R.id.cv_dispute_type2);
        cvResolved = findViewById(R.id.cv_dispute_type4);
        statusSpinner = findViewById(R.id.sp_schedule);


        spinnerCat = findViewById(R.id.sp_dispute_type);
        spinnerCatList = new ArrayList<>();

    }
    private void initValuesToViews() {
        tvTitle.setText("Service Jobs");
        SpinnerDataModel dataModel = new SpinnerDataModel();
        schList = new ArrayList<>();
        String[] data = {"All", "Previous","Today","Future"};
        String[] code = {"A", "P","C","D"};

        for (int i = 0; i < data.length; i++) {
            dataModel = new SpinnerDataModel();
            dataModel.setId(String.valueOf(i));
            dataModel.setName(data[i]);
            dataModel.setCode(code[i]);
            schList.add(dataModel);
        }
        statusAdapter = new SpinnerAdapter(this, schList);
        statusSpinner.setAdapter(statusAdapter);


    }
    private void initItemsRecyclerView() {
        rvServiceJob = findViewById(R.id.rv_completed_request);
        setCustomerLayoutManager();
        serviceJobKpiAdapter = new ServiceJobKpiAdapter( this, joblist);
        rvServiceJob.setAdapter(serviceJobKpiAdapter);

//        rvAssetTypes= findViewById(R.id.rv_service_done_asset);
//        rvAssetTypes.setLayoutManager(new GridLayoutManager(this, 2));
//        serviceJobStatusAdapter= new ServiceJobStatusAdapter(this,statusList);
//        rvAssetTypes.setAdapter(serviceJobStatusAdapter);

//        rvRequest=findViewById(R.id.rv_new_collection);
//        setCustomerLayoutManager();
//        serviceJobKpiAdapter = new ServiceJobKpiAdapter( this,joblist);
//        rvRequest.setAdapter(serviceJobKpiAdapter);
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
        String[] sections = {getResources().getString(R.string.All), getResources().getString(R.string.open), getResources().getString(R.string.action_taken),getResources().getString(R.string.resolved)};
        spinnerCatList.clear();
        for (int i = 0; i < 4; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spinnerCatList.add(model);
        }
        SpinnerCatAdapter = new SpinnerAdapter(ServiceJobKpiActivity.this, spinnerCatList);
        spinnerCat.setAdapter(SpinnerCatAdapter);
    }
    private ArrayList<ServiceJobKpiModel> spiner(int position) {

        ArrayList<ServiceJobKpiModel> spinnerList = new ArrayList<>();
        if (position == 1) {
            for (int i = 0; i < joblist.size(); i++) {
                if (joblist.get(i).getStatus().equalsIgnoreCase("Open")) {
                    spinnerList.add(joblist.get(i));
                }
            }
            tvTitle2.setText(getResources().getString(R.string.open));
            return spinnerList;
        }
        else if (position == 2) {
            for (int i = 0; i < joblist.size(); i++) {
                if (joblist.get(i).getStatus().equalsIgnoreCase("Action Taken")) {
                    spinnerList.add(joblist.get(i));
                }
            }
            tvTitle3.setText(getResources().getString(R.string.action_taken));

            return spinnerList;
        }
        else if (position == 3) {
            for (int i = 0; i < joblist.size(); i++) {
                if (joblist.get(i).getStatus().equalsIgnoreCase("Resolved")) {
                    spinnerList.add(joblist.get(i));
                }
            }
            tvTitle4.setText(getResources().getString(R.string.resolved));

            return spinnerList;
        } else {
            tvTitle.setText(getResources().getString(R.string.All));
            return joblist;
        }

    }
    private void getItemData() {

//        for(int i=0;i< itemName.length;i++)
//        {
//            ServiceJobKpiModel model = new ServiceJobKpiModel();
//
//            model.setItemcode(itemName[i]);
//            model.setItemName(itemcode[i]);
//            model.setItemlabel(itemLabel[i]);
//
//            joblist.add(model); //saving data into arraylist
//
//        }
//        serviceJobKpiAdapter.notifyDataSetChanged(); //notify to the adapater

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + ServiceJobsPHP)
                    .setKeys(Constants.ServiceJobsReqKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setTag(ServiceJobsTag)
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
            case ServiceJobsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    joblist.clear();
                    tvRangeCount.setVisibility(View.VISIBLE);
                    serviceJobKpiAdapter.notifyDataSetChanged();
                } else {

                    tvRangeCount.setVisibility(View.VISIBLE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.ServiceJobsJson, Constants.JSON_ARRAY_RESULT);

                    joblist.clear();


                    for (int i = 0; i < res.length; i++) {

                        ServiceJobKpiModel model = new ServiceJobKpiModel();

                        model.setReqID(res[i][0]);

                        model.setRequestID(res[i][1]);
                        model.setAssetID(res[i][2]);
                        model.setAssetName(res[i][3]);
                        model.setAssetCode(res[i][4]);
                        model.setSerialNo(res[i][5]);
                        model.setComplaintTypeID(res[i][6]);
                        model.setComplaintType(res[i][7]);
                        model.setRemarks(res[i][8]);
                        model.setCus_ID(res[i][9]);
                        model.setImages(res[i][10]);
                        model.setJobID(res[i][11]);
                        model.setJobNumber(res[i][12]);
                        model.setScheduledDate(res[i][13]);
                        model.setStatus(res[i][14]);
                        model.setCreatedDate(res[i][15]);
                        model.setComplaintTitle(res[i][16]);
                        model.setCuscode(res[i][17]);
                        model.setCusname(res[i][18]);
                        model.setJobStatus(res[i][19]);
                        model.setDuration(res[i][20]);
                        model.setActualDuration(res[i][21]);
                        model.setExpectedStartTime(res[i][22]);
                        model.setActualStartTime(res[i][23]);


                        joblist.add(model);
                    }
                    serviceJobKpiAdapter.notifyDataSetChanged();
                    serviceJobKpiAdapter.updateList(filter(status));
                    tvRangeCount.setText(String.valueOf(joblist.size()));
                    progressBar.dismiss();
                }
            }
            break;


            case GetAllServiceJobsCountTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
//                    statusList.clear();
//                    serviceJobKpiAdapter.notifyDataSetChanged();
                } else {

//                    tvRangeCount.setVisibility(View.VISIBLE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetAllServiceJobsCountJson, Constants.JSON_ARRAY_RESULT);
                        tvAll.setText(res[0][0]);
                        tvOpen.setText(res[0][1]);
                        tvResolved.setText(res[0][2]);
                        tvActionTaken.setText(res[0][3]);
                        cvAll.setCardBackgroundColor(Color.parseColor("#CDE8F0"));
                        cvOpen.setCardBackgroundColor(Color.parseColor("#ffffff"));
                        cvResolved.setCardBackgroundColor(Color.parseColor("#ffffff"));
                        cvActionTaken.setCardBackgroundColor(Color.parseColor("#ffffff"));








//                    serviceJobKpiAdapter.notifyDataSetChanged();
//                    tvRangeCount.setText(String.valueOf(joblist.size()));
                        progressBar.dismiss();
                    }
                }
                break;


//        }catch (Exception e){}

        }
    }
    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.ServiceJobsTag) {
            progressBar.dismiss();
        }
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
}