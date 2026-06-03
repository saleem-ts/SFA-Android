package com.product.sfa.settlement.creditinvoice;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.settlement.cashinvoice.CashInvoiceActivity;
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

public class CreditInvoiceActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<CreditInvoiceArrayList> creditList = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack;
    Button btnNext;
    RelativeLayout rl_title,rlBack;
    TextView tvActivityTitle, tvTotal,tvNoData;
    View albView;
    private CreditInvoiceAdapter creditAdapter;
    ProgressBar progressBar;
    private LogFile logFile;
    LanguageManager languageManager;

    String[] creditInvNo = {"2525668","2525542","2525214","2525748","2524992"};
    String[] creditDate = {"10 Feb 2021 | 10.30AM","21 Feb 2021 | 11.00AM","25 Feb 2021 | 12.30PM","26 Feb 2021 | 2.30PM","27 Feb 2021 | 10.30AM"};
    String[] creditCustomer = {"JW Marriot","Danat Al Ain","Tripenta Vision","The Gateway","Holiday Inn"};
    String[] creditAmount = {"120.00","100.00","90.00","180.00","85.00"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_credit_invoice);
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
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

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        btnNext = findViewById(R.id.btn_next_credit_invoices);
        rl_title = albView.findViewById(R.id.rl_title);
        tvTotal = findViewById(R.id.tv_net_rupees_credit_invoices);
        tvNoData = findViewById(R.id.tv_nodata_credit_invoices);
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
        languageManager = new LanguageManager(this);

    }

    private void initValuesToViews() {

        tvActivityTitle.setText(getText(R.string.credit_invoices));
    }

    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_credit_invoices);
        setCustomerLayoutManager();
        creditAdapter = new CreditInvoiceAdapter(this, creditList);
        rvItems.setAdapter(creditAdapter);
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

    private void getcustomerdata() {

        tvTotal.setText(0 + " - "+StartEndDayProcessSharedPref.getCurrency()+" " + String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00) + " ");
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            CreditInvoiceSettlementPhpCall();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.creditInvoiceSettlementTag, null);
        }
    }

    private void clearData() {
        creditList.clear();
        creditAdapter.notifyDataSetChanged();
    }

    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        btnNext.setOnClickListener(view -> {
            Intent intent = new Intent(CreditInvoiceActivity.this, CashInvoiceActivity.class);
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
        if (String.valueOf(tag).equals(Constants.creditInvoiceSettlementTag)) {
            CreditInvoiceSettlementPhpCall();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void CreditInvoiceSettlementPhpCall() {
        Log.d("udp",StartEndDayProcessSharedPref.getUdpId());
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.creditInvoiceSettlementPHP)
                .setKeys(Constants.creditInvoiceSettlementRequestKeys)
                .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getString(R.string.datakey)})
                .setTag(Constants.creditInvoiceSettlementTag)
                .setListener(this)
                .setLogfile(true)
                .start();
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.creditInvoiceSettlementTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.creditInvoiceSettlementPHP);
                    logFile.generateKeyValueLog("Response", response);

                }
//                tvTotal.setText(creditList.size() + " - AED  0.00 ");
//                tvTotal.setText("275.00 AED");
//                showAlertDialog("", "No data available",
//                        "Ok", "", "", null);
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
                try {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.creditInvoiceSettlementJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        clearData();
                        double sum = 0.00;
                        for (int i = 0; i < res.length; i++) {
                            CreditInvoiceArrayList model = new CreditInvoiceArrayList();
                            model.setCreditInvNo(res[i][0]);
                            if (languageManager.getLang().equals("en")) {
                                model.setCreditCustomer(res[i][1]);
                            } else {
                                model.setCreditCustomer(res[i][4]);
                            }
                            model.setCreditDate(res[i][2]);
                            model.setCreditAmount(res[i][3]);
                            creditList.add(model);

                            sum = sum + Double.valueOf(res[i][3]);
                        }
                        if (progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }
                        tvTotal.setText(creditList.size() + " - " + StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", sum) + " ");
                        creditAdapter.notifyDataSetChanged();

                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.creditInvoiceSettlementPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.creditInvoiceSettlementPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.creditInvoiceSettlementTag)) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.creditInvoiceSettlementPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }
    }

}