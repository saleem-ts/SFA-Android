package com.product.sfa.customer.customerlist;

//import androidx.annotation.NonNull;
//import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.Manifest;
import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.HomeActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.Dynamic.CustomerOperationDynamicActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.DismissKeyboard;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.LocationServices.SingleRunTimePermissionHandler;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferInHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.AreaListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.TypeListTableAdapter;
import com.product.sfa.utils.sqlite.model.AreaModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.product.sfa.utils.sqlite.model.TypeModel;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.LocationSettingsStatusCodes;
import com.google.android.gms.tasks.OnSuccessListener;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.routeMapPHP;
import static com.product.sfa.utils.volley.Constants.routeMapRequestKeys;
import static com.product.sfa.utils.volley.Constants.routeMapTag;
import static com.product.sfa.utils.volley.Constants.transferInHeaderTag;

public class CustomerListServiceJobActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,
        GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack {


    private ArrayList<CustomerDataModel> customer_list = new ArrayList<>();
    private ArrayList<CustomerDataModel> item_list = new ArrayList<>();
    private ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
    private RecyclerView rvCustomer;
    LanguageManager languageManager;
    ProgressBar progressBar;
    TextView tvIdealRouteDistance, tvIdelTimeDistance;
    RelativeLayout rl_title, rlBack;
    EditText etSearch;
    ImageView ivBack, ivSearch, ivClear, iv_menu;
    TextView tvActivityTitle, tv_customer_count;
    View albView,viewPopUp;
    String cus_id, transaction_id;
    private CustomerListAdapter customerListAdapter;
    CardView cv_maps, cv_Idealtime;
    private Spinner scheduleSpinner, cusTypeSpinner, areaSpinner,dateSpinner;
    SpinnerAdapter schAdapter, typeAdapter, areaAdapter,dateAdapter;
    boolean loadMapData = false;
    String selectedCusType = "0", selectedArea = "0", selectedSch = "1";
    private FusedLocationProviderClient client;
    boolean scheduledTouchFlag = false, areaTouchFlag = false, typeTouchFlag = false;
    private ArrayList<SpinnerDataModel> cusTypeList;
    private ArrayList<SpinnerDataModel> schList, areaList,dateList;
    String idealRouteString = "", idealTimeString = "";
    RelativeLayout relIdealRoute, relIdealTime;
    android.widget.ProgressBar pbIdealRoute, pbIdealTime;
    String selectSpinnerId = "-1";
    String pkeyVantovan = "0";
    String pKeyInVanToVan = "0";


    ImageView ivCashChecked,ivCreditChecked,ivTcChecked;
    Boolean CashChecked = true,CreditChecked = true,TcChecked = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            CustomerTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            LocationTableAdapter.init(this);
            AreaListTableAdapter.init(this);
            TypeListTableAdapter.init(this);
            TransferOutHeaderTableAdapter.init(this);
            TransferInHeaderTableAdapter.init(this);
            //ARCollectionTableMasterAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_customer_list_service_job);
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getcustomerdata();
            initSpinners();
            listeners();
            checkLocationPermission();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        // callIdealRoutePhp();
    }

    @Override
    protected void onResume() {
        super.onResume();
        try {
            getcustomerdata();
            //   clearData();
            // filteredCustomers();
            //   customer_list.clear();
            //  customer_list.addAll(CustomerTableAdapter.getAllRouteCustomers());
            initCustomerRecyclerView();
            filteredCustomers();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void onBackPressed() {
        try {
            StartEndDayProcessSharedPref.setSearchText(etSearch.getText().toString());
            Intent intent = new Intent(CustomerListServiceJobActivity.this, HomeActivity.class);
            startActivity(intent);
            finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void filteredCustomers() {
        try {
            customer_list.clear();
            if (progressBar.isShowing()) {
                progressBar.show();
            }

            if (schList.get(scheduleSpinner.getSelectedItemPosition()).getId().equals("0")) {
                selectedSch = "0";
            } else if (schList.get(scheduleSpinner.getSelectedItemPosition()).getId().equals("2")) {
                selectedSch = "N";
            } else if (schList.get(scheduleSpinner.getSelectedItemPosition()).getId().equals("1")) {
                selectedSch = "Y";
            }
            getCustomerDataFilter();
            //  getcustomernew();
            customerListAdapter.updateList(filter(etSearch.getText().toString()));
            tv_customer_count.setText(String.valueOf(customer_list.size()));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getcustomernew() {
        ArrayList<CustomerDataModel> list = new ArrayList<>();
        list = CustomerTableAdapter.getAllRouteCustomersWithConditions(selectedSch, areaList.get(areaSpinner.getSelectedItemPosition()).getId(), cusTypeList.get(cusTypeSpinner.getSelectedItemPosition()).getId(),getWhereQuery());
        //ItemUOM=RouteItemsSelUOMTableAdapter.getUomForAllPrd();
        for (int i = 0; i < list.size(); i++) {
            if (!checkIdExits(list.get(i).getCus_ID())) {
                CustomerDataModel model = new CustomerDataModel();
                model.setpKey(list.get(i).getpKey());
                model.setCus_ID(list.get(i).getCus_ID());
                model.setCus_Name(list.get(i).getCus_Name());
                model.setCus_Code(list.get(i).getCus_Code());
                model.setCus_GeoCode(list.get(i).getCus_GeoCode());
                model.setCus_Email(list.get(i).getCus_Email());
                model.setCus_Address(list.get(i).getCus_Address());
                model.setTransaction_count(list.get(i).getTransaction_count());
                model.setIsScheduled(list.get(i).getIsScheduled());
                model.setCus_area(list.get(i).getCus_area());
                model.setCus_type(list.get(i).getCus_type());
                model.setExitStatus(list.get(i).getExitStatus());
                model.setCus_RecaptureGeo(list.get(i).getCus_RecaptureGeo());
                model.setRcs_SelectionType(list.get(i).getRcs_SelectionType());
                model.setRcs_FencingRadius(list.get(i).getRcs_FencingRadius());
                model.setVisit_seqNo(list.get(i).getVisit_seqNo());
                model.setCus_enforce_customerselection(list.get(i).getCus_enforce_customerselection());
                model.setCusNameArabic(list.get(i).getCusNameArabic());

                customer_list.add(model);
            }


        }
        customerListAdapter.notifyDataSetChanged();
        if (!loadMapData) {
            loadMapData = true;

        }

    }

    private boolean checkIdExits(String cus_id) {
        for (int i = 0; i < customer_list.size(); i++) {
            if (customer_list.get(i).getCus_ID().equals(cus_id)) {
                return true;
            }
        }
        return false;
    }

    private void getCustomerDataFilter() {
        try {
            customer_list.clear();
            item_list = CustomerTableAdapter.getAllRouteCustomersWithConditions(selectedSch, areaList.get(areaSpinner.getSelectedItemPosition()).getId(), cusTypeList.get(cusTypeSpinner.getSelectedItemPosition()).getId(), getWhereQuery());
            for (int i = 0; i < item_list.size(); i++) {
                CustomerDataModel model = new CustomerDataModel();
                model.setpKey(item_list.get(i).getpKey());
                model.setCus_ID(item_list.get(i).getCus_ID());
                model.setCus_Name(item_list.get(i).getCus_Name());
                model.setCus_Code(item_list.get(i).getCus_Code());
                model.setCus_GeoCode(item_list.get(i).getCus_GeoCode());
                model.setCus_Email(item_list.get(i).getCus_Email());
                model.setCus_Address(item_list.get(i).getCus_Address());
                model.setTransaction_count(item_list.get(i).getTransaction_count());
                model.setIsScheduled(item_list.get(i).getIsScheduled());
                model.setCus_area(item_list.get(i).getCus_area());
                model.setCus_type(item_list.get(i).getCus_type());
                model.setCus_RecaptureGeo(item_list.get(i).getCus_RecaptureGeo());
                model.setRcs_SelectionType(item_list.get(i).getRcs_SelectionType());
                model.setRcs_FencingRadius(item_list.get(i).getRcs_FencingRadius());
                model.setVisit_seqNo(item_list.get(i).getVisit_seqNo());
                model.setCus_enforce_customerselection(item_list.get(i).getCus_enforce_customerselection());
                model.setCusNameArabic(item_list.get(i).getCusNameArabic());
                if (cus_id.equals(item_list.get(i).getCus_ID())) {
                    customer_list.add(0, model);
                } else {
                    customer_list.add(model);
                }

            }
            customerListAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

        //commented by Hrishi on 17June2023
        // callIdealRoutePhp("N");
        // callIdealTimePhp("N");
    }


    private String getWhereQuery(){
        String qry = "";
        if(CashChecked){
            qry = "'CS'";
        }
        if(CreditChecked){
            if(qry.length() == 0){
                qry = "'CR'";
            }else{
                qry = qry + ",'CR'";
            }
        }
        if(TcChecked){
            if(qry.length() == 0){
                qry = "'TC'";
            }else{
                qry = qry + ",'TC'";
            }
        }

        return qry;
    }

    public void initSpinners() {
        try {

            cusTypeList = new ArrayList<>();
            ArrayList<TypeModel> typeList = TypeListTableAdapter.getAllType();
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.all_type));
            cusTypeList.add(dataModel);
            for (int i = 0; i < typeList.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(typeList.get(i).getId());
                if (languageManager.getLang().equals("en")) {
                    data.setName(typeList.get(i).getClsName());
                } else if (languageManager.getLang().equals("ar")) {
                    data.setName(typeList.get(i).getClsArabicName());
                }
                cusTypeList.add(data);
            }

            typeAdapter = new SpinnerAdapter(CustomerListServiceJobActivity.this, cusTypeList);
            cusTypeSpinner.setAdapter(typeAdapter);


            areaList = new ArrayList<>();
//        ArrayList<CustomerDataModel> areas = CustomerTableAdapter.getDistinctCusAreas();
            ArrayList<AreaModel> areas = AreaListTableAdapter.getAllArea();
            dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.all_area));
            areaList.add(dataModel);
            for (int i = 0; i < areas.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(areas.get(i).getId());
                if (languageManager.getLang().equals("en")) {
                    data.setName(areas.get(i).getAreaName());
                } else if (languageManager.getLang().equals("ar")) {
                    data.setName(areas.get(i).getAreaArabicName());
                }
                areaList.add(data);
            }

            areaAdapter = new SpinnerAdapter(CustomerListServiceJobActivity.this, areaList);
            areaSpinner.setAdapter(areaAdapter);

            schList = new ArrayList<>();

            String[] data = {getResources().getString(R.string.all_customers), getResources().getString(R.string.scheduled), getResources().getString(R.string.unscheduled)};

            for (int i = 0; i < data.length; i++) {
                dataModel = new SpinnerDataModel();
                dataModel.setId(String.valueOf(i));
                dataModel.setName(data[i]);
                schList.add(dataModel);
            }
            schAdapter = new SpinnerAdapter(CustomerListServiceJobActivity.this, schList);
            scheduleSpinner.setAdapter(schAdapter);

            if (cus_id.equals("0")) {

                if (CustomerTableAdapter.isScheduledCustomers().size() > 0) {
                    scheduleSpinner.setSelection(1);
                } else {
                    scheduleSpinner.setSelection(0);
                }

            } else {
                scheduleSpinner.setSelection(0);
            }
            dateList = new ArrayList<>();

            String[] dataForDate = {getResources().getString(R.string.all_dates), getResources().getString(R.string.previous_date), getResources().getString(R.string.today_date), getResources().getString(R.string.future_date)};

            for (int i = 0; i < dataForDate.length; i++) {
                dataModel = new SpinnerDataModel();
                dataModel.setId(String.valueOf(i));
                dataModel.setName(dataForDate[i]);
                dateList.add(dataModel);
            }
            dateAdapter = new SpinnerAdapter(CustomerListServiceJobActivity.this, dateList);
            dateSpinner.setAdapter(dateAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }

    private void getcustomerdata() {
        try {
            onGoingTransaction_list.clear();
            onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
            if (onGoingTransaction_list.size() > 0) {
                cus_id = onGoingTransaction_list.get(0).getCusID();
                transaction_id = onGoingTransaction_list.get(0).getTransactionID();
            } else {
                cus_id = "0";
                transaction_id = "0";
            }

            customerListAdapter = new CustomerListAdapter(this, customer_list, cus_id, transaction_id);
            rvCustomer.setAdapter(customerListAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }


    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            iv_menu = findViewById(R.id.iv_menu);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivSearch = albView.findViewById(R.id.iv_search);
            etSearch = findViewById(R.id.tv_search);
            ivClear = findViewById(R.id.iv_clear);
            rl_title = albView.findViewById(R.id.rl_title);
            tv_customer_count = findViewById(R.id.tv_customer_count);
            scheduleSpinner = findViewById(R.id.sp_schedule);
            areaSpinner = findViewById(R.id.sp_area_list);
            cusTypeSpinner = findViewById(R.id.sp_cus_type);
            cv_maps = findViewById(R.id.cv_maps);
            cv_Idealtime = findViewById(R.id.cv_ideal_time);
            tvIdealRouteDistance = findViewById(R.id.tv_km_hr_min);
            tvIdelTimeDistance = findViewById(R.id.tv_km_min);
            relIdealRoute = findViewById(R.id.rel_ideal_route);
            relIdealTime = findViewById(R.id.rel_ideal_time);
            pbIdealRoute = findViewById(R.id.pb_ideal_route);
            pbIdealTime = findViewById(R.id.pb_ideal_time);
            ivCashChecked = findViewById(R.id.iv_cash_checked_cus_list);
            ivCreditChecked = findViewById(R.id.iv_credit_checked_cus_list);
            ivTcChecked = findViewById(R.id.iv_tc_checked_cus_list);
            dateSpinner = findViewById(R.id.sp_spinner_previous);
            languageManager = new LanguageManager(this);
            scheduleSpinner.setFocusableInTouchMode(true);
            areaSpinner.setFocusableInTouchMode(true);
            dateSpinner.setFocusableInTouchMode(true);
            cusTypeSpinner.setFocusableInTouchMode(true);
            client = LocationServices.getFusedLocationProviderClient(this);
            progressBar = new ProgressBar(this);
            progressBar.setCancelable(false);

            new DismissKeyboard(this, findViewById(R.id.rl_customer_operations_home));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }


    private void initValuesToViews() {
        try {
            tvActivityTitle.setText(getResources().getString(R.string.select_customer));
            if (LoginSharedPref.getEnableOptCreation().equals("Y")) {
                iv_menu.setVisibility(View.VISIBLE);
            } else {
                iv_menu.setVisibility(View.INVISIBLE);
            }

            etSearch.setText(StartEndDayProcessSharedPref.getSearchText());
            if (etSearch.getText().length() > 0) {
                ivClear.setVisibility(View.VISIBLE);
            } else {
                ivClear.setVisibility(View.INVISIBLE);
            }
            ivCashChecked.setImageResource(R.drawable.selected);
            ivCreditChecked.setImageResource(R.drawable.selected);
            ivTcChecked.setImageResource(R.drawable.selected);
            pkeyVantovan = TransferOutHeaderTableAdapter.getSingleCheckStatus();
            pKeyInVanToVan = TransferInHeaderTableAdapter.getSingleCheckStatus();
            if ((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
                iv_menu.setAlpha(0.3f);
                iv_menu.setEnabled(false);
            } else {
                iv_menu.setAlpha(1f);
                iv_menu.setEnabled(true);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initCustomerRecyclerView() {
        try {
            rvCustomer = findViewById(R.id.rv_customers);
            rvCustomer.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            customerListAdapter = new CustomerListAdapter(this, customer_list, cus_id, transaction_id);
            rvCustomer.setAdapter(customerListAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void clearData() {
        customer_list.clear();
        customerListAdapter.notifyDataSetChanged();
    }

    private void listeners() {

//        rl_title.setOnClickListener(view -> {
//           LoadInDetailFragment menuDialog = new LoadInDetailFragment();
//            menuDialog.show(getSupportFragmentManager(), "MenuAlert");
//
//        });
        try {
            rlBack.setOnClickListener(view -> {
                StartEndDayProcessSharedPref.setSearchText(etSearch.getText().toString());
                Intent intent = new Intent(CustomerListServiceJobActivity.this, HomeActivity.class);
                startActivity(intent);
                finish();
            });
            iv_menu.setOnClickListener(v -> {
                viewPopUp = v;
                CheckNetworkStatus status = new CheckNetworkStatus(this);
                if (status.isConnected() != null) {
                    callTransferInHeaderPhp();
                } else {

                    PopupMenu menuObject = new PopupMenu(this, v);
                    menuObject.inflate(R.menu.new_customer);

                    menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                        @Override
                        public boolean onMenuItemClick(MenuItem item) {
                            switch ((item.getItemId())) {
                                case R.id.add:
                                    addNewCus();
                                    return true;
                            }
                            return true;
                        }
                    });
                    menuObject.show();
                }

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
            scheduleSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    if (scheduledTouchFlag) {
                        scheduleSpinner.clearFocus();
                        filteredCustomers();
//

                    }

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {
                    scheduleSpinner.clearFocus();
                }
            });
            scheduleSpinner.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View v, boolean hasFocus) {
                    if (hasFocus) {
                        scheduledTouchFlag = true;
                        scheduleSpinner.performClick();
                    } else {
                        scheduledTouchFlag = false;
                    }
                }
            });

            cusTypeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    if (typeTouchFlag) {
                        filteredCustomers();
                        cusTypeSpinner.clearFocus();
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {
                    cusTypeSpinner.clearFocus();

                }
            });
            cusTypeSpinner.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View v, boolean hasFocus) {
                    if (hasFocus) {
                        typeTouchFlag = true;
                        cusTypeSpinner.performClick();
                    } else {
                        typeTouchFlag = false;
                    }
                }
            });

            areaSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    if (areaTouchFlag) {
                        filteredCustomers();
                        areaSpinner.clearFocus();
                    }

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {
                    areaSpinner.clearFocus();
                }
            });
            areaSpinner.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View v, boolean hasFocus) {
                    if (hasFocus) {
                        areaTouchFlag = true;
                        areaSpinner.performClick();
                    } else {
                        areaTouchFlag = false;

                    }
                }
            });
            cv_maps.setOnClickListener(v -> {
                if (!idealRouteString.equals("")) {
                    setLocationListener();
                    LocationDBModel locData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
                    String source = locData.getLatitude() + "," + locData.getLongitude();
                    Uri gmmIntentUri = Uri.parse("https://www.google.co.in/maps/dir/" + source + "" + idealRouteString);
                    Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
                    mapIntent.setPackage("com.google.android.apps.maps");
                    startActivity(mapIntent);
                } else {
                    callIdealRoutePhp("Y");
                }
            });
            cv_Idealtime.setOnClickListener(v -> {

                if (!idealTimeString.equals("")) {
                    setLocationListener();
                    LocationDBModel locData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
                    String source = locData.getLatitude() + "," + locData.getLongitude();
                    Uri gmmIntentUri = Uri.parse("https://www.google.co.in/maps/dir/" + source + "" + idealTimeString);
                    Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
                    mapIntent.setPackage("com.google.android.apps.maps");
                    startActivity(mapIntent);
                } else {
                    callIdealTimePhp("Y");
                }

            });

            ivCashChecked.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (CashChecked) {
                        CashChecked = false;
                        ivCashChecked.setImageResource(R.drawable.unselected);
                    } else {
                        CashChecked = true;
                        ivCashChecked.setImageResource(R.drawable.selected);
                    }
                    //customer_list.clear();
                    filteredCustomers();
                }

            });

            ivCreditChecked.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (CreditChecked) {
                        CreditChecked = false;
                        ivCreditChecked.setImageResource(R.drawable.unselected);
                    } else {
                        CreditChecked = true;
                        ivCreditChecked.setImageResource(R.drawable.selected);
                    }
                    //customer_list.clear();
                    filteredCustomers();
                }

            });


            ivTcChecked.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (TcChecked) {
                        TcChecked = false;
                        ivTcChecked.setImageResource(R.drawable.unselected);
                    } else {
                        TcChecked = true;
                        ivTcChecked.setImageResource(R.drawable.selected);
                    }
                    //customer_list.clear();
                    filteredCustomers();
                }

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }



    }
    private void callTransferInHeaderPhp() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.transferInHeaderPHP)
                    .setTag(transferInHeaderTag)
                    .setListener(this)
                    .setKeys(Constants.transferInHeaderKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),getString(R.string.datakey)})
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void callIdealRoutePhp(String showMap) {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            pbIdealRoute.setVisibility(View.VISIBLE);
            relIdealRoute.setVisibility(View.GONE);
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(routeMapPHP)
                    .setKeys(routeMapRequestKeys)
                    .setValues(new String[]{
                            createRouteMapMainJson("Y")
                    })
                    .setTag(routeMapTag)
                    .setSupplementary(new String[]{"Y", showMap})
                    .setListener(this)
                    .start();


        } else {
            pbIdealRoute.setVisibility(View.GONE);
            relIdealRoute.setVisibility(View.VISIBLE);
            tvIdealRouteDistance.setText(getResources().getString(R.string.offline));
            tvIdelTimeDistance.setText(getResources().getString(R.string.offline));
        }
    }

    private void callIdealTimePhp(String showMap) {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            pbIdealTime.setVisibility(View.VISIBLE);
            relIdealTime.setVisibility(View.GONE);
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(routeMapPHP)
                    .setKeys(routeMapRequestKeys)
                    .setValues(new String[]{
                            createRouteMapMainJson("N")
                    })
                    .setTag(routeMapTag)
                    .setSupplementary(new String[]{"N", showMap})
                    .setListener(this)
                    .start();
        } else {
            tvIdelTimeDistance.setText(getResources().getString(R.string.offline));
            pbIdealTime.setVisibility(View.GONE);
            relIdealTime.setVisibility(View.VISIBLE);
        }
    }


    private void generateRouteMapIntent() {
        try {
            setLocationListener();
            String geoCodeString = "";
            LocationDBModel locData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
            String source = locData.getLatitude() + "," + locData.getLongitude();
            for (int i = 0; i < customer_list.size(); i++) {
                // Check if the customer is not visited and checking if the customer has geo codes,
                // and checks if the cus is exited or not
                if (customer_list.get(i).getCus_GeoCode().length() > 0 && customer_list.get(i).getExitStatus().equals("N")) {
                    geoCodeString += "/" + customer_list.get(i).getCus_GeoCode();
                }
            }
            Uri gmmIntentUri = Uri.parse("https://www.google.co.in/maps/dir/" + source + "" + geoCodeString);
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
            mapIntent.setPackage("com.google.android.apps.maps");
            startActivity(mapIntent);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private String createRouteMapMainJson(String mode) {
        setLocationListener();
        LocationDBModel locData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
        String source = locData.getLatitude() + "," + locData.getLongitude();
        JSONObject obj;
        obj = new JSONObject();
        try {
            obj.put("currLocation", source);
            obj.put("mode", mode);
            int j = 0;
            JSONObject obj2;
            JSONArray jsonArray = new JSONArray();
            for (int i = 0; i < customer_list.size(); i++) {
                obj2 = new JSONObject();
                try {
                    obj2.put("cusID", customer_list.get(i).getCus_ID());
                    obj2.put("geoCode", customer_list.get(i).getCus_GeoCode());
                    obj2.put("Order", "1");
                } catch (Exception ex) {
                    StackTraceElement element = ex.getStackTrace()[0];
                    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                    String fullMessage = String.valueOf(ex) + "\n" + location;
                    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
                }
                String flag = CustomerVisitStatusTableAdapter.getSingleExitStatus(customer_list.get(i).getCus_ID());
                if (!flag.equals("Y")) {
                    jsonArray.put(obj2);
                    if (j == 14) {
                        break;
                    } else {
                        j++;
                    }
                }
            }
            obj.put("waystops", jsonArray);
        } catch (JSONException e) {
            e.printStackTrace();
        }

        String json = String.valueOf(obj);
        json = json.replace("\\", "");
        return json;

    }

    private String createRouteMapMainJsonDummy(String mode) {
        String[] cusId = {"2", "3", "4", "12"};
        String[] geocodey = {"10.564879, 76.125401", "10.530620, 76.125401", "10.579897, 76.241444", "10.528595, 76.346844"};
        setLocationListener();
        LocationDBModel locData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
        String source = locData.getLatitude() + "," + locData.getLongitude();
        JSONObject obj;
        obj = new JSONObject();
        try {
            obj.put("currLocation", source);
            obj.put("mode", mode);

            JSONObject obj2;
            JSONArray jsonArray = new JSONArray();
            for (int i = 0; i < cusId.length; i++) {
                obj2 = new JSONObject();
                try {
                    obj2.put("cusID", cusId[i]);
                    obj2.put("geoCode", geocodey[i]);
                    obj2.put("Order", "1");
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj2);
            }
            obj.put("waystops", jsonArray);
        } catch (JSONException e) {
            e.printStackTrace();
        }

        String json = String.valueOf(obj);
        json = json.replace("\\", "");
        return json;

    }


    private int checkAllCusIfGeoCodePresent() {
        int geoCodesFound = 0;

        for (int i = 0; i < customer_list.size(); i++) {
            if (customer_list.get(i).getCus_GeoCode().length() > 0) {
                geoCodesFound = geoCodesFound + 1;
            }
        }

        return geoCodesFound;

    }

    private boolean checkIfAllCustomersHasBeenVisited() {
        boolean allVisited = true;
        for (int i = 0; i < customer_list.size(); i++) {
            if (customer_list.get(i).getExitStatus().equals("N")) {
                allVisited = false;
            }
        }
        return allVisited;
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("LessCusGeoCode")) {
                generateRouteMapIntent();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }


    private void checkLocationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager
                    .PERMISSION_GRANTED) {
                if (SingleRunTimePermissionHandler.neverAskAgainSelected(this, Manifest.permission.ACCESS_FINE_LOCATION)) {
                    displayNeverAskAgainDialog("location");
                } else {
                    ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                            Variables.FINE_LOCATION_PERMISSION_REQUEST_CODE);
                }

            } else {
                checkGPSService();
            }
        } else {
            checkGPSService();
        }
    }

    private void checkGPSService() {
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(CustomerListServiceJobActivity.this)
                .addApi(LocationServices.API)
                .addConnectionCallbacks(this)
                .addOnConnectionFailedListener(this).build();
        googleApiClient.connect();

        LocationRequest locationRequest = LocationRequest.create();
        locationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
        locationRequest.setInterval(5 * 1000);
        locationRequest.setFastestInterval(2 * 1000);
        LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder()
                .addLocationRequest(locationRequest);

        //**************************
        builder.setAlwaysShow(true); //this is the key ingredient
        //**************************

        PendingResult<LocationSettingsResult> result =
                LocationServices.SettingsApi.checkLocationSettings(googleApiClient, builder.build());
        result.setResultCallback(new ResultCallback<LocationSettingsResult>() {
            @Override
            public void onResult(@NonNull LocationSettingsResult result) {
                final Status status = result.getStatus();
//                final LocationSettingsStates state = result.getLocationSettingsStates();

                switch (status.getStatusCode()) {
                    case LocationSettingsStatusCodes.SUCCESS:
                        setLocationListener();
                        break;
                    case LocationSettingsStatusCodes.RESOLUTION_REQUIRED:

                        // Location settings are not satisfied. But could be fixed by showing the user
                        // a dialog.
                        try {
                            // Show the dialog by calling startResolutionForResult(),
                            // and check the result in onActivityResult().
                            status.startResolutionForResult(
                                    CustomerListServiceJobActivity.this, 1000);
                        } catch (IntentSender.SendIntentException e) {
                            // Ignore the error.
                        }
                        break;
                    case LocationSettingsStatusCodes.SETTINGS_CHANGE_UNAVAILABLE:

                        break;
                }
            }
        });
    }

    private void displayNeverAskAgainDialog(String permissionName) {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("We need the " + permissionName.toUpperCase() + " permission. Please permit the permission through "
                + "Settings screen.\n\nSelect Permissions -> Enable permission");
        builder.setCancelable(false);
        builder.setPositiveButton(getResources().getString(R.string.Permit_Manually), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                Intent intent = new Intent();
                intent.setAction(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                Uri uri = Uri.fromParts("package", getPackageName(), null);
                intent.setData(uri);
                startActivity(intent);
            }
        });
        builder.setNegativeButton(getResources().getString(R.string.cancel), null);
        builder.show();
    }

    @Override
    public void onConnected(@Nullable Bundle bundle) {
        Loggable.d("Location Service", "onConnected");
    }

    @Override
    public void onConnectionSuspended(int i) {

        Loggable.d("Location Service", "onConnectionSuspended i :" + i);
    }

    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {

        Loggable.d("Location Service", "onConnectionFailed connectionResult :" + connectionResult.getErrorMessage());
    }

    @SuppressLint("MissingPermission")
    private void setLocationListener() {

        client.getLastLocation().addOnSuccessListener(this, new OnSuccessListener<Location>() {
            @Override
            public void onSuccess(Location location) {
                if (location != null) {
                    double lat = location.getLatitude();
                    double longi = location.getLongitude();
                    String msg = "New Latitude: " + lat + "New Longitude: " + longi;
                    Loggable.d(msg);
                    LocationDBModel data = new LocationDBModel();
                    data.setUsrID(LoginSharedPref.getUsrId());
                    data.setLocacuracy("" + location.getAccuracy());
                    data.setLatitude("" + location.getLatitude());
                    data.setLongitude("" + location.getLongitude());
                    data.setGeoCode("" + location.getLatitude() + "," + location.getLongitude());
                    if (LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId()).getLatitude() == null) {
                        LocationTableAdapter.insertGeoCode(data);
                    } else {
                        LocationTableAdapter.updateGeoCode(data);
                    }
                    fetchAddress(lat, longi, String.valueOf(location.getAccuracy()));
                }
            }
        });
    }


    private void fetchAddress(double latitude, double longitude, String locaccuracy) {
        String msg = "New Latitude: " + latitude + "New Longitude: " + longitude;
        Geocoder geocoder;
        List<Address> addresses;
        geocoder = new Geocoder(this, Locale.getDefault());
        try {
            addresses = geocoder.getFromLocation(latitude, longitude, 1); // Here 1 represent max location result to returned, by documents it recommended 1 to 5
            String address = ((addresses.get(0).getAddressLine(0) == null) ? "" : addresses.get(0).getAddressLine(0)); // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
            String city = addresses.get(0).getLocality();
            String state = addresses.get(0).getAdminArea();
            String country = addresses.get(0).getCountryName();
            String postalCode = addresses.get(0).getPostalCode();
            String knownName = addresses.get(0).getFeatureName();
            String subLocality = addresses.get(0).getSubLocality();
            String locality = addresses.get(0).getLocality();
            String fullAddress = "" + knownName + ", " + subLocality + ", " + locality + ", " + city + ", " + state + ", " + country + ", " + postalCode;
            LocationDBModel data = new LocationDBModel();
            data.setUsrID(LoginSharedPref.getUsrId());
            data.setAddress(fullAddress);
            data.setLocacuracy(locaccuracy);
            LocationTableAdapter.updateGeoLocation(data);
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void addNewCus() {
        CheckNetworkStatus status = new CheckNetworkStatus(CustomerListServiceJobActivity.this);
        if (status.isConnected() != null) {
            Intent intent = new Intent(CustomerListServiceJobActivity.this, AddNewCustomerActivity.class);
            startActivity(intent);
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case routeMapTag: {
                    String[] sup = (String[]) supplementary;
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (sup[0].equals("N")) {
                            relIdealTime.setVisibility(View.VISIBLE);
                            pbIdealTime.setVisibility(View.GONE);
                            tvIdelTimeDistance.setText(getResources().getString(R.string.Try_later));
                            idealTimeString = "";
                        } else {
                            relIdealRoute.setVisibility(View.VISIBLE);
                            pbIdealRoute.setVisibility(View.GONE);
                            tvIdealRouteDistance.setText(getResources().getString(R.string.Try_later));
                            idealRouteString = "";
                        }

                    } else {
                        String geoCodeString = "";
                        String km = "";
                        String T = "";
                        try {
                            JSONObject jObject = new JSONObject(response);
                            km = jObject.getString("totalKms");
                            T = jObject.getString("totalTime");
                            JSONArray jArray = jObject.getJSONArray("code");
                            for (int i = 0; i < jArray.length(); i++) {
                                if (jArray.getString(i).length() > 0) {
                                    geoCodeString += "/" + jArray.getString(i);
                                }
                            }

                            if (sup[0].equals("N")) {
                                tvIdelTimeDistance.setText(km + "km | " + T);
                                idealTimeString = geoCodeString;
                                relIdealTime.setVisibility(View.VISIBLE);
                                pbIdealTime.setVisibility(View.GONE);
                                if (sup[1].equals("Y")) {
                                    if (!idealTimeString.equals("")) {
                                        setLocationListener();
                                        LocationDBModel locData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
                                        String source = locData.getLatitude() + "," + locData.getLongitude();
                                        Uri gmmIntentUri = Uri.parse("https://www.google.co.in/maps/dir/" + source + "" + idealTimeString);
                                        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
                                        mapIntent.setPackage("com.google.android.apps.maps");
                                        startActivity(mapIntent);
                                    }
                                }
                            } else {
                                tvIdealRouteDistance.setText(km + "km | " + T);
                                idealRouteString = geoCodeString;
                                relIdealRoute.setVisibility(View.VISIBLE);
                                pbIdealRoute.setVisibility(View.GONE);
                                if (sup[1].equals("Y")) {
                                    if (!idealRouteString.equals("")) {
                                        setLocationListener();
                                        LocationDBModel locData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
                                        String source = locData.getLatitude() + "," + locData.getLongitude();
                                        Uri gmmIntentUri = Uri.parse("https://www.google.co.in/maps/dir/" + source + "" + idealRouteString);
                                        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
                                        mapIntent.setPackage("com.google.android.apps.maps");
                                        startActivity(mapIntent);
                                    }
                                }
                            }

//                        Uri gmmIntentUri = Uri.parse("https://www.google.co.in/maps/dir/" + source + "" + geoCodeString);
//                        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
//                        mapIntent.setPackage("com.google.android.apps.maps");
//                        startActivity(mapIntent);

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                    }
                }
                break;
                case transferInHeaderTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        PopupMenu menuObject = new PopupMenu(this, viewPopUp);
                        menuObject.inflate(R.menu.new_customer);

                        menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                            @Override
                            public boolean onMenuItemClick(MenuItem item) {
                                switch ((item.getItemId())) {
                                    case R.id.add:
                                        addNewCus();
                                        return true;
                                }
                                return true;
                            }
                        });
                        menuObject.show();
                        iv_menu.setAlpha(1f);
                        iv_menu.setEnabled(true);
                    } else {

                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.transferInHeaderJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {

                            for (int i = 0; i < res.length; i++) {
                                if (res[i][2].equals("IN") || res[i][2].equals("RC") || res[i][2].equals("SR")) {
                                    pKeyInVanToVan = "1";
                                }
                            }
                            if (pKeyInVanToVan.equals("0")) {
                                iv_menu.setAlpha(1f);
                                iv_menu.setEnabled(true);
                                PopupMenu menuObject = new PopupMenu(this, viewPopUp);
                                menuObject.inflate(R.menu.new_customer);

                                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                                    @Override
                                    public boolean onMenuItemClick(MenuItem item) {
                                        switch ((item.getItemId())) {
                                            case R.id.add:
                                                addNewCus();
                                                return true;
                                        }
                                        return true;
                                    }
                                });
                                menuObject.show();

                            } else {
                                progressBar.dismiss();
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_an_transfer_in_request),
                                        getResources().getString(R.string.ok), "", "", null);
                            }

                        } else {
                            iv_menu.setAlpha(1f);
                            iv_menu.setEnabled(true);
                            PopupMenu menuObject = new PopupMenu(this, viewPopUp);
                            menuObject.inflate(R.menu.new_customer);

                            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                                @Override
                                public boolean onMenuItemClick(MenuItem item) {
                                    switch ((item.getItemId())) {
                                        case R.id.add:
                                            addNewCus();
                                            return true;
                                    }
                                    return true;
                                }
                            });
                            menuObject.show();


                        }
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    }


                }
                break;
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case routeMapTag: {
                String[] sup = (String[]) supplementary;
                if (sup[0].equals("N")) {
                    relIdealTime.setVisibility(View.VISIBLE);
                    pbIdealTime.setVisibility(View.GONE);
                    tvIdelTimeDistance.setText(getResources().getString(R.string.Try_later));
                    idealTimeString = "";
                } else {
                    tvIdealRouteDistance.setText(getResources().getString(R.string.Try_later));
                    idealRouteString = "";
                    relIdealRoute.setVisibility(View.VISIBLE);
                    pbIdealRoute.setVisibility(View.GONE);
                }

            }
            break;
            case transferInHeaderTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "trasnferInCount", null);
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.setCancelable(true);
                    progressBar.dismiss();
                }

            }
            break;

        }
    }
}