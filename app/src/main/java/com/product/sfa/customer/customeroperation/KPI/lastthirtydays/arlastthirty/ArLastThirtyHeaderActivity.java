package com.product.sfa.customer.customeroperation.KPI.lastthirtydays.arlastthirty;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.arheaderlv.ARLastVisitHeaderAdapter;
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
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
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
import static com.product.sfa.utils.volley.Constants.MonthTillDateHeaderArTag;
import static com.product.sfa.utils.volley.Constants.lastThirtyHeaderArTag;

public class ArLastThirtyHeaderActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<ARCollectionHeaderDataModel> arCollectionHeaderDataModels = new ArrayList<>();
    private RecyclerView rvArMtdList;
    ImageView ivBack;
    CardView cvDate1,cvDate2;
    TextView tvActivityTitle,tvNoData,tvArCount,tvTotalArAmount,tvAr,tvAdavance,tvFromDate,tvToDate;
    RelativeLayout rl_title,rlBack;
    View albView;
    private ARLastVisitHeaderAdapter arLastVisitHeaderAdapter;
    private Spinner arSpinner;
    SpinnerAdapter arAdapter;
    private ArrayList<SpinnerDataModel> spinnerArList;
    String page,spinner,customer_id;
    ProgressBar progressBar;
    private LogFile logFile;
    LanguageManager languageManager;

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_ar_m_t_d_header);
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

    @Override
    public void onBackPressed() {
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("page")) {
            page = getIntent().getStringExtra("page");
            customer_id = getIntent().getStringExtra("customer_id");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        page = savedInstanceState.getString("page");
        customer_id = savedInstanceState.getString("customer_id");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("page", page);
        outState.putString("customer_id", customer_id);
    }
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void getcustomerdata() {
        try {
            if (page.equals("apLastThirty")) {
                getLastThirtyDays();
            } else if (page.equals("apMonthTillDate")) {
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

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_title = albView.findViewById(R.id.rl_title);
            tvNoData = findViewById(R.id.tv_nodata_ar_mtd_header);
            rvArMtdList = findViewById(R.id.rv_ar_mtd_header);
            tvArCount = findViewById(R.id.tv_count_ar_mtd_header);
            tvTotalArAmount = findViewById(R.id.tv_amount_ar_mtd_header);
            cvDate1 = findViewById(R.id.cv_date_ar_mtd_header);
            cvDate2 = findViewById(R.id.cv_date2_ar_mtd_header);
            tvAr = findViewById(R.id.tv_ar_mtd_header);
            tvAdavance = findViewById(R.id.tv_advance_mtd_header);
            tvFromDate = findViewById(R.id.tv_date_ar_mtd_header);
            tvToDate = findViewById(R.id.tv_date2_ar_mtd_header);
            arSpinner = findViewById(R.id.sp_categories_ar_collection_home_history);
            spinnerArList = new ArrayList<>();
            progressBar = new ProgressBar(this);
            new DismissKeyboard(this, findViewById(R.id.rl_ar_mtd_header));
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
            String[] sections = {getResources().getString(R.string.All), getResources().getString(R.string.Cash), getResources().getString(R.string.Cheque)};
            for (int i = 0; i < 3; i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                model.setName(sections[i]);
                model.setId(String.valueOf(i));
                spinnerArList.add(model);
            }
            arAdapter = new SpinnerAdapter(ArLastThirtyHeaderActivity.this, spinnerArList);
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
        try {
            if (page.equals("arLastThirty")) {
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
                        .setUrl(URL + Constants.lastThirtyHeaderArPHP)
                        .setKeys(Constants.lastThirtyHeaderArRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), fromDate, toDate, customer_id, getString(R.string.datakey)})
                        .setTag(lastThirtyHeaderArTag)
                        .setListener(this)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("arp_Image1")
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), lastThirtyHeaderArTag, null);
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
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + Constants.MonthTillDateHeaderArPHP)
                        .setKeys(Constants.MonthTillDateHeaderArRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), fromDate, toDate, customer_id, getString(R.string.datakey)})
                        .setTag(MonthTillDateHeaderArTag)
                        .setListener(this)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("arp_Image1")
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), MonthTillDateHeaderArTag, null);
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
            rvArMtdList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            arLastVisitHeaderAdapter = new ARLastVisitHeaderAdapter(this, arCollectionHeaderDataModels, page);
            rvArMtdList.setAdapter(arLastVisitHeaderAdapter);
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
                        tvTotalArAmount.setText((String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (total))));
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
            tvTotalArAmount.setText(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));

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
            tvTotalArAmount.setText(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
            return spinnerList;
        }
        else {
            for (int i = 0; i < arCollectionHeaderDataModels.size(); i++) {
                count = count + 1;
                total = total + Double.parseDouble(arCollectionHeaderDataModels.get(i).getTotalCollectedAmount());
            }
            tvArCount.setText(String.valueOf(count));
            tvTotalArAmount.setText(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
            return arCollectionHeaderDataModels;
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (String.valueOf(tag).equals(Constants.lastThirtyHeaderArTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.lastThirtyHeaderArPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    setSpinnerCash();
                } else {

                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.lastThirtyHeaderArJson, Constants.JSON_ARRAY_RESULT);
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
                            if (res[i][4] == null) {
                                model.setTotalCollectedAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                            } else {
                                model.setTotalCollectedAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][4]))));
                            }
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
                        tvTotalArAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                        arLastVisitHeaderAdapter.notifyDataSetChanged();
                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.lastThirtyHeaderArPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                    }
                }
            } else if (String.valueOf(tag).equals(Constants.MonthTillDateHeaderArTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.MonthTillDateHeaderArPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    setSpinnerCash();
                } else {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.MonthTillDateHeaderArJson, Constants.JSON_ARRAY_RESULT);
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
                        tvTotalArAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                        arLastVisitHeaderAdapter.notifyDataSetChanged();
                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.MonthTillDateHeaderArPHP);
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
        try {
            if (String.valueOf(tag).equals(lastThirtyHeaderArTag)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.lastThirtyHeaderArPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
            } else if (String.valueOf(tag).equals(MonthTillDateHeaderArTag)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.MonthTillDateHeaderArPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
}