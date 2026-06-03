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
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.itemwisesales.IWLastVistHeaderAdapter;
import com.product.sfa.fieldservice.servicerequest.closedrequest.ClosedRequestActivity;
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
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetKpiItemWiseKeys;
import static com.product.sfa.utils.volley.Constants.GetKpiItemWisePHP;
import static com.product.sfa.utils.volley.Constants.GetKpiItemWiseTag;
import static com.product.sfa.utils.volley.Constants.GetMnthTillDatenLastThirtyDaysHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetMnthTillDatenLastThirtyDaysHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetMnthTillDatenLastThirtyDaysHeaderTag;
import static java.util.Calendar.DAY_OF_MONTH;
import static java.util.Calendar.MONTH;
import static java.util.Calendar.YEAR;
import static java.util.Calendar.getInstance;

public class ItemWiseSalesHeaderActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners {
    private ArrayList<ARCollectionHeaderDataModel> iw_header_list = new ArrayList<>();
    private RecyclerView rvIWMtdList;
    ImageView ivBack,ivClear;
    CardView cvSearch;
    EditText etSearch;
    CardView cvDate1,cvDate2,cvCustomer;
    TextView tvActivityTitle, tvNoData, tvCount,tvIW,tvFromDate,tvToDate,tvCusName;
    RelativeLayout rl_title,rlBack;
    View albView;
    private ItemWiseSalesAdapter itemWiseSalesAdapter;
    ProgressBar progressBar;
    private LogFile logFile;
    LanguageManager languageManager;
    String fromDate ="",toDate ="",customer_id="0",customerCode,customerName;
    int datePickerFlag = 0;
    SpinnerAdapter schAdapter;
    private Spinner scheduleSpinner;
    private ArrayList<SpinnerDataModel> spinnerCusList;
    private boolean isSpinnerInitialized = false;
    @TargetApi(Build.VERSION_CODES.O)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_wise_sales_header);
        cast();
        getIntentValues();
        initValuesToViews();
        initCustomerRecyclerView();
        listeners();
        getcustomerdata();
        setsubCatSpinner();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            if (customer_id != null && !customer_id.equals("0")) {
                customerCode = CustomerTableAdapter.getSingleCustomerCode(customer_id);
                customerName = CustomerTableAdapter.getSingleCustomerName(customer_id);
                cvCustomer.setVisibility(View.VISIBLE);
            } else {
                customer_id = "0";
                cvCustomer.setVisibility(View.GONE);
            }
        } else {
            customer_id = "0";
            cvCustomer.setVisibility(View.GONE);
        }

    }

    private void setsubCatSpinner() {
        spinnerCusList.clear();

        SpinnerDataModel allItems = new SpinnerDataModel();
        allItems.setId("0");
        allItems.setName(getResources().getString(R.string.all_items));
        spinnerCusList.add(allItems);

        if (customer_id != null && !customer_id.equals("0")) {
            SpinnerDataModel customerItem = new SpinnerDataModel();
            customerItem.setId(customer_id);
            customerItem.setName(customerCode + " - " + customerName);
            spinnerCusList.add(customerItem);
        }

        schAdapter = new SpinnerAdapter(this, spinnerCusList);
        scheduleSpinner.setAdapter(schAdapter);

        if (customer_id != null && !customer_id.equals("0")) {
            scheduleSpinner.setSelection(1);
            cvCustomer.setVisibility(View.VISIBLE);
        } else {
            scheduleSpinner.setSelection(0);
          //  cvCustomer.setVisibility(View.GONE);
        }
        isSpinnerInitialized = false;

        scheduleSpinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {

                if (!isSpinnerInitialized) {
                    isSpinnerInitialized = true;
                    return;
                }

                SpinnerDataModel selected = (SpinnerDataModel) parent.getItemAtPosition(position);

                if (selected.getId().equals("0")) {
                    customer_id = "0";
               //     cvCustomer.setVisibility(View.GONE);
                } else {
                    customer_id = selected.getId();
                    customerCode = CustomerTableAdapter.getSingleCustomerCode(customer_id);
                    customerName = CustomerTableAdapter.getSingleCustomerName(customer_id);
                   // tvCusName.setText(" " + customerCode + " - " + customerName);
                    cvCustomer.setVisibility(View.VISIBLE);
                }

                getcustomerdata();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) { }
        });
    }



    public void onBackPressed() {
        finish();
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
                    .setUrl(URLNEW + GetKpiItemWisePHP)
                    .setListener(this)
                    .setKeys(GetKpiItemWiseKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(),fromDate,toDate,customer_id})
                    .setTag(GetKpiItemWiseTag)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .setExcludePrinting("arp_Image1")
                    .start();

        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
        }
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
        tvFromDate = findViewById(R.id.tv_date_ar_mtd_header);
        tvToDate = findViewById(R.id.tv_date2_ar_mtd_header);
        etSearch = findViewById(R.id.et_search);
        ivClear = findViewById(R.id.iv_clear);
        cvSearch = findViewById(R.id.cv_search);
        cvCustomer = findViewById(R.id.cv_customer);
        tvCusName = findViewById(R.id.tv_select_customer);
        scheduleSpinner = findViewById(R.id.sp_customers);
        spinnerCusList = new ArrayList<>();
        progressBar = new ProgressBar(this);
        new DismissKeyboard(this, findViewById(R.id.rl_ar_mtd_header));
        languageManager = new LanguageManager(this);


    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.item_wise_sales));

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
        Calendar fromCalendar = Calendar.getInstance();
        //    fromCalendar.set(Calendar.DAY_OF_MONTH,1);
        fromCalendar.add(Calendar.DAY_OF_MONTH, -30);
        tvFromDate.setText(dateFormat.format(fromCalendar.getTime()));

        Calendar toCalendar = Calendar.getInstance();
        tvToDate.setText(dateFormat.format(toCalendar.getTime()));
    }
    private void initCustomerRecyclerView() {
        rvIWMtdList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        itemWiseSalesAdapter = new ItemWiseSalesAdapter(this, iw_header_list,customer_id);
        rvIWMtdList.setAdapter(itemWiseSalesAdapter);
    }
    private void clearData() {
        iw_header_list.clear();
        itemWiseSalesAdapter.notifyDataSetChanged();
    }
    private void listeners() {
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
//                    tvCount.setText(String.valueOf(iw_header_list.size()));

                }
            }

            @Override
            public void afterTextChanged(Editable editable) {
                itemWiseSalesAdapter.updateList(filter(editable.toString().toLowerCase()));

                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                }

            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
            tvCount.setText(String.valueOf(iw_header_list.size()));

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
    public ArrayList<ARCollectionHeaderDataModel> filter(String searchKey) {
        ArrayList<ARCollectionHeaderDataModel> list = new ArrayList<>();
        for (int i = 0; i < iw_header_list.size(); i++) {
            ARCollectionHeaderDataModel model = iw_header_list.get(i);
            if (model.getItemCode().toLowerCase().contains(searchKey) || model.getItemName().toLowerCase().contains(searchKey) ) {
                list.add(model);
            }
        }
        tvCount.setText(String.valueOf(list.size()));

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


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.GetKpiItemWiseTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(GetKpiItemWisePHP);
                    logFile.generateKeyValueLog("Response", response);
                }
                clearData();
                tvNoData.setVisibility(View.VISIBLE);
                tvCount.setText(String.valueOf(iw_header_list.size()));
            } else {

                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetKpiItemWiseJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    tvNoData.setVisibility(View.GONE);
                    clearData();
                    for (int i = 0; i < res.length; i++) {
                        ARCollectionHeaderDataModel model = new ARCollectionHeaderDataModel();
                        model.setItemID(res[i][0]);
                        model.setItemCode(res[i][1]);
                        if(languageManager.getLang().equals("en"))
                             model.setItemName(res[i][2]);
                        else
                            model.setItemName(res[i][6]);
                        model.setTotalInvoice(res[i][4]);
                        if(res[i][3] == null){
                            model.setGrandTotal(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.00));
                        }else {
                            model.setGrandTotal(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",(Double.parseDouble(res[i][3]))));
                        }
                        model.setTotalQty(res[i][5]);

                        iw_header_list.add(model);

                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvCount.setText(String.valueOf(iw_header_list.size()));
                    itemWiseSalesAdapter.notifyDataSetChanged();
                }else {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(GetKpiItemWisePHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(GetKpiItemWiseTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog(GetKpiItemWisePHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }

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
                    .setUrl(URLNEW + GetKpiItemWisePHP)
                    .setListener(this)
                    .setKeys(GetKpiItemWiseKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(),fromDate,toDate,customer_id})
                    .setTag(GetKpiItemWiseTag)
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
                    .setUrl(URLNEW + GetKpiItemWisePHP)
                    .setListener(this)
                    .setKeys(GetKpiItemWiseKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(),fromDate,toDate,customer_id})
                    .setTag(GetKpiItemWiseTag)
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