package com.product.sfa.customer.customeroperation.KPI.lastvisit.arheaderlv;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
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
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.lastVisitHeaderArPHP;
import static com.product.sfa.utils.volley.Constants.lastVisitHeaderArRequestKeys;
import static com.product.sfa.utils.volley.Constants.lastVisitHeaderArTag;

public class ARLastVisitHeaderActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    private ArrayList<ARCollectionHeaderDataModel> arCollectionHeaderDataModels = new ArrayList<>();



    private RecyclerView rvArList;
    ImageView ivBack;
    TextView tvActivityTitle, tvNoData, tvArCount, tvArAmount, tvDate, tvTime,tvAr;
    RelativeLayout rl_title,rlBack;
    View albView;
    String customer_id,date,time,spinner;
    private LogFile logFile;
    ProgressBar progressBar;
    private ARLastVisitHeaderAdapter arLastVisitHeaderAdapter;
    private Spinner arSpinner;
    SpinnerAdapter arAdapter;
    private ArrayList<SpinnerDataModel> spinnerArList;
    String page;
    LanguageManager languageManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_a_r_last_visit_header);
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
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            date = getIntent().getStringExtra("date");
            time = getIntent().getStringExtra("time");
            page = getIntent().getStringExtra("page");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        date = savedInstanceState.getString("date");
        time = savedInstanceState.getString("time");
        page = savedInstanceState.getString("page");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("date", date);
        outState.putString("time", time);
        outState.putString("page", page);
    }

    @Override
    public void onBackPressed() {
        finish();
    }


    private void getLastVisitData() {

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + lastVisitHeaderArPHP)
                    .setListener(this)
                    .setKeys(lastVisitHeaderArRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(),customer_id,getString(R.string.datakey)})
                    .setTag(lastVisitHeaderArTag)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .setExcludePrinting("arp_Image1")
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
            tvNoData = findViewById(R.id.tv_nodata_ar_last_visit);
            rvArList = findViewById(R.id.rv_ar_last_visit);
            tvDate = findViewById(R.id.tv_date_ar_last_visit);
            tvTime = findViewById(R.id.tv_time_ar_last_visit);
            tvArCount = findViewById(R.id.tv_count_ar_last_visit);
            tvArAmount = findViewById(R.id.tv_amount_ar_last_visit);
            tvAr = findViewById(R.id.tv_ar_last_visit);
            arSpinner = findViewById(R.id.sp_categories_ar_last_visit);
            spinnerArList = new ArrayList<>();
            progressBar = new ProgressBar(this);
            new DismissKeyboard(this, findViewById(R.id.rl_ar_last_visit));
            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }
    private void setSpinnerCash() {
        try {
            String[] sections = {getResources().getString(R.string.All), getResources().getString(R.string.Cash), getResources().getString(R.string.cheque)};
            for (int i = 0; i < 3; i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                model.setName(sections[i]);
                model.setId(String.valueOf(i));
                spinnerArList.add(model);
            }
            arAdapter = new SpinnerAdapter(ARLastVisitHeaderActivity.this, spinnerArList);
            arSpinner.setAdapter(arAdapter);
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
            rvArList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            arLastVisitHeaderAdapter = new ARLastVisitHeaderAdapter(this, arCollectionHeaderDataModels, page);
            rvArList.setAdapter(arLastVisitHeaderAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void clearData() {
        arCollectionHeaderDataModels.clear();
        arLastVisitHeaderAdapter.notifyDataSetChanged();
    }


    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });
            arSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                    spinner = spinnerArList.get(position).getName();
                    if (spinner.equals(getResources().getString(R.string.All))) {
                        int count = 0;
                        double total = 0.00;
                        arLastVisitHeaderAdapter.updateList(arCollectionHeaderDataModels);
                        for (int i = 0; i < arCollectionHeaderDataModels.size(); i++) {
                            count = count + 1;
                            total = total + Double.parseDouble(arCollectionHeaderDataModels.get(i).getTotalCollectedAmount());
                        }
                        tvArCount.setText(String.valueOf(count));
                        tvArAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                    } else {
                        arLastVisitHeaderAdapter.updateList(spiner(position));
                    }

//                arLastVisitHeaderAdapter.updateList(spiner(position));
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private ArrayList<ARCollectionHeaderDataModel> spiner(int position) {
        ArrayList<ARCollectionHeaderDataModel> spinnerList = new ArrayList<>();
        int count = 0;
        Double total = 0.00;
        if (position == 1) {
            for (int i = 0; i < arCollectionHeaderDataModels.size(); i++) {
                if (arCollectionHeaderDataModels.get(i).getPaymentMode().equalsIgnoreCase("Cash")) {
                    spinnerList.add(arCollectionHeaderDataModels.get(i));
                    count = count + 1;
                    total = total + Double.parseDouble(arCollectionHeaderDataModels.get(i).getTotalCollectedAmount());
                }
            }

            tvArCount.setText(String.valueOf(count));
            tvArAmount.setText(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));

            return spinnerList;
        }
        else if (position == 2) {
            for (int i = 0; i < arCollectionHeaderDataModels.size(); i++) {
                if (arCollectionHeaderDataModels.get(i).getPaymentMode().equalsIgnoreCase("Cheque")) {
                    spinnerList.add(arCollectionHeaderDataModels.get(i));
                    count = count + 1;
                    total = total + Double.parseDouble(arCollectionHeaderDataModels.get(i).getTotalCollectedAmount());

                }
            }
            tvArCount.setText(String.valueOf(count));
            tvArAmount.setText(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
            return spinnerList;
        }
        else {
            for (int i = 0; i < arCollectionHeaderDataModels.size(); i++) {
                count = count + 1;
                total = total + Double.parseDouble(arCollectionHeaderDataModels.get(i).getTotalCollectedAmount());
            }
            tvArCount.setText(String.valueOf(count));
            tvArAmount.setText(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
            return arCollectionHeaderDataModels;
        }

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
            if (String.valueOf(tag).equals(Constants.lastVisitHeaderArTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.lastVisitHeaderArPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    setSpinnerCash();
                } else {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.lastVisitHeaderArJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        tvNoData.setVisibility(View.GONE);
                        clearData();
                        double total = 0.00;
                        for (int i = 0; i < res.length; i++) {
                            ARCollectionHeaderDataModel model = new ARCollectionHeaderDataModel();
                            model.setArh_ID(res[i][0]);
                            model.setArCollectionID(res[i][1]);
                            model.setCreatedDate(res[i][2]);
                            model.setTime(res[i][3]);
                            model.setTotalCollectedAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][4]))));
                            model.setPaymentMode(res[i][5]);
                            model.setChequeDate(res[i][6]);
                            model.setImage1(res[i][7]);
                            model.setChequeNo(res[i][8]);
                            if (languageManager.getLang().equals("en")) {
                                model.setBankName(res[i][9]);
                            } else {
                                model.setBankName(res[i][10]);
                            }
                            arCollectionHeaderDataModels.add(model);

                            total = total + (Double.valueOf(res[i][4]));

                        }
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        setSpinnerCash();
                        tvArCount.setText(String.valueOf(arCollectionHeaderDataModels.size()));
                        tvArAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                        arLastVisitHeaderAdapter.notifyDataSetChanged();
                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.lastVisitHeaderArPHP);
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
        if (String.valueOf(tag).equals(lastVisitHeaderArTag)){
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.lastVisitHeaderArPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }
    }
}