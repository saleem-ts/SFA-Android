package com.product.sfa.customer.customeroperation.KPI.lastvisit.orderheaderlv;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.lastVisitHeaderOrderPHP;
import static com.product.sfa.utils.volley.Constants.lastVisitHeaderOrderRequestKeys;
import static com.product.sfa.utils.volley.Constants.lastVisitHeaderOrderTag;

public class OrderRequestLVHeaderActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    private ArrayList<CollectionHeaderDataModel> collectionHeaderDataModel = new ArrayList<>();


    private RecyclerView rvOrderRequestList;
    ImageView ivBack;
    TextView tvActivityTitle, tvNoData, tvOrderCount, tvOrderAmount, tvDate, tvTime;
    RelativeLayout rl_title,rlBack;
    View albView;
    ProgressBar progressBar;
    String customer_id,date,time,isPage;
    private LogFile logFile;
    private OrderRequestLVHeaderAdapter orderRequestLVHeaderAdapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_order_request_l_v_header);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getLastVisitData();
            listeners();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            date = getIntent().getStringExtra("date");
            time = getIntent().getStringExtra("time");
            isPage = getIntent().getStringExtra("isPage");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        date = savedInstanceState.getString("date");
        time = savedInstanceState.getString("time");
        isPage = savedInstanceState.getString("isPage");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("date", date);
        outState.putString("time", time);
        outState.putString("isPage", isPage);
    }

    private void getLastVisitData() {

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + lastVisitHeaderOrderPHP)
                    .setListener(this)
                    .setKeys(lastVisitHeaderOrderRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(),customer_id,getString(R.string.datakey)})
                    .setTag(lastVisitHeaderOrderTag)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }

        tvDate.setText(date);
        tvTime.setText(time);

    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_title = albView.findViewById(R.id.rl_title);
            tvNoData = findViewById(R.id.tv_nodata_order_request_last_visit);
            rvOrderRequestList = findViewById(R.id.rv_order_request_last_visit);
            tvDate = findViewById(R.id.tv_date_order_request_last_visit);
            tvTime = findViewById(R.id.tv_time_order_request_last_visit);
            tvOrderCount = findViewById(R.id.tv_count_order_request_last_visit);
            tvOrderAmount = findViewById(R.id.tv_amount_order_request_last_visit);
            progressBar = new ProgressBar(this);
            new DismissKeyboard(this, findViewById(R.id.rl_order_request_last_visit));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.Last_Visit));
    }

    private void initCustomerRecyclerView() {
        try {
            rvOrderRequestList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            orderRequestLVHeaderAdapter = new OrderRequestLVHeaderAdapter(this, collectionHeaderDataModel, isPage);
            rvOrderRequestList.setAdapter(orderRequestLVHeaderAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void clearData() {
        collectionHeaderDataModel.clear();
        orderRequestLVHeaderAdapter.notifyDataSetChanged();
    }


    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }
    private void showAlertDialog (String title, String description, String postiveBtn, String negtiveBtn, String tag,Object supplementaryValues){

        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (String.valueOf(tag).equals(Constants.lastVisitHeaderOrderTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.lastVisitHeaderOrderPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.lastVisitHeaderOrderJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        clearData();
                        double total = 0.00;
                        for (int i = 0; i < res.length; i++) {
                            CollectionHeaderDataModel model = new CollectionHeaderDataModel();
                            model.setOrder_id(res[i][0]);
                            model.setOrderNumber(res[i][1]);
                            model.setCreate_date(res[i][2]);
                            model.setCreate_date_time(res[i][3]);
                            model.setGrandTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][4]))));
                            collectionHeaderDataModel.add(model);
                            total = total + (Double.valueOf(res[i][4]));
                        }
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        tvOrderCount.setText(String.valueOf(collectionHeaderDataModel.size()));
//                    tvOrderAmount.setText(String.format("%.2f", total) + " ");
                        tvOrderAmount.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total) + " ");
                        orderRequestLVHeaderAdapter.notifyDataSetChanged();
                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.lastVisitHeaderOrderPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                    }
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(lastVisitHeaderOrderTag)){
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.lastVisitHeaderOrderPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }
    }
}