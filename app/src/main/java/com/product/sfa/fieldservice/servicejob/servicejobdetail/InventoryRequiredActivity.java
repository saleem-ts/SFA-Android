package com.product.sfa.fieldservice.servicejob.servicejobdetail;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;

import static com.product.sfa.utils.volley.Constants.GetJobInventoryServicesKeys;
import static com.product.sfa.utils.volley.Constants.GetJobInventoryServicesPHP;
import static com.product.sfa.utils.volley.Constants.GetJobInventoryServicesTag;
import static com.product.sfa.utils.volley.Constants.GetServiceJobInvoiceTag;
import static com.product.sfa.utils.volley.Constants.lastThirtyHeaderAPJson;

public class InventoryRequiredActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    View ablCustomerSelection;
    CardView cvSearch;
    TextView tvTitle,tvnodata;
    RecyclerView rvinv_list;
    RelativeLayout rlBack;
    String reqId,isPage="",jobId;
    public ProgressBar progressBar;
    private LogFile logFile;

    private InventoryRequiredAdapter InventoryAdapter;
    private ArrayList<ServiceRequestDetailDataModel> inv_list = new ArrayList<>();
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inventory_required);
        cast();
        getIntentValues();
        listener();
        initValuesToViews();
        initItemsRecyclerView();
        getDetailData();
    }
    private  void  listener(){
        rlBack.setOnClickListener(view -> {
            finish();

        });

    }
    private void cast(){
        ablCustomerSelection = findViewById(R.id.abl_customer_selection);
        rlBack = ablCustomerSelection.findViewById(R.id.rl_back);
        tvTitle = ablCustomerSelection.findViewById(R.id.tv_activity_title);
        cvSearch = findViewById(R.id.cv_search);
        rvinv_list=findViewById(R.id.rv_items_inventory_requirement);
        tvnodata=findViewById(R.id.tv_nodata);
        progressBar = new ProgressBar(this);
        languageManager=new LanguageManager(this);
        if (logFile == null)
            logFile = new LogFile(this);
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("job_id")) {
            jobId = getIntent().getStringExtra("job_id");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }
    private void initValuesToViews() {

        tvTitle.setText(getResources().getString(R.string.required_inventory));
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

    private void initItemsRecyclerView() {
        setCustomerLayoutManager();
        InventoryAdapter= new InventoryRequiredAdapter( this, inv_list);
        rvinv_list.setAdapter(InventoryAdapter);
    }


    private void setCustomerLayoutManager() {
        rvinv_list.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    public void getDetailData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetJobInventoryServicesPHP)
                    .setListener(this)
                    .setKeys(GetJobInventoryServicesKeys)
                    .setValues(new String[]{jobId})
                    .setTag(GetJobInventoryServicesTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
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
            case GetJobInventoryServicesTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    tvnodata.setVisibility(View.VISIBLE);
                } else {
                    tvnodata.setVisibility(View.GONE);
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetJobInventoryServicesJson, Constants.JSON_ARRAY_RESULT);

                        for (int i = 0; i < res.length; i++) {
                            ServiceRequestDetailDataModel model = new ServiceRequestDetailDataModel();
                            model.setInv_Id(res[i][1]);
                            model.setInv_prdCode(res[i][3]);
                            if(languageManager.getLang().equals("en")) {
                                model.setInv_PrdName(res[i][2]);
                            }else{
                                model.setInv_PrdName(res[i][9]);

                            }
                            model.setInv_qty(res[i][6]);
                            model.setInv_Uom(res[i][5]);
                            inv_list.add(model);

                        }
                        InventoryAdapter.notifyDataSetChanged();
                        progressBar.dismiss();
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetJobInventoryServicesPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                    break;
                }

            }

        }



    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case GetJobInventoryServicesTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.GetJobInventoryServicesPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
            }
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
}