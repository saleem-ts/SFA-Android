package com.product.sfa.customer.customeroperation.KPI.lastthirtydays.salesheaderlasttthirty;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.salesheaderlv.SalesInvoiceLVAdapter;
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
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.MonthTillDateHeaderSalesTag;
import static com.product.sfa.utils.volley.Constants.lastThirtyHeaderSalesTag;

public class SalesInvoiceLastThirtyActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<SalesHeaderDataModel> salesHeaderArrayList = new ArrayList<>();

    private RecyclerView rvSalesJobInvoicList;
    ImageView ivBack;
    CardView cvDate1, cvDate2;
    ImageView ivSalesChecked, ivGdRtnChecked, ivBdRtnChecked, ivFocChecked;
    Boolean salesChecked = true, gdRtnChecked = true, bdRtnChecked = true, focChecked = true;
    TextView tvActivityTitle, tvNoData, tvSalesCount, tvTotalSalesAmount, tvFrommDate, tvToDate, tvDate, tvTime;
    RelativeLayout rl_title,rlBack;
    View albView;
    int datePickerFlag = 0;
    private SalesInvoiceLVAdapter salesInvoiceLVAdapter;
    ProgressBar progressBar;
    private LogFile logFile;
    String page,customer_id;

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_sales_invoice_last_thirty);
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
            if (page.equals("salesLastThirty")) {
                getLastThirtyDays();
            } else if (page.equals("salesMonthTillDate")) {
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
            tvNoData = findViewById(R.id.tv_nodata_sales_invoice_last30_days);
            rvSalesJobInvoicList = findViewById(R.id.rv_sales_invoice_last30_days);
            ivSalesChecked = findViewById(R.id.iv_sales_checked_sales_invoice_last30_days);
            ivGdRtnChecked = findViewById(R.id.iv_gd_return_checked_sales_invoice_last30_days);
            ivBdRtnChecked = findViewById(R.id.iv_bd_return_checked_sales_invoice_last30_days);
            ivFocChecked = findViewById(R.id.iv_foc_checked_sales_invoice_last30_days);
            tvSalesCount = findViewById(R.id.tv_count_sales_invoice_last30_days);
            tvTotalSalesAmount = findViewById(R.id.tv_amount_sales_invoice_last30_days);
            cvDate1 = findViewById(R.id.cv_date_sales_invoice_last30_days);
            cvDate2 = findViewById(R.id.cv_date2_sales_invoice_last30_days);
            tvFrommDate = findViewById(R.id.tv_from_date_sales_invoice_last30_days);
            tvToDate = findViewById(R.id.tv_to_date_sales_invoice_last30_days);
            progressBar = new ProgressBar(this);

            new DismissKeyboard(this, findViewById(R.id.rl_sales_invoice_last30_days));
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
            if (page.equals("salesLastThirty")) {
                tvActivityTitle.setText(getText(R.string.Last_Thirty));
                ivSalesChecked.setImageResource(R.drawable.selected);
                ivGdRtnChecked.setImageResource(R.drawable.selected);
                ivBdRtnChecked.setImageResource(R.drawable.selected);
                ivFocChecked.setImageResource(R.drawable.selected);

                SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
                Calendar fromCalendar = Calendar.getInstance();
                //    fromCalendar.set(Calendar.DAY_OF_MONTH,1);
                fromCalendar.add(Calendar.DAY_OF_MONTH, -30);
                tvFrommDate.setText(dateFormat.format(fromCalendar.getTime()));

                Calendar toCalendar = Calendar.getInstance();
                tvToDate.setText(dateFormat.format(toCalendar.getTime()));
            } else {
                tvActivityTitle.setText(getText(R.string.item_insights));
                ivSalesChecked.setImageResource(R.drawable.selected);
                ivGdRtnChecked.setImageResource(R.drawable.selected);
                ivBdRtnChecked.setImageResource(R.drawable.selected);
                ivFocChecked.setImageResource(R.drawable.selected);

                SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
                Calendar fromCalendar = Calendar.getInstance();
                fromCalendar.set(Calendar.DAY_OF_MONTH, 1);
                tvFrommDate.setText(dateFormat.format(fromCalendar.getTime()));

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
                        .setUrl(URL + Constants.lastThirtyHeaderSalesPHP)
                        .setKeys(Constants.lastThirtyHeaderSalesRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), fromDate, toDate, customer_id, getString(R.string.datakey)})
                        .setTag(lastThirtyHeaderSalesTag)
                        .setListener(this)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), lastThirtyHeaderSalesTag, null);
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
                        .setUrl(URL + Constants.MonthTillDateHeaderSalesPHP)
                        .setKeys(Constants.MonthTillDateHeaderSalesRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), fromDate, toDate, customer_id, getString(R.string.datakey)})
                        .setTag(MonthTillDateHeaderSalesTag)
                        .setListener(this)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), MonthTillDateHeaderSalesTag, null);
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
            rvSalesJobInvoicList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            salesInvoiceLVAdapter = new SalesInvoiceLVAdapter(this, salesHeaderArrayList, page);
            rvSalesJobInvoicList.setAdapter(salesInvoiceLVAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void clearData() {
        salesHeaderArrayList.clear();
        salesInvoiceLVAdapter.notifyDataSetChanged();
    }


    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });
            ivSalesChecked.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (salesChecked) {
                        salesChecked = false;
                        ivSalesChecked.setImageResource(R.drawable.unselected);
                        salesInvoiceLVAdapter.updateList(filter());
                    } else {
                        salesChecked = true;
                        ivSalesChecked.setImageResource(R.drawable.selected);
                        salesInvoiceLVAdapter.updateList(filter());
                    }
                }

            });
            ivBdRtnChecked.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (bdRtnChecked) {
                        bdRtnChecked = false;
                        ivBdRtnChecked.setImageResource(R.drawable.unselected);
                        salesInvoiceLVAdapter.updateList(filter());
                    } else {
                        bdRtnChecked = true;
                        ivBdRtnChecked.setImageResource(R.drawable.selected);
                        salesInvoiceLVAdapter.updateList(filter());
                    }
                }

            });
            ivGdRtnChecked.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (gdRtnChecked) {
                        gdRtnChecked = false;
                        ivGdRtnChecked.setImageResource(R.drawable.unselected);
                        salesInvoiceLVAdapter.updateList(filter());
                    } else {
                        gdRtnChecked = true;
                        ivGdRtnChecked.setImageResource(R.drawable.selected);
                        salesInvoiceLVAdapter.updateList(filter());
                    }
                }

            });
            ivFocChecked.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (focChecked) {
                        focChecked = false;
                        ivFocChecked.setImageResource(R.drawable.unselected);
                        salesInvoiceLVAdapter.updateList(filter());
                    } else {
                        focChecked = true;
                        ivFocChecked.setImageResource(R.drawable.selected);
                        salesInvoiceLVAdapter.updateList(filter());
                    }
                }

            });
//        cvDate1.setOnClickListener(new View.OnClickListener() {
//
//            @Override
//            public void onClick(View v) {
//
//                showFromDatePickerDialog() ;
//            }
//        });
//        cvDate2.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
////                showToDatePickerDialog();
//            }
//        });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private ArrayList<SalesHeaderDataModel> filter() {
        Double totalamt = 0.00;
        int k = 0;
        HashSet<SalesHeaderDataModel> filterSet = new HashSet<>(); // Use HashSet to avoid duplicates

        for (SalesHeaderDataModel item : salesHeaderArrayList) {
            boolean isAdded = false; // Flag to count unique entries

            if (salesChecked && !item.getSalesAmount().isEmpty() && item.getTransType().contains("SL")) {
                filterSet.add(item);
                isAdded = true;
            }
            if (gdRtnChecked && !item.getGdAmount().isEmpty() && item.getTransType().contains("GR")) {
                filterSet.add(item);
                isAdded = true;
            }
            if (bdRtnChecked && !item.getBdAmount().isEmpty() && item.getTransType().contains("BR")) {
                filterSet.add(item);
                isAdded = true;
            }
            if (focChecked && !item.getFcAmount().isEmpty() && item.getTransType().contains("FC")) {
                filterSet.add(item);
                isAdded = true;
            }

            if (isAdded) {
                k++; // Count unique items
            }
        }

        ArrayList<SalesHeaderDataModel> filterList = new ArrayList<>(filterSet); // Convert HashSet to ArrayList

        // Update UI
        tvSalesCount.setText(String.valueOf(k));
        tvTotalSalesAmount.setText(String.format(Locale.US, "%,."+ StartEndDayProcessSharedPref.getDecimalcount() + "f", totalamt) + " ");

        return filterList;
    }




    //    private void showFromDatePickerDialog(){
//        SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy");
//        Calendar c = Calendar.getInstance();
//        try {
//            Date date = dateFormat.parse(tvFrommDate.getText().toString().trim());
//            c.setTime(date);
//        } catch (ParseException e) {
//            e.printStackTrace();
//        }
//        DatePickerDialog datePickerDialog = new DatePickerDialog(
//                this,
//                this,
//                c.get(Calendar.YEAR),
//                c.get(Calendar.MONTH),
//                c.get(Calendar.DAY_OF_MONTH)
//        );
//        Calendar cMin = Calendar.getInstance();
//        cMin.add(Calendar.DAY_OF_MONTH,-30);
//        datePickerDialog.getDatePicker().setMinDate(cMin.getTimeInMillis());
//        datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
//        datePickerDialog.show();
//        datePickerFlag = 1;
//    }
//
//    private void showToDatePickerDialog(){
//        SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy");
//        Calendar c = Calendar.getInstance();
//        try {
//            Date date = dateFormat.parse(tvToDate.getText().toString().trim());
//            c.setTime(date);
//        } catch (ParseException e) {
//            e.printStackTrace();
//        }
//        DatePickerDialog datePickerDialog = new DatePickerDialog(
//                this,
//                this,
//                c.get(Calendar.YEAR),
//                c.get(Calendar.MONTH),
//                c.get(Calendar.DAY_OF_MONTH)
//        );
//        Calendar cMin = Calendar.getInstance();
//        cMin.add(Calendar.DAY_OF_MONTH,-30);
//        datePickerDialog.getDatePicker().setMinDate(cMin.getTimeInMillis());
//        datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
//        datePickerDialog.show();
//        datePickerFlag = 2;
//
//    }
//    @Override
//    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
//
//        DateTimeModel dateModel = new DateTimeModel();
//        dateModel.setValue(dayOfMonth + "-" + (month + 1) + "-" + year);
//        dateModel.setFromFormat("dd-MM-yyyy");
//        dateModel.setToFormat("dd MMM yyyy");
//        String fromDate = DateTimeUtils.parseTwoDateFormats(dateModel);
//        if (datePickerFlag == 1) {
//            tvFrommDate.setText(fromDate);
//        } else if (datePickerFlag == 2) {
//            tvToDate.setText(fromDate);
//        }
//
//    }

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
            if (String.valueOf(tag).equals(lastThirtyHeaderSalesTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.lastThirtyHeaderSalesPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.lastThirtyHeaderSalesJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        clearData();
                        double total = 0.00;
                        for (int i = 0; i < res.length; i++) {
                            SalesHeaderDataModel model = new SalesHeaderDataModel();
                            model.setSalId(res[i][0]);
                            model.setSaleNumber(res[i][1]);
                            model.setCreatedDate(res[i][2]);
                            model.setCreatedTime(res[i][3]);
                            model.setTransType(res[i][9]);
                            if (res[i][4].equals("")) {
                                model.setSalesAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                            } else {
                                model.setSalesAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][4]))));
                            }
                            if (res[i][5].equals("")) {
                                model.setGdAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                            } else {
                                model.setGdAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][5]))));
                            }
                            if (res[i][7].equals("")) {
                                model.setBdAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                            } else {
                                model.setBdAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][7]))));
                            }
                            if (res[i][6].equals("")) {
                                model.setFcAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                            } else {
                                model.setFcAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][6]))));
                            }
                            model.setTotInvAmnt(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][8]))));

                            salesHeaderArrayList.add(model);
                            total = total + (Double.valueOf(res[i][4]) + Double.valueOf(res[i][5]) + Double.valueOf(res[i][6]) + Double.valueOf(res[i][7]));

                        }
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        tvSalesCount.setText(String.valueOf(salesHeaderArrayList.size()));
//                    tvSalesAmount.setText(String.format("%.2f", total) + " ");
                        tvTotalSalesAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total) + " ");
                        salesInvoiceLVAdapter.notifyDataSetChanged();
                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.lastThirtyHeaderSalesPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                    }
                }
            } else if (String.valueOf(tag).equals(MonthTillDateHeaderSalesTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.MonthTillDateHeaderSalesPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.MonthTillDateHeaderSalesJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        clearData();
                        double total = 0.00;
                        for (int i = 0; i < res.length; i++) {
                            SalesHeaderDataModel model = new SalesHeaderDataModel();
                            model.setSalId(res[i][0]);
                            model.setSaleNumber(res[i][1]);
                            model.setCreatedDate(res[i][2]);
                            model.setCreatedTime(res[i][3]);
                            model.setTransType(res[i][9]);
                            if (res[i][4].equals("")) {
                                model.setSalesAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                            } else {
                                model.setSalesAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][4]))));
                            }
                            if (res[i][5].equals("")) {
                                model.setGdAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                            } else {
                                model.setGdAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][5]))));
                            }
                            if (res[i][7].equals("")) {
                                model.setBdAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                            } else {
                                model.setBdAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][7]))));
                            }
                            if (res[i][6].equals("")) {
                                model.setFcAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                            } else {
                                model.setFcAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][6]))));
                            }
                            model.setTotInvAmnt(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][8]))));

                            salesHeaderArrayList.add(model);
                            total = total + (Double.valueOf(res[i][4]) + Double.valueOf(res[i][5]) + Double.valueOf(res[i][6]) + Double.valueOf(res[i][7]));
                        }
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        tvSalesCount.setText(String.valueOf(salesHeaderArrayList.size()));
//                    tvSalesAmount.setText(String.format("%.2f", total) + " ");
                        tvTotalSalesAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total) + " ");
                        salesInvoiceLVAdapter.notifyDataSetChanged();
                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.MonthTillDateHeaderSalesPHP);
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
            if (String.valueOf(tag).equals(lastThirtyHeaderSalesTag)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.lastThirtyHeaderSalesPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
            } else if (String.valueOf(tag).equals(MonthTillDateHeaderSalesTag)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.MonthTillDateHeaderSalesPHP);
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