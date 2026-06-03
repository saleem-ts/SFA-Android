package com.product.sfa.KPIs.JourneyPlan;

import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;

import android.net.Uri;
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

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.customer.customerlist.CustomerListAdapterforJP;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.JourneyPlanTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.AreaListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.TypeListTableAdapter;
import com.product.sfa.utils.sqlite.model.AreaModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.TypeModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.multilanguage.AppCompact;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.JourneyPlanPHP;
import static com.product.sfa.utils.volley.Constants.JourneyPlanTag;
import static com.product.sfa.utils.volley.Constants.JourneyPlanTagRequestKeys;

public class JourneyPlanActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack, DatePickerDialog.OnDateSetListener {

    private final ArrayList<CustomerDataModel> customer_list = new ArrayList<>();

    private RelativeLayout rl_title, rl_journey_date,rlBack;
    private EditText etSearch;
    private ImageView ivClear;
    private ImageView iv_menu;
    private TextView tvActivityTitle, tv_customer_count, tv_journey_plan_date,tvNoData;
    CardView cv_maps;
    LanguageManager languageManager;
    private CustomerListAdapterforJP customerListAdapter;
    private Spinner cusTypeSpinner, areaSpinner;
    SpinnerAdapter typeAdapter, areaAdapter;
    String selectedCusType = "0", selectedArea = "0";

    private ArrayList<SpinnerDataModel> cusTypeList;
    private ArrayList<SpinnerDataModel> areaList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_journey_plan);
        CustomerTableAdapter.init(this);
        JourneyPlanTableAdapter.init(this);
        TypeListTableAdapter.init(this);
        AreaListTableAdapter.init(this);
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        initSpinners();
        listeners();

        Calendar gc = Calendar.getInstance();
        gc.add(Calendar.DATE, 1);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MMM-yyyy",Locale.US);
        String dateTime = simpleDateFormat.format(gc.getTime());
        tv_journey_plan_date.setText(dateTime);
        callJourneyPlanList(dateTime);
        //filteredCustomers();

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }


    private void cast() {
        View albView = findViewById(R.id.abl_customer_selection);
        iv_menu = findViewById(R.id.iv_menu);
        ImageView ivBack = albView.findViewById(R.id.iv_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ImageView ivSearch = albView.findViewById(R.id.iv_search);
        etSearch = findViewById(R.id.tv_search);
        ivClear = findViewById(R.id.iv_clear);
        rl_title = albView.findViewById(R.id.rl_title);
        rlBack = albView.findViewById(R.id.rl_back);
        tv_customer_count = findViewById(R.id.tv_customer_count);
        tv_journey_plan_date = findViewById(R.id.tv_journey_plan_date);
        rl_journey_date = findViewById(R.id.rl_journey_date);
        tvNoData = findViewById(R.id.tv_nodata_Cus_item_list);
        areaSpinner = findViewById(R.id.sp_area_list);
        cusTypeSpinner = findViewById(R.id.sp_cus_type);
        cv_maps = findViewById(R.id.cv_maps);
        languageManager = new LanguageManager(this);
        new DismissKeyboard(this, findViewById(R.id.rl_customer_operations_home));

    }

    private void listeners() {

        rl_journey_date.setOnClickListener(v -> {
            showDatePickerDialog();
        });
        rlBack.setOnClickListener(view -> {
            finish();
        });
//        iv_menu.setOnClickListener(v -> {
//            PopupMenu menuObject = new PopupMenu(this, v);
//            menuObject.inflate(R.menu.new_customer);
//
//            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                @Override
//                public boolean onMenuItemClick(MenuItem item) {
//                    switch ((item.getItemId())) {
//                        case R.id.add:
//                            addNewCus();
//                            return true;
//                    }
//                    return true;
//                }
//            });
//            menuObject.show();
//        });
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


                if (etSearch.getText().length() > 0) {
                    customerListAdapter.updateList(filter(editable.toString().toLowerCase()));
                    ivClear.setVisibility(View.VISIBLE);
                } else {
                    customerListAdapter.updateList(customer_list);
                    ivClear.setVisibility(View.INVISIBLE);
                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });

        cusTypeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedCusType = cusTypeList.get(position).getName();
                filteredCustomers();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {


            }
        });
        areaSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedArea = areaList.get(position).getName();
                filteredCustomers();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        cv_maps.setOnClickListener(v -> {

            generateRouteMapIntent();

        });

    }

    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.journey_plan);
        iv_menu.setVisibility(View.INVISIBLE);
    }

    private void initCustomerRecyclerView() {
        RecyclerView rvCustomer = findViewById(R.id.rv_customers);
        rvCustomer.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        customerListAdapter = new CustomerListAdapterforJP(this, customer_list, "0", "0");
        rvCustomer.setAdapter(customerListAdapter);
    }

    private void clearData() {
        customer_list.clear();
        tv_customer_count.setText(String.valueOf(customer_list.size()));
        customerListAdapter.notifyDataSetChanged();
    }

    private void filteredCustomers() {
        customer_list.clear();
        // selectedArea = String.valueOf(areaSpinner.getSelectedItemId());
        // selectedCusType = String.valueOf(cusTypeSpinner.getSelectedItemId());

//        if (selectedArea.equals("All Area")) {
//            selectedArea = "0";
//        }
//
//        if (selectedCusType.equals("All Type")) {
//            selectedCusType = "0";
//        }
        if (cusTypeList.get(cusTypeSpinner.getSelectedItemPosition()).getId().equals("0")) {
            selectedCusType = "0";
        }
        if (areaList.get(areaSpinner.getSelectedItemPosition()).getId().equals("0")) {
            selectedArea = "0";
        }
        Loggable.d("SelectedItems", "Area: " + selectedArea + ", type:" + selectedCusType);
        customer_list.addAll(CustomerTableAdapter.getAllJourneyCustomersWithConditions(areaList.get(areaSpinner.getSelectedItemPosition()).getId(),cusTypeList.get(cusTypeSpinner.getSelectedItemPosition()).getId()));
//        if (customer_list.size() <= 0) {
//            tvNoData.setVisibility(View.VISIBLE);
//        }else{
//            tvNoData.setVisibility(View.GONE);
//        }
        customerListAdapter.notifyDataSetChanged();
        tv_customer_count.setText(String.valueOf(customer_list.size()));
    }

    public void initSpinners() {

        cusTypeList = new ArrayList<>();
        areaList = new ArrayList<>();
        SpinnerDataModel dataModel = new SpinnerDataModel();
        ArrayList<AreaModel> areas = AreaListTableAdapter.getAllArea();
        ArrayList<TypeModel> typeList = TypeListTableAdapter.getAllType();

        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.all_type));
        cusTypeList.add(dataModel);
        dataModel = new SpinnerDataModel();
        for (int i = 0; i < typeList.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(typeList.get(i).getId());
            if (languageManager.getLang().equals("en")) {
                data.setName(typeList.get(i).getClsName());
            }
            else if(languageManager.getLang().equals("ar")) {
                data.setName(typeList.get(i).getClsArabicName());
            }
            cusTypeList.add(data);
        }

        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.all_area));
        areaList.add(dataModel);
        for (int i = 0; i < areas.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            int id = i + 1;
            data.setId(areas.get(i).getId());
            if(languageManager.getLang().equals("en")) {
                data.setName(areas.get(i).getAreaName());
            }
            else if(languageManager.getLang().equals("ar")) {
                data.setName(areas.get(i).getAreaArabicName());
            }
            areaList.add(data);
        }

        areaAdapter = new SpinnerAdapter(this, areaList);
        areaSpinner.setAdapter(areaAdapter);
        typeAdapter = new SpinnerAdapter(this, cusTypeList);
        cusTypeSpinner.setAdapter(typeAdapter);

    }


    private void changeLangue(String langCode) {
        Locale locale = new Locale(langCode);
        Locale.setDefault(locale);
        Resources resources = this.getResources();
        Configuration configuration = resources.getConfiguration();
        configuration.locale = locale;
        configuration.setLayoutDirection(locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }

    private void showDatePickerDialog() {
        if (languageManager.getLang().equals("ar")) {
            changeLangue("en");
        }
        String strDate = tv_journey_plan_date.getText().toString().trim();
        Date date = DateTimeUtils.convertStringToDate("dd-MMM-yyyy",strDate);
        Calendar selectedDate = Calendar.getInstance();
        selectedDate.setTime(date);
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                this,
                selectedDate.get(Calendar.YEAR),
                selectedDate.get(Calendar.MONTH),
                selectedDate.get(Calendar.DAY_OF_MONTH)
        );
        Calendar gc = Calendar.getInstance();
        gc.add(Calendar.DATE, 1);
        datePickerDialog.getDatePicker().setMinDate(gc.getTime().getTime());
        datePickerDialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialog) {
                if (languageManager.getLang().equals("ar")) {
                    changeLangue("ar");
                }
            }
        });
        datePickerDialog.setCancelable(false);
        datePickerDialog.show();

    }


    private void generateRouteMapIntent() {
        //setLocationListener();
        if (customer_list.size() > 0) {
            String geoCodeString = "";
            //  LocationDBModel locData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
            // String source = locData.getLatitude() + "," + locData.getLongitude();
            for (int i = 0; i < customer_list.size(); i++) {
                // Check if the customer is not visited and checking if the customer has geo codes,
                // and checks if the cus is exited or not
                if (customer_list.get(i).getCus_GeoCode().length() > 0 && customer_list.get(i).getExitStatus().equals("N")) {
                    geoCodeString += "/" + customer_list.get(i).getCus_GeoCode();
                }
            }
            Uri gmmIntentUri = Uri.parse("https://www.google.co.in/maps/dir" + geoCodeString);
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
            mapIntent.setPackage("com.google.android.apps.maps");
            startActivity(mapIntent);
        }
    }

    public ArrayList<CustomerDataModel> filter(String searchKey) {
        ArrayList<CustomerDataModel> list = new ArrayList<>();
        for (int i = 0; i < customer_list.size(); i++) {
            CustomerDataModel model = customer_list.get(i);
            if (model.getCus_Name().toLowerCase().contains(searchKey) || model.getCus_Code().toLowerCase().contains(searchKey) || model.getCusNameArabic().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private void callJourneyPlanList(String date) {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            JourneyPlanTableAdapter.deleteJourneyData();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + JourneyPlanPHP)
                    .setListener(this)
                    .setKeys(JourneyPlanTagRequestKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getRouteId(),
                            date,
                            getString(R.string.datakey)
                    })
                    .setTag(JourneyPlanTag)
                    .setLogfile(true)
                    .start();
        } else {
            clearData();
//            if (customer_list.size() <= 0) {
//                tvNoData.setVisibility(View.VISIBLE);
//            }else{
//                tvNoData.setVisibility(View.GONE);
//            }
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "", null);
        }
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(JourneyPlanTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                JourneyPlanTableAdapter.deleteJourneyData();
                clearData();
//                if (customer_list.size() <= 0) {
//                    tvNoData.setVisibility(View.VISIBLE);
//                }else{
//                    tvNoData.setVisibility(View.GONE);
//                }
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_Journey_plan_available_on_this_date), getResources().getString(R.string.ok), "", "Nodata", null);
            } else {
                clearData();
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.JourneyPlanJson, Constants.JSON_ARRAY_RESULT);
                JourneyPlanTableAdapter.deleteJourneyData();
                JourneyPlanTableAdapter.insertAllJourneyPlan(res);
                filteredCustomers();
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(JourneyPlanTag)) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Nodata")) {
            //finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
        if (languageManager.getLang().equals("ar")) {
            changeLangue("ar");
        }
        String dateTime = String.format(Locale.ENGLISH, "%d-%02d-%02d",
                year, (month + 1), dayOfMonth);
        DateTimeModel model = new DateTimeModel();
        model.setValue(dateTime);
        model.setFromFormat(DateTimeModel.YYYY_MM_DD);
        model.setToFormat(DateTimeModel.DD_MMM_YYYY_2);
        String parsedDate = DateTimeUtils.parseTwoDateFormats(model);
        tv_journey_plan_date.setText(parsedDate);
        callJourneyPlanList(parsedDate);


    }
}