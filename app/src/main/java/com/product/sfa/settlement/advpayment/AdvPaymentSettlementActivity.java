package com.product.sfa.settlement.advpayment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.settlement.payment.PaymentActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.advPaymentSettlementPHP;
import static com.product.sfa.utils.volley.Constants.advPaymentSettlementRequestKeys;
import static com.product.sfa.utils.volley.Constants.advPaymentSettlementTag;

public class AdvPaymentSettlementActivity extends AppCompact implements
        CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<AdvPaymentSettlementArrayList> advPaymentList = new ArrayList<>();
    private ArrayList<AdvPaymentSettlementArrayList> filterAdvPaymentList = new ArrayList<>();
    private RecyclerView rvItems;
    private Spinner apSpinner;
    SpinnerAdapter apAdapter;
    private ArrayList<SpinnerDataModel> spinnerApList;
    ImageView ivBack;
    Button btnNext;
    RelativeLayout rl_title,rlBack;
    TextView tvActivityTitle, tvTotalCash, tvNetAp, tvTotalCheque,tvChequeCount,tvNoData;
    View albView;
    private AdvPaymentSettlementAdapter advPaymentSettlementAdapter;
    ProgressBar progressBar;
    private LogFile logFile;
    LanguageManager languageManager;
    

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ar_collection_settlement);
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

    private void getcustomerdata() {

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + advPaymentSettlementPHP)
                    .setListener(this)
                    .setKeys(advPaymentSettlementRequestKeys)
                    .setValues(new String[]{
                            StartEndDayProcessSharedPref.getUdpId(),
                            getString(R.string.datakey)
                    })
                    .setTag(advPaymentSettlementTag)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Check_your_network), getResources().getString(R.string.ok), "", "");
        }
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        btnNext = findViewById(R.id.btn_next_ar_Collection_settlement);
        rl_title = albView.findViewById(R.id.rl_title);
        tvTotalCash = findViewById(R.id.tv_aed1_settlement);
        tvChequeCount = findViewById(R.id.tv_tot_cheque_count_ar_collection_settlement);
        tvNetAp = findViewById(R.id.tv_aed3_settlement);
        tvTotalCheque = findViewById(R.id.tv_aed2_settlement);
        tvNoData = findViewById(R.id.tv_nodata_ar_Collection_settlement);
        apSpinner = findViewById(R.id.sp_categories_ar_Collection_settlement);
        spinnerApList = new ArrayList<>();
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
        languageManager = new LanguageManager(this);

    }


    private void initValuesToViews() {

        tvActivityTitle.setText(getText(R.string.advance_payment));
        tvChequeCount.setText(getResources().getString(R.string.from_cheques));
        tvTotalCash.setText("0.00");
        tvTotalCheque.setText("0.00");
    }

    private void setSpinnerCash() {
        String[] sections = {getResources().getString(R.string.All), getResources().getString(R.string.Cash_hc),getResources().getString(R.string.Cash_pos),getResources().getString(R.string.Cash_op),getResources().getString(R.string.Cheque)};
        for (int i = 0; i < 5; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spinnerApList.add(model);
        }
        apAdapter = new SpinnerAdapter(AdvPaymentSettlementActivity.this, spinnerApList);
        apSpinner.setAdapter(apAdapter);
    }


    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_ar_Collection_settlement);
        rvItems.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        advPaymentSettlementAdapter = new AdvPaymentSettlementAdapter(this, filterAdvPaymentList);
        rvItems.setAdapter(advPaymentSettlementAdapter);
    }


    private void clearData() {
        advPaymentList.clear();
        advPaymentSettlementAdapter.notifyDataSetChanged();
    }

    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        btnNext.setOnClickListener(view -> {
            Intent intent = new Intent(AdvPaymentSettlementActivity.this, PaymentActivity.class);
            startActivity(intent);

        });

        apSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (spinnerApList.get(position).getName().equals(getResources().getString(R.string.All))) {
                    filterAdvPaymentList.clear();
                    filterAdvPaymentList.addAll(advPaymentList);
                    advPaymentSettlementAdapter.notifyDataSetChanged();
                } else if (spinnerApList.get(position).getName().equals(getResources().getString(R.string.Cash_hc))) {
                    filterAdvPaymentList.clear();
                    filterAdvPaymentList.addAll(filter("HC"));
                    advPaymentSettlementAdapter.notifyDataSetChanged();
                }
                else if (spinnerApList.get(position).getName().equals(getResources().getString(R.string.Cheque))) {
                    filterAdvPaymentList.clear();
                    filterAdvPaymentList.addAll(filter("Chq"));
                    advPaymentSettlementAdapter.notifyDataSetChanged();
                }
                else if (spinnerApList.get(position).getName().equals(getResources().getString(R.string.Cash_op))) {
                    filterAdvPaymentList.clear();
                    filterAdvPaymentList.addAll(filter("OP"));
                    advPaymentSettlementAdapter.notifyDataSetChanged();
                }
                else if (spinnerApList.get(position).getName().equals(getResources().getString(R.string.Cash_pos))) {
                    filterAdvPaymentList.clear();
                    filterAdvPaymentList.addAll(filter("POS"));
                    advPaymentSettlementAdapter.notifyDataSetChanged();
                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case advPaymentSettlementTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    tvNoData.setVisibility(View.VISIBLE);
                    if(logFile != null){
                        logFile.generateHeadLineLog( advPaymentSettlementPHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                    setSpinnerCash();
                } else {
                    try {
                        tvNoData.setVisibility(View.GONE);
                        int cshN = 0;
                        int chqN = 0;
                        Double chqT = 0.0;
                        Double cshT = 0.0;
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.advPaymentSettlementJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            AdvPaymentSettlementArrayList model = new AdvPaymentSettlementArrayList();
                            model.setAdvPaymentNo(res[i][0]);
                            if (languageManager.getLang().equals("en")) {
                                model.setApCustomer(res[i][1]);
                                model.setApBank(res[i][4]);
                            } else {
                                model.setApCustomer(res[i][8]);
                                model.setApBank(res[i][9]);
                            }
                            model.setApDate(res[i][2]);
//                        if(res[i][3].equals("Csh")){
//                            model.setApMode(res[i][3] + "-" + res[i][10]);
//                        }
//                        else {
//                            model.setApMode(res[i][3]);
//                        }
                            model.setApMode(res[i][3] + "\n" + res[i][10]);
                            model.setCashSubType(res[i][10]);
                            model.setApChequeNo(res[i][5]);
                            model.setApChequeDate(res[i][6]);
                            model.setApAmount(res[i][7]);
                            advPaymentList.add(model);

                            if (res[i][3].equals("")) {

                            } else if (res[i][3].equals("Csh")) {
                                cshN = cshN + 1;
                                cshT = cshT + Double.parseDouble(res[i][7]);
                            } else {
                                chqN = chqN + 1;
                                chqT = chqT + Double.parseDouble(res[i][7]);
                            }
                        }
                        progressBar.dismiss();
                        setSpinnerCash();

                        if (String.valueOf(chqN).equals("")) {
                            tvChequeCount.setText("0");
                        } else {
                            tvChequeCount.setText(getResources().getString(R.string.from) + " " + String.valueOf(chqN) + " " + getResources().getString(R.string.cheques));
                        }
                        tvTotalCash.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", cshT));
                        tvTotalCheque.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", chqT));
                        Double d = cshT + chqT;
                        tvNetAp.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", d));

                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.advPaymentSettlementPHP);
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
        switch ((String) tag) {
            case advPaymentSettlementTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "eee");
                if(logFile != null){
                    logFile.generateHeadLineLog( advPaymentSettlementPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }            }
        }
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public ArrayList<AdvPaymentSettlementArrayList> filter(String mode) {
        ArrayList<AdvPaymentSettlementArrayList> list = new ArrayList<>();
        for (int i = 0; i < advPaymentList.size(); i++) {
            AdvPaymentSettlementArrayList model = advPaymentList.get(i);
            if(mode.equals("Chq")) {
                if (model.getApMode().equals(mode)) {
                    list.add(model);
                }
            }
            else {
                if (model.getCashSubType().equals(mode)) {
                    list.add(model);
                }
            }
        }
        return list;
    }
}