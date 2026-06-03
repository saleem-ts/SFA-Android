package com.product.sfa.customer.customeroperation.KPI.lastthirtydays.orderheaderlastthirty;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.orderheaderlv.OrderRequestLVHeaderAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.MonthTillDateHeaderOrderTag;
import static com.product.sfa.utils.volley.Constants.lastThirtyHeaderOrderTag;

public class OrderRequestLastThirtyHeaderActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners {
    private ArrayList<CollectionHeaderDataModel> collectionHeaderDataModels = new ArrayList<>();


    private RecyclerView rvOrderRequestMtdList;
    ImageView ivBack;
    CardView cvDate1, cvDate2;
    TextView tvActivityTitle, tvNoData, tvOrderCount, tvTotalOrderAmount, tvFromDate, tvToDate;
    RelativeLayout rl_title,rlBack;
    View albView;
    String isPage,customer_id;
    private OrderRequestLVHeaderAdapter orderRequestLVHeaderAdapter;
    ProgressBar progressBar;
    private LogFile logFile;


    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_order_request_m_t_d_header);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getcustomerdata();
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

    private void getIntentValues() {
        if (getIntent().hasExtra("isPage")) {
            isPage = getIntent().getStringExtra("isPage");
            customer_id = getIntent().getStringExtra("customer_id");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        isPage = savedInstanceState.getString("isPage");
        customer_id = savedInstanceState.getString("customer_id");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("isPage", isPage);
        outState.putString("customer_id", customer_id);
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    private void getcustomerdata() {
        try {
            if (isPage.equals("orderLastThirty")) {
                getLastThirtyDays();
            } else if (isPage.equals("orderMonthTillDate")) {
                getMonthTillDate();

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


    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_title = albView.findViewById(R.id.rl_title);
            tvNoData = findViewById(R.id.tv_nodata_order_request_last30_days);
            rvOrderRequestMtdList = findViewById(R.id.rv_order_request_last30_days);
            tvOrderCount = findViewById(R.id.tv_count_order_request_last30_days);
            tvTotalOrderAmount = findViewById(R.id.tv_amount_order_request_last30_days);
            tvFromDate = findViewById(R.id.tv_date_order_request_last30_days);
            tvToDate = findViewById(R.id.tv_date2_order_request_last30_days);
            new DismissKeyboard(this, findViewById(R.id.rl_order_request_last30_days));
            progressBar = new ProgressBar(this);
            if (logFile == null)
                logFile = new LogFile(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void initValuesToViews() {
        try {
            if (isPage.equals("orderLastThirty")) {
                tvActivityTitle.setText(getText(R.string.Last_Thirty));

                SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
                Calendar fromCalendar = Calendar.getInstance();
                //    fromCalendar.set(Calendar.DAY_OF_MONTH,1);
                fromCalendar.add(Calendar.DAY_OF_MONTH, -30);
                tvFromDate.setText(dateFormat.format(fromCalendar.getTime()));

                Calendar toCalendar = Calendar.getInstance();
                tvToDate.setText(dateFormat.format(toCalendar.getTime()));
            } else {
                tvActivityTitle.setText(getText(R.string.Month_Till_Date));

                SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
                Calendar fromCalendar = Calendar.getInstance();
                fromCalendar.set(Calendar.DAY_OF_MONTH, 1);
                tvFromDate.setText(dateFormat.format(fromCalendar.getTime()));

                Calendar toCalendar = Calendar.getInstance();
                tvToDate.setText(dateFormat.format(toCalendar.getTime()));
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @TargetApi(Build.VERSION_CODES.O)
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void getLastThirtyDays() {
        try {
            LocalDate now = LocalDate.now();

            LocalDate firstDay = now.minusDays(30);
            DateTimeModel model = new DateTimeModel();
            model.setValue(String.valueOf(now));
            model.setFromFormat(DateTimeModel.YYYY_MM_DD);
            model.setToFormat(DateTimeModel.YYYYMMDD);
            String toDate = DateTimeUtils.parseTwoDateFormats(model);
            DateTimeModel model2 = new DateTimeModel();
            model.setValue(String.valueOf(firstDay));
            model.setFromFormat(DateTimeModel.YYYY_MM_DD);
            model.setToFormat(DateTimeModel.YYYYMMDD);
            String fromDate = DateTimeUtils.parseTwoDateFormats(model);
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + Constants.lastThirtyHeaderOrderPHP)
                        .setKeys(Constants.lastThirtyHeaderOrderRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), fromDate, toDate, customer_id, getString(R.string.datakey)})
                        .setTag(lastThirtyHeaderOrderTag)
                        .setListener(this)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), lastThirtyHeaderOrderTag, null);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @TargetApi(Build.VERSION_CODES.O)
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void getMonthTillDate() {
        try {

            LocalDate now = LocalDate.now();

            LocalDate firstDay = now.with(TemporalAdjusters.firstDayOfMonth());
            DateTimeModel model = new DateTimeModel();
            model.setValue(String.valueOf(now));
            model.setFromFormat(DateTimeModel.YYYY_MM_DD);
            model.setToFormat(DateTimeModel.YYYYMMDD);
            String toDate = DateTimeUtils.parseTwoDateFormats(model);
            DateTimeModel model2 = new DateTimeModel();
            model.setValue(String.valueOf(firstDay));
            model.setFromFormat(DateTimeModel.YYYY_MM_DD);
            model.setToFormat(DateTimeModel.YYYYMMDD);
            String fromDate = DateTimeUtils.parseTwoDateFormats(model);
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + Constants.MonthTillDateHeaderOrderPHP)
                        .setKeys(Constants.MonthTillDateHeaderOrderRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), fromDate, toDate, customer_id, getString(R.string.datakey)})
                        .setTag(MonthTillDateHeaderOrderTag)
                        .setListener(this)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.Try_Again), getResources().getString(R.string.Discard), MonthTillDateHeaderOrderTag, null);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void initCustomerRecyclerView() {
        try {
            rvOrderRequestMtdList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            orderRequestLVHeaderAdapter = new OrderRequestLVHeaderAdapter(this, collectionHeaderDataModels, isPage);
            rvOrderRequestMtdList.setAdapter(orderRequestLVHeaderAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void clearData() {
        collectionHeaderDataModels.clear();
        orderRequestLVHeaderAdapter.notifyDataSetChanged();
    }


    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (String.valueOf(tag).equals(Constants.lastThirtyHeaderOrderTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.lastThirtyHeaderOrderPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.lastThirtyHeaderOrderJson, Constants.JSON_ARRAY_RESULT);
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
                            collectionHeaderDataModels.add(model);
                            total = total + (Double.valueOf(res[i][4]));
                        }
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        tvOrderCount.setText(String.valueOf(collectionHeaderDataModels.size()));
                        tvTotalOrderAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total) + " ");
                        orderRequestLVHeaderAdapter.notifyDataSetChanged();
                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.lastThirtyHeaderOrderPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                    }
                }
            } else if (String.valueOf(tag).equals(Constants.MonthTillDateHeaderOrderTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.MonthTillDateHeaderOrderPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.MonthTillDateHeaderOrderJson, Constants.JSON_ARRAY_RESULT);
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
                            collectionHeaderDataModels.add(model);
                            total = total + (Double.valueOf(res[i][4]));
                        }
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        tvOrderCount.setText(String.valueOf(collectionHeaderDataModels.size()));
                        tvTotalOrderAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total) + " ");
                        orderRequestLVHeaderAdapter.notifyDataSetChanged();
                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.MonthTillDateHeaderOrderPHP);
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
        if (String.valueOf(tag).equals(lastThirtyHeaderOrderTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog(Constants.lastThirtyHeaderOrderPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }else if (String.valueOf(tag).equals(MonthTillDateHeaderOrderTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog(Constants.MonthTillDateHeaderOrderPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }
    }
}
