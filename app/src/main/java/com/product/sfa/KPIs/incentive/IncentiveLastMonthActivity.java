package com.product.sfa.KPIs.incentive;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.KPIs.ExpiryNotification.NotificationArrayList;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.ConstantsNew.KPILastMonthIncentiveTag;


import java.util.Calendar;

public class IncentiveLastMonthActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {


    TextView tv_selected_month,tv_incentive_cut_off_val,tv_IncentiveElgAmt_val,tv_Route_val,tv_total_sl_val,tv_closing_tym_val,tv_closing_status_val,tv_approved_inc_val,tv_calculatedIncentive_val;
    RecyclerView rvItems;
    View inventView;
    RelativeLayout rlBack;
    LinearLayout ll_calender;
    TextView tvAppBarTitle;
    LanguageManager languageManager;
    IncentiveLastMonthAdapter incentiveLastMonthAdapter;
    String startDate,previousMonth1,previousMonthYear,preDate;

    private ArrayList<IncentiveArrayList> arList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_incentive_last_month);
        cast();
        getIntentValues();
        initValuesToViews();
        initItemsRecylerView();
        lisners();
    }
    @Override
    protected void onResume() {
        super.onResume();
        callLastMonth("",startDate);

    }


    private void getIntentValues() {
        if (getIntent().hasExtra("previousMonth1")) {
            previousMonth1 = getIntent().getStringExtra("previousMonth1");
            previousMonthYear = getIntent().getStringExtra("previousMonthYear");
            preDate = getIntent().getStringExtra("preDate");
            startDate=preDate;
            if (LoginSharedPref.getMnthYear().equals(""))
                tv_selected_month.setText(previousMonthYear);
            else{
                tv_selected_month.setText(LoginSharedPref.getMnthYear());
                startDate=(LoginSharedPref.getMnthYear());
            }

        } else {
            throw new RuntimeException("No customerId has been send via intent");
        }

    }


    private void lisners() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }



        });

        ll_calender.setOnClickListener(v -> showMonthYearDialog(tv_selected_month));
    }
//    private void showMonthYearPicker(TextView targetTextView) {
//        final Calendar calendar = Calendar.getInstance();
//        int year = calendar.get(Calendar.YEAR);
//        int month = calendar.get(Calendar.MONTH);
//
//        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
//                (view, selectedYear, selectedMonth, selectedDay) -> {
//                    String[] months = new java.text.DateFormatSymbols().getShortMonths();
//                    String formatted = months[selectedMonth].toUpperCase() + " " + selectedYear;
//                    targetTextView.setText(formatted); // 👈 Only "APR 2025"
//                }, year, month, 1); // Default day = 1 (ignored)
//
//        // Hide the day spinner
//        try {
//            datePickerDialog.getDatePicker().findViewById(
//                    getResources().getIdentifier("day", "id", "android")).setVisibility(View.GONE);
//        } catch (Exception e) {
//            e.printStackTrace(); // Safe fallback
//        }
//
//        datePickerDialog.setTitle("Select Month and Year");
//        datePickerDialog.show();
//    }

//    private void showMonthYearDialog(TextView targetTextView) {
//        final Calendar calendar = Calendar.getInstance();
//        int currentMonth = calendar.get(Calendar.MONTH);
//        int currentYear = calendar.get(Calendar.YEAR);
//
//        // Inflate custom layout
//        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_month_year_picker, null);
//        final NumberPicker monthPicker = dialogView.findViewById(R.id.monthPicker);
//        final NumberPicker yearPicker = dialogView.findViewById(R.id.yearPicker);
//
//        // Set month values
//        final String[] months = new DateFormatSymbols(Locale.ENGLISH).getShortMonths();
//        monthPicker.setMinValue(0);
//        monthPicker.setMaxValue(11);
//        monthPicker.setDisplayedValues(months);
//        monthPicker.setValue(currentMonth);
//
//        // Set year values
//        yearPicker.setMinValue(1000);
//        yearPicker.setMaxValue(2099);
//        yearPicker.setValue(currentYear);
//
//
//
//
//        // Build and show dialog
//        new AlertDialog.Builder(this)
//                .setView(dialogView)
//                .setPositiveButton("OK", (dialog, which) -> {
//                    int selectedMonth = monthPicker.getValue(); // 0-based (0 = Jan)
//                    int selectedYear = yearPicker.getValue();
//                    startDate = String.format(Locale.ENGLISH, "%04d-%02d-01", selectedYear, selectedMonth + 1);
//
//                    callLastMonth("",startDate);
//                    String selected = months[monthPicker.getValue()].toUpperCase() + " " + yearPicker.getValue();
//                    targetTextView.setText(selected);
//
//                })
//                .setNegativeButton("Cancel", null)
//                .show();
//    }
//

//    private void showMonthYearDialog(TextView targetTextView) {
//        final Calendar calendar = Calendar.getInstance();
//
//        // Move to previous month
//        calendar.add(Calendar.MONTH, -1);
//        int previousMonth = calendar.get(Calendar.MONTH);
//        int previousYear = calendar.get(Calendar.YEAR);
//
//        // Inflate custom layout
//        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_month_year_picker, null);
//        final NumberPicker monthPicker = dialogView.findViewById(R.id.monthPicker);
//        final NumberPicker yearPicker = dialogView.findViewById(R.id.yearPicker);
//
//        // Set month values
//        final String[] months = new DateFormatSymbols(Locale.ENGLISH).getShortMonths();
//        monthPicker.setMinValue(0);
//        monthPicker.setMaxValue(11);
//        monthPicker.setDisplayedValues(months);
//        monthPicker.setValue(previousMonth); // Set to previous month
//
//        // Set year values
//        yearPicker.setMinValue(1000);
//        yearPicker.setMaxValue(2099);
//        yearPicker.setValue(previousYear); // Set to year of the previous month
//
//        // Build and show dialog
//        new AlertDialog.Builder(this)
//                .setView(dialogView)
//                .setPositiveButton("OK", (dialog, which) -> {
//                    int selectedMonth = monthPicker.getValue(); // 0-based (0 = Jan)
//                    int selectedYear = yearPicker.getValue();
//                    startDate = String.format(Locale.ENGLISH, "%04d-%02d-01", selectedYear, selectedMonth + 1);
//
//                    callLastMonth("", startDate);
//
//                    String selected = months[selectedMonth].toUpperCase() + " " + selectedYear;
//                    targetTextView.setText(selected);
//                })
//                .setNegativeButton("Cancel", null)
//                .show();
//    }
//

    private void showMonthYearDialog(TextView targetTextView) {
        final Calendar calendar = Calendar.getInstance();

        // Default to previous month
        int prefillMonth;
        int prefillYear;

        String currentSelection = targetTextView.getText().toString().trim();

        if (!currentSelection.isEmpty()) {
            try {
                String[] parts = currentSelection.split(" ");
                if (parts.length == 2) {
                    prefillMonth = Arrays.asList(new DateFormatSymbols(Locale.ENGLISH).getShortMonths())
                            .indexOf(parts[0].substring(0, 1).toUpperCase() + parts[0].substring(1).toLowerCase());
                    prefillYear = Integer.parseInt(parts[1]);
                } else throw new Exception("Invalid format");
            } catch (Exception e) {
                calendar.add(Calendar.MONTH, -1);
                prefillMonth = calendar.get(Calendar.MONTH);
                prefillYear = calendar.get(Calendar.YEAR);
            }
        } else {
            calendar.add(Calendar.MONTH, -1);
            prefillMonth = calendar.get(Calendar.MONTH);
            prefillYear = calendar.get(Calendar.YEAR);
        }

        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_month_year_picker, null);
        final NumberPicker monthPicker = dialogView.findViewById(R.id.monthPicker);
        final NumberPicker yearPicker = dialogView.findViewById(R.id.yearPicker);

        final String[] months = new DateFormatSymbols(Locale.ENGLISH).getShortMonths();
        monthPicker.setMinValue(0);
        monthPicker.setMaxValue(11);
        monthPicker.setDisplayedValues(months);
        monthPicker.setValue(prefillMonth);

        yearPicker.setMinValue(1000);
        yearPicker.setMaxValue(2099);
        yearPicker.setValue(prefillYear);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(dialogView)
                .setPositiveButton("OK", null) // set null here to override later
                .setNegativeButton("Cancel", null)
                .create();

        dialog.setOnShowListener(d -> {
            Button okButton = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            okButton.setOnClickListener(v -> {
                int selectedMonth = monthPicker.getValue();
                int selectedYear = yearPicker.getValue();

                Calendar now = Calendar.getInstance();
                int currentMonth = now.get(Calendar.MONTH);
                int currentYear = now.get(Calendar.YEAR);

                // Restrict future selection
                if (selectedYear > currentYear || (selectedYear == currentYear && selectedMonth > currentMonth)) {
                    Toast.makeText(this, "Future months not allowed", Toast.LENGTH_SHORT).show();
                } else {
                    startDate = String.format(Locale.ENGLISH, "%04d-%02d-01", selectedYear, selectedMonth + 1);
                    callLastMonth("", startDate);
                    String selected = months[selectedMonth].toUpperCase() + " " + selectedYear;
                    LoginSharedPref.setMnthYear(selected);
                    targetTextView.setText(selected);
                    dialog.dismiss();
                }
            });
        });

        dialog.show();
    }


    private void initValuesToViews() {
        tvAppBarTitle.setText("Last Month Incentive");
        tv_Route_val.setText(LoginSharedPref.getRouteCode());

    }

    private void callLastMonth(String type ,String startDate) {

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + ConstantsNew.KPILastMonthIncentivePHP)
                .setTag(KPILastMonthIncentiveTag)
                .setListener(this)
                .setKeys(ConstantsNew.KPILastMonthIncentiveRequestKeys)
                .setValues(new String[]{LoginSharedPref.getRouteId(),startDate})
                .setSupplementary(null)
                .setLogfile(true)
                .start();

    }

    private void cast() {
        inventView = findViewById(R.id.abl_customer_selection);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        rlBack = inventView.findViewById(R.id.rl_back);
        tv_Route_val = findViewById(R.id.tv_Route_val);
        ll_calender = findViewById(R.id.ll_calender);

        tv_incentive_cut_off_val = findViewById(R.id.tv_incentive_cut_off_val);
        tv_calculatedIncentive_val = findViewById(R.id.tv_calculatedIncentive_val);
        tv_approved_inc_val = findViewById(R.id.tv_approved_inc_val);

        tv_closing_tym_val = findViewById(R.id.tv_closing_tym_val);
        tv_closing_status_val = findViewById(R.id.tv_closing_status_val);

        tv_total_sl_val = findViewById(R.id.tv_total_sl_val);
        tv_selected_month = findViewById(R.id.tv_selected_month);

        languageManager = new LanguageManager(this);

    }

    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_Items);
        setCustomerLayoutManager();
        incentiveLastMonthAdapter = new IncentiveLastMonthAdapter(this, arList);
        rvItems.setAdapter(incentiveLastMonthAdapter);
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        if (String.valueOf(tag).equals(KPILastMonthIncentiveTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {

                arList.clear();

                tv_incentive_cut_off_val.setText("");
                tv_total_sl_val.setText("");
                tv_calculatedIncentive_val.setText("");
                tv_approved_inc_val.setText("");
                tv_closing_tym_val.setText("");
                tv_closing_status_val.setText("");

                incentiveLastMonthAdapter.notifyDataSetChanged();

            } else {


                String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.KPILastMonthIncentiveRequestJson,
                        Constants.JSON_ARRAY_RESULT);
                arList.clear();
                for (int i = 0; i < res.length; i++)
                {

                    // RotCode,RotName,CusCode,CusName,StartDate,EndDate,Name,PrdName,PrdCode,ComName,ComCode;
                    IncentiveArrayList model = new IncentiveArrayList();
//                    model.setRotCode(res[i][0]);
//                    model.setRotName(res[i][1]);
//                    model.setCusCode(res[i][2]);
//                    model.setCusName(res[i][3]);
//                    model.setStartDate(res[i][4]);
//                    model.setEndDate(res[i][5]);
//                    model.setName(res[i][6]);
//                    model.setPrdName(res[i][7]);
//                    model.setPrdCode(res[i][8]);
                    tv_Route_val.setText(res[i][0]);
                    tv_incentive_cut_off_val.setText(res[i][2]);
                    tv_total_sl_val.setText(res[i][3]);
                    tv_calculatedIncentive_val.setText(res[i][4]);
                    tv_approved_inc_val.setText(res[i][5]);
                    // tv_approved_inc_val.setText("120005.");
                    tv_closing_tym_val.setText(res[i][9]);
                    tv_closing_status_val.setText(res[i][10]);
                    if (res[i][10].equals("Closed"))
                        tv_closing_status_val.setTextColor(ContextCompat.getColor(this, R.color.green));
                    else
                        tv_closing_status_val.setTextColor(ContextCompat.getColor(this, R.color.red));


                }
                for (String[] re : res) {
                    String JobHeaderJson = "{\"IncentiveLevels\":" + re[11] + "}";
                    String[][] resNew = CustomVolleyRequest.returnResponse(JobHeaderJson, ConstantsNew.KPILastMonthIncentiveLevelJson,
                            ConstantsNew.JSON_ARRAY_INCENTIVE);
                    arList.clear();
                    for (int j = 0; j < resNew.length; j++) {
                        IncentiveArrayList model = new IncentiveArrayList();
                        model.setLevel(resNew[j][0]);
                        model.setInd_SalesValue(resNew[j][1]);
                        model.setInd_Incentive(resNew[j][2]);
                        model.setInd_ApprovedIncentiveAmount(resNew[j][3]);

                        arList.add(model);

                    }
                    incentiveLastMonthAdapter.notifyDataSetChanged();
                }

//                    model.setComName(res[i][9]);
//                    model.setComCode(res[i][10]);




            }

        }


    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}