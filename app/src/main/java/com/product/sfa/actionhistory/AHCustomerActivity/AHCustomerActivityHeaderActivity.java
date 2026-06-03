package com.product.sfa.actionhistory.AHCustomerActivity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.product.sfa.R;
import com.product.sfa.actionhistory.ahfeedback.ActionHistoryDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import java.util.ArrayList;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.getCustomerActvityHeaderKeys;
import static com.product.sfa.utils.volley.Constants.getCustomerActvityHeaderTag;

public class AHCustomerActivityHeaderActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,CustomAlertDialog.OnAlertButtonClickListeners{
    View inventView;
    RelativeLayout rlTitle;
    TextView tvTitle,tvNoData;
    RecyclerView rvTask;
    private ArrayList<AHCustomerActivityDataModel> activityList = new ArrayList<>();
    private AHCustomerActivityHeaderAdapter cusAdapter;
    LanguageManager languageManager;
    ProgressBar progressBar;
    String customer_id,transaction_id,fromPage;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ahcustomer_header);
            getintentvalues();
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

    private void getintentvalues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }
    }

    private void listener() {
        rlTitle.setOnClickListener(view -> {
            finish();
        });

    }

    private void getItemData() {
        try{
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            String cusid;
            if(fromPage.equals("ahcus"))
            {
                cusid=customer_id;

            }
            else{
                cseID="";
                cusid="";
            }
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.getCustomerActvityHeaderPHP)
                        .setKeys(getCustomerActvityHeaderKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId(),cusid,cseID})
                        .setTag(getCustomerActvityHeaderTag)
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
        setCustomerLayoutManager();
        cusAdapter = new AHCustomerActivityHeaderAdapter(this, activityList,fromPage,transaction_id);
        rvTask.setAdapter(cusAdapter);
    }

    private void setCustomerLayoutManager() {
        rvTask.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );

    }

    private void initValuesToView() {
        tvTitle.setText(getResources().getString(R.string.AH_cus_activity));

    }

    private void cast() {
        inventView = findViewById(R.id.abl_title);
        rlTitle = inventView.findViewById(R.id.rl_title);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        rvTask = findViewById(R.id.cus_task);
        tvNoData = findViewById(R.id.tv_nodata_task);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case getCustomerActvityHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    activityList.clear();
                    cusAdapter.notifyDataSetChanged();
                } else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.getCustomerActvityHeaderJson, Constants.JSON_ARRAY_RESULT);
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    activityList.clear();

                    for (int i = 0; i < res.length; i++) {

                        AHCustomerActivityDataModel model = new AHCustomerActivityDataModel();
                        model.setCusCode(res[i][0]);
                        model.setCusName(res[i][1]);
                        model.setCah_Id(res[i][2]);
                        model.setCah_TransId(res[i][3]);
                        model.setCah_Code(res[i][4]);
                        model.setCah_Name(res[i][5]);
                        model.setCah_Description(res[i][6]);
                        model.setStatus(res[i][7]);
                        model.setStartDate(res[i][8]);
                        model.setEndDate(res[i][9]);
                        model.setDetailCount(res[i][10]);
                        model.setCompletedCount(res[i][11]);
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