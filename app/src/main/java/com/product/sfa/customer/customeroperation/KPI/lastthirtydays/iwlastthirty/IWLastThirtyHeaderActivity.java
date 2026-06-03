package com.product.sfa.customer.customeroperation.KPI.lastthirtydays.iwlastthirty;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.itemwisesales.IWLastVistHeaderAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetKPIAllInvoiceTag;
import static com.product.sfa.utils.volley.Constants.GetMnthTillDatenLastThirtyDaysHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetMnthTillDatenLastThirtyDaysHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetMnthTillDatenLastThirtyDaysHeaderTag;
import static java.util.Calendar.DAY_OF_MONTH;
import static java.util.Calendar.MONTH;
import static java.util.Calendar.YEAR;
import static java.util.Calendar.getInstance;

public class IWLastThirtyHeaderActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners {
    private ArrayList<ARCollectionHeaderDataModel> iw_header_list = new ArrayList<>();
    private RecyclerView rvIWMtdList;
    ImageView ivBack,ivClear;
    CardView cvSearch;
    EditText etSearch;
    CardView cvDate1,cvDate2;
    TextView tvActivityTitle, tvNoData, tvCount,tvIW,tvFromDate,tvToDate;
    RelativeLayout rl_title,rlBack;
    View albView;
    private IWLastVistHeaderAdapter iwLastVistHeaderAdapter;
    String page,customer_id;
    ProgressBar progressBar;
    private LogFile logFile;
    LanguageManager languageManager;
    String fromDate ="",toDate ="";
    int datePickerFlag = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_iwlast_thirty_header);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            listeners();
            getcustomerdata();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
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
    private void getcustomerdata() {
        try {
            if (page.equals("IWLastThirty")) {
                getLastThirtyDays();
            } else if (page.equals("IWMonthTillDate")) {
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
            rvIWMtdList = findViewById(R.id.rv_ar_mtd_header);
            tvCount = findViewById(R.id.tv_count_ar_mtd_header);
            cvDate1 = findViewById(R.id.cv_date_ar_mtd_header);
            cvDate2 = findViewById(R.id.cv_date2_ar_mtd_header);

            tvFromDate = findViewById(R.id.tv_date_ar_mtd_header);
            tvToDate = findViewById(R.id.tv_date2_ar_mtd_header);
            etSearch = findViewById(R.id.et_search);
            ivClear = findViewById(R.id.iv_clear);
            cvSearch = findViewById(R.id.cv_search);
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
    private void initValuesToViews() {
        try {
            if (page.equals("IWLastThirty")) {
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
                        .setUrl(URLNEW + GetMnthTillDatenLastThirtyDaysHeaderPHP)
                        .setListener(this)
                        .setKeys(GetMnthTillDatenLastThirtyDaysHeaderKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id, fromDate, toDate})
                        .setTag(GetMnthTillDatenLastThirtyDaysHeaderTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("arp_Image1")
                        .start();

            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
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
                        .setUrl(URLNEW + GetMnthTillDatenLastThirtyDaysHeaderPHP)
                        .setKeys(GetMnthTillDatenLastThirtyDaysHeaderKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id, fromDate, toDate})
                        .setTag(GetMnthTillDatenLastThirtyDaysHeaderTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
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
            rvIWMtdList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            iwLastVistHeaderAdapter = new IWLastVistHeaderAdapter(this, iw_header_list, page);
            rvIWMtdList.setAdapter(iwLastVistHeaderAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void clearData() {
        iw_header_list.clear();
        iwLastVistHeaderAdapter.notifyDataSetChanged();
    }


    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });
            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable editable) {
                    iwLastVistHeaderAdapter.updateList(filter(editable.toString().toLowerCase()));
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
            cvDate1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showDatePicker(tvFromDate, "start");
                    tvFromDate.addTextChangedListener(new TextWatcher() {
                        @Override
                        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                        }

                        @Override
                        public void onTextChanged(CharSequence s, int start, int before, int count) {
                        }

                        @Override
                        public void afterTextChanged(Editable s) {
                            fromDate = tvFromDate.getText().toString();
                            getfromcustomerdata();
                        }
                    });
                }
            });

            cvDate2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showDatePicker(tvToDate, "end");
                    tvToDate.addTextChangedListener(new TextWatcher() {
                        @Override
                        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                        }

                        @Override
                        public void onTextChanged(CharSequence s, int start, int before, int count) {
                        }

                        @Override
                        public void afterTextChanged(Editable s) {
                            toDate = tvToDate.getText().toString();
                            gettocustomerdata();
                        }
                    });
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
    public ArrayList<ARCollectionHeaderDataModel> filter(String searchKey) {
        ArrayList<ARCollectionHeaderDataModel> list = new ArrayList<>();
        for (int i = 0; i < iw_header_list.size(); i++) {
            ARCollectionHeaderDataModel model = iw_header_list.get(i);
            if (model.getItemCode().toLowerCase().contains(searchKey) || model.getItemName().toLowerCase().contains(searchKey) ) {
                list.add(model);
            }
        }
        return list;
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
            if (String.valueOf(tag).equals(Constants.GetMnthTillDatenLastThirtyDaysHeaderTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(GetMnthTillDatenLastThirtyDaysHeaderPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                } else {

                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetMnthTillDatenLastThirtyDaysHeaderJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        tvNoData.setVisibility(View.GONE);
                        clearData();
                        double total = 0.00;
                        for (int i = 0; i < res.length; i++) {
                            ARCollectionHeaderDataModel model = new ARCollectionHeaderDataModel();
                            model.setItemID(res[i][0]);
                            model.setItemCode(res[i][1]);
                            if (languageManager.getLang().equals("en")) {
                                model.setItemName(res[i][2]);
                            } else {
                                model.setItemName(res[i][7]);

                            }
                            model.setTotalInvoice(res[i][4]);
                            if (res[i][3] == null) {
                                model.setGrandTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                            } else {
                                model.setGrandTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][3]))));
                            }
                            model.setTotalQty(res[i][5]);
//                        model.setDate(res[i][6]);
//                        model.setTime(res[i][7]);
//                        model.setInvID(res[i][8]);
                            model.setCusID(customer_id);

                            iw_header_list.add(model);

                        }
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        tvCount.setText(String.valueOf(iw_header_list.size()));
                        iwLastVistHeaderAdapter.notifyDataSetChanged();
                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(GetMnthTillDatenLastThirtyDaysHeaderPHP);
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
        if (String.valueOf(tag).equals(GetMnthTillDatenLastThirtyDaysHeaderTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog(GetMnthTillDatenLastThirtyDaysHeaderPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }

    }
    @TargetApi(Build.VERSION_CODES.O)
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void getfromcustomerdata() {
        try {
            LocalDate now = LocalDate.now();

            LocalDate firstDay = now.minusDays(30);
            DateTimeModel model = new DateTimeModel();
            model.setValue(String.valueOf(now));
            model.setFromFormat(DateTimeModel.YYYY_MM_DD);
            model.setToFormat(DateTimeModel.YYYYMMDD);
            String toDate = DateTimeUtils.parseTwoDateFormats(model);

            DateTimeModel model1 = new DateTimeModel();
            model1.setValue(tvFromDate.getText().toString());
            model1.setFromFormat(DateTimeModel.DD_MMM_YYYY);
            model1.setToFormat(DateTimeModel.YYYYMMDD);
            String fromDate = DateTimeUtils.parseTwoDateFormats(model1);


            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetMnthTillDatenLastThirtyDaysHeaderPHP)
                        .setListener(this)
                        .setKeys(GetMnthTillDatenLastThirtyDaysHeaderKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id, fromDate, toDate})
                        .setTag(GetMnthTillDatenLastThirtyDaysHeaderTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("arp_Image1")
                        .start();

            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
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
    private void gettocustomerdata() {
        try {
            String dateString = tvFromDate.getText().toString();
            String expectedFormat = "dd-MMM-yyyy";
            SimpleDateFormat sdf = new SimpleDateFormat(expectedFormat);
            boolean isValidFormat = true;
            try {
                sdf.parse(dateString);
            } catch (ParseException e) {
                isValidFormat = false;
            }
            LocalDate now = LocalDate.now();

            LocalDate firstDay = now.minusDays(30);
            DateTimeModel model = new DateTimeModel();
            model.setValue(dateString);
            if (isValidFormat) {
                model.setFromFormat(DateTimeModel.DD_MMM_YYYY);
            } else {
                model.setFromFormat(DateTimeModel.DD_MMM_YYYY_1);
            }
            model.setToFormat(DateTimeModel.YYYYMMDD);
            String fromDate = DateTimeUtils.parseTwoDateFormats(model);
            DateTimeModel model1 = new DateTimeModel();
            model1.setValue(tvToDate.getText().toString());
            model1.setFromFormat(DateTimeModel.DD_MMM_YYYY);
            model1.setToFormat(DateTimeModel.YYYYMMDD);
            String toDate = DateTimeUtils.parseTwoDateFormats(model1);


            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetMnthTillDatenLastThirtyDaysHeaderPHP)
                        .setListener(this)
                        .setKeys(GetMnthTillDatenLastThirtyDaysHeaderKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id, fromDate, toDate})
                        .setTag(GetMnthTillDatenLastThirtyDaysHeaderTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("arp_Image1")
                        .start();

            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void showDatePicker(final TextView textView, String flag) {
        try {
            Calendar c = getInstance();
            final int mYear; //c.get(YEAR);
            final int mMonth; //c.get(MONTH);
            final int mDay;//c.get(DAY_OF_MONTH);
            // if (isEdit && !textView.getText().equals(R.string.dd_mm_yyyy)) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateTimeModel.DD_MMM_YYYY_2, Locale.US);
            try {
                java.util.Date date = simpleDateFormat.parse(textView.getText().toString());
                c.setTime(date);
            } catch (ParseException e) {
                e.printStackTrace();
            }
            // }


            mYear = c.get(YEAR);
            mMonth = c.get(MONTH);
            mDay = c.get(DAY_OF_MONTH);

            DatePickerDialog dialog = new DatePickerDialog(this,
                    AlertDialog.THEME_HOLO_LIGHT,
                    (view, year, monthOfYear, dayOfMonth) -> {
//                    if (languageManager.getLang().equals("ar")) {
//                        changeLanguage("ar");
//                    }
                        String dateTime = String.format(Locale.US, "%d-%02d-%02d",
                                year, (monthOfYear + 1), dayOfMonth);
                        DateTimeModel model = new DateTimeModel();
                        model.setValue(dateTime);
                        model.setFromFormat(DateTimeModel.YYYY_MM_DD);
                        model.setToFormat(DateTimeModel.DD_MMM_YYYY_2);
                        String parsedDate = DateTimeUtils.parseTwoDateFormats(model);
                        textView.setText(parsedDate);
                        if (textView.getId() == R.id.tv_date_ar_mtd_header) {
                            fromDate = parsedDate;
                            SimpleDateFormat inputFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
                            SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                            try {
                                Date date = inputFormat.parse(fromDate);
                                String formattedDate = outputFormat.format(date);
                                fromDate = formattedDate;
                            } catch (ParseException e) {
                                e.printStackTrace();
                            }
                        } else if (textView.getId() == R.id.tv_date2_ar_mtd_header) {
                            toDate = parsedDate;
                            SimpleDateFormat inputFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
                            SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                            try {
                                Date date = inputFormat.parse(toDate);
                                String formattedDate = outputFormat.format(date);
                                toDate = formattedDate;
                            } catch (ParseException e) {
                                e.printStackTrace();
                            }
                        }

//                    // Perform getItemData() if both StartDate and EndDate are selected
//                    if (!StartDate.isEmpty() && !EndDate.isEmpty()) {
//                        getItemData(assetTypeId, assetSerialNumber);
//                    }

                    }, mYear, mMonth, mDay);
            if (flag.equals("end")) {
                SimpleDateFormat format = new SimpleDateFormat(DateTimeModel.DD_MMM_YYYY_2, Locale.US);
                Date date;
                try {
                    date = format.parse(tvFromDate.getText().toString());
                    long c2 = date.getTime();
                    dialog.getDatePicker().setMinDate(c2);
                } catch (ParseException e) {
                    e.printStackTrace();
                }

            }

            dialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public void onCancel(DialogInterface dialogInterface) {

                }
            });
            dialog.show();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
        try {
            DateTimeModel dateModel = new DateTimeModel();
            dateModel.setValue(dayOfMonth + "-" + (month + 1) + "-" + year);
            dateModel.setFromFormat("dd-MM-yyyy");
            dateModel.setToFormat("dd MMM yyyy");
            String fromDate = DateTimeUtils.parseTwoDateFormats(dateModel);
            if (datePickerFlag == 1) {
                tvFromDate.setText(fromDate);
            } else if (datePickerFlag == 2) {
                tvToDate.setText(fromDate);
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