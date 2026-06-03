package com.product.sfa.settlement.orderreport;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.settlement.creditinvoice.CreditInvoiceActivity;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;

public class OrderReportActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners{

    private ArrayList<OrderReportArrayList> orderList = new ArrayList<>();
    private RecyclerView rvItems;
    LanguageManager languageManager;

    ImageView ivBack;
    Button btnNext;
    RelativeLayout rl_title,rlBack;
    TextView tvActivityTitle,tvTotalOrder,tvTotalAmount,tvNoData;
    View albView;
    private OrderReportAdapter orderReportAdapter;
    ProgressBar progressBar;
    private LogFile logFile;

    String[] customerName = {"JW Marriot","Danat Al Ain","Tripenta Vision","The Gateway","Holiday Inn"};
    String[] csTime = {"10 Feb 2021 | 10.30AM","21 Feb 2021 | 11.00AM","25 Feb 2021 | 12.30PM","26 Feb 2021 | 2.30PM","27 Feb 2021 | 10.30AM"};
    String[] orderAmount = {"120.00","100.00","90.00","180.00","85.00"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_report);
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        getCustomerData();
        listener();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        btnNext = findViewById(R.id.btn_next_order_report);
        rl_title = albView.findViewById(R.id.rl_title);
        tvTotalOrder = findViewById(R.id.tv_total_qty_order_report);
        tvTotalAmount = findViewById(R.id.tv_total_amount_order_report);
        tvNoData = findViewById(R.id.tv_nodata_order_report);
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
        languageManager = new LanguageManager(this);

    }

    private void initValuesToViews() {


        tvActivityTitle.setText(getText(R.string.order_report));
    }

    private void initCustomerRecyclerView () {
        rvItems = findViewById(R.id.rv_items_order_report);
        setCustomerLayoutManager();
        orderReportAdapter = new OrderReportAdapter( this, orderList);
        rvItems.setAdapter(orderReportAdapter);
    }
    private void setCustomerLayoutManager () {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    private void getCustomerData() {

        tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.00));
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            OrderSettlementPhpCall();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.OrderSettlementTag, null);
        }

    }

    private void clearData(){
        orderList.clear();
        orderReportAdapter.notifyDataSetChanged();
    }
    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        btnNext.setOnClickListener(view -> {
            Intent intent = new Intent(OrderReportActivity.this, CreditInvoiceActivity.class);
            startActivity(intent);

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
        if (String.valueOf(tag).equals(Constants.OrderSettlementTag)) {
            OrderSettlementPhpCall();
        }

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    private void OrderSettlementPhpCall() {
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.OrderSettlementPHP)
                .setKeys(Constants.OrderSettlementRequestKeys)
//                .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),getString(R.string.datakey)})
                .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),getString(R.string.datakey)})
                .setTag(Constants.OrderSettlementTag)
                .setListener(this)
                .setLogfile(true)
                .start();
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        if (String.valueOf(tag).equals(Constants.OrderSettlementTag)){
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.OrderSettlementPHP);
                    logFile.generateKeyValueLog("Response", response);

                }
                tvTotalOrder.setText(String.valueOf(orderList.size()));
//                showAlertDialog("", "No data available",
//                        "Ok", "", "", null);
                tvNoData.setVisibility(View.VISIBLE);
            }else {
                tvNoData.setVisibility(View.GONE);
                try {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.OrderSettlementJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        clearData();
                        Double totalAmt = 0.00;
                        for (int i = 0; i < res.length; i++) {
                            OrderReportArrayList model = new OrderReportArrayList();
                            model.setOrderAmount(res[i][3]);
                            if (languageManager.getLang().equals("en")) {
                                model.setCustomerName(res[i][1]);
                            } else {
                                model.setCustomerName(res[i][4]);
                            }
                            model.setCsTime(res[i][2]);
                            totalAmt = totalAmt + Double.parseDouble(res[i][3]);
                            tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalAmt));
                            if (res[i][5].equals("HC") || res[i][5].equals("POS") || res[i][5].equals("OP")) {
                                model.setMode("Csh\n" + res[i][5]);
                            } else {
                                model.setMode(res[i][5]);
                            }
                            orderList.add(model);
                        }
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        tvTotalOrder.setText(String.valueOf(orderList.size()));
                        orderReportAdapter.notifyDataSetChanged();
                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.OrderSettlementPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.OrderSettlementPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.OrderSettlementTag)){
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.OrderSettlementPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            tvTotalOrder.setText(String.valueOf(orderList.size()));
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }

    }
}