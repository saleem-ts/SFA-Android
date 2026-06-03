package com.product.sfa.KPIs.itemwisesales;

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
import android.widget.AdapterView;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.KPIs.FieldserviceKpi.AssetTrackingHeaderDetail.AddNewAssetKpiActivity;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.fieldservice.servicerequest.closedrequest.ClosedRequestModel;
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
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetKPIInvoiceTag;
import static com.product.sfa.utils.volley.Constants.GetKpiItemWiseKeys;
import static com.product.sfa.utils.volley.Constants.GetKpiItemWisePHP;
import static com.product.sfa.utils.volley.Constants.GetKpiItemWiseTag;
import static com.product.sfa.utils.volley.Constants.GetMnthTillDatenLastThirtyDaysHeaderTag;
import static java.util.Calendar.DAY_OF_MONTH;
import static java.util.Calendar.MONTH;
import static java.util.Calendar.YEAR;
import static java.util.Calendar.getInstance;

public class CustomerInvoiceActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners{
    private ArrayList<ARCollectionHeaderDataModel> iw_header_list = new ArrayList<>();
    private RecyclerView rvIWMtdList;
    ImageView ivBack,ivClear;
    CardView cvSearch;
    EditText etSearch;
    CardView cvDate1,cvDate2;
    TextView tvActivityTitle, tvNoData, tvCount,tvIW,tvFromDate,tvToDate,tv_item_code,tv_item_name,tv_invoice_count,tv_invoice_amount,tv_item_qty;
    RelativeLayout rl_title,rlBack;
    View albView;
    String page,spinner,customer_id,date,time,item_id,item_code,item_name,invoice_amount,inv_count,inv_qty,inv_ID;
    private CustomerInvoiceAdapter customerInvoiceAdapter;
    ProgressBar progressBar;
    private LogFile logFile;
    LanguageManager languageManager;
    private Spinner arSpinner;
    SpinnerAdapter arAdapter;
    private ArrayList<SpinnerDataModel> spinnerArList;
    String fromDate ="",toDate ="";
    int datePickerFlag = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_invoice);
        getIntentValues();
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        getcustomerdata();
        listeners();
    }
    public void onBackPressed() {
        finish();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("item_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            item_id = getIntent().getStringExtra("item_id");
            item_code = getIntent().getStringExtra("item_code");
            item_name = getIntent().getStringExtra("item_name");
            invoice_amount = getIntent().getStringExtra("invoice_amount");
            inv_count = getIntent().getStringExtra("inv_count");
            inv_qty = getIntent().getStringExtra("inv_qty");
            inv_ID = getIntent().getStringExtra("inv_ID");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        item_id = savedInstanceState.getString("item_id");
        item_code = savedInstanceState.getString("item_code");
        item_name = savedInstanceState.getString("item_name");
        invoice_amount = savedInstanceState.getString("invoice_amount");
        inv_count = savedInstanceState.getString("inv_count");
        inv_qty = savedInstanceState.getString("inv_qty");
        inv_ID = savedInstanceState.getString("inv_ID");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("item_id", item_id);
        outState.putString("item_code", item_code);
        outState.putString("item_name", item_name);
        outState.putString("invoice_amount", invoice_amount);
        outState.putString("inv_count", inv_count);
        outState.putString("inv_qty", inv_qty);
        outState.putString("inv_ID", inv_ID);
    }
    private void cast() {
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
        tv_item_code = findViewById(R.id.tv_item_code);
        tv_item_name = findViewById(R.id.tv_item_name);
        tv_invoice_count = findViewById(R.id.tv_invoice_count);
        tv_invoice_amount = findViewById(R.id.tv_invoice_amount);
        tv_item_qty = findViewById(R.id.tv_item_qty);
//        tvAr = findViewById(R.id.tv_ar_mtd_header);
//        tvAdavance = findViewById(R.id.tv_advance_mtd_header);
        tvFromDate = findViewById(R.id.tv_date_ar_mtd_header);
        tvToDate = findViewById(R.id.tv_date2_ar_mtd_header);
        etSearch = findViewById(R.id.et_search);
        ivClear = findViewById(R.id.iv_clear);
        cvSearch = findViewById(R.id.cv_search);
        arSpinner = findViewById(R.id.sp_categories_ar_collection_home_history);
        spinnerArList = new ArrayList<>();
        progressBar = new ProgressBar(this);
        new DismissKeyboard(this, findViewById(R.id.rl_ar_mtd_header));
        languageManager = new LanguageManager(this);


    }
    private void setSpinnerCash(ArrayList<ARCollectionHeaderDataModel> iw_header_list) {
        spinnerArList = new ArrayList<>();
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.select_customer));
        spinnerArList.add(dataModel);

        // Use a HashSet to prevent duplicates
        HashSet<String> uniqueCustomers = new HashSet<>();
        for (ARCollectionHeaderDataModel item : iw_header_list) {
            if (!uniqueCustomers.contains(item.getCusID())) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(item.getCusID());
                data.setName(item.getCustomerCode() + " - " + item.getCustomerName());
                spinnerArList.add(data);
                uniqueCustomers.add(item.getCusID());
            }
        }

        arAdapter = new SpinnerAdapter(CustomerInvoiceActivity.this, spinnerArList);
        arSpinner.setAdapter(arAdapter);
    }

//    private void setSpinnerCash(ArrayList<ARCollectionHeaderDataModel> iw_header_list) {
//        spinnerArList = new ArrayList<>();
//        SpinnerDataModel dataModel = new SpinnerDataModel();
//        dataModel.setId("0");
//        dataModel.setName("Select Customer");
//        spinnerArList.add(dataModel);
//        for (int i = 0; i < iw_header_list.size(); i++) {
//            SpinnerDataModel data = new SpinnerDataModel();
//            data.setId(iw_header_list.get(i).getCusID());
//            data.setName(iw_header_list.get(i).getCustomerCode()+" - "+iw_header_list.get(i).getCustomerName());
//            spinnerArList.add(data);
//        }
//
//        arAdapter = new SpinnerAdapter(CustomerInvoiceActivity.this, spinnerArList);
//        arSpinner.setAdapter(arAdapter);
//    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.item_wise_sales_invoices));
        tv_invoice_amount.setText(invoice_amount + " AED");
        tv_invoice_count.setText(inv_count + " "+getResources().getString(R.string.invoices));
        tv_item_qty.setText(inv_qty + " Pcs");
        tv_item_code.setText(item_code);
        tv_item_name.setText(item_name);
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
        Calendar fromCalendar = Calendar.getInstance();
        //    fromCalendar.set(Calendar.DAY_OF_MONTH,1);
        fromCalendar.add(Calendar.DAY_OF_MONTH, -30);
        tvFromDate.setText(dateFormat.format(fromCalendar.getTime()));

        Calendar toCalendar = Calendar.getInstance();
        tvToDate.setText(dateFormat.format(toCalendar.getTime()));
    }
    @TargetApi(Build.VERSION_CODES.O)
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void getcustomerdata() {
        LocalDate now = LocalDate.now();

        LocalDate firstDay = now.minusDays(30);
        DateTimeModel model = new DateTimeModel();
        model.setValue(String.valueOf(now));
        model.setFromFormat(DateTimeModel.YYYY_MM_DD);
        model.setToFormat(DateTimeModel.YYYYMMDD);
        String toDate = DateTimeUtils.parseTwoDateFormats(model);
        DateTimeModel model2 = new DateTimeModel();
        model2.setValue(String.valueOf(firstDay));
        model2.setFromFormat(DateTimeModel.YYYY_MM_DD);
        model2.setToFormat(DateTimeModel.YYYYMMDD);
        String fromDate = DateTimeUtils.parseTwoDateFormats(model2);
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetKPIInvoicePHP)
                    .setKeys(Constants.GetKPIInvoiceKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(), customer_id, inv_ID, fromDate, toDate,item_id})
                    .setTag(GetKPIInvoiceTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .setExcludePrinting("arp_Image1")
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetKPIInvoiceTag, null);
        }
    }
    private void initCustomerRecyclerView() {
        rvIWMtdList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        customerInvoiceAdapter = new CustomerInvoiceAdapter(this, iw_header_list);
        rvIWMtdList.setAdapter(customerInvoiceAdapter);
    }
    private void clearData() {
        iw_header_list.clear();
        customerInvoiceAdapter.notifyDataSetChanged();
    }
    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        arSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) { // "Select Customer"
                    customerInvoiceAdapter.updateList(iw_header_list);
                    tvCount.setText(String.valueOf(iw_header_list.size()));
                } else {
                    ArrayList<ARCollectionHeaderDataModel> filteredList = spiner(position);
                    customerInvoiceAdapter.updateList(filteredList);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // No action needed
            }
        });
        cvDate1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker(tvFromDate, "start");
                tvFromDate.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

                    @Override
                    public void onTextChanged(CharSequence s, int start, int before, int count) { }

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
                    public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

                    @Override
                    public void onTextChanged(CharSequence s, int start, int before, int count) { }

                    @Override
                    public void afterTextChanged(Editable s) {
                        toDate = tvToDate.getText().toString();
                        gettocustomerdata();
                    }
                });
            }
        });

    }
//    private ArrayList<ARCollectionHeaderDataModel> spiner(int position) {
//        ArrayList<ARCollectionHeaderDataModel> spinnerList = new ArrayList<>();
//        int count = 0;
//
//        for (int i = 0; i < iw_header_list.size(); i++) {
//
//                spinnerList.add(iw_header_list.get(i));
//                count = count + 1;
//        }
//
//        tvCount.setText(String.valueOf(count));
//
//        return spinnerList;
//    }
    private ArrayList<ARCollectionHeaderDataModel> spiner(int position) {
        ArrayList<ARCollectionHeaderDataModel> spinnerList = new ArrayList<>();
        String selectedCustomerId = spinnerArList.get(position).getId();

        if (!selectedCustomerId.equals("0")) {
            for (ARCollectionHeaderDataModel item : iw_header_list) {
                if (item.getCusID().equals(selectedCustomerId)) {
                    spinnerList.add(item);
                }
            }
        }
        tvCount.setText(String.valueOf(spinnerList.size()));
        return spinnerList;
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
        if (String.valueOf(tag).equals(GetKPIInvoiceTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.GetKPIInvoicePHP);
                    logFile.generateKeyValueLog("Response", response);
                }
                clearData();
                tvNoData.setVisibility(View.VISIBLE);
                tvCount.setText(String.valueOf(iw_header_list.size()));

                setSpinnerCash(iw_header_list);
            } else {

                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetKPIInvoiceJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    tvNoData.setVisibility(View.GONE);
                    clearData();
                    double total = 0.00;
                    for (int i = 0; i < res.length; i++) {
                        ARCollectionHeaderDataModel model = new ARCollectionHeaderDataModel();
                        model.setCusID(res[i][0]);
                        model.setCustomerCode(res[i][1]);
                        model.setGrandTotal(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",(Double.parseDouble(res[i][3]))));
                        model.setInvID(res[i][4]);
                        model.setTotalQty(res[i][5]);
                        model.setInvoiceType(res[i][6]);
                        model.setHUOM(res[i][8]);
                        model.setLUOM(res[i][9]);
                        model.setHqty(res[i][10]);
                        model.setLqty(res[i][11]);
                        model.setReturnType(res[i][12]);
                        if(languageManager.getLang().equals("en")){
                            model.setCustomerName(res[i][2]);
                            model.setArea_Name(res[i][7]);
                        }
                        else{
                            model.setCustomerName(res[i][13]);
                            model.setArea_Name(res[i][14]);
                        }
                        iw_header_list.add(model);
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    setSpinnerCash(iw_header_list);
                    tvCount.setText(String.valueOf(iw_header_list.size()));
                    customerInvoiceAdapter.notifyDataSetChanged();
                }else {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.GetKPIInvoicePHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                }
            }

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(GetKPIInvoiceTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog(Constants.GetKPIInvoicePHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }
    }
    private void showDatePicker(final TextView textView, String flag) {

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
                        fromDate = parsedDate;SimpleDateFormat inputFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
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
        if (flag.equals("start")) {
            SimpleDateFormat format = new SimpleDateFormat(DateTimeModel.DD_MMM_YYYY_2, Locale.US);
            Date date;
            try {
                date = format.parse(tvToDate.getText().toString());
                long c2 = date.getTime();
                dialog.getDatePicker().setMaxDate(c2);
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

    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {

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
    @TargetApi(Build.VERSION_CODES.O)
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void getfromcustomerdata() {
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
                    .setUrl(URLNEW + Constants.GetKPIInvoicePHP)
                    .setKeys(Constants.GetKPIInvoiceKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(), customer_id, inv_ID, fromDate, toDate,item_id})
                    .setTag(GetKPIInvoiceTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .setExcludePrinting("arp_Image1")
                    .start();

        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
        }
    }

    @TargetApi(Build.VERSION_CODES.O)
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void gettocustomerdata() {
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
                    .setUrl(URLNEW + Constants.GetKPIInvoicePHP)
                    .setKeys(Constants.GetKPIInvoiceKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(), customer_id, inv_ID, fromDate, toDate,item_id})
                    .setTag(GetKPIInvoiceTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .setExcludePrinting("arp_Image1")
                    .start();

        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
        }
    }
}