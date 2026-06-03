package com.product.sfa.actionhistory.ahcustomerfoc;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.customerfoc.CustomerFocDatamodel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.AHFocReqPrdDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AHCustomerFOCListKeys;
import static com.product.sfa.utils.volley.Constants.AHCustomerFOCListPHP;
import static com.product.sfa.utils.volley.Constants.AHCustomerFOCListTag;
import static com.product.sfa.utils.volley.Constants.PostCustomerFOCListKeys;

public class AHCustomerFOCActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    private RecyclerView rvFOCRequestList;
    ImageView ivBack;
    TextView tvActivityTitle,tvRequestCount;
    RelativeLayout rl_title,rlBack;
    View albView;
    LanguageManager languageManager;
    ProgressBar progressBar;
    String customer_id,transaction_id,fromPage;
    RecyclerView.LayoutManager layoutManager;
    private ArrayList<CustomerFocDatamodel> customerfoc_req = new ArrayList<>();
    private AHCustomerFOCAdapter CustomerFocAdapter;
    Animation fadeInAnimation;
    private LogFile logFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            AHFocReqPrdDetailsTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ahcustomer_focactivity);
            getIntentValues();
            cast();
            initValuesToViews();
            initRequestRecyclerView();
            listeners();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    @Override
    protected void onResume() {
        clearData();
        GetCustomerFOCList();
        super.onResume();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }
    @Override
    public void onBackPressed() {
        finish();
    }
    private void cast() {
        albView = findViewById(R.id.abl_title);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvRequestCount = findViewById(R.id.tv_open_request_count);
        rl_title = albView.findViewById(R.id.rl_title);
        rvFOCRequestList = findViewById(R.id.rv_open_request_home);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        if (logFile == null)
            logFile = new LogFile(this);

    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getString(R.string.foc_request));

    }

    private void initRequestRecyclerView() {
        setCustomerLayoutManager();

        CustomerFocAdapter = new AHCustomerFOCAdapter(this,customerfoc_req,customer_id);
        rvFOCRequestList.setAdapter(CustomerFocAdapter);
    }
    private void clearData() {
        customerfoc_req.clear();
        CustomerFocAdapter.notifyDataSetChanged();
    }

    private void setCustomerLayoutManager() {
        rvFOCRequestList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });

    }
    private  void GetCustomerFOCList(){
        try{
            String customerId,cseID;
            if(fromPage.equals("ah")){
                customerId = customer_id;
                cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            }   else {
                customerId = "";
                cseID = "";
            }
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + AHCustomerFOCListPHP)
                        .setListener(this)
                        .setKeys(AHCustomerFOCListKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), StartEndDayProcessSharedPref.getUdpId(),customerId,cseID})
                        .setTag(AHCustomerFOCListTag)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
            case AHCustomerFOCListTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }

                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.AHCustomerFOCListJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            CustomerFocDatamodel model = new CustomerFocDatamodel();
                            model.setHeaderId(res[i][0]);
                            model.setFromDate(res[i][1]);
                            model.setToDate(res[i][2]);
                            model.setCreatedDate(res[i][4]);
                            model.setCus_Id(res[i][5]);
                            model.setCus_Code(res[i][6]);
                            if (languageManager.getLang().equals("en")) {
                                model.setCus_Name(res[i][7]);
                            }else {
                                model.setCus_Name(res[i][9]);
                            }
                            customerfoc_req.add(model);

                        }
                        for (String[] re : res) {
                            ProductMappingJson(re[8], re[0]);
                        }
                        tvRequestCount.setText(String.valueOf(customerfoc_req.size()));
                        CustomerFocAdapter.notifyDataSetChanged();
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(AHCustomerFOCListPHP);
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
        switch (String.valueOf(tag)) {
            case Constants.AHCustomerFOCListTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.GetSelectCouponCollectionHeaderTag, null);
                if(logFile != null){
                    logFile.generateHeadLineLog( AHCustomerFOCListPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }

                if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
        }
    }
    private void ProductMappingJson(String prdJsonString,String reqid) {
        try {
            String JobHeaderJson = "{\"FOCListDetail\":" + prdJsonString + "}";
            String[][] resNew = CustomVolleyRequest.returnResponse(JobHeaderJson, Constants.AHCustomerFOCPrdListJson,
                    Constants.JSON_FOCPRD_DETAIL);
            ArrayList<CustomerFocDatamodel> itemmap = new ArrayList<>();
            for (int j = 0; j < resNew.length; j++) {
                CustomerFocDatamodel model = new CustomerFocDatamodel();
                model.setHeaderId(reqid);
                model.setPrdCode(RouteItemsTableAdapter.getSingleItemCode(resNew[j][0]));
                model.setItm_name(RouteItemsTableAdapter.getSingleItemName(resNew[j][0]));
                model.setItm_nameArabic(RouteItemsTableAdapter.getSingleArabicItemName(resNew[j][0]));
                model.setSelectedHigherUom(ItemsUOMTableAdapter.getSingleUomName(resNew[j][1]));
                model.setCaseQty(resNew[j][2]);
                model.setSelectedLowerUom(ItemsUOMTableAdapter.getSingleUomName(resNew[j][3]));
                model.setPieceQty(resNew[j][4]);
                itemmap.add(model);


            }
            AHFocReqPrdDetailsTableAdapter.insertAllTempOrderRequest(itemmap);

        } catch (Exception e) {
            Log.e("Error", "Batch JSON Processing Exception: " + e.getMessage());
        }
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