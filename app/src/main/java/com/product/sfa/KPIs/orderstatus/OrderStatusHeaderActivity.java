package com.product.sfa.KPIs.orderstatus;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;


import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetDeliveryRouteTag;
import static com.product.sfa.utils.volley.Constants.LoadInHeaderListTag;
import static com.product.sfa.utils.volley.Constants.OrderHeaderListTag;
import static java.util.Calendar.DAY_OF_MONTH;
import static java.util.Calendar.MONTH;
import static java.util.Calendar.YEAR;
import static java.util.Calendar.getInstance;

public class OrderStatusHeaderActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    ArrayList<CollectionHeaderDataModel> CollectionHeaderArrayList = new ArrayList<>();
    RecyclerView rvItems;
    View inventView;
    RelativeLayout rlBack;
    CardView cvDate1,cvDate2,cvoutlet;
    TextView tvAppBarTitle, tvDate,tvNoData,tvCount,tvFromDate,tvToDate,tv_route;
    ImageView ivOrder;
    OrderStatusHeaderAdapter OrderAdapter;
    LanguageManager languageManager;
    public ProgressBar progressBar;
    private Spinner spinnerOrder,spinnerdeliveryroute;
    ArrayList<SpinnerDataModel> spinnerOrderList;
    ArrayList<SpinnerDataModel> spinnerdelrouteList;
    SpinnerAdapter SpinnerOrderAdapter,spinnerdelAdapter;
    String customer_id,customerCode,customerName;

    private static final int REQUEST_ROUTE = 100;

    String expDate ="";
    String orderStatus,delroute;
    String fromDate ="",toDate ="";
    int datePickerFlag = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CustomerTableAdapter.init(this);
        NewCollectionHeaderTableAdapter.init(this);

        setContentView(R.layout.activity_order_status_header);

        cast();
        getIntentValues();
        initValuestoviews();
        lisners();
        initItemsRecylerView();
        callOrderStatusHeaderPhp();
        deliverroutedata();
        setSpinnerOrderStatus();
        if (!customer_id.equals("0")) {
            tv_route.setText(customerCode + " - " + customerName);
            if (OrderAdapter != null) {
                applyAllFilters();
            }
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            if (customer_id != null && !customer_id.equals("0")) {
                customerCode = CustomerTableAdapter.getSingleCustomerCode(customer_id);
                customerName = CustomerTableAdapter.getSingleCustomerName(customer_id);

            } else {
                customer_id = "0";

            }
        } else {
            customer_id = "0";

        }

    }
    private void deliverroutedata() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetDeliveryRoutePHP)
                    .setTag(GetDeliveryRouteTag)
                    .setListener(this)
                    .setKeys(Constants.GetDeliveryRouteKeys)
                    .setValues(new String[]{

                    })
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(this, "No internet connection", Toast.LENGTH_SHORT).show();
        }

    }


    @Override
    public void onBackPressed() {
        finish();
    }
    private void initValuestoviews() {
            tvAppBarTitle.setText(R.string.Order_Status);
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
        Calendar fromCalendar = Calendar.getInstance();
        //    fromCalendar.set(Calendar.DAY_OF_MONTH,1);
        fromCalendar.add(Calendar.DAY_OF_MONTH, -30);
        tvFromDate.setText(dateFormat.format(fromCalendar.getTime()));

        Calendar toCalendar = Calendar.getInstance();
        tvToDate.setText(dateFormat.format(toCalendar.getTime()));

    }

    private void lisners() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        spinnerOrder.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (spinnerOrderList.get(position)!=null){
                    orderStatus = spinnerOrderList.get(position).getName();
                    if (orderStatus.equals("All Orders")){
                        OrderAdapter.updateList(CollectionHeaderArrayList);
                        tvCount.setText(String.valueOf(CollectionHeaderArrayList.size()));
                    }else {
                        applyAllFilters();
                    }
                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }

        });
        cvoutlet.setOnClickListener(v -> {
            Intent intent = new Intent(this, RouteCustomersListorderActivity.class);
            startActivityForResult(intent, REQUEST_ROUTE);
        });
        spinnerdeliveryroute.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (spinnerdelrouteList != null && position >= 0 && position < spinnerdelrouteList.size()) {
                    SpinnerDataModel selectedRoute = spinnerdelrouteList.get(position);
                    if (selectedRoute != null) {
                        delroute = selectedRoute.getId(); // will be "" for "All Routes"

                        if (TextUtils.isEmpty(delroute)) {
                            // Show all orders
                            OrderAdapter.updateList(CollectionHeaderArrayList);
                            tvCount.setText(String.valueOf(CollectionHeaderArrayList.size()));

                        } else {
                            // Filter by route ID
//                            tvCount.setText(String.valueOf(CollectionHeaderArrayList.size()));
                            applyAllFilters();

                        }
                    }
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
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
                        callOrderStatusHeaderPhp();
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
                        callOrderStatusHeaderPhp();
                    }
                });
            }
        });
    }

    private void cast() {
        inventView =findViewById(R.id.abl_customer_selection);
        tvAppBarTitle=inventView.findViewById(R.id.tv_activity_title);
        rlBack=inventView.findViewById(R.id.rl_back);
        tvNoData=findViewById(R.id.tv_no_data);
        tv_route=findViewById(R.id.tv_route);
        tvFromDate=findViewById(R.id.tv_start_date);
        tvToDate=findViewById(R.id.tv_date);
        spinnerOrder=findViewById(R.id.sp_order_status);
        spinnerdeliveryroute=findViewById(R.id.sp_route);
        tvCount=findViewById(R.id.tv_order_count);
        cvoutlet=findViewById(R.id.cv_spinner_outlet);
        cvDate1=findViewById(R.id.cv_spinner_status);
        cvDate2=findViewById(R.id.cv_exp_date);
        spinnerOrderList = new ArrayList<>();
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);

    }

    private void showDatePicker(final TextView textView, String flag) {
        Calendar c = Calendar.getInstance();

        // Try to preselect date if already set
        try {
            String currentText = textView.getText().toString().trim();
            if (!currentText.isEmpty() && !currentText.equalsIgnoreCase("dd MMM yyyy")) {
                Date date = new SimpleDateFormat("dd MMM yyyy", Locale.US).parse(currentText);
                c.setTime(date);
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }

        int mYear = c.get(Calendar.YEAR);
        int mMonth = c.get(Calendar.MONTH);
        int mDay = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dialog = new DatePickerDialog(this,
                AlertDialog.THEME_HOLO_LIGHT,
                (view, year, monthOfYear, dayOfMonth) -> {

                    // Step 1: Show date in UI (user readable format)
                    String displayDate = String.format(Locale.US, "%02d %s %04d",
                            dayOfMonth,
                            new SimpleDateFormat("MMM", Locale.US).format(new GregorianCalendar(year, monthOfYear, dayOfMonth).getTime()),
                            year);
                    textView.setText(displayDate);

                    // Step 2: Convert to API format (yyyyMMdd)
                    String apiDate = String.format(Locale.US, "%04d%02d%02d", year, (monthOfYear + 1), dayOfMonth);

                    // Step 3: Save to variable
                    if (textView.getId() == R.id.tv_date_ar_mtd_header) {
                        fromDate = apiDate;
                    } else if (textView.getId() == R.id.tv_date2_ar_mtd_header) {
                        toDate = apiDate;
                    }
                }, mYear, mMonth, mDay);

        // Set minimum date if "end" flag
        if (flag.equals("end")) {
            try {
                String startText = tvFromDate.getText().toString();
                Date date = new SimpleDateFormat("dd MMM yyyy", Locale.US).parse(startText);
                dialog.getDatePicker().setMinDate(date.getTime());
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }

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
    private void callOrderStatusHeaderPhp() {
        String fromDateStr = tvFromDate.getText().toString().trim();
        String toDateStr = tvToDate.getText().toString().trim();

        if (fromDateStr.isEmpty() || toDateStr.isEmpty()) {
            Toast.makeText(this, "Please select both dates", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            SimpleDateFormat inputFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
            SimpleDateFormat apiFormat = new SimpleDateFormat("yyyyMMdd", Locale.US);

            // Convert the date shown in TextView to API format
            String fromDate = apiFormat.format(inputFormat.parse(fromDateStr));
            String toDate = apiFormat.format(inputFormat.parse(toDateStr));

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.OrderHeaderListPHP)
                        .setTag(OrderHeaderListTag)
                        .setListener(this)
                        .setKeys(Constants.OrderHeaderListRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                fromDate,
                                toDate
                        })
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                Toast.makeText(this, "No internet connection", Toast.LENGTH_SHORT).show();
            }

        } catch (Exception e) {
            Toast.makeText(this, "Invalid date format", Toast.LENGTH_SHORT).show();
        }
    }



    private void initItemsRecylerView() {
        rvItems= findViewById(R.id.rv_order_data);
        setCustomerLayoutManager();
        OrderAdapter= new OrderStatusHeaderAdapter( this, CollectionHeaderArrayList);
        rvItems.setAdapter(OrderAdapter);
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

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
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


    private void setSpinnerOrderStatus() {
        String[] sections = {getResources().getString(R.string.All_Orders), getResources().getString(R.string.Sales_order), getResources().getString(R.string.Confirmed),getResources().getString(R.string.Quotation),getResources().getString(R.string.full_Delivered)};
        spinnerOrderList.clear();;
        for (int i = 0; i < 5; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spinnerOrderList.add(model);
        }
        SpinnerOrderAdapter = new SpinnerAdapter(OrderStatusHeaderActivity.this, spinnerOrderList);
        spinnerOrder.setAdapter(SpinnerOrderAdapter);
    }


    private ArrayList<CollectionHeaderDataModel> Filter(int position) {

        ArrayList<CollectionHeaderDataModel> spinnerList = new ArrayList<>();
        if (position == 1) {
            for (int i = 0; i < CollectionHeaderArrayList.size(); i++) {
                if (CollectionHeaderArrayList.get(i).getStatus().equalsIgnoreCase("P")) {
                    spinnerList.add(CollectionHeaderArrayList.get(i));
                }
            }
            tvCount.setText(String.valueOf(spinnerList.size()));
            if(spinnerList.size() > 0){
                tvNoData.setVisibility(View.GONE);
            }else {
                tvNoData.setVisibility(View.VISIBLE);

            }
            return spinnerList;
        }
        else if (position == 2) {
            for (int i = 0; i < CollectionHeaderArrayList.size(); i++) {
                if (CollectionHeaderArrayList.get(i).getStatus().equalsIgnoreCase("C")) {
                    spinnerList.add(CollectionHeaderArrayList.get(i));
                }
            }
            tvCount.setText(String.valueOf(spinnerList.size()));
            if(spinnerList.size() > 0){
                tvNoData.setVisibility(View.GONE);
            }else {
                tvNoData.setVisibility(View.VISIBLE);

            }
            return spinnerList;
        }  else if (position == 3) {
            for (int i = 0; i < CollectionHeaderArrayList.size(); i++) {
                if (CollectionHeaderArrayList.get(i).getStatus().equalsIgnoreCase("D")) {
                    spinnerList.add(CollectionHeaderArrayList.get(i));
                }
            }
            tvCount.setText(String.valueOf(spinnerList.size()));
            if(spinnerList.size() > 0){
                tvNoData.setVisibility(View.GONE);
            }else {
                tvNoData.setVisibility(View.VISIBLE);

            }
            return spinnerList;

        }
      else if (position == 4) {
        for (int i = 0; i < CollectionHeaderArrayList.size(); i++) {
            if (CollectionHeaderArrayList.get(i).getStatus().equalsIgnoreCase("DR")) {
                spinnerList.add(CollectionHeaderArrayList.get(i));
            }
        }
        tvCount.setText(String.valueOf(spinnerList.size()));
        if(spinnerList.size() > 0){
            tvNoData.setVisibility(View.GONE);
        }else {
            tvNoData.setVisibility(View.VISIBLE);

        }
        return spinnerList;
    }
        else {
            return CollectionHeaderArrayList;
        }

    }
//    private ArrayList<CollectionHeaderDataModel> Filterroute(String routeid) {
//
//        ArrayList<CollectionHeaderDataModel> spinnerList1 = new ArrayList<>();
//            for (int i = 0; i < CollectionHeaderArrayList.size(); i++) {
//                if (CollectionHeaderArrayList.get(i).getStatus().equalsIgnoreCase("P")) {
//                    spinnerList1.add(CollectionHeaderArrayList.get(i));
//                }
//            }
//            tvCount.setText(String.valueOf(spinnerList1.size()));
//            if (spinnerList1.size() > 0) {
//                tvNoData.setVisibility(View.GONE);
//            } else {
//                tvNoData.setVisibility(View.VISIBLE);
//
//            }
//            return spinnerList1;
//
//    }

    private ArrayList<CollectionHeaderDataModel> Filterroute(String routeName) {
        ArrayList<CollectionHeaderDataModel> filtered = new ArrayList<>();

        for (CollectionHeaderDataModel model : CollectionHeaderArrayList) {
            if (routeName.equals(model.getOrd_AssignedRot())) {
                filtered.add(model);
            }
        }

        return filtered;
    }
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(OrderHeaderListTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                tvNoData.setVisibility(View.VISIBLE);
                CollectionHeaderArrayList.clear();
                OrderAdapter.notifyDataSetChanged();
                if (OrderAdapter != null) {
                    applyAllFilters();
                }
            } else {

//                try {
                    tvNoData.setVisibility(View.GONE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.OrderHeaderListJson,
                            Constants.JSON_ARRAY_RESULT);
                    CollectionHeaderArrayList.clear();
                    for (int i = 0; i < res.length; i++) {
                        CollectionHeaderDataModel model = new CollectionHeaderDataModel();
                        model.setOrder_id(res[i][0]);
                        model.setClr_collection_number(res[i][1]);
                        model.setCollection_date(res[i][2]);
                        model.setCollection_time(res[i][3]);
                        model.setCus_id(res[i][4]);
                        model.setRot_ID(res[i][5]);
                        model.setStatus(res[i][6]);
                        model.setSubTotal(res[i][7]);
                        model.setVat(res[i][8]);
                        model.setGrandTotal(res[i][9]);
                        model.setExpectedDate(res[i][10]);
                        model.setPayment_type(res[i][11]);
                        model.setDiscount(res[i][12]);
                        model.setTotalAmount(res[i][13]);
                        model.setCustomer_code(res[i][14]);
                        model.setCustomer_name(res[i][15]);
                        model.setOrd_AssignedRot(res[i][16]);

                        CollectionHeaderArrayList.add(model);
                    }
                    OrderAdapter.notifyDataSetChanged();
                    tvCount.setText(String.valueOf(CollectionHeaderArrayList.size()));
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                if (OrderAdapter != null) {
                    applyAllFilters();
                }
//                }catch (Exception e){
//                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
//
//                }

            }
        }
        if (String.valueOf(tag).equals(GetDeliveryRouteTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) progressBar.dismiss();
                if (spinnerdelrouteList != null) spinnerdelrouteList.clear();
                if (spinnerdelAdapter != null) spinnerdelAdapter.notifyDataSetChanged();
            } else {
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetDeliveryRouteJson, Constants.JSON_ARRAY_RESULT);

                if (spinnerdelrouteList == null) spinnerdelrouteList = new ArrayList<>();
                spinnerdelrouteList.clear();

                // Add "All Routes" item
                SpinnerDataModel allRoute = new SpinnerDataModel();
                allRoute.setId("");        // empty means all routes
                allRoute.setCode("All Routes");
                allRoute.setName("All Routes");
                spinnerdelrouteList.add(allRoute);

                // Add API routes
                for (int i = 0; i < res.length; i++) {
                    SpinnerDataModel model = new SpinnerDataModel();
                    model.setId(res[i][0]);      // use ID as unique identifier
                    model.setCode(res[i][1]);
                    model.setName(res[i][2]);
                    spinnerdelrouteList.add(model);
                }

                if (spinnerdelAdapter == null) {
                    spinnerdelAdapter = new SpinnerAdapter(OrderStatusHeaderActivity.this, spinnerdelrouteList);
                    spinnerdeliveryroute.setAdapter(spinnerdelAdapter);
                } else {
                    spinnerdelAdapter.updateList(spinnerdelrouteList); // update existing adapter
                }

                if (progressBar.isShowing()) progressBar.dismiss();
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case OrderHeaderListTag: {

                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_ROUTE && resultCode == RESULT_OK && data != null) {
            String code = data.getStringExtra("customer_Code");
            String name = data.getStringExtra("customer_Name");
            tv_route.setText(code+" - "+ name);
            if (OrderAdapter != null) {
                applyAllFilters();
            }
        }
    }

    private void filterOrdersByCustomer(String customerCode) {
        ArrayList<CollectionHeaderDataModel> filteredList = new ArrayList<>();

        for (CollectionHeaderDataModel item : CollectionHeaderArrayList) {
            if (item.getCustomer_code().equalsIgnoreCase(customerCode)) {
                filteredList.add(item);
            }
        }

        // Update adapter
        OrderAdapter.updateList(filteredList);

        // Update count & visibility
        tvCount.setText(String.valueOf(filteredList.size()));
        tvNoData.setVisibility(filteredList.isEmpty() ? View.VISIBLE : View.GONE);
    }
    private void applyAllFilters() {
        ArrayList<CollectionHeaderDataModel> filteredList = new ArrayList<>();

        String selectedOrderStatus = orderStatus;  // From spinnerOrder
        String selectedRoute = delroute;           // From spinnerdeliveryroute
        String selectedCustomer = tv_route.getText().toString().trim(); // "code - name"

        String fromDateStr = tvFromDate.getText().toString().trim();
        String toDateStr = tvToDate.getText().toString().trim();

        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.US);
        Date fromDateObj = null, toDateObj = null;
        try {
            fromDateObj = sdf.parse(fromDateStr);
            toDateObj = sdf.parse(toDateStr);
        } catch (Exception e) {
            e.printStackTrace();
        }

        for (CollectionHeaderDataModel item : CollectionHeaderArrayList) {
            boolean matches = true;

            // 🔹 Filter 1: Order status
            if (!TextUtils.isEmpty(selectedOrderStatus) && !selectedOrderStatus.equals("All Orders")) {
                if (selectedOrderStatus.equals(getString(R.string.Sales_order)) && !item.getStatus().equalsIgnoreCase("P"))
                    matches = false;
                else if (selectedOrderStatus.equals(getString(R.string.Confirmed)) && !item.getStatus().equalsIgnoreCase("C"))
                    matches = false;
                else if (selectedOrderStatus.equals(getString(R.string.Quotation)) && !item.getStatus().equalsIgnoreCase("D"))
                    matches = false;
                else if (selectedOrderStatus.equals(getString(R.string.full_Delivered)) && !item.getStatus().equalsIgnoreCase("DR"))
                    matches = false;
            }

            // 🔹 Filter 2: Delivery Route
            if (!TextUtils.isEmpty(selectedRoute)) {
                if (!selectedRoute.equals(item.getOrd_AssignedRot()))
                    matches = false;
            }

            // 🔹 Filter 3: Customer (using code part before "-")
            if (!TextUtils.isEmpty(selectedCustomer) && selectedCustomer.contains("-")) {
                String customerCode = selectedCustomer.split("-")[0].trim();
                if (!item.getCustomer_code().equalsIgnoreCase(customerCode))
                    matches = false;
            }

            // 🔹 Filter 4: Date Range
            if (fromDateObj != null && toDateObj != null) {
                try {
                    Date orderDate = new SimpleDateFormat("dd-MM-yyyy", Locale.US).parse(item.getCollection_date());
                    if (orderDate.before(fromDateObj) || orderDate.after(toDateObj)) {
                        matches = false;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            if (matches) filteredList.add(item);
        }

        // 🔹 Update adapter
        OrderAdapter.updateList(filteredList);
        tvCount.setText(String.valueOf(filteredList.size()));
        tvNoData.setVisibility(filteredList.isEmpty() ? View.VISIBLE : View.GONE);
    }
}