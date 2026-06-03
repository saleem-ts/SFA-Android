package com.product.sfa.settlement.returnreport;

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
import com.product.sfa.R;
import com.product.sfa.settlement.arcollection.ArCollectionSettlementActivity;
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

import static com.product.sfa.utils.MyApplication.URL;

public class ReturnReportActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners {
    private ArrayList<ReturnReportArrayList> return_list = new ArrayList<>();
    private ArrayList<ReturnReportArrayList> filter_return_list = new ArrayList<>();
    private RecyclerView rvItems;
    private Spinner returnSpinner;
    SpinnerAdapter returnAdapter;
    private ArrayList<SpinnerDataModel> spinnerlist;
    ImageView ivBack;
    Button btnNext;
    RelativeLayout rl_title,rlBack;
    TextView tvActivityTitle, tvTotal,tvNoData;
    View albView;
    private ReturnReportAdapter return_adapter;
    ProgressBar progressBar;
    private LogFile logFile;
    LanguageManager languageManager;


    String[] customersName = {"JW Marriot","Danat Al Ain","Tripenta Vision","The Gateway","Holiday Inn"};
    String[] returnNo = {"2525668","2525542","2525214","2525748","2524992"};
    String[] csTime = {"10 Feb 2021 | 10.30AM","21 Feb 2021 | 11.00AM","25 Feb 2021 | 12.30PM","26 Feb 2021 | 2.30PM","27 Feb 2021 | 10.30AM"};
    String[] returnType = {"GR","BR","GR","GR","BR"};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_return_report);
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
        btnNext = findViewById(R.id.btn_next_return_report);
        rl_title = albView.findViewById(R.id.rl_title);
        tvTotal = findViewById(R.id.tv_total_qty_return_report);
        returnSpinner = findViewById(R.id.sp_categories_return_report);
        tvNoData = findViewById(R.id.tv_nodata_return_report);
        spinnerlist = new ArrayList<>();
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
        languageManager = new LanguageManager(this);

    }

    private void initValuesToViews() {

        tvActivityTitle.setText(getResources().getString(R.string.Customer_Return_Report));
    }

    private void setSpinnerDelivery() {
        String[] sections = {getResources().getString(R.string.All),getResources().getString(R.string.Good_Return), getResources().getString(R.string.Bad_Return)};
        for (int i = 0; i < sections.length; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spinnerlist.add(model);
        }
        returnAdapter = new SpinnerAdapter(ReturnReportActivity.this, spinnerlist);
        returnSpinner.setAdapter(returnAdapter);
    }

    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_return_report);
        setCustomerLayoutManager();
        return_adapter = new ReturnReportAdapter(this, filter_return_list);
        rvItems.setAdapter(return_adapter);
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

    private void clearData() {
        return_list.clear();
        return_adapter.notifyDataSetChanged();
    }

    private void getcustomerdata() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            ReturnSettlementPhpCall();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.ReturnSettlementTag, null);
        }
    }


    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        btnNext.setOnClickListener(view -> {
            Intent intent = new Intent(ReturnReportActivity.this, ArCollectionSettlementActivity.class);
            startActivity(intent);

        });
        returnSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                filter_return_list.clear();
                filter_return_list.addAll(filter(position));
                tvTotal.setText(String.valueOf(filter_return_list.size()));
                return_adapter.notifyDataSetChanged();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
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
        if (String.valueOf(tag).equals(Constants.ReturnSettlementTag)) {
            ReturnSettlementPhpCall();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    private void ReturnSettlementPhpCall() {
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.ReturnSettlementPHP)
                .setKeys(Constants.ReturnSettlementRequestKeys)
                .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getString(R.string.datakey)})
                .setTag(Constants.ReturnSettlementTag)
                .setListener(this)
                .setLogfile(true)
                .start();
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.ReturnSettlementTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.ReturnSettlementPHP);
                    logFile.generateKeyValueLog("Response", response);

                }
                setSpinnerDelivery();
                tvTotal.setText(String.valueOf(return_list.size()));
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
                try {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.ReturnSettlementJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        clearData();
                        for (int i = 0; i < res.length; i++) {
                            ReturnReportArrayList model = new ReturnReportArrayList();
                            model.setReturnNo(res[i][0]);
                            if (languageManager.getLang().equals("en")) {
                                model.setCustomersName(res[i][1]);
                            } else {
                                model.setCustomersName(res[i][4]);
                            }
                            model.setCsTime(res[i][2]);
                            model.setReturnType(res[i][3]);
                            return_list.add(model);
                        }
                        setSpinnerDelivery();
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }

                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.ReturnSettlementPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.ReturnSettlementPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.ReturnSettlementTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.ReturnSettlementPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            setSpinnerDelivery();
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }
    }


    public ArrayList<ReturnReportArrayList> filter(int pos) {
        ArrayList<ReturnReportArrayList> list = new ArrayList<>();
        if (pos == 1) {
            for (int i = 0; i < return_list.size(); i++) {
                if (return_list.get(i).getReturnType().equals("GR")) {
                    list.add(return_list.get(i));
                }
            }
            return list;
        } else if (pos == 2) {

            for (int i = 0; i < return_list.size(); i++) {
                if (return_list.get(i).getReturnType().equals("BR")) {
                    list.add(return_list.get(i));
                }
            }
            return list;
        }
        else {
            return return_list;
        }

    }
}