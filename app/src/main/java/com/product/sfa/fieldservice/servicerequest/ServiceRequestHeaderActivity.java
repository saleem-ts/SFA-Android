package com.product.sfa.fieldservice.servicerequest;

import static com.product.sfa.utils.volley.Constants.GetServiceRequestsKeys;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestsPHP;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestsTag;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;


import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.Dynamic.AssetListServiceRequestActivity;

import com.product.sfa.fieldservice.servicerequest.closedrequest.ClosedRequestActivity;
import com.product.sfa.fieldservice.servicerequest.servicerequestdetail.ServiceRequestHeaderAdapter;
import com.product.sfa.fieldservice.servicerequest.servicerequestdetail.ServiceRequestHeaderModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.ServiceRequestHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerComplaintsTypeTableAdapter;

import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;


import java.util.ArrayList;

public class ServiceRequestHeaderActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    TextView tvAddNewRequest,tvActivityTitle,tv_nodata;
    ImageView ivAddPlus,ivMenu;
    LinearLayout llLinDivider;
    RecyclerView rvRequest;
    RelativeLayout rlAddRequestService,rlBack;
    View ablCustomerSelection;

    private ServiceRequestHeaderAdapter serviceRequestHeaderAdapter;

    LinearLayoutManager layoutManager;
    private ArrayList<ServiceRequestHeaderModel> serviceRequestHeaderModel = new ArrayList<>();
    private ArrayList<ServiceRequestHeaderModel> serviceRequestHeaderModel1 = new ArrayList<>();
    ProgressBar progressBar;
    private LogFile logFile;

    String customerId, transaction_id, id;

    String[] date={"16 Aug 2021","16 Aug 2021","16 Aug 2021"};
    String[] item={"Samsung 20 Ltr 2 Door Cooler","Samsung 40 Ltr 2 Door Coller","Samsung 40 Ltr 2 Door Cooler"};
    String[] status={"Open","Responded","Updated"};
    String customer_id, transaction_id_backup, customer_code, customer_name,transaction_count,customer_arabic ;
    Animation fadeInAnimation;
     LanguageManager languageManager;

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customerId = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            customer_code = getIntent().getStringExtra("customer_code");
            customer_name = getIntent().getStringExtra("customer_name");
            transaction_count = getIntent().getStringExtra("transaction_count");
            transaction_id_backup = getIntent().getStringExtra("transaction_id");
            customer_arabic = getIntent().getStringExtra("customer_arabic");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_request_header);
        CustomerComplaintsTypeTableAdapter.init(this);
        ServiceRequestHeaderTableAdapter.init(this);
        getIntentValues();
        cast();
        initValuesToViews();
        initRecyclerView();
        getLocalData();
     //   setData();
        listener();
    }

    @Override
    protected void onResume() {
        super.onResume();
        getLocalData();
//        InsertHeaderData();
    }
    private void cast() {
        ablCustomerSelection = findViewById(R.id.abl_customer_selection);
        rlBack = findViewById(R.id.rl_back);
        tvAddNewRequest = findViewById(R.id.tv_add_new_request);
        ivAddPlus = findViewById(R.id.iv_add_plus);
        ivMenu = findViewById(R.id.iv_menu);
        llLinDivider = findViewById(R.id.ll_lin_divider);
        rvRequest = findViewById(R.id.rv_request);
        tvActivityTitle = findViewById(R.id.tv_activity_title);
        rlAddRequestService = findViewById(R.id.rl_add_request_service);
        tv_nodata = findViewById(R.id.tv_nodata);
        progressBar = new  ProgressBar(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        logFile = new LogFile(this);
        languageManager=new LanguageManager(this);

    }

    @Override
    public void onBackPressed() {
//            Intent intent = new Intent(this, FieldServiceDynamicActivity.class);
//            intent.putExtra("customer_id", customerId);
//            intent.putExtra("transaction_id", transaction_id);
//        intent.putExtra("customer_code", customer_code);
//        intent.putExtra("customer_name", customer_name);
//        intent.putExtra("transaction_count", transaction_count);
//        intent.putExtra("customer_arabic", customer_arabic);
//            // intent.putExtra("fromPage", fromPage);
//            startActivity(intent);
      finish();
}



    private void listener() {
        rlBack.setOnClickListener(view -> {
//            Intent intent = new Intent(this, FieldServiceDynamicActivity.class);
//            intent.putExtra("customer_id", customerId);
//            intent.putExtra("transaction_id", transaction_id);
//            intent.putExtra("customer_code", customer_code);
//            intent.putExtra("customer_name", customer_name);
//            intent.putExtra("transaction_count", transaction_count);
//            intent.putExtra("customer_arabic", customer_arabic);
//            startActivity(intent);
            finish();
        });

        rlAddRequestService.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rlAddRequestService.startAnimation(fadeInAnimation);

                Intent intent = new Intent(ServiceRequestHeaderActivity.this, AssetListServiceRequestActivity.class);
                intent.putExtra("customer_id", customerId);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("id", id);
                intent.putExtra("customer_code", customer_code);
                intent.putExtra("customer_name", customer_name);
                intent.putExtra("transaction_count", transaction_count);
                intent.putExtra("customer_arabic", customer_arabic);
                startActivity(intent);
              //  finish();
            }
        });

        ivMenu.setOnClickListener(v -> {
            PopupMenu menuObject = new PopupMenu(this, v);

             menuObject.inflate(R.menu.closed_service_request);

            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                @Override
                public boolean onMenuItemClick(MenuItem item) {
                    switch ((item.getItemId())) {

                        case R.id.View_Closed_Requests:
                                Intent intent = new Intent(ServiceRequestHeaderActivity.this, ClosedRequestActivity.class);
                                intent.putExtra("customer_id",customerId);
                                startActivity(intent);
                    }
                    return true;
                }
            });
            menuObject.show();
        });


    }
    private void initValuesToViews(){
        tvActivityTitle.setText(getResources().getString(R.string.Service_Requests));
        ivMenu.setVisibility(View.VISIBLE);
    }
    private void initRecyclerView() {
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvRequest.setLayoutManager(layoutManager);
        serviceRequestHeaderAdapter = new ServiceRequestHeaderAdapter(serviceRequestHeaderModel, this);
        rvRequest.setAdapter(serviceRequestHeaderAdapter);
    }
    public void setData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl("https://uom-sfa.dev-ts.online/WS/"+ GetServiceRequestsPHP)
                    .setTag(GetServiceRequestsTag)
                    .setListener(this)
                    .setKeys(GetServiceRequestsKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }
 public void getLocalData() {
     serviceRequestHeaderModel.clear();
     ArrayList<ServiceRequestHeaderModel> list = ServiceRequestHeaderTableAdapter.getAllServiceRequest(customerId);
     for (int i = 0; i < list.size(); i++) {
         ServiceRequestHeaderModel model = new ServiceRequestHeaderModel();
         model.setStatus(list.get(i).getStatus());
      //   model.setAsset_Name(CustomerCoolersTableAdapter.getSingleItemName(list.get(i).getAsset_Name()));
         model.setDate(list.get(i).getDate());
         model.setAsset_code(list.get(i).getAsset_code());
         if(languageManager.getLang().equals("en"))
         model.setAsset_type(list.get(i).getAsset_type());
         else
             model.setAsset_type(list.get(i).getAsset_Name());

         model.setReqCode(list.get(i).getReqCode());
         model.setSeq_No(list.get(i).getSeq_No());

         model.setRemark(list.get(i).getRemark());
         model.setCompId(list.get(i).getCompId());
         model.setServiceReqId(list.get(i).getServiceReqId());
         model.setComplaint_title(list.get(i).getComplaint_title());
         model.setAssetId(list.get(i).getAssetId());
//         model.setComplaintType(list.get(i).getComplaintType());
         serviceRequestHeaderModel.add(model);
     }
     serviceRequestHeaderAdapter.notifyDataSetChanged();
     //setData();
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
            case GetServiceRequestsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                    tv_nodata.setVisibility(View.VISIBLE);

                    serviceRequestHeaderAdapter.notifyDataSetChanged();

                } else {
                    try {
                        tv_nodata.setVisibility(View.GONE);
                        serviceRequestHeaderModel1.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceRequestsJson,
                                Constants.JSON_ARRAY_RESULT);
//                    for (int i = 0; i < res.length; i++) {
//                        ServiceRequestHeaderModel model = new ServiceRequestHeaderModel();
//                        model.setAsset_Name(res[i][1]);
//                        model.setAsset_code(res[i][2]);
//                        model.setComplaint(res[i][3]);
//                        model.setStatus(res[i][8]);
//                        model.setDate(res[i][9]);
//                        model.setReqCode(res[i][11]);
//                        serviceRequestHeaderModel.add(model);
//                    }

                        for (int i = 0; i < res.length; i++) {
                            ServiceRequestHeaderModel model = new ServiceRequestHeaderModel();
                            model.setAsset_Name(res[i][1]);
                            model.setAsset_code(res[i][2]);
                            model.setComplaint(res[i][3]);
                            model.setStatus(res[i][8]);
                            model.setDate(res[i][9]);
                            model.setReqCode(res[i][11]);
                            model.setTroubleshoot_id(res[i][13]);
                            model.setSerialNum(res[i][23]);
                            model.setComplaintType(res[i][24]);
                            serviceRequestHeaderModel.add(model);


                            for (int j = 0; j < serviceRequestHeaderModel.size(); j++) {
                                ServiceRequestHeaderModel localModel = serviceRequestHeaderModel.get(j);
                                String webServiceReqCode = res[i][11];
                                String localSeqNo = localModel.getReqCode();
                                if (webServiceReqCode.equals(localSeqNo)) {
                                    localModel.setStatus(res[i][11]);
                                }
                            }
                        }

                        serviceRequestHeaderAdapter.notifyDataSetChanged();
                        progressBar.dismiss();
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetServiceRequestsPHP);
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
        if (tag == GetServiceRequestsTag) {
            if (progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetServiceRequestsPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetServiceRequestsTag);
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
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }
}