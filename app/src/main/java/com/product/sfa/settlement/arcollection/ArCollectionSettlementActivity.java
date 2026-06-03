package com.product.sfa.settlement.arcollection;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.settlement.advpayment.AdvPaymentSettlementActivity;
import com.product.sfa.R;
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
import static com.product.sfa.utils.volley.Constants.arSettlementPHP;
import static com.product.sfa.utils.volley.Constants.arSettlementRequestKeys;
import static com.product.sfa.utils.volley.Constants.arSettlementTag;

public class ArCollectionSettlementActivity extends AppCompact implements
        CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<ArCollectionSettlementArrayList> arList = new ArrayList<>();
    private ArrayList<ArCollectionSettlementArrayList> filterARList = new ArrayList<>();
    private RecyclerView rvItems;
    private Spinner arSpinner;
    SpinnerAdapter arAdapter;
    private ArrayList<SpinnerDataModel> spinnerArList;
    ImageView ivBack;
    Button btnNext;
    RelativeLayout rl_title,rlBack;
    TextView tvActivityTitle, tvTotalCash, tvNetAr, tvTotalCheque,tvChequeCount,tvNoData;
    View albView;
    private ArCollectionSettlementAdapter arSettlementAdapter;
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
                    .setUrl(URL + arSettlementPHP)
                    .setListener(this)
                    .setKeys(arSettlementRequestKeys)
                    .setValues(new String[]{
                            StartEndDayProcessSharedPref.getUdpId(),
                            getString(R.string.datakey)
                    })
                    .setTag(arSettlementTag)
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
        tvNetAr = findViewById(R.id.tv_aed3_settlement);
        tvTotalCheque = findViewById(R.id.tv_aed2_settlement);
        tvNoData = findViewById(R.id.tv_nodata_ar_Collection_settlement);
        arSpinner = findViewById(R.id.sp_categories_ar_Collection_settlement);
        spinnerArList = new ArrayList<>();
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
        languageManager = new LanguageManager(this);

    }


    private void initValuesToViews() {

        tvActivityTitle.setText(getText(R.string.ar_collection));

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
            spinnerArList.add(model);
        }
        arAdapter = new SpinnerAdapter(ArCollectionSettlementActivity.this, spinnerArList);
        arSpinner.setAdapter(arAdapter);
    }


    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_ar_Collection_settlement);
        rvItems.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        arSettlementAdapter = new ArCollectionSettlementAdapter(this, filterARList);
        rvItems.setAdapter(arSettlementAdapter);
    }


    private void clearData() {
        arList.clear();
        arSettlementAdapter.notifyDataSetChanged();
    }

    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        btnNext.setOnClickListener(view -> {
            Intent intent = new Intent(ArCollectionSettlementActivity.this, AdvPaymentSettlementActivity.class);
            startActivity(intent);

        });

        arSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//                if (spinnerArList.get(position).getName().equals(getResources().getString(R.string.All))) {
//                    filterARList.clear();
//                    filterARList.addAll(arList);
//                    arSettlementAdapter.notifyDataSetChanged();
//                } else if (spinnerArList.get(position).getName().equals(getResources().getString(R.string.Cash))) {
//                    filterARList.clear();
//                    filterARList.addAll(filter("Csh"));
//                    arSettlementAdapter.notifyDataSetChanged();
//                } else if (spinnerArList.get(position).getName().equals(getResources().getString(R.string.Cheque))) {
//                    filterARList.clear();
//                    filterARList.addAll(filter("Chq"));
//                    arSettlementAdapter.notifyDataSetChanged();
//                }
                if (spinnerArList.get(position).getName().equals(getResources().getString(R.string.All))) {
                    filterARList.clear();
                    filterARList.addAll(arList);
                    arSettlementAdapter.notifyDataSetChanged();
                } else if (spinnerArList.get(position).getName().equals(getResources().getString(R.string.Cash_hc))) {
                    filterARList.clear();
                    filterARList.addAll(filter("HC"));
                    arSettlementAdapter.notifyDataSetChanged();
                }
                else if (spinnerArList.get(position).getName().equals(getResources().getString(R.string.Cash_pos))) {
                    filterARList.clear();
                    filterARList.addAll(filter("POS"));
                    arSettlementAdapter.notifyDataSetChanged();
                }
                else if (spinnerArList.get(position).getName().equals(getResources().getString(R.string.Cash_op))) {
                    filterARList.clear();
                    filterARList.addAll(filter("OP"));
                    arSettlementAdapter.notifyDataSetChanged();
                }
                else if (spinnerArList.get(position).getName().equals(getResources().getString(R.string.Cheque))) {
                    filterARList.clear();
                    filterARList.addAll(filter("Chq"));
                    arSettlementAdapter.notifyDataSetChanged();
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
            case arSettlementTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
//                    showAlertDialog("", "No data available", "OK", "", "");
                    tvNoData.setVisibility(View.VISIBLE);
                    if(logFile != null){
                        logFile.generateHeadLineLog( arSettlementPHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                    progressBar.dismiss();
                    setSpinnerCash();
                } else {
                    try {
                        tvNoData.setVisibility(View.GONE);
                        int cshN = 0;
                        int chqN = 0;
                        Double chqT = 0.0;
                        Double cshT = 0.0;

                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.arSettlementJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            ArCollectionSettlementArrayList model = new ArCollectionSettlementArrayList();
                            model.setArCollNo(res[i][0]);
                            if (languageManager.getLang().equals("en")) {
                                model.setArCustomer(res[i][1]);
                                model.setArBank(res[i][4]);
                            } else {
                                model.setArCustomer(res[i][8]);
                                model.setArBank(res[i][9]);
                            }
                            model.setArDate(res[i][2]);
//                        if(res[i][3].equals("Csh")){
//                            model.setArMode(res[i][3]+"-"+res[i][10]);
//                        }
//                        else {
//                            model.setArMode(res[i][3]);
//                        }
                            model.setArMode(res[i][3] + "\n" + res[i][10]);
                            model.setArSubType(res[i][10]);
                            model.setArChequeNo(res[i][5]);
                            model.setArChequeDate(res[i][6]);
                            model.setArAmount(res[i][7]);
                            arList.add(model);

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
                        tvNetAr.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", d));
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.arSettlementPHP);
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
            case arSettlementTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "eee");
                if(logFile != null){
                    logFile.generateHeadLineLog( arSettlementPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                progressBar.dismiss();
            }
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

    public ArrayList<ArCollectionSettlementArrayList> filter(String mode) {
        ArrayList<ArCollectionSettlementArrayList> list = new ArrayList<>();
        for (int i = 0; i < arList.size(); i++) {
            ArCollectionSettlementArrayList model = arList.get(i);
//            if (model.getArMode().equals(mode)) {
//                list.add(model);
//            }
            if(mode.equals("Chq")) {
                if (model.getArMode().equals(mode)) {
                    list.add(model);
                }
            }
            else {
                if (model.getArSubType().equals(mode)) {
                    list.add(model);
                }
            }
        }
        return list;
    }
}