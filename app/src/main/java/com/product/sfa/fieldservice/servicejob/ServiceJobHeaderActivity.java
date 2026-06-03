package com.product.sfa.fieldservice.servicejob;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetAssetTypesOfServiceRequestsTag;
import static com.product.sfa.utils.volley.Constants.GetServiceJobsKeys;
import static com.product.sfa.utils.volley.Constants.GetServiceJobsPHP;
import static com.product.sfa.utils.volley.Constants.GetServiceJobsTag;
import static com.product.sfa.utils.volley.Constants.GetServiceQuestionsKeys;
import static com.product.sfa.utils.volley.Constants.GetServiceQuestionsPHP;
import static com.product.sfa.utils.volley.Constants.GetServiceQuestionsTag;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;

import com.product.sfa.fieldservice.servicejob.serviceJobKpi.ServiceJobKPIActivity;

import com.product.sfa.fieldservice.servicerequest.closedrequest.ClosedRequestActivity;
import com.product.sfa.login.LoginSharedPref;

import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.ServiceJobHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

public class ServiceJobHeaderActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        ServiceJobHeaderListener{

    RecyclerView rvApprovals, rvItems;
    View inventView;
    private ArrayList<ServiceJobDataModel> service_list = new ArrayList<>();
    private ArrayList<ServiceJobDataModel> service_list_local = new ArrayList<>();
    private ArrayList<ServiceJobDataModel> in_list = new ArrayList<>();
    private ServiceJobHeaderAdapter inRangeAdapter;
    private ServiceJobHeaderAdapter outRangeAdapter;
    String[] approval_code = {"M1234567","Apple juice 500 Ml"};
    RelativeLayout rl_back;
    TextView tvActivityTitle, tv_out_Range_count,tvNoDataInRange,tvNoDataOutRange;
    String flag="N",customer_id, transaction_id, reqid;
    ImageView ivImage,ivAst,ivMenu;
    RelativeLayout rlL,rlMenu;
    ProgressBar progressBar;
    private LogFile logFile;
    LanguageManager languageManager;

    String StatusLocal;
    String customerId;
    private ArrayList<SpinnerDataModel> spReasonList;
    SpinnerAdapter spReasonAdapter;
    Spinner reason;

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ServiceJobTableAdapter.init(this);
        ServiceJobHeaderTableAdapter.init(this);
        ReasonTableAdapter.init(this);
        setContentView(R.layout.activity_service_job_header);
        getIntentValues();
        cast();
        initItemsRecylerView();
       // getItemData();
        initValuesToViews();
        listners();
        getstatus();



    }


    private void getItemDatafromDB() {
        service_list.clear();
        ArrayList<ServiceJobDataModel> list=ServiceJobHeaderTableAdapter.getAllJobHeaderData(customer_id);
        for (int i = 0; i < list.size(); i++) {
            ServiceJobDataModel model = new ServiceJobDataModel();
            model.setServiceNumber(list.get(i).getRequest_id());
            model.setAsset_id(list.get(i).getAsset_id());
            model.setAssetCode(list.get(i).getAssetCode());
            model.setReq_id(list.get(i).getReq_id());
            reqid =(list.get(i).getReq_id());
            if(languageManager.getLang().equals("en")) {
                model.setAssetName(list.get(i).getAssetName());
                model.setStatus(list.get(i).getStatus());
                model.setAssetSerialNo(list.get(i).getAssetSerialNo());


            }else{
                model.setAssetName(list.get(i).getAssetNameAR());
                model.setStatus(list.get(i).getStatusAr());
                model.setAssetSerialNo(list.get(i).getAssetSerialNo_ar());

            }
            model.setStatusAr(list.get(i).getStatus());

            model.setComplaint_id(list.get(i).getAssetName());
            model.setRemark(list.get(i).getRemark());
            model.setDate(list.get(i).getDate());
            model.setImg(list.get(i).getImg());
            model.setCus_ID(list.get(i).getCus_ID());
            model.setJobId(list.get(i).getJobId());
            model.setJobNumber(list.get(i).getJobNumber());
            model.setComplaintTitle(list.get(i).getComplaintTitle());
            model.setComplaint_id(list.get(i).getComplaint_id());
            model.setScheduled_date(list.get(i).getScheduled_date());
            model.setActualStartTime(list.get(i).getActualStartTime());
            model.setActualEndTime(list.get(i).getActualEndTime());
            model.setEstimateStartTime(list.get(i).getEstimateStartTime());
            model.setEstimateEndTime(list.get(i).getEstimateEndTime());
            model.setActDuration(list.get(i).getActDuration());
            model.setExpDuration(list.get(i).getExpDuration());
            model.setBackendInstruction(list.get(i).getBackendInstruction());
            service_list.add(model);

        }
        outRangeAdapter.notifyDataSetChanged();
        if(service_list.size()>0){
            tvNoDataOutRange.setVisibility(View.GONE);
        }
        else {
            tvNoDataOutRange.setVisibility(View.VISIBLE);
        }
        tv_out_Range_count.setText(String.valueOf(service_list.size()));
    }

    private void setSpinnerReason() {

        spReasonList.clear();
        spReasonList = new ArrayList<>();
        ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("FS");
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.select_reason));
        spReasonList.add(dataModel);
        for (int i = 0; i < location.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(location.get(i).getId());
            data.setName(location.get(i).getReason());
            spReasonList.add(data);
        }

        spReasonAdapter = new com.product.sfa.utils.spinner.SpinnerAdapter(ServiceJobHeaderActivity.this, spReasonList);
        reason.setAdapter(spReasonAdapter);

    }
    private void updateLocalStatus() {
        for (ServiceJobDataModel localModel : service_list_local) {
            for (ServiceJobDataModel serverModel : service_list) {
                if (localModel.getReq_id().equals(serverModel.getReq_id())) {
                    localModel.setStatus(serverModel.getStatus());

                }
            }
        }


        // After updating the local data, you can notify your adapter to refresh the UI.
        outRangeAdapter.notifyDataSetChanged();
    }


    @Override
    protected void onResume() {
        super.onResume();
//        getItemData();
        getItemDatafromDB();
        getstatus();


    }

    private void getstatus() {
        service_list_local.clear();
        service_list_local.addAll(ServiceJobHeaderTableAdapter.getAllJobHeaderData(customer_id));
        outRangeAdapter.notifyDataSetChanged();
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.service_jobs));
        if(in_list.size()>0){
            tvNoDataInRange.setVisibility(View.GONE);
        }
        else {
            tvNoDataInRange.setVisibility(View.VISIBLE);
        }
//        ServiceJobDataModel Status = ServiceJobTableAdapter.getStatus(transaction_id);
//        StatusLocal = Status.getStatus();

    }
    private void listners() {
        rl_back.setOnClickListener(view -> {

         finish();

        });
        rlMenu.setOnClickListener(v -> {
            PopupMenu menuObject = new PopupMenu(this, v);

            menuObject.inflate(R.menu.closed_service_request);

            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                @Override
                public boolean onMenuItemClick(MenuItem item) {
                    switch ((item.getItemId())) {

                        case R.id.View_Closed_Requests:
                            Intent intent = new Intent(ServiceJobHeaderActivity.this, ClosedRequestActivity.class);
                            intent.putExtra("customer_id",customer_id);
                            startActivity(intent);
                    }
                    return true;
                }
            });
            menuObject.show();
        });

        ivAst.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ServiceJobHeaderActivity.this, ServiceJobKPIActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);
            }
        });

    }



    private void cast() {

        inventView =findViewById(R.id.abl_customer_selection);
        rl_back =inventView.findViewById(R.id.rl_back);
        ivMenu = inventView.findViewById(R.id.iv_menu);
        rlMenu = inventView.findViewById(R.id.rl_menu);

        ivAst = inventView.findViewById(R.id.astkpi_image);
        tvActivityTitle =inventView.findViewById(R.id.tv_activity_title);
        tv_out_Range_count =findViewById(R.id.tv_out_Range_count);
        tvNoDataInRange =findViewById(R.id.tv_no_data_in_range_service_job);
        tvNoDataOutRange =findViewById(R.id.tv_no_data_out_range_service_job);
        progressBar = new ProgressBar(this);
        spReasonList = new ArrayList<>();
        if (logFile == null)
            logFile = new LogFile(this);
        languageManager=new LanguageManager(this);
    }

    private void getItemData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW+ GetServiceJobsPHP)
                    .setTag(GetServiceJobsTag)
                    .setListener(this)
                    .setKeys(GetServiceJobsKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }

    private void getQuestionsData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW+ GetServiceQuestionsPHP)
                    .setTag(GetServiceQuestionsTag)
                    .setListener(this)
                    .setKeys(GetServiceQuestionsKeys)
                    .setValues(new String[]{})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }

    private void initItemsRecylerView() {
        rvApprovals= findViewById(R.id.rv_In_Range);
        rvApprovals.setLayoutManager(new LinearLayoutManager(this,LinearLayoutManager.VERTICAL,false));
        inRangeAdapter= new ServiceJobHeaderAdapter( this,in_list,"","");
        rvApprovals.setAdapter(inRangeAdapter);

        rvItems= findViewById(R.id.rv_out_Range);
        rvItems.setLayoutManager(new LinearLayoutManager(this,LinearLayoutManager.VERTICAL,false));
        outRangeAdapter= new ServiceJobHeaderAdapter( this,service_list, transaction_id, customer_id);
        rvItems.setAdapter(outRangeAdapter);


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
            case GetServiceJobsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    outRangeAdapter.notifyDataSetChanged();

                } else {
                    try {
                        service_list.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceJobsJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            ServiceJobDataModel model = new ServiceJobDataModel();
                            model.setServiceNumber(res[i][1]);
                            model.setAsset_id(res[i][2]);
                            model.setAssetCode(res[i][4]);
                            model.setReq_id(res[i][0]);
                            reqid = (res[i][0]);
                            if(languageManager.getLang().equals("en")) {
                                model.setAssetName(res[i][3]);
                                model.setStatus(res[i][11]);

                            }else{
                                model.setAssetName(res[i][24]);
                                model.setStatus(res[i][25]);
                            }
                            model.setComplaint_id(res[i][14]);
//                        if (StatusLocal.contains("Resolved")  || StatusLocal.contains(" ") ){
//                            model.setStatus("Resolved");
//                        }
//                        else{

//                        if( ServiceJobTableAdapter.CheckIsDataAlreadyInDBorNot()){
//                            ServiceJobDataModel Status = ServiceJobTableAdapter.getStatus(res[i][0]);
//                            StatusLocal =Status.getStatus();
//                            if(StatusLocal.contains("Resolved")){
//                               // ServiceJobHeaderTableAdapter.updateStatus(res[i][0], "Resolved");
//                                model.setStatus("Resolved");
//
//                            }
//                        }
//                        else {
//                        }
                            // }

                            model.setDate(res[i][13]);
                            model.setImg(res[i][11]);
                            model.setCus_ID(res[i][10]);
                            model.setScheduled_date(res[i][16]);
                            model.setEstimateStartTime(res[i][18]);
                            model.setEstimateEndTime(res[i][19]);
                            model.setActualStartTime(res[i][20]);
                            model.setActualEndTime(res[i][21]);
                            model.setTotalRequiredParts(res[i][31]);

                            service_list.add(model);
                            //clear table
                            ServiceJobHeaderTableAdapter.insertAllCustomerRequest(model);


//                        else {
//                            model.setStatus(res[i][12]);
//                        }

                        }
                        outRangeAdapter.notifyDataSetChanged();
                        tv_out_Range_count.setText(String.valueOf(service_list.size()));
                        progressBar.dismiss();
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetServiceJobsPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
//
                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetServiceJobsTag) {
            if (progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetServiceJobsPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetServiceJobsTag);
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
    public void onPointerCaptureChanged(boolean hasCapture) {

    }

    @Override
    public void showAlert(String reqId,String JobId) {
        ServiceJobPdfFragment manualStartFragment = new  ServiceJobPdfFragment();
        Bundle bundle = new Bundle();
        bundle.putString("JobId", JobId);
        bundle.putString("customer_id", customer_id);
        bundle.putString("transaction_id", transaction_id);


        manualStartFragment.setArguments(bundle);
        manualStartFragment.show(getSupportFragmentManager(), "ManualStart");

    }

}