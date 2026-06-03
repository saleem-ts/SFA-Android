package com.product.sfa.fieldservice.servicejob.serviceJobKpi;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetAssetTypesOfServiceRequestsKeys;
import static com.product.sfa.utils.volley.Constants.GetAssetTypesOfServiceRequestsPHP;
import static com.product.sfa.utils.volley.Constants.GetAssetTypesOfServiceRequestsTag;

import static com.product.sfa.utils.volley.Constants.GetPreviousCNRTag;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestsByAssetTypeKeys;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestsByAssetTypePHP;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestsByAssetTypeTag;

public class ServiceJobKPIActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack,ServiceJobAssetListener{
    RecyclerView rvAssetTypes, rvRequest;
    View inventView;
    RelativeLayout rl_back;
    TextView tvActivityTitle, tvserviceCount,tvNoDataInRange,tvNoDataOutRange,tvNoDataser,tvNoData;
    RelativeLayout rlServiceAsset,rlServiceRequest;
    ProgressBar progressBar;
    private LogFile logFile;


    private ArrayList<AssetTypeServiceDataModel> assetList = new ArrayList<>();
    private ArrayList<ServiceJobKpiDataModel> Service_List = new ArrayList<>();
    private AssetTypeServiceAdapter assetTypeServiceAdapter;
    private ServiceRequestDetailKpiAdapter serviceRequestDetailKpiAdapter;
    LanguageManager languageManager;

    String[] date = {"16 Aug 2021","16 Aug 2021"," 16 Aug 2021"};
    String[] ItemCode = {"SR_BH01_0000149","SR_BH01_0000149" ,"SR_BH01_0000149"};
    String[] ItemName = {"AS1001-Samsung 20Ltr 2 Door Cooler","AS1001-Samsung 20Ltr 2 Door Cooler", "AS1001-Samsung 20Ltr 2 Door Cooler"};
    String[] StatusCount={"5","5","5"};
    String[] Status={"Resolved","OPEN","Created"};
    String[] Count={"5","5","5"};
    String[] Service={"Single Door Cooler","Single Door Cooler","Single Door Cooler"};
     String Customer_id,Transaction_id;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_job_kpiactivity);
        getIntentValue();
        cast();
        initItemsRecyclerView();
        initValuesToView();
        listeners();
        getItemData();
//        getServiceReqData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        getServiceReqData("");
    }

    private void getIntentValue() {
        if (getIntent().hasExtra("customer_id")) {
            Customer_id = getIntent().getStringExtra("customer_id");
            Transaction_id = getIntent().getStringExtra("transaction_id");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    private void getServiceReqData(String AssetTypeID ) {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {


            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetServiceRequestsByAssetTypePHP)
                    .setTag(GetServiceRequestsByAssetTypeTag)
                    .setListener(this)
                    .setKeys(GetServiceRequestsByAssetTypeKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),Customer_id,AssetTypeID})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }
        else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }

    private void getItemData() {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            String customerId;
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetAssetTypesOfServiceRequestsPHP)
                    .setTag(GetAssetTypesOfServiceRequestsTag)
                    .setListener(this)
                    .setKeys(GetAssetTypesOfServiceRequestsKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),Customer_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }
        else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }


//        for(int i=0;i< ItemCode.length;i++)
//        {
//            ServiceJobKpiDataModel model = new ServiceJobKpiDataModel();
//            model.setDate(date[i]);
//            model.setItemCode(ItemCode[i]);
//            model.setItemName(ItemName[i]);
//            model.setStatusCount(StatusCount[i]);
//            model.setStatus(Status[i]);
//
//            Service_List.add(model); //saving data into arraylist
//        }
//        serviceRequestDetailKpiAdapter.notifyDataSetChanged();
//
//        for(int i=0;i< Count.length;i++)
//        {
//            AssetTypeServiceDataModel model = new AssetTypeServiceDataModel();
//            model.setCount(Count[i]);
//            model.setService(Service[i]);
//
//            assetList.add(model); //saving data into arraylist
//        }
//        assetTypeServiceAdapter.notifyDataSetChanged();


    }

    private void listeners() {
        rl_back.setOnClickListener(view -> {

            finish();

        });
    }

    private void initValuesToView() {
        tvActivityTitle.setText(getResources().getString(R.string.service_job_kpi));

    }

    private void initItemsRecyclerView() {
        rvAssetTypes= findViewById(R.id.rv_service_done_asset);
        rvAssetTypes.setLayoutManager(new GridLayoutManager(this, 2));
        assetTypeServiceAdapter= new AssetTypeServiceAdapter(this,assetList);
        rvAssetTypes.setAdapter(assetTypeServiceAdapter);


//        rvRequest= findViewById(R.id.rv_out_Range);
//        rvRequest.setLayoutManager(new LinearLayoutManager(this,LinearLayoutManager.VERTICAL,false));
//        serviceRequestDetailKpiAdapter= new ServiceRequestDetailKpiAdapter(this);
//        rvRequest.setAdapter(serviceRequestDetailKpiAdapter);

        rvRequest=findViewById(R.id.rv_new_collection);
        setCustomerLayoutManager();
        serviceRequestDetailKpiAdapter = new ServiceRequestDetailKpiAdapter( this,Service_List);
        rvRequest.setAdapter(serviceRequestDetailKpiAdapter);

    }

    private void setCustomerLayoutManager() {
        rvRequest.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }


    private void cast() {
        inventView =findViewById(R.id.abl_title);
        rl_back =inventView.findViewById(R.id.rl_back);
        tvActivityTitle =inventView.findViewById(R.id.tv_activity_title);
        tvserviceCount =findViewById(R.id.tv_service_request_count);
        tvNoData =findViewById(R.id.tv_no_data);
        tvNoDataser =findViewById(R.id.tv_no_data2);
        progressBar=new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
        languageManager=new LanguageManager(this);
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
            case GetAssetTypesOfServiceRequestsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
//                    tvNoData.setVisibility(View.VISIBLE);
                    assetTypeServiceAdapter.notifyDataSetChanged();

                } else {
                    try {
                        tvNoData.setVisibility(View.GONE);
                        assetList.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetAssetTypesOfServiceRequestsJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            AssetTypeServiceDataModel model = new AssetTypeServiceDataModel();
                            model.setAssetTypeID(res[i][0]);
                            if(languageManager.getLang().equals("en"))
                                model.setAssetTypeName(res[i][1]);
                            else
                                model.setAssetTypeName(res[i][5]);
                            model.setAssetTypeCode(res[i][2]);
                            model.setPlanogram(res[i][3]);
                            model.setCount(res[i][4]);

                            assetList.add(model);

                        }
                        assetTypeServiceAdapter.notifyDataSetChanged();
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetAssetTypesOfServiceRequestsPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                    progressBar.dismiss();
                }
            }
            break;
            case GetServiceRequestsByAssetTypeTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                    tvNoDataser.setVisibility(View.VISIBLE);
                    serviceRequestDetailKpiAdapter.notifyDataSetChanged();

                } else {
                    try {
                        tvNoDataser.setVisibility(View.GONE);
                        Service_List.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceRequestsByAssetTypeJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            ServiceJobKpiDataModel model = new ServiceJobKpiDataModel();
                            model.setAssetID(res[i][0]);
                            model.setAssetRefName(res[i][1]);
                            model.setComplaint(res[i][2]);
                            model.setRemarks(res[i][3]);
                            model.setCus_ID(res[i][4]);
                            model.setImages(res[i][5]);
                            if(languageManager.getLang().equals("en")) {
                                model.setStatus(res[i][6]);
                                model.setAssetType(res[i][10]);
                            }else{
                                model.setStatus(res[i][21]);
                                model.setAssetType(res[i][20]);
                            }
                            model.setCreatedDate(res[i][7]);
                            model.setRespondedOn(res[i][8]);
                            model.setRequestCode(res[i][9]);
                            model.setTroubleShoots(res[i][11]);
                            model.setCreatedTime(res[i][12]);
                            model.setAssetTypeID(res[i][13]);
                            model.setComplaintID(res[i][14]);
                            model.setAssetTypeCode(res[i][15]);
                            model.setRequestID(res[i][16]);
                            model.setSerialNum(res[i][17]);
                            model.setComplaintID(res[i][18]);
                            model.setJobCount(res[i][19]);
                            Service_List.add(model);

                        }
                        serviceRequestDetailKpiAdapter.notifyDataSetChanged();
                        tvserviceCount.setText(String.valueOf(Service_List.size()));
                        progressBar.dismiss();
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetServiceRequestsByAssetTypePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;



        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetAssetTypesOfServiceRequestsTag) {
            if (progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetAssetTypesOfServiceRequestsPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetAssetTypesOfServiceRequestsTag);
        }
        else if (tag == GetServiceRequestsByAssetTypeTag) {
            if (progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetServiceRequestsByAssetTypePHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetServiceRequestsByAssetTypeTag);
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }

    @Override
    public void callPopup(String Asset) {

           getServiceReqData(Asset);



    }

    @Override
    public void unSelect(String s) {
        getServiceReqData("");
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
}
