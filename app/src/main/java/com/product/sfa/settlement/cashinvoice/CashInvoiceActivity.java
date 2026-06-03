package com.product.sfa.settlement.cashinvoice;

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
import com.product.sfa.R;
import com.product.sfa.settlement.arcollection.ArCollectionSettlementActivity;
import com.product.sfa.settlement.arcollection.ArCollectionSettlementAdapter;
import com.product.sfa.settlement.arcollection.ArCollectionSettlementArrayList;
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

public class CashInvoiceActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<ArCollectionSettlementArrayList> cashList = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack;
    Button btnNext;
    RelativeLayout rl_title,rlBack;
    TextView tvActivityTitle,tvTotal,tvNoData,tvCount;
    View albView;
    ProgressBar progressBar;
    private ArCollectionSettlementAdapter cashAdapter;
    private LogFile logFile;
    LanguageManager languageManager;

    String[] creditInvNo = {"2525668","2525542","2525214","2525748","2524992"};
    String[] creditDate = {"10 Feb 2021 | 10.30AM","21 Feb 2021 | 11.00AM","25 Feb 2021 | 12.30PM","26 Feb 2021 | 2.30PM","27 Feb 2021 | 10.30AM"};
    String[] creditCustomer = {"JW Marriot","Danat Al Ain","Tripenta Vision","The Gateway","Holiday Inn"};
    String[] creditAmount = {"120.00","100.00","90.00","180.00","85.00"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cash_invoice);
        cast();
        initValuesToViews();
        initCustomerRecyclerView ();
        getcustomerdata();
        listener();

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }
    private void initValuesToViews() {

        tvActivityTitle.setText(getText(R.string.cash_invoices));
    }
    private void initCustomerRecyclerView () {
        rvItems = findViewById(R.id.rv_items_cash_invoices);
        setCustomerLayoutManager();
        cashAdapter = new ArCollectionSettlementAdapter( this, cashList);
        rvItems.setAdapter(cashAdapter);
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
    private void getcustomerdata() {

        tvTotal.setText(StartEndDayProcessSharedPref.getCurrency()+" "+ String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00) + " ");
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            CashInvoiceSettlementPhpCall();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.cashInvoiceSettlementTag, null);
        }


    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        btnNext = findViewById(R.id.btn_next_cash_invoices);
        rl_title = albView.findViewById(R.id.rl_title);
        tvTotal = findViewById(R.id.tv_net_cash_cash_invoices_price);
        tvNoData = findViewById(R.id.tv_nodata_cash_invoices);
        tvCount = findViewById(R.id.tv_total_val_cash_invoices_settlement);
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
        languageManager = new LanguageManager(this);

    }
    private void clearData(){
        cashList.clear();
        cashAdapter.notifyDataSetChanged();
    }
    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        btnNext.setOnClickListener(view -> {
//            Intent intent = new Intent(CashInvoiceActivity.this, ReturnReportActivity.class);
//            startActivity(intent);
            Intent intent = new Intent(CashInvoiceActivity.this, ArCollectionSettlementActivity.class);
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
        if (String.valueOf(tag).equals(Constants.cashInvoiceSettlementTag)) {
            CashInvoiceSettlementPhpCall();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void CashInvoiceSettlementPhpCall() {
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.cashInvoiceSettlementPHP)
                .setKeys(Constants.cashInvoiceSettlementRequestKeys)
                .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getString(R.string.datakey)})
                .setTag(Constants.cashInvoiceSettlementTag)
                .setListener(this)
                .setLogfile(true)
                .start();
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.cashInvoiceSettlementTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.cashInvoiceSettlementPHP);
                    logFile.generateKeyValueLog("Response", response);

                }
                //tvTotal.setText(cash_list.size() + " - AED  0.00 ");
//                showAlertDialog("", "No data available",
//                        "Ok", "", "", null);
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                try {
                    tvNoData.setVisibility(View.GONE);
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.cashInvoiceSettlementJson, Constants.JSON_ARRAY_RESULT);
                    tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00) + " ");

                    if (res.length > 0) {
                        clearData();
                        double sum = 0.00;
                        for (int i = 0; i < res.length; i++) {
                            ArCollectionSettlementArrayList model = new ArCollectionSettlementArrayList();
                            model.setArCollNo(res[i][0]);
                            if (languageManager.getLang().equals("en")) {
                                model.setArCustomer(res[i][1]);
                            } else {
                                model.setArCustomer(res[i][4]);
                            }
                            model.setArDate(res[i][2]);
                            model.setArAmount(res[i][3]);
                            model.setArMode(res[i][5]);
                            cashList.add(model);

                            sum = sum + Double.valueOf(res[i][3]);
                        }
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        tvCount.setText(String.valueOf(cashList.size()));
                        tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", sum) + " ");
                        cashAdapter.notifyDataSetChanged();

                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.cashInvoiceSettlementPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.cashInvoiceSettlementPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.cashInvoiceSettlementTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.cashInvoiceSettlementPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }
    }
}