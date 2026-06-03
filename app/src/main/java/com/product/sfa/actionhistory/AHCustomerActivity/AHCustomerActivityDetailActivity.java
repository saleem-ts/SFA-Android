package com.product.sfa.actionhistory.AHCustomerActivity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.customerActivity.CustomerActivityDetailAdapter;
import com.product.sfa.merchandisingothers.customerActivity.CustomerTaskDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.getCustomerActvityDetailKeys;
import static com.product.sfa.utils.volley.Constants.getCustomerActvityDetailTag;
import static com.product.sfa.utils.volley.Constants.getCustomerActvityHeaderKeys;
import static com.product.sfa.utils.volley.Constants.getCustomerActvityHeaderTag;

public class AHCustomerActivityDetailActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,CustomAlertDialog.OnAlertButtonClickListeners{
    RecyclerView rvItems;
    View inventView;
    RelativeLayout rl_back;
    TextView tvAppBarTitle, tvStartDate, tvDueDate, tvtaskName, tvTaskDesc, tvCheckPointCount;
    AHCustomerActivityDetailAdapter cusAdapter;
    String startDate, endDate, taskName, taskDesc, chkPointCount, taskId, status,transaction_id,fromPage;
    private ArrayList<AHCustomerActivityDataModel> activityList = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ahcustomer_detail);
            getIntentValues();
            cast();
            initValuesToView();
            initRecyclerView();
            getItemData();
            listener();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("cahid")) {
            startDate = getIntent().getStringExtra("startDate");
            endDate = getIntent().getStringExtra("endDate");
            taskName = getIntent().getStringExtra("cahname");
            taskDesc = getIntent().getStringExtra("cahdes");
            taskId = getIntent().getStringExtra("cahid");
            fromPage = getIntent().getStringExtra("fromPage");
            transaction_id = getIntent().getStringExtra("transaction_id");
        }

    }

    private void listener() {
        rl_back.setOnClickListener(view -> {
            finish();
        });
    }


    private void getItemData() {
        try{
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            if(fromPage.equals("ahcus"))
            {

            }
            else{
                cseID="";
            }

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
    //                progressBar.setCancelable(false);
    //                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.getCustomerActvityDetailPHP)
                        .setKeys(getCustomerActvityDetailKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),taskId,cseID})
                        .setTag(getCustomerActvityDetailTag)
                        .setListener(this)
                        .setLogfile(true)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert),  getResources().getString(R.string.alert),  getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", "");
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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


    private void initRecyclerView() {
        rvItems = findViewById(R.id.rv_customer_activity);
        setCustomerLayoutManager();
        cusAdapter = new AHCustomerActivityDetailAdapter(this, activityList);
        rvItems.setAdapter(cusAdapter);
    }

    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }


    private void initValuesToView() {
        tvAppBarTitle.setText(getResources().getString(R.string.AH_cus_activity_detail));
        tvStartDate.setText(startDate);
        tvDueDate.setText(endDate);
        tvtaskName.setText(taskName);
        tvTaskDesc.setText(taskDesc);

    }

    private void cast() {
        inventView = findViewById(R.id.rl_customer_Activity_parent);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        rl_back = inventView.findViewById(R.id.rl_back);
        tvStartDate = findViewById(R.id.tv_start_date_customer_activity);
        tvDueDate = findViewById(R.id.tv_due_date_customer_activity_seprator);
        tvtaskName = findViewById(R.id.tv_product_launch_customer_activity);
        tvTaskDesc = findViewById(R.id.tv_product_launch_desc_customer_activity);
        tvCheckPointCount = findViewById(R.id.tv_check_points_count_customer_activity);
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case getCustomerActvityDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
//                        if (progressBar.isShowing()) {
//                            progressBar.dismiss();
//                        }
                    activityList.clear();
                    cusAdapter.notifyDataSetChanged();
                } else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.getCustomerActvityDetailJson, Constants.JSON_ARRAY_RESULT);

                    activityList.clear();

                    for (int i = 0; i < res.length; i++) {

                        AHCustomerActivityDataModel model = new AHCustomerActivityDataModel();
                        model.setCad_Id(res[i][0]);
                        model.setCad_Code(res[i][1]);
                        model.setCad_Name(res[i][2]);
                        model.setCad_Description(res[i][3]);
                        model.setCad_Type(res[i][4]);
                        model.setCad_DueDate(res[i][5]);
                        model.setCad_SortOrder(res[i][6]);
                        model.setCadStatus(res[i][7]);
                        activityList.add(model);
                    }
                    cusAdapter.notifyDataSetChanged();

//                        progressBar.dismiss();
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