package com.product.sfa.KPIs.MerchandisingDashBoard;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import static com.product.sfa.utils.volley.Constants.GetKPIMerchReturnRequestCompletedPHP;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchReturnRequestCompletedTag;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchReturnRequestPHP;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchReturnRequestTag;
import static java.util.Calendar.DAY_OF_MONTH;
import static java.util.Calendar.MONTH;
import static java.util.Calendar.YEAR;
import static java.util.Calendar.getInstance;

public class MerchandisingReturnRequestActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        DatePickerDialog.OnDateSetListener {
    View albView;
    RecyclerView rvReturnReqList;
    TextView tvCount, tvNoData, tvActivityTitle, tvDate, tv_start_date_invoice_header, tv_end_date;
    ImageView ivBack, ivMenu;
    ProgressBar progressBar;
    String page, captureDate,customer_id;
    RelativeLayout rlBack;
    CardView cvDate, cv_end_date, cv_start_date;
    private MerchandisigReturnRequestAdapter returnRequestAdapter;
    private ArrayList<ReturnRequestDataModel> retRqList = new ArrayList<>();
    String StartDate = "", EndDate = "";
    LanguageManager languageManager;

    private Spinner spCategories;
    ArrayList<SpinnerDataModel> spinnerList;
    com.product.sfa.utils.spinner.SpinnerAdapter SpinnerAdapter;
    String spinnerValue;

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_merchandising_return_request);

        cast();
//        LocalDate currentDate = LocalDate.now();
//        LocalDate startDate = currentDate.minusDays(30);
//        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd", Locale.US);
//
//        StartDate = startDate.format(dateFormatter);
//        EndDate = currentDate.format(dateFormatter);
        getIntentValues();
        listeners();
        intentValuesToView();
        initRecyclerView();
        setSpinnerData();


    }

    @Override
    protected void onResume() {
        super.onResume();
        if (page.equals("requested")) {
            getReturnRequestData(StartDate, EndDate);
        } else {
            getReturnRequestCompletedData(StartDate, EndDate);
        }
    }

    private void getIntentValues() {

        if (getIntent().hasExtra("page")) {
            page = getIntent().getStringExtra("page");
            customer_id = getIntent().getStringExtra("customer_id");

        }
    }

    private void setSpinnerData() {
        String[] sections = {getResources().getString(R.string.All), getResources().getString(R.string.requested), getResources().getString(R.string.app)};
        spinnerList.clear();
        for (int i = 0; i < sections.length; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spinnerList.add(model);
        }
        SpinnerAdapter = new SpinnerAdapter(MerchandisingReturnRequestActivity.this, spinnerList);
        spCategories.setAdapter(SpinnerAdapter);
        if (page.equals("requested")) {
            spCategories.setAdapter(SpinnerAdapter);
            spCategories.setSelection(1);


        } else if (page.equals("approved")) {
            spCategories.setAdapter(SpinnerAdapter);
            spCategories.setSelection(2);

        } else {
            spCategories.setSelection(0);
            spCategories.setAdapter(SpinnerAdapter);
        }

    }

    private ArrayList<ReturnRequestDataModel> spinner(int position) {
        ArrayList<ReturnRequestDataModel> spinnerList = new ArrayList<>();
        if (position == 1) {
            for (int i = 0; i < retRqList.size(); i++) {
                if (retRqList.get(i).getStatus() != null && retRqList.get(i).getStatus().equalsIgnoreCase("P")) {
                    spinnerList.add(retRqList.get(i));
                }
            }
            tvCount.setText(String.valueOf(spinnerList.size()));
            return spinnerList;
        } else if (position == 2) {
            for (int i = 0; i < retRqList.size(); i++) {
                if (retRqList.get(i).getStatus() != null && retRqList.get(i).getStatus().equalsIgnoreCase("At")) {
                    spinnerList.add(retRqList.get(i));
                }
            }
            tvCount.setText(String.valueOf(spinnerList.size()));
            return spinnerList;
        } else {
            tvCount.setText(String.valueOf(retRqList.size()));
            return retRqList;

        }

    }

    private void getReturnRequestData(String startDate, String endDate) {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetKPIMerchReturnRequestPHP + "?startDate=" + startDate + "&endDate=" + endDate)
                    .setTag(GetKPIMerchReturnRequestTag)
                    .setListener(this)
                    .setKeys(Constants.GetKPIMerchReturnRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), StartDate, EndDate,customer_id})
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

//        returnRequestAdapter.notifyDataSetChanged();
    }

    private void getReturnRequestCompletedData(String startDate, String endDate) {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetKPIMerchReturnRequestCompletedPHP + "?startDate=" + startDate + "&endDate=" + endDate)
                    .setTag(GetKPIMerchReturnRequestCompletedTag)
                    .setListener(this)
                    .setKeys(Constants.GetKPIMerchReturnRequestCompletedRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), StartDate, EndDate,customer_id})
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

//        returnRequestAdapter.notifyDataSetChanged();
    }

    private void initRecyclerView() {
        rvReturnReqList = findViewById(R.id.rv_return_requests);
        setCustomerLayoutManager();
        returnRequestAdapter = new MerchandisigReturnRequestAdapter(this, retRqList);
        rvReturnReqList.setAdapter(returnRequestAdapter);
    }

    private void setCustomerLayoutManager() {
        rvReturnReqList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }


    private void intentValuesToView() {
        if ("requested".equals(page)) {
            tvActivityTitle.setText(getResources().getString(R.string.return_requests));
        } else if ("approved".equals(page)) {
            tvActivityTitle.setText(getResources().getString(R.string.approved_return_requests));

        }
    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        spCategories.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                spinnerValue = spinnerList.get(position).getName();
                if (spinnerValue.equals("All")) {
                    returnRequestAdapter.updateList(retRqList);
                    tvCount.setText(String.valueOf(retRqList.size()));
                } else {

                    returnRequestAdapter.updateList(spinner(position));

                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
//        cvDate.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                showDatePickerDialog();
//            }
//        }
        cv_start_date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                showDatePicker(tv_start_date_invoice_header, "start");
                StartDate = String.valueOf(tv_start_date_invoice_header.getText());

            }

        });

        cv_end_date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (tv_start_date_invoice_header.getText().equals("dd-mm-yyyy")) {
                    Toast.makeText(MerchandisingReturnRequestActivity.this, getString(R.string.Select_start_date), Toast.LENGTH_SHORT).show();
                } else {
                    showDatePicker(tv_end_date, "end");
                    EndDate = String.valueOf(tv_end_date.getText());

                    // getItemData();
                }

            }
        });

    }

    private void showDatePicker(final TextView textView, String flag) {
        Calendar c = getInstance();
        final int mYear = c.get(YEAR);
        final int mMonth = c.get(MONTH);
        final int mDay = c.get(DAY_OF_MONTH);

        DatePickerDialog dialog = new DatePickerDialog(this,
                AlertDialog.THEME_HOLO_LIGHT,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        String date = String.format(Locale.US, "%d-%02d-%02d", year, (monthOfYear + 1), dayOfMonth);
                        DateTimeModel model = new DateTimeModel();
                        model.setValue(date);
                        model.setFromFormat(DateTimeModel.YYYY_MM_DD);
                        model.setToFormat(DateTimeModel.DD_MMM_YYYY_2);
                        String parsedDate = DateTimeUtils.parseTwoDateFormats(model);
                        textView.setText(parsedDate);
                        if (textView.getId() == R.id.tv_start_date_invoice_header) {
                            StartDate = parsedDate;
                        } else if (textView.getId() == R.id.tv_end_date) {
                            EndDate = parsedDate;
                        }

                        // Filter data based on the selected dates
                        filterDate(StartDate, EndDate);
                    }
                }, mYear, mMonth, mDay);

        if (flag.equals("end")) {
            // Set min date for end date picker based on start date
            SimpleDateFormat format = new SimpleDateFormat(DateTimeModel.DD_MMM_YYYY_2, Locale.US);
            Date date;
            try {
                date = format.parse(tv_start_date_invoice_header.getText().toString());
                long c2 = date.getTime();
                dialog.getDatePicker().setMinDate(c2);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }

        dialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialogInterface) {
                // Handle dialog cancel event if needed
            }
        });

        dialog.show();
    }

    public void filterDate(String startDate, String endDate) {
        ArrayList<ReturnRequestDataModel> filteredList = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy", Locale.US);

        try {
            Date startDateObj = sdf.parse(startDate);
            Date endDateObj = sdf.parse(endDate);

            for (ReturnRequestDataModel model : retRqList) {
                Date modelDate = sdf.parse(model.getDate());
                if ((modelDate.equals(startDateObj) || modelDate.after(startDateObj)) &&
                        (modelDate.equals(endDateObj) || modelDate.before(endDateObj))) {
                    filteredList.add(model);
                }
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }

        updateRecyclerView(filteredList);
    }


    private void updateRecyclerView(ArrayList<ReturnRequestDataModel> filteredList) {
        returnRequestAdapter.updateList(filteredList); // Update with the filtered list
        tvCount.setText(String.valueOf(filteredList.size())); // Set count based on filtered list size

        if (filteredList.isEmpty()) {
            tvNoData.setVisibility(View.VISIBLE);
            rvReturnReqList.setVisibility(View.GONE);
        } else {
            tvNoData.setVisibility(View.GONE);
            rvReturnReqList.setVisibility(View.VISIBLE);
        }
    }



    @Override
    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {

//        String date = + dayOfMonth + "/" + (month+1) + "/" + year;
//        DateTimeModel model4 = new DateTimeModel();
//        model4.setValue(date);
//        model4.setFromFormat(DateTimeModel.DD_MM_YYYY3);
//        model4.setToFormat(DateTimeModel.DD_MMM_YYYY);
////        tvDate.setText(date);
//        String dateText = DateTimeUtils.parseTwoDateFormats(model4);
//        tvDate.setText(dateText);
//        captureDate = DateTimeUtils.parseTwoDateFormats(model4);
////        flag=1;
//        returnRequestAdapter.updateList(filterDate(captureDate));
//    }
//
//    public ArrayList<ReturnRequestDataModel> filterDate(String dateCapture) {
//        ArrayList<ReturnRequestDataModel> list = new ArrayList<>();
//        for (int i = 0; i < retRqList.size(); i++) {
//            ReturnRequestDataModel model = retRqList.get(i);
//            if (model.getDate().contains(dateCapture)) {
//                list.add(model);
//            }
//
//        }
//        tvCount.setText(String.valueOf(list.size()));
//
//        if (list.size() == 0) {
//            tvNoData.setVisibility(View.VISIBLE);
//        }else {
//            tvNoData.setVisibility(View.GONE);
//
//        }
//        return list;
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);

        tvCount=findViewById(R.id.tv_request_count);
        tvNoData=findViewById(R.id.tv_nodata_return_retuest);
        cvDate=findViewById(R.id.cv_date);
        tvDate=findViewById(R.id.tv_date);
        progressBar = new ProgressBar(this);
        spCategories=findViewById(R.id.sp_categories);
        spinnerList = new ArrayList<>();
        cv_end_date = findViewById(R.id.cv_end_date);
        cv_start_date = findViewById(R.id.cv_start_date);
        tv_start_date_invoice_header = findViewById(R.id.tv_start_date_invoice_header);
        tv_end_date = findViewById(R.id.tv_end_date);
        languageManager= new LanguageManager(this);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetKPIMerchReturnRequestTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    rvReturnReqList.setVisibility(View.GONE); // Hide the RecyclerView
                    tvCount.setText("0");

                } else {
                    tvNoData.setVisibility(View.GONE);
                    rvReturnReqList.setVisibility(View.VISIBLE); // Show the RecyclerView
                    retRqList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetKPIMerchReturnRequestJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        ReturnRequestDataModel model = new ReturnRequestDataModel();
                        model.setRequest_ID(res[i][0]);
                        model.setInvoiceNumber(res[i][1]);
                        model.setRequestNumber(res[i][2]);
                        model.setDate(res[i][3]);
                        model.setReturnType(res[i][4]);
                        model.setInvID(res[i][5]);
                        model.setCusID(res[i][6]);
                        model.setStatus(res[i][7]);
                        model.setCus_Code(res[i][8]);
                        if(languageManager.getLang().equals("en"))
                             model.setCus_Name(res[i][9]);
                        else
                             model.setCus_Name(res[i][17]);
                        model.setSubTotal(res[i][10]);
                        model.setVat(res[i][11]);
                        model.setTotal(res[i][12]);
                        model.setSignature(res[i][13]);
                        model.setAttachment(res[i][14]);
                        model.setRemark(res[i][15]);
                        model.setTime(res[i][16]);
                        retRqList.add(model);
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
//                    if (page.equals("requested"))  {
//                        returnRequestAdapter.updateList(spinner(1));
//
//
//                    } else if(page.equals("approved")){
//                        returnRequestAdapter.updateList(spinner(2));
//
//                    }
//                    else {
//                        returnRequestAdapter.updateList(spinner(0));
//                    }
                    returnRequestAdapter.notifyDataSetChanged();


//                    ArrayList<ReturnRequestDataModel> todayData = filterDate(tvDate.getText().toString());

//                    returnRequestAdapter.updateList(todayData);
                    tvCount.setText(String.valueOf(retRqList.size()));

                }
                break;
            }


            case GetKPIMerchReturnRequestCompletedTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    rvReturnReqList.setVisibility(View.GONE); // Hide the RecyclerView
                    tvCount.setText("0");

                } else {
                    tvNoData.setVisibility(View.GONE);
                    rvReturnReqList.setVisibility(View.VISIBLE); // Show the RecyclerView
                    retRqList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetKPIMerchReturnRequestCompletedJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        ReturnRequestDataModel model = new ReturnRequestDataModel();
                        model.setRequest_ID(res[i][0]);
                        model.setInvoiceNumber(res[i][1]);
                        model.setRequestNumber(res[i][2]);
                        model.setDate(res[i][3]);
                        model.setReturnType(res[i][4]);
                        model.setInvID(res[i][5]);
                        model.setCusID(res[i][6]);
                        model.setStatus(res[i][7]);
                        model.setCus_Code(res[i][8]);
                        if(languageManager.getLang().equals("en"))
                            model.setCus_Name(res[i][9]);
                        else
                            model.setCus_Name(res[i][17]);
                        model.setSubTotal(res[i][10]);
                        model.setVat(res[i][11]);
                        model.setTotal(res[i][12]);
                        model.setSignature(res[i][13]);
                        model.setAttachment(res[i][14]);
                        model.setRemark(res[i][15]);
                        model.setTime(res[i][16]);

                        retRqList.add(model);
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    returnRequestAdapter.notifyDataSetChanged();

//                    ArrayList<ReturnRequestDataModel> todayData = filterDate(tvDate.getText().toString());

//                    returnRequestAdapter.updateList(todayData);

                    tvCount.setText(String.valueOf(retRqList.size()));

                }
                break;
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}